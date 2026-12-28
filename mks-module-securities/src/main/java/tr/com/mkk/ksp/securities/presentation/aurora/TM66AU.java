package tr.com.mkk.ksp.securities.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPConstants.HAYIR;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SEC_TYPE_KITLE_FONLAMASI_BONOSU;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SEC_TYPE_KITLE_FONLAMASI_TAHVILI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BORSA_ISLEM_SIRASI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COLL_ASET_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COLL_MANAGER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COLL_RATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_RC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_SIGN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUNTRY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUNTRY_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUPON_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CP_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOVIZ_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EK_ODEME_ORAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EK_ODEME_TARIH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENABLE_UPDATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERKEN_ITFA_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERKEN_ITFA_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERKEN_ITFA_TALEP_BASL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERKEN_ITFA_TALEP_SON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ORANI_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FLOAT_RATE_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FON_KULLANICISI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FON_UNVANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GARANTOR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GARANTOR_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRACCI_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRAC_GERCEKLESEN_ULKE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRAC_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INQUIRE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_BR_MEETING_DATE_OPTIONAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_COLL_ASET_TYPE_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_MANDATORY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_STOCK_MARKET_TRADING_ORDER_EDITABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_KURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KAYNAK_KURULUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_ADI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_NEVI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_SINIFI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KUPON_SAYISI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KURUCU_KURULUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KURUL_KAYIT_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERKEZI_SAKLAMACI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PRIM_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REAL_EK_ODEME_ORAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REAL_EK_ODEME_TARIH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REAL_FAIZ_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REAL_FAIZ_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REAL_ITFA_KURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SATIS_SEKLI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SATIS_YERI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECTED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STRIP_UST_ISIN_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ITFA_DOVIZ_KURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ITFA_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ITFA_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ITFA_ODEME_MIKTARI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ITFA_ODEME_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ITFA_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYE_IHRAC_LIMITI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VADE_BASLANGIC_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YETKILI_KURULUS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OST_DESC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TYPE;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Country;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.dibs.orm.DIBSCoupon;
import tr.com.mkk.ksp.dibs.orm.DIBSDesc;
import tr.com.mkk.ksp.securities.TM66;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.OSTCouponDesc;
import tr.com.mkk.ksp.securities.orm.OSTDesc;
import tr.com.mkk.ksp.securities.orm.TaksitliItfa;
import tr.com.mkk.ksp.securities.orm.VDMKCouponDesc;
import tr.com.mkk.ksp.securities.orm.VDMKDesc;

/**
 * @author meroglu
 * @author yyilmaz
 */
public class TM66AU extends AuroraScreenUI {

