package tr.com.mkk.ksp.accesscontrol;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADDRESS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADDRESS1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADDRESS2;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADDRESS3;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMBIENT_INFORMATION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHANNEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CITY_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CITY_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUNTRY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUNTY_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DISTRICT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EMAIL_SUBJECT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PASSWORD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_POSTAL_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PRINT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PRINT_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROVINCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_PARAM_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SOYAD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUBJECT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SURNAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SYNC_SEND;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEMP_EMAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEMP_PASSWORD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TOWNSHIP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TO_ADDRESS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UNVAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USERCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USERNAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_WARD;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.PasswdChangeLogs;
import tr.com.mkk.ksp.account.orm.Country;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CountryModel;
import tr.com.mkk.ksp.core.model.MbrUserModel;
import tr.com.mkk.ksp.core.model.NotificationTemplateModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;

@Component(name = MksComponent.AccessControl)
public class YT26 {

	private static final String PROCESS_TYPE_SINGE = "S";
	private static final String TEMPLATE_CODE_SEND_PASSWORD = "SEND_PASSWORD";

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_PRINT_USERNAME_PASSWORD <br>
	 * <b>Amac: </b>Yeni tanımlanan kullanıcı için sisteme ilk login olurken kullanacağı şifre basılır. Şifresini kaybeden bir kullanıcı için de talep doğrultusunda yeni şifre basım işlemi YT26 Şifre
	 * Basım ekranından gerçekleştirilir. <br>
	 * <b>Spec: </b> http://confluence.mkk.com.tr/pages/viewpage.action?pageId=9012044 <br>
	 * <b>Input: </b>ISLEMTIP,MBR_ID,MSG_ID_OID,USERCODE{İslemTipi= S oldugu durumda} <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>NAME,SURNAME,USERNAME,PASSWORD,ADDRESS WARD,POSTAL_CODE,DISTRICT,TOWNSHIP,PROVINCE_CITY
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	 
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_PRINT_USERNAME_PASSWORD)
	public SP printUserNamePassword(SP spin) throws KSPException {

		SP spout = new SP();
		Country cntry = new Country();
		String islemTip = spin.getAsString("ISLEMTIP");
		Session session = null;
		String address = "";
		String ward = "";
		String postalCode = "";
		String city = "";
		String province = "";
		String district = "";
		String township = "";
		String title = "";

		if (islemTip.equals(AccessControlConstants.YT26_TYPE_SINGLE)) {

			try {
				session = HibernateUtil.getSession();
				String userCode = spin.getAsString(PARAM_KEY_USERCODE);

				SP userSP = new SP();
				userSP.put(PARAM_KEY_USER_CODE, userCode);
				userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
				userSP = ServiceExecuter.execute(userSP);

				MbrUser user = session.get(MbrUser.class, userSP.getAsString("USER_OID"));

				if (user.getFailedLoginCount() >= 3) {
					spin.put("RECEIVER", "MKK");
					spin.put("SENDER", spin.getAsString("SENDER_USER"));
					spin.put("SENDER_TYPE", user.getMbrUserType().getUserMbrType());
					spin.put("USER_OID", user.getObjid());
					spin.put("KURUM_OID", user.getMbrIdOid());
					spin.put("KULLANICI_TIPI", user.getMbrUserType().getObjid());
					spin.put("ISLEM_DURUMU", KSPConstants.AKTIF);
					spin.put("ISLEM_YAPAMAMA_NEDENI", user.getOpStatSubType());
					spin.put(PARAM_KEY_AD, user.getFirstName());
					spin.put("NOT_TARIHI", new MKKDateTime(true).toDateString());
					spin.put("NOT", "YT26 Şifre Basım");
					spin.put(PARAM_KEY_SOYAD, user.getLastName());
					spin.put(PARAM_KEY_UNVAN, user.getTitle());
					spin.put("IS_TEL", user.getTel());
					spin.put("ADRES_IRTIBAT_CEP_NO", user.getTel());
					spin.put("EMAIL_ADRESI", user.getEmail());
					spin.put("UYRUK", ServiceExecuter.execute(  new SP().setServiceName(MksServiceEnum.ACCOUNT_GET_COUNTRY_BY_OID).put(
					                "COUNTRY_OID", user.getCountryCodeOid())).getAsString(PARAM_KEY_COUNTRY_CODE));
					spin.put("TEMSILCI_TURU", user.getAgentTypeOid());
					spin.put("IS_PORTAL_USER", StringUtils.equals(user.getPortalUser(), AccessControlConstants.YES_FLAG) ? 1 : 0);
					spin.put("DEPARTMAN", user.getDepartmentInfo() != null ? user.getDepartmentInfo().getObjid() : "");
					spin.put(PARAM_KEY_PURPOSE, AccessControlConstants.PURPOSE_UPDATE_USER);
					spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, "1");
					spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_UPDATE_USER);
					spout = ServiceExecuter.executeInNewTx(spin);

					spin.put("OBJID", spout.getAsString("UPDATE_ENTRY_OID"));
					spin.put("OP_TYPE", "UPDATE");
					spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_APPROVE_USER_ENTRIES);
					ServiceExecuter.executeInNewTx(spin);

				}
				SP spMemberAddress = new SP();
				spMemberAddress.put("MBR_ID_OID", user.getMbrIdOid());
				spMemberAddress.setServiceName(MksServiceEnum.ACCOUNT_GET_ADDRESS_OF_MEMBER);
				spMemberAddress = ServiceExecuter.execute(spMemberAddress);

				Member member = AccessControlUtil.getMemberByOid(user.getMbrIdOid());
				if (member.getTitle() != null) {
					title = member.getTitle();
				}
				if (spMemberAddress.existsAndNotBlank(PARAM_KEY_COUNTRY_CODE)) {
					cntry = new CountryModel().findByCountryCode(spMemberAddress.getAsString(PARAM_KEY_COUNTRY_CODE));
				}
				if (spMemberAddress.existsAndNotBlank(PARAM_KEY_ADDRESS1)) {
					address += " " + spMemberAddress.getAsString(PARAM_KEY_ADDRESS1);
				}
				if (spMemberAddress.existsAndNotBlank(PARAM_KEY_ADDRESS2)) {
					address += " " + spMemberAddress.getAsString(PARAM_KEY_ADDRESS2);
				}
				if (spMemberAddress.existsAndNotBlank(PARAM_KEY_ADDRESS3)) {
					address += " " + spMemberAddress.getAsString(PARAM_KEY_ADDRESS3);
				}
				if (spMemberAddress.existsAndNotBlank(PARAM_KEY_WARD)) {
					ward = spMemberAddress.getAsString(PARAM_KEY_WARD);
				}
				if (spMemberAddress.existsAndNotBlank(PARAM_KEY_DISTRICT)) {
					district = spMemberAddress.getAsString(PARAM_KEY_DISTRICT);
				}
				if (spMemberAddress.existsAndNotBlank(PARAM_KEY_COUNTY_DESC)) {
					township = spMemberAddress.getAsString(PARAM_KEY_COUNTY_DESC);
				}
				if (spMemberAddress.existsAndNotBlank(PARAM_KEY_PROVINCE)) {
					province = spMemberAddress.getAsString(PARAM_KEY_PROVINCE);
				}
				if (spMemberAddress.existsAndNotBlank(PARAM_KEY_POSTAL_CODE)) {
					postalCode = spMemberAddress.getAsString(PARAM_KEY_POSTAL_CODE);
				}
				if (spMemberAddress.existsAndNotBlank(PARAM_KEY_CITY_DESC)) {
					city = township + "/" + spMemberAddress.getAsString(PARAM_KEY_CITY_DESC) + "/" + cntry.getCountryDesc();
				}
				else if (spMemberAddress.existsAndNotBlank(PARAM_KEY_CITY_NAME)) {
					city = spMemberAddress.getAsString(PARAM_KEY_CITY_NAME) + "/" + cntry.getCountryDesc();
				}

				// Generate the password
				String password = generatePassword();

				session.refresh(user);
				user.setLastPaswChange(new MKKDateTime().getDateTime());
				user.setPswdStat(AccessControlConstants.PASIF);
				user.setFailedLoginCount(0);
				user.setPassFlag("1");
				user.setPasswd(AccessControlUtil.generateSaltedSha512HashBase64(user.getMbrUsercode(), password));
				session.update(user);
 
				createPasswdChangeLogs(userCode, "", user.getFirstName() + " " + user.getLastName(), "YT26", new MKKDateTime().getDateTime(), spin.getAsString(PARAM_KEY_MESSAGE_OID));
				
				spin.put(PARAM_KEY_PURPOSE, AccessControlConstants.PURPOSE_PASSWD_CHANGE_NOTIF);
				spin.put(PARAM_KEY_MEMBER_ID, member.getMbrId());
				spin.put(PARAM_KEY_TEMP_PASSWORD, password);
				spin.put(PARAM_KEY_AD, StringUtils.stripToEmpty(user.getFirstName()));
				spin.put(PARAM_KEY_SOYAD, StringUtils.stripToEmpty(user.getLastName()));
				spin.put(PARAM_KEY_UNVAN, StringUtils.stripToEmpty(user.getTitle()));
				spin.put(PARAM_KEY_USER_CODE, user.getMbrUsercode());
				spin.put(PARAM_KEY_AMBIENT_INFORMATION, CacheUtil.getGeneralParamValue(PARAM_KEY_AMBIENT_INFORMATION, ""));
				spin.put("CALL_WITH_SAME_TX", true);

				if (spin.existsAndNotBlank(PARAM_KEY_TEMP_EMAIL)) {

					NotificationSimpleTemplate passwordTemplate = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(AccessControlConstants.TEMP_MKS_PASSWORD_TEMPLATE);

					String emailMessage = new SP(spin).fillTemplate(passwordTemplate);

					SP sendEmail = new SP();
					sendEmail.put(PARAM_KEY_CHANNEL, PARAM_KEY_EMAIL);
					sendEmail.put(PARAM_KEY_TO_ADDRESS, spin.getAsString(PARAM_KEY_TEMP_EMAIL));
					sendEmail.put(PARAM_KEY_EMAIL_SUBJECT, CacheUtil.getGeneralParamValue(AccessControlConstants.TEMP_MKS_PASSWORD_EMAIL_SUBJECT, "Geçici MKS Şifresi"));
					sendEmail.put(PARAM_KEY_SUBJECT, KSPConstants.NOTIF_SUBJECT_PASSWORD);
					sendEmail.put(PARAM_KEY_SYNC_SEND, true);
					sendEmail.put(PARAM_KEY_MESSAGE, emailMessage);
					sendEmail.setServiceName(MksServiceEnum.MKK_SEND_MESSAGE);
					ServiceExecuter.execute(sendEmail);
				}

				AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
				

				session.flush();

				if ((user.getAgentTypeOid() != null) && (user.getAgentTypeOid().equals(KSPConstants.SUNUCU_SERTIFIKASI))) {
					spout.put(PARAM_KEY_PRINT, 0, PARAM_KEY_NAME, "SİSTEM");
					spout.put(PARAM_KEY_PRINT, 0, PARAM_KEY_SURNAME, "KULLANICISI");
				}
				else {
					spout.put(PARAM_KEY_PRINT, 0, PARAM_KEY_NAME, user.getFirstName());
					spout.put(PARAM_KEY_PRINT, 0, PARAM_KEY_SURNAME, user.getLastName());
				}
				spout.put(PARAM_KEY_PRINT, 0, PARAM_KEY_USERNAME, userCode);
				spout.put(PARAM_KEY_PRINT, 0, PARAM_KEY_TITLE, title);
				spout.put(PARAM_KEY_PRINT, 0, PARAM_KEY_PASSWORD, password);
				spout.put(PARAM_KEY_PRINT, 0, PARAM_KEY_ADDRESS, address);
				spout.put(PARAM_KEY_PRINT, 0, PARAM_KEY_WARD, ward);
				spout.put(PARAM_KEY_PRINT, 0, PARAM_KEY_POSTAL_CODE, postalCode);
				spout.put(PARAM_KEY_PRINT, 0, PARAM_KEY_DISTRICT, district);
				spout.put(PARAM_KEY_PRINT, 0, PARAM_KEY_TOWNSHIP, township);
				spout.put(PARAM_KEY_PRINT, 0, PARAM_KEY_PROVINCE, province);
				spout.put(PARAM_KEY_PRINT, 0, PARAM_KEY_CITY, city);

			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}
		}
		else if (islemTip.equals(AccessControlConstants.YT26_TYPE_MULTI)) {
			String mbrId = spin.getAsString(PARAM_KEY_MBR_ID);

			SP memberSp = new SP();
			memberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memberSp.put(PARAM_KEY_MEMBER_ID, mbrId);
			memberSp = ServiceExecuter.execute(memberSp);
			// Üyenin adresi bulunur.
			SP spMemberAddress = new SP();
			spMemberAddress.put("MBR_ID_OID", memberSp.getAsString("MBR_OID"));
			spMemberAddress.setServiceName(MksServiceEnum.ACCOUNT_GET_ADDRESS_OF_MEMBER);
			spMemberAddress = ServiceExecuter.execute(spMemberAddress);

			if (spMemberAddress.existsAndNotBlank(PARAM_KEY_COUNTRY_CODE)) {
				cntry = new CountryModel().findByCountryCode(spMemberAddress.getAsString(PARAM_KEY_COUNTRY_CODE));
			}
			if (spMemberAddress.existsAndNotBlank(PARAM_KEY_ADDRESS1)) {
				address += spMemberAddress.getAsString(PARAM_KEY_ADDRESS1);
			}
			if (spMemberAddress.existsAndNotBlank(PARAM_KEY_ADDRESS2)) {
				address += " " + spMemberAddress.getAsString(PARAM_KEY_ADDRESS2);
			}
			if (spMemberAddress.existsAndNotBlank(PARAM_KEY_ADDRESS3)) {
				address += " " + spMemberAddress.getAsString(PARAM_KEY_ADDRESS3);
			}
			if (spMemberAddress.existsAndNotBlank(PARAM_KEY_WARD)) {
				ward = spMemberAddress.getAsString(PARAM_KEY_WARD);
			}
			if (spMemberAddress.existsAndNotBlank(PARAM_KEY_DISTRICT)) {
				district = spMemberAddress.getAsString(PARAM_KEY_DISTRICT);
			}
			if (spMemberAddress.existsAndNotBlank(PARAM_KEY_COUNTY_DESC)) {
				township = spMemberAddress.getAsString(PARAM_KEY_COUNTY_DESC);
			}
			if (spMemberAddress.existsAndNotBlank(PARAM_KEY_PROVINCE)) {
				province = spMemberAddress.getAsString(PARAM_KEY_PROVINCE);
			}
			if (spMemberAddress.existsAndNotBlank(PARAM_KEY_POSTAL_CODE)) {
				postalCode = spMemberAddress.getAsString(PARAM_KEY_POSTAL_CODE);
			}
			if (spMemberAddress.existsAndNotBlank(PARAM_KEY_CITY_DESC)) {
				city = township + "/" + spMemberAddress.getAsString(PARAM_KEY_CITY_DESC) + "/" + cntry.getCountryDesc();
			}
			else if (spMemberAddress.existsAndNotBlank(PARAM_KEY_CITY_NAME)) {
				city = spMemberAddress.getAsString(PARAM_KEY_CITY_NAME) + "/" + cntry.getCountryDesc();
			}

			try {
				session = HibernateUtil.getSession();

				if (spin.existsAndNotBlank("USER_CODE_LIST")) {
					// get the users of member
					Query<?> query = session.createQuery("select user from MbrUser as user where user.mbrIdOid =:mbrIdOid and user.mbrUsercode in (:mbrUsercodeList)");
					query.setParameter("mbrIdOid", memberSp.getAsString("MBR_OID"));
					query.setParameterList("mbrUsercodeList", StringUtils.split(spin.getAsString("USER_CODE_LIST"), ","));
					List<?> list = query.list();

					for (int i = 0; i < list.size(); ++i) {
						MbrUser user = (MbrUser) list.get(i);

						String password = null;
						// Generate the password
						password = generatePassword();

						user.setLastPaswChange(new MKKDateTime().getDateTime());
						user.setPswdStat(AccessControlConstants.PASIF);
						user.setFailedLoginCount(0);
						user.setPassFlag("1");
						user.setPasswd(AccessControlUtil.generateSaltedSha512HashBase64(user.getMbrUsercode(), password));
						EntityUtil.saveOrUpdateEntity(user);

						createPasswdChangeLogs(user.getMbrUsercode(), "", user.getFirstName() + " " + user.getLastName(), "YT26", new MKKDateTime().getDateTime(), spin.getAsString(PARAM_KEY_MESSAGE_OID));
						
						spin.put(PARAM_KEY_PRINT_LIST, i, PARAM_KEY_TEMP_PASSWORD, password);
						spin.put(PARAM_KEY_PRINT_LIST, i, PARAM_KEY_AD, StringUtils.stripToEmpty(user.getFirstName()));
						spin.put(PARAM_KEY_PRINT_LIST, i, PARAM_KEY_SOYAD, StringUtils.stripToEmpty(user.getLastName()));
						spin.put(PARAM_KEY_PRINT_LIST, i, PARAM_KEY_UNVAN, StringUtils.stripToEmpty(user.getTitle()));
						spin.put(PARAM_KEY_PRINT_LIST, i, PARAM_KEY_USER_CODE, user.getMbrUsercode());

						spin.put(PARAM_KEY_PRINT_LIST, i, PARAM_KEY_ADDRESS, address);
						spin.put(PARAM_KEY_PRINT_LIST, i, PARAM_KEY_WARD, ward);
						spin.put(PARAM_KEY_PRINT_LIST, i, PARAM_KEY_POSTAL_CODE, postalCode);
						spin.put(PARAM_KEY_PRINT_LIST, i, PARAM_KEY_DISTRICT, district);
						spin.put(PARAM_KEY_PRINT_LIST, i, PARAM_KEY_TOWNSHIP, township);
						spin.put(PARAM_KEY_PRINT_LIST, i, PARAM_KEY_PROVINCE, province);
						spin.put(PARAM_KEY_PRINT_LIST, i, PARAM_KEY_CITY, city);
					}
					session.flush();

					if (spin.getAsString("SENDER_MEMBER").equals(KSPConstants.MKK_CODE)) {
						spin.put(PARAM_KEY_PURPOSE, AccessControlConstants.PURPOSE_PASSWD_CHANGE_NOTIF);
						spin.put(PARAM_KEY_MEMBER_ID, mbrId);
						spin.put(PARAM_KEY_AMBIENT_INFORMATION, CacheUtil.getGeneralParamValue(PARAM_KEY_AMBIENT_INFORMATION, ""));
						spin.put("CALL_WITH_SAME_TX", true);

						if (spin.existsAndNotBlank(PARAM_KEY_TEMP_EMAIL)) {

							NotificationSimpleTemplate passwordTemplate = new NotificationTemplateModel().findNotificationTemplateByTemplateCode(AccessControlConstants.TEMP_MKS_PASSWORD_TEMPLATE);

							String emailMessage = new SP(spin).fillTemplate(passwordTemplate);

							SP sendEmail = new SP();
							sendEmail.put(PARAM_KEY_CHANNEL, PARAM_KEY_EMAIL);
							sendEmail.put(PARAM_KEY_TO_ADDRESS, spin.getAsString(PARAM_KEY_TEMP_EMAIL));
							sendEmail.put(PARAM_KEY_EMAIL_SUBJECT, CacheUtil.getGeneralParamValue(AccessControlConstants.TEMP_MKS_PASSWORD_EMAIL_SUBJECT, "Geçici MKS Şifresi"));
							sendEmail.put(PARAM_KEY_SUBJECT, KSPConstants.NOTIF_SUBJECT_PASSWORD);
							sendEmail.put(PARAM_KEY_SYNC_SEND, true);
							sendEmail.put(PARAM_KEY_MESSAGE, emailMessage);
							sendEmail.setServiceName(MksServiceEnum.MKK_SEND_MESSAGE);
							ServiceExecuter.execute(sendEmail);
						}

						AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
					}

				}

			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}
		}

		return spout;
	}

	private void createPasswdChangeLogs(String userCode, String regNo, String name, String module, Date changeDate, String msgIdOid) throws KSPException {
		try {
			
			PasswdChangeLogs newPasswdChangeLogs = new PasswdChangeLogs();
			newPasswdChangeLogs.setUserCode(userCode);
			newPasswdChangeLogs.setRegNo(regNo);
			newPasswdChangeLogs.setName(name);
			newPasswdChangeLogs.setModule(module);
			newPasswdChangeLogs.setChangeDate(changeDate);
			newPasswdChangeLogs.setMsgIdOid(msgIdOid);
			EntityUtil.saveOrUpdateEntity(newPasswdChangeLogs);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_CONTROL_PASS_CHG_COUNT <br>
	 * <b>Amac: </b>Şifre değiştirme sayısını kontrol eder <br>
	 * <b>Spec: </b> http://confluence.mkk.com.tr/pages/viewpage.action?pageId=9012044 <br>
	 * <b>Input: </b>USERCODE <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>PASSWDCHANGECOUNT
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_CONTROL_PASS_CHG_COUNT)
	public SP controlPasswordChangeCount(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();

		String userCode = spin.getAsString(PARAM_KEY_USERCODE);

		try {
			session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT COUNT(*) FROM PASSWD_CHANGE_LOGS");
			queryBuilder.append(" WHERE MODULE = :module");
			queryBuilder.append("   AND USERCODE = :userCode");
			queryBuilder.append("   AND TRUNC(CHANGE_DATE) = :today");

			NativeQuery<?> query = session.createSQLQuery(queryBuilder.toString());
			query.setParameter("userCode", userCode);
			query.setParameter("module", "YT26");
			query.setParameter("today", new MKKDateTime(true).getTime());

			spout.put("PASSWDCHANGECOUNT", String.valueOf(query.uniqueResult()));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_SEND_USER_PASSWORD)
	public SP sendUserPassword(SP spIn) throws KSPException {
		try {
			String userCode = spIn.getAsString(PARAM_KEY_USER_CODE);
			String memberCode = spIn.getAsString("MEMBER_CODE");
			String phoneNumber = spIn.getAsString("PHONE_NUMBER");
			String messageOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);
			
			Message message = HibernateUtil.getSession().get(Message.class, messageOid);
			boolean isBatch = message.getMsgChannel().equals(String.valueOf(BaseConstants.CHANNEL_INTERNAL));

			if (StringUtils.isBlank(userCode))
				throw new KSPException(ErrorConstants.YT68_errorCode, "Kullanıcı Kodu bilgisi zorunludur");

			if (StringUtils.isBlank(phoneNumber))
				throw new KSPException(ErrorConstants.TM673_errorCode, "Telefon numarası sahası zorunludur");

			if (!phoneNumber.startsWith("0") && phoneNumber.length() == 10)
				phoneNumber = "0" + phoneNumber;

			if (!phoneNumber.startsWith("05") || phoneNumber.length() != 11)
				throw new KSPException(ErrorConstants.YT69_errorCode, "Telefon Numarası 05********* formatında olmalıdır");

			MbrUser mbrUser = new MbrUserModel().findMbrUserByMbrUsercode(userCode);
			AccessControlUtil.checkUserBannedControl(mbrUser.getMbrUserType().getUserMbrType(), String.valueOf(mbrUser.getMernis()), false);

			SP spin = new SP();
			spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_PRINT_USERNAME_PASSWORD);
			spin.put("ISLEMTIP", PROCESS_TYPE_SINGE);
			spin.put(PARAM_KEY_MBR_ID, memberCode);
			spin.put(PARAM_KEY_USERCODE, userCode);
			spin.put("SENDER_USER", isBatch ? KSPConstants.MKK_BATCH_USER : CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			spin.put("SENDER_MEMBER", isBatch ? KSPConstants.MKK_CODE : CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			spin.put(PARAM_KEY_MESSAGE_OID, messageOid);
			spin.put("ORDER_INDEX", "1");

			SP spout = ServiceExecuter.execute(spin);
			String password = spout.getAsString(PARAM_KEY_PRINT, 0, PARAM_KEY_PASSWORD);

			SP sendSMS = new SP();
			sendSMS.put(PARAM_KEY_CHANNEL, "SMS");
			sendSMS.put(PARAM_KEY_TO_ADDRESS, phoneNumber);
			sendSMS.put(PARAM_KEY_EMAIL_SUBJECT, "Şifre Bildirimi");
			sendSMS.put(PARAM_KEY_SUBJECT, KSPConstants.NOTIF_SUBJECT_PASSWORD);
			sendSMS.put(PARAM_KEY_SYNC_SEND, true);
			sendSMS.put(PARAM_KEY_MESSAGE, "Yeni şifreniz:" + password);
			sendSMS.put("TEMPLATE_CODE", TEMPLATE_CODE_SEND_PASSWORD);
			sendSMS.put(PARAM_KEY_SERVICE_PARAM_LIST, 0, "PARAM_KEY", PARAM_KEY_USER_CODE);
			sendSMS.put(PARAM_KEY_SERVICE_PARAM_LIST, 0, "PARAM_VALUE", userCode);
			sendSMS.put(PARAM_KEY_SERVICE_PARAM_LIST, 1, "PARAM_KEY", PARAM_KEY_PASSWORD);
			sendSMS.put(PARAM_KEY_SERVICE_PARAM_LIST, 1, "PARAM_VALUE", password);
			sendSMS.setServiceName(MksServiceEnum.MKK_SEND_MESSAGE);
			ServiceExecuter.execute(sendSMS);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Random bir password üretir.
	 * 
	 * @return
	 * @throws KSPException
	 * @throws NoSuchAlgorithmException
	 */
	public static String generatePassword() throws KSPException {
		String password = "";
		try {
			// Create a secure random number generator
			SecureRandom sr = SecureRandom.getInstance("SHA1PRNG");

			// Get 1024 random bits
			byte[] bytes = new byte[1024 / 8];
			sr.nextBytes(bytes);

			// Create secure number generator with seed generated by the other
			// secure random number generator
			int seedByteCount = 10;
			byte[] seed = sr.generateSeed(seedByteCount);

			sr = SecureRandom.getInstance("SHA1PRNG");
			sr.setSeed(seed);

			StringBuilder sb = new StringBuilder();
			for (int i = 0; i < 10; ++i) {
				int rndNumber =(int) (34f * sr.nextFloat());
				sb.append(mod34[rndNumber]);
			}
			password = sb.toString();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return password;
	}

	private static final String[] mod34 = { "1", "2", "3", "4", "5", "6", "7", "8", "9", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L",
	        "M", "N", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z" };
}