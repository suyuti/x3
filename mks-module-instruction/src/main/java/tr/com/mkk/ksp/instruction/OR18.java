package tr.com.mkk.ksp.instruction;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CSD_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_END_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_FROM_SUB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ISINMIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MSG_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PIECED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_REMAINDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_START_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TO_SUB_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RUN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_GROUP_SIZE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INST_CODE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_OID_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VL_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VL_START_DATE;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.generator.SequenceGenerator;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.InstructionCodeModel;
import tr.com.mkk.ksp.core.model.SubAccountModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Instruction)
public class OR18 {
	
	/**
	 * Updates sub accounts for parallel execution
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_UPDATE_SUB_ACCOUNTS_FOR_PARALLEL_EXECUTION)
	public SP updateSubAccountsForParallelExecution(SP spIn) throws KSPException {
		int recordCount = 0;
		SP spOut = new SP();
		try {
			List<String> subAccOidList  = CacheUtil.getGeneralParamValueAsList("OR18_SUB_ACC_OID_LIST");
			List<String> insCodeOidList = CacheUtil.getGeneralParamValueAsList("OR18_INST_CODE_OID_LIST");
			
			if(subAccOidList.isEmpty()) {
				spOut.put(PARAM_KEY_RUN_DESC, "Alt hesaplar ile ilgili genel parametre tanımlı olmadığı için işlem yapılmamıştır.");
				return spOut;
			}
			
			if(insCodeOidList.isEmpty()) {
				spOut.put(PARAM_KEY_RUN_DESC, "Talimat kodları ile ilgili genel parametre tanımlı olmadığı için işlem yapılmamıştır.");
				return spOut;
			}
			
			recordCount = updateSubAccNoOidOfInstructions(insCodeOidList, subAccOidList);
			
			if(recordCount > 0)
				transferBalanceToParallelSubAccounts(insCodeOidList, subAccOidList, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, recordCount);
		}
		
		return spIn;
	}
	
	/**
	 * Updates sub accounts for parallel execution
	 * 
	 * @return recordCount
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static int updateSubAccNoOidOfInstructions(List<String> insCodeOidList, List<String> subAccOidList) throws KSPException {
		int recordCount = 0;
		
		try {
			long startTime = System.currentTimeMillis();
			Date today     = new MKKDateTime(true).getTime();
			int groupSize  = Integer.parseInt(CacheUtil.getGeneralParamValue("OR18_GROUP_SIZE", "200000"));
			
		    StringBuilder mergeBuilder = new StringBuilder();
			mergeBuilder.append(" MERGE INTO INSTRUCTIONS I                                                                                                                                         						 ");
		    mergeBuilder.append("     USING (SELECT I2.FROM_CSD_ACC_ID_OID, I2.ADD_DEF_CODE_OID, I2.OBJID,                                                                                          						 ");
		    mergeBuilder.append("				    ROW_NUMBER () OVER (PARTITION BY I2.FROM_CSD_ACC_ID_OID, I2.ADD_DEF_CODE_OID ORDER BY I2.FROM_CSD_ACC_ID_OID, I2.ADD_DEF_CODE_OID, I2.PRIORITY, I2.INST_ID) AS ROWNUMBER ");
		    mergeBuilder.append("  			   FROM INSTRUCTIONS I2,                                                                                                                                  						 ");
		    mergeBuilder.append("		        	( SELECT DISTINCT I3.ISIN_MIC_OID, I3.FROM_CSD_ACC_ID_OID, I3.INST_CODE_OID, I3.ADD_DEF_CODE_OID                                                  						 ");
		    mergeBuilder.append("		        	    FROM INSTRUCTIONS I3                                                                                                                          						 ");
		    mergeBuilder.append("		        	   WHERE I3.INST_STAT      IN ('BK','BB')                                                                                                         						 ");
		    mergeBuilder.append("		        	     AND I3.RECORD_STATUS   = 'A'                                                                                                                 						 ");
		    mergeBuilder.append("		        	     AND I3.VL_START_DATE  <= :vlStartDate                                                                                                  	  						 ");
		    mergeBuilder.append("		        	     AND I3.VL_END_DATE    >= :vlEndDate                                                                                                   		  						 ");
		    mergeBuilder.append("		        	     AND I3.INST_CODE_OID  IN (:instCodeList)         																							  						 ");
		    mergeBuilder.append("		        	     AND I3.PROCESS_PACKAGE_OID IS NULL                                                                                                           						 ");
		    mergeBuilder.append("		        	   GROUP BY I3.ISIN_MIC_OID, I3.FROM_CSD_ACC_ID_OID, I3.INST_CODE_OID, I3.ADD_DEF_CODE_OID                                                        						 ");
		    mergeBuilder.append("		        	   HAVING COUNT (*) > :groupSize                                                                                                                  						 ");
		    mergeBuilder.append("					) T3                                                                                                                       						  						 ");
		    mergeBuilder.append("			  WHERE VL_END_DATE = :vlEndDate                                                                                                                  		  						 ");
		    mergeBuilder.append("			    AND INST_STAT IN ('BK','BB')                                                                                                                          						 ");
		    mergeBuilder.append("			    AND I2.FROM_SUB_ACC_CODE_OID = '1' 																				             						  						 ");
		    mergeBuilder.append("			    AND I2.INST_CODE_OID 	     = T3.INST_CODE_OID                                                                                                       						 ");
		    mergeBuilder.append("			    AND I2.ISIN_MIC_OID 		 = T3.ISIN_MIC_OID                                                                                                        						 ");
		    mergeBuilder.append("			    AND I2.FROM_CSD_ACC_ID_OID 	 = T3.FROM_CSD_ACC_ID_OID                                                                                                 						 ");
		    mergeBuilder.append("			    AND I2.ADD_DEF_CODE_OID	     = T3.ADD_DEF_CODE_OID                                                                                                    						 ");
		    mergeBuilder.append("           ) T                                                                                                                                                       						 ");
		    mergeBuilder.append("     ON (T.OBJID = I.OBJID)                                                                                                                                          						 ");
		    mergeBuilder.append(" WHEN MATCHED                                                                                                                                                        						 ");
		    mergeBuilder.append(" THEN                                                                                                                                                                						 ");
			mergeBuilder.append(String.format("UPDATE SET I.FROM_SUB_ACC_CODE_OID = DECODE(FLOOR(ROWNUMBER / :groupSize)+1, %s )", generateTargetSubAccOidSql(subAccOidList)));
			
			NativeQuery<Object[]> mergeStmt = HibernateUtil.getSession().createNativeQuery(mergeBuilder.toString());
			mergeStmt.setParameter(QUERY_PARAM_VL_START_DATE	  , today);
			mergeStmt.setParameter(QUERY_PARAM_VL_END_DATE		  , today);
			mergeStmt.setParameter(QUERY_PARAM_GROUP_SIZE		  , groupSize);
			mergeStmt.setParameterList(QUERY_PARAM_INST_CODE_LIST , insCodeOidList);
			
			recordCount = mergeStmt.executeUpdate();

			MkkLogger.log(MkkLevel.INFO, String.format("updateSubAccNoOidOfInstructions >> %d instructions merged in %d msn with groupSize [ %d ] insCodeOids [ %s ]", 
														recordCount, (System.currentTimeMillis() - startTime), groupSize, String.join(",", insCodeOidList)));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return recordCount;
	}
	
	@SuppressWarnings("unchecked")
	private static void transferBalanceToParallelSubAccounts(List<String> insCodeOidList, List<String> subAccOidList, String msgIdOid) throws KSPException {
		try {
			Date today = new MKKDateTime(true).getTime();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT FROM_MBR_ID_OID, FROM_CSD_ACC_ID_OID, FROM_SUB_ACC_CODE_OID, ISIN_MIC_OID, ADD_DEF_CODE_OID, SUM(REMAINDER), COUNT(*)");
			queryBuilder.append("  FROM INSTRUCTIONS                                                                                        ");
			queryBuilder.append(" WHERE INST_STAT      IN ('BK','BB')                                                                       ");
			queryBuilder.append("   AND RECORD_STATUS   = 'A'                                                                               ");
			queryBuilder.append("   AND VL_START_DATE  <= :vlStartDate                                                                      ");
			queryBuilder.append("   AND VL_END_DATE    >= :vlEndDate                                                                        ");
			queryBuilder.append("   AND PROCESS_PACKAGE_OID IS NULL                                                                         ");
			queryBuilder.append("   AND INST_CODE_OID         IN(:instCodeList)                                                             ");
			queryBuilder.append("   AND FROM_SUB_ACC_CODE_OID IN(:subAccOidList)                                                            ");
			queryBuilder.append("GROUP BY FROM_MBR_ID_OID, FROM_CSD_ACC_ID_OID, FROM_SUB_ACC_CODE_OID, ISIN_MIC_OID, ADD_DEF_CODE_OID       ");
			queryBuilder.append("ORDER BY FROM_SUB_ACC_CODE_OID																		        ");

			Session session = HibernateUtil.getSession();
			
			NativeQuery<Object[]> query = session.createNativeQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_VL_START_DATE	, today);
			query.setParameter(QUERY_PARAM_VL_END_DATE	    , today);
			query.setParameter(QUERY_PARAM_SUB_ACC_OID_LIST , subAccOidList);
			query.setParameter(QUERY_PARAM_INST_CODE_LIST	, insCodeOidList);
			
			List<Object[]> resultList = query.list();
			int msgSeqNo = 1;
			for (Object[] resultRow : resultList)
				transferBalance(msgIdOid, msgSeqNo++, resultRow);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	/**
	 * Transfers required amount of balance by instruction 
	 * 
	 * 
	 * @return
	 * @throws KSPException 
	 */
	private static void transferBalance(String msgIdOid, int msgSeqNo, Object[] resultRow) throws KSPException {
		String memberOid     = String.valueOf(resultRow[0]);
		String accountOid    = String.valueOf(resultRow[1]);
		String toSubAccOid   = String.valueOf(resultRow[2]);
		String isinMicOid    = String.valueOf(resultRow[3]);
		String addDefCodeOid = String.valueOf(resultRow[4]);
		BigDecimal amount    = (BigDecimal)  (resultRow[5]);
		BigDecimal count     = (BigDecimal)  (resultRow[6]);
		
		String startDateStr = new MKKDateTime(true).toDateString();
		String instDate     = new MKKDateTime(true).toString();
		String sysTimeStr   = new MKKDateTime(false).toTimeString();
		
		SP instructionSP = new SP();
		instructionSP.setServiceName(MksServiceEnum.MKK_INST_CREATE_INSTRUCTION);
		instructionSP.put(PARAM_KEY_MKK_INST_ID					, SequenceGenerator.getNextStringValue(KSPConstants.SEQ_INSTRUCTION_ID));
		instructionSP.put(PARAM_KEY_MKK_INST_SEQ_NO				, 1);
		instructionSP.put(PARAM_KEY_MKK_INST_CODE_OID			, new InstructionCodeModel().findByInstCode(KSPConstants.PARALEL_ALT_HESAP_BAKIYE_AKTARIM_TALIMATI).getObjid());
		instructionSP.put(PARAM_KEY_MKK_INST_DATE				, instDate);
		instructionSP.put(PARAM_KEY_MKK_INST_STATUS				, KSPConstants.BEKLEYEN);
		instructionSP.put(PARAM_KEY_MKK_INST_TIME				, sysTimeStr);
		instructionSP.put(PARAM_KEY_MKK_INST_START_DATE			, startDateStr);
		instructionSP.put(PARAM_KEY_MKK_INST_START_TIME			, sysTimeStr);
		instructionSP.put(PARAM_KEY_MKK_INST_END_DATE			, startDateStr);
		instructionSP.put(PARAM_KEY_MKK_INST_END_TIME			, KSPConstants.DEFAULT_INST_END_TIME);
		instructionSP.put(PARAM_KEY_MKK_INST_PIECED				, KSPConstants.EVET);
		instructionSP.put(PARAM_KEY_MKK_INST_PRIORITY			, KSPConstants.TALIMAT_ONCELIK_BES);
		instructionSP.put(PARAM_KEY_MKK_INST_FROM_MEMBER_OID	, memberOid);
		instructionSP.put(PARAM_KEY_MKK_INST_TO_MEMBER_OID		, memberOid);
		instructionSP.put(PARAM_KEY_MKK_INST_FROM_ACC_OID		, accountOid);
		instructionSP.put(PARAM_KEY_MKK_INST_TO_ACC_OID			, accountOid);
		instructionSP.put(PARAM_KEY_MKK_INST_ISINMIC_OID		, isinMicOid);
		instructionSP.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID	, addDefCodeOid);
		instructionSP.put(PARAM_KEY_MKK_INST_FROM_SUB_OID		, new SubAccountModel().findBySubAccCode(KSPConstants.SERBEST).getObjid());
		instructionSP.put(PARAM_KEY_MKK_INST_TO_SUB_OID			, toSubAccOid);
		instructionSP.put(PARAM_KEY_MKK_INST_CSD_PRIORITY		, BigDecimal.ZERO);
		instructionSP.put(PARAM_KEY_MKK_INST_MSG_SEQ_NO			, msgSeqNo);
		instructionSP.put(PARAM_KEY_MKK_INST_MSG_ID_OID			, msgIdOid);
		instructionSP.put(PARAM_KEY_MKK_INST_AMOUNT	  			, amount);
		instructionSP.put(PARAM_KEY_MKK_INST_REMAINDER			, amount);

