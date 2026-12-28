package tr.com.mkk.ksp.commonprocess;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_FOR_APPROVE_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_FOR_ENTRY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFuncRelation;
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.account.orm.Country;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.account.orm.DistrictPostPrices;
import tr.com.mkk.ksp.account.orm.NewAccountNotif;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.commonprocess.internal.CommonProcessConstants;
import tr.com.mkk.ksp.commonprocess.internal.CommonProcessUtil;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Sector;
import tr.com.mkk.ksp.member.orm.SubSector;
import tr.com.mkk.ksp.notification.orm.NotifExemption;
import tr.com.mkk.ksp.securities.orm.SecClasses;

@Component(name = MksComponent.CommonProcess)
public class SSCommonApprovement implements ErrorConstants {

	/**
	 * Service Name : SS10_APPROVEMENT_SERVICE
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SS10_APPROVEMENT_SERVICE)
	public SP approveSS10(SP inSP) throws KSPException {
		try {
			String opType = inSP.getAsString(KSPConstants.SS_PROCESS_TYPE);
			String sectorCode = inSP.getAsString("SECTOR_CODE");
			String sectorDesc = inSP.getAsString("SECTOR_DESC");
			String mainGroup = inSP.getAsString("MAIN_GROUP");
			String sectorOid = inSP.getAsStringNotFound("OBJID");

			Session session = HibernateUtil.getSession();

			if (opType.equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				Sector newSec = new Sector();
				newSec.setSectorCode(sectorCode);
				newSec.setSectorDesc(sectorDesc);
				newSec.setMainGroup(mainGroup);
				newSec.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(newSec);
			}
			else {
				Sector currentSector = session.get(Sector.class, sectorOid);
				if (currentSector == null)
					throw new KSPException(TM211_errorCode, "İşlem yapmak istediğiniz sektör kodu tanımlı olmalıdır.");

				if (opType.equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
					currentSector.setSectorDesc(sectorDesc);
					session.update(currentSector);
				}
				else if (opType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
					currentSector.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(currentSector);
				}
			}

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Service Name : SS12_APPROVEMENT_SERVICE
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SS12_APPROVEMENT_SERVICE)
	public SP approveSS12(SP inSP) throws KSPException {
		try {
			String opType = inSP.getAsString(KSPConstants.SS_PROCESS_TYPE);
			String subSectorObjid = inSP.getAsStringNotFound("OBJID");
			String subSectorDesc = inSP.getAsString("SUB_SECTOR_DESC");
			String subSectorCode = inSP.getAsString("SUB_SECTOR_CODE");
			String sectorCodeObjid = inSP.getAsStringNotFound("SECTOR_OBJID");

			Session session = HibernateUtil.getSession();
			Sector sector = null;

			if (opType.equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				sector = session.get(Sector.class, sectorCodeObjid);
				if (sector == null)
					throw new KSPException(TM211_errorCode, "Güncellenmek istenen sektör kodu tanımlı olmalıdır.");

				SubSector newSec = new SubSector();
				newSec.setSubSectorCode(Short.valueOf(subSectorCode));
				newSec.setSubSectorDesc(subSectorDesc);
				newSec.setSector(sector);
				newSec.setRecordStatus(KSPConstants.STATUS_ACTIVE);

				session.save(newSec);
				session.flush();
			}
			else {
				SubSector currentSubSector = null;
				if (StringUtils.isNotBlank(subSectorObjid))
					currentSubSector = session.get(SubSector.class, subSectorObjid);

				if (currentSubSector == null)
					throw new KSPException(TM215_errorCode, "İşlem yapmak istediğiniz alt sektör kodu tanımlı olmalıdır.");

				if (opType.equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
					sector = session.get(Sector.class, sectorCodeObjid);
					if (sector == null)
						throw new KSPException(TM211_errorCode, "Güncellenmek istenen sektör kodu tanımlı olmalıdır.");

					currentSubSector.setSector(sector);
					currentSubSector.setSubSectorDesc(subSectorDesc);
					session.update(currentSubSector);
					session.flush();
				}
				else if (opType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
					currentSubSector.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(currentSubSector);
					session.flush();
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Service Name : SS14_APPROVEMENT_SERVICE
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SS14_APPROVEMENT_SERVICE)
	public SP approveSS14(SP inSP) throws KSPException {
		try {
			String opType = inSP.getAsString(KSPConstants.SS_PROCESS_TYPE);
			String objid = inSP.getAsStringNotFound("OBJID");
			String countryCode = inSP.getAsString("COUNTRY_CODE");
			String countryDesc = inSP.getAsString("COUNTRY_DESC");
			String englishName = inSP.getAsString("ENGLISH_NAME");
			String shortName = inSP.getAsString("SHORT_NAME");
			String phoneCode = inSP.getAsString("COUNTRY_PHONE_CODE");
			String districtCode = inSP.getAsStringNotFound("DISTRICT_OBJID");

			Session session = HibernateUtil.getSession();

			if (opType.equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				Country newCtry = new Country();
				newCtry.setCountryCode(countryCode);
				newCtry.setCountryDesc(countryDesc);
				newCtry.setCountryPhoneCode(phoneCode);
				newCtry.setEnglishName(englishName);
				newCtry.setShortName(shortName);
				newCtry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(newCtry);
			}
			else {
				Country ctry = session.get(Country.class, objid);

				if (opType.equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
					ctry.setCountryDesc(countryDesc);
					ctry.setCountryPhoneCode(phoneCode);
					ctry.setEnglishName(englishName);
					ctry.setShortName(shortName);
					
					if(StringUtils.isNotBlank(districtCode)) {
						Query<DistrictPostPrices> query = session.createQuery("select dpp from DistrictPostPrices dpp where dpp.districtCode = :dCode ");
						query.setParameter("dCode", Integer.parseInt(districtCode));
						List<DistrictPostPrices> lst = query.list();
						if (!lst.isEmpty()) {
							DistrictPostPrices dpp = lst.get(0);
							ctry.setDistrict(dpp);
						}
					}
					
					session.update(ctry);
				}
				else if (opType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
					ctry.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(ctry);
				}
			}

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	/**
	 * Service Name : SS15_APPROVEMENT_SERVICE
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SS15_APPROVEMENT_SERVICE)
	public SP approveSS15(SP inSP) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String opType              = inSP.getAsString(KSPConstants.SS_PROCESS_TYPE);
			String objid               = inSP.getAsStringNotFound(PARAM_KEY_OBJID);
			String entryMsgFunction    = inSP.getAsStringNotFound(PARAM_KEY_MSG_FUNCTION_FOR_ENTRY_MSG_FUNCTION);
			String approveMsgFunction  = inSP.getAsStringNotFound(PARAM_KEY_MSG_FUNCTION_FOR_APPROVE_MSG_FUNCTION);
			
			if (opType.equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				MsgFuncRelation newMsgFuncRelation = new MsgFuncRelation();
				newMsgFuncRelation.setEntryMsgFunction(entryMsgFunction);
				newMsgFuncRelation.setApproveMsgFunction(approveMsgFunction);
				
				session.save(newMsgFuncRelation);
			}
			else {
				MsgFuncRelation msgFuncRelation = session.get(MsgFuncRelation.class, objid);

				if (opType.equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
					msgFuncRelation.setEntryMsgFunction(entryMsgFunction);
					msgFuncRelation.setApproveMsgFunction(approveMsgFunction);
				}
				else if (opType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) 
					msgFuncRelation.setRecordStatus(KSPConstants.STATUS_DELETED);
				
				session.update(msgFuncRelation);
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Service Name : SS16_APPROVEMENT_SERVICE
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SS16_APPROVEMENT_SERVICE)
	public SP approveSS16(SP inSP) throws KSPException {
		try {
			String opType = inSP.getAsString(KSPConstants.SS_PROCESS_TYPE);
			String currencyCode = inSP.getAsString("CURRENCY_CODE");
			String currencyDesc = inSP.getAsString("CURRENCY_DESC");
			String countryCodeOid = inSP.getAsString("COUNTRY_CODE_OID");
			String currencyOid = inSP.getAsStringNotFound("OBJID");

			Session session = HibernateUtil.getSession();
			if (opType.equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				// Ülke kodu tanımlı olmalıdır.
				Country country = session.get(Country.class, countryCodeOid);
				if (country == null)
					throw new KSPException(TM218_errorCode, "Ülke kodu tanımlı olmalıdır");

				Currency currency = new Currency();
				currency.setCurrencyCode(currencyCode);
				currency.setCurrencyDesc(currencyDesc);
				currency.setCountryCodeOid(countryCodeOid);

				session.save(currency);
				session.flush();
			}
			else {
				Currency currentCurrency = null;
				if (StringUtils.isNotBlank(currencyOid))
					currentCurrency = session.get(Currency.class, currencyOid);

				if (currentCurrency == null)
					throw new KSPException(TM223_errorCode, "Para birimi tanımlı olmalıdır");

				if (opType.equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
					// Ülke kodu tanımlı olmalıdır.
					Country country = session.get(Country.class, countryCodeOid);
					if (country == null)
						throw new KSPException(TM218_errorCode, "Ülke kodu tanımlı olmalıdır");

					currentCurrency.setCurrencyDesc(currencyDesc);
					currentCurrency.setCountryCodeOid(countryCodeOid);
					session.update(currentCurrency);
					session.flush();
				}
				else if (opType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
					currentCurrency.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(currentCurrency);
					session.flush();
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Service Name : SS18_APPROVEMENT_SERVICE
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SS18_APPROVEMENT_SERVICE)
	public SP approveSS18(SP inSP) throws KSPException {
		try {
			String opType = inSP.getAsString(KSPConstants.SS_PROCESS_TYPE);
			String cityCode = inSP.getAsString("CITY_CODE");
			String cityDesc = inSP.getAsString("CITY_DESC");
			String phoneCode = inSP.getAsString("CITY_PHONE_CODE");
			String cityObjid = inSP.getAsStringNotFound("OBJID");

			Session session = HibernateUtil.getSession();

			if (opType.equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				City newCity = new City();
				newCity.setCityCode(cityCode);
				newCity.setCityDesc(cityDesc);
				newCity.setCityPhoneCode(phoneCode);
				session.save(newCity);
			}
			else {
				City currentCity = null;
				if (StringUtils.isNotBlank(cityObjid))
					currentCity = session.get(City.class, cityObjid);

				if (currentCity == null)
					throw new KSPException(TM227_errorCode, "Güncellenmek istenen il kodu tanımlı olmalıdır.");

				if (opType.equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
					currentCity.setCityDesc(cityDesc);
					currentCity.setCityPhoneCode(phoneCode);
					session.update(currentCity);
				}
				else if (opType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
					currentCity.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(currentCity);
				}
			}

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Service Name : SS20_APPROVEMENT_SERVICE
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SS20_APPROVEMENT_SERVICE)
	public SP approveSS20(SP inSP) throws KSPException {
		try {
			String opType = inSP.getAsString(KSPConstants.SS_PROCESS_TYPE);
			String countyOid = inSP.getAsStringNotFound("OBJID");
			String countyCode = inSP.getAsString("COUNTY_CODE");
			String countyDesc = inSP.getAsString("COUNTY_DESC");
			String cityObjid = inSP.getAsString("CITY_OBJID");

			Session session = HibernateUtil.getSession();

			if (opType.equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				County newCounty = new County();
				newCounty.setCountyCode(countyCode);
				newCounty.setCountyDesc(countyDesc);
				newCounty.setCityObjid(cityObjid);
				newCounty.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(newCounty);
			}
			else {
				County currentCounty = session.get(County.class, countyOid);
				if (currentCounty == null)
					throw new KSPException(TM232_errorCode, "Güncellenmek istenen ilçe kodu tanımlı olmalıdır.");

				if (opType.equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
					currentCounty.setCountyDesc(countyDesc);
					currentCounty.setCityObjid(cityObjid);
					session.update(currentCounty);
				}
				else if (opType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
					currentCounty.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(currentCounty);
				}
			}

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * Service Name : SS58_APPROVEMENT_SERVICE
	 * 
	 * @param inSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SS58_APPROVEMENT_SERVICE)
	public SP approveSS58(SP inSP) throws KSPException {
		try {
			String opType = inSP.getAsString(KSPConstants.SS_PROCESS_TYPE);
			String secClassCode = inSP.getAsString("SEC_CLASS_CODE");
			BigDecimal limit = inSP.get("COMM_LIMIT").toBigDecimal();

			Session session = HibernateUtil.getSession();
			Iterator<?> it = null;

			if (opType.equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {

				Query<?> query = session.createQuery("select sc from SecClasses sc " +
						"where sc.secClassCode = :secClassCode ");
				query.setParameter("secClassCode", secClassCode);
				it = query.iterate();
				if (!it.hasNext()) {
					throw new KSPException(H089_errorCode,
							"Kıymet Türü + bakiye limiti'ne ait KIYMET TÜRÜ_BAKİYE LİMİTİ tablosunda kayıt olmalıdır.");
				}
				SecClasses newSc = (SecClasses) it.next();
				newSc.setSecClassCode(secClassCode);
				newSc.setCommLimit(limit);
				newSc.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.update(newSc);
			}
			else {
				// Kıymet Türü kodu tanımlı olmalıdır.
				session = HibernateUtil.getSession();
				Query<?> query = session.createQuery("select sc from SecClasses sc " +
						"where sc.secClassCode = :secClassCode ");
				query.setParameter("secClassCode", secClassCode);
				it = query.iterate();
				if (!it.hasNext()) {
					throw new KSPException(H089_errorCode, "Kıymet Türü + bakiye limiti'ne ait KIYMET TÜRÜ_BAKİYE LİMİTİ tablosunda kayıt olmalıdır.");
				}
				SecClasses secClass = (SecClasses) it.next();
				if (opType.equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
					secClass.setSecClassCode(secClassCode);
					secClass.setCommLimit(limit);
					session.update(secClass);
				}
				else if (opType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
					secClass.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(secClass);
				}
			}

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.SS62_APPROVEMENT_SERVICE)
	public SP approveSS62(SP inSP) throws KSPException {
		try {
			String opType = inSP.getAsString(KSPConstants.SS_PROCESS_TYPE);
			Session session = HibernateUtil.getSession();
			String mbrId = inSP.getAsStringNotFound("MBR_NO");
			String regNo = inSP.getAsStringNotFound("REG_NO");
			String objid = inSP.getAsStringNotFound("OBJID");
			String regNoOid = "";
			String mbrIdOid = "";

			if (opType.equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {

				if (StringUtils.isNotEmpty(mbrId)) {
					SP mbr = CommonProcessUtil.getMemberSP(mbrId, "");
					mbrIdOid = mbr.getAsString("MBR_OID");
				}
				if (StringUtils.isNotEmpty(regNo)) {
					SP reg = CommonProcessUtil.getInvestorSP(regNo, "");
					regNoOid = reg.getAsString("INV_OID");

				}
				NotifExemption newExemption = new NotifExemption();
				newExemption.setOpStat(KSPConstants.ONAY);
				newExemption.setMbrIdOid(mbrIdOid);
				newExemption.setRegNoOid(regNoOid);
				newExemption.setState(KSPConstants.OP_STAT_AKTIF);
				newExemption.setMsgIdOid(inSP.getAsString(CommonProcessConstants.CP_PARAM_KEY_SERVICE_MESSAGE_ID_OID));
				session.save(newExemption);
				session.flush();
			}
			else if (opType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
				NotifExemption exemption = session.get(NotifExemption.class, objid);
				exemption.setOpStat(KSPConstants.OP_STAT_IPTAL);
				session.update(exemption);
				session.flush();
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.SS72_APPROVEMENT_SERVICE)
	public SP approveSS72(SP inSP) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String opType = inSP.getAsString(KSPConstants.SS_PROCESS_TYPE);
			String opStat = inSP.getAsStringNotFound("OP_STAT");
			String registryNo = inSP.getAsStringNotFound("REG_NO");
			String registryInsertDate = inSP.getAsStringNotFound("REGISTRY_INSERT_DATE");
			String registryDeleteDate = inSP.getAsStringNotFound("REGISTRY_DELETE_DATE");

			if (opType.equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				NewAccountNotif newAccountNotif = new NewAccountNotif();
				newAccountNotif.setOpStat(KSPConstants.OP_STAT_AKTIF);
				newAccountNotif.setInvestor(new NewAccountNotif().getInvestorByRegNo(registryNo));
				if (StringUtils.isNotBlank(registryInsertDate))
					newAccountNotif.setRegistryInsertDate(new MKKDateTime(registryInsertDate).getTime());

				if (StringUtils.isNotBlank(registryDeleteDate))
					newAccountNotif.setRegistryDeleteDate(new MKKDateTime(registryDeleteDate).getTime());

				session.save(newAccountNotif);
				session.flush();
			}
			else {
				String objid = inSP.getAsStringNotFound("OBJID");

				NewAccountNotif newAccountNotif = session.get(NewAccountNotif.class, objid);

				if (opType.equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
					newAccountNotif.setOpStat(opStat);
					newAccountNotif.setInvestor(new NewAccountNotif().getInvestorByRegNo(registryNo));
					if (StringUtils.isNotBlank(registryInsertDate))
						newAccountNotif.setRegistryInsertDate(new MKKDateTime(registryInsertDate).getTime());

					if (StringUtils.isNotBlank(registryDeleteDate))
						newAccountNotif.setRegistryDeleteDate(new MKKDateTime(registryDeleteDate).getTime());

					session.save(newAccountNotif);
					session.flush();
				}
				else if (opType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
					newAccountNotif.setOpStat(KSPConstants.OP_STAT_PASIF);
					session.update(newAccountNotif);
					session.flush();
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

}