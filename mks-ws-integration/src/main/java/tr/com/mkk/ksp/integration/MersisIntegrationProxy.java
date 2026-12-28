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
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.NotificationTemplateModel;
import tr.com.mkk.ksp.integration.util.WsUtil;

@Component(name = MksComponent.WS_Integration)
public class MersisIntegrationProxy {

	private static String mersisServiceURL = "MERSIS_QUERY_URL";
	private static String mersisConnectionTimeOut = "CONNECTION_TIME_OUT_FOR_MERSIS";
	private static String mersisFirmaOrtakBilgisiSorguTemplate = "MERSIS_FIRMA_ORTAK_BILGISI_TEMPLATE";
	private static String mersisFirmaAramaListesiSorguTemplate = "MERSIS_FIRMA_ARAMA_LISTESI_TEMPLATE";
	private static String mersisFirmaSermayeBilgisiSorguTemplate = "MERSIS_FIRMA_SERMAYE_BILGISI_TEMPLATE";
	private static String mersisFirmaTemsilciBilgisiSorguTemplate = "MERSIS_FIRMA_TEMSILCI_BILGISI_TEMPLATE";

	private static String mersisFirmaAramaSoapAction = "MERSIS_FIRMA_ARAMA_SOAP_ACTION";
	private static String mersisFirmaSermayeSoapAction = "MERSIS_FIRMA_SERMAYE_SOAP_ACTION";
	private static String mersisFirmaOrtakSoapAction = "MERSIS_FIRMA_ORTAK_SOAP_ACTION";
	private static String mersisFirmaTemsilciSoapAction = "MERSIS_FIRMA_TEMSILCI_SOAP_ACTION";

	@MksService(serviceName = MksServiceEnum.OI_MERSIS_FIRMA_ARAMA_SORGU)
	public SP getMersisFirmaAramaListesi(SP spIn) throws KSPException {
		String message = "";
		SP reqSP = new SP();
		SP retSP = null;
		String response = "";
		try {
			HttpUtil HttpUtil = new HttpUtil();
			reqSP.putAll(spIn);
			reqSP.put("SENDER_MEMBER", KSPConstants.MKK_CODE);

			message = reqSP.fillTemplate(new NotificationTemplateModel().findNotificationTemplateByTemplateCode(mersisFirmaAramaListesiSorguTemplate));
			int timeOut = Integer
					.parseInt(CacheUtil.getGeneralParamByKeyCode(mersisConnectionTimeOut, "36000").getKeyValue());
			response = HttpUtil.postStringMessage(CacheUtil.getGeneralParamByKeyCode(mersisServiceURL, "https://10.74.201.203:9743/MersisService").getKeyValue(), message,
					CacheUtil.getGeneralParamByKeyCode(mersisFirmaAramaSoapAction, "http://tempuri.org/IMersis/FirmaArama").getKeyValue(), "", timeOut);
			retSP = WsUtil.handleMersisResponse(response);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return retSP;
	}

	@MksService(serviceName = MksServiceEnum.OI_MERSIS_FIRMA_SERMAYE_BILGISI_SORGU)
	public SP getMersisFirmaSermayeBilgisi(SP spIn) throws KSPException {
		String message = "";
		SP reqSP = new SP();
		SP retSP = null;
		String response = "";
		try {
			HttpUtil httpUtil = new HttpUtil();
			reqSP.putAll(spIn);
			reqSP.put("SENDER_MEMBER", KSPConstants.MKK_CODE);

			message = reqSP.fillTemplate(new NotificationTemplateModel().findNotificationTemplateByTemplateCode(mersisFirmaSermayeBilgisiSorguTemplate));
			int timeOut = Integer
					.parseInt(CacheUtil.getGeneralParamByKeyCode(mersisConnectionTimeOut, "36000").getKeyValue());
			response = httpUtil.postStringMessage(CacheUtil.getGeneralParamByKeyCode(mersisServiceURL, "https://10.74.201.203:9743/MersisService").getKeyValue(), message,
					CacheUtil.getGeneralParamByKeyCode(mersisFirmaSermayeSoapAction, "http://tempuri.org/IMersis/FirmaSermayeBilgisi").getKeyValue(), "", timeOut);
			retSP = WsUtil.handleMersisResponse(response);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return retSP;
	}

	@MksService(serviceName = MksServiceEnum.OI_MERSIS_FIRMA_ORTAK_BILGISI_SORGU)
	public SP getMersisFirmaOrtakBilgisi(SP spIn) throws KSPException {
		String message = "";
		SP reqSP = new SP();
		SP retSP = null;
		String response = "";
		try {
			HttpUtil httpUtil = new HttpUtil();
			reqSP.putAll(spIn);
			reqSP.put("SENDER_MEMBER", KSPConstants.MKK_CODE);

			message = reqSP.fillTemplate(new NotificationTemplateModel().findNotificationTemplateByTemplateCode(mersisFirmaOrtakBilgisiSorguTemplate));
			int timeOut = Integer
					.parseInt(CacheUtil.getGeneralParamByKeyCode(mersisConnectionTimeOut, "36000").getKeyValue());
			response = httpUtil.postStringMessage(CacheUtil.getGeneralParamByKeyCode(mersisServiceURL, "https://10.74.201.203:9743/MersisService").getKeyValue(), message,
					CacheUtil.getGeneralParamByKeyCode(mersisFirmaOrtakSoapAction, "http://tempuri.org/IMersis/FirmaOrtakBilgisi").getKeyValue(), "", timeOut);
			retSP = WsUtil.handleMersisResponse(response);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return retSP;
	}

	@MksService(serviceName = MksServiceEnum.OI_MERSIS_FIRMA_TEMSILCI_BILGISI_SORGU)
	public SP getMersisFirmaTemsilciBilgisi(SP spIn) throws KSPException {
		String message = "";
		SP reqSP = new SP();
		SP retSP = null;
		String response = "";
		try {
			HttpUtil httpUtil = new HttpUtil();
			reqSP.putAll(spIn);
			reqSP.put("SENDER_MEMBER", KSPConstants.MKK_CODE);

			message = reqSP.fillTemplate(new NotificationTemplateModel().findNotificationTemplateByTemplateCode(mersisFirmaTemsilciBilgisiSorguTemplate));
			int timeOut = Integer
					.parseInt(CacheUtil.getGeneralParamByKeyCode(mersisConnectionTimeOut, "36000").getKeyValue());
			response = httpUtil.postStringMessage(CacheUtil.getGeneralParamByKeyCode(mersisServiceURL, "https://10.74.201.203:9743/MersisService").getKeyValue(), message,
					CacheUtil.getGeneralParamByKeyCode(mersisFirmaTemsilciSoapAction, "http://tempuri.org/IMersis/FirmaTemsilciBilgisi").getKeyValue(), "", timeOut);
			retSP = WsUtil.handleMersisResponse(response);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return retSP;
	}

}