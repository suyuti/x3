package tr.com.mkk.ksp.ecommodity.oi;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Ecommodity)
public class US35WS {

	@OnlineService
	@MksService(serviceName = MksServiceEnum.ELUS_WS_APPROVE_REFUSE)
	public SP elusApproveRefuse(SP spIn) throws KSPException {
		try {
			String processType = spIn.getAsString("PROCESS_TYPE");
			String messagID = spIn.getAsString("MESSAGE_ID");

			SP returnSP = new SP();
			String logPrefix = "ELUS_WS_APPROVE_REFUSE : [ " + messagID + " ]";

			MkkLogger.log(MkkLevel.INFO, logPrefix + " : WS basladi.");

			try {
				switch (processType) {
				case USConstants.ONAY:
					spIn.setServiceName(MksServiceEnum.ELUS_US34_FIRST_ACCEPT);
					break;
				case USConstants.RED_ONAY:
					spIn.setServiceName(MksServiceEnum.ELUS_US34_FIRST_REFUSE);
					break;
				case USConstants.ONAY_IPTAL:
					spIn.setServiceName(MksServiceEnum.ELUS_US36_FIRST_REFUSE);
					break;
				default:
					throw new KSPException(ErrorConstants.US71_errorCode, "Tanımsız işlem türü. Geçerli işlem türleri : ON, RO, OI");
				}

				// Execute Service
				ServiceExecuter.executeInNewTx(spIn);

				MkkLogger.log(MkkLevel.INFO, logPrefix + " : WS bitti, islem basarili.");
			}
			catch (Exception e) {
				KSPException kspExc = new KSPException(e);
				returnSP.put("SYSTEM_ERROR_CODE", kspExc.getCode());
				returnSP.put("SYSTEM_ERROR_MESSAGE", kspExc.getMessage());

				MkkLogger.log(MkkLevel.WARN, logPrefix + " : WS bitti, islem hatali !", kspExc);
			}

			return returnSP;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}