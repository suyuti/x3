package tr.com.mkk.ksp.account;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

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
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.account.orm.Address;
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.account.orm.InvLogFieldMapping;
import tr.com.mkk.ksp.account.orm.InvLogOperation;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.TempAccsInMbr;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.account.orm.TempInvestor;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.InvLogFieldMappingModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.NCMCode;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Hesap ile kimlik eşleştirme işleminin onayı veya iptali gerçekleştirilir.
 * 
 * @author fseyhan
 */
@Component(name = MksComponent.Account)
public class TH16 implements KSPConstants, ErrorConstants {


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
	 * Hesap-kimlik eşleştirme bilgilerini onaylar. Onay hatasız gerçekleşirse kimlik ve eşleşme bilgileri sisteme kaydedilir. Aksi durumda eşleştirme bilgisinin durumu giriş veya düzeltileceğe
	 * çevrilir.
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_MATCHING_CONFIRM, validatorMethod = "matchingConfirmValidator")
	public static SP processOrder_MATCHING_CONFIRM(SP spin) throws KSPException {
		Session session = null;
		String msgOID = "";
		SP vobReg = new SP();
		String statReason = "";
		try {
			session = HibernateUtil.getSession();
			msgOID = spin.existsKey("MESSAGE_OID") ? spin.getAsString("MESSAGE_OID") : "";
			String mbrId = spin.get("MEMBER_ID").toString();
			String accNo = spin.get("ACC_NO").toString();
			vobReg.put("SEQ_NO", spin.existsKey("SEQ_NO") ? spin.getAsString("SEQ_NO") : "1");
			vobReg.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"));
			vobReg.put("SENDER_REFERENCE", spin.getAsString("SENDER_REFERENCE"));
			vobReg.put("SENDER_MEMBER", spin.getAsString("SENDER_MEMBER"));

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
			TempAccsInMbr tempAccsInMbr = AccountUtil.getTempAccInMbr(mbrId, accNo, "");
			if (account.getJointAcc().equals(TEKIL_HESAP) && tempAccsInMbr != null) {
				if (!(tempAccsInMbr.getOpStat().equals(ESLESME_GIRIS)
						|| tempAccsInMbr.getOpStat().equals(ESLESME_GUNCELLE))) {
					throw new KSPException(TM98_errorCode,
							"Hesap Tekil ise; EŞLEŞME BEKLEYEN HESAP listesinde Üye kodu + Hesap no’ya ait durumu GR veya DG olan bir kayıt olmalıdır.");
				}
			}
			List list = AccountUtil.getTempInvestors(tempAccsInMbr);
			/*
			 * ornegin 3 yatirimci varsa 2. si geldiginde sicil alma islemi basliyor ve 3. yatirimci icin "TM91 ACCS_IN_MBRS de eslesmemis bir kayit olmamalidir" hatasi veriyordu. Bunu engellemek icin
			 * asagidaki kontrol eklendi. Eger yatirimci sayisi sisteme aktarilan tempinvestor sayisi ile ayni oldugu an isleme devam edebilir.
			 */
			if (list.size() < spin.getSize("TABLE"))
				return new SP();
			// TH16. 6. b. ii.
			if (account.getJointAcc().equals(MUSTEREK_HESAP)) {
				if (list.size() <= 1) {
					throw new KSPException(TM99_errorCode, "Müşterek hesaplar için birden fazla kimlik olmalı.");
				}
				boolean allGIRIS = true;
				for (int i = 0; i < list.size(); i++) {
					TempInvestor tempInvestor = (TempInvestor) list.get(i);
					if (!tempInvestor.getMaliyeStat().equals(ESLESME_GIRIS)) {
						allGIRIS = false;
					}
				}
				if (allGIRIS) {
					if (!(tempAccsInMbr.getOpStat().equals(ESLESME_GIRIS)
							|| tempAccsInMbr.getOpStat().equals(ESLESME_GUNCELLE))) {
						throw new KSPException(TM98_errorCode,
								"Hesap Tekil ise; EŞLEŞME BEKLEYEN HESAP listesinde Üye kodu + Hesap no’ya ait durumu GR veya DG olan bir kayıt olmalıdır.");
					}
				}
				if (account.getAccPartnershipType().equals(ORTAKLIK_TIPI_ORANSAL)) {
					BigDecimal payToplami = new BigDecimal(0);
					for (int i = 0; i < list.size(); i++) {
						TempInvestor tempInvestor = (TempInvestor) list.get(i);
						payToplami = payToplami.add(tempInvestor.getPartnerPct());
					}
					if (payToplami.compareTo(new BigDecimal(100)) != 0) {
						throw new KSPException(TM99_errorCode, "Oransal müşterek hesaplar için oranlar toplamı 100 olmalıdır.");
					}
				}
			}
			// TH16.6.a.
			tempAccsInMbr.setOpStat(ESLESME_ONAY);
			session.update(tempAccsInMbr);

			if (KIMLIKSIZ.equals(account.getAccBannedStat())) {
				AccsInMbr aim = account.getAccsInMbrs();
				AccountUtil.createAccBanStatUpdateLog(msgOID, aim, account.getAccBannedStat(), NORMAL_ISLEM_YAPABILIR,
						AccountConstants.ACC_LOG_OP_TH16);

				String newAccDormantStat = AccountUtil.updateAccDormantStatWOAccountIdentities(account);
				AccountUtil.createAccDormantStatUpdateLog(msgOID, aim, account.getAccDormantStat(), newAccDormantStat,
						AccountConstants.ACC_LOG_OP_TH27);

				account.setAccDormantStat(newAccDormantStat);
				account.setAccBannedStat(NORMAL_ISLEM_YAPABILIR);
				session.update(account);
			}

			// TH16.6.b.
			session.flush();

			TempInvestor tempInvestor = null;
			BigDecimal msgSeqNo;
			for (int i = 0; i < list.size(); i++) {
				msgSeqNo = new BigDecimal(Integer.toString(i));
				tempInvestor = (TempInvestor) list.get(i);
				// synchronize tempAccsInMbrs of the tempInvestor for the first
				// time
				if (0 == i) {
					tempInvestor.getAccMbr().setOpStat(ESLESME_ONAY);
					session.update(tempInvestor);
					session.flush();
				}

				// TH16.6.c.iii
				if (tempInvestor.getRegistryNo() > 0) {
					Query<Investor> query = session.createQuery("select inv from Investor inv where inv.registryNo =:registryNo");
					query.setParameter("registryNo", tempInvestor.getRegistryNo());
					List<Investor> investorList = query.list();
					if (investorList.size() > 0) {
						Investor investor = investorList.get(0);

						if (investor.getGercekTuzel().equals(KIMLIK_GERCEK)) {
							if (investor.getFirstName().equals(tempInvestor.getFirstName())
									&& investor.getLastName().equals(tempInvestor.getLastName())) {
								fullMatchingInvestor(tempInvestor, investor, spin, msgOID, msgSeqNo);
								continue;
							}
							else {
								if (!investor.getFirstName().equals(tempInvestor.getFirstName())) {
									statReason = "TH16 - Kısmi Uyuşma,Ad  (" + investor.getRegistryNo() + "-" + investor.getFirstName() + " " + investor.getLastName() + ")";
								}
								else {
									statReason = "TH16 - Kısmi Uyuşma,Soyad (" + investor.getRegistryNo() + "-" + investor.getFirstName() + " " + investor.getLastName() + ")";
								}
								
								/*
								 * TODO burada da mernis ten asenkron sorgu yapılıp sicil güncellenebilir
								 */
								partialMatchingInvestor(tempInvestor, investor.getRegistryNo(), statReason);
								continue;
							}
						}
						else { // Tüzel
							if (investor.getTitle().equals(tempInvestor.getTitle())) {
								fullMatchingInvestor(tempInvestor, investor, spin, msgOID, msgSeqNo);
								continue;
							}
							else {
								statReason = "TH16 - Kısmi Uyuşma,Ünvan (" + investor.getRegistryNo() + "-" + investor.getTitle() + ")";
								partialMatchingInvestor(tempInvestor, investor.getRegistryNo(), statReason);
								continue;
							}
						}
					}
				}

				// TH16.6.c.iv
				if ((tempInvestor.getGercekTuzel().equals(KIMLIK_GERCEK)
						&& tempInvestor.getForeignFlg().equals(UYRUK_YERLI)) ||
						(tempInvestor.getGercekTuzel().equals(KIMLIK_GERCEK)
								&& tempInvestor.getForeignFlg().equals(UYRUK_YABANCI)
								&& tempInvestor.getMernis() != null && StringUtils.isNotBlank(tempInvestor.getMernis().toString()))) {
					// TH16.6.c.iv.1
					Query<?> query = session.createQuery("select inv from Investor inv where inv.mernis =:mernis");
					query.setParameter("mernis", tempInvestor.getMernis());
					List investorList = query.list();
					if (investorList.size() > 0) {
						Investor investor = (Investor) investorList.get(0);
						if (investor.getFirstName().equals(tempInvestor.getFirstName())
								&& investor.getLastName().equals(tempInvestor.getLastName())
								&& checkBirthDate(investor.getBirthDate(), tempInvestor.getBirthDate())
								&& investor.getForeignFlg().equals(tempInvestor.getForeignFlg())
								&& investor.getGercekTuzel().equals(tempInvestor.getGercekTuzel()))

						{
							fullMatchingInvestor(tempInvestor, investor, spin, msgOID, msgSeqNo);
							continue;

						}
						else {
							if (tempInvestor.getGercekTuzel().equals(KIMLIK_GERCEK) && tempInvestor.getForeignFlg().equals(UYRUK_YERLI)) {
								spin.setServiceName(MksServiceEnum.UPDATE_INVESTOR_BY_MERNIS_ONLINE);
								spin.put("FOREIGN_FLAG", tempInvestor.getForeignFlg());
								spin.put("GERCEK_TUZEL", tempInvestor.getGercekTuzel());
								spin.put("MERNIS", tempInvestor.getMernis());
								spin.put("INV_OID", investor.getObjid());
								if(spin.existsKey("IS_ONLINE")) {
								
									int tcknQueryCount = MernisUtil.getMernisLogQueryCount(tempInvestor.getMernis(), "1", mbrId);
										int totalMernisQueryNumber = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("MERNIS_TOTAL_QUERY_NUMBER", "10").getKeyValue());
									if (tcknQueryCount >= totalMernisQueryNumber)
										throw new KSPException(ErrorConstants.TH010_errorCode, "Bu TCKN için günlük sorgulanabilen değer sayısı aşılmıştır. ");

									ServiceExecuter.executeOIInQueue(spin, JMSConstants.WEBLOGIC_JMS_OI_EXECUTION_QUEUE);

								}else{
									ServiceExecuter.executeInQueue(spin, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);
								}
								if (!investor.getFirstName().equals(tempInvestor.getFirstName())) {
									statReason = "TH16 - Kısmi Uyuşma,Ad (" + investor.getRegistryNo() + "-" + investor.getFirstName() + " "
											+ investor.getLastName() + ")";
								}
								else if (!investor.getLastName().equals(tempInvestor.getLastName())) {
									statReason = "TH16 - Kısmi Uyuşma,Soyad (" + investor.getRegistryNo() + "-" + investor.getFirstName() + " "
											+ investor.getLastName() + ")";
								}
								else if (!checkBirthDate(investor.getBirthDate(), tempInvestor.getBirthDate())) {
									statReason = "TH16 - Kısmi Uyuşma,Doğum Tarihi (" + investor.getRegistryNo() + "-" + investor.getFirstName() + " "
											+ investor.getLastName() + ")";
								}
							}
							else {
								if (!investor.getFirstName().equals(tempInvestor.getFirstName())) {
									statReason = "TH16 - Kısmi Uyuşma,Ad (" + investor.getRegistryNo() + "-" + investor.getFirstName() + " "
											+ investor.getLastName() + ")";
								}
								else if (!investor.getLastName().equals(tempInvestor.getLastName())) {
									statReason = "TH16 - Kısmi Uyuşma,Soyad (" + investor.getRegistryNo() + "-" + investor.getFirstName() + " "
											+ investor.getLastName() + ")";
								}
								else if (!checkBirthDate(investor.getBirthDate(), tempInvestor.getBirthDate())) {
									statReason = "TH16 - Kısmi Uyuşma,Doğum Tarihi (" + investor.getRegistryNo() + "-" + investor.getFirstName() + " "
											+ investor.getLastName() + ")";
								}
								else if (!investor.getForeignFlg().equals(tempInvestor.getForeignFlg())) {
									statReason = "TH16 - Kısmi Uyuşma,Uyruk (" + investor.getRegistryNo() + "-" + investor.getFirstName() + " "
											+ investor.getLastName() + ")";
								}
								else if (!investor.getGercekTuzel().equals(tempInvestor.getGercekTuzel())) {
									statReason = "TH16 - Kısmi Uyuşma,Kimlik Tipi(" + investor.getRegistryNo() + "-" + investor.getFirstName() + " "
											+ investor.getLastName() + ")";
								}
							}
							partialMatchingInvestor(tempInvestor, investor.getRegistryNo(), statReason);
							continue;
						}
					}
				}
				else if (tempInvestor.getGercekTuzel().equals(KIMLIK_GERCEK)
						&& tempInvestor.getForeignFlg().equals(UYRUK_YABANCI)
						&& (tempInvestor.getMernis() == null || StringUtils.isBlank(tempInvestor.getMernis().toString()))) {
					// TH16.6.c.iv.2
					Query<?> query = session.createQuery("select inv from Investor inv where inv.firstName =:firstName " +
							"and inv.lastName =:lastName and inv.birthDate= TO_DATE(:birthDate,'YYYYMMDD') and inv.birthPlace =:birthPlace " +
							"and inv.fatherName =:fatherName and inv.motherName =:motherName and inv.country.objid =:country ");
					query.setParameter("firstName", tempInvestor.getFirstName());
					query.setParameter("lastName", tempInvestor.getLastName());
					query.setParameter("birthDate", tempInvestor.getBirthDate());
					query.setParameter("birthPlace", tempInvestor.getBirthPlace());
					query.setParameter("fatherName", tempInvestor.getFatherName());
					query.setParameter("motherName", tempInvestor.getMotherName());
					query.setParameter("country", tempInvestor.getCountry().getObjid());
					List investorList = query.list();
					if (investorList.size() > 0) {
						Investor investor = (Investor) investorList.get(0);

						if ((StringUtils.isEmpty(investor.getTaxNo())
								&& StringUtils.isEmpty(tempInvestor.getTaxNo()))
								|| (StringUtils.isNotEmpty(investor.getTaxNo())
										&& StringUtils.isNotEmpty(tempInvestor.getTaxNo())
										&& investor.getTaxNo().equals(tempInvestor.getTaxNo()))) {
							fullMatchingInvestor(tempInvestor, investor, spin, msgOID, msgSeqNo);
							continue;
						}
						else {
							statReason = "TH16 - Kısmi Uyuşma, Vergi No (" + investor.getRegistryNo() + "-" + investor.getFirstName() + " "
									+ investor.getLastName() + ")";
							partialMatchingInvestor(tempInvestor, investor.getRegistryNo(), statReason);
							continue;
						}
					}
				}
				else {
					Query<?> query = session.createQuery("select inv from Investor inv where inv.title =:title ");
					query.setParameter("title", tempInvestor.getTitle());
					List investorList = query.list();
					if (investorList.size() > 0) {
						Investor investor = (Investor) investorList.get(0);

						if ((investor.getForeignFlg().equals(UYRUK_YERLI) && investor.getGercekTuzel().equals(KIMLIK_TUZEL))
								|| (investor.getForeignFlg().equals(UYRUK_YERLI) && investor.getGercekTuzel().equals(KIMLIK_YATORTK))) {
							// TH16.6.c.4.3.a
							if (investor.getTaxNo() != null && investor.getTaxNo().equals(tempInvestor.getTaxNo())
							        && investor.getTaxDept() != null && investor.getTaxDept().equals(tempInvestor.getTaxDept())) {
								fullMatchingInvestor(tempInvestor, investor, spin, msgOID, msgSeqNo);
								continue;
							}
							else {

								if (!(investor.getTaxNo() != null && investor.getTaxNo().equals(tempInvestor.getTaxNo()))) {
									if (investor.getTaxNo() == null || investor.getTaxNo().equals(""))
										statReason = "Kısmi Uyuşma, Sicil numarasında vergi no yoktur (" + investor.getRegistryNo() + ")";
									else
										statReason = "TH16 - Kısmi Uyuşma, Vergi No (" + investor.getRegistryNo() + "-" + investor.getTitle() + ")";
								}
								else if (!(investor.getTaxDept() != null && investor.getTaxDept().equals(tempInvestor.getTaxDept()))) {
									if (investor.getTaxDept() == null || investor.getTaxDept().equals(""))
										statReason = "Kısmi Uyuşma,Sicil numarasında vergi daire yoktur (" + investor.getRegistryNo() + "-"
												+ investor.getTitle() + ")";
									else
										statReason = "TH16 - Kısmi Uyuşma, Vergi Daire (" + investor.getRegistryNo() + "-" + investor.getTitle()
												+ ")";
								}

								partialMatchingInvestor(tempInvestor, investor.getRegistryNo(), statReason);

								continue;
							}
						}
						else if ((investor.getForeignFlg().equals(UYRUK_YABANCI) && investor.getGercekTuzel().equals(KIMLIK_TUZEL))
								|| (investor.getForeignFlg().equals(UYRUK_YABANCI) && investor.getGercekTuzel().equals(KIMLIK_FON))) {
							// TH16.6.c.4.3.b

							if (investor.getTaxNo() != null && !investor.getTaxNo().equals("")) {
								// TH16.6.c.4.3.b.1
								if (investor.getTaxNo().equals(tempInvestor.getTaxNo())
										&& investor.getTaxDept() != null
										&& investor.getTaxDept().equals(tempInvestor.getTaxDept())) {
									fullMatchingInvestor(tempInvestor, investor, spin, msgOID, msgSeqNo);
									continue;
								}
								else {
									if (!investor.getTaxNo().equals(tempInvestor.getTaxNo())) {
										statReason = "TH16 - Kısmi Uyuşma,Vergi No (" + investor.getRegistryNo() + "-" + investor.getTitle() + ")";
									}
									else {
										statReason = "TH16 - Kısmi Uyuşma,Vergi Daire (" + investor.getRegistryNo() + "-" + investor.getTitle() + ")";
									}
									partialMatchingInvestor(tempInvestor, investor.getRegistryNo(), statReason);
									continue;
								}
							}
							else {
								// TH16.6.c.4.3.b.3
								if (tempInvestor.getTaxNo() != null && !tempInvestor.getTaxNo().equals("")) {
									// TH16.6.c.4.3.b.3.a
									statReason = "Sicilde Vergi No yoktur (" + investor.getRegistryNo() + "-" + investor.getTitle() + ")";
									partialMatchingInvestor(tempInvestor, investor.getRegistryNo(), statReason);
									continue;
								}
								else {
									// TH16.6.c.4.3.b.3.c
									fullMatchingInvestor(tempInvestor, investor, spin, msgOID, msgSeqNo);
									continue;
								}
							}
						}
						else if (investor.getForeignFlg().equals(UYRUK_YERLI) && investor.getGercekTuzel().equals(KIMLIK_FON)) {
							// TH16.6.c.4.3.c

							if (investor.getTaxNo() == null || investor.getTaxNo().equals("")) {
								statReason = "Yatırımcıya ait sicil numarasında vergi no yoktur (" + investor.getRegistryNo() + "-"
										+ investor.getTitle() + ")";
								partialMatchingInvestor(tempInvestor, investor.getRegistryNo(), statReason);
								continue;
							}
							else if (investor.getTaxDept() == null || investor.getTaxDept().equals("")) {
								statReason = "Yatırımcıya ait sicil noda vergi dairesi yoktur (" + investor.getRegistryNo() + "-"
										+ investor.getTitle() + ")";
								partialMatchingInvestor(tempInvestor, investor.getRegistryNo(), statReason);
								continue;
							}
							else if (investor.getTaxNo().equals(tempInvestor.getTaxNo())
									&& investor.getTaxDept().equals(tempInvestor.getTaxDept())) {
								fullMatchingInvestor(tempInvestor, investor, spin, msgOID, msgSeqNo);
								continue;
							}
							else {
								if (!(investor.getTaxNo().equals(tempInvestor.getTaxNo()))) {
									statReason = "TH16 - Kısmi Uyuşma,Vergi No (" + investor.getRegistryNo() + "-" + investor.getTitle() + ")";
								}
								else {
									statReason = "TH16 - Kısmi Uyuşma,Vergi Daire (" + investor.getRegistryNo() + "-" + investor.getTitle() + ")";
								}
								partialMatchingInvestor(tempInvestor, investor.getRegistryNo(), statReason);
								continue;
							}
						}
						else if (investor.getGercekTuzel().equals(KIMLIK_DIGER)) {
							boolean invTaxDolu = investor.getTaxNo() != null && !investor.getTaxNo().equals("");
							boolean tempInvTaxDolu = tempInvestor.getTaxNo() != null && !tempInvestor.getTaxNo().equals("");
							String invTaxDept = (investor.getTaxDept() != null) ? investor.getTaxDept() : "";
							String tempInvTaxDept = (tempInvestor.getTaxDept() != null) ? tempInvestor.getTaxDept() : "";
							if (invTaxDolu && tempInvTaxDolu && investor.getTaxNo().equals(tempInvestor.getTaxNo())
									&& invTaxDept.equals(tempInvTaxDept)) {
								fullMatchingInvestor(tempInvestor, investor, spin, msgOID, msgSeqNo);
								continue;
							}
							else if (!invTaxDolu && !tempInvTaxDolu && invTaxDept.equals(tempInvTaxDept)) {
								fullMatchingInvestor(tempInvestor, investor, spin, msgOID, msgSeqNo);
								continue;
							}
							else {
								statReason = "TH16 - Kısmi Uyuşma,Vergi No,Daire (" + investor.getRegistryNo() + "-" + investor.getTitle() + ")";
								partialMatchingInvestor(tempInvestor, investor.getRegistryNo(), statReason);
								continue;
							}
						}
					}
				}
				noMatchingInvestor(tempInvestor, mbrId, accNo, spin, msgOID);
			}

			boolean allInvsMatched = true;
			if (tempInvestor != null) {
				tempAccsInMbr = tempInvestor.getAccMbr();
				session.update(tempAccsInMbr);

				Iterator iterInvControl = AccountUtil.getTempInvestors(tempInvestor.getAccMbr()).iterator();
				if (iterInvControl != null) {
					while (iterInvControl.hasNext()) {
						TempInvestor tempInvCtrl = (TempInvestor) iterInvControl.next();
						if (!tempInvCtrl.getInvStat().equals(MERNIS_KABUL) || !tempInvCtrl.getMaliyeStat().equals(MALIYE_KABUL)) {
							allInvsMatched = false;
						}
					}
				}
			}
			session.flush();
			// TH16.6.d.i
			if (tempAccsInMbr.getOpStat().equals(ESLESME_ONAY) && allInvsMatched) {
				AccountUtil.makeNotification(_0000_errorCode, (spin.existsKey("SEQ_NO") ? spin.getAsString("SEQ_NO") : "1"),
						spin.getAsString("MESSAGE_OID"), AccountConstants.PURPOSE_MATCHING_CONFIRM, spin.getAsString("SENDER_REFERENCE"),
						spin.getAsString("SENDER_MEMBER"), spin, false);
				if (account.getVob() != null && !account.getVob().equals(HAYIR)) {
					AccountUtil.makeNotification(_0000_errorCode, "0", msgOID, AccountConstants.PURPOSE_MATCHING_CONFIRM, "", "", spin, false);
					vobRegistryNoNotification(mbrId, accNo, account, vobReg);
				}
			}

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
	 * TH16.6.c.v işlemleri
	 * 
	 * @param session Kullanılacak veratabanı bağlantısı
	 * @param tempInvestor Onaylanacak Listesindeki Yatırımcı
	 * @param investor bulunan kayıtlı yatırımcı
	 * @param tempAccsInMbr Onaylanacak hesap
	 * @param mbrId onaylanacak hesabın açıldığı üye
	 * @param accno onaylanacak hesap no
	 * @throws KSPException
	 */
	static void fullMatchingInvestor(
			TempInvestor tempInvestor,
			Investor investor,
			SP spIn, String msgOID, BigDecimal msgSeqNo) throws KSPException {
		Session session = null;
		Address adr = null;
		try {
			session = HibernateUtil.getSession();
			tempInvestor.setInvStat(MERNIS_KABUL);
			tempInvestor.setMaliyeStat(MALIYE_KABUL);
			session.update(tempInvestor);
			session.flush();
			boolean adnks = false;
			if (tempInvestor.getForeignFlg().equals(UYRUK_YERLI) && tempInvestor.getGercekTuzel().equals(KIMLIK_GERCEK)) {
				List list = AccountUtil.getAddressesByRegNoOid(investor.getObjid(), KSPConstants.ADRES_IRTIBAT);
				if (list.size() > 0) {
					adr = (Address) list.get(0);
					if (StringUtils.equals(KSPConstants.ADRES_ADNKS, adr.getAddressType())) {
						Iterator iterTempAdd = AddressUtil.getAddresses(tempInvestor).iterator();
						String updateMbrIdOid;
						while (iterTempAdd.hasNext()) {
							updateMbrIdOid = AccountUtil.getMember(spIn.getAsString("SENDER_MEMBER")).getObjid();
							TempAddress tempAddress = (TempAddress) iterTempAdd.next();
							tempAddress.setApproveMsgIdOid(msgOID);
							tempAddress.setApproveMsgSeqNo(msgSeqNo);
							tempAddress.setAdnksCheck(KSPConstants.ADRESS_ADNKS_OK);

							if (StringUtils.isNotBlank(tempAddress.getEmail1()))
							adr.setEmail1(tempAddress.getEmail1());
							adr.setEmail2(tempAddress.getEmail2());
							adr.setEmail3(tempAddress.getEmail3());
							if (StringUtils.isNotBlank(tempAddress.getMobile()))
							adr.setMobile(tempAddress.getMobile());

							adr.setUpdMbrIdOid(updateMbrIdOid);
							session.update(adr);
							session.update(tempAddress);
							session.flush();
							adnks = true;

							// Add address log
							AccountUtil.createAddressesLogs(updateMbrIdOid, adr,
							        tempAddress.getEntryMsgIdOid(), tempAddress.getApproveMsgIdOid(),
							        null, tempAddress.getEntryMsgSeqNo(), tempAddress.getApproveMsgSeqNo());
						}
					}
				}
			}
			if (!adnks) {
				Iterator<?> iterTempAdd = AddressUtil.getAddresses(tempInvestor).iterator();
				while (iterTempAdd.hasNext()) {
					TempAddress tempAddress = (TempAddress) iterTempAdd.next();
					tempAddress.setApproveMsgIdOid(msgOID);
					tempAddress.setApproveMsgSeqNo(msgSeqNo);
					session.update(tempAddress);
					session.flush();
					if (!(tempInvestor.getForeignFlg().equals(UYRUK_YERLI) && tempInvestor.getGercekTuzel().equals(KIMLIK_GERCEK)))
						AddressUtil.createAddress(tempInvestor.getAccMbr().getMbrId(), investor, tempAddress);
					else
						AddressUtil.createAddressForAdnks(investor, tempAddress, tempInvestor.getAccMbr().getMbrId());
				}
			}

			boolean allInvsMatched = true;
			Iterator<?> iterInvControl = AccountUtil.getTempInvestors(tempInvestor.getAccMbr()).iterator();
			if (iterInvControl != null) {
				while (iterInvControl.hasNext()) {
					TempInvestor tempInvCtrl = (TempInvestor) iterInvControl.next();
					if (!tempInvCtrl.getInvStat().equals(MERNIS_KABUL) || !tempInvCtrl.getMaliyeStat().equals(MALIYE_KABUL)) {
						allInvsMatched = false;
					}
				}
			}
			if (allInvsMatched) {
				AccountUtil.createAccIdentities(tempInvestor, spIn);
				if (!(tempInvestor.getForeignFlg().equals(UYRUK_YERLI) && tempInvestor.getGercekTuzel().equals(KIMLIK_GERCEK)) || adnks) {
					tempInvestor.setRecordStatus(STATUS_DELETED);
					tempInvestor.getAccMbr().setRecordStatus(STATUS_DELETED);
					session.update(tempInvestor);
					session.flush();
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	public static void vobRegistryNoNotification(String mbrId, String accNo, Account account, SP spIn) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			SP notifSP = new SP();
			notifSP.put("VERSION", KSPConstants.VERSION);
			notifSP.put("IC", mbrId);
			notifSP.put("IAN", accNo);
			notifSP.put("AJT", account.getJointAcc());

			if (StringUtils.isNotBlank(account.getAccPartnershipType()))
				notifSP.put("PT", account.getAccPartnershipType());

			notifSP.put("IN", InvestorUtil.getInvestorsCount(mbrId, accNo));

			Query<?> query = session.createQuery("select accIdentity.investor from AccountIdentity as accIdentity " +
					"where accIdentity.account.objid = :accObjId");
			query.setParameter("accObjId", account.getObjid());
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Investor investor = (Investor) list.get(i);
				session.refresh(investor);
				notifSP.put("I_T", i, "RN", investor.getRegistryNo());
				notifSP.put("I_T", i, "DF", investor.getForeignFlg());
				notifSP.put("I_T", i, "PIT", investor.getGercekTuzel());
				notifSP.put("I_T", i, "TT", investor.getTaxpayerType());
				notifSP.put("I_T", i, "IS", investor.getInvStat());

				Iterator accIdentities = investor.getAccountIdentities().iterator();
				while (accIdentities.hasNext()) {
					AccountIdentity accIdentity = (AccountIdentity) accIdentities.next();
					if (accIdentity.getAccount().getObjid().equals(account.getObjid()) && accIdentity.getPartnerPct() != null) {
						notifSP.put("I_T", i, "PR", accIdentity.getPartnerPct().toString());
					}
				}
				Set addresses = investor.getAddress();
				Address address = null;
				Iterator it = addresses.iterator();
				while (it.hasNext()) {
					address = (Address) it.next();
					if (address.getAddressClass().equals(ADRES_IRTIBAT))
						break;
				}

				SP addressSP = new SP();
				if (address != null) {
					if (address.getCityIdOId() != null && !address.getCityIdOId().equals("")) {
						City city = CacheHelper.getCacheByOid(address.getCityIdOId(), City.class);
						if (city != null) {
							addressSP.put("CITY_DESC", city.getCityDesc());
							addressSP.put("CITY_CODE", city.getCityCode());
						}
					}

					notifSP.put("I_T", i, "AT", address.getAddressType());
					notifSP.put("I_T", i, "APO", address.getAddress1());
					notifSP.put("I_T", i, "CC", address.getCountryCode());
					if (StringUtils.isNotBlank(address.getAddress2()))
						notifSP.put("I_T", i, "APS", address.getAddress2());
					if (StringUtils.isNotBlank(address.getAddress3()))
						notifSP.put("I_T", i, "APT", address.getAddress3());
					if (StringUtils.isNotBlank(address.getDistrict()))
						notifSP.put("I_T", i, "D", address.getDistrict());
					if (StringUtils.isNotBlank(address.getTownship()))
						notifSP.put("I_T", i, "T", address.getTownship());
					if (StringUtils.isNotBlank(address.getPostalCode()))
						notifSP.put("I_T", i, "PC", address.getPostalCode());
					if (StringUtils.isNotBlank(address.getState()))
						notifSP.put("I_T", i, "S", address.getState());
					if (StringUtils.isNotBlank(address.getTel()))
						notifSP.put("I_T", i, "TN", address.getTel());
					if (StringUtils.isNotBlank(address.getFax()))
						notifSP.put("I_T", i, "FN", address.getFax());
					if (StringUtils.isNotBlank(address.getMobile()))
						notifSP.put("I_T", i, "CTN", address.getMobile());
					if (StringUtils.isNotBlank(address.getEmail1()))
						notifSP.put("I_T", i, "E1", address.getEmail1());
					if (StringUtils.isNotBlank(address.getEmail2()))
						notifSP.put("I_T", i, "E2", address.getEmail2());
					if (StringUtils.isNotBlank(address.getEmail3()))
						notifSP.put("I_T", i, "E3", address.getEmail3());
					if (addressSP.existsKey("CITY_CODE") && StringUtils.isNotEmpty(addressSP.getAsString("CITY_CODE"))) {
						notifSP.put("I_T", i, "C", addressSP.getAsString("CITY_CODE").length() < 2 ? "0" + addressSP.getAsString("CITY_CODE")
								: addressSP.getAsString("CITY_CODE"));
					}
					if (StringUtils.isNotBlank(address.getCityName()))
						notifSP.put("I_T", i, "FC", address.getCityName());
					if (StringUtils.isNotBlank(address.getWard()))
						notifSP.put("I_T", i, "W", address.getWard());

				}
				if (StringUtils.isNotEmpty(investor.getFirstName()))
					notifSP.put("I_T", i, "N", investor.getFirstName());
				if (StringUtils.isNotEmpty(investor.getLastName()))
					notifSP.put("I_T", i, "SN", investor.getLastName());
				if (StringUtils.isNotEmpty(investor.getFirstName()))
					notifSP.put("I_T", i, "BD", investor.getBirthDate());
				if (investor.getMernis() != null && investor.getMernis().toString().length() == 11)
					notifSP.put("I_T", i, "INo", investor.getMernis());
				if (StringUtils.isNotEmpty(investor.getTaxNo()))
					notifSP.put("I_T", i, "TINo", investor.getTaxNo());
				if (StringUtils.isNotEmpty(investor.getBirthPlace()))
					notifSP.put("I_T", i, "BP", investor.getBirthPlace());
				if (StringUtils.isNotEmpty(investor.getFatherName()))
					notifSP.put("I_T", i, "FNa", investor.getFatherName());
				if (StringUtils.isNotEmpty(investor.getMotherName()))
					notifSP.put("I_T", i, "MNa", investor.getMotherName());
				if (StringUtils.isNotEmpty(investor.getVolumeNo()))
					notifSP.put("I_T", i, "VNo", investor.getVolumeNo());
				if (StringUtils.isNotEmpty(investor.getFamilyRowNo()))
					notifSP.put("I_T", i, "FRNo", investor.getFamilyRowNo());
				if (StringUtils.isNotEmpty(investor.getRowNo()))
					notifSP.put("I_T", i, "RNo", investor.getRowNo());
				if (StringUtils.isNotEmpty(investor.getNufKayitMahKoy()))
					notifSP.put("I_T", i, "NKMK", investor.getNufKayitMahKoy());
				if (StringUtils.isNotEmpty(investor.getNufKayitIlce()))
					notifSP.put("I_T", i, "NKic", investor.getNufKayitIlce());
				if (investor.getNufKayitIl() != 0)
					notifSP.put("I_T", i, "NKil", investor.getNufKayitIl() < 10 ? "0" + String.valueOf(investor.getNufKayitIl())
							: String.valueOf(investor.getNufKayitIl()));
				if (StringUtils.isNotEmpty(investor.getGender()))
					notifSP.put("I_T", i, "G", investor.getGender());
				if (StringUtils.isNotEmpty(investor.getTitle()))
					notifSP.put("I_T", i, "Title", investor.getTitle());
				if (StringUtils.isNotEmpty(investor.getTaxDept()))
					notifSP.put("I_T", i, "TD", investor.getTaxDept());
				if (StringUtils.isNotEmpty(investor.getLei()))
					notifSP.put("I_T", i, "SBIC", investor.getLei());
				if (investor.getCountry() != null)
					notifSP.put("I_T", i, "CCC", investor.getCountry().getCountryCode());
			}
			if (StringUtils.isNotEmpty(account.getNcm())) {
				NCMCode ncm = session.get(NCMCode.class, account.getNcm());
				notifSP.put("NCM", ncm.getNcmCode());
				notifSP.put("NCM_DESC", ncm.getNcmDesc());
			}
			if (StringUtils.isNotEmpty(account.getVob())) {
				notifSP.put("TUREV_TYPE", account.getVob());
			}
			AccountUtil.makeNotification(_0000_errorCode, (spIn.existsKey("SEQ_NO") ? spIn.getAsString("SEQ_NO") : "1"),
					spIn.getAsString("MESSAGE_OID"), AccountConstants.PURPOSE_VOB_CREATE_ACCOUNT_IDENTITY, spIn.getAsString("SENDER_REFERENCE"),
					spIn.getAsString("SENDER_MEMBER"), notifSP, false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);

		}
	}

	/**
	 * TH16.6.c.vi işlemleri
	 * 
	 * @param session Kullanılacak veratabanı bağlantısı
	 * @param tempInvestor Onaylanacak Listesindeki Yatırımcı
	 * @param investor bulunan kayıtlı yatırımcı
	 * @throws KSPException
	 */
	private static void partialMatchingInvestor(
			TempInvestor tempInvestor, int registryNo, String reason) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			tempInvestor.setInvStat(MERNIS_RED);
			tempInvestor.setMaliyeStat(MALIYE_RED);
			tempInvestor.setMernisStatReason(reason);
			tempInvestor.getAccMbr().setOpStat(ESLESME_DUZELTILECEK);
			session.update(tempInvestor);
			AccountUtil.makeStateChangeNotification(tempInvestor);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}


	/**
	 * TH16.6.c.vii işlemleri
	 * 
	 * @param session Kullanılacak veratabanı bağlantısı
	 * @param tempInvestor Onaylanacak Listesindeki Yatırımcı
	 * @param investor bulunan kayıtlı yatırımcı
	 * @throws KSPException
	 */
	private static void noMatchingInvestor(
			TempInvestor tempInvestor,
			String mbrId,
			String accNo, SP spIn, String msgOID) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			// TH16.6.c.vii.1
			if (tempInvestor.getTaxNo() != null && !tempInvestor.getTaxNo().equals("")) {
				Query<?> query = session.createQuery("select inv from Investor inv where inv.taxNo =:taxNo");
				query.setParameter("taxNo", tempInvestor.getTaxNo());
				query.setMaxResults(1);
				List list = query.list();
				if (list.size() > 0) {
					throw new KSPException(Y085_errorCode, "Kimlik için vergi no girildiyse, ");
				}
			}
			boolean maliyeSorulacak = true;
			// TH16.6.c.vii.2
			if ((tempInvestor.getForeignFlg().equals(UYRUK_YERLI) && tempInvestor.getGercekTuzel().equals(KIMLIK_GERCEK)) ||
					(tempInvestor.getForeignFlg().equals(UYRUK_YABANCI) && tempInvestor.getGercekTuzel().equals(KIMLIK_GERCEK)
							&& null != tempInvestor.getMernis())) {
				maliyeSorulacak = false;
				tempInvestor.setMaliyeStat(MALIYE_KABUL);
				tempInvestor.setInvStat(MERNIS_SORULACAK);
				session.update(tempInvestor);
			}
			else {
				// yerli gerçek değilse mernis durumu kabul yapılır
				tempInvestor.setInvStat(MERNIS_KABUL);
				session.update(tempInvestor);
			}

			if (tempInvestor.getTaxNo() != null && !tempInvestor.getTaxNo().equals("")) {
				// TH16.6.c.vii.3.a
				if (maliyeSorulacak) { // Yerli gerçek değilse
					tempInvestor.setMaliyeStat(MALIYE_SORULACAK);
					session.update(tempInvestor);
					AccountUtil.processEachMaliye(tempInvestor, spIn.getAsString("MESSAGE_OID"), spIn.getAsString("SENDER_MEMBER"));
				}
			}
			else {
				// TH16.6.c.vii.3.b
				// vergi kimlik no ve temsilci vergi no girilmediyse
				tempInvestor.setMaliyeStat(MALIYE_KABUL);
				session.update(tempInvestor);
				session.flush();

				// TH16.6.c.vii.3.b.1
				boolean allInvsMatched = false;
				if (tempInvestor.getInvStat().equals(MERNIS_KABUL)
						&& tempInvestor.getMaliyeStat().equals(MALIYE_KABUL)) {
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
						tempInvestor.getAccMbr().setOpStat(ESLESME_DUZELTILECEK);
						session.update(tempInvestor);
						AccountUtil.makeStateChangeNotification(tempInvestor);
						session.flush();
					}
				}

				// TH16.6.c.vii.3.b.2
				Iterator iterInvControl = AccountUtil.getTempInvestors(tempInvestor.getAccMbr()).iterator();
				if (iterInvControl != null) {
					while (iterInvControl.hasNext()) {
						TempInvestor tempInvCtrl = (TempInvestor) iterInvControl.next();
						if (!tempInvCtrl.getInvStat().equals(MERNIS_KABUL) || !tempInvCtrl.getMaliyeStat().equals(MALIYE_KABUL)) {
							allInvsMatched = false;
						}
					}
				}
				if (allInvsMatched) {
					AccountUtil.createAccIdentities(tempInvestor, spIn);
					if (!(tempInvestor.getForeignFlg().equals(UYRUK_YERLI) && tempInvestor.getGercekTuzel().equals(KIMLIK_GERCEK))) {
						tempInvestor.setRecordStatus(STATUS_DELETED);
						tempInvestor.getAccMbr().setRecordStatus(STATUS_DELETED);
						session.update(tempInvestor);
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
	 * Hesap-kimlik eşleştirme işlemini iptal eder.
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_MATCHING_CANCEL, validatorMethod = "matchingCancelValidator")
	public SP processOrder_MATCHING_CANCEL(SP spBag) throws Exception {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String msgOID = spBag.getAsString("MESSAGE_OID");
			String mbrId = spBag.get("MEMBER_ID").toString();
			String accNo = spBag.get("ACC_NO").toString();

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
			TempAccsInMbr tempAccsInMbr = AccountUtil.getTempAccInMbr(mbrId, accNo, ESLESME_GIRIS, ESLESME_GUNCELLE);
			if (tempAccsInMbr == null) {
				throw new KSPException(TM98_errorCode,
						"Hesap Tekil ise; EŞLEŞME BEKLEYEN HESAP listesinde Üye kodu + Hesap no’ya ait bir kayıt olmamalıdır.");
			}

			TH13.controlAccDependency(account.getObjid(), account.getOpeningDate(), mbrId, accNo);

			AccsInMbr aim = account.getAccsInMbrs();
			if (!StringUtils.equals(account.getAccBannedStat(), KIMLIKSIZ)) {
				AccountUtil.createAccBanStatUpdateLog(msgOID, aim, account.getAccBannedStat(), KIMLIKSIZ, AccountConstants.ACC_LOG_OP_TH16);
				account.setAccBannedStat(KIMLIKSIZ);
				session.update(account);
			}
			if (!StringUtils.equals(account.getAccDormantStat(), HESAP_HAREKETSIZ_KIMLIKSIZ_HESAP)) {
				AccountUtil.createAccDormantStatUpdateLog(msgOID, aim, account.getAccDormantStat(), HESAP_HAREKETSIZ_KIMLIKSIZ_HESAP,
						AccountConstants.ACC_LOG_OP_TH27);
				account.setAccDormantStat(HESAP_HAREKETSIZ_KIMLIKSIZ_HESAP);
				session.update(account);
			}
			// kimlik ve adresleri sil
			Iterator iterInv = AccountUtil.getTempInvestors(tempAccsInMbr).iterator();
			while (iterInv.hasNext()) {
				TempInvestor tempInvestor = (TempInvestor) iterInv.next();
				Iterator iterAdd = AddressUtil.getAddresses(tempInvestor).iterator();
				while (iterAdd.hasNext()) {// MAX 2
					TempAddress tempAddress = (TempAddress) iterAdd.next();
					tempAddress.setRecordStatus(STATUS_DELETED);
					session.update(tempAddress);
				}
				tempInvestor.setRecordStatus(STATUS_DELETED);
				session.update(tempInvestor);
			}
			// üye hesap kaydını sil
			tempAccsInMbr.setRecordStatus(STATUS_DELETED);
			session.update(tempAccsInMbr);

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
	 * Mernis Red ya da Maliye Red almış Onaylanacakta duran kayıtların Hatalı kayıtlara atılması için kullanılır.
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CHANGE_OP_STAT)
	public SP changeOpStat(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			String mbrId = spIn.get("MEMBER_ID").toString();
			String accNo = spIn.get("ACC_NO").toString();

			TempAccsInMbr tempAccsInMbr = AccountUtil.getTempAccInMbr(mbrId, accNo, "");
			if (ESLESME_ONAY.equals(tempAccsInMbr.getOpStat())) {
				tempAccsInMbr.setOpStat(ESLESME_DUZELTILECEK);
				session.update(tempAccsInMbr);
			}

			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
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

	/**
	 * Servis Adı :UPDATE_INVESTOR_BY_MERNIS_ONLINE
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.UPDATE_INVESTOR_BY_MERNIS_ONLINE, queueName = "ACCOUNT_QUEUE")
	public SP updateInvestorByMernis(SP spin) throws KSPException {

		Session session = null;
		Investor investor = null;
		SP outSP = new SP();
		try {
			session = HibernateUtil.getSession();
			investor = session.get(Investor.class, spin.getAsString("INV_OID"));
			String domReal = spin.getAsString("FOREIGN_FLAG");
			String real = spin.getAsString("GERCEK_TUZEL");
			BigDecimal mernis = new BigDecimal(spin.getAsString("MERNIS"));
			String msgOID = spin.existsKey("MESSAGE_OID") ? spin.getAsString("MESSAGE_OID") : "";
			String sendRef = spin.existsKey("SENDER_REFERENCE") ? spin.getAsString("SENDER_REFERENCE") : "";
			String sendMember = spin.existsKey("SENDER_MEMBER") ? spin.getAsString("SENDER_MEMBER") : "";
			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spin.getAsString("SENDER"));
			SP spOut = ServiceExecuter.execute(spService);
			String appMbrUserOid = spOut.getAsString("USER_OID");
			String mernisMbrId = sendMember;
			if(StringUtils.isBlank(mernisMbrId) || mernisMbrId.equals(KSPConstants.MKK_CODE)) {
				mernisMbrId = ((Member)CacheHelper.getCacheByOid(spOut.getAsString("MBR_ID_OID"), Member.class)).getMbrId();
			}
			Person person = MernisUtil.getMernisPerson(mernis, investor.getBirthDate(), mernisMbrId, msgOID);
			MkkLogger.log(MkkLevel.INFO, "updateInvestorByMernis >> mernis[ " + mernis + " ] ");
			
			if (domReal.equals(UYRUK_YERLI) && real.equals(KIMLIK_GERCEK)) {
				if (person != null && !(StringUtils.isEmpty(person.getFirstName()) || StringUtils.isEmpty(person.getLastName()))) {
					MkkLogger.log(MkkLevel.INFO, "person >> mernis[ " + mernis + " ] firstName :" + person.getFirstName());
					InvLogOperation logOp = AccountUtil.getInvLogOperation(AccountConstants.INV_LOG_OP_TH16);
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
						AccountUtil.createInvLog(msgOID, appMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getBirthPlace(),
								person.getBirthPlace(), logOp);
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
						AccountUtil.createInvLog(msgOID, appMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getFamilyRowNo(),
								person.getFamilyRowNo(), logOp);
						investor.setFamilyRowNo(person.getFamilyRowNo());
					}
					if (AccountUtil.isValueChanged(investor.getFatherName(), person.getFatherName())) {
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_FATHER_NAME);
						AccountUtil.createInvLog(msgOID, appMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getFatherName(),
								person.getFatherName(), logOp);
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
						AccountUtil.createInvLog(msgOID, appMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getMaritalStat(),
								person.getMaritalStat(), logOp);
						investor.setMaritalStat(person.getMaritalStat());
					}
					if (AccountUtil.isValueChanged(investor.getMotherName(), person.getMotherName())) {
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MOTHER_NAME);
						AccountUtil.createInvLog(msgOID, appMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getMotherName(),
								person.getMotherName(), logOp);
						investor.setMotherName(person.getMotherName());
					}
					if (investor.getNufKayitIl() != person.getNufKayitIl()) {
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_NUFUS_KAYIT_IL);
						AccountUtil.createInvLog(msgOID, appMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo,
								Integer.toString(investor.getNufKayitIl()), Integer.toString(person.getNufKayitIl()), logOp);
						investor.setNufKayitIl(person.getNufKayitIl());
					}
					if (AccountUtil.isValueChanged(investor.getNufKayitIlce(), person.getNufKayitIlce())) {
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_NUFUS_KAYIT_ILCE);
						AccountUtil.createInvLog(msgOID, appMbrUserOid, appMbrUserOid, investor, null, updatedFieldRegNo, investor.getNufKayitIlce(),
								person.getNufKayitIlce(), logOp);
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
					TH40.vobInvestorUpdateNotification(investor, AccountConstants.VOB_INVESTOR_UPDATE, msgOID, sendRef, sendMember);
				}
				else {
						MkkLogger.log(MkkLevel.INFO, mernis + " Kullanıcısının ad yada soyad alanı boş gelmektedir.");
				}
				session.flush();
				
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return outSP;
	}

}