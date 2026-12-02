select * from Employees
 where salary > 
 (select AVG(salary)
  from Employees);