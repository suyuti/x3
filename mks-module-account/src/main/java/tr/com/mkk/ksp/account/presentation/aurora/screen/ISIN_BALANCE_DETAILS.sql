<popupdata type="sql">
    <sql dataSource="MKKDS">
SELECT DISTINCT sc.sec_class_desc AS SEC_CLASS_DESC, 'VAR' BALANCE_DETAIL 
           FROM sec_classes sc, sec_types st, isins i, isins_mics im
          WHERE st.sec_class_code_oid = sc.objid
		  	AND i.det_class_code = st.objid
            AND i.objid = im.isin_oid
			AND sc.record_status = 'A'
            AND st.record_status = 'A'
			AND i.record_status = 'A'
			AND im.record_status = 'A'
            AND im.objid IN (
                   -- Hesap bakiyesi
                   SELECT DISTINCT b.isin_mic_oid
                              FROM account_identities ai,
                                   investors inv,
                                   balances b
                             WHERE ai.registry_no_oid = inv.objid
                               AND inv.registry_no = ?
                               AND ai.csd_acc_id_oid = ?
                               AND b.csd_acc_id_oid = ai.csd_acc_id_oid
                               AND b.sub_acc_code_oid <> 'RHNA'
                               AND b.balance <> 0
                               AND b.is_last = 'E'
							   AND inv.record_status = 'A'
                               AND ai.record_status = 'A'
                   UNION
                   -- Rehin bakiyesi
                   -- Pl_balance varsa
                   SELECT DISTINCT pb.isin_mic_oid
                              FROM pl_list pl,
                                   pl_balance pb,
                                   account_identities ai,
                                   investors inv
                             WHERE pl.sdr_acc_id_oid = ai.csd_acc_id_oid
                               AND pl.rcv_subacc_no_oid = 'RHNA'
                               AND pb.pl_oid = pl.objid
                               AND pb.pl_balance > 0
                               AND ai.registry_no_oid = inv.objid
                               AND inv.registry_no = ?
                               AND ai.csd_acc_id_oid = ?
                               AND inv.record_status = 'A'
                               AND ai.record_status = 'A'
							   AND pl.record_status = 'A'
                               AND pb.record_status = 'A'
                   UNION
                   -- Pl_balance yoksa
                   SELECT DISTINCT pb.isin_mic_oid
                              FROM pl_list pl,
                                   pl_balance pb,
                                   account_identities ai,
                                   investors inv,
                                   gk_balances gb,
                                   gk_lists gl
                             WHERE pl.sdr_acc_id_oid = ai.csd_acc_id_oid
                               AND pl.rcv_subacc_no_oid = 'RHNA'
                               AND pb.pl_oid = pl.objid
                               AND pb.pl_balance = 0
                               AND ai.registry_no_oid = inv.objid
                               AND inv.registry_no = ?
                               AND ai.csd_acc_id_oid = ?
                               AND gl.pl_list_oid = pl.objid
                               AND gb.gk_list_oid = gl.objid
                               AND gb.balance > 0
                               AND gl.record_status = 'A'
                               AND gb.record_status = 'A'
							   AND pl.record_status = 'A'
                               AND pb.record_status = 'A'
							   AND inv.record_status = 'A'
                               AND ai.record_status = 'A')
</sql>
    <parameters>
        <parameter prefix="" suffix="">Page.REGISTRY_NO</parameter>
        <parameter prefix="" suffix="">Page.CSD_ACC_ID_OID</parameter>
        <parameter prefix="" suffix="">Page.REGISTRY_NO</parameter>
        <parameter prefix="" suffix="">Page.CSD_ACC_ID_OID</parameter>
        <parameter prefix="" suffix="">Page.REGISTRY_NO</parameter>
        <parameter prefix="" suffix="">Page.CSD_ACC_ID_OID</parameter>
    </parameters>
</popupdata>
