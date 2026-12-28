package tr.com.mkk.ksp.accesscontrol.internal;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BLOCKAGE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHANNEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CREATOR_CHANNEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CRI_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CURRENT_REG_NO_PASSWD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EDEVLET_LOGIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXPLANATION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EYAT_CHANNEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAILED_LOGIN_TRIAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FULL_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GREETING_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INVESTOR_PASSWORD_INFO_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_EDEVLET_LOGIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_EYAT_USER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_IVR_USER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_KFS_USER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KFS_LOGIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KFS_USER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOGIN_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOGIN_IP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOGIN_LOG_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOGIN_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOGIN_STATUS_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_CHANNEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_GREETING_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_REGISTRY_NO_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_REG_NO_CONFIRMATION_PASSWD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_REG_NO_PASSWD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_GREETING_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_REGISTRY_NO_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PASSWORD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PASSWORD_BLOCKAGE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PASSWORD_LOG_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PASSWORD_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_NO_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EYATIRIMCI_TEST_USER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RESULT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_KFS_USER;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OLD_REGISTRY_NO_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OLD_REG_NO_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REGISTRY_NO_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TAX_NO;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.InvestorLoginLog;
import tr.com.mkk.ksp.accesscontrol.orm.InvestorPasswordInfo;
import tr.com.mkk.ksp.accesscontrol.orm.InvestorPasswordInfoLog;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.Base64Util;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.enums.InvestorLoginStatus;
import tr.com.mkk.ksp.common.enums.InvestorPasswordOpType;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MessageChannelModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;


@Component(name = MksComponent.AccessControl)
public class InvestorAccessControlUtil implements KSPConstants {
	
	private static final String REGISTRY_NUMBER_MUST_BE_DEFINED = "Sicil Numarası yatırımcı listesinde tanımlı olmalıdır.";
	private static final String ENTERED_INCORRECTLY_INFORMATION = "Hatalı giriş yaptınız lütfen bilgilerinizi tekrar giriniz.";
	private static final String ENTERED_INCORRECTLY_PASSWORD 	= "Şifreniz 5 kez hatalı girildiğinden pasif hale gelmiştir. MKK'ya başvurunuz.";
	private static final String MERNIS_NUMBER_SHOULD_NUMERICAL	= "Mernis numarası 11 hane uzunluğunda nümerik değerler içermelidir.";

