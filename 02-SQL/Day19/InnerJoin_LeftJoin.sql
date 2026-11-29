-- SQLite: Run Query

-- DAY 19: INNER JOIN AND LEFT JOIN

CREATE TABLE Employee (
    EmpID INTEGER,
    Name TEXT,
    DeptID INTEGER,
    Salary INTEGER
);

INSERT INTO Employee VALUES
(1, 'Arun', 10, 50000),
(2, 'Priya', 20, 60000),
(3, 'Ravi', 30, 70000),
(4, 'Sita', 40, 55000),
(5, 'Kiran', 10, 65000);

CREATE TABLE Department (
    DeptID INTEGER,
    Department TEXT
);

INSERT INTO Department VALUES
(10, 'IT'),
(20, 'HR'),
(30, 'Finance'),
(50, 'Marketing');