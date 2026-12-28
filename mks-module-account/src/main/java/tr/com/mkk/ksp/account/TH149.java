package tr.com.mkk.ksp.account;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.internal.AddressUtil;
import tr.com.mkk.ksp.account.internal.InvestorUtil;
import tr.com.mkk.ksp.account.mernis.MernisUtil;
import tr.com.mkk.ksp.account.mernis.Person;
import tr.com.mkk.ksp.account.orm.InvLogFieldMapping;
import tr.com.mkk.ksp.account.orm.InvLogOperation;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.account.orm.TempInvWithoutAccount;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.InvLogFieldMappingModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Hesap ile kimlik eşleştirme işleminin onayı veya iptali gerçekleştirilir.
 * 
 * @author fseyhan
 */
@Component(name = MksComponent.Account)
public class TH149 implements KSPConstants, ErrorConstants {

	private static final int MERNIS_STAT_RESON_LENGTH = 250;
	private static final String MERNIS_STAT_REASON_DEFAULT_DESC = "Sicil yaratılırken hata";
	private static final String MERNIS_STAT_REASON_DELIMITER = " - ";

	/**
	 * Hesap-kimlik eşleştirme onay geçerlilik kontrolu yapar.
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void matchingConfirmValidator(SP spin) throws KSPException {
	}

	/**
	 * Hesap-kimlik eşleştirme iptal geçerlilik kontrolu yapar.
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void matchingCancelValidator(SP spin) throws KSPException {
	}

	/**
	 * Hesapsız kimlik onaylama işlemlerini yapar. ACCOUNT_APPROVE_INVESTOR
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_APPROVE_INVESTOR)
	public static SP processApprove(SP spin) throws KSPException {
		Session session = null;
		String msgOID = "";
		try {
			session = HibernateUtil.getSession();
			msgOID = spin.existsKey("MESSAGE_OID") ? spin.getAsString("MESSAGE_OID") : "";
			BigDecimal msgSeqNo = spin.existsKey("SEQ_NO") ? new BigDecimal(spin.getAsString("SEQ_NO")) : new BigDecimal(1);
			String mbrId = spin.getAsStringNotFound("MEMBER_ID");
			String tempInvWoAccOid = spin.getAsString("TEMP_INV_WO_ACC_OID");
			for (int i = 0; i < 1; i++) {
				TempInvWithoutAccount tempInvWoAcc = AccountUtil.getTempInvWoAccByOid(tempInvWoAccOid);
				tempInvWoAcc.setApproveMsgIdOid(msgOID);
				String mernis = null != tempInvWoAcc.getMernis() ? tempInvWoAcc.getMernis().toString() : "";
				String vkn = null != tempInvWoAcc.getTaxNo() ? tempInvWoAcc.getTaxNo() : "";
				String title = null != tempInvWoAcc.getTitle() ? tempInvWoAcc.getTitle() : "";
				TH148.checkInvestor(mernis, vkn, title, mbrId);

				if (AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spin.getAsString("SENDER"), tempInvWoAcc.getMember().getMbrId(),
						KSPConstants.HESAP, AccountConstants.PURPOSE_TH148_APPROVE_INV_WO_ACC).isEmpty())
					throw new KSPException(MY04_errorCode, "Kullanıcının yetkisi yok. ");
				if (!StringUtils.equals(AccountConstants.OP_STAT_GR, tempInvWoAcc.getOpStat())) {
					throw new KSPException(TM976_errorCode,
							"Mesajın işlevi Onay ise ONAY BEKLEYEN KİMLİK(temp_inv) listesinde ilgili kaydın durumu GR - Giriş olmalıdır. .");
				}
				tempInvWoAcc.setOpStat(ESLESME_ONAY);
				session.update(tempInvWoAcc);
				session.flush();

				if ((tempInvWoAcc.getGercekTuzel().equals(KIMLIK_GERCEK)
						&& tempInvWoAcc.getForeignFlg().equals(UYRUK_YERLI)) ||
						(tempInvWoAcc.getGercekTuzel().equals(KIMLIK_GERCEK)
								&& tempInvWoAcc.getForeignFlg().equals(UYRUK_YABANCI)
								&& tempInvWoAcc.getMernis() != null && StringUtils.isNotBlank(tempInvWoAcc.getMernis().toString()))) {
					Query<?> query = session.createQuery("select inv from Investor inv where inv.mernis =:mernis ");
					query.setParameter("mernis", tempInvWoAcc.getMernis());
					List investorList = query.list();
					if (investorList.size() > 0) {
						Investor investor = (Investor) investorList.get(0);
						if (investor.getFirstName().equals(tempInvWoAcc.getFirstName())
								&& investor.getLastName().equals(tempInvWoAcc.getLastName())
								&& checkBirthDate(investor.getBirthDate(), tempInvWoAcc.getBirthDate().toString())
								&& investor.getForeignFlg().equals(tempInvWoAcc.getForeignFlg())
								&& investor.getGercekTuzel().equals(tempInvWoAcc.getGercekTuzel()))

						{
							fullMatchingInvestor(tempInvWoAcc, investor, spin, msgOID, msgSeqNo);
							continue;

						}
						else {
							partialMatchingInvestor(tempInvWoAcc, investor.getRegistryNo());

							if (tempInvWoAcc.getGercekTuzel().equals(KIMLIK_GERCEK) && tempInvWoAcc.getForeignFlg().equals(UYRUK_YERLI))
								updateInvestorByMernis(tempInvWoAcc, investor, spin);
							else {
								if (!investor.getFirstName().equals(tempInvWoAcc.getFirstName())) {
									tempInvWoAcc.setMernisStatReason("TH148 - Kısmi Uyuşma,Ad (" + investor.getRegistryNo() + "-"
											+ investor.getFirstName() + " " + investor.getLastName() + ")");
									session.update(tempInvWoAcc);
								}
								else if (!investor.getLastName().equals(tempInvWoAcc.getLastName())) {
									tempInvWoAcc.setMernisStatReason("TH148 - Kısmi Uyuşma,Soyad (" + investor.getRegistryNo() + "-"
											+ investor.getFirstName() + " " + investor.getLastName() + ")");
									session.update(tempInvWoAcc);
								}
								else if (!checkBirthDate(investor.getBirthDate(), tempInvWoAcc.getBirthDate().toString())) {
									tempInvWoAcc.setMernisStatReason("TH148 - Kısmi Uyuşma,Doğum Tarihi (" + investor.getRegistryNo() + "-"
											+ investor.getFirstName() + " " + investor.getLastName() + ")");
									session.update(tempInvWoAcc);
								}
								else if (!investor.getForeignFlg().equals(tempInvWoAcc.getForeignFlg())) {
									tempInvWoAcc.setMernisStatReason("TH148 - Kısmi Uyuşma,Uyruk (" + investor.getRegistryNo() + "-"
											+ investor.getFirstName() + " " + investor.getLastName() + ")");
									session.update(tempInvWoAcc);
								}
								else if (!investor.getGercekTuzel().equals(tempInvWoAcc.getGercekTuzel())) {
									tempInvWoAcc.setMernisStatReason("TH148 - Kısmi Uyuşma,Kimlik Tipi(" + investor.getRegistryNo() + "-"
											+ investor.getFirstName() + " " + investor.getLastName() + ")");
									session.update(tempInvWoAcc);
								}
							}
							continue;
						}
					}
				}
				else if (tempInvWoAcc.getGercekTuzel().equals(KIMLIK_GERCEK)
						&& tempInvWoAcc.getForeignFlg().equals(UYRUK_YABANCI)
						&& (tempInvWoAcc.getMernis() == null || StringUtils.isBlank(tempInvWoAcc.getMernis().toString()))) {
					// TH148.6.c.iv.2
					Query<?> query = session.createQuery("select inv from Investor inv where inv.firstName =:firstName " +
							"and inv.lastName =:lastName and inv.birthDate =:birthDate and inv.birthPlace =:birthPlace " +
							"and inv.fatherName =:fatherName and inv.motherName =:motherName and inv.country.objid =:country ");
					query.setParameter("firstName", tempInvWoAcc.getFirstName());
					query.setParameter("lastName", tempInvWoAcc.getLastName());
					query.setParameter("birthDate", tempInvWoAcc.getBirthDate());
					query.setParameter("birthPlace", tempInvWoAcc.getBirthPlace());
					query.setParameter("fatherName", tempInvWoAcc.getFatherName());
					query.setParameter("motherName", tempInvWoAcc.getMotherName());
					query.setParameter("country", tempInvWoAcc.getCountry().getObjid());
					List investorList = query.list();
					if (investorList.size() > 0) {
						Investor investor = (Investor) investorList.get(0);

						if ((investor.getTaxNo() == null
								&& tempInvWoAcc.getTaxNo() == null)
								|| (investor.getTaxNo() != null
										&& tempInvWoAcc.getTaxNo() != null
										&& investor.getTaxNo().equals(tempInvWoAcc.getTaxNo()))) {
							fullMatchingInvestor(tempInvWoAcc, investor, spin, msgOID, msgSeqNo);
							continue;
						}
						else {
							partialMatchingInvestor(tempInvWoAcc, investor.getRegistryNo());
							tempInvWoAcc.setMernisStatReason("TH148 - Kısmi Uyuşma, Vergi No (" + investor.getRegistryNo() + "-"
									+ investor.getFirstName() + " " + investor.getLastName() + ")");
							session.update(tempInvWoAcc);
							continue;
						}
					}
					// }
				}
				else {
					// TH148.6.c.iv.3
					Query<?> query = session.createQuery("select inv from Investor inv where inv.title =:title");
					query.setParameter("title", tempInvWoAcc.getTitle());
					List investorList = query.list();
					if (investorList.size() > 0) {
						Investor investor = (Investor) investorList.get(0);

						if ((investor.getForeignFlg().equals(UYRUK_YERLI) && investor.getGercekTuzel().equals(KIMLIK_TUZEL))
								|| (investor.getForeignFlg().equals(UYRUK_YERLI) && investor.getGercekTuzel().equals(KIMLIK_YATORTK))) {
							// TH148.6.c.4.3.a
							if (investor.getTaxNo() != null && investor.getTaxNo().equals(tempInvWoAcc.getTaxNo())
							        && investor.getTaxDept() != null && investor.getTaxDept().equals(tempInvWoAcc.getTaxDept())) {
								fullMatchingInvestor(tempInvWoAcc, investor, spin, msgOID, msgSeqNo);
								continue;
							}
							else {
								partialMatchingInvestor(tempInvWoAcc, investor.getRegistryNo());

								if (!(investor.getTaxNo() != null && investor.getTaxNo().equals(tempInvWoAcc.getTaxNo()))) {
									if (investor.getTaxNo() == null || investor.getTaxNo().equals(""))
										tempInvWoAcc.setMernisStatReason(
												"Kısmi Uyuşma, Sicil numarasında vergi no yoktur (" + investor.getRegistryNo() + ")");
									else
										tempInvWoAcc.setMernisStatReason(
												"TH148 - Kısmi Uyuşma, Vergi No (" + investor.getRegistryNo() + "-" + investor.getTitle() + ")");
									session.update(tempInvWoAcc);
								}
								else if (!(investor.getTaxDept() != null && investor.getTaxDept().equals(tempInvWoAcc.getTaxDept()))) {
									if (investor.getTaxDept() == null || investor.getTaxDept().equals(""))
										tempInvWoAcc.setMernisStatReason("Kısmi Uyuşma,Sicil numarasında vergi daire yoktur ("
												+ investor.getRegistryNo() + "-" + investor.getTitle() + ")");
									else
										tempInvWoAcc.setMernisStatReason(
												"TH148 - Kısmi Uyuşma, Vergi Daire (" + investor.getRegistryNo() + "-" + investor.getTitle() + ")");
									session.update(tempInvWoAcc);
								}

								continue;
							}
						}
						else if ((investor.getForeignFlg().equals(UYRUK_YABANCI) && investor.getGercekTuzel().equals(KIMLIK_TUZEL))
								|| (investor.getForeignFlg().equals(UYRUK_YABANCI) && investor.getGercekTuzel().equals(KIMLIK_FON))) {
							if (investor.getTaxNo() != null && !investor.getTaxNo().equals("")) {
								if (investor.getTaxNo().equals(tempInvWoAcc.getTaxNo())
										&& investor.getTaxDept() != null
										&& investor.getTaxDept().equals(tempInvWoAcc.getTaxDept())) {
									fullMatchingInvestor(tempInvWoAcc, investor, spin, msgOID, msgSeqNo);
									continue;
								}
								else {
									partialMatchingInvestor(tempInvWoAcc, investor.getRegistryNo());
									if (!investor.getTaxNo().equals(tempInvWoAcc.getTaxNo())) {
										tempInvWoAcc.setMernisStatReason(
												"TH148 - Kısmi Uyuşma,Vergi No (" + investor.getRegistryNo() + "-" + investor.getTitle() + ")");
										session.update(tempInvWoAcc);
									}
									else {
										tempInvWoAcc.setMernisStatReason(
												"TH148 - Kısmi Uyuşma,Vergi Daire (" + investor.getRegistryNo() + "-" + investor.getTitle() + ")");
										session.update(tempInvWoAcc);
									}
									continue;
								}
							}
							else {
								if (tempInvWoAcc.getTaxNo() != null && !tempInvWoAcc.getTaxNo().equals("")) {
									partialMatchingInvestor(tempInvWoAcc, investor.getRegistryNo());
									tempInvWoAcc.setMernisStatReason(
											"Sicilde Vergi No yoktur (" + investor.getRegistryNo() + "-" + investor.getTitle() + ")");
									session.update(tempInvWoAcc);
									continue;
								}
								else {
									fullMatchingInvestor(tempInvWoAcc, investor, spin, msgOID, msgSeqNo);
									continue;
								}
							}
						}
						else if (investor.getForeignFlg().equals(UYRUK_YERLI) && investor.getGercekTuzel().equals(KIMLIK_FON)) {
							if (investor.getTaxNo() == null || investor.getTaxNo().equals("")) {
								partialMatchingInvestor(tempInvWoAcc, investor.getRegistryNo());
								tempInvWoAcc.setMernisStatReason("Yatırımcıya ait sicil numarasında vergi no yoktur (" + investor.getRegistryNo()
										+ "-" + investor.getTitle() + ")");
								session.update(tempInvWoAcc);
								continue;
							}
							else if (investor.getTaxDept() == null || investor.getTaxDept().equals("")) {
								partialMatchingInvestor(tempInvWoAcc, investor.getRegistryNo());
								tempInvWoAcc.setMernisStatReason("Yatırımcıya ait sicil noda vergi dairesi yoktur (" + investor.getRegistryNo() + "-"
										+ investor.getTitle() + ")");
								session.update(tempInvWoAcc);
								continue;
							}
							else if (investor.getTaxNo().equals(tempInvWoAcc.getTaxNo())
									&& investor.getTaxDept().equals(tempInvWoAcc.getTaxDept())) {
								fullMatchingInvestor(tempInvWoAcc, investor, spin, msgOID, msgSeqNo);
								continue;
							}
							else {
								partialMatchingInvestor(tempInvWoAcc, investor.getRegistryNo());
								if (!(investor.getTaxNo().equals(tempInvWoAcc.getTaxNo()))) {
									tempInvWoAcc.setMernisStatReason(
											"TH148 - Kısmi Uyuşma,Vergi No (" + investor.getRegistryNo() + "-" + investor.getTitle() + ")");
									session.update(tempInvWoAcc);
								}
								else {
									tempInvWoAcc.setMernisStatReason(
											"TH148 - Kısmi Uyuşma,Vergi Daire (" + investor.getRegistryNo() + "-" + investor.getTitle() + ")");
									session.update(tempInvWoAcc);
								}
								continue;
							}
						}
						else if (investor.getGercekTuzel().equals(KIMLIK_DIGER)) {
							boolean invTaxDolu = investor.getTaxNo() != null && !investor.getTaxNo().equals("");
							boolean tempInvTaxDolu = tempInvWoAcc.getTaxNo() != null && !tempInvWoAcc.getTaxNo().equals("");
							String invTaxDept = (investor.getTaxDept() != null) ? investor.getTaxDept() : "";
							String tempInvTaxDept = (tempInvWoAcc.getTaxDept() != null) ? tempInvWoAcc.getTaxDept() : "";
							if (invTaxDolu && tempInvTaxDolu && investor.getTaxNo().equals(tempInvWoAcc.getTaxNo())
									&& invTaxDept.equals(tempInvTaxDept)) {
								fullMatchingInvestor(tempInvWoAcc, investor, spin, msgOID, msgSeqNo);
								continue;
							}
							else if (!invTaxDolu && !tempInvTaxDolu && invTaxDept.equals(tempInvTaxDept)) {
								fullMatchingInvestor(tempInvWoAcc, investor, spin, msgOID, msgSeqNo);
								continue;
							}
							else {
								partialMatchingInvestor(tempInvWoAcc, investor.getRegistryNo());
								tempInvWoAcc.setMernisStatReason(
										"TH148 - Kısmi Uyuşma,Vergi No,Daire (" + investor.getRegistryNo() + "-" + investor.getTitle() + ")");
								session.update(tempInvWoAcc);
								continue;
							}
						}
					}
				}
				noMatchingInvestor(tempInvWoAcc, spin, msgOID);
			}
			AccountUtil.makeNotification(_0000_errorCode, (spin.existsKey("SEQ_NO") ? spin.getAsString("SEQ_NO") : "1"),
					spin.getAsString("MESSAGE_OID"), AccountConstants.PURPOSE_MATCHING_CONFIRM, spin.getAsString("SENDER_REFERENCE"),
					spin.getAsString("SENDER_MEMBER"), spin, false);
			session.flush();
			return new SP();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * TH149.6.c.v işlemleri
	 * 
	 * @param session Kullanılacak veratabanı bağlantısı
	 * @param tempInvWoAcc Onaylanacak Listesindeki Yatırımcı
	 * @param investor bulunan kayıtlı yatırımcı
	 * @param tempAccsInMbr Onaylanacak hesap
	 * @param mbrId onaylanacak hesabın açıldığı üye
	 * @param accno onaylanacak hesap no
	 * @throws KSPException
	 */
	static void fullMatchingInvestor(
			TempInvWithoutAccount tempInvWoAcc,
			Investor investor,
			SP spIn, String msgOID, BigDecimal msgSeqNo) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			tempInvWoAcc.setInvStat(MERNIS_KABUL);
			tempInvWoAcc.setMaliyeStat(MALIYE_KABUL);
			tempInvWoAcc.setOpStat(AccountConstants.OP_STAT_OK);
			session.update(tempInvWoAcc);
			session.flush();

