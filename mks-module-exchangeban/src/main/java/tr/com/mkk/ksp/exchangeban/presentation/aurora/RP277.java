package tr.com.mkk.ksp.exchangeban.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.report.AbstractReport;

/**
 * @author otortop
 */
public class RP277 extends AbstractReport {

	/**
	 * 
	 */

	public SP generateSQLString(CSBag bagIn) throws CSException {

		SP spOut = new SP();
		int index = 0;

		StringBuilder sqlStrBuffer = new StringBuilder("");

		sqlStrBuffer.append(" SELECT /*adct.objid,*/ TO_CHAR (adct.creation_date,'DD/MM/YYYY') ISLEM_TARIHI, ");
		sqlStrBuffer.append("           TO_CHAR (adct.ak_transf_app_date, 'DD/MM/YYYY') AK_ONAY_TARIHI, ");
		sqlStrBuffer.append("           TO_CHAR (adct.transform_date, 'DD/MM/YYYY') DONUSUM_TARIHI, ");
		sqlStrBuffer.append("           m.mbr_id KURUM, isn_old.isin ESKI_ISIN, isn_new.isin YENI_ISIN, ");
		sqlStrBuffer.append("           isn_mic_new.exch_code YENI_ISIN_IMKB_KODU, ");
		sqlStrBuffer.append("           isn_new.isin_desc YENI_ISIN_ACIKLAMA, ");
		sqlStrBuffer.append("           isn_mic_new.group_code IMKB_GRUBU, adct.op_stat ISLEM_DURUMU, ");
		sqlStrBuffer.append("           add_def_old.add_def_code ESKI_EK_TANIM, ");
		sqlStrBuffer.append("           add_def_new.add_def_code YENI_EK_TANIM, aim.mbr_acc_no HESAP_NO, ");
		sqlStrBuffer.append("           sa.sub_acc_code ALT_HESAP, ");
		sqlStrBuffer.append(" 		  NVL2 (adct.registry_no_oid, ");
		sqlStrBuffer.append("                 (SELECT registry_no ");
		sqlStrBuffer.append("                 FROM investors ");
		sqlStrBuffer.append("                  WHERE objid = adct.registry_no_oid), ");
		sqlStrBuffer.append("                  NULL ");
		sqlStrBuffer.append("           ) MKK_SICIL_NO, ");
		sqlStrBuffer.append(" 		  NVL2 (adct.registry_no_oid, ");
		sqlStrBuffer.append("                 (SELECT TRIM (first_name || ' ' || last_name || title) ");
		sqlStrBuffer.append("                    FROM investors ");
		sqlStrBuffer.append("                  WHERE objid = adct.registry_no_oid), ");
		sqlStrBuffer.append("                   NULL ");
		sqlStrBuffer.append("           ) AD_SOYAD_UNVAN, ");
		sqlStrBuffer.append(" 		  DECODE (a.joint_acc, 'I', 'Tekil', 'J', 'Müşterek') HESAP_TIPI, ");
		sqlStrBuffer.append(" 		  NVL (adct.amount, 0) ADET, ");
		sqlStrBuffer.append("           NVL (adct.reg_price, 0) KAYIT_UCRETI, ");
		sqlStrBuffer.append(" 		  (SELECT mbr_id ");
		sqlStrBuffer.append("              FROM members m2 ");
		sqlStrBuffer.append("             WHERE m2.objid = pl.sdr_mbr_id_oid ");
		sqlStrBuffer.append("               AND m2.record_status = 'A') RT_GONDEREN_UYE, ");
		sqlStrBuffer.append("           (SELECT aim2.mbr_acc_no ");
		sqlStrBuffer.append("              FROM accs_in_mbrs aim2 ");
		sqlStrBuffer.append("             WHERE aim2.csd_acc_id_oid = pl.sdr_acc_id_oid ");
		sqlStrBuffer.append("               AND aim2.record_status = 'A') RT_GONDEREN_HESAP, ");
		sqlStrBuffer.append("           NVL ((   SUBSTR (adct.selling_period, ");
		sqlStrBuffer.append("                            0, ");
		sqlStrBuffer.append("                            LENGTH (adct.selling_period) - 1 ");
		sqlStrBuffer.append("                           ) ");
		sqlStrBuffer.append("                 || ' ' ");
		sqlStrBuffer.append("                 || DECODE (SUBSTR (adct.selling_period, ");
		sqlStrBuffer.append("                                    LENGTH (adct.selling_period) ");
		sqlStrBuffer.append("                                   ), ");
		sqlStrBuffer.append("                            'A', 'AY', ");
		sqlStrBuffer.append("                            'Y', 'YIL', ");
		sqlStrBuffer.append("                            'H', 'HAFTA' ");
		sqlStrBuffer.append("                           ) ");
		sqlStrBuffer.append("                ), ");
		sqlStrBuffer.append("                0 ");
		sqlStrBuffer.append("               ) SATIS_SURESI, ");
		sqlStrBuffer.append("           inv.inv_stat,  ");
		sqlStrBuffer.append("           adct.registry_no_oid ");
		sqlStrBuffer.append("     FROM add_def_code_trans adct, ");
		sqlStrBuffer.append("          members m, ");
		sqlStrBuffer.append("          isins_mics isn_mic_old, ");
		sqlStrBuffer.append("          isins_mics isn_mic_new, ");
		sqlStrBuffer.append("          isins isn_old, ");
		sqlStrBuffer.append("          isins isn_new, ");
		sqlStrBuffer.append("          sec_additional_defs add_def_old, ");
		sqlStrBuffer.append("          sec_additional_defs add_def_new, ");
		sqlStrBuffer.append("          accs_in_mbrs aim, ");
		sqlStrBuffer.append("          sub_accounts sa, ");
		sqlStrBuffer.append("          investors inv, ");
		sqlStrBuffer.append("          account_identities ai, ");
		sqlStrBuffer.append("          accounts a, ");
		sqlStrBuffer.append("          pl_list pl ");
		sqlStrBuffer.append("    WHERE adct.record_status = 'A' ");
		sqlStrBuffer.append("      AND m.record_status(+) = 'A' ");
		sqlStrBuffer.append("      AND isn_mic_old.record_status(+) = 'A' ");
		sqlStrBuffer.append("      AND isn_mic_new.record_status(+) = 'A' ");
		sqlStrBuffer.append("      AND isn_old.record_status(+) = 'A' ");
		sqlStrBuffer.append("      AND isn_new.record_status(+) = 'A' ");
		sqlStrBuffer.append("      AND add_def_old.record_status(+) = 'A' ");
		sqlStrBuffer.append("      AND add_def_new.record_status(+) = 'A' ");
		sqlStrBuffer.append("      AND aim.record_status = 'A' ");
		sqlStrBuffer.append("      AND sa.record_status(+) = 'A' ");
		sqlStrBuffer.append("      AND inv.record_status = 'A' ");
		sqlStrBuffer.append("      AND ai.record_status = 'A' ");
		sqlStrBuffer.append("      AND a.record_status = 'A' ");
		sqlStrBuffer.append("      AND pl.record_status(+) = 'A' ");
		sqlStrBuffer.append("      AND adct.inv_acc_id_oid = aim.csd_acc_id_oid ");
		sqlStrBuffer.append("      AND a.objid = aim.csd_acc_id_oid ");
		sqlStrBuffer.append("      AND aim.csd_acc_id_oid = ai.csd_acc_id_oid ");
		sqlStrBuffer.append("      AND ai.registry_no_oid = inv.objid ");
		sqlStrBuffer.append("      AND isn_mic_old.isin_oid = isn_old.objid(+) ");
		sqlStrBuffer.append("      AND isn_mic_new.isin_oid = isn_new.objid(+) ");
		sqlStrBuffer.append("      AND adct.mbr_id_oid = m.objid(+) ");
		sqlStrBuffer.append("      AND EXISTS ( ");
		sqlStrBuffer.append("             SELECT 'X' ");
		sqlStrBuffer.append("               FROM exchange_bans ");
		sqlStrBuffer.append("              WHERE registry_no_oid = inv.objid ");
		sqlStrBuffer.append(" 				 AND ban_type_oid in ('1','2','3','8')");
		sqlStrBuffer.append("                AND record_status = 'A' ");
		sqlStrBuffer.append("                AND op_stat = 'ON') ");
		sqlStrBuffer.append("      AND adct.old_isin_mic_oid = isn_mic_old.objid(+) ");
		sqlStrBuffer.append("      AND adct.isin_mic_oid = isn_mic_new.objid(+) ");
		sqlStrBuffer.append("      AND adct.old_add_def_code_oid = add_def_old.objid(+) ");
		sqlStrBuffer.append("      AND adct.add_def_code_oid = add_def_new.objid(+) ");
		sqlStrBuffer.append("      AND adct.inv_sub_acc_id_oid = sa.objid(+) ");
		sqlStrBuffer.append("      AND adct.pl_list_oid = pl.objid(+) ");

		if (!bagIn.get("KURUM").toString().equals("")) {
			sqlStrBuffer.append("AND m.MBR_ID=? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("KURUM").toString());
		}

		if (!bagIn.get("ISLEM_TARIHI_1").toString().equals("")) {
			sqlStrBuffer.append("AND TRUNC(adct.CREATION_DATE) >= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ISLEM_TARIHI_1").toString());
		}

		if (!bagIn.get("ISLEM_TARIHI_2").toString().equals("")) {
			sqlStrBuffer.append("AND TRUNC(adct.CREATION_DATE) <= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ISLEM_TARIHI_2").toString());
		}

