<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT 
  mrr.OBJID as OID,
  mrr.REQUEST_ID as TALEP_ID,
  mrr.REQUEST_TITLE as TALEP_KONUSU
 FROM 
  MEVITAS_REPORT_REQUESTS mrr, 
  MEMBERS m
 WHERE 
  m.MBR_ID like ? and
  mrr.REQUEST_ID like ? and 
  mrr.RECORD_STATUS = 'A' and
  m.RECORD_STATUS = 'A' and
  mrr.MBR_ID_OID = m.OBJID and
  mrr.REQUEST_STAT = 'ON' and 
  mrr.OBJID not in (SELECT mr.REQUEST_ID_OID FROM MEVITAS_REPORTS mr 
 					WHERE mr.RECORD_STATUS = 'A' 
 					AND mr.OP_STAT = 'GR' ) and
  mrr.OBJID in (SELECT mr.REQUEST_ID_OID FROM MEVITAS_REPORTS mr 
 				WHERE mr.RECORD_STATUS = 'A' 
 				AND mr.OP_STAT = 'ON' ) 					
 ORDER BY mrr.REQUEST_ID
</sql>
    <parameters>
        <parameter prefix="" suffix="">Page.ppUye</parameter>
        <parameter prefix="" suffix="%">Page.txtTalepNo</parameter>
    </parameters>
</popupdata>
