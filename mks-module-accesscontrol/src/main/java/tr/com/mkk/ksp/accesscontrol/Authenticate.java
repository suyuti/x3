package tr.com.mkk.ksp.accesscontrol;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BUTTONSET_COLOR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CERT_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CERT_SERIAL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CLIENT_ARCH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CLIENT_ENCODING;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CLIENT_IP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CLIENT_JAVA_VERSION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CLIENT_LANG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CLIENT_OS_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CLIENT_RESOLUTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CLIENT_SMARTCARD_DRIVER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CLIENT_TIMEZONE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_SIGN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENVIRONMENT_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAILED_LOGIN_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FULL_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOGIN_STATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOGIN_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PASSWORD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USERNAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PASSWORD_DAYS_PASSED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PSWD_CHANGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SESSION_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SOURCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USERNAME_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_PSWD_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VERSION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BAG_TURU;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SERIAL_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_USER_CODE;

import java.util.Collections;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSDefaultSession;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.CACertificate;
import tr.com.mkk.ksp.accesscontrol.orm.LoginLog;
import tr.com.mkk.ksp.accesscontrol.orm.MKKCertificate;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserCertificate;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.SignUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.MksVersionInfo;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.member.orm.MbrIPAdresses;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.smartcard.server.model.CertificateInfo;

@Component(name = MksComponent.AccessControl)
public class Authenticate extends CSDefaultSession {
	private static final int DATE_CONVERTER_PARAMETER = 1000 * 60 * 60 * 24;
	
	private static final String BAG_TURU_SOE = "SOE";
	private static final String BAG_TURU_SOE_TEST = "SOE_TEST";
	private static final String GP_OE_PASSWORD_TERMIN_DAYS = "GP_OE_PASSWORD_TERMIN_DAYS";
	private static final String PENTEST_AUTH_ERROR_CODE = ErrorConstants.MY60_errorCode;
	private static final String PENTEST_AUTH_ERROR_DESC = "Geçersiz kullanıcı adı veya şifre!";
	
	private static final String ERROR_DESC_USER_NOT_FOUND_MESSAGE = "MKS şifresi kullanılamaz!\r\n" +
	        "*MKS şifrenizi yenilemek için şifre basım yetkisine sahip kullanıcınızdan yeni şifre alabilirsiniz.\r\n" +
	        "*Sorularınızı internet sitemizdeki \"İletişim Formu\" üzerinden iletebilirsiniz.";

	private static final String ERROR_DESC_USER_PASSIVE_MESSAGE = "Kullanıcı Pasif!\r\n" + 
			"*MKS şifrenizi hatırlamanız halinde, işlem durumunuzu \"Aktif\" olarak güncelletebilirsiniz.\r\n" + 
			"*MKS şifrenizi yenilemek için şifre basım yetkisine sahip kullanıcınızdan yeni şifre alabilirsiniz.\r\n" + 
			"*Sorularınızı internet sitemizdeki \"İletişim Formu\" üzerinden iletebilirsiniz.";
	
