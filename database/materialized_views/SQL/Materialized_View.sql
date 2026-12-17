CREATE MATERIALIZED VIEW user_fav_store AS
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

SELECT *
FROM user_fav_store;
