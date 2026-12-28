package tr.com.mkk.ksp.ecommodity.turib;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_API_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CREATION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LICENCE_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ONLY_HAS_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML_RESULT;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ISIN_DETAIL_INFO_LIST;

import org.apache.commons.lang3.StringUtils;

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
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.US90;

@Component(name = MksComponent.Ecommodity)
public class US90WS {

	private static final String SERVICE_NAMESPACE_PREFIX = "idl";

	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_ELUS_TURIB_GET_ELUS_ISIN_DETAILS)
	public SP getElusIsinDetails(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String creationDate = spIn.getAsStringNotFound(PARAM_KEY_CREATION_DATE);
			String ldMbrIdID = spIn.getAsStringNotFound(PARAM_KEY_LD_MEMBER_ID);
			String secTypeCode = spIn.getAsStringNotFound(PARAM_KEY_SEC_TYPE_CODE);
			String licenceNumber = spIn.getAsStringNotFound(PARAM_KEY_LICENCE_NUMBER);
			boolean onlyHasBalance = spIn.getAsStringNotFound(PARAM_KEY_ONLY_HAS_BALANCE).equals(KSPConstants.EVET);

			if (StringUtils.isBlank(ldMbrIdID) && StringUtils.isBlank(secTypeCode) && StringUtils.isBlank(creationDate)
					&& StringUtils.isBlank(licenceNumber))
				throw new KSPException(ErrorConstants.US103_errorCode,
								"LD Şube Kodu, Kıymet Türü, Oluşturulma Tarihi veya Lisans Numarası bilgilerinden en az biri dolu olmalıdır.");

			SP serviceResultSP = US90.getElusIsinDetails(ldMbrIdID, secTypeCode, creationDate, onlyHasBalance, licenceNumber);
			if (spIn.getAsString(PARAM_KEY_API_TYPE).equals(BaseConstants.REST_API_TYPE))
				return serviceResultSP;
			String serviceXmlResult = serviceResultSP.convert2ServiceXml(SERVICE_PARAM_ISIN_DETAIL_INFO_LIST,
							SERVICE_NAMESPACE_PREFIX);
			spOut.put(PARAM_KEY_XML_RESULT, serviceXmlResult);
		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
}