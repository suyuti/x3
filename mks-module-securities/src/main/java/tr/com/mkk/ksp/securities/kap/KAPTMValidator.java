package tr.com.mkk.ksp.securities.kap;

import static tr.com.mkk.ksp.common.intface.KSPConstants.CURR_CODE_TRY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CFI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUPON_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOVIZKODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ORANI_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GARANTOR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GARANTOR_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRACCI_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHR_DOVIZ_KURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KAYDI_IHRAC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KAYNAK_KURULUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_SINIFI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KURUCU_KURULUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PRIM_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SALE_PLACE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SATIS_SEKLI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ITFA_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ITFA_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YETKILI_KURULUS;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.DISCOUNTED_INTEREST;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.FIXED_INTEREST;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.kapintegration.internal.KAPMessageFieldMappingUtil;
import tr.com.mkk.ksp.kapintegration.orm.KAPMessageFieldMapping;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;

public class KAPTMValidator {
	
	private KAPTMValidator() {}

	public static void validateForTM12(SP spIn, boolean isUpdate) throws KSPException {

		checkIsin(spIn, isUpdate);

		if (!spIn.existsAndNotBlank(PARAM_KEY_CFI))
			throw new KSPException(ErrorConstants.TM07_errorCode, "CFI kodu, tanımsız kodlar içermemelidir.");

		if (!spIn.existsAndNotBlank(PARAM_KEY_IHRACCI_UYE_KODU))
			throw new KSPException(ErrorConstants.TM413_errorCode, "Üye kodu tanımlı omalıdır.");

		if (!spIn.existsAndNotBlank(PARAM_KEY_KAYDI_IHRAC))
			throw new KSPException(ErrorConstants.HA14_errorCode, "Kıymet Sınıfı OST,VDK, VR ise İhraç Türü Kaydi İhraç seçilmelidir");

		if (!(spIn.existsAndNotBlank(PARAM_KEY_SATIS_SEKLI) && spIn.existsAndNotBlank(PARAM_KEY_SALE_PLACE)))
			throw new KSPException(ErrorConstants.HA32_errorCode, "Kıymetin Satış Yeri ve Satış Şekli dolu olmalıdır");

		if (spIn.get(PARAM_KEY_IHR_DOVIZ_KURU).toBigDecimal().compareTo(BigDecimal.ZERO) != 0 && spIn.getAsString(PARAM_KEY_DOVIZKODU).equals(CURR_CODE_TRY))
			throw new KSPException(ErrorConstants.TM046_errorCode, "Kıymetin döviz kodu TRY ise döviz kuru girilemez.");

		if (spIn.get(PARAM_KEY_IHR_DOVIZ_KURU).toBigDecimal().compareTo(BigDecimal.ZERO) == 0 && !spIn.getAsString(PARAM_KEY_DOVIZKODU).equals(CURR_CODE_TRY))
			throw new KSPException(ErrorConstants.TM047_errorCode, "Kıymetin döviz kodu TRY değilse döviz kuru girmek zorunludur.");
	}

