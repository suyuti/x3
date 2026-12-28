<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT distinct RU_REFNO as REF_NO, ISIN, TO_CHAR(RU_INFO.CAP_INC_DATE, 'YYYYMMDD') as CAP_INC_DATE, TO_CHAR(RU_INFO.TRANS_DATE,'YYYYMMDD') as TRANS_DATE, MEMBERS.MBR_ID as MBR_ID 
FROM SEC_RU_INFOS RU_INFO, ISINS_MICS IM, ISINS ISN, SEC_RU_INFO_DIVIDENT, MEMBERS,sec_ru_squeeze_out sq 
WHERE RU_INFO.ISIN_MIC_OID = IM.OBJID
AND MEMBERS.OBJID = RU_INFO.MBR_ID_OID
AND IM.ISIN_OID = ISN.OBJID 
AND (RU_INFO.OBJID = SEC_RU_INFO_DIVIDENT.RU_INFOS_OID
OR RU_INFO.OBJID=sq.RU_INFOS_OID)
AND RU_INFO.OP_STAT IN ('OL', 'OK')
AND ISN.ISIN LIKE ? 
AND (RU_REFNO = ? OR ? IS NULL)
AND (MEMBERS.MBR_ID = ? OR ? IS NULL)
AND (RU_INFO.CAP_INC_DATE = TO_DATE(?, 'YYYYMMDD') OR ? IS NULL) 
ORDER BY TO_NUMBER(RU_REFNO) DESC

</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtIsin</parameter>
        <parameter prefix="" suffix="">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="">Page.txtIssuerMbrId</parameter>
        <parameter prefix="" suffix="">Page.txtIssuerMbrId</parameter>
        <parameter prefix="" suffix="">Page.dtKayitTarihi</parameter>
        <parameter prefix="" suffix="">Page.dtKayitTarihi</parameter>
    </parameters>
</popupdata>
