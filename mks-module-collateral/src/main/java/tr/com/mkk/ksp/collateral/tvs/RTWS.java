package tr.com.mkk.ksp.collateral.tvs;

import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Collateral)
public class RTWS {

	/**
	 * RT_WS_HANDLER
	 * 
	 * Gelen Purpose Bilgisine Göre WebServiceleri Yönlendirme İşlemini Yapması İçin Yazılmış Bir Servistir.
	 * 
	 * @author vdogan
	 * @ex-author aguner
	 * @param inSp
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.RT_WS_HANDLER)
	public SP dispatch(SP inSp) throws KSPException {

		String reference = inSp.getAsXString(new String[] { "SENDER_REFERENCE", "SENDER_REF" });

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi başladı.");

		try {

			String purpose = inSp.getAsString("PURPOSE");

			if (purpose.equals(CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY)) {
				RT10WS.processMessage(inSp);
			}

			else if (purpose.equals(CollateralConstants.RT12_PURPOSE_APPROVE)) {
				RT12WS.processMessage(inSp);
			}
			else if (purpose.equals(CollateralConstants.RT12_PURPOSE_CANCEL)) {
				RT12WS.processMessage(inSp);
			}
			else if (purpose.equals(CollateralConstants.RT12_PURPOSE_CORRECTION)) {
				RT12WS.processMessage(inSp);
			}
			else if (purpose.equals(CollateralConstants.RT14_PURPOSE_FIRST_ACCEPT)) {
				RT14WS.processMessage(inSp);
			}
			else if (purpose.equals(CollateralConstants.RT14_PURPOSE_FIRST_REFUSE)) {
				RT14WS.processMessage(inSp);
			}
			else if (purpose.equals(CollateralConstants.RT16_PURPOSE_ACCEPT)) {
				RT16WS.processMessage(inSp);
			}
			else if (purpose.equals(CollateralConstants.RT16_PURPOSE_REFUSE)) {
				RT16WS.processMessage(inSp);
			}
			else if (purpose.equals(CollateralConstants.RT16_PURPOSE_CORRECTION)) {
				RT16WS.processMessage(inSp);
			}
			else if (purpose.equals(CollateralConstants.RT20_PURPOSE_EXIT_ENTRY)) {
				RT20WS.processMessage(inSp);
			}
			else if (purpose.equals(CollateralConstants.RT22_PURPOSE_APPROVE)) {
				RT22WS.processMessage(inSp);
			}
			else if (purpose.equals(CollateralConstants.RT22_PURPOSE_CANCEL)) {
				RT22WS.processMessage(inSp);
			}
			else if (purpose.equals(CollateralConstants.RT22_PURPOSE_CORRECTION)) {
				RT22WS.processMessage(inSp);
			}
			else if (purpose.equals(CollateralConstants.RT24_PURPOSE_FIRST_ACCEPT)) {
				RT24WS.processMessage(inSp);
			}
			else if (purpose.equals(CollateralConstants.RT24_PURPOSE_FIRST_REFUSE)) {
				RT24WS.processMessage(inSp);
			}
			else if (purpose.equals(CollateralConstants.RT26_PURPOSE_ACCEPT)) {
				RT26WS.processMessage(inSp);
			}
			else if (purpose.equals(CollateralConstants.RT26_PURPOSE_REFUSE)) {
				RT26WS.processMessage(inSp);
			}
			else if (purpose.equals(CollateralConstants.RT26_PURPOSE_CORRECTION)) {
				RT26WS.processMessage(inSp);
			}
			else if (purpose.equals(CollateralConstants.RT40_PURPOSE_SELL_ENTRY)) {
				RT40WS.processMessage(inSp);
			}
			else if (purpose.equals(CollateralConstants.RT42_PURPOSE_APPROVE)) {
				RT42WS.processMessage(inSp);
			}
			else if (purpose.equals(CollateralConstants.RT42_PURPOSE_CANCEL)) {
				RT42WS.processMessage(inSp);
			}
			else if (purpose.equals(CollateralConstants.RT44_PURPOSE_SOLD_CANCEL)) {
				RT44WS.processMessage(inSp);
			}
			else if (purpose.equals(CollateralConstants.RT46_PURPOSE_ACCEPT)) {
				RT46WS.processMessage(inSp);
			}
			else if (purpose.equals(CollateralConstants.RT46_PURPOSE_REFUSE)) {
				RT46WS.processMessage(inSp);
			}
			else if (purpose.equals(CollateralConstants.RT48_INTERNAL_TRANSFER_OF_COLLATERAL)) {
				RT48WS.processMessage(inSp);
			}
			else if (purpose.equals(CollateralConstants.RT50_REQUEST_BACKUP_MBR_TRANSFER_OF_COLLATERAL)) {
				RT50WS.processMessage(inSp);
			}
			else
				throw new KSPException(ErrorConstants.M061_errorCode, "Unknown Purpose!.");

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "SENDER_REFERENCE: " + reference + " için WS işlemi hatali bitti.", e);
			ExceptionHandler.throwException(e);
		}

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi bitti.");

		return null;
	}
}