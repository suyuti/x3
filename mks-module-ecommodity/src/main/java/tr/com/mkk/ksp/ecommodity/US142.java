package tr.com.mkk.ksp.ecommodity;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.ErrorCode;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Ecommodity)
public class US142 implements KSPConstants, USConstants {

	private static final String CSV_EXTENSION = ".csv";

	// Service parameters
	private static final String FILE_NAME = "FILE_NAME";
	private static final String TB_ORDER_SEQ = "ORDER_SEQ_NO";
	private static final String SETTLEMENT_DATE = "SETTLEMENT_DATE";
	private static final String TRADE_DATE = "TRADE_DATE";
	private static final String TB_NAME = "TB_NAME";
	private static final String FROM_MEMBER = "FROM_MEMBER";
	private static final String FROM_MBR_OID = "FROM_MBR_OID";
	private static final String RCV_MEMBER = "RCV_MEMBER";
	private static final String RCV_MBR_OID = "RCV_MBR_OID";
	private static final String FROM_ACC = "FROM_ACC";
	private static final String FROM_ACC_OID = "FROM_ACC_OID";
	private static final String RCV_ACC = "RCV_ACC";
	private static final String RCV_ACC_OID = "RCV_ACC_OID";
	private static final String ISIN = "ISIN";
	private static final String ISIN_MIC_OID = "ISIN_MIC_OID";
	private static final String ADD_DEF_CODE = "ADD_DEF_CODE";
	private static final String ADD_DEF_CODE_OID = "ADD_DEF_CODE_OID";
	private static final String AMOUNT = "AMOUNT";
	private static final String ERROR_CODE = "ERROR_CODE";
	private static final String ERROR_DESC = "ERROR_DESC";
	private static final String ERROR_CODE_OID = "ERROR_CODE_OID";

	// Process Package Msg Functions (Not defined!)
	private static final String MSG_FUNCTION_SUCCESS_PROCESS = "US142_SUCCESS_PROCESS";
	private static final String MSG_FUNCTION_ERROR_PROCESS = "US142_ERROR_PROCESS";
	private static final String MSG_FUNCTION_WITH_CORRECTION_PROCESS = "US142_WITH_CORRECTION_PROCESS";

	private static final String MKK_INST_OID = "MKK_INST_OID";
	private static final String ORDER_SEQ_NO = "ORDER_SEQ_NO";
	private static final String RUN_DETAIL = "RUN_DETAIL";
	private static final String ERROR_OCCURED = "ERROR_OCCURED";
	private static final String PROCESS_PACKAGE_OID = "PROCESS_PACKAGE_OID";
	private static final String TB_ORDER_LOG = " TB_ORDER_SEQ[ %s ] hata alindi. Hata: ";
	private static final String PROCESS_FILE_LOG = "processElusFile [ %s ] >> ";

