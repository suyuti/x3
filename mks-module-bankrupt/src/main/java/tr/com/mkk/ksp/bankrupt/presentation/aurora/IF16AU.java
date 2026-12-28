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
 * İflas Kapama giriş EKRANI ile ilgili işlemler yapılır.
 * 
 * @author osari
 */
public class IF16AU extends AuroraScreenUI {

	/**
	 * Giriş butonu tıklandığında yapılması gereken işlemleri yapar.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IF16_NEW_BANKRUPT_CANCEL_CLOSED_PROCESS)
 public static CSBag newBankruptCancelClosedProcess(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			SP spin = createMessage(inBag, KSPConstants.IFLAS_TASFIYE, BankruptConstants.NEW_BANKRUPT_CANCEL_CLOSED);
			// mesajın işlenmesi
			SPUtil.copyCSBagIntoSP(inBag, spin);
			spin.put("ORDER_INDEX", 0);

			spin.setServiceName(MksServiceEnum.SERVICE_IF_BANKRUPT_CANCEL_CLOSED_PROCESS);
			SP spOut = ServiceExecuter.execute(spin);
			if (spOut.existsKey("IFLAS_KAPAMA_IPTAL_REF_NO")) {
				createScreenMessage(outBag, spin.getAsString("MESSAGE_ID") + " mesaj numarası ve " + spOut.getAsString("IFLAS_KAPAMA_IPTAL_REF_NO")
						+ " iflas kapama iptal referans numarası ile başarılı bir şekilde gerçekleştirilmiştir");
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
}
