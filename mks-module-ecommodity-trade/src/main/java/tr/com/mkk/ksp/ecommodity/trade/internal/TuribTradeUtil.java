package tr.com.mkk.ksp.ecommodity.trade.internal;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DC_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SETTLEMENT_DATE;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommoditytrade.orm.ECTradeNetOrder;

public class TuribTradeUtil {

	@SuppressWarnings("unchecked")
	public static ECTradeNetOrder getECTradeNetOrder(String settlementDate, String memberOid, String isinMicOid, String addDefCodeOid, String dcFlag) throws KSPException {
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select etno from ECTradeNetOrder etno        ");
			queryBuilder.append(" where etno.settlementDate = :settlementDate ");
			queryBuilder.append("   and etno.mbrIdOid       = :mbrOid         ");
			queryBuilder.append("   and etno.isinMicOid     = :isinMicOid     ");
			queryBuilder.append("   and etno.addDefCodeOid  = :addDefCodeOid  ");
			queryBuilder.append("   and etno.dcFlag         = :dcFlag         ");

			Session session = HibernateUtil.getSession();
			
			Query<ECTradeNetOrder> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_SETTLEMENT_DATE  , settlementDate);
			query.setParameter(QUERY_PARAM_MBR_OID          , memberOid);
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID     , isinMicOid);
			query.setParameter(QUERY_PARAM_ADD_DEF_CODE_OID , addDefCodeOid);
			query.setParameter(QUERY_PARAM_DC_FLAG          , dcFlag);
			
			List<ECTradeNetOrder> orderList = query.list();
			if(!orderList.isEmpty())
				return orderList.get(0);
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

}
