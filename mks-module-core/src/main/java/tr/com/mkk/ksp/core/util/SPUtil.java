package tr.com.mkk.ksp.core.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.base.SPX;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * AURORA ve MKK Servis çağırma altyapısı ortak destek servisleri.
 * 
 * 
 */
public class SPUtil {
	/**
	 * SPUtil is a pure static class
	 *
	 */
	private SPUtil() {
	}

	/**
	 * CSBag içeriğini verilen SP içerisine kopyalar. Burada CSBag ve SP'nin expose ve impose formatları ortak olduğu için expose-impose ile bu işlem yapılır.
	 * 
	 * @param bag
	 * @param sp
	 * @throws KSPException
	 */
	public static void copyCSBagIntoSP(CSBag bag, SP sp) throws KSPException {

		char[] exposed = bag.expose();
		SP temp = new SP();
		temp.impose(exposed);

		ConcurrentHashMap<String, Object> tempMap = temp.getInternalHashMap();
		ConcurrentHashMap<String, Object> destMap = sp.getInternalHashMap();

		for (Object entries : tempMap.entrySet()) {
			Map.Entry entry = (Map.Entry) entries;
			destMap.put((String) entry.getKey(), entry.getValue());

		}
	}

	public static SP copyCSBagToSP(CSBag bag) throws KSPException {

		char[] exposed = bag.expose();
		SP temp = new SP();
		SP sp = new SP();
		temp.impose(exposed);

		ConcurrentHashMap<String, Object> tempMap = temp.getInternalHashMap();
		ConcurrentHashMap<String, Object> destMap = sp.getInternalHashMap();

		for (Object entries : tempMap.entrySet()) {
			Map.Entry entry = (Map.Entry) entries;
			destMap.put((String) entry.getKey(), entry.getValue());
		}

		return sp;
	}

	/**
	 * Verilen servis parametresinin içeriğinin CSBag'e atılmasını sağlar. Burada CSBag ve SP'nin expose ve impose formatları ortak olduğu için expose-impose ile bu işlem yapılır.
	 * 
	 * @param sp
	 * @return
	 */
	public static CSBag copySPIntoCSBag(SP sp) {
		char[] exposed = sp.expose();
		CSBag csBag = new CSBag();
		csBag.impose(exposed);
		return csBag;
	}

