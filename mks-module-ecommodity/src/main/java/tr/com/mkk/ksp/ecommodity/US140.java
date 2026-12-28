package tr.com.mkk.ksp.ecommodity;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECTuribTransaction;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Ecommodity)
public class US140 implements KSPConstants, USConstants {

	@MksService(serviceName = MksServiceEnum.ELUS_US140_MAKE_NEW_BLOCKAGE)
	public SP makeNewBlockage(SP spIn) throws KSPException {
		String orderID = spIn.getAsString("ORDER_ID");
		try {
			if (isOrderIDExists(orderID))
				throw new KSPException(ErrorConstants.M031_errorCode, "Aynı emir numarasına ait sistemde kayıt olmamalıdır.");

			String memberID = spIn.getAsString("MEMBER_ID");
			String accountNo = spIn.getAsString("ACCOUNT_NO");
			String isin = spIn.getAsString("ISIN");
			BigDecimal amount = spIn.get("AMOUNT").toBigDecimal();

			String settlementDate = MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseAsDate(orderID.substring(0, 6), MKKDateTimeFormat.MKKDate_ShortYear));

			String userType = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE);
			String messageOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			// Validate Member
			String memberOid = USUtil.validateMember(userType, memberID, ELUS, PURPOSE_ELUS_US140_NEW_BLOCKAGE, MICS_ELUS, SENDER);
			
			// Validate Account
			String accountOid = USUtil.validateAccount(userType, ELUS, PURPOSE_ELUS_US140_NEW_BLOCKAGE, memberID, accountNo, SENDER);

			// Validate Isin
			String isinMicOid = USUtil.validateISIN(isin, MICS_ELUS, userType, ELUS, PURPOSE_ELUS_US140_NEW_BLOCKAGE);

			String addDefCodeOid = USUtil.getAddDefCodeOid(KSPConstants.EK_TANIM_ACIK);
			
			SP instSP = USUtil.createInstruction(
			        USUtil.getTalimatID(),
			        "1",
			        USUtil.findInstructionCode(KSPConstants.ELUS_TURIB_BLOKAJ_TALIMATI).getAsString("MKK_INST_CODE_OID"),
			        new MKKDateTime(true).toDateString(),
			        addDefCodeOid,
			        KSPConstants.ANLIK,
			        new MKKDateTime(false).toTimeString(),
			        amount,
			        amount,
			        new MKKDateTime(true).toDateString(),
			        new MKKDateTime(0, 0, 0, 0).toTimeString(),
			        new MKKDateTime(true).toDateString(),
			        new MKKDateTime(23, 59, 0, 0).toTimeString(),
			        KSPConstants.HAYIR,
			        new BigDecimal(KSPConstants.TALIMAT_ONCELIK_BES),
			        memberOid,
			        memberOid,
			        accountOid,
			        accountOid,
			        isinMicOid,
			        USUtil.getSubAccountFromCode(KSPConstants.SERBEST),
			        USUtil.getSubAccountFromCode(KSPConstants.TURIB_BLOKAJ),
			        BigDecimal.ONE,
			        BigDecimal.ONE,
			        messageOid);

			ECTuribTransaction turibTransaction = new ECTuribTransaction();
			turibTransaction.setOrderID(orderID);
			turibTransaction.setSettlementDate(settlementDate);
			turibTransaction.setMbrIdOid(memberOid);
			turibTransaction.setCsdAccIdOid(accountOid);
			turibTransaction.setIsinMicOid(isinMicOid);
			turibTransaction.setAddDefCodeOid(addDefCodeOid);
			turibTransaction.setAmount(amount);
			turibTransaction.setOpType(USConstants.OP_TYPE_NEW);
			turibTransaction.setInstOid(instSP.getAsString("MKK_INST_OID"));

