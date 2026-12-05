-- Platform: HackerRank
-- Challenge: Binary Tree Nodes
-- Problem: https://www.hackerrank.com/challenges/binary-search-tree-1/problem?isFullScreen=true
-- Author: João Guedes (https://github.com/JoaoGuedesLuna)

SELECT
    t.n,
    CASE
        WHEN t.p IS NULl THEN 'Root'
        WHEN NOT EXISTS(
            SELECT 1
            FROM bst c
            WHERE c.p = t.n
        ) THEN 'Leaf'
        ELSE 'Inner'
    END AS node_type
FROM bst t
ORDER BY t.n;
