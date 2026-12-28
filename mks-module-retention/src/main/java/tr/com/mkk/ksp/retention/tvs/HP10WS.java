package tr.com.mkk.ksp.retention.tvs;

import java.util.HashSet;
import java.util.Set;

import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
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
 * Hapis işlemleri kapsamında yer alan "Hapis Giriş" için web servisi isteğinin
 * karşılandığı class.
 * 
 * @author ocilingir
 * @version v1.0 18.10.2004
 */
public class HP10WS {

	/**
	 * Hapis giriş bilgileri girilmiş olan verileri sisteme kaydetmek üzere
	 * karşılayan metot.
	 * 
	 * @param spIn Mesaj yolu ile XML formatında gelen Hapis Giriş bilgilerini
	 *            içeren {@link tr.com.mkk.ksp.common.base.SP SP}
	 *            tipindeki paket.
	 * @return new SP() Boş {@link tr.com.mkk.ksp.common.base.SP SP}
	 *         tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.retention.HP10#processOrder_NEW_HP(SP) Hapis
	 *      giriş bilgilerini sisteme kaydeden metot(servis ismi : HP_SAVE)
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP)
	 *      İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek
	 *      olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	public static SP processMesssage(SP spIn) throws KSPException {
		tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention mess = null;
		String msgXml = spIn.getAsString("XML");

		mess = ((RetentionDocument) Tools.unmarshal(msgXml)).getRetention();

		String purpose = spIn.getAsString(RetentionConstants.LBL_PURPOSE);
		String preparationDate = (new MKKDateTime(true)).toString();
		String messageId = spIn.getAsString(RetentionConstants.LBL_MESSAGE_ID);
		String messageOid = spIn.getAsString(RetentionConstants.LBL_MESSAGE_OID);
		String sender = spIn.getAsString(RetentionConstants.LBL_SENDER);
		String senderMember = spIn.getAsString(RetentionConstants.LBL_SENDER_MEMBER);
		String senderReference = spIn.getAsString(RetentionConstants.LBL_SENDER_REFERENCE);
		String type = spIn.getAsString(RetentionConstants.LBL_TYPE);

		tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody securityDefaultBody = mess
				.getRetentionBody();
		tr.com.mkk.ksp.retention.message.retention.v0005.RetentionDocument.Retention.RetentionBody.NewRetention memberSecurityDefault[] = securityDefaultBody
				.getNewRetentionArray();
		if (purpose.equals(RetentionConstants.PURPOSE_NEW_HP)) {
			int orderSize = securityDefaultBody.getNewRetentionArray().length;
			Set<String> s = new HashSet<String>();
			for (int j = 0; j < orderSize; j++) {
				if (!s.add(memberSecurityDefault[j].getOrderSeqNo().toString())) {
					throw new KSPException(ErrorConstants.M031_errorCode, "Aynı emir numarasına sahip iki emir olamaz");
				}
			}

			for (int i = 0; i < orderSize; i++) {
				String member = memberSecurityDefault[i].getInstCode().toString();
				String account = memberSecurityDefault[i].getInvsAccNo().toString();
				String subAccount = memberSecurityDefault[i].getInvsSubAccNo().toString();
				String orderSeq = memberSecurityDefault[i].getOrderSeqNo().toString();
				String mic = memberSecurityDefault[i].getMIC().toString();
				String isin = memberSecurityDefault[i].getISIN().toString();
				String addDef = memberSecurityDefault[i].getSecAddDef().toString();
				String amount = memberSecurityDefault[i].getAmount().toString();
				String explanation = memberSecurityDefault[i].getExplanation().toString();

				try {
					SP spinOrder = new SP();
					if (!member.equals(senderMember)) {
						throw new KSPException(ErrorConstants.Y013_errorCode,
								"Hapsi giren ile hapse aktarılacak bakiye sahibi yatırımcı hesap numarasına bağlı üye aynı olmalıdır.");
					}
					if (!subAccount.equals(KSPConstants.SERBEST)) {
						throw new KSPException(ErrorConstants.Y156_errorCode, "Alt hesap 'Yatırımcı Serbest Hesabı : SERB' olmalıdır.");
					}
					spinOrder.put(RetentionConstants.LBL_PREPARATION_DATE, preparationDate);
					spinOrder.put(RetentionConstants.LBL_ORDER_INDEX, i);
					spinOrder.put(RetentionConstants.LBL_MESSAGE_ID, messageId);
					spinOrder.put(RetentionConstants.LBL_MESSAGE_OID, messageOid);
					spinOrder.put(RetentionConstants.LBL_SENDER_MEMBER, member);
					spinOrder.put(RetentionConstants.LBL_SENDER, sender);
					spinOrder.put(RetentionConstants.LBL_SENDER_REFERENCE, senderReference);
					spinOrder.put(RetentionConstants.LBL_TYPE, type);
					spinOrder.put(RetentionConstants.LBL_PURPOSE, purpose);
					spinOrder.put(RetentionConstants.LBL_ORDER_NO, orderSeq);
					spinOrder.put(RetentionConstants.LBL_INV_ACCNO, account);
					spinOrder.put(RetentionConstants.LBL_INV_SUB_ACCNO, subAccount);
					spinOrder.put(RetentionConstants.LBL_MIC, mic);
					spinOrder.put(RetentionConstants.LBL_ISIN, isin);
					spinOrder.put(RetentionConstants.LBL_ADD_DEF, addDef);
					spinOrder.put(RetentionConstants.LBL_RET_AMOUNT, amount);
					spinOrder.put(RetentionConstants.LBL_DESC, explanation);
					spinOrder.put("SENDER_TYPE", spIn.getAsString("SENDER_TYPE"));

					spinOrder.setServiceName(MksServiceEnum.HP_SAVE);
					ServiceExecuter.execute(spinOrder);

				}
				catch (KSPException e) {
					RetentionUtil.call_NOTIFICATIONInNewTx(spIn, String.valueOf(i), e.getCode(), e.getMessage());
				}
				catch (Exception e) {
					ExceptionHandler.throwException(e);
				}
			}
		}
		return null;
	}
}
