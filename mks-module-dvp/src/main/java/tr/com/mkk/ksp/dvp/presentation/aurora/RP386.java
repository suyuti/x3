/*
 * Created on 07.Haz.2004
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dvp.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * 
 * @author aaytar
 * 
 */
public class RP386 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP sqlSp = new SP();
		int index = 0;
		StringBuilder strSql = new StringBuilder();

		strSql.append(" /* RP386 - Zincir Şartlı Virman Raporu */ ");
		strSql.append(" 	SELECT islem_tarihi,	 ");
		strSql.append(" 	         zincir_no,	 ");
		strSql.append(" 	         sozlesme_no,	 ");
		strSql.append(" 	         talimat_sayisi,	 ");
		strSql.append(" 	         sira_no,	 ");
		strSql.append(" 	         zinciri_kuran_uye,	 ");
		strSql.append(" 	         zinciri_kuran_hesap,	 ");
		strSql.append(" 	         gonderen_uye,	 ");
		strSql.append(" 	         gonderen_hesap,	 ");
		strSql.append(" 	         alan_uye,	 ");
		strSql.append(" 	         alan_hesap,	 ");
		strSql.append(" 	         mic,	 ");
		strSql.append(" 	         isin,	 ");
		strSql.append(" 	         ek_tanim,	 ");
		strSql.append(" 	         adet,	 ");
		strSql.append(" 	         net_zincir_adedi,	 ");
		strSql.append(" 	         durum_kodu,	 ");
		strSql.append(" 	         gerceklesme_durumu	 ");
		strSql.append(" 	    FROM (	 ");
		strSql.append(" 	SELECT to_char (nm.preparation_date, 'DD/MM/YYYY HH24:MI:SS') islem_tarihi,	 ");
		strSql.append(" 	       nmd.pool_id zincir_no,	 ");
		strSql.append(" 	       nmd.tx_id sozlesme_no,	 ");
		strSql.append(" 	       nmd.pool_total_no talimat_sayisi,	 ");
		strSql.append(" 	       nmd.pool_inst_no sira_no,	 ");
		strSql.append(" 	       nmd.def_mbr_id zinciri_kuran_uye,	 ");
		strSql.append(" 	       aim.mbr_acc_no zinciri_kuran_hesap,	 ");
		strSql.append(" 	       nmd.sdr_mbr gonderen_uye,	 ");
		strSql.append(" 	       nmd.sdr_acc gonderen_hesap,	 ");
		strSql.append(" 	       nmd.rcv_mbr alan_uye,	 ");
		strSql.append(" 	       nmd.rcv_acc alan_hesap,	 ");
		strSql.append(" 	       mic.mic mic,	 ");
		strSql.append(" 	       nmd.isin isin,	 ");
		strSql.append(" 	       nmd.add_def_code ek_tanim,	 ");
		strSql.append(" 	       nmd.dvp_amount adet,	 ");
		strSql.append(" 	       dcc.net_amount net_zincir_adedi,	 ");
		strSql.append(" 	       (select EC.ERROR_CODE from ERROR_CODES ec where EC.OBJID = nmd.error_code_oid and EC.RECORD_STATUS = 'A') durum_kodu, ");
		strSql.append(" 	       CASE	 ");
		strSql.append(" 	          WHEN     msg.msg_function = 'MAKE_CHAIN_NASDAQ'	 ");
		strSql.append(" 	               AND nmd.chain_status = 'ON'	 ");
		strSql.append(" 	          THEN	 ");
		strSql.append(" 	             'Blokaj Gerçekleşti'	 ");
		strSql.append(" 	          WHEN     msg.msg_function = 'REALIZE_CHAIN_NASDAQ'  ");
		strSql.append(" 	               AND nmd.chain_status = 'ON'	 ");
		strSql.append(" 	          THEN	 ");
		strSql.append(" 	             'Takas Gerçekleşti'	 ");
		strSql.append(" 	          WHEN msg.msg_function = 'REALIZE_CHAIN_NASDAQ'	 ");
		strSql.append(" 	               AND nmd.chain_status = 'GR'	 ");
		strSql.append(" 	          THEN	 ");
		strSql.append(" 	             'Takas Bekleyen'	 ");
		strSql.append(" 	          WHEN msg.msg_function = 'REALIZE_CHAIN_NASDAQ'	 ");
		strSql.append(" 	               AND nmd.chain_status = 'IP'	 ");
		strSql.append(" 	          THEN	 ");
		strSql.append(" 	             'Takas İptal'	 ");
		strSql.append(" 	       END	 ");
		strSql.append(" 	          gerceklesme_durumu	 ");
		strSql.append(" 	  FROM bistech_msg_details nmd,	 ");
		strSql.append(" 	       dvp_chained_contracts dcc,	 ");
		strSql.append(" 	       bistech_messages nm,	 ");
		strSql.append(" 	       dvp_contracts dc,	 ");
		strSql.append(" 	       messages mes,	 ");
		strSql.append(" 	       msg_functions msg,	 ");
		strSql.append(" 	       accs_in_mbrs aim,	 ");
		strSql.append(" 	       isins_mics im,	 ");
		strSql.append(" 	       isins i,	 ");
		strSql.append(" 	       mics mic	 ");
		strSql.append(" 	 WHERE     nmd.record_status = 'A'	 ");
		strSql.append(" 	       AND dcc.record_status = 'A'	 ");
		strSql.append(" 	       AND dc.record_status  = 'A'	 ");
		strSql.append(" 	       AND mes.record_status = 'A'	 ");
		strSql.append(" 	       AND msg.record_status = 'A'	 ");
		strSql.append(" 	       AND aim.record_status = 'A'	 ");
		strSql.append(" 	       AND im.record_status  = 'A'	 ");
		strSql.append(" 	       AND i.record_status   = 'A'	 ");
		strSql.append(" 	       AND mic.record_status = 'A'	 ");
		strSql.append(" 	       AND nmd.dvp_contractno = dc.dvp_contractno	 ");
		strSql.append(" 	       AND dc.objid = dcc.dvp_contractno_oid	 ");
		strSql.append(" 	       AND dcc.msg_id_oid = mes.objid	 ");
		strSql.append(" 	       AND msg.objid = nmd.msg_function_oid	 ");
		strSql.append(" 	       AND nm.sender_ref = nmd.sender_ref	 ");
		strSql.append(" 	       AND dcc.def_acc_no_oid = aim.csd_acc_id_oid	 ");
		strSql.append(" 	       AND nmd.isin = i.isin	 ");
		strSql.append(" 	       AND im.isin_oid = i.objid	 ");
		strSql.append(" 	       AND ((msg.msg_function='MAKE_CHAIN_NASDAQ' and nmd.chain_status='ON') or(msg.msg_function='REALIZE_CHAIN_NASDAQ'))	 ");
		strSql.append(" 	       AND im.mic_oid = mic.objid	 ");
		strSql.append(" 	       AND nmd.pool_id is not null 	 ");

		if (bagIn.existsBagKey("DATE1") && !bagIn.get("DATE1").toString().equals("")) {
			strSql.append("  AND trunc(nm.preparation_date) >= TO_DATE(?,'YYYYMMDD') ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("DATE1").toString());
			index++;
		}
		if (bagIn.existsBagKey("DATE2") && !bagIn.get("DATE2").toString().equals("")) {
			strSql.append("  AND trunc(nm.preparation_date) <= TO_DATE(?,'YYYYMMDD') ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("DATE2").toString());
			index++;
		}
		if (bagIn.existsBagKey("MBR_ID") && !bagIn.get("MBR_ID").toString().equals("")) {
			strSql.append(" AND nmd.def_mbr_id = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MBR_ID").toString());
			index++;
		}
		if (bagIn.existsBagKey("MBR_ACC_NO") && !bagIn.get("MBR_ACC_NO").toString().equals("")) {
			strSql.append(" AND nmd.sdr_acc = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MBR_ACC_NO").toString());
			index++;
		}

		if (bagIn.existsBagKey("GERCEKLESME_DURUMU") && !bagIn.get("GERCEKLESME_DURUMU").toString().equals("")) {
			if(bagIn.get("GERCEKLESME_DURUMU").toString().equals("Bekleyen")) {
			     strSql.append(" AND ((msg.msg_function = 'MAKE_CHAIN_NASDAQ' AND nmd.chain_status in ('GR','ON')) ");
			     strSql.append(" OR (msg.msg_function = 'REALIZE_CHAIN_NASDAQ' AND nmd.chain_status ='GR')) ");}
			else if(bagIn.get("GERCEKLESME_DURUMU").toString().equals("Gerceklesen"))
				strSql.append(" AND msg.msg_function  = 'REALIZE_CHAIN_NASDAQ' AND nmd.chain_status='ON' ");
			else if(bagIn.get("GERCEKLESME_DURUMU").toString().equals("Iptal")) {
				strSql.append(" AND (( msg.msg_function = 'CANCEL_CHAIN_NASDAQ' AND nmd.chain_status in ('GR','ON','IP')) ");
			    strSql.append(" OR ( msg.msg_function = 'MAKE_CHAIN_NASDAQ' AND nmd.chain_status = 'IP') ");
			    strSql.append(" OR ( msg.msg_function = 'REALIZE_CHAIN_NASDAQ' AND nmd.chain_status in ('IP'))) ");}
			
		}
		if (bagIn.existsBagKey("ZINCIR_NO") && !bagIn.get("ZINCIR_NO").toString().equals("")) {
			strSql.append(" AND nmd.pool_id = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ZINCIR_NO").toString());
			index++;
		}

		if (bagIn.existsBagKey("SOZLESME_NO") && !bagIn.get("SOZLESME_NO").toString().equals("")) {
			strSql.append(" AND nmd.tx_id = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("SOZLESME_NO").toString());
			index++;
		}

		if (bagIn.existsBagKey("MIC") && !bagIn.get("MIC").toString().equals("")) {
			strSql.append(" AND mic.mic = ?  ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MIC").toString());
			index++;
		}
		if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
			strSql.append(" AND  nmd.isin = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
			index++;
		}

		if (bagIn.existsBagKey("ADD_DEF_CODE") && !bagIn.get("ADD_DEF_CODE").toString().equals("")) {
			strSql.append("  AND  nmd.add_def_code = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ADD_DEF_CODE")
					.toString());
			index++;
		}
		strSql.append(" 	UNION ALL	 ");
		strSql.append(" 	SELECT to_char (nm.preparation_date, 'DD/MM/YYYY HH24:MI:SS') islem_tarihi,	 ");
		strSql.append(" 	       nmd.pool_id zincir_no,	 ");
		strSql.append(" 	       nmd.tx_id sozlesme_no,	 ");
		strSql.append(" 	       nmd.pool_total_no talimat_sayisi,	 ");
		strSql.append(" 	       nmd.pool_inst_no sira_no,	 ");
		strSql.append(" 	       nmd.def_mbr_id zinciri_kuran_uye,	 ");
		strSql.append(" 	       '' zinciri_kuran_hesap,	 ");
		strSql.append(" 	       nmd.sdr_mbr gonderen_uye,	 ");
		strSql.append(" 	       nmd.sdr_acc gonderen_hesap,	 ");
		strSql.append(" 	       nmd.rcv_mbr alan_uye,	 ");
		strSql.append(" 	       nmd.rcv_acc alan_hesap,	 ");
		strSql.append(" 	       mic.mic mic,	 ");
		strSql.append(" 	       nmd.isin isin,	 ");
		strSql.append(" 	       nmd.add_def_code ek_tanim,	 ");
		strSql.append(" 	       nmd.dvp_amount adet,	 ");
		strSql.append(" 	       0 net_zincir_adedi,	 ");
		strSql.append(" 	       (select EC.ERROR_CODE from ERROR_CODES ec where EC.OBJID = nmd.error_code_oid and EC.RECORD_STATUS = 'A') durum_kodu,");
		strSql.append(" 	       CASE	 ");
		strSql.append(" 	          WHEN     msg.msg_function = 'MAKE_CHAIN_NASDAQ'	 ");
		strSql.append(" 	               AND nmd.chain_status = 'GR'	 ");
		strSql.append(" 	          THEN	 ");
		strSql.append(" 	             'Blokaj Bekleyen'	 ");
		strSql.append(" 	          WHEN     msg.msg_function = 'MAKE_CHAIN_NASDAQ'	 ");
		strSql.append(" 	               AND nmd.chain_status = 'IP'	 ");
		strSql.append(" 	          THEN	 ");
		strSql.append(" 	             'Blokaj İptal'	 ");
	    strSql.append(" 	       END	 ");
		strSql.append(" 	          gerceklesme_durumu	 ");
		strSql.append(" 	  FROM bistech_msg_details nmd,	 ");
		strSql.append(" 	       bistech_messages nm,	 ");
		strSql.append(" 	       msg_functions msg,	 ");
		strSql.append(" 	       isins_mics im,	 ");
		strSql.append(" 	       isins i,	 ");
		strSql.append(" 	       mics mic	 ");
		strSql.append(" 	 WHERE     nmd.record_status = 'A'	 ");
		strSql.append(" 	       AND nm.record_status  = 'A'	 ");
		strSql.append(" 	       AND msg.record_status = 'A'	 ");
		strSql.append(" 	       AND im.record_status  = 'A'	 ");
		strSql.append(" 	       AND i.record_status   = 'A'	 ");
		strSql.append(" 	       AND mic.record_status = 'A'	 ");
		strSql.append(" 	       AND msg.objid = nmd.msg_function_oid	 ");
		strSql.append(" 	       AND msg.msg_function='MAKE_CHAIN_NASDAQ' ");
		strSql.append(" 	       AND nmd.chain_status in ('GR','IP') ");
		strSql.append(" 	       AND nm.sender_ref = nmd.sender_ref	 ");
		strSql.append(" 	       AND nmd.isin = i.isin	 ");
	    strSql.append(" 	       AND im.isin_oid = i.objid	 ");
		strSql.append(" 	       AND im.mic_oid = mic.objid	 ");
		strSql.append(" 	       AND nmd.pool_id is not null 	 ");
	

		if (bagIn.existsBagKey("DATE1") && !bagIn.get("DATE1").toString().equals("")) {
			strSql.append("  AND trunc(nm.preparation_date) >= TO_DATE(?,'YYYYMMDD') ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("DATE1").toString());
			index++;
		}
		if (bagIn.existsBagKey("DATE2") && !bagIn.get("DATE2").toString().equals("")) {
			strSql.append("  AND trunc(nm.preparation_date) <= TO_DATE(?,'YYYYMMDD') ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("DATE2").toString());
			index++;
		}
		if (bagIn.existsBagKey("MBR_ID") && !bagIn.get("MBR_ID").toString().equals("")) {
			strSql.append(" AND nmd.def_mbr_id = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MBR_ID").toString());
			index++;
		}
		if (bagIn.existsBagKey("MBR_ACC_NO") && !bagIn.get("MBR_ACC_NO").toString().equals("")) {
			strSql.append(" AND nmd.sdr_acc = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MBR_ACC_NO").toString());
			index++;
		}
		if (bagIn.existsBagKey("GERCEKLESME_DURUMU") && !bagIn.get("GERCEKLESME_DURUMU").toString().equals("")) {
			if(bagIn.get("GERCEKLESME_DURUMU").toString().equals("Bekleyen")) {
			     strSql.append(" AND ((msg.msg_function = 'MAKE_CHAIN_NASDAQ' AND nmd.chain_status in ('GR','ON')) ");
			     strSql.append(" OR (msg.msg_function = 'REALIZE_CHAIN_NASDAQ' AND nmd.chain_status ='GR')) ");}
			else if(bagIn.get("GERCEKLESME_DURUMU").toString().equals("Gerceklesen"))
				strSql.append(" AND msg.msg_function  = 'REALIZE_CHAIN_NASDAQ' AND nmd.chain_status='ON' ");
			else if(bagIn.get("GERCEKLESME_DURUMU").toString().equals("Iptal")) {
				strSql.append(" AND (( msg.msg_function = 'CANCEL_CHAIN_NASDAQ' AND nmd.chain_status in ('GR','ON','IP')) ");
			    strSql.append(" OR ( msg.msg_function = 'MAKE_CHAIN_NASDAQ' AND nmd.chain_status in ('IP')) ");
			    strSql.append(" OR ( msg.msg_function = 'REALIZE_CHAIN_NASDAQ' AND nmd.chain_status in ('IP'))) ");}
			
		}
		if (bagIn.existsBagKey("ZINCIR_NO") && !bagIn.get("ZINCIR_NO").toString().equals("")) {
			strSql.append(" AND nmd.pool_id = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ZINCIR_NO").toString());
			index++;
		}

		if (bagIn.existsBagKey("SOZLESME_NO") && !bagIn.get("SOZLESME_NO").toString().equals("")) {
			strSql.append(" AND nmd.tx_id = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("SOZLESME_NO").toString());
			index++;
		}

		if (bagIn.existsBagKey("MIC") && !bagIn.get("MIC").toString().equals("")) {
			strSql.append(" AND mic.mic = ?  ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MIC").toString());
			index++;
		}
		if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
			strSql.append(" AND  nmd.isin = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
			index++;
		}

		if (bagIn.existsBagKey("ADD_DEF_CODE") && !bagIn.get("ADD_DEF_CODE").toString().equals("")) {
			strSql.append("  AND  nmd.add_def_code = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ADD_DEF_CODE")
					.toString());
			index++;
		}
		
		strSql.append(" 	UNION ALL	 ");
		strSql.append(" 	SELECT to_char (nm.preparation_date, 'DD/MM/YYYY HH24:MI:SS') islem_tarihi,	 ");
		strSql.append(" 	       nmd.pool_id zincir_no,	 ");
		strSql.append(" 	       NULL,	 ");
		strSql.append(" 	       nmd.pool_total_no talimat_sayisi,	 ");
		strSql.append(" 	       NULL,	 ");
		strSql.append(" 	       nmd.def_mbr_id zinciri_kuran_uye,	 ");
		strSql.append(" 	       NULL,	 ");
		strSql.append(" 	       nmd.sdr_mbr gonderen_uye,	 ");
		strSql.append(" 	       NULL,	 ");
		strSql.append(" 	       nmd.rcv_mbr alan_uye,	 ");
		strSql.append(" 	       NULL,	 ");
		strSql.append(" 	       NULL,	 ");
		strSql.append(" 	       NULL,	 ");
		strSql.append(" 	       NULL,	 ");
		strSql.append(" 	       NULL,	 ");
		strSql.append(" 	       NULL,	 ");
		strSql.append(" 	       (select EC.ERROR_CODE from ERROR_CODES ec where EC.OBJID = nmd.error_code_oid and EC.RECORD_STATUS = 'A') durum_kodu,");
		strSql.append(" 	       CASE	 ");
		strSql.append(" 	          WHEN     msg.msg_function = 'CANCEL_CHAIN_NASDAQ'	 ");
		strSql.append(" 	               AND nmd.chain_status = 'ON'	 ");
		strSql.append(" 	          THEN	 ");
		strSql.append(" 	             'İptal Gerçekleşti'	 ");
		strSql.append(" 	          WHEN     msg.msg_function = 'CANCEL_CHAIN_NASDAQ'	 ");
		strSql.append(" 	               AND nmd.chain_status = 'IP'	 ");
		strSql.append(" 	          THEN	 ");
		strSql.append(" 	             'Takas İptal Hatalı'	 ");
		strSql.append(" 	          WHEN     msg.msg_function = 'CANCEL_CHAIN_NASDAQ'	 ");
		strSql.append(" 	               AND nmd.chain_status = 'GR'	 ");
		strSql.append(" 	          THEN	 ");
		strSql.append(" 	             'İptal Bekleyen'	 ");
	    strSql.append(" 	       END	 ");
		strSql.append(" 	          gerceklesme_durumu	 ");
		strSql.append(" 	  FROM bistech_msg_details nmd,	 ");
		strSql.append(" 	       bistech_messages nm,	 ");
		strSql.append(" 	       msg_functions msg	 ");
		strSql.append(" 	 WHERE     nmd.record_status = 'A'	 ");
        strSql.append(" 	       AND msg.record_status = 'A'	 ");
		strSql.append(" 	       AND nm.sender_ref = nmd.sender_ref	 ");
		strSql.append(" 	       AND msg.objid = nmd.msg_function_oid	 ");
		strSql.append(" 	       AND nmd.pool_id is not null 	 ");
		strSql.append(" 	       AND MSG.MSG_FUNCTION='CANCEL_CHAIN_NASDAQ' 	 ");
		

		if (bagIn.existsBagKey("DATE1") && !bagIn.get("DATE1").toString().equals("")) {
			strSql.append("  AND trunc(nm.preparation_date) >= TO_DATE(?,'YYYYMMDD') ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("DATE1").toString());
			index++;
		}
		if (bagIn.existsBagKey("DATE2") && !bagIn.get("DATE2").toString().equals("")) {
			strSql.append("  AND trunc(nm.preparation_date) <= TO_DATE(?,'YYYYMMDD') ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("DATE2").toString());
			index++;
		}
		if (bagIn.existsBagKey("MBR_ID") && !bagIn.get("MBR_ID").toString().equals("")) {
			strSql.append(" AND nmd.def_mbr_id = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MBR_ID").toString());
			index++;
		}
		if (bagIn.existsBagKey("MBR_ACC_NO") && !bagIn.get("MBR_ACC_NO").toString().equals("")) {
			strSql.append(" AND nmd.sdr_acc = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MBR_ACC_NO").toString());
			index++;
		}
		if (bagIn.existsBagKey("GERCEKLESME_DURUMU") && !bagIn.get("GERCEKLESME_DURUMU").toString().equals("")) {
			if(bagIn.get("GERCEKLESME_DURUMU").toString().equals("Bekleyen")) {
			     strSql.append(" AND ((msg.msg_function = 'MAKE_CHAIN_NASDAQ' AND nmd.chain_status in ('GR','ON')) ");
			     strSql.append(" OR (msg.msg_function = 'REALIZE_CHAIN_NASDAQ' AND nmd.chain_status ='GR')) ");}
			else if(bagIn.get("GERCEKLESME_DURUMU").toString().equals("Gerceklesen"))
				strSql.append(" AND msg.msg_function  = 'REALIZE_CHAIN_NASDAQ' AND nmd.chain_status='ON' ");
			else if(bagIn.get("GERCEKLESME_DURUMU").toString().equals("Iptal")) {
				strSql.append(" AND (( msg.msg_function = 'CANCEL_CHAIN_NASDAQ' AND nmd.chain_status in ('GR','ON','IP')) ");
			    strSql.append(" OR ( msg.msg_function = 'MAKE_CHAIN_NASDAQ' AND nmd.chain_status in ('IP')) ");
			    strSql.append(" OR ( msg.msg_function = 'REALIZE_CHAIN_NASDAQ' AND nmd.chain_status in ('IP'))) ");}
			
		}
		if (bagIn.existsBagKey("ZINCIR_NO") && !bagIn.get("ZINCIR_NO").toString().equals("")) {
			strSql.append(" AND nmd.pool_id = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ZINCIR_NO").toString());
			index++;
		}

		if (bagIn.existsBagKey("SOZLESME_NO") && !bagIn.get("SOZLESME_NO").toString().equals("")) {
			strSql.append(" AND nmd.tx_id = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("SOZLESME_NO").toString());
			index++;
		}

		if (bagIn.existsBagKey("MIC") && !bagIn.get("MIC").toString().equals("")) {
			strSql.append(" AND mic.mic = ?  ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("MIC").toString());
			index++;
		}
		if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
			strSql.append(" AND  nmd.isin = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ISIN").toString());
			index++;
		}

		if (bagIn.existsBagKey("ADD_DEF_CODE") && !bagIn.get("ADD_DEF_CODE").toString().equals("")) {
			strSql.append("  AND  nmd.add_def_code = ? ");
			sqlSp.put("PARAMS", index, "-1", bagIn.get("ADD_DEF_CODE")
					.toString());
			index++;
		}
		strSql.append(" 	     ) ORDER BY islem_tarihi ,zincir_no ,sira_no	 ");
		sqlSp.put("SQL_STR", strSql.toString());
		return sqlSp;
	}
}