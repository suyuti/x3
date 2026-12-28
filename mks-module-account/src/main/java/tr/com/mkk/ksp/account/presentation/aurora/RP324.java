package tr.com.mkk.ksp.account.presentation.aurora;

import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.JointReasonCode;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * 
 * @author merden
 *
 */

public class RP324 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {

		SP sqlSp = new SP();
		int index = 0;
		String temp = null;

		String mbrId = bagIn.get("UYE_KODU").toString();
		String regNo = bagIn.get("SICIL_NO").toString();
		String TCKN_YKN = bagIn.get("TCKN_YKN").toString();
		String VKN = bagIn.get("VKN").toString();
		String reason = bagIn.get("NEDEN").toString();
		String addDate1 = bagIn.get("EKLEME_TARIHI1").toString();
		String addDate2 = bagIn.get("EKLEME_TARIHI2").toString();
		String removeDate1 = bagIn.get("KALDIRMA_TARIHI1").toString();
		String removeDate2 = bagIn.get("KALDIRMA_TARIHI2").toString();
		String declaredRegNo = bagIn.get("BILDIRILEN_SICIL_NO").toString();
		String sicil_degisiklik = bagIn.get("DEGISIKLIK").toString();

		String today = new MKKDateTime(true).toDateString();

		/**
		 * Kullanıcın ilk ve son ekleme tarihini ya da kaldırma tarihlerini yanlış girmesi durumunda ilk ve son tarihler kontrol edilerek yer değiştirilir.
		 */

		if (!StringUtils.isEmpty(addDate2) && addDate1.compareTo(addDate2) > 0) {
			temp = addDate2;
			addDate2 = addDate1;
			addDate1 = temp;
		}

		if (!StringUtils.isEmpty(removeDate2) && removeDate1.compareTo(removeDate2) > 0) {
			temp = removeDate2;
			removeDate2 = removeDate1;
			removeDate1 = temp;
		}

		StringBuilder sqlStr = new StringBuilder();

		sqlStr.append("SELECT b.uye_kodu,b.bildirilen_sicil_no,b.bildirilen_tckn_ykn, ");
		sqlStr.append("b.bildirilen_vkn,b.bildirilen_ad_soyad_unvan,b.ekleme_tarihi, ");
		sqlStr.append("b.kaldirma_tarihi,b.sicil_no,b.tckn_ykn,b.vkn,b.ad_soyad_unvan, ");
		sqlStr.append("b.uyruk,b.sicil_alma_tarihi,b.neden,b.neden_kodu,b.alan_adi, ");
		sqlStr.append("b.eski_deger,b.yeni_deger,b.degisiklik_tarihi,b.degisiklik_zamani FROM ( ");

