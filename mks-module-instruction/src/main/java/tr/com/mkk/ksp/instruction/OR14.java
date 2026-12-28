package tr.com.mkk.ksp.instruction;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOG_PREFIX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_QUERY_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PACKAGE_SIZE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PACKAGE_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_PACKAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_EX_INST_CODES;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INST_CODE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INST_STAT_1;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INST_STAT_2;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PACKAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEC_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VL_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VL_END_TIME;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VL_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VL_START_TIME;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

import com.google.gson.Gson;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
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
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.instruction.internal.BalanceUtil;
import tr.com.mkk.ksp.instruction.internal.BulkInstructionProcessorType;
import tr.com.mkk.ksp.instruction.internal.InstructionConstants;
import tr.com.mkk.ksp.instruction.internal.InstructionUtil;
import tr.com.mkk.ksp.instruction.orm.Balance;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.instruction.orm.InstructionCode;
import tr.com.mkk.ksp.instruction.orm.Transaction;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Instruction)
public class OR14 {
	
	private static final String GP_OR14_PACKAGE_SIZE_FOR_TRADING 					= "OR14_PACKAGE_SIZE_FOR_TRADING";
	private static final String GP_INSTRUCTION_TRADE_INST_CODES 					= "INSTRUCTION_TRADE_INST_CODES";
	private static final String GP_INSTRUCTION_TRADE_INST_CODES_FROM_CSD 			= "INSTRUCTION_TRADE_INST_CODES_FROM_CSD";
	private static final String GP_INSTRUCTION_TRADE_INST_CODES_TO_CSD 				= "INSTRUCTION_TRADE_INST_CODES_TO_CSD";
	private static final String GP_INSTRUCTION_TRADE_INST_CODES_FROM_MBR 			= "INSTRUCTION_TRADE_INST_CODES_FROM_MBR";
	private static final String GP_INSTRUCTION_TRADE_INST_CODES_FOR_BYPASS_PRIORITY = "INSTRUCTION_TRADE_INST_CODES_FOR_BYPASS_PRIORITY";

