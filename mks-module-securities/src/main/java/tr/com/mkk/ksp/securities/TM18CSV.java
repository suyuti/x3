package tr.com.mkk.ksp.securities;

import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;

@Component(name = MksComponent.Securities)
public class TM18CSV {

	// SECURITIES_TM18_PROCESS_MESSAGE_CSV
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM18_PROCESS_MESSAGE_CSV)
	public void processMessage_CSV(SP orderSP) throws KSPException {
		SP order = null;
		String orderDetail = null;
		SP micEndeksSP = new SP();
		String kod = "", seri = "", endeksKod = "", endeksValue = "";
		SP isinmic = new SP();
		CsvReader csv = null;
		try {
			csv = CsvReader.parse(orderSP.getAsString("CSV"));
			order = new SP();
			while (csv.readRecord()) {
				String orderInd = String.valueOf(csv.getCurrentRecord());
				orderDetail = orderInd + "," + csv.getRawRecord();

				kod = csv.get(0);
				seri = csv.get(1);
				endeksKod = csv.get(11);
				endeksValue = csv.get(10);

				isinmic.put("EXCH_CODE", kod);
				isinmic.put("TAKAS_GRUP_CODE", seri);
				isinmic.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				isinmic = ServiceExecuter.execute(isinmic);

				micEndeksSP.clear();
				micEndeksSP.setServiceName(MksServiceEnum.SECURITIES_GET_MIC_ENDEKS);
				micEndeksSP.put("MIC", KSPConstants.MICS_XIST);
				micEndeksSP.put("ENDEKS_CODE", endeksKod);
				micEndeksSP = ServiceExecuter.execute(micEndeksSP);
				try {
					order.setServiceName(MksServiceEnum.SECURITIES_TM18_PROCESS_CSV);
					order.put("ENDEKS_TABLE", 0, "ENDEKS_CODE", endeksKod);
					order.put("ENDEKS_TABLE", 0, "ENDEKS_CODE_OID", micEndeksSP.getAsString("ENDEKS_OID"));
					order.put("ENDEKS_TABLE", 0, "ENDEKS_VALUE", endeksValue);
					order.put("MESSAGE_ID", orderSP.getAsString("MESSAGE_ID"));
					order.put("MESSAGE_OID", orderSP.getAsString("MESSAGE_OID"));
					order.put("SENDER_MEMBER", orderSP.getAsString("SENDER_MEMBER"));
					order.put("TYPE", orderSP.getAsString("TYPE"));
					order.put("SENDER_TYPE", orderSP.getAsString("SENDER_TYPE"));
					order.put("SENDER", orderSP.getAsString("SENDER"));
					order.put("PURPOSE", orderSP.getAsString("PURPOSE"));
					order.put("MSG_FUNCTION_OID", orderSP.getAsString("MSG_FUNCTION_OID"));
					order.put("SENDER_REFERENCE", orderSP.getAsString("SENDER_REFERENCE"));
					order.put("MSG_CHANNEL", SecuritiesConstants.MSG_CHANNEL_CSV);
					order.put("CSV_ROW", orderDetail);
					order.put("ORDER_INDEX", orderInd);
					order.put("TARIH", new MKKDateTime(true).toDateString());
					order.put("KOD", kod);
					order.put("SERI", seri);
					order.put("ISIN_MIC_OID", isinmic.existsKey("ISIN_MIC_OID") ? isinmic.getAsString("ISIN_MIC_OID") : "");
					if (csv.getCurrentRecord() == 0)
						order.put("ENDEKS_CLEAN", "Y");
					else
						order.put("ENDEKS_CLEAN", "N");

					if (micEndeksSP.existsKey("ENDEKS_OID"))
						ServiceExecuter.executeInNewTx(order);
					else {
						throw new KSPException(ErrorConstants.H069_errorCode, "");
					}
				}
				catch (Exception e) {
					String csvRow = orderDetail;
					if (csvRow != null) {
						if (e instanceof KSPException)
							MessageDetailUtil.createMessageDetailWithNewTrx(orderSP.getAsString("MESSAGE_OID"), "1", csvRow, (KSPException) e);
						else {
							KSPException kex = new KSPException(e);
							MessageDetailUtil.createMessageDetailWithNewTrx(orderSP.getAsString("MESSAGE_OID"), "1", csvRow, kex);
						}
					}
				}
			}
		}
		catch (Exception e) {
			String csvRow = orderDetail;
			if (csvRow != null) {
				if (e instanceof KSPException)
					MessageDetailUtil.createMessageDetailWithNewTrx(orderSP.getAsString("MESSAGE_OID"), "1", csvRow, (KSPException) e);
				else {
					KSPException kex = new KSPException(e);
					MessageDetailUtil.createMessageDetailWithNewTrx(orderSP.getAsString("MESSAGE_OID"), "1", csvRow, kex);
				}
			}
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
	}
}