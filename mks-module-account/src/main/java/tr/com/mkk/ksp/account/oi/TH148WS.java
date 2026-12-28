package tr.com.mkk.ksp.account.oi;

import tr.com.mkk.ksp.account.TH148;
import tr.com.mkk.ksp.account.TH149;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;

@Component(name = MksComponent.Account)
public class TH148WS implements KSPConstants {

	/**
	 * <b>Servis adi: </b>OI_CREATE_INVESTOR <br>
	 * <b>Amac: </b>Online Entegrasyon projesi ile yatırımcı oluşturmak için kullanılacaktır. <br>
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
	@RemoteService
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_CREATE_INVESTOR)
	public SP createInvestor(SP spIn) throws KSPException {

		SP sp = null;
		try {
			spIn.put("FROM_OI", true);
			spIn.put("ADRES_IRTIBAT_EMAIL1", spIn.get("ADRES_IRTIBAT_EMAIL").toString());
			TH148.validate(spIn);

			sp = new SP(spIn);

			String mbrID = spIn.get("MEMBER_ID").toString();

			String processType = "GIRIS";

			Member member = AccountUtil.getMember(mbrID);
			if (member == null) {
				throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { mbrID });
			}

			if (AccountUtil.getTempAccInMbr(mbrID, "", "") != null) {
				throw new KSPException(ErrorConstants.TM92_errorCode,
						"EŞLEŞME BEKLEYEN HESAP listesinde Üye kodu + Hesap no’ya ait bir kayıt olmamalıdır.");
			}

			sp.put("MEMBER_ID", mbrID);
			sp.put("PROCESS_TYPE", processType);
			sp.put("SENDER_REFERENCE", spIn.getAsString("SENDER_REFERENCE"));
			sp.put("SENDER_MEMBER", spIn.getAsString("SENDER_MEMBER"));
			sp.put("SENDER", spIn.getAsString("SENDER"));
			sp.put("PURPOSE", spIn.getAsString("PURPOSE"));

			sp.put("ORDER_INDEX", 1);
			String domReal = spIn.get("UYRUK").toString();
			String real = spIn.get("KIMLIK_TIPI").toString();
			String taxPayerType = spIn.get("MUKELLEF_TURU").toString();
			sp.put("UYRUK", domReal);
			sp.put("KIMLIK_TIPI", real);
			sp.put("MUKELLEF_TURU", taxPayerType);

			if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) {
				sp.put("ADI", spIn.get("ADI").toString().trim());
				sp.put("SOYADI", spIn.get("SOYADI").toString().trim());
				sp.put("TC_KIMLIK_NO", spIn.get("TC_KIMLIK_NO").toString().trim());
				sp.put("DOGUM_TARIHI", spIn.get("DOGUM_TARIHI").toString().trim());
			}
			else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL)) {
				sp.put("UNVANI", spIn.get("UNVANI").toString().trim());
				sp.put("VERGI_KIMLIK_NO", spIn.get("VERGI_KIMLIK_NO").toString().trim());
				sp.put("VERGI_DAIRESI", spIn.get("VERGI_DAIRESI").toString().trim());
				sp.put("SWIFT_KODU", spIn.get("SWIFT_KODU").toString().trim());
			}
			else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_YATORTK)) {
				sp.put("UNVANI", spIn.get("UNVANI").toString().trim());
				sp.put("VERGI_KIMLIK_NO", spIn.get("VERGI_KIMLIK_NO").toString().trim());
				sp.put("SWIFT_KODU", spIn.get("SWIFT_KODU").toString().trim());
				sp.put("VERGI_DAIRESI", spIn.get("VERGI_DAIRESI").toString().trim());
			}
			else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_FON)) {
				sp.put("UNVANI", spIn.get("UNVANI").toString().trim());
				sp.put("SWIFT_KODU", spIn.get("SWIFT_KODU").toString().trim());
				sp.put("VERGI_KIMLIK_NO", spIn.get("VERGI_KIMLIK_NO").toString().trim());
				sp.put("VERGI_DAIRESI", spIn.get("VERGI_DAIRESI").toString().trim());
			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK)) {
				sp.put("ADI", spIn.get("ADI").toString().trim());
				sp.put("SOYADI", spIn.get("SOYADI").toString().trim());
				sp.put("KIMLIK_SERI_NO", spIn.get("KIMLIK_SERI_NO").toString().trim());
				sp.put("BABA_ADI", spIn.get("BABA_ADI").toString().trim());
				sp.put("ANNE_ADI", spIn.get("ANNE_ADI").toString().trim());
				sp.put("ULKE", spIn.get("ULKE").toString().trim());
				sp.put("DOGUM_YERI", spIn.get("DOGUM_YERI").toString().trim());
				sp.put("DOGUM_TARIHI", spIn.get("DOGUM_TARIHI").toString().trim());
				sp.put("CINSIYETI", spIn.get("CINSIYETI").toString().trim());
				sp.put("VERGI_KIMLIK_NO", spIn.get("VERGI_KIMLIK_NO").toString().trim());
				sp.put("YABANCI_KIMLIK_NO", spIn.get("YABANCI_KIMLIK_NO").toString().trim());
				sp.put("MK_FLAG", spIn.get("MK_FLAG").toString().trim());
			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_TUZEL)) {
				sp.put("UNVANI", spIn.get("UNVANI").toString().trim());
				sp.put("SWIFT_KODU", spIn.get("SWIFT_KODU").toString().trim());
				sp.put("VERGI_KIMLIK_NO", spIn.get("VERGI_KIMLIK_NO").toString().trim());
				sp.put("ULKE", spIn.get("ULKE").toString().trim());
				sp.put("VERGI_DAIRESI", spIn.get("VERGI_DAIRESI").toString().trim());
				sp.put("SEKTOR", spIn.get("SEKTOR").toString().trim());
				sp.put("ALT_SEKTOR", spIn.get("ALT_SEKTOR").toString().trim());
			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_FON)) {
				sp.put("UNVANI", spIn.get("UNVANI").toString().trim());
				sp.put("SWIFT_KODU", spIn.get("SWIFT_KODU").toString().trim());
				sp.put("VERGI_KIMLIK_NO", spIn.get("VERGI_KIMLIK_NO").toString().trim());
				sp.put("ULKE", spIn.get("ULKE").toString().trim());
				sp.put("VERGI_DAIRESI", spIn.get("VERGI_DAIRESI").toString().trim());
			}
			else if (real.equals(KIMLIK_DIGER)) {
				sp.put("UNVANI", spIn.get("UNVANI").toString().trim());
				sp.put("VERGI_KIMLIK_NO", spIn.get("VERGI_KIMLIK_NO").toString());
				sp.put("VERGI_DAIRESI", spIn.get("VERGI_DAIRESI").toString());
				sp.put("ULKE", spIn.get("ULKE").toString().trim());
				sp.put("SWIFT_KODU", spIn.get("SWIFT_KODU").toString().trim());
			}

			String contactAdresType = spIn.get("ADRES_IRTIBAT_ADRES_TURU") != null ? spIn.get("ADRES_IRTIBAT_ADRES_TURU").toString() : "";

			if (!contactAdresType.equals("")) {
				sp.put("ADRES_IRTIBAT_ADRES_TURU", contactAdresType);
				String contactCountry = spIn.get("ADRES_IRTIBAT_ULKE").toString();
				sp.put("ADRES_IRTIBAT_ULKE", contactCountry);
				sp.put("ADRES_IRTIBAT_ADRES1", spIn.get("ADRES_IRTIBAT_ADRES1").toString());
				sp.put("ADRES_IRTIBAT_ADRES2", spIn.get("ADRES_IRTIBAT_ADRES2").toString());
				sp.put("ADRES_IRTIBAT_ADRES3", spIn.get("ADRES_IRTIBAT_ADRES3").toString());
				sp.put("ADRES_IRTIBAT_SEMT", spIn.get("ADRES_IRTIBAT_SEMT").toString());
				sp.put("ADRES_IRTIBAT_POSTA_KODU", spIn.get("ADRES_IRTIBAT_POSTA_KODU").toString());

				if (contactCountry.equals(TURKIYE)) {
					sp.put("ADRES_IRTIBAT_IL", spIn.get("ADRES_IRTIBAT_IL").toString());
				}
				else {
					sp.put("ADRES_IRTIBAT_YABANCI_IL", spIn.get("ADRES_IRTIBAT_YABANCI_IL").toString());
				}
				sp.put("ADRES_IRTIBAT_ILCE", spIn.get("ADRES_IRTIBAT_ILCE").toString());

				if (contactCountry.equals(TURKIYE)) {
					sp.put("ADRES_IRTIBAT_MAHALLE", spIn.get("ADRES_IRTIBAT_MAHALLE").toString());
				}
				else {
					sp.put("ADRES_IRTIBAT_YABANCI_BOLGE", spIn.get("ADRES_IRTIBAT_YABANCI_BOLGE").toString());
				}

				sp.put("ADRES_IRTIBAT_TEL", spIn.get("ADRES_IRTIBAT_TEL").toString());
				sp.put("ADRES_IRTIBAT_FAX", spIn.get("ADRES_IRTIBAT_FAX").toString());
				sp.put("ADRES_IRTIBAT_CEP", spIn.get("ADRES_IRTIBAT_CEP").toString());
				sp.put("ADRES_IRTIBAT_EMAIL1", spIn.get("ADRES_IRTIBAT_EMAIL").toString());
				sp.put("ADRES_IRTIBAT_WEB", spIn.get("ADRES_IRTIBAT_WEB").toString());
			}
			sp.setServiceName(MksServiceEnum.ACCOUNT_NEW_INVESTOR);
			SP spOut = ServiceExecuter.execute(sp);

			SP confirmBag = new SP();
			confirmBag.putAll(sp);
			confirmBag.put("MEMBER_ID", mbrID);
			confirmBag.put("TEMP_INV_WO_ACC_OID", spOut.getAsString("TEMP_INV_WO_ACC_OID"));
			try {
				TH149.processApprove(confirmBag);

			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}
}