			if (tempInvWoAcc.getForeignFlg().equals(UYRUK_YERLI))
				AccountUtil.clearTempInvWithoutAccounts(tempInvWoAcc, msgOID);
			else
				MkkLogger.log(MkkLevel.INFO, "[ " + tempInvWoAcc.getObjid() + " ] yerli olmadigi icin islem yapilmadi.");

			Iterator iterTempAdd = tempInvWoAcc.getAddress().iterator();
			while (iterTempAdd.hasNext()) {
				TempAddress tempAddress = (TempAddress) iterTempAdd.next();
				tempAddress.setApproveMsgIdOid(msgOID);
				tempAddress.setApproveMsgSeqNo(msgSeqNo);
				session.update(tempAddress);
				session.flush();
				AddressUtil.createAddress(tempInvWoAcc.getMember().getMbrId(), investor, tempAddress);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * TH149.6.c.vi işlemleri
	 * 
	 * @param session Kullanılacak veratabanı bağlantısı
	 * @param tempInvWoAcc Onaylanacak Listesindeki Yatırımcı
	 * @param investor bulunan kayıtlı yatırımcı
	 * @throws KSPException
	 */
	private static void partialMatchingInvestor(TempInvWithoutAccount tempInvWoAcc, int registryNo) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			tempInvWoAcc.setInvStat(MERNIS_RED);
			tempInvWoAcc.setMaliyeStat(MALIYE_RED);
			// Bilgi amacli Mernis Stat Reason a bilgi yazilir
			tempInvWoAcc.setMernisStatReason("TH148 - Kısmi uyuşma (" + registryNo + ")");
			tempInvWoAcc.setOpStat(AccountConstants.OP_STAT_DZ);
			session.update(tempInvWoAcc);
			session.flush();
			AccountUtil.makeStateChangeNotification(tempInvWoAcc);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * TH149.6.c.vii işlemleri
	 * 
	 * @param session Kullanılacak veratabanı bağlantısı
	 * @param tempInvWoAcc Onaylanacak Listesindeki Yatırımcı
	 * @param investor bulunan kayıtlı yatırımcı
	 * @throws KSPException
	 */
	private static void noMatchingInvestor(TempInvWithoutAccount tempInvWoAcc, SP spIn, String msgOID) throws KSPException {
		try {
			// TH149.6.c.vii.1
			Session session = HibernateUtil.getSession();
			if (tempInvWoAcc.getTaxNo() != null && !tempInvWoAcc.getTaxNo().equals("")) {
				Query<?> query = session.createQuery("select inv from Investor inv where inv.taxNo =:taxNo");
				query.setParameter("taxNo", tempInvWoAcc.getTaxNo());
				query.setMaxResults(1);
				List list = query.list();
				if (list.size() > 0) {
					throw new KSPException(Y085_errorCode, "Kimlik için vergi no girildiyse, ");
				}
			}
			boolean maliyeSorulacak = true;
			if ((tempInvWoAcc.getForeignFlg().equals(UYRUK_YERLI) && tempInvWoAcc.getGercekTuzel().equals(KIMLIK_GERCEK)) ||
					(tempInvWoAcc.getForeignFlg().equals(UYRUK_YABANCI) && tempInvWoAcc.getGercekTuzel().equals(KIMLIK_GERCEK)
							&& null != tempInvWoAcc.getMernis())) {
				maliyeSorulacak = false;
				tempInvWoAcc.setMaliyeStat(MALIYE_KABUL);
				tempInvWoAcc.setInvStat(MERNIS_SORULACAK);
				session.update(tempInvWoAcc);
			}
			else {
				// yerli gerçek değilse mernis durumu kabul yapılır
				tempInvWoAcc.setInvStat(MERNIS_KABUL);
				session.update(tempInvWoAcc);
			}

			if (StringUtils.isNotEmpty(tempInvWoAcc.getTaxNo())) {
				if (maliyeSorulacak) {
					tempInvWoAcc.setMaliyeStat(MALIYE_SORULACAK);
					session.update(tempInvWoAcc);
					TH150.processEachMaliyeWithOutAccount(tempInvWoAcc, spIn.getAsString("MESSAGE_OID"), spIn.getAsString("SENDER_MEMBER"));
				}
			}
			else {
				// vergi kimlik no ve temsilci vergi no girilmediyse
				tempInvWoAcc.setMaliyeStat(MALIYE_KABUL);
				session.update(tempInvWoAcc);
				session.flush();

				if (tempInvWoAcc.getInvStat().equals(MERNIS_KABUL)
						&& tempInvWoAcc.getMaliyeStat().equals(MALIYE_KABUL)) {
					try {
						TH154.createInvestor(tempInvWoAcc);
					}
					catch (KSPException e) {
						tempInvWoAcc.setInvStat(MERNIS_RED);
						tempInvWoAcc.setMaliyeStat(MALIYE_RED);
						// Bilgi amacli Mernis Stat Reason a bilgi yazilir
						tempInvWoAcc.setMernisStatReason(getExceptionAsString(e));
						tempInvWoAcc.setOpStat(AccountConstants.OP_STAT_DZ);
						session.update(tempInvWoAcc);
						AccountUtil.makeStateChangeNotification(tempInvWoAcc);
						session.flush();
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * Hatanin ekranda daha acik bir sekilde yazilabilmesi icin yardimci fonksiyon
	 * 
	 * @param e Alinan KSPException
	 * @return String Hatanin kodu ve aciklamasi
	 */
	public static String getExceptionAsString(KSPException e) {
		StringBuilder errorBuffer = new StringBuilder(e.getCode());
		errorBuffer.append(MERNIS_STAT_REASON_DELIMITER);
		errorBuffer.append(StringUtils.isEmpty(e.getMessage()) ? MERNIS_STAT_REASON_DEFAULT_DESC : e.getSimpleMessage());
		if (errorBuffer.length() > MERNIS_STAT_RESON_LENGTH)
			return errorBuffer.substring(0, MERNIS_STAT_RESON_LENGTH);
		else
			return errorBuffer.substring(0, errorBuffer.length());
	}

	/**
	 * Hesapsız kimlik iptal işlemlerini yapar. ACCOUNT_CANCEL_INVESTOR
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CANCEL_INVESTOR)
	public SP processCancel(SP spBag) throws Exception {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String tempInvWoAccOid = spBag.getAsString("TEMP_INV_WO_ACC_OID");
			TempInvWithoutAccount tempInvWoAcc = AccountUtil.getTempInvWoAccByOid(tempInvWoAccOid);
			if (AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spBag.getAsString("SENDER"), tempInvWoAcc.getMember().getMbrId(),
					KSPConstants.HESAP, AccountConstants.PURPOSE_TH148_CANCEL_INV_WO_ACC).isEmpty())
				throw new KSPException(MY04_errorCode, "Kullanıcının yetkisi yok. ");
			Iterator iterAdd = tempInvWoAcc.getAddress().iterator();
			while (iterAdd.hasNext()) {
				TempAddress tempAddress = (TempAddress) iterAdd.next();
				tempAddress.setRecordStatus(STATUS_DELETED);
				session.update(tempAddress);
			}
			tempInvWoAcc.setOpStat(AccountConstants.OP_STAT_IP);
			session.update(tempInvWoAcc);
			AccountUtil.makeNotification(_0000_errorCode, "0", spBag.getAsString("MESSAGE_OID"), AccountConstants.PURPOSE_MATCHING_CANCEL,
					spBag.getAsString("SENDER_REFERENCE"), spBag.getAsString("SENDER_MEMBER"), spBag, false);

			session.flush();
			return new SP();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return null;
	}

	/**
	 * dogum yili karsilastiran metod.
	 * 
	 * @param invBirthDate
	 * @param tempInvBirthDate
	 * @return
	 */
	public static boolean checkBirthDate(String invBirthDate, String tempInvBirthDate) {
		try {
			if (!invBirthDate.equals("") && !tempInvBirthDate.equals("")) {
				String invBirthYear = invBirthDate.substring(0, 4);
				String tempInvBirthYear = tempInvBirthDate.substring(0, 4);
				if (invBirthYear.equals(tempInvBirthYear))
					return true;
				else
					return false;
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);

			return false;
		}
		return false;
	}

	private static void updateInvestorByMernis(TempInvWithoutAccount tempInvWoAcc, Investor investor, SP spin)
			throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String domReal = tempInvWoAcc.getForeignFlg();
			String real = tempInvWoAcc.getGercekTuzel();
			String msgOID = spin.existsKey("MESSAGE_OID") ? spin.getAsString("MESSAGE_OID") : "";
			String sendRef = spin.existsKey("SENDER_REFERENCE") ? spin.getAsString("SENDER_REFERENCE") : "";
			String sendMember = spin.existsKey("SENDER_MEMBER") ? spin.getAsString("SENDER_MEMBER") : "";
			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spin.getAsString("SENDER"));
			SP spOut = ServiceExecuter.execute(spService);
			String mernisMbrId = sendMember;
			if(StringUtils.isBlank(mernisMbrId) || mernisMbrId.equals(KSPConstants.MKK_CODE)) {
				mernisMbrId = ((Member)CacheHelper.getCacheByOid(spOut.getAsString("MBR_ID_OID"), Member.class)).getMbrId();
			}
			String appMbrUserOid = spOut.getAsString("USER_OID"); 
			Person person = MernisUtil.getMernisPerson(tempInvWoAcc.getMernis(),MKKDateTimeUtil.formatAsMKKDate(tempInvWoAcc.getBirthDate()), mernisMbrId, msgOID);

			if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) {
				if (person.getFirstName().equalsIgnoreCase(tempInvWoAcc.getFirstName()) &&
						person.getLastName().equalsIgnoreCase(tempInvWoAcc.getLastName()) &&
						person.getBirthDate().equalsIgnoreCase(tempInvWoAcc.getBirthDate().toString())) {
					tempInvWoAcc.setMernisStatReason("Sicil bilgileri güncellenmiştir tekrar iletiniz");

					if (person != null) {
						InvLogOperation logOp = AccountUtil.getInvLogOperation(AccountConstants.INV_LOG_OP_TH148);
						if (AccountUtil.isValueChanged(investor.getFirstName(), person.getFirstName())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_FIRST_NAME);
							AccountUtil.createInvLog(msgOID, appMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getFirstName(),
									person.getFirstName(), logOp);
							investor.setFirstName(person.getFirstName());
						}
						if (AccountUtil.isValueChanged(investor.getLastName(), person.getLastName())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_LAST_NAME);
							AccountUtil.createInvLog(msgOID, appMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getLastName(),
									person.getLastName(), logOp);
							investor.setLastName(person.getLastName());
						}
						if (AccountUtil.isValueChanged(investor.getBirthDate(), person.getBirthDate())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_BIRTH_DATE);
							AccountUtil.createInvLog(msgOID, appMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getBirthDate(),
									person.getBirthDate(), logOp);
							investor.setBirthDate(person.getBirthDate());
						}
						if (AccountUtil.isValueChanged(investor.getBirthPlace(), person.getBirthPlace())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_BIRTH_PLACE);
							AccountUtil.createInvLog(msgOID, appMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo,
									investor.getBirthPlace(), person.getBirthPlace(), logOp);
							investor.setBirthPlace(person.getBirthPlace());
						}
						if (AccountUtil.isValueChanged(investor.getBloodType(), person.getBloodType())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_BLOOD_TYPE);
							AccountUtil.createInvLog(msgOID, appMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getBloodType(),
									person.getBloodType(), logOp);
							investor.setBloodType(person.getBloodType());
						}
						if (AccountUtil.isValueChanged(investor.getFamilyRowNo(), person.getFamilyRowNo())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_FAMILY_ROW_NO);
							AccountUtil.createInvLog(msgOID, appMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo,
									investor.getFamilyRowNo(), person.getFamilyRowNo(), logOp);
							investor.setFamilyRowNo(person.getFamilyRowNo());
						}
						if (AccountUtil.isValueChanged(investor.getFatherName(), person.getFatherName())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_FATHER_NAME);
							AccountUtil.createInvLog(msgOID, appMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo,
									investor.getFatherName(), person.getFatherName(), logOp);
							investor.setFatherName(person.getFatherName());
						}
						if (AccountUtil.isValueChanged(investor.getGender(), person.getGender())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_GENDER);
							AccountUtil.createInvLog(msgOID, appMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getGender(),
									person.getGender(), logOp);
							investor.setGender(person.getGender());
						}
						if (AccountUtil.isValueChanged(investor.getMaritalStat(), person.getMaritalStat())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MARITAL_STATUS);
							AccountUtil.createInvLog(msgOID, appMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo,
									investor.getMaritalStat(), person.getMaritalStat(), logOp);
							investor.setMaritalStat(person.getMaritalStat());
						}
						if (AccountUtil.isValueChanged(investor.getMotherName(), person.getMotherName())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MOTHER_NAME);
							AccountUtil.createInvLog(msgOID, appMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo,
									investor.getMotherName(), person.getMotherName(), logOp);
							investor.setMotherName(person.getMotherName());
						}
						if (investor.getNufKayitIl() != person.getNufKayitIl()) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_NUFUS_KAYIT_IL);
							AccountUtil.createInvLog(msgOID, appMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo,
									Integer.toString((investor.getNufKayitIl())), Integer.toString((person.getNufKayitIl())), logOp);
							investor.setNufKayitIl(person.getNufKayitIl());
						}
						if (AccountUtil.isValueChanged(investor.getNufKayitIlce(), person.getNufKayitIlce())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_NUFUS_KAYIT_ILCE);
							AccountUtil.createInvLog(msgOID, appMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo,
									investor.getNufKayitIlce(), person.getNufKayitIlce(), logOp);
							investor.setNufKayitIlce(person.getNufKayitIlce());
						}
						if (AccountUtil.isValueChanged(investor.getNufKayitMahKoy(), person.getNufKayitMahKoy())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_NUFUS_KAYIT_MAH_KOY);
							AccountUtil.createInvLog(msgOID, appMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo,
									investor.getNufKayitMahKoy(), person.getNufKayitMahKoy(), logOp);
							investor.setNufKayitMahKoy(person.getNufKayitMahKoy());
						}
						if (AccountUtil.isValueChanged(investor.getReligion(), person.getReligion())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_RELIGION);
							AccountUtil.createInvLog(msgOID, appMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getReligion(),
									person.getReligion(), logOp);
							investor.setReligion(person.getReligion());
						}
						if (AccountUtil.isValueChanged(investor.getRowNo(), person.getRowNo())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_ROW_NO);
							AccountUtil.createInvLog(msgOID, appMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getRowNo(),
									person.getRowNo(), logOp);
							investor.setRowNo(person.getRowNo());
						}
						if (AccountUtil.isValueChanged(investor.getVolumeNo(), person.getVolumeNo())) {
							InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_VOLUME_NO);
							AccountUtil.createInvLog(msgOID, appMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getVolumeNo(),
									person.getVolumeNo(), logOp);
							investor.setVolumeNo(person.getVolumeNo());
						}
						session.update(investor);
						session.flush();
					}
					TH40.vobInvestorUpdateNotification(investor, AccountConstants.VOB_INVESTOR_UPDATE, msgOID, sendRef, sendMember);
				}
				else
					tempInvWoAcc.setMernisStatReason("Mernis KPS2");
				session.update(tempInvWoAcc);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}