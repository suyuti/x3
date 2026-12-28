<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT I.ISIN as ISIN_KODU, I.ISIN_DESC as ISIN_ADI
 FROM ISINS I , MEMBERS , SEC_CLASSES ,SEC_TYPES
 WHERE I.DET_CLASS_CODE = SEC_TYPES.SEC_TYPE_CODE 
 AND I.RECORD_STATUS = 'A'
 AND MEMBERS.RECORD_STATUS = 'A'
 AND SEC_CLASSES.RECORD_STATUS = 'A'
 AND SEC_TYPES.RECORD_STATUS = 'A'
 and SEC_TYPES.SEC_CLASS_CODE_OID = SEC_CLASSES.OBJID 
 and SEC_CLASSES.SEC_CLASS_CODE = 'OST'
 and EXISTS (SELECT OD.ISIN_OID FROM OST_DESC OD WHERE OD.record_status = 'A' and od.isin_oid = i.objid and od.erken_itfa_odeme_tarihi is not null and od.erken_itfa_talep_basl is not null and od.ERKEN_ITFA_TALEP_SON is not null and od.ERKEN_ITFA_ORANI is not null)
 and I.ISIN LIKE  ?  
 and ((I.ISIN_DESC LIKE ?) OR (I.ISIN_DESC IS NULL))   
 and I.RECORD_STATUS = 'A'
 and MEMBERS.OBJID = I.MBR_ID_OID
 and MEMBERS.MBR_ID LIKE ? 
 ORDER BY I.ISIN
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.ISIN_KODU</parameter>
        <parameter prefix="" suffix="%">Page.txtisinname</parameter>
        <parameter prefix="" suffix="%">Page.MBR_ID</parameter>
    </parameters>
</popupdata>