	/**
	 * 
	 * @param 	sp
	 * @return
	 * @throws 	KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.EYATIRIMCI_AUTHENTICATE_INVESTOR)
	public SP authenticateInvestor(SP sp) throws KSPException {
		SP spOut = new SP();
		try {
			String msgIdOid 	= sp.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			String msgChannel 	= sp.getAsString(PARAM_KEY_MSG_CHANNEL);
			String eyatChannel 	= sp.getAsStringNotFound(PARAM_KEY_CHANNEL);
			String taxNo		= sp.getAsStringNotFound(PARAM_KEY_TAX_NO);
			String mernis 		= sp.getAsStringNotFound(PARAM_KEY_MERNIS);
			String registryNo 	= sp.getAsStringNotFound(PARAM_KEY_REGISTRY_NO);
			String password 	= sp.getAsString(PARAM_KEY_PASSWORD);
			String ipAddress 	= sp.getAsStringNotFound(PARAM_KEY_LOGIN_IP);
			
			boolean isKfsUser = false;
			if(sp.existsAndNotBlank(PARAM_KEY_IS_KFS_USER)) {
				isKfsUser = sp.get(PARAM_KEY_IS_KFS_USER).toBoolean();
			}

			if (StringUtils.isEmpty(registryNo) && StringUtils.isEmpty(mernis) && StringUtils.isEmpty(taxNo))
				throw new KSPException(ErrorConstants.YT021_errorCode, "Sicil No, TCKN veya Vergi No parametrelerinden biri dolu olmalıdır");

			Investor investorInfo = getInvestorInfo(registryNo, mernis, taxNo);
			if (investorInfo == null)
				throw new KSPException(ErrorConstants.Y123_errorCode, REGISTRY_NUMBER_MUST_BE_DEFINED);

			// Reset with real value for generating hashed password
			registryNo = String.valueOf(investorInfo.getRegistryNo());
			String registryNoOid = investorInfo.getObjid();

			Session session = HibernateUtil.getSession();

			InvestorPasswordInfo invPasswordInfo = getInvestorPasswordInfo(registryNoOid);

			// PasswordInfo exists
			if (invPasswordInfo != null) {
				// Password has been blocked, log and throw exception
				if (invPasswordInfo.getPasswordStatus().equals(KSPConstants.PASSIVE)) {
					logInvestorLogin(registryNoOid, InvestorLoginStatus.BLOCKED, invPasswordInfo.getFailedLoginTrial(), ipAddress, msgIdOid, isKfsUser, eyatChannel);
					throw new KSPException(ErrorConstants.YT001_errorCode, ENTERED_INCORRECTLY_PASSWORD);
				}

				// Verify Investor Password
				if (verifyInvestorPassword(invPasswordInfo.getPassword(), password, registryNo)) {
					boolean updatePasswordInfo = false;

					// Password has been verified
					spOut.put(PARAM_KEY_RESULT, true);
					spOut.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode); // For IVR
					if (invPasswordInfo.getFailedLoginTrial() != 0) {
						int failedLoginTrial = invPasswordInfo.getFailedLoginTrial();
						invPasswordInfo.setFailedLoginTrial(0);
						updatePasswordInfo = true;
						spOut.put(PARAM_KEY_EXPLANATION, "Şifreniz daha önce " + failedLoginTrial + " kez yanlış girilmiştir");
					}
					else
						spOut.put(PARAM_KEY_EXPLANATION, "");

					if (msgChannel.equals(String.valueOf(BaseConstants.CHANNEL_IVR))) {
						if(!invPasswordInfo.isIvrUser()) {
							invPasswordInfo.setIvrUser(true);
							updatePasswordInfo = true;	
						}
					} // EYatimci >> EYAT, IOS, Android 
					else if (!invPasswordInfo.isEyatirimciUser()) {
					
						invPasswordInfo.setEyatirimciUser(true);
						updatePasswordInfo = true;
						// Add log INVESTOR_PASSWORD_INFOS
						SP passwordLogSP = new SP();
						passwordLogSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ADD_INVESTOR_PASSWORD_INFO_LOG);
						passwordLogSP.put(PARAM_KEY_REGISTRY_NO_OID, registryNoOid);
						passwordLogSP.put(PARAM_KEY_EYAT_CHANNEL, eyatChannel);
						passwordLogSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, msgIdOid);
						passwordLogSP.put(PARAM_KEY_OP_TYPE, KSPConstants.ADRES_WEB);
						ServiceExecuter.execute(passwordLogSP);
					}

					if (isKfsUser != invPasswordInfo.isKfsUser()) {
						invPasswordInfo.setKfsUser(isKfsUser);
						updatePasswordInfo = true;
					}

					if (updatePasswordInfo) {
						session.update(invPasswordInfo);
						session.flush();
					}

					logInvestorLogin(registryNoOid, InvestorLoginStatus.SUCCEEDED, 0, ipAddress, msgIdOid, isKfsUser, eyatChannel);
				}
				else {
					// Password is wrong !
					List<String> exceptedEYatirimciTestUserList=Arrays.asList(CacheUtil.getGeneralParamValue("EYAT_AUTH_INV_EXCP_RGTRY", ""));
					SP failedLoginSP = new SP();
					if(exceptedEYatirimciTestUserList.contains(registryNo) && 
					   invPasswordInfo.isEyatirimciUser() && 
					   msgChannel.equals(String.valueOf(BaseConstants.CHANNEL_EYATIRIMCI))) 
					{
						failedLoginSP.put(PARAM_KEY_EYATIRIMCI_TEST_USER, PARAM_KEY_EYATIRIMCI_TEST_USER);
					}
					failedLoginSP.put(PARAM_KEY_REGISTRY_NO_OID, registryNoOid);						
					failedLoginSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_FAILED_LOGIN);
					ServiceExecuter.executeInNewTx(failedLoginSP);

					int failedLoginTrial = invPasswordInfo.getFailedLoginTrial() + 1;
					logInvestorLogin(registryNoOid,
							(failedLoginTrial >= AccessControlConstants.LOGIN_MAX_TRY_COUNT ? InvestorLoginStatus.BLOCKED : InvestorLoginStatus.FAILED),
							failedLoginTrial,
							ipAddress,
					        msgIdOid,
					        isKfsUser,
					        eyatChannel);

					if (failedLoginTrial >= AccessControlConstants.LOGIN_MAX_TRY_COUNT && !exceptedEYatirimciTestUserList.contains(registryNo))
						throw new KSPException(ErrorConstants.YT001_errorCode, ENTERED_INCORRECTLY_PASSWORD);

					throw new KSPException(ErrorConstants.YT002_errorCode, ENTERED_INCORRECTLY_INFORMATION);
				}
			}
			else { // PasswordInfo not exists
				logInvestorLogin(registryNoOid, InvestorLoginStatus.INVALID, 1, ipAddress, msgIdOid, isKfsUser, eyatChannel);
				throw new KSPException(ErrorConstants.YT002_errorCode, ENTERED_INCORRECTLY_INFORMATION);
			}
		}
		catch (Exception e) {
			// IVR a sadece YT002 hatasi donuyoruz.
			KSPException kspExc = new KSPException(e);
			if (sp.getAsString(PARAM_KEY_MSG_CHANNEL).equals(String.valueOf(BaseConstants.CHANNEL_IVR))
					&& (kspExc.getCode().equals(ErrorConstants.YT021_errorCode) || kspExc.getCode().equals(ErrorConstants.Y123_errorCode)))
				ExceptionHandler.throwException(new KSPException(ErrorConstants.YT002_errorCode, ENTERED_INCORRECTLY_INFORMATION));

			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * 
	 * @param 	spIn
	 * @return
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.EYATIRIMCI_ADD_INVESTOR_LOGIN_LOG)
	public SP addInvestorLoginLogWithoutAuth(SP spIn) throws KSPException {
		try {
			boolean result = !spIn.existsAndNotBlank(PARAM_KEY_MERNIS); 
			if(result || !isNumericForMernis(spIn.getAsString(PARAM_KEY_MERNIS)))
				throw new KSPException(ErrorConstants.TM674_errorCode, MERNIS_NUMBER_SHOULD_NUMERICAL);

			Session session = HibernateUtil.getSession();

			BigDecimal mernis 		= spIn.get(PARAM_KEY_MERNIS).toBigDecimal();
			Boolean isKfsUser 		= spIn.get(PARAM_KEY_IS_KFS_USER).toBoolean();
			Boolean isEDevletLogin 	= spIn.get(PARAM_KEY_IS_EDEVLET_LOGIN).toBoolean();
			String loginIP 			= spIn.getAsStringNotFound(PARAM_KEY_LOGIN_IP);
			String eyatChannel 		= spIn.getAsStringNotFound(PARAM_KEY_CHANNEL);

			InvestorLoginLog loginLog = new InvestorLoginLog();
			loginLog.setMernis			(mernis);
			loginLog.setLoginStatus		(InvestorLoginStatus.SUCCEEDED.getDbValue());
			loginLog.setLoginDate		(new MKKDateTime().getDateTime());
			loginLog.setLoginIp			(loginIP);
			loginLog.setMsgIdOid		(spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			loginLog.setFailedLoginTrial(0);
			loginLog.setKsfLogin		(isKfsUser);
			loginLog.setEdevletLogin	(isEDevletLogin);
			loginLog.setEyatChannel		(eyatChannel);

			session.save(loginLog);
			session.flush();

			// Update kfsUser flag if changed
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select passwordInfo from InvestorPasswordInfo passwordInfo, Investor inv ");
			queryBuilder.append(" where passwordInfo.registryNoOid = inv.objid                            ");
			queryBuilder.append("   and inv.mernis = :mernis                                              ");
			queryBuilder.append("   and passwordInfo.kfsUser <> :kfsUser                                  ");

			Query<InvestorPasswordInfo> passwordInfoQuery = session.createQuery(queryBuilder.toString());
			passwordInfoQuery.setParameter(QUERY_PARAM_MERNIS, mernis);
			passwordInfoQuery.setParameter(QUERY_PARAM_KFS_USER, isKfsUser);

			List<InvestorPasswordInfo> passwordInfoList = passwordInfoQuery.list();
			if (passwordInfoList != null && !passwordInfoList.isEmpty()) {
				InvestorPasswordInfo passwordInfo = passwordInfoList.get(0);
				passwordInfo.setKfsUser(isKfsUser);
				session.save(passwordInfo);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP().put(PARAM_KEY_RESULT, true);
	}
	
	/**
	 * 
	 * @param 	spIn
	 * @return
	 * @throws 	KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.EYATIRIMCI_REGISTER_EDEVLET_LOGIN)
	public SP registerEdevletLogin(SP spIn) throws KSPException {
		try {
			
			boolean result = !spIn.existsAndNotBlank(PARAM_KEY_MERNIS); 
			if(result || !isNumericForMernis(spIn.getAsString(PARAM_KEY_MERNIS)))
				throw new KSPException(ErrorConstants.TM674_errorCode, MERNIS_NUMBER_SHOULD_NUMERICAL);

			BigDecimal mernis = spIn.get(PARAM_KEY_MERNIS).toBigDecimal();
			String eyatChannel = spIn.existsAndNotBlank(PARAM_KEY_CHANNEL) ? spIn.getAsString(PARAM_KEY_CHANNEL) : BaseConstants.CHANNEL_STR_WEB;
			
			SP invSP = new SP();
			invSP.put(PARAM_KEY_MERNIS, mernis);
			invSP.put(PARAM_KEY_INV_STAT, KSPConstants.HEPSI);
			invSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MERNIS);
			invSP = ServiceExecuter.execute(invSP);
			
			// Find registryNoOid from Mernis
			String registryNoOid = invSP.getAsStringNotFound(PARAM_KEY_INV_OID);
			
			// First investigate if record exists with registryNoOid or Mernis
			InvestorPasswordInfo investorPasswordInfo = getInvestorPasswordInfo(registryNoOid, mernis);
			if(investorPasswordInfo == null) {
				investorPasswordInfo = new InvestorPasswordInfo();
				investorPasswordInfo.setCreatorChannel(eyatChannel);
			}
			
			investorPasswordInfo.setMernis(mernis);
			investorPasswordInfo.setRegistryNoOid(registryNoOid);
			investorPasswordInfo.setEyatirimciUser(true);
			investorPasswordInfo.setPasswordStatus(AccessControlConstants.AKTIF);

			Session session = HibernateUtil.getSession();
			session.save(investorPasswordInfo);
			session.flush();
			
			// Add log INVESTOR_PASSWORD_INFOS			
			SP passwordLogSP = new SP();
			passwordLogSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ADD_INVESTOR_PASSWORD_INFO_LOG);
			passwordLogSP.put(PARAM_KEY_MERNIS, mernis);
			passwordLogSP.put(PARAM_KEY_EYAT_CHANNEL, eyatChannel);
			passwordLogSP.put(PARAM_KEY_REGISTRY_NO_OID, registryNoOid);
			passwordLogSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			passwordLogSP.put(PARAM_KEY_OP_TYPE, InvestorPasswordOpType.E_DEVLET.getDbValue());
			ServiceExecuter.execute(passwordLogSP);	
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP().put(PARAM_KEY_RESULT, true);
	}

	/**
	 * 
	 * @param 	spIn
	 * @return
	 * @throws 	KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_ADD_INVESTOR_LOGIN_LOG)
	public SP addInvestorLoginLog(SP spIn) throws KSPException {
		try {
			InvestorLoginLog loginLog = new InvestorLoginLog();
			loginLog.setRegistryNoOid	(spIn.getAsString(PARAM_KEY_REGISTRY_NO_OID));
			loginLog.setLoginStatus		(spIn.getAsString(PARAM_KEY_LOGIN_STATUS));
			loginLog.setLoginDate		(new MKKDateTime().getDateTime());
			loginLog.setLoginIp			(spIn.getAsStringNotFound(PARAM_KEY_LOGIN_IP));
			loginLog.setMsgIdOid		(spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			loginLog.setFailedLoginTrial(Integer.parseInt(spIn.getAsString(PARAM_KEY_FAILED_LOGIN_TRIAL)));
			loginLog.setKsfLogin		((spIn.get(PARAM_KEY_KFS_USER).toBoolean()));
			loginLog.setEyatChannel		(spIn.getAsStringNotFound(PARAM_KEY_EYAT_CHANNEL));

			Session session = HibernateUtil.getSession();
			session.save(loginLog);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * 
	 * @param 	spIn
	 * @return
	 * @throws 	KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_ADD_INVESTOR_PASSWORD_INFO_LOG)
	public SP addInvestorPasswordInfoLog(SP spIn) throws KSPException {
		try {
			InvestorPasswordInfoLog passwordInfoLog = new InvestorPasswordInfoLog();
			passwordInfoLog.setRegistryNoOid(spIn.getAsString(PARAM_KEY_REGISTRY_NO_OID));
			passwordInfoLog.setEyatChannel(spIn.getAsStringNotFound(PARAM_KEY_EYAT_CHANNEL));
			passwordInfoLog.setOpDate(new MKKDateTime().getDateTime());
			passwordInfoLog.setOpType(spIn.getAsString(PARAM_KEY_OP_TYPE));
			passwordInfoLog.setMsgIdOid(spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			
			if(spIn.existsAndNotBlank(PARAM_KEY_MERNIS))
				passwordInfoLog.setMernis(spIn.get(PARAM_KEY_MERNIS).toBigDecimal());
			
			if (spIn.existsAndNotBlank(PARAM_KEY_OLD_GREETING_MESSAGE))
				passwordInfoLog.setOldGreetingMessage(spIn.getAsString(PARAM_KEY_OLD_GREETING_MESSAGE));
			
			if (spIn.existsAndNotBlank(PARAM_KEY_NEW_GREETING_MESSAGE))
				passwordInfoLog.setNewGreetingMessage(spIn.getAsString(PARAM_KEY_NEW_GREETING_MESSAGE));

			Session session = HibernateUtil.getSession();
			session.save(passwordInfoLog);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * 
	 * @param 	spIn
	 * @return
	 * @throws 	KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_PROCESS_FAILED_LOGIN)
	public SP processFailedLogin(SP spIn) throws KSPException {
		try {
			InvestorPasswordInfo passwordInfo = getInvestorPasswordInfo(spIn.getAsString(PARAM_KEY_REGISTRY_NO_OID));
			if (passwordInfo != null) {
				int failedLoginTrial = passwordInfo.getFailedLoginTrial() + 1;
				passwordInfo.setFailedLoginTrial(failedLoginTrial);
				
				if (failedLoginTrial >= AccessControlConstants.LOGIN_MAX_TRY_COUNT && 
					!spIn.getAsStringNotFound(PARAM_KEY_EYATIRIMCI_TEST_USER).equals(PARAM_KEY_EYATIRIMCI_TEST_USER) )  {
					passwordInfo.setPasswordStatus(KSPConstants.PASSIVE); 
					passwordInfo.setPasswordBlockageDate(new MKKDateTime().getDateTime());
					 
				}

				Session session = HibernateUtil.getSession();
				session.update(passwordInfo);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * 
	 * @param 	spin
	 * @return
	 * @throws 	KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_MERGE_INVESTOR_PASSWORD_INFOS)
	public SP mergeInvestorPasswordInfos(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();
			String oldRegistryNoOid = spin.getAsString(PARAM_KEY_OLD_REGISTRY_NO_OID);
			String newRegistryNoOid = spin.getAsString(PARAM_KEY_NEW_REGISTRY_NO_OID);

			InvestorPasswordInfo oldInvestorPasswordInfo = getInvestorPasswordInfo(oldRegistryNoOid);
			if (oldInvestorPasswordInfo != null) {
				InvestorPasswordInfo newInvestorPasswordInfo = getInvestorPasswordInfo(newRegistryNoOid);

				if (newInvestorPasswordInfo != null)
					// Yeni sicile ait sifre mevcut, eski sicile ait sifreyi sil, sadece yenisi kalsin
					oldInvestorPasswordInfo.setRecordStatus(KSPConstants.STATUS_DELETED);
				else
					// Yeni sicile ait sifre yok, eski sicile ait sifrenin sicil bilgisini guncelle
					oldInvestorPasswordInfo.setRegistryNoOid(newRegistryNoOid);

				session.update(oldInvestorPasswordInfo);
				session.flush();

				spout.put(PARAM_KEY_INVESTOR_PASSWORD_INFO_OID, oldInvestorPasswordInfo.getObjid());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * 
	 * @param 	spin
	 * @return
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_MERGE_INVESTOR_PASSWORD_INFO_LOGS)
	public SP mergeInvestorPasswordInfoLogs(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();
			String oldRegistryNoOid = spin.getAsString(PARAM_KEY_OLD_REGISTRY_NO_OID);
			String newRegistryNoOid = spin.getAsString(PARAM_KEY_NEW_REGISTRY_NO_OID);

			Query<InvestorPasswordInfoLog> query = session.createQuery("select passwordLog from InvestorPasswordInfoLog passwordLog where passwordLog.registryNoOid = :oldRegistryNoOid ");
			query.setParameter(QUERY_PARAM_OLD_REGISTRY_NO_OID, oldRegistryNoOid);
			List<InvestorPasswordInfoLog> list = query.list();

			int index = 0;
			for (InvestorPasswordInfoLog passwordLog : list) {
				passwordLog.setRegistryNoOid(newRegistryNoOid);
				EntityUtil.saveOrUpdateEntity(passwordLog);
				spout.put(PARAM_KEY_TABLE, index, PARAM_KEY_PASSWORD_LOG_OBJID, passwordLog.getObjid());
				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * 
	 * @param 	spin
	 * @return
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_MERGE_INVESTOR_LOGIN_LOGS)
	public SP mergeInvestorLoginLogs(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();
			String oldRegNoOid = spin.getAsString(PARAM_KEY_OLD_REGISTRY_NO_OID);
			String newRegNoOid = spin.getAsString(PARAM_KEY_NEW_REGISTRY_NO_OID);

			Query<InvestorLoginLog> query = session.createQuery("select loginLog from InvestorLoginLog loginLog where loginLog.registryNoOid = :oldRegNoOid ");
			query.setParameter(QUERY_PARAM_OLD_REG_NO_OID, oldRegNoOid);
			List<InvestorLoginLog> list = query.list();

			int index = 0;
			for (InvestorLoginLog investorLoginLog : list) {
				investorLoginLog.setRegistryNoOid(newRegNoOid);
				EntityUtil.saveOrUpdateEntity(investorLoginLog);
				spout.put(PARAM_KEY_TABLE, index, PARAM_KEY_LOGIN_LOG_OBJID, investorLoginLog.getObjid());
				index++;
			}

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * 
	 * @param 	spIn
	 * @return
	 * @throws 	KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_CREATE_OR_UPDATE_INVESTOR_PASSWORD)
	public SP createOrUpdateInvestorPassword(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String registryNo = spIn.getAsString(PARAM_KEY_REGISTRY_NO);
			String registryNoOid = spIn.getAsString(PARAM_KEY_REGISTRY_NO_OID);
			String password = spIn.getAsString(PARAM_KEY_PASSWORD);
			String msgIdOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			String msgChannel = "IVR";
			Message message = session.get(Message.class, msgIdOid);
			if (message != null)
				msgChannel = new MessageChannelModel().findById(message.getMsgChannel()).getName();

			String hashedPassword = AccessControlUtil.generateSaltedSha512HashBase64(registryNo, password);

			String opType;
			InvestorPasswordInfo investorPasswordInfo = getInvestorPasswordInfo(registryNoOid);
			if (investorPasswordInfo == null) {
				investorPasswordInfo = new InvestorPasswordInfo();
				investorPasswordInfo.setRegistryNoOid(registryNoOid);
				investorPasswordInfo.setPasswordStatus(AccessControlConstants.AKTIF);
				investorPasswordInfo.setCreatorChannel(msgChannel);
				opType = InvestorPasswordOpType.NEW_PASSWORD.getDbValue();
			}
			else {
				opType = InvestorPasswordOpType.UPDATE_PASSWORD.getDbValue();
				investorPasswordInfo.setPasswordLastChangeDate(new MKKDateTime().getDateTime());
			}

			investorPasswordInfo.setFailedLoginTrial(0);
			investorPasswordInfo.setPassword(hashedPassword);

			session.saveOrUpdate(investorPasswordInfo);
			session.flush();

			// Add log
			SP passwordLogSP = new SP();
			passwordLogSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ADD_INVESTOR_PASSWORD_INFO_LOG);
			passwordLogSP.put(PARAM_KEY_REGISTRY_NO_OID, registryNoOid);
			passwordLogSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, msgIdOid);
			passwordLogSP.put(PARAM_KEY_OP_TYPE, opType);
			ServiceExecuter.execute(passwordLogSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * 
	 * @param 	spIn
	 * @return
	 * @throws 	KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_UPDATE_INVESTOR_PASSWORD_STATUS)
	public SP updateInvestorPasswordStatus(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String registryNo = spIn.getAsString(PARAM_KEY_REGISTRY_NO);
			String passwordStatus = spIn.getAsString(PARAM_KEY_PASSWORD_STATUS);
			String msgIdOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			Investor investorInfo = getInvestorInfo(registryNo, null, null);
			if (investorInfo == null)
				throw new KSPException(ErrorConstants.Y123_errorCode, REGISTRY_NUMBER_MUST_BE_DEFINED);

			String opType = "";
			InvestorPasswordInfo investorPasswordInfo = getInvestorPasswordInfo(investorInfo.getObjid());
			if (investorPasswordInfo != null) {
				if (passwordStatus.equals(investorPasswordInfo.getPasswordStatus()))
					throw new KSPException(ErrorConstants.YT023_errorCode, "Şifre durumunda herhangi bir değişiklik yapılmamıştır.");

				if (AccessControlConstants.AKTIF.equals(passwordStatus)) {
					investorPasswordInfo.setPasswordStatus(AccessControlConstants.AKTIF);
					investorPasswordInfo.setFailedLoginTrial(0);
					opType = InvestorPasswordOpType.ACTIVE.getDbValue();
				}
				else if (AccessControlConstants.PASIF.equals(passwordStatus)) {
					investorPasswordInfo.setPasswordStatus(AccessControlConstants.PASIF);
					investorPasswordInfo.setPasswordBlockageDate(new MKKDateTime().getDateTime());
					opType = InvestorPasswordOpType.PASSIVE.getDbValue();
				}

				session.update(investorPasswordInfo);
				session.flush();

				// Add log
				SP passwordLogSP = new SP();
				passwordLogSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_ADD_INVESTOR_PASSWORD_INFO_LOG);
				passwordLogSP.put(PARAM_KEY_REGISTRY_NO_OID, investorInfo.getObjid());
				passwordLogSP.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, msgIdOid);
				passwordLogSP.put(PARAM_KEY_OP_TYPE, opType);
				ServiceExecuter.execute(passwordLogSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * 
	 * @param 	spin
	 * @return
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_GET_INVESTOR_LOGIN_LOGS)
	public SP getInvestorLoginLogs(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			String mernis 			= spin.getAsStringNotFound(PARAM_KEY_MERNIS);
			String registryNo 		= spin.getAsStringNotFound(PARAM_KEY_REGISTRY_NO);
			String registryNoOid 	= spin.getAsStringNotFound(PARAM_KEY_REGISTRY_NO_OID);
			String startDate 		= spin.getAsStringNotFound(PARAM_KEY_START_DATE);
			String endDate 			= spin.getAsStringNotFound(PARAM_KEY_END_DATE);

			if (StringUtils.isEmpty(registryNo) && StringUtils.isEmpty(mernis) && StringUtils.isEmpty(registryNoOid))
				throw new KSPException(ErrorConstants.YT022_errorCode, "Sicil No veya TCKN parametrelerinden biri dolu olmalıdır");

			if (StringUtils.isEmpty(registryNoOid)) {
				Investor investorInfo = getInvestorInfo(registryNo, mernis, null);
				if (investorInfo != null)
					registryNoOid = investorInfo.getObjid();
			}

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("      select loginLog, msgChannel.name                                                       ");
			queryBuilder.append("        from InvestorLoginLog loginLog, Message message, MessageChannel msgChannel           ");
			queryBuilder.append("       where message.objid = loginLog.msgIdOid                                               ");
			queryBuilder.append("         and msgChannel.objid = message.msgChannel                                           ");

			if (StringUtils.isNotBlank(registryNoOid)) {
				if (StringUtils.isNotBlank(mernis))
					queryBuilder.append(" and ( loginLog.registryNoOid = :registryNoOid or loginLog.mernis = :mernis )        ");
				else
					queryBuilder.append(" and loginLog.registryNoOid = :registryNoOid                                         ");
			}
			else if (StringUtils.isNotBlank(mernis))
				queryBuilder.append("     and loginLog.mernis = :mernis                                                       ");

			if (StringUtils.isNotBlank(startDate) && StringUtils.isNotBlank(endDate))
				queryBuilder.append("     and trunc(loginLog.loginDate) between :startDate and :endDate                       ");

			queryBuilder.append("    order by loginLog.loginDate desc                                                         ");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			if (StringUtils.isNotBlank(registryNoOid))
				query.setParameter(QUERY_PARAM_REGISTRY_NO_OID, registryNoOid);

			if (StringUtils.isNotBlank(mernis))
				query.setParameter(QUERY_PARAM_MERNIS, new BigDecimal(mernis));

			if (StringUtils.isNotBlank(startDate) && StringUtils.isNotBlank(endDate)) {
				query.setParameter(QUERY_PARAM_START_DATE, new MKKDateTime(startDate).getTime());
				query.setParameter(QUERY_PARAM_END_DATE, new MKKDateTime(endDate).getTime());
			}

			List<Object[]> loginLogList = query.list();

			String msgChannel;
			InvestorLoginLog loginLog;
			for (int i = 0; i < loginLogList.size(); i++) {
				loginLog = (InvestorLoginLog) loginLogList.get(i)[0];
				msgChannel = (String) loginLogList.get(i)[1];

				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_MERNIS, 			loginLog.getMernis());
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_LOGIN_DATE, 		MKKDateTimeUtil.formatAsDateTimeDot(loginLog.getLoginDate()));
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_LOGIN_STATUS, 		loginLog.getLoginStatus());
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_LOGIN_STATUS_DESC, 	InvestorLoginStatus.getLoginStatusFromDBValue(loginLog.getLoginStatus()).getStatusDesc());
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_FAILED_LOGIN_TRIAL, loginLog.getFailedLoginTrial());
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_LOGIN_IP, 			loginLog.getLoginIp());
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_KFS_LOGIN, 			loginLog.isKsfLogin());
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_EDEVLET_LOGIN, 		loginLog.isEdevletLogin());
				spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_CHANNEL, 			msgChannel.toUpperCase());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * 
	 * @param 	spIn
	 * @return
	 * @throws 	KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_GET_INVESTOR_PASSWORD_STATUS)
	public SP getInvestorPasswordStatus(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			if (!(spIn.getAsString(PARAM_KEY_MSG_CHANNEL).equals(String.valueOf(BaseConstants.CHANNEL_SCREEN))
					|| spIn.getAsString(PARAM_KEY_MSG_CHANNEL)
							.equals(String.valueOf(BaseConstants.CHANNEL_EYATIRIMCI)))) {
				// sadece eyatirimci(26) kanalı ile gelenler
				throw new KSPException(ErrorConstants.TM018_errorCode,
						"İletilen mesaj kanalı ile işlem yapılamamaktadır.");
			}
			
			String registryNo = spIn.getAsString(PARAM_KEY_REGISTRY_NO);
			Investor investorInfo = getInvestorInfo(registryNo, null, null);
			if (investorInfo == null)
				throw new KSPException(ErrorConstants.Y123_errorCode, REGISTRY_NUMBER_MUST_BE_DEFINED);

			InvestorPasswordInfo investorPasswordInfo = getInvestorPasswordInfo(investorInfo.getObjid());
			if (investorPasswordInfo == null)
				throw new KSPException(ErrorConstants.YB18_errorCode, "Yatırımcıya ait şifre bilgisi bulunamamıştır.");
				
			spOut.put(PARAM_KEY_REGISTRY_NO_OID, 	investorInfo.getObjid());
			spOut.put(PARAM_KEY_FULL_NAME, 			StringUtils.defaultIfEmpty(investorInfo.getFirstName(), "").trim() + " " + StringUtils.defaultIfEmpty(investorInfo.getLastName(), "").trim());
			spOut.put(PARAM_KEY_PASSWORD_STATUS, 	investorPasswordInfo.getPasswordStatus());
			spOut.put(PARAM_KEY_FAILED_LOGIN_TRIAL, investorPasswordInfo.getFailedLoginTrial());
			spOut.put(PARAM_KEY_BLOCKAGE_DATE, 		investorPasswordInfo.getPasswordBlockageDate() != null ? MKKDateTimeUtil.formatAsDateTimeDot(investorPasswordInfo.getPasswordBlockageDate()) : "");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * 
	 * @param 	spin
	 * @return
	 * @throws 	KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_GET_INVESTOR_PASSWORD_INFO)
	public SP getInvestorPasswordInfo(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			String registryNoOid = spin.getAsString(PARAM_KEY_REGISTRY_NO_OID);
			InvestorPasswordInfo investorPasswordInfo = getInvestorPasswordInfo(registryNoOid);
			if (investorPasswordInfo != null) {
				spOut.put(PARAM_KEY_IS_IVR_USER, 			investorPasswordInfo.isIvrUser());
				spOut.put(PARAM_KEY_IS_KFS_USER, 			investorPasswordInfo.isKfsUser());
				spOut.put(PARAM_KEY_IS_EYAT_USER, 			investorPasswordInfo.isEyatirimciUser());
				spOut.put(PARAM_KEY_GREETING_MESSAGE, 		investorPasswordInfo.getGreetingMessage());
				spOut.put(PARAM_KEY_FAILED_LOGIN_TRIAL, 	investorPasswordInfo.getFailedLoginTrial());
				spOut.put(PARAM_KEY_CREATOR_CHANNEL, 		investorPasswordInfo.getCreatorChannel());
				spOut.put(PARAM_KEY_PASSWORD_STATUS, 		investorPasswordInfo.getPasswordStatus());
				spOut.put(PARAM_KEY_PASSWORD_BLOCKAGE_DATE, MKKDateTimeUtil.formatAsMKKDate(investorPasswordInfo.getPasswordBlockageDate()));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * 
	 * @param 	investorPassword
	 * @param 	password
	 * @param 	regNo
	 * @return
	 */
	private static boolean verifyInvestorPassword(String investorPassword, String password, String regNo){
		try {
			byte[] s1 = Base64Util.getBase64Decoder(investorPassword);
			byte[] s2 = Base64Util.getBase64Decoder(AccessControlUtil.generateSaltedSha512HashBase64(regNo, password));
			return Arrays.equals(s1, s2);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}

		return false;
	}

