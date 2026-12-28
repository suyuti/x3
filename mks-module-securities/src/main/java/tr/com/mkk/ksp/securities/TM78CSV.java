package tr.com.mkk.ksp.securities;

import java.math.BigDecimal;

import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Securities)
public class TM78CSV {

	@MksService(serviceName = MksServiceEnum.SECURITIES_ADD_DENOMINATION_DESTRUCTION_CSV)
	public SP processNewCSV(SP spin) throws KSPException {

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
		String csvRow = "";
		CsvReader csv = CsvReader.parse(spin.getAsString("CSV"));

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

		try {
			while (csv.readRecord()) {
				seqNo = csv.get(0); // Emir Sira No, Zorunlu
				String isinCode = csv.get(1); // ISIN, Zorunlu
				String addDefCode = csv.get(2); // Ek tanim Kodu, Zorunlu
				String series = csv.get(3); // Tertip, Zorunlu
				String seriesGroup = csv.get(4); // Tertip Grubu, Opsiyonel
				String nomBearer = csv.get(5); // Nevi, Opsiyonel
				String kupur = csv.get(6); // Kupur, Zorunlu
				String stSerialNo = csv.get(7); // Baslangic Seri No, Zorunlu
				String endSerialNo = csv.get(8); // Bitis Seri No, Zorunlu
				String currCode = csv.get(9); // Doviz Kodu, Zorunlu

				// CSV Logging
				try {
					csvRow = csv.getRawRecord();
					spService.put("CSV_ROW", csvRow);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
				}

				spService.put("MSQ_SEQ_NO", seqNo);
				spService.put("ISIN", isinCode);
				spService.put("SEC_ADD_DEF_CODE", addDefCode);
				spService.put("CURRENCY_CODE", currCode);
				spService.put("SERIES", series);
				spService.put("SERIES_GROUP", seriesGroup);
				spService.put("KUPUR", kupur);
				spService.put("START_SERIAL_NO", stSerialNo);
				spService.put("END_SERIAL_NO", endSerialNo);
				spService.put("NOMINEE_BEARER", nomBearer);
				spService.put("AMOUNT", new BigDecimal(endSerialNo).subtract(new BigDecimal(stSerialNo)).add(new BigDecimal(1)).toString());
				spService.put("CSV_ROW", csvRow);
				spService.setServiceName(MksServiceEnum.SECURITIES_ADD_DENOMINATION_DESTRUCTION);
				ServiceExecuter.executeInQueue(spService, JMSConstants.WEBLOGIC_JMS_SECURITIES_QUEUE);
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
		return new SP();
	}

}