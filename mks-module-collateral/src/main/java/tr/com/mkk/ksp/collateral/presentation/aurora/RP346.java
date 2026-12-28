package tr.com.mkk.ksp.collateral.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;

/**
 * @author merden
 */

public class RP346 extends AbstractReport {
	/**
	 * RP346 UG3
	 */
	public static final String RP346_MKK_OZEL_UYE = "RP346_MKK_OZEL_UYE";

	public SP generateSQLString(CSBag bagIn) throws Exception {
		SP spSql = new SP();
		StringBuilder sSql = new StringBuilder();
		String TYPE = bagIn.get("TYPE").toString();
		String ISLEM_TIPI = bagIn.get("ISLEM_TIPI").toString();
		String SORT_TYPE = bagIn.get("SORT_TYPE").toString();
		String GERCEKLESEN = "GR";
		String BEKLEYEN = "BK";
		int paramIndex = 0;
		String OZEL_UYE = CacheUtil.getGeneralParamByKeyCode(RP346_MKK_OZEL_UYE, "T001").getKeyValue();

		if (GERCEKLESEN.equals(TYPE)) {
			sSql.append("SELECT * FROM ( ");
			sSql.append("SELECT TO_CHAR (tarih, 'DD/MM/YYYY') tarih, ");
			sSql.append("msg.message_id mesaj_id, ");
			sSql.append("mesaj_seq_no, ");
			sSql.append("islem_tipi, ");
			sSql.append("gonderen_uye, ");
			sSql.append("gonderen_hesap_no, ");
			sSql.append("CASE ");
			sSql.append("WHEN     acc_class = '46' ");
			sSql.append("AND islem_tipi = 'KT' ");
			sSql.append("AND EXISTS ");
			sSql.append("(SELECT 1 ");
			sSql.append("FROM instructions i ");
			sSql.append("WHERE     i.record_status = 'A' ");
			sSql.append("AND i.objid = a2.inst_oid ");
			sSql.append("AND i.inst_code_oid IN ");
			sSql.append("( (SELECT objid ");
			sSql.append("FROM inst_codes ic ");
			sSql.append("WHERE     ic.inst_code IN ");
			sSql.append("('FOPTR') ");
			sSql.append("AND ic.record_status = ");
			sSql.append("'A'))) ");
			sSql.append("THEN ");
			sSql.append("(SELECT FO.GOND_AD_SOYAD_UNVAN ");
			sSql.append("FROM instructions i, ");
			sSql.append("fop_orders fo, ");
			sSql.append("fop_matched_orders fmo ");
			sSql.append("WHERE     i.record_status = 'A' ");
			sSql.append("AND fo.record_status = 'A' ");
			sSql.append("AND fmo.record_status = 'A' ");
			sSql.append("AND fmo.inst_oid = i.objid ");
			sSql.append("AND ( fmo.matched_fop_order_oid = fo.objid OR fmo.fop_order_oid = fo.objid ) ");
			sSql.append("AND i.objid = a2.inst_oid ");
			sSql.append("AND fo.GOND_AD_SOYAD_UNVAN IS NOT NULL ");
			sSql.append("AND i.inst_code_oid IN ");
			sSql.append("( (SELECT objid ");
			sSql.append("FROM inst_codes ic ");
			sSql.append("WHERE     ic.inst_code IN ('FOPTR') ");
			sSql.append("AND ic.record_status = 'A'))) ");
			sSql.append("ELSE ");
			sSql.append("DECODE ( ");
			sSql.append("ac.dormant_stat, ");
			sSql.append("'EH', acc_class || ' ' || UPPER (acc_class_desc), ");
			sSql.append(" SUBSTR ( ");
			sSql.append("TRIM ( ");
			sSql.append("inv.first_name ");
			sSql.append("|| ' ' ");
			sSql.append("|| inv.last_name ");
			sSql.append("|| inv.title), ");
			sSql.append("1, ");
			sSql.append("100)) ");
			sSql.append("END ");
			sSql.append("gonderen_adsoyad_unvan,	 ");
			sSql.append("UPPER(SUBSTR (CASE ");
			sSql.append("WHEN acc_class = '46' and islem_tipi = 'KT' ");
			sSql.append("AND exists (SELECT 1 FROM instructions i ");
			sSql.append("WHERE     i.record_status = 'A' ");
			sSql.append("AND i.objid = a2.inst_oid ");
			sSql.append("AND i.inst_code_oid IN ");
			sSql.append("( (SELECT objid ");
			sSql.append("FROM inst_codes ic ");
			sSql.append("WHERE     ic.inst_code IN ('FOPTR') ");
			sSql.append("AND ic.record_status ='A')) ");
			sSql.append(") ");
			sSql.append("THEN ");
			sSql.append("(SELECT fo.GOND_TCKN_VKN_ADRES ");
			sSql.append("FROM instructions i, ");
			sSql.append("fop_orders fo, ");
			sSql.append("fop_matched_orders fmo ");
			sSql.append("WHERE     i.record_status = 'A' ");
			sSql.append("AND fo.record_status = 'A' ");
			sSql.append("AND fmo.record_status = 'A' ");
			sSql.append("AND fmo.inst_oid = i.objid ");
			sSql.append("AND ( fmo.matched_fop_order_oid = fo.objid OR fmo.fop_order_oid = fo.objid ) ");
			sSql.append("AND i.objid = a2.inst_oid ");
			sSql.append("AND fo.GOND_TCKN_VKN_ADRES IS NOT NULL ");
			sSql.append("AND i.inst_code_oid IN ");
			sSql.append("( (SELECT objid ");
			sSql.append("FROM inst_codes ic ");
			sSql.append("WHERE     ic.inst_code IN ('FOPTR') ");
			sSql.append("AND ic.record_status = 'A'))) ");
			sSql.append("WHEN birth_date IS NOT NULL ");
			sSql.append("AND birth_place IS NOT NULL ");
			sSql.append("THEN ");
			sSql.append("TO_CHAR (birth_date, 'DD/MM/YYYY') || ' ' || birth_place ");
			sSql.append("ELSE ");
			sSql.append("DECODE (inv.mernis, ");
			sSql.append("NULL, ");
			sSql.append("DECODE (inv.tax_no, ");
			sSql.append("NULL, ");
			sSql.append("(TRIM(   address1 ");
			sSql.append("|| ' ' ");
			sSql.append("|| address2 ");
			sSql.append("|| ' ' ");
			sSql.append("|| address3) ");
			sSql.append("|| ' ' ");
			sSql.append("|| district ");
			sSql.append("|| ' ' ");
			sSql.append("|| ward ");
			sSql.append("|| county_desc ");
			sSql.append("|| ' ' ");
			sSql.append("|| postal_code ");
			sSql.append("|| ' ' ");
			sSql.append("|| city_desc ");
			sSql.append("|| ' ' ");
			sSql.append("|| city_name ");
			sSql.append("|| ' ' ");
			sSql.append("|| country_desc), ");
			sSql.append("inv.tax_no ");
			sSql.append("), ");
			sSql.append("(TRIM(   address1 ");
			sSql.append("|| ' ' ");
			sSql.append("|| address2 ");
			sSql.append("|| ' ' ");
			sSql.append("|| address3) ");
			sSql.append("|| ' ' ");
			sSql.append("|| district ");
			sSql.append("|| ' ' ");
			sSql.append("|| ward ");
			sSql.append("|| county_desc ");
			sSql.append("|| ' ' ");
			sSql.append("|| postal_code ");
			sSql.append("|| ' ' ");
			sSql.append("|| city_desc ");
			sSql.append("|| ' ' ");
			sSql.append("|| city_name ");
			sSql.append("|| ' ' ");
			sSql.append("|| country_desc) ");
			sSql.append(") ");
			sSql.append("END, ");
			sSql.append("1, ");
			sSql.append("200 ");
			sSql.append("))	");
			sSql.append("gonderen_tckimlikno_vkn_adres, ");
			sSql.append("alan_uye, ");
			sSql.append("alan_hesap_no, ");
			sSql.append("isin, ");
			sSql.append("ek_tanim, ");
			sSql.append("total_amount adet, ");
			sSql.append("'Gerçekleşen' rapor_tipi ");
			sSql.append("FROM (SELECT SUM (t.amount) total_amount, ");
			sSql.append("t.transaction_date tarih, ");
			sSql.append("t.msg_id_oid msg_id_oid, ");
			sSql.append("t.msg_seq_no mesaj_seq_no, ");
			sSql.append("m1.mbr_id gonderen_uye, ");
			sSql.append("aim1.mbr_acc_no gonderen_hesap_no, ");
			sSql.append("m2.mbr_id alan_uye, ");
			sSql.append("aim2.mbr_acc_no alan_hesap_no, ");
			sSql.append("isin.isin isin, ");
			sSql.append("sad.add_def_code ek_tanim, ");
			sSql.append("t.isin_mic_oid, ");
			sSql.append("DECODE (ic.inst_code, 'RTAKT', 'RT', 'SVTRN', 'SV', 'KTTRN', 'KT','FOPTR', 'KT', 'HAVGR','HA','HAVIP','HA' ");
			sSql.append(") ");
			sSql.append("islem_tipi, ");
			sSql.append("aim1.csd_acc_id_oid acc_oid, ");
			sSql.append("t.inst_oid inst_oid ");
			sSql.append("FROM transactions t, ");
			sSql.append("accs_in_mbrs aim1, ");
			sSql.append("accs_in_mbrs aim2, ");
			sSql.append("isins_mics im, ");
			sSql.append("sec_additional_defs sad, ");
			sSql.append("members m1, ");
			sSql.append("members m2, ");
			sSql.append("isins isin, ");
			sSql.append("inst_codes ic ");
			sSql.append("WHERE     t.record_status = 'A' ");
			sSql.append("AND aim1.record_status = 'A' ");
			sSql.append("AND aim2.record_status = 'A' ");
			sSql.append("AND m1.record_status = 'A' ");
			sSql.append("AND m2.record_status = 'A' ");
			sSql.append("AND isin.record_status = 'A' ");
			sSql.append("AND im.record_status = 'A' ");
			sSql.append("AND sad.record_status = 'A' ");
			sSql.append("AND ic.record_status = 'A' ");
			sSql.append("AND t.from_mbr_id_oid != t.to_mbr_id_oid ");
			sSql.append("AND t.from_csd_acc_id_oid = aim1.csd_acc_id_oid ");
			sSql.append("AND t.to_csd_acc_id_oid = aim2.csd_acc_id_oid ");
			sSql.append("AND t.from_mbr_id_oid = m1.objid ");
			sSql.append("AND t.to_mbr_id_oid = m2.objid ");
			sSql.append("AND t.isin_mic_oid = im.objid ");
			sSql.append("AND t.add_def_code_oid = sad.objid ");
			sSql.append("AND isin.objid = im.isin_oid ");
			sSql.append("AND t.inst_code_oid = ic.objid ");

			if (bagIn.existsBagKey("TARIH1") && !bagIn.get("TARIH1").toString().equals("")
					&& bagIn.existsBagKey("TARIH2") && !bagIn.get("TARIH2").toString().equals("")) {
				sSql.append("AND t.transaction_date BETWEEN TO_DATE(?,'YYYYMMDD') AND TO_DATE(?,'YYYYMMDD') ");

				spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH1").toString());
				spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH2").toString());
			}

			if (KSPConstants.REHIN_TEMINAT.equals(ISLEM_TIPI)) {
				sSql.append("AND ic.inst_code = 'RTAKT' ");
			}
			else if (KSPConstants.SARTLI_VIRMAN.equals(ISLEM_TIPI)) {
				sSql.append("AND ic.inst_code = 'SVTRN' ");
			}
			else if (KSPConstants.KIYMET_TRANSFER.equals(ISLEM_TIPI)) {
				sSql.append("AND ic.inst_code in( 'KTTRN','FOPTR') ");
			}

			else if (KSPConstants.ILK_HALKA_ARZ.equals(ISLEM_TIPI)) {
				sSql.append("AND ic.inst_code IN ('HAVGR', 'HAVIP') ");
			}
			else if ("".equals(ISLEM_TIPI)) {
				sSql.append("AND ic.inst_code IN ('RTAKT', 'SVTRN', 'KTTRN','FOPTR', 'HAVGR', 'HAVIP') ");
			}

			sSql.append("AND m1.mbr_id <> '" + OZEL_UYE + "' ");
			sSql.append("AND m2.mbr_id <> '" + OZEL_UYE + "' ");

			// screen parameters
			if (bagIn.existsBagKey("GONDEREN_UYE") && !bagIn.get("GONDEREN_UYE").toString().equals("")) {
				sSql.append("AND M1.MBR_ID = ? ");
				spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("GONDEREN_UYE").toString());
			}

			if (bagIn.existsBagKey("ALAN_UYE") && !bagIn.get("ALAN_UYE").toString().equals("")) {
				sSql.append("AND M2.MBR_ID = ? ");
				spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("ALAN_UYE").toString());
			}

