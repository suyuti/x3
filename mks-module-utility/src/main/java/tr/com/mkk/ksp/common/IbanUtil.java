package tr.com.mkk.ksp.common;

import java.math.BigInteger;
import java.util.HashMap;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.UtilityService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;

@Component(name = MksComponent.Common)
public final class IbanUtil {

	public static final String _TR = "TR";
	public static final String _97 = "97";

	private static HashMap<Character, String> conversionTable = new HashMap<Character, String>();

	public static HashMap<Character, String> getConversionTable() {
		if (!conversionTable.containsKey(Character.valueOf('A'))) {
			conversionTable.put(Character.valueOf('A'), "10");// A = 10
			conversionTable.put(Character.valueOf('B'), "11");// B = 11
			conversionTable.put(Character.valueOf('C'), "12");// C = 12
			conversionTable.put(Character.valueOf('D'), "13");// D = 13
			conversionTable.put(Character.valueOf('E'), "14");// E = 14
			conversionTable.put(Character.valueOf('F'), "15");// F = 15
			conversionTable.put(Character.valueOf('G'), "16");// G = 16
			conversionTable.put(Character.valueOf('H'), "17");// H = 17
			conversionTable.put(Character.valueOf('I'), "18");// I = 18
			conversionTable.put(Character.valueOf('J'), "19");// J = 19
			conversionTable.put(Character.valueOf('K'), "20");// K = 20
			conversionTable.put(Character.valueOf('L'), "21");// L = 21
			conversionTable.put(Character.valueOf('M'), "22");// M = 22
			conversionTable.put(Character.valueOf('N'), "23");// N = 23
			conversionTable.put(Character.valueOf('O'), "24");// O = 24
			conversionTable.put(Character.valueOf('P'), "25");// P = 25
			conversionTable.put(Character.valueOf('Q'), "26");// Q = 26
			conversionTable.put(Character.valueOf('R'), "27");// R = 27
			conversionTable.put(Character.valueOf('S'), "28");// S = 28
			conversionTable.put(Character.valueOf('T'), "29");// T = 29
			conversionTable.put(Character.valueOf('U'), "30");// U = 30
			conversionTable.put(Character.valueOf('V'), "31");// V = 31
			conversionTable.put(Character.valueOf('W'), "32");// W = 32
			conversionTable.put(Character.valueOf('X'), "33");// X = 33
			conversionTable.put(Character.valueOf('Y'), "34");// Y = 34
			conversionTable.put(Character.valueOf('Z'), "35");// Z = 35
		}
		return conversionTable;
	}

	public static boolean isValidIban(String iban) {

		/**
		 * Sadece TR ile baslayan ve 26 karakter olanlarda bu kontrol yapilir. Diger sekilde IBAN degil kabul edilip kontrol yapılmaz.
		 */
		if (iban == null || iban.length() != 26)
			return true;
		if (!iban.startsWith(IbanUtil._TR))
			return true;

		/**
		 * Karakter Sayısı Karakter Şekli Açıklama 2 Alfabetik Karakter (A-Z) Ülke Kodu 2 Sayısal Karakter (0-9) IBAN Kontrol Basamakları 5 Sayısal Karakter (0-9) Banka Kodu 1 Sayısal Karakter (0-9)
		 * Rezerv Alan 16 Sayısal/Alfabetik Karakter Hesap Numarası
		 * 
		 */
		if (!iban.substring(0, 2).matches("[A-Z]+"))
			return false;
		if (!iban.substring(2, 4).matches("[0-9]+"))
			return false;
		if (!iban.substring(4, 9).matches("[0-9]+"))
			return false;
		if (!iban.substring(9, 10).matches("[0-9]+"))
			return false;
		if (!iban.substring(10).matches("[A-Z0-9]+"))
			return false;

		String cnvStr = iban.substring(4) + iban.substring(0, 4);

		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < cnvStr.length(); i++) {
			sb.append(convertToNumber(cnvStr.charAt(i)));
		}

		/**
		 * biginteger'a cevir, try-catch gereksiz, cunku numeric olmayan degerler, A-Z arasi, numeric hale cevriliyor
		 */
		BigInteger bd = new BigInteger(sb.toString());

		/** mod_97'de 1'e esit olmali */
		return bd.mod(new BigInteger(_97)).intValue() == 1;
	}

	public static boolean isValidLei(String lei) {

		if (lei == null || lei.equals(""))
			return true;
		else if (lei.length() != 20)
			return false;

		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < lei.length(); i++) {
			sb.append(convertToNumber(lei.charAt(i)));
		}

		BigInteger bd;
		try {
			bd = new BigInteger(sb.toString());
		}
		catch (Exception e) {
			return false;
		}


		/** mod_97'de 1'e esit olmali */
		return bd.mod(new BigInteger(_97)).intValue() == 1;
	}

	private static String convertToNumber(char c) {

		if (!getConversionTable().containsKey(Character.valueOf(c)))
			return new StringBuilder().append(c).toString();
		return (String) getConversionTable().get(Character.valueOf(c));

	}

	/**
	 * <b>Servis adi: </b>COMMONS_IS_IBAN_VALID <br>
	 * <b>Amac: </b>IBAN gramer dogrulamasi yapar, boolean deger dondurur <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>IBAN <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>IS_VALID[boolean]</li>
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@UtilityService
	@MksService(serviceName = MksServiceEnum.COMMONS_IS_IBAN_VALID)
	public SP isValidIban(SP spIn) throws KSPException {

		String iban = spIn.existsKey("IBAN") ? spIn.getAsString("IBAN") : "";

		SP spout = new SP();
		spout.put("IS_VALID", isValidIban(iban));
		return spout;
	}

	/**
	 * <b>Servis adi: </b>COMMONS_VALIDATE_IBAN <br>
	 * <b>Amac: </b>IBAN gramer dogrulamasi yapar, hataliysa: IB01 hatasi atar. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>IBAN <br>
	 * <b>Output:</b>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@UtilityService
	@MksService(serviceName = MksServiceEnum.COMMONS_VALIDATE_IBAN)
	public SP validateIban(SP spIn) throws KSPException {

		String iban = spIn.existsKey("IBAN") ? spIn.getAsString("IBAN") : "";

		if (!isValidIban(iban))
			throw new KSPException(ErrorConstants.IB01_errorCode, "");

		return new SP();
	}

	/**
	 * <b>Servis adi: </b>COMMONS_VALIDATE_LEI <br>
	 * <b>Amac: </b>LEI gramer dogrulamasi yapar, hataliysa: LEI01 hatasi atar. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>LEI <br>
	 * <b>Output:</b>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@UtilityService
	@MksService(serviceName = MksServiceEnum.COMMONS_VALIDATE_LEI)
	public SP validateLei(SP spIn) throws KSPException {

		String lei = spIn.existsKey("LEI") ? spIn.getAsString("LEI") : "";

		if (!isValidLei(lei))
			throw new KSPException(ErrorConstants.IB02_errorCode, "");

		return new SP();
	}

}