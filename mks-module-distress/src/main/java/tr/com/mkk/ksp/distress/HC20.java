package tr.com.mkk.ksp.distress;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIST_LIST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SOURCE_DIST_BALANCE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TARGET_DIST_BALANCE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DIST_LIST_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REGISTRY_NO;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.distress.orm.DistressBalance;
import tr.com.mkk.ksp.distress.orm.DistressBalanceFixLog;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Distress)
public class HC20 implements KSPConstants{

	@MksService(serviceName = MksServiceEnum.MKK_HC20_FIX_INV_DIST_BALANCES)
	public SP fixInvDistBalances(SP spIn) throws KSPException {
		try {
			String registryNo = spIn.getAsString(PARAM_KEY_REGISTRY_NO);
			String msgIdOid   = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			
			if (StringUtils.isBlank(registryNo))
				ExceptionHandler.throwCSException("Sicil bilgisi zorunludur.");
			
			List<Object[]> resultList = getDublicateDistBalances(registryNo);

			if (!resultList.isEmpty()) {
				SP serviceSP = new SP();
				serviceSP.put(MESSAGE_PARAM_MESSAGE_OID, msgIdOid);
				serviceSP.setServiceName(MksServiceEnum.MKK_HC20_FIX_DIST_BALANCE);
				
				for (Object[] row : resultList) {
					serviceSP.put(PARAM_KEY_DIST_LIST_OID   , String.valueOf(row[0]));
					serviceSP.put(PARAM_KEY_ISIN_MIC_OID    , String.valueOf(row[1]));
					serviceSP.put(PARAM_KEY_ADD_DEF_CODE_OID, String.valueOf(row[2]));
					ServiceExecuter.execute(serviceSP);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_HC20_FIX_DIST_BALANCE)
	public SP fixDistBalance(SP spIn) throws KSPException {
		try {
			String msgIdOid      = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			String distListOid   = spIn.getAsString(PARAM_KEY_DIST_LIST_OID);
			String isinMicOid    = spIn.getAsString(PARAM_KEY_ISIN_MIC_OID);
			String addDefCodeOid = spIn.getAsString(PARAM_KEY_ADD_DEF_CODE_OID);

			String logPrefix = String.format("fixBalance : distListOid[ %s ], isinMicOid[ %s ], addDefCodeOid[ %s ] >> ", distListOid, isinMicOid, addDefCodeOid);

			Session session = HibernateUtil.getSession();
			
			Query<DistressBalance> query = session.createQuery("select db from DistressBalance db where db.distListOid =:distListOid and db.isinsMicOid=:isinMicOid and db.secAddDefOid=:addDefCodeOid");
			query.setParameter(QUERY_PARAM_DIST_LIST_OID   , distListOid);
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID    , isinMicOid);
			query.setParameter(QUERY_PARAM_ADD_DEF_CODE_OID, addDefCodeOid);
			
			List<DistressBalance> balanceList = query.list();
			
			if(balanceList.isEmpty()) {
				MkkLogger.log(MkkLevel.INFO, "Balances are unique");
				return null;
			}

			MkkLogger.log(MkkLevel.INFO, logPrefix + balanceList.size() + " records will be fix.");
			
			SP serviceSP = new SP();
			serviceSP.put(MESSAGE_PARAM_MESSAGE_OID, msgIdOid);
			serviceSP.setServiceName(MksServiceEnum.MKK_HC20_TRANSFER_DIST_BALANCE);
			
			String sourceDistBalanceOid = null;			
			for (DistressBalance distressBalance : balanceList) {
				if(sourceDistBalanceOid == null) {
					sourceDistBalanceOid = distressBalance.getObjid();
					MkkLogger.log(MkkLevel.INFO, logPrefix + String.format("Unique balanceOid  [ %s ], first amount [ %s ]", sourceDistBalanceOid, distressBalance.getAmount()));
					continue;
				}
				
				serviceSP.put(PARAM_KEY_SOURCE_DIST_BALANCE_OID, distressBalance.getObjid());
				serviceSP.put(PARAM_KEY_TARGET_DIST_BALANCE_OID, sourceDistBalanceOid);
				ServiceExecuter.execute(serviceSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.MKK_HC20_TRANSFER_DIST_BALANCE)
	public SP transferDistBalance(SP spIn) throws KSPException {
		try {
			String messageOid           = spIn.getAsString(MESSAGE_PARAM_MESSAGE_OID);
			String sourceDistBalanceOid = spIn.getAsString(PARAM_KEY_SOURCE_DIST_BALANCE_OID);
			String targetDistBalanceOid = spIn.getAsString(PARAM_KEY_TARGET_DIST_BALANCE_OID);
			
			Session session = HibernateUtil.getSession();
			
			DistressBalance sourceDistBalance = session.get(DistressBalance.class, sourceDistBalanceOid);
			DistressBalance targetDistBalance = session.get(DistressBalance.class, targetDistBalanceOid);
			BigDecimal transferAmount         = sourceDistBalance.getAmount();
			
			MkkLogger.log(MkkLevel.INFO, String.format("transferDistBalance >> [ %s ] amount is transfering from [ %s ] to [ %s ]", transferAmount, sourceDistBalance.getObjid(), targetDistBalance.getObjid()));

			// Adding to target
			targetDistBalance.setAmount(targetDistBalance.getAmount().add(transferAmount));
			session.update(targetDistBalance);

			// Setting zero to balance and deleting it
			sourceDistBalance.setAmount(BigDecimal.ZERO);
			sourceDistBalance.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(sourceDistBalance);
			
			DistressBalanceFixLog fixLog = new DistressBalanceFixLog();
			fixLog.setSourceDistBalanceOid(sourceDistBalanceOid);
			fixLog.setTargetDistBalanceOid(targetDistBalanceOid);
			fixLog.setAmount(transferAmount);
			fixLog.setMsgIdOid(messageOid);
			session.save(fixLog);
			
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.MKK_HC20_HAS_INV_DUPLICATE_DIST_BALANCE)
	public SP hasInvestorDuplicateDistBalance(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String registryNo = spIn.getAsString(PARAM_KEY_REGISTRY_NO);
			List<Object[]> dublicateDistBalances = getDublicateDistBalances(registryNo);
			
			spOut.put(PARAM_KEY_EXIST, !(dublicateDistBalances.isEmpty()));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	@SuppressWarnings("unchecked")
	public static List<Object[]> getDublicateDistBalances(String registryNo) throws DaoException {
		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("SELECT DB.DIST_LIST_OID, DB.ISIN_MIC_OID, DB.ADD_DEF_CODE_OID  ");
		queryBuilder.append("  FROM DIST_LISTS DL, DIST_BALANCES DB, INVESTORS INV          ");
		queryBuilder.append(" WHERE DB.DIST_LIST_OID  = DL.OBJID                            ");
		queryBuilder.append("   AND DL.INV_REG_NO_OID = INV.OBJID                           ");
		queryBuilder.append("   AND DL.RECORD_STATUS  = 'A'                                 ");
		queryBuilder.append("   AND DB.RECORD_STATUS  = 'A'                                 ");
		queryBuilder.append("   AND INV.RECORD_STATUS = 'A'                                 ");
		queryBuilder.append("   AND INV.REGISTRY_NO   = :registryNo                         ");
		queryBuilder.append("GROUP BY DB.DIST_LIST_OID, DB.ISIN_MIC_OID, DB.ADD_DEF_CODE_OID");
		queryBuilder.append("  HAVING COUNT(*) > 1                                          ");
		
		Session session = HibernateUtil.getSession();
		
		NativeQuery<Object[]> query = session.createSQLQuery(queryBuilder.toString());
		query.setParameter(QUERY_PARAM_REGISTRY_NO, registryNo);
		
		return query.list();
	}
}
