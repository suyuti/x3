package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ALOMKK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BAGLI_GRUP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DETAYSINIFLANDIRMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_NEDEN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_JOINTDECLARATIONCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_YONETICISI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KUPON_SAYISI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_ENTRY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERMAYE_TAVANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERMAYE_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSIT_SAYISI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YYF_CODE;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.Xmarket;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Securities)
public class TM107CSV {

	@MksService(serviceName = MksServiceEnum.SECURITIES_PROCESS_TM107_CSV)
	public SP processNewCSV(SP spin) throws KSPException {
		String csvRow = " ";
		CsvReader csv = null;
		boolean fromUs08 = false;
		try {
			fromUs08 = spin.existsKey(KSPParameterConstants.PARAM_KEY_CSV_FROM_US08);
			boolean isUpdateForUS08 = spin.existsKey(KSPParameterConstants.PARAM_KEY_UPDATE);
			String msgOID = spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			String messageId = spin.getAsString("MESSAGE_ID");
			String sendRef = spin.getAsString("SENDER_REFERENCE");
			String sendMember = spin.getAsString("SENDER_MEMBER");
			String purpose = spin.getAsString("PURPOSE");
			String sender = spin.getAsString("SENDER");
			String type = spin.getAsString("TYPE");
			String receiver = spin.getAsString("RECEIVER");
			String senderType = spin.getAsString("SENDER_TYPE");
			String seqNo = "";
			csv = CsvReader.parse(spin.getAsString("CSV"));
			
			SP spService = new SP();
			spService.put("MSG_ID_OID", msgOID);
			spService.put("MESSAGE_OID", msgOID);
			spService.put("MESSAGE_ID", messageId);
			spService.put("SENDER", sender);
			spService.put("RECEIVER", receiver);
			spService.put("PURPOSE", purpose);
			spService.put("TYPE", type);
			spService.put("SENDER_TYPE", senderType);
			spService.put("SENDER_REFERENCE", sendRef);
			spService.put("SENDER_MEMBER", sendMember);

			while (csv.readRecord()) {
				boolean hatasiz = true;
				seqNo = csv.get(0); // Zorunlu
				String isin = csv.get(1); // Zorunlu
				String cfi = csv.get(2); // Zorunlu
				String kiymetTuru = csv.get(3); // Zorunlu
				String kurumKodu = csv.get(4); // Zorunlu
				String ihracTarihi = csv.get(5); // Opsiyonel
				String vadesi = csv.get(6); // Opsiyonel
				String ivrKodu = csv.get(7); // Zorunlu
				String kaydiDeger = csv.get(8); // Zorunlu
				String satisSekli = csv.get(9); // Zorunlu
				String menkulKiymetTanim = csv.get(10); // Zorunlu
				String tertipGrubu = csv.get(11); // Opsiyonel
				String capital = csv.get(12); // Opsiyonel
				String ttsgTarih = csv.get(13); // Opsiyonel
				String ttsgNo = csv.get(14); // Opsiyonel
				String mic = csv.get(15); // Zorunlu
				String yasakliDurum = csv.get(16); // Zorunlu
				String borsaKodu = csv.get(17); // Zorunlu
				String takasKodu = csv.get(18); // Zorunlu
				String takasGrupKod = csv.get(19); // Zorunlu
				String kiymetDurumu = csv.get(20); // Zorunlu
				String dovizKodu = csv.get(21); // Zorunlu
				String piyasa = csv.get(22); // Zorunlu
				String enAzIslemAdedi = csv.get(23); // Zorunlu
				String kotDisiKomisyon = csv.get(24); // Zorunlu
				String gecerlilikTarihi = csv.get(25); // Zorunlu/Opsiyonel
				String gecerlilikIptalTarihi = csv.get(26); // Opsiyonel
				String satisYeri = csv.get(27); // Opsiyonel
				String vadeBaslangicTarihi = csv.get(28); // Zorunlu
				String kaydiIhrac = csv.get(29); // Zorunlu

				// CSV Logging
				csvRow = csv.getRawRecord();
				spService.put("CSV_ROW", csvRow);
				spService.put("FROM_CSV", true);
				spService.put("ISIN", isin);
				spService.put("CFI", cfi);
				spService.put("KIYMET_TIPI", kiymetTuru);//
				spService.put("IHRACCI_UYE_KODU", kurumKodu);
				spService.put("VADESI", vadesi);
				spService.put("IVR_KODU", ivrKodu);
				spService.put("REG_VALUE", kaydiDeger);
				spService.put("SATIS_SEKLI", satisSekli);
				spService.put("KIYMET_ACIKLAMASI", menkulKiymetTanim);
				spService.put("TERTIP_GRUBU", tertipGrubu);
				spService.put("SERMAYE", capital);
				spService.put("IHRAC_TARIHI", ihracTarihi);
				spService.put("TTSG_DATE", ttsgTarih);
				spService.put("TTSG_NO", ttsgNo);
				spService.put("MIC", mic);
				spService.put("YasaklilikDurumu", yasakliDurum);
				spService.put("Borsa", borsaKodu);
				spService.put("TakasKodu", takasKodu);
				spService.put("TakasGrupKodu", takasGrupKod);
				spService.put("KIYMETDURUMU", kiymetDurumu);
				spService.put("DOVIZKODU", dovizKodu);
				spService.put("MARKET_TYPE", "");
				spService.put("PIYASA", piyasa);
				spService.put("EnAzIslemAdedi", enAzIslemAdedi);
				spService.put("COMMISSION_STATE", kotDisiKomisyon);
				spService.put("SALE_PLACE", satisYeri);
				spService.put("DONT_INFO_LOG", "");
				spService.put("VADE_BASLANGIC_TARIHI", vadeBaslangicTarihi);
				spService.put("KAYDI_IHRAC", StringUtils.equals(kaydiIhrac, "E") ? KSPConstants.EVET : (StringUtils.equals(kaydiIhrac, "H") ? KSPConstants.HAYIR : ""));

				if (StringUtils.isNotEmpty(gecerlilikTarihi)) {
					spService.put("VALIDITY", gecerlilikTarihi);
				}
				else {
					spService.put("VALIDITY", "");
				}
				if (StringUtils.isNotEmpty(gecerlilikIptalTarihi)) {
					spService.put("INVALIDITY", new MKKDateTime(gecerlilikIptalTarihi).toString());
				}
				else {
					spService.put("INVALIDITY", "");
				}
				
				try {
					spService.put(PARAM_KEY_CSV_ROW, csvRow);
					spService.put(PARAM_KEY_ORDER_INDEX, seqNo);
					if (!isUpdateForUS08)
						validate(spService);

					spService.setServiceName(MksServiceEnum.SECURITIES_SAVE_ISIN);
					if (fromUs08) {
						if (isUpdateForUS08) {
							Isin isinObj = SecuritiesUtil._getIsin(isin, "");

							String yyfCode = KSPConstants.EMPTY;
							if(isinObj.getYyfCodeOid() != null)
								yyfCode = SecuritiesUtil.getYyfCode(isinObj.getYyfCodeOid()).getYyfCode();
								
							// Mandatory Fields
							spService.put(PARAM_KEY_SERMAYE_TIPI, KSPConstants.SERMAYE_TURU_KAYITLI);
							spService.put(PARAM_KEY_DETAYSINIFLANDIRMA, isinObj.getDetClassCode());
							spService.put(PARAM_KEY_ALOMKK, isinObj.getAlomkk());
							spService.put(PARAM_KEY_KIYMET_YONETICISI, isinObj.getKiymetYoneticisi());
							spService.put(PARAM_KEY_BAGLI_GRUP, isinObj.getBagliGrupDesc());
							spService.put(PARAM_KEY_SERMAYE_TAVANI, isinObj.getRegCapitalCeiling());
							spService.put(PARAM_KEY_YYF_CODE, yyfCode);
							spService.put(PARAM_KEY_ODEME_TURU, isinObj.getOdemeTuru());
							spService.put(PARAM_KEY_KUPON_SAYISI, isinObj.getKuponSayisi());
							spService.put(PARAM_KEY_TAKSIT_SAYISI, isinObj.getTaksitSayisi());
							spService.put(PARAM_KEY_ISIN_NEDEN, isinObj.getKitleFonlama());
							spService.put(PARAM_KEY_JOINTDECLARATIONCODE, KSPConstants.EMPTY);
							
							spService.setServiceName(MksServiceEnum.SECURITIES_UPDATE_ISIN);
						}

						ServiceExecuter.execute(spService);
						spin.put(PARAM_KEY_SEC_ENTRY_OID, spService.getAsString(PARAM_KEY_SEC_ENTRY_OID));
					}
					else
						ServiceExecuter.executeInNewTx(spService);

				}
				catch (Exception e) {
					if(fromUs08)
						throw new KSPException(e);
					
					MessageDetailUtil.createMessageDetailWithNewTrx(spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), spService.getAsString(PARAM_KEY_ORDER_INDEX), csvRow, e);
					MkkLogger.log(MkkLevel.WARN, null, e);
					hatasiz = false;
				}

				if (hatasiz)
					MessageDetailUtil.createMessageDetail(spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), spService.getAsString(PARAM_KEY_ORDER_INDEX), csvRow, ErrorConstants._0000_errorCode, !fromUs08);
			}

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			if(fromUs08)
				throw new KSPException(e);
			
