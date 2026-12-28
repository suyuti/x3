package tr.com.mkk.ksp.ecommodity.turib;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHANGE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LICENCE_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML_RESULT;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ISIN_DETAIL_CHANGE_INFO_LIST;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.US91;

@Component(name = MksComponent.Ecommodity)
public class US91WS {

	private static final String SERVICE_NAMESPACE_PREFIX = "idcl";
	
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_ELUS_TURIB_GET_ELUS_ISIN_DETAIL_CHANGES)
	public SP getElusIsinDetailChanges(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String isin        = spIn.getAsStringNotFound(PARAM_KEY_ISIN);
			String changeDate  = spIn.getAsStringNotFound(PARAM_KEY_CHANGE_DATE);
			String licenceNumber = spIn.getAsStringNotFound(PARAM_KEY_LICENCE_NUMBER);

			if (StringUtils.isBlank(changeDate))
				throw new KSPException(ErrorConstants.US104_errorCode, "Tarih bilgisi dolu olmalıdır.");

			SP serviceResultSP = US91.getElusIsinDetailChanges(isin, new MKKDateTime(changeDate).getTime(), licenceNumber);
			String serviceXmlResult = serviceResultSP.convert2ServiceXml(SERVICE_PARAM_ISIN_DETAIL_CHANGE_INFO_LIST, SERVICE_NAMESPACE_PREFIX);
			spOut.put(PARAM_KEY_XML_RESULT, serviceXmlResult);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
}