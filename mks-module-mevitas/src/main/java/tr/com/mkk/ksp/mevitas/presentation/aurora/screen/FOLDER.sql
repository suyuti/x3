<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT 
  fua.OBJID as OID,
  mf.FOLDER_ID as DIZIN,
  mf.FOLDER_NAME as DIZIN_ADI,
  m.MBR_ID as MBR_ID,
  mu.MBR_USERCODE as USER_CODE,
  mt.MBR_TYPE_CODE as MBR_TYPE_CODE,
  mt.MBR_TYPE_DESC as MBR_TYPE_DESC
 FROM 
  FOLDER_USER_AUTHORITIES fua,
  MEMBER_FOLDERS mf,
  MBR_USERS mu, 
  MEMBERS m,
  MEMBER_TYPES mt
 WHERE 
  m.MBR_ID like ? and
  mu.MBR_USERCODE like ? and
  mf.FOLDER_ID like ? and
  fua.RECORD_STATUS = 'A' and
  mf.RECORD_STATUS = 'A' and
  mu.RECORD_STATUS = 'A' and
  m.RECORD_STATUS = 'A' and
  mt.RECORD_STATUS = 'A' and 
  fua.FOLDER_ID_OID = mf.OBJID and
  fua.MBR_ID_OID = m.OBJID and
  fua.USER_ID_OID = mu.OBJID and 
  m.MBR_TYPE_CODE_OID = mt.OBJID 
 ORDER BY mf.FOLDER_ID
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.ppUye</parameter>
        <parameter prefix="" suffix="%">Page.ppKullanici</parameter>
        <parameter prefix="" suffix="%">Page.txtDizin</parameter>
    </parameters>
</popupdata>
