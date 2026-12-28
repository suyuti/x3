<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT 
  a.OBJID as OID, 
  a.MBR_USERCODE as KULLANICI_KODU, 
  a.FIRST_NAME as ADI, 
  a.LAST_NAME as SOYADI, 
  m.MBR_ID as MEMBER,
  a.AGENT_TYPE_OID as TEMSILCI_TURU
FROM 
  MBR_USERS a, 
  MEMBERS m  
 WHERE
  a.MBR_USERCODE LIKE  ?  and
  nvl(a.FIRST_NAME, ' ') LIKE  ?  and
  nvl(a.LAST_NAME, ' ') LIKE  ?  and
  ((m.MBR_ID LIKE ?  and '1' = ? ) or (m.MBR_ID = ? AND '1'<>?)) and
  nvl(a.OP_STAT_SUB_TYPE, ' ') !='KU' and
(( (A.AGENT_TYPE_OID is null or A.AGENT_TYPE_OID is not null)  and '1'<>?)
  OR (A.AGENT_TYPE_OID LIKE (?) AND '1'=?)) 
  AND
  a.RECORD_STATUS = 'A' and
  m.RECORD_STATUS = 'A' and
  m.OBJID = a.MBR_ID_OID AND
  A.OP_STAT LIKE ? AND
  (( (A.OP_STAT_SUB_TYPE is null or A.OP_STAT_SUB_TYPE is not null) and '1'<>?)
  OR (A.OP_STAT_SUB_TYPE LIKE (?) AND '1'=?)) 
ORDER BY a.MBR_USERCODE
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtKullaniciKodu</parameter>
        <parameter prefix="%" suffix="%">Page.txtAdi</parameter>
        <parameter prefix="" suffix="%">Page.txtSoyadi</parameter>
        <parameter prefix="" suffix="%">Page.txtMember</parameter>
        <parameter prefix="" suffix="">Page.txtMemberQueryControler</parameter>
        <parameter prefix="" suffix="">Page.txtMember1</parameter>
        <parameter prefix="" suffix="">Page.txtMemberQueryControler</parameter>
        <parameter prefix="" suffix="">Page.txtTemsilci</parameter>
        <parameter prefix="" suffix="%">Page.cbTemsilciTuru</parameter>
        <parameter prefix="" suffix="">Page.txtTemsilci</parameter>
        <parameter prefix="%" suffix="%">Page.cmbIslemDurumu</parameter>
        <parameter prefix="" suffix="">Page.txtIslemYapamamaNedeni</parameter>
        <parameter prefix="%" suffix="%">Page.cmblslemYapamamaNedeni</parameter>
        <parameter prefix="" suffix="">Page.txtIslemYapamamaNedeni</parameter>
    </parameters>
</popupdata>