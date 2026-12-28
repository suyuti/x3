package tr.com.mkk.ksp.account;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.internal.AddressUtil;
import tr.com.mkk.ksp.account.internal.InvestorUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.TempAccsInMbr;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.account.orm.TempInvWithoutAccount;
import tr.com.mkk.ksp.account.orm.TempInvestor;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.member.orm.Sector;
import tr.com.mkk.ksp.member.orm.SubSector;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Hesap ile kimlik eşleştirme, güncelleme ve iptal işlemleri yapılır.
 */
@Component(name = MksComponent.Account)
public class TH148 implements KSPConstants, ErrorConstants {
	final static int MAXADDRESSLENGTH = 100;

	/**
	 * Hesap-kimlik eşleştirme giriş geçerlilik kontrolu yapar.
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void newMatchingValidator(SP spin) throws KSPException {
	}

	/**
	 * Hesap-kimlik eşleştirme iptal geçerlilik kontrolu yapar.
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void deleteMatchingValidator(SP spin) throws KSPException {
	}

	/**
	 * Zorunlu alan ve uzunluklarının kontrolleri
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	public static void controlEmail(String email) throws KSPException {

		try {
			if (!email.equals("")) {
				Pattern p = Pattern.compile(EMAIL_REG_EX);
				Matcher m = p.matcher(email);
				if (!m.matches())
					throw new KSPException(ErrorConstants.F007_errorCode, "E-mail adresi normlara uygun olmalıdır");

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
	}

	public static SP validate(SP spin) throws KSPException {
		try {
			final int mernisNoLength = 11;
			final int postaKodTRLength = 5;
			final int postaKodYBLength = 10;
			final int maxTelLength = 15;
			final int adSoyadLength = 50;
			final int birthPlaceLength = 50;
			final int titleLength = 100;
			final int districtLength = 20;
			final int mahKoyLength = 50;
			final int wardLength = 50;
			final int webLength = 100;
			final int emailLength = 100;

			if ((spin.existsKey("ADI")    && AccountUtil.iscontainComma(spin.getAsString("ADI"))) ||
			    (spin.existsKey("SOYADI") && AccountUtil.iscontainComma(spin.getAsString("SOYADI"))) ||
			    (spin.existsKey("UNVANI") && AccountUtil.iscontainComma(spin.getAsString("UNVANI"))))
				throw new KSPException(ErrorConstants.TH050_errorCode, "Ad, Soyad ve Ünvan bilgilerinde Virgül olamaz. kontrolü sağlanmalıdır.");

			if (spin.existsKey("UNVANI") && spin.getAsString("UNVANI").length() > titleLength) {
				throw new KSPException(TM543_errorCode, "Unvan sahasinin uzunlugu max.100 karakter olmalidir.");
			}

			if ((spin.existsKey("UNVANI") && spin.getAsString("UNVANI").indexOf("&") > -1)
					|| (spin.existsKey("ADI") && spin.getAsString("ADI").indexOf("&") > -1) ||
					(spin.existsKey("SOYADI") && spin.getAsString("SOYADI").indexOf("&") > -1)) {
				throw new KSPException(TM559_errorCode, "Ad, soyad, unvan bilgisi & karekteri içermemelidir");
			}

			String domReal = spin.get("UYRUK").toString();
			if (!domReal.equals(UYRUK_YERLI) && !domReal.equals(UYRUK_YABANCI)) {
				throw new KSPException(TM93_errorCode, "Uyruğu Yerli veya Yabancı olmalıdır");
			}
			String real = spin.get("KIMLIK_TIPI").toString();
			if (!real.equals(KIMLIK_DIGER) && !real.equals(KIMLIK_FON) && !real.equals(KIMLIK_GERCEK) && !real.equals(KIMLIK_TUZEL)
					&& !real.equals(KIMLIK_YATORTK)) {
				throw new KSPException(TM94_errorCode, "Kimlik Tipi Gerçek, Tüzel, Fon,Yatırım ortaklığı veya diğer olmalıdır");
			}

			if (!real.equals(KIMLIK_GERCEK)) {
				String taxNo = spin.get("VERGI_KIMLIK_NO").toString();// Vergi
																		// No
				String title = spin.get("UNVANI").toString();
				if ((StringUtils.isNotBlank(taxNo)
						&& null != AccountUtil.getTempInvWoAcc(spin.getAsString("MEMBER_ID"), "", taxNo, "", new String[] {AccountConstants.OP_STAT_GR, AccountConstants.OP_STAT_ON})) ||
						(StringUtils.isNotBlank(title)
								&& null != AccountUtil.getTempInvWoAcc(spin.getAsString("MEMBER_ID"), "", "", title, new String[] {AccountConstants.OP_STAT_GR, AccountConstants.OP_STAT_ON}))) {
					throw new KSPException(TM974_errorCode,
							"Mesajın işlevi Giriş ise ve iletilen kimlik tipi tüzel, fon, yatırım ortaklığı, diğer ise ONAY BEKLEYEN KİMLİK(TEMP_INV) listesinde üye+unvan veya üye+vkn bilgisine ait GR durumunda aktif kayıt olmamalıdır.");
				}
			}

			String contactAdresType = spin.existsKey("ADRES_IRTIBAT_ADRES_TURU") ? spin.get("ADRES_IRTIBAT_ADRES_TURU").toString() : "";
			String adres1 = spin.get("ADRES_IRTIBAT_ADRES1").toString();

			if (!contactAdresType.equals(ADRES_TURU_ADNKS) && adres1.equals(""))
				throw new KSPException(TH979_errorCode, "Adres Türü ADNK değilse, Adres1 alanı zorunludur.");

			if (!contactAdresType.equals(ADRES_TURU_ADNKS) && real.equals(KIMLIK_GERCEK) && domReal.equals(UYRUK_YERLI))
				throw new KSPException(TH980_errorCode, "Kimlik Tipi Yerli Gerçek ise Adres Türü bilgisi ADNKS olmalıdır.");

			if (contactAdresType.equals(ADRES_TURU_ADNKS) && (spin.existsAndNotBlank("ADRES_IRTIBAT_ADRES1") ||
					spin.existsAndNotBlank("ADRES_IRTIBAT_ADRES2") ||
					spin.existsAndNotBlank("ADRES_IRTIBAT_ADRES3") ||
					spin.existsAndNotBlank("ADRES_IRTIBAT_IL") ||
					spin.existsAndNotBlank("ADRES_IRTIBAT_ILCE") ||
					spin.existsAndNotBlank("ADRES_IRTIBAT_SEMT") ||
					spin.existsAndNotBlank("ADRES_IRTIBAT_MAHALLE") ||
					spin.existsAndNotBlank("ADRES_IRTIBAT_POSTA_KODU")))
				throw new KSPException(ErrorConstants.TH978_errorCode,
						"Adres Türü ADNKS girildiyse, Ülke, Adres1, Adres2, Adres3, İl, İlçe, Semt, Mahalle/Köy ve Posta Kodu alanlarına bilgi girişi yapılamaz.");

			if ((!(real.equals(KIMLIK_DIGER) || (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL)))
					&& !(spin.get("MUKELLEF_TURU").toString().equals(TAM_MUKELLEF) || spin.get("MUKELLEF_TURU").toString().equals(DAR_MUKELLEF))))
				throw new KSPException(TM95_errorCode, "Kimlik tipi diğer değil ise Mükellef Türü Dar Mükellef veya Tam Mükellef olmalıdır");

			if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) {
				if (spin.get("ADI").toString().equals("")) {
					throw new KSPException(TM300_errorCode, "Yerli gerçek yatırımcı için 'Ad' bilgisi zorunludur.");
				}
				if (spin.get("SOYADI").toString().equals("")) {
					throw new KSPException(TM301_errorCode, "Yerli gerçek yatırımcı için 'Soyad' bilgisi zorunludur.");
				}
				String mernisNo = spin.get("TC_KIMLIK_NO").toString();
				if (mernisNo.equals("")) {
					throw new KSPException(TM298_errorCode, "Yerli gerçek yatırımcı için 'Tc Kimlik No' billgisi zorunludur.");
				}
				else if (mernisNo.length() != mernisNoLength) {
					throw new KSPException(TM299_errorCode, "'TC Kimlik No' alanın uzunluğu 11 olmalıdır.");
				}
				else if (mernisNo.startsWith("0")) {
					throw new KSPException(TM649_errorCode, "Yabancı Kimlik/T.C Kimlik No alanına girilen ilk değer '0' olamaz.");
				}
				if (spin.get("DOGUM_TARIHI").toString().equals("")) {
					throw new KSPException(TM302_errorCode, "Yerli gerçek yatırımcı için 'Dogum Tarihi' bilgisi zorunludur.");
				}
				if (null != AccountUtil.getTempInvWoAcc(spin.getAsString("MEMBER_ID"), mernisNo, "", "", new String[] {AccountConstants.OP_STAT_GR, AccountConstants.OP_STAT_ON})) {
					throw new KSPException(TM973_errorCode,
							"Mesajın işlevi Giriş ise ve iletilen kimlik yerli gerçek ise ONAY BEKLEYEN KİMLİK(TEMP_INV) listesinde üye ve tckn bilgisine ait GR durumunda aktif kayıt olmamalıdır. ");
				}
			}
			else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL)) {
				if (spin.get("UNVANI").toString().equals("")) {
					throw new KSPException(TM303_errorCode, "'Ünvan' bilgisi zorunludur.");
				}

				if (spin.get("VERGI_DAIRESI").toString().equals("")) {
					throw new KSPException(TM305_errorCode, "Yerli tüzel yatırımcı için 'Vergi Dairesi' bilgisi zorunludur.");
				}
				String taxNo = spin.get("VERGI_KIMLIK_NO").toString();// Vergi
																		// No
				if (taxNo.equals("")) {
					throw new KSPException(TM296_errorCode, "Yerli tüzel yatırımcı için 'Vergi No' bilgisi zorunludur.");
				}
				else if (!InvestorUtil.checkTaxNo(taxNo)) {
					throw new KSPException(TM297_errorCode, "'Vergi No' alanın uzunluğu 10 olmalıdır.");
				}
				if (contactAdresType.equals(ADRES_TURU_ADNKS))
					throw new KSPException(TH977_errorCode, "Sadece Yerli Gerçek kimlik tipindeki yatırımcılar için Adres Türü bilgisi ADNK girilebilir.");

			}
			else if (real.equals(KIMLIK_YATORTK)) {
				if (!domReal.equals(UYRUK_YERLI)) {
					throw new KSPException(TM435_errorCode, "Kimlik tipi yatırım ortaklığı ise, uyrugu yerli olmalıdır.");
				}
				if (spin.get("UNVANI").toString().equals("")) {
					throw new KSPException(TM303_errorCode, "'Ünvan' bilgisi zorunludur.");
				}

				if (spin.get("VERGI_DAIRESI").toString().equals("")) {
					throw new KSPException(TM305_errorCode, "Yerli tüzel yatırımcı için 'Vergi Dairesi' bilgisi zorunludur.");
				}
				String taxNo = spin.get("VERGI_KIMLIK_NO").toString();// Vergi
																		// No
				if (taxNo.equals("")) {
					throw new KSPException(TM296_errorCode, "Yerli tüzel yatırımcı için 'Vergi No' bilgisi zorunludur.");
				}
				else if (!InvestorUtil.checkTaxNo(taxNo)) {
					throw new KSPException(TM297_errorCode, "'Vergi No' alanın uzunluğu 10 olmalıdır.");
				}
				if (contactAdresType.equals(ADRES_TURU_ADNKS))
					throw new KSPException(TH977_errorCode, "Sadece Yerli Gerçek kimlik tipindeki yatırımcılar için Adres Türü bilgisi ADNK girilebilir.");

			}
			else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_FON)) {
				if (spin.get("UNVANI").toString().equals("")) {
					throw new KSPException(TM303_errorCode, "Yerli fon için 'Ünvan' bilgisi zorunludur.");
				}
				if (spin.get("VERGI_DAIRESI").toString().equals("")) {
					throw new KSPException(TM305_errorCode, "Yerli fon için 'Vergi Dairesi' bilgisi zorunludur.");
				}
				String taxNo = spin.get("VERGI_KIMLIK_NO").toString();// Vergi
																		// No
				if (taxNo.equals("") && spin.get("MUKELLEF_TURU").toString().equals(TAM_MUKELLEF)) {
					throw new KSPException(TM296_errorCode, "Yerli fon için 'Vergi No' bilgisi zorunludur.");
				}
				else if (!taxNo.equals("") && !InvestorUtil.checkTaxNo(taxNo)) {
					throw new KSPException(TM297_errorCode, "'Vergi No' alanın uzunluğu 10 olmalıdır.");
				}
				if (contactAdresType.equals(ADRES_TURU_ADNKS))
					throw new KSPException(TH977_errorCode, "Sadece Yerli Gerçek kimlik tipindeki yatırımcılar için Adres Türü bilgisi ADNK girilebilir.");

			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK)) {

				boolean vergiNoSelected = spin.get("RD_VERGI_NO_SELECTED").toBoolean();
				boolean yabanciKimlikNoSelected = spin.get("RD_YABANCI_KMLK_NO_SELECTED").toBoolean();

				boolean maviKartSelected = spin.existsKey("MK_FLAG") ? spin.get("MK_FLAG").toBoolean() : false;

				if (vergiNoSelected && yabanciKimlikNoSelected)
					throw new KSPException(TH508_errorCode, "Yabancı Kimlik no/Vergi No bilgilerinden yalnızca biri girilmelidir.");

				if (spin.get("ADI").toString().equals("")) {
					throw new KSPException(TM300_errorCode, "Yabancı gerçek yatırımcı için 'Ad' bilgisi zorunludur.");
				}
				if (spin.get("SOYADI").toString().equals("")) {
					throw new KSPException(TM301_errorCode, "Yabancı gerçek yatırımcı için 'Soyad' bilgisi zorunludur.");
				}

				if (vergiNoSelected) {
					if (spin.get("KIMLIK_SERI_NO").toString().equals("")) {
						throw new KSPException(TM819_errorCode, "Yabancı Gerçek yatırımcı için 'Kimlik Seri No' bilgisi zorunludur.");
					}

					if (spin.get("BABA_ADI").toString().equals("")) {
						throw new KSPException(TM306_errorCode, "Yabancı gerçek yatırımcı için 'Baba Adı' billgisi zorunludur.");
					}

					if (spin.get("ANNE_ADI").toString().equals("")) {
						throw new KSPException(TM307_errorCode, "Yabancı gerçek yatırımcı için 'Anne Adı' bilgisi zorunludur.");
					}

					if (spin.getAsString("BABA_ADI").length() > adSoyadLength) {
						throw new KSPException(TM468_errorCode, "Ad uzunlugu 50 karakterden fazla olmamalidir.");
					}

					if (spin.getAsString("ANNE_ADI").length() > adSoyadLength) {
						throw new KSPException(TM468_errorCode, "Ad uzunlugu 50 karakterden fazla olmamalidir.");
					}

					if (spin.get("ULKE").toString().equals("")) {
						throw new KSPException(TM308_errorCode, "Yabancı gerçek yatırımcı için 'Ülke' bilgisi zorunludur.");
					}

					if (spin.get("DOGUM_YERI").toString().equals("")) {
						throw new KSPException(TM309_errorCode, "Yabancı gerçek yatırımcı için 'Doğum Yeri' billgisi zorunludur.");
					}

					if (spin.getAsString("DOGUM_YERI").length() > birthPlaceLength) {
						throw new KSPException(TM32_errorCode, "Yabancı gerçek yatırımcı için 'Doğum Yeri' billgisi zorunludur.");
					}

					if (spin.get("DOGUM_TARIHI").toString().equals("")) {
						throw new KSPException(TM302_errorCode, "Yabancı gerçek yatırımcı için 'Doğum Tarihi' bilgisi zorunludur.");
					}

					if (spin.get("CINSIYETI").toString().equals("")) {
						throw new KSPException(TM310_errorCode, "Yabancı gerçek yatırımcı için 'Cinsiyet' bilgisi zorunludur.");
					}
				}

				String taxPayerType = spin.get("MUKELLEF_TURU").toString();
				if (taxPayerType.equals(TAM_MUKELLEF)) {
					if (!spin.existsAndNotEmpty("KIMLIK_SERI_NO") && !spin.existsAndNotEmpty("YABANCI_KIMLIK_NO"))
						throw new KSPException(TH500_errorCode,
						        "Yabancı Gerçek yatırımcı tam mükellef girilmişse Kimlik Seri No veya Yabancı Kimlik No bilgilerinden biri zorunludur.");
				}

				String taxNo = spin.existsKey("VERGI_KIMLIK_NO") ? spin.getAsString("VERGI_KIMLIK_NO") : "";
				if (StringUtils.isNotEmpty(taxNo) && !(InvestorUtil.checkTaxNo(taxNo) || taxNo.length() == 0) && !spin.existsAndNotEmpty("YABANCI_KIMLIK_NO")) {
					throw new KSPException(TM297_errorCode, "'Vergi No' alanın uzunluğu 10 olmalıdır.");
				}
				if (yabanciKimlikNoSelected) {
					if (!spin.existsAndNotEmpty("ADI"))
						throw new KSPException(TH502_errorCode,
								"Yabancı Gerçek yatırımcı tam mükellef girilmişse Vergi No veya Yabancı Kimlik No bilgilerinden biri zorunludur.");

					if (!spin.existsAndNotEmpty("SOYADI"))
						throw new KSPException(TH503_errorCode,
								"Yabancı Gerçek yatırımcı tam mükellef girilmişse Vergi No veya Yabancı Kimlik No bilgilerinden biri zorunludur.");

					if (!spin.existsAndNotEmpty("DOGUM_TARIHI"))
						throw new KSPException(TH505_errorCode,
								"Yabancı Gerçek yatırımcı için Yabancı Kimlik No girilmişse 'Dogum Tarihi' bilgisi zorunludur.");

					if (spin.getAsString("YABANCI_KIMLIK_NO").length() != 11)
						throw new KSPException(TH504_errorCode,
								"Yabancı Gerçek yatırımcı için Yabancı Kimlik No girilmişse 'Yabancı Kimlik No' alanın uzunluğu 11 olmalıdır..");

					if (spin.getAsString("YABANCI_KIMLIK_NO").startsWith("0"))
						throw new KSPException(TM649_errorCode, "Yabancı Kimlik/T.C Kimlik No alanına girilen ilk değer '0' olamaz.");

					if (maviKartSelected) {
						if (StringUtils.isEmpty(spin.getAsString("YABANCI_KIMLIK_NO")))
							throw new KSPException(TH204_errorCode, "Mavi kart işaretlendi ise YKN bilgisi girilmelidir.");
					}
				}
				if (yabanciKimlikNoSelected) {
					String ykn = spin.getAsString("YABANCI_KIMLIK_NO");
					if (null != AccountUtil.getTempInvWoAcc(spin.getAsString("MEMBER_ID"), ykn, "", "", new String[] {AccountConstants.OP_STAT_GR, AccountConstants.OP_STAT_ON})) {
						throw new KSPException(TM975_errorCode,
								"Mesajın işlevi Giriş ise ve iletilen kimlik yabancı gerçek ise ONAY BEKLEYEN KİMLİK(TEMP_INV) listesinde üye+ ykn veya üye+vkn veya üye+ad,soyad,kimlik seri no bilgisine ait GR durumunda aktif kayıt olmamalıdır.");
					}
				}
				else if (vergiNoSelected) {
					String vkn = spin.get("VERGI_KIMLIK_NO").toString();
					if (null != AccountUtil.getTempInvWoAcc(spin.getAsString("MEMBER_ID"), "", vkn, "", new String[] {AccountConstants.OP_STAT_GR, AccountConstants.OP_STAT_ON})) {
						throw new KSPException(TM975_errorCode,
								"Mesajın işlevi Giriş ise ve iletilen kimlik yabancı gerçek ise ONAY BEKLEYEN KİMLİK(TEMP_INV) listesinde üye+ ykn veya üye+vkn veya üye+ad,soyad,kimlik seri no bilgisine ait GR durumunda aktif kayıt olmamalıdır.");
					}
					if (!spin.existsAndNotEmpty("ADI") ||
							!spin.existsAndNotEmpty("SOYADI") ||
							!spin.existsAndNotEmpty("DOGUM_TARIHI") ||
							!spin.existsAndNotEmpty("DOGUM_YERI") ||
							!spin.existsAndNotEmpty("KIMLIK_SERI_NO") ||
							!spin.existsAndNotEmpty("BABA_ADI") ||
							!spin.existsAndNotEmpty("ANNE_ADI") ||
							!spin.existsAndNotEmpty("ULKE") ||
							!spin.existsAndNotEmpty("CINSIYETI"))
						throw new KSPException(TH506_errorCode,
								"Yabancı Gerçek yatırımcı dar mükellef girilmişken Vergi No ve Yabancı Kimlik No boş ise Ad+Soyad+Doğum tarihi+Doğum Yeri+Kimlik Seri No+Baba Adı+Anne adı+Ülke+Cinsiyet bilgileri girilmelidir");
					Investor inv = AccountUtil.getInvYabanciGercek(spin.get("ADI").toString(), spin.get("SOYADI").toString(),
							spin.getAsString("DOGUM_TARIHI"), spin.getAsString("DOGUM_YERI"), spin.getAsString("ANNE_ADI"),
							spin.getAsString("BABA_ADI"), spin.getAsString("ULKE"));
					if (null != inv)
						throw new KSPException(TH335_errorCode, "Yatırımcı tablosunda kayıt olmamalıdır.",
								new String[] { Integer.toString(inv.getRegistryNo()) });

				}
				else {
					if (null != AccountUtil.getTempInvWoAccYabanciGercek(spin.getAsString("MEMBER_ID"), spin.get("ADI").toString(),
							spin.get("SOYADI").toString(), spin.get("KIMLIK_SERI_NO").toString(), new String[] {AccountConstants.OP_STAT_GR, AccountConstants.OP_STAT_ON})) {
						throw new KSPException(TM975_errorCode,
								"Mesajın işlevi Giriş ise ve iletilen kimlik yabancı gerçek ise ONAY BEKLEYEN KİMLİK(TEMP_INV) listesinde üye+ ykn veya üye+vkn veya üye+ad,soyad,kimlik seri no bilgisine ait GR durumunda aktif kayıt olmamalıdır.");
					}
					if (!spin.existsAndNotEmpty("ADI") ||
							!spin.existsAndNotEmpty("SOYADI") ||
							!spin.existsAndNotEmpty("DOGUM_TARIHI") ||
							!spin.existsAndNotEmpty("DOGUM_YERI") ||
							!spin.existsAndNotEmpty("KIMLIK_SERI_NO") ||
							!spin.existsAndNotEmpty("BABA_ADI") ||
							!spin.existsAndNotEmpty("ANNE_ADI") ||
							!spin.existsAndNotEmpty("ULKE") ||
							!spin.existsAndNotEmpty("CINSIYETI"))
						throw new KSPException(TH506_errorCode,
								"Yabancı Gerçek yatırımcı dar mükellef girilmişken Vergi No ve Yabancı Kimlik No boş ise Ad+Soyad+Doğum tarihi+Doğum Yeri+Kimlik Seri No+Baba Adı+Anne adı+Ülke+Cinsiyet bilgileri girilmelidir");

					Investor inv = AccountUtil.getInvYabanciGercek(spin.get("ADI").toString(), spin.get("SOYADI").toString(),
							spin.getAsString("DOGUM_TARIHI"), spin.getAsString("DOGUM_YERI"), spin.getAsString("ANNE_ADI"),
							spin.getAsString("BABA_ADI"), spin.getAsString("ULKE"));
					if (null != inv)
						throw new KSPException(TH335_errorCode, "Yatırımcı tablosunda kayıt olmamalıdır.",
								new String[] { Integer.toString(inv.getRegistryNo()) });
				}
				if (contactAdresType.equals(ADRES_TURU_ADNKS))
					throw new KSPException(TH977_errorCode, "Sadece Yerli Gerçek kimlik tipindeki yatırımcılar için Adres Türü bilgisi ADNK girilebilir.");

			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_TUZEL)) {
				if (spin.get("UNVANI").toString().equals("")) {
					throw new KSPException(TM303_errorCode, "Yabancı tüzel yatırımcı için 'Ünvan' bilgisi zorunludur.");
				}
				String taxNo = spin.get("VERGI_KIMLIK_NO").toString();
				if (!taxNo.equals("") && spin.get("VERGI_DAIRESI").toString().equals("")) {
					throw new KSPException(TM305_errorCode, "Yabancı tüzel için vergi no girildiyse 'Vergi Dairesi' bilgisi zorunludur.");
				}
				if (!taxNo.equals("") && !InvestorUtil.checkTaxNo(taxNo)) {
					throw new KSPException(TM297_errorCode, "'Vergi No' alanın uzunluğu 10 olmalıdır.");
				}

				if (spin.get("ULKE").toString().equals("")) {
					throw new KSPException(TM308_errorCode, "Yabancı gerçek yatırımcı için 'Ülke' bilgisi zorunludur.");
				}
				if (contactAdresType.equals(ADRES_TURU_ADNKS))
					throw new KSPException(TH977_errorCode, "Sadece Yerli Gerçek kimlik tipindeki yatırımcılar için Adres Türü bilgisi ADNK girilebilir.");

			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_FON)) {
				if (spin.get("UNVANI").toString().equals("")) {
					throw new KSPException(TM303_errorCode, "Yabancı fon için 'Ünvan' bilgisi zorunludur.");
				}

				String taxNo = spin.get("VERGI_KIMLIK_NO").toString();

				if (!taxNo.equals("") && spin.get("VERGI_DAIRESI").toString().equals("")) {
					throw new KSPException(TM305_errorCode, "Yabancı fon için 'Vergi Dairesi' bilgisi zorunludur.");
				}
				if (!taxNo.equals("") && !InvestorUtil.checkTaxNo(taxNo)) {
					throw new KSPException(TM297_errorCode, "'Vergi No' alanın uzunluğu 10 olmalıdır.");
				}
				if (spin.get("ULKE").toString().equals("")) {
					throw new KSPException(TM308_errorCode, "Yabancı gerçek yatırımcı için 'Ülke' bilgisi zorunludur.");
				}

				if (contactAdresType.equals(ADRES_TURU_ADNKS))
					throw new KSPException(TH977_errorCode, "Sadece Yerli Gerçek kimlik tipindeki yatırımcılar için Adres Türü bilgisi ADNK girilebilir.");
			}
			else if (real.equals(KIMLIK_DIGER)) {
				if (spin.get("UNVANI").toString().equals("")) {
					throw new KSPException(TM303_errorCode, "Diğer yatırımcı için 'Ünvan' bilgisi zorunludur.");
				}
				String taxNo = spin.get("VERGI_KIMLIK_NO").toString();
				if (!taxNo.equals("") && !InvestorUtil.checkTaxNo(taxNo)) {
					throw new KSPException(TM297_errorCode, "'Vergi No' alanın uzunluğu 10 olmalıdır.");
				}

				if (spin.get("MUKELLEF_TURU").toString().equals(TAM_MUKELLEF)) {
					if (!domReal.equals(UYRUK_YABANCI) && taxNo.equals("")) {
						throw new KSPException(TM296_errorCode, "'Vergi No' bilgisi zorunludur.");
					}
				}
				if (!taxNo.equals("")) {
					if (spin.get("VERGI_DAIRESI").toString().equals("")) {
						throw new KSPException(TM305_errorCode, "'Vergi Dairesi' bilgisi zorunludur.");
					}
				}
				if (domReal.equals(UYRUK_YABANCI))
					if (spin.get("ULKE").toString().equals("")) {
						throw new KSPException(TM308_errorCode, "Yabancı gerçek yatırımcı için 'Ülke' bilgisi zorunludur.");
					}
				if (contactAdresType.equals(ADRES_TURU_ADNKS))
					throw new KSPException(TH977_errorCode, "Sadece Yerli Gerçek kimlik tipindeki yatırımcılar için Adres Türü bilgisi ADNK girilebilir.");

			}

			String semt = "";
			String il = "";
			String ilce = "";
			String yabanciIl = "";
			String email = "";
			String cepTel = "";
			String postaKodu = "";
			String ward = spin.existsKey("ADRES_IRTIBAT_YABANCI_BOLGE") ? spin.getAsString("ADRES_IRTIBAT_YABANCI_BOLGE") : "";
			if (ward.length() > wardLength)
				throw new KSPException(TM42_errorCode, "Adresteki yabancı bölge sahası uzunluğu max.50 karakter olabilir.");
			String mahKoy = spin.existsKey("ADRES_IRTIBAT_MAHALLE") ? spin.getAsString("ADRES_IRTIBAT_MAHALLE") : "";
			if (mahKoy.length() > mahKoyLength)
				throw new KSPException(TM40_errorCode, "Adresteki mahalle sahası uzunluğu max.50 karakter olabilir.");
			// csv formatında sadece irtibat adresi geliyor.
			if (contactAdresType.equals("")) {
				throw new KSPException(TM313_errorCode, "Adres türü bilgisi zorunludur.");
			}

			if (!contactAdresType.equals(ADRES_TURU_IS) && !contactAdresType.equals(ADRES_TURU_EV) && !contactAdresType.equals(ADRES_TURU_DIGER) && !contactAdresType.equals(ADRES_TURU_ADNKS))
				throw new KSPException(TM434_errorCode, "İrtibat adresindeki Adres türü alanı E, I, D değerlerini alabilir.");

			if (!contactAdresType.equals("")) {
				
				String contactCountry = spin.existsKey("ADRES_IRTIBAT_ULKE") ? spin.getAsString("ADRES_IRTIBAT_ULKE") : "";

				if (contactCountry.equals("") && !contactAdresType.equals(ADRES_TURU_ADNKS)) {
					throw new KSPException(TM314_errorCode, "İrtibat adresindeki 'Ülke' bilgisi zorunludur.");
				}
				if (!contactAdresType.equals(ADRES_TURU_ADNKS)) {
					if (contactCountry.equals(TURKIYE)) {
						il = spin.get("ADRES_IRTIBAT_IL").toString();
						if (il.equals("")) {
							throw new KSPException(TM315_errorCode, "İrtibat adresindeki 'İl' bilgisi zorunludur.");
						}
						ilce = spin.get("ADRES_IRTIBAT_ILCE").toString();

						if (ilce.equals("")) {
							throw new KSPException(TM316_errorCode, "İrtibat adresindeki 'İlçe' bilgisi zorunludur.");
						}
					}
					else {
						yabanciIl = spin.get("ADRES_IRTIBAT_YABANCI_IL").toString();
						if (yabanciIl.equals(""))
							throw new KSPException(TM431_errorCode, "Ülke kodu TR değil ise yabancı il zorunlu alan.");
						if (yabanciIl.length() < 3 || yabanciIl.length() > 50) {
							throw new KSPException(TH309_errorCode,
									"Yabancı İl alanına en az 3 en fazla 50 karakter girilebilir ve küçük harf kullanılmamalıdır.");
						}
					}
				}


				if (adres1.length() < 3 && !contactAdresType.equals(ADRES_TURU_ADNKS)) {
					throw new KSPException(TM318_errorCode, "İrtibat adresindeki 'Adres1' bilgisi zorunludur ve minimum 3 karakter olmalıdır.");
				}

				cepTel = spin.existsKey("ADRES_IRTIBAT_CEP") ? spin.getAsString("ADRES_IRTIBAT_CEP") : "";
				if (cepTel.length() > maxTelLength)
					throw new KSPException(TM439_errorCode, "Cep telefon no alanının uzunluğu 15 karakteri geçmemelidir.");

				if (real.equals(KIMLIK_GERCEK) && domReal.equals(UYRUK_YERLI)) {
					if (StringUtils.isBlank(cepTel))
						throw new KSPException(TH210_errorCode, "Yerli Gerçek yatırımcılar için Cep Telefonu alanı zorunludur.");
					else {
						Pattern p = Pattern.compile(MOBIL_REG_EX);
						Matcher m = p.matcher(cepTel);
						if (!m.matches())
							throw new KSPException(TH210_errorCode, "Yerli Gerçek yatırımcılar için Cep Telefonu alanı zorunludur.");
					}
				}

				semt = spin.existsKey("ADRES_IRTIBAT_SEMT") ? spin.getAsString("ADRES_IRTIBAT_SEMT") : "";
				if (semt.length() > districtLength)
					throw new KSPException(TM317_errorCode, "Semt alanının uzunluğu 20 karakteri geçmemelidir.");

				email = spin.existsKey("ADRES_IRTIBAT_EMAIL1") ? spin.getAsString("ADRES_IRTIBAT_EMAIL1") : "";
				if (email.length() > emailLength)
					throw new KSPException(TM38_errorCode, "Adresteki email sahası uzunluğu max.100 karakter olabilir.");
				if (domReal.equals(UYRUK_YERLI) && !real.equals(KIMLIK_GERCEK)) {
					if (StringUtils.isBlank(email))
						throw new KSPException(TH211_errorCode,
						        " Yerli Tüzel/Fon/Yatırım Ortaklığı/Diğer kimlik tiplerindeki yatırımcılar için E-Mail alanı zorunludur ve mail formatına uygun olmalıdır. ");
				}
				if (!email.equals("")) {
					Pattern p = Pattern.compile(EMAIL_REG_EX);
					Matcher m = p.matcher(email);
					if (!m.matches())
						throw new KSPException(ErrorConstants.F007_errorCode, "E-mail adresi normlara uygun olmalıdır");

				}

				postaKodu = spin.get("ADRES_IRTIBAT_POSTA_KODU").toString();
				if (contactCountry.equals(TURKIYE)) {
					if (!postaKodu.equals("") && postaKodu.length() != postaKodTRLength) {
						throw new KSPException(TM324_errorCode, "İrtibat adresindeki posta kodu alanının uzunluğu 5 olmalıdır.");
					}
				}
				else {
					if (!postaKodu.equals("") && postaKodu.length() > postaKodYBLength) {
						throw new KSPException(TM325_errorCode, "İrtibat adresindeki posta kodu alanının uzunluğu max 10 olmalıdır.");
					}
				}

			}
			else {
				throw new KSPException(TM326_errorCode, "İrtibat adresi zorunludur.");
			}

			if (spin.get("ADRES_IRTIBAT_ADRES1").toString().indexOf("\"") > -1
					|| spin.get("ADRES_IRTIBAT_ADRES2").toString().indexOf("\"") > -1
					|| spin.get("ADRES_IRTIBAT_ADRES3").toString().indexOf("\"") > -1
					|| semt.indexOf("\"") > -1 || mahKoy.indexOf("\"") > -1
					|| il.indexOf("\"") > -1 || yabanciIl.indexOf("\"") > -1 || postaKodu.indexOf("\"") > -1
					|| ward.indexOf("\"") > -1 || cepTel.indexOf("\"") > -1
					|| email.indexOf("\"") > -1)
				throw new KSPException(ErrorConstants.TM645_errorCode, "Adres bilgileri içinde tırnak işareti (\") bulunmamalıdır.");

			if (spin.existsKey("ADI") && spin.getAsString("ADI").length() > adSoyadLength) {
				throw new KSPException(TM468_errorCode, "Ad uzunlugu 50 karakterden fazla olmamalidir.");
			}

			if (spin.existsKey("SOYADI") && spin.getAsString("SOYADI").length() > adSoyadLength) {
				throw new KSPException(TM469_errorCode, "Soyad uzunlugu 50 karakterden fazla olmamalidir.");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	private static final int ADDRESS_START = 21;

	/**
	 * ACCOUNT_NEW_INV_WO_ACC_CSV CSV olarak sağlanan hesap-kimlik eşleştirme bilgilerini kaydeder. Gelen csv nin formatı kontrol edildikten sonra üye + hesap bazında gruplanır. uye + hesap bazında
	 * gruplar asenkron queue ya atilir ve hata oldugu durumda hepsi birden rollback yapilir. ACC_BASED_NEW_MATCHING servisi bu amacla eklenmistir.
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_NEW_INV_WO_ACC_CSV)
	public SP processNewInvestorCSV(SP spIn) throws KSPException {
		SP spout = new SP();

		String msgOID = spIn.getAsString("MESSAGE_OID");
		String messageId = spIn.getAsString("MESSAGE_ID");
		String sendRef = spIn.getAsString("SENDER_REFERENCE");
		String sendMember = spIn.getAsString("SENDER_MEMBER");
		String purpose = spIn.getAsString("PURPOSE");
		String sender = spIn.getAsString("SENDER");
		String type = spIn.getAsString("TYPE");
		String receiver = spIn.getAsString("RECEIVER");
		String senderType = spIn.getAsString("SENDER_TYPE");

		SP spService = new SP();
		spService.put("MESSAGE_OID", msgOID);
		spService.put("MESSAGE_ID", messageId);
		spService.put("SENDER", sender);
		spService.put("RECEIVER", receiver);
		spService.put("PURPOSE", purpose);
		spService.put("TYPE", type);
		spService.put("SENDER_TYPE", senderType);
		spService.put("SENDER_REFERENCE", sendRef);
		spService.put("SENDER_MEMBER", sendMember);
		spService.put("FROM_CSV", "true");
		CsvReader csv = null;

		try {
			csv = CsvReader.parse(spIn.getAsString("CSV"));
			try {
				while (csv.readRecord()) {
					SP orderBag = new SP();
					String csvRow = csv.getRawRecord();
					orderBag.put("CSV_ROW", csvRow);
					orderBag.put("CSV_ORDER_NO", "" + csv.getCurrentRecord());
					String seqNo = csv.get(0);
					orderBag.put("SEQ_NO", csv.get(0));
					orderBag.put("MEMBER_ID", csv.get(1).toUpperCase());// Üye
																		// Kodu
					String domReal = csv.get(2);// Uyruk : Yerli/yabancı
					String real = csv.get(3);// Kimlik tipi:
												// Gerçek,Tüzel,Fon,YatOrtk,Diğer
					String taxPayerType = csv.get(4);
					String mernis = csv.get(8); // Mernis No
					orderBag.put("UYRUK", domReal);
					orderBag.put("KIMLIK_TIPI", real);
					orderBag.put("MUKELLEF_TURU", taxPayerType);

					boolean hasAdditionalInfo = false;

					if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) {
						orderBag.put("ADI", csv.get(5).toUpperCase());
						orderBag.put("SOYADI", csv.get(6).toUpperCase());
						orderBag.put("DOGUM_TARIHI", csv.get(7));
						orderBag.put("TC_KIMLIK_NO", csv.get(8));

						// check for additional information
						for (int j = 9; j < ADDRESS_START; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
						if (hasAdditionalInfo) {
							KSPException kse = new KSPException(X003_errorCode, "");
							MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, kse);
							continue;
						}
					}
					else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL)) {
						orderBag.put("UNVANI", csv.get(10).toUpperCase());
						orderBag.put("VERGI_KIMLIK_NO", csv.get(9));
						orderBag.put("VERGI_DAIRESI", csv.get(13).toUpperCase());
						orderBag.put("SWIFT_KODU", csv.get(14));

						// check for additional information
						for (int j = 5; j < 9; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
						for (int j = 11; j < ADDRESS_START && j != 14 && j != 13; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
						if (hasAdditionalInfo) {
							KSPException kse = new KSPException(X003_errorCode, "");
							MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, kse);
							continue;
						}
					}
					else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_YATORTK)) {
						orderBag.put("UNVANI", csv.get(10).toUpperCase());
						orderBag.put("SWIFT_KODU", csv.get(14));
						orderBag.put("VERGI_KIMLIK_NO", csv.get(9));
						orderBag.put("VERGI_DAIRESI", csv.get(13).toUpperCase());

						// check for additional information
						for (int j = 5; j < 9; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
						for (int j = 11; j < ADDRESS_START && j != 14 && j != 13; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
						if (hasAdditionalInfo) {
							KSPException kse = new KSPException(X003_errorCode, "");
							MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, kse);
							continue;
						}
					}
					else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_TUZEL)) {
						orderBag.put("UNVANI", csv.get(10).toUpperCase());
						orderBag.put("SEKTOR", csv.get(11));
						orderBag.put("ALT_SEKTOR", csv.get(12));
						orderBag.put("SWIFT_KODU", csv.get(14));
						orderBag.put("VERGI_KIMLIK_NO", csv.get(9));
						orderBag.put("VERGI_DAIRESI", csv.get(13).toUpperCase());
						orderBag.put("ULKE", csv.get(15));

						// check for additional information
						for (int j = 5; j < 9; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}

						for (int j = 16; j < ADDRESS_START; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
						if (hasAdditionalInfo) {
							KSPException kse = new KSPException(X003_errorCode, "");
							MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, kse);
							continue;
						}
					}
					else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK)) {
						String vergiNo = csv.get(9);
						if (StringUtils.isEmpty(mernis)) {
							orderBag.put("ADI", csv.get(5).toUpperCase());
							orderBag.put("SOYADI", csv.get(6).toUpperCase());
							orderBag.put("KIMLIK_SERI_NO", csv.get(16));
							orderBag.put("BABA_ADI", csv.get(17).toUpperCase());
							orderBag.put("ANNE_ADI", csv.get(18).toUpperCase());
							orderBag.put("ULKE", csv.get(15));
							orderBag.put("DOGUM_YERI", csv.get(19));
							orderBag.put("DOGUM_TARIHI", csv.get(7));
							orderBag.put("CINSIYETI", csv.get(20));
							orderBag.put("VERGI_KIMLIK_NO", csv.get(9));
							orderBag.put("YABANCI_KIMLIK_NO", "");
							orderBag.put("RD_YABANCI_KMLK_NO_SELECTED", "0");

							// check for additional information
							for (int j = 10; j < 15; j++) {
								if (csv.get(j).length() > 0) {
									hasAdditionalInfo = true;
									break;
								}
							}
							if (hasAdditionalInfo) {
								KSPException kse = new KSPException(X003_errorCode, "");
								MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, kse);
								continue;
							}
						}
						else {
							orderBag.put("ADI", csv.get(5).toUpperCase());
							orderBag.put("SOYADI", csv.get(6).toUpperCase());
							orderBag.put("DOGUM_TARIHI", csv.get(7));
							orderBag.put("YABANCI_KIMLIK_NO", csv.get(8));
							orderBag.put("RD_YABANCI_KMLK_NO_SELECTED", "1");
							for (int j = 9; j < ADDRESS_START; j++) {
								if (csv.get(j).length() > 0) {
									hasAdditionalInfo = true;
									break;
								}
							}
							if (hasAdditionalInfo) {
								KSPException kse = new KSPException(X003_errorCode, "");
								MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, kse);
								continue;
							}
						}

						orderBag.put("MK_FLAG", csv.get(35).equals("Y") ? "1" : "0");

						if (StringUtils.isNotEmpty(vergiNo))
							orderBag.put("RD_VERGI_NO_SELECTED", "1");
						else
							orderBag.put("RD_VERGI_NO_SELECTED", "0");
					}
					else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_FON)) {
						orderBag.put("UNVANI", csv.get(10).toUpperCase());
						orderBag.put("SWIFT_KODU", csv.get(14));
						orderBag.put("VERGI_KIMLIK_NO", csv.get(9));
						orderBag.put("VERGI_DAIRESI", csv.get(13).toUpperCase());

						// check for additional information
						for (int j = 5; j < 9; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}

						for (int j = 11; j < ADDRESS_START && j != 14 && j != 13; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
						if (hasAdditionalInfo) {
							KSPException kse = new KSPException(X003_errorCode, "");
							MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, kse);
							continue;
						}
					}
					else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_FON)) {
						orderBag.put("UNVANI", csv.get(10).toUpperCase());
						orderBag.put("SWIFT_KODU", csv.get(14));
						orderBag.put("VERGI_KIMLIK_NO", csv.get(9));
						orderBag.put("VERGI_DAIRESI", csv.get(13).toUpperCase());
						orderBag.put("ULKE", csv.get(15));

						// check for additional information
						for (int j = 5; j < 9; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
						for (int j = 11; j < 13; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
						for (int j = 16; j < ADDRESS_START; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
						if (hasAdditionalInfo) {
							KSPException kse = new KSPException(X003_errorCode, "");
							MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, kse);
							continue;
						}
					}
					else if (real.equals(KIMLIK_DIGER)) {
						orderBag.put("UNVANI", csv.get(10).toUpperCase());
						orderBag.put("VERGI_KIMLIK_NO", csv.get(9));
						orderBag.put("VERGI_DAIRESI", csv.get(13).toUpperCase());
						orderBag.put("ULKE", csv.get(15));
						orderBag.put("SWIFT_KODU", csv.get(14));
						// check for additional information
						for (int j = 5; j < 9; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}
						for (int j = 16; j < ADDRESS_START; j++) {
							if (csv.get(j).length() > 0) {
								hasAdditionalInfo = true;
								break;
							}
						}

						if (domReal.equals(UYRUK_YERLI) && csv.get(12).length() > 0) {
							hasAdditionalInfo = true;
						}
						if (hasAdditionalInfo) {
							KSPException kse = new KSPException(X003_errorCode, "");
							MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, kse);
							continue;
						}
					}

					orderBag.put("ADRES_IRTIBAT_ADRES_TURU", csv.get(21));
					orderBag.put("ADRES_IRTIBAT_ADRES1", csv.get(22));
					orderBag.put("ADRES_IRTIBAT_ADRES2", csv.get(23));
					orderBag.put("ADRES_IRTIBAT_ADRES3", csv.get(24));
					String contactCountry = csv.get(31);
					orderBag.put("ADRES_IRTIBAT_ULKE", contactCountry);
					orderBag.put("ADRES_IRTIBAT_SEMT", csv.get(25));
					if (contactCountry.equals(TURKIYE) && !csv.get(21).equals(ADRES_TURU_ADNKS)) {
						orderBag.put("ADRES_IRTIBAT_MAHALLE", csv.get(26));
						orderBag.put("ADRES_IRTIBAT_ILCE", csv.get(27));
						orderBag.put("ADRES_IRTIBAT_IL", csv.get(28));
					}
					else {
						orderBag.put("ADRES_IRTIBAT_YABANCI_BOLGE", csv.get(30));
						orderBag.put("ADRES_IRTIBAT_YABANCI_IL", csv.get(29));
					}

					orderBag.put("ADRES_IRTIBAT_POSTA_KODU", csv.get(32));
					orderBag.put("ADRES_IRTIBAT_CEP", csv.get(33));
					orderBag.put("ADRES_IRTIBAT_EMAIL1", csv.get(34));
					orderBag.put("ORDER_INDEX", seqNo);
					orderBag.putAll(spService);
					orderBag.setServiceName(MksServiceEnum.ACCOUNT_NEW_INVESTOR);
					ServiceExecuter.executeInQueue(orderBag, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);
				}
			}
			catch (ArrayIndexOutOfBoundsException e) {
				spout.put("LIST", 0, "ORDER_NO", "0");
				spout.put("LIST", 0, "ERROR_CODE", X002_errorCode);
				spout.put("LIST", 0, "ERROR_DETAILS", "CSV Format Hatası");

				spout.put("LIST", 0, "ERROR_CSV_LINE", "");

				return spout;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

			if (csv != null) {
				csv.close();
			}
		}
		return spout;
	}

	/**
	 * Hesapsız sicil alma bilgilerini kaydeder. Onay yetkisi varsa işlem onaylanır ve gerçek eşleştirme bilgileri kaydedilir.
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_NEW_INVESTOR)
	public SP processNewInvestor(SP spin) throws KSPException {

		Session session = null;
		SP spOut = new SP();
		String outMessage = "";
		String seqNo = "";
		String msgOID = "";
		String sendRef = "";
		String sendMember = "";
		String purpose = "";
		try {
			session = HibernateUtil.getSession();
			String orderIndex = spin.getAsString("ORDER_INDEX");
			String mbrID = spin.getAsString("MEMBER_ID");
			String domReal = spin.getAsString("UYRUK");
			String real = spin.getAsString("KIMLIK_TIPI");
			String criRegisterNumber = spin.existsKey("MKK_SICIL_NO") ? spin.getAsString("MKK_SICIL_NO") : "";
			String taxPayerType = spin.getAsString("MUKELLEF_TURU");
			msgOID = spin.getAsString("MESSAGE_OID");
			sendRef = spin.getAsString("SENDER_REFERENCE");
			sendMember = spin.getAsString("SENDER_MEMBER");
			purpose = spin.getAsString("PURPOSE");
			seqNo = (spin.existsKey("ORDER_INDEX")) ? spin.getAsString("ORDER_INDEX") : "1";
			String contactAdresType = spin.existsKey("ADRES_IRTIBAT_ADRES_TURU") ? spin.get("ADRES_IRTIBAT_ADRES_TURU").toString() : "";

			if (spin.existsKey("FROM_CSV")) {
				if (!StringUtils.equals(sendMember, mbrID))
					throw new KSPException(HC062_errorCode, "Gönderen üye ile csv'deki üye aynı değil");
				validate(spin);
			}

			if (spin.existsKey("ADRES_IRTIBAT_ULKE") && spin.getAsString("ADRES_IRTIBAT_ULKE").equals("XX")) {
				throw new KSPException(TM705_errorCode, "Tanımsız ülke kodu iletilmemelidir.");
			}

			String undefinedCounties = CacheUtil.getGeneralParamByKeyCode(KSPConstants.GENERAL_PARAM_UNDEFINED_COUNTIES, "").getKeyValue();
			String undefinedCountyCodes[] = undefinedCounties.trim().split(",");

			if (spin.existsKey("ADRES_IRTIBAT_ILCE") && ArrayUtils.contains(undefinedCountyCodes, spin.getAsString("ADRES_IRTIBAT_ILCE"))) {
				throw new KSPException(TM706_errorCode, "Tanımsız ilce kodu iletilmemelidir.");
			}

			String gender = (spin.existsKey("CINSIYETI") ? spin.getAsString("CINSIYETI") : "");

			String tcKimlikNo = "";
			String vkn = "";
			String unvan = "";
			if (spin.existsKey("TC_KIMLIK_NO"))
				tcKimlikNo = spin.getAsString("TC_KIMLIK_NO");
			if (spin.existsKey("YABANCI_KIMLIK_NO"))
				tcKimlikNo = spin.getAsString("YABANCI_KIMLIK_NO");
			if (spin.existsKey("VERGI_KIMLIK_NO"))
				vkn = spin.getAsString("VERGI_KIMLIK_NO");
			if (spin.existsKey("UNVANI"))
				unvan = spin.getAsString("UNVANI");
			checkInvestor(tcKimlikNo, vkn, unvan, mbrID);

			Investor invPasifKontrol = null;
			if (!tcKimlikNo.equals(""))
				invPasifKontrol = AccountUtil.getInvByMernis(new BigDecimal(tcKimlikNo));
			if (invPasifKontrol != null && invPasifKontrol.getInvStat() == PASIF)
				throw new KSPException(ErrorConstants.Y124_errorCode, "Sicil Numarasının Statusu P Pasif- olmamalıdır");

			if (!gender.equals("") && !(gender.equals(GENDER_FEMALE) || gender.equals(GENDER_MALE)))
				throw new KSPException(F058_errorCode, "Cinsiyet bilgisi girilmişse Kadın veya Erkek olmalıdır");

			if (!domReal.equals(UYRUK_YERLI) && !domReal.equals(UYRUK_YABANCI)) {
				throw new KSPException(TM93_errorCode, "Uyruğu Yerli veya Yabancı olmalıdır");
			}

			if (domReal.equals(UYRUK_YERLI)
					&& !(real.equals(KIMLIK_GERCEK) || real.equals(KIMLIK_DIGER) || real.equals(KIMLIK_TUZEL))
					&& !taxPayerType.equals(TAM_MUKELLEF)) {
				throw new KSPException(TM168_errorCode, "Uyruğu Yerli ise Mükellef türü tam olmalıdır.");
			}
			if (domReal.equals(UYRUK_YABANCI)) {
				if (!spin.existsAndNotBlank("YABANCI_KIMLIK_NO") && spin.getAsString("ULKE").equals(TURKIYE)
						&& !spin.getAsString("ULKE").equals("")) {
					throw new KSPException(TM817_errorCode, "Uyruk Yabancı seçildi ise Ülke bilgisi Türkiye seçilemez.");
				}
			}
			if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_DIGER)) {
				if (!spin.getAsString("ULKE").equals(TURKIYE) && !spin.getAsString("ULKE").equals("")) {
					throw new KSPException(TM818_errorCode, "Uyruk Yerli seçildi ise Ülke bilgisi Türkiye'den başka bir ülke seçilemez.");
				}
			}
			if (!real.equals(KIMLIK_DIGER) && !real.equals(KIMLIK_FON) && !real.equals(KIMLIK_GERCEK) && !real.equals(KIMLIK_TUZEL)
					&& !real.equals(KIMLIK_YATORTK)) {
				throw new KSPException(TM94_errorCode, "Kimlik Tipi Gerçek, Tüzel, Fon,Yatırım ortaklığı veya diğer olmalıdır");
			}
			if (criRegisterNumber.equals("") && !(real.equals(KIMLIK_DIGER) || (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL)))
					&& !taxPayerType.equals(DAR_MUKELLEF) && !taxPayerType.equals(TAM_MUKELLEF)) {
				throw new KSPException(TM95_errorCode, "Kimlik tipi diğer değil ise Mükellef Türü Dar Mükellef veya Tam Mükellef olmalıdır");
			}

			if ((real.equals(KIMLIK_DIGER) || (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL))) && !taxPayerType.equals(DAR_MUKELLEF)
					&& !taxPayerType.equals(TAM_MUKELLEF) && !taxPayerType.equals("")) {
				throw new KSPException(TM391_errorCode, "Mükellef Türü Dar, Tam ve boş olmalıdır");
			}



			if (spin.existsAndNotBlank("DOGUM_TARIHI")) {
				if (!MKKDateTimeUtil.validateDate(spin.getAsString("DOGUM_TARIHI"), MKKDateTimeFormat.MKKDate)) {
					throw new KSPException(F011_errorCode, "Doğum tarihi tarih formatına uygun olmalıdır.");
				}
				MKKDateTime dogumTarihi = new MKKDateTime(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("DOGUM_TARIHI")));
				if (MKKDateTimeUtil.isAfterDate(dogumTarihi, new MKKDateTime(true)))
					throw new KSPException(F011_errorCode, "Doğum tarihi güncel tarihten küçük olmalıdır.");
			}

			Member member = AccountUtil.getMember(mbrID);

			TempInvWithoutAccount tempInvWoAcc = new TempInvWithoutAccount();
			tempInvWoAcc.setForeignFlg(domReal);
			tempInvWoAcc.setGercekTuzel(real);
			tempInvWoAcc.setTaxpayerType(taxPayerType);
			tempInvWoAcc.setMatchDate(new MKKDateTime().getDateTime());
			tempInvWoAcc.setMember(member);
			tempInvWoAcc.setRegNoOid("0");
			tempInvWoAcc.setMkFlag(spin.existsKey("MK_FLAG") ? (spin.getAsString("MK_FLAG").equals("1") ? "1" : "0") : "0");
			if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) {
				tempInvWoAcc.setFirstName(spin.getAsString("ADI"));
				tempInvWoAcc.setLastName(spin.getAsString("SOYADI"));
				if (spin.getAsString("TC_KIMLIK_NO").equals("")) {
					tempInvWoAcc.setMernis(new BigDecimal(0));
				}
				else {
					tempInvWoAcc.setMernis(new BigDecimal(spin.getAsString("TC_KIMLIK_NO")));
				}
				if (spin.getAsString("DOGUM_TARIHI").equals("")) {
					tempInvWoAcc.setBirthDate(null);
				}
				else {
					tempInvWoAcc.setBirthDate(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("DOGUM_TARIHI")));
				}
				tempInvWoAcc.setTaxNo(spin.getAsString("TC_KIMLIK_NO"));
			}
			else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_TUZEL)) {
				tempInvWoAcc.setTitle(spin.getAsString("UNVANI"));

				AccountUtil.checkUniqueLei(spin.getAsString("SWIFT_KODU"), "", "", "");
				AccountUtil.validateLei(spin.getAsString("SWIFT_KODU"));
				tempInvWoAcc.setLei(spin.getAsString("SWIFT_KODU"));
				tempInvWoAcc.setTaxNo(spin.getAsString("VERGI_KIMLIK_NO"));
				tempInvWoAcc.setTaxDept(spin.getAsString("VERGI_DAIRESI"));
			}
			else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_YATORTK)) {
				tempInvWoAcc.setTitle(spin.getAsString("UNVANI"));

				tempInvWoAcc.setTaxNo(spin.getAsString("VERGI_KIMLIK_NO"));
				tempInvWoAcc.setTaxDept(spin.getAsString("VERGI_DAIRESI"));
				AccountUtil.checkUniqueLei(spin.getAsString("SWIFT_KODU"), "", "", "");
				AccountUtil.validateLei(spin.getAsString("SWIFT_KODU"));
				tempInvWoAcc.setLei(spin.getAsString("SWIFT_KODU"));
			}
			else if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_FON)) {
				tempInvWoAcc.setTitle(spin.getAsString("UNVANI"));
				tempInvWoAcc.setTaxNo(spin.getAsString("VERGI_KIMLIK_NO"));
				tempInvWoAcc.setTaxDept(spin.getAsString("VERGI_DAIRESI"));
				AccountUtil.checkUniqueLei(spin.getAsString("SWIFT_KODU"), "", "", "");
				AccountUtil.validateLei(spin.getAsString("SWIFT_KODU"));
				tempInvWoAcc.setLei(spin.getAsString("SWIFT_KODU"));
			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK) && !spin.existsAndNotEmpty("YABANCI_KIMLIK_NO")) {
				tempInvWoAcc.setFirstName(spin.getAsString("ADI"));
				tempInvWoAcc.setLastName(spin.getAsString("SOYADI"));
				tempInvWoAcc.setIdSerialNo(spin.getAsString("KIMLIK_SERI_NO"));
				tempInvWoAcc.setFatherName(spin.getAsString("BABA_ADI"));
				tempInvWoAcc.setMotherName(spin.getAsString("ANNE_ADI"));
				if (!spin.getAsString("ULKE").equals(""))
					tempInvWoAcc.setCountry(AccountUtil.getCountry((spin.getAsString("ULKE"))));
				tempInvWoAcc.setBirthPlace(spin.getAsString("DOGUM_YERI"));
				if (spin.getAsString("DOGUM_TARIHI").equals("")) {
					tempInvWoAcc.setBirthDate(null);
				}
				else {
					if (!MKKDateTimeUtil.validateDate(spin.getAsString("DOGUM_TARIHI"), MKKDateTimeFormat.MKKDate)) {
						throw new KSPException(F011_errorCode, "Doğum tarihi tarih formatına uygun olmalıdır.");
					}
					MKKDateTime dogumTarihi = new MKKDateTime(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("DOGUM_TARIHI")));
					if (MKKDateTimeUtil.isAfterDate(dogumTarihi, new MKKDateTime(true)))
						throw new KSPException(F011_errorCode, "Doğum tarihi güncel tarihten küçük olmalıdır.");
					tempInvWoAcc.setBirthDate(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("DOGUM_TARIHI").toString()));
				}
				tempInvWoAcc.setGender(spin.getAsString("CINSIYETI"));
				tempInvWoAcc.setTaxNo(spin.getAsString("VERGI_KIMLIK_NO"));
			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_GERCEK) && spin.existsAndNotEmpty("YABANCI_KIMLIK_NO")) {
				tempInvWoAcc.setFirstName(spin.getAsString("ADI"));
				tempInvWoAcc.setLastName(spin.getAsString("SOYADI"));
				if (spin.getAsString("YABANCI_KIMLIK_NO").equals("")) {
					tempInvWoAcc.setMernis(new BigDecimal(0));
				}
				else {
					tempInvWoAcc.setMernis(new BigDecimal(spin.getAsString("YABANCI_KIMLIK_NO")));
				}
				if (spin.getAsString("DOGUM_TARIHI").equals("")) {
					tempInvWoAcc.setBirthDate(null);
				}
				else {
					tempInvWoAcc.setBirthDate(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("DOGUM_TARIHI")));
				}
				tempInvWoAcc.setTaxNo(spin.getAsString("YABANCI_KIMLIK_NO"));
			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_TUZEL)) {
				String title = spin.getAsString("UNVANI");
				if (taxPayerType.equals(TAM_MUKELLEF)) {
					tempInvWoAcc.setTaxNo(spin.getAsString("VERGI_KIMLIK_NO"));
				}
				else if (spin.existsKey("VERGI_KIMLIK_NO")) {
					tempInvWoAcc.setTaxNo(spin.getAsString("VERGI_KIMLIK_NO"));
				}

				tempInvWoAcc.setTitle(title);

				tempInvWoAcc.setTaxDept(spin.getAsString("VERGI_DAIRESI"));
				AccountUtil.checkUniqueLei(spin.getAsString("SWIFT_KODU"), "", "", "");
				AccountUtil.validateLei(spin.getAsString("SWIFT_KODU"));
				tempInvWoAcc.setLei(spin.getAsString("SWIFT_KODU"));
				if (!spin.getAsString("ULKE").equals(""))
					tempInvWoAcc.setCountry(AccountUtil.getCountry((spin.getAsString("ULKE"))));

				String sectorCode = spin.existsKey("SEKTOR") ? spin.getAsString("SEKTOR") : "";
				String subSectorCode = spin.existsKey("ALT_SEKTOR") ? spin.getAsString("ALT_SEKTOR") : "";

				if ((StringUtils.isNotBlank(sectorCode) && StringUtils.isBlank(subSectorCode)) || (StringUtils.isBlank(sectorCode) && StringUtils.isNotBlank(subSectorCode))) {
					throw new KSPException(TH416_errorCode, "Sektör kodu girildiğinde alt sektör kodu dolu olmalıdır.");
				}

				if (sectorCode != null && !sectorCode.equals("")) {
					Sector sector = AccountUtil.getSector(sectorCode);
					if (sector == null) {
						throw new KSPException(TM211_errorCode, "Sektör kodu tanımlı olmalıdır.");
					}
					tempInvWoAcc.setSector(sector);

					if (subSectorCode != null && !subSectorCode.equals("")) {
						SubSector subSector = AccountUtil.getSubSector(sectorCode, subSectorCode);
						if (subSector == null) {
							throw new KSPException(TM215_errorCode, "Alt sektör kodu tanımlı olmalıdır");
						}
						tempInvWoAcc.setSubSector(subSector);
					}
				}
			}
			else if (domReal.equals(UYRUK_YABANCI) && real.equals(KIMLIK_FON)) {
				tempInvWoAcc.setTaxNo(spin.getAsString("VERGI_KIMLIK_NO"));
				tempInvWoAcc.setTitle(spin.getAsString("UNVANI"));
				AccountUtil.checkUniqueLei(spin.getAsString("SWIFT_KODU"), "", "", "");
				AccountUtil.validateLei(spin.getAsString("SWIFT_KODU"));
				tempInvWoAcc.setLei(spin.getAsString("SWIFT_KODU"));
				tempInvWoAcc.setTaxDept(spin.getAsString("VERGI_DAIRESI"));
				if (!spin.getAsString("ULKE").equals(""))
					tempInvWoAcc.setCountry(AccountUtil.getCountry((spin.getAsString("ULKE"))));
			}
			else if (real.equals(KIMLIK_DIGER)) {
				tempInvWoAcc.setTitle(spin.getAsString("UNVANI"));
				tempInvWoAcc.setTaxNo(spin.getAsString("VERGI_KIMLIK_NO"));
				tempInvWoAcc.setTaxDept(spin.getAsString("VERGI_DAIRESI"));
				AccountUtil.checkUniqueLei(spin.getAsString("SWIFT_KODU"), "", "", "");
				AccountUtil.validateLei(spin.getAsString("SWIFT_KODU"));
				tempInvWoAcc.setLei(spin.getAsString("SWIFT_KODU"));
				if (!spin.getAsString("ULKE").equals(""))
					tempInvWoAcc.setCountry(AccountUtil.getCountry((spin.getAsString("ULKE"))));
			}

			if (!criRegisterNumber.equals("")) {
				Investor investor = AccountUtil.getInvestorByRegNo(criRegisterNumber);
				if (investor == null) {
					throw new KSPException(Y123_errorCode, "Sicil Numarası INVESTORS listesinde tanımlı olmalıdır");
				}
				else {
					if (investor.getInvStat().equals(PASIF)) {
						throw new KSPException(Y124_errorCode, "Sicil Numarasının Statusu “P–Pasif” olmamalıdır.");
					}

					if (real.equals(KIMLIK_GERCEK)) {
						if (!(investor.getFirstName() != null && investor.getFirstName().equals(tempInvWoAcc.getFirstName()))
								|| !(investor.getLastName() != null && investor.getLastName().equals(tempInvWoAcc.getLastName()))) {
							throw new KSPException(Y125_errorCode,
									"Sicil Numarasına ait bilgiler ile mesajda bildirilen bilgilerin tümü birebir uyumlu olmalıdır");
						}
					}
					else {
						if (!(investor.getTitle() != null && investor.getTitle().equals(tempInvWoAcc.getTitle()))) {
							throw new KSPException(Y125_errorCode,
									"Sicil Numarasına ait bilgiler ile mesajda bildirilen bilgilerin tümü birebir uyumlu olmalıdır");
						}
					}
				}
			}

			if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) {
				tempInvWoAcc.setOnlineCheck(HAYIR);
			}
			else {
				tempInvWoAcc.setOnlineCheck(EVET);
			}
			tempInvWoAcc.setInvStat(ESLESME_GIRIS);
			if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) {
				tempInvWoAcc.setMaliyeStat(MALIYE_KABUL);
			}
			else {
				tempInvWoAcc.setMaliyeStat(ESLESME_GIRIS);
			}
			tempInvWoAcc.setMsgSeqNo(new BigDecimal(orderIndex));
			tempInvWoAcc.setOpStat(AccountConstants.OP_STAT_GR);
			tempInvWoAcc.setRecordStatus(STATUS_ACTIVE);
			tempInvWoAcc.setEntryMsgIdOid(spin.getAsString("MESSAGE_OID"));
			session.save(tempInvWoAcc);

			// ADDRESS1, ADDRESS2, ADDRESS3 alanları en fazla 40 karakter
			// olmalıdır.
			String address1 = spin.existsKey("ADRES_IRTIBAT_ADRES1") ? spin.get("ADRES_IRTIBAT_ADRES1").toString() : "";
			String address2 = spin.existsKey("ADRES_IRTIBAT_ADRES2") ? spin.get("ADRES_IRTIBAT_ADRES2").toString() : "";
			String address3 = spin.existsKey("ADRES_IRTIBAT_ADRES3") ? spin.get("ADRES_IRTIBAT_ADRES3").toString() : "";

			// --------------------------------------------------------------------------------------
			// email alanları ekrandan email1,email2,email3 olarak csvden email1
			// olarak gelmektedir
			// --------------------------------------------------------------------------------------
			String email1 = spin.get("ADRES_IRTIBAT_EMAIL1").toString();
			String email2 = spin.existsKey("ADRES_IRTIBAT_EMAIL2") ? spin.get("ADRES_IRTIBAT_EMAIL2").toString() : "";
			String email3 = spin.existsKey("ADRES_IRTIBAT_EMAIL3") ? spin.get("ADRES_IRTIBAT_EMAIL3").toString() : "";

			if (address1.length() > MAXADDRESSLENGTH || address2.length() > MAXADDRESSLENGTH || address3.length() > MAXADDRESSLENGTH)
				throw new KSPException(TM447_errorCode, "Adres alanı en fazla 40 karakter olmalıdır");

			if (spin.existsKey("ADRES_IRTIBAT_ADRES_TURU")) {
				TempAddress tempAddr = new TempAddress();
				String adresIrtibatCep = spin.get("ADRES_IRTIBAT_CEP").toString();
				if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) {
					if (StringUtils.isBlank(adresIrtibatCep))
						throw new KSPException(TH210_errorCode, "Yerli Gerçek yatırımcılar için Cep Telefonu alanı zorunludur.");
					else {
						Pattern p = Pattern.compile(MOBIL_REG_EX);
						Matcher m = p.matcher(adresIrtibatCep);
						if (!m.matches())
							throw new KSPException(TH210_errorCode, "Yerli Gerçek yatırımcılar için Cep Telefonu alanı zorunludur.");
					}
				}
				tempAddr.setMobile(adresIrtibatCep);
				tempAddr.setEmail1(email1);
				tempAddr.setEmail2(email2);
				tempAddr.setEmail3(email3);

				tempAddr.setTempInvWithoutAccount(tempInvWoAcc);
				tempAddr.setAddressClass(ADRES_IRTIBAT);
				tempAddr.setAddressType(spin.get("ADRES_IRTIBAT_ADRES_TURU").toString());
				if (contactAdresType.equals(ADRES_TURU_ADNKS))
					tempAddr.setAdnksCheck(KSPConstants.ADRESS_ADNKS_YES);
				else
					tempAddr.setAdnksCheck(KSPConstants.ADRESS_ADNKS_NO);

				if (!contactAdresType.equals(ADRES_TURU_ADNKS)) {

					String countryCode = spin.get("ADRES_IRTIBAT_ULKE").toString();
					String cityCode = countryCode.equals(TURKIYE) ? spin.get("ADRES_IRTIBAT_IL").toString()
							: spin.get("ADRES_IRTIBAT_YABANCI_IL").toString();
					tempAddr.setDistrict(spin.get("ADRES_IRTIBAT_SEMT").toString());
					tempAddr.setPostalCode(spin.get("ADRES_IRTIBAT_POSTA_KODU").toString());
					if (countryCode.equals(TURKIYE))
						tempAddr.setWard(spin.get("ADRES_IRTIBAT_MAHALLE").toString());
					else
						tempAddr.setState(spin.get("ADRES_IRTIBAT_YABANCI_BOLGE").toString());
					tempAddr.setAddress1(spin.get("ADRES_IRTIBAT_ADRES1").toString());
					tempAddr.setAddress2(spin.get("ADRES_IRTIBAT_ADRES2").toString());
					tempAddr.setAddress3(spin.get("ADRES_IRTIBAT_ADRES3").toString());

					AccountUtil.getCountry(countryCode);
					if (countryCode.equals(TURKIYE)) {
						City city = AccountUtil.getCityByCode(cityCode);
						if (city == null) {
							throw new KSPException(TM227_errorCode, "İrtibat adresindeki 'İl' bilgisi sistemde tanımlı olmalıdır.");
						}
						tempAddr.setCityIdOId(city.getObjid());

						County ilce = AccountUtil.getCountyByCode(city.getCityCode(), spin.get("ADRES_IRTIBAT_ILCE").toString());
						if (ilce == null) {
							throw new KSPException(TM230_errorCode, "İrtibat adresindeki 'İlçe' bilgisi sistemde tanımlı olmalıdır.", new String[] { spin.get("ADRES_IRTIBAT_ILCE").toString() });
						}
						if (!ilce.getCity().equals(city)) {
							throw new KSPException(TM55_errorCode, "İl ve ilçe uyumlu olmalıdır.");
						}
						tempAddr.setTownship(spin.get("ADRES_IRTIBAT_ILCE").toString());
					}
					else {
						tempAddr.setCityName(cityCode);
					}
					tempAddr.setCountryCode(countryCode);
				}
				tempAddr.setEntryMsgIdOid(msgOID);
				tempAddr.setEntryMsgSeqNo(new BigDecimal(orderIndex));
				tempAddr.setRecordStatus(STATUS_ACTIVE);
				tempAddr.setOpStat(ADRES_GIRIS);
				tempAddr.setEntryDate(new MKKDateTime(true).getTime());
				tempAddr.setTempInvWithoutAccount(tempInvWoAcc);
				session.save(tempAddr);
			}
			else {
				throw new KSPException(TM226_errorCode, "İrtibat adresi zorunludur.");
			}

			spOut.put("INFO_MESSAGE", outMessage);
			spOut.put("TEMP_INV_WO_ACC_OID", tempInvWoAcc.getObjid());
			session.flush();
			AccountUtil.makeNotification(_0000_errorCode, "" + orderIndex, msgOID, purpose, sendRef, sendMember, spin, false);
			if (spin.existsKey("FROM_CSV")) {
				SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spin.getAsString("SENDER"), mbrID, KSPConstants.HESAP,
						AccountConstants.PURPOSE_TH148_APPROVE_INV_WO_ACC);
				if (!authBag.isEmpty()) {
					SP confirmBag = new SP();
					confirmBag.putAll(spin);
					confirmBag.put("MEMBER_ID", mbrID);
					confirmBag.put("TEMP_INV_WO_ACC_OID", tempInvWoAcc.getObjid());
					try {
						confirmBag.setServiceName(MksServiceEnum.ACCOUNT_APPROVE_INVESTOR);
						ServiceExecuter.execute(confirmBag);
					}
					catch (Exception e) {
						session.flush();
						MkkLogger.log(MkkLevel.WARN, null, e);
						ExceptionHandler.throwException(e);
					}
				}
				String csvRow = spin.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, null);
			}
		}
		catch (Exception e) {
			if (spin.existsKey("FROM_CSV")) {
				String csvRow = spin.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, new KSPException(e));
				AccountUtil.makeNotification(new KSPException(e).getCode(), seqNo, msgOID, purpose, sendRef, sendMember, spin, true);
			}
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * Giriş veya düzeltilecek durumunda olan eşleştirme bilgilerini iptal eder.
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	public static SP processOrder_DELETE_MATCHING(SP spBag) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String mbrId = spBag.getAsString("MBR_ID");
			String accNo = spBag.getAsString("ACC_NO");
			String msgOID = spBag.getAsString("MESSAGE_OID");
			String sendRef = spBag.getAsString("SENDER_REFERENCE");
			String sendMember = spBag.getAsString("SENDER_MEMBER");
			String purpose = spBag.getAsString("PURPOSE");

			Account account = AccountUtil.getAccount(mbrId, accNo, false);
			if (account == null || AccountUtil.hasAccInvestors(mbrId, accNo)) {// kayıt
																				// yok
																				// veya
																				// var
																				// ama
																				// eşleşmiş
				throw new KSPException(TM91_errorCode,
						"ACCS_IN_MBRS Listesinde Üye kodu ve Hesap no’ya ait durumu “Eşleşmemiş” olan bir kayıt olmalıdır.");
			}
			TempAccsInMbr tempAccsInMbr = AccountUtil.getTempAccInMbrNotON(mbrId, accNo);
			if (tempAccsInMbr == null) {
				throw new KSPException(Y160_errorCode,
						"EŞLEŞME BEKLEYEN HESAP listesine önceden kaydedilmiş Hesap Numarasının Statusu “GR:Giriş”,“DG:Düzeltme Girildi” veya “DZ:Düzeltilecek” olmalıdır.");
			}

			if (tempAccsInMbr.getOpStat().equals(ESLESME_DUZELTILECEK) || tempAccsInMbr.getOpStat().equals(ESLESME_GUNCELLE)) {
				TH13.controlAccDependency(account.getObjid(), account.getOpeningDate(), mbrId, accNo);
			}

			if (NORMAL_ISLEM_YAPABILIR.equals(account.getAccBannedStat())) {
				AccsInMbr aim = account.getAccsInMbrs();
				AccountUtil.createAccBanStatUpdateLog(msgOID, aim, account.getAccBannedStat(), KIMLIKSIZ, AccountConstants.ACC_LOG_OP_TH14);
				// Hesap yasaklılık durumu “K : Kimliksiz” olarak güncellenir
				account.setAccBannedStat(KIMLIKSIZ);
				account.setAccDormantStat(HESAP_HAREKETSIZ_KIMLIKSIZ_HESAP);
				session.update(account);
			}

			// kimlik ve adresleri sil
			Iterator<?> iterInv = AccountUtil.getTempInvestors(tempAccsInMbr).iterator();
			while (iterInv.hasNext()) {
				TempInvestor tempInvestor = (TempInvestor) iterInv.next();
				Iterator<?> iterAdd = AddressUtil.getAddresses(tempInvestor).iterator();
				while (iterAdd.hasNext()) {// MAX 2
					TempAddress tempAddress = (TempAddress) iterAdd.next();
					tempAddress.setRecordStatus(STATUS_DELETED);
					session.update(tempAddress);
				}
				tempInvestor.setRecordStatus(STATUS_DELETED);
				session.update(tempInvestor);
			}
			// üye hesap kaydını sil
			tempAccsInMbr.setRecordStatus(STATUS_DELETED);
			session.update(tempAccsInMbr);

			AccountUtil.makeNotification(_0000_errorCode, "0", msgOID, purpose, sendRef, sendMember, spBag, false);
			session.flush();
			return new SP();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}


	public static void checkInvestor(String tckn, String vkn, String title, String mbrId) throws KSPException {
		try {
			if (StringUtils.isNotBlank(tckn)) {
				SP invSP = new SP();
				invSP.put("INV_STAT", HEPSI);
				invSP.put("MERNIS", tckn);
				invSP = InvestorUtil.getInvestorByMernis(invSP);
				String regNo = invSP.existsAndNotBlank("REG_NO") ? invSP.get("REG_NO").toString() : "";
				String firstName = invSP.existsAndNotBlank("FIRST_NAME") ? invSP.get("FIRST_NAME").toString() : "";
				String lastName = invSP.existsAndNotBlank("LAST_NAME") ? invSP.get("LAST_NAME").toString() : "";
				String titleMernis = invSP.existsAndNotBlank("TITLE") ? invSP.get("TITLE").toString() : "";
				
				if (invSP.existsAndNotBlank("REG_NO")) {
					if (mbrId.equals(KSPConstants.KVMKS_CODE))
						throw new KSPException(TH016_errorCode, "Sistemde aynı vergi kimlik numarası veya TC kimlik noya ait aktif sicil kaydı yer almaktadır.",
						        new String[] { invSP.getAsString("REG_NO") });
					throw new KSPException(TM703_errorCode, "Sistemde aynı vergi kimlik numarası veya TC kimlik noya ait aktif sicil kaydı yer almaktadır.",
					        new String[] { regNo, AccountUtil.maskedWordWithStar(firstName), AccountUtil.maskedWordWithStar(lastName), titleMernis });
				}
			}
			if (StringUtils.isNotBlank(vkn)) {
				SP invSP = new SP();
				invSP.put("INV_STAT", HEPSI);
				invSP.put("TAX_NO", vkn);
				invSP = InvestorUtil.getInvestorByTaxNo(invSP);
				String regNo = invSP.existsAndNotBlank("REG_NO") ? invSP.get("REG_NO").toString() : "";
				String firstName = invSP.existsAndNotBlank("FIRST_NAME") ? invSP.get("FIRST_NAME").toString() : "";
				String lastName = invSP.existsAndNotBlank("LAST_NAME") ? invSP.get("LAST_NAME").toString() : "";
				String titleTax = invSP.existsAndNotBlank("TITLE") ? invSP.get("TITLE").toString() : "";
				if (invSP.existsAndNotBlank("REG_NO")) {
					if (mbrId.equals(KSPConstants.KVMKS_CODE))
						throw new KSPException(TH016_errorCode, "Sistemde aynı vergi kimlik numarası veya TC kimlik noya ait aktif sicil kaydı yer almaktadır.",
						        new String[] { invSP.getAsString("REG_NO") });
					throw new KSPException(TM703_errorCode, "Sistemde aynı vergi kimlik numarası veya TC kimlik noya ait aktif sicil kaydı yer almaktadır.",
					        new String[] { regNo, AccountUtil.maskedWordWithStar(firstName), AccountUtil.maskedWordWithStar(lastName), titleTax });

				}
			}
			if (StringUtils.isNotBlank(title)) {
				SP invSP = new SP();
				invSP.put("INV_STAT", HEPSI);
				invSP.put("TITLE", title);
				invSP = InvestorUtil.getInvestorByTitle(invSP);
				if (invSP.existsAndNotBlank("REG_NO"))
					throw new KSPException(TM977_errorCode, "Investors listesinde mesajda iletilen unvan tanımlı olmamalıdır.", new String[] { invSP.getAsString("REG_NO") });
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
	}
	
}// end class