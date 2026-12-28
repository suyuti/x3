package tr.com.mkk.ksp.common.base;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class SPValue {

	/**
	 * Gerçek servis parametresi değeri. Temel olarak Object formatındadır. İlgili toXXX fonksiyonu ile bu değer çeşitli veri tiplerinde alınıp kullanılabilmektedir.
	 */
	private Object value;

	/**
	 * Verilen String değer kullanılarak kendisini oluşturur.
	 * 
	 * @param value
	 */
	public SPValue(Object value) {
		this.value = value;
	}

	/**
	 * Değeri boolean olarak döner. 1, "true", "TRUE" değerleri true, diğer değerler false olarak kabul edilmektedir.
	 * 
	 * @return
	 * @throws KSPException
	 */
	public boolean toBoolean() throws KSPException {
		boolean temp = false;
		if (value instanceof Boolean) {
			temp = ((Boolean) value).booleanValue();
		}
		else if (value instanceof String) {
			temp = (value.toString().equals("1") || value.toString().equalsIgnoreCase("TRUE"));
		}
		return temp;
	}

	/**
	 * Değer BigDecimal olarak dönülür.
	 * 
	 * @return
	 * @throws KSPException
	 */
	public BigDecimal toBigDecimal() throws KSPException {
		if (value instanceof BigDecimal) {
			return (BigDecimal) value;
		}
		else if (StringUtils.isNotBlank(value.toString()) && value instanceof String) {
			return new BigDecimal(value.toString());
		}
		return BigDecimal.ZERO;
	}


	/**
	 * Değer BigDecimal olarak dönülür.
	 * 
	 * TR icin ondalik ayrac "," gelebiliyor, onu "." ile replace ediyoruz. (KAP tarafindan bu sekilde gelebiliyor)
	 * 
	 * @return
	 * @throws KSPException
	 */
	public BigDecimal toBigDecimalByTR() throws KSPException {
		if (StringUtils.isNotBlank(value.toString()) && value instanceof String) {
			try {
				value = value.toString().replace(",", ".");
				return new BigDecimal(value.toString());
			}
			catch (NumberFormatException e) {
				ExceptionHandler.throwException(e);
			}
		}
		return BigDecimal.ZERO;
	}

	/**
	 * Değer Integer olarak dönülür.
	 * 
	 * @return
	 * @throws KSPException
	 */
	public Integer toInteger() throws KSPException {
		Integer temp = 0;
		try {
			if (value instanceof Integer) {
				temp = ((Integer) value);
			}
			else if (value instanceof String && StringUtils.isNotBlank(value.toString())) {
				temp = Integer.parseInt(value.toString());
			}
		}
		catch (NumberFormatException e) {
			ExceptionHandler.throwException(e);
		}
		return temp;

	}

	/**
	 * Değer Long olarak dönülür.
	 * 
	 * @return
	 * @throws KSPException
	 */
	public Long toLong() throws KSPException {
		Long temp = 0L;
		try {
			if (value instanceof Long) {
				temp = ((Long) value);
			}
			else if (value instanceof String) {
				temp = Long.parseLong(value.toString());
			}
		}
		catch (NumberFormatException e) {
			ExceptionHandler.throwException(e);
		}
		return temp;
	}

	/**
	 * Değer expose edilmiş SP olarak kabul edilerek, impose ile yeni oluşturulan SP dönülür.
	 * 
	 * @return
	 */
	public SP toSP() {
		SP sp = new SP();
		sp.impose(value.toString().toCharArray());
		return sp;
	}

	/**
	 * Değer String olarak dönülür.
	 * 
	 * @return
	 */
	public String toString() {
		return value.toString();
	}
}
