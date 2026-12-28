package tr.com.mkk.ksp.common.generator;

/**
 * @author vdogan Girilen sayıya göre üç haneli unique bir referans oluşturur.
 *         14/03/2008 tarihli Yasak ve İrtifa projelerinde ortak
 *         kullanıldığından ortak modülüne alınmıştır.
 */
public class RefNoGenerator {

	private static String[] mod = { "0", "1", "2", "3", "4", "5", "6", "7", "8",
			"9", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L",
			"M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z" };

	public static String createRefNo(long refNo, String bRefNo) {

		int kalan = (int) (refNo - 35 * (refNo / 35));
		long bolum = refNo / 35;
		bRefNo = mod[kalan] + bRefNo;

		if (bolum > 35) {
			bRefNo = createRefNo(bolum, bRefNo);
		}
		else {
			bRefNo = mod[(int) bolum] + bRefNo;
		}
		return bRefNo;
	}
}