	/**
	 * Valor Pending Bekleyenleri Test Eder.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_RUN_INST)
	public SP valorPending(SP sp) throws KSPException {

		try {
			int packageSize = sp.getIntOrZero(PARAM_KEY_PACKAGE_SIZE);
			if (packageSize == 0)
				packageSize = 100;

			String today = new MKKDateTime(true).toDateString();
			String now   = new MKKDateTime(false).toTimeString();
			String mbrOid = sp.getAsStringNotFound(PARAM_KEY_MBR_ID_OID);

			List<String> allExInstCodeList = getAllExInstCodeList();

			StringBuilder sqlString = new StringBuilder();
			sqlString.append("select instruction.objid ");
			sqlString.append("  from Instruction instruction ");
			sqlString.append(" where instruction.processPackageOid is null  ");
			sqlString.append("   and (instruction.instStat = :instStat1 or instruction.instStat = :instStat2) ");
			sqlString.append("   and instruction.vlStartDate <= to_date(:vlStartDate, 'YYYYMMDD') ");
			sqlString.append("   and instruction.vlEndDate   >= to_date(:vlEndDate, 'YYYYMMDD') ");
			sqlString.append("   and ((instruction.vlStartDate <= to_date(:vlStartDate, 'YYYYMMDD') and instruction.vlStartTime <= :vlStartTime) or (instruction.vlStartDate < to_date(:vlStartDate, 'YYYYMMDD')) ) ");
			sqlString.append("   and ((instruction.vlEndDate   >= to_date(:vlEndDate, 'YYYYMMDD')   and instruction.vlEndTime >= :vlEndTime ) or (instruction.vlEndDate > to_date(:vlEndDate, 'YYYYMMDD')) ) ");
			sqlString.append("   and instruction.isinsMicOid = :isinMicOid 			");
			if(StringUtils.isNotEmpty(mbrOid))
				sqlString.append(" and instruction.memberByFromMbrIdOid = :mbrIdOid ");
			
			if (!allExInstCodeList.isEmpty())
				sqlString.append(" and instruction.instCodeOid not in (:exInstCodes) ");
			
			sqlString.append("order by instruction.priority asc, instruction.csdPriority desc, instruction.instId asc, instruction.instSeqNo asc, instruction.amount asc");

			Query<?> query = HibernateUtil.getSession().createQuery(sqlString.toString());
			query.setParameter(QUERY_PARAM_INST_STAT_1  , KSPConstants.BEKLEYEN);
			query.setParameter(QUERY_PARAM_INST_STAT_2  , KSPConstants.BAKIYE_HAZIR);
			query.setParameter(QUERY_PARAM_VL_START_DATE, today);
			query.setParameter(QUERY_PARAM_VL_END_DATE  , today);
			query.setParameter(QUERY_PARAM_VL_START_TIME, now);
			query.setParameter(QUERY_PARAM_VL_END_TIME  , now);
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID , sp.getAsString(PARAM_KEY_ISIN_MIC_OID));
			if(StringUtils.isNotEmpty(mbrOid))
				query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrOid);
			
			if (!allExInstCodeList.isEmpty())
				query.setParameterList(QUERY_PARAM_EX_INST_CODES, allExInstCodeList);

			query.setMaxResults(Integer.parseInt(sp.getAsString(PARAM_KEY_MAX_QUERY_COUNT)));

			List<?> instructionList = query.list();
			sp.put(KSPConstants.JOB_QUERY_SIZE, instructionList.size());

			if (!instructionList.isEmpty()) {
				HashMap<String, List<?>> resultPackageMap = PackageUtil.doPackaging(instructionList, packageSize, new SP(), null, JMSConstants.WEBLOGIC_JMS_INSTRUCTION_QUEUE, MksServiceEnum.INSTRUCTION_EXECUTE_INSTRUCTIONS, true);

				updatePackageOid(resultPackageMap, Collections.emptyList());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	@SuppressWarnings({ "unchecked" })
	@MksService(serviceName = MksServiceEnum.MKK_INST_RUN_ENGINE_FOR_TRADING)
	public SP valorPendingEngineForTrading(SP sp) throws KSPException {

		int orderSum = 0;
		try {
			HashMap<String, ArrayList<String>> mapInstructions = new HashMap<>();

			String today = new MKKDateTime(true).toDateString();
			String now   = new MKKDateTime(false).toTimeString();

			int packageSize  = Integer.parseInt(CacheUtil.getGeneralParamValue(GP_OR14_PACKAGE_SIZE_FOR_TRADING			, "100"));
			
			String exInstCodesFromCsd 	  	  = CacheUtil.getGeneralParamValue(GP_INSTRUCTION_TRADE_INST_CODES_FROM_CSD	, "");
			String exInstCodesToCsd 	  	  = CacheUtil.getGeneralParamValue(GP_INSTRUCTION_TRADE_INST_CODES_TO_CSD	, "");
			String exInstCodesFromMbr 	      = CacheUtil.getGeneralParamValue(GP_INSTRUCTION_TRADE_INST_CODES_FROM_MBR	, "");
			List<String> instCodesOidFromList = CacheUtil.getGeneralParamValueAsList(GP_INSTRUCTION_TRADE_INST_CODES_FOR_BYPASS_PRIORITY);

			Set<String> exInstCodesFromCsdSet = new HashSet<>();
			Set<String> exInstCodesToCsdSet   = new HashSet<>();
			Set<String> exInstCodesFromMbrSet = new HashSet<>();

			CollectionUtils.addAll(exInstCodesFromCsdSet, exInstCodesFromCsd.trim().split(","));
			CollectionUtils.addAll(exInstCodesToCsdSet, exInstCodesToCsd.trim().split(","));
			CollectionUtils.addAll(exInstCodesFromMbrSet, exInstCodesFromMbr.trim().split(","));

			StringBuilder sqlBaseString = new StringBuilder();
			sqlBaseString.append("select instruction.instCodeOid, instruction.accountByFromCsdAccIdOid, instruction.accountByToCsdAccIdOid,instruction.memberByFromMbrIdOid, instruction.memberByToMbrIdOid, instruction.objid ");
			sqlBaseString.append("  from Instruction instruction, EngineIsinsMic eim ");
			sqlBaseString.append(" where instruction.processPackageOid is null and (instruction.instStat = :instStat1 or instruction.instStat = :instStat2) ");
			sqlBaseString.append("   and instruction.vlStartDate <= to_date(:vlStartDate, 'YYYYMMDD') ");
			sqlBaseString.append("   and instruction.vlEndDate   >= to_date(:vlEndDate, 'YYYYMMDD') ");
			sqlBaseString.append("   and ( (instruction.vlStartDate <= to_date(:vlStartDate, 'YYYYMMDD') and instruction.vlStartTime <= :vlStartTime) or (instruction.vlStartDate < to_date(:vlStartDate, 'YYYYMMDD')) ) ");
			sqlBaseString.append("   and ( (instruction.vlEndDate   >= to_date(:vlEndDate, 'YYYYMMDD')   and instruction.vlEndTime >= :vlEndTime ) or (instruction.vlEndDate > to_date(:vlEndDate, 'YYYYMMDD')) ) ");
			sqlBaseString.append("   and instruction.isinsMicOid = eim.isinsMicsObjid ");

			StringBuilder sqlString = new StringBuilder();
			sqlString.append(sqlBaseString.toString());
			sqlString.append(" and instruction.instCodeOid in (:instCodeList) ");
			sqlString.append("order by eim.priority, instruction.accountByFromCsdAccIdOid, instruction.memberByFromMbrIdOid, instruction.priority asc, instruction.instId asc");

			Session session = HibernateUtil.getSession();
			
			Query<String[]> query = session.createQuery(sqlString.toString());
			query.setMaxResults(Integer.parseInt(sp.getAsString(PARAM_KEY_MAX_QUERY_COUNT)));
			query.setParameter(QUERY_PARAM_INST_STAT_1, KSPConstants.BEKLEYEN);
			query.setParameter(QUERY_PARAM_INST_STAT_2, KSPConstants.BAKIYE_HAZIR);
			query.setParameter(QUERY_PARAM_VL_START_DATE, today);
			query.setParameter(QUERY_PARAM_VL_END_DATE, today);
			query.setParameter(QUERY_PARAM_VL_START_TIME, now);
			query.setParameter(QUERY_PARAM_VL_END_TIME, now);
			query.setParameterList(QUERY_PARAM_INST_CODE_LIST, exInstCodesFromCsd.trim().split(","));
			List<String[]> exInstCodesFromCsdList = query.list();

			orderSum += exInstCodesFromCsdList.size();
			
			String logFormatter = "valorPendingEngineForTrading >> instCode: %s, size: %d";

			MkkLogger.log(MkkLevel.INFO, String.format(logFormatter, exInstCodesFromCsd, exInstCodesFromCsdList.size()));

			sqlString = new StringBuilder();
			sqlString.append(sqlBaseString.toString());
			sqlString.append("and instruction.instCodeOid in (:instCodeList) ");
			sqlString.append("order by eim.priority, instruction.accountByToCsdAccIdOid, instruction.memberByToMbrIdOid ,instruction.priority asc, instruction.instId asc ");

			query = session.createQuery(sqlString.toString());
			query.setMaxResults(Integer.parseInt(sp.getAsString(PARAM_KEY_MAX_QUERY_COUNT)));
			query.setParameter(QUERY_PARAM_INST_STAT_1, KSPConstants.BEKLEYEN);
			query.setParameter(QUERY_PARAM_INST_STAT_2, KSPConstants.BAKIYE_HAZIR);
			query.setParameter(QUERY_PARAM_VL_START_DATE, today);
			query.setParameter(QUERY_PARAM_VL_END_DATE, today);
			query.setParameter(QUERY_PARAM_VL_START_TIME, now);
			query.setParameter(QUERY_PARAM_VL_END_TIME, now);
			query.setParameterList(QUERY_PARAM_INST_CODE_LIST, exInstCodesToCsd.trim().split(","));
			List<String[]> exInstCodesToCsdList = query.list();

			orderSum += exInstCodesToCsdList.size();

			MkkLogger.log(MkkLevel.INFO, String.format(logFormatter, exInstCodesToCsd, exInstCodesToCsdList.size()));

			sqlString = new StringBuilder();
			sqlString.append(sqlBaseString.toString());
			sqlString.append("and instruction.instCodeOid in (:instCodeList) ");
			sqlString.append("order by eim.priority, instruction.memberByFromMbrIdOid, instruction.priority asc, instruction.instId asc ");

			query = session.createQuery(sqlString.toString());
			query.setMaxResults(Integer.parseInt(sp.getAsString(PARAM_KEY_MAX_QUERY_COUNT)));
			query.setParameter(QUERY_PARAM_INST_STAT_1, KSPConstants.BEKLEYEN);
			query.setParameter(QUERY_PARAM_INST_STAT_2, KSPConstants.BAKIYE_HAZIR);
			query.setParameter(QUERY_PARAM_VL_START_DATE, today);
			query.setParameter(QUERY_PARAM_VL_END_DATE, today);
			query.setParameter(QUERY_PARAM_VL_START_TIME, now);
			query.setParameter(QUERY_PARAM_VL_END_TIME, now);

			query.setParameterList(QUERY_PARAM_INST_CODE_LIST, exInstCodesFromMbr.trim().split(","));

			List<String[]> exInstCodesFromMbrList = query.list();

			orderSum += exInstCodesFromMbrList.size();

			MkkLogger.log(MkkLevel.INFO, String.format(logFormatter, exInstCodesFromMbr, exInstCodesFromMbrList.size()));

			List<String[]> listInstructions = new ArrayList<>();
			listInstructions.addAll(exInstCodesFromCsdList);
			listInstructions.addAll(exInstCodesToCsdList);
			listInstructions.addAll(exInstCodesFromMbrList);

			String instCode = "";
			String instCodeNext = "";
			String fromAccOid= "";
			String fromAccOidNext = "";
			String toAccOid= "";
			String toAccOidNext = "";
			String fromMbrOid= "";
			String fromMbrOidNext = "";
			String toMbrOid= "";
			String toMbrOidNext = "";
			String instOid = "";

			int listSize = listInstructions.size();

			for (int i = 0; i < listSize; i++) {

				Object[] listNext = null;
				Object[] list = listInstructions.get(i);

				if (i + 1 < listSize) {
					listNext = listInstructions.get(i + 1);
					instCodeNext = listNext[0].toString();
					fromAccOidNext = listNext[1].toString();
					toAccOidNext = listNext[2].toString();
					fromMbrOidNext = listNext[3].toString();
					toMbrOidNext = listNext[4].toString();
				}

				instCode = list[0].toString();
				fromAccOid = list[1].toString();
				
				toAccOid = list[2].toString();
				fromMbrOid = list[3].toString();
				toMbrOid = list[4].toString();
				instOid = list[5].toString();

				if (mapInstructions.containsKey(fromMbrOid + fromAccOid + GP_INSTRUCTION_TRADE_INST_CODES_FROM_CSD) && exInstCodesFromCsdSet.contains(instCode)) {
					mapInstructions.get(fromMbrOid + fromAccOid + GP_INSTRUCTION_TRADE_INST_CODES_FROM_CSD).add(instOid);
				}
				else if (listNext != null && StringUtils.equals(fromMbrOid + fromAccOid, fromMbrOidNext + fromAccOidNext) && exInstCodesFromCsdSet.contains(instCode)
						&& exInstCodesFromCsdSet.contains(instCodeNext)) {
					ArrayList<String> tempList = new ArrayList<>();
					tempList.add(instOid);
					mapInstructions.put(fromMbrOid + fromAccOid + GP_INSTRUCTION_TRADE_INST_CODES_FROM_CSD, tempList);
				}
				else if (mapInstructions.containsKey(toMbrOid + toAccOid + GP_INSTRUCTION_TRADE_INST_CODES_TO_CSD) && exInstCodesToCsdSet.contains(instCode)) {
					mapInstructions.get(toMbrOid + toAccOid + GP_INSTRUCTION_TRADE_INST_CODES_TO_CSD).add(instOid);
				}
				else if (listNext != null && StringUtils.equals(toMbrOid + toAccOid, toMbrOidNext + toAccOidNext) && exInstCodesToCsdSet.contains(instCode)
						&& exInstCodesToCsdSet.contains(instCodeNext)) {
					ArrayList<String> tempList = new ArrayList<>();
					tempList.add(instOid);
					mapInstructions.put(toMbrOid + toAccOid + GP_INSTRUCTION_TRADE_INST_CODES_TO_CSD, tempList);
				}
				else if (mapInstructions.containsKey(fromMbrOid + GP_INSTRUCTION_TRADE_INST_CODES_FROM_MBR) && exInstCodesFromMbrSet.contains(instCode)) {
					mapInstructions.get(fromMbrOid + GP_INSTRUCTION_TRADE_INST_CODES_FROM_MBR).add(instOid);
				}
				else if (listNext != null && StringUtils.equals(fromMbrOid, fromMbrOidNext) && exInstCodesFromMbrSet.contains(instCode) && exInstCodesFromMbrSet.contains(instCodeNext)) {
					ArrayList<String> tempList = new ArrayList<>();
					tempList.add(instOid);
					mapInstructions.put(fromMbrOid + GP_INSTRUCTION_TRADE_INST_CODES_FROM_MBR, tempList);
				}
				else {
					String instCodeGroupKey = "";
					String groupKey = "";
										
					if(exInstCodesFromCsdSet.contains(instCode)) {
						instCodeGroupKey = GP_INSTRUCTION_TRADE_INST_CODES_FROM_CSD;
						groupKey = fromMbrOid + fromAccOid;
					}
					else if(exInstCodesToCsdSet.contains(instCode)) {
						instCodeGroupKey = GP_INSTRUCTION_TRADE_INST_CODES_TO_CSD;
						groupKey = toMbrOid + toAccOid;
					}
					else if(exInstCodesFromMbrSet.contains(instCode)) {
						instCodeGroupKey = GP_INSTRUCTION_TRADE_INST_CODES_FROM_MBR;
						groupKey = fromMbrOid;
					}
										
					ArrayList<String> tempList = new ArrayList<>();
					tempList.add(instOid);
					mapInstructions.put(groupKey + instCodeGroupKey, tempList);
				}
			}
			
			MkkLogger.log(MkkLevel.INFO, "mapInstructions: " + new Gson().toJson(mapInstructions));

			for (Entry<String, ArrayList<String>> entry : mapInstructions.entrySet()) {

				if (!entry.getValue().isEmpty()) {

					HashMap<String, List<?>> resultPackageMap = PackageUtil.doPackaging(entry.getValue(), packageSize, new SP(), null, JMSConstants.WEBLOGIC_JMS_INSTRUCTION_QUEUE_FOR_TRADE, MksServiceEnum.INSTRUCTION_EXECUTE_TRADE_INSTRUCTIONS, true);

					updatePackageOid(resultPackageMap, instCodesOidFromList);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			sp.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		
		return sp;
	}
	
	/**
	 * INSTRUCTION_EXECUTE_TRADE_INSTRUCTIONS
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_EXECUTE_TRADE_INSTRUCTIONS)
	public SP executeTradeInstructions(SP spin) throws KSPException {
		spin.put(PARAM_KEY_LOG_PREFIX, "[ TRADE ]");
		return executeInstructions(spin);
	}

	/**
	 * INSTRUCTION_EXECUTE_INSTRUCTIONS
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_EXECUTE_INSTRUCTIONS)
	public SP executeInstructions(SP spin) throws KSPException {
		SP outSP = new SP();
		try {
			if (spin.existsAndNotBlank(PARAM_KEY_PROCESS_PACKAGE_OID)) {
				String logPrefixParam    = spin.getAsStringNotFound(PARAM_KEY_LOG_PREFIX);
				String processPackageOid = spin.getAsString(PARAM_KEY_PROCESS_PACKAGE_OID);
				
				String logPrefix = String.format("OR14 executeInstructions >> %s processPackageOid[ %s ] ", logPrefixParam, processPackageOid);

				List<?> instList;
				try {
					instList = (List<?>) PackageUtil.getPackageContent(processPackageOid);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.FATAL, logPrefix + " : Paket verisi alımında hata!!" + e);
					PackageUtil.clearTablePackageOid(Instruction.class, processPackageOid);
					outSP.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
					outSP.put("ERROR_CODE", ErrorConstants.PKG01_errorCode);

					return outSP;
				}

				List<String> instErrorList = new ArrayList<>();

				SP instructionSP = new SP();
				instructionSP.setServiceName(MksServiceEnum.INSTRUCTION_EXECUTE_ONE_INSTRUCTION);
				
				String instOid;
				String logDetail;
				for (int i = 0; i < instList.size(); i++) {
					instOid = instList.get(i).toString();
					logDetail = String.format("%s instOid [ %s ] : ", logPrefix, instOid);
				
					try {
						MkkLogger.log(MkkLevel.INFO, logDetail + "Talimat işlenmeye başladı");
						
						instructionSP.put(PARAM_KEY_INST_OID  , instList.get(i).toString());
						instructionSP.put(PARAM_KEY_LOG_PREFIX, logPrefixParam);
						ServiceExecuter.executeInNewTx(instructionSP);
					}
					catch (KSPException e) {
						MkkLogger.log(MkkLevel.WARN, logDetail + "Talimat işlenirken hata olustu !!", e);
						outSP.put(PARAM_KEY_PACKAGE_STATUS, KSPConstants.STATUS_CODE_PARTIAL_SUCCESS);
						instErrorList.add(instList.get(i).toString());
					}
				}

				if (!instErrorList.isEmpty()) {
					int clearListSize = Integer.parseInt(CacheUtil.getGeneralParamValue(InstructionConstants.INSTRUCTIONS_CLEAR_PACKAGE_ID_BATCH_SIZE, "500"));
					
					SP clearSP;
					int size = instErrorList.size();
					int index = 0;
					int toIndex = 0;
					int listIndex = 0;
					while (index < size) {
						toIndex = (index + clearListSize) > size ? size : index + clearListSize;
						List<String> subList = new ArrayList(instErrorList.subList(index, toIndex));
						index = toIndex;
						
						clearSP = new SP();
						clearSP.setServiceName( MksServiceEnum.CLEAR_INSTRUCTIONS_PACKAGE_ID);
						listIndex = 0;
						for(String oid : subList) {
							clearSP.put(PARAM_KEY_LIST,listIndex++ , PARAM_KEY_OBJID, oid);
						}
						
						try {
							ServiceExecuter.executeInNewTx(clearSP);
						}
						catch (Exception e) {
							MkkLogger.log(MkkLevel.WARN, logPrefix + " CLEAR_INSTRUCTIONS_PACKAGE_ID servisi hata aldi !!", e);
						}
					}
				}
			}
			else
				MkkLogger.log(MkkLevel.WARN, "OR14 >> PROCESS_PACKAGE_OID empty !!");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSP;
	}
	
	/**
	 * CLEAR_INSTRUCTIONS_PACKAGE_ID
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CLEAR_INSTRUCTIONS_PACKAGE_ID)
	public SP clearInstructionsPackageId(SP spin) throws KSPException {
		SP outSP = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			
			List<String> list = new ArrayList<>();
			
			for(int i=0;i<spin.getSize("LIST");i++)
				list.add(spin.getAsString("LIST", i, "OBJID"));
			
			StringBuilder sqlString = new StringBuilder("update instructions set process_package_oid = null where objid in (:objids) ");
			int resultCount = session.createSQLQuery(sqlString.toString()).setParameterList("objids", list).executeUpdate();
			
			MkkLogger.log(MkkLevel.INFO, "CLEAR_INSTRUCTIONS_PACKAGE_ID >> updated instructions count: " + resultCount);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSP;
	}

	/**
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_EXECUTE_ONE_INSTRUCTION)
	public SP executeInstructionForEngine(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			String instOid = spin.getAsString(PARAM_KEY_INST_OID);
			Instruction instruction = session.get(Instruction.class, instOid);
			Transaction transaction = executeInstruction(instOid);
			
			if (null != instruction && transaction != null) {
				SP invNotif = new SP();
				InstructionUtil.putAllParams(invNotif, instruction, transaction, false);
				invNotif.putAll(spin);
				invNotif.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_INV_NOTIFICATION);
				
				ServiceExecuter.execute(invNotif);
			}
		}
		catch (Exception e) {
			// Avoid multiple stack trace
			ExceptionHandler.throwExceptionWithoutLog(e);
		}

		return new SP();
	}

	@SuppressWarnings("unchecked")
	public static Transaction executeInstruction(String instOid) throws KSPException {
		SP tempSp = new SP();
		InstructionCode instCode = null;
		long processWaitTime = 0L;
		int tryCount = 0;
		Instruction instruction = null;
		Transaction transaction = null;
		try {
			Session session = HibernateUtil.getSession();

			Query<Instruction> query = session.createQuery("select i from Instruction i where i.objid=:objid");
			query.setParameter("objid", instOid);
			instruction = query.list().get(0);

			session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(instruction);
			session.refresh(instruction);

			if (!(instruction.getInstStat().equals(KSPConstants.BAKIYE_HAZIR) || instruction.getInstStat().equals(KSPConstants.BEKLEYEN))) {
				MkkLogger.log(MkkLevel.INFO, "OR14-ERROR-executeInstructionForEngine-Talimat :" + instruction.getObjid() + " Durum : " + instruction.getInstStat());
				return transaction;
			}

			// Instruction Information
			String fromAccountOid = instruction.getAccountByFromCsdAccIdOid();
			String toAccountOid = instruction.getAccountByToCsdAccIdOid();
			String fromSubOid = instruction.getSubAccountByFromSubAccCodeOid();
			String toSubOid = instruction.getSubAccountByToSubAccCodeOid();
			String secAddDefOid = instruction.getAddDefCodeOid();
			String instStat = instruction.getInstStat();
			BigDecimal remainder = instruction.getRemainder();
			String pieced = instruction.getPieced();
			BigDecimal priortiy = instruction.getPriority();
			String isinMicOid = instruction.getIsinsMicOid();
			String instCodeOid = instruction.getInstCodeOid();
			String bypassPriority = instruction.getBypassPriority();

			String[] instStats = null;

			instCode = CacheHelper.getCacheByOid(instCodeOid, InstructionCode.class);

			String[] piecedInstCodes = CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_ENGINE_PIECED_INST_CODES", "").getKeyValue().split(",");
			String[] priorityByPassInstCodes = CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_ENGINE_PRIORITY_BYPASS_INSTCODES", "").getKeyValue().split(",");

			// Hesap Üzerinde Bakiye Bekleyen, Bakiye Hazır, Bekleyen Talimat Var mı Kontrol edilir
			if (!ArrayUtils.contains(priorityByPassInstCodes, instCode.getInstCode()) && (instStat.equals(KSPConstants.BEKLEYEN) || instStat.equals(KSPConstants.BAKIYE_HAZIR) || instStat.equals(KSPConstants.BAKIYE_BEKLEYEN))) {
				if (!StringUtils.equals(bypassPriority, KSPConstants.EVET)) {
					if (BalanceUtil.higherPriorityInstExist(fromAccountOid, fromSubOid, isinMicOid, secAddDefOid, String.valueOf(instruction.getInstId()), String.valueOf(priortiy), true)) {
						MkkLogger.log(MkkLevel.INFO, "OR14-ERROR-executeInstructionForEngine-Talimat :" + instruction.getObjid() + " oncelikli talimat var havuza birakiliyor!");
						instruction.setProcessPackageOid(null);
						instruction.setInstStatWithLog(instruction.getMsgIdOid(), KSPConstants.BAKIYE_BEKLEYEN);
						session.update(instruction);
						session.flush();
						return transaction;
					}
				}
			}

			String today = new MKKDateTime(true).toDateString();
			String now = new MKKDateTime(false).toTimeString();

			SP multipleBalanceLogSP = new SP();
			
			if (fromAccountOid != null && !fromAccountOid.equals("")) {

				boolean parcali = false;
				BigDecimal transferAmount = BigDecimal.ZERO;

				// Bakiye Durumuna Bakılır
				Query<Balance> queryBalance = session.createQuery(
						"select balance from Balance balance " +
								"where balance.isLast = 'E' and " +
								"balance.addDefCodeOid =:addDefCodeOid and " +
								"balance.accountOid =:accountOid and " +
								"balance.subAccountOid =:subAccountOid and " +
								"balance.isinMicOid =:isinsMicOid");

				queryBalance.setParameter("addDefCodeOid", secAddDefOid);
				queryBalance.setParameter("accountOid", fromAccountOid);
				queryBalance.setParameter("subAccountOid", fromSubOid);
				queryBalance.setParameter("isinsMicOid", isinMicOid);

				List<Balance> list = queryBalance.list();

				Balance balanceFrom = null;
				if (!list.isEmpty()) {
					balanceFrom = list.get(0);
					if (balanceFrom.getBalance().compareTo(new BigDecimal(0)) == 0) {
						// Bakiyesi 0 ise durumu BB olarak güncellenir
						if (!instStat.equals(KSPConstants.BAKIYE_BEKLEYEN)) {
							instruction.setInstStat(KSPConstants.BAKIYE_BEKLEYEN);
							session.update(instruction);
							session.flush();
						}
						return transaction;
					}
				}
				else {
					// Bakiyesi yoksa durumu BB olarak güncellenir
					if (!instStat.equals(KSPConstants.BAKIYE_BEKLEYEN)) {
						instruction.setInstStat(KSPConstants.BAKIYE_BEKLEYEN);
						session.update(instruction);
						session.flush();
					}
					return transaction;
				}

				// Talimatın Remainder'ı bakiyeden büyük ise ve talimat Parçalı
				// değil ise durumu BB olarak güncellenir.
				BigDecimal balanceFromAmount = balanceFrom.getBalance();
				if (remainder.compareTo(balanceFromAmount) == 1 && pieced.equals("N")) {
					if (!instStat.equals(KSPConstants.BAKIYE_BEKLEYEN)) {
						instruction.setInstStat(KSPConstants.BAKIYE_BEKLEYEN);
						session.update(instruction);
						session.flush();
					}
					return transaction;
				}
				else if (remainder.compareTo(balanceFromAmount) == 1 && pieced.equals("Y")) {
					MkkLogger.log(MkkLevel.INFO, "Parcali Instruction Objid : " + instruction.getObjid() + " Amount : " + instruction.getAmount()
							+ " Balance : " + balanceFromAmount + " InstCode : " + instCode.getInstCode());
					if (instCode.getInstCode().equals(KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI)
							|| instCode.getInstCode().equals(KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI)
							|| instCode.getInstCode().equals(KSPConstants.SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI)
							|| instCode.getInstCode().equals(KSPConstants.SARTLI_VIRMAN_ZINCIR_SOZLESME)
							|| instCode.getInstCode().equals(KSPConstants.AK_SAKLAMACI_HESABI_TAKAS_HAVUZUNA_BORCLU)
							|| instCode.getInstCode().equals(KSPConstants.BRUT_AK_SAKLAMACI_HESABI_TAKAS_HAVUZUNA_BORCLU)) {
						// -0.0006, -0.006, 0.0006, 0.006 => 0.00
						// -0.06 => -0.06
						// 0.06 => 0.06
						int instructionDecimal = Integer
								.parseInt(CacheUtil.getGeneralParamByKeyCode(InstructionConstants.INSTRUCTION_DECIMAL, "2").getKeyValue());
						transferAmount = balanceFromAmount.setScale(instructionDecimal, BigDecimal.ROUND_DOWN);
					}
					else if (instCode.getInstCode().equals(KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI)) {
						transferAmount = balanceFromAmount.setScale(0, BigDecimal.ROUND_DOWN);
					}
					else {
						if (ArrayUtils.contains(piecedInstCodes, instCode.getInstCode())
								&& (instruction.getAmount().divide(BigDecimal.valueOf(100), 6, BigDecimal.ROUND_UNNECESSARY))
										.compareTo(balanceFromAmount) == 1) {
							instruction.setInstStat(KSPConstants.BAKIYE_BEKLEYEN);
							session.update(instruction);
							session.flush();
							return transaction;
						}
						else {
							transferAmount = balanceFromAmount;
						}
					}
					// Talimatın Remainder'ı bakiyeden büyük ve talimat Parçalı
					// ise
					// Bakiyenin yuvarlanmış hali 0'dan büyük değil ise
					// talimatın durumu BB olarak güncellenir.
					if (transferAmount.compareTo(new BigDecimal("0")) != 1) {
						instruction.setInstStat(KSPConstants.BAKIYE_BEKLEYEN);
						session.update(instruction);
						session.flush();
						return transaction;
					}
					parcali = true;
				}
				else {
					transferAmount = remainder;
				}

				if (transferAmount.compareTo(new BigDecimal(0)) == 0)
					throw new KSPException(ErrorConstants.B100_errorCode, "Error is occured: TransferAmount 0, INST_OID: " + instruction.getObjid());
				
				// check if amount is compatible with TransactionFactory
				if (!InstructionUtil.checkTransactionFactor(isinMicOid, transferAmount, false, instOid) && !instStat.equals(KSPConstants.BAKIYE_BEKLEYEN)) {
					instruction.setInstStat(KSPConstants.BAKIYE_BEKLEYEN);
					session.update(instruction);
					session.flush();
					return transaction;
				}

				// Gönderen Yatırımcının Hesap Bakiyesi Azaltılır.
				HibernateUtil.evict(balanceFrom);
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.MKK_INST_UPDATE_BALANCE_FOR_ENGINE);
				tempSp.put("MKK_INST_OID", instruction.getObjid());
				tempSp.put("MKK_INST_ACC_OID", balanceFrom.getAccountOid());
				tempSp.put("MKK_INST_SUB_ACC_OID", balanceFrom.getSubAccountOid());
				tempSp.put("MKK_INST_ADD_DEF_CODE_OID", balanceFrom.getAddDefCodeOid());
				tempSp.put("MKK_INST_ISINS_MIC_OID", balanceFrom.getIsinMicOid());
				tempSp.put("MKK_INST_MBR_ID_OID", balanceFrom.getMbrIdOid());
				tempSp.put("MKK_INST_CODE_OID", instCodeOid);
				tempSp.put("MKK_INST_BALANCE", transferAmount.toString());
				tempSp.put("MKK_INST_TODAY", today);
				tempSp.put("MKK_INST_DECREASE", "");
				SP balanceOutSP = ServiceExecuter.execute(tempSp);
				processWaitTime = processWaitTime + balanceOutSP.get("PROCESS_WAIT_TIME").toLong();
				tryCount = tryCount + balanceOutSP.get("TRY_COUNT").toInteger();
				
				// For multiple BalanceLog adding
				multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));

				// Alan yatırımcının bakiyesi bulunur
				if (StringUtils.isNotBlank(toAccountOid)) {

					tempSp = new SP();
					tempSp.setServiceName(MksServiceEnum.MKK_INST_UPDATE_BALANCE_FOR_ENGINE);
					tempSp.put("MKK_INST_OID", instruction.getObjid());
					tempSp.put("MKK_INST_ACC_OID", toAccountOid);
					tempSp.put("MKK_INST_SUB_ACC_OID", toSubOid);
					tempSp.put("MKK_INST_ADD_DEF_CODE_OID", secAddDefOid);
					tempSp.put("MKK_INST_ISINS_MIC_OID", isinMicOid);
					tempSp.put("MKK_INST_BALANCE", transferAmount.toString());
					tempSp.put("MKK_INST_CODE_OID", instCodeOid);
					tempSp.put("MKK_INST_TODAY", today);
					tempSp.put("MKK_INST_INCREASE", "");
					String mbrIdOid = BalanceUtil.getAccount(toAccountOid).getAsString("MEMBER_ID_OID");
					tempSp.put("MKK_INST_MBR_ID_OID", mbrIdOid);
					balanceOutSP = ServiceExecuter.execute(tempSp);
					processWaitTime = processWaitTime + balanceOutSP.get("PROCESS_WAIT_TIME").toLong();
					tryCount = tryCount + balanceOutSP.get("TRY_COUNT").toInteger();
					
					// For multiple BalanceLog adding
					multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
				}

				// Hareket kaydı yaratılır.
				transaction = InstructionUtil.createTransaction(instruction, transferAmount, today, now);

				if (parcali) {
					if (remainder.subtract(transferAmount).compareTo(new BigDecimal(0)) == 0) {
						// İşlem parçalı ise ve Remaınder'ı 0 kalıyor ise
						// talimatın durumu OK olarak güncellenir
						instruction.setInstStat(KSPConstants.GERCEKLESTI);
						instruction.setRemainder(remainder.subtract(transferAmount));
						instruction.setProcessWaitTime(String.valueOf(processWaitTime));
						instruction.setOpDate(new MKKDateTime().getDateTime());
						instruction.setTryCount(String.valueOf(tryCount));
						session.update(instruction);
						session.flush();
					}
					else {
						// İşlem parçalı ise ve Remaınder'ı 0 kalmıyor ise
						// talimatın durumu BB olarak güncellenir
						if (!instStat.equals(KSPConstants.BAKIYE_BEKLEYEN)) {
							instruction.setInstStat(KSPConstants.BAKIYE_BEKLEYEN);
							instruction.setRemainder(remainder.subtract(transferAmount));
							session.update(instruction);
							session.flush();
						}
					}

					InstructionUtil.makeNotification(transaction, instCode, KSPConstants.HAYIR);

					if (toAccountOid != null) {

						// Alan hesap üzerinde BB olan talimatların durumu BH
						// yapılır
						String sql = "UPDATE INSTRUCTIONS SET INST_STAT=?, PROCESS_PACKAGE_OID = NULL  "
						        + "    WHERE FROM_CSD_ACC_ID_OID=?	AND  FROM_SUB_ACC_CODE_OID=?  AND  ISIN_MIC_OID =? AND ADD_DEF_CODE_OID=?  AND VL_END_DATE>=to_date(? ,'YYYYMMDD')  AND  VL_END_TIME >=?  AND   INST_STAT=? ";

						NativeQuery<?> sQuery = session.createSQLQuery(sql);

						sQuery.setParameter(1, KSPConstants.BAKIYE_HAZIR);
						sQuery.setParameter(2, toAccountOid);
						sQuery.setParameter(3, toSubOid);
						sQuery.setParameter(4, isinMicOid);
						sQuery.setParameter(5, secAddDefOid);
						sQuery.setParameter(6, new MKKDateTime(true).toDateString());
						sQuery.setParameter(7, new MKKDateTime(false).toTimeString());
						sQuery.setParameter(8, KSPConstants.BAKIYE_BEKLEYEN);

						sQuery.executeUpdate();
						session.flush();

					}
				}
				else {
					// Parçalı değil ise, OK olarak guncellenir
					instruction.setRemainder(remainder.subtract(transferAmount));
					instruction.setInstStat(KSPConstants.GERCEKLESTI);

					instruction.setProcessWaitTime(String.valueOf(processWaitTime));
					instruction.setOpDate(new MKKDateTime().getDateTime());
					instruction.setTryCount(String.valueOf(tryCount));

					session.update(instruction);
					session.flush();

					InstructionUtil.makeNotification(transaction, instCode, KSPConstants.HAYIR);

					if (toAccountOid != null) {

						// Alan hesap üzerinde BB olan talimatların durumu BH
						// yapılır
						String sql = "UPDATE INSTRUCTIONS SET INST_STAT=?, PROCESS_PACKAGE_OID = NULL  "
						        + "    WHERE FROM_CSD_ACC_ID_OID=?	AND  FROM_SUB_ACC_CODE_OID=?  AND ISIN_MIC_OID =? AND ADD_DEF_CODE_OID=?  AND VL_END_DATE>=to_date(? ,'YYYYMMDD')  AND  VL_END_TIME >=?  AND   INST_STAT=? ";

						NativeQuery<?> sQuery = session.createSQLQuery(sql);

						sQuery.setParameter(1, KSPConstants.BAKIYE_HAZIR);
						sQuery.setParameter(2, toAccountOid);
						sQuery.setParameter(3, toSubOid);
						sQuery.setParameter(4, isinMicOid);
						sQuery.setParameter(5, secAddDefOid);
						sQuery.setParameter(6, new MKKDateTime(true).toDateString());
						sQuery.setParameter(7, new MKKDateTime(false).toTimeString());
						sQuery.setParameter(8, KSPConstants.BAKIYE_BEKLEYEN);

						sQuery.executeUpdate();
						session.flush();
					}
				}
			}
			else if (toAccountOid != null && !toAccountOid.equals("")) {
				// OR14.2 - gönderen hesap boş, Alıcı hesap var

				// bakiyesi yoksa yaratılır
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.MKK_INST_UPDATE_BALANCE_FOR_ENGINE);
				tempSp.put("MKK_INST_OID", instruction.getObjid());
				tempSp.put("MKK_INST_ACC_OID", toAccountOid);
				tempSp.put("MKK_INST_SUB_ACC_OID", toSubOid);
				tempSp.put("MKK_INST_ADD_DEF_CODE_OID", secAddDefOid);
				tempSp.put("MKK_INST_ISINS_MIC_OID", isinMicOid);
				tempSp.put("MKK_INST_BALANCE", instruction.getAmount().toString());
				tempSp.put("MKK_INST_INCREASE", "");
				tempSp.put("MKK_INST_TODAY", today);
				String mbrIdOid = BalanceUtil.getAccount(toAccountOid).getAsString("MEMBER_ID_OID");
				tempSp.put("MKK_INST_MBR_ID_OID", mbrIdOid);
				SP balanceOutSP = ServiceExecuter.execute(tempSp);
				processWaitTime = processWaitTime + balanceOutSP.get("PROCESS_WAIT_TIME").toLong();
				tryCount = tryCount + balanceOutSP.get("TRY_COUNT").toInteger();
				
				// For multiple BalanceLog adding
				multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));

				// hareket kaydı yaratılır
				transaction = InstructionUtil.createTransaction(instruction, instruction.getAmount(), today, now);

				// Talimatın durumu OK olarak güncellenir
				instruction.setRemainder(instruction.getRemainder().subtract(instruction.getAmount()));
				instruction.setInstStat(KSPConstants.GERCEKLESTI);
				instruction.setProcessWaitTime(String.valueOf(processWaitTime));
				instruction.setOpDate(new MKKDateTime().getDateTime());
				instruction.setTryCount(String.valueOf(tryCount));
				session.update(instruction);
				session.flush();

				InstructionUtil.makeNotification(transaction, instCode, KSPConstants.HAYIR);

				// Alan hesap üzerinde BB olan talimatlar BH yapılır
				String sql = "UPDATE INSTRUCTIONS SET INST_STAT=?, PROCESS_PACKAGE_OID = NULL  "
						+ "    WHERE  FROM_CSD_ACC_ID_OID=?	AND  FROM_SUB_ACC_CODE_OID=?  AND  ISIN_MIC_OID =? AND ADD_DEF_CODE_OID=?  AND VL_END_DATE>=to_date(? ,'YYYYMMDD')  AND  VL_END_TIME >=?  AND   INST_STAT=? ";

				NativeQuery<?> sQuery = session.createSQLQuery(sql);
				sQuery.setParameter(1, KSPConstants.BAKIYE_HAZIR);
				sQuery.setParameter(2, toAccountOid);
				sQuery.setParameter(3, toSubOid);
				sQuery.setParameter(4, isinMicOid);
				sQuery.setParameter(5, secAddDefOid);
				sQuery.setParameter(6, new MKKDateTime(true).toDateString());
				sQuery.setParameter(7, new MKKDateTime(false).toTimeString());
				sQuery.setParameter(8, KSPConstants.BAKIYE_BEKLEYEN);

				sQuery.executeUpdate();
				session.flush();
			}
			
			// Add multiple BalanceLog
			if(!multipleBalanceLogSP.isEmpty()) {
				multipleBalanceLogSP.setServiceName(MksServiceEnum.INST_ADD_MULTIPLE_BALANCE_LOG);
				ServiceExecuter.execute(multipleBalanceLogSP);
			}
		}
		catch (Exception e) {
			// Avoid multiple stack trace
			ExceptionHandler.throwExceptionWithoutLog(e);
		}
		
		return transaction;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITY_FILL_INSTRUCTION_QUEUE)
	public SP fillSecurity(SP spin) throws KSPException {
		int orderSum = 0;
		try {
			List<String> allExInstCodeList = getAllExInstCodeList();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("SELECT isin_mic_oid, from_mbr_id_oid, package_size, priority from (               ");
			queryBuilder.append("SELECT DISTINCT i.isin_mic_oid, i.from_mbr_id_oid, eim.package_size, eim.priority ");
			queryBuilder.append("  FROM instructions i, engine_isins_mics eim                                      ");
			queryBuilder.append(" WHERE (i.inst_stat = :instStat1 OR i.inst_stat = :instStat2)                     ");
			queryBuilder.append("   AND i.record_status = 'A'                                                      ");
			queryBuilder.append("   AND i.process_package_oid is null                                              ");
			queryBuilder.append("   AND eim.record_status='A'                                                      ");
			queryBuilder.append("   AND eim.isin_mic_oid= i.isin_mic_oid                                           ");
			queryBuilder.append("   AND i.vl_start_date <= TO_DATE (:startDate, 'YYYYMMDD')                        ");
			queryBuilder.append("   AND i.vl_end_date   >= TO_DATE (:endDate, 'YYYYMMDD')                          ");
			if (!allExInstCodeList.isEmpty())
				queryBuilder.append(" AND i.inst_code_oid not in (:exInstCodes)						 			   ");
			
			queryBuilder.append("   AND eim.sec_stat=:secStat )													   ");
			queryBuilder.append(" ORDER BY priority asc 														   ");
			
			Query<Object[]> query = HibernateUtil.getSession().createSQLQuery(queryBuilder.toString());

			String today = new MKKDateTime(true).toDateString();

			query.setParameter(QUERY_PARAM_INST_STAT_1, KSPConstants.BAKIYE_HAZIR);
			query.setParameter(QUERY_PARAM_INST_STAT_2, KSPConstants.BEKLEYEN);
			query.setParameter(QUERY_PARAM_START_DATE, today);
			query.setParameter(QUERY_PARAM_END_DATE, today);
			if (!allExInstCodeList.isEmpty())
				query.setParameterList(QUERY_PARAM_EX_INST_CODES, allExInstCodeList);
			
			query.setParameter(QUERY_PARAM_SEC_STAT, KSPConstants.AKTIF);
			
			List<Object[]> list = query.list();
			
			if(list.isEmpty())
				return null;

			SP instructionSP = new SP();
			instructionSP.setServiceName(MksServiceEnum.MKK_INST_RUN_INST);
			instructionSP.put(PARAM_KEY_MAX_QUERY_COUNT, spin.getAsString(PARAM_KEY_MAX_QUERY_COUNT));

			for (Object[] row : list) {
				instructionSP.put(PARAM_KEY_ISIN_MIC_OID, row[0].toString());
				instructionSP.put(PARAM_KEY_MBR_ID_OID  , Tools.defaultEmptyIfNull(row[1]));
				instructionSP.put(PARAM_KEY_PACKAGE_SIZE, row[2].toString());
				
				ServiceExecuter.executeInNewTx(instructionSP);
				
				orderSum += instructionSP.getIntOrZero(KSPConstants.JOB_QUERY_SIZE);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}

		return null;
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	private static void updatePackageOid(HashMap<String, List<?>> resultPackageMap, List<String> instCodesOidFromList) throws KSPException {
		for (Entry<String, List<?>> packageEntry : resultPackageMap.entrySet()) {
			int size = packageEntry.getValue().size();
			int index = 0;
			int toIndex = 0;

			while (index < size) {
				toIndex = (index + 1000) > size ? size : index + 1000;
				List<String> subList = new ArrayList(packageEntry.getValue().subList(index, toIndex));
				index = toIndex;
				
				updatePackageOid(subList, instCodesOidFromList, packageEntry.getKey());
			}
		}
	}

	private static void updatePackageOid(List<String> subList, List<String> instCodeOidList, String packageOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder updateInstSql = new StringBuilder();
			updateInstSql.append("update instructions set process_package_oid = :packageOid ");
			if(!instCodeOidList.isEmpty())
				updateInstSql.append(", bypass_priority = CASE  WHEN (inst_code_oid in (:instCodeList)) THEN 'Y' ELSE 'N' END  ");
			updateInstSql.append(" where objid in (:objidList) ");

			NativeQuery<?> updateStmt = session.createSQLQuery(updateInstSql.toString());
			updateStmt.setParameterList(QUERY_PARAM_OBJID_LIST, subList);
			updateStmt.setParameter(QUERY_PARAM_PACKAGE_OID   , packageOid);
			if(!instCodeOidList.isEmpty())
				updateStmt.setParameterList(QUERY_PARAM_INST_CODE_LIST, instCodeOidList);
				
			int updatedCount = updateStmt.executeUpdate();

			MkkLogger.log(MkkLevel.INFO, String.format("updatePackageOid >> %d instruction updated for packageOid: %s [ instCodeOidList.isEmpty : %b ] ", updatedCount, packageOid, instCodeOidList.isEmpty()));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static List<String> getAllExInstCodeList() {
		List<String> allExInstCodeList = new ArrayList<>();
		allExInstCodeList.addAll(CacheUtil.getGeneralParamValueAsList(GP_INSTRUCTION_TRADE_INST_CODES));
		allExInstCodeList.addAll(CacheUtil.getGeneralParamValueAsList(InstructionConstants.GP_INSTRUCTION_TURIB_TRADE_INST_CODES));
		allExInstCodeList.addAll(BulkInstructionProcessorType.getAllInstCodeList());

		return allExInstCodeList;
	}
}