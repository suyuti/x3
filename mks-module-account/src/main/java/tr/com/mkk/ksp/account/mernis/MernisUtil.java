package tr.com.mkk.ksp.account.mernis;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BIRTH_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FATHER_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_BLUE_PERSON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_FOREIGN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LASTNAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MK_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MOTHER_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ONAY;

import java.math.BigDecimal;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.kps.adres.SorgulaResponse;
import tr.com.mkk.kps.parametre.ParametreBilgisi;
import tr.com.mkk.kps.vatandas.degisen.VatandasDegisenBilgisi;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.orm.InvestorUpdate;
import tr.com.mkk.ksp.account.orm.Mernis;
import tr.com.mkk.ksp.account.orm.MernisInquiryLog;
import tr.com.mkk.ksp.account.orm.TempAccsInMbr;
import tr.com.mkk.ksp.account.orm.TempInvWithoutAccount;
import tr.com.mkk.ksp.account.orm.TempInvestor;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Mernis işlemlerinde kullanılan fonksiyonları içerir.
 * 
 * @author merden
 */
@Component(name = MksComponent.Account)
public class MernisUtil implements KSPConstants {

	public static final Locale TR_LOCALE = new Locale("tr", "TR");

	private static final int ERR_INVALID_MERNIS = 1;
	private static final int ERR_SUCCESS        = 0;
	private static final int ERR_SYSTEM         = 9999;

	private static final int SORGU_TIPI_MERNIS  = 1;
	private static final int SORGU_TIPI_ADRES   = 2;
	private static final int MERNIS_STAT_RESON_LENGTH = 250;
	
	private static final String MERNIS_STAT_REASON_DEFAULT_DESC = "Sicil yaratılırken hata";
	private static final String MERNIS_STAT_REASON_DELIMITER    = " - ";
	private static final String TH200_DYNAMIC_ERROR_DESC        = "MERNİS KPS'de hata alındı. Hata Kodu:%d, Hata Açıklaması:%s";

	/**
	 * kisinin tum bilgilerini geri döner.
	 * 
	 * @param mernis
	 * @return
	 * @throws KSPException
	 */
	public static Person getMernisPerson(BigDecimal mernis,String birthDate,  String mbrId, String msgOid) throws KSPException {
		return getMernisPerson(mernis,birthDate, mbrId, msgOid, false, false);
	}

	/**
	 * yabancı kisinin tum bilgilerini geri döner.
	 * 
	 * @param mernis
	 * @return
	 * @throws KSPException
	 */
	public static Person getForeignMernisPerson(BigDecimal mernis,String birthDate, String mbrId,  String msgOid) throws KSPException {
		return getMernisPerson(mernis,birthDate, mbrId, msgOid, true, false);
	}

	/**
	 * mavi kart sahibinin tum bilgilerini geri döner.
	 * 
	 * @param mernis
	 * @return
	 * @throws KSPException
	 */
	public static Person getBlueMernisPerson(BigDecimal mernis,String birthDate, String mbrId, String msgOid) throws KSPException {
		return getMernisPerson(mernis,birthDate, mbrId, msgOid, true, true);
	}

	@SuppressWarnings("rawtypes")
	private static Person getMernisPerson(BigDecimal mernis, String birthDate, String mbrId, String msgOid, boolean isForeign, boolean isBlueCard) throws KSPException {
		Person person = null;
		String result = AccountConstants.MERNIS_STAT_UNKNOWN;
		boolean logged = false;
		List<Map<String, String>> mernisList = new ArrayList<>();
		
		try {
			
			Map<String, String> mernisMap = new HashMap<>();
			mernisMap.put("NO", mernis.toPlainString());
			mernisMap.put(PARAM_KEY_BIRTH_DATE, birthDate);
			mernisList.add(mernisMap);

			List  personList ;

			if (isForeign) {
				if (isBlueCard) {
					personList = blueCardQueryDP(mernisList);
					person =  (BluePerson)personList.get(0);
				}
				else {
					personList = mernisForeignQueryDP(mernisList);
					person = (ForeignPerson) personList.get(0);
				}
			}
			else {
				personList = mernisQueryDP(mernisList);
				person = (Person) personList.get(0);
			}

			if (null != person) {
				result = String.valueOf(person.getErrCode());
				callMernisLog(mernis, mbrId, msgOid, person, result, String.valueOf(person.getErrDesc()));
				logged = true;

				if (ERR_INVALID_MERNIS != person.getErrCode() && ERR_SUCCESS != person.getErrCode()) {

					if (ERR_SYSTEM == person.getErrCode())
						if (isBlueCard)
							throw new KSPException(ErrorConstants.TH993_errorCode, "İletilen kimlik mavi kartlı değildir.");
						else
							throw new KSPException(ErrorConstants.TM964_errorCode, "İletilen kimlik bilgisi MERNİS KPS sisteminde bulunamamıştır.");
					
					else if (person.getErrCode() != 5)
						throwMernisServiceException(person.getErrCode(), person.getErrDesc());
				}

				return person;

			}
			else {
				callMernisLog(mernis, mbrId, msgOid, null, result, null);
				logged = true;
				throw new KSPException(ErrorConstants.TM963_errorCode,
						"Kimlik Paylaşım Sistemine (MERNİS KPS) ulaşılamamaktadır. Daha sonra tekrar deneyiniz. ");
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			result = MernisUtil.handleKpsError(e.getMessage());
			if (!logged) {
				callMernisLog(mernis, mbrId, msgOid, person, result, null);
			}
			ExceptionHandler.throwException(e);
		}
		return null;
	}


	
	@SuppressWarnings("unchecked")
	public static BluePerson getMernisBluePerson(BigDecimal mernis, String birthDate, String mbrId, String msgOid) {
		BluePerson person = null;
		List<Map<String, String>> mernisList = new ArrayList<>();
		String result = AccountConstants.MERNIS_STAT_UNKNOWN;
		
		try {

			Map<String, String> mernisMap = new HashMap<>();
			mernisMap.put("NO", mernis.toPlainString());
			mernisMap.put(PARAM_KEY_BIRTH_DATE, birthDate);
	
			mernisList.add(mernisMap);

			// Sorgu
			List<BluePerson> personList = blueCardQueryDP(mernisList);
			if (!personList.isEmpty()) {
				person = (BluePerson) personList.get(0);
			}

			if (person != null) {
				result = String.valueOf(person.getErrCode());
			}

		} catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			result = MernisUtil.handleKpsError(e.getMessage());
		} finally {
			callMernisLog(mernis, mbrId, msgOid, person, result,
							person != null ? String.valueOf(person.getErrDesc() == null ? "" : person.getErrDesc())
											: "");
		}

		return person;
	}
	
