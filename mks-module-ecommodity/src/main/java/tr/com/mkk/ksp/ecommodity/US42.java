package tr.com.mkk.ksp.ecommodity;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.account.orm.Account;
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
import tr.com.mkk.ksp.ecommodity.orm.ECExchangeContract;
import tr.com.mkk.ksp.ecommodity.orm.ECExchangeContractsDepository;
import tr.com.mkk.ksp.ecommodity.orm.ECStockExchange;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Ecommodity)
public class US42 implements KSPConstants, USConstants {

	String localDateStr = new MKKDateTime(true).toDateString();
	String localTimeStr = new MKKDateTime(false).toTimeString();
	String localTimeOfStr1 = new MKKDateTime(0, 0, 0, 0).toTimeString();
	String localTimeOfStr2 = new MKKDateTime(23, 59, 0, 0).toTimeString();


	private static final String CSV_EXTENSION = ".csv";

	@MksService(serviceName = MksServiceEnum.US42_ELUS_PROCESS_FTP_FILE)
	public SP processElusFTPFiles(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String tarih = (new MKKDateTime(true)).toString();
			String tbNameParam = spIn.getAsStringNotFound(TB_NAME);
			String fileNameParam = spIn.getAsStringNotFound(FILE_NAME);

			if (StringUtils.isNotBlank(fileNameParam) && StringUtils.isBlank(tbNameParam))
				throw new KSPException(ErrorConstants.US75_errorCode, "TB_NAME parametresi boş geçilemez.");

			List<ECStockExchange> stockExchangeList = new ArrayList<>();

			if (StringUtils.isNotBlank(tbNameParam)) {
				String[] tbNameParams = tbNameParam.split(",");
				if (tbNameParams.length > 0) {
					for (int i = 0; i < tbNameParams.length; i++)
						stockExchangeList.add(USUtil.getStockExchangeByTvsStockCode(tbNameParams[i]));
				}
			}
			else
				stockExchangeList = USUtil.getStockExchangeList();

			spIn.put(JOB_QUERY_SIZE, stockExchangeList.size());

			String tbName;
			String logPrefix;
			Set<String> errorTbNameList = new HashSet<>();
			Set<String> successTbNameList = new HashSet<>();

			SP serviceSP = new SP();
			String fileName;
			serviceSP.putAll(spIn);
			serviceSP.setServiceName(MksServiceEnum.US42_ELUS_PROCESS_FTP_FILE_BY_TB_NAME);

			for (ECStockExchange ecStockExchange : stockExchangeList) {
				tbName = ecStockExchange.getTvsStockCode();
				logPrefix = "processElusFTPFiles >> TBName [ " + tbName + " ] ";

				if (!Boolean.TRUE.equals(ecStockExchange.isInProcess())) {
					MkkLogger.log(MkkLevel.INFO, logPrefix + " US42'ye konu olmadığından işlenmedi.");
					continue;
				}

				if (StringUtils.isBlank(ecStockExchange.getInFtpParam())) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + " için FTP tanımı bulunmamaktadır !");
					errorTbNameList.add(tbName);
					continue;
				}

				fileName = StringUtils.isNotBlank(fileNameParam) ? fileNameParam : "BRUT_AS_" + tbName + "_" + tarih + CSV_EXTENSION;

				serviceSP.put(TB_NAME, tbName);
				serviceSP.put(FILE_NAME, fileName);
				serviceSP.put(RUN_DETAIL, tbName + " işlemleri");
				serviceSP.put(FTP_PARAM, ecStockExchange.getInFtpParam());

				MkkLogger.log(MkkLevel.INFO, logPrefix + " işlenmek üzere kuyruga gönderildi.");

				ServiceExecuter.executeBatchInQueueNewTx(serviceSP, JMSConstants.WEBLOGIC_JMS_ECOMMODITY_QUEUE);

