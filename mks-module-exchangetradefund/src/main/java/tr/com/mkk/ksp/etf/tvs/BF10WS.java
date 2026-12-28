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
import tr.com.mkk.ksp.etf.BF10;
import tr.com.mkk.ksp.etf.internal.ETFConstants;
import tr.com.mkk.ksp.etf.internal.ETFUtil;
import tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author aguner
 *
 *         BF10 WebService için yazılmış bir sınıf .
 */
public class BF10WS implements ErrorConstants {

	/**
	 * BF10 blokaj koyma ve blokaj kaldırma işlemine karşılık gelen XML mesajını işleyen metod.
	 * 
	 * @author aguner
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	public static SP processMessage(SP inSp) throws KSPException {
		SP outSp = new SP();
		SP tempSp = new SP();

		tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon borsaEndexFon = null;

		try {

			borsaEndexFon = ((BorsaEndeksFonDocument) Tools.unmarshal(inSp.getAsString("XML"))).getBorsaEndeksFon();

			tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody endexTradeFundBody = borsaEndexFon
					.getEndexTradeFundBody();
			tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody blokageBody = endexTradeFundBody
					.getBlokageBody();

			String operationReference = blokageBody.getReference().toString();
			String mbrCode = blokageBody.getMemberCode().toString();
			String subAccNo = blokageBody.getSubAccNo().toString();
			String accNo = blokageBody.getAccountNo().toString();
			String sender = inSp.getAsString("SENDER");
			String senderMbr = inSp.getAsString("SENDER_MEMBER");
			String msgOid = inSp.getAsString("MESSAGE_OID");
			String msgFncOid = inSp.getAsString("MSG_FUNCTION_OID");
			String operationType = inSp.getAsString("PURPOSE");

			if (operationType.equals(ETFConstants.BF10_PURPOSE)) {
				operationType = "G";
			}
			else {
				operationType = "I";
			}

			tempSp = new SP();
			tempSp.put("MEMBER_CODE", mbrCode);
			tempSp.put("ACCOUNT_CODE", accNo);
			tempSp.put("SUB_ACCOUNT_CODE", subAccNo);
			tempSp.put("SENDER", sender);
			tempSp.put("SENDER_MEMBER", senderMbr);
			tempSp.put("MESSAGE_OID", msgOid);
			tempSp.put("MSG_FUNCTION_OID", msgFncOid);
			tempSp.put("ORDER_INDEX", "1");
			tempSp.put("MESSAGE_SEQ_NO", "1");

			SP orderFreeCheckSP = BF10.orderFreeCheck(tempSp);

			tempSp.putAll(orderFreeCheckSP);

			if (operationType.equals("G")) {
				tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody sbArr[] = blokageBody
						.getSecurityBodyArray();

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

				for (int i = 0; i < sbArr.length; i++) {
					tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody sb = sbArr[i];

					tempSp.put("ISIN", sb.getISIN().toString());
					tempSp.put("MIC", sb.getMIC().toString());
					tempSp.put("ADD_DEF_CODE", sb.getSecAddDef().toString());
					tempSp.put("AMOUNT", sb.getAmount().toString());
					String orderIndex = sb.getOrderSeqNo().toString();
					tempSp.put("ORDER_SEQ_NO", orderIndex);

					tempSp.setServiceName(MksServiceEnum.SERVICE_BF_NEW_BLOKAGE);
					try {
						ServiceExecuter.execute(tempSp);
					}
					catch (KSPException e) {

						MkkLogger.log(MkkLevel.WARN, "BF10WS", e);

						tempSp = new SP();
						tempSp.put("MESSAGE_ID", inSp.get("MESSAGE_ID").toString());
						tempSp.put("ERROR_CODE", e.getCode());
						tempSp.put("MESSAGE_OID", msgOid);
						tempSp.put("MSG_FUNCTION_OID", msgFncOid);
						tempSp.put("ORDER_INDEX", operationReference);
						tempSp.put("SENDER_REFERENCE", inSp.getAsString("SENDER_REFERENCE"));
						tempSp.put("SENDER_MEMBER", senderMbr);
						tempSp.put("TYPE", inSp.getAsString("TYPE"));
						tempSp.put("PURPOSE", inSp.getAsString("PURPOSE"));

						ETFUtil.call_NOTIFICATION_MAKE_NOTIFICATION(tempSp, operationReference, e.getCode(), "", true);

						throw e;
					}

				}

			}
			else if (operationType.equals("I")) {
				tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody sbArr[] = blokageBody
						.getSecurityBodyArray();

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

				for (int i = 0; i < sbArr.length; i++) {
					tr.com.mkk.ksp.etf.message.bf.v0005.BorsaEndeksFonDocument.BorsaEndeksFon.EndexTradeFundBody.BlokageBody.SecurityBody sb = sbArr[i];

					tempSp.put("ISIN", sb.getISIN().toString());
					tempSp.put("MIC", sb.getMIC().toString());
					tempSp.put("ADD_DEF_CODE", sb.getSecAddDef().toString());
					tempSp.put("AMOUNT", sb.getAmount().toString());
					String orderIndex = sb.getOrderSeqNo().toString();
					tempSp.put("ORDER_SEQ_NO", orderIndex);

					tempSp.setServiceName(MksServiceEnum.SERVICE_BF_CANCEL_BLOKAGE);
					try {
						ServiceExecuter.executeInNewTx(tempSp);
					}
					catch (KSPException e) {

						MkkLogger.log(MkkLevel.WARN, "BF10WS", e);

						tempSp = new SP();
						tempSp.put("MESSAGE_ID", inSp.get("MESSAGE_ID").toString());
						tempSp.put("ERROR_CODE", e.getCode());
						tempSp.put("MESSAGE_OID", msgOid);
						tempSp.put("MSG_FUNCTION_OID", msgFncOid);
						tempSp.put("ORDER_INDEX", operationReference);
						tempSp.put("SENDER_REFERENCE", inSp.getAsString("SENDER_REFERENCE"));
						tempSp.put("SENDER_MEMBER", senderMbr);
						tempSp.put("TYPE", inSp.getAsString("TYPE"));
						tempSp.put("PURPOSE", inSp.getAsString("PURPOSE"));

						ETFUtil.call_NOTIFICATION_MAKE_NOTIFICATION(tempSp, operationReference, e.getCode(), "", true);

						throw e;
					}

				}
			}

			tempSp = new SP();
			tempSp.put("MESSAGE_ID", inSp.get("MESSAGE_ID").toString());
			tempSp.put("ERROR_CODE", ErrorConstants._0000_errorCode);
			tempSp.put("MESSAGE_OID", msgOid);
			tempSp.put("MSG_FUNCTION_OID", msgFncOid);
			tempSp.put("ORDER_INDEX", operationReference);
			tempSp.put("SENDER_REFERENCE", inSp.getAsString("SENDER_REFERENCE"));
			tempSp.put("SENDER_MEMBER", senderMbr);

			tempSp.put("TYPE", inSp.getAsString("TYPE"));
			tempSp.put("PURPOSE", inSp.getAsString("PURPOSE"));

			ETFUtil.call_NOTIFICATION_MAKE_NOTIFICATION(tempSp, operationReference, ErrorConstants._0000_errorCode, "", false);

		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;
	}
}
