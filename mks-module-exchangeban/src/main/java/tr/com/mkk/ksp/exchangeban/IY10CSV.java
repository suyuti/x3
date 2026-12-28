package tr.com.mkk.ksp.exchangeban;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanConstants;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanUtil;

@Component(name = MksComponent.ExchangeBan)
public class IY10CSV implements ExchangeBanConstants {

	/**
	 * <b>Servis adi: </b>EXCHANGEBAN_NEW_EXCHANGE_BAN_ENTRY_CSV_PROCESS<br>
	 * <b>Amac: </b>Borsa İşlem Yasağı ve Satış Kısıtı Giriş CSV<br>
	 * <b>Spec: </b>IY10CSV https://confluence.mkk.com.tr/pages/viewpage.action?pageId=130359902<br>
	 * 
	 * @param spIn
	 * @return new SP()
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.EXCHANGEBAN_NEW_EXCHANGE_BAN_ENTRY_CSV_PROCESS)
	public SP processCSV(SP spIn) throws KSPException {
		CsvReader csvReader = null;
		try {
			String csvStr = spIn.getAsString(CSV);
			csvReader = CsvReader.parse(csvStr);

			spIn.remove(CSV);

			SP executeSP = new SP();
			executeSP.putAll(spIn);

			String messageOid = spIn.getAsString(MESSAGE_MESSAGE_OID);

			while (csvReader.readRecord()) {
				String seqNo = csvReader.get(0);
				String regNo = csvReader.get(1);
				String mernis = csvReader.get(2);
				String taxNo = csvReader.get(3);
				String csvRow = csvReader.getRawRecord();

				SP csvValidationSp = csvValidation(regNo, mernis, taxNo, messageOid, csvRow, seqNo);
				if (!csvValidationSp.existsKey(KSPParameterConstants.PARAM_KEY_ERROR_CODE)) {
					executeSP.putAll(csvValidationSp);
					executeProcessCSV(csvReader, executeSP);
					executeSP.remove(KSPParameterConstants.PARAM_KEY_ONLY_SEND_VKN_NO);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csvReader != null) {
				csvReader.close();
			}
		}
		return new SP();
	}

	private void executeProcessCSV(CsvReader csvReader, SP executeSP) throws KSPException {
		try {
			executeSP.put(ORDER_ID, csvReader.get(0));
			executeSP.put(REGISTRY_NO, csvReader.get(1));
			executeSP.put(PARAM_KEY_CMB_BAN_ADJ_NO, csvReader.get(4));
			executeSP.put(MIC, csvReader.get(5));
			executeSP.put(ISIN, csvReader.get(6));
			executeSP.put(PARAM_KEY_BAN_START_DATE, csvReader.get(7));
			executeSP.put(PARAM_KEY_BAN_END_DATE, csvReader.get(8));
			executeSP.put(PARAM_KEY_BAN_TYPE_CODE, csvReader.get(9));
			executeSP.put(CSV_ROW, csvReader.getRawRecord());
			executeSP.put(FROM_CSV, true);
			executeSP.setServiceName(MksServiceEnum.EXCHANGEBAN_NEW_EXCHANGE_BAN_ENTRY);
			ServiceExecuter.executeInQueue(executeSP, JMSConstants.WEBLOGIC_JMS_SERVICE_QUEUE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private SP csvValidation(String regNo, String mernis, String taxNo, String messageOid, String csvRow, String seqNo) throws KSPException {
		SP validSp = new SP();
		try {
			if (!StringUtils.isNotBlank(regNo)) {
				throw new KSPException(ErrorConstants.Y005_errorCode, "Sicil numarası boş geçilemez.");
			}

			if (!StringUtils.isNotBlank(mernis) && !StringUtils.isNotBlank(taxNo)) {
				throw new KSPException(ErrorConstants.IY53_errorCode, "TCKN ve VKN ayndı anda boş gönderilemez.");
			}

			if (StringUtils.isNotBlank(mernis) && StringUtils.isNotBlank(taxNo)) {
				throw new KSPException(ErrorConstants.IY53_errorCode, "TCKN ve VKN ayndı anda dolu gönderilemez.");
			}

			SP investorSpByRegNo = ExchangeBanUtil.call_ACCOUNT_GET_INVESTOR_BY_REGNO(regNo);

			String tcknInv = investorSpByRegNo.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_MERNIS);

			if (investorSpByRegNo.existsKey(KSPParameterConstants.PARAM_KEY_INV_OID)) {
				if (StringUtils.isNotBlank(mernis) && !StringUtils.equals(tcknInv, mernis)) {
					throw new KSPException(ErrorConstants.Y074_errorCode, "Yatırımcı sicil numarası T.C. Kimlik numarasına ait olmalıdır.");
				}

				String taxNoInv = investorSpByRegNo.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_TAX_NO);
				if (StringUtils.isNotBlank(taxNo) && !StringUtils.equals(taxNoInv, taxNo)) {
					throw new KSPException(ErrorConstants.IY54_errorCode, "Yatırımcı sicil numarası Vergi Kimlik numarasına ait olmalıdır.");
				}
				else if (StringUtils.isNotBlank(taxNo)) {
					validSp.put(KSPParameterConstants.PARAM_KEY_ONLY_SEND_VKN_NO, true);
				}
				validSp.putAll(investorSpByRegNo);
			}
			else {
				throw new KSPException(ErrorConstants.Y017_errorCode, "Yatırımcı sicil numarası sistemde kayıtlı olmalıdır.");
			}

		}
		catch (Exception e) {
			validSp.put(KSPParameterConstants.PARAM_KEY_ERROR_CODE, true);
			MessageDetailUtil.createMessageDetailWithNewTrx(messageOid, seqNo, csvRow, e);
		}

		return validSp;
	}

}
