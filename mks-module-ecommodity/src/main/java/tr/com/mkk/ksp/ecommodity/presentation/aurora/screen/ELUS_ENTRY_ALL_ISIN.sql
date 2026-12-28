<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT mbr.mbr_id AS ld_kodu,
       isin.isin AS isin_kodu,
       isin.isin_desc AS isin_adi,
       SEC_CLASSES.sec_class_code || ' - ' || SEC_CLASSES.sec_class_desc  AS kiymet_sinifi,
       SEC_TYPES.sec_type_code || ' - ' || SEC_TYPES.sec_type_desc AS kiymet_tipi,
       SEC_TYPES.sec_type_code AS sec_type_code 
FROM isins isin,
     isins_mics im,
     members mbr,
     member_types mt,
     member_classes mc,
     MICS mics,
     SEC_CLASSES ,SEC_TYPES, ELUS_ISIN_ENTRY eie
WHERE  isin.record_status = 'A'
      AND im.record_status = 'A'
      AND mbr.record_status = 'A'
      AND mt.record_status = 'A'
      AND mc.record_status = 'A'
      and eie.record_status = 'A'
      AND SEC_CLASSES.RECORD_STATUS = 'A'
      AND SEC_TYPES.RECORD_STATUS = 'A'
      AND mbr.mbr_class_code_oid = mc.objid
      AND mbr.mbr_type_code_oid = mt.objid
      AND MICS.MIC ='ELUS'
      AND mt.mbr_type_code in('D', 'LD', 'YS') 
      AND mc.mbr_class_code in ('IH' ,'EK') 
      AND isin.objid = im.isin_oid
      AND im.objid = eie.isin_mic_oid
      and eie.op_stat = 'ON'
      AND IM.MIC_OID = MICS.OBJID
      AND isin.mbr_id_oid = mbr.objid
      AND ISIN.DET_CLASS_CODE = SEC_TYPES.SEC_TYPE_CODE
      AND SEC_TYPES.SEC_CLASS_CODE_OID = SEC_CLASSES.OBJID
      AND ISIN.isin LIKE  NVL(?,'%')
      AND isin.DET_CLASS_CODE LIKE ?
      AND mbr.MBR_ID LIKE NVL(?,'%')
      ORDER BY isin.ISIN
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.ISIN_KODU</parameter>
        <parameter prefix="" suffix="%">Page.SEC_TYPE</parameter>
        <parameter prefix="" suffix="%">Page.ppMemberCode</parameter>
    </parameters>
</popupdata>
