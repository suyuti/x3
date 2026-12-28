package tr.com.mkk.ksp.account.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.ksp.account.TH100;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;

public class TH100AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH100_PROCESS_ACC_BIC_CODE, messagePurpose = AuroraPurposeEnum.PURPOSE_ACCOUNT_TH100_PROCESS_ACC_BIC_CODE)
 public static CSBag processAccBicCode(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		String screenMessage = "";
		boolean recordSelected = false;
		// int orderIndex = 0;

		try {

			SP spIn = new SP();
			SP outSp = null;

			String processType = inBag.get("PROCESS_TYPE").toString();

			SPUtil.copyCSBagIntoSP(inBag, spIn);

			if (processType.equals("LIST")) {

				outSp = TH100.listAccBicCode(spIn);

				for (int i = 0; i < outSp.getSize("LIST"); i++) {

					outBag.put("LIST", i, "OBJID", outSp.get("LIST", i, "OBJID").toString());
					outBag.put("LIST", i, "BIC_CODE", outSp.get("LIST", i, "BIC_CODE").toString());
					outBag.put("LIST", i, "UYE_KODU", outSp.get("LIST", i, "UYE_KODU").toString());
					outBag.put("LIST", i, "HESAP_NO", outSp.get("LIST", i, "HESAP_NO").toString());
					outBag.put("LIST", i, "TANIM_TARIH", outSp.get("LIST", i, "TANIM_TARIH").toString());
				}

			}
			else if (processType.equals("EKLE")) {

				String sender = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();
				String senderMember = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

				/** Yetki kontrolü */
				SP spPrv = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, senderMember, KSPConstants.HESAP,
						AccountConstants.PURPOSE_ADD_ACC_BIC_CODES);
				if (spPrv.isEmpty()) {
					throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının bu işleme yetkisi olmalıdır.");
				}

				TH100.addAccBicCode(spIn);

				screenMessage = "İşleminiz " + "" + " Referans Numarası ile kaydedilmiştir. \n";

			}
			else if (processType.equals("SIL")) {

				String sender = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();
				String senderMember = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

				/** Yetki kontrolü */
				SP spPrv = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, senderMember, KSPConstants.HESAP,
						AccountConstants.PURPOSE_DELETE_ACC_BIC_CODES);
				if (spPrv.isEmpty()) {
					throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının bu işleme yetkisi olmalıdır.");
				}

				for (int i = 0; i < spIn.getSize("LIST"); i++) {

					if (spIn.getAsString("LIST", i, "SELECTED").equals("1")) {
						spIn.put("OBJID", spIn.get("LIST", i, "OBJID"));
						TH100.deleteAccBicCode(spIn);
						recordSelected = true;

					}
				}

				if (!recordSelected) {
					ExceptionHandler.throwCSException("Lütfen Kayıt Seçiniz.");
				}

				screenMessage = "İşleminiz " + "" + " Referans Numarası ile kaydedilmiştir. \n";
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
