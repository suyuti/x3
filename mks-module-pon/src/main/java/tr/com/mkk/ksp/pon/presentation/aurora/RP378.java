package tr.com.mkk.ksp.pon.presentation.aurora;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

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
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Pon)
public class RP378 extends AbstractReport {
	private static String FIELD_YATIRIMCI_TIPI = "YATIRIMCI_TIPI";

	public SP generateSQLString(CSBag inBag) throws Exception {

		SP sqlSp = new SP();
		int index = 0;

		StringBuilder sqlStr = new StringBuilder("");

		sqlStr.append("	SELECT mbr.MBR_ID UYE_KODU,	 ");
		sqlStr.append("	       mbr.TITLE UYE_UNVANI,	 ");
		sqlStr.append("	       prdf.PROMOTION_REFERENCE REFERANS_NUMARASI,	 ");
		sqlStr.append("	       i.ISIN ISIN,	 ");
		sqlStr.append("	       DECODE (prdf.PUBOFF_TYPE, 'T', 'Borsa Dışında Talep Toplama', 'S', 'Borsada Satış' ) HALKA_ARZ_TIPI,	 ");
		sqlStr.append("	       DECODE (prdf.PROMOTION_TYPE,  'B', 'Bonus Ödeme', 'I', 'Geri İade' ) PROMOSYON_TIPI, ");
		sqlStr.append("	       to_char(prdf.BONUS_DATE, 'DD/MM/YYYY') BONUS_ODEME_TARIHI,	 ");
		sqlStr.append("	       prdf.BONUS_RATIO BONUS_DAGITIM_ORANI,	 ");
		sqlStr.append("	       to_char(prdf.REQUEST_START_DATE, 'DD/MM/YYYY') GO_BASVURU_BASLANGIC_TARIHI,	 ");
		sqlStr.append("	       to_char(prdf.REQUEST_END_DATE, 'DD/MM/YYYY') GO_BASVURU_BITIS_TARIHI,	 ");
		sqlStr.append("	       to_char(prdf.HOLD_START_DATE, 'DD/MM/YYYY') ELDE_TUTMA_BASLANGIC_TARIHI,	 ");
		sqlStr.append("	       to_char(prdf.HOLD_END_DATE, 'DD/MM/YYYY') ELDE_TUTMA_BITIS_TARIHI,	 ");
		sqlStr.append("	       prdf.PROMOTION_INV_TYPES YATIRIMCI_TIPI,	 ");
		sqlStr.append("	       prdf.PRO_DESC ACIKLAMA	 ");
		sqlStr.append("	  FROM PROMOTION_DEFS prdf,	 ");
		sqlStr.append("	       MEMBERS mbr,	 ");
		sqlStr.append("	       ISINS i,	 ");
		sqlStr.append("	       ISINS_MICS im ");
		sqlStr.append("	 WHERE   prdf.RECORD_STATUS = 'A'	 ");
		sqlStr.append("	       AND mbr.RECORD_STATUS = 'A'	 ");
		sqlStr.append("	       AND i.RECORD_STATUS = 'A'	 ");
		sqlStr.append("	       AND im.RECORD_STATUS = 'A'	 ");
		sqlStr.append("	       AND im.OBJID = prdf.ISIN_MIC_OID ");
		sqlStr.append("		   AND im.ISIN_OID = i.OBJID ");
		sqlStr.append("	       AND mbr.OBJID = prdf.ISSUER_MBR_ID_OID ");
		sqlStr.append("	       AND prdf.OP_STAT = ? ");

		sqlSp.put("PARAMS", index, "-1", "KO");
		index++;

		if (inBag.existsBagKey("IHRACCI_UYE") && !inBag.get("IHRACCI_UYE").toString().equals("")) {
			sqlStr.append("AND mbr.MBR_ID = ? ");
			sqlSp.put("PARAMS", index, "-1", inBag.get("IHRACCI_UYE").toString());
			index++;
		}

		if (inBag.get("REFERANS_NUMARASI").toString().length() > 0) {
			sqlStr.append("	and prdf.PROMOTION_REFERENCE = ? 	");
			sqlSp.put("PARAMS", index, "-1", inBag.get("REFERANS_NUMARASI").toString());
			index++;
		}

		if (inBag.existsBagKey("ISIN") && !inBag.get("ISIN").toString().equals("")) {
			sqlStr.append("AND i.ISIN = ? ");
			sqlSp.put("PARAMS", index, "-1", inBag.get("ISIN").toString());
			index++;
		}

		if (inBag.existsBagKey("PUBOFF_TYPE") && !inBag.get("PUBOFF_TYPE").toString().equals("")) {
			sqlStr.append("AND prdf.PUBOFF_TYPE = ? ");
			sqlSp.put("PARAMS", index, "-1", inBag.get("PUBOFF_TYPE").toString());
			index++;
		}

		if (inBag.existsBagKey("PROMOTION_TYPE") && !inBag.get("PROMOTION_TYPE").toString().equals("")) {
			sqlStr.append("AND prdf.PROMOTION_TYPE = ? ");
			sqlSp.put("PARAMS", index, "-1", inBag.get("PROMOTION_TYPE").toString());
			index++;
		}

		sqlSp.put("SQL_STR", sqlStr.toString());
		return sqlSp;
	}

