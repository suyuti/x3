package tr.com.mkk.ksp.common.report;

import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REPORT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REP_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_STATUS_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_USER_OID;

import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.cache.model.ReportInfo;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.InfoMessageUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.FTPParam;
import tr.com.mkk.ksp.common.report.orm.ReportLog;
import tr.com.mkk.ksp.common.report.orm.ReportLogDetail;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MbrUserModel;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.ReportDefinitionModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 */
@Component(name = MksComponent.Common)
public class ZipReportUtil {

	@MksService(serviceName = MksServiceEnum.SERVICE_COMMON_NEW_ZIP_REPORT_DETAIL)
	public SP process_new_zip_report_detail(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();

		try {
			session = HibernateUtil.getSession();

			ReportLogDetail rdl = new ReportLogDetail();

			String reportName = inSp.getAsString("REPORT_CLASS");
			ReportInfo reportInfo = new ReportDefinitionModel().findByReportName(reportName);
			if (null == reportInfo) {
				throw new KSPException(ErrorConstants.SYS0_errorCode,
						reportName + " rapor tanımı bulunamadı, Rapor Tanımlama Ekranından kontrol ediniz.");
			}

			if (!inSp.existsKey("REPORT_LOG_OID"))
				throw new KSPException(ErrorConstants.SYS0_errorCode,
						reportName + " rapor log kaydi bulunamadi, Parametreyi gonderdiginize emin olunuz.");

			rdl.setReportFilePath(inSp.getAsString("REPORT_PATH"));

			rdl.setReportLog((ReportLog) session.get(ReportLog.class, inSp.getAsString("REPORT_LOG_OID")));

			rdl.setReportFileName(inSp.getAsString("REPORT_NAME"));

			rdl.setStatus(inSp.getAsString("STATUE"));

			session.save(rdl);
			session.flush();

			outSp.put("ZIP_OID", rdl.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_COMMON_DELETE_ZIP_REPORT)
	public SP process_delete_zip_report(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();
		String objId = "";

		try {
			session = HibernateUtil.getSession();

			if (inSp.existsKey("OBJID") && !inSp.getAsString("OBJID").equals("")) {
				objId = inSp.getAsString("OBJID");
				ReportLog repLog = session.get(ReportLog.class, objId, LockOptions.UPGRADE.setTimeOut(LockOptions.NO_WAIT));
				repLog.setReportStatus(KSPConstants.DURUM_ZIP_SILINDI);
				session.update(repLog);
				session.flush();
				Iterator<?> detIter = repLog.getReportLogDetails().iterator();
				while (detIter.hasNext()) {
					ReportLogDetail repLogDetail = (ReportLogDetail) detIter.next();
					repLogDetail.setStatus(KSPConstants.DURUM_ZIP_SILINDI);
					session.update(repLogDetail);
					session.flush();
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;
	}

	public static void createZipFiles(SP spIn, ReportInfo reportInfo, int kayitSayisi, String strBaslik, ArrayList<String> lines, boolean sendNotif) throws KSPException {

		String fileUniqueName = null;
		String dataFileName = null;
		String reportLogOid = null;
		String tempDir = null;
		int MAXZIPENTRIES = 0;
		String zipFileName = null;
		String zipExt = null;
		String fileName = null;
		String fileExt = null;

		try {
			String mbrId = spIn.getAsString("MEMBER_ID");
			String reportName = spIn.getAsString("REPORT_NAME");
			reportLogOid = spIn.getAsString("REPORT_LOG_OID");
			if (reportInfo != null) {
				zipFileName = reportInfo.getReportDefinition().getFileName();
				fileName = zipFileName;
				zipExt = reportInfo.getReportDefinition().getZipFileExt();
				fileExt = reportInfo.getReportDefinition().getFileExt();
				MAXZIPENTRIES = reportInfo.getReportDefinition().getMaxZipRows();
			}
			else {
				throw new KSPException(ErrorConstants.SYS0_errorCode, reportName + " rapor tanimi bulunamamistir.");
			}

			HashMap<String, String> tempFileMap = new HashMap<String, String>();
			String delimiter = "_";

			
			if (sendNotif) {
				fileUniqueName = mbrId + delimiter
						+ String.valueOf(new MKKDateTime(true).toDateString() + delimiter + HibernateUtil.sequenceGenerator(KSPConstants.SEQ_ZIP_REPORTS)) + (spIn.existsAndNotEmpty("REPORT_MESSAGE_ID") ?  delimiter + spIn.getAsString("REPORT_MESSAGE_ID") : "");
			}
			else {
				fileUniqueName = mbrId + delimiter + String.valueOf(System.currentTimeMillis());
			}

			int zipEntryCount = 1;
			tempDir = ConfigurationFacade.getInstance().getProperty("tempFileDir");
			String zipRepName = zipFileName + delimiter + fileUniqueName + delimiter + zipEntryCount + zipExt;
			String zipFileDestination = tempDir + zipRepName;

			// Oluşturulan yeni zip dosyası için REPORT_LOG_DETAILS tablosuna
			// yeni kayıt working durumunda yaratılıyor

			if (kayitSayisi > 0 || (kayitSayisi == 0 && sendNotif && spIn.existsKey("MESSAGE_OID"))) {
				StringBuilder buf = new StringBuilder();

				if (sendNotif) {
					dataFileName = fileName + fileUniqueName + delimiter + zipEntryCount + fileExt;
				}
				else {
					dataFileName = fileName + fileUniqueName + fileExt;
				}

				for (int i = 0; i < kayitSayisi; i++) {
					// SATIRLAR KONULACAK
					buf.append(lines.get(i));

					if (i + 1 == (MAXZIPENTRIES * zipEntryCount)) {

						FileUtil.zipFile(dataFileName, zipFileDestination, true, strBaslik, buf); // zip dosyası açılıyor

						// Oluşturulan yeni zip dosyası için REPORT_LOG_DETAILS
						// tablosuna yeni kayıt working durumunda yaratılıyor
						ReportUtil.updateZipReportDetail(KSPConstants.DURUM_ZIP_CALISIYOR, reportLogOid, reportName, zipRepName);
						tempFileMap.put(zipRepName, zipFileDestination);

						zipEntryCount++;

						zipRepName = zipFileName + delimiter + fileUniqueName + delimiter + zipEntryCount + zipExt;
						zipFileDestination = tempDir + zipRepName;

						if (sendNotif) {
							dataFileName = fileName + fileUniqueName + delimiter + zipEntryCount + fileExt;
						}
						else {
							dataFileName = fileName + fileUniqueName + fileExt;
						}

						buf.setLength(0);

					}
				}

				if (buf.length() > 0) {
					ReportUtil.updateZipReportDetail(KSPConstants.DURUM_ZIP_CALISIYOR, reportLogOid, reportName, zipRepName);
					FileUtil.zipFile(dataFileName, zipFileDestination, true, strBaslik, buf);
					tempFileMap.put(zipRepName, zipFileDestination);
				}

				try {
					if (StringUtils.isNotEmpty(reportInfo.getReportDefinition().getFtpParam())) {
						FTPParam param = CacheHelper.getCacheByOid(reportInfo.getReportDefinition().getFtpParam(), FTPParam.class);
						        
						for (Entry<String, String> entry : tempFileMap.entrySet())
							FtpUtil.copyFileToFTP(FtpParams.valueOf(param.getFtpParam()), entry.getValue(), entry.getKey(), false);
					}
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.FATAL, reportName + "  zip raporu FTP'ye aktarilirken hata oluştu.");
				}

				for (Entry<String, String> entry : tempFileMap.entrySet())
					FtpUtil.copyFileToFTP(FtpParams.FTP_HOST_WEB_FILESERVER, entry.getValue(), entry.getKey(), false);

				if (sendNotif) {
					// Show user info message
					String message = reportName.concat(KSPConstants.REPORT_NOTIF_MESSAGE_INFO);
					String userCode = spIn.getAsString("USERCODE");
					try {
						if (!spIn.existsKey("IS_ONLINE")) {
							InfoMessageUtil.createUrgentUserInfoMessage(KSPConstants.REPORT_NOTIF_MESSAGE_SUBJECT, message, userCode, KSPConstants.MKK_BATCH_USER);
							message = message.concat(" Rapor kayıt sayınız " + reportInfo.getReportDefinition().getMaxZipQuerySize().toString() + " adet ile sınırlandırılmıştır.");
						}
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.ERROR, "Zip Raporu Çalıştırma Sonucu icin kullanici mesaji cikarirken hata alinmistir.", e);
					}

					if (spIn.existsKey("MESSAGE_OID")) {
						spIn.put("FILE_NAMES", StringUtils.join(tempFileMap.keySet().iterator(), ","));
						sendReportNotification(spIn);
					}
				}

				// En son oluşan zip dosyası da yazıldıktan sonra REPORT_LOGS
				// kaydı tamamlandıya (ya da hiç kayıt yoksa boşa)
				// ve kayıt sayısı güncelleniyor
				ReportUtil.updateReportLog(KSPConstants.DURUM_ZIP_TAMAMLANDI, reportLogOid, kayitSayisi, true, "");
			}
			else {
				if (sendNotif && spIn.existsKey("MESSAGE_OID")) {
					spIn.put("FILE_NAMES", zipRepName);
					sendReportNotification(spIn);
				}
				// REPORT_LOG ve REPORT_LOG_DETAIL kaydı boş olarak
				// güncelleniyor
				ReportUtil.updateReportLog(KSPConstants.DURUM_ZIP_BOS, reportLogOid, kayitSayisi, true, "");
			}

		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.ERROR, "Zip raporu oluşturulurken hata alınmıştır. ReportLogOid: " + StringUtils.defaultString(reportLogOid), ex);
			// REPORT_LOG ve REPORT_LOG_DETAIL kaydı hatalı olarak güncelleniyor
			ReportUtil.updateReportLog(KSPConstants.DURUM_ZIP_HATALI, reportLogOid, kayitSayisi, false, ex.getMessage());
		}
	}

	private static void sendReportNotification(SP spIn) throws KSPException {
		SP zipNotifSP = new SP();
		if(spIn.existsKey("IS_ONLINE")) {
			zipNotifSP.put("SENDER_REFERENCE", spIn.getAsStringNotFound("SENDER_REFERENCE"));
			zipNotifSP.put("MEMBER_ID", spIn.getAsStringNotFound("MEMBER_ID"));
			zipNotifSP.put("MESSAGE_ID", spIn.getAsStringNotFound("MESSAGE_ID"));
			zipNotifSP.put("NOTIF_REFNO", spIn.getAsStringNotFound("NOTIF_REFNO"));
		}else {
			zipNotifSP.putAll(spIn);
		}
		zipNotifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		zipNotifSP.put("TYPE", KSPConstants.REPORTS);
		zipNotifSP.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
		zipNotifSP.put("PURPOSE", KSPConstants.PURPOSE_REPORT_GENERATE);
		zipNotifSP.put("REMOTE_FILE_NAME", spIn.getAsString("FILE_NAMES"));
		zipNotifSP.put("ERROR_CODE", ErrorConstants._0000_errorCode);

		ServiceExecuter.executeInNewTx(zipNotifSP);
	}

	public static boolean checkIsZipReportExists(String reportOid, String mbrId, String userCode) throws KSPException {
		try {
			String mbrIdOid = new MemberModel().findByMbrId(mbrId).getObjid();
			String userOid  = new MbrUserModel().findMbrUserByMbrUsercode(userCode).getObjid(); 
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select 1 from ReportLog rl      					");
			queryBuilder.append(" where rl.reportStatus          in (:statusList) 	");
			queryBuilder.append("   and rl.mbrIdOid				  = :mbrIdOid 		");
			queryBuilder.append("   and rl.userOid				  = :userOid        ");
			queryBuilder.append("   and rl.reportDefinition.objid = :objid 			");
			queryBuilder.append("   and trunc(rl.repStartDate)    = :repStartDate   ");
			queryBuilder.append("   and rl.reportType 		      = :reportType 	");

			Session session = HibernateUtil.getSession();

			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_ID_OID      , mbrIdOid);
			query.setParameter(QUERY_PARAM_USER_OID        , userOid);
			query.setParameter(QUERY_PARAM_OBJID           , reportOid);
			query.setParameterList(QUERY_PARAM_STATUS_LIST , new String[] { KSPConstants.DURUM_ZIP_KUYRUKTA, KSPConstants.DURUM_ZIP_CALISIYOR });
			query.setParameter(QUERY_PARAM_REP_START_DATE  , new MKKDateTime(true).getTime());
			query.setParameter(QUERY_PARAM_REPORT_TYPE     , KSPConstants.ZIP_RAPOR);

			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

	/**
	 * Periyodik islem - eski zip raporlari silinir.
	 * 
	 * @param spIn
	 * @return
	 * @throws CSException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_COMMON_DELETE_ZIP_FILES)
	public static final SP deleteZipFiles(SP spIn) throws CSException {
		Session session = null;
		SP spOut = new SP();
		int deletedZipReportsCount = 0;
		try {
			int dayParam = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("ZIP_REPORTS_DELETE_DAY_COUNT", "" + KSPConstants.REPORT_DELETE_DAY_COUNT).getKeyValue());
			session = HibernateUtil.getSession();
			
			

			Query<?> query = session.createQuery("select rpLog from ReportLog rpLog where rpLog.reportType=:repType and trunc(rpLog.repStartDate) between :fromDate and :toDate ");
			query.setParameter("repType", KSPConstants.ZIP_RAPOR);
			query.setParameter("fromDate", MKKDateTimeUtil.addDays(-dayParam).getTime());
			query.setParameter("toDate", MKKDateTimeUtil.addDays(-1).getTime());

			Iterator it = query.iterate();
			/**
			 * REPORT_LOGS tablosundan genel parametreden alınan değer kadar eski olan raporlar çekilir, çekilen kayıtlar ve detay kayıtları tablodan silinir. Dosyaların fiziksel silme işlemi
			 * PRT-17195 issue sunda belirtildiği gibi yapılacaktır.
			 */
			while (it.hasNext()) {
				ReportLog repLog = (ReportLog) it.next();
				if (StringUtils.equals(repLog.getReportDefinition().getCanPostDate().toString(), KSPConstants.EBML_FALSE)) {
					deletedZipReportsCount++;
					repLog.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(repLog);
					session.flush();
					Iterator detIter = repLog.getReportLogDetails().iterator();
					while (detIter.hasNext()) {
						ReportLogDetail repLogDetail = (ReportLogDetail) detIter.next();
						repLogDetail.setRecordStatus(KSPConstants.STATUS_DELETED);
						session.update(repLogDetail);
						session.flush();
					}
				}
			}
			spOut.put("RUN_DESC", "(Toplam silinen zip rapor sayısı : " + deletedZipReportsCount + ")");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			spOut.put("RUN_DESC", "Hata olustu : " + e.getMessage());
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, deletedZipReportsCount);
		}
		return spOut;
	}

