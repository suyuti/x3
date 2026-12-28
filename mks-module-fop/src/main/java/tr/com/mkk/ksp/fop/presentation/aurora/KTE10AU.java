/*
 * Created on 25.Şub.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.fop.presentation.aurora;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.fop.internal.FopConstants;
import tr.com.mkk.ksp.fop.internal.FopUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class KTE10AU extends AuroraScreenUI {

	// MKK_KTE10_GET_PLACE_OF_SETTLEMENTS

	@AuroraService(serviceName = AuroraServiceEnum.MKK_KTE10_GET_PLACE_OF_SETTLEMENTS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_KTE10_GET_PLACE_OF_SETTLEMENTS)
 public static CSBag getPlaceOfSettlement(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;
		int index = 0;

		try {
			session = HibernateUtil.getSession();

			String hqlFopExt = "select distinct fopExt.placeOfSettl from FopExtAcc fopExt";
			Query<?> query = session.createQuery(hqlFopExt);

			List<?> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				outBag.put("TAKAS_YERI_COMBO", index, 0, list.get(i).toString());
				outBag.put("TAKAS_YERI_COMBO", index, 1, list.get(i).toString());
				index++;
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_KTE10_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_KTE10_PROCESS)
 public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String message = "";
		int orderIndex = 1;
		SP spout;

		try {
			String intExtFlag = inBag.get("INTEXT_FLAG").toString();
			boolean flagInternal = intExtFlag.equals(KSPConstants.FOP_INTERNAL_FLAG);

			String islemTipi = "", takasTarihi = "", ekTanim = "", isin = "", adet = "", gonderenUye = "", gonderenHesap = "", yatirimciRef = "",
					alanUye = "",
					alanHesap = "", oncelik = "", islemRef = "", alsatTarih = "", alisTarihi = "", vergiNo = "", alisMaliyeti = "",
					transferNedeni = "", vergiOrani = "", parcali = "";
			islemTipi = inBag.get("ISLEM_TIPI").toString();
			takasTarihi = inBag.get("TAKAS_TARIHI").toString();
			ekTanim = inBag.get("EK_TANIM").toString();
			isin = inBag.get("ISIN").toString();
			adet = inBag.get("ADET").toString();
			gonderenUye = inBag.get("GONDEREN_UYE").toString();
			gonderenHesap = inBag.get("GONDEREN_HESAP").toString();
			yatirimciRef = flagInternal ? inBag.get("YATIRIMCI_REF").toString() : "";
			alanUye = inBag.get("ALAN_UYE").toString();
			alanHesap = inBag.get("ALAN_HESAP").toString();
			oncelik = flagInternal ? inBag.get("ONCELIK").toString() : "50";
			islemRef = inBag.get("ISLEM_REF").toString();
			alsatTarih = flagInternal ? inBag.get("AL_SAT_TARIH").toString() : inBag.get("TAKAS_TARIHI").toString();
			alisTarihi = flagInternal ? inBag.get("ALIS_TARIHI").toString() : "";
			vergiNo = flagInternal ? inBag.get("VERGI_NO").toString() : "";
			alisMaliyeti = flagInternal ? inBag.get("ALIS_MALIYETI").toString() : "";
			transferNedeni = flagInternal ? inBag.get("TRANSFER_NEDENI").toString() : "1";
			vergiOrani = flagInternal ? inBag.get("VERGI_ORANI").toString() : "";
			parcali = flagInternal ? ((inBag.get("PARCALI").toInteger() == 0) ? "N" : "Y") : "N";
			String takasYeri = flagInternal ? "" : inBag.get("TAKAS_YERI").toString();
			String fop95P = flagInternal ? "" : inBag.get("FOP_95P").toString();
			String fop97A = flagInternal ? "" : inBag.get("FOP_97A").toString();

			BigDecimal transAmount = new BigDecimal(0);
			if (StringUtils.isNotBlank(adet))
				transAmount = new BigDecimal(adet);

			if (StringUtils.equals(islemTipi, "S") && flagInternal) {
				if (StringUtils.isEmpty(gonderenUye) || StringUtils.isEmpty(gonderenHesap) || StringUtils.isEmpty(isin)
						|| StringUtils.isEmpty(ekTanim) ||
						StringUtils.isEmpty(adet) || StringUtils.isEmpty(alanUye) || StringUtils.isEmpty(alanHesap)
						|| StringUtils.isEmpty(takasTarihi) ||
						StringUtils.isEmpty(transferNedeni) || StringUtils.isEmpty(oncelik) || StringUtils.isEmpty(islemRef)
						|| transAmount.compareTo(new BigDecimal(0)) == 0) {
					ExceptionHandler
							.throwCSException("Gönderim seçili iken Gönderen Üye, Gönderen Hesap, Isin, Ek Tanım, Adet, Alan Uye, Alan Hesap," +
									" Valor Tarihi, Transfer Nedeni, Öncelik, İşlem Referansı bilgileri zorunlu alanlardır.");
				}
			}
			else if (StringUtils.equals(islemTipi, "S") && !flagInternal) {
				if (StringUtils.isEmpty(gonderenUye) || StringUtils.isEmpty(isin) || StringUtils.isEmpty(ekTanim) ||
						StringUtils.isEmpty(adet) || StringUtils.isEmpty(alanUye) || StringUtils.isEmpty(alanHesap)
						|| StringUtils.isEmpty(takasTarihi) ||
						StringUtils.isEmpty(islemRef) || transAmount.compareTo(new BigDecimal(0)) == 0)
					ExceptionHandler.throwCSException(
							"Gönderim seçili iken Gönderen Üye, Gönderen Hesap, Isin, Ek Tanım, Adet, Alan Uye, Alan Hesap, Valor Tarihi, " +
									"İşlem Referansı bilgileri zorunlu alanlardır.");
			}
			else {
				if (StringUtils.isEmpty(gonderenUye) || StringUtils.isEmpty(isin) || StringUtils.isEmpty(ekTanim) ||
						StringUtils.isEmpty(adet) || StringUtils.isEmpty(alanUye) || StringUtils.isEmpty(alanHesap)
						|| StringUtils.isEmpty(takasTarihi) ||
						StringUtils.isEmpty(islemRef) || transAmount.compareTo(new BigDecimal(0)) == 0)
					ExceptionHandler.throwCSException("Alım seçili iken Gönderen Üye, Isin, Ek Tanım, Adet, Alan Uye, Alan Hesap," +
							" Valör Tarihi, İşlem Referansı bilgileri zorunlu alanlardır.");
			}

			if (!flagInternal) {

				if (!MKKDateTimeUtil.isEqualsDate(new MKKDateTime(takasTarihi), new MKKDateTime(true))) {
					throw new KSPException(ErrorConstants.KTE55_errorCode, "Dış işlemler için işlem/valor tarihi güncel tarihe eşit olmalıdır.");
				}

				if (StringUtils.isEmpty(takasYeri)) {
					throw new KSPException(ErrorConstants.KTE58_errorCode, "Dış işlemler için takas yeri zorunludur");
				}

				if ((StringUtils.isNotEmpty(fop95P) && StringUtils.isEmpty(fop97A))
						|| (StringUtils.isEmpty(fop95P) && StringUtils.isNotEmpty(fop97A))) {
					throw new KSPException(ErrorConstants.KTE59_errorCode, "FOP97A ve FOP95P ikisi boş veya dolu olmalıdır.");
				}

				if (!fop97A.matches("[A-Z0-9]{0,}")) {
					throw new KSPException(ErrorConstants.KTE60_errorCode, "FOP97A bilgisi Türkçe karakter içeremez.");
				}

				if (!FopUtil.checkIsinForExternal(isin)) {
					throw new KSPException(ErrorConstants.KTE53_errorCode,
							"Girilen ISIN bilgisi, dış işlemler  ISIN  listesinde (CROSS_LISTING_ISINS) yer almalıdır.");
				}
			}

			// Mesaj kayıt işlemi..
			spout = createMessage(inBag, KSPConstants.KIYMET_TRANSFER_ESLESTIRME, FopConstants.PURPOSE_NEW_FOP_TRANSFER);
			spout.put("INTEXT_FLAG", intExtFlag);
			spout.put("GONDERIM_ALIM", islemTipi);
			spout.put("GONDERIM_ALIM", islemTipi);
			spout.put("TAKAS_TARIHI", takasTarihi);
			spout.put("EK_TANIM", ekTanim);
			spout.put("ISIN", isin);
			spout.put("ADET", adet);
			spout.put("GONDEREN_UYE", gonderenUye);
			spout.put("GONDEREN_HESAP", gonderenHesap);
			spout.put("ALAN_UYE", alanUye);
			spout.put("ALAN_HESAP", alanHesap);
			spout.put("ISLEM_REF", islemRef);
			spout.put("ISLEM_TARIHI", alsatTarih);
			spout.put("TAKAS_YERI", takasYeri);
			spout.put("FOP_95P", fop95P);
			spout.put("FOP_97A", fop97A);

			if (StringUtils.equals(islemTipi, KSPConstants.FOP_MSG_TYPE_BUYER)) {
				spout.put("ALIS_MALIYETI", "");
				spout.put("VERGI_ORANI", "");
				spout.put("VERGI_NO", "");
				spout.put("TRANSFER_NEDENI", "");
				spout.put("YATIRIMCI_REF", "");
				spout.put("ONCELIK", "");
				spout.put("ALIS_TARIHI", "");
			}
			else {
				spout.put("ONCELIK", oncelik);
				spout.put("VERGI_NO", vergiNo);
				spout.put("ALIS_MALIYETI", alisMaliyeti);
				spout.put("VERGI_ORANI", vergiOrani);
				spout.put("TRANSFER_NEDENI", transferNedeni);
				spout.put("YATIRIMCI_REF", yatirimciRef);
				spout.put("ALIS_TARIHI", alisTarihi);
			}
			spout.put("PARCALI", parcali);
			spout.put("ORDER_INDEX", "1");
			spout.setServiceName(MksServiceEnum.FOP_NEW_TRANS);
			ServiceExecuter.execute(spout);

			message = " Mesajınız " + spout.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n";

			outBag.put("CORE_MESSAGE", message);
			outBag.put("CORE_INFO_MESSAGE_ID", KSPConstants.AURORA_CORE_INFO_MESSAGE_ID);
			outBag.put("ERROR", "N");
			outBag.put("MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			message = "Mesajınız " + orderIndex + ". emirde hata aldığı için kaydedilemedi.\n";
			message += "Hata Mesajı: " + e.getMessage();
			ExceptionHandler.throwCSException(message);
		}
		return outBag;
	}
}