		if (!bagIn.get("AK_ONAY_TARIHI_1").toString().equals("")) {
			sqlStrBuffer.append("AND TRUNC(adct.AK_TRANSF_APP_DATE) >= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("AK_ONAY_TARIHI_1").toString());
		}

		if (!bagIn.get("AK_ONAY_TARIHI_2").toString().equals("")) {
			sqlStrBuffer.append("AND TRUNC(adct.AK_TRANSF_APP_DATE) <= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("AK_ONAY_TARIHI_2").toString());
		}

		if (!bagIn.get("DONUSUM_TARIHI_1").toString().equals("")) {
			sqlStrBuffer.append("AND TRUNC(adct.TRANSFORM_DATE) >= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("DONUSUM_TARIHI_1").toString());
		}

		if (!bagIn.get("DONUSUM_TARIHI_2").toString().equals("")) {
			sqlStrBuffer.append("AND TRUNC(adct.TRANSFORM_DATE) <= TO_DATE(?,'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("DONUSUM_TARIHI_2").toString());
		}

		if (!bagIn.get("OP_STAT").toString().equals("")) {
			sqlStrBuffer.append("AND adct.OP_STAT=? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("OP_STAT").toString());
		}

		if (!bagIn.get("ESKI_ISIN").toString().equals("")) {
			sqlStrBuffer.append("AND isn_old.ISIN=? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ESKI_ISIN").toString());
		}

		if (!bagIn.get("YENI_ISIN").toString().equals("")) {
			sqlStrBuffer.append("AND isn_new.ISIN =? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("YENI_ISIN").toString());
		}

		if (!bagIn.get("ESKI_EK_TANIM").toString().equals("")) {
			sqlStrBuffer.append("AND add_def_old.ADD_DEF_CODE=? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ESKI_EK_TANIM").toString());
		}

		if (!bagIn.get("YENI_EK_TANIM").toString().equals("")) {
			sqlStrBuffer.append("AND add_def_new.ADD_DEF_CODE=? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("YENI_EK_TANIM").toString());
		}

		if (!bagIn.get("HESAP_NO").toString().equals("")) {
			sqlStrBuffer.append("AND aim.MBR_ACC_NO=? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("HESAP_NO").toString());
		}

		sqlStrBuffer.append(" ORDER BY m.mbr_id, aim.mbr_acc_no ");

		spOut.put("SQL_STR", sqlStrBuffer.toString());

		return spOut;

	}

}
