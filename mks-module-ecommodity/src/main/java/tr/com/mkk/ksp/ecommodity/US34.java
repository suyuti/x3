package tr.com.mkk.ksp.ecommodity;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECOpTransaction;
import tr.com.mkk.ksp.ecommodity.orm.ECOperationEntry;

@Component(name = MksComponent.Ecommodity)
public class US34 implements KSPConstants, USConstants {

	@MksService(serviceName = MksServiceEnum.ELUS_US34_FIRST_REFUSE)
	public SP firstRefuse(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			String refNo = spIn.getAsString("REF_NO");
			String userCode = spIn.getAsString("SENDER");
			String akMbrId = spIn.getAsString("AK_MBR_ID");
			/**
			 * Yetki Kontrolü yapılır. Hata Kodu : MY004
			 */
			USUtil.accessControlAskForPrivilage(userCode, KSPConstants.ELUS, PURPOSE_ELUS_US34_FIRST_REFUSE_AK, akMbrId, null);

			ECOperationEntry opEntry = USUtil.getOperationEntryByRefNo(refNo, OP_TYPE_CANCEL);
			if (opEntry == null)
				throw new KSPException(ErrorConstants.US72_errorCode, "Gönderilen bilgilere ait işlem yapılacak kayıt bulunamamıştır.");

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
			 * Kaydın durumu IO olmalıdır. Hata Kodu : US30
			 */
			if (!StringUtils.equals(USConstants.ILK_ONAY, opEntry.getOpStat()))
				throw new KSPException(ErrorConstants.US30_errorCode, "Kaydın durumu IO olmalıdır.");

			opEntry.setOpStat(USConstants.RED_GIRIS);
			session.update(opEntry);
			USUtil.createOpStateLog(opEntry, spIn.getAsString("MESSAGE_OID"), USConstants.ILK_ONAY, USConstants.RED_GIRIS);
			USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, "", false);
			session.flush();

			if (USUtil.hasPrivilageForPurpose(userCode, akMbrId, KSPConstants.ELUS, USConstants.PURPOSE_ELUS_US36_ACCEPT_AK)) {
				spIn.put("OP_STAT", USConstants.RED_GIRIS);
				spIn.setServiceName(MksServiceEnum.ELUS_US36_ACCEPT);
				ServiceExecuter.execute(spIn);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.ELUS_US34_FIRST_ACCEPT)
	public SP firstAccept(SP spIn) throws KSPException {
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
			String userType = USUtil.getDefinedUser(userCode).getAsString("USER_TYPE");

			/**
			 * Yetki Kontrolü yapılır. Hata Kodu : MY004
			 */
			USUtil.accessControlAskForPrivilage(userCode, KSPConstants.ELUS, PURPOSE_ELUS_US34_FIRST_ACCEPT_AK, akMbrId, null);

			/**
			 * Lisanslı depo işletmesinin üye statüsü kapalı olmamalıdır. Hata Kodu : US28
			 */

			ECOperationEntry opEntry = USUtil.getOperationEntryByRefNo(refNo, OP_TYPE_CANCEL);
			if (opEntry == null)
				throw new KSPException(ErrorConstants.US72_errorCode, "Gönderilen bilgilere ait işlem yapılacak kayıt bulunamamıştır.");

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
			 * Kaydın durumu IO olmalıdır. Hata Kodu : US30
			 */
			if (!StringUtils.equals(USConstants.ILK_ONAY, opEntry.getOpStat()))
				throw new KSPException(ErrorConstants.US30_errorCode, "Kaydın durumu IO olmalıdır.");

			String ldMbrOid = USUtil.call_ACCOUNT_GET_MEMBER(ldMbrId, "", "").getAsString("MBR_OID");
			String ldMbrStat = USUtil.call_ACCOUNT_GET_MEMBER("",ldMbrOid,"").getAsString("MBR_STATUS_CODE");
			
			if (StringUtils.equals(MEMBER_STATUS_CLOSED, ldMbrStat))
				throw new KSPException(ErrorConstants.US28_errorCode, "Lisanslı depo işletmesinin üye statüsü kapalı olmamalıdır.");

			// US37 Şube işlem durumu aktif veya ihraç yapamaz olabilir, pasif olamaz !
			USUtil.checkBranchForCancel(ldMbrId, branchCode);

			/**
			 * Aracı kurum geçerlilik kontrolü yapılır. (OR44)
			 */
			USUtil.validateMember(userType, akMbrId, ELUS, PURPOSE_ELUS_US34_FIRST_ACCEPT_AK, MICS_ELUS, SENDER);

			/**
			 * Hesap geçerlilik kontrolü yapılır. (OR46)
			 */
			String accOid = USUtil.validateAccount(userType, ELUS, PURPOSE_ELUS_US34_FIRST_ACCEPT_AK, akMbrId, accNo, SENDER);

			/**
			 * ISIN Geçerlilik kontrolü yapılır. (OR40)
			 */
			String isinMicOid = USUtil.validateISIN(isin, MICS_ELUS, userType, ELUS, PURPOSE_ELUS_US34_FIRST_ACCEPT_AK);

			/**
			 * Kıymet ELÜS olmalı ve ELÜS ISIN Detay bilgileri girilmiş olmalıdır. Hata Kodu : US38
			 */
			SP elusIsinSP = USUtil.getElusIsinDetail(isin, MICS_ELUS);
			if (!elusIsinSP.existsKey("ISIN_MIC_OID"))
				throw new KSPException(ErrorConstants.US38_errorCode, "Kıymet ELÜS olmalı ve ELÜS ISIN Detay bilgileri girilmiş olmalıdır.");

			ECOpTransaction opTransaction = session.get(ECOpTransaction.class,
					USUtil.getOpTransactionOid(opEntry.getObjid(), USConstants.OP_TYPE_CANCEL)
							.getAsString("LIST", 0, "OBJID"));

			/**
			 * İptal adeti, üye+hesap+ISIN+aynen/mislen+Serbest alt hesaptaki bakiyeden küçük eşit olmalıdır. Hata Kodu : B065
			 */
			BigDecimal balance = USUtil.getBalanceByIsinAndCustodyType(accOid, isinMicOid, opEntry.getCustodyType(), KSPConstants.SERBEST, branchCode,
					elusIsinSP.getAsString("COMM_TYPE_OID"), USUtil.getAddDefCodeFromOid(opTransaction.getAddDefCodeOid()).getAddDefCode());
			if (opEntry.getAmount().compareTo(balance) > 0)
				throw new KSPException(ErrorConstants.B065_errorCode, "Bakiye Yetersiz!");

			opEntry.setOpStat(USConstants.GIRIS);
			session.update(opEntry);
			USUtil.createOpStateLog(opEntry, spIn.getAsString("MESSAGE_OID"), USConstants.ILK_ONAY, USConstants.GIRIS);
			USUtil.makeNotification(spIn, "1", ErrorConstants._0000_errorCode, "", false);
			session.flush();

			if (USUtil.hasPrivilageForPurpose(userCode, akMbrId, KSPConstants.ELUS, USConstants.PURPOSE_ELUS_US36_ACCEPT_AK)) {
				spIn.put("OP_STAT", USConstants.GIRIS);
				spIn.setServiceName(MksServiceEnum.ELUS_US36_ACCEPT);
				ServiceExecuter.execute(spIn);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}
}