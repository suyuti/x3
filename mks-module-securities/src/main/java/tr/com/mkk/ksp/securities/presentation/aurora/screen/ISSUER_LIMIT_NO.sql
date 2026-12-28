<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT   LIL.ISSUE_LIMIT_NO AS LIMIT_NO, MEM.MBR_ID AS ISSUER_MBR, 
         SC.SEC_CLASS_CODE AS SEC_CLASS,LIL.AMOUNT AS AMOUNT, 
         TO_CHAR(LIL.START_DATE,'YYYYMMDD') AS START_DATE,
         TO_CHAR(LIL.END_DATE,'YYYYMMDD') AS END_DATE
    FROM LMT_ISSUE_LIMITS LIL, MEMBERS MEM, SEC_CLASSES SC
   WHERE LIL.RECORD_STATUS = 'A'
     AND MEM.RECORD_STATUS = 'A'
     AND SC.RECORD_STATUS = 'A'
     AND LIL.MBR_ID_OID = MEM.OBJID
     AND LIL.SEC_CLASS_OID = SC.OBJID
     AND LIL.OP_STAT = 'ON'
     AND MEM.MBR_ID LIKE ?
     AND LIL.ISSUE_LIMIT_NO LIKE ?
ORDER BY MEM.MBR_ID, LIL.ISSUE_LIMIT_NO
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.ppIssuerMember</parameter>
        <parameter prefix="" suffix="%">Page.txtLimitNo</parameter>
    </parameters>
</popupdata>
