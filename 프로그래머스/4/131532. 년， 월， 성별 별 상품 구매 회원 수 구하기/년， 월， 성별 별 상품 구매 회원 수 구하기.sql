SELECT
    YEAR,
    MONTH,
    GENDER,
    COUNT(USER_ID)
FROM (
        SELECT
            YEAR,
            MONTH,
            GENDER,
            USER_ID
        FROM (
                SELECT
                    UI.USER_ID,
                    UI.GENDER,
                    OS.SALES_DATE,
                    YEAR(OS.SALES_DATE) AS YEAR,
                    MONTH(OS.SALES_DATE) AS MONTH
                FROM USER_INFO UI
                JOIN ONLINE_SALE OS ON UI.USER_ID = OS.USER_ID
                WHERE GENDER IS NOT NULL
            ) TBL
        GROUP BY YEAR, MONTH, GENDER, USER_ID
    ) TTBL
GROUP BY YEAR, MONTH, GENDER
ORDER BY YEAR ASC, MONTH ASC, GENDER ASC
;