package tr.com.mkk.ksp.collateral;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ADET;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EK_TANIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_SUBACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_NEW_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_NEW_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_NEW_PL_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_NEW_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_NEW_SUBACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ORDER_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PL_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_SUBACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_VALOR_DATE;

import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * Gönderen Üye Değişikliği CSV
 * 
 * @author memek
 */
@Component(name = MksComponent.Collateral)
public class RT84CSV implements ErrorConstants {

	@MksService(serviceName = MksServiceEnum.RT84_CHANGE_SENDER_CSV)
	public SP processCSV(SP spin) throws KSPException {
		SP commonSP = new SP(spin);
		commonSP.remove("CSV");
		CsvReader csvReader = null;

		try {
			csvReader = CsvReader.parse(spin.getAsString(PARAM_KEY_CSV));

			String csvRow;
			String orderNo;
			while (csvReader.readRecord()) {
				csvRow = csvReader.getRawRecord();
				orderNo = csvReader.get(0);
				processCSV(commonSP, spin, csvReader, orderNo, csvRow);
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

	private static void processCSV(SP commonSP, SP spin, CsvReader csv, String orderNo, String csvRow) throws KSPException {
		try {
			SP serviceSP = new SP(commonSP);
			serviceSP.setServiceName(MksServiceEnum.RT84_CHANGE_SENDER);

			serviceSP.put(PARAM_KEY_MKK_RT_ORDER_NO, orderNo);
			serviceSP.put(PARAM_KEY_MKK_RT_TYPE, csv.get(1));
			serviceSP.put(PARAM_KEY_MKK_RT_VALOR_DATE, csv.get(2));
			serviceSP.put(PARAM_KEY_MKK_RT_FROM_MBR_CODE, csv.get(3));
			serviceSP.put(PARAM_KEY_MKK_RT_FROM_ACCOUNT, csv.get(4));
			serviceSP.put(PARAM_KEY_MKK_RT_FROM_SUBACCOUNT, csv.get(5));
			serviceSP.put(PARAM_KEY_MKK_RT_TO_MBR_CODE, csv.get(6));
			serviceSP.put(PARAM_KEY_MKK_RT_TO_ACCOUNT, csv.get(7));
			serviceSP.put(PARAM_KEY_MKK_RT_TO_SUBACCOUNT, csv.get(8));
			serviceSP.put(PARAM_KEY_MKK_RT_PL_REASON, csv.get(9));
			serviceSP.put(PARAM_KEY_MKK_RT_REF, csv.get(10));
			serviceSP.put(PARAM_KEY_MKK_RT_MIC, csv.get(11));
			serviceSP.put(PARAM_KEY_MKK_RT_ISIN, csv.get(12));
			serviceSP.put(PARAM_KEY_MKK_RT_EK_TANIM, csv.get(13));
			serviceSP.put(PARAM_KEY_MKK_RT_ADET, csv.get(14));
			serviceSP.put(PARAM_KEY_MKK_RT_ACIKLAMA, csv.get(15));
			serviceSP.put(PARAM_KEY_MKK_RT_NEW_MBR_CODE, csv.get(16));
			serviceSP.put(PARAM_KEY_MKK_RT_NEW_ACCOUNT, csv.get(17));
			serviceSP.put(PARAM_KEY_MKK_RT_NEW_SUBACCOUNT, csv.get(18));
			serviceSP.put(PARAM_KEY_MKK_RT_NEW_PL_REASON, csv.get(19));
			serviceSP.put(PARAM_KEY_MKK_RT_NEW_REF, csv.get(20));

			ServiceExecuter.executeInNewTx(serviceSP);

			MessageDetailUtil.createMessageDetailWithNewTrx(spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), orderNo, csvRow, null);
		}
		catch (Exception e) {
			MessageDetailUtil.createMessageDetailWithNewTrx(spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), orderNo, csvRow, e);
		}
	}



}