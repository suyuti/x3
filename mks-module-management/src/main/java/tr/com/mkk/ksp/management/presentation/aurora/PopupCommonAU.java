package tr.com.mkk.ksp.management.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;

public class PopupCommonAU {

	/**
	 * AURORA Service Name : MKK_COMMON_GET_TODAY
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_COMMON_GET_TODAY)
 public static CSBag getTodayStr(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		outBag.put("TODAY", new MKKDateTime(true).toDateString());

		return outBag;
	}
}