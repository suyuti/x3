/*
 * Created on 06.Nis.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.presentation.aurora;

import java.util.HashSet;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;

/**
 * @author fseyhan
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class TH18AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {
	/**
	 * SERVICE : MKK_TM34_MATCHING_CONFIRM_CANCEL
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM34_MATCHING_CONFIRM_CANCEL)
 public static CSBag matchingConfirmCancel(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_MATCHING_CONFIRM_CANCEL);

			String mbrId = "";
			String accNo = "";
			boolean isChecked = false;
			HashSet setMbrIdAccNo = new HashSet();
			int size = inBag.getSize("TABLE");
			for (int i = 0; i < size; i++) {
				if (inBag.get("TABLE", i, "ONAY_IPTAL").toBoolean()) {
					mbrId = inBag.get("TABLE", i, "MEMBER_ID").toString();
					accNo = inBag.get("TABLE", i, "ACC_NO").toString();
					if (!setMbrIdAccNo.contains(mbrId + accNo)) {
						isChecked = true;
						setMbrIdAccNo.add(mbrId + accNo);
						spIn.put("MEMBER_ID", mbrId);
						spIn.put("ACC_NO", accNo);
						spIn.setServiceName(MksServiceEnum.ACCOUNT_MATCHING_CONFIRM_CANCEL);
						ServiceExecuter.execute(spIn);
					}
				}
			}
			if (isChecked) {
				createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
			}
			else {
				createScreenMessage(outBag, "Herhangi bir kayıt seçilmedi.");
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}