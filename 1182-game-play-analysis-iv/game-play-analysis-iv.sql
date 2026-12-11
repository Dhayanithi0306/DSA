# Write your MySQL query statement below
with cte as (
    select player_id,event_date, 
    row_number() 
    over( 
        partition by player_id 
        order by event_date
    ) as rn from Activity
) 
select round(
    count(distinct a.player_id) / (select count(distinct player_id) from Activity) ,2 ) as fraction
    from cte a join cte b on a.player_id = b.player_id  and datediff(b.event_date,a.event_date) = 1 
    where a.rn = 1 and b.rn = 2  ;