	/**
	 * 
	 * @param 	registryNoOid
	 * @return
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	public static InvestorPasswordInfo getInvestorPasswordInfo(String registryNoOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<InvestorPasswordInfo> passwordInfoQuery = session.createQuery("select ipi from InvestorPasswordInfo ipi where ipi.registryNoOid = :registryNoOid");
			passwordInfoQuery.setMaxResults(1);
			passwordInfoQuery.setParameter(QUERY_PARAM_REGISTRY_NO_OID, registryNoOid);

			// Execute query and return 1 record
			List<InvestorPasswordInfo> passwordInfoList = passwordInfoQuery.list();
			if (!passwordInfoList.isEmpty())
				return passwordInfoList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
	
	/**
	 * 
	 * @param 	registryNoOid
	 * @param 	mernis
	 * @return
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	public static InvestorPasswordInfo getInvestorPasswordInfo(String registryNoOid, BigDecimal mernis) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<InvestorPasswordInfo> passwordInfoQuery = session.createQuery("select ipi from InvestorPasswordInfo ipi where ipi.mernis = :mernis or ipi.registryNoOid = :registryNoOid");
			passwordInfoQuery.setParameter(QUERY_PARAM_MERNIS, mernis);
			passwordInfoQuery.setParameter(QUERY_PARAM_REGISTRY_NO_OID, registryNoOid);
			passwordInfoQuery.setMaxResults(1);

			// Execute query and return 1 record
			List<InvestorPasswordInfo> passwordInfoList = passwordInfoQuery.list();
			if (!passwordInfoList.isEmpty())
				return passwordInfoList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * 
	 * @param 	registryNo
	 * @param 	mernis
	 * @param 	taxNo
	 * @return
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	private static Investor getInvestorInfo(String registryNo, String mernis, String taxNo) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			// Build queryString
			StringBuilder investorQueryBuilder = new StringBuilder();
			investorQueryBuilder.append("  select investor from Investor as investor ");
			investorQueryBuilder.append("   where 1 = 1");

			if (StringUtils.isNotBlank(registryNo))
				investorQueryBuilder.append(" and investor.registryNo = :registryNo  ");
			
			if (StringUtils.isNotBlank(mernis))
				investorQueryBuilder.append(" and investor.mernis = :mernis          ");
			
			if (StringUtils.isNotBlank(taxNo))
				investorQueryBuilder.append(" and investor.taxNo = :taxNo            ");

			Query<Investor> investorInfoQuery = session.createQuery(investorQueryBuilder.toString());
			investorInfoQuery.setMaxResults(1);

			if (StringUtils.isNotBlank(registryNo))
				investorInfoQuery.setParameter(QUERY_PARAM_REGISTRY_NO, Integer.parseInt(registryNo));
			
			if (StringUtils.isNotBlank(mernis))
				investorInfoQuery.setParameter(QUERY_PARAM_MERNIS, new BigDecimal(mernis));
			
			if (StringUtils.isNotBlank(taxNo))
				investorInfoQuery.setParameter(QUERY_PARAM_TAX_NO, taxNo);

			// Execute query and return 1 record
			List<Investor> investorInfoList = investorInfoQuery.list();
			if (!investorInfoList.isEmpty())
				return investorInfoList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * 
	 * @param 	registryNoOid
	 * @param 	loginStatus
	 * @param 	failedLoginTrial
	 * @param 	loginIP
	 * @param 	msgIdOid
	 * @param 	isKfsUser
	 * @param 	eyatChannel
	 * @throws 	KSPException
	 */
	private static void logInvestorLogin(String registryNoOid, InvestorLoginStatus loginStatus, int failedLoginTrial, String loginIP, String msgIdOid, boolean isKfsUser, String eyatChannel) throws KSPException {
		SP spLogInvestorLogin = new SP();
		spLogInvestorLogin.put(PARAM_KEY_REGISTRY_NO_OID, 				registryNoOid);
		spLogInvestorLogin.put(PARAM_KEY_LOGIN_STATUS, 					loginStatus.getDbValue());
		spLogInvestorLogin.put(PARAM_KEY_FAILED_LOGIN_TRIAL,			failedLoginTrial);
		spLogInvestorLogin.put(PARAM_KEY_LOGIN_IP, 						loginIP);
		spLogInvestorLogin.put(PARAM_KEY_KFS_USER, 						isKfsUser);
		spLogInvestorLogin.put(PARAM_KEY_EYAT_CHANNEL, 					eyatChannel);
		spLogInvestorLogin.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, 	msgIdOid);
		spLogInvestorLogin.setServiceName(MksServiceEnum.ACCESS_CONTROL_ADD_INVESTOR_LOGIN_LOG);

