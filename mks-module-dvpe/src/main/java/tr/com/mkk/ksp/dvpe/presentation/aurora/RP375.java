package tr.com.mkk.ksp.dvpe.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP375 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP spOut = new SP();

		String fromMbrId = bagIn.get("FROM_MBR_ID").toString();
		String fromAccNo = bagIn.get("FROM_ACC_NO").toString();
		String fromSubAccNo = bagIn.get("FROM_SUB_ACC_NO").toString();
		String toMbrId = bagIn.get("TO_MBR_ID").toString();
		String toAccNo = bagIn.get("TO_ACC_NO").toString();
		String toSubAccNo = bagIn.get("TO_SUB_ACC_NO").toString();
		String islemRef = bagIn.get("ISLEM_REF").toString();
		String contractNo = bagIn.get("CONTRACT_NO").toString();
		String orderStat = bagIn.get("ORDER_STAT").toString();
		String valorDate = bagIn.get("VALOR_DATE").toString();
		String valorDate2 = bagIn.get("VALOR_DATE2").toString();
		String isin = bagIn.get("ISIN").toString();
		String addDefCode = bagIn.get("ADD_DEF_CODE").toString();
		String msgType = bagIn.get("MSG_TYPE").toString();
		String bankCode = bagIn.get("BANK_CODE").toString();
		String branchCode = bagIn.get("BRANCH_CODE").toString();
		String warehouseNo = bagIn.get("WAREHOUSE_NO").toString();
		String emktAccNo = bagIn.get("EMKT_ACC_NO").toString();
		String mbMbrId = bagIn.get("MB_MBR_ID").toString();
		String mbAccNo = bagIn.get("MB_ACC_NO").toString();
		String mBranchCode = bagIn.get("BRANCH_CODE").toString();

		StringBuilder strSql = new StringBuilder();

		strSql.append("	  SELECT VALOR_DATE_FORMATSIZ,	  ");
		strSql.append("	         VALORTARIHI,	  ");
		strSql.append("	         ISLEMREFERANSI,	  ");
		strSql.append("	         SOZLESMENUMARASI,	  ");
		strSql.append("	         ISLEM_TURU,	  ");
		strSql.append("	         EMIR_DURUMU,	  ");
		strSql.append("	         GONDERENUYE,	  ");
		strSql.append("	         GONDERENYATIRIMCIHESAPNO,	  ");
		strSql.append("	         GONDERENYATIRIMCIALTHESAPNO,	  ");
		strSql.append("	         GONDERENYATIRIMCIREFERANSI,	  ");
		strSql.append("	         SDR_INVS_TAX_NO,	  ");
		strSql.append("	         ALANUYE,	  ");
		strSql.append("	         ALANYATIRIMCIHESAPNO,	  ");
		strSql.append("	         ALANYATIRIMCIALTHESAPNO,	  ");
		strSql.append("	         MIC,	  ");
		strSql.append("	         ISIN,	  ");
		strSql.append("	         EKTANIM,	  ");
		strSql.append("	         ADET,	  ");
		strSql.append("	         TUTAR,	  ");
		strSql.append("	         DOVIZKODU,	  ");
		strSql.append("	         TOLERANS,	  ");
		strSql.append("	         ISLEMTARIHI,	  ");
		strSql.append("	         SONGERCEKLESMETARIHI,	  ");
		strSql.append("	         PURCHASING_DATE,	  ");
		strSql.append("	         PURCHASING_COST,	  ");
		strSql.append("	         TAX_RATE,	  ");
		strSql.append("	         ISLEMYAPANKULLANICIKODU,  ");
		strSql.append("	         ONCELIK, ");
		strSql.append("	         ACIKLAMA, ");
		strSql.append("	         CORRMBR, ");
		strSql.append("	         CORRACC, ");
		strSql.append("	         CORRBRCH, ");
		strSql.append("	         EMKTMBR, ");
		strSql.append("	         EMKTACC, ");
		strSql.append("	         EMKTBRNC, ");
		strSql.append("	         EMKTDEPO ");
		strSql.append("	    FROM (	  ");

		if (orderStat.equals("") || !orderStat.equals("GR")) {

			strSql.append(" /* RP375 */ ");
			strSql.append(" SELECT ");
			strSql.append(" fop.valor_date valor_date_formatsiz, ");
			strSql.append(" to_char (fop.valor_date, 'DD/MM/YYYY') valortarihi, ");
			strSql.append(" fop.fop_msg_ref islemreferansi, ");
			strSql.append(" ( SELECT dvpc.dvp_contractno FROM fop_matched_orders fo, dvp_contracts dvpc ");
			strSql.append(
					"    WHERE fo.record_status = 'A' AND dvpc.record_status = 'A' AND dvpc.objid = fo.DVP_CONTRACT_OID AND nvl(fo.REASON_CODE, ' ')  <> 'I' ");
			strSql.append(" AND ( fo.matched_fop_order_oid = fop.objid OR fo.fop_order_oid = fop.objid) ) SOZLESMENUMARASI,  ");
			strSql.append(" decode (fop.fop_msg_type,  'S', 'Gönderim',  'B', 'Alım') islem_turu, ");
			strSql.append(
					" decode (fop.fop_type,'U', 'Eslesmemis','M', 'Eslesmis','C', 'Iptal','R', 'Hatali', 'B', 'TCMB Bekleyen', 'X', 'TCMB İptal Bekleyen', 'G', 'Gerçekleşti', '')emir_durumu, ");
			strSql.append(" from_mbrs.mbr_id gonderenuye, ");
			strSql.append(" from_aim.mbr_acc_no gonderenyatirimcihesapno, ");
			strSql.append(" from_sa.sub_acc_code gonderenyatirimcialthesapno, ");
			strSql.append(" fop.sdr_inv_ref gonderenyatirimcireferansi, ");
			strSql.append(" fop.sdr_inv_tax_no sdr_invs_tax_no, ");
			strSql.append(" to_mbrs.mbr_id alanuye, ");
			strSql.append(" to_aim.mbr_acc_no alanyatirimcihesapno, ");
			strSql.append(" to_sa.sub_acc_code alanyatirimcialthesapno, ");
			strSql.append(" mcs.mic mic, ");
			strSql.append(" isns.isin isin, ");
			strSql.append(" sad.add_def_code ektanim, ");
			strSql.append(" fop.trans_amount adet, ");
			strSql.append(" fop.cash_amount tutar, ");
			strSql.append(" cur.curr_desc DOVIZKODU, ");
			strSql.append(" decode(fop.tlrn_flag, 'H','Hayır','E','Evet','')tolerans, ");
			strSql.append(" to_char (fop.trade_date, 'DD/MM/YYYY') islemtarihi,  ");
			strSql.append(" to_char (fop.expiry_date, 'DD/MM/YYYY') songerceklesmetarihi, ");
			strSql.append(" to_char (fop.purchasing_date, 'DD/MM/YYYY') purchasing_date, ");
			strSql.append(" decode (fop.purchasing_cost, null, '', purchasing_cost)purchasing_cost, ");
			strSql.append(" decode (fop.tax_rate, null, '', tax_rate) tax_rate, ");
			strSql.append(" mu.mbr_usercode ISLEMYAPANKULLANICIKODU, ");
			strSql.append(" FOP.MBR_PRIORITY ONCELIK, ");
			strSql.append(" FOP.EXPL ACIKLAMA, ");
			strSql.append(" SD.CORRBANK_MBR CORRMBR, ");
			strSql.append(" SD.CORRBANK_ACC CORRACC, ");
			strSql.append(" SD.CORRBANK_BRCH CORRBRCH, ");
			strSql.append(" emkt_mbrs.mbr_id EMKTMBR, ");
			strSql.append(" SD.EMKT_ACC EMKTACC, ");
			strSql.append(" BRC.BRANCH_CODE EMKTBRNC, ");
			strSql.append(" sd.emkt_depo_id EMKTDEPO ");
			strSql.append(" from fop_orders fop, ");
			strSql.append(" members from_mbrs, ");
			strSql.append(" accs_in_mbrs from_aim, ");
			strSql.append(" sub_accounts from_sa, ");
			strSql.append(" members to_mbrs, ");
			strSql.append(" accs_in_mbrs to_aim, ");
			strSql.append(" sub_accounts to_sa, ");
			strSql.append(" mics mcs, ");
			strSql.append(" isins isns, ");
			strSql.append(" isins_mics im, ");
			strSql.append(" sec_additional_defs sad, ");
			strSql.append(" messages msgs, ");
			strSql.append(" mbr_users mu, ");
			strSql.append(" currencies cur, ");
			strSql.append(" sve_dtls sd, ");
			strSql.append(" members emkt_mbrs, ");
			strSql.append(" BANK_BRANCHES BRC ");
			strSql.append(" where     fop.record_status (+) = 'A' ");
			strSql.append(" and from_mbrs.record_status = 'A' ");
			strSql.append(" and from_aim.record_status = 'A' ");
			strSql.append(" and from_sa.record_status = 'A' ");
			strSql.append(" and to_mbrs.record_status = 'A' ");
			strSql.append(" and to_aim.record_status = 'A' ");
			strSql.append(" and to_sa.record_status = 'A' ");
			strSql.append(" and mcs.record_status = 'A' ");
			strSql.append(" and isns.record_status = 'A' ");
			strSql.append(" and im.record_status = 'A' ");
			strSql.append(" and sad.record_status = 'A' ");
			strSql.append(" and msgs.record_status = 'A' ");
			strSql.append(" and mu.record_status = 'A' ");
			strSql.append(" and cur.record_status = 'A' ");
			strSql.append(" and sd.record_status (+) = 'A' ");
			strSql.append(" and emkt_mbrs.record_status (+) = 'A' ");
			strSql.append(" AND BRC.RECORD_STATUS (+) = 'A' ");
			strSql.append(" AND SD.EMKT_BRNC_OID = BRC.OBJID (+) ");
			strSql.append(" and emkt_mbrs.objid (+) = sd.emkt_mbr_oid ");
			strSql.append(" and fop.sve_dtls_oid = sd.objid (+) ");
			strSql.append(" and fop.curr_code_oid = cur.objid ");
			strSql.append(" and fop.sdr_mbr_id_oid = from_mbrs.objid ");
			strSql.append(" and fop.sdr_inv_acc_oid = from_aim.csd_acc_id_oid ");
			strSql.append(" and fop.sdr_inv_sub_acc_oid = from_sa.objid ");
			strSql.append(" and fop.rcv_mbr_id_oid = to_mbrs.objid ");
			strSql.append(" and fop.rcv_inv_acc_oid = to_aim.csd_acc_id_oid ");
			strSql.append(" and fop.rcv_inv_sub_acc_oid = to_sa.objid ");
			strSql.append(" and fop.isin_mic_oid = im.objid ");
			strSql.append(" and im.isin_oid = isns.objid ");
			strSql.append(" and im.mic_oid = mcs.objid ");
			strSql.append(" and fop.add_def_code_oid = sad.objid ");
			strSql.append(" and msgs.objid =decode (fop.fop_type,'C', fop.canc_msg_id_oid,fop.msg_id_oid) ");
			strSql.append(" and msgs.sdr_usercode_oid = mu.objid ");

			if (!orderStat.equals("")) {
				strSql.append(" AND FOP.FOP_TYPE =? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", orderStat);
			}

			if (!msgType.equals("")) {
				strSql.append(" AND FOP.FOP_MSG_TYPE =? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", msgType);
			}

			if (!islemRef.equals("")) {
				strSql.append(" AND FOP.FOP_MSG_REF =? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", islemRef);
			}

			if (!valorDate.equals("")) {
				strSql.append(" AND FOP.VALOR_DATE >=TO_DATE(?,'YYYYMMDD') ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate);
			}

			if (!valorDate2.equals("")) {
				strSql.append(" AND FOP.VALOR_DATE <=TO_DATE(?,'YYYYMMDD') ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate2);
			}

			if (!fromMbrId.equals("")) {
				strSql.append(" AND FROM_MBRS.MBR_ID=?  ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromMbrId);
			}

			if (!fromAccNo.equals("")) {
				strSql.append(" AND FROM_AIM.MBR_ACC_NO=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromAccNo);
			}

			if (!fromSubAccNo.equals("")) {
				strSql.append(" AND FROM_SA.SUB_ACC_CODE=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromSubAccNo);
			}

			if (!toMbrId.equals("")) {
				strSql.append(" AND TO_MBRS.MBR_ID=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toMbrId);
			}

			if (!toAccNo.equals("")) {
				strSql.append(" AND TO_AIM.MBR_ACC_NO=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toAccNo);
			}

			if (!toSubAccNo.equals("")) {
				strSql.append(" AND TO_SA.SUB_ACC_CODE=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toSubAccNo);
			}

			if (!isin.equals("")) {
				strSql.append(" AND ISNS.ISIN=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
			}

			if (!addDefCode.equals("")) {
				strSql.append(" AND SAD.ADD_DEF_CODE=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", addDefCode);
			}

			if (!contractNo.equals("")) {
				strSql.append(" AND dvpc.dvp_contractno=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", contractNo);
			}
			if (!bankCode.equals("")) {
				strSql.append(" AND emkt_mbrs.mbr_id=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bankCode);
			}
			if (!branchCode.equals("")) {
				strSql.append(" AND BRC.BRANCH_CODE=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", branchCode);
			}
			if (!warehouseNo.equals("")) {
				strSql.append(" AND sd.emkt_depo_id=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", warehouseNo);
			}
			if (!emktAccNo.equals("")) {
				strSql.append(" AND SD.EMKT_ACC=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", emktAccNo);
			}
			if (!mbMbrId.equals("")) {
				strSql.append(" AND SD.CORRBANK_MBR=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbMbrId);
			}
			if (!mbAccNo.equals("")) {
				strSql.append(" AND SD.CORRBANK_ACC=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbAccNo);
			}
			if (!mBranchCode.equals("")) {
				strSql.append(" AND SD.CORRBANK_BRCH=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbAccNo);
			}
		}

		if (orderStat.equals("") || orderStat.equals("GR")) {

			if (orderStat.equals("")) {
				strSql.append(" UNION ALL ");
			}

			strSql.append(" SELECT ");
			strSql.append(" fop.valor_date valor_date_formatsiz, ");
			strSql.append(" to_char (fop.valor_date, 'DD/MM/YYYY') valortarihi, ");
			strSql.append(" fop.fop_msg_ref islemreferansi, ");
			strSql.append(" '0' SOZLESMENUMARASI, ");
			strSql.append(" decode (fop.fop_msg_type,  'S', 'Gönderim',  'B', 'Alım') islem_turu, ");
			strSql.append(" 'Giriş' EMIR_DURUMU, ");
			strSql.append(" from_mbrs.mbr_id gonderenuye, ");
			strSql.append(" from_aim.mbr_acc_no gonderenyatirimcihesapno, ");
			strSql.append(" from_sa.sub_acc_code gonderenyatirimcialthesapno, ");
			strSql.append(" fop.sdr_inv_ref gonderenyatirimcireferansi, ");
			strSql.append(" fop.sdr_inv_tax_no sdr_invs_tax_no, ");
			strSql.append(" to_mbrs.mbr_id alanuye, ");
			strSql.append(" to_aim.mbr_acc_no alanyatirimcihesapno, ");
			strSql.append(" to_sa.sub_acc_code alanyatirimcialthesapno, ");
			strSql.append(" mcs.mic mic, ");
			strSql.append(" isns.isin isin, ");
			strSql.append(" sad.add_def_code ektanim, ");
			strSql.append(" fop.trans_amount adet, ");
			strSql.append(" fop.cash_amount tutar, ");
			strSql.append(" cur.curr_desc DOVIZKODU, ");
			strSql.append(" decode(fop.tlrn_flag, 'H','Hayır','E','Evet','')tolerans, ");
			strSql.append(" to_char (fop.trade_date, 'DD/MM/YYYY') islemtarihi,  ");
			strSql.append(" to_char (fop.expiry_date, 'DD/MM/YYYY') songerceklesmetarihi, ");
			strSql.append(" to_char (fop.purchasing_date, 'DD/MM/YYYY') purchasing_date, ");
			strSql.append(" decode (fop.purchasing_cost, null, '', purchasing_cost)purchasing_cost, ");
			strSql.append(" decode (fop.tax_rate, null, '', tax_rate) tax_rate, ");
			strSql.append(" mu.mbr_usercode ISLEMYAPANKULLANICIKODU, ");
			strSql.append(" FOP.MBR_PRIORITY ONCELIK, ");
			strSql.append(" FOP.EXPL ACIKLAMA, ");
			strSql.append(" SD.CORRBANK_MBR CORRMBR, ");
			strSql.append(" SD.CORRBANK_ACC CORRACC, ");
			strSql.append(" SD.CORRBANK_BRCH CORRBRCH, ");
			strSql.append(" emkt_mbrs.mbr_id EMKTMBR, ");
			strSql.append(" SD.EMKT_ACC EMKTACC, ");
			strSql.append(" BRC.BRANCH_CODE EMKTBRNC, ");
			strSql.append(" sd.emkt_depo_id EMKTDEPO ");
			strSql.append(" from FOP_ORDER_ENTRIES fop, ");
			strSql.append(" members from_mbrs, ");
			strSql.append(" accs_in_mbrs from_aim, ");
			strSql.append(" sub_accounts from_sa, ");
			strSql.append(" members to_mbrs, ");
			strSql.append(" accs_in_mbrs to_aim, ");
			strSql.append(" sub_accounts to_sa, ");
			strSql.append(" mics mcs, ");
			strSql.append(" isins isns, ");
			strSql.append(" isins_mics im, ");
			strSql.append(" sec_additional_defs sad, ");
			strSql.append(" messages msgs, ");
			strSql.append(" mbr_users mu, ");
			strSql.append(" currencies cur, ");
			strSql.append(" sve_dtls sd, ");
			strSql.append(" members emkt_mbrs, ");
			strSql.append(" BANK_BRANCHES BRC ");
			strSql.append(" where     fop.record_status (+) = 'A' ");
			strSql.append(" and from_mbrs.record_status = 'A' ");
			strSql.append(" and from_aim.record_status = 'A' ");
			strSql.append(" and from_sa.record_status = 'A' ");
			strSql.append(" and to_mbrs.record_status = 'A' ");
			strSql.append(" and to_aim.record_status = 'A' ");
			strSql.append(" and to_sa.record_status = 'A' ");
			strSql.append(" and mcs.record_status = 'A' ");
			strSql.append(" and isns.record_status = 'A' ");
			strSql.append(" and im.record_status = 'A' ");
			strSql.append(" and sad.record_status = 'A' ");
			strSql.append(" and msgs.record_status = 'A' ");
			strSql.append(" and mu.record_status = 'A' ");
			strSql.append(" and cur.record_status = 'A' ");
			strSql.append(" and sd.record_status (+) = 'A' ");
			strSql.append(" and emkt_mbrs.record_status (+) = 'A' ");
			strSql.append(" AND BRC.RECORD_STATUS (+) = 'A' ");
			strSql.append(" AND SD.EMKT_BRNC_OID = BRC.OBJID (+) ");
			strSql.append(" and emkt_mbrs.objid (+) = sd.emkt_mbr_oid ");
			strSql.append(" and fop.sve_dtls_oid = sd.objid (+) ");
			strSql.append(" and fop.curr_code_oid = cur.objid ");
			strSql.append(" and fop.sdr_mbr_id_oid = from_mbrs.objid ");
			strSql.append(" and fop.sdr_inv_acc_oid = from_aim.csd_acc_id_oid ");
			strSql.append(" and fop.sdr_inv_sub_acc_oid = from_sa.objid ");
			strSql.append(" and fop.rcv_mbr_id_oid = to_mbrs.objid ");
			strSql.append(" and fop.rcv_inv_acc_oid = to_aim.csd_acc_id_oid ");
			strSql.append(" and fop.rcv_inv_sub_acc_oid = to_sa.objid ");
			strSql.append(" and fop.isin_mic_oid = im.objid ");
			strSql.append(" and im.isin_oid = isns.objid ");
			strSql.append(" and im.mic_oid = mcs.objid ");
			strSql.append(" and fop.add_def_code_oid = sad.objid ");
			strSql.append(" and msgs.objid = fop.msg_id_oid  ");
			strSql.append(" and msgs.sdr_usercode_oid = mu.objid ");
			strSql.append(" AND FOP.FOP_ORDER_OID is null ");
			strSql.append(" AND FOP.OP_STAT =? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", orderStat);

			if (!msgType.equals("")) {
				strSql.append(" AND FOP.FOP_MSG_TYPE =? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", msgType);
			}

			if (!islemRef.equals("")) {
				strSql.append(" AND FOP.FOP_MSG_REF =? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", islemRef);
			}

			if (!valorDate.equals("")) {
				strSql.append(" AND FOP.VALOR_DATE >=TO_DATE(?,'YYYYMMDD') ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate);
			}

			if (!valorDate2.equals("")) {
				strSql.append(" AND FOP.VALOR_DATE <=TO_DATE(?,'YYYYMMDD') ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", valorDate2);
			}

			if (!fromMbrId.equals("")) {
				strSql.append(" AND FROM_MBRS.MBR_ID=?  ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromMbrId);
			}

			if (!fromAccNo.equals("")) {
				strSql.append(" AND FROM_AIM.MBR_ACC_NO=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromAccNo);
			}

			if (!fromSubAccNo.equals("")) {
				strSql.append(" AND FROM_SA.SUB_ACC_CODE=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", fromSubAccNo);
			}

			if (!toMbrId.equals("")) {
				strSql.append(" AND TO_MBRS.MBR_ID=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toMbrId);
			}

			if (!toAccNo.equals("")) {
				strSql.append(" AND TO_AIM.MBR_ACC_NO=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toAccNo);
			}

			if (!toSubAccNo.equals("")) {
				strSql.append(" AND TO_SA.SUB_ACC_CODE=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", toSubAccNo);
			}

			if (!isin.equals("")) {
				strSql.append(" AND ISNS.ISIN=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", isin);
			}

			if (!addDefCode.equals("")) {
				strSql.append(" AND SAD.ADD_DEF_CODE=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", addDefCode);
			}

			if (!contractNo.equals("")) {
				strSql.append(" AND dvpc.dvp_contractno=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", contractNo);
			}
			if (!bankCode.equals("")) {
				strSql.append(" AND emkt_mbrs.mbr_id=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bankCode);
			}
			if (!branchCode.equals("")) {
				strSql.append(" AND BRC.BRANCH_CODE=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", branchCode);
			}
			if (!warehouseNo.equals("")) {
				strSql.append(" AND sd.emkt_depo_id=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", warehouseNo);
			}
			if (!emktAccNo.equals("")) {
				strSql.append(" AND SD.EMKT_ACC=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", emktAccNo);
			}
			if (!mbMbrId.equals("")) {
				strSql.append(" AND SD.CORRBANK_MBR=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbMbrId);
			}
			if (!mbAccNo.equals("")) {
				strSql.append(" AND SD.CORRBANK_ACC=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbAccNo);
			}
			if (!mBranchCode.equals("")) {
				strSql.append(" AND SD.CORRBANK_BRCH=? ");
				spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", mbAccNo);
			}
		}

		strSql.append(" ) ");
		strSql.append(" ORDER BY ");
		strSql.append(" VALOR_DATE_FORMATSIZ, ");

		if (msgType.equals("S")) { // mesaj tipi gönderim ise alan üyeye göre
									// sırala
			strSql.append(" ALANUYE, ");
			strSql.append(" GONDERENUYE, ");
		}
		else if (msgType.equals("B")) { // // mesaj tipi alım ise gönderen üyeye
										// göre sırala
			strSql.append(" GONDERENUYE, ");
			strSql.append(" ALANUYE, ");
		}
		strSql.append(" ISIN ");
		strSql.append(" ASC ");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}

}
