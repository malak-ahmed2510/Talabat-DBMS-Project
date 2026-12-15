--P.1: Placing an Order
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
    -- finding the store of this branch
    SELECT store_id INTO v_store_id
    FROM branch
    WHERE branch_id = p_branch_id;

    IF v_store_id IS NULL THEN
        RAISE EXCEPTION 'Branch ID % does not exist.', p_branch_id;
    END IF;

    -- the store sells this item?
    SELECT COUNT(*) INTO v_item_sold
    FROM item_store
    WHERE store_id = v_store_id AND item_id = p_item_id;

    IF v_item_sold = 0 THEN
        RAISE EXCEPTION 'Item % is not sold by Store %.', p_item_id, v_store_id;
    END IF;

    -- this item is not a Prepared Item?
    SELECT COUNT(*) INTO v_is_product
    FROM product
    WHERE product_item_id = p_item_id;

    IF v_is_product > 0 THEN
        SELECT quantity_in_stock INTO v_current_stock
        FROM stock
        WHERE product_id = p_item_id AND branch_id = p_branch_id;

        IF v_current_stock IS NULL OR v_current_stock < p_quantity THEN
            RAISE EXCEPTION 'Insufficient stock for Product % at Branch %.', p_item_id, p_branch_id;
        END IF;

        -- decremint the stock and update status to out of stock if it==0
        UPDATE stock
        SET quantity_in_stock = quantity_in_stock - p_quantity,
            status = CASE WHEN (quantity_in_stock - p_quantity) = 0 THEN 'Out of Stock' ELSE 'In Stock' END
        WHERE product_id = p_item_id AND branch_id = p_branch_id;
    END IF;

    
    INSERT INTO orders (order_id, user_id, branch_id, status, payment_method, instructions)
    VALUES (p_order_id, p_user_id, p_branch_id, 'Preparing', p_payment_method, p_instructions);

    -- Insert the items that are ordered
    INSERT INTO item_order (order_id, item_id, add_on, ordered_quantity, note)
    VALUES (p_order_id, p_item_id, p_add_on, p_quantity, p_note);
END;
$$;








-- P.2: changing order status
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
    FROM orders
    WHERE order_id = p_order_id;

    IF NOT FOUND THEN
        RAISE EXCEPTION 'Order ID % not found.', p_order_id;
    END IF;

    IF p_new_status IN ('Out for Delivery', 'Delivered') AND v_rider_id IS NULL THEN
        RAISE EXCEPTION 'Cannot set Order % to % without an assigned rider.', p_order_id, p_new_status;
    END IF;

    -- Update status " delivery time/date if order Delivered"
    IF p_new_status = 'Delivered' THEN
        UPDATE orders
        SET status = p_new_status,
            time_delivered = CURRENT_TIME,
            date_delivered = CURRENT_DATE
        WHERE order_id = p_order_id;
    ELSE
        UPDATE orders
        SET status = p_new_status
        WHERE order_id = p_order_id;
    END IF;
END;
$$;






-- P.3: Item Out of Stock (qty = 0)
CREATE OR REPLACE PROCEDURE set_item_out_of_stock(
    p_branch_id INT,
    p_product_id INT
)
LANGUAGE plpgsql
AS $$
BEGIN
    UPDATE stock
    SET quantity_in_stock = 0,
        status = 'Out of Stock'
    WHERE branch_id = p_branch_id AND product_id = p_product_id;

    IF NOT FOUND THEN
        RAISE EXCEPTION 'Product % is not found in stock for Branch %.', p_product_id, p_branch_id;
    END IF;
END;
$$;






-- P.4: Assigning a Driver and Dispatching an Order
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
    FROM orders
    WHERE order_id = p_order_id;

    IF NOT FOUND THEN
        RAISE EXCEPTION 'Order ID % does not exist.', p_order_id;
    END IF;

    IF v_order_status <> 'Preparing' THEN
        RAISE EXCEPTION 'Order % cannot be dispatched because its status is %.', p_order_id, v_order_status;
    END IF;

   
    -- rider cannot have more than 1 'Out for Delivery' order at once
    SELECT COUNT(*) INTO v_active_deliveries
    FROM orders
    WHERE rider_id = p_rider_id AND status = 'Out for Delivery';

    IF v_active_deliveries > 0 THEN
        RAISE EXCEPTION 'Rider % already has an active Out for Delivery order.', p_rider_id;
    END IF;

    -- Assign rider and dispatch order
    UPDATE orders
    SET rider_id = p_rider_id,
        status = 'Out for Delivery'
    WHERE order_id = p_order_id;
END;
$$;