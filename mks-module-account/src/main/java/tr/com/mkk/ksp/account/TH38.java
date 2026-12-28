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
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CountryModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.member.orm.SubSector;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Tanımlı olan yatırımcılara ait kimlik bilgilerini günceller.
 * 
 * @author fseyhan
 */
@Component(name = MksComponent.Account)
public class TH38 implements KSPConstants, ErrorConstants {

	/**
	 * Yatırımcı kimlik değişiklik geçerlilik kontrolünü yapar.
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void updateInvestorValidator(SP spin) throws KSPException {
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_UPDATE_REG_INVESTOR <br>
	 * <b>Amac: </b>Sistemde tanımlı olan yatırımcı bilgilerine ait vergi no veya tc kimlik no alanlarini günceller. <br>
	 * <b>Spec: </b>TH64 (https://confluence.mkk.com.tr/pages/viewpage.action?pageId=9437694) <br>
	 * <b>Input: </b>MEMBER_ID , UYRUK ,MKK_SICIL_NO,MUKELLEF_TURU,KIMLIK_TIPI,ORTAKLIK_ORANI <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_REG_INVESTOR, validatorMethod = "updateInvestorValidator")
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

			String userCode = spBag.get("SENDER").toString();
			String purpose = spBag.getAsString("PURPOSE");
			
			boolean isDomRealChanged = false;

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
					if (out.getAsString("TABLE", i, "ACC_CLASS").equals(KSPConstants.YTRMC_FONU_SKLM_HSB) ||
							out.getAsString("TABLE", i, "ACC_CLASS").equals(KSPConstants.YTRM_ORTK_SKLM_HSB)) {
						if (out.getAsString("TABLE", i, "ACC_CLASS").equals(KSPConstants.YTRM_ORTK_SKLM_HSB)) {
							if (!out.getAsString("TABLE", i, "OP_STAT").equals(KSPConstants.HESAP_ISLEM_DURUM_KAPALI))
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
			Investor investor = AccountUtil.getInvestorByRegNo(criRegisterNumber);

			if (AccountUtil.isInvestorsAccClassExist(criRegisterNumber) && (!StringUtils.equals(member.getTitle(), spBag.getAsString("UNVANI"))))
				throw new KSPException(TH038_errorCode,
						"Güncellenecek sicile ait 4 sınıflı hesap bulunması halinde kimliğin ünvanı ile güncellenecek hesabın ünvanı aynı olmalıdır.");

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
		
			if (spBag.existsAndNotBlank("FROM_OI")) {
				investorUpdate.setOiMsgIdOid(msgIdOID);
			}
			
			investorUpdate.setEntMbrUserOid(mbrUserOid);
			investorUpdate.setStatusCode(DEGISIKLIK_ILK_GIRIS);
			investorUpdate.setQueryFlag(Integer.parseInt(MERNIS_SORGULANMADI));

			if ((real.equals(KIMLIK_GERCEK) && investor.getGercekTuzel().equals(KIMLIK_GERCEK)) || (!real.equals(KIMLIK_GERCEK) && !investor.getGercekTuzel().equals(KIMLIK_GERCEK))) {
				investorUpdate.setGercekTuzel(real);
				if (!investor.getGercekTuzel().equals(real)) {
					investorUpdate.setNewGercekTuzel(real);
					investorUpdate.setOldGercekTuzel(investor.getGercekTuzel());
				}
			}
			else {
				throw new KSPException(TH381_errorCode, "Gerçek kimlik dışındaki kimlikler , gerçek kimlik tipine güncellenemez.");
			}

			if ((!investor.getForeignFlg().equals(domReal)) && real.equals(KIMLIK_GERCEK)) {
				if (!spBag.existsKey("CHECK_MERNIS")) {
					throw new KSPException(TH382_errorCode,"Mernis Bilgilerinde Değişiklik Var seçili olmalıdır.");
				}
				investorUpdate.setNewForeignFlg(domReal);
				investorUpdate.setOldForeignFlg(investor.getForeignFlg());
				
				
				if (domReal.equals(UYRUK_YABANCI) && (investor.getMernis() != null && !investor.getMernis().toString().equals(spBag.getAsString("TC_KIMLIK_NO"))))
					throw new KSPException(TH245_errorCode, "TCKN bilgisi değiştirilemez.");
				
				else if ((investor.getMernis() == null && !spBag.getAsString("TC_KIMLIK_NO").equals("")) ||
				          ((investor.getMernis() != null) && !investor.getMernis().toString().equals(spBag.getAsString("TC_KIMLIK_NO")))) {
					String investorNewMernis = spBag.getAsString("TC_KIMLIK_NO");
					String investorOldMernis =  investor.getMernis()!= null ? investor.getMernis().toString() : null; 
		
					investorUpdate.setNewMernis(investorNewMernis);
					investorUpdate.setOldMernis(investorOldMernis);
					investorUpdate.setMernis(investorNewMernis == null ? investor.getMernis() : new BigDecimal(investorNewMernis));
					investorUpdate.setNewTaxNo(investorNewMernis);
					investorUpdate.setOldTaxNo(investor.getTaxNo());
					
				}
				
				if (((investor.getCountry() == null) && !spBag.getAsString("ULKE").equals("")) ||
						((investor.getCountry() != null) && !investor.getCountry().getCountryCode().equals(spBag.getAsString("ULKE")))) {
					investorUpdate.setNewCountry(AccountUtil.getCountry((spBag.getAsString("ULKE"))));
					investorUpdate.setOldCountry(investor.getCountry());
				}
				isDomRealChanged = true;
			}
		
			if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK) ||
					domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK) && spBag.existsKey("CHECK_MERNIS")) {
				if (spBag.existsKey("TC_KIMLIK_NO")) {

					String mernis = spBag.getAsString("TC_KIMLIK_NO");
					// Sadece TC Kimlik Numarası bildirildiyse, durum kodu ONAY
					// olan bir kayıt yaratılır.

					int tcknQueryCount = MernisUtil.getMernisLogQueryCount(new BigDecimal(mernis), "1", mbrID);
					int totalMernisQueryNumber = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("MERNIS_TOTAL_QUERY_NUMBER", "10").getKeyValue());
					if (tcknQueryCount >= totalMernisQueryNumber)
						throw new KSPException(ErrorConstants.TH010_errorCode, "Bu TCKN için günlük sorgulanabilen değer sayısı aşılmıştır. ");

					if (!mernis.equals("") && (investor.getMernis() != null && !investor.getMernis().toString().equals(mernis)) && !isDomRealChanged) {
						throw new KSPException(Y074_errorCode, "TC Kimlik no/Yabancı Kimlik No girildiyse, sicil numarasına ait olmalıdır.");
					}
					if (!investor.getTaxpayerType().equals(taxPayerType)) {
						investorUpdate.setOldTaxpayerType(investor.getTaxpayerType());
						investorUpdate.setNewTaxpayerType(taxPayerType);
					}
					
					investorUpdate.setNewBirthDate(spBag.getAsString("NEW_BIRTH_DATE"));
					investorUpdate.setOldBirthDate(investor.getBirthDate());

					investorUpdate.setMernis(new BigDecimal(mernis));
				}
				else {
					if (!investor.getTaxpayerType().equals(taxPayerType)) {
						investorUpdate.setOldTaxpayerType(investor.getTaxpayerType());
						investorUpdate.setNewTaxpayerType(taxPayerType);
					}
				}
							
			}
			else {
				SP spHasGDR = new SP();
				spHasGDR.setServiceName(MksServiceEnum.SERVICE_HK56_HAS_GROSS_DIVIDEND_REQUEST);
				spHasGDR.put("REG_NO_OID", investor.getObjid());
				spHasGDR = ServiceExecuter.execute(spHasGDR);
				if (spHasGDR.get("EXISTS").toBoolean()) {
					if ((spBag.existsKey("VERGI_KIMLIK_NO") && StringUtils.isEmpty(spBag.getAsString("VERGI_KIMLIK_NO")))
							|| (spBag.existsKey("VERGI_KIMLIK_NO") && StringUtils.isEmpty(spBag.getAsString("VERGI_DAIRESI")))) {
						throw new KSPException(TM816_errorCode);
					}
				}
				if (((investor.getTaxpayerType() == null) && !taxPayerType.equals("")) ||
						((investor.getTaxpayerType() != null) && !investor.getTaxpayerType().equals(taxPayerType))) {
					investorUpdate.setNewTaxpayerType(taxPayerType);
					investorUpdate.setOldTaxpayerType(investor.getTaxpayerType());
				}

				if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL)) {
					if (((investor.getTitle() == null) && !spBag.getAsString("UNVANI").equals("")) ||
							((investor.getTitle() != null) && !investor.getTitle().equals(spBag.getAsString("UNVANI")))) {
						investorUpdate.setNewTitle(spBag.getAsString("UNVANI"));
						investorUpdate.setOldTitle(investor.getTitle());
					}

					if (((investor.getTaxNo() == null) && !spBag.getAsString("VERGI_KIMLIK_NO").equals("")) ||
							((investor.getTaxNo() != null) && !investor.getTaxNo().equals(spBag.getAsString("VERGI_KIMLIK_NO")))) {
						investorUpdate.setNewTaxNo(spBag.getAsString("VERGI_KIMLIK_NO"));
						investorUpdate.setOldTaxNo(investor.getTaxNo());
					}
					if (((investor.getTaxDept() == null) && !spBag.getAsString("VERGI_DAIRESI").equals("")) ||
							((investor.getTaxDept() != null) && !investor.getTaxDept().equals(spBag.getAsString("VERGI_DAIRESI")))) {
						investorUpdate.setNewTaxDept(spBag.getAsString("VERGI_DAIRESI"));
						investorUpdate.setOldTaxDept(investor.getTaxDept());
					}
					if (((investor.getLei() == null) && !spBag.getAsString("SWIFT_KODU").equals("")) ||
							((investor.getLei() != null) && !investor.getLei().equals(spBag.getAsString("SWIFT_KODU")))) {
						AccountUtil.checkUniqueLei(spBag.getAsString("SWIFT_KODU"), "", "", criRegisterNumber);
						AccountUtil.validateLei(spBag.getAsString("SWIFT_KODU"));
						investorUpdate.setNewLei(spBag.getAsString("SWIFT_KODU"));
						investorUpdate.setOldLei(investor.getLei());
					}
				}
				else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_YATORTK)) {
					if (((investor.getTitle() == null) && !spBag.getAsString("UNVANI").equals("")) ||
					        ((investor.getTitle() != null) && !investor.getTitle().equals(spBag.getAsString("UNVANI")))) {
						investorUpdate.setNewTitle(spBag.getAsString("UNVANI"));
						investorUpdate.setOldTitle(investor.getTitle());
					}
					if (((investor.getTaxNo() == null) && !spBag.getAsString("VERGI_KIMLIK_NO").equals("")) ||
					        ((investor.getTaxNo() != null) && !investor.getTaxNo().equals(spBag.getAsString("VERGI_KIMLIK_NO")))) {
						investorUpdate.setNewTaxNo(spBag.getAsString("VERGI_KIMLIK_NO"));
						investorUpdate.setOldTaxNo(investor.getTaxNo());
					}
					if (((investor.getTaxDept() == null) && !spBag.getAsString("VERGI_DAIRESI").equals("")) ||
					        ((investor.getTaxDept() != null) && !investor.getTaxDept().equals(spBag.getAsString("VERGI_DAIRESI")))) {
						investorUpdate.setNewTaxDept(spBag.getAsString("VERGI_DAIRESI"));
						investorUpdate.setOldTaxDept(investor.getTaxDept());
					}
					if (((investor.getLei() == null) && !spBag.getAsString("SWIFT_KODU").equals("")) ||
					        ((investor.getLei() != null) && !investor.getLei().equals(spBag.getAsString("SWIFT_KODU")))) {
						AccountUtil.checkUniqueLei(spBag.getAsString("SWIFT_KODU"), "", "", criRegisterNumber);
						AccountUtil.validateLei(spBag.getAsString("SWIFT_KODU"));
						investorUpdate.setNewLei(spBag.getAsString("SWIFT_KODU"));
						investorUpdate.setOldLei(investor.getLei());
					}
				}
				else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_FON)) {
					if (((investor.getTitle() == null) && !spBag.getAsString("UNVANI").equals("")) ||
					        ((investor.getTitle() != null) && !investor.getTitle().equals(spBag.getAsString("UNVANI")))) {
						investorUpdate.setNewTitle(spBag.getAsString("UNVANI"));
						investorUpdate.setOldTitle(investor.getTitle());
					}
					if (((investor.getTaxNo() == null) && !spBag.getAsString("VERGI_KIMLIK_NO").equals("")) ||
					        ((investor.getTaxNo() != null) && !investor.getTaxNo().equals(spBag.getAsString("VERGI_KIMLIK_NO")))) {
						investorUpdate.setNewTaxNo(spBag.getAsString("VERGI_KIMLIK_NO"));
						investorUpdate.setOldTaxNo(investor.getTaxNo());
					}
					if (((investor.getTaxDept() == null) && !spBag.getAsString("VERGI_DAIRESI").equals("")) ||
					        ((investor.getTaxDept() != null) && !investor.getTaxDept().equals(spBag.getAsString("VERGI_DAIRESI")))) {
						investorUpdate.setNewTaxDept(spBag.getAsString("VERGI_DAIRESI"));
						investorUpdate.setOldTaxDept(investor.getTaxDept());
					}
					if (((investor.getLei() == null) && !spBag.getAsString("SWIFT_KODU").equals("")) ||
					        ((investor.getLei() != null) && !investor.getLei().equals(spBag.getAsString("SWIFT_KODU")))) {
						AccountUtil.checkUniqueLei(spBag.getAsString("SWIFT_KODU"), "", "", criRegisterNumber);
						AccountUtil.validateLei(spBag.getAsString("SWIFT_KODU"));
						investorUpdate.setNewLei(spBag.getAsString("SWIFT_KODU"));
						investorUpdate.setOldLei(investor.getLei());
					}
				}
				else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK) && !spBag.existsKey("CHECK_MERNIS")) {
					if (((investor.getFirstName() == null) && !spBag.getAsString("ADI").equals("")) ||
							((investor.getFirstName() != null) && !investor.getFirstName().equals(spBag.getAsString("ADI")))) {
						investorUpdate.setNewFirstName(spBag.getAsString("ADI"));
						investorUpdate.setOldFirstName(investor.getFirstName());
					}
					if (((investor.getLastName() == null) && !spBag.getAsString("SOYADI").equals("")) ||
							((investor.getLastName() != null) && !investor.getLastName().equals(spBag.getAsString("SOYADI")))) {
						investorUpdate.setNewLastName(spBag.getAsString("SOYADI"));
						investorUpdate.setOldLastName(investor.getLastName());
					}
					if (((investor.getIdSerialNo() == null) && !spBag.getAsString("KIMLIK_SERI_NO").equals("")) ||
							((investor.getIdSerialNo() != null) && !investor.getIdSerialNo().equals(spBag.getAsString("KIMLIK_SERI_NO")))) {
						investorUpdate.setNewIdSerialNo(spBag.getAsString("KIMLIK_SERI_NO"));
						investorUpdate.setOldIdSerialNo(investor.getIdSerialNo());
					}
					if (((investor.getFatherName() == null) && !spBag.getAsString("BABA_ADI").equals("")) ||
							((investor.getFatherName() != null) && !investor.getFatherName().equals(spBag.getAsString("BABA_ADI")))) {
						investorUpdate.setNewFatherName(spBag.getAsString("BABA_ADI"));
						investorUpdate.setOldFatherName(investor.getFatherName());
					}
					if (((investor.getMotherName() == null) && !spBag.getAsString("ANNE_ADI").equals("")) ||
							((investor.getMotherName() != null) && !investor.getMotherName().equals(spBag.getAsString("ANNE_ADI")))) {
						investorUpdate.setNewMotherName(spBag.getAsString("ANNE_ADI"));
						investorUpdate.setOldMotherName(investor.getMotherName());
					}
					if (((investor.getCountry() == null) && !spBag.getAsString("ULKE").equals("")) ||
							((investor.getCountry() != null) && !investor.getCountry().getCountryCode().equals(spBag.getAsString("ULKE")))) {
						investorUpdate.setNewCountry(AccountUtil.getCountry((spBag.getAsString("ULKE"))));
						investorUpdate.setOldCountry(investor.getCountry());
					}
					if (((investor.getBirthPlace() == null) && !spBag.getAsString("DOGUM_YERI").equals("")) ||
							((investor.getBirthPlace() != null) && !investor.getBirthPlace().equals(spBag.getAsString("DOGUM_YERI")))) {
						investorUpdate.setNewBirthPlace(spBag.getAsString("DOGUM_YERI"));
						investorUpdate.setOldBirthPlace(investor.getBirthPlace());
					}
					if (((investor.getBirthDate() == null) && !spBag.getAsString("DOGUM_TARIHI").equals("")) ||
							((investor.getBirthDate() != null) && !investor.getBirthDate().equals(spBag.getAsString("DOGUM_TARIHI")))) {
						investorUpdate.setNewBirthDate(spBag.getAsString("DOGUM_TARIHI"));
						investorUpdate.setOldBirthDate(investor.getBirthDate());
					}
					if (((investor.getGender() == null) && !spBag.getAsString("CINSIYETI").equals("")) ||
							((investor.getGender() != null) && !investor.getGender().equals(spBag.getAsString("CINSIYETI")))) {
						investorUpdate.setNewGender(spBag.getAsString("CINSIYETI"));
						investorUpdate.setOldGender(investor.getGender());
					}
					if (((investor.getTaxNo() == null) && !spBag.getAsString("VERGI_KIMLIK_NO").equals("")) ||
							((investor.getTaxNo() != null) && !investor.getTaxNo().equals(spBag.getAsString("VERGI_KIMLIK_NO")))) {
						investorUpdate.setNewTaxNo(spBag.getAsString("VERGI_KIMLIK_NO"));
						investorUpdate.setOldTaxNo(investor.getTaxNo());
					}
				}
				else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_TUZEL)) {
					String title = spBag.getAsString("UNVANI");
					String taxNo = (spBag.existsKey("VERGI_KIMLIK_NO")) ? spBag.getAsString("VERGI_KIMLIK_NO") : "";
					if (((investor.getTaxNo() == null) && !taxNo.equals("")) ||
							((investor.getTaxNo() != null) && !investor.getTaxNo().equals(taxNo))) {
						investorUpdate.setNewTaxNo(taxNo);
						investorUpdate.setOldTaxNo(investor.getTaxNo());
					}

					if (((investor.getTitle() == null) && !title.equals("")) ||
							((investor.getTitle() != null) && !investor.getTitle().equals(title))) {
						investorUpdate.setNewTitle(title);
						investorUpdate.setOldTitle(investor.getTitle());
					}

					// yabancı & tuzel Sektor ve Altsektor bilgisi alınır
					String sectorCode = spBag.existsKey("SEKTOR") ? spBag.getAsString("SEKTOR") : "";
					String subSectorCode = spBag.existsKey("ALT_SEKTOR") ? spBag.getAsString("ALT_SEKTOR") : "";

					if ((StringUtils.isNotBlank(sectorCode) && StringUtils.isBlank(subSectorCode)) || (StringUtils.isBlank(sectorCode) && StringUtils.isNotBlank(subSectorCode))) {
						throw new KSPException(TH416_errorCode, "Sektör kodu girildiğinde alt sektör kodu dolu olmalıdır.");
					}

					if (((investor.getSector() == null) && !sectorCode.equals("")) ||
							((investor.getSector() != null) && !(investor.getSector().getSectorCode() + "").equals(sectorCode))) {
						investorUpdate.setNewSector(AccountUtil.getSector(spBag.getAsString("SEKTOR")));
						investorUpdate.setOldSector(investor.getSector());

						SubSector subSector = AccountUtil.getSubSector(sectorCode, subSectorCode);
						investorUpdate.setNewSubSector(subSector);
						investorUpdate.setOldSubSector(investor.getSubSector());
					}

					if (((investor.getTaxDept() == null) && !spBag.getAsString("VERGI_DAIRESI").equals("")) ||
							((investor.getTaxDept() != null) && !investor.getTaxDept().equals(spBag.getAsString("VERGI_DAIRESI")))) {
						investorUpdate.setNewTaxDept(spBag.getAsString("VERGI_DAIRESI"));
						investorUpdate.setOldTaxDept(investor.getTaxDept());
					}
					if (((investor.getLei() == null) && !spBag.getAsString("SWIFT_KODU").equals("")) ||
							((investor.getLei() != null) && !investor.getLei().equals(spBag.getAsString("SWIFT_KODU")))) {
						AccountUtil.checkUniqueLei(spBag.getAsString("SWIFT_KODU"), "", "", criRegisterNumber);
						AccountUtil.validateLei(spBag.getAsString("SWIFT_KODU"));
						investorUpdate.setNewLei(spBag.getAsString("SWIFT_KODU"));
						investorUpdate.setOldLei(investor.getLei());
					}
					if (((investor.getCountry() == null) && !spBag.getAsString("ULKE").equals("")) ||
							((investor.getCountry() != null) && !investor.getCountry().getCountryCode().equals(spBag.getAsString("ULKE")))) {
						investorUpdate.setNewCountry(AccountUtil.getCountry((spBag.getAsString("ULKE"))));
						investorUpdate.setOldCountry(investor.getCountry());
					}

				}
				else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_FON)) {
					String title = spBag.getAsString("UNVANI");
					String taxNo = (spBag.existsKey("VERGI_KIMLIK_NO")) ? spBag.getAsString("VERGI_KIMLIK_NO") : "";
					if (((investor.getTaxNo() == null) && !taxNo.equals("")) ||
							((investor.getTaxNo() != null) && !investor.getTaxNo().equals(taxNo))) {
						investorUpdate.setNewTaxNo(taxNo);
						investorUpdate.setOldTaxNo(investor.getTaxNo());
					}

					if (((investor.getTitle() == null) && !title.equals("")) ||
							((investor.getTitle() != null) && !investor.getTitle().equals(title))) {
						investorUpdate.setNewTitle(title);
						investorUpdate.setOldTitle(investor.getTitle());
					}

					if (((investor.getTaxDept() == null) && !spBag.getAsString("VERGI_DAIRESI").equals("")) ||
							((investor.getTaxDept() != null) && !investor.getTaxDept().equals(spBag.getAsString("VERGI_DAIRESI")))) {
						investorUpdate.setNewTaxDept(spBag.getAsString("VERGI_DAIRESI"));
						investorUpdate.setOldTaxDept(investor.getTaxDept());
					}
					if (((investor.getLei() == null) && !spBag.getAsString("SWIFT_KODU").equals("")) ||
							((investor.getLei() != null) && !investor.getLei().equals(spBag.getAsString("SWIFT_KODU")))) {
						AccountUtil.checkUniqueLei(spBag.getAsString("SWIFT_KODU"), "", "", criRegisterNumber);
						AccountUtil.validateLei(spBag.getAsString("SWIFT_KODU"));
						investorUpdate.setNewLei(spBag.getAsString("SWIFT_KODU"));
						investorUpdate.setOldLei(investor.getLei());
					}
					if (((investor.getCountry() == null) && !spBag.getAsString("ULKE").equals("")) ||
							((investor.getCountry() != null) && !investor.getCountry().getCountryCode().equals(spBag.getAsString("ULKE")))) {
						investorUpdate.setNewCountry(AccountUtil.getCountry((spBag.getAsString("ULKE"))));
						investorUpdate.setOldCountry(investor.getCountry());
					}
				}
				else if (real.equals(KIMLIK_DIGER)) {
					if (((investor.getTitle() == null) && !spBag.getAsString("UNVANI").equals("")) ||
							((investor.getTitle() != null) && !investor.getTitle().equals(spBag.getAsString("UNVANI")))) {
						investorUpdate.setNewTitle(spBag.getAsString("UNVANI"));
						investorUpdate.setOldTitle(investor.getTitle());
					}

					if (((investor.getTaxNo() == null) && !spBag.getAsString("VERGI_KIMLIK_NO").equals("")) ||
							((investor.getTaxNo() != null) && !investor.getTaxNo().equals(spBag.getAsString("VERGI_KIMLIK_NO")))) {
						investorUpdate.setNewTaxNo(spBag.getAsString("VERGI_KIMLIK_NO"));
						investorUpdate.setOldTaxNo(investor.getTaxNo());
					}
					if (((investor.getTaxDept() == null) && !spBag.getAsString("VERGI_DAIRESI").equals("")) ||
							((investor.getTaxDept() != null) && !investor.getTaxDept().equals(spBag.getAsString("VERGI_DAIRESI")))) {
						investorUpdate.setNewTaxDept(spBag.getAsString("VERGI_DAIRESI"));
						investorUpdate.setOldTaxDept(investor.getTaxDept());
					}
					if (((investor.getLei() == null) && !spBag.getAsString("SWIFT_KODU").equals("")) ||
							((investor.getLei() != null) && !investor.getLei().equals(spBag.getAsString("SWIFT_KODU")))) {
						AccountUtil.checkUniqueLei(spBag.getAsString("SWIFT_KODU"), "", "", criRegisterNumber);
						AccountUtil.validateLei(spBag.getAsString("SWIFT_KODU"));
						investorUpdate.setNewLei(spBag.getAsString("SWIFT_KODU"));
						investorUpdate.setOldLei(investor.getLei());
					}
					if (domReal.equals(UYRUK_YABANCI))
						if (((investor.getCountry() == null) && !spBag.getAsString("ULKE").equals("")) ||
								((investor.getCountry() != null) && !investor.getCountry().getCountryCode().equals(spBag.getAsString("ULKE")))) {
							investorUpdate.setNewCountry(AccountUtil.getCountry((spBag.getAsString("ULKE"))));
							investorUpdate.setOldCountry(investor.getCountry());
						}
				}
			}
			if (domReal.equals(UYRUK_YABANCI) && (spBag.existsKey("CHECK_MERNIS") || spBag.existsKey("CHECK_BLUE_CARD" )&& spBag.existsKey("TC_KIMLIK_NO"))) {
				
					Person person = null;
					String mkFlag = investor.getMkFlag();
					String mernis = spBag.getAsString("TC_KIMLIK_NO");
					String birthDate = spBag.getAsString("NEW_BIRTH_DATE");

					if (spBag.existsKey("CHECK_BLUE_CARD")) {
						investorUpdate.setOldMkFlag(investor.getMkFlag());
						investorUpdate.setNewMkFlag(spBag.getAsString("CHECK_BLUE_CARD"));
						mkFlag = spBag.getAsString("CHECK_BLUE_CARD");
					}

					if (StringUtils.equals(mkFlag, "1")) {
						person = MernisUtil.getBlueMernisPerson(new BigDecimal(mernis),birthDate, userCode, msgIdOID);
					}
					else {
						
						person = MernisUtil.getForeignMernisPerson(new BigDecimal(mernis), birthDate, userCode, msgIdOID);
					}
					if (person instanceof ForeignPerson) {
						ForeignPerson foreignPerson = null;
						foreignPerson = (ForeignPerson) person;
						MkkLogger.log(MkkLevel.INFO, "Mernis Ülke Kodu : " + foreignPerson.getNationalityCode());
						Country newCountry = new CountryModel().findByMernisCountryNo(String.valueOf(foreignPerson.getNationalityCode()));
						if (newCountry == null) {
							throw new KSPException(TH991_errorCode, "Mernisten gelen ülke bilgisi sistemde tanımlı değildir.");
						}
						String oldCountryCode = investor.getCountry() != null ? investor.getCountry().getCountryCode() : "";
						if (((investor.getCountry() == null) && !(newCountry.getCountryCode()).equals("")) ||
						        ((investor.getCountry() != null) && !investor.getCountry().getCountryCode().equals(newCountry.getCountryCode()))) {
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
						if (((investor.getCountry() == null) && !(newCountry.getCountryCode()).equals("")) ||
						        ((investor.getCountry() != null) && !investor.getCountry().getCountryCode().equals(newCountry.getCountryCode()))) {
							if (!"".equals(oldCountryCode))
								investorUpdate.setOldCountry(AccountUtil.getCountry(oldCountryCode));
							else
								investorUpdate.setOldCountry(null);
							investorUpdate.setNewCountry(newCountry);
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
			}catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
			}
			
		}catch (Exception e){
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

}// end class