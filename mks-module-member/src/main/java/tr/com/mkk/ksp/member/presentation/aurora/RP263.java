package tr.com.mkk.ksp.member.presentation.aurora;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.report.orm.ReportField;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ReportDefinitionModel;

@Component(name = MksComponent.Member)
public class RP263 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {
		// Sorgu ekran icin yapiliyorsa bosuna tum kayitlari getirmesin
		// Zip icin isteniyorsa tum kayitlari getirmeli.
		String mbrId = bagIn.get("UYE_KODU").toString();
		String startDate = bagIn.get("TARIH1").toString();
		String endDate = bagIn.get("TARIH2").toString();

		int index = 0;
		SP spOut = new SP();

		String strSql = " SELECT  d.uye_kodu, d.uye_unvani, d.uye_turu, " +
				" d.uye_tipi, d.uye_statusu, d.adres1, d.adres2, d.adres3, " +
				" d.semt_bolge, d.posta_kodu, d.telefon_no, d.faks_no, d.ulke, " +
				" d.il, d.ilce, d.email1, d.email2, d.email3, d.web_sitesi, " +
				" d.guncelleyen_kullanici, " +
				" TO_CHAR (guncelleme_tarihi, 'dd/MM/yyyy hh24:mi:ss') AS guncelleme_tarihi, " +
				" d.send_member, d.taxoffice, " +
				" d.giris_kullanici, " +
				" TO_CHAR (d.giris_tarihi, 'dd/MM/yyyy hh24:mi:ss') AS giris_tarihi " +
				"FROM( " +
				" SELECT " +
				" m.mbr_id AS uye_kodu, m.title AS uye_unvani, mc.mbr_class_desc AS uye_turu, mt.mbr_type_desc AS uye_tipi, " +
				" DECODE (m.mbr_status_code_oid, NULL, '', (SELECT ms.mbr_status_desc FROM member_statuses ms WHERE ms.record_status = 'A' AND ms.objid = m.mbr_status_code_oid)) uye_statusu, "
				+
				" a.address1 AS adres1, a.address2 AS adres2, a.address3 AS adres3, " +
				" a.district AS semt_bolge, a.postal_code AS posta_kodu, " +
				" a.tel AS telefon_no, a.fax AS faks_no, " +
				" c.country_desc AS ulke, " +
				" DECODE (a.country_code, 'TR', (SELECT cts.city_desc FROM cities cts WHERE a.city_id_oid = cts.objid AND record_status = 'A'), a.city_name) il, "
				+
				" NVL2 (a.township,  " +
				" (SELECT county_desc FROM counties cnt, cities c WHERE cnt.record_status = 'A' AND cnt.county_code = a.township AND c.record_status = 'A' AND c.objid = a.city_id_oid AND cnt.city_code_oid = c.objid), '') ilce, "
				+
				" a.email1 AS email1, a.email2 AS email2, a.email3 AS email3, " +
				" a.web_site AS web_sitesi, " +
				" NVL2 (a.approve_msg_id_oid,  " +
				" (SELECT mu.mbr_usercode FROM messages m, mbr_users mu WHERE m.objid = a.approve_msg_id_oid AND m.record_status = 'A' AND mu.record_status = 'A' AND m.sdr_usercode_oid = mu.objid), "
				+
				" (SELECT mu2.mbr_usercode FROM messages m2, mbr_users mu2 WHERE m2.objid = a.entry_msg_id_oid AND m2.record_status = 'A' AND mu2.record_status = 'A' AND m2.sdr_usercode_oid = mu2.objid)) guncelleyen_kullanici, "
				+
				" a.op_date guncelleme_tarihi, " +
				" (SELECT mbr.mbr_id FROM members mbr WHERE mbr.objid = a.send_mbr_id_oid AND mbr.record_status = 'A') AS SEND_MEMBER, a.taxoffice AS TAXOFFICE, "
				+
				" (SELECT mu2.mbr_usercode FROM messages m2, mbr_users mu2 WHERE     m2.objid = a.entry_msg_id_oid AND m2.record_status = 'A' AND mu2.record_status = 'A' AND m2.sdr_usercode_oid = mu2.objid) giris_kullanici, "
				+
				" a.entry_date giris_tarihi " +
				" FROM " +
				" address_logs a, members m, member_classes mc, " +
				" member_types mt, countries c " +
				" WHERE      " +
				" a.mbr_id_oid = m.objid " +
				" AND a.record_status = 'A' " +
				" AND m.record_status = 'A' " +
				" AND mc.record_status = 'A' " +
				" AND mt.record_status = 'A' " +
				" AND c.record_status = 'A' " +
				" AND m.mbr_class_code_oid = mc.objid " +
				" AND m.mbr_type_code_oid = mt.objid " +
				" AND a.country_code = c.country_code " +
				" AND a.country_code = 'TR' " +
				" AND a.address_class = 'I' " +
				" AND a.MBR_ID_OID IS NOT NULL ";