	@MksService(serviceName = MksServiceEnum.US142_ELUS_PROCESS_TUBAS_FILE)
	public SP processElusFile(SP spIn) throws KSPException {
		SP spOut = new SP();
		int orderSum = 0;
		try {
			String logPrefix  = " ";
			List<SP> errorList = new ArrayList<>();
			List<SP> successList = new ArrayList<>();
			List<SP> withCorrectionList = new ArrayList<>();

			int dvpContactExistsRecordCount = 0;
			int contractDepositoryExistsRecordCount = 0;
			String[] keyCode;
			BigDecimal amount;
			CacheResult cacheResult;
			String contractIsinMicOid;
			BigDecimal contractAmount;
			boolean isContractExists;
			Date today = new MKKDateTime(true).getTime();
			String todayStr = (new MKKDateTime(true)).toString();
			String orderSeqNo; 
			String tradeDate;
			String settlementDate;
			String fromMemberId;
			String receiverMemberId; 
			String fromAccNo;
			String receiverAccNo; 
			String isin;
			String addDefCode; 
			String addDefCodeOid;
			ErrorCode sameAccErrorCode = new ErrorCodeModel().findByErrorCode(ErrorConstants.US82_errorCode);
			ErrorCode sameSeqNoErrorCode = new ErrorCodeModel().findByErrorCode(ErrorConstants.US90_errorCode);

			String userType = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE);
			String fileName = spIn.existsAndNotBlank(FILE_NAME) ? spIn.getAsString(FILE_NAME) : "BRUT_AS_" + TUBAS_TB_NAME + "_" + todayStr + CSV_EXTENSION;

			// Validation caches
			Map<String, CacheResult> tradeDateCache = new HashMap<>();
			Map<String, CacheResult> settlementDateCache = new HashMap<>();
			Map<String, CacheResult> addDefCodeCache = new HashMap<>();
			Map<String, CacheResult> isinCache = new HashMap<>();
			Map<String, CacheResult> senderMemberCache = new HashMap<>();
			Map<String, CacheResult> receiverMemberCache = new HashMap<>();
			Map<String[], CacheResult> senderAccountCache = new HashMap<>();
			Map<String[], CacheResult> receiverAccountCache = new HashMap<>();

			// For performance issues cache important infos
			Map<String, Object[]> contractOrderSeqMap = USUtil.getTubasContractOrderSeqNoList();
			List<String> depositoryOrderSeqList = USUtil.getTubasDepositoryOrderSeqNoList();
			List<String> dvpContractOrderSeqList = USUtil.getTubasDVPContractRecordList();

			List<String> dublicateSeqNoList = new ArrayList<>();
			List<String> addedSeqNoList = new ArrayList<>();

			// Get file content from FTP
			List<SP> fileContent = getFilesContent(fileName, TUBAS_TB_NAME, FtpParams.FTP_HOST_ELUS_UIB, dublicateSeqNoList);

			for (SP fileContentSP : fileContent) {
				isContractExists = false;
				orderSeqNo = fileContentSP.getAsString(TB_ORDER_SEQ);

				logPrefix = String.format(PROCESS_FILE_LOG, orderSeqNo);

				if (contractOrderSeqMap.containsKey(orderSeqNo)) {
					contractIsinMicOid = (String) contractOrderSeqMap.get(orderSeqNo)[0];
					contractAmount = (BigDecimal) contractOrderSeqMap.get(orderSeqNo)[1];
					boolean isDvpContactInfoExists = dvpContractOrderSeqList.contains(orderSeqNo + "#" + contractIsinMicOid);
					boolean isContractDepositoryInfoExists = depositoryOrderSeqList.contains(orderSeqNo);
					amount = fileContentSP.get(AMOUNT).toBigDecimal();

					// Şartlı virmana konu değilse ve adet değişimi söz konusu ise tekrar işlenecektir.
					if (!isDvpContactInfoExists && amount.compareTo(contractAmount) != 0)
						MkkLogger.log(MkkLevel.INFO, logPrefix + "Adet değişikliği olduğundan dolayı tekrar işleniyor. Mevcut adet : " + contractAmount + " Yeni adet : " + amount);

					else if (isDvpContactInfoExists || isContractDepositoryInfoExists) {
						if (isDvpContactInfoExists) {
							MkkLogger.log(MkkLevel.INFO, logPrefix + "Şartlı virmana konu olduğu için işlem yapılmayacak");
							dvpContactExistsRecordCount++;
						}
						else if (isContractDepositoryInfoExists) {
							MkkLogger.log(MkkLevel.INFO, logPrefix + "US144 çalıştığı için işlem yapılmayacak.");
							contractDepositoryExistsRecordCount++;
						}

						spIn.put(IS_DVP_CONTACT_EXISTS, isDvpContactInfoExists);
						spIn.put(IS_CONTACT_DEPO_EXISTS, isContractDepositoryInfoExists);
						spIn.put(KSPConstants.MESSAGE_PARAM_TYPE, KSPConstants.ELUS);
						spIn.put(KSPConstants.MESSAGE_PARAM_PURPOSE, USConstants.PURPOSE_ELUS_US42_DEPO_CONTROL);
						spIn.remove(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID);
						USUtil.makeNotificationInNewTx(spIn, orderSeqNo, ErrorConstants._0000_errorCode, "");

						continue;
					}

					isContractExists = true;
				}

				// ------------------------------------------------ 1. Same Order Seq No ------------------------------------------------------------------
				if (dublicateSeqNoList.contains(orderSeqNo)) {
					if (!addedSeqNoList.contains(orderSeqNo)) {
						fileContentSP.put(ERROR_CODE_OID, sameSeqNoErrorCode.getObjid());
						fileContentSP.put(ERROR_DESC, sameSeqNoErrorCode.getErrorDesc());
						fileContentSP.put(ERROR_CODE, sameSeqNoErrorCode.getErrorCode());
						addedSeqNoList.add(orderSeqNo);

						if (isContractExists)
							withCorrectionList.add(fileContentSP);
						else
							errorList.add(fileContentSP);
					}

					continue;
				}

				// ------------------------------------------------ 2. settlementDate --------------------------------------------------------------
				settlementDate = fileContentSP.getAsString(SETTLEMENT_DATE);
				if (!settlementDateCache.containsKey(settlementDate)) {
					settlementDateCache.put(settlementDate, new CacheResult(settlementDate));

					if (MKKDateTimeUtil.parseMKKDateFormattedString(settlementDate).before(today)) {
						settlementDateCache.put(settlementDate, new CacheResult(ErrorConstants.US51_errorCode, ""));
					}
					else {
						try {
							USUtil.getExchTranDate(KSPConstants.ELUS_PIYASASI, settlementDate);
						}
						catch (KSPException e) {
							settlementDateCache.put(settlementDate, new CacheResult(e.getCode(), ""));
						}
					}
				}

				cacheResult = settlementDateCache.get(settlementDate);
				addParamValue(fileContentSP, cacheResult, SETTLEMENT_DATE);
				if (cacheResult.isError()) {
					if(isContractExists)
						withCorrectionList.add(fileContentSP);
					else
						errorList.add(fileContentSP);

					continue;
				}

				// ------------------------------------------------ 3. tradeDate -------------------------------------------------------------------
				tradeDate = fileContentSP.getAsString(TRADE_DATE);
				if (!tradeDateCache.containsKey(tradeDate)) {
					tradeDateCache.put(tradeDate, new CacheResult(tradeDate));

					if (MKKDateTimeUtil.parseMKKDateFormattedString(tradeDate).before(today))
						tradeDateCache.put(tradeDate, new CacheResult(ErrorConstants.US51_errorCode, ""));
				}

				cacheResult = tradeDateCache.get(tradeDate);
				addParamValue(fileContentSP, cacheResult, TRADE_DATE);
				if (cacheResult.isError()) {
					if (isContractExists)
						withCorrectionList.add(fileContentSP);
					else
						errorList.add(fileContentSP);

					continue;
				}
				
				// ------------------------------------------------ 4. From Member ------------------------------------------------------------------
				fromMemberId = fileContentSP.getAsString(FROM_MEMBER);
				if (!senderMemberCache.containsKey(fromMemberId)) {
					try {
						senderMemberCache.put(fromMemberId, new CacheResult(USUtil.validateMember(userType, fromMemberId, ELUS, PURPOSE_ELUS_US42_EXCHANGE_CONTRACTS, MICS_ELUS, SENDER)));
					}
					catch (KSPException e) {
						senderMemberCache.put(fromMemberId, new CacheResult(e.getCode(), ""));
					}
				}

				cacheResult = senderMemberCache.get(fromMemberId);
				addParamValue(fileContentSP, cacheResult, FROM_MBR_OID);
				if (cacheResult.isError()) {
					if (isContractExists)
						withCorrectionList.add(fileContentSP);
					else
						errorList.add(fileContentSP);

					continue;
				}

				// ------------------------------------------------ 5. From Account -----------------------------------------------------------------
				fromAccNo = fileContentSP.getAsString(FROM_ACC);
				keyCode = new String[] { fromAccNo, fromMemberId };
				if (!senderAccountCache.containsKey(keyCode)) {
					try {
						senderAccountCache.put(keyCode, new CacheResult(USUtil.validateAccount(userType, ELUS, PURPOSE_ELUS_US42_EXCHANGE_CONTRACTS, fromMemberId, fromAccNo, SENDER)));
					}
					catch (KSPException e) {
						if (e.getCode().equals(ErrorConstants.Y001_errorCode)) {
							try {
								throw new KSPException(ErrorConstants.Y327_errorCode, "Gönderen hesap üyeye ait olmalıdır. Hesap No: {0} Uye Kodu: {1}", keyCode);
							}
							catch (KSPException kspExc) {
								senderAccountCache.put(keyCode, new CacheResult(kspExc.getCode(), kspExc.getMessage()));
							}
						}
						else
							senderAccountCache.put(keyCode, new CacheResult(e.getCode(), e.getMessage()));
					}
				}

				cacheResult = senderAccountCache.get(keyCode);
				addParamValue(fileContentSP, cacheResult, FROM_ACC_OID);
				if (cacheResult.isError()) {
					if (isContractExists)
						withCorrectionList.add(fileContentSP);
					else
						errorList.add(fileContentSP);

					continue;
				}

				// ------------------------------------------------ 6. Same Account ------------------------------------------------------------------
				if (fileContentSP.getAsString(FROM_MEMBER).equals(fileContentSP.getAsString(RCV_MEMBER)) && fileContentSP.getAsString(FROM_ACC).equals(fileContentSP.getAsString(RCV_ACC))) {
					try {
						throw new KSPException(ErrorConstants.US82_errorCode, "Gönderen hesap ile alan Hesap bilgileri farklı olmalıdır. Uye Kodu: {0} Hesap No: {1}",
						        new String[] { fileContentSP.getAsString(FROM_MEMBER), fileContentSP.getAsString(FROM_ACC) });
					}
					catch (KSPException kspExc) {
						fileContentSP.put(ERROR_CODE_OID, sameAccErrorCode.getObjid());
						fileContentSP.put(ERROR_DESC, kspExc.getMessage());
						fileContentSP.put(ERROR_CODE, kspExc.getCode());
						if (isContractExists)
							withCorrectionList.add(fileContentSP);
						else
							errorList.add(fileContentSP);
					}

					continue;
				}

				// ------------------------------------------------ 7. Receiver Member ------------------------------------------------------------
				receiverMemberId = fileContentSP.getAsString(RCV_MEMBER);
				if (!receiverMemberCache.containsKey(receiverMemberId)) {
					try {
						receiverMemberCache.put(receiverMemberId, new CacheResult(USUtil.validateMember(userType, receiverMemberId, ELUS, PURPOSE_ELUS_US42_EXCHANGE_CONTRACTS, MICS_ELUS, RECEIVER)));
					}
					catch (KSPException e) {
						receiverMemberCache.put(receiverMemberId, new CacheResult(e.getCode(), ""));
					}
				}

				cacheResult = receiverMemberCache.get(receiverMemberId);
				addParamValue(fileContentSP, cacheResult, RCV_MBR_OID);
				if (cacheResult.isError()) {
					if (isContractExists)
						withCorrectionList.add(fileContentSP);
					else
						errorList.add(fileContentSP);

					continue;
				}

				// ------------------------------------------------ 8. Receiver Account ----------------------------------------------------------
				receiverAccNo = fileContentSP.getAsString(RCV_ACC);
				keyCode = new String[] { receiverAccNo, receiverMemberId };
				if (!receiverAccountCache.containsKey(keyCode)) {
					try {
						receiverAccountCache.put(keyCode, new CacheResult(USUtil.validateAccount(userType, ELUS, PURPOSE_ELUS_US42_EXCHANGE_CONTRACTS, receiverMemberId, receiverAccNo, RECEIVER)));
					}
					catch (KSPException e) {
						if (e.getCode().equals(ErrorConstants.Y179_errorCode)) {
							try {
								throw new KSPException(ErrorConstants.Y328_errorCode, "Alan hesap üyeye ait olmalıdır. Hesap No: {0} Uye Kodu: {1}", keyCode);
							}
							catch (KSPException kspExc) {
								receiverAccountCache.put(keyCode, new CacheResult(kspExc.getCode(), kspExc.getMessage()));
							}
						}
						else
							receiverAccountCache.put(keyCode, new CacheResult(e.getCode(), e.getMessage()));
					}
				}

				cacheResult = receiverAccountCache.get(keyCode);
				addParamValue(fileContentSP, cacheResult, RCV_ACC_OID);
				if (cacheResult.isError()) {
					if (isContractExists)
						withCorrectionList.add(fileContentSP);
					else
						errorList.add(fileContentSP);

					continue;
				}

				// ------------------------------------------------ 9. Isin ----------------------------------------------------------------------
				isin = fileContentSP.getAsString(ISIN);
				if (!isinCache.containsKey(isin)) {
					try {
						isinCache.put(isin, new CacheResult(USUtil.validateISIN(isin, MICS_ELUS, userType, ELUS, PURPOSE_ELUS_US42_EXCHANGE_CONTRACTS)));
					}
					catch (KSPException e) {
						isinCache.put(isin, new CacheResult(e.getCode(), e.getMessage()));
					}
				}

				cacheResult = isinCache.get(isin);
				addParamValue(fileContentSP, cacheResult, ISIN_MIC_OID);
				if (cacheResult.isError()) {
					if (isContractExists)
						withCorrectionList.add(fileContentSP);
					else
						errorList.add(fileContentSP);

					continue;
				}

				// ------------------------------------------------ 10. AddDefCode -----------------------------------------------------------------
				addDefCode = fileContentSP.getAsString(ADD_DEF_CODE);
				if (!addDefCodeCache.containsKey(addDefCode)) {
					addDefCodeOid = USUtil.getAddDefCodeOid(addDefCode);
					if (StringUtils.isNotBlank(addDefCodeOid))
						addDefCodeCache.put(addDefCode, new CacheResult(addDefCodeOid));
					else
						addDefCodeCache.put(addDefCode, new CacheResult(ErrorConstants.TM407_errorCode, ""));
				}

				cacheResult = addDefCodeCache.get(addDefCode);
				addParamValue(fileContentSP, cacheResult, ADD_DEF_CODE_OID);
				if (cacheResult.isError()) {
					if (isContractExists)
						withCorrectionList.add(fileContentSP);
					else
						errorList.add(fileContentSP);

					continue;
				}

				if (isContractExists)
					withCorrectionList.add(fileContentSP);
				else
					successList.add(fileContentSP);
			}

			// Clear objects
			contractOrderSeqMap = null;
			depositoryOrderSeqList = null;
			dvpContractOrderSeqList = null;
			tradeDateCache = null;
			settlementDateCache = null;
			addDefCodeCache = null;
			isinCache = null;
			senderMemberCache = null;
			receiverMemberCache = null;
			senderAccountCache = null;
			receiverAccountCache = null;

			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamValue(GENERAL_PARAM_US142_PACKAGE_SIZE, "100"));

