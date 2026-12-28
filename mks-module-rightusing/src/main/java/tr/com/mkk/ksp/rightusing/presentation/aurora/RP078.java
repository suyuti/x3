/*
 * Created on 19-Feb-2007
 *
 */
package tr.com.mkk.ksp.rightusing.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP078 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws CSException {
		SP spOut = new SP();
		StringBuilder sqlStrBuffer = new StringBuilder();
		sqlStrBuffer.append("/* RP078 Hak kullanımları MKK bildirim raporu - Bedelli*/ " +

		"SELECT uye_kodu, ihracci_isin, ek_tanim, kullanilan_bakiye, kayit_tarihi,islem_tarihi, verilen_isin, bedelli_orani, " +
				"DECODE (islem_turu2, " +
				"'HK24 İhraçcı', 0, " +
				"'HK28', 0, " +
				"yatirilan_tl2 " +
				") AS yatirilan_tl, " +
				"verilen_kiymet_adedi, " +
				"DECODE (islem_turu2, " +
				"'HK24 İhraçcı', 'İhraççı tarafından kullanılan / MKSde nakit işlemi yapılmaz', " +
				"'HK24', 'Yatırım Kuruluşları tarafından kullanılan', " +
				"'HK28', 'İhraççı tarafından onaylanan / MKSde nakit işlemi yapılmaz' " +
				")as islem_turu, tarih " +
				"FROM (SELECT   members.mbr_id AS uye_kodu, isihr.isin AS ihracci_isin, " +
				"sec_additional_defs.add_def_code AS ek_tanim, " +
				"SUM (sec_ru_wp_invs.amount) AS kullanilan_bakiye, " +
				"TO_CHAR (sec_ru_infos.cap_inc_date, " +
				"'DD/MM/YYYY' " +
				") AS kayit_tarihi, " +
				"TO_CHAR (sec_ru_infos.trans_date, " +
				"'DD/MM/YYYY' " +
				") AS islem_tarihi, " +
				"isgiven.isin AS verilen_isin, " +
				"sec_ru_info_wp.ru_ratio AS bedelli_orani, " +
				"SUM " +
				"((CEIL (  sec_ru_info_wp.ru_price * (TRUNC (  NVL (sec_ru_wp_invs.amount, '0')* (sec_ru_info_wp.ru_ratio / 100),3))* 100))/ 100) AS yatirilan_tl2, "
				+
				"SUM(TRUNC (  NVL (sec_ru_wp_invs.amount, '0') * (sec_ru_info_wp.ru_ratio / 100),3)) AS verilen_kiymet_adedi, " +
				"'HK24 İhraçcı' AS islem_turu2, sec_ru_infos.trans_date tarih " +
				"FROM members, " +
				"isins isihr, " +
				"isins_mics imihr, " +
				"sec_additional_defs, " +
				"sec_ru_infos, " +
				"isins isgiven, " +
				"isins_mics imgiven, " +
				"sec_ru_info_wp, " +
				"sec_ru_wp_invs, " +
				"member_classes, " +
				"members members2 " +
				"WHERE members.record_status = 'A' " +
				"AND members2.record_status = 'A' " +
				"AND isihr.record_status = 'A' " +
				"AND imihr.record_status = 'A' " +
				"AND member_classes.record_status = 'A' " +
				"AND sec_additional_defs.record_status = 'A' " +
				"AND sec_ru_infos.record_status = 'A' " +
				"AND isgiven.record_status = 'A' " +
				"AND imgiven.record_status = 'A' " +
				"AND sec_ru_info_wp.record_status = 'A' " +
				"AND sec_ru_wp_invs.record_status = 'A' " +
				"AND sec_ru_wp_invs.mbr_id_oid = members2.objid " +
				"AND members2.mbr_class_code_oid = member_classes.objid " +
				"AND sec_ru_infos.mbr_id_oid = members.objid " +
				"AND sec_ru_infos.isin_mic_oid = imihr.objid " +
				"AND imihr.isin_oid = isihr.objid " +
				"AND sec_ru_info_wp.ru_isin_mic_oid = imgiven.objid " +
				"AND imgiven.isin_oid = isgiven.objid " +
				"AND sec_additional_defs.objid = sec_ru_wp_invs.add_def_code_oid " +
				"AND sec_ru_info_wp.ru_infos_oid = sec_ru_infos.objid " +
				"AND sec_ru_wp_invs.ru_infos_oid = sec_ru_infos.objid " +
				"AND (sec_ru_wp_invs.op_stat in ('ON','KO') AND sec_ru_wp_invs.INST_OID is not null) " +
				"AND sec_ru_wp_invs.process_type = 'HK24' " +
				"AND member_classes.mbr_class_code = 'IH' ");

		if (!"".equals(bagIn.get("ppUye1").toString())) {
			sqlStrBuffer.append("AND (MEMBERS.MBR_ID = ?) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppUye1").toString());
		}
		if (!"".equals(bagIn.get("ppIsin1").toString())) {
			sqlStrBuffer.append("AND ISIHR.ISIN >=? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppIsin1").toString());
		}
		if (!"".equals(bagIn.get("ppIsin2").toString())) {
			sqlStrBuffer.append("AND ISIHR.ISIN <= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppIsin2").toString());
		}
		if (!"".equals(bagIn.get("ppEkTanim").toString())) {
			sqlStrBuffer.append("AND SEC_ADDITIONAL_DEFS.ADD_DEF_CODE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppEkTanim").toString());
		}
		if (!"".equals(bagIn.get("dtBaslamaTarihi").toString())) {
			sqlStrBuffer.append("AND SEC_RU_INFOS.CAP_INC_DATE = TO_DATE(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("dtBaslamaTarihi").toString());
		}
		if (!"".equals(bagIn.get("dtIslemTarihi").toString())) {
			sqlStrBuffer.append("AND SEC_RU_INFOS.TRANS_DATE = TO_DATE(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("dtIslemTarihi").toString());
		}

		sqlStrBuffer.append(
				"GROUP BY members.mbr_id, " +
						"isihr.isin, " +
						"sec_additional_defs.add_def_code, " +
						"sec_ru_infos.cap_inc_date, " +
						"isgiven.isin, " +
						"sec_ru_info_wp.ru_ratio," +
						"sec_ru_infos.trans_date, " +
						"sec_ru_wp_invs.process_type " +
						"UNION ALL " +
						"SELECT   members.mbr_id AS uye_kodu, isihr.isin AS ihracci_isin, " +
						"sec_additional_defs.add_def_code AS ek_tanim, " +
						"SUM (sec_ru_wp_invs.amount) AS kullanilan_bakiye, " +
						"TO_CHAR (sec_ru_infos.cap_inc_date,'DD/MM/YYYY') AS kayit_tarihi, " +
						"TO_CHAR (sec_ru_infos.trans_date,'DD/MM/YYYY') AS islem_tarihi, " +
						"isgiven.isin AS verilen_isin, " +
						"sec_ru_info_wp.ru_ratio AS bedelli_orani, " +
						"SUM(  (CEIL (  sec_ru_info_wp.ru_price* (TRUNC (  NVL (sec_ru_wp_invs.amount, '0')* (sec_ru_info_wp.ru_ratio / 100),3))* 100))/ 100) AS yatirilan_tl2, "
						+
						"SUM(TRUNC (  NVL (sec_ru_wp_invs.amount, '0')* (sec_ru_info_wp.ru_ratio / 100),3)) AS verilen_kiymet_adedi, " +
						"sec_ru_wp_invs.process_type AS islem_turu2, " +
						"sec_ru_infos.trans_date tarih " +
						"FROM members, " +
						"isins isihr, " +
						"isins_mics imihr, " +
						"sec_additional_defs, " +
						"sec_ru_infos, " +
						"isins isgiven, " +
						"isins_mics imgiven, " +
						"sec_ru_info_wp, " +
						"sec_ru_wp_invs, " +
						"member_classes, " +
						"members members2 " +
						"WHERE members.record_status = 'A' " +
						"AND members2.record_status = 'A' " +
						"AND isihr.record_status = 'A' " +
						"AND imihr.record_status = 'A' " +
						"AND member_classes.record_status = 'A' " +
						"AND sec_additional_defs.record_status = 'A' " +
						"AND sec_ru_infos.record_status = 'A' " +
						"AND isgiven.record_status = 'A' " +
						"AND imgiven.record_status = 'A' " +
						"AND sec_ru_info_wp.record_status = 'A' " +
						"AND sec_ru_wp_invs.record_status = 'A' " +
						"AND sec_ru_wp_invs.mbr_id_oid = members2.objid " +
						"AND members2.mbr_class_code_oid = member_classes.objid " +
						"AND sec_ru_infos.mbr_id_oid = members.objid " +
						"AND sec_ru_infos.isin_mic_oid = imihr.objid " +
						"AND imihr.isin_oid = isihr.objid " +
						"AND sec_ru_info_wp.ru_isin_mic_oid = imgiven.objid " +
						"AND imgiven.isin_oid = isgiven.objid " +
						"AND sec_additional_defs.objid = sec_ru_wp_invs.add_def_code_oid " +
						"AND sec_ru_info_wp.ru_infos_oid = sec_ru_infos.objid " +
						"AND sec_ru_wp_invs.ru_infos_oid = sec_ru_infos.objid " +
						"AND (sec_ru_wp_invs.op_stat in ('ON','KO') AND sec_ru_wp_invs.INST_OID is not null) " +
						"AND (   sec_ru_wp_invs.process_type != 'HK24' " +
						"OR member_classes.mbr_class_code != 'IH') ");

		if (!"".equals(bagIn.get("ppUye1").toString())) {
			sqlStrBuffer.append("AND (MEMBERS.MBR_ID = ?) ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppUye1").toString());
		}
		if (!"".equals(bagIn.get("ppIsin1").toString())) {
			sqlStrBuffer.append("AND ISIHR.ISIN >=? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppIsin1").toString());
		}
		if (!"".equals(bagIn.get("ppIsin2").toString())) {
			sqlStrBuffer.append("AND ISIHR.ISIN <= ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppIsin2").toString());
		}
		if (!"".equals(bagIn.get("ppEkTanim").toString())) {
			sqlStrBuffer.append("AND SEC_ADDITIONAL_DEFS.ADD_DEF_CODE = ? ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("ppEkTanim").toString());
		}
		if (!"".equals(bagIn.get("dtBaslamaTarihi").toString())) {
			sqlStrBuffer.append("AND SEC_RU_INFOS.CAP_INC_DATE = TO_DATE(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("dtBaslamaTarihi").toString());
		}
		if (!"".equals(bagIn.get("dtIslemTarihi").toString())) {
			sqlStrBuffer.append("AND SEC_RU_INFOS.TRANS_DATE = TO_DATE(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", spOut.getSize("PARAMS"), "-1", bagIn.get("dtIslemTarihi").toString());
		}

		sqlStrBuffer.append(

		"GROUP BY members.mbr_id, " +
				"isihr.isin, " +
				"sec_additional_defs.add_def_code, " +
				"sec_ru_infos.cap_inc_date, " +
				"isgiven.isin, " +
				"sec_ru_info_wp.ru_ratio, " +
				"sec_ru_infos.trans_date, " +
				"sec_ru_wp_invs.process_type " +
				"ORDER BY tarih, ihracci_isin) ");

		spOut.put("SQL_STR", sqlStrBuffer.toString());
		return spOut;

	}

}