		if ("evet".equals(sicil_degisiklik)) {

			sqlStr.append("SELECT DISTINCT ");
			sqlStr.append("mbr.mbr_id uye_kodu, ");
			sqlStr.append("a.bildirilen_sicil_no, ");
			sqlStr.append("a.bildirilen_tckn_ykn, ");
			sqlStr.append("a.bildirilen_vkn, ");
			sqlStr.append("a.bildirilen_ad_soyad_unvan, ");
			sqlStr.append("a.ekleme_tarihi, ");
			sqlStr.append("a.kaldirma_tarihi, ");
			sqlStr.append("a.sicil_no, ");
			sqlStr.append("a.tckn_ykn, ");
			sqlStr.append("a.vkn, ");
			sqlStr.append("a.ad_soyad_unvan, ");
			sqlStr.append("a.uyruk, ");
			sqlStr.append("a.sicil_alma_tarihi, ");
			sqlStr.append("rc.reason neden, ");
			sqlStr.append("rc.reason_code neden_kodu, ");
			sqlStr.append("invlfm.VALUE alan_adi, ");
			sqlStr.append("DECODE (invl.updated_field_oid, ");
			sqlStr.append("'FOREIGN_FLAG', ");
			sqlStr.append("DECODE (invl.old_value, 'D', 'Yerli', 'R', 'Yabancı'), ");
			sqlStr.append("invl.old_value ");
			sqlStr.append(") ");
			sqlStr.append("eski_deger, ");
			sqlStr.append("DECODE (invl.updated_field_oid, ");
			sqlStr.append("'FOREIGN_FLAG', ");
			sqlStr.append("DECODE (invl.new_value, 'D', 'Yerli', 'R', 'Yabanci'), ");
			sqlStr.append("invl.new_value ");
			sqlStr.append(") ");
			sqlStr.append("yeni_deger, ");
			sqlStr.append("TO_CHAR (invl.update_date, 'DD/MM/YYYY')|| ' ' ||invl.update_time degisiklik_tarihi, ");
			sqlStr.append("invl.update_time degisiklik_zamani ");
			sqlStr.append("FROM inv_log_field_mappings invlfm, ");
			sqlStr.append("investor_logs invl, ");
			sqlStr.append("(SELECT inv.objid inv_objid, ");
			sqlStr.append("jd.mbr_id_oid jd_mbr_id_oid, ");
			sqlStr.append("jd.reason_code_oid jd_reason_code_oid, ");
			sqlStr.append("jd.registration_date jd_registration_date, ");
			sqlStr.append("jd.process_end_date jd_process_end_date, ");
			sqlStr.append("jd.trans_registry_no bildirilen_sicil_no, ");
			sqlStr.append("jd.tckn bildirilen_tckn_ykn, ");
			sqlStr.append("jd.vkn bildirilen_vkn, ");
			sqlStr.append("(jd.first_name || ' ' || jd.last_name || ' ' || jd.title) ");
			sqlStr.append("bildirilen_ad_soyad_unvan, ");
			sqlStr.append("TO_CHAR (jd.process_start_date, 'DD/MM/YYYY HH24:MI:SS') ekleme_tarihi, ");
			sqlStr.append("TO_CHAR (jd.process_end_date, 'DD/MM/YYYY') kaldirma_tarihi, ");
			sqlStr.append("inv.registry_no sicil_no, ");
			sqlStr.append("inv.mernis tckn_ykn, ");
			sqlStr.append("inv.tax_no vkn, ");
			sqlStr.append("(inv.first_name || ' ' || inv.last_name || ' ' || inv.title) ");
			sqlStr.append("ad_soyad_unvan, ");
			sqlStr.append("DECODE (inv.foreign_flg, 'D', 'Yerli', 'R', 'Yabancı') uyruk, ");
			sqlStr.append("TO_CHAR (jd.registration_date, 'DD/MM/YYYY') sicil_alma_tarihi ");
			sqlStr.append("FROM joint_declarations jd, investors inv  ");
			sqlStr.append("WHERE     jd.registry_no_oid IS NOT NULL ");
			sqlStr.append("AND inv.record_status = 'A' ");

			if (!declaredRegNo.equals("")) {
				sqlStr.append("AND JD.TRANS_REGISTRY_NO = ? ");
				sqlSp.put("PARAMS", index, "-1", declaredRegNo);
				index++;
			}

			if (!regNo.equals("")) {
				sqlStr.append("AND INV.REGISTRY_NO = ? ");
				sqlSp.put("PARAMS", index, "-1", regNo);
				index++;
			}
			if (!TCKN_YKN.equals("")) {
				sqlStr.append("AND jd.TCKN = ? ");
				sqlSp.put("PARAMS", index, "-1", TCKN_YKN);
				index++;
			}

			if (!VKN.equals("")) {
				sqlStr.append("AND jd.VKN = ? ");
				sqlSp.put("PARAMS", index, "-1", VKN);
				index++;
			}
			if (!StringUtils.isEmpty(addDate1) || !StringUtils.isEmpty(addDate2)) {
				sqlStr.append(
						"AND JD.PROCESS_START_DATE BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') +.99999 ");
				sqlSp.put("PARAMS", index++, "-1", addDate1);
				sqlSp.put("PARAMS", index++, "-1", addDate2);
			}

			if (!StringUtils.isEmpty(removeDate1) || !StringUtils.isEmpty(removeDate2)) {
				sqlStr.append(
						"AND JD.PROCESS_END_DATE BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') +.99999 ");
				sqlSp.put("PARAMS", index++, "-1", removeDate1);
				sqlSp.put("PARAMS", index++, "-1", removeDate2);
			}

			sqlStr.append("AND inv.objid = jd.registry_no_oid) a, members mbr, joint_reason_codes rc ");
			sqlStr.append("WHERE a.inv_objid = invl.registry_no_oid ");

			sqlStr.append("AND mbr.record_status = 'A' ");
			sqlStr.append("AND rc.record_status = 'A' ");
			sqlStr.append("AND mbr.objid = a.jd_mbr_id_oid ");
			sqlStr.append("AND rc.objid = a.jd_reason_code_oid ");

			if (!mbrId.equals("")) {
				sqlStr.append("AND mbr.MBR_ID = ? ");
				sqlSp.put("PARAMS", index, "-1", mbrId);
				index++;
			}
			if (!reason.equals("")) {
				sqlStr.append("AND RC.REASON_CODE = ? ");
				sqlSp.put("PARAMS", index, "-1", reason);
				index++;
			}

			sqlStr.append("AND invl.updated_field_oid = invlfm.objid ");
			sqlStr.append("AND invlfm.key_code IN ");
			sqlStr.append("('REGISTRY_NO', ");
			sqlStr.append("'MERNIS', ");
			sqlStr.append("'TAX_NO', ");
			sqlStr.append("'FIRST_NAME', ");
			sqlStr.append("'LAST_NAME', ");
			sqlStr.append("'TITLE', ");
			sqlStr.append("'FOREIGN_FLG') ");
			sqlStr.append("AND invl.record_status = 'A' ");
			sqlStr.append("AND invlfm.record_status = 'A' ");

			sqlStr.append("AND ( (a.jd_process_end_date IS NOT NULL ");
			sqlStr.append("AND ( (a.jd_registration_date IS NULL ");
			sqlStr.append("AND trunc(invl.update_date) <= trunc(a.jd_process_end_date)) ");
			sqlStr.append("OR (a.jd_registration_date IS NOT NULL ");
			sqlStr.append("AND trunc(invl.update_date) BETWEEN trunc(a.jd_registration_date) ");
			sqlStr.append("AND  trunc(a.jd_process_end_date)))) ");
			sqlStr.append("OR (a.jd_process_end_date IS NULL ");
			sqlStr.append("AND ( (a.jd_registration_date IS NULL ");
			sqlStr.append("AND trunc(invl.update_date) <= TO_DATE(?, 'yyyymmdd') ) ");
			sqlStr.append("OR (a.jd_registration_date IS NOT NULL ");
			sqlStr.append("AND trunc(invl.update_date) BETWEEN trunc(a.jd_registration_date) AND TO_DATE(?, 'yyyymmdd') )))) ");

			sqlStr.append("UNION ALL ");

			// today parameter
			sqlSp.put("PARAMS", index++, "-1", today);
			sqlSp.put("PARAMS", index++, "-1", today);
		}

