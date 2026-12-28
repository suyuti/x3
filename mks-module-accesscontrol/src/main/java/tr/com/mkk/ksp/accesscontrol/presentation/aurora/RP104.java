package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.GeneralParam;
import tr.com.mkk.ksp.common.report.AbstractReport;
import tr.com.mkk.ksp.common.report.orm.ReportField;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ReportDefinitionModel;

@Component(name = MksComponent.AccessControl)
public class RP104 extends AbstractReport {

	public SP generateSQLString(CSBag bagIn) throws Exception {
		SP spOut = new SP();

		String mbrId = bagIn.get("MBR_ID").toString();
		String mbrUserCode = bagIn.get("MBR_USERCODE").toString();
		String msgType = bagIn.get("MSG_TYPE").toString();
		String msgFunction = bagIn.get("MSG_FUNCTION").toString();
		String reportUser = bagIn.get("REPORT_USER").toString();
		String opStat = bagIn.get("ISLEM_DURUMU").toString();
		String yetkiTuru = bagIn.get("YETKI_TURU").toString();
		String departman = "";
		if (bagIn.existsBagKey("DEPARTMAN"))
			departman = bagIn.get("DEPARTMAN").toString();

		// Kullanici tipi mkk mı kontrol et
		boolean isMkkUserType = false;
		String reportMbrOid = "";
		{
			SP tmp = new SP();
			tmp.put("USER_CODE", reportUser);
			tmp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			tmp = ServiceExecuter.executeInNewTx(tmp);
			isMkkUserType = tmp.existsKey("USER_TYPE") && KSPConstants.MKK_KULLANICISI.equals(tmp.getAsString("USER_TYPE"));
			reportMbrOid = tmp.existsKey("MBR_ID_OID") ? tmp.getAsString("MBR_ID_OID") : "";
		}

		if (opStat.length() > 1) {
			opStat = opStat.substring(0, 1);
		}

		// MKK KULLANICISI OLMAYAN KİŞİLER GENERAL PARAMSDA BELİRTİLEN
		// KURUMLARIN KULLANICILARININ YETKİLERİNİ GÖREMESİNLER
		String[] restrictedMembers = null;
		GeneralParam resParam = CacheUtil.getGeneralParamByKeyCode("ACCESS_MEMBER_ACCESS_CONTROL");

		if (null != resParam) {
			String resMembers = resParam.getKeyValue();
			String pattern = ",";
			restrictedMembers = resMembers.split(pattern);
		}

		StringBuilder strSql = new StringBuilder();
		int index = 0;

		strSql.append("	    SELECT ");
		strSql.append(" ? RAPOR_TARIHI,");
		strSql.append("	           a.uye_kodu UYE_KODU,   ");
		strSql.append("	           a.kullanici_kodu KULLANICI_KODU,	  ");
		strSql.append("	           a.ad AD,	  ");
		strSql.append("	           a.soyad SOYAD,	  ");
		strSql.append("	           DECODE (a.islem_durumu, 'Y', 'AKTİF', 'N', 'PASİF', 'ISLEM YAPAMAZ') ISLEM_DURUMU,	  ");
		if (isMkkUserType && !"".equals(departman))
			strSql.append("	       a.departman SERVIS,	  ");
		strSql.append("	           a.mesaj_kodu MESAJ_KODU,  ");
		strSql.append("	           a.mesaj_yetkileri_aciklamasi MESAJ_YETKILERI_ACIKLAMASI,  ");
		strSql.append("	           a.mesaj_islevi MESAJ_ISLEVI,	  ");
		strSql.append("	           a.mesaj_islevleri_aciklamasi MESAJ_ISLEVLERI_ACIKLAMASI,    ");
		strSql.append("	           TO_DATE(a.yetki_giris_tarihi) YETKI_GIRIS_TARIHI,    ");
		strSql.append("	            a.yetki_bitis_tarihi YETKI_BITIS_TARIHI ");
		strSql.append("	    FROM   (  SELECT   mbrs.mbr_id uye_kodu,	  ");
		strSql.append("	                       mu.mbr_usercode kullanici_kodu,");
		strSql.append("	                       mu.first_name ad,	  ");
		strSql.append("	                       mu.last_name soyad,	  ");
		if (isMkkUserType && !"".equals(departman))
			strSql.append("	                       md.DEPARTMENT_DESC departman,	  ");
		strSql.append("	                       mu.op_stat islem_durumu,	  ");
		strSql.append("	                       mu.op_stat_sub_type islem_durumu_alt_tipi,	  ");
		strSql.append("	                       mt.msg_type mesaj_kodu,	  ");
		strSql.append("	                       mt.msg_type_desc mesaj_yetkileri_aciklamasi,	  ");
		strSql.append("	                       mf.msg_function mesaj_islevi,	  ");
		strSql.append("	                       mf.func_desc mesaj_islevleri_aciklamasi,	  ");
		strSql.append("	                       TO_CHAR (Mua.End_User_Auth_Date, 'DD/MM/YYYY') yetki_bitis_tarihi,	  ");
		strSql.append("	                       mua.auth_date yetki_giris_tarihi  ");
		strSql.append("	                FROM   mbr_users mu,	  ");
		strSql.append("	                       mbr_user_auth mua,	  ");
		strSql.append("	                       msg_types mt,	  ");
		strSql.append("	                       msg_functions mf,	  ");
		strSql.append("	                       members mbrs	,");
		strSql.append(" 	 				mkk_departments md  ");
		strSql.append("	               WHERE mu.record_status = 'A'	  ");
		strSql.append("	                 AND mua.record_status     = 'A'	  ");
		strSql.append("	                 AND mt.record_status      = 'A'	  ");
		strSql.append("	                 AND mbrs.record_status    = 'A'  ");
		strSql.append("	                 AND mua.mbr_usercode_oid = mu.objid  ");
		strSql.append("	                 AND mua.auth_for_mbr_id_oid   = mbrs.objid  ");
		strSql.append("	                 AND mua.msg_function_oid  = mf.objid	  ");
		strSql.append("	                 AND mf.msg_type_oid       = mt.objid  ");
		strSql.append("	  	             AND md.objid(+) = mu.department_oid ");
		strSql.append("	  	             AND md.record_status(+) = 'A' ");

		spOut.put("PARAMS", index++, "-1", MKKDateTimeUtil.formatAsDateTimeSlash());

		if (!"".equals(mbrId)) {
			strSql.append(" AND mbrs.mbr_id = ? ");
			spOut.put("PARAMS", index++, "-1", mbrId);
		}

		if (!isMkkUserType && restrictedMembers != null) {
			for (int i = 0; i < restrictedMembers.length; i++) {
				strSql.append(" AND MU.MBR_USERCODE NOT LIKE ? ");
				spOut.put("PARAMS", index++, "-1", restrictedMembers[i] + "%");
			}
		}

		if (!"".equals(mbrUserCode)) {
			strSql.append(" AND MU.MBR_USERCODE = ? ");
			spOut.put("PARAMS", index++, "-1", mbrUserCode);
		}

		if (!"".equals(opStat)) {
			strSql.append(" AND MU.OP_STAT = ? ");
			spOut.put("PARAMS", index++, "-1", opStat);
		}

		if (!isMkkUserType) {// MKK user degilse
			strSql.append(" AND MU.MBR_ID_OID = ? ");
			spOut.put("PARAMS", index++, "-1", reportMbrOid);
		}

		if (!"".equals(msgType)) {
			strSql.append(" AND MT.MSG_TYPE = ? ");
			spOut.put("PARAMS", index++, "-1", msgType);
		}

		if (!"".equals(msgFunction)) {
			strSql.append(" AND MF.MSG_FUNCTION = ? ");
			spOut.put("PARAMS", index++, "-1", msgFunction);
		}

		if (isMkkUserType && !"".equals(departman)) {
			strSql.append(" AND MU.DEPARTMENT_OID = ? ");
			spOut.put("PARAMS", index++, "-1", departman);
		}

		if (!"".equals(yetkiTuru) && yetkiTuru.equals("SURELI")) {
			strSql.append(" AND MUA.END_USER_AUTH_DATE is not null ");
		}

		if (!"".equals(yetkiTuru) && yetkiTuru.equals("SURESIZ")) {
			strSql.append(" AND MUA.END_USER_AUTH_DATE is null ");
		}

		strSql.append("	  )a WHERE ");
		strSql.append("  NVL (a.islem_durumu_alt_tipi, ' ') <> 'KU' ");
		strSql.append("  ORDER BY ");
		strSql.append("  uye_kodu ASC, ");
		strSql.append("	 kullanici_kodu ASC, ");
		strSql.append("	 mesaj_kodu ASC, ");
		strSql.append("	 mesaj_islevi ASC ");

		spOut.put("SQL_STR", strSql.toString());

		return spOut;
	}

