package tr.com.mkk.ksp.mutualfund.tvs;

import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.MutualFund)
public class YFWS {

	@MksService(serviceName = MksServiceEnum.YF_WS_HANDLER)
	public SP dispatch(SP spIn) throws KSPException {

		String reference = spIn.getAsXString(new String[] { "SENDER_REFERENCE", "SENDER_REF" });

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi başladı.");

		try {

			String purpose = spIn.getAsString(MutualFundConstants.LBL_PURPOSE);

			if (purpose.equals(MutualFundConstants.PURPOSE_SHARE_DECREASE) || purpose.equals(MutualFundConstants.PURPOSE_SHARE_INCREASE)) {
				spIn.setServiceName(MksServiceEnum.SERVICE_YF22WS_PROCESS_MESSAGE);
				ServiceExecuter.executeInNewTx(spIn);
			}
			else if (purpose.equals(MutualFundConstants.PURPOSE_INSERT_MUT_FUND) || purpose.equals(MutualFundConstants.PURPOSE_DELETE_MUT_FUND)) {
				spIn.setServiceName(MksServiceEnum.SERVICE_PR14WS_PROCESS_MESSAGE);
				ServiceExecuter.executeInNewTx(spIn);
			}
			else if (purpose.equals(KSPConstants.PURPOSE_TEFASP_PUT_BLOCKAGE) || purpose.equals(KSPConstants.PURPOSE_TEFASP_ISSUER_PUT_BLOCKAGE)) {
				spIn.setServiceName(MksServiceEnum.SERVICE_YF28WS_PROCESS_MESSAGE);
				ServiceExecuter.executeInNewTx(spIn);
			}
			else if (purpose.equals(KSPConstants.PURPOSE_TEFASP_CANCEL_BLOCKAGE)
					|| purpose.equals(KSPConstants.PURPOSE_TEFASP_ISSUER_CANCEL_BLOCKAGE)) {
				spIn.setServiceName(MksServiceEnum.SERVICE_YF30WS_PROCESS_MESSAGE);
				ServiceExecuter.executeInNewTx(spIn);
			}
			else if (purpose.equals(KSPConstants.PURPOSE_TEFASP_REALIZE_MF_TRANSFER)
					|| purpose.equals(KSPConstants.PURPOSE_TEFASP_REALIZE_PGF_TRANSFER)) {
				spIn.setServiceName(MksServiceEnum.SERVICE_YF32WS_PROCESS_MESSAGE);
				ServiceExecuter.executeInNewTx(spIn);
			}
			else if (purpose.equals(MutualFundConstants.PURPOSE_TEFASP_ACCOUNT_CONTROL)) {
				spIn.setServiceName(MksServiceEnum.SERVICE_YF34WS_PROCESS_MESSAGE);
				ServiceExecuter.executeInNewTx(spIn);
			}
			else if (purpose.equals(MutualFundConstants.PURPOSE_TEFASP_MEMBER_NOTIFY)) {
				spIn.setServiceName(MksServiceEnum.SERVICE_YF40WS_PROCESS_MESSAGE);
				ServiceExecuter.executeInNewTx(spIn);
			}
			else if (purpose.equals(MutualFundConstants.PURPOSE_TEFASP_SECURITIES_NOTIFY)) {
				spIn.setServiceName(MksServiceEnum.SERVICE_YF42WS_PROCESS_MESSAGE);
				ServiceExecuter.executeInNewTx(spIn);
			}
			else if (purpose.equals(MutualFundConstants.PURPOSE_YF48_YF_TRADE_CSV)) {
				spIn.setServiceName(MksServiceEnum.SERVICE_YF48WS_PROCESS_MESSAGE);
				ServiceExecuter.executeInNewTx(spIn);
			}
			else
				MkkLogger.log(MkkLevel.FATAL, "YF_WS_HANDLER >> Uygun Mesaj Fonk Blunumadi!! SenderReference : " + reference + ", Purpose : " + purpose);

			MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi bitti.");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "SENDER_REFERENCE: " + reference + " için WS işlemi hatali bitti.", e);
		}

		return null;
	}
}