<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT ISIN as ISIN_KODU, ISIN_DESC as ISIN_ADI
 FROM SECURITY_ENTRIES , MEMBERS , SEC_CLASSES ,SEC_TYPES
 WHERE SECURITY_ENTRIES.DET_CLASS_CODE = SEC_TYPES.SEC_TYPE_CODE 
 AND SECURITY_ENTRIES.RECORD_STATUS = 'A'
 AND MEMBERS.RECORD_STATUS = 'A'
 AND SEC_CLASSES.RECORD_STATUS = 'A'
 AND SEC_TYPES.RECORD_STATUS = 'A'
 and SEC_TYPES.SEC_CLASS_CODE_OID = SEC_CLASSES.OBJID 
 and ISIN LIKE  ?  
 and ((ISIN_DESC LIKE ?) OR (ISIN_DESC IS NULL)) 
 and DET_CLASS_CODE LIKE ?  
 and SECURITY_ENTRIES.RECORD_STATUS = 'A'
 and SECURITY_ENTRIES.OP_STAT=?
 and SECURITY_ENTRIES.MBR_ID_OID=MEMBERS.OBJID
 ORDER BY ISIN
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.ISIN_KODU</parameter>
        <parameter prefix="" suffix="%">Page.txtisinname</parameter>
        <parameter prefix="" suffix="%">Page.SEC_TYPE</parameter>
        <parameter prefix="" suffix="">Page.txtOpStat</parameter>
    </parameters>
</popupdata>
