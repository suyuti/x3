package tr.com.mkk.ksp.income;

import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Income)
public class GE16CSV {

	@MksService(serviceName = MksServiceEnum.INCOME_EXEMPT_ISIN_MIC_CSV_PROCESS)
	public SP processCSV(SP spIn) throws KSPException {

		SP commonSP = new SP(spIn);
		commonSP.remove("CSV");

		CsvReader csv = CsvReader.parse(spIn.getAsString("CSV"));

		try {
			SP serviceSP;
			String csvRow;
			String orderNo;
			while (csv.readRecord()) {
				csvRow = csv.getRawRecord();
				orderNo = csv.get(0);

				try {
					serviceSP = new SP(commonSP);
					serviceSP.put("ISIN", csv.get(1));
					serviceSP.put("INC_CODE", csv.get(2));
					serviceSP.put("OP_TYPE", csv.get(3));
					serviceSP.setServiceName(MksServiceEnum.INCOME_EXEMPT_ISIN_MIC_PROCESS);

					ServiceExecuter.executeInNewTx(serviceSP);

					MessageDetailUtil.createMessageDetailWithNewTrx(spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), orderNo, csvRow, null);
				}
				catch (Exception e) {
					MessageDetailUtil.createMessageDetailWithNewTrx(spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), orderNo, csvRow, e);
				}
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
