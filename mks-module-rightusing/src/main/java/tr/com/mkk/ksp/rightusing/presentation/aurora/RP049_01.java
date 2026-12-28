/*
 * Created on 19-Feb-2007
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.rightusing.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * @author fsobay
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class RP049_01 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {
		SP spOut = new SP();

		String ppUye1 = bagIn.get("ppUye1").toString();
		String ppHesapNo1 = bagIn.get("ppHesapNo1").toString();
		String ppHesapNo2 = bagIn.get("ppHesapNo2").toString();
		String ppIsin1 = bagIn.get("ppIsin1").toString();
		String ppIsin2 = bagIn.get("ppIsin2").toString();
		String ppEkTanim1 = bagIn.get("ppEkTanim1").toString();
		String ppEkTanim2 = bagIn.get("ppEkTanim2").toString();
		String cmbAltHesap1 = bagIn.get("cmbAltHesap1").toString();
		String cmbAltHesap2 = bagIn.get("cmbAltHesap2").toString();
		String dtBaslamaTarihi = bagIn.get("dtBaslamaTarihi").toString();
		String dtBitisTarihi = bagIn.get("dtBitisTarihi").toString();
		String cmbWpType = bagIn.get("cmbWpType").toString();

		StringBuilder strSql = new StringBuilder();

		strSql.append("/* RP049_01 Bedelli Hak Kullanım - Uye*/ ");
		strSql.append("SELECT   members.mbr_id AS uye_kodu, isihr.isin AS isin,sec_additional_defs.add_def_code AS ek_tanim, ");
		strSql.append("isruchan.isin as kupon_isin, ");
		strSql.append("SUM (sec_ru_wp_invs.amount) AS kullanilan_bakiye, ");
		strSql.append("TO_CHAR (sec_ru_wp_invs.PROCESS_DATE, ");
		strSql.append("'DD/MM/YYYY' ");
		strSql.append(") AS islem_tarihi, ");
		strSql.append("is_given.isin AS verilen_isin, ");
		strSql.append("sec_ru_info_wp.ru_price AS kullanim_bedeli, ");
		strSql.append("sec_ru_info_wp.ru_ratio AS bedelli_orani, ");
		strSql.append("SUM (TRUNC (  NVL (sec_ru_wp_invs.amount, '0') ");
		strSql.append("* (sec_ru_info_wp.ru_ratio / 100), ");
		strSql.append("3) ");
		strSql.append(") AS verilen_bakiye, ");
		strSql.append("SUM ");
		strSql.append("(  (CEIL (  sec_ru_info_wp.ru_price ");
		strSql.append("* (TRUNC (  NVL (sec_ru_wp_invs.amount, '0') ");
		strSql.append("* (sec_ru_info_wp.ru_ratio / 100), ");
		strSql.append("3))* 100))/ 100) AS yatirilan_tutar ");
		strSql.append("FROM sec_ru_infos,isins isihr,isins_mics imihr ,sec_ru_info_wp,isins isruchan , ");
		strSql.append("isins_mics imruchan,isins_mics im_given, isins is_given,sec_additional_defs, ");
		strSql.append("sec_ru_wp_invs, ");
		strSql.append("accs_in_mbrs ,members, sub_accounts ");
		strSql.append("WHERE ");
		strSql.append("sec_ru_info_wp.ru_ruchan_isin_mic_oid = imruchan.objid ");
		strSql.append("AND accs_in_mbrs.mbr_id_oid =members.objid ");
		strSql.append("AND is_given.objid = im_given.isin_oid ");
		strSql.append("AND im_given.objid =sec_ru_info_wp.ru_isin_mic_oid ");
		strSql.append("AND sec_ru_info_wp.ru_infos_oid = sec_ru_infos.objid ");
		strSql.append("AND sec_ru_wp_invs.ru_infos_oid =sec_ru_infos.objid ");
		strSql.append("AND isruchan.objid =imruchan.isin_oid ");
		strSql.append("AND sec_ru_infos.isin_mic_oid = imihr.objid ");
		strSql.append("AND isihr.objid =imihr.isin_oid ");
		strSql.append("AND sec_additional_defs.objid = sec_ru_wp_invs.add_def_code_oid ");
		strSql.append("AND sub_accounts.objid = sec_ru_wp_invs.sub_acc_code_oid ");
		strSql.append("AND accs_in_mbrs.csd_acc_id_oid = sec_ru_wp_invs.acc_id_oid ");
		strSql.append("AND sec_ru_info_wp.record_status = 'A' ");
		strSql.append("AND sec_ru_wp_invs.record_status = 'A' ");
		strSql.append("AND sec_ru_infos.record_status = 'A' ");
		strSql.append("AND sec_additional_defs.record_status = 'A' ");
		strSql.append("AND imihr.record_status = 'A' ");
		strSql.append("AND isihr.record_status = 'A' ");
		strSql.append("AND im_given.record_status = 'A' ");
		strSql.append("AND is_given.record_status = 'A' ");
		strSql.append("AND members.record_status = 'A' ");
		strSql.append("AND imruchan.record_status = 'A' ");
		strSql.append("AND isruchan.record_status = 'A' ");
		strSql.append("AND accs_in_mbrs.record_status = 'A' ");
		strSql.append("AND sub_accounts.record_status = 'A' ");
		strSql.append("AND sec_ru_wp_invs.amount > 0 ");
		strSql.append("AND (   (sec_ru_wp_invs.op_stat  in ('ON','KO') AND sec_ru_wp_invs.INST_OID is not null) OR sec_ru_wp_invs.op_stat IS NULL) ");

		if (!StringUtils.isEmpty(ppUye1)) {
			strSql.append(" AND (MEMBERS.MBR_ID = ?) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppUye1);
		}

		if (!StringUtils.isEmpty(ppHesapNo1) && !StringUtils.isEmpty(ppHesapNo2)) {
			strSql.append(" AND ACCS_IN_MBRS.MBR_ACC_NO BETWEEN ? AND ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppHesapNo1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppHesapNo2);
		}
		else if (!StringUtils.isEmpty(ppHesapNo1)) {
			strSql.append(" AND ACCS_IN_MBRS.MBR_ACC_NO >= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppHesapNo1);
		}
		else if (!StringUtils.isEmpty(ppHesapNo2)) {
			strSql.append(" AND ACCS_IN_MBRS.MBR_ACC_NO <= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppHesapNo2);
		}

		if (!StringUtils.isEmpty(ppIsin1) && !StringUtils.isEmpty(ppIsin2)) {
			strSql.append(" AND ISIHR.ISIN BETWEEN ? AND ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppIsin1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppIsin2);
		}
		else if (!StringUtils.isEmpty(ppIsin1)) {
			strSql.append(" AND ISIHR.ISIN  >= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppIsin1);
		}
		else if (!StringUtils.isEmpty(ppIsin2)) {
			strSql.append(" AND ISIHR.ISIN  <= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppIsin2);
		}

		if (!StringUtils.isEmpty(ppEkTanim1) && !StringUtils.isEmpty(ppEkTanim2)) {
			strSql.append(" AND SEC_ADDITIONAL_DEFS.ADD_DEF_CODE BETWEEN ? AND ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppEkTanim1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppEkTanim2);
		}
		else if (!StringUtils.isEmpty(ppEkTanim1)) {
			strSql.append(" AND SEC_ADDITIONAL_DEFS.ADD_DEF_CODE >= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppEkTanim1);
		}
		else if (!StringUtils.isEmpty(ppEkTanim2)) {
			strSql.append(" AND SEC_ADDITIONAL_DEFS.ADD_DEF_CODE <= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", ppEkTanim2);
		}

		if (!StringUtils.isEmpty(cmbAltHesap1) && !StringUtils.isEmpty(cmbAltHesap2)) {
			strSql.append(" AND SUB_ACCOUNTS.SUB_ACC_CODE BETWEEN ? AND ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", cmbAltHesap1);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", cmbAltHesap2);
		}
		else if (!StringUtils.isEmpty(cmbAltHesap1)) {
			strSql.append(" AND SUB_ACCOUNTS.SUB_ACC_CODE >= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", cmbAltHesap1);
		}
		else if (!StringUtils.isEmpty(cmbAltHesap2)) {
			strSql.append(" AND SUB_ACCOUNTS.SUB_ACC_CODE <= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", cmbAltHesap2);
		}

		if (!StringUtils.isEmpty(dtBaslamaTarihi) && !StringUtils.isEmpty(dtBitisTarihi)) {
			strSql.append(" AND sec_ru_wp_invs.PROCESS_DATE BETWEEN TO_DATE(?,'YYYYMMDD') AND TO_DATE(?,'YYYYMMDD') ");
			strSql.append(" AND sec_ru_info_wp.RU_END_DATE >= TO_DATE (?, 'YYYYMMDD')  ");
			strSql.append(" AND sec_ru_infos.CAP_INC_DATE <= TO_DATE (?, 'YYYYMMDD')  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtBaslamaTarihi);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtBitisTarihi);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtBaslamaTarihi);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtBitisTarihi);
		}
		else if (!StringUtils.isEmpty(dtBaslamaTarihi)) {
			strSql.append(" AND sec_ru_wp_invs.PROCESS_DATE >= TO_DATE(?,'YYYYMMDD') ");
			strSql.append(" AND sec_ru_info_wp.RU_END_DATE >= TO_DATE (?, 'YYYYMMDD')  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtBaslamaTarihi);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtBaslamaTarihi);
		}
		else if (!StringUtils.isEmpty(dtBitisTarihi)) {
			strSql.append(" AND sec_ru_wp_invs.PROCESS_DATE <= TO_DATE(?,'YYYYMMDD') ");
			strSql.append(" AND sec_ru_infos.CAP_INC_DATE <= TO_DATE (?, 'YYYYMMDD')  ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtBitisTarihi);
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", dtBitisTarihi);
		}

		if (!StringUtils.isEmpty(cmbWpType)) {
			strSql.append(" AND SEC_RU_WP_INVS.PROCESS_TYPE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", cmbWpType);
		}

		strSql.append("AND sec_ru_wp_invs.mbr_id_oid = members.objid");
		strSql.append(" GROUP BY isihr.isin,sec_additional_defs.add_def_code,sec_ru_info_wp.ru_ruchan_isin_mic_oid, ");
		strSql.append(" sec_ru_wp_invs.PROCESS_DATE,sec_ru_info_wp.ru_ratio,sec_ru_info_wp.ru_price,members.mbr_id,is_given.isin,isruchan.isin ");
		strSql.append(" ORDER BY TO_CHAR (sec_ru_wp_invs.PROCESS_DATE, 'YYYYMMDD'),is_given.isin,uye_kodu");

		spOut.put("SQL_STR", strSql.toString());
		return spOut;
	}
}