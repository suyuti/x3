package tr.com.mkk.ksp.account.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.base.SP;

public class RP027 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {
		// Sorgu ekran icin yapiliyorsa bosuna tum kayitlari getirmesin
		// Zip icin isteniyorsa tuım kayitlari getirmeli.

		String mbrId = bagIn.get("MBR_ID").toString();
		String mbrClassCode = bagIn.get("MBR_CLASS_CODE").toString();
		String mbrStatusCode = bagIn.get("MBR_STATUS_CODE").toString();
		String mbrStatusDescSubDesc = bagIn.get("MBR_STATUS_DESC_SUBDESC").toString();
		String mbrTypeCode = bagIn.get("MBR_TYPE_CODE").toString();
		String addrCountryCode = bagIn.get("COUNTRY_CODE").toString();
		String islemDurumu = bagIn.get("ISLEM_DURUMU").toString();

		// MKK tum uyeleri sorgulayabilir, digerleri sadece kendi uyelerini
		checkReportMember(mbrId);

		int index = 0;
		SP spOut = new SP();

		boolean mbrStatusSelected = !StringUtils.isEmpty(mbrStatusCode);
		boolean mbrStatusDescSubDescSelected = !StringUtils.isEmpty(mbrStatusDescSubDesc);

		StringBuilder strSql = new StringBuilder();

		strSql.append("SELECT DISTINCT /* RP027 Üye adres raporu */ mbr.mbr_id uyekodu, mbr.title uyeunvan, ");
		strSql.append("mt.mbr_type_desc uyetipi, mc.mbr_class_desc uyeturu, ");
		strSql.append("DECODE (mbr.mbr_status_code_oid, NULL, '', ");
		strSql.append("(SELECT ms.mbr_status_desc ");
		strSql.append("FROM member_statuses ms ");
		strSql.append("WHERE ms.record_status = 'A' AND ms.objid = mbr.mbr_status_code_oid) ");
		strSql.append(") uyestatusu, ");
		strSql.append("DECODE (mbr.MBR_STATUSES_DESC_CODE_OID, NULL, '', ");
		strSql.append("(SELECT msd.MEMBER_STATUSES_DESC ");
		strSql.append("FROM MEMBER_STATUSES_DESC msd ");
		strSql.append("WHERE msd.record_status = 'A' AND msd.objid = mbr.MBR_STATUSES_DESC_CODE_OID) ");
		strSql.append(") UYE_STATU_ACIKLAMASI, ");
		strSql.append("mbr.trd_reg_office tic_sic_memurlugu, ");
		strSql.append("TO_CHAR (mbr.trd_reg_date, 'dd/mm/yyyy') tic_sic_kayit_tarihi, ");
		strSql.append("mbr.trd_reg_no tic_sic_no, ");
		strSql.append("(SELECT (CASE ");
		strSql.append("                 WHEN EXISTS ");
		strSql.append("                          (SELECT 1 ");
		strSql.append("                            FROM TAX_OFFICES A ");
		strSql.append("                           WHERE A.TAX_OFF_CODE = MBR.TAXOFFICE) ");
		strSql.append("                  THEN ");
		strSql.append("                    (SELECT TAX_OFF_DESC ");
		strSql.append("                      FROM TAX_OFFICES B ");
		strSql.append("                       WHERE B.TAX_OFF_CODE = MBR.TAXOFFICE ");
		strSql.append("                       and B.SOURCE='G' and B.RECORD_STATUS='A' and rownum = 1) ");
		strSql.append("                 ELSE ");
		strSql.append("                   MBR.TAXOFFICE ");
		strSql.append("              END)  TAXOFFICE from dual)  vergi_dairesi, ");
		strSql.append("mbr.tax_no vergi_kimlik_no, ");
		strSql.append("DECODE (mbr.send_member, NULL, '', ");
		strSql.append("(SELECT mbr1.mbr_id ");
		strSql.append("FROM members mbr1 ");
		strSql.append("WHERE mbr1.objid = mbr.send_member AND mbr.record_status = 'A') ");
		strSql.append(") dekont_gonderim_yeri, ");
		strSql.append("adrs.ward mahalle, adrs.address1 adres1, adrs.address2 adres2, ");
		strSql.append("adrs.address3 adres3, adrs.district semt, adrs.postal_code postakodu, ");
		strSql.append("NVL2 (adrs.township, ");
		strSql.append("(SELECT county_desc ");
		strSql.append("FROM counties cnt, cities c ");
		strSql.append("WHERE cnt.record_status = 'A' ");
		strSql.append("AND cnt.county_code = adrs.township ");
		strSql.append("AND c.record_status = 'A' ");
		strSql.append("AND c.objid = adrs.city_id_oid ");
		strSql.append("AND cnt.city_code_oid = c.objid), '' ) ilce, ");
		strSql.append(" DECODE (adrs.country_code, 'TR', ");
		strSql.append("(SELECT cts.city_desc ");
		strSql.append("FROM cities cts ");
		strSql.append("WHERE adrs.city_id_oid = cts.objid ");
		strSql.append("AND record_status = 'A'), ");
		strSql.append("adrs.city_name ) il, ");
		strSql.append("(   SELECT   listagg (bic_code, '/')  ");
		strSql.append("WITHIN GROUP  ");
		strSql.append("(ORDER BY bic_code) bic_codes ");
		strSql.append("FROM MBR_BIC_CODES mbc ");
		strSql.append("WHERE     mbr.objid = mbc.mbr_id_oid ");
		strSql.append("AND mbc.cb_flag = 'C' ");
		strSql.append("AND mbc.record_status = 'A' ");
		strSql.append("GROUP BY  ");
		strSql.append("mbr_id_oid  ) ");
		strSql.append("OPERASYONEL_BIC, ");
		strSql.append("(   SELECT   listagg (bic_code, '/')  ");
		strSql.append("WITHIN GROUP  ");
		strSql.append("(ORDER BY bic_code) bic_codes ");
		strSql.append("FROM MBR_BIC_CODES mbc ");
		strSql.append("WHERE     mbr.objid = mbc.mbr_id_oid ");
		strSql.append("AND mbc.cb_flag = 'B' ");
		strSql.append("AND mbc.record_status = 'A' ");
		strSql.append("GROUP BY  ");
		strSql.append("mbr_id_oid  ) ");
		strSql.append("UYE_BIC, ");
		strSql.append("cntrs.country_desc ulke, adrs.tel tel, adrs.fax fax, ");
		strSql.append("adrs.email1 email1, adrs.email2 email2, adrs.email3 email3, ");
		strSql.append("adrs.web_site web, ");
		strSql.append("DECODE(mbr.mbr_op_stat, 'N', 'İşleme Açık', 'M', 'İşleme Kapalı') islem_durumu, ");
		strSql.append("mbr.mersis mersis_kodu ");
		strSql.append("FROM ");
		strSql.append("members mbr, member_classes mc, member_types mt, ");
		strSql.append("mbr_types_classes mtc, addresses adrs, countries cntrs ");

