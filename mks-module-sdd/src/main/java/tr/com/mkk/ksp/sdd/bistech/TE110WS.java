package tr.com.mkk.ksp.sdd.bistech;

import org.apache.commons.lang3.StringUtils;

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

public class TE110WS {

	public static SP processMesssage(SP spIn) throws KSPException {
		try {
			String csvString = spIn.getAsString("XML");
			String[][] dataRows = CsvReader.parseAsMatrix(csvString);
			int tradeNetTotRecNum = dataRows.length - 1;
			String totRecNumber = dataRows[0][1];

			if (tradeNetTotRecNum != Integer.parseInt(totRecNumber))
				throw new KSPException(ErrorConstants.D017_errorCode, "TEMERRÜT listesindeki toplam kayıt sayısı dosyada yer alan Toplam Kayıt Sayısı 'na eşit olmalıdır.");

			SddUtil.call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), String.valueOf(tradeNetTotRecNum));

			spIn.remove("XML");

			SP spinOrder = new SP();
			spinOrder.putAll(spIn);
			spinOrder.setServiceName(MksServiceEnum.SDD_TE110_ADD_MBR_SECURITY_DEFAULT);

			for (int i = 1; i < tradeNetTotRecNum + 1; i++) {
				spinOrder.put("ORDER_INDEX", dataRows[i][0]);
				spinOrder.put("MEMBER_ID", dataRows[i][1]);
				spinOrder.put("ACC_NO", dataRows[i][2]);
				spinOrder.put("ISIN", dataRows[i][3]);
				spinOrder.put("TRANSFER_AMOUNT", dataRows[i][4]);
				spinOrder.put("TRANSFER_TYPE", dataRows[i][5]);
				if (dataRows[i].length > 6) // CCP, NCCP
					spinOrder.put("CCP_FLAG", dataRows[i][6]);

				spinOrder.put("CSV_ROW", getCSVRowStr(dataRows[i]));

				ServiceExecuter.executeInQueue(spinOrder, JMSConstants.WEBLOGIC_JMS_SERVICE_QUEUE);
			}
		}
		catch (Exception e) {
			SddUtil.makeNotification(spIn, new KSPException(e).getCode());
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	private static String getCSVRowStr(String[] dataRow) {
		StringBuilder rowBuilder = new StringBuilder();
		for (String row : dataRow) {
			rowBuilder.append(row);
			rowBuilder.append(KSPConstants.CSV_DELIMITER);
		}
		
		return StringUtils.removeEnd(rowBuilder.toString(), KSPConstants.CSV_DELIMITER);
	}
}