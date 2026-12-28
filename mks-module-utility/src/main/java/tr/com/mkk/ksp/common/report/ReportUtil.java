
package tr.com.mkk.ksp.common.report;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CAN_POSTDATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATA_SOURCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATA_SOURCE_SERVICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIELD_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIELD_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIELD_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_CLEAN_UP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_NUMERIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_PLAIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_SCREEN_ROWS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_ZIP_QUERY_SIZE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_ZIP_ROWS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REPORT_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REPORT_FOOTER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REPORT_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REPORT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SCALE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SQL_HINT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ZIP_DATA_SOURCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ZIP_TITLE;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.BigDecimalFormatter;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.orm.FTPParam;
import tr.com.mkk.ksp.common.report.orm.ReportDefLog;
import tr.com.mkk.ksp.common.report.orm.ReportDefinition;
import tr.com.mkk.ksp.common.report.orm.ReportField;
import tr.com.mkk.ksp.common.report.orm.ReportLog;
import tr.com.mkk.ksp.common.report.orm.ReportLogFieldMapping;
import tr.com.mkk.ksp.common.report.orm.ReportValidator;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ReportDefinitionModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Common)
public class ReportUtil implements KSPConstants {

	private static final int DAYS_IN_YEAR = 365;
	private static final String CSV_DELIMITER = KSPConstants.CSV_DELIMITER_SEMICOLON;