		if (mbrStatusSelected)
			strSql.append(",member_statuses ms ");

		if (mbrStatusDescSubDescSelected)
			strSql.append(",MEMBER_STATUSES_DESC msd ");

		strSql.append("WHERE mbr.record_status = 'A' ");
		strSql.append("AND mc.record_status = 'A' ");
		strSql.append("AND mt.record_status = 'A' ");
		strSql.append("AND mtc.record_status = 'A' ");
		strSql.append("AND adrs.record_status = 'A' ");
		strSql.append("AND cntrs.record_status = 'A' ");
		strSql.append("AND mbr.mbr_class_code_oid = mc.objid ");
		strSql.append("AND mbr.mbr_type_code_oid = mt.objid ");
		strSql.append("AND mtc.mbr_class_code_oid = mc.objid ");
		strSql.append("AND mtc.mbr_type_code_oid = mt.objid ");
		strSql.append("AND adrs.mbr_id_oid = mbr.objid ");
		strSql.append("AND adrs.country_code = cntrs.country_code ");
		strSql.append("AND adrs.address_class = 'I' ");
		strSql.append("AND adrs.country_code = 'TR' ");
		strSql.append("AND adrs.MBR_ID_OID is not null ");

		if (mbrStatusSelected)
			strSql.append("AND mbr.mbr_status_code_oid = ms.objid ");

		if (mbrStatusDescSubDescSelected)
			strSql.append("AND mbr.MBR_STATUSES_DESC_CODE_OID = msd.objid ");

