package tr.com.mkk.ksp.accesscontrol;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_RC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_SIGN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PREPARATION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVED_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SIGN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VERSION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.CertificateRevLists;
import tr.com.mkk.ksp.accesscontrol.orm.MKKCertificate;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserCertificate;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserUpdateEntries;
import tr.com.mkk.ksp.accesscontrol.orm.OcspLogs;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.SignUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.smartcard.server.Response;
import tr.com.mkk.mks.smartcard.server.model.CertificateInfo;

@Component(name = MksComponent.AccessControl)
public class YT72 {

	/**
	 * ACCESS_CONTROL_YT72_CHECK_CERTS_BATCH_PROCESS
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_YT72_CHECK_CERTS_BATCH_PROCESS)
	public SP checkCertsFromRevLists(SP spIn) throws KSPException {

		Session session = null;
		List<?> activeUserList = null;
		try {

			session = HibernateUtil.getSession();
			MkkLogger.log(MkkLevel.INFO, "Getting Qualified Certificates..."); // Bir kullanıcı ile ilişkilendirilmiş, valid_to sahası bugunden buyuk, test kullanıcısı olmayan nitelikli sertifikalar
																				// sorgulanır.

			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("YT72_PACKAGE_SIZE", "20").getKeyValue());

			Query activeUsersQuery = session
					.createQuery("select cert.objid from MKKCertificate cert, MbrUserCertificate mucert where  cert.qualified=:qualified " +
							"and trunc(mucert.validTo)>to_date(:today, 'YYYYMMDD') and mucert.certificate.objid=cert.objid and mucert.mbrUser.ocspCheck='Y' and mucert.certificateStatus != :certStat and not (mucert.mbrUser.opStat=:opStat and mucert.mbrUser.opStatSubType in ('IA', 'SS', 'SB', 'SI', 'SA'))");
			activeUsersQuery.setParameter("qualified", AccessControlConstants.YES_FLAG);
			activeUsersQuery.setParameter("today", new MKKDateTime(true).toDateString());
			activeUsersQuery.setParameter("certStat", AccessControlConstants.CERT_PASSIVE);
			activeUsersQuery.setParameter("opStat", KSPConstants.ISLEM_YAPAMAZ);

			activeUsersQuery.setMaxResults(Integer.parseInt(spIn.getAsString("MAX_QUERY_COUNT")));
			activeUserList = activeUsersQuery.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, activeUserList.size());

			if (!activeUserList.isEmpty()) {
				SP spMsg = new SP();
				spMsg.put("SENDER", KSPConstants.MKK_BATCH_USER);
				spMsg.put("SENDER_MEMBER", KSPConstants.MKK_CODE);
				spMsg.put("PURPOSE", AccessControlConstants.PURPOSE_XB_ACCESS_CONTROL_YT72_CHECK_CERTS);
				spMsg.put("TYPE", KSPConstants.BATCH_MSG_TYPE);
				SP spRetMsg = callAccessControlProcessMessage(spMsg, AccessControlConstants.PURPOSE_XB_ACCESS_CONTROL_YT72_CHECK_CERTS, "");
				spIn.putAll(spRetMsg);

				PackageUtil.doObjidPackaging(activeUserList, packageSize, spIn, spRetMsg.getAsString("MSG_FUNCTION_OID"), JMSConstants.WEBLOGIC_JMS_ACCESSCONTROL_QUEUENAME,
						MksServiceEnum.ACCESS_CONTROL_YT72_CHECK_CERTS,
						MKKCertificate.class, true);
			}

			AccessControlUtil.call_NOTIFICATION(spIn, ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}

		return spIn;
	}

	/**
	 * ACCESS_CONTROL_YT72_CHECK_CERTS
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_YT72_CHECK_CERTS)
	public SP checkCerts(SP spIn) throws KSPException {
		SP spOut = new SP();
		List<String> certList = null;
		String logPrefix = "";
		try {
			String packageId = spIn.getAsString("PROCESS_PACKAGE_OID");
			logPrefix = "YT72 >> checkCerts >> MessageId: " + spIn.getAsString("MESSAGE_OID") + " PackageId: " + packageId + " >> ";
			try {
				certList = (List<String>) PackageUtil.getPackageContent(packageId);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, logPrefix + " : paket verisi alinamadi !!", e);
				spOut.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
				spOut.put("ERROR_CODE", ErrorConstants.PKG01_errorCode);
				return spOut;
			}

			SP executeSP = new SP();
			executeSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_YT72_CHECK_ONE_CERT);
			for (String certOid : certList) {
				try {
					executeSP.put(PARAM_KEY_OBJID, certOid);
					executeSP.put("FROM", "YT72");
					ServiceExecuter.executeInNewTx(executeSP);
				}
				catch (KSPException ex) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + " : işlem hatası!! OBJID: " + certOid, ex);
				}
			}
		}
		catch (Exception e) {
			throw new KSPException(e.getMessage());
		}

		return spOut;
	}

	/**
	 * ACCESS_CONTROL_YT72_CHECK_ONE_CERT
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_YT72_CHECK_ONE_CERT)
	public SP checkOneCerts(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		Date beginDate = new MKKDateTime().getDateTime();
		Date endDate = null;
		Response response;
		MKKCertificate userCert = null;
		String certSerialNo = "";
		try {

			session = HibernateUtil.getSession();

			userCert = session.get(MKKCertificate.class, spIn.getAsString(PARAM_KEY_OBJID));
			certSerialNo = userCert.getSerialNo();

			MkkLogger.log(MkkLevel.INFO,
					"OCSP >> Processing Qualified Certificate_oid [" + spIn.getAsString(PARAM_KEY_OBJID) + "] [" + userCert.getSerialNo() + "]" + " from: [" + spIn.getAsStringNotFound("FROM") + "]");

			HibernateUtil.evict(userCert);

			String certStr = HibernateUtil.clobToString(userCert.getCert());
			CertificateInfo certificateInfo = SignUtil.getInstance().getCertificateInfoFromCertificate(certStr);
			if (StringUtils.isBlank(certificateInfo.getOcspUrl())) {
				MkkLogger.log(MkkLevel.INFO, "OCSP url bos, islem yapilmadi. Sertifika Seri no : [" + certSerialNo + "]");
				return spOut;
			}

			response = SignUtil.getInstance().doOcspCheckFromCertificate(certStr);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "OCSP Kontrolü. Sertifika Seri no: [" + certSerialNo + "] ", e);
			return spOut;
		}


		try {
			endDate = new MKKDateTime().getDateTime();
			spOut.put("OCSP_RESPONSE", response.getResponseCode());

			if (response.isFailed()) {
				spIn.put("OCSP_RESPONSE_CODE", response.getResponseCode());

				logUnsuccessfulRequests(userCert.getObjid(), beginDate, endDate, response.getResponseCode());

				// Revoked sertifika ile ilgili güncellemeler yapılır
				if (response.isRevoked()) {
					if (StringUtils.equals("YT72", spIn.getAsStringNotFound("FROM")))
						processRevokedCert(certSerialNo, response.isOnHold(), response.getOcspRevocationDate(), userCert.getIssuerDn(), userCert.getObjid());
				}
				else {
					spOut.put("ACIKLAMA", "Ocsp sorgulaması sırasında hata oluşmuştur!");
					spOut.put("PURPOSE", AccessControlConstants.PURPOSE_YT72_WRONG_CERT_VERIFY_ERROR_NOTIF);
				}
			}
			else {
				spOut.put("SUCCEEDED", true);
				logUnsuccessfulRequests(userCert.getObjid(), beginDate, endDate, response.getResponseCode());

			}

			MkkLogger.log(MkkLevel.INFO, "OCSP Kontrolü. Sertifika Seri no : [" + certSerialNo + "], Durum : [" + response.getResponseCode() + "]");
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "OCSP Kontrolü. Sertifika Seri no : [" + certSerialNo + "], ", e);
			String exc = "";
			if (e.getMessage().length() > 400)
				exc = e.getMessage().substring(0, 400);
			else
				exc = e.getMessage();
			logUnsuccessfulRequests(userCert.getObjid(), beginDate, endDate, exc);
		}
		return spOut;
	}

	@SuppressWarnings("unchecked")
	public static void processRevokedCert(String serialNo, boolean isOnHold, Date revocationDate, String issuerDn, String certIdOid) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			CertificateRevLists certRevList = new CertificateRevLists();
			certRevList.setSerialNo(serialNo);
			certRevList.setRevocationDate(revocationDate);
			certRevList.setCertAuthority(issuerDn);
			session.saveOrUpdate(certRevList);

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select mbrUserCert ");
			queryBuilder.append("  from MbrUserCertificate mbrUserCert");
			queryBuilder.append(" where mbrUserCert.certificate.objid=:certIdOid");
			queryBuilder.append("   and mbrUserCert.certificateStatus != :certStat");
			Query<MbrUserCertificate> mbrUserCertQuery = session.createQuery(queryBuilder.toString());
			
			mbrUserCertQuery.setParameter("certIdOid", certIdOid);
			mbrUserCertQuery.setParameter("certStat", AccessControlConstants.CERT_PASSIVE);
			if (!mbrUserCertQuery.list().isEmpty()) {
				MbrUserCertificate mbrUserCert = mbrUserCertQuery.list().get(0);
				mbrUserCert.setValidTo(new MKKDateTime().getDateTime());
				// MBR_USER_UPDATE_ENTRIES tablosuna UPDATE tipinde, durumu ON
				// olan bir kayıt atılır.
				MbrUserUpdateEntries userUpEntry = new MbrUserUpdateEntries();
				userUpEntry.setCountryCodeOid(mbrUserCert.getMbrUser().getCountryCodeOid());
				userUpEntry.setDepartmentInfo(mbrUserCert.getMbrUser().getDepartmentInfo());
				userUpEntry.setEmail(mbrUserCert.getMbrUser().getEmail());
				userUpEntry.setFirstName(mbrUserCert.getMbrUser().getFirstName());
				userUpEntry.setLastName(mbrUserCert.getMbrUser().getLastName());
				userUpEntry.setMbrTitle(mbrUserCert.getMbrUser().getMbrTitle());
				userUpEntry.setMbrUserCodeOid(mbrUserCert.getMbrUser().getObjid());
				userUpEntry.setMbrIdOid(mbrUserCert.getMbrUser().getMbrIdOid());
				userUpEntry.setMbrUserType(mbrUserCert.getMbrUser().getMbrUserType());
				userUpEntry.setAgentTypeOid(mbrUserCert.getMbrUser().getAgentTypeOid());
				userUpEntry.setMernis(mbrUserCert.getMbrUser().getMernis());
				userUpEntry.setTel(mbrUserCert.getMbrUser().getTel());
				userUpEntry.setTitle(mbrUserCert.getMbrUser().getTitle());
				userUpEntry.setOpType(AccessControlConstants.OP_UPDATE);
				userUpEntry.setOpStat(AccessControlConstants.STATUS_APPROVE);
				userUpEntry.setMbrUserOpStat(AccessControlConstants.ISLEM_YAPAMAZ);
				userUpEntry.setPortalUser(mbrUserCert.getMbrUser().getPortalUser());
				if (isOnHold)
					userUpEntry.setMbrUserOpStatSubType(KSPConstants.SERTIFIKA_ASKIDA);
				else
					userUpEntry.setMbrUserOpStatSubType(KSPConstants.SERTIFIKA_IPTAL_EDILMIS);

				MbrUser user = null;
				SP userSP = new SP();
				userSP.put(PARAM_KEY_USER_CODE, KSPConstants.MKK_BATCH_USER);
				userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
				userSP = ServiceExecuter.execute(userSP);
				if (userSP.existsAndNotEmpty(PARAM_KEY_USER_OID))
					user = session.get(MbrUser.class, userSP.getAsString(PARAM_KEY_USER_OID));
				userUpEntry.setEntMbrUserCode(user);
				userUpEntry.setEntranceDate(new MKKDateTime(true).toDateString());
				userUpEntry.setEntranceTime(new MKKDateTime(false).toTimeString(":"));
				userUpEntry.setAppMbrUserCodeOid(userSP.getAsString(PARAM_KEY_USER_OID));
				userUpEntry.setApprovalDate(new MKKDateTime(true).toDateString());
				userUpEntry.setApprovalTime(new MKKDateTime(false).toTimeString(":"));
				userUpEntry.setEgksUser(mbrUserCert.getMbrUser().getEgksUser());
				session.saveOrUpdate(userUpEntry);
				session.flush();
				AccessControlUtil.mbrUserUpdateLogger(userUpEntry, mbrUserCert.getMbrUser(), "UPDATEUSER");
				// user certifikası pasif duruma cekilir.

				// MBR_USERS tablosunda Kullanıcı Durumu "İşlem Yapamaz" oarak
				// güncellenir.
				mbrUserCert.getMbrUser().setOpStat(AccessControlConstants.ISLEM_YAPAMAZ);
				if (isOnHold)
					mbrUserCert.getMbrUser().setOpStatSubType(KSPConstants.SERTIFIKA_ASKIDA);
				else
					mbrUserCert.getMbrUser().setOpStatSubType(KSPConstants.SERTIFIKA_IPTAL_EDILMIS);

				session.update(mbrUserCert);

				SP portalSp = new SP().setServiceName(MksServiceEnum.ACCESSCONTROL_MAKE_MBR_USER_NOTIF)
						.put("MBR_USERCODE", mbrUserCert.getMbrUser().getMbrUsercode()).put("OPSTAT", mbrUserCert.getMbrUser().getOpStat())
						.put("OPSTAT_SUBTYPE", mbrUserCert.getMbrUser().getOpStatSubType());
				ServiceExecuter.execute(portalSp);
			}
			session.flush();
		}
		catch (Exception e) {
			throw new KSPException(e.getMessage());
		}
	}
	
	/**
	 * @param 	certIdOid
	 * @param 	requestTime
	 * @param 	responseTime
	 * @param 	responseCode
	 * @throws 	KSPException
	 */
	private static void logUnsuccessfulRequests(String certIdOid, Date requestTime, Date responseTime, String responseCode) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			OcspLogs ocspLog = new OcspLogs();
			ocspLog.setCertIdOid(certIdOid);
			
