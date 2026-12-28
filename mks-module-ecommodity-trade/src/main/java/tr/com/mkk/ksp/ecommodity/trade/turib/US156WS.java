package tr.com.mkk.ksp.ecommodity.trade.turib;

import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MICS_ELUS;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SENDER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.TURIB_INTEGRATION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_API_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MARKET;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML_RESULT;
import static tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants.SERVICE_PARAM_ACCOUNT_BALANCE_CONTROL_INFO;
import static tr.com.mkk.ksp.ecommodity.internal.USConstants.MARKET_TEVERRUK;
import static tr.com.mkk.ksp.ecommodity.internal.USConstants.MBR_CODES_FOR_TURIBSERVICES;
import static tr.com.mkk.ksp.ecommodity.internal.USConstants.TRTURIB;
import static tr.com.mkk.ksp.ecommodity.internal.USConstants.TRTURIS;
import static tr.com.mkk.ksp.ecommodity.internal.USConstants.PURPOSE_ELUS_TURIB_US156_ACCOUNT_BALANCE_CONTROL;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.trade.US156;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.EcommodityTrade)
public class US156WS {

	private static final String SERVICE_NAMESPACE_PREFIX = "abc";

	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_ELUS_TURIB_ACCOUNT_BALANCE_CONTROL)
	public SP accountBalanceControl(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {

			String addDefCode = spIn.getAsString(PARAM_KEY_ADD_DEF_CODE);
			String isin = spIn.getAsString(PARAM_KEY_ISIN);
			String market = spIn.getAsString(PARAM_KEY_MARKET);
			String mbrId = spIn.getAsString(PARAM_KEY_MEMBER_CODE);
			String mbrAccNo = spIn.getAsString(PARAM_KEY_ACCOUNT_NO);
			String senderMember = spIn.getAsString(MESSAGE_PARAM_SENDER_MEMBER_CODE);
			
			String mbrCodesFromGp = CacheUtil.getGeneralParamByKeyCode(MBR_CODES_FOR_TURIBSERVICES, (TRTURIB + "," + TRTURIS)).getKeyValue();
			List<String> memberList = Arrays.asList(mbrCodesFromGp.trim().split(","));

			//Servise US210 "Gönderen Üye TRTURIS değilse, Günderen Üye ile Bakiye sorgusu yapılan Üye eşit olmalıdır." hata kodu eklenecektir.
			if (!(memberList.contains(senderMember)) && !StringUtils.equals(senderMember, mbrId)) {
				throw new KSPException(ErrorConstants.US210_errorCode, "Gönderen Üye TRTURIS değilse, Günderen Üye ile Bakiye sorgusu yapılan Üye eşit olmalıdır.");
			}

			if (!(memberList.contains(senderMember)) && market.equals(MARKET_TEVERRUK)) {
				throw new KSPException(ErrorConstants.US200_errorCode, "ÜPAKlar tarafından piyasa bilgisi sadece S (Spot) değeri gönderilebilir.");
			}
			else {
				String userType = spIn.getAsString(MESSAGE_PARAM_SENDER_USER_TYPE);
				String memberOid = USUtil.validateMember(userType, mbrId, TURIB_INTEGRATION, PURPOSE_ELUS_TURIB_US156_ACCOUNT_BALANCE_CONTROL, MICS_ELUS, SENDER);
				String accountOid = USUtil.validateAccount(userType, TURIB_INTEGRATION, PURPOSE_ELUS_TURIB_US156_ACCOUNT_BALANCE_CONTROL, mbrId, mbrAccNo, SENDER);
				MkkLogger.log(MkkLevel.INFO, "Member Oid: " + memberOid + " Account Oid: " + accountOid + "  >>>> hesap bakiye kontolü yapılıyor. ");

				SP serviceResultSP = US156.accountBalanceControl(addDefCode, isin, market, mbrId, mbrAccNo);
				
				if (spIn.getAsStringNotFound(PARAM_API_TYPE).equals(PARAM_KEY_REST)) {
					spOut = serviceResultSP;
				} else {
					String serviceXmlResult = serviceResultSP.convert2ServiceXml(
									SERVICE_PARAM_ACCOUNT_BALANCE_CONTROL_INFO, SERVICE_NAMESPACE_PREFIX);
					spOut.put(PARAM_KEY_XML_RESULT, serviceXmlResult);
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

}
