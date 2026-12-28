package tr.com.mkk.ksp.integration;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BIRTH_DATE;

import java.text.ParseException;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.HttpUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.NotificationTemplateModel;
import tr.com.mkk.ksp.integration.util.WsUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 */

@Component(name = MksComponent.WS_Integration)
public class KpsIntegrationProxy {

	private static String mernisSoapURL = "MERNIS_SOAP_URL";
	private static String mernisServiceURL = "MERNIS_QUERY_URL";
	private static String mernisBlueSoapURL = "MERNIS_BLUE_SOAP_URL";
	private static String mernisForeignSoapURL = "MERNIS_FOREIGN_SOAP_URL";
	private static String mernisQueryTemplate = "MERNIS_TEMPLATE";
	private static String mernisForeignQueryTemplate = "MERNIS_FOREIGN_TEMPLATE";
	private static String mernisBlueCardQueryTemplate = "MERNIS_BLUE_CARD_TEMPLATE";
	private static String mernisKpsAdresSorguTemplate = "MERNIS_ADRES_TEMPLATE";
	private static String mernisKpsIlSorguTemplate = "MERNIS_IL_TEMPLATE";
	private static String mernisKpsIlceSorguTemplate = "MERNIS_ILCE_TEMPLATE";
	private static String mernisKpsVatandasDegisenSorguTemplate = "MERNIS_VATANDAS_DEGISEN_TEMPLATE";
	private static String mernisKpsParametreSorguTemplate = "MERNIS_PARAMETRE_TEMPLATE";

	private static String mernisKpsAdresSorguSoapURL = "MERNIS_ADRES_SOAP_URL";
	private static String mernisKpsIlSorguSoapURL = "MERNIS_IL_SOAP_URL";
	private static String mernisKpsIlceSorguSoapURL = "MERNIS_ILCE_SOAP_URL";
	private static String mernisKpsVatandasDegisenSorguSoapURL = "MERNIS_VATANDAS_DEGISEN_SOAP_URL";
	private static String mernisKpsParametreSorguSoapURL = "MERNIS_PARAMETRE_SOAP_URL";