			MessageDetailUtil.createMessageDetailWithNewTrx(spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), "1", csvRow, e);
		}
		finally {
			if (csv != null)
				csv.close();
		}
		
		return new SP();
	}

	protected static void validate(SP spin) throws KSPException {
		try {
			String isin = spin.getAsString("ISIN");
			String takasGrupKodu = spin.getAsString("TakasGrupKodu");
			if (null == SecuritiesUtil.getIsinMicGroupCode(new SP().put("CODE", takasGrupKodu)))
				throw new KSPException(ErrorConstants.VR16_errorCode, "Takas grup kodu tanımsız.", new String[] { takasGrupKodu });

			Xmarket xmarket = SecuritiesUtil.getDefinedXMarket(spin.getAsString("PIYASA"));
			if (xmarket == null)
				throw new KSPException(ErrorConstants.VR15_errorCode, "PIYASA kodu sistemde tanımlı olmalıdır.", new String[] { spin.getAsString("PIYASA") });

			if (null == new CurrencyModel().findByCurrencyCode(spin.getAsString("DOVIZKODU")))
				throw new KSPException(ErrorConstants.H179_errorCode, "Döviz kodu sistemde tanımlı olmalıdır.", new String[] { spin.getAsString("DOVIZKODU") });

			if (spin.existsAndNotBlank("TTSG_DATE"))
				if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(spin.getAsString("TTSG_DATE")), new MKKDateTime(true))
						|| MKKDateTimeUtil.isEqualsDate(new MKKDateTime(spin.getAsString("TTSG_DATE")), new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.VR17_errorCode,
							"TTSG Kayıt tarihi güncel tarihten küçük olmalıdır. (girildiği durumlar için kontrol edilir.) ");

			if ((SecuritiesUtil._isMicAndBorsaDefined(spin.getAsString("MIC"),
			        spin.getAsString("Borsa"),
					takasGrupKodu)) && (!(takasGrupKodu.equals(""))))
				throw new KSPException(ErrorConstants.H012_errorCode, "mic, borsa  ve takas grup kodu sistemde unique olmalıdır. ");

			if (SecuritiesUtil._isMicAndTakasAndGrupDefined(spin.getAsString("MIC"), spin.getAsString("TakasKodu"),
					takasGrupKodu) && (!(takasGrupKodu.equals(""))))
				throw new KSPException(ErrorConstants.H007_errorCode, "mic, takas, takas grup kodu sistemde unique olmalıdır.");

			if (SecuritiesUtil._getDefinedOBj(isin, spin.getAsString("MIC")) != null)
				throw new KSPException(ErrorConstants.H009_errorCode, "isin, mic sistemde tanımlı olmamalıdır.");
			
			if (isin.length() != 12) {
				throw new KSPException(ErrorConstants.H067_errorCode, "isin kodu 12 karekter olmalıdır");
			}

			String isinLastChar = isin.substring(isin.length() - 1, isin.length());

			if (!(isinLastChar.equals("0")
					|| isinLastChar.equals("1")
					|| isinLastChar.equals("2")
					|| isinLastChar.equals("3")
					|| isinLastChar.equals("4")
					|| isinLastChar.equals("5")
					|| isinLastChar.equals("6")
					|| isinLastChar.equals("7")
					|| isinLastChar.equals("8")
					|| isinLastChar.equals("9"))) {
				throw new KSPException(ErrorConstants.H067_errorCode, "Tanımlanmak istenen ISIN'ının son karakteri nümerik olmalıdır");
			}

			Isin isinOld = SecuritiesUtil._getIsin(isin, "");
			if (isinOld != null)
				throw new KSPException(ErrorConstants.H067_errorCode, "Daha önceden tanımlanmış bir ISIN tanımlanamaz");

			if (isin.charAt(0) == '0' || isin.charAt(0) == '1'
					|| isin.charAt(0) == '2' || isin.charAt(0) == '3'
					|| isin.charAt(0) == '4' || isin.charAt(0) == '5'
					|| isin.charAt(0) == '6' || isin.charAt(0) == '7'
					|| isin.charAt(0) == '8' || isin.charAt(0) == '9') {
				throw new KSPException(ErrorConstants.H067_errorCode, "isin kodunun ilk 2 karekteri numerik olamaz");

			}
			else if (isin.charAt(1) == '0' || isin.charAt(1) == '1'
					|| isin.charAt(1) == '2' || isin.charAt(1) == '3'
					|| isin.charAt(1) == '4' || isin.charAt(1) == '5'
					|| isin.charAt(1) == '6' || isin.charAt(1) == '7'
					|| isin.charAt(1) == '8' || isin.charAt(1) == '9') {
				throw new KSPException(ErrorConstants.H067_errorCode, "isin kodunun ilk 2 karekteri numerik olamaz");

			}
			else if ((isin.charAt(11) != '0') && (isin.charAt(11) != '1')
					&& (isin.charAt(11) != '2') && (isin.charAt(11) != '3')
					&& (isin.charAt(11) != '4') && (isin.charAt(11) != '5')
					&& (isin.charAt(11) != '6') && (isin.charAt(11) != '7')
					&& (isin.charAt(11) != '8') && (isin.charAt(11) != '9')) {
				throw new KSPException(ErrorConstants.H067_errorCode, "isin kodunun son karekteri numerik olmalıdır");

			}
			SecuritiesUtil.isinControl(isin);
			if (SecuritiesUtil._getDefinedMic(spin.getAsString("MIC")) == null)
				throw new KSPException(ErrorConstants.H048_errorCode, "Tanımsız MIC kodu", new String[] { spin.getAsString("MIC") });

		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}

	}
}