			// Success Rows
			if (!successList.isEmpty()) {
				MkkLogger.log(MkkLevel.INFO, logPrefix + successList.size() + " başarılı işlem paketleniyor...");
				orderSum += successList.size();
				sortPackageContent(successList);

				PackageUtil.doPackaging(successList,
				        packageSize,
				        spIn,
				        MSG_FUNCTION_SUCCESS_PROCESS,
				        JMSConstants.WEBLOGIC_JMS_ECOMMODITY_QUEUE,
				        MksServiceEnum.US142_ELUS_PROCESS_TUBAS_SUCCESS_FILE_PACKAGE,
				        true);
			}

			// Error Rows
			if (!errorList.isEmpty()) {
				MkkLogger.log(MkkLevel.INFO, logPrefix + errorList.size() + " hatalı islem paketleniyor...");
				orderSum += errorList.size();
				PackageUtil.doPackaging(errorList,
				        packageSize,
				        spIn,
				        MSG_FUNCTION_ERROR_PROCESS,
				        JMSConstants.WEBLOGIC_JMS_ECOMMODITY_QUEUE,
				        MksServiceEnum.US142_ELUS_PROCESS_TUBAS_ERROR_FILE_PACKAGE,
				        true);
			}

			// With Corrections
			if (!withCorrectionList.isEmpty()) {
				MkkLogger.log(MkkLevel.INFO, logPrefix + withCorrectionList.size() + " duzeltme islemi paketleniyor...");
				orderSum += withCorrectionList.size();
				sortPackageContent(withCorrectionList);

				PackageUtil.doPackaging(withCorrectionList,
				        packageSize,
				        spIn,
				        MSG_FUNCTION_WITH_CORRECTION_PROCESS,
				        JMSConstants.WEBLOGIC_JMS_ECOMMODITY_QUEUE,
				        MksServiceEnum.US142_ELUS_PROCESS_TUBAS_FILE_WITH_CORRECTION_PACKAGE,
				        true);
			}

