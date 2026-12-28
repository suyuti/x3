package tr.com.mkk.ksp.commonprocess.internal;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BANK_NOTE_BUYING;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BANK_NOTE_SELLING;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CRI_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSBAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CURRENCY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CURRENCY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DETAILS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXECUTE_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FOREX_BUYING;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FOREX_SELLING;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_F_CURR_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_ENTRY_RECORD_EXISTS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_NEW_TRANSACTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_WEEKDAY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SQL_STR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACC_CLASS_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ENDEKS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PORTFOLIO_CODE;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import org.apache.commons.lang3.StringUtils;
import org.dom4j.Document;
import org.dom4j.Node;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSCaller;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.common.HttpUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.common.orm.ExchangeRate;
import tr.com.mkk.ksp.common.orm.ExchangeRateLog;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.UtilityService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.ksp.member.orm.MbrPortfolio;
import tr.com.mkk.ksp.securities.orm.IsinEndeks;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.CommonProcess)
public class CommonProcessUtil implements KSPConstants, ErrorConstants {

	private static final String ATTR_DATE = "//Tarih_Date/@Tarih";
	private static final String NODE_CURRENCY = "//Tarih_Date/Currency";
	private static final String ATTR_CURRENCY_KOD = "@Kod";
	private static final String NODE_CURRENCY_NAME = "Isim";
	private static final String NODE_FOREX_BUYING = "ForexBuying";
	private static final String NODE_FOREX_SELLING = "ForexSelling";
	private static final String NODE_BANKNOTE_BUYING = "BanknoteBuying";
	private static final String NODE_BANKNOTE_SELLING = "BanknoteSelling";
	private static final String NODE_EXCHANGE_RATE = "ExchangeRate";

	private static final String EXCH_RATE_XML_URL = "EXCH_RATE_XML_URL";
	private static final String EXCH_RATE_XML_URL2 = "EXCH_RATE_XML_URL2";
	private static final String EXCH_RATE_CURRENT_DATE_XML_URL = "EXCH_RATE_CURRENT_DATE_XML_URL";
	private static final String EXCH_RATE_CURRENT_DATE_XML_URL2 = "EXCH_RATE_CURRENT_DATE_XML_URL2";
	private static final String SS60_PURPOSE_NEW_ONLINE = "XB_SS60_EXCHANGE_RATE_INSERT_ONLINE";
	private static final String CURRENCY_DATE = "and er.currencyDate = to_date(:currencyDate, 'YYYYMMDD') ";
	private static final String PARAMS = "PARAMS";

	public static SP getAccountSP(String accNo, String mbrId, String oid) throws KSPException {
		SP spAcc = new SP();
		spAcc.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		if (!StringUtils.equals(oid, "")) {
			spAcc.put(PARAM_KEY_OID, oid);
		}
		else {
			spAcc.put(PARAM_KEY_ACC_NO, accNo);
			spAcc.put(PARAM_KEY_MEMBER_ID, mbrId);
		}
		return ServiceExecuter.execute(spAcc);

	}

	public static SP getMemberSP(String mbrId, String mbrOid) throws KSPException {
		SP spAcc = new SP();
		spAcc.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		if (!StringUtils.equals(mbrId, "")) {
			spAcc.put(PARAM_KEY_MEMBER_ID, mbrId);
		}
		else if (!StringUtils.equals(mbrOid, "")) {
			spAcc.put(PARAM_KEY_OID, mbrOid);
		}
		return ServiceExecuter.execute(spAcc);

	}

	public static SP getInvestorSP(String regNo, String regNoOid) throws KSPException {
		SP spAcc = new SP();

		if (!StringUtils.equals(regNo, "")) {
			spAcc.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
			spAcc.put(PARAM_KEY_CRI_REG_NO, regNo);
		}
		else {
			spAcc.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
			spAcc.put(PARAM_KEY_OID, regNoOid);
		}
		return ServiceExecuter.execute(spAcc);

	}

