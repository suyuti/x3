<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT RU_INFO.RU_REFNO AS REF_NO, ISIN,
       TO_CHAR (RU_INFO.CAP_INC_DATE, 'YYYYMMDD') AS CAP_INC_DATE,
       TO_CHAR (RU_INFO.TRANS_DATE, 'YYYYMMDD') AS TRANS_DATE,
       MEMBERS.MBR_ID AS MBR_ID, RU_INFO.OP_STAT OP_STAT
  FROM SEC_RU_INFOS RU_INFO,
       ISINS_MICS IM,
       ISINS ISN,
       SEC_RU_CAP_DECREASE,
       MEMBERS
 WHERE RU_INFO.ISIN_MIC_OID = IM.OBJID
   AND MEMBERS.OBJID = RU_INFO.MBR_ID_OID
   AND IM.ISIN_OID = ISN.OBJID
   AND (RU_INFO.OBJID = SEC_RU_CAP_DECREASE.RU_INFOS_OID)
   AND RU_INFO.OP_STAT NOT IN ('OK', 'IP')
   AND TRUNC (SYSDATE) < RU_INFO.TRANS_DATE
   AND (RU_REFNO = ? OR ? IS NULL)
   AND (MEMBERS.MBR_ID = ? OR ? IS NULL)
ORDER BY RU_INFO.RU_REFNO DESC
</sql>
    <parameters>
        <parameter prefix="" suffix="">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="">Page.ppIssuerMbr</parameter>
        <parameter prefix="" suffix="">Page.ppIssuerMbr</parameter>
    </parameters>
</popupdata>