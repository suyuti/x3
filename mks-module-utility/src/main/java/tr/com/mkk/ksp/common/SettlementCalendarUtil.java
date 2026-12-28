package tr.com.mkk.ksp.common;

import java.sql.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.annotations.UtilityService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.trade.orm.SettlementCalender;

/**
 * Takas tarihleri destek servisleri.
 * 
 * @author msurav
 */
@Component(name = MksComponent.Common)
public final class SettlementCalendarUtil {

	/**
	 * Verilen borsa işlem tarihi, borsa ve market için Takas tarihini döner.
	 * 
	 * @param exchTranDate
	 * @param mic
	 * @param xmarketCode
	 * 
	 * @return
	 * @throws KSPException
	 */
	public static String getSettlementDate(String exchTranDate, String mic, String xmarketCode) throws KSPException {
		SettlementCalender settlementCalender = getSettlementCalenderByExchTranDate(exchTranDate, mic, xmarketCode);
		if (settlementCalender != null)
			return settlementCalender.getSettlementDate();

		return "";
	}

	/**
	 * Verilen takas tarihi, borsa ve market icin borsa işlem tarihini döner.
	 * 
	 * @param settlementDate
	 * @param mic
	 * @param xMarketCode
	 * @return
	 * @throws KSPException
	 */
	public static String getExchTranDate(String settlementDate, String mic, String xMarketCode) throws KSPException {
		List<SettlementCalender> settlementCalenderList = getSettlementCalenderBySettlementDate(settlementDate, mic, xMarketCode);
		if (!settlementCalenderList.isEmpty() && settlementCalenderList.get(0) != null)
			return settlementCalenderList.get(0).getExchTranDate();

		return "";
	}

	/**
	 * Bir takas Tarihine ait birden fazla işlem tarihi olabilir. Bu durumda hepsini liste olarak donuyoruz
	 * 
	 * @param settlementDate
	 * @param mic
	 * @param xMarketCode
	 * @return
	 * @throws KSPException
	 */
	public static List<SettlementCalender> getExchTranDateList(String settlementDate, String mic, String xMarketCode) throws KSPException {
		return getSettlementCalenderBySettlementDate(settlementDate, mic, xMarketCode);
	}

	/**
	 * Verilen takas tarihinin, borsa ve market için geçerli olup olmadığını döner.
	 * 
	 * @param takasTarih
	 * @param mic
	 * @param xMarket
	 * @return
	 * @throws KSPException
	 */
	public static boolean isSettlementDateDefined(String settlementDate, String mic, String xMarketCode) throws KSPException {
		List<SettlementCalender> settlementCalenderList = getSettlementCalenderBySettlementDate(settlementDate, mic, xMarketCode);
		return (settlementCalenderList != null && settlementCalenderList.size() > 0);
	}

	/**
	 * Verilen borsa işlem tarihinin, borsa ve market için geçerli olup olmadığını döner.
	 * 
	 * @param session Hibernate session
	 * @param borsaIslemTarih Borsa işlem tarihi
	 * @param mic Mic kodu
	 * @param xMarket Piyasa kodu
	 * @return <code>true</code> borsa işlem tarihi, verilen borsa ve market kodu için geçerliyse<br>
	 *         <code>false</code> borsa işlem tarihi, verilen borsa ve market kodu için geçerli değilse
	 * @throws KSPException
	 */
	public static boolean isExchangeDateDefined(String exchTranDate, String mic, String xMarketCode) throws KSPException {
		SettlementCalender settlementCalender = getSettlementCalenderByExchTranDate(exchTranDate, mic, xMarketCode);
		return settlementCalender != null;
	}