	/**
	 * OI_MERNIS_KPS_QUERY
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.OI_MERNIS_KPS_QUERY)
	public SP mernisQueryDP(SP spIn) throws KSPException {
		String message = "";
		SP reqSP = new SP();
		SP retSP = null;
		try {
			checkBirthDate(spIn, "MERNIS_LIST");
			
			HttpUtil httpUtil = new HttpUtil();
			reqSP.putAll(spIn);
			reqSP.put("SENDER_MEMBER", KSPConstants.MKK_CODE);

			message = reqSP.fillTemplate(new NotificationTemplateModel().findNotificationTemplateByTemplateCode(mernisQueryTemplate));
			MkkLogger.log(MkkLevel.INFO, "Mernis sorgusu : " + CacheUtil.getGeneralParamByKeyCode(mernisServiceURL).getKeyValue()
					+ " adresine bu mesaj yollandi : " + message);
			int timeOut = getDynamicTimeoutForMernis(spIn.getSize("MERNIS_LIST"));
			retSP = httpUtil.postStringMessageGetSP(
					CacheUtil.getGeneralParamByKeyCode(mernisServiceURL, "http://10.10.100.199:9079/KpsService").getKeyValue(), message,
					CacheUtil.getGeneralParamByKeyCode(mernisSoapURL, "http://kps.nvi.gov.tr/2011/01/01/KisiSorgulaTCKimlikNoServis/ListeleCoklu")
							.getKeyValue(),
					"", timeOut);
			WsUtil.checkMernisErrors(retSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return retSP;
	}

	/**
	 * OI_MERNIS_KPS_FOREIGN_QUERY
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.OI_MERNIS_KPS_FOREIGN_QUERY)
	public SP mernisForeignQueryDP(SP spIn) throws KSPException {
		String message = "";
		SP reqSP = new SP();
		SP retSP = null;
		try {
			checkBirthDate(spIn,"MERNIS_LIST");
			HttpUtil httpUtil = new HttpUtil();
			reqSP.putAll(spIn);
			reqSP.put("SENDER_MEMBER", KSPConstants.MKK_CODE);

			message = reqSP.fillTemplate(new NotificationTemplateModel().findNotificationTemplateByTemplateCode(mernisForeignQueryTemplate));
			int timeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.CONNECTION_TIME_OUT_FOR_KPS_INTEGRATION_PROXY, "36000").getKeyValue());
			retSP = httpUtil.postStringMessageGetSP(
					CacheUtil.getGeneralParamByKeyCode(mernisServiceURL, "http://10.10.100.199:9079/KpsService").getKeyValue(), message,
					CacheUtil.getGeneralParamByKeyCode(mernisForeignSoapURL,
							"http://kps.nvi.gov.tr/2011/01/01/YbKisiSorgulaYbKimlikNoServis/ListeleCoklu").getKeyValue(),"", timeOut);
			WsUtil.checkMernisErrors(retSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return retSP;
	}

	/**
	 * OI_BLUE_CARD_KPS_QUERY
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.OI_BLUE_CARD_KPS_QUERY)
	public SP mernisBlueCardQueryDP(SP spIn) throws KSPException {
		String message = "";
		SP reqSP = new SP();
		SP retSP = null;
		try {
			checkBirthDate(spIn,"MERNIS_LIST");
			HttpUtil httpUtil = new HttpUtil();
			reqSP.putAll(spIn);
			reqSP.put("SENDER_MEMBER", KSPConstants.MKK_CODE);

			message = reqSP.fillTemplate(new NotificationTemplateModel().findNotificationTemplateByTemplateCode(mernisBlueCardQueryTemplate));
			int timeOut = Integer
					.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.CONNECTION_TIME_OUT_FOR_KPS_INTEGRATION_PROXY, "36000").getKeyValue());
			retSP = httpUtil.postStringMessageGetSP(
					CacheUtil.getGeneralParamByKeyCode(mernisServiceURL, "http://10.10.100.199:9079/KpsService").getKeyValue(), message,
					CacheUtil.getGeneralParamByKeyCode(mernisBlueSoapURL,
							"http://kps.nvi.gov.tr/2012/11/12/MaviKartSorgulaTCKimlikNoServis/ListeleCoklu").getKeyValue(),
					"", timeOut);
			WsUtil.checkMernisErrors(retSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return retSP;
	}

	@MksService(serviceName = MksServiceEnum.OI_MERNIS_KPS_ADRES_SORGU)
	public SP kpsGetAdres(SP spIn) throws KSPException {
		String message = "";
		SP reqSP = new SP();
		SP retSP = null;
		String response = "";
		try {
			checkBirthDate(spIn,"MERNIS_LIST");
			HttpUtil httpUtil = new HttpUtil();
			reqSP.putAll(spIn);
			reqSP.put("SENDER_MEMBER", KSPConstants.MKK_CODE);

			message = reqSP.fillTemplate(new NotificationTemplateModel().findNotificationTemplateByTemplateCode(mernisKpsAdresSorguTemplate));
			int timeOut = Integer
					.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.CONNECTION_TIME_OUT_FOR_KPS_INTEGRATION_PROXY, "36000").getKeyValue());
			response = httpUtil.postStringMessage(CacheUtil.getGeneralParamByKeyCode(mernisServiceURL, "https://10.74.201.201:9380/KpsService").getKeyValue(), message,
					CacheUtil.getGeneralParamByKeyCode(mernisKpsAdresSorguSoapURL, "http://kps.nvi.gov.tr/2016/10/01/KimlikNoSorgulaAdresServis/Sorgula").getKeyValue(), "", timeOut);

			retSP = WsUtil.handleMernisResponse(response);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return retSP;
	}

	@MksService(serviceName = MksServiceEnum.OI_MERNIS_KPS_IL_SORGU)
	public SP kpsGetIl(SP spIn) throws KSPException {
		String message = "";
		SP reqSP = new SP();
		SP retSP = null;
		String response = "";
		try {
			HttpUtil httpUtil = new HttpUtil();
			reqSP.putAll(spIn);
			reqSP.put("SENDER_MEMBER", KSPConstants.MKK_CODE);

			message = reqSP.fillTemplate(new NotificationTemplateModel().findNotificationTemplateByTemplateCode(mernisKpsIlSorguTemplate));
			int timeOut = Integer
					.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.CONNECTION_TIME_OUT_FOR_KPS_INTEGRATION_PROXY, "36000").getKeyValue());
			response = httpUtil.postStringMessage(CacheUtil.getGeneralParamByKeyCode(mernisServiceURL, "https://10.74.201.201:9380/KpsService").getKeyValue(), message,
					CacheUtil.getGeneralParamByKeyCode(mernisKpsIlSorguSoapURL, "http://kps.nvi.gov.tr/2011/01/01/AksOkuIlServis/Listele").getKeyValue(), "", timeOut);
			retSP = WsUtil.handleMernisResponse(response);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return retSP;
	}

	@MksService(serviceName = MksServiceEnum.OI_MERNIS_KPS_ILCE_SORGU)
	public SP kpsGetIlce(SP spIn) throws KSPException {
		String message = "";
		SP reqSP = new SP();
		SP retSP = null;
		String response = "";
		try {
			HttpUtil httpUtil = new HttpUtil();
			reqSP.putAll(spIn);
			reqSP.put("SENDER_MEMBER", KSPConstants.MKK_CODE);

			message = reqSP.fillTemplate(new NotificationTemplateModel().findNotificationTemplateByTemplateCode(mernisKpsIlceSorguTemplate));
			int timeOut = Integer
					.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.CONNECTION_TIME_OUT_FOR_KPS_INTEGRATION_PROXY, "36000").getKeyValue());
			response = httpUtil.postStringMessage(CacheUtil.getGeneralParamByKeyCode(mernisServiceURL, "https://10.74.201.201:9380/KpsService").getKeyValue(), message,
					CacheUtil.getGeneralParamByKeyCode(mernisKpsIlceSorguSoapURL, "http://kps.nvi.gov.tr/2011/01/01/AksOkuIlceServis/Listele").getKeyValue(), "", timeOut);
			retSP = WsUtil.handleMernisResponse(response);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return retSP;
	}

	@MksService(serviceName = MksServiceEnum.OI_MERNIS_KPS_VATANDAS_DEGISEN_SORGU)
	public SP kpsGetVatandasDegisen(SP spIn) throws KSPException {
		String message = "";
		SP reqSP = new SP();
		SP retSP = null;
		String response = "";
		try {
			HttpUtil httpUtil = new HttpUtil();
			reqSP.putAll(spIn);
			reqSP.put("SENDER_MEMBER", KSPConstants.MKK_CODE);

			message = reqSP.fillTemplate(new NotificationTemplateModel().findNotificationTemplateByTemplateCode(mernisKpsVatandasDegisenSorguTemplate));
			int timeOut = Integer
					.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.CONNECTION_TIME_OUT_FOR_KPS_INTEGRATION_PROXY, "36000").getKeyValue());
			response = httpUtil.postStringMessage(CacheUtil.getGeneralParamByKeyCode(mernisServiceURL, "https://10.74.201.201:9380/KpsService").getKeyValue(), message,
					CacheUtil.getGeneralParamByKeyCode(mernisKpsVatandasDegisenSorguSoapURL, "http://kps.nvi.gov.tr/2011/01/01/VatandasDegisenServis/Sayfala").getKeyValue(), "", timeOut);
			retSP = WsUtil.handleMernisResponse(response);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return retSP;
	}

	@MksService(serviceName = MksServiceEnum.OI_MERNIS_KPS_PARAMETRE_SORGU)
	public SP kpsGetParametre(SP spIn) throws KSPException {
		String message = "";
		SP reqSP = new SP();
		SP retSP = null;
		String response = "";
		try {
			HttpUtil httpUtil = new HttpUtil();
			reqSP.putAll(spIn);
			reqSP.put("SENDER_MEMBER", KSPConstants.MKK_CODE);

			message = reqSP.fillTemplate(new NotificationTemplateModel().findNotificationTemplateByTemplateCode(mernisKpsParametreSorguTemplate));
			int timeOut = Integer
					.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.CONNECTION_TIME_OUT_FOR_KPS_INTEGRATION_PROXY, "36000").getKeyValue());
			response = httpUtil.postStringMessage(CacheUtil.getGeneralParamByKeyCode(mernisServiceURL, "https://10.74.201.201:9380/KpsService").getKeyValue(), message,
					CacheUtil.getGeneralParamByKeyCode(mernisKpsParametreSorguSoapURL, "http://kps.nvi.gov.tr/2011/01/01/ParametreSorgulamaServis/Sorgula").getKeyValue(), "", timeOut);
			retSP = WsUtil.handleMernisResponse(response);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return retSP;
	}
	
	private int getDynamicTimeoutForMernis(int mernisCount) {
		int minTimeOutValue = Integer.parseInt(CacheUtil.getGeneralParamValue(KSPConstants.CONNECTION_TIME_OUT_FOR_KPS_INTEGRATION_PROXY_MIN, "10000"));
		int maxTimeOutValue = Integer.parseInt(CacheUtil.getGeneralParamValue(KSPConstants.CONNECTION_TIME_OUT_FOR_KPS_INTEGRATION_PROXY, "36000"));
		int timeOutValuePerMernis = maxTimeOutValue / 50; // max mernis count:50
		int timeOutValue = mernisCount * timeOutValuePerMernis;
		
		if(timeOutValue < minTimeOutValue)
			timeOutValue = minTimeOutValue;
		
		MkkLogger.log(MkkLevel.INFO, "getDynamicTimeoutForMernis >> mernisCount:" + mernisCount + ", timeOutValue:" + timeOutValue);
		return timeOutValue;
	}
	
	
	private void checkBirthDate(SP spIn, String tableName) throws KSPException {

		try {
			boolean birthDateRequired = Boolean.parseBoolean(CacheUtil
							.getGeneralParamByKeyCode("IS_BIRTH_DATE_REQUIRED_MERNIS_QUERY", "true").getKeyValue());

			if (birthDateRequired) {
				if (StringUtils.isNotBlank(tableName)) {
					for (int i = 0; i < spIn.getSize(tableName); i++) {
						String birthDate = spIn.getAsString(tableName, i, PARAM_KEY_BIRTH_DATE);
						if (birthDate.equals(""))
							throw new KSPException(ErrorConstants.DB059_errorCode,
											"Doğum tarihi bilgisinin gönderimi zorunludur.");
						MKKDateTimeUtil.parseMKKDateFormattedString(birthDate);
					}
				} else
					MKKDateTimeUtil.parseMKKDateFormattedString(spIn.getAsString(PARAM_KEY_BIRTH_DATE));
			}
		} catch (ParseException e) {
			throw new KSPException(ErrorConstants.DB058_errorCode,
							"Doğum tarihi alanı geçerli formatta değildir.  format: yyyyMMdd", e);
		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

}