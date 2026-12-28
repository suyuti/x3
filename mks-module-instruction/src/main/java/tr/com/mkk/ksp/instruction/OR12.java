package tr.com.mkk.ksp.instruction;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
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
import tr.com.mkk.ksp.instruction.internal.InstructionConstants;
import tr.com.mkk.ksp.instruction.internal.InstructionUtil;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * OR-12 Talimat İptali
 * 
 * @author vdogan
 */
@Component(name = MksComponent.Instruction)
public class OR12 implements ErrorConstants, KSPConstants {

	/**
	 * Talimatın İptal Edilmesi İşlemini Gerçekleştiren Methodtur.
	 * 
	 * @param cancelType,instruction
	 * @return String
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_CANCEL_INSTRUCTION)
	public static SP cancelInstruction(SP inSp) throws KSPException {
		Connection conn = null;
		PreparedStatement prep = null;
		ResultSet result = null;
		SP outSp = new SP();
		SP balanceOutSP;

		try {

			Session session = HibernateUtil.getSession();

			// inSP Related Information
			String instructionOid = inSp.getAsString("MKK_INST_CANCEL_OID");
			String cancelType = inSp.getAsString("MKK_INST_CANCEL_TYPE");
			String msgIdOid = inSp.getAsString("MKK_INST_MSG_ID_OID");

			outSp.put("MESSAGE_OID", msgIdOid);

			MkkLogger.log(MkkLevel.INFO, "OR12_cancelInstruction Cancel Instruction Oid : " + instructionOid);

			BigDecimal execAmount = null;

			Instruction instruction = session.get(Instruction.class, instructionOid);
			
			if (instruction == null)
				throw new KSPException(TM260_errorCode, "Böyle Bir Talimat Kaydı Yoktur.İşlem Başarısız");

			execAmount = instruction.getAmount().subtract(instruction.getRemainder());

			MkkLogger.log(MkkLevel.INFO, "OR12_cancelInstruction Cancel Instruction Oid : " + instructionOid + " ExecAmount : " + execAmount.toString());

			String oldInstStat = instruction.getInstStat();

			session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(instruction);
			session.refresh(instruction);


			// Alan hesap üzerinde BB olan talimatlar BH yapılır
			String sql = "";

			if (cancelType.equals(KALAN_IPTAL)) {
				instruction.setInstStat(KALAN_IPTAL);
			}
			else {
				// Tümü İptal Demektir ve Gereçkleşme Olmuştur
				instruction.setInstStat(TUMU_IPTAL);
			}

			instruction.setRelatedMessageIdOid(msgIdOid);

			session.update(instruction);

			session.flush();

			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);

			InstructionUtil.createInstructionLog(instructionOid, msgIdOid, oldInstStat, cancelType.equals(KALAN_IPTAL) ? KALAN_IPTAL : TUMU_IPTAL);

			SP multipleBalanceLogSP = new SP();
			
			if (!(execAmount.compareTo(new BigDecimal("0")) == 0)) {

				// Hesap Üzerinde Bakiye Bekleyen Talimat Var mı Kontrol Et ve
				// Bakiye Bekleyen talimatları Bakiye Hazıra çevir.

				sql = "UPDATE INSTRUCTIONS SET INST_STAT=?, PROCESS_PACKAGE_OID = NULL  WHERE  FROM_CSD_ACC_ID_OID=?	AND  FROM_SUB_ACC_CODE_OID=?  AND "
						+
						"ISIN_MIC_OID =? AND ADD_DEF_CODE_OID=?  AND VL_END_DATE>=to_date(? ,'YYYYMMDD')  AND  VL_END_TIME >=?  AND   INST_STAT=? AND OBJID != ?  AND RECORD_STATUS = 'A'  ";

				prep = conn.prepareStatement(sql);

				prep.setString(1, KSPConstants.BAKIYE_HAZIR);
				prep.setString(2, instruction.getAccountByFromCsdAccIdOid());
				prep.setString(3, instruction.getSubAccountByFromSubAccCodeOid());
				prep.setString(4, instruction.getIsinsMicOid());
				prep.setString(5, instruction.getAddDefCodeOid());
				prep.setString(6, new MKKDateTime(true).toDateString());
				prep.setString(7, new MKKDateTime(false).toTimeString());
				prep.setString(8, KSPConstants.BAKIYE_BEKLEYEN);
				prep.setString(9, instructionOid);

				prep.executeUpdate();
				JdbcUtil.close(prep);

				InstructionUtil.createInstructionLog(instructionOid, msgIdOid, KSPConstants.BAKIYE_BEKLEYEN, KSPConstants.BAKIYE_HAZIR);
			}

			if (!((execAmount.compareTo(new BigDecimal("0")) == 0) || cancelType.equals(KALAN_IPTAL))) {
				// Bu Talimata İlişkin Hareketlerin Statulerini İptale Çevir

				prep = conn.prepareStatement("select FROM_CSD_ACC_ID_OID from TRANSACTIONS where INST_OID = ? ");
				prep.setString(1, instructionOid);
				result = prep.executeQuery();

				prep = conn.prepareStatement("select MBR_ID_OID, BALANCE, OBJID from BALANCES where IS_LAST = ? AND ADD_DEF_CODE_OID = ? AND CSD_ACC_ID_OID = ? AND ISIN_MIC_OID = ? AND SUB_ACC_CODE_OID = ? ");
				while (result.next()) {
					prep.setString(1, InstructionConstants.LAST_BALANCE);
					prep.setString(2, instruction.getAddDefCodeOid());
					prep.setString(3, instruction.getAccountByToCsdAccIdOid());
					prep.setString(4, instruction.getIsinsMicOid());
					prep.setString(5, instruction.getSubAccountByToSubAccCodeOid());

					ResultSet balResult = prep.executeQuery();

					if (balResult.next()) {
						MkkLogger.log(MkkLevel.INFO, "OR12_cancelInstruction Cancel Instruction Oid : " + instructionOid + " Balance Objid : " + balResult.getString("OBJID") + " BALANCE: "
								+ balResult.getBigDecimal("BALANCE"));

						if (balResult.getBigDecimal("BALANCE").compareTo(execAmount) == -1)
							throw new KSPException(E903_errorCode, "İptal Etme İşlemi Başarısız");

						SP tempSp = new SP();
						tempSp.setServiceName(MksServiceEnum.MKK_INST_UPDATE_BALANCE);
						tempSp.put("MKK_INST_OID", instructionOid);
						tempSp.put("MKK_INST_CODE_OID", instruction.getInstCodeOid());
						tempSp.put("MKK_INST_ACC_OID", instruction.getAccountByToCsdAccIdOid());
						tempSp.put("MKK_INST_SUB_ACC_OID", instruction.getSubAccountByToSubAccCodeOid());
						tempSp.put("MKK_INST_ADD_DEF_CODE_OID", instruction.getAddDefCodeOid());
						tempSp.put("MKK_INST_ISINS_MIC_OID", instruction.getIsinsMicOid());
						tempSp.put("MKK_INST_MBR_ID_OID", balResult.getString("MBR_ID_OID"));
						tempSp.put("MKK_INST_BALANCE", execAmount);
						tempSp.put("MKK_INST_DECREASE", "");
						balanceOutSP = ServiceExecuter.execute(tempSp);
						
						// For multiple BalanceLog adding
						multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY,
						        balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
					}
					else {
						MkkLogger.log(MkkLevel.INFO, "OR12: Veri kirliligi ile karsilasildi!! Cancel Instruction Oid : " + instruction.getObjid());
						throw new KSPException(E903_errorCode, "Veri kirliliği");
					}

					prep.setString(3, result.getString("FROM_CSD_ACC_ID_OID"));
					prep.setString(5, instruction.getSubAccountByFromSubAccCodeOid());

					balResult = prep.executeQuery();

					if (balResult.next()) {

						SP tempSp = new SP();
						tempSp.setServiceName(MksServiceEnum.MKK_INST_UPDATE_BALANCE);
						tempSp.put("MKK_INST_OID", instructionOid);
						tempSp.put("MKK_INST_CODE_OID", instruction.getInstCodeOid());
						tempSp.put("MKK_INST_ACC_OID", result.getString("FROM_CSD_ACC_ID_OID"));
						tempSp.put("MKK_INST_SUB_ACC_OID", instruction.getSubAccountByFromSubAccCodeOid());
						tempSp.put("MKK_INST_ADD_DEF_CODE_OID", instruction.getAddDefCodeOid());
						tempSp.put("MKK_INST_ISINS_MIC_OID", instruction.getIsinsMicOid());
						tempSp.put("MKK_INST_MBR_ID_OID", balResult.getString("MBR_ID_OID"));
						tempSp.put("MKK_INST_BALANCE", execAmount);
						tempSp.put("MKK_INST_INCREASE", "");
						balanceOutSP = ServiceExecuter.execute(tempSp);
						
						// For multiple BalanceLog adding
						multipleBalanceLogSP.put(KSPConstants.BALANCE_LOG_LIST_KEY, multipleBalanceLogSP.getSize(KSPConstants.BALANCE_LOG_LIST_KEY), KSPConstants.BALANCE_LOG_SP_KEY,
						        balanceOutSP.get(KSPConstants.BALANCE_LOG_SP_KEY));
					}
					else {
						MkkLogger.log(MkkLevel.INFO, "OR12: Veri kirliligi ile karsilasildi:  Cancel Instruction Oid : " + instruction.getObjid());
						throw new KSPException(E903_errorCode, "Veri kirliliği");
					}

					JdbcUtil.close(balResult);
				}

				JdbcUtil.close(prep);
				JdbcUtil.close(result);

				prep = conn.prepareStatement("update TRANSACTIONS set TRANSACTION_STAT = ? where INST_OID = ? ");
				prep.setString(1, IPTAL);
				prep.setString(2, instructionOid);
				prep.executeUpdate();
			}
			
			
			// Add multiple BalanceLog
			if(!multipleBalanceLogSP.isEmpty()) {
				multipleBalanceLogSP.setServiceName(MksServiceEnum.INST_ADD_MULTIPLE_BALANCE_LOG);
				ServiceExecuter.execute(multipleBalanceLogSP);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			JdbcUtil.closeAll(conn, prep, result);
		}
		
		return outSp;
	}

	/**
	 * Sadece Talimatı İptal Edip bekleyen talimatları güncellemeyen süreç.
	 * 
	 * @author vdogan
	 * @param cancelType,instruction
	 * @return String
	 * @throws Exception
	 */
	@MksService(serviceName = MksServiceEnum.MKK_INST_CANCEL_ONLY_INSTRUCTION)
	public SP cancelOnlyInstruction(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();
		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;

			// inSP Related Information
			String instructionOid = inSp.getAsString("MKK_INST_CANCEL_OID");
			String cancelType = inSp.getAsString("MKK_INST_CANCEL_TYPE");
			String msgIdOid = inSp.getAsString("MKK_INST_MSG_ID_OID");

			outSp.put("MESSAGE_OID", msgIdOid);

			// Önce Talimatı Bulalım
			query = session.createQuery("select ins from Instruction ins where ins.objid =:objid");
			query.setParameter("objid", instructionOid);
			List<?> list = query.list();

			BigDecimal execAmount = null;

			Instruction instruction = null;
			if (!list.isEmpty()) {
				instruction = (Instruction) list.get(0);
				execAmount = instruction.getAmount().subtract(instruction.getRemainder());
			}
			else {
				throw new KSPException(TM260_errorCode, "Böyle Bir Talimat Kaydı Yoktur.İşlem Başarısız");
			}

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(instruction);
				session.refresh(instruction);
			}
			catch (HibernateException e) {
				throw new KSPException(M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}

			if (cancelType.equals(KALAN_IPTAL)) {
				// Kalanı İptal İse
				instruction.setInstStatWithLog(msgIdOid, KALAN_IPTAL);
				instruction.setRelatedMessageIdOid(msgIdOid);
				session.update(instruction);
				session.flush();
			}
			else if (execAmount.compareTo(new BigDecimal("0")) == 0) {
				// Tümü İptal ve Gerçekleşme Olmamıştır
				instruction.setInstStatWithLog(msgIdOid, TUMU_IPTAL);
				instruction.setRelatedMessageIdOid(msgIdOid);
				session.update(instruction);
				session.flush();
			}
			else {
				MkkLogger.log(MkkLevel.WARN, "Talimat Objid : " + instructionOid + " iptal edilmemistir.");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return outSp;
	}

}