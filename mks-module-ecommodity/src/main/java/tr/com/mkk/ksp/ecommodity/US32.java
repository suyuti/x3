package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FALSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_API;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRUE;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECOpTransaction;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationEntry;

@Component(name = MksComponent.Ecommodity)
public class US32 implements KSPConstants, USConstants {

	@MksService(serviceName = MksServiceEnum.ELUS_US32_CANCEL)
	public SP cancel(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			String ldMbrId = spIn.getAsString("LD_MBR_ID");
			String refNo = spIn.getAsString("REF_NO");
			String userCode = spIn.getAsString("SENDER");
			String branchCode = spIn.getAsString("BRANCH_CODE");

			USUtil.accessControlAskForPrivilage(userCode, KSPConstants.ELUS, PURPOSE_ELUS_US32_CANCEL, ldMbrId, null);

			SP mbrSp = USUtil.call_ACCOUNT_GET_MEMBER(ldMbrId, "", "");

			if (mbrSp.getAsString("MBR_CLASS_CODE").equals(KSPConstants.MBR_CLASS_EKK)
					&& !mbrSp.getAsString("MBR_STATUS_CODE").equals(KSPConstants.MEMBER_STATUS_ACTIVE))
				throw new KSPException(ErrorConstants.US50_errorCode, "İşlem yapmak istediğiniz üyenin statüsü 'Aktif' olmalıdır.");

			/**
			 * Kullanıcının şube bazında mesaj fonksiyonunda yetkisi olmalıdır. Hata Kodu : US36
			 */

			USUtil.hasUserBranchAuth(userCode, branchCode);

			/**
			 * Lisanslı depo işletmesinin üye statüsü kapalı olmamalıdır. Hata Kodu : US28
			 */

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
			 * Kaydın durumu IG olmalıdır. Hata Kodu : US29
			 */
			if (opEntry != null && !StringUtils.equals(USConstants.ILK_GIRIS, opEntry.getOpStat()))
				throw new KSPException(ErrorConstants.US29_errorCode, "Kaydın durumu IG olmalıdır.");

			if (opEntry != null)
				opEntry.setOpStat(USConstants.IPTAL);
			session.update(opEntry);
			USUtil.createOpStateLog(opEntry, spIn.getAsString("MESSAGE_OID"), USConstants.ILK_GIRIS, USConstants.IPTAL);
			USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, "", true);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.ELUS_US32_APPROVE)
	public SP approve(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			String ldMbrId = spIn.getAsString("LD_MBR_ID");
			String akMbrId = spIn.getAsString("AK_MBR_ID");
			String accNo = spIn.getAsString("ACC_NO");
			String refNo = spIn.getAsString("REF_NO");
			String isin = spIn.getAsString("ISIN");
			String userCode = spIn.getAsString("SENDER");
			String branchCode = spIn.getAsString("BRANCH_CODE");
			String custodyType = spIn.getAsString("CUSTODY_TYPE");
			String reason = spIn.getAsString("REASON");
			String userType = USUtil.getDefinedUser(userCode).getAsString("USER_TYPE");
			String addDefCode = spIn.getAsString("ADD_DEF_CODE");
			String fromApi = spIn.existsAndNotBlank(PARAM_KEY_FROM_API) ? spIn.getAsString(PARAM_KEY_FROM_API) : PARAM_KEY_FALSE;
			String accOid = null;

			if (!StringUtils.equals(fromApi, PARAM_KEY_TRUE))
				USUtil.accessControlAskForPrivilage(userCode, KSPConstants.ELUS, PURPOSE_ELUS_US32_APPROVE, ldMbrId,null);

			SP mbrSp = USUtil.call_ACCOUNT_GET_MEMBER(ldMbrId, "", "");

			if (mbrSp.getAsString("MBR_CLASS_CODE").equals(KSPConstants.MBR_CLASS_EKK)
					&& !mbrSp.getAsString("MBR_STATUS_CODE").equals(KSPConstants.MEMBER_STATUS_ACTIVE))
				throw new KSPException(ErrorConstants.US50_errorCode, "İşlem yapmak istediğiniz üyenin statüsü 'Aktif' olmalıdır.");

			USUtil.hasUserBranchAuth(userCode, branchCode);

			/**
			 * Lisanslı depo işletmesinin üye statüsü kapalı olmamalıdır. Hata Kodu : US28
			 */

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
			 * Kaydın durumu IG olmalıdır. Hata Kodu : US29
			 */
			if (opEntry != null && !StringUtils.equals(USConstants.ILK_GIRIS, opEntry.getOpStat()))
				throw new KSPException(ErrorConstants.US29_errorCode, "Kaydın durumu IG olmalıdır.");

			String ldMbrOid = USUtil.call_ACCOUNT_GET_MEMBER(ldMbrId, "", "").getAsString("MBR_OID");
			String ldMbrStat = USUtil.call_ACCOUNT_GET_MEMBER("", ldMbrOid, "").getAsString("MBR_STATUS_CODE");

			if (StringUtils.equals(MEMBER_STATUS_CLOSED, ldMbrStat))
				throw new KSPException(ErrorConstants.US28_errorCode, "Lisanslı depo işletmesinin üye statüsü kapalı olmamalıdır.");

			/**
			 * Aracı kurum geçerlilik kontrolü yapılır. (OR44)
			 */
			USUtil.validateMember(userType, akMbrId, ELUS, PURPOSE_ELUS_US32_APPROVE, MICS_ELUS, SENDER);

			/**
			 * ISIN Geçerlilik kontrolü yapılır. (OR40)
			 */
			String isinMicOid = USUtil.validateISIN(isin, MICS_ELUS, userType, ELUS, PURPOSE_ELUS_US32_APPROVE);

			/**
			 * Hesap geçerlilik kontrolü yapılır. (OR46)
			 */

			String ldhAccOid = USUtil.getMbrAccountByClass(ldMbrOid, KSPConstants.LISANSLI_DEPO_HAVUZ_HESABI).getAsString("ACC_OID");
			Account account = session.get(Account.class, ldhAccOid);
			String ldhAccNo = account.getAccsInMbrs().getMbrAccNo();

			if (!ldhAccNo.equals(accNo))
				accOid = USUtil.validateAccount(userType, ELUS, PURPOSE_ELUS_US32_APPROVE, akMbrId, accNo, SENDER);
			else
				accOid = ldhAccOid;

			ECOpTransaction opTransaction = session.get(ECOpTransaction.class,
					USUtil.getOpTransactionOid(opEntry.getObjid(), USConstants.OP_TYPE_CANCEL)
							.getAsString("LIST", 0, "OBJID"));

			/**
			 * Kıymet ELÜS olmalı ve ELÜS ISIN Detay bilgileri girilmiş olmalıdır. Hata Kodu : US38
			 */
			SP elusIsinSP = USUtil.getElusIsinDetail(isin, MICS_ELUS);
			if (!elusIsinSP.existsKey("ISIN_MIC_OID"))
				throw new KSPException(ErrorConstants.US38_errorCode, "Kıymet ELÜS olmalı ve ELÜS ISIN Detay bilgileri girilmiş olmalıdır.");

			/**
			 * İptal adeti, üye+hesap+ISIN+aynen/mislen+Serbest alt hesaptaki bakiyeden küçük eşit olmalıdır. Hata Kodu : B065
			 */
			if (!ldhAccNo.equals(accNo)) {
				BigDecimal balance = USUtil.getBalanceByIsinAndCustodyType(accOid, isinMicOid, opEntry.getCustodyType(), KSPConstants.SERBEST, branchCode,
						elusIsinSP.getAsString("COMM_TYPE_OID"), USUtil.getAddDefCodeFromOid(opTransaction.getAddDefCodeOid()).getAddDefCode());
				if (opEntry.getAmount().compareTo(balance) > 0)
					throw new KSPException(ErrorConstants.B065_errorCode, "Bakiye Yetersiz!");
			}
			/**
			 * İptal miktarı tanımlanmış olan işlem katlarından farklı olmamalıdır. Hata Kodu :US21
			 */
			USUtil.amountCoefficientValid(isin, MICS_ELUS, opEntry.getAmount(), OP_TYPE_CANCEL);

			/**
			 * ISIN+Şube kodu+depo no tutarlı olmalıdır. Hata Kodu : US35 Bu case'de depo yok.
			 */
			if (ldhAccNo.equals(accNo)) {
				String secAddDefOid = USUtil.getAddDefCodeOid(addDefCode);
				BigDecimal amount = opEntry.getAmount();

				opEntry.setOpStat(USConstants.KABUL_ONAY);
				opEntry.setDeliveredAmount(amount);
				session.update(opEntry);
				USUtil.createOpStateLog(opEntry, spIn.getAsString("MESSAGE_OID"), USConstants.ILK_GIRIS, USConstants.KABUL_ONAY);

				USUtil.createInstruction(
						USUtil.getTalimatID(), // Talimat ID
						Integer.toString(1), // Talimat Sıra Numarası
						USUtil.findInstructionCode(KSPConstants.ELUS_IPTAL_HAVUZ_CIKIS_TALIMATI).getAsString("MKK_INST_CODE_OID"), // Talimat Kodu
						new MKKDateTime(true).toDateString(), // Talimat Tarihi
						secAddDefOid, // secAddDefOid
						KSPConstants.ANLIK, // Talimat Durumu
						new MKKDateTime(false).toTimeString(), // instTime
						amount, // amount
						amount, // remainder
						new MKKDateTime(true).toDateString(), // startDate
						new MKKDateTime(0, 0, 0, 0).toTimeString(), // startTime
						new MKKDateTime(true).toDateString(), // endDate
						new MKKDateTime(23, 59, 0, 0).toTimeString(), // endTime
						KSPConstants.HAYIR, // pieced
						new BigDecimal(KSPConstants.TALIMAT_ONCELIK_BES), // priority
						ldMbrOid, // fromMemberOid
						"", // toMemberOid
						accOid, // fromAccountOid
						"", // toSubAccOid
						isinMicOid, // isinMicOid
						USUtil.getSubAccountFromCode(KSPConstants.SERBEST), // fromSubAccOid
						USUtil.getSubAccountFromCode(KSPConstants.SERBEST), // toSubAccOid
						new BigDecimal(1), // csdPriority
						new BigDecimal(1), // msgSeqNo
						spIn.getAsString("MESSAGE_OID")); // msgIdOid

				// ------------------------------------------------------------------------------------------------------
				// Şube kapasite güncelleme
				// ------------------------------------------------------------------------------------------------------

				USUtil.updateBranchStock(USUtil.getEcBranchCapacity(
				        USUtil.getBranchOid(branchCode, USUtil.call_ACCOUNT_GET_MEMBER(ldMbrId, "", "").getAsString("MBR_OID")).getAsString("BRANCH_OID"),
						opEntry.getIsinMic().getIsin().getDetClassCode()),
						opEntry.getIsinMic(),
						USUtil.getAddDefCodeOid(addDefCode),
						opEntry.getAmount(),
						USConstants.OP_TYPE_CANCEL);

				if (amount.compareTo(new BigDecimal(0)) <= 0) {
					throw new KSPException(ErrorConstants.US73_errorCode);
				}
				USUtil.updateEcTransactions(opEntry.getObjid(), USConstants.OP_TYPE_CANCEL, USConstants.ONAY, amount, true);
				spIn.remove(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID);
				spIn.put(KSPConstants.MESSAGE_PARAM_PURPOSE, PURPOSE_ELUS_US32_ACCEPT_LDH_NOTIF);
			}
			else {
				opEntry.setOpStat(USConstants.ILK_ONAY);
				session.update(opEntry);
				USUtil.createOpStateLog(opEntry, spIn.getAsString("MESSAGE_OID"), USConstants.ILK_GIRIS, USConstants.ILK_ONAY);

			}

			spIn.put("CUSTODY_TYPE", custodyType);
			spIn.put("REASON", reason.equals("CIP") ? "3" : "4");
			spIn.put("ISIN_DESC", opEntry.getIsinMic().getIsin().getIsinDesc());

			if (spIn.existsAndNotBlank("ADD_DEF_CODE") && null != new SecAdditionalDefModel().findByAddDefCode(spIn.getAsString("ADD_DEF_CODE")).getAddDefDesc())
				spIn.put("ADD_DEF_DESC", new SecAdditionalDefModel().findByAddDefCode(spIn.getAsString("ADD_DEF_CODE")).getAddDefDesc());

			USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, "", true);

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}
}