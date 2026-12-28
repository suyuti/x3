package tr.com.mkk.ksp.dibs;

import java.math.BigDecimal;
import java.util.Date;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;
import tr.com.mkk.ksp.dibs.orm.DIBSDesc;
import tr.com.mkk.ksp.securities.orm.Isin;

@Component(name = MksComponent.Dibs)
public class TM54 extends DIBSConstants {

	/**
	 * EMKT_DIBS_MENKULKIYMET_YENI_KIYMET_KODU
	 */
	@MksService(serviceName = MksServiceEnum.EMKT_DIBS_MENKULKIYMET_YENI_KIYMET_KODU)
	public SP createDIBSIsin(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			for (int i = 0; i < spin.getSize("KIYMET_BILGI_LIST"); i++) {
				String kiymetKodu = spin.getAsString("KIYMET_BILGI_LIST", i, "KIYMET_KODU").trim();
				String kiymetTuru = spin.getAsString("KIYMET_BILGI_LIST", i, "KIYMET_TURU".trim());
				String ihracTrh = spin.getAsString("KIYMET_BILGI_LIST", i, "IHRAC_TARIHI");
				String kiymetAdi = spin.getAsString("KIYMET_BILGI_LIST", i, "KIYMET_ADI");
				String vadeTrh = spin.getAsString("KIYMET_BILGI_LIST", i, "VADE_TARIHI");
				String itfaTarihi = spin.getAsString("KIYMET_BILGI_LIST", i, "ITFA_TARIHI");
				String paraBirimi = spin.getAsString("KIYMET_BILGI_LIST", i, "PARA_BIRIMI");
				String gecersizlikGost = spin.getAsString("KIYMET_BILGI_LIST", i, "GECERSIZLIK_GOSTERGESI");
				String dSayilirlikGost = spin.getAsString("KIYMET_BILGI_LIST", i, "DISPONIBILITEYE_SAYILIRLIK_GOSTERGESI");
				String satilamazlikGost = spin.getAsString("KIYMET_BILGI_LIST", i, "SATILAMAZLIK_GOSTERGESI");
				String vergiOrani = spin.getAsString("KIYMET_BILGI_LIST", i, "VERGI_ORANI");
				String kuponSayisi = spin.getAsString("KIYMET_BILGI_LIST", i, "KUPON_SAYISI");
				String kuponSikligi = spin.getAsString("KIYMET_BILGI_LIST", i, "KUPON_SIKLIGI");
				String faizOraniTuru = spin.getAsString("KIYMET_BILGI_LIST", i, "FAIZ_ORANI_TURU");
				String faizOraniDegismezi = spin.getAsString("KIYMET_BILGI_LIST", i, "FAIZ_ORANI_DEGISMEZI");
				String fiyatlandirmaTabani = spin.getAsString("KIYMET_BILGI_LIST", i, "FIYATLANDIRMA_TABANI");
				String aciklama = spin.getAsString("KIYMET_BILGI_LIST", i, "ACIKLAMA");

				String cfi = "";
				if (faizOraniTuru.trim().equals(""))
					cfi = "DBFTFN";
				else
					cfi = "DBVTFN";

				if (kiymetKodu.length() != 12)
					throw new KSPException(ErrorConstants.H067_errorCode,
							"ISIN Uzunluğu 12 karakter olmalı, ilk 2 karakteri alfabetik olmalı ve son karakteri nümerik olmalıdır.");
				if (Character.isDigit(kiymetKodu.charAt(0)) || Character.isDigit(kiymetKodu.charAt(1)))
					throw new KSPException(ErrorConstants.H067_errorCode,
							"ISIN Uzunluğu 12 karakter olmalı, ilk 2 karakteri alfabetik olmalı ve son karakteri nümerik olmalıdır.");
				if (!Character.isDigit(kiymetKodu.substring(kiymetKodu.length() - 1).toCharArray()[0]))
					throw new KSPException(ErrorConstants.H067_errorCode,
							"ISIN Uzunluğu 12 karakter olmalı, ilk 2 karakteri alfabetik olmalı ve son karakteri nümerik olmalıdır.");

				if (!Tools.isStringLowerCaseOrHasSpaces(kiymetKodu))
					throw new KSPException(ErrorConstants.T099_errorCode, "ISIN kodu bosluksuz olmali, küçük harf içermemelidir");

				Date vadeTarihi = MKKDateTimeUtil.formatDIBSDateEMKT(vadeTrh);

				SP kiymetSp = DIBSUtil.getIsinByIsinCode(kiymetKodu);
				SP isinSp = new SP();
				SP isinMicSp = new SP();
				Isin isin = null;
				DIBSDesc dibsDesc = null;
				String isinMicOid = "";
				String msgIdOid = spin.getAsString("MESSAGE_OID");
				isinMicSp.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"));
				isinSp.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"));

				if (kiymetSp.existsKey("ISIN") && !kiymetSp.getAsString("ISIN").equals("")) {
					dibsDesc = DIBSUtil.getDibsDescByIsinOid(kiymetSp.getAsString("ISIN_OID"));
					if (dibsDesc == null) {
						dibsDesc = new DIBSDesc();
						dibsDesc.setIsinOid(kiymetSp.getAsString("ISIN_OID"));
					}
					isinMicOid = DIBSUtil.getIsinMicByIsinAndMic(kiymetKodu, DIBSConstants.DIBS_MIC_CODE)
							.getAsString("ISIN_MIC_OID");
					isin = session.get(Isin.class, kiymetSp.getAsString("ISIN_OID"));
					isinSp.put("TYPE", "UPDATE");
					isinMicSp.put("TYPE", "UPDATE");
					isinSp.put("ISIN_OID", kiymetSp.getAsString("ISIN_OID"));

					isinSp.put("ISIN_MIC_OID",
					        DIBSUtil.getIsinMicByIsinAndMic(kiymetKodu, DIBSConstants.DIBS_MIC_CODE).getAsString("ISIN_MIC_OID"));

					// Güncelleme tablolarından durumKodu 'GR' olan ve tanımlı
					// isin'a ait olan kayıtlar silinir...
					DIBSUtil.deleteDibsGuncByIsinOid(kiymetSp.getAsString("ISIN_OID"));
				}
				else {
					dibsDesc = new DIBSDesc();
					isinSp.put("TYPE", "CREATE");
					isinMicSp.put("TYPE", "CREATE");

					BigDecimal aloMKK = new BigDecimal(Long.valueOf(HibernateUtil.sequenceGenerator("SEQ_ALO_MKK_CODE_TM10")).toString());
					isinSp.put("ALO_MKK", aloMKK);
				}

				isinSp.put("CFI", cfi);
				isinSp.put("ISIN", kiymetKodu);
				SP tmpNewSP =  DIBSUtil.call_ACCOUNT_GET_MEMBER("", KSPConstants.TCMB_CODE, "");
				if(tmpNewSP.existsKey("MBR_OID"))
						isinSp.put("MBR_ID_OID",tmpNewSP.getAsString("MBR_OID"));
				else
					isinSp.put("MBR_ID_OID", "");

				isinSp.put("TANIM", kiymetAdi);
				isinSp.put("IVR_CODE", kiymetAdi);
				isinSp.put("REG_VALUE", "1");
				isinSp.put("SERMAYE_TURU", "1");
				isinSp.put("VADE_TARIHI", MKKDateTimeUtil.formatAsMKKDate(vadeTarihi));

				if (!StringUtils.isEmpty(ihracTrh)) {
					MKKDateTime ihracTarihi = new MKKDateTime(MKKDateTimeUtil.formatDIBSDateEMKT(ihracTrh));
					isinSp.put("EXP_DATE", ihracTarihi.toString());
				}

				SP groupCodeSp = DIBSUtil.getIsinMicGroupCodeByDesc(kiymetTuru);
				if (groupCodeSp.existsKey("CODE")) {
					isinMicSp.put("GROUP_CODE", groupCodeSp.getAsString("CODE"));
				}

				if (StringUtils.equals("UPDATE", isinSp.getAsString("TYPE"))) {

					/**
					 * DIBS_DESC tablosu için yapılan güncellemeler
					 */
					DIBSUtil.callCreateIsinLogService(isinMicOid, msgIdOid, "IHRAC_TARIHI",
							(null != dibsDesc.getIhracTarihi() ? MKKDateTimeUtil.formatAsMKKDate(dibsDesc.getIhracTarihi()) : ""),
							MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.formatDIBSDateEMKT(ihracTrh)), TYPE_DATE);

					if (!StringUtils.isNotBlank(gecersizlikGost))
						DIBSUtil.callCreateIsinLogService(isinMicOid, msgIdOid, "GECERSIZLIK_GOST",
								(null != dibsDesc.getGecersizlikGost() ? dibsDesc.getGecersizlikGost() : ""), gecersizlikGost, TYPE_STRING);
					if (!StringUtils.isNotBlank(dSayilirlikGost))
						DIBSUtil.callCreateIsinLogService(isinMicOid, msgIdOid, "DISP_SAY_GOST",
								(null != dibsDesc.getDispSayGost() ? dibsDesc.getDispSayGost() : ""), dSayilirlikGost, TYPE_STRING);
					if (!StringUtils.isNotBlank(satilamazlikGost))
						DIBSUtil.callCreateIsinLogService(isinMicOid, msgIdOid, "SATILMAZLIK_GOST",
								(null != dibsDesc.getSatilmazlikGost() ? dibsDesc.getSatilmazlikGost() : ""), satilamazlikGost, TYPE_STRING);
					if (!StringUtils.isNotBlank(satilamazlikGost))
						DIBSUtil.callCreateIsinLogService(isinMicOid, msgIdOid, "FAIZ_ORANI_TURU",
								(null != dibsDesc.getFaizOraniTuru() ? dibsDesc.getFaizOraniTuru() : ""), faizOraniTuru, TYPE_STRING);
					if (!StringUtils.isNotBlank(satilamazlikGost))
						DIBSUtil.callCreateIsinLogService(isinMicOid, msgIdOid, "FAIZ_ORANI_DEGISMEZI",
								(null != dibsDesc.getFaizOraniDegismezi() ? dibsDesc.getFaizOraniDegismezi() : ""), faizOraniDegismezi, TYPE_STRING);
					if (StringUtils.isNotBlank(aciklama))
						DIBSUtil.callCreateIsinLogService(isinMicOid, msgIdOid, "ACIKLAMA",
								(null != dibsDesc.getAciklama() ? dibsDesc.getAciklama() : ""), aciklama, TYPE_STRING);
					if (!StringUtils.isNotBlank(satilamazlikGost))
						DIBSUtil.callCreateIsinLogService(isinMicOid, msgIdOid, "KIYMET_ADI",
								(null != dibsDesc.getKiymetAdi() ? dibsDesc.getKiymetAdi() : ""), kiymetAdi, TYPE_STRING);
					DIBSUtil.callCreateIsinLogService(isinMicOid, msgIdOid, "FIYATLANDIRMA_TABANI",
							(null != dibsDesc.getFiyatlandirmaTabani() ? dibsDesc.getFiyatlandirmaTabani().toString() : ""),
							(new BigDecimal(fiyatlandirmaTabani)).toString(), TYPE_BIGDECIMAL);
					DIBSUtil.callCreateIsinLogService(isinMicOid, msgIdOid, "VERGI_ORANI",
							(null != dibsDesc.getVergiOrani() ? dibsDesc.getVergiOrani().toString() : ""), (new BigDecimal(vergiOrani)).toString(),
							TYPE_BIGDECIMAL);
					DIBSUtil.callCreateIsinLogService(isinMicOid, msgIdOid, "KUPON_SIKLIGI",
							(null != dibsDesc.getKuponSikligi() ? dibsDesc.getKuponSikligi() : ""), kuponSikligi, TYPE_STRING);
				}
				else {
					isinSp.put("DET_CLASS_CODE", getDetClassCodeBySecurityName(kiymetAdi));
				}

				SP isinOutSp = DIBSUtil.call_CREATE_OR_UPDATE_DIBSISIN_SERVICE(isinSp);

				// ISINS_MICS tablosuna kayıt atılır.
				isinMicSp.put("ISIN_OID", isinOutSp.getAsString("ISIN_OID"));
				isinMicSp.put("MIC", DIBSConstants.DIBS_MIC_CODE);
				isinMicSp.put("SEC_BAN_STAT", "N");
				isinMicSp.put("XMARKET", KSPConstants.TAHVIL_BONO_PIYASASI);
				if (isinMicSp.getAsString("TYPE").equals("CREATE")) {
					isinMicSp.put("SEC_STAT", "Y");

					String currencyCode = getCurrencyCodeBySecurityName(kiymetAdi);
					isinMicSp.put("CURR_CODE_OID", currencyCode != null ? DIBSUtil.getCurrencyOidByCode(currencyCode) : DIBSUtil.getCurrencyOidByCode(paraBirimi));
				}

				isinMicSp.put("MIN_OP_NUMBER", "1");

				isinMicSp = DIBSUtil.call_CREATE_OR_UPDATE_DIBSISINMIC_SERVICE(isinMicSp);

				dibsDesc.setIsinOid(isinOutSp.getAsString("ISIN_OID"));
				dibsDesc.setIhracTarihi(MKKDateTimeUtil.formatDIBSDateEMKT(ihracTrh));
				if (StringUtils.isNotBlank(gecersizlikGost))
					dibsDesc.setGecersizlikGost(gecersizlikGost);
				if (StringUtils.isNotBlank(dSayilirlikGost))
					dibsDesc.setDispSayGost(dSayilirlikGost);
				if (StringUtils.isNotBlank(satilamazlikGost))
					dibsDesc.setSatilmazlikGost(satilamazlikGost);
				if (StringUtils.isNotBlank(faizOraniTuru))
					dibsDesc.setFaizOraniTuru(faizOraniTuru);
				if (StringUtils.isNotBlank(faizOraniDegismezi))
					dibsDesc.setFaizOraniDegismezi(faizOraniDegismezi);
				if (StringUtils.isNotBlank(kiymetAdi))
					dibsDesc.setKiymetAdi(kiymetAdi);
				if (kiymetKodu.substring(9, 10) != null) {
					if ((kiymetKodu.substring(9, 10).equals("T") || kiymetKodu.substring(9, 10).equals("F")))
						dibsDesc.setKiymetNevi("TUM");
					else if ((kiymetKodu.substring(9, 10).equals("A") || kiymetKodu.substring(9, 10).equals("P")))
						dibsDesc.setKiymetNevi("ANP");
					else if ((kiymetKodu.substring(9, 10).equals("K") || kiymetKodu.substring(9, 10).equals("C")))
						dibsDesc.setKiymetNevi("KPN");
				}
				
				String dibsType = DIBS_TYPE_TL;
				// New DIBSDesc
				if (StringUtils.isBlank(dibsDesc.getObjid())) {
					dibsType = getDibsTypeByCurrencyCode(paraBirimi);
					dibsDesc.setDibsTuru(DIBSUtil.getDibsTuruByCode(dibsType).getObjid());
				}
				
				dibsDesc.setVergiOrani(new BigDecimal(vergiOrani.replace(',', '.')));
				dibsDesc.setKuponSikligi(kuponSikligi);
				dibsDesc.setFiyatlandirmaTabani(new BigDecimal(fiyatlandirmaTabani));
				dibsDesc.setAciklama(aciklama);
				dibsDesc.setItfaKuru(new BigDecimal(0));
				dibsDesc.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.saveOrUpdate(dibsDesc);

				isin = session.get(Isin.class, isinOutSp.getAsString("ISIN_OID"));
				isin.setKuponSayisi(new BigDecimal(kuponSayisi));
				isin.setVadesi(new MKKDateTime(MKKDateTimeUtil.formatDIBSDateEMKT(itfaTarihi)).toString());
				session.update(isin);

				session.flush();

				/**
				 * ISIN_IMICS_OP_LOGS tablosuna kayıt atılır.
				 */
				if (StringUtils.equals("CREATE", isinSp.getAsString("TYPE"))) {
					SP isinLogSP = new SP();
					isinLogSP.put("ISIN_MIC_OID", isinMicSp.getAsString("ISIN_MIC_OID"));
					isinLogSP.put("MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
					isinLogSP.put("LOG_FIELD_NAME", "RECORD_STATUS");
					isinLogSP.put("OLD_VALUE", "");
					isinLogSP.put("NEW_VALUE", "TANIMLANDI");
					isinLogSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
					ServiceExecuter.execute(isinLogSP);
				}

				spin.remove("MSG_FUNCTION_OID");
				spin.put("TYPE", KSPConstants.KIYMET_TANIMLAMA);
				spin.put("PURPOSE", DIBSConstants.TM54_PURPOSE);
				DIBSUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.", true);

				SP tempSP = new SP();
				String secClassCode = DIBSUtil.getSecClassBySecTypeCode(isin.getDetClassCode()).getAsString("SEC_CLASS_CODE");
				tempSP.setServiceName(MksServiceEnum.SECURITIES_CREATE_ITFA_SWIFT_NOTIF_FOR_ISIN);
				tempSP.putAll(spin);
				tempSP.put("VADE_TARIHI", isin.getVadesi() != null ? isin.getVadesi() : "");
				tempSP.put("ISIN_VADESI_NEW", isin.getVadesi() != null ? isin.getVadesi() : "");
				tempSP.put("ISIN_VADESI_OLD", kiymetSp.existsAndNotEmpty("VADESI") ? kiymetSp.getAsString("VADESI") : "");
				tempSP.put("SEC_CLASS_CODE_NEW", secClassCode);
				tempSP.put("SEC_CLASS_CODE_OLD", "");
				tempSP.put("SEC_CLASS_CODE", secClassCode);
				tempSP.put("ISIN_OID", isin.getObjid());
				tempSP.put("ISIN", isin.getIsin());
				tempSP.put("FAIZ_ODEME_TARIHI", new MKKDateTime(isin.getVadesi()).toDateStringAs("-"));
				tempSP.put("OP_STAT",
						StringUtils.equals("CREATE", isinSp.getAsString("TYPE")) ? KSPConstants.OP_STAT_GIRIS : KSPConstants.OP_STAT_GUNCELLEME);
				ServiceExecuter.execute(tempSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	protected static String getDetClassCodeBySecurityName(String securityName) {
		// 2. hane veya 3. hane veya 4. hane yi iceren kisim
		String compareSubString;
		securityName = securityName.trim();
		if (securityName.length() == 1)
			return DIBSConstants.DCC_DEVLET_TAHVILI;

		if (securityName.length() < 4)
			compareSubString = securityName.substring(1);
		else
			compareSubString = securityName.substring(1, 4);

		if (compareSubString.contains(KEYWORD_BONO)) {
			return DIBSConstants.DCC_HAZINE_BONOSU;
		}
		else if (compareSubString.contains(KEYWORD_TAHVIL)) {
			if (securityName.length() > securityName.indexOf(KEYWORD_TAHVIL) + 1
			        && securityName.charAt(securityName.indexOf(KEYWORD_TAHVIL) + 1) == KEYWORD_ALTINA_DAYALI)
				return DIBSConstants.DCC_ALTINA_DAYALI_TAHVIL;

			if (isTreasurySecurity(securityName))
				return DIBSConstants.DCC_DOVIZLI_HAZINE_IC_BORCLANMA_SENEDI;

			return DIBSConstants.DCC_DEVLET_TAHVILI;
		}
		else if (compareSubString.contains(KEYWORD_KIRA)) {
			if (securityName.length() > securityName.indexOf(KEYWORD_KIRA) + 1
			        && securityName.charAt(securityName.indexOf(KEYWORD_KIRA) + 1) == KEYWORD_ALTINA_DAYALI)
				return DIBSConstants.DCC_ALTINA_DAYALI_KIRA_SERTIFIKASI;

			if (isTreasurySecurity(securityName))
				return DIBSConstants.DCC_DOVIZLI_HAZINE_KIRA_SERTIFIKASI;

			return DIBSConstants.DCC_HAZINE_KIRA_SERTIFIKASI_TRY;
		}

		return DIBSConstants.DCC_DEVLET_TAHVILI;
	}

	protected static String getCurrencyCodeBySecurityName(String securityName) {
		securityName = securityName.trim();
		if (securityName.length() < 2)
			return null;

		// 2. hane veya 3. hane veya 4. hane yi iceren kisim
		String compareSubString;
		if (securityName.length() < 4)
			compareSubString = securityName.substring(1);
		else
			compareSubString = securityName.substring(1, 4);

		if ((compareSubString.contains(KEYWORD_TAHVIL)
		        && securityName.length() > securityName.indexOf(KEYWORD_TAHVIL) + 1
		        && securityName.charAt(securityName.indexOf(KEYWORD_TAHVIL) + 1) == KEYWORD_ALTINA_DAYALI)
		        || (compareSubString.contains(KEYWORD_KIRA)
		                && securityName.length() > securityName.indexOf(KEYWORD_KIRA) + 1
		                && securityName.charAt(securityName.indexOf(KEYWORD_KIRA) + 1) == KEYWORD_ALTINA_DAYALI)) {

			return KSPConstants.CURR_CODE_XAU;
		}

		return null;
	}

	protected static String getDibsTypeByCurrencyCode(String currencyCode) {
		switch (currencyCode) {
		case KSPConstants.CURR_CODE_USD:
			return DIBS_TYPE_USD;
		case KSPConstants.CURR_CODE_EUR:
			return DIBS_TYPE_EUR;
		default:
			return DIBS_TYPE_TL;
		}
	}

	private static boolean isTreasurySecurity(String securityName) {
		String last2Char = securityName.substring(securityName.length()-2);
		return last2Char.equals(KEYWORD_HAZINE_USD) || last2Char.equals(KEYWORD_HAZINE_EUR);
	}
}