SELECT first_name || ' ' || last_name 직원명
FROM employees
WHERE MANAGER_ID IS NULL;