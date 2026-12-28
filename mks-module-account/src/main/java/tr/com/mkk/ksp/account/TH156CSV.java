package tr.com.mkk.ksp.account;

import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.common.LangUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;

/**
 * insider csv giriş işlevini gerçekleyen sınıf
 * 
 * @author merden
 */
@Component(name = MksComponent.Account)
public class TH156CSV {

	/**
	 * INSIDER_NEW_TH156_CSV TH156 new insider CSV
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSIDER_NEW_TH156_CSV)
	public SP processOrder_NEW_INSIDER_CSV(SP spin) throws KSPException {
		SP outSP = new SP();
		String csvRow = "";
		CsvReader csv = null;
		try {
			String csvStr = spin.getAsString("CSV");
			csv = CsvReader.parse(csvStr);
			spin.remove("CSV");

			SP orderSP = new SP();

			SP spAuth = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spin.getAsString("SENDER"),
					spin.getAsString("SENDER_MEMBER"),
					spin.getAsString("TYPE"),
					AccountConstants.PURPOSE_CONFIRM_NEW_TH158_REQUEST);

			String isAutoConfirm = "0";
			if (spAuth.existsAndNotEmpty("AUTH_ID_OID"))
				isAutoConfirm = "1";

			while (csv.readRecord()) {

				csvRow = csv.getRawRecord();

				String orderIdx = csv.get(0);
				String registryNo = csv.get(1);
				String name = csv.get(2);
				String surname = csv.get(3);
				String title = csv.get(4);
				String idariSorumlu = csv.get(5);
				String reason = csv.get(6);
				String description = csv.get(7);
				String startDate = csv.get(8);
				String endDate = csv.get(9);
				String upDate = csv.get(10);

				orderSP.put("ORDER_INDEX", orderIdx);
				orderSP.put("INSIDER_SICIL_NO", registryNo);
				orderSP.put("INSIDER_AD", LangUtil.toUpperCase(name));
				orderSP.put("INSIDER_SOYAD", LangUtil.toUpperCase(surname));
				orderSP.put("INSIDER_UNVAN", LangUtil.toUpperCase(title));
				orderSP.put("IDARI_SORUMLULUGU_BULUNAN_KISI", idariSorumlu);
				orderSP.put("INSIDER_NEDEN", LangUtil.toUpperCase(reason));
				orderSP.put("INSIDER_ACIKLAMA", LangUtil.toUpperCase(description));
				orderSP.put("INSIDER_BAS_TARIH", startDate);
				orderSP.put("INSIDER_BIT_TARIH", endDate);
				orderSP.put("INSIDER_GUNCEL_TARIH", upDate);
				orderSP.put("PROCESS", AccountConstants.PROCESS_INSIDER_NEW);
				orderSP.put("IS_AUTO_CONFIRM", isAutoConfirm);
				orderSP.put("FROM_CSV", "true");
				orderSP.put("CSV_ROW", csvRow);
				orderSP.putAll(spin);

				orderSP.setServiceName(MksServiceEnum.NEW_UPDATE_TH156);
				ServiceExecuter.executeInQueue(orderSP, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);
				orderSP.clear();
			}

			AccountUtil.makeNotification(ErrorConstants._0000_errorCode,
					"1",
					spin.getAsString("MESSAGE_OID"),
					spin.getAsString("PURPOSE"),
					spin.getAsString("SENDER_REFERENCE"),
					spin.getAsString("SENDER_MEMBER"),
					spin, true);

		}
		catch (Exception e) {
			AccountUtil.makeNotification(new KSPException(e).getCode(),
						"1",
						spin.getAsString("MESSAGE_OID"),
						spin.getAsString("PURPOSE"),
						spin.getAsString("SENDER_REFERENCE"),
						spin.getAsString("SENDER_MEMBER"),
						spin, true);
			MessageDetailUtil.createMessageDetailWithNewTrx(spin.getAsString("MESSAGE_OID"), "1", csvRow, e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		return outSP;
	}

}