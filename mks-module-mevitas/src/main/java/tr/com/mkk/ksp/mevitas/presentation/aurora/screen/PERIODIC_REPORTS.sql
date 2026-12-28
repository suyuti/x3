<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT  
  pr.REPORT_ID as RAPOR_KODU,
  pr.REPORT_NAME as RAPOR_ADI,
  pr.REPORT_PERIOD as RAPOR_PERIYODU
  FROM Periodical_Reports pr
  WHERE 
  pr.RECORD_STATUS = 'A' 
  and (pr.MBR_CODE_OID is null or pr.MBR_CODE_OID in (select objid from members where mbr_id = ? ))
  and (pr.MBR_CLASS_OID is null or pr.MBR_CLASS_OID in (select mbr_class_code_oid from members where mbr_id = ? ))
  and (pr.MBR_TYPE_OID is null or pr.MBR_TYPE_OID in (select mbr_type_code_oid from members where mbr_id = ? ))
  and pr.REPORT_NAME like ?
  and pr.REPORT_ID like ?
  ORDER BY pr.REPORT_ID
</sql>
    <parameters>
        <parameter prefix="" suffix="">Page.txtUyeTipi</parameter>
        <parameter prefix="" suffix="">Page.txtUyeTipi</parameter>
        <parameter prefix="" suffix="">Page.txtUyeTipi</parameter>
        <parameter prefix="" suffix="%">Page.txtRapor</parameter>
        <parameter prefix="" suffix="%">Page.txtRaporKodu</parameter>
    </parameters>
</popupdata>