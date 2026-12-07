-- Quiz
-- 1 c
-- 2 b
-- 3 b
-- 4 c
-- 5 c
-- 6 b
-- 7 b
-- 8 c
-- 9 c
-- 10 c

-- Part 5 – Day 90 practical assignment
-- Task 1 – Basic SELECT

-- Retrieve all columns from dml_practice.
SELECT *
FROM dml_practice;

-- Retrieve only employee_name and salary.
SELECT 
    employee_name,
    salary
FROM dml_practice;

-- Retrieve employee_id, employee_name and department.
SELECT
    employee_id,
    employee_name,
    department
FROM dml_practice;

-- Retrieve only the phone column.
SELECT 
    phone
FROM dml_practice;

-- Task 2 – Aliases

-- Display employee_name as name.
-- Display salary as monthly_salary.
-- Display employee_id as id and employee_name as employee_name.
SELECT
    employee_id AS id,
    employee_name AS name,
    salary AS monthly_salary,
    employee_name AS employee_name
FROM dml_practice;

-- Explain whether an alias permanently changes the original column name
-- No, it does not modify the original column name
-- its just for understanding result properly


-- Task 3 – DISTINCT

-- Display all unique departments.
SELECT DISTINCT department
FROM dml_practice;


-- Display all unique active-status values.
SELECT DISTINCT is_active
FROM dml_practice;


-- Display unique combinations of department and active status.
SELECT DISTINCT department, is_active
FROM dml_practice;


-- Explain why SELECT DISTINCT department, is_active can return multiple rows for the same department.
-- because it does not work on single columns
-- it check both dept and status need to unique
-- even if lets say IT dept comes twice but 0 & 1 
-- that's different


-- Task 4 – Calculated columns 

-- 1. Display employee name and salary.
SELECT 
    employee_name AS name,
    salary
FROM dml_practice;


-- 2. Display employee name and annual salary (salary * 12).
SELECT
    employee_name AS name,
    salary * 12 AS annual_salary
FROM dml_practice;

-- 3. Display employee name and salary increased by 5000, using the alias revised_salary.
SELECT
    employee_name AS name,
    (salary + 5000) AS revised_salary
FROM dml_practice;

-- 4. Explain whether these calculated values are saved permanently in the table.
-- No, they are not saved
-- these are just for visual result
-- nothing is saved in the db


-- Task 5 – Practical MySQL execution
USE employee_management_db;

-- 101	Rahul	52000.00	IT	1	9876543210
-- 102	Priya	59000.00	IT	1	9876543211
-- 103	Amit	60000.00	Finance	0	9999999999
-- 105	Mandy	49000.00	IT	1	8888888888
SELECT *
FROM dml_practice;

-- Rahul	52000.00
-- Priya	59000.00
-- Amit	60000.00
-- Mandy	49000.00
SELECT employee_name, salary
FROM dml_practice;

-- IT
-- Finance
SELECT DISTINCT department
FROM dml_practice;

-- IT	1
-- Finance	0
SELECT DISTINCT department, is_active
FROM dml_practice;

-- Rahul	624000.00
-- Priya	708000.00
-- Amit	720000.00
-- Mandy	588000.00
SELECT
    employee_name,
    salary * 12 AS annual_salary
FROM dml_practice;

-- 2
SELECT COUNT(DISTINCT department) AS total_departments
FROM dml_practice;


-- Task 6 – Real-world scenarios

-- Why is selecting only required columns usually better than SELECT * in a production application?
-- it increase performance and faster operation
-- unnecessary retrieval may hog the performance

-- If three employees work in IT, how many IT rows will SELECT DISTINCT department FROM employees return?
-- 1

-- Does SELECT DISTINCT department, salary FROM employees guarantee one row per department? Explain.
-- no, we can two same department but different
-- salary
-- our constraint is the combination should 
-- be unique not the individual ones

-- Why should an application use ORDER BY if it needs employees displayed alphabetically?
-- because select does not guarantee it
-- for precaution we should use order by

-- Bonus

-- 101	IT	50000
-- 103	IT	60000
-- 104	HR	50000
-- the result is the combo of both department and salary
-- unique values even though the department is same
--- but the salary is unique
-- SELECT DISTINCT department, salary
-- FROM employees;