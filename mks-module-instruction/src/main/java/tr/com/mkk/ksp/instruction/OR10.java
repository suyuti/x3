package tr.com.mkk.ksp.instruction;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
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
public class OR10 implements KSPConstants, ErrorConstants {

	/**
	 * Talimat Oluşturma İşlemidir.
	 * 
	 * @param inSP
	 * @return SP
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_CREATE_INSTRUCTION)
	public SP createInstruction(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();
		Transaction transaction = null;
		try {
			session = HibernateUtil.getSession();
			String nowDate = new MKKDateTime(true).toDateString();
			String nowTime = new MKKDateTime(false).toTimeString();

			String instId = inSp.getAsString("MKK_INST_ID");
			String instSeqNo = inSp.getAsString("MKK_INST_SEQ_NO");
			String instCodeOid = inSp.getAsString("MKK_INST_CODE_OID");
			String instDate = inSp.getAsString("MKK_INST_DATE");
			String addDefCodeOid = inSp.getAsString("MKK_INST_ADD_DEF_CODE_OID");
			String instStatus = inSp.getAsString("MKK_INST_STATUS");
			String instTime = inSp.getAsString("MKK_INST_TIME");
			BigDecimal amount = inSp.get("MKK_INST_AMOUNT").toBigDecimal();
			BigDecimal remainder = inSp.get("MKK_INST_REMAINDER").toBigDecimal();
			String startDate = inSp.getAsString("MKK_INST_START_DATE");
			String startTime = inSp.getAsString("MKK_INST_START_TIME");
			String endDate = inSp.getAsString("MKK_INST_END_DATE");
			String endTime = inSp.getAsString("MKK_INST_END_TIME");
			String pieced = inSp.getAsString("MKK_INST_PIECED");
			BigDecimal priority = inSp.get("MKK_INST_PRIORITY").toBigDecimal();
			String fromMemberOid = inSp.getAsString("MKK_INST_FROM_MEMBER_OID");
			String toMemberOid = inSp.getAsString("MKK_INST_TO_MEMBER_OID");
			String fromAccountOid = inSp.getAsString("MKK_INST_FROM_ACC_OID");
			String toAccountOid = inSp.getAsString("MKK_INST_TO_ACC_OID");
			String isinMicOid = inSp.getAsString("MKK_INST_ISINMIC_OID");
			String fromSubAccOid = inSp.getAsString("MKK_INST_FROM_SUB_OID");
			String toSubAccOid = inSp.getAsString("MKK_INST_TO_SUB_OID");
			BigDecimal csdPriority = inSp.get("MKK_INST_CSD_PRIORITY").toBigDecimal();
			BigDecimal msgSeqNo = new BigDecimal("0");
			String msgIdOid = inSp.getAsString("MKK_INST_MSG_ID_OID");
			String priorityBypass = inSp.existsAndNotBlank("PRIORITY_BYPASS") ? inSp.getAsString("PRIORITY_BYPASS") : HAYIR;
			boolean dontAddElusBalanceLog = inSp.existsAndNotBlank("MKK_INST_DONT_ADD_ELUS_BALANCE_LOG") ? inSp.get("MKK_INST_DONT_ADD_ELUS_BALANCE_LOG").toBoolean() : false;

			// OR10.1.a
			if (amount.compareTo(new BigDecimal(0)) <= 0) {
				throw new KSPException(E905_errorCode, "Virmanlanacak Adet Sıfırdan Büyük Olmalıdır");
			}

			// OR10.1.b
			else if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(startDate), new MKKDateTime(nowDate)) || MKKDateTimeUtil.isBeforeDate(new MKKDateTime(endDate), new MKKDateTime(nowDate))) {
				throw new KSPException(E906_errorCode, "Talimat Tarihi Güncel Değildir");
			}

			// OR10.1.c
			else if (MKKDateTimeUtil.isEqualsDate(new MKKDateTime(startDate), new MKKDateTime(endDate)) && MKKDateTimeUtil.isBeforeTime(new MKKDateTime(endTime), new MKKDateTime(startTime))) {
				throw new KSPException(E912_errorCode,
						"Talimat Başlangıç Tarihi=Talimat Bitiş Tarihi ise;Talimat Bitiş Saati >=Talimat Başlangıç Saati  olmalıdır.");
			}

			// OR10.1.d-e
			else if (fromAccountOid.equals("") && toAccountOid.equals("")) {
				throw new KSPException(E907_errorCode, "Gönderen ve Alan Hesap Aynı Anda Boş Olamaz!.");
			}

			else if (inSp.existsKey("MKK_INST_MSG_SEQ_NO")) {
				msgSeqNo = inSp.get("MKK_INST_MSG_SEQ_NO").toBigDecimal();
			}

			// check if amount is compatible with TransactionFactory
			InstructionUtil.checkTransactionFactor(isinMicOid, amount);

			// OR10.2.
			Instruction instruction = new Instruction();
			instruction.setMsgSeqNo(msgSeqNo);
			instruction.setInstId(Long.parseLong(instId));
			instruction.setInstSeqNo(Long.parseLong(instSeqNo));
			instruction.setInstCodeOid(instCodeOid);
			instruction.setInstDate(instDate);
			instruction.setAddDefCodeOid(addDefCodeOid);
			instruction.setInstStat(instStatus);
			instruction.setInstTime(instTime);
			instruction.setAmount(amount);
			instruction.setRemainder(remainder);
			instruction.setVlStartDate(startDate);
			instruction.setVlStartTime(startTime);
			instruction.setVlEndDate(endDate);
			instruction.setVlEndTime(endTime);
			instruction.setPieced(pieced);
			instruction.setPriority(priority);
			instruction.setMemberByFromMbrIdOid(fromMemberOid);
			instruction.setMemberByToMbrIdOid(toMemberOid);
			instruction.setAccountByFromCsdAccIdOid(fromAccountOid);
			instruction.setAccountByToCsdAccIdOid(toAccountOid);
			instruction.setIsinsMicOid(isinMicOid);
			instruction.setSubAccountByFromSubAccCodeOid(fromSubAccOid);
			instruction.setSubAccountByToSubAccCodeOid(toSubAccOid);
			instruction.setCsdPriority(csdPriority);
			instruction.setMsgIdOid(msgIdOid);
			instruction.setBypassPriority(priorityBypass);
			instruction.setRecordStatus(STATUS_ACTIVE);

			session.save(instruction);

			InstructionUtil.createInstructionLog(instruction.getObjid(), msgIdOid, null, instruction.getInstStat());

			// OR10.3.
			if (instStatus.equals(ANLIK) || instStatus.equals(ILK_GIRIS) || instStatus.equals(ANLIK_BAKIYE_KADAR)) {
				if (!remainder.equals(amount)) {
					throw new KSPException(E911_errorCode, "Kalan Adet Talimat Adetine Eşit Olmalıdır");
				}
				if (startDate.equals(nowDate) && endDate.equals(nowDate)) {
					if (instStatus.equals(ANLIK) || instStatus.equals(ANLIK_BAKIYE_KADAR)
							|| (instStatus.equals(ILK_GIRIS) && nowTime.compareTo(startTime) >= 0 && nowTime.compareTo(endTime) <= 0)) {
						transaction = executeInstruction(instruction, dontAddElusBalanceLog);
					}
					else {
						instruction.setInstStatWithLog(msgIdOid, BEKLEYEN);
						instruction.setProcessPackageOid(null);
						session.update(instruction);
					}
				}
				else if (startDate.compareTo(nowDate) == 0 && endDate.compareTo(nowDate) > 0) {
					// Eğer bitiş tarihi ileri bir tarih ise
					if (nowTime.compareTo(startTime) >= 0) {
						transaction = executeInstruction(instruction, dontAddElusBalanceLog);
					}
					else {
						if (instStatus.equals(ANLIK) || instStatus.equals(ANLIK_BAKIYE_KADAR)) {
							throw new KSPException(B043_errorCode, "Anlık Talimat Oluşturulamadı ve Gerçekleşmedi");
						}
						else {
							instruction.setInstStatWithLog(msgIdOid, BEKLEYEN);
							instruction.setProcessPackageOid(null);
							session.update(instruction);
						}
					}
				}
				else {
					instruction.setInstStatWithLog(msgIdOid, BEKLEYEN);
					instruction.setProcessPackageOid(null);
					session.update(instruction);
				}
			}			

			outSp.put("MKK_INST_OID", instruction.getObjid());
			outSp.put("MKK_INST_ID", Long.toString(instruction.getInstId()));
			outSp.put("MKK_INST_DATE", instruction.getInstDate());

			session.flush();			
			
			if(instStatus.equals(GERCEKLESTI))
				createTransaction(instruction.getObjid(), amount);
			
			HibernateUtil.evict(instruction);


			SP invNotif = new SP();
			InstructionUtil.putAllParams(invNotif, instruction, transaction, true);
			invNotif.putAll(inSp);
			invNotif.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_INV_NOTIFICATION);
			ServiceExecuter.execute(invNotif);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return outSp;
	}
	
	
	public static String createTransaction(String instOid, BigDecimal amount) throws KSPException {
		SP transSp = new SP();
		transSp.setServiceName(MksServiceEnum.MKK_INST_CREATE_TRANSACTION);
		transSp.put("AMOUNT", amount);
		transSp.put("INST_OID", instOid);

		return ServiceExecuter.execute(transSp).getAsString("MKK_TRANS_OID");
	}

	/**
	 * Zamanı Gelmiş Olan Talimatları Gerçekleştirir.
	 * 
	 * @author gerdogdu, msurav
	 * @param instOid
	 * @return Instruction
	 * @exception Exception
	 */
	public Transaction executeInstruction(Instruction instruction, boolean dontAddElusBalanceLog) throws KSPException {

		Session session = null;
		SP tempSp = new SP();
		InstructionCode instCode = null;
		Query<Balance> query = null;
		long processWaitTime = 0L;
		int tryCount = 0;
		Transaction transaction = null;
		try {

			session = HibernateUtil.getSession();

			boolean setAS20Timeout = false;
			int as20TimeoutValue = 0;

			// Instruction Information
			BigDecimal orgAmount = instruction.getAmount();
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

			instCode = CacheHelper.getCacheByOid(instCodeOid, InstructionCode.class);

			if (StringUtils.equals(instCode.getInstCode(), OPSIYON_TAKAS_ALACAK_DAGITIMI)
					|| StringUtils.equals(instCode.getInstCode(), TAKAS_ALACAK_DAGITIMI)
					|| StringUtils.equals(instCode.getInstCode(), BRUT_TAKAS_ALACAK_DAGITIMI)) {
				setAS20Timeout = true;
				String keyCode = "UPDATE_BALANCE_LOCK_AS20_" + instCode.getInstCode() + "_TIMEOUT";
				as20TimeoutValue = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(keyCode, "0").getKeyValue());
			}

			String[] piecedInstCodes = CacheUtil.getGeneralParamByKeyCode("INSTRUCTION_ENGINE_PIECED_INST_CODES", "").getKeyValue().split(",");

			// Hesap Üzerinde Bakiye Bekleyen Talimat Var mı Kontrol Et
			if (instStat.equals(KSPConstants.ILK_GIRIS) || instStat.equals(KSPConstants.BEKLEYEN)) {
				if (BalanceUtil.higherPriorityInstExist(fromAccountOid, fromSubOid, isinMicOid, secAddDefOid, String.valueOf(instruction.getInstId()), String.valueOf(priortiy), false)) {
					if (instruction.getInstStat().equals(KSPConstants.ILK_GIRIS))
						instruction.setInstStatWithLog(instruction.getMsgIdOid(), KSPConstants.BAKIYE_HAZIR);
					else
						instruction.setInstStatWithLog(instruction.getMsgIdOid(), KSPConstants.BAKIYE_BEKLEYEN);

					session.update(instruction);
					session.flush();
					return transaction;
				}
			}
			String today = new MKKDateTime(true).toDateString();
			String now = new MKKDateTime(false).toTimeString();
			
			SP multipleBalanceLogSP = new SP();

			if (fromAccountOid != null && !fromAccountOid.equals("")) {
				boolean parcali = false;
				BigDecimal transferAmount = new BigDecimal(0);
				

				// Bakiye Durumuna Bakılır
				query = session.createQuery(
						"from Balance balance " +
								"where balance.isLast = 'E' and " +
								"balance.addDefCodeOid =:addDefCodeOid and " +
								"balance.accountOid =:accountOid and " +
								"balance.subAccountOid =:subAccountOid and " +
								"balance.isinMicOid =:isinsMicOid");

				query.setParameter("addDefCodeOid", secAddDefOid);
				query.setParameter("accountOid", fromAccountOid);
				query.setParameter("subAccountOid", fromSubOid);
				query.setParameter("isinsMicOid", isinMicOid);

				List<Balance> list = query.list();
				
				MkkLogger.log(MkkLevel.INFO, "OR10 - B001 >> secAddDefOid: " + secAddDefOid + ", fromAccountOid: " + fromAccountOid + ", fromSubOid: " + fromSubOid + ", isinMicOid: " + isinMicOid + ", count: " + list.size());

				Balance balanceFrom = null;
				if (!list.isEmpty()) {
					balanceFrom = (Balance) list.get(0);
					if (balanceFrom.getBalance().compareTo(new BigDecimal(0)) == 0) {
						if (instStat.equals(KSPConstants.ANLIK) || instStat.equals(KSPConstants.ANLIK_BAKIYE_KADAR))
							throw new KSPException(ErrorConstants.B001_errorCode, "Bakiye yetersiz.");
						else if (!instStat.equals(KSPConstants.BAKIYE_BEKLEYEN)) {
							instruction.setInstStatWithLog(instruction.getMsgIdOid(), KSPConstants.BAKIYE_BEKLEYEN);
							session.update(instruction);
							session.flush();
						}
						return transaction;
					}
				}
				else {
					if (instStat.equals(KSPConstants.ANLIK) || instStat.equals(KSPConstants.ANLIK_BAKIYE_KADAR)) {
						throw new KSPException(ErrorConstants.B001_errorCode, "Bakiye yetersiz.");
					}
					else if (!instStat.equals(KSPConstants.BAKIYE_BEKLEYEN)) {
						instruction.setInstStatWithLog(instruction.getMsgIdOid(), KSPConstants.BAKIYE_BEKLEYEN);
						session.update(instruction);
						session.flush();
					}
					return transaction;
				} // end of else

				// Transfer Amount Related Checks
				BigDecimal balanceFromAmount = balanceFrom.getBalance();
				
				if(instStat.equals(KSPConstants.ANLIK_BAKIYE_KADAR)){
					if(balanceFromAmount.compareTo(remainder) >= 0) {
						transferAmount = remainder;
					}
					else
						transferAmount = balanceFromAmount;
					
					
					instruction.setAmount(transferAmount);
					session.update(instruction);
					session.flush();
					
				}
				else {
					if (remainder.compareTo(balanceFromAmount) == 1 && pieced.equals("N")) {
						if (instStat.equals(KSPConstants.ANLIK)) {
							throw new KSPException(ErrorConstants.B001_errorCode, "Bakiye Yetersiz.");
						}
						else {
							if (!instStat.equals(KSPConstants.BAKIYE_BEKLEYEN)) {
								instruction.setInstStatWithLog(instruction.getMsgIdOid(), KSPConstants.BAKIYE_BEKLEYEN);
								session.update(instruction);
								session.flush();
							}
						}
						return transaction;
					}
					else if (remainder.compareTo(balanceFromAmount) == 1 && pieced.equals("Y")) {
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
								instruction.setInstStatWithLog(instruction.getMsgIdOid(), KSPConstants.BAKIYE_BEKLEYEN);
								session.update(instruction);
								session.flush();
								return transaction;
							}
							else
								transferAmount = balanceFromAmount;
						}
	
						if (transferAmount.compareTo(new BigDecimal("0")) != 1) {
							instruction.setInstStatWithLog(instruction.getMsgIdOid(), KSPConstants.BAKIYE_BEKLEYEN);
							session.update(instruction);
							session.flush();
							return transaction;
						}
	
						parcali = true;
					}
					else {
						transferAmount = remainder;
					}
				}

