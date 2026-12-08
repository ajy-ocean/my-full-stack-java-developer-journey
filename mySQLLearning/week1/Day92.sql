-- Task 1 – Basic sorting

-- Display all employees sorted by name ascending.
SELECT employee_name
FROM dml_practice
ORDER BY employee_name;

-- Display all employees sorted by salary descending.
SELECT employee_name, salary
FROM dml_practice
ORDER BY salary DESC;

-- Display all employees sorted by employee ID descending.
SELECT employee_id, employee_name
FROM dml_practice
ORDER BY employee_id DESC;

-- Task 2 – Multiple-column sorting

-- Sort employees by department ascending and salary descending.
SELECT *
FROM dml_practice
ORDER BY department ASC, salary DESC;

-- Sort employees by active status descending and name ascending.
SELECT *
FROM dml_practice
ORDER BY is_active DESC, employee_name ASC;

-- Sort employees by department ascending, then employee name descending.
SELECT *
FROM dml_practice
ORDER BY department ASC, employee_name DESC;

-- Task 3 – WHERE with ORDER BY

-- Retrieve active employees sorted by salary descending.
SELECT *
FROM dml_practice
WHERE is_active = TRUE
ORDER BY salary DESC;

-- Retrieve IT employees sorted alphabetically.
SELECT *
FROM dml_practice
WHERE department = 'IT'
ORDER BY employee_name ASC;

-- Retrieve employees earning more than 50000, sorted by salary descending.
SELECT *
FROM dml_practice
WHERE salary > 50000
ORDER BY salary DESC;

-- Task 4 – LIMIT

-- Retrieve the first two employees ordered by employee ID ascending.
SELECT *
FROM dml_practice
ORDER BY employee_id
LIMIT 2;

-- Retrieve the two highest-paid employees.
SELECT *
FROM dml_practice
ORDER BY salary DESC
LIMIT 2;

-- Retrieve the three lowest-paid employees.
SELECT *
FROM dml_practice
ORDER BY salary ASC
LIMIT 3;

-- Retrieve the highest-paid active employee.
SELECT *
FROM dml_practice
WHERE is_active = TRUE
ORDER BY salary DESC
LIMIT 1;

-- Task 5 – OFFSET and pagination

-- Write the query for page 1 with page size 10.
SELECT *
FROM dml_practice
ORDER BY employee_id ASC
LIMIT 10 OFFSET 0;

-- Write the query for page 2 with page size 10.
SELECT *
FROM dml_practice
ORDER BY employee_id
LIMIT 10 OFFSET 10;

-- Write the query for page 5 with page size 10.
SELECT *
FROM dml_practice
ORDER BY employee_id ASC
LIMIT 10 OFFSET 40;

-- Calculate the OFFSET for page 8 with page size 20.
-- offset = (pageNumber - 1) * pageSize
--        = (8 - 1) * 20
--        = 140
SELECT * 
FROM dml_practice
ORDER BY employee_id ASC
LIMIT 5 OFFSET 10;

-- Explain the pagination formula.
-- the pagination formula is pageNumber - 1 times pageSize

-- Task 6 – Real-world scenarios

-- Display the top three highest-paid active IT employees.
SELECT *
FROM dml_practice
WHERE department = 'IT' AND is_active = TRUE
ORDER BY salary DESC
LIMIT 3;

-- Display the five most recently joined employees, using joining_date.
SELECT *
FROM dml_practice
ORDER BY joining_date DESC
LIMIT 5;

-- Display employees with salary between 40000 and 60000, sorted by salary ascending.
SELECT *
FROM dml_practice
WHERE salary >= 40000 AND salary <= 60000
ORDER BY salary ASC;

-- Display the second and third highest-paid employees.
SELECT *
FROM dml_practice
ORDER BY salary DESC
LIMIT 2 OFFSET 1;

-- Display employees alphabetically, but show only the first three
SELECT *
FROM dml_practice
ORDER BY employee_name ASC
LIMIT 3;

-- Bonus
-- A Spring Boot application receives the following request:
-- GET /api/employees?page=3&size=5

-- Calculate the OFFSET.
-- offset = (pageNumber- 1) * pageSize
--        = (3 - 1) * 5
--        = 10

-- Write the corresponding MySQL query, sorted by employee ID ascending.
SELECT * 
FROM dml_practice
ORDER BY employee_id ASC;

-- Explain why a stable sorting column is important for pagination.
because although we can limit that rows in the
ui but if they are not sorted then it creates 
confusion for user 