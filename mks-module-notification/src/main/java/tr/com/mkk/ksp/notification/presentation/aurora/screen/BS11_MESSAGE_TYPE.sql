<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT distinct mt.OBJID as OID, mt.MSG_TYPE as CODE, mt.MSG_TYPE_DESC as "DESC"
  FROM msg_functions mf ,msg_types mt
 WHERE mf.objid IN (SELECT msg_function_oid
                   FROM notif_rules rul
                  WHERE rul.record_status = 'A' AND rul.notif_channel = 'EM')
   AND mf.record_status = 'A'
   AND mt.record_status = 'A'
   AND mf.msg_type_oid = mt.objid
   AND mt.MSG_TYPE LIKE  ?  
   AND mt.MSG_TYPE_DESC LIKE  ? 
   ORDER BY MSG_TYPE, MSG_TYPE_DESC
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtMesajTipi</parameter>
        <parameter prefix="" suffix="%">Page.txtAciklama</parameter>
    </parameters>
</popupdata>