		ServiceExecuter.executeInNewTx(spLogInvestorLogin);
	}

	/**
	 * 
	 * @param 	spIn
	 * @return
	 * @throws 	KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.EYATIRIMCI_WS_CREATE_INVESTOR_PASSWORD)
	public SP eyatirimciWsCreateInvestorPassword(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			if (spIn.existsKey(PARAM_KEY_REGISTRY_NO) && spIn.existsKey(PARAM_KEY_NEW_REG_NO_PASSWD)) {
				Session session = HibernateUtil.getSession();
				String newRegNoPasswd = spIn.getAsString(PARAM_KEY_NEW_REG_NO_PASSWD);

				if (!newRegNoPasswd.matches("[0-9]{6}+"))
					throw new KSPException(ErrorConstants.YT005_errorCode, "");

				// Yatırımcının Sicil nosu ile yatırımcı tablosu sorgulanır
				SP invSP = new SP();
				invSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
				invSP.put(PARAM_KEY_CRI_REG_NO, spIn.getAsString(PARAM_KEY_REGISTRY_NO));
				invSP.put(PARAM_KEY_INV_STAT, HEPSI);
				invSP = ServiceExecuter.execute(invSP);
				
				if (invSP.existsKey(PARAM_KEY_INV_OID)) {
					InvestorPasswordInfo investorPasswordInfo = InvestorAccessControlUtil.getInvestorPasswordInfo(invSP.getAsString(PARAM_KEY_INV_OID));

					if (investorPasswordInfo != null) {
						// bloke durumu kontrol edilir
						if (checkStateAndBlockageDate(investorPasswordInfo)) {
							// Bloke tarihi güncel tarihten farklı ise kullanıcı durumu Aktif yapılır
							investorPasswordInfo.setPasswordStatus(KSPConstants.ACTIVE);
							session.update(investorPasswordInfo);
							session.flush();
						}
						else
							throw new KSPException(ErrorConstants.YT006_errorCode, "Şifre Pasif olma tarihi güncel tarihten küçük olmalıdır.");
					}
					else {
						MkkLogger.log(MkkLevel.WARN, "INV_OID: " + invSP.getAsString(PARAM_KEY_INV_OID) + " icin InvestorPasswordInfo tablosunda kayit bulunamadi.");
					}

					// yeni şifre isteği yapilir
					spIn.put(PARAM_KEY_INV_REG_NO, spIn.getAsString(PARAM_KEY_REGISTRY_NO));
					spIn.setServiceName(MksServiceEnum.ACCOUNT_INVESTOR_PASSWORD_REQUEST);
					ServiceExecuter.execute(spIn);
					// yeni şifre set edilir

					SP createPasswordInfoSP = new SP();
					createPasswordInfoSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_CREATE_OR_UPDATE_INVESTOR_PASSWORD);
					createPasswordInfoSP.put(PARAM_KEY_REGISTRY_NO, 	spIn.getAsString(PARAM_KEY_REGISTRY_NO));
					createPasswordInfoSP.put(PARAM_KEY_REGISTRY_NO_OID, invSP.getAsString(PARAM_KEY_INV_OID));
					createPasswordInfoSP.put(PARAM_KEY_PASSWORD, 		newRegNoPasswd);
					createPasswordInfoSP.put(PARAM_KEY_MESSAGE_OID, 	spIn.getAsString(PARAM_KEY_MESSAGE_OID));
					ServiceExecuter.execute(createPasswordInfoSP);

					spOut.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
					spOut.put(PARAM_KEY_EXPLANATION, "Şifreniz başarıyla oluşturuldu.");
				}
				else
					throw new KSPException(ErrorConstants.YT002_errorCode, "");
			}
			else // parametre eksik
				throw new KSPException(ErrorConstants.YT007_errorCode, "");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	/**
	 * 
	 * @param 	spIn
	 * @return
	 * @throws 	KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.EYATIRIMCI_WS_FORGET_INVESTOR_PASSWORD)
	public SP eyatirimciWsForgetInvestorPassword(SP spIn) throws KSPException {
		try {
			spIn.put(PARAM_KEY_INV_REG_NO, spIn.getAsString(PARAM_KEY_REGISTRY_NO));
			spIn.setServiceName(MksServiceEnum.EYATIRIMCI_WS_CREATE_INVESTOR_PASSWORD);
			return ServiceExecuter.execute(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * 
	 * @param 	spIn
	 * @return
	 * @throws 	KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.EYATIRIMCI_WS_CHANGE_INVESTOR_PASSWORD)
	public SP eyatirimciWsChangeInvestorPassword(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			if (spIn.existsKey(PARAM_KEY_REGISTRY_NO) && spIn.existsKey(PARAM_KEY_CURRENT_REG_NO_PASSWD) && spIn.existsKey(PARAM_KEY_NEW_REG_NO_PASSWD)
					&& spIn.existsKey(PARAM_KEY_NEW_REG_NO_CONFIRMATION_PASSWD)) {
				Session session = HibernateUtil.getSession();
				String newRegNoPasswd = spIn.getAsString(PARAM_KEY_NEW_REG_NO_PASSWD);
				String newRegNoConfirmationPasswd = spIn.getAsString(PARAM_KEY_NEW_REG_NO_CONFIRMATION_PASSWD);
				String currentRegNoPasswd = spIn.getAsString(PARAM_KEY_CURRENT_REG_NO_PASSWD);

				// Yeni şifre ve yeni şifre tekrar birbirinin aynı olmalıdır.
				if (!newRegNoPasswd.equals(newRegNoConfirmationPasswd))
					throw new KSPException(ErrorConstants.TM161_errorCode, "");
				
				// Yeni şifre ve eski şifre aynı olmamalıdır.
				if (newRegNoPasswd.equals(currentRegNoPasswd))
					throw new KSPException(ErrorConstants.TM334_errorCode, "");
				
				// Yeni şifre 6 digit uzunluğunda olmalı ve sadece rakamlardan oluşmalıdır
				if (!newRegNoPasswd.matches("[0-9]{6}+"))
					throw new KSPException(ErrorConstants.YT005_errorCode, "");

				// Yatırımcının Sicil nosu ile yatırımcı tablosu sorgulanır
				SP invSP = new SP();
				invSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
				invSP.put(PARAM_KEY_CRI_REG_NO, spIn.getAsString(PARAM_KEY_REGISTRY_NO));
				invSP.put(PARAM_KEY_INV_STAT, HEPSI);
				invSP = ServiceExecuter.execute(invSP);
				
				if (invSP.existsKey(PARAM_KEY_INV_OID)) {
					InvestorPasswordInfo investorPasswordInfo = InvestorAccessControlUtil.getInvestorPasswordInfo(invSP.getAsString(PARAM_KEY_INV_OID));
					String oldSecretCodeHash = AccessControlUtil.generateSaltedSha512HashBase64(spIn.getAsString(PARAM_KEY_REGISTRY_NO), currentRegNoPasswd);

					if (investorPasswordInfo != null) {

						// bloke durumu kontrol edilir
						if (checkStateAndBlockageDate(investorPasswordInfo)) {
							// Bloke tarihi güncel tarihten farklı ise kullanıcı durumu Aktif yapılır
							investorPasswordInfo.setPasswordStatus(KSPConstants.ACTIVE);
							session.update(investorPasswordInfo);
							session.flush();
						}
						else
							throw new KSPException(ErrorConstants.YT006_errorCode,
									"Şifre Pasif olma tarihi güncel tarihten küçük olmalıdır.");

						// şifre kontrolü yapılır
						if (StringUtils.equals(oldSecretCodeHash, investorPasswordInfo.getPassword())) {
							// yeni şifre set edilir
							SP createPasswordInfoSP = new SP();
							createPasswordInfoSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_CREATE_OR_UPDATE_INVESTOR_PASSWORD);
							createPasswordInfoSP.put(PARAM_KEY_REGISTRY_NO, 	spIn.getAsString(PARAM_KEY_REGISTRY_NO));
							createPasswordInfoSP.put(PARAM_KEY_REGISTRY_NO_OID, invSP.getAsString(PARAM_KEY_INV_OID));
							createPasswordInfoSP.put(PARAM_KEY_PASSWORD, 		newRegNoPasswd);
							createPasswordInfoSP.put(PARAM_KEY_MESSAGE_OID, 	spIn.getAsString(PARAM_KEY_MESSAGE_OID));
							ServiceExecuter.execute(createPasswordInfoSP);

							spOut.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
							spOut.put(PARAM_KEY_EXPLANATION, "Şifreniz başarıyla değiştirildi.");

						}
						else
							throw new KSPException(ErrorConstants.TM160_errorCode, "");

					}
					else {
						MkkLogger.log(MkkLevel.WARN, "INV_OID: " + invSP.getAsString(PARAM_KEY_INV_OID) + " icin InvestorPasswordInfo tablosunda kayıt bulunamadi.");
					}
				}
				// gelen sicil bilgisi herhangi bir sicil ile bağlantılı değil
				else
					throw new KSPException(ErrorConstants.YT002_errorCode, "");
			}
			else // parametre eksik
				throw new KSPException(ErrorConstants.YT007_errorCode, "");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	/**
	 * 
	 * @param 	investorPasswordInfo
	 * @return
	 * @throws 	KSPException
	 */
	private static final boolean checkStateAndBlockageDate(InvestorPasswordInfo investorPasswordInfo) throws KSPException {
		try {
			String invState = investorPasswordInfo.getPasswordStatus();
			Date blockageDate = investorPasswordInfo.getPasswordBlockageDate();
			// Kullanıcı durumu aktif değilse bloke olma tarihine bakılır
			if (!invState.equals(KSPConstants.ACTIVE)) {
				String strBlockageDate = new MKKDateTime(blockageDate).toString();
				String strNow = new MKKDateTime(true).toDateString();
				// Bloke tarihi güncel tarih ise hata mesajı dönülür
				if (strBlockageDate.equals(strNow))
					return false;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return true;
	}
	
	/**
	 * 
	 * @param str
	 * @return
	 */
	public static boolean isNumericForMernis(String str){
		try {
			Long.parseLong(str);
			if (str.length() != 11 || new BigDecimal(str).compareTo(BigDecimal.ZERO) < 0)
				return false;
			return true;
		}
		catch (NumberFormatException err) {
			return false;
		}
	}
}