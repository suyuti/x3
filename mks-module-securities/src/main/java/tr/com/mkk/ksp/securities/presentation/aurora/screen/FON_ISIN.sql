<popupdata type="sql">
    <sql dataSource="MKKDS">
  SELECT ISIN as ISIN_KODU, ISIN_DESC as ISIN_ADI, CURR_CODE as DOVIZ_KODU, 
ISINS.ODEME_TURU as ODEME_TURU, '' ITFA_ODEME_TARIHI, 
 to_char(EXP_DATE,'YYYYMMDD') as IHRAC_TARIHI, to_char(VADESI,'YYYYMMDD') as VADESI,
'' as ITFA_ODEME_ORANI, '' as ITFA_KURU, '' as FE_ENTRY_MSG_OID ,
 '' as FE_OBJID, ISINS.DET_CLASS_CODE as DET_CLASS_CODE
 FROM ISINS , MEMBERS , SEC_CLASSES ,SEC_TYPES, ISINS_MICS, CURRENCIES
 WHERE ISINS.DET_CLASS_CODE = SEC_TYPES.SEC_TYPE_CODE 
 AND ISINS.RECORD_STATUS = 'A'
 AND MEMBERS.RECORD_STATUS = 'A'
 AND SEC_CLASSES.RECORD_STATUS = 'A'
 AND SEC_TYPES.RECORD_STATUS = 'A'
 AND ISINS_MICS.RECORD_STATUS = 'A'
 AND CURRENCIES.RECORD_STATUS = 'A'
 and ISINS.OBJID = ISINS_MICS.ISIN_OID
 and ISINS_MICS.CURR_CODE_OID = CURRENCIES.OBJID
 and SEC_TYPES.SEC_CLASS_CODE_OID = SEC_CLASSES.OBJID 
 and ISIN LIKE  ?  
 and ((ISIN_DESC LIKE ?) OR (ISIN_DESC IS NULL)) 
 and DET_CLASS_CODE LIKE ?  
 and ISINS.RECORD_STATUS = 'A'
 and MEMBERS.OBJID = ISINS.MBR_ID_OID
 and MEMBERS.MBR_ID LIKE NVL(?,'%') 
 and SEC_CLASSES.SEC_CLASS_CODE = 'Fon'
 ORDER BY ISIN
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.ISIN_KODU</parameter>
        <parameter prefix="" suffix="%">Page.txtisinname</parameter>
        <parameter prefix="" suffix="%">Page.SEC_TYPE</parameter>
        <parameter prefix="" suffix="">Page.MBR_ID</parameter>
    </parameters>
</popupdata>
