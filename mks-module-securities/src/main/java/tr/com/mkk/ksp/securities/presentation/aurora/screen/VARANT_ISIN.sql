<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT ISIN as ISIN_KODU, ISIN_DESC as ISIN_ADI, MEMBERS.MBR_ID as MBR_ID
 FROM ISINS , MEMBERS , SEC_CLASSES ,SEC_TYPES
 WHERE ISINS.DET_CLASS_CODE = SEC_TYPES.SEC_TYPE_CODE 
 AND ISINS.RECORD_STATUS = 'A'
 AND MEMBERS.RECORD_STATUS = 'A'
 AND SEC_CLASSES.RECORD_STATUS = 'A'
 AND SEC_TYPES.RECORD_STATUS = 'A'
 and SEC_TYPES.SEC_CLASS_CODE_OID = SEC_CLASSES.OBJID 
 and ISIN LIKE  ?  
 and ((ISIN_DESC LIKE ?) OR (ISIN_DESC IS NULL)) 
 and DET_CLASS_CODE LIKE ?  
 and ISINS.RECORD_STATUS = 'A'
 and MEMBERS.OBJID = ISINS.MBR_ID_OID
 and MEMBERS.MBR_ID LIKE ?   
 and SEC_CLASSES.SEC_CLASS_CODE = 'VR' 
 ORDER BY ISIN
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.ISIN_KODU</parameter>
        <parameter prefix="" suffix="%">Page.txtisinname</parameter>
        <parameter prefix="" suffix="%">Page.SEC_TYPE</parameter>
        <parameter prefix="" suffix="%">Page.MBR_ID</parameter>
    </parameters>
</popupdata>
