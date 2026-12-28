
package tr.com.mkk.ksp.trade;

import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INST_CODE_OID_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SETTLEMENT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VL_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VL_START_DATE;

import java.util.Collections;
import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.EngineIsinsMic;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.trade.internal.TradeConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Trade)
public final class AS46 implements KSPConstants {

	/**
	 * MKS3-1757
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.AS_46_TRADE_PREPARATION_PROCESS)
	public SP tradePreparationProcess(SP spIn) throws KSPException {
		SP spOut = new SP();

		try {
			updateInstructionForCsdPriority();
			
			updateInstructionForInstStat();
			
			updateInstructionForInstStatBKtoBB();

			List<Object[]> isinMicOidAndPriorityList = getIsinMicOidAndPriorityList();

			for (Object[] isinMicOidAndPriority : isinMicOidAndPriorityList) {
				EngineIsinsMic engineIsinsMic = getEngineIsinsMic(isinMicOidAndPriority[0].toString());

				if (engineIsinsMic != null) {
					engineIsinsMic.setPriority(Integer.valueOf(isinMicOidAndPriority[1].toString()));
					EntityUtil.saveOrUpdateEntity(engineIsinsMic);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
	
	/**
	 * MKS3-1757
	 * 
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static int updateInstructionForCsdPriority() throws KSPException {
		int updateResult = 0;

		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("  UPDATE INSTRUCTIONS I                                                        ");
			queryBuilder.append("     SET I.CSD_PRIORITY = 5                                                    ");
			queryBuilder.append("   WHERE I.VL_END_DATE = :vlEndDate                                            ");
			queryBuilder.append("     AND I.INST_STAT IN ('BH', 'BK', 'GO')                                     ");
			queryBuilder.append("     AND I.INST_CODE_OID IN (:instCodeOidList)                                 ");
			queryBuilder.append("     AND I.RECORD_STATUS = 'A'                                                 ");
			queryBuilder.append("     AND EXISTS                                                                ");
			queryBuilder.append("           ( SELECT 1                                                          ");
			queryBuilder.append("               FROM FAZ1ADM2.II_SETTLEMENT_DC IDC                              ");
			queryBuilder.append("              WHERE SETTLEMENT_DATE = TO_DATE (:settlementDate,'YYYYMMDD')     ");
			queryBuilder.append("                AND IDC.RECORD_STATUS = 'A'                                    ");
			queryBuilder.append("                AND IDC.DC_FLAG = 'D'                                          "); 
			queryBuilder.append("                AND I.FROM_MBR_ID_OID = IDC.MBR_ID_OID                         "); 
			queryBuilder.append("                AND I.ISIN_MIC_OID = IDC.ISIN_MIC_OID                          "); 
			queryBuilder.append("                AND I.ADD_DEF_CODE_OID = IDC.ADD_DEF_CODE_OID                  "); 
			queryBuilder.append("           )                                                                   ");
		
			Query<Object[]> query = session.createNativeQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_VL_END_DATE , 		new MKKDateTime(true).getTime());
			query.setParameter(QUERY_PARAM_SETTLEMENT_DATE, 	new MKKDateTime(true).toDateString());
			query.setParameter(QUERY_PARAM_INST_CODE_OID_LIST, 	CacheUtil.getGeneralParamValueAsList(TradeConstants.GP_TRADE_BULK_INST_RUN_INST_CODES_TO_CSD));
			
			updateResult = query.executeUpdate();
			
			MkkLogger.log(MkkLevel.INFO, String.format("updateInstructionForCsdPriority >> [ %d ] INSTRUCTIONS records updated", updateResult));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return updateResult;
	}
	
	/**
	 * MKS3-1757
	 * 
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static int updateInstructionForInstStat() throws KSPException {
		int updateResult = 0;

		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("  UPDATE INSTRUCTIONS I                                               ");
			queryBuilder.append("     SET I.INST_STAT = 'BB'                                           ");
			queryBuilder.append("   WHERE I.VL_END_DATE = :vlEndDate                                   ");
			queryBuilder.append("     AND I.INST_STAT IN ('BH', 'BK')                                  ");
			queryBuilder.append("     AND I.INST_CODE_OID IN (:instCodeOidList)                        ");
			queryBuilder.append("     AND I.RECORD_STATUS = 'A'                                        ");
			queryBuilder.append("     AND NOT EXISTS                                                   ");
			queryBuilder.append("           ( SELECT 1                                                 ");
			queryBuilder.append("               FROM BALANCES B                                        ");
			queryBuilder.append("              WHERE B.CSD_ACC_ID_OID = I.FROM_CSD_ACC_ID_OID          ");
			queryBuilder.append("                AND B.SUB_ACC_CODE_OID = I.FROM_SUB_ACC_CODE_OID      ");
			queryBuilder.append("                AND B.ISIN_MIC_OID = I.ISIN_MIC_OID                   "); 
			queryBuilder.append("                AND B.ADD_DEF_CODE_OID = I.ADD_DEF_CODE_OID           "); 
			queryBuilder.append("                AND B.IS_LAST = 'E'                                   "); 
			queryBuilder.append("                AND B.BALANCE > 0                                     "); 
			queryBuilder.append("           )                                                          ");
		
			Query<Object[]> query = session.createNativeQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_VL_END_DATE  	 , new MKKDateTime(true).getTime());
			query.setParameter(QUERY_PARAM_INST_CODE_OID_LIST, CacheUtil.getGeneralParamValueAsList(TradeConstants.GP_TRADE_BULK_INST_RUN_INST_CODES_TO_CSD));
			
			updateResult = query.executeUpdate();
			
			MkkLogger.log(MkkLevel.INFO, String.format("updateInstructionForInstStat >> [ %d ] INSTRUCTIONS records updated", updateResult));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return updateResult;
	}
	
	/**
	 * MKS3-1757 - INST_STAT değerini BK dan BB ye çekmek
	 * 
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static int updateInstructionForInstStatBKtoBB() throws KSPException {
		int updateResult = 0;

		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("  UPDATE INSTRUCTIONS I                        ");
			queryBuilder.append("     SET I.INST_STAT = 'BB'                    ");
			queryBuilder.append("   WHERE I.VL_END_DATE = :vlEndDate            ");
			queryBuilder.append("     AND I.INST_STAT = 'BK'                    ");
			queryBuilder.append("     AND I.INST_CODE_OID IN (:instCodeOidList) ");
			queryBuilder.append("     AND I.RECORD_STATUS = 'A'                 ");
		
			Query<Object[]> query = session.createNativeQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_VL_END_DATE  	 , new MKKDateTime(true).getTime());
			query.setParameter(QUERY_PARAM_INST_CODE_OID_LIST, CacheUtil.getGeneralParamValueAsList(TradeConstants.GP_AS_46_INSTRUCTION_TRADE_INST_CODES_FROM_CSD));
			
			updateResult = query.executeUpdate();
			
			MkkLogger.log(MkkLevel.INFO, String.format("updateInstructionForInstStatBKtoBB >> [ %d ] INSTRUCTIONS records updated", updateResult));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return updateResult;
	}
	
	/**
	 * MKS3-1757 - Kıymet motor önceliklerinin günlük değiştirilmesini sağlamak
	 * 
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static List<Object[]> getIsinMicOidAndPriorityList() throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			
			queryBuilder.append("  SELECT I.ISIN_MIC_OID,                                                           ");
			queryBuilder.append("         case when TRUNC (COUNT (*) / SUM (COUNT (*)) OVER () * 100 * 10) > 100    ");
			queryBuilder.append("         then 100 else TRUNC (COUNT (*) / SUM (COUNT (*)) OVER () * 100 * 10) end  ");
			queryBuilder.append("         AS PRIORITY                                                               ");
			queryBuilder.append("    FROM INSTRUCTIONS I                                                            ");
			queryBuilder.append("   WHERE I.INST_STAT IN ('BB', 'BH','BK','GO')                                     ");
			queryBuilder.append("     AND I.VL_START_DATE <= :vlStartDate                                           ");
			queryBuilder.append("     AND I.VL_END_DATE >= :vlEndDate                                               ");
			queryBuilder.append("     AND I.INST_CODE_OID IN (:instCodeOidList)                                     ");
			queryBuilder.append("     AND I.RECORD_STATUS = 'A'                                                     ");
			queryBuilder.append("GROUP BY I.ISIN_MIC_OID                                                            ");
			
			Date today = new MKKDateTime(true).getTime();
			
			Query<Object[]> query = session.createNativeQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_VL_START_DATE     , today);
			query.setParameter(QUERY_PARAM_VL_END_DATE  	 , today);
			query.setParameter(QUERY_PARAM_INST_CODE_OID_LIST, CacheUtil.getGeneralParamValueAsList(TradeConstants.GP_TRADE_BULK_INST_RUN_INST_CODES));
			
			return query.list();
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return Collections.emptyList();
	}
	
	/**
	 * 
	 * @param isinMicOid
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private EngineIsinsMic getEngineIsinsMic(String isinMicOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<EngineIsinsMic> query = session.createQuery("select eim from EngineIsinsMic eim where eim.isinsMicsObjid =:isinMicOid");
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);

			List<EngineIsinsMic> engineIsinsMicList = query.list();

			if (!engineIsinsMicList.isEmpty())
				return engineIsinsMicList.get(0);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
	
}
