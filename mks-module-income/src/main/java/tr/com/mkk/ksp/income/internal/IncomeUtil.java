/*
 * Created on Jul 22, 2004
 *
 */
package tr.com.mkk.ksp.income.internal;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.ksp.income.orm.IncomeDef;
import tr.com.mkk.ksp.income.orm.IncomeExemptIsinMicEntry;
import tr.com.mkk.ksp.income.orm.IncomeSegDetail;
import tr.com.mkk.ksp.income.orm.IncomeSegment;
import tr.com.mkk.ksp.income.orm.IncomeSegmentEntry;
import tr.com.mkk.ksp.income.orm.IncomeTransferControl;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.member.orm.MemberClass;
import tr.com.mkk.ksp.member.orm.MemberType;
import tr.com.mkk.ksp.securities.orm.IsinsMic;

/**
 * Gelir modülü ile ilgli diğer modullerin dışardan çağırabileceği servislerin tanımlandığı sınıf
 */
@Component(name = MksComponent.Income)
public class IncomeUtil {

	/**
	 * 
	 * @param currOid
	 * @return
	 */
	public static String getCurrCode(String currOid) {
		Currency curr = (Currency) CacheHelper.getCacheByOid(currOid, Currency.class);
		return curr != null ? curr.getCurrencyCode() : "";
	}

	/**
	 * 
	 * @param currOid
	 * @return
	 */
	public static String getCurrDesc(String currOid) {

		Currency curr = (Currency) CacheHelper.getCacheByOid(currOid, Currency.class);

		return curr != null ? curr.getCurrencyDesc() : "";
	}

	/**
	 * 
	 * @param currCode
	 * @return
	 */
	public static String getCurrOid(String currCode) {

		Currency curr = new CurrencyModel().findByCurrencyCode(currCode);

		return curr != null ? curr.getObjid() : "";
	}

