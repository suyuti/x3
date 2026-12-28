package tr.com.mkk.ksp.account;

import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.mernis.MaliyeUtil;
import tr.com.mkk.ksp.account.mernis.MernisUtil;
import tr.com.mkk.ksp.account.mernis.TaxIdentityInfo;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.TempAccsInMbr;
import tr.com.mkk.ksp.account.orm.TempInvestor;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * Hesap ile kimlik eşleştirmesi esnasında maliye red alan kayıtların onayını gerçekleştirir. Bu kayıtların mernis durumları kabul veya sorulacak olmalıdır.
 * 
 * @author fseyhan
 */
@Component(name = MksComponent.Account)
public class TH22 implements KSPConstants, ErrorConstants {
	/**
	 * Vergi kimlik no onay geçerlilik kontrolünü yapar.
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void confirmTaxNoValidator(SP spin) throws KSPException {
	}

	/**
	 * Maliye red, mernis kabul veya sorulacak olan kayıtları manual olarak onaylar.
	 * 
	 * @param spIn girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CONFIRM_TAXNO, validatorMethod = "confirmTaxNoValidator")
	public SP processOrder_CONFIRM_TAXNO(SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String msgOID = spIn.existsKey("MESSAGE_OID") ? spIn.getAsString("MESSAGE_OID") : "";
			String mbrId = spIn.get("MEMBER_ID").toString();
			String accNo = spIn.get("ACC_NO").toString();
			String tempInvestorOid = spIn.get("TEMP_INV_OID").toString();
			boolean opTypeTH22 = "TH22".equals(spIn.getAsString("OP_TYPE"));
			boolean isAccBannedStatUpdated = false;

			Account account = AccountUtil.getAccount(mbrId, accNo, false);
			if (account == null || AccountUtil.hasAccInvestors(mbrId, accNo)) {// kayıt
																				// yok
																				// veya
																				// var
																				// ama
																				// eşleşmiş
				throw new KSPException(TM91_errorCode,
						"ACCS_IN_MBRS Listesinde Üye kodu ve Hesap no’ya ait durumu “Eşleşmemiş” olan bir kayıt olmalıdır.");
			}
			TempAccsInMbr tempAccsInMbr = null;
			TempInvestor tempInvestor = AccountUtil.getTempInvestorsByOid(tempInvestorOid);

			if (null == tempInvestor || tempInvestor.getRecordStatus().equals(KSPConstants.STATUS_DELETED))
				throw new KSPException(TM101_errorCode,
						"Hesap no ile belirtilmiş daha önceden EŞLEŞME BEKLEYEN HESAP(TEMP_ACCS_IN_MBRS) listesine kaydedilmiş Hesap Numarasının Statusu DZ,DÜZELTİLECEK olmalıdır");

			if (opTypeTH22) {
				TaxIdentityInfo maliye = MaliyeUtil.maliyeQueryDP(tempInvestor.getTaxNo());
				if (StringUtils.isNotBlank(maliye.getErrDesc())) {
					throw new KSPException(Y065_errorCode, "MALIYE tablosunda böyle bir kayıt yoktur.");
				}
				MaliyeUtil.insertMaliye(maliye);
				tempAccsInMbr = AccountUtil.getTempAccInMbr(mbrId, accNo, ESLESME_DUZELTILECEK);
				if (tempAccsInMbr == null)
					throw new KSPException(TM101_errorCode,
							"Hesap no ile belirtilmiş daha önceden EŞLEŞME BEKLEYEN HESAP(TEMP_ACCS_IN_MBRS) listesine kaydedilmiş Hesap Numarasının Statusu DZ,DÜZELTİLECEK olmalıdır");
				if (!tempInvestor.getMaliyeStat().equals(MALIYE_RED)) {
					throw new KSPException(TM102_errorCode,
							"Alınan mesajda “Vergi Kimlik No”ile belirtilmiş daha önceden ONAY BEKLEYEN KİMLİK listesine kaydedilmiş, mesajdaki Hesap Numarası ile ilişkilendirilmiş, Kimliğin Maliye Statusu “MR – Maliye Red” olmalıdır.");
				}

			}
			else {
				if (!tempInvestor.getMaliyeStat().equals(MALIYE_SORULACAK)) {
					throw new KSPException(TM835_errorCode,
							"Alınan mesajda “Vergi Kimlik No”ile belirtilmiş daha önceden ONAY BEKLEYEN KİMLİK listesine kaydedilmiş, mesajdaki Hesap Numarası ile ilişkilendirilmiş, Kimliğin Maliye Statusu “MR – Maliye Red” olmalıdır.");
				}
				tempAccsInMbr = AccountUtil.getTempAccInMbr(mbrId, accNo, ESLESME_ONAY);
			}

			if (tempAccsInMbr == null) {
				throw new KSPException(opTypeTH22 ? TM101_errorCode : TM834_errorCode,
						"Üyekodu + Hesap no ya ait EŞLEŞME BEKLEYEN HESAP listesindeki kaydın statusü “GR-Giriş” olmalıdır.");
			}

			Investor investor = AccountUtil.getInvestorByTaxNo(tempInvestor.getTaxNo(), "");
			if (investor != null) {
				throw new KSPException(Y155_errorCode, "Vergi Kimlik No INVESTORS Listesinde bulunmamalıdır.");
			}

			tempInvestor.setMaliyeStat(MALIYE_KABUL);
			session.update(tempInvestor);

			tempAccsInMbr = tempInvestor.getAccMbr();
			if (TEKIL_HESAP.equals(account.getJointAcc())) {
				if (tempInvestor.getInvStat().equals(MERNIS_KABUL) || tempInvestor.getInvStat().equals(MERNIS_SORULACAK)) {
					tempAccsInMbr.setOpStat(ESLESME_ONAY);
				}
				else {
					tempAccsInMbr.setOpStat(ESLESME_DUZELTILECEK);
				}
			}
			else if (MUSTEREK_HESAP.equals(account.getJointAcc())) {
				boolean anyRed = false;
				Iterator iterInvControl = AccountUtil.getTempInvestors(tempAccsInMbr).iterator();
				while (iterInvControl.hasNext()) {
					TempInvestor tempInvCtrl = (TempInvestor) iterInvControl.next();
					if (!tempInvestor.getObjid().equals(tempInvCtrl.getObjid())
							&& (tempInvCtrl.getInvStat().equals(MERNIS_RED) || tempInvCtrl.getMaliyeStat().equals(MALIYE_RED))) {
						anyRed = true;
					}
				}
				if (anyRed) {
					tempAccsInMbr.setOpStat(ESLESME_DUZELTILECEK);
				}
				else {
					tempAccsInMbr.setOpStat(ESLESME_ONAY);
				}
			}
			session.update(tempAccsInMbr);
			session.flush();// burada flush etmek zorundayız

			if (tempInvestor.getInvStat().equals(MERNIS_KABUL)) {

				boolean allInvsMatched = false;
				try {
					AccountUtil.createInvestor(tempInvestor);
					allInvsMatched = true;
				}
				catch (KSPException e) {
					tempInvestor.setInvStat(MERNIS_RED);
					tempInvestor.setMaliyeStat(MALIYE_RED);
					// Bilgi amacli Mernis Stat Reason a bilgi yazilir
					if (MernisUtil.getExceptionAsString(e).length() > 250)
						tempInvestor.setMernisStatReason(MernisUtil.getExceptionAsString(e).substring(0, 249));
					else
						tempInvestor.setMernisStatReason(MernisUtil.getExceptionAsString(e));
					session.update(tempInvestor);
					AccountUtil.makeStateChangeNotification(tempInvestor);
					tempAccsInMbr.setOpStat(ESLESME_DUZELTILECEK);
					session.update(tempAccsInMbr);
					session.flush();
				}

				boolean anyRed = false;

				Iterator iterInvControl = AccountUtil.getTempInvestors(tempAccsInMbr).iterator();
				while (iterInvControl.hasNext()) {

					TempInvestor tempInvCtrl = (TempInvestor) iterInvControl.next();
					if (!tempInvCtrl.getInvStat().equals(MERNIS_KABUL) || !tempInvCtrl.getMaliyeStat().equals(MALIYE_KABUL)) {
						allInvsMatched = false;
					}

					if (tempInvCtrl.getInvStat().equals(MERNIS_RED) || tempInvCtrl.getMaliyeStat().equals(MALIYE_RED)) {
						anyRed = true;
					}
				}

				if (anyRed) {
					tempAccsInMbr.setOpStat(ESLESME_DUZELTILECEK);
					session.update(tempAccsInMbr);
				}

				if (allInvsMatched && !anyRed) {
					AccountUtil.createAccIdentities(tempInvestor, spIn);
					tempInvestor.setRecordStatus(STATUS_DELETED);
					tempInvestor.getAccMbr().setRecordStatus(STATUS_DELETED);
					session.update(tempInvestor);
					session.flush();
					// createAccIdentities metodu icinde AccBannedStat == K (KIMLIKSIZ) olan hesap kaydının AccBannedStat değeri N (NORMAL_ISLEM_YAPABILIR) olarak
					// guncellenir. Asagidaki blokta tekrar guncellemeye gerek yok. (Bknz: MKS2-7015)
					isAccBannedStatUpdated = true;
					if (account.getVob() != null && !account.getVob().equals(HAYIR)) {
						SP vobReg = new SP();
						vobReg.put("SEQ_NO", spIn.existsKey("SEQ_NO") ? spIn.getAsString("SEQ_NO") : "1");
						vobReg.put("MESSAGE_OID", spIn.getAsString("MESSAGE_OID"));
						vobReg.put("SENDER_REFERENCE", "");
						vobReg.put("SENDER_MEMBER", "MKK");
						TH16.vobRegistryNoNotification(mbrId, accNo, account, vobReg);
					}
				}

			}
			if (!isAccBannedStatUpdated && tempAccsInMbr.getOpStat().equals(ESLESME_ONAY)) {
				// Onay hatasız gerçekleşti, Hesap yasaklılık durumu
				// kimliksizden, normal işlem yapılabilire çevriliyor
				if (KIMLIKSIZ.equals(account.getAccBannedStat())) {
					AccsInMbr aim = account.getAccsInMbrs();
					AccountUtil.createAccBanStatUpdateLog(msgOID, aim, account.getAccBannedStat(), NORMAL_ISLEM_YAPABILIR,
							AccountConstants.ACC_LOG_OP_TH16);
					account.setAccBannedStat(NORMAL_ISLEM_YAPABILIR);
					session.update(account);
				}
			}

			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_CANCEL_TAXNO <br>
	 * <b>Amac: </b>Vergi kimlik no iptal işlemi. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MEMBER_ID, TEMP_INV_OID, ACC_NO <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CANCEL_TAXNO)
	public SP cancelTaxNo(SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String mbrId = spIn.get("MEMBER_ID").toString();
			String accNo = spIn.get("ACC_NO").toString();
			String tempInvestorOid = spIn.get("TEMP_INV_OID").toString();

			Account account = AccountUtil.getAccount(mbrId, accNo, true);
			if (account == null || AccountUtil.hasAccInvestors(mbrId, accNo)) {// kayıt
																				// yok
																				// veya
																				// var
																				// ama
																				// eşleşmiş
				throw new KSPException(TM91_errorCode,
						"ACCS_IN_MBRS Listesinde Üye kodu ve Hesap no’ya ait durumu “Eşleşmemiş” olan bir kayıt olmalıdır.");
			}
			TempAccsInMbr tempAccsInMbr = AccountUtil.getTempAccInMbr(mbrId, accNo, "");
			if (tempAccsInMbr == null) {
				throw new KSPException(TM92_errorCode, "EŞLEŞME BEKLEYEN HESAP listesinde Üye kodu + Hesap no-ya ait bir kayıt olmamalıdır");
			}

			TempInvestor tempInvestor = AccountUtil.getTempInvestorsByOid(tempInvestorOid);
			tempInvestor.setMaliyeStat(MALIYE_RED);
			session.update(tempInvestor);
			AccountUtil.makeStateChangeNotification(tempInvestor);
			tempAccsInMbr = tempInvestor.getAccMbr();
			tempAccsInMbr.setOpStat(ESLESME_DUZELTILECEK);
			session.update(tempAccsInMbr);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

}// end class