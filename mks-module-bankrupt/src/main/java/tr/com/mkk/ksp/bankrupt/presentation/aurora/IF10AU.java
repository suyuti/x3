/*
 * Created on 12.May.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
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
 * İflas giriş EKRANI ile ilgili işlemler yapılır.
 * 
 * @author hpekgoz
 */
public class IF10AU extends AuroraScreenUI {

	/**
	 * Giriş butonu tıklandığında yapılması gereken işlemleri yapar.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IF10_NEW_BANKRUPT_PROCESS)
 public static CSBag newBankruptProcess(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String screenMessage = "";

		try {

			SP spin = createMessage(inBag, KSPConstants.IFLAS_TASFIYE, BankruptConstants.IF_NEW_BANKRUPT);
			// mesajın işlenmesi
			SPUtil.copyCSBagIntoSP(inBag, spin);

			spin.put("ORDER_INDEX", 0);
			spin.setServiceName(MksServiceEnum.SERVICE_IF_BANKRUPT_PROCESS);
			SP spOut = ServiceExecuter.execute(spin);

			if (spOut.existsKey("IFLAS_REFERANS_NO"))

				screenMessage = "işleminiz " + spin.getAsString("MESSAGE_ID") + " mesaj numarası ve "
						+ spOut.getAsString("IFLAS_REFERANS_NO") + " iflas referans numarası ile başarılı bir şekilde gerçekleştirilmiştir";
			else
				screenMessage = "işleminiz " + spin.getAsString("MESSAGE_ID") + " mesaj numarası ile başarılı bir şekilde gerçekleştirilmiştir";

			createScreenMessage(outBag, screenMessage);

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}