		sqlStr.append("SELECT DISTINCT ");
		sqlStr.append("mbr.mbr_id uye_kodu, ");
		sqlStr.append("a.bildirilen_sicil_no, ");
		sqlStr.append("a.bildirilen_tckn_ykn, ");
		sqlStr.append("a.bildirilen_vkn, ");
		sqlStr.append("a.bildirilen_ad_soyad_unvan, ");
		sqlStr.append("a.ekleme_tarihi, ");
		sqlStr.append("a.kaldirma_tarihi, ");
		sqlStr.append("a.sicil_no, ");
		sqlStr.append("a.tckn_ykn, ");
		sqlStr.append("a.vkn, ");
		sqlStr.append("a.ad_soyad_unvan, ");
		sqlStr.append("a.uyruk, ");
		sqlStr.append("a.sicil_alma_tarihi, ");
		sqlStr.append("rc.reason neden, ");
		sqlStr.append("rc.reason_code neden_kodu, ");
		sqlStr.append("'' alan_adi, ");
		sqlStr.append("'' eski_deger, ");
		sqlStr.append("'' yeni_deger, ");
		sqlStr.append("'' degisiklik_tarihi, ");
		sqlStr.append("'' degisiklik_zamani ");

		sqlStr.append("FROM ");
		if ("evet".equals(sicil_degisiklik)) {
			sqlStr.append("inv_log_field_mappings invlfm, ");
			sqlStr.append("investor_logs invl, ");
		}
		sqlStr.append("(SELECT inv.objid inv_objid, ");
		sqlStr.append("jd.objid jd_objid, ");
		sqlStr.append("jd.mbr_id_oid jd_mbr_id_oid, ");
		sqlStr.append("jd.reason_code_oid jd_reason_code_oid, ");
		sqlStr.append("jd.registration_date jd_registration_date, ");
		sqlStr.append("jd.process_end_date jd_process_end_date, ");
		sqlStr.append("jd.trans_registry_no bildirilen_sicil_no, ");
		sqlStr.append("jd.tckn bildirilen_tckn_ykn, ");
		sqlStr.append("jd.vkn bildirilen_vkn, ");
		sqlStr.append("(jd.first_name || ' ' || jd.last_name || ' ' || jd.title) ");
		sqlStr.append("bildirilen_ad_soyad_unvan, ");
		sqlStr.append("TO_CHAR (jd.process_start_date, 'DD/MM/YYYY HH24:MI:SS') ekleme_tarihi, ");
		sqlStr.append("TO_CHAR (jd.process_end_date, 'DD/MM/YYYY') kaldirma_tarihi, ");
		sqlStr.append("inv.registry_no sicil_no, ");
		sqlStr.append("inv.mernis tckn_ykn, ");
		sqlStr.append("inv.tax_no vkn, ");
		sqlStr.append("(inv.first_name || ' ' || inv.last_name || ' ' || inv.title) ");
		sqlStr.append("ad_soyad_unvan, ");
		sqlStr.append("DECODE (inv.foreign_flg, 'D', 'Yerli', 'R', 'Yabancı') uyruk, ");
		sqlStr.append("TO_CHAR (jd.registration_date, 'DD/MM/YYYY') sicil_alma_tarihi ");
		sqlStr.append("FROM joint_declarations jd, investors inv ");
		sqlStr.append("WHERE     jd.registry_no_oid IS NOT NULL ");
		sqlStr.append("AND inv.record_status = 'A' ");