			Session session = HibernateUtil.getSession();
			session.save(turibTransaction);
			session.flush();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "makeNewBlockage [ " + orderID + " ] Hata olustu >> " + e.getMessage());
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.ELUS_US140_MAKE_CANCEL_BLOCKAGE)
	public SP makeCancelBlockage(SP spIn) throws KSPException {
		String orderID = spIn.getAsString("ORDER_ID");
		try {
			String cancelType = spIn.getAsString("CANCEL_TYPE");
			String cancelDesc = spIn.getAsString("CANCEL_DESC");
			BigDecimal amount = spIn.get("AMOUNT").toBigDecimal();

			String settlementDate = MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseAsDate(orderID.substring(0, 6), MKKDateTimeFormat.MKKDate_ShortYear));
			String messageOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);

			BigDecimal totalBlockageAmount = BigDecimal.ZERO;
			BigDecimal totalCancelAmount = BigDecimal.ZERO;
			ECTuribTransaction blockageTransaction = null;
			List<ECTuribTransaction> turibTransactionList = USUtil.getTuribNewTransaction(orderID);
			for (ECTuribTransaction turibTransaction : turibTransactionList) {
				if (turibTransaction.getOpType().equals(USConstants.OP_TYPE_NEW)) {
					totalBlockageAmount = totalBlockageAmount.add(turibTransaction.getAmount());
					blockageTransaction = turibTransaction;
				}
				else
					totalCancelAmount = totalCancelAmount.add(turibTransaction.getAmount());
			}

			if (blockageTransaction == null)
				throw new KSPException(ErrorConstants.US91_errorCode, "İptal edilmek istenen işlem bulunamadı.");

			if (totalBlockageAmount.subtract(totalCancelAmount).compareTo(amount) < 0)
				throw new KSPException(ErrorConstants.US92_errorCode, "İptal edilmek istenen tutar blokaj tutarından büyük olamaz.");

			SP instSP = USUtil.createInstruction(
			        USUtil.getTalimatID(),
			        "1",
			        USUtil.findInstructionCode(KSPConstants.ELUS_TURIB_BLOKAJ_IPTAL_TALIMATI).getAsString("MKK_INST_CODE_OID"),
			        new MKKDateTime(true).toDateString(),
			        blockageTransaction.getAddDefCodeOid(),
			        KSPConstants.ANLIK,
			        new MKKDateTime(false).toTimeString(),
			        amount,
			        amount,
			        new MKKDateTime(true).toDateString(),
			        new MKKDateTime(0, 0, 0, 0).toTimeString(),
			        new MKKDateTime(true).toDateString(),
			        new MKKDateTime(23, 59, 0, 0).toTimeString(),
			        KSPConstants.HAYIR,
			        new BigDecimal(KSPConstants.TALIMAT_ONCELIK_BES),
			        blockageTransaction.getMbrIdOid(),
			        blockageTransaction.getMbrIdOid(),
			        blockageTransaction.getCsdAccIdOid(),
			        blockageTransaction.getCsdAccIdOid(),
			        blockageTransaction.getIsinMicOid(),
			        USUtil.getSubAccountFromCode(KSPConstants.TURIB_BLOKAJ),
			        USUtil.getSubAccountFromCode(KSPConstants.SERBEST),
			        BigDecimal.ONE,
			        BigDecimal.ONE,
			        messageOid);

			ECTuribTransaction turibTransaction = new ECTuribTransaction();
			turibTransaction.setOrderID(orderID);
			turibTransaction.setSettlementDate(settlementDate);
			turibTransaction.setMbrIdOid(blockageTransaction.getMbrIdOid());
			turibTransaction.setCsdAccIdOid(blockageTransaction.getCsdAccIdOid());
			turibTransaction.setIsinMicOid(blockageTransaction.getIsinMicOid());
			turibTransaction.setAddDefCodeOid(blockageTransaction.getAddDefCodeOid());
			turibTransaction.setAmount(amount);
			turibTransaction.setOpType(USConstants.OP_TYPE_CANCEL);
			turibTransaction.setInstOid(instSP.getAsString("MKK_INST_OID"));
			turibTransaction.setCancelType(cancelType);
			turibTransaction.setCancelDesc(cancelDesc);

			Session session = HibernateUtil.getSession();
			session.save(turibTransaction);
			session.flush();

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.INSTRUCTION_UPDATE_ENTRY_WH_NEW_INST_OID);
			serviceSP.put("INST_OID", blockageTransaction.getInstOid());
			serviceSP.put("NEW_INST_OID", turibTransaction.getInstOid());
			serviceSP.put("TYPE", KSPConstants.INST_CODE_TYPE_CANCEL);

			ServiceExecuter.execute(serviceSP);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "makeCancelBlockage [ " + orderID + " ] Hata olustu >> " + e.getMessage());
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	private static boolean isOrderIDExists(String orderID) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select 1 from ECTuribTransaction where orderID = :orderID");
			query.setParameter("orderID", orderID);

			return query.iterate().hasNext();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}
}