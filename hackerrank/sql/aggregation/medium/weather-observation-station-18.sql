-- Platform: HackerRank
-- Challenge: Weather Observation Station 18
-- Problem: https://www.hackerrank.com/challenges/weather-observation-station-18/problem?isFullScreen=true
-- Author: João Guedes (https://github.com/JoaoGuedesLuna)

SELECT
    CAST(
            ROUND(
                    ABS(MIN(s.lat_n) - MAX(s.lat_n)) + ABS(MIN(s.long_w) - MAX(s.long_w)),
                    4
            ) AS DECIMAL(10, 4)
    )
FROM station s;
