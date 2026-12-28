<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT RETEN_REFNO AS RETREFNUM, RETEN_COMMENT AS RETDESC FROM RETENTIONS_ENTRIES  
WHERE ( ?  IS NULL OR RETEN_REFNO LIKE  ? )  and OP_STAT = 'GK' and RECORD_STATUS = 'A' and ( ?  IS NOT NULL and  MBR_ID_OID = ( SELECT DISTINCT OBJID FROM MEMBERS WHERE MBR_ID =  ?  ))
ORDER BY RETEN_REFNO
</sql>
    <parameters>
        <parameter prefix="" suffix="">Page.txtRetRefNum</parameter>
        <parameter prefix="" suffix="%">Page.txtRetRefNum</parameter>
        <parameter prefix="" suffix="">Page.MEMID</parameter>
        <parameter prefix="" suffix="">Page.MEMID</parameter>
    </parameters>
</popupdata>
