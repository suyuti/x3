package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.internal.AddressUtil;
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

public class TH96AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	/**
	 * SERVICE : ACCOUNT_TH96_GET_INV_ADDRESS input : REG_NO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH96_GET_INV_ADDRESS, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TH96_GET_INV_ADDRESS)
 public static CSBag getInvestorAddress(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String regNo = inBag.get("REG_NO").toString();

			SP service = new SP();
			service.put("REGISTRY_NO", regNo);
			service.put("ADDRESS_CLASS", "I");
			SP spOut = AddressUtil.getAddress(service);
			if (!spOut.isEmpty()) {
				if (!AddressUtil.TURKIYE.equals(spOut.getAsString("ADDRESS_TABLE", 0, "COUNTRY_CODE"))) {
					throw new KSPException("Yabancı adresler güncellenemez");
				}
				outBag.put("ADRES_CLASS", "I");
				outBag.put("ADDRESS_TYPE", spOut.getAsString("ADDRESS_TABLE", 0, "ADDRESS_TYPE"));
				outBag.put("PHONE", spOut.getAsString("ADDRESS_TABLE", 0, "PHONE"));
				outBag.put("MOBILE", spOut.getAsString("ADDRESS_TABLE", 0, "MOBILE"));
				outBag.put("FAX", spOut.getAsString("ADDRESS_TABLE", 0, "FAX"));
				outBag.put("EMAIL1", spOut.getAsString("ADDRESS_TABLE", 0, "EMAIL1"));
				outBag.put("POSTAL_CODE", spOut.getAsString("ADDRESS_TABLE", 0, "POSTAL_CODE"));
				outBag.put("DISTRICT", spOut.getAsString("ADDRESS_TABLE", 0, "DISTRICT"));
				outBag.put("WARD", spOut.getAsString("ADDRESS_TABLE", 0, "WARD"));
				outBag.put("TOWNSHIP", spOut.getAsString("ADDRESS_TABLE", 0, "TOWNSHIP"));
				outBag.put("ADDRESS1", spOut.getAsString("ADDRESS_TABLE", 0, "ADDRESS1"));
				outBag.put("ADDRESS2", spOut.getAsString("ADDRESS_TABLE", 0, "ADDRESS2"));
				outBag.put("ADDRESS3", spOut.getAsString("ADDRESS_TABLE", 0, "ADDRESS3"));
				outBag.put("COUNTRY_CODE", spOut.getAsString("ADDRESS_TABLE", 0, "COUNTRY_CODE"));
				outBag.put("CITY", spOut.getAsString("ADDRESS_TABLE", 0, "CITY"));
				outBag.put("WEB_SITE", spOut.getAsString("ADDRESS_TABLE", 0, "WEB_SITE"));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * SERVICE : ACCOUNT_TH96_NEW_MKK_INV_ADDRESS_UPDATE input :
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH96_NEW_MKK_INV_ADDRESS_UPDATE)
 public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_NEW_INV_ADDRESS_MKK_UPDATE);
			String userType = spIn.get("SENDER_TYPE").toString();
			if (!userType.equals(MKK_KULLANICISI)) {
				throw new KSPException(YT008_errorCode, "Mesajı gönderen MKK kullanıcısı olmalıdır.");
			}

			// Kullanıcının yetkisi var mı kontrolü.
			String mbrID = spIn.get("SENDER_MEMBER").toString();
			String userCode = spIn.get("SENDER").toString();
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP,
					AccountConstants.PURPOSE_NEW_INV_ADDRESS_MKK_UPDATE);
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Mesajı gönderen kullanıcının yetkisi olmalıdır.");
			}

			// MESAJIN İŞLENMESİ
			spIn.put("REG_NO", inBag.get("SICIL_NO").toString());
			spIn.put("IL", inBag.get("IL").toString());
			spIn.put("ILCE", inBag.get("ILCE").toString());
			spIn.put("POSTA_KODU", inBag.get("POSTA_KODU").toString());

			spIn.setServiceName(MksServiceEnum.ACCOUNT_NEW_INV_ADDRESS_MKK_UPDATE);
			ServiceExecuter.execute(spIn);

			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}