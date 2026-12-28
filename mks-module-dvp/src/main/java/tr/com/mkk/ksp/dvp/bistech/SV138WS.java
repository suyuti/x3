package tr.com.mkk.ksp.dvp.bistech;

import java.math.BigDecimal;

import swiftNetBusinessEnvelope.RequestPayloadDocument;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.dvp.internal.DVPConstants;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.ksp.dvp.orm.DVPContract;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05;

public class SV138WS {

	public static SP processMessage(SP spin) throws KSPException {

		SecuritiesSettlementTransactionInstructionV05 msg = null;
		String txID = "";
		String addDefCode = "";
		String tradId = "";
		try {

			msg = ((RequestPayloadDocument) Tools.unmarshal(spin.getAsString("XML"))).getRequestPayload().getDocument().getSctiesSttlmTxInstr();

			if (spin.existsKey("XML"))
				spin.remove("XML");

			txID = msg.getTxId();
			addDefCode = msg.getSttlmTpAndAddtlParams().getCmonId();
			tradId = msg.getTradDtls().getTradIdArray(0) != null ? msg.getTradDtls().getTradIdArray(0).toString() : "";
			spin.put("TX_ID", txID);
			spin.put("TRAD_ID", tradId);
			spin.put("DVP_CONTRACTNO", msg.getTradDtls().getTradIdArray().length > 0 ? msg.getTradDtls().getTradIdArray(0) : "");
			spin.put("POOL_ID", getPoolID(msg));
			spin.put("POOL_INST_NO", msg.getNbCounts() != null ? msg.getNbCounts().getTtlNb().getCurInstrNb() : "");
			spin.put("POOL_TOTAL_NO", msg.getNbCounts() != null ? msg.getNbCounts().getTtlNb().getTtlOfLkdInstrs() : "");
			spin.put("VALOR_DATE", msg.getTradDtls().getSttlmDt().getDt().getDt().toString());
			spin.put("SDR_MBR", getSenderMember(msg));
			spin.put("RCV_MBR", getReceiverMember(msg));
			spin.put("SDR_ACC", msg.getQtyAndAcctDtls().getSfkpgAcct().getId());
			spin.put("RCV_ACC", msg.getRcvgSttlmPties().getPty1().getSfkpgAcct().getId());
			spin.put("ISIN", msg.getFinInstrmId().getISIN());
			spin.put("MIC", DVPUtil.getMicByIsin(msg.getFinInstrmId().getISIN().toString()));
			spin.put("ADD_DEF_CODE", addDefCode);
			spin.put("DVP_AMOUNT", getDvpAmount(msg));
			spin.put("CASH_AMOUNT", msg.getSttlmAmt().getAmt().getBigDecimalValue());
			spin.put("REL_TX_ID", "");
			spin.put("LINK_CCP_INST_NO", "");
			spin.put("LINK_NET_AMOUNT", "");
			spin.put("LINK_MBR", "");
			spin.put("LINK_ACC", "");
			spin.put("PARTIAL", msg.getSttlmParams().getPrtlSttlmInd().toString());
			spin.put("CHAIN_STATUS", KSPConstants.OP_STAT_GIRIS);
			spin.put("MBR_AMOUNT_TEXT", msg.getTradDtls().getSttlmInstrPrcgAddtlDtls());
			spin.put("ACCT_SVCR_TXID", msg.getLnkgsArray(0) != null ? msg.getLnkgsArray(0).getRef().getAcctSvcrTxId() : "");
			spin.put("TRAD_DT", msg.getTradDtls().getTradDt() != null ? msg.getTradDtls().getTradDt().getDt().getDt().toString() : "");
			spin.put("RCV_BIC", msg.getRcvgSttlmPties().getPty1().getId().getAnyBIC() != null ? msg.getRcvgSttlmPties().getPty1().getId().getAnyBIC()
					: msg.getRcvgSttlmPties().getPty1().getId().getPrtryId().getId());
			String bic[] = msg.getTradDtls().getSttlmInstrPrcgAddtlDtls().split("/");

			String mbrIdOid = "";
			try {
				mbrIdOid = DVPUtil.getMbrIdOidFromMbrBicCode(bic[2], KSPConstants.BIC_CODE_CENTER);
			}
			catch (Exception e) {
				mbrIdOid = DVPUtil.getMbrIdOidFromMbrBicCode(bic[2], KSPConstants.BIC_CODE_BRANCH);
			}

			spin.put("MBR_ID", CacheHelper.getCacheByOid(mbrIdOid, Member.class).getMbrId() + "-AKTAH-SERB");

			MkkLogger.log(MkkLevel.INFO, "SV130WS emir : " +
					"MESSAGE_OID : " + spin.getAsString("MESSAGE_OID") + " " +
					"TX_ID : " + spin.getAsString("TX_ID") + " " +
					"POOL_ID : " + spin.getAsString("POOL_ID") + " " +
					"RCV_MBR_CODE : " + spin.getAsString("RCV_MBR") + " " +
					"VALOR_DATE : " + spin.getAsString("VALOR_DATE") + " " +
					"TRANSFER_AMOUNT : " + spin.getAsString("DVP_AMOUNT") + " " +
					"ISIN: " + spin.getAsString("ISIN"));

			spin.setServiceName(MksServiceEnum.SV_SV138_PROCESS_EXST_MESSAGE);
			ServiceExecuter.execute(spin);

		}
		catch (Exception e) {
			spin.put("BLOCKAGE_TX_ID", txID);
			spin.put("MKK_INST_ADD_DEF_CODE", addDefCode);
			String excCode = (e instanceof KSPException) ? ((KSPException) e).getCode() : new KSPException(e).getCode();
			DVPContract dvpc = DVPUtil.getDVPContractByContractNoWithoutSLStat(spin.getAsString("DVP_CONTRACTNO"));
			spin.put("BLOCKAGE_TX_ID", dvpc.getExstTxId());
			spin.put("MKK_INST_ADD_DEF_CODE", addDefCode);
			spin.put("EXRC_EXSC", DVPConstants.TYPE_EXRC);
			spin.put("TRAD_ID", tradId);
			SP spCheck = DVPUtil.checkSafeOtherCodes(excCode);
			String excCodeDefined = spCheck.getAsString("EXC_CODE_DEFINED");
			if (e instanceof KSPException && spCheck.existsKey("OTHR")) {
				DVPUtil.cancelInstructionTTSV(excCode, spin);
			}
			spin.putAll(spCheck);
			spin.put(excCodeDefined, excCodeDefined);
			spin.remove("MSG_FUNCTION_OID");
			spin.remove("PURPOSE");
			if (!excCodeDefined.equals(KSPConstants.BISTECH_NOTDEFINED)) {
				spin.put("PURPOSE", DVPConstants.PURPOSE_SEND_SECURITIES_TO_XCSD_BISTECH);
			}
			else {
				spin.put("PURPOSE", DVPConstants.PURPOSE_SEND_SECURITIES_TO_XCSD_BISTECH_ERROR);
			}

			DVPUtil.makeNotificationNewTx(excCode, spin);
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
		if (msg.getLnkgsArray() != null && msg.getLnkgsArray().length != 0) {
			return msg.getLnkgsArray(0).getRef().getPoolId();
		}

		return "";
	}
}