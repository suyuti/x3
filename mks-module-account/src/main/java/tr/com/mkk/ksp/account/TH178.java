package tr.com.mkk.ksp.account;

import java.math.BigDecimal;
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
import tr.com.mkk.ksp.account.orm.TempInvWithoutAccount;
import tr.com.mkk.ksp.account.orm.TempInvestor;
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
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Account)
public class TH178 implements KSPConstants {

	/**
	 * Adres Eşleştirme Motoru
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH178_ENGINE_PROCESS)
	public SP processAddressMatchings(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			int maxQueryCount = Integer.parseInt(spIn.getAsString("MAX_QUERY_COUNT"));
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("TH178_PACKAGE_SIZE", "10").getKeyValue());

			SP messageSp = AccountUtil.call_ACCESS_CONTROL_PROCESS_MESSAGE(AccountConstants.PURPOSE_TH178_ADDRESS_MATCHING,
					KSPConstants.MKK_BATCH_USER,
					KSPConstants.MKK_CODE,
					KSPConstants.HESAP,
					String.valueOf(BaseConstants.CHANNEL_INTERNAL));

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT TEMP_ADDRESSES_OID ");
			queryBuilder.append("  FROM (SELECT A.OBJID TEMP_ADDRESSES_OID, A.ENTRY_DATE");
			queryBuilder.append("          FROM TEMP_ADDRESSES A, TEMP_INVESTORS I");
			queryBuilder.append("         WHERE A.TEMP_INVESTOR_OID = I.OBJID AND A.ADNKS_CHECK = :adnksCheck AND I.INV_STAT IN (:invStats)");
			queryBuilder.append("           AND A.RECORD_STATUS = 'A' AND I.RECORD_STATUS = 'A' AND A.PACKAGE_ID IS NULL AND A.REGISTRY_NO_OID IS NULL");
			queryBuilder.append("  UNION ALL ");
			queryBuilder.append("        SELECT A.OBJID TEMP_ADDRESSES_OID, A.ENTRY_DATE ");
			queryBuilder.append("          FROM TEMP_ADDRESSES A, TEMP_INV_WITHOUT_ACCOUNT I ");
			queryBuilder.append("         WHERE A.TEMP_INV_WO_ACC_OID = I.OBJID AND A.ADNKS_CHECK = :adnksCheck AND I.INV_STAT IN (:invStats)");
			queryBuilder.append("           AND A.RECORD_STATUS = 'A' AND I.RECORD_STATUS = 'A' AND A.PACKAGE_ID IS NULL AND A.REGISTRY_NO_OID IS NULL)");
			queryBuilder.append(" ORDER BY ENTRY_DATE ");

			Query<String> query = session.createSQLQuery(queryBuilder.toString());
			query.setParameter("adnksCheck", KSPConstants.ADRESS_ADNKS_YES);
			query.setParameterList("invStats", new String[] { KSPConstants.MERNIS_KABUL, KSPConstants.MERNIS_RED });

			query.setMaxResults(maxQueryCount);

			List<String> tempAddressList = query.list();

			spIn.put(KSPConstants.JOB_QUERY_SIZE, tempAddressList.size());

			if (tempAddressList.size() == 0) {
				MkkLogger.log(MkkLevel.INFO, "processAddressMatchings >> işlenecek kayıt bulunamadı");
				return new SP();
			}

			PackageUtil.doObjidPackaging(tempAddressList,
					packageSize,
					messageSp,
					AccountConstants.PURPOSE_TH178_ADDRESS_MATCHING,
			        JMSConstants.WEBLOGIC_JMS_ADDRESS_QUEUENAME,
					MksServiceEnum.ACCOUNT_TH178_PROCESS_PACKAGES,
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
	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH178_PROCESS_PACKAGES)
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
			SP serviceSP = new SP(spIn); // messageSP
			serviceSP.setServiceName(MksServiceEnum.ACCOUNT_TH178_PROCESS_ADDRESS_MATCHING);

			Session session = HibernateUtil.getSession();

			String innerLogPrefix = "";
			for (int i = 0; i < tempAddressOidList.size(); i++) {
				try {
					tempAddressOid = (String) tempAddressOidList.get(i);
					innerLogPrefix = logPrefix + " tempAddressOid [ " + tempAddressOid + " ] >> ";

					serviceSP.put("TEMP_ADDRESS_OID", tempAddressOid);
					ServiceExecuter.executeInNewTx(serviceSP);

					MkkLogger.log(MkkLevel.INFO, innerLogPrefix + "işlem başarıyla tamamlandı.");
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
	 * TempAddress bazında adres eşleştirme işlemi yapar
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH178_PROCESS_ADDRESS_MATCHING)
	public SP processAddressMatching(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String tempAddressOid = spIn.getAsStringNotFound("TEMP_ADDRESS_OID");
			TempAddress tempAddress = session.get(TempAddress.class, tempAddressOid);

			String logPrefix = "processAddressMatching [ " + tempAddress.getObjid() + " ] >> ";

			// MKS2-6048
			if (tempAddress.getTempInvestor() != null && tempAddress.getTempInvestor().getInvStat().equals(KSPConstants.MERNIS_RED)
			        || tempAddress.getTempInvWithoutAccount() != null && tempAddress.getTempInvWithoutAccount().getInvStat().equals(KSPConstants.MERNIS_RED)) {
				tempAddress.setAdnksCheck(KSPConstants.ADDRESS_ADNKS_RED);
				session.update(tempAddress);
				session.flush();

				MkkLogger.log(MkkLevel.INFO, logPrefix + "TempInvestor invStat = MR, AdnksCheck degeri R yapildi.");
				return null;
			}

			BigDecimal mernis = BigDecimal.ZERO;
			int registryNo = 0;
			String memberOid = "";
			Investor investor = null;
			TempInvestor tempInvestor = tempAddress.getTempInvestor();
			TempInvWithoutAccount tempInvWithoutAccount = tempAddress.getTempInvWithoutAccount();

			if (tempInvestor != null) {
				memberOid = new MemberModel().findByMbrId(tempInvestor.getAccMbr().getMbrId()).getObjid();
				mernis = tempInvestor.getMernis();
				registryNo = tempInvestor.getRegistryNo();
			}
			else if (tempInvWithoutAccount != null) {
				memberOid = tempInvWithoutAccount.getMember().getObjid();
				mernis = tempInvWithoutAccount.getMernis();
			}
			else {
				MkkLogger.log(MkkLevel.WARN, logPrefix + "TempInvestor ve TempInvWithoutAccount bilgileri boş !");
				return null;
			}

			if (tempInvestor != null) {
				if (mernis.compareTo(BigDecimal.ZERO) != 0)
					investor = AccountUtil.getInvestorByMernis(mernis);
				else
					investor = AccountUtil.getInvestorByRegNo(String.valueOf(registryNo));
			}
			else if (tempInvWithoutAccount != null) {
				investor = AccountUtil.getInvestorByMernis(mernis);
			}

			if (investor == null || !(investor.getForeignFlg().equals(KSPConstants.UYRUK_YERLI) && investor.getGercekTuzel().equals(KSPConstants.KIMLIK_GERCEK))) {
				if (investor == null)
					MkkLogger.log(MkkLevel.WARN, logPrefix + "Yatırımcı bilgisi bulunamadı ! Mernis : " + mernis + " RegistryNo : " + registryNo);
				else
					MkkLogger.log(MkkLevel.WARN, logPrefix + "Investor: " + investor.getObjid() + "Yerli+Gercek olmadigi icin Adnks_Check = N yapildi.");

				tempAddress.setAdnksCheck(KSPConstants.ADRESS_ADNKS_NO);
				tempAddress.setQueryMernis(mernis);
				session.update(tempAddress);
				session.flush();
				return null;
			}
			else
				MkkLogger.log(MkkLevel.INFO, logPrefix + "Investor : " + investor.getObjid() + " Mernis : " + investor.getMernis());

			tempAddress.setQueryMernis(investor.getMernis());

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

				if (StringUtils.isBlank(tempAddress.getErrorDesc())) { // First error >> give 1 more chance
					tempAddress.setErrorDesc(kspExc.getMessage());
					tempAddress.setPackageId(null);
				}
				else { // Second error >> set to Error
					tempAddress.setErrorDesc(kspExc.getMessage());
					tempAddress.setAdnksCheck(KSPConstants.ADRESS_ADNKS_ERROR);
				}

				session.update(tempAddress);
				session.flush();
				return null;
			}

			if (addressSP.getSize("ADDRESS_LIST") > 0) {
				// Update tempAddress
				updateTempAddress(tempAddress, new SP().putAll(addressSP.getRow("ADDRESS_LIST", 0)));

				MkkLogger.log(MkkLevel.INFO, logPrefix + "TempAddress kaydi güncellendi.");

				// Create new address
				TH26.saveOrUpdateAddress(investor, tempAddress, memberOid);

				MkkLogger.log(MkkLevel.INFO, logPrefix + "yeni adres oluşturuldu.");

				if (tempInvestor != null) {
					if (tempInvestor.getPartnerPct().compareTo(new BigDecimal(100)) == 0) {
						// Delete TempInvestor
						tempInvestor.setRecordStatus(STATUS_DELETED);
						session.update(tempInvestor);

						// Delete TempAddress
						tempAddress.setRecordStatus(STATUS_DELETED);
						session.update(tempAddress);

						session.flush();
					}
					else {
						checkJointAccounts(logPrefix, tempInvestor);
					}
				}
			}
			else {
				MkkLogger.log(MkkLevel.INFO, logPrefix + "Mernisten gelen adres bilgisi boş !");

				tempAddress.setAdnksCheck(KSPConstants.ADDRESS_ADNKS_EMPTY);
				tempAddress.setErrorDesc("ADRES_BOS");
				session.update(tempAddress);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	private static TempAddress updateTempAddress(TempAddress tempAddress, SP addressSP) throws KSPException {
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

			tempAddress.setPostalCode("");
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

	@SuppressWarnings("unchecked")
	private static void checkJointAccounts(String logPrefix, TempInvestor tempInvestor) throws KSPException {
		try {

			MkkLogger.log(MkkLevel.INFO, logPrefix + "checkJointAccounts ! TempInvestor: " + tempInvestor.getObjid());

			Session session = HibernateUtil.getSession();

			StringBuilder sb = new StringBuilder("");

			sb.append(" SELECT ta.objid ");
			sb.append(" FROM TEMP_ADDRESSES ta, ");
			sb.append(" TEMP_INVESTORS ti, ");
			sb.append(" TEMP_ACCS_IN_MBRS taim ");
			sb.append(" WHERE     TA.RECORD_STATUS = 'A' ");
			sb.append(" AND TI.RECORD_STATUS = 'A' ");
			sb.append(" AND TA.TEMP_INVESTOR_OID = TI.OBJID ");
			sb.append(" AND TI.TEMP_ACC_ID_OID = TAIM.OBJID ");
			sb.append(" AND TI.TEMP_ACC_ID_OID = :TEMP_ACC_ID_OID ");

			Query<String> query = session.createSQLQuery(sb.toString());
			query.setParameter("TEMP_ACC_ID_OID", tempInvestor.getAccMbr().getObjid());

			List<String> tempAddressList = query.list();
			for (String tempAddressOid : tempAddressList) {
				TempAddress tempAddress = session.get(TempAddress.class, tempAddressOid);
				if (!(tempAddress.getAdnksCheck().equals(KSPConstants.ADRESS_ADNKS_OK) || tempAddress.getAdnksCheck().equals(KSPConstants.ADRESS_ADNKS_NO))) {
					MkkLogger.log(MkkLevel.INFO, logPrefix + "Adres eslestirme bekleyen kayit var ! TempAddressOid: " + tempAddress.getObjid() + " Adnks: " + tempAddress.getAdnksCheck());
					return;
				}

				if (!tempAddress.getTempInvestor().getInvStat().equals(KSPConstants.MERNIS_KABUL) || !tempAddress.getTempInvestor().getMaliyeStat().equals(KSPConstants.MERNIS_KABUL)) {
					MkkLogger.log(MkkLevel.INFO, logPrefix + "MK statusunde olmayan kayit var ! TempAddressOid: " + tempAddress.getObjid());
					return;
				}
			}

			MkkLogger.log(MkkLevel.INFO, logPrefix + "Tum TempInvestor kayitlari siliniyor...");

			for (String tempAddressOid : tempAddressList) {
				TempAddress tempAddress = session.get(TempAddress.class, tempAddressOid);
				// Delete tempInvestor
				tempAddress.getTempInvestor().setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(tempAddress.getTempInvestor());

				// Delete tempAddress
				tempAddress.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(tempAddress);
			}

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void refuseAdnksCheckForTempAddresses(TempInvestor tempInvestor) throws Exception {
		if (tempInvestor.getAddress() != null && tempInvestor.getAddress().size() > 0) {
			for (TempAddress tempAddress : tempInvestor.getAddress()) {
				tempAddress.setAdnksCheck(KSPConstants.ADDRESS_ADNKS_RED);
				MkkLogger.log(MkkLevel.INFO, "[ " + tempAddress.getObjid() + " ] AdnksCheck degeri R yapildi. (MR)");
			}
		}
	}
}