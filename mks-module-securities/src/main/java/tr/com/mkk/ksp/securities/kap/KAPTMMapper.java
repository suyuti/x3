package tr.com.mkk.ksp.securities.kap;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_FAIZ_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEC_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEC_TYPE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TAX_NO;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.DISCOUNTED_INTEREST;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.FIXED_INTEREST;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.ITFA_TURU_ERKEN;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.ITFA_TURU_TAKSITLI;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.ODEME_TURU_DOVIZE_ENDEKSLI;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.ODEME_TURU_DOVIZ_ODEMELI;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.ODEME_TURU_TL_ODEMELI;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.SALE_PLACE_ABROAD;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.SALE_PLACE_DOMESTIC;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.SALE_TYPE_HALKAARZ;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.SALE_TYPE_NITELIKLI;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.SALE_TYPE_TAHSISLI;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.SALE_TYPE_YD_SATIS;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.TUM_KIYMET;
import static tr.com.mkk.ksp.securities.internal.SecuritiesConstants.VARIABLE_INTEREST;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.LangUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.internal.IsinParamMappingUtil;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class KAPTMMapper {

	private KAPTMMapper() {}
	
	private static final String KAP_COMBO_KEY_VAR      = "Var";
	private static final String KAP_COMBO_KEY_YES      = "YES";
	private static final String ISIN_NEDEN_KITLE       = "K";
	private static final String SUBJECT_INCOMPLETE_SALE= "Satışın Tamamlanamaması";
	
	private static final String[] DEFAULT_PARAM_KEYS = {
			KSPConstants.MESSAGE_PARAM_TYPE,
			KSPConstants.MESSAGE_PARAM_PURPOSE,
			KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID,
			KSPConstants.MESSAGE_PARAM_MESSAGE_ID,
			KSPConstants.MESSAGE_PARAM_MESSAGE_OID,
			KSPConstants.MESSAGE_PARAM_SENDER_USER,
			KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE,
			KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE,
			KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE,
			KSPConstants.KAP_GENERAL_FIELD_KAP_MSG_PURPOSES
	};
	
	public static SP mapForTM10(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String secTypeCode = getMksSecTypeCode(spIn.getAsString(PARAM_KEY_SPA_ISIN_TYPE));
			Member member      = getMember(spIn.getAsString(PARAM_KEY_SPA_MEMBER_TAX_NO), secTypeCode);
			if(member == null)
				throw new KSPException(ErrorConstants.TM413_errorCode, "Üye kodu tanımlı omalıdır.");
			
			String memberCode  = member.getMbrId();
			String memberTitle = member.getTitle();
			String dueDate     = spIn.getAsString(PARAM_KEY_SPA_MATURITY_DATE);
			String dematerialized = spIn.getAsStringNotFound(PARAM_KEY_SPA_DEMATERIALIZED_MKK);
			String isinCode    = spIn.getAsString(PARAM_KEY_SPA_ISIN_CODE);
			
			// Common parameters
			spOut.putAll(spIn, DEFAULT_PARAM_KEYS);
			
			spOut.put(PARAM_KEY_KIYMET_TIPI           , secTypeCode);
			spOut.put(PARAM_KEY_DETAYSINIFLANDIRMA    , secTypeCode);
			spOut.put(PARAM_KEY_VADESI                , dueDate);
			spOut.put(PARAM_KEY_IHRACCI_UYE_KODU      , memberCode);
			spOut.put(PARAM_KEY_ISIN                  , isinCode);
			spOut.put(PARAM_KEY_CFI                   , spIn.getAsStringNotFound(PARAM_KEY_SPA_CFI_CODE));
			spOut.put(PARAM_KEY_IHR_DOVIZ_KURU        , spIn.getAsStringNotFound(PARAM_KEY_SPA_ISSUE_EXCHANGE_RATE));
			spOut.put(PARAM_KEY_KUPON_SAYISI          , spIn.getAsStringNotFound(PARAM_KEY_SPA_COUPON_NUMBER));
			spOut.put(PARAM_KEY_TAKSIT_SAYISI         , spIn.getAsStringNotFound(PARAM_KEY_SPA_INSTALMENT_NUMBER));
			spOut.put(PARAM_KEY_VADE_BASLANGIC_TARIHI , spIn.getAsStringNotFound(PARAM_KEY_SPA_MATURITY_START_DATE));
			spOut.put(PARAM_KEY_IHRAC_TARIHI          , spIn.getAsStringNotFound(PARAM_KEY_SPA_DEMATERIALIZED_ISSUE_DATE_MKS));
			spOut.put(PARAM_KEY_ODEME_TURU            , getMksPaymentType(spIn.getAsStringNotFound(PARAM_KEY_SPA_PAYMENT_TYPE)));
			spOut.put(PARAM_KEY_SATIS_SEKLI           , getMksSaleType(spIn.getAsStringNotFound(PARAM_KEY_SPA_SALE_TYPE)));
			spOut.put(PARAM_KEY_SALE_PLACE            , getMksSalePlace(spIn.getAsStringNotFound(PARAM_KEY_SPA_DOMESTIC_OVERSEA)));
			spOut.put(PARAM_KEY_KAYDI_IHRAC           , (StringUtils.isBlank(dematerialized) || KAP_COMBO_KEY_YES.equals(dematerialized)) ? KSPConstants.EVET : KSPConstants.HAYIR);
			spOut.put(PARAM_KEY_ISIN_NEDEN            , KAP_COMBO_KEY_YES.equals(spIn.getAsStringNotFound(PARAM_KEY_SPA_CROWD_FUNDING)) ? ISIN_NEDEN_KITLE : "");
			spOut.put(PARAM_KEY_SERMAYE_TIPI          , SecuritiesConstants.KAYITLI_SERMAYE);
			spOut.put(PARAM_KEY_SERMAYE               , spIn.getAsStringNotFound(PARAM_KEY_SPA_NOMINAL_VALUE));
			spOut.put(PARAM_KEY_CAPITAL               , spIn.getAsStringNotFound(PARAM_KEY_SPA_NOMINAL_VALUE));
			
			// Default Values by secTypeCode
			if ((secTypeCode.equals("İDM") || secTypeCode.equals("VDM")) && spIn.existsAndNotBlank(PARAM_KEY_SPA_ISSUER_FUND))
				memberTitle = spIn.getAsString(PARAM_KEY_SPA_ISSUER_FUND).toUpperCase();
			
			if(spOut.getAsString(PARAM_KEY_SALE_PLACE).equals(SALE_PLACE_DOMESTIC))
				spOut.put(PARAM_KEY_DOVIZKODU, KSPConstants.CURR_CODE_TRY);
			else
				spOut.put(PARAM_KEY_DOVIZKODU, spIn.getAsStringNotFound(PARAM_KEY_SPA_CURRENCY));
			
			SP defaultValuesSP = SecuritiesUtil.getSecuritiesDefaultValues(secTypeCode, dueDate, KSPConstants.MKK_CODE, memberTitle, memberTitle, isinCode);
			String isinDesc    = defaultValuesSP.getAsString(PARAM_KEY_SECURITY_DEFINITION);
			
			spOut.put(PARAM_KEY_KIYMET_ACIKLAMASI     , isinDesc);
			spOut.put(PARAM_KEY_IVR_KODU              , SecuritiesUtil.generateIVRCode(isinDesc));
			spOut.put(PARAM_KEY_KIYMET_SINIFI         , defaultValuesSP.getAsString(PARAM_KEY_KIYMET_SINIFI));
			spOut.put(PARAM_KEY_TAKAS_GRUP_KODU       , defaultValuesSP.getAsString(PARAM_KEY_TAKAS_GRUP_KODU));
			spOut.put(PARAM_KEY_PIYASA                , defaultValuesSP.getAsString(PARAM_KEY_PIYASA));
			spOut.put(PARAM_KEY_SEC_TYPE_DESC         , defaultValuesSP.getAsString(PARAM_KEY_SEC_TYPE_DESC));
			

			// Default Values
			spOut.put(PARAM_KEY_REG_VALUE             , 1);
			spOut.put(PARAM_KEY_EN_AZ_ISLEM_ADEDI     , 1);
			spOut.put(PARAM_KEY_ORDER_INDEX           , 0);
			spOut.put(PARAM_KEY_MIC                   , KSPConstants.MICS_XIST);
			spOut.put(PARAM_KEY_KIYMETDURUMU          , KSPConstants.AKTIF);
			spOut.put(PARAM_KEY_COMMISSION_STATE      , KSPConstants.HAYIR);
			spOut.put(PARAM_KEY_YASAKLILIK_DURUMU     , KSPConstants.NORMAL_ISLEM_YAPABILIR);
			spOut.put(PARAM_KEY_FROM_KAP              , true);
			
			// Empty Fields
			spOut.put(PARAM_KEY_LEI                   , "");
			spOut.put(PARAM_KEY_YYF_CODE              , "");
			spOut.put(PARAM_KEY_MARKET_TYPE           , "");
			spOut.put(PARAM_KEY_KURUL_KAYIT_UCRETI    , "");
			spOut.put(PARAM_KEY_SPAN_REF              , "");
			spOut.put(PARAM_KEY_KIYMET_YONETICISI     , "");
			spOut.put(PARAM_KEY_BAGLI_GRUP            , "");
			spOut.put(PARAM_KEY_TERTIP_GRUBU          , "");
			spOut.put(PARAM_KEY_SERMAYE_TAVANI        , "");
			spOut.put(PARAM_KEY_TTSG_NO               , "");
			spOut.put(PARAM_KEY_TTSG_DATE             , "");
			spOut.put(PARAM_KEY_JOINTDECLARATIONCODE  , "");
			spOut.put(PARAM_KEY_TAKAS_KODU            , "");
			spOut.put(PARAM_KEY_BORSA                 , "");
			spOut.put(PARAM_KEY_ALOMKK                , "");
			spOut.put(PARAM_KEY_VALIDITY              , "");
			spOut.put(PARAM_KEY_INVALIDITY            , "");
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	public static SP mapForCancel(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			// Common parameters
			spOut.putAll(spIn, DEFAULT_PARAM_KEYS);

			spOut.put(PARAM_KEY_ISIN               , spIn.getAsString(PARAM_KEY_SPA_ISIN_CODE));
			spOut.put(PARAM_KEY_MIC                , KSPConstants.MICS_XIST);
			spOut.put(PARAM_KEY_DETAYSINIFLANDIRMA , getMksSecTypeCode(spIn.getAsString(PARAM_KEY_SPA_ISIN_TYPE)));
			spOut.put(PARAM_KEY_FROM_KAP           , true);
			spOut.put(PARAM_KEY_TAKASKODU          , "");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	public static SP mapForTM66(SP spIn, String isinOid, String secClassCode) throws KSPException {
		SP spOut = new SP();
		try {
			// Common parameters
			spOut.putAll(spIn, DEFAULT_PARAM_KEYS);
			
			String secTypeCode = getMksSecTypeCode(spIn.getAsString(PARAM_KEY_SPA_ISIN_TYPE));
			Member member      = getMember(spIn.getAsString(PARAM_KEY_SPA_MEMBER_TAX_NO), secTypeCode);
			if(member == null)
				throw new KSPException(ErrorConstants.TM413_errorCode, "Üye kodu tanımlı omalıdır.");
			
			String isinCode         = spIn.getAsString(PARAM_KEY_SPA_ISIN_CODE);
			String memberCode       = member.getMbrId();
			String interestRateType = getMksInterestType(spIn.getAsStringNotFound(PARAM_KEY_SPA_INTEREST_RATE_TYPE));
			String addExplanation   = spIn.getAsStringNotFound(PARAM_KEY_SPA_ADDITIONAL_EXPLANATION_TR).toUpperCase();
			int couponCount         = spIn.existsAndNotBlank(PARAM_KEY_SPA_COUPON_NUMBER) ? spIn.get(PARAM_KEY_SPA_COUPON_NUMBER).toInteger().intValue() : 0;
			
			spOut.put(PARAM_KEY_IHRACCI_UYE             , memberCode);
			spOut.put(PARAM_KEY_KIYMET_NEVI             , TUM_KIYMET);
			spOut.put(PARAM_KEY_ISIN_OID                , isinOid);
			spOut.put(PARAM_KEY_ISIN                    , isinCode);
			spOut.put(PARAM_KEY_PRIM_ORANI              , spIn.getAsStringNotFound(PARAM_KEY_SPA_PREMIUM_RATE_REDEMP));
			spOut.put(PARAM_KEY_MERKEZI_SAKLAMACI       , spIn.getAsStringNotFound(PARAM_KEY_SPA_CSD_INSTITUTION));
			spOut.put(PARAM_KEY_ITFA_KURU               , spIn.getAsStringNotFound(PARAM_KEY_SPA_EXCHANGE_RATE_EARLY_REDEMP));
			spOut.put(PARAM_KEY_KURUL_KAYIT_TARIHI      , spIn.getAsStringNotFound(PARAM_KEY_SPA_CAPITAL_MARKET_BOARD_DATE));
			spOut.put(PARAM_KEY_ACIKLAMA                , addExplanation.length() > 250 ? addExplanation.substring(0,250) : addExplanation); // Max 250 chars in MKS
			spOut.put(PARAM_KEY_KAYNAK_KURULUS          , spIn.getAsStringNotFound(PARAM_KEY_SPA_ORIGINATOR).toUpperCase());
			spOut.put(PARAM_KEY_KURUCU_KURULUS          , spIn.getAsStringNotFound(PARAM_KEY_SPA_FOUNDER).toUpperCase());
			spOut.put(PARAM_KEY_YETKILI_KURULUS         , spIn.getAsStringNotFound(PARAM_KEY_SPA_TITLE_OF_INTERMEDIARY).toUpperCase());
			spOut.put(PARAM_KEY_FON_KULLANICISI			, spIn.getAsStringNotFound(PARAM_KEY_SPA_FUND_USER).toUpperCase());
			spOut.put(PARAM_KEY_FON_UNVANI	            , spIn.getAsStringNotFound(PARAM_KEY_SPA_ISSUER_FUND).toUpperCase());
			spOut.put(PARAM_KEY_GARANTOR_FLAG           , KAP_COMBO_KEY_VAR.equals(spIn.getAsStringNotFound(PARAM_KEY_SPA_GUARANTOR)) ? KSPConstants.EVET : KSPConstants.HAYIR);
			spOut.put(PARAM_KEY_GARANTOR                , spIn.getAsStringNotFound(PARAM_KEY_SPA_GUARANTOR_TITLE).toUpperCase());
			spOut.put(PARAM_KEY_KUPON_SAYISI            , couponCount);
			spOut.put(PARAM_KEY_INSTALMENT_COUNT        , spIn.getAsStringNotFound(PARAM_KEY_SPA_INSTALMENT_NUMBER));
			spOut.put(PARAM_KEY_ERKEN_ITFA_ODEME_TARIHI , spIn.getAsStringNotFound(PARAM_KEY_SPA_EARLY_REDEMPTION_DATE));
			spOut.put(PARAM_KEY_ERKEN_ITFA_ORANI        , spIn.getAsStringNotFound(PARAM_KEY_SPA_INTEREST_RATE_EARLY_REDEMPTION));
			spOut.put(PARAM_KEY_ERKEN_ITFA_TALEP_BASL   , spIn.getAsStringNotFound(PARAM_KEY_SPA_EARLY_REDEMPTION_START_DATE));
			spOut.put(PARAM_KEY_ERKEN_ITFA_TALEP_SON    , spIn.getAsStringNotFound(PARAM_KEY_SPA_EARLY_REDEMPTION_END_DATE));
			spOut.put(PARAM_KEY_BORSA_ISLEM_SIRASI      , KAP_COMBO_KEY_YES.equals(spIn.getAsStringNotFound(PARAM_KEY_SPA_TRADED_IN_BIST)) ? KSPConstants.OST_BORSA_ISLEM_SIRASI_ACIK : KSPConstants.OST_BORSA_ISLEM_SIRASI_KAPALI);
			spOut.put(PARAM_KEY_FAIZ_ORANI_TURU         , interestRateType);
			spOut.put(PARAM_KEY_FAIZ_ORANI              , interestRateType.equals(VARIABLE_INTEREST) ? spIn.getAsStringNotFound(PARAM_KEY_SPA_ADDITIONAL_RETURN) : spIn.getAsStringNotFound(PARAM_KEY_SPA_INTEREST_RATE_YEARLY_SIMPLE_PERCENTAGE));
			spOut.put(PARAM_KEY_FROM_KAP                , true);
			spOut.put(PARAM_KEY_ITFA_TURU               , "");

			// İhracın Gerçekleştiği Ülke
			spOut.put(PARAM_KEY_IHRAC_GERCEKLESEN_ULKE, 0, PARAM_KEY_CHECK        , true);
			spOut.put(PARAM_KEY_IHRAC_GERCEKLESEN_ULKE, 0, PARAM_KEY_COUNTRY_CODE , spIn.getAsString(PARAM_KEY_SPA_COUNTRY_ISSUER));
			
			String faizOdemeTarihi;
			boolean isOST = secClassCode.equals(SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL);
			
			for (int i = 0; i < couponCount; i++) {
				if(spIn.existsAndNotBlank(PARAM_KEY_SPA_COUPON_LIST, i, PARAM_KEY_SPA_EXCHANGE_RATE_COUPON))
					spOut.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_ITFA_KURU , spIn.getAsString(PARAM_KEY_SPA_COUPON_LIST, i, PARAM_KEY_SPA_EXCHANGE_RATE_COUPON));
				else
					spOut.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_ITFA_KURU , 0);
				
				if(spIn.existsAndNotBlank(PARAM_KEY_SPA_COUPON_LIST, i, PARAM_KEY_SPA_INTEREST_RATE_COUPON))
					spOut.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_PRIM_ORANI , spIn.getAsString(PARAM_KEY_SPA_COUPON_LIST, i, PARAM_KEY_SPA_INTEREST_RATE_COUPON));
				else
					spOut.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_PRIM_ORANI , 0);
				
				spOut.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_EK_ODEME_ORAN  , "");
				spOut.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_EK_ODEME_TARIH , "");
				
				faizOdemeTarihi = spIn.getAsStringNotFound(PARAM_KEY_SPA_COUPON_LIST, i, PARAM_KEY_SPA_EX_DATE_COUPON);
				spOut.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_FAIZ_ODEME_TARIHI , faizOdemeTarihi);
				spOut.put(PARAM_KEY_COUPON_LIST, i, PARAM_KEY_CP_OBJID          , getCurrentCouponOid(isinOid, faizOdemeTarihi, isOST));
			}
			
			BigDecimal amount;
			for (int i = 0; i < spIn.getSize(PARAM_KEY_SPA_REDEMPTION_INSTALMENT_LIST); i++) {
				if(spIn.existsAndNotBlank(PARAM_KEY_SPA_REDEMPTION_INSTALMENT_LIST, i, PARAM_KEY_SPA_EXCHANGE_RATE_INSTALMENT))
					spOut.put(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_DOVIZ_KURU , spIn.getAsString(PARAM_KEY_SPA_REDEMPTION_INSTALMENT_LIST, i, PARAM_KEY_SPA_EXCHANGE_RATE_INSTALMENT));
				else
					spOut.put(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_DOVIZ_KURU , "");
				
				if(spIn.existsAndNotBlank(PARAM_KEY_SPA_REDEMPTION_INSTALMENT_LIST, i, PARAM_KEY_SPA_PAYMENT_AMOUNT_INSTALMENT))
					amount = spIn.get(PARAM_KEY_SPA_REDEMPTION_INSTALMENT_LIST, i, PARAM_KEY_SPA_PAYMENT_AMOUNT_INSTALMENT).toBigDecimal();
				else
					amount = BigDecimal.ZERO;
				
				if(spIn.existsAndNotBlank(PARAM_KEY_SPA_REDEMPTION_INSTALMENT_LIST, i, PARAM_KEY_SPA_EX_DATE_REDEMPTION_INSTALMENT))
					spOut.put(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_ODEME_TARIHI  , spIn.getAsString(PARAM_KEY_SPA_REDEMPTION_INSTALMENT_LIST, i, PARAM_KEY_SPA_EX_DATE_REDEMPTION_INSTALMENT));
				else
					spOut.put(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_ODEME_TARIHI  , "");
					
				spOut.put(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_OBJID         , "");
				spOut.put(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_SELECTED                    , true);
				
				spOut.put(PARAM_KEY_ITFA_TURU , ITFA_TURU_TAKSITLI);
				
				SP resultSP = SecuritiesUtil.calculateTaksitliItfaInfo(isinCode, amount, BigDecimal.ZERO);
				spOut.put(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_ODEME_ORANI   , resultSP.getAsStringNotFound(PARAM_KEY_RATE));
				spOut.put(PARAM_KEY_TAKSITLI_ITFA_LIST, i, PARAM_KEY_TAKSITLI_ITFA_ODEME_MIKTARI , resultSP.getAsStringNotFound(PARAM_KEY_AMOUNT));
			}
			
			// Empty Fields
			spOut.put(PARAM_KEY_STRIP_ISIN , "");
			
			if(spOut.existsAndNotBlank(PARAM_KEY_ERKEN_ITFA_ODEME_TARIHI))
				spOut.put(PARAM_KEY_ITFA_TURU , ITFA_TURU_ERKEN);
			
			// For swift
			spOut.put(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE, generateSenderRefForSwift());
			
			spOut.put(PARAM_KEY_COLL_MANAGER   			, spIn.getAsStringNotFound(PARAM_KEY_SPA_COLLATERAL_MANAGER));
			spOut.put(PARAM_KEY_COLL_ASET_TYPE 			, spIn.getAsStringNotFound(PARAM_KEY_SPA_ASSET_TYPE_SUBJECT_COLLATERAL));
			spOut.put(PARAM_KEY_COLL_RATE      			, spIn.getAsStringNotFound(PARAM_KEY_SPA_COLLATERAL_RATE));
			spOut.put(PARAM_KEY_FLOAT_RATE_REF 			, spIn.getAsStringNotFound(PARAM_KEY_SPA_FLOATING_RATE_REFERENCE));
			
			if(spIn.existsAndNotBlank(PARAM_KEY_SPA_WAS_VALUATION_ASSETS_SUBJECT_COLLATERAL)) {
				spOut.put(PARAM_KEY_IS_COLL_ASET_TYPE_VALUE	, KAP_COMBO_KEY_YES.equals(spIn.getAsStringNotFound(PARAM_KEY_SPA_WAS_VALUATION_ASSETS_SUBJECT_COLLATERAL)) ? KSPConstants.EVET : KSPConstants.HAYIR);				
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	public static SP mapForTM11(SP spIn, String processType, String secEntryOid, String secClassCode) throws KSPException {
		SP spOut = new SP();
		try {
			// Common parameters
			spOut.putAll(spIn, DEFAULT_PARAM_KEYS);

			spOut.put(PARAM_KEY_OBJID           , secEntryOid);
			spOut.put(PARAM_KEY_ISIN            , spIn.getAsString(PARAM_KEY_ISIN));
			spOut.put(PARAM_KEY_ISLEM           , processType);
			spOut.put(PARAM_KEY_KIYMET_SINIFI   , secClassCode);

			spOut.put(IsinParamMappingUtil.FIELD_MIC                    , spIn.get(PARAM_KEY_MIC));
			spOut.put(IsinParamMappingUtil.FIELD_CFI                    , spIn.get(PARAM_KEY_CFI));
			spOut.put(IsinParamMappingUtil.FIELD_LEI                    , spIn.get(PARAM_KEY_LEI));
			spOut.put(IsinParamMappingUtil.FIELD_DET_CLASS_CODE         , spIn.get(PARAM_KEY_KIYMET_TIPI));
			spOut.put(IsinParamMappingUtil.FIELD_MBR_ID                 , spIn.get(PARAM_KEY_IHRACCI_UYE_KODU));
			spOut.put(IsinParamMappingUtil.FIELD_IHRAC_TARIHI           , spIn.get(PARAM_KEY_IHRAC_TARIHI));
			spOut.put(IsinParamMappingUtil.FIELD_VADESI                 , spIn.get(PARAM_KEY_VADESI));
			spOut.put(IsinParamMappingUtil.FIELD_ALOMKK                 , spIn.get(PARAM_KEY_ALOMKK));
			spOut.put(IsinParamMappingUtil.FIELD_IVR_CODE               , spIn.get(PARAM_KEY_IVR_KODU));
			spOut.put(IsinParamMappingUtil.FIELD_KIYMET_YONETICISI      , spIn.get(PARAM_KEY_KIYMET_YONETICISI));
			spOut.put(IsinParamMappingUtil.FIELD_REG_VALUE              , spIn.get(PARAM_KEY_REG_VALUE));
			spOut.put(IsinParamMappingUtil.FIELD_BAGLI_GRUP_DESC        , spIn.get(PARAM_KEY_BAGLI_GRUP));
			spOut.put(IsinParamMappingUtil.FIELD_PRIV_PLACEMENT_FLAG    , spIn.get(PARAM_KEY_SATIS_SEKLI));
			spOut.put(IsinParamMappingUtil.FIELD_ISIN_DESC              , spIn.get(PARAM_KEY_KIYMET_ACIKLAMASI));
			spOut.put(IsinParamMappingUtil.FIELD_SERIES_GROUP           , spIn.get(PARAM_KEY_TERTIP_GRUBU));
			spOut.put(IsinParamMappingUtil.FIELD_SERMAYE_TURU           , spIn.get(PARAM_KEY_SERMAYE));
			spOut.put(IsinParamMappingUtil.FIELD_REG_CAPITAL_CEILING    , spIn.get(PARAM_KEY_SERMAYE_TAVANI));
			spOut.put(IsinParamMappingUtil.FIELD_CAPITAL                , spIn.get(PARAM_KEY_CAPITAL));
			spOut.put(IsinParamMappingUtil.FIELD_TTSG_DATE              , spIn.get(PARAM_KEY_TTSG_DATE));
			spOut.put(IsinParamMappingUtil.FIELD_TTSG_NO                , spIn.get(PARAM_KEY_TTSG_NO));
			spOut.put(IsinParamMappingUtil.FIELD_SEC_BAN_STAT           , spIn.get(PARAM_KEY_YASAKLILIK_DURUMU));
			spOut.put(IsinParamMappingUtil.FIELD_EXCH_CODE              , spIn.get(PARAM_KEY_BORSA));
			spOut.put(IsinParamMappingUtil.FIELD_CH_SEC_CODE            , spIn.get(PARAM_KEY_TAKAS_KODU));
			spOut.put(IsinParamMappingUtil.FIELD_GROUP_CODE             , spIn.get(PARAM_KEY_TAKAS_GRUP_KODU));
			spOut.put(IsinParamMappingUtil.FIELD_ODEME_TURU             , spIn.get(PARAM_KEY_ODEME_TURU));
			spOut.put(IsinParamMappingUtil.FIELD_KUPON_SAYISI           , spIn.get(PARAM_KEY_KUPON_SAYISI));
			spOut.put(IsinParamMappingUtil.FIELD_TAKSIT_SAYISI          , spIn.get(PARAM_KEY_TAKSIT_SAYISI));
			spOut.put(IsinParamMappingUtil.FIELD_JOINT_DECLARATION_CODE , spIn.get(PARAM_KEY_JOINTDECLARATIONCODE));
			spOut.put(IsinParamMappingUtil.FIELD_SEC_STAT               , spIn.get(PARAM_KEY_KIYMETDURUMU));
			spOut.put(IsinParamMappingUtil.FIELD_CURR_CODE              , spIn.get(PARAM_KEY_DOVIZKODU));
			spOut.put(IsinParamMappingUtil.FIELD_XMARKET_CODE           , spIn.get(PARAM_KEY_PIYASA));
			spOut.put(IsinParamMappingUtil.FIELD_MIN_OP_NUMBER          , spIn.get(PARAM_KEY_EN_AZ_ISLEM_ADEDI));
			spOut.put(IsinParamMappingUtil.FIELD_COMMISSION_STATE       , spIn.get(PARAM_KEY_COMMISSION_STATE));
			spOut.put(IsinParamMappingUtil.FIELD_VALIDITY               , spIn.get(PARAM_KEY_VALIDITY));
			spOut.put(IsinParamMappingUtil.FIELD_INVALIDITY             , spIn.get(PARAM_KEY_INVALIDITY));
			spOut.put(IsinParamMappingUtil.FIELD_SEC_CLASS              , spIn.get(PARAM_KEY_KIYMET_SINIFI));
			spOut.put(IsinParamMappingUtil.FIELD_MARKET_TYPE            , spIn.get(PARAM_KEY_MARKET_TYPE));
			spOut.put(IsinParamMappingUtil.FIELD_VADE_BASLANGIC_TARIHI  , spIn.get(PARAM_KEY_VADE_BASLANGIC_TARIHI));
			spOut.put(IsinParamMappingUtil.FIELD_IHR_DOVIZ_KURU         , spIn.get(PARAM_KEY_IHR_DOVIZ_KURU));
			spOut.put(IsinParamMappingUtil.FIELD_SALE_PLACE             , spIn.get(PARAM_KEY_SALE_PLACE));
			spOut.put(IsinParamMappingUtil.FIELD_KAYDI_IHRAC            , spIn.get(PARAM_KEY_KAYDI_IHRAC));
			spOut.put(IsinParamMappingUtil.FIELD_YYF_CODE               , spIn.get(PARAM_KEY_YYF_CODE));
			spOut.put(IsinParamMappingUtil.FIELD_KURUL_KAYIT_UCRETI     , spIn.get(PARAM_KEY_KURUL_KAYIT_UCRETI));
			spOut.put(IsinParamMappingUtil.FIELD_ISIN_NEDEN             , spIn.get(PARAM_KEY_ISIN_NEDEN));
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	public static boolean isIncompleteSaleProcess(SP spIn) {
		return SUBJECT_INCOMPLETE_SALE.equals(spIn.getAsStringNotFound(KSPParameterConstants.PARAM_KEY_SPA_SUBJECT));
	}
	
	private static String getMksSaleType(String kapSaleType) {
		switch (kapSaleType) {
		case "Tahsisli":
			return SALE_TYPE_TAHSISLI;
		case "Halka Arz":
			return SALE_TYPE_HALKAARZ;
		case "Nitelikli Yatırımcıya Satış":
			return SALE_TYPE_NITELIKLI;
		case "Yurtdışı Satış":
			return SALE_TYPE_YD_SATIS;
		default:
			return "";
		}
	}
	
	private static String getMksSalePlace(String kapSalePlace) {
		if("Yurt İçi".equals(kapSalePlace))
			return SALE_PLACE_DOMESTIC;
		else
			return SALE_PLACE_ABROAD;
	}
	
	private static String getMksPaymentType(String kapPaymentType) {
		switch (kapPaymentType) {
		case "TL Ödemeli":
			return ODEME_TURU_TL_ODEMELI;
		case "Dövize Endeksli":
			return ODEME_TURU_DOVIZE_ENDEKSLI;
		case "Döviz Ödemeli":
			return ODEME_TURU_DOVIZ_ODEMELI;
		default:
			return "";
		}
	}
	
	private static String getMksInterestType(String kapInterestType) {
		switch (kapInterestType) {
		case "Sabit":
			return FIXED_INTEREST;
		case "Değişken":
			return VARIABLE_INTEREST;
		case "İskontolu":
			return DISCOUNTED_INTEREST;
		default:
			return "";
		}
	}
	
	@SuppressWarnings("unchecked")
	private static String getMksSecTypeCode(String kapSecTypeDesc) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<String> query = session.createQuery("select st.secTypeCode from SecType st where st.secTypeDesc = :secTypeDesc");
			query.setParameter(QUERY_PARAM_SEC_TYPE_DESC, LangUtil.toUpperCase(kapSecTypeDesc)); // With Uppercase
			query.setReadOnly(true);
			
			List<String> secTypeCodeList = query.list();
			if (!secTypeCodeList.isEmpty())
				return secTypeCodeList.get(0);
			else {
				MkkLogger.log(MkkLevel.INFO, "[ " + kapSecTypeDesc + " ] için MKS de tanımlı kıymet türü bulunamadı");
				throw new KSPException(ErrorConstants.TM522_errorCode, "Kıymet tipi tanımlı olmalıdır.");
			}
				
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return "";
	}

	@SuppressWarnings("unchecked")
	private static Member getMember(String memberTaxNo, String secTypeCode) throws KSPException {
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select mic.member                                   ");
			queryBuilder.append("  from MbrIssueClass mic, SecType st, SecClasses sc ");
			queryBuilder.append(" where mic.member.taxNo   = :taxNo                  ");
			queryBuilder.append("   and st.secClassCodeOid = sc.objid                ");
			queryBuilder.append("   and st.secTypeCode     = :secTypeCode            ");
			queryBuilder.append("   and ((sc.secClassCode = 'OST' and mic.ozelSektorBorclanmaAraci = 'Y') or (sc.secClassCode = 'VDK' and mic.vdk = 'Y')) ");
			
			Query<Member> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_TAX_NO       , memberTaxNo);
			query.setParameter(QUERY_PARAM_SEC_TYPE_CODE, secTypeCode);
			
			List<Member> mbrIdList = query.list();
			if (!mbrIdList.isEmpty())
				return mbrIdList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}
	
	private static String generateSenderRefForSwift() throws DaoException {
		return "KAP" + HibernateUtil.sequenceGenerator("SEQ_MSG_ID");
	}
	
	private static String getCurrentCouponOid(String isinOid, String faizOdemeTarihi, boolean isOST) throws KSPException {
		return isOST ? getCurrentOstCouponOid(isinOid, faizOdemeTarihi) : getCurrentVDMKCouponOid(isinOid, faizOdemeTarihi);
	}

	@SuppressWarnings("unchecked")
	private static String getCurrentOstCouponOid(String isinOid, String faizOdemeTarihi) throws KSPException {
		String couponOid = "";
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select couponDesc.ostCouponOid from DIBSCoupon couponDesc ");
			queryBuilder.append(" where couponDesc.faizOdemeTarihi = :faizOdemeTarihi  ");
			queryBuilder.append("   and couponDesc.isinOid = :isinOid  ");

			Query<String> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_FAIZ_ODEME_TARIHI, new MKKDateTime(faizOdemeTarihi).getTime());
			query.setParameter(QUERY_PARAM_ISIN_OID, isinOid);

			List<String> oidList = query.list();
			if (!oidList.isEmpty())
				couponOid = oidList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		MkkLogger.log(MkkLevel.INFO, String.format("getCurrentOstCouponOid >> couponOid [ %s ] found for isinOid [ %s ] and interestDate [ %s ]", couponOid, isinOid, faizOdemeTarihi));
		return couponOid;
	}
	
	@SuppressWarnings("unchecked")
	private static String getCurrentVDMKCouponOid(String isinOid, String faizOdemeTarihi) throws KSPException {
		String couponOid = "";
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select couponDesc.objid from VDMKCouponDesc couponDesc ");
			queryBuilder.append(" where couponDesc.faizOdemeTarihi = :faizOdemeTarihi  ");
			queryBuilder.append("   and couponDesc.isinOid = :isinOid  ");
			queryBuilder.append("   and couponDesc.opStat  = :opStat   ");
			queryBuilder.append("   and couponDesc.opType  = :opType   ");

			Query<String> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_FAIZ_ODEME_TARIHI, new MKKDateTime(faizOdemeTarihi).getTime());
			query.setParameter(QUERY_PARAM_ISIN_OID, isinOid);
			query.setParameter(QUERY_PARAM_OP_STAT , KSPConstants.OP_STAT_ONAY);
			query.setParameter(QUERY_PARAM_OP_TYPE , KSPConstants.ACTIVE);

			List<String> oidList = query.list();
			if (!oidList.isEmpty())
				couponOid = oidList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		MkkLogger.log(MkkLevel.INFO, String.format("getCurrentVDMKCouponOid >> couponOid [ %s ] found for isinOid [ %s ] and interestDate [ %s ]", couponOid, isinOid, faizOdemeTarihi));
		return couponOid;
	}
}