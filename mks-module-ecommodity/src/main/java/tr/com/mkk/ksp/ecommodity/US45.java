package tr.com.mkk.ksp.ecommodity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECExchangeContract;
import tr.com.mkk.ksp.ecommodity.orm.ECStockExchange;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Ecommodity)
public class US45 implements USConstants, KSPConstants {

	@MksService(serviceName = MksServiceEnum.ELUS_US45_PROCESS)
	public SP process(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			String logPrefix = "US45_Process >>";
			String tbNameParam = spin.getAsStringNotFound(TB_NAME);
			String dateParam = spin.getAsStringNotFound(DATE);

			MkkLogger.log(MkkLevel.INFO, logPrefix + " TB_NAME [ " + tbNameParam + " ] DATE [ " + dateParam + " ]");

			List<ECStockExchange> stockExchangeList = new ArrayList<>();
			if (StringUtils.isNotBlank(tbNameParam))
				stockExchangeList.add(USUtil.getStockExchangeByTvsStockCode(tbNameParam));
			else
				stockExchangeList = USUtil.getStockExchangeList();
			
			spin.put(JOB_QUERY_SIZE, stockExchangeList.size());

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.ELUS_US45_REMOVE_CONTRACTS_CANCEL_INST);
			serviceSP.putAll(spin);
			serviceSP.put(DATE, dateParam);

			Set<String> errorTbNameList = new HashSet<>();
			Set<String> successTbNameList = new HashSet<>();
			String tbName;
			String innerLogPrefix;
			for (ECStockExchange stockExchange : stockExchangeList) {
				tbName = stockExchange.getTvsStockCode();
				innerLogPrefix = logPrefix + " [ " + tbName + " ]";
				try {
					if (Boolean.FALSE.equals(stockExchange.isInProcess())) {
						MkkLogger.log(MkkLevel.INFO, innerLogPrefix + " US42'ye konu olmadığından işlenmedi.");
						continue;
					}

					serviceSP.put(TB_NAME, tbName);
					serviceSP.put(RUN_DETAIL, tbName + " işlemleri");
					ServiceExecuter.executeBatchInQueueNewTx(serviceSP, JMSConstants.WEBLOGIC_JMS_ECOMMODITY_QUEUE);

					successTbNameList.add(tbName);
				}
				catch (Exception e) {
					errorTbNameList.add(tbName);
					MkkLogger.log(MkkLevel.WARN, innerLogPrefix + " islenirken hata oluştu ! : " + e.getMessage());
				}
			}

