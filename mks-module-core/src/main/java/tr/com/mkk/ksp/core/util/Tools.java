package tr.com.mkk.ksp.core.util;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Base64;
import java.util.HashMap;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.lang3.StringUtils;
import org.apache.xmlbeans.XmlObject;
import org.jibx.runtime.BindingDirectory;
import org.jibx.runtime.IBindingFactory;
import org.jibx.runtime.IMarshallingContext;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.core.constants.BaseErrorConstants;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public final class Tools {

	private static HashMap<String, String> refChar = new HashMap<String, String>(12);
	private static final String[] turkishLetters = { "Ç", "İ", "Ğ", "Ö", "Ş", "Ü" };
	private static final String[] englishLetters = { "C", "I", "G", "O", "S", "U" };

	public static HashMap<String, String> getRefChar() {
		if (!refChar.containsKey("\u00e7")) {
			// ccedil (ç): latin small letter c with cedilla, U+00E7 ISOlat1
			refChar.put("\u00e7", "&#231;");
			// Ccedil (Ç): latin capital letter C with cedilla, U+00C7 ISOlat1
			refChar.put("\u00c7", "&#199;");
			// gbreve (ğ): latin small letter g with breve, U+011F ISOlat2
			refChar.put("\u011f", "&#287;");
			// Gbreve (Ğ): latin capital letter G with breve, U+011E ISOlat2
			refChar.put("\u011e", "&#286;");
			// inodot (ı): latin small letter i without dot, U+0131 ISOlat2
			refChar.put("\u0131", "&#305;");
			// Idot (İ): latin capital letter I with dot, U+u0130 ISOlat2
			refChar.put("\u0130", "&#304;");
			// ouml (ö): latin small letter o with diaeresis, U+00F6 ISOlat1
			refChar.put("\u00f6", "&#246;");
			// Ouml (Ö): latin capital letter O with diaeresis, U+00D6 ISOlat1
			refChar.put("\u00d6", "&#214;");
			// scedil (ş): latin small letter s with cedilla, U+015F ISOlat2
			refChar.put("\u015f", "&#351;");
			// Scedil (Ş): latin capital letter S with cedilla, U+015E ISOlat2
			refChar.put("\u015e", "&#350;");
			// uuml (ü): latin small letter u with diaeresis, U+00FC ISOlat1
			refChar.put("\u00fc", "&#252;");
			// Uuml (Ü): latin capital letter U with diaeresis, U+00DC ISOlat1
			refChar.put("\u00dc", "&#220;");
		}
		return refChar;
	}

	public static final String DEFAULT_CHARSET_NAME = "utf-8";

	/**
	 * Carriage return. <br>
	 * - Line ending character in Macintosh <br>
	 * - Ascii 13 decimal, <br>
	 * - xD hexadecimal <br>
	 * - \r
	 */
	public static final char CR = '\r'; //

	/**
	 * Line feed or new line. <br>
	 * - Line ending character in Unix <br>
	 * - Ascii 10 decimal, <br>
	 * - xA hexadecimal <br>
	 * - \n
	 */
	public static final char LF = '\n';

	private Tools() {
	};

	/**
	 * Returns stack trace information of a <code>Throwable</code> as <code>String</code>. Normally, stack trace information is printed out
	 * 
	 * @param ex Throwable to be processed
	 * @return The string that contains stack trace informatin.
	 */
	public static synchronized String stackTraceToString(Throwable ex) {
		StringWriter sw = new StringWriter();
		ex.printStackTrace(new PrintWriter(sw));
		return sw.toString();
	}

	/**
	 * Truncates a string to a specified width.
	 * 
	 * @param str The string to be truncated.
	 * @param length The maximum length of the string.
	 * @return The string truncated.
	 */
	public static String truncate(String str, int length) {
		if (str.length() < length)
			return str;
		return (str.substring(0, length));
	}

	/**
	 * Unmarshales given xml string by making byte conversion with the given character set name.
	 * 
	 * @param xml The string to be unmarshaled.
	 * 
	 * @param charsetName the name of a supported
	 * 
	 * @return Document object which is unmarshaled form of the given xml
	 * 
	 * @throws KSPException If an unmarshalling error occurs
	 * 
	 * @throws NullPointerException If either parameter is <tt>null</tt>
	 */
	public static Object unmarshal(String xml)
			throws KSPException {
		if (null == xml) {
			MkkLogger.log(MkkLevel.ERROR, "Parameters cannot be null");
			throw new NullPointerException("Parameters cannot be null");
		}

		try {
			XmlObject xmlObjExpected = XmlObject.Factory.parse(xml);
			return xmlObjExpected;
		}
		catch (Exception e) {
			throw new KSPException(BaseErrorConstants.X001_errorCode,
					"XML Format Hatası: \n" + e.getMessage(), e);
		}
	}

	/**
	 * Marshales given element to xml
	 * 
	 * @param element Object to be marshaled.
	 * 
	 * @return String which holds xml form of the given element
	 * 
	 * @throws KSPException If an marshalling error occurs
	 * 
	 * @throws NullPointerException If parameter is <tt>null</tt>
	 */
	public static String marshalJibx(Object element) throws KSPException {
		if (null == element) {
			MkkLogger.log(MkkLevel.ERROR, "Parameter [element] cannot be null");
			throw new NullPointerException(
					"Parameter [element] cannot be null");
		}

		try {
			IBindingFactory bfact = BindingDirectory.getFactory(element.getClass());
			IMarshallingContext mctx = bfact.createMarshallingContext();
			StringWriter sw = new StringWriter();
			mctx.setOutput(sw);
			mctx.marshalDocument(element, DEFAULT_CHARSET_NAME, null);
			return sw.toString();
		}
		catch (Exception e) {
			throw new KSPException(BaseErrorConstants.X001_errorCode,
					"XML Format Hatası: \n" + e.getMessage(), e);
		}
	}

	/**
	 * Converts character entity references in the given string to unicode characters. For example, <tt>&amp;#231;</tt> is converted to unicode <tt>\u00e7</tt> which is rendered/displayed as
	 * <tt>ç</tt>
	 * 
	 * @see <a href="http://www.w3.org/TR/html4/sgml/entities.html">Character entity references at w3.org </a>
	 */
	public static String htmlToUnicode(String src) {
		StringBuilder result = new StringBuilder(src.length());
		char[] chars = src.toCharArray();
		int maxIndex = chars.length;
		boolean found = false;
		for (int i = 0; i < maxIndex; i++) {
			found = false;
			if ('&' == chars[i] && i + 1 < maxIndex && '#' == chars[i + 1]) {
				int beginJ = i + 2;
				for (int j = beginJ; j < maxIndex; j++) {
					if (';' == chars[j]) {
						if (j == beginJ) // ';' comes after '#'
							break;
						String codeAsString = new String(chars, beginJ,
								(j - beginJ));
						result.append((char) Integer.parseInt(codeAsString));
						i = j;
						found = true;
						break;
					}

					if (!Character.isDigit(chars[j]))
						break;

					// Character entity references may have maximum
					// 4 numeric value (&#xxxx;)
					if (j - i > 5)
						break;
				}
			}

			if (!found)
				result.append(chars[i]);
		}

		return result.toString();
	}

	/**
	 * Converts Turkish characters in given string to entity references For example, unicode <tt>\u00e7</tt> which is rendered/displayed as <tt>ç</tt> is converted to <tt>&amp;#231;</tt>
	 * 
	 * @see <a href="http://www.w3.org/TR/html4/sgml/entities.html">Character entity references at w3.org </a>
	 */
	public static String unicodeToHtml(String src) {
		StringBuilder result = new StringBuilder(src.length());
		char[] chars = src.toCharArray();
		int maxIndex = chars.length;
		for (int i = 0; i < maxIndex; i++) {
			String ref = getRefChar().get("" + chars[i]);
			if (null == ref)
				result.append(chars[i]);
			else
				result.append(ref);
		}
		return result.toString();
	}

	/**
	 * Removes all the occurances of given character from the given source String
	 * 
	 * @return Returns String which does not have given character.
	 */
	public static String removeChar(String src, char ch) {
		StringBuilder result = new StringBuilder(src.length());
		char[] srcChars = src.toCharArray();
		for (int i = 0; i < srcChars.length; i++) {
			if (srcChars[i] != ch)
				result.append(srcChars[i]);
		}
		return result.toString();
	}

	/**
	 * decrypt Value
	 * 
	 * @param encryptedValue
	 * @return
	 */

	public static String decryptData(String encryptedValue, String generalParamKey) {
		try {
			String encryptionKey = new String(Base64.getDecoder().decode(generalParamKey),StandardCharsets.UTF_8);

			SecretKeySpec key = new SecretKeySpec(encryptionKey.getBytes(StandardCharsets.UTF_8), "AES");
			AlgorithmParameterSpec paramSpec = new IvParameterSpec(encryptionKey.getBytes(StandardCharsets.UTF_8));
			Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
			cipher.init(Cipher.DECRYPT_MODE, key, paramSpec);
			byte[] output = Base64.getDecoder().decode(encryptedValue);
			byte[] decrypted = cipher.doFinal(output);

			return new String(decrypted, StandardCharsets.UTF_8);

		}
		catch (Exception e) {
			Tools.stackTraceToString(e);
		}

		return "";
	}

	/**
	 * Removes all the occurances of given <tt>str</tt> from the given <tt>
	 * src</tt>
	 * 
	 * @return Returns String which does not have the <tt>str</tt>.
	 */
	public static String removeString(String src, String str) {
		StringBuilder result = new StringBuilder(src.length());
		int srcSize = src.length();
		int strSize = str.length();
		int start = 0;
		int end = src.indexOf(str);
		while (-1 != end && end <= srcSize) {
			result.append(src.substring(start, end));
			start = end + strSize;
			end = src.indexOf(str, start);
		}
		result.append(src.substring(start));
		return result.toString();
	}

	/**
	 * Removes line separator character(s) from the given String.
	 * <p>
	 * Line separator chracter(s) may vary platform to platform. <tt>\r\n</tt> characters are used in Windows. For Unix, <tt>\n</tt> is used.
	 * <p>
	 * This method removes line separator character(s) by using the platform's own separators on which the thread is executed. That is, if the method is called in Windows, <tt>\r\n</tt> are removed.
	 * 
	 * @return Returns String which does not have line separator character(s).
	 */
	public static String removeLineSeparator(String src) {
		// Platform independent line separator
		String lineSeparator = System.getProperty("line.separator");
		return removeString(src, lineSeparator);
	}

	/**
	 * Removes all the occurances of carriage return (CR='\r') and line feed (LF=new line='\n') characters from the given source String.
	 * 
	 * For this purpose, <tt>removeChar ()</tt> method would have been called two times. When performance is important, this method can be used instead.
	 * 
	 * @return Returns String which does not have line feed and new line characters
	 * @see <tt>removeChar ()</tt>
	 */
	public static String removeCRAndLFCharacters(String src) {
		StringBuilder result = new StringBuilder(src.length());
		char[] srcChars = src.toCharArray();
		for (int i = 0; i < srcChars.length; i++) {
			if (srcChars[i] != CR && srcChars[i] != LF)
				result.append(srcChars[i]);
		}
		return result.toString();
	}

	/**
	 * Removes or replaces CR characters according to the XML standards.
	 * 
	 * To simplify the tasks of applications, the XML processor MUST behave as if it normalized all line breaks in external parsed entities (including the document entity) on input, before parsing, by
	 * translating both the two-character sequence CR LF and any CR that is not followed by LF to a single LF character.
	 * 
	 * @see <a href=http://www.w3.org/TR/REC-xml/#sec-line-ends> http://www.w3.org/TR/REC-xml/#sec-line-ends </a>
	 * @see <a href=http://www.w3.org/TR/REC-xml/#sec-common-syn> http://www.w3.org/TR/REC-xml/#sec-common-syn </a>
	 */
	public static String translateLineEndings(String src) {
		StringBuilder result = new StringBuilder(src.length());
		char[] srcChars = src.toCharArray();

		int length = srcChars.length;
		for (int i = 0; i < length; i++) {
			if (srcChars[i] == CR) {
				if (i + 1 == length || srcChars[i + 1] != LF)
					result.append(LF);
			}
			else {
				result.append(srcChars[i]);
			}
		}
		return result.toString();
	}

	///////
	// Bildirimdeki şablonları düzenlemek için yazılmış metotlar...
	///////

	/**
	 * Cleans the whitespaces of a given string according to attribute conditions.
	 * 
	 * @return Returns String which does not have line feed and new line characters and whitespaces in unnecessary parts
	 */
	public static String attributeWhiteSpaceClean(String src) {
		src = removeCRAndLFCharacters(src);
		src = src.trim();
		StringBuilder result = new StringBuilder(src.length());
		char[] srcChars = src.toCharArray();
		char whiteSpace = ' ';
		for (int i = 0; i < srcChars.length; i++) {
			if (srcChars[i] != whiteSpace)
				result.append(srcChars[i]);
			else if (srcChars[i - 1] != '=' && srcChars[i - 1] != ' '
					&& srcChars[i + 1] != '=')
				result.append(srcChars[i]);
		}
		return result.toString();
	}

	public static String formalizeText(String src) {
		src = src.trim();
		int h_start = src.indexOf('<');
		int h_end = src.indexOf('>');
		String header = "<?xml version=\"1.0\" encoding=";
		if (src.substring(h_start, h_end).indexOf(header) != -1)
			src = src.substring(h_end + 1);
		StringBuilder sbResult = new StringBuilder();
		if (src.indexOf(header) != -1)
			src = src.substring(header.length());
		src = src.trim();
		int start = src.indexOf('<');
		int end = src.indexOf('>');
		while (start != -1 && end != -1) {
			String tmpStr = src.substring(start + 1, end);
			tmpStr = attributeWhiteSpaceClean(tmpStr);
			sbResult.append(src.substring(0, start + 1)).append(tmpStr).append(">");
			src = src.substring(end + 1);
			start = src.indexOf('<');
			end = src.indexOf('>');
		}

		src = "";
		start = sbResult.toString().indexOf('>');
		end = sbResult.toString().substring(sbResult.toString().indexOf('<') + 1).indexOf('<')
				+ sbResult.toString().indexOf('<') + 1;
		while (start != -1 && end != 0) {
			String tmpStr = sbResult.toString().substring(start + 1, end);
			tmpStr = removeCRAndLFCharacters(tmpStr);
			tmpStr = tmpStr.trim();
			if (tmpStr.length() == 0)
				src += sbResult.toString().substring(0, start + 1) + " ";
			else
				src += sbResult.toString().substring(0, start + 1) + tmpStr.trim();
			sbResult = new StringBuilder(sbResult.toString().substring(end));
			start = sbResult.toString().indexOf('>');
			end = sbResult.toString().substring(sbResult.toString().indexOf('<') + 1).indexOf('<')
					+ sbResult.toString().indexOf('<') + 1;
		}
		src += sbResult.toString();
		return src;
	}

	public static String exposeAsCharCodes(String src) {
		char[] chars = src.toCharArray();
		StringBuilder buffer = new StringBuilder(src.length() * 3);
		if (chars.length > 0) {
			buffer.append((int) chars[0]);
			for (int i = 1; i < chars.length; i++) {
				buffer.append(',');
				buffer.append((int) chars[i]);
			}
		}
		return buffer.toString();
	}

	/**
	 * Adds zeros to the left of given value until totalLength is reached.
	 * 
	 * @param value Value whose left side is padded with zeros. If value is negative then the left most character of the result will be a '-' character. For example, the method returns -021 for
	 *            value=-21 and totalLength=4.
	 * 
	 * @param totalLength Total length of the return value. Zero count is calculated from to this value.
	 * 
	 * @return A string represents zero padded form the given value. If totalLenth is not proper for padding zero, String form of value is returned simply. For example value=-21, totalLength=1 is not
	 *         proper and -21 is returned.
	 */
	public static String leftZeroPad(int value, int totalLength) {
		String strValue = String.valueOf(value);
		int valueLength = strValue.length();
		if (totalLength < 2 || totalLength < valueLength)
			return strValue;

		int zeroCount = totalLength - valueLength;
		StringBuilder result = new StringBuilder(totalLength);
		if (value < 0) { // is negative?
			strValue = String.valueOf(Math.abs(value));
			result.append('-'); // the leftmost character
		}
		for (int i = 0; i < zeroCount; i++) {
			result.append('0');
		}
		result.append(strValue);
		return result.toString();
	}

	/**
	 * Adds given characters to the left of given value.
	 * 
	 * @param value Value whose left side is padded with the given characters.
	 * 
	 * @param totalLength Total length of the return value.
	 * 
	 * @param padChar The character which is added to the left of the given value.
	 * 
	 * @return Padded value string
	 */
	public static String leftPad(String value, int totalLength, char padChar) {
		if (null == value)
			value = "";
		if (totalLength < 0)
			totalLength = 0;
		int valueLength = value.length();
		int padCount = totalLength - valueLength;
		StringBuilder result = new StringBuilder(totalLength);
		for (int i = 0; i < padCount; i++) {
			result.append(padChar);
		}
		result.append(value);
		return result.toString();
	}

	/**
	 * Retrieves content of the given stream and returns a byte array which holds the retrieved data.
	 */
	public static byte[] getStreamContent(InputStream is) throws Exception {
		if (null == is)
			return null;
		DataInputStream dis = new DataInputStream(is);
		int i = -1;
		ByteArrayOutputStream bos = new ByteArrayOutputStream();
		byte data[] = new byte[1024];
		while ((i = dis.read(data)) != -1) {
			bos.write(data, 0, i);
		}
		bos.flush();
		dis.close();

		return bos.toByteArray();
	}

	/**
	 * Searches for the given file in classpath and jar/war/ear within which this method is called. If finds the file, loads and returns its content.
	 * 
	 * @see <tt>String getResourceContent (String fileName) </tt>
	 */
	public static InputStream getResourceContentStream(String fileName)
			throws Exception {
		if (null == fileName) {
			MkkLogger.log(MkkLevel.WARN, "Parameter [fileName] cannot be null.");
			throw new IllegalArgumentException("Parameter [fileName] cannot be null.");
		}
		// Use the thread's context ClassLoader. If there isn't one,
		// use the SystemClassloader.
		ClassLoader loader = Thread.currentThread().getContextClassLoader();
		if (null == loader) {
			loader = ClassLoader.getSystemClassLoader();
		}

		InputStream result = loader.getResourceAsStream(fileName);
		if (null == result) {
			MkkLogger.log(MkkLevel.WARN, "Could not find the file [" + fileName + "]");
		}
		return result;
	}

	/**
	 * Searches for the given file in classpath and jar/war/ear within which this method is called. If finds the file, loads and returns its path.
	 * 
	 * @see <tt>String getResourceURL(String fileName) </tt>
	 * @author kgungor
	 */
	public static URL getResourceURL(String fileName)
			throws Exception {
		if (null == fileName) {
			MkkLogger.log(MkkLevel.WARN, "Parameter [fileName] cannot be null.");
			throw new IllegalArgumentException("Parameter [fileName] cannot be null.");
		}
		// Use the thread's context ClassLoader. If there isn't one,
		// use the SystemClassloader.
		ClassLoader loader = Thread.currentThread().getContextClassLoader();
		if (null == loader) {
			loader = ClassLoader.getSystemClassLoader();
		}

		URL urlFile = loader.getResource(fileName);
		if (null == urlFile) {
			MkkLogger.log(MkkLevel.WARN, "Could not find the file [" + fileName + "]");
		}
		return urlFile;
	}

	public static boolean isStringNumeric(String source) throws Exception {
		boolean isNumeric = true;

		char[] srcChars = source.toCharArray();
		for (int i = 0; i < srcChars.length; i++) {
			if (!Character.isDigit(srcChars[i]))
				isNumeric = false;
		}
		return isNumeric;
	}

	public static boolean isStringLowerCaseOrHasSpaces(String source) throws Exception {
		boolean correct = true;

		char[] srcChars = source.toCharArray();
		for (int i = 0; i < srcChars.length; i++) {
			if (Character.isLowerCase(srcChars[i]) || Character.isSpaceChar(srcChars[i]))
				correct = false;
		}

		return correct;
	}

	public static String convertTurkishToEnglish(String strTurkish) {
		strTurkish = strTurkish.toUpperCase();
		for (int i = 0; i < turkishLetters.length; i++)
			strTurkish = strTurkish.replaceAll(turkishLetters[i], englishLetters[i]);

		return strTurkish;
	}
	
	public static String convertInputStreamToString(InputStream inputStream) throws IOException, KSPException {
		StringBuilder stringBuilder = new StringBuilder();
		try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
			String line;
			while ((line = bufferedReader.readLine()) != null) {
				stringBuilder.append(line);
			}
		}
		catch (Exception e) {
			throw new KSPException(BaseErrorConstants.XS019_errorCode, "InputStream convert to string failed: \n" + e.getMessage(), e);
		}

		return stringBuilder.toString();
	}

	public static String defaultEmptyIfNull(Object obj) {
		return Tools.defaultIfEmpty(obj, "");
	}
	
	public static String defaultIfEmpty(Object obj, String defaultValue) {
		if (obj == null)
			return defaultValue;

		return StringUtils.defaultIfEmpty(String.valueOf(obj), defaultValue);
	}
	
	/**
	 * TCKN doğrulama algoritması
	 */
	public static boolean isValidIdentityNumber(String identityNumber) throws KSPException {
		try {
			int tcknMaxLength = 11;
			if (StringUtils.isEmpty(identityNumber)
			        || identityNumber.length() != 11
			        || !identityNumber.matches("^([1-9]{1}[0-9]{10})$")) {
				return false;
			}

			int total = 0;
			int tenthNumber = 0;
			int oddNumberTotal = 0;
			int evenNumberTotal = 0;
			int eleventhNumber = 0;
			for (int i = 0; i < tcknMaxLength; i++) {
				int charNumber = Character.getNumericValue(identityNumber.toCharArray()[i]);
				if (i == 0 || i == 2 || i == 4 || i == 6 || i == 8) {
					oddNumberTotal = oddNumberTotal + charNumber;
					total = total + charNumber;
				}
				else if (i == 1 || i == 3 || i == 5 || i == 7) {
					evenNumberTotal = evenNumberTotal + charNumber;
					total = total + charNumber;
				}
				else if (i == 9) {
					tenthNumber = charNumber;
					total = total + charNumber;
				}
				else if (i == 10) {
					eleventhNumber = charNumber;
				}
			}

			return ((((oddNumberTotal * 7) - evenNumberTotal) % 10) == tenthNumber) && ((total % 10) == eleventhNumber) && (eleventhNumber % 2 == 0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return true;
	}
	
	public static String[] trimAllStrings(String[] strings) {
		String[] buff = new String[strings.length];
		for (int i = 0; i < buff.length; i++)
			buff[i] = strings[i].trim();
		
		return buff;
	}
	
	public static String expectFirstTwoCharMask (String str) {
		return str.replaceAll("(?<=..).", "*");
	}

	public static boolean containsTurkishCharacters(String str) {
		return str.matches(".*[ıİşŞçÇöÖüÜğĞ].*");
	}
}