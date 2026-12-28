<popupdata type="sql" useBind="true">
    <sql dataSource="MKKDS">
 SELECT OID, SQL_REF, SQL_NAME, EXPECTED_RESULT, MSG_TYPE, MSG_TYPE_DESC, MSG_FUNCTION, SQL_QUERY
FROM(
SELECT 
  qd.OBJID as OID,
  qd.SQL_REF as SQL_REF,
  qd.SQL_NAME as SQL_NAME,
  qd.SQL_EXPECTED_RESULT as EXPECTED_RESULT,
  mt.MSG_TYPE as MSG_TYPE,
  mt.MSG_TYPE_DESC as MSG_TYPE_DESC,
  mf.MSG_FUNCTION as MSG_FUNCTION,
  dbms_lob.substr( qd.SQL_QUERY, 4000, 1 )  as SQL_QUERY
 FROM 
  QUERY_DEFS qd, 
  MSG_TYPES mt,
  MSG_FUNCTIONS mf  
 WHERE 
  qd.SQL_REF LIKE ? and
  qd.SQL_NAME LIKE ? and
  qd.RECORD_STATUS = 'A' and
  mt.RECORD_STATUS(+) = 'A' and
  mf.RECORD_STATUS(+) = 'A' and
  qd.SQL_STAT = 'A' and
  (qd.OP_STAT like ? or 
   qd.OP_STAT like ? or
   qd.OP_STAT like ? ) and
  mt.OBJID(+) = qd.MSG_TYPE_OID and
  mf.objid(+) = qd.MSG_FUNCTION_OID 
  )
  WHERE NVL(MSG_TYPE,'%') LIKE ? and
   NVL(MSG_FUNCTION,'%') LIKE ?
 ORDER BY SQL_REF
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtSqlRef</parameter>
        <parameter prefix="" suffix="%">Page.txtSqlName</parameter>
        <parameter prefix="" suffix="">Page.txtOpStat1</parameter>
        <parameter prefix="" suffix="">Page.txtOpStat2</parameter>
        <parameter prefix="" suffix="">Page.txtOpStat3</parameter>
        <parameter prefix="" suffix="%">Page.ppMsgType</parameter>
        <parameter prefix="" suffix="%">Page.ppMsgFunc</parameter>
    </parameters>
</popupdata>
