package tr.com.mkk.ksp.account.oi;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.TH14;
import tr.com.mkk.ksp.account.TH16;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.internal.AddressUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.TempAccsInMbr;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.account.orm.TempInvestor;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;

@Component(name = MksComponent.Account)
public class TH14WS {

	/**
	 * <b>Servis adi: </b>OI_MATCH_IDENTITIES <br>
	 * <b>Amac: </b>Online Entegrasyon projesi ile kimlik eşleştirmek için kullanılacaktır. <br>
	 * <b>Input: </b> MESSAGE_OID,SENDER_REFERENCE,SENDER,SENDER_MEMBER, PURPOSE ORDER_INDEX,MEMBER_ID,ACC_NO,IBAN,ACC_OPEN_REASON_CODE, ACC_PROCESS_STATUS,ACC_CLASS, REGISTERED_BEARED_ACC,
	 * CUSTD_MEMBER_ID,PORTFOLIO_CODE INVESTMENT_FUND_MEMBER_CODE, TRUST_COMPANY_MEMBER_CODE, ACC_JOINT_TYPE, ACC_PARTNERSHIP_TYPE, YATIRIMCI_BLOKAJ, VOB <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 * @author okayan
	 */
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_MATCH_IDENTITIES)
	public SP matchIdentities(SP spIn) throws KSPException {

		Session session = null;
		SP sp = null;
		try {
			spIn.put("FROM_OI", true);
			TH14.validate(spIn);

			sp = new SP(spIn);

			String mbrID = spIn.get("MEMBER_ID").toString();
			String accNo = spIn.get("ACC_NO").toString();
			session = HibernateUtil.getSession();

			String processType = "GIRIS";

			Member member = AccountUtil.getMember(mbrID);
			if (member == null) {
				throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { mbrID });
			}

			Account account = AccountUtil.getAccount(mbrID, accNo, true);
			if (account == null) {// kayıt yok veya var ama eşleşmiş
				throw new KSPException(ErrorConstants.TM91_errorCode,
						"ACCS_IN_MBRS Listesinde Üye kodu ve Hesap no'ya ait durumu \"Eşleşmemiş\" olan bir kayıt olmalıdır.");
			}

			List<?> regNoList = AccountUtil.getAccInvestors(mbrID, accNo);

			if (!regNoList.isEmpty()) {// kayıt yok veya var ama eşleşmiş
				throw new KSPException(ErrorConstants.TM991_errorCode,
						"ACCS_IN_MBRS Listesinde Üye kodu ve Hesap no'ya ait durumu \"Eşleşmemiş\" olan bir kayıt olmalıdır. Sicil No: {0}",
						new String[] { (String) regNoList.get(0) });
			}

			if (account.getAccType().equals(KSPConstants.HESAP_TIPI_HAMILINE)) {
				throw new KSPException(ErrorConstants.Y129_errorCode, "Eşleştirilecek hesap hamiline olmamalıdır");
			}

			// Giriş durumunda kayıt varsa hata atılır ??
			if (AccountUtil.getTempAccInMbr(mbrID, accNo, KSPConstants.ESLESME_GIRIS) != null) {
				throw new KSPException(ErrorConstants.TM92_errorCode,
						"EŞLEŞME BEKLEYEN HESAP listesinde Üye kodu + Hesap no’ya ait bir kayıt olmamalıdır.");
			}

			// Düzeltme mesajı olabilir. Bu durumda ON durumunda olmayan
			// kayıtlar silinir
			TempAccsInMbr tempAccsInMbr = AccountUtil.getTempAccInMbrNotON(mbrID, accNo);
			if (tempAccsInMbr != null) {
				List<?> lstTmpInvestors = AccountUtil.getTempInvestors(tempAccsInMbr);
				if (lstTmpInvestors != null) {
					Iterator<?> iterInv = lstTmpInvestors.iterator();

					while (iterInv.hasNext()) {
						TempInvestor tempInvestor = (TempInvestor) iterInv.next();
						Iterator<?> iterAdd = AddressUtil.getAddresses(tempInvestor).iterator();
						while (iterAdd.hasNext()) {// MAX 2
							TempAddress tempAddress = (TempAddress) iterAdd.next();
							// temp adres kayıtlarını sil
							tempAddress.setRecordStatus(KSPConstants.STATUS_DELETED);

							session.update(tempAddress);

						}
						// temp kimlik kayıtlarını sil
						tempInvestor.setRecordStatus(KSPConstants.STATUS_DELETED);
						session.update(tempInvestor);
					}
					// temp üye hesap kaydını sil
					tempAccsInMbr.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(tempAccsInMbr);
					session.flush();

				}
			}

			int rowCount = spIn.getSize("TABLE");// yatırımcı tablosu
			if (account.getJointAcc().equals(KSPConstants.TEKIL_HESAP) && rowCount > 1) {
				throw new KSPException(ErrorConstants.Y187_errorCode, "Tekil hesaplar ile birden fazla kimlik eşleştirilemez.");
			}
			if (account.getJointAcc().equals(KSPConstants.MUSTEREK_HESAP) && rowCount < 2) {
				throw new KSPException(ErrorConstants.TM99_errorCode, "Müşterek hesaplar için birden fazla kimlik olmalı");
			}
			if (account.getJointAcc().equals(KSPConstants.MUSTEREK_HESAP)) {
				BigDecimal sumPartnerPct = new BigDecimal(0);
				for (int i = 0; i < rowCount; i++) {
					BigDecimal partnerPct = spIn.get("TABLE", i, "ORTAKLIK_ORANI").toString().equals("") ? new BigDecimal(0)
							: spIn.get("TABLE", i, "ORTAKLIK_ORANI").toBigDecimal();
					sumPartnerPct = sumPartnerPct.add(partnerPct);
				}
				if (account.getAccPartnershipType().equals(KSPConstants.ORTAKLIK_TIPI_ORANSAL)
						&& (sumPartnerPct.compareTo(new BigDecimal(100)) != 0)) {
					throw new KSPException(ErrorConstants.TM96_errorCode, "Ortaklık payı toplamları 100 olmalıdır");
				}
				if (account.getAccPartnershipType().equals(KSPConstants.ORTAKLIK_TIPI_MUTESELSIL)
						&& (sumPartnerPct.compareTo(new BigDecimal(100).multiply(new BigDecimal(rowCount))) != 0)) {
					throw new KSPException(ErrorConstants.TM96_errorCode, "Ortaklık payları müşterek müteselsil hesaplar için 100 olmalıdır.");
				}
			}

			ArrayList<String> arrEqual = new ArrayList<String>();
			for (int i = 0; i < rowCount; i++) {
				String firstName = spIn.existsKey("TABLE", i, "ADI") ? spIn.get("TABLE", i, "ADI").toString().trim() : "";
				String lastName = spIn.existsKey("TABLE", i, "SOYADI") ? spIn.get("TABLE", i, "SOYADI").toString().trim() : "";
				String birthDate = spIn.existsKey("TABLE", i, "DOGUM_TARIHI") ? spIn.get("TABLE", i, "DOGUM_TARIHI").toString().trim() : "";
				if (!"".equals(birthDate)) {
					birthDate = birthDate.substring(0, 4);
				}
				String taxNo = spIn.existsKey("TABLE", i, "VERGI_KIMLIK_NO") ? spIn.get("TABLE", i, "VERGI_KIMLIK_NO").toString().trim() : "";
				String title = spIn.existsKey("TABLE", i, "UNVANI") ? spIn.get("TABLE", i, "UNVANI").toString().trim() : "";
				String regNo = spIn.existsKey("TABLE", i, "MKK_SICIL_NO") ? spIn.get("TABLE", i, "MKK_SICIL_NO").toString().trim() : "";
				String matchString = firstName + lastName + regNo + birthDate + taxNo + title;
				if (arrEqual.contains(matchString)) {
					throw new KSPException(ErrorConstants.Y159_errorCode, "Hesap Müşterek ise eşleştirilen kimlikler birbirinden farklı olmalıdır.");
				}
				else {
					arrEqual.add(matchString);
				}
			}

			sp.put("MEMBER_ID", mbrID);
			sp.put("ACC_NO", accNo);
			sp.put("ACC_CLASS", account.getAccountClass().getAccClass());
			sp.put("ACC_TYPE", account.getAccType());
			sp.put("JOINT_ACC", account.getJointAcc());
			sp.put("PARTNERSHIP_TYPE", account.getAccPartnershipType());
			sp.put("PROCESS_TYPE", processType);
			sp.put("SENDER_REFERENCE", spIn.getAsString("SENDER_REFERENCE"));
			sp.put("SENDER_MEMBER", spIn.getAsString("SENDER_MEMBER"));
			sp.put("SENDER", spIn.getAsString("SENDER"));
			sp.put("PURPOSE", spIn.getAsString("PURPOSE"));

			for (int i = 0; i < rowCount; i++) {
				sp.put("ORDER_INDEX", spIn.getAsString("TABLE", i, "CUSTOMER_ID"));
				String domReal = spIn.getAsString("TABLE", i, "UYRUK");// Uyruk
																		// :
																		// Yerli/yabancı
				String real = spIn.getAsString("TABLE", i, "KIMLIK_TIPI");// Kimlik
																			// tipi
																			// :
																			// Gerçek,Tüzel,Fon,YatOrtk,Diğer
				String partnerPct = spIn.getAsString("TABLE", i, "ORTAKLIK_ORANI");
				String taxPayerType = spIn.getAsString("TABLE", i, "MUKELLEF_TURU");
				sp.put("UYRUK", domReal);
				sp.put("KIMLIK_TIPI", real);
				sp.put("ORTAKLIK_ORANI", partnerPct);
				sp.put("MUKELLEF_TURU", taxPayerType);

				if (sp.existsAndNotBlank("TC_KIMLIK_NO"))
					sp.put("TC_KIMLIK_NO", "");

				if (sp.existsAndNotBlank("VERGI_KIMLIK_NO"))
					sp.put("VERGI_KIMLIK_NO", "");

				sp.put("MKK_SICIL_NO", spIn.existsKey("TABLE", i, "MKK_SICIL_NO") ? spIn.getAsString("TABLE", i, "MKK_SICIL_NO") : "");
				if (domReal.equals(KSPConstants.UYRUK_YERLI) && real.equals(KSPConstants.KIMLIK_GERCEK)) {
					sp.put("ADI", spIn.get("TABLE", i, "ADI").toString().trim());
					sp.put("SOYADI", spIn.get("TABLE", i, "SOYADI").toString().trim());
					sp.put("TC_KIMLIK_NO", spIn.get("TABLE", i, "TC_KIMLIK_NO").toString().trim());
					sp.put("DOGUM_TARIHI", spIn.get("TABLE", i, "DOGUM_TARIHI").toString().trim());
				}
				else if (domReal.equals(KSPConstants.UYRUK_YERLI) && real.equals(KSPConstants.KIMLIK_TUZEL)) {
					sp.put("UNVANI", spIn.get("TABLE", i, "UNVANI").toString().trim());
					sp.put("VERGI_KIMLIK_NO", spIn.get("TABLE", i, "VERGI_KIMLIK_NO").toString().trim());
					sp.put("VERGI_DAIRESI", spIn.get("TABLE", i, "VERGI_DAIRESI").toString().trim());
					sp.put("SWIFT_KODU", spIn.get("TABLE", i, "SWIFT_KODU").toString().trim());
				}
				else if (domReal.equals(KSPConstants.UYRUK_YERLI) && real.equals(KSPConstants.KIMLIK_YATORTK)) {
					sp.put("UNVANI", spIn.get("TABLE", i, "UNVANI").toString().trim());
					sp.put("VERGI_KIMLIK_NO", spIn.get("TABLE", i, "VERGI_KIMLIK_NO").toString().trim());
					sp.put("SWIFT_KODU", spIn.get("TABLE", i, "SWIFT_KODU").toString().trim());
					sp.put("VERGI_DAIRESI", spIn.get("TABLE", i, "VERGI_DAIRESI").toString().trim());
				}
				else if (domReal.equals(KSPConstants.UYRUK_YERLI) && real.equals(KSPConstants.KIMLIK_FON)) {
					sp.put("UNVANI", spIn.get("TABLE", i, "UNVANI").toString().trim());
					sp.put("SWIFT_KODU", spIn.get("TABLE", i, "SWIFT_KODU").toString().trim());
					sp.put("VERGI_KIMLIK_NO", spIn.get("TABLE", i, "VERGI_KIMLIK_NO").toString().trim());
					sp.put("VERGI_DAIRESI", spIn.get("TABLE", i, "VERGI_DAIRESI").toString().trim());
				}
				else if (domReal.equals(KSPConstants.UYRUK_YABANCI) && real.equals(KSPConstants.KIMLIK_GERCEK)) {
					sp.put("ADI", spIn.get("TABLE", i, "ADI").toString().trim());
					sp.put("SOYADI", spIn.get("TABLE", i, "SOYADI").toString().trim());
					sp.put("KIMLIK_SERI_NO", spIn.get("TABLE", i, "KIMLIK_SERI_NO").toString().trim());
					sp.put("BABA_ADI", spIn.get("TABLE", i, "BABA_ADI").toString().trim());
					sp.put("ANNE_ADI", spIn.get("TABLE", i, "ANNE_ADI").toString().trim());
					sp.put("ULKE", spIn.get("TABLE", i, "ULKE").toString().trim());
					sp.put("DOGUM_YERI", spIn.get("TABLE", i, "DOGUM_YERI").toString().trim());
					sp.put("DOGUM_TARIHI", spIn.get("TABLE", i, "DOGUM_TARIHI").toString().trim());
					sp.put("CINSIYETI", spIn.get("TABLE", i, "CINSIYETI").toString().trim());
					sp.put("VERGI_KIMLIK_NO", spIn.get("TABLE", i, "VERGI_KIMLIK_NO").toString().trim());
					sp.put("YABANCI_KIMLIK_NO", spIn.get("TABLE", i, "YABANCI_KIMLIK_NO").toString().trim());
					sp.put("MK_FLAG", spIn.get("TABLE", i, "MK_FLAG").toString().trim());
				}
				else if (domReal.equals(KSPConstants.UYRUK_YABANCI) && real.equals(KSPConstants.KIMLIK_TUZEL)) {
					sp.put("UNVANI", spIn.get("TABLE", i, "UNVANI").toString().trim());
					sp.put("SWIFT_KODU", spIn.get("TABLE", i, "SWIFT_KODU").toString().trim());
					sp.put("VERGI_KIMLIK_NO", spIn.get("TABLE", i, "VERGI_KIMLIK_NO").toString().trim());
					sp.put("ULKE", spIn.get("TABLE", i, "ULKE").toString().trim());
					sp.put("VERGI_DAIRESI", spIn.get("TABLE", i, "VERGI_DAIRESI").toString().trim());
					sp.put("SEKTOR", spIn.get("TABLE", i, "SEKTOR").toString().trim());
					sp.put("ALT_SEKTOR", spIn.get("TABLE", i, "ALT_SEKTOR").toString().trim());
				}
				else if (domReal.equals(KSPConstants.UYRUK_YABANCI) && real.equals(KSPConstants.KIMLIK_FON)) {
					sp.put("UNVANI", spIn.get("TABLE", i, "UNVANI").toString().trim());
					sp.put("SWIFT_KODU", spIn.get("TABLE", i, "SWIFT_KODU").toString().trim());
					sp.put("VERGI_KIMLIK_NO", spIn.get("TABLE", i, "VERGI_KIMLIK_NO").toString().trim());
					sp.put("ULKE", spIn.get("TABLE", i, "ULKE").toString().trim());
					sp.put("VERGI_DAIRESI", spIn.get("TABLE", i, "VERGI_DAIRESI").toString().trim());
				}
				else if (real.equals(KSPConstants.KIMLIK_DIGER)) {
					sp.put("UNVANI", spIn.get("TABLE", i, "UNVANI").toString().trim());
					sp.put("VERGI_KIMLIK_NO", spIn.get("TABLE", i, "VERGI_KIMLIK_NO").toString());
					sp.put("VERGI_DAIRESI", spIn.get("TABLE", i, "VERGI_DAIRESI").toString());
					sp.put("ULKE", spIn.get("TABLE", i, "ULKE").toString().trim());
					sp.put("SWIFT_KODU", spIn.get("TABLE", i, "SWIFT_KODU").toString().trim());
				}

				String contactAdresType = spIn.get("TABLE", i, "ADRES_IRTIBAT_ADRES_TURU") != null
						? spIn.get("TABLE", i, "ADRES_IRTIBAT_ADRES_TURU").toString() : "";

				if (!contactAdresType.equals("")) {
					sp.put("ADRES_IRTIBAT_ADRES_TURU", contactAdresType);
					String contactCountry = spIn.get("TABLE", i, "ADRES_IRTIBAT_ULKE").toString();
					sp.put("ADRES_IRTIBAT_ULKE", contactCountry);
					sp.put("ADRES_IRTIBAT_ADRES1", spIn.get("TABLE", i, "ADRES_IRTIBAT_ADRES1").toString());
					sp.put("ADRES_IRTIBAT_ADRES2", spIn.get("TABLE", i, "ADRES_IRTIBAT_ADRES2").toString());
					sp.put("ADRES_IRTIBAT_ADRES3", spIn.get("TABLE", i, "ADRES_IRTIBAT_ADRES3").toString());
					sp.put("ADRES_IRTIBAT_SEMT", spIn.get("TABLE", i, "ADRES_IRTIBAT_SEMT").toString());
					sp.put("ADRES_IRTIBAT_POSTA_KODU", spIn.get("TABLE", i, "ADRES_IRTIBAT_POSTA_KODU").toString());

					if (contactCountry.equals(KSPConstants.TURKIYE)) {
						sp.put("ADRES_IRTIBAT_IL", spIn.get("TABLE", i, "ADRES_IRTIBAT_IL").toString());
					}
					else {
						sp.put("ADRES_IRTIBAT_YABANCI_IL", spIn.get("TABLE", i, "ADRES_IRTIBAT_YABANCI_IL").toString());
					}
					sp.put("ADRES_IRTIBAT_ILCE", spIn.get("TABLE", i, "ADRES_IRTIBAT_ILCE").toString());

					if (contactCountry.equals(KSPConstants.TURKIYE)) {
						sp.put("ADRES_IRTIBAT_MAHALLE", spIn.get("TABLE", i, "ADRES_IRTIBAT_MAHALLE").toString());
					}
					else {
						sp.put("ADRES_IRTIBAT_YABANCI_BOLGE", spIn.get("TABLE", i, "ADRES_IRTIBAT_YABANCI_BOLGE").toString());
					}

					sp.put("ADRES_IRTIBAT_TEL", spIn.get("TABLE", i, "ADRES_IRTIBAT_TEL").toString());
					sp.put("ADRES_IRTIBAT_FAX", spIn.get("TABLE", i, "ADRES_IRTIBAT_FAX").toString());
					sp.put("ADRES_IRTIBAT_CEP", spIn.get("TABLE", i, "ADRES_IRTIBAT_CEP").toString());
					sp.put("ADRES_IRTIBAT_EMAIL1", spIn.get("TABLE", i, "ADRES_IRTIBAT_EMAIL").toString());
					sp.put("ADRES_IRTIBAT_WEB", spIn.get("TABLE", i, "ADRES_IRTIBAT_WEB").toString());
				}

				sp.setServiceName(MksServiceEnum.ACCOUNT_NEW_MATCHING);
				ServiceExecuter.execute(sp);
			}

			tempAccsInMbr = AccountUtil.getTempAccInMbr(mbrID, accNo, KSPConstants.ESLESME_GIRIS, KSPConstants.ESLESME_GUNCELLE);
			if (tempAccsInMbr != null) {
				SP confirmBag = new SP();
				confirmBag.putAll(sp);
				confirmBag.put("MEMBER_ID", mbrID);
				confirmBag.put("ACC_NO", accNo);
				confirmBag.put("IS_ONLINE", true);

				TH16.processOrder_MATCHING_CONFIRM(confirmBag);

			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}