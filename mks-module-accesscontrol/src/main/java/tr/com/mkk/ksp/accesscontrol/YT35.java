package tr.com.mkk.ksp.accesscontrol;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MKKCertificate;
import tr.com.mkk.ksp.common.SignUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.smartcard.server.CrlInfo;

@Component(name = MksComponent.AccessControl)
public class YT35 {

	/**
	 * Periyodik islem : YT35 SERTIFIKA IPTAL LISTELERI KONTROLU Servis adi : ACCESS_CONTROL_CHECK_CERT_REV_LISTS Mesaj fonksiyonu : XB_YT35_CHECK_CERT_REV_LISTS
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_CHECK_CERT_REV_LISTS)
	public SP checkCertsFromRevLists(SP spin) throws KSPException {

		Map<String, Map<String, CrlInfo>> revokedCertMap = new HashMap<String, Map<String, CrlInfo>>();
		CrlInfo crlInfo;
		Session session = null;
		List<MKKCertificate> certList = null;

		try {
			Query serialNoQuery = null;

			session = HibernateUtil.getSession();
			Query urlQuery = session.createQuery("select distinct c.crlURL from MKKCertificate c where c.crlURL is not null and checkCrlURL = 1");
			List<?> urlList = urlQuery.list();
			spin.put(KSPConstants.JOB_QUERY_SIZE, urlList.size());

			for (int i = 0; i < urlList.size(); i++) {
				try {
					MkkLogger.log(MkkLevel.INFO, "İndirilecek crl: " + urlList.get(i).toString());
					revokedCertMap.put(urlList.get(i).toString(),
							SignUtil.getInstance().getRevokedCertificatesSerialNoMapByCrlUrl(urlList.get(i).toString()));
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, "Crl indirilemedi crl url: " + urlList.get(i).toString() + " yetkiliye mail atılacak", e);
					spin.put("URL_LIST", i, "URL_ADDRESS", urlList.get(i).toString());
					spin.put("URL_LIST", i, "EXCEPTION_DETAIL", e.toString());
					continue;
				}
			}

			serialNoQuery = session.createQuery("select cert from MKKCertificate cert, MbrUserCertificate mbrUserCert " +
					"where mbrUserCert.certificate.objid=cert.objid and cert.qualified=:yesFlag " +
					"and mbrUserCert.mbrUser.ocspCheck='Y' " +
					"and trunc(mbrUserCert.validTo)>to_date(:today, 'YYYYMMDD') " +
					"and mbrUserCert.certificateStatus != :certStat");
			serialNoQuery.setParameter("yesFlag", AccessControlConstants.YES_FLAG);
			serialNoQuery.setParameter("today", new MKKDateTime(true).toDateString());
			serialNoQuery.setParameter("certStat", AccessControlConstants.CERT_PASSIVE);
			certList = serialNoQuery.list();

			for (MKKCertificate userCert : certList) {
				Map<String, CrlInfo> serialNoMap = revokedCertMap.get(userCert.getCrlURL());
				if (serialNoMap != null) {
					crlInfo = serialNoMap.get(userCert.getSerialNo());
					if (crlInfo != null) {
						YT72.processRevokedCert(userCert.getSerialNo(), crlInfo.isOnHold(), crlInfo.getRevocationDate(), userCert.getIssuerDn(),
								userCert.getObjid());
					}
				}
			}
			if (spin.getSize("URL_LIST") > 0)
				AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants.YT101_errorCode, "Crl indirilemedi");

			AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spin;
	}
}