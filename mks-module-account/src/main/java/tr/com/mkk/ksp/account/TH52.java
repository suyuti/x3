package tr.com.mkk.ksp.account;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DESCRIPTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MK_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STATUS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.internal.AddressUtil;
import tr.com.mkk.ksp.account.mernis.BluePerson;
import tr.com.mkk.ksp.account.mernis.ForeignPerson;
import tr.com.mkk.ksp.account.mernis.MernisUtil;
import tr.com.mkk.ksp.account.mernis.Person;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.Country;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.InvestorUpdate;
import tr.com.mkk.ksp.account.orm.Mernis;
import tr.com.mkk.ksp.account.orm.TempAccsInMbr;
import tr.com.mkk.ksp.account.orm.TempInvestor;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Message;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CountyModel;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
/**
 * TH52 Mernis KPS Sorgu Motoru Sistemde bulunan, onay bekleyen kimlik ve sicil bilgi degisiklik kayitlarinin Mernis sistemine sorularak is akisina devam etmesini saglar. İki adet motor bulunmaktadir.
 * <br>
 * <li><b><tt>ENGINE_TYPE_SPECIFIED_MEMBERS</tt></b> : Belirli uyeler icin calisan motor
 * <li><b><tt>ENGINE_TYPE_OTHER_MEMBERS</tt></b> : Diger uyeler icin calisan motor <br>
 * <tt>GENERAL_PARAMS</tt> tablosunda bulunan <tt>ACCOUNT_MERNIS_PROCESS_MEMBERS</tt> parametresine göre iki motor birbirinden farklilasmaktadir.
 * 
 * <br>
 * Parametrede birden fazla uye <tt>TH.MERNIS_KPS_MEMBERS_SEPERATOR</tt> seperatoru ile birbirinden ayrilmaktadir.<br>
 * <br>
 * 
 * Belirli uyeler icin calisan motor :<tt>ENGINE_TYPE_SPECIFIED_MEMBERS</tt><br>
 * 
 * <br>
 * Genel parametredeki her bir uye icin ayri ayri sorgulayarak calisir. Parametre <tt>null</tt> veya tanimsiz ise herhengi birsey yapmaz.<br>
 * 
 * Diger uyeler icin calisan motor :<tt>ENGINE_TYPE_OTHER_MEMBERS</tt><br>
 * 
 * Genel parametredeki uyeler disinda kalan uyeler icin calisir. Parametre <tt>null</tt> veya tanimsiz ise tum uyeler icin calisir<br>
 */
@Component(name = MksComponent.Account)
public class TH52 implements KSPConstants {

	private static final String QUERY_ALL = "A";
	private static final String ENGINE_LOG_DESC = "Mernis KPS";
	private static final int ENGINE_TYPE_SPECIFIED_MEMBERS = 1;
	private static final int ENGINE_TYPE_OTHER_MEMBERS = 2;
	private static final String FIRST_LAST_NAME_EMTY = " Mernis için ad ya da soyad alanı boş gelmektedir.";

