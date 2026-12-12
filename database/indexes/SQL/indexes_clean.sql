-- Clean Index Creation Script for Talabat (extracted from talabate_indexes.sql)

CREATE INDEX IF NOT EXISTS idx_branch_city ON public.branch USING btree (city);
CREATE INDEX IF NOT EXISTS idx_branch_store_id ON public.branch USING btree (store_id);
CREATE INDEX IF NOT EXISTS idx_order_rider_id ON public."ORDER" USING btree (rider_id);
CREATE INDEX IF NOT EXISTS idx_order_total_amount ON public."ORDER" USING btree (total_amount);
CREATE INDEX IF NOT EXISTS idx_orders_user_id ON public."ORDER" USING btree (user_id);
CREATE INDEX IF NOT EXISTS idx_users_city ON public.user_address USING btree (city);
