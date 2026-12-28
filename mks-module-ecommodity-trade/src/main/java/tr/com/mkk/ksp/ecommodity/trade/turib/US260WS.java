package tr.com.mkk.ksp.ecommodity.trade.turib;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML_RESULT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_API_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REST;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_TRANSACTION_DETAIL_LIST;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.trade.US260;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.EcommodityTrade)
public class US260WS implements KSPConstants {

	private static final String SERVICE_NAMESPACE_PREFIX = "tdl";

	@OnlineService
	@MksService(serviceName = MksServiceEnum.TURIB_GET_TRANSACTION_DETAILS)
	public SP getTransactionDetails(SP spIn) throws KSPException {
		
		SP spOut = new SP();
		try {

			String lwMemberCode 	= spIn.getAsString(KSPParameterConstants.PARAM_KEY_LW_MEMBER_CODE);
			String isin 			= spIn.getAsString(KSPParameterConstants.PARAM_KEY_ISIN);
			String valueDate 		= spIn.getAsString(KSPParameterConstants.PARAM_KEY_VALUE_DATE);
			String plDetail 		= spIn.getAsString(KSPParameterConstants.PARAM_KEY_PL_DETAIL);
			
			String toDate			= new MKKDateTime(true).toDateString();
			
			if(!StringUtils.equals(toDate, valueDate))
				throw new KSPException(ErrorConstants.T094_errorCode, "Valör Tarihi Güncel Tarih olmalıdır.");

			String userType 		= spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE);
			String msgSdrReference 	= spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE);
			
			MkkLogger.log(MkkLevel.INFO, "getTransactionDetails >> start, sender ref: " + msgSdrReference);
			
			String msgType = spIn.getAsString(KSPConstants.MESSAGE_PARAM_TYPE);
			String sender = KSPConstants.SENDER;
			String purpose = spIn.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE);

			// Validate Member
			if (!StringUtils.isEmpty(lwMemberCode))
				USUtil.validateMember(userType, lwMemberCode, msgType, purpose, KSPConstants.MICS_ELUS, sender);

			// Validate Isin
			USUtil.validateISIN(isin, KSPConstants.MICS_ELUS, userType, msgType, purpose);
			
			SP serviceResultSP = US260.getTransactionDetails(plDetail, lwMemberCode, valueDate, isin);
			if (spIn.getAsStringNotFound(PARAM_API_TYPE).equals(PARAM_KEY_REST)) {
				spOut = serviceResultSP;
			} else {
				String serviceXmlResult = serviceResultSP.convert2ServiceXml(SERVICE_PARAM_TRANSACTION_DETAIL_LIST, SERVICE_NAMESPACE_PREFIX);
				spOut.put(PARAM_KEY_XML_RESULT, serviceXmlResult);
			}

			MkkLogger.log(MkkLevel.INFO, "getTransactionDetails >> end, sender ref: " + msgSdrReference);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	
		return spOut;
	}
}