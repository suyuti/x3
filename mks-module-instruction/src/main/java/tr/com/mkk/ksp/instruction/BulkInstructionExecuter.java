package tr.com.mkk.ksp.instruction;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSD_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DETAILS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GROUP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_OID_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOG_PREFIX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_DECREASE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_INCREASE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ISINS_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_SUB_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PACKAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PACKAGE_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_WAIT_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRY_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CSD_ACC_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INST_STAT_1;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INST_STAT_2;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PACKAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VL_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VL_END_TIME;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.ErrorCodeModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.instruction.internal.BulkInstructionProcessorType;
import tr.com.mkk.ksp.instruction.internal.InstructionConstants;
import tr.com.mkk.ksp.instruction.internal.InstructionUtil;
import tr.com.mkk.ksp.instruction.orm.Balance;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.instruction.orm.InstructionCode;
import tr.com.mkk.ksp.instruction.orm.InstructionPackage;
import tr.com.mkk.ksp.instruction.orm.Transaction;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author memek
 *
 */

@Component(name = MksComponent.Instruction)
public class BulkInstructionExecuter {
	
	/**
	 * Bulk Instruction Executer Engine Service
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_EXECUTE_BULK_INSTRUCTIONS)
	public SP executeBulkInstructions(SP spIn) throws KSPException {

		String packageOid = spIn.getAsString(PARAM_KEY_PACKAGE_OID);

		try {
			updatePackageStatus(packageOid, KSPConstants.STATUS_CODE_WORKING);

			boolean hasError = executeInstructions(packageOid);

			updatePackageStatus(packageOid, hasError ? KSPConstants.STATUS_CODE_PARTIAL_SUCCESS : KSPConstants.STATUS_CODE_SUCCESS);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.FATAL, "Toplu talimat paketi işlenirken hata alınmıştır!! Lütfen talimatların durumunu kontrol ediniz. packageOid: " + packageOid, e);
			updatePackageStatus(packageOid, KSPConstants.STATUS_CODE_ERROR, e);
			clearInstructionPackageOid(packageOid);
		}

		return new SP();
	}
	
	/**
	 * Processes to side instructions, one by one decrease and bulk increase
	 * 
	 * @param spIn
	 * @param toInstructionList
	 * @param instructionPackage
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_EXECUTE_BULK_TO_INSTRUCTIONS)
	public SP processToInstructions(SP spIn) throws KSPException {
		try {
			long t0 = System.currentTimeMillis();

			String logPrefix 	 = spIn.getAsString(PARAM_KEY_LOG_PREFIX);
			int groupNo 		 = spIn.get(PARAM_KEY_GROUP_NO).toInteger().intValue();
			String csdAccIdOid 	 = spIn.getAsString(PARAM_KEY_CSD_ACC_ID_OID);
			String subAccCodeOid = spIn.getAsString(PARAM_KEY_SUB_ACC_CODE_OID);
			List<String> toInstructionOidList = spIn.getAsObject(PARAM_KEY_INST_LIST, ArrayList.class);
			
			// For notification
			spIn.remove(PARAM_KEY_INST_LIST);

			BigDecimal totalDecreasedAmount = BigDecimal.ZERO;

			// Getting all instructions via oid
			List<Instruction> toInstructionList = HibernateUtil.getAll(Instruction.class, toInstructionOidList);
			
			// Decreasing all sender side balances one by one and finding total amount to bulk increase
			for (Instruction instruction : toInstructionList)
				totalDecreasedAmount = totalDecreasedAmount.add(decreaseBalance(spIn, instruction));

			Instruction instruction = toInstructionList.get(0);
			
			// Bulk updating
			updateBalance(instruction, csdAccIdOid, subAccCodeOid, totalDecreasedAmount, KSPConstants.INCREASE);
			
			updateInstructionsForReceiverBalanceIncrease(instruction);

			MkkLogger.log(MkkLevel.INFO, String.format("%s groupNo [ %d ] : processToInstructions finished in %d msn for %d records. TotalDecreasedAmount : %s",
			        logPrefix, groupNo, (System.currentTimeMillis() - t0), toInstructionList.size(), totalDecreasedAmount.toString()));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	/**
	 * Processes from side instructions, one by one increase and bulk decrease
	 * 
	 * @param spIn
	 * @param fromInstructionList
	 * @param instructionPackage
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_EXECUTE_BULK_FROM_INSTRUCTIONS)
	public SP processFromInstructions(SP spIn) throws KSPException {
		try {
			long t0 = System.currentTimeMillis();
			
			String logPrefix     = spIn.getAsString(PARAM_KEY_LOG_PREFIX);
			int    groupNo       = spIn.get(PARAM_KEY_GROUP_NO).toInteger().intValue();
			String csdAccIdOid   = spIn.getAsString(PARAM_KEY_CSD_ACC_ID_OID);
			String subAccCodeOid = spIn.getAsString(PARAM_KEY_SUB_ACC_CODE_OID);
			String isinMicOid    = spIn.getAsString(PARAM_KEY_ISIN_MIC_OID);
			String addDefCodeOid = spIn.getAsString(PARAM_KEY_ADD_DEF_CODE_OID);
			List<String> fromInstructionOidList  = spIn.getAsObject(PARAM_KEY_INST_LIST, ArrayList.class);
			
			// For notification
			spIn.remove(PARAM_KEY_INST_LIST);
			
			// Getting all instructions via oid
			List<Instruction> fromInstructionList = HibernateUtil.getAll(Instruction.class, fromInstructionOidList);
			
			// Getting from side balance
			Balance bulkBalance = getBalance(csdAccIdOid, subAccCodeOid, addDefCodeOid, isinMicOid);
			
			if (bulkBalance == null || bulkBalance.getBalance().compareTo(BigDecimal.ZERO) == 0) {
				for (Instruction instruction : fromInstructionList)
					updateInstructionToBB(instruction);
				
				MkkLogger.log(MkkLevel.INFO, String.format("%s (processFromInstructions) İşlem için yeterli bakiye olmadığından tüm talimatların durumu BB yapıldı. totalBBUpdatedRecordCount : %d", logPrefix, fromInstructionList.size()));
				return new SP();
			}
				
			try {
				// Locking balance
				EntityUtil.lockObjectWithNoWaitByServiceCall(bulkBalance);	
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.INFO, String.format("%s [ %s ] oid li bakiye kilitlenirken hata alınmıştır !! Hata : %s, ", logPrefix, bulkBalance, e.getMessage()));
				ExceptionHandler.throwExceptionWithoutLog(e);
			}

			int totalBBUpdatedRecordCount = 0;
			BigDecimal transferAmount;
			BigDecimal increasedAmount;
			BigDecimal totalBalance = bulkBalance.getBalance();
			BigDecimal totalIncreasedAmount = BigDecimal.ZERO;
			
			MkkLogger.log(MkkLevel.INFO, String.format("%s processFromInstructions.totalFromBalance : %s", logPrefix, totalBalance.toString()));

			// Increasing all receiver side balances one by one up to the bulk amount
			for (Instruction instruction : fromInstructionList) {
				
				if (totalBalance.compareTo(BigDecimal.ZERO) == 0) {
					updateInstructionToBB(instruction);
					totalBBUpdatedRecordCount++;
				}
				else {
					if (totalBalance.compareTo(instruction.getRemainder()) > 0)
						transferAmount = instruction.getRemainder();
					else
						transferAmount = totalBalance;

					increasedAmount = increaseBalance(spIn, instruction, transferAmount);

					totalBalance = totalBalance.subtract(increasedAmount);
					totalIncreasedAmount = totalIncreasedAmount.add(increasedAmount);
				}
			}

			// Bulk updating
			updateBalance(fromInstructionList.get(0), csdAccIdOid, subAccCodeOid, totalIncreasedAmount, KSPConstants.DECREASE);
			
			MkkLogger.log(MkkLevel.INFO, String.format("%s groupNo [ %d ] : processFromInstructions finished in %d msn for %d records. TotalIncreasedAmount [ %s ], TotalBBUpdatedRecordCount [ %d ]", 
					logPrefix, groupNo, (System.currentTimeMillis() - t0), fromInstructionList.size(), totalIncreasedAmount.toString(), totalBBUpdatedRecordCount));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
	
	/**
	 * Updates instruction package status
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_UPDATE_PACKAGE_STATUS)
	public SP updatePackageStatus(SP spIn) throws KSPException {
		try {
			String packageOid    = spIn.getAsString(PARAM_KEY_PACKAGE_OID);
			String packageStatus = spIn.getAsStringNotFound(PARAM_KEY_PACKAGE_STATUS);
			String errorCode     = spIn.getAsStringNotFound(PARAM_KEY_ERROR_CODE);
			String errorDetails  = spIn.getAsStringNotFound(PARAM_KEY_ERROR_DETAILS);

			Session session = HibernateUtil.getSession();

			InstructionPackage instructionPackage = getInstructionPackage(packageOid);
			if (instructionPackage == null)
				throw new KSPException(ErrorConstants.PKG03_errorCode, "İşlem yapılacak paket bulunmamadı"); 
				
			MkkLogger.log(MkkLevel.INFO, String.format("updatePackageStatus : packageOid [ %s ] currentStatus [ %s ] newStatus [ %s ] errorCode [ %s ]", packageOid, instructionPackage.getOpStat(), packageStatus, errorCode));

			instructionPackage.setOpStat(packageStatus);
			if (StringUtils.isNotBlank(errorCode))
				instructionPackage.setErrorCodeOid(new ErrorCodeModel().findByErrorCode(errorCode).getObjid());

			if (StringUtils.isNotBlank(errorDetails))
				instructionPackage.setErrorTrace(HibernateUtil.stringToClob(errorDetails));

			session.update(instructionPackage);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	/**
	 * Clears PackageOid of the Instructions
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_CLEAR_PACKAGE_OID)
	public SP clearInstructionPackageOid(SP spIn) throws KSPException {
		try {
			String packageOid = spIn.getAsString(PARAM_KEY_PACKAGE_OID);

			NativeQuery<?> updateStmt = HibernateUtil.getSession().createNativeQuery("UPDATE INSTRUCTIONS SET PROCESS_PACKAGE_OID = NULL WHERE PROCESS_PACKAGE_OID = :packageOid");
			updateStmt.setParameter(QUERY_PARAM_PACKAGE_OID , packageOid);
			int updatedRecordCount = updateStmt.executeUpdate();
			
			MkkLogger.log(MkkLevel.INFO, String.format("clearInstructionPackageOid >> packageOid [ %s ] %d instruction(s) updated", packageOid, updatedRecordCount));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	/**
	 * Clears PackageOid of the Instructions
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_CLEAR_PACKAGE_OID_BY_INST_OID_LIST)
	public SP clearInstructionPackageOidByInstOidList(SP spIn) throws KSPException {
		try {
			List<String> instructionOidList = spIn.getAsObject(PARAM_KEY_INST_OID_LIST, ArrayList.class);

			PackageUtil.clearTablePackageOid(Instruction.class, "PROCESS_PACKAGE_OID", instructionOidList);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Exectutes all instructions maked by packageOid
	 * 
	 * @param spIn
	 * @param packageOid
	 * @throws KSPException
	 */
	private static boolean executeInstructions(String packageOid) throws KSPException {
		String logPrefix = String.format("executeInstructions packageOid [ %s ] >> ", packageOid);
		boolean hasErrorForToSide   = false;
		boolean hasErrorForFromSide = false;
		
		try {
			List<String> toInstCodeList         = BulkInstructionProcessorType.getAllInstCodeListByToCsd();
			List<String> toInstructionOidList   = new ArrayList<>();
			List<String> fromInstructionOidList = new ArrayList<>();
				
			InstructionPackage instructionPackage = HibernateUtil.getSession().get(InstructionPackage.class, packageOid);
			
			// Getting instruction list marked by packageOid
			List<Instruction> instructionList = getInstructionList(instructionPackage);
			
			if(instructionList.isEmpty()) {
				MkkLogger.log(MkkLevel.INFO, String.format("%s paket ile ilişkili talimat bulunmamaktadır !!", logPrefix));
				return false;
			}
			
			String csdAccIdOid = instructionPackage.getCsdAccIdOid();
			
			for (Instruction instruction : instructionList) {
				if (toInstCodeList.contains(instruction.getInstCodeOid()) && csdAccIdOid.equals(instruction.getAccountByToCsdAccIdOid()))
					toInstructionOidList.add(instruction.getObjid());
				else if (csdAccIdOid.equals(instruction.getAccountByFromCsdAccIdOid()))
					fromInstructionOidList.add(instruction.getObjid());
				else
					MkkLogger.log(MkkLevel.WARN, String.format("%s instOid[ %s ] : accountOid[ %s ] is incompatible with fromAccountOid[ %s ] toAccountOid[ %s ] !!%n",
							logPrefix, instruction.getObjid(), csdAccIdOid, instruction.getAccountByFromCsdAccIdOid(), instruction.getAccountByToCsdAccIdOid()));
			}
			
			MkkLogger.log(MkkLevel.INFO, String.format("%s toInstructionList.size : %d, fromInstructionList.size : %d", logPrefix, toInstructionOidList.size(), fromInstructionOidList.size()));
			
			int groupSize = BulkInstructionProcessorType.valueOfByProcessDesc(instructionPackage.getPackageDesc()).getGroupSize();
			
			if (!toInstructionOidList.isEmpty())
				hasErrorForToSide = executeInstructionWithGroup(logPrefix, instructionPackage, toInstructionOidList, groupSize, false);

			if (!fromInstructionOidList.isEmpty())
				hasErrorForFromSide = executeInstructionWithGroup(logPrefix, instructionPackage, fromInstructionOidList, groupSize, true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return hasErrorForToSide || hasErrorForFromSide;
	}

	private static boolean executeInstructionWithGroup(String logPrefix, InstructionPackage instructionPackage, List<String> instructionOidList, int groupSize, boolean isFromSide) throws KSPException {
		boolean hasError = false;
		int index    = 0;
		int toIndex  = 0;
		int groupNo  = 1;
		int listSize = instructionOidList.size();
		
		String processDesc = "toInstructions";
		MksServiceEnum executerService = MksServiceEnum.INSTRUCTION_EXECUTE_BULK_TO_INSTRUCTIONS;

		if(isFromSide) {
			processDesc = "fromInstructions";
			executerService = MksServiceEnum.INSTRUCTION_EXECUTE_BULK_FROM_INSTRUCTIONS;
		}
		
		SP serviceSP = new SP();
		serviceSP.put(PARAM_KEY_LOG_PREFIX		, logPrefix);
		serviceSP.put(PARAM_KEY_CSD_ACC_ID_OID	, instructionPackage.getCsdAccIdOid());
		serviceSP.put(PARAM_KEY_SUB_ACC_CODE_OID, instructionPackage.getSubAccCodeOid());
		serviceSP.put(PARAM_KEY_ISIN_MIC_OID	, instructionPackage.getIsinMicOid());
		serviceSP.put(PARAM_KEY_ADD_DEF_CODE_OID, instructionPackage.getAddDefCodeOid());
		serviceSP.setServiceName(executerService);

		List<String> subInstOidList = null;
		
		String innerLogPrefix;
		while (index < listSize) {
			innerLogPrefix = String.format("%s groupNo[ %d ] processDesc[ %s ] : ", logPrefix, groupNo, processDesc);
			
			toIndex = (index + groupSize) > listSize ? listSize : index + groupSize;
			subInstOidList = new ArrayList<>(instructionOidList.subList(index, toIndex));

			try {
				serviceSP.put(PARAM_KEY_GROUP_NO		, groupNo);
				serviceSP.putObject(PARAM_KEY_INST_LIST , subInstOidList);
				ServiceExecuter.executeInNewTx(serviceSP);
				MkkLogger.log(MkkLevel.INFO, innerLogPrefix + "Executed successfully.");
			}
			catch (Exception e) {
				hasError = true;
				MkkLogger.log(MkkLevel.WARN, innerLogPrefix + "Error occured !!", e);
				
				// Instructions within the last group
				List<String> tempSubInstOidList = subInstOidList;
				
				// The rest of the instructions need to be updated due to priority !!
				if(isFromSide)
					tempSubInstOidList = new ArrayList<>(instructionOidList.subList(index, listSize));
				
				SP clearSP = new SP();
				clearSP.setServiceName(MksServiceEnum.INSTRUCTION_CLEAR_PACKAGE_OID_BY_INST_OID_LIST);
				clearSP.putObject(PARAM_KEY_INST_OID_LIST, tempSubInstOidList);
				ServiceExecuter.executeInNewTx(clearSP);
				
				MkkLogger.log(MkkLevel.INFO, String.format("%s [ %d ] instruction(s) cleared", innerLogPrefix, tempSubInstOidList.size()));
				
				if(isFromSide)
					break;	
			}
			
			index = toIndex;
			groupNo++;
		}
		
		return hasError;
	}
	
	/**
	 * Updates package status
	 * 
	 * @param packageOid
	 * @param packageStatus
	 * @return
	 * @throws KSPException
	 */
	private static SP updatePackageStatus(String packageOid, String packageStatus) throws KSPException {
		return updatePackageStatus(packageOid, packageStatus, null);
	}
	
	/**
	 * Clears PackageOid of the Instructions
	 * 
	 * @param packageOid
	 * @throws KSPException
	 */
	private static void clearInstructionPackageOid(String packageOid) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.INSTRUCTION_CLEAR_PACKAGE_OID);
		serviceSP.put(PARAM_KEY_PACKAGE_OID, packageOid);
		
		ServiceExecuter.executeInNewTx(serviceSP);
	}
	
