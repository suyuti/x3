<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT m.MESSAGE_ID, t.OBJID, t.MSG_SEQ_NO
FROM MESSAGES m, DIBS_DEPO_DEVIR_LISTESI t, MEMBERS mbr
where m.OBJID=t.MSG_ID_OID
and t.MESAJ_TARIHI= to_date(?, 'YYYYMMDD')
and t.OP_STAT='DZ'
and m.MESSAGE_ID like ?
and t.SDR_MBR_ID_OID = mbr.OBJID
and mbr.MBR_ID like ?  
and T.ENTRY_EXIT_CODE = 'C' 
and m.RECORD_STATUS = 'A' 
and t.RECORD_STATUS = 'A' 
and mbr.RECORD_STATUS = 'A' 
</sql>
    <parameters>
    	<parameter prefix="" suffix="">Page.lblToday</parameter>
        <parameter prefix="" suffix="%">Page.txtmesajkodu</parameter>
        <parameter prefix="" suffix="%">Page.lbluyekod</parameter>
    </parameters>
</popupdata>
