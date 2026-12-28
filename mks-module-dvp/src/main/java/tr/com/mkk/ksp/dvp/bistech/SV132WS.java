package tr.com.mkk.ksp.dvp.bistech;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCT_SVCR_TXID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BLOCKAGE_TX_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CASH_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHAIN_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CREDIT_TOTAL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEBIT_TOTAL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DVP_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DVP_CONTRACTNO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LINK_ACC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LINK_CCP_INST_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LINK_MBR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LINK_NET_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_AMOUNT_TEXT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARTIAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_POOL_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_POOL_INST_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_POOL_TOTAL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_ACC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_BIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_MBR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REL_TX_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SDR_ACC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SDR_MBR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRAD_DT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRAD_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TX_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALOR_DATE;

import java.math.BigDecimal;

import swiftNetBusinessEnvelope.RequestPayloadDocument;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.dvp.internal.DVPConstants;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05;

public class SV132WS {

	public static SP processMessage(SP spin) throws KSPException {

		SecuritiesSettlementTransactionInstructionV05 msg = null;
		String txID = "";
		String addDefCode = "";
		try {

			msg = ((RequestPayloadDocument) Tools.unmarshal(spin.getAsString("XML"))).getRequestPayload().getDocument().getSctiesSttlmTxInstr();

			if (spin.existsKey("XML"))
				spin.remove("XML");

			txID = msg.getTxId();
			addDefCode = msg.getSttlmTpAndAddtlParams().getCmonId();

			spin.put(PARAM_KEY_TX_ID, txID);
			spin.put(PARAM_KEY_TRAD_ID, msg.getTradDtls().getTradIdArray(0) != null ? msg.getTradDtls().getTradIdArray(0) : "");
			spin.put(PARAM_KEY_DVP_CONTRACTNO, msg.getTradDtls().getTradIdArray().length > 0 ? msg.getTradDtls().getTradIdArray(0) : "");
			spin.put(PARAM_KEY_POOL_ID, getPoolID(msg));
			spin.put(PARAM_KEY_POOL_INST_NO, msg.getNbCounts() != null ? msg.getNbCounts().getTtlNb().getCurInstrNb() : "");
			spin.put(PARAM_KEY_POOL_TOTAL_NO, msg.getNbCounts() != null ? msg.getNbCounts().getTtlNb().getTtlOfLkdInstrs() : "");
			spin.put(PARAM_KEY_VALOR_DATE, msg.getTradDtls().getSttlmDt().getDt().getDt().toString());
			spin.put(PARAM_KEY_SDR_MBR, getSenderMember(msg));
			spin.put(PARAM_KEY_RCV_MBR, getReceiverMember(msg));
			spin.put(PARAM_KEY_SDR_ACC, msg.getQtyAndAcctDtls().getSfkpgAcct().getId());
			spin.put(PARAM_KEY_RCV_ACC, msg.getRcvgSttlmPties().getPty1().getSfkpgAcct().getId());
			spin.put(PARAM_KEY_ISIN, msg.getFinInstrmId().getISIN());
			spin.put(PARAM_KEY_ADD_DEF_CODE, addDefCode);
			spin.put(PARAM_KEY_DVP_AMOUNT, getDvpAmount(msg));
			spin.put(PARAM_KEY_CASH_AMOUNT, msg.getSttlmAmt().getAmt().getBigDecimalValue());
			spin.put(PARAM_KEY_REL_TX_ID, "");
			spin.put(PARAM_KEY_LINK_CCP_INST_NO, "");
			spin.put(PARAM_KEY_LINK_NET_AMOUNT, "");
			spin.put(PARAM_KEY_LINK_MBR, "");
			spin.put(PARAM_KEY_LINK_ACC, "");
			spin.put(PARAM_KEY_PARTIAL, msg.getSttlmParams().getPrtlSttlmInd().toString());
			spin.put(PARAM_KEY_CHAIN_STATUS, KSPConstants.OP_STAT_GIRIS);
			spin.put(PARAM_KEY_MBR_AMOUNT_TEXT, msg.getTradDtls().getSttlmInstrPrcgAddtlDtls());
			spin.put(PARAM_KEY_ACCT_SVCR_TXID, msg.getLnkgsArray(0) != null ? msg.getLnkgsArray(0).getRef().getAcctSvcrTxId() : "");
			spin.put(PARAM_KEY_TRAD_DT, msg.getTradDtls().getTradDt() != null ? msg.getTradDtls().getTradDt().getDt().getDt().toString() : "");
			spin.put(PARAM_KEY_RCV_BIC, msg.getRcvgSttlmPties().getPty1().getId().getAnyBIC() != null ? msg.getRcvgSttlmPties().getPty1().getId().getAnyBIC() : msg.getRcvgSttlmPties().getPty1().getId().getPrtryId().getId());
			
			String[] bic = msg.getTradDtls().getSttlmInstrPrcgAddtlDtls().split("/");
			String creditTotalNo = bic[9];
			String debitTotalNo = bic[10];
			spin.put(PARAM_KEY_CREDIT_TOTAL_NO, creditTotalNo);
			spin.put(PARAM_KEY_DEBIT_TOTAL_NO, debitTotalNo);
			
			String mbrIdOid = "";
			try {
				mbrIdOid = DVPUtil.getMbrIdOidFromMbrBicCode(bic[2], KSPConstants.BIC_CODE_CENTER);
			}
			catch (Exception e) {
				mbrIdOid = DVPUtil.getMbrIdOidFromMbrBicCode(bic[2], KSPConstants.BIC_CODE_BRANCH);
			}

			spin.put(PARAM_KEY_MBR_ID, CacheHelper.getCacheByOid(mbrIdOid, Member.class).getMbrId() + "-AKTAH-SERB");

			MkkLogger.log(MkkLevel.INFO, "SV130WS emir : " +
					"MESSAGE_OID : " + spin.getAsString(PARAM_KEY_MESSAGE_OID) + " " +
					"TX_ID : " + spin.getAsString(PARAM_KEY_TX_ID) + " " +
					"POOL_ID : " + spin.getAsString(PARAM_KEY_POOL_ID) + " " +
					"RCV_MBR_CODE : " + spin.getAsString(PARAM_KEY_RCV_MBR) + " " +
					"VALOR_DATE : " + spin.getAsString(PARAM_KEY_VALOR_DATE) + " " +
					"TRANSFER_AMOUNT : " + spin.getAsString(PARAM_KEY_DVP_AMOUNT) + " " +
					"ISIN: " + spin.getAsString(PARAM_KEY_ISIN));

			spin.setServiceName(MksServiceEnum.SV_SAVE_BISTECH_MSG_DETAILS);
			ServiceExecuter.execute(spin);
		}
		catch (Exception e) {
			if (!spin.getAsString(PARAM_KEY_PURPOSE).equals(DVPConstants.PURPOSE_SENDER_EXST_BISTECH)) {
				spin.put(PARAM_KEY_BLOCKAGE_TX_ID, txID);
				spin.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE, addDefCode);
				spin.put(PARAM_KEY_TYPE, KSPConstants.SARTLI_VIRMAN);
				spin.put(PARAM_KEY_PURPOSE, DVPConstants.PURPOSE_COMMON_ERROR_BISTECH);
				spin.put(PARAM_KEY_MSG_FUNCTION_OID, new MsgFunctionModel().findByMsgFunction(DVPConstants.PURPOSE_COMMON_ERROR_BISTECH).getObjid());
				DVPUtil.makeNotificationNewTx(((KSPException) e).getCode(), spin);
			}
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	private static String getSenderMember(SecuritiesSettlementTransactionInstructionV05 msg) throws KSPException {
		String senderMember = "";
		if (msg.getQtyAndAcctDtls().getAcctOwnr() != null) {
			if (msg.getQtyAndAcctDtls().getAcctOwnr().getAnyBIC() != null)
				senderMember = DVPUtil.getMbrIDFromBic(msg.getQtyAndAcctDtls().getAcctOwnr().getAnyBIC());
			else if (msg.getQtyAndAcctDtls().getAcctOwnr().getPrtryId().getId() != null)
				senderMember = msg.getQtyAndAcctDtls().getAcctOwnr().getPrtryId().getId();
		}

		return senderMember;
	}

	private static String getReceiverMember(SecuritiesSettlementTransactionInstructionV05 msg) throws KSPException {
		String receiverMember = "";
		if (msg.getRcvgSttlmPties().getPty1().getId() != null) {
			if (msg.getRcvgSttlmPties().getPty1().getId().getAnyBIC() != null)
				receiverMember = DVPUtil.getMbrIDFromBic(msg.getRcvgSttlmPties().getPty1().getId().getAnyBIC());
			else if (msg.getRcvgSttlmPties().getPty1().getId().getPrtryId().getId() != null)
				receiverMember = msg.getRcvgSttlmPties().getPty1().getId().getPrtryId().getId();
		}

		return receiverMember;
	}

	private static BigDecimal getDvpAmount(SecuritiesSettlementTransactionInstructionV05 msg) {
		if (msg.getQtyAndAcctDtls().getSttlmQty().getQty().getUnit() != null)
			return msg.getQtyAndAcctDtls().getSttlmQty().getQty().getUnit();
		else if (msg.getQtyAndAcctDtls().getSttlmQty().getQty().getFaceAmt() != null)
			return msg.getQtyAndAcctDtls().getSttlmQty().getQty().getFaceAmt();

		return null;
	}

	private static String getPoolID(SecuritiesSettlementTransactionInstructionV05 msg) {
		if (msg.getLnkgsArray() != null && msg.getLnkgsArray().length != 0)
			return msg.getLnkgsArray(0).getRef().getPoolId();

		return "";
	}
}