	/**
	 * gelir dilimi gelirdilimi oid ile bulunur
	 * 
	 * @param incomeSegOid
	 * @return
	 */
	public static String getIncomeSegment(String incomeSegOid) {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			IncomeSegment incomeSegment = session.get(IncomeSegment.class, incomeSegOid);
			return incomeSegment.getSegmentCode();
		}
		catch (Exception e) {
			return null;
		}
		finally {

		}
	}

	/**
	 * Üye sınıf kodu bulunur
	 * 
	 * @param classOid
	 * @return
	 */
	public static String getMbrClassCode(String classOid) throws Exception {
		if (classOid == null)
			return "";
		if (classOid.equals("H")) // Hepsi demek
			return "H";
		SP spIn = new SP();
		spIn.put("OID", classOid);
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_CLASS);
		try {
			spIn = ServiceExecuter.execute(spIn);
			return spIn.getAsString("MBR_CLASS_CODE");
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		return "";
	}

	/**
	 * 
	 * @param classCode
	 * @return
	 */
	public static String getMbrClassOid(String classCode) throws Exception {
		if (classCode.equals("H")) // Hepsi demek
			return "H";
		SP spIn = new SP();
		spIn.put("MEMBER_CLASS_CODE", classCode);
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_CLASS);
		try {
			spIn = ServiceExecuter.execute(spIn);
			return spIn.getAsString("MBR_CLASS_OID");
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		return "";
	}

	/**
	 * Üye kodu bulunur
	 * 
	 * @param typeOid
	 * @return
	 */
	public static String getMbrTypeCode(String typeOid) throws Exception {
		if (typeOid.equals("H")) // Hepsi demek
			return "H";
		SP spIn = new SP();
		spIn.put("OID", typeOid);
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_TYPE);
		try {
			spIn = ServiceExecuter.execute(spIn);
			return spIn.getAsString("MEMBER_TYPES", 0, "MBR_TYPE_CODE");
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		return "";
	}

	/**
	 * 
	 * @param typeCode
	 * @return
	 */
	public static String getMbrTypeOid(String typeCode) throws Exception {
		if (typeCode.equals("H")) // Hepsi demek
			return "H";
		SP spIn = new SP();
		spIn.put("MEMBER_TYPE_CODE", typeCode);
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_TYPE);
		try {
			spIn = ServiceExecuter.execute(spIn);
			return spIn.getAsString("MEMBER_TYPES", 0, "MBR_TYPE_OID");
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		return "";
	}

	public static SP call_ACCOUNT_GET_MEMBER(String mbrId, String mbrOid) throws KSPException {
		SP outSp = null;
		try {
			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			if (StringUtils.isNotEmpty(mbrId))
				temp.put("MEMBER_ID", mbrId);
			else if (StringUtils.isNotEmpty(mbrOid))
				temp.put("OID", mbrOid);
			outSp = ServiceExecuter.execute(temp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}

	/**
	 * 
	 * @param csdAccIdOid
	 * @return mbrAccNo ergul
	 */
	public static String getMbrAccNo(String csdAccIdOid) throws Exception {
		SP spIn = new SP();
		spIn.put("OID", csdAccIdOid);
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		try {
			spIn = ServiceExecuter.execute(spIn);
			return spIn.getAsString("ACC_NO");
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		return "";
	}

	/**
	 * 
	 * @param csdAccIdOid
	 * @return mbrId ergul
	 */
	public static String getMbrId(String csdAccIdOid) throws Exception {
		SP spIn = new SP();
		spIn.put("OID", csdAccIdOid);
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		try {
			spIn = ServiceExecuter.execute(spIn);
			return spIn.getAsString("MEMBER_ID");
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		return "";
	}

	/**
	 * 
	 * @param csdAccIdOid
	 * @return MbrIdOid ergul
	 */
	public static String getMbrOid(String csdAccIdOid) throws Exception {
		SP spIn = new SP();
		spIn.put("OID", csdAccIdOid);
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		try {
			spIn = ServiceExecuter.execute(spIn);
			return spIn.getAsString("MEMBER_ID_OID");
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		return "";
	}

	/**
	 * ergul output ACC_OID
	 * 
	 * @param mbrIdOid,accNo
	 * @return
	 */
	public static String getcsdAccIdOid(String mbrIdOid, String accNo) throws Exception {
		SP spIn = new SP();
		spIn.put("MEMBER_OID", mbrIdOid);
		spIn.put("ACC_NO", accNo);
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		try {
			spIn = ServiceExecuter.execute(spIn);
			return spIn.getAsString("ACC_OID");
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		return "";
	}






	public static SP getAllIncomeDefOid() throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select id from IncomeDef id");
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				IncomeDef incomeDef = (IncomeDef) list.get(i);
				spout.put("LIST", i, "INCOME_DEF_OID", incomeDef.getObjid());
				spout.put("LIST", i, "GELIR_KODU", incomeDef.getIncomeCode());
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
	 * Gelir tanım oid sine göre , gelirtanım kodunu bulunur
	 * 
	 * @param incomeCodeOid
	 * @return
	 * @author ergül
	 * 
	 */
	public static String getIncomeDefCode(String incomeCodeOid) {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select id from IncomeDef as id where id.objid=:incomeCodeOid");
			query.setParameter("incomeCodeOid", incomeCodeOid);
			Iterator it = query.iterate();
			IncomeDef incomeDef = (IncomeDef) it.next();
			return incomeDef.getIncomeCode();
		}
		catch (Exception e) {
			return null;
		}
		finally {

		}
	}

	public static String getIncomeDefOid(String incomeCode) {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select id from IncomeDef as id where id.objid=:incomeCode");
			query.setParameter("incomeCode", incomeCode);
			Iterator it = query.iterate();
			IncomeDef incomeDef = (IncomeDef) it.next();
			return incomeDef.getObjid();
		}
		catch (Exception e) {
			return null;
		}
		finally {

		}
	}

	/**
	 * Gelir tanım oid sine göre , gelirtanım açıklamasını bulunur
	 * 
	 * @param incomeCodeOid
	 * @return
	 * @author ergül
	 * 
	 */
	public static String getIncomeDefDesc(String incomeCodeOid) {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select id from IncomeDef as id where id.objid=:incomeCodeOid");
			query.setParameter("incomeCodeOid", incomeCodeOid);
			Iterator it = query.iterate();
			IncomeDef incomeDef = (IncomeDef) it.next();
			return incomeDef.getIncomeDesc();
		}
		catch (Exception e) {
			return null;
		}
		finally {

		}
	}

	/**
	 * 
	 * @param accClassCode
	 * @return
	 */
	public static String getAccClassOid(String accClassCode) throws Exception {
		SP spIn = new SP();
		spIn.put("ACC_CLASS", accClassCode);
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_CLASS);
		try {
			spIn = ServiceExecuter.execute(spIn);
			return spIn.getAsString("ACC_CLASS_OID");
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		return "";
	}

	/**
	 * gelir hesaplama için kullanılacak , hesap sınıf kodu bulunur
	 * 
	 * @param accClassOid
	 * @return
	 */
	public static String getAccClassCode(String accClassOid) throws Exception {
		SP spIn = new SP();
		spIn.put("ACC_CLASS_OID", accClassOid);
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_CLASS);
		try {
			spIn = ServiceExecuter.execute(spIn);
			return spIn.getAsString("ACC_CLASS");
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		return "";
	}

	/**
	 * gelir hesaplama için kullanılacak
	 * 
	 * @param accClassOid
	 * @return
	 */
	public static String getAccClassExp(String accClassOid) throws Exception {
		SP spIn = new SP();
		spIn.put("ACC_CLASS_OID", accClassOid);
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_CLASS);
		try {
			spIn = ServiceExecuter.execute(spIn);
			return spIn.getAsString("ACC_CLASS_DESC");
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		return "";
	}

	/**
	 * 
	 * 
	 * @param isinMicOid
	 * @return
	 */
	public static String getMicFromIsinMicOid(String isinMicOid) throws Exception {
		SP spIn = new SP();
		spIn.put("ISIN_MIC_OID", isinMicOid);
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		try {
			spIn = ServiceExecuter.execute(spIn);
			return spIn.getAsString("MIC");
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		return "";
	}

	/**
	 * 
	 * @param isinMicOid
	 * @return
	 */
	public static String getIsinFromIsinMicOid(String isinMicOid) throws Exception {
		SP spIn = new SP();
		spIn.put("ISIN_MIC_OID", isinMicOid);
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		try {
			spIn = ServiceExecuter.execute(spIn);
			return spIn.getAsString("ISIN");
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		return "";
	}

	/**
	 * 
	 * @param mic
	 * @param isin
	 * @return
	 */
	public static String getIsinMicOid(String mic, String isin) throws Exception {
		SP spIn = new SP();
		spIn.put("ISIN", isin);
		spIn.put("MIC", mic);
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		try {
			spIn = ServiceExecuter.execute(spIn);
			return spIn.getAsString("ISIN_MIC_OID");
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		return "";
	}
	
	@SuppressWarnings("unchecked")
	public static IncomeExemptIsinMicEntry getIsinMicExemptEntry(String isinMicOid, String incomeDefOid, String openCloseFlag, String opStat) throws Exception {

		StringBuilder queryBuilder = new StringBuilder();

		IncomeExemptIsinMicEntry incomeExemptIsinMicEntry = null;

		queryBuilder.append("select ieim from IncomeExemptIsinMicEntry ieim ");
		queryBuilder.append(" where ieim.incomeDef.objid=:incomeDefOid      ");
		queryBuilder.append("   and ieim.isinMicOid=:isinMicOid             ");
		queryBuilder.append("   and ieim.openCloseFlag=:openCloseFlag       ");
		queryBuilder.append("   and ieim.approveMsgIdOid is null            ");
		queryBuilder.append("   and ieim.opStat=:opStat                     ");

		Query<IncomeExemptIsinMicEntry> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
		query.setParameter("incomeDefOid",   incomeDefOid);
		query.setParameter("isinMicOid",       isinMicOid);
		query.setParameter("openCloseFlag", openCloseFlag);
		query.setParameter("opStat",               opStat);

		if (!query.list().isEmpty())
			incomeExemptIsinMicEntry = query.list().get(0);

		return incomeExemptIsinMicEntry;
	}

	/**
	 * 
	 * @param isinMicOid
	 * @param incomeDefOid
	 * @return true or false
	 * @author Bekir Ziya Karaçöl
	 */

	public static boolean isIsinMicExemptExist(String isinMicOid, String incomeDefOid, String openCloseFlag) throws Exception {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select  ieim from IncomeExemptIsinMic ieim where ieim.incomeDefOid=:incomeDefOid and ieim.isinMicOid=:isinMicOid and ieim.openCloseFlag=:openCloseFlag");
			query.setParameter("incomeDefOid", incomeDefOid);
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("openCloseFlag", openCloseFlag);
			Iterator it = query.iterate();
			if (it.hasNext())
				return true;
			HibernateUtil.closeIterator(it);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	public static boolean isIsinMicExemptEntryExist(String isinMicOid, String incomeDefOid, String openCloseFlag, String opStat) throws Exception {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select ieim from IncomeExemptIsinMicEntry ieim where ieim.incomeDef.objid=:incomeDefOid and ieim.isinMicOid=:isinMicOid and ieim.openCloseFlag=:openCloseFlag "
							+
							"and ieim.approveMsgIdOid is null and ieim.opStat=:opStat");

			query.setParameter("incomeDefOid", incomeDefOid);
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("openCloseFlag", openCloseFlag);
			query.setParameter("opStat", opStat);

			Iterator it = query.iterate();
			if (it.hasNext())
				return true;
			HibernateUtil.closeIterator(it);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	/**
	 * 
	 * @param mbrIdOid
	 * @param incomeDefOid
	 * @return true or false
	 * @author Bekir Ziya Karaçöl
	 */
	public static boolean isIncomeExemptMbrMbrClassTypeEqualsIncomeDefMbrClassType(String mbrIdOid, String incomeDefOid) throws Exception {
		Session session = null;
		try {
			String mbrMbrClassOid = "mbrClassOid";
			String mbrMbrTypeOid = "mbrTypeOid";

			String incomeDefMbrClassOid = "incomeMbrClassOid";
			String incomeDefMbrTypeOid = "incomeMbrTypeOid";

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select mbr from Member as mbr where mbr.objid=:objid");
			query.setParameter("objid", mbrIdOid);
			Iterator it = query.iterate();
			while (it.hasNext()) {
				Member mbr = (Member) it.next();
				MemberClass mbrClass = (MemberClass) mbr.getMemberClass();
				mbrMbrClassOid = mbrClass.getObjid().toString();
				MemberType mbrType = (MemberType) mbr.getMemberType();
				mbrMbrTypeOid = mbrType.getObjid().toString();
			}

			HibernateUtil.closeIterator(it);

			query = session.createQuery("select id from IncomeDef as id where id.objid=:objid");
			query.setParameter("objid", incomeDefOid);
			it = query.iterate();
			while (it.hasNext()) {
				IncomeDef id = (IncomeDef) it.next();
				incomeDefMbrClassOid = id.getMbrClassOid().toString();
				incomeDefMbrTypeOid = id.getMbrTypeOid().toString();
			}

			HibernateUtil.closeIterator(it);

			if (incomeDefMbrClassOid.equals("H") && !incomeDefMbrTypeOid.equals("H")) {
				if (mbrMbrTypeOid.equals(incomeDefMbrTypeOid))
					return true;
			}
			if (!incomeDefMbrClassOid.equals("H") && incomeDefMbrTypeOid.equals("H")) {
				if (mbrMbrClassOid.equals(incomeDefMbrClassOid))
					return true;
			}

			if (incomeDefMbrClassOid.equals("H") && incomeDefMbrTypeOid.equals("H"))
				return true;

			if ((mbrMbrClassOid.equals(incomeDefMbrClassOid)) && (mbrMbrTypeOid.equals(incomeDefMbrTypeOid)))
				return true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	/**
	 * 
	 * @param mbrIdOid
	 * @param incomeDefOid
	 * @return true or false
	 * @author Bekir Ziya Karaçöl
	 */
	public static boolean isMbrExemptExist(String mbrIdOid, String incomeDefOid, Date startDate, Date endDate) throws Exception {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session
					.createQuery("select iem from IncomeExemptMember iem where iem.incomeDefOid=:incomeDefOid and iem.mbrIdOid=:mbrIdOid" +
							(startDate != null ? " and iem.entryDate = :startDate" : "") +
							(endDate != null ? " and iem.cancelDate = :endDate" : ""));
			if (startDate != null)
				query.setParameter("startDate", startDate);
			if (endDate != null)
				query.setParameter("endDate", endDate);
			query.setParameter("incomeDefOid", incomeDefOid);
			query.setParameter("mbrIdOid", mbrIdOid);
			Iterator it = query.iterate();
			if (it.hasNext())
				return true;
			HibernateUtil.closeIterator(it);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	public static boolean isMbrExemptEntryExist(String mbrIdOid, String incomeDefOid, Date startDate, Date endDate, String opStat) throws Exception {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session
					.createQuery("select iem from IncomeExemptMemberEntry iem where iem.incomeDef.objid=:incomeDefOid and iem.mbrIdOid=:mbrIdOid " +
							"and iem.approveMsgIdOid is null and iem.opStat=:opStat " +
							(startDate != null ? " and iem.entryDate = :startDate" : "") +
							(endDate != null ? " and iem.cancelDate = :endDate" : ""));
			if (startDate != null)
				query.setParameter("startDate", startDate);
			if (endDate != null)
				query.setParameter("endDate", endDate);
			query.setParameter("incomeDefOid", incomeDefOid);
			query.setParameter("opStat", opStat);
			query.setParameter("mbrIdOid", mbrIdOid);
			Iterator it = query.iterate();
			if (it.hasNext())
				return true;
			HibernateUtil.closeIterator(it);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	/**
	 * 
	 * @param mbrIdOid
	 * @param incomeDefOid
	 * @return true or false
	 * @author Bekir Ziya Karaçöl
	 */
	public static boolean isAccClassExemptExist(String accClassOid, String incomeDefOid) throws Exception {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select ieac from IncomeExemptAccClass  ieac where ieac.incomeDefOid=:incomeDefOid and ieac.accClassOid=:accClassOid");
			query.setParameter("incomeDefOid", incomeDefOid);
			query.setParameter("accClassOid", accClassOid);
			Iterator it = query.iterate();
			if (it.hasNext())
				return true;
			HibernateUtil.closeIterator(it);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	public static boolean isAccClassExemptEntryExist(String accClassOid, String incomeDefOid, String opStat) throws Exception {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select ieac from IncomeExemptAccClassEntry  ieac where ieac.incomeDef.objid=:incomeDefOid and ieac.accClassOid=:accClassOid " +
							"and ieac.approveMsgIdOid is null and ieac.opStat=:opStat ");
			query.setParameter("incomeDefOid", incomeDefOid);
			query.setParameter("accClassOid", accClassOid);
			query.setParameter("opStat", opStat);
			Iterator it = query.iterate();
			if (it.hasNext())
				return true;
			HibernateUtil.closeIterator(it);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	/**
	 * 
	 * @param incomeDefOid
	 * @return true or false
	 * @author Bekir Ziya Karaçöl
	 */
	public static boolean isIncomeDefExist(String incomeDefOid) throws Exception {
		Session session = null;
		try {
			if (!incomeDefOid.equals("0")) {
				session = HibernateUtil.getSession();
				Query<?> query = session.createQuery("select id from IncomeDef id where id.objid=:objid ");
				query.setParameter("objid", incomeDefOid);
				Iterator it = query.iterate();
				if (it.hasNext())
					return true;
				HibernateUtil.closeIterator(it);
			}
			else
				return true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	/**
	 * 
	 * @param incomeCode
	 * @return true or false
	 * @author ergül
	 */
	public static boolean isIncomeCodeExist(String incCode) throws Exception {
		Session session = null;
		try {
			if (!incCode.equals("0")) {
				session = HibernateUtil.getSession();
				Query<?> query = session.createQuery("select id from IncomeDef id where id.objid=:objid ");
				query.setParameter("objid", incCode);
				Iterator it = query.iterate();
				if (it.hasNext())
					return true;
				HibernateUtil.closeIterator(it);
			}
			else
				return true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	/**
	 * 
	 * @param mbrIdOid
	 * @return true or false
	 * @author Bekir Ziya Karaçöl
	 */
	public static boolean isMbrExist(String mbrIdOid) throws Exception {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select mbr from Member mbr where mbr.objid=:objid ");
			query.setParameter("objid", mbrIdOid);
			Iterator it = query.iterate();
			if (it.hasNext())
				return true;
			HibernateUtil.closeIterator(it);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	/**
	 * 
	 * @param micCode
	 * @return true or false
	 * @author Bekir Ziya Karaçöl
	 */
	public static boolean isMicExist(String micCode) throws Exception {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select mic from Mic mic where mic.mic=:micCode ");
			query.setParameter("micCode", micCode);
			Iterator it = query.iterate();
			if (it.hasNext())
				return true;
			HibernateUtil.closeIterator(it);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			
		}
		return false;
	}

	/**
	 * 
	 * @param segmentCode
	 * @return true or false
	 * @author Bekir Ziya Karaçöl
	 */
	public static boolean isSegmentExist(String segmentCode) throws Exception {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select incseg from IncomeSegment incseg where incseg.segmentCode=:segmentCode ");
			query.setParameter("segmentCode", segmentCode);
			Iterator it = query.iterate();
			if (it.hasNext())
				return true;
			HibernateUtil.closeIterator(it);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	public static boolean isSegmentEntryExist(String segmentCode) throws Exception {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select incseg from IncomeSegmentEntry as incseg where incseg.segmentCode=:segmentCode and incseg.opStat in(:giris, :guncelleme, :silme)");
			query.setParameter("segmentCode", segmentCode);
			query.setParameter("giris", IncomeConstants.OP_STAT_FIRST_ENTRY);
			query.setParameter("guncelleme", IncomeConstants.OP_STAT_UPDATE_ENTRY);
			query.setParameter("silme", IncomeConstants.OP_STAT_DELETE_ENTRY);
			Iterator it = query.iterate();
			if (it.hasNext())
				return true;
			HibernateUtil.closeIterator(it);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	/**
	 * 
	 * @param segmentOid
	 * @return true or false
	 */
	public static boolean isSegmentUsedInIncomeDef(String segmentOid) throws Exception {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select id from IncomeDef id where id.incomeSegOid=:segmentOid ");
			query.setParameter("segmentOid", segmentOid);
			Iterator it = query.iterate();
			if (it.hasNext())
				return true;
			HibernateUtil.closeIterator(it);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	/**
	 * 
	 * @param segmentOid
	 * @return true or false
	 */
	public static boolean isSegmentUsedInIncomeAccCalc(String segmentOid) throws Exception {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select iac from IncomeAccountCalc as iac where iac.incomeSegOid=:segmentOid ");
			query.setParameter("segmentOid", segmentOid);
			Iterator it = query.iterate();
			if (it.hasNext())
				return true;
			HibernateUtil.closeIterator(it);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	public static void call_NOTIFICATION(SP spin,
			String errorCode, String errorDescription) throws KSPException {

		SP spNotification = new SP();

		spNotification
				.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put("ERROR_CODE", errorCode);
		spNotification.put("ERROR_DETAILS", errorDescription);

		ServiceExecuter.execute(spNotification);

	}

	/**
	 * 
	 * @param isinCode
	 * @return true or false
	 */
	public static boolean isIsinExist(String isinCode) throws Exception {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select isns from Isin isns where isns.isin=:isinCode ");
			query.setParameter("isinCode", isinCode);
			Iterator it = query.iterate();
			if (it.hasNext())
				return true;
			HibernateUtil.closeIterator(it);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	/**
	 * 
	 * @param mbrIdOid
	 * @return true or false
	 */
	public static boolean isAccClassExist(String accClassOid) throws Exception {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ac from AccountClass ac where ac.objid=:objid ");
			query.setParameter("objid", accClassOid);
			Iterator it = query.iterate();
			if (it.hasNext())
				return true;
			HibernateUtil.closeIterator(it);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	// SERVICE_INCOME_FIND_INCOME_SEGAMOUNT
	@MksService(serviceName = MksServiceEnum.SERVICE_INCOME_FIND_INCOME_SEGAMOUNT)
	public SP findIncomeSegAmount(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		String incomeTypeOid = spin.getAsString("INCOME_TYPE_OID");
		BigDecimal amount = new BigDecimal("0");

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select isd from IncomeDef id, IncomeSegDetail isd " +
					"where isd.incomeSegOid = id.incomeSegOid " +
					"and id.incomeTypeOid = :incomeTypeOid");
			query.setParameter("incomeTypeOid", incomeTypeOid);
			List list = query.list();
			if (list.size() > 0) {
				IncomeSegDetail isd = (IncomeSegDetail) list.get(0);
				amount = isd.getIncomeAmount();
			}
			spout.put("AMOUNT", amount.toString());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	public static List getIncSegDetailEntry(String incomeSegOid) throws Exception {
		Session session = null;
		List it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select isde from IncomeSegDetailEntry  as isde where isde.incomeSegOid=:incomeSegOid ");
			query.setParameter("incomeSegOid", incomeSegOid);
			it = query.list();
			if (it.size() > 0)
				return it;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return it;
	}

	public static IncomeSegmentEntry getIncSegmentEntry(String objid) throws Exception {
		Session session = null;
		IncomeSegmentEntry incomeSegEntry = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select isde from IncomeSegmentEntry  as isde where isde.objid=:objid ");
			query.setParameter("objid", objid);
			Iterator it = query.iterate();
			if (it.hasNext()) {
				incomeSegEntry = (IncomeSegmentEntry) it.next();
				return incomeSegEntry;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return incomeSegEntry;
	}

	public static boolean isAccExemptEntryExist(String accOid, String incomeDefOid, String opStat) throws Exception {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select entryy from IncomeExemptAccEntry  entryy " +
					"where entryy.incomeDef.objid=:incomeDefOid and entryy.csdAccIdOid=:accOid " +
					"and entryy.approveMsgIdOid is null and entryy.opStat =:opStat ");
			query.setParameter("incomeDefOid", incomeDefOid);
			query.setParameter("accOid", accOid);
			query.setParameter("opStat", opStat);
			Iterator it = query.iterate();
			if (it.hasNext())
				return true;
			HibernateUtil.closeIterator(it);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	/**
	 * INCOME_INSERT_REGISTRY_TO_TRANSFER_CONTROL
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INCOME_INSERT_REGISTRY_TO_TRANSFER_CONTROL)
	public SP insertRegistryToTransferControl(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		String flag = spin.existsKey("FLAG") ? spin.getAsString("FLAG") : "";
		try {
			session = HibernateUtil.getSession();
			IncomeTransferControl itc = new IncomeTransferControl();
			if (spin.existsKey("REGISTRY") && spin.getAsString("REGISTRY").equals("ERR")) {
				itc.setFuncCode(spin.getAsString("FUNC_CODE"));
				itc.setMbrIdOid(spin.getAsString("MBR_OID"));
				itc.setFlag(IncomeConstants.TC_ERROR);
				itc.setSequence(spin.get("SEQUENCE").toBigDecimal());
				if (spin.existsAndNotBlank("PARAMETER"))
					itc.setParameter(spin.getAsString("PARAMETER"));
				itc.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			}
			else {
				itc.setFuncCode(spin.getAsString("FUNC_CODE"));
				itc.setMbrIdOid(spin.getAsString("MBR_OID"));
				if (flag.equals(""))
					itc.setFlag(IncomeConstants.TC_NORMAL);
				else
					itc.setFlag(flag);
				itc.setSequence(spin.get("SEQUENCE").toBigDecimal());
				if (spin.existsAndNotBlank("PARAMETER"))
					itc.setParameter(spin.getAsString("PARAMETER"));
				itc.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			}
			session.save(itc);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * INCOME_CLEAR_TRANSFER_CONTROL_LIST
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INCOME_CLEAR_TRANSFER_CONTROL_LIST)
	public SP clearTransferControlList(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;
		String flag = spin.existsKey("FLAG") ? spin.getAsString("FLAG") : "";
		String cType = spin.existsKey("FULL_CLEAR") ? spin.getAsString("FULL_CLEAR") : "";
		try {
			session = HibernateUtil.getSession();
			if (cType.equals("")) {
				Query<?> query = session.createQuery("select itc from IncomeTransferControl itc " +
						"where itc.funcCode = :funcCode " +
						"and itc.sequence = :sequence ");
				query.setParameter("funcCode", spin.getAsString("FUNC_CODE"));
				query.setParameter("sequence", spin.getAsString("SEQUENCE"));
				it = query.iterate();
				while (it.hasNext()) {
					IncomeTransferControl itc = (IncomeTransferControl) it.next();
					if (flag.equals("")) {
						itc.setRecordStatus(KSPConstants.STATUS_DELETED);
						EntityUtil.saveOrUpdateEntity(itc);
					}
					else {
						if (itc.getFlag().equals(flag)) {
							itc.setRecordStatus(KSPConstants.STATUS_DELETED);
							EntityUtil.saveOrUpdateEntity(itc);
						}
					}
				}
				session.flush();
			}
			else if (cType.equals("FC")) {
				Query<?> query = session.createQuery("select itc from IncomeTransferControl itc " +
						"where itc.funcCode = :funcCode " +
						"and itc.sequence <> :sequence ");
				// "and itc.flag <> :flag " +
				// "and itc.flag <> :flag2 " +
				// "and itc.flag <> :flag3 ");
				query.setParameter("funcCode", spin.getAsString("FUNC_CODE"));
				query.setParameter("sequence", spin.getAsString("SEQUENCE"));
				it = query.iterate();
				while (it.hasNext()) {
					IncomeTransferControl itc = (IncomeTransferControl) it.next();
					itc.setRecordStatus(KSPConstants.STATUS_DELETED);
					EntityUtil.saveOrUpdateEntity(itc);
				}
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}

	/**
	 * INCOME_GET_INCOMESEGOID_BY_INCOME_TYPEOID
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INCOME_GET_INCOMESEGOID_BY_INCOME_TYPEOID)
	public SP getIncomeSegOidByIncTypeOid(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select id from IncomeDef id " +
					"where id.incomeTypeOid = :incTypeOid ");
			query.setParameter("incTypeOid", spin.getAsString("INC_TYPE_OID"));
			List list = query.list();
			if (list.size() > 0) {
				IncomeDef id = (IncomeDef) list.get(0);
				spout.put("INCOME_SEG_OID", id.getIncomeSegOid());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	public static IncomeDef getIncomeDefByIncCode(String incomeCode) throws KSPException {
		Session session = null;
		Iterator it = null;
		IncomeDef incDef = null;

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select id from IncomeDef id " +
					"where id.incomeCode = :incomeCode ");
			query.setParameter("incomeCode", incomeCode);
			it = query.iterate();
			if (it.hasNext())
				incDef = (IncomeDef) it.next();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return incDef;
	}

	/**
	 * İşlev bazında kullanıcı yetki kontrolünü yapar.
	 * 
	 * @param userCode kullanıcı tipi
	 * @param mbrId üye kodu
	 * @param msgType mesaj tipi
	 * @param msgPurpose mesaj işlevi
	 * @return
	 * @throws KSPException
	 */
	public static SP call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(String userCode, String mbrId, String msgType, String msgPurpose) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		spIn.put("USER_CODE", userCode);
		spIn.put("MBR_ID", mbrId);
		spIn.put("MSG_TYPE", msgType);
		spIn.put("MSG_PURPOSE", msgPurpose);
		return ServiceExecuter.execute(spIn);
	}

	// INCOME_GET_COMMISSION_FOR_INCSEG
	@MksService(serviceName = MksServiceEnum.INCOME_GET_COMMISSION_FOR_INCSEG)
	public SP findIncomeCommforIncSeg(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		BigDecimal amount = new BigDecimal(spin.getAsString("MATRAH"));
		BigDecimal comm = new BigDecimal("0");
		BigDecimal mult = new BigDecimal("0");
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select isd from IncomeSegDetail isd " +
					"where isd.incomeSegOid = :incomeSegOid ");
			query.setParameter("incomeSegOid", spin.getAsString("INCOME_SEG_OID"));
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				IncomeSegDetail isd = (IncomeSegDetail) list.get(i);
				if (amount.compareTo(isd.getStartValue()) > 0 && amount.compareTo(isd.getEndValue()) <= 0) {
					if (spin.getAsString("COMM_TYPE").equals(IncomeConstants.COMM_TYPE_RATIO))
						mult = isd.getIncomeRatio();
					else if (spin.getAsString("COMM_TYPE").equals(IncomeConstants.COMM_TYPE_AMOUNT))
						mult = isd.getIncomeAmount();

					comm = (amount.subtract(isd.getStartValue())).multiply(mult);
					if (isd.getSegAddAmount().compareTo(new BigDecimal("0")) == 1)
						comm = comm.add(isd.getSegAddAmount());
					BigDecimal minComm = isd.getMinAmount();
					BigDecimal maxComm = isd.getMaxAmount();
					if (comm.compareTo(minComm) == -1 && minComm.compareTo(new BigDecimal("0")) == 1)
						comm = minComm;
					if (comm.compareTo(maxComm) == 1 && maxComm.compareTo(new BigDecimal("0")) == 1)
						comm = maxComm;
					break;
				}
			}
			spout.put("COMMISSION", comm);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * 
	 * @param isinCode
	 * @return true or false
	 */
	public static String getIsinMicOid(String isinCode) throws Exception {
		Session session = null;
		String objid = "";
		Iterator it = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select im from IsinsMic im where im.isin.isin =:isin ");
			query.setParameter("isin", isinCode);
			it = query.iterate();
			if (it.hasNext()) {
				IsinsMic im = (IsinsMic) it.next();
				objid = im.getObjid();
			}
			HibernateUtil.closeIterator(it);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);
		}
		return objid;
	}

	public static String getIncomeExemptIsinMicOid(String isinMicOid, String incomeDefOid) throws KSPException {
		Query<?> query;
		String objid = "";
		try {
			Session session = HibernateUtil.getSession();
			query = session.createQuery("select ieim.objid from IncomeExemptIsinMic ieim where ieim.incomeDefOid = :incomeDefOid and ieim.isinMicOid = :isinMicOid ");
			query.setParameter("incomeDefOid", incomeDefOid);
			query.setParameter("isinMicOid", isinMicOid);
			
			if (!query.list().isEmpty()) {
				objid = (String) query.list().get(0);				
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return objid;
	}
	
	public static String getIncExpFuncCodes() {
		// GE184,GE186,GE188,GE190,GE192,GE194
		String incExpFuncCode = CacheUtil.getGeneralParamValue("ONLINE_INTEGRATION_INCOME_TYPES", "");

		// 'GE184','GE186','GE188','GE190','GE192','GE194'
		return "'" + String.join("','", incExpFuncCode.split(",")) + "'";
	}

}