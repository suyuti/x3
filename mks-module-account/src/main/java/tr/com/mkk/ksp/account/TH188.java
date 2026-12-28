package tr.com.mkk.ksp.account;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.internal.AddressUtil;
import tr.com.mkk.ksp.account.mernis.MernisConstants;
import tr.com.mkk.ksp.account.orm.Country;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CountryModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Account)
public class TH188 implements KSPConstants {

	/**
	 * TH34 Süreci tarafından oluşturulan kayıtlar için ADNKS sorgusu yapar
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH188_ENGINE_PROCESS)
	public SP engineProcess(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			int maxQueryCount = Integer.parseInt(spIn.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("TH188_PACKAGE_SIZE", "100").getKeyValue());

			SP messageSp = AccountUtil.call_ACCESS_CONTROL_PROCESS_MESSAGE(AccountConstants.PURPOSE_TH188_PROCESS_UPDATE_ADDRESS,
					KSPConstants.MKK_BATCH_USER,
					KSPConstants.MKK_CODE,
					KSPConstants.HESAP,
					String.valueOf(BaseConstants.CHANNEL_INTERNAL));

			Query<String> query = session.createQuery("select objid from TempAddress where adnksCheck = 'Y' and packageId is null and investor is not null order by entryDate");
			query.setMaxResults(maxQueryCount);

			List<String> tempAddressList = query.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, tempAddressList.size());

			if (tempAddressList.size() == 0) {
				return new SP();
			}

			PackageUtil.doObjidPackaging(tempAddressList,
					packageSize,
					messageSp,
			        AccountConstants.PURPOSE_TH188_PROCESS_UPDATE_ADDRESS,
			        JMSConstants.WEBLOGIC_JMS_ADDRESS_QUEUENAME,
			        MksServiceEnum.ACCOUNT_TH188_PROCESS_PACKAGES,
					TempAddress.class,
					true);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Paketleri İşler
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH188_PROCESS_PACKAGES)
	public SP processPackages(SP spIn) throws KSPException {
		String logPrefix = "";
		SP spOut = new SP();
		try {
			String packageOid = spIn.getAsString("PROCESS_PACKAGE_OID");
			logPrefix = "processPackages : packageOid [ " + packageOid + " ] >> ";

			List<?> tempAddressOidList = null;
			try {
				tempAddressOidList = (List<?>) PackageUtil.getPackageContent(packageOid);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, logPrefix + "paket verisi alinamadi !!", e);
				PackageUtil.clearTablePackageOid(TempAddress.class, packageOid);
				spOut.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
				spOut.put("ERROR_CODE", ErrorConstants.PKG01_errorCode);
				return spOut;
			}

			String tempAddressOid = "";
			Session session = HibernateUtil.getSession();

			SP serviceSP;
			String innerLogPrefix = "";
			for (int i = 0; i < tempAddressOidList.size(); i++) {
				try {
					serviceSP = new SP(spIn); // messageSP
					serviceSP.setServiceName(MksServiceEnum.ACCOUNT_TH188_UPDATE_ADNKS_ADDRESS);

					tempAddressOid = (String) tempAddressOidList.get(i);
					innerLogPrefix = logPrefix + " tempAddressOid [ " + tempAddressOid + " ] >> ";

					serviceSP.put("TEMP_ADDRESS_OID", tempAddressOid);
					ServiceExecuter.executeInNewTx(serviceSP);

				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, innerLogPrefix + " Hata alındı !", e);

					try {
						String stackTrace = Tools.stackTraceToString(e);
						TempAddress tempAddress = session.get(TempAddress.class, tempAddressOid);
						tempAddress.setAdnksCheck(KSPConstants.ADRESS_ADNKS_ERROR);
						tempAddress.setErrorDesc((stackTrace.length() > 1000) ? stackTrace.substring(0, 1000) : stackTrace);

						session.update(tempAddress);
						session.flush();
					}
					catch (Exception e2) {
						MkkLogger.log(MkkLevel.WARN, innerLogPrefix + " TempAddress kaydi guncellenirken hata alindi! ", e2);
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * TempAddress bazında adres sorgulama işlemi yapar
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH188_UPDATE_ADNKS_ADDRESS)
	public SP processUpdateAdnksAddress(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String tempAddressOid = spIn.getAsStringNotFound("TEMP_ADDRESS_OID");
			TempAddress tempAddress = session.get(TempAddress.class, tempAddressOid);

			String logPrefix = "processUpdateAdnksAddress [ " + tempAddress.getObjid() + " ] >> ";

			String memberOid = tempAddress.getMember().getObjid();
			Investor investor = tempAddress.getInvestor();

			MkkLogger.log(MkkLevel.INFO, logPrefix + "Investor : " + investor.getObjid() + " Mernis : " + investor.getMernis());

			// Get adnks addresses from kps webservice
			SP addressSP = null;
			try {
				SP serviceSP = new SP();
				serviceSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ADNKS_ADDRESS_INFO_LIST);
				serviceSP.putAll(spIn);
				serviceSP.put("TCKN", String.valueOf(investor.getMernis()));
				serviceSP.put("BIRTH_DATE", investor.getBirthDate());
				addressSP = ServiceExecuter.execute(serviceSP);
			}
			catch (KSPException kspExc) {
				MkkLogger.log(MkkLevel.INFO, logPrefix + "Adres bilgisi sorgulanirken hata alindi. Hata : " + kspExc.getMessage());

				if (StringUtils.isBlank(tempAddress.getErrorDesc())) { // First error >> give 1 chance
					tempAddress.setErrorDesc(kspExc.getMessage());
					tempAddress.setPackageId(null);
				}
				else { // Second error >> set to Error
					tempAddress.setErrorDesc(kspExc.getMessage());
					tempAddress.setAdnksCheck(KSPConstants.ADRESS_ADNKS_ERROR);
				}

				session.update(tempAddress);
				session.flush();

				makeErrorNotif(spIn, kspExc);

				return null;
			}

			if (addressSP.getSize("ADDRESS_LIST") > 0) {
				// Update tempAddress
				updateTempAddress(tempAddress, new SP().putAll(addressSP.getRow("ADDRESS_LIST", 0)));

				MkkLogger.log(MkkLevel.INFO, logPrefix + "TempAddress kaydi güncellendi.");

				// Create new address
				TH26.saveOrUpdateAddress(investor, tempAddress, memberOid);

				MkkLogger.log(MkkLevel.INFO, logPrefix + "yeni adres oluşturuldu.");

				// Make notification
				spIn.remove(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID);
				spIn.put(KSPConstants.MESSAGE_PARAM_PURPOSE, AccountConstants.PURPOSE_TH188_UPDATE_ADRESS_ADNKS_CONFIRM);
				AccountUtil.makeNotification(spIn, null, null, true);
			}
			else {
				MkkLogger.log(MkkLevel.INFO, logPrefix + "Mernisten gelen adres bilgisi boş !");

				tempAddress.setAdnksCheck(KSPConstants.ADDRESS_ADNKS_EMPTY);
				tempAddress.setErrorDesc("ADRES_BOS");
				session.update(tempAddress);
				session.flush();

				spIn.put("NOTIF_DETAIL", "ADDRESS_ADNKS_EMPTY");
				makeErrorNotif(spIn, null);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	private TempAddress updateTempAddress(TempAddress tempAddress, SP addressSP) throws KSPException {
		try {
			if (addressSP.getAsString("ADDRESS_LOCATION_TYPE").equals(MernisConstants.ADDRESS_LOCATION_TYPE_DOMESTIC)) { // Yerli
				tempAddress.setCountryCode(KSPConstants.TURKIYE);
				tempAddress.setCityIdOId(AccountUtil.getCityByCode(addressSP.getAsString("CITY_CODE")).getObjid());
				tempAddress.setTownship(addressSP.getAsString("COUNTY_CODE"));
				tempAddress.setWardCode(addressSP.getAsString("DISTRICT_CODE"));
				tempAddress.setStreetCode(addressSP.getAsString("STREET_CODE"));
				tempAddress.setStreetDesc(addressSP.getAsString("STREET_NAME"));
				tempAddress.setOpenAddress(AddressUtil.generateOpenAddress(addressSP));
			}
			else {
				Country country = new CountryModel().findByMernisCountryNo(addressSP.getAsString("COUNTRY_CODE"));
				if (country == null)
					MkkLogger.log(MkkLevel.WARN, addressSP.getAsString("COUNTRY_CODE") + " icin gecerli ulke bulunamadi");
				else
					tempAddress.setCountryCode(country.getCountryCode());

				tempAddress.setCityName(addressSP.getAsString("CITY_NAME"));
				tempAddress.setOpenAddress(addressSP.getAsString("OPEN_ADDRESS"));
				tempAddress.setCountyCodeOId("");
				tempAddress.setCityIdOId("");
				tempAddress.setTownship("");
				tempAddress.setWardCode("");
				tempAddress.setStreetCode("");
				tempAddress.setStreetDesc("");
			}

			tempAddress.setAddressNo(addressSP.getAsString("ADDRESS_NO"));
			tempAddress.setAdnksCheck(KSPConstants.ADRESS_ADNKS_OK);

			Session session = HibernateUtil.getSession();
			session.update(tempAddress);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return tempAddress;
	}

	private void makeErrorNotif(SP spIn, Throwable t) throws KSPException {
		// Make notification
		spIn.remove(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID);
		spIn.put(KSPConstants.MESSAGE_PARAM_PURPOSE, AccountConstants.PURPOSE_TH188_UPDATE_ADRESS_ADNKS_ERROR);
		AccountUtil.makeNotification(spIn, null, t, true);
	}

}