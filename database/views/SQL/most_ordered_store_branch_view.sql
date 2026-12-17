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

SELECT *
FROM Most_ordered_store_branch;
