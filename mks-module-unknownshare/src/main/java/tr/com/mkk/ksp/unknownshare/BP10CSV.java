package tr.com.mkk.ksp.unknownshare;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_APPROVED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DET_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISR_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISR_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_BUY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_BUY_PRICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_SERB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_RATE;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.csv.CsvUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.UnknownShare)
public class BP10CSV {
	public static final String BALANCE_INCREASE = "MKK_INST_INCREASE";
	public static final String BALANCE_DECREASE = "MKK_INST_DECREASE";

	// SERVICE_PROCESS_BP10CSV
	@MksService(serviceName = MksServiceEnum.SERVICE_PROCESS_BP10CSV)
	public SP process_BP10_CSV(SP spin) throws KSPException {

		String csvString = spin.getAsString("CSV");
		CsvReader csv = CsvReader.parse(csvString);
		int csvRowCount = CsvUtil.getCsvRowCount(csvString);
		String msgOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
		String secType = null;

		try {
			if (csv.readRecord()) {
				secType = csv.get(1);
			}
			else {
				throw new KSPException("Gönderilen csv dosyasında hiç kayıt bulunamamıştır.");

			}

			SP spPackage = new SP(spin);
			if (StringUtils.equals(secType, UnknownShareConstants.HISSE_SENEDI))
				spPackage.setServiceName(MksServiceEnum.BP10_NEW);
			else {
				spPackage.setServiceName(MksServiceEnum.BP10_PROCESS_NEW_TEMP);
				spPackage.put("SIZE", csvRowCount);
			}

			do {
				secType = csv.get(1);
				spPackage.put(PARAM_KEY_ORDER_INDEX, csv.get(0));
				spPackage.put(PARAM_KEY_MESSAGE_OID, msgOid);
				spPackage.put(PARAM_KEY_ORDER_NO, csv.get(0));
				spPackage.put(PARAM_KEY_SEC_TYPE, secType);
				spPackage.put(PARAM_KEY_RCV_MBR_ID, csv.get(2));
				spPackage.put(PARAM_KEY_MIC, csv.get(3));
				spPackage.put(PARAM_KEY_ISIN, csv.get(4));
				spPackage.put(PARAM_KEY_ADD_DEF, csv.get(5));
				spPackage.put(PARAM_KEY_INV_REG_NO, csv.get(6));
				spPackage.put(PARAM_KEY_INV_ACC_NO, csv.get(7));
				spPackage.put(PARAM_KEY_AMOUNT, csv.get(8));
				spPackage.put(PARAM_KEY_INV_TAX_NO, csv.get(9));
				spPackage.put(PARAM_KEY_SEC_BUY_DATE, csv.get(10));
				spPackage.put(PARAM_KEY_SEC_BUY_PRICE, csv.get(11));
				spPackage.put(PARAM_KEY_TAX_RATE, csv.get(12));
				spPackage.put(PARAM_KEY_FROM_CSV, "true");
				spPackage.put(PARAM_KEY_COUNT, csv.getCurrentRecord());
				spPackage.put(PARAM_KEY_ISR_MBR_ID, spin.getAsString(PARAM_KEY_SENDER_MEMBER));
				spPackage.put(PARAM_KEY_CSV_ROW, csv.getRawRecord());
				spPackage.put(PARAM_KEY_SENDER, spin.getAsString(PARAM_KEY_SENDER));

				ServiceExecuter.executeInQueue(spPackage, JMSConstants.WEBLOGIC_JMS_UNKNOWN_SHARE_QUEUE);
			}
			while (csv.readRecord());

		}
		catch (IOException e1) {
			ExceptionHandler.throwException(e1);
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			csv = CsvReader.parse(csvString);
			try {
				while (csv.readRecord()) {
					UnknownShareUtil.createCSVLog(msgOid, Long.toString(csv.getCurrentRecord()), csv.getRawRecord(), e.getCode(), true);
					UnknownShareUtil.callNotificationInNewTx(spin, Long.toString(csv.getCurrentRecord()), e.getCode(), e.getMessage());
				}
			}
			catch (IOException e1) {
				ExceptionHandler.throwException(e1);
			}
			return null;
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		return spin;
	}

	// BP10_PROCESS_NEW_TEMP
	@MksService(serviceName = MksServiceEnum.BP10_PROCESS_NEW_TEMP)
	public SP processBP10NewTemp(SP spin) throws KSPException {
		String userMbrCode = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
		String userType = spin.getAsString(PARAM_KEY_SENDER_TYPE);
		BigDecimal totalAmount = new BigDecimal(0);
		ArrayList array = new ArrayList();
		String rcvMbrCode = "";
		String addDefCode = "";
		String addDefIsOpen = "";
		String secAddDefOid = "";
		String isin = "";
		String isinMbrOid = "";
		String isinDetClassCode = "";
		String subAccSERB = "";
		String mic = "";
		String fromAccOid = "";
		int order = spin.get(PARAM_KEY_COUNT).toInteger();
		int size = spin.get("SIZE").toInteger();
		String sdrAccOid = "";
		String subbAccSerb = "";
		String addDefCodeOid = "";
		String isinMicOid = "";
		BigDecimal amount = new BigDecimal(0);
		SP spResult = new SP();
		try {
			String issuerMbrOid = UnknownShareUtil.getMemberById(userMbrCode, KSPConstants.SENDER).getAsString("MBR_OID");
			UnknownShareUtil.validateMember(userMbrCode, "", userType, KSPConstants.BILINMEYEN_PAYLAR, UnknownShareConstants.PURPOSE_NEW_BP10,
					KSPConstants.SENDER);
			spResult.setServiceName(MksServiceEnum.BP10_NEW_TEMP);

			isin = spin.getAsString(PARAM_KEY_ISIN);
			isinMbrOid = UnknownShareUtil.getSecIsinById(isin).getAsString("MBR_ID_OID");
			if (!isinMbrOid.equals(issuerMbrOid)) {
				throw new KSPException(ErrorConstants.H022_errorCode, "ISIN kodu ihraçcı üye koduna ait olmalıdır");
			}
			rcvMbrCode = spin.getAsString(PARAM_KEY_RCV_MBR_ID);
			SP rcvMbrSP = UnknownShareUtil.validateMember(rcvMbrCode, "", userType, KSPConstants.BILINMEYEN_PAYLAR,
					UnknownShareConstants.PURPOSE_NEW_BP10, KSPConstants.RECEIVER);
			spResult.put("RCV_MBR_CLASS_CODE", rcvMbrSP.getAsString("MBR_CLASS_CODE"));
			spResult.put("RCV_MBR_OID", rcvMbrSP.getAsString("MBR_OID"));

			addDefCode = spin.getAsString(PARAM_KEY_ADD_DEF);
			SP addDefSP = UnknownShareUtil.getSecAddDef(addDefCode);
			addDefIsOpen = addDefSP.getAsString("IS_OPEN");
			secAddDefOid = addDefSP.getAsString("ADD_DEF_OID");
			spResult.put("ADD_DEF_IS_OPEN", addDefIsOpen);
			spResult.put("ADD_DEF_OID", secAddDefOid);

			if (rcvMbrSP.getAsString("MBR_CLASS_CODE").equals(KSPConstants.IHRACCI)) {
				if (addDefIsOpen.equals("Y")) {
					throw new KSPException(ErrorConstants.H050_errorCode, "Ek tanım kodu halka kapalı olmalıdır");
				}
				if (!userMbrCode.equals(rcvMbrCode)) {
					throw new KSPException(ErrorConstants.U041_errorCode, "Gönderen ihraçcı kurum kodu ile aynı olmalıdır");
				}
			}
			SP securityTypeSP = new SP();
			securityTypeSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			securityTypeSP.put(PARAM_KEY_ISIN, isin);
			isinDetClassCode = ServiceExecuter.execute(securityTypeSP).getAsString(PARAM_KEY_DET_CLASS_CODE);


			mic = spin.getAsString(PARAM_KEY_MIC);
			fromAccOid = UnknownShareUtil.getAccountByClass(userMbrCode, KSPConstants.KAYDI_BILINMEYEN_ORTAK_HESABI).getAsString("ACC_OID");
			SP isinmic = UnknownShareUtil.getSecurityByIsinMic(isin, mic);

			subAccSERB = UnknownShareUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString("subAccOid");

			spResult.put(PARAM_KEY_FROM_ACC_OID, fromAccOid);
			spResult.put(PARAM_KEY_SUB_ACC_SERB_OID, subAccSERB);
			spResult.put(PARAM_KEY_ORDER_NO, spin.getAsString(PARAM_KEY_ORDER_NO));
			spResult.put(PARAM_KEY_ORDER_INDEX, spin.getAsString(PARAM_KEY_ORDER_INDEX));
			spResult.put(PARAM_KEY_RCV_MBR_ID, spin.getAsString(PARAM_KEY_RCV_MBR_ID));
			spResult.put(PARAM_KEY_MIC, spin.getAsString(PARAM_KEY_MIC));
			spResult.put(PARAM_KEY_ISIN, spin.getAsString(PARAM_KEY_ISIN));
			spResult.put(PARAM_KEY_ADD_DEF, spin.getAsString(PARAM_KEY_ADD_DEF));
			spResult.put(PARAM_KEY_INV_REG_NO, spin.getAsString(PARAM_KEY_INV_REG_NO));
			spResult.put(PARAM_KEY_INV_ACC_NO, spin.getAsString(PARAM_KEY_INV_ACC_NO));
			spResult.put(PARAM_KEY_AMOUNT, spin.getAsString(PARAM_KEY_AMOUNT));
			spResult.put(PARAM_KEY_INV_TAX_NO, spin.getAsString(PARAM_KEY_INV_TAX_NO));
			spResult.put(PARAM_KEY_SEC_BUY_DATE, spin.getAsString(PARAM_KEY_SEC_BUY_DATE));
			spResult.put(PARAM_KEY_SEC_BUY_PRICE, spin.getAsString(PARAM_KEY_SEC_BUY_PRICE));
			spResult.put(PARAM_KEY_TAX_RATE, spin.getAsString(PARAM_KEY_TAX_RATE));
			spResult.put(PARAM_KEY_CSV_ROW, spin.getAsString(PARAM_KEY_CSV_ROW));
			spResult.put(PARAM_KEY_FROM_CSV, spin.getAsString(PARAM_KEY_FROM_CSV));
			spResult.put(PARAM_KEY_DET_CLASS_CODE, isinDetClassCode);
			spResult.put(PARAM_KEY_ISIN_MIC_OID, isinmic.getAsString(PARAM_KEY_ISIN_MIC_OID));
			spResult.put(PARAM_KEY_ISR_MBR_ID, spin.getAsString(PARAM_KEY_ISR_MBR_ID));
			spResult.put(PARAM_KEY_MESSAGE_OID, spin.getAsString(PARAM_KEY_MESSAGE_OID));
			spResult.put(PARAM_KEY_SENDER, spin.getAsString(PARAM_KEY_SENDER));
			spResult.put(PARAM_KEY_ISR_MBR_OID, issuerMbrOid);
			spResult.put(PARAM_KEY_SENDER_TYPE, userType);

			SP returnSp = ServiceExecuter.execute(spResult);

			if (returnSp.existsKey(PARAM_KEY_APPROVED)) {
				amount = returnSp.get(PARAM_KEY_AMOUNT).toBigDecimal();
			}

			if (amount.signum() == 0)
				array.add(Integer.valueOf(order));

			totalAmount = totalAmount.add(amount);
			if (totalAmount.signum() > 0)
				UnknownShareUtil.updateBalance(sdrAccOid, subbAccSerb, addDefCodeOid,
						isinMicOid, totalAmount, BALANCE_DECREASE, returnSp.getAsString("MKK_INST_OID"));

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			boolean isExist = false;
			for (int i = 0; i < size; i++) {
				isExist = false;
				for (int j = 0; j < array.size(); j++) {
					Integer sayi = (Integer) array.get(j);
					if (i == sayi.intValue()) {
						isExist = true;
						break;
					}
				}
				if (!isExist) {
					String csvRow = spin.getAsString(PARAM_KEY_CSV_ROW);
					String errorCode =  new KSPException(e).getCode();
					UnknownShareUtil.createCSVLog(spin.getAsString(PARAM_KEY_MESSAGE_OID), spin.getAsString(PARAM_KEY_ORDER_NO), csvRow, errorCode, true);
					UnknownShareUtil.callNotificationInNewTx(spin, spin.getAsString(PARAM_KEY_ORDER_INDEX), errorCode, e.getMessage());
				}
			}
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
}