			StringBuilder runDescBuilder = new StringBuilder();
			if (dvpContactExistsRecordCount == 0 && contractDepositoryExistsRecordCount == 0)
				runDescBuilder.append("İşlem başarıyla gerçekleştirilmiştir.");

			runDescBuilder.append("Toplam işlem adedi [ " + fileContent.size() + " ]");

			if (dvpContactExistsRecordCount > 0)
				runDescBuilder.append(".....ŞV'ye konu kayıt sayısı [ " + dvpContactExistsRecordCount + " ]");

			if (contractDepositoryExistsRecordCount > 0)
				runDescBuilder.append(".....US144 çalıştığı için işlenmeyen kayıt sayısı [ " + contractDepositoryExistsRecordCount + " ]");

			spOut.put(RUN_DESC, runDescBuilder.toString());
		}
		catch (Exception e) {
			USUtil.makeNotificationInNewTx(spIn, "1", e);
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}

		return spOut;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.US142_ELUS_PROCESS_TUBAS_SUCCESS_FILE_PACKAGE)
	public SP processSuccessPackage(SP spIn) throws KSPException {
		SP spout = new SP();
		try {
			String packageOid = spIn.getAsString(PROCESS_PACKAGE_OID);
			String logPrefix = "processSuccessPackage" + String.format(PackageUtil.PROCESS_PACKAGE, packageOid);
			List<SP> packageListSP = (List<SP>) PackageUtil.getPackageContent(packageOid);

			SP serviceOut;
			int successCount = 0;
			for (SP executeSP : packageListSP) {
				executeSP.setServiceName(MksServiceEnum.US142_ELUS_PROCESS_TUBAS_SUCCESS_FILE_CONTENT);
				try {
					executeSP.putAll(spIn);
					serviceOut = ServiceExecuter.executeInNewTx(executeSP);
					if (!serviceOut.existsAndNotBlank(ERROR_OCCURED))
						successCount++;
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + String.format(TB_ORDER_LOG, executeSP.getAsStringNotFound(TB_ORDER_SEQ)) + e.getMessage());
				}
			}

			spout.put(RUN_DETAIL, "Başarı oranı (Yeni) : " + successCount + " / " + packageListSP.size());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.US142_ELUS_PROCESS_TUBAS_ERROR_FILE_PACKAGE)
	public SP processErrorPackage(SP spIn) throws KSPException {
		SP spout = new SP();
		try {
			String packageOid = spIn.getAsString(PROCESS_PACKAGE_OID);
			String logPrefix = "processErrorPackage" + String.format(PackageUtil.PROCESS_PACKAGE, packageOid);
			List<SP> packageListSP = (List<SP>) PackageUtil.getPackageContent(packageOid);

			int successCount = 0;
			for (SP executeSP : packageListSP) {
				executeSP.setServiceName(MksServiceEnum.US42_ELUS_SAVE_CONTRACT_INFO);
				try {
					executeSP.putAll(spIn);
					ServiceExecuter.executeInNewTx(executeSP);
					successCount++;
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + String.format(TB_ORDER_LOG, executeSP.getAsStringNotFound(TB_ORDER_SEQ)) + e.getMessage());
				}
			}

			spout.put(RUN_DETAIL, "Başarı oranı (Hatalı) : " + successCount + " / " + packageListSP.size());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.US142_ELUS_PROCESS_TUBAS_FILE_WITH_CORRECTION_PACKAGE)
	public SP processFileWithCorrectionPackage(SP spIn) throws KSPException {
		SP spout = new SP();
		try {
			
			String packageOid = spIn.getAsString(PROCESS_PACKAGE_OID);
			String logPrefix = "processSuccessPackage >> PackageId[ " + packageOid + " ] >> ";
			List<SP> packageListSP = (List<SP>) PackageUtil.getPackageContent(packageOid);

			SP serviceOut;
			int successCount = 0;
			for (SP executeSP : packageListSP) {
				executeSP.setServiceName(MksServiceEnum.US142_ELUS_PROCESS_TUBAS_FILE_CONTENT_WITH_CORRECTION);
				try {
					executeSP.putAll(spIn);
					serviceOut = ServiceExecuter.executeInNewTx(executeSP);
					if (!serviceOut.existsAndNotBlank(ERROR_OCCURED))
						successCount++;
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + String.format(TB_ORDER_LOG, executeSP.getAsStringNotFound(TB_ORDER_SEQ)) + e.getMessage());
				}
			}

			spout.put(RUN_DETAIL, "Başarı oranı (Duzeltme): " + successCount + " / " + packageListSP.size());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	@MksService(serviceName = MksServiceEnum.US142_ELUS_PROCESS_TUBAS_SUCCESS_FILE_CONTENT)
	public SP processSuccessFileContent(SP spIn) throws KSPException {
		SP instSp = null;
		SP resultSP = new SP();
		try {
			String fileName = spIn.getAsString(FILE_NAME);
			String tbName = spIn.getAsString(TB_NAME);
			String orderSeqNo = spIn.getAsString(TB_ORDER_SEQ);
			String settlementDate = spIn.getAsString(SETTLEMENT_DATE);
			String tradeDate = spIn.getAsString(TRADE_DATE);
			String fromMbrOid = spIn.getAsString(FROM_MBR_OID);
			String rcvMbrOid = spIn.getAsString(RCV_MBR_OID);
			String fromAccOid = spIn.getAsString(FROM_ACC_OID);
			String rcvAccOid = spIn.getAsString(RCV_ACC_OID);
			String isinMicOid = spIn.getAsString(ISIN_MIC_OID);
			String addDefCodeOid = spIn.getAsString(ADD_DEF_CODE_OID);
			BigDecimal amount = spIn.get(AMOUNT).toBigDecimal();
			String messageOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			String logPrefix = "processTubasSuccessFileContent [ " + orderSeqNo + " ] >> ";

			MkkLogger.log(MkkLevel.INFO, logPrefix + "için işlem başladı");

			String errorCode = null;
			String errorDesc = "";
			String errorCodeOid = new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getObjid();
			String fromSubAccCode = CacheUtil.getGeneralParamValue(USConstants.GENERAL_PARAM_ELUS_BLOCKAGE_SUB_ACC_CODE, KSPConstants.TURIB_BLOKAJ);

			try {
				instSp = USUtil.createInstruction(
				        USUtil.getTalimatID(),
				        orderSeqNo,
				        USUtil.findInstructionCode(KSPConstants.ELUS_TICARET_BORSASI_BLOKAJ_TALIMATI).getAsString("MKK_INST_CODE_OID"),
				        new MKKDateTime(true).toDateString(),
				        addDefCodeOid,
				        StringUtils.equals(settlementDate, tradeDate) ? KSPConstants.ANLIK : KSPConstants.BEKLEYEN,
				        new MKKDateTime(false).toTimeString(),
				        amount,
				        amount,
				        new MKKDateTime(true).toDateString(),
				        new MKKDateTime(0, 0, 0, 0).toTimeString(),
				        settlementDate,
				        StringUtils.equals(settlementDate, tradeDate) ? new MKKDateTime(23, 59, 0, 0).toTimeString()
				                : CacheUtil.getGeneralParamByKeyCode("US42_VL_END_TIME", KSPConstants.DEFAULT_INST_END_TIME).getKeyValue(),
				        KSPConstants.HAYIR,
				        new BigDecimal(KSPConstants.TALIMAT_ONCELIK_BES),
				        fromMbrOid,
				        fromMbrOid,
				        fromAccOid,
				        fromAccOid,
				        isinMicOid,
				        USUtil.getSubAccountFromCode(fromSubAccCode),
				        USUtil.getSubAccountFromCode(KSPConstants.TICARET_BORSASI_BLOKAJ),
				        BigDecimal.ONE,
				        BigDecimal.ONE,
				        messageOid);
			}
			catch (KSPException e) {
				MkkLogger.log(MkkLevel.INFO, logPrefix + "Talimat olustururken hata alinmistir" + e.getMessage());

				errorCode = e.getCode();
				ErrorCode errorCodeObj = new ErrorCodeModel().findByErrorCode(errorCode);
				if (errorCodeObj == null)
					errorCodeObj = new ErrorCodeModel().findByErrorCode(ErrorConstants.SYS0_errorCode);

				errorDesc = errorCodeObj.getErrorDesc();
				errorCodeOid = errorCodeObj.getObjid();
				resultSP.put(ERROR_OCCURED, true);
			}

			SP contractSP = new SP();
			contractSP.setServiceName(MksServiceEnum.US42_ELUS_SAVE_CONTRACT_INFO);
			contractSP.put(FILE_NAME, fileName);
			contractSP.put(MKK_INST_OID, null == instSp ? "" : instSp.getAsString(MKK_INST_OID));
			contractSP.put(ORDER_SEQ_NO, orderSeqNo);
			contractSP.put(SETTLEMENT_DATE, settlementDate);
			contractSP.put(TRADE_DATE, tradeDate);
			contractSP.put(TB_NAME, tbName);
			contractSP.put(FROM_MBR_OID, fromMbrOid);
			contractSP.put(RCV_MBR_OID, rcvMbrOid);
			contractSP.put(FROM_ACC_OID, fromAccOid);
			contractSP.put(RCV_ACC_OID, rcvAccOid);
			contractSP.put(ISIN_MIC_OID, isinMicOid);
			contractSP.put(ADD_DEF_CODE_OID, addDefCodeOid);
			contractSP.put(AMOUNT, amount);
			contractSP.put(ERROR_CODE_OID, errorCodeOid);
			contractSP.put(ERROR_DESC, errorDesc);

			ServiceExecuter.execute(contractSP);

			MkkLogger.log(MkkLevel.INFO, logPrefix + "için işlem tamamlandı");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return resultSP;
	}

	@MksService(serviceName = MksServiceEnum.US142_ELUS_PROCESS_TUBAS_FILE_CONTENT_WITH_CORRECTION)
	public SP processFileContentWithCorrection(SP spIn) throws KSPException {
		try {
			// Remove contactInfo, cancel inst.
			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.ELUS_US45_REMOVE_CONTRACTS_CANCEL_INST);
			serviceSP.put(TB_NAME, spIn.getAsString(TB_NAME));
			serviceSP.put(ORDER_SEQ_NO, spIn.getAsString(TB_ORDER_SEQ));
			serviceSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));

			ServiceExecuter.execute(serviceSP);

			SP processSP = new SP(spIn);
			if (spIn.existsAndNotEmpty(ERROR_CODE))
				processSP.setServiceName(MksServiceEnum.US42_ELUS_SAVE_CONTRACT_INFO);
			else
				processSP.setServiceName(MksServiceEnum.US142_ELUS_PROCESS_TUBAS_SUCCESS_FILE_CONTENT);

			ServiceExecuter.execute(processSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	private static List<SP> getFilesContent(String fileName, String tbName, Enum<FtpParams> ftpParam, List<String> dublicateSeqNoList) throws KSPException {
		String logPrefix = "getFilesContent >> [ " + tbName + " ]";

		File file;
		List<SP> resultList = new ArrayList<>();
		List<String> seqNoList = new ArrayList<>();
		try {
			file = FtpUtil.getUniqueFileFromFTP(ftpParam, fileName, null);
			try(BufferedReader in = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))){

			String str;
			String tbname;
			String orderSeq;
			SP fileContent;
			while ((str = in.readLine()) != null) {
				String[] data = str.split(",");
				tbname = data[0];
				if (StringUtils.isBlank(tbname))
					continue;

				orderSeq = data[1];

				// – Borsa Kodu, Borsa İşlem Numarası, Borsa İşlem Tarihi, Takas Tarihi, Satıcı Üye, Satıcı Hesap, Alıcı Üye, Alıcı Hesap, ISIN, Ektanım, Adet
				fileContent = new SP();
				fileContent.put(TB_NAME, tbname);
				fileContent.put(TB_ORDER_SEQ, orderSeq);
				fileContent.put(TRADE_DATE, data[2].trim());
				fileContent.put(SETTLEMENT_DATE, data[3].trim());
				fileContent.put(FROM_MEMBER, data[4].trim());
				fileContent.put(FROM_ACC, data[5].trim());
				fileContent.put(RCV_MEMBER, data[6].trim());
				fileContent.put(RCV_ACC, data[7].trim());
				fileContent.put(ISIN, data[8].trim());
				fileContent.put(ADD_DEF_CODE, data[9].trim());
				fileContent.put(AMOUNT,  BigDecimal.valueOf(Double.parseDouble(data[10])).setScale(3, RoundingMode.DOWN));

				// For ECExchangeContract data
				fileContent.put(FILE_NAME, fileName);

				resultList.add(fileContent);

				// Check nonunique seq no
				if (seqNoList.contains(orderSeq))
					dublicateSeqNoList.add(orderSeq);
				else
					seqNoList.add(orderSeq);
			}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}finally {
			MkkLogger.log(MkkLevel.INFO,logPrefix);
		}
		return resultList;
	}

	private void sortPackageContent(List<SP> resultList) {
		Collections.sort(resultList, new Comparator<SP>() {
			public int compare(SP firstSP, SP secondSP) {
				int compareResult = 1;
				try {
					compareResult = firstSP.getAsString(FROM_MEMBER).compareTo(secondSP.getAsString(FROM_MEMBER));

					if (compareResult == 0) {
						compareResult = firstSP.getAsString(FROM_ACC).compareTo(secondSP.getAsString(FROM_ACC));

						if (compareResult == 0) {
							compareResult = firstSP.getAsString(TB_ORDER_SEQ).compareTo(secondSP.getAsString(TB_ORDER_SEQ));

							if (compareResult == 0) {
								compareResult = firstSP.getAsString(ISIN).compareTo(secondSP.getAsString(ISIN));

								if (compareResult == 0)
									compareResult = firstSP.get(AMOUNT).toBigDecimal().compareTo(secondSP.get(AMOUNT).toBigDecimal());
								else
									return compareResult * (-1);
							}
						}
					}
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, "Siralama isleminde hata alindi !!" + e.getMessage());
				}

				return compareResult;
			}
		});
	}

	private void addParamValue(SP spIn, CacheResult cacheResult, String paramKey) {
		if (cacheResult.isError()) {
			spIn.put(ERROR_CODE_OID, cacheResult.errorCodeOid);
			spIn.put(ERROR_DESC, cacheResult.errorDesc);
			spIn.put(ERROR_CODE, cacheResult.errorCode);
		}
		else
			spIn.put(paramKey, cacheResult.objid);
	}

	private static class CacheResult {
		private String errorCode;
		private String errorCodeOid;
		private String errorDesc;
		private String objid;

		public CacheResult(String objid) {
			super();
			this.objid = objid;
		}

		public CacheResult(String errorCode, String errorDesc) {
			super();
			this.errorCode = errorCode;

			ErrorCode errorCodeObj = new ErrorCodeModel().findByErrorCode(errorCode);
			if (errorCodeObj == null)
				errorCodeObj = new ErrorCodeModel().findByErrorCode(ErrorConstants.SYS0_errorCode);

			this.errorCodeOid = errorCodeObj.getObjid();
			if (StringUtils.isBlank(errorDesc))
				this.errorDesc = errorCodeObj.getErrorDesc();
			else
				this.errorDesc = errorDesc;
		}

		public boolean isError() {
			return StringUtils.isNotBlank(errorCode);
		}
	}

}