package tr.com.mkk.ksp.account.presentation.aurora;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Investor;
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

public class TH58AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	/**
	 * SERVICE : ACCOUNT_TH58_GET_INVESTOR input : REG_NO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH58_GET_INVESTOR, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TH58_GET_INVESTOR)
 public static CSBag getInvestor(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			int regNo = inBag.get("REG_NO").toInteger();
			Query<Investor> query = session.createQuery("select inv from Investor as inv where inv.registryNo = :criRegisterNumber ");
			query.setParameter("criRegisterNumber", regNo);
			List<Investor> list = query.list();
			if (list.size() > 0) {
				Investor inv = list.get(0);
				outBag.put("MERNIS", inv.getMernis() != null ? inv.getMernis().toString() : "");
				outBag.put("UNVAN", inv.getTitle());
				outBag.put("KIMLIK_TIPI", inv.getGercekTuzel());
				outBag.put("VERGI_NO", inv.getTaxNo());
				outBag.put("MUKELLEF_TURU", inv.getTaxpayerType());
				outBag.put("UYRUK", inv.getForeignFlg());
				outBag.put("SEKTOR_KODU", inv.getSector() != null ? inv.getSector().getSectorCode() : "");
				outBag.put("ALT_SEKTOR_KODU", inv.getSubSector() != null ? inv.getSubSector().getSubSectorCode() + "" : "");
				outBag.put("SWIFT", inv.getLei());
				outBag.put("VERGI_DAIRESI", inv.getTaxDept());
				outBag.put("ADI", inv.getFirstName());
				outBag.put("SOYADI", inv.getLastName());
				outBag.put("KIMLIK_SERI_NO", inv.getIdSerialNo());
				outBag.put("BABA_ADI", inv.getFatherName());
				outBag.put("ANNE_ADI", inv.getMotherName());
				outBag.put("DOGUM_TARIHI", inv.getBirthDate());
				outBag.put("DOGUM_YERI", inv.getBirthPlace());
				outBag.put("CINSIYET", inv.getGender());
				outBag.put("ULKE_KODU", inv.getCountry() != null ? inv.getCountry().getCountryCode() : "");
				outBag.put("SICIL_DURUMU", inv.getInvStat());
				outBag.put("KIMLIK_IL", inv.getNufKayitIl());
				outBag.put("KIMLIK_ILCE", inv.getNufKayitIlce());
				outBag.put("KIMLIK_MAHALLE", inv.getNufKayitMahKoy());
				outBag.put("CILT_NO", inv.getVolumeNo());
				outBag.put("AILE_SIRA_NO", inv.getFamilyRowNo());
				outBag.put("SIRA_NO", inv.getRowNo());
				outBag.put("MK_FLAG", inv.getMkFlag());
				outBag.put("MERSIS", inv.getMersis());
				outBag.put("MERSIS_TITLE", inv.getMersisTitle());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * SERVICE : save input :
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH58_NEW_MKK_INVESTOR_UPDATE)
 public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_NEW_INVESTOR_MKK_UPDATE);

			// Kullanıcının yetkisi var mı kontrolü.
			String mbrID = spIn.get("SENDER_MEMBER").toString();
			String userCode = spIn.get("SENDER").toString();
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP,
					AccountConstants.PURPOSE_NEW_INVESTOR_MKK_UPDATE);
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Mesajı gönderen kullanıcının yetkisi olmalıdır.");
			}
			String domReal = inBag.get("UYRUK").toString();
			String countryCode = inBag.get("ULKE_KODU").toString();
			String kimlikTipi = inBag.get("KIMLIK_TIPI").toString();

			if (domReal.equals(UYRUK_YERLI) && !countryCode.equals(TURKIYE) && !countryCode.equals("")) {
				throw new KSPException(TM818_errorCode, "Uyruk Yerli seçildi ise Ülke bilgisi Türkiye'den başka bir ülke seçilemez.");
			}

			if (domReal.equals(UYRUK_YABANCI) && countryCode.equals(TURKIYE) && !countryCode.equals("")) {
				throw new KSPException(TM817_errorCode, "Uyruk Yabancı seçildi ise Ülke bilgisi Türkiye seçilemez.");
			}

			if (inBag.existsBagKey("ADI"))
				inBag.put("ADI", inBag.get("ADI").toString().trim());
			if (inBag.existsBagKey("SOYADI"))
				inBag.put("SOYADI", inBag.get("SOYADI").toString().trim());
			if (inBag.existsBagKey("UNVAN"))
				inBag.put("UNVAN", inBag.get("UNVAN").toString().trim());

			// MESAJIN İŞLENMESİ
			spIn.put("REG_NO", inBag.get("SICIL_NO").toString());
			spIn.put("MERNIS", inBag.get("MERNIS").toString());
			spIn.put("UNVAN", inBag.get("UNVAN").toString());
			spIn.put("KIMLIK_TIPI", inBag.get("KIMLIK_TIPI").toString());
			spIn.put("VERGI_NO", inBag.get("VERGI_NO").toString());
			spIn.put("MUKELLEF_TURU", inBag.get("MUKELLEF_TURU").toString());
			spIn.put("UYRUK", inBag.get("UYRUK").toString());

			if (kimlikTipi.equals(KIMLIK_TUZEL) || (kimlikTipi.equals(KIMLIK_YATORTK) && domReal.equals(UYRUK_YERLI))) {
				spIn.put("SEKTOR_KODU", inBag.get("SEKTOR_KODU").toString());
				spIn.put("ALT_SEKTOR_KODU", inBag.get("ALT_SEKTOR_KODU").toString());
			}
			else {
				spIn.put("SEKTOR_KODU", "");
				spIn.put("ALT_SEKTOR_KODU", "");
			}
			spIn.put("SWIFT", inBag.get("SWIFT").toString());
			spIn.put("VERGI_DAIRESI", inBag.get("VERGI_DAIRESI").toString());
			spIn.put("ADI", inBag.get("ADI").toString());
			spIn.put("SOYADI", inBag.get("SOYADI").toString());
			spIn.put("KIMLIK_SERI_NO", inBag.get("KIMLIK_SERI_NO").toString());
			spIn.put("BABA_ADI", inBag.get("BABA_ADI").toString());
			spIn.put("ANNE_ADI", inBag.get("ANA_ADI").toString());
			
			if (AccountUtil.iscontainComma(inBag.get("ADI").toString()) || 
				AccountUtil.iscontainComma(inBag.get("SOYADI").toString()) || 
				AccountUtil.iscontainComma(inBag.get("UNVAN").toString()))
				throw new KSPException(ErrorConstants.TH050_errorCode, "Ad, Soyad ve Ünvan bilgilerinde Virgül olamaz. kontrolü sağlanmalıdır.");
			
			
			spIn.put("DOGUM_TARIHI", inBag.get("DOGUM_TARIHI").toString());
			spIn.put("DOGUM_YERI", inBag.get("DOGUM_YERI").toString());
			spIn.put("CINSIYET", inBag.get("CINSIYET").toString());
			spIn.put("ULKE_KODU", inBag.get("ULKE_KODU").toString());
			spIn.put("SICIL_DURUMU", inBag.get("SICIL_DURUMU").toString());
			spIn.put("BILDIRIM_YAPILMASIN", inBag.get("BILDIRIM_YAPILMASIN").toString());
			spIn.put("NEW_MERSIS", inBag.get("NEW_MERSIS").toString());
			spIn.put("NEW_MERSIS_TITLE", inBag.get("NEW_MERSIS_TITLE").toString());
			if (inBag.get("CHECK_MERNIS").toBoolean()) {
				if (inBag.get("MERNIS").toString().equals("")) {
					ExceptionHandler.throwCSException("'Mernis Bilgileri Değişiklik' için TC Kimlik No bildirilmiş olmalıdır.");
				}
			}
			spIn.put("CHECK_MERNIS", inBag.get("CHECK_MERNIS").toBoolean());
			spIn.put("MK_FLAG", inBag.get("MK_FLAG").toBoolean());

			spIn.setServiceName(MksServiceEnum.ACCOUNT_NEW_INVESTOR_MKK_UPDATE);
			ServiceExecuter.execute(spIn);

			// Kullanıcının Onay yetkisi var ise kayıt onaylanmaya çalışılır.

			authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP,
					AccountConstants.PURPOSE_CONFIRM_INVESTOR_MKK_UPDATE);
			if (!authBag.isEmpty()) {
				spIn.put("BIRTH_DATE", inBag.get("BIRTH_DATE").toString());
				spIn.setServiceName(MksServiceEnum.ACCOUNT_CONFIRM_INVESTOR_MKK_UPDATE);
				ServiceExecuter.execute(spIn);
			}

			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * SERVICE : ACCOUNT_TH58_GET_INVESTOR_MKK_UPDATE input : REG_NO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH58_GET_INVESTOR_MKK_UPDATE, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TH58_GET_INVESTOR_MKK_UPDATE)
 public static CSBag getInvestorMkkUpdate(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		try {
			spIn.put("REG_NO", inBag.get("REG_NO").toString());
			spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_MKK_UPDATE);
			SP spService = ServiceExecuter.execute(spIn);
			outBag = SPUtil.copySPIntoCSBag(spService);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * SERVICE : ACCOUNT_TH56_CONFIRM_INVESTOR_MKK_UPDATE input : OLD_REG_NO, NEW_REG_NO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH58_CONFIRM_MKK_INVESTOR_UPDATE)
 public static CSBag confirm(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP,
					AccountConstants.PURPOSE_CONFIRM_INVESTOR_MKK_UPDATE);

			// Kullanıcının yetkisi var mı kontrolü.
			String mbrID = spIn.get("SENDER_MEMBER").toString();
			String userCode = spIn.get("SENDER").toString();
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP,
					AccountConstants.PURPOSE_CONFIRM_INVESTOR_MKK_UPDATE);
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Mesajı gönderen kullanıcının yetkisi olmalıdır.");
			}

			boolean isChecked = false;
			int size = inBag.getSize("TABLE");
			spIn.setServiceName(MksServiceEnum.ACCOUNT_CONFIRM_INVESTOR_MKK_UPDATE);
			for (int i = 0; i < size; i++) {
				if (inBag.get("TABLE", i, "ONAY_IPTAL").toBoolean()) {
					isChecked = true;
					spIn.put("REG_NO", inBag.get("TABLE", i, "REG_NO").toString());
					spIn.put("KIMLIK_TIPI", inBag.get("TABLE", i, "KIMLIK_TIPI").toString());
					spIn.put("UYRUK", inBag.get("TABLE", i, "UYRUK").toString());
					spIn.put("NEW_UYRUK", inBag.get("TABLE", i, "NEW_UYRUK").toString());
					spIn.put("MK_FLAG", inBag.get("TABLE", i, "NEW_MK_FLAG").toString());
					ServiceExecuter.execute(spIn);
				}
			}

			if (isChecked) {
				createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
			}
			else {
				createScreenMessage(outBag, "Herhangi bir kayıt seçilmedi.");
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * SERVICE : ACCOUNT_TH58_CANCEL_INVESTOR_MKK_UPDATE input : REG_NO
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH58_CANCEL_MKK_INVESTOR_UPDATE)
 public static CSBag cancel(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_CANCEL_INVESTOR_MKK_UPDATE);

			// Kullanıcının yetkisi var mı kontrolü.
			String mbrID = spIn.get("SENDER_MEMBER").toString();
			String userCode = spIn.get("SENDER").toString();
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP,
					AccountConstants.PURPOSE_CANCEL_INVESTOR_MKK_UPDATE);
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Mesajı gönderen kullanıcının yetkisi olmalıdır.");
			}

			boolean isChecked = false;
			int size = inBag.getSize("TABLE");
			spIn.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_INVESTOR_MKK_UPDATE);
			for (int i = 0; i < size; i++) {
				if (inBag.get("TABLE", i, "ONAY_IPTAL").toBoolean()) {
					isChecked = true;
					spIn.put("REG_NO", inBag.get("TABLE", i, "REG_NO").toString());
					ServiceExecuter.execute(spIn);
				}
			}
			if (isChecked) {
				createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
			}
			else {
				createScreenMessage(outBag, "Herhangi bir kayıt seçilmedi.");
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}