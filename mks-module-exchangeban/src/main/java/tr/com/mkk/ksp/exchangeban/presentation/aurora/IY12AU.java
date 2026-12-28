/*
 * Created on 25.Şub.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.exchangeban.presentation.aurora;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanConstants;
import tr.com.mkk.ksp.exchangeban.internal.ExchangeBanUtil;

/**
 * @author otortop
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class IY12AU extends AuroraScreenUI implements ExchangeBanConstants {

	/**
	 * Validates ExchangeBanUpdate entry that comes from Aurora screen than calls <b>EXCHANGEBAN_UPDATE_EXCHANGE_BAN_ENTRY</b> service of IY12.JAVA class's updateExchangeBanEntry method.
	 * 
	 * @author otortop
	 * @param spIn
	 * @throws KSPException
	 **/
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IY12AU_UPDATE)
 public static CSBag update(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spin = new SP();

		try {
			ExchangeBanUtil.validateExchangeBan(inBag);
			// Mesaj kayıt işlemleri
			SP spMessage;
			if (BAN_TYPE_CODE_PAY_DEVIRLI_SATIS_KISITI.equals(inBag.get("BAN_TYPE_CODE").toString()) || BAN_TYPE_CODE_PAY_DEVIRSIZ_SATIS_KISITI.equals(inBag.get("BAN_TYPE_CODE").toString())
					|| BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRLI_SATIS_KISITI.equals(inBag.get("BAN_TYPE_CODE").toString())
					|| BAN_TYPE_CODE_HALKA_ARZ_DIGER_PAY_DEVIRSIZ_SATIS_KISITI.equals(inBag.get("BAN_TYPE_CODE").toString())) {
				spMessage = createMessage(inBag, KSPConstants.YASAK_ISLEMLERI, ExchangeBanConstants.PURPOSE_SALE_BAN_UPDATE);
				spMessage.put("MSG_FUNCTION", spMessage.getAsString("PURPOSE"));
			}
			else {
				spMessage = createMessage(inBag, KSPConstants.YASAK_ISLEMLERI, PURPOSE_IY_UPDATE_BAN_ENTRY);
				spMessage.put("MSG_FUNCTION", spMessage.getAsString("PURPOSE"));
			}
			spin.putAll(spMessage);
			spin.setServiceName(MksServiceEnum.EXCHANGEBAN_UPDATE_EXCHANGE_BAN_ENTRY);

			spin.put(REGISTRY_NO, inBag.get(REGISTRY_NO).toString());
			spin.put(PARAM_KEY_CMB_BAN_ADJ_NO, inBag.get(PARAM_KEY_CMB_BAN_ADJ_NO).toString());
			spin.put(PARAM_KEY_BAN_TYPE_CODE, inBag.get(PARAM_KEY_BAN_TYPE_CODE).toString());
			spin.put(MIC, inBag.get(MIC).toString());
			spin.put(ISIN, inBag.get(ISIN).toString());
			spin.put(PARAM_KEY_BAN_START_DATE, inBag.get(PARAM_KEY_BAN_START_DATE).toString());
			spin.put(PARAM_KEY_BAN_END_DATE, inBag.get(PARAM_KEY_BAN_END_DATE).toString());
			spin.put(FIRST_NAME, inBag.get(FIRST_NAME).toString());
			spin.put(LAST_NAME, inBag.get(LAST_NAME).toString());
			spin.put(TITLE, inBag.get(TITLE).toString());
			spin.put(FATHER_NAME, inBag.get(FATHER_NAME).toString());
			spin.put(MOTHER_NAME, inBag.get(MOTHER_NAME).toString());
			spin.put(MERNIS, inBag.get(MERNIS).toString());
			spin.put(BIRTH_DATE, inBag.get(BIRTH_DATE).toString());
			spin.put(BAN_NO_OID, inBag.get(BAN_NO_OID).toString());
			spin.put(ORDER_INDEX, 0);

			ServiceExecuter.execute(spin);

			createScreenMessage(outBag, "İşleminiz IY13 Yasak Güncelleme-Onay ekranında onaya düşmüştür.");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// MKK_IY12_GET_INVESTOR_BY_REG_NO
	@AuroraService(serviceName = AuroraServiceEnum.MKK_IY12_GET_INVESTOR_BY_REG_NO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_IY12_GET_INVESTOR_BY_REG_NO)
 public static CSBag getInvestorByRegNo(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP spOut = new SP();
		try {
			spOut.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
			spOut.put("CRI_REG_NO", inBag.get("REG_NO").toString());
			spOut.put("INV_STAT", KSPConstants.HEPSI);
			spOut = ServiceExecuter.execute(spOut);

			outBag.put("FIRST_NAME", spOut.existsKey("FIRST_NAME") ? spOut.getAsString("FIRST_NAME") : "");
			outBag.put("LAST_NAME", spOut.existsKey("LAST_NAME") ? spOut.getAsString("LAST_NAME") : "");
			outBag.put("BIRTH_DATE", spOut.existsKey("BIRTH_DATE") ? spOut.getAsString("BIRTH_DATE") : "");
			outBag.put("MOTHER_NAME", spOut.existsKey("MOTHER_NAME") ? spOut.getAsString("MOTHER_NAME") : "");
			outBag.put("FATHER_NAME", spOut.existsKey("FATHER_NAME") ? spOut.getAsString("FATHER_NAME") : "");
			outBag.put("TITLE", spOut.existsKey("TITLE") ? spOut.getAsString("TITLE") : "");
			outBag.put("MERNIS", spOut.existsKey("MERNIS") ? spOut.getAsString("MERNIS") : "");

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

}