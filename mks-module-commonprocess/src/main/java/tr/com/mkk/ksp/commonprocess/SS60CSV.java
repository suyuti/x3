/**
 * 
 */
package tr.com.mkk.ksp.commonprocess;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BANK_NOTE_BUYING;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BANK_NOTE_SELLING;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CURRENCY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EFEFTIF_ALIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EFEFTIF_SATIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FOREX_BUYING;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FOREX_SELLING;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_F_CURR_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RATE_CODE;

import java.math.BigDecimal;
import java.util.List;

import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.common.orm.ExchangeRate;
import tr.com.mkk.ksp.commonprocess.internal.CommonProcessUtil;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author mcopur
 *
 */
@Component(name = MksComponent.CommonProcess)
public class SS60CSV {

	// KT90_UPDATE_TRANS_REASON_CSV
	@MksService(serviceName = MksServiceEnum.SS60_EXCHANGE_RATE_CSV)
	public SP updateTransReason(SP spin) throws KSPException {
		SP spOut = new SP();
		CsvReader csv = null;
		try {

			String msgOID = spin.getAsString("MESSAGE_OID");
			String messageId = spin.getAsString("MESSAGE_ID");
			String sendRef = spin.getAsString("SENDER_REFERENCE");
			String sendMember = spin.getAsString("SENDER_MEMBER");
			String purpose = spin.getAsString("PURPOSE");
			String sender = spin.getAsString("SENDER");
			String type = spin.getAsString("TYPE");
			String receiver = spin.getAsString("RECEIVER");
			String senderType = spin.getAsString("SENDER_TYPE");
			String seqNo = "";
			csv = CsvReader.parse(spin.getAsString("CSV"));

			SP spService = new SP();
			spService.put("MSG_ID_OID", msgOID);
			spService.put("MESSAGE_ID", messageId);
			spService.put("SENDER", sender);
			spService.put("RECEIVER", receiver);
			spService.put("PURPOSE", purpose);
			spService.put("TYPE", type);
			spService.put("SENDER_TYPE", senderType);
			spService.put("SENDER_REFERENCE", sendRef);
			spService.put("SENDER_MEMBER", sendMember);

			while (csv.readRecord()) {

				String orderDetail = csv.getRawRecord();
				spService.put(PARAM_KEY_CSV_ROW, orderDetail);

				seqNo = csv.get(0); // Emir Sira No
				String date = csv.get(1); // Kur Tarihi
				String rateCode = csv.get(2); // Para Birimi Kodu
				String dovizAlis = csv.get(3); // Döviz Alış
				String dovizSatis = csv.get(4); // Döviz Satış
				String efektifAlis = csv.get(5); // Efektif Alış, Opsiyonel
				String efektifSatis = csv.get(6); // Efektif Satış, Zorunlu

				spService.put("MSQ_SEQ_NO", seqNo);
				spService.put("DATE", date);
				spService.put(PARAM_KEY_RATE_CODE, rateCode);
				spService.put("DOVIZ_ALIS", dovizAlis);
				spService.put("DOVIZ_SATIS", dovizSatis);
				spService.put(PARAM_KEY_EFEFTIF_ALIS, efektifAlis);
				spService.put(PARAM_KEY_EFEFTIF_SATIS, efektifSatis);

				spService.setServiceName(MksServiceEnum.SS60_EXCHANGE_RATE);
				ServiceExecuter.execute(spService);

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.SS60_EXCHANGE_RATE)
	public SP process(SP orderSP) throws KSPException {

		BigDecimal efektifAlis = null;
		BigDecimal efektifSatis = null;
		String msgIdOid = orderSP.getAsString("MSG_ID_OID");
		BigDecimal messageSequenceNumber = new BigDecimal(orderSP.getAsString("MSQ_SEQ_NO"));

		if (orderSP.existsAndNotBlank(PARAM_KEY_EFEFTIF_ALIS))
			efektifAlis = orderSP.get(PARAM_KEY_EFEFTIF_ALIS).toBigDecimal();
		if (orderSP.existsAndNotBlank(PARAM_KEY_EFEFTIF_SATIS))
			efektifSatis = orderSP.get(PARAM_KEY_EFEFTIF_SATIS).toBigDecimal();

		String csvRow = orderSP.getAsString(PARAM_KEY_CSV_ROW);

		try {

			List<ExchangeRate> exchRateList = CommonProcessUtil.getExchangeRateList(orderSP.getAsString(PARAM_KEY_RATE_CODE), orderSP.getAsString("DATE"));

			if (!exchRateList.isEmpty())
				throw new KSPException(ErrorConstants.TM678_errorCode,
						"Aynı tarih ve para birimi için daha önce EXCHANGE_RATES tablosuna girilmiş bir kayıt olmamalıdır.");

			Currency curr = new CurrencyModel().findByCurrencyCode(orderSP.getAsString(PARAM_KEY_RATE_CODE));

			if (curr == null)
				throw new KSPException(ErrorConstants.SS15_errorCode, "Para birimi sistemde tanımlı olmalıdır.");
 
			SP saveCurrencySP = new SP();
			saveCurrencySP.setServiceName(MksServiceEnum.COMMON_PROCESS_ADD_EXCHANGE_RATES_AND_EXCHANGE_RATE_LOGS);
			saveCurrencySP.put(PARAM_KEY_CURRENCY_CODE, orderSP.getAsString(PARAM_KEY_RATE_CODE));
			saveCurrencySP.put(PARAM_KEY_F_CURR_DATE, orderSP.getAsString("DATE"));
			saveCurrencySP.put(PARAM_KEY_FOREX_BUYING, orderSP.get("DOVIZ_ALIS").toString());
			saveCurrencySP.put(PARAM_KEY_FOREX_SELLING, orderSP.get("DOVIZ_SATIS").toString());
			saveCurrencySP.put(PARAM_KEY_BANK_NOTE_BUYING, efektifAlis !=null ? efektifAlis.toString():"");
			saveCurrencySP.put(PARAM_KEY_BANK_NOTE_SELLING, efektifSatis!=null ?  efektifSatis.toString():"");
			saveCurrencySP.put(PARAM_KEY_MSG_ID_OID, msgIdOid);
			ServiceExecuter.execute(saveCurrencySP);
			
			CommonProcessUtil.callNotification(orderSP, messageSequenceNumber.toString(), ErrorConstants._0000_errorCode,
					KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			CommonProcessUtil.createCSVLog(msgIdOid, messageSequenceNumber.toString(), csvRow, ErrorConstants._0000_errorCode, true);
		}

		catch (KSPException e) {
			if (orderSP.existsKey(PARAM_KEY_CSV_ROW))
				CommonProcessUtil.createCSVLog(msgIdOid, messageSequenceNumber.toString(), csvRow, e.getCode(), true);
			MkkLogger.log(MkkLevel.WARN, "MSG_SEQ_NUMBER:" + messageSequenceNumber.toString() + " CSV_ROW: " + csvRow + "EXCEPTION:" + e);
		}
		catch (Exception e) {
			if (orderSP.existsKey(PARAM_KEY_CSV_ROW))
				MessageDetailUtil.createMessageDetail(msgIdOid, messageSequenceNumber.toString(), csvRow, new KSPException(e), true);
			MkkLogger.log(MkkLevel.WARN, "MSG_SEQ_NUMBER:" + messageSequenceNumber.toString() + " CSV_ROW: " + csvRow + "EXCEPTION:" + e);
		} 
		return new SP();
	}

}