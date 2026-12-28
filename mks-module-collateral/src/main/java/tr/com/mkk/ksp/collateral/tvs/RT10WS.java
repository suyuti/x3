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
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ADET;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EMIR_SIRA_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EXP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_SUBACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSGID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ORDER_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PL_CUSTODY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PL_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_ACC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_SUBACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_VALOR_DATE;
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

import tr.com.mkk.ksp.collateral.RT10;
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
public class RT10WS implements ErrorConstants {
	
	private RT10WS() {}
	
	/**
	 * Rehin/Teminat Giriş İşlemlerine karşılık gelen XML mesajını işleyen fonksiyondur.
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
			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL newPl = pledgeLienorBody.getNewPL();
			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry newPlEntry = newPl.getNewPLEntry();
			
			Set<String> set = new HashSet<>();
			for (int i = 0; i < newPlEntry.getNewPLEntryOrderArray().length; i++) {
				if (!set.add(newPlEntry.getNewPLEntryOrderArray(i).getOrderSeqNo().toString()))
					throw new KSPException(M068_errorCode, "");
			}

			// PURPOSE SPECIFIC MESSAGE CHECKING
			String sendInstCode = newPlEntry.getSendInstCode();// Gönderen Üye  Kodu
			String valueDate = newPlEntry.getValueDate();// Valör  Tarihi
			String csdInstCode = newPlEntry.getCsdInstCode();// Saklamacı Üye  Kodu
			String csdAccNo = newPlEntry.getCsdAccNo();// Saklamacı Hesap Numarası
			String csdSubAccNo = newPlEntry.getCsdSubAccNo();// Saklamacı Alt Hesap
			String plRef = "";// Referans
			if (newPlEntry.getPLRef() != null) {
				plRef = newPlEntry.getPLRef();// Referans
			}

			String[] accArray = new String[newPlEntry.getNewPLEntryOrderArray().length];
			
			SP tempSp = new SP();
			SP msgRelParam = new SP();
			for (int i = 0; i < newPlEntry.getNewPLEntryOrderArray().length; i++) {
				msgRelParam.put(PARAM_KEY_MKK_RT_FROM_MBR_CODE, sendInstCode);// Gönderen Üye  Kodu
				msgRelParam.put(PARAM_KEY_MKK_RT_VALOR_DATE, valueDate);// Valör Tarihi
				msgRelParam.put(PARAM_KEY_MKK_RT_TO_MBR_CODE, csdInstCode);// Saklamacı  Üye Kodu
				msgRelParam.put(PARAM_KEY_MKK_RT_FROM_ACCOUNT, newPlEntry.getNewPLEntryOrderArray(i).getPLSendAccNo());// gonderen  hesap
				msgRelParam.put(PARAM_KEY_MKK_RT_TO_ACCOUNT, csdAccNo);// alacakli Hesabı
				msgRelParam.put(PARAM_KEY_MKK_RT_TO_SUBACCOUNT, csdSubAccNo);// Saklama Alt Hesabı
				msgRelParam.put(PARAM_KEY_MKK_RT_REF, plRef);// RT Referansı
				msgRelParam.put(PARAM_KEY_MKK_RT_SENDER, inSp.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER));// Gönderen Kullanıcı
				msgRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, inSp.getAsString(PARAM_KEY_SENDER_MEMBER));// Gönderen  Üye

				tempSp = RT10.orderFreeCheck(msgRelParam);

				accArray[i] = tempSp.getAsString(PARAM_KEY_MKK_RT_TO_ACC_OID) + "," + tempSp.getAsString(PARAM_KEY_MKK_RT_PL_CUSTODY_ACC_NO);
			}

			SP orderRelParam = new SP();
			orderRelParam.putAll(tempSp);
			orderRelParam.put(PARAM_KEY_SENDER_REFERENCE, inSp.getAsString(PARAM_KEY_SENDER_REFERENCE));
			orderRelParam.setServiceName(MksServiceEnum.MKK_RT_NEW_PL_ENTRY);
			orderRelParam.put(PARAM_KEY_MKK_RT_VALOR_DATE, msgRelParam.getAsString(PARAM_KEY_MKK_RT_VALOR_DATE));
			orderRelParam.put(PARAM_KEY_MKK_RT_FROM_MBR_CODE, msgRelParam.getAsString(PARAM_KEY_MKK_RT_FROM_MBR_CODE));
			orderRelParam.put(PARAM_KEY_MKK_RT_TO_MBR_CODE, msgRelParam.getAsString(PARAM_KEY_MKK_RT_TO_MBR_CODE));
			orderRelParam.put(PARAM_KEY_MKK_RT_TO_ACCOUNT, msgRelParam.getAsString(PARAM_KEY_MKK_RT_TO_ACCOUNT));
			orderRelParam.put(PARAM_KEY_MKK_RT_TO_SUBACCOUNT, msgRelParam.getAsString(PARAM_KEY_MKK_RT_TO_SUBACCOUNT));
			orderRelParam.put(PARAM_KEY_MKK_RT_REF, msgRelParam.getAsString(PARAM_KEY_MKK_RT_REF));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID_OID, inSp.getAsString(PARAM_KEY_MESSAGE_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_FUNCTION_OID, inSp.getAsString(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID));
			orderRelParam.put(PARAM_KEY_MKK_RT_MSG_ID, inSp.getAsString(PARAM_KEY_MESSAGE_ID));
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER, inSp.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_USER));
			orderRelParam.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, inSp.getAsString(PARAM_KEY_SENDER_MEMBER));
			orderRelParam.put(PARAM_KEY_MKK_RT_TYPE, inSp.getAsString(PARAM_KEY_TYPE));
			orderRelParam.put(PARAM_KEY_MKK_RT_PURPOSE, inSp.getAsString(KSPConstants.MESSAGE_PARAM_PURPOSE));

			tr.com.mkk.ksp.collateral.message.rt.v0005.PledgeeLienorDocument.PledgeeLienor.PledgeeLienorBody.NewPL.NewPLEntry.NewPLEntryOrder[] newPlEntryOrder = newPlEntry.getNewPLEntryOrderArray();

			SP notifSp = new SP();
			for (int i = 0; i < newPlEntry.getNewPLEntryOrderArray().length; i++) {
				String orderSeqNo = newPlEntryOrder[i].getOrderSeqNo().toString();
				String plReason = newPlEntryOrder[i].getPLReason().toString();
				String mic = newPlEntryOrder[i].getMIC();
				String isin = newPlEntryOrder[i].getISIN();
				String secAddDef = newPlEntryOrder[i].getSecAddDef();
				String plSendAccNo = newPlEntryOrder[i].getPLSendAccNo();
				String plSendSubAccNo = newPlEntryOrder[i].getPLSendSubAccNo();
				String amount = newPlEntryOrder[i].getAmount().toString();
				String expl = newPlEntryOrder[i].getSecSendInstDesc();

				String[] accNoAccOid = accArray[i].split(",");
				orderRelParam.put(PARAM_KEY_MKK_RT_TO_ACC_OID, accNoAccOid[0]); // saklama hesap  oid
				orderRelParam.put(PARAM_KEY_MKK_RT_PL_CUSTODY_ACC_NO, accNoAccOid[1]); // saklama hesap
				orderRelParam.put(PARAM_KEY_MKK_RT_ORDER_NO, orderSeqNo);// Emir Sıra NO
				orderRelParam.put(PARAM_KEY_MKK_RT_PL_REASON, plReason);// RT Verme Nedeni
				orderRelParam.put(PARAM_KEY_MKK_RT_MIC, mic);// Mic
				orderRelParam.put(PARAM_KEY_MKK_RT_ISIN, isin);// Isin
				orderRelParam.put(PARAM_KEY_MKK_RT_EK, secAddDef);// Ek Tanım
				orderRelParam.put(PARAM_KEY_MKK_RT_FROM_ACCOUNT, plSendAccNo);// Gönderen Yatırımcı Hesap
				orderRelParam.put(PARAM_KEY_MKK_RT_FROM_SUBACCOUNT, plSendSubAccNo);// Gönderen Yatırımcı Alt Hesap
				orderRelParam.put(PARAM_KEY_MKK_RT_ADET, amount);// Adet
				orderRelParam.put(PARAM_KEY_MKK_RT_EXP, expl);// Açıklama
				if (newPlEntryOrder[i].isSetRelatedMsgId())
					orderRelParam.put(PARAM_KEY_MKK_RT_MSGID, newPlEntryOrder[i].getRelatedMsgId().toString());// Düzeltme  Mesaj  Id
				if (newPlEntryOrder[i].isSetRelatedOrderSeqNo())
					orderRelParam.put(PARAM_KEY_MKK_RT_EMIR_SIRA_NO, newPlEntryOrder[i].getRelatedOrderSeqNo().toString());// Düzeltme  Seq  No

				try {
					ServiceExecuter.executeInNewTx(orderRelParam);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, "RT10WS_ERROR: " + Tools.stackTraceToString(e));

					notifSp.clear();
					notifSp.put(PARAM_KEY_ERROR_CODE, KSPException.getErrorCodeForCause(e));
					notifSp.put(PARAM_KEY_SENDER_REFERENCE, orderRelParam.getAsString(PARAM_KEY_SENDER_REFERENCE));
					notifSp.put(PARAM_KEY_ORDER_INDEX, orderRelParam.getAsString(PARAM_KEY_MKK_RT_ORDER_NO));
					notifSp.put(PARAM_KEY_MESSAGE_OID, orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID_OID));
					notifSp.put(PARAM_KEY_MESSAGE_ID, orderRelParam.getAsString(PARAM_KEY_MKK_RT_MSG_ID));
					notifSp.put(PARAM_KEY_SENDER_MEMBER, orderRelParam.getAsString(PARAM_KEY_MKK_RT_SENDER_MEMBER));
					notifSp.put(PARAM_KEY_PURPOSE, CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY_TVS);
					notifSp.put(PARAM_KEY_TYPE, orderRelParam.getAsString(PARAM_KEY_MKK_RT_TYPE));
					notifSp.put(PARAM_KEY_GONDEREN_UYE_KODU, msgRelParam.getAsString(PARAM_KEY_MKK_RT_FROM_MBR_CODE));
					notifSp.put(PARAM_KEY_SAKLAMACI_UYE_KODU, msgRelParam.getAsString(PARAM_KEY_MKK_RT_TO_MBR_CODE));
					notifSp.put(PARAM_KEY_VALOR_TARIHI, msgRelParam.getAsString(PARAM_KEY_MKK_RT_VALOR_DATE));
					notifSp.put(PARAM_KEY_SAKLAMA_HESAP, accNoAccOid[1]);
					notifSp.put(PARAM_KEY_ALAN_HESAP, msgRelParam.getAsString(PARAM_KEY_MKK_RT_TO_ACCOUNT));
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
					if (newPlEntryOrder[i].isSetRelatedMsgId()) {
						notifSp.put(PARAM_KEY_DUZELTME_MESAJ_NO, newPlEntryOrder[i].getRelatedMsgId().toString());
						notifSp.put(PARAM_KEY_DUZELTME_SIRA_NO , newPlEntryOrder[i].getRelatedOrderSeqNo().toString());
					}
					
					CollateralUtil.makeCollateralNotification(notifSp);
				}
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, e);
			
			SP notifSp = new SP(inSp);
			notifSp.put(PARAM_KEY_ERROR_CODE, KSPException.getErrorCodeForCause(e));
			notifSp.put(PARAM_KEY_PURPOSE, CollateralConstants.RT10_PURPOSE_CREATE_NEW_ENTRY_TVS);
			notifSp.remove(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID);
			CollateralUtil.makeCollateralNotification(notifSp);
		}

		return outSp;
	}
}