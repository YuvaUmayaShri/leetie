-- ──────────────────────────────────────────────────
-- Problem  : 184. Department Highest Salary
-- Difficulty: Medium
-- Tags     : Database
-- Link     : https://leetcode.com/problems/department-highest-salary/
-- Runtime  : 640 ms (beats 84%)
-- Memory   : 0B (beats 100%)
-- Language : mysql
-- Copyright: (c) 2026 YuvaUmayaShri. All rights reserved.
-- Synced by: leetie
-- ──────────────────────────────────────────────────

# Write your MySQL query statement below
SELECT 
    d.name AS Department,
        e.name AS Employee,
            e.salary AS Salary
            FROM 
                Employee e
                JOIN 
                    Department d ON e.departmentId = d.id
                    WHERE 
                        (e.departmentId, e.salary) IN (
                                SELECT 
                                            departmentId, 
                                                        MAX(salary)
                                                                FROM 
                                                                            Employee
                                                                                    GROUP BY 
                                                                                                departmentId
                                                                                                    );
                                                                                                    
