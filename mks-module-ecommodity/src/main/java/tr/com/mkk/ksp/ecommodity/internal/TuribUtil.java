package tr.com.mkk.ksp.ecommodity.internal;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CONTRACT_NO;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.ecommodity.orm.ECBlockageOrder;
import tr.com.mkk.ksp.ecommodity.orm.ECInvGrossPreOrder;

@Component(name = MksComponent.EcommodityTrade)
public class TuribUtil {
	
	private TuribUtil() {
		
	}
	
	@SuppressWarnings("unchecked")
	public static List<ECBlockageOrder> getECBlockageOrder(String orderId, boolean isCancel, String marketType) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			String sqlParam = isCancel ? "e.cancelOrderId " : "e.orderId ";
			Query<ECBlockageOrder> query = session.createQuery("select e from ECBlockageOrder e where " + sqlParam + "= :orderId and marketType = :marketType");
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_ORDER_ID, orderId);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_MARKET_TYPE, marketType);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new ArrayList<>();
	}
	
	@SuppressWarnings("unchecked")
	public static List<ECBlockageOrder> getECBlockageOrderByMember(String orderId, String memberCode, boolean isCancel, String marketType) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			String sqlParam = isCancel ? "e.cancelOrderId " : "e.orderId ";
			Query<ECBlockageOrder> query = session.createQuery("select e from ECBlockageOrder e where " + sqlParam + "= :orderId and marketType = :marketType and mbrIdOid = :mbrIdOid");
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID, new MemberModel().findByMbrId(memberCode).getObjid());
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_ORDER_ID, orderId);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_MARKET_TYPE, marketType);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new ArrayList<>();
	}
	
	@SuppressWarnings("unchecked")
	public static ECInvGrossPreOrder getInvGrossPreOrder(String contractNo, boolean createFlag) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<ECInvGrossPreOrder> query = null;
			// calling from CreateContract, createFlag->true ------- calling from CancelContract , createFlag -> false
			if(createFlag)	
				query = session.createQuery("select gpo from ECInvGrossPreOrder gpo where contractNo = :contractNo and opStat != 'IP' and opStat != 'HT'");	
			else
				query = session.createQuery("select gpo from ECInvGrossPreOrder gpo where contractNo = :contractNo and opStat != 'IP' and opStat != 'HT' and opStat != 'OK'");
			
			query.setParameter(QUERY_PARAM_CONTRACT_NO, contractNo);
			List<ECInvGrossPreOrder> preOrderList = query.list();

			if (!preOrderList.isEmpty())
				return preOrderList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
	
	
	@SuppressWarnings("unchecked")
	public static ECInvGrossPreOrder checkDataFromInvGrossPreOrder(String contractNo) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder sql = new StringBuilder();
			sql.append("select gpo ");
			sql.append("  from ECInvGrossPreOrder gpo ");
			sql.append(" where gpo.contractNo = :contractNo");
			sql.append("   and gpo.opStat='ON' ");
			sql.append("   and gpo.contractType='B'");

			Query<ECInvGrossPreOrder> query = session.createQuery(sql.toString());
			query.setParameter(QUERY_PARAM_CONTRACT_NO, contractNo);
			List<ECInvGrossPreOrder> preOrderList = query.list();
			if (!preOrderList.isEmpty())
				return preOrderList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
	
	public static void callAccessControlAskForPrivilage(String sender, String senderMember, String msgType, String msgFunction) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		spIn.put(PARAM_KEY_USER_CODE, sender);
		spIn.put(PARAM_KEY_MBR_ID, senderMember);
		spIn.put(PARAM_KEY_MSG_TYPE, msgType);
		spIn.put(PARAM_KEY_MSG_PURPOSE, msgFunction);
		SP authSP = ServiceExecuter.executeInNewTx(spIn);
		if (authSP.isEmpty()) 
			throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderen kullanıcının, mesaj bazında yetkisi olmalıdır.");
	}
	
	public static void checkTradeDateBeforeTuribProdDate(String date1, String date2) throws CSException {
		try {
			MKKDateTime turibProdDate = new MKKDateTime(CacheUtil.getGeneralParamByKeyCode("TURIB_PROD_DATE_CONTROL").getKeyValue());

			if (StringUtils.isEmpty(date1) || StringUtils.isEmpty(date2))
				ExceptionHandler.throwCSException("Başlangıç ve Bitiş tarih parametresinin girilmesi zorunludur.");

			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(date2), MKKDateTimeUtil.addDays(0)))
				ExceptionHandler.throwCSException("Bitiş tarihi en fazla güncel tarih olmalıdır.");

			if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(date2), new MKKDateTime(date1)))
				ExceptionHandler.throwCSException("Başlangıç tarihi bitiş tarihinden büyük olamaz.");

			if (MKKDateTimeUtil.isAfterDate(MKKDateTimeUtil.addDays(new MKKDateTime(date1), +1), turibProdDate)
			        || MKKDateTimeUtil.isAfterDate(MKKDateTimeUtil.addDays(new MKKDateTime(date2), +1), turibProdDate))
				ExceptionHandler.throwCSException(turibProdDate.toFormatedString(MKKDateTimeFormat.Date_Dot) + " tarihinden önceki kayıtlar için raporlama yapılmaktadır. ");
		}
		catch (KSPException e) {
			ExceptionHandler.throwCSException(e);
		}
	}
}