package tr.com.mkk.ksp.common.base;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.Serializable;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import javax.xml.transform.Templates;
import javax.xml.transform.Transformer;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;

import org.apache.commons.lang3.StringUtils;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.Velocity;
import org.jibx.runtime.BindingDirectory;
import org.jibx.runtime.IBindingFactory;
import org.jibx.runtime.IMarshallingContext;
import org.jibx.runtime.IUnmarshallingContext;
import org.jsoup.Jsoup;
import org.jsoup.safety.Whitelist;

import com.google.gson.GsonBuilder;

import freemarker.template.Configuration;
import freemarker.template.Template;
import tr.com.mkk.ksp.common.message.spbean.v0001.SPBean;
import tr.com.mkk.ksp.common.message.spbean.v0001.SPBean.Keys;
import tr.com.mkk.ksp.common.message.spbean.v0001.SPBean.Keys.KeysInner;
import tr.com.mkk.ksp.common.message.spbean.v0001.SPBean.Keys.KeysInner.Matrix;
import tr.com.mkk.ksp.common.message.spbean.v0001.SPBean.Keys.KeysInner.Pair;
import tr.com.mkk.ksp.common.message.spbean.v0001.SPBean.Keys.KeysInner.Vector;
import tr.com.mkk.ksp.common.message.spbean.v0001.SPBean.Keys.KeysInner.Vector.Value;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.BaseErrorConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate;
import tr.com.mkk.ksp.notification.orm.NotificationSimpleTemplate.TemplateRendererType;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Servis parameterelerinin modellenmesinde kullanılan servis.
 * <p>
 * Girisler 0 boyutlu key-value cifti, 1 boyutlu vektor ve 2 boyutlu matris (tablo) olabilir. 1 ve 2 boyut icin, key adiyla iliskilendirilmis DIM ve SIZE degerleri de eklenir.
 * <p>
 * DIM: Matris boyutu SIZE: Satir sayisi
 * <p>
 * Expose edilme formati:
 * <p>
 * key-value cifti icin &lt;key&gt;~&lt;dim&gt;~&lt;value&gt;~
 * <p>
 * vektor icin &lt;key&gt;~&lt;dim&gt;~&lt;size&gt;~&lt;row&gt;~&lt;value&gt;~&lt;row&gt;~& lt;value&gt;~...
 * <p>
 * matris (tablo) icin &lt;key&gt;~&lt;dim&gt;~&lt;size&gt;~&lt;row&gt;~&lt;col&gt;~&lt;value&gt;~& lt;row&gt;~ &lt;col&gt;~&lt;value&gt;~...
 * <p>
 * Ornekler:
 * <p>
 * <b>0 boyutlu </b> <br>
 * sp.put("KEY" "VALUE"); <br>
 * <p>
 * DIM=0 SIZE=0 <br>
 * HashMap'teki karsiligi: <br>
 * Key: KEY Value: VALUE <br>
 * <p>
 * Expose edilmis durum: KEY~0~VALUE~ <br>
 * <p>
 * <p>
 * <b>1 boyutlu (4 satir, 1 sutun) </b> <br>
 * // 1 boyutu elde etmek icin col parametresi <br>
 * //-1 gecilmeli <br>
 * sp.put("VECTOR", 0, -1, "VALUE_0"); <br>
 * sp.put("VECTOR", 1, -1, "VALUE_1"); <br>
 * sp.put("VECTOR", 2, -1, "VALUE_2"); <br>
 * sp.put("VECTOR", 3, -1, "VALUE_3"); <br>
 * <p>
 * DIM=1 SIZE=4 <br>
 * HashMap'teki karsiligi: <br>
 * Key: VECTOR~2~-1 Value: VALUE_2 <br>
 * Key: VECTOR~3~-1 Value: VALUE_3 <br>
 * Key: VECTOR~1~-1 Value: VALUE_1 <br>
 * Key: VECTOR~DIM Value: 1 <br>
 * Key: VECTOR~SIZE Value: 4 <br>
 * Key: VECTOR~0~-1 Value: VALUE_0 <br>
 * <p>
 * Expose edilmis durum: VECTOR~1~4~2~VALUE_2~3~VALUE_3~1~VALUE_1~0~VALUE_0~
 * <p>
 * <p>
 * <b>2 boyutlu (1 satir, 1 sutun) </b> <br>
 * sp.put("TABLE", 0, 0, "VALUE_0_0");
 * <p>
 * DIM=2 SIZE=1 <br>
 * HashMap'teki karsiligi: <br>
 * Key: TABLE~DIM Value: 2 <br>
 * Key: TABLE~SIZE Value: 1 <br>
 * Key: TABLE~0~0 Value: VALUE_0_0 <br>
 * <p>
 * Expose edilmis durum: TABLE~2~1~0~0~VALUE_0_0~ <br>
 * <p>
 * <p>
 * <b>2 boyutlu (1 satir, 2 sutun) </b> <br>
 * sp.put("TABLE", 0, 0, "VALUE_0_0"); <br>
 * sp.put("TABLE", 0, 1, "VALUE_0_1"); <br>
 * <p>
 * DIM=2 SIZE=1 <br>
 * HashMap'teki karsiligi: <br>
 * Key: TABLE~DIM Value: 2 <br>
 * Key: TABLE~0~1 Value: VALUE_0_1 <br>
 * Key: TABLE~SIZE Value: 1 <br>
 * Key: TABLE~0~0 Value: VALUE_0_0 <br>
 * <p>
 * Expose edilmis durum: TABLE~2~2~0~1~VALUE_0_1~0~0~VALUE_0_0~ <br>
 * <p>
 * <p>
 * <b>2 boyutlu (2 satir, 2 sutun) </b> <br>
 * sp.put("TABLE", 0, 0, "VALUE_0_0"); <br>
 * sp.put("TABLE", 0, 1, "VALUE_0_1"); <br>
 * sp.put("TABLE", 1, 0, "VALUE_1_0"); <br>
 * sp.put("TABLE", 1, 1, "VALUE_1_1"); <br>
 * <p>
 * DIM=2 SIZE=2 <br>
 * HashMap'teki karsiligi: <br>
 * Key: TABLE~DIM Value: 2 <br>
 * Key: TABLE~1~1 Value: VALUE_1_1 <br>
 * Key: TABLE~0~1 Value: VALUE_0_1 <br>
 * Key: TABLE~SIZE Value: 2 <br>
 * Key: TABLE~1~0 Value: VALUE_1_0 <br>
 * Key: TABLE~0~0 Value: VALUE_0_0 <br>
 * <p>
 * Expose edilmis durum: TABLE~2~4~1~1~VALUE_1_1~0~1~VALUE_0_1~1~0~VALUE_1_0~0~0~VALUE_0_0~ <br>
 * <p>
 * <p>
 * 
 */
public class SP implements Serializable {
	
	private static final String XML_NS_PREFIX    = ":";
	private static final String START_TAG_FORMAT = "<%s%s>";
	private static final String END_TAG_FORMAT   = "</%s%s>";
	private static final String IGNORED_LIST_TAG = "IGNORED_LIST_TAG";

	private static final long serialVersionUID = 1L;

	/**
	 * In SP, <tt>null</tt> values are represented with <tt>'\u0005'</tt> so that they can be serialized and unserialized as <tt>String</tt> without any problem.
	 */
	private static final char NULL = '\u0005';

	/**
	 * String form of <tt>NULL</tt> value
	 */
	private static final String NULL_STRING = "\u0005";

	/**
	 * <tt>'\u0005'</tt> which represents <tt>null</tt> value in SP cannot be transfered in xsd validated xml due to restriction on <tt>xs:string</tt> type definition of W3C Xml Schema.
	 * <tt>xs:string</tt> accepts only the following characters:
	 * <p>
	 * <tt>
	 * #x9 | #xA | #xD | [#x20-#xD7FF] | [#xE000-#xFFFD] | [#x10000-#x10FFFF]
	 * </tt>
	 * <p>
	 * To make transfer of <tt>'\u0005'</tt> character possible, it is replaced with <tt>x#5</tt>. And while converting xml to SP, <tt>x#5</tt> is replaced with <tt>'\u0005'</tt>.
	 *
	 * @see <a href=http://www.w3.org/TR/2000/WD-xml-2e-20000814#charsets> See the 'Character Range' definition under '2.2 Characters' </a>
	 *
	 */
	private static final String NULL_IN_XML = "x#5";

	private static final String MKS_SINGLE_COLUMN_KEY = "mksSingleColumnKey";

	/**
	 * Servis adı burada saklanmaktadır.
	 */
	private String serviceName = "";

	/**
	 * Servis adı enum olarak saklanmaktadır.
	 */
	private MksServiceEnum serviceNameEnum;

	private MksServiceEnum faultServiceNameEnum;

	/**
	 * Gerçek servis parametreleri bu map içerisinde saklanmaktadır.
	 */
	private ConcurrentHashMap<String, Object> map = null;

	private static IBindingFactory bfact = null;

	/**
	 * Default constructor
	 */
	public SP() {
		map = new ConcurrentHashMap<>();
	}

	/**
	 * Copy constructor
	 * 
	 * @throws IllegalArgumentException if parameter is <tt>null</tt>
	 */
	public SP(SP sp) {
		if (null == sp) {
			IllegalArgumentException iae = new IllegalArgumentException("Parameter cannot be null.");
			MkkLogger.log(MkkLevel.WARN, " SP Constructor : ", iae);
			throw iae;
		}
		this.serviceName = sp.serviceName;
		this.serviceNameEnum = sp.serviceNameEnum;
		this.map = new ConcurrentHashMap();
		this.map.putAll(sp.getInternalHashMap());
	}

	/**
	 * Constructor with given default size.
	 *
	 * @param elementCount the size of the initial hash map (enlarged by %30)
	 */
	public SP(int elementCount) {
		map = new ConcurrentHashMap(elementCount * 4 / 3 + 1);
	}