	/**
	 * Verilen tarihe alttan en yakın takas tarihini döndürür. İşlem tarihine hiç bakmaz.
	 * 
	 * Orn : 31.1.2005 için eğer takas tarihleri listesinde bu tarihten küçük en büyük takas tarihi döndürülür. 30.1.2005 gibi. Eşitlik ele alınmaz.
	 * 
	 * @param settlementDate
	 * @param mic
	 * @param xMarketCode
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static String getSettlementDateFirstBefore(String settlementDate, String mic, String xMarketCode) throws KSPException {
		Iterator<String> iterator = null;
		String result = "";
		try {
			StringBuffer queryBuffer = new StringBuffer();
			queryBuffer.append("select max(settlementCalender.settlementDate)");
			queryBuffer.append("  from SettlementCalender settlementCalender, Xmarket xmarket, Mic mic");
			queryBuffer.append(" where mic.mic =:mic");
			queryBuffer.append("   and xmarket.xmarketCode =:xmarketCode");
			queryBuffer.append("   and settlementCalender.micOid = mic.objid");
			queryBuffer.append("   and settlementCalender.marketOid = xmarket.objid");
			queryBuffer.append("   and settlementCalender.settlementDate < TO_DATE( :settlementDate , 'YYYYMMDD')");

			Session session = HibernateUtil.getSession();
			Query<String> query = session.createQuery(queryBuffer.toString());

			query.setParameter("mic", mic);
			query.setParameter("xmarketCode", xMarketCode);
			query.setParameter("settlementDate", settlementDate);

			iterator = query.iterate();
			if (iterator.hasNext())
				result = iterator.next();
			// Takas tarihlerinin girilmediği durumda otomatik olarak t+3 atanir
			else
				result = MKKDateTimeUtil.addDays(-1).toString();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);
		}

		return result;
	}

	/**
	 * Verilen tarihe üstten en yakın takas tarihini döndürür. Takas Tarihi varsa onu dönmez ondan büyük en küçük tarihi döner. İşlem tarihine hiç bakmaz.
	 * 
	 * Orn : 1.1.2005 için eğer eğer takas tarihi 1.1.2005 var ise döndürür yoksa orn:3.1.2005 döndürür.
	 * 
	 * @param settlementDate
	 * @param mic
	 * @param xMarketCode
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static String getSettlementDateFirstAfterNotEqual(String settlementDate, String mic, String xMarketCode) throws KSPException {
		Iterator<String> iterator = null;
		String result = "";
		try {
			StringBuffer queryBuffer = new StringBuffer();
			queryBuffer.append("select min(settlementCalender.settlementDate)");
			queryBuffer.append("  from SettlementCalender settlementCalender, Xmarket xmarket, Mic mic");
			queryBuffer.append(" where mic.mic =:mic");
			queryBuffer.append("   and xmarket.xmarketCode =:xmarketCode");
			queryBuffer.append("   and settlementCalender.micOid = mic.objid");
			queryBuffer.append("   and settlementCalender.marketOid = xmarket.objid");
			queryBuffer.append("   and settlementCalender.settlementDate > TO_DATE( :settlementDate , 'YYYYMMDD')");

			Session session = HibernateUtil.getSession();
			Query<String> query = session.createQuery(queryBuffer.toString());

			query.setParameter("mic", mic);
			query.setParameter("xmarketCode", xMarketCode);
			query.setParameter("settlementDate", settlementDate);

			iterator = query.iterate();
			if (iterator.hasNext())
				result = iterator.next();
			// Takas tarihlerinin girilmediği durumda otomatik olarak t+3 atanir
			else
				result = MKKDateTimeUtil.addDays(1).toString();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);
		}

		return result;
	}

	/**
	 * Verilen tarihe üstten en yakın takas tarihini döndürür. İşlem tarihine hiç bakmaz.
	 * 
	 * Orn : 1.1.2005 için eğer eğer takas tarihi 1.1.2005 var ise döndürür yoksa orn:3.1.2005 döndürür.
	 * 
	 * @param settlementDate
	 * @param mic
	 * @param xMarketCode
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static String getSettlementDateFirstAfter(String settlementDate, String mic, String xMarketCode) throws KSPException {
		Iterator<String> iterator = null;
		String result = "";
		try {
			StringBuffer queryBuffer = new StringBuffer();
			queryBuffer.append("select min(settlementCalender.settlementDate)");
			queryBuffer.append("  from SettlementCalender settlementCalender, Xmarket xmarket, Mic mic");
			queryBuffer.append(" where mic.mic =:mic");
			queryBuffer.append("   and xmarket.xmarketCode =:xmarketCode");
			queryBuffer.append("   and settlementCalender.micOid = mic.objid");
			queryBuffer.append("   and settlementCalender.marketOid = xmarket.objid");
			queryBuffer.append("   and settlementCalender.settlementDate >= TO_DATE( :settlementDate , 'YYYYMMDD')");

			Session session = HibernateUtil.getSession();
			Query<String> query = session.createQuery(queryBuffer.toString());

			query.setParameter("mic", mic);
			query.setParameter("xmarketCode", xMarketCode);
			query.setParameter("settlementDate", settlementDate);

			iterator = query.iterate();
			if (iterator.hasNext())
				result = iterator.next();
			else
				result = MKKDateTimeUtil.addDays(1).toString();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);
		}

		return result;
	}

	/**
	 * Bugunden [dayCount] gün onceki takas tarihini döner
	 * 
	 * @param mic
	 * @param xMarketCode
	 * @param dayCount
	 * @return
	 * @throws KSPException
	 */
	public static String getSettlementDateDayBefore(String mic, String xMarketCode, int dayCount) throws KSPException {
		return getSettlementDateDayBefore((new MKKDateTime(true)).toDateString(), mic, xMarketCode, dayCount);
	}