		if (!declaredRegNo.equals("")) {
			sqlStr.append("AND JD.TRANS_REGISTRY_NO = ? ");
			sqlSp.put("PARAMS", index, "-1", declaredRegNo);
			index++;
		}

		if (!regNo.equals("")) {
			sqlStr.append("AND INV.REGISTRY_NO = ? ");
			sqlSp.put("PARAMS", index, "-1", regNo);
			index++;
		}
		if (!TCKN_YKN.equals("")) {
			sqlStr.append("AND jd.TCKN = ? ");
			sqlSp.put("PARAMS", index, "-1", TCKN_YKN);
			index++;
		}

		if (!VKN.equals("")) {
			sqlStr.append("AND jd.VKN = ? ");
			sqlSp.put("PARAMS", index, "-1", VKN);
			index++;
		}
		if (!StringUtils.isEmpty(addDate1) || !StringUtils.isEmpty(addDate2)) {
			sqlStr.append(
					"AND JD.PROCESS_START_DATE BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') +.99999 ");
			sqlSp.put("PARAMS", index++, "-1", addDate1);
			sqlSp.put("PARAMS", index++, "-1", addDate2);
		}

		if (!StringUtils.isEmpty(removeDate1) || !StringUtils.isEmpty(removeDate2)) {
			sqlStr.append("AND JD.PROCESS_END_DATE BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') +.99999 ");
			sqlSp.put("PARAMS", index++, "-1", removeDate1);
			sqlSp.put("PARAMS", index++, "-1", removeDate2);
		}

		sqlStr.append("AND inv.objid = jd.registry_no_oid) a, members mbr, joint_reason_codes rc ");

		sqlStr.append("WHERE  ");

		sqlStr.append("mbr.record_status = 'A' ");
		sqlStr.append("AND rc.record_status = 'A' ");
		sqlStr.append("AND mbr.objid = a.jd_mbr_id_oid ");
		sqlStr.append("AND rc.objid = a.jd_reason_code_oid ");

		if (!mbrId.equals("")) {
			sqlStr.append("AND mbr.MBR_ID = ? ");
			sqlSp.put("PARAMS", index, "-1", mbrId);
			index++;
		}
		if (!reason.equals("")) {
			sqlStr.append("AND RC.REASON_CODE = ? ");
			sqlSp.put("PARAMS", index, "-1", reason);
			index++;
		}

