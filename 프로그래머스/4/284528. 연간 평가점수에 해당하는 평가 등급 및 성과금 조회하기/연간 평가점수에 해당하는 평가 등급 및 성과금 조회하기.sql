SELECT
    EMP_NO,
    EMP_NAME,
    GRADE,
    SAL * BONUS_RATE AS BONUS
FROM (
        SELECT
            EMP_NO,
            EMP_NAME,
            SAL,
            AVG_SCORE,
            CASE
                WHEN AVG_SCORE >= 96 THEN 'S'
                WHEN AVG_SCORE >= 90 THEN 'A'
                WHEN AVG_SCORE >= 80 THEN 'B'
                ELSE 'C'
            END AS GRADE,
            CASE
                WHEN AVG_SCORE >= 96 THEN 0.2
                WHEN AVG_SCORE >= 90 THEN 0.15
                WHEN AVG_SCORE >= 80 THEN 0.1
                ELSE 0
            END AS BONUS_RATE
        FROM (
                SELECT
                    HE.EMP_NO,
                    HE.EMP_NAME,
                    HE.SAL,
                    AVG(SCORE) AS AVG_SCORE
                FROM HR_GRADE HG
                JOIN HR_EMPLOYEES HE ON HG.EMP_NO = HE.EMP_NO
                GROUP BY HE.EMP_NO
            ) AVG_SCORE_TABLE
    ) TBL
ORDER BY EMP_NO ASC
;