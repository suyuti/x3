package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BUTTONSET_COLOR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CERTIFICATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CERT_SERIAL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_DOMAIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_ORGANIZATION_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_PASSWORD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_PSWD_CHANGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_SIGN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_USERNAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENVIRONMENT_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FULL_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISSUER_DN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_LONG_TEXT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PAGE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PASSWORD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PSWD_CHANGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SINGLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SOURCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_URL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VERSION;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_USERCODE;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSDefaultSession;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.aurora.utility.crypto.base.CSBase64;
import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.LoginLogMembers;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.common.RestClientUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.MksVersionInfo;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.menu.MKKMenu;
import tr.com.mkk.ksp.common.menu.MKKMenuUtil;
import tr.com.mkk.ksp.common.menu.orm.MkkMenuPage;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class MKKSession extends CSDefaultSession implements KSPConstants {
	
	private static final int DATE_CONVERTER_PARAMETER = 1000 * 60 * 60 * 24;

	/**
	 * Login sayfasında authentication yapıldıktan sonra kullanıcının tek bir üyede yetkisi varsa "İşlem Yapılacak Üye" ekranına uğramadan geçmesi için
	 * @param 	iBag
	 * @return
	 * @throws 	CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MKKSESSION_GET_AUTH_MBRS)
	public static CSBag getAuthMembers(CSBag iBag) throws CSException {
		CSBag oBag = new CSBag();
		
		try {
			Session session = HibernateUtil.getSession();
			
			MbrUser user = null;
			SP userSP = getDefinedUserForAccessControl();
			if (userSP.existsAndNotEmpty(PARAM_KEY_USER_OID))
				user = session.get(MbrUser.class, userSP.getAsString(PARAM_KEY_USER_OID));

			if (user != null) {
				Date lastPswdChange 	= user.getLastPaswChange();
				long diff 				= new MKKDateTime().getDateTime().getTime() - lastPswdChange.getTime();
				int passwordDaysPassed 	= Math.toIntExact (diff / DATE_CONVERTER_PARAMETER);
				String userPswdStat 	= user.getOpStat();

				// şifrenin kullanım süresi dolmuşsa
				if (passwordDaysPassed >= 90) {
					CSSession.getSession().setSessionParameter(PARAM_KEY_CORE_PSWD_CHANGE, AccessControlConstants.PASSWORD_CHANGE_YES);
					ExceptionHandler.throwCSException("Şifrenizin kullanım süresi dolmuştur.Şifre değişikliği yapılmadan işleme devam edilemez.");
				}
				// kullanıcı şifre durumu pasifse
				else if (userPswdStat.equals(AccessControlConstants.PASIF))
					CSSession.getSession().setSessionParameter(PARAM_KEY_CORE_PSWD_CHANGE, AccessControlConstants.PASSWORD_CHANGE_YES);
				else 
					CSSession.getSession().setSessionParameter(PARAM_KEY_CORE_PSWD_CHANGE, AccessControlConstants.PASSWORD_CHANGE_NO);
			}
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select distinct mbr.mbrId                     ");
			queryBuilder.append("    from MbrUserAuth as auth,                   ");
			queryBuilder.append("         Member as mbr                          ");
			queryBuilder.append("   where auth.mbrUser.mbrUsercode =:mbrUsercode ");
			queryBuilder.append("     and mbr.objid = auth.memberIdOid           ");
			
			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_USERCODE, iBag.get(PARAM_KEY_USER_CODE).toString());
			List<String> members = query.list();
			
			if (members.isEmpty())
				ExceptionHandler.throwCSException("Herhangi bir kurumda bu kullanıcıya ait yetki bulunmamaktadır!");
			else if (members.size() == 1) {
				String memberId = members.get(0);
				oBag.put(PARAM_KEY_SINGLE, "Y");
				SP memSP = new SP();
				memSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				memSP.put(PARAM_KEY_OID, user != null ? user.getMbrIdOid() : "");
				memSP = ServiceExecuter.execute(memSP);
				oBag.put(PARAM_KEY_MEMBER_CODE, memberId);

				CSSession.getSession().setSessionParameter(PARAM_KEY_CORE_ORGANIZATION_ID, memSP.getAsString(PARAM_KEY_MBR_ID));
			}
			else
				oBag.put(PARAM_KEY_SINGLE, "N");
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return oBag;
	}

	/**
	 * MKKSESSION_CONTROL_PASSWORD_CHANGE
	 * @param 	iBag
	 * @return
	 * @throws 	CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKKSESSION_CONTROL_PASSWORD_CHANGE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKKSESSION_CONTROL_PASSWORD_CHANGE)
	public static CSBag passwordChangeControl(CSBag iBag) throws CSException {
		CSBag oBag = new CSBag();

		try {
			Session session = HibernateUtil.getSession();

			MbrUser user = null;
			SP userSP = getDefinedUserForAccessControl();
			if (userSP.existsAndNotEmpty(PARAM_KEY_USER_OID))
				user = session.get(MbrUser.class, userSP.getAsString(PARAM_KEY_USER_OID));

			if (user != null) {
				Date lastPswdChange = user.getLastPaswChange();
				long diff = new MKKDateTime().getDateTime().getTime() - lastPswdChange.getTime();
				int passwordDaysPassed = Math.toIntExact(diff / DATE_CONVERTER_PARAMETER);
				String userPswdStat = user.getOpStat();
				
				// şifrenin kullanım süresi dolmuşsa
				if (passwordDaysPassed >= 90 || userPswdStat.equals(AccessControlConstants.PASIF))
					ExceptionHandler.throwCSException("Şifrenizin kullanım süresi dolmuştur.Şifre değişikliği yapılmadan işleme devam edilemez.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		
		return oBag;
	}

	/**
	 * 
	 * @param 	iBag
	 * @throws 	CSException
	 */
	@Override
	public CSBag authenticate(CSBag iBag) throws CSException {
		CSBag oBag = new CSBag();
		
		try {
			SP authenticateServiceSP = new SP();
			authenticateServiceSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_AUTHENTICATE_USER);
			authenticateServiceSP.put(PARAM_KEY_USER_CODE , iBag.get(PARAM_KEY_CORE_USERNAME).toString());
			authenticateServiceSP.put(PARAM_KEY_PASSWORD  , iBag.get(PARAM_KEY_CORE_PASSWORD).toString());
			authenticateServiceSP.put(PARAM_KEY_SOURCE    , String.valueOf(BaseConstants.CHANNEL_SCREEN));
			
			if (iBag.existsBagKey(PARAM_KEY_CERTIFICATE)) {
				authenticateServiceSP.put(PARAM_KEY_MERNIS , iBag.get(PARAM_KEY_ISSUER_DN).toString());
				authenticateServiceSP.put(PARAM_KEY_CORE_SIGN , iBag.get(PARAM_KEY_CORE_SIGN).toString());
				authenticateServiceSP.put(PARAM_KEY_CERT_SERIAL_NO, iBag.existsBagKey(PARAM_KEY_CERTIFICATE));
			}
			
			SP authenticateResultSP = ServiceExecuter.execute(authenticateServiceSP);
			
			// Setting session parameters
			setSessionParameter(CS_SESSION_PARAM_KEY_CORE_USER_FULLNAME, 		authenticateResultSP.getAsString(PARAM_KEY_FULL_NAME));
			setSessionParameter(CS_SESSION_PARAM_KEY_CORE_USER_CODE, 			authenticateResultSP.getAsString(PARAM_KEY_USER_CODE));
			setSessionParameter(CS_SESSION_PARAM_KEY_CORE_USER_OID,				authenticateResultSP.getAsString(PARAM_KEY_USER_OID));
			setSessionParameter(CS_SESSION_PARAM_KEY_CORE_USER_TYPE, 			authenticateResultSP.getAsString(PARAM_KEY_USER_TYPE));
			setSessionParameter(CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID, 	    authenticateResultSP.getAsString(PARAM_KEY_MBR_ID));
			setSessionParameter(CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_TITLE, 	authenticateResultSP.getAsString(PARAM_KEY_MBR_TITLE));
			setSessionParameter(CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_CLASS,   authenticateResultSP.getAsString(PARAM_KEY_MBR_CLASS_CODE));
			setSessionParameter(CS_SESSION_PARAM_KEY_CORE_ENVIRONMENT_DESC, 	authenticateResultSP.getAsString(PARAM_KEY_ENVIRONMENT_DESC));
			setSessionParameter(CS_SESSION_PARAM_KEY_CORE_BUTTONSET_COLOR, 		authenticateResultSP.getAsString(PARAM_KEY_BUTTONSET_COLOR));
			setSessionParameter(CS_SESSION_PARAM_KEY_CORE_DOMAIN, 				KSPConstants.MKK_CODE);
			setSessionParameter(CS_SESSION_PARAM_KEY_CORE_UST_ORGANIZATION_ID, 	"");
			setSessionParameter(CS_SESSION_PARAM_KEY_CORE_ENVIRONMENT, 			ConfigurationFacade.getInstance().getProperty("instanceId").toUpperCase());
			setSessionParameter(CS_SESSION_PARAM_KEY_CORE_INSTANCE_ID,          ConfigurationFacade.getInstance().getProperty("instanceId").toUpperCase() + " " + authenticateResultSP.getAsString(PARAM_KEY_VERSION));
			
			if (StringUtils.equals(authenticateResultSP.getAsStringNotFound(PARAM_KEY_PSWD_CHANGE), AccessControlConstants.PASSWORD_CHANGE_YES))
				setSessionParameter(PARAM_KEY_CORE_PSWD_CHANGE, AccessControlConstants.PASSWORD_CHANGE_YES);
			else
				setSessionParameter(PARAM_KEY_CORE_PSWD_CHANGE, AccessControlConstants.PASSWORD_CHANGE_NO);
			
			oBag.put(PARAM_KEY_MKK_MESSAGE  , authenticateResultSP.getAsString(PARAM_KEY_MKK_MESSAGE));
			oBag.put(PARAM_KEY_CORE_STATUS  , authenticateResultSP.getAsString(PARAM_KEY_CORE_STATUS));
			oBag.put(PARAM_KEY_IS_LONG_TEXT , "0");
			
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return oBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_FAILED_LOGIN_COUNT_MESSAGE)
	public static CSBag failedLoginCountMessage(CSBag inBag) throws KSPException, CSException {
		CSBag outBag = new CSBag();
		List<Date> logDatesList = AccessControlUtil.getFailedLoginLogList(inBag.get(PARAM_KEY_USER_OID).toString());
		
		if(logDatesList.isEmpty())
			return outBag;

		StringBuilder warningMessage = new StringBuilder();
		warningMessage.append("Son başarılı girişinizden itibaren hesabınıza " + logDatesList.size() + " kez hatalı şifre girişi denemesi yapılmıştır. \n");

		for (Date date : logDatesList)
			warningMessage.append(KSPConstants.LIST_SEPARATOR + " " + MKKDateTimeUtil.formatAsDateTimeDot(date) + System.lineSeparator());

		outBag.put("FAILED_LOGIN_COUNT_MESSAGE", warningMessage.toString());

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_SESSION_SELECT_MEMBER)
	public static CSBag selectMember(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();

			String memberId = inBag.get("MEMBERKOD").toString();
			String userKod = CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_USERNAME).toString();
			
			SP userSP = new SP();
			userSP.put(PARAM_KEY_USER_CODE, userKod);
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP = ServiceExecuter.execute(userSP);
			
			MbrUser mbrUser = null;
			if (userSP.existsAndNotEmpty(PARAM_KEY_USER_OID))
				mbrUser = session.get(MbrUser.class, userSP.getAsString(PARAM_KEY_USER_OID));
			
			if (mbrUser != null) {
				SP memberSp = new SP();
				memberSp.put("MEMBER_ID", memberId);
				memberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				memberSp = ServiceExecuter.execute(memberSp);

				if (memberSp.existsKey("MBR_OID")) {
					MkkLogger.log(MkkLevel.INFO, "Kullanici : " + userKod + " Uye : " + memberId + " yetki listesi aranacak : ");
					List<String> authList = MKKMenuUtil.getMbrUserAuthForMenu(userKod, memberId);
					
					if (authList.isEmpty())
						ExceptionHandler.throwCSException("Lütfen kurum seçiminde ekrana gelen ve yetkinizin olduğu bir kurum seçiniz.");

					StringBuilder coreGlobalBuilder = new StringBuilder();
					String tagClosure = "\"/>";
					
					coreGlobalBuilder.append(" <globals> ");
					coreGlobalBuilder.append("      <g status=\"1\" name=\"organization\"      key=\"CORE_ORGANIZATION_ID\"    global=\"1\" value=\"" + memberId + tagClosure);
					coreGlobalBuilder.append("      <g status=\"1\" name=\"membertitle\"       key=\"CORE_MEMBER_TITLE\"       global=\"1\" value=\"" + memberSp.getAsString(PARAM_KEY_MBR_TITLE) + tagClosure);
					coreGlobalBuilder.append("      <g status=\"1\" name=\"fullname\"          key=\"CORE_FULLNAME\"           global=\"1\" value=\"" + mbrUser.getFirstName() + " " + mbrUser.getLastName() + tagClosure);
					coreGlobalBuilder.append("      <g status=\"1\" name=\"username\"          key=\"CORE_USERNAME\"           global=\"1\" value=\"" + mbrUser.getMbrUsercode() + tagClosure);
					coreGlobalBuilder.append("      <g status=\"0\" name=\"useroid\"           key=\"CORE_USEROID\"            global=\"1\" value=\"" + mbrUser.getObjid() + tagClosure);
					coreGlobalBuilder.append("      <g status=\"0\" name=\"userType\"          key=\"CORE_USER_TYPE\"          global=\"1\" value=\"" + mbrUser.getMbrUserType() + tagClosure);
					coreGlobalBuilder.append("      <g status=\"0\" name=\"organizationTitle\" key=\"CORE_ORGANIZATION_TITLE\" global=\"1\" value=\"" + memberSp.getAsString(PARAM_KEY_MBR_TITLE) + tagClosure);
					coreGlobalBuilder.append("      <g status=\"0\" name=\"organizationClass\" key=\"CORE_ORGANIZATION_CLASS\" global=\"1\" value=\"" + memberSp.getAsString(PARAM_KEY_MBR_CLASS_CODE) + tagClosure);
					coreGlobalBuilder.append("      <g status=\"0\" name=\"environmentDesc\"   key=\"CORE_ENVIRONMENT_DESC\"   global=\"1\" value=\"" + CSSession.getSession().getSessionParameter("CORE_ENVIRONMENT_DESC").toString() + tagClosure);
					coreGlobalBuilder.append("      <data user=\"" + mbrUser.getMbrUsercode() + "\" domain=\"MKK\" language=\"tr\"/>");
					coreGlobalBuilder.append(" </globals> ");
					
					outBag.put("CORE_GLOBALS", coreGlobalBuilder.toString());

					CSSession.getSession().setlargeDataPermission(true);
					CSSession.getSession().setSessionParameter(PARAM_KEY_CORE_ORGANIZATION_ID, memberId);
					CSSession.getSession().setSessionParameter("CORE_MEMBER_TITLE", memberSp.getAsString(PARAM_KEY_MBR_TITLE));
					CSSession.getSession().setSessionParameter("CORE_ORGANIZATION_TITLE", memberSp.getAsString(PARAM_KEY_MBR_TITLE));
					CSSession.getSession().setSessionParameter("CORE_ORGANIZATION_CLASS", memberSp.getAsString(PARAM_KEY_MBR_CLASS_CODE));

					LoginLogMembers loginMember = new LoginLogMembers();
					loginMember.setMbrIdOid(memberSp.getAsString("MBR_OID"));
					loginMember.setMbrUserCodeOid(userSP.getAsString(PARAM_KEY_USER_OID));
					loginMember.setLogDate(new MKKDateTime().getDateTime());
					session.save(loginMember);
					session.flush();
				}
				else
					ExceptionHandler.throwCSException("Üye kodu tanımlı olmalıdır");
			}
			else
				ExceptionHandler.throwCSException("Kullanıcı kodu tanımlı olmalıdır");
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		
		return outBag;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see tr.com.mkk.aurora.auroracore.utility.CSSession#authorize(tr.com.mkk.aurora. auroracore.utility.CSBag)
	 */
	@Override
	public CSBag authorize(CSBag iBag) throws CSException {
		CSBag oBag = new CSBag();
		
		try {
			String mbrCode  = CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_ORGANIZATION_ID).toString();
			String userCode = CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_USERNAME).toString();
			MKKMenu mkkMenu = new MKKMenu(userCode, mbrCode);
			String menuEBML = mkkMenu.getMenuEbml();
			
			oBag.put(PARAM_KEY_CORE_MESSAGE, CSBase64.encode(menuEBML, "utf-8"));
			oBag.put(PARAM_KEY_CORE_STATUS, "MENU");
			
			setSessionParameter(PARAM_KEY_CORE_DOMAIN, "MKK");
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return oBag;
	}

	/**
	 * MKK_SESSION_MENU_PAGE
	 * @param 	inBag
	 * @return
	 * @throws 	CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SESSION_MENU_PAGE)
	public static CSBag mkkMenuPage(CSBag inBag) throws CSException {
		CSBag returnBag = new CSBag();

		try {
			String mkkMenuWarningText = CacheUtil.getGeneralParamByKeyCode(KSPConstants.MKK_MENU_WARNING_TEXT,
			        "Merkezi Kaydi Sistemde gerçekleştirdiğiniz işlem ve raporlamalarınızın sadece yetkili olduğunuz kurumlar adına, kişisel verilerin korunması ve sermaye piyasası mevzuatına uygun olarak yapılması gerektiği, yapılan tüm işlemlerin iz kaydının saklandığı, herhangi bir nedenle yetki aşımı ile işlem yapıldığında, kurumsal ve şahsi sorumluluğunuzun doğacağı hususunu hatırlatırız.")
			        .getKeyValue();
			String mkkMenuWarningTitle = CacheUtil.getGeneralParamByKeyCode(KSPConstants.MKK_MENU_WARNING_TITLE, "UYARI :").getKeyValue();
			returnBag.put("MKK_MENU_WARNING_TEXT", mkkMenuWarningText);
			returnBag.put("MKK_MENU_WARNING_TITLE", mkkMenuWarningTitle);

		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}

		return returnBag;
	}
	
	/**
	 * 
	 * @return
	 * @throws 	CSException
	 * @throws 	KSPException
	 */
	private static SP getDefinedUserForAccessControl() throws CSException, KSPException{
		SP serviceSP = new SP();
		serviceSP.put(PARAM_KEY_USER_CODE, CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_USERNAME).toString());
		serviceSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		serviceSP = ServiceExecuter.execute(serviceSP);
		return serviceSP;
	}

	/**
	 * MKK_SESSION_LOGIN_TO_MKS4
	 * 
	 * @param 	inBag
	 * @return
	 * @throws 	CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SESSION_GET_MKS4_URL)
	public static CSBag getMKS4Url(CSBag inBag) throws CSException {
		
		CSBag returnBag = new CSBag();
		String pageName = inBag.get(PARAM_KEY_PAGE_NAME).toString();
		String userCodeInSession = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString();
		String senderMemberCode  = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString();
		String logPrefix = String.format("getMKS4Url: userCode [%s], senderMemberCode [%s], pageName [%s] >> ", userCodeInSession, senderMemberCode, pageName);
		
		try {
			if (!senderMemberCode.equals(KSPConstants.MKK_CODE) && isOpenForMKK(pageName)) {
				MkkLogger.log(MkkLevel.WARN, logPrefix + "The screen is only open for MKK!!");
				return returnBag;
			}
			
			MbrUser mbrUser = AccessControlUtil.getMemberUser(userCodeInSession);
			if(mbrUser == null) {
				MkkLogger.log(MkkLevel.WARN, logPrefix + "User information not found !!");
				return returnBag;
			}
			
			String mks4LoginServiceUrl = CacheUtil.getGeneralParamValue(KSPConstants.GP_MKS4_LOGIN_SERVICE_URL, "http://mks4web.mkk.com.tr/mks-core/login-request");
			String mks4LoginSecretKey  = CacheUtil.getGeneralParamValue(KSPConstants.GP_MKS4_LOGIN_SECRET_KEY , "vkEMHn6nku5GdZ3Wn5gaTGw0zFobOB4RiPkRwZBovFrnmG+bnAfKXMKsk2geRBoD5XBSQoKe2++JaV3xhS+NOQ==");
			int serviceConnTimeout     = Integer.parseInt(CacheUtil.getGeneralParamValue(KSPConstants.GP_MKS4_LOGIN_SERVICE_CONN_TIMEOUT, "10000"));
			int serviceReadTimeout     = Integer.parseInt(CacheUtil.getGeneralParamValue(KSPConstants.GP_MKS4_LOGIN_SERVICE_READ_TIMEOUT, "20000"));
			
			Map<String, String> headerParams = new HashMap<>();
			headerParams.put("secret", mks4LoginSecretKey);
			
			Map<String, String> bodyParams = new HashMap<>();
			bodyParams.put("userCode"		 , mbrUser.getMbrUsercode());
			bodyParams.put("userType"		 , mbrUser.getMbrUserType().getUserMbrType());
			bodyParams.put("userFullName"	 , mbrUser.getFirstName() + " " + mbrUser.getLastName());
			bodyParams.put("mernis"			 , String.valueOf(mbrUser.getMernis()));
			bodyParams.put("memberId"		 , CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString());
			bodyParams.put("memberCode"		 , CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_CLASS).toString());
			bodyParams.put("memberTitle"	 , CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_TITLE).toString());
			bodyParams.put("mksVersion"		 , MksVersionInfo.getMajorProjectVersion());
			bodyParams.put("redirectPageCode", pageName);
			
			Map<String, Object> result = RestClientUtil.callPostMethod(mks4LoginServiceUrl, serviceConnTimeout, serviceReadTimeout, bodyParams, headerParams);
			
			returnBag.put(PARAM_KEY_URL, String.valueOf(result.getOrDefault("responseText", "")));
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + "Error occured !!", e);
			ExceptionHandler.throwCSException(e);
		}

		return returnBag;
	}
	
	@SuppressWarnings("unchecked")
	private static boolean isOpenForMKK(String pageName) throws DaoException {
		Query<MkkMenuPage> query = HibernateUtil.getSession().createQuery("select 1 from MkkMenuPage mmp where mmp.pageName = :pageName and imageName = 'M'");
		query.setReadOnly(true);
		query.setParameter("pageName", pageName);
		
		return !query.list().isEmpty();
	}
	
}