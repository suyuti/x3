package tr.com.mkk.ksp.rightusing.kap;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.rightusing.orm.RuInfoCapDecrease;
import tr.com.mkk.ksp.rightusing.orm.RuInfoDivident;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWOPrice;
import tr.com.mkk.ksp.rightusing.orm.RuInfoWithPrice;
import tr.com.mkk.ksp.rightusing.orm.SecRuSqueezeOut;

public class KAPHKUtils {

	public static HashMap<String, Object> getRuInfoDetails(String ruInfoOid) throws KSPException {
		HashMap<String, Object> rUserMap = new HashMap<String, Object>();

		try {
			Session session = HibernateUtil.getSession();
			RightUsingInfo usingInfo = session.get(RightUsingInfo.class, ruInfoOid);

			if (usingInfo.hasInfoWp()) {
				RuInfoWithPrice ruInfoWithPrice = getRuInfoDetail(ruInfoOid, RuInfoWithPrice.class);
				if (ruInfoWithPrice != null)
					rUserMap.put(RightUsingConstants.RU_INFO_DETAIL_MAP_KEY_WITH_PRICE, ruInfoWithPrice);
			}

			if (usingInfo.hasInfoWop()) {
				RuInfoWOPrice ruInfoWOPrice = getRuInfoWithoutPriceFromDividentDetail(ruInfoOid);
				if (ruInfoWOPrice != null)
					rUserMap.put(RightUsingConstants.RU_INFO_DETAIL_MAP_KEY_WITH_OUT_PRICE, ruInfoWOPrice);
			}

			if (usingInfo.hasInfoWopII()) {
				RuInfoWOPrice ruInfoWOPrice = getRuInfoWithoutPriceFromInternalResourceDetail(ruInfoOid);
				if (ruInfoWOPrice != null)
					rUserMap.put(RightUsingConstants.RU_INFO_DETAIL_MAP_KEY_WITH_OUT_PRICE_II, ruInfoWOPrice);
			}

			if (usingInfo.hasCapDecrease()) {
				RuInfoCapDecrease ruInfoCapDecrease = getRuInfoDetail(ruInfoOid, RuInfoCapDecrease.class);
				if (ruInfoCapDecrease != null)
					rUserMap.put(RightUsingConstants.RU_INFO_DETAIL_MAP_KEY_CAP_DECREASE, ruInfoCapDecrease);
			}

			if (usingInfo.hasInfoDivident()) {
				RuInfoDivident ruInfoDivident = RightUsingUtil.getRuInfoDetail(ruInfoOid, RuInfoDivident.class);
				if (ruInfoDivident != null)
					rUserMap.put(RightUsingConstants.RU_INFO_DETAIL_MAP_KEY_DIVIDENT, ruInfoDivident);
			}

			if (usingInfo.hasSqueezeOut()) {
				SecRuSqueezeOut secRuSqueezeOut = RightUsingUtil.getRuInfoDetail(ruInfoOid, SecRuSqueezeOut.class);
				if (secRuSqueezeOut != null)
					rUserMap.put(RightUsingConstants.RU_INFO_DETAIL_MAP_KEY_SQUEEZE_OUT, secRuSqueezeOut);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return rUserMap;
	}

	public static int getIsinInstallmentCount(SP spIn) throws KSPException {
		return spIn.getSize(KSPConstants.PARAM_ISIN_DETAILS);
	}

	public static SP getIsinProcessSP(SP spIn) throws KSPException {
		return getIsinProcessSP(spIn, 0);
	}

	public static SP getIsinProcessSP(SP spIn, int installmentNo) throws KSPException {
		if (spIn.existsAndNotEmpty(KSPConstants.PARAM_ISIN_DETAILS, installmentNo, KSPConstants.PARAM_ISIN_PROCESS_SP))
			return spIn.get(KSPConstants.PARAM_ISIN_DETAILS, installmentNo, KSPConstants.PARAM_ISIN_PROCESS_SP).toSP();
		else
			return null;
	}

	@SuppressWarnings("unchecked")
	public static RuInfoWOPrice getRuInfoWithoutPriceFromDividentDetail(String ruInfoOid) throws Exception {
		Session session = HibernateUtil.getSession();
		Query<RuInfoWOPrice> query = session.createQuery(
				"select ruInfoWOPrice from RuInfoWOPrice ruInfoWOPrice where ruInfoWOPrice.ruRefOid = :objid and ruInfoWOPrice.temettuRuRatio is not null and ruInfoWOPrice.otherRuRatio is null");
		query.setParameter("objid", ruInfoOid);
		Iterator<RuInfoWOPrice> ruInfoIWithoutPriceIterate = query.iterate();
		if (ruInfoIWithoutPriceIterate.hasNext())
			return ruInfoIWithoutPriceIterate.next();

		return null;
	}

	@SuppressWarnings("unchecked")
	public static RuInfoWOPrice getRuInfoWithoutPriceFromInternalResourceDetail(String ruInfoOid) throws Exception {
		Session session = HibernateUtil.getSession();
		Query<RuInfoWOPrice> query = session.createQuery(
				"select ruInfoWOPrice from RuInfoWOPrice ruInfoWOPrice where ruInfoWOPrice.ruRefOid = :objid and ruInfoWOPrice.otherRuRatio is not null and ruInfoWOPrice.temettuRuRatio is null");
		query.setParameter("objid", ruInfoOid);
		Iterator<RuInfoWOPrice> ruInfoIWithoutPriceIterate = query.iterate();
		if (ruInfoIWithoutPriceIterate.hasNext())
			return ruInfoIWithoutPriceIterate.next();

		return null;
	}

	public static List<RightUsingInfo> getRuInfoList(String isin, String kapEventId) throws KSPException {
		return getRuInfoList(isin, kapEventId, 0);
	}

	@SuppressWarnings("unchecked")
	public static List<RightUsingInfo> getRuInfoList(String isin, String kapEventId, int installmentNo) throws KSPException {
		try {
			String queryStr = "select ruInfo from RightUsingInfo ruInfo, IsinsMic im  where ruInfo.isinMicOid=im.objid and ruInfo.kapEventId =:kapEventId ";

			if (StringUtils.isNotEmpty(isin))
				queryStr += "and im.isin.isin=:isin ";

			if (installmentNo > 0)
				queryStr += "and ruInfo.installmentNo = :installmentNo";

			Session session = HibernateUtil.getSession();
			Query<RightUsingInfo> query = session.createQuery(queryStr);

			query.setParameter("kapEventId", kapEventId);

			if (StringUtils.isNotEmpty(isin))
				query.setParameter("isin", isin);

			if (installmentNo > 0)
				query.setParameter("installmentNo", installmentNo);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public static RightUsingInfo getRuInfo(String isin, String kapEventId) throws KSPException {
		List<RightUsingInfo> ruInfoList = getRuInfoList(isin, kapEventId);
		if (!ruInfoList.isEmpty())
			return ruInfoList.get(0);

		return null;
	}

	@SuppressWarnings("unchecked")
	public static BigDecimal getMinPreemptiveCouponNo(String isin) throws Exception {
		Session session = HibernateUtil.getSession();
		Query<BigDecimal> query = session
		        .createQuery("select min(deno.preemptiveCouponno) from Denomination as deno, IsinsMic as isinMic where deno.isin=isinMic.isin.objid and isinMic.isin.isin =:isin ");
		query.setParameter("isin", isin);

		Iterator<BigDecimal> minCouponNosIter = query.iterate();
		if (minCouponNosIter.hasNext())
			return minCouponNosIter.next();

		return BigDecimal.ZERO;
	}

	@SuppressWarnings("unchecked")
	public static BigDecimal getMinDividentCouponNo(String isin) throws Exception {
		Session session = HibernateUtil.getSession();
		Query<BigDecimal> query = session
		        .createQuery("select min(deno.dividentCouponno) from Denomination as deno, IsinsMic as isinMic where deno.isin=isinMic.isin.objid and isinMic.isin.isin =:isin ");
		query.setParameter("isin", isin);

		Iterator<BigDecimal> minCouponNosIter = query.iterate();
		if (minCouponNosIter.hasNext())
			return minCouponNosIter.next();

		return BigDecimal.ZERO;
	}

	public static String getCapitalIncreaseCouponNo(String isin, String existsCouponNo) throws Exception {
		String couponNo = "";
		if (StringUtils.isNotBlank(existsCouponNo))
			couponNo = String.valueOf(Integer.parseInt(existsCouponNo.substring(0, existsCouponNo.length() - 1)) + 1);
		else
			couponNo = String.valueOf(KAPHKUtils.getMinPreemptiveCouponNo(isin));

		return (couponNo += "R");
	}

	public static <T> T getRuInfoDetail(String ruRefOid, Class<T> clazz) throws DaoException {
		List<T> list = getRuInfoDetails(ruRefOid, clazz);
		if (list.size() > 0)
			return list.get(0);

		return null;
	}

	@SuppressWarnings("unchecked")
	public static <T> List<T> getRuInfoDetails(String ruRefOid, Class<T> clazz) throws DaoException {
		Query ruInfoDetail = HibernateUtil.getSession().createQuery("select ruInfoDetail from " + clazz.getName() + " ruInfoDetail where ruInfoDetail.ruRefOid=:ruRefOid");
		ruInfoDetail.setParameter("ruRefOid", ruRefOid);

		return (List<T>) ruInfoDetail.list();
	}
}