package tr.com.mkk.ksp.collateral.tvs;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADET;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ALAN_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DUZELTME_MESAJ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DUZELTME_SIRA_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EK_TANIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GONDEREN_ALT_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GONDEREN_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GONDEREN_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_CEKILECEK_ADET;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EK_TANIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EXP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSGID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_NEDEN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ORDER_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_SUBACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_VALOR_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_YATIRIMCI_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_YATIRIMCI_ALT_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEDEN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERANS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SAKLAMACI_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SAKLAMA_ALT_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SAKLAMA_HESAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALOR_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML;

import java.util.HashSet;
import java.util.Set;

import tr.com.mkk.ksp.collateral.RT20;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 * @ex-author gerdogdu
 */
public class RT20WS implements ErrorConstants {

	private RT20WS() {}
	
	/**
	 * Rehin/Teminat Çıkış İşlemlerine karşılık gelen XML mesajını işleyen metod.
	 * 
	 * @param inSp
	 * @return outSp
	 * @throws KSPException
	 */
	public static SP processMessage(SP inSp) throws KSPException {
		SP outSp = new SP();
		
		try {
			String xmlMessage = inSp.getAsString(PARAM_KEY_XML);
			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor pledgeLienor = ((PledgeeLienorDocument) Tools.unmarshal(xmlMessage)).getPledgeeLienor();
			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody pledgeLienorBody = pledgeLienor.getPledgeeLienorBody();
			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL exitPl = pledgeLienorBody.getExitPL();

			if (exitPl.getExitPLEntry() == null)
				throw new KSPException(M061_errorCode, "Purpose in Message Header does not match to purpose in Message XML!.");
			else {
				tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry exitPlEntry = exitPl.getExitPLEntry();

				Set<String> set = new HashSet<>();
				for (int i = 0; i < exitPlEntry.getExitPLOrderArray().length; i++) {
					if (!set.add(exitPlEntry.getExitPLOrderArray()[i].getOrderSeqNo().toString()))
						throw new KSPException(M068_errorCode, "");
				}

				// PURPOSE SPECIFIC MESSAGE CHECKING
				String sendInstCode = exitPlEntry.getSendInstCode();// Gönderen Üye Kodu
				String valueDate = exitPlEntry.getValueDate();// ValörTarihi
				String plRef = "";// Referans
				if (exitPlEntry.getPLRef() != null) {
					plRef = exitPlEntry.getPLRef();// Referans
				}
				String csdInstCode = exitPlEntry.getCsdInstCode();// Saklamacı Üye Kodu
				String plCsdAccNo = exitPlEntry.getPLCsdAccNo();// alacakli Hesap Numarası
				String plCsdSubAccNo = exitPlEntry.getPLCsdSubAccNo();// Saklamacı Alt Hesap

				SP msgRelParam = new SP();
				msgRelParam.put(PARAM_KEY_MKK_RT_FROM_MBR_CODE, sendInstCode);// Gönderen Üye Kodu
				msgRelParam.put(PARAM_KEY_MKK_RT_VALOR_DATE, valueDate);// Valör Tarihi
				msgRelParam.put(PARAM_KEY_MKK_RT_TO_MBR_CODE, csdInstCode);// Saklamacı Üye Kodu
				msgRelParam.put(PARAM_KEY_MKK_RT_TO_ACCOUNT, plCsdAccNo);// Saklama Hesabı
				msgRelParam.put(PARAM_KEY_MKK_RT_TO_SUBACCOUNT, plCsdSubAccNo);// Saklama Alt Hesabı
				msgRelParam.put(PARAM_KEY_MKK_RT_REF, plRef);// RT Referansı
				msgRelParam.put(PARAM_KEY_MKK_RT_SENDER, inSp.get(KSPConstants.MESSAGE_PARAM_SENDER_USER).toString());// Gönderen Kullanıcı
				msgRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, inSp.get(PARAM_KEY_SENDER_MEMBER).toString());// Gönderen Üye

				RT20.orderFreeCheck(msgRelParam);

				SP orderRelParam = new SP();
				orderRelParam.setServiceName(MksServiceEnum.MKK_RT_EXIT_PL_ENTRY);
				orderRelParam.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
				orderRelParam.put(PARAM_KEY_MKK_RT_VALOR_DATE, msgRelParam.getAsString(PARAM_KEY_MKK_RT_VALOR_DATE));
				orderRelParam.put(PARAM_KEY_MKK_RT_FROM_MBR_CODE, msgRelParam.getAsString(PARAM_KEY_MKK_RT_FROM_MBR_CODE));
				orderRelParam.put(PARAM_KEY_MKK_RT_TO_MBR_CODE, msgRelParam.getAsString(PARAM_KEY_MKK_RT_TO_MBR_CODE));
				orderRelParam.put(PARAM_KEY_MKK_RT_TO_ACCOUNT, msgRelParam.getAsString(PARAM_KEY_MKK_RT_TO_ACCOUNT));
				orderRelParam.put(PARAM_KEY_MKK_RT_TO_SUBACCOUNT, msgRelParam.getAsString(PARAM_KEY_MKK_RT_TO_SUBACCOUNT));
				orderRelParam.put(PARAM_KEY_MKK_RT_REF, msgRelParam.getAsString(PARAM_KEY_MKK_RT_REF));
				orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID_OID, inSp.getAsString(PARAM_KEY_MESSAGE_OID));
				orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID, inSp.getAsString(PARAM_KEY_MESSAGE_ID));
				orderRelParam.put(PARAM_KEY_MKK_RT_SENDER, inSp.get(KSPConstants.MESSAGE_PARAM_SENDER_USER).toString());
				orderRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, inSp.get(PARAM_KEY_SENDER_MEMBER).toString());
				orderRelParam.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, inSp.get(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID).toString());
				orderRelParam.put(PARAM_KEY_MKK_RT_TYPE, inSp.getAsString(PARAM_KEY_TYPE));
				orderRelParam.put(PARAM_KEY_MKK_RT_PURPOSE, inSp.getAsString(PARAM_KEY_PURPOSE));

				tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.ExitPL.ExitPLEntry.ExitPLOrder[] exitPlOrder = exitPlEntry.getExitPLOrderArray();

				SP notifSp = new SP();
				for (int i = 0; i < exitPlOrder.length; i++) {
					String orderSeqNo = exitPlOrder[i].getOrderSeqNo().toString();
					String plReason = exitPlOrder[i].getPLReason().toString();
					String mic = exitPlOrder[i].getMIC();
					String isin = exitPlOrder[i].getISIN();
					String secAddDef = exitPlOrder[i].getSecAddDef();
					String plSendAccNo = exitPlOrder[i].getPLSendAccNo();
					String plSendSubAccNo = exitPlOrder[i].getPLSendSubAccNo();
					String amount = exitPlOrder[i].getAmount().toString();
					String expl = exitPlOrder[i].getSecSendInstDesc();

					orderRelParam.put(PARAM_KEY_MKK_RT_ORDER_NO, orderSeqNo);// Emir Sıra Numarası
					orderRelParam.put(PARAM_KEY_MKK_RT_NEDEN, plReason);// RT Verme Nedeni

					// Lehdar Hesap No
					orderRelParam.put(PARAM_KEY_MKK_RT_MIC, mic);// MIC
					orderRelParam.put(PARAM_KEY_MKK_RT_ISIN, isin);// ISIN
					orderRelParam.put(PARAM_KEY_MKK_RT_EK_TANIM, secAddDef);// Ek Tanım
					orderRelParam.put(PARAM_KEY_MKK_RT_YATIRIMCI_HESAP_NO, plSendAccNo);// Gönderen Yatırımcı Hesabı
					orderRelParam.put(PARAM_KEY_MKK_YATIRIMCI_ALT_HESAP_NO, plSendSubAccNo);// Gönderen Yatırımcı Alt Hesap
					orderRelParam.put(PARAM_KEY_MKK_RT_CEKILECEK_ADET, amount);// Adet
					orderRelParam.put(PARAM_KEY_MKK_RT_EXP, expl);// Açıklama
					if (exitPlOrder[i].isSetRelatedMsgId())
						orderRelParam.put(PARAM_KEY_MKK_RT_MSGID, exitPlOrder[i].getRelatedMsgId().toString());// Düzeltme Mesaj Id
					if (exitPlOrder[i].isSetRelatedOrderSeqNo())
						orderRelParam.put(PARAM_KEY_MKK_RT_MSGID, exitPlOrder[i].getRelatedOrderSeqNo().toString());// Düzeltme Seq  No

					try {
						ServiceExecuter.executeInNewTx(orderRelParam);
					}
					catch (Exception e) {
						notifSp.clear();
						notifSp.put(PARAM_KEY_ERROR_CODE, KSPException.getErrorCodeForCause(e));
						notifSp.put(PARAM_KEY_SENDER_REFERENCE, orderRelParam.getAsString(PARAM_KEY_SENDER_REFERENCE));
						notifSp.put(PARAM_KEY_ORDER_INDEX, orderRelParam.getAsString(PARAM_KEY_MKK_RT_ORDER_NO));
						notifSp.put(PARAM_KEY_MESSAGE_OID, orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
						notifSp.put(PARAM_KEY_MESSAGE_ID, orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID));
						notifSp.put(PARAM_KEY_SENDER_MEMBER, orderRelParam.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER));
						notifSp.put(PARAM_KEY_PURPOSE, CollateralConstants.RT20_PURPOSE_EXIT_ENTRY_TVS);
						notifSp.put(PARAM_KEY_TYPE, orderRelParam.getAsString(PARAM_KEY_MKK_RT_TYPE));
						notifSp.put(PARAM_KEY_GONDEREN_UYE_KODU, msgRelParam.getAsString(PARAM_KEY_MKK_RT_FROM_MBR_CODE));
						notifSp.put(PARAM_KEY_SAKLAMACI_UYE_KODU, msgRelParam.getAsString(PARAM_KEY_MKK_RT_TO_MBR_CODE));
						notifSp.put(PARAM_KEY_VALOR_TARIHI, msgRelParam.getAsString(PARAM_KEY_MKK_RT_VALOR_DATE));
						notifSp.put(PARAM_KEY_ALAN_HESAP, msgRelParam.getAsString(PARAM_KEY_MKK_RT_TO_ACCOUNT));

						if (orderRelParam.getAsString(PARAM_KEY_MKK_RT_TO_SUBACCOUNT).equals(KSPConstants.REHIN_ALINAN_KIYMETLER))
							notifSp.put(PARAM_KEY_SAKLAMA_HESAP, msgRelParam.getAsString(PARAM_KEY_MKK_RT_TO_ACCOUNT));
						else if (orderRelParam.getAsString(PARAM_KEY_MKK_RT_TO_SUBACCOUNT).equals(KSPConstants.REHIN_VERILEN_KIYMETLER))
							notifSp.put(PARAM_KEY_SAKLAMA_HESAP, msgRelParam.getAsString(PARAM_KEY_MKK_RT_YATIRIMCI_HESAP_NO));

						notifSp.put(PARAM_KEY_SAKLAMA_ALT_HESAP, msgRelParam.getAsString(PARAM_KEY_MKK_RT_TO_SUBACCOUNT));
						notifSp.put(PARAM_KEY_REFERANS, msgRelParam.getAsString(PARAM_KEY_MKK_RT_REF));
						notifSp.put(PARAM_KEY_NEDEN, plReason);
						notifSp.put(PARAM_KEY_MIC, mic);
						notifSp.put(PARAM_KEY_ISIN, isin);
						notifSp.put(PARAM_KEY_EK_TANIM, secAddDef);
						notifSp.put(PARAM_KEY_GONDEREN_HESAP, plSendAccNo);
						notifSp.put(PARAM_KEY_GONDEREN_ALT_HESAP, plSendSubAccNo);
						notifSp.put(PARAM_KEY_ADET, amount);
						notifSp.put(PARAM_KEY_ACIKLAMA, expl);
						if (exitPlOrder[i].isSetRelatedMsgId()) {
							notifSp.put(PARAM_KEY_DUZELTME_MESAJ_NO, exitPlOrder[i].getRelatedMsgId().toString());
							notifSp.put(PARAM_KEY_DUZELTME_SIRA_NO, exitPlOrder[i].getRelatedOrderSeqNo().toString());
						}

						CollateralUtil.makeCollateralNotification(notifSp);
					}
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
			
			SP notifSp = new SP(inSp);
			notifSp.put(PARAM_KEY_ERROR_CODE, new KSPException(e).getCode());
			notifSp.put(PARAM_KEY_PURPOSE, CollateralConstants.RT20_PURPOSE_EXIT_ENTRY_TVS);
			notifSp.remove(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID);
			CollateralUtil.makeCollateralNotification(notifSp);
		}
		
		return outSp;
	}
	
}