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
 * @author osari
 * 
 */
public class TH114AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_PRINT_MERGE_REGISTRY)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP spin = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_PRINT_MERGE_REGISTRY);
			spin.put("SIRA_NO_BASLANGIC", inBag.get("SIRA_NO_BASLANGIC").toString());
			spin.put("SIRA_NO_BITIS", inBag.get("SIRA_NO_BITIS").toString());
			spin.setServiceName(MksServiceEnum.ACCOUNT_PRINT_MERGE_REGISTRY);
			ServiceExecuter.execute(spin);
			createScreenMessage(outBag, " Mesajınız " + spin.getAsString("MESSAGE_ID") + " mesaj numarası ile sistemimize kaydedilmiştir." + "\n");

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}
