-- Platform: HackerRank
-- Challenge: Weather Observation Station 19
-- Problem: https://www.hackerrank.com/challenges/weather-observation-station-19/problem?isFullScreen=true
-- Author: João Guedes (https://github.com/JoaoGuedesLuna)

SELECT
    CAST(
            ROUND(
                    SQRT(POWER(MIN(s.lat_n) - MAX(s.lat_n), 2) + POWER(MIN(s.long_w) - MAX(s.long_w), 2)),
                    4
            ) AS DECIMAL(10, 4)
    )
FROM station s;
