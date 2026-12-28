<popupdata type="sql">
    <sql dataSource="MKKDS">
select a.isin AS ISIN_KODU, a.mic AS MIC_KODU, a.tanim AS ISIN_ADI , a.inst AS MIC_NAME, a.mbr AS MBR_ID, a.mbrtitle AS MBR_TITLE, a.secclass AS SEC_CLASS from
( SELECT ISINS.ISIN as isin,MICS.MIC as mic , ISINS.ISIN_DESC as tanim, MICS.INSTITUTION as inst , MEMBERS.MBR_ID as mbr, MEMBERS.TITLE as mbrtitle, SEC_CLASSES.SEC_CLASS_CODE AS secclass 
 FROM ISINS, MICS, ISINS_MICS, MEMBERS, SEC_CLASSES ,SEC_TYPES
 WHERE ISINS.DET_CLASS_CODE = SEC_TYPES.SEC_TYPE_CODE 
 AND SEC_CLASSES.RECORD_STATUS = 'A'
 AND SEC_TYPES.RECORD_STATUS = 'A'
 and SEC_TYPES.SEC_CLASS_CODE_OID = SEC_CLASSES.OBJID and ISINS_MICS.ISIN_OID = ISINS.OBJID and
 ISINS_MICS.MIC_OID = MICS.OBJID and 
 ISINS.ISIN LIKE  ?  and ISINS.ISIN_DESC LIKE  ?  and ISINS_MICS.SEC_STAT LIKE  NVL(?,'%') and 
 MICS.MIC LIKE  ?  and MICS.INSTITUTION LIKE  ?  and ISINS.RECORD_STATUS = 'A'  
 and MICS.RECORD_STATUS = 'A' 
 and ISINS_MICS.RECORD_STATUS = 'A'
 and MEMBERS.OBJID = ISINS.MBR_ID_OID 
 and (ISINS_MICS.GROUP_CODE like  ?  or ISINS_MICS.GROUP_CODE is null)
 and (ISINS_MICS.GROUP_CODE != nvl(?,'0')  or ISINS_MICS.GROUP_CODE is null)
 and ISINS.DET_CLASS_CODE like NVL(?,'%') AND
 (
 (CASE WHEN SEC_CLASSES.SEC_CLASS_CODE = 'VR' THEN ISINS.OBJID END IN (SELECT VRNT.ISIN_OID FROM VARANT_DESC VRNT WHERE VRNT.RECORD_STATUS='A' AND VRNT.OP_STAT='ON'))
 OR  
 (CASE WHEN SEC_CLASSES.SEC_CLASS_CODE = 'OST' THEN ISINS.OBJID END IN (SELECT DIBS.ISIN_OID FROM DIBS_DESC DIBS WHERE DIBS.RECORD_STATUS='A'))
 OR
 (CASE WHEN SEC_CLASSES.SEC_CLASS_CODE = 'VDK' THEN ISINS.OBJID END IN (SELECT VDMK.ISIN_OID FROM VDMK_DESC VDMK WHERE VDMK.RECORD_STATUS='A'))
 OR
 (CASE WHEN SEC_CLASSES.SEC_CLASS_CODE = 'VDK' THEN ISINS.OBJID END IN (SELECT GMS.ISIN_OID FROM GMS_DESC GMS WHERE GMS.RECORD_STATUS='A'AND GMS.OP_STAT='ON' ))
 OR
 (CASE WHEN SEC_CLASSES.SEC_CLASS_CODE NOT IN ('VDK','OST','VR') THEN 1 END =1)
 )
 ORDER BY ISIN , GROUP_CODE) a where a.mbr LIKE  NVL(?,'%')
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.ISIN_KODU</parameter>
        <parameter prefix="" suffix="%">Page.txtisinname</parameter>
        <parameter prefix="" suffix="">Page.cmbSecStat</parameter>
        <parameter prefix="" suffix="%">Page.txtmickod</parameter>
        <parameter prefix="" suffix="%">Page.txtmicname</parameter>
        <parameter prefix="" suffix="%">Page.txtGroupCode</parameter>
        <parameter prefix="" suffix="">Page.txtNotGroupCode</parameter>
        <parameter prefix="" suffix="">Page.txtDetClassCode</parameter>
        <parameter prefix="" suffix="">Page.txtMbrId</parameter>
    </parameters>
</popupdata>
