package tr.com.mkk.ksp.rightusing.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.rightusing.HK84;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;

public class HK84AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK84_PROCESS_SQUOUT_EXCEPTION)
 public static CSBag processSquOutException(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP spOut = new SP();
		String screenMessage = "";
		boolean recordSelected = false;
		int orderIndex = 0;

		try {

			SP spIn = new SP();
			String processType = inBag.get("PROCESS_TYPE").toString();

			SPUtil.copyCSBagIntoSP(inBag, spIn);

			if (processType.equals("LIST")) {

				SP outSp = HK84.listSquOutException(spIn);

				for (int i = 0; i < outSp.getSize("LIST"); i++) {

					outBag.put("LIST", i, "OBJID", outSp.get("LIST", i, "OBJID").toString());
					outBag.put("LIST", i, "RU_REFNO", outSp.get("LIST", i, "RU_REFNO").toString());
					outBag.put("LIST", i, "REGISTRY_NO", outSp.get("LIST", i, "REGISTRY_NO").toString());
					outBag.put("LIST", i, "OP_STAT", outSp.get("LIST", i, "OP_STAT").toString());
				}

			}
			else if (processType.equals("APPROVE")) {

				spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_APPROVE_SQUOUT_EXCEPTION);

				spIn.putAll(spOut);

				for (int i = 0; i < spIn.getSize("LIST"); i++) {

					if (spIn.getAsString("LIST", i, "SELECTED").equals("1")) {
						spIn.put("SQUOUTEXCLIST_OBJID", spIn.get("LIST", i, "OBJID"));
						spIn.put("ORDER_INDEX", orderIndex++);
						spOut = HK84.approveSquOutException(spIn);
						recordSelected = true;
					}
				}

				if (!recordSelected) {
					ExceptionHandler.throwCSException("Lütfen Kayıt Seçiniz.");
				}

				screenMessage = "İşleminiz " + spOut.getAsString("MESSAGE_ID") + " Referans Numarası ile kaydedilmiştir. \n";

			}
			else if (processType.equals("CANCEL")) {

				spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_CANCEL_SQUOUT_EXCEPTION);

				spIn.putAll(spOut);

				for (int i = 0; i < spIn.getSize("LIST"); i++) {

					if (spIn.getAsString("LIST", i, "SELECTED").equals("1")) {
						spIn.put("SQUOUTEXCLIST_OBJID", spIn.get("LIST", i, "OBJID"));
						spOut = HK84.cancelSquOutException(spIn);
						recordSelected = true;
					}
				}

				if (!recordSelected) {
					ExceptionHandler.throwCSException("Lütfen Kayıt Seçiniz.");
				}

				screenMessage = "İşleminiz " + spOut.getAsString("MESSAGE_ID") + " Referans Numarası ile kaydedilmiştir. \n";
			}

		}
		catch (Exception e) {
			handleException(e);
		}

		if (!screenMessage.equals("")) {
			createScreenMessage(outBag, screenMessage);
		}

		return outBag;
	}

}
