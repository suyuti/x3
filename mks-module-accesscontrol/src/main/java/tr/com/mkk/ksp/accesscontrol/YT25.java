package tr.com.mkk.ksp.accesscontrol;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_PASSWORD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_PASSWORD_GRANT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_OID;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.PasswdChangeLogs;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * @author skilic
 * 
 */
@Component(name = MksComponent.AccessControl)
public class YT25 {

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_OE_CHANGE_PASSWORD <br>
	 * <b>Amac: </b>Online Entegrasyon Kullanıcıların şifrelerini değiştirmelerinde kullanılır.
	 * 
	 */

	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_OE_CHANGE_PASSWORD)
	public SP changePassword(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			String newPassword = spin.getAsString(PARAM_KEY_NEW_PASSWORD);
			String newPasswordGrant = spin.getAsString(PARAM_KEY_NEW_PASSWORD_GRANT);
			String userCode = spin.getAsString(PARAM_KEY_USER_CODE);
			char [] turkishChar = { 'ç', 'Ç', 'ğ', 'Ğ', 'İ', 'ı', 'ö', 'Ö', 'ş', 'Ş', 'ü', 'Ü' };
			String passwordPattern = "^(?=.*\\d)(?=.*[a-zA-Z])(?=.*[^a-zA-Z0-9]).{6,10}$";

			Pattern pattern = Pattern.compile(passwordPattern);

			for (int k = 0; k < newPassword.length(); k++) {
				for (int j = 0; j < turkishChar.length; j++) {
					if (newPassword.charAt(k) == turkishChar[j]) {
						throw new KSPException(ErrorConstants.TM424_errorCode, "Şifrede Türkçe karakter kullanılmamalıdır");
					}
				}
			}

			if (!newPassword.equals(newPasswordGrant)) {
				throw new KSPException(ErrorConstants.TM161_errorCode, "Yeni Şifre ve Yeni Şifre Tekrar birbiriyle aynı olmalıdır");
			}

			Matcher match = pattern.matcher(newPassword);

			if (!match.matches())
				throw new KSPException(ErrorConstants.TM600_errorCode,
						"Şifrenizin 6-10 karakter arasında oluşturulması gerekmekte olup sayı, harf ve en az bir simge içermesi gerekmektedir.");
			
			SP userSP = new SP();
			userSP.put(PARAM_KEY_USER_CODE, userCode);
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP = ServiceExecuter.execute(userSP);
			MbrUser user = session.get(MbrUser.class, userSP.getAsString(PARAM_KEY_USER_OID));
			
			if(!StringUtils.equals(user.getOpStat(), KSPConstants.USER_ACTIVE)) {
				spout.put("USER_ACTIVE", "");
			}
			
			String newPasswordSha512= AccessControlUtil.generateSaltedSha512HashBase64(userCode, newPassword);
			
			if (StringUtils.equals(user.getPasswd(), newPasswordSha512)) {
				throw new KSPException(ErrorConstants.TM334_errorCode, "Yeni Şifre ve eski şifre birbiriyle aynı olmamalıdır");
			}
			
			user.setLastPaswChange(new MKKDateTime().getDateTime());
			user.setPswdStat(AccessControlConstants.AKTIF);
			user.setFailedLoginCount(0);
			user.setPassFlag("1");
			user.setPasswd(newPasswordSha512);
			session.saveOrUpdate(user);
			
			// Şifre Değişikliği için log kaydı atılır.
			session.save(new PasswdChangeLogs(userCode, "", user.getFirstName() + " " + user.getLastName(), "YT25", new MKKDateTime().getDateTime(),
					spin.getAsString(PARAM_KEY_MESSAGE_OID)));

			session.flush();

			AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode,KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		
		return spout;
	}
}