	public CSBag createReport(SP sqlSp) throws CSException {
		CSBag bagOut = new CSBag();
		CSBag reportDataBag = new CSBag();

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		try {

			String reportName = sqlSp.get("REPORT_NAME").toString();
			String dataSource = sqlSp.get("DATA_SOURCE").toString();
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);

			conn = JdbcUtil.getConnection(dataSource);
			pstmt = JdbcUtil.prepareStatement(conn, sqlSp);
			result = pstmt.executeQuery();
			String fieldName = "";

			int rowRp = 0;
			while (result.next()) {
				if (rowRp > reportInfo.getReportDefinition().getMaxScreenRows()) {
					break;
				}
				int sizeReportField = reportInfo.getReportFields().size();
				ReportField reportField = null;
				for (int i = 0; i < sizeReportField; i++) {
					reportField = (ReportField) reportInfo.getReportFields().get(i);
					fieldName = reportField.getFieldName();

					String fieldValue = getFieldValue(result, fieldName);
					bagOut.put("CORE_DATA", rowRp, fieldName, fieldValue);
				}
				rowRp++;
			}

			int newRow = 0;
			int sizeRecordCount = bagOut.getSize("CORE_DATA");
			String yetkiGirisTarihi = "";

			for (int row = 0; row < sizeRecordCount; row++) {
				if (row > reportInfo.getReportDefinition().getMaxScreenRows() + 5) {
					break;
				}

				yetkiGirisTarihi = bagOut.get("CORE_DATA", row, "YETKI_GIRIS_TARIHI").toString();
				yetkiGirisTarihi = new StringBuilder().append(yetkiGirisTarihi.substring(8, 10)).append("/").append(yetkiGirisTarihi.substring(5, 7))
						.append("/").append(yetkiGirisTarihi.substring(0, 4)).toString();

				reportDataBag.put("CORE_DATA", newRow, "RAPOR_TARIHI", bagOut.get("CORE_DATA", row, "RAPOR_TARIHI").toString());
				reportDataBag.put("CORE_DATA", newRow, "UYE_KODU", bagOut.get("CORE_DATA", row, "UYE_KODU"));
				reportDataBag.put("CORE_DATA", newRow, "KULLANICI_KODU", bagOut.get("CORE_DATA", row, "KULLANICI_KODU"));
				reportDataBag.put("CORE_DATA", newRow, "AD", bagOut.get("CORE_DATA", row, "AD"));
				reportDataBag.put("CORE_DATA", newRow, "SOYAD", bagOut.get("CORE_DATA", row, "SOYAD"));
				reportDataBag.put("CORE_DATA", newRow, "ISLEM_DURUMU", bagOut.get("CORE_DATA", row, "ISLEM_DURUMU"));
				reportDataBag.put("CORE_DATA", newRow, "MESAJ_KODU", bagOut.get("CORE_DATA", row, "MESAJ_KODU"));
				reportDataBag.put("CORE_DATA", newRow, "MESAJ_YETKILERI_ACIKLAMASI", bagOut.get("CORE_DATA", row, "MESAJ_YETKILERI_ACIKLAMASI"));
				reportDataBag.put("CORE_DATA", newRow, "MESAJ_ISLEVI", bagOut.get("CORE_DATA", row, "MESAJ_ISLEVI"));
				reportDataBag.put("CORE_DATA", newRow, "MESAJ_ISLEVLERI_ACIKLAMASI", bagOut.get("CORE_DATA", row, "MESAJ_ISLEVLERI_ACIKLAMASI"));
				reportDataBag.put("CORE_DATA", newRow, "YETKI_GIRIS_TARIHI", bagOut.get("CORE_DATA", row, "YETKI_GIRIS_TARIHI").toString());
				reportDataBag.put("CORE_DATA", newRow, "YETKI_BITIS_TARIHI", bagOut.get("CORE_DATA", row, "YETKI_BITIS_TARIHI").toString());

				newRow++;
			}

			reportDataBag.put("REPORT_COUNT", String.valueOf(newRow));

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		return reportDataBag;
	}

