/*
 * Created on 06.Nis.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.presentation.aurora;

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
public class TH20AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {
	/**
	 * SERVICE : ACCOUNT_CANCEL_ACCOUNT_IDENTITY_ENTRY
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_CANCEL_ACCOUNT_IDENTITY_ENTRY)
 public static CSBag processAccIdentityCancel(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_CANCEL_ACCOUNT_IDENTITY_ENTRY);

			String mbrId = inBag.get("MEMBER_ID").toString();
			String accNo = inBag.get("ACC_NO").toString();

			spIn.put("MEMBER_ID", mbrId);
			spIn.put("ACC_NO", accNo);
			spIn.put("CONTROL_FLAG", inBag.get("CONTROL_FLAG").toString());
			spIn.put("ORDER_INDEX", "1");

			spIn.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_ACCOUNT_IDENTITY_ENTRY);
			ServiceExecuter.execute(spIn);

			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}