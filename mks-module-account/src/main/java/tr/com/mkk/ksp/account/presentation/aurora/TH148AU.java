/*
 * Created on 25.Mar.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.presentation.aurora;

import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.TH148;
import tr.com.mkk.ksp.account.TH149;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.account.orm.TempInvWithoutAccount;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author cparlak
 *
 */
public class TH148AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	/**
	 * MKK_TH148AU_PROCESS
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH148AU_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		String msg = "";
		try {
			session = HibernateUtil.getSession();

			validate(inBag);

			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_TH148_NEW_INV_WO_ACC);
			String processType = inBag.get("PROCESS_TYPE").toString();

			String mbrID = inBag.get("MEMBER_ID").toString();
			String userCode = inBag.get("SENDER").toString();

			Member member = AccountUtil.getMember(mbrID);

			if (AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP, AccountConstants.PURPOSE_TH148_NEW_INV_WO_ACC).isEmpty())
				throw new KSPException(MY04_errorCode, "Kullanıcının yetkisi yok. ");

			if (member == null) {
				throw new KSPException(U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { mbrID });
			}

			if (processType.equals("GIRIS")) {
				if (AccountUtil.getTempAccInMbr(mbrID, "", "") != null) {
					throw new KSPException(TM92_errorCode, "EŞLEŞME BEKLEYEN HESAP listesinde Üye kodu + Hesap no’ya ait bir kayıt olmamalıdır.");
				}
			}
			else if (processType.equals("GUNCELLE")) {
				TempInvWithoutAccount tempInvWoAcc = session.get(TempInvWithoutAccount.class, inBag.get("OBJID").toString());
				if (tempInvWoAcc != null && StringUtils.equals(tempInvWoAcc.getOpStat(), AccountConstants.OP_STAT_DZ)) {
					tempInvWoAcc.setOpStat(AccountConstants.OP_STAT_GN);
					session.update(tempInvWoAcc);
					session.flush();
				}
				else {
					ExceptionHandler.throwCSException("Güncellenecek kayıt bulunamadı!");
				}
			}

			spIn.put("MEMBER_ID", mbrID);
			spIn.put("PROCESS_TYPE", processType);

			spIn.put("ORDER_INDEX", 1);
			String domReal = inBag.get("UYRUK").toString();
			String real = inBag.get("KIMLIK_TIPI").toString();
			String taxPayerType = inBag.get("MUKELLEF_TURU").toString();
			spIn.put("UYRUK", domReal);
			spIn.put("KIMLIK_TIPI", real);
			spIn.put("MUKELLEF_TURU", taxPayerType);

			spIn.put("MK_FLAG", inBag.get("MK_FLAG").toString());

			if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) {
				spIn.put("ADI", inBag.get("ADI").toString().trim());
				spIn.put("SOYADI", inBag.get("SOYADI").toString().trim());
				spIn.put("TC_KIMLIK_NO", inBag.get("TC_KIMLIK_NO").toString().trim());
				spIn.put("DOGUM_TARIHI", inBag.get("DOGUM_TARIHI").toString().trim());
			}
			else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL)) {
				spIn.put("UNVANI", inBag.get("UNVANI").toString().trim());
				spIn.put("VERGI_KIMLIK_NO", inBag.get("VERGI_KIMLIK_NO").toString().trim());
				spIn.put("VERGI_DAIRESI", inBag.get("VERGI_DAIRESI").toString().trim());
				spIn.put("SWIFT_KODU", inBag.get("SWIFT_KODU").toString().trim());
			}
			else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_YATORTK)) {
				spIn.put("UNVANI", inBag.get("UNVANI").toString().trim());
				spIn.put("VERGI_KIMLIK_NO", inBag.get("VERGI_KIMLIK_NO").toString().trim());
				spIn.put("SWIFT_KODU", inBag.get("SWIFT_KODU").toString().trim());
				spIn.put("VERGI_DAIRESI", inBag.get("VERGI_DAIRESI").toString().trim());
			}
			else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_FON)) {
				spIn.put("UNVANI", inBag.get("UNVANI").toString().trim());
				spIn.put("SWIFT_KODU", inBag.get("SWIFT_KODU").toString().trim());
				spIn.put("VERGI_KIMLIK_NO", inBag.get("VERGI_KIMLIK_NO").toString().trim());
				spIn.put("VERGI_DAIRESI", inBag.get("VERGI_DAIRESI").toString().trim());
			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK)) {
				spIn.put("ADI", inBag.get("ADI").toString().trim());
				spIn.put("SOYADI", inBag.get("SOYADI").toString().trim());
				spIn.put("KIMLIK_SERI_NO", inBag.get("KIMLIK_SERI_NO").toString().trim());
				spIn.put("BABA_ADI", inBag.get("BABA_ADI").toString().trim());
				spIn.put("ANNE_ADI", inBag.get("ANNE_ADI").toString().trim());
				spIn.put("ULKE", inBag.get("ULKE").toString().trim());
				spIn.put("DOGUM_YERI", inBag.get("DOGUM_YERI").toString().trim());
				spIn.put("DOGUM_TARIHI", inBag.get("DOGUM_TARIHI").toString().trim());
				spIn.put("CINSIYETI", inBag.get("CINSIYETI").toString().trim());
				spIn.put("VERGI_KIMLIK_NO", inBag.get("VERGI_KIMLIK_NO").toString().trim());
				spIn.put("YABANCI_KIMLIK_NO", inBag.get("YABANCI_KIMLIK_NO").toString().trim());
			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_TUZEL)) {
				spIn.put("UNVANI", inBag.get("UNVANI").toString().trim());
				spIn.put("SWIFT_KODU", inBag.get("SWIFT_KODU").toString().trim());
				spIn.put("VERGI_KIMLIK_NO", inBag.get("VERGI_KIMLIK_NO").toString().trim());
				spIn.put("ULKE", inBag.get("ULKE").toString().trim());
				spIn.put("VERGI_DAIRESI", inBag.get("VERGI_DAIRESI").toString().trim());
				spIn.put("SEKTOR", inBag.get("SEKTOR").toString().trim());
				spIn.put("ALT_SEKTOR", inBag.get("ALT_SEKTOR").toString().trim());

			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_FON)) {
				spIn.put("UNVANI", inBag.get("UNVANI").toString().trim());
				spIn.put("SWIFT_KODU", inBag.get("SWIFT_KODU").toString().trim());
				spIn.put("VERGI_KIMLIK_NO", inBag.get("VERGI_KIMLIK_NO").toString().trim());
				spIn.put("ULKE", inBag.get("ULKE").toString().trim());
				spIn.put("VERGI_DAIRESI", inBag.get("VERGI_DAIRESI").toString().trim());
			}
			else if (real.equals(KIMLIK_DIGER)) {
				spIn.put("UNVANI", inBag.get("UNVANI").toString().trim());
				spIn.put("VERGI_KIMLIK_NO", inBag.get("VERGI_KIMLIK_NO").toString());
				spIn.put("VERGI_DAIRESI", inBag.get("VERGI_DAIRESI").toString());
				spIn.put("ULKE", inBag.get("ULKE").toString().trim());
				spIn.put("SWIFT_KODU", inBag.get("SWIFT_KODU").toString().trim());
			}

			String contactAdresType = inBag.get("ADRES_IRTIBAT_ADRES_TURU") != null ? inBag.get("ADRES_IRTIBAT_ADRES_TURU").toString() : "";

			if (!contactAdresType.equals("")) {
				spIn.put("ADRES_IRTIBAT_ADRES_TURU", contactAdresType);
				String contactCountry = inBag.get("ADRES_IRTIBAT_ULKE").toString();
				spIn.put("ADRES_IRTIBAT_ULKE", contactCountry);
				spIn.put("ADRES_IRTIBAT_ADRES1", inBag.get("ADRES_IRTIBAT_ADRES1").toString());
				spIn.put("ADRES_IRTIBAT_ADRES2", inBag.get("ADRES_IRTIBAT_ADRES2").toString());
				spIn.put("ADRES_IRTIBAT_ADRES3", inBag.get("ADRES_IRTIBAT_ADRES3").toString());
				spIn.put("ADRES_IRTIBAT_SEMT", inBag.get("ADRES_IRTIBAT_SEMT").toString());
				spIn.put("ADRES_IRTIBAT_POSTA_KODU", inBag.get("ADRES_IRTIBAT_POSTA_KODU").toString());

				if (contactCountry.equals(TURKIYE)) {
					spIn.put("ADRES_IRTIBAT_IL", inBag.get("ADRES_IRTIBAT_IL").toString());
				}
				else {
					spIn.put("ADRES_IRTIBAT_YABANCI_IL", inBag.get("ADRES_IRTIBAT_YABANCI_IL").toString());
				}
				spIn.put("ADRES_IRTIBAT_ILCE", inBag.get("ADRES_IRTIBAT_ILCE").toString());

				if (contactCountry.equals(TURKIYE)) {
					spIn.put("ADRES_IRTIBAT_MAHALLE", inBag.get("ADRES_IRTIBAT_MAHALLE").toString());
				}
				else {
					spIn.put("ADRES_IRTIBAT_YABANCI_BOLGE", inBag.get("ADRES_IRTIBAT_YABANCI_BOLGE").toString());
				}

				spIn.put("ADRES_IRTIBAT_CEP", inBag.get("ADRES_IRTIBAT_CEP").toString());
				spIn.put("ADRES_IRTIBAT_EMAIL1", inBag.get("ADRES_IRTIBAT_EMAIL1").toString());
				spIn.put("ADRES_IRTIBAT_EMAIL2", inBag.get("ADRES_IRTIBAT_EMAIL2").toString());
				spIn.put("ADRES_IRTIBAT_EMAIL3", inBag.get("ADRES_IRTIBAT_EMAIL3").toString());
			}
			spIn.setServiceName(MksServiceEnum.ACCOUNT_NEW_INVESTOR);
			SP spOut = ServiceExecuter.execute(spIn);

			/**
			 * Kullanıcının onay yetkisi varsa onaylanmaya çalışılır.
			 */
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP,
					AccountConstants.PURPOSE_TH148_APPROVE_INV_WO_ACC);
			if (!authBag.isEmpty()) {
				SP confirmBag = new SP();
				confirmBag.putAll(spIn);
				confirmBag.put("MEMBER_ID", mbrID);
				confirmBag.put("TEMP_INV_WO_ACC_OID", spOut.getAsString("TEMP_INV_WO_ACC_OID"));
				try {
					TH149.processApprove(confirmBag);
				}
				catch (KSPException e) {
					session.flush();
					msg = e.getMessage();
					ExceptionHandler.throwCSException(e);
				}
				catch (Exception e) {
					session.flush();
					msg = "Onay işlemi gerçekleşmedi !!!";
					ExceptionHandler.throwCSException(e);
				}

			}
			if (msg.equals("")) {
				createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
			}
			else {
				createScreenMessage(outBag, msg);
			}

		}
		catch (KSPException e) {
			handleException(e);
		}
		catch (Exception e) {
			if (!msg.equals(""))
				ExceptionHandler.throwCSException(msg);
			handleException(e);
		}
		finally {

		}

		return outBag;
	}

	/**
	 * SERVICE : MKK_TH148AU_GET_TEMP_INV_WO_ACC
	 * 
	 * @param inBag
	 * @return oBag (Investors in table)
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH148AU_GET_TEMP_INV_WO_ACC, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TH148AU_GET_TEMP_INV_WO_ACC)
 public static CSBag getTempInvWoAcc(CSBag inBag) throws CSException {
		CSBag oBag = new CSBag();
		try {
			String tempInvWoAccOid = inBag.get("TEMP_INV_WO_ACC_OID").toString();
			TempInvWithoutAccount tempInvWoAcc = AccountUtil.getTempInvWoAccByOid(tempInvWoAccOid);
			oBag.put("TABLE", 0, "MERNIS", tempInvWoAcc.getInvStat());
			oBag.put("TABLE", 0, "MALIYE", tempInvWoAcc.getMaliyeStat());
			oBag.put("TABLE", 0, "DOGUM_TARIHI", MKKDateTimeUtil.formatAsMKKDate(tempInvWoAcc.getBirthDate()));
			oBag.put("TABLE", 0, "DOGUM_YERI", tempInvWoAcc.getBirthPlace());
			oBag.put("TABLE", 0, "ULKE", tempInvWoAcc.getCountry() != null ? tempInvWoAcc.getCountry().getCountryCode() : "");
			oBag.put("TABLE", 0, "BABA_ADI", tempInvWoAcc.getFatherName());
			oBag.put("TABLE", 0, "ADI", tempInvWoAcc.getFirstName());
			oBag.put("TABLE", 0, "UYRUK", tempInvWoAcc.getForeignFlg());
			oBag.put("TABLE", 0, "CINSIYETI", tempInvWoAcc.getGender());
			oBag.put("TABLE", 0, "KIMLIK_TIPI", tempInvWoAcc.getGercekTuzel());

			oBag.put("TABLE", 0, "KIMLIK_SERI_NO", tempInvWoAcc.getIdSerialNo());
			oBag.put("TABLE", 0, "SOYADI", tempInvWoAcc.getLastName());
			oBag.put("TABLE", 0, "ANNE_ADI", tempInvWoAcc.getMotherName());
			oBag.put("TABLE", 0, "MKK_SICIL_NO", tempInvWoAcc.getRegNoOid().equals("0") ? "" : tempInvWoAcc.getRegNoOid() + "");
			oBag.put("TABLE", 0, "SEKTOR", tempInvWoAcc.getSector() != null ? tempInvWoAcc.getSector().getSectorCode() : "");
			oBag.put("TABLE", 0, "ALT_SEKTOR", tempInvWoAcc.getSubSector() != null ? tempInvWoAcc.getSubSector().getSubSectorCode() + "" : "");
			oBag.put("TABLE", 0, "SEKTOR_DESC", tempInvWoAcc.getSector() != null ? tempInvWoAcc.getSector().getSectorDesc() : "");
			oBag.put("TABLE", 0, "ALT_SEKTOR_DESC", tempInvWoAcc.getSubSector() != null ? tempInvWoAcc.getSubSector().getSubSectorDesc() + "" : "");
			oBag.put("TABLE", 0, "SWIFT_KODU", tempInvWoAcc.getLei());
			oBag.put("TABLE", 0, "VERGI_KIMLIK_NO", tempInvWoAcc.getTaxNo());
			oBag.put("TABLE", 0, "VERGI_DAIRESI", tempInvWoAcc.getTaxDept());
			oBag.put("TABLE", 0, "MUKELLEF_TURU", tempInvWoAcc.getTaxpayerType());
			oBag.put("TABLE", 0, "UNVANI", tempInvWoAcc.getTitle());
			oBag.put("TABLE", 0, "MK_FLAG", tempInvWoAcc.getMkFlag() != null ? tempInvWoAcc.getMkFlag() : "0");
			if (tempInvWoAcc.getGercekTuzel().equals(KIMLIK_GERCEK) && tempInvWoAcc.getForeignFlg().equals(UYRUK_TIPI_YABANCI))
				oBag.put("TABLE", 0, "YABANCI_KIMLIK_NO", tempInvWoAcc.getMernis() != null ? tempInvWoAcc.getMernis().toString() : "");
			else
				oBag.put("TABLE", 0, "TC_KIMLIK_NO", tempInvWoAcc.getMernis() != null ? tempInvWoAcc.getMernis().toString() : "");

			Iterator it = tempInvWoAcc.getAddress().iterator();
			while (it.hasNext()) {
				TempAddress tempAddress = (TempAddress) it.next();
				City city = CacheHelper.getCacheByOid(tempAddress.getCityIdOId(), City.class);
				String cityCode = city != null ? city.getCityCode() : "";

				if (tempAddress.getAddressClass().equals("I")) {
					oBag.put("TABLE", 0, "ADRES_TIPI", "I");
					oBag.put("TABLE", 0, "ADRES_IRTIBAT_ADRES_TURU", tempAddress.getAddressType());
					oBag.put("TABLE", 0, "ADRES_IRTIBAT_ULKE", tempAddress.getCountryCode());
					oBag.put("TABLE", 0, "ADRES_IRTIBAT_ADRES1", tempAddress.getAddress1());
					oBag.put("TABLE", 0, "ADRES_IRTIBAT_ADRES2", tempAddress.getAddress2());
					oBag.put("TABLE", 0, "ADRES_IRTIBAT_ADRES3", tempAddress.getAddress3());
					oBag.put("TABLE", 0, "ADRES_IRTIBAT_SEMT", tempAddress.getDistrict());
					oBag.put("TABLE", 0, "ADRES_IRTIBAT_MAHALLE", tempAddress.getWard());
					oBag.put("TABLE", 0, "ADRES_IRTIBAT_POSTA_KODU", tempAddress.getPostalCode());
					oBag.put("TABLE", 0, "ADRES_IRTIBAT_IL", cityCode);
					oBag.put("TABLE", 0, "ADRES_IRTIBAT_ILCE", tempAddress.getTownship());
					oBag.put("TABLE", 0, "ADRES_IRTIBAT_YABANCI_IL", tempAddress.getCityName());
					oBag.put("TABLE", 0, "ADRES_IRTIBAT_YABANCI_BOLGE", tempAddress.getState());
					oBag.put("TABLE", 0, "ADRES_IRTIBAT_CEP", tempAddress.getMobile());
					oBag.put("TABLE", 0, "ADRES_IRTIBAT_EMAIL1", tempAddress.getEmail1());
				}
				HibernateUtil.evict(tempAddress);
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}
		finally {

		}

		return oBag;
	}

	public static CSBag validate(CSBag inBag) throws CSException {
		try {
			SP spin = new SP();
			SPUtil.copyCSBagIntoSP(inBag, spin);
			TH148.validate(spin);
		}
		catch (KSPException e) {
			handleException(e);
		}
		return new CSBag();
	}
}
