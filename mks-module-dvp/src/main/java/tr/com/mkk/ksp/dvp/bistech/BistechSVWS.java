package tr.com.mkk.ksp.dvp.bistech;

import org.apache.commons.lang3.StringUtils;

import swiftNetBusinessEnvelope.RequestPayloadDocument;
import swiftNetBusinessEnvelope.RequestPayloadType;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.dvp.internal.DVPConstants;
import tr.com.mkk.ksp.dvp.internal.DVPUtil;
import tr.com.mkk.ksp.dvp.orm.DVPClearingDefinedContracts;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.DVP)
public class BistechSVWS {

	/**
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.BISTECH_SV_WS_HANDLER)
	public SP dispatch(SP spIn) throws KSPException {

		String reference = spIn.getAsXString(new String[] { "SENDER_REFERENCE", "SENDER_REF" });

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi başladı.");

		String purpose = spIn.getAsString("PURPOSE");
		spIn.put("ORDER_INDEX", 0);

		try {

			if (purpose.equals(DVPConstants.PURPOSE_SEND_DVP_CONTRACTS_BISTECH)) {
				SV120WS.processMessage(spIn);
			}
			else if (purpose.equals(DVPConstants.PURPOSE_REALIZE_SEC_TRANSFER_BISTECH)) {
				SV122WS.processMessage(spIn);
			}
			else if (purpose.equals(DVPConstants.PURPOSE_MAKE_CHAIN_BISTECH) || purpose.equals(DVPConstants.PURPOSE_REALIZE_CHAIN_BISTECH)
					|| purpose.equals(DVPConstants.PURPOSE_SEND_SECURITIES_TO_XCSD_BISTECH)
					|| purpose.equals(DVPConstants.PURPOSE_SENDER_EXST_BISTECH)) {
				SV132WS.processMessage(spIn);
			}
			else if (purpose.equals(DVPConstants.PURPOSE_MAKE_LINK_DVP_BISTECH)) {
				SV127WS.processMessage(spIn);
			}
			else if (purpose.equals(DVPConstants.PURPOSE_REALIZE_LINK_DVP_BISTECH)) {
				SV123WS.processMessage(spIn);
			}
			else if (purpose.equals(DVPConstants.PURPOSE_CANCEL_DVP_CONTRACTS_BISTECH)) {
				redirectToCancelFunction(spIn);
			}
			else {
				throw new KSPException(ErrorConstants.MF10_errorCode, "Çalıştırmak istediğiniz mesajın işlevi web service olarak tanımlanmamıştır");
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "SENDER_REFERENCE: " + reference + " için WS işlemi hatali bitti.", e);
			ExceptionHandler.throwException(e);
		}

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi bitti.");

		return spIn;
	}

	/**
	 * İptal süreçleri için gerekli kontrolleri yapıp, uygun sürece yönlendirir. NASDAQ_MSG_DETAIL tablosunda ilgili TX_ID ye karşılık gelen kayıt varsa => Zincir İptal DVP_CLRD_CONTRACTS tablosunda
	 * ilgili TX_ID ye karşılık gelen kayıt varsa => TTŞV İptal Yukarıdaki 2 tabloda da kayıt bulunamazsa Normal İptal sürecine yönlendirme yapılır. Ayrıca 2 kere parse işlemi yapılmaması için
	 * süreçlerin ihtiyaç duyduğu alanlar da parse edilip, spIn e eklenmiştir.
	 * 
	 * @param spIn
	 * @throws KSPException
	 */
	private static void redirectToCancelFunction(SP spIn) throws KSPException {

		RequestPayloadType rpt = ((RequestPayloadDocument) Tools.unmarshal(spIn.getAsString("XML"))).getRequestPayload();
		String txId = rpt.getDocument3().getSctiesTxCxlReq().getAcctOwnrTxId().getSctiesSttlmTxId().getTxId();
		spIn.put("EXRC_EXSC", rpt.getDocument3().getSctiesTxCxlReq().getMktInfrstrctrTxId());
		spIn.put("BLOCKAGE_TX_ID", txId);
		spIn.put("CANCEL_TX_ID", rpt.getAppHdr().getBizMsgIdr());
		spIn.put("MKK_BIC_CODE", rpt.getAppHdr().getTo().getFIId().getFinInstnId().getBICFI());

		String poolID = rpt.getDocument3().getSctiesTxCxlReq().getPrcrTxId();
		if (!StringUtils.isEmpty(poolID)) {
			String relTxId = rpt.getDocument3().getSctiesTxCxlReq().getAcctOwnrTxId().getSctiesSttlmTxId().getTxId();
			txId = rpt.getAppHdr().getBizMsgIdr();
			// CANCEL_CHAIN_NASDAQ
			spIn.put("TX_ID", txId);
			spIn.put("REL_TX_ID", relTxId);
			spIn.put("POOL_ID", poolID);
			SV134WS.processMessage(spIn);
		}
		else {
			DVPClearingDefinedContracts dvpcc = DVPUtil.getDVPClearingDefinedContractByBlokagaeTxId(txId, spIn.getAsString("EXRC_EXSC"));
			if (dvpcc != null) {
				// CANCEL_LINK_DVP_NASDAQ
				spIn.put("PURPOSE", DVPConstants.PURPOSE_CANCEL_LINK_DVP_BISTECH);
				spIn.put("MSG_FUNC_CODE", DVPConstants.PURPOSE_CANCEL_LINK_DVP_BISTECH);
				spIn.put("TEMP_MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
				spIn.put("MESSAGE_OID", "0");
				spIn.remove("MSG_FUNCTION_OID");
				spIn.put("DVPCC_OBJID", dvpcc.getObjid());

				SV128WS.processMessage(spIn);
			}
			else {
				// CANCEL_DVP_CONTRACTS_NASDAQ
				SV136WS.processMessageRefuseApprove(spIn);
			}
		}
	}

}