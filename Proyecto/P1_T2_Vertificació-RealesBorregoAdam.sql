SELECT 
    cm.CODI_COMPONENT,
    cm.PREU_MIG AS cm_preu_mig,
    (
        SELECT NVL(AVG(c.PREU),0)
        FROM COMPRES c
        WHERE c.CODI_COMPONENT = cm.CODI_COMPONENT
    ) AS preu_mig_esperat
FROM COMPONENT cm;