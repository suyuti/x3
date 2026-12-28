package tr.com.mkk.ksp.unknownshare.tvs;

import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Bilinmeyen Paylar kapsamında yer alan "Dönüşüm Bilgilerinin İletilmesi" için web servisi isteğinin karşılandığı class.
 * 
 * @author vdogan
 * @ex-author buner
 */
public class BP10WS {

	/**
	 * Dönüşüm Bilgileri iletim bilgileri girilmiş olan verileri sisteme kaydetmek üzere karşılayan metot.
	 * 
	 * @param spIn Mesaj yolu ile XML formatında gelen Dönüşüm Bilgileri İletim bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return new SP() Boş {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.unknownshare.BP10#processOrderNewBP10(SP) Dönüşüm Bilgileri İletim bilgilerini sisteme kaydeden metot(servis ismi : BP10_NEW)
	 * @see tr.com.mkk.ksp.unknownshare.BP10#processOrderCancelBP10(SP) İlgili Dönüşüm Bilgileri İletim bilgisini iptal eden metot(servis ismi : BP10_CANCEL)
	 * @see tr.com.mkk.ksp.unknownshare.BP10#processOrderApproveBP10(SP) İlgili Dönüşüm Bilgileri İletim bilgisini onaylayan metot(servis ismi : BP10_APPROVE)
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP) İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	public static void processMesssage(SP spIn) throws KSPException {
		String xmlMessage = spIn.getAsString("XML");
		tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare mess = null;
		String purpose = spIn.getAsString("PURPOSE");

		try {

			mess = ((UnknownShareDocument) Tools.unmarshal(xmlMessage)).getUnknownShare();

			if (purpose.equals(UnknownShareConstants.PURPOSE_NEW_BP10)) {

				tr.com.mkk.ksp.unknownshare.message.unknownshare.v0005.UnknownShareDocument.UnknownShare.UnknownShareBody.NewTransform newTransform = mess
						.getUnknownShareBody().getNewTransform();
				try {
					SP spinOrder = new SP();
					spinOrder.setServiceName(MksServiceEnum.BP10_NEW);

					spinOrder.put(UnknownShareConstants.MESSAGE_ID, spIn.getAsString(UnknownShareConstants.MESSAGE_ID));
					spinOrder.put(UnknownShareConstants.MESSAGE_OID, spIn.getAsString(UnknownShareConstants.MESSAGE_OID));
					spinOrder.put(UnknownShareConstants.SENDER_MEMBER, spIn.getAsString(UnknownShareConstants.SENDER_MEMBER));
					spinOrder.put(UnknownShareConstants.SENDER_REFERENCE, spIn.getAsString(UnknownShareConstants.SENDER_REFERENCE));
					spinOrder.put(UnknownShareConstants.SENDER, spIn.getAsString(UnknownShareConstants.SENDER));
					spinOrder.put(UnknownShareConstants.SENDER_TYPE, spIn.getAsString(UnknownShareConstants.SENDER_TYPE));
					spinOrder.put(UnknownShareConstants.TYPE, KSPConstants.BILINMEYEN_PAYLAR);
					spinOrder.put(UnknownShareConstants.PURPOSE, spIn.getAsString(UnknownShareConstants.PURPOSE));

					spinOrder.put(UnknownShareConstants.ORDER_INDEX, "1");
					spinOrder.put(UnknownShareConstants.ORDER_NO, newTransform.getOrderSeqNo().toString());
					spinOrder.put(UnknownShareConstants.MIC, newTransform.getMIC().toString());
					spinOrder.put(UnknownShareConstants.ISIN, newTransform.getISIN().toString());
					spinOrder.put(UnknownShareConstants.INV_ACC_NO, newTransform.getInvsAccNo().toString());
					spinOrder.put(UnknownShareConstants.INV_REG_NO, newTransform.getInvsRegNo().toString());
					spinOrder.put(UnknownShareConstants.ISR_MBR_ID, newTransform.getIssuerInstCode().toString());
					spinOrder.put(UnknownShareConstants.RCV_MBR_ID, newTransform.getRcvInstCode().toString());
					spinOrder.put(UnknownShareConstants.ADD_DEF, newTransform.getSecAddDef().toString());
					spinOrder.put(UnknownShareConstants.AMOUNT, newTransform.getAmount().toString());

					if (newTransform.isSetInvsTaxNo())
						spinOrder.put("INV_TAX_NO", newTransform.getInvsTaxNo().toString());
					else
						spinOrder.put("INV_TAX_NO", "");
					if (newTransform.isSetPurchasingDate())
						spinOrder.put("SEC_BUY_DATE", newTransform.getPurchasingDate().toString());
					else
						spinOrder.put("SEC_BUY_DATE", "");
					if (newTransform.isSetPurchasingCost())
						spinOrder.put("SEC_BUY_PRICE", newTransform.getPurchasingCost().toString());
					else
						spinOrder.put("SEC_BUY_PRICE", "");
					if (newTransform.isSetTaxRate())
						spinOrder.put("TAX_RATE", newTransform.getTaxRate().toString());
					else
						spinOrder.put("TAX_RATE", "");

					ServiceExecuter.executeInNewTx(spinOrder);

				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
					UnknownShareUtil.callNotificationInNewTx(spIn, String.valueOf(1), e.getCode(), e.getMessage());
				}

			}
			else if (purpose.equals(UnknownShareConstants.PURPOSE_CANCEL_BP10)) {

				try {
					SP spinOrder = new SP();
					spinOrder.setServiceName(MksServiceEnum.BP10_CANCEL);

					spinOrder.put(UnknownShareConstants.MESSAGE_ID, spIn.getAsString(UnknownShareConstants.MESSAGE_ID));
					spinOrder.put(UnknownShareConstants.MESSAGE_OID, spIn.getAsString(UnknownShareConstants.MESSAGE_OID));
					spinOrder.put(UnknownShareConstants.SENDER_MEMBER, spIn.getAsString(UnknownShareConstants.SENDER_MEMBER));
					spinOrder.put(UnknownShareConstants.SENDER_REFERENCE, spIn.getAsString(UnknownShareConstants.SENDER_REFERENCE));
					spinOrder.put(UnknownShareConstants.SENDER, spIn.getAsString(UnknownShareConstants.SENDER));
					spinOrder.put(UnknownShareConstants.SENDER_TYPE, spIn.getAsString(UnknownShareConstants.SENDER_TYPE));
					spinOrder.put(UnknownShareConstants.TYPE, KSPConstants.BILINMEYEN_PAYLAR);
					spinOrder.put(UnknownShareConstants.PURPOSE, spIn.getAsString(UnknownShareConstants.PURPOSE));

					spinOrder.put(UnknownShareConstants.ORDER_INDEX, "1");
					spinOrder.put(UnknownShareConstants.ORDER_NO, mess.getUnknownShareBody().getCancelTransform().getOrderSeqNo().toString());
					spinOrder.put(UnknownShareConstants.RCV_MBR_ID, mess.getUnknownShareBody().getCancelTransform().getInstCode().toString());
					spinOrder.put(UnknownShareConstants.ISR_MBR_ID, mess.getUnknownShareBody().getCancelTransform().getIssuerInstCode().toString());
					spinOrder.put(UnknownShareConstants.REF_NO, mess.getUnknownShareBody().getCancelTransform().getUnknownShareRefNo().toString());
					ServiceExecuter.executeInNewTx(spinOrder);

				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
					UnknownShareUtil.callNotificationInNewTx(spIn, String.valueOf(1), e.getCode(), e.getMessage());
				}

			}
			else if (purpose.equals(UnknownShareConstants.PURPOSE_APPROVE_BP10)) {

				try {
					SP spinOrder = new SP();
					spinOrder.setServiceName(MksServiceEnum.BP10_APPROVE);

					spinOrder.put(UnknownShareConstants.MESSAGE_ID, spIn.getAsString(UnknownShareConstants.MESSAGE_ID));
					spinOrder.put(UnknownShareConstants.MESSAGE_OID, spIn.getAsString(UnknownShareConstants.MESSAGE_OID));
					spinOrder.put(UnknownShareConstants.SENDER_MEMBER, spIn.getAsString(UnknownShareConstants.SENDER_MEMBER));
					spinOrder.put(UnknownShareConstants.SENDER_REFERENCE, spIn.getAsString(UnknownShareConstants.SENDER_REFERENCE));
					spinOrder.put(UnknownShareConstants.SENDER, spIn.getAsString(UnknownShareConstants.SENDER));
					spinOrder.put(UnknownShareConstants.SENDER_TYPE, spIn.getAsString(UnknownShareConstants.SENDER_TYPE));
					spinOrder.put(UnknownShareConstants.TYPE, KSPConstants.BILINMEYEN_PAYLAR);
					spinOrder.put(UnknownShareConstants.PURPOSE, spIn.getAsString(UnknownShareConstants.PURPOSE));

					spinOrder.put(UnknownShareConstants.ORDER_INDEX, "1");
					spinOrder.put(UnknownShareConstants.ORDER_NO, mess.getUnknownShareBody().getApproveTransform().getOrderSeqNo().toString());
					spinOrder.put(UnknownShareConstants.ISR_MBR_ID, mess.getUnknownShareBody().getApproveTransform().getIssuerInstCode().toString());
					spinOrder.put(UnknownShareConstants.REF_NO, mess.getUnknownShareBody().getApproveTransform().getUnknownShareRefNo().toString());

					ServiceExecuter.executeInNewTx(spinOrder);

				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
					UnknownShareUtil.callNotificationInNewTx(spIn, String.valueOf(1), e.getCode(), e.getMessage());
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

}
