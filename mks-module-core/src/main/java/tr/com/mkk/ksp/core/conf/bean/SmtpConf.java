package tr.com.mkk.ksp.core.conf.bean;

import org.apache.commons.lang3.StringUtils;

public class SmtpConf {
	private String host;
	private boolean auth;
	private String userName;
	private String password;
	private String fromAddress;
	private boolean sendFlag;

	public boolean isAuth() {
		return auth;
	}

	public void setAuth(boolean auth) {
		this.auth = auth;
	}

	public String getFromAddress() {
		return fromAddress;
	}

	public void setFromAddress(String fromAddress) {
		this.fromAddress = fromAddress;
	}

	public String getHost() {
		return host;
	}

	public void setHost(String host) {
		this.host = host;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public boolean isSendFlag() {
		return sendFlag;
	}

	public void setSendFlag(boolean sendFlag) {
		this.sendFlag = sendFlag;
	}

	/**
	 * checks the required parameters
	 * 
	 * @return <code>false</code> if configuration file does not contain
	 *         required parameters <br>
	 *         else returns <code>true</code>
	 */
	public boolean isApplicable() {
		return !(StringUtils.isEmpty(host)
				|| StringUtils.isEmpty(fromAddress));
	}

	public String toString() {
		return "host 		: " + host + "\n" +
				"auth 		: " + auth + "\n" +
				"userName 	: " + userName + "\n" +
				"fromAddress 	: " + fromAddress + "\n" +
				"sendFlag 	: " + sendFlag;
	}
}
