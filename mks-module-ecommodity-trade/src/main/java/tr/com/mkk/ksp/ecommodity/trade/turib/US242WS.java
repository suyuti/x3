package tr.com.mkk.ksp.ecommodity.trade.turib;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_API_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BUYER_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BUYER_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTRACT_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTRACT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTRACT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELLER_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELLER_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SETTLEMENT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANSACTION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML_RESULT;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_CONTRACT_RESULT;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_CREATE_CONTRACT_RESULT;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ERROR_CODE;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ERROR_DESC;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ERROR_INFO;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ERROR_LIST;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.trade.US242;

@Component(name = MksComponent.EcommodityTrade)
public class US242WS implements KSPConstants {

	private static final String SERVICE_NAMESPACE_PREFIX = "bid";
	
	@OnlineService
	@MksService(serviceName = MksServiceEnum.TURIB_CREATE_CONTRACT)
	public SP createContract(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			int contractCount = spIn.getSize(PARAM_KEY_CONTRACT_LIST);
			
			if(spIn.getSize(PARAM_KEY_CONTRACT_LIST) > 5)
				throw new KSPException(ErrorConstants.US202_errorCode, "En fazla 5 sözleşme iletilebilir.");
			
			SP serviceResultSP;
			SP xmlSP = new SP();
			SP createContractSP = new SP();
			createContractSP.setServiceName(MksServiceEnum.US242_ELUS_CREATE_CONTRACT);
			createContractSP.putAll(spIn, new String[] { MESSAGE_PARAM_PURPOSE, MESSAGE_PARAM_TYPE, MESSAGE_PARAM_SENDER_USER_TYPE, MESSAGE_PARAM_MESSAGE_OID });
			
			for (int i = 0; i < contractCount; i++) {
				createContractSP.put(PARAM_KEY_CONTRACT_NO      , spIn.get(PARAM_KEY_CONTRACT_LIST, i, PARAM_KEY_CONTRACT_NO));
				createContractSP.put(PARAM_KEY_SETTLEMENT_DATE  , spIn.get(PARAM_KEY_CONTRACT_LIST, i, PARAM_KEY_SETTLEMENT_DATE));
				createContractSP.put(PARAM_KEY_TRANSACTION_DATE , spIn.get(PARAM_KEY_CONTRACT_LIST, i, PARAM_KEY_TRANSACTION_DATE));
				createContractSP.put(PARAM_KEY_SELLER_MEMBER_ID , spIn.get(PARAM_KEY_CONTRACT_LIST, i, PARAM_KEY_SELLER_MEMBER_ID));
				createContractSP.put(PARAM_KEY_SELLER_ACC_NO    , spIn.get(PARAM_KEY_CONTRACT_LIST, i, PARAM_KEY_SELLER_ACC_NO));
				createContractSP.put(PARAM_KEY_BUYER_MEMBER_ID  , spIn.get(PARAM_KEY_CONTRACT_LIST, i, PARAM_KEY_BUYER_MEMBER_ID));
				createContractSP.put(PARAM_KEY_BUYER_ACC_NO     , spIn.get(PARAM_KEY_CONTRACT_LIST, i, PARAM_KEY_BUYER_ACC_NO));
				createContractSP.put(PARAM_KEY_ISIN             , spIn.get(PARAM_KEY_CONTRACT_LIST, i, PARAM_KEY_ISIN));
				createContractSP.put(PARAM_KEY_ADD_DEF_CODE     , spIn.get(PARAM_KEY_CONTRACT_LIST, i, PARAM_KEY_ADD_DEF_CODE));
				createContractSP.put(PARAM_KEY_AMOUNT           , spIn.get(PARAM_KEY_CONTRACT_LIST, i, PARAM_KEY_AMOUNT));
				createContractSP.put(PARAM_KEY_CONTRACT_TYPE    , spIn.get(PARAM_KEY_CONTRACT_LIST, i, PARAM_KEY_CONTRACT_TYPE));
				
				serviceResultSP = executeServiceWithNewTrx(createContractSP);
				
				xmlSP.putTableCell(SERVICE_PARAM_CONTRACT_RESULT, i, serviceResultSP);
			}
			
			
			if( spIn.getAsStringNotFound(PARAM_KEY_API_TYPE).equals(BaseConstants.REST_API_TYPE)) {
				return xmlSP;
			} else {
				String serviceXmlResult = xmlSP.convert2ServiceXml(SERVICE_PARAM_CREATE_CONTRACT_RESULT, SERVICE_NAMESPACE_PREFIX);
				spOut.put(PARAM_KEY_XML_RESULT, serviceXmlResult);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}
	
	private SP executeServiceWithNewTrx(SP createContractSP) {
		SP serviceResult;
		try {
			serviceResult = ServiceExecuter.executeInNewTx(createContractSP);
		}
		catch (KSPException kspExc) {
			serviceResult = new SP();
			
			// Add default parameters
			US242.addDefaultResponseParams(serviceResult, createContractSP);

			// Add error parameters
			SP errorInfoSP = new SP();
			errorInfoSP.putTableCell(SERVICE_PARAM_ERROR_INFO , 0, SERVICE_PARAM_ERROR_CODE, kspExc.getCode());
			errorInfoSP.putTableCell(SERVICE_PARAM_ERROR_INFO , 0, SERVICE_PARAM_ERROR_DESC, kspExc.getLocalizedMessage());
			
			serviceResult.putTableCell(SERVICE_PARAM_ERROR_LIST, 0, errorInfoSP);
		}

		return serviceResult;
	}
}