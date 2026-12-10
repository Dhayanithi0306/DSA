# Write your MySQL query statement below
select b.product_id ,
    round(
        coalesce(
            sum(a.units*b.price) / sum(a.units) ,0) ,2 ) average_price
    from Prices b left join UnitsSold a on a.product_id = b.product_id
    and a.purchase_date between b.start_date and b.end_date
    group by b.product_id 