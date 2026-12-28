/*
 * Created on 09.Eyl.2005
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.account.presentation.aurora;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.mernis.BluePerson;
import tr.com.mkk.ksp.account.mernis.ForeignPerson;
import tr.com.mkk.ksp.account.mernis.MernisUtil;
import tr.com.mkk.ksp.account.mernis.Person;
import tr.com.mkk.ksp.account.orm.Country;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.account.orm.InvestorUpdate;
import tr.com.mkk.ksp.account.orm.Mernis;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CountryModel;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class MernisQuery implements KSPConstants {

	/**
	 * Service: ACCOUNT_MERNIS_QUERY_PERSON
	 * 
	 * @param bagIn
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_MERNIS_QUERY_PERSON, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_MERNIS_QUERY_PERSON)
 public static CSBag mernisQuery(CSBag bagIn) throws CSException {
		CSBag oBag = new CSBag();
		ForeignPerson foreignPerson = null;
		BluePerson bluePerson = null;
		Person person = null;
		Mernis mernisObj = null;
		Session session = null;
		try {
			BigDecimal mernis = bagIn.get("MERNIS").toBigDecimal();
			boolean isForeign = bagIn.existsBagKey("IS_FOREIGN") ? bagIn.get("IS_FOREIGN").toBoolean() : false;
			String mkFlag = bagIn.existsBagKey("MK_FLAG") ? bagIn.get("MK_FLAG").toString() : "0";
			String firstName = bagIn.existsBagKey("FIRST_NAME") ? bagIn.get("FIRST_NAME").toString() : "";
			String lastName = bagIn.existsBagKey("LAST_NAME") ? bagIn.get("LAST_NAME").toString() : "";
			String birthDate = bagIn.existsBagKey("BIRTH_DATE") ? bagIn.get("BIRTH_DATE").toString() : "";
			
			boolean fromTH41 = (bagIn.existsBagKey("FROM") && StringUtils.equals(bagIn.get("FROM").toString(), "TH41")) ? true : false;
			boolean fromTH58 = (bagIn.existsBagKey("FROM") && StringUtils.equals(bagIn.get("FROM").toString(), "TH58")) ? true : false;
			boolean mernisUpdate = true;
			boolean logFound = false;
			session = HibernateUtil.getSession();

			if (fromTH41) {
				String mbrId = bagIn.get("MEMBER_ID").toString();
				InvestorUpdate investorUpdate = AccountUtil.getInvestorUpdate(mbrId, mernis, DEGISIKLIK_GIRIS);
				mernis = investorUpdate.getOldMernis() == null ? investorUpdate.getMernis() : new BigDecimal (investorUpdate.getOldMernis());

				if (!MERNIS_SORGULANDI.equals(Integer.toString(investorUpdate.getQueryFlag()))) {
					if (isForeign) {
						if (StringUtils.equals(mkFlag, "1")) {
							bluePerson = (BluePerson) MernisUtil.getBlueMernisPerson(mernis, birthDate,
											KSPConstants.MKK_CODE, null);
						} else {
							foreignPerson = (ForeignPerson) MernisUtil.getForeignMernisPerson(mernis, birthDate,
											KSPConstants.MKK_CODE, null);
						}
					} else {

						person = MernisUtil.getMernisPerson(mernis, birthDate, KSPConstants.MKK_CODE, null);
					}

					investorUpdate.setQueryFlag(Integer.parseInt(MERNIS_SORGULANDI));
					session.update(investorUpdate);
					session.flush();
				}
				else {
					mernisObj = MernisUtil.getMernis(mernis);
					mernisUpdate = false;
				}
			}
			else if (fromTH58) {
				logFound = MernisUtil.checkMernisQueryLogs(mernis.toString());
				if (logFound) {
					mernisObj = MernisUtil.getMernis(mernis);
					mernisUpdate = false;
				}
				else {
					if (isForeign) {
						if (StringUtils.equals(mkFlag, "1")) {
							bluePerson = (BluePerson) MernisUtil.getBlueMernisPerson(mernis, birthDate ,KSPConstants.MKK_CODE, null);
						}
						else
							foreignPerson = (ForeignPerson) MernisUtil.getForeignMernisPerson(mernis, birthDate ,KSPConstants.MKK_CODE, null);
					}
					else
						person = MernisUtil.getMernisPerson(mernis, birthDate , KSPConstants.MKK_CODE, null);
				}
			}
			else {
				if (isForeign) {
					if (StringUtils.equals(mkFlag, "1")) {
						bluePerson = (BluePerson) MernisUtil.getBlueMernisPerson(mernis, birthDate ,KSPConstants.MKK_CODE, null);
					}
					else
						foreignPerson = (ForeignPerson) MernisUtil.getForeignMernisPerson(mernis,birthDate , KSPConstants.MKK_CODE, null);
				}
				else
					person = MernisUtil.getMernisPerson(mernis, birthDate , KSPConstants.MKK_CODE, null);
			}

			if (mernisUpdate) {
				SP spPerson = new SP();

				if (isForeign) {
					if (StringUtils.equals(mkFlag, "1")) {
						spPerson.put("MERNIS", bluePerson.getMernis().toString());
						spPerson.put("FIRST_NAME", bluePerson.getFirstName());
						spPerson.put("LAST_NAME", bluePerson.getLastName());
						spPerson.put("BIRTH_DATE", bluePerson.getBirthDate());
						spPerson.put("FATHER_NAME", bluePerson.getFatherName());
						spPerson.put("MOTHER_NAME", bluePerson.getMotherName());
						spPerson.put("BIRTH_PLACE", bluePerson.getBirthPlace());
						spPerson.put("GENDER", bluePerson.getGender());
						spPerson.put("FAMILY_ROW_NO", bluePerson.getFamilyRowNo());
						spPerson.put("ROW_NO", bluePerson.getRowNo());
						spPerson.put("VOLUME_NO", bluePerson.getVolumeNo());
						spPerson.put("MARITAL_STAT", bluePerson.getMaritalStat());
						spPerson.put("NUF_KAYIT_IL", bluePerson.getNufKayitIl());
						spPerson.put("NUF_KAYIT_ILCE", bluePerson.getNufKayitIlce());
						spPerson.put("NUF_KAYIT_MAH_KOY", bluePerson.getNufKayitMahKoy());
						spPerson.put("RELIGION", bluePerson.getReligion());
						spPerson.put("DURUM", bluePerson.getDurum());
						spPerson.put("MK_FLAG", "1");
						if (StringUtils.isNotBlank(bluePerson.getNationalityDesc())) {
							spPerson.put("NATIONALITY_DESC", bluePerson.getNationalityDesc());
							spPerson.put("NATIONALITY_CODE", bluePerson.getNationalityCode());
						}
					}
					else {
						spPerson.put("MERNIS", foreignPerson.getMernis().toString());
						spPerson.put("FIRST_NAME", foreignPerson.getFirstName());
						spPerson.put("LAST_NAME", foreignPerson.getLastName());
						spPerson.put("BIRTH_DATE", foreignPerson.getBirthDate());
						spPerson.put("FATHER_NAME", foreignPerson.getFatherName());
						spPerson.put("MOTHER_NAME", foreignPerson.getMotherName());
						spPerson.put("BIRTH_PLACE", foreignPerson.getBirthPlace());
						spPerson.put("GENDER", foreignPerson.getGender());
						spPerson.put("FAMILY_ROW_NO", foreignPerson.getFamilyRowNo());
						spPerson.put("ROW_NO", foreignPerson.getRowNo());
						spPerson.put("VOLUME_NO", foreignPerson.getVolumeNo());
						spPerson.put("MARITAL_STAT", foreignPerson.getMaritalStat());
						spPerson.put("NUF_KAYIT_IL", foreignPerson.getNufKayitIl());
						spPerson.put("NUF_KAYIT_ILCE", foreignPerson.getNufKayitIlce());
						spPerson.put("NUF_KAYIT_MAH_KOY", foreignPerson.getNufKayitMahKoy());
						spPerson.put("RELIGION", foreignPerson.getReligion());
						spPerson.put("DURUM", foreignPerson.getDurum());
						spPerson.put("MK_FLAG", "0");
						if (StringUtils.isNotBlank(foreignPerson.getNationalityDesc())) {
							spPerson.put("NATIONALITY_DESC", foreignPerson.getNationalityDesc());
							spPerson.put("NATIONALITY_CODE", foreignPerson.getNationalityCode());
						}
					}
				}
				else {
					spPerson.put("MERNIS", person.getMernis().toString());
					spPerson.put("FIRST_NAME", person.getFirstName());
					spPerson.put("LAST_NAME", person.getLastName());
					spPerson.put("BIRTH_DATE", person.getBirthDate());
					spPerson.put("FATHER_NAME", person.getFatherName());
					spPerson.put("MOTHER_NAME", person.getMotherName());
					spPerson.put("BIRTH_PLACE", person.getBirthPlace());
					spPerson.put("GENDER", person.getGender());
					spPerson.put("FAMILY_ROW_NO", person.getFamilyRowNo());
					spPerson.put("ROW_NO", person.getRowNo());
					spPerson.put("VOLUME_NO", person.getVolumeNo());
					spPerson.put("MARITAL_STAT", person.getMaritalStat());
					spPerson.put("NUF_KAYIT_IL", person.getNufKayitIl());
					spPerson.put("NUF_KAYIT_ILCE", person.getNufKayitIlce());
					spPerson.put("NUF_KAYIT_MAH_KOY", person.getNufKayitMahKoy());
					spPerson.put("RELIGION", person.getReligion());
					spPerson.put("DURUM", person.getDurum());
					spPerson.put("MK_FLAG", "0");
					Country country = new CountryModel().findByCountryCode(KSPConstants.TURKIYE);
					if (country != null) {
						spPerson.put("NATIONALITY_DESC", country.getCountryDesc());
						spPerson.put("NATIONALITY_CODE", country.getMernisCountryNo());
					}
				}

				spPerson.setServiceName(MksServiceEnum.ACCOUNT_PROCESS_PERSON);
				ServiceExecuter.execute(spPerson);
			}

			if (person != null) {
				if (person.getErrCode() == Person.ERR_SUCCESS) { // Hatasiz

					if (StringUtils.isNotBlank(firstName) && StringUtils.isNotBlank(lastName)) {
						if (StringUtils.equals(firstName, person.getFirstName()) && StringUtils.equals(lastName, person.getLastName())) {
							oBag.put("STATUS", "Sonuçlar alınmıştır.");
							oBag.put("MERNIS", person.getMernis().toString());
							oBag.put("FIRST_NAME", person.getFirstName());
							oBag.put("LAST_NAME", person.getLastName());
							oBag.put("BIRTH_DATE", person.getBirthDate());
							oBag.put("FATHER_NAME", person.getFatherName());
							oBag.put("MOTHER_NAME", person.getMotherName());
							oBag.put("GENDER", person.getGender());
							oBag.put("BIRTH_PLACE", person.getBirthPlace());
							oBag.put("NUF_KAYIT_IL", person.getNufKayitIl());
							oBag.put("NUF_KAYIT_ILCE", person.getNufKayitIlce());
							oBag.put("NUF_KAYIT_MAH_KOY", person.getNufKayitMahKoy());
							oBag.put("BLOOD_TYPE", person.getBloodType());
							oBag.put("FAMILY_ROW_NO", person.getFamilyRowNo());
							oBag.put("ROW_NO", person.getRowNo());
							oBag.put("VOLUME_NO", person.getVolumeNo());
							oBag.put("MARITAL_STAT", person.getMaritalStat());
							oBag.put("RELIGION", person.getReligion());
							oBag.put("DEATH_DATE", person.getDeathDate());
							oBag.put("DURUM", person.getDurum());
							oBag.put("RESULT", true);
						}
						else {
							oBag.put("STATUS", "Başarısız.");
							oBag.put("RESULT", false);
						}
					}
					else {
						oBag.put("STATUS", "Sonuçlar alınmıştır.");
						oBag.put("MERNIS", person.getMernis().toString());
						oBag.put("FIRST_NAME", person.getFirstName());
						oBag.put("LAST_NAME", person.getLastName());
						oBag.put("BIRTH_DATE", person.getBirthDate());
						oBag.put("FATHER_NAME", person.getFatherName());
						oBag.put("MOTHER_NAME", person.getMotherName());
						oBag.put("GENDER", person.getGender());
						oBag.put("BIRTH_PLACE", person.getBirthPlace());
						oBag.put("NUF_KAYIT_IL", person.getNufKayitIl());
						oBag.put("NUF_KAYIT_ILCE", person.getNufKayitIlce());
						oBag.put("NUF_KAYIT_MAH_KOY", person.getNufKayitMahKoy());
						oBag.put("BLOOD_TYPE", person.getBloodType());
						oBag.put("FAMILY_ROW_NO", person.getFamilyRowNo());
						oBag.put("ROW_NO", person.getRowNo());
						oBag.put("VOLUME_NO", person.getVolumeNo());
						oBag.put("MARITAL_STAT", person.getMaritalStat());
						oBag.put("RELIGION", person.getReligion());
						oBag.put("DEATH_DATE", person.getDeathDate());
						oBag.put("DURUM", person.getDurum());
						oBag.put("RESULT", true);
					}

					Country country = new CountryModel().findByCountryCode(KSPConstants.TURKIYE);
					if (country != null) {
						oBag.put("NATIONALITY_DESC", country.getCountryDesc());
						oBag.put("NATIONALITY_CODE", country.getMernisCountryNo());
					}
				}
				else {
					// TCKimlik No gecersiz.
					oBag.put("STATUS", person.getErrDesc());
					oBag.put("RESULT", false);
				}
			}
			else if (foreignPerson != null) {
				if (foreignPerson.getErrCode() == Person.ERR_SUCCESS) { // Hatasiz
					oBag.put("STATUS", "Sonuçlar alınmıştır.");
					oBag.put("FIRST_NAME", foreignPerson.getFirstName());
					oBag.put("LAST_NAME", foreignPerson.getLastName());
					oBag.put("BIRTH_DATE", foreignPerson.getBirthDate());
					oBag.put("FATHER_NAME", foreignPerson.getFatherName());
					oBag.put("MOTHER_NAME", foreignPerson.getMotherName());
					oBag.put("GENDER", foreignPerson.getGender());
					oBag.put("BIRTH_PLACE", foreignPerson.getBirthPlace());
					oBag.put("NUF_KAYIT_IL", foreignPerson.getNufKayitIl());
					String nufKayitIlce = foreignPerson.getNufKayitIlce();
					if (StringUtils.isNotBlank(foreignPerson.getNufKayitIlce())) {
						County county = AccountUtil.getCountyByCode("" + foreignPerson.getNufKayitIl(), foreignPerson.getNufKayitIlce());
						nufKayitIlce = county.getCountyDesc();
					}
					oBag.put("NUF_KAYIT_ILCE", nufKayitIlce);
					oBag.put("NUF_KAYIT_MAH_KOY", foreignPerson.getNufKayitMahKoy());
					oBag.put("BLOOD_TYPE", foreignPerson.getBloodType());
					oBag.put("FAMILY_ROW_NO", foreignPerson.getFamilyRowNo());
					oBag.put("ROW_NO", foreignPerson.getRowNo());
					oBag.put("VOLUME_NO", foreignPerson.getVolumeNo());
					oBag.put("MARITAL_STAT", foreignPerson.getMaritalStat());
					oBag.put("RELIGION", foreignPerson.getReligion());
					oBag.put("DEATH_DATE", foreignPerson.getDeathDate());
					oBag.put("DURUM", foreignPerson.getDurum());
					if (StringUtils.isNotBlank(foreignPerson.getNationalityDesc())) {
						oBag.put("NATIONALITY_DESC", foreignPerson.getNationalityDesc());
						oBag.put("NATIONALITY_CODE", foreignPerson.getNationalityCode());
					}
					oBag.put("RESULT", true);
				}
				else {
					oBag.put("STATUS", foreignPerson.getErrDesc());
					oBag.put("RESULT", false);
				}
			}
			else if (bluePerson != null) {
				if (bluePerson.getErrCode() == Person.ERR_SUCCESS) { // Hatasiz
					oBag.put("STATUS", "Sonuçlar alınmıştır.");
					oBag.put("FIRST_NAME", bluePerson.getFirstName());
					oBag.put("LAST_NAME", bluePerson.getLastName());
					oBag.put("BIRTH_DATE", bluePerson.getBirthDate());
					oBag.put("FATHER_NAME", bluePerson.getFatherName());
					oBag.put("MOTHER_NAME", bluePerson.getMotherName());
					oBag.put("GENDER", bluePerson.getGender());
					oBag.put("BIRTH_PLACE", bluePerson.getBirthPlace());
					oBag.put("NUF_KAYIT_IL", bluePerson.getNufKayitIl());
					oBag.put("NUF_KAYIT_ILCE", "");
					oBag.put("NUF_KAYIT_MAH_KOY", bluePerson.getNufKayitMahKoy());
					oBag.put("BLOOD_TYPE", bluePerson.getBloodType());
					oBag.put("FAMILY_ROW_NO", bluePerson.getFamilyRowNo());
					oBag.put("ROW_NO", bluePerson.getRowNo());
					oBag.put("VOLUME_NO", bluePerson.getVolumeNo());
					oBag.put("MARITAL_STAT", bluePerson.getMaritalStat());
					oBag.put("RELIGION", bluePerson.getReligion());
					oBag.put("DEATH_DATE", bluePerson.getDeathDate());
					oBag.put("DURUM", bluePerson.getDurum());
					if (StringUtils.isNotBlank(bluePerson.getNationalityDesc())) {
						oBag.put("NATIONALITY_DESC", bluePerson.getNationalityDesc());
						oBag.put("NATIONALITY_CODE", bluePerson.getNationalityCode());
					}
					oBag.put("MK_FLAG", "1");
					oBag.put("RESULT", true);
				}
				else {
					oBag.put("STATUS", bluePerson.getErrDesc());
					oBag.put("RESULT", false);
				}
			}
			else if (null != mernisObj) {
				oBag.put("FIRST_NAME", mernisObj.getFirstName());
				oBag.put("LAST_NAME", mernisObj.getLastName());
				oBag.put("BIRTH_DATE", mernisObj.getBirthDate());
				oBag.put("FATHER_NAME", mernisObj.getFatherName());
				oBag.put("MOTHER_NAME", mernisObj.getMotherName());
				oBag.put("GENDER", mernisObj.getGender());
				oBag.put("BIRTH_PLACE", mernisObj.getBirthPlace());
				oBag.put("NUF_KAYIT_IL", mernisObj.getNufKayitIl());
				oBag.put("NUF_KAYIT_ILCE", mernisObj.getNufKayitIlce());
				oBag.put("NUF_KAYIT_MAH_KOY", mernisObj.getNufKayitMahKoy());
				oBag.put("BLOOD_TYPE", mernisObj.getBloodType());
				oBag.put("FAMILY_ROW_NO", mernisObj.getFamilyRowNo());
				oBag.put("ROW_NO", mernisObj.getRowNo());
				oBag.put("VOLUME_NO", mernisObj.getVolumeNo());
				oBag.put("MARITAL_STAT", mernisObj.getMaritalStat());
				oBag.put("RELIGION", mernisObj.getReligion());
				oBag.put("DURUM", mernisObj.getDurum());
				oBag.put("MK_FLAG", mernisObj.getMkFlag());

				Country country = CacheHelper.getCacheByOid(mernisObj.getCountryCodeOid(), Country.class);
				if (country != null) {
					oBag.put("NATIONALITY_DESC", country.getCountryDesc());
					oBag.put("NATIONALITY_CODE", country.getMernisCountryNo());
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return oBag;
	}

	/**
	 * Service: ACCOUNT_MERNIS_WAITING
	 * 
	 * @param bagIn
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_MERNIS_WAITING, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_MERNIS_WAITING)
 public static CSBag mernisWaiting(CSBag bagIn) throws CSException {
		CSBag oBag = new CSBag();
		try {
			oBag = SPUtil.copySPIntoCSBag(MernisUtil.getMernisWaiting(null));
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}
		return oBag;
	}

	/**
	 * Service: ACCOUNT_IS_BLUE_CARD_EXIST
	 * 
	 * @param bagIn
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_IS_BLUE_CARD_EXIST, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_IS_BLUE_CARD_EXIST)
 public static CSBag isBlueCardExist(CSBag bagIn) throws CSException {
		CSBag oBag = new CSBag();
		try {
			BigDecimal mernis = bagIn.get("MERNIS").toBigDecimal();
			String birthDate = bagIn.existsBagKey("BIRTH_DATE") ? bagIn.get("BIRTH_DATE").toString() : "";
			
			MernisUtil.getBlueMernisPerson(mernis, birthDate, KSPConstants.MKK_CODE, null);
			oBag.put("MK_EXIST", "1");

		}
		catch (KSPException kspEx) {
			if (StringUtils.equals(kspEx.getCode(), ErrorConstants.TH200_errorCode) && kspEx.hasDynamicMessage()
					&& StringUtils.equals(kspEx.getDynamicMessageParams()[0], "2"))
				oBag.put("MK_EXIST", "0");
			else {
				ExceptionHandler.throwCSException(kspEx.getMessage());
			}
			
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return oBag;
	}
}