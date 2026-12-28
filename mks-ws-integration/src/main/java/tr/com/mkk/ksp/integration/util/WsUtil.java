package tr.com.mkk.ksp.integration.util;

import java.io.UnsupportedEncodingException;
import java.text.ParseException;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.BigDecimalFormatter;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class WsUtil {
	public static String getNewEmktSendRef(String sequenceName) throws KSPException {

		String newRef = "";

		try {
			newRef = HibernateUtil.sequenceGenerator(sequenceName);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return newRef;
	}

	public static void throwKasError(Exception e) throws KSPException {

		if (e instanceof KSPException) {
			ExceptionHandler.throwException(e);
		}
		else {
			throw new KSPException(ErrorConstants.EMS01_errorCode, "KAS sisteminden hata alındı. Hata : {0}", new String[] { e.getMessage() });
		}
	}

	public static void checkErrors(SP retSP) throws KSPException {

		if (retSP.existsAndNotEmpty("SYSTEM_ERROR_CODE")) {
			MkkLogger.log(MkkLevel.WARN, "KAS_ERROR : Kas sisteminden hata alındı. Hata : " + retSP.getAsString("SYSTEM_ERROR_CODE") + "-"
					+ retSP.getAsString("SYSTEM_ERROR_MESSAGE"));
			throw new KSPException(ErrorConstants.EMS01_errorCode, "KAS sisteminden hata alındı. Hata : {0}",
					new String[] { retSP.getAsString("SYSTEM_ERROR_CODE") + "-" + retSP.getAsString("SYSTEM_ERROR_MESSAGE") });
		}

		if (retSP.existsAndNotEmpty("HATA_KODU") && isKasSystemErrorCode(retSP.getAsString("HATA_KODU"))) {
			MkkLogger.log(MkkLevel.WARN,
					"KAS_ERROR : Kas sisteminden hata alındı. Hata : " + retSP.getAsString("HATA_KODU") + "-" + retSP.getAsString("HATA_ACIKLAMA"));
			throw new KSPException(ErrorConstants.EMS01_errorCode, "EMKT servisinden hata alındı. Hata : {0}",
					new String[] { retSP.getAsString("HATA_KODU") + "-" + retSP.getAsString("HATA_ACIKLAMA") });
		}
		else if (retSP.existsAndNotEmpty("HATA_KODU") && !retSP.getAsString("HATA_KODU").equals(WsConstants.KAS_RESPONSE_SUCCESS_CODE)) {
			throw new KSPException(ErrorConstants.EM012_errorCode, "KAS sisteminden hata alındı. Hata : {0}",
					new String[] { retSP.getAsString("HATA_KODU") + "-" + retSP.getAsString("HATA_ACIKLAMA") });
		}

		if (retSP.getSize("ERROR_MESSAGE_LIST") > 0) {
			throw new KSPException(ErrorConstants.EM012_errorCode, "KAS sisteminden hata alındı. Hata : {0}",
					new String[] { "Mesaj id-" + retSP.getAsString("ERROR_MESSAGE_LIST", 0, "HATA_MSG_ID") + "-"
							+ retSP.getAsString("ERROR_MESSAGE_LIST", 0, "HATA_KODU") + "-"
							+ retSP.getAsString("ERROR_MESSAGE_LIST", 0, "HATA_ACIKLAMA") });
		}
	}

	public static boolean isKasSystemErrorCode(String returnCode) throws KSPException {

		HashMap<String, String> errCodes = new HashMap<String, String>();

		errCodes.put("200", "HTTP çağrısı başarıyla gerçekleşti.");
		errCodes.put("403", "Yetkisiz erişim.");
		errCodes.put("404", "Hedef URI tanımı geçersiz.");
		errCodes.put("412", "HTTP çağrısı için gerekli ön koşullar sağlanamadı.");
		errCodes.put("500", "Uygulama katmanında hata alındı.");
		errCodes.put("K010", "Katılımcı Sistem Dışı.");
		errCodes.put("K020", "Aynı anda gönderilebilecek istem sayısı aşıldı.");
		errCodes.put("K030", "WS kapalı.");
		errCodes.put("K031", "WS günsonu nedeniyle kapalı.");
		errCodes.put("K040", "Veri sıkıştırması açılamadı.");
		errCodes.put("K050", "İmza Doğrulanmadı.");
		errCodes.put("K055", "Sunucu Sertifikası WS_MSG_TYPE Name bilgisi doğrulanamadı.");
		errCodes.put("K060", "Şema Doğrulanamadı.");
		errCodes.put("K080", "Sistemde katılımcı için web servisi tanımlı değil.");
		errCodes.put("K081", "WS isteminde gönderilen İstem Numarası beklenen istem numarasından büyük.");
		errCodes.put("K082", "WS isteminde gönderilen İstem Numarası 1’den küçük.");
		errCodes.put("K099", "Genel Web Servis Hatası.");

		if (errCodes.containsKey(returnCode))
			return true;

		return false;
	}

	public static void checkMernisErrors(SP retSP) throws KSPException {
		if (retSP.existsAndNotEmpty("SYSTEM_ERROR_CODE")) {
			String sysErrorCode = retSP.getAsString("SYSTEM_ERROR_CODE");
			String sysErrorMsg = retSP.getAsString("SYSTEM_ERROR_MESSAGE");
			MkkLogger.log(MkkLevel.WARN, "MERNIS_QUERY_ERROR : Mernis sisteminden hata alındı. Hata : " + sysErrorCode + "-" + sysErrorMsg);
			throw new KSPException(ErrorConstants.MS001_errorCode, "Mernis sisteminden hata alındı. Hata : {0}", new String[] { sysErrorCode + "-" + sysErrorMsg });
		}
	}

	public static void checkMaliyeErrors(SP retSP) throws KSPException {
		if (retSP.existsAndNotEmpty("SYSTEM_ERROR_CODE")) {
			String sysErrorCode = retSP.getAsString("SYSTEM_ERROR_CODE");
			String sysErrorMsg = retSP.getAsString("SYSTEM_ERROR_MESSAGE");
			MkkLogger.log(MkkLevel.WARN, "MALIYE_QUERY_ERROR : Maliye sisteminden hata alındı. Hata : " + sysErrorCode + "-" + sysErrorMsg);
			throw new KSPException(ErrorConstants.MS001_errorCode, "Maliye sisteminden hata alındı. Hata : {0}", new String[] { sysErrorCode + "-" + sysErrorMsg });
		}
	}

	public static void checkMersisErrors(SP retSP) throws KSPException {
		if (retSP.existsAndNotEmpty("SYSTEM_ERROR_CODE")) {
			MkkLogger.log(MkkLevel.WARN, "MALIYE_QUERY_ERROR : Mersis sisteminden hata alındı. Hata : " + retSP.getAsString("SYSTEM_ERROR_CODE") + "-"
					+ retSP.getAsString("SYSTEM_ERROR_MESSAGE"));
			throw new KSPException(ErrorConstants.MS001_errorCode, "Mersis sisteminden hata alındı. Hata : {0}",
					new String[] { retSP.getAsString("SYSTEM_ERROR_CODE") + "-" + retSP.getAsString("SYSTEM_ERROR_MESSAGE") });
		}
	}

	public static SP handleMernisResponse(String response) throws KSPException {

		SP retSP = new SP();

		try {
			retSP.put("SOAP_RESPONSE", response);

			String regexFaultcode = "<.*:?faultcode>(.*)</.*:?faultcode>";
			String regexFaultstring = "<.*:?faultstring>(.*)</.*:?faultstring>";
			String faultcode, faultstring = "";
			Pattern patternResponse = Pattern.compile(regexFaultcode);
			Matcher matcherResponse = patternResponse.matcher(response);

			if (matcherResponse.find()) {
				faultcode = matcherResponse.group(1);
				patternResponse = Pattern.compile(regexFaultstring);
				matcherResponse = patternResponse.matcher(response);
				if (matcherResponse.find())
					faultstring = matcherResponse.group(1);
				MkkLogger.log(MkkLevel.WARN, "MERNIS_QUERY_ERROR : Mernis sisteminden hata alındı. Hata : " + faultcode + "-"
						+ faultstring);
				throw new KSPException(ErrorConstants.MS001_errorCode, "Mernis sisteminden hata alındı. Hata : {0}",
						new String[] { faultcode + "-" + faultstring });

			}
			if (response.contains("<sp:SPBean ")) {
				SP tempSP = new SP().imposeFromXML(response);
				WsUtil.checkMernisErrors(tempSP);
				retSP.putAll(tempSP);
			}
			else
				WsUtil.checkMernisErrors(retSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return retSP;

	}

	public static SP handleMersisResponse(String response) throws KSPException {

		SP retSP = new SP();

		try {
			retSP.put("SOAP_RESPONSE", response);

			String regexFaultcode = "<.*:?faultcode>(.*)</.*:?faultcode>";
			String regexFaultstring = "<.*:?faultstring>(.*)</.*:?faultstring>";
			String faultcode, faultstring = "";
			Pattern patternResponse = Pattern.compile(regexFaultcode);
			Matcher matcherResponse = patternResponse.matcher(response);

			if (matcherResponse.find()) {
				faultcode = matcherResponse.group(1);
				patternResponse = Pattern.compile(regexFaultstring);
				matcherResponse = patternResponse.matcher(response);
				if (matcherResponse.find())
					faultstring = matcherResponse.group(1);
				MkkLogger.log(MkkLevel.WARN, "MERSIS_QUERY_ERROR : Mersis sisteminden hata alındı. Hata : " + faultcode + "-"
						+ faultstring);
				throw new KSPException(ErrorConstants.MS001_errorCode, "Mersis sisteminden hata alındı. Hata : {0}",
						new String[] { faultcode + "-" + faultstring });

			}

			if (response.contains("<sp:SPBean ")) {
				SP tempSP = new SP().imposeFromXML(response);
				WsUtil.checkMersisErrors(tempSP);
				retSP.putAll(tempSP);
			}
			else
				WsUtil.checkMersisErrors(retSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return retSP;

	}

	public static String getBodySP(String msgCode, String strSp, String hdrSp) throws UnsupportedEncodingException, KSPException, ParseException {

		SP bdyOutSP = new SP();
		SP bdyInSP = new SP().imposeFromXML(strSp);
		SP headerSP = new SP().imposeFromXML(hdrSp);

		if (msgCode.equals(WsConstants.MesajKodu_HaberGenelAmacliBilgi)) { // H02
																			// -
																			// EM28
																			// //****
																			// HABER
																			// AL
																			// body
																			// sp
																			// mesaj
																			// kodları
																			// ****//

			bdyOutSP.put("SORGU_NUMARASI", bdyInSP.getAsString("SN"));
			bdyOutSP.put("ISLEM_TURU", bdyInSP.getAsString("ISLTUR"));
			bdyOutSP.put("BILGI", bdyInSP.getAsString("BLG"));

		}
		else if (msgCode.equals(WsConstants.MesajKodu_GunlukAkisBildirimi)) { // B01
																				// -
																				// EM28

			bdyOutSP.put("SORGU_NUMARASI", bdyInSP.getAsString("SN"));
			bdyOutSP.put("ISLEM_TURU", bdyInSP.getAsString("ISLTUR"));
			bdyOutSP.put("GECERLI_IS_GUNU", bdyInSP.getAsString("GCRLISG"));
			bdyOutSP.put("SISTEM", bdyInSP.getAsString("SST"));
			bdyOutSP.put("GUN_SONU_ZAMANI", bdyInSP.getAsString("GUNSZM"));

		}
		else if (msgCode.equals(WsConstants.MesajKodu_GunSonuKiymetVarlikBildirimi)) { // B02
																						// -
																						// MT10

			bdyOutSP.put("SORGU_NUMARASI", bdyInSP.getAsString("SN"));
			bdyOutSP.put("ISLEM_TURU", bdyInSP.getAsString("ISLTUR"));
			bdyOutSP.put("KATILIMCI_KODU", bdyInSP.existsKey("KATILIMCIKODU") ? bdyInSP.getAsString("KATILIMCIKODU") : "");
			bdyOutSP.put("KIYMET_VARLIK_BILGI_ADET", bdyInSP.existsKey("KYMVARBLGADT") ? bdyInSP.getAsString("KYMVARBLGADT") : "");

			for (int k = 0; k < bdyInSP.getSize("KYMVARBLG"); k++) {
				bdyOutSP.put("KIYMET_VARLIK_BILGI_LIST", k, "KIYMET_KODU", bdyInSP.getAsString("KYMVARBLG", k, "KYMK"));
				bdyOutSP.put("KIYMET_VARLIK_BILGI_LIST", k, "DEPO_KODU", bdyInSP.getAsString("KYMVARBLG", k, "DPK"));
				bdyOutSP.put("KIYMET_VARLIK_BILGI_LIST", k, "GUNBASI_MIKTARI", getDecimalFormat(bdyInSP.getAsString("KYMVARBLG", k, "GNBMKTR")));
				bdyOutSP.put("KIYMET_VARLIK_BILGI_LIST", k, "ALACAKLANDIRILAN_MIKTAR",
						getDecimalFormat(bdyInSP.getAsString("KYMVARBLG", k, "ALACMKTR")));
				bdyOutSP.put("KIYMET_VARLIK_BILGI_LIST", k, "BORCLANDIRILAN_MIKTAR",
						getDecimalFormat(bdyInSP.getAsString("KYMVARBLG", k, "BORCMKTR")));
				bdyOutSP.put("KIYMET_VARLIK_BILGI_LIST", k, "DONDURULMUS_MIKTAR", getDecimalFormat(bdyInSP.getAsString("KYMVARBLG", k, "DNMKTR")));
				bdyOutSP.put("KIYMET_VARLIK_BILGI_LIST", k, "KALAN_MIKTAR", getDecimalFormat(bdyInSP.getAsString("KYMVARBLG", k, "KLNMKTR")));
			}

		}
		else if (msgCode.equals(WsConstants.MesajKodu_EmktKiymetAktarimIslemi)) { // **********
																					// EMKT
																					// AL
																					// Mesaj
																					// kodları
																					// başlıyor.
																					// *******//

			bdyOutSP.put("SORGU_NUMARASI", bdyInSP.getAsString("SN"));
			bdyOutSP.put("ISLEM_TURU", bdyInSP.getAsString("ISLTUR"));
			bdyOutSP.put("KIYMET_KODU", bdyInSP.getAsString("KYMK"));
			bdyOutSP.put("MIKTAR", getDecimalFormat(bdyInSP.getAsString("MKTR")));
			bdyOutSP.put("CIKIS_YAPILACAK_DEPO_KODU", bdyInSP.getAsString("CKSDPK"));
			bdyOutSP.put("GIRIS_YAPILACAK_DEPO_KODU", bdyInSP.getAsString("GRSDPK"));
			bdyOutSP.put("ACIKLAMA", bdyInSP.getAsString("ACKLM"));

			SP emktIBlgSP = new SP().imposeFromXML(bdyInSP.getAsString("EMKTISLEKBLG"));
			bdyOutSP.put("ALIS_TARIHI", emktIBlgSP.getAsString("ALSTRH"));
			bdyOutSP.put("ALICININ_ADI_SOYADI", emktIBlgSP.getAsString("ALAD"));
			bdyOutSP.put("ALIS_BEDELI", getDecimalFormat(emktIBlgSP.getAsString("ALSBDL")));
			bdyOutSP.put("ALICININ_HESAP_NUMARASI", emktIBlgSP.getAsString("ALHESN"));
			bdyOutSP.put("MKK_UYE", emktIBlgSP.getAsString("MKKUYE"));
			bdyOutSP.put("MKK_SOZLESME_NUMARASI", emktIBlgSP.getAsString("MKKSNU"));
			bdyOutSP.put("MKK_PARCA_NUMARASI", emktIBlgSP.getAsString("MKKPNU"));
			bdyOutSP.put("MKK_SATICI_REFERANSI", emktIBlgSP.getAsString("MKKSREF"));
			bdyOutSP.put("MKK_ALICI_REFERANSI", emktIBlgSP.getAsString("MKKAREF"));

			for (int k = 0; k < emktIBlgSP.getSize("GONBLG"); k++) {
				bdyOutSP.put("GONDEREN_LIST", k, "GONDEREN_AD", emktIBlgSP.getAsString("GONBLG", k, "GONAD"));
				bdyOutSP.put("GONDEREN_LIST", k, "GONDEREN_KIMLIK_NO", emktIBlgSP.getAsString("GONBLG", k, "GONKIMN"));
			}

		}
		else if (msgCode.equals(WsConstants.MesajKodu_EmktDogrudanKiymetAlacaklandirmaIslemi)) {

			bdyOutSP.put("SORGU_NUMARASI", bdyInSP.getAsString("SN"));
			bdyOutSP.put("ISLEM_TURU", bdyInSP.getAsString("ISLTUR"));
			bdyOutSP.put("KIYMET_KODU", bdyInSP.getAsString("KYMK"));
			bdyOutSP.put("MIKTAR", getDecimalFormat(bdyInSP.getAsString("MKTR")));
			bdyOutSP.put("GIRIS_YAPILACAK_DEPO_KODU", bdyInSP.getAsString("GRSDPK"));
			bdyOutSP.put("ACIKLAMA", bdyInSP.getAsString("ACKLM"));

		}
		else if (msgCode.equals(WsConstants.MesajKodu_BildirimMKKEmktKiymetIslemiBildirimi)) {

			bdyOutSP.put("SORGU_NUMARASI", bdyInSP.getAsString("SN"));
			bdyOutSP.put("ISLEM_TURU", bdyInSP.getAsString("ISLTUR"));
			bdyOutSP.put("BILDIRIM_TURU", bdyInSP.getAsString("BLDRMTUR"));
			bdyOutSP.put("TUTAR", getDecimalFormat(bdyInSP.getAsString("TTR")));
			bdyOutSP.put("ISLEM_NUMARASI", bdyInSP.getAsString("ISLN"));
			bdyOutSP.put("KIYMET_KODU", bdyInSP.getAsString("KYMK"));
			bdyOutSP.put("MIKTAR", getDecimalFormat(bdyInSP.getAsString("MKTR")));
			bdyOutSP.put("KULLANICI_REFERANSI", bdyInSP.getAsString("KULREF"));
			bdyOutSP.put("ACIKLAMA", bdyInSP.getAsString("ACKLM"));

			SP emktIBlgSP = new SP().imposeFromXML(bdyInSP.getAsString("EMKTISLEKBLG"));
			bdyOutSP.put("ALIS_TARIHI", emktIBlgSP.getAsString("ALSTRH"));
			bdyOutSP.put("ALICININ_ADI_SOYADI", emktIBlgSP.getAsString("ALAD"));
			bdyOutSP.put("ALIS_BEDELI", getDecimalFormat(emktIBlgSP.getAsString("ALSBDL")));
			bdyOutSP.put("ALICININ_HESAP_NUMARASI", emktIBlgSP.getAsString("ALHESN"));
			bdyOutSP.put("MKK_UYE", emktIBlgSP.getAsString("MKKUYE"));
			bdyOutSP.put("MKK_SOZLESME_NUMARASI", emktIBlgSP.getAsString("MKKSNU"));
			bdyOutSP.put("MKK_PARCA_NUMARASI", emktIBlgSP.getAsString("MKKPNU"));
			bdyOutSP.put("MKK_SATICI_REFERANSI", emktIBlgSP.getAsString("MKKSREF"));
			bdyOutSP.put("MKK_ALICI_REFERANSI", emktIBlgSP.getAsString("MKKAREF"));

			for (int k = 0; k < emktIBlgSP.getSize("GONBLG"); k++) {
				bdyOutSP.put("GONDEREN_LIST", k, "GONDEREN_AD", emktIBlgSP.getAsString("GONBLG", k, "GONAD"));
				bdyOutSP.put("GONDEREN_LIST", k, "GONDEREN_KIMLIK_NO", emktIBlgSP.getAsString("GONBLG", k, "GONKIMN"));
			}

		}
		else if (msgCode.equals(WsConstants.MesajKodu_BildirimEmktKiymetIslemiBildirimi)) { // SVE30
																								// -
																								// B85

			bdyOutSP.put("SORGU_NUMARASI", bdyInSP.getAsString("SN"));
			bdyOutSP.put("ISLEM_TURU", bdyInSP.getAsString("ISLTUR"));
			bdyOutSP.put("BILDIRIM_TURU", bdyInSP.getAsString("BLDRMTUR"));
			bdyOutSP.put("TUTAR", getDecimalFormat(bdyInSP.getAsString("TTR")));
			bdyOutSP.put("ISLEM_NUMARASI", bdyInSP.getAsString("ISLN"));
			bdyOutSP.put("KIYMET_KODU", bdyInSP.getAsString("KYMK"));
			bdyOutSP.put("MIKTAR", getDecimalFormat(bdyInSP.getAsString("MKTR")));
			bdyOutSP.put("CIKIS_YAPILACAK_DEPO_KODU", bdyInSP.getAsString("CKSDPK"));
			bdyOutSP.put("GIRIS_YAPILACAK_DEPO_KODU", bdyInSP.getAsString("GRSDPK"));
			bdyOutSP.put("KULLANICI_REFERANSI", bdyInSP.getAsString("KULREF"));
			bdyOutSP.put("ARACI_KURUM", bdyInSP.getAsString("ARCKRM"));
			bdyOutSP.put("KALAN_MIKTAR", getTersDecimalFormat(bdyInSP.getAsString("KLNMKTR")));
			bdyOutSP.put("KALAN_TUTAR", getTersDecimalFormat(bdyInSP.getAsString("KLNTTR")));
			bdyOutSP.put("ACIKLAMA", bdyInSP.getAsString("ACKLM"));

		}
		else if (msgCode.equals(WsConstants.MesajKodu_BildirimEmktHataIptalRedBildirimi)) { // SVE28
																								// -
																								// B83

			bdyOutSP.put("SORGU_NUMARASI", bdyInSP.getAsString("SN"));
			bdyOutSP.put("ISLEM_TURU", bdyInSP.getAsString("ISLTUR"));
			bdyOutSP.put("BILDIRIM_TURU", bdyInSP.getAsString("BLDRMTUR"));
			bdyOutSP.put("ISLEM_NUMARASI", bdyInSP.getAsString("ISLN"));
			bdyOutSP.put("ARACI_KURUM", bdyInSP.getAsString("ARCKRM"));
			bdyOutSP.put("SONUC_KODU", bdyInSP.getAsString("SNCK"));
			bdyOutSP.put("IPTAL_TURU", bdyInSP.getAsString("IPTLTUR"));
			bdyOutSP.put("IPTAL_EDILEN_MIKTAR", getDecimalFormat(bdyInSP.getAsString("IPTLMKTR")));
			bdyOutSP.put("IPTAL_EDILEN_TUTAR", getDecimalFormat(bdyInSP.getAsString("IPTLTTR")));
			bdyOutSP.put("ACIKLAMA", bdyInSP.getAsString("ACKLM"));

		}
		else if (msgCode.equals(WsConstants.MesajKodu_BildirimEmktVeriGuncellendiBildirimi)) { // B86
																								// -
																								// emkt
																								// den
																								// kupon,
																								// kıymet,
																								// resmi
																								// fiyat
																								// bilg
																								// sorgu;
																								// MKK
																								// dan
																								// TM54,TM55,TM57
																								// çağırılır

			bdyOutSP.put("SORGU_NUMARASI", bdyInSP.getAsString("SN"));
			bdyOutSP.put("ISLEM_TURU", bdyInSP.getAsString("ISLTUR"));
			bdyOutSP.put("GUNCELLENEN_VERI_TURU", bdyInSP.getAsString("GNCVRTUR"));
			bdyOutSP.put("GUNCELLEME_TURU", bdyInSP.getAsString("GNCTUR"));
			bdyOutSP.put("KIYMET_KODU", bdyInSP.getAsString("KYMK"));
			bdyOutSP.put("FAIZ_ODEME_TARIHI", bdyInSP.getAsString("FZODMTRH"));
			bdyOutSP.put("DEPO_KODU", bdyInSP.getAsString("DPK"));
			bdyOutSP.put("GUNCELLEME_ZAMANI", bdyInSP.getAsString("GNCZM"));

		}
		else if (msgCode.equals(WsConstants.MesajKodu_BildirimEmktKiymetGeriOdemeBildirimi)) { // B90
																								// -
																								// IK08

			bdyOutSP.put("SORGU_NUMARASI", bdyInSP.getAsString("SN"));
			bdyOutSP.put("ISLEM_TURU", bdyInSP.getAsString("ISLTUR"));
			bdyOutSP.put("KIYMET_KODU", bdyInSP.getAsString("KYMK"));
			bdyOutSP.put("GERI_ODEME_TARIHI", bdyInSP.getAsString("GRODMTRH"));

			for (int k = 0; k < bdyInSP.getSize("KYMDPBLG"); k++) {
				bdyOutSP.put("KIYMET_DEPO_BILGI_LIST", k, "DEPO_KODU", bdyInSP.getAsString("KYMDPBLG", k, "DPK"));
				bdyOutSP.put("KIYMET_DEPO_BILGI_LIST", k, "MIKTAR", getDecimalFormat(bdyInSP.getAsString("KYMDPBLG", k, "MKTR")));
			}

		}
		else if (msgCode.equals(WsConstants.MesajKodu_BildirimEmktFaizGeriOdemeBildirimi)) { // B91
																								// -
																								// IK08

			bdyOutSP.put("SORGU_NUMARASI", bdyInSP.getAsString("SN"));
			bdyOutSP.put("ISLEM_TURU", bdyInSP.getAsString("ISLTUR"));
			bdyOutSP.put("KIYMET_KODU", bdyInSP.getAsString("KYMK"));
			bdyOutSP.put("FAIZ_ODEME_TARIHI", bdyInSP.getAsString("FZODMTRH"));

			for (int k = 0; k < bdyInSP.getSize("KYMDPBLG"); k++) {
				bdyOutSP.put("KIYMET_DEPO_BILGI_LIST", k, "DEPO_KODU", bdyInSP.getAsString("KYMDPBLG", k, "DPK"));
				bdyOutSP.put("KIYMET_DEPO_BILGI_LIST", k, "MIKTAR", getDecimalFormat(bdyInSP.getAsString("KYMDPBLG", k, "MKTR")));
			}
		}

		bdyOutSP.putAll(headerSP);

		return bdyOutSP.exposeAsXML();
	}

	public static String getDecimalFormat(String strDecimal) throws ParseException {
		return BigDecimalFormatter.getLocalUnFormattedNumber(strDecimal, BigDecimalFormatter.TR_LOCALE, BigDecimalFormatter.US_LOCALE, 0);
	}

	public static String getTersDecimalFormat(String strDecimal) throws ParseException {
		return BigDecimalFormatter.getLocalUnFormattedNumber(strDecimal, BigDecimalFormatter.US_LOCALE, BigDecimalFormatter.TR_LOCALE, 2);
	}

	public static String getHeaderSP(String strSp) throws UnsupportedEncodingException, KSPException {

		SP hdrOutSP = new SP();
		SP hdrInSP = new SP().imposeFromXML(strSp);
		hdrOutSP.put("TARIH", hdrInSP.getAsString("TRH"));
		hdrOutSP.put("GONDEREN_KATILIMCI_KODU", hdrInSP.getAsString("GONKK"));
		hdrOutSP.put("GONDEREN_SUBE_KODU", hdrInSP.getAsString("GONSK"));
		hdrOutSP.put("ALAN_KATILIMCI_KODU", hdrInSP.getAsString("ALKK"));
		hdrOutSP.put("ALAN_SUBE_KODU", hdrInSP.getAsString("ALSK"));
		hdrOutSP.put("ONCELIK", hdrInSP.getAsString("ONC"));
		hdrOutSP.put("GIRIS_ZAMANI", hdrInSP.getAsString("GIRZM"));
		hdrOutSP.put("ISLEM_ZAMANI", hdrInSP.getAsString("ISLZM"));

		return hdrOutSP.exposeAsXML();
	}

	/**
	 * Mesaj alım işlemlerini gerçekleştirir
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP doAccessControl(SP spIn) throws KSPException {
		spIn.put("RECEIVER", KSPConstants.MKK_CODE);
		spIn.put("VERSION", KSPConstants.VERSION);
		spIn.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
		spIn.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
		SP spOut = ServiceExecuter.executeInNewTx(spIn);
		return spOut;
	}

}
