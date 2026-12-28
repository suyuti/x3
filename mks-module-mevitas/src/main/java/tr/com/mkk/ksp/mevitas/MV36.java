package tr.com.mkk.ksp.mevitas;

import java.io.File;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.FTPParam;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MbrUserModel;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.mevitas.internal.MevitasConstants;
import tr.com.mkk.ksp.mevitas.internal.MevitasUtil;
import tr.com.mkk.ksp.mevitas.orm.MemberFolder;
import tr.com.mkk.ksp.mevitas.orm.MevitasUnsolicitedReport;
import tr.com.mkk.ksp.mevitas.orm.MevitasUnsolicitedReportFile;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Mevitas)
public class MV36 {
	public static final String EXTENSION = ".pdf";
	public static final String CHAR_UNDERLINE = "_";
	public static final String FOLDER_NAME = "DIZIN1";
	public static final String FILE_FILTER = "Dekont*";
	public static final String REPORT_SUBJECT = "Üye Dekont Bilgileri";

	@MksService(serviceName = MksServiceEnum.MV36_SEND_RECEIPT_TO_MEMBERS)
	public SP sendReceiptToMembers(SP spin) throws KSPException {

		SP spOut = new SP();
		int orderSum = 0;
		try {
			// Get fileNameList
			List<String> receiptFileNameList = FtpUtil.getFileNameList(FtpParams.FTP_HOST_MEVITAS_DEKONT, FILE_FILTER, EXTENSION);

			// BATCHUSER
			String batchUserCodeOid = new MbrUserModel().findMbrUserByMbrUsercode(KSPConstants.MKK_BATCH_USER).getObjid();
			boolean makeFTPOperations = spin.existsAndNotBlank("MAKE_FTP_OPERATIONS") ? spin.getAsString("MAKE_FTP_OPERATIONS").equals(KSPConstants.EVET) : false;

			SP serviceSP = new SP(spin);
			Member memberInfo;
			int errorCount = 0;
			int successCount = 0;
			for (String receiptFileName : receiptFileNameList) {
				orderSum++;
				try {
					memberInfo = getMemberInfo(receiptFileName);
					if (memberInfo != null) {

						serviceSP.setServiceName(MksServiceEnum.MV36_NEW_UNSOLICITED_REPORT_ENTRY_FOR_RECEIPT);
						serviceSP.put("FILE_NAME", receiptFileName);
						serviceSP.put("MBR_ID", memberInfo.getMbrId());
						serviceSP.put("MBR_ID_OID", memberInfo.getObjid());
						serviceSP.put("USER_CODE_OID", batchUserCodeOid);
						serviceSP.put("MAKE_FTP_OPERATIONS", makeFTPOperations);
						ServiceExecuter.executeBatchInNewTx(serviceSP);
						successCount++;
					}
				}
				catch (Exception e) {
					errorCount++;
					MkkLogger.log(MkkLevel.INFO, "MV36_Batch >> [ " + receiptFileName + " ] Error occured !", e);
				}
			}

			if (errorCount > 0)
				spOut.put("RUN_DESC", "Başarılı kayıt sayısı : " + successCount + ", hatalı kayıt sayısı : " + errorCount);
			else
				spOut.put("RUN_DESC", "İşlem başarıyla tamamlanmıştır. Kayıt sayısı : " + successCount);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.MV36_NEW_UNSOLICITED_REPORT_ENTRY_FOR_RECEIPT)
	public SP createNewUnsolicitedReportsForReceipt(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();
			String fileName = spin.getAsString("FILE_NAME");
			String mbrOid = spin.getAsString("MBR_ID_OID");
			String userCodeOid = spin.getAsString("USER_CODE_OID");
			MemberFolder folderInfo = MevitasUtil.getFolderInfo(FOLDER_NAME, mbrOid);
			if (folderInfo == null)
				throw new KSPException(ErrorConstants.MV20_errorCode, "Dizin sistemde tanımlı olmalıdır.");

			MevitasUnsolicitedReportFile definedFile = MevitasUtil.definedMevitasUnsoliciatedReportFile(mbrOid, REPORT_SUBJECT, folderInfo.getObjid(), fileName);
			if (definedFile == null) {
				// Create unsolicited report record
				String reportId = generateRequestId();
				MevitasUnsolicitedReport unsolicitedReport = new MevitasUnsolicitedReport();
				unsolicitedReport.setReportId(reportId);
				unsolicitedReport.setReportTitle(REPORT_SUBJECT);
				unsolicitedReport.setFolder(folderInfo);
				unsolicitedReport.setMbrIdOid(mbrOid);
				unsolicitedReport.setApprovalUsercodeOid(userCodeOid);
				unsolicitedReport.setEntUsercodeOid(userCodeOid);
				unsolicitedReport.setApprovalDate(new MKKDateTime().getDateTime());
				unsolicitedReport.setEntranceDate(new MKKDateTime().getDateTime());
				unsolicitedReport.setOpStat(MevitasConstants.STATUS_ONAY);
				session.save(unsolicitedReport);
				session.flush();

				// Create reportFile
				String fileId = generateRequestId();
				FTPParam mevitasFTPParam = CacheUtil.getFtpParam(FtpParams.FTP_HOST_MEVITAS_UYE);
				MevitasUnsolicitedReportFile murf = new MevitasUnsolicitedReportFile();
				murf.setUnsolicitedReport(unsolicitedReport);
				murf.setFileId(fileId);
				murf.setFileName(fileName);
				murf.setFileLocation(null != mevitasFTPParam.getDirectory() ? mevitasFTPParam.getDirectory() : "" + fileName);
				murf.setOpStat(MevitasConstants.STATUS_ONAY);
				session.save(murf);
				session.flush();
			}
			else {
				MkkLogger.log(MkkLevel.INFO, fileName + " >> used previous MevitasUnsolicitedReportFile [ " + definedFile.getObjid() + " ]");
			}

			if (spin.get("MAKE_FTP_OPERATIONS").toBoolean()) {
				// Get original file
				File file = FtpUtil.getUniqueFileFromFTP(FtpParams.FTP_HOST_MEVITAS_DEKONT, fileName, null, false);

				// Copy file to MEVITAS
				FtpUtil.copyFileToFTP(FtpParams.FTP_HOST_MEVITAS_UYE, file.getAbsolutePath(), fileName, false);
				
				// Remove original file
				FtpUtil.removeFile(FtpParams.FTP_HOST_MEVITAS_DEKONT, fileName);
			}

			SP notifSP = new SP(spin);
			notifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			ServiceExecuter.execute(notifSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	private static String generateRequestId() throws KSPException {
		try {
			return HibernateUtil.sequenceGenerator("SEQ_MEVITAS_REQUEST");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return "";
	}

	private static Member getMemberInfo(String fileName) throws KSPException {
		try {
			String[] splits = fileName.substring(0, fileName.indexOf(EXTENSION)).split(CHAR_UNDERLINE);
			String memberAloMKKNo = splits[splits.length - 1];
			Member memberInfo = new MemberModel().findByAloMkkKodu(String.valueOf(Integer.parseInt(memberAloMKKNo)));
			if (memberInfo != null) {
				// MKS2-6572
				if (StringUtils.isNotBlank(memberInfo.getSendMember())) {
					Member sendMemberInfo = CacheHelper.getCacheByOid(memberInfo.getSendMember(), Member.class);
					if (sendMemberInfo != null) {
						return CacheHelper.getCacheByOid(memberInfo.getSendMember(), Member.class);
					}
				}
				else
					return memberInfo;
			}
			else
				MkkLogger.log(MkkLevel.INFO, "getMemberInfo : " + fileName + " >> couldn't find suitable member info");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.INFO, "getMemberInfo : " + fileName + " >> exception occured !!", e);
			ExceptionHandler.throwException(e);
		}

		return null;
	}
}