	/**
	 * CSbag'ten keys listesinde belirtilen alanlar SP'ye ayni keylerle aktarilir.
	 * 
	 * @param from
	 * @param to
	 * @param keys
	 * @return
	 * @throws KSPException
	 */
	public static SP copyValuesIntoSP(CSBag from, SP to, String[] keys) throws KSPException {
		try {
			for (int i = 0; i < keys.length; i++) {
				copyValueIntoSP(from, to, keys[i]);
			}
			return to;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	private static SP copyValueIntoSP(CSBag from, SP to, String key) throws CSException {
		String value = from.get(key).toString();
		return to.put(key, value);
	}

	/**
	 * CSbag'ten keys listesinde belirtilen ve CSBagde bulunan alanlar SP'ye ayni keylerle aktarilir.
	 * 
	 * @param from
	 * @param to
	 * @param keys
	 * @return
	 * @throws KSPException
	 */
	public static SP copyValuesForExistingKeysIntoSP(CSBag from, SP to, String[] keys) throws KSPException {
		try {
			for (int i = 0; i < keys.length; i++) {
				if (from.existsBagKey(keys[i])) {
					copyValueIntoSP(from, to, keys[i]);
				}
			}
			return to;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * (SP)from'dan keys listesinde belirtilen alanlar (SP)to'ya ayni keylerle aktarilir.
	 * 
	 * @param from
	 * @param to
	 * @param keys
	 * @return
	 * @throws KSPException
	 */
	public static SP copyValuesIntoSP(SP from, SP to, String[] keys) throws KSPException {
		for (int i = 0; i < keys.length; i++) {
			to.put(keys[i], from.get(keys[i]));
		}
		return to;
	}

	/**
	 * CSbag'in ilgili tablosununun ilgili satirindan columns listesinde belirtilen alanlar SP'ye ayni keylerle aktarilir.
	 * 
	 * @param from
	 * @param to
	 * @param keys
	 * @return
	 * @throws KSPException
	 */
	public static SP copyValuesIntoSP(CSBag from, SP to, String tableName,
			int row, String[] columns) throws KSPException {
		try {
			for (int i = 0; i < columns.length; i++) {
				String value = from.get(tableName, row, columns[i]).toString();
				to.put(columns[i], value);
			}
			return to;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * SP'nin ilgili tablosununun columns listesinde belirtilen alanları yeni SP'ye ayni keylerle aktarilir.
	 * 
	 * @param from
	 * @param to
	 * @param keys
	 * @return
	 * @throws KSPException
	 */
	public static SP copyTableValuesIntoSP(SP from, SP to, String tableName, String[] columns) throws KSPException {
		try {
			int size = from.getSize(tableName);

			for (int row = 0; row < size; row++)
				for (int i = 0; i < columns.length; i++) {
					if (from.existsKey(tableName, row, columns[i])) {
						String value = from.get(tableName, row, columns[i]).toString();
						to.put(tableName, row, columns[i], value);
					}
				}

			return to;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * bagde, key icin deger varlığını ve degerin blank olmadığını kontrol eder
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
	public static boolean existsInCSBagAndNotBlank(CSBag bag, String key) throws KSPException {
		try {
			return bag.existsBagKey(key) && StringUtils.isNotBlank(bag.get(key).toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	/**
	 * bagde, key icin deger varlığını ve degerin empty olmadığını kontrol eder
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
	public static boolean existsInCSBagAndNotEmpty(CSBag bag, String key) throws KSPException {
		try {
			return bag.existsBagKey(key) && StringUtils.isNotEmpty(bag.get(key).toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	public static boolean existsInSPAndNotBlank(SP sp, String key) throws KSPException {
		return sp.existsKey(key)
				&& StringUtils.isNotBlank(sp.get(key).toString());
	}

	public static SP convert2SP(SPX inSPX) throws KSPException {
		SP spOut = new SP();
		try {
			spOut.setServiceName(inSPX.getServiceName());

			// Header Parameters { MSG_CHANNEL, SENDER, SENDER_MEMBER, RECEIVER_MEMBER, SENDER_REFERENCE, TIMESTAMP }
			spOut.putAll(inSPX.getHeaderParameters());

			// Service Parameters
			spOut.putAll(inSPX.getServiceParameters());

			// List Parameters
			ConcurrentMap<String, List<Map<String, String>>> listParameters = inSPX.getListParameters();
			String listParamKey;
			int index;
			for (Entry<String, List<Map<String, String>>> listParameter : listParameters.entrySet()) {
				listParamKey = listParameter.getKey();
				index = 0;
				for (Map<String, String> parameter : listParameter.getValue()) {
					for (Entry<String, String> parameterDetail : parameter.entrySet()) {
						spOut.put(listParamKey, index, parameterDetail.getKey(), parameterDetail.getValue());
					}
					index++;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@SuppressWarnings("unchecked")
	public static SPX convert2SPX(SP inSP) throws KSPException {
		SPX spOut = new SPX();
		spOut.setServiceName(inSP.getServiceName());

		String listParamKey;
		List<String> keyList = inSP.getKeyList();
		ConcurrentHashMap<String, List<Map<String, String>>> listParameterMap = new ConcurrentHashMap<>();
		for (String spKey : keyList) {
			// Put service param
			if (!spKey.contains("~"))
				spOut.put(spKey, inSP.getAsString(spKey));
			// List service param
			else if (spKey.contains("~DIM")) {
				listParamKey = spKey.substring(0, spKey.indexOf("~DIM"));
				List<Map<String, String>> listParamContent = new ArrayList<>();
				for (int i = 0; i < inSP.getSize(listParamKey); i++)
					listParamContent.add(inSP.getRow(listParamKey, i));

				listParameterMap.put(listParamKey, listParamContent);
			}
		}

		// Set List service param
		spOut.setListParameters(listParameterMap);

		return spOut;
	}

	public static String getCSBagValueAsStringNotFound(CSBag bag, String key) throws CSException {
		if (bag.existsBagKey(key))
			return bag.get(key).toString();

		return "";
	}
	
}