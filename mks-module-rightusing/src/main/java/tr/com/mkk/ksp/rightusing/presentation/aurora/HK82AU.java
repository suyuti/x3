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
import tr.com.mkk.ksp.rightusing.HK82;
import tr.com.mkk.ksp.rightusing.HK84;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class HK82AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK82_PROCESS_SQUOUT_EXCEPTION)
 public static CSBag processSquOutException(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		String screenMessage = "";
		boolean recordSelected = false;
		int orderIndex = 0;

		try {

			SP spIn = new SP();
			String processType = inBag.get("PROCESS_TYPE").toString();

			SPUtil.copyCSBagIntoSP(inBag, spIn);

			if (processType.equals("LIST")) {

				SP outSp = HK82.listSquOutException(spIn);

				for (int i = 0; i < outSp.getSize("LIST"); i++) {

					outBag.put("LIST", i, "OBJID", outSp.get("LIST", i, "OBJID").toString());
					outBag.put("LIST", i, "RU_REFNO", outSp.get("LIST", i, "RU_REFNO").toString());
					outBag.put("LIST", i, "REGISTRY_NO", outSp.get("LIST", i, "REGISTRY_NO").toString());
					outBag.put("LIST", i, "OP_STAT", outSp.get("LIST", i, "OP_STAT").toString());
				}

			}
			else if (processType.equals("ENTER")) {

				SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_ADD_SQUOUT_EXCEPTION);

				spIn.putAll(spOut);

				spOut = HK82.addSquOutException(spIn);

				// otomatik onay işlemi
				try {

					SP spAprv = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_APPROVE_SQUOUT_EXCEPTION);

					spAprv.put("SQUOUTEXCLIST_OBJID", spOut.getAsString("SQUOUTEXCLIST_OBJID"));
					spAprv.put("OP_STAT", KSPConstants.OP_STAT_GIRIS);
					spAprv.put("ORDER_INDEX", 1);
					spOut = HK84.approveSquOutException(spAprv);

				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
				}

				screenMessage = "İşleminiz " + spOut.getAsString("MESSAGE_ID") + " Referans Numarası ile kaydedilmiştir. \n";

			}
			else if (processType.equals("DELETE")) {

				SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_DELETE_SQUOUT_EXCEPTION);

				spIn.putAll(spOut);

				for (int i = 0; i < spIn.getSize("LIST"); i++) {

					if (spIn.getAsString("LIST", i, "SELECTED").equals("1")) {
						spIn.put("SQUOUTEXCLIST_OBJID", spIn.get("LIST", i, "OBJID"));
						spOut = HK82.deleteSquOutException(spIn);
						recordSelected = true;

						// otomatik onay işlemi
						try {

							SP spAprv = createMessage(inBag, KSPConstants.HAK_KULLANIM, RightUsingConstants.PURPOSE_APPROVE_SQUOUT_EXCEPTION);

							spAprv.put("SQUOUTEXCLIST_OBJID", spIn.get("LIST", i, "OBJID"));
							spAprv.put("OP_STAT", KSPConstants.OP_STAT_SILME_GIRIS);
							spAprv.put("ORDER_INDEX", orderIndex++);
							spOut = HK84.approveSquOutException(spAprv);

						}
						catch (Exception e) {
							MkkLogger.log(MkkLevel.WARN, null, e);
						}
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
			createSuccessScreenMessage(outBag, screenMessage);
		}

		return outBag;
	}

}
