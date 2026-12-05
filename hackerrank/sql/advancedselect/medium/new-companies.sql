-- Platform: HackerRank
-- Challenge: New Companies
-- Problem: https://www.hackerrank.com/challenges/the-company/problem?isFullScreen=true
-- Author: João Guedes (https://github.com/JoaoGuedesLuna)

SELECT
    c.company_code,
    c.founder,
    (
        SELECT COUNT(DISTINCT lm.lead_manager_code)
        FROM Lead_Manager lm
        WHERE lm.company_code = c.company_code
    ) AS total_lead_managers,
    (
        SELECT COUNT(DISTINCT sm.senior_manager_code)
        FROM Senior_Manager sm
        WHERE sm.company_code = c.company_code
    ) AS total_senior_managers,
    (
        SELECT COUNT(DISTINCT m.manager_code)
        FROM Manager m
        WHERE m.company_code = c.company_code
    ) AS total_managers,
    (
        SELECT COUNT(DISTINCT e.employee_code)
        FROM Employee e
        WHERE e.company_code = c.company_code
    ) AS total_employees
FROM Company c
ORDER BY c.company_code;