		String instOid = ServiceExecuter.execute(instructionSP).getAsString(PARAM_KEY_MKK_INST_OID);
		
		MkkLogger.log(MkkLevel.INFO, String.format("transferBalance [ %d ] >> accountOid[ %s ] toSubAccOid[ %s ] isinMicOid[ %s ] addDefCodeOid[ %s ] amount[ %s ] count[ %s ] instruction created with objid [ %s ]",
		        									msgSeqNo, accountOid, toSubAccOid, isinMicOid, addDefCodeOid, amount, count, instOid));
	}
	
	/**
	 * Returns target subAccOid part
	 * 
	 * Example : 1, 'P1', 2, 'P2', 3, 'P3', 4, 'P4', 5, 'P5', 'I.FROM_SUB_ACC_CODE_OID'
	 * 
	 * @return String
	 * @throws KSPException
	 */
	private static String generateTargetSubAccOidSql(List<String> subAccOidList) {
		StringBuilder updatedValueBuilder = new StringBuilder();
		int index = 1;
		for (String subAccOid : subAccOidList)
			updatedValueBuilder.append(String.format("%d, '%s', ", index++, subAccOid));

		updatedValueBuilder.append("I.FROM_SUB_ACC_CODE_OID");
		return updatedValueBuilder.toString();
	}
	
}