	/**
	 * HTTP stilinde encode edilerek saklanmakta olan caracterlierin dönüşümü yapılmaktadır.
	 *
	 * @param hiChar Character'i olusturan ilk yarım bayt.
	 * @param loChar Character', oluşturan ikinc yarım bayt
	 * @return Orijinal character.
	 */
	private static char hexToChar(char hiChar, char loChar) {
		int hexValue = 0;

		// get the binary equivalent of the high character value
		if (hiChar >= '0' && hiChar <= '9') {
			hexValue = (hiChar - '0');
		}
		else if (hiChar >= 'A' && hiChar <= 'F') {
			hexValue = (hiChar - 'A') + 10;
		}

		// shift the high character value
		hexValue = hexValue * 16;

		// get the binary equivalent of the low character value
		if (loChar >= '0' && loChar <= '9') {
			hexValue = hexValue + (loChar - '0');
		}
		else if (loChar >= 'A' && loChar <= 'F') {
			hexValue = hexValue + (loChar - 'A') + 10;
		}

		return (char) (0xFFFF & hexValue);
	}

	/**
	 * İki boyutlu parametreler için internal key üretimi.
	 *
	 * @param key
	 * @param row
	 * @param col
	 * @return
	 */
	private static String generateKey(String key, int row, String col) {
		return key + "~" + row + "~" + col;
	}

	/**
	 * İki boyutlu parametreler için internal key üretimi.
	 *
	 * @param key
	 * @param row
	 * @param col
	 * @return
	 */
	private static String generateKey(String key, String row, String col) {
		return key + "~" + row + "~" + col;
	}

	/**
	 * Desimal'den Heksadesimal'e dönüşüm için kullanılan tablo.
	 */
	private static final char[] hexMap = { '0', '1', '2', '3', '4', '5', '6',
			'7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F' };

	/**
	 * String olarak verilen parametreyi, HTTP üzerinden gitmesi problem yaratacak karakterleri HTTP stilinde encode ederek döner.
	 * <p>
	 * Özel karakterlere şu dönüşüm uygulanır: <br>
	 * <ul>
	 * <li><tt>null</tt> ise '\u0005'
	 * <li>Ascii degeri <tt>' '</tt> karakterininkinden daha dusuk olup \r ve \n degilse VEYA <tt>'%'</tt> VEYA <tt>'~'</tt> ise <tt>"%XX"</tt> (XX, karakterin hexadecimal karsiligidir)
	 * <li>Diger karakterler ise oldugu gibi alinir.
	 * </ul>
	 *
	 * @param in
	 * @return
	 */
	private static StringBuilder charToByte(String in) {
		if (in == null) {
			return new StringBuilder(String.valueOf(NULL));
		}

		StringBuilder buffer = new StringBuilder();
		char ch;
		for (int i = 0; i < in.length(); i++) {
			ch = in.charAt(i);
			if ((ch < ' ' && ch != '\n' && ch != '\r')
					|| ch == '%' || ch == '~') {
				buffer.append('%');
				buffer.append(hexMap[(ch & 0xF0) >> 4]);
				buffer.append(hexMap[(ch & 0x0F) >> 0]);
			}
			else {
				buffer.append(ch);
			}
		}
		return buffer;
	}

	/**
	 * Verilen iki boyutlu parametre anahtarı için serialization.
	 *
	 * @param strKey
	 * @return
	 */
	private StringBuilder exposeTable(String strKey) {
		StringBuilder exposed = new StringBuilder();
		int nItemCount = 0;

		Entry entry;
		String key;

		// traverse the bag keys and produce the output
		Iterator iterator = map.entrySet().iterator();
		while (iterator.hasNext()) {
			entry = (Entry) iterator.next();
			key = (String) entry.getKey();

			if (key.startsWith(strKey) && key.indexOf('~') != -1
					&& key.indexOf('~') != key.lastIndexOf('~')) {
				nItemCount++;

				exposed.append(key.substring(key.indexOf('~') + 1));
				exposed.append('~');

				exposed.append(charToByte((String) entry.getValue()));
				exposed.append('~');
			}
		}

		StringBuilder buffer = new StringBuilder();
		buffer.append(strKey);
		buffer.append("~2~");
		buffer.append(nItemCount);
		buffer.append("~");
		buffer.append(exposed);

		return buffer;
	}

	/**
	 * Bir boyutlu tanımlanmış anahtar parametre için serialization.
	 *
	 * @param strKey
	 * @return
	 */
	private StringBuilder exposeList(String strKey) {
		StringBuilder exposed = new StringBuilder();
		int nItemCount = 0;
		Entry entry;
		String key;

		// traverse the bag keys and produce the output
		Iterator iterator = map.entrySet().iterator();
		while (iterator.hasNext()) {
			entry = (Entry) iterator.next();
			key = (String) entry.getKey();

			if (key.startsWith(strKey) && key.indexOf('~') != -1
					&& key.indexOf('~') != key.lastIndexOf('~')) {
				nItemCount++;

				exposed.append(key.substring(key.indexOf('~') + 1, key
						.lastIndexOf('~') + 1));

				exposed.append(charToByte((String) entry.getValue()));
				exposed.append('~');
			}
		}

		StringBuilder buffer = new StringBuilder();
		buffer.append(strKey);
		buffer.append("~1~");
		buffer.append(nItemCount);
		buffer.append("~");
		buffer.append(exposed);

		return buffer;
	}

	/**
	 * Saklanan parametre ve servis tanımını temizleyen kaynak kod.
	 *
	 */
	public void clear() {
		serviceName = "";
		serviceNameEnum = null;
		faultServiceNameEnum = null;
		map.clear();
	}

	/**
	 * herhangi bir parametre tanımlanıp tanımlanmadığını döner.
	 *
	 * @author msurav
	 *
	 */
	public boolean isEmpty() {
		return map.isEmpty();
	}

	/**
	 * Checks whether any parameter or service name is defined.
	 *
	 * @return Returns <tt>true</tt> if service name or a parameter is defined, returns <tt>false</tt> otherwise.
	 *
	 * @see <tt>isEmpty ()</tt>
	 *
	 */
	public boolean isTotallyEmpty() {
		return ("".equals(serviceName) && isEmpty() && serviceNameEnum == null);
	}

	/**
	 * Verilen servis parametresini kendi içerisine kopyalar.
	 *
	 * @param spin
	 */
	public SP putAll(SP spin) {

		if (spin != null) {
			ConcurrentHashMap inMap = spin.map;
			for (Object entries : inMap.entrySet()) {
				Map.Entry entry = (Map.Entry) entries;
				map.put((String) entry.getKey(), entry.getValue());
			}
		}
		return this;
	}

	public SP putAll(ConcurrentMap<String, String> dataMap) {
		for (Entry<String, String> entry : dataMap.entrySet()) {
			map.put(entry.getKey(), entry.getValue());
		}
		return this;
	}