		if ("evet".equals(sicil_degisiklik)) {

			sqlStr.append("and a.inv_objid = invl.registry_no_oid ");

			sqlStr.append("AND invl.updated_field_oid = invlfm.objid ");
			sqlStr.append("AND invl.record_status = 'A' ");
			sqlStr.append("AND invlfm.record_status = 'A' ");

			sqlStr.append("AND ( invlfm.key_code NOT IN ");
			sqlStr.append("('REGISTRY_NO', ");
			sqlStr.append("'MERNIS', ");
			sqlStr.append("'TAX_NO', ");
			sqlStr.append("'FIRST_NAME', ");
			sqlStr.append("'LAST_NAME', ");
			sqlStr.append("'TITLE', ");
			sqlStr.append("'FOREIGN_FLG') ");

			sqlStr.append("OR ( (a.jd_process_end_date IS NOT NULL ");
			sqlStr.append("AND ( (a.jd_registration_date IS NULL ");
			sqlStr.append("AND trunc(invl.update_date) > trunc(a.jd_process_end_date)) ");
			sqlStr.append("OR (a.jd_registration_date IS NOT NULL ");
			sqlStr.append("AND trunc(invl.update_date) not BETWEEN trunc(a.jd_registration_date) ");
			sqlStr.append("AND  trunc(a.jd_process_end_date)))) ");
			sqlStr.append("OR (a.jd_process_end_date IS NULL ");
			sqlStr.append("AND ( (a.jd_registration_date IS NULL ");
			sqlStr.append("AND trunc(invl.update_date) > TO_DATE(?, 'yyyymmdd') ) ");
			sqlStr.append("OR (a.jd_registration_date IS NOT NULL ");
			sqlStr.append("AND trunc(invl.update_date) not BETWEEN trunc(a.jd_registration_date) AND TO_DATE(?, 'yyyymmdd') )))) ) ");

			// today parameter
			sqlSp.put("PARAMS", index++, "-1", today);
			sqlSp.put("PARAMS", index++, "-1", today);

			// Bir onceki union kumesinde bulunan joint_declerations kayitlarini ele
			sqlStr.append("AND a.jd_objid NOT IN ");
			sqlStr.append("(SELECT DISTINCT a.jd_objid ");
			sqlStr.append("FROM inv_log_field_mappings invlfm, ");
			sqlStr.append("investor_logs invl, ");
			sqlStr.append("(SELECT inv.objid inv_objid, ");
			sqlStr.append("jd.objid jd_objid, ");
			sqlStr.append("jd.mbr_id_oid jd_mbr_id_oid, ");
			sqlStr.append("jd.reason_code_oid jd_reason_code_oid, ");
			sqlStr.append("jd.registration_date jd_registration_date, ");
			sqlStr.append("jd.process_end_date jd_process_end_date ");
			sqlStr.append("FROM joint_declarations jd, investors inv ");
			sqlStr.append("WHERE     jd.registry_no_oid IS NOT NULL ");
			sqlStr.append("AND inv.record_status = 'A' ");

			if (!declaredRegNo.equals("")) {
				sqlStr.append("AND JD.TRANS_REGISTRY_NO = ? ");
				sqlSp.put("PARAMS", index, "-1", declaredRegNo);
				index++;
			}

			if (!regNo.equals("")) {
				sqlStr.append("AND INV.REGISTRY_NO = ? ");
				sqlSp.put("PARAMS", index, "-1", regNo);
				index++;
			}
			if (!TCKN_YKN.equals("")) {
				sqlStr.append("AND jd.TCKN = ? ");
				sqlSp.put("PARAMS", index, "-1", TCKN_YKN);
				index++;
			}

			if (!VKN.equals("")) {
				sqlStr.append("AND jd.VKN = ? ");
				sqlSp.put("PARAMS", index, "-1", VKN);
				index++;
			}
			if (!StringUtils.isEmpty(addDate1) || !StringUtils.isEmpty(addDate2)) {
				sqlStr.append(
						"AND JD.PROCESS_START_DATE BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') +.99999 ");
				sqlSp.put("PARAMS", index++, "-1", addDate1);
				sqlSp.put("PARAMS", index++, "-1", addDate2);
			}

			if (!StringUtils.isEmpty(removeDate1) || !StringUtils.isEmpty(removeDate2)) {
				sqlStr.append(
						"AND JD.PROCESS_END_DATE BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') +.99999 ");
				sqlSp.put("PARAMS", index++, "-1", removeDate1);
				sqlSp.put("PARAMS", index++, "-1", removeDate2);
			}

			sqlStr.append("AND inv.objid = jd.registry_no_oid) a, ");
			sqlStr.append("members mbr, ");
			sqlStr.append("joint_reason_codes rc ");
			sqlStr.append("WHERE     a.inv_objid = invl.registry_no_oid ");
			sqlStr.append("AND mbr.record_status = 'A' ");
			sqlStr.append("AND rc.record_status = 'A' ");
			sqlStr.append("AND mbr.objid = a.jd_mbr_id_oid ");
			sqlStr.append("AND rc.objid = a.jd_reason_code_oid ");

			if (!mbrId.equals("")) {
				sqlStr.append("AND mbr.MBR_ID = ? ");
				sqlSp.put("PARAMS", index, "-1", mbrId);
				index++;
			}
			if (!reason.equals("")) {
				sqlStr.append("AND RC.REASON_CODE = ? ");
				sqlSp.put("PARAMS", index, "-1", reason);
				index++;
			}

			sqlStr.append("AND invl.updated_field_oid = invlfm.objid ");
			sqlStr.append("AND invlfm.key_code IN ");
			sqlStr.append("('REGISTRY_NO', ");
			sqlStr.append("'MERNIS', ");
			sqlStr.append("'TAX_NO', ");
			sqlStr.append("'FIRST_NAME', ");
			sqlStr.append("'LAST_NAME', ");
			sqlStr.append("'TITLE', ");
			sqlStr.append("'FOREIGN_FLG') ");
			sqlStr.append("AND invl.record_status = 'A' ");
			sqlStr.append("AND invlfm.record_status = 'A' ");
			sqlStr.append("AND ( (a.jd_process_end_date IS NOT NULL ");
			sqlStr.append("AND ( (a.jd_registration_date IS NULL ");
			sqlStr.append("AND trunc(invl.update_date) <= ");
			sqlStr.append("trunc(a.jd_process_end_date)) ");
			sqlStr.append("OR (a.jd_registration_date IS NOT NULL ");
			sqlStr.append("AND trunc(invl.update_date) BETWEEN trunc(a.jd_registration_date) ");
			sqlStr.append("AND  trunc(a.jd_process_end_date)))) ");
			sqlStr.append("OR (a.jd_process_end_date IS NULL ");
			sqlStr.append("AND ( (a.jd_registration_date IS NULL ");
			sqlStr.append("AND trunc(invl.update_date) <= TO_DATE(?, 'yyyymmdd') ) ");
			sqlStr.append("OR (a.jd_registration_date IS NOT NULL ");
			sqlStr.append("AND trunc(invl.update_date) BETWEEN trunc(a.jd_registration_date) AND TO_DATE(?, 'yyyymmdd') ))))) ");

			// today parameter
			sqlSp.put("PARAMS", index++, "-1", today);
			sqlSp.put("PARAMS", index++, "-1", today);

			////////////////////////////////////////////////////

		}

