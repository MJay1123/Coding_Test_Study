SELECT
    CAR_ID,
    CAR_TYPE,
    FEE
FROM (
        SELECT
            CAR_ID,
            CRCC.CAR_TYPE,
            DAILY_FEE,
            OPTIONS,
            CRCDP.DURATION_TYPE,
            CRCDP.DISCOUNT_RATE,
            DAILY_FEE * 30 * (100 - CRCDP.DISCOUNT_RATE) / 100 AS FEE
        FROM CAR_RENTAL_COMPANY_CAR CRCC
        JOIN CAR_RENTAL_COMPANY_DISCOUNT_PLAN CRCDP ON CRCC.CAR_TYPE = CRCDP.CAR_TYPE
        WHERE CRCDP.DURATION_TYPE = '30일 이상'
     ) MONTH_CAR_RENTAL
WHERE
CAR_TYPE IN ('세단', 'SUV')
AND CAR_ID NOT IN (
                        SELECT
                            CAR_ID
                        FROM CAR_RENTAL_COMPANY_RENTAL_HISTORY
                        WHERE
                        START_DATE <= '2022-11-30' AND END_DATE >= '2022-11-01'
                    )
AND FEE >= 500000 AND FEE < 2000000
ORDER BY FEE DESC, CAR_TYPE ASC, CAR_ID DESC
;