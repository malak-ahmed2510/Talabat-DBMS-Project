-- Flyway Migration V2: Advanced Database Objects & Optimization
-- Includes the team's Views, Materialized Views, Functions, Procedures, and Indexes.

-- 1. Views (from database/views/SQL/)
CREATE OR REPLACE VIEW Top_Users AS
SELECT user_id, email, points, preferred_payment_method AS pay_method
FROM users
ORDER BY points DESC
LIMIT 10;

CREATE OR REPLACE VIEW Most_ordered_store_branch AS
WITH branch_orders_count AS (
    SELECT s.store_id, s.name, b.branch_id, COUNT(*) AS total
    FROM "ORDER" o
    JOIN branch b ON o.branch_id = b.branch_id
    JOIN store s ON b.store_id = s.store_id
    GROUP BY s.store_id, b.branch_id, s.name
),
Max_store_orders AS (
    SELECT BOC.store_id, MAX(total) AS max_total
    FROM branch_orders_count BOC
    GROUP BY BOC.store_id
)
SELECT Copied_BOC.store_id, Copied_BOC.name, Copied_BOC.branch_id
FROM branch_orders_count Copied_BOC
JOIN Max_store_orders MSO
  ON Copied_BOC.store_id = MSO.store_id
 AND Copied_BOC.total = MSO.max_total;

-- 2. Materialized View (from database/materialized_views/SQL/Talabat_Final_query.sql)
CREATE MATERIALIZED VIEW IF NOT EXISTS user_fav_store AS
WITH user_store_orders AS (
    SELECT o.user_id, s.store_id, s.name, COUNT(*) AS Orders_Count
    FROM "ORDER" o
    JOIN branch b ON b.branch_id = o.branch_id
    JOIN store s ON s.store_id = b.store_id
    GROUP BY o.user_id, s.store_id, s.name
),
Fav_store AS (
    SELECT USO.user_id, USO.store_id, USO.name
    FROM user_store_orders USO
    WHERE USO.Orders_Count = (
        SELECT MAX(copied_USO.Orders_Count)
        FROM user_store_orders copied_USO
        WHERE USO.user_id = copied_USO.user_id
    )
),
user_store_items AS (
    SELECT Fs.user_id, Fs.store_id, Fs.name, c.item_id, COUNT(*) AS Item_count
    FROM Fav_store Fs
    JOIN branch b ON b.store_id = Fs.store_id
    JOIN "ORDER" o ON Fs.user_id = o.user_id
                  AND o.branch_id = b.branch_id
    JOIN contains c ON c.order_id = o.order_id
    GROUP BY Fs.user_id, Fs.store_id, Fs.name, c.item_id
)
SELECT USI.user_id,
       USI.store_id AS Fav_Store_Id,
       USI.name AS Fav_Store,
       USI.item_id AS Fav_Item
FROM user_store_items USI
WHERE USI.Item_count = (
    SELECT MAX(Copied_USI.Item_count)
    FROM user_store_items Copied_USI
    WHERE USI.user_id = Copied_USI.user_id
      AND USI.store_id = Copied_USI.store_id
);

-- 3. Functions (from database/functions/SQL/function.sql)
CREATE OR REPLACE FUNCTION calculate_total_points(p_order_id int)
RETURNS int
LANGUAGE plpgsql
AS $$
DECLARE
    v_user_id int;
    v_earned_points int;
    v_total_amount int;
    v_updated_points int;
BEGIN
    SELECT user_id, total_amount
    INTO v_user_id, v_total_amount
    FROM "ORDER"
    WHERE order_id = p_order_id;

    IF v_user_id IS NULL THEN
        RETURN 0;
    END IF;

    v_earned_points := floor(coalesce(v_total_amount, 0) / 100);

    UPDATE users
    SET points = coalesce(points, 0) + v_earned_points
    WHERE user_id = v_user_id
    RETURNING points INTO v_updated_points;

    RETURN coalesce(v_updated_points, 0);
END;
$$;

CREATE OR REPLACE FUNCTION calculate_time_order(p_order_id int)
RETURNS interval
LANGUAGE plpgsql
AS $$
DECLARE
    v_total_time interval;
    v_start_hour time;
    v_end_hour time;
BEGIN
    SELECT ordered_at, time_delivered
    INTO v_start_hour, v_end_hour
    FROM "ORDER"
    WHERE order_id = p_order_id;

    IF v_start_hour IS NULL OR v_end_hour IS NULL THEN
        RETURN '00:00:00'::interval;
    END IF;

    v_total_time := v_end_hour - v_start_hour;
    RETURN coalesce(v_total_time, '00:00:00');
END;
$$;

-- 4. Stored Procedures (from database/procedures/SQL/talabat_procedures.sql)
CREATE OR REPLACE PROCEDURE place_order(
    p_order_id INT,
    p_user_id INT,
    p_branch_id INT,
    p_item_id INT,
    p_quantity INT,
    p_payment_method VARCHAR(50) DEFAULT 'cash on delivery',
    p_add_on VARCHAR(100) DEFAULT 'none',
    p_note VARCHAR(100) DEFAULT 'none',
    p_instructions TEXT DEFAULT 'No instructions'
)
LANGUAGE plpgsql
AS $$
DECLARE
    v_store_id INT;
    v_item_sold INT;
    v_is_product INT;
    v_current_stock INT;
