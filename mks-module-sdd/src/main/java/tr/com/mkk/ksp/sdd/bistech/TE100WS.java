package tr.com.mkk.ksp.sdd.bistech;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.sdd.internal.SddUtil;

public class TE100WS {

	public static SP processMesssage(SP spIn) throws KSPException {
		String csvString = spIn.getAsString("XML");

		try {
			String[][] dataRows = CsvReader.parseAsMatrix(csvString);
			int tradeNetTotRecNum = dataRows.length - 1;
			String totRecNumber = dataRows[0][1];

			if (tradeNetTotRecNum != Integer.parseInt(totRecNumber)) {
				throw new KSPException(ErrorConstants.D017_errorCode,
						"TEMERRÜT listesindeki toplam kayıt sayısı dosyada yer alan Toplam Kayıt Sayısı 'na eşit olmalıdır.");
			}

			SP spinOrder = new SP();
			spIn.remove("XML");
			spinOrder.putAll(spIn);

			SddUtil.call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(spIn.getAsString("MESSAGE_OID"), String.valueOf(tradeNetTotRecNum));

			for (int i = 1; i < tradeNetTotRecNum + 1; i++) {
				spinOrder.setServiceName(MksServiceEnum.SDD_TE100_ADD_MBR_SECURITY_DEFAULT);
				spinOrder.put("ORDER_INDEX", dataRows[i][0]);
				spinOrder.put("MEMBER_ID", dataRows[i][1]);
				spinOrder.put("ACC_NO", dataRows[i][2]);
				spinOrder.put("ISIN", dataRows[i][3]);
				spinOrder.put("TRANSFER_AMOUNT", dataRows[i][4]);
				spinOrder.put("TRANSFER_TYPE", dataRows[i][5]);
				if (dataRows[i].length > 6) // CCP, NCCP
					spinOrder.put("CCP_FLAG", dataRows[i][6]);
				spinOrder.put("CSV_ROW",
						dataRows[i][0] + KSPConstants.CSV_DELIMITER + dataRows[i][1] + KSPConstants.CSV_DELIMITER + dataRows[i][2]
								+ KSPConstants.CSV_DELIMITER + dataRows[i][3] + KSPConstants.CSV_DELIMITER + dataRows[i][4]
								+ KSPConstants.CSV_DELIMITER + dataRows[i][5] + KSPConstants.CSV_DELIMITER + (dataRows[i].length > 6 ? dataRows[i][6] : KSPConstants.CCP));
				ServiceExecuter.executeInQueue(spinOrder, JMSConstants.WEBLOGIC_JMS_SERVICE_QUEUE);
			}

		}
		catch (Exception e) {
			SddUtil.makeNotification(spIn, ((KSPException) e).getCode());
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}