	/**
	 * serviceName : SERVICE_RP104_CREATE_ZIP_REPORT
	 * 
	 * @param spIn
	 * @return
	 * @throws CSException
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_RP104_CREATE_ZIP_REPORT)
	public SP createRP104ZipReport(SP spIn) throws CSException {

		SP reportDataBag = new SP();

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		String sqlStr = "";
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
			String fieldName = "";

			int rowRp = 0;
			while (result.next()) {
				if (rowRp > reportInfo.getReportDefinition().getMaxZipRows()) {
					break;
				}
				int sizeReportField = reportInfo.getReportFields().size();
				ReportField reportField = null;
				for (int i = 0; i < sizeReportField; i++) {
					reportField = (ReportField) reportInfo.getReportFields().get(i);
					fieldName = reportField.getFieldName();

					String fieldValue = getFieldValue(result, fieldName);
					spIn.put("CORE_DATA", rowRp, fieldName, fieldValue);
				}
				rowRp++;
			}

			int newRow = 0;
			int sizeRecordCount = spIn.getSize("CORE_DATA");


			for (int row = 0; row < sizeRecordCount; row++) {
				if (row > reportInfo.getReportDefinition().getMaxZipRows() + 5) {
					break;
				}
				reportDataBag.put("CORE_DATA", newRow, "RAPOR_TARIHI", spIn.get("CORE_DATA", row, "RAPOR_TARIHI").toString());
				reportDataBag.put("CORE_DATA", newRow, "UYE_KODU", spIn.get("CORE_DATA", row, "UYE_KODU"));
				reportDataBag.put("CORE_DATA", newRow, "KULLANICI_KODU", spIn.get("CORE_DATA", row, "KULLANICI_KODU"));
				reportDataBag.put("CORE_DATA", newRow, "AD", spIn.get("CORE_DATA", row, "AD"));
				reportDataBag.put("CORE_DATA", newRow, "SOYAD", spIn.get("CORE_DATA", row, "SOYAD"));
				reportDataBag.put("CORE_DATA", newRow, "ISLEM_DURUMU", spIn.get("CORE_DATA", row, "ISLEM_DURUMU"));
				reportDataBag.put("CORE_DATA", newRow, "MESAJ_KODU", spIn.get("CORE_DATA", row, "MESAJ_KODU"));
				reportDataBag.put("CORE_DATA", newRow, "MESAJ_YETKILERI_ACIKLAMASI", spIn.get("CORE_DATA", row, "MESAJ_YETKILERI_ACIKLAMASI"));
				reportDataBag.put("CORE_DATA", newRow, "MESAJ_ISLEVI", spIn.get("CORE_DATA", row, "MESAJ_ISLEVI"));
				reportDataBag.put("CORE_DATA", newRow, "MESAJ_ISLEVLERI_ACIKLAMASI", spIn.get("CORE_DATA", row, "MESAJ_ISLEVLERI_ACIKLAMASI"));
				reportDataBag.put("CORE_DATA", newRow, "YETKI_GIRIS_TARIHI", spIn.get("CORE_DATA", row, "YETKI_GIRIS_TARIHI").toString());
				reportDataBag.put("CORE_DATA", newRow, "YETKI_BITIS_TARIHI", spIn.get("CORE_DATA", row, "YETKI_BITIS_TARIHI").toString());

				newRow++;
			}

			reportDataBag.put("REPORT_COUNT", String.valueOf(newRow));
			reportDataBag.put("SQL_STR", sqlStr);

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		return reportDataBag;
	}

}