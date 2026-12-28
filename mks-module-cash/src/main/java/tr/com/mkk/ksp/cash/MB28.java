package tr.com.mkk.ksp.cash;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.cash.internal.CashConstants;
import tr.com.mkk.ksp.cash.internal.CashUtil;
import tr.com.mkk.ksp.cash.orm.CorrBankAccBalanceInfos;
import tr.com.mkk.ksp.cash.orm.CorrBankAccount;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Cash)
public class MB28 {

	/**
	 * MB28 - Muhabir Banka Bakiye Bilgilerini Gönder Batch
	 * 
	 * @servicename CACHE_MB28_PROCESS_MESSAGE_INFORM_CORRBANKACC_BALANCE
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CACHE_MB28_PROCESS_MESSAGE_INFORM_CORRBANKACC_BALANCE)
	public SP processMessageInformCorrBankAccBalance(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();
		SP spNotif = new SP();
		SP spNotifMail = new SP();
		Currency curr = null;
		int k = 0;

		try {

			session = HibernateUtil.getSession();

			for (int i = 0; i < spIn.getSize("BALANCE_LIST"); i++) {

				try {

					spNotif.put("TYPE", KSPConstants.CASH);
					spNotif.put("PURPOSE", CashConstants.PURPOSE_INFORM_CORRBANK_ACC_BALANCE);
					spNotif.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
					spNotif.put("SENDER_MEMBER", spIn.getAsString("SENDER_MEMBER"));
					spNotif.put("SENDER_REFERENCE", spIn.getAsString("SENDER_REFERENCE"));
					spNotif.put("ORDER_INDEX", i);
					spNotif.put("MKK_ACCOUNTNO", spIn.getAsString("BALANCE_LIST", i, "MKK_ACCOUNTNO"));
					spNotif.put("TOTAL_BALANCE", spIn.getAsString("BALANCE_LIST", i, "TOTAL_BALANCE"));
					spNotif.put("CURRENCY_CODE", spIn.getAsString("BALANCE_LIST", i, "CURRENCY_CODE"));
					spNotif.put("BALANCE_DATE", spIn.getAsString("BALANCE_LIST", i, "BALANCE_DATE"));
					spNotif.put("BALANCE_TIME", spIn.getAsString("BALANCE_LIST", i, "BALANCE_TIME"));

					curr = new CurrencyModel().findByCurrencyCode(spIn.getAsString("BALANCE_LIST", i, "CURRENCY_CODE"));

					if (curr == null)
						throw new KSPException(ErrorConstants.MB039_errorCode, "Döviz Kodu Tanımlı Olmalıdır.");

					String corrBankBranchOid = CashUtil.getBranchOid(CashConstants.tvsBankCode, CashConstants.tvsBranchCode);
					CorrBankAccount corrBankAccount = CashUtil.getCorrBankAcc(corrBankBranchOid,
							spIn.getAsString("BALANCE_LIST", i, "MKK_ACCOUNTNO"));

					if (corrBankAccount == null)
						throw new KSPException(ErrorConstants.MB040_errorCode, "MKK Hesap Numarası Tanımlı Olmalıdır.");

					CorrBankAccBalanceInfos corrBankAccBalanceInf = new CorrBankAccBalanceInfos();
					corrBankAccBalanceInf.setCorrBankAccOid(corrBankAccount.getObjid());
					corrBankAccBalanceInf.setCurrCodeOid(curr.getObjid());
					corrBankAccBalanceInf.setTotalBalance(spIn.get("BALANCE_LIST", i, "TOTAL_BALANCE").toBigDecimal());
					corrBankAccBalanceInf.setBalanceDate(spIn.getAsString("BALANCE_LIST", i, "BALANCE_DATE"));
					corrBankAccBalanceInf.setBalanceTime(spIn.getAsString("BALANCE_LIST", i, "BALANCE_TIME"));
					corrBankAccBalanceInf.setMsgIdOid(spIn.getAsString("MESSAGE_OID"));

					session.save(corrBankAccBalanceInf);
					session.flush();

					CashUtil.makeNotification(ErrorConstants._0000_errorCode, spNotif);

					spNotifMail.put("BALANCE_LIST", k, "MKK_ACCOUNTNO", spIn.getAsString("BALANCE_LIST", i, "MKK_ACCOUNTNO"));
					spNotifMail.put("BALANCE_LIST", k, "TOTAL_BALANCE", spIn.getAsString("BALANCE_LIST", i, "TOTAL_BALANCE"));
					spNotifMail.put("BALANCE_LIST", k, "CURRENCY_CODE", spIn.getAsString("BALANCE_LIST", i, "CURRENCY_CODE"));
					spNotifMail.put("BALANCE_LIST", k, "BALANCE_DATE", spIn.getAsString("BALANCE_LIST", i, "BALANCE_DATE"));
					spNotifMail.put("BALANCE_LIST", k, "BALANCE_TIME", spIn.getAsString("BALANCE_LIST", i, "BALANCE_TIME"));
					k++;

				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
					CashUtil.makeNotification(((KSPException) e).getCode(), spNotif);
				}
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