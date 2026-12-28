package tr.com.mkk.ksp.account;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MK_FLAG;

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

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.mernis.BluePerson;
import tr.com.mkk.ksp.account.mernis.ForeignPerson;
import tr.com.mkk.ksp.account.mernis.MernisUtil;
import tr.com.mkk.ksp.account.mernis.Person;
import tr.com.mkk.ksp.account.orm.Mernis;
import tr.com.mkk.ksp.account.orm.TempInvWithoutAccount;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * TH152 Hesapsiz Mernis KPS Sorgu Motoru
 * 
 * @author merden
 */
@Component(name = MksComponent.Account)
public class TH153 implements KSPConstants {

	private static final String QUERY_ALL = "A";
	private static final String ENGINE_LOG_DESC = "Mernis KPS";
	private static final int ENGINE_TYPE_SPECIFIED_MEMBERS_WITHOUT_ACCOUNT = 1;
	private static final int ENGINE_TYPE_OTHER_MEMBERS_WITHOUT_ACCOUNT = 2;

	/**
	 * <b>Servis adi: </b>ACCOUNT_KPS_MERNIS_ONLINE_WITHOUT_ACCOUNT <br>
	 * <b>Amac: </b>Mernis Hesapsiz KPS Sorgu Motoru (Diger Uyeler) <br>
	 * VPN baglanti ile Mernise sorgularin yapilmasini saglar. <br>
	 * Bu kapsamda onay bekleyen kimlikler ve sicil degisiklikleri
	 * sorgulanmaktadir. <br>
	 * <b>Spec: </b>TH153 <br>
	 * <b>Input: </b>- <br>
	 * <b>Output: </b>-
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 * @author merden
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_KPS_MERNIS_ONLINE_WITHOUT_ACCOUNT)
	public SP mernisKPSwithoutAccount(SP spIn) throws KSPException {
		Session session = null;
		String[] memberList = null;
		int size = 0;
		try {
			session = HibernateUtil.getSession();
			spIn.putAll(createMessage(AccountConstants.PURPOSE_TH153));
			String onlineControlParam = getOnlineControlParam();
			// Diger uyeler icin calisan motor
			// (ENGINE_TYPE_OTHER_MEMBERS_WITHOUT_ACCOUNT) bu parametre
			// disindaki
			// uyeler icin calisir.
			// Eger bu parametre null veya tanimsiz ise tum uyeler icin calisir.
			memberList = getMemberList();
			StringBuilder membersBuffer = new StringBuilder();
			String members2HqlQuery = "";
			for (int i = 0; i < memberList.length; i++)
				membersBuffer.append("'" + memberList[i] + "',");
			if (!StringUtils.isEmpty(membersBuffer.toString()))
				members2HqlQuery = membersBuffer.substring(0, membersBuffer.length() - 1);
			logEngineOperations("started getting investors without account iterator", null);
			int maxQueryCount = Integer.parseInt(spIn.getAsString("MAX_QUERY_COUNT"));
			Iterator iter = AccountUtil.getTempInvestorsWithoutAccountForOnlineCheck(onlineControlParam, members2HqlQuery, maxQueryCount)
					.listIterator();
			logEngineOperations("finished getting investors without account iterator", null);
			// Onay bekleyen kimliklerin sorgulanmasi
			size = processTempInvestorsWithoutAccount(iter, ENGINE_TYPE_OTHER_MEMBERS_WITHOUT_ACCOUNT, null, spIn.getAsString("MESSAGE_OID"));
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
	 * <b>Servis adi: </b>
	 * <tt>ACCOUNT_KPS_MERNIS_FOR_SPECIFIED_MEMBERS_WITHOUT_ACCOUNT</tt> <br>
	 * <b>Amac: </b>Mernis KPS Sorgu Motoru (Belirli Uyeler) <br>
	 * General Params tablosunda bulunan
	 * <tt>ACCOUNT_MERNIS_PROCESS_MEMBER_WITHOUT_ACCOUNT</tt> degerinde bulunan
	 * üyeler icin sorgulama yapar. <br>
	 * <b>Spec: </b>TH153 <br>
	 * <b>Input: </b>- <br>
	 * <b>Output: </b>-
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 * @author merden
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_KPS_MERNIS_FOR_SPECIFIED_MEMBERS_WITHOUT_ACCOUNT)
	public SP mernisKPSForSpecifiedMembersWithoutAccount(SP spIn) throws KSPException {
		int sizeSum = 0;
		try {
			String onlineControlParam = getOnlineControlParam();
			String[] memberList = getMemberList();
			if (!(ArrayUtils.isEmpty(memberList)))
				spIn.putAll(createMessage(AccountConstants.PURPOSE_TH153));
			else
				return null;
			// Her üye için sorgu calistirilip, Mernis KPS islemleri yapilir.
			for (int mbrIndex = 0; mbrIndex < memberList.length; mbrIndex++) {
				logEngineOperations("started getting temp investors without account iterator", memberList[mbrIndex]);
				int maxQueryCount = Integer.parseInt(spIn.getAsString("MAX_QUERY_COUNT"));
				ListIterator iter = AccountUtil
						.getTempInvestorsForOnlineCheckByMemberWithoutAccount(onlineControlParam, memberList[mbrIndex], maxQueryCount).listIterator();
				logEngineOperations("finished getting temp investors iterator without account", memberList[mbrIndex]);
				sizeSum += processTempInvestorsWithoutAccount(iter, ENGINE_TYPE_SPECIFIED_MEMBERS_WITHOUT_ACCOUNT, memberList[mbrIndex],
						spIn.getAsString("MESSAGE_OID"));
				iter = null;
			}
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
	 * <b>Servis adi: </b>ACCOUNT_PROCESS_EACH_MERNIS_WITHOUT_ACCOUNT <br>
	 * <b>Amac: </b>Hesapsiz Tekil mernis işlevi <br>
	 * <b>Spec: </b>TH152 (https://confluence.mkk.com.tr/pages/viewpage.action?pageId=24905387) <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_PROCESS_EACH_MERNIS_WITHOUT_ACCOUNT)
	public SP processEachMernisWithoutAccount(SP inBag) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String tempInvOid = inBag.getAsString("TEMP_INV_OID");
			TempInvWithoutAccount tempInvWithoutAccount = AccountUtil.getTempInvWithoutAccountByOid(tempInvOid);

			if ((tempInvWithoutAccount.getForeignFlg().equals(UYRUK_YERLI) && tempInvWithoutAccount.getGercekTuzel().equals(KIMLIK_GERCEK)) ||
					(tempInvWithoutAccount.getForeignFlg().equals(UYRUK_YABANCI) && tempInvWithoutAccount.getGercekTuzel().equals(KIMLIK_GERCEK)
							&& null != tempInvWithoutAccount.getMernis())) {
				Mernis mernis = MernisUtil.getMernis(tempInvWithoutAccount.getMernis());
				if (mernis != null) {
					String firstName = mernis.getFirstName() != null ? mernis.getFirstName().trim().toUpperCase(new Locale("TR", "tr")) : "";
					String lastName = mernis.getLastName() != null ? mernis.getLastName().trim().toUpperCase(new Locale("TR", "tr")) : "";
					String birthDate = mernis.getBirthDate() != null ? mernis.getBirthDate().trim() : "";
					if (firstName.equals(tempInvWithoutAccount.getFirstName()) &&
							lastName.equals(tempInvWithoutAccount.getLastName()) &&
							TH153.checkBirthDate(birthDate, MKKDateTimeUtil.formatAsMKKDate(tempInvWithoutAccount.getBirthDate()))) {
						// elimizdeki bilgiler mernisle uyuşuyor
						tempInvWithoutAccount.setInvStat(MERNIS_KABUL);
						session.update(tempInvWithoutAccount);
						session.flush();// burada flush etmek zorundayız
						if (tempInvWithoutAccount.getMaliyeStat().equals(MALIYE_KABUL) && tempInvWithoutAccount.getInvStat().equals(MERNIS_KABUL)) {
							try {
								TH154.createInvestor(tempInvWithoutAccount);
							}
							catch (KSPException e) {
								tempInvWithoutAccount.setInvStat(MERNIS_RED);
								tempInvWithoutAccount.setMaliyeStat(MALIYE_RED);
								// Bilgi amacli Mernis Stat Reason a bilgi
								// yazilir
								tempInvWithoutAccount.setMernisStatReason(MernisUtil.getExceptionAsString(e));
								session.update(tempInvWithoutAccount);
								AccountUtil.makeStateChangeNotification(tempInvWithoutAccount);
								tempInvWithoutAccount.setOpStat(ESLESME_DUZELTILECEK);
								session.flush();
							}
						}
					}
					else {// mernisle uyuşmuyor
						tempInvWithoutAccount.setInvStat(MERNIS_RED);
						// Bilgi amacli Mernis Stat Reason a bilgi yazilir
						tempInvWithoutAccount.setMernisStatReason("Mernis KPS");
						tempInvWithoutAccount.setOpStat(ESLESME_DUZELTILECEK);
						session.update(tempInvWithoutAccount);
						AccountUtil.makeStateChangeNotification(tempInvWithoutAccount);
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
	 * Mernis dogum yili ile yatirimci dogum yilini karsilastiran metod.
	 * AKTEST-527 issue ile bu fonksiyon eklendi.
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
	 * Mernis KPS den gelen kisi bilgisi Mernis tablosuna yazilir. Eger Mernis
	 * tablosunda olan bir kayitsa yeni bilgilerle guncellenir
	 * 
	 * @param session
	 * @param person
	 */
	private static void processPerson(Person person) {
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
			MkkLogger.log(MkkLevel.WARN, null, e);
		}
	}

	/**
	 * Onay Bekleyen Kimlik listesinde TC Kimlik No su ile bilgileri uyusmayan
	 * hesapsiz yatirimci icin MERNIS RED verilir. TH152.b.i.1 ve 2 maddeleri
	 * 
	 * @param session
	 * @param tempInvestor
	 * @param reason
	 */
	private static void mernisMismatch(TempInvWithoutAccount tempInvestor, String reason) {
		try {
			Session session = HibernateUtil.getSession();
			tempInvestor.setInvStat(MERNIS_RED);
			// Bilgi amacli Mernis Stat Reason a bilgi yazilir
			if (reason == null)
				tempInvestor.setMernisStatReason("Mernis KPS");
			else
				tempInvestor.setMernisStatReason(reason);
			AccountUtil.makeStateChangeNotification(tempInvestor);
			tempInvestor.setOpStat(ESLESME_DUZELTILECEK);
			session.update(tempInvestor);
			session.flush();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}
	}

	/**
	 * TH14 onay bekleyen kimlik listesinin sorgulanmasi <br>
	 * Her iki motorun da olusturdugu veri listesi kullanilarak sorgulama
	 * yapilmaktadir
	 * 
	 * @param session Hibernate session nesnesi
	 * @param iter Veri listesi
	 * @param engineType Motor (belirli uyeler ve diger uyeler icin calisan)
	 * @param member Belirli uyeler icin calisan motor ise uye kodu
	 * @throws Exception
	 */
	private static int processTempInvestorsWithoutAccount(Iterator iter, int engineType, String member, String msgIdOid) throws Exception {
		int iteratorCount = 0;
		Hashtable mernisHash = new Hashtable();
		Hashtable foreignMernisHash = new Hashtable();
		boolean packageCompleted = false;
		int MERNIS_QUERY_COUNT = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("MERNIS_QUERY_COUNT", "10").getKeyValue());
		int index = 0;
		for (int i = 0; iter.hasNext(); i++) {
			try {
				TempInvWithoutAccount tempInvestor2Search = (TempInvWithoutAccount) iter.next();
				if (tempInvestor2Search.getForeignFlg().equals(UYRUK_YABANCI) && tempInvestor2Search.getGercekTuzel().equals(KIMLIK_GERCEK)) {
					foreignMernisHash.put(tempInvestor2Search.getMernis().toString(), tempInvestor2Search);
					List personList = new ArrayList();
					if (StringUtils.equals(tempInvestor2Search.getMkFlag(), "1")) {
						
						BluePerson person = MernisUtil.getMernisBluePerson(tempInvestor2Search.getMernis(),
										MKKDateTimeUtil.formatAsMKKDate(tempInvestor2Search.getBirthDate()), member,
										null);
						personList.add(person);
					}
					else {
						ForeignPerson person = MernisUtil.getMernisForeignPerson(tempInvestor2Search.getMernis(),
										MKKDateTimeUtil.formatAsMKKDate(tempInvestor2Search.getBirthDate()), member,
										null);
						personList.add(person);
					}
					preparesPersonForProcess(foreignMernisHash, personList, member, i, msgIdOid);
				}
				else {
					if (!mernisHash.containsKey(tempInvestor2Search.getMernis().toString()))
						mernisHash.put(tempInvestor2Search.getMernis().toString(), tempInvestor2Search);
					if (mernisHash.size() >= MERNIS_QUERY_COUNT || !iter.hasNext()) {
						packageCompleted = true;
						logEngineOperations("getting mernis : " + mernisHash, member);
						List personList = MernisUtil.getMernisPersonWithoutAccount(mernisHash);
						if (personList.size() > 0) {
							iteratorCount = i + 1 - personList.size();
							preparesPersonForProcess(mernisHash, personList, member, iteratorCount, msgIdOid);
						}
					}
				}
			}
			catch (Throwable t) {
				StringBuilder mernisNoBuffer = new StringBuilder();
				Enumeration enumMernis = mernisHash.elements();
				while (enumMernis.hasMoreElements())
					mernisNoBuffer.append(((TempInvWithoutAccount) enumMernis.nextElement()).getMernis().toString() + "-");
				logEngineOperations("Exception (tempInvWithoutAccount)!!!", member);
				logEngineOperations("Mernis to be searched : " + mernisNoBuffer.toString(), member);
				logEngineOperations(t.getMessage(), member);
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
			TempInvWithoutAccount tempInvWithoutAccount = (TempInvWithoutAccount) mernisHash.get(person.getMernis().toString());
			logEngineOperations(iteratorCount +
					", mernis : " + tempInvWithoutAccount.getMernis().toString() +
					", errorCode : " + person.getErrCode() +
					", errDesc : " + person.getErrDesc(), member);
			if (person.getErrCode() == Person.ERR_SUCCESS) { // Hatasiz
				String firstName = tempInvWithoutAccount.getFirstName() != null ? tempInvWithoutAccount.getFirstName() : "";
				String lastName = tempInvWithoutAccount.getLastName() != null ? tempInvWithoutAccount.getLastName() : "";
				String birthDate = "";
				try {
					birthDate = tempInvWithoutAccount.getBirthDate() != null
							? MKKDateTimeUtil.formatAsMKKDate(tempInvWithoutAccount.getBirthDate()) : "";
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, "preparesPersonForProcess >> error but ignored: " + e.getMessage());
				}
				String mernisFirstName = StringUtils.isEmpty(person.getFirstName()) ? null : person.getFirstName()
						.trim().toUpperCase(new Locale("TR", "tr"));
				String mernisLastName = StringUtils.isEmpty(person.getLastName()) ? null : person.getLastName()
						.trim().toUpperCase(new Locale("TR", "tr"));
				if (firstName.equals(mernisFirstName) &&
						lastName.equals(mernisLastName) &&
						checkBirthDate(person.getBirthDate(), birthDate)) {
					processPerson(person);
					logEngineOperations(iteratorCount + " : process each mernis...starting", member);
					SP srvBag = new SP();
					srvBag.setServiceName(MksServiceEnum.ACCOUNT_PROCESS_EACH_MERNIS_WITHOUT_ACCOUNT);
					srvBag.put("TEMP_INV_OID", tempInvWithoutAccount.getObjid());
					srvBag.put("MESSAGE_OID", msgIdOid);
					try {
						ServiceExecuter.executeInNewTx(srvBag);
						logEngineOperations(iteratorCount + " : process each mernis...finished", member);
					}
					catch (KSPException e) {
						logEngineOperations(iteratorCount + " : process each mernis...finished with KPSException: " + e.getCode(), member);
						mernisMismatch(tempInvWithoutAccount, e.getCode() + " - Mernis KPS");
						continue;
					}
					catch (Exception e) {
						logEngineOperations(iteratorCount + " : process each mernis...finished with Exception: " + e.getMessage(), member);
						continue;
					}
					srvBag = null;
				}
				else {// hatalı bilgi
					mernisMismatch(tempInvWithoutAccount, null);
				}
			}
			else {
				// TCKimlik No gecersiz.
				mernisMismatch(tempInvWithoutAccount, Person.ERR_INVALID_MERNIS_DESC);
			}
			person = null;
			tempInvWithoutAccount = null;
		}
	}

	/**
	 * Online Kontrol parametresi sistemden cekilir.<br>
	 * <tt>CHECK_MERNIS_ONLINE_PARAM</tt> genel parametresinin degeri
	 * dondurulur.<br>
	 * Eger <tt>QUERY_ALL</tt> degeri bulunursa hql query' de kullanilabilmesi
	 * acisindan % donusumu yapilir. <br>
	 * <br>
	 * 
	 * spec : Online Kontrol = Y veya A spec : (database’deki parametre
	 * tablosundan alınacak olup Y ise Online sahası Y olan A ise Tüm kayıtlar)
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
	 * <tt>ACCOUNT_MERNIS_PROCESS_MEMBERS</tt> genel parametresinin degeri
	 * seperator kullanarak String dizisi olacak sekilde dondurulur.<br>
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