	/**
	 * Updates package status by calling COMMON_UPDATE_PACKAGE_STATUS service
	 * 
	 * @param packageOid
	 * @param packageStatus
	 * @param t
	 * @return
	 * @throws KSPException
	 */
	private static SP updatePackageStatus(String packageOid, String packageStatus, Throwable t) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.INSTRUCTION_UPDATE_PACKAGE_STATUS);
		serviceSP.put(PARAM_KEY_PACKAGE_OID   , packageOid);
		serviceSP.put(PARAM_KEY_PACKAGE_STATUS, packageStatus);

		if (packageStatus.equals(KSPConstants.STATUS_CODE_SUCCESS))
			serviceSP.put(PARAM_KEY_ERROR_CODE   , ErrorConstants._0000_errorCode);
		else if (t != null) {
			serviceSP.put(PARAM_KEY_ERROR_CODE   , KSPException.getErrorCodeForCause(t));
			serviceSP.put(PARAM_KEY_ERROR_DETAILS, Tools.stackTraceToString(t));
		}

		return ServiceExecuter.executeInNewTx(serviceSP);
	}
	
	/**
	 * Returns instruction list marked with packageOid
	 * 
	 * @param instructionPackage
	 * @return
	 * @throws DaoException
	 */
	@SuppressWarnings("unchecked")
	private static List<Instruction> getInstructionList(InstructionPackage instructionPackage) throws DaoException {
		Query<Instruction> query = HibernateUtil.getSession().createQuery("select i from Instruction i where i.processPackageOid = :packageOid and i.instStat in ('BH', 'BK') order by i.priority asc, i.instId asc");
		query.setParameter(QUERY_PARAM_PACKAGE_OID , instructionPackage.getObjid());
		
		return query.list();
	}
	
	/**
	 * Decreases amount from balance 
	 * 
	 * @param instruction
	 * @return
	 * @throws KSPException
	 */
	private static BigDecimal decreaseBalance(SP spIn, Instruction instruction) throws KSPException {
		BigDecimal transferAmount = BigDecimal.ZERO;
		try {
			
			if (!(instruction.getInstStat().equals(KSPConstants.BAKIYE_HAZIR) || instruction.getInstStat().equals(KSPConstants.BEKLEYEN))) {
				MkkLogger.log(MkkLevel.INFO, String.format("decreaseBalance >> instOid [ %s ] instStat [ %s ] olduğundan dolayı talimat tekrar işlenmedi", instruction.getObjid(), instruction.getInstStat()));
				return transferAmount;
			}
			
			// Locking instruction
			EntityUtil.lockObjectWithNoWaitByServiceCall(instruction);
			
			String fromAccountOid = instruction.getAccountByFromCsdAccIdOid();
			String fromSubAccOid  = instruction.getSubAccountByFromSubAccCodeOid();
			String addDefCodeOid  = instruction.getAddDefCodeOid();
			String isinMicOid 	  = instruction.getIsinsMicOid();
			String instCodeOid 	  = instruction.getInstCodeOid();
			
			InstructionCode instructionCode = CacheHelper.getCacheByOid(instCodeOid, InstructionCode.class);

			// Getting from side balance
			Balance fromBalance = getBalance(fromAccountOid, fromSubAccOid, addDefCodeOid, isinMicOid);
			
			if (fromBalance == null) {
				MkkLogger.log(MkkLevel.INFO, "İşlem için yeterli bakiye olmadığından (null) talimatın durumu BB yapıldı. instOid: " + instruction.getObjid());
				updateInstructionToBB(instruction);
				return BigDecimal.ZERO;
			}
			
			// Locking balance
			EntityUtil.lockObjectWithNoWaitByServiceCall(fromBalance);
						
			// Checking balance and calculating final transfer amount 
			transferAmount = checkBalanceAndGetTransferAmount(instruction, fromBalance.getBalance(), instructionCode.getInstCode());
			
			// If transferAmount is null do nothing
			if(transferAmount == null)
				return BigDecimal.ZERO;

			// Decreasing the from balance
			SP updateBalanceReturnSP = updateBalance(instruction, fromAccountOid, fromSubAccOid, transferAmount, KSPConstants.DECREASE);
			
			// Final instruction update 
			updateInstructionState(instruction, transferAmount, updateBalanceReturnSP);

			createTransactionAndMakeNotifications(spIn, instruction, transferAmount, instructionCode);
			
		}
		catch (Exception e) {
			// Avoid multiple stack trace
			ExceptionHandler.throwExceptionWithoutLog(e);
		}
		
		return transferAmount;
	}
	
	private static BigDecimal increaseBalance(SP spIn, Instruction instruction, BigDecimal transferAmount) throws KSPException {
		BigDecimal netTransferAmount = BigDecimal.ZERO;
		
		try {
			
			if (!(instruction.getInstStat().equals(KSPConstants.BAKIYE_HAZIR) || instruction.getInstStat().equals(KSPConstants.BEKLEYEN)))
				MkkLogger.log(MkkLevel.INFO, String.format("increaseBalance >> instOid [ %s ] instStat [ %s ] olduğundan dolayı talimat tekrar işlenmedi", instruction.getObjid(), instruction.getInstStat()));
			
			// Locking instruction
			EntityUtil.lockObjectWithNoWaitByServiceCall(instruction);
			
			String toAccountOid   = instruction.getAccountByToCsdAccIdOid();
			String toSubAccOid 	  = instruction.getSubAccountByToSubAccCodeOid();
			String instCodeOid 	  = instruction.getInstCodeOid();
			
			InstructionCode instructionCode = CacheHelper.getCacheByOid(instCodeOid, InstructionCode.class);
			
			// Checking balance and calculating final transfer amount
			netTransferAmount = checkBalanceAndGetTransferAmount(instruction, transferAmount, instructionCode.getInstCode());

			// If netTransferAmount is null do nothing
			if (netTransferAmount == null)
				return BigDecimal.ZERO;

			// Increasing the to balance
			SP updateBalanceReturnSP = updateBalance(instruction, toAccountOid, toSubAccOid, netTransferAmount, KSPConstants.INCREASE);
			
			// Final instruction update 
			updateInstructionState(instruction, netTransferAmount, updateBalanceReturnSP);
			
			updateInstructionsForReceiverBalanceIncrease(instruction);

			createTransactionAndMakeNotifications(spIn, instruction, netTransferAmount, instructionCode);

		}
		catch (Exception e) {
			// Avoid multiple stack trace
			ExceptionHandler.throwExceptionWithoutLog(e);
		}
		
		return netTransferAmount;
	}
	
	/**
	 * Returns balance info
	 * 
	 * @param accOid
	 * @param subAccOid
	 * @param addDefCodeOid
	 * @param isinMicOid
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	private static Balance getBalance(String accOid, String subAccOid, String addDefCodeOid, String isinMicOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder balanceQueryBuilder = new StringBuilder();
			balanceQueryBuilder.append("select balance from Balance balance            ");
			balanceQueryBuilder.append(" where balance.isLast 	     = 'E'             ");
			balanceQueryBuilder.append("   and balance.accountOid    = :accountOid     ");
			balanceQueryBuilder.append("   and balance.subAccountOid = :subAccountOid  ");
			balanceQueryBuilder.append("   and balance.isinMicOid    = :isinMicOid    ");
			balanceQueryBuilder.append("   and balance.addDefCodeOid = :addDefCodeOid  ");
			
			Query<Balance> balanceQuery = session.createQuery(balanceQueryBuilder.toString());
			balanceQuery.setParameter(QUERY_PARAM_ACCOUNT_OID	    , accOid);
			balanceQuery.setParameter(QUERY_PARAM_SUB_ACCOUNT_OID 	, subAccOid);
			balanceQuery.setParameter(QUERY_PARAM_ISIN_MIC_OID	 	, isinMicOid);
			balanceQuery.setParameter(QUERY_PARAM_ADD_DEF_CODE_OID 	, addDefCodeOid);
			
			List<Balance> balanceList = balanceQuery.list();
			if(!balanceList.isEmpty())
				return balanceList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}
	
	/**
	 * Increases/Decreases balance by calling MKK_INST_UPDATE_BALANCE_FOR_ENGINE service
	 * 
	 * @param instOid
	 * @param accOid
	 * @param subAccOid
	 * @param addDefCodeOid
	 * @param isinMicOid
	 * @param mbrIdOid
	 * @param instCodeOid
	 * @param amount
	 * @param isIncrease
	 * @return
	 * @throws KSPException
	 */
	private static SP updateBalance(Instruction instruction, String accOid, String subAccOid, BigDecimal amount, String opType) throws KSPException {
		SP balanceUpdateSP = new SP();
		balanceUpdateSP.setServiceName(MksServiceEnum.MKK_INST_UPDATE_BALANCE_FOR_ENGINE);
		balanceUpdateSP.put(PARAM_KEY_MKK_INST_ACC_OID			, accOid);
		balanceUpdateSP.put(PARAM_KEY_MKK_INST_SUB_ACC_OID		, subAccOid);
		balanceUpdateSP.put(PARAM_KEY_MKK_INST_BALANCE			, amount);
		balanceUpdateSP.put(PARAM_KEY_MKK_INST_OID				, instruction.getObjid());
		balanceUpdateSP.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID	, instruction.getAddDefCodeOid());
		balanceUpdateSP.put(PARAM_KEY_MKK_INST_ISINS_MIC_OID	, instruction.getIsinsMicOid());
		balanceUpdateSP.put(PARAM_KEY_MKK_INST_CODE_OID			, instruction.getInstCodeOid());

		if (StringUtils.equals(KSPConstants.INCREASE, opType))
			balanceUpdateSP.put(PARAM_KEY_MKK_INST_INCREASE, "");
		else
			balanceUpdateSP.put(PARAM_KEY_MKK_INST_DECREASE, "");
		
		return ServiceExecuter.execute(balanceUpdateSP);
	}
	
	/**
	 * Checks and returns transferAmount
	 * 
	 * if instruction updated to BB return NULL
	 * 
	 * @param instruction
	 * @param fromBalance
	 * @param instCode
	 * @return transferAmount 
	 * @throws KSPException
	 */
	private static BigDecimal checkBalanceAndGetTransferAmount(Instruction instruction, BigDecimal fromBalanceAmount, String instCode) throws KSPException {
		
		BigDecimal transferAmount = null;
		
		try {
			String instOid        = instruction.getObjid();
			String isinMicOid 	  = instruction.getIsinsMicOid();
			String instStat 	  = instruction.getInstStat();
			String pieced 		  = instruction.getPieced();
			BigDecimal remainder  = instruction.getRemainder();
			
			String logPrefix = String.format("checkBalanceAndGetTransferAmount : instOid [ %s ] remainder [ %s ] fromBalanceAmount [ %s ]>> ", instOid, remainder.toString(), fromBalanceAmount);
			
			if (fromBalanceAmount.compareTo(BigDecimal.ZERO) == 0 || (remainder.compareTo(fromBalanceAmount) > 0 && pieced.equals(KSPConstants.HAYIR))) {
				MkkLogger.log(MkkLevel.INFO, logPrefix + "İşlem için yeterli bakiye olmadığından talimatın durumu BB yapıldı");
				updateInstructionToBB(instruction);
				return null;
			}
			
			transferAmount = getTransferAmount(logPrefix, instruction, fromBalanceAmount, instCode);
			
			if (transferAmount != null) {
				
				if (transferAmount.compareTo(BigDecimal.ZERO) < 1) {
					MkkLogger.log(MkkLevel.INFO, logPrefix + "Bakiyenin yuvarlanmış hali 0 dan küçük olduğundan talimatın durumu BB yapıldı");
					updateInstructionToBB(instruction);
					return null;
				}
				
				if (transferAmount.compareTo(new BigDecimal(0)) == 0) {
					MkkLogger.log(MkkLevel.FATAL, logPrefix + "Talimatın transfer amount değeri 0 dır. Bundan dolayı talimat işlenmemiştir !!");
					return null;
				}

				// check if amount is compatible with TransactionFactory
				if (!InstructionUtil.checkTransactionFactor(isinMicOid, transferAmount, false, instOid) && !instStat.equals(KSPConstants.BAKIYE_BEKLEYEN)) {
					MkkLogger.log(MkkLevel.INFO, logPrefix + "IsinTransactionFactor kontrolünden dolayı talimatın durumu BB yapıldı");
					updateInstructionToBB(instruction);
					return null;
				}
				
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return transferAmount;
	}
	
	/**
	 * returns calculated transferAmount
	 * 
	 * @param logPrefix
	 * @param instruction
	 * @param fromBalance
	 * @param instCode
	 * @return
	 * @throws KSPException
	 */
	private static BigDecimal getTransferAmount(String logPrefix, Instruction instruction, BigDecimal fromBalanceAmount, String instCode) throws KSPException {
		
		BigDecimal transferAmount = null;
		
		try {
			String pieced 		  		 = instruction.getPieced();
			BigDecimal remainder  		 = instruction.getRemainder();
			
			List<String> piecedInstCodes = CacheUtil.getGeneralParamValueAsList(InstructionConstants.GP_INSTRUCTION_ENGINE_PIECED_INST_CODES);

			if (remainder.compareTo(fromBalanceAmount) > 0 && pieced.equals(KSPConstants.EVET)) {
				if (instCode.equals(KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI)
				        || instCode.equals(KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI)
				        || instCode.equals(KSPConstants.SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI)
				        || instCode.equals(KSPConstants.SARTLI_VIRMAN_ZINCIR_SOZLESME)
				        || instCode.equals(KSPConstants.AK_SAKLAMACI_HESABI_TAKAS_HAVUZUNA_BORCLU)
				        || instCode.equals(KSPConstants.BRUT_AK_SAKLAMACI_HESABI_TAKAS_HAVUZUNA_BORCLU)) {
					/**
					 * -0.0006, -0.006, 0.0006, 0.006 => 0.00 -0.06 => -0.06 0.06 => 0.06
					 */
					int instructionDecimal = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(InstructionConstants.INSTRUCTION_DECIMAL, "2").getKeyValue());
					transferAmount = fromBalanceAmount.setScale(instructionDecimal, BigDecimal.ROUND_DOWN);
					
					MkkLogger.log(MkkLevel.INFO, String.format("%sYeterli bakiye olmadığından işlem parçalı gerçekleşecektir. transferAmount: %s", logPrefix, transferAmount.toString()));
				}
				else if (instCode.equals(KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI)) {
					transferAmount = fromBalanceAmount.setScale(0, BigDecimal.ROUND_DOWN);
					MkkLogger.log(MkkLevel.INFO, String.format("%sRPSAC talimatından dolayı yuvarlama yapılmıştır. transferAmount: %s", logPrefix, transferAmount.toString()));
				}
				else {
					if (piecedInstCodes.contains(instCode) && (instruction.getRemainder().divide(BigDecimal.valueOf(100), 6, BigDecimal.ROUND_UNNECESSARY)).compareTo(fromBalanceAmount) > 0) {
						MkkLogger.log(MkkLevel.INFO, String.format("%s%s talimat kodu için yeterli bakiye olmadığından BB yapıldı (INSTRUCTION_ENGINE_PIECED_INST_CODES)", logPrefix, instCode));
						updateInstructionToBB(instruction);
						return null;
					}
					else
						transferAmount = fromBalanceAmount;
				}
			}
			else
				transferAmount = remainder;
				
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return transferAmount;
	}
	
	/**
	 * Updates instruction state to BB
	 * 
	 * @param instruction
	 * @throws KSPException
	 */
	private static void updateInstructionToBB(Instruction instruction) throws KSPException {
		if (!instruction.getInstStat().equals(KSPConstants.BAKIYE_BEKLEYEN)) {
			instruction.setInstStat(KSPConstants.BAKIYE_BEKLEYEN);
			EntityUtil.saveOrUpdateEntity(instruction);
		}
	}

	/**
	 * Updates instruction final state to OK or BB
	 * 
	 * @param instruction
	 * @param transferAmount
	 * @param updateBalanceReturnSP
	 * @throws KSPException
	 */
	private static void updateInstructionState(Instruction instruction, BigDecimal transferAmount, SP updateBalanceReturnSP) throws KSPException {
		String instStat      = instruction.getInstStat();
		BigDecimal remainder = instruction.getRemainder();

		if (remainder.subtract(transferAmount).compareTo(BigDecimal.ZERO) == 0) {
			instruction.setInstStat(KSPConstants.GERCEKLESTI);
			instruction.setRemainder(remainder.subtract(transferAmount));
			instruction.setOpDate(new MKKDateTime().getDateTime());
			instruction.setProcessWaitTime(updateBalanceReturnSP.getAsString(PARAM_KEY_PROCESS_WAIT_TIME));
			instruction.setTryCount(updateBalanceReturnSP.getAsString(PARAM_KEY_TRY_COUNT));
		}
		else {
			// Not enough balance, updating to BB
			if (!instStat.equals(KSPConstants.BAKIYE_BEKLEYEN)) {
				instruction.setInstStat(KSPConstants.BAKIYE_BEKLEYEN);
				instruction.setRemainder(remainder.subtract(transferAmount));
			}
		}

		EntityUtil.saveOrUpdateEntity(instruction);
	}

	/**
	 * Updates related instructions to BH because of increasing the receiver balance
	 * 
	 * @param instOid
	 * @param accOid
	 * @param subAccOid
	 * @param addDefCodeOid
	 * @param isinMicOid
	 * @param mbrIdOid
	 * @param instCodeOid
	 * @param amount
	 * @param isIncrease
	 * @throws KSPException
	 */
	private static void updateInstructionsForReceiverBalanceIncrease(Instruction instruction) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder updateStmtBuilder = new StringBuilder();
			updateStmtBuilder.append("UPDATE INSTRUCTIONS  										");
			updateStmtBuilder.append("   SET INST_STAT = :instStat1, PROCESS_PACKAGE_OID = NULL ");
			updateStmtBuilder.append(" WHERE FROM_CSD_ACC_ID_OID 	= :csdAccIdOid 				");
			updateStmtBuilder.append("   AND FROM_SUB_ACC_CODE_OID	= :subAccOid 				");
			updateStmtBuilder.append("   AND ISIN_MIC_OID 			= :isinMicOid 				");
			updateStmtBuilder.append("   AND ADD_DEF_CODE_OID		= :addDefCodeOid 			");
			updateStmtBuilder.append("   AND VL_END_DATE 		   >= :vlEndDate 				");
			updateStmtBuilder.append("   AND VL_END_TIME 		   >= :vlEndTime				");
			updateStmtBuilder.append("   AND INST_STAT				= :instStat2 				");

			NativeQuery<?> updateStmt = session.createSQLQuery(updateStmtBuilder.toString());
			updateStmt.setParameter(QUERY_PARAM_INST_STAT_1		 , KSPConstants.BAKIYE_HAZIR);
			updateStmt.setParameter(QUERY_PARAM_CSD_ACC_ID_OID	 , instruction.getAccountByToCsdAccIdOid());
			updateStmt.setParameter(QUERY_PARAM_SUB_ACC_OID 	 , instruction.getSubAccountByToSubAccCodeOid());
			updateStmt.setParameter(QUERY_PARAM_ISIN_MIC_OID	 , instruction.getIsinsMicOid());
			updateStmt.setParameter(QUERY_PARAM_ADD_DEF_CODE_OID , instruction.getAddDefCodeOid());
			updateStmt.setParameter(QUERY_PARAM_VL_END_DATE  	 , new MKKDateTime(true).getTime());
			updateStmt.setParameter(QUERY_PARAM_VL_END_TIME		 , new MKKDateTime(false).toTimeString());
			updateStmt.setParameter(QUERY_PARAM_INST_STAT_2		 , KSPConstants.BAKIYE_BEKLEYEN);
			
			updateStmt.executeUpdate();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * Creates transaction for instruction and makes notifications
	 * 
	 * @param spIn
	 * @param instruction
	 * @param transferAmount
	 * @param instructionCode
	 * @throws KSPException
	 */
	private static void createTransactionAndMakeNotifications(SP spIn, Instruction instruction, BigDecimal transferAmount, InstructionCode instructionCode) throws KSPException {
		// Creating transaction info for instruction
		Transaction transaction = InstructionUtil.createTransaction(instruction, transferAmount, new MKKDateTime(true).toDateString(), new MKKDateTime(false).toTimeString());
					
		// Making notification
		InstructionUtil.makeNotification(transaction, instructionCode, KSPConstants.HAYIR);

		// Making investor notification
		makeInvNotification(spIn, instruction, transaction);
	}
		
	/**
	 * Makes investor notifications
	 * 
	 * @param spIn
	 * @param instruction
	 * @param transaction
	 * @throws KSPException
	 */
	private static void makeInvNotification(SP spIn, Instruction instruction, Transaction transaction) throws KSPException {
		if (null != instruction && transaction != null) {
			SP invNotif = new SP();
			InstructionUtil.putAllParams(invNotif, instruction, transaction, false);
			invNotif.putAll(spIn);
			invNotif.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_INV_NOTIFICATION);

			ServiceExecuter.execute(invNotif);
		}
	}
	
	private static InstructionPackage getInstructionPackage(String packageOid) throws KSPException {
		InstructionPackage instructionPackage = null;
		try {
			Session session = HibernateUtil.getSession();

			int tryCount = 100;
			while (instructionPackage == null && tryCount > 0) {
				instructionPackage = session.get(InstructionPackage.class, packageOid);
				if (instructionPackage == null)
					Thread.sleep(100);

				tryCount--;
			}

			if (tryCount < 99)
				MkkLogger.log(MkkLevel.INFO, "getInstructionPackage >> packageOid : " + packageOid + " : Try counter = " + tryCount);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return instructionPackage;
	}
}