# Write your MySQL query statement below
SELECT name as Customers from Customers as c

LEFT JOIN Orders as o On c.id = o.customerId 
where  o.customerId IS NULL  ;

