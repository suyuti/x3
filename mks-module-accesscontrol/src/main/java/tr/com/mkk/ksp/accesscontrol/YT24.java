package tr.com.mkk.ksp.accesscontrol;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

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
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * @author cparlak
 * 
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.AccessControl)
public class YT24 {

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_CHANGE_PASSWORD <br>
	 * <b>Amac: </b>Kullanıcıların şifrelerini değiştirmelerinde kullanılır.
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_CHANGE_PASSWORD)
	public SP changePassword(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			String oldPassWord = spin.getAsString("OLD_PASSWORD");
			String newPassword = spin.getAsString("NEW_PASSWORD");
			String newPasswordGrant = spin.getAsString("NEW_PASSWORD_GRANT");
			String userCode = spin.getAsString("SENDER");
			char turkishChar[] = { 'ç', 'Ç', 'ğ', 'Ğ', 'İ', 'ı', 'ö', 'Ö', 'ş', 'Ş', 'ü', 'Ü' };
			String passwordPattern = "^(?=.*\\d)(?=.*[a-zA-Z])(?=.*[^a-zA-Z0-9]).{6,10}$";

			Pattern pattern = Pattern.compile(passwordPattern);

			for (int k = 0; k < newPassword.length(); k++) {
				for (int j = 0; j < turkishChar.length; j++) {
					if (newPassword.charAt(k) == turkishChar[j]) {
						throw new KSPException(ErrorConstants.TM424_errorCode, "Şifrede Türkçe karakter kullanılmamalıdır");
					}
				}
			}

			if (!AccessControlUtil.loginUser(userCode, oldPassWord)) {
				throw new KSPException(ErrorConstants.TM160_errorCode, "Eski şifre geçerli değildir");
			}

			if (!newPassword.equals(newPasswordGrant)) {
				throw new KSPException(ErrorConstants.TM161_errorCode, "Yeni Şifre ve Yeni Şifre Tekrar birbiriyle aynı olmalıdır");
			}
			if (oldPassWord.equals(newPassword)) {
				throw new KSPException(ErrorConstants.TM334_errorCode, "Yeni Şifre ve eski şifre birbiriyle aynı olmamalıdır");
			}

			Matcher match = pattern.matcher(newPassword);

			if (!match.matches())
				throw new KSPException(ErrorConstants.TM600_errorCode,
						"Şifrenizin 6-10 karakter arasında oluşturulması gerekmekte olup sayı, harf ve en az bir simge içermesi gerekmektedir.");

			if (newPassword.equals("2002ymtd3o")) {
				throw new KSPException(ErrorConstants.TM335_errorCode, " ");
			}

			SP userSP = new SP();
			userSP.put("USER_CODE", userCode);
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP = ServiceExecuter.execute(userSP);

			MbrUser user = session.get(MbrUser.class, userSP.getAsString("USER_OID"));

			user.setLastPaswChange(new MKKDateTime().getDateTime());
			user.setPswdStat(AccessControlConstants.AKTIF);
			user.setPassFlag("1");
			user.setPasswd(AccessControlUtil.generateSaltedSha512HashBase64(userCode, newPassword));
			session.saveOrUpdate(user);
			// Şifre Değişikliği için log kaydı atılır.

			session.save(new PasswdChangeLogs(userCode, "", user.getFirstName() + " " + user.getLastName(), "YT24", new MKKDateTime().getDateTime(),
					spin.getAsString("MESSAGE_OID")));

			session.flush();

			AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

}