	/**
	 * OST_TM66_PROCESS
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.OST_TM66_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_OST_TM66_PROCESS)
	public static CSBag ostProcess(CSBag inbag) throws CSException {
		CSBag bagout = new CSBag();
		SP spout = new SP();
		String type = inbag.get(PARAM_KEY_PROCESS_TYPE).toString();
		String isin = inbag.get(PARAM_KEY_ISIN).toString();
		String kiymetSinifi = null;
		int counter = 0;
		try {
			if(!inbag.existsBagKey(PARAM_KEY_INQUIRE)){
				collateralizedSecuritiesFieldControl(inbag);				
			}
			String enableUpdate = "F";

			if (type.equals(SecuritiesConstants.OST_LOAD)) {
				String isinOid = "";
				SP isinSp = new SP();
				isinSp.put(PARAM_KEY_ISIN, isin);
				isinSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
				isinSp = ServiceExecuter.execute(isinSp);
				if (!isinSp.existsKey(PARAM_KEY_ISIN_OID)) 
					ExceptionHandler.throwCSException("ISIN kodu tanımlı olmalıdır.");				
				
				isinOid = isinSp.getAsString(PARAM_KEY_ISIN_OID);
				isinSp = SecuritiesUtil.getSecClass(isinSp);
				kiymetSinifi = isinSp.getAsString(PARAM_KEY_SEC_CLASS_CODE);

				CSBag details = null;
				if (kiymetSinifi.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL) || kiymetSinifi.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)) {
									
					getIsinDetails(isinOid).copyTo(bagout);
					if(kiymetSinifi.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) {
						details = getOstDetails(isinOid);
					}else {
						if(kiymetSinifi.equals(KSPConstants.SECURITY_CLASS_CODE_VDK))
							details = getVdkDetails(isinOid);
						else 
							details = new CSBag();
						
					}

					if (details.getAllKeys().hasMoreElements()) 
						enableUpdate = "T";// detay varsa update flagini cek
					
					details.copyTo(bagout);
				}
				else 
					bagout.put(PARAM_KEY_ISIN, isin);
				
				// Taksitli Itfa Bilgileri Listeleniyor.
				loadTaksitliItfaBilgileri(isinOid, bagout);

				if (bagout.existsBagKey(PARAM_KEY_TAKSITLI_ITFA_LIST))
					bagout.put(PARAM_KEY_ITFA_TURU, "T");
				else if (bagout.existsBagKey(PARAM_KEY_ERKEN_ITFA_ODEME_TARIHI))
					bagout.put(PARAM_KEY_ITFA_TURU, "E");

				bagout.put(PARAM_KEY_ENABLE_UPDATE, enableUpdate);
			}
			else {
				// Common Validations
				MKKDateTime itfaDate = null;
				if (inbag.existsBagKey(PARAM_KEY_ITFA_ODEME_TARIHI) && StringUtils.isNotBlank(inbag.get(PARAM_KEY_ITFA_ODEME_TARIHI).toString()))
					itfaDate = new MKKDateTime(inbag.get(PARAM_KEY_ITFA_ODEME_TARIHI).toString());

				if (inbag.get(PARAM_KEY_SATIS_SEKLI).toString().equals(""))
					ExceptionHandler.throwCSException("Satış Şekli boş olamaz.");

				if (inbag.get(PARAM_KEY_ISIN).toString().equals(""))
					ExceptionHandler.throwCSException("Isin boş olamaz.");

				if (inbag.get(PARAM_KEY_IHRACCI_UYE).toString().equals(""))
					ExceptionHandler.throwCSException("İhraççı Üye boş olamaz.");

				if (inbag.get(PARAM_KEY_KIYMET_ADI).toString().equals(""))
					ExceptionHandler.throwCSException("Kıymet Adı boş olamaz.");

				if (inbag.get(PARAM_KEY_KIYMET_NEVI).toString().equals(""))
					ExceptionHandler.throwCSException("Kıymet Nevi boş olamaz.");

				if (inbag.get(PARAM_KEY_KIYMET_SINIFI).toString().equals(""))
					ExceptionHandler.throwCSException("Kıymet Sınıfı boş olamaz.");

				if (inbag.get(PARAM_KEY_ODEME_TURU).toString().equals(""))
					ExceptionHandler.throwCSException("Ödeme Türü boş olamaz.");
				
				String ihracciUyeKodu = inbag.get(PARAM_KEY_IHRACCI_UYE).toString();
				String[] members = CacheUtil.getGeneralParamValue(SecuritiesConstants.GENERAL_PARAM_TM66_MEMBER_LIST, "TRAKBNK,TRISMEN").split(KSPConstants.GENERAL_PARAM_DELIMITER);
				List<String> memberList = Arrays.asList(members);
				String userType = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_TYPE).toString();
				if((!userType.equals(KSPConstants.MKK_KULLANICISI))  && (!memberList.contains(ihracciUyeKodu)))
					ExceptionHandler.throwCSException("OST ve VDK kıymet sınıfları için yetkiniz yoktur.");
				

				String faizOraniTuru = inbag.get(PARAM_KEY_FAIZ_ORANI_TURU).toString();
				String faizOrani = inbag.get(PARAM_KEY_FAIZ_ORANI).toString();
				if (StringUtils.isEmpty(faizOraniTuru))
					ExceptionHandler.throwCSException("Faiz Oranı Türü boş olamaz.");

				if (StringUtils.isEmpty(faizOrani))
					ExceptionHandler.throwCSException("Faiz/Dağıtım Oranı Boş Olamaz");

				if (StringUtils.equals(faizOraniTuru, SecuritiesConstants.FIXED_INTEREST) || StringUtils.equals(faizOraniTuru, SecuritiesConstants.DISCOUNTED_INTEREST)) {
					String regexSabitIskontrolu = "^[0-9]{1,50}([,][0-9]{1,50})?$";
					Pattern patternSabitIskontrolu = Pattern.compile(regexSabitIskontrolu);

					Matcher matchSabitIskontrolu = patternSabitIskontrolu.matcher(faizOrani);
					if (!matchSabitIskontrolu.matches())
						ExceptionHandler.throwCSException("Faiz/Dağıtım Oranı alanı kurala uygun olmalıdır. Örneğin (0,3 yada 45,89)");
					
				}
				else {
					String regexSabitIskontrolu = "[^$.]+";
					Pattern patternSabitIskontrolu = Pattern.compile(regexSabitIskontrolu);

					Matcher matchSabitIskontrolu = patternSabitIskontrolu.matcher(faizOrani);
					if (!matchSabitIskontrolu.matches()) {
						ExceptionHandler.throwCSException("Faiz/Dağıtım Oranı alanında nokta kullanılmamalıdır.");
					}
				}

				if (inbag.get(PARAM_KEY_ITFA_TURU).toString().equals("E")) {
					if (inbag.get(PARAM_KEY_ERKEN_ITFA_TALEP_BASL).toString().equals(""))
						ExceptionHandler.throwCSException("Erken İtfa Talep Başlangıç Tarihi boş olamaz.");

					if (inbag.get(PARAM_KEY_ERKEN_ITFA_TALEP_SON).toString().equals(""))
						ExceptionHandler.throwCSException("Erken İtfa Talep Son Tarihi boş olamaz.");

					if (inbag.get(PARAM_KEY_ERKEN_ITFA_ODEME_TARIHI).toString().equals(""))
						ExceptionHandler.throwCSException("Erken İtfa Ödeme Tarihi boş olamaz.");

					if (inbag.get(PARAM_KEY_ERKEN_ITFA_ORANI).toBigDecimal().compareTo(BigDecimal.ZERO) == 0)
						ExceptionHandler.throwCSException("Erken İtfa Oranı boş olamaz.");
				}

				if (inbag.get(PARAM_KEY_ITFA_TURU).toString().equals("T") && inbag.getSize(PARAM_KEY_TAKSITLI_ITFA_LIST) == 0) {
					ExceptionHandler.throwCSException("Taksitli İtfa Bilgileri Tablosuna Giriş yapılmalıdır.");
				}
				if (itfaDate != null && inbag.existsBagKey(PARAM_KEY_ERKEN_ITFA_ODEME_TARIHI) && StringUtils.isNotBlank(inbag.get(PARAM_KEY_ERKEN_ITFA_ODEME_TARIHI).toString())
						&& MKKDateTimeUtil.isAfterDate(new MKKDateTime(inbag.get(PARAM_KEY_ERKEN_ITFA_ODEME_TARIHI).toString()), itfaDate))
					ExceptionHandler.throwCSException("Girilen erken itfa ödeme tarihi, kıymetin İtfa Ödeme tarihinden büyük olmamalıdır.");

				if (inbag.get(PARAM_KEY_KIYMET_SINIFI).toString().equals(KSPConstants.SECURITY_CLASS_CODE_VDK)) {
					if (inbag.get(PARAM_KEY_YETKILI_KURULUS).toString().equals("") && !inbag.get(PARAM_KEY_SATIS_SEKLI).toString().equals(SecuritiesConstants.SALE_TYPE_YD_SATIS))
						ExceptionHandler.throwCSException("Yetkili Kuruluş Giriniz.");

					if (inbag.get(PARAM_KEY_KIYMET_TIPI).toString().equals("VDM") || inbag.get(PARAM_KEY_KIYMET_TIPI).toString().equals("OKS") || inbag.get(PARAM_KEY_KIYMET_TIPI).toString().equals("SKS")
							|| inbag.get(PARAM_KEY_KIYMET_TIPI).toString().equals("YKS") || inbag.get(PARAM_KEY_KIYMET_TIPI).toString().equals("AKS")) {

						if (inbag.get(PARAM_KEY_KAYNAK_KURULUS).toString().equals(""))
							ExceptionHandler.throwCSException("Kaynak Kuruluş Giriniz.");

						if (inbag.get(PARAM_KEY_KURUCU_KURULUS).toString().equals(""))
							ExceptionHandler.throwCSException("Kurucu Kuruluş Giriniz.");
					}

					if (inbag.get(PARAM_KEY_KIYMET_TIPI).toString().equals("İDM") || inbag.get(PARAM_KEY_KIYMET_TIPI).toString().equals("VDM")) {
						if (inbag.get(PARAM_KEY_KAYNAK_KURULUS).toString().equals(""))
							ExceptionHandler.throwCSException("Kaynak Kuruluş Giriniz.");

						if (inbag.get(PARAM_KEY_KURUCU_KURULUS).toString().equals(""))
							ExceptionHandler.throwCSException("Kurucu Kuruluş Giriniz.");
					}

					if (SecuritiesUtil.isGuarantorMandatory(inbag.get(PARAM_KEY_KIYMET_TIPI).toString()) &&
							(inbag.get(PARAM_KEY_GARANTOR_FLAG).toString().equals("") || (inbag.get(PARAM_KEY_GARANTOR_FLAG).toString().equals("V") && inbag.get(PARAM_KEY_GARANTOR).toString().equals(""))))
						ExceptionHandler.throwCSException("Garantör Bilgisi Giriniz.");

				}

				for (int i = 0; i < inbag.getSize(PARAM_KEY_COUPON_LIST); i++) {

					if (inbag.get(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_SELECTED).toString().equals("1")) {

						if (StringUtils.isEmpty(inbag.get(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI).toString()))
							ExceptionHandler.throwCSException("Faiz/Dağıtım Ödeme Tarih Bilgisi Boş Geçilemez.");

						if (!inbag.get(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_EK_ODEME_TARIH).toString().equals("") && SecuritiesUtil.isValueEqualsToZero(inbag.get(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_EK_ODEME_ORAN).toString()))
							ExceptionHandler.throwCSException("Ek Ödeme Oranı Giriniz.");

						if (inbag.get(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_EK_ODEME_TARIH).toString().equals("") && !SecuritiesUtil.isValueEqualsToZero(inbag.get(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_EK_ODEME_ORAN).toString()))
							ExceptionHandler.throwCSException("Ek Ödeme Tarihi Giriniz.");

						if (inbag.get(PARAM_KEY_FAIZ_ORANI_TURU).toString().equals("S")
								&& (inbag.existsBagKey(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_PRIM_ORANI) && SecuritiesUtil.isValueEqualsToZero(inbag.get(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_PRIM_ORANI).toString())))
							counter++;

						if (itfaDate != null && inbag.existsBagKey(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI) && StringUtils.isNotBlank(inbag.get(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI).toString())
						        && MKKDateTimeUtil.isAfterDate(new MKKDateTime(inbag.get(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI).toString()), itfaDate))
							ExceptionHandler.throwCSException("Girilen Faiz ödeme tarihi, kıymetin İtfa Ödeme tarihinden büyük olmamalıdır.");
					}

					if (counter > 0)
						ExceptionHandler.throwCSException("Faiz Getiri Oranı Türü Sabit Faiz/Getiri Olduğunda Kupon/Getiri Oranı Sıfırdan Büyük Olmalıdır.");
				}

				MKKDateTime taksitliIftaOdemeTarihi;
				for (int i = 0; i < inbag.getSize(PARAM_KEY_TAKSITLI_ITFA_LIST); i++) {

					if (inbag.get(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_SELECTED).toString().equals("1")
							&& inbag.existsBagKey(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_ODEME_TARIHI)
							&& StringUtils.isNotBlank(inbag.get(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_ODEME_TARIHI).toString())) {

						if (StringUtils.isEmpty(inbag.get(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_ODEME_TARIHI).toString()))
							ExceptionHandler.throwCSException("Taksitli İtfa Ödeme Tarih Bilgisi Boş Geçilemez.");

						taksitliIftaOdemeTarihi = new MKKDateTime(inbag.get(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_ODEME_TARIHI).toString());

						if (itfaDate != null && MKKDateTimeUtil.isAfterDate(taksitliIftaOdemeTarihi, itfaDate))
							ExceptionHandler.throwCSException("Girilen ödeme tarihi, kıymetin İtfa Ödeme tarihinden büyük olmamalıdır.");

						for (int j = 0; j < inbag.getSize(PARAM_KEY_TAKSITLI_ITFA_LIST); j++) {
							if (j != i
									&& inbag.get(PARAM_KEY_TAKSITLI_ITFA_LIST, j, PARAM_KEY_SELECTED).toString().equals("1")
									&& taksitliIftaOdemeTarihi.equals(new MKKDateTime(inbag.get(PARAM_KEY_TAKSITLI_ITFA_LIST, j, "TAKSITLI_ITFA_ODEME_TARIHI").toString())))
								throw new KSPException(ErrorConstants.TM062_errorCode, "Aynı taksitli itfa ödeme tarihi girilemez.");
						}
					}
				}

				if (type.equals(SecuritiesConstants.OST_NEW)) {
					String purpose = SecuritiesConstants.PURPOSE_NEW_OST_INFO;
					SPUtil.copyCSBagIntoSP(inbag, spout);
					if (inbag.existsBagKey(PARAM_KEY_CORE_RC)) {
						spout.remove(PARAM_KEY_CORE_RC);
						spout.remove(PARAM_KEY_CORE_SIGN);
					}

					spout.putAll(createMessage(inbag, KSPConstants.KIYMET_TANIMLAMA, purpose));
					TM66.processNew(spout);

					createSuccessScreenMessage(bagout, spout.getAsString(PARAM_KEY_MESSAGE_ID));
				}
				else if (type.equals(SecuritiesConstants.OST_UPDATE)) {
					SPUtil.copyCSBagIntoSP(inbag, spout);
					String purpose = SecuritiesConstants.PURPOSE_UPDATE_OST_INFO;
					spout.putAll(createMessage(inbag, KSPConstants.KIYMET_TANIMLAMA, purpose));
					TM66.processUpdate(spout);

					createSuccessScreenMessage(bagout, spout.getAsString(PARAM_KEY_MESSAGE_ID));
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return bagout;
	}

	@SuppressWarnings({ "unchecked" })
	private static CSBag getVdkDetails(String isinOid) throws KSPException {
		CSBag bagout = new CSBag();
		
		try {
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select vdkDesc,i                   ");
			queryBuilder.append("    from VDMKDesc vdkDesc,Isin i     ");
			queryBuilder.append("   where vdkDesc.isinOid = :isinOid  ");
			queryBuilder.append("     and vdkDesc.isinOid =  i.objid  ");
			queryBuilder.append("     and vdkDesc.opType  = :type     ");	
			queryBuilder.append("     and vdkDesc.opStat  = :status   ");	
			
			Session session = HibernateUtil.getSession();
			Query<Object[]> query = session.createQuery(queryBuilder.toString());

			query.setParameter(QUERY_PARAM_ISIN_OID, isinOid);
			query.setParameter(QUERY_PARAM_TYPE, SecuritiesConstants.OP_TYPE_A);
			query.setParameter(QUERY_PARAM_STATUS, SecuritiesConstants.OP_STAT_APPROVE);

			List<Object[]> list = query.list();
			if (list.size() == 1) {

				Object[] objectList = list.get(0);

				VDMKDesc vdkDesc = (VDMKDesc) objectList[0];
				Isin isin = (Isin) objectList[1];

				if (vdkDesc.getAciklama() != null) 
					bagout.put(PARAM_KEY_ACIKLAMA, vdkDesc.getAciklama());
				
				if (vdkDesc.getBorsaIslemSirasi() != null) 
					bagout.put(PARAM_KEY_BORSA_ISLEM_SIRASI, vdkDesc.getBorsaIslemSirasi());
				
				if (vdkDesc.getErkenItfaOdemeTarihi() != null) 
					bagout.put(PARAM_KEY_ERKEN_ITFA_ODEME_TARIHI, MKKDateTimeUtil.formatAsMKKDate(vdkDesc.getErkenItfaOdemeTarihi()));
				
				if (vdkDesc.getErkenItfaOrani() != null) 
					bagout.put(PARAM_KEY_ERKEN_ITFA_ORANI, vdkDesc.getErkenItfaOrani().toString());
				
				if (vdkDesc.getErkenItfaTalepBas() != null) 
					bagout.put(PARAM_KEY_ERKEN_ITFA_TALEP_BASL, MKKDateTimeUtil.formatAsMKKDate(vdkDesc.getErkenItfaTalepBas()));
				
				if (vdkDesc.getErkenItfaTalepSon() != null) 
					bagout.put(PARAM_KEY_ERKEN_ITFA_TALEP_SON, MKKDateTimeUtil.formatAsMKKDate(vdkDesc.getErkenItfaTalepSon()));
				
				if (vdkDesc.getFaizDagitimOrani() != null) 
					bagout.put(PARAM_KEY_FAIZ_ORANI, vdkDesc.getFaizDagitimOrani());
				
				if (vdkDesc.getFaizOrani() != null) 
					bagout.put(PARAM_KEY_PRIM_ORANI, vdkDesc.getFaizOrani().toString());
				
				if (vdkDesc.getFaizOraniTuru() != null) 
					bagout.put(PARAM_KEY_FAIZ_ORANI_TURU, vdkDesc.getFaizOraniTuru());
				
				if (isin.getSatisSekli() != null) 
					bagout.put(PARAM_KEY_SATIS_SEKLI, isin.getSatisSekli());
				
				if (vdkDesc.getIsinOid() != null) 
					bagout.put(PARAM_KEY_ISIN_OID, vdkDesc.getIsinOid());
				
				if (vdkDesc.getItfaKuru() != null) 
					bagout.put(PARAM_KEY_ITFA_KURU, vdkDesc.getItfaKuru().toString());
				
				if (vdkDesc.getKiymetNevi() != null) 
					bagout.put(PARAM_KEY_KIYMET_NEVI, vdkDesc.getKiymetNevi());
				
				if (vdkDesc.getKurulKayitAlinmaTarihi() != null) 
					bagout.put(PARAM_KEY_KURUL_KAYIT_TARIHI, MKKDateTimeUtil.formatAsMKKDate(vdkDesc.getKurulKayitAlinmaTarihi()));
				
				if (vdkDesc.getYetkiliKurulus() != null) 
					bagout.put(PARAM_KEY_YETKILI_KURULUS, vdkDesc.getYetkiliKurulus());
				
				if (vdkDesc.getIhracGerceklesenUlke() != null) 
					bagout.put(PARAM_KEY_IHRAC_GERCEKLESEN_ULKE, vdkDesc.getIhracGerceklesenUlke());
				
				if (vdkDesc.getGarantorFlag() != null) 
					bagout.put(PARAM_KEY_GARANTOR_FLAG, vdkDesc.getGarantorFlag());
				
				if (vdkDesc.getGarantor() != null) 
					bagout.put(PARAM_KEY_GARANTOR, vdkDesc.getGarantor());
				
				bagout.put(PARAM_KEY_KAYNAK_KURULUS, null != vdkDesc.getKaynakKurulus() ? vdkDesc.getKaynakKurulus() : "");
				bagout.put(PARAM_KEY_KURUCU_KURULUS, null != vdkDesc.getKurucuKurulus() ? vdkDesc.getKurucuKurulus() : "");
				bagout.put(PARAM_KEY_FON_UNVANI,     null != vdkDesc.getFonUnvani() ? vdkDesc.getFonUnvani() : "");
				bagout.put(PARAM_KEY_FON_KULLANICISI,  null != vdkDesc.getFonKullanicisi() ? vdkDesc.getFonKullanicisi() : "");
				
				if (vdkDesc.getIhracGerceklesenUlke() != null) {
					String[] ihracUlkeArray = vdkDesc.getIhracGerceklesenUlke().split(",");				
					putExportedCountryOfOriginInfoToCSBag(ihracUlkeArray, bagout);
				}

				if (vdkDesc.getMerkeziSaklamaci() != null) 
					bagout.put(PARAM_KEY_MERKEZI_SAKLAMACI, vdkDesc.getMerkeziSaklamaci());

				if (vdkDesc.getStripUstIsinOid() != null) {
					SP stripIsinSp = new SP();
					stripIsinSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
					stripIsinSp.put(PARAM_KEY_ISIN_OID, vdkDesc.getStripUstIsinOid());
					stripIsinSp = ServiceExecuter.execute(stripIsinSp);
					bagout.put(PARAM_KEY_STRIP_UST_ISIN_KODU, stripIsinSp.getAsString(PARAM_KEY_ISIN));
				}
				
				bagout.put(PARAM_KEY_COLL_MANAGER, vdkDesc.getCollManager());
				bagout.put(PARAM_KEY_COLL_ASET_TYPE, vdkDesc.getCollAsetType());
				bagout.put(PARAM_KEY_COLL_RATE, vdkDesc.getCollRate());
				bagout.put(PARAM_KEY_FLOAT_RATE_REF, vdkDesc.getFloatRateRef());
				bagout.put(PARAM_KEY_IS_COLL_ASET_TYPE_VALUE, vdkDesc.getIsCollAsetTypeValue());

				Query<VDMKCouponDesc> queryForVdmkCouponDesc = session.createQuery("select vdkCp from VDMKCouponDesc vdkCp where vdkCp.isinOid = :isinOid and vdkCp.opType = :opType and vdkCp.opStat = :opStat ");
				queryForVdmkCouponDesc.setParameter(QUERY_PARAM_ISIN_OID, isinOid);
				queryForVdmkCouponDesc.setParameter(QUERY_PARAM_OP_TYPE, SecuritiesConstants.OP_TYPE_A);
				queryForVdmkCouponDesc.setParameter(QUERY_PARAM_OP_STAT, SecuritiesConstants.OP_STAT_APPROVE);

				List<VDMKCouponDesc> vdmkCouponDescList = queryForVdmkCouponDesc.list();

				for (int i = 0; i < vdmkCouponDescList.size(); i++) {
					VDMKCouponDesc vdkCp = vdmkCouponDescList.get(i);
					if (vdkCp.getFaizOdemeTarihi() != null) {
						bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI, MKKDateTimeUtil.formatAsMKKDate(vdkCp.getFaizOdemeTarihi()));
						bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_REAL_FAIZ_ODEME_TARIHI, MKKDateTimeUtil.formatAsMKKDate(vdkCp.getFaizOdemeTarihi()));
						bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_EK_ODEME_TARIH, MKKDateTimeUtil.formatAsMKKDate(vdkCp.getEkOdemeTarihi()));
						bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_REAL_EK_ODEME_TARIH, MKKDateTimeUtil.formatAsMKKDate(vdkCp.getEkOdemeTarihi()));
					}
					if (vdkCp.getFaizOrani() != null) {
						bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_PRIM_ORANI, vdkCp.getFaizOrani().toString());
						bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_EK_ODEME_ORAN, vdkCp.getEkOdemeOrani() != null ? vdkCp.getEkOdemeOrani().toString() : "");
						bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_REAL_EK_ODEME_ORAN, vdkCp.getEkOdemeOrani() != null ? vdkCp.getEkOdemeOrani().toString() : "");
						bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_REAL_FAIZ_ORANI, vdkCp.getFaizOrani().toString());
					}
					bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_CP_OBJID, vdkCp.getObjid());
					if (vdkCp.getItfaKuru() != null) {
						bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_ITFA_KURU, vdkCp.getItfaKuru().toString());
						bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_REAL_ITFA_KURU, vdkCp.getItfaKuru().toString());
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return bagout;
	}

	@SuppressWarnings({ "unchecked" })
	private static CSBag getOstDetails(String isinOid) throws DaoException, KSPException {

		CSBag bagout = new CSBag();
		Session session = HibernateUtil.getSession();
		Query<DIBSDesc> dibsQuery = session.createQuery("select dd from DIBSDesc dd where dd.isinOid = :isinOid ");
		dibsQuery.setParameter(QUERY_PARAM_ISIN_OID, isinOid);
		List<DIBSDesc> dibsList = dibsQuery.list();

		if (dibsList.size() == 1) {

			DIBSDesc dibsDesc = dibsList.get(0);
			String ostDescOid = dibsDesc.getOstDescOid();
			Query<Object[]> ostQuery = session.createQuery("select ost, i from OSTDesc ost, Isin i where ost.objid=:ostDescOid and ost.isinOid=i.objid ");
			ostQuery.setParameter(QUERY_PARAM_OST_DESC_OID, ostDescOid);

			List<Object[]> ostlist = ostQuery.list();
			if (ostlist.size() == 1) {
				Object[] objectList = ostlist.get(0);
				OSTDesc ostDesc = (OSTDesc) objectList[0];
				Isin isin = (Isin) objectList[1];

				if (ostDesc.getStripUstIsinOid() != null) {
					SP stripIsinSp = new SP();
					stripIsinSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
					stripIsinSp.put(PARAM_KEY_ISIN_OID, ostDesc.getStripUstIsinOid());
					stripIsinSp = ServiceExecuter.execute(stripIsinSp);
					bagout.put(PARAM_KEY_STRIP_UST_ISIN_KODU, stripIsinSp.getAsString(PARAM_KEY_ISIN));
				}

				if (isin.getSatisSekli() != null)
					bagout.put(PARAM_KEY_SATIS_SEKLI, isin.getSatisSekli());

				if (ostDesc.getFaizOrani() != null)
					bagout.put(PARAM_KEY_PRIM_ORANI, ostDesc.getFaizOrani().toString());

				if (ostDesc.getFaizDagitimOrani() != null)
					bagout.put(PARAM_KEY_FAIZ_ORANI, ostDesc.getFaizDagitimOrani());

				if (ostDesc.getFaizOraniTuru() != null)
					bagout.put(PARAM_KEY_FAIZ_ORANI_TURU, ostDesc.getFaizOraniTuru());

				if (ostDesc.getAciklama() != null)
					bagout.put(PARAM_KEY_ACIKLAMA, ostDesc.getAciklama());

				if (ostDesc.getKiymetNevi() != null)
					bagout.put(PARAM_KEY_KIYMET_NEVI, ostDesc.getKiymetNevi());

				if (ostDesc.getIhracGerceklesenUlke() != null)
					bagout.put(PARAM_KEY_IHRAC_GERCEKLESEN_ULKE, ostDesc.getIhracGerceklesenUlke());
		
				if (ostDesc.getIhracGerceklesenUlke() != null) {
					String[] ihracUlkeArray = ostDesc.getIhracGerceklesenUlke().split(",");				
					putExportedCountryOfOriginInfoToCSBag(ihracUlkeArray, bagout);
				}

				if (ostDesc.getMerkeziSaklamaci() != null)
					bagout.put(PARAM_KEY_MERKEZI_SAKLAMACI, ostDesc.getMerkeziSaklamaci());

				if (ostDesc.getBorsaIslemSirasi() != null)
					bagout.put(PARAM_KEY_BORSA_ISLEM_SIRASI, ostDesc.getBorsaIslemSirasi());

				if (ostDesc.getKurulKayitAlinmaTarihi() != null)
					bagout.put(PARAM_KEY_KURUL_KAYIT_TARIHI, MKKDateTimeUtil.formatAsMKKDate(ostDesc.getKurulKayitAlinmaTarihi()));

				if (ostDesc.getItfaKuru() != null)
					bagout.put(PARAM_KEY_ITFA_KURU, ostDesc.getItfaKuru().toString());

				if (ostDesc.getErkenItfaOdemeTarihi() != null)
					bagout.put(PARAM_KEY_ERKEN_ITFA_ODEME_TARIHI, MKKDateTimeUtil.formatAsMKKDate(ostDesc.getErkenItfaOdemeTarihi()));

				if (ostDesc.getErkenItfaOrani() != null)
					bagout.put(PARAM_KEY_ERKEN_ITFA_ORANI, ostDesc.getErkenItfaOrani().toString());

				if (ostDesc.getErkenItfaTalepBas() != null)
					bagout.put(PARAM_KEY_ERKEN_ITFA_TALEP_BASL, MKKDateTimeUtil.formatAsMKKDate(ostDesc.getErkenItfaTalepBas()));

				if (ostDesc.getErkenItfaTalepSon() != null)
					bagout.put(PARAM_KEY_ERKEN_ITFA_TALEP_SON, MKKDateTimeUtil.formatAsMKKDate(ostDesc.getErkenItfaTalepSon()));
				
				bagout.put(PARAM_KEY_COLL_MANAGER, ostDesc.getCollManager());
				bagout.put(PARAM_KEY_COLL_ASET_TYPE, ostDesc.getCollAsetType());
				bagout.put(PARAM_KEY_COLL_RATE, ostDesc.getCollRate());
				bagout.put(PARAM_KEY_FLOAT_RATE_REF, ostDesc.getFloatRateRef());
				bagout.put(PARAM_KEY_IS_COLL_ASET_TYPE_VALUE, ostDesc.getIsCollAsetTypeValue());

				Query<DIBSCoupon> dibsCouponQuery = session.createQuery("select dcg from DIBSCoupon dcg where dcg.isinOid = :isinOid ");
				dibsCouponQuery.setParameter(QUERY_PARAM_ISIN_OID, isinOid);
				List<DIBSCoupon> dibsCouponList = dibsCouponQuery.list();

				for (int i = 0; i < dibsCouponList.size(); i++) {
					DIBSCoupon dibsCoupon = dibsCouponList.get(i);
					String ostCouponOid = dibsCoupon.getOstCouponOid();

					OSTCouponDesc ostCp = session.get(OSTCouponDesc.class, ostCouponOid);
					if (ostCp != null) {
						if (ostCp.getFaizOdemeTarihi() != null) {
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI, MKKDateTimeUtil.formatAsMKKDate(ostCp.getFaizOdemeTarihi()));
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_REAL_FAIZ_ODEME_TARIHI, MKKDateTimeUtil.formatAsMKKDate(ostCp.getFaizOdemeTarihi()));
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_EK_ODEME_TARIH, MKKDateTimeUtil.formatAsMKKDate(ostCp.getEkOdemeTarihi()));
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_REAL_EK_ODEME_TARIH, MKKDateTimeUtil.formatAsMKKDate(ostCp.getEkOdemeTarihi()));
						}
						
						if (ostCp.getFaizOrani() != null) {
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_PRIM_ORANI, ostCp.getFaizOrani().toString());
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_EK_ODEME_ORAN, ostCp.getEkOdemeOrani() != null ? ostCp.getEkOdemeOrani().toString() : "");
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_REAL_EK_ODEME_ORAN, ostCp.getEkOdemeOrani() != null ? ostCp.getEkOdemeOrani().toString() : "");
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_REAL_FAIZ_ORANI, ostCp.getFaizOrani().toString());
						}
						
						bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_CP_OBJID, ostCp.getObjid());
						if (ostCp.getItfaKuru() != null) {
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_ITFA_KURU, ostCp.getItfaKuru().toString());
							bagout.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_REAL_ITFA_KURU, ostCp.getItfaKuru().toString());
						}							
					}
				}
			}
		}

		return bagout;
	}

	@SuppressWarnings("unchecked")
	private static CSBag getIsinDetails(String isinOid) throws DaoException, KSPException{

		CSBag bagout = new CSBag();
		Session session = HibernateUtil.getSession();
		Isin isn = session.get(Isin.class, isinOid);
		IsinsMic isinMic = isn.getIsinsMics();

		if (null != isinMic) 
			bagout.put(PARAM_KEY_DOVIZ_KODU, SecuritiesUtil.getCurrCode(isinMic.getCurrCode()).getCurrencyCode());

		bagout.put(PARAM_KEY_ISIN, isn.getIsin());

		if (isn.getIsinDesc() != null) 
			bagout.put(PARAM_KEY_KIYMET_ADI, isn.getIsinDesc());
		
		SP secClassSp = new SP();
		secClassSp.put(PARAM_KEY_SEC_TYPE_CODE, isn.getDetClassCode());
		secClassSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
		secClassSp = ServiceExecuter.execute(secClassSp);

		if (!StringUtils.isEmpty(secClassSp.getAsString(PARAM_KEY_SEC_CLASS_CODE))) 
			bagout.put(PARAM_KEY_KIYMET_SINIFI, secClassSp.getAsString(PARAM_KEY_SEC_CLASS_CODE));
		

		if (isn.getDetClassCode() != null) 
			bagout.put(PARAM_KEY_KIYMET_TIPI, isn.getDetClassCode());
		
		if (isn.getVadesi() != null) 
			bagout.put(PARAM_KEY_ITFA_ODEME_TARIHI, isn.getVadesi());
		
		if (isn.getSatisSekli() != null)
			bagout.put(PARAM_KEY_SATIS_SEKLI, isn.getSatisSekli());

		if (isn.getExportDate() != null)
			bagout.put(PARAM_KEY_IHRAC_TARIHI, MKKDateTimeUtil.formatAsMKKDate(isn.getExportDate()));

		if (isn.getCapital() != null)
			bagout.put(PARAM_KEY_UYE_IHRAC_LIMITI, isn.getCapital().toString());

		if (isn.getKuponSayisi() != null) 
			bagout.put(PARAM_KEY_KUPON_SAYISI, isn.getKuponSayisi().toString());
		
		if (isn.getOdemeTuru() != null) 
			bagout.put(PARAM_KEY_ODEME_TURU, isn.getOdemeTuru());
		
		if (isn.getOdemeTuru() != null) 
			bagout.put(PARAM_KEY_VADE_BASLANGIC_TARIHI, isn.getMaturityStartDate());
		
		if (isn.getSalePlace() != null) 
			bagout.put(PARAM_KEY_SATIS_YERI, isn.getSalePlace());
		

		Query<Country> queryCountry = session.createQuery("select ctry from Country ctry where ctry.recordStatus = 'A' order by ctry.countryDesc ");
		List<Country> listCountry = queryCountry.list();
		for (int i = 0; i < listCountry.size(); i++) {
			Country ctry = listCountry.get(i);
			bagout.put(PARAM_KEY_TABLE, i, PARAM_KEY_COUNTRY_CODE, ctry.getCountryCode());
			bagout.put(PARAM_KEY_TABLE, i, PARAM_KEY_COUNTRY_DESC, ctry.getCountryDesc());
		}

		SP memberSp = new SP();
		memberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		memberSp.put(PARAM_KEY_OID, isn.getMbrIdOid());
		memberSp = ServiceExecuter.execute(memberSp);
		bagout.put(PARAM_KEY_IHRACCI_UYE, memberSp.getAsString(PARAM_KEY_MBR_ID));

		return bagout;

	}

	@SuppressWarnings("unchecked")
	public static CSBag loadTaksitliItfaBilgileri(String isinOid, CSBag outBag) throws CSException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<TaksitliItfa> query = session.createQuery("select taksitliItfa from TaksitliItfa taksitliItfa where taksitliItfa.isinOid = :isinOid");
			query.setParameter(QUERY_PARAM_ISIN_OID, isinOid);

			List<TaksitliItfa> list = query.list();
			TaksitliItfa taksitliItfa;
			for (int i = 0; i < list.size(); i++) {
				taksitliItfa = list.get(i);
				outBag.put(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_OBJID, taksitliItfa.getObjid());
				outBag.put(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_ODEME_TARIHI, MKKDateTimeUtil.formatAsMKKDate(taksitliItfa.getOdemeTarihi()));
				outBag.put(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_ODEME_ORANI, String.valueOf(taksitliItfa.getOdemeOrani()));
				outBag.put(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_DOVIZ_KURU, String.valueOf(taksitliItfa.getOdemeDovizKuru()));
				outBag.put(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_ODEME_MIKTARI, String.valueOf(taksitliItfa.getOdemeMiktari()));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_SECURITIES_CALCULATE_TAKSITLI_ITFA_INFO
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_CALCULATE_TAKSITLI_ITFA_INFO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SECURITIES_CALCULATE_TAKSITLI_ITFA_INFO)
	public static CSBag calculateTaksitliItfaInfo(CSBag inbag) throws CSException {
		try {
			String isin       = inbag.get(PARAM_KEY_ISIN).toString();
			BigDecimal amount = inbag.get(PARAM_KEY_AMOUNT).toBigDecimal();
			BigDecimal rate   = inbag.get(PARAM_KEY_RATE).toBigDecimal();
			SP resultSP = SecuritiesUtil.calculateTaksitliItfaInfo(isin, amount, rate);
			
			inbag.put(PARAM_KEY_RATE   , resultSP.getAsStringNotFound(PARAM_KEY_RATE));
			inbag.put(PARAM_KEY_AMOUNT , resultSP.getAsStringNotFound(PARAM_KEY_AMOUNT));
		}
		catch (Exception e) {
			handleException(e);
		}

		return inbag;
	}

	// MKK_SECURITIES_IS_GUARANTOR_MANDATORY
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_IS_GUARANTOR_MANDATORY, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SECURITIES_IS_GUARANTOR_MANDATORY)
	public static CSBag isGuarantorMandatory(CSBag inbag) throws CSException {
		boolean isMandatory = SecuritiesUtil.isGuarantorMandatory(inbag.get(PARAM_KEY_SEC_TYPE).toString());
		CSBag bagOut = new CSBag();
		bagOut.put(PARAM_KEY_IS_MANDATORY, isMandatory);

		return bagOut;
	}
	
	@AuroraService(serviceName = AuroraServiceEnum.MKK_STOCK_MARKET_TRADING_ORDER_EDITABLE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_STOCK_MARKET_TRADING_ORDER_EDITABLE)
	public static CSBag isStockMarketTrandingOrderEditable(CSBag inBag) throws CSException {
		CSBag bagOut   = new CSBag();
		String secType = inBag.get(PARAM_KEY_KIYMET_TIPI).toString();
		boolean isStockMarketTrandingOrderEditable = true;
		if ((SEC_TYPE_KITLE_FONLAMASI_BONOSU.equals(secType) || SEC_TYPE_KITLE_FONLAMASI_TAHVILI.equals(secType))
		        && HAYIR.equals(CacheUtil.getGeneralParamValue(SecuritiesConstants.GENERAL_PARAM_TM66_STOCK_MARKET_TRADING_ORDER_EDITABLE, HAYIR)))
			isStockMarketTrandingOrderEditable = false;

		bagOut.put(PARAM_KEY_IS_STOCK_MARKET_TRADING_ORDER_EDITABLE, isStockMarketTrandingOrderEditable);
		return bagOut;
	}
	
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BR_MEETING_DATE_OPTINAL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BR_MEETING_DATE_OPTINAL)
	public static CSBag isBRMeetingDateOptional(CSBag inBag) throws CSException {
		CSBag bagOut   = new CSBag();
		String secType = inBag.get(PARAM_KEY_KIYMET_TIPI).toString();
		boolean isBRMeetingDateOptional = false;
		List<String> bRMeetingDateOptionalSecTypes = CacheUtil.getGeneralParamValueAsList(SecuritiesConstants.GENERAL_PARAM_BR_MEETING_DATE_OPTIONAL_SEC_TYPES);
		
		if (bRMeetingDateOptionalSecTypes.contains(secType))
			isBRMeetingDateOptional = true;

		bagOut.put(PARAM_KEY_IS_BR_MEETING_DATE_OPTIONAL, isBRMeetingDateOptional);
		return bagOut;
	}

	private static void collateralizedSecuritiesFieldControl(CSBag inBag) throws CSException {
		String[] collateralSecType = CacheUtil.getGeneralParamValue(SecuritiesConstants.GENERAL_PARAM_TM66_COLLATERAL_SEC_TYPE, "TOT,TMB").split(KSPConstants.GENERAL_PARAM_DELIMITER);
		List<String> collateralSecTypeList = Arrays.asList(collateralSecType);
		String secType = inBag.get(PARAM_KEY_KIYMET_TIPI).toString();
		if(!collateralSecTypeList.contains(secType)) {
			String isCollAsetTypeValue = inBag.get(PARAM_KEY_IS_COLL_ASET_TYPE_VALUE).toString();
			BigDecimal collRate = inBag.get(PARAM_KEY_COLL_RATE).toBigDecimal();
			String collAsetType = inBag.get(PARAM_KEY_COLL_ASET_TYPE).toString();
			String collManager = inBag.get(PARAM_KEY_COLL_MANAGER).toString();
			
			if(StringUtils.isNotBlank(isCollAsetTypeValue)  || (collRate.compareTo(BigDecimal.ZERO) > 0) || StringUtils.isNotBlank(collAsetType) || StringUtils.isNotBlank(collManager)) 
				ExceptionHandler.throwCSException("Teminat Yöneticisi, Teminat Oranı, Teminata Konu Varlık Bilgisi ve Teminata Konu Varlıkların Değerlemesi alanları için giriş yapılamaz.");
			
		}		
	}
	
	@SuppressWarnings("unchecked")
	private static void putExportedCountryOfOriginInfoToCSBag(String[] ihracUlkeArray, CSBag bagout) throws KSPException{
		try {
			Query<Country> query = HibernateUtil.getSession().createQuery("select ctry from Country ctry where ctry.recordStatus = 'A' order by ctry.countryDesc");
			List<Country> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Country ctry = list.get(i);
				bagout.put(PARAM_KEY_TABLE, i, PARAM_KEY_COUNTRY_CODE, ctry.getCountryCode());
				bagout.put(PARAM_KEY_TABLE, i, PARAM_KEY_COUNTRY_DESC, ctry.getCountryDesc());
				for (int j = 0; j < ihracUlkeArray.length; j++) {
					if (ihracUlkeArray[j].equals(ctry.getCountryCode()))
						bagout.put(PARAM_KEY_TABLE, i, PARAM_KEY_CHECK, true);
				}
			}			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}