	public static void validateForTM66(SP spIn) throws KSPException {
		String interestRate     = spIn.getAsString(PARAM_KEY_FAIZ_ORANI);
		String interestRateType = spIn.getAsString(PARAM_KEY_FAIZ_ORANI_TURU);
		String secClassCode     = spIn.getAsString(PARAM_KEY_KIYMET_SINIFI);
		String secTypeDesc      = spIn.getAsString(PARAM_KEY_SEC_TYPE_DESC);
		
		if (StringUtils.equals(interestRateType, FIXED_INTEREST) || StringUtils.equals(interestRateType, DISCOUNTED_INTEREST)) {
			Pattern patternSabitIskontrolu = Pattern.compile("^[0-9]{1,50}([,][0-9]{1,50})?$");

			Matcher matchSabitIskontrolu = patternSabitIskontrolu.matcher(interestRate);
			if (!matchSabitIskontrolu.matches())
				throw new KSPException(ErrorConstants.VD120_errorCode, "Faiz Oranı bilgisi girildi ise max.3 tamsayı, 2 küsurat hanesinden oluşmalıdır.");
		}
		else {
			// Kira sertifikaları için Faiz Dağıtım oranı zorunlu olmayacak
			if(!(StringUtils.containsIgnoreCase(secTypeDesc, " KİRA ") && StringUtils.isEmpty(interestRate))) {
				Pattern patternDegisken = Pattern.compile("[^$.]+");

				Matcher matchSabitIskontrolu = patternDegisken.matcher(interestRate);
				if (!matchSabitIskontrolu.matches())
					throw new KSPException(ErrorConstants.VD182_errorCode, "Değişken Kuponlu Referans Faiz alanı geçerli olmalıdır.");	
			}
		}

		if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK))
			checkForVDK(spIn);

		checkGarantor(spIn);
		
		checkCouponList(spIn);

		checkTaksitliItfaList(spIn);
	}

	public static void checkMandatoryFields(SP spIn, String purpose) throws KSPException {
		List<KAPMessageFieldMapping> mandatoryFieldList = KAPMessageFieldMappingUtil.getMandatoryFields(purpose);

		String[] mksProcessFields;
		for (KAPMessageFieldMapping mandatoryField : mandatoryFieldList) {
			mksProcessFields = mandatoryField.getMksProcessFields();
			for (String mksProcessField : mksProcessFields) {
				if (!spIn.existsAndNotBlank(mksProcessField))
					throw new KSPException(ErrorConstants.KAP08_errorCode, "{0} ({1}) isimli KAP alanı zorunludur.", new String[] { mandatoryField.getDescription(), mandatoryField.getKapMessageField() });
			}
		}
	}

	private static void checkIsin(SP spIn, boolean isUpdate) throws KSPException {
		String isinCode = spIn.getAsStringNotFound(PARAM_KEY_ISIN);
		String micCode  = spIn.getAsStringNotFound(PARAM_KEY_MIC);

		if (isinCode.length() != 12)
			throw new KSPException(ErrorConstants.TM452_errorCode, "isin uzunluğu 12 karekter olmalıdır.");

		if (Character.isDigit(isinCode.charAt(0)) || Character.isDigit(isinCode.charAt(1)))
			throw new KSPException(ErrorConstants.TM453_errorCode, "isin kodunun ilk 2 karekteri numerik olamaz");

		if (!Character.isDigit(isinCode.substring(isinCode.length() - 1).toCharArray()[0]))
			throw new KSPException(ErrorConstants.TM454_errorCode, "isin kodunun son karekteri numerik olmalıdır");

		Isin currentIsin = SecuritiesUtil._getIsin(isinCode, "");
		IsinsMic isinMic = SecuritiesUtil._getDefinedOBj(isinCode, micCode);
		
		if (isUpdate) {
			if (currentIsin == null)
				throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır.");
			
			if (isinMic == null)
				throw new KSPException(ErrorConstants.H010_errorCode, "ISIN + MIC kodu, MENKUL KIYMET listesinde bulunmalıdır.");
		} else {
			if (currentIsin != null)
				throw new KSPException(ErrorConstants.H009_errorCode, "ISIN kodu tanımlı olmamalıdır.");
			
			if (isinMic != null)
				throw new KSPException(ErrorConstants.H065_errorCode, "MIC + ISIN kodu tanımlı olmamalıdır.");
		}
	}

	private static void checkCouponList(SP spIn) throws KSPException {
		boolean isKaydiIhrac = spIn.getAsStringNotFound(PARAM_KEY_KAYDI_IHRAC).equals(KSPConstants.EVET);
		
		for (int i = 0; i < spIn.getSize(PARAM_KEY_COUPON_LIST); i++) {

			if (!spIn.existsAndNotBlank(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI))
				throw new KSPException(ErrorConstants.TM048_errorCode, "'Faiz/Dağıtım Ödeme Tarih' bilgisi zorunludur.", new String[] { "Faiz/Dağıtım Ödeme Tarih" });

			if (isKaydiIhrac && spIn.getAsString(PARAM_KEY_FAIZ_ORANI_TURU).equals(FIXED_INTEREST)
					&& spIn.get(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_PRIM_ORANI).toBigDecimal().compareTo((BigDecimal.ZERO)) == 0)
				throw new KSPException(ErrorConstants.TM049_errorCode, "Faiz Getiri Oranı Türü Sabit Faiz/Getiri Olduğunda Kupon/Getiri Oranı Sıfırdan Büyük Olmalıdır.");
		}
	}

	private static void checkTaksitliItfaList(SP spIn) throws KSPException {
		String paymentDate;
		List<String> dateList = new ArrayList<>();

		for (int i = 0; i < spIn.getSize(PARAM_KEY_TAKSITLI_ITFA_LIST); i++) {
			if (!spIn.existsAndNotBlank(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_ODEME_TARIHI))
				throw new KSPException(ErrorConstants.TM048_errorCode, "'Taksitli İtfa Ödeme Tarih' bilgisi zorunludur.", new String[] { "Taksitli İtfa Ödeme Tarih" });

			paymentDate = spIn.getAsString(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_ODEME_TARIHI);
			if (dateList.contains(paymentDate))
				throw new KSPException(ErrorConstants.TM062_errorCode, "Aynı taksitli itfa ödeme tarihi girilemez.");

			dateList.add(paymentDate);
		}
	}
	
	private static void checkForVDK(SP spIn) throws KSPException {
		
		String saleType = spIn.getAsString(PARAM_KEY_SATIS_SEKLI);
		if (!spIn.existsAndNotBlank(PARAM_KEY_YETKILI_KURULUS) && !saleType.equals(SecuritiesConstants.SALE_TYPE_YD_SATIS))
			throw new KSPException(ErrorConstants.TM048_errorCode, "'Yetkili Kuruluş' bilgisi zorunludur.", new String[] { "Yetkili Kuruluş" });

		String secTypeCode = spIn.getAsString(PARAM_KEY_KIYMET_TIPI);
		
		if(!spIn.existsAndNotBlank(PARAM_KEY_KAYNAK_KURULUS)) {
			String gpOriginatorMandatoryStr = CacheUtil.getGeneralParamValue("KAP_SEC_TYPES_ORIGINATOR_CONTROL", "SKS,YKS");
			List<String> originatorMandatorySecTypeList = Arrays.asList(gpOriginatorMandatoryStr.split(KSPConstants.GENERAL_PARAM_DELIMITER));
			if(originatorMandatorySecTypeList.contains(secTypeCode))
				throw new KSPException(ErrorConstants.TM048_errorCode, "'Kaynak Kuruluş' bilgisi zorunludur.", new String[] { "Kaynak Kuruluş" });	
		}
		
		if (!spIn.existsAndNotBlank(PARAM_KEY_KURUCU_KURULUS)) {
			Pattern pattern = Pattern.compile("OKS|SKS|YKS|AKS|İDM|VDM", Pattern.CANON_EQ);
			Matcher matcher = pattern.matcher(secTypeCode);
					
			if (matcher.matches())
				throw new KSPException(ErrorConstants.TM048_errorCode, "'Kurucu Kuruluş' bilgisi zorunludur.", new String[] { "Kurucu Kuruluş" });
		}
	}
	
	private static void checkGarantor(SP spIn) throws KSPException {
		String secTypeCode = spIn.getAsString(PARAM_KEY_KIYMET_TIPI);

		if (SecuritiesUtil.isGuarantorMandatory(secTypeCode)
		        && (!spIn.existsAndNotBlank(PARAM_KEY_GARANTOR_FLAG) || (spIn.getAsString(PARAM_KEY_GARANTOR_FLAG).equals("V") && !spIn.existsAndNotBlank(PARAM_KEY_GARANTOR))))
			throw new KSPException(ErrorConstants.TM048_errorCode, "'Garantör Bilgisi' bilgisi zorunludur.", new String[] { "Garantör Bilgisi" });
	}
	
}