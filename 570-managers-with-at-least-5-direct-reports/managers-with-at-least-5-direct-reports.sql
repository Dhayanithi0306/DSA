# Write your MySQL query statement below
select e.name from employee e
where (select count(e2.managerId) from employee e2 where e.id = e2.managerId)>= 5;