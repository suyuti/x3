package tr.com.mkk.ksp.exchangeban.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;

public class RP265 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {
		SP spOut = new SP();
		StringBuilder strSql = new StringBuilder();

		String regNo = bagIn.get("REGISTRY_NO").toString();
		String instDateStart = bagIn.get("INSTR_DATE_START").toString();
		String instDateEnd = bagIn.get("INSTR_DATE_END").toString();
		String mbrId = bagIn.get("MBR_NO").toString();
		String accountNo = bagIn.get("ACC_NO").toString();
		String isin = bagIn.get("ISIN").toString();

		String whereTest = "";
		if ("1".equals(bagIn.get("IS_TEST_USER").toString())) {
			whereTest += " and m.mbr_id = '" + bagIn.get("MEMBER_TEST").toString() + "'";
		}

		int index = 0;

		strSql.append("SELECT /* RP265 Yasaklı Yatırımcı Alım-Satım/Temerrüt Raporu */ ");
		strSql.append("TO_CHAR (TALIMAT_TARIHI, 'DD/MM/YYYY') TALIMAT_TARIHI, ");
		strSql.append("TO_CHAR (TEMERRUT_TARIHI, 'DD/MM/YYYY') TEMERRUT_TARIHI, ");
		strSql.append("TAKAS_TIPI, ");
		strSql.append("UYE_KODU, ");
		strSql.append("HESAP_NO, ");
		strSql.append("ISIN, ");
		strSql.append("EK_TANIM, ");
		strSql.append("SUM (GUNBASI) GUNBASI, ");
		strSql.append("SUM (KALAN) KALAN, ");
		strSql.append("BORC_ALACAK, ");
		strSql.append("TALIMAT_TIPI, ");
		strSql.append("SICIL_NO, ");
		strSql.append("AD_SOYAD_UNVAN ");
		strSql.append("FROM ( ");
		strSql.append("/*alım-satımı hesaplayan sql */ ");
		strSql.append("SELECT isd.SETTLEMENT_DATE TALIMAT_TARIHI, ");
		strSql.append("NULL TEMERRUT_TARIHI, ");
		strSql.append("isd.settlement_type TAKAS_TIPI, ");
		strSql.append("m.MBR_ID UYE_KODU, ");
		strSql.append("isd.II_MBR_ACC_NO HESAP_NO, ");
		strSql.append("i.ISIN ISIN, ");
		strSql.append("sad.ADD_DEF_CODE EK_TANIM, ");
		strSql.append("SUM (isd.AMOUNT) GUNBASI, ");
		strSql.append("SUM (isd.AMOUNT) KALAN, ");
		strSql.append("DECODE (DC_FLAG, 'C', 'A', 'B') BORC_ALACAK, ");
		strSql.append("DECODE (DC_FLAG, 'C', 'ALIM', 'SATIM') TALIMAT_TIPI, ");
		strSql.append("inv.REGISTRY_NO SICIL_NO, ");
		strSql.append("TRIM((inv.FIRST_NAME||' '||inv.LAST_NAME||' '||inv.TITLE)) AD_SOYAD_UNVAN ");
		strSql.append("FROM INV_SETTLEMENT_DC isd, ");
		strSql.append("MEMBERS m, ");
		strSql.append("ISINS_MICS im, ");
		strSql.append("ISINS i, ");
		strSql.append("SEC_ADDITIONAL_DEFS sad, ");
		strSql.append("ACCS_IN_MBRS aim, ");
		strSql.append("ACCOUNT_IDENTITIES act, ");
		strSql.append("INVESTORS inv ");
		strSql.append("WHERE isd.ISIN_MIC_OID = im.OBJID ");
		strSql.append("AND im.ISIN_OID = i.OBJID ");
		strSql.append("AND isd.ADD_DEF_CODE_OID = sad.OBJID ");
		strSql.append("AND isd.CI_MBR_ID_OID = m.OBJID ");
		strSql.append("AND isd.ERROR_CODE_OID = '" + ErrorConstants._0000_errorCode + "' ");
		strSql.append("AND isd.II_MBR_ACC_NO = aim.MBR_ACC_NO ");
		strSql.append("AND aim.MBR_ID_OID = isd.CI_MBR_ID_OID ");
		strSql.append("AND act.CSD_ACC_ID_OID = aim.CSD_ACC_ID_OID ");
		strSql.append("AND inv.OBJID = act.REGISTRY_NO_OID ");
		strSql.append("AND inv.inv_stat = '" + KSPConstants.INVESTOR_BANNED + "' ");
		strSql.append("AND isd.OP_STAT = '" + KSPConstants.ACTIVE + "' ");
		strSql.append("AND isd.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append("AND m.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append("AND im.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append("AND i.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append("AND sad.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append("AND aim.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append("AND act.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append("AND inv.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append(whereTest);

		if (!"".equals(instDateStart) && !"".equals(instDateEnd)) {
			strSql.append("AND isd.SETTLEMENT_DATE BETWEEN TO_DATE (? , 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", instDateStart);
			spOut.put("PARAMS", index++, "-1", instDateEnd);
		}
		if (!"".equals(regNo)) {
			strSql.append("AND inv.REGISTRY_NO = ? ");
			spOut.put("PARAMS", index++, "-1", regNo);
		}
		if (!"".equals(mbrId)) {
			strSql.append("AND m.MBR_ID = ? ");
			spOut.put("PARAMS", index++, "-1", mbrId);
		}
		if (!"".equals(accountNo)) {
			strSql.append("AND isd.II_MBR_ACC_NO = ? ");
			spOut.put("PARAMS", index++, "-1", accountNo);
		}
		if (!"".equals(isin)) {
			strSql.append("AND i.ISIN = ? ");
			spOut.put("PARAMS", index++, "-1", isin);
		}

		strSql.append("GROUP BY m.MBR_ID, ");
		strSql.append("i.ISIN, ");
		strSql.append("sad.ADD_DEF_CODE, ");
		strSql.append("isd.SETTLEMENT_DATE, ");
		strSql.append("isd.ERROR_CODE_OID, ");
		strSql.append("isd.DC_FLAG, ");
		strSql.append("isd.II_MBR_ACC_NO, ");
		strSql.append("inv.REGISTRY_NO, ");
		strSql.append("inv.FIRST_NAME, ");
		strSql.append("inv.LAST_NAME, ");
		strSql.append("inv.TITLE, ");
		strSql.append("isd.settlement_type ");
		strSql.append("HAVING SUM (isd.AMOUNT) > 0 ");

		strSql.append("UNION ALL ");

		strSql.append("SELECT tr.TRANSACTION_DATE TALIMAT_TARIHI, ");
		strSql.append("NULL TEMERRUT_TARIHI, ");
		strSql.append("DECODE(ic.INST_CODE,'" + KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','N'" +
				",'" + KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "','B' ) TAKAS_TIPI, ");
		strSql.append("m.MBR_ID UYE_KODU, ");
		strSql.append("aim.MBR_ACC_NO HESAP_NO, ");
		strSql.append("i.ISIN ISIN, ");
		strSql.append("sad.ADD_DEF_CODE EK_TANIM, ");
		strSql.append("0 GUNBASI, ");
		strSql.append("-SUM (AMOUNT) KALAN, ");
		strSql.append("'B' BORC_ALACAK, ");
		strSql.append("'SATIM' TALIMAT_TIPI, ");
		strSql.append("inv.REGISTRY_NO SICIL_NO, ");
		strSql.append("TRIM((inv.FIRST_NAME||' '||inv.LAST_NAME||' '||inv.TITLE)) AD_SOYAD_UNVAN ");
		strSql.append("FROM TRANSACTIONS tr, ");
		strSql.append("INST_CODES ic, ");
		strSql.append("MEMBERS m, ");
		strSql.append("ISINS_MICS im, ");
		strSql.append("ISINS i, ");
		strSql.append("SEC_ADDITIONAL_DEFS sad, ");
		strSql.append("ACCS_IN_MBRS aim, ");
		strSql.append("ACCOUNT_IDENTITIES act, ");
		strSql.append("INVESTORS inv ");
		strSql.append("WHERE tr.INST_CODE_OID = ic.OBJID ");
		strSql.append("AND tr.ISIN_MIC_OID = im.OBJID ");
		strSql.append("AND im.ISIN_OID = i.OBJID ");
		strSql.append("AND tr.ADD_DEF_CODE_OID = sad.OBJID ");
		strSql.append("AND tr.FROM_MBR_ID_OID = m.OBJID ");
		strSql.append("AND aim.MBR_ID_OID = m.OBJID ");
		strSql.append("AND ic.INST_CODE in ('" + KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "'" +
				", '" + KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI + "') ");
		strSql.append("AND aim.CSD_ACC_ID_OID = tr.FROM_CSD_ACC_ID_OID ");
		strSql.append("AND aim.mbr_acc_no <> 'AKHATAP' ");
		strSql.append("AND act.CSD_ACC_ID_OID = aim.CSD_ACC_ID_OID ");
		strSql.append("AND inv.OBJID = act.REGISTRY_NO_OID ");
		strSql.append("AND inv.inv_stat = '" + KSPConstants.INVESTOR_BANNED + "' ");
		strSql.append("AND tr.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append("AND ic.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append("AND m.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append("AND im.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append("AND i.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append("AND sad.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append("AND aim.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append("AND act.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append("AND inv.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append(whereTest);

		if (!"".equals(instDateStart) && !"".equals(instDateEnd)) {
			strSql.append("AND tr.TRANSACTION_DATE BETWEEN TO_DATE (? , 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", instDateStart);
			spOut.put("PARAMS", index++, "-1", instDateEnd);
		}
		if (!"".equals(regNo)) {
			strSql.append("AND inv.REGISTRY_NO = ? ");
			spOut.put("PARAMS", index++, "-1", regNo);
		}
		if (!"".equals(mbrId)) {
			strSql.append("AND m.MBR_ID = ? ");
			spOut.put("PARAMS", index++, "-1", mbrId);
		}
		if (!"".equals(accountNo)) {
			strSql.append("AND aim.MBR_ACC_NO = ? ");
			spOut.put("PARAMS", index++, "-1", accountNo);
		}
		if (!"".equals(isin)) {
			strSql.append("AND i.ISIN = ? ");
			spOut.put("PARAMS", index++, "-1", isin);
		}

		strSql.append("GROUP BY m.MBR_ID, ");
		strSql.append("i.ISIN, ");
		strSql.append("sad.ADD_DEF_CODE, ");
		strSql.append("tr.TRANSACTION_DATE, ");
		strSql.append("ic.INST_CODE, ");
		strSql.append("aim.MBR_ACC_NO, ");
		strSql.append("inv.REGISTRY_NO, ");
		strSql.append("inv.FIRST_NAME, ");
		strSql.append("inv.LAST_NAME, ");
		strSql.append("inv.TITLE ");

		strSql.append("UNION ALL ");

		strSql.append("SELECT tr.TRANSACTION_DATE TALIMAT_TARIHI, ");
		strSql.append("NULL TEMERRUT_TARIHI, ");
		strSql.append("DECODE(ic.INST_CODE,'" + KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','N'" +
				",'" + KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "','B' ) TAKAS_TIPI, ");
		strSql.append("m.MBR_ID UYE_KODU, ");
		strSql.append("aim.MBR_ACC_NO HESAP_NO, ");
		strSql.append("i.ISIN ISIN, ");
		strSql.append("sad.ADD_DEF_CODE EK_TANIM, ");
		strSql.append("0 GUNBASI, ");
		strSql.append("-SUM (AMOUNT) KALAN, ");
		strSql.append("'A' BORC_ALACAK, ");
		strSql.append("'ALIM' TALIMAT_TIPI, ");
		strSql.append("inv.REGISTRY_NO SICIL_NO, ");
		strSql.append("TRIM((inv.FIRST_NAME||' '||inv.LAST_NAME||' '||inv.TITLE)) AD_SOYAD_UNVAN ");
		strSql.append("FROM TRANSACTIONS tr, ");
		strSql.append("INST_CODES ic, ");
		strSql.append("MEMBERS m, ");
		strSql.append("ISINS_MICS im, ");
		strSql.append("ISINS i, ");
		strSql.append("SEC_ADDITIONAL_DEFS sad, ");
		strSql.append("ACCS_IN_MBRS aim, ");
		strSql.append("ACCOUNT_IDENTITIES act, ");
		strSql.append("INVESTORS inv ");
		strSql.append("WHERE tr.INST_CODE_OID = ic.OBJID ");
		strSql.append("AND tr.ISIN_MIC_OID = im.OBJID ");
		strSql.append("AND im.ISIN_OID = i.OBJID ");
		strSql.append("AND tr.ADD_DEF_CODE_OID = sad.OBJID ");
		strSql.append("AND tr.FROM_MBR_ID_OID = m.OBJID ");
		strSql.append("AND aim.MBR_ID_OID = m.OBJID ");
		strSql.append("AND ic.INST_CODE in ('" + KSPConstants.YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "'" +
				",'" + KSPConstants.BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI + "') ");
		strSql.append("AND aim.CSD_ACC_ID_OID = tr.TO_CSD_ACC_ID_OID ");
		strSql.append("AND aim.mbr_acc_no <> 'AKHATAP' ");
		strSql.append("AND act.CSD_ACC_ID_OID = aim.CSD_ACC_ID_OID ");
		strSql.append("AND inv.OBJID = act.REGISTRY_NO_OID ");
		strSql.append("AND inv.inv_stat = '" + KSPConstants.INVESTOR_BANNED + "' ");
		strSql.append("AND tr.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append("AND ic.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append("AND m.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append("AND im.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append("AND i.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append("AND sad.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append("AND aim.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append("AND act.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append("AND inv.RECORD_STATUS = '" + KSPConstants.STATUS_ACTIVE + "' ");
		strSql.append(whereTest);

		if (!"".equals(instDateStart) && !"".equals(instDateEnd)) {
			strSql.append("AND tr.TRANSACTION_DATE BETWEEN TO_DATE (? , 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", instDateStart);
			spOut.put("PARAMS", index++, "-1", instDateEnd);
		}
		if (!"".equals(regNo)) {
			strSql.append("AND inv.REGISTRY_NO = ? ");
			spOut.put("PARAMS", index++, "-1", regNo);
		}
		if (!"".equals(mbrId)) {
			strSql.append("AND m.MBR_ID = ? ");
			spOut.put("PARAMS", index++, "-1", mbrId);
		}
		if (!"".equals(accountNo)) {
			strSql.append("AND aim.MBR_ACC_NO = ? ");
			spOut.put("PARAMS", index++, "-1", accountNo);
		}
		if (!"".equals(isin)) {
			strSql.append("AND i.ISIN = ? ");
			spOut.put("PARAMS", index++, "-1", isin);
		}

		strSql.append("GROUP BY m.MBR_ID, ");
		strSql.append("i.ISIN, ");
		strSql.append("sad.ADD_DEF_CODE, ");
		strSql.append("tr.TRANSACTION_DATE, ");
		strSql.append("ic.INST_CODE, ");
		strSql.append("aim.MBR_ACC_NO, ");
		strSql.append("inv.REGISTRY_NO, ");
		strSql.append("inv.FIRST_NAME, ");
		strSql.append("inv.LAST_NAME, ");
		strSql.append("inv.TITLE) ");
		strSql.append("GROUP BY TALIMAT_TARIHI, ");
		strSql.append("TEMERRUT_TARIHI, ");
		strSql.append("UYE_KODU, ");
		strSql.append("ISIN, ");
		strSql.append("EK_TANIM, ");
		strSql.append("BORC_ALACAK, ");
		strSql.append("HESAP_NO, ");
		strSql.append("TALIMAT_TIPI, ");
		strSql.append("SICIL_NO, ");
		strSql.append("AD_SOYAD_UNVAN, ");
		strSql.append("TAKAS_TIPI ");

		strSql.append("UNION ALL ");

		strSql.append("SELECT TO_CHAR (dc.valor_date, 'DD/MM/YYYY') talimat_tarihi,");
		strSql.append(" '' temerrut_tarihi,m.mbr_id uye_kodu, aim.mbr_acc_no, isn.isin isin,");
		strSql.append(" '' TAKAS_TIPI, ");
		strSql.append(
				" sad.add_def_code ek_tanim, SUM (dc.dvp_amount) gunbasi,SUM (dc.dvp_amount - dc.trans_amount) kalan, 'A' borc_alacak, 'TTŞV' talimat_tipi,");
		strSql.append(" i.registry_no sicil_no,TRIM ((i.first_name || ' ' || i.last_name || ' ' || i.title)) ad_soyad_unvan");
		strSql.append(" FROM dvp_clrd_contracts dcc,dvp_contracts dc,isins_mics im,isins isn,");
		strSql.append(" account_identities ai,sec_additional_defs sad,accs_in_mbrs aim,members m,");
		strSql.append(" investors i,exchange_bans eb");
		strSql.append(" WHERE dc.objid = dcc.dvp_contractno_oid AND dc.record_status = 'A'");
		strSql.append(" AND EB.BAN_TYPE_OID IN('1','2','3','8')");
		strSql.append(" AND dcc.record_status = 'A' AND i.record_status = 'A' AND ai.record_status = 'A' AND eb.record_status = 'A'");
		strSql.append(" AND m.record_status = 'A' AND aim.record_status = 'A' AND im.record_status = 'A' AND isn.record_status = 'A'");
		strSql.append(" AND sad.record_status = 'A' AND sad.objid = dc.add_def_code_oid AND isn.objid = im.isin_oid AND im.objid = dc.isin_mic_oid");
		strSql.append(" AND aim.csd_acc_id_oid = ai.csd_acc_id_oid AND m.objid = ai.mbr_id_oid AND dc.sdr_acc_id_oid = ai.csd_acc_id_oid");
		strSql.append(
				" AND i.objid = ai.registry_no_oid AND eb.registry_no_oid = ai.registry_no_oid AND eb.op_stat = 'ON' AND dc.dvp_op_stat in ('KO','OK') ");
		strSql.append(whereTest);

		if (!"".equals(instDateStart) && !"".equals(instDateEnd)) {
			strSql.append(" AND dc.valor_date BETWEEN TO_DATE (? , 'YYYYMMDD') AND TO_DATE (?, 'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", instDateStart);
			spOut.put("PARAMS", index++, "-1", instDateEnd);
		}
		if (!"".equals(regNo)) {
			strSql.append(" AND i.REGISTRY_NO = ? ");
			spOut.put("PARAMS", index++, "-1", regNo);
		}
		if (!"".equals(mbrId)) {
			strSql.append("AND m.MBR_ID = ? ");
			spOut.put("PARAMS", index++, "-1", mbrId);
		}
		if (!"".equals(accountNo)) {
			strSql.append("AND aim.MBR_ACC_NO = ? ");
			spOut.put("PARAMS", index++, "-1", accountNo);
		}
		if (!"".equals(isin)) {
			strSql.append("AND isn.ISIN = ? ");
			spOut.put("PARAMS", index++, "-1", isin);
		}

		strSql.append(" GROUP BY    TO_CHAR (dc.valor_date, 'DD/MM/YYYY'),m.mbr_id, aim.mbr_acc_no, isn.isin,sad.add_def_code,i.registry_no,");
		strSql.append(" TRIM ((i.first_name || ' ' || i.last_name || ' ' || i.title))");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}

}
