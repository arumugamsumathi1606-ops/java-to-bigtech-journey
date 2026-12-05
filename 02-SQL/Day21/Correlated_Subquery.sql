select e1.Name, e1.Salary, e1.Dept ID
from Employees e1
where e1.Salary > (select avg(e2.Salary)
                   from Employees e2
                   where e2.Dept ID = e1.Dept ID);