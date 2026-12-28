package tr.com.mkk.ksp.dvpe.presentation.aurora;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.dvpe.internal.DVPEConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class SVE10AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_SVE10_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String message = "";
		int orderIndex = 1;
		SP spout = null;

		try {

			String islemTipi = "", valorTarihi = "", ekTanim = "", isin = "", adet = "", gonderenUye = "", gonderenHesap = "", alanUye = "",
					alanHesap = "", islemRef = "",
					paraBirimi = "", kusuratFarkKabul = "", emktUye = "", emktHesap = "", emktSube = "", emktDepo = "";
			islemTipi = inBag.get("GONDERIM_ALIM").toString();
			islemRef = inBag.get("ISLEM_REF").toString();
			gonderenUye = inBag.get("GONDEREN_UYE").toString();
			gonderenHesap = inBag.get("GONDEREN_HESAP").toString();
			ekTanim = inBag.get("EK_TANIM").toString();
			isin = inBag.get("ISIN").toString();
			adet = inBag.get("ADET").toString();
			BigDecimal tutar = inBag.get("TUTAR").toBigDecimal();
			paraBirimi = inBag.get("PARA_BIRIMI").toString();
			kusuratFarkKabul = inBag.get("KUSURAT_KABUL").toString();
			alanUye = inBag.get("ALAN_UYE").toString();
			alanHesap = inBag.get("ALAN_HESAP").toString();
			valorTarihi = inBag.get("VALOR_TARIHI").toString();
			emktUye = inBag.get("EMKT_UYE").toString();
			emktHesap = inBag.get("EMKT_HESAP").toString();
			emktSube = inBag.get("EMKT_SUBE").toString();
			emktDepo = inBag.get("EMKT_DEPO").toString();
			BigDecimal transAmount = new BigDecimal(0);
			if (StringUtils.isNotBlank(adet))
				transAmount = new BigDecimal(adet);

			if (StringUtils.equals(islemTipi, DVPEConstants.PROCESS_TYPE_SELLER)) {
				if (StringUtils.isEmpty(gonderenUye) || StringUtils.isEmpty(gonderenHesap) || StringUtils.isEmpty(isin)
						|| StringUtils.isEmpty(ekTanim) ||
						StringUtils.isEmpty(adet) || StringUtils.isEmpty(alanUye) || StringUtils.isEmpty(alanHesap)
						|| StringUtils.isEmpty(valorTarihi) ||
						StringUtils.isEmpty(islemRef) || transAmount.compareTo(new BigDecimal(0)) == 0 || tutar.compareTo(new BigDecimal(0)) == 0
						|| StringUtils.isEmpty(paraBirimi) || StringUtils.isEmpty(kusuratFarkKabul))
					ExceptionHandler.throwCSException(
							"SVE18: Gönderim seçili iken Gönderen Üye, Gönderen Hesap, Isin, Ek Tanım, Adet, Alan Uye, Alan Hesap, Valor Tarihi, Tutar, Para Birimi, Küsürat Fark Kabul "
									+
									"İşlem Referansı bilgileri zorunlu alanlardır.");
				if (!(StringUtils.isEmpty(emktUye) && StringUtils.isEmpty(emktHesap) && StringUtils.isEmpty(emktSube)
						&& StringUtils.isEmpty(emktDepo)))
					ExceptionHandler.throwCSException("SVE03: EMKT bilgileri yalnızca alım talimatlarında iletilmelidir.");
			}
			else {
				if (StringUtils.isEmpty(gonderenUye) || StringUtils.isEmpty(isin) || StringUtils.isEmpty(ekTanim) ||
						StringUtils.isEmpty(adet) || StringUtils.isEmpty(alanUye) || StringUtils.isEmpty(alanHesap)
						|| StringUtils.isEmpty(valorTarihi) ||
						StringUtils.isEmpty(islemRef) || transAmount.compareTo(new BigDecimal(0)) == 0 || tutar.compareTo(new BigDecimal(0)) == 0
						|| StringUtils.isEmpty(paraBirimi) || StringUtils.isEmpty(kusuratFarkKabul))
					ExceptionHandler.throwCSException(
							"SVE19: Alım seçili iken Gönderen Üye, Isin, Ek Tanım, Adet, Alan Uye, Alan Hesap, Tutar, Para Birimi, Küsürat Fark Kabul "
									+
									" Valör Tarihi, İşlem Referansı bilgileri zorunlu alanlardır.");
			}
			if (!((StringUtils.isEmpty(emktUye) && StringUtils.isEmpty(emktSube) && StringUtils.isEmpty(emktDepo))
					|| (!StringUtils.isEmpty(emktUye) && !StringUtils.isEmpty(emktSube) && !StringUtils.isEmpty(emktDepo))))
				ExceptionHandler.throwCSException("SVE02: EMKT bilgilerinin tamamı dolu veya boş olmalıdır.");

			spout = createMessage(inBag, KSPConstants.SARTLI_VIRMAN_ESLESTIRME, DVPEConstants.PURPOSE_SVE10_NEW_ENTRY);

			SPUtil.copyCSBagIntoSP(inBag, spout);
			spout.put("ORDER_INDEX", "1");
			spout.setServiceName(MksServiceEnum.SVE10_NEW_ENTRY);
			ServiceExecuter.execute(spout);

			createScreenMessage(outBag, " Mesajınız " + spout.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n");
			outBag.put("ERROR", "N");
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			message = "Mesajınız " + orderIndex + ". emirde hata aldığı için kaydedilemedi.\n";
			message += "Hata Mesajı: " + e.getMessage();
			ExceptionHandler.throwCSException(message);
		}
		return outBag;
	}

}
