package tr.com.mkk.ksp.common;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Security;
import java.security.Signature;
import java.security.cert.CRLReason;
import java.security.cert.CertificateFactory;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.security.cert.X509Certificate;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.crypto.Cipher;

import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.CACertificate;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.BaseErrorConstants;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.JmsUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.smartcard.server.CrlInfo;
import tr.com.mkk.mks.smartcard.server.ISignValidationService;
import tr.com.mkk.mks.smartcard.server.Response;
import tr.com.mkk.mks.smartcard.server.exception.SmartcardException;
import tr.com.mkk.mks.smartcard.server.impl.SignValidationService;
import tr.com.mkk.mks.smartcard.server.model.CertificateInfo;

public class SignUtil {

	private static final String ENCRYPTION_ALGORITHM = "RSA/ECB/OAEPWithSHA1AndMGF1Padding";
	private KeyFactory keyFactory;
	private CertificateFactory certificateFactory;
	private static final String SIGNATURE_ALGORITHM_SHA1withRSA = "SHA1withRSA";
	private static final String KEY_FACTORY_ALGORITHM = "RSA";
	private static final String CERTIFICATE_TYPE = "X.509";
	private static final String MESSAGE_DIGEST_ALGORITHM = "SHA-256";
	private static final String BEGIN_CERTIFICATE = "-----BEGIN CERTIFICATE-----";
	private static final String END_CERTIFICATE = "-----END CERTIFICATE-----";
	private static final String ENTER_CHAR = "\n";
	private static final String ENTER_CHAR2 = "\r";

	private ISignValidationService validationService;

	private static SignUtil instance;

	private SignUtil() throws KSPException {
		initialize();
	}

