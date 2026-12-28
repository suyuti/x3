package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DATE;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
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
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Ecommodity)
public class US145 implements KSPConstants, USConstants {
	// Service parameters
	private static final String PROCESS_PACKAGE_OID = "PROCESS_PACKAGE_OID";
	private static final String TBBL_SUB_ACC_OID = "TBBL_SUB_ACC_OID";
	private static final String TO_SUB_ACC_OID = "TO_SUB_ACC_OID";
	private static final String TBBLI_INST_CODE_OID = "TBBLI_INST_CODE_OID";
	private static final String MKK_INST_CODE_OID = "MKK_INST_CODE_OID";
	private static final String MKK_INST_OID = "MKK_INST_OID";
	private static final String TBBLK_INST_OID = "TBBLK_INST_OID";
	private static final String TBBLI_INST_OID = "TBBLI_INST_OID";

	String localDateStr = new MKKDateTime(true).toDateString();
	String localTimeStr = new MKKDateTime(false).toTimeString();
	String localTimeOfStr1 = new MKKDateTime(0, 0, 0, 0).toTimeString();
	String localTimeOfStr2 = new MKKDateTime(23, 59, 0, 0).toTimeString();

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.US145_ELUS_CLEAR_PROCESS)
	public SP clearProcesses(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String date = spin.getAsStringNotFound(DATE);
			String orderSeqNo = spin.getAsStringNotFound(ORDER_SEQ_NO);

			String logPrefix = "clearProcesses >> Date [ " + date + " ], OrderSeqNo [ " + (StringUtils.isNotBlank(orderSeqNo) ? orderSeqNo : "Tümü") + " ] ";

			MkkLogger.log(MkkLevel.INFO, logPrefix + " basladı");

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select e.objid from ECExchangeContract e");
			queryBuilder.append(" where e.receivedDate = :date");
			queryBuilder.append("   and e.commercialExchangeName = :commercialExchangeName");

			if (StringUtils.isNotBlank(orderSeqNo))
				queryBuilder.append(" and e.orderSeqNo = :orderSeqNo");

			Query<String> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_DATE, StringUtils.isNotBlank(date) ? new MKKDateTime(date).getTime() : new MKKDateTime(true).getTime());
			query.setParameter(COMMERIAL_EXCHANGE_NAME, TUBAS_TB_NAME);

			if (StringUtils.isNotBlank(orderSeqNo))
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_ORDER_SEQ_NO, orderSeqNo);


			List<String> contractList = query.list();
			spin.put(JOB_QUERY_SIZE, contractList.size());

			SP optionalSP = new SP(spin);
			optionalSP.put(TBBL_SUB_ACC_OID, USUtil.getSubAccountFromCode(TICARET_BORSASI_BLOKAJ));
			optionalSP.put(TO_SUB_ACC_OID, USUtil.getSubAccountFromCode(CacheUtil.getGeneralParamValue(GENERAL_PARAM_ELUS_BLOCKAGE_SUB_ACC_CODE, TURIB_BLOKAJ)));
			optionalSP.put(TBBLI_INST_CODE_OID, USUtil.findInstructionCode(ELUS_KIYMET_TBBL_SERB).getAsString(MKK_INST_CODE_OID));

			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamValue(GENERAL_PARAM_US145_PACKAGE_SIZE, "100"));

			if (!contractList.isEmpty()) {
				PackageUtil.doPackaging(contractList,
				        packageSize,
				        optionalSP,
				        spin.getAsString(MESSAGE_PARAM_MSG_FUNCTION_OID),
				        JMSConstants.WEBLOGIC_JMS_ECOMMODITY_QUEUE,
				        MksServiceEnum.US145_ELUS_PROCESS_PACKAGE,
				        true);
			}

			spOut.put(RUN_DETAIL, "İşlem başarıyla tamamlanmıştır. Temizlenecek kayıt sayısı :" + contractList.size());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.US145_ELUS_PROCESS_PACKAGE)
	public SP processPackage(SP spIn) throws KSPException {
		SP spout = new SP();
		try {
			
			String packageOid = spIn.getAsString(PROCESS_PACKAGE_OID);
			String logPrefix = "processPackage >> PackageId[ " + packageOid + " ] >> ";
			List<String> packageListSP = (List<String>) PackageUtil.getPackageContent(packageOid);
			SP executeSP = new SP();
			int successCount = 0;
			for (String contractOid : packageListSP) {
				executeSP.clear();
				executeSP.setServiceName(MksServiceEnum.US145_ELUS_REMOVE_CONTRACTS_CANCEL_INST);
				try {
					executeSP.put(KSPParameterConstants.PARAM_KEY_CONTRACT_OID, contractOid);
					executeSP.putAll(spIn);
					ServiceExecuter.executeInNewTx(executeSP);
					successCount++;
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + " contractOid[ " + contractOid + " ] hata alindi. Hata: " + e.getMessage());
				}
			}

			spout.put(RUN_DETAIL, "Başarı oranı : " + successCount + " / " + packageListSP.size());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	@MksService(serviceName = MksServiceEnum.US145_ELUS_REMOVE_CONTRACTS_CANCEL_INST)
	public SP removeContractListCancelInst(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String cancelInstOid;
			String contractOid = spin.getAsString(KSPParameterConstants.PARAM_KEY_CONTRACT_OID);

			String tbblSubAccOid = spin.existsAndNotBlank(TBBL_SUB_ACC_OID) ? spin.getAsString(TBBL_SUB_ACC_OID) : USUtil.getSubAccountFromCode(TICARET_BORSASI_BLOKAJ);
			String toSubAccOid = spin.existsAndNotBlank(TO_SUB_ACC_OID) ? spin.getAsString(TO_SUB_ACC_OID) : USUtil.getSubAccountFromCode(SERBEST);
			String tbbliInstCodeOid = spin.existsAndNotBlank(TBBLI_INST_CODE_OID) ? spin.getAsString(TBBLI_INST_CODE_OID)
			        : USUtil.findInstructionCode(ELUS_KIYMET_TBBL_SERB).getAsString(MKK_INST_CODE_OID);

			String messageOid = spin.getAsString(MESSAGE_PARAM_MESSAGE_OID);

			ECExchangeContract exchangeContract = session.get(ECExchangeContract.class, contractOid);
			if (StringUtils.isNotEmpty(exchangeContract.getInstOid())) {

				Instruction inst = session.get(Instruction.class, exchangeContract.getInstOid());

				if (StringUtils.equals(GERCEKLESTI, inst.getInstStat())) {
					String talimatId = USUtil.getTalimatID();
					BigDecimal amount = inst.getAmount().subtract(inst.getRemainder());
					BigDecimal talimatOncelikBes = new BigDecimal(TALIMAT_ONCELIK_BES);

					SP instSP = USUtil.createInstruction(
					        talimatId,
					        "1",
					        tbbliInstCodeOid,
					        localDateStr,
					        inst.getAddDefCodeOid(),
					        ANLIK,
					        localTimeStr,
					        amount,
					        amount,
					        localDateStr,
					        localTimeOfStr1,
					        localDateStr,
					        localTimeOfStr2,
					        HAYIR,
					        talimatOncelikBes,
					        inst.getMemberByToMbrIdOid(),
					        inst.getMemberByFromMbrIdOid(),
					        inst.getAccountByToCsdAccIdOid(),
					        inst.getAccountByFromCsdAccIdOid(),
					        inst.getIsinsMicOid(),
					        tbblSubAccOid,
							toSubAccOid,
					        BigDecimal.ONE,
					        BigDecimal.ONE,
					        messageOid);

					cancelInstOid = instSP.getAsString(MKK_INST_OID);

					runElusTBBLIInstructionProcedure(exchangeContract.getReceivedDate(), inst.getObjid(), instSP.getAsString(MKK_INST_OID));

					// Update ElusIsinBalanceEntry >> newInstOid
					updateEntryRecord(inst.getObjid(), instSP.getAsString(MKK_INST_OID));
				}
				else {
					inst.setInstStatWithLog(messageOid, TUMU_IPTAL);
					session.update(inst);
					cancelInstOid = "";
				}

				exchangeContract.setCancelInstOid(cancelInstOid);
			}

			// Delete contract
			exchangeContract.setRecordStatus(STATUS_DELETED);
			session.update(exchangeContract);

			// Delete depository records for US144
			removeContractDepositories(exchangeContract.getCommercialExchangeName(), exchangeContract.getOrderSeqNo(), exchangeContract.getReceivedDate());

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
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
			query.setParameter(QUERY_PARAM_DATE , StringUtils.isNotBlank(date) ? new MKKDateTime(date).getTime() : new MKKDateTime(true).getTime());
			query.setParameter(COMMERIAL_EXCHANGE_NAME, commercialExchangeName);
			query.setParameter(RECORD_STATUS_PARAM_QUERY, STATUS_DELETED);

			if (StringUtils.isNotBlank(orderSeqNo))
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_ORDER_SEQ_NO, orderSeqNo);

			return query.executeUpdate();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return 0;
	}

	private static void runElusTBBLIInstructionProcedure(String date, String tbblkInsOid, String tbbliInsOid) throws KSPException {
		SP serviceSP = new SP();
		serviceSP.put(PARAM_KEY_DATE, date);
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
}