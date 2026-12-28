package tr.com.mkk.ksp.common;

import java.math.BigDecimal;

public class Num2Word {
	private static Num2Word num2WordInstance;

	private Num2Word() {
	}

	public synchronized static Num2Word getInstance() {
		if (null == num2WordInstance)
			num2WordInstance = new Num2Word();
		return num2WordInstance;
	}

	private static final String[] majorNames = { "", " Bin", " Milyon", " Milyar", " Trilyon", " Katrilyon", " Kentilyon" };

	private static final String[] tensNames = { "", " On", " Yirmi", " Otuz", " Kırk", " Elli", " Altmış", " Yetmiş", " Seksen", " Doksan" };

	private static final String[] numNames = { "", " Bir", " İki", " Üç", " Dört", " Beş", " Altı", " Yedi", " Sekiz", " Dokuz" };

	private String convertLessThanOneThousand(long number) {
		String soFar;

		if (number % 100 < 10) {
			soFar = numNames[(int) number % 100];
			number /= 100;
		}
		else {
			soFar = numNames[(int) number % 10];
			number /= 10;

			soFar = tensNames[(int) number % 10] + soFar;
			number /= 10;
		}
		if (number == 0)
			return soFar;
		if (number == 1)
			return "Yüz" + soFar;
		return numNames[(int) number] + "Yüz" + soFar;
	}

	private String convert(long number) {
		/* special cases */
		if (number == 0) {
			return "Sıfır";
		}
		if (number == 1) {
			return "Bir";
		}

		String prefix = "";

		if (number < 0) {
			number = -number;
			prefix = "Negatif";
		}

		String soFar = "";
		int place = 0;

		do {
			long n = number % 1000;
			if (n != 0) {
				String s = convertLessThanOneThousand(n);
				if (n == 1 && place < 2)
					soFar = majorNames[place] + soFar;
				else
					soFar = s + majorNames[place] + soFar;
			}
			place++;
			number /= 1000;
		}
		while (number > 0);

		return (prefix + soFar).trim();
	}

	public String covertCurrency(BigDecimal currency) {
		return convert(Long.parseLong(currency.toString().substring(0, currency.toString().indexOf(".")))) + " TL " +
				convert(Long.parseLong(currency.toString().substring(currency.toString().indexOf(".") + 1))) + " Kuruş ";
	}

}
