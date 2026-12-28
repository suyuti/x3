<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT m.MESSAGE_ID, t.OBJID, t.MSG_SEQ_NO
FROM MESSAGES m, EMKT_DIRECT_SECURITY_OPS t
where m.OBJID=t.ENTRY_MSG_ID_OID
and t.OP_CODE='DZ'
and m.MESSAGE_ID like ?
and T.DEBIT_CREDIT_FLAG= ?
and m.RECORD_STATUS = 'A'
and t.RECORD_STATUS = 'A'
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtmesajkodu</parameter>
        <parameter prefix="" suffix="">Page.DEBIT_CREDIT</parameter>
    </parameters>
</popupdata>
