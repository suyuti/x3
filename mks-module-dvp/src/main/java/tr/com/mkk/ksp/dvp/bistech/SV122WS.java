package tr.com.mkk.ksp.dvp.bistech;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BLOCKAGE_TX_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL_TX_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTRACT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXRC_EXSC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_ADDTL_DTLS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_PIECE_BLOCKAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_BIC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_SENDER_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SDR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SDR_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_UNIT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TX_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALOR_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML;

import org.apache.commons.lang3.StringUtils;

import swiftNetBusinessEnvelope.RequestPayloadDocument;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.dvp.internal.DVPConstants;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import x05.x001.x023.isoStdIso20022TechXsdSese.SecuritiesSettlementTransactionInstructionV05;

public class SV122WS implements DVPConstants {

	/**
	 * Web Servis : SV122 SV GERÇEKLEŞTİRME-TAKASBANK
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	public static SP processMessage(SP spIn) throws KSPException {

		String txId = "";
		String senderReference = "";

		try {

			String xmlMessage = spIn.getAsString(PARAM_KEY_XML);

			senderReference = spIn.getAsString(PARAM_KEY_SENDER_REFERENCE);
			MkkLogger.log(MkkLevel.INFO, PARAM_KEY_REFERENCE + senderReference + " SV122WS processMessage basladi!");

			SecuritiesSettlementTransactionInstructionV05 mess = ((RequestPayloadDocument) Tools.unmarshal(xmlMessage)).getRequestPayload().getDocument().getSctiesSttlmTxInstr();

			spIn.put(PARAM_KEY_ORDER_INDEX, 0);

			txId = mess.getTxId();
			spIn.put(PARAM_KEY_SENDER_REF, txId);

			spIn.put(PARAM_KEY_MIC, DVPUtil.getMicByIsin(mess.getFinInstrmId().getISIN()));
			spIn.put(PARAM_KEY_ISIN, mess.getFinInstrmId().getISIN());
			spIn.put(PARAM_KEY_MKK_INST_ADD_DEF_CODE, null != mess.getSttlmTpAndAddtlParams().getCmonId() ? mess.getSttlmTpAndAddtlParams().getCmonId() : KSPConstants.ADD_DEF_CODE_A);
			spIn.put(PARAM_KEY_CONTRACT_NO, mess.getTradDtls().getTradIdArray(0));
			
			String rcvMbr = (null != mess.getRcvgSttlmPties().getPty1().getId().getPrtryId()) ? mess.getRcvgSttlmPties().getPty1().getId().getPrtryId().getId()
					: CacheHelper.getCacheByOid(DVPUtil.getMbrIdOidFromMbrBicCode(mess.getRcvgSttlmPties().getPty1().getId().getAnyBIC(), KSPConstants.BIC_CODE_BRANCH), Member.class).getMbrId();
			spIn.put(PARAM_KEY_RCV_MBR_ID, rcvMbr);
			
			spIn.put(PARAM_KEY_SEC_UNIT, null != mess.getQtyAndAcctDtls().getSttlmQty().getQty().getUnit() ? mess.getQtyAndAcctDtls().getSttlmQty().getQty().getUnit() : mess.getQtyAndAcctDtls().getSttlmQty().getQty().getFaceAmt());
			spIn.put(PARAM_KEY_SDR_ACC_NO, mess.getQtyAndAcctDtls().getSfkpgAcct().getId());
			
			String sdrMbr = (null != mess.getQtyAndAcctDtls().getAcctOwnr().getPrtryId()) ? mess.getQtyAndAcctDtls().getAcctOwnr().getPrtryId().getId()
					: CacheHelper.getCacheByOid(DVPUtil.getMbrIdOidFromMbrBicCode(mess.getQtyAndAcctDtls().getAcctOwnr().getAnyBIC(), KSPConstants.BIC_CODE_BRANCH), Member.class).getMbrId();
			spIn.put(PARAM_KEY_SDR_MBR_ID, sdrMbr);
			
			spIn.put(PARAM_KEY_VALOR_DATE, mess.getTradDtls().getSttlmDt().getDt().toString());
			spIn.put(PARAM_KEY_IS_PIECE_BLOCKAGE, mess.getSttlmParams().getPrtlSttlmInd().toString());
			String[] rcvAcc = StringUtils.split(mess.getRcvgSttlmPties().getPty1().getSfkpgAcct().getId(), "-");
			
			String rcvAccountNo;
			if (rcvAcc.length == 1)
			    rcvAccountNo = rcvAcc[0];
			else if (rcvAcc.length > 3)
			    rcvAccountNo = rcvAcc[1] + "-" + rcvAcc[2];
			else
			    rcvAccountNo = rcvAcc[1];
			
			spIn.put(PARAM_KEY_RCV_ACC_NO, rcvAccountNo);
			
			String[] sdrAcc = StringUtils.split(spIn.getAsString(PARAM_KEY_SDR_ACC_NO), "-");
			
			String sdrAccountNo;
			if (sdrAcc.length == 1)
			    sdrAccountNo = sdrAcc[0];
			else if (sdrAcc.length > 3)
			    sdrAccountNo = sdrAcc[1] + "-" + sdrAcc[2];
			else
			    sdrAccountNo = sdrAcc[1];
			
			spIn.put(PARAM_KEY_SDR_ACC_NO, sdrAccountNo);
			
			spIn.put(PARAM_KEY_VALOR_DATE, mess.getTradDtls().getSttlmDt().getDt().getDt().toString());
			spIn.put(PARAM_KEY_TX_ID, txId);
			
			if(mess.getTradDtls().getSttlmInstrPrcgAddtlDtls()!=null)
				spIn.put(PARAM_KEY_IS_ADDTL_DTLS, true);

			spIn.setServiceName(MksServiceEnum.SV_WS_TAKASBANK_REALIZE_BISTECH);
			ServiceExecuter.executeInNewTx(spIn);

			MkkLogger.log(MkkLevel.INFO, PARAM_KEY_REFERENCE + spIn.getAsString(PARAM_KEY_SENDER_REFERENCE) + " SV122WS processMessage SV_WS_TAKASBANK_REALIZE_NASDAQ servisi cagirimi bitti!");

		}
		catch (Exception e) {
			String excCode = new KSPException(e).getCode();
			spIn.put(PARAM_KEY_BLOCKAGE_TX_ID, txId);
			spIn.put(PARAM_KEY_MKK_INST_SENDER_REF, senderReference);
			spIn.put(PARAM_KEY_MKK_BIC_CODE, DVPUtil.getMbrBicCode(KSPConstants.MKK_CODE));
			spIn.put(PARAM_KEY_CANCEL_TX_ID, "");
			spIn.put("FROM_SV128", false);
			spIn.put(PARAM_KEY_EXRC_EXSC, DVPConstants.TYPE_EXRC);
			spIn.remove(PARAM_KEY_MSG_FUNCTION_OID);
			spIn.remove(PARAM_KEY_PURPOSE);

			SP spCheck = DVPUtil.checkSafeOtherCodes(excCode);
			String excCodeDefined = spCheck.getAsString("EXC_CODE_DEFINED");
			spIn.putAll(spCheck);
			spIn.put(excCodeDefined, excCodeDefined);

			if (e instanceof KSPException && spCheck.existsKey("OTHR")) {
				try {
					DVPUtil.cancelInstruction(excCode, spIn);
				}
				catch (Exception e2) {
					MkkLogger.log(MkkLevel.WARN, PARAM_KEY_REFERENCE + senderReference + " cancelInstruction da hata alindi.", e);

					spIn.put(PARAM_KEY_PURPOSE, DVPConstants.PURPOSE_REALIZE_SEC_TRANSFER_BISTECH_CANCEL_CONTRACT);
					DVPUtil.makeNotificationNewTx(new KSPException(e2).getCode(), spIn);
				}
			}

			if (!excCodeDefined.equals(KSPConstants.BISTECH_NOTDEFINED)) {
				// Hatali durumdaki kuralin islemesi icin (MKS2-6633)
				spIn.put(PARAM_KEY_PURPOSE, DVPConstants.PURPOSE_REALIZE_SEC_TRANSFER_BISTECH_TVS_NOTIF);
				DVPUtil.makeNotificationNewTx(excCode, spIn);

				spIn.put(PARAM_KEY_PURPOSE, DVPConstants.PURPOSE_REALIZE_SEC_TRANSFER_BISTECH);
			}
			else {
				spIn.put(PARAM_KEY_PURPOSE, DVPConstants.PURPOSE_REALIZE_SEC_TRANSFER_ERROR);
				// For Zabbix
				MkkLogger.log(MkkLevel.WARN, "Safe Other Dışı Settlement Hatası alınmıştır >> ZABBIX_MC005");
			}

			DVPUtil.makeNotificationNewTx(excCode, spIn);
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}