		if (!mbrId.equals("")) {
			strSql.append("AND MBR.MBR_ID = ? ");
			spOut.put("PARAMS", index++, "-1", mbrId);
		}
		if (!mbrClassCode.equals("")) {
			strSql.append("AND MC.MBR_CLASS_CODE LIKE ? ");
			spOut.put("PARAMS", index++, "-1", mbrClassCode + '%');
		}
		if (!mbrTypeCode.equals("")) {
			strSql.append("AND MT.MBR_TYPE_CODE LIKE ? ");
			spOut.put("PARAMS", index++, "-1", mbrTypeCode + '%');
		}
		if (!mbrStatusCode.equals("")) {
			strSql.append("AND MS.MBR_STATUS_CODE = ? ");
			strSql.append("AND ms.record_status = 'A' ");
			spOut.put("PARAMS", index++, "-1", mbrStatusCode);
		}
		if (!mbrStatusDescSubDesc.equals("")) {
			strSql.append("AND msd.objid = ? ");
			strSql.append("AND msd.record_status = 'A' ");
			spOut.put("PARAMS", index++, "-1", mbrStatusDescSubDesc);
		}
		if (!addrCountryCode.equals("")) {
			strSql.append("AND ADRS.COUNTRY_CODE LIKE ? ");
			spOut.put("PARAMS", index++, "-1", addrCountryCode + '%');
		}
		if (!islemDurumu.equals("")) {
			strSql.append("AND MBR.MBR_OP_STAT = ? ");
			spOut.put("PARAMS", index++, "-1", islemDurumu);
		}
		strSql.append("UNION ALL ");
		strSql.append("SELECT DISTINCT mbr.mbr_id uyekodu, mbr.title uyeunvan, ");
		strSql.append("mt.mbr_type_desc uyetipi, mc.mbr_class_desc uyeturu, ");
		strSql.append("DECODE (mbr.mbr_status_code_oid, NULL, '', ");
		strSql.append("(SELECT ms.mbr_status_desc ");
		strSql.append("FROM member_statuses ms ");
		strSql.append("WHERE ms.record_status = 'A' ");
		strSql.append("AND ms.objid = mbr.mbr_status_code_oid) ");
		strSql.append(") uyestatusu, ");
		strSql.append("DECODE (mbr.MBR_STATUSES_DESC_CODE_OID, NULL, '', ");
		strSql.append("(SELECT msd.MEMBER_STATUSES_DESC ");
		strSql.append("FROM MEMBER_STATUSES_DESC msd ");
		strSql.append("WHERE msd.record_status = 'A' AND msd.objid = mbr.MBR_STATUSES_DESC_CODE_OID) ");
		strSql.append(") UYE_STATU_ACIKLAMASI, ");
		strSql.append("mbr.trd_reg_office tic_sic_memurlugu, ");
		strSql.append("TO_CHAR (mbr.trd_reg_date, 'dd/mm/yyyy') tic_sic_kayit_tarihi, ");
		strSql.append("mbr.trd_reg_no tic_sic_no, ");
		strSql.append("(SELECT (CASE ");
		strSql.append("                 WHEN EXISTS ");
		strSql.append("                          (SELECT 1 ");
		strSql.append("                            FROM TAX_OFFICES A ");
		strSql.append("                           WHERE A.TAX_OFF_CODE = MBR.TAXOFFICE) ");
		strSql.append("                  THEN ");
		strSql.append("                    (SELECT TAX_OFF_DESC ");
		strSql.append("                      FROM TAX_OFFICES B ");
		strSql.append("                       WHERE B.TAX_OFF_CODE = MBR.TAXOFFICE ");
		strSql.append("                       and B.SOURCE='G' and B.RECORD_STATUS='A' and rownum = 1) ");
		strSql.append("                 ELSE ");
		strSql.append("                   MBR.TAXOFFICE ");
		strSql.append("              END)  TAXOFFICE from dual)  vergi_dairesi, ");
		strSql.append("mbr.tax_no vergi_kimlik_no, ");
		strSql.append("DECODE (mbr.send_member, ");
		strSql.append("NULL, '', ");
		strSql.append("(SELECT mbr1.mbr_id ");
		strSql.append("FROM members mbr1 ");
		strSql.append("WHERE mbr1.objid = mbr.send_member AND mbr.record_status = 'A') ");
		strSql.append(") dekont_gonderim_yeri, ");
		strSql.append("'' mahalle, adrs.address1 adres1, adrs.address2 adres2, ");
		strSql.append("adrs.address3 adres3, adrs.state semt, ");
		strSql.append("adrs.postal_code postakodu, '' ilce, adrs.city_name il, ");
		strSql.append("(   SELECT   listagg (bic_code, '/')  ");
		strSql.append("WITHIN GROUP  ");
		strSql.append("(ORDER BY bic_code) bic_codes ");
		strSql.append("FROM MBR_BIC_CODES mbc ");
		strSql.append("WHERE     mbr.objid = mbc.mbr_id_oid ");
		strSql.append("AND mbc.cb_flag = 'C' ");
		strSql.append("AND mbc.record_status = 'A' ");
		strSql.append("GROUP BY  ");
		strSql.append("mbr_id_oid  ) ");
		strSql.append("OPERASYONEL_BIC, ");
		strSql.append("(   SELECT   listagg (bic_code, '/')  ");
		strSql.append("WITHIN GROUP  ");
		strSql.append("(ORDER BY bic_code) bic_codes ");
		strSql.append("FROM MBR_BIC_CODES mbc ");
		strSql.append("WHERE     mbr.objid = mbc.mbr_id_oid ");
		strSql.append("AND mbc.cb_flag = 'B' ");
		strSql.append("AND mbc.record_status = 'A' ");
		strSql.append("GROUP BY  ");
		strSql.append("mbr_id_oid  ) ");
		strSql.append("UYE_BIC, ");
		strSql.append("cntrs.country_desc ulke, adrs.tel tel, adrs.fax fax, ");
		strSql.append("adrs.email1 email1, adrs.email2 email2, adrs.email3 email3, ");
		strSql.append("adrs.web_site web, ");
		strSql.append("DECODE(mbr.mbr_op_stat, 'N', 'İşleme Açık', 'M', 'İşleme Kapalı') islem_durumu, ");
		strSql.append("mbr.mersis mersis_kodu ");
		strSql.append("FROM ");
		strSql.append("members mbr, member_classes mc, member_types mt, ");
		strSql.append("mbr_types_classes mtc, addresses adrs, countries cntrs ");

