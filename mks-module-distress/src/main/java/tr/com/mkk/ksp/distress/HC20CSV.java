package tr.com.mkk.ksp.distress;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_NO;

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

@Component(name = MksComponent.Distress)
public class HC20CSV implements KSPConstants{

	@MksService(serviceName = MksServiceEnum.MKK_HC20_FIX_INV_DIST_BALANCES_CSV)
	public SP processCSV(SP spIn) throws KSPException {
		CsvReader csvReader = null;
		
		try {
			csvReader = CsvReader.parse(spIn.getAsString(PARAM_KEY_CSV));
			
			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.MKK_HC20_FIX_INV_DIST_BALANCES_PROXY);
			serviceSP.put(MESSAGE_PARAM_MESSAGE_OID, spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID)); 
			 
			while (csvReader.readRecord()) {
				serviceSP.put(PARAM_KEY_REGISTRY_NO , csvReader.get(0));
				serviceSP.put(PARAM_KEY_CSV_ROW     , csvReader.getRawRecord());
				serviceSP.put(PARAM_KEY_ORDER_INDEX , csvReader.getCurrentRecord());
				ServiceExecuter.executeInQueueNewTx(serviceSP, JMSConstants.WEBLOGIC_JMS_SERVICE_QUEUE);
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
	
	@MksService(serviceName = MksServiceEnum.MKK_HC20_FIX_INV_DIST_BALANCES_PROXY)
	public SP fixInvDistBalancesCSV(SP spIn) throws KSPException {
		
		String cvsRow     = spIn.getAsString(PARAM_KEY_CSV_ROW);
		String orderIndex = spIn.getAsString(PARAM_KEY_ORDER_INDEX);
		String messageOid = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
		try {
			spIn.setServiceName(MksServiceEnum.MKK_HC20_FIX_INV_DIST_BALANCES);
			ServiceExecuter.execute(spIn);
			
			MessageDetailUtil.createMessageDetailWithTx(messageOid, orderIndex, cvsRow, null);
		}
		catch (Exception e) {
			MessageDetailUtil.createMessageDetailWithNewTrx(messageOid, orderIndex, cvsRow, e);
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
}