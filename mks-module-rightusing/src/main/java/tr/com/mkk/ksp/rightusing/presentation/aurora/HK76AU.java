package tr.com.mkk.ksp.rightusing.presentation.aurora;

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
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;

public class HK76AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK76_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_HK76_NEW_JOINT_INFO);

			SP spin = new SP();
			spin.putAll(spOut);
			spin.put("REF_NO", inBag.get("REF_NO").toString());
			spin.put("MBR_ID", inBag.get("MBR_ID").toString());
			spin.put("ACC_NO", inBag.get("ACC_NO").toString());
			spin.put("SUB_ACC_CODE", inBag.get("SUB_ACC_CODE").toString());
			spin.put("ADD_DEF_CODE", inBag.get("ADD_DEF_CODE").toString());
			spin.put("ORDER_INDEX", 1);
			spin.setServiceName(MksServiceEnum.HK76_NEW_JOINT_INFO);
			spOut = ServiceExecuter.execute(spin);

			createScreenMessage(outBag, "İşlem başarılı bir şekilde gerçekleşmiştir.");
		}
		catch (KSPException kspe) {
			ExceptionHandler.throwCSException(kspe);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

}
