package tr.com.mkk.ksp.trade.internal;

import java.math.BigDecimal;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.GeneralParam;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.AccountClassModel;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.model.InstructionCodeModel;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.trade.bistech.AS110WS;
import tr.com.mkk.ksp.trade.bistech.AS112WS;
import tr.com.mkk.ksp.trade.orm.IiCiPolicy;
import tr.com.mkk.ksp.trade.orm.IiSettlementDc;
import tr.com.mkk.ksp.trade.orm.InvSettlementDc;
import tr.com.mkk.ksp.trade.orm.SettlementCalender;
import tr.com.mkk.ksp.trade.orm.SettlementCalenderLog;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Trade)
public class TradeUtil implements KSPConstants {

	public static List<?> getIICISettlementDcByOID(String settlementDate, String iIMbrIdOID, String csdMbrIdOID, String csdAccountOID,
			String isinMicOID, String addDefCodeOID, String dcFlag, String settType, String ccpFlag) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select iIcISettDc from IiCiSettlementDc as iIcISettDc "
					+ "where  iIcISettDc.settlementDate = to_date(:settlementDate, 'YYYYMMDD') and "
					+ "iIcISettDc.mbrIdOid =:iIMbrIdOID and "
					+ "iIcISettDc.custMbrIdOid =:csdMbrIdOID and "
					+ "iIcISettDc.csdAccIdOid =:csdAccountOID and "
					+ "iIcISettDc.isinMicOid = :isinMicOID and "
					+ "iIcISettDc.addDefCodeOid = :addDefCodeOID and "
					+ (StringUtils.isNotEmpty(dcFlag) ? "iIcISettDc.dcFlag =:dcFlag and " : "")
					+ "iIcISettDc.recordStatus = :status and "
					+ "iIcISettDc.ccpFlag = :ccpFlag and "
					+ "iIcISettDc.settlementType = :settType");
			query.setParameter("settlementDate", settlementDate);
			query.setParameter("iIMbrIdOID", iIMbrIdOID);
			query.setParameter("csdMbrIdOID", csdMbrIdOID);
			query.setParameter("csdAccountOID", csdAccountOID);
			query.setParameter("isinMicOID", isinMicOID);
			query.setParameter("addDefCodeOID", addDefCodeOID);
			if (StringUtils.isNotEmpty(dcFlag))
				query.setParameter("dcFlag", dcFlag);
			query.setParameter("status", STATUS_ACTIVE);
			query.setParameter("settType", settType);
			query.setParameter("ccpFlag", ccpFlag);

			ArrayList arrList = new ArrayList();
			List list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				arrList.add(list.get(i));
			}
			return arrList;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	@MksService(serviceName = MksServiceEnum.DECREASE_IISETTLEMENTDC_AMOUNT)
	public SP decreaseIISettlementDcAmount(SP spin) throws KSPException {
		List list = null;
		try {
			list = TradeUtil.getIISettlementDcByCode(spin.getAsString("SETTLEMENT_DATE"),
					spin.getAsString("ALAN_UYE"), spin.getAsString("MIC"),
					spin.getAsString("ISIN"), spin.getAsString("EK_TANIM"),
					spin.getAsString("DC_FLAG"), spin.getAsString("SETTLEMENT_TYPE"));
			if (list.size() > 0) {
				IiSettlementDc current = (IiSettlementDc) list.get(0);
				String instID = "";
				if (spin.existsAndNotBlank("MKK_INST_ID"))
					instID = spin.getAsString("MKK_INST_ID");
				TradeUtil.decreaseIISettlementDcAmount(current, spin.getAsString("ADET"), instID, spin.getAsString("MESSAGE_OID"));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spin;
	}

	private static final List getIISettlementDcByCode(String settlementDate, String iIMbrId, String mic, String isin, String addDefCode,
			String dcFlag, String settType) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			SP srvOut = TradeUtil.call_ACCOUNT_GET_MEMBER(iIMbrId, "");
			String iiMbrIdOid = srvOut.isEmpty() ? "" : srvOut.getAsString("MBR_OID");

			srvOut = TradeUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC_ByCode(isin, mic);
			String isinMicOid = srvOut.isEmpty() ? "" : srvOut.getAsString("ISIN_MIC_OID");

			srvOut = TradeUtil.call_SECURITIES_GET_ADDITIONAL_DEF_ByCode(addDefCode);
			String addDefCodeOid = srvOut.isEmpty() ? "" : srvOut.getAsString("ADD_DEF_OID");

			Query<?> query = session.createQuery("select iISettDc from IiSettlementDc as iISettDc "
					+ "where   iISettDc.settlementDate                       = to_date(:settlementDate, 'YYYYMMDD') and "
					+ "iISettDc.mbrIdOid                                                    like :iiMbrIdOid and "
					+ "iISettDc.isinMicOid                                   like :isinMicOid and "
					+ "iISettDc.addDefCodeOid                       like :addDefCodeOid and "
					+ "iISettDc.dcFlag                                                           like :dcFlag and "
					+ "iISettDc.recordStatus = :status and "
					+ "iISettDc.settlementType like :settType");
			query.setParameter("settlementDate", settlementDate);
			query.setParameter("iiMbrIdOid", iiMbrIdOid + "%");
			query.setParameter("isinMicOid", isinMicOid + "%");
			query.setParameter("addDefCodeOid", addDefCodeOid + "%");
			query.setParameter("dcFlag", dcFlag + "%");
			query.setParameter("status", STATUS_ACTIVE);
			query.setParameter("settType", settType + "%");

			ArrayList arrList = new ArrayList();
			List list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				arrList.add(list.get(i));
			}
			return arrList;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	public static IiSettlementDc getIISettlementDc(String settlementDate, String iIMbrIdOid, String isinMicOid, String addDefCodeOid, String dcFlag,
			String settType, String bpFlag) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select iISettDc from IiSettlementDc as iISettDc                              ");
			queryBuilder.append("    where iISettDc.settlementDate = to_date(:settlementDate, 'YYYYMMDD') and ");
			queryBuilder.append("    iISettDc.mbrIdOid = :iiMbrIdOid and                                      ");
			queryBuilder.append("    iISettDc.isinMicOid = :isinMicOid and                                    ");
			queryBuilder.append("    iISettDc.addDefCodeOid = :addDefCodeOid and                              ");
			queryBuilder.append("    iISettDc.dcFlag = :dcFlag and                                            ");
			queryBuilder.append("    iISettDc.settlementType = :settType                                      ");
			
			if(StringUtils.isNotBlank(bpFlag))
				queryBuilder.append("and iISettDc.bpFlag = :bpFlag                                            ");
						
			Query<IiSettlementDc> query = session.createQuery(queryBuilder.toString());
					
			query.setParameter("settlementDate", settlementDate);
			query.setParameter("iiMbrIdOid", iIMbrIdOid);
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("addDefCodeOid", addDefCodeOid);
			query.setParameter("dcFlag", dcFlag);
			query.setParameter("settType", settType);
			
			if(StringUtils.isNotBlank(bpFlag))
				query.setParameter("bpFlag", bpFlag);
			
			List<IiSettlementDc> list = query.list();

			if (!list.isEmpty()) {
				return list.get(0);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	public static List getIISettlementDcByOID(String settlementDate, String iIMbrIdOID, String isinMicOID, String addDefCodeOID,
			String dcFlag, String settType, String ccpFlag, String bpFlag) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select iISettDc from IiSettlementDc as iISettDc "
					+ "where            iISettDc.settlementDate = to_date(:settlementDate, 'YYYYMMDD') and "
					+ "iISettDc.mbrIdOid = :iIMbrIdOID and "
					+ "iISettDc.isinMicOid  = :isinMicOid and "
					+ "iISettDc.addDefCodeOid = :addDefCodeOid and "
					+ (StringUtils.isNotEmpty(dcFlag) ? "iISettDc.dcFlag = :dcFlag and " : "")
					+ "iISettDc.recordStatus = :status and "
					+ "iISettDc.ccpFlag = :ccpFlag and "
					+ (StringUtils.isNotEmpty(bpFlag) ? "iISettDc.bpFlag = :bpFlag and " : "")
					+ "iISettDc.settlementType = :settType");
			query.setParameter("settlementDate", settlementDate);
			query.setParameter("iIMbrIdOID", iIMbrIdOID);
			query.setParameter("isinMicOid", isinMicOID);
			query.setParameter("addDefCodeOid", addDefCodeOID);
			
			if (StringUtils.isNotEmpty(dcFlag))
				query.setParameter("dcFlag", dcFlag);
			
			query.setParameter("status", STATUS_ACTIVE);
			
			if (StringUtils.isNotEmpty(bpFlag))
				query.setParameter("bpFlag", bpFlag);
			
			query.setParameter("settType", settType);
			query.setParameter("ccpFlag", ccpFlag);

			ArrayList arrList = new ArrayList();
			List list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				arrList.add(list.get(i));
			}
			return arrList;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	public static List getInvSettlementDc(String settlementDate, String iIMbrIdOID, String cIMbrIdOID, String iIMbrAccNo,
			String isinMicOID, String isinCode, String addDefCodeOID, String dcFlag, String amount, String settType, String ccpFlag) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String sSql = "select invSettDc from InvSettlementDc as invSettDc "
					+ "where            invSettDc.settlementDate = to_date(:settlementDate, 'YYYYMMDD') and "
					+ "invSettDc.iiMbrIdOid               = :iiMbrIdOid and "
			        + "invSettDc.isinCode = :isinCode and "
					+ "invSettDc.addDefCodeOid = :addDefCodeOid and "
					+ "invSettDc.iiMbrAccNo             = :iiMbrAccNo and "
					+ "invSettDc.dcFlag                        = :dcFlag and "
					+ "invSettDc.ccpFlag = :ccpFlag and "
					+ "invSettDc.opStat = :opStat and "
					+ "invSettDc.settlementType = :settType";
			if (amount.length() > 0)
				sSql += " and invSettDc.amount = :amount";
			Query<?> query = session.createQuery(sSql);
			query.setParameter("settlementDate", settlementDate);
			query.setParameter("iiMbrIdOid", iIMbrIdOID);
			query.setParameter("isinCode", isinCode);
			query.setParameter("addDefCodeOid", addDefCodeOID);
			query.setParameter("iiMbrAccNo", iIMbrAccNo);
			query.setParameter("dcFlag", dcFlag);
			query.setParameter("ccpFlag", ccpFlag);
			query.setParameter("opStat", KSPConstants.ACTIVE);
			query.setParameter("settType", settType);

			if (amount.length() > 0)
				query.setParameter("amount", new BigDecimal(amount).abs());

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}


	public static int updateNettingFlagInvSettlementDC(String settlementDate, String settType, String isinMicOid, String intInstOid, String ccpFlag) throws KSPException {
		Session session = null;
		int result = 0;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("update InvSettlementDc invSettDc set invSettDc.nettingFlag = :nettingFlag , invSettDc.nettingDate = :sysdate "
					+ " where invSettDc.settlementDate = to_date(:settlementDate,'YYYYMMDD') and "
					+ " invSettDc.opStat = :opStat and "
					+ " invSettDc.isinMicOid = :isinMicOid and "
					+ " invSettDc.iiMbrIdOid = :intInstOid and "
					+ " invSettDc.ccpFlag = :ccpFlag and "
					+ " invSettDc.recordStatus = :recordStatus and "
					+ " invSettDc.settlementType = :settType");

			query.setParameter("nettingFlag", TradeConstants.SUCCESS_NETTING);
			query.setParameter("settlementDate", settlementDate);
			query.setParameter("opStat", KSPConstants.ACTIVE);
			query.setParameter("settType", settType);
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("intInstOid", intInstOid);
			query.setParameter("recordStatus", KSPConstants.STATUS_ACTIVE);
			query.setParameter("ccpFlag", ccpFlag);
			query.setParameter("sysdate", Calendar.getInstance().getTime());
			result = query.executeUpdate();
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return result;
	}


	public static List getInvSettlementDcWithError(String settlementDate, String iIMbrIdOID, String cIMbrIdOID, String iIMbrAccNo,
			String isinMicOID, String addDefCodeOID, String dcFlag, String amount, String settType, String ccpFlag) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select invSettDc from InvSettlementDc as invSettDc "
					+ "where            invSettDc.settlementDate = to_date(:settlementDate, 'YYYYMMDD') and "
					+ "invSettDc.iiMbrIdOid               = :iiMbrIdOid and "
					+ "invSettDc.isinMicOid               = :isinMicOid and "
					+ "invSettDc.addDefCodeOid = :addDefCodeOid and "
					+ "invSettDc.iiMbrAccNo             = :iiMbrAccNo and "
					+ "invSettDc.dcFlag                        = :dcFlag and "
					+ "invSettDc.ccpFlag = :ccpFlag and "
					+ "invSettDc.amount                    = :amount and "
					+ "invSettDc.opStat = :opStat and "
					+ "invSettDc.settlementType = :settType");
			query.setParameter("settlementDate", settlementDate);
			query.setParameter("iiMbrIdOid", iIMbrIdOID);
			query.setParameter("isinMicOid", isinMicOID);
			query.setParameter("addDefCodeOid", addDefCodeOID);
			query.setParameter("iiMbrAccNo", iIMbrAccNo);
			query.setParameter("dcFlag", dcFlag);
			query.setParameter("ccpFlag", ccpFlag);
			query.setParameter("amount", new BigDecimal(amount));
			query.setParameter("opStat", KSPConstants.PASSIVE);
			query.setParameter("settType", settType);

			ArrayList list = new ArrayList();
			List iter = query.list();
			for (int i = 0; i < iter.size(); ++i) {
				list.add((InvSettlementDc) iter.get(i));
			}
			return list;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	public static boolean hasInvSettlementDcRecord(String settlementDate, String iIMbrIdOID, String cIMbrIdOID, String iIMbrAccNo,
			String isinMicOID, String addDefCodeOID, String dcFlag, String errorCode, String settType, String ccpFlag, String bpFlag) throws KSPException {
		Session session = null;
		try {
			String sSql = "select count(invSettDc.objid) from InvSettlementDc as invSettDc "
					+ "where            invSettDc.settlementDate = to_date(:settlementDate, 'YYYYMMDD') and "
					+ "invSettDc.iiMbrIdOid               = :iiMbrIdOid and "
					+ "invSettDc.ciMbrIdOid              = :cIMbrIdOID and "
					+ "invSettDc.isinMicOid               = :isinMicOid and "
					+ "invSettDc.addDefCodeOid = :addDefCodeOid and "
					+ "invSettDc.iiMbrAccNo             = :iiMbrAccNo and "
					+ "invSettDc.dcFlag                        = :dcFlag and "
					+ "invSettDc.ccpFlag                        = :ccpFlag and "
					+ "invSettDc.opStat = :opStat and "
					+ "invSettDc.settlementType = :settType and "
					+ "invSettDc.bpFlag = :bpFlag";
			
			if (errorCode != null)
				sSql += " and invSettDc.errorCode.errorCode = :errorCode";

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(sSql);

			query.setParameter("settlementDate", settlementDate);
			query.setParameter("iiMbrIdOid", iIMbrIdOID);
			query.setParameter("cIMbrIdOID", cIMbrIdOID);
			query.setParameter("isinMicOid", isinMicOID);
			query.setParameter("addDefCodeOid", addDefCodeOID);
			query.setParameter("iiMbrAccNo", iIMbrAccNo);
			query.setParameter("dcFlag", dcFlag);
			query.setParameter("ccpFlag", ccpFlag);
			query.setParameter("opStat", KSPConstants.ACTIVE);
			query.setParameter("settType", settType);
			query.setParameter("bpFlag", bpFlag);
			
			if (errorCode != null)
				query.setParameter("errorCode", errorCode);

			int count = 0;
			List<?> list = query.list();
			if (list.size() > 0) {
				count = Integer.parseInt(list.get(0).toString());
			}
			if (count == 0) {
				return false;
			}
			else {
				return true;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

	private static final boolean hasInvSettlementDcRecordAfterADate(String settlementDate, String iIMbrIdOID, String cIMbrIdOID,
			String iIMbrAccNo, String isinMicOID, String addDefCodeOID, String dcFlag, String errorCode, String settType) throws KSPException {
		Session session = null;
		try {
			String sSql = "select count(invSettDc.objid) from InvSettlementDc as invSettDc "
					+ "where            invSettDc.settlementDate >= to_date(:settlementDate, 'YYYYMMDD') and "
					+ "invSettDc.iiMbrIdOid               like :iiMbrIdOid and "
					+ "invSettDc.ciMbrIdOid              like :cIMbrIdOID and "
					+ "invSettDc.isinMicOid               like :isinMicOid and "
					+ "invSettDc.addDefCodeOid like :addDefCodeOid and "
					+ "invSettDc.iiMbrAccNo             = :iiMbrAccNo and "
					+ "invSettDc.dcFlag                        like :dcFlag and "
					+ "invSettDc.opStat = :opStat and "
					+ "invSettDc.settlementType like :settType";
			if (errorCode != null)
				sSql += " and invSettDc.errorCode.errorCode = :errorCode";

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(sSql);

			query.setParameter("settlementDate", settlementDate);
			query.setParameter("iiMbrIdOid", iIMbrIdOID + "%");
			query.setParameter("cIMbrIdOID", cIMbrIdOID + "%");
			query.setParameter("isinMicOid", isinMicOID + "%");
			query.setParameter("addDefCodeOid", addDefCodeOID + "%");
			query.setParameter("iiMbrAccNo", iIMbrAccNo);
			query.setParameter("dcFlag", dcFlag + "%");
			query.setParameter("opStat", KSPConstants.ACTIVE);
			query.setParameter("settType", settType + "%");
			if (errorCode != null)
				query.setParameter("errorCode", errorCode);

			long count = 0;
			List list = query.list();
			if (list.size() > 0) {
				count = (long) (list.get(0));
			}
			if (count == 0) {
				return false;
			}
			else {
				return true;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	public static List getNetlestirmeAKbazinda(String settlementDate, String intInstOid, String isinMicOid, String errorCodeOid, String settType, String ccpFlag, String bpFlag)
			throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select distinct invSettDc.addDefCodeOid                                ");
			queryBuilder.append("   from InvSettlementDc as invSettDc                                    ");
			queryBuilder.append("  where invSettDc.settlementDate = to_date(:settlementDate, 'YYYYMMDD') ");
			queryBuilder.append("    and invSettDc.iiMbrIdOid = :intInstOid                              ");
			queryBuilder.append("    and invSettDc.isinMicOid = :isinMicOid                              ");
			queryBuilder.append("    and invSettDc.opStat = :opStat                                      ");
			queryBuilder.append("    and invSettDc.ccpFlag = :ccpFlag                                    ");
			queryBuilder.append("    and invSettDc.settlementType = :settType                            ");
			
			if(StringUtils.isNotBlank(bpFlag))
				queryBuilder.append("and invSettDc.bpFlag = :bpFlag                                      ");

			Query<?> query = session.createQuery(queryBuilder.toString());

			query.setParameter("settlementDate", settlementDate);
			query.setParameter("intInstOid", intInstOid);
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("opStat", KSPConstants.ACTIVE);
			query.setParameter("ccpFlag", ccpFlag);
			query.setParameter("settType", settType);
			
			if(StringUtils.isNotBlank(bpFlag))
				query.setParameter("bpFlag", bpFlag);

			ArrayList arrList = new ArrayList();
			List list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				arrList.add(list.get(i));
			}
			return arrList;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	public static List getNetlestirmeAKfarkliSK(String settlementDate, String intInstOid, String isinMicOid, String errorCodeOid, String settType, String ccpFlag)
			throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select distinct invSettDc.ciMbrIdOid, invSettDc.iiCiAccIdOid ,invSettDc.addDefCodeOid "
					+ "from InvSettlementDc as invSettDc "
					+ "where invSettDc.settlementDate = to_date(:settlementDate, 'YYYYMMDD') and "
					+ "invSettDc.iiMbrIdOid = :intInstOid and "
					+ "invSettDc.isinMicOid = :isinMicOid and "
					+ "invSettDc.ccpFlag = :ccpFlag and "
					+ "invSettDc.iiMbrIdOid <> invSettDc.ciMbrIdOid "
					+ "and invSettDc.errorCode.errorCode = :errorCode and "
					+ "invSettDc.settlementType = :settType");

			query.setParameter("settlementDate", settlementDate);
			query.setParameter("intInstOid", intInstOid);
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("errorCode", ErrorConstants._0000_errorCode);
			query.setParameter("ccpFlag", ccpFlag);
			query.setParameter("settType", settType);

			ArrayList arrList = new ArrayList();
			List list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				arrList.add(list.get(i));
			}
			return arrList;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	public static String getTalimatID() throws KSPException {
		try {
			String talimatId = HibernateUtil.sequenceGenerator("SEQ_INSTRUCTION_ID");
			return talimatId;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static SP getStateByII(String intInstOID, String isinMicOID, String secAddDefOID, String settDate, String msgIdOID, String settType, String ccpFlag, String bpFlag)
			throws KSPException {
		Session session = null;
		SP spState = new SP();
		try {
			session = HibernateUtil.getSession();
			BigDecimal borcToplam = new BigDecimal(0);
			BigDecimal alacakToplam = new BigDecimal(0);
			String str = (" select sum(invSettDc.amount) "
					+ " from InvSettlementDc as invSettDc "
					+ " where invSettDc.settlementDate = to_date(:settlementDate, 'YYYYMMDD')  "
					+ " and invSettDc.dcFlag = :dcFlag "
					+ " and invSettDc.iiMbrIdOid = :intInstOID "
					+ " and invSettDc.isinMicOid = :isinMicOID "
					+ " and invSettDc.addDefCodeOid = :secAddDefOID "
					+ " and invSettDc.opStat = :opStat "
					+ " and invSettDc.ccpFlag = :ccpFlag ");
			if (StringUtils.isNotEmpty(settType))
				str += " and invSettDc.settlementType = :settType";
			
			if (StringUtils.isNotEmpty(bpFlag))
				str += " and invSettDc.bpFlag = :bpFlag";
			
			Query<?> query = session.createQuery(str);
			query.setParameter("settlementDate", settDate);
			query.setParameter("intInstOID", intInstOID);
			query.setParameter("isinMicOID", isinMicOID);
			query.setParameter("secAddDefOID", secAddDefOID);
			query.setParameter("dcFlag", KSPConstants.BORC);
			query.setParameter("opStat", KSPConstants.ACTIVE);
			query.setParameter("ccpFlag", ccpFlag);
			
			if (StringUtils.isNotEmpty(settType))
				query.setParameter("settType", settType);
			
			if (StringUtils.isNotEmpty(bpFlag))
				query.setParameter("bpFlag", bpFlag);

			List listBorc = query.list();
			if (listBorc.size() > 0) {
				borcToplam = (BigDecimal) listBorc.get(0);
				if (borcToplam == null) {
					borcToplam = new BigDecimal(0);
				}
			}

			spState.put("DEBIT_TOTAL", borcToplam);

			query.setParameter("dcFlag", KSPConstants.ALACAK);
			List listAlacak = query.list();
			if (listAlacak.size() > 0) {
				alacakToplam = (BigDecimal) listAlacak.get(0);
				if (alacakToplam == null) {
					alacakToplam = new BigDecimal(0);
				}
			}

			spState.put("CREDIT_TOTAL", alacakToplam);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spState;
	}

	public static SP getStateByIICI(String intInstOID, String csdInstOID, String iICiAccIdOid, String isinMicOID, String secAddDefOID,
			String settDate, String msgIdOID, String settType, String ccpFlag) throws KSPException {
		Session session = null;
		SP spState = new SP();

		try {
			session = HibernateUtil.getSession();
			BigDecimal borcToplam = new BigDecimal(0);
			BigDecimal alacakToplam = new BigDecimal(0);
			Query<?> query = session.createQuery("select sum(invSettDc.amount) "
					+ "from InvSettlementDc as invSettDc "
					+ "where            invSettDc.settlementDate = to_date(:settlementDate, 'YYYYMMDD') and "
					+ "invSettDc.dcFlag = :dcFlag and "
					+ "invSettDc.iiMbrIdOid = :intInstOID and "
					+ "invSettDc.ciMbrIdOid = :csdInstOID and "
					+ "invSettDc.iiCiAccIdOid = :iICiAccIdOid and "
					+ "invSettDc.isinMicOid = :isinMicOID and "
					+ "invSettDc.addDefCodeOid = :secAddDefOID and "
					+ "invSettDc.errorCode.errorCode = :errorCode and "
					+ "invSettDc.ccpFlag = :ccpFlag and "
					+ "invSettDc.settlementType = :settType");

			query.setParameter("settlementDate", settDate);
			query.setParameter("intInstOID", intInstOID);
			query.setParameter("csdInstOID", csdInstOID);
			query.setParameter("iICiAccIdOid", iICiAccIdOid);
			query.setParameter("isinMicOID", isinMicOID);
			query.setParameter("secAddDefOID", secAddDefOID);
			query.setParameter("errorCode", ErrorConstants._0000_errorCode);
			query.setParameter("settType", settType);
			query.setParameter("ccpFlag", ccpFlag);

			query.setParameter("dcFlag", BORC);
			List listBorc = query.list();
			if (listBorc.size() > 0) {
				borcToplam = (BigDecimal) listBorc.get(0);
				if (borcToplam == null) {
					borcToplam = new BigDecimal(0);
				}
			}

			spState.put("DEBIT_TOTAL", borcToplam);

			query.setParameter("dcFlag", ALACAK);
			List listAlacak = query.list();
			if (listAlacak.size() > 0) {
				alacakToplam = (BigDecimal) listAlacak.get(0);
				if (alacakToplam == null) {
					alacakToplam = new BigDecimal(0);
				}
			}

			spState.put("CREDIT_TOTAL", alacakToplam);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spState;
	}

	public static SP call_ACCESS_CONTROL_PROCESS_MESSAGE(CSBag inBag, String purpose) throws KSPException {
		SP message = new SP();
		try {
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
			message.put("RECEIVER", "MKK");
			message.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			message.put("SENDER_MEMBER", CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());

			// check the SmartCard ....
			if (inBag.existsBagKey("CORE_RC")) {
				// SmartCard present
				message.put("XML", inBag.get("CORE_RC").toString());
				message.put("SIGN", inBag.get("CORE_SIGN").toString());
			}
			else {
				// No Smartcard
				message.put("XML", "No SmartCard is present");
				message.put("SIGN", "");
			}
			message.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
			message.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
			message.put("SENDER_REFERENCE", "");
			message.put("PURPOSE", purpose);
			message.put("VERSION", KSPConstants.VERSION);
			message.put("TYPE", KSPConstants.ALIM_SATIM);
			SP spout = ServiceExecuter.executeInNewTx(message);
			message.putAll(spout);
		}
		catch (Exception e1) {
			ExceptionHandler.throwException(e1);
		}
		return message;
	}
	
	public static SP call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccNo(String mbrId, String accNo) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spIn.put("MEMBER_ID", mbrId);
		spIn.put("ACC_NO", accNo);
		return ServiceExecuter.execute(spIn);
	}

	public static SP call_ACCOUNT_GET_ACCOUNT_ByMbrOidAccNo(String mbrOid, String accNo) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spIn.put("MEMBER_OID", mbrOid);
		spIn.put("ACC_NO", accNo);
		return ServiceExecuter.executeInNewTx(spIn);
	}

	public static SP call_ACCOUNT_GET_ACCOUNT_ByMbrIdAccOid(String mbrId, String accOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spIn.put("MEMBER_ID", mbrId);
		spIn.put("ACC_OID", accOid);
		return ServiceExecuter.executeInNewTx(spIn);
	}

	public static SP call_ACCOUNT_GET_ACCOUNT_ByOid(String accOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spIn.put("OID", accOid);
		return ServiceExecuter.execute(spIn);
	}

	public static SP call_ACCOUNT_GET_MBRACC_BY_CLASS(String mbrOid, String accClass) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS);
		spIn.put("MEMBER_OID", mbrOid);
		spIn.put("ACC_CLASS", accClass);
		return ServiceExecuter.execute(spIn);
	}

	public static SP call_ACCOUNT_GET_CUST_SETT_POOL_ACC(String iiMbrOid, String ciMbrOid, String iiAccOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_CUST_SETT_POOL_ACC);
		spIn.put("MEMBER_OID", iiMbrOid);
		spIn.put("OPERATOR_ACC_OID", iiAccOid);
		spIn.put("CUST_MEMBER_OID", ciMbrOid);

		spIn = ServiceExecuter.execute(spIn);
		if (spIn.isEmpty())
			throw new KSPException(ErrorConstants.SYS0_errorCode, "Saklamacı üyeye ilişkin havuz hesabı bulunamadı");

		return spIn;
	}

	public static SP call_ACCOUNT_GET_MEMBER_ByOid(String oid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		spIn.put("OID", oid);
		return ServiceExecuter.execute(spIn);
	}

	public static SP call_ACCOUNT_GET_MEMBER(String mbrId, String mbrType) throws KSPException {

		SP spTemp = new SP();
		spTemp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		if (StringUtils.isNotEmpty(mbrId))
			spTemp.put("MEMBER_ID", mbrId);

		if (StringUtils.isNotEmpty(mbrType))
			spTemp.put("MBR_TYPE_CODE", mbrType);
		
		spTemp = ServiceExecuter.execute(spTemp);
		
		return spTemp;
	}

	public static SP call_SECURITIES_GET_DEFINED_ISIN_MIC_ByOid(String isinMicOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		spIn.put("ISIN_MIC_OID", isinMicOid);
		return ServiceExecuter.execute(spIn);
	}

	public static SP call_SECURITIES_GET_MIC(String mic) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_MIC);
		spIn.put("MIC", mic);
		spIn = ServiceExecuter.execute(spIn);
		if (spIn.isEmpty())
			throw new KSPException(ErrorConstants.H001_errorCode, "Tanımlı olan kıymet bulunamadı.");

		return spIn;
	}

	public static SP call_SECURITIES_GET_MIC_BY_OID(String micOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_MIC);
		spIn.put("MIC_OID", micOid);
		spIn = ServiceExecuter.execute(spIn);
		if (spIn.isEmpty())
			throw new KSPException(ErrorConstants.H001_errorCode, "Tanımlı olan kıymet bulunamadı.");

		return spIn;
	}

	public static SP call_SECURITIES_GET_DEFINED_ISIN_MIC_ByCode(String isinCode, String micCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		spIn.put("ISIN", isinCode);
		spIn.put("MIC", micCode);

		spIn = ServiceExecuter.execute(spIn);
		if (spIn.isEmpty())
			throw new KSPException(ErrorConstants.H001_errorCode, "Tanımlı olan kıymet bulunamadı.");

		return spIn;
	}

	public static SP call_SECURITIES_GET_ADDITIONAL_DEF_ByCode(String addDefCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		spIn.put("ADD_DEF_CODE", addDefCode);

		spIn = ServiceExecuter.execute(spIn);
		if (spIn.isEmpty())
			throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.", new String[] { addDefCode });

		return spIn;
	}

	public static SP call_SECURITIES_GET_ADDITIONAL_DEF_ByOid(String addDefCodeOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		spIn.put("ADD_DEF_OID", addDefCodeOid);

		spIn = ServiceExecuter.execute(spIn);
		if (spIn.isEmpty())
			throw new KSPException(ErrorConstants.H014_errorCode, "Tanımlı olan kıymet bulunamadı.");

		return spIn;
	}

	public static SP call_MKK_INST_FIND_INST_CODE(String instCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		spIn.put("MKK_INST_CODE", instCode);
		return ServiceExecuter.execute(spIn);
	}

	public static SP call_MKK_INST_FIND_INSTRUCTION_BY_ID(long instId, String instDate) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_ID);
		spIn.put("MKK_INST_ID", instId);
		spIn.put("MKK_INST_DATE", instDate);

		spIn = ServiceExecuter.execute(spIn);
		return spIn;
	}

	public static SP call_GET_SUBACCOUNT_FROM_CODE(String subAccCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		spIn.put("subAccCode", subAccCode);
		return ServiceExecuter.execute(spIn);
	}

	private static SP call_GET_ACCOUNT_GET_ACC_CLASS_IN_NEW_TX(String accClassCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_CLASS);
		spIn.put("ACC_CLASS", accClassCode);
		return ServiceExecuter.executeInNewTx(spIn);
	}

	public static SP call_PARAMETER_GET_TRADE_TRANS_PARAM(String settlementType) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.PARAMETER_GET_TRADE_TRANS_PARAM);
		spIn.put("SETTLEMENT_TYPE", settlementType);
		return ServiceExecuter.execute(spIn);
	}

	public static BigDecimal call_INSTRUCTION_GET_BALANCE(String accOid, String subAccOid, String isinMicOid, String addDefOid) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
		spIn.put("ACCOUNT_OID", accOid);
		spIn.put("SUBACCOUNT_OID", subAccOid);
		spIn.put("ISIN_MIC_OID", isinMicOid);
		spIn.put("ADD_DEF_CODE_OID", addDefOid);

		spIn = ServiceExecuter.execute(spIn);

		if (spIn.isEmpty())
			return new BigDecimal(0);
		else {
			if (spIn.existsKey("BALANCE"))
				return spIn.get("BALANCE").toBigDecimal();
			else
				return new BigDecimal(0);
		}
	}

	public static SP call_INSTRUCTION_FIND_INSTRUCTION_BY_IDSEQ(String instId, String instSeqNo) throws KSPException {
		SP spInst = new SP();
		spInst.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_IDSEQ);
		spInst.put("MKK_INST_ID", instId);
		spInst.put("MKK_INST_SEQ_NO", instSeqNo);
		return ServiceExecuter.execute(spInst);
	}

	public static SP call_PARAMETER_HAS_AUTOMATIC_TRANSFER(String intInstOID, String csdInstOID, String iICiAccIdOID) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.AS_HAS_AUTOMATIC_TRANSFER);
		spIn.put("memberOid", intInstOID);
		spIn.put("forMemberOid", csdInstOID);
		spIn.put("accountOid", iICiAccIdOID);
		return ServiceExecuter.execute(spIn);
	}

	public static SP call_ACCOUNT_GET_OPER_ACC_NO(String mbrId, String csdMbrId, String accClass) throws KSPException {
		SP spIn = new SP();
		try {
			SP spCSDMbr = call_ACCOUNT_GET_MEMBER(csdMbrId, "");
			
			if (!spCSDMbr.existsKey("MBR_OID"))
				return new SP();
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.WARN, "call_ACCOUNT_GET_OPER_ACC_NO >> Method failed but ignored: "+ e.getMessage());
		}
		catch (Exception e) {
			// Sistem hatalari ise bos gecilir.
			return new SP();
		}

		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_OPER_ACC_NO);
		spIn.put("MEMBER_ID", mbrId);
		spIn.put("CUST_MEMBER_ID", csdMbrId);
		spIn.put("ACC_CLASS", accClass);
		
		return ServiceExecuter.execute(spIn);
	}

	public static SP SERVICE_ACCOUNT_GET_OPER_ACC_NO(String mbrId, String csdMbrId, String accClass, String operAccNo) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_OPER_ACC_NO);
		spIn.put("MEMBER_ID", mbrId);
		spIn.put("CUST_MEMBER_ID", csdMbrId);
		spIn.put("ACC_CLASS", accClass);
		spIn.put("OPERATOR_ACC_NO", operAccNo);
		return ServiceExecuter.execute(spIn);
	}

	public static SP call_ACCOUNT_GET_MBRID_AND_CHMBRCODE(String mbrId, String ch_mbr_code) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		spIn.put("MEMBER_ID", mbrId);
		spIn.put("CH_MBR_ID", ch_mbr_code);
		return ServiceExecuter.execute(spIn);
	}

	public static SP call_ACCOUNT_GET_INVESTOR_BANN_DATE(String mbrId, String accNo) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BANN_DATE);
		spIn.put("MEMBER_ID", mbrId);
		spIn.put("ACC_NO", accNo);
		return ServiceExecuter.execute(spIn);
	}

	public static void call_MKK_INST_CANCEL_INSTRUCTION(String instOid, String instType, String msgIdOID) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.MKK_INST_CANCEL_INSTRUCTION);
		spIn.put("MKK_INST_CANCEL_OID", instOid);
		spIn.put("MKK_INST_CANCEL_TYPE", instType);
		spIn.put("MKK_INST_MSG_ID_OID", msgIdOID);
		ServiceExecuter.execute(spIn);
	}

	public static SP call_MKK_INST_CREATE_INSTRUCTION(String instId, String instSeqNo, String instCodeOid, String instDate,
			String secAddDefOid, String instStatus, String instTime, BigDecimal amount, BigDecimal remainder, String startDate,
			String startTime, String endDate, String endTime, String pieced, BigDecimal priority, String fromMemberOid, String toMemberOid,
			String fromAccountOid, String toAccountOid, String isinMicOid, String fromSubAccOid, String toSubAccOid, BigDecimal csdPriority,
			BigDecimal msgSeqNo, String msgIdOid) throws KSPException {
		SP instSP = null;
		SP srvIn = new SP();
		srvIn.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
		srvIn.put("MKK_INST_ID", instId);
		srvIn.put("MKK_INST_SEQ_NO", instSeqNo + "");
		srvIn.put("MKK_INST_DATE", instDate);
		srvIn.put("MKK_INST_TIME", instTime);
		srvIn.put("MKK_INST_STATUS", instStatus);

		// ---------------------------------------------------------------------------------------------------
		// Aşağıdaki talimatlar için miktar kısmı noktadan sonra iki basamağa
		// aşağı yuvarlanarak düşürülüyor
		// YBSAC
		// BTSAC
		// OPSAC
		// IHTHB
		// IHTBB
		// TPSAC
		// TKSAC
		// ---------------------------------------------------------------------------------------------------

		String instCodeOidYBSAC = new InstructionCodeModel().findByInstCode(TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI).getObjid();
		String instCodeOidBTSAC = new InstructionCodeModel().findByInstCode(BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI).getObjid();
		String instCodeOidIHTHB = new InstructionCodeModel().findByInstCode(AK_SAKLAMACI_HESABI_TAKAS_HAVUZUNA_BORCLU).getObjid();
		String instCodeOidIHTBB = new InstructionCodeModel().findByInstCode(BRUT_AK_SAKLAMACI_HESABI_TAKAS_HAVUZUNA_BORCLU).getObjid();
		String instCodeOidRPSAC = new InstructionCodeModel().findByInstCode(REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI).getObjid();
		String instCodeOidTPSAC = new InstructionCodeModel().findByInstCode(SKP_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI).getObjid();
		String instCodeOidTKSAC = new InstructionCodeModel().findByInstCode(SKO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI).getObjid();

		if (instCodeOid.equals(instCodeOidYBSAC) || instCodeOid.equals(instCodeOidBTSAC) || instCodeOid.equals(instCodeOidIHTHB)
				|| instCodeOid.equals(instCodeOidIHTBB)) {
			GeneralParam bistechScaleParam = CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_DECIMAL");
			srvIn.put("MKK_INST_AMOUNT", bistechScaleParam == null ? amount.setScale(2, BigDecimal.ROUND_DOWN)
					: amount.setScale(Integer.parseInt(bistechScaleParam.getKeyValue()), BigDecimal.ROUND_DOWN));
			srvIn.put("MKK_INST_REMAINDER", bistechScaleParam == null ? remainder.setScale(2, BigDecimal.ROUND_DOWN)
					: remainder.setScale(Integer.parseInt(bistechScaleParam.getKeyValue()), BigDecimal.ROUND_DOWN));
		}
		else if (instCodeOid.equals(instCodeOidRPSAC) || instCodeOid.equals(instCodeOidTPSAC) || instCodeOid.equals(instCodeOidTKSAC) ) {
			srvIn.put("MKK_INST_AMOUNT", amount.setScale(0, BigDecimal.ROUND_FLOOR));
			srvIn.put("MKK_INST_REMAINDER", remainder.setScale(0, BigDecimal.ROUND_FLOOR));
		}
		else {
			srvIn.put("MKK_INST_AMOUNT", amount);
			srvIn.put("MKK_INST_REMAINDER", remainder);
		}
		srvIn.put("MKK_INST_PIECED", pieced);
		srvIn.put("MKK_INST_PRIORITY", priority);
		srvIn.put("MKK_INST_CODE_OID", instCodeOid);
		srvIn.put("MKK_INST_START_DATE", startDate);
		srvIn.put("MKK_INST_END_DATE", endDate);
		srvIn.put("MKK_INST_START_TIME", startTime);
		srvIn.put("MKK_INST_END_TIME", endTime);
		srvIn.put("MKK_INST_ADD_DEF_CODE_OID", secAddDefOid);
		srvIn.put("MKK_INST_ISINMIC_OID", isinMicOid);
		srvIn.put("MKK_INST_FROM_MEMBER_OID", fromMemberOid);
		srvIn.put("MKK_INST_TO_MEMBER_OID", toMemberOid);
		srvIn.put("MKK_INST_FROM_ACC_OID", fromAccountOid);
		srvIn.put("MKK_INST_TO_ACC_OID", toAccountOid);
		srvIn.put("MKK_INST_FROM_SUB_OID", fromSubAccOid);
		srvIn.put("MKK_INST_TO_SUB_OID", toSubAccOid);
		srvIn.put("MKK_INST_CSD_PRIORITY", csdPriority);
		srvIn.put("MKK_INST_MSG_SEQ_NO", msgSeqNo);
		srvIn.put("MKK_INST_MSG_ID_OID", msgIdOid);

		return ServiceExecuter.execute(srvIn);
	}


	public static SP call_ACCOUNT_VALIDATE_MEMBER(String mbrId, String userType, String msgType, String msgFunc, String sendRcv, String mic)
			throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
		spIn.put("MEMBER_ID", mbrId);
		spIn.put("USER_TYPE", userType);
		spIn.put("MSG_TYPE", msgType);
		spIn.put("MSG_FUNCTION", msgFunc);
		spIn.put("SEND_OR_RECEIVE", sendRcv);
		spIn.put("MIC_CODE", mic);
		return ServiceExecuter.execute(spIn);
	}

	public static SP call_ACCOUNT_VALIDATE_ACCOUNT(SP spin) throws KSPException {
		SP accountSP = new SP();
		accountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
		accountSP.put("USER_TYPE", spin.getAsString("USER_TYPE"));
		accountSP.put("MSG_TYPE", spin.getAsString("MSG_TYPE"));
		accountSP.put("MSG_FUNCTION", spin.getAsString("MSG_FUNCTION"));
		accountSP.put("SEND_OR_RECEIVE", spin.getAsString("SEND_OR_RECEIVE"));
		accountSP.put("ACC_NO", ((spin.existsKey("ACC_NO")) ? spin.getAsString("ACC_NO") : ""));
		accountSP.put("MEMBER_ID", ((spin.existsKey("MEMBER_ID")) ? spin.getAsString("MEMBER_ID") : ""));
		accountSP.put("ACC_OID", ((spin.existsKey("ACC_OID")) ? spin.getAsString("ACC_OID") : ""));
		return ServiceExecuter.execute(accountSP);
	}

	public static SP getDefinedUser(String userCode, String oid) throws KSPException {
		SP memSp = new SP();
		memSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);// "ACCESS_CONTROL_GET_DEFINED_USER");
		if (StringUtils.isNotBlank(userCode))
			memSp.put("USER_CODE", userCode);
		else if (StringUtils.isNotBlank(oid))
			memSp.put("USER_OID", oid);
		return ServiceExecuter.execute(memSp);
	}



	public static SP call_SECURITIES_VALIDATE_SEC_ADDEF(String addDefCode, String userType, String msgType, String msgFunc, String mbrId,
			String senderOrReceiver) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
		spIn.put("ADD_DEF_CODE", addDefCode);
		spIn.put("USER_TYPE", userType);
		spIn.put("MSG_TYPE", msgType);
		spIn.put("MSG_FUNCTION", msgFunc);
		spIn.put("MBR_ID", mbrId);
		spIn.put("SENDER_RECEIVER", senderOrReceiver);
		return ServiceExecuter.execute(spIn);
	}

	public static SP call_SECURITIES_VALIDATE_ISIN_MIC(String isin, String mic, String userType, String msgType, String msgFunc) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
		spIn.put("ISIN", isin);
		spIn.put("MIC", mic);
		spIn.put("USER_TYPE", userType);
		spIn.put("MSG_TYPE", msgType);
		spIn.put("MSG_FUNCTION", msgFunc);
		return ServiceExecuter.execute(spIn);
	}

	public static void call_NOTIFICATION_MAKE_NOTIFICATION(String errCode, SP spIn) throws KSPException {
		spIn.put("ERROR_CODE", errCode);
		if (!spIn.existsAndNotBlank("ORDER_INDEX"))
			spIn.put("ORDER_INDEX", 1);
		spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		if(spIn.existsKey("IS_EXECUTE_SAME_TX") && spIn.get("IS_EXECUTE_SAME_TX").toBoolean()) {
			ServiceExecuter.execute(spIn);
		}
		else{
			ServiceExecuter.executeInNewTx(spIn);
		}
	}

	public static SP call_SECURITIES_GET_DEFINED_XMARKET(String xMarketCode, String xMarketOid) throws KSPException {
		SP spIn = new SP();

		if (xMarketCode != null && !xMarketCode.equals(""))
			spIn.put("XMARKET_CODE", xMarketCode);

		if (xMarketOid != null && !xMarketOid.equals(""))
			spIn.put("XMARKET_OID", xMarketOid);

		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_XMARKET);
		return ServiceExecuter.execute(spIn);
	}

	public static String findInstructionCodeOid(String instCode) throws KSPException {
		SP instSp = new SP();
		instSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		instSp.put("MKK_INST_CODE", instCode);
		instSp = ServiceExecuter.execute(instSp);
		if (instSp.existsKey("MKK_INST_CODE_OID"))
			return instSp.getAsString("MKK_INST_CODE_OID");
		return null;
	}

	public static String findInstructionCodeByOid(String instCodeOid) throws KSPException {
		SP instSp = new SP();
		instSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		instSp.put("MKK_INST_CODE_OID", instCodeOid);
		instSp = ServiceExecuter.execute(instSp);
		if (instSp.existsKey("INST_CODE"))
			return instSp.getAsString("INST_CODE");
		return null;
	}

	public static void createCSVLog(String msgOid, String msgSdrMbrOid, String msgSeqNo, String csvRow, String errorCode, boolean bNewTx)
			throws KSPException {
		long nMsgSeqNo;
		nMsgSeqNo = Long.parseLong(msgSeqNo);
		if (nMsgSeqNo < 1)
			msgSeqNo = "1";

		MessageDetailUtil.createMessageDetail(msgOid, msgSeqNo, csvRow, errorCode, bNewTx);
	}

	public static IiCiPolicy transferPolicy(String forMemberOid, String byMemberOid, String accountOid) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query qtLoc = session.createQuery("select iicp from IiCiPolicy iicp "
					+ "where iicp.memberByMbrIdOid=:byMemberOid"
					+ " and iicp.memberByForMbrIdOid=:forMemberOid "
					+ " and iicp.csdAccIdOid =:accountOid");
			qtLoc.setParameter("byMemberOid", byMemberOid);
			qtLoc.setParameter("forMemberOid", forMemberOid);
			qtLoc.setParameter("accountOid", accountOid);
			List list = qtLoc.list();
			if (list.size() > 0) {
				return (IiCiPolicy) list.get(0);
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {

		}
		return null;
	}

	/**
	 * <b>Servis adi: </b>AS_HAS_AUTOMATIC_TRANSFER <br>
	 * <b>Amac: </b>Transfer detayının olup olmadığını döner <br>
	 * <b>Spec: </b>PRT-18607 <br>
	 * <b>Input: </b>memberOid ve forMemberOid veya accountOid) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>EXISTS(true,false)
	 * </ul>
	 * 
	 * @param spBag ...
	 * @return ...
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.AS_HAS_AUTOMATIC_TRANSFER)
	public SP hasAutomaticTransfer(SP spin) throws KSPException {
		Session session = null;
		Iterator it = null;
		SP spOut = new SP();
		try {
			String memberOid = spin.get("memberOid").toString();
			String forMemberOid = spin.get("forMemberOid").toString();
			String accountOid = spin.existsKey("accountOid") ? spin.get("accountOid").toString() : "";

			session = HibernateUtil.getSession();
			String qString = "select iicp from IiCiPolicy as iicp "
					+ " where iicp.memberByMbrIdOid = :member "
					+ " and iicp.memberByForMbrIdOid = :forMember ";
			if (!StringUtils.isEmpty(accountOid))
				qString += " and iicp.csdAccIdOid = :account ";
			Query qtLoc = session.createQuery(qString);
			qtLoc.setParameter("member", memberOid);
			qtLoc.setParameter("forMember", forMemberOid);
			if (!StringUtils.isEmpty(accountOid))
				qtLoc.setParameter("account", accountOid);
			it = qtLoc.iterate();
			if (it.hasNext()) {
				IiCiPolicy iPol = (IiCiPolicy) it.next();
				HibernateUtil.closeIterator(it);
				if (!StringUtils.isEmpty(accountOid)) {
					if (iPol.getAutoTrans().equals(KSPConstants.OTO_TRANSFER) == true)
						spOut.put("EXISTS", true);
					else
						spOut.put("EXISTS", false);
				}
				else
					spOut.put("EXISTS", true);
			}
			else
				spOut.put("EXISTS", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spOut;
	}

	public static void makeNotification(SP spIn, String errorCode, String ErrorDetails, String orderIndex, String messageOid,
			String msgType, String senderMember, String purpose, String senderReference, String logNote, boolean newTx, Exception e)
			throws KSPException {
		if (!StringUtils.isEmpty(errorCode))
			spIn.put("ERROR_CODE", errorCode);
		if (!StringUtils.isEmpty(ErrorDetails))
			spIn.put("ERROR_DETAILS", ErrorDetails);
		if (!StringUtils.isEmpty(orderIndex))
			spIn.put("ORDER_INDEX", orderIndex);
		if (!StringUtils.isEmpty(messageOid))
			spIn.put("MESSAGE_OID", messageOid);
		if (!StringUtils.isEmpty(purpose))
			spIn.put("PURPOSE", purpose);
		if (!StringUtils.isEmpty(senderMember))
			spIn.put("SENDER_MEMBER", senderMember);
		if (!StringUtils.isEmpty(senderReference))
			spIn.put("SENDER_REFERENCE", senderReference);
		if (!StringUtils.isEmpty(msgType))
			spIn.put("TYPE", msgType);
		if (!StringUtils.isEmpty(logNote))
			spIn.put("NOTES", logNote);
		if (e != null) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			ErrorDetails += e.getMessage();
			spIn.put("ERROR_DETAILS", ErrorDetails);
		}

		spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		if (newTx)
			ServiceExecuter.executeInNewTx(spIn);
		else
			ServiceExecuter.execute(spIn);
	}

	/**
	 * Basarili islem için Bildirim sistemini çağırır.
	 * 
	 * @param spIn
	 * @param orderIndex
	 * @param errorCode
	 * @param errorDescription
	 */
	public static void makeSuccessNotification(SP spIn, String orderIndex, boolean newTx) throws KSPException {
		try {
			makeNotification(spIn, ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE, orderIndex, "", "", "", "", "", "", newTx, null);
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
	}

	/**
	 * Hatali islem için Bildirim sistemini çağırır.
	 * 
	 * @param spIn
	 * @param orderIndex
	 * @param errorCode
	 * @param errorDescription
	 */
	public static void makeErrorNotification(SP spIn, String orderIndex, boolean newTx, Exception e) throws KSPException {
		try {
			String errorCode = new KSPException(e).getCode();

			makeNotification(spIn, errorCode, "", orderIndex, "", "", "", "", "", "", newTx, e);
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
	}

	public static void decreaseIISettlementDcAmount(IiSettlementDc iiSettlementDc, String sDecreaseAmount, String instID, String msgIdOid) throws KSPException {
		try {
			Session session  = HibernateUtil.getSession();
			
			int lockRetryCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("II_SETTLEMENT_DC_LOCK_RETRY_COUNT", "50").getKeyValue());
			int lockTimeOut    = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("II_SETTLEMENT_DC_LOCK_TIME_OUT", "1000").getKeyValue());

			try {
				int i = 0;
				while (i < lockRetryCount) {
					try {
						session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(iiSettlementDc);
						session.refresh(iiSettlementDc);
						break;
					}
					catch (Exception e) {
						if (i == (lockRetryCount - 1))
							ExceptionHandler.throwException(e);
						
						else {
							i++;
							Thread.sleep(lockTimeOut);
							continue;
						}
					}
				}
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
				throw new KSPException(ErrorConstants.X004_errorCode, "Kayıt kilitleme hatası. II_Settlement_Dc");
			}

			BigDecimal oldAmount = iiSettlementDc.getNetAmount();
			BigDecimal newAmount = new BigDecimal(sDecreaseAmount);
			newAmount = oldAmount.subtract(newAmount);
			
			iiSettlementDc.setNetAmount(newAmount);
			iiSettlementDc.setInstId(Long.parseLong(instID));
			
			EntityUtil.saveOrUpdateEntity(iiSettlementDc);
			session.flush();

			HibernateUtil.evict(iiSettlementDc);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(String sMsgIdOid, String sOrderCOunt) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT);
		spIn.put("MESSAGE_OID", sMsgIdOid);
		spIn.put("ORDER_COUNT", sOrderCOunt);
		ServiceExecuter.executeInNewTx(spIn);
	}


	public static SP call_ACCESS_CONTROL_GET_MSG_FUNCTION(String msgFuncCode) throws KSPException {
		SP spMsgFunc = new SP();
		spMsgFunc.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
		spMsgFunc.put("MSG_FUNC_CODE", msgFuncCode);
		return ServiceExecuter.execute(spMsgFunc);
	}

	public static String getXMarketOid(String sXmarketCode) throws KSPException {
		SP spHisseSenedi = new SP();
		spHisseSenedi.put("XMARKET_CODE", sXmarketCode);
		spHisseSenedi.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_XMARKET);
		spHisseSenedi = ServiceExecuter.execute(spHisseSenedi);
		String sXmarketObjid = spHisseSenedi.getAsString("XMARKET_OID");

		return sXmarketObjid;
	}

	public static String getAS19MbrTAVBPref(String sIIMbrIdOid) throws KSPException {
		SP spIn = new SP();
		spIn.put("II_MBR_ID_OID", sIIMbrIdOid);
		spIn.setServiceName(MksServiceEnum.AS19_GET_MBR_TAVB_PREFERENCE);
		spIn = ServiceExecuter.execute(spIn);
		String sFlag = "";
		if (spIn.existsKey("FLAG"))
			sFlag = spIn.getAsString("FLAG");
		return sFlag;
	}

	public static SettlementCalender getSettlementCalendar(String micOid, String marketOid, String exchTranDate) throws KSPException {

		try {
			SettlementCalender settCalender = null;

			Session session = HibernateUtil.getSession();

			String strQuery = "select sc from SettlementCalender sc where sc.micOid = :micOid "
					+ "   and sc.marketOid = :marketOid  and sc.exchTranDate = TO_DATE( :exchTranDate , 'YYYYMMDD') ";

			Query<?> query = session.createQuery(strQuery);

			query.setParameter("micOid", micOid);
			query.setParameter("marketOid", marketOid);
			query.setParameter("exchTranDate", exchTranDate);

			List list = query.list();
			if (list.size() == 1) {
				settCalender = (SettlementCalender) list.get(0);
			}

			return settCalender;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	public static SettlementCalenderLog getSettlementCalendarLog(String micOid, String marketOid, String exchTranDate, String recStat,
			boolean opStatNotIn)
			throws KSPException {
		SettlementCalenderLog settCalenderLog = null;
		try {

			Session session = HibernateUtil.getSession();

			String strQuery = "select scl from SettlementCalenderLog scl "
					+ " where scl.micOid = :micOid "
					+ "   and scl.marketOid = :marketOid "
					+ "   and scl.exchTranDate = TO_DATE( :exchTranDate , 'YYYYMMDD') "
					+ "   and scl.recStat = :recStat ";

			if (opStatNotIn)
				strQuery += "   and scl.opStat not in ('"
						+ TradeConstants.OP_STAT_ONAY + "','"
						+ TradeConstants.OP_STAT_IPTAL + "')";
			else
				strQuery += "   and scl.opStat in ('" + TradeConstants.OP_STAT_ONAY
						+ "','" + TradeConstants.OP_STAT_IPTAL + "')";

			Query<?> query = session.createQuery(strQuery);

			query.setParameter("micOid", micOid);
			query.setParameter("marketOid", marketOid);
			query.setParameter("exchTranDate", exchTranDate);
			query.setParameter("recStat", recStat);

			List list = query.list();
			if (list.size() > 0) {
				settCalenderLog = (SettlementCalenderLog) list.get(0);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return settCalenderLog;
	}

	public static SettlementCalenderLog getSettlementCalendarLog(String settCalenderLogOid) throws KSPException {
		SettlementCalenderLog settCalenderLog = null;
		try {

			Session session = HibernateUtil.getSession();

			String strQuery = "select scl from SettlementCalenderLog scl  where scl.objid = :objid ";

			Query<?> query = session.createQuery(strQuery);

			query.setParameter("objid", settCalenderLogOid);

			List list = query.list();
			if (list.size() > 0) {
				settCalenderLog = (SettlementCalenderLog) list.get(0);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return settCalenderLog;
	}

	// AS_UPDATE_INSTRUCTION_LIST
	public static SP updateInstructionList(SP spin) throws KSPException {
		try {

			SP srvOut = TradeUtil.call_ACCOUNT_GET_MEMBER(spin.getAsString("GON_UYE"), "");
			String mbrIdOid = srvOut.isEmpty() ? "" : srvOut.getAsString("MBR_OID");
			srvOut = TradeUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC_ByCode(spin.getAsString("ISIN"), spin.getAsString("MIC"));
			String isinMicOid = srvOut.isEmpty() ? "" : srvOut.getAsString("ISIN_MIC_OID");
			srvOut = TradeUtil.call_SECURITIES_GET_ADDITIONAL_DEF_ByCode(spin.getAsString("EK_TANIM"));
			String addDefCodeOid = srvOut.isEmpty() ? "" : srvOut.getAsString("ADD_DEF_OID");
			srvOut = TradeUtil.call_GET_SUBACCOUNT_FROM_CODE(spin.getAsString("GON_ALT_HESAP"));
			String subAccOID = srvOut.isEmpty() ? "" : srvOut.getAsString("subAccOid");
			updateInstructionList(mbrIdOid, isinMicOid, addDefCodeOid, subAccOID, spin.getAsString("SETTLEMENT_TYPE"), null);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	@SuppressWarnings("unchecked")
	public static void updateInstructionList(String mbrOid, String isinsMicOid, String secAddDefOid, String subAccOID, String settlementType, String messageOid) throws KSPException {
		Session session = null;
		try {
			String accClass = AK_TAKAS_HAVUZ_HESABI;
			if (settlementType.equals(KSPConstants.SETTLEMENT_TYPE_OPSIYON))
				accClass = OPSIYON_AK_TAKAS_HAVUZ_HESABI;
			else if (settlementType.equals(KSPConstants.SETTLEMENT_TYPE_REPO))
				accClass = REPO_AK_TAKAS_HAVUZ_HESABI;
			else if (settlementType.equals(KSPConstants.SETTLEMENT_TYPE_MKTR))
				accClass = MKTR_AK_TAKAS_HAVUZ_HESABI;
			else if (settlementType.equals(KSPConstants.SETTLEMENT_TYPE_SKP))
				accClass = SKP_AK_TAKAS_HAVUZ_HESABI;
			else if (settlementType.equals(KSPConstants.SETTLEMENT_TYPE_SKO))
				accClass = SKO_AK_TAKAS_HAVUZ_HESABI;

			session = HibernateUtil.getSession();
			Query q = session
					.createQuery("select inst from Instruction  inst, Account  acc "
							+ " where inst.addDefCodeOid=:adddefCode"
							+ " and inst.isinsMicOid=:isinsMicOid "
							+ " and inst.memberByFromMbrIdOid =:member"
							+ " and inst.instDate = to_date(:today,'yyyymmdd')"
							+ " and inst.accountByFromCsdAccIdOid = acc.objid "
							+ " and acc.accountClass.accClass =:accClass "
							+ " and inst.instStat in (:BB,:BK,:BH,:GO)"
							+ " and inst.subAccountByFromSubAccCodeOid =:subAccOID ");
			q.setParameter("member", mbrOid);
			q.setParameter("isinsMicOid", isinsMicOid);
			q.setParameter("adddefCode", secAddDefOid);
			q.setParameter("today", new MKKDateTime(true).toDateString());
			q.setParameter("accClass", accClass);
			q.setParameter("BB", BAKIYE_BEKLEYEN);
			q.setParameter("BK", BEKLEYEN);
			q.setParameter("BH", BAKIYE_HAZIR);
			q.setParameter("GO", ON_GIRIS);
			q.setParameter("subAccOID", subAccOID);

			List<Instruction> list = q.list();
			for (Instruction inst : list) {
				inst.setInstStatWithLog(messageOid, "TB");
				EntityUtil.saveOrUpdateEntity(inst);
			}

			session.flush();
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
	}

	public static SP call_NOTIFICATION_CONTROL_FOR_ABS(String mbrIdOid, String csdAccIdOid, String isinMicOid, String msgType,
			String userCode) throws KSPException {
		SP spNotifCtrl = new SP();
		spNotifCtrl.setServiceName(MksServiceEnum.NOTIFICATION_CONTROL_OR50_FOR_ABS);
		spNotifCtrl.put("FROM_MBR_ID_OID", mbrIdOid);
		spNotifCtrl.put("FROM_CSD_ACC_ID_OID", csdAccIdOid);
		spNotifCtrl.put("ISIN_MIC_OID", isinMicOid);
		spNotifCtrl.put("MSG_TYPE", msgType);
		spNotifCtrl.put("USER_CODE", userCode);
		return ServiceExecuter.execute(spNotifCtrl);
	}

	public static SP call_ACCESS_CONTROL_GET_USER_CODE_BY_MSG(String msgIdOid) throws KSPException {
		SP spMsg = new SP();
		spMsg.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_USER_CODE_BY_MSG);
		spMsg.put("MESSAGE_ID_OID", msgIdOid);
		return ServiceExecuter.execute(spMsg);
	}



	public static SP getAccClassSP(String accClassCode) throws KSPException {
		SP accClassSP = new SP();
		accClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_CLASS);
		accClassSP.put("ACC_CLASS", accClassCode);
		return ServiceExecuter.execute(accClassSP);
	}

	@MksService(serviceName = MksServiceEnum.AS_HAS_INV_SETT_DC_RECORD)
	public SP hasInvSettlementDcRecord(SP spin) throws KSPException {
		try {
			String settlementDate = spin.getAsString("SETT_DATE");
			String iIMbrId = spin.getAsString("MEMBER_ID");
			String iiMbrAccNo = spin.getAsString("ACC_NO");
			String mic = spin.existsKey("MIC") ? spin.getAsString("MIC") : "";
			String isin = spin.existsKey("ISIN") ? spin.getAsString("ISIN") : "";
			String addDefCode = spin.existsKey("ADD_DEF_CODE") ? spin.getAsString("ADD_DEF_CODE") : "";
			String dcFlag = spin.existsKey("DC_FLAG") ? spin.getAsString("DC_FLAG") : "";
			String settlementType = spin.existsKey("SETTLEMENT_TYPE") ? spin.getAsString("SETTLEMENT_TYPE") : "";

			SP srvOut = TradeUtil.call_ACCOUNT_GET_MEMBER(iIMbrId, "");
			String iiMbrIdOid = srvOut.getAsString("MBR_OID");

			String isinMicOid = "";
			if (!isin.equals("") && !mic.equals("")) {
				srvOut = TradeUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC_ByCode(isin, mic);
				isinMicOid = srvOut.getAsString("ISIN_MIC_OID");
			}
			String addDefCodeOid = "";
			if (!addDefCode.equals("")) {
				srvOut = TradeUtil.call_SECURITIES_GET_ADDITIONAL_DEF_ByCode(addDefCode);
				addDefCodeOid = srvOut.getAsString("ADD_DEF_OID");
			}

			if (TradeUtil.hasInvSettlementDcRecordAfterADate(settlementDate, iiMbrIdOid, "", iiMbrAccNo, isinMicOid, addDefCodeOid,
					dcFlag, ErrorConstants._0000_errorCode, settlementType))
				srvOut.put("EXIST", true);
			else
				srvOut.put("EXIST", false);

			return srvOut;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	public static SP getIISettlementDcByOID(SP spIn) throws KSPException {
		Session session = null;
		try {
			String settlementDate = spIn.getAsString("SETT_DATE");
			String iIMbrIdOID = spIn.getAsString("II_MBR_ID_OID");
			String isinMicOID = spIn.getAsString("ISIN_MIC_OID");
			String addDefCodeOID = spIn.getAsString("ADD_DEF_OID");
			String settlementType = spIn.existsKey("SETTLEMENT_TYPE") ? spIn.getAsString("SETTLEMENT_TYPE") : "";

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select iISettDc.dcFlag, iISettDc.netAmount from IiSettlementDc as iISettDc "
					+ "where            iISettDc.settlementDate = to_date(:settlementDate, 'YYYYMMDD') and "
					+ "iISettDc.mbrIdOid     like :iIMbrIdOID and "
					+ "iISettDc.isinMicOid   like :isinMicOid and "
					+ "iISettDc.addDefCodeOid like :addDefCodeOid and "
					+ "iISettDc.recStat = :status and "
					+ "iISettDc.settlementType like settType");
			query.setParameter("settlementDate", settlementDate);
			query.setParameter("iIMbrIdOID", iIMbrIdOID + "%");
			query.setParameter("isinMicOid", isinMicOID + "%");
			query.setParameter("addDefCodeOid", addDefCodeOID + "%");
			query.setParameter("status", STATUS_ACTIVE);
			query.setParameter("settType", settlementType + "%");

			SP spOut = new SP();
			List list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				Object[] row = (Object[]) list.get(i);
				spOut.put("TABLE", i, "DC_FLAG", (String) row[0]);
				spOut.put("TABLE", i, "NET_AMOUNT", ((BigDecimal) row[1]).intValue());
			}
			return spOut;

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	@MksService(serviceName = MksServiceEnum.UPDATE_TRADE_MBR_ACC_NO)
	public SP updateTradeMbrAccNo(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		InvSettlementDc isd;
		Query qtLoc;
		List list;
		try {
			String csdAccIdOid = spIn.getAsString("CSD_ACC_ID_OID");
			String newMbrAccNo = spIn.getAsString("MBR_ACC_NO");
			String settlementDate = spIn.getAsString("SETTLEMENT_DATE");
			session = HibernateUtil.getSession();
			qtLoc = session.createQuery(
					"select isd from InvSettlementDc as isd where isd.iiCsdAccIdOid=:csdAccIdOid and isd.settlementDate>=to_date(:setDate,'yyyyMMdd') ");
			qtLoc.setParameter("csdAccIdOid", csdAccIdOid);
			qtLoc.setParameter("setDate", settlementDate);
			list = qtLoc.list();
			for (int i = 0; i < list.size(); i++) {
				isd = (InvSettlementDc) list.get(i);
				isd.setIiMbrAccNoUpdate(newMbrAccNo);
				EntityUtil.saveOrUpdateEntity(isd);
			}

			session.flush();
			return spOut;
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		finally {

		}
		return null;
	}

	@MksService(serviceName = MksServiceEnum.AS_INSTRUCTION_CONTROL)
	public SP controlASInstructions(SP spin) throws KSPException {
		SP spOut = new SP();

		try {

			String settDate = spin.getAsString("SETTLEMENT_DATE");

			// KULLANILACAK TALİMAT KODLARI
			// Net
			SP spInstCodeYBSAC = TradeUtil.call_MKK_INST_FIND_INST_CODE(TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI);
			String instCodeOidYBSAC = spInstCodeYBSAC.getAsString("MKK_INST_CODE_OID");
			SP spInstCodeYBALC = TradeUtil.call_MKK_INST_FIND_INST_CODE(YATIRIMCI_ALACAK_AKTARIM_TALIMATI);
			String instCodeOidYBALC = spInstCodeYBALC.getAsString("MKK_INST_CODE_OID");
			// Brut
			SP spInstCodeBTSAC = TradeUtil.call_MKK_INST_FIND_INST_CODE(BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI);
			String instCodeOidBTSAC = spInstCodeBTSAC.getAsString("MKK_INST_CODE_OID");
			SP spInstCodeBTALC = TradeUtil.call_MKK_INST_FIND_INST_CODE(BRUT_YATIRIMCI_ALACAK_AKTARIM_TALIMATI);
			String instCodeOidBTALC = spInstCodeBTALC.getAsString("MKK_INST_CODE_OID");

			// KULLANILACAK ALT HESAP KODLARI
			SP spSubAccSERB = TradeUtil.call_GET_SUBACCOUNT_FROM_CODE(SERBEST);
			String subAccOidSERB = spSubAccSERB.getAsString("subAccOid");
			SP spSubAccBRUT = TradeUtil.call_GET_SUBACCOUNT_FROM_CODE(BRUT);
			String subAccOidBRUT = spSubAccBRUT.getAsString("subAccOid");
			SP spSubAccTAVB = TradeUtil.call_GET_SUBACCOUNT_FROM_CODE(TAV);
			String subAccOidTAVB = spSubAccTAVB.getAsString("subAccOid");

			// KULLANILACAK HATA KODLARI
			String errOid0000 = new ErrorCodeModel().findByErrorCode(ErrorConstants._0000_errorCode).getObjid();

			// KULLANILACAK HESAP SINIFI KODLARI
			// ----------------------------------------------------------------------------------------------------------------------
			// Hesap sınıflarını yeni bir transactionda çekmemizin nedeni
			// kontrol sqlinin rapords isimli ayrı bir pool kullanması.
			// Hibernate session mkkds kullandığı için aynı transactionda
			// çıktığımızda connection hatası almaktadır
			// ----------------------------------------------------------------------------------------------------------------------
			SP spAccClassAKTAH = TradeUtil.call_GET_ACCOUNT_GET_ACC_CLASS_IN_NEW_TX(AK_TAKAS_HAVUZ_HESABI);
			String accClassOidAKTAH = spAccClassAKTAH.getAsString("ACC_CLASS_OID");
			SP spAccClassSKNETHVZ = TradeUtil.call_GET_ACCOUNT_GET_ACC_CLASS_IN_NEW_TX(SK_NETLESTIRME_HAVUZU);
			String accClassOidSKNETHVZ = spAccClassSKNETHVZ.getAsString("ACC_CLASS_OID");
			SP spAccClassAKHATAP = TradeUtil.call_GET_ACCOUNT_GET_ACC_CLASS_IN_NEW_TX(AK_HATA_PORTFOY_HESABI);
			String accClassOidAKHATAP = spAccClassAKHATAP.getAsString("ACC_CLASS_OID");

			String[] HINT = new String[20];

			for (int i = 0; i < 20; i++) {
				HINT[i] = CacheUtil.getGeneralParamByKeyCode("HINT_GU42_" + String.valueOf(i + 1), "").getKeyValue();
			}

			StringBuilder sqlSb = new StringBuilder();
			SP spSql = new SP();

			sqlSb.append("                                                                              SELECT " + HINT[0] + " FROM_MBR_ID_OID, ");
			sqlSb.append("                                                        FROM_CSD_ACC_ID_OID, ");
			sqlSb.append("                                                        FROM_SUB_ACC_CODE_OID, ");
			sqlSb.append("                                                        TO_MBR_ID_OID, ");
			sqlSb.append("                                                        TO_CSD_ACC_ID_OID, ");
			sqlSb.append("                                                        TO_SUB_ACC_CODE_OID, ");
			sqlSb.append("                                                        ISIN_MIC_OID, ");
			sqlSb.append("                                                        ADD_DEF_CODE_OID, ");
			sqlSb.append("                                                        SUM (AMOUNT) AS AMOUNT ");
			sqlSb.append("                                                   FROM (  SELECT " + HINT[1] + " ");
			sqlSb.append("                                                                 I.FROM_MBR_ID_OID, ");
			sqlSb.append("                                                                  I.FROM_CSD_ACC_ID_OID, ");
			sqlSb.append("                                                                  I.FROM_SUB_ACC_CODE_OID, ");
			sqlSb.append("                                                                  I.TO_MBR_ID_OID, ");
			sqlSb.append("                                                                  I.TO_CSD_ACC_ID_OID, ");
			sqlSb.append("                                                                  I.TO_SUB_ACC_CODE_OID, ");
			sqlSb.append("                                                                  I.ISIN_MIC_OID, ");
			sqlSb.append("                                                                  I.ADD_DEF_CODE_OID, ");
			sqlSb.append("                                                                  SUM (I.AMOUNT) AMOUNT ");
			sqlSb.append("                                                             FROM INSTRUCTIONS I ");
			sqlSb.append("                                                            WHERE     I.VL_END_DATE =   TO_DATE(?,'YYYYMMDD') ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", settDate);
			sqlSb.append("                                                                  AND I.INST_CODE_OID IN (?,?,?,?) ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", instCodeOidYBSAC);
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", instCodeOidYBALC);
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", instCodeOidBTALC);
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", instCodeOidBTSAC);
			sqlSb.append("                                                                  AND I.INST_STAT IN (?,?,?,?,?,?) ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", BAKIYE_BEKLEYEN);
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", BAKIYE_HAZIR);
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", BEKLEYEN);
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", ON_GIRIS);
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", GERCEKLESTI);
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", TALIMAT_BLOKE);
			sqlSb.append("                                                                  AND I.RECORD_STATUS = 'A' ");
			sqlSb.append("                                                         GROUP BY I.FROM_MBR_ID_OID, ");
			sqlSb.append("                                                                  I.FROM_CSD_ACC_ID_OID, ");
			sqlSb.append("                                                                  I.FROM_SUB_ACC_CODE_OID, ");
			sqlSb.append("                                                                  I.TO_MBR_ID_OID, ");
			sqlSb.append("                                                                  I.TO_CSD_ACC_ID_OID, ");
			sqlSb.append("                                                                  I.TO_SUB_ACC_CODE_OID, ");
			sqlSb.append("                                                                  I.ISIN_MIC_OID, ");
			sqlSb.append("                                                                  I.ADD_DEF_CODE_OID ");
			sqlSb.append("                                                         UNION ALL ");
			sqlSb.append("                                                         SELECT " + HINT[2] + " FROM_MBR_ID_OID, ");
			sqlSb.append("                                                                FROM_CSD_ACC_ID_OID, ");
			sqlSb.append("                                                                FROM_SUB_ACC_CODE_OID, ");
			sqlSb.append("                                                                TO_MBR_ID_OID, ");
			sqlSb.append("                                                                TO_CSD_ACC_ID_OID, ");
			sqlSb.append("                                                                TO_SUB_ACC_CODE_OID, ");
			sqlSb.append("                                                                ISIN_MIC_OID, ");
			sqlSb.append("                                                                ADD_DEF_CODE_OID, ");
			sqlSb.append("                                                                (AMOUNT) AMOUNT ");
			sqlSb.append("                                                           FROM (SELECT " + HINT[3]);
			sqlSb.append("                                                                       I.FROM_MBR_ID_OID, ");
			sqlSb.append("                                                                        I.FROM_CSD_ACC_ID_OID, ");
			sqlSb.append("                                                                        I.FROM_SUB_ACC_CODE_OID, ");
			sqlSb.append("                                                                        I.TO_MBR_ID_OID, ");
			sqlSb.append("                                                                        I.TO_CSD_ACC_ID_OID, ");
			sqlSb.append("                                                                        I.TO_SUB_ACC_CODE_OID, ");
			sqlSb.append("                                                                        I.ISIN_MIC_OID, ");
			sqlSb.append("                                                                        I.ADD_DEF_CODE_OID, ");
			sqlSb.append("                                                                        I.AMOUNT AMOUNT ");
			sqlSb.append("                                                                   FROM INSTRUCTIONS I ");
			sqlSb.append("                                                                 WHERE I.VL_END_DATE = to_date(?,'YYYYMMDD') ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", settDate);
			sqlSb.append("                                                                        AND I.INST_CODE_OID IN (?,?) ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", instCodeOidYBSAC);
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", instCodeOidBTSAC);
			sqlSb.append("                                                                        AND i.INST_STAT = ? ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", KALAN_IPTAL);
			sqlSb.append("                                                                        AND I.RECORD_STATUS = 'A' ");
			sqlSb.append("                                                                        AND I.AMOUNT<>I.REMAINDER ");
			sqlSb.append("                                                                 UNION ALL ");
			sqlSb.append("                                                                 SELECT " + HINT[5]);
			sqlSb.append("                                                                       I.FROM_MBR_ID_OID, ");
			sqlSb.append("                                                                        I.FROM_CSD_ACC_ID_OID, ");
			sqlSb.append("                                                                        I.FROM_SUB_ACC_CODE_OID, ");
			sqlSb.append("                                                                        I.TO_MBR_ID_OID, ");
			sqlSb.append("                                                                        I.TO_CSD_ACC_ID_OID, ");
			sqlSb.append("                                                                        I.TO_SUB_ACC_CODE_OID, ");
			sqlSb.append("                                                                        I.ISIN_MIC_OID, ");
			sqlSb.append("                                                                        I.ADD_DEF_CODE_OID, ");
			sqlSb.append("                                                                        I.AMOUNT  AMOUNT ");
			sqlSb.append("                                                                   FROM INSTRUCTIONS I ");
			sqlSb.append("                                                                   WHERE I.VL_END_DATE = to_date(?,'YYYYMMDD') ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", settDate);
			sqlSb.append("                                                                        AND I.INST_CODE_OID IN (?,?)  ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", instCodeOidYBALC);
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", instCodeOidBTALC);
			sqlSb.append("                                                                        AND i.INST_STAT = ? ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", KALAN_IPTAL);
			sqlSb.append("                                                                         AND I.AMOUNT<>I.REMAINDER");
			sqlSb.append("                                                                        AND I.RECORD_STATUS = 'A') ");
			sqlSb.append("                                                          WHERE AMOUNT > 0) A ");
			sqlSb.append("                                               GROUP BY FROM_MBR_ID_OID, ");
			sqlSb.append("                                                        FROM_CSD_ACC_ID_OID, ");
			sqlSb.append("                                                        FROM_SUB_ACC_CODE_OID, ");
			sqlSb.append("                                                        TO_MBR_ID_OID, ");
			sqlSb.append("                                                        TO_CSD_ACC_ID_OID, ");
			sqlSb.append("                                                        TO_SUB_ACC_CODE_OID, ");
			sqlSb.append("                                                        ISIN_MIC_OID, ");
			sqlSb.append("                                                        ADD_DEF_CODE_OID ");
			sqlSb.append("                                               MINUS                                            /* AK= SK, hatasız, borçlu */ ");
			sqlSb.append("( SELECT " + HINT[7] + " FROM_MBR_ID_OID, ");
			sqlSb.append("FROM_CSD_ACC_ID_OID, ");
			sqlSb.append("FROM_SUB_ACC_CODE_OID, ");
			sqlSb.append("TO_MBR_ID_OID, ");
			sqlSb.append("TO_CSD_ACC_ID_OID, ");
			sqlSb.append("TO_SUB_ACC_CODE_OID, ");
			sqlSb.append("ISIN_MIC_OID, ");
			sqlSb.append("ADD_DEF_CODE_OID, ");
			sqlSb.append("SUM (amount) AS AMOUNT ");
			sqlSb.append("FROM (SELECT " + HINT[8] + " ISD.II_MBR_ID_OID AS FROM_MBR_ID_OID, ");
			sqlSb.append("ISD.II_CSD_ACC_ID_OID AS FROM_CSD_ACC_ID_OID, ");
			sqlSb.append("? AS FROM_SUB_ACC_CODE_OID, ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", subAccOidTAVB);
			sqlSb.append("ISD.II_MBR_ID_OID AS TO_MBR_ID_OID, ");
			sqlSb.append("(SELECT " + HINT[9] + " ");
			sqlSb.append("AIM.CSD_ACC_ID_OID ");
			sqlSb.append("FROM ACCS_IN_MBRS AIM, ACCOUNTS ACC ");
			sqlSb.append("WHERE     ISD.II_MBR_ID_OID = AIM.MBR_ID_OID ");
			sqlSb.append("AND ACC.ACC_CLASS_OID = ? ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", accClassOidAKTAH);
			sqlSb.append("AND AIM.RECORD_STATUS = 'A' ");
			sqlSb.append("AND ACC.RECORD_STATUS = 'A' ");
			sqlSb.append("AND AIM.CSD_ACC_ID_OID = ACC.OBJID) ");
			sqlSb.append("AS TO_CSD_ACC_ID_OID, ");
			sqlSb.append("DECODE (ISD.SETTLEMENT_TYPE,  'N', ?,  'B', ?) ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", subAccOidSERB);
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", subAccOidBRUT);
			sqlSb.append("AS TO_SUB_ACC_CODE_OID, ");
			sqlSb.append("ISD.ISIN_MIC_OID, ");
			sqlSb.append("ISD.ADD_DEF_CODE_OID, ");
			sqlSb.append("ISD.AMOUNT ");
			sqlSb.append("FROM INV_SETTLEMENT_DC ISD ");
			sqlSb.append("WHERE     ISD.SETTLEMENT_DATE = TO_DATE (?, 'YYYYMMDD') ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", settDate);
			sqlSb.append("AND ISD.II_MBR_ID_OID = ISD.CI_MBR_ID_OID ");
			sqlSb.append("AND ISD.ERROR_CODE_OID = ? ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", errOid0000);
			sqlSb.append("AND ISD.DC_FLAG = 'D' ");
			sqlSb.append("AND ISD.SETTLEMENT_TYPE IN (?, ?) ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", KSPConstants.SETTLEMENT_TYPE_NET);
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", KSPConstants.SETTLEMENT_TYPE_BRUT);
			sqlSb.append("AND ISD.RECORD_STATUS = 'A' ");
			sqlSb.append("AND ISD.OP_STAT = 'A' ");
			sqlSb.append("AND EXISTS ");
			sqlSb.append("(SELECT " + HINT[10] + " ");
			sqlSb.append("1 ");
			sqlSb.append("FROM ACCS_IN_MBRS AIM, ACCOUNTS ACC ");
			sqlSb.append("WHERE     ISD.II_MBR_ID_OID = AIM.MBR_ID_OID ");
			sqlSb.append("AND ACC.ACC_CLASS_OID = ? ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", accClassOidAKTAH);
			sqlSb.append("AND AIM.RECORD_STATUS = 'A' ");
			sqlSb.append("AND ACC.RECORD_STATUS = 'A' ");
			sqlSb.append("AND AIM.CSD_ACC_ID_OID = ACC.OBJID) ");
			sqlSb.append("                                                          UNION ALL                            /* AK<> SK, hatasız, borçlu */ ");
			sqlSb.append("                                                          SELECT " + HINT[11] + " ISD.CI_MBR_ID_OID FROM_MBR_ID_OID, ");
			sqlSb.append("                                                                 ISD.II_CSD_ACC_ID_OID FROM_CSD_ACC_ID_OID, ");
			sqlSb.append("                                                                 ? FROM_SUB_ACC_CODE_OID, ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", subAccOidTAVB);
			sqlSb.append("                                                                 ISD.CI_MBR_ID_OID TO_MBR_ID_OID, ");
			sqlSb.append("                                                                 AIM.CSD_ACC_ID_OID TO_CSD_ACC_ID_OID, ");
			sqlSb.append("                                                                 DECODE (ISD.SETTLEMENT_TYPE, 'N',?,'B',?) ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", subAccOidSERB);
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", subAccOidBRUT);
			sqlSb.append("                                                                    TO_SUB_ACC_CODE_OID, ");
			sqlSb.append("                                                                 ISD.ISIN_MIC_OID, ");
			sqlSb.append("                                                                 ISD.ADD_DEF_CODE_OID, ");
			sqlSb.append("                                                                 ISD.AMOUNT AS AMOUNT ");
			sqlSb.append("                                                            FROM INV_SETTLEMENT_DC ISD, ");
			sqlSb.append("                                                                 CI_POOLS CP, ");
			sqlSb.append("                                                                 ACCS_IN_MBRS AIM, ");
			sqlSb.append("                                                                 ACCOUNTS ACC ");
			sqlSb.append("                                                           WHERE     ISD.SETTLEMENT_DATE = TO_DATE (?, 'YYYYMMDD') ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", settDate);
			sqlSb.append("                                                                 AND ISD.II_MBR_ID_OID <> ISD.CI_MBR_ID_OID ");
			sqlSb.append("                                                                 AND ISD.ERROR_CODE_OID = ? ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", errOid0000);
			sqlSb.append("                                                                 AND ISD.DC_FLAG = 'D' ");
			sqlSb.append("                                                                                                                AND ISD.RECORD_STATUS = 'A' ");
			sqlSb.append("                                                                 AND ISD.OP_STAT = 'A' ");
			sqlSb.append("                                                                 AND ISD.SETTLEMENT_TYPE IN (?,?) ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", KSPConstants.SETTLEMENT_TYPE_NET);
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", KSPConstants.SETTLEMENT_TYPE_BRUT);
			sqlSb.append("                                                                 AND ISD.II_CI_ACC_ID_OID = CP.II_CI_ACC_ID_OID ");
			sqlSb.append("                                                                 AND ISD.II_MBR_ID_OID = CP.II_MBR_ID_OID ");
			sqlSb.append("                                                                 AND ISD.CI_MBR_ID_OID = CP.CI_MBR_ID_OID ");
			sqlSb.append("                                                                 AND CP.CI_POOL_ACC_ID_OID = AIM.CSD_ACC_ID_OID ");
			sqlSb.append("                                                                 AND AIM.CSD_ACC_ID_OID = ACC.OBJID ");
			sqlSb.append("                                                                 AND acc.ACC_CLASS_OID = ? ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", accClassOidSKNETHVZ);
			sqlSb.append("                                                                 AND ISD.RECORD_STATUS = 'A' ");
			sqlSb.append("                                                                 AND AIM.RECORD_STATUS = 'A' ");
			sqlSb.append("                                                                 AND ACC.RECORD_STATUS = 'A' ");
			sqlSb.append("                                                                 AND CP.RECORD_STATUS = 'A' ");
			sqlSb.append("                                                          UNION ALL                           /* AK= SK, hatasız, alacaklı */ ");
			sqlSb.append("                                                          SELECT " + HINT[12] + " ISD.II_MBR_ID_OID FROM_MBR_ID_OID, ");
			sqlSb.append("                                                                 AIM.CSD_ACC_ID_OID FROM_CSD_ACC_ID_OID, ");
			sqlSb.append("                                                                 DECODE (ISD.SETTLEMENT_TYPE,  'N',?,  'B', ?) ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", subAccOidSERB);
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", subAccOidBRUT);
			sqlSb.append("                                                                    FROM_SUB_ACC_CODE_OID, ");
			sqlSb.append("                                                                 ISD.II_MBR_ID_OID TO_MBR_ID_OID, ");
			sqlSb.append("                                                                 ISD.II_CSD_ACC_ID_OID TO_CSD_ACC_ID_OID, ");
			sqlSb.append("                                                                 ? TO_SUB_ACC_CODE_OID, ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", subAccOidSERB);
			sqlSb.append("                                                                 ISD.ISIN_MIC_OID, ");
			sqlSb.append("                                                                 ISD.ADD_DEF_CODE_OID, ");
			sqlSb.append("                                                                 ISD.AMOUNT  AS AMOUNT ");
			sqlSb.append("                                                            FROM INV_SETTLEMENT_DC ISD, ");
			sqlSb.append("                                                                 ACCS_IN_MBRS AIM, ");
			sqlSb.append("                                                                 ACCOUNTS ACC ");
			sqlSb.append("                                                           WHERE     ISD.SETTLEMENT_DATE = TO_DATE (?, 'YYYYMMDD') ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", settDate);
			sqlSb.append("                                                                 AND ISD.II_MBR_ID_OID = ISD.CI_MBR_ID_OID ");
			sqlSb.append("                                                                 AND ISD.ERROR_CODE_OID = ? ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", errOid0000);
			sqlSb.append("                                                                 AND ISD.SETTLEMENT_TYPE IN ( ?,?) ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", KSPConstants.SETTLEMENT_TYPE_NET);
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", KSPConstants.SETTLEMENT_TYPE_BRUT);
			sqlSb.append("                                                                 AND ISD.DC_FLAG = 'C' ");
			sqlSb.append("                                                                                                                AND ISD.RECORD_STATUS = 'A' ");
			sqlSb.append("                                                                 AND ISD.OP_STAT = 'A' ");
			sqlSb.append("                                                                 AND ISD.II_MBR_ID_OID = AIM.MBR_ID_OID ");
			sqlSb.append("                                                                 AND AIM.CSD_ACC_ID_OID = ACC.OBJID ");
			sqlSb.append("                                                                 AND ACC.ACC_CLASS_OID = ? ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", accClassOidAKTAH);
			sqlSb.append("                                                                 AND ISD.RECORD_STATUS = 'A' ");
			sqlSb.append("                                                                 AND AIM.RECORD_STATUS = 'A' ");
			sqlSb.append("                                                                 AND ACC.RECORD_STATUS = 'A' ");
			sqlSb.append("                                                          UNION ALL                          /* AK<> SK, hatasız, alacaklı */ ");
			sqlSb.append("                                                          SELECT " + HINT[13] + " ISD.CI_MBR_ID_OID FROM_MBR_ID_OID, ");
			sqlSb.append("                                                                 AIM.CSD_ACC_ID_OID FROM_CSD_ACC_ID_OID, ");
			sqlSb.append("                                                                 DECODE (ISD.SETTLEMENT_TYPE,  'N',?,  'B',?) ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", subAccOidSERB);
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", subAccOidBRUT);
			sqlSb.append("                                                                    FROM_SUB_ACC_CODE_OID, ");
			sqlSb.append("                                                                 ISD.CI_MBR_ID_OID TO_MBR_ID_OID, ");
			sqlSb.append("                                                                 ISD.II_CSD_ACC_ID_OID TO_CSD_ACC_ID_OID, ");
			sqlSb.append("                                                                  ?  TO_SUB_ACC_CODE_OID, ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", subAccOidSERB);
			sqlSb.append("                                                                 ISD.ISIN_MIC_OID, ");
			sqlSb.append("                                                                 ISD.ADD_DEF_CODE_OID, ");
			sqlSb.append("                                                                 ISD.AMOUNT  AS AMOUNT ");
			sqlSb.append("                                                            FROM INV_SETTLEMENT_DC ISD, ");
			sqlSb.append("                                                                 CI_POOLS CP, ");
			sqlSb.append("                                                                 ACCS_IN_MBRS AIM, ");
			sqlSb.append("                                                                 ACCOUNTS ACC ");
			sqlSb.append("                                                           WHERE     ISD.SETTLEMENT_DATE = TO_DATE (?, 'YYYYMMDD') ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", settDate);
			sqlSb.append("                                                                 AND ISD.II_MBR_ID_OID <> ISD.CI_MBR_ID_OID ");
			sqlSb.append("                                                                 AND ISD.ERROR_CODE_OID = ? ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", errOid0000);
			sqlSb.append("                                                                 AND ISD.DC_FLAG = 'C' ");
			sqlSb.append("                                                                 AND ISD.II_CI_ACC_ID_OID = CP.II_CI_ACC_ID_OID ");
			sqlSb.append("                                                                 AND ISD.II_MBR_ID_OID = CP.II_MBR_ID_OID ");
			sqlSb.append("                                                                 AND ISD.SETTLEMENT_TYPE IN ( ?,?) ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", KSPConstants.SETTLEMENT_TYPE_NET);
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", KSPConstants.SETTLEMENT_TYPE_BRUT);
			sqlSb.append("                                                                 AND ISD.CI_MBR_ID_OID = CP.CI_MBR_ID_OID ");
			sqlSb.append("                                                                 AND CP.CI_POOL_ACC_ID_OID = AIM.CSD_ACC_ID_OID ");
			sqlSb.append("                                                                 AND ACC.ACC_CLASS_OID =  ? ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", accClassOidSKNETHVZ);
			sqlSb.append("                                                                 AND AIM.CSD_ACC_ID_OID = ACC.OBJID ");
			sqlSb.append("                                                                                                                AND ISD.RECORD_STATUS = 'A' ");
			sqlSb.append("                                                                 AND ISD.OP_STAT = 'A' ");
			sqlSb.append("                                                                 AND ISD.RECORD_STATUS = 'A' ");
			sqlSb.append("                                                                 AND AIM.RECORD_STATUS = 'A' ");
			sqlSb.append("                                                                 AND ACC.RECORD_STATUS = 'A' ");
			sqlSb.append("                                                                 AND CP.RECORD_STATUS = 'A' ");
			sqlSb.append("                                                          UNION ALL                 /* AK= SK veya AK<> SK, hatalı ,borçlu */ ");
			sqlSb.append("                                                          SELECT " + HINT[14] + " ISD.II_MBR_ID_OID FROM_MBR_ID_OID, ");
			sqlSb.append("                                                                 AIMAKHATAP.CSD_ACC_ID_OID FROM_CSD_ACC_ID_OID, ");
			sqlSb.append("                                                                 ? FROM_SUB_ACC_CODE_OID, ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", subAccOidTAVB);
			sqlSb.append("                                                                 ISD.II_MBR_ID_OID TO_MBR_ID_OID, ");
			sqlSb.append("                                                                 AIMAKTAH.CSD_ACC_ID_OID TO_CSD_ACC_ID_OID, ");
			sqlSb.append("                                                                 DECODE (ISD.SETTLEMENT_TYPE,  'N', ?,  'B',?) ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", subAccOidSERB);
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", subAccOidBRUT);
			sqlSb.append("                                                                    TO_SUB_ACC_CODE_OID, ");
			sqlSb.append("                                                                 ISD.ISIN_MIC_OID, ");
			sqlSb.append("                                                                 ISD.ADD_DEF_CODE_OID, ");
			sqlSb.append("                                                                 ISD.AMOUNT  AS AMOUNT ");
			sqlSb.append("                                                            FROM INV_SETTLEMENT_DC ISD, ");
			sqlSb.append("                                                                 ACCS_IN_MBRS AIMAKTAH, ");
			sqlSb.append("                                                                 ACCOUNTS ACCAKTAH, ");
			sqlSb.append("                                                                 ACCS_IN_MBRS AIMAKHATAP, ");
			sqlSb.append("                                                                 ACCOUNTS ACCAKHATAP ");
			sqlSb.append("                                                           WHERE     ISD.SETTLEMENT_DATE = TO_DATE (?, 'YYYYMMDD') ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", settDate);
			sqlSb.append("                                                                 AND ISD.ERROR_CODE_OID <> ? ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", errOid0000);
			sqlSb.append("                                                                 AND ISD.DC_FLAG = 'D' ");
			sqlSb.append("                                                                                                                AND ISD.RECORD_STATUS = 'A' ");
			sqlSb.append("                                                                 AND ISD.OP_STAT = 'A' ");
			sqlSb.append("                                                                 AND ISD.II_MBR_ID_OID = AIMAKTAH.MBR_ID_OID ");
			sqlSb.append("                                                                 AND AIMAKTAH.CSD_ACC_ID_OID = ACCAKTAH.OBJID ");
			sqlSb.append("                                                                 AND ACCAKTAH.ACC_CLASS_OID = ? ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", accClassOidAKTAH);
			sqlSb.append("                                                                 AND ISD.II_MBR_ID_OID = AIMAKHATAP.MBR_ID_OID ");
			sqlSb.append("                                                                 AND ISD.SETTLEMENT_TYPE IN ( ?,?) ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", KSPConstants.SETTLEMENT_TYPE_NET);
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", KSPConstants.SETTLEMENT_TYPE_BRUT);
			sqlSb.append("                                                                 AND AIMAKHATAP.CSD_ACC_ID_OID = ACCAKHATAP.OBJID ");
			sqlSb.append("                                                                 AND ACCAKHATAP.ACC_CLASS_OID = ? ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", accClassOidAKHATAP);
			sqlSb.append("                                                                 AND ISD.RECORD_STATUS = 'A' ");
			sqlSb.append("                                                                 AND AIMAKTAH.RECORD_STATUS = 'A' ");
			sqlSb.append("                                                                 AND ACCAKTAH.RECORD_STATUS = 'A' ");
			sqlSb.append("                                                                 AND AIMAKHATAP.RECORD_STATUS = 'A' ");
			sqlSb.append("                                                                 AND ACCAKHATAP.RECORD_STATUS = 'A' ");
			sqlSb.append("                                                          UNION ALL               /* AK= SK veya AK<> SK, hatalı ,alacaklı */ ");
			sqlSb.append("SELECT " + HINT[15] + " ISD.II_MBR_ID_OID FROM_MBR_ID_OID, ");
			sqlSb.append("(SELECT " + HINT[16] + " ");
			sqlSb.append("AIMAKTAH.CSD_ACC_ID_OID ");
			sqlSb.append("FROM ACCS_IN_MBRS AIMAKTAH, ACCOUNTS ACCAKTAH ");
			sqlSb.append("WHERE     ISD.II_MBR_ID_OID = AIMAKTAH.MBR_ID_OID ");
			sqlSb.append("AND ACCAKTAH.ACC_CLASS_OID = ? ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", accClassOidAKTAH);
			sqlSb.append("AND AIMAKTAH.RECORD_STATUS = 'A' ");
			sqlSb.append("AND ACCAKTAH.RECORD_STATUS = 'A' ");
			sqlSb.append("AND AIMAKTAH.CSD_ACC_ID_OID = ACCAKTAH.OBJID) ");
			sqlSb.append("FROM_CSD_ACC_ID_OID, ");
			sqlSb.append("DECODE (ISD.SETTLEMENT_TYPE,  'N', ?,  'B', ?) ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", subAccOidSERB);
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", subAccOidBRUT);
			sqlSb.append("FROM_SUB_ACC_CODE_OID, ");
			sqlSb.append("ISD.II_MBR_ID_OID TO_MBR_ID_OID, ");
			sqlSb.append("(SELECT " + HINT[17] + " ");
			sqlSb.append("AIMAKHATAP.CSD_ACC_ID_OID ");
			sqlSb.append("FROM ACCS_IN_MBRS AIMAKHATAP, ACCOUNTS ACCAKHATAP ");
			sqlSb.append("WHERE     ISD.II_MBR_ID_OID = AIMAKHATAP.MBR_ID_OID ");
			sqlSb.append("AND ACCAKHATAP.ACC_CLASS_OID = ? ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", accClassOidAKHATAP);
			sqlSb.append("AND AIMAKHATAP.RECORD_STATUS = 'A' ");
			sqlSb.append("AND ACCAKHATAP.RECORD_STATUS = 'A' ");
			sqlSb.append("AND AIMAKHATAP.CSD_ACC_ID_OID = ACCAKHATAP.OBJID) ");
			sqlSb.append("TO_CSD_ACC_ID_OID, ");
			sqlSb.append("? TO_SUB_ACC_CODE_OID, ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", subAccOidSERB);
			sqlSb.append("ISD.ISIN_MIC_OID, ");
			sqlSb.append("ISD.ADD_DEF_CODE_OID, ");
			sqlSb.append("ISD.AMOUNT AS AMOUNT ");
			sqlSb.append("FROM INV_SETTLEMENT_DC ISD ");
			sqlSb.append("WHERE     ISD.SETTLEMENT_DATE = TO_DATE (?, 'YYYYMMDD') ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", settDate);
			sqlSb.append("AND ISD.ERROR_CODE_OID <> ? ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", errOid0000);
			sqlSb.append("AND ISD.DC_FLAG = 'C' ");
			sqlSb.append("AND ISD.RECORD_STATUS = 'A' ");
			sqlSb.append("AND ISD.OP_STAT = 'A' ");
			sqlSb.append("AND ISD.SETTLEMENT_TYPE IN (?, ?) ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", KSPConstants.SETTLEMENT_TYPE_NET);
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", KSPConstants.SETTLEMENT_TYPE_BRUT);
			sqlSb.append("AND EXISTS ");
			sqlSb.append("(SELECT " + HINT[18] + " ");
			sqlSb.append("1 ");
			sqlSb.append("FROM ACCS_IN_MBRS AIMAKTAH, ACCOUNTS ACCAKTAH ");
			sqlSb.append("WHERE     ISD.II_MBR_ID_OID = AIMAKTAH.MBR_ID_OID ");
			sqlSb.append("AND ACCAKTAH.ACC_CLASS_OID = ? ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", accClassOidAKTAH);
			sqlSb.append("AND AIMAKTAH.RECORD_STATUS = 'A' ");
			sqlSb.append("AND ACCAKTAH.RECORD_STATUS = 'A' ");
			sqlSb.append("AND AIMAKTAH.CSD_ACC_ID_OID = ACCAKTAH.OBJID) ");
			sqlSb.append("AND EXISTS ");
			sqlSb.append("(SELECT " + HINT[19] + " ");
			sqlSb.append("1 ");
			sqlSb.append("FROM ACCS_IN_MBRS AIMAKHATAP, ACCOUNTS ACCAKHATAP ");
			sqlSb.append("WHERE     ISD.II_MBR_ID_OID = AIMAKHATAP.MBR_ID_OID ");
			sqlSb.append("AND ACCAKHATAP.ACC_CLASS_OID = ? ");
			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", accClassOidAKHATAP);
			sqlSb.append("AND AIMAKHATAP.RECORD_STATUS = 'A' ");
			sqlSb.append("AND ACCAKHATAP.RECORD_STATUS = 'A' ");
			sqlSb.append("AND AIMAKHATAP.CSD_ACC_ID_OID = ACCAKHATAP.OBJID) ");
			sqlSb.append("AND ISD.RECORD_STATUS = 'A' )");
			sqlSb.append("                                               GROUP BY FROM_MBR_ID_OID, ");
			sqlSb.append("                                                         FROM_CSD_ACC_ID_OID, ");
			sqlSb.append("                                                         FROM_SUB_ACC_CODE_OID, ");
			sqlSb.append("                                                         TO_MBR_ID_OID, ");
			sqlSb.append("                                                         TO_CSD_ACC_ID_OID, ");
			sqlSb.append("                                                         TO_SUB_ACC_CODE_OID, ");
			sqlSb.append("                                                         ISIN_MIC_OID, ");
			sqlSb.append("                                                         ADD_DEF_CODE_OID) ");
			spSql.put("SQL_STR", sqlSb.toString());
			SP spResultInst = executeSQL(spSql);

			if (!spResultInst.isEmpty()) {
				for (int i = 0; i < spResultInst.getSize("RESULT_TABLE"); i++) {
					spOut.put("RESULT_TABLE", i, "FROM_MBR_ID_OID", spResultInst.getAsString("RESULT_TABLE", i, "FROM_MBR_ID_OID"));
					spOut.put("RESULT_TABLE", i, "FROM_CSD_ACC_ID_OID", spResultInst.getAsString("RESULT_TABLE", i, "FROM_CSD_ACC_ID_OID"));
					spOut.put("RESULT_TABLE", i, "FROM_SUB_ACC_CODE_OID", spResultInst.getAsString("RESULT_TABLE", i, "FROM_SUB_ACC_CODE_OID"));
					spOut.put("RESULT_TABLE", i, "TO_MBR_ID_OID", spResultInst.getAsString("RESULT_TABLE", i, "TO_MBR_ID_OID"));
					spOut.put("RESULT_TABLE", i, "TO_CSD_ACC_ID_OID", spResultInst.getAsString("RESULT_TABLE", i, "TO_CSD_ACC_ID_OID"));
					spOut.put("RESULT_TABLE", i, "TO_SUB_ACC_CODE_OID", spResultInst.getAsString("RESULT_TABLE", i, "TO_SUB_ACC_CODE_OID"));
					spOut.put("RESULT_TABLE", i, "ISIN_MIC_OID", spResultInst.getAsString("RESULT_TABLE", i, "ISIN_MIC_OID"));
					spOut.put("RESULT_TABLE", i, "ADD_DEF_CODE_OID", spResultInst.getAsString("RESULT_TABLE", i, "ADD_DEF_CODE_OID"));
					spOut.put("RESULT_TABLE", i, "AMOUNT", spResultInst.getAsString("RESULT_TABLE", i, "AMOUNT"));
					spOut.put("RESULT_TABLE", i, "FROM_INV_RESULT", false);
				}
			}

			return spOut;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	private static SP executeSQL(SP spSql) throws KSPException {
		SP outBag = new SP();

		Connection connection = null;
		PreparedStatement pStatement = null;
		ResultSet rs = null;

		try {
			connection = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pStatement = JdbcUtil.prepareStatement(connection, spSql);
			rs = pStatement.executeQuery();

			int rowCounter = 0;
			while (rs.next()) {
				outBag.put("RESULT_TABLE", rowCounter, "FROM_MBR_ID_OID",
						rs.getString("FROM_MBR_ID_OID") == null ? "" : rs.getString("FROM_MBR_ID_OID"));
				outBag.put("RESULT_TABLE", rowCounter, "FROM_CSD_ACC_ID_OID",
						rs.getString("FROM_CSD_ACC_ID_OID") == null ? "" : rs.getString("FROM_CSD_ACC_ID_OID"));
				outBag.put("RESULT_TABLE", rowCounter, "FROM_SUB_ACC_CODE_OID",
						rs.getString("FROM_SUB_ACC_CODE_OID") == null ? "" : rs.getString("FROM_SUB_ACC_CODE_OID"));
				outBag.put("RESULT_TABLE", rowCounter, "TO_MBR_ID_OID", rs.getString("TO_MBR_ID_OID") == null ? "" : rs.getString("TO_MBR_ID_OID"));
				outBag.put("RESULT_TABLE", rowCounter, "TO_CSD_ACC_ID_OID",
						rs.getString("TO_CSD_ACC_ID_OID") == null ? "" : rs.getString("TO_CSD_ACC_ID_OID"));
				outBag.put("RESULT_TABLE", rowCounter, "TO_SUB_ACC_CODE_OID",
						rs.getString("TO_SUB_ACC_CODE_OID") == null ? "" : rs.getString("TO_SUB_ACC_CODE_OID"));
				outBag.put("RESULT_TABLE", rowCounter, "ISIN_MIC_OID", rs.getString("ISIN_MIC_OID") == null ? "" : rs.getString("ISIN_MIC_OID"));
				outBag.put("RESULT_TABLE", rowCounter, "ADD_DEF_CODE_OID",
						rs.getString("ADD_DEF_CODE_OID") == null ? "" : rs.getString("ADD_DEF_CODE_OID"));
				outBag.put("RESULT_TABLE", rowCounter, "AMOUNT", rs.getString("AMOUNT") == null ? "" : rs.getString("AMOUNT"));
				rowCounter++;
			} // end of for

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(rs);
			JdbcUtil.close(pStatement);
			JdbcUtil.close(connection);
		} // finally
		return outBag;

	}

	/**
	 * <b>Servis adi: </b>AS_GET_MBR_SETT_CONF_APPROVED <br>
	 * <b>Amac: </b> İlgili takas tarihi için onaylama yapmış saklamacı kurumu döndürür. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>SETTLEMENT_DATE, CI_MBR_ID_OID <br>
	 * <b>Output:</b>EXIST
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.AS_GET_MBR_SETT_CONF_APPROVED)
	public static SP getMbrSettConfApproved(SP spIn) throws KSPException {
		String settlementDate = spIn.getAsString("SETTLEMENT_DATE");
		String ciMbrIdOid = spIn.getAsString("CI_MBR_ID_OID");
		String xMarketOid = spIn.getAsString("XMARKET_OID");
		Session session = null;
		Iterator it = null;
		SP spout = new SP();
		spout.put("EXIST", false);

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session
					.createQuery("select msc from MbrSettlementConfirm msc "
							+ "where msc.settlementDate = to_date(:settlementDate,'YYYYMMDD') "
							+ "and msc.ciMbrIdOid = :ciMbrIdOid "
							+ "and msc.xmarketCodeOid = :xmarket_oid "
							+ "and msc.opStat = 'O' ");
			query.setParameter("settlementDate", settlementDate);
			query.setParameter("ciMbrIdOid", ciMbrIdOid);
			query.setParameter("xmarket_oid", xMarketOid);
			it = query.iterate();
			if (it.hasNext()) {
				spout.put("EXIST", true);
			}

			return spout;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.AS_GET_UNAUTHORIZED_MBR_TRADE_AUTH)
	public SP getUnauthorizedMbrTradeAuth(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		String settlDate = "";
		SP spMbrMicDef = null;
		MKKDateTime exchTransDate = null;
		try {
			session = HibernateUtil.getSession();

			// ////////////////////////////////////////////////////////////////////
			// Önce MBR_MIC_DEFS tablosunda TRADE_AUTH='N' olan kayıtlar çekilir
			// ////////////////////////////////////////////////////////////////////
			SP spTemp = new SP();
			spTemp.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_IN_MBR_MIC_DEFS_BY_AUTH_TYPE);
			spTemp.put("AUTH_TYPE", "TRADE_AUTH");
			spMbrMicDef = ServiceExecuter.execute(spTemp);

			int sizeMicdefList = spMbrMicDef.getSize("MBR_MIC_DEF_LIST");

			if (sizeMicdefList > 0) {

				// ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
				// Eğer MBR_MIC_DEFS tablosunda TRADE_AUTH='N' olan kayıt varsa
				// borsa işlem tarihi güncel tarih-1 olan gün için
				// SETTLEMENT_CALENDER
				// tablosunda takas tarihine bakılır.
				// ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
				exchTransDate = MKKDateTimeUtil.addDays(-1);
				settlDate = SettlementCalendarUtil.getSettlementDate(exchTransDate.toString(), KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI);
			}

			if (!"".equals(settlDate)) {

				// /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
				// Takas tarihi bulunduğu taktirde belirlenen takas tahihi ve
				// MBR_MIC_DEFS tablosundan çekilen üyeler için II_SETTLEMENT_DC
				// tablosundaki
				// kayıtlara bakılır. Bulunan kayıtlar içinde farklı üye kodu
				// olan kayıtlar dönülür.
				// /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

				if (!spMbrMicDef.isEmpty()) {
					Collection mbrMicDefList = new ArrayList();

					for (int i = 0; i < spMbrMicDef.getSize("MBR_MIC_DEF_LIST"); i++) {
						mbrMicDefList.add(spMbrMicDef.getAsString("MBR_MIC_DEF_LIST", i, "MBR_ID_OID"));
					}

					Query<?> query = session.createQuery("select iiSettDc from IiSettlementDc iiSettDc "
							+ "where iiSettDc.mbrIdOid in (:mbrMicDefList) "
							+ "and iiSettDc.settlementDate = to_date(:settlementDate,'YYYYMMDD') ");
					query.setParameterList("mbrMicDefList", mbrMicDefList);
					query.setParameter("settlementDate", settlDate);

					Iterator it = query.iterate();
					IiSettlementDc iiSettDc;
					HashSet mbrIdOidSet = new HashSet();
					int index = 0;

					while (it.hasNext()) {
						iiSettDc = (IiSettlementDc) it.next();
						if (mbrIdOidSet.add(iiSettDc.getMbrIdOid())) {
							spOut.put("MBR_ID_OID_LIST", index, "MBR_ID_OID", iiSettDc.getMbrIdOid());
							spOut.put("MBR_ID_OID_LIST", index, "ISIN",
									TradeUtil.call_SECURITIES_GET_DEFINED_ISIN_MIC_ByOid(iiSettDc.getIsinMicOid()).getAsString("ISIN"));
							spOut.put("MBR_ID_OID_LIST", index, "OP_DATE", exchTransDate.toString());
							index++;
						}
						HibernateUtil.evict(iiSettDc);
					}

				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	public static void saveTradePackageII(String msgOid, String settlementDate, SP spContent, BigDecimal ordercount) throws KSPException {
		SP spNewTradePackage = new SP();
		spNewTradePackage.setServiceName(MksServiceEnum.AS_NEW_TRADEPACKAGE);
		spNewTradePackage.put("MSG_OID", msgOid);
		spNewTradePackage.put("SETTLEMENT_DATE", settlementDate);
		spNewTradePackage.put("ORDER_COUNT", ordercount);
		spNewTradePackage.put("SP_TRADE_PACKAGE", spContent);
		ServiceExecuter.execute(spNewTradePackage);
	}// saveTradePackage

	public static void saveTradePackage(String msgOid, String settlementDate, String mbrOid, String isinMicOid, SP spContent, BigDecimal ordercount) throws KSPException {
		SP spNewTradePackage = new SP();
		spNewTradePackage.setServiceName(MksServiceEnum.AS_NEW_TRADEPACKAGE);
		spNewTradePackage.put("MSG_OID", msgOid);
		spNewTradePackage.put("SETTLEMENT_DATE", settlementDate);
		spNewTradePackage.put("MBR_OID", mbrOid);
		spNewTradePackage.put("ISINMIC_OID", isinMicOid);
		spNewTradePackage.put("ORDER_COUNT", ordercount);
		spNewTradePackage.put("SP_TRADE_PACKAGE", spContent);
		ServiceExecuter.execute(spNewTradePackage);
	}// saveTradePackage

	// PARAMETER_GET_TRADE_TRANS_PARAM
	@MksService(serviceName = MksServiceEnum.PARAMETER_GET_TRADE_TRANS_PARAM)
	public static SP getTradeTransParam(SP spin) throws KSPException {
		SP spout = new SP();
		String settlementType = spin.getAsString("SETTLEMENT_TYPE");
		try {

			if (KSPConstants.SETTLEMENT_TYPE_NET.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_REPO.equals(settlementType) 
					|| KSPConstants.SETTLEMENT_TYPE_MKTR.equals(settlementType) || KSPConstants.SETTLEMENT_TYPE_SKP.equals(settlementType) 
					|| KSPConstants.SETTLEMENT_TYPE_SKO.equals(settlementType)) {
				spout.put("SATIS_BKJ_START_TIME", CacheUtil.getGeneralParamByKeyCode("SATIS_BKJ_START_TIME", KSPConstants.DEFAULT_INST_START_TIME).getKeyValue());
				spout.put("SATIS_BKJ_END_TIME", CacheUtil.getGeneralParamByKeyCode("SATIS_BKJ_END_TIME", KSPConstants.DEFAULT_INST_END_TIME).getKeyValue());
				spout.put("SATIS_BKJ_START_TIME_BY_MINUTE", CacheUtil.getGeneralParamByKeyCode("SATIS_BKJ_START_TIME_BY_MINUTE", "0").getKeyValue());
				spout.put("SATIS_BKJ_END_TIME_BY_MINUTE", CacheUtil.getGeneralParamByKeyCode("SATIS_BKJ_END_TIME_BY_MINUTE", "0").getKeyValue());				
				spout.put("SATIS_BKJ_CZM_START_TIME", CacheUtil.getGeneralParamByKeyCode("SATIS_BKJ_CZM_START_TIME", KSPConstants.DEFAULT_INST_START_TIME).getKeyValue());
				spout.put("SATIS_BKJ_CZM_END_TIME", CacheUtil.getGeneralParamByKeyCode("SATIS_BKJ_CZM_END_TIME", KSPConstants.DEFAULT_INST_END_TIME).getKeyValue());
				spout.put("ALACAK_DGTM_START_TIME", CacheUtil.getGeneralParamByKeyCode("ALACAK_DGTM_START_TIME", KSPConstants.DEFAULT_INST_START_TIME).getKeyValue());
				spout.put("ALACAK_DGTM_END_TIME", CacheUtil.getGeneralParamByKeyCode("ALACAK_DGTM_END_TIME", KSPConstants.DEFAULT_INST_END_TIME).getKeyValue());
				spout.put("TAKAS_BORCKPT_START_TIME", CacheUtil.getGeneralParamByKeyCode("TAKAS_BORCKPT_START_TIME", KSPConstants.DEFAULT_INST_START_TIME).getKeyValue());
				spout.put("TAKAS_BORCKPT_END_TIME", CacheUtil.getGeneralParamByKeyCode("TAKAS_BORCKPT_END_TIME", KSPConstants.DEFAULT_INST_END_TIME).getKeyValue());
			}
			else if (KSPConstants.SETTLEMENT_TYPE_BRUT.equals(settlementType)) {
				spout.put("BRUT_SATIS_BKJ_START_TIME", CacheUtil.getGeneralParamByKeyCode("BRUT_SATIS_BKJ_START_TIME", KSPConstants.DEFAULT_INST_START_TIME).getKeyValue());
				spout.put("BRUT_SATIS_BKJ_END_TIME", CacheUtil.getGeneralParamByKeyCode("BRUT_SATIS_BKJ_END_TIME", KSPConstants.DEFAULT_INST_END_TIME).getKeyValue());
				spout.put("BRUT_SATIS_BKJ_START_TIME_BY_MINUTE", CacheUtil.getGeneralParamByKeyCode("BRUT_SATIS_BKJ_START_TIME_BY_MINUTE", "60").getKeyValue());
				spout.put("BRUT_SATIS_BKJ_END_TIME_BY_MINUTE", CacheUtil.getGeneralParamByKeyCode("BRUT_SATIS_BKJ_END_TIME_BY_MINUTE", "0").getKeyValue());				
				spout.put("BRUT_SATIS_BKJ_CZM_START_TIME",
						CacheUtil.getGeneralParamByKeyCode("BRUT_SATIS_BKJ_CZM_START_TIME", "000000").getKeyValue());
				spout.put("BRUT_SATIS_BKJ_CZM_END_TIME", CacheUtil.getGeneralParamByKeyCode("BRUT_SATIS_BKJ_CZM_END_TIME", KSPConstants.DEFAULT_INST_END_TIME).getKeyValue());
				spout.put("BRUT_ALACAK_DGTM_START_TIME", CacheUtil.getGeneralParamByKeyCode("BRUT_ALACAK_DGTM_START_TIME", KSPConstants.DEFAULT_INST_START_TIME).getKeyValue());
				spout.put("BRUT_ALACAK_DGTM_END_TIME", CacheUtil.getGeneralParamByKeyCode("BRUT_ALACAK_DGTM_END_TIME", KSPConstants.DEFAULT_INST_END_TIME).getKeyValue());
				spout.put("BRUT_TAKAS_BORCKPT_START_TIME",
				        CacheUtil.getGeneralParamByKeyCode("BRUT_TAKAS_BORCKPT_START_TIME", KSPConstants.DEFAULT_INST_START_TIME).getKeyValue());
				spout.put("BRUT_TAKAS_BORCKPT_END_TIME", CacheUtil.getGeneralParamByKeyCode("BRUT_TAKAS_BORCKPT_END_TIME", KSPConstants.DEFAULT_INST_END_TIME).getKeyValue());
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	public static String getMbrIdOidFromMbrBicCode(String bicCode, String cbFlag) throws KSPException {
		String mbrIdOid = "";
		try {
			Session session = HibernateUtil.getSession();
			String hqlForMbrBicCode = "select bic.mbrIdOid from MbrBicCode bic where bic.bicCode = :bicCode ";
			if (StringUtils.isNotBlank(cbFlag))
				hqlForMbrBicCode = hqlForMbrBicCode + "and bic.cbFlag = :cbFlag";
			Query<?> query = session.createQuery(hqlForMbrBicCode);
			query.setParameter("bicCode", bicCode);
			if (StringUtils.isNotBlank(cbFlag))
				query.setParameter("cbFlag", cbFlag);
			List list = query.list();
			if (list.size() > 0)
				mbrIdOid = (String) list.get(0);
			else
				throw new KSPException(ErrorConstants.AS018_errorCode);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return mbrIdOid;
	}

	/**
	 * As12 için işlem tarihini belirler Takas tarihi ile bu tarihin işlem tarihi arasındaki tarihlerden takas takvim listesinde kayıt olan tarihi döndürür (Yani tatil günlerini seçmez). Eğer
	 * bulamazsa güncel tarihi döndürür.
	 */
	public static String getAs12ExchangeDate(String sSettlementDate, String xmarketCode) throws KSPException {
		String sAs12ExchDate = new MKKDateTime(true).toDateString();
		String sAs10ExchDate = new MKKDateTime(true).toDateString();

		String exchTranDate = SettlementCalendarUtil.getExchTranDate(sSettlementDate, KSPConstants.MICS_XIST, xmarketCode);
		// Eğer takas tarihi için bir tane işlem tarihi varsa bunu döndürür.
		if (StringUtils.isNotBlank(exchTranDate))
			sAs10ExchDate = exchTranDate;

		// TAKAS TAKVIM listesinden Eğer takas tarihi için bir tane işlem tarihi
		// varsa bunu alırız
		MKKDateTime dAs10ExchDate = new MKKDateTime(sAs10ExchDate);
		MKKDateTime dSettlementDate = new MKKDateTime(sSettlementDate);
		if (!MKKDateTimeUtil.isBeforeDate(dAs10ExchDate, dSettlementDate))
			return sAs12ExchDate;
		// Aralıktaki tarihlerden Takas Takvim listesinde işlem olan için bir
		// tarih döndürür.
		int nCounter = 0;// sonsuz döngü oluşmasın diye.
		while (MKKDateTimeUtil.isBeforeDate(dAs10ExchDate, dSettlementDate) && nCounter < 100) {
			dAs10ExchDate = MKKDateTimeUtil.addDays(dAs10ExchDate, 1);
			nCounter++;
			if (SettlementCalendarUtil.isExchangeDateDefined(dAs10ExchDate.toString(), KSPConstants.MICS_XIST, xmarketCode))
				return dAs10ExchDate.toString();
		}
		return sAs12ExchDate;
	}

	public static String getMbrBicCode(String mbrId) throws KSPException {
		String bicCode = "";
		try {
			Session session = HibernateUtil.getSession();
			String hqlForMbrBicCode = "select bic.bicCode from MbrBicCode bic, Member m  where bic.mbrIdOid = m.objid and m.mbrId = :mbrId ";
			Query<?> query = session.createQuery(hqlForMbrBicCode);
			query.setParameter("mbrId", mbrId);
			List<?> list = query.list();
			if (!list.isEmpty())
				bicCode = (String) list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return bicCode;
	}

	public static void executeBalanceControlSQL(String msgIdOid, SP spIn, String accNo) throws KSPException {
		Connection connection = null;
		PreparedStatement pStatement = null;
		ResultSet rs = null;
		StringBuilder sqlSb = new StringBuilder();
		SP spSql = new SP();
		HashMap<String, String> foundInMkkBalList = new HashMap<String, String>();
		String mbrAccNoListStr = CacheUtil.getGeneralParamValue(TradeConstants.GENERAL_PARAM_BISTECH_BALANCE_CONTROL_ACCOUNTNO, TradeConstants.FROM_TVS_TBTAH_SERB);
		String[] mbrAccNoList = mbrAccNoListStr.split(",");
		try {
			sqlSb.append("SELECT isin_mic_oid, isin, SUM (balance) balance ");
			sqlSb.append("  FROM balances b, isins i, isins_mics im, accs_in_mbrs aim");
			sqlSb.append(" WHERE is_last = 'E'");
			sqlSb.append("   AND b.isin_mic_oid = im.objid  ");
			sqlSb.append("   AND i.objid = im.isin_oid ");
			sqlSb.append("   AND b.csd_acc_id_oid = aim.csd_acc_id_oid");
			sqlSb.append("   AND aim.mbr_id_oid = ?");
			sqlSb.append("   AND aim.mbr_acc_no in (");
			for (int i = 0; i < mbrAccNoList.length; i++) {
				sqlSb.append("?");
				if (i != mbrAccNoList.length - 1)
					sqlSb.append(",");
			}
			sqlSb.append(")");

			sqlSb.append("   AND balance > 0 ");
			sqlSb.append(" GROUP BY isin_mic_oid,isin ");
			sqlSb.append(" HAVING SUM (balance) > 0 ");

			spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", new MemberModel().findByMbrId(KSPConstants.TAKASBANK_CODE).getObjid());
			for (int i = 0; i < mbrAccNoList.length; i++)
				spSql.put("PARAMS", spSql.getSize("PARAMS"), "-1", StringUtils.remove(mbrAccNoList[i], "'"));

			spSql.put("SQL_STR", sqlSb.toString());

			connection = JdbcUtil.getConnection(KSPConstants.MKKDS);
			pStatement = JdbcUtil.prepareStatement(connection, spSql);
			rs = pStatement.executeQuery();

			SP spNotif = new SP();
			spNotif.putAll(spIn);
			spNotif.remove("PURPOSE");
			spNotif.remove("MSG_FUNCTION_OID");
			spNotif.put("PURPOSE", TradeConstants.PURPOSE_BISTECH_BALANCE_INFOS_COMPARISION);
			spNotif.put("ACC_NO", TradeConstants.FROM_TVS_TBTAH_SERB);
			spNotif.put("MEMBER", KSPConstants.TAKASBANK_CODE);

			int index = 0;
			BigDecimal differenceBalance = new BigDecimal(0);
			BigDecimal tvsAmount = new BigDecimal(0);
			BigDecimal mkkAmount = null;

			boolean notif = true;
			boolean foundMkkNotFoundTvs = false;
			while (rs.next()) {

				notif = true;
				foundMkkNotFoundTvs = false;
				mkkAmount = rs.getBigDecimal("BALANCE");

				for (int i = 0; i < spIn.getSize("TABLE"); i++) {

					tvsAmount = spIn.get("TABLE", i, "ADET").toBigDecimal();

					if (StringUtils.equals(spIn.getAsString("TABLE", i, "ISIN_MIC_OID"), rs.getString("isin_mic_oid"))) {
						foundMkkNotFoundTvs = true;
						if (tvsAmount.compareTo(mkkAmount) == 0) {
							notif = false;
						}
						else {
							differenceBalance = tvsAmount.subtract(mkkAmount);
						}
						foundInMkkBalList.put(spIn.getAsString("TABLE", i, "ISIN_MIC_OID"), spIn.getAsString("TABLE", i, "ISIN_MIC_OID"));
						break;
					}
				}

				if (notif) {
					spNotif.put("LIST", index, "MKK_BALANCE", mkkAmount);
					spNotif.put("LIST", index, "TVS_AMOUNT", foundMkkNotFoundTvs ? tvsAmount : new BigDecimal("0"));
					spNotif.put("LIST", index, "BALANCE_ISIN", rs.getString("ISIN"));
					spNotif.put("LIST", index, "DIFFERENCE_AMOUNT", foundMkkNotFoundTvs ? differenceBalance : new BigDecimal(0).subtract(mkkAmount));
					index++;
				}
			}

			for (int i = 0; i < spIn.getSize("TABLE"); i++) { // takas ta var mkk da sıfır olan balance lar

				if (!foundInMkkBalList.containsKey(spIn.getAsString("TABLE", i, "ISIN_MIC_OID"))) {
					spNotif.put("LIST", index, "MKK_BALANCE", new BigDecimal(0));
					spNotif.put("LIST", index, "TVS_AMOUNT", spIn.get("TABLE", i, "ADET").toBigDecimal());
					spNotif.put("LIST", index, "BALANCE_ISIN", spIn.getAsString("TABLE", i, "ISIN"));
					spNotif.put("LIST", index, "DIFFERENCE_AMOUNT", spIn.get("TABLE", i, "ADET").toBigDecimal());
					index++;
				}
			}

			if (spNotif.getSize("LIST") > 0)
				TradeUtil.call_NOTIFICATION_MAKE_NOTIFICATION(ErrorConstants._0000_errorCode, spNotif);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.close(rs);
			JdbcUtil.close(pStatement);
			JdbcUtil.close(connection);
		}
	}

	/**
	 * HTR ve OSBA sürecleri için talimat oluşturur.
	 * 
	 * @param date
	 * @param sdrMbrOid
	 * @param rcvMbrOid
	 * @param sdrAccOid
	 * @param rcvAccOid
	 * @param sdrSubAccOid
	 * @param rcvSubAccOid
	 * @param isinMicOid
	 * @param addDefCodeOid
	 * @param amount
	 * @param instCode
	 * @param msgIdOid
	 * @param msgSeqNo
	 * @return
	 * @throws Exception
	 */
	public static SP createInstruction(String date, String sdrMbrOid, String rcvMbrOid, String sdrAccOid, String rcvAccOid, String sdrSubAccOid,
			String rcvSubAccOid, String isinMicOid, String addDefCodeOid, BigDecimal amount, String instCode, String msgIdOid, String msgSeqNo,
			String instStatus, BigDecimal priority, String pieced) throws KSPException {

		String talimatId = getTalimatID();

		MKKDateTime startDate = new MKKDateTime(true);
		MKKDateTime valorDate = new MKKDateTime(date);
		if (MKKDateTimeUtil.isBeforeDate(startDate, valorDate))
			startDate = valorDate;

		String startDateStr = startDate.toDateString();

		boolean fromHTR = (instCode.equals(KSPConstants.OSBA_HISSE_TERCIHLI_REPO_DONUS_TALIMATI) || instCode.equals(KSPConstants.OSBA_HISSE_TERCIHLI_REPO_BORC_IADE_TALIMATI)) ? true : false;

		SP instSp = new SP();
		instSp.setServiceName(MksServiceEnum.MKK_INST_FIND_INST_CODE);
		instSp.put("MKK_INST_CODE", instCode);
		instSp = ServiceExecuter.execute(instSp);
		String instCodeOid = instSp.getAsString("MKK_INST_CODE_OID");

		if (priority == null)
			priority = new BigDecimal(50);

		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);

		spIn.put("MKK_INST_ID", talimatId);
		spIn.put("MKK_INST_SEQ_NO", Integer.toString(1));
		spIn.put("MKK_INST_CODE_OID", instCodeOid);
		spIn.put("MKK_INST_DATE", date);
		spIn.put("MKK_INST_ADD_DEF_CODE_OID", addDefCodeOid);
		spIn.put("MKK_INST_STATUS", instStatus);
		spIn.put("MKK_INST_TIME", new MKKDateTime(false).toTimeString());
		spIn.put("MKK_INST_AMOUNT", amount);
		spIn.put("MKK_INST_REMAINDER", amount);
		spIn.put("MKK_INST_START_DATE", fromHTR ? new MKKDateTime(true).toDateString() : startDateStr);
		spIn.put("MKK_INST_START_TIME", KSPConstants.DEFAULT_INST_START_TIME);
		spIn.put("MKK_INST_END_DATE", fromHTR ? new MKKDateTime(true).toDateString() : startDateStr);
		spIn.put("MKK_INST_END_TIME", KSPConstants.DEFAULT_INST_END_TIME);
		spIn.put("MKK_INST_PIECED", pieced);
		spIn.put("MKK_INST_PRIORITY", priority);
		spIn.put("MKK_INST_FROM_MEMBER_OID", sdrMbrOid);
		spIn.put("MKK_INST_TO_MEMBER_OID", rcvMbrOid);
		spIn.put("MKK_INST_FROM_ACC_OID", sdrAccOid);
		spIn.put("MKK_INST_TO_ACC_OID", rcvAccOid);
		spIn.put("MKK_INST_ISINMIC_OID", isinMicOid);
		spIn.put("MKK_INST_FROM_SUB_OID", sdrSubAccOid);
		spIn.put("MKK_INST_TO_SUB_OID", rcvSubAccOid);
		spIn.put("MKK_INST_CSD_PRIORITY", new BigDecimal("0"));
		if (StringUtils.isNotEmpty(msgSeqNo))
			spIn.put("MKK_INST_MSG_SEQ_NO", msgSeqNo);
		else
			spIn.put("MKK_INST_MSG_SEQ_NO", "1");

		spIn.put("MKK_INST_MSG_ID_OID", msgIdOid);

		return ServiceExecuter.execute(spIn);
	}

	public static String getMemberId(String memberIdOid) throws KSPException {
		Member member = CacheHelper.getCacheByOid(memberIdOid, Member.class);
		return member != null ? member.getMbrId() : null;
	}

	public static String getMemberOid(String memberId) throws KSPException {
		Member member = new MemberModel().findByMbrId(memberId);
		return member != null ? member.getObjid() : null;
	}

	public static String getSubAccOid(String subAccountCode) throws KSPException {
		SP tmp = new SP();
		SP subAccountOutSP;
		tmp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
		tmp.put("subAccCode", subAccountCode);
		subAccountOutSP = ServiceExecuter.execute(tmp);

		return subAccountOutSP.existsKey("subAccOid") ? subAccountOutSP.getAsString("subAccOid") : null;
	}

	public static String getSubAccCode(String subAccountOid) throws KSPException {
		SP tmp = new SP();
		SP subAccountOutSP;
		tmp.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_OID);
		tmp.put("subAccOid", subAccountOid);
		subAccountOutSP = ServiceExecuter.execute(tmp);

		return subAccountOutSP.existsKey("subAccCode") ? subAccountOutSP.getAsString("subAccCode") : null;
	}

	public static String getAddDefOid(String addDefCode) throws KSPException {
		SP tmp = new SP();
		tmp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
		tmp.put("ADD_DEF_CODE", addDefCode);
		tmp = ServiceExecuter.execute(tmp);

		return tmp.existsKey("ADD_DEF_OID") ? tmp.getAsString("ADD_DEF_OID") : null;
	}



	public static String getIsinOid(String isinCode) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
		spIn.put("ISIN", isinCode);
		SP spOut = ServiceExecuter.execute(spIn);
		if (spOut.existsKey("ISIN_OID"))
			return spOut.getAsString("ISIN_OID");

		return null;
	}

	public static String getAccountOidByClassAndMbrOid(String mbrOid, String accClass) throws KSPException {
		SP spOut = TradeUtil.call_ACCOUNT_GET_MBRACC_BY_CLASS(mbrOid, accClass);
		if (spOut.existsKey("ACC_OID"))
			return spOut.getAsString("ACC_OID");

		return null;
	}

	@SuppressWarnings("unchecked")
	public static Instruction findInstruction(String vlEndDate, String mbrOid, String isinMicOid, String instCode, String accOid, String fromOrToFlag, String instStat) throws KSPException {
		Iterator<Instruction> iterator = null;
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select ins from Instruction ins, InstructionCode instCode ");
			queryBuilder.append(" where ins.instCodeOid 	= instCode.objid ");
			queryBuilder.append("   and ins.vlEndDate		= to_date(:instDate,'YYYYMMDD')");
			queryBuilder.append("   and ins.isinsMicOid		= :isinsMicOid ");
			queryBuilder.append("   and ins.instStat		= :instStat ");
			queryBuilder.append("   and instCode.instCode	= :instCode ");

			if (StringUtils.equals(TradeConstants.FROM_FLAG, fromOrToFlag))
				queryBuilder.append("and ins.memberByFromMbrIdOid =:memberIdOid and ins.accountByFromCsdAccIdOid=:accountOid ");
			else if (StringUtils.equals(TradeConstants.TO_FLAG, fromOrToFlag))
				queryBuilder.append("and ins.memberByToMbrIdOid =:memberIdOid and ins.accountByToCsdAccIdOid=:accountOid ");

			Query<Instruction> query = session.createQuery(queryBuilder.toString());

			query.setParameter("instDate", vlEndDate);
			query.setParameter("memberIdOid", mbrOid);
			query.setParameter("isinsMicOid", isinMicOid);
			query.setParameter("instCode", instCode);
			if (StringUtils.isNotBlank(instStat))
				query.setParameter("instStat", instStat);
			else
				query.setParameter("instStat", KSPConstants.BAKIYE_BEKLEYEN);
			query.setParameter("accountOid", accOid);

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

	/**
	 * Talimatların mesajoid ve sıra no ile bulunduğu servisi çağırır.
	 * 
	 * @param msgOid
	 * @param msgSeqNo
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static String findInstructionByMsgOidAndSeqNo(String msgOid, String msgSeqNo, String instCode, String instStat) throws KSPException {
		Session session = null;
		Iterator<String> iterator = null;
		try {
			session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select ins.objid from Instruction ins, InstructionCode instCode");
			queryBuilder.append(" where ins.instCodeOid 	= instCode.objid");
			queryBuilder.append("   and ins.msgIdOid		= :msgIdOid");
			queryBuilder.append("   and ins.msgSeqNo		= :msgSeqNo");
			queryBuilder.append("   and instCode.instCode	= :instCode ");
			queryBuilder.append("   and ins.instStat		= :instStat");

			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter("msgIdOid", msgOid);
			query.setParameter("msgSeqNo", new BigDecimal(msgSeqNo));
			query.setParameter("instCode", instCode);
			query.setParameter("instStat", instStat);

			iterator = query.iterate();
			if (iterator.hasNext())
				return iterator.next().toString();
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
	public static BigDecimal getTotalNetAmount(String mbrIdOid, String isinMicOid, String dcFlag, String settType) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select invSettDc from InvSettlementDc as invSettDc ");
			queryBuilder.append(" where invSettDc.iiMbrIdOid 	= :iiMbrIdOid");
			queryBuilder.append("   and invSettDc.isinMicOid	= :isinMicOid");
			queryBuilder.append("   and invSettDc.dcFlag		= :dcFlag");
			queryBuilder.append("   and invSettDc.opStat 		= :opStat ");
			queryBuilder.append("   and invSettDc.settlementType= :settType");

			Query<InvSettlementDc> query = session.createQuery(queryBuilder.toString());
			query.setParameter("iiMbrIdOid", mbrIdOid);
			query.setParameter("isinMicOid", isinMicOid);
			query.setParameter("dcFlag", dcFlag);
			query.setParameter("opStat", KSPConstants.ACTIVE);
			query.setParameter("settType", settType);

			List<InvSettlementDc> resultList = query.list();
			BigDecimal totalNetAmount = new BigDecimal(0);
			for (InvSettlementDc invSettlementDc : resultList)
				totalNetAmount = totalNetAmount.add(invSettlementDc.getAmount());

			return totalNetAmount;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * AK havuzları; class = 12
	 */
	@SuppressWarnings("unchecked")
	public static HashMap<String, String> getAKHavuz(String accClassCode) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<Object[]> query = session.createQuery("select aim.memberByMbrIdOid.mbrId,  aim.account.objid from AccsInMbr aim where aim.account.accountClass.objid = :accClassOid ");

			HashMap<String, String> map = new HashMap<String, String>();

			query.setParameter("accClassOid", new AccountClassModel().findAccountClassByCode(accClassCode).getObjid());
			List<Object[]> list = query.list();
			for (Object[] objects : list)
				map.put(objects[0].toString(), objects[1].toString());

			return map;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	public static String getAKHavuz(String accClassCode, String mbrOid) throws KSPException {
		String accOid = "";
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select aim.account.objid from AccsInMbr aim where aim.account.accountClass.objid = :accClassOid and aim.memberByMbrIdOid.objid = :mbrOid ");

			query.setParameter("accClassOid", new AccountClassModel().findAccountClassByCode(accClassCode).getObjid());
			query.setParameter("mbrOid", mbrOid);
			List<?> list = query.list();
			if (list.size() > 0) {
				accOid = (String) list.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return accOid;
	}
	
	/**
	 * AK havuzları; class = 22
	 */
	public static HashMap<String, String> getHatasizAK() throws KSPException {
		return getHatasizAK(null);
	}
	
	@SuppressWarnings("unchecked")
	public static HashMap<String, String> getHatasizAK(Set<String> memberIdSet) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			String queryStr = "select aim.memberByMbrIdOid.mbrId,  aim.account.objid from AccsInMbr aim where aim.account.accountClass.objid = :pAKHATAP ";
			if(memberIdSet != null && !memberIdSet.isEmpty())
				queryStr += " and aim.memberByMbrIdOid.mbrId in (:memberList)";
			
			Query<Object[]> query = session.createQuery(queryStr);
			query.setParameter("pAKHATAP", new AccountClassModel().findAccountClassByCode(AK_HATA_PORTFOY_HESABI).getObjid());
			
			if(memberIdSet != null && !memberIdSet.isEmpty())
				query.setParameterList("memberList", memberIdSet);

			HashMap<String, String> map = new HashMap<>();
			List<Object[]> list = query.list();
			for (Object[] objects : list)
				map.put(objects[0].toString(), objects[1].toString());

			return map;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	@SuppressWarnings("unchecked")
	public static HashMap<String, String> getTAVBPreferences() throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<Object[]> query = session.createQuery("SELECT mbr.mbrId, pref.flag FROM MbrTavbPreference pref, Member mbr where mbr.objid = pref.iiMbrIdOid");

			HashMap<String, String> map = new HashMap<String, String>();
			List<Object[]> list = query.list();
			for (Object[] objects : list)
				map.put(objects[0] != null ? objects[0].toString() : "", objects[1] != null ? objects[1].toString() : "");

			return map;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	// Bir takas tarihi için işlem tarihini döndürür. Eğer birden fazla takas
	// tarihi varsa bugünü döndürür.
	public static String getAs10ExchangeDate(String sSettlementDate, String xmarketCode) throws KSPException {
		String exchTranDate = SettlementCalendarUtil.getExchTranDate(sSettlementDate, KSPConstants.MICS_XIST, xmarketCode);

		// Eğer takas tarihi için bir tane işlem tarihi varsa bunu döndürür.
		if (StringUtils.isNotBlank(exchTranDate))
			return exchTranDate;
		else
			return new MKKDateTime(true).toDateString();
	}

	public static List<String> getSystemErrorCodes() throws KSPException {
		String systemErrorCodeValue = CacheUtil.getGeneralParamValue(KSPConstants.GENERAL_PARAM_SYSTEM_ERROR_CODES, "");
		if (StringUtils.isNotEmpty(systemErrorCodeValue)) {
			String[] systemErrorCodes = systemErrorCodeValue.split(KSPConstants.GENERAL_PARAM_DELIMITER);
			List<String> systemErrorCodeList = new ArrayList<>();
			for (int i = 0; i < systemErrorCodes.length; i++)
				systemErrorCodeList.add(systemErrorCodes[i].trim());

			return systemErrorCodeList;
		}
		else
			return Arrays.asList(ErrorConstants.SYS0_errorCode, ErrorConstants.XS002_errorCode, ErrorConstants.XS003_errorCode, ErrorConstants.X004_errorCode, ErrorConstants.X013_errorCode);
	}

	public static String getIsinMicOid(String isin, String mic) throws KSPException {

		SP tmp = new SP();
		tmp.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
		tmp.put("ISIN", isin);

		if (mic == null || "".equals(mic)) {
			tmp = ServiceExecuter.execute(tmp);
			return tmp.isEmpty() ? null : tmp.getAsString("ISIN_MIC", 0, "ISIN_MIC_OID");
		}
		else {
			tmp.put("MIC", mic);
			tmp = ServiceExecuter.execute(tmp);
			return tmp.isEmpty() ? null : tmp.getAsString("ISIN_MIC_OID");
		}
	}

	public static String validateIsinMic(String isinMicOid, String userType, String msgType, String purpose) throws KSPException {

		if (isinMicOid == null) {
			throw new KSPException(ErrorConstants.H001_errorCode, "");
		}

		SP tmp = new SP();

		tmp.put("ISIN_MIC_OID", isinMicOid);
		tmp.put("USER_TYPE", userType);
		tmp.put("MSG_TYPE", msgType);
		tmp.put("MSG_FUNCTION", purpose);

		tmp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);

		tmp = ServiceExecuter.execute(tmp);
		return tmp.getAsString("ISIN_MIC_OID");
	}

	public static String validateMember(String mbrId, String userType, String msgType, String purpose, String senderOrReceiverFlag)
			throws KSPException {

		SP tmp = new SP();

		tmp.put("MEMBER_ID", mbrId);
		tmp.put("USER_TYPE", userType);
		tmp.put("MSG_TYPE", msgType);
		tmp.put("MSG_FUNCTION", purpose);
		tmp.put("SEND_OR_RECEIVE", senderOrReceiverFlag);

		tmp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);

		tmp = ServiceExecuter.execute(tmp);
		return tmp.getAsString("MBR_OID");
	}

	public static String validateAccount(String accNo, String mbrId, String userType, String msgType, String purpose, String senderOrReceiverFlag,
			String mic, String date) throws KSPException {

		SP tmp = new SP();

		tmp.put("MEMBER_ID", mbrId);
		tmp.put("ACC_NO", accNo);
		tmp.put("USER_TYPE", userType);
		tmp.put("MSG_TYPE", msgType);
		tmp.put("MSG_FUNCTION", purpose);

		tmp.put("SEND_OR_RECEIVE", senderOrReceiverFlag);
		tmp.put("MIC", mic);
		tmp.put("DATE", userType);

		tmp.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);

		tmp = ServiceExecuter.execute(tmp);
		return tmp.getAsString("ACC_OID");
	}

	public static String validateSecAddDefCode(String addDefCode, String mbrId, String userType, String msgType, String purpose,
			String senderOrReceiverFlag) throws KSPException {

		SP tmp = new SP();
		// (ADD_DEF_CODE , USER_TYPE, MSG_TYPE, MSG_FUNCTION ,
		// SENDER_RECEIVER,MBR_ID)
		tmp.put("ADD_DEF_CODE", addDefCode);
		tmp.put("MBR_ID", mbrId);
		tmp.put("USER_TYPE", userType);
		tmp.put("MSG_TYPE", msgType);
		tmp.put("MSG_FUNCTION", purpose);
		tmp.put("SENDER_RECEIVER", senderOrReceiverFlag);

		tmp.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);

		tmp = ServiceExecuter.execute(tmp);
		return tmp.getAsString("ADD_DEF_CODE_OID");
	}

	/**
	 * Bildirim sistemini çağırır.
	 * 
	 * @param spin
	 * @param orderIndex
	 * @param errorCode
	 * @param errorDescription
	 */
	public static void makeNotification(SP spin,
			String orderIndex,
			String errorCode,
			String errorDescription) throws KSPException {

		SP spNotification = new SP();

		spNotification.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		spNotification.putAll(spin);
		spNotification.put("ORDER_INDEX", orderIndex);
		spNotification.put("ERROR_CODE", errorCode);
		spNotification.put("ERROR_DETAILS", errorDescription);
		spNotification.put("LOG_RELATED_MSG_ID", spin.getAsString("MESSAGE_ID"));
		spNotification.put("LOG_RELATED_MSG_SEQ_NO", orderIndex);

		try {
			if (errorCode.equals(ErrorConstants._0000_errorCode))
				ServiceExecuter.execute(spNotification);
			else
				ServiceExecuter.executeInNewTx(spNotification);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * 
	 * @return
	 * @throws KSPException
	 */
	public static SP checkPrivilageForApprove(String islemTipi, String senderMemberCsv, String sender) throws KSPException, CSException {

		boolean hasApprovePriv = false;


		SP outSP = new SP();

		String prpsApprove = TradeConstants.PURPOSE_OI12_REPO_ONAY;

		SP tmp = new SP();
		tmp.put("USER_CODE", sender);
		tmp.put("MBR_ID", senderMemberCsv);
		tmp.put("MSG_TYPE", TradeConstants.OI_MESSAGE_TYPE);
		tmp.put("MSG_PURPOSE", prpsApprove);
		tmp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		SP tmpApr = ServiceExecuter.execute(tmp);
		hasApprovePriv = tmpApr.existsKey("AUTH_ID_OID");

		outSP.put("APPROVE_PRIV", hasApprovePriv);
		outSP.put("MSG_PURPOSE", prpsApprove);

		return outSP;
	}

	public static String getSecClassCodeByIsin(String isin) throws KSPException {

		SP tmp = new SP();
		tmp.put("ISIN", isin);
		tmp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
		tmp = ServiceExecuter.execute(tmp);
		return tmp.isEmpty() ? null : tmp.getAsString("SEC_CLASS_CODE");
	}

	public static String getAccId(String mbrId, String accOid) throws KSPException {
		SP mbrAccNoSp = new SP();
		mbrAccNoSp.put("MEMBER_ID", mbrId);
		mbrAccNoSp.put("ACC_OID", accOid);
		mbrAccNoSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		mbrAccNoSp = ServiceExecuter.execute(mbrAccNoSp);
		return mbrAccNoSp.existsKey("ACC_NO") ? mbrAccNoSp.getAsString("ACC_NO") : null;
	}

	public static String getAccClass(String mbrId, String accNo) throws KSPException {
		SP mbrAccNoSp = new SP();
		mbrAccNoSp.put("MEMBER_ID", mbrId);
		mbrAccNoSp.put("ACC_NO", accNo);
		mbrAccNoSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		mbrAccNoSp = ServiceExecuter.execute(mbrAccNoSp);

		return mbrAccNoSp.existsKey("ACC_CLASS") ? mbrAccNoSp.getAsString("ACC_CLASS") : null;

	}

	@MksService(serviceName = MksServiceEnum.AS_BISTECH_CSV)
	public void processMessage_CSV(SP orderSP) throws KSPException {

		String purpose = "";
		String csvHeaderString = orderSP.getAsString("CSV_HEADER_ROWS");
		StringBuilder sbldr = new StringBuilder();
		try {

			purpose = orderSP.getAsString("PURPOSE");
			sbldr.append(csvHeaderString).append(System.getProperty("line.separator")).append(orderSP.getAsString("CSV"));
			orderSP.put("XML", sbldr.toString());
			if (StringUtils.equals(purpose, TradeConstants.PURPOSE_SEND_SETTL_INFO_CSV)) {
				orderSP.put("SETTLEMENT_TYPE", KSPConstants.SETTLEMENT_TYPE_NET);
				AS110WS.createTradeCSV(orderSP);
			}
			else if (StringUtils.equals(purpose, TradeConstants.PURPOSE_CORRECT_INVS_TRADE_INFO_CSV)) {
				AS112WS.tradeCorrectionCSV(orderSP);
			}
			else if (StringUtils.equals(purpose, TradeConstants.PURPOSE_SEND_SETTL_INFO_CSV_BRUT)) {
				// AS140 Alım Satım Brüt Dosya Bilgilerinin Aktarımı Nasdaq
				orderSP.put("SETTLEMENT_TYPE", KSPConstants.SETTLEMENT_TYPE_BRUT);
				AS110WS.createTradeCSV(orderSP);
			}
			else if (StringUtils.equals(purpose, TradeConstants.PURPOSE_CORRECT_INVS_TRADE_INFO_CSV_BRUT)) {
				// //AS142 Alım Satım Brüt Düzeltme Bilgilerinin Alınması -
				orderSP.put("SETTLEMENT_TYPE", KSPConstants.SETTLEMENT_TYPE_BRUT);
				AS112WS.tradeCorrectionCSV(orderSP);
			}
			MessageDetailUtil.createMessageDetail(orderSP.getAsString("MESSAGE_OID"), "1", sbldr.toString(), ErrorConstants._0000_errorCode, true);
		}
		catch (Exception e) {
			if (sbldr.toString() != null) {
				if (e instanceof KSPException)
					MessageDetailUtil.createMessageDetailWithNewTrx(orderSP.getAsString("MESSAGE_OID"), "1", sbldr.toString(), (KSPException) e);
				else {
					KSPException kex = new KSPException(e);
					MessageDetailUtil.createMessageDetailWithNewTrx(orderSP.getAsString("MESSAGE_OID"), "1", sbldr.toString(), kex);
				}
			}
			ExceptionHandler.throwException(e);
		}
	}

	public static String getcsvRowFromMessageDetails(long msgSeqNo, String msgIdOid) throws KSPException {
		try {

			Query<Clob> query = HibernateUtil.getSession().createQuery("select m.messageDetail from MessageDetail m where m.msgIdOid = :msgIdOid and m.msgSeqNo = :msgSeqNo");
			query.setParameter("msgIdOid", msgIdOid);
			query.setParameter("msgSeqNo", msgSeqNo);

			@SuppressWarnings("unchecked")
			List<Clob> list = query.list();
			if (!list.isEmpty())
				return HibernateUtil.clobToString(list.get(0));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return "";
	}



	public static String getInstructionCode(String islemTipi) {
		String instCode = "";

		if (ISLEM_ALACAK_DAGITIM.equals(islemTipi)) {// ALACAK DAGITIM
			instCode = KSPConstants.OZEL_SEKTOR_ALACAK_DAGITIM_TALIMATI;
		}
		else if (ISLEM_BORC_IADE.equals(islemTipi)) {// BORC IADE
			instCode = KSPConstants.OZEL_SEKTOR_BORC_IADE_TALIMATI;
		}
		else if (ISLEM_REPO_GERI_DONUS.equals(islemTipi)) {// REPO GERI
		                                                   // DONUS
			instCode = KSPConstants.OZEL_SEKTOR_GERI_DONUS_TALIMATI;
		}
		else if (ISLEM_REPO.equals(islemTipi)) {// REPO
			instCode = KSPConstants.OZEL_SEKTOR_REPO_TALIMATI;
		}
		else if (ISLEM_BORC_KAPAMA.equals(islemTipi)) {// BORC KAPAMA
			instCode = KSPConstants.OZEL_SEKTOR_BORC_KAPAMA_TALIMATI;
		}
		else if (ISLEM_HISSE_TERCIHLI_REPO.equals(islemTipi)) {// HISSE_TERCIHLI_REPO
		                                                       // HR
			instCode = KSPConstants.OZEL_SEKTOR_HISSE_TERCIHLI_REPO_TALIMATI;
		}
		else if (ISLEM_HISSE_TERCIHLI_REPO_WS.equals(islemTipi)) {// HISSE_TERCIHLI_REPO
		                                                          // HD
			instCode = KSPConstants.OSBA_HISSE_TERCIHLI_REPO_DONUS_TALIMATI;
		}
		else if (ISLEM_HISSE_TERCIHLI_REPO_HI_WS.equals(islemTipi)) {// HISSE_TERCIHLI_REPO
		                                                             // HI
			instCode = KSPConstants.OSBA_HISSE_TERCIHLI_REPO_BORC_IADE_TALIMATI;
		}

		return instCode;
	}
	
	@SuppressWarnings("unchecked")
	public static String getAccountByChMbrCodeAndMbrIdAndAccountClass(String chMbrCode, String mbrId, String accountClass) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select aim.mbrAccNo");
			queryBuilder.append("   from AccsInMbr aim, Account acc, AccountClass accs ");
			queryBuilder.append("  where aim.chMbrCode =:chMbrCode                     ");
			queryBuilder.append("    and aim.memberByMbrIdOid.mbrId =:mbrId            ");
			queryBuilder.append("    and accs.accClass =:accountClass                  ");
			queryBuilder.append("    and aim.account.objid = acc.objid                 ");
			queryBuilder.append("    and acc.accountClass.objid = accs.objid           ");
			queryBuilder.append("  order by aim.openingTime desc                       ");
			
			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter("chMbrCode",		chMbrCode    );
			query.setParameter("mbrId", 		mbrId        );
			query.setParameter("accountClass", 	accountClass );

			List<String> list = query.list();
			
			if (!list.isEmpty())
				return list.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return "";
	}

}
