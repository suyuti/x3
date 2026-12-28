package tr.com.mkk.ksp.notification;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.RestClientUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * 
 * Yatırımcılara gönderilecek mks client tarafından girişi yapılmış duyuru datalarının mks servislerine düştüğü yer. Buradan ilgili datanın ulağa iletilmesi(json) sağlanmaktadır.
 * 
 * @author : G.GUNAY
 * @version 1.0
 * 
 *          Date : 18.02.2020
 * 
 */
@Component(name = MksComponent.Notification)
public class BS120 {

	private static final String ULAK_SEND_INVESTOR_ANNOUNCEMENT_URL_EMAIL = "ULAK_SEND_INVESTOR_ANNOUNCEMENT_URL_EMAIL";
	private static final String ULAK_SEND_INVESTOR_ANNOUNCEMENT_URL_SMS = "ULAK_SEND_INVESTOR_ANNOUNCEMENT_URL_SMS";
	private static final String ULAK_SEND_INVESTOR_ANNOUNCEMENT_URL_CONN_TIMEOUT = "ULAK_SEND_INVESTOR_ANNOUNCEMENT_URL_CONN_TIMEOUT";
	private static final String ULAK_SEND_INVESTOR_ANNOUNCEMENT_URL_READ_TIMEOUT = "ULAK_SEND_INVESTOR_ANNOUNCEMENT_URL_READ_TIMEOUT";

	/**
	 * 
	 * İlgili servisin json olarak ulak tarafındaki servisi çağırması ve post etmesi. Service Name : ULAK_SEND_INVESTOR_ANNOUNCEMENT_URL
	 * 
	 * @param spIn
	 * @return SP()
	 * @throws KSPException
	 * 
	 */
	@MksService(serviceName = MksServiceEnum.NOTIFICATION_SEND_INVESTOR_ANNOUNCEMENT_TO_ULAK)
	public SP sendInvestorAnnouncementToULAK(SP spIn) throws KSPException {

		try {
			HashMap<String, Object> requestMap = generateRequestMap(spIn);
			String investorAnnouncementServiceUrl = "";
			if (spIn.get("IS_EMAIL").toBoolean()) {
				investorAnnouncementServiceUrl = CacheUtil.getGeneralParamValue(ULAK_SEND_INVESTOR_ANNOUNCEMENT_URL_EMAIL, "https://ulakdev.mkk.com.tr/api/investor/announcement/email");
			}
			else if (spIn.get("IS_SMS").toBoolean()) {
				investorAnnouncementServiceUrl = CacheUtil.getGeneralParamValue(ULAK_SEND_INVESTOR_ANNOUNCEMENT_URL_SMS, "https://ulakdev.mkk.com.tr/api/investor/announcement/sms");
			}

			Integer investorAnnouncementServiceConnTimeout = Integer.valueOf(CacheUtil.getGeneralParamValue(ULAK_SEND_INVESTOR_ANNOUNCEMENT_URL_CONN_TIMEOUT, "10000"));
			Integer investorAnnouncementServiceReadTimeout = Integer.valueOf(CacheUtil.getGeneralParamValue(ULAK_SEND_INVESTOR_ANNOUNCEMENT_URL_READ_TIMEOUT, "20000"));
			RestClientUtil.callPostMethod(investorAnnouncementServiceUrl, investorAnnouncementServiceConnTimeout, investorAnnouncementServiceReadTimeout, requestMap);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * 
	 * Json için ilgili requestin oluşturulması ve bu aşamasındaki mks ekranlarından gelen datanın maplenmesi
	 * 
	 * @param spIn
	 * @return requestMap
	 * @throws KSPException
	 * 
	 */
	private static HashMap<String, Object> generateRequestMap(SP spIn) throws KSPException {

		HashMap<String, Object> requestMap = new HashMap<>();

		try {

			requestMap.put("announcementNo", spIn.getAsString("ANNOUNCEMENT_NO"));
			requestMap.put("announcementDate", new MKKDateTime(spIn.getAsString("ANNOUNCEMENT_DATE")).toFormatedString(MKKDateTimeFormat.Date_Slash));
			requestMap.put("subject", spIn.getAsString("SUBJECT"));
			requestMap.put("isSms", spIn.getAsString("IS_SMS"));
			requestMap.put("isEmail", spIn.getAsString("IS_EMAIL"));
			requestMap.put("messageContent", spIn.getAsString("MESSAGE_CONTENT"));
			requestMap.put("userName", spIn.getAsString("USER_NAME"));
			requestMap.put("investorAddressList", createInvestorAddressList(spIn));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return requestMap;
	}

	/**
	 * 
	 * Json için ilgili requestin oluşturulması aşamasındaki yatarımıncının iletişim bilgilerinin doldurulması.
	 * 
	 * @param spIn
	 * @return investorAddressList
	 * @throws KSPException
	 * @throws DaoException
	 * 
	 */
	@SuppressWarnings("unchecked")
	private static ArrayList<HashMap<String, Object>> createInvestorAddressList(SP spIn) throws DaoException, KSPException {

		ArrayList<HashMap<String, Object>> investorAddressList = new ArrayList<>();
		
		try {
			Session session = null;
			List<Object[]> queryResultList = null;
			String key = "";

			StringBuilder queryBuilder = new StringBuilder();

			queryBuilder.append("select ");

			if (spIn.get("IS_SMS").toBoolean()) {
				queryBuilder.append(" addrs.mobile, ");
				key = "mobilePhone";
			}
			else if (spIn.get("IS_EMAIL").toBoolean()) {
				queryBuilder.append(" addrs.email1, ");
				key = "emailAddress";
			}

			queryBuilder.append(" invs.registryNo ");
			queryBuilder.append("  from Address addrs, Investor invs, InvestorPasswordInfo invsp ");
			queryBuilder.append(" where invs.objid = invsp.registryNoOid  ");
			queryBuilder.append("   and invs.objid = addrs.registryNoOid");
			queryBuilder.append("   and addrs.addressClass = 'W'");
			queryBuilder.append("   and invs.invStat = 'Y'");
			queryBuilder.append("   and invsp.eyatirimciUser = 1");

			session = HibernateUtil.getSession();
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			queryResultList = query.list();

			if (queryResultList.isEmpty()) {
				throw new KSPException(ErrorConstants.BS118_errorCode, "Yatırımcıların Email ve Telefon Bilgisi bulunamadı.");
			}

			for (Object[] result : queryResultList) {
				HashMap<String, Object> addressMap = new HashMap<>();
				addressMap.put(key, result[0]);
				addressMap.put("registryNo", String.valueOf(result[1]));
				investorAddressList.add(addressMap);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return investorAddressList;
	}

}
