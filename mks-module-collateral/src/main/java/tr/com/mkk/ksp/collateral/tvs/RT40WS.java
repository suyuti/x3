package tr.com.mkk.ksp.collateral.tvs;

import tr.com.mkk.ksp.collateral.RT40;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 * @ex-author gerdogdu
 */
public class RT40WS implements ErrorConstants {
	
	private RT40WS() {
		super();
	}

	/**
	 * Rehin/Teminat Satış İşlemleri karşılık gelen XML mesajını işlemek için Yazılmış Bir metod.
	 * 
	 * @param inSp
	 * @return outSp
	 * @throws KSPException
	 */
	public static SP processMessage(SP inSp) throws KSPException {
		SP outSp = new SP();
		SP msgRelParam = new SP();
		SP orderRelParam = new SP();

		String xmlMessage = inSp.getAsString(KSPParameterConstants.PARAM_KEY_XML);

		try {
			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor pledgeLienor = ((PledgeeLienorDocument) Tools
					.unmarshal(xmlMessage)).getPledgeeLienor();

			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody pledgeLienorBody = pledgeLienor
					.getPledgeeLienorBody();

			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL sellPl = pledgeLienorBody
					.getSellPL();

			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry sellPlEntry = sellPl
					.getSellPLEntry();

			// PURPOSE SPECIFIC MESSAGE CHECKING
			String csdInstCode = sellPlEntry.getCsdInstCode();// Saklamacı Üye Kodu
			String valueDate = sellPlEntry.getValueDate();// Valör Tarihi
			String sendInstCode = sellPlEntry.getSendInstCode();// Gönderen Üye Kodu
			String csdPortAccNo = sellPlEntry.getCsdPortAccNo();// Portfoy Hesap Numarası
			String csdPortSubAccNo = sellPlEntry.getCsdPortSubAccNo();// Portfoy Alt Hesap Numarası
			//Alacaklı Hesap Numarası
			String plCsdAccNo = sellPlEntry.getPLCsdAccNo();// Saklamacı Hesap Numarası
			String plCsdSubAccNo = sellPlEntry.getPLCsdSubAccNo();// Saklamacı Alt Hesap
			String plRef = sellPlEntry.getPLRef();// Referans
			msgRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_MBR_CODE, csdInstCode);// SaklamacıÜye Kodu
			msgRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_VALOR_DATE, valueDate);// Valör Tarihi
			msgRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SEND_MBR_CODE, sendInstCode);// GönderenÜye Kodu
			msgRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_PORTFOLIO_ACC_NO, csdPortAccNo);// PortfoyHesabı
			msgRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_PORTFOLIO_SUB_ACC_NO, csdPortSubAccNo);// PortfoyAltHesabı
			msgRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_TO_ACCOUNT, plCsdAccNo);// Saklama Hesabı
			msgRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_TO_SUBACCOUNT, plCsdSubAccNo);// SaklamaAltHesabı
			msgRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_REF, plRef);// RT Referansı
			msgRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER, inSp.get(KSPParameterConstants.PARAM_KEY_SENDER).toString());// GönderenKullanıcı
			msgRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER, inSp.get(KSPParameterConstants.PARAM_KEY_SENDER_MEMBER).toString());// Gönderen Üye
			msgRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, inSp.get(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID).toString());// Gönderen Üye

			SP tempSp = RT40.orderFreeCheck(msgRelParam);

			orderRelParam.setServiceName(MksServiceEnum.MKK_RT_SELL_PL_ENTRY);
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER, inSp.getAsString(KSPParameterConstants.PARAM_KEY_SENDER));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER, inSp.getAsString(KSPParameterConstants.PARAM_KEY_SENDER_MEMBER));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SEND_MBR_CODE, msgRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_SEND_MBR_CODE));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_REF, msgRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_REF));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MESSAGE_OID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID, inSp.get(KSPParameterConstants.PARAM_KEY_MESSAGE_ID).toString());
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_CSD_MEMBER_OID, tempSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_CSD_MEMBER_OID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_CSD_MBR_CODE, msgRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_MBR_CODE));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_CSD_ACC_OID, tempSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_CSD_ACC_OID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_CSD_SUB_ACC_OID, tempSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_CSD_SUB_ACC_OID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_CSD_PORT_ACC_OID, tempSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_CSD_PORT_ACC_OID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_CSD_PORT_SUB_ACC_OID, tempSp.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_CSD_PORT_SUB_ACC_OID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_VALUE_DATE, msgRelParam.get(KSPParameterConstants.PARAM_KEY_MKK_RT_VALOR_DATE).toString());
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, inSp.getAsString(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_PORTFOLIO_ACC_NO, msgRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_PORTFOLIO_ACC_NO));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_PORTFOLIO_SUB_ACC_NO, msgRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_PORTFOLIO_SUB_ACC_NO));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_TO_ACCOUNT, msgRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_TO_ACCOUNT));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_TO_SUBACCOUNT, msgRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_TO_SUBACCOUNT));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_TYPE));
			orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE, inSp.getAsString(KSPParameterConstants.PARAM_KEY_PURPOSE));

			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.SellPL.SellPLEntry.SellSecurityOrder[] sellSecurityOrder = sellPlEntry
					.getSellSecurityOrderArray();

			SP notifSp = new SP();
			for (int i = 0; i < sellSecurityOrder.length; i++) {
				String mic = sellSecurityOrder[i].getMIC();
				String isin = sellSecurityOrder[i].getISIN();
				String secAddDef = sellSecurityOrder[i].getSecAddDef();
				String amount = sellSecurityOrder[i].getAmount().toString();

				if (sellSecurityOrder[i].isSetPLReason() && sellSecurityOrder[i].isSetPLSendAccNo()) {
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_ORANSAL, true);
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_SEQ_NO, Integer.toString(1));
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_CUM_AMOUNT, amount);
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_ORDER_INDEX, 1);
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MIC, mic);
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_ISIN, isin);
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_EK, secAddDef);
				}
				else {
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_ORANSAL, true);
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_SEQ_NO, Integer.toString(i + 1));
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_CUM_AMOUNT, amount);
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_ORDER_INDEX, i + 1);
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_NEDEN, sellSecurityOrder[i].getPLReason().toString());
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_GONDEREN_HESAP_NO, sellSecurityOrder[i].getPLSendAccNo());
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_SATIS_ADET, amount);
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_MIC, mic);
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_ISIN, isin);
					orderRelParam.put(KSPParameterConstants.PARAM_KEY_MKK_RT_EK, secAddDef);
				}

				try {
					ServiceExecuter.execute(orderRelParam);

				}
				catch (KSPException e) {
					notifSp.clear();
					notifSp.put(KSPParameterConstants.PARAM_KEY_ERROR_CODE, e.getCode());
					notifSp.put(KSPParameterConstants.PARAM_KEY_PURPOSE, orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE));
					notifSp.put(KSPParameterConstants.PARAM_KEY_TYPE, orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE));
					notifSp.put(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE, orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE));
					notifSp.put(KSPParameterConstants.PARAM_KEY_ORDER_INDEX, orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_ORDER_INDEX));
					notifSp.put(KSPParameterConstants.PARAM_KEY_MESSAGE_OID, orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID));
					notifSp.put(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID, orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID));
					notifSp.put(KSPParameterConstants.PARAM_KEY_SENDER_MEMBER, orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER));
					notifSp.put(KSPParameterConstants.PARAM_KEY_GONDEREN_UYE_KODU, sendInstCode);
					notifSp.put(KSPParameterConstants.PARAM_KEY_SAKLAMACI_UYE_KODU, csdInstCode);
					notifSp.put(KSPParameterConstants.PARAM_KEY_VALOR_TARIHI, valueDate);
					notifSp.put(KSPParameterConstants.PARAM_KEY_PORTFOY_HESAP, csdPortAccNo);
					notifSp.put(KSPParameterConstants.PARAM_KEY_PORTFOY_SUBACCOUNT, csdPortSubAccNo);
					notifSp.put(KSPParameterConstants.PARAM_KEY_ALAN_HESAP, orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_TO_ACCOUNT));
					notifSp.put(KSPParameterConstants.PARAM_KEY_SAKLAMA_HESAP, orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_PL_CUSTODY_ACCOUNT));
					notifSp.put(KSPParameterConstants.PARAM_KEY_SAKLAMA_ALT_HESAP, plCsdSubAccNo);
					notifSp.put(KSPParameterConstants.PARAM_KEY_MESAJ_NO, orderRelParam.getAsString(KSPParameterConstants.PARAM_KEY_MKK_RT_MKK_MSJ_NO));
					notifSp.put(KSPParameterConstants.PARAM_KEY_REFERANS, plRef);
					notifSp.put(KSPParameterConstants.PARAM_KEY_MIC, mic);
					notifSp.put(KSPParameterConstants.PARAM_KEY_ISIN, isin);
					notifSp.put(KSPParameterConstants.PARAM_KEY_EK_TANIM, secAddDef);
					notifSp.put(KSPParameterConstants.PARAM_KEY_ADET, amount);
					if (sellSecurityOrder[i].isSetPLReason())
						notifSp.put(KSPParameterConstants.PARAM_KEY_NEDEN, sellSecurityOrder[i].getPLReason().toString());
					if (sellSecurityOrder[i].isSetPLSendAccNo())
						notifSp.put(KSPParameterConstants.PARAM_KEY_GONDEREN_HESAP, sellSecurityOrder[i].getPLSendAccNo());
					try {
						CollateralUtil.makeCollateralNotification(notifSp);
					}
					catch (KSPException e1) {
						MkkLogger.log(MkkLevel.INFO, e1);
					}
					ExceptionHandler.throwException(e);
				}
			} // end of for

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSp;
	}// end of method
}// end of class