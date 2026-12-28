package tr.com.mkk.ksp.bankrupt.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.bankrupt.internal.BankruptConstants;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.SPUtil;

/**
 * İflas Kaldırma giriş EKRANI ile ilgili işlemler yapılır.
 * 
 * @author hpekgoz
 */
public class IF12AU extends AuroraScreenUI {

	/**
	 * Giriş butonu tıklandığında yapılması gereken işlemleri yapar.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IF12_NEW_BANKRUPT_REMOVE_PROCESS)
 public static CSBag newBankruptRemoveProcess(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String screenMessage = "";

		try {

			SP spin = createMessage(inBag, KSPConstants.IFLAS_TASFIYE, BankruptConstants.NEW_BANKRUPT_REMOVE);

			// mesajın işlenmesi
			SPUtil.copyCSBagIntoSP(inBag, spin);

			spin.put("ORDER_INDEX", 0);

			spin.setServiceName(MksServiceEnum.SERVICE_IF_BANKRUPT_REMOVE_PROCESS);
			SP spOut = ServiceExecuter.execute(spin);// IF12.bankruptRemoveProcess(spin);
			if (spOut.existsKey("IFLAS_KALDIRMA_REF_NO")) {

				screenMessage = spin.getAsString("MESSAGE_ID") + " mesaj numarası ve " + spOut.getAsString("IFLAS_KALDIRMA_REF_NO")
						+ " iflas kaldırma referans numarası ile başarılı bir şekilde gerçekleştirilmiştir";

				createScreenMessage(outBag, screenMessage);
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
}