	/**
	 * <b>Servis adi: </b>ACCOUNT_KPS_MERNIS_ONLINE <br>
	 * <b>Amac: </b>Mernis KPS Sorgu Motoru (Diger Uyeler) <br>
	 * VPN baglanti ile Mernise sorgularin yapilmasini saglar. <br>
	 * Bu kapsamda onay bekleyen kimlikler ve sicil degisiklikleri sorgulanmaktadir. <br>
	 * <b>Spec: </b>TH52 <br>
	 * <b>Input: </b>- <br>
	 * <b>Output: </b>-
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_KPS_MERNIS_ONLINE)
	public SP mernisKPS(SP spIn) throws KSPException {
		Session session = null;
		String[] memberList = null;
		int size = 0;
		try {
			session = HibernateUtil.getSession();
			spIn.putAll(createMessage(AccountConstants.PURPOSE_TH52));
			String onlineControlParam = getOnlineControlParam();
			// Diger uyeler icin calisan motor (ENGINE_TYPE_OTHER_MEMBERS) bu
			// parametre disindaki
			// uyeler icin calisir.
			// Eger bu parametre null veya tanimsiz ise tum uyeler icin calisir.
			memberList = getMemberList();
			
			int maxQueryCount = Integer.parseInt(spIn.getAsString("MAX_QUERY_COUNT"));
			Iterator iter = AccountUtil.getTempInvestorsForOnlineCheck(onlineControlParam, memberList, maxQueryCount).listIterator();
			
			// Onay bekleyen kimliklerin sorgulanmasi
			size = processTempInvestors(iter, ENGINE_TYPE_OTHER_MEMBERS, null, spIn.getAsString("MESSAGE_OID"));
			// Onay bekleyen sicil degisikliklerin sorgulanmasi
			processInvestorUpdates(spIn);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, size);
		}
		return null;
	}

	/**
	 * <b>Servis adi: </b><tt>ACCOUNT_KPS_MERNIS_FOR_SPECIFIED_MEMBERS</tt> <br>
	 * <b>Amac: </b>Mernis KPS Sorgu Motoru (Belirli Uyeler) <br>
	 * General Params tablosunda bulunan <tt>ACCOUNT_MERNIS_PROCESS_MEMBER</tt> degerinde bulunan üyeler icin sorgulama yapar. <br>
	 * <b>Spec: </b>TH52 <br>
	 * <b>Input: </b>- <br>
	 * <b>Output: </b>-
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_KPS_MERNIS_FOR_SPECIFIED_MEMBERS)
	public SP mernisKPSForSpecifiedMembers(SP spIn) throws KSPException {
		Session session = null;
		int sizeSum = 0;
		try {
			session = HibernateUtil.getSession();
			spIn.putAll(createMessage(AccountConstants.PURPOSE_TH52));
			String onlineControlParam = getOnlineControlParam();
			// Motorlarin calismasi icin uyeler GENERAL_PARAMS tablosundan
			// (ACCOUNT_MERNIS_PROCESS_MEMBERS) cekilir.
			// Belirli uyeler icin calisan motor (ENGINE_TYPE_SPECIFIED_MEMBERS)
			// sadece bu uyeler icin donecektir.
			// Eger bu parametre null veya tanimsiz ise herhangi birsey yapmadan
			// döner.
			String[] memberList = getMemberList();
			if (ArrayUtils.isEmpty(memberList))
				return null;
			// Her üye için sorgu calistirilip, Mernis KPS islemleri yapilir.
			int maxQueryCount = Integer.parseInt(spIn.getAsString("MAX_QUERY_COUNT"));
			for (int mbrIndex = 0; mbrIndex < memberList.length; mbrIndex++) {
				ListIterator iter = AccountUtil.getTempInvestorsForOnlineCheckByMember(onlineControlParam, memberList[mbrIndex], maxQueryCount)
						.listIterator();
				sizeSum += processTempInvestors(iter, ENGINE_TYPE_SPECIFIED_MEMBERS, memberList[mbrIndex], spIn.getAsString("MESSAGE_OID"));
				iter = null;
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spIn.put(KSPConstants.JOB_QUERY_SIZE, sizeSum);
		}
		return null;
	}

	/**
	 * Mernis KPS den gelen kisi bilgisi Mernis tablosuna yazilir. Eger Mernis tablosunda olan bir kayitsa yeni bilgilerle guncellenir
	 * 
	 * @param session
	 * @param person
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_PROCESS_PERSON)
	public SP processPersonService(SP spPerson) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Mernis mernis = null;
			Query<Mernis> query = session.createQuery("select mernis from Mernis mernis where mernis.mernis =:mernis");
			query.setParameter("mernis", spPerson.get("MERNIS").toBigDecimal());
			List<Mernis> list = query.list();
			boolean mernisExists = false;
			if (list.size() > 0) {
				mernis = list.get(0);
				mernisExists = true;
			}
			else
				mernis = new Mernis();

			mernis.setMernis(spPerson.get("MERNIS").toBigDecimal());
			mernis.setFirstName(spPerson.get("FIRST_NAME").toString());
			mernis.setLastName(spPerson.get("LAST_NAME").toString());
			mernis.setBirthDate(spPerson.get("BIRTH_DATE").toString());
			mernis.setFatherName(spPerson.get("FATHER_NAME").toString());
			mernis.setMotherName(spPerson.get("MOTHER_NAME").toString());
			mernis.setBirthPlace(spPerson.get("BIRTH_PLACE").toString());
			mernis.setGender(spPerson.getAsString("GENDER"));
			mernis.setFamilyRowNo(spPerson.get("FAMILY_ROW_NO").toString());
			mernis.setRowNo(spPerson.get("ROW_NO").toString());
			mernis.setVolumeNo(spPerson.get("VOLUME_NO").toString());
			mernis.setMaritalStat(spPerson.get("MARITAL_STAT").toString());
			mernis.setNufKayitIl(Integer.parseInt(spPerson.get("NUF_KAYIT_IL").toString()));
			if (spPerson.existsAndNotBlank("NUF_KAYIT_ILCE"))
				mernis.setNufKayitIlce(new CountyModel().findCountyByCode(spPerson.get("NUF_KAYIT_ILCE").toString()) != null
						? new CountyModel().findCountyByCode(spPerson.get("NUF_KAYIT_ILCE").toString()).getCountyDesc()
						: spPerson.get("NUF_KAYIT_ILCE").toString());

			if (spPerson.existsAndNotBlank("NUF_KAYIT_MAH_KOY"))
				mernis.setNufKayitMahKoy(spPerson.get("NUF_KAYIT_MAH_KOY").toString());

			if (spPerson.existsAndNotBlank("NATIONALITY_CODE")) {
				Country country = AddressUtil.getCountryLikeMernisCountryNo(spPerson.getAsString("NATIONALITY_CODE"));
				if (null != country)
					mernis.setCountryCodeOid(country.getObjid());
			}

			mernis.setReligion(spPerson.get("RELIGION").toString());
			if (spPerson.existsAndNotBlank("MK_FLAG"))
				mernis.setMkFlag(spPerson.getAsString("MK_FLAG"));

			if (spPerson.existsKey("DURUM"))
				mernis.setDurum(spPerson.get("DURUM").toString());

			if (mernisExists)
				session.update(mernis);
			else
				session.save(mernis);

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
	
	/**
	 * ACCOUNT_PROCESS_EACH_MERNIS Tekil mernis işlevi servis haline getirildi, her işlem yeni transactionda çalışmalı.
	 * 
	 * @param tempInvestor geçici kimlik bilgisini tutan nesne
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_PROCESS_EACH_MERNIS)
	public SP processEachMernis(SP inBag) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String tempInvOid = inBag.getAsString("TEMP_INV_OID");
			TempInvestor tempInvestor = AccountUtil.getTempInvestorsByOid(tempInvOid);

			if ((tempInvestor.getForeignFlg().equals(UYRUK_YERLI) && tempInvestor.getGercekTuzel().equals(KIMLIK_GERCEK)) ||
					(tempInvestor.getForeignFlg().equals(UYRUK_YABANCI) && tempInvestor.getGercekTuzel().equals(KIMLIK_GERCEK)
							&& null != tempInvestor.getMernis())) {
				Mernis mernis = MernisUtil.getMernis(tempInvestor.getMernis());
				if (mernis != null) {
					String firstName = mernis.getFirstName() != null ? mernis.getFirstName().trim().toUpperCase(new Locale("TR", "tr")) : "";
					String lastName = mernis.getLastName() != null ? mernis.getLastName().trim().toUpperCase(new Locale("TR", "tr")) : "";
					String birthDate = mernis.getBirthDate() != null ? mernis.getBirthDate().trim() : "";
					if (firstName.equals(tempInvestor.getFirstName()) &&
							lastName.equals(tempInvestor.getLastName()) &&
							TH52.checkBirthDate(birthDate, tempInvestor.getBirthDate())) {
						// elimizdeki bilgiler mernisle uyuşuyor
						tempInvestor.setInvStat(MERNIS_KABUL);
						session.update(tempInvestor);
						session.flush();// burada flush etmek zorundayız
						TempAccsInMbr tempAccsInMbr = tempInvestor.getAccMbr();
						if (tempInvestor.getMaliyeStat().equals(MALIYE_KABUL) && tempInvestor.getInvStat().equals(MERNIS_KABUL)) {

							boolean allInvsMatched = false;
							try {
								AccountUtil.createInvestor(tempInvestor);
								allInvsMatched = true;
							}
							catch (KSPException e) {
								tempInvestor.setInvStat(MERNIS_RED);
								tempInvestor.setMaliyeStat(MALIYE_RED);
								// Bilgi amacli Mernis Stat Reason a bilgi
								// yazilir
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
							Iterator iterInvControl = AccountUtil.getTempInvestors(tempAccsInMbr).iterator();
							while (iterInvControl.hasNext()) {
								TempInvestor tempInvCtrl = (TempInvestor) iterInvControl.next();
								if (!tempInvCtrl.getInvStat().equals(MERNIS_KABUL) || !tempInvCtrl.getMaliyeStat().equals(MALIYE_KABUL)) {
									allInvsMatched = false;
								}
							}
							if (allInvsMatched) {
								AccountUtil.createAccIdentities(tempInvestor, inBag);
								if (!(tempInvestor.getForeignFlg().equals(UYRUK_YERLI) && tempInvestor.getGercekTuzel().equals(KIMLIK_GERCEK))) {
									tempInvestor.setRecordStatus(STATUS_DELETED);
									tempInvestor.getAccMbr().setRecordStatus(STATUS_DELETED);
									session.update(tempInvestor);
									session.flush();
								}
								String mbrId = tempInvestor.getAccMbr().getMbrId();
								String accNo = tempInvestor.getAccMbr().getMbrAccNo();
								Account account = AccountUtil.getAccount(mbrId, accNo, true);
								if (account.getVob() != null && !account.getVob().equals(HAYIR)) {
									SP vobReg = new SP();
									vobReg.put("SEQ_NO", inBag.existsKey("SEQ_NO") ? inBag.getAsString("SEQ_NO") : "1");
									vobReg.put("MESSAGE_OID", inBag.getAsString("MESSAGE_OID"));
									vobReg.put("SENDER_REFERENCE", "");
									vobReg.put("SENDER_MEMBER", "MKK");
									TH16.vobRegistryNoNotification(tempAccsInMbr.getMbrId(), tempAccsInMbr.getMbrAccNo(), account, vobReg);
								}
							}
						}
					}
					else {// mernisle uyuşmuyor
						tempInvestor.setInvStat(MERNIS_RED);
						// Bilgi amacli Mernis Stat Reason a bilgi yazilir
						String errorDesc = "Mernis : " + tempInvestor.getMernis() + " isim, soyad, dogumtarihi iletilen ve sorgulanan farkli!";
						MkkLogger.log(MkkLevel.WARN, errorDesc);
						tempInvestor.setMernisStatReason(errorDesc);
						session.update(tempInvestor);
						AccountUtil.makeStateChangeNotification(tempInvestor);
						TempAccsInMbr tempAccsInMbr = tempInvestor.getAccMbr();
						tempAccsInMbr.setOpStat(ESLESME_DUZELTILECEK);
						session.update(tempAccsInMbr);
					}
				}
				else if (tempInvestor.getOnlineCheck().equals(HAYIR)) {// kayda
																		// ait
																		// data
																		// bulunamıyor
																		// ve
																		// online
																		// kontrol
																		// hayır
																		// ise
					/*
					 * Güncel tarih arasındaki farka bakılır. PR10 Genel parametrelerdeki üye için varsa tanımlanan hareketsizleştirme gün sayısından veya üye için tanım yapılmadıysa 30 gün
					 * (GENERAL_PARAMS tablosunda ACCOUNT_DORMANT_MATCH_DAY_COUNT keyCode ile tutulmakta) ve daha uzun süre geçtiyse Kimlik durum kodu “MR-Mernis Red” olarak güncellenir ve EŞLEŞME
					 * BEKLEYEN HESAP listesine kaydedilmiş hesap Numaralarının Statusu “DZ:DÜZELTİLECEK” olarak güncellenir.
					 */
					TempAccsInMbr tempAccsInMbr = tempInvestor.getAccMbr();
					/*
					 * KSP-10326 spect degisikligi ile eslesme tarihi yerine hesap acilis tarihi uygulandi. eski versiyon : long duration = new MKKDate().difference(new
					 * MKKDate(tempAccsInMbr.getMsgDate()),86400000);
					 */
					/*
					 * Bu durumda da hesap acilis tarihi eski olan kayitlarda kimlik iletilir iletilmez süre doldugu icin RED aliyordu.
					 */
					long duration = MKKDateTimeUtil.getTotalDaysBetweenTwoDate(new MKKDateTime(true), new MKKDateTime(tempAccsInMbr.getMsgDate()));
					int dayCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("ACCOUNT_DORMANT_MATCH_DAY_COUNT").getKeyValue());

					if (duration >= dayCount) {
						tempInvestor.setInvStat(MERNIS_RED);
						// Bilgi amacli Mernis Stat Reason a bilgi yazilir
						tempInvestor.setMernisStatReason("Online bekleme süresi doldu.");
						session.update(tempInvestor);
						AccountUtil.makeStateChangeNotification(tempInvestor);
						tempAccsInMbr.setOpStat(ESLESME_DUZELTILECEK);
						session.update(tempAccsInMbr);
					}
					else {
						tempInvestor.setMaliyeStat(MALIYE_SORULACAK);
						session.update(tempInvestor);
					}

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
		return new SP();

	}

	/**
	 * Mernis dogum yili ile yatirimci dogum yilini karsilastiran metod. AKTEST-527 issue ile bu fonksiyon eklendi.
	 * 
	 * @param mernisBirthDate
	 * @param invBirthDate
	 * @return
	 */
	public static boolean checkBirthDate(String mernisBirthDate, String invBirthDate) {
		try {
			if (!mernisBirthDate.equals("") && !invBirthDate.equals("")) {
				String mernisBirthYear = mernisBirthDate.substring(0, 4);
				String invBirthYear = invBirthDate.substring(0, 4);
				if (mernisBirthYear.equals(invBirthYear))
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
	 * Mernis KPS den gelen kisi bilgisi Mernis tablosuna yazilir. Eger Mernis tablosunda olan bir kayitsa yeni bilgilerle guncellenir
	 * 
	 * @param session
	 * @param person
	 */
	private static void processPerson(Person person) throws KSPException {
		try {
			SP spPerson = new SP();
			spPerson.put("MERNIS", person.getMernis().toString());
			spPerson.put("FIRST_NAME", person.getFirstName());
			spPerson.put("LAST_NAME", person.getLastName());
			spPerson.put("BIRTH_DATE", person.getBirthDate());
			spPerson.put("FATHER_NAME", person.getFatherName());
			spPerson.put("MOTHER_NAME", person.getMotherName());
			spPerson.put("BIRTH_PLACE", person.getBirthPlace());
			spPerson.put("GENDER", person.getGender());
			spPerson.put("FAMILY_ROW_NO", person.getFamilyRowNo());
			spPerson.put("ROW_NO", person.getRowNo());
			spPerson.put("VOLUME_NO", person.getVolumeNo());
			spPerson.put("MARITAL_STAT", person.getMaritalStat());
			spPerson.put("NUF_KAYIT_IL", person.getNufKayitIl());
			spPerson.put("NUF_KAYIT_ILCE", person.getNufKayitIlce());
			spPerson.put("NUF_KAYIT_MAH_KOY", person.getNufKayitMahKoy());
			spPerson.put("RELIGION", person.getReligion());

			if (person instanceof ForeignPerson) {
				ForeignPerson foreignPerson = (ForeignPerson) person;
				spPerson.put("NATIONALITY_DESC", foreignPerson.getNationalityDesc());
				spPerson.put("NATIONALITY_CODE", foreignPerson.getNationalityCode());
			}

			if (person instanceof BluePerson) {
				BluePerson bluePerson = (BluePerson) person;
				spPerson.put("NATIONALITY_DESC", bluePerson.getNationalityDesc());
				spPerson.put("NATIONALITY_CODE", bluePerson.getNationalityCode());
				spPerson.put(PARAM_KEY_MK_FLAG, "1");
				
			}

			spPerson.setServiceName(MksServiceEnum.ACCOUNT_PROCESS_PERSON);
			ServiceExecuter.executeInNewTx(spPerson);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * Onay Bekleyen Kimlik listesinde TC Kimlik No su ile bilgileri uyusmayan yatirimci icin MERNIS RED verilir. TH52.b.i.1 ve 2 maddeleri
	 * 
	 * @param session
	 * @param tempInvestor
	 * @param reason
	 */
	private static void mernisMismatch(TempInvestor tempInvestor, String reason) {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			tempInvestor.setInvStat(MERNIS_RED);
			// Bilgi amacli Mernis Stat Reason a bilgi yazilir
			if (reason == null)
				tempInvestor.setMernisStatReason("Mernis KPS");
			else {
				if (reason.length() > 250)
					tempInvestor.setMernisStatReason(reason.substring(0, 249));
				else
					tempInvestor.setMernisStatReason(reason);
			}
			AccountUtil.makeStateChangeNotification(tempInvestor);
			session.update(tempInvestor);
			TempAccsInMbr tempAccsInMbr = tempInvestor.getAccMbr();
			tempAccsInMbr.setOpStat(ESLESME_DUZELTILECEK);
			session.update(tempAccsInMbr);
			session.flush();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);

		}
	}

	/**
	 * TH40 Onay asamasinda bekleyen ve Mernis alani dolu olan (Mernis sorgulamasinin yapilmasi gerekli olan) kayitlar icin Mernis sorgulamasi yapilir ve sonucunda surec isler
	 * 
	 * @param session
	 * @throws Exception
	 */
	private static void processInvestorUpdates(SP spIn) throws Exception {
		
		Iterator iter = AccountUtil.getInvestorUpdateForMernis().listIterator();
		int invUpCount = 0;
		Hashtable invUpdateHash = new Hashtable();
		boolean packageCompleted = false;
		Session session = HibernateUtil.getSession();
		int MERNIS_QUERY_COUNT = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("MERNIS_QUERY_COUNT", "10").getKeyValue());
		for (int i = 0; iter.hasNext(); i++) {
			try {
				InvestorUpdate investorUpdate = (InvestorUpdate) iter.next();
				Message msg = null;
				
				if(StringUtils.isNotBlank(investorUpdate.getOiMsgIdOid()))
				  msg = session.get(Message.class, investorUpdate.getOiMsgIdOid());
				
				if (investorUpdate.getForeignFlg().equals(UYRUK_YABANCI) && investorUpdate.getGercekTuzel().equals(KIMLIK_GERCEK)) {
					Person person = null;

					if (!MernisUtil.checkMernisLogQueryCount(investorUpdate.getMernis(), investorUpdate.getMbrIdOid().getMbrId())) {

						if (investorUpdate.getRegNoOid() != null
										&& StringUtils.equals(investorUpdate.getRegNoOid().getMkFlag(), "1")) {

							person = MernisUtil.getMernisBluePerson(investorUpdate.getMernis(),
											investorUpdate.getNewBirthDate(), investorUpdate.getMbrIdOid().getMbrId(),
											null);
						} else {
							person = MernisUtil.getMernisForeignPerson(investorUpdate.getMernis(),
											investorUpdate.getNewBirthDate(), investorUpdate.getMbrIdOid().getMbrId(),
											null);
						}
						MkkLogger.log(MkkLevel.INFO, "Mernis KPS(INVESTOR_UPDATE)..." + invUpCount +
						        ", mernis : " + investorUpdate.getMernis().toString() +
						        ", errorCode : " + person.getErrCode() +
						        ", errDesc : " + person.getErrDesc());
						if (person.getErrCode() == Person.ERR_SUCCESS) {
							MkkLogger.log(MkkLevel.INFO, "Mernis KPS(INVESTOR_UPDATE)..." + invUpCount + ": processPerson");
							processPerson(person);
							MkkLogger.log(MkkLevel.INFO, "Mernis KPS(INVESTOR_UPDATE)..." + invUpCount + ": doUpdateInvestor");
							Investor investor = AccountUtil.doUpdateInvestor(investorUpdate, spIn);
							
							TH40.vobInvestorUpdateNotification(investor, AccountConstants.VOB_INVESTOR_UPDATE, investorUpdate.getMsgIdOid(), "",
							        KSPConstants.MKK_CODE);
							MkkLogger.log(MkkLevel.INFO, "Mernis KPS(INVESTOR_UPDATE)..." + invUpCount + ": finished");
						}
						else {
							investorUpdate.setStatusCode(DEGISIKLIK_IPTAL);
							investorUpdate.setDescription("Mernis Motoru İptali");
							session.update(investorUpdate);
						}

						if (msg != null && ( msg.getMsgChannel().equals(String.valueOf(BaseConstants.CHANNEL_ONLINE_INTEGRATION))))  
							notificationSpForOI(msg, investorUpdate);
						 
						
						person = null;
						investorUpdate = null;
					}
					
				}
				else {
					if (!(invUpdateHash.containsKey(investorUpdate.getMernis().toString()))) {
						invUpdateHash.put(investorUpdate.getMernis().toString(), investorUpdate);
					}
					if (invUpdateHash.size() >= MERNIS_QUERY_COUNT || !iter.hasNext()) {
						packageCompleted = true;
						List personList = MernisUtil.getMernisPerson(invUpdateHash);
						if (personList != null && !personList.isEmpty()) {
							invUpCount = i + 1 - personList.size();
							InvestorUpdate invUpdate;
							for (int index = 0; index < personList.size(); index++) {
								invUpCount++;
								Person person = (Person) personList.get(index);
								
								if (null == person || (StringUtils.isBlank(person.getFirstName()) || StringUtils.isBlank(person.getLastName()))) {
									if (person != null && person.getErrCode() == 9999)
									{
										MkkLogger.log(MkkLevel.INFO, person.getMernis() + person.getErrDesc());
										invUpdate = (InvestorUpdate) invUpdateHash.get(person.getMernis().toString());
										invUpdate.setStatusCode(DEGISIKLIK_IPTAL);
										invUpdate.setDescription(person.getErrDesc());
										session.update(invUpdate);
										
									}
									else if (person != null) {
										MkkLogger.log(MkkLevel.INFO, person.getMernis() + FIRST_LAST_NAME_EMTY);
										invUpdate = (InvestorUpdate) invUpdateHash.get(person.getMernis().toString());
										invUpdate.setStatusCode(DEGISIKLIK_IPTAL);
										invUpdate.setDescription(FIRST_LAST_NAME_EMTY);
										session.update(invUpdate);
									}
									
									if (msg != null && ( msg.getMsgChannel().equals(String.valueOf(BaseConstants.CHANNEL_ONLINE_INTEGRATION))))
										notificationSpForOI(msg, investorUpdate);
									
									continue;
								}
								
								invUpdate = (InvestorUpdate) invUpdateHash.get(person.getMernis().toString());
								MkkLogger.log(MkkLevel.INFO, "Mernis KPS(INVESTOR_UPDATE)..." + invUpCount +
										", mernis : " + invUpdate.getMernis().toString() +
										", errorCode : " + person.getErrCode() +
										", errDesc : " + person.getErrDesc());
								if (person.getErrCode() == Person.ERR_SUCCESS) {

									MkkLogger.log(MkkLevel.INFO, "Mernis KPS(INVESTOR_UPDATE)..." + invUpCount + ": processPerson");
									processPerson(person);
									MkkLogger.log(MkkLevel.INFO, "Mernis KPS(INVESTOR_UPDATE)..." + invUpCount + ": doUpdateInvestor");
									Investor investor = AccountUtil.doUpdateInvestor(invUpdate, spIn);
									TH40.vobInvestorUpdateNotification(investor, AccountConstants.VOB_INVESTOR_UPDATE, investorUpdate.getMsgIdOid(),
											"", KSPConstants.MKK_CODE);
									MkkLogger.log(MkkLevel.INFO, "Mernis KPS(INVESTOR_UPDATE)..." + invUpCount + ": finished");
								}
								else {

									invUpdate.setStatusCode(DEGISIKLIK_IPTAL);
									invUpdate.setDescription("Mernis Motoru İptali");
									session.update(invUpdate);
								}

								if (msg != null && ( msg.getMsgChannel().equals(String.valueOf(BaseConstants.CHANNEL_ONLINE_INTEGRATION))))  
									notificationSpForOI(msg, investorUpdate);
								
								person = null;
								invUpdate = null;
							}
						}
					}
				}
			}
			catch (Throwable t) {
				StringBuilder mernisNoBuffer = new StringBuilder();
				Enumeration enumInvUpdates = invUpdateHash.elements();

				while (enumInvUpdates.hasMoreElements())
					mernisNoBuffer.append(((InvestorUpdate) enumInvUpdates.nextElement()).getMernis().toString() + "-");
				MkkLogger.log(MkkLevel.INFO, "Mernis KPS Runtime (invUpdate)!!!");
				MkkLogger.log(MkkLevel.INFO, " Mernis to be searched : " + mernisNoBuffer.toString());
				MkkLogger.log(MkkLevel.WARN, null, t);
				continue;
			}
			finally {
				if (packageCompleted) {
					invUpdateHash.clear();
					packageCompleted = false;
				}
			}
		}
	}

	private static void notificationSpForOI(Message msg, InvestorUpdate investorUpdate) throws KSPException {
		SP sp = new SP();
		
		sp.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
		sp.put(PARAM_KEY_SENDER_REFERENCE, msg.getSenderReference());
		sp.put(PARAM_KEY_MESSAGE_ID, msg.getMessageId());
		sp.put(PARAM_KEY_RECEIVER_MEMBER, investorUpdate.getMbrIdOid().getMbrId());
		sp.put(PARAM_KEY_MEMBER_CODE, investorUpdate.getMbrIdOid().getMbrId());
		sp.put(PARAM_KEY_REGISTRY_NO, investorUpdate.getRegNoOid().getRegistryNo());
		sp.put(PARAM_KEY_STATUS_CODE, investorUpdate.getStatusCode());
		sp.put(PARAM_KEY_DESCRIPTION, investorUpdate.getDescription());
		sp.put(PARAM_KEY_TYPE, KSPConstants.HESAP);
		sp.put(PARAM_KEY_MESSAGE_OID, msg.getObjid());
		sp.put(PARAM_KEY_PURPOSE, AccountConstants.PURPOSE_OI_UPDATE_INVESTOR_CONFIRM);
		ServiceExecuter.execute(sp);

	}

	/**
	 * TH14 onay bekleyen kimlik listesinin sorgulanmasi <br>
	 * Her iki motorun da olusturdugu veri listesi kullanilarak sorgulama yapilmaktadir
	 * 
	 * @param session Hibernate session nesnesi
	 * @param iter Veri listesi
	 * @param engineType Motor (belirli uyeler ve diger uyeler icin calisan)
	 * @param member Belirli uyeler icin calisan motor ise uye kodu
	 * @throws Exception
	 */
	private static int processTempInvestors(Iterator iter, int engineType, String member, String msgIdOid) throws Exception {
		int iteratorCount = 0;
		Hashtable mernisHash = new Hashtable();
		Hashtable foreignMernisHash = new Hashtable();
		boolean packageCompleted = false;
		int MERNIS_QUERY_COUNT = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("MERNIS_QUERY_COUNT", "10").getKeyValue());
		int index = 0;
		
		for (int i = 0; iter.hasNext(); i++) {
			try {
				TempInvestor tempInvestor2Search = (TempInvestor) iter.next();
				MkkLogger.log(MkkLevel.INFO,
						engineType + " motoru tarafından (1=specified member engine, 2=other members engine) işlenen tempInvestor kaydının objid si:"
								+ tempInvestor2Search.getObjid()
								+ " msg_id_oid = " + msgIdOid);

				if (tempInvestor2Search.getForeignFlg().equals(UYRUK_YABANCI) && tempInvestor2Search.getGercekTuzel().equals(KIMLIK_GERCEK)) {
					foreignMernisHash.put(tempInvestor2Search.getMernis().toString(), tempInvestor2Search);
					List foreignPersonList = new ArrayList();
					if (StringUtils.equals(tempInvestor2Search.getMkFlag(), "1")) {
						BluePerson person = MernisUtil.getMernisBluePerson(tempInvestor2Search.getMernis(),
										tempInvestor2Search.getBirthDate(), member, null);
						foreignPersonList.add(person);
						
					}
					else {
						ForeignPerson person = MernisUtil.getMernisForeignPerson(tempInvestor2Search.getMernis(),
										tempInvestor2Search.getBirthDate(), member, null);
						foreignPersonList.add(person);
					}
					preparesPersonForProcess(foreignMernisHash, foreignPersonList, member, i, msgIdOid);
				}
				else {
					if (!(mernisHash.containsKey(tempInvestor2Search.getMernis().toString()))) {
						mernisHash.put(tempInvestor2Search.getMernis().toString(), tempInvestor2Search);
					}
					if (mernisHash.size() >= MERNIS_QUERY_COUNT || !iter.hasNext()) {
						packageCompleted = true;
						List personList = MernisUtil.getMernisPerson(mernisHash);
						if (personList != null && personList.size() > 0) {
							iteratorCount = i + 1 - personList.size();
							preparesPersonForProcess(mernisHash, personList, member, iteratorCount, msgIdOid);
						}
					}
				}
			}
			catch (Exception ex) {
				MkkLogger.log(MkkLevel.WARN, ex);
				StringBuilder mernisNoBuffer = new StringBuilder();
				Enumeration enumMernis = mernisHash.elements();
				while (enumMernis.hasMoreElements())
					mernisNoBuffer.append(((TempInvestor) enumMernis.nextElement()).getMernis().toString() + "-");
				logEngineOperations("Exception (tempInvestor)!!!", member);
				logEngineOperations("Mernis to be searched : " + mernisNoBuffer.toString(), member);
				logEngineOperations(new KSPException(ex).getMessage(), member);
				continue;
			}
			finally {
				if (packageCompleted) {
					mernisHash.clear();
					packageCompleted = false;
					index++;
				}
			}
		}
		return index;
	}

	private static void preparesPersonForProcess(Hashtable mernisHash, List personList, String member, int iteratorCount, String msgIdOid) {

		for (int index = 0; index < personList.size(); index++) {
			iteratorCount++;
			Person person = (Person) personList.get(index);
			if (null == person)
				continue;
			TempInvestor tempInvestor = (TempInvestor) mernisHash.get(person.getMernis().toString());
			logEngineOperations(iteratorCount +
					", mernis : " + tempInvestor.getMernis().toString() +
					", errorCode : " + person.getErrCode() +
					", errDesc : " + person.getErrDesc(), member);
			if (person.getErrCode() == Person.ERR_SUCCESS) { // Hatasiz
				String firstName = tempInvestor.getFirstName() != null ? tempInvestor.getFirstName() : "";
				String lastName = tempInvestor.getLastName() != null ? tempInvestor.getLastName() : "";
				String birthDate = tempInvestor.getBirthDate() != null ? tempInvestor.getBirthDate() : "";
				String mernisFirstName = StringUtils.isEmpty(person.getFirstName()) ? null : person.getFirstName()
						.trim().toUpperCase(new Locale("TR", "tr"));
				String mernisLastName = StringUtils.isEmpty(person.getLastName()) ? null : person.getLastName()
						.trim().toUpperCase(new Locale("TR", "tr"));
				MkkLogger.log(MkkLevel.INFO, "Mernis : " + tempInvestor.getMernis() + " First Name : " + person.getFirstName() + "-" + firstName
						+ " Last Name :" + person.getLastName() + "-" + lastName + " BirthDate " + person.getBirthDate() + "-" + birthDate);
				if (firstName.equals(mernisFirstName) &&
						lastName.equals(mernisLastName) &&
						checkBirthDate(person.getBirthDate(), birthDate)) {
					SP srvBag = new SP();
					try {
						processPerson(person);

						srvBag.setServiceName(MksServiceEnum.ACCOUNT_PROCESS_EACH_MERNIS);
						srvBag.put("TEMP_INV_OID", tempInvestor.getObjid());
						srvBag.put("MESSAGE_OID", msgIdOid);
						ServiceExecuter.executeInNewTx(srvBag);
					}
					catch (KSPException e) {
						logEngineOperations(iteratorCount + " : process each mernis...finished with KPSException: " + e.getCode(), member);
						mernisMismatch(tempInvestor, e.getCode() + " - Mernis KPS");
					}
					catch (Exception e) {
						logEngineOperations(iteratorCount + " : process each mernis...finished with Exception: " + e.getMessage(), member);
						continue;
					}
					srvBag = null;
				}
				else {
					MkkLogger.log(MkkLevel.INFO, "Mernis : " + tempInvestor.getMernis() + " isim, soyad, dogumtarihi iletilen ve sorgulanan farkli!");
					mernisMismatch(tempInvestor, null);
				}
			}
			else {
				MkkLogger.log(MkkLevel.INFO, "Mernis : " + tempInvestor.getMernis() + " mernis online sorgudan hata geldi. Hata : "
						+ person.getErrCode() + " Aciklama : " + person.getErrDesc());
				mernisMismatch(tempInvestor, MernisUtil.handleKpsError(person.getErrDesc()));
			}
			person = null;
			tempInvestor = null;
		}
	}

	/**
	 * Online Kontrol parametresi sistemden cekilir.<br>
	 * <tt>CHECK_MERNIS_ONLINE_PARAM</tt> genel parametresinin degeri dondurulur.<br>
	 * Eger <tt>QUERY_ALL</tt> degeri bulunursa hql query' de kullanilabilmesi acisindan % donusumu yapilir. <br>
	 * <br>
	 * 
	 * spec : Online Kontrol = Y veya A spec : (database’deki parametre tablosundan alınacak olup Y ise Online sahası Y olan A ise Tüm kayıtlar)
	 * 
	 * @return String onlineControlParam
	 */
	private static final String getOnlineControlParam() {
		String onlineControlParam = CacheUtil.getGeneralParamByKeyCode("CHECK_MERNIS_ONLINE_PARAM", "").getKeyValue();
		// A ise hepsini getirecek, fonksiyon icinde LIKE kullanildigi icin A -
		// % donusumu yapilir.
		if (QUERY_ALL.equals(onlineControlParam))
			onlineControlParam = "%";
		return onlineControlParam;
	}

	/**
	 * <tt>ACCOUNT_MERNIS_PROCESS_MEMBERS</tt> genel parametresinin degeri seperator kullanarak String dizisi olacak sekilde dondurulur.<br>
	 * 
	 * @return String[] memberList
	 */
	private static final String[] getMemberList() {
		String membersParam = CacheUtil.getGeneralParamByKeyCode("ACCOUNT_MERNIS_PROCESS_MEMBERS", "").getKeyValue();
		if (StringUtils.isEmpty(membersParam))
			return ArrayUtils.EMPTY_STRING_ARRAY;
		return membersParam.split(AccountConstants.MERNIS_KPS_MEMBERS_SEPERATOR);
	}

	/**
	 * Her iki motor icin loglama yapar. <br>
	 * Uyelere ozel calisan motor loglari icin uye bilgisi de eklenir.
	 * 
	 * @param message loglanacak mesaj
	 * @param additionalInfo uyelere ozgu calisan motor icin uye kodu @
	 * 
	 */
	private static final void logEngineOperations(String message, String additionalInfo) {
		MkkLogger.log(MkkLevel.INFO, ENGINE_LOG_DESC +
				((null != additionalInfo) ? "(" + additionalInfo + ")" : "")
				+ "... " + message);
	}

	/**
	 * Her bir task icin mesaj kaydi yaratilir
	 * 
	 * @param purpose
	 * @param msgType
	 * @return
	 * @throws KSPException
	 */
	private static final SP createMessage(String purpose) throws KSPException {
		SP message = new SP();
		message.put("RECEIVER", KSPConstants.MKK_CODE);
		message.put("SENDER", KSPConstants.MKK_BATCH_USER);
		message.put("SENDER_MEMBER", KSPConstants.MKK_CODE);
		message.put("XML", "No SmartCard is present");
		message.put("SIGN", "");
		message.put("PREPARATION_DATE", new MKKDateTime(true).toDateString());
		message.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
		message.put("SENDER_REFERENCE", "");
		message.put("PURPOSE", purpose);
		message.put("VERSION", KSPConstants.VERSION);
		message.put("TYPE", KSPConstants.BATCH_MSG_TYPE);
		message.put("MSG_CHANNEL", String.valueOf(BaseConstants.CHANNEL_INTERNAL));

		message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
		return message.putAll(ServiceExecuter.executeInNewTx(message));
	}
}