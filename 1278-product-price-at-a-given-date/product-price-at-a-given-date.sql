# Write your MySQL query statement below
with cte as (
    select product_id , new_price as price from (
    select product_id , new_price , row_number() over( 
        partition by product_id 
        order by change_date desc 
    ) as rn from Products where change_date <= '2019-08-16' 
    ) t where rn = 1
)    
select distinct p.product_id , coalesce(c.price,10) as price
from Products p left join cte c on p.product_id = c.product_id