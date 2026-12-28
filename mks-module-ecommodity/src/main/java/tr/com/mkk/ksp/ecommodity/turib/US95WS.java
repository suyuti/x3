package tr.com.mkk.ksp.ecommodity.turib;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML_RESULT;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ELUS_TRADE_DOCUMENT_CREATE;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.US95;

@Component(name = MksComponent.Ecommodity)
public class US95WS {

	private static final String SERVICE_NAMESPACE_PREFIX = "etdc";

	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_ELUS_TURIB_CREATE_TRADE_DOCUMENT)
	public SP elusTradeDocumentCreate(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			SP serviceResultSP = US95.createElusTradeDocument(spIn);
			String serviceXmlResult = serviceResultSP.convert2ServiceXml(SERVICE_PARAM_ELUS_TRADE_DOCUMENT_CREATE, SERVICE_NAMESPACE_PREFIX);
			spOut.put(PARAM_KEY_XML_RESULT, serviceXmlResult);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
}