	/**
	 * Verilen tarihten [dayCount] gün onceki takas tarihini döner
	 * 
	 * @param settlementDate
	 * @param mic
	 * @param xMarketCode
	 * @param dayCount
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static String getSettlementDateDayBefore(String settlementDate, String mic, String xMarketCode, int dayCount) throws KSPException {
		try {
			StringBuffer queryBuffer = new StringBuffer();
			queryBuffer.append("select settlementCalender");
			queryBuffer.append("  from SettlementCalender settlementCalender, Xmarket xmarket, Mic mic");
			queryBuffer.append(" where mic.mic =:mic");
			queryBuffer.append("   and xmarket.xmarketCode =:xmarketCode");
			queryBuffer.append("   and settlementCalender.micOid = mic.objid");
			queryBuffer.append("   and settlementCalender.marketOid = xmarket.objid");
			queryBuffer.append("   and settlementCalender.settlementDate <= TO_DATE( :settlementDate , 'YYYYMMDD')");
			queryBuffer.append(" order by settlementCalender.settlementDate desc");

			Session session = HibernateUtil.getSession();
			Query<SettlementCalender> query = session.createQuery(queryBuffer.toString());

			query.setParameter("mic", mic);
			query.setParameter("xmarketCode", xMarketCode);
			query.setParameter("settlementDate", settlementDate);

			List<SettlementCalender> settlementCalenderList = query.list();
			if (settlementCalenderList.size() > dayCount && settlementCalenderList.get(dayCount) != null)
				return settlementCalenderList.get(dayCount).getSettlementDate();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return "";
	}

	/**
	 * Verilen tarihten [dayCount] gün onceki takas tarihini döner (Islem Tarihine gore)
	 * 
	 * @param exchTranDate
	 * @param mic
	 * @param xMarketCode
	 * @param dayCount
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static String getSettlementDateDayBeforeByExchTranDate(String exchTranDate, String mic, String xMarketCode, int dayCount) throws KSPException {
		try {
			StringBuffer queryBuffer = new StringBuffer();
			queryBuffer.append("select settlementCalender");
			queryBuffer.append("  from SettlementCalender settlementCalender, Xmarket xmarket, Mic mic");
			queryBuffer.append(" where mic.mic =:mic");
			queryBuffer.append("   and xmarket.xmarketCode =:xmarketCode");
			queryBuffer.append("   and settlementCalender.micOid = mic.objid");
			queryBuffer.append("   and settlementCalender.marketOid = xmarket.objid");
			queryBuffer.append("   and settlementCalender.exchTranDate <= TO_DATE( :exchTranDate , 'YYYYMMDD')");
			queryBuffer.append(" order by settlementCalender.exchTranDate desc");

			Session session = HibernateUtil.getSession();
			Query<SettlementCalender> query = session.createQuery(queryBuffer.toString());

			query.setParameter("mic", mic);
			query.setParameter("xmarketCode", xMarketCode);
			query.setParameter("exchTranDate", exchTranDate);

			List<SettlementCalender> settlementCalenderList = query.list();
			if (settlementCalenderList.size() > dayCount && settlementCalenderList.get(dayCount) != null)
				return settlementCalenderList.get(dayCount).getSettlementDate();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return "";
	}

	/**
	 * Verilen tarihe üstten en yakın islem tarihini döndürür.
	 * 
	 * @param exchTranDate
	 * @param mic
	 * @param xMarketCode
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static String getExchTransDateFirstAfter(String exchTranDate, String mic, String xMarketCode) throws KSPException {
		Iterator<String> iterator = null;
		String result = null;
		try {
			StringBuffer queryBuffer = new StringBuffer();
			queryBuffer.append("select min(settlementCalender.exchTranDate)");
			queryBuffer.append("  from SettlementCalender settlementCalender, Xmarket xmarket, Mic mic");
			queryBuffer.append(" where mic.mic =:mic");
			queryBuffer.append("   and xmarket.xmarketCode =:xmarketCode");
			queryBuffer.append("   and settlementCalender.micOid = mic.objid");
			queryBuffer.append("   and settlementCalender.marketOid = xmarket.objid");
			queryBuffer.append("   and settlementCalender.exchTranDate > TO_DATE( :exchTranDate , 'YYYYMMDD')");

			Session session = HibernateUtil.getSession();
			Query<String> query = session.createQuery(queryBuffer.toString());

			query.setParameter("mic", mic);
			query.setParameter("xmarketCode", xMarketCode);
			query.setParameter("exchTranDate", exchTranDate);

			iterator = query.iterate();
			if (iterator.hasNext())
				result = iterator.next();
			// Takas tarihlerinin girilmediği durumda otomatik olarak t+3 atanir
			else
				result = MKKDateTimeUtil.addDays(1).toString();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return result;
	}

	/**
	 * Verilen borsa işlem tarihine alttan en yakın borsa işlem tarihini döndürür.
	 * 
	 * @param session Hibernate session
	 * @param exchTranDate Borsa işlem tarihi
	 * @param mic Mic kodu
	 * @param xMarket Piyasa kodu
	 * 
	 * @return MKKDate borsa işlem tarihi
	 * 
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static String getExchTranDateFirstBefore(String exchTranDate, String mic, String xMarketCode) throws KSPException {
		Iterator<String> iterator = null;
		String result = null;
		try {
			StringBuffer queryBuffer = new StringBuffer();
			queryBuffer.append("select max(settlementCalender.exchTranDate)");
			queryBuffer.append("  from SettlementCalender settlementCalender, Xmarket xmarket, Mic mic");
			queryBuffer.append(" where mic.mic =:mic");
			queryBuffer.append("   and xmarket.xmarketCode =:xmarketCode");
			queryBuffer.append("   and settlementCalender.micOid = mic.objid");
			queryBuffer.append("   and settlementCalender.marketOid = xmarket.objid");
			queryBuffer.append("   and settlementCalender.exchTranDate < TO_DATE( :exchTranDate , 'YYYYMMDD')");

			Session session = HibernateUtil.getSession();
			Query<String> query = session.createQuery(queryBuffer.toString());

			query.setParameter("mic", mic);
			query.setParameter("xmarketCode", xMarketCode);
			query.setParameter("exchTranDate", exchTranDate);

			iterator = query.iterate();
			if (iterator.hasNext())
				result = iterator.next();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return result;
	}

	public static String getHalfSettlementDate(String settlementDate, String mic, String xMarketCode) throws KSPException {
		try {
			String exchTranDate = getExchTranDate(settlementDate, mic, xMarketCode);

			if (StringUtils.isEmpty(exchTranDate)) {

				String tempSettlementDate = getSettlementDate(settlementDate, mic, xMarketCode);

				if (StringUtils.isNotEmpty(tempSettlementDate))
					return tempSettlementDate;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return "";
	}

	public static String getExchangeDateNdayBeforeAfter(String exchTranDate, String mic, String xMarketCode, String direction, int nDay) throws KSPException {
		SP spIn = new SP();
		spIn.put("DIRECTION", direction);
		spIn.put("MARKET_CODE_OID", getXmarketCodeOid(xMarketCode));
		spIn.put("EXCH_TRAN_DATE", exchTranDate);
		spIn.put("NDAY", nDay);
		spIn.setServiceName(MksServiceEnum.COMMON_GET_EXCHANGE_DATE_NDAY_BEFORE_AFTER);

		SP spOut = ServiceExecuter.execute(spIn);

		return spOut.getAsString("EXCH_TRAN_DATE");
	}

	public static String getSettlementDateNdayBeforeAfter(String settlementDate, String mic, String xMarketCode, String direction, int nDay) throws KSPException {
		SP spIn = new SP();
		spIn.put("DIRECTION", direction);
		spIn.put("MARKET", xMarketCode);
		spIn.put("SETTLEMENT_DATE", settlementDate);
		spIn.put("NDAY", nDay);
		spIn.setServiceName(MksServiceEnum.COMMON_GET_SETTLEMENT_DATE_NDAY_BEFORE_AFTER);

		SP spOut = ServiceExecuter.execute(spIn);

		return spOut.getAsString("SETTLEMENT_DATE");
	}

	@SuppressWarnings("unchecked")
	public static SettlementCalender getSettlementCalenderByExchTranDate(String exchTranDate, String mic, String xmarketCode) throws KSPException {
		Iterator<SettlementCalender> iterator = null;
		try {
			StringBuffer queryBuffer = new StringBuffer();
			queryBuffer.append("select settlementCalender");
			queryBuffer.append("  from SettlementCalender settlementCalender,  Mic mic, Xmarket xmarket");
			queryBuffer.append(" where mic.mic =:mic");
			queryBuffer.append("   and xmarket.xmarketCode =:xmarketCode");
			queryBuffer.append("   and settlementCalender.micOid = mic.objid");
			queryBuffer.append("   and settlementCalender.marketOid = xmarket.objid");
			queryBuffer.append("   and settlementCalender.exchTranDate = TO_DATE( :exchTranDate , 'YYYYMMDD')");

			Session session = HibernateUtil.getSession();
			Query<SettlementCalender> query = session.createQuery(queryBuffer.toString());

			query.setParameter("mic", mic);
			query.setParameter("xmarketCode", xmarketCode);
			query.setParameter("exchTranDate", exchTranDate);

			iterator = query.iterate();
			if (iterator.hasNext())
				return iterator.next();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iterator);
		}

		return null;
	}

	@SuppressWarnings("unchecked")
	private static List<SettlementCalender> getSettlementCalenderBySettlementDate(String settlementDate, String mic, String xmarketCode) throws KSPException {
		try {
			StringBuffer queryBuffer = new StringBuffer();
			queryBuffer.append("select settlementCalender");
			queryBuffer.append("  from SettlementCalender settlementCalender, Xmarket xmarket, Mic mic");
			queryBuffer.append(" where mic.mic =:mic");
			queryBuffer.append("   and xmarket.xmarketCode =:xmarketCode");
			queryBuffer.append("   and settlementCalender.micOid = mic.objid");
			queryBuffer.append("   and settlementCalender.marketOid = xmarket.objid");
			queryBuffer.append("   and settlementCalender.settlementDate = TO_DATE( :settlementDate , 'YYYYMMDD')");

			Session session = HibernateUtil.getSession();
			Query<SettlementCalender> query = session.createQuery(queryBuffer.toString());

			query.setParameter("mic", mic);
			query.setParameter("xmarketCode", xmarketCode);
			query.setParameter("settlementDate", settlementDate);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	private static String getXmarketCodeOid(String xMarketCode) throws KSPException {
		SP spXmarketCode = new SP();
		spXmarketCode.put("XMARKET_CODE", xMarketCode);
		spXmarketCode.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_XMARKET);
		spXmarketCode = ServiceExecuter.execute(spXmarketCode);

		return spXmarketCode.getAsString("XMARKET_OID");
	}

	// ---------------------------------------------------------------------- Remote Services ----------------------------------------------------------------------------------
	/**
	 * <b>Servis adi: </b>GET_HALF_SETTLEMENT_DATE <br>
	 * <b>Amac: </b>Verilen tarih eger yarim gun ise bu yarim gunun takas tarihini doner. Degilse EXISTS = false olarak doner <br>
	 * <b>Spec: </b> <br>
	 * <b>Input: </b>SP{DATE, MARKET} <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>spin{EXISTS, SETTLEMENT_DATE}
	 * </ul>
	 * 
	 * @param spin
	 * @return spout
	 * @throws KSPException
	 */
	@UtilityService
	@RemoteService
	@MksService(serviceName = MksServiceEnum.GET_HALF_SETTLEMENT_DATE)
	public SP getHalfSettlementDate(SP spin) throws KSPException {
		SP spOut = new SP();
		spOut.put("EXISTS", false);

		String settlementDate = spin.get("DATE").toString();
		String xMarketCode = spin.getAsString("MARKET");

		String result = getHalfSettlementDate(settlementDate, KSPConstants.MICS_XIST, xMarketCode);
		if (StringUtils.isNotEmpty(result)) {
			spOut.put("SETTLEMENT_DATE", settlementDate);
			spOut.put("EXISTS", true);
		}

		return spOut;
	}

