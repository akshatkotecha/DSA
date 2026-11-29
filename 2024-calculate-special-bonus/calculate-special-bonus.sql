# Write your MySQL query statement below
SELECT EMPLOYEE_ID,if(EMPLOYEE_ID%2 =1 and name not like 'M%',salary,0) as bonus from employees order by employee_id;