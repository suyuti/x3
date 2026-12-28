/*
 * Created on 07.Nis.2006
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.common.report;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.accesscontrol.orm.MsgType;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.report.orm.ReportDefinition;
import tr.com.mkk.ksp.common.report.orm.ReportField;
import tr.com.mkk.ksp.common.report.orm.ReportUserAuth;
import tr.com.mkk.ksp.common.report.orm.ReportValidator;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author mdemir
 * @author merden
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.Common)
public class ReportDefOperation {

	private static final String KEY_CODE_RD_REPORT_NAME = "RD_REPORT_NAME";
	private static final String KEY_CODE_RD_REPORT_DESC = "RD_REPORT_DESC";
	private static final String KEY_CODE_RD_REPORT_CLASS = "RD_REPORT_CLASS";
	private static final String KEY_CODE_RD_MSG_TYPE_OID = "RD_MSG_TYPE_OID";
	private static final String KEY_CODE_RD_MSG_FUNCTION_OID = "RD_MSG_FUNCTION_OID";
	private static final String KEY_CODE_RD_FILE_NAME = "RD_FILE_NAME";
	private static final String KEY_CODE_RD_DATA_SOURCE = "RD_DATA_SOURCE";
	private static final String KEY_CODE_RD_ZIP_DATA_SOURCE = "RD_ZIP_DATA_SOURCE";
	private static final String KEY_CODE_RD_FILE_EXT = "RD_FILE_EXT";
	private static final String KEY_CODE_RD_ZIP_FILE_EXT = "RD_ZIP_FILE_EXT";
	private static final String KEY_CODE_RD_MAX_ZIP_ROWS = "RD_MAX_ZIP_ROWS";
	private static final String KEY_CODE_RD_MAX_SCREEN_ROWS = "RD_MAX_SCREEN_ROWS";
	private static final String KEY_CODE_RD_MAX_ZIP_QUERY_SIZE = "RD_MAX_ZIP_QUERY_SIZE";
	private static final String KEY_CODE_RD_RECORD_STATUS = "RD_RECORD_STATUS";
	private static final String KEY_CODE_RD_REP_EXP_DURATION = "RD_REP_EXP_DURATION";
	private static final String KEY_CODE_RD_ZIP_EXP_DURATION = "RD_ZIP_EXP_DURATION";
	private static final String KEY_CODE_RD_SQL_HINT = "RD_SQL_HINT";
	private static final String KEY_CODE_RD_REPORT_TYPE = "RD_REPORT_TYPE";
	private static final String KEY_CODE_RD_FTP_PARAM_OID = "RD_FTP_PARAM_OID";
	private static final String KEY_CODE_RD_MKS_SERVICE_OID = "RD_MKS_SERVICE_OID";
	private static final String KEY_CODE_RD_DATA_SOURCE_SERVICE = "RD_DATA_SOURCE_SERVICE";
	private static final String KEY_CODE_RD_CAN_POST_DATE = "RD_CAN_POST_DATE";
	private static final String KEY_CODE_RD_REPORT_FOOTER = "RD_REPORT_FOOTER";

	/**
	 * Report_Definitions tablosundaki rapor tanımı kaydını günceller
	 * 
	 * @param spIn serviceName: COMMON_UPDATE_REPORT_DEFINITIONS
	 * @return outBag
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_UPDATE_REPORT_DEFINITION)
	public SP updateReportDef(SP spIn) throws KSPException {

		Session session = null;
		Iterator<?> it = null;
		String oldValue = "";
		String newValue = "";

		try {

			// İlgili mesajı gönderenin göndermeye yetkisi var mı?
			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", spIn.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", spIn.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", spIn.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			/*
			 * if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) { throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur"); }
			 */

			// Mesajın hangi userdan geldiğini bul(mbr_user_code_oid çek)
			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spIn.getAsString("SENDER"));
			SP spServOut = ServiceExecuter.execute(spService);
			String mbrUserCodeOid = spServOut.getAsString("USER_OID");

			session = HibernateUtil.getSession();

			// Güncellenmek istenen kayıt Report_Definitions tablosunda
			// varolmalıdır.
			Query<?> query = session.createQuery("select rd from ReportDefinition rd " +
					"where rd.objid = :objid");

			query.setParameter("objid", spIn.getAsString("OBJID"));
			it = query.iterate();
			if (!it.hasNext()) {
				// Güncellenmek istenen kayıt Report_Definitions tablosunda
				// bulunamadığı taktirde bu hatayı ver.
				throw new KSPException("Güncellenmek istenen kayıt tanımlı olmalıdır.");
			}
			else {

				// Güncellenmek istenen kaydı çekip ilgili güncellemeyi yap.
				// Güncellenen her alan için Report_def_logs tablosuna log kaydı
				// at.
				ReportDefinition rd = (ReportDefinition) it.next();

				if (!rd.getReportName().equals(spIn.getAsString("REPORT_NAME"))) {
					oldValue = rd.getReportName();
					rd.setReportName(spIn.getAsString("REPORT_NAME"));
					newValue = rd.getReportName();

					ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_REPORT_NAME, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null, oldValue,
							newValue);
				}

				if (!rd.getReportDesc().equals(spIn.getAsString("REPORT_DESC"))) {
					oldValue = rd.getReportDesc();
					rd.setReportDesc(spIn.getAsString("REPORT_DESC"));
					newValue = rd.getReportDesc();

					ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_REPORT_DESC, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null, oldValue,
							newValue);
				}

				if (!rd.getReportClass().equals(spIn.getAsString("REPORT_CLASS"))) {
					oldValue = rd.getReportClass();
					rd.setReportClass(spIn.getAsString("REPORT_CLASS"));
					newValue = rd.getReportClass();

					ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_REPORT_CLASS, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null, oldValue,
							newValue);
				}
				// Güncellenmek istenen kayıt icin mesaj tipi bilgisine
				// erisiliyor
				query = session.createQuery("select mt from MsgType mt where mt.msgType = :msgType ");

				query.setParameter("msgType", spIn.getAsString("MSG_TYPE_CODE"));
				it = query.iterate();
				if (!it.hasNext()) {
					throw new KSPException(ErrorConstants.M056_errorCode,
							spIn.getAsString("MSG_TYPE_CODE") + " isimli mesaj kodu sistemde yer almıyor.");
				}
				else {
					oldValue = rd.getReportMsgTypeCode().getMsgType();
					MsgType mt;
					mt = (MsgType) it.next();
					if (!rd.getReportMsgTypeCode().equals(mt)) {
						// Kaydın mesaj tipi güncelleniyor
						rd.setReportMsgTypeCode(mt);
						newValue = rd.getReportMsgTypeCode().getMsgType();
						ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_MSG_TYPE_OID, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null,
								oldValue, newValue);
					}
				}

				if (!rd.getFileName().equals(spIn.getAsString("FILE_NAME"))) {

					oldValue = rd.getFileName();
					rd.setFileName(spIn.getAsString("FILE_NAME"));
					newValue = rd.getFileName();

					ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_FILE_NAME, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null, oldValue,
							newValue);
				}

				String dataSource = rd.getDataSource() == null ? "" : rd.getDataSource();
				if (!StringUtils.equals(dataSource, spIn.getAsString("DATA_SOURCE"))) {
					oldValue = dataSource;
					rd.setDataSource(spIn.getAsString("DATA_SOURCE"));
					newValue = rd.getDataSource();

					ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_DATA_SOURCE, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null, oldValue,
							newValue);
				}

				String zipDataSource = rd.getZipDataSource() == null ? "" : rd.getZipDataSource();
				if (!StringUtils.equals(zipDataSource, spIn.getAsString("ZIP_DATA_SOURCE"))) {
					oldValue = zipDataSource;
					rd.setZipDataSource(spIn.getAsString("ZIP_DATA_SOURCE"));
					newValue = rd.getZipDataSource();

					ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_ZIP_DATA_SOURCE, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null, oldValue,
							newValue);
				}

				if (!rd.getFileExt().equals(spIn.getAsString("FILE_EXT"))) {

					oldValue = rd.getFileExt();
					rd.setFileExt(spIn.getAsString("FILE_EXT"));
					newValue = rd.getFileExt();

					ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_FILE_EXT, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null, oldValue,
							newValue);
				}

				if (!rd.getZipFileExt().equals(spIn.getAsString("ZIP_FILE_EXT"))) {

					oldValue = rd.getZipFileExt();
					rd.setZipFileExt(spIn.getAsString("ZIP_FILE_EXT"));
					newValue = rd.getZipFileExt();

					ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_ZIP_FILE_EXT, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null, oldValue,
							newValue);
				}

				int maxZipRows = 0;
				try {
					maxZipRows = Integer.parseInt(spIn.getAsString("MAX_ZIP_ROWS"));
				}
				catch (NumberFormatException e) {
					ExceptionHandler.throwException(e);
				}

				if (!(rd.getMaxZipRows() == maxZipRows)) {

					oldValue = Integer.toString(rd.getMaxZipRows());
					rd.setMaxZipRows(maxZipRows);
					newValue = Integer.toString(rd.getMaxZipRows());

					ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_MAX_ZIP_ROWS, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null, oldValue,
							newValue);
				}

				BigDecimal zip_exp_time = new BigDecimal(0);
				try {
					zip_exp_time = new BigDecimal(spIn.getAsString("ZIP_EXP_TIME"));
				}
				catch (NumberFormatException e) {
					MkkLogger.log(MkkLevel.WARN, "Rapor beklenen zaman aralığı olmadan güncelleniyor.");
				}

				if (rd.getZipExpectedDuration() == null) {

					oldValue = "";
					rd.setZipExpectedDuration(zip_exp_time);
					newValue = rd.getZipExpectedDuration().toString();

					ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_ZIP_EXP_DURATION, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null,
							oldValue, newValue);
				}
				if (zip_exp_time.compareTo(rd.getZipExpectedDuration()) != 0) {

					oldValue = rd.getZipExpectedDuration().toString();
					rd.setZipExpectedDuration(zip_exp_time);
					newValue = rd.getZipExpectedDuration().toString();

					ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_ZIP_EXP_DURATION, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null,
							oldValue, newValue);

				}

				BigDecimal rep_exp_time = new BigDecimal(0);
				try {
					rep_exp_time = new BigDecimal(spIn.getAsString("REP_EXP_TIME"));
				}
				catch (NumberFormatException e) {
					MkkLogger.log(MkkLevel.WARN, "Rapor beklenen zaman aralığı olmadan güncelleniyor.");
				}

				if (rd.getRepExpectedDuration() == null) {

					oldValue = "";
					rd.setRepExpectedDuration(rep_exp_time);
					newValue = rd.getRepExpectedDuration().toString();

					ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_REP_EXP_DURATION, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null,
							oldValue, newValue);

				}
				else if (rep_exp_time.compareTo(rd.getRepExpectedDuration()) != 0) {

					oldValue = rd.getRepExpectedDuration().toString();
					rd.setRepExpectedDuration(new BigDecimal(spIn.getAsString("REP_EXP_TIME")));
					newValue = rd.getRepExpectedDuration().toString();

					ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_REP_EXP_DURATION, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null,
							oldValue, newValue);

				}

				int maxScreenRows = 0;
				try {
					maxScreenRows = Integer.parseInt(spIn.getAsString("MAX_SCREEN_ROWS"));
				}
				catch (NumberFormatException e) {
					ExceptionHandler.throwException(e);
				}

				if (!(rd.getMaxScreenRows() == maxScreenRows)) {

					oldValue = Integer.toString(rd.getMaxScreenRows());
					rd.setMaxScreenRows(maxScreenRows);
					newValue = Integer.toString(rd.getMaxScreenRows());

					ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_MAX_SCREEN_ROWS, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null,
							oldValue, newValue);
				}

				int maxZipQuerySize = 0;
				try {
					maxZipQuerySize = Integer.parseInt(spIn.getAsString("MAX_ZIP_QUERY_SIZE"));
				}
				catch (NumberFormatException e) {
					ExceptionHandler.throwException(e);
				}

				if ((rd.getMaxZipQuerySize() != maxZipQuerySize)) {

					oldValue = Integer.toString(rd.getMaxZipQuerySize());
					rd.setMaxZipQuerySize(maxZipQuerySize);
					newValue = Integer.toString(rd.getMaxZipQuerySize());

					ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_MAX_ZIP_QUERY_SIZE, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null,
					        oldValue, newValue);
				}

				String sqlHint = rd.getSqlHint() == null ? "" : rd.getSqlHint();

				if (spIn.existsKey("SQL_HINT") && !StringUtils.equals(sqlHint, spIn.getAsString("SQL_HINT"))) {

					oldValue = sqlHint;
					rd.setSqlHint(spIn.getAsString("SQL_HINT"));
					newValue = rd.getSqlHint();

					ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_SQL_HINT, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null, oldValue,
							newValue);
				}
				String reportType = rd.getReportType();
				if (spIn.existsAndNotBlank("REPORT_TYPE") && !StringUtils.equals(reportType, spIn.getAsString("REPORT_TYPE"))) {

					oldValue = reportType;
					rd.setReportType(spIn.getAsString("REPORT_TYPE"));
					newValue = rd.getReportType();

					ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_REPORT_TYPE, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null, oldValue,
							newValue);
				}
				String ftpParam = rd.getFtpParam();
				if ((spIn.get("FILE_TRANSFER").toBoolean() && StringUtils.isEmpty(rd.getFtpParam()))
						|| (spIn.get("FILE_TRANSFER").toBoolean() && StringUtils.isNotEmpty(rd.getFtpParam()))) {
					if (!StringUtils.equals(ftpParam, spIn.getAsString("FTP_PARAM_OID"))) {
						oldValue = rd.getFtpParam();
						rd.setFtpParam(spIn.getAsString("FTP_PARAM_OID"));
						newValue = rd.getReportType();
						ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_FTP_PARAM_OID, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null,
								oldValue, newValue);
					}
				}
				else if ((!spIn.get("FILE_TRANSFER").toBoolean() && StringUtils.isNotEmpty(rd.getFtpParam()))) {

					oldValue = rd.getFtpParam();
					rd.setFtpParam("");
					newValue = rd.getReportType();
					ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_FTP_PARAM_OID, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null,
							oldValue, newValue);

				}
				String mksService = rd.getCustomService();
				if (spIn.existsKey("MKS_SERVICE_OID") && !StringUtils.equals(mksService, spIn.getAsString("MKS_SERVICE_OID"))) {

					oldValue = rd.getCustomService();
					rd.setCustomService(spIn.getAsString("MKS_SERVICE_OID"));
					newValue = rd.getCustomService();

					ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_MKS_SERVICE_OID, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null,
							oldValue, newValue);
				}
				String dataSourceService = rd.getCustomService();
				if (spIn.existsKey("DATA_SOURCE_SERVICE_OID") && !StringUtils.equals(dataSourceService, spIn.getAsString("DATA_SOURCE_SERVICE_OID"))) {

					oldValue = rd.getDataSourceService();
					rd.setDataSourceService(spIn.getAsString("DATA_SOURCE_SERVICE_OID"));
					newValue = rd.getDataSourceService();

					ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_DATA_SOURCE_SERVICE, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null,
							oldValue, newValue);
				}

				if (spIn.existsKey("MSG_FUNCTION")) {
					oldValue = rd.getReportMsgFunction() != null ? rd.getReportMsgFunction().getMsgFunction() : "";
					MsgFunction msgFunction = new MsgFunctionModel().findByMsgFunction(spIn.getAsString("MSG_FUNCTION"));
					if (msgFunction == null)
						throw new KSPException(ErrorConstants.MF10_errorCode,
								spIn.getAsString("MSG_FUNCTION") + " isimli mesaj işlevi sistemde yer almıyor.");
					else {
						rd.setReportMsgFunction(msgFunction);
						newValue = msgFunction.getMsgFunction();

						ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_MSG_FUNCTION_OID, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null,
								oldValue, newValue);
					}
				}

				String currentCanPostDateValue = rd.getCanPostDate() == null ? "0" : String.valueOf(rd.getCanPostDate());
				if (spIn.existsKey("CAN_POSTDATE") && !StringUtils.equals(currentCanPostDateValue, spIn.getAsString("CAN_POSTDATE"))) {
					oldValue = currentCanPostDateValue;
					rd.setCanPostDate(new BigDecimal(spIn.getAsString("CAN_POSTDATE")));
					newValue = String.valueOf(rd.getCanPostDate());

					ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_CAN_POST_DATE, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null,
							oldValue, newValue);
				}

				if (!StringUtils.equals(rd.getReportFooter(), (spIn.getAsString("REPORT_FOOTER")))) {
					oldValue = rd.getReportFooter();
					rd.setReportFooter(spIn.getAsString("REPORT_FOOTER"));
					newValue = rd.getReportFooter();

					ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_REPORT_FOOTER, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null, oldValue, newValue);
				}

				session.update(rd);
				session.flush();

				ReportUtil.call_NOTIFICATION(spIn, spIn.getAsString("ORDER_INDEX"), ErrorConstants._0000_errorCode, "", false);

				CacheUtil.refreshCache(ReportDefinition.class);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
			ReportUtil.call_NOTIFICATION(spIn, spIn.getAsString("ORDER_INDEX"), "", e.toString(), true);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}
		
		return new SP();
	}

	/**
	 * Report_Definitions tablosuna rapor tanımı kaydı atar
	 * 
	 * @param spIn input: - serviceName: COMMON_ADD_REPORT_DEFINITIONS
	 * @return outBag
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.COMMON_ADD_REPORT_DEFINITION)
	public SP addReportDef(SP spIn) throws KSPException {

		Session session = null;
		Iterator<?> it = null;
		String oldValue = "";
		String newValue = "";
		ArrayList<String> keyCodes = new ArrayList<String>();
		ArrayList<String> oldValues = new ArrayList<String>();
		ArrayList<String> newValues = new ArrayList<String>();

		String defFileExt = spIn.getAsString("DEF_FILE_EXT");
		String defZipFileExt = spIn.getAsString("DEF_ZIP_FILE_EXT");
		String defMaxZipRows = spIn.getAsString("DEF_MAX_ZIP_ROWS");
		String defMaxScreenRows = spIn.getAsString("DEF_MAX_SCREEN_ROWS");
		String defMaxZipQuerySize = spIn.getAsString("DEF_MAX_ZIP_QUERY_SIZE");

		try {

			// İlgili mesajı gönderenin göndermeye yetkisi var mı?
			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", spIn.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", spIn.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", spIn.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}

			// Mesajın hangi userdan geldiğini bul(mbr_user_code_oid çek)
			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spIn.getAsString("SENDER"));
			SP spServOut = ServiceExecuter.execute(spService);
			String mbrUserCodeOid = spServOut.getAsString("USER_OID");

			session = HibernateUtil.getSession();

			// Eklenmek istenen kayıt daha önceden report_definitions tablosunda
			// varolmamalıdır.
			Query<?> query = session.createQuery("select rd from ReportDefinition rd " +
					"where rd.reportName =:reportName ");

			query.setParameter("reportName", spIn.getAsString("REPORT_NAME"));

			it = query.iterate();
			if (it.hasNext()) {
				throw new KSPException("Eklenmek istenen kayıt önceden tanımlanmamış olmalıdır.");
			}
			else {

				// Report_definitions tablosuna yeni kayıt at. Loglama için
				// report_definition objidsi gerektiğinden
				// önce report_definitions tablosuna kayıt atıldıktan sonra
				// değişiklikleri toplu olarak report_def_logs tablosuna at.
				ReportDefinition rd = new ReportDefinition();

				if (spIn.existsKey("REPORT_NAME")) {
					oldValue = rd.getReportName();
					rd.setReportName(spIn.getAsString("REPORT_NAME"));
					newValue = rd.getReportName();

					keyCodes.add(KEY_CODE_RD_REPORT_NAME);
					oldValues.add(oldValue);
					newValues.add(newValue);
				}

				if (spIn.existsKey("REPORT_DESC")) {
					oldValue = rd.getReportDesc();
					rd.setReportDesc(spIn.getAsString("REPORT_DESC"));
					newValue = rd.getReportDesc();

					keyCodes.add(KEY_CODE_RD_REPORT_DESC);
					oldValues.add(oldValue);
					newValues.add(newValue);
				}

				if (spIn.existsKey("REPORT_CLASS")) {
					oldValue = rd.getReportClass();
					rd.setReportClass(spIn.getAsString("REPORT_CLASS"));
					newValue = rd.getReportClass();

					keyCodes.add(KEY_CODE_RD_REPORT_CLASS);
					oldValues.add(oldValue);
					newValues.add(newValue);
				}

				if (spIn.existsKey("MSG_TYPE_CODE")) {
					oldValue = "";
					query = session.createQuery("select mt from MsgType mt where mt.msgType = :msgType ");
					query.setParameter("msgType", spIn.getAsString("MSG_TYPE_CODE"));
					it = query.iterate();
					if (!it.hasNext()) {
						throw new KSPException(ErrorConstants.M056_errorCode,
								spIn.getAsString("MSG_TYPE_CODE") + " isimli mesaj kodu sistemde yer almıyor.");
					}
					else {
						MsgType mt = new MsgType();
						mt = (MsgType) it.next();
						rd.setReportMsgTypeCode(mt);
						newValue = rd.getReportMsgTypeCode().getMsgType();

						keyCodes.add(KEY_CODE_RD_MSG_TYPE_OID);
						oldValues.add(oldValue);
						newValues.add(newValue);
					}
				}

				if (spIn.existsKey("FILE_NAME")) {
					oldValue = rd.getFileName();
					rd.setFileName(spIn.getAsString("FILE_NAME"));
					newValue = rd.getFileName();

					keyCodes.add(KEY_CODE_RD_FILE_NAME);
					oldValues.add(oldValue);
					newValues.add(newValue);
				}

				if (spIn.existsKey("DATA_SOURCE")) {
					oldValue = rd.getDataSource();
					rd.setDataSource(spIn.getAsString("DATA_SOURCE"));
					newValue = rd.getDataSource();

					keyCodes.add(KEY_CODE_RD_DATA_SOURCE);
					oldValues.add(oldValue);
					newValues.add(newValue);
				}

				if (spIn.existsKey("ZIP_DATA_SOURCE")) {
					oldValue = rd.getZipDataSource();
					rd.setZipDataSource(spIn.getAsString("ZIP_DATA_SOURCE"));
					newValue = rd.getZipDataSource();

					keyCodes.add(KEY_CODE_RD_ZIP_DATA_SOURCE);
					oldValues.add(oldValue);
					newValues.add(newValue);
				}

				if (spIn.existsKey("FILE_EXT")) {
					oldValue = defFileExt;
					rd.setFileExt(spIn.getAsString("FILE_EXT"));
					newValue = rd.getFileExt();

					if (!(defFileExt.equals(spIn.getAsString("FILE_EXT")))) {
						keyCodes.add(KEY_CODE_RD_FILE_EXT);
						oldValues.add(oldValue);
						newValues.add(newValue);
					}
				}

				if (spIn.existsKey("ZIP_FILE_EXT")) {
					oldValue = defZipFileExt;
					rd.setZipFileExt(spIn.getAsString("ZIP_FILE_EXT"));
					newValue = rd.getZipFileExt();

					if (!(defZipFileExt.equals(spIn.getAsString("ZIP_FILE_EXT")))) {
						keyCodes.add(KEY_CODE_RD_ZIP_FILE_EXT);
						oldValues.add(oldValue);
						newValues.add(newValue);
					}
				}

				if (spIn.existsKey("MAX_ZIP_ROWS")) {
					int maxZipRows = 0;
					try {
						maxZipRows = Integer.parseInt(spIn.getAsString("MAX_ZIP_ROWS"));
					}
					catch (NumberFormatException e) {
						ExceptionHandler.throwException(e);
					}

					oldValue = defMaxZipRows;
					rd.setMaxZipRows(maxZipRows);
					newValue = Integer.toString(rd.getMaxZipRows());

					if (!(defMaxZipRows.equals(spIn.getAsString("MAX_ZIP_ROWS")))) {
						keyCodes.add(KEY_CODE_RD_MAX_ZIP_ROWS);
						oldValues.add(oldValue);
						newValues.add(newValue);
					}
				}

				if (spIn.existsKey("REP_EXP_TIME")) {
					BigDecimal rep_exp_time = new BigDecimal(0);
					try {
						rep_exp_time = new BigDecimal(spIn.getAsString("REP_EXP_TIME"));
					}
					catch (NumberFormatException e) {
						MkkLogger.log(MkkLevel.WARN, "Rapor beklenen zaman aralığı olmadan tanımlanıyor.");
					}

					if (rd.getRepExpectedDuration() == null) {
						oldValue = "";
						rd.setRepExpectedDuration(rep_exp_time);
						newValue = rd.getRepExpectedDuration().toString();
					}
					else {
						oldValue = rd.getRepExpectedDuration().toString();
						rd.setRepExpectedDuration(rep_exp_time);
						newValue = rd.getRepExpectedDuration().toString();
					}

					keyCodes.add(KEY_CODE_RD_REP_EXP_DURATION);
					oldValues.add(oldValue);
					newValues.add(newValue);

				}

				if (spIn.existsKey("ZIP_EXP_TIME")) {
					BigDecimal zip_exp_time = new BigDecimal(0);
					try {
						zip_exp_time = new BigDecimal(spIn.getAsString("ZIP_EXP_TIME"));
					}
					catch (NumberFormatException e) {
						MkkLogger.log(MkkLevel.WARN, "Rapor beklenen zaman aralığı olmadan tanımlanıyor.");
					}

					if (rd.getZipExpectedDuration() == null) {
						oldValue = "";
						rd.setZipExpectedDuration(zip_exp_time);
						newValue = rd.getZipExpectedDuration().toString();
					}
					else {
						oldValue = rd.getZipExpectedDuration().toString();
						rd.setZipExpectedDuration(zip_exp_time);
						newValue = rd.getZipExpectedDuration().toString();
					}

					keyCodes.add(KEY_CODE_RD_ZIP_EXP_DURATION);
					oldValues.add(oldValue);
					newValues.add(newValue);

				}

				if (spIn.existsKey("MAX_SCREEN_ROWS")) {
					int maxScreenRows = 0;
					try {
						maxScreenRows = Integer.parseInt(spIn.getAsString("MAX_SCREEN_ROWS"));
					}
					catch (NumberFormatException e) {
						ExceptionHandler.throwException(e);
					}

					oldValue = defMaxScreenRows;
					rd.setMaxScreenRows(maxScreenRows);
					newValue = Integer.toString(rd.getMaxScreenRows());

					if (!(defMaxScreenRows.equals(spIn.getAsString("MAX_SCREEN_ROWS")))) {
						keyCodes.add(KEY_CODE_RD_MAX_SCREEN_ROWS);
						oldValues.add(oldValue);
						newValues.add(newValue);
					}
				}

				if (spIn.existsKey("MAX_ZIP_QUERY_SIZE")) {
					int maxZipQuerySize = 0;
					try {
						maxZipQuerySize = Integer.parseInt(spIn.getAsString("MAX_ZIP_QUERY_SIZE"));
					}
					catch (NumberFormatException e) {
						ExceptionHandler.throwException(e);
					}

					oldValue = defMaxZipQuerySize;
					rd.setMaxZipQuerySize(maxZipQuerySize);
					newValue = Integer.toString(rd.getMaxZipQuerySize());

					if (!(defMaxZipQuerySize.equals(spIn.getAsString("MAX_ZIP_QUERY_SIZE")))) {
						keyCodes.add(KEY_CODE_RD_MAX_ZIP_QUERY_SIZE);
						oldValues.add(oldValue);
						newValues.add(newValue);
					}
				}

				if (spIn.existsKey("SQL_HINT")) {
					oldValue = rd.getSqlHint();
					rd.setSqlHint(spIn.getAsString("SQL_HINT"));
					newValue = rd.getSqlHint();

					keyCodes.add(KEY_CODE_RD_SQL_HINT);
					oldValues.add(oldValue);
					newValues.add(newValue);
				}
				if (spIn.existsKey("REPORT_TYPE")) {
					oldValue = rd.getReportType();
					rd.setReportType(spIn.getAsString("REPORT_TYPE"));
					newValue = rd.getReportType();

					keyCodes.add(KEY_CODE_RD_REPORT_TYPE);
					oldValues.add(oldValue);
					newValues.add(newValue);
				}
				if (spIn.existsKey("MKS_SERVICE_OID")) {
					oldValue = rd.getCustomService();
					rd.setCustomService(spIn.getAsString("MKS_SERVICE_OID"));
					newValue = rd.getCustomService();

					keyCodes.add(KEY_CODE_RD_MKS_SERVICE_OID);
					oldValues.add(oldValue);
					newValues.add(newValue);
				}
				if (spIn.existsKey("DATA_SOURCE_SERVICE")) {
					oldValue = rd.getDataSourceService();
					rd.setDataSourceService(spIn.getAsString("DATA_SOURCE_SERVICE"));
					newValue = rd.getDataSourceService();

					keyCodes.add(KEY_CODE_RD_DATA_SOURCE_SERVICE);
					oldValues.add(oldValue);
					newValues.add(newValue);
				}
				if (spIn.existsKey("FILE_TRANSFER") && spIn.get("FILE_TRANSFER").toBoolean()) {
					oldValue = rd.getReportType();
					rd.setReportType(spIn.getAsString("FTP_PARAM_OID"));
					newValue = rd.getReportType();

					keyCodes.add(KEY_CODE_RD_FTP_PARAM_OID);
					oldValues.add(oldValue);
//					newValues.add(newValue);
				}

				if (spIn.existsKey("MSG_FUNCTION")) {
					oldValue = "";
					MsgFunction msgFunction = new MsgFunctionModel().findByMsgFunction(spIn.getAsString("MSG_FUNCTION"));
					if (msgFunction == null)
						throw new KSPException(ErrorConstants.MF10_errorCode,
								spIn.getAsString("MSG_FUNCTION") + " isimli mesaj işlevi sistemde yer almıyor.");
					else {
						rd.setReportMsgFunction(msgFunction);
						keyCodes.add(KEY_CODE_RD_MSG_FUNCTION_OID);
						oldValues.add(oldValue);
						newValues.add(msgFunction.getMsgFunction());
					}
				}

				if (spIn.existsKey("CAN_POSTDATE")) {
					oldValue = rd.getCanPostDate() == null ? "0" : String.valueOf(rd.getCanPostDate());
					rd.setCanPostDate(new BigDecimal(spIn.getAsString("CAN_POSTDATE")));
					newValue = String.valueOf(rd.getCanPostDate());

					keyCodes.add(KEY_CODE_RD_CAN_POST_DATE);
					oldValues.add(oldValue);
					newValues.add(newValue);
				}

				if (spIn.existsKey("REPORT_FOOTER")) {
					oldValue = rd.getReportFooter();
					rd.setReportFooter(spIn.getAsString("REPORT_FOOTER"));
					newValue = rd.getReportFooter();

					keyCodes.add(KEY_CODE_RD_REPORT_FOOTER);
					oldValues.add(oldValue);
					newValues.add(newValue);
				}

				session.save(rd);

				// Loglama işlemini burada yap
				String logKeyCode = "";
				String logOldValue = "";
				String logNewValue = "";

				for (int i = 0; i < keyCodes.size(); i++) {
					logKeyCode = null == keyCodes.get(i) ? "" : keyCodes.get(i).toString();
					logOldValue = null == oldValues.get(i) ? "" : oldValues.get(i).toString();
					logNewValue = null == newValues.get(i) ? "" : newValues.get(i).toString();

					ReportUtil.insertReportDefLog(rd, logKeyCode, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null, logOldValue,
							logNewValue);
				}

				session.flush();

				ReportUtil.call_NOTIFICATION(spIn, spIn.getAsString("ORDER_INDEX"), ErrorConstants._0000_errorCode, "", false);

				CacheUtil.refreshCache(ReportDefinition.class);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
			ReportUtil.call_NOTIFICATION(spIn, spIn.getAsString("ORDER_INDEX"), "", e.toString(), true);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}
		
		return new SP();
	}

	/**
	 * Report_Definitions tablosundaki rapor tanımı kaydını siler
	 * 
	 * @param spIn input: - serviceName: COMMON_DELETE_REPORT_DEFINITIONS
	 * @return outBag
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.COMMON_DELETE_REPORT_DEFINITION)
	public SP deleteReportDef(SP spIn) throws KSPException {

		Session session = null;
		Iterator<?> it = null;
		String oldValue = "";
		String newValue = "";

		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı?
			 **/
			SP hasPrivilegeSP = new SP();
			hasPrivilegeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			hasPrivilegeSP.put("USER_CODE", spIn.getAsString("SENDER"));
			hasPrivilegeSP.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));
			hasPrivilegeSP.put("MSG_TYPE", spIn.getAsString("TYPE"));
			hasPrivilegeSP.put("MSG_PURPOSE", spIn.getAsString("PURPOSE"));

			hasPrivilegeSP = ServiceExecuter.execute(hasPrivilegeSP);

			if (!hasPrivilegeSP.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY33_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}

			// Mesajın hangi userdan geldiğini bul(mbr_user_code_oid çek)
			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spIn.getAsString("SENDER"));
			SP spServOut = ServiceExecuter.execute(spService);
			String mbrUserCodeOid = spServOut.getAsString("USER_OID");

			session = HibernateUtil.getSession();

			// Silinmek istenen kayıt report_definitions tablosunda var olan bir
			// kayıt olmalıdır.
			Query<ReportUserAuth> query = session.createQuery("select rd from ReportDefinition rd where rd.objid = :objid");

			query.setParameter("objid", spIn.getAsString("OBJID"));
			it = query.iterate();
			if (!it.hasNext()) {
				// Silinmek istenen kayıt report_definitions tablosunda yoksa bu
				// hatayı ver.
				throw new KSPException("Silinmek istenen kayıt tanımlı olmalıdır.");
			}
			else {

				// Silinmek istenen kaydı çek, kaydı sildikten sonra logunu at.
				ReportDefinition rd = (ReportDefinition) it.next();

				oldValue = rd.getRecordStatus();
				rd.setRecordStatus(KSPConstants.STATUS_DELETED);
				newValue = rd.getRecordStatus();

				ReportUtil.insertReportDefLog(rd, KEY_CODE_RD_RECORD_STATUS, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, null, oldValue, newValue);

				// Silinen kaydın ilgili kontrol tanımını da silmek için report_validators tablosundaki kaydını çek
				Query<ReportValidator> queryValidator = session.createQuery("select rv from ReportValidator rv where rv.reportDefinition.objid = :objid");

				queryValidator.setParameter("objid", spIn.getAsString("OBJID"));
				List<ReportValidator> rvList = queryValidator.list();

				for (int i = 0; i < rvList.size(); i++) {
					ReportValidator rv = rvList.get(i);

					oldValue = rv.getRecordStatus();
					rv.setRecordStatus(KSPConstants.STATUS_DELETED);
					newValue = rv.getRecordStatus();

					session.update(rv);

					ReportUtil.insertReportDefLog(rd, ReportValidatorOperation.KEY_CODE_RV_RECORD_STATUS, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null, rv,
							oldValue, newValue);
				}

				// Silinen kaydın ilgili alan tanımını da silmek için report_fields tablosundaki kaydını çek
				Query<ReportField> queryReportField = session.createQuery("select rf from ReportField rf  where rf.reportDefinition.objid = :objid");
				queryReportField.setParameter("objid", spIn.getAsString("OBJID"));
				List<ReportField> rfList = queryReportField.list();

				for (int i = 0; i < rfList.size(); i++) {
					ReportField rf = rfList.get(i);

					oldValue = rf.getRecordStatus();
					rf.setRecordStatus(KSPConstants.STATUS_DELETED);
					newValue = rf.getRecordStatus();

					session.update(rf);

					ReportUtil.insertReportDefLog(rd, ReportFieldOperation.KEY_CODE_RF_RECORD_STATUS, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, rf, null,
							oldValue, newValue);
				}

				// Silinen kaydın ilgili kullanıcı tanımını da silmek için report_user_auths tablosundaki kaydını çek
				Query<ReportUserAuth> queryReportUserAuth = session.createQuery("select ru from ReportUserAuth ru where ru.reportDefinition.objid = :objid");
				queryReportUserAuth.setParameter("objid", spIn.getAsString("OBJID"));
				List<ReportUserAuth> ruList = queryReportUserAuth.list();

				for (int i = 0; i < ruList.size(); i++) {
					ReportUserAuth ru = ruList.get(i);

					oldValue = ru.getRecordStatus();
					ru.setRecordStatus(KSPConstants.STATUS_DELETED);
					newValue = ru.getRecordStatus();

					session.update(ru);

					ReportUtil.insertReportDefLog(rd, ReportUserAuthOperation.KEY_CODE_RU_RECORD_STATUS, spIn.getAsString("MESSAGE_OID"), mbrUserCodeOid, null,
							null, oldValue, newValue);
				}

				session.update(rd);
				session.flush();

				ReportUtil.call_NOTIFICATION(spIn, spIn.getAsString("ORDER_INDEX"), ErrorConstants._0000_errorCode, "", false);
				CacheUtil.refreshCacheWithClear(ReportDefinition.class, spIn.getAsStringNotFound(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
			ReportUtil.call_NOTIFICATION(spIn, spIn.getAsString("ORDER_INDEX"), "", e.toString(), true);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}
		
		return new SP();
	}
}