				MkkLogger.log(MkkLevel.INFO, "OR10_INSTRUCTION_1: " + instruction.getObjid() + "  REMAINDER: " + remainder + "  TRANSFER_AMOUNT: " + transferAmount + "  ORG_AMOUNT: " + orgAmount);

				// Gönderen Yatırımcının Hesap Bakiyesi Azaltılır.
				tempSp = new SP();
				HibernateUtil.evict(balanceFrom);
				tempSp.setServiceName(MksServiceEnum.MKK_INST_UPDATE_BALANCE);
				if (setAS20Timeout)
					tempSp.put("SET_AS20_TIMEOUT", as20TimeoutValue);

				tempSp.put("MKK_INST_OID", instruction.getObjid());
				tempSp.put("MKK_INST_CODE_OID", instCodeOid);
				tempSp.put("MKK_INST_ACC_OID", balanceFrom.getAccountOid());
				tempSp.put("MKK_INST_SUB_ACC_OID", balanceFrom.getSubAccountOid());
				tempSp.put("MKK_INST_ADD_DEF_CODE_OID", balanceFrom.getAddDefCodeOid());
				tempSp.put("MKK_INST_ISINS_MIC_OID", balanceFrom.getIsinMicOid());
				tempSp.put("MKK_INST_MBR_ID_OID", balanceFrom.getMbrIdOid());
				tempSp.put("MKK_INST_BALANCE", transferAmount.toString());
				tempSp.put("MKK_INST_DECREASE", "");
				tempSp.put("MKK_INST_TODAY", today);
				tempSp.put("MKK_INST_DONT_ADD_ELUS_BALANCE_LOG", dontAddElusBalanceLog);

