# Write your MySQL query statement below
SELECT email FROM PERSON P GROUP BY email HAVING COUNT(email)>1;