	/**
	 * Üye kodu aracılığıyla üyeyi bulur
	 * 
	 * @param session
	 * @param mbrId üye kodu
	 * @return üye nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static void ischMbrCodeHasAccount(String mbrId, String portfolioCode, String accClassCode, String accClassCodeOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select aim from AccsInMbr as aim ");
			queryBuilder.append(" where aim.chMbrCode = :portfolioCode ");
		
			if (accClassCode.equals(KSPConstants.PRTFY_YTRMC_SKLM_HSB)) {
				queryBuilder.append("and aim.memberByMbrIdOid.mbrId =:mbrId ");
				queryBuilder.append("and aim.account.accountClass.objid= :accClassCodeOid ");
			}
			else if (accClassCode.equals(KSPConstants.PRTFY_YNTM_ISLEMCI_SKLM_HSB)) {
				queryBuilder.append("and aim.memberByCustdMbrIdOid.mbrId =:mbrId ");
				queryBuilder.append("and aim.account.accountClass.objid= :accClassCodeOid ");
			}

			Query<AccsInMbr> query = session.createQuery(queryBuilder.toString());

			query.setParameter(QUERY_PARAM_PORTFOLIO_CODE, portfolioCode);
			query.setParameter(QUERY_PARAM_MBR_ID, mbrId);
			query.setParameter(QUERY_PARAM_ACC_CLASS_CODE_OID, accClassCodeOid);

			List<AccsInMbr> list = query.list();
			if (!list.isEmpty())
				throw new KSPException(ErrorConstants.Y213_errorCode, "Portföy kodunda açılmış 2 veya 9 sınıfında hesap olmamalı. ");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * @param endeksCode
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static List<IsinEndeks> getIsinEndeksDefinedFromMicEndeksCode(String endeksCode) throws KSPException {
		List<IsinEndeks> list = null;

		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select isin ");
			queryBuilder.append(" from IsinEndeks as isin,");
			queryBuilder.append("      MicEndeks as mic ");
			queryBuilder.append(" where isin.endeksOid=mic.objid");
			queryBuilder.append("   and mic.endeksCode=:endeksCode");
			queryBuilder.append("   and isin.opStat=:opStat ");
			
			Query<IsinEndeks> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ENDEKS_CODE, endeksCode);
			query.setParameter(QUERY_PARAM_OP_STAT, KSPConstants.OP_STAT_GIRIS);
			
			list = query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return list;
	}

	/**
	 * Döviz kuru kaydını döner
	 * 
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static List<ExchangeRate> getExchangeRateList(String currencyCode, String currencyDate) throws KSPException {

		List<ExchangeRate> exchRateList = null;

		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select er from ExchangeRate er where 1=1  ");
			
			if (!"".equals(currencyCode)) {
				queryBuilder.append("and (er.currency.objid  = :currencyCode or er.currency.currencyCode  = :currencyCode)  ");
				if (!"".equals(currencyDate))
					queryBuilder.append(CURRENCY_DATE);
			}
			else {
				if (!"".equals(currencyDate))
					queryBuilder.append(CURRENCY_DATE);
			}
			queryBuilder.append("order by er.currencyDate, er.currency.currencyCode ");

			Query<ExchangeRate> query = session.createQuery(queryBuilder.toString());

			if (!"".equals(currencyCode))
				query.setParameter("currencyCode", currencyCode);

			if (!"".equals(currencyDate))
				query.setParameter("currencyDate", currencyDate);

			exchRateList = query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return exchRateList;
	}

	/**
	 * Döviz kuru ve log kaydını döner. BATCH işlemlerde ExchangeRateLog dan, Manuel islemlerde SSCommonLog tablosundan ilgili mesaj fonksiyonunu alırız.
	 * 
	 * @param
	 * 
	 * @return exchRateList <List>
	 * @value ExchangeRate kur kaydı ExchangeRateLog.msgIdOid batch işlemlerine ait msgidoid
	 * @value SSCommonLog.msgIdOid manuel işlemlere ait msgidoid
	 * 
	 * @throws KSPException
	 */
	// @MksServiceMethod(serviceName = MksService.COMMON_GET_EXCHANGE_RATE_LOG)
	@SuppressWarnings("unchecked")
	public static List<Object[]> getExchangeRateLogs(SP spIn) throws KSPException {
		List<Object[]> exchRateList = null;

		String currencyCodeOid = spIn.getAsString("CURRENCY_CODE_OID");
		String currencyDate = spIn.getAsString(PARAM_KEY_CURRENCY_DATE);

		try {
			Session session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select er, (select  rl.msgIdOid from ExchangeRateLog rl where er = rl.exchangeRate) as exMsgIdOid , ");
			queryBuilder.append("           (select ssl.msgIdOid from SSCommonLog ssl where er.objid = ssl.updatedRowOid ) as ssMsgIdOid  ");
			queryBuilder.append("from ExchangeRate er ");
			queryBuilder.append("where er.currency.objid  = :currencyCodeOid ");
			queryBuilder.append(CURRENCY_DATE);
			queryBuilder.append(" order by er.currencyDate, er.currency.currencyCode ");
			 
			Query<Object[]> query = session.createQuery(queryBuilder.toString());

			query.setParameter("currencyCodeOid", currencyCodeOid);
			query.setParameter("currencyDate", currencyDate);

			exchRateList =  query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return exchRateList;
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
	public static void callNotification(SP spin, String orderIndex,
			String errorCode, String errorDescription) throws KSPException {

		SP spNotification = new SP();

		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put(PARAM_KEY_ORDER_INDEX, orderIndex);
		spNotification.put(PARAM_KEY_ERROR_CODE, errorCode);
		spNotification.put(PARAM_KEY_ERROR_DETAILS, errorDescription);
		ServiceExecuter.execute(spNotification);
	}

	/**
	 * 
	 * @param mic
	 * @return
	 * @throws KSPException
	 */
	public static boolean isMicEndeksExist(String mic) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select endeks.objid ");
			queryBuilder.append("  from MicEndeks as endeks, Mic as mic ");
			queryBuilder.append(" where endeks.micOid=mic.objid");
			queryBuilder.append("   and mic.mic=:micCode ");
			
			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter("micCode", mic);	
			
			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	/**
	 * 
	 * @param mic
	 * @return
	 * @throws KSPException
	 */	 
	public static boolean isIsinMicExist(String mic) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select isinMic.objid ");
			queryBuilder.append("  from IsinsMic as isinMic, Mic as mic ");
			queryBuilder.append(" where isinMic.mic=mic.objid");
			queryBuilder.append("   and mic.mic=:micCode");
			
			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter("micCode", mic);
			
			return  !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return false;
	}

	/**
	 * Üye kodu aracılığıyla üyeyi bulur
	 * 
	 * @param session
	 * @param mbrId üye kodu
	 * @return üye nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static MbrPortfolio getMbrPortfolio(String mbrId, String portfolioCode, String portfolioDesc) throws KSPException {
		try {
			MbrPortfolio mbrPortfolio = null;

			Session session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("from MbrPortfolio as mp where mp.member.mbrId = :mbrId ");
			if (!"".equals(portfolioCode))
				queryBuilder.append(" and mp.portfolioCode = :portfolioCode ");

			if (!"".equals(portfolioDesc))
				queryBuilder.append(" and mp.portfolioDesc = :portfolioDesc ");

			Query<MbrPortfolio> query = session.createQuery(queryBuilder.toString());

			query.setParameter(QUERY_PARAM_MBR_ID, mbrId);
			if (!"".equals(portfolioCode))
				query.setParameter("portfolioCode", portfolioCode);
			if (!"".equals(portfolioDesc))
				query.setParameter("portfolioDesc", portfolioDesc);

			List<MbrPortfolio> list = query.list();
			if (!list.isEmpty()) {
				mbrPortfolio =  list.get(0);
			}
			return mbrPortfolio;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	/**
	 * Üye kodu aracılığıyla üyeyi bulur
	 * 
	 * @param session
	 * @param mbrId üye kodu
	 * @return üye nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static MbrPortfolio getMbrPortfolio(String portfolioObjid) throws KSPException {
		try {
			MbrPortfolio mbrPortfolio = null;
			Session session = HibernateUtil.getSession();
			String sqlStr = "from MbrPortfolio as mp where mp.objid = :portfolioObjid ";
			Query<MbrPortfolio> query = session.createQuery(sqlStr);

			query.setParameter("portfolioObjid", portfolioObjid);
			List<MbrPortfolio> list = query.list();
			if (!list.isEmpty()) {
				mbrPortfolio =  list.get(0);
			}

			return mbrPortfolio;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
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
	 * @param errCode
	 * @param msgOid
	 * @param purpose
	 * @param sendRef
	 * @param sendMember
	 * @param spNotif SP, gonderilirse SP ile notification yapar.
	 * @throws KSPException
	 */
	public static void callNotificationMakeNotification(SP spNotif, String errCode, String msgType, String msgOid, String purpose, String sendRef,
			String sendMember) throws KSPException {
		spNotif.put(PARAM_KEY_ERROR_CODE, errCode);
		spNotif.put(PARAM_KEY_TYPE, msgType);
		spNotif.put(PARAM_KEY_PURPOSE, purpose);
		spNotif.put(PARAM_KEY_MESSAGE_OID, msgOid);
		spNotif.put(PARAM_KEY_SENDER_MEMBER, sendMember);
		spNotif.put(PARAM_KEY_SENDER_REFERENCE, sendRef);
		spNotif.put(PARAM_KEY_ORDER_INDEX, "1");
		spNotif.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		ServiceExecuter.executeInNewTx(spNotif);
	}

	/**
	 * "http://www.tcmb.gov.tr/kurlar/today.xml" sayfasından kur bilgileri online olarak alınıp sisteme kaydedildiği metot. Periyodik işlem tarafından çağrılıyor.
	 * 
	 * <p>
	 * XML formatı aşağıdaki şekildedir;
	 * 
	 * <p>
	 * &lt;Tarih_Date Tarih="07.07.2008" Date="07/07/2008"><br>
	 * &nbsp;&nbsp;&nbsp;&lt;Currency Kod="USD" CurrencyCode="USD"&gt;<br>
	 * &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&lt;Unit&gt;1&lt;/Unit&gt;<br>
	 * &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&lt;Isim&gt;AMERİKAN DOLARI&lt;/Isim&gt; <br>
	 * &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&lt;CurrencyName&gt;US DOLLAR&lt;/CurrencyName&gt;<br>
	 * &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&lt;ForexBuying&gt;1.2238&lt;/ForexBuying& gt;<br>
	 * &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&lt;ForexSelling&gt;1.2297&lt;/ForexSelling &gt;<br>
	 * &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&lt;BanknoteBuying&gt;1.2229&lt;/ BanknoteBuying&gt;<br>
	 * &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&lt;BanknoteSelling&gt;1.2315&lt;/ BanknoteSelling&gt;<br>
	 * &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&lt;CrossRateUSD&gt;1&lt;/CrossRateUSD&gt; <br>
	 * &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&lt;CrossRateOther&gt;&lt;/CrossRateOther& gt;<br>
	 * &nbsp;&nbsp;&nbsp;&lt;/Currency&gt;<br>
	 * &lt;/Tarih_Date&gt;<br>
	 *
	 * <p>
	 * XML'de sadece &lt;ForexBuying&gt;,&lt;ForexSelling&gt;, &lt;BanknoteBuying&gt; ve &lt;BanknoteSelling&gt; taglerinin bulunduğu &lt;Currency&gt; nodeları alınıyor. Aşağıdaki gibi nodelar
	 * işlenmiyor. Ayrıca XDR(Özel çekme hakları) tagi işlenmiyor.
	 * 
	 * <p>
	 * &lt;Currency Kod="BEF" CurrencyCode="BEF"&gt;<br>
	 * &nbsp;&nbsp;&nbsp;&lt;Isim&gt;BELÇİKA FRANGI&lt;/Isim&gt;<br>
	 * &nbsp;&nbsp;&nbsp;&lt;CurrencyName&gt;BELÇİKA FRANGI&lt;/CurrencyName&gt; <br>
	 * &nbsp;&nbsp;&nbsp;&lt;CrossRateEuro&gt;40.3399&lt;/CrossRateEuro&gt;<br>
	 * &lt;/Currency&gt;<br>
	 * 
	 * <p>
	 * SERVICE: COMMON_INSERT_EXCHANGE_RATE_ONLINE
	 * 
	 * @param spIn input parametreleri
	 * @return spOut output parametreleri
	 * @throws KSPException
	 */
	@SuppressWarnings("rawtypes")
	@MksService(serviceName = MksServiceEnum.COMMON_INSERT_EXCHANGE_RATE_ONLINE)
	public SP insertExchangeRateOnline(SP spIn) throws KSPException {
		Session session = null;
		String msgIdOid = "";
		HttpsURLConnection httpConnection = null;
		SP spNotif = new SP();
		spNotif.putAll(spIn);
		SP spOut = new SP();
		int orderSum = 0;
		try {
			session = HibernateUtil.getSession();
			msgIdOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);
			String xmlURL = "";
			String xmlURL2 = "";

			MKKDateTime today;

			if (spIn.existsAndNotBlank(PARAM_KEY_CURRENCY_DATE)) {
				String currencyDate = spIn.getAsString(PARAM_KEY_CURRENCY_DATE);
				String [] currDate = (new MKKDateTime(currencyDate).toDateString(";")).split(";");
				String day = currDate[0];
				String month = currDate[1];
				String year = currDate[2];
				xmlURL = CacheUtil.getGeneralParamByKeyCode(EXCH_RATE_CURRENT_DATE_XML_URL, "https://www.tcmb.gov.tr/kurlar/").getKeyValue() + year + month + "/" + day + month + year + ".xml";
				xmlURL2 = CacheUtil.getGeneralParamByKeyCode(EXCH_RATE_CURRENT_DATE_XML_URL2, "https://www.tcmb.gov.tr/bilgiamackur/").getKeyValue() + year + month + "/" + day + month + year + ".xml";
				today = new MKKDateTime(currencyDate);
			}
			else {
				xmlURL = CacheUtil.getGeneralParamByKeyCode(EXCH_RATE_XML_URL, "http://www.tcmb.gov.tr/kurlar/today.xml").getKeyValue();
				xmlURL2 = CacheUtil.getGeneralParamByKeyCode(EXCH_RATE_XML_URL2, "http://www.tcmb.gov.tr/bilgiamackur/today.xml")
						.getKeyValue();
				today = new MKKDateTime(true);
			}

			// --------------------------------------------------------------------------
			// Batch tarafından yaratılan kayıt yoksa kur ekleme işlemi yapılır.
			// --------------------------------------------------------------------------
			if (hasExchangeRateLog(today.toString(), SS60_PURPOSE_NEW_ONLINE)) {
				throw new KSPException(TM700_errorCode,
						"Batch tarafından yapılmış güncel tarihli kur giriş kaydı var. Kur giriş işlemi yapılmayacak.");
				// ---------------------------------------------------------------------------
				// Batch tarafından oluşturulmuş kayıt varsa mail atılmayacak
				// !!!!
				// ---------------------------------------------------------------------------
			}
			else {

				// --------------------------------------------------------------------------
				// Ekrandan yapılan giriş işlemi yoluyla yaratılan kayıt yoksa
				// kur ekleme işlemi yapılır.
				// --------------------------------------------------------------------------
				if (hasManuelExchangeRateLog(today.toString())) {
					throw new KSPException(TM701_errorCode, "Kur bilgisi manuel olarak önceden girilmiştir. İşlem yapılmayacak.");
				}
				else {
					SP saveCurrencySP = new SP();

					if (SettlementCalendarUtil.isSettlementDateDefined(today.toString(), MICS_XIST, HISSE_SENEDI_PIYASASI)) {
						XmlUtil xmlUtil = new XmlUtil();
						httpConnection = HttpUtil.getURLConnection(xmlURL, "");
						Document document = xmlUtil.read(httpConnection.getInputStream());

						// Dosyada tanımlı currency date çekilip MKKDate formatına
						// dönüştürülür
						String currDate = document.selectSingleNode(ATTR_DATE).getText();
						String fCurrDate = MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseDateDotFormattedString(currDate));
						
						// Resmi iş günü için ilgili işlemler yapılır
						// Dosya tarihi güncel tarih ise dosya üzerinde işlem
						// yapılır.
						if (MKKDateTimeUtil.isEqualsDate(today, new MKKDateTime(fCurrDate))) {
							Iterator itCurr = document.selectNodes(NODE_CURRENCY).iterator();
							Node nodeCurr;
							StringBuilder logStr = new StringBuilder();
							
							boolean currInsertDone = false;							
							while (itCurr.hasNext()) {
								nodeCurr = (Node) itCurr.next();
								orderSum++;
								if (null != nodeCurr.selectSingleNode(NODE_FOREX_BUYING) && null != nodeCurr.selectSingleNode(NODE_FOREX_SELLING)
										&& null != nodeCurr.selectSingleNode(NODE_BANKNOTE_BUYING)
										&& null != nodeCurr.selectSingleNode(NODE_BANKNOTE_SELLING)) {

									String currencyCode = nodeCurr.valueOf(ATTR_CURRENCY_KOD);

									if (!"XDR".equals(currencyCode)) {
										String currencyName = nodeCurr.selectSingleNode(NODE_CURRENCY_NAME).getText();
										BigDecimal forexBuying = null;
										BigDecimal forexSelling = null;
										BigDecimal banknoteBuying = null;
										BigDecimal banknoteSelling = null;

										logStr.append("CurrencyCode: " + currencyCode + "\n");
										logStr.append("CurrencyName: " + currencyName + "\n");

										if (null != nodeCurr.selectSingleNode(NODE_FOREX_BUYING)
												&& !"".equals(nodeCurr.selectSingleNode(NODE_FOREX_BUYING).getText())) {
											forexBuying = convertBigDecimal(nodeCurr.selectSingleNode(NODE_FOREX_BUYING).getText());
											logStr.append("ForexBuying: " + forexBuying + "\n");
										}
										if (null != nodeCurr.selectSingleNode(NODE_FOREX_SELLING)
												&& !"".equals(nodeCurr.selectSingleNode(NODE_FOREX_SELLING).getText())) {
											forexSelling = convertBigDecimal(nodeCurr.selectSingleNode(NODE_FOREX_SELLING).getText());
											logStr.append("ForexSelling: " + forexSelling + "\n");
										}
										if (null != nodeCurr.selectSingleNode(NODE_BANKNOTE_BUYING)
												&& !"".equals(nodeCurr.selectSingleNode(NODE_BANKNOTE_BUYING).getText())) {
											banknoteBuying = convertBigDecimal(nodeCurr.selectSingleNode(NODE_BANKNOTE_BUYING).getText());
											logStr.append("BanknoteBuying: " + banknoteBuying + "\n");
										}
										if (null != nodeCurr.selectSingleNode(NODE_BANKNOTE_SELLING)
												&& !"".equals(nodeCurr.selectSingleNode(NODE_BANKNOTE_SELLING).getText())) {
											banknoteSelling = convertBigDecimal(nodeCurr.selectSingleNode(NODE_BANKNOTE_SELLING).getText());
											logStr.append("BanknoteSelling: " + banknoteSelling + "\n");
										}

										MkkLogger.log(MkkLevel.INFO, logStr.toString());
										logStr.setLength(0);

										saveCurrencySP.clear();
										saveCurrencySP.put(PARAM_KEY_CURRENCY_CODE,     currencyCode);
										saveCurrencySP.put(PARAM_KEY_F_CURR_DATE,       fCurrDate);
										saveCurrencySP.put(PARAM_KEY_FOREX_BUYING,      forexBuying     !=null ? forexBuying.toString()    : "");
										saveCurrencySP.put(PARAM_KEY_FOREX_SELLING,     forexSelling    !=null ? forexSelling.toString()   : "");
										saveCurrencySP.put(PARAM_KEY_BANK_NOTE_BUYING,  banknoteBuying  !=null ? banknoteBuying.toString() : "");
										saveCurrencySP.put(PARAM_KEY_BANK_NOTE_SELLING, banknoteSelling !=null ? banknoteSelling.toString(): "");
										saveCurrencySP.put(PARAM_KEY_MSG_ID_OID,        msgIdOid);
										saveCurrencySP.setServiceName(MksServiceEnum.COMMON_PROCESS_ADD_EXCHANGE_RATES_AND_EXCHANGE_RATE_LOGS);
										ServiceExecuter.execute(saveCurrencySP);
	 							 
										currInsertDone = true;
									}
								}
							}

							if (currInsertDone) {
								// Kur giriş işlemi olduğu taktirde
								// bildirim/mail bildirimi işlemlerini yap
								session.flush();
								spNotif.put(PARAM_KEY_IS_WEEKDAY, "T");
							}
						}
						else {
							// Dosya tarihi güncel tarih değil, dosya üzerinde
							// işlem yapılmayacak.
							spNotif.put(PARAM_KEY_CURRENCY_DATE, currDate);
							throw new KSPException(TM699_errorCode,
									"Kur bilgileri güncel değil. İşlem yapılmayacak. İşlemin manuel olarak yapılması gerekmektedir.");
						}

						// bilgiamac
						httpConnection = HttpUtil.getURLConnection(xmlURL2, "");
						document = xmlUtil.read(httpConnection.getInputStream());
						// ---------------------------------------------------------------------
						// Dosyada tanımlı currency date çekilip MKKDate
						// formatına dönüştürülür
						// ---------------------------------------------------------------------
						currDate = document.selectSingleNode(ATTR_DATE).getText();
						fCurrDate = MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseDateDotFormattedString(currDate));

						// Resmi iş günü için ilgili işlemler yapılır
						// Dosya tarihi güncel tarih ise dosya üzerinde işlem
						// yapılır.
						if (MKKDateTimeUtil.isEqualsDate(today, new MKKDateTime(fCurrDate))) {
							Iterator itCurr = document.selectNodes(NODE_CURRENCY).iterator();
							Node nodeCurr;
							
							StringBuilder logStr = new StringBuilder();
							boolean currInsertDone = false;

							while (itCurr.hasNext()) {
								nodeCurr = (Node) itCurr.next();
								orderSum++;
								if (null != nodeCurr.selectSingleNode(NODE_EXCHANGE_RATE)) {

									String currencyCode = nodeCurr.valueOf(ATTR_CURRENCY_KOD);

									if (!"XDR".equals(currencyCode)) {
										String currencyName = nodeCurr.selectSingleNode(NODE_CURRENCY_NAME).getText();
										BigDecimal exchangeRate = null;

										logStr.append("CurrencyCode: " + currencyCode + "\n");
										logStr.append("CurrencyName: " + currencyName + "\n");

										if (null != nodeCurr.selectSingleNode(NODE_EXCHANGE_RATE)
												&& !"".equals(nodeCurr.selectSingleNode(NODE_EXCHANGE_RATE).getText())) {
											exchangeRate = new BigDecimal(nodeCurr.selectSingleNode(NODE_EXCHANGE_RATE).getText());
											logStr.append("ExchangeRate: " + exchangeRate + "\n");
										}

										MkkLogger.log(MkkLevel.INFO, logStr.toString());
										logStr.setLength(0);

										saveCurrencySP.clear();
										saveCurrencySP.put(PARAM_KEY_CURRENCY_CODE,     currencyCode);
										saveCurrencySP.put(PARAM_KEY_F_CURR_DATE,       fCurrDate);
										saveCurrencySP.put(PARAM_KEY_FOREX_BUYING,      exchangeRate !=null ? exchangeRate.toString(): "");
										saveCurrencySP.put(PARAM_KEY_FOREX_SELLING,     exchangeRate !=null ? exchangeRate.toString(): "");
										saveCurrencySP.put(PARAM_KEY_BANK_NOTE_BUYING,  exchangeRate !=null ? exchangeRate.toString(): "");
										saveCurrencySP.put(PARAM_KEY_BANK_NOTE_SELLING, exchangeRate !=null ? exchangeRate.toString(): "");
										saveCurrencySP.put(PARAM_KEY_MSG_ID_OID,        msgIdOid);
										saveCurrencySP.setServiceName(MksServiceEnum.COMMON_PROCESS_ADD_EXCHANGE_RATES_AND_EXCHANGE_RATE_LOGS);
										ServiceExecuter.execute(saveCurrencySP);
										
										currInsertDone = true;
									}
								}
							}

							if (currInsertDone) {
								// Kur giriş işlemi olduğu taktirde
								// bildirim/mail bildirimi işlemlerini yap
								session.flush();
								spNotif.put(PARAM_KEY_IS_WEEKDAY, "T");
							}
						}
						else {
							// Dosya tarihi güncel tarih değil, dosya üzerinde
							// işlem yapılmayacak.
							spNotif.put(PARAM_KEY_CURRENCY_DATE, currDate);
							throw new KSPException(TM699_errorCode,
									"Kur bilgileri güncel değil. İşlem yapılmayacak. İşlemin manuel olarak yapılması gerekmektedir.");
						}
						callNotificationMakeNotification(spNotif, ErrorConstants._0000_errorCode, BATCH_MSG_TYPE, msgIdOid,
								SS60_PURPOSE_NEW_ONLINE, "", MKK_CODE);

					}
					else {
						// Resmi iş günü değil. Bir önceki resmi gün bulunup o gün yaratılan kur girişleri kopyalanır.
						String todayBef = SettlementCalendarUtil.getExchTranDateFirstBefore(today.toString(), MICS_XIST, HISSE_SENEDI_PIYASASI);

						List<ExchangeRate> list = getExchangeRateList("", todayBef);
						ExchangeRate exchRate;
						boolean currInsertDone = false;

						for (int i = 0; i < list.size(); i++) {
							exchRate = list.get(i);
							orderSum++;
							String currencyCode = exchRate.getCurrency().getCurrencyCode();
							BigDecimal banknoteBuying = exchRate.getBanknoteBuying();
							BigDecimal banknoteSelling = exchRate.getBanknoteSelling();
							BigDecimal forexBuying = exchRate.getForexBuying();
							BigDecimal forexSelling = exchRate.getForexSelling();
							
							saveCurrencySP.clear();
							saveCurrencySP.put(PARAM_KEY_CURRENCY_CODE,     currencyCode);
							saveCurrencySP.put(PARAM_KEY_F_CURR_DATE,       today.toString());
							saveCurrencySP.put(PARAM_KEY_FOREX_BUYING,      forexBuying     !=null ? forexBuying.toString()    : "");
							saveCurrencySP.put(PARAM_KEY_FOREX_SELLING,     forexSelling    !=null ? forexSelling.toString()   : "");
							saveCurrencySP.put(PARAM_KEY_BANK_NOTE_BUYING,  banknoteBuying  !=null ? banknoteBuying.toString() : "");
							saveCurrencySP.put(PARAM_KEY_BANK_NOTE_SELLING, banknoteSelling !=null ? banknoteSelling.toString(): "");
							saveCurrencySP.put(PARAM_KEY_MSG_ID_OID,        msgIdOid);
							saveCurrencySP.setServiceName(MksServiceEnum.COMMON_PROCESS_ADD_EXCHANGE_RATES_AND_EXCHANGE_RATE_LOGS);
							ServiceExecuter.execute(saveCurrencySP);
							
							currInsertDone = true;
						}
						if (currInsertDone) {
							// Kur giriş işlemi olduğu taktirde bildirim/mail
							// bildirimi işlemlerini yap
							session.flush();
							spNotif.put(PARAM_KEY_IS_WEEKDAY, "F");
							callNotificationMakeNotification(spNotif, ErrorConstants._0000_errorCode, BATCH_MSG_TYPE, msgIdOid, SS60_PURPOSE_NEW_ONLINE, "", MKK_CODE);
						}
					}
				}
			}
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, e);
			if (StringUtils.isNotEmpty(msgIdOid))
				callNotificationMakeNotification(spNotif, e.getCode(), BATCH_MSG_TYPE, msgIdOid, SS60_PURPOSE_NEW_ONLINE, "", MKK_CODE);

			ExceptionHandler.throwException(e);

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
			if (StringUtils.isNotEmpty(msgIdOid))
				callNotificationMakeNotification(spNotif, SYS0_errorCode, BATCH_MSG_TYPE, msgIdOid, SS60_PURPOSE_NEW_ONLINE, "", MKK_CODE);
			ExceptionHandler.throwException(e);
		}
		finally {
			if (httpConnection != null)
				httpConnection.disconnect();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spOut;
	}

	private BigDecimal convertBigDecimal(String text) {
		return new BigDecimal(text);
	}

	
	
	/**
	 * EXCHANGE_RATES ve EXCHANGE_RATE_LOGS tablolarına kayıt atılır
	 * 
	 * @param session Hibernate session
	 * @param currencyCode Döviz kuru kodu
	 * @param fCurrDate     Döviz kuru tarihi
	 * @param forexBuying Döviz Alış
	 * @param forexSelling Döviz Satış
	 * @param banknoteBuying Efektif Alış
	 * @param banknoteSelling Efektif Satış
	 * @param msgIdOid Mesaj Objidsi
	 * @throws Exception
	 */
	
	@MksService(serviceName = MksServiceEnum.COMMON_PROCESS_ADD_EXCHANGE_RATES_AND_EXCHANGE_RATE_LOGS)
	public SP saveCurrency(SP spIn) throws KSPException {
	 
		try {
			Session session = HibernateUtil.getSession();
			String currencyCode        = spIn.getAsString(PARAM_KEY_CURRENCY_CODE);
			String fCurrDate           = spIn.getAsString(PARAM_KEY_F_CURR_DATE);
			String msgIdOid            = spIn.getAsString(PARAM_KEY_MSG_ID_OID);
			
			BigDecimal forexBuying     = null;
			BigDecimal forexSelling    = null;
			BigDecimal banknoteBuying  = null;
			BigDecimal banknoteSelling = null;
			
			if(spIn.existsAndNotEmpty(PARAM_KEY_FOREX_BUYING)) {
			forexBuying =spIn.get(PARAM_KEY_FOREX_BUYING).toBigDecimal();
			}
			
			if(spIn.existsAndNotEmpty(PARAM_KEY_FOREX_SELLING)) {
			forexSelling = spIn.get(PARAM_KEY_FOREX_SELLING).toBigDecimal();
			}
			
			if(spIn.existsAndNotEmpty(PARAM_KEY_BANK_NOTE_BUYING)) {
			banknoteBuying = spIn.get(PARAM_KEY_BANK_NOTE_BUYING).toBigDecimal();
			}
			
			if(StringUtils.isNotEmpty(spIn.getAsString(PARAM_KEY_BANK_NOTE_SELLING))) {
			banknoteSelling = new BigDecimal(spIn.getAsString(PARAM_KEY_BANK_NOTE_SELLING));
			}
			
			List<ExchangeRate> exchRateList = getExchangeRateList(currencyCode, fCurrDate);
			if (exchRateList!=null && !exchRateList.isEmpty())
				throw new KSPException(ErrorConstants.TM678_errorCode, "Aynı tarih ve para birimi için daha önce EXCHANGE_RATES tablosuna girilmiş bir kayıt olmamalıdır.");
			
			Currency currency = new CurrencyModel().findByCurrencyCode(currencyCode);
			if (null == currency)
				throw new KSPException(TM170_errorCode, "Para birimi tanımlı olmalıdır. Eksik para kodu : {0}", new String[] { currencyCode });
		
			ExchangeRate newExchRate = new ExchangeRate();
			newExchRate.setCurrency(currency);
			newExchRate.setCurrencyDate(MKKDateTimeUtil.parseMKKDateFormattedString(fCurrDate));
			newExchRate.setBanknoteBuying(banknoteBuying);
			newExchRate.setBanknoteSelling(banknoteSelling);
			newExchRate.setForexBuying(forexBuying);
			newExchRate.setForexSelling(forexSelling);
			session.save(newExchRate);
			session.flush();

			insertExchangeRateLog(newExchRate, msgIdOid, null, currency, null, MKKDateTimeUtil.parseMKKDateFormattedString(fCurrDate), 
					               null, banknoteBuying, null, banknoteSelling, null, forexBuying, null, forexSelling, null, null);		
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return  new SP();
	}
	

	/**
	 * Verilen tarihe ait iletilen mesaj fonksiyonu tarafından yaratılmış kur log kaydı olup olmadığını döner
	 * 
	 * @param session Hibernate session
	 * @param currDate String formatta tarih bilgisi
	 * @param msgFunc Mesaj fonksiyonu
	 * @return boolean <code>true</code> ise log kaydı var <br>
	 *         <code>false</code> ise log kaydı yok
	 * @throws KSPException
	 */
	 
	public static boolean hasExchangeRateLog(String currDate, String msgFunc) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select erl.objid ");
			queryBuilder.append("  from ExchangeRateLog erl,  Message m, MsgFunction mf ");
			queryBuilder.append(" where erl.exchangeRate.currencyDate = to_date(:currDate,'yyyyMMdd') ");
			queryBuilder.append("   and erl.msgIdOid = m.objid ");
			queryBuilder.append("   and m.msgFunctionOid = mf.objid ");
			queryBuilder.append("   and mf.msgFunction = :msgFunc ");

			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter("currDate", currDate);
			query.setParameter("msgFunc", msgFunc);

			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return true;
	}

	/**
	 * Verilen tarihe manuel girilmiş kur log kaydı olup olmadığını döner
	 * 
	 * @param session Hibernate session
	 * @param currDate String formatta tarih bilgisi
	 * @return boolean <code>true</code> ise log kaydı var <br>
	 *         <code>false</code> ise log kaydı yok
	 * @throws KSPException
	 */
	public static boolean hasManuelExchangeRateLog(String currDate) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select erl.objid ");
			queryBuilder.append("  from ExchangeRate erl, ");
			queryBuilder.append("       SSCommonLog ss ");
			queryBuilder.append(" where erl.currencyDate = to_date(:currDate,'yyyyMMdd') ");
			queryBuilder.append("   and erl.objid = ss.updatedRowOid ");

			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter("currDate", currDate);

			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return true;
	}

	/**
	 * Döviz kuru kaydının logunu oluşturur
	 * 
	 * @throws KSPException
	 */
	public static void insertExchangeRateLog(ExchangeRate exchangeRate, String msgIdOid, Currency oldCurrency, Currency newCurrency,
			Date oldCurrencyDate, Date newCurrencyDate, BigDecimal oldBanknoteBuying, BigDecimal newBanknoteBuying,
			BigDecimal oldBanknoteSelling, BigDecimal newBanknoteSelling, BigDecimal oldForexBuying, BigDecimal newForexBuying,
			BigDecimal oldForexSelling, BigDecimal newForexSelling, String oldRecStat, String newRecStat) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			ExchangeRateLog newExchRateLog = new ExchangeRateLog();
			newExchRateLog.setExchangeRate(exchangeRate);
			newExchRateLog.setMsgIdOid(msgIdOid);
			if (null != oldCurrency)
				newExchRateLog.setOldCurrency(oldCurrency);
			if (null != newCurrency)
				newExchRateLog.setNewCurrency(newCurrency);
			if (null != oldCurrencyDate)
				newExchRateLog.setOldCurrencyDate(oldCurrencyDate);
			if (null != newCurrencyDate)
				newExchRateLog.setNewCurrencyDate(newCurrencyDate);
			if (null != oldBanknoteBuying)
				newExchRateLog.setOldBanknoteBuying(oldBanknoteBuying);
			if (null != newBanknoteBuying)
				newExchRateLog.setNewBanknoteBuying(newBanknoteBuying);
			if (null != oldBanknoteSelling)
				newExchRateLog.setOldBanknoteSelling(oldBanknoteSelling);
			if (null != newBanknoteSelling)
				newExchRateLog.setNewBanknoteSelling(newBanknoteSelling);
			if (null != oldForexBuying)
				newExchRateLog.setOldForexBuying(oldForexBuying);
			if (null != newForexBuying)
				newExchRateLog.setNewForexBuying(newForexBuying);
			if (null != oldForexSelling)
				newExchRateLog.setOldForexSelling(oldForexSelling);
			if (null != newForexSelling)
				newExchRateLog.setNewForexSelling(newForexSelling);
			if (null != oldRecStat)
				newExchRateLog.setOldRecStat(oldRecStat);
			if (null != newRecStat)
				newExchRateLog.setNewRecStat(newRecStat);

			session.save(newExchRateLog);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}
	
	@UtilityService
	@MksService(serviceName = MksServiceEnum.COMMON_CALL_CSBAG_SERVICE)
	public SP callCsBagService(SP spIn) throws KSPException {
		try {
			boolean isNewTransaction = spIn.get(PARAM_KEY_IS_NEW_TRANSACTION).toBoolean();
			CSBag bagIn = SPUtil.copySPIntoCSBag(spIn.get(PARAM_KEY_CSBAG).toSP());
			CSBag outBag = isNewTransaction ? CSCaller.callWithNewTransaction(spIn.getAsString(PARAM_KEY_EXECUTE_SERVICE_NAME), bagIn) : CSCaller.call(spIn.getAsString(PARAM_KEY_EXECUTE_SERVICE_NAME), bagIn);
			return SPUtil.copyCSBagToSP(outBag);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}
	
	@MksService(serviceName = MksServiceEnum.COMMON_PROCESS_IS_ENTRY_RECORD_EXISTS)
	public SP isEntryRecordExists(SP spIn) throws KSPException {
		SP sp = new SP();
		Connection connection = null;
		PreparedStatement prepareStatement = null;
		ResultSet resultSet = null;
		try {

			String processDefOid = spIn.getAsString(PARAM_KEY_PROCESS_DEF_OID);
			String paramKeyCode = spIn.getAsString(PARAM_KEY_CODE);
			String paramValue = spIn.getAsString(PARAM_KEY_VALUE);

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT 1");
			queryBuilder.append("  FROM CP_PROCESS_ENTRIES E,  CP_STEP_DEFINITIONS SD");
			queryBuilder.append(" WHERE E.STEP_DEF_OID = SD.OBJID");
			queryBuilder.append("   AND SD.PROCESS_DEF_OID = ?");
			queryBuilder.append("   AND E.OP_STAT = ?");
			queryBuilder.append("   AND E.UPDATED_XML_CONTENT.EXTRACT('//SP/" + paramKeyCode + "/text()').getStringVal() = ?");

			SP querySP = new SP();
			querySP.put(PARAM_KEY_SQL_STR, queryBuilder.toString());
			querySP.put(PARAMS, 0, "-1", processDefOid);
			querySP.put(PARAMS, 1, "-1", KSPConstants.OP_STAT_GIRIS);
			querySP.put(PARAMS, 2, "-1", paramValue);

			connection = JdbcUtil.getConnection(KSPConstants.MKKDS);
			prepareStatement = JdbcUtil.prepareStatement(connection, querySP);

			resultSet = prepareStatement.executeQuery();

			sp.put(PARAM_KEY_IS_ENTRY_RECORD_EXISTS, resultSet.next());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.closeAll(connection, prepareStatement, resultSet);
		}
		return sp;
	}
}