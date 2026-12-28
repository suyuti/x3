package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DELIVERY_METHOD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DESCRIPTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_ID;

import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Securities)
public class DS10CSV implements KSPConstants {

	@MksService(serviceName = MksServiceEnum.SECURITIES_DS10_SAVE_EMTIA_TRANSFORM_CSV)
	public SP saveEmtiaTransformCSV(SP spIn) throws KSPException {
		CsvReader csvReader = null;
		try {
			// Parse CSV for processing
			csvReader = CsvReader.parse(spIn.getAsString(PARAM_KEY_CSV));

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.SECURITIES_DS10_SAVE_EMTIA_TRANSFORM_CSV_PROXY);
			serviceSP.put(MESSAGE_PARAM_MESSAGE_OID, spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID));
			
			while (csvReader.readRecord()) {
				serviceSP.put(PARAM_KEY_ORDER_ID       , csvReader.get(0));
				serviceSP.put(PARAM_KEY_MBR_ID         , csvReader.get(1));
				serviceSP.put(PARAM_KEY_MBR_ACC_NO     , csvReader.get(2));
				serviceSP.put(PARAM_KEY_MIC            , csvReader.get(3));
				serviceSP.put(PARAM_KEY_ISIN           , csvReader.get(4));
				serviceSP.put(PARAM_KEY_ADD_DEF_CODE   , csvReader.get(5));
				serviceSP.put(PARAM_KEY_AMOUNT         , csvReader.get(6));
				serviceSP.put(PARAM_KEY_DELIVERY_METHOD, csvReader.get(7));
				serviceSP.put(PARAM_KEY_DESCRIPTION    , csvReader.get(8));
				serviceSP.put(PARAM_KEY_CSV_ROW        , csvReader.getRawRecord());
				
				ServiceExecuter.executeInQueue(serviceSP, JMSConstants.WEBLOGIC_JMS_SECURITIES_QUEUE);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csvReader != null)
				csvReader.close();
		}

		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.SECURITIES_DS10_SAVE_EMTIA_TRANSFORM_CSV_PROXY)
	public SP saveEmtiaTransformCSVProxy(SP spIn) throws KSPException {
		String csvRow  = spIn.getAsString(PARAM_KEY_CSV_ROW);
		String msgOid  = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
		String orderId = spIn.getAsString(PARAM_KEY_ORDER_ID);
		try {
			spIn.setServiceName(MksServiceEnum.SECURITIES_DS10_SAVE_EMTIA_TRANSFORM);
			ServiceExecuter.execute(spIn);

			MessageDetailUtil.createMessageDetailWithTx(msgOid, orderId, csvRow, null);
		}
		catch (Exception e) {
			MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, orderId, csvRow, e);
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}