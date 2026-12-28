package tr.com.mkk.ksp.account;

import java.math.BigDecimal;
import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockOptions;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.AccIdentityCancelEntry;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.AccountUpdate;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Onaylanmış hesap-kimlik eşleştirme işleminin iptali gerçekleştirilir.
 * 
 * @author fseyhan
 */
@Component(name = MksComponent.Account)
public class TH21 implements KSPConstants, ErrorConstants {

	/**
	 * Onaylanmış hesap-kimlik eşleştirme bilgilerini iptal eder.
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	public static SP cancelAccIdentityCancel(Account account, AccIdentityCancelEntry accIdentityEntry, String msgOID, String userCode,
			String senderMember) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			accIdentityEntry.setApFlag(AccountConstants.AP_FLAG_P);
			session.update(accIdentityEntry);

			AccIdentityCancelEntry accIdentityApprove = new AccIdentityCancelEntry();
			accIdentityApprove.setMsgIdOid(msgOID);
			accIdentityApprove.setApFlag(AccountConstants.AP_FLAG_A);
			accIdentityApprove.setCsdAccIdOid(account.getObjid());
			accIdentityApprove.setOpStat(AccountConstants.OP_STAT_IP);
			session.save(accIdentityApprove);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Onaylanmış hesap-kimlik eşleştirme bilgilerini iptal eder.
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CANCEL_ACCOUNT_IDENTITY_DISPATCHER)
	public SP dispatcher(SP spBag) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			String mbrId = spBag.get("MEMBER_ID").toString();
			String accNo = spBag.get("MBR_ACC_NO").toString();
			String processType = spBag.get("PROCESS_TYPE").toString();
			String channel = spBag.get("CHANNEL").toString();
			String msgFuncOid = spBag.get("MSG_FUNCTION_OID").toString();
			boolean isKontrolleriYapilmasin = spBag.getAsString("CONTROL_FLAG").equals("0") ? false : true;

			String objid = spBag.get("OBJID").toString();

			String msgOID = spBag.get("MESSAGE_OID").toString();
			String senderMember = spBag.get("SENDER_MEMBER").toString();
			String userCode = spBag.get("SENDER").toString();
			String purpose = spBag.get("PURPOSE").toString();
			String userType = spBag.get("SENDER_TYPE").toString();

			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, KSPConstants.MKK_CODE, KSPConstants.HESAP, purpose);
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Kullanıcının yetkisi olmalıdır.");
			}

			AccIdentityCancelEntry accIdentityEntry = session.get(AccIdentityCancelEntry.class, objid,
					LockOptions.UPGRADE.setTimeOut(LockOptions.NO_WAIT));
			if (!AccountConstants.OP_STAT_GR.equals(accIdentityEntry.getOpStat()))
				throw new KSPException(TM698_errorCode, "");

			Account account = AccountUtil.getAccount(mbrId, accNo, false);
			if (account == null) {// kayıt yok veya var ama eşleşmiş
				throw new KSPException(ErrorConstants.TM19_errorCode,
						"ACCS_IN_MBRS Listesinde Üye kodu ve Hesap no’ya ait durumu “Eşleşmemiş” olan bir kayıt olmalıdır.");
			}

			int identitySize = account.getAccountIdentities().size();
			if (identitySize == 0)
				throw new KSPException(ErrorConstants.TM19_errorCode, "");

			// Üye geçerlilik kontrolü yapılır. (Bk. OR44 Üye Geçerlilik
			// kontrolü)
			SP memberSP = new SP();
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			memberSP.put("MEMBER_ID", mbrId);
			memberSP.put("USER_TYPE", userType);
			memberSP.put("MSG_TYPE", KSPConstants.HESAP);
			memberSP.put("MSG_FUNCTION", purpose);
			memberSP.put("SEND_OR_RECEIVE", SENDER);
			ServiceExecuter.execute(memberSP);

			SP accSP = new SP();
			accSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			accSP.put("MEMBER_ID", mbrId);
			accSP.put("ACC_NO", accNo);
			accSP.put("USER_TYPE", userType);
			accSP.put("MSG_TYPE", KSPConstants.HESAP);
			accSP.put("MSG_FUNCTION", purpose);
			accSP.put("SEND_OR_RECEIVE", SENDER);
			ServiceExecuter.execute(accSP);

			if (account.getJointAcc().equals(MUSTEREK_HESAP)) {
				BigDecimal sumPartnerPct = new BigDecimal(0);
				BigDecimal HUNDRED_PERCENT = new BigDecimal(100);

				Iterator iterAccIden = account.getAccountIdentities().iterator();
				while (iterAccIden.hasNext()) {
					AccountIdentity ai = (AccountIdentity) iterAccIden.next();
					sumPartnerPct = sumPartnerPct.add(ai.getPartnerPct());
					Investor inv = ai.getInvestor();
					if (!isKontrolleriYapilmasin)
						if (INVESTOR_BANNED.equals(inv.getInvStat()))
							throw new KSPException(TM575_errorCode, "");
				}

				// Ortaklık payı toplamları 100 olmalıdır.
				if (account.getAccPartnershipType().equals(ORTAKLIK_TIPI_ORANSAL) && (sumPartnerPct.compareTo(HUNDRED_PERCENT) != 0))
					throw new KSPException(TM96_errorCode, "Ortaklık payı toplamları 100 olmalıdır.");
				// Ortaklık payları müşterek müteselsil hesaplar için 100
				// olmalıdır
				if (account.getAccPartnershipType().equals(ORTAKLIK_TIPI_MUTESELSIL)
						&& (sumPartnerPct.compareTo(HUNDRED_PERCENT.multiply(new BigDecimal(identitySize))) != 0))
					throw new KSPException(TM96_errorCode, "Ortaklık payları müşterek müteselsil hesaplar için 100 olmalıdır.");
			}

			if (!isKontrolleriYapilmasin) {
				TH20.controlAccDependency(account.getObjid(), account.getOpeningDate(), mbrId, accNo);
				if (IFLAS.equals(account.getAccBannedStat()))
					throw new KSPException(TM574_errorCode, "");
			}

			if (processType.equals(AccountConstants.PROCESS_TYPE_APPROVE)) {
				approveAccIdentityCancel(account, accIdentityEntry, msgOID, userCode, mbrId, accNo, senderMember, channel, msgFuncOid);
				if (!account.getVob().equals(HAYIR)) { // Make notification for VOB (PRT-16992)
					SP notifSP = new SP();
					notifSP.putAll(spBag);
					notifSP.put("ERROR_CODE", _0000_errorCode);
					notifSP.put("TYPE", KSPConstants.HESAP);
					notifSP.put("PURPOSE", AccountConstants.PURPOSE_VOB_CANCEL_IDENTITY);
					notifSP.remove("MSG_FUNCTION_OID");
					notifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
					try {
						ServiceExecuter.execute(notifSP);
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.WARN, null, e);
					}
				}
			}
			else
				cancelAccIdentityCancel(account, accIdentityEntry, msgOID, userCode, senderMember);

			// Notification
			spBag.put("ERROR_CODE", _0000_errorCode);
			spBag.put("TYPE", KSPConstants.HESAP);
			spBag.put("PURPOSE", purpose);
			spBag.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			try {
				ServiceExecuter.execute(spBag);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
			}

			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}

	/**
	 * Onaylanmış hesap-kimlik eşleştirme bilgilerini iptal eder.
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	public static SP approveAccIdentityCancel(Account account, AccIdentityCancelEntry accIdentityEntry, String msgOID, String userCode, String mbrId, String mbrAccNo,
			String senderMember, String channel, String msgFuncOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			accIdentityEntry.setApFlag(AccountConstants.AP_FLAG_P);
			session.update(accIdentityEntry);

			AccIdentityCancelEntry accIdentityApprove = new AccIdentityCancelEntry();
			accIdentityApprove.setMsgIdOid(msgOID);
			accIdentityApprove.setApFlag(AccountConstants.AP_FLAG_A);
			accIdentityApprove.setCsdAccIdOid(account.getObjid());
			accIdentityApprove.setOpStat(AccountConstants.OP_STAT_ON);
			session.save(accIdentityApprove);

			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", userCode);
			SP spOut = ServiceExecuter.execute(spService);
			String mbrUserOid = spOut.getAsString("USER_OID");

			AccsInMbr aim = account.getAccsInMbrs();
			aim.setTitle("");
			session.update(aim);

			Iterator iterAccIden = account.getAccountIdentities().iterator();
			while (iterAccIden.hasNext()) {
				AccountIdentity accIden = (AccountIdentity) iterAccIden.next();
				accIden.setRecordStatus(KSPConstants.STATUS_DELETED);
				accIden.setMsgIdOid(msgOID);

				AccountUpdate au = new AccountUpdate();
				au.setAccInMbr(aim);
				au.setMbrUserOid(mbrUserOid);
				au.setUpdatedMemberByMbrIdOid(AccountUtil.getMember(senderMember));
				au.setMsgIdOid(msgOID);
				au.setOperation(AccountUtil.getAccLogOperation(AccountConstants.ACC_LOG_OP_TH21));
				au.setOldInvestor(accIden.getInvestor());
				if (!StringUtils.equals(account.getAccBannedStat(), KSPConstants.KIMLIKSIZ)) {
					au.setOldAccBannedStat(account.getAccBannedStat());
					au.setNewAccBannedStat(KSPConstants.KIMLIKSIZ);
				}
				au.setOldAccDormantStat(account.getAccDormantStat());
				au.setNewAccDormantStat(HESAP_HAREKETSIZ_KIMLIKSIZ_HESAP);
				session.save(au);
			}

			if (!StringUtils.equals(account.getAccBannedStat(), KSPConstants.KIMLIKSIZ))
				account.setAccBannedStat(KSPConstants.KIMLIKSIZ);
			account.setAccDormantStat(HESAP_HAREKETSIZ_KIMLIKSIZ_HESAP);
			session.update(account);

			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

}