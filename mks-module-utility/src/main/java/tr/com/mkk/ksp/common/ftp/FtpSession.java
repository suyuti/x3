package tr.com.mkk.ksp.common.ftp;

import org.apache.commons.lang3.StringUtils;

import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;

import tr.com.mkk.ksp.common.CryptUtil;
import tr.com.mkk.ksp.common.orm.FTPParam;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;

@Component(name = MksComponent.Common)
public class FtpSession {

	private static final String HOST_CHECKING_KEY = "StrictHostKeyChecking";
	private static final String PREFERRED_AUTH_CONFIG = "PreferredAuthentications";
	private static final String PREFERRED_AUTHENTICATIONS = "password,publickey";
	private static final String HOST_CHECKING_KEY_VALUE = "no";
	private static final int HOST_PORT = 22;

	private static JSch jsch = null;

	private FtpSession() {
		super();
	}

	public static Session createSession(FTPParam ftpParam) throws JSchException {
		Session session = getJSch().getSession(ftpParam.getUsername(), ftpParam.getUrl(), HOST_PORT);
		if (ftpParam.getPassword() != null) {
			session.setPassword(getPassword(ftpParam));
		}
		session.setConfig(HOST_CHECKING_KEY, HOST_CHECKING_KEY_VALUE);
		session.setConfig(PREFERRED_AUTH_CONFIG, PREFERRED_AUTHENTICATIONS);
		session.setTimeout(120000);
		session.setServerAliveInterval(86400000); // 24h
		session.connect();
		return session;
	}

	private static String getPassword(FTPParam fp) {
		return StringUtils.equals("Y", fp.getEncrypted()) ? CryptUtil.decryptData(fp.getPassword()) : fp.getPassword();
	}

	private static synchronized JSch getJSch() {
		if (jsch == null) {
			jsch = new JSch();
		}
		return jsch;
	}

}