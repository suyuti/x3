/*
 * Created on 04.Haz.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;

/**
 * YT24 Şifre Değiştirme Ekranı
 * 
 * @author bsavurur, cparlak
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class YT24AU extends AuroraScreenUI {
	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT24_CHANGE_PASSWORD)
 public static CSBag changePassword(CSBag inBag) throws KSPException, CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spout = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_CHANGE_PASSWORD);
			SP spin = new SP();
			spin.putAll(spout);

			// mesajın işlenmesi
			spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_CHANGE_PASSWORD);
			spin.put("OLD_PASSWORD", inBag.get("OLD_PASSWORD").toString());
			spin.put("NEW_PASSWORD", inBag.get("NEW_PASSWORD").toString());
			spin.put("NEW_PASSWORD_GRANT", inBag.get("NEW_PASSWORD_GRANT").toString());
			spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, 1);
			ServiceExecuter.execute(spin);

			createScreenMessage(outBag, "İşleminiz başarılı bir şekilde gerçekleştirilmiştir.");
			CSSession.getSession().setSessionParameter("CORE_PSWD_CHANGE", AccessControlConstants.PASSWORD_CHANGE_NO);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}