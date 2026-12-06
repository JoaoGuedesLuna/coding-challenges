-- Platform: HackerRank
-- Challenge: Weather Observation Station 20
-- Problem: https://www.hackerrank.com/challenges/weather-observation-station-20/problem?isFullScreen=true
-- Author: João Guedes (https://github.com/JoaoGuedesLuna)

-- SELECT
--     CAST(ROUND(s.lat_n,  4) AS DECIMAL(10, 4))
-- FROM station s;

WITH ordered_latitudes AS (
    SELECT
        s.lat_n,
        ROW_NUMBER() OVER (ORDER BY s.lat_n) AS row_number,
        COUNT(*) OVER() AS total_rows
    FROM station s
)

SELECT
    CAST(ROUND(ol.lat_n,  4) AS DECIMAL(10, 4))
FROM ordered_latitudes ol
WHERE ol.row_number
    BETWEEN INTEGER((total_rows + 1) / 2)
    AND INTEGER((total_rows + 2) / 2);
