create or replace  view Top_Users As
select user_id ,email,points,preferred_payment_method As pay_method
from users
order by points Desc
Limit 10 ;


select *
from Top_users;


select pay_method,count(*) As total
from Top_users
group by pay_method
order by total DESC;




create  Materialized view user_fav_store AS
with user_store_orders AS(
 select o.user_id,s.store_id,s.name ,count(*)AS Orders_Count
 from "ORDER" o
 join branch b ON b.branch_id=o.branch_id
 join store s ON s.store_id=b.store_id
 group by o.user_id,s.store_id,s.name
 ),
 Fav_store AS(
 select USO.user_id,USO.store_id,USO.name
 from user_store_orders USO
 where uso.Orders_count=(
                select MAX(copied_USO.Orders_count)
				from user_store_orders copied_USO
				where USO.user_id=copied_USO.user_id
     )
 ),
 user_store_items AS(
 select Fs.user_id,FS.store_id,Fs.name,c.item_id,Count(*) AS Item_count
 from Fav_store Fs
 join branch b ON b.store_id=FS.store_id
 join "ORDER" o ON Fs.user_id=o.user_id
              AND o.branch_id=b.branch_id
 
 join contains c ON c.order_id=o.order_id
 group by Fs.user_id,FS.store_id,Fs.name,c.item_id
 
 )

 Select USI.user_id,USI.store_id AS Fav_Store_Id,USI.name AS Fav_Store ,USI.item_id AS Fav_Item
 from user_store_items USI
 where USI.Item_count=(
                      select Max(Copied_USI.Item_count)
					  from user_store_items Copied_USI
					  where USI.user_id=Copied_USI.user_id
					  AND USI.store_id=Copied_USI.store_id
 );

 select *
 from user_fav_store