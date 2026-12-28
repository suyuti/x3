package tr.com.mkk.ksp.securities;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

// SERVICE_PROCESS_TM48CSV
@Component(name = MksComponent.Securities)
public class TM48CSV {

	@MksService(serviceName = MksServiceEnum.SERVICE_PROCESS_TM48CSV)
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
		boolean notif = false;
		int index = 0;
		SP notifSP = new SP();
		SP spService = new SP();
		spService.put("MSG_OID", msgOID);
		spService.put("MESSAGE_OID", msgOID);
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
				seqNo = csv.get(0);
				String date = csv.get(1);
				String originalPriceDate = csv.get(2);
				String mic = csv.get(3);
				String isin = csv.get(4);
				String weightedAveragePrice = csv.get(5);
				String endPrice = csv.get(6);
				String dailyWeightedAveragePrice = csv.get(7);
				String currCode = csv.get(8);

				// CSV Logging
				try {
					csvRow = csv.getRawRecord();
					spService.put("CSV_ROW", csvRow);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
				}
				MbrUser user = SecuritiesUtil.getDefinedUser(spin.getAsString("SENDER"));
				if (!KSPConstants.MKK_KULLANICISI.equals(user.getMbrUserType().getUserMbrType())
						&& (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(date), new MKKDateTime(true))))
					notif = true;
				if (StringUtils.isNotEmpty(originalPriceDate))
					if (!KSPConstants.MKK_KULLANICISI.equals(user.getMbrUserType().getUserMbrType())
							&& MKKDateTimeUtil.isBeforeDate(new MKKDateTime(originalPriceDate), new MKKDateTime(true)))
						notif = true;
				if (notif) {
					notifSP.put("LIST", index, "MBR_ID", sendMember);
					notifSP.put("LIST", index, "ISIN", isin);
					notifSP.put("LIST", index, "EXCH_PRICE_DATE", date);
					notifSP.put("LIST", index, "CLOSING_PRICE_S2", endPrice);
					notifSP.put("LIST", index, "CURR_CODE", currCode);
					index++;
				}
				spService.put("MSQ_SEQ_NO", seqNo);
				spService.put("STOCK_PROCE_DATE", date);
				spService.put("ORI_PRICE_DATE", originalPriceDate);
				spService.put("ISIN", isin);
				spService.put("MIC", mic);
				spService.put("WEIGHTED_PRICE", weightedAveragePrice);
				spService.put("SECOND_SESSION_PRICE", endPrice);
				spService.put("DAILY_AVG_PRICE", dailyWeightedAveragePrice);
				spService.put("CSV_ROW", csvRow);
				spService.put("CURRENCY_CODE", currCode);
				spService.setServiceName(MksServiceEnum.SECURITIES_NEW_PRICE);
				ServiceExecuter.executeInQueue(spService, JMSConstants.WEBLOGIC_JMS_SECURITIES_QUEUE);

			}
			if (notif) {
				notifSP.putAll(spin);
				notifSP.remove("PURPOSE");
				notifSP.remove("MSG_FUNCTION_OID");
				notifSP.put("PURPOSE", SecuritiesConstants.PURPOSE_TM48_CSV_MAIL);
				SecuritiesUtil.call_NOTIFICATION(notifSP, "1", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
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