				successTbNameList.add(tbName);
			}

			if (!errorTbNameList.isEmpty())
				spOut.put(RUN_DESC, USUtil.getRunDescError(successTbNameList, errorTbNameList));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.US42_ELUS_PROCESS_FTP_FILE_BY_TB_NAME)
	public SP processElusFTPFileByTbName(SP spIn) throws KSPException {
		SP spOut = new SP();
		String logPrefix = "processElusFTPFileByTbName >> ";
		String tbName = "";
		try {
			tbName = spIn.getAsString(TB_NAME);
			String fileName = spIn.getAsString(FILE_NAME);
			String ftpParam = spIn.getAsString(FTP_PARAM);
			logPrefix = logPrefix + "TBName [ " + tbName + " ] ";

			List<SP> filesContent = getFilesContent(fileName, tbName, ftpParam, spIn);

			MkkLogger.log(MkkLevel.INFO, logPrefix + "List size : " + filesContent.size());

			SP resultSP;
			int failCount = 0;
			int successCount = 0;
			for (SP filesContentSP : filesContent) {
				try {
					filesContentSP.setServiceName(MksServiceEnum.US42_ELUS_PROCESS_FTP_FILE_CONTENT);
					// For notification
					filesContentSP.putAll(spIn, new String[] { MESSAGE_PARAM_MESSAGE_OID, MESSAGE_PARAM_SENDER_USER_TYPE, MESSAGE_PARAM_TYPE, MESSAGE_PARAM_PURPOSE });

					resultSP = ServiceExecuter.executeInNewTx(filesContentSP);
					if (resultSP.existsAndNotBlank(ERROR_OCCURED))
						failCount++;
					else
						successCount++;
				}
				catch (KSPException e) {
					failCount++;
					USUtil.makeNotificationInNewTx(filesContentSP, filesContentSP.getAsString(TB_ORDER_SEQ), e.getCode(), e.getMessage());
				}
			}

			spOut.put(RUN_DETAIL, tbName + " için başarılı işlem : " + successCount + " hatalı işlem : " + failCount);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + "Error occured !! ", e);
			USUtil.makeNotificationInNewTx(spIn, "1", e);
			spOut.put(RUN_DETAIL, tbName + " için işlem hata aldı. Hata : " + e.getMessage());
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.US42_ELUS_PROCESS_FTP_FILE_CONTENT)
	public SP processElusFTPFileContent(SP spIn) throws KSPException {
		SP instSp = null;
		SP resultSP = new SP();
		try {
			Account account = null;
			String fromMbrOid = null;
			String rcvMbrOid = null;
			String fromAccOid = null;
			String rcvAccOid = null;
			String isinMicOid = null;
			String addDefCodeOid = null;
			String fromMbrId = spIn.getAsString(FROM_MEMBER);
			String rcvMbrId = spIn.getAsString(RCV_MEMBER);
			String fromAccNo = spIn.getAsString(FROM_ACC);
			String rcvAccNo = spIn.getAsString(RCV_ACC);
			String isin = spIn.getAsString(ISIN);
			String addDefCode = spIn.getAsString(ADD_DEF_CODE);
			BigDecimal amount = spIn.get(AMOUNT).toBigDecimal();
			String fileName = spIn.getAsString(FILE_NAME);
			String tbName = spIn.getAsString(TB_NAME);
			String orderSeqNo = spIn.getAsString(TB_ORDER_SEQ);
			String settlementDate = spIn.getAsString(SETTLEMENT_DATE);
			String tradeDate = spIn.getAsString(TRADE_DATE);

			String errorDesc = "";
			String errorCode = null;
			String errorCodeOid = ErrorConstants._0000_errorCode;
			String userType = spIn.getAsString(MESSAGE_PARAM_SENDER_USER_TYPE);
			String messageOid = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			String successErrorCodeOid = new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getObjid();

			String logPrefix = "processElusFTPFileContent >> TBName [ " + tbName + " ] OrderSeqNo [ " + orderSeqNo + " ] : ";

			MkkLogger.log(MkkLevel.INFO, logPrefix + "için işlem başladı");

			ECExchangeContract exchContractInfo = USUtil.getExchContractInfo(tbName, orderSeqNo);
			if (exchContractInfo != null) {
				ECExchangeContractsDepository exchContractsDepo = USUtil.getExchangeContractsDepositoryRecords(tbName, orderSeqNo, false);

				// Success
				if (successErrorCodeOid.equals(exchContractInfo.getErrorCodeOid())) {
					boolean isDvpContactInfoExists = USUtil.isDvpContactInfoExists(orderSeqNo, exchContractInfo.getIsinMicOid());
					boolean isContractDepositoryInfoExists = (exchContractsDepo != null);

					// Şartlı virmana konu değilse ve adet değişimi söz konusu ise tekrar işlenecektir.
					if (!isDvpContactInfoExists && amount.compareTo(exchContractInfo.getAmount()) != 0)
						MkkLogger.log(MkkLevel.INFO, logPrefix + "Adet değişikliği olduğundan dolayı tekrar işleniyor. Mevcut adet : " + exchContractInfo.getAmount() + " Yeni adet : " + amount);
					else if (isDvpContactInfoExists || isContractDepositoryInfoExists) {
						if (isDvpContactInfoExists)
							MkkLogger.log(MkkLevel.INFO, logPrefix + "Şartlı virmana konu olduğu için işlem yapılmadı.");
						else if(isContractDepositoryInfoExists)
							MkkLogger.log(MkkLevel.INFO, logPrefix + "US44 çalıştığı için işlem yapılmadı.");

						spIn.put(IS_DVP_CONTACT_EXISTS, isDvpContactInfoExists);
						spIn.put(IS_CONTACT_DEPO_EXISTS, isContractDepositoryInfoExists);
						spIn.put(MESSAGE_PARAM_TYPE, ELUS);
						spIn.put(MESSAGE_PARAM_PURPOSE, USConstants.PURPOSE_ELUS_US42_DEPO_CONTROL);
						spIn.remove(MESSAGE_PARAM_MSG_FUNCTION_OID);
						USUtil.makeNotificationInNewTx(spIn, orderSeqNo, ErrorConstants._0000_errorCode, "");

						return new SP();
					}
				}

				// Remove contactInfo, cancel inst.
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.ELUS_US45_REMOVE_CONTRACTS_CANCEL_INST);
				serviceSP.put(TB_NAME, tbName);
				serviceSP.put(ORDER_SEQ_NO, orderSeqNo);
				serviceSP.put(MESSAGE_PARAM_MESSAGE_OID, messageOid);

				ServiceExecuter.execute(serviceSP);
			}

			// Validations
			String validationLogPrefix = logPrefix + "validasyon hatası!! ";

			Date today = new MKKDateTime(true).getTime();
			if (MKKDateTimeUtil.parseMKKDateFormattedString(settlementDate).before(today) || MKKDateTimeUtil.parseMKKDateFormattedString(tradeDate).before(today)) {
				errorCode = ErrorConstants.US51_errorCode;

				MkkLogger.log(MkkLevel.INFO, validationLogPrefix + "Tarih kontrolü yapılırken hata alınmıştır. Hata kodu :" + errorCode);
			}

			try {
				fromMbrOid = USUtil.validateMember(userType, fromMbrId, ELUS, PURPOSE_ELUS_US42_EXCHANGE_CONTRACTS, MICS_ELUS, SENDER);
			}
			catch (KSPException e) {
				errorCode = e.getCode();

				MkkLogger.log(MkkLevel.INFO, validationLogPrefix + "Gönderen üye validate edilirken hata alınmıştır. Üye Kodu : [" + fromMbrId + "] Hata : " + e.getMessage());
			}

			try {
				rcvMbrOid = USUtil.validateMember(userType, rcvMbrId, ELUS, PURPOSE_ELUS_US42_EXCHANGE_CONTRACTS, MICS_ELUS, RECEIVER);
			}
			catch (KSPException e) {
				errorCode = e.getCode();

				MkkLogger.log(MkkLevel.INFO, validationLogPrefix + "Alan üye validate edilirken hata alınmıştır. Üye Kodu : [" + rcvMbrId + "] Hata : " + e.getMessage());
			}

			try {
				account = USUtil.getAccount(fromMbrId, fromAccNo);
				if (account == null)
					throw new KSPException(ErrorConstants.Y327_errorCode, "Gönderen hesap üyeye ait olmalıdır. Hesap No: {0} Uye Kodu: {1}", new String[] { fromAccNo, fromMbrId });
			}
			catch (KSPException e) {
				if (errorCode == null) {
					errorCode = ErrorConstants.Y327_errorCode;
					errorDesc = e.getMessage();
				}

				MkkLogger.log(MkkLevel.INFO, validationLogPrefix + errorDesc);
			}

			try {
				account = USUtil.getAccount(rcvMbrId, rcvAccNo);
				if (account == null)
					throw new KSPException(ErrorConstants.Y328_errorCode, "Alan hesap üyeye ait olmalıdır. Hesap No: {0} Uye Kodu: {1}", new String[] { rcvAccNo, rcvMbrId });
			}
			catch (Exception e) {
				if (errorCode == null) {
					errorCode = ErrorConstants.Y328_errorCode;
					errorDesc = e.getMessage();
				}

				MkkLogger.log(MkkLevel.INFO, validationLogPrefix + errorDesc);
			}

			try {
				fromAccOid = USUtil.validateAccount(userType, ELUS, PURPOSE_ELUS_US42_EXCHANGE_CONTRACTS, fromMbrId, fromAccNo, SENDER);
			}
			catch (KSPException e) {
				if (errorCode == null)
					errorCode = e.getCode();

				MkkLogger.log(MkkLevel.INFO,
				        validationLogPrefix + "Gönderen hesap validate edilirken hata alınmıştır. Üye Kodu : [" + fromMbrId + "] Hesap No : [" + fromAccNo + "] Hata : " + e.getMessage());
			}

			try {
				rcvAccOid = USUtil.validateAccount(userType, ELUS, PURPOSE_ELUS_US42_EXCHANGE_CONTRACTS, rcvMbrId, rcvAccNo, RECEIVER);
			}
			catch (KSPException e) {
				if (errorCode == null)
					errorCode = e.getCode();

				MkkLogger.log(MkkLevel.INFO,
				        validationLogPrefix + "Gönderen hesap validate edilirken hata alınmıştır. Üye Kodu : [" + rcvMbrId + "] Hesap No : [" + rcvAccNo + "] Hata : " + e.getMessage());
			}

			try {
				isinMicOid = USUtil.validateISIN(isin, MICS_ELUS, userType, ELUS, PURPOSE_ELUS_US42_EXCHANGE_CONTRACTS);
			}
			catch (KSPException e) {
				if (errorCode == null)
					errorCode = e.getCode();

				MkkLogger.log(MkkLevel.INFO, validationLogPrefix + "Isin validate edilirken hata alınmıştır. Isin : [" + isin + "] Hata : " + e.getMessage());
			}

			try {
				USUtil.getExchTranDate(ELUS_PIYASASI, settlementDate);
			}
			catch (KSPException e) {
				if (errorCode == null)
					errorCode = e.getCode();

				MkkLogger.log(MkkLevel.INFO, validationLogPrefix + "Piyasa tarihi alınırken hata alınmıştır. Tarih : [" + settlementDate + "] Hata : " + e.getMessage());
			}

			addDefCodeOid = USUtil.getAddDefCodeOid(addDefCode);

			boolean instErrorOccured = false;
			if (StringUtils.isBlank(errorCode)) {
				try {
					instSp = USUtil.createInstruction(
					        USUtil.getTalimatID(),
					        orderSeqNo,
					        USUtil.findInstructionCode(ELUS_TICARET_BORSASI_BLOKAJ_TALIMATI).getAsString(MKK_INST_CODE_OID),
					        localDateStr,
					        addDefCodeOid,
					        StringUtils.equals(settlementDate, tradeDate) ? ANLIK : BEKLEYEN,
					        localTimeStr,
					        amount,
					        amount,
					        localDateStr,
					        localTimeOfStr1,
					        settlementDate,
					        StringUtils.equals(settlementDate, tradeDate) ? localTimeOfStr2
					                : CacheUtil.getGeneralParamByKeyCode(GENERAL_PARAM_US42_VL_END_TIME, DEFAULT_INST_END_TIME).getKeyValue(),
					        HAYIR,
					        BigDecimal.valueOf(Double.parseDouble(TALIMAT_ONCELIK_BES)),
					        fromMbrOid,
					        fromMbrOid,
					        fromAccOid,
					        fromAccOid,
					        isinMicOid,
					        USUtil.getSubAccountFromCode(SERBEST),
					        USUtil.getSubAccountFromCode(TICARET_BORSASI_BLOKAJ),
					        BigDecimal.ONE,
					        BigDecimal.ONE,
					        messageOid);
				}
				catch (KSPException e) {
					instErrorOccured = true;
					errorCode = e.getCode();
					MkkLogger.log(MkkLevel.INFO, validationLogPrefix + "Talimat olustururken hata alinmistir" + e.getMessage());
				}
			}

			if (StringUtils.isNotBlank(errorCode)) {
				ErrorCode errorCodeObj = new ErrorCodeModel().findByErrorCode(errorCode);
				if (errorCodeObj == null) {
					errorCodeObj = new ErrorCodeModel().findByErrorCode(ErrorConstants.SYS0_errorCode);
				}

				errorCodeOid = errorCodeObj.getObjid();
				if (StringUtils.isBlank(errorDesc))
					errorDesc = errorCodeObj.getErrorDesc();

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

			ServiceExecuter.executeInNewTx(contractSP);

			USUtil.makeNotificationInNewTx(spIn, orderSeqNo, (errorCode == null ? ErrorConstants._0000_errorCode : errorCode), errorDesc);

			MkkLogger.log(MkkLevel.INFO, logPrefix + "için işlem tamamlandı");

			if (instErrorOccured)
				throw new KSPException(errorCode);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return resultSP;
	}


	private static List<SP> getFilesContent(String fileName, String tbName, String ftpParam, SP spIn) throws KSPException {
		long t1 = System.currentTimeMillis();

		String logPrefix = "getFilesContent >> [ " + tbName + " ]";

		MkkLogger.log(MkkLevel.INFO, logPrefix + " FTP dosya okuma başlatıldı. Filename : " + fileName);

		File file;
		BufferedReader in = null;
		List<SP> resutlList = new ArrayList<SP>();
		try {
			file = FtpUtil.getUniqueFileFromFTP(FtpParams.valueOf(ftpParam), fileName, null);

			in = new BufferedReader(new InputStreamReader(new FileInputStream(file), ENCODING_UTF8));

			String str;
			String tbname;
			String orderSeq;
			SP fileContent;
			String [] data ;
			while ((str = in.readLine()) != null) {
				data = str.split(",");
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
				fileContent.put(AMOUNT, BigDecimal.valueOf(Long.parseLong(data[10])).setScale(3, RoundingMode.DOWN));

				// For ECExchangeContract data
				fileContent.put(FILE_NAME, fileName);

				resutlList.add(fileContent);
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + " dosya okunurken hata oluştu ! : ", e);
			throw new KSPException(e);
		}
		finally {
			if (in != null) {
				try {
					in.close();
				}
				catch (IOException e1) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + " dosya kapatılırken hata alındı !", e1);
				}
			}

			MkkLogger.log(MkkLevel.INFO, logPrefix + " dosya okuma bitti. Süre : " + (System.currentTimeMillis() - t1) + " msn");
		}

		return resutlList;
	}
}