/*
 * Created on 15.Kas.2006
 *
 */
package tr.com.mkk.ksp.common.report;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.ksp.common.BigDecimalFormatter;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.orm.ReportField;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ReportDefinitionModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author okayan
 * @author merden
 */
public abstract class AbstractReport implements ReportIntf {

	public CSBag createReport(SP sqlSP) throws CSException {
		CSBag bagOut = new CSBag();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		String reportName = "";
		try {
			reportName = sqlSP.get("REPORT_NAME").toString();
			String dataSource = sqlSP.get("DATA_SOURCE").toString();
			boolean disableMaxRows = sqlSP.existsKey("DISABLE_MAX_ROWS");
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);
			
			MkkLogger.log(MkkLevel.INFO, reportName + " için sorgulama yapılıyor... dataSource: " + dataSource);
			
			conn = JdbcUtil.getConnection(dataSource);
			pstmt = JdbcUtil.prepareStatement(conn, sqlSP);
			result = pstmt.executeQuery();
			int row = 0;

			MkkLogger.log(MkkLevel.INFO, reportName + " için başarıyla sorgulama yapılmıştır.");
			
			// Default replaced chars : ; \r \n /
			String fieldContentCleanerRegex = CacheUtil.getGeneralParamValue("REPORT_FIELD_CONTENT_CLEANER_REGEX", "[;\\r\\n/]");
			
			while (result.next()) {
				if (!disableMaxRows && row > reportInfo.getReportDefinition().getMaxScreenRows())
					break;
				
				for (ReportField reportField : reportInfo.getReportFields()) {
					String fieldValue = getFieldValue(result, reportField.getFieldName());

					if (KSPConstants.REPORT_FIELD_NUMERIC_FORMAT.equals(reportField.getNumericFormatted())) {
						if (null != fieldValue) {
							bagOut.put("CORE_DATA", row, KSPConstants.REPORT_FIELD_NUMERIC_FORMAT_PREFIX + reportField.getFieldTitle(), fieldValue);

							if (new BigDecimal(fieldValue).compareTo(BigDecimal.ZERO) != 0) {
								int scale = null != reportField.getScale() ? reportField.getScale().intValue() : KSPConstants.REPORT_FIELD_DEFAULT_SCALE;
								fieldValue = BigDecimalFormatter.getInstance().getTRFormattedValue(fieldValue, scale);
							}
							else if (new BigDecimal(fieldValue).compareTo(BigDecimal.ZERO) == 0)
								fieldValue = "0";
						}
						else
							bagOut.put("CORE_DATA", row, KSPConstants.REPORT_FIELD_NUMERIC_FORMAT_PREFIX + reportField.getFieldTitle(), 0);
					}
					else if (reportField.isCleanUpContent() && StringUtils.isNotBlank(fieldValue)) {
						fieldValue = fieldValue.replaceAll(fieldContentCleanerRegex, "");
					}
					
					bagOut.put("CORE_DATA", row, reportField.getFieldTitle(), fieldValue);
				}

				row++;
			}

			bagOut.put("REPORT_COUNT", String.valueOf(row));

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, reportName + " için sorgulama yapılırken hata alınmıştır.", e);
			ExceptionHandler.throwCSException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		
		return bagOut;
	}

	public CSBag createZipReport(SP sqlSP) throws CSException {
		CSBag oBag = new CSBag();
		try {
			String reportName = sqlSP.get("REPORT_NAME").toString();
			String dataSource = sqlSP.get("DATA_SOURCE").toString();
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);
			ArrayList reportFields = reportInfo.getReportFields();
			String[] arrTitles = new String[reportFields.size()];

			for (int i = 0; i < reportFields.size(); i++) {
				ReportField reportField = (ReportField) reportFields.get(i);
				if (null != reportField.getZipTitle() && !"".equals(reportField.getZipTitle().trim()))
					arrTitles[i] = reportField.getZipTitle();
				else
					arrTitles[i] = null;
			}

			String mbrId;
			String userCode;
			if (sqlSP.existsAndNotBlank("IS_ONLINE") || sqlSP.existsAndNotBlank("IS_POST_DATED_REPORT_EXECUTION")) {
				mbrId = sqlSP.getAsString("CORE_ORGANIZATION_ID");
				userCode = sqlSP.getAsString("CORE_USERNAME");
			}
			else {
				mbrId = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();
				userCode = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();
			}

			SP userSp = new SP();
			userSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSp.put("USER_CODE", userCode);
			userSp = ServiceExecuter.executeInNewTx(userSp);
			String userCodeOid = userSp.getAsString("USER_OID");

			SP mbrSp = new SP();
			mbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			mbrSp.put("MEMBER_ID", mbrId);
			SP mbrIdSp = ServiceExecuter.executeInNewTx(mbrSp);
			String mbrIdOid = mbrIdSp.getAsString("MBR_OID");

			SP zipSp = new SP();
			if (sqlSP.existsKey("MESSAGE_OID"))
				zipSp.put("MESSAGE_OID", sqlSP.getAsString("MESSAGE_OID"));
			zipSp.put("REPORT_LOG_OID", sqlSP.getAsString("REPORT_LOG_OID"));
			zipSp.put("REPORT_STATUS", KSPConstants.DURUM_ZIP_KUYRUKTA);
			zipSp.setServiceName(MksServiceEnum.SERVICE_COMMON_CREATE_ZIP_REPORT);

			zipSp.put("MBR_ID_OID", mbrIdOid);
			zipSp.put("USER_CODE_OID", userCodeOid);

			zipSp.put("REPORT_CLASS", reportInfo.getReportDefinition().getReportName());
			zipSp.putAll(sqlSP);
			for (int i = 0; i < arrTitles.length; i++) {
				zipSp.put("REPORT_TITLE", i, -1, arrTitles[i]);
			}
			zipSp.put("MEMBER_ID", mbrId);

			if (sqlSP.existsKey("IS_ONLINE") && sqlSP.existsKey("MESSAGE_OID")) {
			    zipSp.put(KSPConstants.EXECUTE_WITH_REPORT, true);
				ServiceExecuter.executeInQueue(zipSp, JMSConstants.WEBLOGIC_JMS_OI_EXECUTION_QUEUE);
			}
			else {
				if (dataSource.equals(KSPConstants.VERADS))
					ServiceExecuter.executeInQueue(zipSp, JMSConstants.WEBLOGIC_JMS_DW_REPORT_QUEUE);
				else
					ServiceExecuter.executeInQueue(zipSp, JMSConstants.WEBLOGIC_JMS_REPORT_QUEUE);
			}

			oBag.put("MESSAGE", KSPConstants.ZIP_MESSAGE);
			oBag.put("MESSAGE_FLAG", "T");

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwCSException(e);
		}
		return oBag;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see tr.com.mkk.ksp.common.report.ReportIntf#generateDWSQLString(tr. com.cs.aurora.auroracore.utility.CSBag)
	 */
	public SP generateSQLString(CSBag bagIn) throws Exception {
		ExceptionHandler.throwCSException("Bu rapor yapım aşamasındadır.");
		return null;
	}

	public CSBag getdownloadZipFiles(CSBag bagIn) throws Exception {
		return ZipReportUtil.downloadZipFiles(bagIn);
	}
	
	public SP getdownloadZipFiles(SP bagIn) throws KSPException {
		return ZipReportUtil.downloadZipFiles(bagIn);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see tr.com.mkk.ksp.common.report.ReportIntf#generateDWSQLString(tr. com.cs.aurora.auroracore.utility.CSBag)
	 */
	public SP generateDWSQLString(CSBag bagIn) throws Exception {
		ExceptionHandler.throwCSException("Bu rapor yapım aşamasındadır.");
		return null;
	}

	public static String getFieldValue(ResultSet result, String fieldName) throws KSPException, SQLException {

		try {
			return result.getString(fieldName);
		}
		catch (Exception e) {
			StringBuilder fieldNames = new StringBuilder("");
			for (int i = 0; i < result.getMetaData().getColumnCount(); i++) {
				fieldNames.append(result.getMetaData().getColumnName(i + 1));
				fieldNames.append(",");
			}

			throw new KSPException(ErrorConstants.RP099_errorCode, "Rapor sonucunda erişilmeye çalışılan [{0}] alanı yer almıyor, sonuç kümesindeki tüm alanlar: [{1}]",
					new String[] { fieldName, StringUtils.removeEnd(fieldNames.toString(), ",") });
		}

	}

	public void checkReportMember(String senderMbrCode) throws CSException {
		try {
			String mbrCode = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();
			if (!mbrCode.equals(KSPConstants.MKK_CODE) && !StringUtils.equals(mbrCode, senderMbrCode))
				throw new KSPException(ErrorConstants.RP006_errorCode, "Sadece giriş yaptığınız üye ile ilgili bilgileri sorgulayabilirsiniz.");
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
	}
}
