/*
 * Created on 02.Haz.2004
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.orm.CACertificate;
import tr.com.mkk.ksp.accesscontrol.orm.MKKCertificate;
import tr.com.mkk.ksp.common.SignUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * YT30 Sertifika Yükleme Ekranı
 * 
 * @author bsavurur, surav, cparlak
 *
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class YT30AU extends AuroraScreenUI {

	private static final String LOAD_TYPE = "LOAD_TYPE";
	private static final String LOAD_TYPE_CA = "CA";

	// Service Name : MKK_YT30_LOAD_CERTIFICATE
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT30_LOAD_CERTIFICATE)
 public static CSBag loadCertificate(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {

			String purpose = AccessControlConstants.PURPOSE_LOAD_CERTIFICATE;
			MksServiceEnum serviceName = MksServiceEnum.ACCESS_CONTROL_LOAD_CERTIFICATE;

			if (inBag.get(LOAD_TYPE).toString().equals(LOAD_TYPE_CA)) {
				purpose = AccessControlConstants.PURPOSE_LOAD_CA_CERTIFICATE;
				serviceName = MksServiceEnum.ACCESS_CONTROL_LOAD_CA_CERTIFICATE;
			}
			

			SP spin = new SP();
			spin.putAll(createMessage(inBag, KSPConstants.YETKI, purpose));
			spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, 1);
			spin.put("CERTIFICATE", inBag.get("CERTIFICATE").toString());
			spin.put("MBR_USERCODE_OID", inBag.get("MBR_USERCODE_OID").toString());



			spin.setServiceName(serviceName);
			ServiceExecuter.executeInNewTx(spin);

			createScreenMessage(outBag, "İşleminiz başarı ile gerçekleştirildi");

			makeNotification(spin, ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE, "0", true);

			// For server side verification
			SignUtil.sendResetSignUtilMessage();

			// For client side verification
			if (inBag.get(LOAD_TYPE).toString().equals(LOAD_TYPE_CA))
				CacheUtil.reLoadAuroraReferenceDataCache(new SP().put(KSPParameterConstants.PARAM_KEY_CACHE_NAME, BaseConstants.REF_DATA_KEY_SIGN_CACERTIFICATE));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// Service Name : MKK_YT30_DELETE_CA_CERTIFICATE
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT30_DELETE_CA_CERTIFICATE)
 public static CSBag deleteCACertificate(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		SP spin = new SP();
		try {
			int orderIndex = 1;
			SP spout = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_DELETE_CA_CERTIFICATE);
			spin.putAll(spout);
			boolean isSelected = false;
			for (int i = 0; i < inBag.getSize("CERT_TABLE"); i++) {
				if (inBag.get("CERT_TABLE", i, "SELECT").toString().equals("1")) {
					if (inBag.get("CERT_TABLE", i, "CERT_REF_NO") == null || inBag.get("CERT_TABLE", i, "CERT_REF_NO").toString().equals(""))
						throw new KSPException(ErrorConstants.TM193_errorCode, "");

					isSelected = true;
					spin.put("REF_NO", inBag.get("CERT_TABLE", i, "CERT_REF_NO").toString());
					spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, orderIndex);
					spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_DELETE_CA_CERTIFICATE);
					ServiceExecuter.executeInNewTx(spin);
					orderIndex++;
				}
			}
			if (!isSelected)
				ExceptionHandler.throwCSException("En az bir mesajı ekranın sol tarafından işaretleyiniz...");

			// For server side verification
			SignUtil.sendResetSignUtilMessage();

			// For client side verification
			CacheUtil.reLoadAuroraReferenceDataCache(new SP().put(KSPParameterConstants.PARAM_KEY_CACHE_NAME, BaseConstants.REF_DATA_KEY_SIGN_CACERTIFICATE));

			createScreenMessage(outBag, "İşleminiz başarı ile gerçekleştirildi");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	// Service Name : MKK_YT30_LOAD_CA_CERTIFICATE
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT30_SEARCH_CA_CERTIFICATE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT30_SEARCH_CA_CERTIFICATE)
 public static CSBag loadCACertificate(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			String certOwner = "";
			if (!inBag.get("CERT_OWNER").toString().equals(""))
				certOwner = inBag.get("CERT_OWNER").toString();

			Query<CACertificate> query = session.createQuery("select cert from CACertificate as cert where cert.certOwner like :certOwner");
			query.setParameter("certOwner", certOwner + "%");
			List<CACertificate> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				CACertificate cert = list.get(i);
				outBag.put("TABLE", i, "CERT_REF_NO", cert.getRefNo().toString());
				outBag.put("TABLE", i, "CERT_OWNER", cert.getCertOwner());
				outBag.put("TABLE", i, "VALID_FROM", MKKDateTimeUtil.formatAsDateWithHourMinute(cert.getValidFrom()));
				outBag.put("TABLE", i, "VALID_TO", MKKDateTimeUtil.formatAsDateWithHourMinute(cert.getValidTo()));
				HibernateUtil.evict(cert);
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT30_SEARCH_CERTIFICATE, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT30_SEARCH_CERTIFICATE)
	public static CSBag searchCertificate(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		Session session = null;
		String serialNo = "";

		try {
			session = HibernateUtil.getSession();

			if (StringUtils.isEmpty(inBag.get("CERT_SERIAL_NO").toString())) {
				ExceptionHandler.throwCSException("Seri numarası boş geçilemez.");
			}
			else {
				serialNo = inBag.get("CERT_SERIAL_NO").toString();
			}

			Query<MKKCertificate> query = session.createQuery("select cert from  MKKCertificate cert where cert.serialNo = :serialNo");
			query.setParameter("serialNo", serialNo);

			List<MKKCertificate> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				MKKCertificate cert = list.get(i);
				outBag.put("TABLE", i, "CERT_SERIALNO", cert.getSerialNo());
				outBag.put("TABLE", i, "TITLE", cert.getUnvan());
				outBag.put("TABLE", i, "COMPANY_NAME", cert.getKurumAdi());
				outBag.put("TABLE", i, "VALID_FROM", MKKDateTimeUtil.formatAsDateWithHourMinute(cert.getValidFrom()));
				outBag.put("TABLE", i, "VALID_TO", MKKDateTimeUtil.formatAsDateWithHourMinute(cert.getValidTo()));
				outBag.put("TABLE", i, "ISSUER_DN", cert.getIssuerDn());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT30_DELETE_CERTIFICATE)
	public static CSBag deleteCertificate(CSBag inBag) throws CSException, KSPException {
		CSBag outBag = new CSBag();
		SP spin = new SP();
		try {
			int orderIndex = 1;
			SP spout = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_DELETE_CERTIFICATE);
			spin.putAll(spout);
			boolean isSelected = false;
			for (int i = 0; i < inBag.getSize("CERT_TABLE"); i++) {
				if (inBag.get("CERT_TABLE", i, "SELECT").toString().equals("1")) {

					if (inBag.get("CERT_TABLE", i, "CERT_SERIALNO") == null || inBag.get("CERT_TABLE", i, "CERT_SERIALNO").toString().equals("")) {
						throw new KSPException(ErrorConstants.TM193_errorCode, "");
					}

					isSelected = true;

					spin.put("CERT_SERIALNO", inBag.get("CERT_TABLE", i, "CERT_SERIALNO").toString());

					if (inBag.get("CERT_TABLE", i, "ISSUER_DN") != null || !inBag.get("CERT_TABLE", i, "ISSUER_DN").toString().equals("")) {
						spin.put("ISSUER_DN", inBag.get("CERT_TABLE", i, "ISSUER_DN").toString());
					}

					spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, orderIndex);
					spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_DELETE_CERTIFICATE);
					ServiceExecuter.executeInNewTx(spin);
					orderIndex++;
				}
			}
			if (!isSelected)
				ExceptionHandler.throwCSException("En az bir mesajı ekranın sol tarafından işaretleyiniz...");

			// For server side verification
			SignUtil.sendResetSignUtilMessage();

			// For client side verification
			CacheUtil.reLoadAuroraReferenceDataCache(new SP().put(KSPParameterConstants.PARAM_KEY_CACHE_NAME, BaseConstants.REF_DATA_KEY_SIGN_CACERTIFICATE));

			createScreenMessage(outBag, "İşleminiz başarı ile gerçekleştirildi");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT30_CONTROL_LOAD_CERTIFICATE)
	public static CSBag controlLoadCertificate(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String result = "0";
		try {
			String mbrUserCode = inBag.get("MBR_USERCODE").toString();
			if (StringUtils.isNotBlank(mbrUserCode)) {
				String firstTwoCharacter = mbrUserCode.substring(0, 2);
				if (!firstTwoCharacter.equals("99")) {
					result = "1";
					outBag.put("TEXT", "Seçilen kullanıcı tipi Sunucu Sertifikası olmalıdır.  Devam etmek istiyor musunuz?");
				}
			}
			outBag.put("RESULT", result);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

}