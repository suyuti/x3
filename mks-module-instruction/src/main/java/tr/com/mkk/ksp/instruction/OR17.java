package tr.com.mkk.ksp.instruction;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOG_PREFIX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_QUERY_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_DECREASE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_INCREASE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ISINS_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_SUB_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TODAY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PACKAGE_SIZE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PACKAGE_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_PACKAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_WAIT_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRY_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INST_CODE_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INST_STAT_1;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INST_STAT_2;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PACKAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEC_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_ACCOUNT_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TURIB_EX_INST_CODES;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VL_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VL_END_TIME;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VL_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VL_START_TIME;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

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
import tr.com.mkk.ksp.instruction.internal.InstructionConstants;
import tr.com.mkk.ksp.instruction.internal.InstructionUtil;
import tr.com.mkk.ksp.instruction.orm.Balance;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.instruction.orm.InstructionCode;
import tr.com.mkk.ksp.instruction.orm.Transaction;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Instruction)
public class OR17 {
	
	/**
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITY_FILL_TURIB_INSTRUCTION_QUEUE)
	public SP fillSecurity(SP spin) throws KSPException {
		int orderSum = 0;
		
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   SELECT isin_mic_oid,                                                   ");
			queryBuilder.append("          from_mbr_id_oid,                                                ");
			queryBuilder.append("          package_size,                                                   ");
			queryBuilder.append("          priority                                                        ");
			queryBuilder.append("     FROM (                                                               ");
			queryBuilder.append("            SELECT DISTINCT i.isin_mic_oid,                               ");
			queryBuilder.append("                            i.from_mbr_id_oid,                            ");
			queryBuilder.append("                            eim.package_size,                             ");
			queryBuilder.append("                            eim.priority                                  ");
			queryBuilder.append("              FROM instructions i, engine_isins_mics eim                  ");
			queryBuilder.append("             WHERE (i.inst_stat = :instStat1 OR i.inst_stat = :instStat2) ");
			queryBuilder.append("               AND i.record_status = 'A'                                  ");
			queryBuilder.append("               AND i.process_package_oid is null                          ");
			queryBuilder.append("               AND eim.record_status='A'                                  ");
			queryBuilder.append("               AND eim.isin_mic_oid= i.isin_mic_oid                       ");
			queryBuilder.append("               AND i.vl_start_date <= TO_DATE (:startDate, 'YYYYMMDD')    ");
			queryBuilder.append("               AND i.vl_end_date   >= TO_DATE (:endDate, 'YYYYMMDD')      ");

			List<String> allTuribExInstCodeList = getAllTuribExInstCodeList();
			
			if(allTuribExInstCodeList.isEmpty())
				throw new KSPException(ErrorConstants.KTE73_errorCode, "İlgili genel parametre bilgisi boş olamaz.");
			
			queryBuilder.append("           AND i.inst_code_oid in (:exTuribInstCodes)                     ");
			queryBuilder.append("               AND eim.sec_stat=:secStat   							   ");
			queryBuilder.append("          )											                   ");
			queryBuilder.append(" ORDER BY priority asc 												   ");

			Query<Object[]> query = HibernateUtil.getSession().createSQLQuery(queryBuilder.toString());

			String today = new MKKDateTime(true).toDateString();

			query.setParameter(QUERY_PARAM_INST_STAT_1, KSPConstants.BAKIYE_HAZIR);
			query.setParameter(QUERY_PARAM_INST_STAT_2, KSPConstants.BEKLEYEN);
			query.setParameter(QUERY_PARAM_START_DATE,  today);
			query.setParameter(QUERY_PARAM_END_DATE,    today);
			query.setParameter(QUERY_PARAM_SEC_STAT,    KSPConstants.AKTIF);
			query.setParameterList(QUERY_PARAM_TURIB_EX_INST_CODES, allTuribExInstCodeList);

			List<Object[]> list = query.list();

			if(!list.isEmpty()) {
				SP instructionSP = new SP();
				instructionSP.setServiceName(MksServiceEnum.MKK_INST_TURIB_RUN_INST);
				instructionSP.put(PARAM_KEY_MAX_QUERY_COUNT, spin.getAsString(PARAM_KEY_MAX_QUERY_COUNT));

				for (Object[] row : list) {
					instructionSP.put(PARAM_KEY_ISIN_MIC_OID, 	row[0].toString());
					instructionSP.put(PARAM_KEY_MBR_ID_OID, 	Tools.defaultEmptyIfNull(row[1]));
					instructionSP.put(PARAM_KEY_PACKAGE_SIZE, 	row[2].toString());

					ServiceExecuter.executeInNewTx(instructionSP);

					orderSum += instructionSP.getIntOrZero(KSPConstants.JOB_QUERY_SIZE);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}

		return new SP();
	}
	
	/**
	 * 
	 * @param sp
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_INST_TURIB_RUN_INST)
	public SP valorPending(SP sp) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();

			String today 	= new MKKDateTime(true).toDateString();
			String now 		= new MKKDateTime(false).toTimeString();
			String mbrOid 	= sp.getAsStringNotFound(PARAM_KEY_MBR_ID_OID);


			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select instruction.objid                                                                                            ");
			queryBuilder.append("    from Instruction instruction                                                                                      ");
			queryBuilder.append("   where instruction.processPackageOid is null                                                                        ");
			queryBuilder.append("     and (instruction.instStat = :instStat1 or instruction.instStat = :instStat2)                                     ");
			queryBuilder.append("     and instruction.vlStartDate <= to_date(:vlStartDate, 'YYYYMMDD')                                                 ");
			queryBuilder.append("     and instruction.vlEndDate   >= to_date(:vlEndDate, 'YYYYMMDD')                                                   ");
			queryBuilder.append("     and (                                                                                                            ");
			queryBuilder.append("           (instruction.vlStartDate <= to_date(:vlStartDate, 'YYYYMMDD') and instruction.vlStartTime <= :vlStartTime) ");
			queryBuilder.append("            or                                                                                                        ");
			queryBuilder.append("           (instruction.vlStartDate < to_date(:vlStartDate, 'YYYYMMDD'))                                              ");
			queryBuilder.append("         )                                                                                                            ");
			queryBuilder.append("     and (                                                                                                            ");
			queryBuilder.append("           (instruction.vlEndDate >= to_date(:vlEndDate, 'YYYYMMDD') and instruction.vlEndTime >= :vlEndTime )        ");
			queryBuilder.append("            or                                                                                                        ");
			queryBuilder.append("           (instruction.vlEndDate > to_date(:vlEndDate, 'YYYYMMDD'))                                                  ");
			queryBuilder.append("         )                                                                                                            ");
			queryBuilder.append("     and instruction.isinsMicOid = :isinMicOid 			");

			if (StringUtils.isNotEmpty(mbrOid))
				queryBuilder.append(" and instruction.memberByFromMbrIdOid = :mbrIdOid ");

			List<String> allTuribExInstCodeList = getAllTuribExInstCodeList();
			
			if(allTuribExInstCodeList.isEmpty())
				throw new KSPException(ErrorConstants.KTE73_errorCode, "İlgili genel parametre bilgisi boş olamaz.");
			
			queryBuilder.append("     and instruction.instCodeOid in (:exTuribInstCodes)                                                               ");
			queryBuilder.append("order by instruction.priority asc, instruction.csdPriority desc, instruction.instId asc, instruction.instSeqNo asc, instruction.amount asc ");

			Query<String> query = session.createQuery(queryBuilder.toString());
			
			query.setParameter(QUERY_PARAM_INST_STAT_1, KSPConstants.BEKLEYEN);
			query.setParameter(QUERY_PARAM_INST_STAT_2, KSPConstants.BAKIYE_HAZIR);
			query.setParameter(QUERY_PARAM_VL_START_DATE, today);
			query.setParameter(QUERY_PARAM_VL_END_DATE, today);
			query.setParameter(QUERY_PARAM_VL_START_TIME, now);
			query.setParameter(QUERY_PARAM_VL_END_TIME, now);
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, sp.getAsString(PARAM_KEY_ISIN_MIC_OID));
			query.setParameterList(QUERY_PARAM_TURIB_EX_INST_CODES, allTuribExInstCodeList);

			if (StringUtils.isNotEmpty(mbrOid))
				query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrOid);

			query.setMaxResults(Integer.parseInt(sp.getAsString(PARAM_KEY_MAX_QUERY_COUNT)));

			List<String> instructionList = query.list();
			sp.put(KSPConstants.JOB_QUERY_SIZE, instructionList.size());

			int packageSize = sp.getIntOrZero(PARAM_KEY_PACKAGE_SIZE);
			if (packageSize == 0)
				packageSize = 100;
			
			if (!instructionList.isEmpty()) {
				HashMap<String, List<?>> resultPackageMap = PackageUtil.doPackaging(instructionList, packageSize, new SP(), null, JMSConstants.WEBLOGIC_JMS_TURIB_QUEUE, MksServiceEnum.INSTRUCTION_EXECUTE_TURIB_INSTRUCTIONS, true);

				updatePackageOid(resultPackageMap, Collections.emptyList());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	/**
	 * INSTRUCTION_EXECUTE_INSTRUCTIONS
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_EXECUTE_TURIB_INSTRUCTIONS)
	public SP executeInstructions(SP spin) throws KSPException {
		SP outSP = new SP();

		try {
			if (spin.existsAndNotBlank(PARAM_KEY_PROCESS_PACKAGE_OID)) {
				String logPrefixParam = spin.getAsStringNotFound(PARAM_KEY_LOG_PREFIX);
				String processPackageOid = spin.getAsString(PARAM_KEY_PROCESS_PACKAGE_OID);

				String logPrefix = String.format("OR17 executeInstructions >> %s processPackageOid[ %s ] ", logPrefixParam, processPackageOid);

				List<String> instList;
				try {
					instList = (List<String>) PackageUtil.getPackageContent(processPackageOid);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.FATAL, logPrefix + " : Paket verisi alımında hata!!" + e);
					PackageUtil.clearTablePackageOid(Instruction.class, processPackageOid);
					outSP.put(PARAM_KEY_PACKAGE_STATUS, KSPConstants.STATUS_CODE_ERROR);
					outSP.put(PARAM_KEY_ERROR_CODE, ErrorConstants.PKG01_errorCode);

					return outSP;
				}

				List<String> instErrorList = new ArrayList<>();

				SP instructionSP = new SP();
				instructionSP.setServiceName(MksServiceEnum.INSTRUCTION_EXECUTE_TURIB_ONE_INSTRUCTION);

				for (int i = 0; i < instList.size(); i++) {
					String instOid = instList.get(i);
					String logDetail = String.format("%s instOid [ %s ] : ", logPrefix, instOid);

					try {
						MkkLogger.log(MkkLevel.INFO, logDetail + "Talimat işlenmeye başladı");

						instructionSP.put(PARAM_KEY_INST_OID, instOid);
						instructionSP.put(PARAM_KEY_LOG_PREFIX, logPrefixParam);
						ServiceExecuter.executeInNewTx(instructionSP);
					}
					catch (KSPException e) {
						MkkLogger.log(MkkLevel.WARN, logDetail + "Talimat işlenirken hata olustu !!", e);
						outSP.put(PARAM_KEY_PACKAGE_STATUS, KSPConstants.STATUS_CODE_PARTIAL_SUCCESS);
						instErrorList.add(instOid);
					}
				}

				if (!instErrorList.isEmpty()) {
					int clearListSize = Integer.parseInt(CacheUtil.getGeneralParamValue(InstructionConstants.INSTRUCTIONS_CLEAR_PACKAGE_ID_BATCH_SIZE, "500"));

					SP clearSP = new SP();
					int size = instErrorList.size();
					int index = 0;
					int toIndex = 0;
					int listIndex = 0;

					while (index < size) {

						toIndex = (index + clearListSize) > size ? size : index + clearListSize;
						List<String> subList = new ArrayList(instErrorList.subList(index, toIndex));
						index = toIndex;

						clearSP.clear();
						clearSP.setServiceName(MksServiceEnum.CLEAR_INSTRUCTIONS_TURIB_PACKAGE_ID);
						listIndex = 0;

						for (String oid : subList)
							clearSP.put(PARAM_KEY_LIST, listIndex++, PARAM_KEY_OBJID, oid);

						try {
							ServiceExecuter.executeInNewTx(clearSP);
						}
						catch (Exception e) {
							MkkLogger.log(MkkLevel.WARN, logPrefix + " CLEAR_INSTRUCTIONS_TURIB_PACKAGE_ID servisi hata aldi !!", e);
						}
					}
				}
			}
			else
				MkkLogger.log(MkkLevel.WARN, "OR17 >> PROCESS_PACKAGE_OID empty !!");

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
	@MksService(serviceName = MksServiceEnum.INSTRUCTION_EXECUTE_TURIB_ONE_INSTRUCTION)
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

		Transaction transaction = null;
		try {
			Session session = HibernateUtil.getSession();

			Instruction instruction = session.get(Instruction.class, instOid);

			session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(instruction);
			session.refresh(instruction);

			if (!(instruction.getInstStat().equals(KSPConstants.BAKIYE_HAZIR) || instruction.getInstStat().equals(KSPConstants.BEKLEYEN))) {
				MkkLogger.log(MkkLevel.INFO, "OR17-ERROR-executeInstructionForEngine-Talimat :" + instruction.getObjid() + " Durum : " + instruction.getInstStat());
				return transaction;
			}

			// Instruction Information
			String fromAccountOid 	= instruction.getAccountByFromCsdAccIdOid();
			String toAccountOid 	= instruction.getAccountByToCsdAccIdOid();
			String fromSubOid 		= instruction.getSubAccountByFromSubAccCodeOid();
			String toSubOid 		= instruction.getSubAccountByToSubAccCodeOid();
			String secAddDefOid 	= instruction.getAddDefCodeOid();
			String instStat 		= instruction.getInstStat();
			BigDecimal remainder 	= instruction.getRemainder();
			String pieced 			= instruction.getPieced();
			BigDecimal priortiy 	= instruction.getPriority();
			String isinMicOid 		= instruction.getIsinsMicOid();
			String instCodeOid 		= instruction.getInstCodeOid();
			String bypassPriority 	= instruction.getBypassPriority();

			InstructionCode instCode 			= CacheHelper.getCacheByOid(instCodeOid, InstructionCode.class);

			String[] piecedInstCodes 			= CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_ENGINE_PIECED_INST_CODES", "").getKeyValue().split(",");
			String[] priorityByPassInstCodes 	= CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_ENGINE_PRIORITY_BYPASS_INSTCODES", "").getKeyValue().split(",");

			// Hesap Üzerinde Bakiye Bekleyen, Bakiye Hazır, Bekleyen Talimat Var mı Kontrol edilir
			if ( (!ArrayUtils.contains(priorityByPassInstCodes, instCode.getInstCode()) && (instStat.equals(KSPConstants.BEKLEYEN) || instStat.equals(KSPConstants.BAKIYE_HAZIR) || instStat.equals(KSPConstants.BAKIYE_BEKLEYEN)))
			        && (!StringUtils.equals(bypassPriority, KSPConstants.EVET))
			        && (BalanceUtil.higherPriorityInstExist(fromAccountOid, fromSubOid, isinMicOid, secAddDefOid, String.valueOf(instruction.getInstId()), String.valueOf(priortiy), true)) ) {
				
				MkkLogger.log(MkkLevel.INFO, "OR17-ERROR-executeInstructionForEngine-Talimat :" + instruction.getObjid() + " oncelikli talimat var havuza birakiliyor!");
				
				instruction.setProcessPackageOid(null);
				instruction.setInstStatWithLog(instruction.getMsgIdOid(), KSPConstants.BAKIYE_BEKLEYEN);
				
				session.update(instruction);
				session.flush();
				
				return transaction;
			}
			
			long processWaitTime 	= 0L;
			int tryCount 			= 0;
			String today 			= new MKKDateTime(true).toDateString();
			String now 				= new MKKDateTime(false).toTimeString();
			SP multipleBalanceLogSP = new SP();
			SP tempSp 				= new SP();

			if (fromAccountOid != null && !fromAccountOid.equals("")) {

				boolean parcali = false;
				
				// Bakiye Durumuna Bakılır
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("  select balance                                ");
				queryBuilder.append("    from Balance balance                        ");
				queryBuilder.append("   where balance.isLast = 'E'                   ");
				queryBuilder.append("     and balance.addDefCodeOid =:addDefCodeOid  ");
				queryBuilder.append("     and balance.accountOid =:accountOid        ");
				queryBuilder.append("     and balance.subAccountOid =:subAccountOid  ");
				queryBuilder.append("     and balance.isinMicOid =:isinMicOid        ");

				Query<Balance> queryBalance = session.createQuery(queryBuilder.toString());

				queryBalance.setParameter(QUERY_PARAM_ADD_DEF_CODE_OID, 	secAddDefOid);
				queryBalance.setParameter(QUERY_PARAM_ACCOUNT_OID, 	fromAccountOid);
				queryBalance.setParameter(QUERY_PARAM_SUB_ACCOUNT_OID, 	fromSubOid);
				queryBalance.setParameter(QUERY_PARAM_ISIN_MIC_OID, 	isinMicOid);

				List<Balance> list = queryBalance.list();

				Balance balanceFrom = null;
				if (!list.isEmpty()) {
					
					balanceFrom = list.get(0);
					if (balanceFrom.getBalance().compareTo(BigDecimal.ZERO) == 0) {
						// Bakiyesi 0 ise durumu BB olarak güncellenir
						updateInstStatToBB(instruction, instStat);
						
						return transaction;
					}
				}
				else {
					// Bakiyesi yoksa durumu BB olarak güncellenir
					updateInstStatToBB(instruction, instStat);
					
					return transaction;
				}

				BigDecimal transferAmount;

				// Talimatın Remainder'ı bakiyeden büyük ise ve talimat Parçalı. Değil ise durumu BB olarak güncellenir.
				BigDecimal balanceFromAmount = balanceFrom.getBalance();	
				if (remainder.compareTo(balanceFromAmount) > 0 && pieced.equals("N")) {
					updateInstStatToBB(instruction, instStat);
					
					return transaction;
				}
				else if (remainder.compareTo(balanceFromAmount) > 0 && pieced.equals("Y")) {
					
					MkkLogger.log(MkkLevel.INFO, "Parcali Instruction Objid : " + instruction.getObjid() + " Amount : " + instruction.getAmount() + " Balance : " + balanceFromAmount + " InstCode : " + instCode.getInstCode());
					
					if (instCode.getInstCode().equals(KSPConstants.TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI)
							|| instCode.getInstCode().equals(KSPConstants.BRUT_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI)
							|| instCode.getInstCode().equals(KSPConstants.SARTLI_VIRMAN_BLOKAJINA_ALMA_TALIMATI)
							|| instCode.getInstCode().equals(KSPConstants.SARTLI_VIRMAN_ZINCIR_SOZLESME)
							|| instCode.getInstCode().equals(KSPConstants.AK_SAKLAMACI_HESABI_TAKAS_HAVUZUNA_BORCLU)
							|| instCode.getInstCode().equals(KSPConstants.BRUT_AK_SAKLAMACI_HESABI_TAKAS_HAVUZUNA_BORCLU)) {
						
						// -0.0006, -0.006, 0.0006, 0.006 => 0.00, -0.06 => -0.06, 0.06 => 0.06
						int instructionDecimal = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(InstructionConstants.INSTRUCTION_DECIMAL, "2").getKeyValue());
						transferAmount = balanceFromAmount.setScale(instructionDecimal, RoundingMode.DOWN);
					}
					else if (instCode.getInstCode().equals(KSPConstants.REPO_TAKAS_AMACLI_VIRMAN_BLOKAJ_COZME_TALIMATI)) 
						transferAmount = balanceFromAmount.setScale(0, RoundingMode.DOWN);
					else {
						if (ArrayUtils.contains(piecedInstCodes, instCode.getInstCode()) && (instruction.getAmount().divide(BigDecimal.valueOf(100), 6, RoundingMode.UNNECESSARY)).compareTo(balanceFromAmount) > 0) {
							updateInstStatToBB(instruction, "");
							return transaction;
						}
						else
							transferAmount = balanceFromAmount;
					}
					
					// Talimatın Remainder'ı bakiyeden büyük ve talimat Parçalı ise Bakiyenin yuvarlanmış hali 0'dan büyük değil ise talimatın durumu BB olarak güncellenir.
					if (transferAmount.compareTo(new BigDecimal("0")) <= 0) {
						updateInstStatToBB(instruction, "");
						return transaction;
					}
					
					parcali = true;
				}
				else
					transferAmount = remainder;

				if (transferAmount.compareTo(new BigDecimal(0)) == 0)
					throw new KSPException(ErrorConstants.B100_errorCode, "Error is occured: TransferAmount 0, INST_OID: " + instruction.getObjid());
				
				// check if amount is compatible with TransactionFactory
				if (!InstructionUtil.checkTransactionFactor(isinMicOid, transferAmount, false, instOid) && !instStat.equals(KSPConstants.BAKIYE_BEKLEYEN)) {
					updateInstStatToBB(instruction, "");
					return transaction;
				}

				// Gönderen Yatırımcının Hesap Bakiyesi Azaltılır.
				HibernateUtil.evict(balanceFrom);
				
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.MKK_INST_UPDATE_BALANCE_FOR_ENGINE);
				tempSp.put(PARAM_KEY_MKK_INST_OID, 				instruction.getObjid());
				tempSp.put(PARAM_KEY_MKK_INST_ACC_OID, 			balanceFrom.getAccountOid());
				tempSp.put(PARAM_KEY_MKK_INST_SUB_ACC_OID, 		balanceFrom.getSubAccountOid());
				tempSp.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, balanceFrom.getAddDefCodeOid());
				tempSp.put(PARAM_KEY_MKK_INST_ISINS_MIC_OID, 	balanceFrom.getIsinMicOid());
				tempSp.put(PARAM_KEY_MKK_INST_MBR_ID_OID, 		balanceFrom.getMbrIdOid());
				tempSp.put(PARAM_KEY_MKK_INST_CODE_OID, 		instCodeOid);
				tempSp.put(PARAM_KEY_MKK_INST_BALANCE,	 		transferAmount.toString());
				tempSp.put(PARAM_KEY_MKK_INST_TODAY, 			today);
				tempSp.put(PARAM_KEY_MKK_INST_DECREASE, 		"");
				
				SP balanceOutSP = ServiceExecuter.execute(tempSp);
				
				processWaitTime = processWaitTime + balanceOutSP.get(PARAM_KEY_PROCESS_WAIT_TIME).toLong();
				tryCount = tryCount + balanceOutSP.get(PARAM_KEY_TRY_COUNT).toInteger();
				
				// For multiple BalanceLog adding
				multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));

				// Alan yatırımcının bakiyesi bulunur
				if (StringUtils.isNotBlank(toAccountOid)) {

					tempSp.clear();
					tempSp.setServiceName(MksServiceEnum.MKK_INST_UPDATE_BALANCE_FOR_ENGINE);
					tempSp.put(PARAM_KEY_MKK_INST_OID, 				instruction.getObjid());
					tempSp.put(PARAM_KEY_MKK_INST_ACC_OID, 			toAccountOid);
					tempSp.put(PARAM_KEY_MKK_INST_SUB_ACC_OID, 		toSubOid);
					tempSp.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, secAddDefOid);
					tempSp.put(PARAM_KEY_MKK_INST_ISINS_MIC_OID, 	isinMicOid);
					tempSp.put(PARAM_KEY_MKK_INST_BALANCE, 			transferAmount.toString());
					tempSp.put(PARAM_KEY_MKK_INST_CODE_OID, 		instCodeOid);
					tempSp.put(PARAM_KEY_MKK_INST_TODAY, 			today);
					tempSp.put(PARAM_KEY_MKK_INST_INCREASE, 		"");
					
					String mbrIdOid = BalanceUtil.getAccount(toAccountOid).getAsString(PARAM_KEY_MEMBER_ID_OID);
					tempSp.put(PARAM_KEY_MKK_INST_MBR_ID_OID, mbrIdOid);
					
					balanceOutSP = ServiceExecuter.execute(tempSp);
					
					processWaitTime = processWaitTime + balanceOutSP.get(PARAM_KEY_PROCESS_WAIT_TIME).toLong();
					tryCount = tryCount + balanceOutSP.get(PARAM_KEY_TRY_COUNT).toInteger();
					
					// For multiple BalanceLog adding
					multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
				}

				// Hareket kaydı yaratılır.
				transaction = InstructionUtil.createTransaction(instruction, transferAmount, today, now);

				if (parcali) {
					if (remainder.subtract(transferAmount).compareTo(new BigDecimal(0)) == 0) {
						// İşlem parçalı ise ve Remaınder'ı 0 kalıyor ise talimatın durumu OK olarak güncellenir
						instruction.setInstStat(KSPConstants.GERCEKLESTI);
						instruction.setRemainder(remainder.subtract(transferAmount));
						instruction.setProcessWaitTime(String.valueOf(processWaitTime));
						instruction.setOpDate(new MKKDateTime().getDateTime());
						instruction.setTryCount(String.valueOf(tryCount));
						session.update(instruction);
						session.flush();
					}
					else {
						// İşlem parçalı ise ve Remaınder'ı 0 kalmıyor ise talimatın durumu BB olarak güncellenir
						if (!instStat.equals(KSPConstants.BAKIYE_BEKLEYEN)) {
							instruction.setInstStat(KSPConstants.BAKIYE_BEKLEYEN);
							instruction.setRemainder(remainder.subtract(transferAmount));
							session.update(instruction);
							session.flush();
						}
					}

					InstructionUtil.makeNotification(transaction, instCode, KSPConstants.HAYIR);

					// Alan hesap üzerinde BB olan talimatların durumu BH yapılır
					if (toAccountOid != null)
						updateInstruction(toAccountOid, toSubOid, isinMicOid, secAddDefOid);
					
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

					// Alan hesap üzerinde BB olan talimatların durumu BH yapılır
					if (toAccountOid != null)
						updateInstruction(toAccountOid, toSubOid, isinMicOid, secAddDefOid);

				}
			}
			else if (toAccountOid != null && !toAccountOid.equals("")) {
				// OR17.2 - gönderen hesap boş, Alıcı hesap var

				// bakiyesi yoksa yaratılır
				tempSp.clear();
				tempSp.setServiceName(MksServiceEnum.MKK_INST_UPDATE_BALANCE_FOR_ENGINE);
				tempSp.put(PARAM_KEY_MKK_INST_OID, 				instruction.getObjid());
				tempSp.put(PARAM_KEY_MKK_INST_ACC_OID, 			toAccountOid);
				tempSp.put(PARAM_KEY_MKK_INST_SUB_ACC_OID, 		toSubOid);
				tempSp.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE_OID, secAddDefOid);
				tempSp.put(PARAM_KEY_MKK_INST_ISINS_MIC_OID, 	isinMicOid);
				tempSp.put(PARAM_KEY_MKK_INST_BALANCE, 			instruction.getAmount().toString());
				tempSp.put(PARAM_KEY_MKK_INST_INCREASE, 		"");
				tempSp.put(PARAM_KEY_MKK_INST_TODAY, 			today);
				
				String mbrIdOid = BalanceUtil.getAccount(toAccountOid).getAsString(PARAM_KEY_MEMBER_ID_OID);
				tempSp.put(PARAM_KEY_MKK_INST_MBR_ID_OID, mbrIdOid);
				
				SP balanceOutSP = ServiceExecuter.execute(tempSp);
				
				processWaitTime = processWaitTime + balanceOutSP.get(PARAM_KEY_PROCESS_WAIT_TIME).toLong();
				tryCount = tryCount + balanceOutSP.get(PARAM_KEY_TRY_COUNT).toInteger();
				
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
				updateInstruction(toAccountOid, toSubOid, isinMicOid, secAddDefOid);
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
	
	/**
	 * CLEAR_INSTRUCTIONS_TURIB_PACKAGE_ID
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CLEAR_INSTRUCTIONS_TURIB_PACKAGE_ID)
	public SP clearInstructionsPackageId(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			List<String> objidList = new ArrayList<>();

			for (int i = 0; i < spin.getSize(PARAM_KEY_LIST); i++)
				objidList.add(spin.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_OBJID));
			
			Query<?> query = session.createNativeQuery("update instructions set process_package_oid = null where objid in (:objidList)");
			query.setParameterList(QUERY_PARAM_OBJID_LIST, objidList);
			
			int resultCount = query.executeUpdate();

			MkkLogger.log(MkkLevel.INFO, "CLEAR_INSTRUCTIONS_TURIB_PACKAGE_ID >> updated instructions count: " + resultCount);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * 
	 * @param resultPackageMap
	 * @param instCodesOidFromList
	 * @throws KSPException
	 */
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

