<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT ISIN as ISIN_KODU, ISIN_DESC as ISIN_ADI,MBR_ID as UYE_KODU
 FROM ISINS , MEMBERS , SEC_CLASSES ,SEC_TYPES
 WHERE ISINS.DET_CLASS_CODE = SEC_TYPES.SEC_TYPE_CODE 
 AND ISINS.RECORD_STATUS = 'A'
 AND MEMBERS.RECORD_STATUS = 'A'
 AND SEC_CLASSES.RECORD_STATUS = 'A'
 AND SEC_TYPES.RECORD_STATUS = 'A'
 AND SEC_TYPES.SEC_CLASS_CODE_OID = SEC_CLASSES.OBJID 
 AND (SEC_CLASSES.SEC_CLASS_CODE = 'OST' OR SEC_CLASSES.SEC_CLASS_CODE ='VDK')
 AND ISIN LIKE  ?  
 AND ((ISIN_DESC LIKE ?) OR (ISIN_DESC IS NULL))   
 AND ISINS.RECORD_STATUS = 'A'
 AND SEC_TYPES.SEC_TYPE_CODE <> 'GMS'
 AND MEMBERS.OBJID = ISINS.MBR_ID_OID
 AND 
 ( (? <> 'MKK' AND MEMBERS.MBR_ID = ?)
   OR (? = 'MKK' AND MEMBERS.MBR_ID LIKE  CONCAT(? , '%'))
 )
 ORDER BY ISIN
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.ISIN_KODU</parameter>
        <parameter prefix="" suffix="%">Page.txtisinname</parameter>
        <parameter prefix="" suffix="">Page.txtOrganization</parameter>
        <parameter prefix="" suffix="">Page.MBR_ID</parameter>
        <parameter prefix="" suffix="">Page.txtOrganization</parameter>
        <parameter prefix="" suffix="">Page.MBR_ID</parameter>
    </parameters>
</popupdata>
