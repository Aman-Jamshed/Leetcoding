# Write your MySQL query statement below

select d.name as Department, e.name as Employee, e.salary from Employee as e, Department as d where e.departmentId = d.id and (e.departmentId, salary) in (select departmentId, MAX(salary) from employee GROUP BY departmentId) ;
