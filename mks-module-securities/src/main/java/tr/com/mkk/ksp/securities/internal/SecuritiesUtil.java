package tr.com.mkk.ksp.securities.internal;

import static tr.com.mkk.ksp.common.intface.KSPConstants.CREATE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.UPDATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CH_SEC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CURRENCY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CURR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DET_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DIVIDENT_COUPON_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ENDEKS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_END_SERIAL_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_EXCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_EXCH_PRICE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_GROUP_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISSUER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_KEY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_KUPUR;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_USERCODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MIC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_NOMINEE_BEARER;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PREEMTIVE_COUPON_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PRICE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEC_CLASS_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEC_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SERIES;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SERIES_GROUP;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SPAN_REF;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_START_SERIAL_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TEST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VARANT_DESC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_X_MARKET_CODE;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.generator.SequenceGenerator;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.common.orm.EngineIsinsMic;
import tr.com.mkk.ksp.common.orm.ExchangeRate;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.ksp.core.model.IsinParamMappingModel;
import tr.com.mkk.ksp.core.model.SecClassesModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.dibs.orm.DIBSCoupon;
import tr.com.mkk.ksp.instruction.orm.Balance;
import tr.com.mkk.ksp.member.orm.MbrIssueClass;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.notification.orm.ItfaSwiftNotif;
import tr.com.mkk.ksp.redemption.orm.VarantKiymetItfaDetay;
import tr.com.mkk.ksp.securities.orm.CrossListingIsin;
import tr.com.mkk.ksp.securities.orm.DDBSDesc;
import tr.com.mkk.ksp.securities.orm.Denomination;
import tr.com.mkk.ksp.securities.orm.DenominationLogs;
import tr.com.mkk.ksp.securities.orm.DibsTcmbPrice;
import tr.com.mkk.ksp.securities.orm.DistMbrsForVarantIsin;
import tr.com.mkk.ksp.securities.orm.DistressSecurityPrice;
import tr.com.mkk.ksp.securities.orm.Emtia;
import tr.com.mkk.ksp.securities.orm.EmtiaEntry;
import tr.com.mkk.ksp.securities.orm.FonCouponDesc;
import tr.com.mkk.ksp.securities.orm.FonCouponDescEntry;
import tr.com.mkk.ksp.securities.orm.FonDescEntry;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinEndeks;
import tr.com.mkk.ksp.securities.orm.IsinMicGroupCode;
import tr.com.mkk.ksp.securities.orm.IsinParamMapping;
import tr.com.mkk.ksp.securities.orm.IsinTransactionFactor;
import tr.com.mkk.ksp.securities.orm.IsinsImicsOpLog;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.LmtIssueLimit;
import tr.com.mkk.ksp.securities.orm.LmtIssueSubLimit;
import tr.com.mkk.ksp.securities.orm.Mic;
import tr.com.mkk.ksp.securities.orm.MicEndeks;
import tr.com.mkk.ksp.securities.orm.OSTCouponDesc;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;
import tr.com.mkk.ksp.securities.orm.SecClasses;
import tr.com.mkk.ksp.securities.orm.SecNomBearerState;
import tr.com.mkk.ksp.securities.orm.SecOpState;
import tr.com.mkk.ksp.securities.orm.SecType;
import tr.com.mkk.ksp.securities.orm.SecurityPrice;
import tr.com.mkk.ksp.securities.orm.SecurityPriceLog;
import tr.com.mkk.ksp.securities.orm.VDMKCouponDesc;
import tr.com.mkk.ksp.securities.orm.VarantDesc;
import tr.com.mkk.ksp.securities.orm.Xmarket;
import tr.com.mkk.ksp.securities.orm.YYFFaund;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Securities)
public class SecuritiesUtil extends SecuritiesConstants {
	
	private static final String ADDITIONAL_IDENTIFICATION_CODE_MUST_BE_DEFINED = "Ek Tanım Kodu tanımlı olmalıdır.";
	private static final String MISSING_PARAMETER_ENTERED = "Eksik parametre girildi";
	
	/**
	 * <b>Servis adi: </b>SECURITIES_GET_ISIN <br>
	 * <b>Amac: </b>isin tanımı getirilir <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>ISIN veya ISIN_OID veya ISIN_MIC_OID veya ALO_MKK_STAT veya TTSG_NO veya MBR_ID_OID veya DET_CLASS_CODE <br>
	 * <b>Output:</b>(ISIN, ISIN_OID, DET_CLASS_CODE, MBR_ID_OID, DESCRIPTION, CAPITAL, CAPITAL_CEILING, REG_VALUE) veya MBR_ID_OID veya ISIN_OID veya <b>ISIN:</b>ISIN, ISIN_OID
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_ISIN)
	public SP getIsin(SP spin) throws KSPException {
		SP spout = new SP();
		
		try {
			Session session = HibernateUtil.getSession();
			
			List<Isin> list = null;
			Isin isin = null;

			if (spin.existsKey(PARAM_KEY_ISIN)) {
				Query<Isin> query = session.createQuery("select isin from Isin as isin where isin.isin =:isin order by isin.isin");
				query.setReadOnly(true);
				query.setParameter(QUERY_PARAM_ISIN, spin.getAsString(PARAM_KEY_ISIN));
				
				list = query.list();
				
				if (!list.isEmpty()) {
					isin = list.get(0);
					
					spout.put(PARAM_KEY_ISIN, isin.getIsin());
					spout.put(PARAM_KEY_ISIN_OID, isin.getObjid());
					spout.put(PARAM_KEY_DET_CLASS_CODE, isin.getDetClassCode());
					spout.put(PARAM_KEY_MBR_ID_OID, isin.getMbrIdOid());
					spout.put(PARAM_KEY_DESCRIPTION, isin.getIsinDesc());
					spout.put(PARAM_KEY_CAPITAL, isin.getCapital());
					spout.put(PARAM_KEY_VADESI, isin.getVadesi());
					spout.put(PARAM_KEY_KIYMET_YONETICISI, isin.getKiymetYoneticisi());
					spout.put(PARAM_KEY_KIYMET_DURUMU, isin.getIsinsMics() != null ? Tools.defaultEmptyIfNull(isin.getIsinsMics().getSecStat()) : "");
					
					if (isin.getRegCapitalCeiling() != null)
						spout.put(PARAM_KEY_CAPITAL_CEILING, isin.getRegCapitalCeiling().toString());

					if (isin.getRegValue() != null)
						spout.put(PARAM_KEY_REG_VALUE, isin.getRegValue().toString());

					if (isin.getIvrCode() != null)
						spout.put(PARAM_KEY_IVR_CODE, isin.getIvrCode());
					
					spout.put(PARAM_KEY_SATIS_SEKLI, Tools.defaultEmptyIfNull(isin.getSatisSekli()));
					spout.put(PARAM_KEY_CAPITAL_TYPE, Tools.defaultEmptyIfNull(isin.getSermayeTuru()));
					spout.put(PARAM_KEY_INSTALMENT_COUNT, null != isin.getTaksitSayisi() ? isin.getTaksitSayisi().intValue() : 0);
					
					if (isin.getOdemeTuru() != null)
						spout.put(PARAM_KEY_ODEME_TURU, isin.getOdemeTuru());
					
					HibernateUtil.evict(isin);
				}
			}
			else if (spin.existsKey(PARAM_KEY_ISIN_OID)) {
				isin = session.get(Isin.class, spin.getAsString(PARAM_KEY_ISIN_OID)); 
				
				spout.put(PARAM_KEY_ISIN, isin.getIsin());
				spout.put(PARAM_KEY_ISIN_OID, isin.getObjid());
				spout.put(PARAM_KEY_DET_CLASS_CODE, isin.getDetClassCode());
				spout.put(PARAM_KEY_MBR_ID_OID, isin.getMbrIdOid());
				spout.put(PARAM_KEY_DESCRIPTION, isin.getIsinDesc()); 
				spout.put(PARAM_KEY_VADESI, isin.getVadesi());

				if (isin.getCapital() != null)
					spout.put(PARAM_KEY_CAPITAL, isin.getCapital().setScale(3, RoundingMode.DOWN).toString());

				if (isin.getRegCapitalCeiling() != null)
					spout.put(PARAM_KEY_CAPITAL_CEILING, isin.getRegCapitalCeiling().toString());

				if (isin.getRegValue() != null)
					spout.put(PARAM_KEY_REG_VALUE, isin.getRegValue().toString());

				if (isin.getIvrCode() != null)
					spout.put(PARAM_KEY_IVR_CODE, isin.getIvrCode());

				spout.put(PARAM_KEY_TAHSISLI, Tools.defaultEmptyIfNull(isin.getSatisSekli()));

				HibernateUtil.evict(isin);
			}
			else if (spin.existsKey(PARAM_KEY_ISIN_MIC_OID)) {
				IsinsMic isinMic = session.get(IsinsMic.class, spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
				
				spout.put(PARAM_KEY_MBR_ID_OID, isinMic.getIsin().getMbrIdOid());
				spout.put(PARAM_KEY_DET_CLASS_CODE, isinMic.getIsin().getDetClassCode());
				spout.put(PARAM_KEY_ISIN, isinMic.getIsin().getIsin());
				spout.put(PARAM_KEY_ISIN_OID, isinMic.getIsin().getObjid());
				spout.put(PARAM_KEY_MIC, isinMic.getMic().getMic());
				spout.put(PARAM_KEY_ISIN_DESC, isinMic.getIsin().getIsinDesc());
				spout.put(PARAM_KEY_TAHSISLI, Tools.defaultEmptyIfNull(isinMic.getIsin().getSatisSekli()));
				
				HibernateUtil.evict(isin);
			}
			else if (spin.existsKey(PARAM_KEY_ALO_MKK_STAT)) {
				Query<Isin> query = session.createQuery("select isin from Isin as isin where isin.alomkk =:alomkk");
				query.setReadOnly(true);
				query.setParameter("alomkk", spin.get(PARAM_KEY_ALO_MKK_STAT).toInteger());
				
				list = query.list();
				
				if (!list.isEmpty()) {
					isin = list.get(0);
					
					spout.put(PARAM_KEY_ISIN_OID, isin.getObjid());
					
					HibernateUtil.evict(isin);
				}
			}
			else if (spin.existsKey(PARAM_KEY_TTSG_NO)) {
				Query<Isin> query = session.createQuery("select isin from Isin as isin where isin.ttsgNo =:ttsgNo");
				query.setReadOnly(true);
				query.setParameter("ttsgNo", spin.getAsString(PARAM_KEY_TTSG_NO));
				
				list = query.list();
				
				if (!list.isEmpty()) {
					isin = list.get(0);
					
					spout.put(PARAM_KEY_ISIN_OID, isin.getObjid());
					
					HibernateUtil.evict(isin);
				}
			}
			else if (spin.existsKey(PARAM_KEY_MBR_ID_OID)) {
				Query<Isin> query = session.createQuery("select isin from Isin as isin where isin.mbrIdOid =:mbrIdOid");
				query.setReadOnly(true);
				query.setParameter(QUERY_PARAM_MBR_ID_OID, spin.getAsString(PARAM_KEY_MBR_ID_OID));
				
				list = query.list();
				
				if (!list.isEmpty()) {
					isin = list.get(0);
					
					spout.put(PARAM_KEY_ISIN_OID, isin.getObjid());
					
					HibernateUtil.evict(isin);
				}
			}

			else if (spin.existsKey(PARAM_KEY_DET_CLASS_CODE)) {
				Query<Isin> query = session.createQuery("select isin from Isin as isin where isin.detClassCode =:detClassCode order by isin.isin");
				query.setReadOnly(true);
				query.setParameter(QUERY_PARAM_DET_CLASS_CODE, spin.getAsString(PARAM_KEY_DET_CLASS_CODE));
				
				list = query.list();
				
				for (int index = 0; index < list.size(); ++index) {
					isin = list.get(index);
					
					spout.put(PARAM_KEY_ISIN, index, PARAM_KEY_ISIN, isin.getIsin());
					spout.put(PARAM_KEY_ISIN, index, PARAM_KEY_ISIN_OID, isin.getObjid());
					
					HibernateUtil.evict(isin);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * 
	 * @param yyfCode
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static YYFFaund getObjid(String yyfCode) throws KSPException {
		YYFFaund yyffAund = null;
		
		try {
			Session session = HibernateUtil.getSession();
			Query<YYFFaund> query = session.createQuery("select yyf from YYFFaund as yyf where yyf.yyfCode = :yyfCode ");
			query.setParameter("yyfCode", yyfCode);
			
			List<YYFFaund> list = query.list();
			
			if (!list.isEmpty())
				yyffAund = list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return yyffAund;
	}

	/**
	 * 
	 * @param objid
	 * @return
	 * @throws KSPException
	 */
	public static YYFFaund getYyfCode(String objid) throws KSPException {
		YYFFaund yyffAund = null;
		
		try {
			Session session = HibernateUtil.getSession();
			yyffAund = session.get(YYFFaund.class, objid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return yyffAund;
	}

	/**
	 * <b>Servis adi: </b>GET_ALO_MKK_CODES <br>
	 * <b>Amac: </b> Alo MKK Kod bilgilerini döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>-spout - EXCH_CODE,ISIN, ISIN_DESC ,IVR_CODE , ALO_MKK
	 * 
	 * @param isinMicOid
	 * @return spout çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.GET_ALO_MKK_CODES)
	public SP getAloMKKCodes(SP spin) throws KSPException {
		SP spout = new SP();

		try {
			String secClassCode = spin.getAsString(PARAM_KEY_SEC_CLASS_CODE);

			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("    select isinMic.exchCode,                            ");
			queryBuilder.append("           isinMic.isin.isin,                           ");
			queryBuilder.append("           isinMic.isin.isinDesc,                       ");
			queryBuilder.append("           isinMic.isin.ivrCode,                        ");
			queryBuilder.append("           isinMic.isin.alomkk                          ");
			
			if ("ALL".equals(secClassCode)) {
				queryBuilder.append("  from IsinsMic as isinMic    ");
			}
			else if (KSPConstants.SECURITY_CLASS_CODE_FON.equals(secClassCode)) {
				queryBuilder.append("  from IsinsMic as isinMic,                         ");
				queryBuilder.append("       SecType as st,                               ");
				queryBuilder.append("       SecClasses sc                                ");
				queryBuilder.append(" where isinMic.isin.detClassCode=st.secTypeCode     ");
				queryBuilder.append("   and sc.objid = st.secClassCodeOid                ");
				queryBuilder.append("   and sc.secClassCode = :secClassCode              ");
			}
			else {
				queryBuilder.append("  from IsinsMic as isinMic                          ");
				queryBuilder.append(" where isinMic.isin.detClassCode in (:detClassList) ");
			}

			Session session = HibernateUtil.getSession();

			if (spin.existsKey(PARAM_KEY_MBR_ID)) 
				queryBuilder.append("   and mbr.mbrId=:mbrId                             ");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());

			if (KSPConstants.SECURITY_CLASS_CODE_FON.equals(secClassCode))
				query.setParameter(QUERY_PARAM_SEC_CLASS_CODE, KSPConstants.SECURITY_CLASS_CODE_FON);
			else {
				String[] detClassList = null;
				if (KSPConstants.SECURITY_CLASS_CODE_HS.equals(secClassCode)) 
					detClassList = new String[] { KSPConstants.SECURITY_CLASS_CODE_HS };
				else if (KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL.equals(secClassCode))
					detClassList = new String[] { "PSB", "OSF", "OBB" };
				else if (KSPConstants.SECURITY_CLASS_CODE_VARANT.equals(secClassCode))
					detClassList = new String[] { "SVR", "AVR" };
				else if (KSPConstants.SECURITY_CLASS_CODE_VDK.equals(secClassCode))
					detClassList = new String[] { KSPConstants.SECURITY_CLASS_CODE_VDK };
				else if (KSPConstants.SECURITY_CLASS_CODE_DIBS.equals(secClassCode))
					detClassList = new String[] { "DT", "HB" };

				if (null != detClassList)
					query.setParameterList("detClassList", detClassList);
			}

			List<Object[]> list = query.list();
			
			for (int i = 0; i < list.size(); ++i) {
				Object[] row = list.get(i);
				
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_EXCH_CODE, Tools.defaultEmptyIfNull(row[0]));
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_CODE, Tools.defaultEmptyIfNull(row[1]));
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_DESC, Tools.defaultEmptyIfNull(row[2]));
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_IVR_CODE,  Tools.defaultEmptyIfNull(row[3]));
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ALO_MKK,   Tools.defaultEmptyIfNull(row[4]));
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_GET_ISSUER_SEC_CLASSES <br>
	 * <b>Amac: </b>Verilen tarihte ihraççıya ait kıymet sınıflarını döner <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>-DATE,ISSUER_MBR_ID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>RESULT_LIST</b>: SEC_CLASS, SEC_CLASS_DESC
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_ISSUER_SEC_CLASSES)
	public static final SP getIssuerSecClasses(SP spin) throws KSPException {
		SP spout = new SP();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;

		try {
			String date = spin.getAsStringNotFound(PARAM_KEY_DATE);
			String mbrId = spin.getAsStringNotFound(PARAM_KEY_ISSUER_MBR_ID);

			if (StringUtils.isBlank(date) || StringUtils.isBlank(mbrId))
				throw new KSPException(ErrorConstants.YT007_errorCode, MISSING_PARAMETER_ENTERED);

			conn = JdbcUtil.getConnection(KSPConstants.VERADS);

			StringBuilder sqlBuff = new StringBuilder();

			sqlBuff.append(" SELECT distinct ai.sec_class_oid,            ");
			sqlBuff.append("        sc.sec_class_code,  sc.sec_class_desc ");
			sqlBuff.append("   FROM vera.AGG_INVESTORS_IHR_01 ai,         ");
			sqlBuff.append("        vera.members m, vera.sec_classes sc   ");
			sqlBuff.append("  WHERE ai.ihr_mbr_oid=m.mbr_oid              ");
			sqlBuff.append("    and ai.sec_class_oid=sc.sec_class_oid     ");
			sqlBuff.append("    AND ai.date_oid = ?                       ");
			sqlBuff.append("    AND m.mbr_id = ?                          ");
			sqlBuff.append("    and m.record_status='A'                   ");
			sqlBuff.append("    and sc.record_status='A'                  ");

			pstmt = conn.prepareStatement(sqlBuff.toString());
			
			pstmt.setString(1, date);
			pstmt.setString(2, mbrId);

			result = pstmt.executeQuery();
			int index = 0;
			while (result.next()) {
				spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_SEC_CLASS_CODE, result.getString(2));
				spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_SEC_CLASS_DESC, result.getString(3));
				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		
		return spout;
	}

	/**
	 * SECURITIES_GET_LOCAL_FOREIGN_REGISTRATION_INFO
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_LOCAL_FOREIGN_REGISTRATION_INFO)
	public SP getLocalForeignRegistrationInfo(SP spin) throws KSPException {

		SP spout = new SP();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;

		try {
			StringBuilder queryStr = new StringBuilder();
			
			queryStr.append("   SELECT TO_DATE (date_oid, 'YYYYMMDD') tarih,                                     ");
			queryStr.append("          SUM (DECODE (foreign_flg, 'D', balance_inv)) yerli_hisse_adet,            ");
			queryStr.append("          SUM (DECODE (foreign_flg, 'D', mt_por_val_inv_rp_kf)) yerli_hisse_deger,  ");
			queryStr.append("          SUM (DECODE (foreign_flg, 'R', balance_inv)) yabanci_hisse_adet,          ");
			queryStr.append("          SUM (DECODE (foreign_flg, 'R', mt_por_val_inv_rp_kf)) yabanci_hisse_deger ");
			queryStr.append("     FROM vera.agg_yerli_yabanci_01                                                 ");
			queryStr.append("    WHERE date_oid between ? and ?                                                  ");
			queryStr.append(" GROUP BY TO_DATE (date_oid, 'YYYYMMDD')                                            ");

			conn = JdbcUtil.getConnection(KSPConstants.VERADS);
			
			pstmt = conn.prepareStatement(queryStr.toString());
			pstmt.setString(1, spin.getAsString(PARAM_KEY_START_DATE));
			pstmt.setString(2, spin.getAsString(PARAM_KEY_END_DATE));

			result = pstmt.executeQuery();
			int i = 0;
			while (result.next()) {
				spout.put(PARAM_KEY_LIST, i, "YY_TARIH", MKKDateTimeUtil.formatAsDateDot(result.getDate(1)));
				spout.put(PARAM_KEY_LIST, i, "YERLI_HISSE_ADET", result.getString(2));
				spout.put(PARAM_KEY_LIST, i, "YERLI_HISSE_DEGER", result.getString(3));
				spout.put(PARAM_KEY_LIST, i, "YABANCI_HISSE_ADET", result.getString(4));
				spout.put(PARAM_KEY_LIST, i, "YABANCI_HISSE_DEGER", result.getString(5));
				i++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_GET_MENKUL_KIYMET_BY_ILLER <br>
	 * <b>Amac: </b>Tanımlı Olan tüm IsınMic oid 'lerini getirir <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>-DATE,ISIN_TYPE,ISSUER_MBR_ID(opsiyonel) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>RESULT_LIST</b>: IL, YATIRIMCI_SAYISI, PORTFOY_DEGERI, UYRUK
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_MENKUL_KIYMET_BY_ILLER)
	public static final SP getMenkulKiymetBilgileriByIller(SP spin) throws KSPException {
		SP spout = new SP();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;

		try {
			String date = spin.getAsStringNotFound(PARAM_KEY_DATE);
			String mbrId = spin.getAsStringNotFound(PARAM_KEY_ISSUER_MBR_ID);
			String isinType = spin.getAsStringNotFound(PARAM_KEY_ISIN_TYPE);

			if (StringUtils.isBlank(date) || StringUtils.isBlank(isinType))
				throw new KSPException(ErrorConstants.YT007_errorCode, MISSING_PARAMETER_ENTERED);

			conn = JdbcUtil.getConnection(KSPConstants.VERADS);

			StringBuilder sqlBuff = new StringBuilder();

			sqlBuff.append("   SELECT A9.CITY_CODE, A9.CITY_DESC, YAT_SAY, PD ,A9.FOREIGN_FLG_DESC    ");
			sqlBuff.append("     FROM   (SELECT A1.FOREIGN_FLG_DESC, A6.CITY_DESC, A6.CITY_CODE,      ");
			sqlBuff.append("                    SUM (BALANCE_JALL * RP_CLOSING_PRICE_S2) PD           ");
			sqlBuff.append("               FROM VERA.AGG_INVESTORS_07 A1, VERA.CITIES A6              ");
			sqlBuff.append("              WHERE A1.ADRS_CITY_OID = A6.CITY_OID                        ");
			sqlBuff.append("                AND A1.DATE_OID = ?                                       ");
			sqlBuff.append("                AND EXCH_POSSIBILITY_STAT = 'E'                           ");
			sqlBuff.append("                AND A1.SEC_CLASS_CODE = ?                                 ");
			
			if (StringUtils.isNotEmpty(mbrId)) {
				sqlBuff.append("            AND A1.IHR_MBR_OID =                                      ");
				sqlBuff.append("                          (SELECT MBR_OID                             ");
				sqlBuff.append("                              FROM VERA.MEMBERS                       ");
				sqlBuff.append("                            WHERE MBR_ID = ? AND RECORD_STATUS = 'A') ");
			}
			
			sqlBuff.append("                AND A6.RECORD_STATUS = 'A'                                ");
			sqlBuff.append("           GROUP BY A1.FOREIGN_FLG_DESC, A6.CITY_DESC,A6.CITY_CODE) A8,   ");
			sqlBuff.append("            (SELECT A1.FOREIGN_FLG_DESC, A5.CITY_DESC,A5.CITY_CODE,       ");
			sqlBuff.append("                    SUM (INV_COUNT_SAKLAMA_BAKIYELI) YAT_SAY              ");
			sqlBuff.append("               FROM VERA.AGG_INVESTORS_IHR_01 A1, VERA.CITIES A5          ");
			sqlBuff.append("              WHERE A1.ADRS_CITY_OID = A5.CITY_OID                        ");
			sqlBuff.append("                AND A1.DATE_OID = ?                                       ");
			sqlBuff.append("                AND A1.SEC_CLASS_CODE = ?                                 ");
			
			if (StringUtils.isNotEmpty(mbrId)) {
				sqlBuff.append("            AND A1.IHR_MBR_OID =                                      ");
				sqlBuff.append("                            (SELECT MBR_OID                           ");
				sqlBuff.append("                               FROM VERA.MEMBERS                      ");
				sqlBuff.append("                             WHERE MBR_ID = ? AND RECORD_STATUS = 'A')");
			}
			
			sqlBuff.append("                AND A5.RECORD_STATUS = 'A'                                ");
			sqlBuff.append("           GROUP BY A1.FOREIGN_FLG,                                       ");
			sqlBuff.append("                    A1.FOREIGN_FLG_DESC,                                  ");
			sqlBuff.append("                    A1.ADRS_CITY_OID,                                     ");
			sqlBuff.append("                    A5.CITY_DESC,A5.CITY_CODE) A9                         ");
			sqlBuff.append("    WHERE A8.FOREIGN_FLG_DESC = A9.FOREIGN_FLG_DESC                       ");
			sqlBuff.append("      AND A8.CITY_DESC = A9.CITY_DESC                                     ");

			pstmt = conn.prepareStatement(sqlBuff.toString());
			
			int index = 1;
			for (int i = 1; i <= 2; i++) {
				pstmt.setString(index++, date);
				pstmt.setString(index++, isinType);

				if (StringUtils.isNotEmpty(mbrId))
					pstmt.setString(index++, mbrId);
			}

			result = pstmt.executeQuery();
			
			index = 0;
			while (result.next()) {
				spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_CITY_CODE, result.getString(1));
				spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_ADRS_CITY_DESC, result.getString(2));
				spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_YATIRIMCI_SAYISI, result.getString(3));
				spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_PIYASA_DEGERI, result.getString(4));
				spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_UYRUK, result.getString(5));
				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_GET_MENKUL_KIYMET_BY_KIMLIK_TIPI <br>
	 * <b>Amac: </b>Tanımlı Olan tüm IsınMic oid 'lerini getirir <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>-DATE,ISIN_TYPE,ISSUER_MBR_ID(opsiyonel) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>RESULT_LIST</b>: UYRUK, ADET, ADET_YUZDE, PIYASA_DEGERI, PIYASA_DEGERI_YUZDE,
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_MENKUL_KIYMET_BY_KIMLIK_TIPI)
	public static final SP getMenkulKiymetBilgileriByKimlikTipi(SP spin) throws KSPException {
		SP spout = new SP();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;

		try {
			String date = spin.getAsStringNotFound(PARAM_KEY_DATE);
			String mbrId = spin.getAsStringNotFound(PARAM_KEY_ISSUER_MBR_ID);
			String isinType = spin.getAsStringNotFound(PARAM_KEY_ISIN_TYPE);

			if (StringUtils.isBlank(date) || StringUtils.isBlank(isinType))
				throw new KSPException(ErrorConstants.YT007_errorCode, MISSING_PARAMETER_ENTERED);

			conn = JdbcUtil.getConnection(KSPConstants.VERADS);

			StringBuilder sqlBuff = new StringBuilder();

			sqlBuff.append(" SELECT A7.FOREIGN_FLG_DESC,                                                                                                ");
			sqlBuff.append("        A7.GERCEK_TUZEL,                                                                                                    ");
			sqlBuff.append("        YAT_SAY, PD                                                                                                         ");
			sqlBuff.append("   FROM (SELECT A1.FOREIGN_FLG_DESC,                                                                                        ");
			sqlBuff.append("                DECODE (A1.GERCEK_TUZEL,'R', A1.GERCEK_TUZEL_DESC, 'L',  A1.GERCEK_TUZEL_DESC, 'Diğer') GERCEK_TUZEL,       ");
			sqlBuff.append("                SUM (BALANCE_JALL * RP_CLOSING_PRICE_S2) PD                                                                 ");
			sqlBuff.append("           FROM VERA.AGG_INVESTORS_07 A1                                                                                    ");
			sqlBuff.append("          WHERE A1.DATE_OID = ?                                                                                             ");
			sqlBuff.append("            AND A1.EXCH_POSSIBILITY_STAT = 'E'                                                                              ");
			sqlBuff.append("            AND A1.SEC_CLASS_CODE = ?                                                                                       ");
			
			if (StringUtils.isNotEmpty(mbrId))
				sqlBuff.append("        AND A1.IHR_MBR_OID = (SELECT MBR_OID FROM VERA.MEMBERS WHERE MBR_ID = ? AND RECORD_STATUS = 'A')                ");
			
			sqlBuff.append("       GROUP BY A1.FOREIGN_FLG_DESC, DECODE (A1.GERCEK_TUZEL, 'R', A1.GERCEK_TUZEL_DESC, 'L', A1.GERCEK_TUZEL_DESC, 'Diğer')");
			sqlBuff.append("       ) A8,                                                                                                                ");
			
			sqlBuff.append("       (SELECT A1.FOREIGN_FLG_DESC,                                                                                         ");
			sqlBuff.append("               DECODE (A1.GERCEK_TUZEL,'R', A1.GERCEK_TUZEL_DESC, 'L', A1.GERCEK_TUZEL_DESC, 'Diğer') GERCEK_TUZEL,         ");
			sqlBuff.append("               SUM (INV_COUNT_SAKLAMA_BAKIYELI) YAT_SAY                                                                     ");
			sqlBuff.append("          FROM VERA.AGG_INVESTORS_IHR_01 A1                                                                                 ");
			sqlBuff.append("         WHERE A1.DATE_OID = ?                                                                                              ");
			sqlBuff.append("           AND A1.SEC_CLASS_CODE = ?                                                                                        ");
			
			if (StringUtils.isNotEmpty(mbrId))
				sqlBuff.append("       AND A1.IHR_MBR_OID = (SELECT MBR_OID FROM VERA.MEMBERS WHERE MBR_ID = ? AND RECORD_STATUS = 'A')                 ");
			
			sqlBuff.append("      GROUP BY A1.FOREIGN_FLG_DESC, DECODE (A1.GERCEK_TUZEL, 'R', A1.GERCEK_TUZEL_DESC, 'L', A1.GERCEK_TUZEL_DESC, 'Diğer') ");
			sqlBuff.append("      ) A7                                                                                                                  ");
			sqlBuff.append(" WHERE A8.FOREIGN_FLG_DESC = A7.FOREIGN_FLG_DESC                                                                            ");
			sqlBuff.append("   AND A8.GERCEK_TUZEL= A7.GERCEK_TUZEL                                                                                     ");

			pstmt = conn.prepareStatement(sqlBuff.toString());
			int index = 1;
			
			for (int i = 0; i < 2; i++) {
				pstmt.setString(index++, date);
				pstmt.setString(index++, isinType);

				if (StringUtils.isNotEmpty(mbrId))
					pstmt.setString(index++, mbrId);
			}

			result = pstmt.executeQuery();
			index = 0;
			while (result.next()) {
				spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_UYRUK, result.getString(1));
				spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_KIMLIK_TIPI, result.getString(2));
				spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_YATIRIMCI_SAYISI, result.getString(3));
				spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_PORTFOY_DEGERI, result.getString(4));
				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_GET_MENKUL_KIYMET_BY_UYRUK <br>
	 * <b>Amac: </b>Tanımlı Olan tüm IsınMic oid 'lerini getirir <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>-DATE,ISIN_TYPE,ISSUER_MBR_ID(opsiyonel) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>RESULT_LIST</b>: UYRUK, ADET, ADET_YUZDE, PIYASA_DEGERI, PIYASA_DEGERI_YUZDE,
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_MENKUL_KIYMET_BY_UYRUK)
	public static final SP getMenkulKiymetBilgileriByUyruk(SP spin) throws KSPException {
		SP spout = new SP();
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;

		try {
			String date = spin.getAsStringNotFound(PARAM_KEY_DATE);
			String mbrId = spin.getAsStringNotFound(PARAM_KEY_ISSUER_MBR_ID);
			String isinType = spin.getAsStringNotFound(PARAM_KEY_ISIN_TYPE);

			if (StringUtils.isBlank(date) || StringUtils.isBlank(isinType))
				throw new KSPException(ErrorConstants.YT007_errorCode, MISSING_PARAMETER_ENTERED);

			conn = JdbcUtil.getConnection(KSPConstants.VERADS);

			StringBuilder sqlBuff = new StringBuilder();

			sqlBuff.append("   SELECT A1.FOREIGN_FLG_DESC, SUM (BALANCE_JALL) \"Adet\",                                            ");
			sqlBuff.append("          RATIO_TO_REPORT (SUM (BALANCE_JALL)) OVER () * 100 \"Adet%\",                                ");
			sqlBuff.append("          SUM (BALANCE_JALL * RP_CLOSING_PRICE_S2) \"Piyasa Değeri\",                                  ");
			sqlBuff.append("          RATIO_TO_REPORT (SUM (BALANCE_JALL * RP_CLOSING_PRICE_S2) ) OVER () * 100 \"Piyasa Değeri%\" ");
			sqlBuff.append("     FROM VERA.AGG_INVESTORS_07 A1                                                                     ");
			sqlBuff.append("    WHERE A1.DATE_OID = ?                                                                              ");
			sqlBuff.append("      AND A1.EXCH_POSSIBILITY_STAT = 'E'                                                               ");
			sqlBuff.append("      AND A1.SEC_CLASS_CODE = ?                                                                        ");
		
			if (StringUtils.isNotEmpty(mbrId))
				sqlBuff.append("  AND A1.IHR_MBR_OID = (SELECT MBR_OID FROM VERA.MEMBERS WHERE MBR_ID = ? AND RECORD_STATUS = 'A') ");
			
			sqlBuff.append(" GROUP BY A1.FOREIGN_FLG, A1.FOREIGN_FLG_DESC                                                          ");

			pstmt = conn.prepareStatement(sqlBuff.toString());

			pstmt.setString(1, date);
			pstmt.setString(2, isinType);

			if (StringUtils.isNotEmpty(mbrId))
				pstmt.setString(3, mbrId);

			result = pstmt.executeQuery();
			
			int index = 0;
			while (result.next()) {
				spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_UYRUK, result.getString(1));
				spout.put(PARAM_KEY_RESULT_LIST, index, "ADET", result.getString(2));
				spout.put(PARAM_KEY_RESULT_LIST, index, "ADET_YUZDE", result.getString(3));
				spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_PIYASA_DEGERI, result.getString(4));
				spout.put(PARAM_KEY_RESULT_LIST, index, "PIYASA_DEGERI_YUZDE", result.getString(5));
				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		
		return spout;
	}

	/**
	 * SECURITIES_GET_ISINS_BY_VERA
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_ISINS_BY_VERA)
	public static final SP getIsinsByVERA(SP spin) throws KSPException {
		SP spout = new SP();
		
		boolean allIsins = spin.existsKey(PARAM_KEY_ALL_ISINS);
		String mic = spin.existsAndNotBlank(PARAM_KEY_MIC) ? spin.getAsString(PARAM_KEY_MIC) : KSPConstants.MICS_XIST;
		String isin = spin.getAsStringNotFound(PARAM_KEY_ISIN);
		String issuerCode = spin.getAsStringNotFound(PARAM_KEY_ISSUER_CODE);
		String isinDesc = spin.getAsStringNotFound(PARAM_KEY_ISIN_DESC);
		boolean isinDescPreComplete = spin.existsAndNotBlank(PARAM_KEY_ISIN_DESC_PRE_COMPLETE) ? spin.get(PARAM_KEY_ISIN_DESC_PRE_COMPLETE).toBoolean() : false;
		String secClassCode = spin.getAsStringNotFound(PARAM_KEY_SEC_CLASS_CODE);
		String exchanceCode = spin.getAsStringNotFound(PARAM_KEY_EXCHANGE_CODE);

		StringBuilder sqlStr = new StringBuilder();
		sqlStr.append("SELECT im.isin, isin_desc, exch_code, group_code, im.ihr_mbr_id,                          ");
		sqlStr.append("       mbr.mbr_title, mbr.ivr_code mbr_ivr_code, im.sec_class_code,                       ");
		sqlStr.append("       sc.sec_class_desc, im.ivr_code isin_ivr_code, im.sec_type_code,                    ");
		sqlStr.append("       st.sec_type_desc, im.alomkk, im.capital, im.series_group,im.JOINT_DECLARATION_CODE ");
		sqlStr.append("  FROM vera.isins_mics im,                                                                ");
		sqlStr.append("       vera.members mbr,                                                                  ");
		sqlStr.append("       vera.sec_classes sc,                                                               ");
		sqlStr.append("       vera.sec_types st                                                                  ");
		sqlStr.append(" WHERE sec_stat = ?                                                                       ");
		sqlStr.append("   AND mic = ?                                                                            ");
		sqlStr.append("   AND mbr.mbr_oid = im.ihr_mbr_oid                                                       ");
		sqlStr.append("   AND sc.sec_class_oid = im.sec_class_oid                                                ");
		sqlStr.append("   AND st.sec_type_oid = im.sec_type_oid                                                  ");
		sqlStr.append("   AND im.record_status = 'A'                                                             ");
		sqlStr.append("   AND sc.record_status = 'A'                                                             ");
		sqlStr.append("   AND mbr.record_status = 'A'                                                            ");
		sqlStr.append("   AND st.record_status = 'A'                                                             ");

		if (!allIsins)
			sqlStr.append("    and im.sec_class_code in (?,?) ");
		if (!"".equals(isin))
			sqlStr.append(" and im.isin = ? ");
		if (!"".equals(issuerCode))
			sqlStr.append(" and mbr.mbr_id = ? ");
		if (!"".equals(isinDesc) && !"".equals(exchanceCode))
			sqlStr.append(" and (im.isin_desc like ? or im.exch_code like ?) ");
		else if (!"".equals(isinDesc))
			sqlStr.append(" and im.isin_desc like ? ");
		else if (!"".equals(exchanceCode))
			sqlStr.append(" and im.exch_code like ? ");
		if (!"".equals(secClassCode))
			sqlStr.append(" and im.sec_class_code = ? ");

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;
		try {
			
			int paramIndex = 1;
			conn = JdbcUtil.getConnection(KSPConstants.VERADS);
			pstmt = conn.prepareStatement(sqlStr.toString());
			pstmt.setString(paramIndex++, KSPConstants.AKTIF);
			pstmt.setString(paramIndex++, mic);
			
			if (!allIsins) {
				pstmt.setString(paramIndex++, KSPConstants.SECURITY_CLASS_CODE_HS);
				pstmt.setString(paramIndex++, KSPConstants.SECURITY_CLASS_CODE_HAKLAR);
			}
			if (!"".equals(isin))
				pstmt.setString(paramIndex++, isin);
			if (!"".equals(issuerCode))
				pstmt.setString(paramIndex++, issuerCode);
			if (!"".equals(isinDesc))
				pstmt.setString(paramIndex++, (isinDescPreComplete ? "%" : "") + isinDesc + "%");
			if (!"".equals(exchanceCode))
				pstmt.setString(paramIndex++, exchanceCode + "%");
			if (!"".equals(secClassCode))
				pstmt.setString(paramIndex++, secClassCode);

			result = pstmt.executeQuery();
			
			int index = 0;
			
			while (result.next()) {
				spout.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_ISIN, result.getString(1));
				spout.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_ISIN_DESC, result.getString(2));
				spout.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_EXCHANGE_CODE, result.getString(3));
				spout.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_GROUP_CODE, result.getString(4));
				spout.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_ISSUER_ID, result.getString(5));
				spout.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_ISSUER_TITLE, result.getString(6));
				spout.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_ISSUER_IVR_CODE, result.getString(7));
				spout.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_CLASS_CODE, result.getString(8));
				spout.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_CLASS_DESC, result.getString(9));
				spout.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_IVR_CODE, result.getString(10));
				spout.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_SEC_TYPE_CODE, result.getString(11));
				spout.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_SEC_TYPE_DESC, result.getString(12));
				spout.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_ALO_MKK_CODE, result.getString(13));
				spout.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_CAPITAL, result.getBigDecimal(14));
				spout.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_SERIES_GROUP, result.getString(15));
				spout.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_JOINT_DECLARATION_CODE, result.getString(16));
				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_GET_ALL_ISINS <br>
	 * <b>Amac: </b>Tanımlı olan tüm isin_mic obj_id döndürür.. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>- <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>LIST</b>: ISIN_OID, ISIN_ALO_MKK, ISIN_CODE, ISIN_DESC
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_ALL_ISINS)
	public SP getAllIsins(SP spin) throws KSPException {
		SP spout = new SP();

		try {
			Session session = HibernateUtil.getSession();
			Query<Isin> query = session.createQuery("select isin from Isin as isin order by isin.isin");
		
			List<Isin> list = query.list();

			for (int i = 0; i < list.size(); ++i) {
				Isin isin = list.get(i);
				
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_OID, isin.getObjid());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_ALO_MKK, isin.getAlomkk());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_CODE, isin.getIsin());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_DESC, isin.getIsinDesc());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_DET_CLASS_CODE, isin.getDetClassCode());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_KIYMET_YONETICISI, isin.getKiymetYoneticisi());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_VADESI, isin.getVadesi());
				
				HibernateUtil.evict(isin);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_GET_ISINS <br>
	 * <b>Amac: </b>Girdi parametrelerine gore sistemde tanimli tum ISIN listesini detay bilgileriyle dondurur. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> (ISIN || MIC || ISSUER_CODE || ISIN_DESC || SEC_CLASS_CODE || EXCHANGE_CODE || ISIN_DESC_PRE_COMPLETE) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>[ISIN_TABLE]</b><br>
	 * ISIN, ISIN_DESC, EXCHANGE_CODE, GROUP_CODE, ISSUER_ID, ISSUER_TITLE, CLASS_CODE, CLASS_DESC
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_ISINS)
	public SP getIsins(SP sp) throws KSPException {

		String isin = sp.getAsStringNotFound(PARAM_KEY_ISIN);
		String issuerCode = sp.getAsStringNotFound(PARAM_KEY_ISSUER_CODE);
		String isinDesc = sp.getAsStringNotFound(PARAM_KEY_ISIN_DESC);
		String secClassCode = sp.getAsStringNotFound(PARAM_KEY_SEC_CLASS_CODE);
		String detClassCode = sp.getAsStringNotFound(PARAM_KEY_DET_CLASS_CODE);
		String exchanceCode = sp.getAsStringNotFound(PARAM_KEY_EXCHANGE_CODE);
		
		boolean isinDescPreComplete = sp.existsAndNotBlank(PARAM_KEY_ISIN_DESC_PRE_COMPLETE) ? sp.get(PARAM_KEY_ISIN_DESC_PRE_COMPLETE).toBoolean() : false;
		boolean allIsins = sp.existsKey(PARAM_KEY_ALL_ISINS);
		boolean allMics = sp.existsKey(PARAM_KEY_ALL_MICS);
		boolean allSecStat = sp.existsKey("ALL_SEC_STAT");

		
		StringBuilder hql = new StringBuilder();
		
		hql.append("  select im,                                                              ");
		hql.append("         secClass,                                                        ");
		hql.append("         mbr,                                                             ");
		hql.append("         secType                                                          ");
		hql.append("    from IsinsMic as im,                                                  ");
		hql.append("         SecClasses as secClass,                                          ");
		hql.append("         SecType as secType,                                              ");
		hql.append("         Member as mbr,                                                   ");
		hql.append("         MbrIssueClass micl                                               ");
		hql.append("   where im.isin.detClassCode = secType.secTypeCode                       ");
		hql.append("     and secType.secClassCodeOid = secClass.objid                         ");
		hql.append("     and im.isin.mbrIdOid = mbr.objid                                     ");
		hql.append("     and micl.member.objid = mbr.objid                                    ");
		hql.append("     and micl.test = :test                                                ");
		
		if (!allSecStat)
			hql.append(" and im.secStat = :secStat                                            ");
		if (!allMics)
			hql.append(" and im.mic.mic = :mic                                                ");
		if (!allIsins)
			hql.append(" and secClass.secClassCode in (:secClassList)                         ");
		if (StringUtils.isNotEmpty(isin))
			hql.append(" and im.isin.isin = :isin                                             ");
		if (StringUtils.isNotEmpty(issuerCode))
			hql.append(" and mbr.mbrId = :issuerCode                                          ");
		if (StringUtils.isNotEmpty(isinDesc) && StringUtils.isNotEmpty(exchanceCode))
			hql.append(" and (im.isin.isinDesc like :isinDesc or im.exchCode like :exchCode ) ");
		else if (StringUtils.isNotEmpty(exchanceCode))
			hql.append(" and im.exchCode like :exchCode                                       ");
		else if (StringUtils.isNotEmpty(isinDesc))
			hql.append(" and im.isin.isinDesc like :isinDesc                                  ");
		if (StringUtils.isNotEmpty(secClassCode))
			hql.append(" and secClass.secClassCode = :secClassCode                            ");
		if (StringUtils.isNotEmpty(detClassCode))
			hql.append(" and im.isin.detClassCode=:detClassCode                               ");
		
		hql.append(" order by im.isin.isinDesc                                                ");

		SP retSp = new SP();

		try {
			Session session = HibernateUtil.getSession();
			
			Query<Object[]> query = session.createQuery(hql.toString());

			if (!allSecStat) 
				query.setParameter(QUERY_PARAM_SEC_STAT, KSPConstants.AKTIF);
			
			query.setParameter(QUERY_PARAM_TEST, KSPConstants.HAYIR);
			if (!allMics) {
				String mic = sp.existsAndNotBlank(PARAM_KEY_MIC) ? sp.getAsString(PARAM_KEY_MIC) : KSPConstants.MICS_XIST;
				query.setParameter(QUERY_PARAM_MIC, mic);
			}
			
			String[] secClassList = new String[] { KSPConstants.SECURITY_CLASS_CODE_HS, KSPConstants.SECURITY_CLASS_CODE_HAKLAR };
			
			if (!allIsins)
				query.setParameterList(QUERY_PARAM_SEC_CLASS_LIST, secClassList);
			if (StringUtils.isNotEmpty(isin))
				query.setParameter(QUERY_PARAM_ISIN, isin);
			if (StringUtils.isNotEmpty(issuerCode))
				query.setParameter(QUERY_PARAM_ISSUER_CODE, issuerCode);
			if (StringUtils.isNotEmpty(isinDesc))
				query.setParameter(QUERY_PARAM_ISIN_DESC, (isinDescPreComplete ? "%" : "") + isinDesc + "%");
			if (StringUtils.isNotEmpty(exchanceCode))
				query.setParameter(QUERY_PARAM_EXCH_CODE, exchanceCode + "%");
			if (StringUtils.isNotEmpty(secClassCode))
				query.setParameter(QUERY_PARAM_SEC_CLASS_CODE, secClassCode);
			if (StringUtils.isNotEmpty(detClassCode))
				query.setParameter(QUERY_PARAM_DET_CLASS_CODE, detClassCode);

			List<Object[]> list = query.list();
			
			for (int index = 0; index < list.size(); index++) {
				Object[] row = list.get(index);
				IsinsMic im = (IsinsMic) row[0];
				SecClasses sc = (SecClasses) row[1];
				Member mbr = (Member) row[2];
				SecType sct = (SecType) row[3];

				retSp.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_ISIN, im.getIsin().getIsin());
				retSp.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_ISIN_DESC, im.getIsin().getIsinDesc());
				retSp.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_EXCHANGE_CODE, im.getExchCode());
				retSp.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_GROUP_CODE, im.getGroupCode());
				retSp.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_ISSUER_ID, mbr.getMbrId());
				retSp.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_ISSUER_TITLE, mbr.getTitle());
				retSp.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_SEC_TYPE_DESC, sct.getSecTypeDesc());
				retSp.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_CLASS_CODE, sc.getSecClassCode());
				retSp.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_CLASS_DESC, sc.getSecClassDesc());
				retSp.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_IVR_CODE, im.getIsin().getIvrCode());
				retSp.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_ALO_MKK, im.getIsin().getAlomkk());
				retSp.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_CAPITAL, im.getIsin().getCapital());
				retSp.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_KIYMET_YONETICISI, im.getIsin().getKiymetYoneticisi());
				retSp.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_SERMAYE_TURU, im.getIsin().getSermayeTuru());
				retSp.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_KIYMET_TURU, im.getIsin().getDetClassCode());
				retSp.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_SERMAYE_TAVANI, im.getIsin().getRegCapitalCeiling());
				retSp.put(PARAM_KEY_ISIN_TABLE, index, "YASAKLILIK_DURUMU", im.getSecBanStat());
				retSp.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_EN_AZ_ISLEM, im.getMinOpNumber());
				retSp.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_SERIES_GROUP, im.getIsin().getSeriesGroup());
				retSp.put(PARAM_KEY_ISIN_TABLE, index, PARAM_KEY_SEC_STAT, im.getSecStat());



				HibernateUtil.evict(im);
				HibernateUtil.evict(sc);
				HibernateUtil.evict(mbr);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return retSp;
	}

	/**
	 * 
	 * @param isinSelected
	 * @return
	 */
	private static StringBuilder getInvestorStatSql4AddressCountry(boolean isinSelected) {

		StringBuilder sqlBuff = new StringBuilder();
		if (!isinSelected) {
			sqlBuff.append(" SELECT   COUNTRY_DESC, SUM (BALANCE_JALL) BAKIYE,                                                    ");
			sqlBuff.append("          SUM (MT_POR_VAL_JALL_RP_KF) PORTFOY,                                                        ");
			sqlBuff.append("          SUM(INV_COUNT_BAKIYELI) YATIRIMCI_SAYISI                                                    ");
			sqlBuff.append("     FROM VERA.AGG_INVESTORS_IHR_02, VERA.COUNTRIES C                                                 ");
			sqlBuff.append("    WHERE DATE_OID =  ?                                                                               ");
			sqlBuff.append("      AND IHR_MBR_OID = (SELECT MBR_OID FROM VERA.MEMBERS WHERE MBR_ID = ?)                           ");
			sqlBuff.append("      AND SEC_CLASS_OID = (SELECT SEC_CLASS_OID FROM VERA.SEC_CLASSES WHERE SEC_CLASS_CODE = ?)       ");
			sqlBuff.append("      AND ADD_DEF_PROPERTY_OID = ?                                                                    ");
			sqlBuff.append("      AND ADRS_COUNTRY_OID<>'TR'                                                                      ");
			sqlBuff.append("      AND ADRS_COUNTRY_OID=C.COUNTRY_OID                                                              ");
			sqlBuff.append(" GROUP BY COUNTRY_DESC                                                                                ");
		}
		else {
			sqlBuff.append(" SELECT   c.COUNTRY_DESC, ");
			sqlBuff.append("          SUM (BALANCE_JALL) BAKIYE, ");
			sqlBuff.append("          SUM (BALANCE_JALL*RP_CLOSING_PRICE_S2) PORTFOY, ");
			sqlBuff.append("          SUM(INV_COUNT_BAKIYELI) YATIRIMCI_SAYISI, im.ISIN, im.EXCH_CODE, im.GROUP_CODE, im.IVR_CODE ");
			sqlBuff.append("     FROM VERA.AGG_INVESTORS_08 ai8, VERA.COUNTRIES C, VERA.ISINS_MICS im                             ");
			sqlBuff.append("    WHERE DATE_OID = ?                                                                                ");
			sqlBuff.append("      AND ai8.IHR_MBR_OID = (SELECT MBR_OID FROM VERA.MEMBERS WHERE MBR_ID = ?)                       ");
			sqlBuff.append("      AND ai8.SEC_CLASS_OID = (SELECT SEC_CLASS_OID FROM VERA.SEC_CLASSES WHERE SEC_CLASS_CODE = ?)   ");
			sqlBuff.append("      AND ai8.ADD_DEF_PROPERTY_OID = ?                                                                ");
			sqlBuff.append("      AND ai8.ISIN_MIC_OID = im.ISIN_MIC_OID                                                          ");
			sqlBuff.append("      AND ai8.ISIN_MIC_OID = (SELECT ISIN_MIC_OID FROM VERA.ISINS_MICS WHERE ISIN=?)                  ");
			sqlBuff.append("      AND ai8.ADRS_COUNTRY_OID<>'TR'                                                                  ");
			sqlBuff.append("      AND ai8.ADRS_COUNTRY_OID=C.COUNTRY_OID                                                          ");
			sqlBuff.append("      AND im.RECORD_STATUS = 'A'                                                                      ");
			sqlBuff.append(" GROUP BY c.COUNTRY_DESC, im.ISIN, im.EXCH_CODE, im.GROUP_CODE, im.IVR_CODE                           ");
		}
		return sqlBuff;
	}

	/**
	 * 
	 * @param isinSelected
	 * @return
	 */
	private static StringBuilder getInvestorStatSql4NationalityCountry(boolean isinSelected) {
		StringBuilder sqlBuff = new StringBuilder();
		
		if (!isinSelected) {
			sqlBuff.append(" SELECT   country_desc, SUM (BALANCE_JALL) BAKIYE,                                                    ");
			sqlBuff.append("          SUM (MT_POR_VAL_JALL_RP_KF) PORTFOY,                                                        ");
			sqlBuff.append("          SUM(INV_COUNT_BAKIYELI) YATIRIMCI_SAYISI                                                    ");
			sqlBuff.append("     FROM VERA.AGG_INVESTORS_IHR_02, VERA.COUNTRIES C                                                 ");
			sqlBuff.append("    WHERE DATE_OID = ?                                                                                ");
			sqlBuff.append("      AND IHR_MBR_OID = (SELECT MBR_OID FROM VERA.MEMBERS WHERE MBR_ID = ?)                           ");
			sqlBuff.append("      AND SEC_CLASS_OID = (SELECT SEC_CLASS_OID FROM VERA.SEC_CLASSES WHERE SEC_CLASS_CODE = ? )      ");
			sqlBuff.append("      AND ADD_DEF_PROPERTY_OID = ?                                                                    ");
			sqlBuff.append("      AND INV_COUNTRY_OID<>'TR'                                                                       ");
			sqlBuff.append("      AND INV_COUNTRY_OID=C.COUNTRY_OID                                                               ");
			sqlBuff.append(" GROUP BY country_desc	                                                                              ");
		}
		else {
			sqlBuff.append(" SELECT   c.COUNTRY_DESC,                                                                             ");
			sqlBuff.append("          SUM (BALANCE_JALL) BAKIYE,                                                                  ");
			sqlBuff.append("          SUM (BALANCE_JALL*RP_CLOSING_PRICE_S2) PORTFOY,                                             ");
			sqlBuff.append("          SUM(INV_COUNT_BAKIYELI) YATIRIMCI_SAYISI ,im.ISIN, im.EXCH_CODE, im.GROUP_CODE, im.IVR_CODE ");
			sqlBuff.append("     FROM VERA.AGG_INVESTORS_08 ai8, VERA.COUNTRIES C, VERA.ISINS_MICS im                             ");
			sqlBuff.append("    WHERE ai8.DATE_OID = ?                                                                            ");
			sqlBuff.append("      AND ai8.IHR_MBR_OID = (SELECT MBR_OID FROM VERA.MEMBERS WHERE MBR_ID = ?)                       ");
			sqlBuff.append("      AND ai8.SEC_CLASS_OID = (SELECT SEC_CLASS_OID FROM VERA.SEC_CLASSES WHERE SEC_CLASS_CODE = ?)   ");
			sqlBuff.append("      AND ai8.ADD_DEF_PROPERTY_OID = ?                                                                ");
			sqlBuff.append("      AND ai8.ISIN_MIC_OID = (SELECT ISIN_MIC_OID FROM VERA.ISINS_MICS WHERE ISIN=?)                  ");
			sqlBuff.append("      AND ai8.ISIN_MIC_OID = im.ISIN_MIC_OID                                                          ");
			sqlBuff.append("      AND ai8.NUF_KAYIT_COUNTRY_OID<>'TR'                                                             ");
			sqlBuff.append("      AND ai8.NUF_KAYIT_COUNTRY_OID=C.COUNTRY_OID                                                     ");
			sqlBuff.append("      AND im.RECORD_STATUS = 'A'                                                                      ");
			sqlBuff.append(" GROUP BY c.COUNTRY_DESC,im.ISIN, im.EXCH_CODE, im.GROUP_CODE, im.IVR_CODE                            ");
		}
		
		return sqlBuff;
	}

	/**
	 * 
	 * @param isinSelected
	 * @return
	 */
	private static StringBuilder getInvestorStatSql4City(boolean isinSelected) {
		StringBuilder sqlBuff = new StringBuilder();
		
		if (!isinSelected) {
			sqlBuff.append(" SELECT   CITY_DESC, SUM (BALANCE_JALL) BAKIYE,                                                        ");
			sqlBuff.append("          SUM (MT_POR_VAL_JALL_RP_KF) PORTFOY,                                                         ");
			sqlBuff.append("          SUM(INV_COUNT_BAKIYELI) YATIRIMCI_SAYISI                                                     ");
			sqlBuff.append("     FROM VERA.AGG_INVESTORS_IHR_02, VERA.CITIES C                                                     ");
			sqlBuff.append("    WHERE DATE_OID = ?                                                                                 ");
			sqlBuff.append("      AND IHR_MBR_OID = (SELECT MBR_OID FROM VERA.MEMBERS WHERE MBR_ID = ?)                            ");
			sqlBuff.append("      AND SEC_CLASS_OID = (SELECT SEC_CLASS_OID FROM VERA.SEC_CLASSES WHERE SEC_CLASS_CODE = ? )       ");
			sqlBuff.append("      AND ADD_DEF_PROPERTY_OID = ?                                                                     ");
			sqlBuff.append("      AND ADRS_COUNTRY_OID='TR'                                                                        ");
			sqlBuff.append("      AND ADRS_CITY_OID=C.CITY_OID                                                                     ");
			sqlBuff.append(" GROUP BY CITY_DESC                                                                                    ");
		}
		else {
			sqlBuff.append(" SELECT   CITY_DESC,SUM (BALANCE_JALL) BAKIYE,                                                         ");
			sqlBuff.append("          SUM (BALANCE_JALL*RP_CLOSING_PRICE_S2) PORTFOY,                                              ");
			sqlBuff.append("          SUM(INV_COUNT_BAKIYELI) YATIRIMCI_SAYISI,                                                    ");
			sqlBuff.append("          im.ISIN, im.EXCH_CODE, im.GROUP_CODE, im.IVR_CODE                                            ");
			sqlBuff.append("     FROM VERA.AGG_INVESTORS_08 ai8, VERA.CITIES C,  VERA.ISINS_MICS im                                ");
			sqlBuff.append("    WHERE ai8.DATE_OID = ?                                                                             ");
			sqlBuff.append("      AND ai8.IHR_MBR_OID = (SELECT MBR_OID FROM VERA.MEMBERS WHERE MBR_ID = ?)                        ");
			sqlBuff.append("      AND ai8.SEC_CLASS_OID = (SELECT SEC_CLASS_OID FROM VERA.SEC_CLASSES WHERE SEC_CLASS_CODE = ?)    ");
			sqlBuff.append("      AND ai8.ADD_DEF_PROPERTY_OID = ?                                                                 ");
			sqlBuff.append("      AND ai8.ISIN_MIC_OID = im.ISIN_MIC_OID                                                           ");
			sqlBuff.append("      AND ai8.ISIN_MIC_OID = (SELECT ISIN_MIC_OID FROM VERA.ISINS_MICS WHERE ISIN=?)                   ");
			sqlBuff.append("      AND ai8.ADRS_COUNTRY_OID='TR'                                                                    ");
			sqlBuff.append("      AND ai8.ADRS_CITY_OID=C.CITY_OID                                                                 ");
			sqlBuff.append("      AND im.RECORD_STATUS = 'A'                                                                       ");
			sqlBuff.append(" GROUP BY c.CITY_DESC, im.ISIN, im.EXCH_CODE, im.GROUP_CODE, im.IVR_CODE                               ");
		}
		
		return sqlBuff;
	}

	/**
	 * 
	 * @param isinSelected
	 * @param foreignFlag
	 * @return
	 */
	private static StringBuilder getInvestorStatSql4IdentityType(boolean isinSelected, boolean foreignFlag) {
		StringBuilder sqlBuff = new StringBuilder();
		
		if (!isinSelected) {
			sqlBuff.append("     SELECT                                                                                         ");
			
			if(!foreignFlag)
				sqlBuff.append("      gercek_tuzel_desc,                                                                        ");
			else
				sqlBuff.append("      foreign_flg_desc,                                                                         ");
			
			sqlBuff.append(" 		  SUM (balance_jall) bakiye,                                                                ");
			sqlBuff.append("          SUM (mt_por_val_jall_rp_kf) portfoy,                                                      ");
			sqlBuff.append("          SUM (inv_count_bakiyeli) yatirimci_sayisi                                                 ");
			sqlBuff.append("     FROM vera.agg_investors_ihr_02                                                                 ");
			sqlBuff.append("    WHERE date_oid = ?                                                                              ");
			sqlBuff.append("      AND ihr_mbr_oid = (SELECT mbr_oid FROM vera.members WHERE mbr_id = ?)                         ");
			sqlBuff.append("      AND sec_class_oid = (SELECT sec_class_oid FROM vera.sec_classes WHERE sec_class_code = ?)     ");
			sqlBuff.append("      AND add_def_property_oid = ? "); 
			sqlBuff.append(" GROUP BY                                                                                           ");
			
			if(!foreignFlag)
				sqlBuff.append("      gercek_tuzel_desc                                                                         ");
			else
				sqlBuff.append("      foreign_flg_desc                                                                          ");
		}
		else {
			sqlBuff.append("    SELECT                                                                                          ");
			
			if(!foreignFlag)
				sqlBuff.append("      gercek_tuzel_desc,                                                                        ");
			else
				sqlBuff.append("      foreign_flg_desc,                                                                         ");
			
			sqlBuff.append(" 		  SUM (balance_jall) bakiye,                                                                ");
			sqlBuff.append("          SUM (balance_jall * rp_closing_price_s2) portfoy, ");
			sqlBuff.append("          SUM (inv_count_bakiyeli) yatirimci_sayisi, ");
			sqlBuff.append("          im.isin, im.exch_code, im.group_code, im.ivr_code ");
			sqlBuff.append("     FROM vera.agg_investors_08 ai8, vera.isins_mics im ");
			sqlBuff.append("    WHERE ai8.date_oid = ?  ");
			sqlBuff.append("      AND ai8.ihr_mbr_oid = (SELECT mbr_oid FROM vera.members WHERE mbr_id = ?) ");
			sqlBuff.append("      AND ai8.sec_class_oid = (SELECT sec_class_oid FROM vera.sec_classes WHERE sec_class_code = ? )");
			sqlBuff.append("      AND ai8.add_def_property_oid = ?                                                              ");
			sqlBuff.append("      AND ai8.isin_mic_oid = im.isin_mic_oid                                                        ");
			sqlBuff.append("      AND ai8.isin_mic_oid = (SELECT isin_mic_oid FROM vera.isins_mics WHERE isin = ?)              ");
			sqlBuff.append("      AND im.record_status = 'A'                                                                    ");
			sqlBuff.append(" GROUP BY                                                                                           ");
			
			if(!foreignFlag)
				sqlBuff.append("      gercek_tuzel_desc,                                                                         ");
			else
				sqlBuff.append("      foreign_flg_desc,                                                                          ");
			
			sqlBuff.append(" 		  im.isin,im.exch_code, im.group_code, im.ivr_code                                           ");
		}
		
		return sqlBuff;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_GET_INVESTOR_STATS <br>
	 * <b>Amac: </b>Portal yatırımcı istatistik raporları için veri getirir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> -DATE,ISSUER_MBR_ID,ISIN_TYPE,ADD_DEF_CODE,ISIN(optional),TYPE(optional): 1-Adress Country,2-Nationality Country <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>RESULT_LIST</b>: COUNTRY|CITY,BALANCE,PORTFOLIO_VALUE,INVESTOR_COUNT,ISIN,EXCHANGE_CODE, GROUP_CODE,IVR_CODE
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_INVESTOR_STATS)
	public SP getInvestorStats(SP spin) throws KSPException {
		SP spout = new SP();
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;

		try {
			String date = spin.getAsStringNotFound(PARAM_KEY_DATE);
			String mbrId = spin.getAsStringNotFound(PARAM_KEY_ISSUER_MBR_ID);
			String isinType = spin.getAsStringNotFound(PARAM_KEY_ISIN_TYPE);
			String isin = spin.getAsStringNotFound(PARAM_KEY_ISIN);
			String addDefCode = spin.getAsStringNotFound(PARAM_KEY_ADD_DEF_CODE);
			
			String processType = spin.existsKey(PARAM_KEY_TYPE) ? spin.getAsString(PARAM_KEY_TYPE) : "1";
			boolean isinSelected = StringUtils.isNotEmpty(isin);

			if (StringUtils.isBlank(date) || StringUtils.isBlank(isinType) || StringUtils.isBlank(mbrId) || StringUtils.isBlank(addDefCode))
				throw new KSPException(ErrorConstants.YT007_errorCode, MISSING_PARAMETER_ENTERED);

			conn = JdbcUtil.getConnection(KSPConstants.VERADS);

			StringBuilder sqlBuff = new StringBuilder();

			if ("1".equals(processType))// Adres Ülke
				sqlBuff = getInvestorStatSql4AddressCountry(isinSelected);
			else if ("2".equals(processType))// Uyruk Ülke
				sqlBuff = getInvestorStatSql4NationalityCountry(isinSelected);
			else if ("3".equals(processType))// İl bazında
				sqlBuff = getInvestorStatSql4City(isinSelected);
			else if ("4".equals(processType))// kimlik tipi bazında
				sqlBuff = getInvestorStatSql4IdentityType(isinSelected, false);
			else if ("5".equals(processType))// uyruk bazında
				sqlBuff = getInvestorStatSql4IdentityType(isinSelected, true);
			else
				throw new IllegalArgumentException("Invalid Type information");

			pstmt = conn.prepareStatement(sqlBuff.toString());
			int columnIndex = 1;
			pstmt.setString(columnIndex++, date);
			pstmt.setString(columnIndex++, mbrId);
			pstmt.setString(columnIndex++, isinType);
			pstmt.setString(columnIndex++, addDefCode);
			
			if (isinSelected)
				pstmt.setString(columnIndex++, isin);

			result = pstmt.executeQuery();
			int index = 0;
			
			while (result.next()) {
				
				if ("5".equals(processType))
					spout.put(PARAM_KEY_RESULT_LIST, index, "FOREIGN_FLG", result.getString(1));
				else if ("4".equals(processType))
					spout.put(PARAM_KEY_RESULT_LIST, index, "IDENTITY_TYPE", result.getString(1));
				else
					spout.put(PARAM_KEY_RESULT_LIST, index, "3".equals(processType) ? "CITY" : PARAM_KEY_COUNTRY, result.getString(1));
				
				spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_BALANCE, result.getString(2));
				spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_PORTFOLIO_VALUE, result.getString(3));
				spout.put(PARAM_KEY_RESULT_LIST, index, "INVESTOR_COUNT", result.getString(4));
				
				if (isinSelected) {
					spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_ISIN, result.getString(5));
					spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_EXCHANGE_CODE, result.getString(6));
					spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_GROUP_CODE, result.getString(7));
					spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_IVR_CODE, result.getString(8));
				}
				
				index++;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		return spout;
	}

	/**
	 * 
	 * @param isinSelected
	 * @param dailySelected
	 * @param days
	 * @return
	 */
	private static StringBuilder getInvestorStatSql4AddressCountry(boolean isinSelected, boolean dailySelected, String days) {
		StringBuilder sqlBuff = new StringBuilder();
		
		sqlBuff.append("  SELECT DATE_OID,                                ");
		sqlBuff.append("         ISIN,                                    ");
		sqlBuff.append("         COUNTRY_DESC,                            ");
		sqlBuff.append("         SUM( BALANCE_JALL* RP_CLOSING_PRICE_S2 ) ");
		sqlBuff.append("    FROM VERA.AGG_INVESTORS_07 a1,                ");
		sqlBuff.append("         vera.countries a2                        ");
		sqlBuff.append("   WHERE a1.ADRS_COUNTRY_OID=a2.COUNTRY_OID       ");
		
		if (dailySelected)
			sqlBuff.append(" AND DATE_OID BETWEEN  ? AND ?                ");
		else
			sqlBuff.append(" AND DATE_OID IN ( " + days + " )             ");
		
		sqlBuff.append("     AND SEC_CLASS_CODE =?                        ");
		
		if (isinSelected)
			sqlBuff.append(" AND ISIN           = ?                       ");
		
		sqlBuff.append("     AND IHR_MBR_OID IN                           ");
		sqlBuff.append("                      ( SELECT MBR_OID            ");
		sqlBuff.append("                          FROM VERA.MEMBERS       ");
		sqlBuff.append("                         WHERE MBR_ID=?           ");
		sqlBuff.append("                      )                           ");
		sqlBuff.append(" GROUP BY DATE_OID, ISIN, COUNTRY_DESC            ");
		
		return sqlBuff;
	}

	/**
	 * 
	 * @param isinSelected
	 * @param dailySelected
	 * @param days
	 * @return
	 */
	private static StringBuilder getInvestorStatSql4NationalityCountry(boolean isinSelected, boolean dailySelected, String days) {
		StringBuilder sqlBuff = new StringBuilder();
		
		sqlBuff.append("   SELECT DATE_OID,                                  ");
		sqlBuff.append("          ISIN,                                      ");
		sqlBuff.append("          COUNTRY_DESC,                              ");
		sqlBuff.append("          SUM ( BALANCE_JALL* RP_CLOSING_PRICE_S2 )  ");
		sqlBuff.append("     FROM VERA.AGG_INVESTORS_07 a1,                  ");
		sqlBuff.append("          vera.countries a2                          ");
		sqlBuff.append("    WHERE a1.NUF_KAYIT_COUNTRY_OID=a2.COUNTRY_OID    ");
		
		if (dailySelected)
			sqlBuff.append("  AND DATE_OID BETWEEN  ? AND ?                  ");
		else
			sqlBuff.append("  AND DATE_OID IN ( " + days + " )               ");
		
		sqlBuff.append("      AND SEC_CLASS_CODE =?                          ");
		
		if (isinSelected)
			sqlBuff.append("  AND ISIN           = ?                         ");
		
		sqlBuff.append("      AND IHR_MBR_OID IN                             ");
		sqlBuff.append("                       ( SELECT MBR_OID              ");
		sqlBuff.append("                           FROM VERA.MEMBERS         ");
		sqlBuff.append("                          WHERE MBR_ID=?             ");
		sqlBuff.append("                       )                             ");
		sqlBuff.append(" GROUP BY DATE_OID, ISIN, COUNTRY_DESC               ");
		
		return sqlBuff;
	}

	/**
	 * 
	 * @param isinSelected
	 * @param dailySelected
	 * @param days
	 * @return
	 */
	private static StringBuilder getInvestorStatSql4City(boolean isinSelected, boolean dailySelected, String days) {
		StringBuilder sqlBuff = new StringBuilder();
		
		sqlBuff.append("  SELECT DATE_OID,                                  ");
		sqlBuff.append("         ISIN,                                      ");
		sqlBuff.append("         CITY_DESC,                                 ");
		sqlBuff.append("         SUM ( BALANCE_JALL* RP_CLOSING_PRICE_S2 )  ");
		sqlBuff.append("    FROM VERA.AGG_INVESTORS_07 a1, vera.cities a2   ");
		sqlBuff.append("   WHERE a1.ADRS_CITY_OID=a2.CITY_OID               ");
		
		if (dailySelected)
			sqlBuff.append(" AND DATE_OID BETWEEN  ? AND ?                  ");
		else
			sqlBuff.append(" AND DATE_OID IN ( " + days + " )               ");
		
		sqlBuff.append("     AND SEC_CLASS_CODE =?                          ");
		if (isinSelected)
			sqlBuff.append(" AND ISIN           =  ?                        ");
		
		sqlBuff.append("     AND  a1.ADRS_COUNTRY_OID ='TR'                 ");
		sqlBuff.append("     AND IHR_MBR_OID IN                             ");
		sqlBuff.append("                        ( SELECT MBR_OID            ");
		sqlBuff.append("                            FROM VERA.MEMBERS       ");
		sqlBuff.append("                           WHERE MBR_ID=?           ");
		sqlBuff.append("                         )                          ");
		sqlBuff.append(" GROUP BY DATE_OID, ISIN, CITY_DESC                 ");
		
		return sqlBuff;
	}

	/**
	 * 
	 * @param isinSelected
	 * @param dailySelected
	 * @param days
	 * @return
	 */
	private static StringBuilder getInvestorStatSql4IdentityType(boolean isinSelected, boolean dailySelected, String days) {
		StringBuilder sqlBuff = new StringBuilder();

		sqlBuff.append(" SELECT A.DATE_OID, A.ISIN, FOREIGN_FLG_DESC, GERCEK_TUZEL_DESC, PORTFOY,                     ");
		sqlBuff.append("        B.MARKET_CAPITALIZATION,C.MARKET_CAPITALIZATION IH_MARKET_CAPITALIZATION              ");
		sqlBuff.append("   FROM ( SELECT A1.DATE_OID, A1.ISIN, A1.IHR_MBR_OID,FOREIGN_FLG_DESC, GERCEK_TUZEL_DESC,    ");
		sqlBuff.append("                 SUM (BALANCE_JALL * A1.RP_CLOSING_PRICE_S2) PORTFOY                          ");
		sqlBuff.append("            FROM VERA.AGG_INVESTORS_07 A1                                                     ");
		
		if (dailySelected)
			sqlBuff.append("       WHERE A1.DATE_OID BETWEEN ? AND ?                                                  ");
		else
			sqlBuff.append(" 	   WHERE A1.DATE_OID IN ( " + days + " )                                              ");
		
		sqlBuff.append("             AND A1.SEC_CLASS_OID = ( SELECT SEC_CLASS_OID                                    ");
		sqlBuff.append("                                        FROM VERA.SEC_CLASSES                                 ");
		sqlBuff.append("                                       WHERE SEC_CLASS_CODE = ? )                             ");
		
		if (isinSelected)
			sqlBuff.append(" 		  AND A1.ISIN           =   ?                                                     ");
		
		sqlBuff.append("              AND A1.IHR_MBR_OID IN ( SELECT MBR_OID                                          ");
		sqlBuff.append("                                        FROM VERA.MEMBERS                                     ");
		sqlBuff.append("                                       WHERE MBR_ID = ? )                                     ");
		sqlBuff.append("         GROUP BY A1.DATE_OID, A1.ISIN,A1.IHR_MBR_OID, FOREIGN_FLG_DESC, GERCEK_TUZEL_DESC    ");
		sqlBuff.append("        ) A,                                                                                  ");
		sqlBuff.append("        ( SELECT DATE_OID, ISIN, IHR_MBR_OID,MARKET_CAPITALIZATION                            ");
		sqlBuff.append("            FROM VERA.AGG_ISIN_01 A2                                                          ");
		
		if (dailySelected)
			sqlBuff.append("       WHERE DATE_OID BETWEEN ? AND ?                                                     ");
		else
			sqlBuff.append(" 	   WHERE DATE_OID IN ( " + days + " )                                                 ");
		
		sqlBuff.append("             AND SEC_CLASS_CODE = ?                                                           ");
		
		if (isinSelected)
			sqlBuff.append(" 		 AND ISIN           =   ?                                                         ");
		
		sqlBuff.append("             AND IHR_MBR_OID IN ( SELECT MBR_OID                                              ");
		sqlBuff.append("                                   FROM VERA.MEMBERS                                          ");
		sqlBuff.append("                                  WHERE MBR_ID = ? )                                          ");
		sqlBuff.append("        ) B,                                                                                  ");
		sqlBuff.append("        ( SELECT DATE_OID, IHR_MBR_OID, SUM(MARKET_CAPITALIZATION) MARKET_CAPITALIZATION      ");
		sqlBuff.append("            FROM VERA.AGG_ISIN_01 A2                                                          ");
		
		if (dailySelected)
			sqlBuff.append("       WHERE DATE_OID BETWEEN ? AND ?                                                     ");
		else
			sqlBuff.append(" 	   WHERE DATE_OID IN ( " + days + " )                                                 ");
		
		sqlBuff.append("             AND SEC_CLASS_CODE = ?                                                           ");
		
		if (isinSelected)
			sqlBuff.append(" 		 AND ISIN           =   ?                                                         ");
		
		sqlBuff.append("             AND IHR_MBR_OID IN ( SELECT MBR_OID                                              ");
		sqlBuff.append("                                    FROM VERA.MEMBERS                                         ");
		sqlBuff.append("                                   WHERE MBR_ID = ? )                                         ");
		sqlBuff.append("        GROUP BY DATE_OID,IHR_MBR_OID                                                         ");
		sqlBuff.append("        ) C                                                                                   ");
		sqlBuff.append("  WHERE A.DATE_OID = B.DATE_OID                                                               ");
		sqlBuff.append("    AND A.ISIN = B.ISIN                                                                       ");
		sqlBuff.append("    AND A.IHR_MBR_OID=B.IHR_MBR_OID                                                           ");
		sqlBuff.append("    AND A.IHR_MBR_OID=C.IHR_MBR_OID                                                           ");
		sqlBuff.append("    AND B.DATE_OID=C.DATE_OID                                                                 ");

		return sqlBuff;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_GET_INVESTOR_STATS_BY_ISIN <br>
	 * <b>Amac: </b>İlgili ihraççı için vera'dan kıymet bazında yatırımcı istatistiklerini ülke ya da il bazında getirir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> -DATE1,DATE2,ISSUER_MBR_ID,ISIN_TYPE,ISIN(optional),TYPE(optional):1- Adress Country,2-Nationality Country,3-City <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>RESULT_LIST</b>: DATE,ISIN,COUNTRY|CITY,PORTFOLIO_VALUE
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_INVESTOR_STATS_BY_ISIN)
	public static final SP getInvestorStatsByIsin(SP spin) throws KSPException {
		SP spout = new SP();
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet result = null;

		try {
			String date1 = spin.getAsStringNotFound(PARAM_KEY_DATE1);
			String date2 = spin.getAsStringNotFound(PARAM_KEY_DATE2);
			String mbrId = spin.getAsStringNotFound(PARAM_KEY_ISSUER_MBR_ID);
			String isinType = spin.getAsStringNotFound(PARAM_KEY_ISIN_TYPE);
			String isin = spin.getAsStringNotFound(PARAM_KEY_ISIN);
			String processType = spin.existsKey(PARAM_KEY_TYPE) ? spin.getAsString(PARAM_KEY_TYPE) : "1";
			
			boolean dailySelected = spin.existsKey(PARAM_KEY_DAILY_SELECTED) ? spin.get(PARAM_KEY_DAILY_SELECTED).toBoolean() : true;
			boolean isinSelected = StringUtils.isNotEmpty(isin);

			if (StringUtils.isBlank(date1) || StringUtils.isBlank(date2) || StringUtils.isBlank(isinType) || StringUtils.isBlank(mbrId))
				throw new KSPException(ErrorConstants.YT007_errorCode, MISSING_PARAMETER_ENTERED);

			conn = JdbcUtil.getConnection(KSPConstants.VERADS);

			StringBuilder sqlBuff = new StringBuilder();

			String dateIntervals = null;
			
			if (!dailySelected)
				dateIntervals = MKKDateTimeUtil.getDaysofMonth(date1, date2);

			if ("1".equals(processType))// Adres Ülke
				sqlBuff = getInvestorStatSql4AddressCountry(isinSelected, dailySelected, dateIntervals);
			else if ("2".equals(processType))// Uyruk Ülke
				sqlBuff = getInvestorStatSql4NationalityCountry(isinSelected, dailySelected, dateIntervals);
			else if ("3".equals(processType)) // İl bazında
				sqlBuff = getInvestorStatSql4City(isinSelected, dailySelected, dateIntervals);
			else if ("4".equals(processType)) // kimlik tipi bazında
				sqlBuff = getInvestorStatSql4IdentityType(isinSelected, dailySelected, dateIntervals);
			else
				throw new IllegalArgumentException("Invalid Type information");

			pstmt = conn.prepareStatement(sqlBuff.toString());
			
			int columnIndex = 1;
			
			if (dailySelected) {
				pstmt.setString(columnIndex++, date1);
				pstmt.setString(columnIndex++, date2);
			}
			
			pstmt.setString(columnIndex++, isinType);
			
			if (StringUtils.isNotEmpty(isin))
				pstmt.setString(columnIndex++, isin);
			
			pstmt.setString(columnIndex++, mbrId);

			if ("4".equals(processType)) {
				
				if (dailySelected) {
					pstmt.setString(columnIndex++, date1);
					pstmt.setString(columnIndex++, date2);
				}
				
				pstmt.setString(columnIndex++, isinType);
				
				if (StringUtils.isNotEmpty(isin))
					pstmt.setString(columnIndex++, isin);
				
				pstmt.setString(columnIndex++, mbrId);

				if (dailySelected) {
					pstmt.setString(columnIndex++, date1);
					pstmt.setString(columnIndex++, date2);
				}
				
				pstmt.setString(columnIndex++, isinType);
				
				if (StringUtils.isNotEmpty(isin))
					pstmt.setString(columnIndex++, isin);
				
				pstmt.setString(columnIndex++, mbrId);
			}

			result = pstmt.executeQuery();
			int index = 0;
			
			while (result.next()) {
				spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_DATE, result.getString(1));
				spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_ISIN, result.getString(2));
				
				if (!"4".equals(processType)) {
					if ("3".equals(processType)) {
						spout.put(PARAM_KEY_RESULT_LIST, index, "CITY", result.getString(3));
						spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_COUNTRY, "Türkiye");
					}
					else
						spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_COUNTRY, result.getString(3));
					
					spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_PORTFOLIO_VALUE, result.getString(4));
				}
				else {
					spout.put(PARAM_KEY_RESULT_LIST, index, "FOREIGN_FLG", result.getString(3));
					spout.put(PARAM_KEY_RESULT_LIST, index, "IDENTITY_TYPE", result.getString(4));
					spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_PORTFOLIO_VALUE, result.getString(5));
					spout.put(PARAM_KEY_RESULT_LIST, index, "MARKET_CAPITAL", result.getString(6));
					spout.put(PARAM_KEY_RESULT_LIST, index, "IH_MARKET_CAPITAL", result.getString(7));
				}
				
				SP imSP = new SP();
				imSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
				imSP.put(PARAM_KEY_ISIN, spout.getAsString(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_ISIN));
				imSP = ServiceExecuter.executeInNewTx(imSP);
				
				if (!imSP.isEmpty()) {
					spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_EXCHANGE_CODE, imSP.get(PARAM_KEY_ISIN_MIC, 0, PARAM_KEY_EXCH_CODE));
					spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_GROUP_CODE, imSP.get(PARAM_KEY_ISIN_MIC, 0, PARAM_KEY_GROUP_CODE));
					spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_ISIN_DESC, imSP.get(PARAM_KEY_ISIN_MIC, 0, PARAM_KEY_ISIN_DESC));
				}
				
				index++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(pstmt);
			JdbcUtil.close(conn);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: </b>GET_ISINS_BY_EXCHANGE_CODE <br>
	 * <b>Amac: </b> KAP için verilen exchange_code'a ait üyedeki isinları bulmak için kullanılır <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>-CORP_SECURITY_CODE, SECURITY_CODE <br>
	 * <b>Output:</b>-spout - ISINS-ISIN, ISIN_DESC , HKL(true,false)
	 * 
	 * @param isinMicOid
	 * @return spout çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@RemoteService
	@MksService(serviceName = MksServiceEnum.GET_ISINS_BY_EXCHANGE_CODE)
	public SP getIsinsbyExchangeCode(SP spin) throws KSPException {
		SP spout = new SP();
		
		try {
			Session session = HibernateUtil.getSession();

			Collection<String> exchangeCodeList = new ArrayList();
			Collection<String> secCodeList = new ArrayList();

			String corpSecurityCode = spin.getAsString("CORP_SECURITY_CODE");
			String securityCode = spin.getAsString("SECURITY_CODE");
			List<String> secCodeIsinsList = null;
		
			if (!StringUtils.isBlank(corpSecurityCode))
				exchangeCodeList.addAll(Arrays.asList(StringUtils.split(corpSecurityCode, ';')));
			
			if (!StringUtils.isBlank(securityCode)) {
				exchangeCodeList.addAll(Arrays.asList(StringUtils.split(securityCode, ';')));
				
				secCodeList.addAll(Arrays.asList(StringUtils.split(securityCode, ';')));
				
				StringBuilder sqlBuffSecCodes = new StringBuilder();
				sqlBuffSecCodes.append(" select distinct isinmic.isin.isin             ");
				sqlBuffSecCodes.append("   from IsinsMic as isinmic                    ");
				sqlBuffSecCodes.append("  where isinmic.exchCode in ( :exchangeCodes ) ");
				
				Query<String> querySecCodes = session.createQuery(sqlBuffSecCodes.toString());
				querySecCodes.setParameterList("exchangeCodes", secCodeList);
				
				secCodeIsinsList = querySecCodes.list();
			}

			StringBuilder sqlBuff = new StringBuilder();
			sqlBuff.append(" select distinct im.isin.isin, im.isin.isinDesc, mbr.mbrId, mbr.ivrCode     ");
			sqlBuff.append("   from IsinsMic as im, SecType as st, SecClasses sc, Member mbr            ");
			sqlBuff.append("  where sc.objid = st.secClassCodeOid                                       ");
			sqlBuff.append("    and im.isin.detClassCode=st.secTypeCode                                 ");
			sqlBuff.append("    and im.isin.mbrIdOid=mbr.objid                                          ");
			sqlBuff.append("    and im.isin.mbrIdOid in (                                               ");
			sqlBuff.append("                              select distinct isinmic.isin.mbrIdOid         ");
			sqlBuff.append("                                from IsinsMic as isinmic                    ");
			sqlBuff.append("                               where isinmic.exchCode in ( :exchangeCodes ) ");
			sqlBuff.append("                            )                                               ");

			Query<Object[]> query = session.createQuery(sqlBuff.toString());
			query.setParameterList("exchangeCodes", exchangeCodeList);
			
			List<Object[]> list = query.list();
			int sizeList = list.size();

			for (int i = 0; i < sizeList; i++) {
				Object[] obj = list.get(i);
				
				String isin = obj[0].toString();
				
				spout.put(PARAM_KEY_ISINS, i, PARAM_KEY_ISIN, isin);
				spout.put(PARAM_KEY_ISINS, i, PARAM_KEY_ISIN_DESC, obj[1].toString());
				spout.put(PARAM_KEY_ISINS, i, PARAM_KEY_MBR_ID, obj[2].toString());
				spout.put(PARAM_KEY_ISINS, i, PARAM_KEY_MBR_IVR_CODE, Tools.defaultEmptyIfNull(obj[3]));
				
				if (null != secCodeIsinsList && secCodeIsinsList.contains(isin))
					spout.put(PARAM_KEY_ISINS, i, "HKL", true);
				else
					spout.put(PARAM_KEY_ISINS, i, "HKL", false);

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_IS_ISIN_FON_DEFINED <br>
	 * <b>Amac: </b>İlgili kıymetin fon olup olmadıgı bilgisini döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>ISIN <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>EXIST
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_IS_ISIN_FON_DEFINED)
	public SP isIsinFonDefined(SP spin) throws KSPException {
		SP spout = new SP();
		
		try {
			Session session = HibernateUtil.getSession();
			
			Query<Isin> query = session.createQuery("select isin FROM Isin isin  WHERE isin.detClassCode like 'F%' and isin.isin=:isinCode");
			query.setParameter(QUERY_PARAM_ISIN_CODE, spin.getAsString(PARAM_KEY_ISIN));

			List<Isin> list = query.list();

			if (!list.isEmpty())
				spout.put(PARAM_KEY_EXIST, "true");
			else
				spout.put(PARAM_KEY_EXIST, "false");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}


	/**
	 * 
	 * @param isinKod
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static Isin _getIsin(String isinKod, String isinOid) throws KSPException {
		Isin isin = null;
		
		try {
			Session session  = HibernateUtil.getSession();
			if (StringUtils.isNotEmpty(isinKod)) {
				Query<Isin> query = session.createQuery("select isin from Isin as isin where isin.isin =:isin");
				query.setMaxResults(1);
				query.setParameter(QUERY_PARAM_ISIN, isinKod);

				List<Isin> isinList = query.list();
				if (!isinList.isEmpty())
					isin = isinList.get(0);
			}
			else if (StringUtils.isNotEmpty(isinOid))
				isin = session.get(Isin.class, isinOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return isin;
	}

	/**
	 * 
	 * @param AloMkkNo
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static boolean isDefined(BigDecimal aloMkkNo, String ivrCode) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("   select 1                       ");
			queryBuilder.append("     from Isin as isin            ");
			
			if (null != aloMkkNo)
				queryBuilder.append(" where isin.alomkk =:alomkk   ");
			else
				queryBuilder.append(" where isin.ivrCode =:ivrCode ");
			
			Query<Isin> query = session.createQuery(queryBuilder.toString());
			
			if (null != aloMkkNo)
				query.setParameter("alomkk", aloMkkNo);
			else
				query.setParameter("ivrCode", ivrCode);

			query.setMaxResults(1);
			
			List<Isin> isinList = query.list();
			
			return !isinList.isEmpty();
				
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}
	
	/**
	 * <b>Servis adi: </b>SECURITIES_GET_DEFINED_ISIN_MIC <br>
	 * <b>Amac: </b>Tanımlı Isin Mic, isin ve isin ve mic oid lerine göre bulunur <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>(ISIN ve MIC) veya ISIN_MIC_OID veya (MIC ve EXCH_CODE) veya (MIC ve TAKAS_CODE ve TAKAS_GRUP_CODE) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>(ISIN_MIC_OID, ISIN, MIC, SEC_STAT, SEC_BAN_STAT, ISIN_OID, MIC_OID, XMARKET, GROUP_CODE) veya (ISIN_MIC_OID, ISIN, DET_CLASS_CODE, MIC, SEC_STAT, SEC_BAN_STAT, ISIN_OID, MIC_OID, XMARKET,
	 * GROUP_CODE) veya ISIN_MIC_OID veya <b>ISIN_MIC</b>: ISIN_MIC_OID
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC)
	public static SP getDefinedIsinMic(SP spin) throws KSPException {
		SP spout = new SP();

		try {
			Session session = HibernateUtil.getSession();
			
			IsinsMic isinMic = null;

			if (spin.existsKey(PARAM_KEY_ISIN) && spin.existsKey(PARAM_KEY_MIC)) {
				
				Query<IsinsMic> query = session.createQuery("select isinmic from IsinsMic as isinmic where isinmic.isin.isin =:isin and isinmic.mic.mic =:mic");
				query.setReadOnly(true);
				query.setParameter(QUERY_PARAM_ISIN, spin.getAsString(PARAM_KEY_ISIN));
				query.setParameter(QUERY_PARAM_MIC, spin.getAsString(PARAM_KEY_MIC));
				
				List<IsinsMic> list = query.list();
				
				if (!list.isEmpty()) {
					isinMic = list.get(0);
					
					spout.put(PARAM_KEY_ISIN_MIC_OID, isinMic.getObjid());
					spout.put(PARAM_KEY_ISIN, isinMic.getIsin().getIsin());
					spout.put(PARAM_KEY_ISIN_OID, isinMic.getIsin().getObjid());
					spout.put(PARAM_KEY_MIC, isinMic.getMic().getMic());
					spout.put(PARAM_KEY_SEC_STAT, isinMic.getSecStat());
					spout.put(PARAM_KEY_SEC_BAN_STAT, isinMic.getSecBanStat());
					spout.put(PARAM_KEY_ISIN_OID, isinMic.getIsin().getObjid());
					spout.put(PARAM_KEY_MIC_OID, isinMic.getMic().getObjid());
					
					if (isinMic.getXmarket() != null) {
						spout.put(PARAM_KEY_XMARKET, isinMic.getXmarket().getObjid());
						spout.put(PARAM_KEY_XMARKET_CODE, isinMic.getXmarket().getXmarketCode());
					}
					
					spout.put(PARAM_KEY_IVR_CODE, isinMic.getIsin().getIvrCode());
					spout.put(PARAM_KEY_CURR_CODE_OID, isinMic.getCurrCode());
					spout.put(PARAM_KEY_TTSG_DATE, isinMic.getIsin().getTtsgDate());
					spout.put(PARAM_KEY_VADESI, isinMic.getIsin().getVadesi());
					spout.put(PARAM_KEY_ISIN_DESC, isinMic.getIsin().getIsinDesc());
					spout.put(PARAM_KEY_EXCH_CODE, isinMic.getExchCode());
					spout.put(PARAM_KEY_GROUP_CODE, isinMic.getGroupCode());
					spout.put(PARAM_KEY_DET_CLASS_CODE, isinMic.getIsin().getDetClassCode());
					spout.put(PARAM_KEY_ISSUER_MBR_OID, isinMic.getIsin().getMbrIdOid());
					spout.put(PARAM_KEY_JOINT_DEC_CODE, Tools.defaultEmptyIfNull(isinMic.getJointDeclarationCode()));
					
					HibernateUtil.evict(isinMic);
				}
			}
			else if (spin.existsAndNotBlank(PARAM_KEY_ISIN_MIC_OID)) {
				isinMic = session.get(IsinsMic.class, spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
				
				if (isinMic != null) {
					spout.put(PARAM_KEY_ISIN, isinMic.getIsin().getIsin());
					spout.put(PARAM_KEY_ISIN_DESC, isinMic.getIsin().getIsinDesc());
					spout.put(PARAM_KEY_MIC, isinMic.getMic().getMic());
					spout.put(PARAM_KEY_ISIN_MIC_OID, isinMic.getObjid());
					spout.put(PARAM_KEY_SEC_STAT, isinMic.getSecStat());
					spout.put(PARAM_KEY_SEC_BAN_STAT, isinMic.getSecBanStat());
					spout.put(PARAM_KEY_ISIN_OID, isinMic.getIsin().getObjid());
					spout.put(PARAM_KEY_MIC_OID, isinMic.getMic().getObjid());
				
					if (isinMic.getXmarket() != null) {
						spout.put(PARAM_KEY_XMARKET, isinMic.getXmarket().getObjid());
						spout.put(PARAM_KEY_XMARKET_CODE, isinMic.getXmarket().getXmarketCode());
					}
					
					spout.put(PARAM_KEY_REG_FEE_TYPE, Tools.defaultEmptyIfNull(isinMic.getIsin().getRegFeeType()));
					spout.put(PARAM_KEY_IVR_CODE, isinMic.getIsin().getIvrCode());
					spout.put(PARAM_KEY_CURR_CODE_OID, isinMic.getCurrCode());
					spout.put(PARAM_KEY_TTSG_DATE, isinMic.getIsin().getTtsgDate());
					spout.put(PARAM_KEY_VADESI, isinMic.getIsin().getVadesi());
					spout.put(PARAM_KEY_EXCH_CODE, isinMic.getExchCode());
					spout.put(PARAM_KEY_GROUP_CODE, isinMic.getGroupCode());
					spout.put(PARAM_KEY_DET_CLASS_CODE, isinMic.getIsin().getDetClassCode());
					spout.put(PARAM_KEY_ISSUER_MBR_OID, isinMic.getIsin().getMbrIdOid());
					spout.put(PARAM_KEY_ODEME_TURU, isinMic.getIsin().getOdemeTuru());
					spout.put(PARAM_KEY_MARKET_TYPE, isinMic.getIsin().getMarketType());
					spout.put(PARAM_KEY_JOINT_DEC_CODE, Tools.defaultEmptyIfNull(isinMic.getJointDeclarationCode()));
					spout.put(PARAM_KEY_ALOMKK, isinMic.getIsin().getAlomkk());
					
					HibernateUtil.evict(isinMic);
				}
			}
			else if (spin.existsKey(PARAM_KEY_MIC) && spin.existsKey(PARAM_KEY_EXCH_CODE)) {
				Query<IsinsMic> query = session.createQuery("select isinmic from IsinsMic as isinmic where isinmic.mic.mic =:mic and isinmic.exchCode =:exchCode");
				query.setReadOnly(true);
				query.setParameter(QUERY_PARAM_MIC, spin.getAsString(PARAM_KEY_MIC));
				query.setParameter(QUERY_PARAM_EXCH_CODE, spin.getAsString(PARAM_KEY_EXCH_CODE));
				
				List<IsinsMic> list = query.list();
				
				if (!list.isEmpty()) {
					isinMic = list.get(0);
					
					spout.put(PARAM_KEY_ISIN_MIC_OID, isinMic.getObjid());
					
					HibernateUtil.evict(isinMic);
				}
			}
			else if (spin.existsKey(PARAM_KEY_MIC) && spin.existsKey("TAKAS_CODE") && spin.existsKey(PARAM_KEY_TAKAS_GRUP_CODE)) {
				Query<IsinsMic> query = session.createQuery("select isinmic from IsinsMic as isinmic where isinmic.mic.mic =:mic and isinmic.chSecCode =:chSecCode and isinmic.groupCode  =:groupCode");
				query.setReadOnly(true);
				query.setParameter(QUERY_PARAM_MIC, spin.getAsString(PARAM_KEY_MIC));
				query.setParameter(QUERY_PARAM_CH_SEC_CODE, spin.getAsString("TAKAS_CODE"));
				query.setParameter(QUERY_PARAM_GROUP_CODE, spin.getAsString(PARAM_KEY_TAKAS_GRUP_CODE));
				
				List<IsinsMic> list = query.list();
				
				if (!list.isEmpty()) {
					isinMic = list.get(0);
					
					spout.put(PARAM_KEY_ISIN_MIC_OID, isinMic.getObjid());
					
					HibernateUtil.evict(isinMic);
				}
			}
			else if (spin.existsKey(PARAM_KEY_ISIN)) {
				Query<IsinsMic> query = session.createQuery("select isinmic from IsinsMic as isinmic where isinmic.isin.isin =:isin");
				query.setReadOnly(true);
				query.setParameter(QUERY_PARAM_ISIN, spin.getAsString(PARAM_KEY_ISIN));
				
				List<IsinsMic> list = query.list();
				
				for (int i = 0; i < list.size(); ++i) {
					isinMic = list.get(i);
					
					spout.put(PARAM_KEY_ISIN_MIC, i, PARAM_KEY_ISIN_MIC_OID, isinMic.getObjid());
					spout.put(PARAM_KEY_ISIN_MIC, i, PARAM_KEY_ISIN, isinMic.getIsin().getIsin());
					spout.put(PARAM_KEY_ISIN_MIC, i, PARAM_KEY_ISIN_DESC, isinMic.getIsin().getIsinDesc());
					spout.put(PARAM_KEY_ISIN_MIC, i, PARAM_KEY_MIC, isinMic.getMic().getMic());
					spout.put(PARAM_KEY_ISIN_MIC, i, PARAM_KEY_SEC_STAT, isinMic.getSecStat());
					spout.put(PARAM_KEY_ISIN_MIC, i, PARAM_KEY_SEC_BAN_STAT, isinMic.getSecBanStat());
					spout.put(PARAM_KEY_ISIN_MIC, i, PARAM_KEY_ISIN_OID, isinMic.getIsin().getObjid());
					spout.put(PARAM_KEY_ISIN_MIC, i, PARAM_KEY_MIC_OID, isinMic.getMic().getObjid());
					
					if (isinMic.getXmarket() != null)
						spout.put(PARAM_KEY_ISIN_MIC, i, PARAM_KEY_XMARKET, isinMic.getXmarket().getObjid());
					
					spout.put(PARAM_KEY_ISIN_MIC, i, PARAM_KEY_IVR_CODE, isinMic.getIsin().getIvrCode());
					spout.put(PARAM_KEY_ISIN_MIC, i, PARAM_KEY_CURR_CODE_OID, isinMic.getCurrCode());
					spout.put(PARAM_KEY_ISIN_MIC, i, PARAM_KEY_TTSG_DATE, isinMic.getIsin().getTtsgDate());
					spout.put(PARAM_KEY_ISIN_MIC, i, PARAM_KEY_VADESI, isinMic.getIsin().getVadesi());
					spout.put(PARAM_KEY_ISIN_MIC, i, PARAM_KEY_EXCH_CODE, isinMic.getExchCode());
					spout.put(PARAM_KEY_ISIN_MIC, i, PARAM_KEY_GROUP_CODE, isinMic.getGroupCode());
					spout.put(PARAM_KEY_ISIN_MIC, i, PARAM_KEY_DET_CLASS_CODE, isinMic.getIsin().getDetClassCode());
					spout.put(PARAM_KEY_ISIN_MIC, i, PARAM_KEY_ISSUER_MBR_OID, isinMic.getIsin().getMbrIdOid());
					spout.put(PARAM_KEY_ISIN_MIC, i, PARAM_KEY_JOINT_DEC_CODE, Tools.defaultEmptyIfNull(isinMic.getJointDeclarationCode()));
							
					HibernateUtil.evict(isinMic);
				}
			}
			else if (spin.existsKey(PARAM_KEY_CH_SEC_CODE)) {
				Query<IsinsMic> query = session.createQuery("select isinmic from IsinsMic as isinmic where isinmic.chSecCode =:chSecCode");
				query.setReadOnly(true);
				query.setParameter(QUERY_PARAM_CH_SEC_CODE, spin.getAsString(PARAM_KEY_CH_SEC_CODE));
				
				List<IsinsMic> list = query.list();
				
				for (int i = 0; i < list.size(); ++i) {
					isinMic = list.get(i);
					spout.put(PARAM_KEY_ISIN_MIC, i, PARAM_KEY_ISIN_MIC_OID, isinMic.getObjid());
				}
			}
			else if (spin.existsKey(PARAM_KEY_ISIN_OID) && spin.existsKey(PARAM_KEY_MIC)) {
				Query<IsinsMic> query = session.createQuery("select isinmic from IsinsMic as isinmic where isinmic.isin.objid =:isinOid and isinmic.mic.mic =:mic");
				query.setReadOnly(true);
				query.setParameter(QUERY_PARAM_ISIN_OID, spin.getAsString(PARAM_KEY_ISIN_OID));
				query.setParameter(QUERY_PARAM_MIC, spin.getAsString(PARAM_KEY_MIC));
				
				List<IsinsMic> list = query.list();
				
				if (!list.isEmpty()) {
					isinMic = list.get(0);
					
					spout.put(PARAM_KEY_ISIN_MIC_OID, isinMic.getObjid());
					spout.put(PARAM_KEY_ISIN, isinMic.getIsin().getIsin());
					spout.put(PARAM_KEY_MIC, isinMic.getMic().getMic());
					spout.put(PARAM_KEY_SEC_STAT, isinMic.getSecStat());
					spout.put(PARAM_KEY_SEC_BAN_STAT, isinMic.getSecBanStat());
					spout.put(PARAM_KEY_ISIN_OID, isinMic.getIsin().getObjid());
					spout.put(PARAM_KEY_MIC_OID, isinMic.getMic().getObjid());
					
					if (isinMic.getXmarket() != null) {
						spout.put(PARAM_KEY_XMARKET, isinMic.getXmarket().getObjid());
						spout.put(PARAM_KEY_XMARKET_CODE, isinMic.getXmarket().getXmarketCode());
					}

					spout.put(PARAM_KEY_IVR_CODE, isinMic.getIsin().getIvrCode());
					spout.put(PARAM_KEY_CURR_CODE_OID, isinMic.getCurrCode());
					spout.put(PARAM_KEY_TTSG_DATE, isinMic.getIsin().getTtsgDate());
					spout.put(PARAM_KEY_VADESI, isinMic.getIsin().getVadesi());
					spout.put(PARAM_KEY_EXCH_CODE, isinMic.getExchCode());
					spout.put(PARAM_KEY_GROUP_CODE, isinMic.getGroupCode());
					spout.put(PARAM_KEY_DET_CLASS_CODE, isinMic.getIsin().getDetClassCode());
					spout.put(PARAM_KEY_ISSUER_MBR_OID, isinMic.getIsin().getMbrIdOid());
					spout.put(PARAM_KEY_JOINT_DEC_CODE, Tools.defaultEmptyIfNull(isinMic.getJointDeclarationCode()));
					
					HibernateUtil.evict(isinMic);
				}
			}
			else if (spin.existsKey(PARAM_KEY_MIC)) {
				Query<IsinsMic> query = session.createQuery("select isinmic from IsinsMic as isinmic where isinmic.mic.mic =:mic");
				query.setReadOnly(true);
				query.setParameter(QUERY_PARAM_MIC, spin.getAsString(PARAM_KEY_MIC));
				
				List<IsinsMic> list = query.list();
				
				for (int i = 0; i < list.size(); ++i) {
					isinMic = list.get(i);
					
					spout.put(PARAM_KEY_ISIN_MIC, i, PARAM_KEY_ISIN_MIC_OID, isinMic.getObjid());
				
					HibernateUtil.evict(isinMic);
				}
			}
			else if (spin.existsKey(PARAM_KEY_EXCH_CODE) && spin.existsKey(PARAM_KEY_TAKAS_GRUP_CODE)) {
				Query<IsinsMic> query = session.createQuery("select isinmic from IsinsMic as isinmic where isinmic.exchCode =:exchCode and isinmic.groupCode  =:groupCode");
				query.setReadOnly(true);
				query.setParameter(QUERY_PARAM_EXCH_CODE, spin.getAsString(PARAM_KEY_EXCH_CODE));
				query.setParameter(QUERY_PARAM_GROUP_CODE, spin.getAsString(PARAM_KEY_TAKAS_GRUP_CODE));
				
				List<IsinsMic> list = query.list();
				
				if (!list.isEmpty()) {
					isinMic = list.get(0);
					
					spout.put(PARAM_KEY_ISIN_MIC_OID, isinMic.getObjid());
					spout.put(PARAM_KEY_ISIN, isinMic.getIsin().getIsin());
					spout.put(PARAM_KEY_MIC, isinMic.getMic().getMic());
					
					HibernateUtil.evict(isinMic);
				}
			}
			else if (spin.existsKey(PARAM_KEY_SEC_CLASS_CODE_LIST, 0, PARAM_KEY_SEC_CLASS_CODE)) {
				String[] secClassCodeList = spin.getSize(PARAM_KEY_SEC_CLASS_CODE_LIST) > 0 ? new String[spin.getSize(PARAM_KEY_SEC_CLASS_CODE_LIST)] : null;
				
				StringBuilder queryBuilder = new StringBuilder();
				
				queryBuilder.append("   select isinmic, st                                                             ");
				queryBuilder.append("     from IsinsMic as isinmic, Isin as isin, SecClasses sc, SecType st, Member m  ");
				queryBuilder.append("    where isinmic.isin.objid =isin.objid                                          ");		
				queryBuilder.append("      and st.secClassCodeOid=sc.objid                                             ");
				queryBuilder.append("      and st.secTypeCode=isin.detClassCode                                        ");
				queryBuilder.append("      and isin.mbrIdOid = m.objid                                                 ");
				queryBuilder.append("      and upper(m.mbrId) not like '%TEST%'                                        ");
				queryBuilder.append("      and upper(isin.isin) not like '%TEST%'                                      ");
				queryBuilder.append("      and sc.secClassCode in (:secClassCodeList)                                  ");
				queryBuilder.append(" order by isin.isinDesc asc                                                       ");

				Query<Object[]> query = session.createQuery(queryBuilder.toString());
				
				for (int i = 0; i < spin.getSize(PARAM_KEY_SEC_CLASS_CODE_LIST); i++)
					secClassCodeList[i] = spin.getAsString(PARAM_KEY_SEC_CLASS_CODE_LIST, i, PARAM_KEY_SEC_CLASS_CODE);

				query.setParameterList("secClassCodeList", secClassCodeList);
				query.setReadOnly(true);
								
				List<Object[]> list = query.list();
				
				for (int i = 0; i < list.size(); ++i) {
				
					IsinsMic im = (IsinsMic) (list.get(i))[0];
					SecType st = (SecType) (list.get(i))[1];

					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_MIC_OID, im.getObjid());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_EXCH_CODE, im.getExchCode());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_OID, im.getIsin().getObjid());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_ALO_MKK, im.getIsin().getAlomkk());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_CODE, im.getIsin().getIsin());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_DESC, im.getIsin().getIsinDesc());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_IVR_CODE, im.getIsin().getIvrCode());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_CAPITAL, im.getIsin().getCapital());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_DET_CLASS_CODE, im.getIsin().getDetClassCode());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISSUER_MBR_OID, im.getIsin().getMbrIdOid());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_SEC_TYPE_DESC, st.getSecTypeDesc());

					if (im.getIsin().getCapital() != null)
						spout.put(PARAM_KEY_LIST, i, PARAM_KEY_CAPITAL, im.getIsin().getCapital());
					else
						spout.put(PARAM_KEY_LIST, i, PARAM_KEY_CAPITAL, "0");

					if (im.getIsin().getVadesi() != null)
						spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_VADE, im.getIsin().getVadesi());

					if (im.getIsin().getRegValue() != null)
						spout.put(PARAM_KEY_LIST, i, PARAM_KEY_REG_VALUE, im.getIsin().getRegValue());
					else
						spout.put(PARAM_KEY_LIST, i, PARAM_KEY_REG_VALUE, "0");

					if (im.getGroupCode() != null)
						spout.put(PARAM_KEY_LIST, i, PARAM_KEY_GROUP_CODE, im.getGroupCode());
					
					HibernateUtil.evict(im);
					HibernateUtil.evict(st);
				}
			}
			else if (spin.existsAndNotEmpty(PARAM_KEY_SEC_CLASS_CODE) && spin.existsAndNotEmpty(PARAM_KEY_VADE_TARIHI)) {
				
				StringBuilder queryBuilder = new StringBuilder();
				
				queryBuilder.append("  select im.objid, im.isin.isin, im.isin.vadesi           ");
				queryBuilder.append("    from IsinsMic im, SecType st, SecClasses sc           ");
				queryBuilder.append("   where im.isin.detClassCode = st.secTypeCode            ");		
				queryBuilder.append("     and st.secClassCodeOid = sc.objid                    ");
				queryBuilder.append("     and sc.secClassCode = :secClassCode                  ");
				queryBuilder.append("     and im.isin.vadesi = to_date(:vadeTarihi,'yyyymmdd') ");
				queryBuilder.append("     and im.isin.vadesi is not null                       ");
				
				Query<Object[]> query = session.createQuery(queryBuilder.toString());
				query.setReadOnly(true);
				query.setParameter(QUERY_PARAM_SEC_CLASS_CODE, spin.getAsString(PARAM_KEY_SEC_CLASS_CODE));
				query.setParameter("vadeTarihi", spin.getAsString(PARAM_KEY_VADE_TARIHI));
				
				List<Object[]> list = query.list();
				
				for (int i = 0; i < list.size(); i++) {
					Object[] output = list.get(i);
				
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_MIC_OID, output[0].toString());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN, output[1].toString());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_VADESI, output[2].toString());
				}
			}
			else if (spin.existsKey(PARAM_KEY_MBR_ID_OID)) {
				
				StringBuilder queryBuilder = new StringBuilder();
				
				queryBuilder.append("  select im.isin                               ");
				queryBuilder.append("    from IsinsMic im                           ");
				queryBuilder.append("   where im.isin.mbrIdOid=:mbrIdOid            ");		

				if (spin.existsAndNotEmpty(PARAM_KEY_DET_CLASS_CODE))
					queryBuilder.append("   and im.isin.detClassCode =:detClassCode ");
				if (spin.existsAndNotEmpty(PARAM_KEY_SEC_STAT))
					queryBuilder.append("   and im.secStat =:secStat                ");

				Query<Isin> query = session.createQuery(queryBuilder.toString());
				query.setReadOnly(true);
				query.setParameter(QUERY_PARAM_MBR_ID_OID, spin.getAsString(PARAM_KEY_MBR_ID_OID));

				if (spin.existsAndNotEmpty(PARAM_KEY_DET_CLASS_CODE))
					query.setParameter(QUERY_PARAM_DET_CLASS_CODE, spin.getAsString(PARAM_KEY_DET_CLASS_CODE));
				if (spin.existsAndNotEmpty(PARAM_KEY_SEC_STAT))
					query.setParameter(QUERY_PARAM_SEC_STAT, spin.getAsString(PARAM_KEY_SEC_STAT));

				List<Isin> isinList = query.list();
				
				if(!isinList.isEmpty()) {
					for(int i = 0; i < isinList.size(); i++) {
						Isin isin = isinList.get(i);
						
						spout.put(PARAM_KEY_LIST, i, PARAM_KEY_CAPITAL, Tools.defaultEmptyIfNull(isin.getCapital()));
						spout.put(PARAM_KEY_LIST, i, PARAM_KEY_CAPITAL_CEILING, Tools.defaultEmptyIfNull(isin.getRegCapitalCeiling()));
						spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_CODE, isin.getIsin());
						spout.put(PARAM_KEY_LIST, i, PARAM_KEY_CAPITAL_TYPE, isin.getSermayeTuru());
						spout.put(PARAM_KEY_LIST, i, PARAM_KEY_DET_CLASS_CODE, isin.getDetClassCode());
						
						HibernateUtil.evict(isin);
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * 
	 * @param isinMicOid
	 * @return isinMic
	 * @throws KSPException
	 */
	public static IsinsMic _getDefinedIsinMicByOid(String isinMicOid) throws KSPException {
		IsinsMic isinMic = null;

		try {
			Session session = HibernateUtil.getSession();
			isinMic = session.get(IsinsMic.class, isinMicOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		HibernateUtil.evict(isinMic);

		return isinMic;
	}

	/**
	 * <b>Servis adi: </b>SECURITY_RETURN_ISINSMIC_BY_CURRCODE <br>
	 * <b>Amac: </b> Kayıt varsa Isins_Mics tablosunda CurrCodeOid'yi geri döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>CURR_CODE <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>CURR_CODE
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITY_RETURN_ISINSMIC_BY_CURRCODE)
	public SP returnIsinsMicCurrCodeOid(SP spIn) throws KSPException {
		SP spOut = new SP();
		
		try {
			Session session = HibernateUtil.getSession();
			
			Query<IsinsMic> query = session.createQuery("select im from IsinsMic im where im.currCode=:currCode");
			query.setParameter(QUERY_PARAM_CURR_CODE, spIn.getAsString(PARAM_KEY_CURR_CODE));
		
			List<IsinsMic> isinsMicList = query.list();

			if(!isinsMicList.isEmpty()) {
				for (int i = 0; i < isinsMicList.size(); i++) {
					IsinsMic isinsMic = isinsMicList.get(i);
					spOut.put("CORE_DATA", i, PARAM_KEY_CURR_CODE, isinsMic.getCurrCode());
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * 
	 * @param isinMicOid
	 * @return isinMic
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static final IsinsMic _getDefinedIsinMicByIsinAndMic(Isin isin, Mic mic) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			Query<IsinsMic> query = session.createQuery("select im from IsinsMic im where im.isin.objid = :isinOid and im.mic.objid = :micOid ");
			query.setParameter(QUERY_PARAM_ISIN_OID, isin.getObjid());
			query.setParameter("micOid", mic.getObjid());
			
			List<IsinsMic> list = query.list();
			
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITY_RETURN_DBA_BY_HAK_SAHIPLIGI_TARIHI)
	public SP getDbaIsins(SP spIn) throws KSPException {
		SP spOut = new SP();
		
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("  select dba.isinOid, dba.itfaHakSahipligiTarihi                                   ");
			queryBuilder.append("    from DBADesc dba, DDBSDesc ddbs                                                ");
			queryBuilder.append("   where dba.objid=ddbs.dbaDescOid                                                 ");		
			queryBuilder.append("     and dba.itfaHakSahipligiTarihi = to_date(:itfaHakSahipligiTarihi, 'yyyymmdd') ");
			
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter("itfaHakSahipligiTarihi", MKKDateTimeUtil.addDays(new MKKDateTime(true), -1).toString());

			List<Object[]> list = query.list();
			
			for (int i = 0; i < list.size(); i++) {
				Object[] output = list.get(i);
				spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_OID, output[0].toString());
				spOut.put(PARAM_KEY_LIST, i, "ITFA_HAK_SAHIPLIGI_TARIHI", output[1].toString());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_PRIVILEGE_CHSECCODE_DEFINED <br>
	 * <b>Amac: </b>Kıymetin İmtiyazlı olup olmadıgı bilgisini döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>ISIN_MIC_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>EXIST
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_PRIVILEGE_CHSECCODE_DEFINED)
	public SP isPrivilegeChSecCodeDefined(SP spin) throws KSPException {
		SP spout = new SP();
		
		try {
			Session session = HibernateUtil.getSession();
		
			String isinMicOid = spin.getAsString(PARAM_KEY_ISIN_MIC_OID);
			
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("  SELECT isinsMic.objid                                                ");
			queryBuilder.append("    FROM IsinsMic as isinsMic                                          ");
			queryBuilder.append("   WHERE  isinsMic.chSecCode in                                        ");
			queryBuilder.append("   		                    (                                       ");
			queryBuilder.append("                                 select innerIsinMic.chSecCode         ");
			queryBuilder.append("                                   from IsinsMic as innerIsinMic       ");
			queryBuilder.append("                                  where innerIsinMic.objid=:isinMicOid ");
			queryBuilder.append("                               )                                       ");			
			queryBuilder.append("     AND  isinsMic.groupCode = 'I'                                     ");
			
			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			
			List<String> list = query.list();
			
			if (!list.isEmpty())
				spout.put(PARAM_KEY_EXIST, "true");
			else
				spout.put(PARAM_KEY_EXIST, "false");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_GET_ALL_ISINS_MICS_FOR_MBR <br>
	 * <b>Amac: </b>uyeye ait isinlari getirir. <br>
	 * <b>Spec: </b> <br>
	 * <b>Input: </b> MBR_ID_OID , SEC_STAT(optional) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>LIST{ISIN_MIC_OID, EXCH_CODE, ISIN_ALO_MKK, ISIN_DESC, IVR_CODE, TTSG_DATE, DET_CLASS_CODE, GROUP_CODE, SEC_STAT, CAPITAL}
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_ALL_ISINS_MICS_FOR_MBR)
	public SP getAllIsinMicsForMbr(SP spin) throws KSPException {
		SP spout = new SP();
		
		try {
			Session session = HibernateUtil.getSession();

			String mbrIdOid = spin.getAsString(PARAM_KEY_MBR_ID_OID);
			
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("  select isinmic.objid,                                    ");
			queryBuilder.append("         isinmic.exchCode,                                 ");
			queryBuilder.append("         isin.objid,                                       ");
			queryBuilder.append("         isin.alomkk,                                      ");
			queryBuilder.append("         isin.isin,                                        ");
			queryBuilder.append("         isin.isinDesc,                                    ");
			queryBuilder.append("         isin.ivrCode,                                     ");
			queryBuilder.append("         isin.ttsgDate,                                    ");
			queryBuilder.append("         isin.detClassCode,                                ");
			queryBuilder.append("         isinmic.groupCode,                                ");
			queryBuilder.append("         isinmic.secStat,                                  ");
			queryBuilder.append("         isin.capital                                      ");
			queryBuilder.append("    from IsinsMic as isinmic, Isin as isin, Member as mbr  ");
			queryBuilder.append("   where isinmic.isin.objid = isin.objid                   ");
			queryBuilder.append("     and isin.mbrIdOid = :mbrIdOid                         ");
			queryBuilder.append("     and mbr.objid = :mbrIdOid                             ");
			queryBuilder.append("     and mbr.mbrId not like '%TRTEST%'                     ");
			
			if(spin.existsAndNotBlank(PARAM_KEY_SEC_STAT))
				queryBuilder.append("     and isinmic.secStat= :ss                          ");
			
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			
			if (spin.existsAndNotBlank(PARAM_KEY_SEC_STAT))
				query.setParameter("ss", spin.getAsString(PARAM_KEY_SEC_STAT));

			List<Object[]> list = query.list();
			
			for (int i = 0; i < list.size(); ++i) {	
				
				Object[] obj = list.get(i);

				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_MIC_OID, obj[0].toString());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_EXCH_CODE, Tools.defaultEmptyIfNull(obj[1]));
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_OID, obj[2].toString());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_ALO_MKK, Tools.defaultEmptyIfNull(obj[3]));
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_CODE, obj[4].toString());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_DESC, Tools.defaultEmptyIfNull(obj[5]));
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_IVR_CODE, Tools.defaultEmptyIfNull(obj[6]));
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_TTSG_DATE, Tools.defaultEmptyIfNull(obj[7]));
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_DET_CLASS_CODE, Tools.defaultEmptyIfNull(obj[8]));
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_GROUP_CODE, Tools.defaultEmptyIfNull(obj[9]));
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_SEC_STAT, Tools.defaultEmptyIfNull(obj[10]));
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_CAPITAL, Tools.defaultEmptyIfNull(obj[11]));
				
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * SECURITIES_GET_ISINS_IN_SAME_ISIN_GROUP
	 * 
	 * Gönderilen isin ile aynı borsa koduna sahip, aynı ihraççı tarafından ihraç edilmiş, aynı takas kodlu ve kıymet grubu veya grup listesi gönderilirse aynı kıymet grubundan olan kıymetler çekilir.
	 * 
	 * @param spIn <br>
	 *            MIC -> mic kodu <i>(zorunlu)</i><br>
	 *            ISIN -> isin kodu <i>(zorunlu)</i><br>
	 *            ISIN_GROUP_CODE -> isin grup kodu <i>(opsiyonel)</i><br>
	 *            ISIN_GROUP_LIST -> isin grup kodu listesi (PARAM_KEY_ISIN_GROUP_LIST,i,PARAM_KEY_ISIN formatında) <i>(opsiyonel)</i><br>
	 * @return spOut <br>
	 *         ISIN_LIST -> isin listesi (PARAM_KEY_ISIN_LIST,i,PARAM_KEY_ISIN formatında)
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_ISINS_IN_SAME_ISIN_GROUP)
	public SP getIsinsInSameIsinGroup(SP spIn) throws KSPException {
		SP spout = new SP();
		
		try {
			Session session = HibernateUtil.getSession();
			
			String mic = spIn.getAsString(PARAM_KEY_MIC);
			String isin = spIn.getAsString(PARAM_KEY_ISIN);
			
			String isinGroupCode = spIn.existsKey(PARAM_KEY_ISIN_GROUP_CODE) ? spIn.getAsString(PARAM_KEY_ISIN_GROUP_CODE) : "";
			String[] isinGroupList = spIn.getSize(PARAM_KEY_ISIN_GROUP_LIST) > 0 ? new String[spIn.getSize(PARAM_KEY_ISIN_GROUP_LIST)] : null;
			
			for (int i = 0; i < spIn.getSize(PARAM_KEY_ISIN_GROUP_LIST); i++)
				isinGroupList[i] = spIn.getAsString(PARAM_KEY_ISIN_GROUP_LIST, i, PARAM_KEY_ISIN_GROUP_CODE);
			
			String secClassCode = spIn.getAsStringNotFound(PARAM_KEY_SEC_CLASS_CODE);
			String[] secClassList = spIn.getSize(PARAM_KEY_SEC_CLASS_LIST) > 0 ? new String[spIn.getSize(PARAM_KEY_SEC_CLASS_LIST)] : null;
			
			for (int i = 0; i < spIn.getSize(PARAM_KEY_SEC_CLASS_LIST); i++)
				secClassList[i] = spIn.getAsString(PARAM_KEY_SEC_CLASS_LIST, i, PARAM_KEY_SEC_CLASS_CODE);
			
			StringBuilder queryBuilder = new StringBuilder();
			
			if (!"".equals(secClassCode) || null != secClassList) {
				queryBuilder.append("  select im.isin.isin                                              ");
				queryBuilder.append("    from IsinsMic im, SecType st, SecClasses sc                    ");
			}
			else {
				queryBuilder.append("  select im.isin.isin                                              ");
				queryBuilder.append("    from IsinsMic im                                               ");
			}
			
			queryBuilder.append("       where im.exchCode =      (                                      ");
			queryBuilder.append("                                  select im2.exchCode                  ");
			queryBuilder.append("                                     from IsinsMic im2                 ");
			queryBuilder.append("                                    where im2.mic.mic =:mic            ");
			queryBuilder.append("                                      and im2.isin.isin = :isin       )");
			queryBuilder.append("         and im.chSecCode =     (                                      ");
			queryBuilder.append("                                   select im2.chSecCode                ");
			queryBuilder.append("                                     from IsinsMic im2                 ");
			queryBuilder.append("                                    where im2.mic.mic =:mic            ");
			queryBuilder.append("                                      and im2.isin.isin = :isin       )");
			queryBuilder.append("         and im.isin.mbrIdOid = (                                      ");
			queryBuilder.append("                                  select im2.isin.mbrIdOid             ");
			queryBuilder.append("                                    from IsinsMic im2                  ");
			queryBuilder.append("                                   where im2.mic.mic =:mic             ");
			queryBuilder.append("                                     and im2.isin.isin = :isin        )");
			queryBuilder.append("         and im.isin.objid <>   (                                      ");
			queryBuilder.append("                                  select im2.isin.objid                ");
			queryBuilder.append("                                    from IsinsMic im2                  ");
			queryBuilder.append("                                   where im2.mic.mic =:mic             ");
			queryBuilder.append("                                     and im2.isin.isin = :isin         ");
			queryBuilder.append("                                )                                      ");

			if (!"".equals(secClassCode) || null != secClassList) {
				queryBuilder.append("     and im.isin.detClassCode = st.secTypeCode                     ");
				queryBuilder.append("     and st.secClassCodeOid = sc.objid                             ");

				if (!"".equals(secClassCode))
					queryBuilder.append(" and sc.secClassCode = :secClassCode                           ");
				else if (null != secClassList)
					queryBuilder.append(" and sc.secClassCode in (:secClassList) ");
			}

			if (!"".equals(isinGroupCode))
				queryBuilder.append("and im.groupCode = :groupCode                                      ");
			else if (null != isinGroupList)
				queryBuilder.append("and im.groupCode in (:groupCodeList)                               ");

			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MIC, mic);
			query.setParameter(QUERY_PARAM_ISIN, isin);
			
			if (!"".equals(isinGroupCode))
				query.setParameter(QUERY_PARAM_GROUP_CODE, isinGroupCode);
			else if (null != isinGroupList)
				query.setParameterList("groupCodeList", isinGroupList);

			if (!"".equals(secClassCode))
				query.setParameter(QUERY_PARAM_SEC_CLASS_CODE, secClassCode);
			else if (null != secClassList)
				query.setParameterList(QUERY_PARAM_SEC_CLASS_LIST, secClassList);

			List<String> list = query.list();
			
			for (int i = 0; i < list.size(); ++i)
				spout.put(PARAM_KEY_ISIN_LIST, i, PARAM_KEY_ISIN, list.get(i));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * 
	 * @param isin
	 * @param mic
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static IsinsMic _getDefinedOBj(String isin, String mic) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("   select isinmic                        ");
			queryBuilder.append("     from IsinsMic as isinmic            ");
			queryBuilder.append("    where isinmic.isin.isin =:isin       ");
			
			if (StringUtils.isNotEmpty(mic))
				queryBuilder.append("  and isinmic.mic.mic =:mic          ");
			
			Query<IsinsMic> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ISIN, isin);
			
			if (StringUtils.isNotEmpty(mic))
				query.setParameter(QUERY_PARAM_MIC, mic);
			
			query.setMaxResults(1);
			
			List<IsinsMic> isinsMicList = query.list();
			
			if (!isinsMicList.isEmpty())
				return isinsMicList.get(0);
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * 
	 * @param mic
	 * @param borsa
	 * @param groupCode
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static boolean _isMicAndBorsaDefined(String mic, String borsa, String groupCode) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("   select isinmic                        ");
			queryBuilder.append("     from IsinsMic as isinmic            ");
			queryBuilder.append("    where isinmic.mic.mic =:mic          ");
			queryBuilder.append("      and isinmic.exchCode =:exchCode    ");
			queryBuilder.append("      and isinmic.groupCode =:groupCode  ");
			queryBuilder.append("      and isinmic.secStat =:secStat      ");
			
			Query<IsinsMic> query = session.createQuery(queryBuilder.toString());

			query.setParameter(QUERY_PARAM_MIC, mic);
			query.setParameter(QUERY_PARAM_EXCH_CODE, borsa);
			query.setParameter(QUERY_PARAM_GROUP_CODE, groupCode);
			query.setParameter(QUERY_PARAM_SEC_STAT, SecuritiesConstants.SEC_STAT_Y);
			query.setMaxResults(1);
			
			List<IsinsMic> isinsMicList = query.list();

			return !isinsMicList.isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}

	/**
	 * 
	 * @param mic
	 * @param takasKod
	 * @param takasGrupCode
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static final boolean _isMicAndTakasAndGrupDefined(String mic, String takasKod, String takasGrupCode) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("   select isinmic                         ");
			queryBuilder.append("     from IsinsMic as isinmic             ");
			queryBuilder.append("    where isinmic.mic.mic =:mic           ");
			queryBuilder.append("      and isinmic.chSecCode =:chSecCode   ");
			queryBuilder.append("      and isinmic.groupCode  =:groupCode  ");
			queryBuilder.append("      and isinmic.secStat =:secStat       ");

			Query<IsinsMic> query = session.createQuery(queryBuilder.toString());

			query.setParameter(QUERY_PARAM_MIC, mic);
			query.setParameter(QUERY_PARAM_CH_SEC_CODE, takasKod);
			query.setParameter(QUERY_PARAM_GROUP_CODE, takasGrupCode);
			query.setParameter(QUERY_PARAM_SEC_STAT, SecuritiesConstants.SEC_STAT_Y);
			query.setMaxResults(1);
			
			List<IsinsMic> isinsMicList = query.list();

			return !isinsMicList.isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}

	/**
	 * <b>Servis adi: </b>SECURITY_RETURN_ISINSMICSLOGS_BY_CURRCODE <br>
	 * <b>Amac: </b> Currency Koduna göre Isins_Mics tablosunda kayıt varsa CURR_CODE_OID'yi döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>CURR_CODE <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITY_RETURN_ISINSMICSLOGS_BY_CURRCODE)
	public SP returnIsinsMicsLogsCurrCodeOid(SP spIn) throws KSPException {
		SP spout = new SP();
		
		try {			
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("   select iml                                    ");
			queryBuilder.append("     from IsinsImicsOpLog as iml, Currency curr  ");
			queryBuilder.append("    where iml.paramMapping.keyCode = :keyCode    ");
			queryBuilder.append("      and iml.newValue = curr.currencyCode       ");
			queryBuilder.append("      and curr.currencyCode=:currCode            ");

			Query<IsinsImicsOpLog> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_CURR_CODE, spIn.getAsString(PARAM_KEY_CURR_CODE));
			query.setParameter(QUERY_PARAM_KEY_CODE, PARAM_KEY_CURR_CODE);
			query.setMaxResults(1);
			
			List<IsinsImicsOpLog> isinsImicsOpLogList = query.list();
			
			if (!isinsImicsOpLogList.isEmpty()) {
				IsinsImicsOpLog isinsImicsOpLog =  isinsImicsOpLogList.get(0);
				spout.put(PARAM_KEY_LOG_OID, isinsImicsOpLog.getObjid());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_GET_DEFINED_XMARKET <br>
	 * <b>Amac: </b>İlgili XMarket nesnesini döndürür.Bulamazsa null döner <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>XMARKET_CODE veya XMARKET_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>XMARKET_OID, XMARKET_CODE
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_DEFINED_XMARKET)
	public SP getDefinedXMarket(SP spin) throws KSPException {
		SP spout = new SP();
		
		try {
			Session session = HibernateUtil.getSession();
			
			List<Xmarket> xmarketList = null;
			Xmarket xmarket = null;
			
			if (spin.existsKey(PARAM_KEY_XMARKET_CODE)) {
				StringBuilder queryBuilder = new StringBuilder();
				
				queryBuilder.append(" select xmarket                           ");
				queryBuilder.append("   from Xmarket as xmarket                ");
				queryBuilder.append("  where xmarket.xmarketCode =:xmarketCode ");

				Query<Xmarket> query = session.createQuery(queryBuilder.toString());
				query.setParameter(QUERY_PARAM_X_MARKET_CODE, spin.getAsString(PARAM_KEY_XMARKET_CODE));
				query.setMaxResults(1);
				
				xmarketList = query.list();
				
				if(!xmarketList.isEmpty())
					xmarket = xmarketList.get(0);
			}
			else if (spin.existsKey(PARAM_KEY_XMARKET_OID))
				xmarket = session.get(Xmarket.class, spin.getAsString(PARAM_KEY_XMARKET_OID));
			
			if (xmarket!=null) {
				spout.put(PARAM_KEY_XMARKET_OID, xmarket.getObjid());
				spout.put(PARAM_KEY_XMARKET_CODE, xmarket.getXmarketCode());
			}
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * İlgili XMarket nesnesini döndürür.Bulamazsa null döner
	 * 
	 * @param xMarket
	 * @return @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static Xmarket getDefinedXMarket(String xMarket) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<Xmarket> query = session.createQuery("select xmarket from Xmarket as xmarket where xmarket.xmarketCode =:xmarketCode");
			query.setParameter(QUERY_PARAM_X_MARKET_CODE, xMarket);
			query.setMaxResults(1);
			List<Xmarket> xmarketList = query.list();
			
			if (!xmarketList.isEmpty())
				return xmarketList.get(0);
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_GET_ADDITIONAL_DEF <br>
	 * <b>Amac: </b>Tanımlı ek tanım kaydı getirilir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>ADD_DEF_CODE veya ADD_DEF_OID veya BAN_REF_NO <br>
	 * <b>Output:</b> ADD_DEF_CODE,ADD_DEF_OID,BAN_STAT,PAYMENT_BAN_STAT,IS_OPEN,BEAR_NOM_STAT, <br>
	 * <b>Output:</b>USUFRUCT_STAT,BAGLAM,ADD_DEF_DESC
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF)
	public SP getDefinedAddDef(SP spin) throws KSPException {
		SP spout = new SP();

		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("    select addef                         ");
			queryBuilder.append("      from SecAdditionalDef as addef     ");
			
			SecAdditionalDef addDef = null;
			List<SecAdditionalDef> secAdditionalDefList = null;
			
			if (spin.existsKey(PARAM_KEY_ADD_DEF_CODE)) {
				queryBuilder.append(" where addef.addDefCode =:addDefCode ");
				
				Query<SecAdditionalDef> query = session.createQuery(queryBuilder.toString());
				query.setReadOnly(true);
				query.setParameter(QUERY_PARAM_ADD_DEF_CODE, spin.getAsString(PARAM_KEY_ADD_DEF_CODE));
				
				secAdditionalDefList = query.list();
				
				if (secAdditionalDefList.size() == 1) {
					addDef = secAdditionalDefList.get(0);
					
					spout.put(PARAM_KEY_ADD_DEF_CODE, addDef.getAddDefCode());
					spout.put(PARAM_KEY_ADD_DEF_OID, addDef.getObjid());
					spout.put(PARAM_KEY_BAN_STAT, addDef.getBanStat());
					spout.put(PARAM_KEY_PAYMENT_BAN_STAT, addDef.getPaymentBan());
					spout.put(PARAM_KEY_IS_OPEN, addDef.getOpenCloseFlag());
					spout.put(PARAM_KEY_BEAR_NOM_STAT, addDef.getBearNominee());
					spout.put(PARAM_KEY_USUFRUCT_STAT, addDef.getUsufruct());
					spout.put(PARAM_KEY_BAGLAM, addDef.getContext());
					spout.put(PARAM_KEY_ADD_DEF_DESC, addDef.getAddDefDesc());
				}
			}
			else if (spin.existsKey(PARAM_KEY_ADD_DEF_OID)) {
				addDef = session.get(SecAdditionalDef.class, spin.getAsString(PARAM_KEY_ADD_DEF_OID));

				spout.put(PARAM_KEY_ADD_DEF_CODE, addDef.getAddDefCode());
				spout.put(PARAM_KEY_ADD_DEF_OID, addDef.getObjid());
				spout.put(PARAM_KEY_BAN_STAT, addDef.getBanStat());
				spout.put(PARAM_KEY_PAYMENT_BAN_STAT, addDef.getPaymentBan());
				spout.put(PARAM_KEY_IS_OPEN, addDef.getOpenCloseFlag());
				spout.put(PARAM_KEY_BEAR_NOM_STAT, addDef.getBearNominee());
				spout.put(PARAM_KEY_USUFRUCT_STAT, addDef.getUsufruct());
				spout.put(PARAM_KEY_BAGLAM, addDef.getContext());
				spout.put(PARAM_KEY_ADD_DEF_DESC, addDef.getAddDefDesc());
				spout.put(PARAM_KEY_OPEN_CLOSE_FLAG, addDef.getOpenCloseFlag());
			}
			else if (spin.existsKey(PARAM_KEY_BAN_REF_NO)) {
				queryBuilder.append(" where addef.banRefno =:banRefno ");
				
				Query<SecAdditionalDef> query = session.createQuery(queryBuilder.toString());
				query.setReadOnly(true);
				query.setParameter("banRefno", spin.getAsString(PARAM_KEY_BAN_REF_NO));
				secAdditionalDefList = query.list();

				for (int i = 0; i < secAdditionalDefList.size(); ++i) {
					addDef = secAdditionalDefList.get(i);
					
					spout.put(PARAM_KEY_ADD_DEF_LIST, i, PARAM_KEY_ADD_DEF_CODE, addDef.getAddDefCode());
					spout.put(PARAM_KEY_ADD_DEF_LIST, i, PARAM_KEY_ADD_DEF_OID, addDef.getObjid());
					spout.put(PARAM_KEY_ADD_DEF_LIST, i, PARAM_KEY_BAN_STAT, addDef.getBanStat());
					spout.put(PARAM_KEY_ADD_DEF_LIST, i, PARAM_KEY_PAYMENT_BAN_STAT, addDef.getPaymentBan());
					spout.put(PARAM_KEY_ADD_DEF_LIST, i, PARAM_KEY_IS_OPEN, addDef.getOpenCloseFlag());
					spout.put(PARAM_KEY_ADD_DEF_LIST, i, PARAM_KEY_BEAR_NOM_STAT, addDef.getBearNominee());
					spout.put(PARAM_KEY_ADD_DEF_LIST, i, PARAM_KEY_USUFRUCT_STAT, addDef.getUsufruct());
					spout.put(PARAM_KEY_ADD_DEF_LIST, i, PARAM_KEY_BAGLAM, addDef.getContext());
					
					HibernateUtil.evict(addDef);
				}
			}
			else {
				Query<SecAdditionalDef> query = session.createQuery(queryBuilder.toString());
				query.setReadOnly(true);
				
				secAdditionalDefList = query.list();
				
				for (int i = 0; i < secAdditionalDefList.size(); ++i) {
					addDef = secAdditionalDefList.get(i);
					
					spout.put(PARAM_KEY_ADD_DEF_LIST, i, PARAM_KEY_ADD_DEF_CODE_OID, addDef.getObjid());
					spout.put(PARAM_KEY_ADD_DEF_LIST, i, PARAM_KEY_ADD_DEF_CODE, addDef.getAddDefCode());
					spout.put(PARAM_KEY_ADD_DEF_LIST, i, PARAM_KEY_ADD_DEF_DESC, addDef.getAddDefDesc());
					
					HibernateUtil.evict(addDef);
				}
			}
			
			HibernateUtil.evict(addDef);
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}
	
	public static String getAddDefOid(String addDefCode) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		serviceSP.put(PARAM_KEY_ADD_DEF_CODE, addDefCode);
		return ServiceExecuter.execute(serviceSP).getAsString(PARAM_KEY_ADD_DEF_OID);
	}

	/**
	 * 
	 * @param addDefCode
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static SecAdditionalDef getDefinedAddDef(String secAddDefOID, String addDefCode) throws KSPException {
		SecAdditionalDef addDef = null;
		try {
			Session session = HibernateUtil.getSession();
			if (StringUtils.isNotEmpty(addDefCode)) {
				Query<SecAdditionalDef> query = session.createQuery("select addef from SecAdditionalDef as addef where addef.addDefCode =:addDefCode");
				query.setMaxResults(1);
				query.setParameter(QUERY_PARAM_ADD_DEF_CODE, addDefCode);
				
				List<SecAdditionalDef> secAdditionalDefList = query.list();
				
				if (!secAdditionalDefList.isEmpty())
					addDef = secAdditionalDefList.get(0);
			}
			else if (StringUtils.isNotEmpty(secAddDefOID))
				addDef = session.get(SecAdditionalDef.class, secAddDefOID);
			
			HibernateUtil.evict(addDef);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return addDef;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_GET_MIC <br>
	 * <b>Amac: </b>Tanımlı mic mic oid ye göre getirilir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MIC_OID veya MIC veya COUNTRY_CODE veya CITY_CODE <br>
	 * <b>Output:</b>(MIC, INSTITUTION) veya COUNTRY_EXIST veya CITY_EXIST
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_MIC)
	public SP getDefinedMic(SP spin) throws KSPException {
		SP spout = new SP();

		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("   select mic                      ");
			queryBuilder.append("     from Mic as mic               ");
			
			Mic mic = null;
			
			if (spin.existsKey(PARAM_KEY_MIC_OID)) {
				mic = session.get(Mic.class, spin.getAsString(PARAM_KEY_MIC_OID));
				
				if (mic != null) {
					spout.put(PARAM_KEY_MIC, mic.getMic());
					spout.put("INSTITUTION", mic.getInstitution());
				}
			}
			else if (spin.existsKey(PARAM_KEY_MIC)) {
				queryBuilder.append(" where mic.mic=:mic            ");

				Query<Mic> query = session.createQuery(queryBuilder.toString());
				query.setParameter(QUERY_PARAM_MIC, spin.getAsString(PARAM_KEY_MIC));
				
				List<Mic> list = query.list();
				if (!list.isEmpty()) {
					mic = list.get(0);
					spout.put(PARAM_KEY_MIC_OID, mic.getObjid());
					spout.put("INSTITUTION", mic.getInstitution());
				}
			}
			else if (spin.existsKey("COUNTRY_CODE")) {
				queryBuilder.append(" where mic.country=:country    ");

				Query<Mic> query = session.createQuery(queryBuilder.toString());
				query.setParameter("country", spin.getAsString("COUNTRY_CODE"));
				
				List<Mic> list = query.list();
				
				spout.put("COUNTRY_EXIST", !list.isEmpty());
				
			}
			else if (spin.existsKey(PARAM_KEY_CITY_CODE)) {
				queryBuilder.append(" where mic.city=:city          ");

				Query<Mic> query = session.createQuery(queryBuilder.toString());
				query.setParameter("city", spin.getAsString(PARAM_KEY_CITY_CODE));
				
				List<Mic> list = query.list();
				
				spout.put("CITY_EXIST", !list.isEmpty());
				
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * 
	 * @param mic
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static Mic _getDefinedMic(String mic) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<Mic> query = session.createQuery("select mic from Mic as mic where mic.mic =:mic");
			query.setParameter(QUERY_PARAM_MIC, mic);
			query.setMaxResults(1);
			List<Mic> micList = query.list();
			
			if (!micList.isEmpty())
				return micList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;

	}

	/**
	 * <b>Servis adi: </b>SECURITIES_GET_DENOMINATION_US <br>
	 * <b>Amac: </b>Küpür bilgileri bulunur. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> ILKSERINO, SONSERINO, ISIN_CODE, SERIES, SERIES_GROUP, KUPUR, <br>
	 * <b>Input: </b> NOMINEE_BEARER, DIVIDENT_COUPON, PREEMPTIVE_COUPON, ADD_DEF_CODE, CURR_CODE_OID, STAT_ALL <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>LIST</b> CMB_REC_STAT, AMOUNT, PAYMENT_BAN_STAT, START_SERIAL_NO, END_SERIAL_NO, OPPOSE_OID(varsa), CURR_CODE_OID
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_DENOMINATION_US)
	public static SP getDenomination_US(SP spin) throws KSPException {
		SP spout = new SP();

		try {
			Session session = HibernateUtil.getSession();
			
			if (spin.existsKey(PARAM_KEY_ISIN_CODE) 
					&& spin.existsKey(PARAM_KEY_SERIES) 
					&& spin.existsKey(PARAM_KEY_SERIES_GROUP) 
					&& spin.existsKey(PARAM_KEY_KUPUR) 
					&& spin.existsKey(PARAM_KEY_NOMINEE_BEARER) 
					&& spin.existsKey(PARAM_KEY_ADD_DEF_CODE) 
					&& spin.existsKey(PARAM_KEY_CURR_CODE_OID)) {
				
				StringBuilder queryBuilder = new StringBuilder();
				
				queryBuilder.append("          select dem                                                                                ");
				queryBuilder.append("            from Denomination as dem, Isin as isin, SecAdditionalDef as sad                         ");
				queryBuilder.append("           where dem.isin =isin.objid                                                               ");
				queryBuilder.append("             and isin.isin=:isin                                                                    ");
			
				if (spin.getAsString(PARAM_KEY_SERIES).equals(""))
					queryBuilder.append("         and dem.series is null                                                                 ");
				else
					queryBuilder.append("         and dem.series =:series                                                                ");

				if (spin.getAsString(PARAM_KEY_SERIES_GROUP).equals(""))
					queryBuilder.append("         and dem.seriesGroup is null                                                            ");
				else
					queryBuilder.append("         and dem.seriesGroup =:seriesGroup                                                      ");

				queryBuilder.append("             and dem.kupur =:kupur                                                                  ");
				queryBuilder.append("             and dem.nomineeBearer=:nomineeBearer                                                   ");

				if (spin.existsKey(PARAM_KEY_DIVIDENT_COUPON))
					queryBuilder.append("         and dem.dividentCouponno=:dividentCouponno                                             ");
				if (spin.existsKey(PARAM_KEY_PREEMPTIVE_COUPON))
					queryBuilder.append("         and dem.preemptiveCouponno=:preemptiveCouponno                                         ");

				queryBuilder.append("             and dem.secAdditionalDef=sad.objid                                                     ");
				queryBuilder.append("             and sad.addDefCode =:addDefCode                                                        ");
				queryBuilder.append("             and dem.currCode=:currCode                                                             ");

				// BP12'den gelen bir parametre
				if (!spin.existsKey(PARAM_KEY_STAT_ALL))
					queryBuilder.append("         and ( dem.dematerializationStat=:demStat1 or dem.dematerializationStat=:demStat2)"      );

				if (spin.existsKey(PARAM_KEY_ILKSERINO) && spin.existsKey(PARAM_KEY_SONSERINO)) {
					if (spin.getAsString(PARAM_KEY_ILKSERINO).trim().length() > 0) {
						if (spin.getAsString(PARAM_KEY_SONSERINO).trim().length() > 0) {
							queryBuilder.append(" and (    (dem.startSerialno <=:startSerialno  and dem.endSerialno >=:startSerialno)    ");
							queryBuilder.append("       or (dem.startSerialno <=:endSerialno  and dem.endSerialno >=:endSerialno)        ");
							queryBuilder.append("       or (dem.startSerialno >=:startSerialno  and dem.endSerialno <=:endSerialno)      ");
							queryBuilder.append("       or (dem.startSerialno <=:startSerialno  and dem.endSerialno >=:endSerialno)    ) ");
						}
						else {
							queryBuilder.append(" and  (    (dem.startSerialno <=:startSerialno  and dem.endSerialno >=:startSerialno)   ");
							queryBuilder.append("        or (dem.startSerialno >=:startSerialno)                                       ) ");							
						}
					}
					else if (spin.getAsString(PARAM_KEY_SONSERINO).trim().length() > 0) {
						queryBuilder.append("     and  (    (dem.startSerialno <=:endSerialno  and dem.endSerialno >=:endSerialno)       ");
						queryBuilder.append("            or (dem.endSerialno <=:endSerialno)                                           ) ");
					}
				}
				
				queryBuilder.append("        order by dem.startSerialno asc                                                              ");
				
				Query<Denomination> query = session.createQuery(queryBuilder.toString());
				query.setParameter(QUERY_PARAM_ISIN, spin.getAsString(PARAM_KEY_ISIN_CODE));
				
				if (!spin.getAsString(PARAM_KEY_SERIES).equals(""))
					query.setParameter(QUERY_PARAM_SERIES, spin.getAsString(PARAM_KEY_SERIES));
				if (!spin.getAsString(PARAM_KEY_SERIES_GROUP).equals(""))
					query.setParameter(QUERY_PARAM_SERIES_GROUP, spin.getAsString(PARAM_KEY_SERIES_GROUP));
				if (spin.existsKey(PARAM_KEY_DIVIDENT_COUPON))
					query.setParameter(QUERY_PARAM_DIVIDENT_COUPON_NO, new BigDecimal(spin.getAsString(PARAM_KEY_DIVIDENT_COUPON)));
				if (spin.existsKey(PARAM_KEY_PREEMPTIVE_COUPON))
					query.setParameter(QUERY_PARAM_PREEMTIVE_COUPON_NO, new BigDecimal(spin.getAsString(PARAM_KEY_PREEMPTIVE_COUPON)));
				
				if (!spin.existsKey(PARAM_KEY_STAT_ALL)) {
					query.setParameter("demStat1", SecuritiesConstants.DEMATERIALIZATION_STAT_UNKNOWN);
					query.setParameter("demStat2", SecuritiesConstants.DEMATERIALIZATION_STAT_NO);
				}

				if (spin.existsKey(PARAM_KEY_ILKSERINO) && spin.existsKey(PARAM_KEY_SONSERINO)) {
					if (spin.getAsString(PARAM_KEY_ILKSERINO).trim().length() > 0) {
						if (spin.getAsString(PARAM_KEY_SONSERINO).trim().length() > 0) {
							query.setParameter(QUERY_PARAM_START_SERIAL_NO, new BigDecimal(spin.getAsString(PARAM_KEY_ILKSERINO)));
							query.setParameter(QUERY_PARAM_END_SERIAL_NO, new BigDecimal(spin.getAsString(PARAM_KEY_SONSERINO)));
						}
						else
							query.setParameter(QUERY_PARAM_START_SERIAL_NO, new BigDecimal(spin.getAsString(PARAM_KEY_ILKSERINO)));
					}
					else if (spin.getAsString(PARAM_KEY_SONSERINO).trim().length() > 0)
						query.setParameter(QUERY_PARAM_END_SERIAL_NO, new BigDecimal(spin.getAsString(PARAM_KEY_SONSERINO)));
				}

				query.setParameter(QUERY_PARAM_KUPUR, new BigDecimal(spin.getAsString(PARAM_KEY_KUPUR)));
				query.setParameter(QUERY_PARAM_NOMINEE_BEARER, spin.getAsString(PARAM_KEY_NOMINEE_BEARER));
				query.setParameter(QUERY_PARAM_ADD_DEF_CODE, spin.getAsString(PARAM_KEY_ADD_DEF_CODE));
				query.setParameter(QUERY_PARAM_CURR_CODE, spin.getAsString(PARAM_KEY_CURR_CODE_OID));
				
				List<Denomination> list = query.list();
				
				boolean check = false;
				
				if (!list.isEmpty()) {
					
					for (int i = 0; list.size() > 1 && i < list.size() - 1; i++) {
						Denomination den1 = list.get(i);
						Denomination den2 = list.get(i + 1);
						
						if (den1.getEndSerialno().add(new BigDecimal(1)).compareTo(den2.getStartSerialno()) != 0)
							check = true;
					}
					
					Denomination denF = list.get(0);
					Denomination denL = list.get(list.size() - 1);
					
					if (denF.getStartSerialno().compareTo(new BigDecimal(spin.getAsString(PARAM_KEY_ILKSERINO))) > 0)
						check = true;
					if (denL.getEndSerialno().compareTo(new BigDecimal(spin.getAsString(PARAM_KEY_SONSERINO))) < 0)
						check = true;
				}
				
				if (!check) {
					for (int i = 0; i < list.size(); ++i) {
						Denomination dem = list.get(i);
						spout.put(PARAM_KEY_LIST, i, PARAM_KEY_OBJID, dem.getObjid());
						spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_CODE, dem.getIsin());
						spout.put(PARAM_KEY_LIST, i, PARAM_KEY_SERIES, dem.getSeries());
						spout.put(PARAM_KEY_LIST, i, PARAM_KEY_SERIES_GROUP, dem.getSeriesGroup());
						spout.put(PARAM_KEY_LIST, i, PARAM_KEY_KUPUR, dem.getKupur().toString());
						spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ILKSERINO, dem.getStartSerialno().toString());
						spout.put(PARAM_KEY_LIST, i, PARAM_KEY_SONSERINO, dem.getEndSerialno().toString());
						spout.put(PARAM_KEY_LIST, i, PARAM_KEY_PARABIRIMI, dem.getCurrCode());
						spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ADD_DEF_CODE_OID, dem.getSecAdditionalDef());
						spout.put(PARAM_KEY_LIST, i, PARAM_KEY_DESTRUCTION_STAT, dem.getDestructionStat());
						spout.put(PARAM_KEY_LIST, i, PARAM_KEY_DEMATERIALIZATION_STAT, dem.getDematerializationStat());
						spout.put(PARAM_KEY_LIST, i, PARAM_KEY_PAYMENT_BAN_STAT, dem.getPaymentBanStat());
						spout.put(PARAM_KEY_LIST, i,  PARAM_KEY_PAYMENT_BAN_STAT_DESC, dem.getPaymentBanStatDesc());
						HibernateUtil.evict(dem);					
					}
				}
				
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_GET_DENOMINATION <br>
	 * <b>Amac: </b>Küpür bilgileri bulunur. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>ISIN, SERIES, SERIES_GROUP, KUPUR, START_SERIAL_NO, END_SERIAL_NO <br>
	 * <b>Input: </b>ISIN_CODE, NOMINEE_BEARER, DIVIDENT_COUPON, PREEMPTIVE_COUPON, ADD_DEF_CODE <br>
	 * <b>Input: </b>CURR_CODE_OID, STAT_ALL, ISIN_OID, ADD_DEF_CODE_OID, OPPOSE_OID, OPPOSE_SELECTION <br>
	 * <b>Input: </b> (ISIN, TEMETTU_COUPON_NO) veya (ISIN, RUCHAN_COUPON_NO) output : OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>LIST</b>: CANCEL_STAT, DESTRUCTION_STAT, DEMATERIALIZATION_STAT, CMB_REC_STAT, AMOUNT, PAYMENT_BAN_STAT, START_SERIAL_NO, END_SERIAL_NO, OPPOSE_OID(varsa), CURR_CODE_OID
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_DENOMINATION)
	public static SP getDenomination(SP spin) throws KSPException {
		SP spout = new SP();
		
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			
			if (spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT) 
					&& spin.existsKey(PARAM_KEY_ISIN) 
					&& spin.existsKey(PARAM_KEY_ILKSERINO) 
					&& spin.existsKey(PARAM_KEY_SONSERINO) 
					&& spin.existsKey(PARAM_KEY_SERIES) 
					&& spin.existsKey(PARAM_KEY_SERIES_GROUP)
					&& spin.existsKey(PARAM_KEY_KUPUR) 
					&& spin.existsKey(PARAM_KEY_PARABIRIMI)) {
				
				queryBuilder.append("  select dem, secAddDef.addDefCode                                                          ");
				queryBuilder.append("    from Denomination as dem, Currency as cur, Isin as isin, SecAdditionalDef as secAddDef  ");
				queryBuilder.append("   where dem.isin =isin.objid                                                               ");
				queryBuilder.append("     and isin.isin=:isin                                                                    ");
				queryBuilder.append("     and (                                                                                  ");
				queryBuilder.append("              (dem.startSerialno <=:startSerialno and dem.endSerialno >=:startSerialno)     ");
				queryBuilder.append("           or (dem.startSerialno <=:endSerialno   and dem.endSerialno >=:endSerialno)       ");
				queryBuilder.append("           or (dem.startSerialno >=:startSerialno and dem.endSerialno <=:endSerialno)       ");
				queryBuilder.append("           or (dem.startSerialno <=:startSerialno and dem.endSerialno >=:endSerialno)       ");
				queryBuilder.append("         )                                                                                  ");
				queryBuilder.append("     and dem.series=:series                                                                 ");
				
				if (!spin.getAsString(PARAM_KEY_SERIES_GROUP).equals(" "))
					queryBuilder.append(" and dem.seriesGroup=:seriesGroup                                                       ");

				queryBuilder.append("     and dem.kupur=:kupur                                                                   ");
				queryBuilder.append("     and cur.currencyCode=:currCode                                                         ");
				queryBuilder.append("     and dem.currCode=cur.objid                                                             ");
				queryBuilder.append("     and dem.secAdditionalDef=secAddDef.objid                                               ");

				Query<Object[]> query = session.createQuery(queryBuilder.toString());
				
				query.setParameter(QUERY_PARAM_ISIN, spin.getAsString(PARAM_KEY_ISIN));
				query.setParameter(QUERY_PARAM_START_SERIAL_NO, spin.get(PARAM_KEY_ILKSERINO).toBigDecimal());
				query.setParameter(QUERY_PARAM_END_SERIAL_NO, spin.get(PARAM_KEY_SONSERINO).toBigDecimal());
				query.setParameter(QUERY_PARAM_SERIES, spin.getAsString(PARAM_KEY_SERIES));
				
				if (!spin.getAsString(PARAM_KEY_SERIES_GROUP).equals(" "))
					query.setParameter(QUERY_PARAM_SERIES_GROUP, spin.getAsString(PARAM_KEY_SERIES_GROUP));
				
				query.setParameter(QUERY_PARAM_KUPUR, spin.get(PARAM_KEY_KUPUR).toBigDecimal());
				query.setParameter(QUERY_PARAM_CURR_CODE, spin.getAsString(PARAM_KEY_PARABIRIMI));

				List<Object[]> list = query.list();
				for (int i = 0; i < list.size(); i++) {
					Object[] rs = list.get(i);
					Denomination dem = (Denomination) rs[0];
					
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_OBJID, dem.getObjid());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ADD_DEF_CODE, rs[1].toString());
					
					HibernateUtil.evict(dem);
				}
				
				return spout;
			}
			else if (spin.existsKey(PARAM_KEY_ISIN_OID) 
					&& spin.existsKey(PARAM_KEY_SERIES) 
					&& spin.existsKey(PARAM_KEY_SERIES_GROUP) 
					&& spin.existsKey(PARAM_KEY_KUPUR) 
					&& spin.existsKey(PARAM_KEY_NOMINEE_BEARER) 
					&& spin.existsKey(PARAM_KEY_START_SERIAL_NO) 
					&& spin.existsKey(PARAM_KEY_END_SERIAL_NO) 
					&& spin.existsKey(PARAM_KEY_ADD_DEF_CODE_OID) 
					&& spin.existsKey(PARAM_KEY_CURR_CODE_OID)) {

				queryBuilder.append("  select dem                                                                             ");
				queryBuilder.append("    from Denomination as dem                                                             ");
				queryBuilder.append("   where dem.isin = :isinOid                                                             ");
				queryBuilder.append("     and dem.series = :series                                                            ");
				queryBuilder.append("     and dem.kupur = :kupur                                                              ");
				queryBuilder.append("     and (                                                                               ");
				queryBuilder.append("              (dem.startSerialno <=:startSerialno and dem.endSerialno >=:startSerialno)  ");
				queryBuilder.append("           or (dem.startSerialno <=:endSerialno   and dem.endSerialno >=:endSerialno)    ");
				queryBuilder.append("           or (dem.startSerialno >=:startSerialno and dem.endSerialno <=:endSerialno)    ");
				queryBuilder.append("           or (dem.startSerialno <=:startSerialno and dem.endSerialno >=:endSerialno)    ");
				queryBuilder.append("         )                                                                               ");
				
				if (!spin.getAsString(PARAM_KEY_NOMINEE_BEARER).equals(""))
					queryBuilder.append(" and dem.nomineeBearer = :nomBearer                                                  ");
				else
					queryBuilder.append(" and dem.nomineeBearer is null                                                       ");

				queryBuilder.append("     and dem.secAdditionalDef = :addDefCodeOid                                           ");
				queryBuilder.append("     and dem.currCode = :currCodeOid                                                     ");
				
				if (!spin.getAsString(PARAM_KEY_SERIES_GROUP).equals(""))
					queryBuilder.append(" and dem.seriesGroup =:seriesGroup                                                   ");
				else
					queryBuilder.append(" and dem.seriesGroup is null                                                         ");
				
				Query<Denomination> query = session.createQuery(queryBuilder.toString());
				
				query.setParameter(QUERY_PARAM_SERIES, spin.getAsString(PARAM_KEY_SERIES));
				query.setParameter(QUERY_PARAM_START_SERIAL_NO, new BigDecimal(spin.getAsString(PARAM_KEY_START_SERIAL_NO)));
				query.setParameter(QUERY_PARAM_END_SERIAL_NO, new BigDecimal(spin.getAsString(PARAM_KEY_END_SERIAL_NO)));
				query.setParameter(QUERY_PARAM_KUPUR, new BigDecimal(spin.getAsString(PARAM_KEY_KUPUR)));
				query.setParameter("addDefCodeOid", spin.getAsString(PARAM_KEY_ADD_DEF_CODE_OID));
				query.setParameter("currCodeOid", spin.getAsString(PARAM_KEY_CURR_CODE_OID));
				
				if (!spin.getAsString(PARAM_KEY_NOMINEE_BEARER).equals(""))
					query.setParameter("nomBearer", spin.getAsString(PARAM_KEY_NOMINEE_BEARER));
				if (!spin.getAsString(PARAM_KEY_SERIES_GROUP).equals(""))
					query.setParameter(QUERY_PARAM_SERIES_GROUP, spin.getAsString(PARAM_KEY_SERIES_GROUP));
				
				query.setParameter(QUERY_PARAM_ISIN_OID, spin.getAsString(PARAM_KEY_ISIN_OID));

				List<Denomination> list = query.list();
				
				for (int i = 0; i < list.size(); i++) {
					Denomination dem = list.get(i);
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_OBJID, dem.getObjid());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_DESTRUCTION_STAT, dem.getDestructionStat());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_DEMATERIALIZATION_STAT, dem.getDematerializationStat());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_PAYMENT_BAN_STAT, dem.getPaymentBanStat());
					spout.put(PARAM_KEY_LIST, i, "SPKKAYITDURUMU", dem.getCmbRecStat());
					spout.put(PARAM_KEY_LIST, i, "IPTALDURUMU", dem.getCancelStat());
					spout.put(PARAM_KEY_LIST, i, "RUCHANKUPONNO", dem.getPreemptiveCouponno().toString());
					spout.put(PARAM_KEY_LIST, i, "TEMETTUKUPONNO", dem.getDividentCouponno().toString());
					spout.put(PARAM_KEY_LIST, i, "HAMILMINAMILMI", dem.getNomineeBearer());
					HibernateUtil.evict(dem);
				}
				
				return spout;

			}
			else if (spin.existsKey(PARAM_KEY_ISIN) &&
					spin.existsKey(PARAM_KEY_SERIES) &&
					spin.existsKey(PARAM_KEY_SERIES_GROUP) &&
					spin.existsKey(PARAM_KEY_KUPUR) &&
					spin.existsKey(PARAM_KEY_START_SERIAL_NO) &&
					spin.existsKey(PARAM_KEY_END_SERIAL_NO)) {
				
				queryBuilder.append("  select dem                                 ");
				queryBuilder.append("    from Denomination as dem, Isin as isin   ");
				queryBuilder.append("   where dem.isin =isin.objid                ");
				queryBuilder.append("     and isin.isin=:isin                     ");
				queryBuilder.append("     and dem.kupur =:kupur                   ");
				queryBuilder.append("     and dem.startSerialno <=:startSerialno  ");
				queryBuilder.append("     and dem.endSerialno >=:endSerialno      ");

				Query<Denomination> query = null;
				boolean isQueryExecute = false;
				
				if (!spin.getAsString(PARAM_KEY_SERIES).equals("") && !spin.getAsString(PARAM_KEY_SERIES_GROUP).equals("")) {
					
					queryBuilder.append("     and dem.series =:series                 ");
					queryBuilder.append("     and dem.seriesGroup =:seriesGroup       ");
					
					query = session.createQuery(queryBuilder.toString());

					query.setParameter(QUERY_PARAM_ISIN, spin.getAsString(PARAM_KEY_ISIN));
					query.setParameter(QUERY_PARAM_SERIES, spin.getAsString(PARAM_KEY_SERIES));
					query.setParameter(QUERY_PARAM_SERIES_GROUP, spin.getAsString(PARAM_KEY_SERIES_GROUP));
					query.setParameter(QUERY_PARAM_KUPUR, new BigDecimal(spin.getAsString(PARAM_KEY_KUPUR)));
					query.setParameter(QUERY_PARAM_START_SERIAL_NO, new BigDecimal(spin.getAsString(PARAM_KEY_ILKSERINO)));
					query.setParameter(QUERY_PARAM_END_SERIAL_NO, new BigDecimal(spin.getAsString(PARAM_KEY_SONSERINO)));
					
					isQueryExecute = true;
				}
				else if (spin.getAsString(PARAM_KEY_SERIES).equals("") && !spin.getAsString(PARAM_KEY_SERIES_GROUP).equals("")) {
					
					queryBuilder.append("     and dem.series is null                  ");
					queryBuilder.append("     and dem.seriesGroup =:seriesGroup       ");
					
					query = session.createQuery(queryBuilder.toString());

					query.setParameter(QUERY_PARAM_ISIN, spin.getAsString(PARAM_KEY_ISIN));
					query.setParameter(QUERY_PARAM_SERIES_GROUP, spin.getAsString(PARAM_KEY_SERIES_GROUP));
					query.setParameter(QUERY_PARAM_KUPUR, new BigDecimal(spin.getAsString(PARAM_KEY_KUPUR)));
					query.setParameter(QUERY_PARAM_START_SERIAL_NO, new BigDecimal(spin.getAsString(PARAM_KEY_ILKSERINO)));
					query.setParameter(QUERY_PARAM_END_SERIAL_NO, new BigDecimal(spin.getAsString(PARAM_KEY_SONSERINO)));
					
					isQueryExecute = true;

				}
				else if (!spin.getAsString(PARAM_KEY_SERIES).equals("") && spin.getAsString(PARAM_KEY_SERIES_GROUP).equals("")) {
					
					queryBuilder.append("     and dem.series =:series                 ");
					queryBuilder.append("     and dem.seriesGroup is null             ");
					
					query = session.createQuery(queryBuilder.toString());

					query.setParameter(QUERY_PARAM_ISIN, spin.getAsString(PARAM_KEY_ISIN));
					query.setParameter(QUERY_PARAM_SERIES, spin.getAsString(PARAM_KEY_SERIES));
					query.setParameter(QUERY_PARAM_KUPUR, new BigDecimal(spin.getAsString(PARAM_KEY_KUPUR)));
					query.setParameter(QUERY_PARAM_START_SERIAL_NO, new BigDecimal(spin.getAsString(PARAM_KEY_ILKSERINO)));
					query.setParameter(QUERY_PARAM_END_SERIAL_NO, new BigDecimal(spin.getAsString(PARAM_KEY_SONSERINO)));
					
					isQueryExecute = true;

				}
				else if (spin.getAsString(PARAM_KEY_SERIES).equals("") && spin.getAsString(PARAM_KEY_SERIES_GROUP).equals("")) {
					
					queryBuilder.append("     and dem.series is null                  ");
					queryBuilder.append("     and dem.seriesGroup is null             ");
					
					query = session.createQuery(queryBuilder.toString());

					query.setParameter(QUERY_PARAM_ISIN, spin.getAsString(PARAM_KEY_ISIN));
					query.setParameter(QUERY_PARAM_KUPUR, new BigDecimal(spin.getAsString(PARAM_KEY_KUPUR)));
					query.setParameter(QUERY_PARAM_START_SERIAL_NO, new BigDecimal(spin.getAsString(PARAM_KEY_ILKSERINO)));
					query.setParameter(QUERY_PARAM_END_SERIAL_NO, new BigDecimal(spin.getAsString(PARAM_KEY_SONSERINO)));
					
					isQueryExecute = true;

				}
				
				if(isQueryExecute) {
					query.setMaxResults(1);
					List<Denomination> denominationList = query.list();
					
					if(!denominationList.isEmpty()) {
						Denomination denomination = denominationList.get(0);
						spout.put(PARAM_KEY_DENOMINATION_OID, denomination.getObjid());
						spout.put(PARAM_KEY_AMOUNT, denomination.getAmount());
						return spout;
					}
				}
				
			}
			else if (spin.existsKey(PARAM_KEY_ISIN_CODE) 
					&& spin.existsKey(PARAM_KEY_SERIES) 
					&& spin.existsKey(PARAM_KEY_SERIES_GROUP) 
					&& spin.existsKey(PARAM_KEY_KUPUR) 
					&& spin.existsKey(PARAM_KEY_NOMINEE_BEARER) 
					&& spin.existsKey(PARAM_KEY_DIVIDENT_COUPON) 
					&& spin.existsKey(PARAM_KEY_PREEMPTIVE_COUPON) 
					&& spin.existsKey(PARAM_KEY_ADD_DEF_CODE) 
					&& spin.existsKey(PARAM_KEY_CURR_CODE_OID)) {

				queryBuilder.append("  select dem                                                                           ");
				queryBuilder.append("    from Denomination as dem, Isin as isin, SecAdditionalDef as sad                    ");
				queryBuilder.append("   where dem.isin =isin.objid                                                          ");
				queryBuilder.append("     and isin.isin=:isin                                                               ");

				if (spin.getAsString(PARAM_KEY_SERIES).equals(""))
					queryBuilder.append(" and dem.series is null                                                            ");
				else
					queryBuilder.append(" and dem.series =:series                                                           ");

				if (spin.getAsString(PARAM_KEY_SERIES_GROUP).equals(""))
					queryBuilder.append(" and dem.seriesGroup is null                                                       ");
				else
					queryBuilder.append(" and dem.seriesGroup =:seriesGroup                                                 ");
				
				queryBuilder.append("     and dem.kupur =:kupur                                                             ");
				queryBuilder.append("     and dem.nomineeBearer=:nomineeBearer                                              ");
				queryBuilder.append("     and dem.dividentCouponno=:dividentCouponno                                        ");
				queryBuilder.append("     and dem.preemptiveCouponno=:preemptiveCouponno                                    ");
				queryBuilder.append("     and dem.secAdditionalDef=sad.objid                                                ");
				queryBuilder.append("     and sad.addDefCode =:addDefCode                                                   ");
				queryBuilder.append("     and dem.currCode=:currCode                                                        ");

				// BP12'den gelen bir parametre
				if (!spin.existsKey(PARAM_KEY_STAT_ALL))
					queryBuilder.append(" and ( dem.dematerializationStat=:demStat1 or dem.dematerializationStat=:demStat2) ");

				if (spin.existsKey(PARAM_KEY_START_SERIAL_NO) && spin.existsKey(PARAM_KEY_END_SERIAL_NO)) {
					queryBuilder.append(" and dem.startSerialno<=:startSerialno                                             ");
					queryBuilder.append(" and dem.endSerialno>=:endSerialno                                                 ");
				}

				Query<Denomination> query = session.createQuery(queryBuilder.toString());
				query.setParameter(QUERY_PARAM_ISIN, spin.getAsString(PARAM_KEY_ISIN_CODE));
				
				if (!spin.getAsString(PARAM_KEY_SERIES).equals(""))
					query.setParameter(QUERY_PARAM_SERIES, spin.getAsString(PARAM_KEY_SERIES));
				if (!spin.getAsString(PARAM_KEY_SERIES_GROUP).equals(""))
					query.setParameter(QUERY_PARAM_SERIES_GROUP, spin.getAsString(PARAM_KEY_SERIES_GROUP));
				
				query.setParameter(QUERY_PARAM_KUPUR, new BigDecimal(spin.getAsString(PARAM_KEY_KUPUR)));
				query.setParameter(QUERY_PARAM_NOMINEE_BEARER, spin.getAsString(PARAM_KEY_NOMINEE_BEARER));
				query.setParameter(QUERY_PARAM_DIVIDENT_COUPON_NO, new BigDecimal(spin.getAsString(PARAM_KEY_DIVIDENT_COUPON)));
				query.setParameter(QUERY_PARAM_PREEMTIVE_COUPON_NO, new BigDecimal(spin.getAsString(PARAM_KEY_PREEMPTIVE_COUPON)));
				query.setParameter(QUERY_PARAM_ADD_DEF_CODE, spin.getAsString(PARAM_KEY_ADD_DEF_CODE));
				query.setParameter(QUERY_PARAM_CURR_CODE, spin.getAsString(PARAM_KEY_CURR_CODE_OID));

				if (!spin.existsKey(PARAM_KEY_STAT_ALL)) {
					query.setParameter("demStat1", SecuritiesConstants.DEMATERIALIZATION_STAT_UNKNOWN);
					query.setParameter("demStat2", SecuritiesConstants.DEMATERIALIZATION_STAT_NO);
				}
				
				if (spin.existsKey(PARAM_KEY_START_SERIAL_NO) && spin.existsKey(PARAM_KEY_END_SERIAL_NO)) {
					query.setParameter(QUERY_PARAM_START_SERIAL_NO, new BigDecimal(spin.getAsString(PARAM_KEY_START_SERIAL_NO)));
					query.setParameter(QUERY_PARAM_END_SERIAL_NO, new BigDecimal(spin.getAsString(PARAM_KEY_END_SERIAL_NO)));
				}
				
				Denomination denomination = null;
				List<Denomination> denominationList = query.list();
				for (int i = 0; i < denominationList.size(); ++i) {
					denomination = denominationList.get(i);
					
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_CANCEL_STAT, denomination.getCancelStat());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_DESTRUCTION_STAT, denomination.getDestructionStat());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_DEMATERIALIZATION_STAT, denomination.getDematerializationStat());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_CMB_REC_STAT, denomination.getCmbRecStat());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_AMOUNT, denomination.getAmount());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_PAYMENT_BAN_STAT, denomination.getPaymentBanStat());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_START_SERIAL_NO, denomination.getStartSerialno().toString());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_END_SERIAL_NO, denomination.getEndSerialno().toString());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_OPPOSE_OID, Tools.defaultEmptyIfNull(denomination.getOpposeIdOid()));
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_CURR_CODE_OID, Tools.defaultEmptyIfNull(denomination.getCurrCode()));

					HibernateUtil.evict(denomination);
				}
				
				return spout;
			}
			else if (spin.existsKey(PARAM_KEY_START_SERIAL_NO) &&
					spin.existsKey(PARAM_KEY_END_SERIAL_NO) &&
					spin.existsKey(PARAM_KEY_SERIES) &&
					spin.existsKey(PARAM_KEY_SERIES_GROUP) &&
					spin.existsKey(PARAM_KEY_KUPUR) &&
					spin.existsKey(PARAM_KEY_NOMINEE_BEARER) &&
					spin.existsKey(PARAM_KEY_DIVIDENT_COUPON_NO) &&
					spin.existsKey(PARAM_KEY_PREEMPTIVE_COUPON_NO)) {
				
				queryBuilder.append("  select dem                                         ");
				queryBuilder.append("    from Denomination as dem                         ");
				queryBuilder.append("   where dem.nomineeBearer =:nomineeBearer           ");
				queryBuilder.append("     and dem.dividentCouponno =:dividentCouponno     ");
				queryBuilder.append("     and dem.preemptiveCouponno =:preemptiveCouponno ");
				queryBuilder.append("     and dem.startSerialno <=:startSerialno          ");
				queryBuilder.append("     and dem.kupur =:kupur                           ");
				queryBuilder.append("     and dem.endSerialno >=:endSerialno              ");

				if (spin.getAsString(PARAM_KEY_SERIES).equals(""))
					queryBuilder.append(" and dem.series is null                          ");
				else
					queryBuilder.append(" and dem.series =:series                         ");

				if (spin.getAsString(PARAM_KEY_SERIES_GROUP).equals(""))
					queryBuilder.append(" and dem.seriesGroup is null                     ");
				else
					queryBuilder.append(" and dem.seriesGroup =:seriesGroup               ");

				Query<Denomination> query = session.createQuery(queryBuilder.toString());

				if (!spin.getAsString(PARAM_KEY_SERIES).equals(""))
					query.setParameter(QUERY_PARAM_SERIES, spin.getAsString(PARAM_KEY_SERIES));
				if (!spin.getAsString(PARAM_KEY_SERIES_GROUP).equals(""))
					query.setParameter(QUERY_PARAM_SERIES_GROUP, spin.getAsString(PARAM_KEY_SERIES_GROUP));
				
				query.setParameter(QUERY_PARAM_START_SERIAL_NO, spin.getAsString(PARAM_KEY_START_SERIAL_NO));
				query.setParameter(QUERY_PARAM_END_SERIAL_NO, spin.getAsString(PARAM_KEY_END_SERIAL_NO));
				query.setParameter(QUERY_PARAM_KUPUR, new BigDecimal(spin.getAsString(PARAM_KEY_KUPUR)));
				query.setParameter(QUERY_PARAM_PREEMTIVE_COUPON_NO, new BigDecimal(spin.getAsString(PARAM_KEY_PREEMPTIVE_COUPON_NO)));
				query.setParameter(QUERY_PARAM_DIVIDENT_COUPON_NO, new BigDecimal(spin.getAsString(PARAM_KEY_DIVIDENT_COUPON_NO)));
				query.setParameter(QUERY_PARAM_NOMINEE_BEARER, spin.getAsString(PARAM_KEY_NOMINEE_BEARER));
				query.setMaxResults(1);
				
				List<Denomination> denominationList = query.list();
				if (!denominationList.isEmpty()) {
					Denomination dem = denominationList.get(0);
					
					spout.put(PARAM_KEY_DENOMINATION_OID, dem.getObjid());
					spout.put(PARAM_KEY_CMB_REC_STAT, dem.getCmbRecStat());
					spout.put(PARAM_KEY_DEM_STAT, dem.getDematerializationStat());
					spout.put(PARAM_KEY_DESTRUCTION_STAT, dem.getDestructionStat());
					spout.put(PARAM_KEY_CANCEL_STAT, dem.getCancelStat());
					spout.put(PARAM_KEY_AMOUNT, dem.getAmount());
					
					return spout;
				}
			}
			else if (spin.existsKey(PARAM_KEY_ISIN_OID) && spin.existsKey(PARAM_KEY_ADD_DEF_CODE_OID)) {

				Query<Denomination> query = session.createQuery("select dem from Denomination as dem where dem.isin =:isinOid and dem.secAdditionalDef =:addDefOid");
				query.setParameter(QUERY_PARAM_ISIN_OID, spin.getAsString(PARAM_KEY_ISIN_OID));
				query.setParameter("addDefOid", spin.getAsString(PARAM_KEY_ADD_DEF_CODE_OID));
				
				List<Denomination> denominationList = query.list();
				
				for (int i = 0; i < denominationList.size(); ++i) {
					Denomination dem = denominationList.get(i);
					
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_DENOMINATION_OID, dem.getObjid());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_CMB_REC_STAT, dem.getCmbRecStat());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_DEM_STAT, dem.getDematerializationStat());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_DESTRUCTION_STAT, dem.getDestructionStat());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_CANCEL_STAT, dem.getCancelStat());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_AMOUNT, dem.getAmount());
					spout.put(PARAM_KEY_LIST, i, "RUCHAN", dem.getPreemptiveCouponno());
					spout.put(PARAM_KEY_LIST, i, "TEMETTU", dem.getDividentCouponno());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_OPPOSE_OID, Tools.defaultEmptyIfNull(dem.getOpposeIdOid()));
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_CURR_CODE_OID, Tools.defaultEmptyIfNull(dem.getCurrCode()));
						
					HibernateUtil.evict(dem);
				}
				
				return spout;
			}
			else if (spin.existsKey(PARAM_KEY_OPPOSE_OID)) {
				
				Query<Denomination> query = session.createQuery("select dem from Denomination as dem where dem.opposeIdOid=:opposeOid ");
				query.setParameter("opposeOid", spin.getAsString(PARAM_KEY_OPPOSE_OID));
				
				List<Denomination> list = query.list();
				
				for (int i = 0; i < list.size(); ++i) {
					Denomination dem = list.get(i);
					
					spout.put(PARAM_KEY_LIST, i, "START_SERIALNO", dem.getStartSerialno().toString());
					spout.put(PARAM_KEY_LIST, i, "END_SERIALNO", dem.getEndSerialno().toString());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_SERIES, dem.getSeries());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_SERIES_GROUP, dem.getSeriesGroup());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_NOMINEE_BEARER, dem.getNomineeBearer());
					spout.put(PARAM_KEY_LIST, i, "DIVIDENT_COUPONNO", dem.getDividentCouponno());
					spout.put(PARAM_KEY_LIST, i, "PREEMPTIVE_COUPONNO", dem.getPreemptiveCouponno());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_KUPUR, dem.getKupur());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_AMOUNT, dem.getAmount());
					spout.put(PARAM_KEY_LIST, i, "DENOMINATION_ID_OID", dem.getObjid());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_OPPOSE_OID, Tools.defaultEmptyIfNull(dem.getOpposeIdOid()));
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_CURR_CODE_OID, Tools.defaultEmptyIfNull(dem.getCurrCode()));
					
					HibernateUtil.evict(dem);
				}
				
				return spout;

			}
			else if (spin.existsKey(PARAM_KEY_ISIN_OID) && spin.existsKey("OPPOSE_SELECTION")) {

				Query<Denomination> query = session.createQuery("select dem from Denomination as dem where dem.isin =:isinOid and dem.opposeIdOid is not null ");
				query.setParameter(QUERY_PARAM_ISIN_OID, spin.getAsString(PARAM_KEY_ISIN_OID));
				
				List<Denomination> list = query.list();
				
				for (int i = 0; i < list.size(); ++i) {
					Denomination dem = list.get(i);
					
					spout.put(PARAM_KEY_LIST, i, "START_SERIALNO", dem.getStartSerialno().toString());
					spout.put(PARAM_KEY_LIST, i, "END_SERIALNO", dem.getEndSerialno().toString());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_SERIES, dem.getSeries());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_SERIES_GROUP, dem.getSeriesGroup());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_NOMINEE_BEARER, dem.getNomineeBearer());
					spout.put(PARAM_KEY_LIST, i, "DIVIDENT_COUPONNO", dem.getDividentCouponno().toString());
					spout.put(PARAM_KEY_LIST, i, "PREEMPTIVE_COUPONNO", dem.getPreemptiveCouponno().toString());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_KUPUR, dem.getKupur());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_AMOUNT, dem.getAmount());
					spout.put(PARAM_KEY_LIST, i, "DENOMINATION_ID_OID", dem.getObjid());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_OPPOSE_OID, Tools.defaultEmptyIfNull(dem.getOpposeIdOid()));
					
					HibernateUtil.evict(dem);
				}
				
				return spout;
			}
			else if (spin.existsKey(PARAM_KEY_ISIN_OID) && spin.existsKey(PARAM_KEY_SERIES)) {
				Query<Denomination> query = session.createQuery("select dem from Denomination as dem where dem.isin =:isinOid and dem.series =:series ");
				query.setParameter(QUERY_PARAM_ISIN_OID, spin.getAsString(PARAM_KEY_ISIN_OID));
				query.setParameter(QUERY_PARAM_SERIES, spin.getAsString(PARAM_KEY_SERIES));
				
				List<Denomination> list = query.list();
				
				for (int i = 0; i < list.size(); ++i) {
					Denomination dem = list.get(i);
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_DENOMINATION_OID, dem.getObjid());
					HibernateUtil.evict(dem);
				}
				
				return spout;
			}
			else if (spin.existsKey(PARAM_KEY_ISIN_OID)) {

				Query<Denomination> query = session.createQuery("select dem from Denomination as dem where dem.isin =:isinOid");
				query.setParameter(QUERY_PARAM_ISIN_OID, spin.getAsString(PARAM_KEY_ISIN_OID));
				
				List<Denomination> list = query.list();
				
				for (int i = 0; i < list.size(); i++) {
					Denomination dem = list.get(i);
					
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_DENOMINATION_OID, dem.getObjid());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_CMB_REC_STAT, dem.getCmbRecStat());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_DEM_STAT, dem.getDematerializationStat());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_DESTRUCTION_STAT, dem.getDestructionStat());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_CANCEL_STAT, dem.getCancelStat());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_AMOUNT, dem.getAmount());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_OPPOSE_OID, Tools.defaultEmptyIfNull(dem.getOpposeIdOid()));

					HibernateUtil.evict(dem);
				}
				
				return spout;

			}
			else if (spin.existsKey(PARAM_KEY_ISIN) && spin.existsKey(PARAM_KEY_TEMETTU_COUPON_NO)) {
				String isin = spin.getAsString(PARAM_KEY_ISIN);
				BigDecimal temettuCouponNo = spin.get(PARAM_KEY_TEMETTU_COUPON_NO).toBigDecimal();
				
				Query<Denomination> query = session.createQuery("select deno from  Denomination as deno, Isin as isin where deno.isin =isin.objid and isin.isin=:isin and deno.dividentCouponno =:dividentCouponno");
				query.setParameter(QUERY_PARAM_ISIN, isin);
				query.setParameter(QUERY_PARAM_DIVIDENT_COUPON_NO, temettuCouponNo);
				
				List<Denomination> list = query.list();
				
				for (int i = 0; i < list.size(); i++) {
					Denomination dem = list.get(i);
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_OID, dem.getObjid());
					HibernateUtil.evict(dem);
				}
			}
			else if (spin.existsKey(PARAM_KEY_ISIN) && spin.existsKey(PARAM_KEY_RUCHAN_COUPON_NO)) {
				String isin = spin.getAsString(PARAM_KEY_ISIN);
				BigDecimal ruchanCouponNo = spin.get(PARAM_KEY_RUCHAN_COUPON_NO).toBigDecimal();
				
				Query<Denomination> query = session.createQuery("select deno from  Denomination as deno, Isin as isin where deno.isin=isin.objid and isin.isin =:isin and deno.preemptiveCouponno =:preemptiveCouponno");
				query.setParameter(QUERY_PARAM_ISIN, isin);
				query.setParameter(QUERY_PARAM_PREEMTIVE_COUPON_NO, ruchanCouponNo);
				
				List<Denomination> list = query.list();
				
				for (int i = 0; i < list.size(); i++) {
					Denomination dem = list.get(i);
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_OID, dem.getObjid());
					HibernateUtil.evict(dem);
				}
			}
			else if (spin.existsKey(PARAM_KEY_CURR_CODE)) {
				Query<Denomination> query = session.createQuery("select den from Denomination as den, Currency curr where den.currCode=curr.objid and curr.currencyCode=:currCode");
				query.setParameter(QUERY_PARAM_CURR_CODE, spin.getAsString(PARAM_KEY_CURR_CODE));
				
				List<Denomination> list = query.list();
				
				for (int i = 0; i < list.size(); i++) {
					Denomination dem = list.get(i);
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_CURR_CODE, dem.getCurrCode());
					HibernateUtil.evict(dem);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * Küpür bilgilerini döndürür...
	 * 
	 * @return
	 * @throwsKSPException
	 */
	@SuppressWarnings("unchecked")
	public static Denomination _getDenominationInfo(SP spin) throws KSPException {
		Denomination denomination = null;

		try {
			Session session = HibernateUtil.getSession();
			
			if (spin.existsAndNotBlank("DENOM_OID"))
				denomination = session.get(Denomination.class, spin.getAsString("DENOM_OID"));
			else {
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("  select dem ");
				queryBuilder.append("    from Denomination as dem, Currency as curr, Isin as isin   ");
				queryBuilder.append("   where dem.isin =isin.objid                                  ");
				queryBuilder.append("     and dem.currCode=curr.objid                               ");
				queryBuilder.append("     and isin.isin=:isin                                       ");
				queryBuilder.append("     and dem.kupur =:kupur                                     ");
				queryBuilder.append("     and dem.startSerialno <=:startSerialno                    ");
				queryBuilder.append("     and dem.endSerialno >=:endSerialno                        ");
				queryBuilder.append("     and curr.currencyCode=:currencyCode                       ");
				
				if (spin.existsAndNotBlank(PARAM_KEY_TERTIBI))
					queryBuilder.append(" and dem.series =:series                                   ");
				if (spin.existsAndNotBlank(PARAM_KEY_TERTIPGRUBU))
					queryBuilder.append(" and dem.seriesGroup =:seriesGroup                         ");
				if (spin.existsAndNotBlank(PARAM_KEY_NAMA_HAMILINE))
					queryBuilder.append(" and dem.nomineeBearer=:nomineeBearer                      ");
				
				Query<Denomination> query = session.createQuery(queryBuilder.toString());
				
				query.setParameter(QUERY_PARAM_ISIN, spin.getAsString(PARAM_KEY_ISIN));
				query.setParameter(QUERY_PARAM_KUPUR, new BigDecimal(spin.getAsString(PARAM_KEY_KUPUR)));
				query.setParameter(QUERY_PARAM_START_SERIAL_NO, new BigDecimal(spin.getAsString(PARAM_KEY_ILKSERINO)));
				query.setParameter(QUERY_PARAM_END_SERIAL_NO, new BigDecimal(spin.getAsString(PARAM_KEY_SONSERINO)));
				query.setParameter(QUERY_PARAM_CURRENCY_CODE, spin.getAsString(PARAM_KEY_PARABIRIMI));
				
				if (spin.existsAndNotBlank(PARAM_KEY_TERTIBI))
					query.setParameter(QUERY_PARAM_SERIES, spin.getAsString(PARAM_KEY_TERTIBI));
				if (spin.existsAndNotBlank(PARAM_KEY_TERTIPGRUBU))
					query.setParameter(QUERY_PARAM_SERIES_GROUP, spin.getAsString(PARAM_KEY_TERTIPGRUBU));
				if (spin.existsAndNotBlank(PARAM_KEY_NAMA_HAMILINE))
					query.setParameter(QUERY_PARAM_NOMINEE_BEARER, spin.getAsString(PARAM_KEY_NAMA_HAMILINE));

				query.setMaxResults(1);

				List<Denomination> denominationList = query.list();
				
				if (!denominationList.isEmpty())
					denomination = denominationList.get(0);
			}
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return denomination;
	}

	/**
	 * Küpür bilgilerini döndürür...
	 * 
	 * @param addDefCode
	 * @return @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static Denomination _getDenominationInfoForOppose(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select distinct dem                       ");
			queryBuilder.append("    from Denomination dem, Isin as isin     ");
			queryBuilder.append("   where dem.isin =isin.objid               ");
			queryBuilder.append("     and isin.isin =:isin                   ");
			queryBuilder.append("     and dem.nomineeBearer =:nomineeBearer  ");
			queryBuilder.append("     and dem.kupur =:kupur                  ");
			queryBuilder.append("     and dem.startSerialno <=:startSerialno ");
			queryBuilder.append("     and dem.endSerialno >=:endSerialno     ");
			queryBuilder.append("     and dem.secAdditionalDef =:addDefOid   ");
			queryBuilder.append("     and dem.currCode =:currCodeOid         ");

			if (!StringUtils.isEmpty(spin.getAsString(PARAM_KEY_SERIES)))
				queryBuilder.append(" and dem.series =:series                ");
			else 
				queryBuilder.append(" and dem.series is null                 ");
			
			if (!StringUtils.isEmpty(spin.getAsString(PARAM_KEY_SERIES_GROUP)))
				queryBuilder.append(" and dem.seriesGroup =:seriesGroup      ");
			else
				queryBuilder.append(" and dem.seriesGroup is null            ");
			
			Query<Denomination> query = session.createQuery(queryBuilder.toString());
			
			query.setParameter(QUERY_PARAM_ISIN, spin.getAsString(PARAM_KEY_ISIN));
			query.setParameter(QUERY_PARAM_START_SERIAL_NO, new BigDecimal(spin.getAsString(PARAM_KEY_START_SERIAL_NO)));
			query.setParameter(QUERY_PARAM_END_SERIAL_NO, new BigDecimal(spin.getAsString(PARAM_KEY_END_SERIAL_NO)));
			query.setParameter(QUERY_PARAM_KUPUR, new BigDecimal(spin.getAsString(PARAM_KEY_KUPUR)));
			query.setParameter(QUERY_PARAM_NOMINEE_BEARER, spin.getAsString(PARAM_KEY_NOMINEE_BEARER));
			query.setParameter("addDefOid", spin.getAsString(PARAM_KEY_ADD_DEF_OID));
			query.setParameter("currCodeOid", spin.getAsString(PARAM_KEY_CURR_CODE_OID));
			
			if (!spin.getAsString(PARAM_KEY_SERIES).equals(""))
				query.setParameter(QUERY_PARAM_SERIES, spin.getAsString(PARAM_KEY_SERIES));
			if (!spin.getAsString(PARAM_KEY_SERIES_GROUP).equals(""))
				query.setParameter(QUERY_PARAM_SERIES_GROUP, spin.getAsString(PARAM_KEY_SERIES_GROUP));

			query.setMaxResults(1);
			
			List<Denomination> denominationList = query.list();
			
			if (!denominationList.isEmpty())
				return denominationList.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * Küpür bilgilerini döndürür...
	 * 
	 * @param addDefCode
	 * @return @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static Denomination _getDenominationInfoForNew(String isin, String series, String seriesGroup, String kupur, String startSerialno, String endSerialno, String currencyCode, String nomineeBearer) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select dem                                                                           ");
			queryBuilder.append("    from Denomination as dem, Currency as curr, Isin as isin                           ");
			queryBuilder.append("   where dem.isin =isin.objid                                                          ");
			queryBuilder.append("     and isin.isin =:isin                                                              ");
			queryBuilder.append("     and dem.kupur =:kupur                                                             ");
			queryBuilder.append("     and(    (dem.startSerialno <=:startSerialno and dem.endSerialno >=:startSerialno) ");
			queryBuilder.append("          or (dem.startSerialno <=:endSerialno   and dem.endSerialno >=:endSerialno)   ");
			queryBuilder.append("          or (dem.startSerialno >=:startSerialno and dem.endSerialno <=:endSerialno)   ");
			queryBuilder.append("          or (dem.startSerialno <=:startSerialno and dem.endSerialno >=:endSerialno)   ");
			queryBuilder.append("         )            		                                                            "); 
			queryBuilder.append("     and dem.currCode=curr.objid                                                       ");
			queryBuilder.append("     and curr.currencyCode=:currencyCode            		                            ");
			queryBuilder.append("     and dem.nomineeBearer=:nomineeBearer		                                        ");
			
			if ((series.trim().length() > 0) && !(series).equals(""))
				queryBuilder.append(" and dem.series =:series                                                           ");
			else
				queryBuilder.append(" and dem.series is null                                                            ");
			if ((seriesGroup.trim().length() > 0) && !(seriesGroup).equals(""))
				queryBuilder.append(" and dem.seriesGroup = :seriesGroup                                                ");
			else
				queryBuilder.append(" and dem.seriesGroup is null and                                                   ");
			
			Query<Denomination> query = session.createQuery(queryBuilder.toString());
			
			if ((series.trim().length() > 0) && !(series).equals(""))
				query.setParameter(QUERY_PARAM_SERIES, series);
			if ((seriesGroup.trim().length() > 0) && !(seriesGroup).equals(""))
				query.setParameter(QUERY_PARAM_SERIES_GROUP, seriesGroup);

			query.setParameter(QUERY_PARAM_ISIN, isin);
			query.setParameter(QUERY_PARAM_KUPUR, new BigDecimal(kupur));
			query.setParameter(QUERY_PARAM_START_SERIAL_NO, new BigDecimal(startSerialno));
			query.setParameter(QUERY_PARAM_END_SERIAL_NO, new BigDecimal(endSerialno));
			query.setParameter(QUERY_PARAM_CURRENCY_CODE, currencyCode);
			query.setParameter(QUERY_PARAM_NOMINEE_BEARER, nomineeBearer);
			query.setMaxResults(1);
			
			List<Denomination> denominationList = query.list();
			
			if (!denominationList.isEmpty())
				return denominationList.get(0);
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_GET_SECURITY_DISTRESS_PRICE <br>
	 * <b>Amac: </b>Güncel kıymet fiyat bilgisini getirir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>(ISIN_MIC_OID, PRICE_DATE) veya ISIN_MIC_OID <br>
	 * <b>Output:</b>(SECURITY_PRICE, WEIGTED_PRICE) veya (SECURITY_PRICE, WEIGTED_PRICE, SECPRICE_DATE)
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_SECURITY_DISTRESS_PRICE)
	public SP getSecurityDistressPrice(SP spin) throws KSPException {
		SP spout = new SP();

		try {
			Session session = HibernateUtil.getSession();

			BigDecimal securityPrice = new BigDecimal(0);
			String controlDate = CacheUtil.getGeneralParamByKeyCode("SECURITY_DISTRESS_PRICE_CONTROL_DATE", "20080202").getKeyValue();

			if (spin.existsKey(PARAM_KEY_ISIN_MIC_OID) && spin.existsKey(PARAM_KEY_PRICE_DATE)) {
				
				if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(spin.getAsString(PARAM_KEY_PRICE_DATE)), new MKKDateTime(controlDate))) {
					Query<SecurityPrice> query = session.createQuery("select sp from SecurityPrice sp where sp.isinMicOid = :isinMicOid and sp.exchPriceDate = to_date(:priceDate,'YYYYMMDD') ");
					query.setParameter(QUERY_PARAM_ISIN_MIC_OID, spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
					query.setParameter(QUERY_PARAM_PRICE_DATE, spin.getAsString(PARAM_KEY_PRICE_DATE));

					List<SecurityPrice> securityPriceList = query.list();
					if (securityPriceList.isEmpty()) {
						SecurityPrice secPrice = securityPriceList.get(0);
						
						if (secPrice.getClosingPriceS2() == null) 
							spout.put(PARAM_KEY_SECURITY_PRICE, securityPrice);
						else
							spout.put(PARAM_KEY_SECURITY_PRICE, secPrice.getClosingPriceS2());
						
						if (secPrice.getWeightedAvgPrice() == null)
							spout.put(PARAM_KEY_WEIGTED_PRICE, securityPrice);
						else 
							spout.put(PARAM_KEY_WEIGTED_PRICE, secPrice.getWeightedAvgPrice());
						
						HibernateUtil.evict(secPrice);
						
						return spout;
					}
				}
				else {
					Query<DistressSecurityPrice> query = session.createQuery("select sp from DistressSecurityPrice sp where sp.isinMicOid = :isinMicOid and sp.exchPriceDate = to_date(:priceDate,'YYYYMMDD') ");
					query.setParameter(QUERY_PARAM_ISIN_MIC_OID, spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
					query.setParameter(QUERY_PARAM_PRICE_DATE, spin.getAsString(PARAM_KEY_PRICE_DATE));

					List<DistressSecurityPrice> distressSecurityPriceList = query.list();
					if (!distressSecurityPriceList.isEmpty()) {
						DistressSecurityPrice secPrice = distressSecurityPriceList.get(0);
						
						if (secPrice.getDistressPrice() == null) 
							spout.put(PARAM_KEY_SECURITY_PRICE, securityPrice);
						else
							spout.put(PARAM_KEY_SECURITY_PRICE, secPrice.getDistressPrice());
						
						HibernateUtil.evict(secPrice);
						
						return spout;
					}
				}
			}
			else if (spin.existsKey(PARAM_KEY_ISIN_MIC_OID)) {
				
				Query<DistressSecurityPrice> query = session.createQuery("select sp from DistressSecurityPrice sp where sp.isinMicOid=:isinMicOid order by sp.exchPriceDate desc");
				query.setParameter(QUERY_PARAM_ISIN_MIC_OID, spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
				query.setMaxResults(1);
				
				List<DistressSecurityPrice> distressSecurityPriceList = query.list();
				
				if (!distressSecurityPriceList.isEmpty()) {
					DistressSecurityPrice secPrice = distressSecurityPriceList.get(0);
					
					if (secPrice.getDistressPrice() == null)
						spout.put(PARAM_KEY_SECURITY_PRICE, securityPrice);
					else
						spout.put(PARAM_KEY_SECURITY_PRICE, secPrice.getDistressPrice());
					
					spout.put(PARAM_KEY_SECPRICE_DATE, secPrice.getExchPriceDate());
					
					if (secPrice.getOriginalDate() != null)
						spout.put(PARAM_KEY_SECPRICE_ORIGINAL_DATE, secPrice.getOriginalDate());
					else
						spout.put(PARAM_KEY_SECPRICE_ORIGINAL_DATE, secPrice.getExchPriceDate());
					
					HibernateUtil.evict(secPrice);
					
					return spout;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_GET_SECURITY_PRICE <br>
	 * <b>Amac: </b>Güncel kıymet fiyat bilgisini getirir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>(ISIN_MIC_OID, PRICE_DATE) veya ISIN_MIC_OID <br>
	 * <b>Output:</b>(SECURITY_PRICE, WEIGTED_PRICE) veya (SECURITY_PRICE, WEIGTED_PRICE, SECPRICE_DATE)
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_SECURITY_PRICE)
	public SP getTodaySecurityPrice(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			BigDecimal securityPrice = new BigDecimal(0);
			List<SecurityPrice> securityPriceList = null;
			SecurityPrice secPrice = null;

			if (spin.existsKey(PARAM_KEY_ISIN_MIC_OID) && spin.existsKey(PARAM_KEY_PRICE_DATE)) {
				
				Query<SecurityPrice> query = session.createQuery("select sp from SecurityPrice sp where sp.isinMicOid=:isinMicOid and sp.exchPriceDate=to_date(:priceDate,'YYYYMMDD') ");
				query.setParameter(QUERY_PARAM_ISIN_MIC_OID, spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
				query.setParameter(QUERY_PARAM_PRICE_DATE, spin.getAsString(PARAM_KEY_PRICE_DATE));
				
				securityPriceList = query.list();
				
				if (!securityPriceList.isEmpty()) {
					secPrice = securityPriceList.get(0);
					
					if (secPrice.getClosingPriceS2() == null)
						spout.put(PARAM_KEY_SECURITY_PRICE, securityPrice);
					else 
						spout.put(PARAM_KEY_SECURITY_PRICE, secPrice.getClosingPriceS2());

					if (secPrice.getWeightedAvgPrice() == null)
						spout.put(PARAM_KEY_WEIGTED_PRICE, securityPrice);
					else 
						spout.put(PARAM_KEY_WEIGTED_PRICE, secPrice.getWeightedAvgPrice());

					HibernateUtil.evict(secPrice);
					
					return spout;
				}
			}
			else if (spin.existsKey(PARAM_KEY_ISIN_MIC_OID)) {
				
				Query<SecurityPrice> query = session.createQuery("select sp from SecurityPrice sp where sp.isinMicOid=:isinMicOid order by sp.exchPriceDate desc");
				query.setParameter(QUERY_PARAM_ISIN_MIC_OID, spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
				query.setMaxResults(1);
				
				securityPriceList = query.list();
				
				if (!securityPriceList.isEmpty()) {
					secPrice = securityPriceList.get(0);
					
					if (secPrice.getClosingPriceS2() == null)
						spout.put(PARAM_KEY_SECURITY_PRICE, securityPrice);
					else
						spout.put(PARAM_KEY_SECURITY_PRICE, secPrice.getClosingPriceS2());

					if (secPrice.getWeightedAvgPrice() == null)
						spout.put(PARAM_KEY_WEIGTED_PRICE, securityPrice);
					else 
						spout.put(PARAM_KEY_WEIGTED_PRICE, secPrice.getWeightedAvgPrice());

					
					if (secPrice.getOriginalDate() != null)
						spout.put(PARAM_KEY_SECPRICE_ORIGINAL_DATE, secPrice.getOriginalDate());
					else
						spout.put(PARAM_KEY_SECPRICE_ORIGINAL_DATE, secPrice.getExchPriceDate());
					
					spout.put(PARAM_KEY_SECPRICE_DATE, secPrice.getExchPriceDate());

					HibernateUtil.evict(secPrice);
					
					return spout;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_GET_CLOSEST_NONZERO_SECURITY_PRICE <br>
	 * <b>Amac: </b>Kıymetin Sıfıra eşit olmayan son fiyat bilgisini getirir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>(ISIN_MIC_OID, PRICE_DATE) veya ISIN_MIC_OID <br>
	 * <b>Output:</b>(SECURITY_PRICE, WEIGTED_PRICE) veya (SECURITY_PRICE, WEIGTED_PRICE, SECPRICE_DATE)
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_CLOSEST_NONZERO_SECURITY_PRICE)
	public SP getClosestNonZeroSecurityPrice(SP spin) throws KSPException {
		SP spout = new SP();
		
		try {
			Session session = HibernateUtil.getSession();
			if (spin.existsKey(PARAM_KEY_ISIN_MIC_OID)) {

				String akOnayTarihi = Tools.defaultIfEmpty(spin.getAsString("AK_ONAY_TARIHI"), new MKKDateTime(true).toDateString());

				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("   select spr                                                                           ");
				queryBuilder.append("     from SecurityPrice spr                                                             ");
				queryBuilder.append("    where spr.isinMicOid=:isinMicOid                                                    ");
				queryBuilder.append("      and spr.exchPriceDate=                                                            ");
				queryBuilder.append("                          (                                                             ");
				queryBuilder.append("                           select max(spr1.exchPriceDate)                               ");
				queryBuilder.append("                             from SecurityPrice spr1            		                 ");
				queryBuilder.append("                            where spr1.isinMicOid=:isinMicOid            		         ");
				queryBuilder.append("                              and spr1.closingPriceS2 > 0            		             ");
				queryBuilder.append("                              and spr1.exchPriceDate<=to_date(:akOnayTarihi,'YYYYMMDD') ");
				queryBuilder.append("                              and spr1.recordStatus='A'            		             ");
				queryBuilder.append("                          )            		                                         ");
				queryBuilder.append(" order by spr.exchPriceDate desc            		                                     ");

				Query<SecurityPrice> query = session.createQuery(queryBuilder.toString());
				query.setParameter(QUERY_PARAM_ISIN_MIC_OID, spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
				query.setParameter("akOnayTarihi", akOnayTarihi);
				query.setMaxResults(1);
				
				List<SecurityPrice> securityPriceList = query.list();
				if (!securityPriceList.isEmpty()) {
					BigDecimal securityPrice = new BigDecimal(0);
					SecurityPrice secPrice = securityPriceList.get(0);
					
					if (secPrice.getClosingPriceS2() == null)
						spout.put(PARAM_KEY_SECURITY_PRICE, securityPrice);
					else
						spout.put(PARAM_KEY_SECURITY_PRICE, secPrice.getClosingPriceS2());
					
					if (secPrice.getWeightedAvgPrice() == null)
						spout.put(PARAM_KEY_WEIGTED_PRICE, securityPrice);
					else
						spout.put(PARAM_KEY_WEIGTED_PRICE, secPrice.getWeightedAvgPrice());
					
					spout.put(PARAM_KEY_SECPRICE_DATE, secPrice.getExchPriceDate());

					if (secPrice.getOriginalDate() != null)
						spout.put(PARAM_KEY_SECPRICE_ORIGINAL_DATE, secPrice.getOriginalDate());
					else
						spout.put(PARAM_KEY_SECPRICE_ORIGINAL_DATE, secPrice.getExchPriceDate());
					
					return spout;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * 
	 * @param spObjid
	 * @param isinMicOid
	 * @param stockPriceDate
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static String _getDefinedSecPrice(String spObjid, String isinMicOid, String stockPriceDate) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   select sp                                                   ");
			queryBuilder.append("     from SecurityPrice sp                                     ");
			
			if (StringUtils.isNotEmpty(spObjid))
				queryBuilder.append(" where sp.objid = :objid                                   ");
			else if (StringUtils.isNotEmpty(isinMicOid) && StringUtils.isNotEmpty(stockPriceDate)) {
				queryBuilder.append(" where sp.exchPriceDate=to_date(:stokPriceDate,'YYYYMMDD') ");
				queryBuilder.append("   and sp.isinMicOid=:isinMicOid            		        ");				
			}
			
			Query<SecurityPrice> query = session.createQuery(queryBuilder.toString());
			query.setReadOnly(true);
			
			if (StringUtils.isNotEmpty(spObjid))
				query.setParameter(QUERY_PARAM_OBJID, spObjid);
			else if (StringUtils.isNotEmpty(isinMicOid) && StringUtils.isNotEmpty(stockPriceDate)) {
				query.setParameter("stokPriceDate", stockPriceDate);
				query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			}
			
			List<SecurityPrice> list = query.list();
			if (!list.isEmpty()) {
				SecurityPrice price = list.get(0);
				HibernateUtil.evict(price);
				return price.getObjid();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * 
	 * @param spObjid
	 * @return
	 * @throws KSPException
	 */
	public static SecurityPriceLog _getDefinedSecPriceLogByOid(String spObjid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			SecurityPriceLog securityPriceLog = session.get(SecurityPriceLog.class, spObjid);
			if (securityPriceLog!=null)
				return securityPriceLog;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * 
	 * @param isinMicOid
	 * @param exchPriceDate
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static SecurityPriceLog _getDefinedSecPriceLogByIsinMicOidExchPriceDate(String isinMicOid, String exchPriceDate) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select sp                                                     ");
			queryBuilder.append("   from SecurityPriceLog sp                                    ");
			queryBuilder.append("  where sp.isinMicOid = :isinMicOid                            ");
			queryBuilder.append("    and sp.exchPriceDate = to_date(:exchPriceDate, 'yyyymmdd') ");
			queryBuilder.append("    and sp.recStat = 'A'            		                    ");
			
			Query<SecurityPriceLog> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			query.setParameter(QUERY_PARAM_EXCH_PRICE_DATE, exchPriceDate);
			
			List<SecurityPriceLog> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * <b>Servis adi: </b> SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID <br>
	 * <b>Amac: </b>Kıymet sınıf kodu bulunur. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> ISIN_MIC_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>SEC_CLASS_CODE_OID
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID)
	public static SP getSecClassCodeOidByIsinMicOid(SP spin) throws KSPException {
		SP spout = new SP();
		
		try {
			if (spin.existsKey(PARAM_KEY_ISIN_MIC_OID)) {
				Session session = HibernateUtil.getSession();
				
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append(" select sc                                                ");
				queryBuilder.append("   from Isin isin, IsinsMic im, SecType st, SecClasses sc ");
				queryBuilder.append("  where isin.objid = im.isin                              ");
				queryBuilder.append("    and isin.detClassCode = st.secTypeCode                ");
				queryBuilder.append("    and st.secClassCodeOid = sc.objid            		   ");
				queryBuilder.append("    and im.objid = :isinMicOid            		           ");

				Query<SecClasses> query = session.createQuery(queryBuilder.toString());

				query.setParameter(QUERY_PARAM_ISIN_MIC_OID, spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
				query.setReadOnly(true);
				List<SecClasses> list = query.list();

				if (!list.isEmpty()) {
					SecClasses sec = list.get(0);
					spout.put(PARAM_KEY_SEC_CLASS_CODE_OID, sec.getObjid());
					spout.put(PARAM_KEY_SEC_CLASS_CODE, sec.getSecClassCode());
					spout.put(PARAM_KEY_SEC_CLASS_DESC, sec.getSecClassDesc());
					HibernateUtil.evict(sec);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: </b> SECURITIES_IS_SEC_CLASS_CODE_IS_DEFINED <br>
	 * <b>Amac: </b>Kıymet sınıfı tanımlı mı kontrol edilir <br>
	 * <b>Spect: </b> - <br>
	 * <b>Input: </b> SEC_CLASS_CODE_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>EXIST
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_IS_SEC_CLASS_CODE_IS_DEFINED)
	public SP isSecClassCodeIsDefined(SP spin) throws KSPException {
		SP spout = new SP();
		
		try {
			if (spin.existsKey(PARAM_KEY_SEC_CLASS_CODE)) {
				Session session = HibernateUtil.getSession();
				Query<SecClasses> query = session.createQuery("select sc from SecClasses sc where sc.secClassCode like :secClassCode");
				query.setParameter(QUERY_PARAM_SEC_CLASS_CODE, spin.getAsString(PARAM_KEY_SEC_CLASS_CODE));
				List<SecClasses> list = query.list();
				
				if (list.isEmpty())
					spout.put(PARAM_KEY_SEC_CLASS_CODE_OID, "");
				else {
					SecClasses sc = list.get(0);
					spout.put(PARAM_KEY_SEC_CLASS_CODE_OID, sc.getObjid());
					HibernateUtil.evict(sc);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: </b>SEC_GET_SEC_CLASS <br>
	 * <b>Amac: </b>Kıymet türü bulunur. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>SEC_CODE veya SEC_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>SEC_TYPE_OID veya SEC_TYPE_CODE
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.SEC_GET_SEC_CLASS)
	public static SP getSecClass(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();

			List<Object[]> secClassTypeIterator = null;
			List<SecClasses> secClassesIterator = null;
			
			SecClasses secClass;
			if (spin.existsKey(PARAM_KEY_SEC_CLASS_CODE)) {
				secClass = new SecClassesModel().findBySecClassCode(spin.getAsString(PARAM_KEY_SEC_CLASS_CODE));
				if (secClass != null) {
					putSecClassValues(spout, secClass);
					spout.put(PARAM_KEY_SEC_CLASS_TITLE, secClass.getTitle());								
				}

			}
			else if (spin.existsKey(PARAM_KEY_SEC_CLASS_OID)) {
				secClass = CacheHelper.getCacheByOid(spin.getAsString(PARAM_KEY_SEC_CLASS_OID), SecClasses.class);
				if (secClass != null) {
					putSecClassValues(spout, secClass);
					spout.put(PARAM_KEY_SEC_CLASS_TITLE, secClass.getTitle());					
				}
			}
			else if (spin.existsKey(PARAM_KEY_ISIN)) {
				
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append(" select sc, st.secTypeCode                   ");
				queryBuilder.append("   from Isin isin, SecType st, SecClasses sc ");
				queryBuilder.append("  where isin.detClassCode = st.secTypeCode   ");
				queryBuilder.append("    and st.secClassCodeOid = sc.objid        ");
				queryBuilder.append("    and isin.isin = :isin            		  ");
				
				Query<Object[]> query = session.createQuery(queryBuilder.toString());

				query.setParameter(QUERY_PARAM_ISIN, spin.getAsString(PARAM_KEY_ISIN));
				query.setReadOnly(true);
				secClassTypeIterator = query.list();
				Object[] resultList;
				String secTypeCode;
				
				if (!secClassTypeIterator.isEmpty()) {
					resultList = secClassTypeIterator.get(0);
					secClass = (SecClasses) resultList[0];
					secTypeCode = (String) resultList[1];

					spout.put(PARAM_KEY_ISIN, spin.getAsString(PARAM_KEY_ISIN));
					spout.put("SEC_CLASS_OBJID", secClass.getObjid());
					spout.put(PARAM_KEY_SEC_CLASS_CODE, secClass.getSecClassCode());
					spout.put(PARAM_KEY_SEC_CLASS_DESC, secClass.getSecClassDesc());
					spout.put("COMM_LIMIT", secClass.getCommLimit());
					spout.put(PARAM_KEY_SEC_TYPE_CODE, secTypeCode);
				}
			}
			else if (spin.existsKey(PARAM_KEY_ISIN_OID)) {
				
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append(" select sc                   ");
				queryBuilder.append("   from Isin isin, SecType st, SecClasses sc ");
				queryBuilder.append("  where isin.detClassCode = st.secTypeCode   ");
				queryBuilder.append("    and st.secClassCodeOid = sc.objid        ");
				queryBuilder.append("    and isin.objid = :objid            	  ");
				
				Query<SecClasses> query = session.createQuery(queryBuilder.toString());

				query.setParameter(QUERY_PARAM_OBJID, spin.getAsString(PARAM_KEY_ISIN_OID));
				query.setReadOnly(true);
				secClassesIterator = query.list();
				if (!secClassesIterator.isEmpty()) {
					secClass = secClassesIterator.get(0);
					spout.put("SEC_CLASS_OBJID", secClass.getObjid());
					spout.put(PARAM_KEY_SEC_CLASS_CODE, secClass.getSecClassCode());
					spout.put(PARAM_KEY_SEC_CLASS_DESC, secClass.getSecClassDesc());
					spout.put("COMM_LIMIT", secClass.getCommLimit());
				}
			}
			else if (spin.existsKey(PARAM_KEY_SEC_TYPE_CODE)) {
				Query<Object[]> query = session.createQuery("select sc, st from SecClasses sc, SecType st where sc.objid = st.secClassCodeOid and st.secTypeCode =:sectypeCode ");

				query.setParameter("sectypeCode", spin.getAsString(PARAM_KEY_SEC_TYPE_CODE));
				query.setReadOnly(true);
				secClassTypeIterator = query.list();
				Object[] resultList;
				SecType secType;
				if (!secClassTypeIterator.isEmpty()) {
					resultList = secClassTypeIterator.get(0);
					secClass = (SecClasses) resultList[0];
					secType = (SecType) resultList[1];
					putSecClassValues(spout, secClass);
					spout.put(PARAM_KEY_SEC_TYPE_DESC, secType.getSecTypeDesc());
				}
			}
			else if (spin.existsKey(PARAM_KEY_SEC_TYPE_OID)) {
				Query<SecClasses> query = session.createQuery("select sc from SecClasses sc, SecType st where sc.objid = st.secClassCodeOid and st.objid =:secTypeOid ");

				query.setParameter("secTypeOid", spin.getAsString(PARAM_KEY_SEC_TYPE_OID));
				query.setReadOnly(true);
				secClassesIterator = query.list();
				if (!secClassesIterator.isEmpty()) {
					secClass = secClassesIterator.get(0);
					putSecClassValues(spout, secClass);
				}
			}
			else {
				List<SecClasses> secClassesList = CacheHelper.getCacheAllListByCacheName(SecClasses.class);
				int index = 0;
				for (SecClasses secClasses : secClassesList) {
					spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_SEC_CLASS_OID, secClasses.getObjid());
					spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_SEC_CLASS_CODE, secClasses.getSecClassCode());
					spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_SEC_CLASS_DESC, secClasses.getSecClassDesc());
					spout.put(PARAM_KEY_RESULT_LIST, index, PARAM_KEY_SEC_CLASS_TITLE, secClasses.getTitle());
					index++;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}
	
	/**
	 * 
	 * @param spIn
	 * @param secClasses
	 */
	private static void putSecClassValues(SP spIn, SecClasses secClasses) {
		spIn.put(PARAM_KEY_SEC_CLASS_OID, secClasses.getObjid());
		spIn.put(PARAM_KEY_SEC_CLASS_CODE, secClasses.getSecClassCode());
		spIn.put(PARAM_KEY_SEC_CLASS_DESC, secClasses.getSecClassDesc());
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_GET_MIC_ENDEKS <br>
	 * <b>Amac: </b>Girilen mic ve endeks koduna göre sistemde tanımlı olan micendeks kaydı getirilir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MIC, ENDEKS_CODE <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>ENDEKS_OID
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_MIC_ENDEKS)
	public SP getMicEndeksDefined(SP spin) throws KSPException {
		SP spout = new SP();
		
		if (spin.existsKey(PARAM_KEY_MIC) && spin.existsKey(PARAM_KEY_ENDEKS_CODE)) {
			try {
				Session session = HibernateUtil.getSession();
				Query<MicEndeks> query = session.createQuery("select sec from MicEndeks as sec, Mic as mic where sec.micOid=mic.objid and mic.mic=:micCode and sec.endeksCode=:endeksCode ");

				query.setParameter("micCode", spin.getAsString(PARAM_KEY_MIC));
				query.setParameter(QUERY_PARAM_ENDEKS_CODE, spin.getAsString(PARAM_KEY_ENDEKS_CODE));
				List<MicEndeks> list  = query.list();
				if (!list.isEmpty())
					spout.put("ENDEKS_OID", list.get(0).getObjid());
			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}
		}
		
		return spout;
	}

	/**
	 * 
	 * @param endeksKod
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static MicEndeks _getEndeks(String endeksKod, String endeksOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			
			if (StringUtils.isNotEmpty(endeksKod)) {
				queryBuilder.append(" select endeks                     ");
				queryBuilder.append("   from MicEndeks as endeks        ");
				queryBuilder.append("  where endeks.endeksCode =:endeks ");				
			}
			else if (StringUtils.isNotEmpty(endeksOid)) {
				queryBuilder.append(" select endeks                     ");
				queryBuilder.append("   from MicEndeks as endeks        ");
				queryBuilder.append("  where endeks.objid =:endeksOid   ");				
			}

			if(queryBuilder.length() > 0) {
				Query<MicEndeks> query = session.createQuery(queryBuilder.toString());

				if (StringUtils.isNotEmpty(endeksKod))
					query.setParameter("endeks", endeksKod);
				else if (StringUtils.isNotEmpty(endeksOid))
					query.setParameter("endeksOid", endeksOid);

				query.setMaxResults(1);
				
				List<MicEndeks> list = query.list();
				
				if (!list.isEmpty())
					return list.get(0);
			
			}
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_GET_ISIN_ENDEKS <br>
	 * <b>Amac: </b>Girilen isinmic oid ve endeks koduna göre veya sadece isin mic oid ye göre ilgili isinendeks bilgisi getirilir <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>ISIN_MIC_OID, ENDEKS_CODE <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>ENDEKS_OID
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static SP getIsinEndeksDefined(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			if (spin.existsKey(PARAM_KEY_ISIN_MIC_OID) && spin.existsKey(PARAM_KEY_ENDEKS_CODE)) {
				
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append(" select isin                                  ");
				queryBuilder.append("   from IsinEndeks as isin, MicEndeks as mic  ");
				queryBuilder.append("  where isin.endeksOid=mic.objid              ");
				queryBuilder.append("    and mic.endeksCode=:endeksCode            ");
				
				if(spin.existsKey(PARAM_KEY_OP_STAT))
					queryBuilder.append("and isin.opStat =:opStat                  ");
				
				queryBuilder.append("    and isin.isinMicOid=:isinMicOid           ");
				
				Query<IsinEndeks> query = session.createQuery(queryBuilder.toString());

				if (spin.existsKey(PARAM_KEY_OP_STAT))
					query.setParameter(QUERY_PARAM_OP_STAT, spin.getAsString(PARAM_KEY_OP_STAT));
				
				query.setParameter(QUERY_PARAM_ENDEKS_CODE, spin.getAsString(PARAM_KEY_ENDEKS_CODE));
				query.setParameter(QUERY_PARAM_ISIN_MIC_OID, spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
				
				List<IsinEndeks> list = query.list();

				if (!list.isEmpty())
					spout.put("ENDEKS_OID", list.get(0).getObjid());
				
			}
			else if (spin.existsKey(PARAM_KEY_ISIN_MIC_OID)) {
				Query<MicEndeks> query = session.createQuery("select mic from IsinEndeks as isin, MicEndeks as mic where isin.endeksOid=mic.objid and isin.isinMicOid=:isinMicOid");
				query.setParameter(QUERY_PARAM_ISIN_MIC_OID, spin.getAsString(PARAM_KEY_ISIN_MIC_OID));

				List<MicEndeks> list = query.list();

				if (!list.isEmpty())
					spout.put(PARAM_KEY_ENDEKS_CODE, (list.get(0)).getEndeksCode());
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		
		return spout;
	}

	/**
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static IsinEndeks getIsinEndeksDefinedSP(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			if (spin.existsKey(PARAM_KEY_ISIN_MIC_OID) && spin.existsKey(PARAM_KEY_ENDEKS_CODE)) {
				
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append(" select isin                                  ");
				queryBuilder.append("   from IsinEndeks as isin, MicEndeks as mic  ");
				queryBuilder.append("  where isin.endeksOid=mic.objid              ");
				queryBuilder.append("    and mic.endeksCode=:endeksCode            ");
				queryBuilder.append("    and isin.isinMicOid=:isinMicOid           ");
				queryBuilder.append("    and isin.opStat=:opStat                   ");
				
				Query<IsinEndeks> query = session.createQuery(queryBuilder.toString());

				query.setParameter(QUERY_PARAM_ENDEKS_CODE, spin.getAsString(PARAM_KEY_ENDEKS_CODE));
				query.setParameter(QUERY_PARAM_ISIN_MIC_OID, spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
				query.setParameter(QUERY_PARAM_OP_STAT, SecuritiesConstants.STAT_GIRIS);
				List<IsinEndeks> list = query.list();
				
				if (list.size() == 1)
					return list.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static List<IsinEndeks> getIsinEndekList(String isinsMicOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<IsinEndeks> query = session.createQuery("select isinIndex from IsinEndeks isinIndex where isinIndex.isinMicOid = :isinMicOid and isinIndex.opStat = :opStat");

			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinsMicOid);
			query.setParameter(QUERY_PARAM_OP_STAT, SecuritiesConstants.STAT_GIRIS);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return Collections.emptyList();
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_PORTF_CODE_DEFINED <br>
	 * <b>Amac: </b>Portfoy koduna göre ilgili sistemde tanımlı olup olmadığını döndürür <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>PORTF_CODE <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>EXIST
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_PORTF_CODE_DEFINED)
	public SP isPortfolioDefined(SP spin) throws KSPException {
		SP spout = new SP();
		
		try {
			String portfolioCode = spin.getAsString(PARAM_KEY_PORTF_CODE);
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select portf.portfolioDesc                   ");
			queryBuilder.append("    from Portfolio as portf                    ");
			queryBuilder.append("   where portf.portfolioCode =:portfoliocode   ");
						
			if (spin.existsKey(PARAM_KEY_MBR_ID_OID))
				queryBuilder.append(" and portf.memberCodeOid =:memberIdOid     ");
			else if (spin.existsKey(PARAM_KEY_MEMBER_CODE) && spin.existsKey(PARAM_KEY_PORTF_CODE)) {
				queryBuilder.setLength(0);
				
				queryBuilder.append(" select portf.portfolioDesc                ");
				queryBuilder.append("   from Portfolio as portf, Member as mbr  ");
				queryBuilder.append("  where portf.portfolioCode =:portfCode    ");
				queryBuilder.append("    and portf.memberCodeOid=mbr.objid      ");
				queryBuilder.append("    and mbr.mbrId=:memberCode              ");
			}
			
			Query<String> query = session.createQuery(queryBuilder.toString());
		
			if (!spin.existsKey(PARAM_KEY_MEMBER_CODE))
				query.setParameter("portfoliocode", portfolioCode);
			if (spin.existsKey(PARAM_KEY_MBR_ID_OID))
				query.setParameter("memberIdOid", spin.getAsString(PARAM_KEY_MBR_ID_OID));
			else if (spin.existsKey(PARAM_KEY_MEMBER_CODE) && spin.existsKey(PARAM_KEY_PORTF_CODE)) {
				query.setParameter("portfCode", spin.getAsString(PARAM_KEY_PORTF_CODE));
				query.setParameter("memberCode", spin.getAsString(PARAM_KEY_MEMBER_CODE));
			}
			
			List<String> list = query.list();
			
			if (!list.isEmpty()) {
				spout.put(PARAM_KEY_EXIST, "true");
				String portfolio = list.get(0);
				spout.put("PORTF_DESC", portfolio);
			}
			else
				spout.put(PARAM_KEY_EXIST, "false");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * İlgili kıymet türünün tanımlı olup olmadığının kontrolü
	 * 
	 * @param addDefCode
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public static boolean isSecurityTypeDefined(String secTypeCode) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<Object[]> query = session.createQuery("select secType from SecType as secType where secType.secTypeCode =:secTypeCode");
			query.setParameter("secTypeCode", secTypeCode);
			query.setMaxResults(1);
			List<Object[]> list = query.list();
			return !list.isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_GET_DEFINED_ALL_FUNDTYPE <br>
	 * <b>Amac: </b>Fon türü bulunur <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>FON_TURU <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li><b>LIST</b>: SEC_TYPE_OID, SEC_TYPE_CODE, SEC_TYPE_DESC
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_DEFINED_ALL_FUNDTYPE)
	public SP getDefinedAllFundType(SP spin) throws KSPException {
		SP spout = new SP();
		
		try {
			Session session = HibernateUtil.getSession();
			Query<Object[]> query = session.createQuery("select secType.objid,secType.secTypeCode, secType.secTypeDesc from SecType as secType where secType.secTypeCode like :fonType ");
			
			if (spin.existsKey(PARAM_KEY_FON_TURU) && !spin.getAsString(PARAM_KEY_FON_TURU).equals(""))
				query.setParameter("fonType", spin.getAsString(PARAM_KEY_FON_TURU).trim() + "%");
			else
				query.setParameter("fonType", "F%");

			List<Object[]> list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				Object[] row = list.get(i);
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_SEC_TYPE_OID, row[0].toString());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_SEC_TYPE_CODE, row[1].toString());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_SEC_TYPE_DESC, row[2].toString());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: </b>SEC_GET_SEC_TYPE <br>
	 * <b>Amac: </b>Kıymet türü bulunur. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>SEC_CODE veya SEC_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>SEC_TYPE_OID ,SEC_CLASS_OID veya SEC_TYPE_CODE
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SEC_GET_SEC_TYPE)
	public static SP getSecType(SP spin) throws KSPException {

		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			if (spin.existsKey("SEC_CODE")) {
				Query<SecType> query = session.createQuery("select secType from SecType as secType where secType.secTypeCode =:sectypeCode");
				query.setParameter("sectypeCode", spin.getAsString("SEC_CODE"));
				query.setReadOnly(true);
				
				List<SecType> list = query.list();
				SecType st = list.get(0);
				
				spout.put(PARAM_KEY_SEC_TYPE_OID, st.getObjid());
				spout.put(PARAM_KEY_SEC_CLASS_OID, st.getSecClassCodeOid());
				spout.put(PARAM_KEY_SEC_TYPE_DESC, st.getSecTypeDesc());
				spout.put("SEC_TYPE_PRICE_FACTOR", st.getPriceFactor());
				HibernateUtil.evict(st);
			}
			else if (spin.existsKey("SEC_OID")) {
				SecType secType = session.get(SecType.class, spin.getAsString("SEC_OID"));
								
				spout.put(PARAM_KEY_SEC_TYPE_CODE, null == secType ? "" : secType.getSecTypeCode());
				spout.put(PARAM_KEY_SEC_CLASS_OID, null == secType ? "" : secType.getSecClassCodeOid());
				spout.put(PARAM_KEY_SEC_TYPE_DESC, null == secType ? "" : secType.getSecTypeDesc());
				spout.put("SEC_TYPE_PRICE_FACTOR", null == secType ? BigDecimal.valueOf(1) : secType.getPriceFactor());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * SECURITIES_GET_SEC_NOM_BEARER_STATE
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_SEC_NOM_BEARER_STATE)
	public SP getSecNomBearerState(SP spin) throws KSPException {
		SP spout = new SP();
		
		try {
			Session session = HibernateUtil.getSession();

			SecNomBearerState snbs = null;
			
			Query<SecNomBearerState> query = session.createQuery("select snbs from SecNomBearerState as snbs where snbs.isinMicOid = :isinMicOid and snbs.opStat = :opStat");
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
			query.setParameter(QUERY_PARAM_OP_STAT, SecuritiesConstants.NEVI_OP_STAT_ACTIVE);
			
			List<SecNomBearerState> list = query.list();
			if (!list.isEmpty()) {
				for (int i = 0; i < list.size(); i++) {
					snbs = list.get(i);
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_MIC_OID, snbs.getIsinMicOid());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_NOM_BEARER, snbs.getNomBearer());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_OBJID, snbs.getObjid());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_SEC_NOM_BEARER_OID, snbs.getSecNomBearerOid());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_TRANS_REF_NO, snbs.getTransformRefNo());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_DATE_UPDATED, Tools.defaultEmptyIfNull(snbs.getDateUpdated()));
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_MIX_DATE, Tools.defaultEmptyIfNull(snbs.getMixDate()));
				}
			}
			else {
				IsinsMic imics = session.get(IsinsMic.class, spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
								
				if (imics!=null) {
					if (imics.getGroupCode().equals("E"))
						return spout;
					else if (imics.getGroupCode().equals("Y") || imics.getGroupCode().equals("MZ") || imics.getGroupCode().equals("R")) {
						
						StringBuilder queryBuilder = new StringBuilder();
						
						queryBuilder.append(" select snbs                                       ");
						queryBuilder.append("   from SecNomBearerState as snbs, IsinsMic as im  ");
						queryBuilder.append("  where snbs.opStat = :opStat                      ");
						queryBuilder.append("    and im.chSecCode= :chSecCode                   ");
						queryBuilder.append("    and im.exchCode= :exchCode                     ");
						queryBuilder.append("    and im.objid=snbs.isinMicOid                   ");
						queryBuilder.append("    and im.groupCode='E'                           ");

						query = session.createQuery(queryBuilder.toString());
						query.setParameter(QUERY_PARAM_OP_STAT, SecuritiesConstants.NEVI_OP_STAT_ACTIVE);
						query.setParameter(QUERY_PARAM_CH_SEC_CODE, imics.getChSecCode());
						query.setParameter(QUERY_PARAM_EXCH_CODE, imics.getExchCode());
						
						list = query.list();
						if (!list.isEmpty()) {
							for (int j = 0; j < list.size(); j++) {
								snbs = list.get(j);
								spout.put(PARAM_KEY_LIST, j, PARAM_KEY_ISIN_MIC_OID, snbs.getIsinMicOid());
								spout.put(PARAM_KEY_LIST, j, PARAM_KEY_NOM_BEARER, snbs.getNomBearer());
								spout.put(PARAM_KEY_LIST, j, PARAM_KEY_OBJID, snbs.getObjid());
								spout.put(PARAM_KEY_LIST, j, PARAM_KEY_SEC_NOM_BEARER_OID, snbs.getSecNomBearerOid());
								spout.put(PARAM_KEY_LIST, j, PARAM_KEY_TRANS_REF_NO, snbs.getTransformRefNo());
								spout.put(PARAM_KEY_LIST, j, PARAM_KEY_DATE_UPDATED, Tools.defaultEmptyIfNull(snbs.getDateUpdated()));
								spout.put(PARAM_KEY_LIST, j, PARAM_KEY_MIX_DATE, Tools.defaultEmptyIfNull(snbs.getMixDate()));
							}
						}
						else
							return spout;
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;

	}

	/**
	 * SECURITIES_GET_SEC_NOM_BEARER_STATE_BY_ISIN_MIC_OID
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_SEC_NOM_BEARER_STATE_BY_ISIN_MIC_OID)
	public SP getSecNomBearerStateByIsinMicOid(SP spin) throws KSPException {
		SP spout = new SP();

		try {
			Session session = HibernateUtil.getSession();
			Query<SecNomBearerState> query = session.createQuery("select snbs from SecNomBearerState as snbs where snbs.opStat = :opStat and snbs.isinMicOid = :isinMicOid");

			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
			query.setParameter(QUERY_PARAM_OP_STAT, SecuritiesConstants.NEVI_OP_STAT_ACTIVE);

			List<SecNomBearerState> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				SecNomBearerState snbs = list.get(i);
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_MIC_OID, snbs.getIsinMicOid());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_NOM_BEARER, snbs.getNomBearer());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_OBJID, snbs.getObjid());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_SEC_NOM_BEARER_OID, snbs.getSecNomBearerOid());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_TRANS_REF_NO, snbs.getTransformRefNo());
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_DATE_UPDATED, Tools.defaultEmptyIfNull(snbs.getDateUpdated()));
				spout.put(PARAM_KEY_LIST, i, PARAM_KEY_MIX_DATE, Tools.defaultEmptyIfNull(snbs.getMixDate()));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * SECURITIES_GET_VARANTDESC_BY_ISINOID
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_VARANTDESC_BY_ISINOID)
	public static SP getVarantDescByIsinOid(SP spin) throws KSPException {
		try {
			SP spout = null;
			Session session = HibernateUtil.getSession();

			List<VarantDesc> varantDescList = null;
			if (spin.existsKey(PARAM_KEY_ISIN_OID)) {
				spout = new SP();

				Query<VarantDesc> query = session.createQuery("select vd from VarantDesc vd where vd.isin.objid = :isinOid and vd.opStat = :opStat ");
				query.setParameter(QUERY_PARAM_ISIN_OID, spin.getAsString(PARAM_KEY_ISIN_OID));
				query.setParameter(QUERY_PARAM_OP_STAT, KSPConstants.OP_STAT_ONAY);
				
				varantDescList = query.list();
				if (!varantDescList.isEmpty()) {
					VarantDesc vrntDesc = varantDescList.get(0);

					spout.put(PARAM_KEY_ISIN, vrntDesc.getIsin().getIsin());
					spout.put("YATIRIM_ARACI_KIYMET_DEGISIM_ORANI", vrntDesc.getYatArcKiymDegOrani() != null ? vrntDesc.getYatArcKiymDegOrani().toString() : "0");
					spout.put("ITFA_YONTEM_CESIDI", vrntDesc.getItfaYontemCesidi());
					spout.put(PARAM_KEY_VARANT_DESC_OBJID, vrntDesc.getObjid());
					
					session.evict(vrntDesc);
					
					return spout;
				}
			}
			
			if (spin.existsKey(PARAM_KEY_ISIN)) {
				spout = new SP();
			
				Query<VarantDesc> query = session.createQuery("select vd from VarantDesc vd where vd.isin.isin = :isin and vd.opStat = :opStat");
				query.setParameter(QUERY_PARAM_ISIN, spin.getAsString(PARAM_KEY_ISIN));
				query.setParameter(QUERY_PARAM_OP_STAT, KSPConstants.OP_STAT_ONAY);
				
				varantDescList = query.list();
				for (int i = 0; i < varantDescList.size(); i++) {
					VarantDesc vrntDesc = varantDescList.get(i);
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_VARANT_DESC_OBJID, vrntDesc.getObjid());
					
					session.evict(vrntDesc);
				}
				
				return spout;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	@SuppressWarnings("unchecked")
	public static final boolean hasRedemptionEmtiaVarant(String objid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<VarantKiymetItfaDetay> query = session.createQuery("select vr from VarantKiymetItfaDetay vr where vr.redemptionEmtiaOid = :objid");
			query.setParameter(QUERY_PARAM_OBJID, objid);
			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}

	/**
	 * SECURITIES_GET_VARANTDESC_DETAIL
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings({ "unchecked" })
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_VARANTDESC_DETAIL)
	public static SP getVarantDescDetail(SP spin) throws KSPException {
		try {
			SP spout = null;
			Session session = HibernateUtil.getSession();
			
			/** Dayanak isina göre kayıt doner. */
			if (spin.existsKey("REDEMPTION_ISIN")) {
				spout = new SP();
				
				String redIsin = spin.getAsString("REDEMPTION_ISIN");
				
				Query<VarantKiymetItfaDetay> query = session.createQuery("select vkid from VarantKiymetItfaDetay vkid, Isin isin where vkid.redemptionIsinOid = isin.objid and isin.isin = :redIsin");
				query.setParameter("redIsin", redIsin);
				
				List<VarantKiymetItfaDetay> resultList = query.list();
				
				VarantKiymetItfaDetay row = null;
				for (int i = 0; i < resultList.size(); i++) {
					row = resultList.get(i);
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_VARANT_ITFA_KIYMET_DETAY_OBJID, row.getObjid());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_VARANT_DESC_OBJID, row.getVarantDescOid());
				}
				
				return spout;
			}
			
			if (spin.existsKey("DAGITIMA_ARACI_UYE_KODU") && spin.existsKey("DAGITIM_HESAP_NO")) {
				spout = new SP();
				
				String dagitimAraciUyeNo = spin.getAsString("DAGITIMA_ARACI_UYE_KODU");
				String dagitimHesapNo = spin.getAsString("DAGITIM_HESAP_NO");
				
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append(" select vkid                                                 ");
				queryBuilder.append("   from VarantKiymetItfaDetay vkid, AccsInMbr aim            ");
				queryBuilder.append("  where vkid.distMbrIdOid = aim.memberByMbrIdOid.objid       ");
				queryBuilder.append("    and vkid.distAccOid = aim.account.objid                  ");
				queryBuilder.append("    and aim.memberByMbrIdOid.mbrId=:mbrId                    ");
				queryBuilder.append("    and aim.mbrAccNo=:accNo                                  ");
				
				Query<VarantKiymetItfaDetay> query = session.createQuery(queryBuilder.toString());
				query.setParameter("mbrId", dagitimAraciUyeNo);
				query.setParameter("accNo", dagitimHesapNo);
				
				List<VarantKiymetItfaDetay> resultList = query.list();
				
				VarantKiymetItfaDetay row = null;
				for (int i = 0; i < resultList.size(); i++) {
					row = resultList.get(i);
					spout.put("VARANT_ITFA_KIYMET_DETAY_LIST", i, PARAM_KEY_VARANT_ITFA_KIYMET_DETAY_OBJID, row == null ? "" : row.getObjid());
				}
				
				return spout;
			}
			
			if (spin.existsKey(PARAM_KEY_VARANT_DESC_OID)) {
				spout = new SP();
				
				String varantDescOid = spin.getAsString(PARAM_KEY_VARANT_DESC_OID);
				
				Query<Object[]> query = session.createQuery("select vkid, isin from VarantKiymetItfaDetay vkid, Isin isin where vkid.redemptionIsinOid = isin.objid and vkid.varantDescOid = :varantDescOid");
				query.setParameter(QUERY_PARAM_VARANT_DESC_OID, varantDescOid);
				
				List<Object[]> resultList = query.list();
				
				VarantKiymetItfaDetay vkid = null;
				Isin isin = null;
				for (int i = 0; i < resultList.size(); i++) {
					Object[] row = resultList.get(i);
					vkid = (VarantKiymetItfaDetay) row[0];
					isin = (Isin) row[1];
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_VARANT_ITFA_KIYMET_DETAY_OBJID, vkid == null ? "" : vkid.getObjid());
					spout.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN, isin == null ? "" : isin.getIsin());
					spout.put(PARAM_KEY_LIST, i, "KIYMET_DEGISIM_ORANI", vkid == null ? "" : vkid.getRatio().toString());
				}
				
				return spout;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * 
	 * @param opStat
	 * @param state
	 * @param isinMicOid
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static List<SecOpState> secOpStateList(String opStat, String state, String isinMicOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select sos                           ");
			queryBuilder.append("    from SecOpState sos                ");
			queryBuilder.append("   where sos.exchangeState is not null ");
			queryBuilder.append("     and sos.opStat in (:opStat)       ");
			queryBuilder.append("     and sos.isinMicOid = :isinMicOid  ");
			
			if (StringUtils.isNotEmpty(state))
				queryBuilder.append(" and sos.state = :state            ");
			
			Query<SecOpState> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_OP_STAT, opStat);
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			
			if (StringUtils.isNotEmpty(state))
				query.setParameter("state", state);
			
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return Collections.emptyList();
	}
	
	/**
	 * 
	 * @param opStatList
	 * @param status
	 * @param isinMicOid
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static List<SecOpState> getSecOpStateList(List<String> opStatList, String status, String isinMicOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select sos                           ");
			queryBuilder.append("  from SecOpState sos                ");
			queryBuilder.append(" where sos.exchangeState is not null ");
			queryBuilder.append("   and sos.isinMicOid = :isinMicOid  ");
			queryBuilder.append("   and sos.opStat in (:opStatList)   ");
			
			if (StringUtils.isNotEmpty(status))
				queryBuilder.append(" and sos.state = :status         ");
			
			Query<SecOpState> query = session.createQuery(queryBuilder.toString());
			query.setParameterList(QUERY_PARAM_OP_STAT_LIST, opStatList);
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			
			if (StringUtils.isNotEmpty(status))
				query.setParameter(QUERY_PARAM_STATUS, status);
			
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return Collections.emptyList();
	}

	/**
	 * Gönderilen kıymetin borsada işlem görüp görmediğini (aktif olup olmadığı) döndüren servis Servis adı : SECURITIES_IS_ISIN_MIC_ACTIVE
	 * 
	 * @param spin <br>ISIN_MIC_OID: ilgili kıymete ait isin_mic bilgisi
	 * @return spout <br>IS_ACTIVE: <code>true</code> kıymet borsada işlem görmektedir.(aktiftir),<code>false</code> kıymet borsada işlem görmemektedir.(pasiftir)
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_IS_ISIN_MIC_ACTIVE)
	public SP isIsinMicActive(SP spin) throws KSPException {
		SP spout = new SP();

		try {
			Session session  = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select sos.objid                     ");
			queryBuilder.append("  from SecOpState sos                ");
			queryBuilder.append(" where sos.exchangeState is not null ");
			queryBuilder.append("   and sos.state = 'A'               ");
			queryBuilder.append("   and sos.opStat = 'ON'             ");
			queryBuilder.append("   and sos.isinMicOid = :isinMicOid  ");
			
			Query<String> query = session.createQuery(queryBuilder.toString());

			String isinMicOid = spin.getAsString(PARAM_KEY_ISIN_MIC_OID);
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);

			List<String> list = query.list();
			
			spout.put("IS_ACTIVE", list.isEmpty());
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: </b>GET_CROSS_LIST_ISIN_BY_ISINMICOID <br>
	 * <b>Amac: </b>IsinMicOid ile CrossListingIsin tablosundaki değerleri elde etmek <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>-isinMicOid <br>
	 * <b>Output:</b>-spout
	 * 
	 * @param isinMicOid
	 * @return spout çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.GET_CROSS_LIST_ISIN_BY_ISINMICOID)
	public SP getCrossListingIsinByIsinMicOid(SP spin) throws KSPException {
		SP spout = new SP();

		try {
			Session session = HibernateUtil.getSession();
			
			Query<CrossListingIsin> query = session.createQuery("select crListIsin from CrossListingIsin crListIsin where crListIsin.isinMicOid=:isinMicOid");
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
			query.setMaxResults(1);
			
			List<CrossListingIsin> crossListingIsinList = query.list();
			
			if (!crossListingIsinList.isEmpty()) {
				CrossListingIsin crListIsin = crossListingIsinList.get(0);
				spout.put(PARAM_KEY_OBJID, crListIsin.getObjid());
				spout.put("NOMINAL_VALUE", crListIsin.getNominalValue());
				spout.put("DIGIT", crListIsin.getDigit());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * issueLimitNo'su verilen kaydı getirir.
	 * 
	 * @param issueLimNo
	 * @return LmtIssueLimit
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	public static final LmtIssueLimit getDefinedLimit(String issueLimNo, String opStat) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select issueLim                            ");
			queryBuilder.append("    from LmtIssueLimit issueLim              ");
			queryBuilder.append("   where issueLim.issueLimitNo =:issueLimNo  ");
			
			if (!StringUtils.isEmpty(opStat))
				queryBuilder.append(" and issueLim.opStat=:opStat             ");

			Query<LmtIssueLimit> query = session.createQuery(queryBuilder.toString());
			query.setParameter("issueLimNo", issueLimNo);
			
			if (!StringUtils.isEmpty(opStat))
				query.setParameter(QUERY_PARAM_OP_STAT, opStat);

			List<LmtIssueLimit> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * 
	 * @param emtiaCode
	 * @param emtiaOid
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static final Emtia getDefinedEmtia(String emtiaCode, String emtiaOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();

			if (StringUtils.isNotEmpty(emtiaCode)) {
				queryBuilder.append("  select emt                    ");
				queryBuilder.append("    from Emtia emt              ");
				queryBuilder.append("   where emt.emtiaCode =:emtia  ");
				
				if (StringUtils.isNoneBlank(emtiaOid))
					queryBuilder.append(" and emt.objid <> :emtiaOid ");

				Query<Emtia> query = session.createQuery(queryBuilder.toString());
				query.setParameter("emtia", emtiaCode);
				
				if (StringUtils.isNoneBlank(emtiaOid))
					query.setParameter("emtiaOid", emtiaOid);

				List<Emtia> emtiaList = query.list();
				if (!emtiaList.isEmpty())
					return emtiaList.get(0);
			}
			else if (StringUtils.isNotEmpty(emtiaOid))
				return session.get(Emtia.class, emtiaOid);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * 
	 * @param emtiaIdOid
	 * @param objid
	 * @param emtia
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static final EmtiaEntry getDefinedEmtiaEntry(String emtiaIdOid, String objid, String emtia) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			if (StringUtils.isNotEmpty(objid))
				return session.get(EmtiaEntry.class, objid);
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select emt                                          ");
			queryBuilder.append("  from EmtiaEntry emt                               ");
			queryBuilder.append(" where                                              ");
			
			if (StringUtils.isNotEmpty(emtiaIdOid))
				queryBuilder.append(" emt.emtia.objid = :emtiaIdOid                  ");
			else 
				queryBuilder.append(" emt.emtiaCode= :emtia                          ");
			
			queryBuilder.append("   and emt.opStat in (:giris , :guncelleme, :silme) ");

			Query<EmtiaEntry> query = session.createQuery(queryBuilder.toString());
			
			if(StringUtils.isNotEmpty(emtiaIdOid))
				query.setParameter("emtiaIdOid", emtiaIdOid);
			else
				query.setParameter("emtia", emtia);
					
			query.setParameter("giris", SecuritiesConstants.STAT_GIRIS);
			query.setParameter("guncelleme", SecuritiesConstants.STAT_GUNCELLEME);
			query.setParameter("silme", SecuritiesConstants.STAT_SILME_GIRIS);
			
			List<EmtiaEntry> emtiaEntryList = query.list();
			
			if (!emtiaEntryList.isEmpty())
				return emtiaEntryList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_INCREMENT_COUPON_NO <br>
	 * <b>Amac: </b>Küpür kupon numarası arttırım işlemini yapan servistir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>(ISIN, TEMETTU_COUPON_NO, INC_AMOUNT) veya (ISIN, RUCHAN_COUPON_NO, INC_AMOUNT) <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_INCREMENT_COUPON_NO)
	public SP incrementCouponNo(SP spin) throws KSPException {
		SP spOut = new SP();
		int updatedRecordCount = 0;
		
		try {
			Session session = HibernateUtil.getSession();
			
			
			if(spin.existsKey(PARAM_KEY_ISIN)) {
				
				String isin 	= spin.getAsString(PARAM_KEY_ISIN);
				Isin isinDef 	= SecuritiesUtil._getIsin(isin, "");
				
				if(isinDef!=null) {
					String isinOid 	= isinDef.getObjid();
					
					if ( spin.existsKey(PARAM_KEY_TEMETTU_COUPON_NO) && spin.existsKey(PARAM_KEY_INC_AMOUNT)) {
						BigDecimal temettuCouponNo 		= spin.get(PARAM_KEY_TEMETTU_COUPON_NO).toBigDecimal();
						BigDecimal newTemettuCouponNo 	= temettuCouponNo.add(spin.get(PARAM_KEY_INC_AMOUNT).toBigDecimal());
	
						Query<?> updateQuery = session.createQuery("update Denomination den set den.dividentCouponno = :dividentCouponNo1 where den.dividentCouponno = :dividentCouponNo2 and den.isin = :isinOid");
						updateQuery.setParameter("dividentCouponNo1", newTemettuCouponNo.toString());
						updateQuery.setParameter("dividentCouponNo2", temettuCouponNo.toString());
						updateQuery.setParameter(QUERY_PARAM_ISIN_OID, isinOid);
						
						updatedRecordCount = updateQuery.executeUpdate();
						MkkLogger.log(MkkLevel.INFO, String.format("incrementCouponNo [ %s ] >> %d record(s) update", "", updatedRecordCount));
						
					}
					else if (spin.existsKey(PARAM_KEY_RUCHAN_COUPON_NO) && spin.existsKey(PARAM_KEY_INC_AMOUNT)) {
						BigDecimal ruchanCouponNo 		= spin.get(PARAM_KEY_RUCHAN_COUPON_NO).toBigDecimal();
						BigDecimal newRuchanCouponNo 	= ruchanCouponNo.add(spin.get(PARAM_KEY_INC_AMOUNT).toBigDecimal());
						
						Query<?> updateQuery = session.createQuery("update Denomination den set den.preemptiveCouponno = :preemptiveCouponNo1 where den.dividentCouponno = :preemptiveCouponNo2 and den.isin = :isinOid");
						updateQuery.setParameter("preemptiveCouponNo1", newRuchanCouponNo.toString());
						updateQuery.setParameter("preemptiveCouponNo2", ruchanCouponNo.toString());
						updateQuery.setParameter(QUERY_PARAM_ISIN_OID, isinOid);
						
						updatedRecordCount = updateQuery.executeUpdate();
						MkkLogger.log(MkkLevel.INFO, String.format("incrementCouponNo [ %s ] >> %d record(s) update", "", updatedRecordCount));

					}
				}
			}
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		spOut.put("RESULT", updatedRecordCount);
		
		return spOut;
	}

	/**
	 * 
	 * @param flag
	 * @param flagValue
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static final List<String> getFopNotifParamMembers(String flag, String flagValue) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select fnp.mbrIdOid            ");
			queryBuilder.append("   from FopNotifParam fnp       ");
			queryBuilder.append("  where                         ");
		
			if(flag.equals("mt564"))
				queryBuilder.append("fnp.mt564 = :flagValue      ");
			else if(flag.equals("mt548"))
				queryBuilder.append("fnp.mt548 = :flagValue      ");
			else if(flag.equals("mt578"))
				queryBuilder.append("fnp.mt578 = :flagValue      ");
			else
				queryBuilder.append("fnp.mt544mt546 = :flagValue ");

			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter("flagValue", flagValue);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new ArrayList<>();
	}

	/**
	 * 
	 * @param mbrIdOid
	 * @param cbFlag
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static final String getMbrBicCode(String mbrIdOid, String cbFlag) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select bic.bicCode              ");
			queryBuilder.append("    from MbrBicCode bic           ");
			queryBuilder.append("   where bic.mbrIdOid = :mbrIdOid ");
			
			if (StringUtils.isNotBlank(cbFlag))
				queryBuilder.append(" and bic.cbFlag = :cbFlag     ");
			
			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			
			if (StringUtils.isNotBlank(cbFlag))
				query.setParameter("cbFlag", cbFlag);
			
			List<String> list = query.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return "";
	}

	/**
	 * Aynı İhraççı Üye ve ISIN için girilmiş Onay, Kabul Giriş, Kabul Onay, Red Giriş, Red Onay durumlarında DIST_MBRS_FOR_VARANT_ISINS tablosunda kayıt olmamalıdır
	 * 
	 * @param addDefCode
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public static DistMbrsForVarantIsin anyDistMbrsForVarantIsin(String isinOid, String ihracciUyeOid, String opStat) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select mem                                 ");
			queryBuilder.append("    from DistMbrsForVarantIsin as mem        ");
			queryBuilder.append("   where mem.isinOid =:isinOid               ");
			queryBuilder.append("     and mem.issuerMbrIdOid = :ihracciUyeOid ");
			queryBuilder.append("     and mem.apFlag =:apFlag                 ");
			
			if (!StringUtils.isEmpty(opStat))
				queryBuilder.append(" and mem.opStat = :opStat                ");
			
			Query<DistMbrsForVarantIsin> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ISIN_OID, isinOid);
			query.setParameter("ihracciUyeOid", ihracciUyeOid);
			query.setParameter("apFlag", KSPConstants.ACTIVE);
			
			if (!StringUtils.isEmpty(opStat))
				query.setParameter(QUERY_PARAM_OP_STAT, opStat);
			
			List<DistMbrsForVarantIsin> distMbrsForVarantIsinList  = query.list();
			
			if (!distMbrsForVarantIsinList.isEmpty())
				return distMbrsForVarantIsinList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * SECURITIES_GET_ISINMIC_GROUP_CODE Isin Mic GroupCode bilgilerini döner.
	 * 
	 * @param isinOid
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_GET_ISINMIC_GROUP_CODE)
	public static SP getIsinMicGroupCode(SP spin) throws KSPException {
		SP spout = new SP();

		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select imgcd                               ");
			queryBuilder.append("    from IsinMicGroupCode imgcd              ");
			queryBuilder.append("   where 1=1                                 ");

			if (spin.existsAndNotBlank(PARAM_KEY_OBJID))
				queryBuilder.append(" and imgcd.objid = :objid                ");
			else if (spin.existsAndNotBlank("CODE"))
				queryBuilder.append(" and imgcd.isinMicGroupCode = :groupCode ");
			else if (spin.existsAndNotBlank("DESC"))
				queryBuilder.append(" and imgcd.isinMicGroupDesc = :groupDesc ");
			
			Query<IsinMicGroupCode> query = session.createQuery(queryBuilder.toString());
			
			if (spin.existsAndNotBlank(PARAM_KEY_OBJID))
				query.setParameter(QUERY_PARAM_OBJID, spin.getAsString(PARAM_KEY_OBJID));
			else if (spin.existsAndNotBlank("CODE"))
				query.setParameter(QUERY_PARAM_GROUP_CODE, spin.getAsString("CODE"));
			else if (spin.existsAndNotBlank("DESC"))
				query.setParameter("groupDesc", spin.getAsString("DESC"));

			List<IsinMicGroupCode> list = query.list();
			
			IsinMicGroupCode imgcd = null;
			if (!list.isEmpty()) {
				imgcd = list.get(0);
				spout.put(PARAM_KEY_OBJID, imgcd.getObjid());
				spout.put("CODE", imgcd.getIsinMicGroupCode());
				spout.put("DESC", imgcd.getIsinMicGroupDesc());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * 
	 * Sequence ismine göre yeni ID üretir.
	 * 
	 * @param sequenceName
	 * @return
	 * @throws Exception
	 */
	public static BigDecimal getNewID(String sequenceName) throws KSPException {
		String newID = "";
		
		try {
			newID = SequenceGenerator.getNextStringValue(sequenceName);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new BigDecimal(newID);
	}

	private static String getNewSwiftProcessRef() throws KSPException {
		return "TR" + getNewID("SEQ_SWIFT_PROCESS_REF_KAP").toString();
	}

	/**
	 * yyyy-mm-dd
	 * 
	 * @param rawDate
	 * @return
	 * @throws KSPException
	 */
	private static final String formatDate(String rawDate) throws KSPException {
		String formattedDate = "";
		try {
			formattedDate = rawDate.substring(0, 4) + "-" + rawDate.substring(4, 6) + "-" + rawDate.substring(6);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return formattedDate;
	}

	/**
	 * 
	 * ACCESS_CONTROL_GET_DEFINED_MSG_FUNC sercisini çağırır.
	 * 
	 * @param msgFuncCode
	 * @return
	 * @throws KSPException
	 */
	public static String getDefinedMsgFuncOid(String msgTypeCode, String msgFuncCode) throws KSPException {
		SP spIn = new SP();
		spIn.put("MSG_FUNC_CODE", msgFuncCode);
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		
		if (msgTypeCode != null && !msgTypeCode.equals(""))
			spIn.put("MSG_TYPE_CODE", msgTypeCode);

		SP spOut = ServiceExecuter.execute(spIn);
		
		if (spOut.existsKey(PARAM_KEY_MSG_FUNC_OID))
			return spOut.getAsString(PARAM_KEY_MSG_FUNC_OID);
		
		return null;
	}

	/**
	 * 
	 * ACCOUNT_GET_MEMBER servisini çağırır.
	 * 
	 * @param mbrOid
	 * @param mbrId
	 * @return
	 * @throws KSPException
	 */
	public static SP getMember(String mbrOid, String mbrId) throws KSPException {
		SP spOut = null;
		try {
			SP spIn = new SP();
			spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			spIn.put(PARAM_KEY_OID, mbrOid);
			spIn.put(PARAM_KEY_MEMBER_ID, mbrId);
			spOut = ServiceExecuter.execute(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * 
	 * @param mbrIdOid
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	public static MbrIssueClass getMbrIssueClass(String mbrIdOid) throws CSException {
		try {
			Session session = HibernateUtil.getSession();
			Query<MbrIssueClass> query = session.createQuery("select micl from MbrIssueClass as micl where micl.member.objid=:mbrIdOid and micl.yyf =:yyf ");
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			query.setParameter("yyf", "Y");
			
			List<MbrIssueClass> list = query.list();

			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		
		return null;
	}

	/**
	 * ISIN objid değeri verilen kıymetin varsa dibs DEsc tanımını döner.
	 * 
	 * @param isinOid
	 * @return
	 * @throws KSPException
	 */
	public static SP getDibsDescByIsinOid(String isinOid) throws KSPException {
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.DIBS_MENKULKIYMET_GET_DIBSDESC_BY_ISINOID);
			temp.put(PARAM_KEY_ISIN_OID, isinOid);
			temp.put("CHECK_FROM_TM10_TM11", "Y");
			return ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * 
	 * @param currCode
	 * @return
	 * @throws KSPException
	 */
	public static String getCurrencyOid(String currCode) throws KSPException {
		Currency curr = new CurrencyModel().findByCurrencyCode(currCode);
		if (curr == null)
			throw (new KSPException(ErrorConstants.TM223_errorCode, "Currency tanımlı değil"));

		return curr.getObjid();
	}

	/**
	 * 
	 * @param objid
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static Currency getCurrCode(String objid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<Currency> query = session.createQuery("select curr from Currency curr where curr.objid = :objid ");
			query.setParameter(QUERY_PARAM_OBJID, objid);
			
			List<Currency> list = query.list();
			
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_CREATE_NEW_ADDITIONAL_DEF <br>
	 * <b>Amac: </b>İletilen ek tanım kodundan bazı bilgiler korunarak yeni bir ek tanım yaratıyor.. <br>
	 * <b>Spect: </b>Menkul Kıymet Tanımları->TM14 Ek Tanım Kodunun Tanımlanması <br>
	 * <b>Input: </b>(OLD_ADD_DEF_CODE, NEW_ADD_DEF_CODE) veya BAN_REF_NO <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>NEW_ADD_DEF_CODE_OID, OLD_ADD_DEF_CODE_OID
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_CREATE_NEW_ADDITIONAL_DEF)
	public SP createNewSecAddDef(SP spin) throws KSPException {
		SP returnSP = new SP();

		try {
			Session session = HibernateUtil.getSession();
			SecAdditionalDef oldDefCode = SecuritiesUtil.getDefinedAddDef("", spin.getAsString("OLD_ADD_DEF_CODE"));

			String newAddDefCode = spin.getAsString(PARAM_KEY_NEW_ADD_DEF_CODE);

			SecAdditionalDef defs = SecuritiesUtil.getDefinedAddDef("", newAddDefCode);

			if (defs != null)
				throw new KSPException(ErrorConstants.H013_errorCode, "Ek tanım kodu tanımlı olmamalıdır. ");
			
			if(oldDefCode!=null) {
				SP descSP = new SP();
				
				descSP.setServiceName(MksServiceEnum.SECURITIES_CREATE_ADDDEF_DESCRIPTION);
				descSP.put(PARAM_KEY_EKTANIMKODU, newAddDefCode);
				descSP.put(PARAM_KEY_HALKAACIKLIKDURUMU, oldDefCode.getOpenCloseFlag());
				descSP.put(PARAM_KEY_BAGLAM, oldDefCode.getContext());
				descSP.put(PARAM_KEY_NAMA_HAMILINE, oldDefCode.getBearNominee());
				descSP = ServiceExecuter.execute(descSP);
				
				String desc = null;
				if (descSP.existsKey(PARAM_KEY_ADDDEF_DESC))
					desc = descSP.getAsString(PARAM_KEY_ADDDEF_DESC);
				
				SecAdditionalDef secAdditionalDef = new SecAdditionalDef();
				secAdditionalDef.setAddDefCode(spin.getAsString(PARAM_KEY_NEW_ADD_DEF_CODE));
				secAdditionalDef.setAddDefDesc(desc);
				secAdditionalDef.setBanStat(KSPConstants.AKTIF);
				secAdditionalDef.setBearNominee(oldDefCode.getBearNominee());
				secAdditionalDef.setOpenCloseFlag(oldDefCode.getOpenCloseFlag());
				secAdditionalDef.setPaymentBan(oldDefCode.getPaymentBan());
				secAdditionalDef.setContext(oldDefCode.getContext());
				
				if (newAddDefCode.length() > 2)
					secAdditionalDef.setUsufruct(spin.getAsString(PARAM_KEY_NEW_ADD_DEF_CODE).substring(2, 3));
				
				secAdditionalDef.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				
				if (spin.existsKey(PARAM_KEY_BAN_REF_NO))
					secAdditionalDef.setBanRefNo(spin.getAsString(PARAM_KEY_BAN_REF_NO));
				
				session.save(secAdditionalDef);
				session.flush();
				
				returnSP.put(PARAM_KEY_NEW_ADD_DEF_CODE_OID, secAdditionalDef.getObjid());
				returnSP.put( PARAM_KEY_OLD_ADD_DEF_CODE_OID, oldDefCode.getObjid());
				
				CacheHelper.putDBObject(SecAdditionalDef.class.getName(), secAdditionalDef, secAdditionalDef.getObjid());
				
				HibernateUtil.evict(secAdditionalDef);
				
			}else
				throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return returnSP;
	}


	/**
	 * SECURITIES_CREATE_OR_UPDATE_DIBS_ISIN
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_CREATE_OR_UPDATE_DIBS_ISIN)
	public SP createOrUpdateDIBSIsin(SP spin) throws KSPException {
		SP spout = new SP();
		
		try {
			Session session = HibernateUtil.getSession();

			Isin isin = null;
			String type = spin.getAsString(PARAM_KEY_TYPE);
			if (type.equals(CREATE))
				isin = new Isin();
			else if (type.equals(UPDATE))
				isin = SecuritiesUtil._getIsin("", spin.getAsString(PARAM_KEY_ISIN_OID));

			createIsinMicOpLogForDibsIsin(type, spin, isin);
			
			if (spin.existsAndNotBlank(PARAM_KEY_CFI))
				isin.setCfi(spin.getAsString(PARAM_KEY_CFI));
			if (spin.existsAndNotBlank(PARAM_KEY_ISIN))
				isin.setIsin(spin.getAsString(PARAM_KEY_ISIN));
			if (spin.existsAndNotBlank(PARAM_KEY_MBR_ID_OID))
				isin.setMbrIdOid(spin.getAsString(PARAM_KEY_MBR_ID_OID));
			if (spin.existsAndNotBlank(PARAM_KEY_TANIM))
				isin.setIsinDesc(spin.getAsString(PARAM_KEY_TANIM));
			if (spin.existsAndNotBlank(PARAM_KEY_DET_CLASS_CODE))
				isin.setDetClassCode(spin.getAsString(PARAM_KEY_DET_CLASS_CODE));
			if (spin.existsAndNotBlank(PARAM_KEY_VADE_TARIHI))
				isin.setVadesi(spin.getAsString(PARAM_KEY_VADE_TARIHI));
			if (spin.existsAndNotBlank(PARAM_KEY_ALO_MKK))
				isin.setAlomkk(spin.get(PARAM_KEY_ALO_MKK).toBigDecimal());
			if (spin.existsAndNotBlank(PARAM_KEY_BAGLI_GRUP_DESC))
				isin.setBagliGrupDesc(spin.getAsString(PARAM_KEY_BAGLI_GRUP_DESC));
			if (spin.existsAndNotBlank(PARAM_KEY_CAPITAL))
				isin.setCapital(spin.get(PARAM_KEY_CAPITAL).toBigDecimal());
			if (spin.existsAndNotBlank(PARAM_KEY_IVR_CODE))
				isin.setIvrCode(spin.getAsString(PARAM_KEY_IVR_CODE));
			if (spin.existsAndNotBlank(PARAM_KEY_KIYMET_YONETICISI))
				isin.setKiymetYoneticisi(spin.getAsString(PARAM_KEY_KIYMET_YONETICISI));
			if (spin.existsAndNotBlank(PARAM_KEY_REG_CAPITAL_CEILING))
				isin.setRegCapitalCeiling(spin.get(PARAM_KEY_REG_CAPITAL_CEILING).toBigDecimal());
			if (spin.existsAndNotBlank(PARAM_KEY_REG_VALUE))
				isin.setRegValue(spin.get(PARAM_KEY_REG_VALUE).toBigDecimal());
			if (spin.existsAndNotBlank(PARAM_KEY_SERMAYE_TURU))
				isin.setSermayeTuru(spin.getAsString(PARAM_KEY_SERMAYE_TURU));
			if (spin.existsAndNotBlank(PARAM_KEY_TTSG_DATE))
				isin.setTtsgDate(spin.getAsString(PARAM_KEY_TTSG_DATE));
			if (spin.existsAndNotBlank(PARAM_KEY_TTSG_NO))
				isin.setTtsgNo(spin.getAsString(PARAM_KEY_TTSG_NO));
			if (spin.existsAndNotBlank(PARAM_KEY_EXP_DATE))
				isin.setExportDate(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_EXP_DATE)));
			if (spin.existsAndNotBlank(PARAM_KEY_KUPON_SAYISI))
				isin.setKuponSayisi(spin.get(PARAM_KEY_KUPON_SAYISI).toBigDecimal());
			if (spin.existsAndNotBlank(PARAM_KEY_ITFA_TARIHI))
				isin.setVadesi(new MKKDateTime(MKKDateTimeUtil.formatDIBSDateEMKT(spin.getAsString(PARAM_KEY_ITFA_TARIHI))).toString());

			if (isin != null)
				isin.setRecordStatus(KSPConstants.STATUS_ACTIVE);

			if (type.equals(CREATE))
				session.save(isin);
			else if (type.equals(UPDATE))
				session.update(isin);
			
			session.flush();
			
			if (isin != null)
				spout.put(PARAM_KEY_ISIN_OID, isin.getObjid());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	public static String padRight(String s, int n) {
		return String.format("%1$-" + n + "s", s);
	}
	
	/**
	 * SECURITIES_CREATE_OR_UPDATE_DIBS_ISINMIC
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_CREATE_OR_UPDATE_DIBS_ISINMIC)
	public SP createOrUpdateDIBSIsinMic(SP spin) throws KSPException {
		SP spout = new SP();
		
		try {
			Session session = HibernateUtil.getSession();
			
			Mic mic = null;
			if (spin.existsKey(PARAM_KEY_MIC))
				mic = SecuritiesUtil._getDefinedMic(spin.getAsString(PARAM_KEY_MIC));
			if (spin.existsKey(PARAM_KEY_MIC_OID))
				mic = session.get(Mic.class, spin.getAsString(PARAM_KEY_MIC_OID));
			
			Isin isin = SecuritiesUtil._getIsin("", spin.getAsString(PARAM_KEY_ISIN_OID));
			
			String type = spin.getAsString(PARAM_KEY_TYPE);
			IsinsMic isinMic = null;
			if (type.equals(CREATE))
				isinMic = new IsinsMic();
			else if (type.equals(UPDATE))
				isinMic = SecuritiesUtil._getDefinedIsinMicByIsinAndMic(isin, mic);

			createIsinMicOpLogForDibsIsinMic(type, spin, isin, isinMic);

			if(isinMic!=null) {
				if (isin != null)
					isinMic.setIsin(isin);
				if (mic != null)
					isinMic.setMic(mic);
				if (spin.existsAndNotBlank(PARAM_KEY_CURR_CODE_OID))
					isinMic.setCurrCode(spin.getAsString(PARAM_KEY_CURR_CODE_OID));
				if (spin.existsAndNotBlank(PARAM_KEY_XMARKET))
					isinMic.setXmarket(SecuritiesUtil.getDefinedXMarket(spin.getAsString(PARAM_KEY_XMARKET)));
				if (spin.existsAndNotBlank(PARAM_KEY_SEC_BAN_STAT))
					isinMic.setSecBanStat(spin.getAsString(PARAM_KEY_SEC_BAN_STAT));
				if (spin.existsAndNotBlank(PARAM_KEY_SEC_STAT))
					isinMic.setSecStat(spin.getAsString(PARAM_KEY_SEC_STAT));
				if (spin.existsAndNotBlank(PARAM_KEY_MIN_OP_NUMBER))
					isinMic.setMinOpNumber(new BigDecimal(spin.getAsString(PARAM_KEY_MIN_OP_NUMBER)));
				if (spin.existsAndNotBlank(PARAM_KEY_CH_SEC_CODE))
					isinMic.setChSecCode(spin.getAsString(PARAM_KEY_CH_SEC_CODE));
				if (spin.existsAndNotBlank(PARAM_KEY_EXCH_CODE))
					isinMic.setExchCode(spin.getAsString(PARAM_KEY_EXCH_CODE));
				if (spin.existsAndNotBlank(PARAM_KEY_GROUP_CODE))
					isinMic.setGroupCode(spin.getAsString(PARAM_KEY_GROUP_CODE));
				if (isinMic != null)
					isinMic.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			
				if (type.equals(CREATE)) {
					session.save(isinMic);
					session.flush();

					EngineIsinsMic engineIsinsMics = new EngineIsinsMic();
					engineIsinsMics.setIsinsMicsObjid(isinMic.getObjid());
					engineIsinsMics.setRecordStatus(KSPConstants.ACTIVE);
					engineIsinsMics.setPackageSize(KSPConstants.DEFAULT_ENGINE_ISIN_MIC_PACKAGE_SIZE);
					session.save(engineIsinsMics);
					session.flush();
				}
				else if (type.equals(UPDATE))
					session.update(isinMic);
			}
			
			session.flush();
			
			if (isinMic != null)
				spout.put(PARAM_KEY_ISIN_MIC_OID, isinMic.getObjid());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * SECURITIES_CREATE_OR_UPDATE_DIBS_TCMB_PRICE
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_CREATE_OR_UPDATE_DIBS_TCMB_PRICE)
	public SP createOrUpdateDIBSTcmbPrice(SP spin) throws KSPException {
		SP spout = new SP();
		
		try {
			Session session = HibernateUtil.getSession();

			BigDecimal price = new BigDecimal(spin.getAsString("TCMB_PRICE"));
			Query<DibsTcmbPrice> query = session.createQuery("select dp from DibsTcmbPrice dp where dp.isinMicOid = :isinMicOid and dp.priceDate = to_date(:priceDate,'YYYYMMDD') ");
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
			query.setParameter(QUERY_PARAM_PRICE_DATE, spin.getAsString(PARAM_KEY_PRICE_DATE));

			List<DibsTcmbPrice> dibsTcmbPriceList = query.list();
			if (!dibsTcmbPriceList.isEmpty()) {
				for(DibsTcmbPrice dibsTcmbPrice : dibsTcmbPriceList) {
					dibsTcmbPrice.setPrice(price);
					EntityUtil.saveOrUpdateEntity(dibsTcmbPrice);
				}
				session.flush();					
			}
			else {
				DibsTcmbPrice tcmbPrice = new DibsTcmbPrice();
				tcmbPrice.setIsinMicOid(spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
				tcmbPrice.setPriceDate(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_PRICE_DATE)));
				tcmbPrice.setPrice(price);
				session.save(tcmbPrice);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * <b> Servis adi: </b> SECURITIES_CREATE_ADDDEF_DESCRIPTION <br>
	 * <b>Amac: </b> EkTanim Aciklama Bilgisini verilen algoritmaya göre gösterir. <br>
	 * <b>Spect: </b> http://confluence.mkk.com.tr/pages/viewpage.action?pageId=11042868
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 *
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_CREATE_ADDDEF_DESCRIPTION)
	public SP createAddDefDescription(SP spin) throws KSPException {
		SP spOut = new SP();
		StringBuilder ekTanimAciklama = new StringBuilder();

		try {
			// Ek Tanim Kodunun 4.karakteri var ve Y ise işlem yasaklı
			if (null != StringUtils.substring(spin.getAsString(PARAM_KEY_EKTANIMKODU), 3, 4) && StringUtils.substring(spin.getAsString(PARAM_KEY_EKTANIMKODU), 3, 4).equals("Y"))
				ekTanimAciklama.append("İŞLEM YASAKLI");
			
			// Ek Tanim Kodunun 2.karakteri var ve Z ise satış kısıtı
			else if (null != StringUtils.substring(spin.getAsString(PARAM_KEY_EKTANIMKODU), 1, 2) && StringUtils.substring(spin.getAsString(PARAM_KEY_EKTANIMKODU), 1, 2).equals("Z"))
				ekTanimAciklama.append("SATIŞ KISITLI");
			
			else if ((spin.getAsString(PARAM_KEY_EKTANIMKODU).length() < 4) || StringUtils.substring(spin.getAsString(PARAM_KEY_EKTANIMKODU), 3, 4).equals("X")) {
				// Context sahası kontrolu, Context sahası Y ise
				if (null != spin.getAsString(PARAM_KEY_BAGLAM) && spin.getAsString(PARAM_KEY_BAGLAM).equals("Y"))
					ekTanimAciklama.append("BAĞLAM TAŞIYAN");
				else {
					// Open_Close_Flag Kontrolu
					// Open_Close_Flag X ise
					if (spin.getAsString(PARAM_KEY_HALKAACIKLIKDURUMU).equals("X"))
						ekTanimAciklama.append("HAK KULLANIM");
					
					// Open_Close_Flag Y ise
					if (spin.getAsString(PARAM_KEY_HALKAACIKLIKDURUMU).equals("Y")) {
						ekTanimAciklama.append("AÇIK");
						// Ek Tanım sahasının 3.karakteri kontrol edilir.
						char ch;
						if (spin.getAsString(PARAM_KEY_EKTANIMKODU).length() >= 3) {
							ch = spin.getAsString(PARAM_KEY_EKTANIMKODU).charAt(2);
							
							if (ch == 'H')
								ekTanimAciklama.append(" İNTİFALI");
							else if (ch == 'O')
								ekTanimAciklama.append(" OY İNTİFALI");
							else if (ch == 'T')
								ekTanimAciklama.append(" TEMETTÜ İNTİFALI");
							else
								ekTanimAciklama.append(" ");
						}
					}
					// Open_Close_Flag N ise
					if (spin.getAsString(PARAM_KEY_HALKAACIKLIKDURUMU).equals("N")) {
						ekTanimAciklama.append("KAPALI");
						// Ek Tanım sahasının 3.karakteri kontrol edilir.
						char ch;
						if (spin.getAsString(PARAM_KEY_EKTANIMKODU).length() >= 3) {
							ch = spin.getAsString(PARAM_KEY_EKTANIMKODU).charAt(2);
							if (ch == 'H')
								ekTanimAciklama.append(" İNTİFALI");
							else if (ch == 'O')
								ekTanimAciklama.append(" OY İNTİFALI");
							else if (ch == 'T')
								ekTanimAciklama.append(" TEMETTÜ İNTİFALI");
							else
								ekTanimAciklama.append(" ");
						}
						else {
							ch = spin.getAsString(PARAM_KEY_EKTANIMKODU).charAt(1);
							if (ch != 'X') {
								if (spin.getAsString(PARAM_KEY_NAMA_HAMILINE).equals("H"))
									ekTanimAciklama.append(" HAMİLİNE");
								else if (spin.getAsString(PARAM_KEY_NAMA_HAMILINE).equals("N"))
									ekTanimAciklama.append(" NAMA");
							}
							else if (ch == 'X')
								ekTanimAciklama.append(" ");
						}
					}
				}
			}
			spOut.put(PARAM_KEY_ADDDEF_DESC, ekTanimAciklama.toString());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;

	}

	/**
	 * <b>Servis adi: </b>CREATE_ISINS_IMICS_OP_LOG <br>
	 * <b>Amac: </b>Isin, IsinsMics üzerinde yapılan değişikliklerini loglamak amacıyla kullanılmaktadır. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG)
	public static SP createIsinsImicsOpLog(SP spin) throws KSPException {
		SP spout = new SP();
		
		try {
			Session session = HibernateUtil.getSession();

			String logFieldName = spin.getAsString(PARAM_KEY_LOG_FIELD_NAME);
			String isinMicOid = spin.getAsString(PARAM_KEY_ISIN_MIC_OID);
			String msgIdOid = spin.getAsString(PARAM_KEY_MSG_ID_OID);
			String oldValue = spin.getAsString(PARAM_KEY_OLD_VALUE);
			String newValue = spin.getAsString(PARAM_KEY_NEW_VALUE);
			
			IsinParamMapping isinParamMapping = new IsinParamMappingModel().findIsinParamMappingByCode(logFieldName);
			IsinsImicsOpLog log = new IsinsImicsOpLog();
			log.setMsgIdOid(msgIdOid);
			log.setParamMapping(isinParamMapping);
			log.setOpDate(new MKKDateTime().getDateTime());
			log.setIsinMicOid(isinMicOid);
			log.setOldValue(oldValue);
			log.setNewValue(newValue);

			session.save(log);
			session.flush();
			HibernateUtil.evict(log);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CREATE_ISINS_IMICS_CHANGES_LOG)
	public static SP createIsinImicsChangesLog(SP spin) throws KSPException {
		try {
			String isinMicOid = spin.getAsString(PARAM_KEY_ISIN_MIC_OID);
			String msgIdOid = spin.getAsString(PARAM_KEY_MSG_ID_OID);
			String fieldName = spin.getAsString(PARAM_KEY_LOG_FIELD_NAME);
			String oldValue = spin.getAsString(PARAM_KEY_OLD_VALUE);
			String newValue = spin.getAsString(PARAM_KEY_NEW_VALUE);
			String type = spin.getAsString(PARAM_KEY_TYPE);
			
			SP tempSP = new SP();
			
			if ((StringUtils.equals(type, TYPE_STRING) || StringUtils.equals(type, TYPE_DATE)) && (StringUtils.equals(oldValue, newValue)))
					return new SP();
			else if (StringUtils.equals(type, TYPE_BIGDECIMAL)) {
				if (((StringUtils.isNotBlank(oldValue) && StringUtils.isNotBlank(newValue)) 
						&& (new BigDecimal(oldValue).compareTo(new BigDecimal(newValue)) == 0))
						|| (StringUtils.isBlank(oldValue) && StringUtils.isBlank(newValue)))
					return new SP();
				
				if (StringUtils.isNotBlank(newValue) && (new BigDecimal(newValue).compareTo(new BigDecimal(newValue).setScale(0, RoundingMode.DOWN)) == 0))
						newValue = new BigDecimal(newValue).setScale(0, RoundingMode.DOWN).toString();
			}
			
			if (StringUtils.equals(type, TYPE_DATE)) {
				if (StringUtils.isNotBlank(oldValue))
					oldValue = MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(oldValue));
				if (StringUtils.isNotBlank(newValue))
					newValue = MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(newValue));
			}

			tempSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
			tempSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
			tempSP.put(PARAM_KEY_MSG_ID_OID, msgIdOid);
			tempSP.put(PARAM_KEY_LOG_FIELD_NAME, fieldName);
			tempSP.put(PARAM_KEY_OLD_VALUE, oldValue);
			tempSP.put(PARAM_KEY_NEW_VALUE, newValue);

			ServiceExecuter.execute(tempSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_CREATE_ISIN_LOG)
	public SP createIsinLog(SP spin) throws KSPException {
		String[] isinParams = new String[] {
				IsinParamMappingUtil.FIELD_MIC,
				IsinParamMappingUtil.FIELD_CFI,
				IsinParamMappingUtil.FIELD_DET_CLASS_CODE,
				IsinParamMappingUtil.FIELD_MBR_ID,
				IsinParamMappingUtil.FIELD_IHRAC_TARIHI,
				IsinParamMappingUtil.FIELD_VADESI,
				IsinParamMappingUtil.FIELD_ALOMKK,
				IsinParamMappingUtil.FIELD_IVR_CODE,
				IsinParamMappingUtil.FIELD_KIYMET_YONETICISI,
				IsinParamMappingUtil.FIELD_REG_VALUE,
				IsinParamMappingUtil.FIELD_BAGLI_GRUP_DESC,
				IsinParamMappingUtil.FIELD_PRIV_PLACEMENT_FLAG,
				IsinParamMappingUtil.FIELD_ISIN_DESC,
				IsinParamMappingUtil.FIELD_SERIES_GROUP,
				IsinParamMappingUtil.FIELD_SERMAYE_TURU,
				IsinParamMappingUtil.FIELD_REG_CAPITAL_CEILING,
				IsinParamMappingUtil.FIELD_CAPITAL,
				IsinParamMappingUtil.FIELD_TTSG_DATE,
				IsinParamMappingUtil.FIELD_TTSG_NO,
				IsinParamMappingUtil.FIELD_SEC_BAN_STAT,
				IsinParamMappingUtil.FIELD_EXCH_CODE,
				IsinParamMappingUtil.FIELD_CH_SEC_CODE,
				IsinParamMappingUtil.FIELD_GROUP_CODE,
				IsinParamMappingUtil.FIELD_ODEME_TURU,
				IsinParamMappingUtil.FIELD_KUPON_SAYISI,
				IsinParamMappingUtil.FIELD_JOINT_DECLARATION_CODE,
				IsinParamMappingUtil.FIELD_SEC_STAT,
				IsinParamMappingUtil.FIELD_CURR_CODE,
				IsinParamMappingUtil.FIELD_XMARKET_CODE,
				IsinParamMappingUtil.FIELD_MIN_OP_NUMBER,
				IsinParamMappingUtil.FIELD_VALIDITY,
				IsinParamMappingUtil.FIELD_COMMISSION_STATE,
				IsinParamMappingUtil.FIELD_INVALIDITY,
				IsinParamMappingUtil.FIELD_SEC_CLASS,
				IsinParamMappingUtil.FIELD_MARKET_TYPE,
				IsinParamMappingUtil.FIELD_VADE_BASLANGIC_TARIHI,
				IsinParamMappingUtil.FIELD_SALE_PLACE,
				IsinParamMappingUtil.FIELD_KAYDI_IHRAC,
				IsinParamMappingUtil.FIELD_YYF_CODE,
				IsinParamMappingUtil.FIELD_KURUL_KAYIT_UCRETI,
				IsinParamMappingUtil.FIELD_TAKSIT_SAYISI
		};

		try {
			SP tempSP = new SP();
			tempSP.put(PARAM_KEY_ISIN_MIC_OID, spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
			tempSP.put(PARAM_KEY_MSG_ID_OID, spin.getAsString(PARAM_KEY_MESSAGE_OID));
			tempSP.put(PARAM_KEY_OLD_VALUE, "");
			tempSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);

			for (int i = 0; i < isinParams.length; i++) {
				if (!"".equals(spin.getAsString(isinParams[i]))) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, isinParams[i]);
					tempSP.put(PARAM_KEY_NEW_VALUE, spin.getAsString(isinParams[i]));
					ServiceExecuter.execute(tempSP);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * 
	 * @param den
	 * @param status
	 * @param mbrUserCode
	 * @param msgFuncOid
	 * @param messageOid
	 * @param purpose
	 * @throws KSPException
	 */
	public static void createDenLog(Denomination den, String status, String mbrUserCode, String msgFuncOid, String messageOid, String purpose) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			DenominationLogs denLog = new DenominationLogs();
			denLog.setAddDefCodeOid(den.getSecAdditionalDef());
			denLog.setAmount(den.getAmount());
			denLog.setCancelStat(den.getCancelStat());
			denLog.setCmbRecStat(den.getCmbRecStat());
			denLog.setCurrCodeOid(den.getCurrCode());
			denLog.setDematerializationStat(den.getDematerializationStat());
			denLog.setDestructionStat(den.getDestructionStat());
			denLog.setDividentCouponno(den.getDividentCouponno());
			denLog.setEndSerialno(den.getEndSerialno());
			denLog.setIsinOid(den.getIsin());
			denLog.setKupur(den.getKupur());
			denLog.setLogDate(new MKKDateTime().getDateTime());
			denLog.setMbrUserCode(mbrUserCode);
			denLog.setMsgFunctionOid(msgFuncOid);
			denLog.setMsgIdOid(messageOid);
			denLog.setMsgPurpose(purpose);
			denLog.setNomineeBearer(den.getNomineeBearer());
			
			if (purpose.equals(SecuritiesConstants.LOG_PURPOSE_KUPUR))
				denLog.setOpStat("GN");
			else
				denLog.setOpStat(purpose);
			
			denLog.setOpposeIdOid(den.getOpposeIdOid());
			denLog.setPaymentBanStat(den.getPaymentBanStat());
			denLog.setPaymentBanStatDesc(den.getPaymentBanStatDesc());
			denLog.setPreemptiveCouponno(den.getPreemptiveCouponno());
			denLog.setSeries(den.getSeries());
			denLog.setSeriesGroup(den.getSeriesGroup());
			denLog.setStartSerialno(den.getStartSerialno());
			denLog.setStatusCode(status);
			denLog.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			EntityUtil.saveOrUpdateEntity(denLog);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * CSV logu atan metot COMMON_LOG_CSV_OPERATIONS servisini çağırır. MESSAGE_OID, MSG_SEQ_NO, CSV_ROW, ERROR_CODE
	 * 
	 * @param msgOid
	 * @param msgSeqNo
	 * @param csvRow
	 * @param errorCode
	 */
	public static void createCSVLog(String msgOid, String msgSeqNo, String csvRow, String errorCode, boolean bNewTx) throws KSPException {
		MessageDetailUtil.createMessageDetail(msgOid, msgSeqNo, csvRow, errorCode, bNewTx);
	}

	 
	/**
	 * serviceName : SECURITIES_CREATE_ITFA_SWIFT_NOTIF_FOR_COUPON
	 * 
	 * @param spIn
	 * @return
	 * @throws Throwable
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_CREATE_ITFA_SWIFT_NOTIF_FOR_COUPON)
	public static SP createItfaSwiftNotifForCoupon(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			OSTCouponDesc ostCouponDescNew = null;
			VDMKCouponDesc vdmkCouponDescNew = null;
			DIBSCoupon dibsCouponNew = null;
			boolean oldRecordAndNoChange = false;
			String swiftProcessRef = "";
			String prevSendRef = "";
			String vdkObjid = "";
			String dibsObjid = "";
			String purpose = "";
			String procValue = ""; 
			String ostObjid = "";
			String kiymetSinifi = spin.getAsString("KIYMET_SINIFI");
			String processType = spin.getAsString(PARAM_KEY_OP_STAT);

			if (spin.existsAndNotEmpty(PARAM_KEY_OST_COUPON_DESC_NEW_OID))
				ostCouponDescNew = session.get(OSTCouponDesc.class, spin.getAsString(PARAM_KEY_OST_COUPON_DESC_NEW_OID));

			if (spin.existsAndNotEmpty(PARAM_KEY_VDMK_COUPON_DESC_NEW_OID))
				vdmkCouponDescNew = session.get(VDMKCouponDesc.class, spin.getAsString(PARAM_KEY_VDMK_COUPON_DESC_NEW_OID));

			if (spin.existsAndNotEmpty("DIBS_COUPON_NEW_OID"))
				dibsCouponNew = session.get(DIBSCoupon.class, spin.getAsString("DIBS_COUPON_NEW_OID"));

			if ((ostCouponDescNew != null && ostCouponDescNew.getFaizOdemeTarihi() != null && ostCouponDescNew.getFaizOrani() != null && !ostCouponDescNew.getFaizOrani().toString().equals("0"))
					|| (vdmkCouponDescNew != null && vdmkCouponDescNew.getFaizOdemeTarihi() != null && vdmkCouponDescNew.getFaizOrani() != null && !vdmkCouponDescNew.getFaizOrani().toString().equals("0"))
					|| (dibsCouponNew != null && dibsCouponNew.getFaizOdemeTarihi() != null && dibsCouponNew.getFaizOrani() != null && !dibsCouponNew.getFaizOrani().toString().equals("0")))
				procValue = "COMP";
			else
				procValue = "INCO";

			if (ostCouponDescNew != null && processType.equals(KSPConstants.OP_STAT_GUNCELLEME))
				ostObjid = ostCouponDescNew.getOstCouponDescOid();
			else if (ostCouponDescNew != null && processType.equals(KSPConstants.OP_STAT_SILME))
				ostObjid = ostCouponDescNew.getObjid();

			if (vdmkCouponDescNew != null && processType.equals(KSPConstants.OP_STAT_GUNCELLEME))
				vdkObjid = vdmkCouponDescNew.getVdmkCouponDescOid();
			else if (vdmkCouponDescNew != null && processType.equals(KSPConstants.OP_STAT_SILME))
				vdkObjid = vdmkCouponDescNew.getObjid();

			if (dibsCouponNew != null && processType.equals(KSPConstants.OP_STAT_GUNCELLEME))
				dibsObjid = dibsCouponNew.getRelDibsCouponOid();
			else if (dibsCouponNew != null && processType.equals(KSPConstants.OP_STAT_SILME))
				dibsObjid = dibsCouponNew.getObjid();

			Query <ItfaSwiftNotif> queryItfa = session.createQuery("select iSwfnt from ItfaSwiftNotif iSwfnt where iSwfnt.ostCouponDescOid = :ostCouponDescOid or iSwfnt.vdmkCouponDescOid =:vdmkCouponDescOid or iSwfnt.dibsCouponsOid =:dibsCouponsOid ");
			queryItfa.setParameter("ostCouponDescOid", ostObjid);
			queryItfa.setParameter("vdmkCouponDescOid", vdkObjid);
			queryItfa.setParameter("dibsCouponsOid", dibsObjid);

			List<ItfaSwiftNotif> itfaSwiftNotifList = queryItfa.list();
			
			if(!itfaSwiftNotifList.isEmpty()) {
				for(ItfaSwiftNotif itfaSwiftNotif : itfaSwiftNotifList) {
					swiftProcessRef = itfaSwiftNotif.getSwiftProcessRef();
					prevSendRef = itfaSwiftNotif.getMsgRef();
					
					if (processType.equals(KSPConstants.OP_STAT_GUNCELLEME)) {
						purpose = SecuritiesConstants.PURPOSE_MT564REPL_INTR;
						
						if (kiymetSinifi.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)) {
							VDMKCouponDesc vdmkCouponDescOld = session.get(VDMKCouponDesc.class, vdmkCouponDescNew.getVdmkCouponDescOid());
							
							if (vdmkCouponDescNew.getFaizOdemeTarihi().equals(vdmkCouponDescOld.getFaizOdemeTarihi()) && vdmkCouponDescNew.getFaizOrani().compareTo(vdmkCouponDescOld.getFaizOrani()) == 0)
								oldRecordAndNoChange = true;
						}
						else if (kiymetSinifi.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) {
							OSTCouponDesc ostCouponDescOld = session.get(OSTCouponDesc.class, ostCouponDescNew.getOstCouponDescOid());
							
							if (ostCouponDescNew.getFaizOdemeTarihi().equals(ostCouponDescOld.getFaizOdemeTarihi()) && ostCouponDescNew.getFaizOrani().compareTo(ostCouponDescOld.getFaizOrani()) == 0)
								oldRecordAndNoChange = true;
						}
						else if (kiymetSinifi.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)) {
							DIBSCoupon dibsCouponOld = session.get(DIBSCoupon.class, dibsCouponNew.getRelDibsCouponOid());
							
							if (dibsCouponNew.getFaizOdemeTarihi().equals(dibsCouponOld.getFaizOdemeTarihi()) 
									&& !dibsCouponNew.getObjid().equals(dibsCouponOld.getObjid())
									&& dibsCouponNew.getFaizOrani().compareTo(dibsCouponOld.getFaizOrani()) == 0)
								oldRecordAndNoChange = true;
						}
					}
					else if (processType.equals(KSPConstants.OP_STAT_SILME))
						purpose = SecuritiesConstants.PURPOSE_MT564WITH_INTR;
					
					if (oldRecordAndNoChange) { 
						purpose = "";
						itfaSwiftNotif.setOstCouponDescOid(ostCouponDescNew != null ? ostCouponDescNew.getObjid() : "");
						itfaSwiftNotif.setVdmkCouponDescOid(vdmkCouponDescNew != null ? vdmkCouponDescNew.getObjid() : "");
						itfaSwiftNotif.setDibsCouponsOid(dibsCouponNew != null ? dibsCouponNew.getObjid() : "");
						EntityUtil.saveOrUpdateEntity(itfaSwiftNotif);
					}
				}
			}
			else
				purpose = SecuritiesConstants.PURPOSE_MT564NEWM_INTR;
			
			if (!purpose.equals("")) {
				spin.put(PARAM_KEY_SWIFT_PROCESS_REF, swiftProcessRef);
				spin.put(PARAM_KEY_PREV_SEND_REF, prevSendRef);
				spin.put("PROC_VALUE", procValue);
				spin.put("EVENT_TYPE", "INTR");
				spin.put("VDMK_COUPON_DESC_OID", vdmkCouponDescNew != null ? vdmkCouponDescNew.getObjid() : "");
				spin.put("OST_COUPON_DESC_OID", ostCouponDescNew != null ? ostCouponDescNew.getObjid() : "");
				spin.put("DIBS_COUPON_OID", dibsCouponNew != null ? dibsCouponNew.getObjid() : "");
				spin.put("MAND_VOLU_IND", "MAND");
				spin.put("VALUE_DATE", getSettlementDate(spin.getAsString("FAIZ_ODEME_TARIHI")));
				spin.put("VALUE_DATE_SW", MKKDateTimeUtil.formatAsMKKDateDash(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("VALUE_DATE"))));
				makeItfaSwiftNotif(spin, purpose);
			}
			session.flush();
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}

		return null;
	}

	/**
	 * serviceName : SECURITIES_CREATE_ITFA_SWIFT_NOTIF_FOR_EK_ODEME
	 * 
	 * @param spIn
	 * @return
	 * @throws Throwable
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_CREATE_ITFA_SWIFT_NOTIF_FOR_EK_ODEME)
	public static SP createItfaSwiftNotifForEkOdeme(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String purpose = "";
			String ostObjid = "";
			String swiftProcessRef = "";
			String prevSendRef = "";
			String vdkObjid = "";
			String kiymetSinifi = spin.getAsString("KIYMET_SINIFI");
			String processType = spin.getAsString(PARAM_KEY_OP_STAT);
			
			OSTCouponDesc ostCouponDescNew = null;
			VDMKCouponDesc vdmkCouponDescNew = null;

			if (spin.existsAndNotEmpty(PARAM_KEY_OST_COUPON_DESC_NEW_OID))
				ostCouponDescNew = session.get(OSTCouponDesc.class, spin.getAsString(PARAM_KEY_OST_COUPON_DESC_NEW_OID));

			if (spin.existsAndNotEmpty(PARAM_KEY_VDMK_COUPON_DESC_NEW_OID))
				vdmkCouponDescNew = session.get(VDMKCouponDesc.class, spin.getAsString(PARAM_KEY_VDMK_COUPON_DESC_NEW_OID));
			
			if (ostCouponDescNew != null && processType.equals(KSPConstants.OP_STAT_GUNCELLEME))
				ostObjid = ostCouponDescNew.getOstCouponDescOid();

			if (vdmkCouponDescNew != null && processType.equals(KSPConstants.OP_STAT_GUNCELLEME))
				vdkObjid = vdmkCouponDescNew.getVdmkCouponDescOid();

			Query<ItfaSwiftNotif> queryItfa = session.createQuery("select iSwfnt from ItfaSwiftNotif iSwfnt where iSwfnt.ostCouponDescOid = :ostCouponDescOid or iSwfnt.vdmkCouponDescOid =:vdmkCouponDescOid ");
			queryItfa.setParameter("ostCouponDescOid", ostObjid);
			queryItfa.setParameter("vdmkCouponDescOid", vdkObjid);

			List<ItfaSwiftNotif> itfaSwiftNotifitList = queryItfa.list();

			if (!itfaSwiftNotifitList.isEmpty()) {
				
				for(ItfaSwiftNotif itfaSwiftNotif : itfaSwiftNotifitList) {
					swiftProcessRef = itfaSwiftNotif.getSwiftProcessRef();
					prevSendRef = itfaSwiftNotif.getMsgRef();

					if (kiymetSinifi.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)) {
						VDMKCouponDesc vdmkCouponDescOld = session.get(VDMKCouponDesc.class, vdmkCouponDescNew.getVdmkCouponDescOid());
						
						if ((vdmkCouponDescOld.getEkOdemeTarihi() == null && vdmkCouponDescNew.getEkOdemeTarihi() != null)
								|| (vdmkCouponDescOld.getEkOdemeOrani().compareTo(new BigDecimal(0)) == 0 && vdmkCouponDescNew.getEkOdemeOrani().compareTo(new BigDecimal(0)) != 0))
							purpose = SecuritiesConstants.PURPOSE_MT564NEWM_INTR_EO;
						else if ((vdmkCouponDescOld.getEkOdemeTarihi() != null && vdmkCouponDescNew.getEkOdemeTarihi() != null
									&& !vdmkCouponDescNew.getEkOdemeTarihi().equals(vdmkCouponDescOld.getEkOdemeTarihi()))
										|| (vdmkCouponDescOld.getEkOdemeOrani().compareTo(new BigDecimal(0)) != 0 && vdmkCouponDescNew.getEkOdemeOrani().compareTo(new BigDecimal(0)) != 0
										&& vdmkCouponDescNew.getEkOdemeOrani().compareTo(vdmkCouponDescOld.getEkOdemeOrani()) != 0))
							purpose = SecuritiesConstants.PURPOSE_MT564REPL_INTR_EO;
						else if ((vdmkCouponDescOld.getEkOdemeTarihi() != null && vdmkCouponDescNew.getEkOdemeTarihi() == null)
									|| (vdmkCouponDescOld.getEkOdemeOrani().compareTo(new BigDecimal(0)) != 0 
									&& vdmkCouponDescNew.getEkOdemeOrani().compareTo(new BigDecimal(0)) == 0))
							purpose = SecuritiesConstants.PURPOSE_MT564WITH_INTR_EO;
					}
					else if (kiymetSinifi.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) {
						OSTCouponDesc ostCouponDescOld = session.get(OSTCouponDesc.class, ostCouponDescNew.getOstCouponDescOid());
						
						if ((ostCouponDescOld.getEkOdemeTarihi() == null && ostCouponDescNew.getEkOdemeTarihi() != null)
								|| (ostCouponDescOld.getEkOdemeOrani().compareTo(new BigDecimal(0)) == 0 
								&& ostCouponDescNew.getEkOdemeOrani().compareTo(new BigDecimal(0)) != 0))
							purpose = SecuritiesConstants.PURPOSE_MT564NEWM_INTR_EO;
						else if ((ostCouponDescOld.getEkOdemeTarihi() != null && ostCouponDescNew.getEkOdemeTarihi() != null && !ostCouponDescNew.getEkOdemeTarihi().equals(ostCouponDescOld.getEkOdemeTarihi()))
									|| (ostCouponDescOld.getEkOdemeOrani().compareTo(new BigDecimal(0)) != 0 && ostCouponDescNew.getEkOdemeOrani().compareTo(new BigDecimal(0)) != 0 
									&& ostCouponDescNew.getEkOdemeOrani().compareTo(ostCouponDescOld.getEkOdemeOrani()) != 0))
							purpose = SecuritiesConstants.PURPOSE_MT564REPL_INTR_EO;
						else if ((ostCouponDescOld.getEkOdemeTarihi() != null 
								&& ostCouponDescNew.getEkOdemeTarihi() == null) 
								|| (ostCouponDescOld.getEkOdemeOrani().compareTo(new BigDecimal(0)) != 0 
								&& ostCouponDescNew.getEkOdemeOrani().compareTo(new BigDecimal(0)) == 0))
							purpose = SecuritiesConstants.PURPOSE_MT564WITH_INTR_EO;
					}
				}

			}

			if (!purpose.equals("")) {
				spin.put(PARAM_KEY_SWIFT_PROCESS_REF, swiftProcessRef);
				spin.put(PARAM_KEY_PREV_SEND_REF, prevSendRef);
				spin.put("PROC_VALUE", "COMP");
				spin.put("EVENT_TYPE", "INTR");
				spin.put("VDMK_COUPON_DESC_OID", vdmkCouponDescNew != null ? vdmkCouponDescNew.getObjid() : "");
				spin.put("OST_COUPON_DESC_OID", ostCouponDescNew != null ? ostCouponDescNew.getObjid() : "");
				spin.put("MAND_VOLU_IND", "MAND");
				spin.put("VALUE_DATE", getSettlementDate(spin.getAsString("EK_ODEME_TARIH")));
				spin.put("VALUE_DATE_SW", MKKDateTimeUtil.formatAsMKKDateDash(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("VALUE_DATE"))));
				makeItfaSwiftNotif(spin, purpose);
			}
			session.flush();
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}

		return null;
	}

	/**
	 * serviceName : SECURITIES_CREATE_ITFA_SWIFT_NOTIF_FOR_ISIN
	 * 
	 * @param spIn
	 * @return
	 * @throws Throwable
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_CREATE_ITFA_SWIFT_NOTIF_FOR_ISIN)
	public SP createItfaSwiftNotifForIsin(SP spin) throws KSPException {
		String purpose = "";

		try {
			boolean itfaNotifRecordFound = false;
			String swiftProcessRef = "";
			String prevSendRef = "";
			String procValue = "COMP";
			String evetType = "REDM";
			String processType = spin.getAsString(PARAM_KEY_OP_STAT);
			
			Session session = HibernateUtil.getSession();
			
			if (processType.equals(KSPConstants.OP_STAT_GIRIS)) {
				purpose = SecuritiesConstants.PURPOSE_MT564NEWM_REDM;
				procValue = "COMP";
			}
			else if (processType.equals(KSPConstants.OP_STAT_GUNCELLEME) || processType.equals(KSPConstants.OP_STAT_SILME)) {
				Query<ItfaSwiftNotif> query = session.createQuery("select iSwfnt from ItfaSwiftNotif iSwfnt where iSwfnt.isinOid = :isinOid ");
				query.setParameter(QUERY_PARAM_ISIN_OID, spin.getAsString(PARAM_KEY_ISIN_OID));
				List<ItfaSwiftNotif> itfaSwiftNotifList= query.list();
				
				if (!itfaSwiftNotifList.isEmpty()) {
					for(ItfaSwiftNotif itfaSwiftNotif : itfaSwiftNotifList) {
						itfaNotifRecordFound = true;
						swiftProcessRef = itfaSwiftNotif.getSwiftProcessRef();
						prevSendRef = itfaSwiftNotif.getMsgRef();	
					}
				}
				
				if (processType.equals(KSPConstants.OP_STAT_GUNCELLEME)) {
					String secClassCodeNew = spin.getAsString("SEC_CLASS_CODE_NEW");
					String secClassCodeOld = spin.getAsString("SEC_CLASS_CODE_OLD");
					if ((secClassCodeOld.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL) || secClassCodeOld.equals(KSPConstants.SECURITY_CLASS_CODE_VDK) || secClassCodeOld.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS))
							&& (secClassCodeNew.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL) || secClassCodeNew.equals(KSPConstants.SECURITY_CLASS_CODE_VDK) || secClassCodeNew.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS))
							&& !spin.getAsString("ISIN_VADESI_OLD").equals(spin.getAsString("ISIN_VADESI_NEW"))) {

						if (itfaNotifRecordFound)
							purpose = SecuritiesConstants.PURPOSE_MT564REPL_REDM;
						else
							purpose = SecuritiesConstants.PURPOSE_MT564NEWM_REDM;

					}
					else if ((secClassCodeOld.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL) || secClassCodeOld.equals(KSPConstants.SECURITY_CLASS_CODE_VDK) || secClassCodeOld.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS))
								&& (!secClassCodeNew.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL) && !secClassCodeNew.equals(KSPConstants.SECURITY_CLASS_CODE_VDK) && !secClassCodeNew.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS))) {
						if (itfaNotifRecordFound)
							purpose = SecuritiesConstants.PURPOSE_MT564WITH_REDM;
						else
							purpose = "";
					}
					else if ((!secClassCodeOld.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL) && !secClassCodeOld.equals(KSPConstants.SECURITY_CLASS_CODE_VDK) && !secClassCodeOld.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS))
								&& (secClassCodeNew.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL) || secClassCodeNew.equals(KSPConstants.SECURITY_CLASS_CODE_VDK) || secClassCodeNew.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS))) {
						purpose = SecuritiesConstants.PURPOSE_MT564NEWM_REDM;
						procValue = "COMP";
					}
				}
				else if (processType.equals(KSPConstants.OP_STAT_SILME)) {
					if (itfaNotifRecordFound) {
						procValue = "COMP";
						purpose = SecuritiesConstants.PURPOSE_MT564WITH_REDM;
					}
					else
						purpose = "";
				}
			}

			if (!purpose.equals("")) {
				if (spin.getAsString(PARAM_KEY_SEC_CLASS_CODE).equals(KSPConstants.SECURITY_CLASS_CODE_DIBS) && spin.getAsString(PARAM_KEY_ISIN).substring(9, 10).equals("K"))
					spin.put("ADDTL", "");
				
				spin.put(PARAM_KEY_SWIFT_PROCESS_REF, swiftProcessRef);
				spin.put(PARAM_KEY_PREV_SEND_REF, prevSendRef);
				spin.put("PROC_VALUE", procValue);
				spin.put("EVENT_TYPE", evetType);
				spin.put("MAND_VOLU_IND", "MAND");
				spin.put("VALUE_DATE", getSettlementDate(spin.getAsString("FAIZ_ODEME_TARIHI")));
				spin.put("VALUE_DATE_SW", MKKDateTimeUtil.formatAsMKKDateDash(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("VALUE_DATE"))));
				makeItfaSwiftNotif(spin, purpose);
			}
			session.flush();
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		
		return null;
	}

	/**
	 * 
	 * @param spin
	 * @param vrntDescNew
	 * @param vrntDescOld
	 * @param processType
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static String createItfaSwiftNotifForVarant(SP spin, VarantDesc vrntDescNew, VarantDesc vrntDescOld, String processType) throws KSPException {
		String purpose = "";

		try {			
			Session session = HibernateUtil.getSession();
			
			boolean itfaNotifRecordFound = false;
			boolean vkIdUpdated = false;
			String swiftProcessRef = "";
			String prevSendRef = "";
			String evetType = "EXWA";
			
			if (processType.equals(SecuritiesConstants.OP_TYPE_DESC)) {
				purpose = SecuritiesConstants.PURPOSE_MT564NEWM_EXWA;
			}
			else if (processType.equals(SecuritiesConstants.OP_TYPE_UPDATE)) {

				Query<ItfaSwiftNotif> query = session.createQuery("select iSwfnt from ItfaSwiftNotif iSwfnt where iSwfnt.isinOid = :isinOid ");
				query.setParameter(QUERY_PARAM_ISIN_OID, vrntDescNew.getIsin().getObjid());
				List<ItfaSwiftNotif> itfaSwiftNotifList = query.list();
				
				if (!itfaSwiftNotifList.isEmpty()) {
					for(ItfaSwiftNotif itfaSwiftNotif : itfaSwiftNotifList) {
						itfaNotifRecordFound = true;
						swiftProcessRef = itfaSwiftNotif.getSwiftProcessRef();
						prevSendRef = itfaSwiftNotif.getMsgRef();
					}
				}
				
				Query<Object[]> queryVkOld = session.createQuery("select vkId.redemptionIsinOid, vkId.ratio from VarantKiymetItfaDetay vkId where vkId.redemptionIsinOid is not null and vkId.varantDescOid = :varantDescOid ");
				queryVkOld.setParameter(QUERY_PARAM_VARANT_DESC_OID, vrntDescOld.getObjid());
				List<Object[]> vkOld = queryVkOld.list();
				
				HashMap<String, BigDecimal> vkOldHashmap = new HashMap<>();
				for (int k = 0; k < vkOld.size(); k++) {
					vkOldHashmap.put((queryVkOld.list().get(k))[0].toString(), (BigDecimal)(queryVkOld.list().get(k))[1]);
				}
				
				Query<VarantKiymetItfaDetay> queryVkNew = session.createQuery("select vkId from VarantKiymetItfaDetay vkId where vkId.redemptionIsinOid is not null and vkId.varantDescOid = :varantDescOid ");
				queryVkNew.setParameter(QUERY_PARAM_VARANT_DESC_OID, vrntDescNew.getObjid());
				VarantKiymetItfaDetay vkId = null;
				List<VarantKiymetItfaDetay> vkNew = queryVkNew.list();
				
				for (int k = 0; k < vkNew.size(); k++) {
					vkId = vkNew.get(k);
					String newIsinOid = vkId.getRedemptionIsinOid();
					String newRatio = vkId.getRatio() == null ? null : vkId.getRatio().toString();
					
					if (!vkOldHashmap.containsKey(newIsinOid) || (vkOldHashmap.containsKey(newIsinOid) && !StringUtils.equals(vkOldHashmap.get(newIsinOid).toString(), newRatio)))
						vkIdUpdated = true;
				}
				if (!vkIdUpdated && (!StringUtils.equals(Tools.defaultEmptyIfNull(vrntDescNew.getItfaYontemCesidi()), Tools.defaultEmptyIfNull(vrntDescOld.getItfaYontemCesidi()))
								|| !StringUtils.equals(Tools.defaultEmptyIfNull(vrntDescNew.getVarantTipi()), Tools.defaultEmptyIfNull(vrntDescOld.getVarantTipi()))
								|| !StringUtils.equals(Tools.defaultEmptyIfNull(vrntDescNew.getYatArcKiymDegOrani()), Tools.defaultEmptyIfNull(vrntDescOld.getYatArcKiymDegOrani()))
								|| !StringUtils.equals(Tools.defaultEmptyIfNull(vrntDescNew.getSonIslemTarihi()), Tools.defaultEmptyIfNull(vrntDescOld.getSonIslemTarihi()))
								|| !StringUtils.equals(Tools.defaultEmptyIfNull(vrntDescNew.getNakavtTarihi()), Tools.defaultEmptyIfNull(vrntDescOld.getNakavtTarihi()))
								|| !StringUtils.equals(Tools.defaultEmptyIfNull(vrntDescNew.getItfaVadeTarihi()), Tools.defaultEmptyIfNull(vrntDescOld.getItfaVadeTarihi()))))
					vkIdUpdated = true;

				if (vkIdUpdated && itfaNotifRecordFound)
					purpose = SecuritiesConstants.PURPOSE_MT564REPL_EXWA;
				else if (vkIdUpdated && !itfaNotifRecordFound)
					purpose = SecuritiesConstants.PURPOSE_MT564NEWM_EXWA;
			}

			if (!purpose.equals("")) {

				String mandValue = "";
				String evtCmpSvs = "";

				if (vrntDescNew.getIsin().getDetClassCode().equals("AVR") || vrntDescNew.getIsin().getDetClassCode().equals("SVR")) {
					if (vrntDescNew.getItfaYontemCesidi() != null && (vrntDescNew.getItfaYontemCesidi().equals("NO") || vrntDescNew.getItfaYontemCesidi().equals("NK")))
						mandValue = "MAND";
					else if (vrntDescNew.getItfaYontemCesidi() != null && vrntDescNew.getItfaYontemCesidi().equals("KO"))
						mandValue = "VOLU";
				}
				else if (vrntDescNew.getIsin().getDetClassCode().equals("ATS") || vrntDescNew.getIsin().getDetClassCode().equals("STS") || vrntDescNew.getIsin().getDetClassCode().equals("IS"))
					mandValue = "MAND";

				if (vrntDescNew.getIsin().getDetClassCode().equals("AVR") || vrntDescNew.getIsin().getDetClassCode().equals("SVR") || vrntDescNew.getIsin().getDetClassCode().equals("IS")) {
					if (vrntDescNew.getOranFlag() != null && vrntDescNew.getOranFlag().toString().equals("1"))
						evtCmpSvs = "COMP";
					else
						evtCmpSvs = "INCO";
				}
				else if (vrntDescNew.getIsin().getDetClassCode().equals("ATS") || vrntDescNew.getIsin().getDetClassCode().equals("STS"))
					evtCmpSvs = "COMP";

				String varantType = "";
				if (spin.existsAndNotEmpty(PARAM_KEY_VARANT_TIPI) && spin.getAsString(PARAM_KEY_VARANT_TIPI).equals("1"))
					varantType = "AMER";
				else if (spin.existsAndNotEmpty(PARAM_KEY_VARANT_TIPI) && spin.getAsString(PARAM_KEY_VARANT_TIPI).equals("2"))
					varantType = "EURO";

				int indexIsin = 0;
				for (int k = 0; k < spin.getSize(PARAM_KEY_DETAY_TABLO); k++) {
					if (_getIsin(spin.getAsString(PARAM_KEY_DETAY_TABLO, k, PARAM_KEY_ISIN), "") != null) {
						spin.put("DAYANAK_VARLIK_LIST", indexIsin, "DAYANAK_ISIN", spin.getAsString(PARAM_KEY_DETAY_TABLO, k, PARAM_KEY_ISIN));
						spin.put("DAYANAK_VARLIK_LIST", indexIsin, "DONUSUM_KATSAYISI", spin.getAsString(PARAM_KEY_DETAY_TABLO, k, "KIYMET_DEGISIM_ORANI"));
						indexIsin++;
					}
				}

				spin.put(PARAM_KEY_ISIN_OID, vrntDescNew.getIsin().getObjid());
				spin.put(PARAM_KEY_SWIFT_PROCESS_REF, swiftProcessRef);
				spin.put(PARAM_KEY_PREV_SEND_REF, prevSendRef);
				spin.put("EVENT_TYPE", evetType);
				spin.put("MAND_VOLU_IND", mandValue);
				spin.put("PROC_VALUE", evtCmpSvs);
				spin.put("RDTE", MKKDateTimeUtil.addDays(new MKKDateTime(vrntDescNew.getSonIslemTarihi()), 2).toDateStringAs("-"));
				spin.put(PARAM_KEY_KIYMET_TURU, vrntDescNew.getIsin().getDetClassCode());
				spin.put(PARAM_KEY_VARANT_TIPI, varantType);
				spin.put(PARAM_KEY_ITFA_ODEME_TARIHI, spin.existsAndNotBlank(PARAM_KEY_ITFA_VADE_TARIHI) ? new MKKDateTime(spin.getAsString(PARAM_KEY_ITFA_VADE_TARIHI)).toDateStringAs("-") : "");
				spin.put(PARAM_KEY_SON_ISLEM_TARIHI, spin.existsAndNotBlank(PARAM_KEY_SON_ISLEM_TARIHI) ? new MKKDateTime(spin.getAsString(PARAM_KEY_SON_ISLEM_TARIHI)).toDateStringAs("-") : "");
				spin.put("NAKAVT_TARIHI", spin.existsAndNotBlank("NAKAVT_TARIHI") ? new MKKDateTime(spin.getAsString("NAKAVT_TARIHI")).toDateStringAs("-") : "");
				spin.put("UZLASI_YONTEMI", spin.getAsString("ITFA_YONT_CESIT"));
				spin.put("KULLANIM_FIYATI", spin.getAsString("KULLANIM_FIYATI"));
				spin.put("NAKDI_UZLASI_KATSAYISI", spin.getAsString("YATARC_KIYM_DEG_ORANI"));
				spin.put("ONAY_TARIHI", new MKKDateTime(((Message) session.get(Message.class, vrntDescNew.getAppMsgIdOid())).getReceivedDate()).toDateStringAs("-"));
				spin.put(PARAM_KEY_VARANT_DESC_OID, vrntDescNew.getObjid());
				makeItfaSwiftNotif(spin, purpose);
			}
			session.flush();
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		
		return purpose;
	}

	/**
	 * <b>Servis adi: </b>UPDATE_ISINMIC_SEC_STAT <br>
	 * <b>Amac: </b>Kıymet Durum güncelleme. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>ISIN_MIC_OID, SEC_STAT <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>SONUC
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.UPDATE_ISINMIC_SEC_STAT)
	public SP updateIsinMicSecStat(SP spin) throws KSPException {
		SP spOut = new SP();

		try {
			Session session = HibernateUtil.getSession();
			IsinsMic isinMic = SecuritiesUtil._getDefinedIsinMicByOid(spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
			
			EntityUtil.lockObjectWithNoWait(isinMic);
		
			if (isinMic != null) {
				String oldSecStat = isinMic.getSecStat();
				isinMic.setSecStat(spin.getAsString(PARAM_KEY_SEC_STAT));
				session.update(isinMic);
				session.flush();

				SP tempSP = new SP();
				tempSP.put(PARAM_KEY_ISIN_MIC_OID, isinMic.getObjid());
				tempSP.put(PARAM_KEY_MSG_ID_OID, spin.getAsString(PARAM_KEY_MSG_ID_OID));
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_SEC_STAT);
				tempSP.put(PARAM_KEY_OLD_VALUE, oldSecStat);
				tempSP.put(PARAM_KEY_NEW_VALUE, spin.getAsString(PARAM_KEY_SEC_STAT));
				tempSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
				ServiceExecuter.execute(tempSP);
			}

			spOut.put(PARAM_KEY_SONUC, "TAMAM");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_UPDATE_DENOMINATION_US <br>
	 * <b>Amac: </b> Kıymet küpür tanımlama işlemi için yazılmış bir servistir. <br>
	 * <b>Spect: </b> UnknownShare için yazılmış bir servistir. <br>
	 * <b>Input: </b> ISIN, ILKSERINO, SONSERINO, PARABIRIMI, OID, ADD_DEF_CODE, OPPOSE_ID_OID <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_UPDATE_DENOMINATION_US)
	public SP updateDenomination_US(SP spin) throws KSPException {
		SP spOut = new SP();
		final String PURPOSE_ACCEPT_BP12 = "ACCEPT_REGISTRATION";
		
		try {
			Session session = HibernateUtil.getSession();
			if (spin.existsAndNotBlank(PARAM_KEY_ISIN))
				spin.put(PARAM_KEY_ISIN_CODE, spin.getAsString(PARAM_KEY_ISIN));
			
			boolean denomUs = !(spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO) || spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT));

			SecAdditionalDef addDef = SecuritiesUtil.getDefinedAddDef("", spin.getAsString(PARAM_KEY_ADD_DEF_CODE));

			SP oldSp = null;
			if (denomUs)
				oldSp = SecuritiesUtil.getDenomination_US(spin);
			else
				oldSp = SecuritiesUtil.getDenomination(spin);

			String denOid = "";
			for (int i = 0; i < oldSp.getSize(PARAM_KEY_LIST); i++) {
				if (spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT))
					spin.put(PARAM_KEY_ADD_DEF_CODE, oldSp.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_ADD_DEF_CODE));
				Denomination old = null;
				try {
					denOid = oldSp.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_OBJID);
					old = session.get(Denomination.class, denOid);
					if (null == old)
						throw new KSPException(ErrorConstants.H008_errorCode, "ISIN kodu,tertibi,tertib grubu ,küpür ,baş seri no ve bitiş seri no arasında sitemde kayıt olmalıdır.");

					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.PESSIMISTIC_WRITE).setTimeOut(SecuritiesConstants.LOCK_RETRY_COUNT * SecuritiesConstants.LOCK_RETRY_SLEEP).lock(old);
					
					EntityUtil.refreshEntity(old);

					// DEMATERIALIZATION alani N den Y' ye cekilmis ise islenmemesi gerekmektedir. Tekrar Denomination listesi alinmalidir. 
					// Yeni - BP40'tan bu servisin çağırılması stackOverFlow'a sebep olduğu için
					// (BP40' dan DEMATERIALIZATION_STAT alani Y olarak gelindigi icin paralel calismadan kaynaklanan bu senaryoya girmemesi gerekmektedir.)
					// çağıran servis BP40 ise "callServiceAgain" parametresinin true olmaması gerektiği anlaşıldı.
					String caller = spin.existsKey(PARAM_KEY_CALLER) ? spin.getAsString(PARAM_KEY_CALLER) : "";
					
					if (!SecuritiesConstants.DEMATERIALIZATION_STAT_NO.equals(old.getDematerializationStat()) && !"BP40".equals(caller))
						MkkLogger.log(MkkLevel.INFO, "denOid : " + denOid + "...DEMATERIALIZATION_STAT" + SecuritiesConstants.DEMATERIALIZATION_STAT_NO + " degil");
				}
				catch (HibernateException e) {
					MkkLogger.log(MkkLevel.INFO, "updateBalance;else:" + denOid + ";5;LOCK_EXCEPTION(" + ErrorConstants.X004_errorCode + ")");
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}

				BigDecimal givenfirstSNo = spin.get(PARAM_KEY_ILKSERINO).toBigDecimal();
				BigDecimal givenlastSNo = spin.get(PARAM_KEY_SONSERINO).toBigDecimal();
				BigDecimal adet = (givenlastSNo.subtract(givenfirstSNo).add(new BigDecimal(1)));
				
				if (givenfirstSNo.compareTo(givenlastSNo) > 0)
					throw new KSPException(ErrorConstants.F062_errorCode, "ilk seri numarası son seri numarasından büyük olamaz");
				else if (adet.compareTo((givenlastSNo.add(new BigDecimal(1))).subtract(givenfirstSNo)) != 0)
					throw new KSPException(ErrorConstants.F063_errorCode, "adet bilgisi son seri no ile ilk seri no arasındaki fark + 1 kadar olmalıdır.");

				Currency curr = null;
				curr = new CurrencyModel().findByCurrencyCode(spin.getAsString(PARAM_KEY_PARABIRIMI).trim());
				
				if (curr == null)
					throw new KSPException(ErrorConstants.TM352_errorCode, "Doviz kodu tanımlı değil", new String[] { spin.getAsString(PARAM_KEY_PARABIRIMI) });

				BigDecimal oldFSNo = old.getStartSerialno();
				BigDecimal oldLSNo = old.getEndSerialno();

				String senderMember = "";
				String messageOid = "";
				String msgFuncOid = "";
				String purpose = "";

				if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO)) {
					senderMember = spin.getAsString(PARAM_KEY_SENDER);
					messageOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
					msgFuncOid = spin.getAsString(PARAM_KEY_MSG_FUNCTION_OID);
				}
				else if (spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT)) {
					senderMember = spin.getAsString(PARAM_KEY_SENDER);
					messageOid = spin.getAsString(PARAM_KEY_MSG_ID_OID);
					msgFuncOid = spin.getAsString(PARAM_KEY_MSG_FUNC_OID);
				}
				else {
					messageOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
					purpose = spin.getAsString(PARAM_KEY_PURPOSE);
					msgFuncOid = spin.getAsString(PARAM_KEY_MSG_FUNCTION_OID);
					senderMember = spin.getAsString(PARAM_KEY_SENDER);
				}
				
				String dematerializationStat = "Y";
				if (purpose.equals(PARAM_KEY_ACCEPT_APPROVE_YTM_TRANSFER))
					dematerializationStat = "T";
				
				String oldDematerializationStat = "N";

				// HER İKİSİ DE EŞİTSE - OK
				if ((givenfirstSNo.compareTo(oldFSNo) == 0) && (givenlastSNo.compareTo(oldLSNo) == 0)) { // 3-9
					if (purpose.equals(PURPOSE_ACCEPT_BP12))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR);

					if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_IMHA);
					else if (!spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT))
						old.setDematerializationStat(dematerializationStat);

					old.setAmount((old.getEndSerialno().subtract(old.getStartSerialno()).add(new BigDecimal(1))));
					old.setPaymentBanStatDesc(old.getPaymentBanStatDesc());

					if (addDef == null)
						throw new KSPException(ErrorConstants.H014_errorCode, ADDITIONAL_IDENTIFICATION_CODE_MUST_BE_DEFINED, new String[] { spin.getAsString(PARAM_KEY_ADD_DEF_CODE) });
					
					if (spin.existsKey(PARAM_KEY_OPPOSE_ID_OID))
						old.setOpposeIdOid(spin.getAsString(PARAM_KEY_OPPOSE_ID_OID));
						
					old.setSecAdditionalDef(addDef.getObjid());
					
					if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO))
						old.setDestructionStat(spin.getAsString(PARAM_KEY_IMHADURUMU));
					
					EntityUtil.saveOrUpdateEntity(old);
					session.flush();

					if (purpose.equals(PURPOSE_ACCEPT_BP12))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR);
					
					if (purpose.equals(PARAM_KEY_ACCEPT_APPROVE_YTM_TRANSFER))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_YTM);

					if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_IMHA);
					
				}
				else if ((givenfirstSNo.compareTo(oldFSNo) > 0) && (givenlastSNo.compareTo(oldLSNo) < 0)) {// 5-7
					if (purpose.equals(PURPOSE_ACCEPT_BP12))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR);
					
					if (purpose.equals(PARAM_KEY_ACCEPT_APPROVE_YTM_TRANSFER))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_YTM);
					
					if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO) || spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);

					old.setEndSerialno(givenfirstSNo.subtract(new BigDecimal(1)));
					old.setAmount((old.getEndSerialno().subtract(old.getStartSerialno()).add(new BigDecimal(1))));
					old.setPaymentBanStatDesc(old.getPaymentBanStatDesc());
					old.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					EntityUtil.saveOrUpdateEntity(old);

					Denomination tmp1 = new Denomination();
					tmp1.setIsin(old.getIsin());
					tmp1.setSeries(old.getSeries());
					tmp1.setSeriesGroup(old.getSeriesGroup());
					tmp1.setKupur(old.getKupur());
					tmp1.setCancelStat(old.getCancelStat());
					
					if (!(spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO) || spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT)))
						tmp1.setDematerializationStat(oldDematerializationStat);
					else
						tmp1.setDematerializationStat(old.getDematerializationStat());

					tmp1.setDividentCouponno(old.getDividentCouponno());
					tmp1.setCmbRecStat(old.getCmbRecStat());
					tmp1.setNomineeBearer(old.getNomineeBearer());
					tmp1.setPaymentBanStat(old.getPaymentBanStat());
					tmp1.setPreemptiveCouponno(old.getPreemptiveCouponno());
					tmp1.setStartSerialno(givenlastSNo.add(new BigDecimal(1)));
					tmp1.setEndSerialno(oldLSNo);
					tmp1.setDestructionStat(old.getDestructionStat());
					tmp1.setSecAdditionalDef(old.getSecAdditionalDef());
					tmp1.setAmount((tmp1.getEndSerialno().subtract(tmp1.getStartSerialno()).add(new BigDecimal(1))));
					tmp1.setCurrCode(old.getCurrCode());
					tmp1.setPaymentBanStatDesc(old.getPaymentBanStatDesc());
					tmp1.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					
					EntityUtil.saveOrUpdateEntity(tmp1);
					session.flush();

					Denomination tmp2 = new Denomination();
					tmp2.setCancelStat(old.getCancelStat());
					tmp2.setDividentCouponno(old.getDividentCouponno());
					tmp2.setCmbRecStat(old.getCmbRecStat());
					tmp2.setPaymentBanStat(old.getPaymentBanStat());
					tmp2.setPreemptiveCouponno(old.getPreemptiveCouponno());
					tmp2.setPaymentBanStat(old.getPaymentBanStat());
					tmp2.setCurrCode(old.getCurrCode());
					tmp2.setIsin(old.getIsin());
					tmp2.setSeries(old.getSeries());
					tmp2.setSeriesGroup(old.getSeriesGroup());
					tmp2.setKupur(old.getKupur());
					
					if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO)) {
						tmp2.setDematerializationStat(old.getDematerializationStat());
						tmp2.setDestructionStat(spin.getAsString(PARAM_KEY_IMHADURUMU));
					}
					else if (spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT)) {
						tmp2.setDematerializationStat(old.getDematerializationStat());
						tmp2.setDestructionStat(old.getDestructionStat());
					}
					else {
						tmp2.setDematerializationStat(dematerializationStat);
						tmp2.setDestructionStat(old.getDestructionStat());
					}
					
					tmp2.setStartSerialno(givenfirstSNo);
					tmp2.setEndSerialno(givenlastSNo);
					tmp2.setNomineeBearer(old.getNomineeBearer());
					tmp2.setPaymentBanStatDesc(old.getPaymentBanStatDesc());
					tmp2.setAmount((tmp2.getEndSerialno().subtract(tmp2.getStartSerialno()).add(new BigDecimal(1))));
					
					if (addDef == null)
						throw new KSPException(ErrorConstants.H014_errorCode, ADDITIONAL_IDENTIFICATION_CODE_MUST_BE_DEFINED, new String[] { spin.getAsString(PARAM_KEY_ADD_DEF_CODE) });
					
					tmp2.setSecAdditionalDef(addDef.getObjid());
					tmp2.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					
					if (spin.existsKey(PARAM_KEY_OPPOSE_ID_OID))
						tmp2.setOpposeIdOid(spin.getAsString(PARAM_KEY_OPPOSE_ID_OID));
					
					EntityUtil.saveOrUpdateEntity(tmp2);
					session.flush();

					if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO)) {
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
						SecuritiesUtil.createDenLog(tmp1, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
						SecuritiesUtil.createDenLog(tmp2, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_IMHA);
					}
					else if (spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT)) {
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
						SecuritiesUtil.createDenLog(tmp1, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
						SecuritiesUtil.createDenLog(tmp2, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
					}
					
					if (purpose.equals(PURPOSE_ACCEPT_BP12)) {
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR);
						SecuritiesUtil.createDenLog(tmp1, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR);
						SecuritiesUtil.createDenLog(tmp2, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR);
					}
					
					if (purpose.equals(PARAM_KEY_ACCEPT_APPROVE_YTM_TRANSFER)) {
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_YTM);
						SecuritiesUtil.createDenLog(tmp1, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_YTM);
						SecuritiesUtil.createDenLog(tmp2, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_YTM);
					}
				}
				else if ((givenfirstSNo.compareTo(oldFSNo) == 0) && (givenlastSNo.compareTo(oldLSNo) < 0)) {// 3-5,3-3
					if (purpose.equals(PURPOSE_ACCEPT_BP12))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR);
						
					if (purpose.equals(PARAM_KEY_ACCEPT_APPROVE_YTM_TRANSFER))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_YTM);

					if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO) || spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);

					Denomination tmp1 = new Denomination();
					tmp1.setIsin(old.getIsin());
					tmp1.setSeries(old.getSeries());
					tmp1.setSeriesGroup(old.getSeriesGroup());
					tmp1.setKupur(old.getKupur());
					tmp1.setCancelStat(old.getCancelStat());
					
					if (!(spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO) || spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT)))
						tmp1.setDematerializationStat(oldDematerializationStat);
					else
						tmp1.setDematerializationStat(old.getDematerializationStat());

					tmp1.setDividentCouponno(old.getDividentCouponno());
					tmp1.setCmbRecStat(old.getCmbRecStat());
					tmp1.setNomineeBearer(old.getNomineeBearer());
					tmp1.setPaymentBanStat(old.getPaymentBanStat());
					tmp1.setPreemptiveCouponno(old.getPreemptiveCouponno());
					tmp1.setStartSerialno(givenlastSNo.add(new BigDecimal(1)));
					tmp1.setEndSerialno(oldLSNo);
					tmp1.setPaymentBanStat(old.getPaymentBanStat());
					tmp1.setCurrCode(old.getCurrCode());
					tmp1.setDestructionStat(old.getDestructionStat());
					tmp1.setSecAdditionalDef(old.getSecAdditionalDef());
					tmp1.setPaymentBanStatDesc(old.getPaymentBanStatDesc());
					tmp1.setAmount((tmp1.getEndSerialno().subtract(tmp1.getStartSerialno()).add(new BigDecimal(1))));
					tmp1.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					
					EntityUtil.saveOrUpdateEntity(tmp1);
					session.flush();

					old.setStartSerialno(oldFSNo);
					old.setEndSerialno(givenlastSNo);
					
					if (!(spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO) || spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT)))
						old.setDematerializationStat(dematerializationStat);
					else if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO))
						old.setDestructionStat(spin.getAsString(PARAM_KEY_IMHADURUMU));

					old.setPaymentBanStatDesc(old.getPaymentBanStatDesc());
					old.setAmount((old.getEndSerialno().subtract(old.getStartSerialno()).add(new BigDecimal(1))));
					
					if (addDef == null)
						throw new KSPException(ErrorConstants.H014_errorCode, ADDITIONAL_IDENTIFICATION_CODE_MUST_BE_DEFINED, new String[] { spin.getAsString(PARAM_KEY_ADD_DEF_CODE) });
					
					old.setSecAdditionalDef(addDef.getObjid());
					
					if (spin.existsKey(PARAM_KEY_OPPOSE_ID_OID))
						old.setOpposeIdOid(spin.getAsString(PARAM_KEY_OPPOSE_ID_OID));
					
					EntityUtil.saveOrUpdateEntity(old);
					session.flush();

					if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO)) {
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_IMHA);
						SecuritiesUtil.createDenLog(tmp1, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
					}
					
					if (spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT)) {
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
						SecuritiesUtil.createDenLog(tmp1, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
					}
					
					if (purpose.equals(PURPOSE_ACCEPT_BP12)) {
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR);
						SecuritiesUtil.createDenLog(tmp1, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR);
					}
					
					if (purpose.equals(PARAM_KEY_ACCEPT_APPROVE_YTM_TRANSFER)) {
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_YTM);
						SecuritiesUtil.createDenLog(tmp1, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_YTM);
					}
				}
				else if ((givenfirstSNo.compareTo(oldFSNo) > 0) && (givenlastSNo.compareTo(oldLSNo) == 0)) {// 5-9,9-9
					if (purpose.equals(PURPOSE_ACCEPT_BP12))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR);
					
					if (purpose.equals(PARAM_KEY_ACCEPT_APPROVE_YTM_TRANSFER))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_YTM);
					
					if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO) || spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);

					old.setEndSerialno(givenfirstSNo.subtract(new BigDecimal(1)));
					old.setAmount((old.getEndSerialno().subtract(old.getStartSerialno()).add(new BigDecimal(1))));
					old.setPaymentBanStatDesc(old.getPaymentBanStatDesc());
					
					EntityUtil.saveOrUpdateEntity(old);
					session.flush();

					Denomination tmp2 = new Denomination();
					tmp2.setCancelStat(old.getCancelStat());
					tmp2.setDividentCouponno(old.getDividentCouponno());
					tmp2.setCmbRecStat(old.getCmbRecStat());
					tmp2.setPaymentBanStat(old.getPaymentBanStat());
					tmp2.setPreemptiveCouponno(old.getPreemptiveCouponno());
					tmp2.setCurrCode(old.getCurrCode());
					tmp2.setIsin(old.getIsin());
					tmp2.setSeries(old.getSeries());
					tmp2.setSeriesGroup(old.getSeriesGroup());
					tmp2.setKupur(old.getKupur());
					
					if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO)) {
						tmp2.setDematerializationStat(old.getDematerializationStat());
						tmp2.setDestructionStat(spin.getAsString(PARAM_KEY_IMHADURUMU));
					}
					else if (spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT)) {
						tmp2.setDematerializationStat(old.getDematerializationStat());
						tmp2.setDestructionStat(old.getDestructionStat());
					}
					else {
						tmp2.setDematerializationStat(dematerializationStat);
						tmp2.setDestructionStat(old.getDestructionStat());
					}

					tmp2.setStartSerialno(givenfirstSNo);
					tmp2.setEndSerialno(givenlastSNo);
					tmp2.setNomineeBearer(old.getNomineeBearer());
					tmp2.setPaymentBanStatDesc(old.getPaymentBanStatDesc());
					tmp2.setAmount((tmp2.getEndSerialno().subtract(tmp2.getStartSerialno()).add(new BigDecimal(1))));
					
					if (addDef == null)
						throw new KSPException(ErrorConstants.H014_errorCode, ADDITIONAL_IDENTIFICATION_CODE_MUST_BE_DEFINED, new String[] { spin.getAsString(PARAM_KEY_ADD_DEF_CODE) });
						
					tmp2.setSecAdditionalDef(addDef.getObjid());
					tmp2.setRecordStatus(KSPConstants.STATUS_ACTIVE);

					if (spin.existsKey(PARAM_KEY_OPPOSE_ID_OID))
						tmp2.setOpposeIdOid(spin.getAsString(PARAM_KEY_OPPOSE_ID_OID));
					
					EntityUtil.saveOrUpdateEntity(tmp2);
					session.flush();

					if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO)) {
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
						SecuritiesUtil.createDenLog(tmp2, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_IMHA);
					}
					else if (spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT)) {
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
						SecuritiesUtil.createDenLog(tmp2, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
					}
					
					if (purpose.equals(PURPOSE_ACCEPT_BP12)) {
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR);
						SecuritiesUtil.createDenLog(tmp2, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR);
					}
					
					if (purpose.equals(PARAM_KEY_ACCEPT_APPROVE_YTM_TRANSFER)) {
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_YTM);
						SecuritiesUtil.createDenLog(tmp2, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_YTM);
					}
				}
				else if ((givenfirstSNo.compareTo(oldFSNo) < 0) && (givenlastSNo.compareTo(oldLSNo) < 0)) { // 1-3,1-5
					if (purpose.equals(PURPOSE_ACCEPT_BP12))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid,SecuritiesConstants.LOG_PURPOSE_KUPUR);
						
					if (purpose.equals(PARAM_KEY_ACCEPT_APPROVE_YTM_TRANSFER))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid,SecuritiesConstants.LOG_PURPOSE_KUPUR_YTM);

					if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO) || spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
					
					Denomination tmp1 = new Denomination();
					tmp1.setCancelStat(old.getCancelStat());
					tmp1.setDividentCouponno(old.getDividentCouponno());
					tmp1.setCmbRecStat(old.getCmbRecStat());
					tmp1.setPaymentBanStat(old.getPaymentBanStat());
					tmp1.setPreemptiveCouponno(old.getPreemptiveCouponno());
					tmp1.setPaymentBanStat(old.getPaymentBanStat());
					tmp1.setCurrCode(old.getCurrCode());
					tmp1.setDestructionStat(old.getDestructionStat());
					tmp1.setIsin(old.getIsin());
					tmp1.setSeries(old.getSeries());
					tmp1.setSeriesGroup(old.getSeriesGroup());
					tmp1.setKupur(old.getKupur());
					tmp1.setStartSerialno(givenlastSNo.add(new BigDecimal(1)));
					tmp1.setEndSerialno(oldLSNo);
					
					if (!(spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO) || spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT)))
						tmp1.setDematerializationStat(oldDematerializationStat);
					else
						tmp1.setDematerializationStat(old.getDematerializationStat());

					tmp1.setNomineeBearer(old.getNomineeBearer());
					tmp1.setPaymentBanStatDesc(old.getPaymentBanStatDesc());
					tmp1.setAmount((tmp1.getEndSerialno().subtract(tmp1.getStartSerialno()).add(new BigDecimal(1))));
					
					if (addDef == null)
						throw new KSPException(ErrorConstants.H014_errorCode, ADDITIONAL_IDENTIFICATION_CODE_MUST_BE_DEFINED, new String[] { spin.getAsString(PARAM_KEY_ADD_DEF_CODE) });
					
					tmp1.setSecAdditionalDef(addDef.getObjid());
					tmp1.setRecordStatus(KSPConstants.STATUS_ACTIVE);

					if (spin.existsKey(PARAM_KEY_OPPOSE_ID_OID))
						tmp1.setOpposeIdOid(spin.getAsString(PARAM_KEY_OPPOSE_ID_OID));
					
					EntityUtil.saveOrUpdateEntity(tmp1);
					session.flush();

					old.setStartSerialno(oldFSNo);
					old.setEndSerialno(givenlastSNo);
					
					if (!(spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO) || spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT)))
						old.setDematerializationStat(dematerializationStat);
					else if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO))
						old.setDestructionStat(spin.getAsString(PARAM_KEY_IMHADURUMU));
					
					old.setNomineeBearer(old.getNomineeBearer());
					old.setPaymentBanStatDesc(old.getPaymentBanStatDesc());
					old.setAmount((old.getEndSerialno().subtract(old.getStartSerialno()).add(new BigDecimal(1))));
					
					EntityUtil.saveOrUpdateEntity(old);

					if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO)) {
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_IMHA);
						SecuritiesUtil.createDenLog(tmp1, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
					}
					if (spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT)) {
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
						SecuritiesUtil.createDenLog(tmp1, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
					}

					if (purpose.equals(PURPOSE_ACCEPT_BP12)) {
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR);
						SecuritiesUtil.createDenLog(tmp1, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR);
					}
					
					if (purpose.equals(PARAM_KEY_ACCEPT_APPROVE_YTM_TRANSFER)) {
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_YTM);
						SecuritiesUtil.createDenLog(tmp1, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_YTM);
					}
				}
				else if ((givenfirstSNo.compareTo(oldFSNo) < 0) && (givenlastSNo.compareTo(oldLSNo) == 0)) { // 1-9
					if (purpose.equals(PURPOSE_ACCEPT_BP12))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR);
					
					if (purpose.equals(PARAM_KEY_ACCEPT_APPROVE_YTM_TRANSFER))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_YTM);
					
					if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_IMHA);

					if (!(spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO) || spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT)))
						old.setDematerializationStat(dematerializationStat);
					else if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO))
						old.setDestructionStat(spin.getAsString(PARAM_KEY_IMHADURUMU));
					
					old.setAmount((old.getEndSerialno().subtract(old.getStartSerialno()).add(new BigDecimal(1))));
					old.setPaymentBanStatDesc(old.getPaymentBanStatDesc());
					
					if (addDef == null)
						throw new KSPException(ErrorConstants.H014_errorCode, ADDITIONAL_IDENTIFICATION_CODE_MUST_BE_DEFINED, new String[] { spin.getAsString(PARAM_KEY_ADD_DEF_CODE) });
					
					old.setSecAdditionalDef(addDef.getObjid());
					
					if (spin.existsKey(PARAM_KEY_OPPOSE_ID_OID))
						old.setOpposeIdOid(spin.getAsString(PARAM_KEY_OPPOSE_ID_OID));
					
					EntityUtil.saveOrUpdateEntity(old);
					session.flush();

					if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_IMHA);

					if (purpose.equals(PURPOSE_ACCEPT_BP12))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR);
					
					if (purpose.equals(PARAM_KEY_ACCEPT_APPROVE_YTM_TRANSFER))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_YTM);
				}
				else if ((givenfirstSNo.compareTo(oldFSNo) < 0) && (givenlastSNo.compareTo(oldLSNo) > 0)) { // 1-11
					if (purpose.equals(PURPOSE_ACCEPT_BP12))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR);
						
					if (purpose.equals(PARAM_KEY_ACCEPT_APPROVE_YTM_TRANSFER))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_YTM);

					if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_IMHA);

					if (!(spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO) || spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT)))
						old.setDematerializationStat(dematerializationStat);
					else if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO))
						old.setDestructionStat(spin.getAsString(PARAM_KEY_IMHADURUMU));
					
					old.setAmount((old.getEndSerialno().subtract(old.getStartSerialno()).add(new BigDecimal(1))));
					old.setPaymentBanStatDesc(old.getPaymentBanStatDesc());
					
					if (addDef == null)
						throw new KSPException(ErrorConstants.H014_errorCode, ADDITIONAL_IDENTIFICATION_CODE_MUST_BE_DEFINED, new String[] { spin.getAsString(PARAM_KEY_ADD_DEF_CODE) });
					
					old.setSecAdditionalDef(addDef.getObjid());
					
					if (spin.existsKey(PARAM_KEY_OPPOSE_ID_OID))
						old.setOpposeIdOid(spin.getAsString(PARAM_KEY_OPPOSE_ID_OID));
					
					EntityUtil.saveOrUpdateEntity(old);
					session.flush();

					if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_IMHA);
					else if (spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);

					if (purpose.equals(PURPOSE_ACCEPT_BP12))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR);
					
					if (purpose.equals(PARAM_KEY_ACCEPT_APPROVE_YTM_TRANSFER))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_YTM);
						
				}
				else if ((givenfirstSNo.compareTo(oldFSNo) > 0) && (givenlastSNo.compareTo(oldLSNo) > 0) && (givenfirstSNo.compareTo(oldLSNo) <= 0)) { // 5-11,9-11

					if (purpose.equals(PURPOSE_ACCEPT_BP12))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR);
					
					if (purpose.equals(PARAM_KEY_ACCEPT_APPROVE_YTM_TRANSFER))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_YTM);

					if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO) || spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);

					Denomination tmp1 = new Denomination();
					tmp1.setIsin(old.getIsin());
					tmp1.setSeries(old.getSeries());
					tmp1.setSeriesGroup(old.getSeriesGroup());
					tmp1.setKupur(old.getKupur());
					tmp1.setCancelStat(old.getCancelStat());
					
					if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO)) {
						tmp1.setDematerializationStat(old.getDematerializationStat());
						tmp1.setDestructionStat(spin.getAsString(PARAM_KEY_IMHADURUMU));
					}
					else if (spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT)) {
						tmp1.setDematerializationStat(old.getDematerializationStat());
						tmp1.setDestructionStat(old.getDestructionStat());
					}
					else {
						tmp1.setDematerializationStat(dematerializationStat);
						tmp1.setDestructionStat(old.getDestructionStat());
					}

					tmp1.setDividentCouponno(old.getDividentCouponno());
					tmp1.setCmbRecStat(old.getCmbRecStat());
					tmp1.setNomineeBearer(old.getNomineeBearer());
					tmp1.setPaymentBanStat(old.getPaymentBanStat());
					tmp1.setPreemptiveCouponno(old.getPreemptiveCouponno());
					tmp1.setStartSerialno(givenfirstSNo);
					tmp1.setEndSerialno(oldLSNo);
					tmp1.setPaymentBanStat(old.getPaymentBanStat());
					tmp1.setCurrCode(old.getCurrCode());
					tmp1.setSecAdditionalDef(old.getSecAdditionalDef());
					tmp1.setPaymentBanStatDesc(old.getPaymentBanStatDesc());
					tmp1.setAmount((tmp1.getEndSerialno().subtract(tmp1.getStartSerialno()).add(new BigDecimal(1))));
					tmp1.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					
					EntityUtil.saveOrUpdateEntity(tmp1);
					session.flush();

					old.setStartSerialno(oldFSNo);
					old.setEndSerialno(givenfirstSNo.subtract(new BigDecimal(1)));
					old.setPaymentBanStatDesc(old.getPaymentBanStatDesc());
					old.setAmount((old.getEndSerialno().subtract(old.getStartSerialno()).add(new BigDecimal(1))));
					
					if (addDef == null)
						throw new KSPException(ErrorConstants.H014_errorCode, ADDITIONAL_IDENTIFICATION_CODE_MUST_BE_DEFINED, new String[] { spin.getAsString(PARAM_KEY_ADD_DEF_CODE) });
					
					old.setSecAdditionalDef(addDef.getObjid());
					
					if (spin.existsKey(PARAM_KEY_OPPOSE_ID_OID))
						old.setOpposeIdOid(spin.getAsString(PARAM_KEY_OPPOSE_ID_OID));
					
					EntityUtil.saveOrUpdateEntity(old);
					session.flush();

					if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO)) {
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
						SecuritiesUtil.createDenLog(tmp1, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_IMHA);
					}
					else if (spin.existsKey(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT)) {
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
						SecuritiesUtil.createDenLog(tmp1, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
					}
					
					if (purpose.equals(PURPOSE_ACCEPT_BP12)) {
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR);
						SecuritiesUtil.createDenLog(tmp1, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR);
					}
					
					if (purpose.equals(PARAM_KEY_ACCEPT_APPROVE_YTM_TRANSFER)) {
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_YTM);
						SecuritiesUtil.createDenLog(tmp1, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_YTM);
					}
				}
				else if ((givenfirstSNo.compareTo(oldFSNo) == 0) && (givenlastSNo.compareTo(oldLSNo) > 0) && (givenfirstSNo.compareTo(oldLSNo) <= 0)) { // 3-11
					
					if (purpose.equals(PURPOSE_ACCEPT_BP12))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR);
						
					if (purpose.equals(PARAM_KEY_ACCEPT_APPROVE_YTM_TRANSFER))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_YTM); 

					if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_IMHA);

					if (!spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO))
						old.setDematerializationStat(dematerializationStat);
					else
						old.setDestructionStat(spin.getAsString(PARAM_KEY_IMHADURUMU));

					old.setStartSerialno(oldFSNo);
					old.setEndSerialno(oldLSNo);
					old.setPaymentBanStatDesc(old.getPaymentBanStatDesc());
					old.setAmount((old.getEndSerialno().subtract(old.getStartSerialno()).add(new BigDecimal(1))));
					
					if (addDef == null)
						throw new KSPException(ErrorConstants.H014_errorCode, ADDITIONAL_IDENTIFICATION_CODE_MUST_BE_DEFINED, new String[] { spin.getAsString(PARAM_KEY_ADD_DEF_CODE) });
					
					old.setSecAdditionalDef(addDef.getObjid());
					
					if (spin.existsKey(PARAM_KEY_OPPOSE_ID_OID))
						old.setOpposeIdOid(spin.getAsString(PARAM_KEY_OPPOSE_ID_OID));
					
					old.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					EntityUtil.saveOrUpdateEntity(old);
					session.flush();

					if (spin.existsKey(PARAM_KEY_DENO_DESTRUCT_INFO))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_IMHA);

					if (purpose.equals(PURPOSE_ACCEPT_BP12)) 
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR);
					
					if (purpose.equals(PARAM_KEY_ACCEPT_APPROVE_YTM_TRANSFER))
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid, messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_YTM);
				}
				
			}
			
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>UPDATE_DENOMINATION_DEMATERIALIZATION_STAT <br>
	 * <b>Amac: </b>Küpür bilgileri güncelleme <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>ISIN, START_SERIAL_NO, END_SERIAL_NO, SERIES, SERIES_GROUP, KUPUR, CURRCODE, DEMATERIALIZATION_STAT, OP_STAT, STATUS_CODE, SENDER_MEMBER, MESSAGE_OID ve MSG_FUNCTION_OID <br>
	 * <b>Output:</b>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.UPDATE_DENOMINATION_DEMATERIALIZATION_STAT)
	public SP updateDenominationDematerializationStat(SP spin) throws KSPException {
		SP spout = new SP();

		try {
			Session session = HibernateUtil.getSession();
			String msgIdOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
			String msgFuncOid = spin.getAsString(PARAM_KEY_MSG_FUNCTION_OID);
			String senderMbr = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
			String isin = spin.get(PARAM_KEY_ISIN).toString();
			String startSerialNo = spin.get(PARAM_KEY_START_SERIAL_NO).toString();
			String endSerialNo = spin.get(PARAM_KEY_END_SERIAL_NO).toString();
			String series = spin.get(PARAM_KEY_SERIES).toString();
			String kupur = spin.get(PARAM_KEY_KUPUR).toString();
			String paraBirimi = spin.get("CURRCODE").toString();
			String demStat = spin.getAsString(PARAM_KEY_DEMATERIALIZATION_STAT);
			String opStat = spin.getAsString(PARAM_KEY_OP_STAT);
			String addDefCode = spin.getAsString(PARAM_KEY_ADD_DEF_CODE);
			
			String seriesGroup = " ";
			if (spin.existsAndNotBlank(PARAM_KEY_SERIES_GROUP))
				seriesGroup = spin.getAsString(PARAM_KEY_SERIES_GROUP);
			
			SP updateDeno = new SP();
			updateDeno.put(PARAM_KEY_UPDATE_DENO_DEMATERIALIZATION_STAT, "TRUE");
			updateDeno.put(PARAM_KEY_ISIN, isin);
			updateDeno.put(PARAM_KEY_ILKSERINO, startSerialNo);
			updateDeno.put(PARAM_KEY_SONSERINO, endSerialNo);
			updateDeno.put(PARAM_KEY_SERIES, series);
			updateDeno.put(PARAM_KEY_SERIES_GROUP, seriesGroup);
			updateDeno.put(PARAM_KEY_KUPUR, kupur);
			updateDeno.put(PARAM_KEY_PARABIRIMI, paraBirimi);
			updateDeno.put(PARAM_KEY_MSG_ID_OID, msgIdOid);
			updateDeno.put(PARAM_KEY_MSG_FUNC_OID, msgFuncOid);
			updateDeno.put(PARAM_KEY_SENDER, senderMbr);
			updateDeno.put(PARAM_KEY_ADD_DEF_CODE, addDefCode);
			
			if (spin.existsKey(PARAM_KEY_CALLER))
				updateDeno.put(PARAM_KEY_CALLER, spin.getAsString(PARAM_KEY_CALLER));
			
			updateDenomination_US(updateDeno);
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select dem                                                                        ");
			queryBuilder.append("    from Denomination as dem, Currency as cur, Isin as isin                         ");
			queryBuilder.append("   where dem.isin = isin.objid                                                      ");
			queryBuilder.append("     and isin.isin = :isin                                                          ");
			queryBuilder.append("     and ((dem.startSerialno <=:startSerialno and dem.endSerialno >=:startSerialno) ");
			queryBuilder.append("      or (dem.startSerialno <=:endSerialno    and dem.endSerialno >=:endSerialno)   ");
			queryBuilder.append("      or (dem.startSerialno >=:startSerialno  and dem.endSerialno <=:endSerialno)   ");
			queryBuilder.append("      or (dem.startSerialno <=:startSerialno  and dem.endSerialno >=:endSerialno))  ");
			queryBuilder.append("     and dem.series=:series                                                         ");

			if (!seriesGroup.equals(" "))
				queryBuilder.append(" and dem.seriesGroup=:seriesGroup                                               ");

			queryBuilder.append("     and dem.kupur=:kupur                                                           ");
			queryBuilder.append("     and cur.currencyCode=:currCode                                                 ");
			queryBuilder.append("     and dem.currCode=cur.objid                                                     ");

			Query<Denomination> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ISIN, isin);
			query.setParameter(QUERY_PARAM_START_SERIAL_NO, new BigDecimal(startSerialNo));
			query.setParameter(QUERY_PARAM_END_SERIAL_NO, new BigDecimal(endSerialNo));
			query.setParameter(QUERY_PARAM_SERIES, series);
			
			if (!seriesGroup.equals(" "))
				query.setParameter(QUERY_PARAM_SERIES_GROUP, seriesGroup);
			
			query.setParameter(QUERY_PARAM_KUPUR, new BigDecimal(kupur));
			query.setParameter(QUERY_PARAM_CURR_CODE, paraBirimi);
			
			List<Denomination> denominationList = query.list();
			
			for (int i = 0; i < denominationList.size(); i++) {
				Denomination dem = denominationList.get(i);
				
				SecuritiesUtil.createDenLog(dem, KSPConstants.PASSIVE, senderMbr, msgFuncOid, msgIdOid, opStat);
				
				EntityUtil.lockObjectWithNoWaitByServiceCall(dem);

				dem.setDematerializationStat(demStat);
				EntityUtil.saveOrUpdateEntity(dem);
				
				session.flush();

				SecuritiesUtil.createDenLog(dem, KSPConstants.ACTIVE, senderMbr, msgFuncOid, msgIdOid, opStat);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * <b>Servis adi: </b>UPDATE_DENOMINATION_DEMATERIALIZATIONSTAT_US <br>
	 * <b>Amac: </b>Küpür bilgileri güncelleme <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>ISIN, ADD_DEF_CODE, START_SERIAL_NO, END_SERIAL_NO, SERIES, SERIES_GROUP, KUPUR, NOMINEE_BEARER, DIVIDENT_COUPON_NO, PREEMPTIVE_COUPON_NO, CURRCODE, DEMATERIALIZATION_STAT <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>SONUC
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.UPDATE_DENOMINATION_DEMATERIALIZATIONSTAT_US)
	public SP updateDenominationDematerializationStat_US(SP spin) throws KSPException {
		SP spout = new SP();

		try {
			Session session = HibernateUtil.getSession();

			String isin = spin.get(PARAM_KEY_ISIN).toString();
			String addDefCode = spin.get(PARAM_KEY_ADD_DEF_CODE).toString();
			String startSerialNo = spin.get(PARAM_KEY_START_SERIAL_NO).toString();
			String endSerialNo = spin.get(PARAM_KEY_END_SERIAL_NO).toString();
			String series = spin.get(PARAM_KEY_SERIES).toString();
			String seriesGroup = spin.get(PARAM_KEY_SERIES_GROUP).toString();
			String kupur = spin.get(PARAM_KEY_KUPUR).toString();
			String nomineeBearer = spin.get(PARAM_KEY_NOMINEE_BEARER).toString();
			String dividentKuponNo = "";
			String preemptiveKuponNo = "";
			
			if (!spin.existsKey(PARAM_KEY_SKIP_DIVIDENT_PREEMPTIVE) && !spin.getAsString(PARAM_KEY_SKIP_DIVIDENT_PREEMPTIVE).equals("1")) {
				dividentKuponNo = spin.get(PARAM_KEY_DIVIDENT_COUPON_NO).toString();
				preemptiveKuponNo = spin.get(PARAM_KEY_PREEMPTIVE_COUPON_NO).toString();
			}
			String paraBirimi = spin.get("CURRCODE").toString();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select dem                                                                         ");
			queryBuilder.append("    from Denomination as dem, Currency as cur, Isin as isin, SecAdditionalDef as sad ");
			queryBuilder.append("   where dem.isin =isin.objid                                                        ");
			queryBuilder.append("     and isin.isin=:isin                                                             ");
			queryBuilder.append("     and dem.secAdditionalDef=sad.objid                                              ");
			queryBuilder.append("     and sad.addDefCode=:addDefCode                                                  ");
			queryBuilder.append("     and dem.startSerialno >= :startSerialno                                         ");
			queryBuilder.append("     and dem.endSerialno <= :endSerialno                                             ");

			if (!series.equals("") && !seriesGroup.equals("")) {
				queryBuilder.append(" and dem.series=:series                                                          ");
				queryBuilder.append(" and dem.seriesGroup=:seriesGroup                                                ");
			}
			else if (!series.equals("") && seriesGroup.equals("")) {
				queryBuilder.append(" and dem.series=:series                                                          ");
				queryBuilder.append(" and dem.seriesGroup is null                                                     ");
			}
			else if (series.equals("") && !seriesGroup.equals("")) {
				queryBuilder.append(" and dem.seriesis null                                                           ");
				queryBuilder.append(" and dem.seriesGroup=:seriesGroup                                                ");
			}
			else if (series.equals("") && seriesGroup.equals("")) {
				queryBuilder.append(" and dem.seriesis null                                                           ");
				queryBuilder.append(" and dem.seriesGroup is null                                                     ");
			}

			queryBuilder.append("     and dem.kupur=:kupur                                                            ");
			queryBuilder.append("     and dem.nomineeBearer=:nomineeBearer                                            ");
			
			if (!spin.existsKey(PARAM_KEY_SKIP_DIVIDENT_PREEMPTIVE) && !spin.getAsString(PARAM_KEY_SKIP_DIVIDENT_PREEMPTIVE).equals("1")) {
				queryBuilder.append(" and dem.dividentCouponno=:dividentCouponno                                      ");
				queryBuilder.append(" and dem.preemptiveCouponno=:preemptiveCouponno                               ");
			}
			
			queryBuilder.append("     and cur.currencyCode=:currCode                                                  ");
			queryBuilder.append("     and dem.currCode=cur.objid                                                      ");
			queryBuilder.append("     and dem.dematerializationStat = 'Y'                                             ");

			Query<Denomination> query = session.createQuery(queryBuilder.toString());

			query.setParameter(QUERY_PARAM_ISIN, isin);
			query.setParameter(QUERY_PARAM_ADD_DEF_CODE, addDefCode);
			query.setParameter(QUERY_PARAM_START_SERIAL_NO, new BigDecimal(startSerialNo));
			query.setParameter(QUERY_PARAM_END_SERIAL_NO, new BigDecimal(endSerialNo));
			
			if (!series.equals(""))
				query.setParameter(QUERY_PARAM_SERIES, series);
			
			if (!seriesGroup.equals(""))
				query.setParameter(QUERY_PARAM_SERIES_GROUP, seriesGroup);
			
			query.setParameter(QUERY_PARAM_KUPUR, new BigDecimal(kupur));
			query.setParameter(QUERY_PARAM_NOMINEE_BEARER, nomineeBearer);
			
			if (!spin.existsKey(PARAM_KEY_SKIP_DIVIDENT_PREEMPTIVE) && !spin.getAsString(PARAM_KEY_SKIP_DIVIDENT_PREEMPTIVE).equals("1")) {
				query.setParameter(QUERY_PARAM_DIVIDENT_COUPON_NO, dividentKuponNo);
				query.setParameter(QUERY_PARAM_PREEMTIVE_COUPON_NO, preemptiveKuponNo);
			}
			
			query.setParameter(QUERY_PARAM_CURR_CODE, paraBirimi);
			
			List<Denomination> denominationList = query.list();
			
			int recordCount = 0;
			if(!denominationList.isEmpty()) {
				for (Denomination denomination : denominationList) {
					EntityUtil.lockObjectWithNoWaitByServiceCall(denomination);

					denomination.setDematerializationStat(spin.getAsString(PARAM_KEY_DEMATERIALIZATION_STAT));
					EntityUtil.saveOrUpdateEntity(denomination);
					session.flush();
					
					recordCount++;
				}
			}
			
			if (recordCount == 0)
				spout.put(PARAM_KEY_SONUC, "HATA");
			else
				spout.put(PARAM_KEY_SONUC, "TAMAM");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * SECURITIES_UPDATE_SEC_ADD_DEF_BY_NH
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_UPDATE_SEC_ADD_DEF_BY_NH)
	public SP updateSecAddDefByNH(SP spin) throws KSPException {
		SP spout = new SP();

		try {
			Session session = HibernateUtil.getSession();
			
			String addDefCode = spin.getAsString(PARAM_KEY_ADD_DEF_CODE);
			String kiymetNevi = spin.getAsString(PARAM_KEY_KIYMET_NEVI);

			SP oldSad = new SP();
			oldSad.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
			oldSad.put(PARAM_KEY_ADD_DEF_CODE, addDefCode);
			oldSad = ServiceExecuter.execute(oldSad);
			
			if (oldSad.existsKey(PARAM_KEY_ADD_DEF_OID)) {
				String oldAddDefOid = oldSad.getAsString(PARAM_KEY_ADD_DEF_OID);

				String newAddDefCode = "";
				
				if (addDefCode.length() > 2)
					newAddDefCode = addDefCode.substring(0, 1) + kiymetNevi + addDefCode.substring(2);
				else if (addDefCode.length() == 1)
					newAddDefCode = addDefCode + kiymetNevi;
				else
					newAddDefCode = addDefCode.substring(0, 1) + kiymetNevi;
				
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
				temp.put(PARAM_KEY_ADD_DEF_CODE, newAddDefCode);
				temp = ServiceExecuter.execute(temp);
				
				if (temp.existsKey(PARAM_KEY_ADD_DEF_OID))
					spout.put(PARAM_KEY_ADD_DEF_CODE_OID, temp.getAsString(PARAM_KEY_ADD_DEF_OID));
				else {
					SecAdditionalDef sad = session.get(SecAdditionalDef.class, oldAddDefOid);

					// Açıklama alanının oluşturulması
					SP descSP = new SP();
					descSP.setServiceName(MksServiceEnum.SECURITIES_CREATE_ADDDEF_DESCRIPTION);
					descSP.put(PARAM_KEY_EKTANIMKODU, newAddDefCode);
					descSP.put(PARAM_KEY_HALKAACIKLIKDURUMU, sad.getOpenCloseFlag());
					descSP.put(PARAM_KEY_BAGLAM, sad.getContext());
					descSP.put(PARAM_KEY_NAMA_HAMILINE, sad.getBearNominee());
					descSP = ServiceExecuter.execute(descSP);

					SecAdditionalDef newSad = new SecAdditionalDef();
					newSad.setAddDefCode(newAddDefCode);
					newSad.setAddDefDesc(descSP.getAsString(PARAM_KEY_ADDDEF_DESC));
					newSad.setBanRefNo(sad.getBanRefNo());
					newSad.setBanStat(sad.getBanStat());
					newSad.setBearNominee(kiymetNevi);
					newSad.setContext(sad.getContext());
					newSad.setOpenCloseFlag(sad.getOpenCloseFlag());
					newSad.setPaymentBan(sad.getPaymentBan());
					newSad.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					
					session.save(newSad);
					session.flush();
					spout.put(PARAM_KEY_ADD_DEF_CODE_OID, newSad.getObjid());
					
					CacheHelper.putDBObject(SecAdditionalDef.class.getName(), newSad, newSad.getObjid());
					
					HibernateUtil.evict(newSad);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * SECURITIES_UPDATE_SEC_NOM_BEARER_STATE
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_UPDATE_SEC_NOM_BEARER_STATE)
	public SP updateSecNomBearerState(SP spin) throws KSPException {
		SP spout = new SP();
		
		try {
			Session session = HibernateUtil.getSession();
			SecNomBearerState snbs = session.get(SecNomBearerState.class, spin.getAsString("SEC_NOM_BEARER_STATE_OID"));
			snbs.setOpStat(SecuritiesConstants.NEVI_OP_STAT_PASIVE);
			snbs.setDateUpdated(new MKKDateTime().getDateTime());
			
			session.update(snbs);
			session.flush();
			
			snbs = new SecNomBearerState();
			snbs.setIsinMicOid(spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
			snbs.setNomBearer(spin.getAsString(PARAM_KEY_NOM_BEARER));
			snbs.setOpStat(spin.getAsString(PARAM_KEY_OP_STAT));
			
			if (spin.existsAndNotBlank(PARAM_KEY_MIX_DATE))
				snbs.setMixDate(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_MIX_DATE)));
			
			if (spin.existsAndNotBlank("TRANSFORM_REF_NO"))
				snbs.setTransformRefNo(new BigDecimal(spin.getAsString("TRANSFORM_REF_NO")));
			
			session.save(snbs);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_UPDATE_ISIN_CAPITAL <br>
	 * <b>Amac: </b>Kıymet sermaye bilgisini güncelleyen servistir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>ISIN, CAPITAL <br>
	 * <b>Output:</b>- CAPITAL
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_UPDATE_ISIN_CAPITAL)
	public static void updateIsinCapital(SP spin) throws KSPException {
		Session session = null;
		BigDecimal oldCapital = BigDecimal.valueOf(0);
		BigDecimal newCapital = BigDecimal.valueOf(0);
		try {
			if (spin.existsKey(PARAM_KEY_ISIN) && spin.existsKey(PARAM_KEY_CAPITAL)) {
				session = HibernateUtil.getSession();
				Isin isinObj = SecuritiesUtil._getIsin(spin.getAsString(PARAM_KEY_ISIN), "");
				
				EntityUtil.lockObjectWithNoWait(isinObj);
				
				if (isinObj != null) {
					oldCapital = isinObj.getCapital();
					isinObj.setCapital(spin.get(PARAM_KEY_CAPITAL).toBigDecimal());
					session.update(isinObj);
					session.flush();
					
					newCapital = isinObj.getCapital();
					SP isinsMic = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC).put(PARAM_KEY_ISIN, isinObj.getIsin()));
					SP tempSP = new SP();
					
					String isinMicOid 		= isinsMic.getAsStringNotFound(PARAM_KEY_ISIN_MIC, 0, PARAM_KEY_ISIN_MIC_OID);
					String isinMicOidFromSP = spin.getAsStringNotFound(PARAM_KEY_ISIN_MIC_OID);
					
					tempSP.put(PARAM_KEY_ISIN_MIC_OID, StringUtils.isNotEmpty(isinMicOid) ? isinMicOid : isinMicOidFromSP);
					tempSP.put(PARAM_KEY_MSG_ID_OID, spin.getAsString(PARAM_KEY_MSG_ID_OID));
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_CAPITAL);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldCapital != null ? oldCapital.toString() : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newCapital.toString());
					tempSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
					ServiceExecuter.execute(tempSP);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}

	/**
	 * <b>Servis adi: </b>SECURITIES_VALIDATE_ISIN_MIC <br>
	 * <b>Amac: </b>Isın Mic kontolü yapılır. <br>
	 * <b>Spect: </b>Ortak İşlemler->Isin Mic Geçerlilik Kontrolü <br>
	 * <b>Input: </b>(ISIN, MIC, USER_TYPE, MSG_TYPE, MSG_FUNCTION) veya (ISIN_MIC_OID, USER_TYPE, MSG_TYPE, MSG_FUNCTION) <br>
	 * <b>Output:</b>ISIN_MIC_OID
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC)
	public static SP validateIsinMic(SP spin) throws KSPException {
		SP spout = new SP();

		try {
			if (spin.existsKey(PARAM_KEY_ISIN) && spin.existsKey(PARAM_KEY_MIC) && spin.existsKey(PARAM_KEY_USER_TYPE) && spin.existsKey(PARAM_KEY_MSG_TYPE) && spin.existsKey(PARAM_KEY_MSG_FUNCTION)) {
				String isin 		= spin.getAsString(PARAM_KEY_ISIN);
				String mic 			= spin.getAsString(PARAM_KEY_MIC);
				String userType 	= spin.getAsString(PARAM_KEY_USER_TYPE);
				String msgFunction 	= spin.getAsString(PARAM_KEY_MSG_FUNCTION);

				// isin ve mic kontrol edilir
				IsinsMic isinMic = SecuritiesUtil._getDefinedOBj(isin, mic);
				if (isinMic == null) 
					throw new KSPException(ErrorConstants.H001_errorCode, "Isin ve mic ilişkilendirilmemiş");
				
				Isin isinObj = isinMic.getIsin();
				if (isinObj == null)
					throw new KSPException(ErrorConstants.H001_errorCode, "Isin kodu tanımlı olmalıdır");
				
				Mic micObj = isinMic.getMic();
				if (micObj == null)
					throw new KSPException(ErrorConstants.H001_errorCode, "Mic kodu tanımlı olmalıdır");

				// YF26CSV silme işlemi yapıyosa H103 kontrolü olmayacak
				if (!(KSPConstants.PURPOSE_YF36_CSV.equals(spin.getAsString(PARAM_KEY_MSG_FUNCTION)) && "S".equals(spin.getAsString(PARAM_KEY_ISLEM_TIPI)))
						&& (!SecuritiesConstants.PURPOSE_CANCEL_DENOMINATION_DESTRUCTION.equals(msgFunction) 
								&& !SecuritiesConstants.PURPOSE_APPROVE_DENOMINATION_DESTRUCTION.equals(msgFunction) 
								&& !SecuritiesConstants.PURPOSE_ENTRY_CSV_DENOMINATION_DESTRUCTION.equals(msgFunction) 
								&& !SecuritiesConstants.PURPOSE_ENTRY_DENOMINATION_DESTRUCTION.equals(msgFunction) 
								&& !SecuritiesConstants.PURPOSE_NEW_YTM_TRANSFER.equals(msgFunction) 
								&& !SecuritiesConstants.PURPOSE_ACCEPT_APPROVE_YTM_TRANSFER.equals(msgFunction) 
								&& !SecuritiesConstants.PURPOSE_ACCEPT_YTM_TRANSFER.equals(msgFunction) 
								&& !SecuritiesConstants.PURPOSE_APPROVE_YTM_TRANSFER.equals(msgFunction) && (!isinMic.getSecStat().equals("Y"))))
					throw new KSPException(ErrorConstants.H103_errorCode, "Kıymet Durumu Aktif olmalıdır.", new String[] {isinMic.getIsin().getIsin()});

				if (!userType.equals(KSPConstants.MKK_KULLANICISI) 
						&& (!(spin.getAsString(PARAM_KEY_MSG_TYPE).equals(KSPConstants.ALIM_SATIM)
								|| spin.getAsString(PARAM_KEY_MSG_TYPE).equals(KSPConstants.HACIZ_ISLEMLERI) 
								|| spin.getAsString(PARAM_KEY_MSG_TYPE).equals(KSPConstants.TEMERRUT)
								|| spin.getAsString(PARAM_KEY_MSG_TYPE).equals(KSPConstants.HISSE_TERCIHLI_REPO)
								|| spin.getAsString(PARAM_KEY_MSG_TYPE).equals(KSPConstants.VIP_ALIM_SATIM))) 
						&& (!isinMic.getSecBanStat().equals(KSPConstants.NORMAL_YASAKSIZ)))
					throw new KSPException(ErrorConstants.H004_errorCode, "isin mic normal yasaksız olmalıdır");
				
				if (spin.getAsString(PARAM_KEY_MSG_TYPE).equals(KSPConstants.YATIRIM_FONU) && (isinObj.getDetClassCode().charAt(0) != 'F'))
						throw new KSPException(ErrorConstants.H064_errorCode, "Kıymet Türü KB olmalıdır");

				spout.put(PARAM_KEY_ISIN_MIC_OID, isinMic.getObjid());

				HibernateUtil.evict(isinMic);
				HibernateUtil.evict(isinObj);
				HibernateUtil.evict(micObj);

			}
			else if (spin.existsKey(PARAM_KEY_ISIN_MIC_OID) && spin.existsKey(PARAM_KEY_USER_TYPE) && spin.existsKey(PARAM_KEY_MSG_TYPE) && spin.existsKey(PARAM_KEY_MSG_FUNCTION)) {
				String isinMicOid 	= spin.getAsString(PARAM_KEY_ISIN_MIC_OID);
				String userType 	= spin.getAsString(PARAM_KEY_USER_TYPE);
				IsinsMic isinMic 	= SecuritiesUtil._getDefinedIsinMicByOid(isinMicOid);
				
				if (isinMic == null)
					throw new KSPException(ErrorConstants.H001_errorCode, "Isin ve mic ilişkilendirilmemiş");
				
				String msgFunction 	= spin.getAsString(PARAM_KEY_MSG_FUNCTION);
				String msgType 		= spin.getAsString(PARAM_KEY_MSG_TYPE);
				
				// YF36CSV silme işlemi yapıyosa H103 kontrolü olmayacak
				if (!(KSPConstants.PURPOSE_YF36_CSV.equals(msgFunction) && "S".equals(spin.getAsString(PARAM_KEY_ISLEM_TIPI))) 
						&& (!SecuritiesConstants.PURPOSE_CANCEL_DENOMINATION_DESTRUCTION.equals(msgFunction) 
								&& !SecuritiesConstants.PURPOSE_APPROVE_DENOMINATION_DESTRUCTION.equals(msgFunction) 
								&& !SecuritiesConstants.PURPOSE_ENTRY_CSV_DENOMINATION_DESTRUCTION.equals(msgFunction) 
								&& !SecuritiesConstants.PURPOSE_ENTRY_DENOMINATION_DESTRUCTION.equals(msgFunction) && (!isinMic.getSecStat().equals("Y"))))
						throw new KSPException(ErrorConstants.H103_errorCode, "Kıymet Durumu Aktif olmalıdır.");
				
				if (!userType.equals(KSPConstants.MKK_KULLANICISI) 
						&& !(msgType.equals(KSPConstants.ALIM_SATIM)
						|| msgType.equals(KSPConstants.HACIZ_ISLEMLERI) 
						|| msgType.equals(KSPConstants.TEMERRUT)
						|| msgType.equals(KSPConstants.VIP_ALIM_SATIM)) 
						&& (!isinMic.getSecBanStat().equals(KSPConstants.NORMAL_YASAKSIZ)))
					throw new KSPException(ErrorConstants.H004_errorCode, "isin mic normal yasaksız olmalıdır");
				
				if (msgType.equals(KSPConstants.YATIRIM_FONU) && (isinMic.getIsin().getDetClassCode().charAt(0) != 'F')) 
					throw new KSPException(ErrorConstants.H064_errorCode, "Kıymet Türü KB olmalıdır");
				
				spout.put(PARAM_KEY_ISIN_MIC_OID, isinMic.getObjid());
				HibernateUtil.evict(isinMic);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_VALIDATE_SEC_ADDEF <br>
	 * <b>Amac: </b>Ek tanım kontrolünü yapan servistir. <br>
	 * <b>Spect: </b>Ortak İşlemler->OR42 Ektanım Geçerlilik Kontrolü <br>
	 * <b>Input: </b>(USER_TYPE, MSG_TYPE, MSG_FUNCTION , SENDER_RECEIVER, (ADD_DEF_CODE | ADD_DEF_OID) , (MBR_TYPE | MBR_ID | MBR_OID)) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>IS_OPEN, BAN_STAT, BAGLAM, PAYMENT_BAN_STAT, INTIFA, BEAR_NOM, BAN_REF_NO, ACIKLAMA, ADD_DEF_CODE_OID
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF)
	public static SP validateAddDefCode(SP spin) throws KSPException {
		SP spOut = new SP();
		
		if (spin.existsKey(PARAM_KEY_USER_TYPE) && spin.existsKey(PARAM_KEY_MSG_TYPE) && spin.existsKey(PARAM_KEY_MSG_FUNCTION) && spin.existsKey(PARAM_KEY_SENDER_RECEIVER)) {
			
			SecAdditionalDef addDef = null;
			String msgType = spin.getAsString(PARAM_KEY_MSG_TYPE);
			String msgFunction = spin.getAsString(PARAM_KEY_MSG_FUNCTION);
			
			if (spin.existsKey(PARAM_KEY_ADD_DEF_CODE))
				addDef = SecuritiesUtil.getDefinedAddDef("", spin.getAsString(PARAM_KEY_ADD_DEF_CODE));
			else if (spin.existsKey(PARAM_KEY_ADD_DEF_OID))
				addDef = SecuritiesUtil.getDefinedAddDef(spin.getAsString(PARAM_KEY_ADD_DEF_OID), "");
			
			if (null == addDef)
				throw new KSPException(ErrorConstants.H014_errorCode, ADDITIONAL_IDENTIFICATION_CODE_MUST_BE_DEFINED, new String[] { spin.getAsStringNotFound(PARAM_KEY_ADD_DEF_CODE) });

			if (KSPConstants.HALKA_ACIK.equals(addDef.getOpenCloseFlag()) &&
					!(KSPConstants.YATIRIM_FONU.equals(msgType) ||
							KSPConstants.ILK_HALKA_ARZ.equals(msgType) ||
							ArrayUtils.contains(SecuritiesConstants.ADD_DEF_VALIDATION_MESSAGE_FUNCTIONS, msgFunction))) {
				validateAddDefForIhracci(spin);
			}
			
			if (KSPConstants.ALIM_SATIM.equals(msgType) || KSPConstants.TEMERRUT.equals(msgType) || KSPConstants.DIBS.equals(msgType)|| KSPConstants.VIP_ALIM_SATIM.equals(msgType) || KSPConstants.HISSE_TERCIHLI_REPO.equals(msgType)) {
				
				if (!KSPConstants.NORMAL_YASAKSIZ.equals(addDef.getBanStat()))
					throw new KSPException(ErrorConstants.H017_errorCode, "Yasakli olmamalidir");
				
				if (addDef.getAddDefCode().length() >= 3 && ((addDef.getAddDefCode().charAt(2) == 'O') || (addDef.getAddDefCode().charAt(2) == 'H') || (addDef.getAddDefCode().charAt(2) == 'T')))
						throw new KSPException(ErrorConstants.H019_errorCode, "ıntifalı olmamalı");
				
				if (KSPConstants.BAGLAM_VAR.equals(addDef.getContext()))
					throw new KSPException(ErrorConstants.H016_errorCode, "bağlam olmamalı");
			}
			
			if (KSPConstants.GENEL_KURUL.equals(msgType) && addDef.getAddDefCode().length() >= 3 && ((addDef.getAddDefCode().charAt(2) == 'O') || (addDef.getAddDefCode().charAt(2) == 'H')))
				throw new KSPException(ErrorConstants.H075_errorCode, "Oy Hakkı intifalı olmamalı");
			
			if (ArrayUtils.contains(SecuritiesConstants.ADD_DEF_VALIDATION_BAGLAM_MESSAGE_TYPES, msgType) && KSPConstants.BAGLAM_VAR.equals(addDef.getContext()))
				throw new KSPException(ErrorConstants.H016_errorCode, "bağlam olmamalı");

			if (addDef.getOpenCloseFlag() != null)
				spOut.put(PARAM_KEY_IS_OPEN, addDef.getOpenCloseFlag());
			if (addDef.getBanStat() != null)
				spOut.put(PARAM_KEY_BAN_STAT, addDef.getBanStat());
			
			spOut.put(PARAM_KEY_BAGLAM, addDef.getContext() != null ? addDef.getContext() : "");

			if (addDef.getPaymentBan() != null)
				spOut.put(PARAM_KEY_PAYMENT_BAN_STAT, addDef.getPaymentBan());
			if (addDef.getUsufruct() != null)
				spOut.put("INTIFA", addDef.getUsufruct());
			if (addDef.getBearNominee() != null)
				spOut.put("BEAR_NOM", addDef.getBearNominee());
			if (addDef.getBanRefNo() != null)
				spOut.put(PARAM_KEY_BAN_REF_NO, addDef.getBanRefNo());
			if (addDef.getAddDefDesc() != null)
				spOut.put("ACIKLAMA", addDef.getAddDefDesc());
			
			spOut.put(PARAM_KEY_ADD_DEF_CODE_OID, addDef.getObjid());
		}
		
		return spOut;
	}

	/**
	 * U022 ve U059 hata kontrollerini kontrol eder
	 * 
	 * @param sp
	 * @return
	 * @throws KSPException
	 */
	public static void validateAddDefForIhracci(SP sp) throws KSPException {
		String senderReceiver = sp.getAsString(PARAM_KEY_SENDER_RECEIVER);
		String msgFunction = sp.getAsString(PARAM_KEY_MSG_FUNCTION);
		String memberClassCode = "";

		if (sp.existsKey(PARAM_KEY_MBR_TYPE))
			memberClassCode = sp.getAsString(PARAM_KEY_MBR_TYPE);
		else {
			SP memberSP = new SP();
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			
			if (sp.existsKey(PARAM_KEY_MBR_ID))
				memberSP.put(PARAM_KEY_MEMBER_ID, sp.getAsString(PARAM_KEY_MBR_ID));
			else if (sp.existsKey(PARAM_KEY_MBR_OID))
				memberSP.put(PARAM_KEY_OID, sp.getAsString(PARAM_KEY_MBR_OID));
			
			memberSP = ServiceExecuter.execute(memberSP);
			
			if (memberSP.isEmpty()) {
				if (senderReceiver.equals(KSPConstants.SENDER))
					throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen üye MKK sisteminde tanımlı değil");
				else if (senderReceiver.equals(KSPConstants.RECEIVER))
					throw new KSPException(ErrorConstants.U052_errorCode, "Alıcı üye MKK sisteminde tanımlı değil");
			}
			
			memberClassCode = memberSP.getAsString(PARAM_KEY_MBR_CLASS_CODE);
		}
		
		if (KSPConstants.SENDER.equals(senderReceiver) && !(ArrayUtils.contains(SecuritiesConstants.ADD_DEF_VALIDATION_IHRACCI_MESSAGE_FUNCTIONS, msgFunction))) {
			if (KSPConstants.IHRACCI.equals(memberClassCode))
				throw new KSPException(ErrorConstants.U022_errorCode, "Gönderen üye İhraçcı olmamalıdır");
		}
		else if (KSPConstants.RECEIVER.equals(senderReceiver) 
				&& KSPConstants.IHRACCI.equals(memberClassCode) 
					&& KSPConstants.KIYMET_TRANSFER.equals(sp.getAsString(PARAM_KEY_MSG_TYPE))
						&& (sp.existsKey(PARAM_KEY_ACCOUNT_CLASS) && !KSPConstants.FON_DEPO_HESABI.equals(sp.getAsString(PARAM_KEY_ACCOUNT_CLASS)))) {
					throw new KSPException(ErrorConstants.U059_errorCode, "Alan üye İhraçcı olmamalıdır");
		}

	}

	/**
	 * Isın karakter uzunlugu ve karakter format kontrolünü yapar
	 * 
	 * @param isin
	 * @throws KSPException
	 */
	public static void isinControl(String isin) throws KSPException {
		if (isin.length() != 12) 
			throw new KSPException(ErrorConstants.TM452_errorCode, "isin uzunluğu 12 karekter olmalıdır.");
		
		else if (isin.charAt(0) == '0' || isin.charAt(0) == '1'
				|| isin.charAt(0) == '2' || isin.charAt(0) == '3'
				|| isin.charAt(0) == '4' || isin.charAt(0) == '5'
				|| isin.charAt(0) == '6' || isin.charAt(0) == '7'
				|| isin.charAt(0) == '8' || isin.charAt(0) == '9')
					throw new KSPException(ErrorConstants.TM453_errorCode, "isin kodunun ilk 2 karekteri numerik olamaz");
		
		else if (isin.charAt(1) == '0' || isin.charAt(1) == '1'
				|| isin.charAt(1) == '2' || isin.charAt(1) == '3'
				|| isin.charAt(1) == '4' || isin.charAt(1) == '5'
				|| isin.charAt(1) == '6' || isin.charAt(1) == '7'
				|| isin.charAt(1) == '8' || isin.charAt(1) == '9')
					throw new KSPException(ErrorConstants.TM453_errorCode, "isin kodunun ilk 2 karekteri numerik olamaz");
		
		else if ((isin.charAt(11) != '0') && (isin.charAt(11) != '1')
				&& (isin.charAt(11) != '2') && (isin.charAt(11) != '3')
				&& (isin.charAt(11) != '4') && (isin.charAt(11) != '5')
				&& (isin.charAt(11) != '6') && (isin.charAt(11) != '7')
				&& (isin.charAt(11) != '8') && (isin.charAt(11) != '9')) 
					throw new KSPException(ErrorConstants.TM454_errorCode, "isin kodunun son karekteri numerik olmalıdır");
	}

	/**
	 * @param cfi
	 * @return
	 */
	public static String isCFIValid(String cfi) {
		if (cfi.length() != 6) {
			return "CFI kodu 6 karakter uzunluğunda olmalı.";
		}
		cfi = cfi.toUpperCase();
		char first = cfi.charAt(0);
		char second = cfi.charAt(1);
		char third = cfi.charAt(2);
		char fourth = cfi.charAt(3);
		char fifth = cfi.charAt(4);
		char sixth = cfi.charAt(5);

		if (first == 'F') {
			if (second == 'F') {
				if (!((third == 'B') || (third == 'S') || (third == 'D')
						|| (third == 'C') || (third == 'I') || (third == 'O')
						|| (third == 'F') || (third == 'W') || (third == 'M'))) {
					return "CFI kodunun ilk iki karakteri 'FF' iken, üçüncü karakteri (B,S,D,C,I,O,F,W,M) karakterlerinden biri olmalıdır.";
				}
				if (!((fourth == 'P') || (fourth == 'C'))) {
					return "CFI kodunun ilk iki karakteri 'FF' iken, dördüncü karakteri (P,C) karakterlerinden biri olmalıdır.";
				}

				if (!((fifth == 'S') || (fifth == 'N'))) {
					return "CFI kodunun ilk iki karakteri 'FF' iken, beşinci karakteri (S,N) karakterlerinden biri olmalıdır.";
				}

				if (sixth != 'X') {
					return "CFI kodunun ilk iki karakteri 'FF' iken, altıncı karakteri (X) karakteri olmalıdır.";
				}
			}
			else if (second == 'C') {
				if (!((third == 'E') || (third == 'A') || (third == 'I') || (third == 'S'))) {
					return "CFI kodunun ilk iki karakteri 'FC' iken, üçüncü karakteri (E,A,I,S) karakterlerinden biri olmalıdır.";
				}

				if (!((fourth == 'P') || (fourth == 'C'))) {
					return "CFI kodunun ilk iki karakteri 'FC' iken, dördüncü karakteri (P,C) karakterlerinden biri olmalıdır.";
				}

				if (!((fifth == 'S') || (fifth == 'N'))) {
					return "CFI kodunun ilk iki karakteri 'FC' iken, beşinci karakteri (S,N) karakterlerinden biri olmalıdır.";
				}

				if (sixth != 'X') {
					return "CFI kodunun ilk iki karakteri 'FC' iken, altıncı karakteri (X) karakteri olmalıdır.";
				}
			}
			else {
				return "CFI kodunun ilk karakteri F iken, ikinci karakteri (F,C) karakterlerinden biri olmalıdır.";
			}
		}
		else if (first == 'E') {
			if (second == 'S') {
				if (!((third == 'V') || (third == 'N') || (third == 'R') || (third == 'E'))) {
					return "CFI kodunun ilk iki karakteri 'ES' iken, üçüncü karakteri (V,N,R,E) karakterlerinden biri olmalıdır.";
				}

				if (!((fourth == 'T') || (fourth == 'U'))) {
					return "CFI kodunun ilk iki karakteri 'ES' iken, dördüncü karakteri (T,U) karakterlerinden biri olmalıdır.";
				}

				if (!((fifth == 'O') || (fifth == 'P') || (fifth == 'F'))) {
					return "CFI kodunun ilk iki karakteri 'ES' iken, beşinci karakteri (O,P,F) karakterlerinden biri olmalıdır.";
				}
			}
			else if ((second == 'P') || (second == 'R') || (second == 'V')) {
				if (!((third == 'V') || (third == 'N') || (third == 'R') || (third == 'E'))) {
					return "CFI kodunun ilk iki karakteri 'EP', 'ER' ya da 'EV' iken, üçüncü karakteri (V,N,R,E) karakterlerinden biri olmalıdır.";
				}

				if (!((fourth == 'R') || (fourth == 'E') || (fourth == 'T'))) {
					return "CFI kodunun ilk iki karakteri 'EP', 'ER' ya da 'EV' iken, dördüncü karakteri (R,E,T) karakterlerinden biri olmalıdır.";
				}

				if (!((fifth == 'F') || (fifth == 'C') || (fifth == 'P')
						|| (fifth == 'Q') || (fifth == 'A') || (fifth == 'N'))) {
					return "CFI kodunun ilk iki karakteri 'EP', 'ER' ya da 'EV' iken, beşinci karakteri (F,C,P,Q,A,N) karakterlerinden biri olmalıdır.";
				}
			}
			else if (second == 'C') {
				if (!((third == 'V') || (third == 'N') || (third == 'R') || (third == 'E'))) {
					return "CFI kodunun ilk iki karakteri 'EC' iken, üçüncü karakteri (V,N,R,E) karakterlerinden biri olmalıdır.";
				}

				if (!((fourth == 'T') || (fourth == 'U'))) {
					return "CFI kodunun ilk iki karakteri 'EC' iken, dördüncü karakteri (T,U) karakterlerinden biri olmalıdır.";
				}

				if (!((fifth == 'F') || (fifth == 'C') || (fifth == 'P')
						|| (fifth == 'Q') || (fifth == 'A') || (fifth == 'N'))) {
					return "CFI kodunun ilk iki karakteri 'EC' iken, beşinci karakteri (F,C,P,Q,A,N) karakterlerinden biri olmalıdır.";
				}
			}
			else if (second == 'F') {
				if (!((third == 'V') || (third == 'N') || (third == 'R') || (third == 'E'))) {
					return "CFI kodunun ilk iki karakteri 'EF' iken, üçüncü karakteri (V,N,R,E) karakterlerinden biri olmalıdır.";
				}

				if (!((fourth == 'R') || (fourth == 'T'))) {
					return "CFI kodunun ilk iki karakteri 'EF' iken, dördüncü karakteri (R,T) karakterlerinden biri olmalıdır.";
				}

				if (!((fifth == 'F') || (fifth == 'C') || (fifth == 'P')
						|| (fifth == 'Q') || (fifth == 'A') || (fifth == 'N'))) {
					return "CFI kodunun ilk iki karakteri 'EF' iken, beşinci karakteri (F,C,P,Q,A,N) karakterlerinden biri olmalıdır.";
				}
			}
			else if (second == 'U') {
				if (!((third == 'C') || (third == 'O'))) {
					return "CFI kodunun ilk iki karakteri 'EU' iken, üçüncü karakteri (C,O) karakterlerinden biri olmalıdır.";
				}

				if (!((fourth == 'I') || (fourth == 'G') || (fourth == 'M'))) {
					return "CFI kodunun ilk iki karakteri 'EU' iken, dördüncü karakteri (I,G,M) karakterlerinden biri olmalıdır.";
				}

				if (!((fifth == 'R') || (fifth == 'S') || (fifth == 'M')
						|| (fifth == 'C') || (fifth == 'D'))) {
					return "CFI kodunun ilk iki karakteri 'EU' iken, beşinci karakteri (R,S,M,C,D) karakterlerinden biri olmalıdır.";
				}
			}
			else if (second == 'M') {
				if (third != 'X') {
					return "CFI kodunun ilk iki karakteri 'EM' iken, üçüncü karakteri (X) karakteri olmalıdır.";
				}

				if (fourth != 'X') {
					return "CFI kodunun ilk karakteri 'EM' iken, dördüncü karakteri (X) karakteri olmalıdır.";
				}

				if (fifth != 'X') {
					return "CFI kodunun ilk karakteri 'EM' iken, beşinci karakteri (X) karakteri olmalıdır.";
				}
			}
			else {
				return "CFI kodunun ilk karakteri E iken, ikinci karakteri (S,P,R,C,F,V,U,M) karakterlerinden biri olmalıdır.";
			}

			if (!((sixth == 'B') || (sixth == 'R') || (sixth == 'A')
					|| (sixth == 'N') || (sixth == 'Z'))) {
				return "CFI kodunun ilk karakteri 'E' iken, altıncı karakteri (B,R,A,N,Z) karakterlerinden biri olmalıdır.";
			}
		}
		else if (first == 'D') {
			if (!((second == 'B') || (second == 'C') || (second == 'W')
					|| (second == 'T') || (second == 'Y') || (second == 'M'))) {
				return "CFI kodunun ilk karakteri D iken, ikinci karakteri (B,C,W,T,Y,M) karakterlerinden biri olmalıdır.";
			}

			if (!((third == 'F') || (third == 'Z') || (third == 'V'))) {
				return "CFI kodunun ilk karakteri D iken, üçüncü karakteri (F,Z,V) karakterlerinden biri olmalıdır.";
			}

			if (!((fourth == 'T') || (fourth == 'G') || (fourth == 'S') || (fourth == 'U') || (fourth == 'X'))) {
				return "CFI kodunun ilk karakteri D iken, dördüncü karakteri (T,G,S,U,X) karakterlerinden biri olmalıdır.";
			}

			if (second == 'Y') {
				if (fifth != 'X') {
					return "CFI kodunun ilk iki karakteri 'DY' iken, beşinci karakteri (X) karakteri olmalıdır.";
				}
			}
			else {
				if (!((fifth == 'F') || (fifth == 'G') || (fifth == 'C')
						|| (fifth == 'D') || (fifth == 'A') || (fifth == 'B')
						|| (fifth == 'T') || (fifth == 'L') || (fifth == 'P')
						|| (fifth == 'Q') || (fifth == 'X'))) {
					return "CFI kodunun ilk karakteri 'D', ikinci karakteri (B,C,W,T,M) karakterlerinden biri iken, beşinci karakteri (F,G,C,D,A,B,T,L,P,Q,X) karakterlerinden biri olmalıdır.";
				}
			}

			if (!((sixth == 'B') || (sixth == 'R') || (sixth == 'A')
					|| (sixth == 'N') || (sixth == 'Z'))) {
				return "CFI kodunun ilk karakteri 'D' iken, altıncı karakteri (B,R,A,N,Z) karakterlerinden biri olmalıdır.";
			}
		}
		else if (first == 'R') {
			if ((second == 'A') || (second == 'M')) {
				if (third != 'X') {
					return "CFI kodunun ilk iki karakteri 'RA' ya da 'RM' iken, üçüncü karakteri (X) karakteri olmalıdır.";
				}

				if (fourth != 'X') {
					return "CFI kodunun ilk iki karakteri 'RA' ya da 'RM' iken, dördüncü karakteri (X) karakteri olmalıdır.";
				}

				if (fifth != 'X') {
					return "CFI kodunun ilk iki karakteri 'RA' ya da 'RM' iken, beşinci karakteri (X) karakteri olmalıdır.";
				}
			}
			else if ((second == 'S') || (second == 'P')) {
				if (!((third == 'S') || (third == 'P') || (third == 'R')
						|| (third == 'F') || (third == 'V') || (third == 'B') || (third == 'O'))) {
					return "CFI kodunun ilk iki karakteri 'RS' ya da 'RP' iken, üçüncü karakteri (S,P,R,F,V,B,O) karakterlerinden biri olmalıdır.";
				}

				if (fourth != 'X') {
					return "CFI kodunun ilk iki karakteri 'RS' ya da 'RP' iken, dördüncü karakteri (X) karakteri olmalıdır.";
				}

				if (fifth != 'X') {
					return "CFI kodunun ilk iki karakteri 'RS' ya da 'RP' iken, beşinci karakteri (X) karakteri olmalıdır.";
				}
			}
			else if (second == 'W') {
				if (!((third == 'B') || (third == 'S') || (third == 'D')
						|| (third == 'T') || (third == 'C') || (third == 'I') || (third == 'M'))) {
					return "CFI kodunun ilk iki karakteri 'RW' iken, üçüncü karakteri (B,S,D,T,C,I,M) karakterlerinden biri olmalıdır.";
				}

				if (!((fourth == 'T') || (fourth == 'N') || (fourth == 'C'))) {
					return "CFI kodunun ilk iki karakteri 'RW' iken, dördüncü karakteri (T,N,C) karakterlerinden biri olmalıdır.";
				}

				if (!((fifth == 'C') || (fifth == 'P'))) {
					return "CFI kodunun ilk iki karakteri 'RW' iken, beşinci karakteri (P,C) karakterlerinden biri olmalıdır.";
				}
			}
			else {
				return "CFI kodunun ilk karakteri 'R' iken, ikinci karakteri (A,S,P,W,M) karakterlerinden biri olmalıdır.";
			}

			if (!((sixth == 'B') || (sixth == 'R') || (sixth == 'A')
					|| (sixth == 'N') || (sixth == 'Z'))) {
				return "CFI kodunun ilk karakteri 'R' iken, altıncı karakteri (B,R,A,N,Z) karakterlerinden biri olmalıdır.";
			}
		}
		else if (first == 'O') {
			if ((second == 'C') || (second == 'P')) {
				if (!((third == 'A') || (third == 'E'))) {
					return "CFI kodunun ilk iki karakteri 'OC' ya da 'OP' iken, üçüncü karakteri (A,E) karakterlerinden biri olmalıdır.";
				}

				if (!((fourth == 'B') || (fourth == 'S') || (fourth == 'D')
						|| (fourth == 'T') || (fourth == 'C')
						|| (fourth == 'I') || (fourth == 'O')
						|| (fourth == 'F') || (fourth == 'W') || (fourth == 'M'))) {
					return "CFI kodunun ilk iki karakteri 'OC' ya da 'OP' iken, dördüncü karakteri (B,S,D,T,C,I,O,F,W,M) karakterlerinden biri olmalıdır.";
				}

				if (!((fifth == 'P') || (fifth == 'C'))) {
					return "CFI kodunun ilk iki karakteri 'OC' ya da 'OP' iken, beşinci karakteri (P,C) karakterlerinden biri olmalıdır.";
				}

				if (!((sixth == 'S') || (sixth == 'N'))) {
					return "CFI kodunun ilk iki karakteri 'OC' ya da 'OP' iken, altıncı karakteri (S,N) karakterlerinden biri olmalıdır.";
				}
			}
			else if (second == 'M') {
				if (third != 'X') {
					return "CFI kodunun ilk iki karakteri 'OM' iken, üçüncü karakteri (X) karakteri olmalıdır.";
				}

				if (fourth != 'X') {
					return "CFI kodunun ilk iki karakteri 'OM' iken, dördüncü karakteri (X) karakteri olmalıdır.";
				}

				if (fifth != 'X') {
					return "CFI kodunun ilk iki karakteri 'OM' iken, beşinci karakteri (X) karakteri olmalıdır.";
				}

				if (sixth != 'X') {
					return "CFI kodunun ilk iki karakteri 'OM' iken, altıncı karakteri (X) karakteri olmalıdır.";
				}
			}
			else {
				return "CFI kodunun ilk karakteri 'O' iken, ikinci karakteri (C,P,M) karakterlerinden biri olmalıdır.";
			}
		}
		else if (first == 'M') {
			if (second == 'R') {
				if (!((third == 'C') || (third == 'T') || (third == 'R') || (third == 'I'))) {
					return "CFI kodunun ilk iki karakteri 'MR' iken, üçüncü karakteri (C,T,R,I) karakterlerinden biri olmalıdır.";
				}
			}
			else if (second == 'M') {
				if (!((third == 'R') || (third == 'I') || (third == 'E')
						|| (third == 'F') || (third == 'P') || (third == 'M'))) {
					return "CFI kodunun ilk iki karakteri 'MM' iken, üçüncü karakteri (R,I,E,F,P,M) karakterlerinden biri olmalıdır.";
				}
			}
			else {
				return "CFI kodunun ilk karakteri 'M' iken, ikinci karakteri (R,M) karakterlerinden biri olmalıdır.";
			}

			if (fourth != 'X') {
				return "CFI kodunun ilk karakteri 'M' iken, dördüncü karakteri (X) karakteri olmalıdır.";
			}

			if (fifth != 'X') {
				return "CFI kodunun ilk karakteri 'M' iken, beşinci karakteri (X) karakteri olmalıdır.";
			}

			if (sixth != 'X') {
				return "CFI kodunun ilk karakteri 'M' iken, altıncı karakteri (X) karakteri olmalıdır.";
			}
		}
		else {
			return "CFI kodunun ilk karakteri (F,E,D,R,O,M) karakterlerinden biri olmalı.";
		}

		return "";
	}

	/**
	 * 
	 * @param spin
	 * @param purpose
	 * @throws KSPException
	 */
	private static void makeItfaSwiftNotif(SP spin, String purpose) throws KSPException {
		SP spNotif = new SP();
		
		try {
			String messageFunctionOid = "";
			String swiftProcessRef = spin.getAsString(PARAM_KEY_SWIFT_PROCESS_REF);

			if (swiftProcessRef.equals(""))
				swiftProcessRef = getNewSwiftProcessRef();

			messageFunctionOid = getDefinedMsgFuncOid(KSPConstants.KIYMET_TANIMLAMA, purpose);

			ItfaSwiftNotif itfaSwftNtf = new ItfaSwiftNotif();
			itfaSwftNtf.setSwiftProcessRef(swiftProcessRef);
			itfaSwftNtf.setEventType(spin.getAsString("EVENT_TYPE"));
			itfaSwftNtf.setIsinOid(spin.getAsString("ISIN_OID"));
			itfaSwftNtf.setMsgFunctionOid(messageFunctionOid);
			itfaSwftNtf.setMsgType(Integer.parseInt(KSPConstants.MSG_TYPE_564));
			itfaSwftNtf.setOstCouponDescOid(spin.existsKey("OST_COUPON_DESC_OID") ? spin.getAsString("OST_COUPON_DESC_OID") : null);
			itfaSwftNtf.setVdmkCouponDescOid(spin.existsKey("VDMK_COUPON_DESC_OID") ? spin.getAsString("VDMK_COUPON_DESC_OID") : null);
			itfaSwftNtf.setVarantDescOid(spin.existsKey(PARAM_KEY_VARANT_DESC_OID) ? spin.getAsString(PARAM_KEY_VARANT_DESC_OID) : "");
			itfaSwftNtf.setDibsCouponsOid(spin.existsKey("DIBS_COUPON_OID") ? spin.getAsString("DIBS_COUPON_OID") : "");

			EntityUtil.saveOrUpdateEntity(itfaSwftNtf);
			
			spNotif.putAll(spin);
			spNotif.remove(PARAM_KEY_PURPOSE);
			spNotif.remove(PARAM_KEY_TYPE);
			spNotif.remove(PARAM_KEY_MSG_FUNCTION_OID);
			
			spNotif.put(PARAM_KEY_TYPE, KSPConstants.KIYMET_TANIMLAMA);
			spNotif.put(PARAM_KEY_PURPOSE, purpose);
			spNotif.put("PURPOSE_MSG_TYPE", purpose.substring(2, 5));
			spNotif.put(PARAM_KEY_MSG_FUNCTION_OID, messageFunctionOid);
			spNotif.put("PROC", spin.getAsString("PROC_VALUE"));
			spNotif.put(PARAM_KEY_SWIFT_PROCESS_REF, swiftProcessRef);
			spNotif.put(PARAM_KEY_PREV_SEND_REF, spin.getAsString(PARAM_KEY_PREV_SEND_REF));
			spNotif.put("EVT_CMPLTNS_STS", spin.getAsString("PROC_VALUE"));
			spNotif.put("CA_EVENT_TYPE", spin.getAsString("EVENT_TYPE"));
			spNotif.put("MSG_SDR_BIC", CacheUtil.getGeneralParamByKeyCode("MKK_BIC_CODE", KSPConstants.MKK_BIC_CODE).getKeyValue());
			spNotif.put(PARAM_KEY_VADE_TARIHI, spin.existsAndNotBlank(PARAM_KEY_VADE_TARIHI) ? formatDate(spin.getAsString(PARAM_KEY_VADE_TARIHI)) : "");
			
			if (spin.existsAndNotEmpty("FAIZ_ODEME_TARIHI")) {
				spNotif.put("FAIZ_ODEME_TARIHI", spin.getAsString("FAIZ_ODEME_TARIHI").substring(0, 10));
				spNotif.put("FAIZ_ODEME_TARIHI_EKSIBIR", 
						(MKKDateTimeUtil.addDays(new MKKDateTime(MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseMKKDateDashFormattedString(spin.getAsString("FAIZ_ODEME_TARIHI")))), -1)).toDateStringAs("-"));

				String exchTranDate = MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseMKKDateDashFormattedString(spin.getAsString("FAIZ_ODEME_TARIHI")));
				String settlDate = SettlementCalendarUtil.getExchangeDateNdayBeforeAfter(exchTranDate, KSPConstants.MICS_XIST, KSPConstants.NAKIT_PIYASASI, KSPConstants.NDAY_BEFORE, 1);

				spNotif.put("RDTE", settlDate != null ? settlDate.substring(0, 4) + "-" + settlDate.substring(4, 6) + "-" + settlDate.substring(6, 8) : "");
			}
			
			if (spin.existsAndNotBlank("FAIZ_ODEME_TARIHI_ONCEKI")) {
				String faizOdTarOnceki = spin.getAsString("FAIZ_ODEME_TARIHI_ONCEKI");
				spNotif.put("INPE_START", faizOdTarOnceki.substring(0, 4) + "-" + faizOdTarOnceki.substring(4, 6) + "-" + faizOdTarOnceki.substring(6, 8));
			}
			
			List<String> memberList = SecuritiesUtil.getFopNotifParamMembers("mt564", "1");
			
			if(StringUtils.equals(purpose,SecuritiesConstants.PURPOSE_MT564NEWM_INTR) || StringUtils.equals(purpose,SecuritiesConstants.PURPOSE_MT564REPL_INTR)) {
				spNotif.removeAll("IHRAC_GERCEKLESEN_ULKE");
				spNotif.removeAll("COUPON_LIST");
				spNotif.removeAll("OST_CP_GUNC");
			}
			
			for (int n = 0; n < memberList.size(); n++) {
				spNotif.put("FOP_NOTIF_PARAM_MEMBER_OID", 	memberList.get(n));
				spNotif.put("SENDER_REFERENCE_SW", 			KSPConstants.MKK_CODE + SequenceGenerator.getNextStringValue(KSPConstants.MKK_SWIFT_SEND_REF));
				spNotif.put("MKK_SEND_REF", 				spNotif.getAsString("SENDER_REFERENCE_SW"));
				spNotif.put("MSG_RCV_BIC", 					getMbrBicCode(spNotif.getAsString("FOP_NOTIF_PARAM_MEMBER_OID"), KSPConstants.BIC_CODE_CENTER));
				SecuritiesUtil.call_NOTIFICATION(spNotif, "1", ErrorConstants._0000_errorCode, " Mesaj başarıyla işlenmiştir.");
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
	}

	/**
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void checkDateTM008(SP spin) throws KSPException {
		String excTranDate = new MKKDateTime(spin.getAsString(PARAM_KEY_SON_ISLEM_TARIHI)).toString();
		String settlementDate = SettlementCalendarUtil.getSettlementDate(excTranDate, KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);

		if (StringUtils.isNotEmpty(settlementDate) && !MKKDateTimeUtil.isAfterDate(new MKKDateTime(spin.getAsString(PARAM_KEY_ITFA_VADE_TARIHI)), new MKKDateTime(settlementDate)))
			throw new KSPException(ErrorConstants.TM008_errorCode, "");
	}

	/**
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	public static SP call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(SP spin) throws KSPException {
		SP privilage = new SP();
		
		try {
			privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			privilage.put(PARAM_KEY_USER_CODE, spin.getAsString(PARAM_KEY_USER_CODE));
			privilage.put(PARAM_KEY_MBR_ID, spin.getAsString(PARAM_KEY_MBR_ID));
			privilage.put(PARAM_KEY_MSG_TYPE, spin.getAsString(PARAM_KEY_MSG_TYPE));
			privilage.put(PARAM_KEY_MSG_PURPOSE, spin.getAsString(PARAM_KEY_MSG_PURPOSE));
			privilage = ServiceExecuter.executeInNewTx(privilage);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return privilage;
	}
	
	/**
	 * 
	 * @param userCode
	 * @param mbrId
	 * @param messageType
	 * @param messagePurpose
	 * @return
	 * @throws KSPException
	 */
    public static void checkUserPrivilage(String userCode, String mbrId, String messageType, String messagePurpose) throws KSPException {
          SP privilage = new SP();
          privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
          privilage.put(PARAM_KEY_USER_CODE, userCode);
          privilage.put(PARAM_KEY_MBR_ID, mbrId);
          privilage.put(PARAM_KEY_MSG_TYPE, messageType);
          privilage.put(PARAM_KEY_MSG_PURPOSE, messagePurpose);
          SP authSP = ServiceExecuter.executeInNewTx(privilage);
          if (authSP.isEmpty())
                throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderen kullanıcının, mesaj bazında yetkisi olmalıdır.");
    }

	/**
	 * 
	 * @param purpose
	 * @param sender
	 * @param senderMember
	 * @param messageType
	 * @param channel
	 * @return
	 * @throws KSPException
	 */
	public static SP call_ACCESS_CONTROL_PROCESS_MESSAGE(String purpose, String sender, String senderMember, String messageType, String channel) throws KSPException {
		SP message = new SP();
		SP spout = null;
		
		try {
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
			message.put(PARAM_KEY_RECEIVER, KSPConstants.MKK_CODE);
			message.put(PARAM_KEY_SENDER, sender);
			message.put(PARAM_KEY_SENDER_MEMBER, senderMember);
			message.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
			message.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
			message.put("SENDER_REFERENCE", "");
			message.put(PARAM_KEY_PURPOSE, purpose);
			message.put("VERSION", KSPConstants.VERSION);
			message.put(PARAM_KEY_TYPE, messageType);
			message.put("MSG_CHANNEL", channel);
			message.put("XML", "No SmartCard is present");
			message.put("SIGN", "");
			
			spout = ServiceExecuter.execute(message);
			
			message.put(PARAM_KEY_MESSAGE_ID, spout.getAsString(PARAM_KEY_MESSAGE_ID));
			message.put(PARAM_KEY_MESSAGE_OID, spout.getAsString(PARAM_KEY_MESSAGE_OID));
			message.put(PARAM_KEY_SENDER_TYPE, spout.getAsString(PARAM_KEY_SENDER_TYPE));
			message.put(PARAM_KEY_MSG_FUNCTION_OID, spout.getAsString(PARAM_KEY_MSG_FUNCTION_OID));
		}
		catch (KSPException e1) {
			ExceptionHandler.throwException(e1);
		}
		
		return message;
	}

	/**
	 * 
	 * @param spin
	 * @param orderIndex
	 * @param errorCode
	 * @param errorDescription
	 * @return
	 * @throws KSPException
	 */
	public static void call_NOTIFICATION(SP spin, String orderIndex, String errorCode, String errorDescription) throws KSPException {

		SP spNotification = new SP();
		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put("ORDER_INDEX", orderIndex);
		spNotification.put("ERROR_CODE", errorCode);
		spNotification.put("ERROR_DETAILS", errorDescription);
		ServiceExecuter.execute(spNotification);
	}

	/**
	 * 
	 * @param spin
	 * @param orderIndex
	 * @param errorCode
	 * @param errorDescription
	 * @return
	 * @throws KSPException
	 * @throws KSPException
	 */
	public static void call_NOTIFICATIONInNewTx(SP spin, String orderIndex, String errorCode, String errorDescription) throws KSPException {

		SP spNotification = new SP();
		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put("ORDER_INDEX", orderIndex);
		spNotification.put("ERROR_CODE", errorCode);
		spNotification.put("ERROR_DETAILS", errorDescription);

		ServiceExecuter.executeInNewTx(spNotification);

	}

	/**
	 * 
	 * @param dateStr
	 * @return
	 * @throws KSPException
	 */
	public static String getSettlementDate(String dateStr) throws KSPException {
		try {
			String settDate = MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseMKKDateDashFormattedString(dateStr));

			if (SettlementCalendarUtil.isSettlementDateDefined(settDate, KSPConstants.MICS_XIST, KSPConstants.NAKIT_PIYASASI))
				return settDate;
			else {
				String settlementDateFirstAfter = SettlementCalendarUtil.getSettlementDateFirstAfter(settDate, KSPConstants.MICS_XIST, KSPConstants.NAKIT_PIYASASI);
				
				if (StringUtils.isNotEmpty(settlementDateFirstAfter))
					return settlementDateFirstAfter;
				else
					return settDate;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return "";
	}

	/**
	 * 
	 * @param currOid
	 * @param currDate
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static ExchangeRate _getExchangeRateList(String currOid, String currDate) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<ExchangeRate> query = session.createQuery("select er from ExchangeRate er where er.currency.objid = :currOid and er.currencyDate = to_date(:currencyDate, 'YYYYMMDD')");

			query.setParameter("currOid", currOid);
			query.setParameter("currencyDate", currDate);

			List<ExchangeRate> list = query.list();
			
			if (!list.isEmpty())
				return list.get(0);
			else
				throw new KSPException("ExchangeRate Bulunamadı!.");
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * 
	 * @param userCode
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static MbrUser getDefinedUser(String userCode) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<MbrUser> query = session.createQuery("select user from MbrUser as user where user.mbrUsercode =:mbrUsercode");
			query.setParameter(QUERY_PARAM_MBR_USERCODE, userCode);

			List<MbrUser> list = query.list();
			if (!list.isEmpty()) 
				return list.get(0);
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * 
	 * @param securityType
	 * @return
	 */
	public static boolean isGuarantorMandatory(String securityType) {
		String[] secTypes = CacheUtil.getGeneralParamValue("TM66_GARANTOR_ZORUNLU_SEC_TYPES", "").split(",");
		
		for (int i = 0; i < secTypes.length; i++) {
			if (securityType.equals(secTypes[i].trim()))
				return true;
		}

		return false;
	}

	/**
	 * ISIN_OID verilen DDBS_DESC kaydı bigilerini döner. Service Adı : DDBS_MENKULKIYMET_GET_DDBSDESC_BY_ISINOID
	 * 
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.DDBS_MENKULKIYMET_GET_DDBSDESC_BY_ISINOID)
	public SP getDdbsDescByIsinOid(SP spin) throws KSPException {
		SP spout = new SP();

		try {
			Session session = HibernateUtil.getSession();
			Query<DDBSDesc> query = session.createQuery("select dd from DDBSDesc dd where dd.isinOid = :isinOid ");
			query.setParameter(QUERY_PARAM_ISIN_OID, spin.getAsString(PARAM_KEY_ISIN_OID));
			
			List<DDBSDesc> list = query.list();
			int size = list.size();
			
			DDBSDesc ddbsDsc;
			if (size == 0 && spin.existsKey("CHECK_FROM_TM10_TM11"))
				return new SP();
			
			if (size > 0)
				ddbsDsc = list.get(0);
			else
				throw new KSPException(ErrorConstants.TM970_errorCode, "DDBSDesc tablosunda ilgili kıymet koduna ait kayıt bulunamadı.");
			
			Isin isin = session.get(Isin.class, spin.getAsString(PARAM_KEY_ISIN_OID));
			
			spout.put(PARAM_KEY_OBJID, ddbsDsc.getObjid());
			spout.put(PARAM_KEY_DDBS_TURU, "");

			if (ddbsDsc.getItfaKuru() != null)
				spout.put(PARAM_KEY_ITFA_KURU, ddbsDsc.getItfaKuru().toString());
			else
				spout.put(PARAM_KEY_ITFA_KURU, "");
			
			spout.put(PARAM_KEY_FAIZ_ORANI_DEGISMEZI, ddbsDsc.getFaizOraniDegismezi());
			spout.put(PARAM_KEY_FAIZ_ORANI, ddbsDsc.getFaizOrani());
			spout.put(PARAM_KEY_HESAPLANMIS_FAIZ_ORANI, ddbsDsc.getFaizOrani() != null ? ddbsDsc.getFaizOrani().divide(new BigDecimal(100), 8, RoundingMode.UNNECESSARY) : BigDecimal.valueOf(0));
			spout.put(PARAM_KEY_KIYMET_NEVI, ddbsDsc.getKiymetNevi());
			spout.put(PARAM_KEY_DBA_DESC_OID, ddbsDsc.getDbaDescOid());
			
			HibernateUtil.evict(isin);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * ISIN_OID verilen DDBS_COUPON kaydı bigilerini döner. Service Adı : DDBS_MENKULKIYMET_GET_DDBSCOUPON_BY_ISINOID
	 * 
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.DDBS_MENKULKIYMET_GET_DDBSCOUPON_BY_ISINOID)
	public SP getDdbsCpByIsinOid(SP spin) throws KSPException {
		SP spout = new SP();

		try {
			Session session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select dc.objid,                                  ");
			queryBuilder.append("        dc.isinOid,                                ");
			queryBuilder.append("        dc.faizOrani,                              ");
			queryBuilder.append("        to_char(dba.hakSahipligiTarihi,'YYYYMMDD') ");
			queryBuilder.append("   from DDBSCoupon dc, DBACouponDesc dba           ");
			queryBuilder.append("  where dc.dbaCouponOid = dba.objid                ");
			queryBuilder.append("    and dc.isinOid = :isinOid                      ");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());

			query.setParameter(QUERY_PARAM_ISIN_OID, spin.getAsString(PARAM_KEY_ISIN_OID));
			List<Object[]> list = query.list();
			
			for (int k = 0; k < list.size(); k++) {
				Object[] row = list.get(k);

				spout.put(PARAM_KEY_DDBS_CP_LIST, k, PARAM_KEY_OBJID, row[0].toString());
				spout.put(PARAM_KEY_DDBS_CP_LIST, k, PARAM_KEY_ISIN_OID, row[1].toString());
				spout.put(PARAM_KEY_DDBS_CP_LIST, k, PARAM_KEY_FAIZ_ORANI, row[2].toString());
				spout.put(PARAM_KEY_DDBS_CP_LIST, k, PARAM_KEY_HESAPLANMIS_FAIZ_ORANI, new BigDecimal(row[2].toString()).divide(new BigDecimal(100), 8, RoundingMode.UNNECESSARY));
				spout.put(PARAM_KEY_DDBS_CP_LIST, k, PARAM_KEY_HAK_SAHIPLIGI_TARIHI, row[3].toString());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}
	
	/**
	 * 
	 * @param isinOid
	 * @return
	 * @throws KSPException
	 */
	public static SP getDdbsDescSP(String isinOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.DDBS_MENKULKIYMET_GET_DDBSDESC_BY_ISINOID);
		spIn.put(PARAM_KEY_ISIN_OID, isinOid);
		
		return ServiceExecuter.execute(spIn);
	}

	/**
	 * 
	 * @param orderSP
	 * @param fDescEntry
	 * @param i
	 * @param otMap
	 * @param update
	 * @throws KSPException
	 */
	public static void newFonCouponDescEntry(SP orderSP, FonDescEntry fDescEntry, int i, Map<Object, Object> otMap, boolean update) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			if (StringUtils.isNotBlank(orderSP.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_ODEME_TARIHI))) {
				if (!otMap.containsKey(orderSP.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_ODEME_TARIHI)))
					otMap.put(orderSP.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_ODEME_TARIHI), "");
				else
					throw new KSPException(ErrorConstants.TM997_errorCode, "Faiz Ödeme Tarihi aynı olan birden fazla kayıt olmamalıdır.");
			}
			
			if (StringUtils.isNotEmpty(orderSP.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_ODEME_TARIHI))
			        && StringUtils.isNotEmpty(orderSP.getAsString(PARAM_KEY_ITFA_ODEME_TARIHI)) 
			        && MKKDateTimeUtil.isAfterDate(new MKKDateTime(orderSP.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_ODEME_TARIHI)), new MKKDateTime(orderSP.getAsString(PARAM_KEY_ITFA_ODEME_TARIHI))))
					throw new KSPException(ErrorConstants.TM999_errorCode, "Faiz Ödeme Tarihi, İtfa Ödeme Tarihinden büyük olamaz.");
			
			if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(orderSP.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_ODEME_TARIHI)), new MKKDateTime(true)) && !update)
				throw new KSPException(ErrorConstants.T1001_errorCode, "Faiz Ödeme Tarihi, güncel tarihten küçük olamaz. ");

			FonCouponDescEntry fCouponDescEntry = new FonCouponDescEntry();
			if (StringUtils.isNotEmpty(orderSP.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_OBJID))) {
				FonCouponDesc oldFCouponDescEntry = session.get(FonCouponDesc.class, orderSP.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_OBJID));
				fCouponDescEntry.setFonCouponDesc(oldFCouponDescEntry);
			}

			fCouponDescEntry.setIntrPayDate(MKKDateTimeUtil.parseMKKDateFormattedString(orderSP.getAsString(PARAM_KEY_CTABLE, i, PARAM_KEY_ODEME_TARIHI)));
			fCouponDescEntry.setEntryMsgIdOid(fDescEntry.getEntryMsgIdOid());
			fCouponDescEntry.setIntrRate(orderSP.get(PARAM_KEY_CTABLE, i, PARAM_KEY_ORAN).toBigDecimal());
			fCouponDescEntry.setIsin(fDescEntry.getIsin());
			fCouponDescEntry.setOpStat(fDescEntry.getOpStat());
			fCouponDescEntry.setOpType(fDescEntry.getOpType());
			fCouponDescEntry.setRdmpRate(orderSP.get(PARAM_KEY_CTABLE, i, PARAM_KEY_ITFA_KURU).toBigDecimal());
			EntityUtil.saveOrUpdateEntity(fCouponDescEntry);
			session.flush();
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * @param entryMsgIdOid
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static String getMsgFunction(String entryMsgIdOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<String> query = session.createQuery("select msf.msgFunction from Message msg, MsgFunction msf where  msg.msgFunctionOid = msf.objid and msg.objid = :objid ");
			query.setParameter(QUERY_PARAM_OBJID, entryMsgIdOid);
			List<String> msgFunctionList = query.list();
			if (!msgFunctionList.isEmpty())
				return msgFunctionList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}
	
	/**
	 * 
	 * @param isinMicOid
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static IsinTransactionFactor getIsinTransactionFactorByIsinMicOid(String isinMicOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();		
			Query<IsinTransactionFactor> query = session.createQuery("select itf from IsinTransactionFactor itf where itf.isinMicOid = :isinMicOid");
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			query.setMaxResults(1);
			List<IsinTransactionFactor> list = query.list();
			
			if (!list.isEmpty()) 
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;

	}
	
	/**
	 * 
	 * @param spanReference
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static LmtIssueSubLimit getLmtIssueSubLimitBySpanReference(String spanReference) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<LmtIssueSubLimit> query = session.createQuery("select sil from LmtIssueSubLimit sil where sil.spanRef=:spanRef and sil.opStat = 'ON'");
			query.setParameter(QUERY_PARAM_SPAN_REF, spanReference).list();
			List<LmtIssueSubLimit> lmtSubLimitList = query.list();
			if (!lmtSubLimitList.isEmpty())
				return lmtSubLimitList.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
	
	/**
	 * 
	 * @param isin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static boolean lmtOperationExist(Isin isin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();	
			Query<String> query = session.createQuery("select lo.objid from LmtOperation lo, IsinsMic im where im.objid=lo.isinMicOid and lo.amount>0 and im.isin.isin=:isin and lo.spanRef=:spanRef");
			query.setParameter(QUERY_PARAM_SPAN_REF, isin.getSpanRef());
			query.setParameter(QUERY_PARAM_ISIN, isin.getIsin());
			return !query.list().isEmpty();
			
		}catch(Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}
	
	/**
	 * 
	 * @return
	 * @throws KSPException
	 */
	public static String getTalimatID() throws KSPException {
		try {
			SP spIn = new SP();
			spIn.setServiceName(MksServiceEnum.CREATE_INSTRUCTION_ID);
			return ServiceExecuter.execute(spIn).getAsString(PARAM_KEY_MKK_INST_ID);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	/**
	 * 
	 * @param secTypeCode
	 * @param dueDate
	 * @param organization
	 * @param organizationTitle
	 * @param organizationCodeDesc
	 * @return
	 * @throws KSPException
	 */
	public static SP getSecuritiesDefaultValues(String secTypeCode, String dueDate, String organization, String organizationTitle, String organizationCodeDesc, String isin) throws KSPException {
		if (StringUtils.isBlank(secTypeCode))
			return new SP();

		String mic                  = "";
		String banState             = "";
		String securityState        = "";
		String commissionState      = "";
		String currencyCode         = "";
		String tvsGroupCode         = "";
		String market               = "";
		String minTransactionNumber = "";
		String securityDefinition   = "";
		String registeredValue      = "";
		String bookExport           = "";
		String paymentType          = "";

		SP secClassSP = new SP();
		secClassSP.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
		secClassSP.put(PARAM_KEY_SEC_TYPE_CODE, secTypeCode);
		secClassSP = ServiceExecuter.execute(secClassSP);

		String secClassCode = secClassSP.getAsString(PARAM_KEY_SEC_CLASS_CODE);
		String secTypeDesc  = secClassSP.getAsString(PARAM_KEY_SEC_TYPE_DESC);

		// PAY SENEDİ, HAKLAR
		if (KSPConstants.SECURITY_CLASS_CODE_HS.equals(secClassCode) || KSPConstants.SECURITY_CLASS_CODE_HAKLAR.equals(secClassCode)) {
			mic                  = KSPConstants.MICS_XIST;
			banState             = KSPConstants.NORMAL_ISLEM_YAPABILIR;
			securityState        = KSPConstants.AKTIF;
			currencyCode         = KSPConstants.CURR_CODE_TRY;
			market               = KSPConstants.HISSE_SENEDI_PIYASASI;
			minTransactionNumber = KSPConstants.ONE;
			commissionState      = KSPConstants.HAYIR;

			securityDefinition   = organizationTitle;
			registeredValue      = "0.001";
		}
		// ELEKTRONİK ÜRÜN SENEDİ
		else if (KSPConstants.SECURITY_CLASS_CODE_EUS.equals(secClassCode)) {
			mic                  = KSPConstants.MICS_ELUS;
			banState             = KSPConstants.NORMAL_ISLEM_YAPABILIR;
			tvsGroupCode         = KSPConstants.TAKAS_GRUP_KODU_ELUS;
			securityState        = KSPConstants.AKTIF;
			currencyCode         = KSPConstants.CURR_CODE_TRY;
			market               = KSPConstants.ELUS_PIYASASI;
			minTransactionNumber = KSPConstants.ONE;
			commissionState      = KSPConstants.HAYIR;
		}
		// ÖZEL SEKTÖR BORÇLANMA ARAÇLARI
		else if (KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL.equals(secClassCode)) {
			mic                  = KSPConstants.MICS_XIST;
			banState             = KSPConstants.NORMAL_ISLEM_YAPABILIR;
			securityState        = KSPConstants.AKTIF;
			currencyCode         = KSPConstants.CURR_CODE_TRY;
			market               = KSPConstants.TAHVIL_BONO_PIYASASI;
			minTransactionNumber = KSPConstants.ONE;
			commissionState      = KSPConstants.HAYIR;

			paymentType          = KSPConstants.TL_ODEMELI;
			registeredValue      = KSPConstants.ONE;
			bookExport           = KSPConstants.EVET;

			String[] secTypeCodeArrayForOst = CacheUtil.getGeneralParamValue(SecuritiesConstants.GENERAL_PARAM_TM12_SEC_TYPE_CODE_FOR_OST, "PSB,AKS,PDT,İDM,İTM,SBB,STH").split(",");
			List<String> secTypeCodeListForOst = Arrays.asList(secTypeCodeArrayForOst);

			String[] secTypeCodeArrayForBono = CacheUtil.getGeneralParamValue(SecuritiesConstants.GENERAL_PARAM_TM12_SEC_TYPE_CODE_FOR_BONO, "OBB,YBA").split(",");
			List<String> secTypeCodeListForBono = Arrays.asList(secTypeCodeArrayForBono);

			if (secTypeCodeListForOst.contains(secTypeCode))
				tvsGroupCode = KSPConstants.TAKAS_GRUP_KODU_OST;
			else if (secTypeCodeListForBono.contains(secTypeCode))
				tvsGroupCode = KSPConstants.TAKAS_GRUP_KODU_BONO;

			if (StringUtils.equals(organization, KSPConstants.MKK_CODE))
				organizationTitle = organizationCodeDesc;
		
			if(!StringUtils.isEmpty(organizationTitle)) {
				
				if (StringUtils.isBlank(dueDate) && (secTypeCode.equals(SecuritiesConstants.SECURITY_TYPE_SBB) || secTypeCode.equals(SecuritiesConstants.SECURITY_TYPE_SSB)))
					securityDefinition = organizationTitle + " " + secTypeDesc + " " + isin;
				
				else if (StringUtils.isNotBlank(dueDate) && !StringUtils.isEmpty(organizationTitle)) {
					String dueDateStr = new MKKDateTime(dueDate).toFormatedString(MKKDateTimeFormat.Date);
					securityDefinition = organizationTitle + " " + secTypeDesc + " " + dueDateStr + " " + isin;
				}
			}
		}
		// FON
		else if (KSPConstants.SECURITY_CLASS_CODE_FON.equals(secClassCode)) {
			mic                  = KSPConstants.MICS_XXXX;
			banState             = KSPConstants.NORMAL_ISLEM_YAPABILIR;
			tvsGroupCode         = KSPConstants.TAKAS_GRUP_KODU_FON;
			securityState        = KSPConstants.AKTIF;
			currencyCode         = KSPConstants.CURR_CODE_TRY;
			minTransactionNumber = KSPConstants.ONE;
			commissionState      = KSPConstants.HAYIR;

			securityDefinition   = organizationTitle;
			paymentType          = KSPConstants.TL_ODEMELI;
			registeredValue      = "1.000";
		}
		// BORSA YATIRIM FONU
		else if (KSPConstants.SECURITY_CLASS_CODE_BORSA_YATIRIM_FONU.equals(secClassCode)) {
			mic = KSPConstants.MICS_XIST;
			banState             = KSPConstants.NORMAL_ISLEM_YAPABILIR;
			securityState        = KSPConstants.AKTIF;
			currencyCode         = KSPConstants.CURR_CODE_TRY;
			market               = KSPConstants.HISSE_SENEDI_PIYASASI;
			minTransactionNumber = KSPConstants.ONE;
			commissionState      = KSPConstants.HAYIR;
			tvsGroupCode         = KSPConstants.TAKAS_GRUP_KODU_BYF;

			securityDefinition = organizationTitle;
		}

		// DİĞER MENKUL KIYMETLER
		else if (KSPConstants.SECURITY_CLASS_CODE_VDK.equals(secClassCode)) {
			mic                  = KSPConstants.MICS_XIST;
			banState             = KSPConstants.NORMAL_ISLEM_YAPABILIR;
			securityState        = KSPConstants.AKTIF;
			currencyCode         = KSPConstants.CURR_CODE_TRY;
			market               = KSPConstants.TAHVIL_BONO_PIYASASI;
			minTransactionNumber = KSPConstants.ONE;
			commissionState      = KSPConstants.HAYIR;

			if (StringUtils.equals(organization, KSPConstants.MKK_CODE))
				organizationTitle = organizationCodeDesc;

			if (StringUtils.isNotBlank(dueDate) && !StringUtils.isEmpty(organizationTitle)) {
				String dueDateStr = new MKKDateTime(dueDate).toFormatedString(MKKDateTimeFormat.Date);

				securityDefinition = organizationTitle + " " + secTypeDesc + " " + dueDateStr + " " + isin;
			}

			paymentType     = KSPConstants.TL_ODEMELI;
			registeredValue = KSPConstants.ONE;
			bookExport      = KSPConstants.EVET;
			tvsGroupCode    = KSPConstants.TAKAS_GRUP_KODU_OST;

			String[] secTypeCodeArrayForGms = CacheUtil.getGeneralParamValue(SecuritiesConstants.GENERAL_PARAM_TM12_SEC_TYPE_CODE_FOR_GMS, "GMS").split(",");
			List<String> secTypeCodeListForGms = Arrays.asList(secTypeCodeArrayForGms);

			String[] secTypeCodeArrayForVk = CacheUtil.getGeneralParamValue(SecuritiesConstants.GENERAL_PARAM_TM12_SEC_TYPE_CODE_FOR_VK, "VDM,VTM").split(",");
			List<String> secTypeCodeListForVk = Arrays.asList(secTypeCodeArrayForVk);

			if (secTypeCodeListForGms.contains(secTypeCode)) {
				tvsGroupCode = KSPConstants.TAKAS_GRUP_KODU_GMS;
				market = KSPConstants.HISSE_SENEDI_PIYASASI;
			}
			else if (secTypeCodeListForVk.contains(secTypeCode))
				tvsGroupCode = KSPConstants.TAKAS_GRUP_KODU_VK;
		}
		
		SP spOut = new SP();
		spOut.put(PARAM_KEY_MIC                 , mic);
		spOut.put(PARAM_KEY_YASAKLILIK_DURUMU   , banState);
		spOut.put(PARAM_KEY_KIYMET_SINIFI       , secClassCode);
		spOut.put(PARAM_KEY_KIYMETDURUMU        , securityState);
		spOut.put(PARAM_KEY_DOVIZKODU           , currencyCode);
		spOut.put(PARAM_KEY_PIYASA              , market);
		spOut.put(PARAM_KEY_EN_AZ_ISLEM_ADEDI   , minTransactionNumber);
		spOut.put(PARAM_KEY_COMMISSION_STATE    , commissionState);
		spOut.put(PARAM_KEY_TAKAS_GRUP_KODU     , tvsGroupCode);
		
		spOut.put(PARAM_KEY_SECURITY_DEFINITION , securityDefinition);
		spOut.put(PARAM_KEY_REGISTERED_VALUE    , registeredValue);
		spOut.put(PARAM_KEY_KAYDI_IHRAC         , bookExport);
		spOut.put(PARAM_KEY_ODEME_TURU          , paymentType);
		spOut.put(PARAM_KEY_CFI                 , getCfiCode(secTypeCode));
		spOut.put(PARAM_KEY_IVR_KODU            , generateIVRCode(securityDefinition));
		spOut.put(PARAM_KEY_SEC_TYPE_DESC       , secTypeDesc);

		return spOut;
	}
	
	/**
	 * 
	 * @param securityDefinition
	 * @return
	 */
	public static String generateIVRCode(String securityDefinition) {
		if (StringUtils.isNotBlank(securityDefinition))
			return Tools.convertTurkishToEnglish(securityDefinition).replace(".", "");

		return "";
	}
	
	/**
	 * 
	 * @param secTypeCode
	 * @return
	 */
	public static String getCfiCode(String secTypeCode) {
		String cfiSecTypes = CacheUtil.getGeneralParamByKeyCode("CFI_KIYMET_TURU", "").getKeyValue();
		
		if (StringUtils.isNotEmpty(cfiSecTypes)) {
			String[] cfiList = cfiSecTypes.split(",");
			
			for (int i = 0; i < cfiList.length; i+=2) {
				if (secTypeCode.equals(cfiList[i]))
					return cfiList[i + 1];
			}
		}
		
		return "";
	}
	
	public static String getCfiCode2(String secTypeCode) {
		String cfiSecTypes = CacheUtil.getGeneralParamByKeyCode("CFI_KIYMET_TURU", "").getKeyValue();
		if (StringUtils.isNotEmpty(cfiSecTypes)) {
			String[] cfiList = cfiSecTypes.split(",");
			for (int i = 0; i < cfiList.length; i++) {
				if (secTypeCode.equals(cfiList[i])) {
					return cfiList[i + 1];
				}

				i++;
			}
		}
		return "";
	}
	
	/**
	 * 
	 * @param isin
	 * @param amount
	 * @param rate
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static SP calculateTaksitliItfaInfo(String isin, BigDecimal amount, BigDecimal rate) throws KSPException {
		SP spOut = new SP();
		
		try {
			if (amount.compareTo(BigDecimal.ZERO) == 0 && rate.compareTo(BigDecimal.ZERO) == 0)
				return spOut;

			Query<Balance> query = HibernateUtil.getSession().createQuery("select bal from Balance bal, IsinsMic isinsMic where bal.isLast = 'E' and bal.isinMicOid = isinsMic.objid and isinsMic.isin.isin = :isin");
			query.setParameter(QUERY_PARAM_ISIN, isin);

			BigDecimal totalBalance = BigDecimal.ZERO;
			BigDecimal resultRate = BigDecimal.ZERO;

			List<Balance> resultList = query.list();
			ArrayList<BigDecimal> balanceList = new ArrayList<>();
			if (!resultList.isEmpty()) {
				for (Balance balance : resultList) {
					balanceList.add(balance.getBalance());
					totalBalance = totalBalance.add(balance.getBalance());
				}
			}

			if (amount.compareTo(BigDecimal.ZERO) != 0 && totalBalance.compareTo(BigDecimal.ZERO) != 0)
				resultRate = getRate(totalBalance, balanceList, amount, getRateValue(totalBalance, amount), BigDecimal.ZERO);
			else if (rate.compareTo(BigDecimal.ZERO) != 0)
				resultRate = rate;

			spOut.put(PARAM_KEY_RATE, 	String.valueOf(resultRate));
			spOut.put(PARAM_KEY_AMOUNT, String.valueOf(getTotalAmount(balanceList, resultRate)));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	/**
	 * 
	 * @param isin
	 * @param mic
	 * @return
	 * @throws KSPException
	 */
	public static String getIsinMicOid(String isin, String mic) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.put(PARAM_KEY_ISIN, isin);
		serviceSP.put(PARAM_KEY_MIC , mic);
		serviceSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		serviceSP = ServiceExecuter.execute(serviceSP);
		
		return serviceSP.getAsStringNotFound(PARAM_KEY_ISIN_MIC_OID);
	}
	
	/**
	 * 
	 * @param totalBalance
	 * @param totalAmount
	 * @return
	 */
	private static BigDecimal getRateValue(BigDecimal totalBalance, BigDecimal totalAmount) {
		return totalAmount.multiply(new BigDecimal("100")).divide(totalBalance, 6, RoundingMode.FLOOR);
	}
	
	/**
	 * 
	 * @param balanceList
	 * @param rate
	 * @return
	 */
	private static BigDecimal getTotalAmount(ArrayList<BigDecimal> balanceList, BigDecimal rate) {
		BigDecimal totalAmount = BigDecimal.ZERO;
		for (BigDecimal tempBalance : balanceList)
			totalAmount = totalAmount.add(tempBalance.multiply(rate).divide(new BigDecimal("100"))).setScale(0, RoundingMode.FLOOR);

		return totalAmount;
	}
	
	/**
	 * 
	 * @param totalBalance
	 * @param balanceList
	 * @param totalAmount
	 * @param rate
	 * @param addRate
	 * @return
	 */
	private static BigDecimal getRate(BigDecimal totalBalance, ArrayList<BigDecimal> balanceList, BigDecimal totalAmount, BigDecimal rate, BigDecimal addRate) {
		if (addRate.compareTo(BigDecimal.ZERO) == 0)
			addRate = new BigDecimal("0.000001");

		BigDecimal tempTotalAmount = SecuritiesUtil.getTotalAmount(balanceList, rate.add(addRate));

		if (totalAmount.compareTo(tempTotalAmount) <= 0)
			return rate.add(addRate);
		else {
			BigDecimal tempRate = SecuritiesUtil.getRateValue(totalBalance, totalAmount.subtract(tempTotalAmount));
			return getRate(totalBalance, balanceList, totalAmount, rate.add(addRate), tempRate.divide(new BigDecimal(2), 6, RoundingMode.FLOOR));
		}
	}
	
	/**
	 * 
	 * @param value
	 * @return
	 */
	public static boolean isValueEqualsToZero(String value) {
		return StringUtils.isNotEmpty(value) && new BigDecimal(value).compareTo(BigDecimal.ZERO) == 0;
	}
	
	/**
	 * 
	 * @param isin
	 * @param mic
	 * @param userType
	 * @param msgType
	 * @param msgFunction
	 * @return
	 * @throws KSPException
	 */
	public static String validateAndGetIsinMicOid(String isin, String mic, String userType, String msgType, String msgFunction) throws KSPException {
		SP isinMicSp = new SP();
		isinMicSp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
		isinMicSp.put(PARAM_KEY_ISIN, isin);
		isinMicSp.put(PARAM_KEY_MIC, mic);
		isinMicSp.put(PARAM_KEY_USER_TYPE, userType);
		isinMicSp.put(PARAM_KEY_MSG_TYPE, msgType);
		isinMicSp.put(PARAM_KEY_MSG_FUNCTION, msgFunction);
		return ServiceExecuter.execute(isinMicSp).getAsStringNotFound(PARAM_KEY_ISIN_MIC_OID);
	}
	
	/**
	 * 
	 * @param paramKey
	 * @param isinCode
	 * @return
	 * @throws KSPException
	 */
	public static SP getSecuritiesIsin(String paramKey, String isinCode) throws KSPException {
		SP isinSp = new SP();
		isinSp.put(paramKey, isinCode);
		isinSp.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);

		return ServiceExecuter.execute(isinSp);
	}
	
	/**
	 * 
	 * @param bigDecimalStr
	 * @return
	 */
	public static BigDecimal convert2BigDecimal(String bigDecimalStr) {
		if(StringUtils.isBlank(bigDecimalStr))
			return BigDecimal.ZERO;
		
		return new BigDecimal(bigDecimalStr);
	}
	
	/**
	 * 
	 * @param logFieldName
	 * @param oldValue
	 * @param newValue
	 * @param messageOid
	 * @param isinMicOid
	 * @throws KSPException
	 */
	private static void createIsinMicOpLog(String logFieldName, String oldValue, String newValue, String messageOid, String isinMicOid) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
		serviceSP.put(PARAM_KEY_MSG_ID_OID, messageOid);
		serviceSP.put(PARAM_KEY_LOG_FIELD_NAME, logFieldName);
		serviceSP.put(PARAM_KEY_OLD_VALUE, oldValue);
		serviceSP.put(PARAM_KEY_NEW_VALUE, newValue);
		serviceSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
		ServiceExecuter.execute(serviceSP);
	}
	
	/**
	 * 
	 * @param type
	 * @param logFieldName
	 * @param oldValue
	 * @param newValue
	 * @param messageOid
	 * @param isinMicOid
	 * @throws KSPException
	 */
	private static void createIsinMicOpLog(String type, String logFieldName, String oldValue, String newValue, String messageOid, String isinMicOid) throws KSPException {

		if (type.equals(UPDATE) && StringUtils.isNotEmpty(newValue) && !StringUtils.equals(oldValue, newValue))
			createIsinMicOpLog(logFieldName, oldValue, newValue, messageOid, isinMicOid);

		if (type.equals(CREATE) && StringUtils.isNotEmpty(newValue))
			createIsinMicOpLog(logFieldName, "", newValue, messageOid, isinMicOid);
	}
	
	/**
	 * 
	 * @param type
	 * @param spin
	 * @param isin
	 * @param isinMic
	 * @throws KSPException
	 */
	private static void createIsinMicOpLogForDibsIsinMic(String type, SP spin, Isin isin, IsinsMic isinMic) throws KSPException {
		try {
			String isinMicOid = type.equals(CREATE) ? "" : isin.getIsinsMics().getObjid();
			String messageOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);
			
			createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_CURR_CODE, Tools.defaultEmptyIfNull(isinMic.getCurrCode()), spin.getAsStringNotFound(PARAM_KEY_CURR_CODE_OID), messageOid, isinMicOid);
			createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_XMARKET_CODE, (isinMic.getXmarket() != null ? Tools.defaultEmptyIfNull(isinMic.getXmarket().getXmarketCode()) : ""), spin.getAsStringNotFound(PARAM_KEY_XMARKET), messageOid, isinMicOid);
			createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_SEC_BAN_STAT, Tools.defaultEmptyIfNull(isinMic.getSecBanStat()), spin.getAsStringNotFound(PARAM_KEY_SEC_BAN_STAT), messageOid, isinMicOid);
			createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_SEC_STAT, Tools.defaultEmptyIfNull(isinMic.getSecStat()), spin.getAsStringNotFound(PARAM_KEY_SEC_STAT), messageOid, isinMicOid);
			createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_MIN_OP_NUMBER, Tools.defaultEmptyIfNull(isinMic.getMinOpNumber()), spin.getAsStringNotFound(PARAM_KEY_MIN_OP_NUMBER), messageOid, isinMicOid);
			createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_CH_SEC_CODE, Tools.defaultEmptyIfNull(isinMic.getChSecCode()), spin.getAsStringNotFound(PARAM_KEY_CH_SEC_CODE), messageOid, isinMicOid);
			
			if(spin.existsAndNotBlank(PARAM_KEY_EXCH_CODE))
				createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_EXCH_CODE, Tools.defaultEmptyIfNull(isinMic.getExchCode()), padRight(spin.getAsStringNotFound(PARAM_KEY_EXCH_CODE), 5) + padRight(spin.getAsStringNotFound(PARAM_KEY_CH_SEC_CODE), 5), messageOid, isinMicOid);
			
			createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_GROUP_CODE, Tools.defaultEmptyIfNull(isinMic.getGroupCode()), spin.getAsStringNotFound(PARAM_KEY_GROUP_CODE), messageOid, isinMicOid);
			createIsinMicOpLog(type, PARAM_KEY_RECORD_STATUS, Tools.defaultEmptyIfNull(isinMic.getRecordStatus()), KSPConstants.STATUS_ACTIVE, messageOid, isinMicOid);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	/**
	 * 
	 * @param type
	 * @param spin
	 * @param isin
	 * @throws KSPException
	 */
	private static void createIsinMicOpLogForDibsIsin(String type, SP spin, Isin isin) throws KSPException {
		try {
			
			String isinMicOid = type.equals(CREATE) ? "" : isin.getIsinsMics().getObjid();
			String messageOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);

			createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_CFI, Tools.defaultEmptyIfNull(isin.getCfi()), spin.getAsStringNotFound(PARAM_KEY_CFI), messageOid, isinMicOid);
			createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_ISIN, Tools.defaultEmptyIfNull(isin.getIsin()), spin.getAsStringNotFound(PARAM_KEY_ISIN), messageOid, isinMicOid);
			createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_MBR_ID, Tools.defaultEmptyIfNull(isin.getMbrIdOid()), spin.getAsStringNotFound(PARAM_KEY_MBR_ID_OID), messageOid, isinMicOid);
			createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_ISIN_DESC, Tools.defaultEmptyIfNull(isin.getIsinDesc()), spin.getAsStringNotFound(PARAM_KEY_TANIM), messageOid, isinMicOid);
			createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_DET_CLASS_CODE, Tools.defaultEmptyIfNull(isin.getDetClassCode()), spin.getAsStringNotFound(PARAM_KEY_DET_CLASS_CODE), messageOid, isinMicOid);
			createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_ALOMKK, Tools.defaultEmptyIfNull(isin.getAlomkk()), spin.getAsStringNotFound(PARAM_KEY_ALO_MKK), messageOid, isinMicOid);
			createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_BAGLI_GRUP_DESC, Tools.defaultEmptyIfNull(isin.getBagliGrupDesc()), spin.getAsStringNotFound(PARAM_KEY_BAGLI_GRUP_DESC), messageOid, isinMicOid);
			createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_CAPITAL, Tools.defaultEmptyIfNull(isin.getCapital()), spin.getAsStringNotFound(PARAM_KEY_CAPITAL), messageOid, isinMicOid);
			createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_IVR_CODE, Tools.defaultEmptyIfNull(isin.getIvrCode()), spin.getAsStringNotFound(PARAM_KEY_IVR_CODE), messageOid, isinMicOid);
			createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_KIYMET_YONETICISI, Tools.defaultEmptyIfNull(isin.getKiymetYoneticisi()), spin.getAsStringNotFound(PARAM_KEY_KIYMET_YONETICISI), messageOid, isinMicOid);
			createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_REG_CAPITAL_CEILING, Tools.defaultEmptyIfNull(isin.getRegCapitalCeiling()), spin.getAsStringNotFound(PARAM_KEY_REG_CAPITAL_CEILING), messageOid, isinMicOid);
			createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_REG_VALUE, Tools.defaultEmptyIfNull(isin.getRegValue()), spin.getAsStringNotFound(PARAM_KEY_REG_VALUE), messageOid, isinMicOid);
			createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_SERMAYE_TURU, Tools.defaultEmptyIfNull(isin.getSermayeTuru()), spin.getAsStringNotFound(PARAM_KEY_SERMAYE_TURU), messageOid, isinMicOid);
			createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_TTSG_DATE, Tools.defaultEmptyIfNull(isin.getTtsgDate()), spin.getAsStringNotFound(PARAM_KEY_TTSG_DATE), messageOid, isinMicOid);
			createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_TTSG_NO, Tools.defaultEmptyIfNull(isin.getTtsgNo()), spin.getAsStringNotFound(PARAM_KEY_TTSG_NO), messageOid, isinMicOid);
			createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_EXP_DATE, Tools.defaultEmptyIfNull(isin.getExportDate()), spin.getAsStringNotFound(PARAM_KEY_EXP_DATE), messageOid, isinMicOid);
			createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_KUPON_SAYISI, Tools.defaultEmptyIfNull(isin.getKuponSayisi()), spin.getAsStringNotFound(PARAM_KEY_KUPON_SAYISI), messageOid, isinMicOid);
			createIsinMicOpLog(type, IsinParamMappingUtil.FIELD_VADESI, Tools.defaultEmptyIfNull(isin.getVadesi()), spin.getAsStringNotFound(PARAM_KEY_ITFA_TARIHI), messageOid, isinMicOid);
	
		}catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	/**
	 * @param spIn
	 * @param purpose
	 * @param orderIndex
	 * @param ex
	 * @param newTx
	 * @throws KSPException
	 */
	public static void makeNotification(SP spIn, String purpose, int orderIndex, Exception ex, boolean newTx)throws KSPException {
		try {
			SP spNotification = new SP(spIn);
			
			spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spNotification.put(PARAM_KEY_ORDER_INDEX, 	orderIndex);
			spNotification.put(PARAM_KEY_TYPE, 			KSPConstants.KIYMET_TANIMLAMA);
			spNotification.put(PARAM_KEY_PURPOSE, 		purpose);
			
			if (ex != null) {
				spNotification.put(PARAM_KEY_ERROR_CODE, KSPException.getErrorCodeForCause(ex));
				spNotification.put(PARAM_KEY_ERROR_DETAILS, ex.getMessage());
			}
			else {
				spNotification.put(PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
				spNotification.put(PARAM_KEY_ERROR_DETAILS, "İşlem başarılı şekilde gerçekleşmiştir.");
			}
			
			if (newTx)
				ServiceExecuter.executeInNewTx(spNotification);
			else
				ServiceExecuter.execute(spNotification);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
	}
	
	/**
	 * @param isinMicOid
	 * @return
	 * @throws KSPException
	 */
	public static Isin getIsinByIsinMicOid(String isinMicOid) throws KSPException {
		Isin isin = null;
		try {
			IsinsMic isinMic = HibernateUtil.getSession().get(IsinsMic.class, isinMicOid);
			if (isinMic != null)
				isin = isinMic.getIsin();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	
		return isin;
	}
	
}