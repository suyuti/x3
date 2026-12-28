/*
 * Created on 23.Ağu.2005
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.management.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.XmlValidate;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;

public class XmlValidateAU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TEST_XML_VALIDATE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TEST_XML_VALIDATE)
 public static CSBag xmlValidate(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		String xmlMessage = inBag.get("MESSAGE").toString();

		String errorMsg = "";
		try {
			errorMsg = XmlValidate.xmlValidator(xmlMessage);
		}
		catch (Exception e) {
			handleException(e);
		}

		outBag.put("ERROR_MSG", errorMsg);

		return outBag;
	}
}