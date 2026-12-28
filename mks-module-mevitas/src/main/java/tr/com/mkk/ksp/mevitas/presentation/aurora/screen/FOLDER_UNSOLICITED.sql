<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT 
  mf.FOLDER_ID as DIZIN,
  mf.FOLDER_NAME as DIZIN_ADI,
  m.MBR_ID as MBR_ID,
  mt.MBR_TYPE_CODE as MBR_TYPE_CODE,
  mt.MBR_TYPE_DESC as MBR_TYPE_DESC
 FROM 
  MEMBER_FOLDERS mf,
  MEMBERS m,
  MEMBER_TYPES mt
 WHERE 
  m.MBR_ID like ? and
  mf.FOLDER_ID like ? and
  mf.RECORD_STATUS = 'A' and
  m.RECORD_STATUS = 'A' and
  mt.RECORD_STATUS = 'A' and 
  (mf.MBR_ID_OID = m.OBJID or mf.MBR_ID_OID is null) and
  m.MBR_TYPE_CODE_OID = mt.OBJID and 
  mf.MBR_TYPE_OID = mt.OBJID
  ORDER BY mf.FOLDER_ID
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.ppUye</parameter>
        <parameter prefix="" suffix="%">Page.txtDizin</parameter>
    </parameters>
</popupdata>