		if (!mbrId.equals("")) {
			strSql += " AND M.MBR_ID = ? ";
			spOut.put("PARAMS", index++, "-1", mbrId);
		}

		if (!startDate.equals("")) {
			strSql += " AND trunc(a.op_date) >= trunc(TO_DATE(?, 'YYYYMMDD')) ";
			spOut.put("PARAMS", index++, "-1", startDate);
		}

		if (!endDate.equals("")) {
			strSql += " AND trunc(a.op_date) <= trunc(TO_DATE(?, 'YYYYMMDD')) ";
			spOut.put("PARAMS", index++, "-1", endDate);
		}

		strSql += " UNION ALL ";
		strSql += " SELECT " +
				" m.mbr_id AS uye_kodu, m.title AS uye_unvani, mc.mbr_class_desc AS uye_turu, mt.mbr_type_desc AS uye_tipi, " +
				" DECODE (m.mbr_status_code_oid, NULL, '', (SELECT ms.mbr_status_desc FROM member_statuses ms WHERE ms.record_status = 'A' AND ms.objid = m.mbr_status_code_oid)) uye_statusu, "
				+
				" a.address1 AS adres1, a.address2 AS adres2, a.address3 AS adres3, " +
				" a.state AS semt_bolge, a.postal_code AS posta_kodu, " +
				" a.tel AS telefon_no, a.fax AS faks_no, " +
				" c.country_desc AS ulke, " +
				" DECODE (a.country_code, 'TR', (SELECT cts.city_desc FROM cities cts WHERE a.city_id_oid = cts.objid AND record_status = 'A'), a.city_name) il, "
				+
				" NVL2 (a.township,  " +
				" (SELECT county_desc FROM counties cnt, cities c WHERE cnt.record_status = 'A' AND cnt.county_code = a.township AND c.record_status = 'A' AND c.objid = a.city_id_oid AND cnt.city_code_oid = c.objid), '') ilce, "
				+
				" a.email1 AS email1, a.email2 AS email2, a.email3 AS email3, " +
				" a.web_site AS web_sitesi, " +
				" NVL2 (a.approve_msg_id_oid, " +
				" (SELECT mu.mbr_usercode FROM messages m, mbr_users mu WHERE m.objid = a.approve_msg_id_oid AND m.record_status = 'A' AND mu.record_status = 'A' AND m.sdr_usercode_oid = mu.objid), "
				+
				" (SELECT mu2.mbr_usercode FROM messages m2, mbr_users mu2 WHERE m2.objid = a.entry_msg_id_oid AND m2.record_status = 'A' AND mu2.record_status = 'A' AND m2.sdr_usercode_oid = mu2.objid)) guncelleyen_kullanici, "
				+
				" a.op_date guncelleme_tarihi,  " +
				" (SELECT mbr.mbr_id FROM members mbr WHERE mbr.objid = a.send_mbr_id_oid AND mbr.record_status = 'A') AS SEND_MEMBER, a.taxoffice AS TAXOFFICE, "
				+
				" (SELECT mu2.mbr_usercode FROM messages m2, mbr_users mu2 WHERE     m2.objid = a.entry_msg_id_oid AND m2.record_status = 'A' AND mu2.record_status = 'A' AND m2.sdr_usercode_oid = mu2.objid) giris_kullanici, "
				+
				" a.entry_date giris_tarihi " +
				" FROM " +
				" address_logs a, members m, member_classes mc, " +
				" member_types mt, countries c " +
				" WHERE      " +
				" a.mbr_id_oid = m.objid " +
				" AND a.record_status = 'A' " +
				" AND m.record_status = 'A' " +
				" AND mc.record_status = 'A' " +
				" AND mt.record_status = 'A' " +
				" AND c.record_status = 'A' " +
				" AND m.mbr_class_code_oid = mc.objid " +
				" AND m.mbr_type_code_oid = mt.objid " +
				" AND a.country_code = c.country_code " +
				" AND a.country_code <> 'TR' " +
				" AND a.address_class = 'I' " +
				" AND a.MBR_ID_OID IS NOT NULL ";

