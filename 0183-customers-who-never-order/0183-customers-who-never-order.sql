# Write your MySQL query statement below
select t.name as Customers from(
select name ,customerId 
from Customers c 
left join Orders o 
on o.customerId =c.id
) as t
where t.customerId is null;