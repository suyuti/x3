<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT distinct msg.MESSAGE_ID  as MSG_ID,mfund.MSG_SEQ_NO as MSG_SEQ 
FROM MESSAGES msg,  MFUND_BS_LIST mfund 
WHERE msg.OBJID = mfund.MSG_ID_OID and mfund.OP_STAT='DZ' 
and TO_CHAR(mfund.VALOR_DATE,'YYYYMMDD')&gt;=TO_CHAR(SYSDATE,'YYYYMMDD') 
ORDER BY msg.MESSAGE_ID
</sql>
    <parameters/>
</popupdata>