	public void initialize() throws KSPException {
		try {
			validationService = new SignValidationService(getCaCertificateListAsString());
			Security.addProvider(new BouncyCastleProvider());
			keyFactory = KeyFactory.getInstance(KEY_FACTORY_ALGORITHM);
			certificateFactory = CertificateFactory.getInstance(CERTIFICATE_TYPE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static synchronized SignUtil getInstance() throws KSPException {
		if (instance == null)
			instance = new SignUtil();

		return instance;
	}

	/**
	 * Check OCSP status using signedBytes. This method can not check crl list
	 * 
	 * @param signBytes
	 * @return
	 * @throws KSPException
	 */
	public Response doOcspCheckFromSign(String signedData) throws KSPException {
		return doOcspCheckFromSign(signedData, false);
	}

	/**
	 * Check OCSP status using signedBytes. Also this method can check crl list
	 *
	 * @param signedData
	 * @param doCrlCheck
	 * @return
	 * @throws KSPException
	 */
	public Response doOcspCheckFromSign(String signedData, boolean doCrlCheck) throws KSPException {
		try {
			Response response = validationService.doOcspRequestFromSign(signedData, doCrlCheck);
			MkkLogger.log(MkkLevel.INFO, "OcspRersponse : " + response.getResponseCode());
			return response;
		}
		catch (SmartcardException e) {
			MkkLogger.log(MkkLevel.ERROR, e.getMessage(), e);
			throw new KSPException(e.getCode(), e.getMessage(), e);
		}
	}

	/**
	 * Check OCSP status using certificate.
	 *
	 * @param certificate
	 * @return
	 * @throws KSPException
	 */
	public Response doOcspCheckFromCertificate(String certificate) throws KSPException {
		try {
			return validationService.doOcspRequestFromCertificate(certificate);
		}
		catch (SmartcardException e) {
			MkkLogger.log(MkkLevel.ERROR, e.getMessage(), e);
			throw new KSPException(e.getCode(), e.getMessage(), e);
		}
	}

	public Response verify(String decodedOriginalText, String sign, boolean doOcsp) throws KSPException {
		try {
			return validationService.verifySign(decodedOriginalText, sign, doOcsp, false);
		}
		catch (SmartcardException e) {
			MkkLogger.log(MkkLevel.ERROR, e.getMessage(), e);
			throw new KSPException(e.getCode(), e.getMessage(), e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public CertificateInfo getCertificateInfoFromSign(String sign) throws KSPException {
		try {
			return validationService.getCertificateInfoFromSign(sign);
		}
		catch (SmartcardException e) {
			MkkLogger.log(MkkLevel.ERROR, e.getMessage(), e);
			throw new KSPException(e.getCode(), e.getMessage(), e);
		}
	}

	public CertificateInfo getCertificateInfoFromCertificate(String certificate) throws KSPException {
		try {
			return validationService.getCertificateInfoFromCertificate(certificate);
		}
		catch (SmartcardException e) {
			MkkLogger.log(MkkLevel.ERROR, e.getMessage(), e);
			throw new KSPException(e.getCode(), e.getMessage(), e);
		}
	}

	/**
	 * Test kullanıcıları mbrUsers tablosunda tanımlandığı için artık kullanılmayacaktır.
	 * 
	 * It Checks if it is a test card, or not. Here some examples:
	 * 
	 * <pre>
	 *     98765432111  = Test Card
	 *     99765432111  = Not Test card
	 *     12345698744  = Not Test card
	 *     ""           = Test card
	 *     [Null]       = Test card
	 * </pre>
	 *
	 * We can not check OCSP a test card. So we must recognise if it is a test card or not.
	 *
	 * @param mernis
	 * @return
	 */
	public boolean isTestCard(String mernis) {
		boolean isTestCard = false;

		if (mernis != null && !mernis.isEmpty()) {
			if ((mernis.startsWith("7") || mernis.startsWith("9"))
					&& !ConfigurationFacade.getInstance().getProperty("instanceId").toUpperCase().equals("MKSPROD")) {
				if (!mernis.startsWith("99"))
					isTestCard = true;
			}
		}
		else {
			isTestCard = true;
		}

		return isTestCard;
	}

	public String addBeginEndToCertificate(String certificate) {
		if (!certificate.contains(BEGIN_CERTIFICATE)) {
			certificate = BEGIN_CERTIFICATE + ENTER_CHAR + certificate;
		}
		if (!certificate.contains(END_CERTIFICATE)) {
			certificate = certificate + ENTER_CHAR + END_CERTIFICATE;
		}
		return certificate;
	}

	public String removeBeginEndFromCertificate(String certificate) {
		certificate = certificate.replace(BEGIN_CERTIFICATE, "");
		certificate = certificate.replace(END_CERTIFICATE, "");
		certificate = certificate.replace(ENTER_CHAR, "");
		certificate = certificate.replace(ENTER_CHAR2, "");
		return certificate;
	}

	/**
	 * Produces sign for the given text by using <tt>privateKey</tt>, <tt>signatureAlgorith</tt>,<tt>messageDigestAlgorithm</tt> and <tt>provider</tt> Verification must be done with the same signature
	 * algorithm and provider.
	 */

	public String signBySignatureAlgorithm(String text, String privateKey, String signatureAlgorithm) throws KSPException {
		try {
			MkkLogger.log(MkkLevel.INFO, "Doing signBySignatureAlgorithm. signatureAlgorithm: " + signatureAlgorithm);
			Signature signature = Signature.getInstance(signatureAlgorithm);
			signature.initSign(getPrivateKey(privateKey));
			signature.update(MessageDigest.getInstance(MESSAGE_DIGEST_ALGORITHM).digest(text.getBytes(BaseConstants.ENCODING_UTF8)));
			return Base64Util.getBase64Encoder(signature.sign());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public boolean verifyForEmkt(byte[] text, byte[] sign, String certificate) throws KSPException {
		try {
			X509Certificate x509 = generateX509Certificate(certificate);

			Signature signature = Signature.getInstance(SIGNATURE_ALGORITHM_SHA1withRSA);
			signature.initVerify(x509.getPublicKey());
			signature.update(text);
			return signature.verify(sign);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	public boolean verifyBySignatureAlgorithm(String text, String sign, String certificate, String signatureAlgorithm) throws KSPException {
		try {
			MkkLogger.log(MkkLevel.INFO, "Sign verifying... signatureAlgorithm: " + signatureAlgorithm);
			X509Certificate x509 = generateX509Certificate(certificate);

			Signature signature = Signature.getInstance(signatureAlgorithm);
			signature.initVerify(x509.getPublicKey());
			byte[] digestInput = text.getBytes(BaseConstants.ENCODING_UTF8);
			byte[] signatureUpdateInput = MessageDigest.getInstance(MESSAGE_DIGEST_ALGORITHM).digest(digestInput);

			signature.update(signatureUpdateInput);
			return signature.verify(Base64Util.getBase64Decoder(sign));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	public PublicKey getPublicKey(String certificate) throws KSPException, IOException {
		X509Certificate x509 = generateX509Certificate(certificate);
		return x509.getPublicKey();
	}

	/**
	 * Kök sertifikasının sistemde tanımlı olması gerekli kontrolü, tüm kökler çekilip kontrol ediliyor...
	 * 
	 * @throws KSPException
	 */
	public CACertificate getCaCertificateByVerifying(String certificate) throws KSPException {
		Iterator<CACertificate> caCertificateIterator = null;
		try {
			X509Certificate x509Certificate = generateX509Certificate(certificate);

			CACertificate caCertificate;
			caCertificateIterator = getCaCertificateList();
			while (caCertificateIterator.hasNext()) {
				caCertificate = caCertificateIterator.next();
				if (verifyCaCertificate(x509Certificate, caCertificate.getCert()))
					return caCertificate;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(caCertificateIterator);
		}

		throw new KSPException(BaseErrorConstants.MY52_errorCode, "Sertifika sağlayıcısına ait kök sertifika sistemde tanımlı değil");
	}

	@SuppressWarnings("unchecked")
	private Iterator<CACertificate> getCaCertificateList() throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<CACertificate> query = session.createQuery("select caCertificate from CACertificate caCertificate where caCertificate.validTo >= :validTo");
			query.setParameter("validTo", new Date());
			return query.iterate();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	private List<String> getCaCertificateListAsString() throws KSPException {
		Iterator<CACertificate> caCertificateIterator = null;
		List<String> certList = new ArrayList<String>();
		try {
			caCertificateIterator = getCaCertificateList();
			while (caCertificateIterator.hasNext())
				certList.add(removeBeginEndFromCertificate(caCertificateIterator.next().getCert()));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(caCertificateIterator);
		}

		return certList;
	}

	public boolean verifyCaCertificate(X509Certificate cert, String caCertificate) {
		try {
			X509Certificate caCert = generateX509Certificate(caCertificate);
			cert.verify(caCert.getPublicKey());
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
			return false;
		}
		return true;
	}

	public Map<String, CrlInfo> getRevokedCertificatesSerialNoMapByCrlUrl(String crlUrl) throws Exception {

		Map<String, CrlInfo> serialNoMap = new HashMap<>();
		CrlInfo crlInfo;
		String revocationReason = null;
		X509CRLEntry x509crlentry;
		DataInputStream crlStream = null;
		URL crlURL = new URL(crlUrl);
		try {
			URLConnection connection = crlURL.openConnection();
			connection.setDoInput(true);
			connection.setUseCaches(false);
			crlStream = new DataInputStream(connection.getInputStream());
			X509CRL crl = (X509CRL) certificateFactory.generateCRL(crlStream);

			Set<?> setEntries = crl.getRevokedCertificates();
			if (setEntries != null) {
				Iterator<?> revokedCertificates = setEntries.iterator();
				while (revokedCertificates.hasNext()) {
					x509crlentry = (X509CRLEntry) revokedCertificates.next();
					if (x509crlentry.getRevocationReason() != null) {
						revocationReason = x509crlentry.getRevocationReason().name();
					}
					crlInfo = new CrlInfo(x509crlentry.getSerialNumber().toString(), x509crlentry.getRevocationDate(), revocationReason);
					x509crlentry.getRevocationReason();
					if (CRLReason.CERTIFICATE_HOLD == x509crlentry.getRevocationReason()) {
						crlInfo.setOnHold(true);
					}
					serialNoMap.put(x509crlentry.getSerialNumber().toString(), crlInfo);
				}
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {
			if (crlStream != null) {
				crlStream.close();
			}
		}
		return serialNoMap;
	}

	/**
	 * Check connection is success
	 * 
	 * @param crlUrl
	 * @return
	 * @throws Exception
	 */
	public boolean isCrlURLValid(String crlUrl) throws Exception {
		DataInputStream crlStream = null;
		URL crlURL = new URL(crlUrl);
		try {
			URLConnection connection = crlURL.openConnection();
			connection.setDoInput(true);
			connection.setUseCaches(false);
			crlStream = new DataInputStream(connection.getInputStream());
		}
		catch (Exception ex) {
			MkkLogger.log(MkkLevel.WARN, "[ " + crlUrl + " ] connection test failed ! " + ex.getMessage());
			return false;
		}
		finally {
			if (crlStream != null) {
				crlStream.close();
			}
		}

		return true;
	}

	public boolean verifyCaCertificate(String certificate, String caCertificate) throws Exception {
		try {
			X509Certificate cert = generateX509Certificate(certificate);
			return verifyCaCertificate(cert, caCertificate);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	public X509Certificate generateX509Certificate(String certificate) throws KSPException, IOException {
		ByteArrayInputStream is = null;
		try {
			if (!certificate.contains(BEGIN_CERTIFICATE)) {
				certificate = addBeginEndToCertificate(certificate);
			}
			is = new ByteArrayInputStream(certificate.getBytes(BaseConstants.ENCODING_UTF8));
			return (X509Certificate) certificateFactory.generateCertificate(is);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (is != null)
				is.close();
		}
		return null;
	}

	public PrivateKey getPrivateKey(String base64String) throws KSPException {
		try {
			byte[] decodedPrivateKey = Base64Util.decodeWithMimeDecoder(base64String);
			KeySpec ks = new PKCS8EncodedKeySpec(decodedPrivateKey);
			return keyFactory.generatePrivate(ks);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public byte[] decryptCipherText(byte[] ciphertext, String privatekey) throws KSPException {
		MkkLogger.log(MkkLevel.INFO, "CipherText is decrypting...");
		byte[] outputPlainText = new byte[0];
		try {
			Cipher decryptCipher = Cipher.getInstance(ENCRYPTION_ALGORITHM);
			decryptCipher.init(Cipher.DECRYPT_MODE, getPrivateKey(privatekey));

			byte[][] ciphertextChunks = divideArray(ciphertext, 256);

			int outputPlainTextSize = 0;
			int currentOutputPlainTextSize = 0;

			for (int i = 0; i <= ciphertextChunks.length - 1; i++) {
				byte[] chunk = ciphertextChunks[i];
				byte[] plaintext = decryptCipher.doFinal(chunk);

				currentOutputPlainTextSize = outputPlainTextSize;
				outputPlainTextSize = outputPlainTextSize + plaintext.length;
				outputPlainText = resizeArray(outputPlainText, outputPlainTextSize);
				System.arraycopy(plaintext, 0, outputPlainText, currentOutputPlainTextSize, plaintext.length);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outputPlainText;
	}

	private byte[][] divideArray(byte[] source, int chunksize) {
		byte[][] dividedArray = new byte[(int) Math.ceil(source.length / (double) chunksize)][chunksize];

		int start = 0;

		for (int i = 0; i < dividedArray.length; i++) {
			if (start + chunksize > source.length) {
				System.arraycopy(source, start, dividedArray[i], 0, source.length - start);
			}
			else {
				System.arraycopy(source, start, dividedArray[i], 0, chunksize);
			}
			start += chunksize;
		}

		return dividedArray;
	}

	private byte[] resizeArray(byte[] oldArray, int newSize) {

		int oldSize = java.lang.reflect.Array.getLength(oldArray);
		Class<?> elementType = oldArray.getClass().getComponentType();
		byte[] newArray = (byte[]) java.lang.reflect.Array.newInstance(elementType, newSize);
		int preserveLength = Math.min(oldSize, newSize);
		if (preserveLength > 0)
			System.arraycopy(oldArray, 0, newArray, 0, preserveLength);
		return newArray;
	}

	public static void sendResetSignUtilMessage() throws KSPException {
		try {
			JmsUtil.sendObjectMessageToTopic(JMSConstants.WEBLOGIC_JMS_SCHEDULER_LISTENER_TOPIC, BaseConstants.COMMAND_INIT_SIGN_UTIL);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}