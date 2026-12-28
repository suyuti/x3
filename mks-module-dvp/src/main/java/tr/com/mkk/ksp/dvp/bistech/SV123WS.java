package tr.com.mkk.ksp.dvp.bistech;

import org.apache.commons.lang3.StringUtils;

import swiftNetBusinessEnvelope.RequestPayloadDocument;
import swiftNetBusinessEnvelope.RequestPayloadType;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.dvp.internal.DVPConstants;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.ksp.dvp.orm.DVPContract;
import x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05;
import x05.x001.x025.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionConfirmationV05;

public class SV123WS implements DVPConstants {

	/**
	 * Web Servis : SV123 SV GERÇEKLEŞTİRME-TAKASBANK REALIZE_LINK_DVP_NASDAQ
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processMessage(SP spIn) throws KSPException {

		String xmlMessage = spIn.getAsString("XML");
		RequestPayloadType mess = null;
		SecuritiesSettlementTransactionInstructionV05 msgTransaction = null;
		SecuritiesSettlementTransactionConfirmationV05 msgConfirmation = null;
		String realizeTxId = "";
		String addDefCode = "";

		String tradId = "";
		try {
			mess = ((RequestPayloadDocument) Tools.unmarshal(xmlMessage)).getRequestPayload();

			if (mess.getAppHdr().getMsgDefIdr().equals("sese.025.001.05")) {
				msgConfirmation = ((RequestPayloadDocument) Tools.unmarshal(spIn.getAsString("XML"))).getRequestPayload().getDocument4().getSctiesSttlmTxConf();

				realizeTxId = msgConfirmation.getTxIdDtls().getAcctSvcrTxId();
				spIn.put("ISIN", msgConfirmation.getFinInstrmId().getISIN().toString());
				spIn.put("MIC", DVPUtil.getMicByIsin(msgConfirmation.getFinInstrmId().getISIN().toString()));
				spIn.put("BLOCKAGE_TX_ID", msgConfirmation.getTxIdDtls().getAcctOwnrTxId());
				spIn.put("RELIAZE_TX_ID", realizeTxId);
				String contractNo[] = StringUtils.split(msgConfirmation.getTradDtls().getSttlmInstrPrcgAddtlDtls(), "/");
				spIn.put("CONTRACT_NO", contractNo[3]);
				spIn.put("MSG_TYPE", "RECEIVER");
				spIn.put("ID_TYPE", msgConfirmation.getSttlmParams().getSctiesTxTp().getPrtry().getId());
			}
			else if (mess.getAppHdr().getMsgDefIdr().equals("sese.023.001.05")) {
				msgTransaction = ((RequestPayloadDocument) Tools.unmarshal(spIn.getAsString("XML"))).getRequestPayload().getDocument().getSctiesSttlmTxInstr();

				spIn.put("ISIN", msgTransaction.getFinInstrmId().getISIN().toString());
				spIn.put("MIC", DVPUtil.getMicByIsin(msgTransaction.getFinInstrmId().getISIN().toString()));
				spIn.put("RELIAZE_TX_ID", msgTransaction.getTxId());
				String text = msgTransaction.getTradDtls().getSttlmInstrPrcgAddtlDtls();
				String textPart[] = StringUtils.split(text, "/");
				tradId = textPart[3].toString();
				String contractNo[] = StringUtils.split(msgTransaction.getTradDtls().getSttlmInstrPrcgAddtlDtls(), "/");
				spIn.put("CONTRACT_NO", contractNo[3]);
				spIn.put("ID_TYPE", msgTransaction.getSttlmParams().getSctiesTxTp().getPrtry().getId());
				spIn.put("MSG_TYPE", "SENDER");
			}

			spIn.setServiceName(MksServiceEnum.SV123_REALIZE_LINK_DVP_BISTECH);
			ServiceExecuter.executeInNewTx(spIn);

		}
		catch (Exception e) {

			String excCode = (e instanceof KSPException) ? ((KSPException) e).getCode() : new KSPException(e).getCode();
			DVPContract dvpc = DVPUtil.getDVPContractByContractNoWithoutSLStat(spIn.getAsString("CONTRACT_NO"));
			spIn.put("BLOCKAGE_TX_ID", dvpc.getExstTxId());
			spIn.put("MKK_INST_ADD_DEF_CODE", addDefCode);
			spIn.put("TRAD_ID", tradId);

			DVPUtil.makeNotificationNewTx(excCode, spIn);
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}
