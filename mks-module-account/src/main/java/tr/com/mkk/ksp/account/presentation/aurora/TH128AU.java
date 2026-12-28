/*
 * Created on 06.Nis.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INVESTMENT_FUND_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_CH_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_PORTFOLIO_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_CH_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_PORTFOLIO_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRUST_COMPANY_MEMBER_CODE;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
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
public class TH128AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	/**
	 * SERVICE : MKK_TH128_UPDATE_CHR_MBR_CODE
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TH128_UPDATE_CHR_MBR_CODE)
 public static CSBag update(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms128 a gönderilmesi
			String mbrId = inBag.get(PARAM_KEY_MEMBER_ID).toString();
			SP spIn = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_NEW_CH_MBR_CODE_UPDATE);
			spIn.put(PARAM_KEY_ORDER_INDEX, -1);
			spIn.put(PARAM_KEY_MEMBER_ID,   mbrId);
			spIn.put(PARAM_KEY_ACC_NO,      inBag.get(PARAM_KEY_ACC_NO).toString());

			String accountClass = inBag.get(PARAM_KEY_ACC_CLASS).toString();

			if (accountClass.equals(YTRMC_FONU_SKLM_HSB) || accountClass.equals(YTRMC_FONU_ISLEMCI_SKLM_HSB))
				spIn.put(PARAM_KEY_INVESTMENT_FUND_MEMBER_CODE, inBag.get(PARAM_KEY_INVESTMENT_FUND_MEMBER_CODE).toString());

			if (accountClass.equals(YTRMC_ORTK_ISLEMCI_SKLM_HSB) || accountClass.equals(YTRM_ORTK_SKLM_HSB))
				spIn.put(PARAM_KEY_TRUST_COMPANY_MEMBER_CODE, inBag.get(PARAM_KEY_TRUST_COMPANY_MEMBER_CODE).toString());

			spIn.setServiceName(MksServiceEnum.NEW_CH_MBR_CODE_UPDATES);
			
			SP spOut = ServiceExecuter.execute(spIn);

			// onay yetkisi varsa otomatik onaylanır
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spOut.getAsString(PARAM_KEY_SENDER), KSPConstants.MKK_CODE, KSPConstants.HESAP, AccountConstants.PURPOSE_UPDATE_CH_MBR_CODE);
			
			if (!authBag.isEmpty()) {
				SP spIn2 = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_UPDATE_CH_MBR_CODE);
				spIn2.put(PARAM_KEY_MEMBER_ID,       mbrId);
				spIn2.put(PARAM_KEY_OBJID,           spOut.getAsString(PARAM_KEY_OBJID));
				spIn2.put(PARAM_KEY_ACC_CLASS,       spOut.getAsString(PARAM_KEY_ACC_CLASS));
				spIn2.put(PARAM_KEY_OLD_CH_MBR_CODE, spOut.getAsString(PARAM_KEY_OLD_PORTFOLIO_CODE));
				spIn2.put(PARAM_KEY_NEW_CH_MBR_CODE, spOut.getAsString(PARAM_KEY_NEW_PORTFOLIO_CODE));
				spIn2.setServiceName(MksServiceEnum.APPROVE_CH_MBR_CODE_UPDATES);
				
				ServiceExecuter.execute(spIn2);
			}
			
			createScreenMessage(outBag, "Mesajınız " + spIn.getAsString(PARAM_KEY_MESSAGE_ID) + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

}
