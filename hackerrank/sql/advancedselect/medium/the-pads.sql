-- Platform: HackerRank
-- Challenge: The PADS
-- Problem: https://www.hackerrank.com/challenges/the-pads/problem?isFullScreen=true
-- Author: João Guedes (https://github.com/JoaoGuedesLuna)

SELECT
    o.name || '(' || SUBSTR(o.occupation, 1, 1) || ')'
FROM occupations o
ORDER BY o.name;

SELECT
    'There are a total of ' || COUNT(*) || ' ' || LOWER(Occupation) || 's.'
FROM occupations o
GROUP BY o.occupation
ORDER BY COUNT(*), o.occupation;
