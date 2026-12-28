package tr.com.mkk.ksp.integration;

import java.io.File;
import java.io.IOException;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.HttpUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.integration.util.WsConstants;
import tr.com.mkk.ksp.integration.util.WsUtil;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate.TemplateRendererType;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 */

@Component(name = MksComponent.WS_Integration)
public class KasIntegrationProxy {
	/**
	 * serviceName : KAS_HABER_AL
	 * 
	 * @param spIn
	 * @return
	 * @throws Exception
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.KAS_HABER_AL)
	public SP kasHaberAl(SP spIn) throws Exception {
		String message = "";
		String template = "";
		String msgCode = "";
		String msgDesc = "";
		SP retSP;
		SP reqSP = new SP();
		SP spOut = new SP();

		try {
			reqSP.put("SENDER_REFERENCE", WsUtil.getNewEmktSendRef(WsConstants.EMKT_SENDER_REFERENCE));
			reqSP.put("SENDER_MEMBER", KSPConstants.TCMB_CODE);
			reqSP.put("KATILIMCI_KODU", WsConstants.MKK_CODE_FOR_EMKT);
			reqSP.put("ISTEM_NO", spIn.getAsString("ISTEM_NO"));
			reqSP.put("ISTENEN_MESAJ_SAYISI", spIn.getAsString("ISTENEN_MESAJ_SAYISI"));
			template = CacheUtil.getGeneralParamByKeyCode(WsConstants.KAS_HABER_AL_SOAP_TEMPLATE).getKeyValue();
			message = reqSP.fillTemplate(template, TemplateRendererType.VELOCITY);

			HttpUtil httpUtil = new HttpUtil();
			int timeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(WsConstants.CONNECTION_TIME_OUT_FOR_KAS, "36000").getKeyValue());
			retSP = httpUtil.postStringMessageGetSP(CacheUtil
			        .getGeneralParamByKeyCode(WsConstants.KAS_EMKT_DATAPOWER_INTEGRATION_URL, "http://10.10.100.199:4039/Kas").getKeyValue(),
			        message, WsConstants.SOAP_ACTION_HABER_AL, "", timeOut);
			WsUtil.checkErrors(retSP);

			spOut.put("CEVAP_NO", retSP.getAsString("CEVAP_NO"));
			spOut.put("BEKLENEN_ISTEM_NO", retSP.getAsString("BEKLENEN_ISTEM_NO"));
			spOut.put("BEKLEYEN_MESAJ", retSP.getAsString("BEKLEYEN_MESAJ"));
			spOut.put("SENDER_REFERENCE", retSP.getAsString("SENDER_REFERENCE"));
			spOut.put("CEVAP_ZAMANI", retSP.getAsString("CEVAP_ZAMANI"));
			spOut.put("TRANSACTION_ID", retSP.getAsString("TRANSACTION_ID"));

			for (int i = 0; i < retSP.getSize("KAS_RESPONSE_LIST"); i++) {

				msgDesc = retSP.getAsString("KAS_RESPONSE_LIST", i, "PROCESS_TYPE");

				if (msgDesc.equals(WsConstants.MesajAciklama_HaberGenelAmacliBilgi)) {
					msgCode = WsConstants.MesajKodu_HaberGenelAmacliBilgi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_BildirimGunlukAkisBildirimi)) {
					msgCode = WsConstants.MesajKodu_GunlukAkisBildirimi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_BildirimGunsonuDurumRaporu)) {
					msgCode = WsConstants.MesajKodu_GunSonuKiymetVarlikBildirimi;
				}
				spOut.put("KAS_RESPONSE_LIST", i, "MESAJ_KODU", msgCode);
				spOut.put("KAS_RESPONSE_LIST", i, "HEADER_SP", WsUtil.getHeaderSP(retSP.getAsString("KAS_RESPONSE_LIST", i, "HEADER_SP")));
				spOut.put("KAS_RESPONSE_LIST", i, "BODY_SP", WsUtil.getBodySP(msgCode, retSP.getAsString("KAS_RESPONSE_LIST", i, "BODY_SP"),
						spOut.getAsString("KAS_RESPONSE_LIST", i, "HEADER_SP")));
			}

		}
		catch (Exception e) {
			WsUtil.throwKasError(e);
		}
		return spOut;
	}

	/**
	 * serviceName : KAS_ADUP_HABER_AL
	 * 
	 * @param spIn
	 * @return
	 * @throws Exception
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.KAS_ADUP_HABER_AL)
	public SP kasAdupHaberAl(SP spIn) throws Exception {
		String xmlMsg = "";
		String msgCode = "";
		String msgDesc = "";
		SP retSP;
		SP spOut = new SP();
		File fileAdup = null;

		try {
			String fileName = "ALINAN_" + WsConstants.MKK_CODE_FOR_EMKT
			        + MKKDateTimeUtil.formatAsDateSlash() + WsConstants.ADUP_HABER_AL_FILE_DISTINCTION
			        + WsConstants.FILE_EXTENSION;

			String adupDPParseUrl = CacheUtil
			        .getGeneralParamByKeyCode(WsConstants.KAS_ADUP_DATAPOWER_INTEGRATION_URL, "http://10.10.100.199:4039/Kas").getKeyValue();

			fileAdup = FtpUtil.getUniqueFileFromFTP(FtpParams.FTP_HOST_ADUP_GELEN_URL, fileName, null, false);
			xmlMsg = Base64Util.getBase64Encoder(FileUtil.convertFiletoByteArray(fileAdup));
			int timeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(WsConstants.CONNECTION_TIME_OUT_FOR_KAS, "36000").getKeyValue());
			retSP = new HttpUtil().postStringMessageGetSP(adupDPParseUrl, xmlMsg, "", "", timeOut);
			WsUtil.checkErrors(retSP);

			spOut.put("CEVAP_NO", retSP.getAsString("CEVAP_NO"));
			spOut.put("BEKLENEN_ISTEM_NO", retSP.getAsString("BEKLENEN_ISTEM_NO"));
			spOut.put("BEKLEYEN_MESAJ", retSP.getAsString("BEKLEYEN_MESAJ"));
			spOut.put("SENDER_REFERENCE", retSP.getAsString("SENDER_REFERENCE"));
			spOut.put("CEVAP_ZAMANI", retSP.getAsString("CEVAP_ZAMANI"));
			spOut.put("TRANSACTION_ID", retSP.getAsString("TRANSACTION_ID"));

			for (int i = 0; i < retSP.getSize("KAS_RESPONSE_LIST"); i++) {

				msgDesc = retSP.getAsString("KAS_RESPONSE_LIST", i, "PROCESS_TYPE");

				if (msgDesc.equals(WsConstants.MesajAciklama_HaberGenelAmacliBilgi)) {
					msgCode = WsConstants.MesajKodu_HaberGenelAmacliBilgi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_BildirimGunlukAkisBildirimi)) {
					msgCode = WsConstants.MesajKodu_GunlukAkisBildirimi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_BildirimGunsonuDurumRaporu)) {
					msgCode = WsConstants.MesajKodu_GunSonuKiymetVarlikBildirimi;
				}
				spOut.put("KAS_RESPONSE_LIST", i, "MESAJ_KODU", msgCode);
				spOut.put("KAS_RESPONSE_LIST", i, "HEADER_SP", WsUtil.getHeaderSP(retSP.getAsString("KAS_RESPONSE_LIST", i, "HEADER_SP")));
				spOut.put("KAS_RESPONSE_LIST", i, "BODY_SP", WsUtil.getBodySP(msgCode, retSP.getAsString("KAS_RESPONSE_LIST", i, "BODY_SP"),
						spOut.getAsString("KAS_RESPONSE_LIST", i, "HEADER_SP")));
			}

		}
		catch (Exception e) {
			WsUtil.throwKasError(e);
		}
		finally {
			if (fileAdup != null)
				fileAdup.deleteOnExit();
		}
		return spOut;
	}

	/**
	 * serviceName : KAS_EMKT_AL
	 * 
	 * @param spIn
	 * @return
	 * @throws Exception
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.KAS_EMKT_AL)
	public SP kasEmktAl(SP spIn) throws Exception {
		String message = "";
		String template = "";
		String msgCode = "";
		String msgDesc = "";
		SP retSP;
		SP reqSp = new SP();
		SP spOut = new SP();

		try {
			reqSp.put("SENDER_REFERENCE", WsUtil.getNewEmktSendRef(WsConstants.EMKT_SENDER_REFERENCE));
			reqSp.put("SENDER_MEMBER", KSPConstants.TCMB_CODE);
			reqSp.put("KATILIMCI_KODU", WsConstants.MKK_CODE_FOR_EMKT);
			reqSp.put("ISTEM_NO", spIn.getAsString("ISTEM_NO"));
			reqSp.put("ISTENEN_MESAJ_SAYISI", spIn.getAsString("ISTENEN_MESAJ_SAYISI"));
			template = CacheUtil.getGeneralParamByKeyCode(WsConstants.KAS_EMKT_AL_SOAP_TEMPLATE).getKeyValue();
			message = reqSp.fillTemplate(template, TemplateRendererType.VELOCITY);
			int timeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(WsConstants.CONNECTION_TIME_OUT_FOR_KAS, "36000").getKeyValue());
			HttpUtil httpUtil = new HttpUtil();
			retSP = httpUtil.postStringMessageGetSP(CacheUtil
			        .getGeneralParamByKeyCode(WsConstants.KAS_EMKT_DATAPOWER_INTEGRATION_URL, "http://10.10.100.199:4039/Kas").getKeyValue(),
			        message, WsConstants.SOAP_ACTION_EMKT_AL, "", timeOut);
			WsUtil.checkErrors(retSP);

			spOut.put("CEVAP_NO", retSP.getAsString("CEVAP_NO"));
			spOut.put("BEKLENEN_ISTEM_NO", retSP.getAsString("BEKLENEN_ISTEM_NO"));
			spOut.put("BEKLEYEN_MESAJ", retSP.getAsString("BEKLEYEN_MESAJ"));
			spOut.put("SENDER_REFERENCE", retSP.getAsString("SENDER_REFERENCE"));
			spOut.put("CEVAP_ZAMANI", retSP.getAsString("CEVAP_ZAMANI"));
			spOut.put("TRANSACTION_ID", retSP.getAsString("TRANSACTION_ID"));

			for (int i = 0; i < retSP.getSize("KAS_RESPONSE_LIST"); i++) {

				msgDesc = retSP.getAsString("KAS_RESPONSE_LIST", i, "PROCESS_TYPE");

				if (msgDesc.equals(WsConstants.MesajAciklama_EmktKiymetAktarimIslemi)) {
					msgCode = WsConstants.MesajKodu_EmktKiymetAktarimIslemi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_EmktDogrudanKiymetAlacaklandirmaIslemi)) {
					msgCode = WsConstants.MesajKodu_EmktDogrudanKiymetAlacaklandirmaIslemi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_BildirimEMKTMKKKiymetIslemiBildirimi)) {
					msgCode = WsConstants.MesajKodu_BildirimMKKEmktKiymetIslemiBildirimi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_BildirimEMKTKiymetIslemiBildirimi)) {
					msgCode = WsConstants.MesajKodu_BildirimEmktKiymetIslemiBildirimi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_BildirimEMKTHataIptalRedBildirimi)) {
					msgCode = WsConstants.MesajKodu_BildirimEmktHataIptalRedBildirimi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_BildirimEMKTVeriGuncellendiBildirimi)) {
					msgCode = WsConstants.MesajKodu_BildirimEmktVeriGuncellendiBildirimi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_BildirimEMKTKiymetGeriOdemeBildirimi)) {
					msgCode = WsConstants.MesajKodu_BildirimEmktKiymetGeriOdemeBildirimi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_BildirimEMKTFaizGeriOdemeBildirimi)) {
					msgCode = WsConstants.MesajKodu_BildirimEmktFaizGeriOdemeBildirimi;
				}

				spOut.put("KAS_RESPONSE_LIST", i, "MESAJ_KODU", msgCode);
				spOut.put("KAS_RESPONSE_LIST", i, "HEADER_SP", WsUtil.getHeaderSP(retSP.getAsString("KAS_RESPONSE_LIST", i, "HEADER_SP")));
				spOut.put("KAS_RESPONSE_LIST", i, "BODY_SP", WsUtil.getBodySP(msgCode, retSP.getAsString("KAS_RESPONSE_LIST", i, "BODY_SP"),
						spOut.getAsString("KAS_RESPONSE_LIST", i, "HEADER_SP")));

			}

		}
		catch (Exception e) {
			WsUtil.throwKasError(e);
		}
		return spOut;
	}

	/**
	 * serviceName : KAS_ADUP_EMKT_AL
	 * 
	 * @param spIn
	 * @return
	 * @throws Exception
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.KAS_ADUP_EMKT_AL)
	public SP kasAdupEmktAl(SP spIn) throws Exception {
		String xmlMsg = "";
		String msgCode = "";
		String msgDesc = "";
		SP retSP;
		SP spOut = new SP();
		File fileAdup = null;

		try {
			String fileName = "ALINAN_" + WsConstants.MKK_CODE_FOR_EMKT
			        + MKKDateTimeUtil.formatAsDateSlash() + WsConstants.ADUP_EMKT_AL_FILE_DISTINCTION
			        + WsConstants.FILE_EXTENSION;

			String adupDPParseUrl = CacheUtil.getGeneralParamByKeyCode(WsConstants.KAS_ADUP_DATAPOWER_INTEGRATION_URL, "http://10.10.100.199:4039/Kas").getKeyValue();

			fileAdup = FtpUtil.getUniqueFileFromFTP(FtpParams.FTP_HOST_ADUP_GELEN_URL, fileName, null, false);
			xmlMsg = Base64Util.getBase64Encoder(FileUtil.convertFiletoByteArray(fileAdup));
			int timeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(WsConstants.CONNECTION_TIME_OUT_FOR_KAS, "36000").getKeyValue());
			retSP = new HttpUtil().postStringMessageGetSP(adupDPParseUrl, xmlMsg, "", "", timeOut);
			WsUtil.checkErrors(retSP);

			spOut.put("CEVAP_NO", retSP.getAsString("CEVAP_NO"));
			spOut.put("BEKLENEN_ISTEM_NO", retSP.getAsString("BEKLENEN_ISTEM_NO"));
			spOut.put("BEKLEYEN_MESAJ", retSP.getAsString("BEKLEYEN_MESAJ"));
			spOut.put("SENDER_REFERENCE", retSP.getAsString("SENDER_REFERENCE"));
			spOut.put("CEVAP_ZAMANI", retSP.getAsString("CEVAP_ZAMANI"));
			spOut.put("TRANSACTION_ID", retSP.getAsString("TRANSACTION_ID"));

			for (int i = 0; i < retSP.getSize("KAS_RESPONSE_LIST"); i++) {

				msgDesc = retSP.getAsString("KAS_RESPONSE_LIST", i, "PROCESS_TYPE");

				if (msgDesc.equals(WsConstants.MesajAciklama_EmktKiymetAktarimIslemi)) {
					msgCode = WsConstants.MesajKodu_EmktKiymetAktarimIslemi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_EmktDogrudanKiymetAlacaklandirmaIslemi)) {
					msgCode = WsConstants.MesajKodu_EmktDogrudanKiymetAlacaklandirmaIslemi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_BildirimEMKTMKKKiymetIslemiBildirimi)) {
					msgCode = WsConstants.MesajKodu_BildirimMKKEmktKiymetIslemiBildirimi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_BildirimEMKTKiymetIslemiBildirimi)) {
					msgCode = WsConstants.MesajKodu_BildirimEmktKiymetIslemiBildirimi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_BildirimEMKTHataIptalRedBildirimi)) {
					msgCode = WsConstants.MesajKodu_BildirimEmktHataIptalRedBildirimi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_BildirimEMKTVeriGuncellendiBildirimi)) {
					msgCode = WsConstants.MesajKodu_BildirimEmktVeriGuncellendiBildirimi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_BildirimEMKTKiymetGeriOdemeBildirimi)) {
					msgCode = WsConstants.MesajKodu_BildirimEmktKiymetGeriOdemeBildirimi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_BildirimEMKTFaizGeriOdemeBildirimi)) {
					msgCode = WsConstants.MesajKodu_BildirimEmktFaizGeriOdemeBildirimi;
				}

				spOut.put("KAS_RESPONSE_LIST", i, "MESAJ_KODU", msgCode);
				spOut.put("KAS_RESPONSE_LIST", i, "HEADER_SP", WsUtil.getHeaderSP(retSP.getAsString("KAS_RESPONSE_LIST", i, "HEADER_SP")));
				spOut.put("KAS_RESPONSE_LIST", i, "BODY_SP", WsUtil.getBodySP(msgCode, retSP.getAsString("KAS_RESPONSE_LIST", i, "BODY_SP"),
						spOut.getAsString("KAS_RESPONSE_LIST", i, "HEADER_SP")));

			}

		}
		catch (Exception e) {
			WsUtil.throwKasError(e);
		}
		return spOut;
	}

	/**
	 * serviceName : KAS_EMKT_GONDER_MKK_KIYMET_SATIS
	 * 
	 * @param spIn
	 * @return
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.KAS_EMKT_GONDER_MKK_KIYMET_SATIS)
	public SP kasEmktGonderMkkKiymetSatis(SP spIn) throws KSPException, IOException { // D02
																						// -
																						// Şartlı
																						// Virman
																						// işlemi,
																						// type:emk2
		String message = "";
		String template = "";
		SP retSP;
		SP reqSp = new SP();
		SP spOut = new SP();
		String adupParam = spIn.getAsString("ADUP_PARAM");

		try {
			reqSp.put("SENDER_REFERENCE", WsUtil.getNewEmktSendRef(WsConstants.EMKT_SENDER_REFERENCE));
			reqSp.put("SENDER_MEMBER", KSPConstants.TCMB_CODE);
			reqSp.put("KATILIMCI_KODU", WsConstants.MKK_CODE_FOR_EMKT);
			reqSp.put("SORGU_NUMARASI", spIn.getAsString("SORGU_NUMARASI"));
			reqSp.put("TARIH", spIn.getAsString("TARIH"));
			reqSp.put("GONDEREN_KATILIMCI_KODU", spIn.getAsString("GONDEREN_KATILIMCI_KODU"));
			reqSp.put("GONDEREN_SUBE_KODU", spIn.getAsString("GONDEREN_SUBE_KODU"));
			reqSp.put("ALAN_KATILIMCI_KODU", spIn.getAsString("ALAN_KATILIMCI_KODU"));
			reqSp.put("ALAN_SUBE_KODU", spIn.getAsString("ALAN_SUBE_KODU"));
			reqSp.put("ONCELIK", spIn.getAsString("ONCELIK"));
			reqSp.put("ISLEM_TURU", spIn.getAsString("ISLEM_TURU"));
			reqSp.put("TUTAR", WsUtil.getTersDecimalFormat(spIn.getAsString("TUTAR")));
			reqSp.put("KIYMET_KODU", spIn.getAsString("KIYMET_KODU"));
			reqSp.put("MIKTAR", spIn.getAsString("MIKTAR"));
			reqSp.put("ACIKLAMA", spIn.getAsString("ACIKLAMA"));
			reqSp.put("MKK_KIYMET_SATICISI", spIn.getAsString("MKK_KIYMET_SATICISI"));
			reqSp.put("ALIS_TARIHI", spIn.getAsString("ALIS_TARIHI"));
			reqSp.put("ALICININ_ADI_SOYADI", spIn.getAsString("ALICININ_ADI_SOYADI"));
			reqSp.put("ALIS_BEDELI", WsUtil.getTersDecimalFormat(spIn.getAsString("ALIS_BEDELI")));
			reqSp.put("ALICININ_HESAP_NUMARASI", spIn.getAsString("ALICININ_HESAP_NUMARASI"));
			reqSp.put("MKK_UYE", spIn.getAsString("MKK_UYE"));
			reqSp.put("MKK_SOZLESME_NUMARASI", spIn.getAsString("MKK_SOZLESME_NUMARASI"));
			reqSp.put("MKK_PARCA_NUMARASI", spIn.getAsString("MKK_PARCA_NUMARASI"));
			reqSp.put("MKK_SATICI_REFERANSI", spIn.getAsString("MKK_SATICI_REFERANSI"));
			reqSp.put("MKK_ALICI_REFERANSI", spIn.getAsString("MKK_ALICI_REFERANSI"));
			reqSp.put("MESAJ_SAYISI", WsConstants.KAS_EMKT_GONDER_MESAJ_SAYISI);

			for (int i = 0; i < spIn.getSize("GONDEREN_LIST"); i++) {
				reqSp.put("GONDEREN_LIST", i, "GONDEREN_AD", spIn.getAsString("GONDEREN_LIST", i, "GONDEREN_AD"));
				reqSp.put("GONDEREN_LIST", i, "GONDEREN_KIMLIK_NO", spIn.getAsString("GONDEREN_LIST", i, "GONDEREN_KIMLIK_NO"));
			}

			template = adupParam.equals(WsConstants.ADUP_ACTIVE)
			        ? CacheUtil.getGeneralParamByKeyCode(WsConstants.KAS_EMKT_GONDER_MKK_KIYMET_SATIS_XML_TEMPLATE).getKeyValue()
			        : CacheUtil.getGeneralParamByKeyCode(WsConstants.KAS_EMKT_GONDER_MKK_KIYMET_SATIS_SOAP_TEMPLATE).getKeyValue();
			reqSp.clearXmlCharacterFromValue();
			message = reqSp.fillTemplate(template, TemplateRendererType.VELOCITY);
			message = escapeXmlCharacters(message, ' ');

			if (adupParam.equals(WsConstants.ADUP_ACTIVE)) {
				String fileName = "GONDERILEN_" + WsConstants.MKK_CODE_FOR_EMKT + "_" + new MKKDateTime(true).toDateString() + "_D_"
				        + spIn.getAsString("SORGU_NUMARASI") + WsConstants.FILE_EXTENSION;

				FileUtil.writeTextToFile(fileName, message, null);
				FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_ADUP_GIDEN_URL, fileName);
			}
			else {
				int timeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(WsConstants.CONNECTION_TIME_OUT_FOR_KAS, "36000").getKeyValue());
				HttpUtil httpUtil = new HttpUtil();
				retSP = httpUtil.postStringMessageGetSP(CacheUtil
				        .getGeneralParamByKeyCode(WsConstants.KAS_EMKT_DATAPOWER_INTEGRATION_URL, "http://10.10.100.199:4039/Kas").getKeyValue(),
				        message, WsConstants.SOAP_ACTION_EMKT_GONDER, "", timeOut);
				WsUtil.checkErrors(retSP);

				spOut.put("SONUC_KODU", retSP.getAsString("SONUC_KODU"));
				spOut.put("SONUC_ACIKLAMA", retSP.getAsString("SONUC_ACIKLAMA"));
				spOut.put("SENDER_REFERENCE", retSP.getAsString("SENDER_REFERENCE"));
				spOut.put("CEVAP_ZAMANI", retSP.getAsString("CEVAP_ZAMANI"));
				spOut.put("TRANSACTION_ID", retSP.getAsString("TRANSACTION_ID"));
			}

		}
		catch (Exception e) {
			WsUtil.throwKasError(e);
		}
		return spOut;
	}

	/**
	 * serviceName : KAS_EMKT_GONDER_KIYMET_SATIS_IPTAL_ISLEMI
	 * 
	 * @param spIn
	 * @return
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.KAS_EMKT_GONDER_KIYMET_SATIS_IPTAL_ISLEMI)
	public SP kasEmktGonderKiymetSatisIptalIslemi(SP spIn) throws KSPException, IOException { // D05
		String message = "";
		String template = "";
		SP retSP;
		SP reqSp = new SP();
		SP spOut = new SP();
		String adupParam = spIn.getAsString("ADUP_PARAM");

		try {
			reqSp.put("SENDER_REFERENCE", WsUtil.getNewEmktSendRef(WsConstants.EMKT_SENDER_REFERENCE));
			reqSp.put("SENDER_MEMBER", KSPConstants.TCMB_CODE);
			reqSp.put("KATILIMCI_KODU", WsConstants.MKK_CODE_FOR_EMKT);
			reqSp.put("SORGU_NUMARASI", spIn.getAsString("SORGU_NUMARASI"));
			reqSp.put("TARIH", spIn.getAsString("TARIH"));
			reqSp.put("GONDEREN_KATILIMCI_KODU", spIn.getAsString("GONDEREN_KATILIMCI_KODU"));
			reqSp.put("GONDEREN_SUBE_KODU", spIn.getAsString("GONDEREN_SUBE_KODU"));
			reqSp.put("ALAN_KATILIMCI_KODU", spIn.getAsString("ALAN_KATILIMCI_KODU"));
			reqSp.put("ALAN_SUBE_KODU", spIn.getAsString("ALAN_SUBE_KODU"));
			reqSp.put("ONCELIK", spIn.getAsString("ONCELIK"));
			reqSp.put("ISLEM_TURU", spIn.getAsString("ISLEM_TURU"));
			reqSp.put("SATIS_ISLEM_NUMARASI", spIn.getAsString("SATIS_ISLEM_NUMARASI"));
			reqSp.put("MESAJ_SAYISI", WsConstants.KAS_EMKT_GONDER_MESAJ_SAYISI);

			template = adupParam.equals(WsConstants.ADUP_ACTIVE)
			        ? CacheUtil.getGeneralParamByKeyCode(WsConstants.KAS_EMKT_GONDER_KIYMET_SATIS_IPTAL_ISLEMI_XML_TEMPLATE).getKeyValue()
			        : CacheUtil.getGeneralParamByKeyCode(WsConstants.KAS_EMKT_GONDER_KIYMET_SATIS_IPTAL_ISLEMI_SOAP_TEMPLATE).getKeyValue();
			reqSp.clearXmlCharacterFromValue();
			message = reqSp.fillTemplate(template, TemplateRendererType.VELOCITY);
			message = escapeXmlCharacters(message, ' ');

			if (adupParam.equals(WsConstants.ADUP_ACTIVE)) {
				String fileName = "GONDERILEN_" + WsConstants.MKK_CODE_FOR_EMKT + "_" + new MKKDateTime(true).toDateString() + "_D_"
				        + spIn.getAsString("SORGU_NUMARASI") + WsConstants.FILE_EXTENSION;

				FileUtil.writeTextToFile(fileName, message, null);
				FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_ADUP_GIDEN_URL, fileName);
				
			}
			else {
				int timeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(WsConstants.CONNECTION_TIME_OUT_FOR_KAS, "36000").getKeyValue());
				HttpUtil httpUtil = new HttpUtil();
				retSP = httpUtil.postStringMessageGetSP(CacheUtil
				        .getGeneralParamByKeyCode(WsConstants.KAS_EMKT_DATAPOWER_INTEGRATION_URL, "http://10.10.100.199:4039/Kas").getKeyValue(),
				        message, WsConstants.SOAP_ACTION_EMKT_GONDER, "", timeOut);
				WsUtil.checkErrors(retSP);

				spOut.put("SONUC_KODU", retSP.getAsString("SONUC_KODU"));
				spOut.put("SONUC_ACIKLAMA", retSP.getAsString("SONUC_ACIKLAMA"));
				spOut.put("SENDER_REFERENCE", retSP.getAsString("SENDER_REFERENCE"));
				spOut.put("CEVAP_ZAMANI", retSP.getAsString("CEVAP_ZAMANI"));
				spOut.put("TRANSACTION_ID", retSP.getAsString("TRANSACTION_ID"));
			}

		}
		catch (Exception e) {
			WsUtil.throwKasError(e);
		}
		return spOut;
	}

	/**
	 * serviceName : KAS_EMKT_GONDER_KIYMET_AKTARIM_ISLEMI
	 * 
	 * @param spIn
	 * @return
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.KAS_EMKT_GONDER_KIYMET_AKTARIM_ISLEMI)
	public SP kasEmktGonderKiymetAktarimIslemi(SP spIn) throws KSPException, IOException { // D06
		String message = "";
		String template = "";
		SP retSP;
		SP reqSp = new SP();
		SP spOut = new SP();
		String adupParam = spIn.getAsString("ADUP_PARAM");

		try {
			reqSp.put("SENDER_REFERENCE", WsUtil.getNewEmktSendRef(WsConstants.EMKT_SENDER_REFERENCE));
			reqSp.put("SENDER_MEMBER", KSPConstants.TCMB_CODE);
			reqSp.put("KATILIMCI_KODU", WsConstants.MKK_CODE_FOR_EMKT);
			reqSp.put("SORGU_NUMARASI", spIn.getAsString("SORGU_NUMARASI"));
			reqSp.put("TARIH", spIn.getAsString("TARIH"));
			reqSp.put("GONDEREN_KATILIMCI_KODU", spIn.getAsString("GONDEREN_KATILIMCI_KODU"));
			reqSp.put("GONDEREN_SUBE_KODU", spIn.getAsString("GONDEREN_SUBE_KODU"));
			reqSp.put("ALAN_KATILIMCI_KODU", spIn.getAsString("ALAN_KATILIMCI_KODU"));
			reqSp.put("ALAN_SUBE_KODU", spIn.getAsString("ALAN_SUBE_KODU"));
			reqSp.put("ONCELIK", spIn.getAsString("ONCELIK"));
			reqSp.put("ISLEM_TURU", spIn.getAsString("ISLEM_TURU"));
			reqSp.put("KIYMET_KODU", spIn.getAsString("KIYMET_KODU"));
			reqSp.put("MIKTAR", spIn.getAsString("MIKTAR"));
			reqSp.put("CIKIS_YAPILACAK_DEPO_KODU", spIn.getAsString("CIKIS_YAPILACAK_DEPO_KODU"));
			reqSp.put("GIRIS_YAPILACAK_DEPO_KODU", spIn.getAsString("GIRIS_YAPILACAK_DEPO_KODU"));
			reqSp.put("ACIKLAMA", spIn.existsAndNotEmpty("ACIKLAMA") ? spIn.getAsString("ACIKLAMA") : ""); // optional
			reqSp.put("ALIS_TARIHI", spIn.existsAndNotEmpty("ALIS_TARIHI") ? spIn.getAsString("ALIS_TARIHI") : ""); // optional
			reqSp.put("ALICININ_ADI_SOYADI", spIn.existsAndNotEmpty("ALICININ_ADI_SOYADI") ? spIn.getAsString("ALICININ_ADI_SOYADI") : ""); // optional
			reqSp.put("ALIS_BEDELI", spIn.existsAndNotEmpty("ALIS_BEDELI") ? WsUtil.getTersDecimalFormat(spIn.getAsString("ALIS_BEDELI")) : ""); // optional
			reqSp.put("ALICININ_HESAP_NUMARASI",
					spIn.existsAndNotEmpty("ALICININ_HESAP_NUMARASI") ? spIn.getAsString("ALICININ_HESAP_NUMARASI") : ""); // optional
			reqSp.put("MESAJ_SAYISI", WsConstants.KAS_EMKT_GONDER_MESAJ_SAYISI);

			for (int i = 0; i < spIn.getSize("GONDEREN_LIST"); i++) {
				reqSp.put("GONDEREN_LIST", i, "GONDEREN_AD", spIn.getAsString("GONDEREN_LIST", i, "GONDEREN_AD"));
				reqSp.put("GONDEREN_LIST", i, "GONDEREN_KIMLIK_NO", spIn.getAsString("GONDEREN_LIST", i, "GONDEREN_KIMLIK_NO"));
			}

			template = adupParam.equals(WsConstants.ADUP_ACTIVE)
			        ? CacheUtil.getGeneralParamByKeyCode(WsConstants.KAS_EMKT_GONDER_KIYMET_AKTARIM_ISLEMI_XML_TEMPLATE).getKeyValue()
			        : CacheUtil.getGeneralParamByKeyCode(WsConstants.KAS_EMKT_GONDER_KIYMET_AKTARIM_ISLEMI_SOAP_TEMPLATE).getKeyValue();
			reqSp.clearXmlCharacterFromValue();
			message = reqSp.fillTemplate(template, TemplateRendererType.VELOCITY).replaceAll("%25", "%");
			message = escapeXmlCharacters(message, ' ');

			if (adupParam.equals(WsConstants.ADUP_ACTIVE)) {
				String fileName = "GONDERILEN_" + WsConstants.MKK_CODE_FOR_EMKT + "_" + new MKKDateTime(true).toDateString() + "_D_"
				        + spIn.getAsString("SORGU_NUMARASI") + WsConstants.FILE_EXTENSION;
				
                FileUtil.writeTextToFile(fileName, message, null);
				FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_ADUP_GIDEN_URL, fileName);
				
			}
			else {
				int timeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(WsConstants.CONNECTION_TIME_OUT_FOR_KAS, "36000").getKeyValue());
				HttpUtil httpUtil = new HttpUtil();
				retSP = httpUtil.postStringMessageGetSP(CacheUtil
				        .getGeneralParamByKeyCode(WsConstants.KAS_EMKT_DATAPOWER_INTEGRATION_URL, "http://10.10.100.199:4039/Kas").getKeyValue(),
				        message, WsConstants.SOAP_ACTION_EMKT_GONDER, "", timeOut);
				WsUtil.checkErrors(retSP);

				spOut.put("SONUC_KODU", retSP.getAsString("SONUC_KODU"));
				spOut.put("SONUC_ACIKLAMA", retSP.getAsString("SONUC_ACIKLAMA"));
				spOut.put("SENDER_REFERENCE", retSP.getAsString("SENDER_REFERENCE"));
				spOut.put("CEVAP_ZAMANI", retSP.getAsString("CEVAP_ZAMANI"));
				spOut.put("TRANSACTION_ID", retSP.getAsString("TRANSACTION_ID"));
			}

		}
		catch (Exception e) {
			WsUtil.throwKasError(e);
		}
		return spOut;
	}

	/**
	 * serviceName : KAS_EMKT_KIYMET_BILGI_SORGU
	 * 
	 * @param spIn
	 * @return
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.KAS_EMKT_KIYMET_BILGI_SORGU)
	public SP kasEmktKiymetBilgiSorgu(SP spIn) throws KSPException { // emktSorgu
																		// -
																		// KymBlgSrg
		String message = "";
		String template = "";
		SP retSP;
		SP reqSP = new SP();
		SP outSP = new SP();

		try {
			reqSP.put("SENDER_REFERENCE", WsUtil.getNewEmktSendRef(WsConstants.EMKT_SENDER_REFERENCE));
			reqSP.put("SENDER_MEMBER", KSPConstants.TCMB_CODE);
			reqSP.put("KATILIMCI_KODU", WsConstants.MKK_CODE_FOR_EMKT);
			reqSP.put("KIYMET_KODU", spIn.getAsString("KIYMET_KODU"));
			template = CacheUtil.getGeneralParamByKeyCode(WsConstants.KAS_EMKT_KIYMET_BILGI_SORGU_SOAP_TEMPLATE).getKeyValue();
			message = reqSP.fillTemplate(template, TemplateRendererType.VELOCITY);
			int timeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(WsConstants.CONNECTION_TIME_OUT_FOR_KAS, "36000").getKeyValue());
			HttpUtil httpUtil = new HttpUtil();
			retSP = httpUtil.postStringMessageGetSP(CacheUtil
			        .getGeneralParamByKeyCode(WsConstants.KAS_EMKT_DATAPOWER_INTEGRATION_URL, "http://10.10.100.199:4039/Kas").getKeyValue(),
			        message, WsConstants.SOAP_ACTION_EMKT_SORGU, "", timeOut);
			WsUtil.checkErrors(retSP);
			
			MkkLogger.log(MkkLevel.INFO, "kasEmktKiymetBilgiSorgu: request >> \n" + message + "\n response >> \n" + retSP.convertSPToXml());

			for (int k = 0; k < retSP.getSize("KYMBLG"); k++) {
				outSP.put("KIYMET_BILGI_LIST", k, "KIYMET_KODU", retSP.getAsString("KYMBLG", k, "KYMK"));
				outSP.put("KIYMET_BILGI_LIST", k, "KIYMET_TURU", retSP.getAsString("KYMBLG", k, "KYMTUR"));
				outSP.put("KIYMET_BILGI_LIST", k, "IHRAC_TARIHI", retSP.getAsString("KYMBLG", k, "IHRCTRH"));
				outSP.put("KIYMET_BILGI_LIST", k, "KIYMET_ADI", retSP.getAsString("KYMBLG", k, "KYMAD"));
				outSP.put("KIYMET_BILGI_LIST", k, "VADE_TARIHI", retSP.getAsString("KYMBLG", k, "VDTRH"));
				outSP.put("KIYMET_BILGI_LIST", k, "ITFA_TARIHI", retSP.getAsString("KYMBLG", k, "ITFTRH"));
				outSP.put("KIYMET_BILGI_LIST", k, "PARA_BIRIMI", retSP.getAsString("KYMBLG", k, "PRBRM"));
				outSP.put("KIYMET_BILGI_LIST", k, "GECERSIZLIK_GOSTERGESI", retSP.getAsString("KYMBLG", k, "GCRSIZ"));
				outSP.put("KIYMET_BILGI_LIST", k, "DISPONIBILITEYE_SAYILIRLIK_GOSTERGESI", retSP.getAsString("KYMBLG", k, "DSPNSAYGST"));
				outSP.put("KIYMET_BILGI_LIST", k, "SATILAMAZLIK_GOSTERGESI", retSP.getAsString("KYMBLG", k, "STLMZGST"));
				outSP.put("KIYMET_BILGI_LIST", k, "VERGI_ORANI", WsUtil.getDecimalFormat(retSP.getAsString("KYMBLG", k, "VRGOR")));
				outSP.put("KIYMET_BILGI_LIST", k, "KUPON_SAYISI", WsUtil.getDecimalFormat(retSP.getAsString("KYMBLG", k, "KPNSAY")));
				outSP.put("KIYMET_BILGI_LIST", k, "KUPON_SIKLIGI", retSP.getAsString("KYMBLG", k, "KPNSKLK"));
				outSP.put("KIYMET_BILGI_LIST", k, "FAIZ_ORANI_TURU", retSP.getAsString("KYMBLG", k, "FZORTUR"));
				outSP.put("KIYMET_BILGI_LIST", k, "FAIZ_ORANI_DEGISMEZI", retSP.getAsString("KYMBLG", k, "FZORDGMZ"));
				outSP.put("KIYMET_BILGI_LIST", k, "FIYATLANDIRMA_TABANI", WsUtil.getDecimalFormat(retSP.getAsString("KYMBLG", k, "FYTTBN")));
				outSP.put("KIYMET_BILGI_LIST", k, "ACIKLAMA", retSP.getAsString("KYMBLG", k, "ACKLM"));
			}
			outSP.put("SENDER_REFERENCE", retSP.getAsString("SENDER_REFERENCE"));
			outSP.put("TRANSACTION_ID", retSP.getAsString("TRANSACTION_ID"));
			outSP.put("MESAJ_KODU", WsConstants.MesajKodu_KiymetBilgisiSorgusu);

		}
		catch (Exception e) {
			WsUtil.throwKasError(e);
		}
		return outSP;
	}

	/**
	 * serviceName : KAS_EMKT_KUPON_BILGI_SORGU
	 * 
	 * @param spIn
	 * @return
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.KAS_EMKT_KUPON_BILGI_SORGU)
	public SP kasEmktKuponBilgiSorgu(SP spIn) throws KSPException { // emktSorgu
																	// -
																	// KpnBlgSrg
		String message = "";
		String template = "";
		SP retSP;
		SP reqSP = new SP();
		SP outSP = new SP();

		try {
			reqSP.put("SENDER_REFERENCE", WsUtil.getNewEmktSendRef(WsConstants.EMKT_SENDER_REFERENCE));
			reqSP.put("SENDER_MEMBER", KSPConstants.TCMB_CODE);
			reqSP.put("KATILIMCI_KODU", WsConstants.MKK_CODE_FOR_EMKT);
			reqSP.put("KIYMET_KODU", spIn.getAsString("KIYMET_KODU"));
			template = CacheUtil.getGeneralParamByKeyCode(WsConstants.KAS_EMKT_KUPON_BILGI_SORGU_SOAP_TEMPLATE).getKeyValue();
			message = reqSP.fillTemplate(template, TemplateRendererType.VELOCITY);
			int timeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(WsConstants.CONNECTION_TIME_OUT_FOR_KAS, "36000").getKeyValue());
			HttpUtil httpUtil = new HttpUtil();
			retSP = httpUtil.postStringMessageGetSP(CacheUtil
			        .getGeneralParamByKeyCode(WsConstants.KAS_EMKT_DATAPOWER_INTEGRATION_URL, "http://10.10.100.199:4039/Kas").getKeyValue(),
			        message, WsConstants.SOAP_ACTION_EMKT_SORGU, "", timeOut);
			WsUtil.checkErrors(retSP);

			for (int k = 0; k < retSP.getSize("KPNBLG"); k++) {
				outSP.put("KUPON_BILGI_LIST", k, "KIYMET_KODU", retSP.getAsString("KPNBLG", k, "KYMK"));
				outSP.put("KUPON_BILGI_LIST", k, "FAIZ_ODEME_TARIHI", retSP.getAsString("KPNBLG", k, "FZODMTRH"));
				outSP.put("KUPON_BILGI_LIST", k, "BILDIRILDI_GOSTERGESI", retSP.getAsString("KPNBLG", k, "BLDRGST"));
				outSP.put("KUPON_BILGI_LIST", k, "FAIZ_ORANI", WsUtil.getDecimalFormat(retSP.getAsString("KPNBLG", k, "FZOR")));
			}
			outSP.put("SENDER_REFERENCE", retSP.getAsString("SENDER_REFERENCE"));
			outSP.put("TRANSACTION_ID", retSP.getAsString("TRANSACTION_ID"));
			outSP.put("MESAJ_KODU", WsConstants.MesajKodu_KuponBilgisiSorgusu);

		}
		catch (Exception e) {
			WsUtil.throwKasError(e);
		}
		return outSP;
	}

	/**
	 * serviceName : KAS_EMKT_KIYMET_RESMIFIYAT_BILGI_SORGU
	 * 
	 * @param spIn
	 * @return
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.KAS_EMKT_KIYMET_RESMIFIYAT_BILGI_SORGU)
	public SP kasEmktKiymetResmiFiyatBilgiSorgu(SP spIn) throws KSPException { // emktSorgu
																				// -
																				// KymRsmFytBlgSrg
		String message = "";
		String template = "";
		SP retSP;
		SP reqSP = new SP();
		SP outSP = new SP();

		try {
			reqSP.put("SENDER_REFERENCE", WsUtil.getNewEmktSendRef(WsConstants.EMKT_SENDER_REFERENCE));
			reqSP.put("SENDER_MEMBER", KSPConstants.TCMB_CODE);
			reqSP.put("KATILIMCI_KODU", WsConstants.MKK_CODE_FOR_EMKT);
			reqSP.put("KIYMET_KODU", spIn.getAsString("KIYMET_KODU"));
			template = CacheUtil.getGeneralParamByKeyCode(WsConstants.KAS_EMKT_KIYMET_RESMIFIYAT_BILGI_SORGU_SOAP_TEMPLATE).getKeyValue();
			message = reqSP.fillTemplate(template, TemplateRendererType.VELOCITY);
			int timeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(WsConstants.CONNECTION_TIME_OUT_FOR_KAS, "36000").getKeyValue());
			HttpUtil httpUtil = new HttpUtil();
			retSP = httpUtil.postStringMessageGetSP(CacheUtil
			        .getGeneralParamByKeyCode(WsConstants.KAS_EMKT_DATAPOWER_INTEGRATION_URL, "http://10.10.100.199:4039/Kas").getKeyValue(),
			        message, WsConstants.SOAP_ACTION_EMKT_SORGU, "", timeOut);
			WsUtil.checkErrors(retSP);

			for (int k = 0; k < retSP.getSize("FYTBLG"); k++) {
				outSP.put("FIYAT_BILGI_LIST", k, "KIYMET_KODU", retSP.getAsString("FYTBLG", k, "KYMK"));
				outSP.put("FIYAT_BILGI_LIST", k, "RESMI_GAZETE_FIYATI", WsUtil.getDecimalFormat(retSP.getAsString("FYTBLG", k, "RSMGZTFYT")));
				outSP.put("FIYAT_BILGI_LIST", k, "FIYAT_TARIHI", retSP.getAsString("FYTBLG", k, "FYTTRH"));
			}
			outSP.put("SENDER_REFERENCE", retSP.getAsString("SENDER_REFERENCE"));
			outSP.put("TRANSACTION_ID", retSP.getAsString("TRANSACTION_ID"));
			outSP.put("MESAJ_KODU", WsConstants.MesajKodu_KiymetResmiFiyatBilgisiSorgusu);

		}
		catch (Exception e) {
			WsUtil.throwKasError(e);
		}
		return outSP;
	}

	/**
	 * serviceName : KAS_EMKT_KIYMET_VARILIK_BILGI_SORGU
	 * 
	 * @param spIn
	 * @return
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.KAS_EMKT_KIYMET_VARILIK_BILGI_SORGU)
	public SP kasEmktKiymetVarlikBilgiSorgu(SP spIn) throws KSPException { // emktSorgu
																			// -
																			// KymVarBlgSrg
		String message = "";
		String template = "";
		SP retSP;
		SP reqSP = new SP();
		SP outSP = new SP();

		try {
			reqSP.put("SENDER_REFERENCE", WsUtil.getNewEmktSendRef(WsConstants.EMKT_SENDER_REFERENCE));
			reqSP.put("SENDER_MEMBER", KSPConstants.TCMB_CODE);
			reqSP.put("KATILIMCI_KODU", WsConstants.MKK_CODE_FOR_EMKT);
			reqSP.put("KIYMET_KODU", spIn.getAsString("KIYMET_KODU"));
			template = CacheUtil.getGeneralParamByKeyCode(WsConstants.KAS_EMKT_KIYMET_VARLIK_BILGI_SORGU_SOAP_TEMPLATE).getKeyValue();
			message = reqSP.fillTemplate(template, TemplateRendererType.VELOCITY);
			int timeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(WsConstants.CONNECTION_TIME_OUT_FOR_KAS, "36000").getKeyValue());
			HttpUtil httpUtil = new HttpUtil();
			retSP = httpUtil.postStringMessageGetSP(CacheUtil
			        .getGeneralParamByKeyCode(WsConstants.KAS_EMKT_DATAPOWER_INTEGRATION_URL, "http://10.10.100.199:4039/Kas").getKeyValue(),
			        message, WsConstants.SOAP_ACTION_EMKT_SORGU, "", timeOut);
			WsUtil.checkErrors(retSP);

			for (int k = 0; k < retSP.getSize("KYMVARBLG"); k++) {
				outSP.put("KIYMET_VARLIK_BILGI_LIST", k, "DEPO_KODU", retSP.getAsString("KYMVARBLG", k, "DPK"));
				outSP.put("KIYMET_VARLIK_BILGI_LIST", k, "KIYMET_KODU", retSP.getAsString("KYMVARBLG", k, "KYMK"));
				outSP.put("KIYMET_VARLIK_BILGI_LIST", k, "GUNBASI_MIKTARI", WsUtil.getDecimalFormat(retSP.getAsString("KYMVARBLG", k, "GNBMKTR")));
				outSP.put("KIYMET_VARLIK_BILGI_LIST", k, "ALACAKLANDIRILAN_MIKTAR",
						WsUtil.getDecimalFormat(retSP.getAsString("KYMVARBLG", k, "ALACMKTR")));
				outSP.put("KIYMET_VARLIK_BILGI_LIST", k, "BORCLANDIRILAN_MIKTAR",
						WsUtil.getDecimalFormat(retSP.getAsString("KYMVARBLG", k, "BORCMKTR")));
				outSP.put("KIYMET_VARLIK_BILGI_LIST", k, "DONDURULMUS_MIKTAR", WsUtil.getDecimalFormat(retSP.getAsString("KYMVARBLG", k, "DNMKTR")));
				outSP.put("KIYMET_VARLIK_BILGI_LIST", k, "KALAN_MIKTAR", WsUtil.getDecimalFormat(retSP.getAsString("KYMVARBLG", k, "KLNMKTR")));
			}
			outSP.put("KATILIMCI_KODU", retSP.getAsString("KATILIMCI_KODU"));
			outSP.put("SENDER_REFERENCE", retSP.getAsString("SENDER_REFERENCE"));
			outSP.put("TRANSACTION_ID", retSP.getAsString("TRANSACTION_ID"));
			outSP.put("MESAJ_KODU", WsConstants.MesajKodu_KiymetResmiFiyatBilgisiSorgusu);

		}
		catch (Exception e) {
			WsUtil.throwKasError(e);
		}
		return outSP;
	}

	/**
	 * serviceName : KAS_EMKT_GONDERILEN_KIYMET_ISLEMLERI_BILGI_SORGU
	 * 
	 * @param spIn
	 * @return
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.KAS_EMKT_GONDERILEN_KIYMET_ISLEMLERI_BILGI_SORGU)
	public SP kasEmktGonderilenKiymetIslemleriBilgiSorgu(SP spIn) throws KSPException { // emktSorgu
																						// -
																						// GonKymIslSrg
		String message = "";
		String template = "";
		SP retSP;
		SP reqSP = new SP();
		SP outSP = new SP();

		try {
			reqSP.put("SENDER_REFERENCE", WsUtil.getNewEmktSendRef(WsConstants.EMKT_SENDER_REFERENCE));
			reqSP.put("SENDER_MEMBER", KSPConstants.TCMB_CODE);
			reqSP.put("KATILIMCI_KODU", WsConstants.MKK_CODE_FOR_EMKT);
			reqSP.put("ISLEM_TURU", spIn.getAsString("ISLEM_TURU"));
			template = CacheUtil.getGeneralParamByKeyCode(WsConstants.KAS_EMKT_GONDERILEN_KIYMET_ISLEM_BILGI_SORGU_SOAP_TEMPLATE).getKeyValue();
			message = reqSP.fillTemplate(template, TemplateRendererType.VELOCITY);
			int timeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(WsConstants.CONNECTION_TIME_OUT_FOR_KAS, "36000").getKeyValue());
			HttpUtil httpUtil = new HttpUtil();
			retSP = httpUtil.postStringMessageGetSP(CacheUtil
			        .getGeneralParamByKeyCode(WsConstants.KAS_EMKT_DATAPOWER_INTEGRATION_URL, "http://10.10.100.199:4039/Kas").getKeyValue(),
			        message, WsConstants.SOAP_ACTION_EMKT_SORGU, "", timeOut);
			WsUtil.checkErrors(retSP);

			for (int k = 0; k < retSP.getSize("GONKYMISLBLG"); k++) {
				outSP.put("GONDERILEN_KIYMET_ISLEM_BILGI_LIST", k, "SORGU_NUMARASI", retSP.getAsString("GONKYMISLBLG", k, "SN"));
				outSP.put("GONDERILEN_KIYMET_ISLEM_BILGI_LIST", k, "ISLEM_TURU", retSP.getAsString("GONKYMISLBLG", k, "ISLTUR"));
				outSP.put("GONDERILEN_KIYMET_ISLEM_BILGI_LIST", k, "ISLEM_DURUMU", retSP.getAsString("GONKYMISLBLG", k, "ISLDRM"));
				outSP.put("GONDERILEN_KIYMET_ISLEM_BILGI_LIST", k, "SATIS_TURU", retSP.getAsString("GONKYMISLBLG", k, "STSTUR"));
				outSP.put("GONDERILEN_KIYMET_ISLEM_BILGI_LIST", k, "GONDEREN_SUBE_KODU", retSP.getAsString("GONKYMISLBLG", k, "GONSK"));
				outSP.put("GONDERILEN_KIYMET_ISLEM_BILGI_LIST", k, "ALAN_KATILIMCI_KODU", retSP.getAsString("GONKYMISLBLG", k, "ALKK"));
				outSP.put("GONDERILEN_KIYMET_ISLEM_BILGI_LIST", k, "ALAN_SUBE_KODU", retSP.getAsString("GONKYMISLBLG", k, "ALSK"));
				outSP.put("GONDERILEN_KIYMET_ISLEM_BILGI_LIST", k, "KIYMET_KODU", retSP.getAsString("GONKYMISLBLG", k, "KYMK"));
				outSP.put("GONDERILEN_KIYMET_ISLEM_BILGI_LIST", k, "MIKTAR", WsUtil.getDecimalFormat(retSP.getAsString("GONKYMISLBLG", k, "MKTR")));
				outSP.put("GONDERILEN_KIYMET_ISLEM_BILGI_LIST", k, "GERCEKLESMIS_MIKTAR",
						WsUtil.getDecimalFormat(retSP.getAsString("GONKYMISLBLG", k, "GRCKLMMKTR")));
			}
			outSP.put("SENDER_REFERENCE", retSP.getAsString("SENDER_REFERENCE"));
			outSP.put("TRANSACTION_ID", retSP.getAsString("TRANSACTION_ID"));
			outSP.put("MESAJ_KODU", WsConstants.MesajKodu_KiymetResmiFiyatBilgisiSorgusu);

		}
		catch (Exception e) {
			WsUtil.throwKasError(e);
		}
		return outSP;
	}

	/**
	 * serviceName : KAS_EMKT_MESAJ_SORGU
	 * 
	 * @param spIn
	 * @return
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.KAS_EMKT_MESAJ_SORGU)
	public SP kasEmktMesajSorgu(SP spIn) throws KSPException {
		String message = "";
		String template = "";
		SP retSP;
		SP reqSP = new SP();
		SP outSP = new SP();

		try {
			reqSP.put("SENDER_REFERENCE", WsUtil.getNewEmktSendRef(WsConstants.EMKT_SENDER_REFERENCE));
			reqSP.put("SENDER_MEMBER", KSPConstants.TCMB_CODE);
			reqSP.put("KATILIMCI_KODU", WsConstants.MKK_CODE_FOR_EMKT);

			for (int k = 0; k < spIn.getSize("SORGU_LIST"); k++) {
				reqSP.put("SORU_LIST", k, "SORGU_NUMARASI", spIn.getAsString("SORU_LIST", k, "SORGU_NUMARASI"));
			}
			template = CacheUtil.getGeneralParamByKeyCode(WsConstants.KAS_EMKT_MESAJ_SORGU_SOAP_TEMPLATE).getKeyValue();
			message = reqSP.fillTemplate(template, TemplateRendererType.VELOCITY);
			int timeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(WsConstants.CONNECTION_TIME_OUT_FOR_KAS, "36000").getKeyValue());
			HttpUtil httpUtil = new HttpUtil();
			retSP = httpUtil.postStringMessageGetSP(CacheUtil
			        .getGeneralParamByKeyCode(WsConstants.KAS_EMKT_DATAPOWER_INTEGRATION_URL, "http://10.10.100.199:4039/Kas").getKeyValue(),
			        message, WsConstants.SOAP_ACTION_EMKT_MESAJ_SORGU, "", timeOut);
			WsUtil.checkErrors(retSP);

			for (int k = 0; k < retSP.getSize("MESSAGE_LIST"); k++) {
				outSP.put("MESSAGE_LIST", k, "SORGU_NUMARASI", retSP.getAsString("MESSAGE_LIST", k, "SN"));
				outSP.put("MESSAGE_LIST", k, "GIRIS_ZAMANI", retSP.getAsString("MESSAGE_LIST", k, "GIRZM"));
				outSP.put("MESSAGE_LIST", k, "ISLEM_ZAMANI", retSP.getAsString("MESSAGE_LIST", k, "ISLZM"));
				outSP.put("MESSAGE_LIST", k, "GONDERIM_ZAMANI", retSP.getAsString("MESSAGE_LIST", k, "GONZM"));
				outSP.put("MESSAGE_LIST", k, "MESAJ_DURUM", retSP.getAsString("MESSAGE_LIST", k, "MSJDRM"));
			}
			outSP.put("SENDER_REFERENCE", retSP.getAsString("SENDER_REFERENCE"));
			outSP.put("TRANSACTION_ID", retSP.getAsString("TRANSACTION_ID"));

		}
		catch (Exception e) {
			WsUtil.throwKasError(e);
		}
		return outSP;
	}

	/**
	 * serviceName : KAS_EMKT_MKK_BILDIRIM
	 * 
	 * @param spIn
	 * @return
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.KAS_EMKT_MKK_BILDIRIM)
	public SP kasEmktMKKBildirim(SP spIn) throws KSPException { // IK56 - M05
		String message = "";
		String template = "";
		SP retSP;
		SP reqSP = new SP();
		SP outSP = new SP();
		String adupParam = spIn.getAsString("ADUP_PARAM");

		try {
			reqSP.put("SENDER_REFERENCE", WsUtil.getNewEmktSendRef(WsConstants.EMKT_SENDER_REFERENCE));
			reqSP.put("SENDER_MEMBER", KSPConstants.TCMB_CODE);
			reqSP.put("KATILIMCI_KODU", WsConstants.MKK_CODE_FOR_EMKT);

			for (int k = 0; k < spIn.getSize("ITFA_BILGI_LIST"); k++) {
				reqSP.put("ITFA_BILGI_LIST", k, "KIYMET_KODU", spIn.getAsString("ITFA_BILGI_LIST", k, "KIYMET_KODU"));
				reqSP.put("ITFA_BILGI_LIST", k, "KATILIMCI_KODU", spIn.getAsString("ITFA_BILGI_LIST", k, "KATILIMCI_KODU"));
				reqSP.put("ITFA_BILGI_LIST", k, "TARIH", spIn.getAsString("ITFA_BILGI_LIST", k, "TARIH"));
				reqSP.put("ITFA_BILGI_LIST", k, "BILDIRIM_TURU", spIn.getAsString("ITFA_BILGI_LIST", k, "BILDIRIM_TURU"));
				reqSP.put("ITFA_BILGI_LIST", k, "VADE_TARIHI", spIn.getAsString("ITFA_BILGI_LIST", k, "VADE_TARIHI"));
				reqSP.put("ITFA_BILGI_LIST", k, "SUBE_KODU", spIn.getAsString("ITFA_BILGI_LIST", k, "SUBE_KODU"));
				reqSP.put("ITFA_BILGI_LIST", k, "HESAP_NUMARASI", spIn.existsAndNotEmpty("ITFA_BILGI_LIST", k, "HESAP_NUMARASI")
						? spIn.getAsString("ITFA_BILGI_LIST", k, "HESAP_NUMARASI")
						: "");
				reqSP.put("ITFA_BILGI_LIST", k, "MIKTAR", WsUtil.getDecimalFormat(spIn.getAsString("ITFA_BILGI_LIST", k, "MIKTAR")));
			}
			template = adupParam.equals(WsConstants.ADUP_ACTIVE)
			        ? CacheUtil.getGeneralParamByKeyCode(WsConstants.KAS_EMKT_MKK_BILDIRIM_XML_TEMPLATE).getKeyValue()
			        : CacheUtil.getGeneralParamByKeyCode(WsConstants.KAS_EMKT_MKK_BILDIRIM_SOAP_TEMPLATE).getKeyValue();
			reqSP.clearXmlCharacterFromValue();
			message = reqSP.fillTemplate(template, TemplateRendererType.VELOCITY);
			message = escapeXmlCharacters(message, ' ');

			if (adupParam.equals(WsConstants.ADUP_ACTIVE)) {
				String fileName = spIn.getAsString("SORGU_NUMARASI") + "_" + new MKKDateTime(true).toDateString() + WsConstants.FILE_EXTENSION;
				
				FileUtil.writeTextToFile(fileName, message, null);
				FtpUtil.copyTempFileToFTP(FtpParams.FTP_HOST_ADUP_GIDEN_URL, fileName);

			}
			else {
				int timeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(WsConstants.CONNECTION_TIME_OUT_FOR_KAS, "36000").getKeyValue());
				HttpUtil httpUtil = new HttpUtil();
				retSP = httpUtil.postStringMessageGetSP(CacheUtil
				        .getGeneralParamByKeyCode(WsConstants.KAS_EMKT_DATAPOWER_INTEGRATION_URL, "http://10.10.100.199:4039/Kas").getKeyValue(),
				        message, WsConstants.SOAP_ACTION_EMKT_MKK_BILDIRIM, "", timeOut);
				WsUtil.checkErrors(retSP);

				outSP.put("SONUC_KODU", retSP.getAsString("SONUC_KODU"));
				outSP.put("SONUC_ACIKLAMA", retSP.getAsString("SONUC_ACIKLAMA"));
			}

		}
		catch (Exception e) {
			WsUtil.throwKasError(e);
		}
		return outSP;
	}

	/**
	 * serviceName : KAS_MUTABAKAT_RAPOR_FILE_AL
	 * 
	 * @param spIn
	 * @return
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.KAS_MUTABAKAT_RAPOR_FILE_AL)
	public SP kasMutabakatRaporFileAl(SP spIn) throws KSPException {
		String message = "";
		String template = "";
		SP retSP;
		SP reqSP = new SP();
		SP spOut = new SP();

		try {
			reqSP.put("SENDER_REFERENCE", WsUtil.getNewEmktSendRef(WsConstants.EMKT_SENDER_REFERENCE));
			reqSP.put("SENDER_MEMBER", KSPConstants.TCMB_CODE);
			reqSP.put("KATILIMCI_KODU", WsConstants.MKK_CODE_FOR_EMKT);
			reqSP.put("RAPOR_URL", spIn.existsAndNotEmpty("RAPOR_URL") ? spIn.getAsString("RAPOR_URL") : "");
			template = CacheUtil.getGeneralParamByKeyCode(WsConstants.KAS_RAPOR_AL_SOAP_TEMPLATE).getKeyValue();
			message = reqSP.fillTemplate(template, TemplateRendererType.VELOCITY);
			int timeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(WsConstants.CONNECTION_TIME_OUT_FOR_KAS, "36000").getKeyValue());
			HttpUtil httpUtil = new HttpUtil();
			retSP = httpUtil.postStringMessageGetSP(
			        CacheUtil.getGeneralParamByKeyCode(WsConstants.RAPORAL_DATAPOWER_INTEGRATION_URL, "http://10.10.100.199:4039/Kas").getKeyValue(),
			        message, WsConstants.SOAP_ACTION_RAPOR_AL, "", timeOut);
			
			MkkLogger.log(MkkLevel.INFO, "KAS_MUTABAKAT_RAPOR_FILE_AL: request: [" + message + "], response: [" + retSP.exposeAsXML() + "]");
			WsUtil.checkErrors(retSP);

			spOut.put("FILE_DATA", retSP.getAsString("FILE_DATA"));
			spOut.put("TRANSACTION_ID", retSP.getAsString("TRANSACTION_ID"));

		}
		catch (Exception e) {
			WsUtil.throwKasError(e);
		}
		return spOut;
	}

	/**
	 * serviceName : KAS_MUTABAKAT_RAPOR_AL
	 * 
	 * @param spIn
	 * @return
	 * @throws Throwable
	 */
	@MksService(serviceName = MksServiceEnum.KAS_MUTABAKAT_RAPOR_AL)
	public SP kasMutabakatRaporAl(SP spIn) throws KSPException {
		String xmlMsg = "";
		String msgCode = "";
		String msgDesc = "";
		SP retSP;
		SP spOut = new SP();
		File fileAdup = null;

		try {
			String fileName = "RAPOR_" + spIn.getAsString("MUTABAKAT_RAPOR_TARIH") + WsConstants.FILE_EXTENSION;
			String adupDPParseUrl = CacheUtil.getGeneralParamByKeyCode(WsConstants.KAS_MUTABAKATRAPOR_DATAPOWER_INTEGRATION_URL,
					"http://dptest.mkk.com.tr:4029/MutabakatRapor").getKeyValue();

			fileAdup = FtpUtil.getUniqueFileFromFTP(FtpParams.FTP_HOST_ADUP_GELEN_URL, fileName, null, false);
			xmlMsg = new String(FileUtil.convertFiletoByteArray(fileAdup), KSPConstants.ENCODING_UTF8);
			int timeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(WsConstants.CONNECTION_TIME_OUT_FOR_KAS, "36000").getKeyValue());
			retSP = new HttpUtil().postStringMessageGetSP(adupDPParseUrl, xmlMsg, "", "", timeOut);
			WsUtil.checkErrors(retSP);

			spOut.put("SENDER_REFERENCE", retSP.getAsString("SENDER_REFERENCE"));
			spOut.put("CEVAP_ZAMANI", retSP.getAsString("CEVAP_ZAMANI"));
			spOut.put("TRANSACTION_ID", retSP.getAsString("TRANSACTION_ID"));

			for (int i = 0; i < retSP.getSize("KAS_RESPONSE_LIST"); i++) {

				msgDesc = retSP.getAsString("KAS_RESPONSE_LIST", i, "PROCESS_TYPE");

				if (msgDesc.equals(WsConstants.MesajAciklama_HaberGenelAmacliBilgi)) {
					msgCode = WsConstants.MesajKodu_HaberGenelAmacliBilgi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_BildirimGunlukAkisBildirimi)) {
					msgCode = WsConstants.MesajKodu_GunlukAkisBildirimi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_BildirimGunsonuDurumRaporu)) {
					msgCode = WsConstants.MesajKodu_GunSonuKiymetVarlikBildirimi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_EmktKiymetAktarimIslemi)) {
					msgCode = WsConstants.MesajKodu_EmktKiymetAktarimIslemi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_EmktDogrudanKiymetAlacaklandirmaIslemi)) {
					msgCode = WsConstants.MesajKodu_EmktDogrudanKiymetAlacaklandirmaIslemi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_BildirimEMKTMKKKiymetIslemiBildirimi)) {
					msgCode = WsConstants.MesajKodu_BildirimMKKEmktKiymetIslemiBildirimi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_BildirimEMKTKiymetIslemiBildirimi)) {
					msgCode = WsConstants.MesajKodu_BildirimEmktKiymetIslemiBildirimi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_BildirimEMKTHataIptalRedBildirimi)) {
					msgCode = WsConstants.MesajKodu_BildirimEmktHataIptalRedBildirimi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_BildirimEMKTVeriGuncellendiBildirimi)) {
					msgCode = WsConstants.MesajKodu_BildirimEmktVeriGuncellendiBildirimi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_BildirimEMKTKiymetGeriOdemeBildirimi)) {
					msgCode = WsConstants.MesajKodu_BildirimEmktKiymetGeriOdemeBildirimi;
				}
				else if (msgDesc.equals(WsConstants.MesajAciklama_BildirimEMKTFaizGeriOdemeBildirimi)) {
					msgCode = WsConstants.MesajKodu_BildirimEmktFaizGeriOdemeBildirimi;
				}

				spOut.put("KAS_RESPONSE_LIST", i, "MESAJ_KODU", msgCode);
				spOut.put("KAS_RESPONSE_LIST", i, "HEADER_SP", WsUtil.getHeaderSP(retSP.getAsString("KAS_RESPONSE_LIST", i, "HEADER_SP")));
				spOut.put("KAS_RESPONSE_LIST", i, "BODY_SP", WsUtil.getBodySP(msgCode, retSP.getAsString("KAS_RESPONSE_LIST", i, "BODY_SP"),
						spOut.getAsString("KAS_RESPONSE_LIST", i, "HEADER_SP")));
			}

		}
		catch (Exception e) {
			WsUtil.throwKasError(e);
		}
		finally {
			if (fileAdup != null)
				fileAdup.deleteOnExit();
		}
		return spOut;
	}

	// OI_SEND_EMKT_MESSAGE
	@MksService(serviceName = MksServiceEnum.OI_SEND_EMKT_MESSAGE)
	public SP sendEMKTMessage(SP spin) throws KSPException {
		SP returnSP = new SP();
		try {
			String destination = spin.getAsString("DESTINATION");
			String message = spin.getAsString("MESSAGE");
			String notListRefno = spin.getAsString("NOTIFLIST_REFNO");
			int timeOut = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(WsConstants.CONNECTION_TIME_OUT_FOR_KAS, "36000").getKeyValue());
			HttpUtil httpUtil = new HttpUtil();
			SP responseSP = httpUtil.postStringMessageGetSP(destination, message, "", "", timeOut);

			MkkLogger.log(MkkLevel.INFO, "EMK_INTEGRATION " + notListRefno + " DP RESPONSE [" + responseSP.toString() + "]");

			if (responseSP.existsAndNotEmpty("SONUC_KODU") && !responseSP.getAsString("SONUC_KODU").equals("000")) {

				StringBuilder errDesc = new StringBuilder(responseSP.getAsString("SONUC_KODU") + "-" + responseSP.getAsString("SONUC_ACIKLAMA"));
				for (int k = 0; k < responseSP.getSize("ERROR_MESSAGE_LIST"); k++) {
					errDesc.append("***_HATA_MSG_ID:" + responseSP.getAsString("ERROR_MESSAGE_LIST", k, "HATA_MSG_ID")
							+ "_HATA_KODU" + responseSP.getAsString("ERROR_MESSAGE_LIST", k, "HATA_KODU") + "_HATA_ACIKLAMA"
							+ responseSP.getAsString("ERROR_MESSAGE_LIST", k, "HATA_ACIKLAMA"));
				}

				MkkLogger.log(MkkLevel.WARN, "Response : " + errDesc);
				throw new KSPException(ErrorConstants.EM011_errorCode, "EMKT sisteminden hata alındı. Hata : {0}",
						new String[] { errDesc.toString() });
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return returnSP;
	}

	public String escapeXmlCharacters(String aText, char c) {
		char[] escapeChars = CacheUtil.getGeneralParamByKeyCode("EMKT_XML_ESCAPE_CHARACTERS", "$").getKeyValue().toCharArray();
		for (int i = 0; i < escapeChars.length; i++) {
			aText = StringUtils.replaceChars(aText, escapeChars[i], c);
		}
		return aText;
	}

}