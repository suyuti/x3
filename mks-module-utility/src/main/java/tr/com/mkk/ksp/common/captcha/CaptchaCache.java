package tr.com.mkk.ksp.common.captcha;

import java.io.Serializable;

public class CaptchaCache implements Serializable {

	public static final String CAPTCHA_CACHE_NAME = "CAPTCHA_CACHE";

	private static final long serialVersionUID = 1L;

	private String key;
	private String challenge;

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public String getChallenge() {
		return challenge;
	}

	public void setChallenge(String challenge) {
		this.challenge = challenge;
	}
}