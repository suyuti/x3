package tr.com.mkk.ksp.ecommodity.turib;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LICENCE_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML_RESULT;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_BALANCE_DETAIL_INFO_LIST;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.US92;

@Component(name = MksComponent.Ecommodity)
public class US92WS {

	private static final String SERVICE_NAMESPACE_PREFIX = "bdil";

	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_ELUS_TURIB_BALANCE_DETAILS)
	public SP getBalanceDetailInfoList(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String isin = spIn.getAsString(PARAM_KEY_ISIN);
			String addDefCode = spIn.getAsStringNotFound(PARAM_KEY_ADD_DEF_CODE);
			String subAccCode = spIn.getAsStringNotFound(PARAM_KEY_SUB_ACC_CODE);
			String licenceNumber = spIn.getAsStringNotFound(PARAM_KEY_LICENCE_NUMBER);

			SP serviceResultSP = US92.getBalanceDetailInfoList(isin, addDefCode, subAccCode, false, licenceNumber);
			String serviceXmlResult = serviceResultSP.convert2ServiceXml(SERVICE_PARAM_BALANCE_DETAIL_INFO_LIST, SERVICE_NAMESPACE_PREFIX);
			spOut.put(PARAM_KEY_XML_RESULT, serviceXmlResult);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
}
