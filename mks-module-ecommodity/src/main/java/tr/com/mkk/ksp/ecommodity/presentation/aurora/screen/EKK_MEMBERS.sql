<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT MBR.MBR_ID AS MBR_ID, MBR.TITLE AS MBR_TITLE, MBR.OBJID AS MBR_OID
FROM MEMBERS MBR,
     MEMBER_TYPES MT,
     MEMBER_CLASSES MC,
     MBR_ISSUE_CLASS MIC
WHERE MBR.RECORD_STATUS = 'A'
  AND MT.RECORD_STATUS = 'A'
  AND MC.RECORD_STATUS = 'A'
  AND MBR.MBR_CLASS_CODE_OID = MC.OBJID
  AND MBR.MBR_TYPE_CODE_OID = MT.OBJID
  AND MIC.MBR_ID_OID = MBR.OBJID
  AND ( MT.MBR_TYPE_CODE = 'DG' OR  MT.MBR_TYPE_CODE = '1' OR  MT.MBR_TYPE_CODE = '2' OR  MT.MBR_TYPE_CODE = 'PY' OR  MT.MBR_TYPE_CODE = 'KB' OR  MT.MBR_TYPE_CODE = 'VA'  OR  MT.MBR_TYPE_CODE = 'YM')
  AND ( MC.MBR_CLASS_CODE = 'AK' OR  MC.MBR_CLASS_CODE = 'EK' )
AND MBR.MBR_ID LIKE ?
  AND MBR.TITLE LIKE ?
ORDER BY MBR.MBR_ID, MBR.TITLE
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtUyeKodu</parameter>
        <parameter prefix="" suffix="%">Page.txtUyeAdi</parameter>
    </parameters>
</popupdata>
