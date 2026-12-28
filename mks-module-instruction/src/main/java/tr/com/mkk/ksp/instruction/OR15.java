package tr.com.mkk.ksp.instruction;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSD_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DET_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_QUERY_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PACKAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESSOR_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CSD_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INST_CODE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MAX_ROW_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PACKAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TO_CSD_INST_CODE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VL_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VL_END_TIME;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VL_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VL_START_TIME;

import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.instruction.internal.BulkInstructionProcessorType;
import tr.com.mkk.ksp.instruction.orm.InstructionPackage;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Instruction)
public class OR15 {
	
	/**
	 * OR15 Engine
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_RUN_BULK_INST_PROCESSOR_ENGINE)
	public SP runBulkInstEngine(SP spIn) throws KSPException {

		int recordCount = 0;
		
		try {
			recordCount = runBulkInstructionProcessor(BulkInstructionProcessorType.OR15, Integer.parseInt(spIn.getAsString(PARAM_KEY_MAX_QUERY_COUNT)));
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
	 * OR15 Trade Engine
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_RUN_BULK_INST_PROCESSOR_ENGINE_FOR_TRADING)
	public SP runBulkInstEngineForTrading(SP spIn) throws KSPException {

		int recordCount = 0;
		
		try {
			recordCount = runBulkInstructionProcessor(BulkInstructionProcessorType.OR15_TRADE, Integer.parseInt(spIn.getAsString(PARAM_KEY_MAX_QUERY_COUNT)));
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
	 * Creates instruction package and executes bulk instrunctions 
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_MAKE_BULK_INST_PACKAGING)
	public SP createBulkPackageAndExecuteInstructions(SP spIn) throws KSPException {
		String logPrefix = "";
		
		try {
			BulkInstructionProcessorType instructionProcessor = BulkInstructionProcessorType.valueOf(spIn.getAsString(PARAM_KEY_PROCESSOR_NAME));
			String csdAccIdOid   = spIn.getAsString(PARAM_KEY_CSD_ACC_ID_OID);
			String subAccCodeOid = spIn.getAsString(PARAM_KEY_SUB_ACC_CODE_OID);
			String isinMicOid    = spIn.getAsString(PARAM_KEY_ISIN_MIC_OID);
			String addDefCodeOid = spIn.getAsString(PARAM_KEY_ADD_DEF_CODE_OID);

			logPrefix = String.format("createBulkPackageAndExecuteInstructions >> csdAccIdOid[ %s ] subAccCodeOid[ %s ] isinMicOid[ %s ] addDefCodeOid[ %s ] ", csdAccIdOid, subAccCodeOid, isinMicOid, addDefCodeOid);
			
			if (instructionProcessor.isAbortExecution()) {
				MkkLogger.log(MkkLevel.WARN, String.format("%sExecution is aborted because of GP [ %s ] value", logPrefix, instructionProcessor.getAbortExecutionGPName()));
				return new SP();
			}
			
			if(isPackageExists(csdAccIdOid, subAccCodeOid, addDefCodeOid, isinMicOid, instructionProcessor.getServiceName().toString())) {
				MkkLogger.log(MkkLevel.WARN, logPrefix + "No new package was created because the package already exists !!");
				return new SP();
			}
			
			SP packageSP = new SP(spIn);
			packageSP.setServiceName(MksServiceEnum.INSTRUCTION_CREATE_INSTRUCTION_PACKAGE);
			SP packageResultSP = ServiceExecuter.executeInNewTx(packageSP);
			
			// Executing package
			SP executeSP = new SP();
			executeSP.put(PARAM_KEY_PACKAGE_OID, packageResultSP.getAsString(PARAM_KEY_PACKAGE_OID));
			executeSP.setServiceName(instructionProcessor.getServiceName());
			ServiceExecuter.executeInNewTx(executeSP);
		}
		catch (Exception e) {
			if(KSPException.getErrorCodeForCause(e).equals(ErrorConstants.PKG02_errorCode))
				MkkLogger.log(MkkLevel.WARN, logPrefix + "No records found for packaging !!");
			else
				MkkLogger.log(MkkLevel.ERROR, logPrefix + "Exception occured !!", e);
		}
		
		return new SP();
	}
	
	/**
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_CREATE_INSTRUCTION_PACKAGE)
	public SP makeBulkInstructionPackaging(SP spIn) throws KSPException {
		SP spOut = new SP();
		
		try {
			String instructionProcessorType  = spIn.getAsString(PARAM_KEY_PROCESSOR_NAME);
			String csdAccIdOid 				 = spIn.getAsString(PARAM_KEY_CSD_ACC_ID_OID);
			String subAccCodeOid 			 = spIn.getAsString(PARAM_KEY_SUB_ACC_CODE_OID);
			String isinMicOid 				 = spIn.getAsString(PARAM_KEY_ISIN_MIC_OID);
			String addDefCodeOid 			 = spIn.getAsString(PARAM_KEY_ADD_DEF_CODE_OID);
			
			if (isElusIsin(isinMicOid)) {
				MkkLogger.log(MkkLevel.FATAL, String.format("makeBulkInstructionPackaging >> [ %s ] is elus isin !! Check the records.", isinMicOid));
				return new SP();
			}
			
			BulkInstructionProcessorType instructionProcessor = BulkInstructionProcessorType.valueOf(instructionProcessorType);
			String queueName				 = instructionProcessor.getQueueName();
			String serviceName				 = instructionProcessor.getServiceName().toString();
			String packageDesc 				 = instructionProcessor.getProcessDesc();
			
			Session session = HibernateUtil.getSession();
			
			// Creating new package
			InstructionPackage newPackage = new InstructionPackage();
			newPackage.setPackageDate(new MKKDateTime().getDateTime());
			newPackage.setPackageDesc(packageDesc);
			newPackage.setCsdAccIdOid(csdAccIdOid);
			newPackage.setSubAccCodeOid(subAccCodeOid);
			newPackage.setIsinMicOid(isinMicOid);
			newPackage.setAddDefCodeOid(addDefCodeOid);
			newPackage.setQueueName(queueName);
			newPackage.setServiceName(serviceName);
			newPackage.setOpStat(KSPConstants.OP_STAT_GIRIS);
			
			session.save(newPackage);
			session.flush();
				
			// Updating instructions with created packageOid
			int updatedRecordCount = updateInstructions(instructionProcessor, newPackage.getObjid(), csdAccIdOid, subAccCodeOid, isinMicOid, addDefCodeOid);

			if(updatedRecordCount == 0)
				throw new KSPException(ErrorConstants.PKG02_errorCode, "Paketleme için güncellenecek geçerli kayıt bulunamadı");
				
			// Updating packageSize
			newPackage.setPackageSize(updatedRecordCount);
			session.update(newPackage);
			session.flush();
			
			spOut.put(PARAM_KEY_PACKAGE_OID, newPackage.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwExceptionWithoutLog(e);
		}
		
		return spOut;
	}
	
	/**
	 * 
	 * @param instructionProcessor
	 * @param maxQueryCount
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private int runBulkInstructionProcessor(BulkInstructionProcessorType instructionProcessor, int maxQueryCount) throws KSPException {
		
		int recordCount = 0;
		
		try {
			long startTime = System.currentTimeMillis();
			Date today     = new MKKDateTime(true).getTime();
			String now     = new MKKDateTime(false).toTimeString();

			List<String> instCodeList 		 = instructionProcessor.getInstCodeList();
			List<String> instCodeListByToCsd = instructionProcessor.getInstCodeListByToCsd();
			
		    StringBuilder queryBuilder = new StringBuilder();
		    queryBuilder.append("SELECT DISTINCT CSD_PRIORITY, EIM.PRIORITY,      																								");
		    queryBuilder.append("		 		 CASE WHEN INST_CODE_OID IN (:toCsdInstCodeList) THEN I.TO_CSD_ACC_ID_OID ELSE I.FROM_CSD_ACC_ID_OID END CSD_ACC_ID_OID,      	");
			queryBuilder.append("				 CASE WHEN INST_CODE_OID IN (:toCsdInstCodeList) THEN I.TO_SUB_ACC_CODE_OID ELSE I.FROM_SUB_ACC_CODE_OID END SUB_ACC_CODE_OID, 	");
			queryBuilder.append("				 I.ISIN_MIC_OID, I.ADD_DEF_CODE_OID																						   		");
			queryBuilder.append("  FROM INSTRUCTIONS I, ENGINE_ISINS_MICS EIM                                                                                          	   		");
			queryBuilder.append(" WHERE EIM.ISIN_MIC_OID  = I.ISIN_MIC_OID                                                                                                    	");
			queryBuilder.append("   AND EIM.SEC_STAT      = 'Y'																											   		");
			queryBuilder.append("   AND EIM.RECORD_STATUS = 'A'                                                                                                               	");
			queryBuilder.append("   AND I.RECORD_STATUS   = 'A'  																											  	");
			queryBuilder.append("   AND I.INST_STAT       IN ('BH', 'BK')                                                                                                   	");
			queryBuilder.append("   AND I.PROCESS_PACKAGE_OID IS NULL																										   	");
			queryBuilder.append("   AND I.VL_START_DATE  <= :vlStartDate                                                                                              			");
			queryBuilder.append("   AND I.VL_END_DATE    >= :vlEndDate                                                                                                			");
			queryBuilder.append(" 	AND ((I.VL_START_DATE<= :vlStartDate AND I.VL_START_TIME <= :vlStartTime) OR (I.VL_START_DATE < :vlStartDate)) 							    ");
			queryBuilder.append(" 	AND ((I.VL_END_DATE  >= :vlEndDate   AND I.VL_END_TIME   >= :vlEndTime)   OR (I.VL_END_DATE   > :vlEndDate  ))             					");
			queryBuilder.append("   AND I.INST_CODE_OID IN (:instCodeList)																									   	");
			queryBuilder.append("   AND NOT EXISTS (SELECT 1 FROM INSTRUCTION_PACKAGES EPP                                                                                      ");
			queryBuilder.append("                    WHERE EPP.OP_STAT 		   IN ('GR','W')                                                                                    ");
			queryBuilder.append("                      AND EPP.RECORD_STATUS    = 'A'                                                                            				");
			queryBuilder.append("                      AND EPP.SERVICE_NAME 	= :serviceName								                                                    ");
			queryBuilder.append("                      AND EPP.ISIN_MIC_OID     = I.ISIN_MIC_OID                                                                                ");
			queryBuilder.append("                      AND EPP.ADD_DEF_CODE_OID = I.ADD_DEF_CODE_OID                                                                            ");
			queryBuilder.append("                      AND EPP.CSD_ACC_ID_OID   = CASE WHEN INST_CODE_OID IN (:toCsdInstCodeList) THEN I.TO_CSD_ACC_ID_OID ELSE I.FROM_CSD_ACC_ID_OID END      ");
			queryBuilder.append("                      AND EPP.SUB_ACC_CODE_OID = CASE WHEN INST_CODE_OID IN (:toCsdInstCodeList) THEN I.TO_SUB_ACC_CODE_OID ELSE I.FROM_SUB_ACC_CODE_OID END )");
			queryBuilder.append("ORDER BY CSD_PRIORITY DESC, EIM.PRIORITY DESC, CSD_ACC_ID_OID ASC, ISIN_MIC_OID ASC, SUB_ACC_CODE_OID ASC										");

			Session session = HibernateUtil.getSession();
			
			NativeQuery<Object[]> query = session.createNativeQuery(queryBuilder.toString());
			query.setMaxResults(maxQueryCount);
			query.setParameter(QUERY_PARAM_VL_START_DATE			 , today);
			query.setParameter(QUERY_PARAM_VL_END_DATE				 , today);
			query.setParameter(QUERY_PARAM_VL_START_TIME			 , now);
			query.setParameter(QUERY_PARAM_VL_END_TIME			     , now);
			query.setParameter(QUERY_PARAM_SERVICE_NAME				 , instructionProcessor.getServiceName().toString());
			query.setParameterList(QUERY_PARAM_INST_CODE_LIST		 , instCodeList);
			query.setParameterList(QUERY_PARAM_TO_CSD_INST_CODE_LIST , instCodeListByToCsd);
			
			List<Object[]> resultList = query.list();

			recordCount = resultList.size();

			MkkLogger.log(MkkLevel.INFO, String.format("%s >> %d records fetched in %d msn", instructionProcessor.getProcessDesc(), recordCount, (System.currentTimeMillis() - startTime)));

			if(recordCount == 0)
				return recordCount;
				
			for (Object[] rowInfo : resultList)
				makeBulkInstructionPackaging(rowInfo, instructionProcessor);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return recordCount;
	}
	
	/**
	 * 
	 * @param instructionProcessor
	 * @param packageOid
	 * @param csdAccIdOid
	 * @param subAccCodeOid
	 * @param isinMicOid
	 * @param addDefCodeOid
	 * @return
	 * @throws KSPException
	 */
	private int updateInstructions(BulkInstructionProcessorType instructionProcessor, String packageOid, String csdAccIdOid, String subAccCodeOid, String isinMicOid, String addDefCodeOid) throws KSPException {
		try {
			Date today      = new MKKDateTime(true).getTime();
			String now      = new MKKDateTime(false).toTimeString();
			
			StringBuilder updateBuilder = new StringBuilder();
			updateBuilder.append("UPDATE INSTRUCTIONS                                                                                                                             					 ");
		    updateBuilder.append("   SET PROCESS_PACKAGE_OID = :packageOid 																		                             						 ");
			updateBuilder.append(" WHERE OBJID IN (SELECT OBJID FROM (SELECT I.OBJID FROM INSTRUCTIONS I 																							 ");
			updateBuilder.append(" 							       WHERE I.RECORD_STATUS 	  = 'A' 																		                         ");
			updateBuilder.append(" 							         AND I.INST_STAT     	  IN ('BH', 'BK')                                                                                        ");
			updateBuilder.append(" 							         AND I.PROCESS_PACKAGE_OID IS NULL                                                                                               ");
			updateBuilder.append(" 							         AND I.VL_START_DATE 	  <= :vlStartDate                                                                                        ");
			updateBuilder.append(" 							         AND I.VL_END_DATE 		  >= :vlEndDate                                                                                          ");
			updateBuilder.append(" 							         AND ((I.VL_START_DATE 	  <= :vlStartDate AND I.VL_START_TIME <= :vlStartTime) OR (I.VL_START_DATE < :vlStartDate)) 			 ");
			updateBuilder.append(" 							         AND ((I.VL_END_DATE   	  >= :vlEndDate   AND I.VL_END_TIME   >= :vlEndTime)   OR (I.VL_END_DATE   > :vlEndDate  ))              ");			
			updateBuilder.append(" 							         AND I.INST_CODE_OID 	  IN (:instCodeList)																					 ");
			updateBuilder.append(" 							         AND I.ISIN_MIC_OID 	   = :isinMicOid                                       													 ");
			updateBuilder.append(" 							         AND I.ADD_DEF_CODE_OID    = :addDefCodeOid                                     												 ");
			updateBuilder.append(" 							         AND CASE WHEN INST_CODE_OID IN (:toCsdInstCodeList) THEN I.TO_CSD_ACC_ID_OID   ELSE I.FROM_CSD_ACC_ID_OID END   = :csdAccIdOid  ");
			updateBuilder.append(" 							         AND CASE WHEN INST_CODE_OID IN (:toCsdInstCodeList) THEN I.TO_SUB_ACC_CODE_OID ELSE I.FROM_SUB_ACC_CODE_OID END = :subAccOid 	 ");
			updateBuilder.append(" 							         AND EXISTS (SELECT 1 FROM BALANCES B                                                                                            ");
			updateBuilder.append(" 							                      WHERE B.CSD_ACC_ID_OID 	= I.FROM_CSD_ACC_ID_OID                                                                  ");
			updateBuilder.append(" 							                        AND B.SUB_ACC_CODE_OID 	= I.FROM_SUB_ACC_CODE_OID                                                                ");
			updateBuilder.append(" 							                        AND B.ISIN_MIC_OID 		= I.ISIN_MIC_OID                                                                         ");
			updateBuilder.append(" 							                        AND B.ADD_DEF_CODE_OID 	= I.ADD_DEF_CODE_OID                                                                     ");
			updateBuilder.append(" 							                        AND B.IS_LAST 			= 'E'                                                                                    ");
			updateBuilder.append(" 							                        AND B.BALANCE 			> 0)                                                                                     ");
			updateBuilder.append(" 							       ORDER BY I.PRIORITY ASC, I.INST_ID ASC )																							 ");
			updateBuilder.append(" 					 WHERE ROWNUM <= :maxRowCount )																		                             	   			 ");
			
			NativeQuery<?> updateStatement = HibernateUtil.getSession().createNativeQuery(updateBuilder.toString());
			updateStatement.setParameter(QUERY_PARAM_PACKAGE_OID			   , packageOid);
			updateStatement.setParameter(QUERY_PARAM_VL_START_DATE			   , today);
			updateStatement.setParameter(QUERY_PARAM_VL_END_DATE  			   , today);
			updateStatement.setParameter(QUERY_PARAM_VL_START_TIME			   , now);
			updateStatement.setParameter(QUERY_PARAM_VL_END_TIME			   , now);
			updateStatement.setParameter(QUERY_PARAM_ISIN_MIC_OID			   , isinMicOid);
			updateStatement.setParameter(QUERY_PARAM_ADD_DEF_CODE_OID  		   , addDefCodeOid);
			updateStatement.setParameter(QUERY_PARAM_CSD_ACC_ID_OID			   , csdAccIdOid);
			updateStatement.setParameter(QUERY_PARAM_SUB_ACC_OID 			   , subAccCodeOid);
			updateStatement.setParameter(QUERY_PARAM_MAX_ROW_COUNT			   , instructionProcessor.getPackageSize());
			updateStatement.setParameterList(QUERY_PARAM_INST_CODE_LIST		   , instructionProcessor.getInstCodeList());
			updateStatement.setParameterList(QUERY_PARAM_TO_CSD_INST_CODE_LIST , instructionProcessor.getInstCodeListByToCsd());
			
			return updateStatement.executeUpdate();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return 0;
	}
	
	/**
	 * Checks is elus isin?
	 * 
	 * @param isinMicOid
	 * @return
	 * @throws KSPException
	 */
	private static boolean isElusIsin(String isinMicOid) throws KSPException {
		SP classCodeSP = new SP();
		classCodeSP.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
		classCodeSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
		
		return ServiceExecuter.execute(classCodeSP).getAsStringNotFound(PARAM_KEY_DET_CLASS_CODE).equals(KSPConstants.SECURITY_CLASS_CODE_EUS);
	}
	
	/**
	 * Makes Bulk Instruction Packaging
	 * 
	 * @param rowInfo
	 * @param instructionProcessor
	 * @throws KSPException
	 */
	private static void makeBulkInstructionPackaging(Object[] rowInfo, BulkInstructionProcessorType instructionProcessor) throws KSPException {
		String csdAccIdOid   = String.valueOf(rowInfo[2]);
		String subAccCodeOid = String.valueOf(rowInfo[3]);
		String isinMicOid    = String.valueOf(rowInfo[4]);
		String addDefCodeOid = String.valueOf(rowInfo[5]);
		
		try {
			SP packageSP = new SP();
			packageSP.setServiceName(MksServiceEnum.INSTRUCTION_MAKE_BULK_INST_PACKAGING);
			packageSP.put(PARAM_KEY_PROCESSOR_NAME   , instructionProcessor.name());
			packageSP.put(PARAM_KEY_CSD_ACC_ID_OID   , csdAccIdOid);
			packageSP.put(PARAM_KEY_SUB_ACC_CODE_OID , subAccCodeOid);
			packageSP.put(PARAM_KEY_ISIN_MIC_OID     , isinMicOid);
			packageSP.put(PARAM_KEY_ADD_DEF_CODE_OID , addDefCodeOid);

			ServiceExecuter.executeInQueueNewTx(packageSP, instructionProcessor.getQueueName());
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "Exception occured !!", e);
		}
	}
	
