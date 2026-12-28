<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT ISIN as ISIN_KODU, ISIN_DESC as ISIN_ADI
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
 and MEMBERS.MBR_ID LIKE NVL(?,'%') 
 and (( SEC_CLASSES.SEC_CLASS_CODE LIKE NVL(?,'%') AND '1'<>NVL(?,'2'))
  or (SEC_CLASSES.SEC_CLASS_CODE IN (?) AND '1'=?))
 ORDER BY ISIN
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.ISIN_KODU</parameter>
        <parameter prefix="" suffix="%">Page.txtisinname</parameter>
        <parameter prefix="" suffix="%">Page.SEC_TYPE</parameter>
        <parameter prefix="" suffix="">Page.MBR_ID</parameter>
        <parameter prefix="" suffix="">Page.txtSecClass</parameter>
        <parameter prefix="" suffix="">Page.txtSecClassControlParam</parameter>
        <parameter prefix="" suffix="" type="inClause">Page.txtSecClasses</parameter>
        <parameter prefix="" suffix="">Page.txtSecClassControlParam</parameter>
    </parameters>
</popupdata>
