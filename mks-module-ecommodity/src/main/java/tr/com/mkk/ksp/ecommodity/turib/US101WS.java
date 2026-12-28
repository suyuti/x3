package tr.com.mkk.ksp.ecommodity.turib;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_API_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML_RESULT;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_EC_TURIB_NOTIFY_FIST_DATE_OF_ISSUE_INFO_LIST;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.US101;

@Component(name = MksComponent.Ecommodity)
public class US101WS{

	private static final String SERVICE_NAMESPACE_PREFIX = "etnfdoil";

	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_ELUS_EC_TURIB_NOTIFY_FIRST_DATE_OF_ISSUE)
	public SP getEcTuribNotifyFirstDateOfIssueList(SP spIn) throws KSPException {
		SP spOut = new SP();
		
		try {
			String isin 			= spIn.getAsStringNotFound(PARAM_KEY_ISIN);
			SP serviceResultSP 		= US101.getEcTuribNotifyFirstDateOfIssue(isin);
			if (spIn.getAsString(PARAM_KEY_API_TYPE).equals(BaseConstants.REST_API_TYPE))
					return serviceResultSP;
			String serviceXmlResult = serviceResultSP.convert2ServiceXml(SERVICE_PARAM_EC_TURIB_NOTIFY_FIST_DATE_OF_ISSUE_INFO_LIST, SERVICE_NAMESPACE_PREFIX);
			
			spOut.put(PARAM_KEY_XML_RESULT, serviceXmlResult);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
}
