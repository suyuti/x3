package tr.com.mkk.ksp.unknownshare.tvs;

import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Bilinmeyen Paylar ekranları için kullanılan etiketlerin, sabitlerin ve gelen fonksiyonun tipine göre çağrılacak olan servisin seçilerek çağrıldığı class.
 * 
 * @author vdogan
 * @ex-author buner
 */
@Component(name = MksComponent.UnknownShare)
public class BPWS {

	/**
	 * Gelen fonksiyonun tipine göre çağrılacak olan servisin seçilerek çağrıldığı metot.
	 * 
	 * @param spIn Mesaj yolu ile XML formatında gelen Bilinmeyen Paylar işlem bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spout Boş {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.unknownshare.tvs.BP10WS#processMesssage(SP) Web servis yolu ile Dönüşüm Bilgilerinin İletilmesi işlemini gerçekleştirecek olan class'ın ilgili
	 *      metodu
	 * @see tr.com.mkk.ksp.unknownshare.tvs.BP12WS#processMesssage(SP) Web servis yolu ile Fizikselden Kaydiye Geçiş işlemini gerçekleştirecek olan class'ın ilgili metodu
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP) İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	@MksService(serviceName = MksServiceEnum.BP_WS_HANDLER)
	public SP dispatch(SP spIn) throws KSPException {
		String reference = spIn.getAsXString(new String[] { "SENDER_REFERENCE", "SENDER_REF" });

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi başladı.");

		String purpose = spIn.getAsString("PURPOSE");

		if (purpose.equals(UnknownShareConstants.PURPOSE_NEW_BP10) || purpose.equals(UnknownShareConstants.PURPOSE_APPROVE_BP10)
				|| purpose.equals(UnknownShareConstants.PURPOSE_CANCEL_BP10)) {
			BP10WS.processMesssage(spIn);
		}
		else if (purpose.equals(UnknownShareConstants.PURPOSE_ACCEPT_BP12) || purpose.equals(UnknownShareConstants.PURPOSE_APPROVE_BP12)
				|| purpose.equals(UnknownShareConstants.PURPOSE_CANCEL_BP12) || purpose.equals(UnknownShareConstants.PURPOSE_REFUSE_BP12)
				|| purpose.equals(UnknownShareConstants.PURPOSE_NEW_BP12) || purpose.equals(UnknownShareConstants.PURPOSE_CANCEL_ACCEPT_BP12)) {
			BP12WS.processMesssage(spIn);
		}

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi bitti.");

		return null;
	}
}