package tr.com.mkk.ksp.sdd.bistech;

import java.util.HashSet;
import java.util.Set;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.sdd.internal.SddUtil;

/**
 * @author memek
 */
public class TE140WS {

	static String TEMERRUT = "Temerrüt Sözleşme";
	private static int CSV_COL_ROW_NUMBER = 0;
	private static int CSV_COL_MEMBER_ID = 1;
	private static int CSV_COL_CUSTODY_MEMBER_ID = 2;
	private static int CSV_COL_INVESTOR_ACC_NO = 3;
	private static int CSV_COL_ISIN = 4;
	private static int CSV_COL_QUANTITY = 5;
	private static int CSV_COL_NET_GROSS = 6;
	private static int CSV_COL_DEBIT_CREDIT = 7;
	private static int CSV_COL_CCP_NCCP = 8;

	public static SP processMesssage(SP spIn) throws KSPException {

		String csvString = spIn.getAsString("XML");
		String msgOID = spIn.getAsString("MESSAGE_OID");

		try {
			String[][] csv = CsvReader.parseAsMatrix(csvString);

			int totalRecordCount = Integer.parseInt(csv[0][1]);
			SddUtil.call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(msgOID, String.valueOf(totalRecordCount));

			// Apply validation
			validateData(csv, totalRecordCount);

			for (int orderIndex = 1; orderIndex < totalRecordCount + 1; orderIndex++) {
				try {
					SP spinOrder = new SP();
					spinOrder.putAll(spIn);

					spinOrder.setServiceName(MksServiceEnum.BISTECH_TE140_PROCESS);
					spinOrder.put("ORDER_INDEX", csv[orderIndex][CSV_COL_ROW_NUMBER]);
					spinOrder.put("MEMBER_ID", csv[orderIndex][CSV_COL_MEMBER_ID]);
					spinOrder.put("CUSTODY_MEMBER_ID", csv[orderIndex][CSV_COL_CUSTODY_MEMBER_ID]);
					spinOrder.put("INVESTOR_ACC_NO", csv[orderIndex][CSV_COL_INVESTOR_ACC_NO]);
					spinOrder.put("ISIN", csv[orderIndex][CSV_COL_ISIN]);
					spinOrder.put("QUANTITY", csv[orderIndex][CSV_COL_QUANTITY]);
					spinOrder.put("NET_GROSS", csv[orderIndex][CSV_COL_NET_GROSS]);
					spinOrder.put("DEBIT_CREDIT", csv[orderIndex][CSV_COL_DEBIT_CREDIT]);
					if (csv[orderIndex].length > 8) // CCP, NCCP
						spinOrder.put("CCP_FLAG", csv[orderIndex][CSV_COL_CCP_NCCP]);

					ServiceExecuter.executeInNewTx(spinOrder);
				}
				catch (Exception e) {
					SddUtil.makeNotification(spIn, ((KSPException) e).getCode());
				}
			}
		}
		catch (Exception e) {
			SddUtil.makeNotification(spIn, ((KSPException) e).getCode());
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	private static void validateData(String[][] csvData, int totalRecordCount) throws KSPException {
		if (totalRecordCount != (csvData.length - 1))
			throw new KSPException(ErrorConstants.D017_errorCode, " TEMERRÜT listesindeki toplam kayıt sayısı dosyada yer alan Toplam Kayıt Sayısı na eşit olmalıdır.");

		try {
			Set<String> s = new HashSet<String>();
			for (int orderIndex = 1; orderIndex < totalRecordCount + 1; orderIndex++) {
				if (!s.add(csvData[orderIndex][0]))
					throw new KSPException(ErrorConstants.M068_errorCode, "Aynı emir numarasına sahip iki emir olamaz");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}