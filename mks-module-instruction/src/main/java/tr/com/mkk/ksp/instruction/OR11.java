
package tr.com.mkk.ksp.instruction;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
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
import tr.com.mkk.ksp.instruction.internal.InstructionUtil;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.instruction.orm.InstructionCode;
import tr.com.mkk.ksp.instruction.orm.Transaction;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * @author memek
 *
 *         İş modelinin gerekliliği olarak bir hesaptan çıkış bir den fazla hesaba giriş, aynı şekilde birden fazla hesaptan çıkış ve bir hesaba giriş
 *         noktasında ortak bir talimat yaratma ve işletme servisine ihtiyaç duyulmaktadır. Bu yeni servis çoklu giriş parametreleri alarak tek bir
 *         transaction bütünlüğünde bu çoklu hareketi yapabilir olmalıdır. Gerektiği noktada çoklu hareket bacağına dair işleri asenkron şekilde
 *         yapabilmeli ve bu parçalar tamamlandığında instruction kaydının işlenmiş hale getirebilmelidir.Burada hangi taraf çoklu ise instruction
 *         tablosunda ilgili bilgiler boş olarak tutulacak, mümkünse instruction tablosunda çoklu bacaklı işlemler için ayrı bir kolonda belirteç
 *         kullanmak faydalı olacaktır.
 */

@Component(name = MksComponent.Instruction)
public class OR11 implements KSPConstants, ErrorConstants {

