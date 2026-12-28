<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT distinct mbr.mbr_id AS ld_kodu,
       eb.branch_code AS sube,
       isin.isin AS isin_kodu,
       isin.isin_desc AS isin_adi,
       ct.comm_desc AS urun_cinsi,
       cc.class_desc AS urun_sinifi,
       cg.group_desc AS urun_grubu,
       csg.sub_group_desc AS urun_alt_grubu,
       SEC_CLASSES.SEC_CLASS_CODE AS kiymet_sinifi,
       SEC_TYPES.SEC_TYPE_CODE AS kiymet_tipi
FROM ec_isin_detail eid,
     isins isin,
     isins_mics im,
     members mbr,
     members mbrauth,
     member_types mt,
     member_classes mc,
     mbr_issue_class mic,
     ec_branches eb,
     ec_comm_classes cc,
     ec_comm_groups cg,
     ec_comm_sub_groups csg,
     ec_commodity_types ct,
     SEC_CLASSES ,SEC_TYPES
WHERE     eid.record_status = 'A'
      AND isin.record_status = 'A'
      AND im.record_status = 'A'
      AND mbr.record_status = 'A'
      AND mbrauth.record_status = 'A'
      AND mt.record_status = 'A'
      AND mc.record_status = 'A'
      AND mic.record_status = 'A'
      AND eb.record_status = 'A'
      AND cc.record_status(+) = 'A'
      AND cg.record_status(+) = 'A'
      AND csg.record_status(+) = 'A'
      AND ct.record_status = 'A'
      AND SEC_CLASSES.RECORD_STATUS = 'A'
      AND SEC_TYPES.RECORD_STATUS = 'A'
      AND mbr.mbr_class_code_oid = mc.objid
      AND mbr.mbr_type_code_oid = mt.objid
      AND mic.mbr_id_oid = mbr.objid
      AND mt.mbr_type_code in('D', 'LD', 'YS') 
      AND mc.mbr_class_code in ('IH' ,'EK') 
      AND mic.elus = 'Y'
      AND im.sec_stat ='Y'
      AND eid.branch_oid = eb.objid
      AND eb.mbr_id_oid = mbr.objid
      AND eid.comm_class_oid = cc.objid(+)
      AND eid.comm_group_oid = cg.objid(+)
      AND eid.comm_subgroup_oid = csg.objid(+)
      AND eid.comm_type_oid = ct.objid
      AND eid.isin_mic_oid = im.objid
      AND isin.objid = im.isin_oid
      AND isin.mbr_id_oid = mbr.objid
      and ISIN.DET_CLASS_CODE = SEC_TYPES.SEC_TYPE_CODE
      and SEC_TYPES.SEC_CLASS_CODE_OID = SEC_CLASSES.OBJID
      and mbrauth.objid = eb.auth_mbr_id_oid and mbrauth.mbr_id LIKE ?
       and ISIN.isin LIKE  ?
 and isin.DET_CLASS_CODE LIKE ?
 and mbr.MBR_ID LIKE NVL(?,'%')
 and  EB.BRANCH_CODE LIKE NVL(?,'%')
 and (( SEC_CLASSES.SEC_CLASS_CODE LIKE NVL(?,'%') AND '1'<>NVL(?,'2'))
  or (SEC_CLASSES.SEC_CLASS_CODE IN (?) AND '1'=?))
  and CT.COMM_CODE  LIKE NVL(?,'%')
   and (CC.CLASS_CODE  LIKE NVL(?,'%') or CC.CLASS_CODE is null)
   and (CG.GROUP_CODE LIKE NVL(?,'%') or CG.GROUP_CODE is null)
   and (CSG.SUB_GROUP_CODE LIKE NVL(?,'%') or CSG.SUB_GROUP_CODE is null)
 ORDER BY ISIN
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtOrg</parameter>
        <parameter prefix="" suffix="%">Page.ISIN_KODU</parameter>
        <parameter prefix="" suffix="%">Page.SEC_TYPE</parameter>
        <parameter prefix="" suffix="">Page.txtLdKodu</parameter>
        <parameter prefix="" suffix="">Page.txtSubeKodu</parameter>
        <parameter prefix="" suffix="">Page.SEC_CLASS</parameter>
        <parameter prefix="" suffix="">Page.txtSecClassControlParam</parameter>
        <parameter prefix="" suffix="" type="inClause">Page.txtSecClasses</parameter>
        <parameter prefix="" suffix="">Page.txtSecClassControlParam</parameter>
        <parameter prefix="" suffix="">Page.txtUrunCinsi</parameter>
        <parameter prefix="" suffix="">Page.txtUrunSinifi</parameter>
        <parameter prefix="" suffix="">Page.txtUrunGrubu</parameter>
        <parameter prefix="" suffix="">Page.txturunaltgrubu</parameter>
    </parameters>
</popupdata>
