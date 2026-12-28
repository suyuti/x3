package tr.com.mkk.ksp.collateral.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP036 extends AbstractReport {

	public SP generateSQLString(CSBag inBag) throws Exception {

		SP spOut = new SP();
		int index = 0;
		StringBuilder sqlStr = new StringBuilder();

		if (inBag.get("Islem_Tarihi").toString().compareTo(new MKKDateTime(true).toDateString()) == 0) {

			sqlStr.append("	SELECT  /*RP036 - Değer Raporu*/ ");
			sqlStr.append("	AIM1.MBR_ACC_NO GONDEREN_HESAP, MBRS1.MBR_ID GONDEREN_UYE, ");

			sqlStr.append(" (select LISTAGG( case when inv.first_name is not null and inv.last_name is not null then inv.first_name || ' ' ||inv.last_name else ");
			sqlStr.append("  nvl(nvl(inv.title, inv.mersis_title), ' ') end , ', ') WITHIN GROUP (ORDER BY inv.creation_date)  ");
			sqlStr.append(" from account_identities ai, investors inv where inv.OBJID = ai.REGISTRY_NO_OID and ai.record_status = 'A' and inv.record_status = 'A' ");
			sqlStr.append(" and ai.CSD_ACC_ID_OID =AIM1.CSD_ACC_ID_OID  group by ai.csd_acc_id_oid ) GONDEREN_AD_SOYAD_UNVAN, ");
			sqlStr.append("	MBRS3.MBR_ID SAKLAMA_UYE, ");
			sqlStr.append("	MCS.MIC MIC, ISNS.ISIN ISIN, ");
			sqlStr.append("	PL.PL_CONTRACTNO RT_REFERANSI, SAD.ADD_DEF_CODE EK_TANIM,  ");
			sqlStr.append(" DECODE(PL.PL_REASON, "+ RP037.PL_REASON_VALUES+" ) RT_NEDENI,  ");
			sqlStr.append("	TO_CHAR(PLB.PL_BALANCE) ADET, TO_CHAR((PLB.PL_BALANCE*NVL(SP.CLOSING_PRICE_S2,0))) RT_DEGERI,  ");
			sqlStr.append("	AIM3.MBR_ACC_NO SAKLAMA_HESAP, SA3.SUB_ACC_CODE SAKLAMA_ALT_HESAP, ");

			sqlStr.append(" (select LISTAGG( case when inv.first_name is not null and inv.last_name is not null then inv.first_name || ' ' ||inv.last_name else ");
			sqlStr.append("  nvl(nvl(inv.title, inv.mersis_title), ' ') end , ', ') WITHIN GROUP (ORDER BY inv.creation_date)  ");
			sqlStr.append(" from account_identities ai, investors inv where inv.OBJID = ai.REGISTRY_NO_OID and ai.record_status = 'A' and inv.record_status = 'A' ");
			sqlStr.append(" and ai.CSD_ACC_ID_OID =AIM3.CSD_ACC_ID_OID  group by ai.csd_acc_id_oid ) SAKLAMACI_AD_SOYAD_UNVAN, ");

			sqlStr.append("	? BAKIYE_TARIHI, ");

			sqlStr.append("	PLB.ALT_ART_FLAG ALT_ART_REHIN_BILGISI ");

			sqlStr.append("	FROM PL_LIST PL, PL_BALANCE PLB,  ");
			sqlStr.append("	MEMBERS MBRS1, MEMBER_CLASSES MC1,  ");
			sqlStr.append("	ACCS_IN_MBRS AIM1, SUB_ACCOUNTS SA1,  ");
			sqlStr.append("	MEMBERS MBRS3, ACCS_IN_MBRS AIM3,  ");
			sqlStr.append("	SUB_ACCOUNTS SA3,  ");
			sqlStr.append("	MICS MCS, ISINS ISNS,  ");
			sqlStr.append("	SEC_ADDITIONAL_DEFS SAD,ISINS_MICS IM,  ");
			sqlStr.append("	SECURITY_PRICES SP  ");

			sqlStr.append("	WHERE PL.RECORD_STATUS='A'  ");
			sqlStr.append("	AND PLB.RECORD_STATUS='A'   ");
			sqlStr.append("	AND MBRS1.RECORD_STATUS='A'  ");
			sqlStr.append("	AND MC1.RECORD_STATUS='A'  ");
			sqlStr.append("	AND AIM1.RECORD_STATUS='A'  ");
			sqlStr.append("	AND SA1.RECORD_STATUS='A'  ");
			sqlStr.append("	AND MBRS3.RECORD_STATUS='A'  ");
			sqlStr.append("	AND AIM3.RECORD_STATUS='A'  ");
			sqlStr.append("	AND SA3.RECORD_STATUS='A'  ");
			sqlStr.append("	AND MCS.RECORD_STATUS='A'  ");
			sqlStr.append("	AND ISNS.RECORD_STATUS='A'  ");
			sqlStr.append("	AND SAD.RECORD_STATUS='A'  ");
			sqlStr.append("	AND IM.RECORD_STATUS='A'  ");
			sqlStr.append("	AND SP.RECORD_STATUS(+)='A' ");
			sqlStr.append("	AND PL.OBJID = PLB.PL_OID AND PLB.ISIN_MIC_OID=SP.ISIN_MIC_OID(+)  ");
			sqlStr.append("	AND SP.EXCH_PRICE_DATE(+)= to_date(?,'YYYYMMDD')");
			sqlStr.append("	AND PL.SDR_MBR_ID_OID=MBRS1.OBJID  ");
			sqlStr.append("	AND MBRS1.MBR_CLASS_CODE_OID=MC1.OBJID  ");
			sqlStr.append("	AND PL.RCV_MBR_ID_OID=MBRS3.OBJID  ");
			sqlStr.append("	AND PL.PL_RCV_ACC_ID_OID=AIM3.CSD_ACC_ID_OID  ");
			sqlStr.append("	AND PL.RCV_SUBACC_NO_OID=SA3.OBJID  ");
			sqlStr.append("	AND PLB.ISIN_MIC_OID=IM.OBJID  ");
			sqlStr.append("	AND IM.MIC_OID=MCS.OBJID  ");
			sqlStr.append("	AND IM.ISIN_OID=ISNS.OBJID  ");
			sqlStr.append("	AND PLB.ADD_DEF_CODE_OID=SAD.OBJID  ");
			sqlStr.append("	AND PL.SDR_ACC_ID_OID=AIM1.CSD_ACC_ID_OID  ");
			sqlStr.append("	AND PL.SDR_SUBACC_NO_OID=SA1.OBJID  ");
			sqlStr.append("	AND PLB.PL_BALANCE > 0  ");

			spOut.put("PARAMS", index++, "-1", new MKKDateTime(true).toFormatedString(MKKDateTimeFormat.Date_Slash));
			spOut.put("PARAMS", index++, "-1", MKKDateTimeUtil.addDays(-1).toDateString());

			if (!inBag.get("Uye_Turu").toString().equals("")) {
				sqlStr.append("	 AND MC1.MBR_CLASS_CODE = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("Uye_Turu").toString());
				index++;
			}

			if (!inBag.get("RT_Gonderen_Uye").toString().equals("")) {
				sqlStr.append("	 AND MBRS1.MBR_ID = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("RT_Gonderen_Uye").toString());
				index++;
			}

			if (!inBag.get("RT_Saklayan_Uye").toString().equals("")) {
				sqlStr.append("	 AND MBRS3.MBR_ID = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("RT_Saklayan_Uye").toString());
				index++;
			}

			if (!inBag.get("RT_Referansi").toString().equals("")) {
				sqlStr.append("	 AND PL.PL_CONTRACTNO = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("RT_Referansi").toString());
				index++;
			}

			if (!inBag.get("Saklama_Hesap_No").toString().equals("")) {
				sqlStr.append(" AND AIM3.MBR_ACC_NO = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("Saklama_Hesap_No").toString());
				index++;
			}

			if (!inBag.get("Saklama_Alt_Hesap_No").toString().equals("")) {
				sqlStr.append("	AND SA3.SUB_ACC_CODE = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("Saklama_Alt_Hesap_No").toString());
				index++;
			}

			if (!inBag.get("Kiymet_Turu").toString().equals("")) {
				sqlStr.append("	AND ISNS.DET_CLASS_CODE = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("Kiymet_Turu").toString());
				index++;
			}

			if (!inBag.get("MIC").toString().equals("")) {
				sqlStr.append("	AND MCS.MIC = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("MIC").toString());
				index++;
			}

			if (!inBag.get("ISIN").toString().equals("")) {
				sqlStr.append("	AND ISNS.ISIN = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("ISIN").toString());
				index++;
			}

			if (!inBag.get("Ek_Tanim").toString().equals("")) {
				sqlStr.append("	AND SAD.ADD_DEF_CODE = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("Ek_Tanim").toString());
				index++;
			}

			if (!inBag.get("RT_Gon_Ytrmci_Hsp_No").toString().equals("")) {
				sqlStr.append("	AND AIM1.MBR_ACC_NO = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("RT_Gon_Ytrmci_Hsp_No").toString());
				index++;
			}
			if (!inBag.get("RT_Gon_Ytrmci_Alt_Hsp_No").toString().equals("")) {
				sqlStr.append("	AND SA1.SUB_ACC_CODE = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("RT_Gon_Ytrmci_Alt_Hsp_No").toString());
				index++;
			}

			if (!inBag.get("RT_Verme_Nedeni").toString().equals("")) {
				sqlStr.append("	AND PL.PL_REASON = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("RT_Verme_Nedeni").toString());
				index++;
			}

			sqlStr.append("	ORDER BY AIM1.MBR_ACC_NO, MBRS3.MBR_ID, AIM3.MBR_ACC_NO, ISNS.ISIN ");
		}
		else {
			sqlStr.append("	SELECT /*RP036 - Değer Raporu*/ ");
			sqlStr.append("	aim1.mbr_acc_no gonderen_hesap, mbrs1.mbr_id gonderen_uye, ");

			sqlStr.append(" (select LISTAGG( case when inv.first_name is not null and inv.last_name is not null then inv.first_name || ' ' ||inv.last_name else ");
			sqlStr.append("  nvl(nvl(inv.title, inv.mersis_title), ' ') end , ', ') WITHIN GROUP (ORDER BY inv.creation_date)  ");
			sqlStr.append(" from account_identities ai, investors inv where inv.OBJID = ai.REGISTRY_NO_OID and ai.record_status = 'A' and inv.record_status = 'A' ");
			sqlStr.append(" and ai.CSD_ACC_ID_OID =AIM1.CSD_ACC_ID_OID  group by ai.csd_acc_id_oid ) gonderen_ad_soyad_unvan, ");

			sqlStr.append(" mbrs3.mbr_id saklama_uye, ");
			sqlStr.append("	mcs.mic mic, isns.isin isin, ");
			sqlStr.append("	DECODE (pl.pl_reason, ");
			sqlStr.append("	        '0', 'KREDİLİ ALIM', ");
			sqlStr.append("	        '1', 'ÖZ KAYNAK', ");
			sqlStr.append("	        '2', 'GEDAV', ");
			sqlStr.append("	        '3', 'DİĞER', ");
			sqlStr.append("	        'M', 'MKK', ");
			sqlStr.append("	        'B', 'BPP', ");
			sqlStr.append("	        'O', 'OHSP', ");
			sqlStr.append("	        'V', 'VOB', ");
			sqlStr.append("	        'I', 'IVP', ");
			sqlStr.append("	        'P', 'IVPGF', ");
			sqlStr.append("	        'H','Pay Piyasası İşlemleri', 'F','Tefas','S','SWAP','G','SWAP GF','C','Çek','R','TRL','E','TGF', 'Z','OTC','D','BEP' ");
			sqlStr.append("	) rt_nedeni, ");
			sqlStr.append("	pl.pl_contractno rt_referansi, sad.add_def_code ek_tanim, ");
			sqlStr.append("	TO_CHAR (obd.balance) adet, ");
			sqlStr.append("	TO_CHAR ((obd.balance * NVL (sp.closing_price_s2, 0))) rt_degeri, ");
			sqlStr.append("	aim3.mbr_acc_no saklama_hesap, sa3.sub_acc_code saklama_alt_hesap, ");

			sqlStr.append(" (select LISTAGG( case when inv.first_name is not null and inv.last_name is not null then inv.first_name || ' ' ||inv.last_name else ");
			sqlStr.append("  nvl(nvl(inv.title, inv.mersis_title), ' ') end , ', ') WITHIN GROUP (ORDER BY inv.creation_date)  ");
			sqlStr.append(" from account_identities ai, investors inv where inv.OBJID = ai.REGISTRY_NO_OID and ai.record_status = 'A' and inv.record_status = 'A' ");
			sqlStr.append(" and ai.CSD_ACC_ID_OID =AIM3.CSD_ACC_ID_OID  group by ai.csd_acc_id_oid ) saklamaci_ad_soyad_unvan, ");

			sqlStr.append("	TO_CHAR (obd.bal_tarih, 'DD/MM/YYYY') bakiye_tarihi, ");
			sqlStr.append("	obd.ALT_ART_FLAG ALT_ART_REHIN_BILGISI ");
			sqlStr.append("	FROM pl_list pl, ");
			sqlStr.append("	old_balance_details obd, ");
			sqlStr.append("	members mbrs1, ");
			sqlStr.append("	member_classes mc1, ");
			sqlStr.append("	accs_in_mbrs aim1, ");
			sqlStr.append("	sub_accounts sa1, ");
			sqlStr.append("	members mbrs3, ");
			sqlStr.append("	accs_in_mbrs aim3, ");
			sqlStr.append("	sub_accounts sa3, ");
			sqlStr.append("	mics mcs, ");
			sqlStr.append("	isins isns, ");
			sqlStr.append("	sec_additional_defs sad, ");
			sqlStr.append("	isins_mics im, ");
			sqlStr.append("	security_prices sp ");
			sqlStr.append("	WHERE pl.record_status = 'A' ");
			sqlStr.append("	AND obd.record_status = 'A' ");
			sqlStr.append("	AND mbrs1.record_status = 'A' ");
			sqlStr.append("	AND mc1.record_status = 'A' ");
			sqlStr.append("	AND aim1.record_status = 'A' ");
			sqlStr.append("	AND sa1.record_status = 'A' ");
			sqlStr.append("	AND mbrs3.record_status = 'A' ");
			sqlStr.append("	AND aim3.record_status = 'A' ");
			sqlStr.append("	AND sa3.record_status = 'A' ");
			sqlStr.append("	AND mcs.record_status = 'A' ");
			sqlStr.append("	AND isns.record_status = 'A' ");
			sqlStr.append("	AND sad.record_status = 'A' ");
			sqlStr.append("	AND im.record_status = 'A' ");
			sqlStr.append("	AND sp.record_status(+) = 'A' ");
			sqlStr.append("	AND pl.objid = obd.pl_list_oid ");
			sqlStr.append("	AND obd.isin_mic_oid = sp.isin_mic_oid(+) ");
			sqlStr.append("	AND pl.sdr_mbr_id_oid = mbrs1.objid ");
			sqlStr.append("	AND mbrs1.mbr_class_code_oid = mc1.objid ");
			sqlStr.append("	AND pl.rcv_mbr_id_oid = mbrs3.objid ");
			sqlStr.append("	AND pl.pl_rcv_acc_id_oid = aim3.csd_acc_id_oid ");
			sqlStr.append("	AND pl.rcv_subacc_no_oid = sa3.objid ");
			sqlStr.append("	AND obd.isin_mic_oid = im.objid ");
			sqlStr.append("	AND im.mic_oid = mcs.objid ");
			sqlStr.append("	AND im.isin_oid = isns.objid ");
			sqlStr.append("	AND obd.add_def_code_oid = sad.objid ");
			sqlStr.append("	AND pl.sdr_acc_id_oid = aim1.csd_acc_id_oid ");
			sqlStr.append("	AND pl.sdr_subacc_no_oid = sa1.objid ");
			sqlStr.append("	AND obd.balance > 0 ");

			if (!inBag.get("Uye_Turu").toString().equals("")) {
				sqlStr.append("	 AND MC1.MBR_CLASS_CODE = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("Uye_Turu").toString());
				index++;
			}

			if (!inBag.get("RT_Gonderen_Uye").toString().equals("")) {
				sqlStr.append("	 AND MBRS1.MBR_ID = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("RT_Gonderen_Uye").toString());
				index++;
			}

			if (!inBag.get("RT_Saklayan_Uye").toString().equals("")) {
				sqlStr.append("	 AND MBRS3.MBR_ID = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("RT_Saklayan_Uye").toString());
				index++;
			}

			if (!inBag.get("RT_Referansi").toString().equals("")) {
				sqlStr.append("	 AND PL.PL_CONTRACTNO = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("RT_Referansi").toString());
				index++;
			}

			if (!inBag.get("Saklama_Hesap_No").toString().equals("")) {
				sqlStr.append(" AND AIM3.MBR_ACC_NO = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("Saklama_Hesap_No").toString());
				index++;
			}

			if (!inBag.get("Saklama_Alt_Hesap_No").toString().equals("")) {
				sqlStr.append("	AND SA3.SUB_ACC_CODE = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("Saklama_Alt_Hesap_No").toString());
				index++;
			}

			if (!inBag.get("Kiymet_Turu").toString().equals("")) {
				sqlStr.append("	AND ISNS.DET_CLASS_CODE = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("Kiymet_Turu").toString());
				index++;
			}

			if (!inBag.get("MIC").toString().equals("")) {
				sqlStr.append("	AND MCS.MIC = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("MIC").toString());
				index++;
			}

			if (!inBag.get("ISIN").toString().equals("")) {
				sqlStr.append("	AND ISNS.ISIN = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("ISIN").toString());
				index++;
			}

			if (!inBag.get("Ek_Tanim").toString().equals("")) {
				sqlStr.append("	AND SAD.ADD_DEF_CODE = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("Ek_Tanim").toString());
				index++;
			}

			if (!inBag.get("RT_Gon_Ytrmci_Hsp_No").toString().equals("")) {
				sqlStr.append("	AND AIM1.MBR_ACC_NO = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("RT_Gon_Ytrmci_Hsp_No").toString());
				index++;
			}
			if (!inBag.get("RT_Gon_Ytrmci_Alt_Hsp_No").toString().equals("")) {
				sqlStr.append("	AND SA1.SUB_ACC_CODE = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("RT_Gon_Ytrmci_Alt_Hsp_No").toString());
				index++;
			}

			if (!inBag.get("RT_Verme_Nedeni").toString().equals("")) {
				sqlStr.append("	AND PL.PL_REASON = ? ");
				spOut.put("PARAMS", index, "-1", inBag.get("RT_Verme_Nedeni").toString());
				index++;
			}
			if (inBag.existsBagKey("Islem_Tarihi") && !inBag.get("Islem_Tarihi").toString().equals("")) {
				sqlStr.append("AND obd.bal_tarih = TO_DATE (?, 'YYYYMMDD')	AND sp.exch_price_date(+) = TO_DATE (?, 'YYYYMMDD')");
				spOut.put("PARAMS", index, "-1", inBag.get("Islem_Tarihi").toString());
				index++;
				spOut.put("PARAMS", index, "-1", inBag.get("Islem_Tarihi").toString());
				index++;
			}

			sqlStr.append("	ORDER BY AIM1.MBR_ACC_NO, MBRS3.MBR_ID, AIM3.MBR_ACC_NO, ISNS.ISIN ");
		}
		spOut.put("SQL_STR", sqlStr.toString());

		return spOut;

	}

}