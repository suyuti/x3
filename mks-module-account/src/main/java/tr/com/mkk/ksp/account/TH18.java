package tr.com.mkk.ksp.account;

import java.util.Iterator;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.internal.AddressUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.account.orm.TempAccsInMbr;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.account.orm.TempInvestor;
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
public class TH18 implements KSPConstants, ErrorConstants {

	/**
	 * Onaylanmış hesap-kimlik eşleştirme iptal geçerlilik kontrolünü yapar.
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void matchingConfirmCancelValidator(SP spin) throws KSPException {
	}

	/**
	 * Onaylanmış hesap-kimlik eşleştirme bilgilerini iptal eder.
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_MATCHING_CONFIRM_CANCEL, validatorMethod = "matchingConfirmCancelValidator")
	public SP processOrder_MATCHING_CONFIRM_CANCEL(SP spBag) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			String mbrId = spBag.get("MEMBER_ID").toString();
			String accNo = spBag.get("ACC_NO").toString();
			String msgOID = spBag.getAsString("MESSAGE_OID");

			Account account = AccountUtil.getAccount(mbrId, accNo, false);
			if (account == null || AccountUtil.hasAccInvestors(mbrId, accNo)) {// kayıt
																				// yok
																				// veya
																				// var
																				// ama
																				// eşleşmiş
				throw new KSPException(TM91_errorCode,
						"ACCS_IN_MBRS Listesinde Üye kodu ve Hesap no’ya ait durumu “Eşleşmemiş” olan bir kayıt olmalıdır.");
			}
			if (account.getAccType().equals(HESAP_TIPI_HAMILINE)) {
				throw new KSPException(TM100_errorCode, "Hesap tipi hamiline olmamalıdır.");
			}
			TempAccsInMbr tempAccsInMbr = AccountUtil.getTempAccInMbr(mbrId, accNo, ESLESME_ONAY);
			if (tempAccsInMbr == null) {
				throw new KSPException(TM101_errorCode,
						"Üyekodu + Hesap no ya ait EŞLEŞME BEKLEYEN HESAP listesindeki kaydın statusü “ON-Onay” olmalıdır.");
			}

			AccsInMbr aim = account.getAccsInMbrs();

			account.setAccDormantStat(HESAP_HAREKETSIZ_KIMLIKSIZ_HESAP);
			AccountUtil.createAccDormantStatUpdateLog(msgOID, aim, account.getAccDormantStat(), HESAP_HAREKETSIZ_KIMLIKSIZ_HESAP,
					AccountConstants.ACC_LOG_OP_TH18);

			if (NORMAL_ISLEM_YAPABILIR.equals(account.getAccBannedStat())) {
				AccountUtil.createAccBanStatUpdateLog(msgOID, aim, account.getAccBannedStat(), KIMLIKSIZ, AccountConstants.ACC_LOG_OP_TH18);
				account.setAccBannedStat(KIMLIKSIZ);
			}
			session.update(account);

			TH13.controlAccDependency(account.getObjid(), account.getOpeningDate(), mbrId, accNo);

			// kimlik durumlarını , adresleri sil
			Iterator iterInv = AccountUtil.getTempInvestors(tempAccsInMbr).iterator();
			while (iterInv.hasNext()) {
				TempInvestor tempInvestor = (TempInvestor) iterInv.next();
				Iterator iterAdd = AddressUtil.getAddresses(tempInvestor).iterator();
				while (iterAdd.hasNext()) {// MAX 2
					TempAddress tempAddress = (TempAddress) iterAdd.next();
					tempAddress.setRecordStatus(STATUS_DELETED);
					session.update(tempAddress);
				}
				tempInvestor.setRecordStatus(STATUS_DELETED);
				session.update(tempInvestor);
			}
			// üye hesap kaydını sil
			tempAccsInMbr.setRecordStatus(STATUS_DELETED);
			session.update(tempAccsInMbr);

			spBag.put("ERROR_CODE", _0000_errorCode);
			spBag.put("TYPE", KSPConstants.HESAP);
			spBag.put("PURPOSE", AccountConstants.PURPOSE_MATCHING_CONFIRM_CANCEL);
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

}