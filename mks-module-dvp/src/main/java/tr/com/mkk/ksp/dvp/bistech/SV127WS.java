/*
 * Created on 17.Nis.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dvp.bistech;

import swiftNetBusinessEnvelope.RequestPayloadDocument;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.dvp.internal.DVPConstants;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05;

/**
 * 
 * @author aaytar
 *
 */
public class SV127WS {

	public static SP processMessage(SP spIn) throws KSPException {

		SecuritiesSettlementTransactionInstructionV05 msg = null;
		String txId = "";
		String addDefCode = "";

		try {
			// SV mesajlarında ektanım ya da parçalılık bilgisi gelmemesi ya da
			// hatalı gelmesi durumlarında hata (sese024 ile rejection)
			// dönülmesi sağlanmalıdır.

			msg = ((RequestPayloadDocument) Tools.unmarshal(spIn.getAsString("XML"))).getRequestPayload().getDocument().getSctiesSttlmTxInstr();

			txId = msg.getTxId();
			addDefCode = (null != msg.getSttlmTpAndAddtlParams().getCmonId()) ? msg.getSttlmTpAndAddtlParams().getCmonId()
					: KSPConstants.ADD_DEF_CODE_A;

			DVPUtil.validateSVMessage(msg);

			spIn.put("CONTRACT_NO", msg.getTradDtls().getTradIdArray(0));
			spIn.put("ISIN", msg.getFinInstrmId().getISIN().toString());
			spIn.put("MIC", DVPUtil.getMicByIsin(msg.getFinInstrmId().getISIN().toString()));
			spIn.put("RCV_ACC_NO", msg.getRcvgSttlmPties().getPty1().getSfkpgAcct().getId());
			spIn.put("RCV_SUB_ACC_NO", KSPConstants.SERBEST);
			spIn.put("RCV_MBR_ID", null != msg.getRcvgSttlmPties().getPty1().getId().getPrtryId()
					? msg.getRcvgSttlmPties().getPty1().getId().getPrtryId().getId() : "");
			spIn.put("MKK_INST_ADD_DEF_CODE", addDefCode);
			spIn.put("SEC_UNIT", null != msg.getQtyAndAcctDtls().getSttlmQty().getQty().getUnit()
					? msg.getQtyAndAcctDtls().getSttlmQty().getQty().getUnit() : msg.getQtyAndAcctDtls().getSttlmQty().getQty().getFaceAmt());
			spIn.put("SDR_ACC_NO", msg.getQtyAndAcctDtls().getSfkpgAcct().getId());
			spIn.put("SDR_SUB_ACC_NO", KSPConstants.SERBEST);
			spIn.put("SDR_MBR_ID",
					null != msg.getQtyAndAcctDtls().getAcctOwnr().getPrtryId() ? msg.getQtyAndAcctDtls().getAcctOwnr().getPrtryId().getId() : "");
			spIn.put("VALOR_DATE", msg.getTradDtls().getSttlmDt().getDt().getDt().toString());
			spIn.put("IS_PIECE_BLOCKAGE", msg.getSttlmParams().getPrtlSttlmInd().toString());
			spIn.put("senderBIC", null != msg.getQtyAndAcctDtls().getAcctOwnr().getAnyBIC() ? msg.getQtyAndAcctDtls().getAcctOwnr().getAnyBIC() : "");
			spIn.put("rcvBIC",
					null != msg.getRcvgSttlmPties().getPty1().getId().getAnyBIC() ? msg.getRcvgSttlmPties().getPty1().getId().getAnyBIC() : "");
			spIn.put("CASH_AMOUNT", msg.getSttlmAmt().getAmt().getBigDecimalValue());
			spIn.put("BLOCKAGE_TX_ID", msg.getTxId());
			spIn.put("TEXT", msg.getTradDtls().getSttlmInstrPrcgAddtlDtls());

			spIn.setServiceName(MksServiceEnum.SV127_CLRD_DVP_MAKE);
			ServiceExecuter.executeInNewTx(spIn);

		}
		catch (Exception e) {
			String excCode = (e instanceof KSPException) ? ((KSPException) e).getCode() : new KSPException(e).getCode();
			SP spCheck = DVPUtil.checkSafeOtherCodes(excCode);
			spIn.putAll(spCheck);
			spIn.put("BLOCKAGE_TX_ID", txId);
			spIn.put("MKK_INST_ADD_DEF_CODE", addDefCode);

			String excCodeDefined = spCheck.getAsString("EXC_CODE_DEFINED");
			spIn.putAll(spCheck);
			spIn.put(excCodeDefined, excCodeDefined);
			spIn.remove("MSG_FUNCTION_OID");
			spIn.remove("PURPOSE");

			if (!excCodeDefined.equals(KSPConstants.BISTECH_NOTDEFINED)) {
				spIn.put("PURPOSE", DVPConstants.PURPOSE_MAKE_LINK_DVP_BISTECH);
			}
			else {
				spIn.put("PURPOSE", DVPConstants.PURPOSE_SEND_DVP_CONTRACTS_BISTECH_ERROR);
				// For Zabbix
				MkkLogger.log(MkkLevel.WARN, "Safe Other Dışı Blokaj Hatası alınmıştır >> ZABBIX_MC006");
			}

			DVPUtil.makeNotificationNewTx(excCode, spIn);
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
}