			if (requestTime != null)
				ocspLog.setQuerySendTime(requestTime);
			if (responseTime != null)
				ocspLog.setQueryResponseTime(responseTime);

			ocspLog.setOcspResponse(responseCode);
			session.save(ocspLog);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	/**
	 * 
	 * @param 	spIn
	 * @param 	purpose
	 * @param 	senderReference
	 * @return
	 * @throws 	KSPException
	 */
	private static SP callAccessControlProcessMessage(SP spIn, String purpose, String senderReference) throws KSPException {
		SP message = new SP();
		SP spout;
		try {
			message.setServiceName(MksServiceEnum.ACCESS_CONTROL_PROCESS_MESSAGE);
			message.put(PARAM_KEY_RECEIVER, KSPConstants.MKK_CODE);
			message.put(PARAM_KEY_SENDER, spIn.get(PARAM_KEY_SENDER).toString());
			message.put(PARAM_KEY_SENDER_MEMBER, spIn.get(PARAM_KEY_SENDER_MEMBER).toString());
			// check the SmartCard ....

			if (spIn.existsAndNotBlank(PARAM_KEY_CORE_RC)) {
				// SmartCard present
				message.put(PARAM_KEY_XML, spIn.get(PARAM_KEY_CORE_RC).toString());
				message.put(PARAM_KEY_SIGN, spIn.get(PARAM_KEY_CORE_SIGN).toString());
			}
			else {
				// No Smartcard
				message.put(PARAM_KEY_XML, "No SmartCard is present");
				message.put(PARAM_KEY_SIGN, "");
			}
			message.put(PARAM_KEY_PREPARATION_DATE, new MKKDateTime(true).toDateString());
			message.put(PARAM_KEY_RECEIVED_DATE, new MKKDateTime(true).toDateString());
			message.put(PARAM_KEY_SENDER_REFERENCE, senderReference);
			message.put(PARAM_KEY_PURPOSE, purpose);
			message.put(PARAM_KEY_VERSION, KSPConstants.VERSION);
			message.put(PARAM_KEY_TYPE, spIn.getAsString(PARAM_KEY_TYPE));

			spout = ServiceExecuter.executeInNewTx(message);

			message.put(PARAM_KEY_MESSAGE_ID, spout.getAsString(PARAM_KEY_MESSAGE_ID));
			message.put(PARAM_KEY_MESSAGE_OID, spout.getAsString(PARAM_KEY_MESSAGE_OID));
			message.put(PARAM_KEY_SENDER_TYPE, spout.getAsString(PARAM_KEY_SENDER_TYPE));
			message.put(PARAM_KEY_MSG_FUNCTION_OID, spout.getAsString(PARAM_KEY_MSG_FUNCTION_OID));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return message;
	}

}