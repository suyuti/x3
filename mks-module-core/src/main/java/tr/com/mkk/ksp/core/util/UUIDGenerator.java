package tr.com.mkk.ksp.core.util;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;

import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class UUIDGenerator {
	
	private static final String SHA_512 = "SHA-512";

	UUIDGenerator() {
		super();
	}

	public static String getUUID() {
		if (baseUUID == null) {
			baseUUID = getInitialUUID();
			baseUUID = "urn:uuid:" + baseUUID;
		}
		if (++incrementingValue >= 0x7fffffffffffffffL)
			incrementingValue = 0L;
		return baseUUID + (System.currentTimeMillis() + incrementingValue);
	}

	protected static String getInitialUUID() {
		if (myRand == null)
			myRand = new Random();
		long rand = myRand.nextLong();
		String sid;
		try {
			sid = InetAddress.getLocalHost().toString();
		}
		catch (UnknownHostException e) {
			sid = Thread.currentThread().getName();
		}
		StringBuilder sb = new StringBuilder();
		sb.append(sid);
		sb.append(":");
		sb.append(Long.toString(rand));
		MessageDigest sha512 = null;
		byte array[] = null;
		try {
			sha512 = MessageDigest.getInstance(SHA_512);
		}
		catch (NoSuchAlgorithmException nosuchalgorithmexception) {
			MkkLogger.log(MkkLevel.WARN, "SHA_512 getInstance problem");
		}
		if (sha512 != null) {
			sha512.update(sb.toString().getBytes(StandardCharsets.UTF_8));
			array = sha512.digest();
		}

		StringBuilder sb2 = new StringBuilder();
		if (array != null)
			for (int j = 0; j < array.length; j++) {
				int b = array[j] & 0xff;
				sb2.append(Integer.toHexString(b));
			}

		int begin = myRand.nextInt();
		if (begin < 0)
			begin *= -1;
		begin %= 8;
		return sb2.toString().substring(begin, begin + 18).toUpperCase();
	}

	private static String baseUUID = null;
	private static long incrementingValue = 0L;
	private static Random myRand = null;

}
