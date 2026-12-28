package tr.com.mkk.ksp.retention.tvs;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.retention.internal.RetentionConstants;
import tr.com.mkk.ksp.retention.internal.RetentionUtil;
import tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument;

/**
 * Hapis işlemleri kapsamında yer alan "Hapis Kaldırma Onay/İptal" için web
 * servisi isteğinin karşılandığı class.
 * 
 * @author ocilingir
 * @version v1.0 18.10.2004
 */
public class HP16WS {

	/**
	 * Hapis kaldırma giriş bilgileri girilmiş olan verilerin statülerini
	 * onay/iptal durumuna getirmek üzere karşılayan metot.
	 * 
	 * @param spIn Mesaj yolu ile XML formatında gelen Hapis kaldırma onay/iptal
	 *            bilgilerini içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki
	 *            paket.
	 * @return new SP() Boş {@link tr.com.mkk.ksp.common.base.SP SP}
	 *         tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.retention.HP16#processOrder_ACCEPT(SP) Hapis
	 *      kaldırma giriş bilgilerini onaylayan metot(servis ismi : HPR_ACCEPT)
	 * @see tr.com.mkk.ksp.retention.HP16#processOrder_CANCEL(SP) Hapis
	 *      kaldırma giriş bilgilerini iptal eden metot(servis ismi :
	 *      HPR_CANCEL)
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP)
	 *      İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek
	 *      olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	public static SP processMesssage(SP spIn) throws KSPException {
		tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention mess = null;
		String msgXml = spIn.getAsString("XML");
		mess = ((RetentionDocument) Tools.unmarshal(msgXml)).getRetention();

		String messageId = spIn.getAsString(RetentionConstants.LBL_MESSAGE_ID);
		String messageOid = spIn.getAsString(RetentionConstants.LBL_MESSAGE_OID);
		String sender = spIn.getAsString(RetentionConstants.LBL_SENDER);
		String senderMember = spIn.getAsString(RetentionConstants.LBL_SENDER_MEMBER);
		String senderReference = spIn.getAsString(RetentionConstants.LBL_SENDER_REFERENCE);
		String type = spIn.getAsString(RetentionConstants.LBL_TYPE);
		String purpose = spIn.getAsString(RetentionConstants.LBL_PURPOSE);
		String senderType = spIn.getAsString(RetentionConstants.LBL_SENDER_TYPE);

		tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody securityDefaultBody = mess
				.getRetentionBody();

		if (purpose.equals(RetentionConstants.PURPOSE_APPROVE_HPR) || purpose.equals(RetentionConstants.PURPOSE_CANCEL_HPR)) {

			String orderSeq = securityDefaultBody.getProsessRetention().getOrderSeqNo().toString();
			String retRefNo = securityDefaultBody.getProsessRetention().getRetentionRefNo();

			try {
				SP spinOrder = new SP();
				spinOrder.put(RetentionConstants.LBL_ORDER_INDEX, orderSeq);
				spinOrder.put(RetentionConstants.LBL_MESSAGE_ID, messageId);
				spinOrder.put(RetentionConstants.LBL_MESSAGE_OID, messageOid);
				spinOrder.put(RetentionConstants.LBL_SENDER_MEMBER, senderMember);
				spinOrder.put(RetentionConstants.LBL_SENDER, sender);
				spinOrder.put(RetentionConstants.LBL_SENDER_REFERENCE, senderReference);
				spinOrder.put(RetentionConstants.LBL_TYPE, type);
				spinOrder.put(RetentionConstants.LBL_PURPOSE, purpose);
				spinOrder.put(RetentionConstants.LBL_ORDER_NO, orderSeq);
				spinOrder.put(RetentionConstants.LBL_CANRETREFNO, retRefNo);
				spinOrder.put(RetentionConstants.LBL_DESC, RetentionConstants.BLANK);
				spinOrder.put(RetentionConstants.LBL_SENDER_TYPE, senderType);
				if (purpose.equals(RetentionConstants.PURPOSE_APPROVE_HPR)) {
					spinOrder.setServiceName(MksServiceEnum.HPR_ACCEPT);
				}
				else if (purpose.equals(RetentionConstants.PURPOSE_CANCEL_HPR)) {
					spinOrder.setServiceName(MksServiceEnum.HPR_CANCEL);
				}

				ServiceExecuter.execute(spinOrder);

			}
			catch (KSPException e) {
				RetentionUtil.call_NOTIFICATIONInNewTx(spIn, orderSeq, e.getCode(), e.getMessage());
			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}
		}
		return null;
	}

}