	/**
	 * <b>Servis adi: </b>COMMON_GET_EXCHANGE_DATE_NDAY_BEFORE_AFTER <br>
	 * <b>Amac: </b>Verilen tarihten n işgünü sonraki ya da önceki iş günü tarihini SETTLEMENT_CALENDER tablosu üzerinden bulur. <br>
	 * <b>Bulunmak istenen tarih, dönüş parametresi olarak EXCH_TRAN_DATE değeri üzerinde yer alır. Bu durumda EXISTS parametresi [true] yapılır.</b> <br>
	 * İhtiyaç halinde n günlük süreçteki tüm olası iş günlere DATE_LIST üzerinden erişilebilir. <br>
	 * <b>Spec: </b> <br>
	 * <b>Input: </b>SP{DIRECTION, EXCH_TRAN_DATE, MIC} <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>spin{EXISTS, EXCH_TRAN_DATE, DATE_LIST}
	 * </ul>
	 * 
	 * @param spin
	 * @return spout
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.COMMON_GET_EXCHANGE_DATE_NDAY_BEFORE_AFTER)
	public SP getExchangeDateNdayBeforeAfter(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;

		String mic = spin.existsAndNotBlank("MIC") ? spin.getAsString("MIC") : KSPConstants.MICS_XIST;
		int nDay = spin.get("NDAY").toInteger();
		String exchTranDate = spin.getAsString("EXCH_TRAN_DATE");

		try {
			String sortDirection = "";
			String dateOperator = "";
			if (StringUtils.equals(spin.getAsString("DIRECTION"), KSPConstants.NDAY_AFTER)) {
				dateOperator = ">";
				sortDirection = "asc";
			}
			else {
				dateOperator = "<";
				sortDirection = "desc";
			}

			session = HibernateUtil.getSession();
			StringBuffer queryBuffer = new StringBuffer();
			queryBuffer.append("SELECT * FROM (");
			queryBuffer.append("				SELECT DISTINCT C.EXCH_TRAN_DATE");
			queryBuffer.append("				  FROM SETTLEMENT_CALENDER C, MICS M");
			queryBuffer.append("				 WHERE C.RECORD_STATUS = 'A'");
			queryBuffer.append("				   AND M.RECORD_STATUS = 'A'");
			queryBuffer.append("				   AND C.MIC_OID = M.OBJID");
			queryBuffer.append("				   AND M.MIC = :MIC");
			queryBuffer.append("				   AND C.XMARKET_CODE_OID = :MARKET_CODE_OID");
			queryBuffer.append("				   AND C.EXCH_TRAN_DATE ").append(dateOperator).append(" TO_DATE( :EXCH_TRAN_DATE , 'YYYYMMDD')");
			queryBuffer.append("				   ORDER BY C.EXCH_TRAN_DATE ").append(sortDirection);
			queryBuffer.append("			  )");

			Query<Date> query = session.createSQLQuery(queryBuffer.toString());

			query.setParameter("MIC", mic);
			query.setParameter("MARKET_CODE_OID", spin.getAsString("MARKET_CODE_OID"));
			query.setParameter("EXCH_TRAN_DATE", exchTranDate);
			query.setMaxResults(nDay + 1);

			List<Date> resultList = query.list();
			if (!resultList.isEmpty()) {
				spout.put("EXISTS", true);
				if (nDay == 0)
					nDay = nDay + 1;
				for (int i = 0; i < nDay; i++)
					spout.put("LIST", i, "DATE_LIST", new MKKDateTime(resultList.get(i)).toString());

				spout.put("EXCH_TRAN_DATE", spout.getAsString("LIST", nDay - 1, "DATE_LIST"));

			}
			else {
				// Tarih listesi boş
				spout.put("EXISTS", false);
				spout.put("LIST", 0, "DATE_LIST", exchTranDate);
				spout.put("EXCH_TRAN_DATE", exchTranDate);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spout;
	}

	/**
	 * <b>Servis adi: </b>COMMON_GET_SETTLEMENT_DATE_NDAY_BEFORE_AFTER <br>
	 * <b>Amac: </b>Verilen tarihten n işgünü sonraki ya da önceki iş günü tarihini bulur. <br>
	 * <b>Spec: </b> <br>
	 * <b>Input: </b>SP{SETTLEMENT_DATE,DATE_LIST,MIC} <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>spin{SETTLEMENT_DATE, DATE_LIST}
	 * </ul>
	 * 
	 * @param spin
	 * @return spout
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.COMMON_GET_SETTLEMENT_DATE_NDAY_BEFORE_AFTER)
	public SP getSettlementDateNdayBeforeAfter(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;

		String mic = spin.existsAndNotBlank("MIC") ? spin.getAsString("MIC") : KSPConstants.MICS_XIST;
		int nDay = spin.get("NDAY").toInteger();
		String settlementDate = spin.getAsString("SETTLEMENT_DATE");

		try {

			String sortDirection = "";
			String dateOperator = "";
			if (StringUtils.equals(spin.getAsString("DIRECTION"), KSPConstants.NDAY_AFTER)) {
				dateOperator = ">";
				sortDirection = "asc";
			}
			else {
				dateOperator = "<";
				sortDirection = "desc";
			}

			SP spHisseSenedi = new SP();
			spHisseSenedi.put("XMARKET_CODE", spin.getAsString("MARKET"));
			spHisseSenedi.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_XMARKET);
			spHisseSenedi = ServiceExecuter.execute(spHisseSenedi);

			String sXmarketObjid = spHisseSenedi.getAsString("XMARKET_OID");

			session = HibernateUtil.getSession();
			StringBuffer queryBuffer = new StringBuffer();
			queryBuffer.append("SELECT * FROM (");
			queryBuffer.append("				SELECT DISTINCT C.SETTLEMENT_DATE");
			queryBuffer.append("				  FROM SETTLEMENT_CALENDER C, MICS M");
			queryBuffer.append("				 WHERE C.RECORD_STATUS = 'A'");
			queryBuffer.append("				   AND M.RECORD_STATUS = 'A'");
			queryBuffer.append("				   AND C.MIC_OID = M.OBJID");
			queryBuffer.append("				   AND M.MIC = :MIC");
			queryBuffer.append("				   AND C.XMARKET_CODE_OID = :MARKET_CODE_OID");
			queryBuffer.append("				   AND C.SETTLEMENT_DATE ").append(dateOperator).append(" TO_DATE( :SETTLEMENT_DATE , 'YYYYMMDD')");
			queryBuffer.append("				   ORDER BY C.SETTLEMENT_DATE ").append(sortDirection);
			queryBuffer.append("			  )");

			Query<Date> query = session.createSQLQuery(queryBuffer.toString());

			query.setParameter("MIC", mic);
			query.setParameter("MARKET_CODE_OID", sXmarketObjid);
			query.setParameter("SETTLEMENT_DATE", settlementDate);
			query.setMaxResults(nDay + 1);

			List<Date> resultList = query.list();
			if (!resultList.isEmpty()) {
				spout.put("EXISTS", true);
				for (int i = 0; i < nDay; i++)
					spout.put("LIST", i, "DATE_LIST", new MKKDateTime(resultList.get(i)).toString());

				spout.put("SETTLEMENT_DATE", spout.getAsString("LIST", nDay - 1, "DATE_LIST"));

			}
			else {
				// Tarih listesi boş
				spout.put("EXISTS", false);
				spout.put("LIST", 0, "DATE_LIST", settlementDate);
				spout.put("SETTLEMENT_DATE", settlementDate);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spout;
	}

	/**
	 * <b>Servis adi: </b>COMMON_IS_SETTLEMENT_DATE_DEFINED <br>
	 * <b>Amac: </b>Verilen tarihin resmi iş günü olup olmadigi bilgisi doner <br>
	 * <b>Spec: </b> <br>
	 * <b>Input: </b>SP{SETTLEMENT_DATE,MARKET_CODE,MIC} <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>spin{RESULT}
	 * </ul>
	 * 
	 * @param spin
	 * @return spout
	 * @throws KSPException
	 */
	@UtilityService
	@RemoteService
	@MksService(serviceName = MksServiceEnum.COMMON_IS_SETTLEMENT_DATE_DEFINED)
	public SP isSettlementDateDefined(SP spin) throws KSPException {
		String settlementDate = spin.getAsString("SETTLEMENT_DATE");
		String mic = spin.existsAndNotBlank("MIC") ? spin.getAsString("MIC") : KSPConstants.MICS_XIST;
		String xMarketCode = spin.existsAndNotBlank("MARKET_CODE") ? spin.getAsString("MARKET_CODE") : KSPConstants.HISSE_SENEDI_PIYASASI;

		SP spout = new SP();
		spout.put("RESULT", isSettlementDateDefined(settlementDate, mic, xMarketCode));

		return spout;
	}

}