			if (bagIn.existsBagKey("GONDEREN_HESAP_NO") && !bagIn.get("GONDEREN_HESAP_NO").toString().equals("")) {
				sSql.append("AND aim1.mbr_acc_no = ? ");
				spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("GONDEREN_HESAP_NO").toString());
			}

			if (bagIn.existsBagKey("ALAN_HESAP_NO") && !bagIn.get("ALAN_HESAP_NO").toString().equals("")) {
				sSql.append("AND aim2.mbr_acc_no = ? ");
				spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("ALAN_HESAP_NO").toString());
			}

			if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
				sSql.append("AND isin.isin = ? ");
				spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("ISIN").toString());
			}

			sSql.append("GROUP BY t.transaction_date, ");
			sSql.append("t.msg_id_oid, ");
			sSql.append("t.inst_oid, ");
			sSql.append("t.msg_seq_no, ");
			sSql.append("m1.mbr_id, ");
			sSql.append("aim1.mbr_acc_no, ");
			sSql.append("m2.mbr_id, ");
			sSql.append("aim2.mbr_acc_no, ");
			sSql.append("isin.isin, ");
			sSql.append("t.isin_mic_oid, ");
			sSql.append("sad.add_def_code, ");
			sSql.append("ic.inst_code, ");
			sSql.append("aim1.csd_acc_id_oid ");
			sSql.append("HAVING DECODE (ic.inst_code, ");
			sSql.append("'SVTRN', SUM (inst_amount), ");
			sSql.append("MAX (inst_amount)) ");
			sSql.append("* NVL ( ");
			sSql.append("(SELECT sp.rp_closing_price_s2 ");
			sSql.append("FROM vr_security_prices sp ");
			sSql.append("WHERE sp.isin_mic_oid = t.isin_mic_oid ");
			sSql.append("AND sp.record_status = 'A' ");
			sSql.append("AND sp.date_oid = TO_NUMBER( ");
			sSql.append("TO_CHAR (t.transaction_date - 1,'YYYYMMDD') ");
			sSql.append(")) ");
			sSql.append(", 1) >= 7500) a2, ");
			sSql.append("account_identities ai, ");
			sSql.append("accounts ac, ");
			sSql.append("account_classes acc, ");
			sSql.append("investors inv, ");
			sSql.append("addresses ad, ");
			sSql.append("counties counties, ");
			sSql.append("cities cities, ");
			sSql.append("countries countries, ");
			sSql.append("messages msg ");
			sSql.append("WHERE     a2.acc_oid = ai.csd_acc_id_oid(+) ");
			sSql.append("AND ai.registry_no_oid = inv.objid(+) ");
			sSql.append("AND ai.registry_no_oid = ad.registry_no_oid(+) ");
			sSql.append("AND ad.address_class(+) = 'I' ");
			sSql.append("AND ai.record_status(+) = 'A' ");
			sSql.append("AND acc.record_status = 'A' ");
			sSql.append("AND ad.record_status(+) = 'A' ");
			sSql.append("AND inv.record_status(+) = 'A' ");
			sSql.append("AND counties.record_status(+) = 'A' ");
			sSql.append("AND cities.record_status(+) = 'A' ");
			sSql.append("AND countries.record_status(+) = 'A' ");
			sSql.append("AND msg.record_status = 'A' ");
			sSql.append("AND ac.objid = a2.acc_oid ");
			sSql.append("AND acc.objid = ac.acc_class_oid ");
			sSql.append("AND counties.county_code(+) = ad.township ");
			sSql.append("AND counties.city_code_oid(+) = ad.city_id_oid ");
			sSql.append("AND cities.objid(+) = ad.city_id_oid ");
			sSql.append("AND countries.country_code(+) = ad.country_code ");
			sSql.append("AND a2.msg_id_oid = msg.objid ");

			if ((KSPConstants.KIYMET_TRANSFER.equals(ISLEM_TIPI) || "".equals(ISLEM_TIPI))
					&& (bagIn.get("GONDEREN_UYE").toString().equals(OZEL_UYE) || bagIn.get("ALAN_UYE").toString().equals(OZEL_UYE))) {
				sSql.append("UNION ALL ");
				sSql.append("SELECT TO_CHAR (tarih, 'DD/MM/YYYY') tarih, ");
				sSql.append("msg.message_id mesaj_id, ");
				sSql.append("mesaj_seq_no, ");
				sSql.append("islem_tipi, ");
				sSql.append("gonderen_uye, ");
				sSql.append("gonderen_hesap_no, ");
				sSql.append("SUBSTR (se.sdr_mbr_text || ' ' || se.sdr_inv_text, 1, 100) ");
				sSql.append("gonderen_adsoyad_unvan, ");
				sSql.append("NULL gonderen_tckimlikno_vkn_adres, ");
				sSql.append("alan_uye, ");
				sSql.append("alan_hesap_no, ");
				sSql.append("isin, ");
				sSql.append("ek_tanim, ");
				sSql.append("total_amount adet, ");
				sSql.append("'Gerçekleşen' rapor_tipi ");
				sSql.append("FROM (SELECT                            /*+ index (t,I_TRANX_FROM_3I) */ ");
				sSql.append("SUM (t.amount) ");
				sSql.append("total_amount, ");
				sSql.append("t.transaction_date tarih, ");
				sSql.append("t.msg_id_oid msg_id_oid, ");
				sSql.append("t.msg_seq_no mesaj_seq_no, ");
				sSql.append("m1.mbr_id gonderen_uye, ");
				sSql.append("aim1.mbr_acc_no gonderen_hesap_no, ");
				sSql.append("m2.mbr_id alan_uye, ");
				sSql.append("aim2.mbr_acc_no alan_hesap_no, ");
				sSql.append("isin.isin isin, ");
				sSql.append("sad.add_def_code ek_tanim, ");
				sSql.append("t.isin_mic_oid, ");
				sSql.append("'KT' islem_tipi, ");
				sSql.append("aim1.csd_acc_id_oid acc_oid, ");
				sSql.append("t.inst_oid inst_oid ");
				sSql.append("FROM transactions t, ");
				sSql.append("accs_in_mbrs aim1, ");
				sSql.append("accs_in_mbrs aim2, ");
				sSql.append("isins_mics im, ");
				sSql.append("sec_additional_defs sad, ");
				sSql.append("members m1, ");
				sSql.append("members m2, ");
				sSql.append("isins isin, ");
				sSql.append("inst_codes ic ");
				sSql.append("WHERE     t.record_status = 'A' ");
				sSql.append("AND aim1.record_status = 'A' ");
				sSql.append("AND aim2.record_status = 'A' ");
				sSql.append("AND m1.record_status = 'A' ");
				sSql.append("AND m2.record_status = 'A' ");
				sSql.append("AND isin.record_status = 'A' ");
				sSql.append("AND im.record_status = 'A' ");
				sSql.append("AND sad.record_status = 'A' ");
				sSql.append("AND ic.record_status = 'A' ");
				sSql.append("AND t.from_mbr_id_oid != t.to_mbr_id_oid ");
				sSql.append("AND t.from_csd_acc_id_oid = aim1.csd_acc_id_oid ");
				sSql.append("AND t.to_csd_acc_id_oid = aim2.csd_acc_id_oid ");
				sSql.append("AND t.from_mbr_id_oid = m1.objid ");
				sSql.append("AND t.to_mbr_id_oid = m2.objid ");
				sSql.append("AND t.isin_mic_oid = im.objid ");
				sSql.append("AND t.add_def_code_oid = sad.objid ");
				sSql.append("AND isin.objid = im.isin_oid ");

				if (bagIn.existsBagKey("TARIH1") && !bagIn.get("TARIH1").toString().equals("")
						&& bagIn.existsBagKey("TARIH2") && !bagIn.get("TARIH2").toString().equals("")) {
					sSql.append("AND t.transaction_date BETWEEN TO_DATE(?,'YYYYMMDD') AND TO_DATE(?,'YYYYMMDD') ");

					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH1").toString());
					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH2").toString());
				}

				sSql.append("AND t.inst_code_oid = ic.objid ");
				sSql.append("AND ic.inst_code in( 'KTTRN','FOPTR') ");

				if (bagIn.existsBagKey("GONDEREN_UYE") && !bagIn.get("GONDEREN_UYE").toString().equals("")) {
					sSql.append("AND M1.MBR_ID = ? ");
					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("GONDEREN_UYE").toString());
				}

				// screen parameters
				if (bagIn.existsBagKey("ALAN_UYE") && !bagIn.get("ALAN_UYE").toString().equals("")) {
					sSql.append("AND M2.MBR_ID = ? ");
					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("ALAN_UYE").toString());
				}

				if (bagIn.existsBagKey("GONDEREN_HESAP_NO") && !bagIn.get("GONDEREN_HESAP_NO").toString().equals("")) {
					sSql.append("AND aim1.mbr_acc_no = ? ");
					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("GONDEREN_HESAP_NO").toString());
				}

				if (bagIn.existsBagKey("ALAN_HESAP_NO") && !bagIn.get("ALAN_HESAP_NO").toString().equals("")) {
					sSql.append("AND aim2.mbr_acc_no = ? ");
					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("ALAN_HESAP_NO").toString());
				}

				if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
					sSql.append("AND isin.isin = ? ");
					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("ISIN").toString());
				}
				sSql.append("GROUP BY t.transaction_date, ");
				sSql.append("t.msg_id_oid, ");
				sSql.append("t.inst_oid, ");
				sSql.append("t.msg_seq_no, ");
				sSql.append("m1.mbr_id, ");
				sSql.append("aim1.mbr_acc_no, ");
				sSql.append("m2.mbr_id, ");
				sSql.append("aim2.mbr_acc_no, ");
				sSql.append("isin.isin, ");
				sSql.append("t.isin_mic_oid, ");
				sSql.append("sad.add_def_code, ");
				sSql.append("ic.inst_code, ");
				sSql.append("aim1.csd_acc_id_oid ");
				sSql.append("HAVING MAX (inst_amount) * NVL ( ");
				sSql.append("(SELECT sp.rp_closing_price_s2 ");
				sSql.append("FROM vr_security_prices sp ");
				sSql.append("WHERE sp.isin_mic_oid = t.isin_mic_oid ");
				sSql.append("AND sp.record_status = 'A' ");
				sSql.append("AND sp.date_oid = TO_NUMBER( ");
				sSql.append("TO_CHAR (t.transaction_date - 1,'YYYYMMDD') ");
				sSql.append(")) ");
				sSql.append(", 1) >= ");
				sSql.append("7500) a2, ");
				sSql.append("messages msg, ");
				sSql.append("sec_trans_entries se ");
				sSql.append("WHERE     a2.msg_id_oid = msg.objid ");
				sSql.append("AND msg.record_status = 'A' ");
				sSql.append("AND se.msg_id_oid = a2.msg_id_oid ");
				sSql.append("AND se.msg_seq_no = a2.mesaj_seq_no ");
			}
			sSql.append(")");
		}
		else if (BEKLEYEN.equals(TYPE)) {

			sSql.append("SELECT TO_CHAR (tarih, 'DD/MM/YYYY') tarih, ");
			sSql.append("mesaj_id, ");
			sSql.append("mesaj_seq_no, ");
			sSql.append("DECODE (islem_tipi, 'HI', 'HA', islem_tipi) islem_tipi, ");
			sSql.append("gonderen_uye, ");
			sSql.append("gonderen_hesap_no, ");
			sSql.append("case when islem_tipi = 'KT' and gonderen_uye = '" + OZEL_UYE + "' then ");
			sSql.append("(select substr(SE.SDR_MBR_TEXT||' '||SE.SDR_INV_TEXT,1,100)  from sec_trans_entries se, messages me ");
			sSql.append("where me.record_status = 'A' and se.record_status = 'A' ");
			sSql.append("and me.objid = se.msg_id_oid and se.msg_seq_no = mesaj_seq_no and me.message_id = mesaj_id) ");
			sSql.append("WHEN acc_class = '46' and islem_tipi = 'KT' ");
			sSql.append("AND exists (SELECT 1 FROM instructions i ");
			sSql.append("WHERE     i.record_status = 'A' ");
			sSql.append("AND i.msg_id_oid = a2.msg_id_oid ");
			sSql.append("AND i.msg_seq_no = a2.mesaj_seq_no ");
			sSql.append("AND i.inst_code_oid IN ");
			sSql.append("( (SELECT objid ");
			sSql.append("FROM inst_codes ic ");
			sSql.append("WHERE     ic.inst_code IN ('FOPTR') ");
			sSql.append("AND ic.record_status ='A')) ");
			sSql.append(") ");
			sSql.append("THEN ");
			sSql.append("(SELECT fo.gond_ad_soyad_unvan ");
			sSql.append("FROM instructions i, fop_orders fo, fop_matched_orders fmo ");
			sSql.append("WHERE     i.record_status = 'A' ");
			sSql.append("AND fo.record_status = 'A' ");
			sSql.append("AND fmo.record_status = 'A' ");
			sSql.append("AND fmo.inst_oid = i.objid ");
			sSql.append("AND (fmo.matched_fop_order_oid = fo.objid OR fmo.fop_order_oid = fo.objid) ");
			sSql.append("AND fo.GOND_AD_SOYAD_UNVAN IS NOT NULL ");
			sSql.append("AND fmo.sec_trans_entry_oid = a2.objid ");
			sSql.append("AND i.inst_code_oid IN ");
			sSql.append("( (SELECT objid ");
			sSql.append("FROM inst_codes ic ");
			sSql.append("WHERE     ic.inst_code IN ('FOPTR') ");
			sSql.append("AND ic.record_status = 'A'))) ");
			sSql.append("else ");
			sSql.append("DECODE (ac.dormant_stat, ");
			sSql.append("'EH', ");
			sSql.append("acc_class || ' ' || UPPER (acc_class_desc), ");
			sSql.append("SUBSTR (TRIM(   inv.first_name ");
			sSql.append("|| ' ' ");
			sSql.append("|| inv.last_name ");
			sSql.append("|| inv.title), ");
			sSql.append("1, ");
			sSql.append("100 ");
			sSql.append(") ");
			sSql.append(") ");
			sSql.append("end gonderen_adsoyad_unvan, ");
			sSql.append("UPPER(SUBSTR (CASE ");
			sSql.append("when gonderen_uye = '" + OZEL_UYE + "' then null ");
			sSql.append("WHEN acc_class = '46' and islem_tipi = 'KT' ");
			sSql.append("AND exists (SELECT 1 FROM instructions i ");
			sSql.append("WHERE     i.record_status = 'A' ");
			sSql.append("AND i.msg_id_oid = a2.msg_id_oid ");
			sSql.append("AND i.msg_seq_no = a2.mesaj_seq_no ");
			sSql.append("AND i.inst_code_oid IN ");
			sSql.append("( (SELECT objid ");
			sSql.append("FROM inst_codes ic ");
			sSql.append("WHERE     ic.inst_code IN ('FOPTR') ");
			sSql.append("AND ic.record_status ='A')) ");
			sSql.append(") ");
			sSql.append("THEN ");
			sSql.append("(SELECT fo.GOND_TCKN_VKN_ADRES ");
			sSql.append("FROM instructions i, ");
			sSql.append("fop_orders fo, ");
			sSql.append("fop_matched_orders fmo ");
			sSql.append("WHERE     i.record_status = 'A' ");
			sSql.append("AND fo.record_status = 'A' ");
			sSql.append("AND fmo.record_status = 'A' ");
			sSql.append("AND fmo.inst_oid = i.objid ");
			sSql.append("AND (fmo.matched_fop_order_oid = fo.objid OR fmo.fop_order_oid = fo.objid) ");
			sSql.append("AND fo.GOND_TCKN_VKN_ADRES IS NOT NULL ");
			sSql.append("AND fmo.sec_trans_entry_oid = a2.objid ");
			sSql.append("AND i.inst_code_oid IN ");
			sSql.append("( (SELECT objid ");
			sSql.append("FROM inst_codes ic ");
			sSql.append("WHERE     ic.inst_code IN ('FOPTR') ");
			sSql.append("AND ic.record_status = 'A'))) ");
			sSql.append("else case ");
			sSql.append("WHEN birth_date IS NOT NULL ");
			sSql.append("AND birth_place IS NOT NULL ");
			sSql.append("THEN ");
			sSql.append("TO_CHAR (birth_date, 'DD/MM/YYYY') || ' ' || birth_place ");
			sSql.append("ELSE ");
			sSql.append("DECODE (inv.mernis, ");
			sSql.append("NULL, ");
			sSql.append("DECODE (inv.tax_no, ");
			sSql.append("NULL, ");
			sSql.append("(TRIM(   address1 ");
			sSql.append("|| ' ' ");
			sSql.append("|| address2 ");
			sSql.append("|| ' ' ");
			sSql.append("|| address3) ");
			sSql.append("|| ' ' ");
			sSql.append("|| district ");
			sSql.append("|| ' ' ");
			sSql.append("|| ward ");
			sSql.append("|| county_desc ");
			sSql.append("|| ' ' ");
			sSql.append("|| postal_code ");
			sSql.append("|| ' ' ");
			sSql.append("|| city_desc ");
			sSql.append("|| ' ' ");
			sSql.append("|| city_name ");
			sSql.append("|| ' ' ");
			sSql.append("|| country_desc), ");
			sSql.append("inv.tax_no ");
			sSql.append("), ");
			sSql.append("(TRIM(   address1 ");
			sSql.append("|| ' ' ");
			sSql.append("|| address2 ");
			sSql.append("|| ' ' ");
			sSql.append("|| address3) ");
			sSql.append("|| ' ' ");
			sSql.append("|| district ");
			sSql.append("|| ' ' ");
			sSql.append("|| ward ");
			sSql.append("|| county_desc ");
			sSql.append("|| ' ' ");
			sSql.append("|| postal_code ");
			sSql.append("|| ' ' ");
			sSql.append("|| city_desc ");
			sSql.append("|| ' ' ");
			sSql.append("|| city_name ");
			sSql.append("|| ' ' ");
			sSql.append("|| country_desc) ");
			sSql.append(") ");
			sSql.append("END END, ");
			sSql.append("1, ");
			sSql.append("200 ");
			sSql.append(")) ");
			sSql.append("gonderen_tckimlikno_vkn_adres, ");
			sSql.append("alan_uye, ");
			sSql.append("alan_hesap_no, ");
			sSql.append("isin, ");
			sSql.append("ek_tanim, ");

			sSql.append("total_amount adet, ");

			sSql.append("'Bekleyen' rapor_tipi ");
			sSql.append("FROM ( ");

			if (KSPConstants.REHIN_TEMINAT.equals(ISLEM_TIPI) || "".equals(ISLEM_TIPI)) {
				sSql.append("SELECT pe.amount total_amount, ");
				sSql.append("pe.valor_date tarih, ");
				sSql.append("msg.message_id mesaj_id, ");
				sSql.append("pe.msg_id_oid msg_id_oid, ");
				sSql.append("pe.msg_seq_no mesaj_seq_no, ");
				sSql.append("m1.mbr_id gonderen_uye, ");
				sSql.append("aim1.mbr_acc_no gonderen_hesap_no, ");
				sSql.append("m2.mbr_id alan_uye, ");
				sSql.append("aim2.mbr_acc_no alan_hesap_no, ");
				sSql.append("isin.isin isin, ");
				sSql.append("sad.add_def_code ek_tanim, ");
				sSql.append("'RT' islem_tipi, ");
				sSql.append("aim1.csd_acc_id_oid acc_oid, ");
				sSql.append("pe.objid objid ");
				sSql.append("FROM pl_entries pe, ");
				sSql.append("accs_in_mbrs aim1, ");
				sSql.append("accs_in_mbrs aim2, ");
				sSql.append("isins_mics im, ");
				sSql.append("sec_additional_defs sad, ");
				sSql.append("members m1, ");
				sSql.append("members m2, ");
				sSql.append("isins isin, ");
				sSql.append("messages msg ");
				sSql.append("WHERE     pe.record_status = 'A' ");
				sSql.append("AND aim1.record_status = 'A' ");
				sSql.append("AND aim2.record_status = 'A' ");
				sSql.append("AND m1.record_status = 'A' ");
				sSql.append("AND m2.record_status = 'A' ");
				sSql.append("AND isin.record_status = 'A' ");
				sSql.append("AND im.record_status = 'A' ");
				sSql.append("AND sad.record_status = 'A' ");
				sSql.append("AND msg.record_status = 'A' ");
				sSql.append("AND pe.sdr_acc_id_oid = aim1.csd_acc_id_oid ");
				sSql.append("AND pe.pl_rcv_acc_id_oid = aim2.csd_acc_id_oid ");
				sSql.append("AND pe.sdr_mbr_id_oid = aim1.mbr_id_oid ");
				sSql.append("AND pe.rcv_mbr_id_oid = aim2.mbr_id_oid ");
				sSql.append("AND pe.sdr_mbr_id_oid = m1.objid ");
				sSql.append("AND pe.rcv_mbr_id_oid = m2.objid ");
				sSql.append("AND pe.rcv_mbr_id_oid != pe.sdr_mbr_id_oid ");
				sSql.append("AND pe.isin_mic_oid = im.objid ");
				sSql.append("AND pe.add_def_code_oid = sad.objid ");
				sSql.append("AND m1.objid = aim1.mbr_id_oid ");
				sSql.append("AND m2.objid = aim2.mbr_id_oid ");
				sSql.append("AND msg.objid = pe.msg_id_oid ");
				sSql.append("AND isin.objid = im.isin_oid ");
				sSql.append("AND pe.pl_type = 'G' ");
				sSql.append("AND pe.op_stat IN ('ON', 'KG') ");
				sSql.append("AND pe.alt_art_flag NOT IN ('LG', 'LC' , 'RG', 'RC') ");

				if (bagIn.existsBagKey("TARIH1") && !bagIn.get("TARIH1").toString().equals("")
						&& bagIn.existsBagKey("TARIH2") && !bagIn.get("TARIH2").toString().equals("")) {
					sSql.append("AND pe.valor_date BETWEEN TO_DATE(?,'YYYYMMDD') AND TO_DATE(?,'YYYYMMDD') ");

					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH1").toString());
					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH2").toString());
				}
				// screen parameters
				if (bagIn.existsBagKey("GONDEREN_UYE") && !bagIn.get("GONDEREN_UYE").toString().equals("")) {
					sSql.append("AND M1.MBR_ID = ? ");
					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("GONDEREN_UYE").toString());
				}

				if (bagIn.existsBagKey("ALAN_UYE") && !bagIn.get("ALAN_UYE").toString().equals("")) {
					sSql.append("AND M2.MBR_ID = ? ");
					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("ALAN_UYE").toString());
				}

				if (bagIn.existsBagKey("GONDEREN_HESAP_NO") && !bagIn.get("GONDEREN_HESAP_NO").toString().equals("")) {
					sSql.append("AND aim1.mbr_acc_no = ? ");
					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("GONDEREN_HESAP_NO").toString());
				}

				if (bagIn.existsBagKey("ALAN_HESAP_NO") && !bagIn.get("ALAN_HESAP_NO").toString().equals("")) {
					sSql.append("AND aim2.mbr_acc_no = ? ");
					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("ALAN_HESAP_NO").toString());
				}

				if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
					sSql.append("AND isin.isin = ? ");
					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("ISIN").toString());
				}
				sSql.append("AND pe.amount * NVL ( ");
				sSql.append("(SELECT sp.rp_closing_price_s2 ");
				sSql.append("FROM vr_security_prices sp ");
				sSql.append("WHERE sp.isin_mic_oid = im.objid ");
				sSql.append("AND sp.record_status = 'A' ");
				sSql.append("AND sp.date_oid = TO_NUMBER( ");
				sSql.append("TO_CHAR (pe.valor_date - 1,'YYYYMMDD') ");
				sSql.append(")) ");
				sSql.append(", 1) >= 7500 ");
			}

			if ("".equals(ISLEM_TIPI)) {
				sSql.append("UNION ALL ");
			}

			if (KSPConstants.KIYMET_TRANSFER.equals(ISLEM_TIPI) || "".equals(ISLEM_TIPI)) {
				sSql.append("SELECT se.trans_amount total_amount, ");
				sSql.append("se.valor_date tarih, ");
				sSql.append("msg.message_id mesaj_id, ");
				sSql.append("se.msg_id_oid msg_id_oid, ");
				sSql.append("se.msg_seq_no mesaj_seq_no, ");
				sSql.append("m1.mbr_id gonderen_uye, ");
				sSql.append("aim1.mbr_acc_no gonderen_hesap_no, ");
				sSql.append("m2.mbr_id alan_uye, ");
				sSql.append("aim2.mbr_acc_no alan_hesap_no, ");
				sSql.append("isin.isin isin, ");
				sSql.append("sad.add_def_code ek_tanim, ");
				sSql.append("'KT' islem_tipi, ");
				sSql.append("aim1.csd_acc_id_oid acc_oid, ");
				sSql.append("se.objid objid ");
				sSql.append("FROM sec_trans_entries se, ");
				sSql.append("accs_in_mbrs aim1, ");
				sSql.append("accs_in_mbrs aim2, ");
				sSql.append("isins_mics im, ");
				sSql.append("sec_additional_defs sad, ");
				sSql.append("members m1, ");
				sSql.append("members m2, ");
				sSql.append("isins isin, ");
				sSql.append("messages msg ");
				sSql.append("WHERE     se.record_status = 'A' ");
				sSql.append("AND aim1.record_status = 'A' ");
				sSql.append("AND aim2.record_status = 'A' ");
				sSql.append("AND m1.record_status = 'A' ");
				sSql.append("AND m2.record_status = 'A' ");
				sSql.append("AND msg.record_status = 'A' ");
				sSql.append("AND isin.record_status = 'A' ");
				sSql.append("AND im.record_status = 'A' ");
				sSql.append("AND sad.record_status = 'A' ");
				sSql.append("AND se.sdr_inv_acc_id_oid = aim1.csd_acc_id_oid ");
				sSql.append("AND se.rcv_inv_acc_id_oid = aim2.csd_acc_id_oid ");
				sSql.append("AND se.rcv_mbr_id_oid = aim2.mbr_id_oid ");
				sSql.append("AND se.sdr_mbr_id_oid = aim1.mbr_id_oid ");
				sSql.append("AND se.isin_mic_oid = im.objid ");
				sSql.append("AND se.add_def_code_oid = sad.objid ");
				sSql.append("AND m1.objid = se.sdr_mbr_id_oid  ");
				sSql.append("AND m2.objid = se.rcv_mbr_id_oid ");
				sSql.append("AND se.sdr_mbr_id_oid != se.rcv_mbr_id_oid ");
				sSql.append("AND m1.objid = aim1.mbr_id_oid ");
				sSql.append("AND m2.objid = aim2.mbr_id_oid ");
				sSql.append("AND msg.objid = se.msg_id_oid ");
				sSql.append("AND isin.objid = im.isin_oid ");

				if (bagIn.existsBagKey("TARIH1") && !bagIn.get("TARIH1").toString().equals("")
						&& bagIn.existsBagKey("TARIH2") && !bagIn.get("TARIH2").toString().equals("")) {
					sSql.append("AND se.valor_date BETWEEN TO_DATE(?,'YYYYMMDD') AND TO_DATE(?,'YYYYMMDD') ");

					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH1").toString());
					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH2").toString());
				}

				sSql.append("AND ( (    se.sec_trans_op_type <> '3' ");
				sSql.append("AND se.op_stat IN ('ON', 'KG', 'RG') ");
				sSql.append("AND se.order_type = 'N') ");
				sSql.append("OR ( (se.sec_trans_op_type <> '3' AND se.op_stat = 'KO') ");
				sSql.append("AND EXISTS ( ");
				sSql.append("SELECT   1 ");
				sSql.append("FROM instructions i  ");
				sSql.append("WHERE i.record_status = 'A' ");
				sSql.append("AND i.msg_id_oid = se.msg_id_oid ");
				sSql.append("AND i.msg_seq_no = se.msg_seq_no ");
				sSql.append("AND i.remainder != 0 ");
				sSql.append("AND i.inst_code_oid in( ");
				sSql.append("(SELECT objid ");
				sSql.append("FROM inst_codes ic ");
				sSql.append("WHERE ic.inst_code in( 'KTTRN','FOPTR') ");
				sSql.append("AND ic.record_status = 'A'))) ");
				sSql.append(")) ");
				// screen parameters
				if (bagIn.existsBagKey("GONDEREN_UYE") && !bagIn.get("GONDEREN_UYE").toString().equals("")) {
					sSql.append("AND M1.MBR_ID = ? ");
					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("GONDEREN_UYE").toString());
				}

				if (bagIn.existsBagKey("ALAN_UYE") && !bagIn.get("ALAN_UYE").toString().equals("")) {
					sSql.append("AND M2.MBR_ID = ? ");
					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("ALAN_UYE").toString());
				}

				if (bagIn.existsBagKey("GONDEREN_HESAP_NO") && !bagIn.get("GONDEREN_HESAP_NO").toString().equals("")) {
					sSql.append("AND aim1.mbr_acc_no = ? ");
					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("GONDEREN_HESAP_NO").toString());
				}

				if (bagIn.existsBagKey("ALAN_HESAP_NO") && !bagIn.get("ALAN_HESAP_NO").toString().equals("")) {
					sSql.append("AND aim2.mbr_acc_no = ? ");
					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("ALAN_HESAP_NO").toString());
				}

				if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
					sSql.append("AND isin.isin = ? ");
					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("ISIN").toString());
				}

				sSql.append("AND se.trans_amount * NVL ( ");
				sSql.append("(SELECT sp.rp_closing_price_s2 ");
				sSql.append("FROM vr_security_prices sp ");
				sSql.append("WHERE sp.isin_mic_oid = im.objid ");
				sSql.append("AND sp.record_status = 'A' ");
				sSql.append("AND sp.date_oid = TO_NUMBER( ");
				sSql.append("TO_CHAR (se.valor_date - 1,'YYYYMMDD') ");
				sSql.append(")) ");
				sSql.append(", 1) >= 7500 ");

			}

			if ("".equals(ISLEM_TIPI)) {
				sSql.append("UNION ALL ");
			}

			if (KSPConstants.ILK_HALKA_ARZ.equals(ISLEM_TIPI) || "".equals(ISLEM_TIPI)) {
				sSql.append("SELECT po.amount total_amount, ");
				sSql.append("po.process_date tarih, ");
				sSql.append("msg.message_id mesaj_id, ");
				sSql.append("po.msg_id_oid msg_id_oid, ");
				sSql.append("po.msg_seq_no mesaj_seq_no, ");
				sSql.append("m1.mbr_id gonderen_uye, ");
				sSql.append("aim1.mbr_acc_no gonderen_hesap_no, ");
				sSql.append("m2.mbr_id alan_uye, ");
				sSql.append("aim2.mbr_acc_no alan_hesap_no, ");
				sSql.append("isin.isin isin, ");
				sSql.append("sad.add_def_code ek_tanim, ");
				sSql.append("DECODE (m1.mbr_class_code_oid, '0', 'HA', 'HI') islem_tipi, ");
				sSql.append("aim1.csd_acc_id_oid acc_oid, ");
				sSql.append("po.objid objid ");
				sSql.append("FROM puboff_transfers po, ");
				sSql.append("accs_in_mbrs aim1, ");
				sSql.append("accs_in_mbrs aim2, ");
				sSql.append("isins_mics im, ");
				sSql.append("sec_additional_defs sad, ");
				sSql.append("members m1, ");
				sSql.append("members m2, ");
				sSql.append("isins isin, ");
				sSql.append("messages msg ");
				sSql.append("WHERE     po.record_status = 'A' ");
				sSql.append("AND aim1.record_status = 'A' ");
				sSql.append("AND aim2.record_status = 'A' ");
				sSql.append("AND m1.record_status = 'A' ");
				sSql.append("AND m2.record_status = 'A' ");
				sSql.append("AND isin.record_status = 'A' ");
				sSql.append("AND im.record_status = 'A' ");
				sSql.append("AND sad.record_status = 'A' ");
				sSql.append("AND msg.record_status = 'A' ");
				sSql.append("AND po.issuer_acc_id_oid = aim1.csd_acc_id_oid ");
				sSql.append("AND po.inv_acc_id_oid = aim2.csd_acc_id_oid ");
				sSql.append("AND po.issuer_mbr_id_oid = aim1.mbr_id_oid ");
				sSql.append("AND po.mbr_code_oid = aim2.mbr_id_oid ");
				sSql.append("AND po.issuer_mbr_id_oid = m1.objid ");
				sSql.append("AND po.mbr_code_oid = m2.objid ");
				sSql.append("AND po.issuer_mbr_id_oid != po.mbr_code_oid ");
				sSql.append("AND po.isin_mic_oid = im.objid ");
				sSql.append("AND po.add_def_code_oid = sad.objid ");
				sSql.append("AND m1.objid = aim1.mbr_id_oid ");
				sSql.append("AND m2.objid = aim2.mbr_id_oid ");
				sSql.append("AND msg.objid = po.msg_id_oid ");
				sSql.append("AND isin.objid = im.isin_oid ");
				sSql.append(
						"AND ((po.op_code IN ('ON', 'IG', 'RG') and po.transfer_flag = 'N') OR (po.op_code IN ('GR') and po.transfer_flag = 'X')) ");
				if (bagIn.existsBagKey("TARIH1") && !bagIn.get("TARIH1").toString().equals("")
						&& bagIn.existsBagKey("TARIH2") && !bagIn.get("TARIH2").toString().equals("")) {
					sSql.append("AND po.process_date BETWEEN TO_DATE(?,'YYYYMMDD') AND TO_DATE(?,'YYYYMMDD') ");

					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH1").toString());
					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("TARIH2").toString());
				}
				// screen parameters
				if (bagIn.existsBagKey("GONDEREN_UYE") && !bagIn.get("GONDEREN_UYE").toString().equals("")) {
					sSql.append("AND M1.MBR_ID = ? ");
					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("GONDEREN_UYE").toString());
				}

				if (bagIn.existsBagKey("ALAN_UYE") && !bagIn.get("ALAN_UYE").toString().equals("")) {
					sSql.append("AND M2.MBR_ID = ? ");
					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("ALAN_UYE").toString());
				}

				if (bagIn.existsBagKey("GONDEREN_HESAP_NO") && !bagIn.get("GONDEREN_HESAP_NO").toString().equals("")) {
					sSql.append("AND aim1.mbr_acc_no = ? ");
					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("GONDEREN_HESAP_NO").toString());
				}

				if (bagIn.existsBagKey("ALAN_HESAP_NO") && !bagIn.get("ALAN_HESAP_NO").toString().equals("")) {
					sSql.append("AND aim2.mbr_acc_no = ? ");
					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("ALAN_HESAP_NO").toString());
				}

				if (bagIn.existsBagKey("ISIN") && !bagIn.get("ISIN").toString().equals("")) {
					sSql.append("AND isin.isin = ? ");
					spSql.put("PARAMS", paramIndex++, "-1", bagIn.get("ISIN").toString());
				}
				sSql.append("AND po.amount * NVL ( ");
				sSql.append("(SELECT sp.rp_closing_price_s2 ");
				sSql.append("FROM vr_security_prices sp ");
				sSql.append("WHERE sp.isin_mic_oid = im.objid ");
				sSql.append("AND sp.record_status = 'A' ");
				sSql.append("AND sp.date_oid = TO_NUMBER( ");
				sSql.append("TO_CHAR (po.process_date - 1,'YYYYMMDD') ");
				sSql.append(")) ");
				sSql.append(", 1) >= 7500 ");
			}

			sSql.append(") a2, ");
			sSql.append("account_identities ai, ");
			sSql.append("accounts ac, ");
			sSql.append("account_classes acc, ");
			sSql.append("investors inv, ");
			sSql.append("addresses ad, ");
			sSql.append("counties counties, ");
			sSql.append("cities cities, ");
			sSql.append("countries countries ");
			sSql.append("WHERE     a2.acc_oid = ai.csd_acc_id_oid(+) ");
			sSql.append("AND ai.registry_no_oid = inv.objid(+) ");
			sSql.append("AND ai.registry_no_oid = ad.registry_no_oid(+) ");
			sSql.append("AND ad.address_class(+) = 'I' ");
			sSql.append("AND ai.record_status(+) = 'A' ");
			sSql.append("AND ad.record_status(+) = 'A' ");
			sSql.append("AND inv.record_status(+) = 'A' ");
			sSql.append("AND counties.record_status(+) = 'A' ");
			sSql.append("AND cities.record_status(+) = 'A' ");
			sSql.append("AND countries.record_status(+) = 'A' ");
			sSql.append("AND ac.record_status = 'A' ");
			sSql.append("AND acc.record_status = 'A' ");
			sSql.append("AND ac.objid = a2.acc_oid ");
			sSql.append("AND acc.objid = ac.acc_class_oid ");
			sSql.append("AND counties.county_code(+) = ad.township ");
			sSql.append("AND counties.city_code_oid(+) = ad.city_id_oid ");
			sSql.append("AND cities.objid(+) = ad.city_id_oid ");
			sSql.append("AND countries.country_code(+) = ad.country_code ");
		}

		if ("1".equals(SORT_TYPE))
			sSql.append("ORDER BY tarih ASC, gonderen_uye ASC, gonderen_hesap_no ASC, mesaj_id, mesaj_seq_no  ");
		else if ("2".equals(SORT_TYPE))
			sSql.append("ORDER BY tarih ASC, alan_uye ASC, alan_hesap_no ASC, mesaj_id, mesaj_seq_no ");

		spSql.put("SQL_STR", sSql.toString());
		return spSql;
	}

}