		if (!mbrId.equals("")) {
			strSql += " AND M.MBR_ID = ? ";
			spOut.put("PARAMS", index++, "-1", mbrId);
		}

		if (!startDate.equals("")) {
			strSql += " AND trunc(a.op_date) >= trunc(TO_DATE(?, 'YYYYMMDD')) ";
			spOut.put("PARAMS", index++, "-1", startDate);
		}

		if (!endDate.equals("")) {
			strSql += " AND trunc(a.op_date) <= trunc(TO_DATE(?, 'YYYYMMDD')) ";
			spOut.put("PARAMS", index++, "-1", endDate);
		}

		strSql += " ) d ORDER BY uye_kodu ,d.guncelleme_tarihi asc NULLS FIRST ";

		spOut.put("TARIH1", startDate);
		spOut.put("TARIH2", endDate);

		spOut.put("SQL_STR", strSql);
		return spOut;
	}

	public CSBag createReport(SP sqlSP) throws CSException {
		CSBag bagOut = createReportSp(sqlSP);
		return bagOut;
	}

	public static CSBag createReportSp(SP sqlSP) throws CSException {
		CSBag bagOut = new CSBag();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		String prevRes[];
		try {
			String reportName = sqlSP.get("REPORT_NAME").toString();
			String dataSource = sqlSP.get("DATA_SOURCE").toString();

			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);
			conn = JdbcUtil.getConnection(dataSource);
			pstmt = JdbcUtil.prepareStatement(conn, sqlSP);
			result = pstmt.executeQuery();
			int row = 0;
			prevRes = new String[reportInfo.getReportFields().size()];
			String mbrId = "";
			while (result.next()) {

				if (row > reportInfo.getReportDefinition().getMaxScreenRows() + 5) {
					break;
				}

				if (!StringUtils.equals(mbrId, result.getString("uye_kodu"))) {
					prevRes = new String[reportInfo.getReportFields().size()];
				}

				for (int i = 0; i < reportInfo.getReportFields().size(); i++) {
					ReportField reportField = (ReportField) reportInfo.getReportFields().get(i);
					String fieldValue = getFieldValue(result, reportField.getFieldName());

					if (reportField.getFieldName().toLowerCase().equals("guncelleyen_kullanici")
							|| reportField.getFieldName().toLowerCase().equals("uye_kodu")
							|| reportField.getFieldName().toLowerCase().equals("uye_unvani")
							|| reportField.getFieldName().toLowerCase().equals("uye_turu")
							|| reportField.getFieldName().toLowerCase().equals("uye_tipi")
							|| reportField.getFieldName().toLowerCase().equals("uye_statusu")
							|| reportField.getFieldName().toLowerCase().equals("giris_tarihi")
							|| reportField.getFieldName().toLowerCase().equals("giris_kullanici")
							|| reportField.getFieldName().toLowerCase().equals("guncelleme_tarihi")) {
						bagOut.put("CORE_DATA", row, reportField.getFieldTitle(), fieldValue);
					}
					else if (!StringUtils.equals(prevRes[i], fieldValue)) {
						bagOut.put("CORE_DATA", row, reportField.getFieldTitle(), (StringUtils.isEmpty(fieldValue)) ? "silindi" : fieldValue);
					}
					else {
						bagOut.put("CORE_DATA", row, reportField.getFieldTitle(), "");
					}

					prevRes[i] = fieldValue;
				}
				mbrId = result.getString("uye_kodu");
				row++;
			}

			bagOut.put("REPORT_COUNT", String.valueOf(row));

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		return bagOut;
	}

	/**
	 * SERVICE NAME: ACCOUNT_RP263_CREATE_ZIP_REPORT
	 * 
	 * @param spIn
	 * @throws KSPException
	 * @throws CSException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_RP263_CREATE_ZIP_REPORT)
	public SP createZipForRP263(SP spIn) throws KSPException, CSException {
		SP bagOut = new SP();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		String sqlStr = "";
		String prevRes[];
		try {
			String reportName = spIn.get("REPORT_NAME").toString();
			String dataSource = spIn.get("DATA_SOURCE").toString();

			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);
			conn = JdbcUtil.getConnection(dataSource);
			sqlStr = spIn.existsAndNotEmpty("SQL_STR") ? spIn.getAsString("SQL_STR") : "";
			pstmt = JdbcUtil.prepareStatement(conn, spIn);
			if (CacheUtil.getGeneralParamValue(KSPConstants.MAX_ZIP_QUERY_SIZE_ENABLED, "1").equals("1") &&
			        !spIn.existsKey("IS_ONLINE") && reportInfo.getReportDefinition().getMaxZipQuerySize() != null) {
				pstmt.setMaxRows(reportInfo.getReportDefinition().getMaxZipQuerySize());
			}
			result = pstmt.executeQuery();
			int row = 0;
			prevRes = new String[reportInfo.getReportFields().size()];
			String mbrId = "";
			while (result.next()) {

				if (row > reportInfo.getReportDefinition().getMaxScreenRows() + 5) {
					break;
				}

				if (!StringUtils.equals(mbrId, result.getString("uye_kodu"))) {
					prevRes = new String[reportInfo.getReportFields().size()];
				}

				for (int i = 0; i < reportInfo.getReportFields().size(); i++) {
					ReportField reportField = (ReportField) reportInfo.getReportFields().get(i);
					String fieldValue = getFieldValue(result, reportField.getFieldName());

					if (reportField.getFieldName().toLowerCase().equals("guncelleyen_kullanici")
							|| reportField.getFieldName().toLowerCase().equals("uye_kodu")
							|| reportField.getFieldName().toLowerCase().equals("uye_unvani")
							|| reportField.getFieldName().toLowerCase().equals("uye_turu")
							|| reportField.getFieldName().toLowerCase().equals("uye_tipi")
							|| reportField.getFieldName().toLowerCase().equals("uye_statusu")
							|| reportField.getFieldName().toLowerCase().equals("giris_tarihi")
							|| reportField.getFieldName().toLowerCase().equals("giris_kullanici")
							|| reportField.getFieldName().toLowerCase().equals("guncelleme_tarihi")) {
						bagOut.put("CORE_DATA", row, reportField.getFieldTitle(), fieldValue);
					}
					else if (!StringUtils.equals(prevRes[i], fieldValue)) {
						bagOut.put("CORE_DATA", row, reportField.getFieldTitle(), (StringUtils.isEmpty(fieldValue)) ? "silindi" : fieldValue);
					}
					else {
						bagOut.put("CORE_DATA", row, reportField.getFieldTitle(), "");
					}

					prevRes[i] = fieldValue;
				}
				mbrId = result.getString("uye_kodu");
				row++;
			}

			bagOut.put("REPORT_COUNT", String.valueOf(row));
			bagOut.put("SQL_STR", sqlStr);
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		return bagOut;
	}
}