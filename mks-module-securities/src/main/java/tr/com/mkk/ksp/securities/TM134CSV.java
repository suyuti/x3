package tr.com.mkk.ksp.securities;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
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
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Securities)
public class TM134CSV {

	@MksService(serviceName = MksServiceEnum.SECURITIES_PROCESS_TM134_CSV)
	public SP processNewCSV(SP spin) throws KSPException, CSException {
		String csvRow = " ";
		CsvReader csv = null;
		try {
			String msgOID = spin.getAsString("MESSAGE_OID");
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
			spService.put("MESSAGE_ID", messageId);
			spService.put("SENDER", sender);
			spService.put("RECEIVER", receiver);
			spService.put("PURPOSE", purpose);
			spService.put("TYPE", type);
			spService.put("SENDER_TYPE", senderType);
			spService.put("SENDER_REFERENCE", sendRef);
			spService.put("SENDER_MEMBER", sendMember);

			String spanRef;
			while (csv.readRecord()) {
				boolean hatasiz = true;
				seqNo = csv.get(0);
				String isin = csv.get(1);//
				String cfi = csv.get(2);//
				String kiymetTuru = csv.get(3);
				String ihracTarihi = csv.get(4);
				String vadesi = csv.get(5);
				String satisSekli = csv.get(6);
				String menkulKiymetTanim = csv.get(7);
				String sermayeToplamIhracNominal = csv.get(8);
				String borsaKodu = csv.get(9);
				String dovizKodu = csv.get(10);
				String satisYeri = csv.get(11);
				spanRef = csv.get(12);


				String kiymetIVRKodu = csv.get(7);
				String kaydiDeger = "0.01";
				String mic = "XIST";
				String kiymetYasakDurumu = "N";
				String kurumKodu = sendMember;
				String takasKodu = csv.get(9);
				String takasGrupKod = "V";
				String kiymetDurumu = "A";
				String piyasa = "HS";
				String enAzIslemAdedi = "1";
				String kotDisiKomisyon = "H";
				String vadeBaslangicTarihi = csv.get(4);
				String kaydiIhrac = "E";



				// CSV Logging
				csvRow = csv.getRawRecord();
				spService.put("CSV_ROW", csvRow);
				spService.put("FROM_CSV", true);
				spService.put("ISIN", isin);
				spService.put("CFI", cfi);
				spService.put("KIYMET_TIPI", kiymetTuru);
				spService.put("IHRAC_TARIHI", ihracTarihi);
				spService.put("VADESI", vadesi);
				spService.put("SATIS_SEKLI", satisSekli);
				spService.put("KIYMET_ACIKLAMASI", menkulKiymetTanim);
				spService.put("SERMAYE", sermayeToplamIhracNominal);
				spService.put("Borsa", borsaKodu);
				spService.put("DOVIZKODU", dovizKodu);
				spService.put("SALE_PLACE", satisYeri);

				spService.put("IVR_KODU", kiymetIVRKodu);
				spService.put("REG_VALUE", kaydiDeger);
				spService.put("MIC", mic);
				spService.put("YasaklilikDurumu", kiymetYasakDurumu);
				spService.put("IHRACCI_UYE_KODU", kurumKodu);
				spService.put("TakasKodu", takasKodu);
				spService.put("TakasGrupKodu", takasGrupKod);
				spService.put("KIYMETDURUMU", kiymetDurumu);
				spService.put("PIYASA", piyasa);
				spService.put("EnAzIslemAdedi", enAzIslemAdedi);
				spService.put("COMMISSION_STATE", kotDisiKomisyon);
				spService.put("VADE_BASLANGIC_TARIHI", vadeBaslangicTarihi);
				spService.put("KAYDI_IHRAC", StringUtils.equals(kaydiIhrac, "E") ? KSPConstants.EVET : (StringUtils.equals(kaydiIhrac, "H") ? KSPConstants.HAYIR : ""));
				spService.put("MARKET_TYPE", "");
				spService.put("DONT_INFO_LOG", "");
				spService.put("SPAN_REF", spanRef);
			 

				try {
					spService.put("CSV_ROW", csvRow);
					spService.put("ORDER_INDEX", seqNo);
					validate(spService);
					spService.setServiceName(MksServiceEnum.SECURITIES_SAVE_ISIN);
					ServiceExecuter.executeInNewTx(spService);
				}
				catch (Exception e) {
					SecuritiesUtil.createCSVLog(spin.getAsString("MESSAGE_OID"), spService.getAsString("ORDER_INDEX"), csvRow,
					        (e instanceof KSPException) ? ((KSPException) e).getCode() : new KSPException(e).getCode(), true);
					MkkLogger.log(MkkLevel.WARN, null, e);
					hatasiz = false;
				}
				if (hatasiz) {
					SecuritiesUtil.createCSVLog(spin.getAsString("MESSAGE_OID"), spService.getAsString("ORDER_INDEX"), csvRow,
					        ErrorConstants._0000_errorCode, true);
				}

			}

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			SecuritiesUtil.createCSVLog(spin.getAsString("MESSAGE_OID"), "1", csvRow,
			        (e instanceof KSPException) ? ((KSPException) e).getCode() : new KSPException(e).getCode(), true);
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

			if (null == new CurrencyModel().findByCurrencyCode(spin.getAsString("DOVIZKODU")))
				throw new KSPException(ErrorConstants.H179_errorCode, "Döviz kodu sistemde tanımlı olmalıdır.", new String[] { spin.getAsString("DOVIZKODU") });

			if (spin.existsAndNotBlank("TTSG_DATE"))
				if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(spin.getAsString("TTSG_DATE")), new MKKDateTime(true))
				        || MKKDateTimeUtil.isEqualsDate(new MKKDateTime(spin.getAsString("TTSG_DATE")), new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.VR17_errorCode,
					        "TTSG Kayıt tarihi güncel tarihten küçük olmalıdır. (girildiği durumlar için kontrol edilir.) ");

			if ((SecuritiesUtil._isMicAndBorsaDefined(spin.getAsString("MIC").toString(),
			        spin.getAsString("Borsa").toString(),
			        takasGrupKodu)) && (!(takasGrupKodu.equals(""))))
				throw new KSPException(ErrorConstants.H012_errorCode, "mic, borsa  ve takas grup kodu sistemde unique olmalıdır. ");

			if (SecuritiesUtil._isMicAndTakasAndGrupDefined(spin.getAsString("MIC").toString(), spin.getAsString("TakasKodu").toString(),
			        takasGrupKodu) && (!(takasGrupKodu.equals(""))))
				throw new KSPException(ErrorConstants.H007_errorCode, "mic, takas, takas grup kodu sistemde unique olmalıdır.");

			if (!(SecuritiesUtil._getDefinedOBj(isin, spin.getAsString("MIC").toString()) == null))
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
			if (!(isinOld == null))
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
			else if (!(isin.charAt(11) == '0') && !(isin.charAt(11) == '1')
			        && !(isin.charAt(11) == '2') && !(isin.charAt(11) == '3')
			        && !(isin.charAt(11) == '4') && !(isin.charAt(11) == '5')
			        && !(isin.charAt(11) == '6') && !(isin.charAt(11) == '7')
			        && !(isin.charAt(11) == '8') && !(isin.charAt(11) == '9')) {
				throw new KSPException(ErrorConstants.H067_errorCode, "isin kodunun son karekteri numerik olmalıdır");

			}
			SecuritiesUtil.isinControl(isin);


		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}


}