		if ("evet".equals(sicil_degisiklik)) {
			sqlStr.append("UNION ALL ");

			sqlStr.append("SELECT DISTINCT ");
			sqlStr.append("mbr.mbr_id uye_kodu, ");
			sqlStr.append("a.bildirilen_sicil_no, ");
			sqlStr.append("a.bildirilen_tckn_ykn, ");
			sqlStr.append("a.bildirilen_vkn, ");
			sqlStr.append("a.bildirilen_ad_soyad_unvan, ");
			sqlStr.append("a.ekleme_tarihi, ");
			sqlStr.append("a.kaldirma_tarihi, ");
			sqlStr.append("a.sicil_no, ");
			sqlStr.append("a.tckn_ykn, ");
			sqlStr.append("a.vkn, ");
			sqlStr.append("a.ad_soyad_unvan, ");
			sqlStr.append("a.uyruk, ");
			sqlStr.append("a.sicil_alma_tarihi, ");
			sqlStr.append("rc.reason neden, ");
			sqlStr.append("rc.reason_code neden_kodu, ");
			sqlStr.append("'' alan_adi, ");
			sqlStr.append("'' eski_deger, ");
			sqlStr.append("'' yeni_deger, ");
			sqlStr.append("'' degisiklik_tarihi, ");
			sqlStr.append("'' degisiklik_zamani ");
			sqlStr.append("FROM (SELECT inv.objid inv_objid, ");
			sqlStr.append("jd.mbr_id_oid jd_mbr_id_oid, ");
			sqlStr.append("jd.reason_code_oid jd_reason_code_oid, ");
			sqlStr.append("jd.trans_registry_no bildirilen_sicil_no, ");
			sqlStr.append("jd.tckn bildirilen_tckn_ykn, ");
			sqlStr.append("jd.vkn bildirilen_vkn, ");
			sqlStr.append("(jd.first_name || ' ' || jd.last_name || ' ' || jd.title) ");
			sqlStr.append("bildirilen_ad_soyad_unvan, ");
			sqlStr.append("TO_CHAR (jd.process_start_date, 'DD/MM/YYYY HH24:MI:SS') ekleme_tarihi, ");
			sqlStr.append("TO_CHAR (jd.process_end_date, 'DD/MM/YYYY') kaldirma_tarihi, ");
			sqlStr.append("inv.registry_no sicil_no, ");
			sqlStr.append("inv.mernis tckn_ykn, ");
			sqlStr.append("inv.tax_no vkn, ");
			sqlStr.append("(inv.first_name || ' ' || inv.last_name || ' ' || inv.title) ");
			sqlStr.append("ad_soyad_unvan, ");
			sqlStr.append("DECODE (inv.foreign_flg, 'D', 'Yerli', 'R', 'Yabancı') uyruk, ");
			sqlStr.append("TO_CHAR (jd.registration_date, 'DD/MM/YYYY') sicil_alma_tarihi ");
			sqlStr.append("FROM joint_declarations jd, investors inv ");
			sqlStr.append("WHERE     jd.registry_no_oid IS NOT NULL ");
			sqlStr.append("AND inv.record_status = 'A' ");
			if (!declaredRegNo.equals("")) {
				sqlStr.append("AND JD.TRANS_REGISTRY_NO = ? ");
				sqlSp.put("PARAMS", index, "-1", declaredRegNo);
				index++;
			}

			if (!regNo.equals("")) {
				sqlStr.append("AND INV.REGISTRY_NO = ? ");
				sqlSp.put("PARAMS", index, "-1", regNo);
				index++;
			}

			if (!TCKN_YKN.equals("")) {
				sqlStr.append("AND jd.TCKN = ? ");
				sqlSp.put("PARAMS", index, "-1", TCKN_YKN);
				index++;
			}
			if (!VKN.equals("")) {
				sqlStr.append("AND jd.VKN = ? ");
				sqlSp.put("PARAMS", index, "-1", VKN);
				index++;
			}
			if (!StringUtils.isEmpty(addDate1) || !StringUtils.isEmpty(addDate2)) {
				sqlStr.append(
						"AND JD.PROCESS_START_DATE BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') +.99999 ");
				sqlSp.put("PARAMS", index++, "-1", addDate1);
				sqlSp.put("PARAMS", index++, "-1", addDate2);
			}

			if (!StringUtils.isEmpty(removeDate1) || !StringUtils.isEmpty(removeDate2)) {
				sqlStr.append(
						"AND JD.PROCESS_END_DATE BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') +.99999 ");
				sqlSp.put("PARAMS", index++, "-1", removeDate1);
				sqlSp.put("PARAMS", index++, "-1", removeDate2);
			}

			sqlStr.append("AND inv.objid = jd.registry_no_oid) a, members mbr, joint_reason_codes rc ");
			sqlStr.append("WHERE NOT EXISTS ");
			sqlStr.append("(SELECT 1 ");
			sqlStr.append("FROM investor_logs invl ");
			sqlStr.append("WHERE a.inv_objid = invl.registry_no_oid ");
			sqlStr.append("AND invl.record_status = 'A') ");

			sqlStr.append("AND mbr.record_status = 'A' ");
			sqlStr.append("AND rc.record_status = 'A' ");
			sqlStr.append("AND mbr.objid = a.jd_mbr_id_oid ");
			sqlStr.append("AND rc.objid = a.jd_reason_code_oid ");

			if (!mbrId.equals("")) {
				sqlStr.append("AND mbr.MBR_ID = ? ");
				sqlSp.put("PARAMS", index, "-1", mbrId);
				index++;
			}
			if (!reason.equals("")) {
				sqlStr.append("AND RC.REASON_CODE = ? ");
				sqlSp.put("PARAMS", index, "-1", reason);
				index++;
			}
		}