	private static boolean isPackageExists(String csdAccIdOid, String subAccCodeOid, String addDefCodeOid, String isinMicOid, String serviceName) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder packageQueryBuilder = new StringBuilder();
			packageQueryBuilder.append("select 1 from InstructionPackage package        ");
			packageQueryBuilder.append(" where package.csdAccIdOid   = :csdAccIdOid     ");
			packageQueryBuilder.append("   and package.subAccCodeOid = :subAccOid 		");
			packageQueryBuilder.append("   and package.isinMicOid    = :isinMicOid    	");
			packageQueryBuilder.append("   and package.addDefCodeOid = :addDefCodeOid  	");
			packageQueryBuilder.append("   and package.serviceName   = :serviceName  	");
			packageQueryBuilder.append("   and package.opStat       in ('GR', 'W') 		");
			
			Query<?> packageQuery = session.createQuery(packageQueryBuilder.toString());
			packageQuery.setParameter(QUERY_PARAM_CSD_ACC_ID_OID  	, csdAccIdOid);
			packageQuery.setParameter(QUERY_PARAM_SUB_ACC_OID 	  	, subAccCodeOid);
			packageQuery.setParameter(QUERY_PARAM_ISIN_MIC_OID	  	, isinMicOid);
			packageQuery.setParameter(QUERY_PARAM_ADD_DEF_CODE_OID 	, addDefCodeOid);
			packageQuery.setParameter(QUERY_PARAM_SERVICE_NAME		, serviceName);
			
			return !packageQuery.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return false;
	}
}
