package tr.com.mkk.ksp.account.presentation.aurora;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;

public class TH35AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	/**
	 * Service Name : TH35_LIST_ADDRESS
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.TH35_LIST_ADDRESS, messagePurpose = AuroraPurposeEnum.PURPOSE_TH35_LIST_ADDRESS)
 public static CSBag listAddress(CSBag inBag) throws CSException {

		CSBag outBag = null;
		try {
			SP sp = new SP();
			SPUtil.copyCSBagIntoSP(inBag, sp);

			sp.setServiceName(MksServiceEnum.ACCOUNT_TH35_GET_ADDRESS);

			outBag = SPUtil.copySPIntoCSBag(ServiceExecuter.execute(sp));

		}
		catch (KSPException e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Service Name : TH35_LIST_INV_INFO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.TH35_LIST_INV_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_TH35_LIST_INV_INFO)
 public static CSBag listInvInfo(CSBag inBag) throws CSException {

		CSBag outBag = null;
		try {
			SP sp = new SP();
			SPUtil.copyCSBagIntoSP(inBag, sp);

			sp.setServiceName(MksServiceEnum.ACCOUNT_TH35_LIST_INV_INFO);

			outBag = SPUtil.copySPIntoCSBag(ServiceExecuter.execute(sp));

		}
		catch (KSPException e) {
			handleException(e);
		}
		return outBag;
	}

	public static void validateAddress(CSBag inBag) throws CSException {
		try {

			String contactAdresType = inBag.get("ADRES_IRTIBAT_ADRES_TURU").toString();
			if (!contactAdresType.equals("")) {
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
	 * SERVICE : TH35_UPDATE_ADDRESS
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.TH35_UPDATE_ADDRESS)
 public static CSBag update(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_TH35_UPDATE_ADDRESS);

			SPUtil.copyCSBagIntoSP(inBag, spIn);
			spIn.put("ORDER_INDEX", 0);

			validateAddress(inBag);
			if (StringUtils.isBlank(inBag.get("MKK_SICIL_NO").toString()))
				ExceptionHandler.throwCSException("Lütfen yatırımcı bilgisi seciniz");

			spIn.setServiceName(MksServiceEnum.ACCOUNT_TH35_UPDATE_ADDRESS);
			ServiceExecuter.execute(spIn);

			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}