		if (regNo.equals("")) {
			sqlStr.append("UNION ALL ");
			sqlStr.append("SELECT DISTINCT ");
			sqlStr.append("mbr.mbr_id uye_kodu, ");
			sqlStr.append("a.bildirilen_sicil_no, ");
			sqlStr.append("a.bildirilen_tckn_ykn, ");
			sqlStr.append("a.bildirilen_vkn, ");
			sqlStr.append("a.bildirilen_ad_soyad_unvan, ");
			sqlStr.append("a.ekleme_tarihi, ");
			sqlStr.append("a.kaldirma_tarihi, ");
			sqlStr.append("a.sicil_no, ");
			sqlStr.append("a.tckn_ykn, ");
			sqlStr.append("a.vkn, ");
			sqlStr.append("a.ad_soyad_unvan, ");
			sqlStr.append("a.uyruk, ");
			sqlStr.append("a.sicil_alma_tarihi, ");
			sqlStr.append("rc.reason neden, ");
			sqlStr.append("rc.reason_code neden_kodu, ");
			sqlStr.append("'' alan_adi, ");
			sqlStr.append("'' eski_deger, ");
			sqlStr.append("'' yeni_deger, ");
			sqlStr.append("'' degisiklik_tarihi, ");
			sqlStr.append("'' degisiklik_zamani ");
			sqlStr.append("FROM (SELECT jd.mbr_id_oid jd_mbr_id_oid, ");
			sqlStr.append("jd.reason_code_oid jd_reason_code_oid, ");
			sqlStr.append("jd.trans_registry_no bildirilen_sicil_no, ");
			sqlStr.append("jd.tckn bildirilen_tckn_ykn, ");
			sqlStr.append("jd.vkn bildirilen_vkn, ");
			sqlStr.append("(jd.first_name || ' ' || jd.last_name || ' ' || jd.title) ");
			sqlStr.append("bildirilen_ad_soyad_unvan, ");
			sqlStr.append("TO_CHAR (jd.process_start_date, 'DD/MM/YYYY HH24:MI:SS') ekleme_tarihi, ");
			sqlStr.append("TO_CHAR (jd.process_end_date, 'DD/MM/YYYY') kaldirma_tarihi, ");
			sqlStr.append("TO_NUMBER ('') sicil_no, ");
			sqlStr.append("TO_NUMBER ('') tckn_ykn, ");
			sqlStr.append("'' vkn, ");
			sqlStr.append("'' ad_soyad_unvan, ");
			sqlStr.append("'' uyruk, ");
			sqlStr.append("TO_CHAR (jd.registration_date, 'DD/MM/YYYY') sicil_alma_tarihi ");
			sqlStr.append("FROM joint_declarations jd ");
			sqlStr.append("WHERE jd.registry_no_oid IS NULL ");
			if (!declaredRegNo.equals("")) {
				sqlStr.append("AND JD.TRANS_REGISTRY_NO = ? ");
				sqlSp.put("PARAMS", index, "-1", declaredRegNo);
				index++;
			}
			if (!TCKN_YKN.equals("")) {
				sqlStr.append("AND jd.TCKN = ? ");
				sqlSp.put("PARAMS", index, "-1", TCKN_YKN);
				index++;
			}
			if (!VKN.equals("")) {
				sqlStr.append("AND jd.VKN = ? ");
				sqlSp.put("PARAMS", index, "-1", VKN);
				index++;
			}
			if (!StringUtils.isEmpty(addDate1) || !StringUtils.isEmpty(addDate2)) {
				sqlStr.append(
						"AND JD.PROCESS_START_DATE BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') +.99999 ");
				sqlSp.put("PARAMS", index++, "-1", addDate1);
				sqlSp.put("PARAMS", index++, "-1", addDate2);
			}

			if (!StringUtils.isEmpty(removeDate1) || !StringUtils.isEmpty(removeDate2)) {
				sqlStr.append(
						"AND JD.PROCESS_END_DATE BETWEEN TO_DATE(NVL(?,'00010101'),'YYYYMMDD') AND TO_DATE(NVL(?,'99991231'),'YYYYMMDD') +.99999 ");
				sqlSp.put("PARAMS", index++, "-1", removeDate1);
				sqlSp.put("PARAMS", index++, "-1", removeDate2);
			}
			sqlStr.append(") a, members mbr, joint_reason_codes rc ");

			sqlStr.append("where mbr.record_status = 'A' ");
			sqlStr.append("AND rc.record_status = 'A' ");
			sqlStr.append("AND mbr.objid = a.jd_mbr_id_oid ");
			sqlStr.append("AND rc.objid = a.jd_reason_code_oid ");

			if (!mbrId.equals("")) {
				sqlStr.append("AND mbr.MBR_ID = ? ");
				sqlSp.put("PARAMS", index, "-1", mbrId);
				index++;
			}
			if (!reason.equals("")) {
				sqlStr.append("AND RC.REASON_CODE = ? ");
				sqlSp.put("PARAMS", index, "-1", reason);
				index++;
			}
		}

		sqlStr.append(") b ");

		sqlStr.append("ORDER BY 1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,19,20 ");

		sqlSp.put("SQL_STR", sqlStr.toString());
		return sqlSp;

	}

	// MKK_ACCOUNT_REASON_CODES
	@AuroraService(serviceName = AuroraServiceEnum.MKK_ACCOUNT_REASON_CODES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_ACCOUNT_REASON_CODES)
 public static CSBag getReasonCodes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select rc from JointReasonCode rc");

			it = query.list().iterator();
			int i = 0;
			while (it.hasNext()) {
				JointReasonCode rc = (JointReasonCode) it.next();
				outBag.put("LIST", i, 0, rc.getReasonCode());
				outBag.put("LIST", i, 1, rc.getReason());
				i++;
				HibernateUtil.evict(rc);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		finally {

		}
		return outBag;
	}
}