	public SP putAll(Properties props) {

		if (props != null) {

			for (Entry<Object, Object> entry : props.entrySet()) {

				map.put(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
			}
		}
		return this;
	}

	/**
	 * Verilen servis parametresini kendi içerisine kopyalar. (Sadece belirtilen key ler icin)
	 *
	 * @param spin
	 */
	public SP putAll(SP spin, String[] paramKeys) {
		ConcurrentHashMap inMap = spin.map;
		List<String> paramKeyList = Arrays.asList(paramKeys);
		for (Object entries : inMap.entrySet()) {
			Map.Entry entry = (Map.Entry) entries;
			if (paramKeyList.contains(entry.getKey()))
				map.put((String) entry.getKey(), entry.getValue());
		}
		return this;
	}

	/**
	 * Service parametresini HTTP üzerinden geçirilecek şekilde serialize eder.
	 *
	 * @return
	 */
	public char[] expose() {
		StringBuilder buffer = new StringBuilder();
		ConcurrentHashMap exposedKeys = new ConcurrentHashMap();

		// prepend the service name associated with the bag
		buffer.append(getServiceName());
		buffer.append('~');

		String key;
		Entry entry;
		// traverse the bag keys and produce the output
		Iterator iterator = map.entrySet().iterator();
		while (iterator.hasNext()) {
			entry = (Entry) iterator.next();
			key = (String) entry.getKey();

			if (key.indexOf('~') < 0) {
				// 0-dimensional keys

				buffer.append(key);
				buffer.append("~");

				buffer.append(0);
				buffer.append("~");

				buffer.append(charToByte((String) entry.getValue()));
				buffer.append('~');
			}
			else {
				String k = key.substring(0, key.indexOf('~'));

				// 1 ve 2 boyutlu verilerde ayni key'i iceren DIM, SIZE ve value
				// elemanlari
				// hashmap'te yer alacaktir. Bunlardan ilkiyle karsilasildiginda
				// expose
				// yapilmasi yeterlidir.
				if (exposedKeys.containsKey(k))
					continue;

				int dim = getDim(k);

				if (dim == 2) {
					buffer.append(exposeTable(k));
					exposedKeys.put(k, "");
				}
				else if (dim == 1) {
					buffer.append(exposeList(k));
					exposedKeys.put(k, "");
				}
			}
		}

		return buffer.toString().toCharArray();
	}

	/**
	 * Serialize edilmiş içerikten Servis parametresini oluşturur.
	 *
	 * @param content
	 */
	public SP impose(char[] content) {
		// clear the bag
		clear();

		char character = ' ';
		int idx = 0;

		// an empty string is an empty bag...
		if (content.length == 0) {
			return this;
		}

		// extract the service name associated with the bag
		for (idx = 0; content.length > idx && content[idx] != '~'; idx++) {
			serviceName += content[idx];
		}

		int state = Key; // default state is to read key
		StringBuilder strToken = new StringBuilder();

		StringBuilder strKey = new StringBuilder();

		int nItemCount = 0;
		int nRow = 0;
		StringBuilder strColumn = new StringBuilder();

		// extract the bag content
		for (++idx; idx < content.length; idx++) {
			character = content[idx];

			// handle ordinary characters
			if (character != '~') {
				if (character != NULL) {
					if (character == '%') {
						// handle hexadecimal character
						if (idx + 3 >= content.length) {
							// an errornous expose
							return this;
						}

						// convert the special character from the specified hex
						// value
						character = hexToChar(content[idx + 1],
								content[idx + 2]);
						idx += 2;
					}

					strToken.append(character);
				}
				else {
					strToken.append("");
				}

				if ((idx + 1) != content.length) {
					continue;
				}
			}

			switch (state) {
			case Key:
				strKey = strToken;
				state = Dim;
				break;

			case Dim:
				if (strToken.toString().equals("2")) {
					state = TwoDimCount;
				}
				else if (strToken.toString().equals("1")) {
					state = OneDimCount;
				}
				else if (strToken.toString().equals("0")) {
					state = ZeroDimValue;
				}
				else {
					// there is something wrong; just return
					return this;
				}
				break;

			case ZeroDimValue:
				put(strKey.toString(), strToken.toString());
				state = Key;
				break;

			case OneDimCount:
				try {
					nItemCount = Integer.parseInt(strToken.toString());
				}
				catch (NumberFormatException e) {
					nItemCount = 0;
				}

				if (nItemCount == 0) {
					state = Key;
				}
				else {
					state = OneDimRow;
				}
				break;

			case OneDimRow:
				try {
					nRow = Integer.parseInt(strToken.toString());
				}
				catch (NumberFormatException e2) {
					nRow = 0;
				}
				state = OneDimValue;
				break;

			case OneDimValue:
				put(strKey.toString(), nRow, "-1", strToken.toString());
				nItemCount--;

				if (nItemCount == 0) {
					state = Key;
				}
				else {
					state = OneDimRow;
				}
				break;

			case TwoDimCount:
				try {
					nItemCount = Integer.parseInt(strToken.toString());
				}
				catch (NumberFormatException e1) {
					nItemCount = 0;
				}
				if (nItemCount == 0) {
					state = Key;
				}
				else {
					state = TwoDimRow;
				}
				break;

			case TwoDimRow:
				try {
					nRow = Integer.parseInt(strToken.toString());
				}
				catch (NumberFormatException e) {
					nRow = 0;
				}
				state = TwoDimCol;
				break;

			case TwoDimCol:
				strColumn = strToken;
				state = TwoDimValue;
				break;

			case TwoDimValue:
				put(strKey.toString(), nRow, strColumn.toString(), strToken.toString());
				nItemCount--;

				if (nItemCount == 0) {
					state = Key;
				}
				else {
					state = TwoDimRow;
				}
				break;

			default:
				// there is something wierd; just return
				return this;
			}

			// cleanup the token for the next stage
			strToken = new StringBuilder();
		}

		return this;
	}

	/**
	 * Verilen anahtarın servis parametresinde tanımlı olup olmadığını döner.
	 *
	 * @param key 0-boyutlu anahtar
	 * @return
	 */
	public boolean existsKey(String key) {
		return map.containsKey(key);
	}

	/**
	 * Verilen anahtarın servis parametresinde tanımlı olup olmadığını döner.
	 *
	 * @param key 2-boyutlu anahtar
	 * @param row
	 * @param col
	 * @return
	 */
	public boolean existsKey(String key, int row, String col) {
		return map.containsKey(generateKey(key, row, col));
	}

	/**
	 * Verilen anahtarın servis parametresinde tanımlı olup olmadığını döner.
	 *
	 * @param key 2-boyutlu anahtar
	 * @param row
	 * @param col
	 * @return
	 */
	public boolean existsKey(String key, String row, String col) {
		return map.containsKey(generateKey(key, row, col));
	}

	/**
	 * Verilen anahtara karşılık gelen değeri döner.
	 *
	 * @param key 0-boyutlu anahtar
	 * @return
	 * @throws KSPException
	 */
	public String getAsString(String key) throws KSPException {
		if (!map.containsKey(key)) {
			throw (new KSPException(BaseErrorConstants.SP001_errorCode, "Bir hata oluştu. Eksik parametre: {0} ", new String[] { key }));
		}

		Object o = map.get(key);
		return (String) o;
	}

	/**
	 * Verilen anahtara karşılık gelen değer olmasa da döner.
	 *
	 * @param key 0-boyutlu anahtar
	 * @return
	 * @throws KSPException
	 */
	public String getAsStringNotFound(String key) {
		return (String) map.getOrDefault(key, "");
	}

	/**
	 * Verilen bir olası anahtar kümesi için olası ilk anahtara karşılık gelen değeri döner. Anahtar öncelik sırası önemlidir.
	 *
	 * @param key 0-boyutlu anahtar
	 * @return
	 * @throws KSPException
	 */
	public String getAsXString(String[] keys) throws KSPException {
		String result = "";
		for (int i = 0; i < keys.length; i++) {
			if (map.containsKey(keys[i])) {
				Object o = map.get(keys[i]);
				result = (String) o;
				break;
			}
		}
		return result;
	}

	/**
	 * Returns the internally stored map. Bu method AURORA platformunda kullanılan CSBag'e dönüşüm sırasında kullanılmaktadır.
	 *
	 * @return
	 */
	public ConcurrentHashMap getInternalHashMap() {
		return map;
	}

	/**
	 * Verilen anaktara karşılık gelen değeri döner.
	 *
	 * @param key 0-boyutlu anahtar.
	 * @return
	 * @throws KSPException
	 */
	public SPValue get(String key) throws KSPException {
		if (!map.containsKey(key)) {
			throw (new KSPException(BaseErrorConstants.SP001_errorCode, "Bir hata oluştu. Eksik parametre: {0} ", new String[] { key }));
		}

		Object o = map.get(key);
		return new SPValue(o);
	}
	
	/**
	 * Verilen anaktara karşılık gelen int değeri döner.
	 * Değer yoksa 0 döner
	 *
	 * @param key 0-boyutlu anahtar.
	 * @return
	 * @throws KSPException
	 */
	public int getIntOrZero(String key) {
		Object o = map.get(key);
		return (o != null) ? Integer.parseInt((String)o) : 0;
	}

	/**
	 * Verilen anahtara karşılık gelen değeri döner. Değer yoksa default değer döner.
	 *
	 * @param key 0-boyutlu anahtar.
	 * @return
	 * @throws KSPException
	 */
	public SPValue getValueNotFound(String key) throws KSPException {
		Object o = map.getOrDefault(key, "");
		return new SPValue(o);
	}

	/**
	 * Verilen anaktara karşılık gelen değeri String olarak döner.
	 *
	 * @param key 2-boyutlu anahtar.
	 * @param row
	 * @param col
	 * @return
	 * @throws KSPException
	 */
	public String getAsString(String key, int row, String col)
			throws KSPException {
		if (!map.containsKey(generateKey(key, row, col))) {
			throw (new KSPException(BaseErrorConstants.SP001_errorCode, "Bir hata oluştu. Eksik parametre: {0} ",
					new String[] { key + "," + row + "," + col }));
		}

		Object o = map.get(generateKey(key, row, col));
		return (String) o;
	}
	
	public String getAsStringNotFound(String key, int row, String col) {
		return (String) map.getOrDefault(generateKey(key, row, col), "");
	}

	/**
	 * SP kümesinini verilen anahtara göre sub SP haline getirir
	 *
	 * @param key 2-boyutlu anahtar.
	 * @param beginRow
	 * @param endRow
	 * @return HashMap
	 * @throws KSPException
	 */
	public SP getSubSP(String key, int beginRow, int endRow) throws KSPException {
		SP subSP = new SP();

		if (getSize(key) < endRow || beginRow >= endRow)
			throw new IllegalArgumentException(
					"Could not get subSP. One of the beginRow[" + beginRow + "] , endRow[" + endRow + "] size is incorrect");
		int index = 0;
		while (beginRow < endRow) {
			ConcurrentHashMap rowMap = this.getRow(key, beginRow);
			for (Object col : rowMap.keySet()) {
				subSP.put(key, index, col.toString(), (String) rowMap.get(col.toString()));
			}
			beginRow++;
			index++;
		}
		return subSP;
	}


	/**
	 * Verilen anaktara karşılık gelen satır değerlerini map olarak döner.
	 *
	 * @param key 2-boyutlu anahtar.
	 * @param row
	 * @return HashMap
	 * @throws KSPException
	 */
	public ConcurrentHashMap getRow(String key, int row) throws KSPException {
		ConcurrentHashMap rowMap = new ConcurrentHashMap();
		for (Object generatedKey : map.keySet()) {
			String col = generatedKey.toString().replace(key + "~" + row + "~", "");

			if (!map.containsKey(generateKey(key, row, col))) {
				continue;
			}
			else {
				rowMap.put(col, map.get(generateKey(key, row, col)));
			}
		}
		return rowMap;
	}

	/**
	 * Verilen anaktara karşılık gelen değeri döner.
	 *
	 * @param key 2-boyutlu anahtar.
	 * @param row
	 * @param col
	 * @return
	 * @throws KSPException
	 */
	public SPValue get(String key, int row, String col) throws KSPException {
		if (!map.containsKey(generateKey(key, row, col))) {
			throw (new KSPException(BaseErrorConstants.SP001_errorCode,
					"Bir hata oluştu. Eksik parametre: {0} ", new String[] { key + "," + row + "," + col }));
		}

		Object o = map.get(generateKey(key, row, col));
		return new SPValue(o);
	}


	/**
	 * Verilen anahtara karşılık gelen değeri String olarak döner.
	 *
	 * @param key 2-boyutlu anahtar.
	 * @param row
	 * @param col
	 * @return
	 * @throws KSPException
	 */
	public String getAsString(String key, String row, String col)
			throws KSPException {
		// Onceki kodla ayni sonucu verir. Ancak, map icinde yapilan ekstra
		// sorgu engellenmis olur.
		String value = (String) map.get(generateKey(key, row, col));
		if (null == value) {
			throw (new KSPException(BaseErrorConstants.SP001_errorCode,
					"Bir hata oluştu. Eksik parametre: {0} ", new String[] { key + "," + row + "," + col }));
		}
		return value;

	}

	/**
	 * Verilen anaktara karşılık gelen değeri döner.
	 *
	 * @param key 2-boyutlu anahtar.
	 * @param row
	 * @param col
	 * @return
	 * @throws KSPException
	 */
	public SPValue get(String key, String row, String col) throws KSPException {
		if (!map.containsKey(generateKey(key, row, col))) {
			throw (new KSPException(BaseErrorConstants.SP001_errorCode,
					"Bir hata oluştu. Eksik parametre: {0} ", new String[] { key + "," + row + "," + col }));
		}

		Object o = map.get(generateKey(key, row, col));
		return new SPValue(o);
	}

	public SP put(String key, String value) {
		map.put(key, StringUtils.defaultIfEmpty(value, ""));
		return this;
	}

	public SP put(String key, int row, String col, String value) {
		map.put(generateKey(key, row, col), StringUtils.defaultIfEmpty(value, ""));

		if ((row + 1) > getSize(key)) {
			map.put(key + "~SIZE", String.valueOf(row + 1));
		}

		if (col.equals("-1")) {
			put(key + "~DIM", String.valueOf(1));
		}
		else {
			put(key + "~DIM", String.valueOf(2));
		}

		return this;
	}

	public SP remove(String key) {
		map.remove(key);
		return this;
	}

	/**
	 * Verilen anahtara ait verileri Servis Parametresi içeriğinden temizler <br>
	 * 
	 * <pre>
	 * key 'table' anahtarı olduğu durumda
	 * 'table' içeriğiyle birlikte silinir
	 * </pre>
	 * 
	 * <br>
	 * 
	 * @param key 0-boyutlu ya da 2-boyutlu anahtar
	 * @return
	 */
	public SP removeAll(String key) {
		ConcurrentHashMap newMap = new ConcurrentHashMap(map);
		Iterator it = newMap.keySet().iterator();

		while (it.hasNext()) {
			String existKey = it.next().toString();
			if (existKey.startsWith(key + "~")) // ~ internal key ayracı:
												// TABLE~ROW~COL
				map.remove(existKey);
		}
		map.remove(key);
		return this;
	}

	public SP remove(String key, int row, String col) {
		map.remove(generateKey(key, row, col));
		return this;
	}

	public SP remove(String key, String row, String col) {
		map.remove(generateKey(key, row, col));
		return this;
	}

	public String getServiceName() {
		if (serviceNameEnum != null)
			return serviceNameEnum.toString();
		else
			return serviceName;
	}

	public MksServiceEnum getMksServiceName() {
		return serviceNameEnum;
	}

	public SP setServiceName(String service) {
		this.serviceName = service;
		return this;
	}

	public SP setServiceName(MksServiceEnum serviceNameEnum) {
		this.serviceNameEnum = serviceNameEnum;
		return this;
	}

	public MksServiceEnum getFaultServiceNameEnum() {
		return faultServiceNameEnum;
	}

	public void setFaultServiceNameEnum(MksServiceEnum faultServiceNameEnum) {
		this.faultServiceNameEnum = faultServiceNameEnum;
	}

	public int getDim(String key) {
		Object o = map.get(key + "~DIM");
		int dim = 0;
		try {
			if(o != null)
				return Integer.parseInt((String) o);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "getDim >> error but ignored: " + e.getMessage());
		}
		
		return dim;
	}