				try {
					SP balanceOutSP = ServiceExecuter.execute(tempSp);
					processWaitTime = processWaitTime + balanceOutSP.get("PROCESS_WAIT_TIME").toLong();
					tryCount = tryCount + balanceOutSP.get("TRY_COUNT").toInteger();
					
					// For multiple BalanceLog adding
					multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
				}
				catch (KSPException e) {
					// "GI" olarak gelen talimatlar bakiye yetersiz olduğunda BH
					// yapılarak tekrar denenir..
					if (e.getCode().equals(ErrorConstants.B065_errorCode) && instruction.getInstStat().equals(KSPConstants.ILK_GIRIS)) {
						instruction.setInstStatWithLog(instruction.getMsgIdOid(), KSPConstants.BAKIYE_HAZIR);
						instruction.setProcessPackageOid(null);
						session.update(instruction);
						session.flush();
						return transaction;
					}
					else {
						throw e;
					}
				}

				if (toAccountOid != null && !toAccountOid.equals("")) {

					MkkLogger.log(MkkLevel.INFO, "OR10_INSTRUCTION_2 >> accountOid: " + toAccountOid + ", subAccOid: " + toSubOid + ", addDefCodeOid: "
							+ secAddDefOid + ", isinsMicOid: " + isinMicOid + " TRANSFER_AMOUNT: " + transferAmount  + " ORG_AMOUNT: " + orgAmount);

					tempSp = new SP();
					tempSp.setServiceName(MksServiceEnum.MKK_INST_UPDATE_BALANCE);
					if (setAS20Timeout)
						tempSp.put("SET_AS20_TIMEOUT", as20TimeoutValue);

					tempSp.put("MKK_INST_OID", instruction.getObjid());
					tempSp.put("MKK_INST_ACC_OID", toAccountOid);
					tempSp.put("MKK_INST_SUB_ACC_OID", toSubOid);
					tempSp.put("MKK_INST_CODE_OID", instCodeOid);
					tempSp.put("MKK_INST_ADD_DEF_CODE_OID", secAddDefOid);
					tempSp.put("MKK_INST_ISINS_MIC_OID", isinMicOid);
					tempSp.put("MKK_INST_BALANCE", transferAmount.toString());
					tempSp.put("MKK_INST_TODAY", today);
					tempSp.put("MKK_INST_INCREASE", "");
					String mbrIdOid = BalanceUtil.getAccount(toAccountOid).getAsString("MEMBER_ID_OID");
					tempSp.put("MKK_INST_MBR_ID_OID", mbrIdOid);
					tempSp.put("MKK_INST_DONT_ADD_ELUS_BALANCE_LOG", dontAddElusBalanceLog);
					
					SP balanceOutSP = ServiceExecuter.execute(tempSp);
					processWaitTime = processWaitTime + balanceOutSP.get("PROCESS_WAIT_TIME").toLong();
					tryCount = tryCount + balanceOutSP.get("TRY_COUNT").toInteger();
					
					// For multiple BalanceLog adding
					multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
				}

