<popupdata type="sql">
    <sql dataSource="MKKDS">
		SELECT bankrupt_ref_no AS inv_ref_no, m.mbr_id, inv.registry_no AS inv_reg_no,
		       inv.first_name AS inv_name, inv.last_name AS inv_surname,
		       inv.title AS inv_title,
		       TO_CHAR (notif_date, 'YYYYMMDD') AS notificaiton_date,
		       court_name AS court_name, sentence_no AS sentence_no,
		       bankrupt_bureau AS bankrupt_buerou, bankrupt_file_name AS file_name,
		       bankrupt_comment AS explanation, QUALIFIED_INSTITUTION as QUALIFIED_INSTITUTION
		  FROM investors inv, bankrupts, members m
		 WHERE inv.objid = bankrupts.inv_reg_no_oid
		   AND bankrupts.mbr_id_oid = m.objid
		   AND bankrupts.bankrupt_ref_no LIKE ?
		   AND bankrupts.record_status = 'A'
		   AND inv.record_status = 'A'
		   AND (bankrupts.op_stat IN (?) OR bankrupts.op_stat IN (?))
		   AND bankrupts.OP_CODE IN (?)
		   AND m.MBR_ID LIKE ?
</sql>
    <parameters>
        <parameter prefix="" suffix="%">Page.txtinRefNo</parameter>
        <parameter prefix="" suffix="">Page.OP_STAT1</parameter>
        <parameter prefix="" suffix="">Page.OP_STAT2</parameter>
        <parameter prefix="" suffix="">Page.OP_CODE</parameter>
        <parameter prefix="%" suffix="%">Page.MBR_ID</parameter>
    </parameters>
</popupdata>