	public int getSize(String key) {
		Object o = map.get(key + "~SIZE");
		int size = 0;
		try {
			if(o != null)
				return Integer.parseInt((String) o);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "getSize >> error but ignored: " + e.getMessage());
		}
		
		return size;
	}

	private static final int Key = 1;

	private static final int Dim = 2;

	private static final int ZeroDimValue = 3;

	private static final int OneDimCount = 4;

	private static final int OneDimRow = 5;

	private static final int OneDimValue = 6;

	private static final int TwoDimCount = 7;

	private static final int TwoDimRow = 8;

	private static final int TwoDimCol = 9;

	private static final int TwoDimValue = 10;

	public SP put(String key, boolean value) {
		put(key, value ? "1" : "0");
		return this;
	}

	public SP put(String key, byte value) {
		put(key, String.valueOf(value));
		return this;
	}

	public SP put(String key, char value) {
		put(key, String.valueOf(value));
		return this;
	}

	public SP put(String key, SP value) {
		put(key, String.valueOf(value.expose()));
		return this;
	}

	public SP put(String key, SPValue value) throws KSPException {
		if (value != null) {
			put(key, value.toString());
		}
		else {
			throw new KSPException(BaseErrorConstants.SP003_errorCode, "Bir hata oluştu.  Eksik parametre: {0} ", new String[] { key });
		}
		return this;
	}

	public SP put(String key, double value) {
		put(key, String.valueOf(value));
		return this;
	}

	public SP put(String key, float value) {
		put(key, String.valueOf(value));
		return this;
	}

	public SP put(String key, int value) {
		put(key, String.valueOf(value));
		return this;
	}

	public SP put(String key, int row, int col, boolean value) {
		map.put(generateKey(key, row, String.valueOf(col)), value ? "1" : "0");

		if ((row + 1) > getSize(key)) {
			map.put(key + "~SIZE", String.valueOf(row + 1));
		}

		if (col == -1) // 1 boyutlu
		{
			put(key + "~DIM", String.valueOf(1));
		}
		else // 2 boyutlu
		{
			put(key + "~DIM", String.valueOf(2));
		}

		return this;
	}

	public SP put(String key, int row, int col, byte value) {
		map.put(generateKey(key, row, String.valueOf(col)), String.valueOf(value));

		if ((row + 1) > getSize(key)) {
			map.put(key + "~SIZE", String.valueOf(row + 1));
		}

		if (col == -1) {
			put(key + "~DIM", String.valueOf(1));
		}
		else {
			put(key + "~DIM", String.valueOf(2));
		}

		return this;
	}

	public SP put(String key, int row, int col, char value) {
		map.put(generateKey(key, row, String.valueOf(col)), String.valueOf(value));

		if ((row + 1) > getSize(key)) {
			map.put(key + "~SIZE", String.valueOf(row + 1));
		}

		if (col == -1) {
			put(key + "~DIM", String.valueOf(1));
		}
		else {
			put(key + "~DIM", String.valueOf(2));
		}
		return this;
	}

	public SP put(String key, int row, int col, SP value) throws KSPException {
		if (value != null) {
			map.put(generateKey(key, row, String.valueOf(col)), String.valueOf(value.expose()));
		}
		else {
			throw new KSPException(BaseErrorConstants.SP003_errorCode, "Bir hata oluştu.  Eksik parametre: {0} ", new String[] { key });
		}

		if ((row + 1) > getSize(key)) {
			map.put(key + "~SIZE", String.valueOf(row + 1));
		}

		if (col == -1) {
			put(key + "~DIM", String.valueOf(1));
		}
		else {
			put(key + "~DIM", String.valueOf(2));
		}
		return this;
	}

	public SP put(String key, int row, int col, SPValue value) throws KSPException {
		if (value != null) {
			map.put(generateKey(key, row, String.valueOf(col)), value.toString());
		}
		else {
			throw new KSPException(BaseErrorConstants.SP003_errorCode, "Bir hata oluştu.  Eksik parametre: {0} ", new String[] { key });
		}

		if ((row + 1) > getSize(key)) {
			map.put(key + "~SIZE", String.valueOf(row + 1));
		}

		if (col == -1) {
			put(key + "~DIM", String.valueOf(1));
		}
		else {
			put(key + "~DIM", String.valueOf(2));
		}
		return this;
	}

	public SP put(String key, int row, int col, double value) {
		map.put(generateKey(key, row, String.valueOf(col)), String.valueOf(value));

		if ((row + 1) > getSize(key)) {
			map.put(key + "~SIZE", String.valueOf(row + 1));
		}

		if (col == -1) {
			put(key + "~DIM", String.valueOf(1));
		}
		else {
			put(key + "~DIM", String.valueOf(2));
		}
		return this;
	}

	public SP put(String key, int row, int col, float value) {
		map.put(generateKey(key, row, String.valueOf(col)), String.valueOf(value));

		if ((row + 1) > getSize(key)) {
			map.put(key + "~SIZE", String.valueOf(row + 1));
		}

		if (col == -1) {
			put(key + "~DIM", String.valueOf(1));
		}
		else {
			put(key + "~DIM", String.valueOf(2));
		}
		return this;
	}

	public SP put(String key, int row, int col, int value) {
		map.put(generateKey(key, row, String.valueOf(col)), String.valueOf(value));

		if ((row + 1) > getSize(key)) {
			map.put(key + "~SIZE", String.valueOf(row + 1));
		}

		if (col == -1) {
			put(key + "~DIM", String.valueOf(1));
		}
		else {
			put(key + "~DIM", String.valueOf(2));
		}
		return this;
	}

	public SP put(String key, int row, int col, long value) {
		map.put(generateKey(key, row, String.valueOf(col)), String.valueOf(value));

		if ((row + 1) > getSize(key)) {
			map.put(key + "~SIZE", String.valueOf(row + 1));
		}

		if (col == -1) {
			put(key + "~DIM", String.valueOf(1));
		}
		else {
			put(key + "~DIM", String.valueOf(2));
		}
		return this;
	}

	public SP put(String key, int row, int col, short value) {
		map.put(generateKey(key, row, String.valueOf(col)), String.valueOf(value));

		if ((row + 1) > getSize(key)) {
			map.put(key + "~SIZE", String.valueOf(row + 1));
		}

		if (col == -1) {
			put(key + "~DIM", String.valueOf(1));
		}
		else {
			put(key + "~DIM", String.valueOf(2));
		}
		return this;
	}

	public SP put(String key, int row, int col, String value) {
		map.put(generateKey(key, row, String.valueOf(col)), StringUtils.defaultIfEmpty(value, ""));

		if ((row + 1) > getSize(key)) {
			map.put(key + "~SIZE", String.valueOf(row + 1));
		}

		if (col == -1) {
			put(key + "~DIM", String.valueOf(1));
		}
		else {
			put(key + "~DIM", String.valueOf(2));
		}
		return this;
	}

	public SP put(String key, int row, String columnName, boolean value) {
		put(key, row, columnName, value ? "1" : "0");
		return this;
	}

	public SP put(String key, int row, String columnName, byte value) {
		map.put(generateKey(key, row, columnName), String.valueOf(value));

		if ((row + 1) > getSize(key)) {
			map.put(key + "~SIZE", String.valueOf(row + 1));
		}

		if (columnName.equals("-1")) {
			put(key + "~DIM", String.valueOf(1));
		}
		else {
			put(key + "~DIM", String.valueOf(2));
		}
		return this;
	}

	public SP put(String key, int row, String columnName, byte[] value) {
		map.put(generateKey(key, row, columnName), value);

		if ((row + 1) > getSize(key)) {
			map.put(key + "~SIZE", String.valueOf(row + 1));
		}

		if (columnName.equals("-1")) {
			put(key + "~DIM", String.valueOf(1));
		}
		else {
			put(key + "~DIM", String.valueOf(2));
		}
		return this;
	}

	public SP put(String key, int row, String columnName, char value) {
		map.put(generateKey(key, row, columnName), String.valueOf(value));

		if ((row + 1) > getSize(key)) {
			map.put(key + "~SIZE", String.valueOf(row + 1));
		}

		if (columnName.equals("-1")) {
			put(key + "~DIM", String.valueOf(1));
		}
		else {
			put(key + "~DIM", String.valueOf(2));
		}
		return this;
	}

	public SP put(String key, int row, String columnName, SP value) {
		if (value != null) {
			map.put(generateKey(key, row, columnName), String.valueOf(value.expose()));
		}
		else {
			map.put(generateKey(key, row, columnName), "");
		}

		if ((row + 1) > getSize(key)) {
			map.put(key + "~SIZE", String.valueOf(row + 1));
		}

		if (columnName.equals("-1")) {
			put(key + "~DIM", String.valueOf(1));
		}
		else {
			put(key + "~DIM", String.valueOf(2));
		}
		return this;
	}

	public SP put(String key, int row, String columnName, SPValue value) throws KSPException {
		if (value != null) {
			map.put(generateKey(key, row, columnName), value.toString());
		}
		else {
			throw (new KSPException(BaseErrorConstants.SP003_errorCode, "Bir hata oluştu.  Eksik parametre: {0} ", new String[] { key }));
		}

		if ((row + 1) > getSize(key)) {
			map.put(key + "~SIZE", String.valueOf(row + 1));
		}

		if (columnName.equals("-1")) {
			put(key + "~DIM", String.valueOf(1));
		}
		else {
			put(key + "~DIM", String.valueOf(2));
		}
		return this;
	}

	public SP put(String key, int row, String columnName, double value) {
		map.put(generateKey(key, row, columnName), String.valueOf(value));

		if ((row + 1) > getSize(key)) {
			map.put(key + "~SIZE", String.valueOf(row + 1));
		}

		if (columnName.equals("-1")) {
			put(key + "~DIM", String.valueOf(1));
		}
		else {
			put(key + "~DIM", String.valueOf(2));
		}
		return this;
	}

	public SP put(String key, int row, String columnName, float value) {
		map.put(generateKey(key, row, columnName), String.valueOf(value));

		if ((row + 1) > getSize(key)) {
			map.put(key + "~SIZE", String.valueOf(row + 1));
		}

		if (columnName.equals("-1")) {
			put(key + "~DIM", String.valueOf(1));
		}
		else {
			put(key + "~DIM", String.valueOf(2));
		}
		return this;
	}

	public SP put(String key, int row, String columnName, int value) {
		map.put(generateKey(key, row, columnName), String.valueOf(value));

		if ((row + 1) > getSize(key)) {
			map.put(key + "~SIZE", String.valueOf(row + 1));
		}

		if (columnName.equals("-1")) {
			put(key + "~DIM", String.valueOf(1));
		}
		else {
			put(key + "~DIM", String.valueOf(2));
		}
		return this;
	}

	public SP put(String key, int row, String columnName, long value) {
		map.put(generateKey(key, row, columnName), String.valueOf(value));

		if ((row + 1) > getSize(key)) {
			map.put(key + "~SIZE", String.valueOf(row + 1));
		}

		if (columnName.equals("-1")) {
			put(key + "~DIM", String.valueOf(1));
		}
		else {
			put(key + "~DIM", String.valueOf(2));
		}
		return this;
	}

	public SP put(String key, int row, String columnName, short value) {
		map.put(generateKey(key, row, columnName), String.valueOf(value));

		if ((row + 1) > getSize(key)) {
			map.put(key + "~SIZE", String.valueOf(row + 1));
		}

		if (columnName.equals("-1")) {
			put(key + "~DIM", String.valueOf(1));
		}
		else {
			put(key + "~DIM", String.valueOf(2));
		}
		return this;
	}

	public SP put(String key, long value) {
		put(key, String.valueOf(value));
		return this;
	}

	public SP put(String key, short value) {
		put(key, String.valueOf(value));
		return this;
	}

	public SP put(String key, int row, int col, BigDecimal value) {
		if (value != null) {
			map.put(generateKey(key, row, String.valueOf(col)), value.toString());
		}
		else {
			map.put(generateKey(key, row, String.valueOf(col)), "");
		}

		if ((row + 1) > getSize(key)) {
			map.put(key + "~SIZE", String.valueOf(row + 1));
		}

		if (col == -1) {
			put(key + "~DIM", String.valueOf(1));
		}
		else {
			put(key + "~DIM", String.valueOf(2));
		}
		return this;
	}

	public SP put(String key, int row, String columnName, BigDecimal value) throws KSPException {
		if (value != null) {
			map.put(generateKey(key, row, columnName), value.toString());
		}
		else {
			try {
				throw new KSPException(BaseErrorConstants.SP003_errorCode, "Bir hata oluştu.  Eksik parametre: {0} ", new String[] { key });
			}
			catch (Exception e) {
				Tools.stackTraceToString(e);
				map.put(generateKey(key, row, columnName), BigDecimal.ZERO.toString());
			}
		}

		if ((row + 1) > getSize(key)) {
			map.put(key + "~SIZE", String.valueOf(row + 1));
		}

		if (columnName.equals("-1")) {
			put(key + "~DIM", String.valueOf(1));
		}
		else {
			put(key + "~DIM", String.valueOf(2));
		}
		return this;
	}

	public SP put(String key, BigDecimal value) throws KSPException {
		try {
			if (value != null) {
				put(key, value.toString());
			}
			else {
				throw new KSPException(BaseErrorConstants.SP003_errorCode, "Bir hata oluştu.  Eksik parametre: {0} ", new String[] { key });
			}			
		}
		catch (Exception e) {
			Tools.stackTraceToString(e);
			put(key, BigDecimal.ZERO.toString());
		}

		return this;
	}

	public SP putObject(String key, Object value) throws KSPException {
		if (value != null) {
			map.put(key, value);
			return this;
		}
		else {
			throw new KSPException(BaseErrorConstants.SP003_errorCode, "Bir hata oluştu.  Eksik parametre: {0} ", new String[] { key });
		}
	}

	public Object getAsObject(String key) throws KSPException {

		if (!map.containsKey(key)) {
			throw (new KSPException(BaseErrorConstants.SP001_errorCode, "Bir hata oluştu. Eksik parametre: {0} ", new String[] { key }));
		}

		Object o = map.get(key);
		return o;
	}

	public <T extends Serializable> T getAsObject(String key, Class<T> clazz) throws KSPException {

		if (!map.containsKey(key)) {
			throw (new KSPException(BaseErrorConstants.SP001_errorCode, "Bir hata oluştu. Eksik parametre: {0} ", new String[] { key }));
		}

		Object o = map.get(key);
		return (T) o;
	}

	public String toString() {
		StringBuilder buffer = new StringBuilder();
		ConcurrentHashMap exposedKeys = new ConcurrentHashMap();

		// prepend the service name associated with the bag
		buffer.append(getServiceName());
		buffer.append('\r');
		buffer.append('\n');

		Entry entry;
		String key;

		// traverse the bag keys and produce the output
		Iterator iterator = map.entrySet().iterator();
		while (iterator.hasNext()) {
			entry = (Entry) iterator.next();
			key = (String) entry.getKey();

			if (key.indexOf('~') < 0) {
				// 0-dimensional keys

				buffer.append(blankPad(key, 40, '.'));
				buffer.append((String) entry.getValue());
				buffer.append('\r');
				buffer.append('\n');
			}
			else {
				String k = key.substring(0, key.indexOf('~'));

				if (exposedKeys.containsKey(k))
					continue;

				int dim = getDim(k);

				if (dim == 2) {
					buffer.append(toString_Table(k));
					exposedKeys.put(k, "");
				}
				else if (dim == 1) {
					buffer.append(toString_List(k));
					exposedKeys.put(k, "");
				}
			}
		}

		return buffer.toString();
	}

	private StringBuilder toString_List(String strKey) {
		StringBuilder buffer = new StringBuilder();

		Entry entry;
		String key;

		// traverse the bag keys and produce the output
		Iterator iterator = map.entrySet().iterator();
		while (iterator.hasNext()) {
			entry = (Entry) iterator.next();
			key = (String) entry.getKey();

			if (key.startsWith(strKey) && key.indexOf('~') != -1
					&& key.indexOf('~') != key.lastIndexOf('~')) {

				String label = key.substring(0, key.indexOf('~')) + "["
						+ key.substring(key.lastIndexOf('~')) + "]";
				buffer.append(blankPad(label, 40, '.'));
				buffer.append((String) entry.getValue());
				buffer.append('\r');
				buffer.append('\n');
			}
		}
		return buffer;
	}

	private StringBuilder toString_Table(String strKey) {
		StringBuilder buffer = new StringBuilder();

		Entry entry;
		String key;

		// traverse the bag keys and produce the output
		Iterator iterator = map.entrySet().iterator();
		while (iterator.hasNext()) {
			entry = (Entry) iterator.next();
			key = (String) entry.getKey();

			if (key.startsWith(strKey) && key.indexOf('~') != -1
					&& key.indexOf('~') != key.lastIndexOf('~')) {

				String label = key.substring(0, key.indexOf('~')) + "["
						+ key.substring(key.indexOf('~') + 1) + "]";
				buffer.append(blankPad(label, 40, '.'));
				buffer.append((String) entry.getValue());
				buffer.append('\r');
				buffer.append('\n');
			}
		}

		return buffer;
	}

	private static String blankPad(String value, int length, char filler) {
		StringBuilder result = new StringBuilder();
		result.append(value);
		int counter = length - result.length();
		for (int i = 0; i < counter; i++) {
			result.append(filler);
		}
		return result.toString();
	}

	private static final int PAIR = 10;

	private static final int VECTOR = 20;

	private static final int MATRIX = 30;

	protected boolean isPair(String key) {
		return (0 == getDim(key));
	}

	protected boolean isVector(String key) {
		return (1 == getDim(key));
	}

	protected boolean isMatrix(String key) {
		return (2 == getDim(key));
	}

	protected int getType(String key) {
		if (isPair(key))
			return PAIR;
		else if (isVector(key))
			return VECTOR;
		else if (isMatrix(key))
			return MATRIX;
		else {
			IllegalArgumentException iae = new IllegalArgumentException("Type of key [" + key + "] is unknown");
			MkkLogger.log(MkkLevel.WARN, null, iae);
			throw iae;
		}
	}

	protected boolean isValidType(int type) {
		return (PAIR == type || VECTOR == type || MATRIX == type);
	}

	protected String getTypeName(int type) {
		if (!isValidType(type)) {
			IllegalArgumentException iae = new IllegalArgumentException("Type [" + type + "] is unknown");
			MkkLogger.log(MkkLevel.WARN, null, iae);
			throw iae;
		}
		if (PAIR == type) {
			return "pair";
		}
		else if (VECTOR == type) {
			return "vector";
		}
		else {
			return "matrix";
		}
	}

	/**
	 * Resolves key from hashed key. <b>For example; <b>PET_NAME~SULTAN -> PET_NAME
	 */
	protected String resolveKey(String hashedKey) {
		if (null == hashedKey) {
			NullPointerException npe = new NullPointerException("Parameter hashedKey cannot be null");
			MkkLogger.log(MkkLevel.WARN, null, npe);
			throw npe;
		}
		int offset = hashedKey.indexOf('~');
		if (-1 == offset)
			return hashedKey;
		else
			return hashedKey.substring(0, offset);
	}

	public boolean isSameKey(String hashedKey1, String hashedKey2) {
		if (null == hashedKey1 || null == hashedKey2) {
			NullPointerException npe = new NullPointerException("Parameters cannot be null");
			MkkLogger.log(MkkLevel.WARN, null, npe);
			throw npe;
		}
		String key1 = resolveKey(hashedKey1);
		String key2 = resolveKey(hashedKey2);
		return (key1.equals(key2));
	}

	public String getSafeValue(String hashedKey) {
		if (null == hashedKey) {
			NullPointerException npe = new NullPointerException("Parameter cannot be null");
			MkkLogger.log(MkkLevel.WARN, null, npe);
			throw npe;
		}
		return charToByte((String) map.get(hashedKey)).toString();
	}

	/**
	 * Returns <tt>""</tt> if value is <tt>NULL_STRING</tt>, returns value of <tt>getSafeValue ()</tt> otherwise.
	 */
	public String getVelocitySafeValue(String hashedKey) {
		String value = getSafeValue(hashedKey);
		if (value.indexOf("%25") > 0)
			value = value.replaceAll("%25", "%");
		return NULL_STRING.equals(value) ? "" : value;
	}

	/**
	 * Checks whether <tt>hashedKey</tt> is DIM or SIZE holder.
	 *
	 * @param hashedKey
	 * @return true if hashedKey is either <key>~DIM or <key>~SIZE
	 */
	public boolean isInternalKey(String hashedKey) {
		if (null == hashedKey) {
			NullPointerException npe = new NullPointerException("Parameter cannot be null");
			MkkLogger.log(MkkLevel.WARN, null, npe);
			throw npe;
		}

		return (-1 != hashedKey.indexOf('~')) // must have one '~'
				&& (hashedKey.indexOf('~') == hashedKey.lastIndexOf('~'));
	}

	
	public SP sanitize() {	
		try {
			String sanitizedData = Jsoup.clean(new StringBuilder("").append(this.expose()).toString(), Whitelist.basic());	
			return new SP().impose(sanitizedData.toCharArray());
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "SP data sanitization error: ", e);
		}
		return this;	
	}

	public String exposeAsXML() throws KSPException {
		return this.exposeAsXMLbyJibx();
	}
	
	private String exposeAsXMLbyJibx() throws KSPException {
		SPBean bean = exposeAsSPBeanJibx();

		bfact = getBindingFactory();
		String xml = null;
		try {
			IMarshallingContext mctx = bfact.createMarshallingContext();
			Writer writer = new StringWriter();
			mctx.marshalDocument(bean, BaseConstants.ENCODING_UTF8, null, writer);

			xml = writer.toString();
		}
		catch (Exception e) {
			throw (new KSPException(BaseErrorConstants.X001_errorCode,
					"XML Format Hatası: \n" + e.getMessage(), e));
		}

		return xml;
	}

	public SP imposeFromXML(InputStream is) throws KSPException {
		return imposeFromXMLbyJibx(is);
	}

	public SP imposeFromXML(String xml) throws KSPException, UnsupportedEncodingException {
		return imposeFromXMLbyJibx(new ByteArrayInputStream(xml.getBytes(BaseConstants.ENCODING_UTF8)));
	}

	/**
	 * Imposes xml which conforms to the xml schema located at <tt>SCHEMA_LOCATION</tt>
	 */
	private SP imposeFromXMLbyJibx(InputStream is) throws KSPException {
		// clear the bag
		clear();

		bfact = getBindingFactory();
		try {
			IUnmarshallingContext uctx = bfact.createUnmarshallingContext();
			Object obj = uctx.unmarshalDocument(is, BaseConstants.ENCODING_UTF8);
			SPBean spbean = (SPBean) obj;

			imposeFromSPBean(spbean);
		}
		catch (Exception e) {
			throw (new KSPException(BaseErrorConstants.X001_errorCode,
					"XML Format Hatası: \n" + e.getMessage(), e));
		}

		return this;
	}

	private static synchronized IBindingFactory getBindingFactory() throws KSPException {
		try {
			bfact = BindingDirectory.getFactory(SPBean.class);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, "Cannot get Jibx Binding Factory");
			throw new KSPException(BaseErrorConstants.XS003_errorCode,
					"Binding Hatası: \n" + e.getMessage(), e);
		}

		return bfact;
	}

	/**
	 * Fills given template with the data contained in SP. Template has special definitions and directives(VTL) meaningful to Velocity or FreeMarker framework.
	 */
	public String fillTemplate(String template, TemplateRendererType rendererType) throws KSPException {
		try {
			return fillTemplateCore(template, rendererType);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
			throw new KSPException(BaseErrorConstants.SP002_errorCode);
		}
	}

	public String fillTemplateCore(String template, TemplateRendererType rendererType) throws KSPException {
		try (StringWriter writer = new StringWriter()) {
			if (rendererType == TemplateRendererType.FREE_MARKER) {
				Template t = new Template("TEMPLATE_CODE", new StringReader(template), new Configuration(Configuration.VERSION_2_3_22));
				t.process(exposeAsVelocityMap(), writer);
				writer.flush();
				writer.close();
			}
			else if (rendererType == TemplateRendererType.XSLT) {
				Templates xsltTemplate = XmlUtil.createXSLTTemplate(template);
				Transformer transformer = xsltTemplate.newTransformer();
				transformer.transform(new StreamSource(new StringReader(exposeAsXML())), new StreamResult(writer));
				writer.flush();
				writer.close();
			}
			else {
				VelocityContext context = new VelocityContext();
				context.put("elements", exposeAsVelocityMap());
				Velocity.evaluate(context, writer, "VELOCITY_RENDER_ERROR", template);
			}

			return writer.getBuffer().toString();

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, "TEMPLATE_EXCEPTION", e);
			ExceptionHandler.throwException(e);
		}
		
		return "";
	}

	public String fillTemplate(NotificationSimpleTemplate template) throws KSPException {
		try (StringWriter writer = new StringWriter()) {
			if (template.getRendererType() == TemplateRendererType.FREE_MARKER) {
				Template t = template.getFreemarkerTemplate();
				t.process(exposeAsVelocityMap(), writer);
				writer.flush();
				writer.close();
			}
			else if (template.getRendererType() == TemplateRendererType.XSLT) {
				Templates xsltTemplate = template.getXSLTTemplate();
				Transformer transformer = xsltTemplate.newTransformer();
				transformer.transform(new StreamSource(new StringReader(exposeAsXML())), new StreamResult(writer));
				writer.flush();
				writer.close();
			}
			else {
				VelocityContext context = new VelocityContext();
				context.put("elements", exposeAsVelocityMap());
				Velocity.evaluate(context, writer, "VELOCITY_RENDER_ERROR", template.getTemplate());
			}

			return writer.getBuffer().toString();

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, "TEMPLATE_EXCEPTION: " + Tools.stackTraceToString(e));
			throw new KSPException(BaseErrorConstants.SP002_errorCode);
		}

	}

	/**
	 * Creates new <tt>HashMap</tt> and fills it by converting internal data suitable to Velocity.
	 * <p>
	 * When putting special characters such as <tt>null</tt>,<tt>'~'</tt>, and <tt>'%'</tt> into <tt>HashMap</tt>, representative characters are placed instead. For example <tt>""</tt> is placed for
	 * <tt>null</tt>.
	 * <p>
	 * Some replacements must be taken into account specifically while preparing Velocity templates. For example, since there is no <tt>null</tt> character, <tt>""</tt> character must be used for
	 * comparisions in <tt>#if #end</tt> statement.
	 */
	public ConcurrentHashMap<String, Object> exposeAsVelocityMap() {
		ConcurrentHashMap<String, Object> velocityMap = new ConcurrentHashMap<String, Object>();

		for (Iterator iterator = map.keySet().iterator(); iterator.hasNext();) {
			String hashedKey = (String) iterator.next();
			String key = resolveKey(hashedKey);
			if (isPair(key)) {
				String value = getVelocitySafeValue(hashedKey);
				velocityMap.put(key, value);
			}
			else { // VECTOR or MATRIX
				if (!isInternalKey(hashedKey)) {
					Row newRow = new Row(hashedKey);
					ConcurrentHashMap<String, ConcurrentHashMap<String, String>> existingTable = (ConcurrentHashMap<String, ConcurrentHashMap<String, String>>) velocityMap.get(key);
					if (null != existingTable) { // update existing table
						ConcurrentHashMap<String, String> existingRow = (ConcurrentHashMap<String, String>) existingTable.get(newRow.getRowName());
						if (null != existingRow) { // update existing row
							String value = getVelocitySafeValue(hashedKey);
							existingRow.put(newRow.getColName(), value);
							
						}
						else { // add the row
							existingTable.put(newRow.getRowName(), newRow.getRow());
						}
					}
					else { // create new table and add to the map
						ConcurrentHashMap<String, ConcurrentHashMap<String, String>> newTable = new ConcurrentHashMap<String, ConcurrentHashMap<String, String>>();
						newTable.put(newRow.getRowName(), newRow.getRow());
						velocityMap.put(key, newTable);
					}
				}
			}
		}

		return velocityMap;
	}

	protected Pair getPairJibx(String hashedKey) {
		String key = resolveKey(hashedKey);
		String value = getSafeValue(hashedKey);
		Pair pair = new Pair();
		pair.setName(key);

		if (NULL_STRING.equals(value))
			value = NULL_IN_XML;

		pair.setValueString(value);
		return pair;
	}

	protected Vector getVectorJibx(String outerHashedKey) {
		List values = new ArrayList();
		for (Iterator iterator = map.keySet().iterator(); iterator.hasNext();) {
			String innerHashedKey = (String) iterator.next();
			if (isSameKey(outerHashedKey, innerHashedKey) && !isInternalKey(innerHashedKey)) {
				Row row = new Row(innerHashedKey);
				Value value = new Value();
				value.setRow(new BigInteger(row.getRowName()));
				String rowValue = row.getValue();
				if (NULL_STRING.equals(rowValue))
					rowValue = NULL_IN_XML;
				value.setString(rowValue);
				values.add(value);
			}
		}

		String key = resolveKey(outerHashedKey);
		Vector vector = new Vector();
		vector.setSize(getSize(key) + "");
		vector.setName(key);
		vector.setValueList(values);
		return vector;
	}

	protected Matrix getMatrixJibx(String outerHashedKey) {
		List values = new ArrayList();
		for (Iterator iterator = map.keySet().iterator(); iterator.hasNext();) {
			String innerHashedKey = (String) iterator.next();
			if (isSameKey(outerHashedKey, innerHashedKey) && !isInternalKey(innerHashedKey)) {
				Row row = new Row(innerHashedKey);
				tr.com.mkk.ksp.common.message.spbean.v0001.SPBean.Keys.KeysInner.Matrix.Value value = new tr.com.mkk.ksp.common.message.spbean.v0001.SPBean.Keys.KeysInner.Matrix.Value();
				value.setRow(new BigInteger(row.getRowName()));
				value.setCol(row.getColName());
				String rowValue = row.getValue();
				if (NULL_STRING.equals(rowValue))
					rowValue = NULL_IN_XML;
				value.setString(rowValue);
				values.add(value);
			}
		}

		String key = resolveKey(outerHashedKey);
		Matrix matrix = new Matrix();
		matrix.setSize(getSize(key) + "");
		matrix.setName(key);
		matrix.setValueList(values);
		return matrix;
	}

	protected SPBean createEmptySPBeanJibx(String serviceName) {
		SPBean bean = new SPBean();
		if (!"".equals(serviceName))
			bean.setServiceName(serviceName);

		return bean;
	}

	protected SPBean exposeAsSPBeanJibx() throws KSPException {
		Keys keys = new Keys();
		KeysInner item = null;
		Pair pair = null;
		Vector vector = null;
		Matrix matrix = null;
		SPBean bean = null;
		try {
			Set processedKeys = new HashSet();
			for (Iterator iterator = map.keySet().iterator(); iterator
					.hasNext();) {
				String outerHashedKey = (String) iterator.next();
				String outerKey = resolveKey(outerHashedKey);
				if (processedKeys.add(outerKey)) {
					int type = getType(outerKey);
					item = new KeysInner();
					if (PAIR == type) {
						pair = getPairJibx(outerHashedKey);
						item.getPairList().add(pair);
					}
					else if (VECTOR == type) {
						vector = getVectorJibx(outerHashedKey);
						item.getVectorList().add(vector);
					}
					else {
						matrix = getMatrixJibx(outerHashedKey);
						item.getMatrixList().add(matrix);
					}

					keys.getKeyList().add(item);
				}
			}

			bean = createEmptySPBeanJibx(getServiceName());
			if (processedKeys.size() > 0)
				bean.setKeys(keys);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return bean;
	}

	public void imposeFromSPBean(SPBean bean) throws KSPException {
		try {
			if (bean.getServiceName() != null)
				setServiceName(bean.getServiceName());
			Keys keys = bean.getKeys();
			if (keys == null)
				return;
			Pair p = null;
			Vector v = null;
			for (Iterator iter = bean.getKeys().getKeyList().iterator(); iter
					.hasNext();) {
				KeysInner item = (KeysInner) iter.next();
				if (item.ifPairList()) {
					List pairs = item.getPairList();
					for (int i = 0; i < pairs.size(); i++) {
						p = (Pair) pairs.get(i);
						String name = p.getName();
						String value = p.getValueString();
						if (NULL_IN_XML.equals(value))
							value = "";
						put(name, value);
					}

				}
				else if (item.ifVectorList()) {
					List vectors = item.getVectorList();
					for (int i = 0; i < vectors.size(); i++) {
						v = (Vector) vectors.get(i);
						String name = v.getName();
						List values = v.getValueList();
						String row;
						String value;
						for (int j = 0; j < values.size(); j++) {
							Value valueObj = (Value) values.get(j);
							row = valueObj.getRow().toString();
							value = valueObj.getString();
							if (NULL_IN_XML.equals(value))
								value = "";
							put(name, Integer.parseInt(row), -1, value);
						}

					}
				}
				else if (item.ifMatrixList()) {
					List<Matrix> matrixes = item.getMatrixList();
					Matrix m = null;
					for (int i = 0; i < matrixes.size(); i++) {
						m = (Matrix) matrixes.get(i);
						String name = m.getName();
						List<tr.com.mkk.ksp.common.message.spbean.v0001.SPBean.Keys.KeysInner.Matrix.Value> values = matrixes
						        .get(i).getValueList();
						String row;
						String col;
						String value;
						for (int j = 0; j < values.size(); j++) {
							tr.com.mkk.ksp.common.message.spbean.v0001.SPBean.Keys.KeysInner.Matrix.Value valueObj = values.get(j);
							row = valueObj.getRow().toString();
							col = valueObj.getCol();
							value = valueObj.getString();
							if (NULL_IN_XML.equals(value))
								value = "";
							put(name, Integer.parseInt(row), col, value);
						}

					}
				}
				else {
					throw new KSPException(BaseErrorConstants.XS022_errorCode, "Unexpected XML form");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	class Row {
		String value, rowName, colName;

		Row(String hashedKey) {
			if (isInternalKey(hashedKey))
				throw new IllegalArgumentException("Could not create row. Hashed key [" + hashedKey + "] is incorrect");
			parseHashedKey(hashedKey);
		}

		void parseHashedKey(String hashedKey) {
			int rowStartIdx = hashedKey.indexOf('~') + 1;
			int rowEndIdx = hashedKey.indexOf('~', rowStartIdx);
			int colStartIdx = rowEndIdx + 1;

			this.value = getVelocitySafeValue(hashedKey);
			this.rowName = hashedKey.substring(rowStartIdx, rowEndIdx);
			this.colName = hashedKey.substring(colStartIdx);
		}

		public ConcurrentHashMap<String, String> getRow() {
			ConcurrentHashMap<String, String> row = new ConcurrentHashMap<String, String>();
			row.put(colName, value);
			return row;
		}

		String getValue() {
			return this.value;
		}

		String getRowName() {
			return this.rowName;
		}

		String getColName() {
			return this.colName;
		}
	}

	/**
	 * key icin deger varlığını ve degerin blank olmadığını kontrol eder
	 * 
	 * <pre>
	 * key icin value yok     = false
	 * key icin value null    = false
	 * key icin value ""      = false
	 * key icin value " "     = false
	 * key icin value "bob"   = true
	 * key icin value " bob " = true
	 * </pre>
	 *
	 * @param key
	 * @return <code>true</code> key icin value var ve blank değilse
	 */
	public boolean existsAndNotBlank(String key) throws KSPException {
		return this.existsKey(key)
				&& StringUtils.isNotBlank(this.get(key).toString());
	}

	public boolean existsAndNotBlank(String key, int row, String col) throws KSPException {
		return this.existsKey(key, row, col)
				&& StringUtils.isNotBlank(this.get(key, row, col).toString());
	}

	/**
	 * key icin deger varlığını ve degerin empty olmadığını kontrol eder
	 * 
	 * <pre>
	 * key icin value yok     = false
	 * key icin value null    = false
	 * key icin value ""      = false
	 * key icin value " "     = true
	 * key icin value "bob"   = true
	 * key icin value " bob " = true
	 * </pre>
	 *
	 * @param key
	 * @return <code>true</code> key icin value var ve empty değilse
	 */
	public boolean existsAndNotEmpty(String key) throws KSPException {
		return this.existsKey(key)
				&& StringUtils.isNotEmpty(this.get(key).toString());
	}

	/**
	 * key icin deger varlığını ve degerin empty olmadığını kontrol eder
	 * 
	 * <pre>
	 * key icin value yok     = false
	 * key icin value null    = false
	 * key icin value ""      = false
	 * key icin value " "     = true
	 * key icin value "bob"   = true
	 * key icin value " bob " = true
	 * </pre>
	 *
	 * @param key
	 * @return <code>true</code> key icin value var ve empty değilse
	 */
	public boolean existsAndNotEmpty(String key, int row, String col) throws KSPException {
		return this.existsKey(key, row, col)
				&& StringUtils.isNotEmpty(this.get(key, row, col).toString());
	}

	public boolean existAndEqualsX(String key, int row, String col, String equalsTo) throws KSPException {
		return this.existsKey(key, row, col) && this.getAsString(key, row, col).equals(equalsTo);
	}


	public SP convertXmlToSP(String xml) throws Exception {

		XMLInputFactory factory = XMLInputFactory.newInstance();
		XMLStreamReader xmlStReader = factory.createXMLStreamReader(new ByteArrayInputStream(xml.getBytes(BaseConstants.ENCODING_UTF8)), BaseConstants.ENCODING_UTF8);

		SP sp = (SP) createSPFromStream(xmlStReader);
		this.putAll(sp);

		if (StringUtils.isEmpty(this.getServiceName()))
			this.setServiceName(sp.getServiceName());

		return this;

	}

	@SuppressWarnings("unchecked")
	private Object createSPFromStream(XMLStreamReader xmlStReader) throws KSPException, XMLStreamException {

		SP sp = new SP();
		String key = "";
		String serviceNameSP = "";
		Object value = null;

		while (xmlStReader.hasNext()) {

			int event = xmlStReader.next();
			String rowId = null;

			if (event == XMLStreamConstants.START_ELEMENT) {

				if (key.equals("") && StringUtils.isEmpty(sp.getServiceName()) && xmlStReader.getLocalName().equals(SP.class.getSimpleName())) {
					serviceNameSP = xmlStReader.getAttributeValue(null, "serviceName"); // en üst sp servis name bilgisi içindir.
					sp.setServiceName(serviceNameSP);
				}

				if (xmlStReader.getLocalName().equals(SP.class.getSimpleName()) && !key.equals("")) {

					serviceNameSP = xmlStReader.getAttributeValue(null, "serviceName"); // alt sp servis name bilgisi içindir.
					value = createSPFromStream(xmlStReader);
					((SP) value).setServiceName(serviceNameSP);
					value = ((SP) value).convertSPToXml();
				}

				if (!xmlStReader.getLocalName().equals(SP.class.getSimpleName())) {
					key = xmlStReader.getLocalName();
					rowId = xmlStReader.getAttributeValue(null, "id");
				}

				if (rowId != null) {
					value = createSPFromStream(xmlStReader);
					ConcurrentHashMap<String, Object> map = (ConcurrentHashMap<String, Object>) ((SP) value).convertSPToHasMap();
					for (Entry<String, Object> subMap : map.entrySet()) {
						sp.put(key, Integer.parseInt(rowId), subMap.getKey(), subMap.getValue().toString().trim());
					}
					value = "";
				}
			}

			if (event == XMLStreamConstants.CDATA || event == XMLStreamConstants.CHARACTERS) {
				value = (value == null ? "" : value) + xmlStReader.getText();
			}

			if (event == XMLStreamConstants.END_ELEMENT) {
				if (key.equals(xmlStReader.getLocalName())) {
					sp.put(key.equals(MKS_SINGLE_COLUMN_KEY) ? "-1" : key, value != null ? value.toString().trim() : "");
					value = "";
				}
				else
					return sp;
			}
		}

		return sp;
	}

	public static String convertMapToXml(String root, Map<String, Object> map) {

		String rootEnd = root;
		String rootStart = root;
		if (root.contains("$")) { // table da her bir row bir hashmap
			rootStart = root.substring(0, root.indexOf("$")) + " id=\"" + root.substring(root.indexOf("$") + 1, root.length()) + "\"";
			rootEnd = root.substring(0, root.indexOf("$"));
		}

		if (root.contains("#")) { // sp ilk başlangıcı ve iç spler
			rootStart = root.substring(0, root.indexOf("#")) + " class=\"" + SP.class.getName() + "\"" + " serviceName=\"" + (map.containsKey("serviceName") ? map.get("serviceName") : "") + "\"";
			rootEnd = root.substring(0, root.indexOf("#"));
			map.remove("serviceName");
		}

		StringBuilder sb = new StringBuilder("<");
		sb.append(rootStart);
		sb.append(">");
		String text;
		for (Entry<String, Object> e : map.entrySet()) {

			if (e.getValue() instanceof Map)
				sb.append(convertMapToXml(e.getKey(), (Map<String, Object>) e.getValue()));
			else {
				sb.append("<");
				sb.append(e.getKey().equals("-1") ? MKS_SINGLE_COLUMN_KEY : e.getKey());
				sb.append(">");
				text = (e.getValue() != null && (e.getValue().toString().contains(SP.class.getName()) || e.getValue().toString().contains("remoteCall"))) ? e.getValue().toString()
						: ((e.getValue() != null) ? e.getValue().toString() : "");

				if (XmlUtil.hasXMLCharacter(text))
					sb.append(XmlUtil.convertCDATAxml(text));
				else
					sb.append(text);

				sb.append("</");
				sb.append(e.getKey().equals("-1") ? MKS_SINGLE_COLUMN_KEY : e.getKey());
				sb.append(">");
			}
		}

		sb.append("</");
		sb.append(rootEnd);
		sb.append(">");

		return sb.toString();
	}

	public Map<String, Object> convertSPToHasMap() throws KSPException {

		Map<String, Object> mapForSp = new ConcurrentHashMap<String, Object>();

		Entry entry = null;
		String key = "";
		String mapKey = "";
		String value = "";

		Iterator iterator = map.entrySet().iterator();
		while (iterator.hasNext()) {

			Map<String, Object> innerMap = new ConcurrentHashMap<String, Object>();
			entry = (Entry) iterator.next();
			key = (String) entry.getKey();
			value = entry.getValue() != null ? (String) entry.getValue() : "";

			if (key.contains("~") && !(key.contains("~DIM") || key.contains("~SIZE"))) {

				String tblName = key.substring(0, key.indexOf("~"));
				int tblKeyRow = Integer.parseInt(key.substring(key.indexOf("~") + 1, key.lastIndexOf("~")));
				mapKey = tblName + "$" + tblKeyRow;

				if (!mapForSp.containsKey(mapKey)) {

					innerMap = getRow(tblName, tblKeyRow);
					mapForSp.put(mapKey, innerMap);
				}
			}
			else if (!(value.startsWith("~")) && !(key.contains("~DIM") || key.contains("~SIZE"))) {
				mapForSp.put(key, value);
			}

			if (!innerMap.isEmpty())
				mapForSp.put(mapKey, innerMap);
		}

		return mapForSp;
	}

	public String convertSPToXml() {

		Map<String, Object> mapSp = null;
		try {
			mapSp = convertSPToHasMap();
			mapSp.put("serviceName", this.getServiceName());

			return convertMapToXml(SP.class.getSimpleName() + "#", mapSp);
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
		}
		return "";
	}
	
	public String convert2ServiceXml(String resultTagName, String nsPrefix) {
		return convert2ServiceXml(resultTagName, nsPrefix, false);
	}
	
	public String convert2ServiceXml(String resultTagName, String nsPrefix, boolean asFormatted) {
		String xmlContent = convert2ServiceXml(resultTagName, nsPrefix, map);
		if(asFormatted)
			return XmlUtil.formatXMLContent(xmlContent);
		else
			return xmlContent;
	}

	public SP putSP(String key, SP value) {
		put(key, value.convertSPToXml());
		return this;
	}

	public SP putSP(String key, int row, String col, SP value) {
		map.put(generateKey(key, row, col), value.convertSPToXml());

		if ((row + 1) > getSize(key)) {
			map.put(key + "~SIZE", String.valueOf(row + 1));
		}

		if (col.equals("-1")) {
			put(key + "~DIM", String.valueOf(1));
		}
		else {
			put(key + "~DIM", String.valueOf(2));
		}

		return this;
	}

	public SP clearXmlCharacterFromValue() throws KSPException {

		try {
			Entry entry = null;
			String value = "";
			String key = "";
			Iterator iterator = map.entrySet().iterator();

			while (iterator.hasNext()) {
				entry = (Entry) iterator.next();
				key = (String) entry.getKey();
				value = entry.getValue() != null ? (String) entry.getValue() : "";

				if (!value.contains(SP.class.getName()) && XmlUtil.hasXMLCharacter(value)) {
					map.put(key, XmlUtil.replaceForXML(value, " "));
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
		}
		return this;
	}

	public List<String> getKeyList() {
		List<String> keyList = new ArrayList<>(map.keySet());
		Collections.sort(keyList);

		return keyList;
	}
	
	public String exposeAsJson() {
		return new GsonBuilder().setPrettyPrinting().create().toJson(this.map);
	}
	
	public SP putTableCell(String tableKey, int rowNum, SP cellValue) {
		return putTableCell(tableKey, rowNum, "", cellValue);
	}
	
	public SP putTableCell(int rowNum, SP cellValue) {
		return putTableCell(IGNORED_LIST_TAG, rowNum, "", cellValue);
	}
	
	@SuppressWarnings("unchecked")
	public SP putTableCell(String tableKey, int rowNum, String columnName, Object cellValue) {
		List<Map<String, Object>> mapContent = (List<Map<String, Object>>) map.computeIfAbsent(tableKey, k -> new ArrayList<Map<String, Object>>());
		if (rowNum + 1 > mapContent.size())
			mapContent.add(rowNum, new HashMap<>());

		if (cellValue instanceof SP)
			mapContent.get(rowNum).putAll(((SP) cellValue).map);
		else
			mapContent.get(rowNum).put(columnName, cellValue);

		return this;
	}
	
	public int getListSize(String key) {
		Object listObj = map.get(key);
		if (listObj instanceof List<?>)
			return ((List<?>) listObj).size();

		return 0;
	}
	
	@SuppressWarnings("unchecked")
	private static String convert2ServiceXml(String tagName, String nsPrefix, Map<String, Object> map) {
		nsPrefix = (StringUtils.isNotEmpty(nsPrefix) && !nsPrefix.contains(XML_NS_PREFIX)) ? nsPrefix.concat(XML_NS_PREFIX) : nsPrefix;
		
		StringBuilder xmlBuilder = new StringBuilder();
		if(!IGNORED_LIST_TAG.equals(tagName))
			xmlBuilder.append(String.format(START_TAG_FORMAT, nsPrefix, tagName));

		for (Entry<String, Object> entry : map.entrySet()) {
			if (entry.getValue() instanceof Map)
				xmlBuilder.append(convert2ServiceXml(entry.getKey(), nsPrefix, (Map<String, Object>) entry.getValue()));
			else if (entry.getValue() instanceof List<?>) {
				for (Map<String, Object> innerMap : (List<Map<String, Object>>) entry.getValue())
					xmlBuilder.append(convert2ServiceXml(entry.getKey(), nsPrefix, innerMap));
			}
			else {
				xmlBuilder.append(String.format(START_TAG_FORMAT, nsPrefix, entry.getKey()));
				xmlBuilder.append(getServiceXmlValue(entry.getValue()));
				xmlBuilder.append(String.format(END_TAG_FORMAT, nsPrefix, entry.getKey()));
			}
		}

		if(!IGNORED_LIST_TAG.equals(tagName))
			xmlBuilder.append(String.format(END_TAG_FORMAT, nsPrefix, tagName));
		
		return xmlBuilder.toString();
	}
	
	/**
	 * TODO : Obje türlerine (Date, Bigdecimal...) göre ekstra işlemler yapılabilir 
	 * @param objVal
	 * @return
	 */
	private static String getServiceXmlValue(Object objVal) {
		String textValue = Tools.defaultEmptyIfNull(objVal);
		if (StringUtils.isNotBlank(textValue) && XmlUtil.hasXMLCharacter(textValue))
			textValue = XmlUtil.convertCDATAxml(textValue);
		
		return textValue;
	}
}