	/**
	 * Çok Bacaklı Talimat Oluşturma İşlemidir.
	 * 
	 * @param inSP
	 * @return SP
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_CREATE_INSTRUCTION_FOR_MULTIPLE_ACCOUNT)
	public SP createInstructionForMultipleAccount(SP inSp) throws KSPException {
		SP outSp = new SP();
		Transaction transaction = null;
		try {
			Session session = HibernateUtil.getSession();

			String instId = inSp.getAsString("MKK_INST_ID");
			String instSeqNo = inSp.getAsString("MKK_INST_SEQ_NO");
			String instCodeOid = inSp.getAsString("MKK_INST_CODE_OID");
			String instDate = inSp.getAsString("MKK_INST_DATE");
			String addDefCodeOid = inSp.getAsString("MKK_INST_ADD_DEF_CODE_OID");
			String instTime = inSp.getAsString("MKK_INST_TIME");
			BigDecimal amount = inSp.get("MKK_INST_AMOUNT").toBigDecimal();
			BigDecimal remainder = inSp.get("MKK_INST_REMAINDER").toBigDecimal();
			String startDate = inSp.getAsString("MKK_INST_START_DATE");
			String startTime = inSp.getAsString("MKK_INST_START_TIME");
			String endDate = inSp.getAsString("MKK_INST_END_DATE");
			String endTime = inSp.getAsString("MKK_INST_END_TIME");
			BigDecimal priority = inSp.get("MKK_INST_PRIORITY").toBigDecimal();
			String fromMemberOid = inSp.getAsString("MKK_INST_FROM_MEMBER_OID");
			String toMemberOid = inSp.getAsString("MKK_INST_TO_MEMBER_OID");
			String isinMicOid = inSp.getAsString("MKK_INST_ISINMIC_OID");
			String fromSubAccOid = inSp.getAsString("MKK_INST_FROM_SUB_OID");
			String toSubAccOid = inSp.getAsString("MKK_INST_TO_SUB_OID");
			BigDecimal csdPriority = inSp.get("MKK_INST_CSD_PRIORITY").toBigDecimal();
			BigDecimal msgSeqNo = new BigDecimal("0");
			String msgIdOid = inSp.getAsString("MKK_INST_MSG_ID_OID");
			String priorityBypass = inSp.existsAndNotBlank("PRIORITY_BYPASS") ? inSp.getAsString("PRIORITY_BYPASS") : HAYIR;

			if (amount.compareTo(new BigDecimal(0)) <= 0)
				throw new KSPException(E905_errorCode, "Virmanlanacak Adet Sıfırdan Büyük Olmalıdır");

			if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(startDate), new MKKDateTime(true)) || MKKDateTimeUtil.isBeforeDate(new MKKDateTime(endDate), new MKKDateTime(true)))
				throw new KSPException(E906_errorCode, "Talimat Tarihi Güncel Değildir");

			if (!remainder.equals(amount))
				throw new KSPException(E911_errorCode, "Kalan Adet Talimat Adetine Eşit Olmalıdır");

			if (MKKDateTimeUtil.isEqualsDate(new MKKDateTime(startDate), new MKKDateTime(endDate)) && MKKDateTimeUtil.isBeforeTime(new MKKDateTime(endTime), new MKKDateTime(startTime)))
				throw new KSPException(E912_errorCode, "Talimat Başlangıç Tarihi=Talimat Bitiş Tarihi ise;Talimat Bitiş Saati >=Talimat Başlangıç Saati  olmalıdır.");

			if (inSp.getSize("MKK_INST_FROM_ACC_OID_LIST") == 0 && inSp.getSize("MKK_INST_TO_ACC_OID_LIST") == 0)
				throw new KSPException(E907_errorCode, "Gönderen ve Alan Hesap Aynı Anda Boş Olamaz!.");

			if (inSp.getSize("MKK_INST_FROM_ACC_OID_LIST") > 1 && inSp.getSize("MKK_INST_TO_ACC_OID_LIST") > 1)
				throw new KSPException(E913_errorCode, "Gönderen veya alan hesaplardan sadece biri çoklu olabilir.");

			if (inSp.existsKey("MKK_INST_MSG_SEQ_NO"))
				msgSeqNo = inSp.get("MKK_INST_MSG_SEQ_NO").toBigDecimal();

			// check if amount is compatible with TransactionFactory
			InstructionUtil.checkTransactionFactor(isinMicOid, amount);

			// Tek hesap bilgisi gonderilmis ise INSTRUCTION tablosuna yazilir, coklu deger gelirse bos bırakılır.
			String toAccountOid = "";
			String fromAccountOid = "";
			if (inSp.getSize("MKK_INST_FROM_ACC_OID_LIST") == 1)
				fromAccountOid = inSp.getAsString("MKK_INST_FROM_ACC_OID_LIST", 0, "ACC_OID");
			else if (inSp.getSize("MKK_INST_FROM_ACC_OID_LIST") > 1)
				fromAccountOid = "-";

			if (inSp.getSize("MKK_INST_TO_ACC_OID_LIST") == 1)
				toAccountOid = inSp.getAsString("MKK_INST_TO_ACC_OID_LIST", 0, "ACC_OID");
			else if (inSp.getSize("MKK_INST_TO_ACC_OID_LIST") > 1)
				toAccountOid = "-";

			// Talimat olustur
			Instruction instruction = new Instruction();
			instruction.setMsgSeqNo(msgSeqNo);
			instruction.setInstId(Long.parseLong(instId));
			instruction.setInstSeqNo(Long.parseLong(instSeqNo));
			instruction.setInstCodeOid(instCodeOid);
			instruction.setInstDate(instDate);
			instruction.setAddDefCodeOid(addDefCodeOid);
			instruction.setInstStat(ANLIK);
			instruction.setInstTime(instTime);
			instruction.setAmount(amount);
			instruction.setRemainder(remainder);
			instruction.setVlStartDate(startDate);
			instruction.setVlStartTime(startTime);
			instruction.setVlEndDate(endDate);
			instruction.setVlEndTime(endTime);
			instruction.setPieced(KSPConstants.HAYIR);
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
			session.flush();

			InstructionUtil.createInstructionLog(instruction.getObjid(), msgIdOid, null, instruction.getInstStat());

			// Herbir hesap icin Transactions olusturup, calistiriyoruz.
			if (inSp.getSize("MKK_INST_FROM_ACC_OID_LIST") > 1
			        || (inSp.getSize("MKK_INST_TO_ACC_OID_LIST") == 0 && inSp.getSize("MKK_INST_FROM_ACC_OID_LIST") == 1)) {
				for (int i = 0; i < inSp.getSize("MKK_INST_FROM_ACC_OID_LIST"); i++) {
					instruction.setAccountByFromCsdAccIdOid(inSp.getAsString("MKK_INST_FROM_ACC_OID_LIST", i, "ACC_OID"));
					transaction = executeInstruction(instruction);
					makeInvNotification(inSp, instCodeOid, transaction);
				}
			}
			else if (inSp.getSize("MKK_INST_TO_ACC_OID_LIST") > 1
			        || (inSp.getSize("MKK_INST_FROM_ACC_OID_LIST") == 0 && inSp.getSize("MKK_INST_TO_ACC_OID_LIST") == 1)) {
				for (int i = 0; i < inSp.getSize("MKK_INST_TO_ACC_OID_LIST"); i++) {
					instruction.setAccountByToCsdAccIdOid(inSp.getAsString("MKK_INST_TO_ACC_OID_LIST", i, "ACC_OID"));
					transaction = executeInstruction(instruction);
					makeInvNotification(inSp, instCodeOid, transaction);
				}
			}

			outSp.put("MKK_INST_OID", instruction.getObjid());
			outSp.put("MKK_INST_ID", Long.toString(instruction.getInstId()));
			outSp.put("MKK_INST_DATE", instruction.getInstDate());

			HibernateUtil.evict(instruction);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	}

	/**
	 * Talimatları sadece Anlık ve Parçalı olmadan gerçekleştirir.
	 * 
	 * @param instruction
	 * @return Transaction
	 * @exception Exception
	 */
	private static Transaction executeInstruction(Instruction instruction) throws KSPException {
		SP tempSp;
		int tryCount = 0;
		int as20TimeoutValue = 0;
		long processWaitTime = 0L;
		boolean setAS20Timeout = false;
		Transaction transaction = null;
		try {
			Session session = HibernateUtil.getSession();

			// Instruction Information
			String fromAccountOid = instruction.getAccountByFromCsdAccIdOid();
			String toAccountOid = instruction.getAccountByToCsdAccIdOid();
			String fromSubOid = instruction.getSubAccountByFromSubAccCodeOid();
			String toSubOid = instruction.getSubAccountByToSubAccCodeOid();
			String secAddDefOid = instruction.getAddDefCodeOid();
			BigDecimal transferAmount = instruction.getAmount();
			String isinMicOid = instruction.getIsinsMicOid();
			String instCodeOid = instruction.getInstCodeOid();

			InstructionCode instCode = CacheHelper.getCacheByOid(instCodeOid, InstructionCode.class);
			if (StringUtils.equals(instCode.getInstCode(), OPSIYON_TAKAS_ALACAK_DAGITIMI)
			        || StringUtils.equals(instCode.getInstCode(), TAKAS_ALACAK_DAGITIMI)
			        || StringUtils.equals(instCode.getInstCode(), BRUT_TAKAS_ALACAK_DAGITIMI)) {
				setAS20Timeout = true;
				String keyCode = "UPDATE_BALANCE_LOCK_AS20_" + instCode.getInstCode() + "_TIMEOUT";
				as20TimeoutValue = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(keyCode, "0").getKeyValue());
			}

			String today = new MKKDateTime(true).toDateString();
			String now = new MKKDateTime(false).toTimeString();
			
			SP multipleBalanceLogSP = new SP();

			if (StringUtils.isNotBlank(fromAccountOid)) {
				// Bakiye Durumuna Bakılır
				BigDecimal balance = getBalance(fromAccountOid, isinMicOid, fromSubOid, secAddDefOid);
				if (balance.compareTo(new BigDecimal(0)) == 0)
					throw new KSPException(ErrorConstants.B001_errorCode, "Bakiye yetersiz.");

				MkkLogger.log(MkkLevel.INFO, "OR11_INSTRUCTION_1: " + instruction.getObjid() + " TRANSFER_AMOUNT: " + transferAmount);

				// Gönderen Yatırımcının Hesap Bakiyesi Azaltılır.
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.MKK_INST_UPDATE_BALANCE);
				if (setAS20Timeout)
					tempSp.put("SET_AS20_TIMEOUT", as20TimeoutValue);

				tempSp.put("MKK_INST_OID", instruction.getObjid());
				tempSp.put("MKK_INST_CODE_OID", instCodeOid);
				tempSp.put("MKK_INST_ACC_OID", fromAccountOid);
				tempSp.put("MKK_INST_SUB_ACC_OID", fromSubOid);
				tempSp.put("MKK_INST_ADD_DEF_CODE_OID", secAddDefOid);
				tempSp.put("MKK_INST_ISINS_MIC_OID", isinMicOid);
				tempSp.put("MKK_INST_MBR_ID_OID", BalanceUtil.getAccount(fromAccountOid).getAsString("MEMBER_ID_OID"));
				tempSp.put("MKK_INST_BALANCE", transferAmount.toString());
				tempSp.put("MKK_INST_DECREASE", "");
				tempSp.put("MKK_INST_TODAY", today);
				try {
					SP balanceOutSP = ServiceExecuter.execute(tempSp);
					processWaitTime = processWaitTime + balanceOutSP.get("PROCESS_WAIT_TIME").toLong();
					tryCount = tryCount + balanceOutSP.get("TRY_COUNT").toInteger();
					
					// For multiple BalanceLog adding
					multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
				}
				catch (KSPException e) {
					// "GI" olarak gelen talimatlar bakiye yetersiz olduğunda BH yapılarak tekrar denenir..
					if (e.getCode().equals(ErrorConstants.B065_errorCode) && instruction.getInstStat().equals(KSPConstants.ILK_GIRIS)) {
						InstructionUtil.createInstructionLog(instruction.getObjid(), instruction.getMsgIdOid(), instruction.getInstStat(), KSPConstants.BAKIYE_HAZIR);
						
						instruction.setInstStat(KSPConstants.BAKIYE_HAZIR);
						instruction.setProcessPackageOid(null);
						
						EntityUtil.saveOrUpdateEntity(instruction);
						session.flush();
						return transaction;
					}
					else {
						throw e;
					}
				}

				// Alan Yatırımcının Hesap Bakiyesi Azaltılır.
				if (StringUtils.isNotBlank(toAccountOid)) {
					MkkLogger.log(MkkLevel.INFO, "OR11_INSTRUCTION_2: " + "accountOid: " + toAccountOid + "subAccOid: " + toSubOid + "addDefCodeOid: "
					        + secAddDefOid + "isinsMicOid: " + isinMicOid + "  TRANSFER_AMOUNT: " + transferAmount);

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
					tempSp.put("MKK_INST_MBR_ID_OID", BalanceUtil.getAccount(toAccountOid).getAsString("MEMBER_ID_OID"));
					
					SP balanceOutSP = ServiceExecuter.execute(tempSp);
					processWaitTime = processWaitTime + balanceOutSP.get("PROCESS_WAIT_TIME").toLong();
					tryCount = tryCount + balanceOutSP.get("TRY_COUNT").toInteger();
					
					// For multiple BalanceLog adding
					multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
				}

				transaction = InstructionUtil.createTransaction(instruction, transferAmount, today, now);

				// Balance Pending Instructiona Kayıt At
				instruction.setRemainder(BigDecimal.ZERO);
				
				InstructionUtil.createInstructionLog(instruction.getObjid(), instruction.getMsgIdOid(), instruction.getInstStat(), KSPConstants.GERCEKLESTI);

				instruction.setInstStat(instruction.getInstStat());
				instruction.setProcessWaitTime(String.valueOf(processWaitTime));
				instruction.setOpDate(new MKKDateTime().getDateTime());
				instruction.setTryCount(String.valueOf(tryCount));

				EntityUtil.saveOrUpdateEntity(instruction);
				session.flush();

				// Alan hesap üzerinde BB olan talimatların durumu BH yapılır
				if (StringUtils.isNotBlank(toAccountOid))
					updateInstStatForBH(toAccountOid, toSubOid, isinMicOid, secAddDefOid);

				// Normal bildirim çıkılıyor, üye kurallarına göre (NOTIF_RULES) davranır
				InstructionUtil.makeNotification(transaction, instCode, KSPConstants.EVET);
			}
			// Alıcı hesap var
			else if (StringUtils.isNotBlank(toAccountOid)) {
				MkkLogger.log(MkkLevel.INFO, "OR11_INSTRUCTION_3: " + "accountOid: " + toAccountOid + "subAccOid: " + toSubOid + "addDefCodeOid: "
				        + secAddDefOid + "isinsMicOid: " + isinMicOid + "  TRANSFER_AMOUNT: " + instruction.getAmount().toString());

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
				tempSp.put("MKK_INST_MBR_ID_OID", BalanceUtil.getAccount(toAccountOid).getAsString("MEMBER_ID_OID"));
				
				SP balanceOutSP = ServiceExecuter.execute(tempSp);
				processWaitTime = processWaitTime + balanceOutSP.get("PROCESS_WAIT_TIME").toLong();
				tryCount = tryCount + balanceOutSP.get("TRY_COUNT").toInteger();
				
				// For multiple BalanceLog adding
				multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY, balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));

				transaction = InstructionUtil.createTransaction(instruction, instruction.getAmount(), today, now);

				instruction.setRemainder(instruction.getRemainder().subtract(instruction.getAmount()));
				
				InstructionUtil.createInstructionLog(instruction.getObjid(), instruction.getMsgIdOid(), instruction.getInstStat(), KSPConstants.GERCEKLESTI);
				
				instruction.setInstStat(instruction.getInstStat());
				instruction.setProcessWaitTime(String.valueOf(processWaitTime));
				instruction.setOpDate(new MKKDateTime().getDateTime());
				instruction.setTryCount(String.valueOf(tryCount));

				EntityUtil.saveOrUpdateEntity(instruction);
				session.flush();

				// Normal bildirim çıkılıyor, üye kurallarına göre (NOTIF_RULES) davranır
				InstructionUtil.makeNotification(transaction, instCode, KSPConstants.EVET);

				// Alan hesap üzerinde BB olan talimatların durumu BH yapılır
				updateInstStatForBH(toAccountOid, toSubOid, isinMicOid, secAddDefOid);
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

	private static void updateInstStatForBH(String toAccountOid, String toSubOid, String isinMicOid, String secAddDefOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();

			queryBuilder.append("UPDATE INSTRUCTIONS SET INST_STAT=?, PROCESS_PACKAGE_OID = NULL");
			queryBuilder.append(" WHERE FROM_CSD_ACC_ID_OID=? ");
			queryBuilder.append("   AND FROM_SUB_ACC_CODE_OID=? ");
			queryBuilder.append("   AND ISIN_MIC_OID =? ");
			queryBuilder.append("   AND ADD_DEF_CODE_OID=? ");
			queryBuilder.append("   AND VL_END_DATE>=to_date(? ,'YYYYMMDD') ");
			queryBuilder.append("   AND VL_END_TIME >=? ");
			queryBuilder.append("   AND INST_STAT=? ");

			NativeQuery<?> sqlQuery = session.createSQLQuery(queryBuilder.toString());
			sqlQuery.setParameter(1, KSPConstants.BAKIYE_HAZIR);
			sqlQuery.setParameter(2, toAccountOid);
			sqlQuery.setParameter(3, toSubOid);
			sqlQuery.setParameter(4, isinMicOid);
			sqlQuery.setParameter(5, secAddDefOid);
			sqlQuery.setParameter(6, new MKKDateTime(true).toDateString());
			sqlQuery.setParameter(7, new MKKDateTime(false).toTimeString());
			sqlQuery.setParameter(8, KSPConstants.BAKIYE_BEKLEYEN);

			sqlQuery.executeUpdate();
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static void makeInvNotification(SP inSP, String instCodeOid, Transaction transaction) throws Exception {
		try {
			Session session = HibernateUtil.getSession();
			InstructionCode instCode = session.get(InstructionCode.class, instCodeOid);

			SP notifSP = new SP(inSP);
			notifSP.put("INSTRUCTION_OID", transaction.getInstruction().getObjid());
			notifSP.put("TRANSACTION_OID", transaction.getObjid());
			notifSP.put("MKK_TRANS_ID", transaction.getTransactionId());
			notifSP.put("MKK_INST_CODE", instCode.getInstCode());
			notifSP.put("MKK_INST_CODE_OID", transaction.getInstCodeOid());
			notifSP.put("MKK_INST_MSG_ID_OID", transaction.getMsgIdOid());
			notifSP.put("MKK_INST_MSG_SEQ", transaction.getMsgSeqNo().toString());
			notifSP.put("MKK_INST_ID", Long.toString(transaction.getInstruction().getInstId()));
			notifSP.put("MKK_INST_SEQ", Long.toString(transaction.getInstruction().getInstSeqNo()));
			notifSP.put("MKK_INST_DATE", transaction.getInstruction().getInstDate());
			notifSP.put("MKK_INST_STAT", transaction.getInstruction().getInstStat());
			notifSP.put("MKK_INST_TIME", transaction.getInstruction().getInstTime());
			notifSP.put("MKK_INST_FROM_MBR_CODE_OID", transaction.getMemberByFromMbrIdOid());
			notifSP.put("MKK_INST_FROM_MBR_ACC_OID", transaction.getAccountByCdsAccIdOid());
			notifSP.put("MKK_INST_FROM_MBR_SUB_ACC_OID", transaction.getSubAccountByFromSubAccCodeOid());
			notifSP.put("MKK_INST_TO_MBR_CODE_OID", transaction.getMemberByToMbrIdOid());
			notifSP.put("MKK_INST_TO_MBR_ACC_OID", transaction.getAccountByToCsdAccOid());
			notifSP.put("MKK_INST_TO_MBR_SUB_ACC_OID", transaction.getSubAccountByToSubAccCodeOid());
			notifSP.put("MKK_INST_ISIN_MIC_OID", transaction.getIsinsMicOid());
			notifSP.put("MKK_INST_ADD_DEF_CODE_OID", transaction.getAddDefCodeOid());
			notifSP.put("MKK_INST_TRANSFER_DATE", transaction.getTransactionDate());
			notifSP.put("MKK_INST_TRANSFER_TIME", transaction.getTransactionTime());
			notifSP.put("MKK_INST_TRANSFER_AMOUNT", transaction.getAmount().toString());
			notifSP.put("MKK_INST_REMAINDER", transaction.getInstruction().getRemainder());
			notifSP.put("ORDER_INDEX", transaction.getMsgSeqNo().toString());
			notifSP.put("TRANS_OID", transaction.getObjid());
			notifSP.put("INSTANT_FLAG", KSPConstants.EVET);
			notifSP.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			notifSP.put("TYPE", KSPConstants.TALIMAT);
			notifSP.put("PURPOSE", instCode.getInstCode());

			notifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_INV_NOTIFICATION);
			ServiceExecuter.execute(notifSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static BigDecimal getBalance(String accountOid, String isinMicOid, String subAccOid, String secAddDefOid) throws KSPException {
		try {
			SP balanceSP = ServiceExecuter.execute(new SP()
			        .setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE)
			        .put("ACCOUNT_OID", accountOid)
			        .put("SUBACCOUNT_OID", subAccOid)
			        .put("ISIN_MIC_OID", isinMicOid)
			        .put("ADD_DEF_CODE_OID", secAddDefOid));

			if (balanceSP.get("BALANCE_COUNT").toInteger() != 0)
				return new BigDecimal(balanceSP.getAsString("BALANCE"));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return BigDecimal.ZERO;
	}

}