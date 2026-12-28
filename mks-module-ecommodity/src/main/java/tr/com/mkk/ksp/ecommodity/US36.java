package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AK_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_STATUS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECOpTransaction;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationEntry;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Ecommodity)
public class US36 implements KSPConstants, USConstants {

	String localDateStr = new MKKDateTime(true).toDateString();
	String localTimeStr = new MKKDateTime(false).toTimeString();
	String localTimeOfStr1 = new MKKDateTime(0, 0, 0, 0).toTimeString();
	String localTimeOfStr2 = new MKKDateTime(23, 59, 0, 0).toTimeString();
	/**
	 * US36 ekranından onaylanan kayıtların işlemleri yapılır.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ELUS_US36_ACCEPT)
	public SP accept(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			String ldMbrId = spIn.getAsString(PARAM_KEY_LD_MBR_ID);
			String akMbrId = spIn.getAsString(PARAM_KEY_AK_MBR_ID);
			String accNo = spIn.getAsString(PARAM_KEY_ACC_NO);
			String refNo = spIn.getAsString(PARAM_KEY_REF_NO);
			String isin = spIn.getAsString(PARAM_KEY_ISIN);
			String userCode = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER);
			String userType = USUtil.getDefinedUser(userCode).getAsString(KSPParameterConstants.PARAM_KEY_USER_TYPE);
			String opStat = spIn.getAsString(PARAM_KEY_OP_STAT);
			String addDefOid = "";

			ECOperationEntry opEntry = USUtil.getOperationEntryByRefNo(refNo, OP_TYPE_CANCEL);
			SP invSP = null;
			if (opEntry != null)
				invSP = USUtil.getElusInvestorInfo(new SP()
				        .put(MERNIS_TAXNO, opEntry.getDepositMernisTaxNo() != null ? opEntry.getDepositMernisTaxNo() : "")
				        .put(MEMBER_ID, akMbrId)
				        .put(ACC_NO, accNo));

			/**
			 * İşlem yapılan kayıt locklanır.
			 */
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(opEntry);
				session.refresh(opEntry);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Kayıt başka bir kullanıcı tarafından kullanılmakta.");
			}
			/**
			 * Yetki Kontrolü yapılır. Hata Kodu : MY004
			 */
			USUtil.accessControlAskForPrivilage(userCode, KSPConstants.ELUS, PURPOSE_ELUS_US36_ACCEPT_AK, akMbrId, null);
			if (opEntry != null) {
				spIn.put(CUSTODY_TYPE, opEntry.getCustodyType());
				spIn.put(REASON, opEntry.getReason().getObjid());
				spIn.put(TITLE, USUtil.getAccountTitle(akMbrId, accNo));
			}

			if (StringUtils.equals(USConstants.GIRIS, opStat)) {

				/**
				 * Kaydın durumu GR olmalıdır. Hata Kodu : US30
				 */
				if (opEntry != null && !StringUtils.equals(USConstants.GIRIS, opEntry.getOpStat()))
					throw new KSPException(ErrorConstants.US30_errorCode, "Kaydın durumu GR olmalıdır.");

				/**
				 * Lisanslı depo işletmesinin üye statüsü kapalı olmamalıdır. Hata Kodu: US28
				 */
				String ldMbrOid = USUtil.call_ACCOUNT_GET_MEMBER(ldMbrId, "", "").getAsString(PARAM_KEY_MBR_OID);
				String ldMbrStat = USUtil.call_ACCOUNT_GET_MEMBER("", ldMbrOid, "").getAsString(PARAM_KEY_MBR_STATUS_CODE);
				if (StringUtils.equals(MEMBER_STATUS_CLOSED, ldMbrStat))
					throw new KSPException(ErrorConstants.US28_errorCode, "Lisanslı depo işletmesinin üye statüsü kapalı olmamalıdır.");

				// US37 Şube işlem durumu aktif veya ihraç yapamaz olabilir, pasif olamaz !
				USUtil.checkBranchForCancel(ldMbrId, opEntry.getEcBranch().getBranchCode());

				/**
				 * Aracı kurum geçerlilik kontrolü yapılır. (OR44)
				 */
				String akMbrOid = USUtil.validateMember(userType, akMbrId, ELUS, PURPOSE_ELUS_US34_FIRST_ACCEPT_AK, MICS_ELUS, SENDER);

				/**
				 * Hesap geçerlilik kontrolü yapılır. (OR46)
				 */
				String accOid = USUtil.validateAccount(userType, ELUS, PURPOSE_ELUS_US34_FIRST_ACCEPT_AK, akMbrId, accNo, SENDER);

				/**
				 * ISIN Geçerlilik kontrolü yapılır. (OR40)
				 */
				String isinMicOid = USUtil.validateISIN(isin, MICS_ELUS, userType, ELUS, PURPOSE_ELUS_US36_ACCEPT_AK);

				SP isinSP = USUtil.getElusIsinDetail(isin, MICS_ELUS);

				ECOpTransaction opTransaction = session.get(ECOpTransaction.class,
						USUtil.getOpTransactionOid(opEntry.getObjid(), USConstants.OP_TYPE_CANCEL)
				                .getAsString(LIST, 0, OBJID));

				addDefOid = opTransaction.getAddDefCodeOid();
				String addDefCode = USUtil.getAddDefCodeFromOid(opTransaction.getAddDefCodeOid()).getAddDefCode();

				/**
				 * İptal adeti, üye+hesap+ISIN+aynen/mislen+Serbest alt hesaptaki bakiyeden küçük eşit olmalıdır. Hata Kodu : B065
				 */
				BigDecimal balance = USUtil.getBalanceByIsinAndCustodyType(accOid, isinMicOid, opEntry.getCustodyType(), KSPConstants.SERBEST,
				        opEntry.getEcBranch().getBranchCode(), isinSP.getAsString(US_COMM_TYPE_OID), addDefCode);
				BigDecimal cancelAmount = opEntry.getAmount();
				if (cancelAmount.compareTo(balance) > 0)
					throw new KSPException(ErrorConstants.B065_errorCode, "Bakiye Yetersiz!");

				SP spBalance = USUtil.getBalanceOrderedByAmount(accOid, isinMicOid, KSPConstants.SERBEST, opEntry.getEcBranch().getBranchCode(),
				        isinSP.getAsString(US_COMM_TYPE_OID), addDefCode);
				boolean amountCompleted = false;
				BigDecimal rowBalance = null;
				BigDecimal instAmount = null;
				String talimatId = USUtil.getTalimatID();
				SP addDefSp = new SP();
				SP addDefSpOut;
				BigDecimal talimatOncelikBes = new BigDecimal(TALIMAT_ONCELIK_BES);
				for (int i = 0; !amountCompleted && i < spBalance.getSize(PARAM_KEY_BALANCE); i++) {
					rowBalance = spBalance.get(PARAM_KEY_BALANCE, i, PARAM_KEY_AMOUNT).toBigDecimal();
					if (rowBalance.compareTo(cancelAmount) < 0) {
						instAmount = rowBalance;
						cancelAmount = cancelAmount.subtract(rowBalance);
					}
					else {
						instAmount = cancelAmount;
						amountCompleted = true;
					}
					String addDefCodeOid = spBalance.get(PARAM_KEY_BALANCE, i, PARAM_KEY_ADD_DEF_CODE_OID).toString();
					if (USConstants.AYNEN.equals(opEntry.getCustodyType())) {

						addDefSp.clear();
						addDefSp.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
						addDefSp.put(ADD_DEF_OID, addDefCodeOid);
						addDefSpOut = ServiceExecuter.execute(addDefSp);

						spIn.put(ADD_DEF_DESC, addDefSpOut.getAsString(ADD_DEF_DESC));
					}
					USUtil.createInstruction(
							talimatId,
							Integer.toString(i + 1),
					        USUtil.findInstructionCode(KSPConstants.ELUS_BLOKAJ_GIRIS_TALIMATI).getAsString(MKK_INST_CODE_OID),
					        localDateStr,
							addDefCodeOid,
							KSPConstants.ANLIK,
					        localTimeStr,
							instAmount,
							instAmount,
					        localDateStr,
					        localTimeOfStr1,
					        localDateStr,
					        localTimeOfStr2,
							KSPConstants.HAYIR,
					        talimatOncelikBes,
							akMbrOid,
							akMbrOid,
							accOid,
							accOid,
							isinMicOid,
							USUtil.getSubAccountFromCode(KSPConstants.SERBEST),
							USUtil.getSubAccountFromCode(KSPConstants.ELUS_BLOKE_ALT_HESABI),
					        BigDecimal.ONE,
					        BigDecimal.valueOf(i + 1),
					        spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
				}

				opEntry.setOpStat(USConstants.ONAY);
				opEntry.setInstId(talimatId);
				opEntry.setInstDate(new MKKDateTime().getDateTime());
				session.update(opEntry);
				USUtil.createOpStateLog(opEntry, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), USConstants.GIRIS, USConstants.ONAY);
			}
			else if (StringUtils.equals(USConstants.RED_GIRIS, opStat)) {
				/**
				 * Kaydın durumu RG olmalıdır. Hata Kodu : US31
				 */
				if (opEntry != null && !StringUtils.equals(USConstants.RED_GIRIS, opEntry.getOpStat()))
					throw new KSPException(ErrorConstants.US31_errorCode, "Kaydın durumu RG olmalıdır.");
				if (opEntry != null)
					opEntry.setOpStat(USConstants.RED_ONAY);
				session.update(opEntry);
				USUtil.createOpStateLog(opEntry, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), USConstants.RED_GIRIS, USConstants.RED_ONAY);

			}
			spIn.putAll(invSP);
			SP depoGunSayisiSP = null;
			if (opEntry != null) {
				try {
					depoGunSayisiSP = USUtil.getDepositDayCount(opEntry.getAmount(), opEntry.getCsdAccIdOid(), opEntry.getIsinMic().getObjid(),
						addDefOid, KSPConstants.SERBEST);
				}
				catch (Exception ex) {
					MkkLogger.log(MkkLevel.WARN, "ELUS_VERA_PROCEDURE Hata : " + Tools.stackTraceToString(ex));
					if (depoGunSayisiSP == null)
						depoGunSayisiSP = new SP();

					depoGunSayisiSP.put(TABLE, 0, "GUN", "0");
					depoGunSayisiSP.put(TABLE, 0, PARAM_KEY_AMOUNT, "0");
				}
				spIn.putAll(depoGunSayisiSP);
			}

			USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, "", false);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	/**
	 * US36 ekranından iptal edilen kayıtların işlemleri yapılır.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ELUS_US36_CANCEL)
	public SP cancel(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			String refNo = spIn.getAsString(PARAM_KEY_REF_NO);
			String userCode = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER);
			String opStat = spIn.getAsString(OP_STAT);
			String akMbrId = spIn.getAsString(PARAM_KEY_AK_MBR_ID);

			ECOperationEntry opEntry = USUtil.getOperationEntryByRefNo(refNo, OP_TYPE_CANCEL);

			/**
			 * İşlem yapılan kayıt locklanır.
			 */
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(opEntry);
				session.refresh(opEntry);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Kayıt başka bir kullanıcı tarafından kullanılmakta.");
			}

			/**
			 * Yetki Kontrolü yapılır. Hata Kodu : MY004
			 */
			USUtil.accessControlAskForPrivilage(userCode, KSPConstants.ELUS, PURPOSE_ELUS_US36_CANCEL_AK, akMbrId, null);

			if (StringUtils.equals(USConstants.GIRIS, opStat)) {
				/**
				 * Kaydın durumu GR olmalıdır. Hata Kodu : US30
				 */
				if (opEntry != null && !StringUtils.equals(USConstants.GIRIS, opEntry.getOpStat()))
					throw new KSPException(ErrorConstants.US30_errorCode, "Kaydın durumu GR olmalıdır.");
				if (opEntry != null)
					opEntry.setOpStat(USConstants.ILK_ONAY);
				USUtil.createOpStateLog(opEntry, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), USConstants.GIRIS, USConstants.ILK_ONAY);
			}
			else if (StringUtils.equals(USConstants.RED_GIRIS, opStat)) {
				/**
				 * Kaydın durumu RG olmalıdır. Hata Kodu : US31
				 */
				if (opEntry != null && !StringUtils.equals(USConstants.RED_GIRIS, opEntry.getOpStat()))
					throw new KSPException(ErrorConstants.US31_errorCode, "Kaydın durumu RG olmalıdır.");
				if (opEntry != null)
					opEntry.setOpStat(USConstants.ILK_ONAY);
				USUtil.createOpStateLog(opEntry, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), USConstants.RED_GIRIS, USConstants.ILK_ONAY);

			}
			else if (StringUtils.equals(USConstants.ONAY_ILK_RED, opStat)) {
				/**
				 * Kaydın durumu AG olmalıdır. Hata Kodu : US3
				 */
				if (opEntry != null && !StringUtils.equals(USConstants.ONAY_ILK_RED, opEntry.getOpStat()))
					throw new KSPException(ErrorConstants.US31_errorCode, "Kaydın durumu AG olmalıdır.");
				if (opEntry != null)
					opEntry.setOpStat(USConstants.ONAY);
				USUtil.createOpStateLog(opEntry, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), USConstants.ONAY_ILK_RED, USConstants.ONAY);
			}
			USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, "", false);
			session.update(opEntry);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	/**
	 * US36 ekranında ON durumundaki kayıtların ilk iptal işlemleri yapılır.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ELUS_US36_FIRST_REFUSE)
	public SP firstRefuse(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			String refNo = spIn.getAsString(PARAM_KEY_REF_NO);
			String userCode = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER);
			String akMbrId = spIn.getAsString(PARAM_KEY_AK_MBR_ID);
			ECOperationEntry opEntry = USUtil.getOperationEntryByRefNo(refNo, OP_TYPE_CANCEL);

			/**
			 * İşlem yapılan kayıt locklanır.
			 */
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(opEntry);
				session.refresh(opEntry);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Kayıt başka bir kullanıcı tarafından kullanılmakta.");
			}
			/**
			 * Yetki Kontrolü yapılır. Hata Kodu : MY004
			 */
			USUtil.accessControlAskForPrivilage(userCode, KSPConstants.ELUS, PURPOSE_ELUS_US36_FIRST_REFUSE_AK, akMbrId, null);

			/**
			 * Kaydın durumu ON olmalıdır. Hata Kodu : US32
			 */
			if (opEntry != null && !StringUtils.equals(USConstants.ONAY, opEntry.getOpStat()))
				throw new KSPException(ErrorConstants.US32_errorCode, "Kaydın durumu ON olmalıdır.");
			if (opEntry != null)
				opEntry.setOpStat(USConstants.ONAY_ILK_RED);
			USUtil.createOpStateLog(opEntry, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), USConstants.ONAY, USConstants.ONAY_ILK_RED);
			USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, "", false);
			session.update(opEntry);
			session.flush();

			if (USUtil.hasPrivilageForPurpose(userCode, akMbrId, KSPConstants.ELUS, USConstants.PURPOSE_ELUS_US36_REFUSE_AK)) {
				spIn.setServiceName(MksServiceEnum.ELUS_US36_REFUSE);
				ServiceExecuter.execute(spIn);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	/**
	 * US36 ekranında ON durumundaki kayıtların kabul ve iptal işlemleri yapılır.
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ELUS_US36_REFUSE)
	public SP refuseON(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			String refNo = spIn.getAsString(PARAM_KEY_REF_NO);
			String userCode = spIn.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER);
			String akMbrId = spIn.getAsString(PARAM_KEY_AK_MBR_ID);
			ECOperationEntry opEntry = USUtil.getOperationEntryByRefNo(refNo, OP_TYPE_CANCEL);

			/**
			 * İşlem yapılan kayıt locklanır.
			 */
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(opEntry);
				session.refresh(opEntry);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Kayıt başka bir kullanıcı tarafından kullanılmakta.");
			}
			/**
			 * Yetki Kontrolü yapılır. Hata Kodu : MY004
			 */
			USUtil.accessControlAskForPrivilage(userCode, KSPConstants.ELUS, PURPOSE_ELUS_US36_REFUSE_AK, akMbrId, null);

			/**
			 * Kaydın durumu AG olmalıdır. Hata Kodu : US3
			 */
			if (opEntry != null && !StringUtils.equals(USConstants.ONAY_ILK_RED, opEntry.getOpStat()))
				throw new KSPException(ErrorConstants.US31_errorCode, "Kaydın durumu AG olmalıdır.");
			SP instListSP = null;
			if (opEntry != null)
				instListSP = USUtil.findInstructionById(Long.parseLong(opEntry.getInstId()),
				        MKKDateTimeUtil.formatAsMKKDate(opEntry.getInstDate()));

			String talimatId = USUtil.getTalimatID();
			if (instListSP != null) {
				SP createEcTransaction = new SP();
				BigDecimal talimatOncelikBes = new BigDecimal(TALIMAT_ONCELIK_BES);
				for (int i = 0; i < instListSP.getSize(INST_TABLE); i++) {
					Instruction inst = session.get(Instruction.class, instListSP.getAsString(INST_TABLE, i, INST_OID));
					USUtil.createInstruction(
					        talimatId,
					        Integer.toString(i + 1),
					        USUtil.findInstructionCode(KSPConstants.ELUS_BLOKAJ_COZME_TALIMATI).getAsString(MKK_INST_CODE_OID),
					        localDateStr,
					        inst.getAddDefCodeOid(),
					        KSPConstants.ANLIK,
					        localTimeStr,
					        inst.getAmount(),
					        inst.getAmount(),
					        localDateStr,
					        localTimeOfStr1,
					        localDateStr,
					        localTimeOfStr2,
					        KSPConstants.HAYIR,
					        talimatOncelikBes,
					        inst.getMemberByToMbrIdOid(),
					        inst.getMemberByFromMbrIdOid(),
					        inst.getAccountByToCsdAccIdOid(),
					        inst.getAccountByFromCsdAccIdOid(),
					        inst.getIsinsMicOid(),
					        USUtil.getSubAccountFromCode(KSPConstants.ELUS_BLOKE_ALT_HESABI),
					        USUtil.getSubAccountFromCode(KSPConstants.SERBEST),
					        BigDecimal.ONE,
					        BigDecimal.valueOf(i + 1),
					        spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));

					createEcTransaction.clear();
					createEcTransaction.setServiceName(MksServiceEnum.SERVICE_ELUS_CREATE_EC_OP_TRANSACTIONS);
					createEcTransaction.put(PARAM_KEY_ADD_DEF_CODE_OID, inst.getAddDefCodeOid());
					createEcTransaction.put(PARAM_KEY_AMOUNT, inst.getAmount());
					createEcTransaction.put(ISIN_MIC_OID, inst.getIsinsMicOid());
					createEcTransaction.put(OP_STAT, USConstants.IPTAL);
					createEcTransaction.put(PARAM_KEY_REF_NO, refNo);
					ServiceExecuter.execute(createEcTransaction);

				}
			}
			if (opEntry != null) {
				opEntry.setOpStat(USConstants.ONAY_RED);
				opEntry.setInstId(talimatId);
				opEntry.setInstDate(new MKKDateTime().getDateTime());
			}
			session.update(opEntry);
			USUtil.createOpStateLog(opEntry, spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID), USConstants.ONAY_ILK_RED, USConstants.ONAY_RED);

			USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, "", false);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
}