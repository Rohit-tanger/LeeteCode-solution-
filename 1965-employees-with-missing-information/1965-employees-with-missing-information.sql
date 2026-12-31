# Write your MySQL query statement below
# Write your MySQL query statement below
((SELECT e.employee_id  as employee_id
FROM
Employees as e
WHERE e.employee_id NOT IN (
    SELECT s.employee_id
    FROM Salaries as s
))

UNION ALL

(SELECT s.employee_id  as employee_id
FROM
Salaries as s
WHERE s.employee_id NOT IN (
    SELECT e.employee_id
    FROM Employees as e
)))
ORDER BY employee_id