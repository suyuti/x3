package tr.com.mkk.ksp.account;

import java.math.BigDecimal;
import java.util.List;
import java.util.ListIterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.internal.InvestorUtil;
import tr.com.mkk.ksp.account.mernis.BluePerson;
import tr.com.mkk.ksp.account.mernis.ForeignPerson;
import tr.com.mkk.ksp.account.mernis.MernisUtil;
import tr.com.mkk.ksp.account.mernis.Person;
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.account.orm.Country;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.account.orm.InvLogFieldMapping;
import tr.com.mkk.ksp.account.orm.InvLogOperation;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.InvestorMkkUpdate;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CountryModel;
import tr.com.mkk.ksp.core.model.InvLogFieldMappingModel;
import tr.com.mkk.ksp.member.orm.Sector;
import tr.com.mkk.ksp.member.orm.SubSector;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * TH56 SİCİL BİRLEŞTİRME
 * 
 * @author okayan
 */
@Component(name = MksComponent.Account)
public class TH58 implements KSPConstants, ErrorConstants {

	/**
	 * @param spin
	 * @throws KSPException
	 */
	public static void saveValidator(SP spin) throws KSPException {
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_NEW_INVESTOR_MKK_UPDATE <br>
	 * <b>Amac: </b>Yatırımcı bilgilerinde degisiklik yapar. <br>
	 * <b>Spec: </b>TH58 (https://confluence.mkk.com.tr/pages/viewpage.action?pageId=8128249) <br>
	 * <b>Input: </b>REG_NO,BILDIRIM_YAPILMASIN,ISIN_CODE <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_NEW_INVESTOR_MKK_UPDATE, validatorMethod = "saveValidator")
	public SP save(SP spin) throws KSPException {
		Session session = null;
		InvestorMkkUpdate invUpdate = new InvestorMkkUpdate();
		final int taxNoLength = 10;
		final int taxNoLengthRG = 11;
		try {
			boolean vergiNoDegisti = false;
			boolean vergiDairesiDegisti = false;
			boolean unvaniDegisti = false;
			boolean countryChanged = false;
			String regNo = spin.getAsString("REG_NO");
			String msgOID = spin.getAsString("MESSAGE_OID");
			String sendMember = spin.getAsString("SENDER_MEMBER");
			String bildirimYapilmasin = spin.getAsString("BILDIRIM_YAPILMASIN");

			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spin.getAsString("SENDER"));
			SP spOut = ServiceExecuter.execute(spService);
			String mbrUserOid = spOut.getAsString("USER_OID");

			if (null != AccountUtil.getInvestorMkkUpdate(regNo, DEGISIKLIK_GIRIS)) {
				throw new KSPException(Y227_errorCode, "Sicil değişiklik logunda sicil için GR durumunda kayıt olmamalıdır.");
			}

			if (null != AccountUtil.getInvestorUpdate("", regNo, DEGISIKLIK_GIRIS)) {
				throw new KSPException(Y227_errorCode, "Sicil değişiklik logunda sicil için GR durumunda kayıt olmamalıdır.");
			}

			if (null != AccountUtil.getInvestorUpdate("", regNo, DEGISIKLIK_ILK_GIRIS)) {
				throw new KSPException(Y227_errorCode, "Sicil değişiklik logunda sicil için IG durumunda kayıt olmamalıdır.");
			}

			session = HibernateUtil.getSession();

			if ((spin.existsKey("UNVAN") && spin.getAsString("UNVAN").indexOf("&") > -1)
					|| (spin.existsKey("ADI") && spin.getAsString("ADI").indexOf("&") > -1) ||
					(spin.existsKey("SOYADI") && spin.getAsString("SOYADI").indexOf("&") > -1)) {
				throw new KSPException(TM559_errorCode, "Ad, soyad, unvan bilgisi & karekteri içermemelidir");
			}

			Query<Investor> query = session.createQuery("select inv from Investor as inv where inv.registryNo = :criRegisterNumber ");
			query.setParameter("criRegisterNumber", Integer.parseInt(regNo));
			List<Investor> list = query.list();
			Investor investor = null;

			if (list.size() > 0)
				investor = list.get(0);
			// Investor investor = AccountUtil.getInvestorByRegNo(regNo);
			if (null == investor) // 5.a.i
				throw new KSPException(Y123_errorCode, "Sicil Numarası yatırımcı listesinde tanımlı olmalıdır");
			/*
			 * if (PASSIVE.equals(investor.getInvStat())) // 5.a.ii throw new KSPException(Y124_errorCode, "Sicil Numarasının Statusu -P- Pasif- olmamalıdır.");
			 */

			String identityType = spin.getAsString("KIMLIK_TIPI");
			String foreignFlag = spin.getAsString("UYRUK");
			String taxNo = spin.getAsString("VERGI_NO");
			String birthDate = spin.getAsString("DOGUM_TARIHI");

			if (StringUtils.isNotEmpty(investor.getTaxNo()) && StringUtils.isEmpty(taxNo)) {
				// HK35 hatası
				Query<?> query1 = session.createQuery("select gd from GrossDividend as gd where gd.taxNo = :invTaxNo and gd.opStat!='IP'");
				query1.setParameter("invTaxNo", investor.getTaxNo());

				if (query1.iterate().hasNext()) {
					throw new KSPException(HK35_errorCode, "Brüt Temettü Talep listesinde mesajda iletilen üye kodu + hesap numarasına ait giriş veya onay kaydı olmamalıdır.");
				}
			}

			BigDecimal mernis = spin.getAsString("MERNIS").equals("") ? null : spin.get("MERNIS").toBigDecimal();
			boolean checkMernis = spin.get("CHECK_MERNIS").toBoolean();
			if (checkMernis || (null != mernis && !mernis.equals(investor.getMernis())) ||
					null == mernis && null != investor.getMernis()) {
				if (null != mernis) {
					Person person = null;
					if (UYRUK_YERLI.equals(foreignFlag) && KIMLIK_GERCEK.equals(identityType))
						person = MernisUtil.getMernisPerson(mernis, birthDate, sendMember, msgOID);
					else if (UYRUK_YABANCI.equals(foreignFlag) && KIMLIK_GERCEK.equals(identityType)) {
						String mkFlag = spin.existsAndNotEmpty("MK_FLAG") ? spin.getAsString("MK_FLAG") : investor.getMkFlag();
						
						if (StringUtils.equals(mkFlag, "1")) 
							person = MernisUtil.getBlueMernisPerson(mernis, birthDate, sendMember, msgOID);
						else 
							person = MernisUtil.getForeignMernisPerson(mernis, birthDate, sendMember, msgOID);
						
					}

					if (person != null && Person.ERR_SUCCESS != person.getErrCode()) { // 5.a.iii
						throw new KSPException(Y230_errorCode, "TC Kimlik no/Yabancı Kimlik No girildiyse Mernis sisteminde tanımlı olmalıdır");
					}

					Investor inv = AccountUtil.getInvestorByMernis(mernis);
					if (null != inv && !(checkMernis && inv.getObjid().equals(investor.getObjid()))) { // 5.a.iv
						throw new KSPException(Y166_errorCode,
								"TC Kimlik no/Yabancı Kimlik No girildiyse INVESTORS Listesinde aynı mernis numarasına sahip başka bir sicil olmamalıdır");
					}

					if (!checkMernis && UYRUK_YABANCI.equals(foreignFlag) && KIMLIK_GERCEK.equals(identityType)) {
						invUpdate.setOldTaxNo(investor.getTaxNo());
						invUpdate.setNewTaxNo(mernis.toString());
					}
				}

				invUpdate.setOldMernis(investor.getMernis());
				invUpdate.setNewMernis(mernis);
			}

			if (UYRUK_YERLI.equals(foreignFlag) && KIMLIK_GERCEK.equals(identityType)) {
				if (!taxNo.equals("") && taxNo.length() != taxNoLengthRG) {
					throw new KSPException(TM546_errorCode, "'Vergi No' alanın uzunluğu 11 olmalıdır.");
				}

			}
			else {
				if (!(foreignFlag.equals(UYRUK_YABANCI) && identityType.equals(KIMLIK_GERCEK))) {
					if (!taxNo.equals("") && taxNo.length() != taxNoLength) {
						throw new KSPException(TM297_errorCode, "'Vergi No' alanın uzunluğu 10 olmalıdır.");
					}
				}
			}

			String oldTaxNo = null != investor.getTaxNo() ? investor.getTaxNo() : "";
			if (!taxNo.equals(oldTaxNo)) {
				if (!"".equals(taxNo)) {
					Investor inv = AccountUtil.getInvestorByTaxNo(taxNo, "");
					if (null != inv) {
						throw new KSPException(Y224_errorCode, "INVESTORS listesinde aynı vergi numarasına sahip başka bir sicil olmamalıdır");
					}
				}
				invUpdate.setOldTaxNo(investor.getTaxNo());
				invUpdate.setNewTaxNo(taxNo);
				vergiNoDegisti = true;
			}

			String title = spin.getAsString("UNVAN");
			String oldTitle = null != investor.getTitle() ? investor.getTitle() : "";
			if (!title.equals(oldTitle)) {
				if (!"".equals(title)) {
					Investor inv = AccountUtil.getInvestorByTitle(title, "");
					if (null != inv) {
						throw new KSPException(Y225_errorCode, "INVESTORS listesinde aynı vergi numarasına sahip başka bir sicil olmamalıdır");
					}
				}
				invUpdate.setOldTitle(investor.getTitle());
				invUpdate.setNewTitle(title);
				unvaniDegisti = true;
			}

			// kimlik tipi

			String oldIdentityType = null != investor.getGercekTuzel() ? investor.getGercekTuzel() : "";
			boolean kimlikTipiDegisti = false;
			if (!identityType.equals(oldIdentityType)) {
				invUpdate.setOldIdentityType(oldIdentityType);
				invUpdate.setNewIdentityType(identityType);
				kimlikTipiDegisti = true;
			}

			// uyruk

			String oldForeignFlag = null != investor.getForeignFlg() ? investor.getForeignFlg() : "";
			boolean uyrukDegisti = false;
			if (!foreignFlag.equals(oldForeignFlag)) {
				invUpdate.setOldForeignFlg(oldForeignFlag);
				invUpdate.setNewForeignFlg(foreignFlag);
				uyrukDegisti = true;
			}

			// mükellef türü
			String taxpayerType = spin.getAsString("MUKELLEF_TURU");
			String oldTaxpayerType = null != investor.getTaxpayerType() ? investor.getTaxpayerType() : "";
			boolean taxPayerTypeDegisti = false;
			if (!taxpayerType.equals(oldTaxpayerType)) {
				invUpdate.setOldTaxpayerType(oldTaxpayerType);
				invUpdate.setNewTaxpayerType(taxpayerType);
				taxPayerTypeDegisti = true;
			}

			String sectorCode = spin.getAsStringNotFound("SEKTOR_KODU");
			String subSectorCode = spin.getAsStringNotFound("ALT_SEKTOR_KODU");
			if ((StringUtils.isNotBlank(sectorCode) && StringUtils.isBlank(subSectorCode)) || (StringUtils.isBlank(sectorCode) && StringUtils.isNotBlank(subSectorCode))) {
				throw new KSPException(TH416_errorCode, "Sektör kodu girildiğinde alt sektör kodu dolu olmalıdır.");
			}

			String oldSectorCode = investor.getSector() != null ? investor.getSector().getSectorCode() : "";
			if (!sectorCode.equals(oldSectorCode)) {
				Sector sector = StringUtils.isEmpty(sectorCode) ? null : AccountUtil.getSector(sectorCode);
				invUpdate.setOldSector(investor.getSector());
				invUpdate.setNewSector(sector);
			}

			String oldSubSectorCode = investor.getSubSector() != null ? investor.getSubSector().getSubSectorCode() + "" : "";
			if (!subSectorCode.equals(oldSubSectorCode)) {
				String sectorCodeUsed = StringUtils.isNotEmpty(sectorCode) ? sectorCode : oldSectorCode;
				SubSector subSector = StringUtils.isEmpty(subSectorCode) ? null : AccountUtil.getSubSector(sectorCodeUsed, subSectorCode);
				invUpdate.setOldSubSector(investor.getSubSector());
				invUpdate.setNewSubSector(subSector);
			}

			String swift = spin.getAsString("SWIFT");

			String oldSwift = null != investor.getLei() ? investor.getLei() : "";
			if (!swift.equals(oldSwift)) {
				AccountUtil.checkUniqueLei(swift, "", "", regNo);
				AccountUtil.validateLei(swift);
				invUpdate.setOldLei(oldSwift);
				invUpdate.setNewLei(swift);
			}

			String taxDept = spin.getAsString("VERGI_DAIRESI");
			String oldTaxDept = null != investor.getTaxDept() ? investor.getTaxDept() : "";
			if (!taxDept.equals(oldTaxDept)) {
				invUpdate.setOldTaxDept(oldTaxDept);
				invUpdate.setNewTaxDept(taxDept);
				vergiDairesiDegisti = true;
			}

			String firstName = spin.getAsString("ADI");
			String oldFirstName = null != investor.getFirstName() ? investor.getFirstName() : "";
			if (!firstName.equals(oldFirstName)) {
				invUpdate.setOldFirstName(oldFirstName);
				invUpdate.setNewFirstName(firstName);
			}

			String lastName = spin.getAsString("SOYADI");
			String oldLastName = null != investor.getLastName() ? investor.getLastName() : "";
			if (!lastName.equals(oldLastName)) {
				invUpdate.setOldLastName(oldLastName);
				invUpdate.setNewLastName(lastName);
			}

			String idSerialNo = spin.getAsString("KIMLIK_SERI_NO");
			String oldIdSerialNo = null != investor.getIdSerialNo() ? investor.getIdSerialNo() : "";
			;
			if (!idSerialNo.equals(oldIdSerialNo)) {
				invUpdate.setOldIdSerialNo(oldIdSerialNo);
				invUpdate.setNewIdSerialNo(idSerialNo);
			}

			String fatherName = spin.getAsString("BABA_ADI");
			String oldFatherName = null != investor.getFatherName() ? investor.getFatherName() : "";
			if (!fatherName.equals(oldFatherName)) {
				invUpdate.setOldFatherName(oldFatherName);
				invUpdate.setNewFatherName(fatherName);
			}

			String motherName = spin.getAsString("ANNE_ADI");
			String oldMotherName = null != investor.getMotherName() ? investor.getMotherName() : "";
			if (!motherName.equals(oldMotherName)) {
				invUpdate.setOldMotherName(oldMotherName);
				invUpdate.setNewMotherName(motherName);
			}

			String oldBirthDate = null != investor.getBirthDate() ? investor.getBirthDate() : "";
			if (!birthDate.equals(oldBirthDate)) {
				invUpdate.setOldBirthDate(oldBirthDate);
				invUpdate.setNewBirthDate(birthDate);
			}

			String birthPlace = spin.getAsString("DOGUM_YERI");
			String oldBirthPlace = null != investor.getBirthPlace() ? investor.getBirthPlace() : "";
			if (!birthPlace.equals(oldBirthPlace)) {
				invUpdate.setOldBirthPlace(oldBirthPlace);
				invUpdate.setNewBirthPlace(birthPlace);
			}

			String gender = spin.getAsString("CINSIYET");
			String oldGender = null != investor.getGender() ? investor.getGender() : "";
			if (!gender.equals(oldGender)) {
				invUpdate.setOldGender(oldGender);
				invUpdate.setNewGender(gender);
			}

			String countryCode = spin.getAsStringNotFound("ULKE_KODU");
			String oldCountryCode = investor.getCountry() != null ? investor.getCountry().getCountryCode() : "";
			if (!countryCode.equals(oldCountryCode)) {
				invUpdate.setOldCountry(investor.getCountry());
				if ("".equals(countryCode)) {
					invUpdate.setNewCountry(null);
				}
				else {
					Country country = AccountUtil.getCountry(countryCode);
					invUpdate.setNewCountry(country);
				}
				countryChanged = true;
			}

			String invStat = spin.getAsString("SICIL_DURUMU");
			if (!invStat.equals(investor.getInvStat())) {
				invUpdate.setOldInvStat(investor.getInvStat());
				invUpdate.setNewInvStat(invStat);
			}
			SP spHasGDR = new SP();
			spHasGDR.setServiceName(MksServiceEnum.SERVICE_HK56_HAS_GROSS_DIVIDEND_REQUEST);
			spHasGDR.put("REG_NO_OID", investor.getObjid());
			spHasGDR = ServiceExecuter.execute(spHasGDR);
			if (spHasGDR.get("EXISTS").toBoolean()) {
				if ((vergiNoDegisti && StringUtils.isEmpty(taxNo)) || (vergiDairesiDegisti && StringUtils.isEmpty(taxDept)) || (unvaniDegisti && StringUtils.isEmpty(title))
						|| (countryChanged && StringUtils.isEmpty(countryCode))) {
					throw new KSPException(TM816_errorCode);
				}
			}

			if (taxPayerTypeDegisti
					|| vergiNoDegisti
					|| unvaniDegisti
					|| kimlikTipiDegisti
					|| uyrukDegisti) {

				if (spHasGDR.get("EXISTS").toBoolean()) {

					if ((investor.getGercekTuzel().equals("R") || investor.getGercekTuzel().equals("O")) && !taxPayerTypeDegisti && !vergiNoDegisti
							&& !unvaniDegisti) {
						throw new KSPException(TM473_errorCode,
								"Kimlik tipi/uyruk güncellendiyse 'BRÜT TEMETTÜ TALEP LİSTESİNDE' sicile bağlı hesaplardan herhangi birine ait 'GR' veya 'ON' durumunda kayıt olmamalıdır");
					}
				}
			}

			if (UYRUK_YABANCI.equals(foreignFlag) && KIMLIK_GERCEK.equals(identityType) && null != mernis) {
				Investor inv = AccountUtil.getInvestorForeignReal(firstName, lastName, birthDate, "", mernis.toString());
				if (null != inv && !inv.getObjid().equals(investor.getObjid()) && mernis.toString().equals(inv.getMernis().toString())) {
					throw new KSPException(Y022_errorCode,
							"INVESTORS listesinde yabancı gerçek için aynı 'adı, soyadı, d. tarihi, d. yeri, baba adı, ana adı, ülke' bilgisine sahip başka bir sicil olmamalıdır");
				}
			}

			if (UYRUK_YABANCI.equals(foreignFlag) && KIMLIK_GERCEK.equals(identityType) && null == mernis) {
				Investor inv = AccountUtil.getInvestorForeignReal(firstName, lastName, fatherName, motherName, countryCode, birthPlace, birthDate,
						gender, "");
				if (null != inv && !inv.getObjid().equals(investor.getObjid())) {
					throw new KSPException(Y226_errorCode,
							"INVESTORS listesinde yabancı gerçek için aynı 'adı, soyadı, d. tarihi, d. yeri, baba adı, ana adı, ülke' bilgisine sahip başka bir sicil olmamalıdır");
				}
			}

			if (UYRUK_YABANCI.equals(foreignFlag) && KIMLIK_GERCEK.equals(identityType)) {
				if (StringUtils.isEmpty(investor.getTaxNo()) && (investor.getMernis() == null || investor.getMernis().toString().equals(""))) {
					if (StringUtils.isNotEmpty(taxNo) && mernis != null && StringUtils.isNotEmpty(mernis.toString()))
						throw new KSPException(TH508_errorCode, "Vergi No ve Kimlik No alanlarından yalnızca biri girilebilir.");
				}
			}

			String mkFlag = spin.getAsString("MK_FLAG");
			if (!mkFlag.equals(investor.getMkFlag())) {
				invUpdate.setOldMkFlag(investor.getMkFlag());
				invUpdate.setNewMkFlag(mkFlag);
			}

			if (UYRUK_YERLI.equals(foreignFlag) && KIMLIK_TUZEL.equals(identityType)) {
				String newMersis = spin.getAsString("NEW_MERSIS");
				if (!newMersis.equals(investor.getMersis())) {
					invUpdate.setOldMersis(investor.getMersis());
					invUpdate.setNewMersis(newMersis);
				}

				String newMersisTitle = spin.getAsString("NEW_MERSIS_TITLE");
				if (!newMersisTitle.equals(investor.getMersisTitle())) {
					invUpdate.setOldMersisTitle(investor.getMersisTitle());
					invUpdate.setNewMersisTitle(newMersisTitle);
				}
			}

			invUpdate.setNotificationFlag(bildirimYapilmasin);
			invUpdate.setMbrUserOid(mbrUserOid);
			invUpdate.setOpStat(DEGISIKLIK_GIRIS);
			invUpdate.setInvestor(investor);
			session.save(invUpdate);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * ACCOUNT_CONFIRM_INVESTOR_MKK_UPDATE
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi input : REG_NO
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CONFIRM_INVESTOR_MKK_UPDATE)
	public SP confirmInvestorMkkUpdate(SP spin) throws KSPException {
		Session session = null;
		InvestorMkkUpdate invMkkUpdate = null;
		Country newCountry = null;
		String countryCode = "";
		boolean isFirstNameChanged = false;
		boolean isLastNameChanged = false;
		boolean isCountryChanged = false;
		boolean investorChanged = false;
		String oldFirstName = "", oldLastName = "", oldMotherName = "", oldFatherName = "", oldTaxNo = "", oldBirthDate = "", oldTitle = "", oldMernis = "";
		try {

			SP spNotif = new SP();

			String msgOID = spin.getAsString("MESSAGE_OID");
			String msgID = spin.getAsString("MESSAGE_ID");
			String sendMember = spin.getAsString("SENDER_MEMBER");
			String sendRef = spin.getAsString("SENDER_REFERENCE");
			String regNo = spin.getAsString("REG_NO");

			session = HibernateUtil.getSession();
			invMkkUpdate = AccountUtil.getInvestorMkkUpdate(regNo, DEGISIKLIK_GIRIS);
			if (null == invMkkUpdate) {
				throw new KSPException(Y228_errorCode, "Sicil Birleştirme logunda onaylanacak kaydın durum kodu GR olmalıdır.");
			}

			boolean bildirimYapilmasin = invMkkUpdate.getNotificationFlag().equals("0") ? false : true;

			String entMbrUserOid = invMkkUpdate.getMbrUserOid();

			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spin.getAsString("SENDER"));
			SP spOut = ServiceExecuter.execute(spService);
			String appMbrUserOid = spOut.getAsString("USER_OID");

			if ((spin.existsKey("UNVAN") && spin.getAsString("UNVAN").indexOf("&") > -1)
					|| (spin.existsKey("ADI") && spin.getAsString("ADI").indexOf("&") > -1) ||
					(spin.existsKey("SOYADI") && spin.getAsString("SOYADI").indexOf("&") > -1)) {
				throw new KSPException(TM559_errorCode, "Ad, soyad, unvan bilgisi & karekteri içermemelidir");
			}

			Query<Investor> query = session.createQuery("select inv from Investor as inv where inv.registryNo = :criRegisterNumber ");
			query.setParameter("criRegisterNumber", Integer.parseInt(regNo));
			List<Investor> list = query.list();
			Investor investor = null;
			if (list.size() > 0)
				investor = list.get(0);
			// Investor investor = AccountUtil.getInvestorByRegNo(regNo);
			if (null == investor)
				throw new KSPException(Y123_errorCode, "Sicil Numarası yatırımcı listesinde tanımlı olmalıdır");
			/*
			 * if (PASSIVE.equals(investor.getInvStat())) throw new KSPException(Y124_errorCode, "Sicil Numarasının Statusu -P- Pasif- olmamalıdır.");
			 */
			InvLogOperation logOp = AccountUtil.getInvLogOperation(AccountConstants.INV_LOG_OP_TH58);

			String invIdentityType = spin.getAsString("KIMLIK_TIPI");
			String invForeignFlag = spin.getAsString("UYRUK");
			String newInvForeignFlag = null;
			if (spin.existsAndNotEmpty("NEW_UYRUK")) {
				newInvForeignFlag = spin.getAsString("NEW_UYRUK");
			}
			BigDecimal mernis = invMkkUpdate.getNewMernis();
			if (null != mernis || null != invMkkUpdate.getOldMernis()) {
				if (null != mernis) {
					// Y230 hata kontrolü
					Person person = null;
					ForeignPerson foreignPerson = null;
					BluePerson bluePerson = null;
					String tempForeingFlag = invForeignFlag;
					if (newInvForeignFlag != null)
						tempForeingFlag = newInvForeignFlag;

					boolean isPersonDataEmpty = false;
					
					String birthDate = null;

					if (StringUtils.isNotBlank(invMkkUpdate.getNewBirthDate())) {
					    birthDate = invMkkUpdate.getNewBirthDate();
					} else if (StringUtils.isNotBlank(invMkkUpdate.getOldBirthDate())) {
					    birthDate = invMkkUpdate.getOldBirthDate();
					} else
						birthDate = spin.getAsString("BIRTH_DATE");

					
					if (UYRUK_YERLI.equals(tempForeingFlag) && KIMLIK_GERCEK.equals(invIdentityType)) {
						
						person = MernisUtil.getMernisPerson(mernis, birthDate, sendMember, msgOID);
						
						if (person != null && (StringUtils.isEmpty(person.getFirstName()) || StringUtils.isEmpty(person.getLastName()))) {
								isPersonDataEmpty = true;
								MkkLogger.log(MkkLevel.INFO, person.getMernis() + " Kullanıcısının ad yada soyad alanı boş gelmektedir.");
						}
					}
					else if (UYRUK_YABANCI.equals(tempForeingFlag) && KIMLIK_GERCEK.equals(invIdentityType)) {
						String mkFlag = spin.existsAndNotEmpty("MK_FLAG") ? spin.getAsString("MK_FLAG") : investor.getMkFlag();
						if (StringUtils.equals(mkFlag, "1"))
							person = MernisUtil.getBlueMernisPerson(mernis, birthDate, sendMember, msgOID);
						else
							person = MernisUtil.getForeignMernisPerson(mernis, birthDate, sendMember, msgOID);

						if (person instanceof ForeignPerson) {
							foreignPerson = (ForeignPerson) person;
							newCountry = new CountryModel().findByMernisCountryNo(String.valueOf(foreignPerson.getNationalityCode()));
							if (newCountry == null) {
								throw new KSPException(TH991_errorCode, "Mernisten gelen ülke bilgisi sistemde tanımlı değildir.");
							}
							countryCode = newCountry.getCountryCode();
							String oldCountry = investor.getCountry() != null ? investor.getCountry().getCountryCode() : "";
							if (!newCountry.getCountryCode().equals(oldCountry)) {
								InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_COUNTRY);
								AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, oldCountry, newCountry.getCountryCode(),
										logOp);
								spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_COUNTRY, oldCountry, newCountry.getCountryCode());
								investor.setCountry(newCountry);
								investorChanged = true;
								isCountryChanged = true;
							}
						}
						else if (person instanceof BluePerson) {
							bluePerson = (BluePerson) person;
							newCountry = new CountryModel().findByMernisCountryNo(String.valueOf(bluePerson.getNationalityCode()));
							if (newCountry == null) {
								throw new KSPException(TH991_errorCode, "Mernisten gelen ülke bilgisi sistemde tanımlı değildir.");
							}
							countryCode = newCountry.getCountryCode();
							String oldCountry = investor.getCountry() != null ? investor.getCountry().getCountryCode() : "";
							if (!newCountry.getCountryCode().equals(oldCountry)) {
								InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_COUNTRY);
								AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, oldCountry, newCountry.getCountryCode(), logOp);
								spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_COUNTRY, oldCountry, newCountry.getCountryCode());
								investor.setCountry(newCountry);
								;
								investorChanged = true;
								isCountryChanged = true;
							}
						}
					}
					
					if(!isPersonDataEmpty) {
					
						Investor inv = AccountUtil.getInvestorByMernis(mernis);
						if (null != inv && !inv.getObjid().equals(investor.getObjid())) { // 5.a.iv
							throw new KSPException(Y166_errorCode, "Sistemde aynı mernis numarasına ait kayıt var");
						}
	
						if (person.getNufKayitIl() != investor.getNufKayitIl()) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_NUFUS_KAYIT_IL);
							City oldCity = AccountUtil.getCityByCode(investor.getNufKayitIl() + "");
							City newCity = AccountUtil.getCityByCode(person.getNufKayitIl() + "");
							String oldValue = null != oldCity ? oldCity.getCityDesc() : null;
							String newValue = null != newCity ? newCity.getCityDesc() : null;
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, oldValue, newValue, logOp);
							spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_NUFUS_KAYIT_IL, oldValue, newValue);
							investor.setNufKayitIl(person.getNufKayitIl());
							investorChanged = true;
						}
	
						if (UYRUK_YABANCI.equals(invForeignFlag) && KIMLIK_GERCEK.equals(invIdentityType)) {
							if (invMkkUpdate.getOldTaxNo() != null && invMkkUpdate.getOldTaxNo().length() == 10) {
								oldTaxNo = invMkkUpdate.getOldTaxNo();
								InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_OLD_TAX_NO);
								AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getOldTaxNo(),
										oldTaxNo, logOp);
								spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_OLD_TAX_NO, investor.getOldTaxNo(), oldTaxNo);
								investor.setOldTaxNo(oldTaxNo);
								investorChanged = true;
							}
						}
	
						String nufKayitIlce = "";
						try {
							nufKayitIlce = getCountyByCode(person.getNufKayitIlce()).getCountyDesc();
						}
						catch (Exception e) {
							nufKayitIlce = person.getNufKayitIlce();
						}
	
						if (AccountUtil.isValueChanged(investor.getNufKayitIlce(), nufKayitIlce)) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_NUFUS_KAYIT_ILCE);
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getNufKayitIlce(),
									nufKayitIlce, logOp);
							spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_NUFUS_KAYIT_ILCE, investor.getNufKayitIlce(),
									nufKayitIlce);
							investor.setNufKayitIlce(nufKayitIlce);
							investorChanged = true;
						}
	
						if (AccountUtil.isValueChanged(investor.getNufKayitMahKoy(), person.getNufKayitMahKoy())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_NUFUS_KAYIT_MAH_KOY);
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo,
									investor.getNufKayitMahKoy(), person.getNufKayitMahKoy(), logOp);
							spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_NUFUS_KAYIT_MAH_KOY, investor.getNufKayitMahKoy(),
									person.getNufKayitMahKoy());
							investor.setNufKayitMahKoy(person.getNufKayitMahKoy());
							investorChanged = true;
						}
	
						if (AccountUtil.isValueChanged(investor.getFamilyRowNo(), person.getFamilyRowNo())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_FAMILY_ROW_NO);
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getFamilyRowNo(),
									person.getFamilyRowNo(), logOp);
							spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_FAMILY_ROW_NO, investor.getFamilyRowNo(),
									person.getFamilyRowNo());
							investor.setFamilyRowNo(person.getFamilyRowNo());
							investorChanged = true;
						}
	
						if (AccountUtil.isValueChanged(investor.getRowNo(), person.getRowNo())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_ROW_NO);
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getRowNo(),
									person.getRowNo(), logOp);
							spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_ROW_NO, investor.getRowNo(), person.getRowNo());
							investor.setRowNo(person.getRowNo());
							investorChanged = true;
						}
	
						if (AccountUtil.isValueChanged(investor.getVolumeNo(), person.getVolumeNo())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_VOLUME_NO);
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getVolumeNo(),
									person.getVolumeNo(), logOp);
							spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_VOLUME_NO, investor.getVolumeNo(),
									person.getVolumeNo());
							investor.setVolumeNo(person.getVolumeNo());
							investorChanged = true;
						}
	
						if (AccountUtil.isValueChanged(investor.getFirstName(), person.getFirstName())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_FIRST_NAME);
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getFirstName(),
									person.getFirstName(), logOp);
							isFirstNameChanged = true;
							spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_FIRST_NAME, investor.getFirstName(),
									person.getFirstName());
							oldFirstName = investor.getFirstName();
							investor.setFirstName(person.getFirstName());
							investorChanged = true;
						}
	
						if (AccountUtil.isValueChanged(investor.getLastName(), person.getLastName())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_LAST_NAME);
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getLastName(),
									person.getLastName(), logOp);
							spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_LAST_NAME, investor.getLastName(),
									person.getLastName());
							isLastNameChanged = true;
							oldLastName = investor.getLastName();
							investor.setLastName(person.getLastName());
							investorChanged = true;
						}
	
						if (AccountUtil.isValueChanged(investor.getFatherName(), person.getFatherName())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_FATHER_NAME);
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getFatherName(),
									person.getFatherName(), logOp);
							spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_FATHER_NAME, investor.getFatherName(),
									person.getFatherName());
							oldFatherName = investor.getFatherName();
							investor.setFatherName(person.getFatherName());
							investorChanged = true;
						}
	
						if (AccountUtil.isValueChanged(investor.getMotherName(), person.getMotherName())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MOTHER_NAME);
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getMotherName(),
									person.getMotherName(), logOp);
							spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_MOTHER_NAME, investor.getMotherName(),
									person.getMotherName());
							oldMotherName = investor.getMotherName();
							investor.setMotherName(person.getMotherName());
							investorChanged = true;
						}
	
						if (AccountUtil.isValueChanged(investor.getBirthDate(), person.getBirthDate())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_BIRTH_DATE);
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getBirthDate(),
									person.getBirthDate(), logOp);
							spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_BIRTH_DATE, investor.getBirthDate(),
									person.getBirthDate());
							oldBirthDate = investor.getBirthDate();
							investor.setBirthDate(person.getBirthDate());
							investorChanged = true;
						}
	
						if (AccountUtil.isValueChanged(investor.getBirthPlace(), person.getBirthPlace())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_BIRTH_PLACE);
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getBirthPlace(),
									person.getBirthPlace(), logOp);
							spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_BIRTH_PLACE, investor.getBirthPlace(),
									person.getBirthPlace());
							investor.setBirthPlace(person.getBirthPlace());
							investorChanged = true;
						}
						if (AccountUtil.isValueChanged(investor.getBloodType(), person.getBloodType())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_BLOOD_TYPE);
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getBloodType(),
									person.getBloodType(), logOp);
							spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_BLOOD_TYPE, investor.getBloodType(),
									person.getBloodType());
							investor.setBloodType(person.getBloodType());
							investorChanged = true;
						}
						if (AccountUtil.isValueChanged(investor.getGender(), person.getGender())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_GENDER);
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getGender(),
									person.getGender(), logOp);
							spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_GENDER, investor.getGender(), person.getGender());
							investor.setGender(person.getGender());
							investorChanged = true;
						}
						if (AccountUtil.isValueChanged(investor.getMaritalStat(), person.getMaritalStat())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MARITAL_STATUS);
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getMaritalStat(),
									person.getMaritalStat(), logOp);
							spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_MARITAL_STATUS, investor.getMaritalStat(),
									person.getMaritalStat());
							investor.setMaritalStat(person.getMaritalStat());
							investorChanged = true;
						}
						if (AccountUtil.isValueChanged(investor.getReligion(), person.getReligion())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_RELIGION);
							AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getMaritalStat(),
									person.getReligion(), logOp);
							spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_RELIGION, investor.getMaritalStat(),
									person.getReligion());
							investor.setReligion(person.getReligion());
							investorChanged = true;
						}
					}
				}
				else {
					if (0 != investor.getNufKayitIl()) {
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_NUFUS_KAYIT_IL);
						City oldCity = AccountUtil.getCityByCode(investor.getNufKayitIl() + "");
						String oldValue = null != oldCity ? oldCity.getCityDesc() : null;
						AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, oldValue, null, logOp);
						spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_NUFUS_KAYIT_IL, oldValue, null);
						investor.setNufKayitIl(0);
						investorChanged = true;
					}
					if (null != investor.getNufKayitIlce()) {
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_NUFUS_KAYIT_ILCE);
						AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getNufKayitIlce(),
								null, logOp);
						spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_NUFUS_KAYIT_ILCE, investor.getNufKayitIlce(), null);
						investor.setNufKayitIlce(null);
						investorChanged = true;
					}

					if (null != investor.getNufKayitMahKoy()) {
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_NUFUS_KAYIT_MAH_KOY);
						AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo,
								investor.getNufKayitMahKoy(), null, logOp);
						spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_NUFUS_KAYIT_MAH_KOY, investor.getNufKayitMahKoy(),
								null);
						investor.setNufKayitMahKoy(null);
						investorChanged = true;
					}
					if (null != investor.getFamilyRowNo()) {
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_FAMILY_ROW_NO);
						AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getFamilyRowNo(),
								null, logOp);
						spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_FAMILY_ROW_NO, investor.getFamilyRowNo(), null);
						investor.setFamilyRowNo(null);
						investorChanged = true;
					}
					if (null != investor.getRowNo()) {
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_ROW_NO);
						AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getRowNo(), null,
								logOp);
						spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_ROW_NO, investor.getRowNo(), null);
						investor.setRowNo(null);
						investorChanged = true;
					}
					if (null != investor.getVolumeNo()) {
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_VOLUME_NO);
						AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getVolumeNo(),
								null, logOp);
						spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_VOLUME_NO, investor.getVolumeNo(), null);
						investor.setVolumeNo(null);
						investorChanged = true;
					}
				}
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MERNIS);
				oldMernis = null != invMkkUpdate.getOldMernis() ? invMkkUpdate.getOldMernis().toString() : null;
				String newMernis = null != mernis ? mernis.toString() : null;
				if (AccountUtil.isValueChanged(oldMernis, newMernis)) {
					AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, oldMernis, newMernis, logOp);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_MERNIS, oldMernis, newMernis);
				}
				investor.setMernis(mernis);
				investorChanged = true;
			}

			String taxNo = invMkkUpdate.getNewTaxNo();
			boolean vergiNoDegisti = false;
			if (null != taxNo || null != invMkkUpdate.getOldTaxNo()) {
				if (null != taxNo) {
					Investor inv = AccountUtil.getInvestorByTaxNo(taxNo, "");
					if (null != inv) {
						throw new KSPException(Y224_errorCode, "INVESTORS listesinde aynı vergi numarasına sahip başka bir sicil olmamalıdır");
					}
				}
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_TAX_NO);
				AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getTaxNo(), taxNo, logOp);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_TAX_NO, investor.getTaxNo(), taxNo);
				oldTaxNo = investor.getTaxNo();
				investor.setTaxNo(taxNo);
				investorChanged = true;
				vergiNoDegisti = true;
			}
			else
				oldTaxNo = investor.getTaxNo();

			String title = invMkkUpdate.getNewTitle();
			boolean unvaniDegisti = false;
			if (null != title || null != invMkkUpdate.getOldTitle()) {
				if (null != title) {
					Investor inv = AccountUtil.getInvestorByTitle(title, "");
					if (null != inv) {
						throw new KSPException(Y225_errorCode, "INVESTORS listesinde aynı vergi numarasına sahip başka bir sicil olmamalıdır");
					}
				}
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_TITLE);
				AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getTitle(), title, logOp);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_TITLE, investor.getTitle(), title);
				oldTitle = investor.getTitle();
				investor.setTitle(title);
				investorChanged = true;
				unvaniDegisti = true;
			}
			else
				oldTitle = investor.getTitle();

			// kimlik tipi
			String identityType = invMkkUpdate.getNewIdentityType();
			boolean kimlikTipiDegisti = false;
			if (null != identityType || null != invMkkUpdate.getOldIdentityType()) {
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_GERCEK_TUZEL);
				AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getGercekTuzel(),
						identityType, logOp);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_GERCEK_TUZEL, investor.getGercekTuzel(), identityType);
				investor.setGercekTuzel(identityType);
				investorChanged = true;
				kimlikTipiDegisti = true;
			}

			// uyruk
			String foreignFlag = invMkkUpdate.getNewForeignFlg();
			boolean uyrukDegisti = false;
			if (null != foreignFlag || null != invMkkUpdate.getOldForeignFlg()) {
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_FOREIGN_FLAG);
				AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getForeignFlg(),
						foreignFlag, logOp);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_FOREIGN_FLAG, investor.getForeignFlg(), foreignFlag);
				investor.setForeignFlg(foreignFlag);
				investorChanged = true;
				uyrukDegisti = true;
			}

			// mükellef türü
			String taxpayerType = invMkkUpdate.getNewTaxpayerType();
			boolean taxPayerTypeDegisti = false;
			if (null != taxpayerType || null != invMkkUpdate.getOldTaxpayerType()) {
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_TAX_PAYER_TYPE);
				AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getTaxpayerType(),
						taxpayerType, logOp);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_TAX_PAYER_TYPE, investor.getTaxpayerType(), taxpayerType);
				investor.setTaxpayerType(taxpayerType);
				investorChanged = true;
				taxPayerTypeDegisti = true;
			}

			Sector sector = invMkkUpdate.getNewSector();
			if (null != sector || null != invMkkUpdate.getOldSector()) {
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_SECTOR);
				String oldValue = null != investor.getSector() ? investor.getSector().getSectorDesc() : null;
				String newValue = null != sector ? sector.getSectorDesc() : null;
				AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, oldValue, newValue, logOp);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_SECTOR, oldValue, newValue);
				investor.setSector(sector);
				investorChanged = true;
			}

			SubSector subSector = invMkkUpdate.getNewSubSector();
			if (null != subSector || null != invMkkUpdate.getOldSubSector()) {
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_SUB_SECTOR);
				String oldValue = null != investor.getSubSector() ? investor.getSubSector().getSubSectorDesc() : null;
				String newValue = null != subSector ? subSector.getSubSectorDesc() : null;
				AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, oldValue, newValue, logOp);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_SUB_SECTOR, oldValue, newValue);
				investor.setSubSector(subSector);
				investorChanged = true;
			}

			String swift = invMkkUpdate.getNewLei();
			if (null != swift || null != invMkkUpdate.getOldLei()) {
				AccountUtil.checkUniqueLei(swift, "", "", regNo);
				AccountUtil.validateLei(swift);
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_SWIFT);
				AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getLei(), swift, logOp);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_SWIFT, investor.getLei(), swift);
				investor.setLei(swift);
				investorChanged = true;
			}

			boolean vergiDairesiDegisti = false;
			String taxDept = invMkkUpdate.getNewTaxDept();
			;
			if (null != taxDept || null != invMkkUpdate.getOldTaxDept()) {
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_TAX_DEPT);
				AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getTaxDept(), taxDept,
						logOp);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_TAX_DEPT, investor.getTaxDept(), taxDept);
				investor.setTaxDept(taxDept);
				investorChanged = true;
				vergiDairesiDegisti = true;
			}

			String firstName = invMkkUpdate.getNewFirstName();
			if (null != firstName || null != invMkkUpdate.getOldFirstName()) {
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_FIRST_NAME);
				AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getFirstName(), firstName,
						logOp);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_FIRST_NAME, investor.getFirstName(), firstName);
				isFirstNameChanged = true;
				oldFirstName = investor.getFirstName();
				investor.setFirstName(firstName);
				investorChanged = true;
			}
			else if (StringUtils.isEmpty(oldFirstName))
				oldFirstName = investor.getFirstName();

			String lastName = invMkkUpdate.getNewLastName();

			if (null != lastName || null != invMkkUpdate.getOldLastName()) {
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_LAST_NAME);
				AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getLastName(), lastName,
						logOp);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_LAST_NAME, investor.getLastName(), lastName);
				isLastNameChanged = true;
				oldLastName = investor.getLastName();
				investor.setLastName(lastName);
				investorChanged = true;
			}
			else if (StringUtils.isEmpty(oldLastName))
				oldLastName = investor.getLastName();

			String idSerialNo = invMkkUpdate.getNewIdSerialNo();
			if (null != idSerialNo || null != invMkkUpdate.getOldIdSerialNo()) {
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_ID_SERIAL_NO);
				AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getIdSerialNo(),
						idSerialNo, logOp);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_ID_SERIAL_NO, investor.getIdSerialNo(), idSerialNo);
				investor.setIdSerialNo(idSerialNo);
				investorChanged = true;
			}

			String fatherName = invMkkUpdate.getNewFatherName();
			if (null != fatherName || null != invMkkUpdate.getOldFatherName()) {
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_FATHER_NAME);
				AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getFatherName(),
						fatherName, logOp);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_FATHER_NAME, investor.getFatherName(), fatherName);
				oldFatherName = investor.getFatherName();
				investor.setFatherName(fatherName);
				investorChanged = true;
			}
			else if (StringUtils.isEmpty(oldFatherName))
				oldFatherName = investor.getFatherName();

			String motherName = invMkkUpdate.getNewMotherName();
			if (null != motherName || null != invMkkUpdate.getOldMotherName()) {
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MOTHER_NAME);
				AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getMotherName(),
						motherName, logOp);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_MOTHER_NAME, investor.getMotherName(), motherName);
				oldMotherName = investor.getMotherName();
				investor.setMotherName(motherName);
				investorChanged = true;
			}
			else if (StringUtils.isEmpty(oldMotherName))
				oldMotherName = investor.getMotherName();

			String birthDate = invMkkUpdate.getNewBirthDate();
			if (null != birthDate || null != invMkkUpdate.getOldBirthDate()) {
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_BIRTH_DATE);
				AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getBirthDate(), birthDate,
						logOp);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_BIRTH_DATE, investor.getBirthDate(), birthDate);
				oldBirthDate = investor.getBirthDate();
				investor.setBirthDate(birthDate);
				investorChanged = true;
			}
			else if (StringUtils.isEmpty(oldBirthDate))
				oldBirthDate = investor.getBirthDate();

			String birthPlace = invMkkUpdate.getNewBirthPlace();
			if (null != birthPlace || null != invMkkUpdate.getOldBirthPlace()) {
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_BIRTH_PLACE);
				AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getBirthPlace(),
						birthPlace, logOp);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_BIRTH_PLACE, investor.getBirthPlace(), birthPlace);
				investor.setBirthPlace(birthPlace);
				investorChanged = true;
			}

			String gender = invMkkUpdate.getNewGender();
			if (null != gender || null != invMkkUpdate.getOldGender()) {
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_GENDER);
				AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getGender(), gender,
						logOp);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_GENDER, investor.getGender(), gender);
				investor.setGender(gender);
				investorChanged = true;
			}

			Country country = invMkkUpdate.getNewCountry();
			if (null != country || null != invMkkUpdate.getOldCountry()) {
				String oldValue = null != investor.getCountry() ? investor.getCountry().getCountryDesc() : null;
				String newValue = null != country ? country.getCountryDesc() : null;
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_COUNTRY);
				AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, oldValue, newValue, logOp);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_COUNTRY, oldValue, newValue);
				investor.setCountry(country);
				investorChanged = true;
				isCountryChanged = true;
				countryCode = null != country ? country.getCountryCode() : "";
			}

			String invStat = invMkkUpdate.getNewInvStat();
			if (null != invStat || null != invMkkUpdate.getOldInvStat()) {
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_INV_STAT);
				AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getInvStat(), invStat,
						logOp);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_INV_STAT, investor.getInvStat(), invStat);
				investor.setInvStat(invStat);
				investorChanged = true;
			}

			String mkFlag = invMkkUpdate.getNewMkFlag();
			if (null != mkFlag || null != invMkkUpdate.getOldMkFlag()) {
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MK_FLAG);
				AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getMkFlag(), mkFlag,
						logOp);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_MK_FLAG, investor.getMkFlag(), mkFlag);
				investor.setMkFlag(mkFlag);
				investorChanged = true;
			}

			String newMersis = invMkkUpdate.getNewMersis();
			if (null != newMersis || null != invMkkUpdate.getOldMersis()) {
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MERSIS);
				AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getMersis(), newMersis, logOp);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_MERSIS, investor.getMersis(), newMersis);
				investor.setMersis(newMersis);
				investorChanged = true;
			}

			String newMersisTitle = invMkkUpdate.getNewMersisTitle();
			if (null != newMersisTitle || null != invMkkUpdate.getOldMersisTitle()) {
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MERSIS_TITLE);
				AccountUtil.createInvLog(msgOID, entMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getMersisTitle(), newMersisTitle, logOp);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_MERSIS_TITLE, investor.getMersisTitle(), newMersisTitle);
				investor.setMersisTitle(newMersisTitle);
				investorChanged = true;
			}

			SP exchangeSP = new SP();
			exchangeSP.putAll(spin);
			AccountUtil.call_SERVICE_EXCHANGEBAN_UPDATE_REGISTRY_NO_OID(investor.getObjid(), investor.getRegistryNo(), oldFirstName, oldLastName,
					investor.getMernis() == null ? "" : investor.getMernis().toString(), oldFatherName, oldMotherName,
					oldBirthDate, oldTitle,
					oldTaxNo, investor.getObjid(), investor.getRegistryNo(), investor.getFirstName(), investor.getLastName(),
					investor.getMernis() == null ? "" : investor.getMernis().toString(), investor.getFatherName(), investor.getMotherName(), investor.getBirthDate(),
					investor.getTitle(), investor.getTaxNo(), "", exchangeSP, "");

			SP spHasGDR = new SP();
			spHasGDR.setServiceName(MksServiceEnum.SERVICE_HK56_HAS_GROSS_DIVIDEND_REQUEST);
			spHasGDR.put("REG_NO_OID", investor.getObjid());
			spHasGDR = ServiceExecuter.execute(spHasGDR);
			if (spHasGDR.get("EXISTS").toBoolean()) {
				if ((vergiNoDegisti && StringUtils.isEmpty(taxNo)) || (vergiDairesiDegisti && StringUtils.isEmpty(taxDept)) || (unvaniDegisti && StringUtils.isEmpty(title))
						|| (isCountryChanged && StringUtils.isEmpty(countryCode))) {
					throw new KSPException(TM816_errorCode);
				}
			}
			if (taxPayerTypeDegisti
					|| vergiNoDegisti
					|| unvaniDegisti
					|| kimlikTipiDegisti
					|| uyrukDegisti) {

				if (spHasGDR.get("EXISTS").toBoolean()) {
					if ((investor.getGercekTuzel().equals("R") || investor.getGercekTuzel().equals("O")) && !taxPayerTypeDegisti && !vergiNoDegisti
							&& !unvaniDegisti) {
						throw new KSPException(TM473_errorCode,
								"Kimlik tipi/uyruk güncellendiyse 'BRÜT TEMETTÜ TALEP LİSTESİNDE' sicile bağlı hesaplardan herhangi birine ait 'GR' veya 'ON' durumunda kayıt olmamalıdır");
					}
				}
			}

			if (UYRUK_YABANCI.equals(foreignFlag) && KIMLIK_GERCEK.equals(identityType) && null != mernis) {
				Investor inv = AccountUtil.getInvestorForeignReal(firstName, lastName, birthDate, "", mernis.toString());
				if (null != inv && !inv.getObjid().equals(investor.getObjid()) && mernis.equals(inv.getMernis())) {
					throw new KSPException(Y022_errorCode,
							"INVESTORS listesinde yabancı gerçek için aynı 'adı, soyadı, d. tarihi, d. yeri, baba adı, ana adı, ülke' bilgisine sahip başka bir sicil olmamalıdır");
				}
			}

			if (UYRUK_YABANCI.equals(foreignFlag) && KIMLIK_GERCEK.equals(identityType) && null == mernis) {
				Investor inv = AccountUtil.getInvestorForeignReal(firstName, lastName, fatherName, motherName, country.getCountryCode(), birthPlace,
						birthDate, gender, "");
				if (null != inv && !inv.getObjid().equals(investor.getObjid())) {
					throw new KSPException(Y226_errorCode,
							"INVESTORS listesinde yabancı gerçek için aynı 'adı, soyadı, d. tarihi, d. yeri, baba adı, ana adı, ülke' bilgisine sahip başka bir sicil olmamalıdır");
				}
			}

			if (isFirstNameChanged || isLastNameChanged || unvaniDegisti) {
				AccountUtil.updateTitleForAllAccounts(investor, investor.getFirstName(), investor.getLastName(), investor.getTitle());
			}

			if (vergiNoDegisti || vergiDairesiDegisti || unvaniDegisti) {
				AccountUtil.changeTaxInformationOnSecGrossDivident(investor, spin);
			}

			invMkkUpdate.setMbrUserOid(appMbrUserOid);
			invMkkUpdate.setOpStat(SICIL_BIRLESTIRME_ONAY);
			session.update(investor);
			session.update(invMkkUpdate);
			session.flush();

			if (investorChanged) {
				TH40.vobInvestorUpdateNotification(investor, AccountConstants.VOB_INVESTOR_UPDATE, msgOID, sendRef, sendMember);
			}

			if (spNotif.getSize("UPDATE_LIST") > 0)
				AccountUtil.sendNotifInvestorUpdatedFields(spNotif, investor, AccountConstants.PROCESS_TH58, msgID, msgOID, sendRef, sendMember,
						bildirimYapilmasin);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * İlçe kodu aracılığıyla ilçeyi bulur.
	 * 
	 * @param countyCode şehir kodu
	 * @return ilçe nesnesi
	 * @throws KSPException
	 */
	private static County getCountyByCode(String countyCode) throws KSPException {
		County county = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select c from County c where c.countyCode=:countyCode");
			query.setParameter("countyCode", countyCode);
			query.setMaxResults(1);
			ListIterator iterator = query.list().listIterator();

			if (iterator.hasNext()) {
				county = (County) iterator.next();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
		return county;

	}

	/**
	 * ACCOUNT_CANCEL_INVESTOR_MKK_UPDATE
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi input : REG_NO
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CANCEL_INVESTOR_MKK_UPDATE)
	public SP cancelInvestorMkkUpdate(SP spin) throws KSPException {
		Session session = null;
		InvestorMkkUpdate invMkkUpdate = null;
		try {
			String regNo = spin.getAsString("REG_NO");
			session = HibernateUtil.getSession();
			invMkkUpdate = AccountUtil.getInvestorMkkUpdate(regNo, DEGISIKLIK_GIRIS);

			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spin.getAsString("SENDER"));
			SP spOut = ServiceExecuter.execute(spService);
			String mbrUserOid = spOut.getAsString("USER_OID");

			invMkkUpdate.setMbrUserOid(mbrUserOid);
			invMkkUpdate.setOpStat(DEGISIKLIK_IPTAL);
			session.update(invMkkUpdate);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * ACCOUNT_GET_INVESTOR_MKK_UPDATE MKK Sicil değişiklik isteği kaydını dönderir.
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi input : REG_NO
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_INVESTOR_MKK_UPDATE)
	public SP getInvestorMkkUpdate(SP spin) throws KSPException {
		Session session = null;
		SP sp = new SP();
		boolean exists = false;
		try {
			String regNo = spin.existsKey("REG_NO") ? spin.getAsString("REG_NO") : "";
			session = HibernateUtil.getSession();
			String sql = "from InvestorMkkUpdate imu where imu.opStat = :opStat ";
			if (!"".equals(regNo)) {
				sql += "and imu.investor.registryNo = :regNo ";
			}

			Query<InvestorMkkUpdate> query = session.createQuery(sql);
			query.setParameter("opStat", DEGISIKLIK_GIRIS);
			if (!"".equals(regNo)) {
				query.setParameter("regNo", Integer.parseInt(regNo));
			}

			List<InvestorMkkUpdate> list = query.list();
			InvestorMkkUpdate inv = null;
			if (list.size() > 0) {
				exists = true;
			}

			String emptyPattern = "-- silindi --";
			for (int i = 0; i < list.size(); i++) {
				inv = (InvestorMkkUpdate) list.get(i);
				sp.put("TABLE", i, "REG_NO", inv.getInvestor().getRegistryNo());
				sp.put("TABLE", i, "MERNIS", inv.getInvestor().getMernis());
				String newValue = null != inv.getNewMernis() ? inv.getNewMernis().toString() : (null == inv.getOldMernis() ? "" : emptyPattern);
				sp.put("TABLE", i, "NEW_MERNIS", newValue);
				sp.put("TABLE", i, "UNVAN", inv.getInvestor().getTitle());
				newValue = null != inv.getNewTitle() ? inv.getNewTitle() : (null == inv.getOldTitle() ? "" : emptyPattern);
				sp.put("TABLE", i, "NEW_UNVAN", newValue);
				sp.put("TABLE", i, "KIMLIK_TIPI", inv.getInvestor().getGercekTuzel());
				newValue = null != inv.getNewIdentityType() ? inv.getNewIdentityType() : (null == inv.getOldIdentityType() ? "" : emptyPattern);
				sp.put("TABLE", i, "NEW_KIMLIK_TIPI", newValue);
				sp.put("TABLE", i, "VERGI_NO", inv.getInvestor().getTaxNo());
				newValue = null != inv.getNewTaxNo() ? inv.getNewTaxNo() : (null == inv.getOldTaxNo() ? "" : emptyPattern);
				sp.put("TABLE", i, "NEW_VERGI_NO", newValue);
				sp.put("TABLE", i, "MUKELLEF_TURU", inv.getInvestor().getTaxpayerType());
				newValue = null != inv.getNewTaxpayerType() ? inv.getNewTaxpayerType() : (null == inv.getOldTaxpayerType() ? "" : emptyPattern);
				if (!"".equals(newValue) && !emptyPattern.equals(newValue)) {
					if (TAM_MUKELLEF.equals(newValue))
						newValue = "Tam Mükellef";
					else if (DAR_MUKELLEF.equals(newValue))
						newValue = "Dar Mükellef";
				}
				sp.put("TABLE", i, "NEW_MUKELLEF_TURU", newValue);
				sp.put("TABLE", i, "UYRUK", inv.getInvestor().getForeignFlg());
				newValue = null != inv.getNewForeignFlg() ? inv.getNewForeignFlg() : (null == inv.getOldForeignFlg() ? "" : emptyPattern);
				sp.put("TABLE", i, "NEW_UYRUK", newValue);
				sp.put("TABLE", i, "SEKTOR_KODU", null != inv.getInvestor().getSector() ? inv.getInvestor().getSector().getSectorCode() : "");
				newValue = null != inv.getNewSector() ? inv.getNewSector().getSectorDesc() : (null == inv.getOldSector() ? "" : emptyPattern);
				sp.put("TABLE", i, "NEW_SEKTOR_KODU", newValue);
				sp.put("TABLE", i, "ALT_SEKTOR_KODU", null != inv.getInvestor().getSubSector() ? inv.getInvestor().getSubSector().getSubSectorDesc() + "" : "");
				newValue = null != inv.getNewSubSector() ? inv.getNewSubSector().getSubSectorDesc() : (null == inv.getOldSubSector() ? "" : emptyPattern);
				sp.put("TABLE", i, "NEW_ALT_SEKTOR_KODU", newValue);
				sp.put("TABLE", i, "SWIFT", inv.getInvestor().getLei());
				newValue = null != inv.getNewLei() ? inv.getNewLei() : (null == inv.getOldLei() ? "" : emptyPattern);
				sp.put("TABLE", i, "NEW_SWIFT", newValue);
				sp.put("TABLE", i, "VERGI_DAIRESI", inv.getInvestor().getTaxDept());
				newValue = null != inv.getNewTaxDept() ? inv.getNewTaxDept() : (null == inv.getOldTaxDept() ? "" : emptyPattern);
				sp.put("TABLE", i, "NEW_VERGI_DAIRESI", newValue);
				sp.put("TABLE", i, "ADI", inv.getInvestor().getFirstName());
				newValue = null != inv.getNewFirstName() ? inv.getNewFirstName() : (null == inv.getOldFirstName() ? "" : emptyPattern);
				sp.put("TABLE", i, "NEW_ADI", newValue);
				sp.put("TABLE", i, "SOYADI", inv.getInvestor().getLastName());
				newValue = null != inv.getNewLastName() ? inv.getNewLastName() : (null == inv.getOldLastName() ? "" : emptyPattern);
				sp.put("TABLE", i, "NEW_SOYADI", newValue);
				sp.put("TABLE", i, "KIMLIK_SERI_NO", inv.getInvestor().getIdSerialNo());
				newValue = null != inv.getNewIdSerialNo() ? inv.getNewIdSerialNo() : (null == inv.getOldIdSerialNo() ? "" : emptyPattern);
				sp.put("TABLE", i, "NEW_KIMLIK_SERI_NO", newValue);
				sp.put("TABLE", i, "BABA_ADI", inv.getInvestor().getFatherName());
				newValue = null != inv.getNewFatherName() ? inv.getNewFatherName() : (null == inv.getOldFatherName() ? "" : emptyPattern);
				sp.put("TABLE", i, "NEW_BABA_ADI", newValue);
				sp.put("TABLE", i, "ANNE_ADI", inv.getInvestor().getMotherName());
				newValue = null != inv.getNewMotherName() ? inv.getNewMotherName() : (null == inv.getOldMotherName() ? "" : emptyPattern);
				sp.put("TABLE", i, "NEW_ANNE_ADI", newValue);
				sp.put("TABLE", i, "DOGUM_TARIHI", inv.getInvestor().getBirthDate());
				newValue = null != inv.getNewBirthDate() ? inv.getNewBirthDate() : (null == inv.getOldBirthDate() ? "" : emptyPattern);
				if (!"".equals(newValue) && !emptyPattern.equals(newValue)) {
					MKKDateTime dt = new MKKDateTime(newValue);
					newValue = dt.toDateString(".");
				}
				sp.put("TABLE", i, "NEW_DOGUM_TARIHI", newValue);
				sp.put("TABLE", i, "DOGUM_YERI", inv.getInvestor().getBirthPlace());
				newValue = null != inv.getNewBirthPlace() ? inv.getNewBirthPlace() : (null == inv.getOldBirthPlace() ? "" : emptyPattern);
				sp.put("TABLE", i, "NEW_DOGUM_YERI", newValue);
				sp.put("TABLE", i, "CINSIYET", inv.getInvestor().getGender());
				newValue = null != inv.getNewGender() ? inv.getNewGender() : (null == inv.getOldGender() ? "" : emptyPattern);
				if (!"".equals(newValue) && !emptyPattern.equals(newValue)) {
					if (GENDER_FEMALE.equals(newValue))
						newValue = "Kadın";
					else if (GENDER_MALE.equals(newValue))
						newValue = "Erkek";
				}
				sp.put("TABLE", i, "NEW_CINSIYET", newValue);
				String countryCode = null != inv.getInvestor().getCountry() ? inv.getInvestor().getCountry().getCountryDesc() : "";
				sp.put("TABLE", i, "ULKE_KODU", countryCode);
				newValue = null != inv.getNewCountry() ? inv.getNewCountry().getCountryDesc() : (null == inv.getOldCountry() ? "" : emptyPattern);
				sp.put("TABLE", i, "NEW_ULKE_KODU", newValue);
				sp.put("TABLE", i, "SICIL_DURUMU", inv.getInvestor().getInvStat());
				newValue = null != inv.getNewInvStat() ? inv.getNewInvStat() : (null == inv.getOldInvStat() ? "" : emptyPattern);
				sp.put("TABLE", i, "NEW_SICIL_DURUMU", newValue);
				sp.put("TABLE", i, "BILDIRIM_YAPILMASIN", inv.getNotificationFlag());
				sp.put("TABLE", i, "MK_FLAG", inv.getInvestor().getMkFlag());
				sp.put("TABLE", i, "NEW_MK_FLAG", null != inv.getNewMkFlag() ? inv.getNewMkFlag() : (null == inv.getOldMkFlag() ? "" : emptyPattern));
				sp.put("TABLE", i, "MERSIS", inv.getInvestor().getMersis());
				newValue = null != inv.getNewMersis() ? inv.getNewMersis().toString() : (null == inv.getOldMersis() ? "" : emptyPattern);
				sp.put("TABLE", i, "NEW_MERSIS", newValue);
				newValue = null != inv.getNewMersisTitle() ? inv.getNewMersisTitle().toString() : (null == inv.getOldMersisTitle() ? "" : emptyPattern);
				sp.put("TABLE", i, "NEW_MERSIS_TITLE", newValue);
			}
			sp.put("EXISTS", exists);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return sp;
	}

}// end class