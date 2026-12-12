# Write your MySQL query statement below
-- Using Join
-- select e1.employee_id 
-- from Employees e1 left join Employees e2 on e1.manager_id = e2.employee_id 
-- WHERE e1.salary < 30000 AND e2.employee_id IS NULL AND e1.manager_id IS NOT NULL
-- ORDER BY e1.employee_id;
-- Using SubQuery
select employee_id from Employees where manager_id not in (select Employee_id from Employees ) and salary < 30000 order by employee_id;