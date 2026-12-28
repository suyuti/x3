package tr.com.mkk.ksp.mevitas.internal;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Address;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.FTPParam;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.member.orm.MemberClass;
import tr.com.mkk.ksp.member.orm.MemberType;
import tr.com.mkk.ksp.mevitas.orm.MemberFolder;
import tr.com.mkk.ksp.mevitas.orm.MevitasDownloadLog;
import tr.com.mkk.ksp.mevitas.orm.MevitasReport;
import tr.com.mkk.ksp.mevitas.orm.MevitasReportRequest;
import tr.com.mkk.ksp.mevitas.orm.MevitasUnsolicitedReport;
import tr.com.mkk.ksp.mevitas.orm.MevitasUnsolicitedReportFile;
import tr.com.mkk.ksp.mevitas.orm.PeriodicalReport;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Mevitas)
public class MevitasUtil {

	@MksService(serviceName = MksServiceEnum.SERVICE_SEND_TO_MEVITAS_FOR_MEMBERS)
	public static void sendToMevitasForMembers(SP spIn) throws KSPException {
		try {
			String mbrIdOid = spIn.getAsString("MBR_ID_OID");
			String userCodeOid = spIn.getAsString("USER_CODE_OID");
			String reportSubject = spIn.getAsString("REPORT_SUBJECT");
			String fileName = spIn.getAsString("FILE_NAME");
			String folderName = spIn.getAsString("FOLDER_NAME");
			String sourceFTPParam = spIn.getAsString("SOURCE_FTP_PARAM");
			String destinationFTPParam = spIn.getAsString("DESTINATION_FTP_PARAM");

			MemberFolder folderInfo = MevitasUtil.getFolderInfo(folderName, mbrIdOid);
			if (folderInfo == null)
				throw new KSPException(ErrorConstants.MV20_errorCode, "Dizin sistemde tanımlı olmalıdır.");

			MevitasUnsolicitedReportFile definedFile = MevitasUtil.definedMevitasUnsoliciatedReportFile(mbrIdOid, reportSubject, folderInfo.getObjid(), fileName);
			if (definedFile != null)
				throw new KSPException(ErrorConstants.MV50_errorCode, "Bu dosya ismiyle daha önce yükleme yapılmıştır.");

			Session session = HibernateUtil.getSession();

			// Create unsolicited report record
			String reportId = generateMevitasRequestId();
			MevitasUnsolicitedReport unsolicitedReport = new MevitasUnsolicitedReport();
			unsolicitedReport.setReportId(reportId);
			unsolicitedReport.setReportTitle(reportSubject);
			unsolicitedReport.setFolder(folderInfo);
			unsolicitedReport.setMbrIdOid(mbrIdOid);
			unsolicitedReport.setApprovalUsercodeOid(userCodeOid);
			unsolicitedReport.setEntUsercodeOid(userCodeOid);
			unsolicitedReport.setApprovalDate(new MKKDateTime().getDateTime());
			unsolicitedReport.setEntranceDate(new MKKDateTime().getDateTime());
			unsolicitedReport.setOpStat(MevitasConstants.STATUS_ONAY);
			session.save(unsolicitedReport);

			// Create reportFile
			String fileId = generateMevitasRequestId();
			FTPParam mevitasFTPParam = CacheUtil.getFtpParam(FtpParams.FTP_HOST_MEVITAS_UYE);
			MevitasUnsolicitedReportFile murf = new MevitasUnsolicitedReportFile();
			murf.setUnsolicitedReport(unsolicitedReport);
			murf.setFileId(fileId);
			murf.setFileName(fileName);
			murf.setFileLocation(null != mevitasFTPParam.getDirectory() ? mevitasFTPParam.getDirectory() : "" + fileName);
			murf.setOpStat(MevitasConstants.STATUS_ONAY);
			session.save(murf);

			session.flush();

			// Get original file
			File file = FtpUtil.getUniqueFileFromFTP(FtpParams.valueOf(sourceFTPParam), fileName, null, false);

			// Copy file to MEVITAS
			FtpUtil.copyFileToFTP(FtpParams.valueOf(destinationFTPParam), file.getAbsolutePath(), fileName, false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static SP getDefinedUserByUserCode(String userCode) throws KSPException {
		SP spIn = new SP();
		spIn.put("USER_CODE", userCode);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("USER_OID"))
			return spOut;
		return null;
	}



	public static SP getDefinedUserByUserOid(String userOid) throws KSPException {
		SP spIn = new SP();
		spIn.put("USER_OID", userOid);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("USER_OID"))
			return spOut;
		return null;
	}


	public static SP call_ACCOUNT_GET_MEMBER(String mbrId, String mbrOid) throws KSPException {
		SP outSp = null;


			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			if (StringUtils.isNotEmpty(mbrId))
				temp.put("MEMBER_ID", mbrId);
			else if (StringUtils.isNotEmpty(mbrOid))
				temp.put("OID", mbrOid);
			outSp = ServiceExecuter.execute(temp);

		return outSp;
	}

	public static SP validateMember(SP spin) throws KSPException {
		SP memberSP = new SP();
		memberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
		memberSP.put("USER_TYPE", spin.getAsString("USER_TYPE"));
		memberSP.put("MSG_TYPE", spin.getAsString("MSG_TYPE"));
		memberSP.put("MSG_FUNCTION", spin.getAsString("MSG_FUNCTION"));
		memberSP.put("SEND_OR_RECEIVE", spin.getAsString("SEND_OR_RECEIVE"));

		if (spin.existsKey("MBR_OID"))
			memberSP.put("MBR_OID", spin.getAsString("MBR_OID"));
		else
			memberSP.put("MEMBER_ID", spin.getAsString("MEMBER_ID"));

		return ServiceExecuter.execute(memberSP);
	}

	/**
	 * Üyeye ait adres bilgilerini bulur
	 * 
	 * @param mbrOid üye OID
	 * @return liste halinde üye adres bilgileri
	 * @throws KSPException
	 */
	static List getAddressesByMbrOid(String mbrOid) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select add from Address add where " +
					"add.mbrIdOid=:mbrOid and " +
					"add.registryNoOid is null and " +
					"add.addressType = 'I' ");
			query.setParameter("mbrOid", mbrOid);
			List list = query.list();
			ArrayList arrList = new ArrayList();
			for (int i = 0; i < list.size(); ++i) {
				Address adr = (Address) list.get(i);
				arrList.add(adr);
				HibernateUtil.evict(adr);
			}
			return arrList;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	public static PeriodicalReport getPeriodicalReportById(String reportId) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select pr from PeriodicalReport pr " +
					"where pr.reportId = :reportId ");
			query.setParameter("reportId", reportId);
			it = query.iterate();
			if (it.hasNext()) {
				return (PeriodicalReport) it.next();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	public static MemberFolder getMemberFolderByName(String folderName) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select mf from MemberFolder mf " +
					"where mf.folderName = :folderName ");
			query.setParameter("folderName", folderName);
			it = query.iterate();
			if (it.hasNext()) {
				return (MemberFolder) it.next();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	public static MemberFolder getMemberFolderByMbrIdOid(String MbrIdOid) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select mf from MemberFolder mf " +
					"where mf.mbrIdOid = :mbrIdOid ");
			query.setParameter("mbrIdOid", MbrIdOid);
			it = query.iterate();
			if (it.hasNext()) {
				return (MemberFolder) it.next();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	public static String getReportTitle(String mappingName) throws KSPException {
		Session session = null;
		Iterator<?> it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select rcm.repCriteriaTitle.criteriaName from RepCriteriaTitleMapping rcm " +
					"where rcm.mappingName = :mappingName ");
			query.setParameter("mappingName", mappingName);
			it = query.iterate();
			if (it.hasNext()) {
				return (String) it.next();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return null;
	}

	public static String splitText(String text) throws KSPException {

		String concat = "";
		try {
			String[] fields = text.split(",");
			if (fields.length > 10)
				throw new KSPException(ErrorConstants.MV45_errorCode, "10 Adetten Fazla Değer Girilemez.");
			StringBuffer buf = new StringBuffer();
			for (int m = 0; m < fields.length; m++) {
				buf.append("'" + fields[m] + "',");
			}
			concat = buf.toString();
			concat = concat.substring(0, concat.length() - 1);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
		}
		return concat;
	}

	public static boolean isMevitasReportExistsByRequestIdOid(String requestIdOid, String opStat) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String sql = "";
			sql += "select mr from MevitasReport mr " +
					"where mr.reportRequest.objid = :objid ";
			if (opStat != null)
				sql += "and mr.opStat = :opStat ";
			Query<?> query = session.createQuery(sql);
			query.setParameter("objid", requestIdOid);
			if (opStat != null)
				query.setParameter("opStat", opStat);
			List list = query.list();
			if (list.size() > 0) {
				return true;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	public static boolean isMevitasDwlLogExistsByRequestIdOid(String requestIdOid) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String sql = "";
			sql += "select mdl from MevitasDownloadLog mdl " +
					"where mdl.mevReport.reportRequest.objid = :objid ";
			Query<?> query = session.createQuery(sql);
			query.setParameter("objid", requestIdOid);
			List list = query.list();
			if (list.size() > 0) {
				return true;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	public static boolean isMevitasDwlLogExistsByUnsolicitedOid(String requestIdOid) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String sql = "";
			sql += "select mdl from MevitasDownloadLog mdl " +
					"where mdl.unsolicitedFile.unsolicitedReport.reportId = :objid ";
			Query<?> query = session.createQuery(sql);
			query.setParameter("objid", requestIdOid);
			List list = query.list();
			if (list.size() > 0) {
				return true;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	/**
	 * Üye tür kodundan üye türü nesnesini bulur
	 * 
	 * @param classCode üye tür kodu
	 * @return üye türü nesnesi
	 * @throws KSPException
	 */
	public static MemberClass getMemberClassFromCode(String classCode) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select mc from MemberClass as mc where mc.mbrClassCode = :classCode ");
			query.setParameter("classCode", classCode);
			ListIterator list = query.list().listIterator();
			if (list.hasNext()) {
				MemberClass mbrClass = (MemberClass) list.next();
				return mbrClass;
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
	 * Üye tip kodundan üye tipi nesnesini bulur
	 * 
	 * @param typeCode üye tip kodu
	 * @return üye tipi nesnesi
	 * @throws KSPException
	 */
	public static MemberType getMemberTypeFromCode(String typeCode) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select mt from MemberType as mt where mt.mbrTypeCode = :typeCode ");
			query.setParameter("typeCode", typeCode);
			ListIterator list = query.list().listIterator();
			if (list.hasNext()) {
				MemberType mbrType = (MemberType) list.next();
				return mbrType;
			}
			else
				return null;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * Üye tip kodundan üye tipi nesnesini bulur
	 * 
	 * @param typeCode üye tip kodu
	 * @return üye tipi nesnesi
	 * @throws KSPException
	 */
	public static Member getMemberOidFromId(String mbrId) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select mt from Member as mt where mt.mbrId = :mbrId ");
			query.setParameter("mbrId", mbrId);
			ListIterator list = query.list().listIterator();
			if (list.hasNext()) {
				Member mbr = (Member) list.next();
				return mbr;
			}
			else
				return null;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	public static void call_NOTIFICATION_MAKE_NOTIFICATION(SP spin, String orderIndex, String errorCode, String errorDetail,
			MevitasReportRequest mrr, MevitasReport mr, MevitasDownloadLog mdl, MevitasUnsolicitedReportFile murf, MevitasUnsolicitedReport mur)
					throws KSPException {

		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			temp.putAll(spin);

			// MevitasReportRequest bilgileri...
			if (mrr != null) {
				temp.put("TALEP_NO", mrr.getRequestId() != null ? mrr.getRequestId().toString() : "");
				temp.put("TALEP_KONUSU", mrr.getRequestTitle() != null ? mrr.getRequestTitle() : "");
				temp.put("TALEP_ICERIK", mrr.getRequestContent() != null ? mrr.getRequestContent() : "");
				temp.put("TALEP_ONCELIK", mrr.getPriority() != null ? mrr.getPriority().equals("1") ? "Çok Öncelikli"
						: mrr.getPriority().equals("2") ? "Öncelikli" : mrr.getPriority().equals("3") ? "Az Öncelikli" : "" : "");
				temp.put("TALEP_DIZIN", mrr.getMemberFolder() != null ? mrr.getMemberFolder().getFolderName() : "");
				temp.put("RAPOR_ADI", mrr.getPeriodicReport() != null ? mrr.getPeriodicReport().getReportName() : "");
				temp.put("RAPOR_PERIYOT", mrr.getReportPeriod() != null ? mrr.getReportPeriod() : "");
				temp.put("TALEP_ILETIM_ZAMANI", mrr.getReqSentTime() != null ? MKKDateTimeUtil.formatAsDateTimeSlash(mrr.getReqSentTime()) : "");
				temp.put("TALEP_ONAYLANMA_ZAMANI",
						mrr.getReqApprovalTime() != null ? MKKDateTimeUtil.formatAsDateTimeSlash(mrr.getReqApprovalTime()) : "");
				temp.put("TALEP_KARSILANMA_ZAMANI",
						mrr.getReqReceptionTime() != null ? MKKDateTimeUtil.formatAsDateTimeSlash(mrr.getReqReceptionTime()) : "");
				temp.put("ACIKLAMA", mrr.getAciklama() != null ? mrr.getAciklama() : "");

				String sdrMbrId = null;
				SP sdrMbrIdOidSP = MevitasUtil.call_ACCOUNT_GET_MEMBER("", mrr.getSdrMbrIdOid());
				if (sdrMbrIdOidSP.existsKey("MBR_OID"))
					sdrMbrId = sdrMbrIdOidSP.getAsString("MBR_ID");

				temp.put("TALEP_ILETEN_UYE_KODU", mrr.getSdrMbrIdOid() != null ? sdrMbrId : "");

				temp.put("TALEP_ILETEN_KULLANICI_KODU",
						mrr.getSdrUsercodeOid() != null ? MevitasUtil.getDefinedUserByUserOid(mrr.getSdrUsercodeOid()).getAsString("USERCODE") : "");
				temp.put("TALEP_KARSILAYAN_KULLANICI_KODU",
						mrr.getMkkUsercodeOid() != null ? MevitasUtil.getDefinedUserByUserOid(mrr.getMkkUsercodeOid()).getAsString("USERCODE") : "");
				temp.put("TALEP_ONAYLAYAN_KULLANICI_KODU",
						mrr.getAppUsercodeOid() != null ? MevitasUtil.getDefinedUserByUserOid(mrr.getAppUsercodeOid()).getAsString("USERCODE") : "");
				if (StringUtils.equals(spin.getAsString("PURPOSE"), MevitasConstants.MV16_PURPOSE_MANUEL))
					temp.put("RAPOR_NO", mrr.getPeriodicReport() != null ? mrr.getPeriodicReport().getReportId() : "");
			}
			// MevitasReport bilgileri...
			if (mr != null) {
				temp.put("DOSYA_NO", mr.getFileId() != null ? mr.getFileId() : "");
				temp.put("DOSYA_ADI", mr.getFileName() != null ? mr.getFileName() : "");
				temp.put("DOSYA_ADRESI", mr.getFileLocation() != null ? mr.getFileLocation() : "");
				temp.put("DOSYA_YUKLEYEN_KULLANICI",
						mr.getUplUsercodeOid() != null ? MevitasUtil.getDefinedUserByUserOid(mr.getUplUsercodeOid()).getAsString("USERCODE") : "");
				temp.put("DOSYA_ONAYLAYAN_KULLANICI", mr.getAppRefUsercodeOid() != null
						? MevitasUtil.getDefinedUserByUserOid(mr.getAppRefUsercodeOid()).getAsString("USERCODE") : "");
				temp.put("DOSYA_YUKLENME_ZAMANI", mr.getUploadTime() != null ? MKKDateTimeUtil.formatAsDateTimeSlash(mr.getUploadTime()) : "");
				temp.put("DOSYA_ONAYLANMA_ZAMANI", mr.getAppRefTime() != null ? MKKDateTimeUtil.formatAsDateTimeSlash(mr.getAppRefTime()) : "");
			}
			// MevitasDownloadLog bilgileri...
			if (mdl != null) {
				temp.put("DOSYA_INDIREN_KULLANICI",
						mdl.getDwlUsercodeOid() != null ? MevitasUtil.getDefinedUserByUserOid(mdl.getDwlUsercodeOid()).getAsString("USERCODE") : "");
				temp.put("DOSYA_DWL_BASL_ZAMANI",
						mdl.getDwlStartTime() != null ? MKKDateTimeUtil.formatAsDateTimeSlash(mdl.getDwlStartTime()) : "");
				temp.put("DOSYA_DWL_BITIS_ZAMANI",
						mdl.getDwlFinishTime() != null ? MKKDateTimeUtil.formatAsDateTimeSlash(mdl.getDwlFinishTime()) : "");
				temp.put("DOSYA_DWL_IP", mdl.getDwlIp());
			}
			if (murf != null) {
				temp.put("TALEPSIZ_DOSYA_NO", murf.getUnsolicitedReport().getReportId() != null ? murf.getUnsolicitedReport().getReportId() : "");
				temp.put("TALEPSIZ_DOSYA_ADI",
						murf.getUnsolicitedReport().getReportTitle() != null ? murf.getUnsolicitedReport().getReportTitle() : "");
				temp.put("TALEPSIZ_DIZIN", murf.getUnsolicitedReport().getFolder().getFolderName() != null
						? murf.getUnsolicitedReport().getFolder().getFolderName() : "");

				String mbrId = null;
				SP mbrIdOidSP = MevitasUtil.call_ACCOUNT_GET_MEMBER("", murf.getUnsolicitedReport().getMbrIdOid());
				if (mbrIdOidSP.existsKey("MBR_OID"))
					mbrId = mbrIdOidSP.getAsString("MBR_ID");

				temp.put("TALEPSIZ_UYE_KODU", murf.getUnsolicitedReport().getMbrIdOid() != null ? mbrId : "");
				temp.put("TALEPSIZ_DOSYA_ONAYLAYAN_KULLANICI",
						murf.getUnsolicitedReport().getApprovalUsercodeOid() != null ? murf.getUnsolicitedReport().getApprovalUsercodeOid() : "");
				temp.put("TALEPSIZ_DOSYA_ONAYLANMA_ZAMANI", murf.getUnsolicitedReport().getApprovalDate() != null
						? MKKDateTimeUtil.formatAsDateTimeSlash(murf.getUnsolicitedReport().getApprovalDate()) : "");
			}
			if (mur != null) {
				temp.put("TALEPSIZ_DOSYA_NO", mur.getReportId() != null ? mur.getReportId() : "");
				temp.put("TALEPSIZ_DOSYA_ADI", mur.getReportTitle() != null ? mur.getReportTitle() : "");
				temp.put("TALEPSIZ_DIZIN", mur.getFolder().getFolderName() != null ? mur.getFolder().getFolderName() : "");

				String mbrId = null;
				SP mbrIdOidSP = MevitasUtil.call_ACCOUNT_GET_MEMBER("", mur.getMbrIdOid());
				if (mbrIdOidSP.existsKey("MBR_OID"))
					mbrId = mbrIdOidSP.getAsString("MBR_ID");

				temp.put("TALEPSIZ_UYE_KODU", mur.getMbrIdOid() != null ? mbrId : "");

				temp.put("TALEPSIZ_DOSYA_ONAYLAYAN_KULLANICI", mur.getApprovalUsercodeOid() != null ? mur.getApprovalUsercodeOid() : "");
				temp.put("TALEPSIZ_DOSYA_ONAYLANMA_ZAMANI",
						mur.getApprovalDate() != null ? MKKDateTimeUtil.formatAsDateTimeSlash(mur.getApprovalDate()) : "");
			}

			temp.put("ORDER_INDEX", "1");
			temp.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			temp.put("ERROR_DETAILS", KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static String characterReplace(String fileName) throws KSPException {
		try {
			fileName = fileName.replace('ı', 'i').replace('İ', 'I').replace('ş', 's').replace('Ş', 'S').replace('ğ', 'g').replace('Ğ', 'G');
			return fileName;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static void fileExtensionControl(String fullFileName, boolean innerCompressedFile, String ick) throws KSPException, IOException {
		ZipInputStream zis = null;
		try {
			String extension = fullFileName.substring(fullFileName.lastIndexOf('.') + 1);
			if (!Arrays.asList(CacheUtil.getGeneralParamByKeyCode("MEVITAS_VALID_FILE_EXTENSIONS", "doc,docx,xls,xlsx,csv,txt").getKeyValue().split(",")).contains(extension)) {

				if (innerCompressedFile && extension.contains(MevitasConstants.ZIP_EXTENSION))
					ExceptionHandler.throwCSException("İç içe sıkıştırılmış dosya yüklenemez.");
				
				if (extension.contains(MevitasConstants.ZIP_EXTENSION)) {
					zis = new ZipInputStream(new ByteArrayInputStream(Base64Util.getBase64Decoder(ick)));
					ZipEntry ze = null;
					String fileName = "";
					while ((ze = zis.getNextEntry()) != null) {
						fileName = ze.getName();
						if (!ze.isDirectory())
							fileExtensionControl(fileName, true, null);
					}
				}
				else {
					MkkLogger.log(MkkLevel.WARN, "MV14 Unexpected file extension: " + extension);
					ExceptionHandler.throwCSException("Yüklemeye çalıştığınız dosya tipine izin verilmemektedir.");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

			if (null != zis)
				zis.close();
		}
	}

	public static SP call_ACCESS_CONTROL_GET_MSG_FUNCTION(String msgFuncCode) throws KSPException {
		SP spMsgFunc = new SP();
		spMsgFunc.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		spMsgFunc.put("MSG_FUNC_CODE", msgFuncCode);
		return ServiceExecuter.execute(spMsgFunc);
	}

	/**
	 * Üye ve rapor konusu bilgisi ile talepsiz rapor bilgisini bulur.
	 * 
	 * @throws KSPException
	 */
	public static MevitasUnsolicitedReport definedMevitasUnsoliciatedReport(String mbrIdOid, String reportTitle, String folderOid)
			throws KSPException {
		Session session = null;
		Iterator it = null;
		MevitasUnsolicitedReport mur = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select mur " +
					"from MevitasUnsolicitedReport as mur " +
					"where mur.reportTitle = :reportTitle " +
					"and mur.mbrIdOid = :mbrIdOid and mur.opStat = 'ON' " +
					"and mur.folder.objid  = :folderOid " +
					"and trunc(mur.approvalDate) = :today ");
			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("reportTitle", reportTitle);
			query.setParameter("folderOid", folderOid);
			query.setParameter("today", new MKKDateTime(true).getTime());
			it = query.iterate();
			if (it.hasNext())
				mur = (MevitasUnsolicitedReport) it.next();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

			HibernateUtil.closeIterator(it);
		}
		return mur;
	}

	/**
	 * Üye ve rapor konusu bilgisi ile talepsiz rapor bilgisini bulur.
	 * 
	 * @throws KSPException
	 */
	public static MevitasUnsolicitedReportFile definedMevitasUnsoliciatedReportFile(String mbrIdOid, String reportTitle, String folderOid,
			String fileName) throws KSPException {
		Session session = null;
		Iterator iter = null;
		MevitasUnsolicitedReportFile muf = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select mf " +
					"from MevitasUnsolicitedReportFile as mf " +
					"where mf.unsolicitedReport.reportTitle = :reportTitle " +
					"and mf.unsolicitedReport.mbrIdOid = :mbrIdOid " +
					"and mf.unsolicitedReport.opStat = 'ON' " +
					"and mf.unsolicitedReport.folder.objid  = :folderOid " +
					"and trunc(mf.unsolicitedReport.approvalDate) = :today " +
					"and mf.fileName =:fileName");
			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("reportTitle", reportTitle);
			query.setParameter("folderOid", folderOid);
			query.setParameter("fileName", fileName);
			query.setParameter("today", new MKKDateTime(true).getTime());
			iter = query.iterate();
			if (iter.hasNext())
				muf = (MevitasUnsolicitedReportFile) iter.next();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iter);

		}
		return muf;
	}

	@SuppressWarnings("unchecked")
	public static MemberFolder getFolderInfo(String folderName, String mbrOid) throws KSPException {
		Iterator<MemberFolder> folderIter = null;
		try {
			Session session = HibernateUtil.getSession();

			Query<MemberFolder> query = session.createQuery("select f from MemberFolder f where f.folderName = :name and f.mbrIdOid = :mbrIdOid ");
			query.setParameter("name", folderName);
			query.setParameter("mbrIdOid", mbrOid);
			folderIter = query.iterate();
			if (folderIter.hasNext())
				return folderIter.next();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(folderIter);
		}

		return null;
	}

	public static String generateMevitasRequestId() throws KSPException {
		try {
			return HibernateUtil.sequenceGenerator("SEQ_MEVITAS_REQUEST");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return "";
	}
}