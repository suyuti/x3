package tr.com.mkk.ksp.bankrupt;

import java.math.BigDecimal;
import java.util.Iterator;

import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.bankrupt.internal.BankruptConstants;
import tr.com.mkk.ksp.bankrupt.internal.BankruptUtil;
import tr.com.mkk.ksp.bankrupt.orm.Bankrupt;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * İflas kaldırma işlemlerini gerçekleştirir.
 * 
 * @author hpekgoz
 */
@Component(name = MksComponent.Bankrupt)
public class IF16 implements BankruptConstants, KSPConstants {

	/**
	 * <b>Servis adi: </b>SERVICE_IF_BANKRUPT_CANCEL_CLOSED_PROCESS <br>
	 * <b>Amac: </b>İflas Kapama İşleminin türünü (Giriş/Onay/İptal) belirleyip
	 * ilgili metodlara gönderir. <br>
	 * <b>Spec: </b>
	 * http://confluence.mkk.com.tr/pages/viewpage.action?pageId=8128515 <br>
	 * <b>Input: </b>PURPOSE <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>-
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_IF_BANKRUPT_CANCEL_CLOSED_PROCESS)
	public static SP bankruptCancelClosedProcess(SP spin) throws KSPException {
		SP spout = null;
		String purpose = spin.getAsString("PURPOSE");
		try {
			if (purpose.equals(NEW_BANKRUPT_CANCEL_CLOSED)) {
				spout = newBankruptCancelClosedProcess(spin);
			}
			else if (purpose.equals(CANCEL_BANKRUPT_CANCEL_CLOSED)) {
				spout = cancelBankruptCancelClosedProcess(spin);
			}
			else if (purpose.equals(GRANT_BANKRUPT_CANCEL_CLOSED)) {
				spout = grantBankruptCancelClosedProcess(spin);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * İflas Kapama Onay işlemini gerekleştirir.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	private static SP grantBankruptCancelClosedProcess(SP spin) throws KSPException {
		Session session = null;
		Iterator it = null;

		try {
			session = HibernateUtil.getSession();

			String senderReference = spin.existsKey("SENDER_REFERENCE") ? spin.getAsString("SENDER_REFERENCE") : "";

			// yatırımcı iflas referans numarsı kontrolü yapılmaktadır
			BigDecimal bankruptCloseRefNo = spin.get("REF_NO").toBigDecimal();
			
			String mbrIdFromSp = spin.getAsStringNotFound("MBR_ID");
			Bankrupt bankruptOnCloseIflas = BankruptUtil.getBankruptByRefNoAndMbrIdOrMbrIdOid(bankruptCloseRefNo, mbrIdFromSp, null);

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(bankruptOnCloseIflas);
				session.refresh(bankruptOnCloseIflas);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, e);
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi");
			}

			// yatırımcı iflas referans numarası kontrol edilmektedir
			if (bankruptOnCloseIflas == null) {
				throw new KSPException(ErrorConstants.TM122_errorCode, "");
			}

			// yatırımcı iflas referans numarası kontrol edilmektedir
			if (bankruptOnCloseIflas.getBankruptRemoveRefNo() == null) {
				throw new KSPException(ErrorConstants.TM122_errorCode, "");
			}

			Bankrupt bankruptOnNewIflas = BankruptUtil.getBankruptByRefNoAndMbrIdOrMbrIdOid(bankruptOnCloseIflas.getBankruptRemoveRefNo(), null, bankruptOnCloseIflas.getMbrIdOid());

			// İflas kapama Referans numarasının durum kodu =”KP” olmalıdır
			if (!bankruptOnCloseIflas.getOpStat().equals(IFLAS_KAPAMA_IPTAL_GIRIS)) {
				throw new KSPException(ErrorConstants.TM605_errorCode, "");
			}

			// iflas kapama referans nolu kaydın durum kodu iflas kapama onay
			// olarak güncellenir
			bankruptOnCloseIflas.setOpStat(IFLAS_KAPAMA_IPTAL_KABUL_ONAY);
			session.update(bankruptOnCloseIflas);

			// iflas referans nolu kaydın durum kodu ise kapama iptal olarak
			// güncellenir
			bankruptOnNewIflas.setOpStat(IF_STATUS_ONAY);
			session.update(bankruptOnNewIflas);

			// iflası kapanan yatırımcıya ait hesap yasaklılık durumu gecici
			// islem yapamaz olarak güncellenir
			String invOid = bankruptOnNewIflas.getInvOid();

			// yatırımcı listesi çekiliyor
			SP invSp = new SP();
			invSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);// "ACCOUNT_GET_INVESTOR_BY_OID");
			invSp.put("OID", invOid);
			invSp.put("INV_STAT", "");
			invSp = ServiceExecuter.execute(invSp);

			SP accSp = new SP();
			accSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_BY_INV_OID);
			accSp.put("INV_OID", invOid);
			accSp = ServiceExecuter.execute(accSp);

			String invFirstName = invSp.getAsString("FIRST_NAME");
			String invLastName = invSp.getAsString("LAST_NAME");
			String invTitle = invSp.getAsString("TITLE");

			SP mbrNotifSp = new SP();
			mbrNotifSp.put("SUBJECT_PARAM", SUBJECT_NOTIF_CANCEL_CLOSED_BANKRUPT + "-" + invFirstName + " " + invLastName + " " + invTitle);
			mbrNotifSp.put("FIRST_NAME", invFirstName);
			mbrNotifSp.put("LAST_NAME", invLastName);
			mbrNotifSp.put("TITLE", invTitle);
			mbrNotifSp.put("COURT_NAME", bankruptOnCloseIflas.getCourtName());
			mbrNotifSp.put("NOTIF_DATE", bankruptOnCloseIflas.getNorDate());
			mbrNotifSp.put("SENTENCE_NO", bankruptOnCloseIflas.getSentenceNo());
			mbrNotifSp.put("REGISTRY_NO", invSp.getAsString("REG_NO"));
			int size = 0;

			String tempMbrId = "";
			if (accSp.getSize("LIST") > 0)
				tempMbrId = accSp.getAsString("LIST", 0, "MBR_ID");

			for (int i = 0; i < accSp.getSize("LIST"); ++i) {
				String mbrId = accSp.getAsString("LIST", i, "MBR_ID");

				// herbir hesabın yasaklılık durum bilgisi gecici islem yapamaz
				// yapılır
				SP updateAccSp = new SP();
				updateAccSp.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_ACCOUNT);
				updateAccSp.put("ACC_OID", accSp.getAsString("LIST", i, "ACC_OID"));
				updateAccSp.put("ACC_BANN_STAT", IFLAS);
				updateAccSp.put("OP_TYPE", ACC_LOG_OP_IF16);
				updateAccSp.put("MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
				updateAccSp = ServiceExecuter.execute(updateAccSp);

				if (!mbrId.equals(tempMbrId)) {
					BankruptUtil.makeNotification(mbrNotifSp, ErrorConstants._0000_errorCode, spin.getAsString("ORDER_INDEX"), spin.getAsString("MESSAGE_OID"),
							spin.getAsString("SENDER_MEMBER"), NOTIF_CANCEL_CLOSED_BANKRUPT, IFLAS_TASFIYE, senderReference, "",
							spin.existsKey("NEW_TX"));
					tempMbrId = mbrId;
					size = mbrNotifSp.getSize("ACCOUNT_LIST");
					for (int j = size; j > 0; j--) {
						mbrNotifSp.remove("ACCOUNT_LIST", j - 1, "MBR_ID");
						mbrNotifSp.remove("ACCOUNT_LIST", j - 1, "MBR_ACC_NO");
					}
					size = 0;
				}
				mbrNotifSp.put("MBR_ID", mbrId);
				mbrNotifSp.put("ACCOUNT_LIST", size, "MBR_ID", mbrId);
				mbrNotifSp.put("ACCOUNT_LIST", size, "MBR_ACC_NO", accSp.getAsString("LIST", i, "MBR_ACC_NO"));
				size++;

			}

			if (size > 0)
				BankruptUtil.makeNotification(mbrNotifSp, ErrorConstants._0000_errorCode, spin.getAsString("ORDER_INDEX"), spin.getAsString("MESSAGE_OID"),
						spin.getAsString("SENDER_MEMBER"), NOTIF_CANCEL_CLOSED_BANKRUPT, IFLAS_TASFIYE, senderReference, "",
						spin.existsKey("NEW_TX"));

			session.flush();

			spin.put("REF_NO", bankruptCloseRefNo);

			BankruptUtil.call_NOTIFICATION(spin,
					spin.getAsString("ORDER_INDEX"),
			        ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return new SP();
	}

	/**
	 * İflas Kaldırma İptal işlemini gerekleştirir.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	private static SP cancelBankruptCancelClosedProcess(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			// yatırımcı iflas referans numarsı kontrolü yapılmaktadır
			BigDecimal bankruptCloseRefNo = spin.get("REF_NO").toBigDecimal();
			
			String mbrId = spin.getAsStringNotFound("MBR_ID");
			Bankrupt bankrupt = BankruptUtil.getBankruptByRefNoAndMbrIdOrMbrIdOid(bankruptCloseRefNo, mbrId, null);
			
			if (bankrupt == null) {
				throw new KSPException(ErrorConstants.TM122_errorCode, "");
			}

			// İflas kapama Referans numarasının durum kodu =”KP” olmalıdır.
			if (!bankrupt.getOpStat().equals(IFLAS_KAPAMA_IPTAL_GIRIS)) {
				throw new KSPException(ErrorConstants.TM605_errorCode, "");
			}

			bankrupt.setOpStat(IFLAS_KAPAMA_IPTAL_GIRIS_IPTAL);
			session.update(bankrupt);
			session.flush();

			spin.put("REF_NO", bankruptCloseRefNo);

			BankruptUtil.call_NOTIFICATION(spin,
					spin.getAsString("ORDER_INDEX"),
			        ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spout;
	}

	/**
	 * İflas Kaldırma Giriş işlemini gerekleştirir.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	private static SP newBankruptCancelClosedProcess(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();

		BigDecimal bankruptRefNo = spin.get("BANKRUPT_REF_NO").toBigDecimal();
		String notifDate = spin.getAsString("NOTIFICATION_DATE");
		String sentenceNo = spin.getAsString("SENTENCE_NO");
		String explanation = spin.getAsString("EXPLANATION");
		String logNote = "IF16NewLogNote";

		try {
			session = HibernateUtil.getSession();
			// yatırımcı referans numarasının doğruluğu kontrol edilir
			String mbrId = spin.getAsStringNotFound("MBR_ID");
			Bankrupt bankrupt = BankruptUtil.getBankruptByRefNoAndMbrIdOrMbrIdOid(bankruptRefNo, mbrId, null);

			// İflas Referans numarası tanımlı olmalıdır. Hata kodu=”TM122”
			if (bankrupt == null)
				throw new KSPException(ErrorConstants.TM122_errorCode, "Yatırımcı iflas referans numarası tanımlı olmalıdır");

			Bankrupt bankruptOnIflas = BankruptUtil.getBankruptByRefNoAndMbrIdOrMbrIdOid(bankrupt.getBankruptRemoveRefNo(), null, bankrupt.getMbrIdOid());

			// Tarih güncel tarihten büyük olamaz.”TM05”
			if ((new MKKDateTime(true).toDateString()).compareTo(notifDate) < 0)
				throw new KSPException(ErrorConstants.TM05_errorCode, "Bildirim tarihi güncel tarihten sonra olamaz");

			// Kapanacak İflas Referans numarasının (op_code=’I’) durum kodu
			// =”ON” olmalıdır. Hata kodu=”TM157”
			else if (!bankrupt.getOpStat().equals(IFLAS_KAPAMA_KABUL_ONAY) && !bankrupt.getOperationCode().equals(IF_OPERATION_CODE_CLOSE_IFLAS))
				throw new KSPException(ErrorConstants.TM602_errorCode, "");
			// Kapanacak İflas Referans numarasının (op_code=’I’) durum kodu
			// =”ON” olmalıdır. Hata kodu=”TM157”
			if (!bankruptOnIflas.getOpStat().equals(IF_STATUS_CLOSED_BANKRUPT) && !bankruptOnIflas.getOperationCode().equals(IF_OPERATION_CODE_IFLAS))
				throw new KSPException(ErrorConstants.TM601_errorCode, "");

			// referans numarası üretiliyor
			long refNo = Long.parseLong(HibernateUtil.sequenceGenerator("SEQ_BANKRUPT_REF_NO"));

			bankrupt.setBankruptCloseRefNo(new BigDecimal(refNo));
			bankrupt.setOpStat(IFLAS_KAPAMA_IPTAL_GIRIS);
			bankrupt.setCancelClosureSentenceNo(sentenceNo);
			bankrupt.setCancelClosureComment(explanation);
			session.update(bankrupt);

			session.flush();

			// Otomatik Onay Baslama
			// eger giris yapan kullanicinin yetkisi varsa onay islemi otomatik
			// olarak yapilacaktir.
			spin.put("REF_NO", bankruptRefNo);
			autoApprove(spin);
			// Otomatik Onay Bitis

			spout.put("IFLAS_KAPAMA_IPTAL_REF_NO", new BigDecimal(refNo));
			spin.put("NOTES", logNote);

			BankruptUtil.call_NOTIFICATION(spin,
					spin.getAsString("ORDER_INDEX"),
			        ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);

		}
		catch (Exception e) {
			KSPException ex = new KSPException(e);
			BankruptUtil.call_NOTIFICATION(spin,
					spin.getAsString("ORDER_INDEX"),
					ex.getCode(),
					ex.getMessage());
			ExceptionHandler.throwException(e);

		}
		finally {

		}
		return spout;
	}

	private static void autoApprove(SP spin) throws KSPException {
		SP spPrivilage = new SP();
		spPrivilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		spPrivilage.put("USER_CODE", spin.getAsString("SENDER"));

		String mbrIdOid = null;
		SP mbrIdOidSP = BankruptUtil.call_ACCOUNT_GET_MEMBER("", "", spin.getAsString("SENDER_MEMBER"));
		if (mbrIdOidSP.existsKey("MBR_OID"))
			mbrIdOid = mbrIdOidSP.getAsString("MBR_OID");

		spPrivilage.put("MBR_ID_OID", BankruptUtil.call_ACCOUNT_GET_MEMBER(null, null, mbrIdOid));
		spPrivilage.put("MSG_TYPE", IFLAS_TASFIYE);
		spPrivilage.put("MSG_PURPOSE", GRANT_BANKRUPT_CANCEL_CLOSED);
		SP spOut = ServiceExecuter.execute(spPrivilage);

		if (!spOut.existsKey("AUTH_ID_OID"))
			return;

		grantBankruptCancelClosedProcess(spin);
	}
}