	/**
	 * Report_def_logs tablosuna kayıt ekler
	 */
	public static void insertReportDefLog(ReportDefinition rd, String updatedFieldKeyCode, String msgIdOid,
			String mbrUserCodeOid, ReportField rf, ReportValidator rv, String oldValue, String newValue) throws KSPException {

		try {

			Session session = HibernateUtil.getSession();
			ReportDefLog rdl = new ReportDefLog();

			rdl.setReportDefinition(rd);
			rdl.setUpdatedField(getReportLogFieldMappingByKeyCode(updatedFieldKeyCode));
			rdl.setMsgIdOid(msgIdOid);
			rdl.setMbrUserCodeOid(mbrUserCodeOid);
			rdl.setReportField(rf);
			rdl.setReportValidator(rv);
			rdl.setOldValue(oldValue);
			rdl.setNewValue(newValue);

			session.save(rdl);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * KeyCode verilerek ReportLogFieldMapping kaydı döndürülür
	 */
	public static ReportLogFieldMapping getReportLogFieldMappingByKeyCode(String updatedFieldKeyCode) throws KSPException {

		Session session = null;
		Iterator<?> it = null;

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select rm from ReportLogFieldMapping rm where rm.keyCode = :keyCode");

			query.setParameter("keyCode", updatedFieldKeyCode);
			it = query.iterate();

			if (it.hasNext()) {
				ReportLogFieldMapping rm = (ReportLogFieldMapping) it.next();
				return rm;
			}
			else {
				return null;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * Report_validators'daki integer controlflag değerini ekrandaki checkboxlarda gösterilmek üzere liste halinde döndürülür
	 */
	public static ArrayList<?> getControlFlagsAsBoolean(int controlFlag) throws KSPException {

		try {
			ArrayList<Boolean> controlFlags = new ArrayList<Boolean>();
			String binaryStr = Integer.toBinaryString(controlFlag);

			for (int i = binaryStr.length() - 1; i >= 0; i--) {
				if ("1".equals(binaryStr.substring(i, i + 1))) {
					controlFlags.add(Boolean.TRUE);
				}
				else if ("0".equals(binaryStr.substring(i, i + 1))) {
					controlFlags.add(Boolean.FALSE);
				}

			}
			return controlFlags;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new ArrayList<Boolean>();
	}

	/**
	 * ekrandaki checkboxlardan gelen true-false controlflag değerini Report_validators'daki integer controlflag alanına eklemek için integera dönüştürür
	 */
	public static int setControlFlagsAsInteger(ArrayList<?> flags) throws KSPException {

		try {
			int controlFlags = 0;
			String binaryStr = "";
			String val = "";

			for (int i = 0; i < flags.size(); i++) {

				val = (String) flags.get(i);

				if ("1".equals(val)) {
					binaryStr = "1" + binaryStr;
				}
				else if ("0".equals(val)) {
					binaryStr = "0" + binaryStr;
				}
			}
			try {
				controlFlags = Integer.parseInt(binaryStr, 2);
			}
			catch (NumberFormatException e) {
				ExceptionHandler.throwException(e);
			}

			return controlFlags;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return 0;
	}

	/**
	 * Mesaj ön işlemlerini yaparak mesajı kaydeder.
	 * 
	 * @param inBag ekrandan gelen input verilerini tutan HashMap nesnesi
	 * @param msgType mesaj tipi
	 * @param purpose mesaj işlevi
	 * @return genel mesaj bilgilerinin bulunduğu HashMap nesnesi
	 * @throws KSPException
	 */
	public static SP call_ACCESS_CONTROL_PROCESS_MESSAGE(CSBag inBag, String msgType, String purpose, String channel) throws KSPException {
		SP message = new SP();
		SP spout;
		try {
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
			message.put("RECEIVER", MKK_CODE);
			if (inBag.existsBagKey("IS_ONLINE") || inBag.existsBagKey("IS_POST_DATED_REPORT_EXECUTION")) {
				message.put("SENDER", inBag.get("SENDER").toString());
				message.put("SENDER_MEMBER", inBag.get("SENDER_MEMBER").toString());
			}
			else {
				message.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
				message.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			}
			if (channel != null)
				message.put("MSG_CHANNEL", channel);

			// check the SmartCard ....
			if (inBag.existsBagKey("CORE_RC")) {
				// SmartCard present
				message.put("XML", inBag.get("CORE_RC").toString());
				message.put("SIGN", inBag.get("CORE_SIGN").toString());
			}
			else {
				// No Smartcard
				message.put("XML", "No SmartCard is present");
				message.put("SIGN", "");
			}
			message.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
			message.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
			message.put("SENDER_REFERENCE", inBag.existsBagKey("SENDER_REFERENCE") ? inBag.get("SENDER_REFERENCE").toString() : "");
			message.put("PURPOSE", purpose);
			message.put("VERSION", KSPConstants.VERSION);
			message.put("TYPE", msgType);
			spout = ServiceExecuter.executeInNewTx(message);

			message.put("MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
			message.put("MESSAGE_OID", spout.getAsString("MESSAGE_OID"));
			message.put("SENDER_TYPE", spout.getAsString("SENDER_TYPE"));
			message.put("USER_OID", spout.getAsString("SENDER_USER_OID"));
			if (message.existsKey("XML"))
				message.remove("XML");
			if (message.existsKey("SIGN"))
				message.remove("SIGN");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return message;
	}

	/**
	 * İşlev bazında kullanıcı yetki kontrolünü yapar.
	 * 
	 * @param userCode kullanıcı tipi
	 * @param mbrId üye kodu
	 * @param msgType mesaj tipi
	 * @param msgPurpose mesaj işlevi
	 * @return
	 * @throws KSPException
	 */
	public static SP call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(String sender, String senderMbr, String msgType, String msgPurpose) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		spIn.put("USER_CODE", sender);
		spIn.put("MBR_ID", senderMbr);
		spIn.put("MSG_TYPE", msgType);
		spIn.put("MSG_PURPOSE", msgPurpose);
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * Notification için kullanılır.
	 * 
	 * @param spIn
	 * @param errorCode
	 * @param errorDescription
	 * @param newTx
	 * @return
	 * @throws KSPException
	 */
	public static void call_NOTIFICATION(SP spin, String orderIndex, String errorCode, String errorDescription, boolean newTx) throws KSPException {

		SP spNotification = new SP();

		if (orderIndex == null || orderIndex.equals("") || orderIndex.equals("0") || Long.parseLong(orderIndex) <= 0)
			orderIndex = "1";

		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put("ORDER_INDEX", orderIndex);
		spNotification.put("ERROR_CODE", errorCode);
		spNotification.put("ERROR_DETAILS", errorDescription);

		try {
			if (newTx)
				ServiceExecuter.executeInNewTx(spNotification);
			else
				ServiceExecuter.execute(spNotification);

		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			if (!newTx)
				ExceptionHandler.throwException(e);
		}
	}

	/**
	 * MKK_COMMON_REPORTS_DATE_CONTROL
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_REPORTS_DATE_CONTROL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_REPORTS_DATE_CONTROL)
	public static CSBag controlDate(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			MKKDateTime reportStartDate = new MKKDateTime(
					CacheUtil.getGeneralParamByKeyCode("MKS_REPORT_START_DATE", MKKDateTimeUtil.addDays(-DAYS_IN_YEAR).toString()).getKeyValue());
			MKKDateTime anyDate = new MKKDateTime(inBag.get("ANY_DATE").toString());
			if (MKKDateTimeUtil.isBeforeDate(anyDate, reportStartDate))
				outBag.put("ACCESS_OK", false);
			else
				outBag.put("ACCESS_OK", true);
			outBag.put("REPORT_START_DATE", reportStartDate.toDateString("."));
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		return outBag;
	}

	// MKK_FILL_ZIP_REPORT_CORE_DATA
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_FILL_ZIP_REPORT_CORE_DATA)
	public SP fillZipReportCoreData(SP spIn) throws CSException, KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			String reportClass = spIn.getAsString("REPORT_CLASS");
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportClass);
			ArrayList<String> data = new ArrayList<String>();
			int kayitSayisi = 0;

			String lineSeparator = KSPConstants.CSV_LINE_SEPARATOR;

			ReportLog reportLog = session.get(ReportLog.class, spIn.getAsString("REPORT_LOG_OID"));

			// Eğer custom olarak önceden hazırlanmışsa ezilmesin yada htalıya düşmesin
			if (reportLog.getReportStatus().equals(KSPConstants.DURUM_ZIP_TAMAMLANDI))
				return spIn;

			updateReportLog(KSPConstants.DURUM_ZIP_CALISIYOR, spIn.getAsString("REPORT_LOG_OID"), spIn.getAsStringNotFound("SQL_STR"));

			int i = 0;
			StringBuilder sbStrFormat = new StringBuilder();

			ArrayList<ReportField> reportFields = reportInfo.getReportFields();
			int zipColumnSize = reportFields.size();

			for (int j = 0; j < reportFields.size(); j++) {
				ReportField rf = (ReportField) reportFields.get(j);
				if (!(null != rf.getZipTitle() && !"".equals(rf.getZipTitle().trim()))) {
					zipColumnSize -= 1;
				}
			}

			String[] reportTitle = new String[zipColumnSize];
			int index = 0;
			for (int j = 0; j < reportInfo.getReportFields().size(); j++) {
				ReportField rf = (ReportField) reportInfo.getReportFields().get(j);
				if (null != rf.getZipTitle() && !"".equals(rf.getZipTitle().trim())) {
					sbStrFormat.append("{").append(index).append("}").append(CSV_DELIMITER);
					reportTitle[index++] = rf.getZipTitle();
				}
			}
			sbStrFormat = new StringBuilder().append(sbStrFormat.toString().substring(0, sbStrFormat.length() - 1));
			String strBaslik = MessageFormat.format(sbStrFormat.toString(), (Object[]) reportTitle);
			strBaslik += lineSeparator;

			for (int k = 0; k < spIn.getSize("CORE_DATA"); k++) {
				String column[] = new String[zipColumnSize];
				index = 0;
				for (int j = 0; j < reportFields.size(); j++) {
					ReportField rf = (ReportField) reportFields.get(j);
					if (null != rf.getZipTitle() && !"".equals(rf.getZipTitle().trim())) {
						if (StringUtils.isNotEmpty(spIn.get("CORE_DATA", k, rf.getFieldName()).toString())) {
							String fieldValue = spIn.get("CORE_DATA", k, rf.getFieldName()).toString();
							if (KSPConstants.REPORT_FIELD_NUMERIC_FORMAT.equals(rf.getNumericFormatted())) {

								if (null != fieldValue && new BigDecimal(fieldValue).compareTo(new BigDecimal(0)) != 0) {
									int scale = null != rf.getScale() ? rf.getScale().intValue() : KSPConstants.REPORT_FIELD_DEFAULT_SCALE;
									fieldValue = BigDecimalFormatter.getInstance().getTRFormattedValue(fieldValue, scale);
								}
								else if (new BigDecimal(fieldValue).compareTo(new BigDecimal(0)) == 0) {
									fieldValue = "0";
								}
							}
							if (KSPConstants.REPORT_FIELD_PLAIN_FORMAT.equals(rf.getPlainFormatted())) {
								fieldValue = "\"" + fieldValue + "\"";
							}
							column[index++] = fieldValue;
						}
						else
							column[index++] = "";
					}
				}

				StringBuilder strFormat2 = new StringBuilder();
				for (int iFormat = 0; iFormat < column.length; iFormat++) {
					strFormat2.append("{" + iFormat + "}" + CSV_DELIMITER);
				}
				String strIcerik = MessageFormat.format(strFormat2.toString().substring(0, strFormat2.length() - 1), (Object[]) column);
				strIcerik += lineSeparator;

				data.add(i, strIcerik);
				i++;
			}

			kayitSayisi = i;
			ZipReportUtil.createZipFiles(spIn, reportInfo, kayitSayisi, strBaslik, data, true);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spIn;
	}

	/***********************************
	 * SERVICE_COMMON_CREATE_ZIP_REPORT *
	 ***********************************/
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SERVICE_COMMON_CREATE_ZIP_REPORT)
	public void create_zip_report(SP spIn) throws KSPException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;

		try {
			String reportClass = spIn.getAsString("REPORT_CLASS");
			String dataSource = spIn.existsKey("DATA_SOURCE") ? spIn.getAsString("DATA_SOURCE") : KSPConstants.ZIPRAPORDS;
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportClass);
			ArrayList<String> data = new ArrayList<String>();
			int kayitSayisi = 0;

			String lineSeparator = KSPConstants.CSV_LINE_SEPARATOR;

			try {

				// REPORT_LOG kaydı working olarak güncelleniyor
				updateReportLog(KSPConstants.DURUM_ZIP_CALISIYOR, spIn.getAsString("REPORT_LOG_OID"), spIn.getAsStringNotFound("SQL_STR"));
				conn = JdbcUtil.getConnection(dataSource);
				pstmt = JdbcUtil.prepareStatement(conn, spIn);

				if (CacheUtil.getGeneralParamValue(KSPConstants.MAX_ZIP_QUERY_SIZE_ENABLED, "1").equals("1") && !spIn.existsKey("IS_ONLINE")
				        && reportInfo.getReportDefinition().getMaxZipQuerySize() != null) {
					pstmt.setMaxRows(reportInfo.getReportDefinition().getMaxZipQuerySize());
				}

				result = pstmt.executeQuery();

				int i = 0;
				StringBuilder sbStrFormat = new StringBuilder();

				ArrayList<ReportField> reportFields = reportInfo.getReportFields();
				int zipColumnSize = reportFields.size();

				for (int j = 0; j < reportFields.size(); j++) {
					ReportField rf = (ReportField) reportFields.get(j);
					if (!(null != rf.getZipTitle() && !"".equals(rf.getZipTitle().trim()))) {
						zipColumnSize -= 1;
					}
				}

				String[] reportTitle = new String[zipColumnSize];
				int index = 0;
				for (int j = 0; j < reportInfo.getReportFields().size(); j++) {
					ReportField rf = (ReportField) reportInfo.getReportFields().get(j);
					if (null != rf.getZipTitle() && !"".equals(rf.getZipTitle().trim())) {
						sbStrFormat.append("{").append(index).append("}").append(CSV_DELIMITER);
						reportTitle[index++] = rf.getZipTitle();
					}
				}
				sbStrFormat = new StringBuilder().append(sbStrFormat.toString().substring(0, sbStrFormat.length() - 1));
				String strBaslik = MessageFormat.format(sbStrFormat.toString(), (Object[]) reportTitle);
				strBaslik += lineSeparator;

				while (result.next()) {
					String column[] = new String[zipColumnSize];
					index = 0;
					for (int j = 0; j < reportFields.size(); j++) {
						ReportField rf = (ReportField) reportFields.get(j);
						if (null != rf.getZipTitle() && !"".equals(rf.getZipTitle().trim())) {
							String fieldValue = AbstractReport.getFieldValue(result, rf.getFieldName());
							if (fieldValue != null) {
								if (KSPConstants.REPORT_FIELD_NUMERIC_FORMAT.equals(rf.getNumericFormatted())) {

									if (new BigDecimal(fieldValue).compareTo(new BigDecimal(0)) != 0) {
										int scale = null != rf.getScale() ? rf.getScale().intValue() : KSPConstants.REPORT_FIELD_DEFAULT_SCALE;
										fieldValue = BigDecimalFormatter.getInstance().getTRFormattedValue(fieldValue, scale);
									}
									else if (new BigDecimal(fieldValue).compareTo(new BigDecimal(0)) == 0) {
										fieldValue = "0";
									}
								}
								if (KSPConstants.REPORT_FIELD_PLAIN_FORMAT.equals(rf.getPlainFormatted())) {
									fieldValue = "\"" + fieldValue + "\"";
								}
								column[index++] = fieldValue;
							}
							else
								column[index++] = "";
						}
					}

					StringBuilder strFormat2 = new StringBuilder();
					for (int iFormat = 0; iFormat < column.length; iFormat++) {
						strFormat2.append("{" + iFormat + "}" + CSV_DELIMITER);
					}
					String strIcerik = MessageFormat.format(strFormat2.toString().substring(0, strFormat2.length() - 1), (Object[]) column);
					strIcerik += lineSeparator;

					data.add(i, strIcerik);
					i++;
				}

				kayitSayisi = i;
				ZipReportUtil.createZipFiles(spIn, reportInfo, kayitSayisi, strBaslik, data, true);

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
	}

	public static void updateZipReportDetail(String status, String reportLogOid, String reportName, String zipRepName) throws KSPException {
		SP zipRepSp = new SP();
		FTPParam fp = CacheUtil.getFtpParam(FtpParams.FTP_HOST_WEB_FILESERVER);
		zipRepSp.setServiceName(MksServiceEnum.SERVICE_COMMON_NEW_ZIP_REPORT_DETAIL);
		zipRepSp.put("REPORT_CLASS", reportName);
		zipRepSp.put("REPORT_NAME", zipRepName);
		zipRepSp.put("REPORT_PATH", fp.getDirectory() + zipRepName);
		zipRepSp.put("STATUE", status);
		zipRepSp.put("REPORT_LOG_OID", reportLogOid);
		ServiceExecuter.executeInNewTx(zipRepSp);
	}

	public static void updateReportLog(String status, String reportLogOid, String sqlStr) throws KSPException {
		// Update instanceName for zip reports
		updateReportLog(status, reportLogOid, 0, false, null, sqlStr, ConfigurationFacade.getInstance().getProperty("serverName"));
	}

	public static void updateReportLog(String status, String reportLogOid, int count, boolean hasCount, String sqlStr) throws KSPException {
		updateReportLog(status, reportLogOid, count, hasCount, null, sqlStr, null);
	}

	public static void updateReportLog(String status, String reportLogOid, int count, boolean hasCount, String excDesc, String sqlStr, String instanceName) throws KSPException {
		SP repLogUpdateSp = new SP();
		repLogUpdateSp.put("REPORT_LOG_OID", reportLogOid);
		if (hasCount)
			repLogUpdateSp.put("REPORT_COUNT", count);

		if (!StringUtils.isEmpty(excDesc))
			repLogUpdateSp.put("ERROR_DESC", excDesc);

		if (StringUtils.isNotBlank(sqlStr))
			repLogUpdateSp.put("SQL_STR", sqlStr);

		if (StringUtils.isNotBlank(instanceName))
			repLogUpdateSp.put("INSTANCE_NAME", instanceName);

		repLogUpdateSp.setServiceName(MksServiceEnum.MKK_COMMON_UPDATE_REPORT_LOG);
		repLogUpdateSp.put("REPORT_STATUS", status);
		ServiceExecuter.executeInNewTx(repLogUpdateSp);
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_COMMON_CREATE_CUSTOM_REPORT)
	public SP createCustomReport(SP spIn) throws KSPException {
		spIn.setServiceName(MksServiceEnum.valueOf(spIn.getAsString("CUSTOM_SERVICE")));
		spIn.putAll(ServiceExecuter.execute(spIn));
		spIn.setServiceName(MksServiceEnum.MKK_FILL_ZIP_REPORT_CORE_DATA);
		return ServiceExecuter.execute(spIn);

	}
	
	@RemoteService
	@MksService(serviceName = MksServiceEnum.COMMON_GET_REPORT_INFO)
	public SP getReportInfo(SP spIn) throws KSPException {
		SP spOut = new SP();
		
		String reportName = spIn.getAsString(KSPParameterConstants.PARAM_KEY_REPORT_NAME);
		
		ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);
		if(reportInfo == null || reportInfo.getReportDefinition() == null)
			return spOut;

		ReportDefinition reportDefinition = reportInfo.getReportDefinition();
		spOut.put(PARAM_KEY_REPORT_NAME		    , reportDefinition.getReportName());
		spOut.put(PARAM_KEY_REPORT_DESC		    , reportDefinition.getReportDesc());
		spOut.put(PARAM_KEY_REPORT_TYPE		    , reportDefinition.getReportType());
		spOut.put(PARAM_KEY_REPORT_FOOTER	    , reportDefinition.getReportFooter());
		spOut.put(PARAM_KEY_FILE_NAME		    , reportDefinition.getFileName());
		spOut.put(PARAM_KEY_SQL_HINT		    , reportDefinition.getSqlHint());
		spOut.put(PARAM_KEY_MSG_TYPE_CODE	    , reportDefinition.getReportMsgFunction().getMsgType().getMsgType());
		spOut.put(PARAM_KEY_MSG_FUNCTION	    , reportDefinition.getReportMsgFunction().getMsgFunction());
		spOut.put(PARAM_KEY_CAN_POSTDATE	    , reportDefinition.canPostDate());
		spOut.put(PARAM_KEY_DATA_SOURCE		    , reportDefinition.getDataSource());
		spOut.put(PARAM_KEY_ZIP_DATA_SOURCE	    , reportDefinition.getZipDataSource());
		spOut.put(PARAM_KEY_MAX_SCREEN_ROWS	    , reportDefinition.getMaxScreenRows());
		spOut.put(PARAM_KEY_MAX_ZIP_ROWS	    , reportDefinition.getMaxZipRows());
		spOut.put(PARAM_KEY_MAX_ZIP_QUERY_SIZE  , reportDefinition.getMaxZipQuerySize());
		spOut.put(PARAM_KEY_SERVICE_NAME        , Tools.defaultEmptyIfNull(reportDefinition.getCustomService()));
		spOut.put(PARAM_KEY_DATA_SOURCE_SERVICE , Tools.defaultEmptyIfNull(reportDefinition.getDataSourceService()));
		
		int fieldIndex = 0;
		for (ReportField reportField : reportInfo.getReportFields()) {
			spOut.put(PARAM_KEY_FIELD_LIST , fieldIndex, PARAM_KEY_ORDER_INDEX	, reportField.getOrderIndex());
			spOut.put(PARAM_KEY_FIELD_LIST , fieldIndex, PARAM_KEY_FIELD_NAME	, reportField.getFieldName());
			spOut.put(PARAM_KEY_FIELD_LIST , fieldIndex, PARAM_KEY_FIELD_TITLE	, reportField.getFieldTitle());
			spOut.put(PARAM_KEY_FIELD_LIST , fieldIndex, PARAM_KEY_ZIP_TITLE	, reportField.getZipTitle());
			spOut.put(PARAM_KEY_FIELD_LIST , fieldIndex, PARAM_KEY_SCALE		, Tools.defaultEmptyIfNull(reportField.getScale()));
			spOut.put(PARAM_KEY_FIELD_LIST , fieldIndex, PARAM_KEY_IS_NUMERIC   , StringUtils.equals(reportField.getNumericFormatted(), KSPConstants.EVET));
			spOut.put(PARAM_KEY_FIELD_LIST , fieldIndex, PARAM_KEY_IS_PLAIN	    , StringUtils.equals(reportField.getPlainFormatted()  , KSPConstants.EVET));			
			spOut.put(PARAM_KEY_FIELD_LIST , fieldIndex, PARAM_KEY_IS_CLEAN_UP  , StringUtils.equals(reportField.getCleanUpContent()  , KSPConstants.EVET));
			
			fieldIndex++;
		}
		
		return spOut;
	}

}