	/**
	 * ReportLog tablosundaki verileri listelemek için kullanılır.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_COMMON_ZIP_REPORT_LIST)
	public SP bringZipReportList(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();

		try {
			session = HibernateUtil.getSession();
			String strSql = "select rl from ReportLog rl " +
					" where rl.reportType = :reportType ";

			if (inSp.existsKey("REPORT_DATE") && !inSp.getAsString("REPORT_DATE").equals("")) {
				strSql += " and trunc(rl.repStartDate) = to_date(:reportDateS,'yyyymmdd') ";
			}
			if (inSp.existsKey("REPORT_NAME") && !inSp.getAsString("REPORT_NAME").equals("")) {
				strSql += " and rl.reportDefinition.reportName like NVL(:reportName,'%') ";
			}
			if (inSp.existsKey("REPORT_STATUS") && !inSp.getAsString("REPORT_STATUS").equals("")) {
				strSql += " and rl.reportStatus = :reportStatus ";
			}

			Query<?> query = session.createQuery(strSql);

			if (inSp.existsKey("REPORT_STATUS") && !inSp.getAsString("REPORT_STATUS").equals("")) {
				query.setParameter("reportStatus", inSp.getAsString("REPORT_STATUS"));
			}

			if (inSp.existsKey("REPORT_DATE") && !inSp.getAsString("REPORT_DATE").equals("")) {
				query.setParameter("reportDateS", inSp.getAsString("REPORT_DATE"));
			}

			if (inSp.existsKey("REPORT_NAME") && !inSp.getAsString("REPORT_NAME").equals("")) {
				query.setParameter("reportName", inSp.getAsString("REPORT_NAME"));
			}

			query.setParameter("reportType", KSPConstants.ZIP_RAPOR);

			List list = query.list();

			for (int i = 0; i < list.size(); i++) {
				ReportLog rl = (ReportLog) list.get(i);
				outSp.put("ZIP_TABLE", i, "OBJID", rl.getObjid());
				outSp.put("ZIP_TABLE", i, "REPORT_NAME", rl.getReportDefinition().getReportName());
				outSp.put("ZIP_TABLE", i, "REPORT_STATUS", rl.getReportStatus());
				outSp.put("ZIP_TABLE", i, "REPORT_DATE", MKKDateTimeUtil.formatAsDateTimeDot(rl.getRepStartDate()));
				if (rl.getRepEndDate() != null)
					outSp.put("ZIP_TABLE", i, "REPORT_END_DATE", MKKDateTimeUtil.formatAsDateTimeDot(rl.getRepEndDate()));
				else
					outSp.put("ZIP_TABLE", i, "REPORT_END_DATE", "");
				outSp.put("ZIP_TABLE", i, "MBR_ID", ((Member) session.get(Member.class, rl.getMbrIdOid())).getMbrId());
				outSp.put("ZIP_TABLE", i, "USER_CODE", ((MbrUser) session.get(MbrUser.class, rl.getUserOid())).getMbrUsercode());
				outSp.put("ZIP_TABLE", i, "ERROR_DESC", rl.getErrorDesc());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return outSp;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_COMMON_INITIALIZE_REPORT_LOGS)
	public static SP initializeReportLog(SP spin) throws KSPException {

		Connection conn = null;
		PreparedStatement pstmt = null;
		int index = 1;
		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pstmt = conn.prepareStatement(
					"update report_logs set report_status = ?,error_desc = 'Sürüm Çalışması.' "
							+ "where record_status = 'A' "
							+ "and trunc(rep_start_Date) = trunc(sysdate) "
							+ "and report_type = ? and report_status in(?,?)");
			pstmt.setString(index++, KSPConstants.DURUM_ZIP_HATALI);
			pstmt.setString(index++, KSPConstants.ZIP_RAPOR);
			pstmt.setString(index++, KSPConstants.DURUM_ZIP_CALISIYOR);
			pstmt.setString(index++, KSPConstants.DURUM_ZIP_KUYRUKTA);
			int updated = pstmt.executeUpdate();

			MkkLogger.log(MkkLevel.WARN, "Guncellenen rapor adedi : " + updated);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		return null;

	}

	/**
	 * Boyutu buyuk raporlarda server tarafinda olusturulan zip dosyalarini lokale indirir.
	 * 
	 * @param bagIn
	 * @return
	 * @throws CSException
	 */
	public static CSBag downloadZipFiles(CSBag bagIn) throws CSException {
		CSBag bagOut = new CSBag();
		String content = "";
		String fileName = bagIn.get("FILE_NAME").toString();
		File file = null;

		try {

			ReportUtil.call_ACCESS_CONTROL_PROCESS_MESSAGE(bagIn, KSPConstants.REPORTS, "MKK_COMMON_REPORT_GENERATE_PURPOSE", null);
			file = FtpUtil.getUniqueFileFromFTP(FtpParams.FTP_HOST_WEB_FILESERVER, fileName, null, false);
			content = (String) (Base64Util.getBase64Encoder(FileUtil.convertFiletoByteArray(file)));
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ExceptionHandler.throwCSException(e);
		}
		finally {
			try {
				if (file != null)
					file.deleteOnExit();
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
			}
		}
		bagOut.put("CONTENT", content);
		return bagOut;
	}
	
	/**
	 * Boyutu buyuk raporlarda server tarafinda olusturulan zip dosyalarini lokale indirir.
	 * 
	 * @param bagIn
	 * @return
	 * @throws CSException
	 */
	public static SP downloadZipFiles(SP bagIn) throws KSPException {
		SP bagOut = new SP();
		String content = "";
		String fileName = bagIn.get("FILE_NAME").toString();
		File file = null;

		try {

			file = FtpUtil.getUniqueFileFromFTP(FtpParams.FTP_HOST_WEB_FILESERVER, fileName, null, false);
			content = (String) (Base64Util.getBase64Encoder(FileUtil.convertFiletoByteArray(file)));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			try {
				if (file != null)
					file.deleteOnExit();
			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}
		}
		bagOut.put("CONTENT", content);
		return bagOut;
	}
}