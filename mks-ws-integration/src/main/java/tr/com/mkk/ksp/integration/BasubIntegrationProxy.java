package tr.com.mkk.ksp.integration;

import tr.com.mkk.ksp.common.HttpUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.integration.util.WsConstants;
import tr.com.mkk.ksp.integration.util.WsUtil;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate.TemplateRendererType;

/**
 * @author merden
 */

@Component(name = MksComponent.WS_Integration)
public class BasubIntegrationProxy {

	/**
	 * serviceName : KAS_SEND_EMKT_BRANCH_ENTERY
	 * 
	 * @param spIn
	 * @return
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.KAS_SEND_EMKT_BRANCH_ENTERY)
	public SP sendBranchInformation(SP spIn) throws KSPException {

		String message = "";
		String template = "";
		SP retSP = new SP();
		SP reqSP = new SP();

		try {

			reqSP.put("SENDER_REFERENCE", WsUtil.getNewEmktSendRef(WsConstants.EMKT_SENDER_REFERENCE));
			reqSP.put("SENDER_MEMBER", WsConstants.BASUB_CODE);
			reqSP.put("KATILIMCI_KODU", WsConstants.MKK_CODE_FOR_EMKT);
			reqSP.put("BRANCH_CODE", spIn.getAsString("BRANCH_CODE"));
			reqSP.put("BRANCH_DESC", spIn.getAsString("BRANCH_DESC"));
			reqSP.put("BRANCH_CITY_CODE", spIn.getAsString("BRANCH_CITY_CODE"));
			reqSP.put("FUNC_TYPE", spIn.getAsString("FUNC_TYPE"));

			template = CacheUtil.getGeneralParamByKeyCode(WsConstants.KAS_SEND_BRANCH_SOAP_TEMPLATE, "").getKeyValue();
			message = reqSP.fillTemplate(template, TemplateRendererType.VELOCITY);

			HttpUtil httpUtil = new HttpUtil();
			int timeOut = Integer
			        .parseInt(CacheUtil.getGeneralParamByKeyCode(WsConstants.CONNECTION_TIME_OUT_FOR_BASUB_INTEGRATION, "36000").getKeyValue());
			retSP = httpUtil.postStringMessageGetSP(
			        CacheUtil.getGeneralParamByKeyCode(WsConstants.BASUB_DATAPOWER_INTEGRATION_URL, "http://10.10.100.199:4039/Basub").getKeyValue(),
			        message, WsConstants.SOAP_ACTION_SEND_BARANCH, "", timeOut);
			WsUtil.checkErrors(retSP);

		}
		catch (Exception e) {
			WsUtil.throwKasError(e);
		}
		return retSP;
	}

	/**
	 * serviceName : KAS_GET_EMKT_BRANCH_ENTERY
	 * 
	 * @param spIn
	 * @return
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.KAS_GET_EMKT_BRANCH_ENTERY)
	public SP getBranchInformation(SP spIn) throws KSPException {

		String message = "";
		String template = "";
		SP retSP;
		SP reqSP = new SP();
		SP outSP = new SP();

		try {

			reqSP.put("SENDER_REFERENCE", WsUtil.getNewEmktSendRef(WsConstants.EMKT_SENDER_REFERENCE));
			reqSP.put("SENDER_MEMBER", WsConstants.BASUB_CODE);
			reqSP.put("KATILIMCI_KODU", WsConstants.MKK_CODE_FOR_EMKT);
			reqSP.put("BILGI_TURU", spIn.getAsString("BILGI_TURU"));
			reqSP.put("BANKA_KODU", spIn.existsAndNotEmpty("BANKA_KODU") ? spIn.getAsString("BANKA_KODU") : "");
			reqSP.put("SUBE_KODU", spIn.existsAndNotEmpty("SUBE_KODU") ? spIn.getAsString("SUBE_KODU") : "");

			template = CacheUtil.getGeneralParamByKeyCode(WsConstants.KAS_GET_BRANCH_SOAP_TEMPLATE, "").getKeyValue();
			message = reqSP.fillTemplate(template, TemplateRendererType.VELOCITY);

			HttpUtil httpUtil = new HttpUtil();
			int timeOut = Integer
			        .parseInt(CacheUtil.getGeneralParamByKeyCode(WsConstants.CONNECTION_TIME_OUT_FOR_BASUB_INTEGRATION, "36000").getKeyValue());
			retSP = httpUtil.postStringMessageGetSP(
			        CacheUtil.getGeneralParamByKeyCode(WsConstants.BASUB_DATAPOWER_INTEGRATION_URL, "http://10.10.100.199:4040/Basub").getKeyValue(),
			        message, WsConstants.SOAP_ACTION_GET_BARANCH, "", timeOut);
			WsUtil.checkErrors(retSP);

			for (int k = 0; k < retSP.getSize("SGBCVP"); k++) {

				outSP.put("BANKA_LIST", k, "ISLEM_TURU", retSP.getAsString("SGBCVP", k, "SONISLEMTURU"));
				outSP.put("BANKA_LIST", k, "ISLEM_ZAMANI", retSP.getAsString("SGBCVP", k, "SONISLEMZAMANI"));
				outSP.put("BANKA_LIST", k, "BANKA_KODU", retSP.getAsString("SGBCVP", k, "BKD"));
				outSP.put("BANKA_LIST", k, "BANKA_ADI", retSP.getAsString("SGBCVP", k, "BAD"));
			}

			for (int k = 0; k < retSP.getSize("SGSCVP"); k++) {

				outSP.put("SUBE_LIST", k, "ISLEM_TURU", retSP.getAsString("SGSCVP", k, "SONISLEMTURU"));
				outSP.put("SUBE_LIST", k, "ISLEM_ZAMANI", retSP.getAsString("SGSCVP", k, "SONISLEMZAMANI"));
				outSP.put("SUBE_LIST", k, "BANKA_KODU", retSP.getAsString("SGSCVP", k, "BKD"));
				outSP.put("SUBE_LIST", k, "SUBE_KODU", retSP.getAsString("SGSCVP", k, "SKD"));
				outSP.put("SUBE_LIST", k, "SUBE_ADI", retSP.getAsString("SGSCVP", k, "SAD"));
				outSP.put("SUBE_LIST", k, "SUBE_IL_KODU", retSP.getAsString("SGSCVP", k, "SILKD"));
			}

		}
		catch (Exception e) {
			WsUtil.throwKasError(e);
		}
		return outSP;
	}
}