	public CSBag createReport(SP sqlSP) throws CSException {
		CSBag bagOut = new CSBag();

		try {

			bagOut = super.createReport(sqlSP);
			for (int k = 0; k < bagOut.getSize("CORE_DATA"); k++) {
				bagOut.put("CORE_DATA", k, "YATIRIMCI_TIPI",
				        PonUtil.definePromotionInvTypePieced(bagOut.get("CORE_DATA", k, "YATIRIMCI_TIPI").toString())
				                .getAsString("PROMOTION_INV_TYPES_TEXT"));
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return bagOut;
	}

	/***********************************
	 * SERVICE_RP378_CREATE_ZIP_REPORT *
	 ***********************************/
	@MksService(serviceName = MksServiceEnum.RP378_CREATE_ZIP_REPORT)
	public SP create_zip_report(SP spIn) throws KSPException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		SP reportData = new SP();
		String sqlStr = "";

		try {

			String reportClass = spIn.getAsString("REPORT_CLASS");
			String dataSource = spIn.existsKey("DATA_SOURCE") ? spIn.getAsString("DATA_SOURCE") : KSPConstants.RAPORDS;
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportClass);

			try {
				conn = JdbcUtil.getConnection(dataSource);
				sqlStr = spIn.existsAndNotEmpty("SQL_STR") ? spIn.getAsString("SQL_STR") : "";
				pstmt = prepareStatement(conn, spIn);
				if (CacheUtil.getGeneralParamValue(KSPConstants.MAX_ZIP_QUERY_SIZE_ENABLED, "1").equals("1") && !spIn.existsKey("IS_ONLINE")
				        && reportInfo.getReportDefinition().getMaxZipQuerySize() != null) {
					pstmt.setMaxRows(reportInfo.getReportDefinition().getMaxZipQuerySize());
				}
				result = pstmt.executeQuery();

				int i = 0;

				ArrayList reportFields = reportInfo.getReportFields();
				while (result.next()) {
					String fieldValue = "";
					for (int j = 0; j < reportFields.size(); j++) {
						ReportField rf = (ReportField) reportFields.get(j);
						if (null != rf.getZipTitle() && !"".equals(rf.getZipTitle().trim())) {
							if (StringUtils.isNotBlank(getFieldValue(result, rf.getFieldName()))) {
								fieldValue = getFieldValue(result, rf.getFieldName());

								if (KSPConstants.REPORT_FIELD_PLAIN_FORMAT.equals(rf.getPlainFormatted())) {
									fieldValue = "\"" + fieldValue + "\"";
								}
								if (rf.getFieldName().equals(FIELD_YATIRIMCI_TIPI)) {
									fieldValue = "\"" + PonUtil.definePromotionInvTypePieced(fieldValue).getAsString("PROMOTION_INV_TYPES_TEXT")
											+ "\"";
								}
							}
						}
						reportData.put("CORE_DATA", i, rf.getFieldName(), fieldValue);
						fieldValue = "";
					}
					i++;
				}

				reportData.put("REPORT_COUNT", i);
				reportData.put("SQL_STR", sqlStr);

			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}
			finally {
				JdbcUtil.close(result);
				JdbcUtil.close(pstmt);
				JdbcUtil.close(conn);
			}
		}
		catch (Throwable e) {
			ExceptionHandler.throwException(e);
		}
		return reportData;
	}

	public static PreparedStatement prepareStatement(Connection conn, SP spIn) throws KSPException {
		PreparedStatement pstmt = null;

		String[] parameterArray;
		try {
			parameterArray = getParameters(spIn);

			String sqlStr = spIn.getAsString("SQL_STR");
			pstmt = conn.prepareStatement(sqlStr);
			pstmt = assignStatementValues(pstmt, parameterArray);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return pstmt;
	}

	public static String[] getParameters(SP spIn) throws CSException, KSPException {
		String[] parameterArray = new String[spIn.getSize("PARAMS")];
		for (int i = 0; i < spIn.getSize("PARAMS"); i++)
			parameterArray[i] = spIn.getAsString("PARAMS", i, "-1").toString();

		return parameterArray;
	}

	private static PreparedStatement assignStatementValues(PreparedStatement pstmt, String[] parameters) {
		try {
			for (int i = 0; i < parameters.length; i++) {
				pstmt.setString(i + 1, parameters[i]);
			}
			return pstmt;
		}
		catch (SQLException e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}
		return null;
	}
}