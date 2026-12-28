<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT   ISIN AS ISIN_KODU, ISIN_DESC AS ISIN_ADI
    FROM ISINS, MEMBERS, SEC_CLASSES, SEC_TYPES, ISINS_MICS
   WHERE ISINS.DET_CLASS_CODE = SEC_TYPES.SEC_TYPE_CODE
     AND ISINS.RECORD_STATUS = 'A'
     AND MEMBERS.RECORD_STATUS = 'A'
     AND SEC_CLASSES.RECORD_STATUS = 'A'
     AND SEC_TYPES.RECORD_STATUS = 'A'
     AND MEMBERS.OBJID = ISINS.MBR_ID_OID
     AND SEC_TYPES.SEC_CLASS_CODE_OID = SEC_CLASSES.OBJID
     AND ISINS_MICS.ISIN_OID = ISINS.OBJID
     AND SEC_CLASSES.SEC_CLASS_CODE = 'DB'
     AND ISINS_MICS.SEC_STAT = 'Y'
     AND ISIN LIKE ?
     AND ((ISIN_DESC LIKE ?) OR (ISIN_DESC IS NULL))
     AND DET_CLASS_CODE LIKE ?
     AND MEMBERS.MBR_ID LIKE ?
ORDER BY ISIN
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.ISIN_KODU</parameter>
        <parameter prefix="" suffix="%">Page.txtisinname</parameter>
        <parameter prefix="" suffix="%">Page.SEC_TYPE</parameter>
        <parameter prefix="" suffix="%">Page.MBR_ID</parameter>
    </parameters>
</popupdata>
