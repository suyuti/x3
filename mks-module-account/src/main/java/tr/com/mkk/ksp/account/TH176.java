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
import tr.com.mkk.ksp.account.orm.City;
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
import tr.com.mkk.ksp.core.model.CityModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Mernis City Operations Batch
 * 
 * @author memek
 *
 */
@Component(name = MksComponent.Account)
public class TH176 {

	@MksService(serviceName = MksServiceEnum.BATCH_TH176_PROCESS_MERNIS_CITY)
	public SP processMernisCity(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			// Get city list from mernis parameter service
			ParametreBilgisi parametreBilgisi = MernisUtil.mernisKpsParametreSorguDP(
			        spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE),
			        spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID),
			        MernisConstants.PARAMETER_SERVICE_CITY);

			if (parametreBilgisi.getHataBilgisi() == null || parametreBilgisi.getHataBilgisi().isNil()) {
				SP serviceSP;
				String objid;
				String cityCode;
				String cityDescription;
				JsonObject jsonObject = null;
				JsonArray jsonArray = new JsonParser().parse(parametreBilgisi.getDeger().getValue()).getAsJsonArray();
				spin.put(KSPConstants.JOB_QUERY_SIZE, jsonArray.size());
				for (JsonElement jsonElement : jsonArray) {
					try {
						jsonObject = jsonElement.getAsJsonObject();

						objid = null;
						cityCode = MernisUtil.getJSonObjectAsString(jsonObject, MernisConstants.PARAMETER_SERVICE_FIELD_CODE);
						cityDescription = MernisUtil.getJSonObjectAsString(jsonObject, MernisConstants.PARAMETER_SERVICE_FIELD_DESCRIPTION).toUpperCase(MernisUtil.TR_LOCALE);

						City city = new CityModel().findByCityCode(cityCode);
						if (city != null) {
							if (StringUtils.equals(city.getCityCode(), cityCode) && StringUtils.equals(city.getCityDesc(), cityDescription)) {
								MkkLogger.log(MkkLevel.INFO, "processMernisCity : [ " + cityCode + " - " + cityDescription + " ] no change !");
								continue;
							}

							objid = city.getObjid();
						}

						serviceSP = new SP();
						serviceSP.put("CITY_CODE", cityCode);
						serviceSP.put("CITY_DESC", cityDescription);
						serviceSP.put("IS_ACTIVE", jsonObject.get(MernisConstants.PARAMETER_SERVICE_FIELD_ACTIVE).getAsBoolean());
						if (StringUtils.isNotBlank(objid)) { // Update
							serviceSP.put("OBJID", objid);
							serviceSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
							serviceSP.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_MERNIS_CITY);
						}
						else {
							serviceSP.setServiceName(MksServiceEnum.ACCOUNT_ADD_MERNIS_CITY);
						}

						ServiceExecuter.executeInNewTx(serviceSP);
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.INFO, "processMernisCity : Error occured, record was passed >> " + String.valueOf(jsonObject), e);
					}
				}

				CacheUtil.refreshCache(City.class);
			}
			else {
				try {
					MkkLogger.log(MkkLevel.WARN, "processMernisCity >> " + parametreBilgisi.getHataBilgisi());

					if (parametreBilgisi.getHataBilgisi().getValue() != null && parametreBilgisi.getHataBilgisi().getValue().getAciklama() != null)
						spOut.put("RUN_DESC", parametreBilgisi.getHataBilgisi().getValue().getAciklama().getValue());
					else
						spOut.put("RUN_DESC", parametreBilgisi.getHataBilgisi().toString());
				}
				catch (Exception e) {
					spOut.put("RUN_DESC", "İl bilgileri çekilirken Mernisten hata alınmıştır");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.ACCOUNT_ADD_MERNIS_CITY)
	public SP addMernisCity(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			String cityCode = spin.getAsString("CITY_CODE");
			String cityDescription = spin.getAsString("CITY_DESC");
			Boolean isActive = spin.get("IS_ACTIVE").toBoolean();

			City city = new City();
			city.setCityCode(cityCode);
			city.setCityDesc(cityDescription);
			city.setIsDeleted(!isActive);

			Session session = HibernateUtil.getSession();
			session.save(city);
			session.flush();

			MkkLogger.log(MkkLevel.INFO, "addMernisCity : [ " + cityCode + " - " + cityDescription + " ] added.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_MERNIS_CITY)
	public SP updateMernisCity(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String objid = spin.getAsString("OBJID");
			String cityCode = spin.getAsString("CITY_CODE");
			String cityDescription = spin.getAsString("CITY_DESC");
			Boolean isActive = spin.get("IS_ACTIVE").toBoolean();

			City city = session.get(City.class, objid);
			city.setCityCode(cityCode);
			city.setCityDesc(cityDescription);
			city.setIsDeleted(!isActive);

			session.save(city);
			session.flush();

			MkkLogger.log(MkkLevel.INFO, "updateMernisCity : [ " + cityCode + " - " + cityDescription + " ] updated");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
}