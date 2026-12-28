package tr.com.mkk.ksp.retention.tvs;

import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.retention.internal.RetentionConstants;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Retention)
public class HPWS {

	/**
	 * Gelen fonksiyonun tipine göre çağrılacak olan servisin seçilerek çağrıldığı metot.
	 * 
	 * @param spIn Mesaj yolu ile XML formatında gelen hapis işlem bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spout Boş {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 * @see tr.com.mkk.ksp.retention.tvs.HP10WS#processMesssage(SP) Web servis yolu ile Hapis Giriş işlemini gerçekleştirecek olan class'ın ilgili metodu
	 * @see tr.com.mkk.ksp.retention.tvs.HP12WS#processMesssage(SP) Web servis yolu ile Hapis giriş Onay/İptal işlemini gerçekleştirecek olan class'ın ilgili metodu
	 * @see tr.com.mkk.ksp.retention.tvs.HP14WS#processMesssage(SP) Web servis yolu ile Hapis Kaldırma Giriş işlemini gerçekleştirecek olan class'ın ilgili metodu
	 * @see tr.com.mkk.ksp.retention.tvs.HP16WS#processMesssage(SP) Web servis yolu ile Hapis kaldırma giriş Onay/İptal işlemini gerçekleştirecek olan class'ın ilgili
	 *      metodu
	 * @see tr.com.mkk.ksp.notification.BS14#makeNotification(SP) İşlemle ilgili bilgilendirilmesi gereken kişi(lere) gönderilecek olan bilgilendirmeleri çalıştıran servise ait bilgilendirme
	 *      class'ının metodu(servis ismi : NOTIFICATION_MAKE_NOTIFICATION).
	 */
	@MksService(serviceName = MksServiceEnum.HP_WS_HANDLER)
	public SP dispatch(SP spIn) throws KSPException {
		String reference = spIn.getAsXString(new String[] { "SENDER_REFERENCE", "SENDER_REF" });

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi başladı.");

		String purpose = spIn.getAsString("PURPOSE");

		if (purpose.equals(RetentionConstants.PURPOSE_NEW_HP)) {
			HP10WS.processMesssage(spIn);
		}
		else if (purpose.equals(RetentionConstants.PURPOSE_APPROVE_HP) || purpose.equals(RetentionConstants.PURPOSE_CANCEL_HP)) {
			HP12WS.processMesssage(spIn);
		}
		else if (purpose.equals(RetentionConstants.PURPOSE_NEW_HPR)) {
			HP14WS.processMesssage(spIn);
		}
		else if (purpose.equals(RetentionConstants.PURPOSE_APPROVE_HPR) || purpose.equals(RetentionConstants.PURPOSE_CANCEL_HPR)) {
			HP16WS.processMesssage(spIn);
		}

		MkkLogger.log(MkkLevel.INFO, "SENDER_REFERENCE: " + reference + " için WS işlemi bitti.");

		return null;
	}

}