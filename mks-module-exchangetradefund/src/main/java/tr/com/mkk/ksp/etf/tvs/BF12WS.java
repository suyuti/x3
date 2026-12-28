/*
 * Created on 20.Nis.2005
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.etf.tvs;

import java.util.ArrayList;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.etf.internal.ETFUtil;
import tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author aguner
 *
 *         BF12 WebService için yazılmış bir sınıf.
 */
public class BF12WS implements ErrorConstants {

	/**
	 * BF12 creation redemption işlemi için gönderilen XML mesajını işleyen metod.
	 * 
	 * @author aguner
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	public static SP processMessage(SP inSp) throws KSPException {
		SP outSp = new SP();
		tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon borsaEndexFon = null;


		try {

			borsaEndexFon = ((BorsaEndeksFonDocument) Tools.unmarshal(inSp.getAsString("XML"))).getBorsaEndeksFon();

			tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody endexTradeFundBody = borsaEndexFon
					.getEndexTradeFundBody();
			tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody creationRedemptionBody = endexTradeFundBody
					.getCreationRedemptionBody();

			String operationReference = creationRedemptionBody.getReference().toString();
			String operationType = creationRedemptionBody.getTransactionType().toString();
			String mbrCode = creationRedemptionBody.getMemberCode().toString();
			String accMbr = creationRedemptionBody.getMemberAccountNo().toString();
			String acc_Toph = creationRedemptionBody.getUnissuedFundSharesAccountNo().toString();
			String acc_FundKeeping = creationRedemptionBody.getFundCustodianAccountNo().toString();
			String bef_Mic = creationRedemptionBody.getEtfMIC().toString();
			String bef_Isin = creationRedemptionBody.getEtfISIN().toString();
			String bef_AddDefCode = creationRedemptionBody.getEtfSecAddDef().toString();
			String bef_Amount = creationRedemptionBody.getEtfAmount().toString();
			String sender = inSp.getAsString("SENDER");
			String senderMbr = inSp.getAsString("SENDER_MEMBER");
			String msgOid = inSp.getAsString("MESSAGE_OID");
			String msgFncOid = inSp.getAsString("MSG_FUNCTION_OID");

			SP tempSp = new SP();
			tempSp.put("MEMBER_CODE", mbrCode);
			tempSp.put("OPERATION_TYPE", operationType);
			tempSp.put("BEF_MIC", bef_Mic);
			tempSp.put("BEF_ISIN", bef_Isin);
			tempSp.put("BEF_ADD_DEF_CODE", bef_AddDefCode);
			tempSp.put("BEF_AMOUNT", bef_Amount);
			tempSp.put("ACCOUNT_AK_MBR", accMbr);
			tempSp.put("ACCOUNT_FUND_KEEPING", acc_FundKeeping);
			tempSp.put("ACCOUNT_TOPH", acc_Toph);
			tempSp.put("SENDER", sender);
			tempSp.put("SENDER_MEMBER", senderMbr);
			tempSp.put("MSG_FUNCTION_OID", msgFncOid);
			tempSp.put("MESSAGE_OID", msgOid);
			tempSp.put("MESSAGE_SEQ_NO", "1");
			tempSp.put("SENDER_REFERENCE", inSp.getAsString("SENDER_REFERENCE"));
			tempSp.put("OPERATION_REF", operationReference);

			tempSp.put("TYPE", inSp.getAsString("TYPE"));
			tempSp.put("PURPOSE", inSp.getAsString("PURPOSE"));
			tempSp.put("MESSAGE_ID", inSp.get("MESSAGE_ID").toString());

			tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody sbArr[] = creationRedemptionBody
					.getSecurityBodyArray();

			// Order Seq. No controlu
			ArrayList orderSeqNoList = new ArrayList();
			for (int i = 0; i < sbArr.length; i++) {
				String orderSeqNo = sbArr[i].getOrderSeqNo().toString();
				if (!orderSeqNoList.contains(orderSeqNo)) {
					orderSeqNoList.add(orderSeqNo);
				}
				else {
					throw new KSPException(M068_errorCode, "");
				}
			}

			// Servisi cagiralim ...
			for (int i = 0; i < sbArr.length; i++) {

				tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.CreationRedemptionBody.SecurityBody sb = sbArr[i];
				tempSp.put("HS_TABLE", i, "HS_ADD_DEF_CODE", sb.getSecAddDef().toString());
				tempSp.put("HS_TABLE", i, "HS_ISIN", sb.getISIN().toString());
				tempSp.put("HS_TABLE", i, "HS_MIC", sb.getMIC().toString());
				tempSp.put("HS_TABLE", i, "HS_AMOUNT", sb.getAmount().toString());
				tempSp.put("HS_TABLE", i, "HS_ORDER_INDEX", sb.getOrderSeqNo().toString());

			}

			tempSp.setServiceName(MksServiceEnum.SERVICE_BF_CREATION_REDEMTION);

			try {
				ServiceExecuter.execute(tempSp);

			}
			catch (KSPException e) {

				MkkLogger.log(MkkLevel.WARN, "BF12WS", e);

				ETFUtil.call_NOTIFICATION_MAKE_NOTIFICATION(tempSp, operationReference, e.getCode(), "", true);

				throw e;
			}

		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	}
}
