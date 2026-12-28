package tr.com.mkk.ksp.ecommodity.turib;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_API_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LICENCE_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML_RESULT;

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
import tr.com.mkk.ksp.ecommodity.US93;
import tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Ecommodity)
public class US93WS implements KSPConstants {

	private static final String SERVICE_NAMESPACE_WAREHOUSE_BRANCH_INFO = "wbil";

	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_ELUS_TURIB_WAREHOUSE_BRANCH_INFO)
	public SP elusTuribWarehouseBranchInfo(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {

			String memberCode      = spIn.getAsStringNotFound(PARAM_KEY_MEMBER_CODE);
			String mrbTypeCode     = spIn.getAsStringNotFound(PARAM_KEY_MEMBER_TYPE_CODE);
			String licenceNumber     = spIn.getAsStringNotFound(PARAM_KEY_LICENCE_NUMBER);
			String msgSdrReference = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE);
			MkkLogger.log(MkkLevel.INFO, "getWarehouseBranchInfo >> start, sender ref: " + msgSdrReference);
			
			if (StringUtils.isBlank(memberCode) && StringUtils.isBlank(mrbTypeCode))
				throw new KSPException(ErrorConstants.US109_errorCode, "Üye kodu veya Üye Türü bilgilerinden en az biri dolu olmalıdır.");

			SP serviceResultSP = US93.getWarehouseBranchInfo(memberCode, mrbTypeCode,licenceNumber);
			if (spIn.getAsStringNotFound(PARAM_KEY_API_TYPE).equals(BaseConstants.REST_API_TYPE)) {
				return serviceResultSP;
			}
			String serviceXmlResult = serviceResultSP.convert2ServiceXml(TuribServiceParamConstants.SERVICE_PARAM_WAREHOUSE_INFO_LIST, SERVICE_NAMESPACE_WAREHOUSE_BRANCH_INFO);
			spOut.put(PARAM_KEY_XML_RESULT, serviceXmlResult);

			MkkLogger.log(MkkLevel.INFO, "getWarehouseBranchInfo >> end, sender ref: " + msgSdrReference);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

}