BEGIN
    SELECT store_id INTO v_store_id
    FROM branch
    WHERE branch_id = p_branch_id;

    IF v_store_id IS NULL THEN
        RAISE EXCEPTION 'Branch ID % does not exist.', p_branch_id;
    END IF;

    SELECT COUNT(*) INTO v_item_sold
    FROM sells
    WHERE store_id = v_store_id AND item_id = p_item_id;

    IF v_item_sold = 0 THEN
        RAISE EXCEPTION 'Item % is not sold by Store %.', p_item_id, v_store_id;
    END IF;

    SELECT COUNT(*) INTO v_is_product
    FROM product
    WHERE item_id = p_item_id;

    IF v_is_product > 0 THEN
        SELECT quantityinstock INTO v_current_stock
        FROM stock
        WHERE product_id = p_item_id AND branch_id = p_branch_id;

        IF v_current_stock IS NULL OR v_current_stock < p_quantity THEN
            RAISE EXCEPTION 'Insufficient stock for Product % at Branch %.', p_item_id, p_branch_id;
        END IF;

        UPDATE stock
        SET quantityinstock = quantityinstock - p_quantity,
            status = CASE WHEN (quantityinstock - p_quantity) = 0 THEN 'Out of Stock' ELSE 'In Stock' END
        WHERE product_id = p_item_id AND branch_id = p_branch_id;
    END IF;

    INSERT INTO "ORDER" (order_id, user_id, branch_id, status, payment_method, instructions, ordered_at, service_fee, sub_total, total_amount)
    VALUES (p_order_id, p_user_id, p_branch_id, 'Preparing', p_payment_method, p_instructions, CURRENT_TIMESTAMP, 0.00, 0.00, 0.00);

    INSERT INTO contains (order_id, item_id, add_on, ordered_quantity, note)
    VALUES (p_order_id, p_item_id, p_add_on, p_quantity, p_note);
END;
$$;

CREATE OR REPLACE PROCEDURE update_order_status(
    p_order_id INT,
    p_new_status VARCHAR(50)
)
LANGUAGE plpgsql
AS $$
DECLARE
    v_rider_id INT;
BEGIN
    IF p_new_status NOT IN ('Preparing', 'Out for Delivery', 'Delivered', 'Cancelled') THEN
        RAISE EXCEPTION 'Invalid status: %. Must be Preparing, Out for Delivery, Delivered, or Cancelled.', p_new_status;
    END IF;

    SELECT rider_id INTO v_rider_id
    FROM "ORDER"
    WHERE order_id = p_order_id;

    IF NOT FOUND THEN
        RAISE EXCEPTION 'Order ID % not found.', p_order_id;
    END IF;

    IF p_new_status IN ('Out for Delivery', 'Delivered') AND v_rider_id IS NULL THEN
        RAISE EXCEPTION 'Cannot set Order % to % without an assigned rider.', p_order_id, p_new_status;
    END IF;

    IF p_new_status = 'Delivered' THEN
        UPDATE "ORDER"
        SET status = p_new_status,
            time_delivered = CURRENT_TIME,
            date_delivered = CURRENT_DATE
        WHERE order_id = p_order_id;
    ELSE
        UPDATE "ORDER"
        SET status = p_new_status
        WHERE order_id = p_order_id;
    END IF;
END;
$$;

CREATE OR REPLACE PROCEDURE set_item_out_of_stock(
    p_branch_id INT,
    p_product_id INT
)
LANGUAGE plpgsql
AS $$
BEGIN
    UPDATE stock
    SET quantityinstock = 0,
        status = 'Out of Stock'
    WHERE branch_id = p_branch_id AND product_id = p_product_id;

    IF NOT FOUND THEN
        RAISE EXCEPTION 'Product % is not found in stock for Branch %.', p_product_id, p_branch_id;
    END IF;
END;
$$;

CREATE OR REPLACE PROCEDURE assign_rider_and_dispatch(
    p_order_id INT,
    p_rider_id INT
)
LANGUAGE plpgsql
AS $$
DECLARE
    v_active_deliveries INT;
    v_order_status VARCHAR(50);
BEGIN
    SELECT status INTO v_order_status
    FROM "ORDER"
    WHERE order_id = p_order_id;

    IF NOT FOUND THEN
        RAISE EXCEPTION 'Order ID % does not exist.', p_order_id;
    END IF;

    IF v_order_status <> 'Preparing' THEN
        RAISE EXCEPTION 'Order % cannot be dispatched because its status is %.', p_order_id, v_order_status;
    END IF;

    SELECT COUNT(*) INTO v_active_deliveries
    FROM "ORDER"
    WHERE rider_id = p_rider_id AND status = 'Out for Delivery';

    IF v_active_deliveries > 0 THEN
        RAISE EXCEPTION 'Rider % already has an active Out for Delivery order.', p_rider_id;
    END IF;

    UPDATE "ORDER"
    SET rider_id = p_rider_id,
        status = 'Out for Delivery'
    WHERE order_id = p_order_id;
END;
$$;

-- 5. Indexes (from database/indexes/SQL/indexes_clean.sql)
CREATE INDEX IF NOT EXISTS idx_branch_city ON public.branch USING btree (city);
CREATE INDEX IF NOT EXISTS idx_branch_store_id ON public.branch USING btree (store_id);
CREATE INDEX IF NOT EXISTS idx_order_rider_id ON public."ORDER" USING btree (rider_id);
CREATE INDEX IF NOT EXISTS idx_order_total_amount ON public."ORDER" USING btree (total_amount);
CREATE INDEX IF NOT EXISTS idx_orders_user_id ON public."ORDER" USING btree (user_id);
CREATE INDEX IF NOT EXISTS idx_users_city ON public.user_address USING btree (city);
