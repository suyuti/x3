package tr.com.mkk.ksp.rightusing.tvs;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.RightUsing)
public class HKWS {

	@MksService(serviceName = MksServiceEnum.HK_WS_HANDLER)
	public SP dispatch(SP spIn) throws KSPException {
		String reference = spIn.getAsXString(new String[] { "SENDER_REFERENCE", "SENDER_REF" });

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi başladı.");

		String purpose = spIn.getAsString("PURPOSE");

		SP spOut = new SP();

		try {
			if (purpose.equals(RightUsingConstants.PURPOSE_HK24_NEW) || purpose.equals(RightUsingConstants.PURPOSE_HK24_APPROVE)
					|| purpose.equals(RightUsingConstants.PURPOSE_HK24_CANCEL) || purpose.equals(RightUsingConstants.PURPOSE_HK24_UPDATE)) {
				spIn.setServiceName(MksServiceEnum.HK24WS_PROCESS_MESSAGE);
				ServiceExecuter.executeInNewTx(spIn);
			}
			else if (purpose.equals(RightUsingConstants.PURPOSE_EARLY_DIVIDEND_REQUEST)) {
				spIn.setServiceName(MksServiceEnum.EARLY_DIVIDENT_REQUEST_PROCESS_MESSAGE);
				ServiceExecuter.executeInNewTx(spIn);
			}
			else if (purpose.equals(RightUsingConstants.PURPOSE_NEW_SEC_RU_WP_INVS_MT565NEWM)) {
				spIn.setServiceName(MksServiceEnum.HK24WS_MT565_PROCESS_MESSAGE);
				ServiceExecuter.executeInNewTx(spIn);
			}
			else {
				throw new KSPException(ErrorConstants.MF10_errorCode, "Çalıştırmak istediğiniz mesajın işlevi web service olarak tanımlanmamıştır");
			}
		}
		catch (KSPException e) {
			if (e.getCode().equals(ErrorConstants.MF10_errorCode) || purpose.equals(RightUsingConstants.PURPOSE_NEW_SEC_RU_WP_INVS_MT565NEWM)) {
				MkkLogger.log(MkkLevel.WARN, "SENDER_REFERENCE: " + reference + " için WS işlemi hatali bitti.", e);
				ExceptionHandler.throwException(e);
			}
			else
				MkkLogger.log(MkkLevel.WARN, "SENDER_REFERENCE: " + reference + " için WS işlemi hatali bitti.", e);
		}

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi bitti.");

		return spOut;
	}

	public static void default_validator(SP inSp) throws KSPException {
	}
}