				transaction = InstructionUtil.createTransaction(instruction, transferAmount, today, now);

				// Balance Pending Instructiona Kayıt At
				if (parcali && !instStat.equals(KSPConstants.ANLIK_BAKIYE_KADAR)) {

					if (instStat.equals(KSPConstants.ANLIK)) {
						instruction.setInstStatWithLog(instruction.getMsgIdOid(), KSPConstants.GERCEKLESTI);
						instruction.setRemainder(remainder.subtract(transferAmount));
						instruction.setProcessWaitTime(String.valueOf(processWaitTime));
						instruction.setOpDate(new MKKDateTime().getDateTime());
						instruction.setTryCount(String.valueOf(tryCount));
						session.update(instruction);
						session.flush();
					}
					else if (remainder.subtract(transferAmount).compareTo(new BigDecimal(0)) == 0) {
						instruction.setInstStatWithLog(instruction.getMsgIdOid(), KSPConstants.GERCEKLESTI);
						instruction.setRemainder(remainder.subtract(transferAmount));
						instruction.setProcessWaitTime(String.valueOf(processWaitTime));
						instruction.setOpDate(new MKKDateTime().getDateTime());
						instruction.setTryCount(String.valueOf(tryCount));
						session.update(instruction);
						session.flush();
					}
					else {
						if (!instStat.equals(KSPConstants.BAKIYE_BEKLEYEN)) {
							instruction.setInstStatWithLog(instruction.getMsgIdOid(), KSPConstants.BAKIYE_BEKLEYEN);
							instruction.setRemainder(remainder.subtract(transferAmount));
							session.update(instruction);
							session.flush();
						}
					}

					InstructionUtil.makeNotification(transaction, instCode, KSPConstants.EVET);

					if (toAccountOid != null && !toAccountOid.equals("")) {

						// Alan hesap üzerinde BB olan talimatların durumu BH yapılır
						String sql = "UPDATE INSTRUCTIONS SET INST_STAT=?, PROCESS_PACKAGE_OID = NULL "
						        + "    WHERE FROM_CSD_ACC_ID_OID=?	AND  FROM_SUB_ACC_CODE_OID=?  AND ISIN_MIC_OID =? AND ADD_DEF_CODE_OID=?  AND VL_END_DATE>=to_date(? ,'YYYYMMDD')  AND  VL_END_TIME >=?  AND INST_STAT=? ";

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

					instruction.setRemainder(instStat.equals(KSPConstants.ANLIK_BAKIYE_KADAR) ? new BigDecimal(0) : remainder.subtract(transferAmount));
					instruction.setInstStatWithLog(instruction.getMsgIdOid(), KSPConstants.GERCEKLESTI);

					instruction.setProcessWaitTime(String.valueOf(processWaitTime));
					instruction.setOpDate(new MKKDateTime().getDateTime());
					instruction.setTryCount(String.valueOf(tryCount));

					session.update(instruction);
					session.flush();

					if (toAccountOid != null && !toAccountOid.equals("")) {

						// Alan hesap üzerinde BB olan talimatların durumu BH
						// yapılır
						String sql = "UPDATE INSTRUCTIONS SET INST_STAT=?, PROCESS_PACKAGE_OID = NULL  "
						        + "    WHERE FROM_CSD_ACC_ID_OID=?	AND  FROM_SUB_ACC_CODE_OID=?  AND ISIN_MIC_OID =? AND ADD_DEF_CODE_OID=?  AND VL_END_DATE>=to_date(? ,'YYYYMMDD')  AND  VL_END_TIME >=?  AND INST_STAT=? ";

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

					// Normal bildirim çıkılıyor, üye kurallarına göre (NOTIF_RULES) davranır
					InstructionUtil.makeNotification(transaction, instCode, KSPConstants.EVET);

				}
			}
			else if (toAccountOid != null && !toAccountOid.equals("")) {
				// OR14.2 - Alıcı hesap var

				MkkLogger.log(MkkLevel.INFO, "OR10_INSTRUCTION_3 >> accountOid: " + toAccountOid + ", subAccOid: " + toSubOid + ", addDefCodeOid: "
						+ secAddDefOid + ", isinsMicOid: " + isinMicOid + " TRANSFER_AMOUNT: " + instruction.getAmount().toString() +  " ORG_AMOUNT: " + orgAmount);

				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.MKK_INST_UPDATE_BALANCE);
				if (setAS20Timeout)
					tempSp.put("SET_AS20_TIMEOUT", as20TimeoutValue);
				
				tempSp.put("MKK_INST_OID", instruction.getObjid());
				tempSp.put("MKK_INST_ACC_OID", toAccountOid);
				tempSp.put("MKK_INST_SUB_ACC_OID", toSubOid);
				tempSp.put("MKK_INST_CODE_OID", instCodeOid);
				tempSp.put("MKK_INST_ADD_DEF_CODE_OID", secAddDefOid);
				tempSp.put("MKK_INST_ISINS_MIC_OID", isinMicOid);
				tempSp.put("MKK_INST_BALANCE", instruction.getAmount().toString());
				tempSp.put("MKK_INST_TODAY", today);
				tempSp.put("MKK_INST_INCREASE", "");
				String mbrIdOid = BalanceUtil.getAccount(toAccountOid).getAsString("MEMBER_ID_OID");
				tempSp.put("MKK_INST_MBR_ID_OID", mbrIdOid);
				
				SP balanceOutSP = ServiceExecuter.execute(tempSp);
				processWaitTime = processWaitTime + balanceOutSP.get("PROCESS_WAIT_TIME").toLong();
				tryCount = tryCount + balanceOutSP.get("TRY_COUNT").toInteger();
				
				// For multiple BalanceLog adding
				multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));

				transaction = InstructionUtil.createTransaction(instruction, instruction.getAmount(), today, now);

				instruction.setRemainder(instruction.getRemainder().subtract(instruction.getAmount()));
				instruction.setInstStatWithLog(instruction.getMsgIdOid(), KSPConstants.GERCEKLESTI);

				instruction.setProcessWaitTime(String.valueOf(processWaitTime));
				instruction.setOpDate(new MKKDateTime().getDateTime());
				instruction.setTryCount(String.valueOf(tryCount));

				session.update(instruction);
				session.flush();

				// Normal bildirim çıkılıyor, üye kurallarına göre (NOTIF_RULES) davranır
				InstructionUtil.makeNotification(transaction, instCode, KSPConstants.EVET);

				// Alan hesap üzerinde BB olan talimatların durumu BH yapılır
				String sql = "UPDATE INSTRUCTIONS SET INST_STAT=?, PROCESS_PACKAGE_OID = NULL  "
				        + "    WHERE FROM_CSD_ACC_ID_OID=?	AND  FROM_SUB_ACC_CODE_OID=?  AND  ISIN_MIC_OID =? AND ADD_DEF_CODE_OID=?  AND VL_END_DATE>=to_date(? ,'YYYYMMDD')  AND  VL_END_TIME >=?  AND INST_STAT=? ";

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
			session.flush();
			
			// Add multiple BalanceLog
			if(!multipleBalanceLogSP.isEmpty()) {
				multipleBalanceLogSP.setServiceName(MksServiceEnum.INST_ADD_MULTIPLE_BALANCE_LOG);
				ServiceExecuter.execute(multipleBalanceLogSP);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return transaction;
	}
}