package tr.com.mkk.ksp.cash;

import tr.com.mkk.ksp.cash.internal.CashConstants;
import tr.com.mkk.ksp.cash.internal.CashUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;

@Component(name = MksComponent.Cash)
public class MB26 {

	/**
	 * @servicename CACH_MB26_REQUEST_CORRBANKACC_BALANCE MB26 - Muhabir Banka
	 *              Hesap Bakiye Bilgileri Batch İşlemi için Bildirim Atar
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CACH_MB26_REQUEST_CORRBANKACC_BALANCE)
	public SP requestCorrBankAccBalance(SP spIn) throws KSPException {

		spIn.put("TYPE", KSPConstants.CASH);
		spIn.put("PURPOSE", CashConstants.PURPOSE_REQUEST_CORRBANK_ACC_BALANCE);
		spIn.put("MSG_FUNCTION_OID", CashUtil.getDefinedMsgFuncOid(KSPConstants.CASH, CashConstants.PURPOSE_REQUEST_CORRBANK_ACC_BALANCE));

		CashUtil.makeNotification(ErrorConstants._0000_errorCode, spIn);

		spIn.put(KSPConstants.JOB_QUERY_SIZE, 1);

		return spIn;
	}

}