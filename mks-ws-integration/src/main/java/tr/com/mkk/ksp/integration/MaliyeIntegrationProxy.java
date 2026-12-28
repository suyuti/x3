package tr.com.mkk.ksp.integration;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.ws.rs.core.MediaType;

import org.apache.commons.lang3.StringUtils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;

import tr.com.mkk.ksp.common.HttpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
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
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.integration.model.AdresBilgileri;
import tr.com.mkk.ksp.integration.model.GibRequest;
import tr.com.mkk.ksp.integration.model.MaliyeRestQueryDPResponse;
import tr.com.mkk.ksp.integration.util.WsUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.WS_Integration)
public class MaliyeIntegrationProxy {

	@MksService(serviceName = MksServiceEnum.OI_MALIYE_GIB_QUERY)
	public SP maliyeQueryDP(SP spIn) throws KSPException {

		switch (CacheUtil.getGeneralParamByKeyCode(KSPConstants.OI_MALIYE_GIB_QUERY_FLAG, KSPConstants.SOAP).getKeyValue()) {
		case KSPConstants.SOAP:
			return maliyeQueryDPSoap(spIn);
		case KSPConstants.REST:
			return maliyeQueryDPRest(spIn);
		default:
			return null;
		}
	}
	
	/**
	 * GIB SOAP Servisi
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	private SP maliyeQueryDPSoap(SP spIn) throws KSPException {
		String message = "";
		SP reqSP = new SP();
		SP retSP = new SP();
		
		try {
			HttpUtil httpUtil = new HttpUtil();
			reqSP.putAll(spIn);
			reqSP.put(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE, KSPConstants.MKK_CODE);

			checkTaxNo(spIn);

			message = reqSP.fillTemplate(
					new NotificationTemplateModel().findNotificationTemplateByTemplateCode(KSPConstants.MALIYE_QUERY_TEMPLATE));
			MkkLogger.log(MkkLevel.INFO,
					"Maliye sorgusu : " + CacheUtil.getGeneralParamByKeyCode(KSPConstants.MALIYE_SERVICE_URL).getKeyValue()
							+ " adresine bu mesaj yollandi : " + message);
			int timeOut = Integer
					.parseInt(CacheUtil.getGeneralParamByKeyCode(KSPConstants.MALIYE_CONNECTION_TIME_OUT, "36000").getKeyValue());

			retSP = httpUtil.postStringMessageGetSP(
					CacheUtil.getGeneralParamByKeyCode(KSPConstants.MALIYE_SERVICE_URL, "").getKeyValue(), message,
					CacheUtil.getGeneralParamByKeyCode(KSPConstants.MALIYE_SOAP_URL, "").getKeyValue(), "", timeOut);
			WsUtil.checkMaliyeErrors(retSP);
		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return retSP;
	}

	/**
	 * GIB Rest Servisi
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	private SP maliyeQueryDPRest(SP spIn) throws KSPException {

		StringBuilder outBuilder = null;
		HttpsURLConnection connection = null;
		BufferedReader bufferedReader = null;
		SP retSP = new SP();
		Integer responseCode = null;
		String responseDesc = null;
		
		Boolean flag1 = Boolean.FALSE;
		Boolean flag2 = Boolean.FALSE;
		Boolean flag3 = Boolean.FALSE;
		AdresBilgileri workAddressType2 = new AdresBilgileri();
		int index = 0;
		
		try {
			checkTaxNo(spIn);

			URL url = new URL(null,
					CacheUtil.getGeneralParamByKeyCode(KSPConstants.MALIYE_REST_SERVICE_URL,
							"https://dpothers.mkk.com.tr/api/gib/mukellefiyet/detayGetir").getKeyValue(),
					new sun.net.www.protocol.https.Handler());
			connection = (HttpsURLConnection) url.openConnection();
			connection.setRequestProperty("Content-Type", MediaType.APPLICATION_JSON);
			connection.setConnectTimeout(36000);
			connection.setReadTimeout(36000);
			connection.setRequestMethod(KSPConstants.POST);
			connection.setDoOutput(true);

			GibRequest request = new GibRequest();
			request.setVkn(spIn.getAsString(KSPConstants.MALIYE_TAX_NO));
			request.setKullaniciKodu(KSPConstants.MKK_CODE);

			OutputStream ds = connection.getOutputStream();
			ds.write((new ObjectMapper().writeValueAsString(request)).getBytes(StandardCharsets.UTF_8));
			ds.flush();

			String tlsVersion = CacheUtil.getGeneralParamValue(KSPConstants.GENERAL_PARAM_TLS_VERSION,
					KSPConstants.DEFAULT_TLS_VERSION);
			SSLContext sslContext = SSLContext.getInstance(tlsVersion);
			sslContext.init(null, null, new java.security.SecureRandom());
			connection.setSSLSocketFactory(sslContext.getSocketFactory());

			responseCode = connection.getResponseCode();
			responseDesc = connection.getResponseMessage();
			outBuilder = new StringBuilder();
			
			if (responseCode > 299) {
			    bufferedReader = new BufferedReader(
						new InputStreamReader(connection.getErrorStream(), StandardCharsets.UTF_8));
			} else {
				bufferedReader = new BufferedReader(
						new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));
			}
			
			String line = null;
			while ((line = bufferedReader.readLine()) != null)
				outBuilder.append(line);

			MaliyeRestQueryDPResponse response = new Gson().fromJson(outBuilder.toString(),
					MaliyeRestQueryDPResponse.class);
			
			if (Boolean.FALSE.equals(response.getDurum().getSonuc())) {
				throw new KSPException(ErrorConstants.MS001_errorCode, "Maliye sisteminden hata alındı. Hata : {0}",
						new String[] { responseCode + "-" + response.getDurum().getHataDetayBilgisi() });
			}

			retSP.put(KSPConstants.SIRKET_TURU, Tools.defaultEmptyIfNull(response.getSirketinTuru()));
			retSP.put(KSPConstants.FAAL_TERK_BILGISI, Tools.defaultEmptyIfNull(response.getFaalTerkDurumu()));
			retSP.put(KSPConstants.BABA_ADI, "");
			retSP.put(KSPConstants.ADI, Tools.defaultEmptyIfNull(response.getAd()));
			retSP.put(KSPConstants.SOYADI, response.getSoyad().isEmpty() ? response.getUnvan() : response.getSoyad());
			retSP.put(KSPConstants.ISE_BASLAMA_TARIHI, Tools.defaultEmptyIfNull(response.getIseBaslamaTarihi()));
			retSP.put(KSPConstants.ISI_BIRAKMA_TARIHI, Tools.defaultEmptyIfNull(response.getIsiBirakmaTarihi()));
			retSP.put(KSPConstants.POTANSIYEL_MI, mappingIsPotential(Tools.defaultEmptyIfNull(response.getKimlikPotansiyel())));
			retSP.put(KSPConstants.VD_KODU, Tools.defaultEmptyIfNull(response.getVergiDairesiKodu()));
			retSP.put(KSPConstants.VERGI_NO, Tools.defaultEmptyIfNull(response.getVkn()));
			retSP.put(KSPConstants.VD_ADI, Tools.defaultEmptyIfNull(response.getVergiDairesiAdi()));
			
			for (int i = 0; i < response.getAdresBilgileri().size(); i++) {
				if (Boolean.TRUE.equals(!flag1)
						&& response.getAdresBilgileri().get(i).getAdresTipi().equals(KSPConstants.ADDRESS_TYPE_1)) {

					addAddress(retSP, index, response.getAdresBilgileri().get(i));

					flag1 = Boolean.TRUE;
					index++;
				} else if (Boolean.TRUE.equals(!flag3)
						&& response.getAdresBilgileri().get(i).getAdresTipi().equals(KSPConstants.ADDRESS_TYPE_3)) {

					addAddress(retSP, index, response.getAdresBilgileri().get(i));

					flag3 = Boolean.TRUE;
					index++;
				} else if (Boolean.TRUE.equals(!flag2 && !flag3)
						&& response.getAdresBilgileri().get(i).getAdresTipi().equals(KSPConstants.ADDRESS_TYPE_2)) {
					
					workAddressType2 = response.getAdresBilgileri().get(i);
					flag2 = Boolean.TRUE;
				}
			}

			if (Boolean.FALSE.equals(flag3) && Boolean.TRUE.equals(flag2)) {

				addAddress(retSP, index, workAddressType2);
			}
			
			for (int i = 0; i < response.getNAceFaaliyetKoduVeTanimi().size(); i++) {
				retSP.put(KSPConstants.MESLEK_BILGISI, i, KSPConstants.MESLEK_ADI,
						Tools.defaultEmptyIfNull(response.getNAceFaaliyetKoduVeTanimi().get(i).getFaaliyetAdi()));
				retSP.put(KSPConstants.MESLEK_BILGISI, i, KSPConstants.MESLEK_KODU,
						Tools.defaultEmptyIfNull(response.getNAceFaaliyetKoduVeTanimi().get(i).getFaaliyetKodu()));
			}
		} catch (KSPException ksp) {
			ExceptionHandler.throwException(ksp);
		} catch (Exception e) {
			throw new KSPException(ErrorConstants.MS001_errorCode, "Maliye sisteminden hata alındı. Hata : {0}",
					new String[] { responseCode != null ? responseCode + " - " + responseDesc : e.getClass().getName() });

		} finally {
			try {
				if (bufferedReader != null) {
					bufferedReader.close();
				}
			} catch (Exception ex3) {
				MkkLogger.log(MkkLevel.WARN, null, ex3);
			}

			try {
				if (connection != null)
					connection.disconnect();
			} catch (Exception ex2) {
				MkkLogger.log(MkkLevel.WARN, null, ex2);
			}
		}
		return retSP;
	}
	
	/**
	 * Vergi numarasini kontrol eder. Bos ise hata atar.
	 * @param spIn
	 * @throws KSPException
	 */
	private void checkTaxNo(SP spIn) throws KSPException {
		if (StringUtils.equals(spIn.getAsStringNotFound(KSPConstants.MALIYE_TAX_NO), ""))
			throw new KSPException(ErrorConstants.MS001_errorCode, "Maliye sisteminden hata alındı. Hata : {0}",
					new String[] { "Vergi Numarası(TAX_NO) boş olamaz!" });
	}
	