			if (!errorTbNameList.isEmpty())
				spOut.put(RUN_DESC, USUtil.getRunDescError(successTbNameList, errorTbNameList));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.ELUS_US45_REMOVE_CONTRACTS_CANCEL_INST)
	public SP removeContractListCancelInst(SP spin) throws KSPException {
		SP spOut = new SP();
		String commercialExchangeName = "";
		try {
			Session session = HibernateUtil.getSession();

			commercialExchangeName = spin.getAsString(TB_NAME);
			String orderSeqNo = spin.getAsStringNotFound(ORDER_SEQ_NO);
			String date = spin.getAsStringNotFound(DATE);
			String messageOid = spin.getAsString(MESSAGE_PARAM_MESSAGE_OID);

			String logPrefix = "US45_removeContractListCancelInst >> TBName [ " + commercialExchangeName + " ] OrderSeqNo [ " + orderSeqNo + " ] ";

			MkkLogger.log(MkkLevel.INFO, logPrefix + " basladı");

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select e from ECExchangeContract e where e.receivedDate = :date");
			queryBuilder.append("   and e.commercialExchangeName = :commercialExchangeName");

			if (StringUtils.isNotBlank(orderSeqNo))
				queryBuilder.append(" and e.orderSeqNo = :orderSeqNo");

			@SuppressWarnings("unchecked")
			Query<ECExchangeContract> query = session.createQuery(queryBuilder.toString());
			query.setParameter("date", StringUtils.isNotBlank(date) ? new MKKDateTime(date).getTime() : new MKKDateTime(true).getTime());

			if (StringUtils.isNotBlank(commercialExchangeName))
				query.setParameter("commercialExchangeName", commercialExchangeName);

			if (StringUtils.isNotBlank(orderSeqNo))
				query.setParameter("orderSeqNo", orderSeqNo);

			List<ECExchangeContract> list = query.list();

			SP instSP;
			String talimatId;
			BigDecimal amount;
			Instruction inst;
			ECExchangeContract exchangeContract;
			String subAccountTbbl = USUtil.getSubAccountFromCode(TICARET_BORSASI_BLOKAJ);
			String subAccountSerb = USUtil.getSubAccountFromCode(SERBEST);
			String tbblSerbInstCode = USUtil.findInstructionCode(ELUS_KIYMET_TBBL_SERB).getAsString(MKK_INST_CODE_OID);

			String cancelInstOid;
			int listSize = list.size();

			String localDateStr = new MKKDateTime(true).toDateString();
			String localTimeStr = new MKKDateTime(false).toTimeString();

			SP updateExcContractSP = new SP();
			BigDecimal priority = new BigDecimal(TALIMAT_ONCELIK_BES);

			for (int i = 0; i < list.size(); i++) {

				exchangeContract = list.get(i);

				if (StringUtils.isNotEmpty(exchangeContract.getInstOid())) {

					inst = session.get(Instruction.class, exchangeContract.getInstOid());

					if (StringUtils.equals(GERCEKLESTI, inst.getInstStat())) {
						talimatId = USUtil.getTalimatID();
						amount = inst.getAmount().subtract(inst.getRemainder());
						instSP = USUtil.createInstruction(
								talimatId,
								Integer.toString(i + 1),
								tbblSerbInstCode,
								localDateStr,
								inst.getAddDefCodeOid(),
						        ANLIK,
						        localTimeStr,
								amount,
								amount,
						        localDateStr,
						        INST_START_TIME,
						        localDateStr,
						        INST_END_TIME,
						        HAYIR,
						        priority,
								inst.getMemberByToMbrIdOid(),
								inst.getMemberByFromMbrIdOid(),
								inst.getAccountByToCsdAccIdOid(),
								inst.getAccountByFromCsdAccIdOid(),
								inst.getIsinsMicOid(),
								subAccountTbbl,
								subAccountSerb,
						        BigDecimal.ONE,
						        BigDecimal.valueOf(i).add(BigDecimal.ONE),
								messageOid);

						cancelInstOid = instSP.getAsString(MKK_INST_OID);

						// Vera kullaniliyorsa prosedur cagriliyor.
						if (CacheUtil.getGeneralParamValue(GENERAL_PARAM_US_DEPO_LOOK_VERA_OR_MKS, "0").equals("0"))
							runElusTBBLIInstructionProcedure(date, inst.getObjid(), instSP.getAsString(MKK_INST_OID));

						// Update ElusIsinBalanceEntry >> newInstOid
						updateEntryRecord(inst.getObjid(), instSP.getAsString(MKK_INST_OID));
					}
					else {
						updateInstructionAndInstructionLog(exchangeContract.getInstOid(), messageOid, TUMU_IPTAL);
						cancelInstOid = "";
					}

					updateExcContractSP.put(CANCEL_INST_OID, cancelInstOid);
				}

				// Delete contract
				updateExcContractSP.put(OBJID, exchangeContract.getObjid());
				updateExcContractSP.put(RECORD_STATUS, STATUS_DELETED);
				updateExcContractSP.setServiceName(MksServiceEnum.US45_UPDATE_EXCHANGE_CONTRACT);
				ServiceExecuter.execute(updateExcContractSP);
			}

			// Delete depository records for US44
			int depoRecordCount = removeContractDepositories(commercialExchangeName, orderSeqNo, date);

			String logStr = "Silinen kontrakt sayısı : " + listSize + " depo sayısı : " + depoRecordCount;
			MkkLogger.log(MkkLevel.INFO, logPrefix + " tamamlandı. " + logStr);

			// For PI10
			spOut.put(RUN_DETAIL, commercialExchangeName + " için tamamlandı. " + logStr);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.US45_UPDATE_EXCHANGE_CONTRACT)
	public SP updateECExchangeContractService(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder query = new StringBuilder();
			query.append(" update ECExchangeContract ece set ece.recordStatus= :recordStatus ");
			boolean result = spIn.existsKey(CANCEL_INST_OID);
			if (result) {
				query.append(" , ece.cancelInstOid= :cancelInstOid ");
			}
			query.append(" where ece.objid = :objid ");
			Query<?> qeury = session.createQuery(query.toString());

			if (result) {
				qeury.setParameter(CANCEL_INST_OID_PARAM_QUERY, spIn.getAsStringNotFound(CANCEL_INST_OID));
			}
			qeury.setParameter(USConstants.RECORD_STATUS_PARAM_QUERY, spIn.getAsStringNotFound(RECORD_STATUS));
			qeury.setParameter(USConstants.OBJID_PARAM_QUERY, spIn.getAsStringNotFound(OBJID));
			qeury.executeUpdate();
		}
		catch (DaoException e) {
			ExceptionHandler.throwException(e);
		}
		return spIn;
	}

	@MksService(serviceName = MksServiceEnum.US45_INSERT_INSTRUCTION_LOG)
	public SP insertInstructionLogSerivce(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Instruction inst = session.get(Instruction.class, spIn.getAsStringNotFound(INST_OID));
			inst.setInstStatWithLog(spIn.getAsStringNotFound(MESSAGE_PARAM_MESSAGE_OID), spIn.getAsStringNotFound(INS_STAT));
			session.update(inst);
			session.flush();
		}
		catch (DaoException e) {
			ExceptionHandler.throwException(e);
		}
		return spIn;
	}

	private int removeContractDepositories(String commercialExchangeName, String orderSeqNo, String date) throws KSPException {
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("update ECExchangeContractsDepository depo");
			queryBuilder.append("   set depo.recordStatus = :recordStatus");
			queryBuilder.append(" where depo.fileDate = :date");
			queryBuilder.append("   and depo.commercialExchangeName = :commercialExchangeName");

			if (StringUtils.isNotBlank(orderSeqNo))
				queryBuilder.append(" and depo.tbOrderSeqNo = :orderSeqNo");

			Session session = HibernateUtil.getSession();

			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter("date", StringUtils.isNotBlank(date) ? new MKKDateTime(date).getTime() : new MKKDateTime(true).getTime());
			query.setParameter("commercialExchangeName", commercialExchangeName);
			query.setParameter("recordStatus", STATUS_DELETED);

			if (StringUtils.isNotBlank(orderSeqNo))
				query.setParameter("orderSeqNo", orderSeqNo);

			return query.executeUpdate();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return 0;
	}

	private static void runElusTBBLIInstructionProcedure(String date, String tbblkInsOid, String tbbliInsOid) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.put(DATE, date);
		serviceSP.put(TBBLK_INST_OID, tbblkInsOid);
		serviceSP.put(TBBLI_INST_OID, tbbliInsOid);
		serviceSP.setServiceName(MksServiceEnum.ELUS_RUN_TBBLK_TBBLI_PROCEDURE);

		ServiceExecuter.execute(serviceSP);
	}

	private static void updateEntryRecord(String instOid, String newInstOid) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.setServiceName(MksServiceEnum.INSTRUCTION_UPDATE_ENTRY_WH_NEW_INST_OID);
		serviceSP.put(INST_OID, instOid);
		serviceSP.put(NEW_INST_OID, newInstOid);
		ServiceExecuter.execute(serviceSP);
	}

	private static void updateInstructionAndInstructionLog(String instOid, String messageOid, String insStat) throws KSPException {
		SP serviceSP = new SP();
		try {
			serviceSP.put(INST_OID, instOid);
			serviceSP.put(MESSAGE_PARAM_MESSAGE_OID, messageOid);
			serviceSP.put(INS_STAT, insStat);
			serviceSP.setServiceName(MksServiceEnum.US45_INSERT_INSTRUCTION_LOG);
			ServiceExecuter.execute(serviceSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}