	private static final String SIFRE_YENILE = "Şifrenizi, MKS YT25 Online Entegrasyon Kullanıcı Şifre Değiştirme Ekranı ile yenileyebilirsiniz.";
	
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_VALIDATE_PASSWORD)
	public SP validatePassword(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			String password = spin.getAsString(PARAM_KEY_PASSWORD);
			String userName = spin.getAsStringNotFound(PARAM_KEY_USER_NAME);

			MbrUser user = null;
			Query<MbrUser> queryUser = null;
			if (spin.existsAndNotEmpty(PARAM_KEY_USER_OID)) {
				queryUser = session.createQuery("select mbrUser from MbrUser mbrUser where mbrUser.objid = :oid ");
				queryUser.setParameter("oid", spin.getAsString(PARAM_KEY_USER_OID));
				user = queryUser.list().get(0);
			}
			else {
				queryUser = session.createQuery("select mbrUser from MbrUser as user where user.mbrUsercode =:mbrUsercode");
				queryUser.setParameter("mbrUsercode", userName);
				user = queryUser.list().get(0);
			}

			if (user != null) {

				spout.put(PARAM_KEY_USERNAME_STATUS, AccessControlConstants.VALID);

				if (user.getOpStat().equals(KSPConstants.AKTIF)) {

					// login de hata varsa ya da password "" ise
					if ((!AccessControlUtil.loginUser(user.getMbrUsercode(), password)) || password.equals("")) {

						spout.put(PARAM_KEY_PASSWORD, AccessControlConstants.INVALID);
						spout.put(PARAM_KEY_LOGIN_STATE, AccessControlConstants.LOGIN_FAILED);
						spout.put(PARAM_KEY_USER_OP_STAT, user.getOpStat());
						spout.put(PARAM_KEY_FAILED_LOGIN_COUNT, user.getFailedLoginCount() + 1);

						addLoginLog(user, AccessControlConstants.LOGIN_FAILED, "Başarısız Login", user.getFailedLoginCount() + 1, spin);
					}
					else {

						Date lastPswdChange = user.getLastPaswChange();
						long diff = new MKKDateTime().getDateTime().getTime() - lastPswdChange.getTime();
						int daysPassed = Math.toIntExact (diff / DATE_CONVERTER_PARAMETER);
						spout.put(PARAM_KEY_PASSWORD_DAYS_PASSED, daysPassed);
						spout.put(PARAM_KEY_LOGIN_STATE         , AccessControlConstants.LOGIN_SUCCEEDED);
						spout.put(PARAM_KEY_PASSWORD            , AccessControlConstants.VALID);
						spout.put(PARAM_KEY_USER_OP_STAT        , user.getOpStat());
						spout.put(PARAM_KEY_FAILED_LOGIN_COUNT  , user.getFailedLoginCount());
						spout.put(PARAM_KEY_USER_PSWD_STAT      , user.getPswdStat());
						spout.put(PARAM_KEY_USER_TYPE           , user.getMbrUserType().getUserMbrType());

						addLoginLog(user, AccessControlConstants.LOGIN_SUCCESS, "Başarılı Login", 0, spin);
					}
				}
				else {
					spout.put(PARAM_KEY_USER_OP_STAT, user.getOpStat());
					spout.put(PARAM_KEY_FAILED_LOGIN_COUNT, user.getFailedLoginCount());
					spout.put(PARAM_KEY_LOGIN_STATE, AccessControlConstants.LOGIN_FAILED);

					addLoginLog(user, AccessControlConstants.LOGIN_FAILED, "Kullanıcı aktif değil", user.getFailedLoginCount(), spin);
					
					throw new KSPException(ErrorConstants.YT011_errorCode, "Aktif olmalıdır");
				}

				if (spout.getAsString(PARAM_KEY_LOGIN_STATE).equals(AccessControlConstants.LOGIN_FAILED)) {
					// Başarısız login sayısı 1 artırılır
					
					int failedLoginTrial = user.getFailedLoginCount();
					
					user.setFailedLoginCount(failedLoginTrial < 9 ? failedLoginTrial + 1 : 9);

					if (user.getFailedLoginCount() >= AccessControlConstants.LOGIN_SCREEN_BLOCK_USER_COUNT) {

						user.setOpStat(KSPConstants.PASIF);

						if (!spin.existsAndNotBlank("SOURCE")) {
							SP portalSp = new SP().setServiceName(MksServiceEnum.ACCESSCONTROL_MAKE_MBR_USER_NOTIF)
							        .put("MBR_USERCODE", user.getMbrUsercode()).put("OPSTAT", user.getOpStat())
							        .put("OPSTAT_SUBTYPE", user.getOpStatSubType());
							ServiceExecuter.execute(portalSp);
						}

						spout.put(PARAM_KEY_USER_OP_STAT, user.getOpStat());
					}
				}
				else {
					// login başarılı ise
					user.setFailedLoginCount(0);

					if (StringUtils.equals(user.getPassFlag(), "0")) {
						user.setPasswd(AccessControlUtil.generateSaltedSha512HashBase64(user.getMbrUsercode(), password));
						user.setPassFlag("1");
					}
				}

				user = (MbrUser) session.merge(user);
				session.update(user);
				session.flush();
			}
			else {
				spout.put(PARAM_KEY_USERNAME_STATUS, AccessControlConstants.INVALID);
				spout.put(PARAM_KEY_LOGIN_STATE, AccessControlConstants.LOGIN_FAILED);
				throw new KSPException(ErrorConstants.U120_errorCode, "Gönderen kullanıcı sistemde tanımlı olmalıdır.");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_ADD_LOGIN_RECORD)
	public SP addLoginRecord(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			LoginLog log = new LoginLog();
			
			int failedLoginTrial = spin.getIntOrZero(PARAM_KEY_FAILED_LOGIN_COUNT);
			
			log.setFailedLoginTrial((failedLoginTrial >= 10) ? 9 : failedLoginTrial);
			log.setLogDate(new MKKDateTime().getDateTime());
			log.setMbrIdOid(spin.getAsString(PARAM_KEY_MBR_OID));
			log.setMbrUserCodeOid(spin.getAsString(PARAM_KEY_USER_OID));
			log.setCertIdOid(spin.getAsString(PARAM_KEY_CERT_ID_OID));
			log.setLoginStatus(spin.getAsString(PARAM_KEY_LOGIN_STATUS));
			log.setErrorDesc(spin.getAsString(PARAM_KEY_ERROR_DESC));
			log.setSessionId(spin.getAsStringNotFound(PARAM_KEY_SESSION_ID));
			log.setLoginSource(spin.getAsStringNotFound(PARAM_KEY_SOURCE));
			
			// Client infos
			log.setClientArchitecture(spin.getAsStringNotFound(PARAM_KEY_CLIENT_ARCH));
			log.setClientEncoding(spin.getAsStringNotFound(PARAM_KEY_CLIENT_ENCODING));
			log.setClientIP(spin.getAsStringNotFound(PARAM_KEY_CLIENT_IP));
			log.setClientJavaVersion(spin.getAsStringNotFound(PARAM_KEY_CLIENT_JAVA_VERSION));
			log.setClientLanguage(spin.getAsStringNotFound(PARAM_KEY_CLIENT_LANG));
			log.setClientOperationSystemName(spin.getAsStringNotFound(PARAM_KEY_CLIENT_OS_NAME));
			log.setClientResolution(spin.getAsStringNotFound(PARAM_KEY_CLIENT_RESOLUTION));
			log.setClientTimezone(spin.getAsStringNotFound(PARAM_KEY_CLIENT_TIMEZONE));
			log.setClientSmartCardDriver(spin.getAsStringNotFound(PARAM_KEY_CLIENT_SMARTCARD_DRIVER));

			session.save(log);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spin;
	}

	/**
	 * 
	 * @param user
	 * @param loginStatus
	 * @param errorDesc
	 * @param failedLoginCount
	 * @param loginSP
	 * @throws KSPException
	 */
	private static void addLoginLog(MbrUser user, String loginStatus, String errorDesc, int failedLoginCount, SP loginSP) throws KSPException {
		SP logSp = new SP(loginSP);
		logSp.put(PARAM_KEY_LOGIN_STATUS      , loginStatus);
		logSp.put(PARAM_KEY_ERROR_DESC        , errorDesc);
		logSp.put(PARAM_KEY_USER_OID          , user.getObjid());
		logSp.put(PARAM_KEY_MBR_OID           , user.getMbrIdOid());
		logSp.put(PARAM_KEY_FAILED_LOGIN_COUNT, failedLoginCount);

		logSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ADD_LOGIN_RECORD);
		ServiceExecuter.executeInNewTx(logSp);
	}

	@MksService(serviceName = MksServiceEnum.ONLINE_AUTHENTICATE_USER)
	public SP oiAuthenticate(SP spin) throws KSPException {

		SP spout = null;
		
		try {
			
			String logPrefix = "oiAuthenticate >> OI";

			String userName = spin.getAsString(PARAM_KEY_USERNAME);
			String password = spin.getAsString(PARAM_KEY_PASSWORD);
		 
			String sender = spin.getAsString(PARAM_KEY_SENDER);
			if (!StringUtils.equals(userName, sender))
				throw new KSPException(ErrorConstants.MY199_errorCode, "Online servisi çalıştırmak için uygun kullanıcı bilgisi giriniz. {0}", new String[] {userName});
			 
			Session session = HibernateUtil.getSession();
			MbrUser user = null;

			MkkLogger.log(MkkLevel.INFO, logPrefix + " Username : " + userName);

			SP userSP = new SP();
			userSP.put("USER_CODE", userName);
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP = ServiceExecuter.execute(userSP);
			if (userSP.existsAndNotEmpty(KSPParameterConstants.PARAM_KEY_USER_OID)) {
				user = session.get(MbrUser.class, userSP.getAsString(KSPParameterConstants.PARAM_KEY_USER_OID));
				HibernateUtil.evict(user);
			}
			

			StringBuilder mkkMessage = new StringBuilder("");
			spout = new SP();
			spout.put(KSPParameterConstants.PARAM_KEY_STATUS, "NOK");
			
			if (user != null) {
				SP userSPIn = new SP();
				userSPIn.put(KSPParameterConstants.PARAM_KEY_PASSWORD, password);
				userSPIn.put("USER_NAME", user.getMbrUsercode());
				userSPIn.put("CERT_ID_OID", "");
				userSPIn.put("SOURCE", "O");
				userSPIn.put("USER_OID", user.getObjid());
				userSPIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_VALIDATE_PASSWORD);
				SP userSPOut = ServiceExecuter.executeInNewTx(userSPIn);

				String userNameStatus = userSPOut.getAsString(PARAM_KEY_USERNAME_STATUS);
				String userOpStat = userSPOut.existsKey(PARAM_KEY_USER_OP_STAT) ? userSPOut.get(PARAM_KEY_USER_OP_STAT).toString() : "";

				if (userOpStat.equals(KSPConstants.PASIF)) {
					mkkMessage.append("Kullanıcı pasif durumdadır. ");
				}
				else if (userOpStat.equals(KSPConstants.ISLEM_YAPAMAZ)) {
					mkkMessage.append("Kullanıcı durumu işlem yapamaz! ");
				}

				if (userNameStatus.equals(AccessControlConstants.INVALID)) {
					mkkMessage.append("Geçersiz kullanıcı adı veya şifre! ");
				}
				else {
					int failedLoginCount = userSPOut.existsKey("FAILED_LOGIN_COUNT") ? userSPOut.get("FAILED_LOGIN_COUNT").toInteger() : 0;
					String loginState = userSPOut.existsKey("LOGIN_STATE") ? userSPOut.get("LOGIN_STATE").toString() : "";
					String passwordState = userSPOut.existsKey("PASSWORD") ? userSPOut.get("PASSWORD").toString() : "";
					String userPswdStat = userSPOut.existsKey("USER_PSWD_STAT") ? userSPOut.get("USER_PSWD_STAT").toString() : "";
					int passwordDaysPassed = userSPOut.existsKey("PASSWORD_DAYS_PASSED") ? userSPOut.get("PASSWORD_DAYS_PASSED").toInteger() : 0;

					if (failedLoginCount >= 3 && userOpStat.equals(KSPConstants.PASIF)) {
						mkkMessage.append("Şifreniz 3 defa yanlış girildiği için kullanıcı hesabınız bloke olmuştur! ");
					}
					else if (passwordState.equals(AccessControlConstants.INVALID)) {
						mkkMessage.append("Geçersiz kullanıcı adı veya şifre!");
					}				
					else if (loginState.equals(AccessControlConstants.LOGIN_SUCCEEDED)) {
						// Bu aşamadan sonra kullanıcı login olmuş demektir.
						
						int terminDays = Integer.parseInt(CacheUtil.getGeneralParamValue(GP_OE_PASSWORD_TERMIN_DAYS, "365")); 
						
						if (failedLoginCount > 0) {
							mkkMessage.append("Şifreniz daha önce " + failedLoginCount + " kez yanlış girilmiştir. ");
						}
						
						if (passwordDaysPassed < terminDays && passwordDaysPassed >= (terminDays-7)) {
							mkkMessage.append("Şifrenizin " + (terminDays - passwordDaysPassed) + " gün sonra süresi dolacaktır. " + SIFRE_YENILE);
						}
						
						// şifrenin kullanım süresi dolmuşsa
						if (passwordDaysPassed >= terminDays) {
							mkkMessage.append("Şifrenizin kullanım süresi dolmuştur. Şifrenizi değiştirmeniz gerekmektedir. " + SIFRE_YENILE);
						}
						// kullanıcı şifre durumu pasifse
						else if (userPswdStat.equals(AccessControlConstants.PASIF)) {
							mkkMessage.append("Şifrenizin durumu pasiftir, MKS ekranından aktif etmeniz gerekmektedir. ");
						}	
						else {
							spout = new SP();
							spout.put(KSPParameterConstants.PARAM_KEY_STATUS, "OK");
														
							String sql = "select mi from MbrIPAdresses mi where mi.mbrIdOid = :mbrIdOid and mi.opStat = :opStat and mi.connectionType in (:bagTuru) ";
							@SuppressWarnings("unchecked")
							Query<MbrIPAdresses> query = session.createQuery(sql);
							query.setParameter(QUERY_PARAM_MBR_ID_OID, user.getMbrIdOid());
							query.setParameter(QUERY_PARAM_OP_STAT   , KSPConstants.ONAY);
							query.setParameterList(QUERY_PARAM_BAG_TURU , new String[] {BAG_TURU_SOE,BAG_TURU_SOE_TEST});

							MbrIPAdresses mbrIpAdress = null;
							List<MbrIPAdresses> list = query.list();
							int ipListSize = list.size();
							for (int i = 0; i < list.size(); i++) {
								mbrIpAdress = list.get(i);
								spout.put(KSPParameterConstants.PARAM_KEY_IP_LIST, i, "BAG_TURU", mbrIpAdress.getConnectionType());
								spout.put(KSPParameterConstants.PARAM_KEY_IP_LIST, i, "IP_NUM", mbrIpAdress.getIpNumber());
								spout.put(KSPParameterConstants.PARAM_KEY_IP_LIST, i, "TARIH", mbrIpAdress.getStartingDate());
								spout.put(KSPParameterConstants.PARAM_KEY_IP_LIST, i, "OID", mbrIpAdress.getObjid());
								spout.put(KSPParameterConstants.PARAM_KEY_IP_LIST, i, "REF", mbrIpAdress.getIpReference());
							}
							if(ipListSize==0)
								mkkMessage.append(userName + " için tanımlı ip adresi bulunamadi!. ");
							
							MkkLogger.log(MkkLevel.INFO, logPrefix+ " Auth olan kullanici ip bilgileri konuluyor, kullanici Kodu : " + user.getMbrUsercode());
						}
					}
				}

			}
			else {
				mkkMessage.append(userName + " ile aktif durumda geçerli bir kullanıcı bulunmamaktadır.");
				MkkLogger.log(MkkLevel.WARN, userName + " ile aktif durumda geçerli bir kullanıcı bulunmamaktadır.");
			}
			spout.put("REASON", mkkMessage.toString());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_AUTHENTICATE_USER)
	public SP authenticateUser(SP spIn) throws KSPException {
		SP spOut = null;
		
		try {
			String userCode 	= spIn.getAsString(PARAM_KEY_USER_CODE);
			String password 	= spIn.getAsString(PARAM_KEY_PASSWORD);
			String mernis       = spIn.getAsStringNotFound(PARAM_KEY_MERNIS);
			String serialNo     = spIn.getAsStringNotFound(PARAM_KEY_CERT_SERIAL_NO);
			String sign         = spIn.getAsStringNotFound(PARAM_KEY_CORE_SIGN);
			String source       = spIn.getAsString(PARAM_KEY_SOURCE);
			String pentestFlag 	= CacheUtil.getGeneralParamValue(KSPConstants.GENERAL_PARAM_PENTEST_FLAG, KSPConstants.HAYIR);
			
			String logPrefix = String.format("authenticateUser >> source [ %s ] mernis [ %s ], userCode [ %s ], serialNo [ %s ] ", source, mernis, userCode, serialNo);

			MbrUser mbrUser = checkAndReturnMbrUser(logPrefix, mernis, userCode, pentestFlag);
			
			String certificateIdOid = "";
			if (StringUtils.isNotEmpty(sign))
				certificateIdOid = processCertificate(logPrefix, mbrUser, mernis, serialNo, sign);

			spOut = validateUserPassword(logPrefix, spIn, mbrUser, password, certificateIdOid, source, pentestFlag);
			
			SP memberSp = new SP();
			memberSp.put(PARAM_KEY_OID, mbrUser.getMbrIdOid());
			memberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memberSp = ServiceExecuter.execute(memberSp);

			spOut.put(PARAM_KEY_MBR_ID          , memberSp.getAsString(PARAM_KEY_MBR_ID));
			spOut.put(PARAM_KEY_MBR_TITLE       , memberSp.getAsString(PARAM_KEY_MBR_TITLE));
			spOut.put(PARAM_KEY_MBR_CLASS_CODE  , memberSp.getAsString(PARAM_KEY_MBR_CLASS_CODE));
			spOut.put(PARAM_KEY_FULL_NAME       , mbrUser.getFirstName() + " " + mbrUser.getLastName());
			spOut.put(PARAM_KEY_USER_CODE       , mbrUser.getMbrUsercode());
			spOut.put(PARAM_KEY_USER_OID        , mbrUser.getObjid());
			spOut.put(PARAM_KEY_USER_TYPE       , mbrUser.getMbrUserType().getUserMbrType());
			spOut.put(PARAM_KEY_VERSION         , MksVersionInfo.getMajorProjectVersion());
			spOut.put(PARAM_KEY_ENVIRONMENT_DESC, ConfigurationFacade.getInstance().getProperty("environmentDesc", ""));
			spOut.put(PARAM_KEY_BUTTONSET_COLOR , ConfigurationFacade.getInstance().getProperty("buttonSetColorRGB", KSPConstants.DEFAULT_BUTTONSET_COLOR));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}
	
	/**
	 * 
	 * @param mernis
	 * @param mbrUserCode
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static List<MbrUser> getMbrUserList(String mernis, String mbrUserCode) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String queryStr = "select user from MbrUser user where 1 = 1";
			if(StringUtils.isNotEmpty(mernis))
				queryStr += " and user.mernis = :mernis";
			else
				queryStr += " and user.mbrUsercode = :userCode";
			
			Query<MbrUser> query = session.createQuery(queryStr);
			query.setReadOnly(true);
			if(StringUtils.isNotEmpty(mernis))
				query.setParameter(QUERY_PARAM_MERNIS, Long.valueOf(mernis));
			else
				query.setParameter(QUERY_PARAM_USER_CODE, mbrUserCode);
			
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return Collections.emptyList();
	}
	
	/**
	 * 
	 * @param user
	 * @param mernis
	 * @param serialNo
	 * @param sign
	 * @return
	 * @throws DaoException
	 * @throws CSException
	 * @throws KSPException
	 */
	private static String processCertificate(String logPrefix, MbrUser user, String mernis, String serialNo, String sign) throws DaoException, KSPException {
		CertificateInfo certInfo = SignUtil.getInstance().getCertificateInfoFromSign(sign);

		if (!mernis.equals(certInfo.getTckn()))
			throwValidationException(logPrefix, ErrorConstants.MY63_errorCode, "Giriş yapılan TCKN ile sertifika içerisinde yeralan TCKN uyuşmamaktadır.", KSPConstants.HAYIR);

		MKKCertificate certificate = getCertificateByMernisAndSerialNo(mernis, serialNo);

		// Gecerli sertifika yoksa sertifikayı (certInfo) sisteme aktar
		if (certificate == null)
			certificate = insertCertificate(certInfo, user.getMbrIdOid(), KSPConstants.HAYIR.equals(user.getOcspCheck()));

		String certificateIdOid = certificate.getObjid();

		Session session = HibernateUtil.getSession();
		
		MbrUserCertificate mbrUserCertificate = getMbrUserCertificate(certificateIdOid);
		if (mbrUserCertificate == null) {
			mbrUserCertificate = new MbrUserCertificate();
			mbrUserCertificate.setCertificate(certificate);
			mbrUserCertificate.setMbrUser(user);
			mbrUserCertificate.setCertificateStatus(KSPConstants.EVET);
			mbrUserCertificate.setValidFrom(certInfo.getValidFrom());
			mbrUserCertificate.setValidTo(certInfo.getValidTo());
			session.save(mbrUserCertificate);

			user.setMrnsFlag(KSPConstants.MERNIS_FLAG_PASIVE);
			session.update(user);
		}
		else {
			if (!mbrUserCertificate.getMbrUser().getObjid().equals(user.getObjid()))
				MkkLogger.log(MkkLevel.INFO, logPrefix + "MbrUserCertificate: " + mbrUserCertificate.getObjid() + " güncellendi.");

			mbrUserCertificate.setValidTo(certInfo.getValidTo());
			mbrUserCertificate.setCertificateStatus(KSPConstants.EVET);
			mbrUserCertificate.setMbrUser(user);
			
			session.update(mbrUserCertificate);
		}

		session.flush();
		
		List<MbrUserCertificate> mbrUserCertificates = AccessControlUtil.getActiveMbrUserCertificatesByMbrUser(user);
		if (mbrUserCertificates != null) {
			for (MbrUserCertificate mbrUsrCert : mbrUserCertificates) {
				if (mbrUserCertificate.getObjid().equals(mbrUsrCert.getObjid()))
					continue;

				mbrUsrCert.setCertificateStatus(KSPConstants.HAYIR);
				mbrUsrCert.setValidTo(new MKKDateTime().getDateTime());
				EntityUtil.saveOrUpdateEntity(mbrUsrCert);

				MKKCertificate oldCertificate = mbrUsrCert.getCertificate();
				oldCertificate.setAssigned(KSPConstants.HAYIR);
				oldCertificate.setRelatedMbrOid(null);
				EntityUtil.saveOrUpdateEntity(oldCertificate);
			}
		}

		if (KSPConstants.EVET.equals(user.getOcspCheck())) {
			validateCertificate(certInfo);

			// Şuan asenkron olarak OCSP kontrolü yapiliyor, ekrandan senkron olarak yapilmasi istenirse ocspCheckForScreen isimli metot kullanilir.
			SP checkCertSP = new SP();
			checkCertSP.put("OBJID", certificateIdOid);
			checkCertSP.put("FROM", "YT72");
			checkCertSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_YT72_CHECK_ONE_CERT);
			ServiceExecuter.executeInQueue(checkCertSP, JMSConstants.WEBLOGIC_JMS_ACCESSCONTROL_QUEUENAME);

			MkkLogger.log(MkkLevel.INFO, logPrefix + "Asenkron sertifika kontrolu yapılacak. CertificateOid = " + certificateIdOid);
		}
		else
			MkkLogger.log(MkkLevel.INFO, logPrefix + "OCSP kontrolu yapılmayacak. OcspCheckFlag = " + user.getOcspCheck());
		
		return certificateIdOid;
	}
	
	/**
	 * @param 	mernis
	 * @param 	serialNo
	 * @return	mkkCertificate
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	private static MKKCertificate getCertificateByMernisAndSerialNo(String mernis, String serialNo) throws KSPException {
		try {
			Query<MKKCertificate> query = HibernateUtil.getSession().createQuery("select cert from MKKCertificate cert where cert.tcKimlikNo = :mernis and cert.serialNo = :serialNo");
			query.setParameter(QUERY_PARAM_SERIAL_NO, serialNo);
			query.setParameter(QUERY_PARAM_MERNIS, mernis);
		
			List<MKKCertificate> mkkCertificateList = query.list();
			if (!mkkCertificateList.isEmpty())
				return mkkCertificateList.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
	
	/**
	 * 
	 * @param 	certInfo
	 * @param 	relatedMbrOid
	 * @param 	isOcspCheck
	 * @return
	 * @throws 	KSPException
	 */
	private static MKKCertificate insertCertificate(CertificateInfo certInfo, String relatedMbrOid, boolean isOcspCheck) throws KSPException {
		MKKCertificate mkkCertificate =  new MKKCertificate();
		try {
			if (!isOcspCheck && StringUtils.isEmpty(certInfo.getOcspUrl()) && !isTestCard(certInfo.getTckn()))
				throw new KSPException(ErrorConstants.YT018_errorCode, "Nitelikli Sertifikanın OCSP URL bilgisi boş olmamalıdır");

			// Kök sertifikasının sistemde tanımlı olması gerekli kontrolü, tüm kökler çekilip kontrol ediliyor...
			String certStr = SignUtil.getInstance().addBeginEndToCertificate(certInfo.getCertificate());
			CACertificate issuerCert = SignUtil.getInstance().getCaCertificateByVerifying(certStr);

			Session session = HibernateUtil.getSession();

			mkkCertificate.setAd(certInfo.getName());
			mkkCertificate.setSoyad(certInfo.getSurName());
			mkkCertificate.setTip(KSPConstants.CERTIFICATE_TYPE_KISISEL);
			mkkCertificate.setUyruk(KSPConstants.TURKIYE);
			mkkCertificate.setIssuerDn(certInfo.getIssuerDn());
			mkkCertificate.setSerialNo(certInfo.getSerialNo());
			mkkCertificate.setValidFrom(certInfo.getValidFrom());
			mkkCertificate.setValidTo(certInfo.getValidTo());
			mkkCertificate.setCert(HibernateUtil.stringToClob(certStr));
			mkkCertificate.setSignatureAlgorithm(certInfo.getSignatureAlgorithm());
			mkkCertificate.setSignatureLength(certInfo.getSignatureLength());
			mkkCertificate.setCrlURL(certInfo.getCrlUrl());
			mkkCertificate.setAssigned(AccessControlConstants.YES_FLAG);
			mkkCertificate.setCaCert(issuerCert);
			mkkCertificate.setQualified(AccessControlConstants.YES_FLAG);
			mkkCertificate.setCertLoadDate(new MKKDateTime(true).toDateString());
			mkkCertificate.setRelatedMbrOid(relatedMbrOid);
			
			if (StringUtils.isNotBlank(mkkCertificate.getCrlURL()))
				mkkCertificate.setCheckCrlURL(SignUtil.getInstance().isCrlURLValid(mkkCertificate.getCrlURL()));
			else
				mkkCertificate.setCheckCrlURL(false);

			String mernis = certInfo.getTckn();
			
			if (mernis.length() > 11)
				mkkCertificate.setTcKimlikNo(mernis.substring(0, 11));
			else
				mkkCertificate.setTcKimlikNo(mernis);

			session.save(mkkCertificate);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return mkkCertificate;
	}
	
	/**
	 * Geçerli bir TCKN değilse, bu TCKN test kartına aittir. 
	 * 
	 * Örnek : 90000000028
	 * 
	 * @param tckn
	 * @return
	 * @throws KSPException
	 */
	private static boolean isTestCard(String tckn) throws KSPException {
		return !Tools.isValidIdentityNumber(tckn);
	}
	
	/**
	 * @param 	certOid
	 * @return	mbrUserCertificate
	 * @throws 	KSPException
	 */
	@SuppressWarnings("unchecked")
	private static MbrUserCertificate getMbrUserCertificate(String certOid) throws KSPException {
		try {
			Query<MbrUserCertificate> query = HibernateUtil.getSession().createQuery("select cert from MbrUserCertificate cert where cert.certificate.objid = :objid");
			query.setParameter(QUERY_PARAM_OBJID, certOid);
			List<MbrUserCertificate> mbrUserCertificateList = query.list();
			
			if (!mbrUserCertificateList.isEmpty())
				return mbrUserCertificateList.get(0);
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
	
	/**
	 * 
	 * @param 	certInfo
	 * @throws 	KSPException
	 */
	private static void validateCertificate(CertificateInfo certInfo) throws KSPException {
		Date now = new MKKDateTime().getDateTime();
		
		if (now.compareTo(certInfo.getValidTo()) >= 0)
			throw new KSPException(ErrorConstants.T101_errorCode, "Sertifikanızın kullanım süresi dolmuştur! TÜBİTAK BİLTEN'e başvurmanız gerekmektedir! \n");

		// Gecerli bir TCKN degilse bu kart test kartidir, nitelik hatasi verilmez
		if (!certInfo.isQualified() && !isTestCard(certInfo.getTckn()))
			throw new KSPException(ErrorConstants.T102_errorCode, "Nitelikli olmayan bir sertifika ile sisteme login olamazsınız.");
	}
	
	private static MbrUser checkAndReturnMbrUser(String logPrefix, String mernis, String userCode, String pentestFlag) throws KSPException{
		List<MbrUser> mbrUserList = getMbrUserList(mernis, userCode);
		
		if (mbrUserList.isEmpty())
			throwValidationException(logPrefix, ErrorConstants.MY61_errorCode, ERROR_DESC_USER_NOT_FOUND_MESSAGE, pentestFlag);
		
		// Returns active user
		for (MbrUser tempUser : mbrUserList) {
			if(tempUser.getOpStat().equals(KSPConstants.USER_ACTIVE))
				return tempUser;
		}
		
		// Decides error desc
		MbrUser mbrUser = mbrUserList.get(0);
		
		if (mbrUser.getOpStat().equals(KSPConstants.PASIF)) {
			if (mbrUser.getFailedLoginCount() >= 3)
				throwValidationException(logPrefix, ErrorConstants.MY65_errorCode, "Şifreniz 3 defa yanlış girildiği için kullanıcı hesabınız bloke olmuştur!", pentestFlag);
			else
				throwValidationException(logPrefix, ErrorConstants.MY62_errorCode, ERROR_DESC_USER_PASSIVE_MESSAGE, pentestFlag);
		}

		if (mbrUser.getOpStat().equals(KSPConstants.ISLEM_YAPAMAZ))
			throwValidationException(logPrefix, ErrorConstants.MY64_errorCode, "Kullanıcı durumu işlem yapamaz!", pentestFlag);
		
		return mbrUser;
	}

	/**
	 * 
	 * @param spIn
	 * @param user
	 * @param password
	 * @param certificateIdOid
	 * @param channel
	 * @param pentestFlag
	 * @return
	 * @throws KSPException
	 * @throws CSException
	 */
	private static SP validateUserPassword(String logPrefix, SP spIn, MbrUser user, String password, String certificateIdOid, String source, String pentestFlag) throws KSPException{
		SP userSPIn = new SP();
		userSPIn.put(PARAM_KEY_USER_NAME   , user.getMbrUsercode());
		userSPIn.put(PARAM_KEY_USER_OID    , user.getObjid());
		userSPIn.put(PARAM_KEY_PASSWORD    , password);
		userSPIn.put(PARAM_KEY_CERT_ID_OID , certificateIdOid);
		userSPIn.put(PARAM_KEY_SOURCE      , source);
		
		// Client Infos for LoginLog
		userSPIn.put(PARAM_KEY_CLIENT_ARCH             , spIn.getAsStringNotFound(PARAM_KEY_CLIENT_ARCH));
		userSPIn.put(PARAM_KEY_CLIENT_ENCODING         , spIn.getAsStringNotFound(PARAM_KEY_CLIENT_ENCODING));
		userSPIn.put(PARAM_KEY_CLIENT_IP               , spIn.getAsStringNotFound(PARAM_KEY_CLIENT_IP));
		userSPIn.put(PARAM_KEY_CLIENT_JAVA_VERSION     , spIn.getAsStringNotFound(PARAM_KEY_CLIENT_JAVA_VERSION));
		userSPIn.put(PARAM_KEY_CLIENT_LANG             , spIn.getAsStringNotFound(PARAM_KEY_CLIENT_LANG));
		userSPIn.put(PARAM_KEY_CLIENT_OS_NAME          , spIn.getAsStringNotFound(PARAM_KEY_CLIENT_OS_NAME));
		userSPIn.put(PARAM_KEY_CLIENT_RESOLUTION       , spIn.getAsStringNotFound(PARAM_KEY_CLIENT_RESOLUTION));
		userSPIn.put(PARAM_KEY_CLIENT_TIMEZONE         , spIn.getAsStringNotFound(PARAM_KEY_CLIENT_TIMEZONE));
		userSPIn.put(PARAM_KEY_CLIENT_SMARTCARD_DRIVER , spIn.getAsStringNotFound(PARAM_KEY_CLIENT_SMARTCARD_DRIVER));
		userSPIn.put(PARAM_KEY_SESSION_ID              , spIn.getAsStringNotFound(PARAM_KEY_SESSION_ID));
		userSPIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_VALIDATE_PASSWORD);
		
		SP validatePasswordResult = ServiceExecuter.executeInNewTx(userSPIn);
		
		String userNameStatus  = validatePasswordResult.getAsString(PARAM_KEY_USERNAME_STATUS);
		String loginState 	   = validatePasswordResult.getAsStringNotFound(PARAM_KEY_LOGIN_STATE);
		String passwordState   = validatePasswordResult.getAsStringNotFound(PARAM_KEY_PASSWORD);
		String userPswdStat    = validatePasswordResult.getAsStringNotFound(PARAM_KEY_USER_PSWD_STAT);
		int failedLoginCount   = validatePasswordResult.getIntOrZero(PARAM_KEY_FAILED_LOGIN_COUNT);
		int passwordDaysPassed = validatePasswordResult.getIntOrZero(PARAM_KEY_PASSWORD_DAYS_PASSED);
		
		if (userNameStatus.equals(AccessControlConstants.INVALID) || passwordState.equals(AccessControlConstants.INVALID))
			throwValidationException(logPrefix, ErrorConstants.MY60_errorCode, "Geçersiz kullanıcı adı veya şifre!", pentestFlag);
		
		SP spOut = new SP();
		
		if (loginState.equals(AccessControlConstants.LOGIN_SUCCEEDED)) {
			if (source.equals(BaseConstants.SOURCE_WEB) && passwordDaysPassed >= 90 ) {
				String errorDesc = "Şifrenizin kullanım süresi dolmuştur. Şifre değişikliği yapılmadan işleme devam edilemez.";
				MkkLogger.log(MkkLevel.INFO, logPrefix + errorDesc);
				throw new KSPException(ErrorConstants.MY66_errorCode, errorDesc);
			}
			else {
				if (passwordDaysPassed >= 90 || userPswdStat.equals(AccessControlConstants.PASIF))
					spOut.put(PARAM_KEY_PSWD_CHANGE, AccessControlConstants.PASSWORD_CHANGE_YES);
				else
					spOut.put(PARAM_KEY_PSWD_CHANGE, AccessControlConstants.PASSWORD_CHANGE_NO);
			}

			String infoMessage = prepareInfoMessage(failedLoginCount, passwordDaysPassed);
			spOut.put(PARAM_KEY_MKK_MESSAGE, infoMessage);
			spOut.put(PARAM_KEY_CORE_STATUS, "OK");
		}
		else {
			spOut.put(PARAM_KEY_CORE_MESSAGE, "");
			spOut.put(PARAM_KEY_CORE_STATUS, "FAIL");
		}

		return spOut;
	}
	
	/**
	 * 
	 * @param errorCode
	 * @param errorDesc
	 * @param pentestFlag
	 * @throws KSPException
	 */
	private static void throwValidationException(String logPrefix, String errorCode, String errorDesc, String pentestFlag) throws KSPException {
		if (StringUtils.equals(pentestFlag, KSPConstants.EVET)) {
			errorCode = PENTEST_AUTH_ERROR_CODE;
			errorDesc = PENTEST_AUTH_ERROR_DESC;
		}
		
		MkkLogger.log(MkkLevel.INFO, logPrefix + errorDesc);
		throw new KSPException(errorCode, errorDesc);
	}
	
	/**
	 * 
	 * @param failedLoginCount
	 * @param passwordDaysPassed
	 * @return
	 */
	private static String prepareInfoMessage(int failedLoginCount, int passwordDaysPassed) {
		StringBuilder infoMessage = new StringBuilder();
		if (failedLoginCount > 0)
			infoMessage.append(String.format("Şifreniz daha önce %d kez yanlış girilmiştir. %n", failedLoginCount));

		if (passwordDaysPassed < 90 && passwordDaysPassed >= 83)
			infoMessage.append(String.format("Şifrenizin %d gün sonra süresi dolacaktır. %n", (90 - passwordDaysPassed)));

		if (passwordDaysPassed >= 90)
			infoMessage.append("Şifrenizin kullanım süresi dolmuştur. Şifre değiştirme sayfasına yönlendirileceksiniz \n");

		return infoMessage.toString();
	}

}