	public static ForeignPerson getMernisForeignPerson(BigDecimal mernis, String birthDate, String mbrId, String msgOid) 
	{
		ForeignPerson person = null;
		List<Map<String, String>> mernisList = new ArrayList<>();
		String result = AccountConstants.MERNIS_STAT_UNKNOWN;

		try {
			Map<String, String> mernisMap = new HashMap<>();

			mernisMap.put("NO", mernis.toPlainString());
			mernisMap.put(PARAM_KEY_BIRTH_DATE, birthDate);
			mernisList.add(mernisMap);

			List personList = mernisForeignQueryDP(mernisList);
			person = (ForeignPerson) personList.get(0);

			if (null != person)
				result = String.valueOf(person.getErrCode());
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			result = MernisUtil.handleKpsError(e.getMessage());
		} finally {
			callMernisLog(mernis, mbrId, msgOid, person, result,
							person != null ? String.valueOf(person.getErrDesc() == null ? "" : person.getErrDesc())
											: "");
		}
		return person;
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public static List getMernisPerson(Hashtable mernisHash) {
		String result = AccountConstants.MERNIS_STAT_UNKNOWN;
		String mbrId = "";
		String msgIdOid = "";
		String mernis = "";
		List personList = null;
		try {	
			List<Map<String, String>> mernisList = new ArrayList<>();
			String operationType = "";
			Enumeration enumMernis = mernisHash.elements();
			while (enumMernis.hasMoreElements()) {
				Object element = enumMernis.nextElement();
				
				BigDecimal invMernis = null;
				String birthDate = null;
				
				if (element instanceof TempInvestor) {
					invMernis = ((TempInvestor) element).getMernis();
					birthDate = ((TempInvestor) element).getBirthDate();
					if (StringUtils.isEmpty(operationType))
						operationType = AccountConstants.ACC_LOG_OP_TH14;
					mbrId = ((TempInvestor) element).getAccMbr().getMbrId();
				}
				else if (element instanceof InvestorUpdate) {
					invMernis = ((InvestorUpdate) element).getMernis();
					
					if (StringUtils.isNotBlank(((InvestorUpdate) element).getNewBirthDate())) {
					    birthDate = ((InvestorUpdate) element).getNewBirthDate();
					} else if (StringUtils.isNotBlank(((InvestorUpdate) element).getOldBirthDate())) {
					    birthDate = ((InvestorUpdate) element).getOldBirthDate();
					}
					
					
					if (StringUtils.isEmpty(operationType))
						operationType = AccountConstants.INV_LOG_OP_TH40;
					mbrId = ((InvestorUpdate) element).getMbrIdOid().getMbrId();
				}

				if (invMernis != null && !MernisUtil.checkMernisLogQueryCount(invMernis, mbrId)) {

					Map<String, String> mernisMap = new HashMap<>();
					mernisMap.put("NO", invMernis.toString());
					mernisMap.put(PARAM_KEY_BIRTH_DATE, birthDate);
					mernisList.add(mernisMap);
				}
			}
			if (!mernisList.isEmpty()) {
				personList = mernisQueryDP(mernisList);
				for (int i = 0; i < personList.size(); i++) {
	
					Person person = (Person) personList.get(i);
					result = String.valueOf(person.getErrCode());
					try {
						if (operationType.equals(AccountConstants.ACC_LOG_OP_TH14)) {
							TempInvestor tempInvestor = (TempInvestor) mernisHash.get(person.getMernis().toString());
							mbrId = tempInvestor.getAccMbr().getMbrId();
							msgIdOid = tempInvestor.getAccMbr().getMsgIdOid();
							mernis = tempInvestor.getMernis().toString();
						}
						else if (operationType.equals(AccountConstants.INV_LOG_OP_TH40)) {
							InvestorUpdate invUpdate = (InvestorUpdate) mernisHash.get(person.getMernis().toString());
							mbrId = invUpdate.getMbrIdOid().getMbrId();
							msgIdOid = invUpdate.getMsgIdOid();
							mernis = invUpdate.getMernis().toString();
						}
						else
							throw new IllegalStateException("Unexpected situation");
	
					}
					catch (Exception kspe) {
						MkkLogger.log(MkkLevel.WARN, null, kspe);
					}finally{
						callMernisLog(new BigDecimal(mernis), mbrId, msgIdOid, person, result, StringUtils.defaultString(person.getErrDesc()));
					}
				}
			}
		}
		catch (Exception e) {
			result = MernisUtil.handleKpsError(e.getMessage());
			MkkLogger.log(MkkLevel.FATAL, result, e);
		}
		return personList;
	}



	public static List getMernisPersonWithoutAccount(Hashtable mernisHash) {
		List personList = null;
		String result = AccountConstants.MERNIS_STAT_UNKNOWN;
		String mbrId = "";
		String msgIdOid = "";
		String mernis = "";
		try {
			List<Map<String, String>> mernisList = new ArrayList<>();
			String operationType = "";
			Enumeration enumMernis = mernisHash.elements();
			while (enumMernis.hasMoreElements()) {
				Object element = enumMernis.nextElement();
				BigDecimal invMernis = null;
				String localDate = null;
				if (element instanceof TempInvWithoutAccount) {
					invMernis = ((TempInvWithoutAccount) element).getMernis();
					localDate  =MKKDateTimeUtil.formatAsMKKDate(((TempInvWithoutAccount) element).getBirthDate());
					if (StringUtils.isEmpty(operationType))
						operationType = AccountConstants.ACC_LOG_OP_TH14;
				}
				if (invMernis != null) {
					Map<String, String> mernisMap = new HashMap<>();
					mernisMap.put("NO", invMernis.toString());
					mernisMap.put(PARAM_KEY_BIRTH_DATE, localDate);

					mernisList.add(mernisMap);					
				}
			}
			personList = mernisQueryDP(mernisList);
			
			for (int i = 0; i < personList.size(); i++) {

				Person person = (Person) personList.get(i);
				result = String.valueOf(person.getErrCode());
				try {
					if (operationType.equals(AccountConstants.ACC_LOG_OP_TH14)) {
						TempInvWithoutAccount tempInvestor = (TempInvWithoutAccount) mernisHash.get(person.getMernis().toString());
						mbrId = tempInvestor.getMember().getMbrId();
						msgIdOid = tempInvestor.getEntryMsgIdOid();
						mernis = tempInvestor.getMernis().toString();
					}					
				}
				catch (Exception kspe) {
					MkkLogger.log(MkkLevel.WARN, null, kspe);
				}finally{
					// Yapilan sorgu sonucunun MKS tarafinda loglanmasi
					callMernisLog(new BigDecimal(mernis), mbrId, msgIdOid, person, result, StringUtils.defaultString(person.getErrDesc()));
				}
			}
		}
		catch (Exception e) {
			result = MernisUtil.handleKpsError(e.getMessage());
			MkkLogger.log(MkkLevel.FATAL, result, e);
		}
		return personList;
	}

	@SuppressWarnings("unchecked")
	public static int getMernisLogQueryCount(BigDecimal mernis, String queryType, String mbrId) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String platform = ConfigurationFacade.getInstance().getProperty("mernisQueryEnvironment", "Unknown");
			MkkLogger.log(MkkLevel.INFO, "getMernisLogQueryCount >> platform: " + platform);
			Query<Long> query = session.createQuery("select count(*) from MernisInquiryLog mernisLog where " +
			        "mernisLog.mernis = :mernis and  mernisLog.opDate >= trunc(sysdate) "
			        + "and mernisLog.queryType = :queryType and mernisLog.medium = :platform and mernisLog.mbrId = :mbrId");
			query.setParameter("mernis", mernis);
			query.setParameter("queryType", queryType);
			query.setParameter("platform", platform.toUpperCase());
			query.setParameter("mbrId", mbrId);

			List<Long> list = query.list();
			return list.get(0).intValue();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return 0;
	}


