# Write your MySQL query statement below
SELECT firstName, lastName, city, state 
FROM Person Left join 
Address on
Person.personId= Address.personId