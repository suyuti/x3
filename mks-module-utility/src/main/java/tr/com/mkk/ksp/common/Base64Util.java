package tr.com.mkk.ksp.common;

import java.util.Base64;

public class Base64Util {

	private static Base64Util instance;

	public static Base64Util getInstance() {
		if (instance == null) {
			instance = new Base64Util();
		}

		return instance;
	}

	public static byte[] getBase64Decoder(String decoding) {

		return Base64.getDecoder().decode(decoding);
	}

	public static String getBase64Encoder(byte[] encoding) {

		return Base64.getEncoder().encodeToString(encoding);
	}

	public static byte[] decodeWithMimeDecoder(String decoding) {

		return Base64.getMimeDecoder().decode(decoding);
	}
}
