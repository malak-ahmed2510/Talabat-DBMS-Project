create or replace Function calculate_total_points(p_order_id int)
returns int
LANGUAGE plpgsql
AS $$
DECLARE
v_user_id int;
v_earned_points int;
v_total_amount int;
v_updated_points int ;
BEGIN
select user_id,total_amount
into v_user_id,v_total_amount
from "ORDER"
where order_id=p_order_id;
if v_user_id is null
then return 0;
end if;
v_earned_points:=floor(coalesce(v_total_amount,0)/100);
update users 
set points=coalesce(points,0) + v_earned_points
where user_id=v_user_id
returning points into v_updated_points;
return  coalesce(v_updated_points,0);
end;
$$;


create or replace Function calculate_time_order(p_order_id int)
returns interval
LANGUAGE plpgsql
AS $$
DECLARE
v_total_time interval;
v_start_hour time;
v_end_hour time;
Begin
select ordered_at ,time_delivered
into v_start_hour,v_end_hour
from "ORDER"
where order_id=p_order_id;
IF v_start_hour IS NULL OR v_end_hour IS NULL THEN
        RETURN '00:00:00'::interval;
    END IF;
v_total_time:=v_end_hour-v_start_hour;
return  coalesce(v_total_time,'00:00:00');
end;
$$;
select calculate_total_points(1), calculate_time_order(1);

    