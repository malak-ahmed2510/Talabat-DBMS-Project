-- Flyway Migration V2: Advanced Database Objects & Optimization
-- Includes the team's Views, Materialized Views, Functions, Procedures, and Indexes.

-- 1. View (from database/views/SQL/top_users_view.sql)
CREATE OR REPLACE VIEW Top_Users AS
SELECT user_id, email, points, preferred_payment_method AS pay_method
FROM users
ORDER BY points DESC
LIMIT 10;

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

-- 4. Stored Procedure
-- TODO: Add CREATE OR REPLACE PROCEDURE ... here once implemented in database/procedures/.

-- 5. Indexes (from database/indexes/SQL/indexes_clean.sql)
CREATE INDEX IF NOT EXISTS idx_branch_city ON public.branch USING btree (city);
CREATE INDEX IF NOT EXISTS idx_branch_store_id ON public.branch USING btree (store_id);
CREATE INDEX IF NOT EXISTS idx_order_rider_id ON public."ORDER" USING btree (rider_id);
CREATE INDEX IF NOT EXISTS idx_order_total_amount ON public."ORDER" USING btree (total_amount);
CREATE INDEX IF NOT EXISTS idx_orders_user_id ON public."ORDER" USING btree (user_id);
CREATE INDEX IF NOT EXISTS idx_users_city ON public.user_address USING btree (city);