	/**
	 * 
	 * @param subList
	 * @param instCodeOidList
	 * @param packageOid
	 * @throws KSPException
	 */
	private static void updatePackageOid(List<String> subList, List<String> instCodeOidList, String packageOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("update instructions set process_package_oid = :packageOid 									");
			
			if(!instCodeOidList.isEmpty())
				queryBuilder.append(", bypass_priority = CASE WHEN (inst_code_oid in (:instCodeList)) THEN 'Y' ELSE 'N' END ");
			
			queryBuilder.append(" where objid in (:objidList)																");

			Query<?> updateStmt = session.createNativeQuery(queryBuilder.toString());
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

	/**
	 * 
	 * @return
	 */
	private static List<String> getAllTuribExInstCodeList() {
		List<String> allExInstCodeList = new ArrayList<>();
		allExInstCodeList.addAll(CacheUtil.getGeneralParamValueAsList(InstructionConstants.GP_INSTRUCTION_TURIB_TRADE_INST_CODES));

		return allExInstCodeList;
	}
	
	/**
	 * 
	 * @param toAccountOid
	 * @param toSubOid
	 * @param isinMicOid
	 * @param secAddDefOid
	 * @return
	 * @throws KSPException
	 */
	private static int updateInstruction(String toAccountOid, String toSubOid, String isinMicOid, String secAddDefOid) throws KSPException {
		int updateResult = 0;
		try {			
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("   UPDATE INSTRUCTIONS                        ");
			queryBuilder.append("      SET INST_STAT=?,                        ");
			queryBuilder.append("          PROCESS_PACKAGE_OID = NULL          ");
			queryBuilder.append("    WHERE FROM_CSD_ACC_ID_OID=?               ");
			queryBuilder.append("      AND FROM_SUB_ACC_CODE_OID=?             ");
			queryBuilder.append("      AND ISIN_MIC_OID =?                     ");
			queryBuilder.append("      AND ADD_DEF_CODE_OID=?                  ");
			queryBuilder.append("      AND VL_END_DATE>=to_date(? ,'YYYYMMDD') ");
			queryBuilder.append("      AND VL_END_TIME >=?                     ");
			queryBuilder.append("      AND INST_STAT=?                         ");

			Query<?> query = session.createNativeQuery(queryBuilder.toString());

			query.setParameter(1, KSPConstants.BAKIYE_HAZIR);
			query.setParameter(2, toAccountOid);
			query.setParameter(3, toSubOid);
			query.setParameter(4, isinMicOid);
			query.setParameter(5, secAddDefOid);
			query.setParameter(6, new MKKDateTime(true).toDateString());
			query.setParameter(7, new MKKDateTime(false).toTimeString());
			query.setParameter(8, KSPConstants.BAKIYE_BEKLEYEN);
			
			updateResult = query.executeUpdate();
			MkkLogger.log(MkkLevel.INFO, "updateInstruction >> " + updateResult + " INSTRUCTIONS records updated");
		}
		catch (Exception e) {                                                             
			ExceptionHandler.throwException(e);                                           
		}
		
		return updateResult;
	}
	
	/**
	 * 
	 * @param instruction
	 * @throws KSPException
	 */
	private static void updateInstStatToBB(Instruction instruction, String instStat) throws KSPException  {
		try {			
			if (!instStat.equals(KSPConstants.BAKIYE_BEKLEYEN)) {
				Session session = HibernateUtil.getSession();

				instruction.setInstStat(KSPConstants.BAKIYE_BEKLEYEN);
				session.update(instruction);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);                                           
		}			
	}
	
}