/*
 * Created on 12.Eki.2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

/**
 * Java class to produce the report SQL for RP180 report.
 * 
 * @author fyalinkilic
 *
 */
public class RP180 extends AbstractReport {
	public SP generateSQLString(CSBag bagIn) throws Exception {

		int index = 0;
		StringBuilder sqlStr = new StringBuilder();
		SP spOut = new SP();

		String userType = CSSession.getSession().getSessionParameter("CORE_USER_TYPE").toString();

		sqlStr.append(" SELECT /* RP180 - Sicil Şifresi Gönderilecek Yatırımcı Adres Raporu  */ ");
		sqlStr.append(" rownum SIRA_NO ,invs.registry_no SICIL_NO,  ");
		sqlStr.append(" DECODE(irpr.CLASS_CODE, 'TLP', 'UYE TALEP','IVR','IVR','SMS','SMS','INV','Yeni Yatırımcı', irpr.CLASS_CODE) OP_STAT, ");

		sqlStr.append(" TRIM (invs.first_name || ' ' || invs.last_name || ' ' || invs.title ) AD_SOYAD_UNVAN, ");
		sqlStr.append(" DECODE(invs.GERCEK_TUZEL, 'F', 'Fon', 'L', 'Tüzel', 'O', 'Diğer', 'R', 'Gerçek', 'T', 'Yatırım Ortaklığı') KIMLIK_TIPI, ");
		sqlStr.append(" DECODE(invs.FOREIGN_FLG, 'D', 'Yerli', 'R', 'Yabancı') UYRUK, ");
		sqlStr.append(" TO_CHAR(irpr.REQ_DATE,'DD/MM/YYYY') TALEP_TARIH, ");

		if (StringUtils.equals(userType, "1") || StringUtils.equals(userType, "X")) {
			sqlStr.append(" DECODE (cities.city_desc,  '', addrss.city_name,  cities.city_desc) IL, ");
			sqlStr.append(" cities.CITY_CODE IL_KODU, ");
			sqlStr.append(" counties.county_desc ILCE, ");
			sqlStr.append(" TRIM (   addrss.address1 || ' ' || addrss.address2 || ' ' || addrss.address3 ) ADRES, ");
			sqlStr.append(" addrss.district  SEMT, ");
			sqlStr.append("   countries.country_desc  ULKE, ");
			sqlStr.append(" addrss.postal_code POSTA_KODU, ");
			sqlStr.append(" addrss.mobile CEP_TEL ");
		}
		else {
			sqlStr.append(" (CASE WHEN (invs.GERCEK_TUZEL = 'R' AND invs.FOREIGN_FLG = 'D') THEN NULL ELSE   DECODE (cities.city_desc,  '', addrss.city_name, cities.city_desc) END ) IL, ");
			sqlStr.append(" (CASE WHEN (invs.GERCEK_TUZEL = 'R' AND invs.FOREIGN_FLG = 'D') THEN NULL ELSE   cities.CITY_CODE END ) IL_KODU, ");
			sqlStr.append(" (CASE WHEN (invs.GERCEK_TUZEL = 'R' AND invs.FOREIGN_FLG = 'D') THEN NULL ELSE   counties.county_desc END ) ILCE, ");
			sqlStr.append(" (CASE WHEN (invs.GERCEK_TUZEL = 'R' AND invs.FOREIGN_FLG = 'D') THEN NULL ELSE   TRIM (   addrss.address1 || ' ' || addrss.address2 || ' ' || addrss.address3 ) END ) ADRES, ");
			sqlStr.append(" (CASE WHEN (invs.GERCEK_TUZEL = 'R' AND invs.FOREIGN_FLG = 'D') THEN NULL ELSE   addrss.district END ) SEMT, ");
			sqlStr.append(" (CASE WHEN (invs.GERCEK_TUZEL = 'R' AND invs.FOREIGN_FLG = 'D') THEN NULL ELSE   countries.country_desc END ) ULKE, ");
			sqlStr.append(" (CASE WHEN (invs.GERCEK_TUZEL = 'R' AND invs.FOREIGN_FLG = 'D') THEN NULL ELSE   addrss.postal_code END ) POSTA_KODU, ");
			sqlStr.append(" (CASE WHEN (invs.GERCEK_TUZEL = 'R' AND invs.FOREIGN_FLG = 'D') THEN NULL ELSE   addrss.mobile END ) CEP_TEL ");
		}

		sqlStr.append("  FROM inv_reg_passwd_req irpr, ");
		sqlStr.append(" addresses addrss, ");
		sqlStr.append(" cities cities, ");
		sqlStr.append(" counties counties, ");
		sqlStr.append(" countries countries, ");
		sqlStr.append(" investors invs, ");
		sqlStr.append(" members  mbr ");
		sqlStr.append(" WHERE ");
		sqlStr.append(" invs.record_status = 'A' ");
		sqlStr.append(" AND irpr.record_status = 'A' ");
		sqlStr.append(" AND addrss.record_status = 'A' ");
		sqlStr.append(" AND mbr.record_status = 'A' ");
		sqlStr.append(" AND counties.record_status(+) = 'A' ");
		sqlStr.append(" AND irpr.registry_no_oid = addrss.registry_no_oid(+) ");
		sqlStr.append(" AND addrss.address_class(+) = 'I' ");
		sqlStr.append(" AND addrss.city_id_oid = cities.objid(+) ");
		sqlStr.append(" AND irpr.mbr_id_oid = mbr.objid ");
		sqlStr.append(" AND addrss.city_id_oid = counties.city_code_oid(+) ");
		sqlStr.append(" AND addrss.township = counties.county_code(+) ");
		sqlStr.append(" AND addrss.country_code = countries.country_code(+) ");
		sqlStr.append(" AND irpr.registry_no_oid = invs.objid ");
		sqlStr.append(" AND irpr.pwd_print_stat = 'H' ");
		sqlStr.append(" AND irpr.pwd_send_stat in ('H','E','M') ");
		sqlStr.append(" AND irpr.op_stat = 'A' ");

		// sicilNo araligi icin arama yap!
		String registryNo1 = bagIn.get("SICIL1").toString();
		String registryNo2 = bagIn.get("SICIL2").toString();
		if (!(StringUtils.isEmpty(registryNo1) || StringUtils.isEmpty(registryNo2))) {
			sqlStr.append("  AND invs.registry_no BETWEEN ? AND ? ");
			spOut.put("PARAMS", index++, "-1", registryNo1);
			spOut.put("PARAMS", index++, "-1", registryNo2);
		}


		if (!StringUtils.isEmpty(bagIn.get("TALEP_TARIH").toString())) {
			sqlStr.append("  AND irpr.REQ_DATE = TO_DATE(?, 'YYYYMMDD') ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("TALEP_TARIH").toString());
		}


		if (!StringUtils.isEmpty(bagIn.get("UYRUK").toString())) {
			sqlStr.append("  AND invs.FOREIGN_FLG = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("UYRUK").toString());
		}
		if (!StringUtils.isEmpty(bagIn.get("KIMLIK_TIPI").toString())) {
			sqlStr.append("  AND invs.GERCEK_TUZEL = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("KIMLIK_TIPI").toString());
		}
		if (!StringUtils.isEmpty(bagIn.get("ULKE").toString())) {
			if (bagIn.get("ULKE").toString().equals("TR")) {
				sqlStr.append("  AND countries.country_code = 'TR' ");
				sqlStr.append("  and countries.RECORD_STATUS ='A' ");
			}
			else
				sqlStr.append("  AND countries.country_code != 'TR' ");
		}
		if (!StringUtils.isEmpty(bagIn.get("ILCE").toString())) {
			sqlStr.append("  AND counties.COUNTY_DESC = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("ILCE").toString());
		}
		if (!StringUtils.isEmpty(bagIn.get("IL").toString())) {
			sqlStr.append("  AND cities.CITY_DESC = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("IL").toString());
		}
		if (!StringUtils.isEmpty(bagIn.get("SEMT").toString())) {
			sqlStr.append("  AND addrss.district = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("SEMT").toString());
		}
		if (!StringUtils.isEmpty(bagIn.get("OP_STAT").toString())) {
			sqlStr.append(" AND irpr.CLASS_CODE =? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("OP_STAT").toString());
		}
		if (bagIn.existsBagKey("IS_TEST_USER") && "1".equals(bagIn.get("IS_TEST_USER").toString())) {
			sqlStr.append(" and MBR.MBR_ID = ? ");
			spOut.put("PARAMS", index++, "-1", bagIn.get("MEMBER_TEST").toString());
		}
		spOut.put("SQL_STR", sqlStr.toString());
		return spOut;
	}
}
