package tr.com.mkk.ksp.securities;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.SubAccount;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author memek
 *
 */
@Component(name = MksComponent.Securities)
public class TM50CSV {

	private static final String TM50_REASON = "TM50 CSV";

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM50CSV_PROCESS_CSV)
	public SP processCSV(SP spIn) throws KSPException {
		CsvReader csvReader = null;
		try {
			// Parse CSV for processing
			csvReader = CsvReader.parse(spIn.getAsString("CSV"));

			String messageOID = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			String msgFunctionOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID);

			SP optionalSP = new SP();
			optionalSP.putAll(spIn, new String[] {
			        KSPConstants.MESSAGE_PARAM_MESSAGE_ID,
			        KSPConstants.MESSAGE_PARAM_MESSAGE_OID,
			        KSPConstants.MESSAGE_PARAM_TYPE,
			        KSPConstants.MESSAGE_PARAM_PURPOSE,
			        KSPConstants.MESSAGE_PARAM_SENDER_USER,
			        KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE });

			String orderID, isinCode, mbrId, mbrAccNo, amount, us97KeyCode;
			Map<String, List<SP>> groupSPMap = new HashMap<String, List<SP>>();
			Map<String, String> us97ControlMap = new HashMap<String, String>();
			while (csvReader.readRecord()) {
				orderID = csvReader.get(0);
				isinCode = csvReader.get(2);
				mbrId = csvReader.get(5);
				mbrAccNo = csvReader.get(6);
				amount = csvReader.get(9);

				SP serviceSP = new SP();
				serviceSP.put("ORDER_ID", orderID);
				serviceSP.put("MIC_CODE", csvReader.get(1));
				serviceSP.put("ISIN_CODE", isinCode);
				serviceSP.put("OLD_ADD_DEF_CODE", csvReader.get(3));
				serviceSP.put("NEW_ADD_DEF_CODE", csvReader.get(4));
				serviceSP.put("MBR_ID", mbrId);
				serviceSP.put("MBR_ACC_NO", mbrAccNo);
				serviceSP.put("SUB_ACC_CODE", csvReader.get(7));
				serviceSP.put("OLD_NEW_INST_CODES", csvReader.get(8));
				serviceSP.put("AMOUNT", amount);
				serviceSP.put("CSV_ROW", csvReader.getRawRecord());

				// Aynı kayıt olmaması için kontrol yapılıyor. Aynı kayıt varsa US97 hatası veriliyor
				us97KeyCode = generateKey(isinCode, mbrId, mbrAccNo, amount);
				if (us97ControlMap.containsKey(us97KeyCode)) {
					MessageDetailUtil.createMessageDetail(messageOID, orderID, csvReader.getRawRecord(), ErrorConstants.US97_errorCode, false);
					continue;
				}

				us97ControlMap.put(us97KeyCode, "1");

				// MS080 hatası alınmaması için kıymet bazında gruplama yapılıyor.
				if (!groupSPMap.containsKey(isinCode))
					groupSPMap.put(isinCode, new ArrayList<SP>());

				groupSPMap.get(isinCode).add(serviceSP);
			}

			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamValue(KSPConstants.GENERAL_PARAM_TM50_ISIN_PACKAGE_SIZE, "500"));		
			for (List<SP> serviceSPList : groupSPMap.values()) {
				PackageUtil.doPackaging(serviceSPList, packageSize, optionalSP, msgFunctionOid,
				        JMSConstants.WEBLOGIC_JMS_SECURITIES_QUEUE, MksServiceEnum.SECURITIES_TM50CSV_PROCESS_PACKAGE, false);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csvReader != null)
				csvReader.close();
		}

		return new SP();
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM50CSV_PROCESS_PACKAGE)
	public SP processPackage(SP spIn) throws KSPException {
		SP spOut = new SP();
		String logPrefix = "";
		try {
			List<SP> packageListSP;
			String packageId = spIn.getAsString("PROCESS_PACKAGE_OID");
			String messageOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			logPrefix = "TM50CSV >> packageProcess >> MessageOID: " + messageOid + " PackageId: " + packageId + " >> ";

			try {
				packageListSP = (List<SP>) PackageUtil.getPackageContent(packageId);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, logPrefix + "paket verisi alinamadi !!", e);
				spOut.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
				spOut.put("ERROR_CODE", ErrorConstants.PKG01_errorCode);
				return spOut;
			}

			MkkLogger.log(MkkLevel.WARN, logPrefix + "kayıtlar işlenmeye başladı.");

			String csvRow = null;
			String orderID = null;

			SP executeSP = new SP(spIn);
			executeSP.setServiceName(MksServiceEnum.SECURITIES_TM50CSV_PROCESS_ROW);
			for (SP packageSP : packageListSP) {
				try {
					executeSP.putAll(packageSP);

					orderID = executeSP.getAsString("ORDER_ID");
					csvRow = executeSP.getAsString("CSV_ROW");

					// Validate service SP
					valideSP(executeSP);

					ServiceExecuter.executeInNewTx(executeSP);

					// Same trx (Success log)
					MessageDetailUtil.createMessageDetailWithTx(messageOid, orderID, csvRow, null);
				}
				catch (Exception e) {
					// New trx (Exception)
					MessageDetailUtil.createMessageDetailWithNewTrx(messageOid, orderID, csvRow, e);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM50CSV_PROCESS_ROW)
	public SP processOneRow(SP spIn) throws KSPException {
		try {
			String messageOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			String messageID = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID);
			String msgType = spIn.getAsString(KSPConstants.MESSAGE_PARAM_TYPE);
			String purpose = spIn.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE);
			String userType = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE);
			
			String orderID = spIn.getAsString("ORDER_ID");
			String micCode = spIn.getAsString("MIC_CODE");
			String isinCode = spIn.getAsString("ISIN_CODE");
			String oldAddDefCode = spIn.getAsString("OLD_ADD_DEF_CODE");
			String newAddDefCode = spIn.getAsString("NEW_ADD_DEF_CODE");
			String mbrID = spIn.getAsString("MBR_ID");
			String mbrAccNo = spIn.getAsString("MBR_ACC_NO");
			String subAccCode = spIn.getAsString("SUB_ACC_CODE");
			String oldNewInstCodes = spIn.getAsString("OLD_NEW_INST_CODES");
			BigDecimal amount = spIn.get("AMOUNT").toBigDecimal();

			String logPrefix = "processOneRow >> [ " + messageID + " / " + orderID + " ] : ";
			
			// Service parameters
			String memberOid;
			String accountOid;
			String isinMicOid;
			String oldAddDefCodeOid;
			String newAddDefCodeOid;
			String tempSubAccCodeOid = null;

			// InstCodes
			String[] instCodes = oldNewInstCodes.split("-");
			String oldInstCode = instCodes[0];
			String newInstCode = instCodes[1];

			// OR42
			SecAdditionalDef oldAddDefCodeObj = new SecAdditionalDefModel().findByAddDefCode(oldAddDefCode);
			if (oldAddDefCodeObj != null)
				oldAddDefCodeOid = oldAddDefCodeObj.getObjid();
			else
				throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.", new String[] { oldAddDefCode });

			// OR42
			SecAdditionalDef newAddDefCodeObj = new SecAdditionalDefModel().findByAddDefCode(newAddDefCode);
			if (newAddDefCodeObj != null)
				newAddDefCodeOid = newAddDefCodeObj.getObjid();
			else
				throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.", new String[] { newAddDefCode });

			// OR40
			SP spIsinValidation = new SP();
			spIsinValidation.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			spIsinValidation.put("ISIN", isinCode);
			spIsinValidation.put("MIC", micCode);
			spIsinValidation.put("USER_TYPE", userType);
			spIsinValidation.put("MSG_TYPE", msgType);
			spIsinValidation.put("MSG_FUNCTION", purpose);
			isinMicOid = ServiceExecuter.execute(spIsinValidation).getAsString("ISIN_MIC_OID");

			// OR44
			SP spMemberValidation = new SP();
			spMemberValidation.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			spMemberValidation.put("MEMBER_ID", mbrID);
			spMemberValidation.put("USER_TYPE", userType);
			spMemberValidation.put("MSG_TYPE", msgType);
			spMemberValidation.put("MSG_FUNCTION", purpose);
			spMemberValidation.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
			memberOid = ServiceExecuter.execute(spMemberValidation).getAsString("MBR_OID");

			try {
				// OR46
				SP spAccountValidation = new SP();
				spAccountValidation.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
				spAccountValidation.put("MEMBER_ID", mbrID);
				spAccountValidation.put("ACC_NO", mbrAccNo);
				spAccountValidation.put("USER_TYPE", userType);
				spAccountValidation.put("MSG_TYPE", KSPConstants.HESAP);
				spAccountValidation.put("MSG_FUNCTION", purpose);
				spAccountValidation.put("SEND_OR_RECEIVE", KSPConstants.SENDER);
				accountOid = ServiceExecuter.execute(spAccountValidation).getAsString("ACC_OID");
			}
			catch (KSPException e) {
				if (e.getCode().equals(ErrorConstants.Y001_errorCode))
					throw new KSPException(ErrorConstants.Y327_errorCode, "Gönderen hesap üyeye ait olmalıdır. Hesap No: {0} Uye Kodu: {1}", new String[] { mbrAccNo, mbrID });

				throw e;
			}

			// OR48
			if (StringUtils.isNotBlank(subAccCode)) {
				SubAccount subAccount = new SubAccountModel().findBySubAccCode(subAccCode);
				if (subAccount == null)
					throw new KSPException(ErrorConstants.TM44_errorCode, "Alt hesap kodu tanımlı olmalıdır!");
				else
					tempSubAccCodeOid = subAccount.getObjid();
			}

			SP spBalance = new SP();
			spBalance.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
			spBalance.put("ACCOUNT_OID", accountOid);
			spBalance.put("MBR_ID_OID", memberOid);
			spBalance.put("ISIN_MIC_OID", isinMicOid);
			spBalance.put("ADD_DEF_CODE_OID", oldAddDefCodeOid);
			spBalance.put("GET_ALL_BALANCES", true);
			spBalance.put("BALANCE_GREATER_THAN_ZERO", true);
			if (StringUtils.isNotBlank(tempSubAccCodeOid))
				spBalance.put("SUB_ACC_OID", tempSubAccCodeOid);

			// Get all balances
			SP balanceResult = ServiceExecuter.execute(spBalance);

			Map<String, BigDecimal> subAccCodeOidMap = new HashMap<>();
			if (balanceResult.existsAndNotBlank("TOTAL_BALANCE")) {
				BigDecimal totalBalance = balanceResult.get("TOTAL_BALANCE").toBigDecimal();
				// Althesap bilgisi varsa bakiyeden büyük olamaz, Althesap bilgisi yoksa toplam bakiyeye eşit olmalı.
				if ((StringUtils.isNotBlank(tempSubAccCodeOid) && totalBalance.compareTo(amount) < 0)
				        || StringUtils.isBlank(tempSubAccCodeOid) && totalBalance.compareTo(amount) != 0) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + "totalBalance=" + totalBalance + ", amount=" + amount);
					throw new KSPException(ErrorConstants.TM014_errorCode, "Dönüşüm tutarı, hesap bakiyesinden küçük veya eşit olmalıdır.");
				}

				if (StringUtils.isNotBlank(tempSubAccCodeOid))
					subAccCodeOidMap.put(tempSubAccCodeOid, amount);
				else {
					// Put all subAccounts and balance
					for (int i = 0; i < balanceResult.getSize("BALANCE"); i++)
						subAccCodeOidMap.put(balanceResult.getAsString("BALANCE", i, "SUBACCOUNT_OID"), balanceResult.get("BALANCE", i, "BALANCE").toBigDecimal());
				}
			}
			else {
				MkkLogger.log(MkkLevel.WARN, logPrefix + "totalBalance=0" + ", amount=" + amount);
				throw new KSPException(ErrorConstants.TM014_errorCode, "Dönüşüm tutarı, hesap bakiyesinden küçük veya eşit olmalıdır.");
			}

			SP processSP = null;
			for (Entry<String, BigDecimal> subAccCodeEntry : subAccCodeOidMap.entrySet()) {
				try {
					processSP = new SP();
					processSP.setServiceName(MksServiceEnum.SECURITIES_MAKE_INSTRUCTION_TM50_INSTANT);
					processSP.put("OLD_ADD_DEF_CODE_OID", oldAddDefCodeOid);
					processSP.put("NEW_ADD_DEF_CODE_OID", newAddDefCodeOid);
					processSP.put("MBR_OID", memberOid);
					processSP.put("ACC_OID", accountOid);
					processSP.put("ISIN_MIC_OID", isinMicOid);
					processSP.put("SUB_ACCOUNT_OID", subAccCodeEntry.getKey());
					processSP.put("AMOUNT", subAccCodeEntry.getValue());
					processSP.put("MSG_TYPE", msgType);
					processSP.put("MESSAGE_OID", messageOid);
					processSP.put("MKK_TM50_OLD_INST_CODE", oldInstCode);
					processSP.put("MKK_TM50_INST_CODE", newInstCode);
					processSP.put("MKK_TM50_REASON", TM50_REASON);
					ServiceExecuter.execute(processSP);
				}
				catch (Exception e) {
					StringBuilder logBuilder = new StringBuilder();
					logBuilder.append(logPrefix);
					logBuilder.append("için hata alınmıştır.");
					logBuilder.append("\nHata : ").append(e.getMessage());
					logBuilder.append("\nSP: ").append(processSP.convertSPToXml());
					MkkLogger.log(MkkLevel.WARN, logBuilder.toString());

					ExceptionHandler.throwException(e);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	private static void valideSP(SP executeSP) throws KSPException {
		String oldNewInstCodes = executeSP.getAsString("OLD_NEW_INST_CODES");
		if (oldNewInstCodes.split("-").length != 2)
			throw new KSPException(ErrorConstants.TM015_errorCode, "Talimat kodu ELKDC-ELKDG formatında olmalıdır.");

		if (executeSP.getAsString("SUB_ACC_CODE").equals(KSPConstants.ELUS_BLOKE_ALT_HESABI))
			throw new KSPException(ErrorConstants.US96_errorCode, "Alt hesap bilgisi USBL ise dönüşüm yapılamaz.");

		String permittedInstCodes = CacheUtil.getGeneralParamValue(SecuritiesConstants.GENERAL_PARAM_TM50_PERM_INST_CODE, "");
		if (!permittedInstCodes.toUpperCase().contains(oldNewInstCodes))
			throw new KSPException(ErrorConstants.TM013_errorCode, "Talimat kodu yetkili değildir.");
	}

	private static String generateKey(String isin, String mbrID, String accNo, String amount) {
		return isin + "#" + mbrID + "#" + accNo + "#" + amount;
	}
}