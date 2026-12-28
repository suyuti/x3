/*
 * Created on 25.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.presentation.aurora;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;

/**
 * @author fseyhan
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class TH34AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	public static void validateAddress(CSBag inBag) throws CSException {
		try {

			String contactAdresType = inBag.get("ADRES_IRTIBAT_ADRES_TURU").toString();
			if (!contactAdresType.equals("")) {

				if (StringUtils.isNotBlank(inBag.get("ADRES_IRTIBAT_CEP_NO").toString())) {
					Pattern p = Pattern.compile(MOBIL_REG_EX);
					Matcher m = p.matcher(inBag.get("ADRES_IRTIBAT_CEP_NO").toString());
					if (!m.matches())
						ExceptionHandler.throwCSException("Cep Telefonu en az 10, en fazla 14 nümerik değerden oluşmalıdır. Örnek1: 5357654321 Örnek2: 05357654321 Örnek3: 00905357654321");
				}
				String contactCountry = inBag.get("ADRES_IRTIBAT_ULKE").toString();
				if (contactCountry.equals("")) {
					ExceptionHandler.throwCSException("İrtibat adresindeki 'Ülke' bilgisi zorunludur.");
				}
				if (contactCountry.equals(TURKIYE)) {
					if (!contactAdresType.equals(ADRES_ADNKS) && inBag.get("ADRES_IRTIBAT_IL").toString().equals("")) {
						ExceptionHandler.throwCSException("İrtibat adresindeki 'İl' bilgisi zorunludur.");
					}
					if (!contactAdresType.equals(ADRES_ADNKS) && inBag.get("ADRES_IRTIBAT_ILCE").toString().equals("")) {
						ExceptionHandler.throwCSException("İrtibat adresindeki 'İlçe' bilgisi zorunludur.");
					}
				}
				else {
					if (inBag.get("ADRES_IRTIBAT_YABANCI_IL").toString().equals("")) {
						ExceptionHandler.throwCSException("İrtibat adresindeki 'İl' bilgisi zorunludur.");
					}
				}
				if (!contactAdresType.equals(ADRES_ADNKS) && inBag.get("ADRES_IRTIBAT_ADRES1").toString().equals("")) {
					ExceptionHandler.throwCSException("İrtibat adresindeki 'Adres1' bilgisi zorunludur.");
				}

				String postaKodu = inBag.get("ADRES_IRTIBAT_POSTA_KODU").toString();
				if (contactCountry.equals(TURKIYE)) {
					if (!postaKodu.equals("") && postaKodu.length() != 5) {
						ExceptionHandler.throwCSException("İrtibat adresindeki posta kodu alanının uzunluğu 5 olmalıdır.");
					}
				}
				else {
					if (!postaKodu.equals("") && postaKodu.length() > 10) {
						ExceptionHandler.throwCSException("İrtibat adresindeki posta kodu alanının uzunluğu max 10 olmalıdır.");
					}
				}

			}
		}
		catch (Exception e) {
			handleException(e);
		}
	}

	/**
	 * SERVICE : ACCOUNT_UPDATE_ADDRESS
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH34_UPDATE_ADDRESS)
 public static CSBag update(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_UPDATE_ADDRESS);

			// MESAJIN İŞLENMESİ

			// PURPOSE SPECIFIC MESSAGE PROCESSING IF ANY....
			SPUtil.copyCSBagIntoSP(inBag, spIn);
			spIn.put("ORDER_INDEX", 0);

			validateAddress(inBag);

			// SERVICE CALL
			spIn.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_ADDRESS);
			ServiceExecuter.execute(spIn);

			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}