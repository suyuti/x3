package tr.com.mkk.ksp.management.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.management.internal.ManagementConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class KSMControlAU extends AuroraScreenUI {

	// MKK_MANAGEMENT_KSM_CONTROL
	@AuroraService(serviceName = AuroraServiceEnum.MKK_MANAGEMENT_KSM_CONTROL)
 public static CSBag ksmControl(CSBag inbag) throws CSException, KSPException {
		CSBag outbag = new CSBag();

		SP message = createMessage(inbag, KSPConstants.MANAGE, ManagementConstants.KSM_CONTROL_PURPOSE);
		SP spout = new SP();

		MkkLogger.log(MkkLevel.INFO, "MESSAGE ID:" + message.getAsString("MESSAGE_ID"));

		try {
			SPUtil.copyCSBagIntoSP(inbag, spout);
			spout.putAll(message);
			spout.setServiceName(MksServiceEnum.SERVICE_MANAGEMENT_KSM_CONTROL);
			SP resSp = ServiceExecuter.executeInNewTx(spout);
			if (resSp.existsKey("COUNT"))
				outbag.put("COUNT", resSp.getAsString("COUNT"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outbag;
	}
}
