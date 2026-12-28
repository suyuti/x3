package tr.com.mkk.ksp.account;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.kps.parametre.ParametreBilgisi;
import tr.com.mkk.ksp.account.mernis.MernisConstants;
import tr.com.mkk.ksp.account.mernis.MernisUtil;
import tr.com.mkk.ksp.account.orm.Country;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CountryModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
/**
 * Mernis Country Operations Batch
 * 
 * @author memek
 *
 */
@Component(name = MksComponent.Account)
public class TH175 {

	@MksService(serviceName = MksServiceEnum.BATCH_TH175_PROCESS_MERNIS_COUNTRY)
	public SP processMernisCountry(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			// Get country list from mernis parameter service
			ParametreBilgisi parametreBilgisi = MernisUtil.mernisKpsParametreSorguDP(
			        spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE),
			        spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID),
			        MernisConstants.PARAMETER_SERVICE_COUNTRY);

			if (parametreBilgisi.getHataBilgisi() != null && !parametreBilgisi.getHataBilgisi().isNil()) {
				try {
					MkkLogger.log(MkkLevel.WARN, "processMernisCountry >> " + parametreBilgisi.getHataBilgisi());
					
					if (parametreBilgisi.getHataBilgisi().getValue() != null && parametreBilgisi.getHataBilgisi().getValue().getAciklama() != null)
						spOut.put("RUN_DESC", parametreBilgisi.getHataBilgisi().getValue().getAciklama().getValue());
					else
						spOut.put("RUN_DESC", parametreBilgisi.getHataBilgisi().toString());
				}
				catch (Exception e) {
					spOut.put("RUN_DESC", "Ülke bilgileri çekilirken Mernisten hata alınmıştır");
				}
			}
			else {
				JsonArray jsonArray = new JsonParser().parse(parametreBilgisi.getDeger().getValue()).getAsJsonArray();

				spin.put(KSPConstants.JOB_QUERY_SIZE, jsonArray.size());

				SP serviceSP;
				Country country;
				String objid;
				String countryCode;
				String countryMernisNo;
				String countryDescription;
				String shortName;
				String englishName;
				Boolean isActive;
				JsonObject jsonObject;
				for (JsonElement jsonElement : jsonArray) {
					jsonObject = jsonElement.getAsJsonObject();
					try {
						objid = null;
						countryCode = MernisUtil.getJSonObjectAsString(jsonObject, MernisConstants.PARAMETER_SERVICE_FIELD_PLATE_CODE);
						countryMernisNo = MernisUtil.getJSonObjectAsString(jsonObject, MernisConstants.PARAMETER_SERVICE_FIELD_CODE);
						countryDescription = MernisUtil.getJSonObjectAsString(jsonObject, MernisConstants.PARAMETER_SERVICE_FIELD_DESCRIPTION);
						shortName = MernisUtil.getJSonObjectAsString(jsonObject, MernisConstants.PARAMETER_SERVICE_FIELD_SHORT_NAME);
						englishName = MernisUtil.getJSonObjectAsString(jsonObject, MernisConstants.PARAMETER_SERVICE_FIELD_ENGLISH_NAME);
						isActive = jsonObject.get(MernisConstants.PARAMETER_SERVICE_FIELD_ACTIVE).getAsBoolean();

						if (StringUtils.isBlank(countryCode)) {
							MkkLogger.log(MkkLevel.INFO, "processMernisCountry : Record was passed, countryCode is blank >> " + jsonObject.toString());
							continue;
						}

						country = new CountryModel().findByMernisCountryNo(countryMernisNo);
						if (country == null)
							country = new CountryModel().findByMernisCountryCode(countryCode);

						if (country != null) {
							if (StringUtils.equals(country.getMernisCountryCode(), countryCode) && StringUtils.equals(country.getMernisCountryNo(), countryMernisNo)
							        && StringUtils.equals(country.getMernisCountryDesc(), countryDescription) && StringUtils.equals(country.getShortName(), shortName)
							        && StringUtils.equals(country.getEnglishName(), englishName) && !country.getIsDeleted().equals(isActive)) {

								MkkLogger.log(MkkLevel.INFO, "processMernisCountry : [ " + countryCode + " - " + countryDescription + " ] no change !");
								continue;
							}

							objid = country.getObjid();
						}

						serviceSP = new SP();
						serviceSP.put("COUNTRY_CODE", countryCode);
						serviceSP.put("COUNTRY_DESC", countryDescription);
						serviceSP.put("COUNTRY_MERNIS_CODE", countryMernisNo);
						serviceSP.put("COUNTRY_SHORT_NAME", shortName);
						serviceSP.put("ENGLISH_NAME", englishName);
						serviceSP.put("IS_ACTIVE", isActive);
						if (StringUtils.isNotBlank(objid)) { // Update
							serviceSP.put("OBJID", objid);
							serviceSP.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_MERNIS_COUNTRY);
						}
						else {
							serviceSP.setServiceName(MksServiceEnum.ACCOUNT_ADD_MERNIS_COUNTRY);
						}

						ServiceExecuter.executeInNewTx(serviceSP);
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.INFO, "processMernisCountry : Error occured, record was passed >> " + jsonObject.toString(), e);
					}
				}

				CacheUtil.refreshCache(Country.class);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.ACCOUNT_ADD_MERNIS_COUNTRY)
	public SP addMernisCountry(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String countryCode = spin.getAsString("COUNTRY_CODE");
			String countryMernisCode = spin.getAsString("COUNTRY_MERNIS_CODE");
			String countryDescription = spin.getAsString("COUNTRY_DESC");
			String shortName = spin.getAsString("COUNTRY_SHORT_NAME");
			String englishName = spin.getAsString("ENGLISH_NAME");
			String countryPhoneCode = spin.getAsStringNotFound("PHONE_CODE");
			Boolean isActive = spin.get("IS_ACTIVE").toBoolean();

			if (!isActive) {
				MkkLogger.log(MkkLevel.INFO, "addMernisCountry : [ " + countryCode + " - " + countryDescription + " ] not saved ! [passive]");
				return spOut;
			}

			Country country = new Country();
			country.setCountryCode(countryCode);
			country.setCountryDesc(countryDescription);
			country.setMernisCountryNo(countryMernisCode);
			country.setMernisCountryCode(countryCode);
			country.setMernisCountryDesc(countryDescription);
			country.setShortName(shortName);
			country.setEnglishName(englishName);
			country.setCountryPhoneCode(StringUtils.isNotBlank(countryPhoneCode) ? countryPhoneCode : "BOS");
			country.setIsDeleted(!isActive);

			session.save(country);
			session.flush();

			MkkLogger.log(MkkLevel.INFO, "addMernisCountry : [ " + countryCode + " - " + countryDescription + " ] added.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_MERNIS_COUNTRY)
	public SP updateMernisCountry(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String objid = spin.getAsString("OBJID");
			String countryCode = spin.getAsString("COUNTRY_CODE");
			String countryDescription = spin.getAsString("COUNTRY_DESC");
			String countryMernisCode = spin.getAsString("COUNTRY_MERNIS_CODE");
			String shortName = spin.getAsString("COUNTRY_SHORT_NAME");
			String englishName = spin.getAsString("ENGLISH_NAME");
			String countryPhoneCode = spin.getAsStringNotFound("PHONE_CODE");
			Boolean isActive = spin.get("IS_ACTIVE").toBoolean();

			Country country = session.get(Country.class, objid);
			country.setMernisCountryNo(countryMernisCode);
			country.setMernisCountryCode(countryCode);
			country.setMernisCountryDesc(countryDescription);
			country.setShortName(shortName);
			country.setEnglishName(englishName);
			country.setIsDeleted(!isActive);
			if (StringUtils.isNotBlank(countryPhoneCode))
				country.setCountryPhoneCode(countryPhoneCode);

			session.update(country);
			session.flush();

			MkkLogger.log(MkkLevel.INFO, "updateMernisCountry : [ " + objid + " ] updated.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
}