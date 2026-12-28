package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import java.io.File;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.aurora.utility.mks.constants.PaginationConstants;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class US382AU extends AuroraScreenUI implements USConstants {
	
	private static String turibProdDate = CacheUtil.getGeneralParamByKeyCode("TURIB_PROD_DATE_CONTROL").getKeyValue();
	/**
	 * ELUS_AS_ACC tablosundaki meta datalara göre elüs alım satım belgelerini listeleyen servis AURORA Servis : MKK_GET_ELUS_AS_DOCUMENTS_LIST
	 * 
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_ELUS_AS_DOCUMENTS_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_ELUS_AS_DOCUMENTS_LIST)
	public static CSBag getElusASDocumentsList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		try {
			MKKDateTime[] dates = validateDates(inBag);
			MKKDateTime t1 = dates[0];
			MKKDateTime t2 = dates[1];

			StringBuilder strBuffer = new StringBuilder();
			
			strBuffer.append("SELECT ");
			strBuffer.append(" M.MBR_ID, ");
			strBuffer.append(" A.MBR_ACC_NO, ");
			strBuffer.append(" IM.ISIN, ");
			strBuffer.append(" ST.SEC_TYPE_DESC, ");
			strBuffer.append(" DATE_OID || '_ELUSAS_' || INST_ID || '.pdf' FILE_NAME, ");
			strBuffer.append(" E.DATE_OID ");
			strBuffer.append("FROM ");
			strBuffer.append(" VERA.ELUS_AS_ACC E, ");
			strBuffer.append(" VERA.MEMBERS M, ");
			strBuffer.append(" VERA.ACCOUNTS A, ");
			strBuffer.append(" VERA.ISINS_MICS IM, ");
			strBuffer.append(" VERA.SEC_TYPES ST ");
			strBuffer.append("WHERE ");
			strBuffer.append(" E.ISIN_MIC_OID = IM.ISIN_MIC_OID ");
			strBuffer.append(" AND IM.SEC_TYPE_OID = ST.SEC_TYPE_OID ");
			strBuffer.append(" AND TRUNC(TO_DATE(E.DATE_OID, 'YYYYMMDD')) BETWEEN TO_DATE(?, 'YYYYMMDD') AND TO_DATE(?, 'YYYYMMDD') ");
			strBuffer.append(" AND M.RECORD_STATUS = 'A' ");
			strBuffer.append(" AND A.RECORD_STATUS = 'A' ");
			strBuffer.append(" AND IM.RECORD_STATUS = 'A' ");
			strBuffer.append(" AND ST.RECORD_STATUS = 'A' ");
			strBuffer.append(" AND E.RECORD_STATUS = 'A' ");

			if (inBag.get(OP_TYPE).toString().equals(USConstants.SELL_FLAG)) {
				strBuffer.append(" AND E.FROM_MBR_OID = M.MBR_OID AND E.FROM_ACC_OID = A.ACC_OID ");
			}
			if (inBag.get(OP_TYPE).toString().equals(USConstants.BUY_FLAG)) {
				strBuffer.append(" AND E.TO_MBR_OID = M.MBR_OID AND E.TO_ACC_OID = A.ACC_OID ");
			}
			if (StringUtils.isNotBlank(inBag.get(UYE).toString())) {
				strBuffer.append(" AND M.MBR_ID = ? ");
			}
			if (StringUtils.isNotBlank(inBag.get(HESAP_NO).toString())) {
				strBuffer.append(" AND A.MBR_ACC_NO = ? ");
			}
			if (StringUtils.isNotBlank(inBag.get(ISIN).toString())) {
				strBuffer.append(" AND IM.ISIN = ? ");
			}
			if (StringUtils.isNotBlank(inBag.get(URUN_TURU).toString())) {
				strBuffer.append(" AND ST.SEC_TYPE_CODE = ? ");
			}

			String belgeNo1 = inBag.get(AL_SAT_BELGE_NO_1).toString();
			String belgeNo2 = inBag.get(AL_SAT_BELGE_NO_2).toString();

			strBuffer.append(" AND E.AL_SAT_BELGE_NO  BETWEEN NVL(?, 0) AND NVL(?, 99999999999999999999) ");
			strBuffer.append("ORDER BY E.AL_SAT_BELGE_NO ");

			String maxRowCountStr = CacheUtil.getGeneralParamByKeyCode(ECOMMODITY_RP382_MAX_ROW_COUNT, "").getKeyValue();
			conn = JdbcUtil.getConnection(KSPConstants.VERADS);
			pstmt = conn.prepareStatement(strBuffer.toString());

			pstmt.setMaxRows(StringUtils.isNotBlank(maxRowCountStr) ? Integer.parseInt(maxRowCountStr) : PaginationConstants.PAGINATION_MAX_ROW_COUNT_DEFAULT_VALUE);

			int parameterIndex = 1;

			pstmt.setString(parameterIndex++, t1.toString());
			pstmt.setString(parameterIndex++, t2.toString());

			if (StringUtils.isNotBlank(inBag.get(UYE).toString())) {
				pstmt.setString(parameterIndex++, inBag.get(UYE).toString());
			}
			if (StringUtils.isNotBlank(inBag.get(HESAP_NO).toString())) {
				pstmt.setString(parameterIndex++, inBag.get(HESAP_NO).toString());
			}
			if (StringUtils.isNotBlank(inBag.get(ISIN).toString())) {
				pstmt.setString(parameterIndex++, inBag.get(ISIN).toString());
			}
			if (StringUtils.isNotBlank(inBag.get(URUN_TURU).toString())) {
				pstmt.setString(parameterIndex++, inBag.get(URUN_TURU).toString());
			}

			pstmt.setString(parameterIndex++, belgeNo1);
			pstmt.setString(parameterIndex++, belgeNo2);

			rs = pstmt.executeQuery();

			int i = 0;
			while (rs.next()) {
				outBag.put(TABLE, i, UYE, rs.getString(MBR_ID));
				outBag.put(TABLE, i, ACC_NO, rs.getString(MBR_ACC_NO));
				outBag.put(TABLE, i, ISIN, rs.getString(ISIN));
				outBag.put(TABLE, i, URUN_TURU, rs.getString(SEC_TYPE_DESC));
				outBag.put(TABLE, i, FILE_NAME, rs.getString(FILE_NAME));
				outBag.put(TABLE, i, OP_DATE, rs.getString(DATE_OID));
				i++;
			}

			setPaginationParams(outBag, ECOMMODITY_RP382_PAGESIZE, ECOMMODITY_RP382_MAX_ROW_COUNT, ECOMMODITY_RP382_SELECT_ALL_ALLOWED);
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			JdbcUtil.closeAll(conn, pstmt, rs);
		}
		return outBag;
	}

	public static MKKDateTime[] validateDates(CSBag inBag) throws CSException {
		try {
			if (StringUtils.isBlank(inBag.get(HESAP_NO).toString())
			        && (StringUtils.isBlank(inBag.get(TARIH1).toString()) || StringUtils.isBlank(inBag.get(TARIH2).toString()))) {
				ExceptionHandler.throwCSException("Hesap No veya Tarih Aralığı girilmelidir!");
			}

			MKKDateTime beginDate = new MKKDateTime(MKKDateTimeUtil.addYears(new MKKDateTime(true), -2).getYear(), 1, 1);
			MKKDateTime endDate = MKKDateTimeUtil.addDays(-1);

			MKKDateTime t1 = StringUtils.isBlank(inBag.get(TARIH1).toString()) ? beginDate : new MKKDateTime(inBag.get(TARIH1).toString());
			MKKDateTime t2 = StringUtils.isBlank(inBag.get(TARIH2).toString()) ? endDate : new MKKDateTime(inBag.get(TARIH2).toString());

			if (MKKDateTimeUtil.isAfterDate(t1, t2)) {
				ExceptionHandler.throwCSException("Başlangıç tarihi bitiş tarihten büyük olamaz!");
			}

			if (!StringUtils.equals(CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_TYPE).toString(), KSPConstants.MKK_KULLANICISI)
			        && (MKKDateTimeUtil.isBeforeDate(t1, beginDate) || MKKDateTimeUtil.isAfterDate(t2, endDate))) {
				ExceptionHandler.throwCSException(
				        "İndirilecek belgenin işlem tarihi " + beginDate.toDateString(".") + " ile " + endDate.toDateString(".") + " arasında olmalıdır!");
			}

			if (MKKDateTimeUtil.isAfterDate(MKKDateTimeUtil.addDays(t1, +1), new MKKDateTime(turibProdDate))
			        || MKKDateTimeUtil.isAfterDate(MKKDateTimeUtil.addDays(t2, +1), new MKKDateTime(turibProdDate)))
				ExceptionHandler.throwCSException( new MKKDateTime(turibProdDate).toFormatedString(MKKDateTimeFormat.Date_Dot) + " tarihinden önceki kayıtlar için raporlama yapılmaktadır. ");

			return new MKKDateTime[] { t1, t2 };
		}
		catch (Exception e) {
			handleException(e);
		}
		return new MKKDateTime[] {};
	}

	/**
	 * ELUS_AS_ACC tablosundaki meta datalara göre Alım / Satım Belgelerini indiren servis AURORA Servis : MKK_DOWNLOAD_ELUS_AS_DOCUMENT
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DOWNLOAD_ELUS_AS_DOCUMENT, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_DOWNLOAD_ELUS_AS_DOCUMENT)
	public static CSBag downloadElusASDocument(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spout;
		try {
			spout = USUtil.accessControlProcessMessage(inBag, USConstants.PURPOSE_ELUS_RP382_AS_BELGESI, true, null, KSPConstants.REPORTS);

			USUtil.accessControlAskForPrivilage(spout.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER),
			        KSPConstants.REPORTS,
			        spout.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE),
			        spout.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE), "");

			File file = FtpUtil.getUniqueFileFromFTP(FtpParams.FTP_HOST_ELUS, inBag.get(FILE_NAME).toString(), null, false);

			String content = Base64Util.getBase64Encoder(FileUtil.convertFiletoByteArray(file));
			outBag.put(CONTENT, content);

			outBag.put(CORE_MESSAGE, "Seçilen dosya indirilmiştir.");
			outBag.put(CORE_INFO_MESSAGE_ID, KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_DOWNLOAD_SELECTED_ELUS_DOCUMENTS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_DOWNLOAD_SELECTED_ELUS_DOCUMENTS)
	public static CSBag downloadSelectedElusDocuments(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		String delimiter = "_";
		String zipExtension = ".zip";
		String directory = inBag.get(DIRECTORY).toString();
		try {
			USUtil.accessControlProcessMessage(inBag, USConstants.PURPOSE_ELUS_RP382_AS_BELGESI, true, null, KSPConstants.REPORTS);

			List<String> fileNameList = new ArrayList<>();
			for (int i = 0; i < inBag.getSize(TABLE); i++) {
				if (inBag.get(TABLE, i, CHECK).toBoolean())
					fileNameList.add(inBag.get(TABLE, i, FILE_NAME).toString());
			}

			if (fileNameList.isEmpty())
				ExceptionHandler.throwCSException("Lütfen indirilecek olan kayıtları seçiniz.");

			if (fileNameList.size() > 250)
				ExceptionHandler.throwCSException("Tek seferde 250 kayıt indirebilirsiniz.");

			String uniqueFileName = new MKKDateTime(true).toDateString() + delimiter + RP382_ELUS_ALIM_SATIM_BELGESI + (USUtil.getTalimatID()) + zipExtension;

			File zipFile = FtpUtil.getMultipleFilesFromFTP(FtpParams.FTP_HOST_ELUS, fileNameList, uniqueFileName);

			outBag.put(PATH, directory.substring(0, directory.lastIndexOf("\\") + 1) + uniqueFileName);
			outBag.put(CONTENT, Base64Util.getBase64Encoder(FileUtil.convertFiletoByteArray(zipFile)));

			outBag.put(CORE_MESSAGE, "Seçilen dosyalar " + uniqueFileName + " dosyasına indirilmiştir.");
			outBag.put(CORE_INFO_MESSAGE_ID, KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);

			FileUtil.deleteFile(zipFile);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	public static CSBag downloadFile(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		File mevitasFile = null;
		try {
			String content = "";
			String fileName = inBag.get(FILE_NAME).toString();

			if (StringUtils.isEmpty(fileName))
				ExceptionHandler.throwCSException("Dosya ismi boş olmamalidir!");

			mevitasFile = FtpUtil.getUniqueFileFromFTP(FtpParams.FTP_HOST_MEVITAS, fileName, null, false);
			byte[] b = new byte[((Long) (mevitasFile.length())).intValue()];
			try (FileInputStream fileInput = new FileInputStream(mevitasFile)) {
				if (fileInput.read(b) > 0)
					content = Base64Util.getBase64Encoder(b);
			}
			outBag.put(CONTENT, content);
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			try {
				FileUtil.deleteFile(mevitasFile);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
			}
		}
		return outBag;
	}

	/**
	 * Tarih aralığı için max min tarih aralığını dönen servis AURORA Servis : MKK_GET_FIRST_DAY_OF_PREVIOUS_YEAR
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_FIRST_DAY_OF_PREVIOUS_YEAR, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_FIRST_DAY_OF_PREVIOUS_YEAR)
	public static CSBag getFirstDayOfPreviousYear(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			outBag.put(FIRST_DAY_OF_PREVIOUS_YEAR, new MKKDateTime(MKKDateTimeUtil.addYears(new MKKDateTime(true), -2).getYear(), 1, 1).toString());
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
	
	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_WARNING_TURIB_PROD_DATE)
	public static CSBag getWarningTuribProdDate(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			
			StringBuilder warningContent = new StringBuilder();
			warningContent.append("Mevzuat değişikliği nedeniyle " + new MKKDateTime(turibProdDate).toFormatedString(MKKDateTimeFormat.Date_Dot)  + " ");
			warningContent.append("tarihinden itibaren ELÜS Alım/Satım Belgeleri MKK tarafından hazırlanmayacak olup bu ekrandan sadece belirtilen tarih öncesindeki ");
			warningContent.append("ELÜS Alım Satım Belgelerinize ulaşabilirsiniz. Mevzuat değişikliği kapsamında hazırlanan ELÜS İşlem Sonuç Belgesi, TÜRİB üyeleri (Ürün Piyasası Aracı Kuruluşlar) ");
			warningContent.append("tarafından Lisanslı depolar ile paylaşılacaktır.");
			
			outBag.put("WARNING", warningContent.toString());
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}
}
