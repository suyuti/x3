package tr.com.mkk.ksp.rightusing.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.rightusing.HK73;

public class HK73AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK73_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK73_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException, KSPException {

		String processType = inBag.get("PROCESS_TYPE").toString();

		if (HK73.PT_NEW.equals(processType) || HK73.PT_UPDATE.equals(processType)) {
			return updateOrSave(inBag);
		}
		else if (HK73.PT_LIST.equals(processType)) {
			return getList(inBag);
		}
		else if (HK73.PT_CHANGE_STAT.equals(processType)) {
			return changeStat(inBag);
		}
		else if (HK73.PT_GET_DETAILS.equals(processType)) {
			return getDetails(inBag);
		}
		else
			return null;
	}

	private static CSBag getDetails(CSBag inBag) throws CSException {

		String talepNo = inBag.get("TALEP_NO").toString();
		if ("".equals(talepNo))
			ExceptionHandler.throwCSException("Talep No zorunludur!");

		try {

			SP sp = new SP();
			SPUtil.copyCSBagIntoSP(inBag, sp);
			sp.setServiceName(MksServiceEnum.MKK_HK73_GET_DETAILS);
			return SPUtil.copySPIntoCSBag(ServiceExecuter.execute(sp));

		}
		catch (KSPException ke) {
			ExceptionHandler.throwCSException(ke);
		}
		return null;
	}

	private static CSBag changeStat(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();

		int i = 0;
		boolean acceptableRecord = false, errorMessage = false;
		String screenMessage = "";
		SP msgSP = null;

		try {

			// PURPOSE ATA
			String rb = inBag.get("RB_ACTION").toString();
			String btn = inBag.get("BTN_ACTION").toString();

			String komut = "";
			if ("RB11".equals(rb)) {// "Onay" ve "İptal"
				if ("B1".equals(btn)) {
					komut = HK73.ONAY;
				}
				else if ("B2".equals(btn)) {
					komut = HK73.IPTAL;
				}
			}
			else if ("RB12".equals(rb)) {// "Kapatma Giriş"
				if ("B1".equals(btn)) {
					komut = HK73.KAPATMA_GIRIS;
				}
			}
			else if ("RB13".equals(rb)) {// "Kapatma Onay" ve "Geri Gönder"
				if ("B1".equals(btn)) {
					komut = HK73.KAPATMA_ONAY;
				}
				else if ("B2".equals(btn)) {
					komut = HK73.GERI_GONDER;
				}
			}
			else if ("RB21".equals(rb)) {// "Çalışılıyor", "Tamalandı Giriş"
											// ve "İade Giriş"
				if ("B1".equals(btn)) {
					komut = HK73.CALISILIYOR;
				}
				else if ("B2".equals(btn)) {
					komut = HK73.TAMAMLANDI_GIRIS;
				}
				else if ("B3".equals(btn)) {
					komut = HK73.IADE_GIRIS;
				}
			}
			else if ("RB22".equals(rb)) {// "Tamamlandı Onay", "İade Onay" ve
											// "Çalışılıyora Gönder"
				if ("B1".equals(btn)) {
					komut = HK73.TAMAMLANDI_ONAY;
				}
				else if ("B2".equals(btn)) {
					komut = HK73.IADE_ONAY;
				}
				else if ("B3".equals(btn)) {
					komut = HK73.CALISILIYORA_GONDER;
				}
			}
			String purpose = "HK73_" + komut;

			// YETKI KONTROLU

			msgSP = createMessage(inBag, KSPConstants.HAK_KULLANIM, purpose);

			int rowCount = Integer.parseInt(inBag.get("ROW_COUNT").toString());

			for (i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "SELECT").toString().equals("1") && rowCount > i) {
					acceptableRecord = true;
					try {
						SP sp = new SP();
						sp.setServiceName(MksServiceEnum.MKK_HK73_PROCESS);
						sp.put("KOMUT", komut);
						sp.putAll(msgSP);

						sp.put("HISSE_ISIN", inBag.get("TABLE", i, "HISSE_ISIN").toString());
						sp.put("TAKAS_TARIHI", inBag.get("TABLE", i, "TAKAS_TARIHI").toString());
						sp.put("ISLEM_TL_TUTARI", inBag.get("TABLE", i, "ISLEM_TL_TUTARI").toString());
						sp.put("TALEP_MIKTARI", inBag.get("TABLE", i, "TALEP_MIKTARI").toString());
						sp.put("HESAP1", inBag.get("TABLE", i, "HESAP1").toString());
						sp.put("UYE1", inBag.get("TABLE", i, "UYE1").toString());
						sp.put("UYE2", inBag.get("TABLE", i, "UYE2").toString());
						sp.put("TALEP_NO", inBag.get("TABLE", i, "TALEP_NO").toString());
						sp.put("TAX_ID", inBag.get("TABLE", i, "TAX_ID").toString());
						sp.put("MUSTERI_REF", inBag.get("TABLE", i, "MUSTERI_REF").toString());
						sp.put("ISLEM_TIPI", inBag.get("TABLE", i, "ISLEM_TIPI").toString());
						sp.put("ACIKLAMA", inBag.get("TABLE", i, "ACIKLAMA").toString());
						sp.put("ISLEM_TARIHI", inBag.get("TABLE", i, "ISLEM_TARIHI").toString());
						sp.put("ISLEM_MIKTARI", inBag.get("TABLE", i, "ISLEM_MIKTARI").toString());
						sp.put("MUSTERI_INFO", inBag.get("TABLE", i, "MUSTERI_INFO").toString());
						sp.put("TALEP_TURU", inBag.get("TABLE", i, "TALEP_TURU").toString());
						sp.put("ORDER_INDEX", i + 1);

						ServiceExecuter.execute(sp);

					}
					catch (Exception cse) {

						/**
						 * İşlenmekte olan satırlardan kaynaklanan hatalar ekran mesajına append edilir.
						 */
						screenMessage += String.valueOf(i + 1)
								+ ". satırda hata nedeniyle kayıtlar işlenmemiştir. Hata:"
								+ cse.getLocalizedMessage() + "\n";
						errorMessage = true;
					}
				}
			} /** İşlenmiş kayıtlar için olumlu cevap dönülür */
			if (acceptableRecord)
				screenMessage = "İşleminiz " + msgSP.getAsString("MESSAGE_ID")
						+ " Referans Numarası ile kaydedilmiştir." + "\n"
						+ screenMessage;
			/** Hiç Bir Kayıt işlenememişse */
			else
				ExceptionHandler.throwCSException("Geçerli bir kayıt seçiniz!");
		}
		catch (Exception cse) {
			/** Satırlardan kaynaklanmayan hatalar buradan fırlatılır. */
			ExceptionHandler.throwCSException(cse);
		}
		/** İşlemler sonucu oluşan çıktı mesajı ekrana gönderilir. */
		if (!errorMessage) {
			/** Hiç hatalı mesaj yoksa info message popup çıkar. */
			createSuccessScreenMessage(outBag, msgSP.getAsString("MESSAGE_ID"), screenMessage);
		}
		else {
			ExceptionHandler.throwCSException(screenMessage);
		}
		return outBag;
	}

	private static CSBag updateOrSave(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();

		try {
			String processType = inBag.get("PROCESS_TYPE").toString();

			String purpose = "";
			String komut = "";
			if (HK73.PT_NEW.equals(processType)) {
				komut = HK73.EKLE;
			}
			else {
				komut = HK73.GUNCELLE;
			}
			purpose = "HK73_" + komut;

			SP sp = new SP();
			sp.setServiceName(MksServiceEnum.MKK_HK73_PROCESS);
			SPUtil.copyCSBagIntoSP(inBag, sp);
			SP msgSP = createMessage(inBag, KSPConstants.HAK_KULLANIM, purpose);

			sp.putAll(msgSP);
			sp.put("ORDER_INDEX", "1");
			sp.put("KOMUT", komut);

			SP spout = ServiceExecuter.execute(sp);

			String msg = "Mesajınız " + sp.getAsString("MESSAGE_ID") + " Referans Numarası ";
			if (HK73.EKLE.equals(komut))
				msg += "ve " + spout.getAsString("TALEP_NO") + " Talep Numarası ";
			msg += "ile Kaydedilmiştir. ";

			createSuccessScreenMessage(outBag, sp.getAsString("MESSAGE_ID"), msg);

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	private static CSBag getList(CSBag inBag) throws CSException {

		String rbAction = inBag.get("RB_ACTION").toString();
		String uye1 = inBag.get("UYE1").toString();
		String uye2 = inBag.get("UYE2").toString();
		if ("".equals(rbAction))
			throw new CSException(0, "Listelenecek kayıt durumu seçiniz!");

		if ("RB11".equals(rbAction) || "RB12".equals(rbAction) || "RB13".equals(rbAction)) {
			if ("".equals(uye1))
				throw new CSException(0, "Talep Sahibi Üye Kodu girilmelidir.");
		}
		else if ("RB21".equals(rbAction) || "RB22".equals(rbAction)) {
			if ("".equals(uye2))
				throw new CSException(0, "Talep İletilen Üye Kodu girilmelidir.");
		}

		try {

			SP sp = new SP();
			SPUtil.copyCSBagIntoSP(inBag, sp);
			sp.setServiceName(MksServiceEnum.MKK_HK73_LIST);

			return SPUtil.copySPIntoCSBag(ServiceExecuter.execute(sp));

		}
		catch (KSPException ke) {
			ExceptionHandler.throwCSException(ke);
		}
		return null;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK73_GET_TRANS_TYPES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK73_GET_TRANS_TYPES)
 public static CSBag getTransTypeValues(CSBag inBag) throws CSException {

		CSBag outbag = new CSBag();

		outbag.put("TABLE", 0, 0, "PARALI");
		outbag.put("TABLE", 0, 1, "Paralı Alış/Satış");

		outbag.put("TABLE", 1, 0, "PARASIZ");
		outbag.put("TABLE", 1, 1, "Parasız Alış/Satış");

		outbag.put("TABLE", 2, 0, "YOK");
		outbag.put("TABLE", 2, 1, "Yok");

		return outbag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK73_REQ_TYPES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK73_REQ_TYPES)
 public static CSBag getReqTypeValues(CSBag inBag) throws CSException {

		CSBag outbag = new CSBag();

		outbag.put("TABLE", 0, 0, "SERMAYE_ARTISI");
		outbag.put("TABLE", 0, 1, "Bedelli-Bedelsiz Sermaye Artışı");

		outbag.put("TABLE", 1, 0, "SERMAYE_AZALTIM");
		outbag.put("TABLE", 1, 1, "Sermaye Azaltımı");

		outbag.put("TABLE", 2, 0, "TEMETTU");
		outbag.put("TABLE", 2, 1, "Temettü");

		outbag.put("TABLE", 3, 0, "SIRKET_BIRLESME");
		outbag.put("TABLE", 3, 1, "Şirket Birleşmesi");

		outbag.put("TABLE", 4, 0, "DONUSUM_YENI");
		outbag.put("TABLE", 4, 1, "Dönüşüm(Yeni)");

		outbag.put("TABLE", 5, 0, "DONUSUM_MAKBUZ");
		outbag.put("TABLE", 5, 1, "Dönüşüm(Makbuz)");

		outbag.put("TABLE", 6, 0, "DIGER");
		outbag.put("TABLE", 6, 1, "Diğer");

		return outbag;
	}
}