		if (mbrStatusSelected)
			strSql.append(",member_statuses ms ");

		if (mbrStatusDescSubDescSelected)
			strSql.append(",MEMBER_STATUSES_DESC msd ");

		strSql.append("WHERE adrs.mbr_id_oid = mbr.objid ");
		strSql.append("AND mbr.record_status = 'A' ");
		strSql.append("AND mc.record_status = 'A' ");
		strSql.append("AND mt.record_status = 'A' ");
		strSql.append("AND mtc.record_status = 'A' ");
		strSql.append("AND adrs.record_status = 'A' ");
		strSql.append("AND cntrs.record_status = 'A' ");
		strSql.append("AND mbr.mbr_class_code_oid = mc.objid ");
		strSql.append("AND adrs.country_code = cntrs.country_code ");
		strSql.append("AND mbr.mbr_type_code_oid = mt.objid ");
		strSql.append("AND adrs.country_code <> 'TR' ");
		strSql.append("AND adrs.MBR_ID_OID is not null ");

		if (mbrStatusSelected)
			strSql.append("AND mbr.mbr_status_code_oid = ms.objid ");

		if (mbrStatusDescSubDescSelected)
			strSql.append("AND mbr.MBR_STATUSES_DESC_CODE_OID = msd.objid ");

		if (!mbrId.equals("")) {
			strSql.append("AND MBR.MBR_ID =? ");
			spOut.put("PARAMS", index++, "-1", mbrId);
		}
		if (!mbrClassCode.equals("")) {
			strSql.append("AND MC.MBR_CLASS_CODE LIKE ? ");
			spOut.put("PARAMS", index++, "-1", mbrClassCode + '%');
		}
		if (!mbrTypeCode.equals("")) {
			strSql.append("AND MT.MBR_TYPE_CODE LIKE ? ");
			spOut.put("PARAMS", index++, "-1", mbrTypeCode + '%');
		}

		if (!addrCountryCode.equals("")) {
			strSql.append("AND ADRS.COUNTRY_CODE LIKE ? ");
			spOut.put("PARAMS", index++, "-1", addrCountryCode + '%');
		}

		if (!mbrStatusCode.equals("")) {
			strSql.append("AND MS.MBR_STATUS_CODE = ? ");
			strSql.append("AND ms.record_status = 'A' ");
			spOut.put("PARAMS", index++, "-1", mbrStatusCode);
		}
		if (!mbrStatusDescSubDesc.equals("")) {
			strSql.append("AND msd.objid = ? ");
			strSql.append("AND msd.record_status = 'A' ");
			spOut.put("PARAMS", index++, "-1", mbrStatusDescSubDesc);
		}
		if (!islemDurumu.equals("")) {
			strSql.append("AND MBR.MBR_OP_STAT = ? ");
			spOut.put("PARAMS", index++, "-1", islemDurumu);
		}
		strSql.append(" ORDER BY uyekodu ASC");
		spOut.put("SQL_STR", strSql.toString());

		return spOut;
	}
}
