package tr.com.mkk.ksp.bankrupt;

import java.math.BigDecimal;
import java.util.Iterator;

import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.bankrupt.internal.BankruptConstants;
import tr.com.mkk.ksp.bankrupt.internal.BankruptUtil;
import tr.com.mkk.ksp.bankrupt.orm.Bankrupt;
import tr.com.mkk.ksp.bankrupt.orm.BankruptTransactions;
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
 * İflas kapama kaldırma işlemlerini gerçekleştirir.
 * 
 * @author hpekgoz
 */
@Component(name = MksComponent.Bankrupt)
public class IF12 implements KSPConstants, BankruptConstants {

	/**
	 * <b>Servis adi: </b>SERVICE_IF_BANKRUPT_REMOVE_PROCESS <br>
	 * <b>Amac: </b>İflas Kaldırma İşleminin türünü (Giriş/Onay/İptal)
	 * belirleyip ilgili metodlara gönderir. <br>
	 * <b>Spec: </b>
	 * http://confluence.mkk.com.tr/pages/viewpage.action?pageId=10715493 <br>
	 * <b>Input: </b>ISLEM_TIP,NEW_TX(ops),NEW_TX
	 * varsa{ORDER_INDEX,MESSAGE_OID,SENDER_MEMBERSENDER_REFERENCE <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>-
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SERVICE_IF_BANKRUPT_REMOVE_PROCESS)
	public static SP bankruptRemoveProcess(SP spin) throws KSPException {
		SP spout = new SP();
		String msgType = spin.getAsString("ISLEM_TIP");

		try {
			if (msgType.equals(NEW_BANKRUPT_REMOVE)) {
				spout = newBankruptRemoveProcess(spin);
			}
			else if (msgType.equals(CANCEL_BANKRUPT_REMOVE)) {
				cancelBankruptRemoveProcess(spin);
			}
			else if (msgType.equals(GRANT_BANKRUPT_REMOVE)) {
				grantBankruptRemoveProcess(spin);
			}
		}
		catch (Exception e) {
			if (spin.existsKey("NEW_TX"))
				BankruptUtil.makeNotification(spin, new KSPException(e).getCode(), spin.getAsString("ORDER_INDEX"), spin.getAsString("MESSAGE_OID"),
						spin.getAsString("SENDER_MEMBER"), msgType, IFLAS_TASFIYE, spin.getAsString("SENDER_REFERENCE"), "",
						spin.existsKey("NEW_TX"));
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * İflas Kaldırma Onay işlemini gerekleştirir.
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	private static SP grantBankruptRemoveProcess(SP spin) throws KSPException {
		Session session = null;
		Iterator iter = null;

		try {
			String senderReference = spin.existsKey("SENDER_REFERENCE") ? spin.getAsString("SENDER_REFERENCE") : "";
			session = HibernateUtil.getSession();
			// yatırımcı iflas referans numarsı kontrolü yapılmaktadır
			BigDecimal bankruptRemoveRefNo = spin.get("REF_NO").toBigDecimal();
			
			String mbrIdFromSP = spin.getAsStringNotFound("MBR_ID");
			Bankrupt bankruptOnRemoveIflas = BankruptUtil.getBankruptByRefNoAndMbrIdOrMbrIdOid(bankruptRemoveRefNo, mbrIdFromSP, null);

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(bankruptOnRemoveIflas);
				session.refresh(bankruptOnRemoveIflas);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, e);
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi");
			}

			// yatırımcı iflas referans numarası kontrol edilmektedir
			if (bankruptOnRemoveIflas == null) {
				throw new KSPException(ErrorConstants.TM122_errorCode, "Yatırımcı iflas referans numarası tanımlı olmalıdır");
			}

			// yatırımcı iflas referans numarası kontrol edilmektedir
			if (bankruptOnRemoveIflas.getBankruptRemoveRefNo() == null) {
				throw new KSPException(ErrorConstants.TM122_errorCode, "Yatırımcı iflas referans numarası tanımlı olmalıdır");
			}

			Bankrupt bankruptOnNewIflas = BankruptUtil.getBankruptByRefNoAndMbrIdOrMbrIdOid(bankruptOnRemoveIflas.getBankruptRemoveRefNo(), null, bankruptOnRemoveIflas.getMbrIdOid());

			if (!bankruptOnRemoveIflas.getOpStat().equals(IFLAS_KALDIRMA_KABUL_GIRIS)) {
				throw new KSPException(ErrorConstants.TM124_errorCode, "iflas kaldırma referans nosunun durum kodu GR olmalıdır");
			}

			if (!bankruptOnNewIflas.getOpStat().equals(IF_STATUS_ONAY)) {
				throw new KSPException(ErrorConstants.TM157_errorCode, "Kaldırılacak iflas referans numarasının durum kodu ON olmalıdır");
			}

			// iflas kaldırma referans nolu kaydın durum kodu iflas kaldırma
			// onay olarak güncellenir
			bankruptOnRemoveIflas.setOpStat(IFLAS_KALDIRMA_KABUL_ONAY);
			session.update(bankruptOnRemoveIflas);

			// iflas referans nolu kaydın durum kodu ise iflas iptal olarak
			// güncellenir
			bankruptOnNewIflas.setOpStat(IF_STATUS_REMOVED_BANKRUPT);
			session.update(bankruptOnNewIflas);

			// iflası kaldırılan yatırımcıya ait hesap yasaklılık durumu normal
			// işlem yapabilir olarak güncellenir
			String invOid = bankruptOnNewIflas.getInvOid();
			// yatırımcı listesi çekiliyor
			SP invSp = new SP();
			invSp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
			invSp.put("OID", invOid);
			invSp.put("INV_STAT", "");
			invSp = ServiceExecuter.execute(invSp);

			SP accSp = new SP();
			accSp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_BY_INV_REGNO);
			accSp.put("CRI_REG_NO", invSp.getAsString("REG_NO"));
			accSp.put("MBR_OID", bankruptOnNewIflas.getMbrIdOid());
			accSp.put("INV_STAT", KSPConstants.HEPSI);
			accSp = ServiceExecuter.execute(accSp);

			String subAccs[] = new String[6];
			subAccs[0] = BankruptUtil.getSubAccountFromCode(KSPConstants.TRANSFER_EDILECEK_KIYMETLER);
			subAccs[1] = BankruptUtil.getSubAccountFromCode(KSPConstants.SARTLI_VIRMAN_BLOKAJ);
			subAccs[2] = BankruptUtil.getSubAccountFromCode(KSPConstants.TAV);
			subAccs[3] = BankruptUtil.getSubAccountFromCode(KSPConstants.ODUNC_ALICI_HISSE_SENEDI_PIYASASI_ALT_HESABI);
			subAccs[4] = BankruptUtil.getSubAccountFromCode(KSPConstants.ODUNC_HISSE_SENEDI_PIYASASI_ALT_HESABI);
			subAccs[5] = BankruptUtil.getSubAccountFromCode(KSPConstants.FBLK);

			// iflas heraket listesi referans no bazında taranır
			// referans no ve hesap bazinda taranmasina gerek yok. o sekilde
			// taranmasi fazladan DB baglantisi anlamina gelir.
			Query transQuery = session.createQuery("select brTrans from BankruptTransactions brTrans where brTrans.bankruptOid=:bankruptOid");
			transQuery.setParameter("bankruptOid", bankruptOnNewIflas.getObjid());
			iter = transQuery.iterate();

			boolean transfer = true;
			while (iter.hasNext()) {
				BankruptTransactions brTrans = (BankruptTransactions) iter.next();
				BigDecimal balance = brTrans.getAmount();
				for (int i = 0; i < subAccs.length; i++) {
					if (brTrans.getSdrSubAccCodeOid().equals(subAccs[i])) {
						transfer = false;
					}
				}

				if (transfer) {
					try {
						BankruptUtil.createInstruction(new MKKDateTime(true).toDateString(),
								brTrans.getRcvMbrOid(),
								brTrans.getSdrMbrOid(),
								brTrans.getRcvAccOid(),
								brTrans.getSdrAccOid(),
								brTrans.getRcvSubAccCodeOid(),
								brTrans.getSdrSubAccCodeOid(),
								brTrans.getIsinMicOid(),
								brTrans.getAddDefCodeOid(),
								balance,
								KSPConstants.IFLAS_IPTALI_NEDENIYLE_GIRIS,
								spin.getAsString("MESSAGE_OID"),
								spin.getAsString("ORDER_INDEX"),
								spin.getAsString("ORDER_INDEX"),
								spin.getAsString("SENDER_MEMBER"),
								senderReference,
								brTrans.getPlListOid() != null ? brTrans.getPlListOid() : "",
								GRANT_BANKRUPT_REMOVE);
					}
					catch (KSPException e) {
						if (e.getCode().equals(ErrorConstants.B001_errorCode)) {
							balance = new BigDecimal("0");
							// Bakiye yetersiz hatası verirse mevcut bakiyeyi
							// bul.
							// mevcut bakiye sıfırdan büyük ise mevcut bakiye
							// kadar geri dönüş işlemi yap.
							SP balanceSp = BankruptUtil.getAccountBalance(brTrans.getRcvMbrOid(), brTrans.getRcvAccOid(),
									brTrans.getRcvSubAccCodeOid(),
									brTrans.getAddDefCodeOid(),
									brTrans.getIsinMicOid());
							if (balanceSp.existsKey("BALANCE"))
								balance = balanceSp.get("BALANCE").toBigDecimal();

							if (balance.compareTo(new BigDecimal("0")) > 0)
								BankruptUtil.createInstruction(new MKKDateTime(true).toDateString(),
										brTrans.getRcvMbrOid(),
										brTrans.getSdrMbrOid(),
										brTrans.getRcvAccOid(),
										brTrans.getSdrAccOid(),
										brTrans.getRcvSubAccCodeOid(),
										brTrans.getSdrSubAccCodeOid(),
										brTrans.getIsinMicOid(),
										brTrans.getAddDefCodeOid(),
										balance,
										KSPConstants.IFLAS_IPTALI_NEDENIYLE_GIRIS,
										spin.getAsString("MESSAGE_OID"),
										spin.getAsString("ORDER_INDEX"),
										spin.getAsString("ORDER_INDEX"),
										spin.getAsString("SENDER_MEMBER"),
										senderReference,
										brTrans.getPlListOid() != null ? brTrans.getPlListOid() : "",
										GRANT_BANKRUPT_REMOVE);
						}
						else
							throw e;
					}

					if (brTrans.getPlListOid() != null) {
						// rehin teminat listesine giriş yaratılır
						SP emirSp = new SP();
						emirSp.setServiceName(MksServiceEnum.MKK_RT_INSERT_NEW_ENTRY);
						emirSp.put("PL_LIST_OID", brTrans.getPlListOid());
						emirSp.put("REASON", IFLAS_ACIKLAMA);
						emirSp.put("MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
						emirSp.put("SENDER", spin.getAsString("SENDER"));
						emirSp.put("ISIN_MIC_OID", brTrans.getIsinMicOid());
						emirSp.put("ADD_DEF_OID", brTrans.getAddDefCodeOid());
						emirSp.put("AMOUNT", balance);
						emirSp = ServiceExecuter.execute(emirSp);
					}
				}

				// iflas yatırımcı hareket bilgilerinin durum kodu iade olarak
				// güncellenir
				brTrans.setOpStat(IFLAS_IADE);
				session.save(brTrans);

				transfer = true;
			}

			String hesapDurum = NORMAL_ISLEM_YAPABILIR;

			String invFirstName = invSp.getAsString("FIRST_NAME");
			String invLastName = invSp.getAsString("LAST_NAME");
			String invTitle = invSp.getAsString("TITLE");

			SP mbrNotifSp = new SP();
			mbrNotifSp.put("SUBJECT_PARAM", SUBJECT_NOTIF_LIFT_BANKRUPT + "-" + invFirstName + " " + invLastName + " " + invTitle);
			mbrNotifSp.put("FIRST_NAME", invFirstName);
			mbrNotifSp.put("LAST_NAME", invLastName);
			mbrNotifSp.put("TITLE", invTitle);
			mbrNotifSp.put("COURT_NAME", bankruptOnRemoveIflas.getCourtName());
			mbrNotifSp.put("NOTIF_DATE", bankruptOnRemoveIflas.getNorDate());
			mbrNotifSp.put("SENTENCE_NO", bankruptOnRemoveIflas.getSentenceNo());
			mbrNotifSp.put("REGISTRY_NO", invSp.getAsString("REG_NO"));
			int size = 0;

			String tempMbrId = "";
			if (accSp.getSize("LIST") > 0)
				tempMbrId = accSp.getAsString("LIST", 0, "MBR_ID");

			for (int i = 0; i < accSp.getSize("LIST"); ++i) {
				String mbrId = accSp.getAsString("LIST", i, "MBR_ID");

				String mernis = invSp.getAsString("MERNIS");
				String domReal = invSp.getAsString("FOREIGN_FLAG"); // Uyruk
				String real = invSp.getAsString("GERCEK_TUZEL"); // Kimlik

				if ("".equals(mernis) && (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)))
					hesapDurum = GECICI_ISLEM_YAPAMAZ;
				else {
					SP spTedbir = new SP();
					spTedbir.setServiceName(MksServiceEnum.DISTRESS_IS_INVESTOR_HAS_POLICY);
					spTedbir.put("REGISTRY_NO_OID", invOid);
					spTedbir = ServiceExecuter.execute(spTedbir);
					if (spTedbir.get("HAS_POLICY").toBoolean())
						hesapDurum = GECICI_ISLEM_YAPAMAZ;
					else
						hesapDurum = NORMAL_ISLEM_YAPABILIR;
				}

				// herbir hesabın yasaklılık durum bilgisi normal işlem
				// yapabilir yapılır
				SP updateAccSp = new SP();
				updateAccSp.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_ACCOUNT);
				updateAccSp.put("ACC_OID", accSp.getAsString("LIST", i, "ACC_OID"));
				updateAccSp.put("ACC_BANN_STAT", hesapDurum);
				updateAccSp.put("OP_TYPE", ACC_LOG_OP_IF12);
				updateAccSp.put("MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
				updateAccSp = ServiceExecuter.execute(updateAccSp);

				if (!mbrId.equals(tempMbrId)) {
					BankruptUtil.makeNotification(mbrNotifSp, ErrorConstants._0000_errorCode, spin.getAsString("ORDER_INDEX"), spin.getAsString("MESSAGE_OID"),
							spin.getAsString("SENDER_MEMBER"), NOTIF_LIFT_BANKRUPT, IFLAS_TASFIYE, senderReference, "", spin.existsKey("NEW_TX"));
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
						spin.getAsString("SENDER_MEMBER"), NOTIF_LIFT_BANKRUPT, IFLAS_TASFIYE, senderReference, "", spin.existsKey("NEW_TX"));

			session.flush();

			SP spNotif = new SP();
			spNotif.put("REF_NO", bankruptRemoveRefNo);

			BankruptUtil.makeNotification(spNotif, ErrorConstants._0000_errorCode, spin.getAsString("ORDER_INDEX"), spin.getAsString("MESSAGE_OID"),
					spin.getAsString("SENDER_MEMBER"), GRANT_BANKRUPT_REMOVE_NOTIF, IFLAS_TASFIYE, senderReference, "",
					spin.existsKey("NEW_TX"));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iter);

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
	private static SP cancelBankruptRemoveProcess(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		String logNote = "IF12CancelLogNote";

		try {
			session = HibernateUtil.getSession();

			// yatırımcı iflas referans numarsı kontrolü yapılmaktadır
			BigDecimal bankruptRemoveRefNo = spin.get("REF_NO").toBigDecimal();
			
			String mbrId = spin.getAsStringNotFound("MBR_ID");
			Bankrupt bankrupt = BankruptUtil.getBankruptByRefNoAndMbrIdOrMbrIdOid(bankruptRemoveRefNo, mbrId, null);
			
			if (bankrupt == null) {
				throw new KSPException(ErrorConstants.TM122_errorCode, "Yatırımcı iflas kaldırma referans numarası tanımlı olmalıdır");
			}

			if (!bankrupt.getOpStat().equals(IFLAS_KALDIRMA_KABUL_GIRIS)) {
				throw new KSPException(ErrorConstants.TM124_errorCode, "ilgili kaydın durum kodu KG olmalıdır");
			}

			bankrupt.setOpStat(IFLAS_KALDIRMA_IPTAL);
			session.update(bankrupt);
			session.flush();

			SP spNotif = new SP();
			spNotif.put("REF_NO", bankruptRemoveRefNo);
			String senderReference = spin.existsKey("SENDER_REFERENCE") ? spin.getAsString("SENDER_REFERENCE") : "";
			BankruptUtil.makeNotification(spNotif, ErrorConstants._0000_errorCode, spin.getAsString("ORDER_INDEX"), spin.getAsString("MESSAGE_OID"),
					spin.getAsString("SENDER_MEMBER"), CANCEL_BANKRUPT_REMOVE, IFLAS_TASFIYE, senderReference, logNote, spin.existsKey("NEW_TX"));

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
	private static SP newBankruptRemoveProcess(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();

		String userType = spin.getAsString("SENDER_TYPE");
		String senderMember = spin.getAsString("SENDER_MEMBER");
		BigDecimal bankruptRefNo = spin.get("BANKRUPT_REF_NO").toBigDecimal();

		String courtName = spin.getAsString("COURT_NAME");
		String sentenceNo = spin.getAsString("SENTENCE_NO");
		String notifDate = spin.getAsString("NOTIFICATION_DATE");
		String explanation = spin.getAsString("EXPLANATION");
		String logNote = "IF12NewLogNote";

		try {
			session = HibernateUtil.getSession();

			String mbrIdFromSP = spin.getAsStringNotFound("MBR_ID");
			Bankrupt bankrupt = BankruptUtil.getBankruptByRefNoAndMbrIdOrMbrIdOid(bankruptRefNo, mbrIdFromSP, null);
			
			if (bankrupt == null)
				throw new KSPException(ErrorConstants.TM122_errorCode, "Yatırımcı iflas referans numarası tanımlı olmalıdır");
			else if (!bankrupt.getOpStat().equals(IF_STATUS_ONAY))
				throw new KSPException(ErrorConstants.TM157_errorCode, "Kaldırılacak iflas referans numarasının durum kodu ON olmalıdır");

			// Bilgileri ileten AK ise, iflas bilgilerini ileten de AK
			// olmalidir.
			// Bilgileri iletenin AK olup olmadigini bulabilmek icin DB'deki
			// userCreated alaninda kayitli olan kullanicinin
			// hangi kurum/kurulus altinda oldugunu bulmak gerekiyor.
			
			// BURAKLA KONUŞ BURANIN UYARISI
			
			SP userSp = new SP();
			userSp.put("USER_CODE", spin.getAsString("SENDER"));// bankrupt.getUserCreated());
			userSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSp = ServiceExecuter.execute(userSp);


			if ((new MKKDateTime(true).toDateString()).compareTo(notifDate) < 0)
				throw new KSPException(ErrorConstants.TM05_errorCode, "Bildirim tarihi güncel tarihten sonra olamaz");

			// eğer kullanıcı MKK değilse iflas kaydini olusturan ve kaldıran
			// aynı kurumdan olmalıdır
			SP memberSp = new SP();
			memberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memberSp.put("OID", userSp.getAsString("MBR_ID_OID"));
			memberSp = ServiceExecuter.execute(memberSp);

			if (userType.equals(KSPConstants.ARACI_KURULUS_ANA_YETKILISI) || userType.equals(KSPConstants.ARACI_KURULUS_KULLANICISI))
				if (!senderMember.equals(memberSp.getAsString("MBR_ID")))
					throw new KSPException(ErrorConstants.TM123_errorCode, "yasağı koyan ve kaldıran aynı üyede olmalıdır");

			// referans numarası üretiliyor
			long refNo = Long.parseLong(HibernateUtil.sequenceGenerator("SEQ_BANKRUPT_REF_NO"));

			Bankrupt newBankrupt = new Bankrupt();
			newBankrupt.setBankruptRefNo(new BigDecimal(refNo));
			newBankrupt.setBankruptRemoveRefNo(bankrupt.getBankruptRefNo());
			newBankrupt.setInvOid(bankrupt.getInvOid());
			newBankrupt.setCourtName(courtName);
			newBankrupt.setSentenceNo(sentenceNo);
			newBankrupt.setNorDate(notifDate);
			newBankrupt.setBankruptExp(explanation);
			newBankrupt.setOperationCode(IF_OPERATION_CODE_REMOVE_IFLAS);
			newBankrupt.setOpStat(IFLAS_KALDIRMA_KABUL_GIRIS);
			newBankrupt.setUserCreated(spin.getAsString("SENDER"));
			newBankrupt.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			newBankrupt.setMbrIdOid(bankrupt.getMbrIdOid());
			session.save(newBankrupt);
			session.flush();

			// Otomatik Onay Baslama
			// eger giris yapan kullanicinin yetkisi varsa onay islemi otomatik
			// olarak yapilacaktir.
			spin.put("REF_NO", refNo);
			autoApprove(spin);
			// Otomatik Onay Bitis

			spout.put("IFLAS_KALDIRMA_REF_NO", new BigDecimal(refNo));

			SP spNotif = new SP();
			spNotif.put("COURT_NAME", courtName);
			spNotif.put("SENTENCE_NO", sentenceNo);
			spNotif.put("NOTIFICATION_DATE", notifDate);
			spNotif.put("EXPLANATION", explanation);
			spNotif.put("BANKRUPT_REF_NO", bankruptRefNo);
			spNotif.put("REF_NO", refNo);

			String senderReference = spin.existsKey("SENDER_REFERENCE") ? spin.getAsString("SENDER_REFERENCE") : "";
			BankruptUtil.makeNotification(spNotif, ErrorConstants._0000_errorCode, spin.getAsString("ORDER_INDEX"), spin.getAsString("MESSAGE_OID"),
					spin.getAsString("SENDER_MEMBER"), NEW_BANKRUPT_REMOVE, IFLAS_TASFIYE, senderReference, logNote, spin.existsKey("NEW_TX"));
			return spout;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	private static void autoApprove(SP spin) throws KSPException {
		String userCode = spin.getAsString("SENDER");
		String senderMember = spin.getAsString("SENDER_MEMBER");
		SP spPrivilage = new SP();
		spPrivilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
		spPrivilage.put("USER_CODE", userCode);

		String mbrIdOid = null;
		SP mbrIdOidSP = BankruptUtil.call_ACCOUNT_GET_MEMBER("", "", senderMember);
		if (mbrIdOidSP.existsKey("MBR_OID"))
			mbrIdOid = mbrIdOidSP.getAsString("MBR_OID");

		spPrivilage.put("MBR_ID_OID", mbrIdOid);
		spPrivilage.put("MSG_TYPE", IFLAS_TASFIYE);
		spPrivilage.put("MSG_PURPOSE", GRANT_BANKRUPT_REMOVE);
		SP spOut = ServiceExecuter.execute(spPrivilage);

		if (!spOut.existsKey("AUTH_ID_OID"))
			return;

		grantBankruptRemoveProcess(spin);
	}

}