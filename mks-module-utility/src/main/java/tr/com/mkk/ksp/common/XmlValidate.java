/*
 * Created on 15.Ağu.2005
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.common;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;

import org.dom4j.Document;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class XmlValidate {

	public static int findRowNum(String src) {
		int rowNum = 1;
		char[] srcChars = src.toCharArray();
		for (int i = 0; i < src.length(); i++)
			if (srcChars[i] == '\n')
				rowNum++;
		return rowNum;
	}

	public static String tagValidate(String src) {
		char[] srcChars = src.toCharArray();
		char whiteSpace = ' ';
		StringBuilder sbErr = new StringBuilder();
		if (srcChars[0] == whiteSpace || srcChars[0] == '\r' || srcChars[0] == '\n')
			sbErr.append("	Tag içinde başta boşluk karakteri veya satır sonu karakterleri bulunamaz.\n");
		if (srcChars[src.length() - 1] == whiteSpace || srcChars[src.length() - 1] == '\r' || srcChars[src.length() - 1] == '\n')
			sbErr.append("	Tag içinde sonda boşluk karakteri veya satır sonu karakterleri bulunamaz.\n");
		String str = src.trim();
		char[] strChars = str.toCharArray();
		for (int i = 0; i < strChars.length; i++) {
			if (strChars[i] == ' ')
				if (strChars[i - 1] == ' ' || strChars[i + 1] == ' ') {
					if (strChars[i] == '=')
						sbErr.append("	Tag içinde attribute value atamalarında boşluk bulunmamalıdır\n");
					else
						sbErr.append("	Tag içinde attribute öncesi yalnız bir boşluk bulunmalıdır.\n");
					while (strChars[i] == ' ')
						i++;
				}
				else if (strChars[i - 1] == '=' || strChars[i + 1] == '=') {
					sbErr.append("	Tag içinde attribute value atamalarında boşluk bulunmamalıdır\n");
					while (strChars[i] == ' ')
						i++;
				}
		}
		return sbErr.toString();
	}

	/**
	 * Loads a document from a string.
	 * 
	 * @param xml a the data source
	 * @throw
	 */
	public static Document parseWithSAX(String xml) throws KSPException {
		Document result = null;
		try {
			InputStream is = new ByteArrayInputStream(xml.getBytes(KSPConstants.ENCODING_UTF8));
			InputStreamReader isr = new InputStreamReader(is, KSPConstants.ENCODING_UTF8);
			BufferedReader reader = new BufferedReader(isr);
			XmlUtil xmlUtil = new XmlUtil();
			result = xmlUtil.read(reader);
		}
		catch (Exception e) {
			throw new KSPException(ErrorConstants.X010_errorCode, "Validate edilen XML hatalı. Hata : {0}", new String[] { e.getMessage() });
		}

		return result;
	}

	public static String xmlValidator(String xmlMessage) throws KSPException {
		StringBuilder sbErrMsg = new StringBuilder();

		parseWithSAX(xmlMessage);

		int h_ctrl = xmlMessage.indexOf('<');
		if (h_ctrl > 0) {
			MkkLogger.log(MkkLevel.WARN, "Xml Mesajının başında boşluk veya boş satır bulunamaz.");
			sbErrMsg.append("HATA : Xml Mesajının başında boşluk karakteri veya satır sonu karakteri bulunamaz.\n");
		}
		int l_ctrl = xmlMessage.lastIndexOf('>');
		if (l_ctrl < xmlMessage.length() - 1) {
			MkkLogger.log(MkkLevel.WARN, "Xml Mesajının sonunda boşluk veya boş satır bulunamaz.");
			sbErrMsg.append("HATA : Xml Mesajının sonunda boşluk karakteri veya satır sonu karakteri bulunamaz.\n");
		}
		int h_start = xmlMessage.indexOf('<');
		int h_end = xmlMessage.indexOf('>');
		String header = "<?xml version=\"1.0\" encoding=";
		if (xmlMessage.substring(h_start, h_end).indexOf(header) != -1) {
			MkkLogger.log(MkkLevel.WARN, "Xml Mesajı version ve encoding tanımı içermemelidir.");
			sbErrMsg.append("HATA : Xml Mesajı version ve encoding tanımı içermemelidir.\n");
		}

		return sbErrMsg.toString();
	}
}
