/*
 * Created on 15.Kas.2006
 *
 */
package tr.com.mkk.ksp.common.report;

import java.math.BigDecimal;
import java.sql.Clob;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.common.BigDecimalFormatter;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.jasper.JasperSPConverter;
import tr.com.mkk.ksp.common.jasper.JasperSPConverterFactory;
import tr.com.mkk.ksp.common.orm.FTPParam;
import tr.com.mkk.ksp.common.report.orm.PostDatedReportRequest;
import tr.com.mkk.ksp.common.report.orm.RepCriteriaTitle;
import tr.com.mkk.ksp.common.report.orm.ReportDefinition;
import tr.com.mkk.ksp.common.report.orm.ReportField;
import tr.com.mkk.ksp.common.report.orm.ReportLog;
import tr.com.mkk.ksp.common.report.orm.ReportLogDetail;
import tr.com.mkk.ksp.common.report.orm.ReportValidator;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ReportDefinitionModel;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Common)
public class ReportExecuter extends AuroraScreenUI {

	public static final int CONTROL_SCREEN = 1;
	public static final int CONTROL_ZIP = 2;
	public static final int CONTROL_DW_SCREEN = 4;
	public static final int CONTROL_DW_ZIP = 8;

	@AuroraService(serviceName = AuroraServiceEnum.RPT_MKK_CREATE_REPORT)
	public static CSBag createReport(CSBag bagIn) throws CSException, KSPException {
		CSBag bagOut = null;
		SP sqlSP = null;
		SP messageSP = null;
		String repLogOid = null;
		SP updateSp = new SP();
		boolean isServiceCall = false;
		final String ZIP_FLAG = "1";

		try {
			boolean isPostDatedReportExecution = bagIn.existsBagKey("IS_POST_DATED_REPORT_EXECUTION");
			boolean zipReport = bagIn.existsBagKey("FROM") && bagIn.get("FROM").toString().equals(ZIP_FLAG);
			isServiceCall = bagIn.existsBagKey("IS_SERVICE") || bagIn.existsBagKey("IS_ONLINE");

			if (zipReport && !isServiceCall && !isPostDatedReportExecution)
				checkPostDatedReportDate();

			String reportName = bagIn.get("REPORT_NAME").toString();
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);
			if (null == reportInfo) {
				throw new KSPException(ErrorConstants.RP003_errorCode, reportName + " rapor tanımı bulunamadı, Rapor Tanımlama Ekranından kontrol ediniz.", new String[] { reportName });
			}

			if (!isServiceCall) {
				if (reportInfo.getReportDefinition() != null && reportInfo.getReportDefinition().getReportMsgFunction() != null
				        && reportInfo.getReportDefinition().getReportMsgFunction().getMsgFunction() != null)
					messageSP = ReportUtil.call_ACCESS_CONTROL_PROCESS_MESSAGE(bagIn, KSPConstants.REPORTS,
					        reportInfo.getReportDefinition().getReportMsgFunction().getMsgFunction(), null);
				else
					throw new KSPException(ErrorConstants.RP004_errorCode, reportName + " raporuna ait mesaj işlev tanımı bulunamadı, Rapor Tanımlama Ekranından kontrol ediniz.",
					        new String[] { reportName });
			}

			String userCode = bagIn.existsBagKey("USER_CODE") ? bagIn.get("USER_CODE").toString() : CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();

			SP spLog = new SP();
			SPUtil.copyCSBagIntoSP(bagIn, spLog);
			createReportParamWithTitles(spLog);

			String dataSource = null;

			int validateControlFlag = 0;

			Class<?> clazz = Class.forName(reportInfo.getReportDefinition().getReportClass());
			ReportIntf report = (ReportIntf) clazz.newInstance();

			dataSource = getDataSource(zipReport, bagIn, reportInfo);

			if (dataSource.equals(KSPConstants.RAPORDS)) {
				sqlSP = report.generateSQLString(bagIn);
				validateControlFlag = CONTROL_SCREEN;
			}
			else if (dataSource.equals(KSPConstants.ZIPRAPORDS)) {
				sqlSP = report.generateSQLString(bagIn);
				validateControlFlag = CONTROL_ZIP;
			}
			else {
				sqlSP = report.generateDWSQLString(bagIn);
				if (!zipReport)
					validateControlFlag = CONTROL_DW_SCREEN;
				else
					validateControlFlag = CONTROL_DW_ZIP;
			}

			if (bagIn.existsBagKey("REPORT_MESSAGE_ID"))
				sqlSP.put("REPORT_MESSAGE_ID", bagIn.get("REPORT_MESSAGE_ID").toString());

			if (bagIn.existsBagKey("REPORT_REASON"))
				sqlSP.put("REPORT_REASON", bagIn.get("REPORT_REASON").toString());

			// Rapor tanımında hint varsa ana sql'e ekleniyor..
			String sqlHint = reportInfo.getReportDefinition().getSqlHint();
			if (StringUtils.isNotEmpty(sqlHint)) {
				String sqlStr = sqlSP.get("SQL_STR").toString();
				sqlStr = sqlStr.replaceFirst("(?i)SELECT", "SELECT " + sqlHint + " ");
				sqlSP.put("SQL_STR", sqlStr);
			}
			if (!isServiceCall)
				sqlSP.put("USER_OID", messageSP.getAsString("USER_OID"));
			sqlSP.put("USERCODE", userCode);
			sqlSP.putSP("SCREEN_PARAMS", spLog);
			sqlSP.put("REPORT_NAME", reportName);
			sqlSP.put("DATA_SOURCE", dataSource);

			if (bagIn.existsBagKey("IS_SERVICE")) {
				sqlSP.put("CORE_ORGANIZATION_ID", bagIn.get("REQ_MBR_ID").toString());
				sqlSP.put("CORE_USERNAME", userCode);
				sqlSP.put("CLIENT_IP", "SERVICE_CALL");
			}
			else if (isPostDatedReportExecution) {
				sqlSP.put("CORE_ORGANIZATION_ID", bagIn.get("SENDER_MEMBER").toString());
				sqlSP.put("CORE_USERNAME", bagIn.get("SENDER").toString());
				sqlSP.put("CLIENT_IP", "ENGINE_CALL");
				sqlSP.put("IS_POST_DATED_REPORT_EXECUTION", "true");
			}
			else {
				sqlSP.put("CORE_ORGANIZATION_ID", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
				sqlSP.put("CORE_USERNAME", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
				if (bagIn.existsBagKey("CLIENT_IP"))
					sqlSP.put("CLIENT_IP", bagIn.get("CLIENT_IP").toString());
			}

			if (zipReport
			        && ZipReportUtil.checkIsZipReportExists(reportInfo.getReportDefinition().getObjid(), sqlSP.getAsString("CORE_ORGANIZATION_ID"), sqlSP.getAsString("USERCODE")))
				throw new KSPException(ErrorConstants.RP001_errorCode, "İlgili rapor için başka kullanıcı tarafından rapor sorgulanmaktadır, lütfen daha sonra tekrar deneyiniz.");

			sqlSP.put("REPORT_TYPE", zipReport ? KSPConstants.ZIP_RAPOR : KSPConstants.EKRAN_RAPOR);
			sqlSP.put("REPORT_PARAM_WITH_TITLES", spLog.getAsString("REPORT_PARAM_WITH_TITLES"));

			// Ileri tarihli rapor istegi kaydedilir.
			if (zipReport && !isServiceCall && !isPostDatedReportExecution && CSSession.getSession().existsSessionParameter(getReportRunDateSessionParameterName())) {
				addPostDatedReportRequest(reportInfo.getReportDefinition(), messageSP.getAsString("USER_OID"), new SP().impose(bagIn.expose()), sqlSP);
				CSSession.getSession().removeSessionParameter(getReportRunDateSessionParameterName());

				bagOut = new CSBag();
				bagOut.put("MESSAGE", KSPConstants.POSTDATED_ZIP_MESSAGE);

				return bagOut;
			}

			ArrayList<?> validators = reportInfo.getReportValidators();
			Object[] params = { bagIn, sqlSP };
			for (int i = 0; i < validators.size(); i++) {
				ReportValidator rpValidator = (ReportValidator) validators.get(i);
				if (validateControlFlag == (validateControlFlag & rpValidator.getControlFlag().intValue())) {
					Class<?> clazzRpValidator = Class.forName(rpValidator.getClassName());
					ReportValidatorIntf reportValidator = (ReportValidatorIntf) clazzRpValidator.newInstance();
					reportValidator.validate(params);
				}
			}

			SP spParam = new SP();
			spParam.putAll(sqlSP);

			if (bagIn.existsBagKey("IS_ONLINE") && bagIn.existsBagKey("MESSAGE_OID")) {
				sqlSP.put("MESSAGE_OID", bagIn.get("MESSAGE_OID").toString());
				sqlSP.put("IS_ONLINE", bagIn.get("IS_ONLINE").toString());
			}

			if (zipReport) {
				if (!bagIn.existsBagKey("REPORT_LOG_OID")) {
					sqlSP.put("REPORT_STATUS", KSPConstants.DURUM_ZIP_KUYRUKTA);
					sqlSP.setServiceName(MksServiceEnum.MKK_COMMON_CREATE_REPORT_LOG);
					sqlSP.putAll(ServiceExecuter.executeInNewTx(sqlSP));
				}
				else
					sqlSP.put("REPORT_LOG_OID", bagIn.get("REPORT_LOG_OID").toString());

				if (sqlSP.existsKey("SCREEN_PARAMS"))
					sqlSP.remove("SCREEN_PARAMS");

				repLogOid = sqlSP.getAsString("REPORT_LOG_OID");
				MkkLogger.log(MkkLevel.INFO, reportName + " zip raporu hazırlanıyor." + " ReportLogOid: " + repLogOid);
				if (StringUtils.equals(KSPConstants.REPORT_TYPE_CUSTOM, reportInfo.getReportDefinition().getReportType())
				        && StringUtils.isNotEmpty(reportInfo.getReportDefinition().getCustomService())) {

					SP zipSp = new SP();
					zipSp.setServiceName(MksServiceEnum.valueOf(reportInfo.getReportDefinition().getCustomService()));
					zipSp.put("REPORT_CLASS", reportInfo.getReportDefinition().getReportName());
					zipSp.putAll(sqlSP);
					zipSp.putAll(spParam);
					if (isPostDatedReportExecution)
						zipSp.put("MEMBER_ID", bagIn.get("SENDER_MEMBER").toString());
					else
						zipSp.put("MEMBER_ID", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
					zipSp.put("CUSTOM", true);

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

					bagOut = new CSBag();
					bagOut.put("MESSAGE", KSPConstants.ZIP_MESSAGE);
				}
				else
					bagOut = report.createZipReport(sqlSP);

			}
			else {

				sqlSP.setServiceName(MksServiceEnum.MKK_COMMON_CREATE_REPORT_LOG);
				sqlSP.put("REPORT_STATUS", KSPConstants.DURUM_ZIP_CALISIYOR);
				sqlSP.put("INSTANCE_NAME", ConfigurationFacade.getInstance().getProperty("serverName"));
				sqlSP = ServiceExecuter.executeInNewTx(sqlSP);
				repLogOid = sqlSP.getAsString("REPORT_LOG_OID");

				if (sqlSP.existsKey("SCREEN_PARAMS"))
					sqlSP.remove("SCREEN_PARAMS");

				MkkLogger.log(MkkLevel.INFO, reportName + " raporu ekrana hazırlanıyor. ReportLogOid: " + repLogOid);
				if (bagIn.existsBagKey("DISABLE_MAX_ROWS")) {
					sqlSP.put("DISABLE_MAX_ROWS", true);
				}
				bagOut = report.createReport(sqlSP);

				MkkLogger.log(MkkLevel.INFO, reportName + " raporu çalıştırılmıştır. ReportLogOid: " + repLogOid);

				if (StringUtils.equals(KSPConstants.REPORT_TYPE_CUSTOM, reportInfo.getReportDefinition().getReportType()))
					bagOut = fillReportCoreData(bagOut, reportInfo);

				if (bagOut.existsBagKey("REPORT_COUNT")) {
					if (bagOut.get("REPORT_COUNT").toBigDecimal().compareTo(BigDecimal.valueOf(0)) == 1) {
						bagOut.put("REPORT_STATUS", KSPConstants.DURUM_ZIP_TAMAMLANDI);
						bagOut.put("ERROR_DESC", KSPConstants.METIN_BASARILI);
					}
					else
						bagOut.put("REPORT_STATUS", KSPConstants.DURUM_ZIP_BOS);
				}
				else
					throw new IllegalArgumentException("REPORT_COUNT parameter is mandatory!");

				bagOut.put("REPORT_LOG_OID", sqlSP.getAsString("REPORT_LOG_OID"));

				SPUtil.copyCSBagIntoSP(bagOut, updateSp);
				updateSp.setServiceName(MksServiceEnum.MKK_COMMON_UPDATE_REPORT_LOG);
				ServiceExecuter.executeInNewTx(updateSp);

				MkkLogger.log(MkkLevel.INFO, reportName + " raporu oluşturuldu. ReportLogOid: " + repLogOid);

				if (StringUtils.isNotEmpty(reportInfo.getReportDefinition().getFtpParam())) {

					if (updateSp.getSize("CORE_DATA") == 0)
						throw new KSPException(ErrorConstants.U096_errorCode, "Rapor boştur");
					SP param = new SP();
					param.put("REPORT_MAX_SCREEN_ROWS", reportInfo.getReportDefinition().getMaxScreenRows());
					param.put("REPORT_MEMBER", sqlSP.getAsString("CORE_ORGANIZATION_ID"));
					param.put("REPORT_USER", userCode);
					param.put("REPORT_TITLE", reportName);
					param.putAll(spLog);

					String jrxmlRootPath = ConfigurationFacade.getInstance().getProperty("jrxmlRootPath", "", "report");
					String reportFile = reportName + ".jrxml";
					JasperSPConverter jasperSPConv = JasperSPConverterFactory.getInstance().getJasperSPConverter(jrxmlRootPath + reportFile);
					byte[] rpt = jasperSPConv.exportToPdf(jrxmlRootPath + reportFile, param, updateSp, "CORE_DATA");
					String orderIndex = "00000";

					Date date = new MKKDateTime(true).getTime();
					String fileName = MKKDateTimeUtil.formatAsMKKDate(date) + "_" + userCode + "_" + orderIndex + "_" + MKKDateTimeUtil.formatAsTime(date) + "_" + reportName + ".pdf";

					FileUtil.writeTextToFile(fileName, new String(rpt, KSPConstants.ENCODING_ISO_8859_9), null);
					FtpUtil.copyTempFileToFTP(FtpParams.valueOf(CacheHelper.getCacheByOid(reportInfo.getReportDefinition().getFtpParam(), FTPParam.class).getFtpParam()), fileName);
				}
			}
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.ERROR, "Rapor oluşturulurken hata alınmıştır. ReportLogOid: " + StringUtils.defaultString(repLogOid), ex);
			if (null != repLogOid) {
				String errorDesc = ex.getMessage();
				KSPException kspExc = new KSPException(ex);
				if (kspExc.getCode().equals(ErrorConstants.SYS0_errorCode)) {
					if (ex.getCause() != null) {
						if (ex.getCause().getCause() != null)
							errorDesc = Tools.stackTraceToString(ex.getCause().getCause());
						else
							errorDesc = Tools.stackTraceToString(ex.getCause());
					}
					else
						errorDesc = Tools.stackTraceToString(ex);

					MkkLogger.log(MkkLevel.ERROR, "Rapor oluşturulurken hata alınmıştır. ReportLogOid: " + StringUtils.defaultString(repLogOid) + ", ErrorDesc : " + errorDesc);
					if (errorDesc.length() > 4000)
						errorDesc = errorDesc.substring(0, 4000);
				}

				updateReportLog(repLogOid, KSPConstants.DURUM_ZIP_HATALI, errorDesc);
			}

			ExceptionHandler.throwCSException(ex);
		}
		return bagOut;
	}

	/**
	 * SERVICE_COMMON_CREATE_REPORT
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.SERVICE_COMMON_CREATE_REPORT)
	public SP createReportService(SP spin) throws KSPException {
		CSBag bagIn = SPUtil.copySPIntoCSBag(spin);
		if (!spin.existsAndNotBlank("FROM"))
			bagIn.put("FROM", "0");
		else
			bagIn.put("FROM", spin.getAsString("FROM"));
		bagIn.put("IS_SERVICE", true);
		bagIn.put("REQ_MBR_ID", spin.existsKey("REQ_MBR_ID") ? spin.getAsString("REQ_MBR_ID") : KSPConstants.MKK_CODE);
		bagIn.put("REPORT_MESSAGE_ID", spin.getAsStringNotFound("MESSAGE_ID"));

		CSBag bagOut = null;
		try {
			bagOut = createReport(bagIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		SP spOut = new SP();
		SPUtil.copyCSBagIntoSP(bagOut, spOut);
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_COMMON_EXECUTE_CREATE_REPORT)
	public SP executeCreateReport(SP spin) throws KSPException {
		CSBag bagIn = SPUtil.copySPIntoCSBag(spin);
		CSBag bagOut = null;
		try {
			bagOut = createReport(bagIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		SP spOut = new SP();
		SPUtil.copyCSBagIntoSP(bagOut, spOut);

		return spOut;
	}

	private static void updateReportLog(String repLogOid, String status, String errorDesc) {
		SP sp = new SP();
		sp.put("REPORT_LOG_OID", repLogOid);
		sp.put("REPORT_STATUS", status);
		sp.put("ERROR_DESC", errorDesc);
		sp.setServiceName(MksServiceEnum.MKK_COMMON_UPDATE_REPORT_LOG);
		try {
			ServiceExecuter.executeInNewTx(sp);
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}
	}

	/**
	 * MKK_COMMON_GET_REPORT_DEFINITION
	 * 
	 * @param bagIn REPORT_NAME
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_REPORT_DEFINITION)
	public static CSBag getReportDefinition(CSBag bagIn) throws CSException {
		CSBag bagOut = new CSBag();
		try {
			String reportName = bagIn.get("REPORT_NAME").toString();
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);
			if (null == reportInfo)
				ExceptionHandler.throwCSException(reportName + " rapor tanımı bulunamadı, Rapor Tanımlama Ekranından kontrol ediniz.");

			ReportDefinition reportDefinition = reportInfo.getReportDefinition();
			bagOut.put("MAX_SCREEN_ROWS", reportDefinition.getMaxScreenRows());
			bagOut.put("REPORT_MAX_SCREEN_ROWS", reportDefinition.getMaxScreenRows());
			bagOut.put("REPORT_MESSAGE", reportDefinition.getReportFooter());
			bagOut.put("REPORT_CODE", reportDefinition.getReportName());
			bagOut.put("REPORT_CLASS", reportDefinition.getReportClass());
			bagOut.put("REPORT_TITLE", reportDefinition.getReportDesc());
			bagOut.put("REPORT_DATASOURCE", StringUtils.isEmpty(reportDefinition.getDataSource()) ? reportDefinition.getZipDataSource() : reportDefinition.getDataSource());

		}
		catch (Exception e) {
			handleException(e);
		}

		return bagOut;
	}

	/**
	 * MKK_COMMON_IS_TEST_USER
	 * 
	 * @param bagIn
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_IS_TEST_USER, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_COMMON_IS_TEST_USER)
	public static CSBag isTestUser(CSBag bagIn) throws CSException {
		CSBag bagOut = new CSBag();
		Session session = null;
		List<?> list = null;
		try {
			String mbrClassCode = bagIn.get("MEMBER_CLASS").toString();
			String mbrId = bagIn.get("MEMBER_ID").toString();

			session = HibernateUtil.getSession();

			if (KSPConstants.MBR_CLASS_ARACI_KURUM.equals(mbrClassCode)) {
				Query<?> query = session.createQuery(" select m from Member m " +
				        "where m.mbrId = :mbr_id " +
				        "and m.custdClass = :custd_class ");

				query.setParameter("mbr_id", mbrId);
				query.setParameter("custd_class", KSPConstants.ARACI_KURULUS_ANA_YETKILISI);
				list = query.list();
			}
			else if (KSPConstants.mbrClass_Ihrac.equals(mbrClassCode)) {
				Query<?> query = session.createQuery(" select m from Member m, MbrIssueClass mbr_ic " +
				        "where mbr_ic.member = m.objid " +
				        "and m.mbrId = :mbr_id " +
				        "and mbr_ic.test = :test ");

				query.setParameter("mbr_id", mbrId);
				query.setParameter("test", KSPConstants.EVET);
				list = query.list();
			}

			if (list != null && list.size() > 0) {
				bagOut.put("IS_TEST_USER", "1");
			}
			else
				bagOut.put("IS_TEST_USER", "0");

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwCSException(e.toString());
		}

		return bagOut;
	}

	/**
	 * MKK_COMMON_ASK_PRIVALAGE_FOR_MBR_USER_TYPE
	 * 
	 * @param bagIn USER_CODE, REPORT_NAME
	 * @return CSBag HAS_PRIVALAGE
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_ASK_PRIVILEGE_FOR_MBR_USER_TYPE)
	public static CSBag getMbrUserTypeAuth(CSBag bagIn) throws CSException {
		CSBag bagOut = new CSBag();
		bagOut.put("HAS_PRIVILEGE", false);
		Session session = null;
		try {
			String userCode = bagIn.get("USER_CODE").toString();
			String reportName = bagIn.get("REPORT_NAME").toString();
			String mbrId = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

			SP sp = new SP();
			sp.put("USER_CODE", userCode);
			sp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			SP userSP = ServiceExecuter.execute(sp);

			String userType = userSP.getAsString("USER_TYPE");
			String userMbrIdOid = userSP.getAsString("MBR_ID_OID");

			sp = new SP();
			sp.put("OID", userMbrIdOid);
			sp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			SP mbrSP = ServiceExecuter.execute(sp);

			if (!mbrId.equals(mbrSP.getAsString("MBR_ID"))) {
				return bagOut;
			}

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(" select auth from ReportUserAuth auth " +
			        "where auth.mbrUserType.userMbrType = :mbrUserType " +
			        "and auth.reportDefinition.reportName = :reportName ");

			query.setParameter("reportName", reportName);
			query.setParameter("mbrUserType", userType);
			List<?> list = query.list();
			if (list.size() > 0) {
				bagOut.put("HAS_PRIVILEGE", true);
			}

		}
		catch (Exception e) {
			handleException(e);
		}

		return bagOut;
	}

	/**
	 * MKK_COMMON_ASK_REPORT_PRIVALAGE_FOR_MBR_USER_TYPE
	 * 
	 * @param spIn{USER_CODE,REPORT_NAME}
	 * @return SP{HAS_PRIVALAGE}
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_COMMON_ASK_REPORT_PRIVALAGE_FOR_MBR_USER_TYPE)
	public SP getMbrUserTypeAuthentication(SP spIn) throws KSPException {

		CSBag bagIn = SPUtil.copySPIntoCSBag(spIn);
		CSBag bagOut = null;
		try {
			bagOut = getMbrUserTypeAuth(bagIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		SP spOut = new SP();
		SPUtil.copyCSBagIntoSP(bagOut, spOut);
		return spOut;
	}

	public static SP createReportParamWithTitles(SP spin) {
		StringBuilder reportParamWithTitles = new StringBuilder();
		ConcurrentHashMap<String, Object> params = spin.getInternalHashMap();
		for (Object entries : params.entrySet()) {
			Map.Entry<?, ?> entry = (Map.Entry<?, ?>) entries;
			RepCriteriaTitle fieldTitle = ReportCriteriaTitleUtil.getReportCriteriaTitleMapping(entry.getKey().toString());
			String title = entry.getKey().toString();
			boolean ignoreField = false;
			if (null != fieldTitle) {
				title = fieldTitle.getCriteriaName();
				ignoreField = KSPConstants.REPORT_FIELD_TITLE_IGNORE.equals(fieldTitle.getIgnore()) ? true : false;
			}

			if (!ignoreField) {
				reportParamWithTitles.append(title);
				reportParamWithTitles.append("=\"");
				reportParamWithTitles.append(entry.getValue());
				reportParamWithTitles.append("\" ");
			}

		}

		spin.put("REPORT_PARAM_WITH_TITLES", reportParamWithTitles.toString());
		return spin;
	}

	/**
	 * MKK_COMMON_CREATE_REPORT_LOG
	 * 
	 * @param spin
	 * @param REPORT_ID,REPORT_PARAM_WITH_TITLES
	 * @param CORE_ORGANIZATION_ID, CORE_USERNAME, REPORT_TYPE
	 * @return REPORT_LOG_OID
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.MKK_COMMON_CREATE_REPORT_LOG)
	public SP createReportLog(SP spin) throws KSPException {
		SP spOut = new SP();
		Session session = null;
		String clientIP = "";
		try {

			session = HibernateUtil.getSession();
			String reportName = spin.getAsString("REPORT_NAME");
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);

			String mbrId = spin.getAsString("CORE_ORGANIZATION_ID");
			String userName = spin.getAsString("CORE_USERNAME");
			Clob criterias = HibernateUtil.stringToClob(spin.getAsString("REPORT_PARAM_WITH_TITLES"));
			String instanceName = spin.getAsStringNotFound("INSTANCE_NAME");
			String reportStatus = spin.existsKey("REPORT_STATUS") ? spin.getAsString("REPORT_STATUS") : KSPConstants.DURUM_ZIP_HATALI;
			if (spin.existsAndNotBlank("CLIENT_IP"))
				clientIP = spin.getAsString("CLIENT_IP");

			SP mbrSp = new SP();
			mbrSp.put("MEMBER_ID", mbrId);
			mbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			mbrSp = ServiceExecuter.execute(mbrSp);

			ReportLog reportLog = new ReportLog();

			if (!spin.existsKey("USER_OID")) {
				SP userSp = new SP();
				userSp.put("USER_CODE", userName);
				userSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
				userSp = ServiceExecuter.execute(userSp);
				reportLog.setUserOid(userSp.getAsString("USER_OID"));
			}
			else {
				reportLog.setUserOid(spin.getAsString("USER_OID"));
			}

			if (spin.existsKey("REPORT_REASON")) {
				if( StringUtils.isNotBlank(spin.getAsString("REPORT_REASON")) && spin.getAsString("REPORT_REASON").length() < 8)
					throw new KSPException(ErrorConstants.RP010_errorCode, reportName + " Rapor Nedeni alanı en az 8 karakter olmalıdır", new String[] { reportName });	
				
				reportLog.setReason(spin.getAsString("REPORT_REASON"));
			}

			reportLog.setRequestContent(HibernateUtil.stringToClob(spin.getAsString("SCREEN_PARAMS")));
			reportLog.setCriterias(criterias);
			reportLog.setRepStartDate(new MKKDateTime().getDateTime());
			reportLog.setMbrIdOid(mbrSp.getAsString("MBR_OID"));
			reportLog.setReportType(spin.getAsString("REPORT_TYPE"));
			reportLog.setReportDefinition(reportInfo.getReportDefinition());
			if (spin.existsKey("IS_POST_DATED_REPORT_REQUEST"))
				reportLog.setReportStatus(KSPConstants.DURUM_ZIP_ILERI);
			else
				reportLog.setReportStatus(reportStatus);

			reportLog.setClientIp(clientIP);
			if (StringUtils.isNoneBlank(instanceName))
				reportLog.setInstanceName(instanceName);

			if (spin.existsAndNotEmpty("SQL_STR"))
				reportLog.setReportSql(HibernateUtil.stringToClob(spin.getAsString("SQL_STR")));
			else
				reportLog.setReportSql(HibernateUtil.stringToClob(" "));

			session.save(reportLog);
			session.flush();

			spOut.put("REPORT_LOG_OID", reportLog.getObjid());
			spOut.putAll(spin);

		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}

		return spOut;
	}

	/**
	 * MKK_COMMON_UPDATE_REPORT_LOG
	 * 
	 * @param spin
	 * @param REPORT_LOG_OID,REPORT_STATUS
	 * @return
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.MKK_COMMON_UPDATE_REPORT_LOG)
	public SP updateReportLog(SP spin) throws KSPException {
		try {
			String reportLogOid = spin.getAsString("REPORT_LOG_OID");
			String reportStatus = spin.getAsString("REPORT_STATUS");
			String errorDesc = spin.existsKey("ERROR_DESC") ? spin.getAsString("ERROR_DESC") : "";

			Session session = HibernateUtil.getSession();
			ReportLog reportLog = session.get(ReportLog.class, reportLogOid);

			if (reportLog.getReportStatus().equals(KSPConstants.DURUM_ZIP_HATALI))
				throw new KSPException(ErrorConstants.SYS0_errorCode, reportLogOid + " kaydi bir defa islendi, tekrar islenemez.");

			if (reportStatus.equals(KSPConstants.DURUM_ZIP_KUYRUKTA)) {
				reportLog.setQueueDate(new MKKDateTime().getDateTime());
			}

			if (reportStatus.equals(KSPConstants.DURUM_ZIP_HATALI) || reportStatus.equals(KSPConstants.DURUM_ZIP_BOS)
			        || reportStatus.equals(KSPConstants.DURUM_ZIP_TAMAMLANDI)) {
				reportLog.setRepEndDate(new MKKDateTime().getDateTime());
			}

			if (spin.existsAndNotEmpty("SQL_STR"))
				reportLog.setReportSql(HibernateUtil.stringToClob(spin.getAsString("SQL_STR")));

			if (spin.existsAndNotEmpty("INSTANCE_NAME"))
				reportLog.setInstanceName(spin.getAsString("INSTANCE_NAME"));

			if (spin.existsKey("REPORT_COUNT")) {
				reportLog.setReportCount(new BigDecimal(spin.getAsString("REPORT_COUNT")));

				if (reportLog.getReportType().equals(KSPConstants.EKRAN_RAPOR) && reportLog.getReportCount().compareTo(BigDecimal.ZERO) > 0) {
					spin.remove("ERROR_DESC");
					spin.remove("ERROR_REPORT_STATUSDESC");
					spin.remove("CORE_TRANSACTION_ID");
					spin.remove("REPORT_LOG_OID");
					spin.remove("REPORT_COUNT");
					spin.remove("EXEC_BEAN_NAME");
					spin.remove("REPORT_STATUS");
					reportLog.setReportResult(HibernateUtil.stringToClob(spin.convertSPToXml()));
				}
			}

			reportLog.setReportStatus(reportStatus);
			reportLog.setErrorDesc(errorDesc);
			session.update(reportLog);
			session.flush();

			if (reportStatus.equals(KSPConstants.DURUM_ZIP_HATALI) || reportStatus.equals(KSPConstants.DURUM_ZIP_BOS)
			        || reportStatus.equals(KSPConstants.DURUM_ZIP_TAMAMLANDI)) {
				Iterator<?> detIter = reportLog.getReportLogDetails().iterator();
				while (detIter.hasNext()) {
					ReportLogDetail repLogDetail = (ReportLogDetail) detIter.next();
					repLogDetail.setStatus(reportStatus);
					session.update(repLogDetail);
					session.flush();
				}
			}

		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, "Error on update report log status : " + Tools.stackTraceToString(ex));
			ExceptionHandler.throwException(ex);
		}

		return new SP();
	}

	/**
	 * MKK_COMMON_UPDATE_REPORT_LOG_FOR_MDB_EXCEPTION
	 * 
	 * @param spin
	 * @param REPORT_LOG_OID,REPORT_STATUS
	 * @return
	 */
	@MksService(serviceName = MksServiceEnum.MKK_COMMON_UPDATE_REPORT_LOG_FOR_MDB_EXCEPTION)
	public SP updateReportLogForMdb(SP spin) throws KSPException {
		try {
			String reportLogOid = spin.getAsString("REPORT_LOG_OID");
			String reportStatus = spin.getAsString("REPORT_STATUS");
			String errorDesc = spin.existsKey("ERROR_DESC") ? spin.getAsString("ERROR_DESC") : "";

			Session session = HibernateUtil.getSession();

			ReportLog reportLog = session.get(ReportLog.class, reportLogOid);

			if (reportStatus.equals(KSPConstants.DURUM_ZIP_KUYRUKTA)) {
				reportLog.setQueueDate(new MKKDateTime().getDateTime());
			}
			if (reportStatus.equals(KSPConstants.DURUM_ZIP_HATALI) || reportStatus.equals(KSPConstants.DURUM_ZIP_BOS)
			        || reportStatus.equals(KSPConstants.DURUM_ZIP_TAMAMLANDI)) {
				reportLog.setRepEndDate(new MKKDateTime().getDateTime());
			}
			if (spin.existsKey("REPORT_COUNT"))
				reportLog.setReportCount(new BigDecimal(spin.getAsString("REPORT_COUNT")));
			if (spin.existsAndNotEmpty("SQL_STR"))
				reportLog.setReportSql(HibernateUtil.stringToClob(spin.getAsString("SQL_STR")));
			reportLog.setReportStatus(reportStatus);
			reportLog.setErrorDesc(errorDesc);
			session.update(reportLog);
			session.flush();

			Iterator<?> detIter = reportLog.getReportLogDetails().iterator();
			while (detIter.hasNext()) {
				ReportLogDetail repLogDetail = (ReportLogDetail) detIter.next();
				repLogDetail.setStatus(reportStatus);
				session.update(repLogDetail);
				session.flush();
			}
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, "Error on update report log status : " + Tools.stackTraceToString(ex));
			ExceptionHandler.throwException(ex);
		}

		return null;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_PUT_REPORT_RUN_DATE_TO_SESSION)
	public static CSBag putReportRunDateToSession(CSBag bagIn) throws CSException {
		CSBag bagOut = new CSBag();
		try {
			if (bagIn.get("IS_POSTDATED").toBoolean() == false) {
				CSSession.getSession().removeSessionParameter(getReportRunDateSessionParameterName());
			}
			else {
				String reportRunDateStr = bagIn.get("REP_RUN_DATE").toString();
				String reportRunHourStr = bagIn.get("REP_RUN_HOUR").toString();
				String reportRunMinuteStr = bagIn.get("REP_RUN_MINUTE").toString();
				if (!StringUtils.isEmpty(reportRunDateStr) && !StringUtils.isEmpty(reportRunHourStr) && !StringUtils.isEmpty(reportRunMinuteStr)) {
					CSSession.getSession().setSessionParameter(getReportRunDateSessionParameterName(), reportRunDateStr.concat(reportRunHourStr).concat(reportRunMinuteStr).concat("00"));
				}
			}

			CSSession.getSession().setSessionParameter(getIsReportPostdatedSessionParameterName(), bagIn.get("IS_POSTDATED"));
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return bagOut;
	}

	public static void checkPostDatedReportDate() throws CSException {
		boolean isPostDatedChecked = false;
		if (CSSession.getSession().existsSessionParameter(getIsReportPostdatedSessionParameterName()))
			isPostDatedChecked = CSSession.getSession().getSessionParameter(getIsReportPostdatedSessionParameterName()).toBoolean();

		if (isPostDatedChecked && !CSSession.getSession().existsSessionParameter(getReportRunDateSessionParameterName()))
			ExceptionHandler.throwCSException("Çalışma zamanını tarih ve saat olarak giriniz.");
	}

	public static CSBag fillReportCoreData(CSBag bagIn, ReportInfo reportInfo) throws CSException, KSPException {
		SP spIn = new SP();
		SPUtil.copyCSBagIntoSP(bagIn, spIn);
		try {
			int rowRp = 0;

			for (int row = 0; row < spIn.getSize("CORE_DATA"); row++) {
				if (rowRp > reportInfo.getReportDefinition().getMaxScreenRows()) {
					break;
				}
				for (int i = 0; i < reportInfo.getReportFields().size(); i++) {
					ReportField reportField = (ReportField) reportInfo.getReportFields().get(i);
					String fieldValue = spIn.getAsString("CORE_DATA", row, reportField.getFieldName());
					if (KSPConstants.REPORT_FIELD_NUMERIC_FORMAT.equals(reportField.getNumericFormatted())) {

						if (null != fieldValue)
							bagIn.put("CORE_DATA", row, KSPConstants.REPORT_FIELD_NUMERIC_FORMAT_PREFIX + reportField.getFieldTitle(), fieldValue);
						else
							bagIn.put("CORE_DATA", row, KSPConstants.REPORT_FIELD_NUMERIC_FORMAT_PREFIX + reportField.getFieldTitle(), 0);

						if (StringUtils.isNotBlank(fieldValue)) {
							if (new BigDecimal(fieldValue).compareTo(new BigDecimal(0)) != 0) {
								int scale = null != reportField.getScale() ? reportField.getScale().intValue() : KSPConstants.REPORT_FIELD_DEFAULT_SCALE;
								fieldValue = BigDecimalFormatter.getInstance().getTRFormattedValue(fieldValue, scale);
							}
							else if (new BigDecimal(fieldValue).compareTo(new BigDecimal(0)) == 0) {
								fieldValue = "0";
							}
						}
						else
							fieldValue = "";
					}
					bagIn.put("CORE_DATA", row, reportField.getFieldTitle(), fieldValue);
				}

				rowRp++;
			}
			bagIn.put("REPORT_COUNT", spIn.getSize("CORE_DATA"));

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwCSException(e.toString());
		}
		return bagIn;
	}

	/**
	 * Ileri tarihli rapor isteklerinin calistirilmasini saglar Motor tarafindan kullanilmaktadir.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_COMMON_PROCESS_POSTDATED_REPORT_REQUESTS)
	public SP processPostDatedReportRequests(SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<PostDatedReportRequest> query = session.createQuery(
			        "select postDatedReportRequest from PostDatedReportRequest postDatedReportRequest where postDatedReportRequest.opStat = :opStat and postDatedReportRequest.runDate < :today order by postDatedReportRequest.runDate");
			query.setParameter("opStat", KSPConstants.OP_STAT_GIRIS);
			query.setParameter("today", new MKKDateTime().getDateTime());
			query.setMaxResults(Integer.parseInt(spIn.getAsString("MAX_QUERY_COUNT")));

			List<PostDatedReportRequest> list = query.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, list.size());

			SP serviceInput;
			String objid;
			for (PostDatedReportRequest postDatedReportRequest : list) {
				objid = postDatedReportRequest.getObjid();
				try {
					MkkLogger.log(MkkLevel.WARN, objid + " objid'li rapor istegi islenmeye baslamistir.");
					serviceInput = new SP().impose(HibernateUtil.clobToString(postDatedReportRequest.getRequestContent()).toCharArray());
					serviceInput.put("REPORT_LOG_OID", postDatedReportRequest.getReportLogOid());
					serviceInput.put("SENDER_MEMBER", CacheHelper.getCacheByOid(postDatedReportRequest.getMbrIdOid(), Member.class).getMbrId());
					serviceInput.put("SENDER", ((MbrUser) session.get(MbrUser.class, postDatedReportRequest.getMbrUserCodeOid())).getMbrUsercode());
					serviceInput.put("USER_CODE", serviceInput.get("SENDER"));

					serviceInput.put("IS_POST_DATED_REPORT_EXECUTION", "true");
					serviceInput.setServiceName(MksServiceEnum.SERVICE_COMMON_EXECUTE_CREATE_REPORT);
					ServiceExecuter.executeInNewTx(serviceInput);
					MkkLogger.log(MkkLevel.WARN, objid + " objid'li rapor istegi calistirilmistir.");

					postDatedReportRequest.setOpStat(KSPConstants.OP_STAT_TAMAM);
					session.update(postDatedReportRequest);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, objid + " objid'li rapor istegi hata almistir !", e);

					postDatedReportRequest.setOpStat(KSPConstants.DURUM_ZIP_HATALI);
					session.update(postDatedReportRequest);
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}

		return null;
	}

	private static String getReportRunDateSessionParameterName() throws CSException {
		String appenderChar = "_";
		StringBuilder sb = new StringBuilder();
		sb.append("REPORT_RUN_DATE");
		sb.append(appenderChar);
		sb.append(CSSession.getSession().getSessionParameter("CORE_PAGE_NAME").toString());
		sb.append(appenderChar);
		sb.append(CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());

		return sb.toString();
	}

	private static String getIsReportPostdatedSessionParameterName() throws CSException {
		String appenderChar = "_";
		StringBuilder sb = new StringBuilder();
		sb.append("REPORT_IS_POSTDATED");
		sb.append(appenderChar);
		sb.append(CSSession.getSession().getSessionParameter("CORE_PAGE_NAME").toString());
		sb.append(appenderChar);
		sb.append(CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());

		return sb.toString();
	}

	private static void addPostDatedReportRequest(ReportDefinition reportDefinition, String userCodeOid, SP spIn, SP logSP) throws KSPException {
		try {
			Date reportRunDate = MKKDateTimeUtil.parseMKKDateTimeFormattedString(CSSession.getSession().getSessionParameter(getReportRunDateSessionParameterName()).toString());
			if (reportRunDate.compareTo(new MKKDateTime().getDateTime()) < 1)
				throw new KSPException(ErrorConstants.RP005_errorCode, "Çalışma zamanı geçmiş tarihli olamaz.");

			if (!MKKDateTimeUtil.isEqualsDate(new MKKDateTime(reportRunDate), new MKKDateTime(true)) && !reportDefinition.canPostDate())
				throw new KSPException(ErrorConstants.RP002_errorCode, "İleri tarihli rapor alınamaz.", new String[] { reportDefinition.getReportName() });

			// Log atiyoruz
			logSP.put("IS_POST_DATED_REPORT_REQUEST", "true");
			logSP.setServiceName(MksServiceEnum.MKK_COMMON_CREATE_REPORT_LOG);
			SP logSPOut = ServiceExecuter.executeInNewTx(logSP);

			PostDatedReportRequest postDatedReportRequest = new PostDatedReportRequest();
			postDatedReportRequest.setReportDefinition(reportDefinition);
			postDatedReportRequest.setRunDate(reportRunDate);
			postDatedReportRequest.setMbrUserCodeOid(userCodeOid);
			postDatedReportRequest.setOpStat(KSPConstants.OP_STAT_GIRIS);
			postDatedReportRequest.setRequestContent(HibernateUtil.stringToClob(new String(spIn.expose())));
			postDatedReportRequest.setReportLogOid(logSPOut.getAsString("REPORT_LOG_OID"));

			String mbrId;
			if (spIn.existsKey("IS_SERVICE"))
				mbrId = spIn.get("REQ_MBR_ID").toString();
			else
				mbrId = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

			SP mbrSp = new SP();
			mbrSp.put("MEMBER_ID", mbrId);
			mbrSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			mbrSp = ServiceExecuter.execute(mbrSp);

			postDatedReportRequest.setMbrIdOid(mbrSp.getAsString("MBR_OID"));

			HibernateUtil.getSession().save(postDatedReportRequest);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, null, e);
			ExceptionHandler.throwException(e);
		}
	}

	private static String getDataSource(boolean zipReport, CSBag bagIn, ReportInfo reportInfo) throws KSPException {
		String dataSource = "";
		try {

			if (zipReport) {
				if (StringUtils.isNotEmpty(reportInfo.getReportDefinition().getZipDataSource()))
					dataSource = reportInfo.getReportDefinition().getZipDataSource();
				else {
					if (StringUtils.isNotEmpty(reportInfo.getReportDefinition().getDataSourceService())) {
						SP spDataSource = new SP();
						SPUtil.copyCSBagIntoSP(bagIn, spDataSource);
						spDataSource.setServiceName(MksServiceEnum.valueOf(reportInfo.getReportDefinition().getDataSourceService()));
						spDataSource = ServiceExecuter.execute(spDataSource);
						dataSource = spDataSource.existsKey("DATA_SOURCE") ? spDataSource.getAsString("DATA_SOURCE") : KSPConstants.ZIPRAPORDS;

					}
					else
						dataSource = bagIn.existsBagKey("DATA_SOURCE") && StringUtils.equals(bagIn.get("DATA_SOURCE").toString(), KSPConstants.VERADS) ? bagIn.get("DATA_SOURCE").toString()
						        : KSPConstants.ZIPRAPORDS;
				}
			}
			else {
				if (StringUtils.isNotEmpty(reportInfo.getReportDefinition().getDataSource()))
					dataSource = reportInfo.getReportDefinition().getDataSource();
				else {
					if (StringUtils.isNotEmpty(reportInfo.getReportDefinition().getDataSourceService())) {
						SP spDataSource = new SP();
						SPUtil.copyCSBagIntoSP(bagIn, spDataSource);
						spDataSource.setServiceName(MksServiceEnum.valueOf(reportInfo.getReportDefinition().getDataSourceService()));
						spDataSource = ServiceExecuter.execute(spDataSource);
						dataSource = spDataSource.existsKey("DATA_SOURCE") ? spDataSource.getAsString("DATA_SOURCE") : KSPConstants.RAPORDS;
					}
					else
						dataSource = bagIn.existsBagKey("DATA_SOURCE") && StringUtils.equals(bagIn.get("DATA_SOURCE").toString(), KSPConstants.VERADS) ? bagIn.get("DATA_SOURCE").toString()
						        : KSPConstants.ZIPRAPORDS;
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, null, e);
			ExceptionHandler.throwException(e);
		}

		return dataSource;
	}
}