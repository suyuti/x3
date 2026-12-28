<popupdata type="sql">
    <sql dataSource="MKKDS">
  SELECT REF_NO,
         ISIN,
         CAP_INC_DATE,
         TRANS_DATE,
         MBR_ID
    FROM (SELECT RU_REFNO AS REF_NO,
                 ISIN,
                 TO_CHAR (RU_INFO.CAP_INC_DATE, 'YYYYMMDD') AS CAP_INC_DATE,
                 TO_CHAR (RU_INFO.TRANS_DATE, 'YYYYMMDD') AS TRANS_DATE,
                 MEMBERS.MBR_ID AS MBR_ID
            FROM SEC_RU_INFOS RU_INFO,
                 ISINS_MICS IM,
                 ISINS ISN,
                 SEC_RU_INFO_DIVIDENT,
                 MEMBERS
           WHERE     RU_INFO.ISIN_MIC_OID = IM.OBJID
                 AND RU_INFO.RECORD_STATUS = 'A'
                 AND IM.RECORD_STATUS = 'A'
                 AND ISN.RECORD_STATUS = 'A'
                 AND SEC_RU_INFO_DIVIDENT.RECORD_STATUS = 'A'
                 AND MEMBERS.RECORD_STATUS = 'A'
                 AND MEMBERS.OBJID = RU_INFO.MBR_ID_OID
                 AND IM.ISIN_OID = ISN.OBJID
                 AND RU_INFO.OBJID = SEC_RU_INFO_DIVIDENT.RU_INFOS_OID
                 AND RU_INFO.OP_STAT IN ('OL', 'OK')
                 AND ISN.ISIN LIKE ?
                 AND (RU_REFNO = ? OR ? IS NULL)
                 AND (   'MKK' = ?
                      OR MEMBERS.MBR_ID = ?
                      OR ? IS NULL)
                 AND (   RU_INFO.CAP_INC_DATE >=
                            TO_DATE (?, 'YYYYMMDD') - 3
                      OR ? IS NULL)
          --ORDER BY TO_NUMBER(RU_REFNO) DESC
          UNION ALL
          SELECT RU_REFNO AS REF_NO,
                 ISIN,
                 TO_CHAR (RU_INFO.CAP_INC_DATE, 'YYYYMMDD') AS CAP_INC_DATE,
                 TO_CHAR (RU_INFO.TRANS_DATE, 'YYYYMMDD') AS TRANS_DATE,
                 MEMBERS.MBR_ID AS MBR_ID
            FROM SEC_RU_INFOS RU_INFO,
                 ISINS_MICS IM,
                 ISINS ISN,
                 SEC_RU_SQUEEZE_OUT srq,
                 MEMBERS
           WHERE     RU_INFO.ISIN_MIC_OID = IM.OBJID
                 AND RU_INFO.RECORD_STATUS = 'A'
                 AND IM.RECORD_STATUS = 'A'
                 AND ISN.RECORD_STATUS = 'A'
                 AND srq.RECORD_STATUS = 'A'
                 AND MEMBERS.RECORD_STATUS = 'A'
                 AND MEMBERS.OBJID = RU_INFO.MBR_ID_OID
                 AND IM.ISIN_OID = ISN.OBJID
                 AND RU_INFO.OP_STAT IN ('OL', 'OK')
                 AND RU_INFO.OBJID = srq.RU_INFOS_OID
                 AND ISN.ISIN LIKE ?
                 AND (RU_REFNO = ? OR ? IS NULL)
                 AND (   'MKK' = ?
                      OR MEMBERS.MBR_ID = ?
                      OR ? IS NULL)
                 AND (   RU_INFO.CAP_INC_DATE >=
                            TO_DATE (?, 'YYYYMMDD') - 3
                      OR ? IS NULL))
ORDER BY TO_NUMBER (REF_NO) DESC
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtIsin</parameter>
        <parameter prefix="" suffix="">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="">Page.txtIssuerMbrId</parameter>
        <parameter prefix="" suffix="">Page.txtIssuerMbrId</parameter>
        <parameter prefix="" suffix="">Page.txtIssuerMbrId</parameter>
        <parameter prefix="" suffix="">Page.dtKayitTarihi</parameter>
        <parameter prefix="" suffix="">Page.dtKayitTarihi</parameter>
        <parameter prefix="" suffix="%">Page.txtIsin</parameter>
        <parameter prefix="" suffix="">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="">Page.txtRefNo</parameter>
        <parameter prefix="" suffix="">Page.txtIssuerMbrId</parameter>
        <parameter prefix="" suffix="">Page.txtIssuerMbrId</parameter>
        <parameter prefix="" suffix="">Page.txtIssuerMbrId</parameter>
        <parameter prefix="" suffix="">Page.dtKayitTarihi</parameter>
        <parameter prefix="" suffix="">Page.dtKayitTarihi</parameter>
    </parameters>
</popupdata>
