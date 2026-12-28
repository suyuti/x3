<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT 
  a.OBJID as OID, 
  a.MBR_USERCODE as KULLANICI_KODU, 
  a.FIRST_NAME as ADI, 
  a.LAST_NAME as SOYADI, 
  m.MBR_ID as MEMBER,
  a.email as EPOSTA
 FROM 
  MBR_USERS a, 
  MEMBERS m  
 WHERE 
  a.MBR_USERCODE LIKE  ?  and
  nvl(a.FIRST_NAME, ' ') LIKE  ?  and
  nvl(a.LAST_NAME, ' ') LIKE  ?  and
  m.MBR_ID = ? and
  (? IS NOT NULL OR a.OP_STAT !='X') and
  a.RECORD_STATUS = 'A' and
  m.RECORD_STATUS = 'A' and
  m.OBJID = a.MBR_ID_OID
 ORDER BY a.MBR_USERCODE
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtKullaniciKodu</parameter>
        <parameter prefix="%" suffix="%">Page.txtAdi</parameter>
        <parameter prefix="" suffix="%">Page.txtSoyadi</parameter>
        <parameter prefix="" suffix="">Page.txtMember</parameter>
		<parameter prefix="" suffix="">Page.checkOpStat</parameter>
    </parameters>
</popupdata>
