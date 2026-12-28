package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.core.util.UUIDGenerator;
import tr.com.mkk.ksp.member.orm.Member;

/**
 * YT26 Şifre Bastırma Ekranı
 */
public class YT26AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT26_SAVE_MESSAGE)
	public static CSBag saveMessage(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spMes = createMessage(inBag, KSPConstants.YETKI, inBag.get("PURPOSE").toString());
			outBag = SPUtil.copySPIntoCSBag(spMes);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT26_GET_ALL_MEMBERS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT26_GET_ALL_MEMBERS)
 public static CSBag getAllMembers(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			SP spUyeler = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_ALL_MEMBERS));

			for (int i = 0; i < spUyeler.getSize("LIST"); i++) {
				outBag.put("UYELER", i, "SECIM", 0);
				outBag.put("UYELER", i, "UYE_KODU", spUyeler.getAsString("LIST", i, "MBR_ID"));
				outBag.put("UYELER", i, "UYE_ADI", spUyeler.getAsString("LIST", i, "MBR_TITLE"));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Service Name : MKK_YT26_GET_UNIQUE_ID
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT26_GET_UNIQUE_ID)
	public static CSBag getUniqueId(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP privilageSP = askForPrivilage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_SEND_PASSWORD, false);

			outBag.put("UNIQUE_ID", UUIDGenerator.getUUID());
			outBag.put("HAVE_PRIVILAGE", privilageSP.existsKey("AUTH_ID_OID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT26_PASS_CHANGE_COUNT, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT26_PASS_CHANGE_COUNT)
	public static CSBag passChangeCount(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP passSP = new SP();
		try {

			passSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_CONTROL_PASS_CHG_COUNT);
			passSP.put("USERCODE", inBag.get("USERCODE").toString());
			SP passSPout = ServiceExecuter.execute(passSP);
			outBag.put("PASS_COUNT", passSPout.getAsString("PASSWDCHANGECOUNT"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Service Name : MKK_YT26_PRINT_USERNAME_PASSWORD
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws DaoException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT26_PRINT_USERNAME_PASSWORD)
	public static CSBag printUserNamePassword(CSBag inBag) throws CSException, DaoException {
		CSBag outBag = new CSBag();
		Session session = null;
		SP spin = new SP();

		try {
			session = HibernateUtil.getSession();
			inBag.put("PURPOSE", AccessControlConstants.PRINT_USERNAME_PASSWORD);
			CSBag messageBag = saveMessage(inBag);
			
			String msgIdOid = messageBag.get(KSPConstants.MESSAGE_PARAM_MESSAGE_OID).toString();
			String userType = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_TYPE).toString();
			String senderMember = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString();

			SP userSP = new SP();
			userSP.put("USER_CODE", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP = ServiceExecuter.execute(userSP);

			MbrUser senderUser = session.get(MbrUser.class, userSP.getAsString("USER_OID"));
			String environment = ConfigurationFacade.getInstance().getProperty("instanceId").toUpperCase();
			spin.put(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE, senderMember);

			SP user = new SP();
			user.put("USER_CODE", inBag.get("USERCODE").toString());
			user.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			user = ServiceExecuter.execute(user);

			MbrUser mbrUser = session.get(MbrUser.class, user.getAsString("USER_OID"));
			if(!(senderMember.equals(KSPConstants.MKK_CODE) || userType.equals(KSPConstants.MKK_KULLANICISI))
					&& !CacheHelper.getCacheByOid(mbrUser.getMbrIdOid(), Member.class).getMbrId().equals(senderMember))
				ExceptionHandler.throwCSException("Sadece giriş yapılan üyeye ait kullanıcılara şifre basabilirsiniz.");
			
			AccessControlUtil.checkUserBannedControl(mbrUser.getMbrUserType().getUserMbrType(), String.valueOf(mbrUser.getMernis()), false);

			spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_PRINT_USERNAME_PASSWORD);
			spin.put("ISLEMTIP", AccessControlConstants.YT26_TYPE_SINGLE);
			spin.put("MBR_ID", inBag.get("SELECTED_MBR_ID").toString());
			spin.put("USERCODE", inBag.get("USERCODE").toString());
			spin.put("SENDER_USER", senderUser.getMbrUsercode());
			spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, "1");
			spin.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, msgIdOid);
			
			String eposta = inBag.get("EPOSTA").toString();
			
			if(!StringUtils.isBlank(eposta)) {
				Pattern p = Pattern.compile(KSPConstants.EMAIL_REG_EX);
				Matcher m = p.matcher(eposta);
				if (!m.matches())
					throw new KSPException(ErrorConstants.F007_errorCode, "E-mail adresi normlara uygun olmalıdır");
			}
			spin.put("TEMP_EMAIL", eposta);
			SP spout = ServiceExecuter.execute(spin);

			outBag.put("CORE_DATA", 0, "NAME", spout.getAsString("PRINT", 0, "NAME").concat(" ").concat(spout.getAsString("PRINT", 0, "SURNAME")));
			outBag.put("CORE_DATA", 0, "SURNAME", spout.getAsString("PRINT", 0, "SURNAME"));
			outBag.put("CORE_DATA", 0, "TITLE", spout.getAsString("PRINT", 0, "TITLE"));
			outBag.put("CORE_DATA", 0, "USERNAME", spout.getAsString("PRINT", 0, "USERNAME"));
			outBag.put("CORE_DATA", 0, "PASSWORD", spout.getAsString("PRINT", 0, "PASSWORD"));
			outBag.put("CORE_DATA", 0, "ADDRESS", spout.getAsString("PRINT", 0, "ADDRESS"));
			outBag.put("CORE_DATA", 0, "WARD", spout.getAsString("PRINT", 0, "WARD"));
			outBag.put("CORE_DATA", 0, "CITY", spout.getAsString("PRINT", 0, "CITY"));
			outBag.put("CORE_DATA", 0, "DISTRICT", spout.getAsString("PRINT", 0, "DISTRICT"));
			outBag.put("CORE_DATA", 0, "TOWNSHIP", spout.getAsString("PRINT", 0, "TOWNSHIP"));
			outBag.put("CORE_DATA", 0, "PROVINCE", spout.getAsString("PRINT", 0, "PROVINCE"));
			outBag.put("CORE_DATA", 0, "POSTAL_CODE", spout.getAsString("PRINT", 0, "POSTAL_CODE"));
			outBag.put("CORE_DATA", 0, "ENVIRONMENT", environment);
			
			
			SP spNotif = new SP();
			SPUtil.copyCSBagIntoSP(messageBag, spNotif);
			spNotif.put("MEMBER_ID", inBag.get("MBR_ID").toString());
			spNotif.put("USERCODE", inBag.get("USERCODE").toString());
			spNotif.put("ISLEM_TIPI",  AccessControlConstants.YT26_TYPE_SINGLE);

			makeNotification(spNotif, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, "1", false);

			createScreenMessage(outBag, "işleminiz başarılı bir şekilde gerçekleştirilmiştir. Message id: " + messageBag.get(KSPConstants.MESSAGE_PARAM_MESSAGE_ID).toString());
			
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	
	/**
	 * Service Name : MKK_YT26_PRINT_MULTI_USERNAME_PASSWORD
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws DaoException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT26_PRINT_MULTI_USERNAME_PASSWORD)
	public static CSBag printMultiUserNamePassword(CSBag inBag) throws CSException, DaoException {
		CSBag outBag = new CSBag();
		SP spin = new SP();

		try {
			inBag.put("PURPOSE", AccessControlConstants.PRINT_MULTI_USERNAME_PASSWORD);
			CSBag messageBag = saveMessage(inBag);
			
			String msgIdOid = messageBag.get(KSPConstants.MESSAGE_PARAM_MESSAGE_OID).toString();
			
			if (!CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString().equals(KSPConstants.MKK_CODE))
				ExceptionHandler.throwCSException("Mesajı gönderen kullanıcı MKK kullanıcısı olmalıdır");

			spin.put(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE, CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			spin.put("SENDER_USER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			
			spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_PRINT_USERNAME_PASSWORD);
			spin.put("ISLEMTIP", AccessControlConstants.YT26_TYPE_MULTI);
			spin.put("MBR_ID", inBag.get("MBR_ID").toString());
			
			int userCount = 0;
			int maxMultiPrintCount = Integer.parseInt(CacheUtil.getGeneralParamValue(AccessControlConstants.YT26_MAX_MULTI_PRINT_PASSWORD_COUNT, "20"));
			StringBuilder userCodeList = new StringBuilder("");
			for (int i = 0; i < inBag.getSize("LIST"); ++i) {
				if (inBag.get("LIST", i, "CHECK").toString().equals("1")) {
					userCodeList.append(inBag.get("LIST", i, "USERCODE").toString() + ",");
					userCount++;
					if(userCount > maxMultiPrintCount)
						throw new CSException(0, "Tek Seferde En fazla "+maxMultiPrintCount+" kullanıcıya toplu şifre basılabilir.");
					
				}
			}
			
			if(StringUtils.isEmpty(userCodeList.toString()))
				throw new CSException(0, "Şifre basılacak kayıt bulunamadı. Lütfen tablodan seçim yapınız.");
				
			
			spin.put("USER_CODE_LIST", StringUtils.removeEnd(userCodeList.toString(), ","));
			spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, "1");
			spin.put(KSPConstants.MESSAGE_PARAM_MESSAGE_OID, msgIdOid);
			String eposta = inBag.get("EPOSTA").toString();
			
			Pattern p = Pattern.compile(KSPConstants.EMAIL_REG_EX);
			Matcher m = p.matcher(eposta);
			if (!m.matches())
				throw new KSPException(ErrorConstants.F007_errorCode, "E-mail adresi normlara uygun olmalıdır");
			
			spin.put("TEMP_EMAIL", eposta);
			ServiceExecuter.execute(spin);
		
			SP spNotif = new SP();
			SPUtil.copyCSBagIntoSP(messageBag, spNotif);
			spNotif.put("MEMBER_ID", inBag.get("MBR_ID").toString());
			spNotif.put("ISLEM_TIPI", AccessControlConstants.YT26_TYPE_MULTI);
			
			makeNotification(spNotif, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, "1", false);
			
			createScreenMessage(outBag, "işleminiz başarılı bir şekilde gerçekleştirilmiştir. Message id: " + messageBag.get(KSPConstants.MESSAGE_PARAM_MESSAGE_ID).toString());
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Service Name : MKK_YT26_SEND_PASSWORD
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT26_SEND_PASSWORD)
	public static CSBag sendPassword(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP messageSP = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_SEND_PASSWORD);
			
			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_SEND_USER_PASSWORD);
			serviceSP.put("USER_CODE", inBag.get("USER_CODE").toString());
			serviceSP.put("MEMBER_CODE", inBag.get("MEMBER_CODE").toString());
			serviceSP.put("PHONE_NUMBER", inBag.get("PHONE_NUMBER").toString());
			serviceSP.put("MESSAGE_OID", messageSP.getAsString("MESSAGE_OID"));
			
			ServiceExecuter.execute(serviceSP);

			createScreenMessage(outBag, "Şifre başarılı bir şekilde gönderilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	

	/**
	 * Service Name : MKK_LIST_USER_FOR_YT26
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_LIST_USER_FOR_YT26, messagePurpose =AuroraPurposeEnum.PURPOSE_MKK_LIST_USER_FOR_YT26)
	public static CSBag listUser(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT ");
			queryBuilder.append("a.MBR_USERCODE, ");
			queryBuilder.append("nvl(a.FIRST_NAME,''), ");
			queryBuilder.append("nvl(a.LAST_NAME,''), ");
			queryBuilder.append("nvl(a.USER_TITLE,'') ");
			queryBuilder.append("FROM ");
			queryBuilder.append("MBR_USERS a, ");
			queryBuilder.append("MEMBERS m  ");
			queryBuilder.append("WHERE ");
			queryBuilder.append("m.MBR_ID = :mbrId and ");
			queryBuilder.append("a.RECORD_STATUS = 'A' and ");
			queryBuilder.append("m.RECORD_STATUS = 'A' and ");
			queryBuilder.append("m.OBJID = a.MBR_ID_OID ");
			queryBuilder.append("ORDER BY a.MBR_USERCODE");
			 
			NativeQuery<Object[]> query = HibernateUtil.getSession().createSQLQuery(queryBuilder.toString());
			query.setParameter("mbrId", inBag.get("MBR_ID").toString());
			
			List<Object[]> list = query.list();
			int i = 0;
			for (Object[] row : list) {
				outBag.put("LIST", i, "USERCODE", StringUtils.stripToEmpty((String)row[0]));
				outBag.put("LIST", i, "TITLE",  StringUtils.stripToEmpty((String)row[1]) + " " + StringUtils.stripToEmpty((String)row[2]) + " " + StringUtils.stripToEmpty((String)row[3]));
				i++;
			}
			createScreenMessage(outBag, "Uyeler Listelendi.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}