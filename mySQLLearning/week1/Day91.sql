-- Quiz
-- Q1. Which clause is used to filter rows in a SELECT statement?
-- b

-- Q2. What does salary >= 50000 mean?
-- c

-- Q3. Which operator requires both conditions to be TRUE?
-- c

-- Q4. Which query retrieves employees from IT or HR?
-- b

-- Q5. What does BETWEEN 100 AND 500 include?
-- a

-- Q6. What does LIKE 'R%' match?
-- c

-- Q7. What does LIKE 'A__' match?
-- b

-- Q8. Which condition correctly retrieves NULL phone values?
-- c

-- Q9. What is the precedence between AND and OR?
-- b

-- Q10. Which approach is safer for user-provided filter values in JDBC?
-- a

-- Part 4 – Day 91 practical assignment

-- Task 1 – Comparison operators

-- Employees earning more than ₹50,000.
SELECT * 
FROM dml_practice
WHERE salary > 50000;

-- Employees earning less than ₹55,000.
SELECT * 
FROM dml_practice
WHERE salary < 55000;

-- Employees earning exactly ₹52,000.
SELECT *
FROM dml_practice
WHERE salary = 52000;

-- Employees whose salary is greater than or equal to ₹50,000.
SELECT *
FROM dml_practice
WHERE salary >= 50000;

-- Employees who are not in the IT department.
SELECT *
FROM dml_practice
WHERE NOT department = 'IT';

-- Task 2 – Logical operators

-- Active IT employees.
SELECT *
FROM dml_practice
WHERE is_active = TRUE
AND department = 'IT';

-- Employees working in IT OR Finance.
SELECT *
FROM dml_practice
WHERE department IN ('IT', 'Finance');

-- Employees earning more than ₹50,000 AND working in IT.
SELECT *
FROM dml_practice
WHERE salary > 50000
AND department = 'IT';

-- Employees who are inactive OR earning less than ₹50,000.
SELECT *
FROM dml_practice
WHERE is_active = FALSE
OR salary < 50000;

-- Employees who are NOT active.
SELECT *
FROM dml_practice
WHERE NOT is_active = TRUE;

-- Task 3 – BETWEEN and IN

-- Retrieve employees earning between ₹49,000 and ₹60,000.
SELECT *
FROM dml_practice
WHERE salary BETWEEN 49000 AND 60000;

-- Retrieve employees earning outside that range.
SELECT *
FROM dml_practice
WHERE salary NOT BETWEEN 49000 and 60000;

-- Retrieve employees belonging to IT, Finance, or HR using IN.
SELECT *
FROM dml_practice
WHERE department IN ('IT', 'Finance', 'HR');

-- Retrieve employees whose employee IDs are 101, 103, or 105 using IN.
SELECT *
from dml_practice
WHERE employee_id IN (101,103, 105);

-- Task 5 – NULL and combined conditions

-- Retrieve employees whose phone is NULL.
SELECT *
FROM dml_practice
WHERE phone IS NULL;

-- Retrieve employees whose phone is NOT NULL.
SELECT *
FROM dml_practice
WHERE phone IS NOT NULL;

-- Retrieve active employees in IT or Finance using parentheses.
SELECT * 
FROM dml_practice
WHERE is_active = TRUE
AND (department IN ('IT', 'Finance'));

-- Retrieve employees earning more than ₹50,000 and either working in IT or Finance.
SELECT * 
FROM dml_practice
WHERE salary > 50000
AND (department IN ('IT', 'Finance'));

-- Task 6 – Practical execution and explanations

SELECT *
FROM dml_practice
WHERE department = 'IT';

SELECT *
FROM dml_practice
WHERE salary BETWEEN 49000 AND 60000;

SELECT *
FROM dml_practice
WHERE department IN ('IT', 'Finance');

SELECT *
FROM dml_practice
WHERE employee_name LIKE 'R%';

SELECT *
FROM dml_practice
WHERE is_active = 1
AND salary > 50000;


Submit their outputs and explain:

-- - Why does phone = NULL not work correctly?
-- because we are doing operation on the null which is not valid that's why we should use IS

-- - What is the difference between AND and OR?
-- for and operator both the condition should be true whereas from the or operator only one condition needs to be true

-- - Why should parentheses be used when combining AND and OR?
-- - if not used the result would not come accordingly for proper segregation and semantic of the CONDITION

-- Bonus

-- Are active, AND
SELECT * 
FROM employee
WHERE is_active = TRUE
AND salary > 50000
AND (department IN ('IT', 'Finance'));

-- Then explain why the parentheses are important.
-- again for proper execution of the sql and getting the proper result with properly applying the conditions

-- Correction 1 – Task 4: LIKE

-- 1. Names starting with R
SELECT *
FROM dml_practice
WHERE employee_name LIKE 'R%';

-- 2. Names ending with a
SELECT *
FROM dml_practice
WHERE employee_name LIKE '%a';

-- 3. Names containing h
SELECT *
FROM dml_practice
WHERE employee_name LIKE '%h%';

-- 4. Names with exactly five characters
SELECT *
FROM dml_practice
WHERE employee_name LIKE '_____';

-- 5. Names not starting with M
SELECT *
FROM dml_practice
WHERE employee_name NOT LIKE 'M%';

-- Correction 2 – Task 5: Combined conditions

-- 1. Active employees in IT
SELECT *
FROM dml_practice
WHERE is_active = TRUE
AND department = 'IT';

-- 2. Active employees in IT or Finance
SELECT *
FROM dml_practice
WHERE is_active = TRUE
AND (department IN ('IT', 'Finance'));

-- 3. Employees earning more than 50000 and belonging to IT or Finance
SELECT *
FROM dml_practice
WHERE salary > 50000
AND (department IN ('IT', 'Finance'));


-- Correction 3 – Explain AND versus OR
in and operator check if both the conditions are true or not then it lets u perform something whereas in or only one condition needs to satisfied as true