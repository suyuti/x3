package tr.com.mkk.ksp.account;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.mernis.BluePerson;
import tr.com.mkk.ksp.account.mernis.ForeignPerson;
import tr.com.mkk.ksp.account.mernis.MernisUtil;
import tr.com.mkk.ksp.account.mernis.Person;
import tr.com.mkk.ksp.account.orm.Country;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.InvestorUpdate;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CountryModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Tanımlı olan yatırımcılara ait kimlik bilgilerini günceller.
 * 
 * @author fseyhan
 */
@Component(name = MksComponent.Account)
public class TH64 implements KSPConstants, ErrorConstants {

	/**
	 * Yatırımcı kimlik değişiklik geçerlilik kontrolünü yapar.
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void updateInvestorValidator(SP spin) throws KSPException {
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_UPDATE_MERNIS_TAXNO_INVESTOR <br>
	 * <b>Amac: </b>Sistemde tanımlı olan yatırımcı bilgilerine ait vergi no veya tc kimlik no alanlarini günceller. <br>
	 * <b>Spec: </b>TH64 (https://confluence.mkk.com.tr/pages/viewpage.action?pageId=9437694) <br>
	 * <b>Input: </b>MEMBER_ID , UYRUK ,MKK_SICIL_NO,MUKELLEF_TURU,KIMLIK_TIPI,ORTAKLIK_ORANI ,TC_KIMLIK_NO,VERGI_KIMLIK_NO <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_MERNIS_TAXNO_INVESTOR)
	public SP processOrder_UPDATE_INVESTOR(SP spBag) throws KSPException {

		Session session = null;
		SP spOut = new SP();

		try {
			session = HibernateUtil.getSession();
			String mbrID = spBag.getAsString("MEMBER_ID");
			String msgIdOID = spBag.getAsString("MESSAGE_OID");

			String domReal = spBag.getAsString("UYRUK"); // Uyruk :
															// Yerli/yabancı
			String real = spBag.getAsString("KIMLIK_TIPI"); // Kimlik tipi :
															// Gerçek,Tüzel,Fon,YatOrtk,Diğer
			String criRegisterNumber = spBag.getAsString("MKK_SICIL_NO");// MKK
																			// Sicil
																			// No
			String taxPayerType = spBag.getAsString("MUKELLEF_TURU");// mükellef
																		// türü
			String partnershipRatio = spBag.getAsString("ORTAKLIK_ORANI");// ortaklık
																			// payı
			String mkFlag = spBag.getAsString("MK_FLAG");// mavi kart

			String userCode = spBag.get("SENDER").toString();
			String purpose = spBag.getAsString("PURPOSE");
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP, purpose);
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Kullanıcının üye üzerinde sicil bilgi değiştirme yetkisi olmalıdır..");
			}
			if (domReal.equals(UYRUK_YERLI)
					&& !(real.equals(KIMLIK_GERCEK) || real.equals(KIMLIK_DIGER) || real.equals(KIMLIK_TUZEL))
					&& !taxPayerType.equals(TAM_MUKELLEF)) {
				throw new KSPException(TM168_errorCode, "Uyruğu Yerli ise Mükellef türü tam olmalıdır.");
			}

			if (!(real.equals(KIMLIK_DIGER) || (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL))) && taxPayerType.equals(""))
				throw new KSPException(TM95_errorCode, "Mükellef Türü Dar mükellef veya Tam Mükellef olmalıdır");

			if ((real.equals(KIMLIK_DIGER) || (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL))) && !taxPayerType.equals(DAR_MUKELLEF)
					&& !taxPayerType.equals(TAM_MUKELLEF) && !taxPayerType.equals("")) {
				throw new KSPException(TM391_errorCode, "Mükellef Türü Dar, Tam ve boş olmalıdır");
			}

			if (!(userCode.startsWith(KSPConstants.MKK_CODE) || userCode.startsWith(KSPConstants.TAKASBANK_CODE))) {
				SP in = new SP();
				in.put("REG_NO", criRegisterNumber);
				in.put("MBR_ID", KSPConstants.TAKASBANK_CODE);
				in.setServiceName(MksServiceEnum.ACCOUNT_WEB_GET_ACCS_BY_REGNO_AND_MBRID);
				SP out = ServiceExecuter.execute(in);

				for (int i = 0; i < out.getSize("TABLE"); i++) {
					if (out.getAsString("TABLE", i, "ACC_CLASS").equals(YTRM_ORTK_SKLM_HSB)
							|| out.getAsString("TABLE", i, "ACC_CLASS").equals(YTRMC_FONU_SKLM_HSB)) {
						if (out.getAsString("TABLE", i, "ACC_CLASS").equals(YTRM_ORTK_SKLM_HSB)) {
							if (!out.getAsString("TABLE", i, "OP_STAT").equals(HESAP_ISLEM_DURUM_KAPALI))
								throw new KSPException(TM812_errorCode,
										"Sözkonusu sicilin TVS üyesinde 3 veya 10 sınıflı hesabı olduğundan ilgili güncellemeler TVS tarafından sağlanabilmektedir.");
						}
						else
							throw new KSPException(TM812_errorCode,
									"Sözkonusu sicilin TVS üyesinde 3 veya 10 sınıflı hesabı olduğundan ilgili güncellemeler TVS tarafından sağlanabilmektedir.");
					}
				}
			}

			Member member = AccountUtil.getMember(mbrID);
			Investor investor = AccountUtil.getInvestorByRegNo(criRegisterNumber, null);

			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", userCode);
			SP spMbrUser = ServiceExecuter.execute(spService);
			String mbrUserOid = spMbrUser.getAsString("USER_OID");

			InvestorUpdate investorUpdate = new InvestorUpdate();
			investorUpdate.setMbrIdOid(member);
			investorUpdate.setForeignFlg(domReal);
			investorUpdate.setGercekTuzel(real);
			investorUpdate.setPartnerPct(new BigDecimal(partnershipRatio));
			investorUpdate.setRegNoOid(investor);
			investorUpdate.setMsgIdOid(msgIdOID);
			investorUpdate.setEntMbrUserOid(mbrUserOid);
			investorUpdate.setOldTaxpayerType(investor.getTaxpayerType());
			investorUpdate.setNewTaxpayerType(taxPayerType);
			investorUpdate.setStatusCode(DEGISIKLIK_GIRIS);
			investorUpdate.setQueryFlag(Integer.parseInt(MERNIS_SORGULANMADI));
			investorUpdate.setOldMkFlag(investor.getMkFlag());
			investorUpdate.setNewMkFlag(mkFlag);

			if ((domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) ||
					(domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK) && spBag.existsKey("TC_KIMLIK_NO"))) {
				if (spBag.existsKey("TC_KIMLIK_NO")) {
					// Sadece TC Kimlik Numarası bildirildiyse, durum kodu ONAY
					// olan bir kayıt yaratılır.
					String mernis = spBag.getAsString("TC_KIMLIK_NO");

					if (mernis.startsWith("0")) {
						throw new KSPException(TM649_errorCode, "Yabancı Kimlik/T.C Kimlik No alanına girilen ilk değer '0' olamaz.");
					}

					/*
					 * if (!mernis.equals("") && !investor.getMernis().toString().equals(mernis)) { throw new KSPException(Y074_errorCode, "TC Kimlik No girildiyse, sicil numarasına ait olmalıdır." );
					 * }
					 */
					investorUpdate.setMernis(new BigDecimal(mernis));
					investorUpdate.setNewTaxNo(mernis);
					investorUpdate.setOldTaxNo(investor.getTaxNo());
				}
			}
			else {

				if (((investor.getTaxNo() == null) && !spBag.getAsString("VERGI_KIMLIK_NO").equals("")) ||
						((investor.getTaxNo() != null) && !investor.getTaxNo().equals(spBag.getAsString("VERGI_KIMLIK_NO")))) {
					investorUpdate.setNewTaxNo(spBag.getAsString("VERGI_KIMLIK_NO"));
					investorUpdate.setOldTaxNo(investor.getTaxNo());
				}

			}
			if (domReal.equals(UYRUK_YABANCI) && spBag.existsKey("TC_KIMLIK_NO")) {
				Person person = null;
				String foreignMernis = spBag.getAsString("TC_KIMLIK_NO");
				if (StringUtils.equals(mkFlag, "1")) {
					person = MernisUtil.getBlueMernisPerson(new BigDecimal(foreignMernis), investor.getBirthDate(), userCode, msgIdOID);
				}
				else {
					person = MernisUtil.getForeignMernisPerson(new BigDecimal(foreignMernis), investor.getBirthDate(),userCode, msgIdOID);
				}
				if (person != null) {
					if (person instanceof ForeignPerson) {
						ForeignPerson foreignPerson = null;
						foreignPerson = (ForeignPerson) person;
						MkkLogger.log(MkkLevel.INFO, "Mernis Ülke Kodu : " + foreignPerson.getNationalityCode());
						Country newCountry = new CountryModel().findByMernisCountryNo(String.valueOf(foreignPerson.getNationalityCode()));
						if (newCountry == null) {
							throw new KSPException(TH991_errorCode, "Mernisten gelen ülke bilgisi sistemde tanımlı değildir.");
						}
						String oldCountryCode = investor.getCountry() != null ? investor.getCountry().getCountryCode() : "";
						if (((investor.getMernis() == null) && (foreignPerson.getMernis() != null)) ||
								((investor.getMernis() != null) && !investor.getMernis().equals(BigDecimal.valueOf(foreignPerson.getMernis())))) {
							if (!"".equals(oldCountryCode))
								investorUpdate.setOldCountry(AccountUtil.getCountry(oldCountryCode));
							else
								investorUpdate.setOldCountry(null);
							investorUpdate.setNewCountry(newCountry);
						}
					}
					else if (person instanceof BluePerson) {
						BluePerson bluePerson = null;
						bluePerson = (BluePerson) person;
						MkkLogger.log(MkkLevel.INFO, "Mernis Ülke Kodu : " + bluePerson.getNationalityCode());
						Country newCountry = new CountryModel().findByMernisCountryNo(String.valueOf(bluePerson.getNationalityCode()));
						if (newCountry == null) {
							throw new KSPException(TH991_errorCode, "Mernisten gelen ülke bilgisi sistemde tanımlı değildir.");
						}
						String oldCountryCode = investor.getCountry() != null ? investor.getCountry().getCountryCode() : "";
						if (((investor.getMernis() == null) && (bluePerson.getMernis() != null)) ||
								((investor.getMernis() != null) && !investor.getMernis().equals(BigDecimal.valueOf(bluePerson.getMernis())))) {
							if (!"".equals(oldCountryCode))
								investorUpdate.setOldCountry(AccountUtil.getCountry(oldCountryCode));
							else
								investorUpdate.setOldCountry(null);
							investorUpdate.setNewCountry(newCountry);
						}
					}
				}
			}
			investorUpdate.setRecordStatus(STATUS_ACTIVE);
			session.save(investorUpdate);
			session.flush();

			spBag.put("ERROR_CODE", _0000_errorCode);
			spBag.put("TYPE", KSPConstants.HESAP);
			spBag.put("PURPOSE", AccountConstants.PURPOSE_UPDATE_INVESTOR);
			spBag.put("ORDER_INDEX", "1");
			spBag.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			try {
				ServiceExecuter.execute(spBag);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);

			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		finally {

		}
		return spOut;
	}

}// end class