	/**
	 * AddressType 1 ise H yapar değilse W yapar.
	 * 
	 * @param addressType
	 * @return
	 */
	private String mappingAddressType(String addressType) {
		if (addressType.equals(KSPConstants.ADDRESS_TYPE_1)) {
			return KSPConstants.ADDRESS_TYPE_HOME;
		} else {
			return KSPConstants.ADDRESS_TYPE_WORK;
		}
	}
	
	/**
	 * Potansiyel mi alanı 9 ise true değil ise false döner.
	 * 
	 * @param potential
	 * @return
	 */
	private String mappingIsPotential(String potential) {
		if (potential.equals(KSPConstants.POTENTIAL_TYPE_9)) {
			return Boolean.TRUE.toString();
		} else {
			return Boolean.FALSE.toString();
		}
	}
	
	/**
	 * 
	 * @param retSP
	 * @param index
	 * @param address
	 */
	private void addAddress(SP retSP,int index, AdresBilgileri address) {
		retSP.put(KSPConstants.ADDRESS_LIST, index, KSPConstants.CADDE_SOKAK,
				Tools.defaultEmptyIfNull(address.getCaddeSokak()));
		retSP.put(KSPConstants.ADDRESS_LIST, index, KSPConstants.MAHALLE_SEMT,
				Tools.defaultEmptyIfNull(address.getMahalleSemt()));
		retSP.put(KSPConstants.ADDRESS_LIST, index, KSPConstants.KAPI_NO,
				Tools.defaultEmptyIfNull(address.getDisKapiNo()));
		retSP.put(KSPConstants.ADDRESS_LIST, index, KSPConstants.DAIRE_NO,
				Tools.defaultEmptyIfNull(address.getIcKapiNo()));
		retSP.put(KSPConstants.ADDRESS_LIST, index, KSPConstants.ILCE_ADI,
				Tools.defaultEmptyIfNull(address.getIlceAdi()));
		retSP.put(KSPConstants.ADDRESS_LIST, index, KSPConstants.IL_KODU,
				Tools.defaultEmptyIfNull(address.getIlKodu()));
		retSP.put(KSPConstants.ADDRESS_LIST, index, KSPConstants.ADDRESS_TYPE,
				Tools.defaultEmptyIfNull(mappingAddressType(address.getAdresTipi())));
	}
}