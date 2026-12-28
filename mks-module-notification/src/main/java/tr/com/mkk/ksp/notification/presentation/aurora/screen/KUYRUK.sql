<popupdata type="sql">
    <sql dataSource="MKKDS">
 SELECT M.MBR_ID AS MBR_ID, 
        NQ.QUEUE_NAME AS QUEUE_NAME, 
        NQ.OBJID AS OBJID
 FROM NOTIF_QUEUES NQ, MEMBERS M
 WHERE NQ.MBR_ID_OID = M.OBJID(+)
   AND NQ.RECORD_STATUS = 'A'
   AND M.MBR_ID LIKE  ? 
   AND NQ.QUEUE_NAME LIKE  ? 
 ORDER BY NQ.QUEUE_NAME
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtMbrCode</parameter>
        <parameter prefix="" suffix="%">Page.txtQueueName</parameter>
    </parameters>
</popupdata>
