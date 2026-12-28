package tr.com.mkk.ksp.pon.tvs;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * WebSevice kanalından gelen Halka Arz Virmanları İşlemlerini karşılayan sınıftır.
 * 
 * @author vdogan
 * @ex-author cparlak
 *
 */

public class HA16WS {
	public static SP processMesssage(SP spIn) throws KSPException {
		String xmlMessage = spIn.getAsString(PonConstants.MESSAGE_XML);
		String purpose = spIn.getAsString(PonConstants.PON_AURORA_PURPOSE);
		SP orderSP = new SP(spIn);
		String orderNo = "1";

		tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer mess = null;

		try {
			mess = ((PublicOfferDocument) Tools.unmarshal(xmlMessage)).getPublicOffer();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, ErrorConstants.X001_errorCode, e);
			PonUtil.call_NOTIFICATION(spIn, String.valueOf(0), ErrorConstants.X001_errorCode, e.getMessage(), true);
			throw new KSPException(ErrorConstants.X001_errorCode, "XML format hatası");

		}

		if (purpose.equals(PonConstants.PURPOSE_CANCEL_PON_TRANSFER_ENTRY)) {
			tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.CancelTransfer newOrder = mess
					.getPublicOfferBody().getCancelTransfer();

			String newReferenceNumber = "";
			try {
				newReferenceNumber = PonUtil.createNewReferenceNumber();

				orderSP.put(PonConstants.PON_ORDER_INDEX, orderNo);
				orderSP.put(PonConstants.PON_ISSUER_MEMBER_CODE, newOrder.getMemberCode());
				orderSP.put(PonConstants.PON_ISSUER_ACCOUNT_NO, newOrder.getInvsAccNo());
				orderSP.put(PonConstants.PON_ADDITIONAL_DEF_CODE, newOrder.getSecAddDef());
				orderSP.put(PonConstants.PON_ISIN, newOrder.getISIN());
				orderSP.put(PonConstants.PON_MIC, newOrder.getMIC());
				orderSP.put(PonConstants.PON_OFFER_AMOUNT, newOrder.getAmount());
				orderSP.put(PonConstants.PON_OFFER_REFERENCE_NUMBER, newReferenceNumber);
				orderSP.put(PonConstants.PON_INVESTOR_ACCOUNT_NO, newOrder.getForInvsAccNo());
				orderSP.put(PonConstants.PON_ARACI_KURUM_KODU, newOrder.getForMemberCode());
				orderSP.setServiceName(MksServiceEnum.PON_CANCEL_TRANSFER_ENTRY);
				ServiceExecuter.executeInNewTx(orderSP);

				SP privilage = new SP();

				privilage.put("USER_CODE", spIn.getAsString("SENDER"));
				privilage.put("MSG_TYPE", spIn.getAsString("TYPE"));
				privilage.put("MSG_PURPOSE", PonConstants.PURPOSE_CANCEL_PON_TRANSFER_ENTRY_CONFIRM);
				privilage.put("MBR_ID", spIn.getAsString("SENDER_MEMBER"));

				boolean hasPrivilege = false;
				try {
					PonUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);
					hasPrivilege = true;
				}
				catch (Exception e2) {
					MkkLogger.log(MkkLevel.INFO, "Halka Arz islemini devam ettirmeye yetkisi yoktur!!!", e2);
				}

				if (hasPrivilege) {
					spIn.put("PURPOSE", privilage.getAsString("MSG_PURPOSE"));
					PonUtil.call_SERVICE_PON_FOR_WS(spIn, orderNo, newReferenceNumber, orderNo, "", MksServiceEnum.CANCEL_TRANSFER_CONFIRMATION,
							PonConstants.CHECK_FLAG_IS_FALSE);
				}
			}
			catch (KSPException e) {
				PonUtil.call_NOTIFICATION(orderSP, orderNo, e.getCode(), e.getMessage(), true);
				ExceptionHandler.throwException(e);
			}
		}
		else if (purpose.equals(PonConstants.PURPOSE_CANCEL_PON_TRANSFER_ENTRY_CONFIRM)) {
			try {
				tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessCancelTransfer updateOrder = mess
						.getPublicOfferBody().getProcessCancelTransfer();

				orderSP.put(PonConstants.PON_ORDER_INDEX, orderNo);
				orderSP.put(PonConstants.PON_OFFER_REFERENCE_NUMBER, updateOrder.getPublicOfferRefNo());
				orderSP.setServiceName(MksServiceEnum.CANCEL_TRANSFER_CONFIRMATION);
				ServiceExecuter.executeInNewTx(orderSP);

			}
			catch (KSPException e) {
				PonUtil.call_NOTIFICATION(orderSP, orderNo, e.getCode(), e.getMessage(), true);
			}
		}
		else if (purpose.equals(PonConstants.PURPOSE_CANCEL_PON_TRANSFER_ENTRY_CANCEL)) {
			try {
				tr.com.mkk.ksp.pon.message.pon.v0005.PublicOfferDocument.PublicOffer.PublicOfferBody.ProcessCancelTransfer cancelOrder = mess
						.getPublicOfferBody().getProcessCancelTransfer();

				orderSP.put(PonConstants.PON_ORDER_INDEX, orderNo);
				orderSP.put(PonConstants.PON_OFFER_REFERENCE_NUMBER, cancelOrder.getPublicOfferRefNo());
				orderSP.setServiceName(MksServiceEnum.CANCEL_TRANSFER_CANCEL);
				ServiceExecuter.executeInNewTx(orderSP);
			}
			catch (KSPException e) {
				PonUtil.call_NOTIFICATION(orderSP, orderNo, e.getCode(), e.getMessage(), true);
			}
		}

		return new SP();
	}
}
