<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT DISTINCT A.REF_NO, A.ISIN, A.CAP_INC_DATE, A.TRANS_DATE, A.MBR_ID, A.OP_STAT FROM 
(SELECT RU_REFNO as REF_NO, ISIN, TO_CHAR(RU_INFO.CAP_INC_DATE, 'YYYYMMDD') as CAP_INC_DATE, TO_CHAR(RU_INFO.TRANS_DATE,'YYYYMMDD') as TRANS_DATE, MEMBERS.MBR_ID as MBR_ID, RU_INFO.OP_STAT OP_STAT 
FROM SEC_RU_INFOS RU_INFO, ISINS_MICS IM, ISINS ISN, SEC_RU_INFO_DIVIDENT, MEMBERS 
WHERE RU_INFO.ISIN_MIC_OID = IM.OBJID
AND MEMBERS.OBJID = RU_INFO.MBR_ID_OID
AND IM.ISIN_OID = ISN.OBJID 
AND (RU_INFO.OBJID = SEC_RU_INFO_DIVIDENT.RU_INFOS_OID)
AND ISN.ISIN LIKE ? 
AND (RU_REFNO = ? OR ? IS NULL)
AND (MEMBERS.MBR_ID = ? OR ? IS NULL)
UNION ALL
SELECT RU_REFNO as REF_NO, ISIN, TO_CHAR(RU_INFO.CAP_INC_DATE, 'YYYYMMDD') as CAP_INC_DATE, TO_CHAR(RU_INFO.TRANS_DATE,'YYYYMMDD') as TRANS_DATE, MEMBERS.MBR_ID as MBR_ID ,RU_INFO.OP_STAT OP_STAT
FROM SEC_RU_INFOS RU_INFO, ISINS_MICS IM, ISINS ISN,  SEC_RU_INFO_WOP, MEMBERS 
WHERE RU_INFO.ISIN_MIC_OID = IM.OBJID
AND MEMBERS.OBJID = RU_INFO.MBR_ID_OID
AND IM.ISIN_OID = ISN.OBJID 
AND (RU_INFO.OBJID =  SEC_RU_INFO_WOP.RU_INFOS_OID)
AND ISN.ISIN LIKE ? 
AND (RU_REFNO = ? OR ? IS NULL)
AND (MEMBERS.MBR_ID = ? OR ? IS NULL)
UNION ALL 
SELECT RU_REFNO as REF_NO, ISIN, TO_CHAR(RU_INFO.CAP_INC_DATE, 'YYYYMMDD') as CAP_INC_DATE, TO_CHAR(RU_INFO.TRANS_DATE,'YYYYMMDD') as TRANS_DATE, MEMBERS.MBR_ID as MBR_ID, RU_INFO.OP_STAT OP_STAT 
FROM SEC_RU_INFOS RU_INFO, ISINS_MICS IM, ISINS ISN,  SEC_RU_INFO_WP, MEMBERS 
WHERE RU_INFO.ISIN_MIC_OID = IM.OBJID
AND MEMBERS.OBJID = RU_INFO.MBR_ID_OID
AND IM.ISIN_OID = ISN.OBJID 
AND (RU_INFO.OBJID =  SEC_RU_INFO_WP.RU_INFOS_OID)
AND ISN.ISIN LIKE ? 
AND (RU_REFNO = ? OR ? IS NULL)
AND (MEMBERS.MBR_ID = ? OR ? IS NULL)
UNION ALL 
SELECT RU_REFNO as REF_NO, ISIN, TO_CHAR(RU_INFO.CAP_INC_DATE, 'YYYYMMDD') as CAP_INC_DATE, TO_CHAR(RU_INFO.TRANS_DATE,'YYYYMMDD') as TRANS_DATE, MEMBERS.MBR_ID as MBR_ID, RU_INFO.OP_STAT OP_STAT
FROM SEC_RU_INFOS RU_INFO, ISINS_MICS IM, ISINS ISN,  SEC_RU_CAP_DECREASE, MEMBERS 
WHERE RU_INFO.ISIN_MIC_OID = IM.OBJID
AND MEMBERS.OBJID = RU_INFO.MBR_ID_OID
AND IM.ISIN_OID = ISN.OBJID 
AND (RU_INFO.OBJID =  SEC_RU_CAP_DECREASE.RU_INFOS_OID)
AND ISN.ISIN LIKE ? 
AND (RU_REFNO = ? OR ? IS NULL)
AND (MEMBERS.MBR_ID = ? OR ? IS NULL)
UNION ALL 
SELECT RU_REFNO as REF_NO, ISIN, TO_CHAR(RU_INFO.CAP_INC_DATE, 'YYYYMMDD') as CAP_INC_DATE, TO_CHAR(RU_INFO.TRANS_DATE,'YYYYMMDD') as TRANS_DATE, MEMBERS.MBR_ID as MBR_ID, RU_INFO.OP_STAT OP_STAT
FROM SEC_RU_INFOS RU_INFO, ISINS_MICS IM, ISINS ISN,  SEC_RU_SQUEEZE_OUT, MEMBERS 
WHERE RU_INFO.ISIN_MIC_OID = IM.OBJID
AND MEMBERS.OBJID = RU_INFO.MBR_ID_OID
AND IM.ISIN_OID = ISN.OBJID 
AND (RU_INFO.OBJID =  SEC_RU_SQUEEZE_OUT.RU_INFOS_OID)
AND ISN.ISIN LIKE ? 
AND (RU_REFNO = ? OR ? IS NULL)
AND (MEMBERS.MBR_ID = ? OR ? IS NULL)
) A
WHERE ROWNUM < 500
ORDER BY TO_NUMBER(A.REF_NO) DESC
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtIsin</parameter>
        <parameter prefix="" suffix="">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="">Page.txtIssuerMbrId</parameter>
        <parameter prefix="" suffix="">Page.txtIssuerMbrId</parameter>
         <parameter prefix="" suffix="%">Page.txtIsin</parameter>
        <parameter prefix="" suffix="">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="">Page.txtIssuerMbrId</parameter>
        <parameter prefix="" suffix="">Page.txtIssuerMbrId</parameter>
         <parameter prefix="" suffix="%">Page.txtIsin</parameter>
        <parameter prefix="" suffix="">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="">Page.txtIssuerMbrId</parameter>
        <parameter prefix="" suffix="">Page.txtIssuerMbrId</parameter>
         <parameter prefix="" suffix="%">Page.txtIsin</parameter>
        <parameter prefix="" suffix="">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="">Page.txtIssuerMbrId</parameter>
        <parameter prefix="" suffix="">Page.txtIssuerMbrId</parameter>
    </parameters>
</popupdata>
