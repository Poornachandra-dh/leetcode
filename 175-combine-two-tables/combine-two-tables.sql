# Write your MySQL query statement below
Select firstName ,lastName , city , state  from Person as p
LEFT JOIN Address as a ON p.personId = a.personId ;