	public static Mernis getMernis(BigDecimal mernis) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select mernis from Mernis mernis where " +
					"mernis.mernis = :mernis");
			query.setParameter("mernis", mernis);
			List list = query.list();
			if (list.size() > 0) {
				return (Mernis) list.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}
	
	public static Mernis getMernis(BigDecimal mernis,String birthDate) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
		
			Query<?> query = session.createQuery("select mernis from Mernis mernis where mernis.mernis = :mernis and mernis.birthDate=:birthDate ");
			query.setParameter("mernis", mernis);
			query.setParameter("birthDate", birthDate);
			List list = query.list();
			if (list.size() > 0) {
				return (Mernis) list.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	public static SP getMernisWaiting(SP spin) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		Iterator iter = null;
		try {
			session = HibernateUtil.getSession();
			String strSql = "select ti.accMbr.mbrId, count(ti.accMbr.mbrId) " +
					" from TempInvestor ti " +
					" where ti.invStat = 'MS' " +
					" and ti.accMbr.opStat = 'ON' " +
					" group by ti.accMbr.mbrId " +
					" order by ti.accMbr.mbrId ";
			Query<?> query = session.createQuery(strSql);
			iter = query.iterate();
			int iterCount = 0;
			while (iter.hasNext()) {
				Object[] row = (Object[]) iter.next();
				spOut.put("TABLE", iterCount, PARAM_KEY_MBR_ID, row[0].toString());
				spOut.put("TABLE", iterCount, "MERNIS_TOTAL", row[1].toString());
				iterCount++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(iter);

		}
		return spOut;
	}

	/**
	 * ACCOUNT_CREATE_MERNIS_INQUIRY_LOG
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CREATE_MERNIS_INQUIRY_LOG, queueName = "MERNIS_MALIYE_LOG_QUEUE")
	public SP createMernisInquryLog(SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			MernisInquiryLog mernisLog = new MernisInquiryLog();
			if (spIn.get(PARAM_KEY_MERNIS).toString().length() > 11)
				throw new KSPException(ErrorConstants.TM931_errorCode, "Mernis bilgisi 11 karakterden büyük olamaz.");
			else
				mernisLog.setMernis(spIn.get(PARAM_KEY_MERNIS).toBigDecimal());
			String platform = ConfigurationFacade.getInstance().getProperty("mernisQueryEnvironment", "Unknown");
			mernisLog.setMedium(platform.toUpperCase());
			mernisLog.setMsgIdOid(spIn.getAsString(PARAM_KEY_MSG_ID_OID));
			Date date = MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString());
			mernisLog.setOpDate(date);
			mernisLog.setMbrId(spIn.getAsString(PARAM_KEY_MBR_ID));
			if (spIn.getAsString("OP_STAT").length() > 25)
				throw new KSPException(ErrorConstants.TM932_errorCode, "Durum kodu bilgisi 25 karakterden büyük olamaz.");
			else
				mernisLog.setOpStat(spIn.getAsString("OP_STAT"));

			if (spIn.existsKey("ERROR_REASON")) {
				mernisLog.setErrorReason((spIn.getAsString("ERROR_REASON").length() > 250) ? spIn.getAsString("ERROR_REASON").substring(0, 249)
						: spIn.getAsString("ERROR_REASON"));
			}

			if (spIn.existsKey("ORDER_COUNT")) {
				mernisLog.setOrderCount(spIn.get("ORDER_COUNT").toInteger());
			}
			else {
				mernisLog.setOrderCount(1);
			}

			if (spIn.existsKey("QUERY_TYPE"))
				mernisLog.setQueryType(spIn.getAsString("QUERY_TYPE"));

			if (spIn.existsKey("QUERY_RESPONSE"))
				mernisLog.setQueryResponse(HibernateUtil.stringToClob(spIn.getAsString("QUERY_RESPONSE")));
			else {
				mernisLog.setQueryResponse(HibernateUtil.stringToClob(""));
			}

			session.save(mernisLog);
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
	 * <b>Servis adi: </b>ACCOUNT_VALIDATE_MERNIS_FROM_KPS Mernise sorgu yapan metodun dışarıdan erişimi için kullanılır.(PRT-12281)
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_VALIDATE_MERNIS_FROM_KPS)
	public static SP validateMernisFromKPS(SP spIn) throws KSPException {

		try {
			SP spOut = new SP();
			BigDecimal mernis = new BigDecimal(spIn.getAsString(PARAM_KEY_MERNIS));
			String birthDate = spIn.getAsStringNotFound(PARAM_KEY_BIRTH_DATE);

			String mbrId = spIn.existsKey(PARAM_KEY_MBR_ID) && spIn.getAsString(PARAM_KEY_MBR_ID).equals("0") ? KSPConstants.MKK_CODE : (spIn.existsKey(PARAM_KEY_MBR_ID) ? spIn.getAsString(PARAM_KEY_MBR_ID) : KSPConstants.MKK_CODE);
			String msgIdOid = spIn.existsKey(PARAM_KEY_MSG_ID_OID) ? spIn.getAsString(PARAM_KEY_MSG_ID_OID) : (spIn.existsKey(PARAM_KEY_MESSAGE_OID) ? spIn.getAsString(PARAM_KEY_MESSAGE_OID) : null);

			Person mernisPerson = null;

			boolean isBluePerson = false;
			if (spIn.existsAndNotBlank(PARAM_KEY_IS_BLUE_PERSON))
				isBluePerson = spIn.get(PARAM_KEY_IS_BLUE_PERSON).toBoolean();
			if (isBluePerson) {
				mernisPerson = getBlueMernisPerson(mernis,birthDate, mbrId, msgIdOid);
			}
			else {

				boolean yabanciMi = false;
				if (spIn.existsAndNotBlank(PARAM_KEY_IS_FOREIGN))
					yabanciMi = spIn.get(PARAM_KEY_IS_FOREIGN).toBoolean();

				mernisPerson = yabanciMi ? getMernisForeignPerson(mernis,birthDate, mbrId, msgIdOid) : getMernisPerson(mernis, birthDate, mbrId, msgIdOid);
			}

			if (null != mernisPerson && Person.ERR_SUCCESS == mernisPerson.getErrCode()) {
				// Save PersonInfo to MERNIS table
				savePersonInfo(mernisPerson);

				spOut.put(PARAM_KEY_NAME, mernisPerson.getFirstName());
				spOut.put(PARAM_KEY_LASTNAME, mernisPerson.getLastName());
				spOut.put(PARAM_KEY_BIRTH_DATE, mernisPerson.getBirthDate());
				spOut.put(PARAM_KEY_MOTHER_NAME, mernisPerson.getMotherName());
				spOut.put(PARAM_KEY_FATHER_NAME, mernisPerson.getFatherName());

				if (mernisPerson instanceof BluePerson)
					spOut.put(PARAM_KEY_MK_FLAG, MERNIS_IS_BLUE_PERSON);
				else
					spOut.put(PARAM_KEY_MK_FLAG, MERNIS_IS_NOT_BLUE_PERSON);

				spOut.put(PARAM_KEY_ONAY, true);
			}

			return spOut;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_VALIDATE_MERNIS_FROM_KPS_WITH_CACHE)
	public final static SP validateMernisFromKPSWithCache(SP spIn) throws KSPException {
		try {

			BigDecimal mernis = new BigDecimal(spIn.getAsString(PARAM_KEY_MERNIS));
			boolean birthDateRequired = Boolean.parseBoolean(CacheUtil
							.getGeneralParamByKeyCode("IS_BIRTH_DATE_REQUIRED_MERNIS_QUERY", "true").getKeyValue());
			String birthDate="";
			if (birthDateRequired) {
				birthDate = spIn.getAsStringNotFound(PARAM_KEY_BIRTH_DATE);
				if (birthDate.equals(""))
					throw new KSPException(ErrorConstants.DB059_errorCode,
									"Doğum tarihi bilgisinin gönderimi zorunludur.");
				MKKDateTimeUtil.parseMKKDateFormattedString(birthDate);
			}
			// First check cache
			Mernis mernisInfo = MernisUtil.getMernis(mernis, birthDate);
			if (mernisInfo != null) {

				SP spOut = new SP();
				spOut.put(PARAM_KEY_NAME, mernisInfo.getFirstName());
				spOut.put(PARAM_KEY_LASTNAME, mernisInfo.getLastName());
				spOut.put(PARAM_KEY_BIRTH_DATE, mernisInfo.getBirthDate());
				spOut.put(PARAM_KEY_MOTHER_NAME, mernisInfo.getMotherName());
				spOut.put(PARAM_KEY_FATHER_NAME, mernisInfo.getFatherName());
				
				if (mernisInfo.getMkFlag() == null || StringUtils.equals(mernisInfo.getMkFlag(), MERNIS_IS_NOT_BLUE_PERSON) )
					spOut.put(PARAM_KEY_MK_FLAG, MERNIS_IS_NOT_BLUE_PERSON);
				else
					spOut.put(PARAM_KEY_MK_FLAG, MERNIS_IS_BLUE_PERSON);

				spOut.put(PARAM_KEY_ONAY, true);

				return spOut;
			}

			// If not exists in cache, get from KPS (Online)
			spIn.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MERNIS_FROM_KPS);
			return ServiceExecuter.execute(spIn);
		}
		catch (ParseException e) {
			throw new KSPException(ErrorConstants.DB058_errorCode,
							"Doğum tarihi alanı geçerli formatta değildir.  format: yyyyMMdd", e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	public static boolean checkMernisQueryLogs(String tcKimlikNo) throws KSPException {
		boolean found = false;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select mil.mernis from MernisInquiryLog mil " +
					"where mil.mernis =:tcKimlikNo and " +
					"mil.opDate = to_date(:today,'YYYYMMDD')");
			query.setParameter("tcKimlikNo", new BigDecimal(tcKimlikNo));
			query.setParameter("today", new MKKDateTime(true).toDateString());
			if (!query.list().isEmpty())
				found = true;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return found;
	}

	private static final void callMernisLog(BigDecimal mernis, String mbrId, String msgOid, Person person, String result, String errorReason) {
		try {
			SP spin = new SP();
			spin.put(PARAM_KEY_MERNIS, mernis);
			spin.put(PARAM_KEY_MBR_ID, mbrId);
			spin.put(PARAM_KEY_MSG_ID_OID, msgOid);
			spin.put("QUERY_TYPE", SORGU_TIPI_MERNIS);
			if (person != null)
				spin.put("QUERY_RESPONSE", new Gson().toJson(person));
			spin.put("OP_STAT", result);
			spin.put("ERROR_REASON", errorReason == null ? "" : errorReason);
			spin.setServiceName(MksServiceEnum.ACCOUNT_CREATE_MERNIS_INQUIRY_LOG);
			ServiceExecuter.executeInQueueNewTx(spin, JMSConstants.WEBLOGIC_JMS_MERNIS_MALIYE_LOG_QUEUE);
		}
		catch (KSPException kspe) {
			MkkLogger.log(MkkLevel.WARN, null, kspe);
		}
	}

	private static final void callAdresLog(BigDecimal mernis, int orderCount, String mbrId, String msgOid, String response, String result, String errorReason) {
		try {
			SP spin = new SP();
			spin.put(PARAM_KEY_MERNIS, mernis);
			spin.put(PARAM_KEY_MBR_ID, mbrId);
			spin.put(PARAM_KEY_MSG_ID_OID, msgOid);
			spin.put("ORDER_COUNT", orderCount);
			spin.put("QUERY_RESPONSE", response);
			spin.put("QUERY_TYPE", SORGU_TIPI_ADRES);
			spin.put("OP_STAT", result);
			spin.put("ERROR_REASON", errorReason == null ? "" : errorReason);
			spin.setServiceName(MksServiceEnum.ACCOUNT_CREATE_MERNIS_INQUIRY_LOG);
			ServiceExecuter.executeInQueueNewTx(spin, JMSConstants.WEBLOGIC_JMS_MERNIS_MALIYE_LOG_QUEUE);
		}
		catch (KSPException kspe) {
			MkkLogger.log(MkkLevel.WARN, null, kspe);
		}
	}

	/**
	 * Mernis sorgusu
	 * 
	 * @param mernisList
	 * @return
	 * @throws KSPException
	 */
	public static List mernisQueryDP(List<Map<String, String>> mernisList) throws KSPException {
		SP reqSP = new SP();
		List list = new ArrayList();
		try {

			for (int k = 0; k < mernisList.size(); k++) {
				Map<String, String> personMap = mernisList.get(k);

				reqSP.put("MERNIS_LIST", k, "NO", personMap.get("NO"));
				reqSP.put("MERNIS_LIST", k, PARAM_KEY_BIRTH_DATE, personMap.get(PARAM_KEY_BIRTH_DATE));
			}

			reqSP.setServiceName(MksServiceEnum.OI_MERNIS_KPS_QUERY);

			SP retSP = ServiceExecuter.execute(reqSP);
			for (int i = 0; i < retSP.getSize("PERSON_LIST"); i++) {
				Person person = new Person();
				person.setBirthDate(retSP.getAsString("PERSON_LIST", i, PARAM_KEY_BIRTH_DATE));
				person.setBirthPlace(retSP.getAsString("PERSON_LIST", i, "BIRTH_PLACE"));
				person.setBloodType(retSP.getAsString("PERSON_LIST", i, "BLOOD_TYPE"));
				person.setDeathDate(retSP.getAsString("PERSON_LIST", i, "DEATH_DATE"));
				person.setDurum(retSP.getAsString("PERSON_LIST", i, "STATUS"));
				person.setErrCode(retSP.get("PERSON_LIST", i, "ERROR_CODE").toInteger());
				person.setErrDesc(retSP.getAsString("PERSON_LIST", i, "ERROR_DESC"));
				if (StringUtils.isEmpty(person.getFirstName()) && StringUtils.isEmpty(person.getLastName()) && person.getErrCode() == Person.ERR_SUCCESS) {
					if (retSP.existsAndNotEmpty("PERSON_LIST", i, "HATABILGISI_KOD")) {
						if (retSP.get("PERSON_LIST", i, "HATABILGISI_KOD").toInteger() != Person.ERR_SUCCESS) {
							person.setErrCode(retSP.get("PERSON_LIST", i, "HATABILGISI_KOD").toInteger());
							person.setErrDesc(retSP.getAsString("PERSON_LIST", i, "HATABILGISI_ACIKLAMA"));
						}
					}
				}
				
				person.setFatherName(retSP.getAsString("PERSON_LIST", i, PARAM_KEY_FATHER_NAME));
				person.setFirstName(retSP.getAsString("PERSON_LIST", i, "FIRST_NAME"));
				person.setGender(retSP.getAsString("PERSON_LIST", i, "GENDER"));
				person.setLastName(retSP.getAsString("PERSON_LIST", i, "LAST_NAME"));
				person.setMaritalStat(retSP.getAsString("PERSON_LIST", i, "MARITAL_STATUS"));
				person.setMernis(retSP.get("PERSON_LIST", i, PARAM_KEY_MERNIS).toLong());
				person.setMotherName(retSP.getAsString("PERSON_LIST", i, PARAM_KEY_MOTHER_NAME));
		
				person.setNufKayitIl(StringUtils.isNotBlank(retSP.getAsString("PERSON_LIST", i, "NUFUS_KAYIT_IL")) 
								? retSP.get("PERSON_LIST", i, "NUFUS_KAYIT_IL").toInteger() : 0);
				
				person.setFamilyRowNo(StringUtils.isNotBlank(retSP.getAsString("PERSON_LIST", i, "FAMILY_ROW_NO")) 
				? retSP.getAsString("PERSON_LIST", i, "FAMILY_ROW_NO"): "0");
				
				person.setNufKayitIlce(StringUtils.isNotBlank(retSP.getAsString("PERSON_LIST", i, "NUFUS_KAYIT_ILCE")) 
				? retSP.getAsString("PERSON_LIST", i, "NUFUS_KAYIT_ILCE"): "0");
				
				person.setRowNo(StringUtils.isNotBlank(retSP.getAsString("PERSON_LIST", i, "ROW_NO")) 
				? retSP.getAsString("PERSON_LIST", i, "ROW_NO"): "0");
				
				person.setVolumeNo(StringUtils.isNotBlank(retSP.getAsString("PERSON_LIST", i, "VOLUME_NO")) 
				? retSP.getAsString("PERSON_LIST", i, "VOLUME_NO"): "0");
				
				person.setNufKayitMahKoy(retSP.getAsString("PERSON_LIST", i, "NUFUS_KAYIT_MAH_KOY"));
				person.setReligion(retSP.getAsString("PERSON_LIST", i, "RELIGION"));
			
				
				try {
					person.setIdSerial(retSP.getAsString("PERSON_LIST", i, "ID_SERIAL"));
					person.setIdentityType(retSP.getAsString("PERSON_LIST", i, "IDENTITY_TYPE"));
				}
				catch (Exception ex) {
					MkkLogger.log(MkkLevel.WARN, Tools.stackTraceToString(ex));
					person.setIdSerial("");
					person.setIdentityType("");
				}
				list.add(i, person);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return list;
	}

	/**
	 * Yabacı Mernis sorgusu
	 * 
	 * @param mernisList
	 * @return
	 * @throws KSPException
	 */
	public static List mernisForeignQueryDP(List<Map<String, String>> mernisList) throws KSPException {
		SP reqSP = new SP();
		List list = new ArrayList();
		try {

			for (int k = 0; k < mernisList.size(); k++) {
				Map<String, String> personMap = mernisList.get(k);

				reqSP.put("MERNIS_LIST", k, "NO", personMap.get("NO"));
				reqSP.put("MERNIS_LIST", k, PARAM_KEY_BIRTH_DATE, personMap.get(PARAM_KEY_BIRTH_DATE));
			}

			reqSP.setServiceName(MksServiceEnum.OI_MERNIS_KPS_FOREIGN_QUERY);
			SP retSP = ServiceExecuter.execute(reqSP);

			for (int i = 0; i < retSP.getSize("PERSON_LIST"); i++) {
				ForeignPerson foreignPerson = new ForeignPerson();
				foreignPerson.setBirthDate(retSP.getAsString("PERSON_LIST", i, PARAM_KEY_BIRTH_DATE));
				foreignPerson.setBirthPlace(retSP.getAsString("PERSON_LIST", i, "BIRTH_PLACE"));
				foreignPerson.setDurum(retSP.getAsString("PERSON_LIST", i, "STATUS"));
				foreignPerson.setErrCode(retSP.get("PERSON_LIST", i, "ERROR_CODE").toInteger());
				foreignPerson.setErrDesc(retSP.getAsString("PERSON_LIST", i, "ERROR_DESC"));
				if (StringUtils.isEmpty(foreignPerson.getFirstName()) && StringUtils.isEmpty(foreignPerson.getLastName()) && foreignPerson.getErrCode() == Person.ERR_SUCCESS) {
					if (retSP.existsAndNotEmpty("PERSON_LIST", i, "HATABILGISI_KOD")) {
						if (retSP.get("PERSON_LIST", i, "HATABILGISI_KOD").toInteger() != Person.ERR_SUCCESS) {
							foreignPerson.setErrCode(retSP.get("PERSON_LIST", i, "HATABILGISI_KOD").toInteger());
							foreignPerson.setErrDesc(retSP.getAsString("PERSON_LIST", i, "HATABILGISI_ACIKLAMA"));
						}
					}
				}
				foreignPerson.setFatherName(retSP.getAsString("PERSON_LIST", i, PARAM_KEY_FATHER_NAME));
				foreignPerson.setFirstName(retSP.getAsString("PERSON_LIST", i, "FIRST_NAME"));
				foreignPerson.setGender(retSP.getAsString("PERSON_LIST", i, "GENDER"));
				foreignPerson.setLastName(retSP.getAsString("PERSON_LIST", i, "LAST_NAME"));
				foreignPerson.setMaritalStat(retSP.getAsString("PERSON_LIST", i, "MARITAL_STATUS"));
				foreignPerson.setMernis(retSP.get("PERSON_LIST", i, PARAM_KEY_MERNIS).toLong());
				foreignPerson.setMotherName(retSP.getAsString("PERSON_LIST", i, PARAM_KEY_MOTHER_NAME));
				foreignPerson.setNationalityCode(StringUtils.isNotEmpty(retSP.getAsString("PERSON_LIST", i, "NATION_CODE"))
						? retSP.get("PERSON_LIST", i, "NATION_CODE").toInteger()
						: 0);
				foreignPerson.setNationalityDesc(retSP.getAsString("PERSON_LIST", i, "NATION_DESC"));
				list.add(i, foreignPerson);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return list;
	}

	/**
	 * Mavi kart sorgusu
	 * 
	 * @param mernisList
	 * @return
	 * @throws KSPException
	 */	
	public static List blueCardQueryDP(List<Map<String, String>> mernisList) throws KSPException {
		SP reqSP = new SP();
		List<BluePerson> list = new ArrayList<>();
		try {

			for (int k = 0; k < mernisList.size(); k++) {
				Map<String, String> personMap = mernisList.get(k);

				reqSP.put("MERNIS_LIST", k, "NO", personMap.get("NO"));
				reqSP.put("MERNIS_LIST", k, PARAM_KEY_BIRTH_DATE, personMap.get(PARAM_KEY_BIRTH_DATE));
			}

			reqSP.setServiceName(MksServiceEnum.OI_BLUE_CARD_KPS_QUERY);
			SP retSP = ServiceExecuter.execute(reqSP);

			for (int i = 0; i < retSP.getSize("PERSON_LIST"); i++) {
				BluePerson bluePerson = new BluePerson();
				bluePerson.setBirthDate(retSP.getAsString("PERSON_LIST", i, PARAM_KEY_BIRTH_DATE));
				bluePerson.setBirthPlace(retSP.getAsString("PERSON_LIST", i, "BIRTH_PLACE"));
				bluePerson.setDurum(retSP.getAsString("PERSON_LIST", i, "STATUS"));
				bluePerson.setErrCode(retSP.get("PERSON_LIST", i, "ERROR_CODE").toInteger());
				bluePerson.setErrDesc(retSP.getAsString("PERSON_LIST", i, "ERROR_DESC"));

				if (StringUtils.isEmpty(bluePerson.getFirstName()) && StringUtils.isEmpty(bluePerson.getLastName())
								&& bluePerson.getErrCode() == Person.ERR_SUCCESS) {
					if (retSP.existsAndNotEmpty("PERSON_LIST", i, "HATABILGISI_KOD")) {
						if (retSP.get("PERSON_LIST", i, "HATABILGISI_KOD").toInteger() != Person.ERR_SUCCESS) {
							bluePerson.setErrCode(retSP.get("PERSON_LIST", i, "HATABILGISI_KOD").toInteger());
							bluePerson.setErrDesc(retSP.getAsString("PERSON_LIST", i, "HATABILGISI_ACIKLAMA"));
						}
					}
				}

				bluePerson.setFatherName(retSP.getAsString("PERSON_LIST", i, PARAM_KEY_FATHER_NAME));
				bluePerson.setFirstName(retSP.getAsString("PERSON_LIST", i, "FIRST_NAME"));
				bluePerson.setGender(retSP.getAsString("PERSON_LIST", i, "GENDER"));
				bluePerson.setLastName(retSP.getAsString("PERSON_LIST", i, "LAST_NAME"));
				bluePerson.setMaritalStat(retSP.getAsString("PERSON_LIST", i, "MARITAL_STATUS"));

				Map<String, String> personMap = mernisList.get(i);
				String no = personMap.get("NO");

				bluePerson.setMernis(!StringUtils.isBlank(retSP.get("PERSON_LIST", i, PARAM_KEY_MERNIS).toString())
								? retSP.get("PERSON_LIST", i, PARAM_KEY_MERNIS).toLong()
								: Long.valueOf(no));
				bluePerson.setMotherName(retSP.getAsString("PERSON_LIST", i, PARAM_KEY_MOTHER_NAME));
				bluePerson.setNationalityCode(StringUtils.isNotEmpty(retSP.getAsString("PERSON_LIST", i, "NATION_CODE"))
								? retSP.get("PERSON_LIST", i, "NATION_CODE").toInteger()
								: 0);
				bluePerson.setNationalityDesc(retSP.getAsString("PERSON_LIST", i, "NATION_DESC"));
				list.add(i, bluePerson);
			}
		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return list;
	}

	public static List<tr.com.mkk.kps.adres.KimlikNoileKisiAdresBilgileri> mernisKpsAdresSorguDP(String mbrId, String msgIdOid, String tckn, String birthDate ) throws KSPException {
		SP reqSP = new SP();
		List<tr.com.mkk.kps.adres.KimlikNoileKisiAdresBilgileri> list = null;
		String response = "";
		String errorReason = null;
		int errorCode = ERR_SUCCESS;

		try {

			reqSP.put("MERNIS_LIST", 0, "NO", tckn);
			reqSP.put("MERNIS_LIST", 0, PARAM_KEY_BIRTH_DATE, birthDate);

			reqSP.setServiceName(MksServiceEnum.OI_MERNIS_KPS_ADRES_SORGU);
			SP responseSP = ServiceExecuter.execute(reqSP);
			response = responseSP.getAsString("SOAP_RESPONSE");
			SorgulaResponse sorgulaResponse = XmlUtil.unmarshaller(tr.com.mkk.kps.adres.SorgulaResponse.class,
							response);

			if (sorgulaResponse.getSorgulaResult().getValue().getHataBilgisi() != null && !sorgulaResponse.getSorgulaResult().getValue().getHataBilgisi().isNil()) {
				errorReason = sorgulaResponse.getSorgulaResult().getValue().getHataBilgisi().getValue().getAciklama().getValue();
				errorCode = sorgulaResponse.getSorgulaResult().getValue().getHataBilgisi().getValue().getKod().getValue().intValue();
				throwMernisServiceException(errorCode, errorReason);
			}
			else {
				list = sorgulaResponse.getSorgulaResult().getValue().getSorguSonucu().getValue().getKimlikNoileKisiAdresBilgileri();
			}
			callAdresLog( new BigDecimal(0) , 1, mbrId, msgIdOid, response, String.valueOf(errorCode), errorReason);
		}
		catch (Exception e) {
			callAdresLog(new BigDecimal(0)  , 1, mbrId, msgIdOid, response, errorCode != ERR_SUCCESS ? String.valueOf(errorCode) : String.valueOf(ERR_SYSTEM), errorReason != null ? errorReason : e.getMessage());
			ExceptionHandler.throwException(e);
		}
		return list;
	}

	public static List<tr.com.mkk.kps.il.Il> mernisKpsIlSorguDP(String mbrId, String msgIdOid, String kod) throws KSPException {
		SP reqSP = new SP();
		List<tr.com.mkk.kps.il.Il> list = null;
		String response = "";
		String errorReason = null;
		int errorCode = ERR_SUCCESS;
		try {
			reqSP.put("KOD", kod);
			reqSP.setServiceName(MksServiceEnum.OI_MERNIS_KPS_IL_SORGU);
			SP responseSP = ServiceExecuter.execute(reqSP);
			response = responseSP.getAsString("SOAP_RESPONSE");
			tr.com.mkk.kps.il.ListeleResponse listeleResponse = XmlUtil.unmarshaller(tr.com.mkk.kps.il.ListeleResponse.class, response);

			if (listeleResponse.getListeleResult().getValue().getHataBilgisi() != null && !listeleResponse.getListeleResult().getValue().getHataBilgisi().isNil()) {
				errorReason = listeleResponse.getListeleResult().getValue().getHataBilgisi().getValue().getAciklama().getValue();
				errorCode = listeleResponse.getListeleResult().getValue().getHataBilgisi().getValue().getKod().getValue().intValue();
				throwMernisServiceException(errorCode, errorReason);
			}
			else {
				list = listeleResponse.getListeleResult().getValue().getSorguSonucu().getValue().getIl();
			}
			callAdresLog(new BigDecimal(0), 1, mbrId, msgIdOid, response, String.valueOf(errorCode), errorReason);
		}
		catch (Exception e) {
			callAdresLog(new BigDecimal(0), 1, mbrId, msgIdOid, response, errorCode != ERR_SUCCESS ? String.valueOf(errorCode) : String.valueOf(ERR_SYSTEM),
					errorReason != null ? errorReason : e.getMessage());
			ExceptionHandler.throwException(e);
		}
		return list;
	}

	public static List<tr.com.mkk.kps.ilce.Ilce> mernisKpsIlceSorguDP(String mbrId, String msgIdOid, String kod) throws KSPException {
		SP reqSP = new SP();
		List<tr.com.mkk.kps.ilce.Ilce> list = null;
		String response = "";

		String errorReason = null;
		int errorCode = ERR_SUCCESS;
		try {
			reqSP.put("KOD", kod);
			reqSP.setServiceName(MksServiceEnum.OI_MERNIS_KPS_ILCE_SORGU);
			SP responseSP = ServiceExecuter.execute(reqSP);
			response = responseSP.getAsString("SOAP_RESPONSE");
			tr.com.mkk.kps.ilce.ListeleResponse listeleResponse = XmlUtil.unmarshaller(tr.com.mkk.kps.ilce.ListeleResponse.class, response);

			if (listeleResponse.getListeleResult().getValue().getHataBilgisi() != null && !listeleResponse.getListeleResult().getValue().getHataBilgisi().isNil()) {
				errorReason = listeleResponse.getListeleResult().getValue().getHataBilgisi().getValue().getAciklama().getValue();
				errorCode = listeleResponse.getListeleResult().getValue().getHataBilgisi().getValue().getKod().getValue().intValue();
				throwMernisServiceException(errorCode, errorReason);
			}
			else {
				list = listeleResponse.getListeleResult().getValue().getSorguSonucu().getValue().getIlce();
			}
			callAdresLog(new BigDecimal(0), 1, mbrId, msgIdOid, response, String.valueOf(errorCode), errorReason);
		}
		catch (Exception e) {
			callAdresLog(new BigDecimal(0), 1, mbrId, msgIdOid, response, errorCode != ERR_SUCCESS ? String.valueOf(errorCode) : String.valueOf(ERR_SYSTEM),
					errorReason != null ? errorReason : e.getMessage());
			ExceptionHandler.throwException(e);
		}
		return list;
	}

	public static List<tr.com.mkk.kps.vatandas.degisen.VatandasDegisenBilgisi> getAddressChangeListFromMernis(String msgIdOid, List<String> mernisList, Date minDate) throws KSPException {
		String startDate = AccountConstants.START_DATE;
		if (minDate != null)
			startDate = MKKDateTimeUtil.formatAsMKKDateTimeWithT(minDate);

		return MernisUtil.mernisKpsVatandasDegisenSorguDP(KSPConstants.MKK_CODE,
				msgIdOid,
				mernisList,
				startDate,
				MKKDateTimeUtil.formatAsMKKDateTimeWithT(new MKKDateTime(true).getTime()),
				MernisConstants.CHANGE_TYPE_YERLESIMYERI, "0");
	}

	public static List<tr.com.mkk.kps.vatandas.degisen.VatandasDegisenBilgisi> getCitizenChangeListFromMernis(String msgIdOid, List<String> mernisList, Date minDate) throws KSPException {
		String startDate = AccountConstants.START_DATE;
		if (minDate != null)
			startDate = MKKDateTimeUtil.formatAsMKKDateTimeWithT(minDate);

		return MernisUtil.mernisKpsVatandasDegisenSorguDP(KSPConstants.MKK_CODE,
				msgIdOid,
				mernisList,
				startDate,
				MKKDateTimeUtil.formatAsMKKDateTimeWithT(new MKKDateTime(true).getTime()),
				MernisConstants.CHANGE_TYPE_KISIVEYERLESIMYERIVECUZDAN, "0");
	}

	public static boolean callMernisKpsVatandasDegisenSorguHasChangesForMernis(String msgIdOid, String mernis, Date minDate) throws KSPException {
		List<VatandasDegisenBilgisi> changeList = null;
		String startDate = AccountConstants.START_DATE;
		if (minDate != null)
			startDate = MKKDateTimeUtil.formatAsMKKDateTimeWithT(minDate);
		Date date = MKKDateTimeUtil.addDays(new MKKDateTime(true), -1).getTime();
		boolean hasChanges = false;
		List<String> mernisList = new ArrayList<String>();
		try {
			mernisList.add(mernis);
			changeList = MernisUtil.mernisKpsVatandasDegisenSorguDP(KSPConstants.MKK_CODE, msgIdOid, mernisList, startDate, MKKDateTimeUtil.formatAsMKKDateTimeWithT(date),
					KSPConstants.KIMLIK_DEGISIM_TURU_KISIVECUZDAN, "0");
			if (changeList.size() > 0)
				if (StringUtils.isNotEmpty(changeList.get(0).getDegisimTuru().toString()))
					hasChanges = true;
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "callMernisKpsVatandasDegisenSorguHasChangesForMernis >> error but ignored: " + e.getMessage());
		}
		return hasChanges;
	}

	// baslangicTarihi : 2018-02-14T00:00:00
	// bitisTarihi : 2018-02-14T00:00:00
	// degisimTuru : YERLESIMYERI, KISIBILGISI, KISIVEYERLESIMYERI, CUZDAN, YERLESIMYERIVECUZDAN, KISIVECUZDAN, KISIVEYERLESIMYERIVECUZDAN
	// sayfaAnahtari : 0,1,...
	// mernisList : mernisNo listesi
	public static List<tr.com.mkk.kps.vatandas.degisen.VatandasDegisenBilgisi> mernisKpsVatandasDegisenSorguDP(String mbrId, String msgIdOid, List<String> mernisList, String baslangicTarihi,
			String bitisTarihi, String degisimTuru,
			String sayfaAnahtari) throws KSPException {
		SP reqSP = new SP();
		List<tr.com.mkk.kps.vatandas.degisen.VatandasDegisenBilgisi> list = null;
		String response = "";
		String errorReason = null;
		int errorCode = ERR_SUCCESS;
		try {

			for (int k = 0; k < mernisList.size(); k++) {
				reqSP.put("MERNIS_LIST", k, "NO", (String) (mernisList.get(k)));
			}
			reqSP.put("BASLANGIC_TARIHI", baslangicTarihi);
			reqSP.put("BITIS_TARIHI", bitisTarihi);
			reqSP.put("DEGISIM_TURU", degisimTuru);
			reqSP.put("SAYFA_ANAHTARI", sayfaAnahtari);
			reqSP.setServiceName(MksServiceEnum.OI_MERNIS_KPS_VATANDAS_DEGISEN_SORGU);
			SP responseSP = ServiceExecuter.execute(reqSP);
			response = responseSP.getAsString("SOAP_RESPONSE");
			tr.com.mkk.kps.vatandas.degisen.SayfalaResponse sayfalaResponse = XmlUtil.unmarshaller(tr.com.mkk.kps.vatandas.degisen.SayfalaResponse.class, response);

			if (sayfalaResponse.getSayfalaResult().getValue().getHataBilgisi() != null && !sayfalaResponse.getSayfalaResult().getValue().getHataBilgisi().isNil()) {
				errorReason = sayfalaResponse.getSayfalaResult().getValue().getHataBilgisi().getValue().getAciklama().getValue();
				errorCode = sayfalaResponse.getSayfalaResult().getValue().getHataBilgisi().getValue().getKod().getValue().intValue();
				throwMernisServiceException(errorCode, errorReason);
			}
			else {
				list = sayfalaResponse.getSayfalaResult().getValue().getSorguSonucu().getValue().getSonuc().getValue().getVatandasDegisenBilgisi();
			}
			callAdresLog(mernisList.size() > 1 ? new BigDecimal(0) : new BigDecimal(mernisList.get(0)), mernisList.size(), mbrId, msgIdOid, response, String.valueOf(errorCode), errorReason);
		}
		catch (Exception e) {
			callAdresLog(mernisList.size() > 1 ? new BigDecimal(0) : new BigDecimal(mernisList.get(0)), mernisList.size(), mbrId, msgIdOid, response,
					errorCode != ERR_SUCCESS ? String.valueOf(errorCode) : String.valueOf(ERR_SYSTEM), errorReason != null ? errorReason : e.getMessage());
			ExceptionHandler.throwException(e);
		}
		return list;
	}

	public static ParametreBilgisi mernisKpsParametreSorguDP(String mbrId, String msgIdOid, String parametreAdi) throws KSPException {
		SP reqSP = new SP();
		ParametreBilgisi parametreBilgisi = null;
		String response = "";
		String errorReason = null;
		int errorCode = ERR_SUCCESS;
		try {
			reqSP.put("PARAMETRE_ADI", parametreAdi);
			reqSP.setServiceName(MksServiceEnum.OI_MERNIS_KPS_PARAMETRE_SORGU);
			SP responseSP = ServiceExecuter.execute(reqSP);
			response = responseSP.getAsString("SOAP_RESPONSE");
			tr.com.mkk.kps.parametre.SorgulaResponse sorgulaResponse = XmlUtil.unmarshaller(tr.com.mkk.kps.parametre.SorgulaResponse.class, response);

			if (sorgulaResponse.getSorgulaResult().getValue().getHataBilgisi() != null && !sorgulaResponse.getSorgulaResult().getValue().getHataBilgisi().isNil()) {
				errorReason = sorgulaResponse.getSorgulaResult().getValue().getHataBilgisi().getValue().getAciklama().getValue();
				errorCode = sorgulaResponse.getSorgulaResult().getValue().getHataBilgisi().getValue().getKod().getValue().intValue();
				throwMernisServiceException(errorCode, errorReason);
			}
			else {
				parametreBilgisi = sorgulaResponse.getSorgulaResult().getValue().getSorguSonucu().getValue();
			}
			callAdresLog(new BigDecimal(0), 1, mbrId, msgIdOid, response, String.valueOf(errorCode), errorReason);
		}
		catch (Exception e) {
			callAdresLog(new BigDecimal(0), 1, mbrId, msgIdOid, response, errorCode != ERR_SUCCESS ? String.valueOf(errorCode) : String.valueOf(ERR_SYSTEM),
					errorReason != null ? errorReason : e.getMessage());
			ExceptionHandler.throwException(e);
		}
		return parametreBilgisi;
	}

	public static String getJSonObjectAsString(JsonObject json, String fieldName) {
		return (json.get(fieldName) != null && !json.get(fieldName).isJsonNull()) ? json.get(fieldName).getAsString() : "";
	}

	/*
	 * TC kimlik no ile kişi bilgileri sorgulama KisiSorgulaTCKimlikNoServis(WS)
	 */

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.GET_MERNIS_INFO_FROM_KPS)
	public static SP mernisQueryDP(SP reqMernisList) throws KSPException {
		Person person = null;
		SP personSP = null;
		SP retSP = new SP();
		try {
			
			 List<Map<String, String>> mernisList = new ArrayList<>();

		     for(int i=0;i<reqMernisList.getSize("MERNIS_LIST_SERIAL");i++)
		     {
		    	 Map<String, String> personMap = new HashMap<>();
		    	 personMap.put("NO", reqMernisList.getAsString("MERNIS_LIST_SERIAL", i, "NO"));
		    	 personMap.put(PARAM_KEY_BIRTH_DATE,reqMernisList.getAsString("MERNIS_LIST_SERIAL", i, PARAM_KEY_BIRTH_DATE));
		    	 
		    	 mernisList.add(personMap);
		     }
		     List<Person> personList = mernisQueryDP(mernisList);
			//List personList = mernisQueryDP(Arrays.asList(StringUtils.split(reqMernisList.getAsString("MERNIS_LIST_SERIAL"), ",")));

			for (int i = 0; i < personList.size(); i++) {
				person =  personList.get(i);
				callMernisLog(BigDecimal.valueOf(person.getMernis()), KSPConstants.MKK_CODE, reqMernisList.getAsString(PARAM_KEY_MSG_ID_OID), person, String.valueOf(person.getErrCode()),
						String.valueOf(person.getErrDesc()));
				personSP = savePersonInfo(person);
				retSP.put("PERSON_LIST", i, "PERSON_SP", personSP);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return retSP;
	}

	public static SP savePersonInfo(Person mernisPerson) {
		SP spPerson = new SP();
		try {
			
			spPerson.put(PARAM_KEY_MERNIS, mernisPerson.getMernis().toString());
			spPerson.put("FIRST_NAME", mernisPerson.getFirstName());
			spPerson.put("LAST_NAME", mernisPerson.getLastName());
			spPerson.put(PARAM_KEY_BIRTH_DATE, mernisPerson.getBirthDate());
			spPerson.put(PARAM_KEY_FATHER_NAME, mernisPerson.getFatherName());
			spPerson.put(PARAM_KEY_MOTHER_NAME, mernisPerson.getMotherName());
			spPerson.put("BIRTH_PLACE", mernisPerson.getBirthPlace());
			spPerson.put("GENDER", mernisPerson.getGender());
			spPerson.put("FAMILY_ROW_NO", mernisPerson.getFamilyRowNo());
			spPerson.put("ROW_NO", mernisPerson.getRowNo());
			spPerson.put("VOLUME_NO", mernisPerson.getVolumeNo());
			spPerson.put("MARITAL_STAT", mernisPerson.getMaritalStat());
			spPerson.put("NUF_KAYIT_IL", mernisPerson.getNufKayitIl());
			spPerson.put("NUF_KAYIT_ILCE", mernisPerson.getNufKayitIlce());
			spPerson.put("NUF_KAYIT_MAH_KOY", mernisPerson.getNufKayitMahKoy());
			spPerson.put("RELIGION", mernisPerson.getReligion());
			spPerson.put("IDENTITY_TYPE", mernisPerson.getIdentityType());
			spPerson.put("ID_SERIAL", mernisPerson.getIdSerial());

			if (mernisPerson instanceof ForeignPerson) {
				ForeignPerson foreignPerson = (ForeignPerson) mernisPerson;
				spPerson.put("NATIONALITY_DESC", foreignPerson.getNationalityDesc());
				spPerson.put("NATIONALITY_CODE", foreignPerson.getNationalityCode());
			}

			if (mernisPerson instanceof BluePerson) {
				BluePerson bluePerson = (BluePerson) mernisPerson;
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
		
		return spPerson;
	}

	@SuppressWarnings("unchecked")
	public static boolean checkMernisLogQueryCount(BigDecimal mernis, String mbrId) throws KSPException {
		int tcknQueryCount = MernisUtil.getMernisLogQueryCount(mernis, "1", mbrId);
		int totalMernisQueryNumber = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("MERNIS_TOTAL_QUERY_NUMBER", "10").getKeyValue());
		if (tcknQueryCount >= totalMernisQueryNumber) {

			Iterator<TempInvestor> iterTempInv = null;
			Session session = null;
			try {
				session = HibernateUtil.getSession();

				Query<TempInvestor> query = session.createQuery("select tempInv from TempInvestor as tempInv where tempInv.invStat =:invStat and tempInv.mernis =:mernis");
				query.setParameter("invStat", KSPConstants.MERNIS_SORULACAK);
				query.setParameter("mernis", mernis);

				iterTempInv = query.iterate();
				if (iterTempInv.hasNext()) {
					TempInvestor tempInvestor = iterTempInv.next();
					TempAccsInMbr tempAccsInMbr = tempInvestor.getAccMbr();
					tempAccsInMbr.setOpStat(KSPConstants.ESLESME_DUZELTILECEK);
					tempInvestor.setInvStat(KSPConstants.MERNIS_RED);
					tempInvestor.setMernisStatReason("Bu TCKN için günlük sorgulanabilen değer sayısı aşılmıştır.");
					session.update(tempInvestor);
					session.update(tempAccsInMbr);
					session.flush();
				}


				SP spIn = new SP();
				spIn.put("PURPOSE", AccountConstants.PURPOSE_NOTIFY_TOTAL_MERNIS_QUERY);
				spIn.put("TYPE", KSPConstants.HESAP);
				spIn.put("ERROR_CODE", ErrorConstants.TH010_errorCode);
				spIn.put("ORDER_INDEX", "1");
				spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
				ServiceExecuter.executeInNewTx(spIn);
			}
			catch (Exception e) {
				ExceptionHandler.throwException(e);
			}
			finally {
				HibernateUtil.closeIterator(iterTempInv);
			}

			return true;
		}

		else
			return false;
	}
	
	/**
	 * 
	 * @param spIn
	 * @param t
	 * @param executeInNewTx
	 * @throws KSPException
	 */
	public static void makeNotification(SP spIn, String orderIndex, Throwable t, boolean executeInNewTx) throws KSPException {
		String errorCode = ErrorConstants._0000_errorCode;
		if (t != null) {
			errorCode = new KSPException(t).getCode();
			spIn.put("EXCEPTION_DETAIL", t.getMessage());
		}

		spIn.put("ERROR_CODE", errorCode);
		spIn.put("ORDER_INDEX", orderIndex != null ? orderIndex : "1");
		spIn.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);

		if (executeInNewTx)
			ServiceExecuter.executeInNewTx(spIn);
		else
			ServiceExecuter.execute(spIn);
	}
	
	public static String handleKpsError(String errorDesc)
	{
		return StringUtils.contains(errorDesc, AccountConstants.HATALI_TCKN) || StringUtils.contains(errorDesc, AccountConstants.BILINMEYEN_HATA_TCKN) 
				? new KSPException(ErrorConstants.TM798_errorCode, "Kimlik No hatası: {0}", new String[] {AccountConstants.HATALI_TCKN}).getMessage() 
						: AccountConstants.MERNIS_STAT_KPS_ERROR;
	}
	
	private static void throwMernisServiceException(int errorCode, String errorDesc) throws KSPException {
		throw new KSPException(ErrorConstants.TH200_errorCode, String.format(TH200_DYNAMIC_ERROR_DESC, errorCode, errorDesc), new String[] { String.valueOf(errorCode), errorDesc });
	}
}