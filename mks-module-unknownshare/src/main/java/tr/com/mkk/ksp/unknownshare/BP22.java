package tr.com.mkk.ksp.unknownshare;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.UnknownShare;

/**
 * Bilinmeyen Paylar işlemleri kapsamında yer alan "Dönüşüm Bilgilerinin İletilmesi" ekranının fonksiyonlarını çalıştıran metotların classı.
 * 
 * @author vdogan
 * @ex-author buner
 */

@Component(name = MksComponent.UnknownShare)
public class BP22 {

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına iptal statüsü ile güncellenecek olan dönüşüm bilgilerinin iletim bilgilerinin varlığını/doluluğunu kontrol eder.
	 * 
	 * @param spin Ekrandan gelen Dönüşüm Bilgilerinin İletim bilgilerini karşılayan metottan gelen ve dönüşüm bilgilerinin iletim bilgileri - iptal için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static void validator_CANCEL_BP22(SP spin) throws KSPException {
		if (StringUtils.isEmpty(spin.getAsString("ISR_MBR_ID")))
			throw new KSPException(ErrorConstants.U061_errorCode, "İhraçcı üye kodu bilgisi dolu olmalıdır");
		if (StringUtils.isEmpty(spin.getAsString("RCV_MBR_ID")))
			throw new KSPException(ErrorConstants.TM09_errorCode, "Alıcı üye Kodu bilgisi dolu olmalıdır");
		if (StringUtils.isEmpty(spin.getAsString("REF_NO")))
			throw new KSPException(ErrorConstants.TM191_errorCode, "Referans numarası bilgisi dolu olmalıdır");
		if (StringUtils.isEmpty(spin.getAsString(UnknownShareConstants.MESSAGE_ID)))
			throw new KSPException(ErrorConstants.M039_errorCode, "Mesaj numarası bilgisi dolu olmalıdır");
		if (StringUtils.isEmpty(spin.getAsString("ORDER_NO")))
			throw new KSPException(ErrorConstants.M049_errorCode, "Sıra numarası bilgisi dolu olmalıdır");
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına iptal statüsü ile kaydedilecek olan dönüşüm bilgileri iletim bilgilerinin doğruluğunu kontrol ederek veritabanına
	 * kaydetme işlemini gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen Dönüşüm Bilgileri İletim iptal bilgilerini karşılayan metottan gelen ve dönüşüm bilgileri iletim bilgileri - iptal için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri ve bilgilendirme servis bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BP22_CANCEL_REQUEST)
	public SP processOrder_CANCEL_BP22_ORDERS(SP spin) throws KSPException {
		Session session = null;
		try {

			String refNo = spin.get("REF_NO").toString();
			String orderIndex = spin.getAsString("ORDER_INDEX");
			String userCode = spin.getAsString("SENDER");// işlemi yapan
															// kullanıcı
			String userMbrCode = spin.getAsString("SENDER_MEMBER");// işlemi
																	// yapan üye
			String messagePurpose = UnknownShareConstants.PURPOSE_BP22_CANCEL_REQUEST; // PURPOSE
			String messageType = KSPConstants.BILINMEYEN_PAYLAR;// BP

			UnknownShareUtil.hasPrivilege(userCode, userMbrCode, messageType, messagePurpose);

			UnknownShare us = UnknownShareUtil.getUnknownShareInformation(new BigDecimal(refNo));

			if (us == null) {
				throw new KSPException(ErrorConstants.M002_errorCode, "Bilinmeyen pay dönüşüm referans numarası tanımlı olmalıdır");
			}
			if (!us.getOpStat().equals(KSPConstants.BP_LAPPROVE)) {
				throw new KSPException(ErrorConstants.BP002_errorCode, "Kaydın durumu ''OK'' olmalıdır");
			}
			int CANCELLATION_PERIOD_PARAM = Integer
					.parseInt(CacheUtil.getGeneralParamByKeyCode("BP10_IPTAL_GUN_SAYISI_PARAM").getKeyValue().toString());

			MKKDateTime today = new MKKDateTime(true);
			MKKDateTime approvalDate = new MKKDateTime(us.getApprovalDate().toString());

			if (MKKDateTimeUtil.isBeforeDate(MKKDateTimeUtil.addDays(approvalDate, CANCELLATION_PERIOD_PARAM), today)) {
				throw new KSPException(ErrorConstants.BP006_errorCode, "İptal gün sayısı parametrik kontrolünde hata alındı");
			}

			if (!UnknownShareUtil.getBalance(us.getAddDefOid(), us.getInvAccIdOid(),
					UnknownShareUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString("subAccOid"), us.getIsinMicOid(), us.getRcvMbrOid())
					.isEmpty()) {
				BigDecimal balance = new BigDecimal(((UnknownShareUtil.getBalance(us.getAddDefOid(), us.getInvAccIdOid(),
						UnknownShareUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString("subAccOid"), us.getIsinMicOid(), us.getRcvMbrOid())
						.existsKey("BALANCE"))
								? UnknownShareUtil.getBalance(us.getAddDefOid(), us.getInvAccIdOid(),
										UnknownShareUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString("subAccOid"), us.getIsinMicOid(),
										us.getRcvMbrOid()).getAsString("BALANCE")
								: "0"));
				if (balance.compareTo(us.getAmount()) < 0) {
					throw new KSPException(ErrorConstants.BP001_errorCode, "Yatırımcının hesabında yeterli bakiye bulunmalıdır");
				}
			}

			if (UnknownShareUtil.controlBpProcessingOfIsins(us.getIsinMicOid()))
				throw new KSPException(ErrorConstants.BP024_errorCode, "");

			session = HibernateUtil.getSession();

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(us);
				session.refresh(us);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}

			us.setOpStat(KSPConstants.BP_CANCEL_REQUEST);
			us.setProcessDate(new MKKDateTime(true).toDateString());
			session.saveOrUpdate(us);
			session.flush();

			spin.put(UnknownShareConstants.REF_NO, us.getRefNo().toString());

			UnknownShareUtil.callNotification(spin, orderIndex, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spin;
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına onay statüsü ile güncellenecek olan dönüşüm bilgilerinin iletim bilgilerinin varlığını/doluluğunu kontrol eder.
	 * 
	 * @param spin Ekrandan gelen Dönüşüm Bilgilerinin İletim bilgilerini karşılayan metottan gelen ve dönüşüm bilgilerinin iletim bilgileri - onay için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	public static void validator_APPROVE_BP22(SP spin) throws KSPException {
		if (StringUtils.isEmpty(spin.getAsString("ISR_MBR_ID")))
			throw new KSPException(ErrorConstants.U061_errorCode, "İhraçcı üye kodu bilgisi dolu olmalıdır");
		if (StringUtils.isEmpty(spin.getAsString("REF_NO")))
			throw new KSPException(ErrorConstants.TM191_errorCode, "Referans numarası bilgisi dolu olmalıdır");
		if (StringUtils.isEmpty(spin.getAsString(UnknownShareConstants.MESSAGE_ID)))
			throw new KSPException(ErrorConstants.M039_errorCode, "Mesaj numarası bilgisi dolu olmalıdır");
		if (StringUtils.isEmpty(spin.getAsString("ORDER_NO")))
			throw new KSPException(ErrorConstants.M049_errorCode, "Sıra numarası bilgisi dolu olmalıdır");
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına onay statüsü ile kaydedilecek olan dönüşüm bilgileri iletim bilgilerinin doğruluğunu kontrol ederek veritabanına
	 * kaydetme işlemini gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen Dönüşüm Bilgileri İletim onay bilgilerini karşılayan metottan gelen ve dönüşüm bilgileri iletim bilgileri - onay için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri ve bilgilendirme servis bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BP22_CANCEL_REQUEST_APPROVE)
	public SP processOrder_APPROVE_CANCELLED_BP22ORDERS(SP spin) throws KSPException {
		Session session = null;
		try {

			String refNo = spin.get("REF_NO").toString();
			String orderIndex = spin.getAsString("ORDER_INDEX");
			String userCode = spin.getAsString("SENDER");// işlemi yapan
															// kullanıcı
			String userMbrCode = spin.getAsString("SENDER_MEMBER");// işlemi
																	// yapan üye
			String messagePurpose = UnknownShareConstants.PURPOSE_BP24_APPROVE_CANCEL_REQUEST; // PURPOSE
			String messageType = KSPConstants.BILINMEYEN_PAYLAR;// BP

			/* BP22 Yetki Kontrolü */
			UnknownShareUtil.hasPrivilege(userCode, userMbrCode, messageType, messagePurpose);

			UnknownShare us = UnknownShareUtil.getUnknownShareInformation(new BigDecimal(refNo));

			if (us == null) {
				throw new KSPException(ErrorConstants.M002_errorCode, "Bilinmeyen pay dönüşüm referans numarası tanımlı olmalıdır");
			}
			if (!us.getOpStat().equals(KSPConstants.BP_CANCEL_REQUEST)) {
				throw new KSPException(ErrorConstants.BP003_errorCode, "Kaydın durumu 'IG' olmalıdır");
			}
			int CANCELLATION_PERIOD_PARAM = Integer
					.parseInt(CacheUtil.getGeneralParamByKeyCode("BP10_IPTAL_GUN_SAYISI_PARAM").getKeyValue().toString());

			MKKDateTime today = new MKKDateTime(true);
			MKKDateTime approvalDate = new MKKDateTime(us.getApprovalDate().toString());

			if (MKKDateTimeUtil.isBeforeDate(MKKDateTimeUtil.addDays(approvalDate, CANCELLATION_PERIOD_PARAM), today)) {
				throw new KSPException(ErrorConstants.BP006_errorCode, "İptal gün sayısı parametrik kontrolünde hata alındı");
			}

			if (!UnknownShareUtil.getBalance(us.getAddDefOid(), us.getInvAccIdOid(),
					UnknownShareUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString("subAccOid"), us.getIsinMicOid(), us.getRcvMbrOid())
					.isEmpty()) {
				BigDecimal balance = new BigDecimal(((UnknownShareUtil.getBalance(us.getAddDefOid(), us.getInvAccIdOid(),
						UnknownShareUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString("subAccOid"), us.getIsinMicOid(), us.getRcvMbrOid())
						.existsKey("BALANCE"))
								? UnknownShareUtil.getBalance(us.getAddDefOid(), us.getInvAccIdOid(),
										UnknownShareUtil.getSubAccountFromCode(KSPConstants.SERBEST).getAsString("subAccOid"), us.getIsinMicOid(),
										us.getRcvMbrOid()).getAsString("BALANCE")
								: "0"));
				if (balance.compareTo(us.getAmount()) < 0) {
					throw new KSPException(ErrorConstants.BP001_errorCode, "Yatırımcının hesabında yeterli bakiye bulunmalıdır");
				}
			}

			if (UnknownShareUtil.controlBpProcessingOfIsins(us.getIsinMicOid()))
				throw new KSPException(ErrorConstants.BP024_errorCode, "");

			session = HibernateUtil.getSession();
			// Kayıt Kitleme
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(us);
				session.refresh(us);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}

			us.setOpStat(KSPConstants.BP_CANCEL_REQUEST_APPROVE);
			us.setProcessDate(new MKKDateTime(true).toDateString());
			session.saveOrUpdate(us);
			session.flush();

			spin.put(UnknownShareConstants.REF_NO, us.getRefNo().toString());

			UnknownShareUtil.callNotification(spin, orderIndex, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spin;
	}

	/**
	 * Ekrandan gelen metot tarafından karşılanıp servis nesnesi ile veritabanına onay statüsü ile kaydedilecek olan dönüşüm bilgileri iletim bilgilerinin doğruluğunu kontrol ederek veritabanına
	 * kaydetme işlemini gerçekleştiren metot.
	 * 
	 * @param spin Ekrandan gelen Dönüşüm Bilgileri İletim onay bilgilerini karşılayan metottan gelen ve dönüşüm bilgileri iletim bilgileri - onay için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return spin Metoda gelen bilgileri ve bilgilendirme servis bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BP22_CANCEL_REQUEST_CANCEL)
	public SP processOrder_CANCEL_CANCELLED_BP22ORDERS(SP spin) throws KSPException {
		Session session = null;
		try {

			String refNo = spin.get("REF_NO").toString();
			String orderIndex = spin.getAsString("ORDER_INDEX");
			String userCode = spin.getAsString("SENDER");// işlemi yapan
															// kullanıcı
			String userMbrCode = spin.getAsString("SENDER_MEMBER");// işlemi
																	// yapan üye
			String messagePurpose = UnknownShareConstants.PURPOSE_BP24_APPROVE_CANCEL_REQUEST; // PURPOSE
			String messageType = KSPConstants.BILINMEYEN_PAYLAR;// BP

			UnknownShareUtil.hasPrivilege(userCode, userMbrCode, messageType, messagePurpose);

			UnknownShare us = UnknownShareUtil.getUnknownShareInformation(new BigDecimal(refNo));

			if (us == null) {
				throw new KSPException(ErrorConstants.M002_errorCode, "Bilinmeyen pay dönüşüm referans numarası tanımlı olmalıdır");
			}
			if (!us.getOpStat().equals(KSPConstants.BP_CANCEL_REQUEST)) {
				throw new KSPException(ErrorConstants.BP003_errorCode, "Kaydın durumu 'IG' olmalıdır");
			}

			session = HibernateUtil.getSession();

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(us);
				session.refresh(us);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanici tarafindan degistirildi.");
			}

			us.setOpStat(KSPConstants.BP_LAPPROVE);
			us.setProcessDate(new MKKDateTime(true).toDateString());
			session.saveOrUpdate(us);
			session.flush();

			spin.put(UnknownShareConstants.REF_NO, us.getRefNo().toString());

			UnknownShareUtil.callNotification(spin, orderIndex, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir", false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spin;
	}
}