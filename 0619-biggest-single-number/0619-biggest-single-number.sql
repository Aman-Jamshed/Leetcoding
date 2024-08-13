# Write your MySQL query statement below
-- select num, COUNT(num) as cnum from MyNumbers GROUP BY(num) HAVING cnum=1;

select MAX(num) as num from (select num from MyNumbers GROUP BY(num) HAVING COUNT(num)=1) as temp;