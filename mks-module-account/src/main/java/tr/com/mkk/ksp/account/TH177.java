package tr.com.mkk.ksp.account;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.kps.parametre.ParametreBilgisi;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.mernis.MernisConstants;
import tr.com.mkk.ksp.account.mernis.MernisUtil;
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.account.orm.InvAdnksAddressOperation;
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
import tr.com.mkk.ksp.core.model.CityModel;
import tr.com.mkk.ksp.core.model.CountyModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Mernis County Operations Batch
 * 
 * @author memek
 *
 */
@Component(name = MksComponent.Account)
public class TH177 {

	@MksService(serviceName = MksServiceEnum.BATCH_TH177_PROCESS_MERNIS_COUNTY)
	public SP processMernisCounty(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			// Get county list from mernis parameter service
			ParametreBilgisi parametreBilgisi = MernisUtil.mernisKpsParametreSorguDP(
			        spin.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE),
			        spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID),
			        MernisConstants.PARAMETER_SERVICE_COUNTY);

			if (parametreBilgisi.getHataBilgisi() == null || parametreBilgisi.getHataBilgisi().isNil()) {
				SP serviceSP;
				String objid;
				String cityCode;
				String countyCode;
				String countyDescription;
				JsonObject jsonObject = null;
				JsonArray jsonArray = new JsonParser().parse(parametreBilgisi.getDeger().getValue()).getAsJsonArray();
				spin.put(KSPConstants.JOB_QUERY_SIZE, jsonArray.size());
				for (JsonElement jsonElement : jsonArray) {
					try {
						jsonObject = jsonElement.getAsJsonObject();

						objid = null;
						cityCode = MernisUtil.getJSonObjectAsString(jsonObject, MernisConstants.PARAMETER_SERVICE_FIELD_CITY_CODE);
						countyCode = MernisUtil.getJSonObjectAsString(jsonObject, MernisConstants.PARAMETER_SERVICE_FIELD_CODE);
						countyDescription = MernisUtil.getJSonObjectAsString(jsonObject, MernisConstants.PARAMETER_SERVICE_FIELD_DESCRIPTION).toUpperCase(MernisUtil.TR_LOCALE);

						County county = new CountyModel().findCountyByCode(countyCode);
						if (county != null) {
							if (StringUtils.equals(county.getCity().getCityCode(), cityCode)
							        && StringUtils.equals(county.getCountyCode(), countyCode) && StringUtils.equals(county.getCountyDesc(), countyDescription)) {

								MkkLogger.log(MkkLevel.INFO, "processMernisCounty : [ " + county.getObjid() + " ] no change !");
								continue;
							}

							objid = county.getObjid();
						}

						serviceSP = new SP(spin);
						serviceSP.put("CITY_CODE", cityCode);
						serviceSP.put("COUNTY_CODE", countyCode);
						serviceSP.put("COUNTY_DESC", countyDescription);
						serviceSP.put("IS_ACTIVE", jsonObject.get(MernisConstants.PARAMETER_SERVICE_FIELD_ACTIVE).getAsBoolean());
						if (StringUtils.isNotBlank(objid)) { // Update
							serviceSP.put("OBJID", objid);
							serviceSP.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_MERNIS_COUNTY);
						}
						else {
							serviceSP.setServiceName(MksServiceEnum.ACCOUNT_ADD_MERNIS_COUNTY);
						}

						ServiceExecuter.executeInNewTx(serviceSP);
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.INFO, "processMernisCounty : Error occured, record was passed >> " + String.valueOf(jsonObject), e);
					}
				}

				CacheUtil.refreshCacheWithClear(County.class, spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			}
			else {
				try {
					MkkLogger.log(MkkLevel.WARN, "processMernisCounty >> " + parametreBilgisi.getHataBilgisi());

					if (parametreBilgisi.getHataBilgisi().getValue() != null && parametreBilgisi.getHataBilgisi().getValue().getAciklama() != null)
						spOut.put("RUN_DESC", parametreBilgisi.getHataBilgisi().getValue().getAciklama().getValue());
					else
						spOut.put("RUN_DESC", parametreBilgisi.getHataBilgisi().toString());
				}
				catch (Exception e) {
					spOut.put("RUN_DESC", "İlçe bilgileri çekilirken Mernisten hata alınmıştır");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.ACCOUNT_ADD_MERNIS_COUNTY)
	public SP addMernisCounty(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			String cityCode = spin.getAsString("CITY_CODE");
			String countyCode = spin.getAsString("COUNTY_CODE");
			String countyDescription = spin.getAsString("COUNTY_DESC");
			Boolean isActive = spin.get("IS_ACTIVE").toBoolean();

			City city = new CityModel().findByCityCode(cityCode);
			if (city == null)
				throw new KSPException(ErrorConstants.TM227_errorCode, "İl kodu CITIES listesinde tanımlı olmalıdır");

			County county = new County();
			county.setCity(city);
			county.setCountyCode(countyCode);
			county.setCountyDesc(countyDescription);
			county.setIsDeleted(!isActive);

			Session session = HibernateUtil.getSession();
			session.save(county);
			session.flush();

			spin.put("OP_TYPE", KSPConstants.OP_TYPE_NEW);
			AccountUtil.makeNotification(spin, "1", null, true);

			MkkLogger.log(MkkLevel.INFO, "addMernisCounty : [ " + countyCode + " - " + countyDescription + " ] added.");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "updateMernisCounty error occured", e);
			AccountUtil.makeNotification(spin, "1", e, true);
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_MERNIS_COUNTY)
	public SP updateMernisCounty(SP spin) throws KSPException {
		SP spOut = new SP();
		String logPrefix = "";
		try {
			Session session = HibernateUtil.getSession();

			String objid = spin.getAsString("OBJID");
			String cityCode = spin.getAsString("CITY_CODE");
			String countyCode = spin.getAsString("COUNTY_CODE");
			String countyDescription = spin.getAsString("COUNTY_DESC");
			Boolean isActive = spin.get("IS_ACTIVE").toBoolean();
			Boolean isUpdateAddresses = false;

			logPrefix = "updateMernisCounty : [ " + objid + " ] >> ";

			County county = session.get(County.class, objid);

			// For notification
			if (isActive)
				spin.put("OP_TYPE", KSPConstants.OP_TYPE_UPDATE);
			else
				spin.put("OP_TYPE", KSPConstants.OP_TYPE_DELETE);

			spin.put("OLD_CITY_CODE", county.getCity().getCityCode());
			spin.put("OLD_COUNTY_CODE", county.getCountyCode());
			spin.put("OLD_COUNTY_DESC", county.getCountyDesc());
			spin.put("OLD_IS_ACTIVE", !county.getIsDeleted());

			City city = new CityModel().findByCityCode(cityCode);
			if (city == null)
				throw new KSPException(ErrorConstants.TM227_errorCode, "İl kodu CITIES listesinde tanımlı olmalıdır");

			if (county.getIsDeleted().equals(isActive) || !StringUtils.equals(county.getCity().getCityCode(), cityCode))
				isUpdateAddresses = true;

			county.setCity(city);
			county.setCountyCode(countyCode);
			county.setCountyDesc(countyDescription);
			county.setIsDeleted(!isActive);

			session.save(county);
			session.flush();

			int insertedRecordCount = 0;
			if (isUpdateAddresses) {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.ACCOUNT_PROCESS_DELETED_COUNTY);
				serviceSP.put("OBJID", county.getObjid());
				serviceSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));

				SP serviceOut = ServiceExecuter.execute(serviceSP);

				insertedRecordCount = serviceOut.get("RECORD_COUNT").toInteger();
			}

			spin.put("INSERTED_RECORD_COUNT", insertedRecordCount);
			MkkLogger.log(MkkLevel.INFO, logPrefix + insertedRecordCount + " record inserted to table");

			AccountUtil.makeNotification(spin, "1", null, true);

			MkkLogger.log(MkkLevel.INFO, logPrefix + "updated");
		}
		catch (Exception e) {
			AccountUtil.makeNotification(spin, "1", e, true);
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_PROCESS_DELETED_COUNTY)
	public SP processDeletedCounty(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String objid = spin.getAsString("OBJID");
			String msgIdOid = spin.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			String addressQuery = "select address.registryNoOid from Address address, Investor investor"
			        + " where investor.objid = address.registryNoOid "
			        + "   and address.countyCodeOId = :countyCodeOId"
			        + "   and investor.foreignFlg = :foreignFlg"
			        + "   and investor.gercekTuzel = :gercekTuzel";

			Query<String> query = session.createQuery(addressQuery);
			query.setParameter("countyCodeOId", objid);
			query.setParameter("foreignFlg", KSPConstants.UYRUK_YERLI);
			query.setParameter("gercekTuzel", KSPConstants.KIMLIK_GERCEK);
			List<String> regNoOidList = query.list();

			MkkLogger.log(MkkLevel.INFO, "processDeletedCounty : [ " + objid + " ] >> total address count : " + regNoOidList.size());

			int recordCount = 0;
			final int maxBatchSize = 100;
			final int priority = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("TH177_ADNKS_ADDRESS_PRIORITY", "999").getKeyValue());
			for (String regNoOid : regNoOidList) {
				InvAdnksAddressOperation adnksAddress = new InvAdnksAddressOperation();
				adnksAddress.setRegistryNoOid(regNoOid);
				adnksAddress.setOpStat(KSPConstants.OP_STAT_GIRIS);
				adnksAddress.setOldCountyOid(objid);
				adnksAddress.setMsgIdOid(msgIdOid);
				adnksAddress.setPriority(BigDecimal.valueOf(priority));
				session.save(adnksAddress);

				if (++recordCount % maxBatchSize == 0)
					session.flush();
			}

			session.flush();

			spOut.put("RECORD_COUNT", recordCount);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
}