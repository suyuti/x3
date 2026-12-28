/*
 * Created on 25.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.presentation.aurora;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.internal.InvestorUtil;
import tr.com.mkk.ksp.account.mernis.MaliyeUtil;
import tr.com.mkk.ksp.account.mernis.TaxIdentityInfo;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.InvestorUpdate;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * @author fseyhan
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class TH38AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	/**
	 * SERVICE : MKK_TH38_UPDATE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH38_UPDATE)
 public static CSBag update(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String msg = "";
		SP spIn = null;
		try {
			validateInvestor(inBag);

			// mesajın ms10 a gönderilmesi
			SP spMessage = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_UPDATE_INVESTOR);

			// MESAJIN İŞLENMESİ
			// PURPOSE SPECIFIC MESSAGE PROCESSING IF ANY....

			String mbrID = inBag.get("MBR_ID").toString();
			String accNo = inBag.get("ACC_NO").toString();
			String userCode = inBag.get("SENDER").toString();
			String organization = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();
			String investorOid = inBag.get("OID").toString();

			boolean yerliGercek = false;// otomatik onay flagleri
			boolean vergiNoDegisti = false;
			boolean unvaniDegisti = false;
			int rowCount = inBag.getSize("TABLE");

			for (int i = 0; i < rowCount; i++) {
				if (investorOid.equals(inBag.get("TABLE", i, "OID").toString())) {
					String degisiklik = (inBag.existsBagKey("TABLE", i, "DEGISTI")) ? inBag.get("TABLE", i, "DEGISTI").toString() : "";

					boolean degisiklikVar = (degisiklik.equals("1") ? true : false);
					if (degisiklikVar) {
						String criRegisterNo = inBag.get("TABLE", i, "MKK_SICIL_NO").toString();
						if (!InvestorUtil.isInvestorDefinedInMbr(criRegisterNo, mbrID)) {
							throw new KSPException(Y001_errorCode, "Yatırımcı sicil numarası üye koduna ait olmalıdır.");
						}

						InvestorUpdate investorUpdate = AccountUtil.getInvestorUpdate(mbrID, criRegisterNo, DEGISIKLIK_TAMAM, DEGISIKLIK_IPTAL);
						if (investorUpdate != null)
							throw new KSPException(Y175_errorCode,
									"MKK SİCİL BİLGİ DEĞİŞİKLİK Listesinde sicil numarası için durumu “OK” veya “IP” olmayan bir kayıt olmamalıdır.");

					
						if (AccountUtil.iscontainComma(inBag.get("TABLE", i, "UNVANI").toString()) || 
								AccountUtil.iscontainComma(inBag.get("TABLE", i, "ADI").toString()) ||  
								AccountUtil.iscontainComma(inBag.get("TABLE", i, "SOYADI").toString()))
								throw new KSPException(ErrorConstants.TH050_errorCode, "Ad, Soyad ve Ünvan bilgilerinde Virgül olamaz. kontrolü sağlanmalıdır.");
						
						String domReal = inBag.get("TABLE", i, "UYRUK").toString();// Uyruk
																					// :
																					// Yerli/yabancı
						String real = inBag.get("TABLE", i, "KIMLIK_TIPI").toString();// Kimlik
																						// tipi
																						// :
																						// Gerçek,Tüzel,Fon,YatOrtk,Diğer
						String taxNo = inBag.get("TABLE", i, "VERGI_KIMLIK_NO").toString();
						String title = inBag.get("TABLE", i, "UNVANI").toString();
						String country = inBag.get("TABLE", i, "ULKE").toString();
						if (domReal.equals(UYRUK_YABANCI)) {
							if (country.equals(TURKIYE) && !country.equals("")) {
								throw new KSPException(TM817_errorCode, "Uyruk Yabancı seçildi ise Ülke bilgisi Türkiye seçilemez.");
							}
						}
						if (domReal.equals(UYRUK_YABANCI) && (real.equals(KIMLIK_TUZEL) || real.equals(KIMLIK_FON) || real.equals(KIMLIK_DIGER))) {
							if (country.equals("")) {
								throw new KSPException(TM597_errorCode,
										"Uyrugu yabanci, kimlik tipi tuzel,fon ve diger ise ulke kodu bos gecilemez.");
							}
						}

						if (!yerliGercek) {// bir kere true olması yeterli
							yerliGercek = domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK);
						}

						Investor investor = AccountUtil.getInvestorByRegNo(criRegisterNo, null);

						Account acc = AccountUtil.getAccount(mbrID, accNo, true);

						if (investor == null)
							throw new KSPException("Sicil kaydı bulunamamıştır.");

						if ((investor.getInvStat().equalsIgnoreCase(PASIF) || acc.getAccBannedStat().equalsIgnoreCase(GECICI_ISLEM_YAPAMAZ)))
							throw new KSPException(Y309_errorCode, "Sicil 'Pasif' veya Hesap MKK'da işlem yapamaz olmamalıdır.");

						if (StringUtils.isNotBlank(investor.getTaxNo()) && "".equals(taxNo))
							throw new KSPException(Y215_errorCode, "");

						if (!vergiNoDegisti || !unvaniDegisti) {

							vergiNoDegisti = (((investor.getTaxNo() == null) && !taxNo.equals("")) ||
									((investor.getTaxNo() != null) && !investor.getTaxNo().equals(taxNo)));

							unvaniDegisti = (((investor.getTitle() == null) && !title.equals("")) ||
									((investor.getTitle() != null) && !investor.getTitle().equals(title)));
						}

						if (vergiNoDegisti) {
							if (!((domReal.equalsIgnoreCase(UYRUK_YERLI) && (real.equalsIgnoreCase(KIMLIK_GERCEK))) ||
									(domReal.equalsIgnoreCase(UYRUK_YABANCI) && (real.equalsIgnoreCase(KIMLIK_GERCEK))
											&& investor.getMernis() != null))) {

								TaxIdentityInfo maliye = MaliyeUtil.maliyeQueryDP(taxNo);
								if (StringUtils.isNotBlank(taxNo) && StringUtils.isNotEmpty(maliye.getErrDesc())) {
									throw new KSPException(Y065_errorCode, "MALIYE tablosunda böyle bir kayıt yoktur.");
								}
							}
						}
					}
					if (unvaniDegisti)
						if (AccountUtil.getInvestorByTitle(inBag.get("TABLE", i, "UNVANI").toString(), "") != null) {
							throw new KSPException(Y167_errorCode, "Unvan değiştirildiyse INVESTORS Listesinde aynı unvan olmamalıdır.");
						}

					unvaniDegisti = false;
				}
			}

			ArrayList arrTax = new ArrayList();
			ArrayList arrTitle = new ArrayList();
			for (int i = 0; i < rowCount; i++) {
				if (investorOid.equals(inBag.get("TABLE", i, "OID").toString())) {
					String taxNo = inBag.get("TABLE", i, "VERGI_KIMLIK_NO").toString();
					if (!taxNo.equals("")) {
						if (arrTax.contains(taxNo)) {
							throw new KSPException(Y159_errorCode, "Hesap Müşterek ise eşleştirilen kimlikler birbirinden farklı olmalıdır.");
						}
						else {
							arrTax.add(taxNo);
						}
					}
					else {// kimlik tipi diğer
						String title = inBag.get("TABLE", i, "UNVANI").toString();
						if (arrTitle.contains(title) && !"".equals(title)) {
							throw new KSPException(Y159_errorCode, "Hesap Müşterek ise eşleştirilen kimlikler birbirinden farklı olmalıdır.");
						}
						else {
							arrTitle.add(title);
						}
					}
				}
			}

			for (int i = 0; i < rowCount; i++) {
				if (investorOid.equals(inBag.get("TABLE", i, "OID").toString())) {
					spIn = new SP();
					spIn.put("MEMBER_ID", mbrID);
					spIn.put("ACC_NO", accNo);
					spIn.putAll(spMessage);
					String degisiklik = (inBag.existsBagKey("TABLE", i, "DEGISTI")) ? inBag.get("TABLE", i, "DEGISTI").toString() : "";
					boolean degisiklikVar = (degisiklik.equals("1") ? true : false);
					if (degisiklikVar) {
						spIn.put("ORDER_INDEX", i);
						String domReal = inBag.get("TABLE", i, "UYRUK").toString();// Uyruk
																					// :
																					// Yerli/yabancı
						String real = inBag.get("TABLE", i, "KIMLIK_TIPI").toString();// Kimlik
																						// tipi
																						// :
																						// Gerçek,Tüzel,Fon,YatOrtk,Diğer
						String partnerPct = inBag.get("TABLE", i, "ORTAKLIK_ORANI").toString();
						String taxPayerType = inBag.get("TABLE", i, "MUKELLEF_TURU").toString();
						spIn.put("UYRUK", domReal);
						spIn.put("KIMLIK_TIPI", real);
						spIn.put("ORTAKLIK_ORANI", partnerPct);
						spIn.put("MUKELLEF_TURU", taxPayerType);
						spIn.put("KURUM", organization);

						spIn.put("MKK_SICIL_NO", inBag.get("TABLE", i, "MKK_SICIL_NO").toString());
						if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) {
							if (inBag.get("TABLE", i, "CHECK_MERNIS").toBoolean()) {
								if (inBag.get("TABLE", i, "TC_KIMLIK_NO").toString().equals("")) {
									ExceptionHandler.throwCSException(
											"Kimlik tipi yerli gerçek ise; 'Mernis Bilgileri Değişiklik' için TC Kimlik No bildirilmiş olmalıdır.");
								}
								spIn.put("CHECK_MERNIS", inBag.get("TABLE", i, "CHECK_MERNIS").toBoolean());
								spIn.put("TC_KIMLIK_NO", inBag.get("TABLE", i, "TC_KIMLIK_NO").toString());
								spIn.put("MUKELLEF_TURU", inBag.get("TABLE", i, "MUKELLEF_TURU").toString());
								spIn.put("ULKE", inBag.get("TABLE", i, "ULKE").toString());

							}
							else {
								spIn.put("MUKELLEF_TURU", inBag.get("TABLE", i, "MUKELLEF_TURU").toString());
							}
						}
						else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL)) {
							spIn.put("UNVANI", inBag.get("TABLE", i, "UNVANI").toString());
							spIn.put("VERGI_KIMLIK_NO", inBag.get("TABLE", i, "VERGI_KIMLIK_NO").toString());
							spIn.put("VERGI_DAIRESI", inBag.get("TABLE", i, "VERGI_DAIRESI").toString());
							spIn.put("SWIFT_KODU", inBag.get("TABLE", i, "SWIFT_KODU").toString());
							spIn.put("ULKE", inBag.get("TABLE", i, "ULKE").toString());
						}
						else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_YATORTK)) {
							spIn.put("UNVANI", inBag.get("TABLE", i, "UNVANI").toString());
							spIn.put("VERGI_KIMLIK_NO", inBag.get("TABLE", i, "VERGI_KIMLIK_NO").toString());
							spIn.put("SWIFT_KODU", inBag.get("TABLE", i, "SWIFT_KODU").toString());
							spIn.put("VERGI_DAIRESI", inBag.get("TABLE", i, "VERGI_DAIRESI").toString());
							spIn.put("ULKE", inBag.get("TABLE", i, "ULKE").toString());
						}
						else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_FON)) {
							spIn.put("UNVANI", inBag.get("TABLE", i, "UNVANI").toString());
							spIn.put("SWIFT_KODU", inBag.get("TABLE", i, "SWIFT_KODU").toString());
							spIn.put("VERGI_KIMLIK_NO", inBag.get("TABLE", i, "VERGI_KIMLIK_NO").toString());
							spIn.put("VERGI_DAIRESI", inBag.get("TABLE", i, "VERGI_DAIRESI").toString());
							spIn.put("ULKE", inBag.get("TABLE", i, "ULKE").toString());
						}
						else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK)) {
							if (inBag.get("TABLE", i, "CHECK_MERNIS").toBoolean()) {
								if (inBag.get("TABLE", i, "TC_KIMLIK_NO").toString().equals("")) {
									ExceptionHandler.throwCSException(
											"Kimlik tipi yabancı gerçek ise; 'Mernis Bilgileri Değişiklik' için Yabancı Kimlik No bildirilmiş olmalıdır.");
								}
								spIn.put("CHECK_MERNIS", inBag.get("TABLE", i, "CHECK_MERNIS").toBoolean());
								spIn.put("CHECK_BLUE_CARD", inBag.get("TABLE", i, "CHECK_BLUE_CARD").toBoolean());
								spIn.put("TC_KIMLIK_NO", inBag.get("TABLE", i, "TC_KIMLIK_NO").toString());
								spIn.put("MUKELLEF_TURU", inBag.get("TABLE", i, "MUKELLEF_TURU").toString());
								spIn.put("ULKE", inBag.get("TABLE", i, "ULKE").toString());
							}
							else {
								spIn.put("ADI", inBag.get("TABLE", i, "ADI").toString());
								spIn.put("SOYADI", inBag.get("TABLE", i, "SOYADI").toString());
								spIn.put("KIMLIK_SERI_NO", inBag.get("TABLE", i, "KIMLIK_SERI_NO").toString());
								spIn.put("BABA_ADI", inBag.get("TABLE", i, "BABA_ADI").toString());
								spIn.put("ANNE_ADI", inBag.get("TABLE", i, "ANNE_ADI").toString());
								spIn.put("ULKE", inBag.get("TABLE", i, "ULKE").toString());
								spIn.put("DOGUM_YERI", inBag.get("TABLE", i, "DOGUM_YERI").toString());
								spIn.put("DOGUM_TARIHI", inBag.get("TABLE", i, "DOGUM_TARIHI").toString());
								spIn.put("CINSIYETI", inBag.get("TABLE", i, "CINSIYETI").toString());
								spIn.put("VERGI_KIMLIK_NO", inBag.get("TABLE", i, "VERGI_KIMLIK_NO").toString());
								spIn.put("CHECK_BLUE_CARD", inBag.get("TABLE", i, "CHECK_BLUE_CARD").toBoolean());

								Investor tmpInvestor = AccountUtil.getInvestorForeignReal(
										inBag.get("TABLE", i, "ADI").toString(),
										inBag.get("TABLE", i, "SOYADI").toString(),
										inBag.get("TABLE", i, "BABA_ADI").toString(),
										inBag.get("TABLE", i, "ANNE_ADI").toString(),
										inBag.get("TABLE", i, "ULKE").toString(),
										inBag.get("TABLE", i, "DOGUM_YERI").toString(),
										inBag.get("TABLE", i, "DOGUM_TARIHI").toString(),
										inBag.get("TABLE", i, "CINSIYETI").toString(),
										"");
								if (tmpInvestor != null
										&& tmpInvestor.getRegistryNo() != (Integer.parseInt(inBag.get("TABLE", i, "MKK_SICIL_NO").toString()))) {
									throw new KSPException(Y178_errorCode,
											"Yabancı gerçek kişiye ait bir sicilde değişiklik yapıldıysa sistemde aynı verilere sahip bir yabancı gerçek kişi olmamalıdır.");
								}
							}
						}
						else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_TUZEL)) {
							spIn.put("UNVANI", inBag.get("TABLE", i, "UNVANI").toString());
							spIn.put("SWIFT_KODU", inBag.get("TABLE", i, "SWIFT_KODU").toString());
							spIn.put("SEKTOR", inBag.get("TABLE", i, "SEKTOR").toString());
							spIn.put("ALT_SEKTOR", inBag.get("TABLE", i, "ALT_SEKTOR").toString());
							spIn.put("VERGI_KIMLIK_NO", inBag.get("TABLE", i, "VERGI_KIMLIK_NO").toString());
							spIn.put("VERGI_DAIRESI", inBag.get("TABLE", i, "VERGI_DAIRESI").toString());
							spIn.put("ULKE", inBag.get("TABLE", i, "ULKE").toString());
						}
						else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_FON)) {
							spIn.put("UNVANI", inBag.get("TABLE", i, "UNVANI").toString());
							spIn.put("SWIFT_KODU", inBag.get("TABLE", i, "SWIFT_KODU").toString());
							spIn.put("VERGI_KIMLIK_NO", inBag.get("TABLE", i, "VERGI_KIMLIK_NO").toString());
							spIn.put("VERGI_DAIRESI", inBag.get("TABLE", i, "VERGI_DAIRESI").toString());
							spIn.put("ULKE", inBag.get("TABLE", i, "ULKE").toString());
						}
						else if (real.equals(KIMLIK_DIGER)) {
							spIn.put("UNVANI", inBag.get("TABLE", i, "UNVANI").toString());

							spIn.put("VERGI_KIMLIK_NO", inBag.get("TABLE", i, "VERGI_KIMLIK_NO").toString());
							spIn.put("VERGI_DAIRESI", inBag.get("TABLE", i, "VERGI_DAIRESI").toString());
							spIn.put("SWIFT_KODU", inBag.get("TABLE", i, "SWIFT_KODU").toString());
							if (domReal.equals(UYRUK_YABANCI))
								spIn.put("ULKE", inBag.get("TABLE", i, "ULKE").toString());
						}
						
						spIn.put("NEW_BIRTH_DATE", inBag.get("NEW_BIRTH_DATE").toString());
						spIn.put("OLD_BIRTH_DATE", inBag.get("TABLE", i, "DOGUM_TARIHI").toString());

						spIn.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_REG_INVESTOR);
						ServiceExecuter.execute(spIn);
					}
				}
			}

			/**
			 * Vergi no sahasında değişiklik yapılmadıysa ve kimlik yerli gerçek değil ise ve kullanıcının sicil bilgileri değişiklik onay işlemine yetkisi var ise kayıt onaylanmaya çalışılır.
			 */
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP,
					AccountConstants.PURPOSE_UPDATE_INVESTOR_CONFIRM);
			if (!authBag.isEmpty()) {
				try {
					inBag.put("FROM_TH38", "true");
					inBag.put("FROM", "TH40");
					TH40AU.updateInvestorConfirm(inBag);
				}
				catch (Exception e) {
					msg = e.getMessage();
				}
			}
			if (null != spIn && StringUtils.isEmpty(msg)) {
				createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
			}
			else {
				createScreenMessage(outBag, msg);
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * SERVICE : MKK_TH38_VALIDATE_INVESTOR
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	public static CSBag validateInvestor(CSBag inBag) throws CSException {
		try {
			int rowCount = inBag.getSize("TABLE");
			final int taxNoLength = 10;
			final int mernisNoLength = 11;
			boolean isChanged = false;
			inBag.put("MEMBER_ID", inBag.get("MBR_ID").toString());

			Hashtable table = inBag.getColumns("TABLE", 0);
			Enumeration enumeration = table.keys();
			while (enumeration.hasMoreElements() && !isChanged) {
				String key = enumeration.nextElement().toString();
				if (key.equals("DEGISTI"))
					continue;
				int i = 0;
				while (!isChanged && i < rowCount) {
					String orgValue = inBag.get("ORG_TABLE", i, key).toString();
					String value = inBag.get("TABLE", i, key).toString();
					if (!orgValue.equals(value) && !orgValue.trim().equals(value.trim()))
						isChanged = true;
					i++;
				}
			}

			if (!isChanged)
				ExceptionHandler.throwCSException(new KSPException(Y305_errorCode, "Herhangi bir değişiklik yapılmadı."));

			for (int i = 0; i < rowCount; i++) {

				String degisiklik = (inBag.existsBagKey("TABLE", i, "DEGISTI")) ? inBag.get("TABLE", i, "DEGISTI").toString() : "";
				boolean degisiklikVar = (degisiklik.equals("1") ? true : false);
				if (degisiklikVar) {

					if ((inBag.existsBagKey("TABLE", i, "UNVANI") && inBag.get("TABLE", i, "UNVANI").toString().indexOf("&") > -1)
							|| (inBag.existsBagKey("TABLE", i, "ADI") && inBag.get("TABLE", i, "ADI").toString().indexOf("&") > -1) ||
							(inBag.existsBagKey("TABLE", i, "SOYADI") && inBag.get("TABLE", i, "SOYADI").toString().indexOf("&") > -1)) {
						ExceptionHandler.throwCSException(new KSPException(TM559_errorCode, "Ad, soyad, unvan bilgisi & karekteri içermemelidir"));
					}

					String domReal = inBag.get("TABLE", i, "UYRUK").toString();// Uyruk
																				// :
																				// Yerli/yabancı
					String real = inBag.get("TABLE", i, "KIMLIK_TIPI").toString();// Kimlik
																					// tipi
																					// :
																					// Gerçek,Tüzel,Fon,YatOrtk,Diğer
					String taxNo = inBag.get("TABLE", i, "VERGI_KIMLIK_NO").toString();// Vergi
																						// No
					String tcKimlikNo = inBag.get("TABLE", i, "TC_KIMLIK_NO").toString();

					if (inBag.existsBagKey("TABLE", i, "ADI"))
						inBag.put("TABLE", i, "ADI", inBag.get("TABLE", i, "ADI").toString().trim());
					if (inBag.existsBagKey("TABLE", i, "SOYADI"))
						inBag.put("TABLE", i, "SOYADI", inBag.get("TABLE", i, "SOYADI").toString().trim());
					if (inBag.existsBagKey("TABLE", i, "UNVANI"))
						inBag.put("TABLE", i, "UNVANI", inBag.get("TABLE", i, "UNVANI").toString().trim());

					// PRT-11614 ile vergi no girilmişse uzunluğu 10 olmalıdır
					// hatası her durumda verilecek
					if (!((domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK))
					        || (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)))) {
						if (!inBag.get("TABLE", i, "CHECK_MERNIS").toBoolean()) {
							if (!taxNo.equals("") && taxNo.length() < taxNoLength) {
								ExceptionHandler.throwCSException("'Vergi No' alanın 10 karakterden uzun olmalıdır.");
							}
						}
					}
					if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) {

						boolean checkMernis = inBag.get("TABLE", i, "CHECK_MERNIS").toBoolean();
						String mernisNo = inBag.get("TABLE", i, "TC_KIMLIK_NO").toString();
						
						if (mernisNo.isEmpty()) {
							ExceptionHandler.throwCSException("Yerli gerçek yatırımcı için 'TC Kimlik No' bilgisi zorunludur.");
						}
						
						if (tcKimlikNo.equals("") || !tcKimlikNo.equals(taxNo)) {
							ExceptionHandler.throwCSException("Yerli gerçek olmayan yatırımcı için 'Vergi No' bilgisi 'TC Kimlik No' bilgisine eşit olmalıdır.");
						}
						
						if (checkMernis && mernisNo.equals("")) {
							ExceptionHandler.throwCSException(
									"Kimlik tipi yerli gerçek ise; 'Mernis Bilgileri Değişiklik' için TC Kimlik No bildirilmiş olmalıdır.");
						}
						else if (checkMernis && mernisNo.length() != mernisNoLength) {
							ExceptionHandler
									.throwCSException("Kimlik tipi yerli gerçek ise; Bildirilen 'TC Kimlik No' alanının uzunluğu 11 olmalıdır.");
						}

						if (TAM_MUKELLEF.equals(inBag.get("TABLE", i, "MUKELLEF_TURU").toString())) {
							if (taxNo.equals("")) {
								ExceptionHandler.throwCSException("Yerli gerçek yatırımcı için 'Vergi No' bilgisi zorunludur.");
							}
						}
						if (inBag.get("TABLE", i, "ADI").toString().equals("")) {
							ExceptionHandler.throwCSException("Yerli gerçek yatırımcı için 'Ad' bilgisi zorunludur.");
						}
						if (inBag.get("TABLE", i, "SOYADI").toString().equals("")) {
							ExceptionHandler.throwCSException("Yerli gerçek yatırımcı için 'Soyad' bilgisi zorunludur.");
						}
						if (inBag.get("TABLE", i, "DOGUM_TARIHI").toString().equals("")) {
							ExceptionHandler.throwCSException("Yerli gerçek yatırımcı için 'Dogum Tarihi' bilgisi zorunludur.");
						}
						if (inBag.get("TABLE", i, "ULKE").toString().equals("")) {
							ExceptionHandler.throwCSException("Yerli gerçek yatırımcı için 'Ülke' bilgisi zorunludur.");
						}
					}
					else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL)) {

						if (taxNo.equals("")) {
							ExceptionHandler.throwCSException("Yerli tüzel yatırımcı için 'Vergi No' bilgisi zorunludur.");
						}
											
						if (inBag.get("TABLE", i, "UNVANI").toString().equals("")) {
							ExceptionHandler.throwCSException("Yerli tüzel yatırımcı için 'Ünvan' bilgisi zorunludur.");
						}

						if (inBag.get("TABLE", i, "VERGI_DAIRESI").toString().equals("")) {
							ExceptionHandler.throwCSException("Yerli tüzel yatırımcı için 'Vergi Dairesi' bilgisi zorunludur.");
						}
						
						if (inBag.get("TABLE", i, "ULKE").toString().equals("")) {
							ExceptionHandler.throwCSException("Yerli tüzel yatırımcı için 'Ülke' bilgisi zorunludur.");
						}

					}
					else if (real.equals(KIMLIK_YATORTK)) {

						if (taxNo.equals("")) {
							ExceptionHandler.throwCSException("Yatırım ortaklığı için 'Vergi No' bilgisi zorunludur.");
						}
						if (inBag.get("TABLE", i, "UNVANI").toString().equals("")) {
							ExceptionHandler.throwCSException("Yatırım ortaklıkları için 'Ünvan' bilgisi zorunludur.");
						}
						if (inBag.get("TABLE", i, "VERGI_DAIRESI").toString().equals("")) {
							ExceptionHandler.throwCSException("Yatırım ortaklıkları için 'Vergi Dairesi' bilgisi zorunludur.");
						}
						if (inBag.get("TABLE", i, "ULKE").toString().equals("")) {
							ExceptionHandler.throwCSException("Yerli Yatırım ortaklıkları için 'Ülke' bilgisi zorunludur.");
						}
					}
					else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_FON)) {

						if (taxNo.equals("")) {
							ExceptionHandler.throwCSException("Yerli fon için 'Vergi No' bilgisi zorunludur.");
						}
						if (inBag.get("TABLE", i, "UNVANI").toString().equals("")) {
							ExceptionHandler.throwCSException("Yerli fon için 'Ünvan' bilgisi zorunludur.");
						}
						if (inBag.get("TABLE", i, "VERGI_DAIRESI").toString().equals("")) {
							ExceptionHandler.throwCSException("Yerli fon için 'Vergi Dairesi' bilgisi zorunludur.");
						}
						if (inBag.get("TABLE", i, "ULKE").toString().equals("")) {
							ExceptionHandler.throwCSException("Yerli fon yatırımcı için 'Ülke' bilgisi zorunludur.");
						}

					}
					else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK)) {
						boolean checkMernis = inBag.get("TABLE", i, "CHECK_MERNIS").toBoolean();
						
						if (checkMernis) {
							String mernisNo = inBag.get("TABLE", i, "TC_KIMLIK_NO").toString();
							if (checkMernis && mernisNo.equals("")) {
								ExceptionHandler.throwCSException(
										"Kimlik tipi yabancı  gerçek ise; 'Mernis Bilgileri Değişiklik' için TC Kimlik No bildirilmiş olmalıdır.");
							}
							else if (checkMernis && mernisNo.length() != mernisNoLength) {
								ExceptionHandler.throwCSException(
										"Kimlik tipi yabancı gerçek ise; Bildirilen 'TC Kimlik No' alanının uzunluğu 11 olmalıdır.");
							}

							if (TAM_MUKELLEF.equals(inBag.get("TABLE", i, "MUKELLEF_TURU").toString())) {
								if (taxNo.equals("")) {
									ExceptionHandler.throwCSException("Yabancı gerçek yatırımcı için 'Vergi No' bilgisi zorunludur.");
								}
							}
							if (inBag.get("TABLE", i, "ADI").toString().equals("")) {
								ExceptionHandler.throwCSException("Yabancı gerçek yatırımcı için 'Ad' bilgisi zorunludur.");
							}
							if (inBag.get("TABLE", i, "SOYADI").toString().equals("")) {
								ExceptionHandler.throwCSException("Yabancı gerçek yatırımcı için 'Soyad' bilgisi zorunludur.");
							}
							if (inBag.get("TABLE", i, "DOGUM_TARIHI").toString().equals("")) {
								ExceptionHandler.throwCSException("Yabancı gerçek yatırımcı için 'Dogum Tarihi' bilgisi zorunludur.");
							}
							if (inBag.get("TABLE", i, "ULKE").toString().equals("")) {
								ExceptionHandler.throwCSException("Yabancı gerçek yatırımcı için 'Ülke' bilgisi zorunludur.");
							}
						}
						else {

							String taxPayerType = inBag.get("TABLE", i, "MUKELLEF_TURU").toString();
							if (TAM_MUKELLEF.equals(taxPayerType) && taxNo.equals(""))
								ExceptionHandler.throwCSException("Yabancı gerçek yatırımcı için 'Vergi No' bilgisi zorunludur.");
							if (inBag.get("TABLE", i, "ADI").toString().equals("")) {
								ExceptionHandler.throwCSException("Yabancı gerçek yatırımcı için 'Ad' bilgisi zorunludur.");
							}
							if (inBag.get("TABLE", i, "SOYADI").toString().equals("")) {
								ExceptionHandler.throwCSException("Yabancı gerçek yatırımcı için 'Soyad' bilgisi zorunludur.");
							}
							if (inBag.get("TABLE", i, "BABA_ADI").toString().equals("")) {
								ExceptionHandler.throwCSException("Yabancı gerçek yatırımcı için 'Baba Adı' billgisi zorunludur.");
							}
							if (inBag.get("TABLE", i, "ANNE_ADI").toString().equals("")) {
								ExceptionHandler.throwCSException("Yabancı gerçek yatırımcı için 'Anne Adı' bilgisi zorunludur.");
							}
							if (inBag.get("TABLE", i, "ULKE").toString().equals("")) {
								ExceptionHandler.throwCSException("Yabancı gerçek yatırımcı için 'Ülke' bilgisi zorunludur.");
							}
							if (inBag.get("TABLE", i, "DOGUM_YERI").toString().equals("")) {
								ExceptionHandler.throwCSException("Yabancı gerçek yatırımcı için 'Doğum Yeri' billgisi zorunludur.");
							}
							if (inBag.get("TABLE", i, "DOGUM_TARIHI").toString().equals("")) {
								ExceptionHandler.throwCSException("Yabancı gerçek yatırımcı için 'Doğum Tarihi' bilgisi zorunludur.");
							}
							if (inBag.get("TABLE", i, "CINSIYETI").toString().equals("")) {
								ExceptionHandler.throwCSException("Yabancı gerçek yatırımcı için 'Cinsiyet' bilgisi zorunludur.");
							}
						}
					}
					else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_TUZEL)) {
						String taxPayerType = inBag.get("TABLE", i, "MUKELLEF_TURU").toString();
						if (taxPayerType.equals(TAM_MUKELLEF)) {
							if (taxNo.equals("")) {
								ExceptionHandler.throwCSException("Yabancı Tüzel için 'Vergi No' bilgisi zorunludur.");
							}
							if (inBag.get("TABLE", i, "VERGI_DAIRESI").toString().equals("")) {
								ExceptionHandler.throwCSException("Yabancı tüzel yatırımcı için 'Vergi Dairesi' bilgisi zorunludur.");
							}
						}
						if (inBag.get("TABLE", i, "UNVANI").toString().equals("")) {
							ExceptionHandler.throwCSException("Yabancı tüzel yatırımcı için 'Ünvan' bilgisi zorunludur.");
						}
						if (!taxNo.equals("") && inBag.get("TABLE", i, "VERGI_DAIRESI").toString().equals("")) {
							ExceptionHandler.throwCSException("Yabancı tüzel için vergi no girildiyse 'Vergi Dairesi' bilgisi zorunludur.");
						}
					}
					else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_FON)) {
						if (taxNo.equals("")) {
							ExceptionHandler.throwCSException("Yabancı fon için 'Vergi No' bilgisi zorunludur.");
						}
					
						if (inBag.get("TABLE", i, "UNVANI").toString().equals("")) {
							ExceptionHandler.throwCSException("Yabancı fon için 'Ünvan' bilgisi zorunludur.");
						}
						if (inBag.get("TABLE", i, "VERGI_DAIRESI").toString().equals("")) {
							ExceptionHandler.throwCSException("Yabancı fon için 'Vergi Dairesi' bilgisi zorunludur.");
						}
					}
					else if (real.equals(KIMLIK_DIGER)) {
						if (inBag.get("TABLE", i, "UNVANI").toString().equals("")) {
							ExceptionHandler.throwCSException("Diğer yatırımcı için 'Ünvan' bilgisi zorunludur.");
						}
						String taxPayerType = inBag.get("TABLE", i, "MUKELLEF_TURU").toString();
						if (TAM_MUKELLEF.equals(taxPayerType)) {
							if (taxNo.equals("")) {
								ExceptionHandler.throwCSException("Kimlik tipi 'Diğer' için 'Vergi No' bilgisi zorunludur.");
							}
							if (inBag.get("TABLE", i, "VERGI_DAIRESI").toString().equals("")) {
								ExceptionHandler.throwCSException("Kimlik tipi 'Diğer' için 'Vergi Dairesi' bilgisi zorunludur.");
							}
						}
					}
				}
			} // for
		}
		catch (Exception e) {
			handleException(e);
		}

		return new CSBag();
	}

}// end class
