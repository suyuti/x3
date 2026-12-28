package tr.com.mkk.ksp.accesscontrol;

import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISSUER_DN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SERIAL_NO;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.CACertificate;
import tr.com.mkk.ksp.accesscontrol.orm.MKKCertificate;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserCertificate;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.SignUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CountryModel;
import tr.com.mkk.ksp.core.util.XmlUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.smartcard.server.model.CertificateInfo;

@Component(name = MksComponent.AccessControl)
public class YT30 {

	private static final String DOCTYPE = "!DOCTYPE";

	/**
	 * <b>Servis adi: </b>adi:ACCESS_CONTROL_LOAD_CERTIFICATE <br>
	 * <b>Amac: </b>Kullanıcı Sertifikasınıyükler.
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_LOAD_CERTIFICATE)
	public SP loadCertificate(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		CACertificate issuerCert = null;
		String mbrUserCodeOid = "";
		String mbrUserCode = "";

		try {
			MkkLogger.log(MkkLevel.INFO, "loadCertificate => Start");

			String certificate = spin.getAsString("CERTIFICATE");

			MkkLogger.log(MkkLevel.INFO, "certificate => " + certificate);

			if (certificate.contains(DOCTYPE))
				throw new KSPException("Doctype kullanımına izin verilmemektedir!");

			Document document = XmlUtil.getDocumentWithParser(new ByteArrayInputStream(certificate.getBytes(StandardCharsets.UTF_8)));
			
			if (!document.getXmlEncoding().equalsIgnoreCase(KSPConstants.ENCODING_UTF8))
				document = XmlUtil.getDocumentWithParser(new ByteArrayInputStream(certificate.getBytes(document.getXmlEncoding())));

			Element element = null;
			NodeList nodes = document.getElementsByTagName("User");

			session = HibernateUtil.getSession();
			if(spin.existsKey("IS_ONLINE")) {
				mbrUserCode = spin.getAsString("MBR_USER_CODE");
				Query<MbrUser> query = session.createQuery("select user from MbrUser as user where user.mbrUsercode =:mbrUsercode");
				query.setParameter("mbrUsercode", mbrUserCode);
				List<MbrUser> list = query.list();
				if (!list.isEmpty()) {
					MbrUser mbrUser = list.get(0);
					mbrUserCodeOid = mbrUser.getObjid();
				}
				else {
					throw new KSPException(ErrorConstants.MY12_errorCode, "Kullanıcı kodu bulunamadı.");
				}
			}else {
				mbrUserCodeOid = spin.getAsString("MBR_USERCODE_OID");				
			}

			for (int i = 0; i < nodes.getLength(); ++i) {
				element = (Element) nodes.item(i);
				Element certElement = (Element) element.getElementsByTagName("Cert").item(0);
				if (certElement == null) {
					certElement = (Element) element.getElementsByTagName("CERT").item(0);
				}

				// View the certificate as X509Certificate

				String certStr = SignUtil.getInstance().addBeginEndToCertificate(certElement.getFirstChild().getNodeValue());
				CertificateInfo certInfo = SignUtil.getInstance().getCertificateInfoFromCertificate(certStr);

				MKKCertificate certExists = getCertificate(certInfo.getSerialNo(), certInfo.getIssuerDn());
				if (certExists != null)
					throw new KSPException(ErrorConstants.TM01_errorCode, "Sertifika daha önce tanımlanmamış olmalıdır");

				String isim = "";
				Element xmlIsim = (Element) element.getElementsByTagName("ISIM").item(0);
				if (xmlIsim != null && xmlIsim.getFirstChild() != null) {
					isim = xmlIsim.getFirstChild().getNodeValue();
				}

				MKKCertificate crt = new MKKCertificate();

				// Ad ve soyad aradaki boşluk karakterine göre ayrılarak bulunur
				if (xmlIsim != null && xmlIsim.getFirstChild() != null) {
					if (isim.charAt(isim.length() - 1) == ' ') {
						isim = isim.substring(0, isim.length() - 1);
					}
					int soyadPos = isim.lastIndexOf(' ');
					if (soyadPos < 1) {
						crt.setAd(isim);
						crt.setSoyad("");
					}
					else {
						crt.setAd(isim.substring(0, soyadPos));
						crt.setSoyad(isim.substring(soyadPos + 1));
					}
				}
				String unvan = "";
				Element xmlUnvan = (Element) element.getElementsByTagName("UNVAN").item(0);
				if (xmlUnvan != null && xmlUnvan.getFirstChild() != null) {
					unvan = xmlUnvan.getFirstChild().getNodeValue();
					crt.setUnvan(unvan);
				}
				Element xmlTcKimlikNo = (Element) element.getElementsByTagName("TC_KIMLIK_NO").item(0);
				if (xmlTcKimlikNo != null && xmlTcKimlikNo.getFirstChild() != null) {
					if (xmlTcKimlikNo.getFirstChild().getNodeValue().length() > 11)
						crt.setTcKimlikNo(xmlTcKimlikNo.getFirstChild().getNodeValue().substring(0, 11));
					else
						crt.setTcKimlikNo(xmlTcKimlikNo.getFirstChild().getNodeValue());
				}
				Element xmlVergiKimlikNo = (Element) element.getElementsByTagName("VERGI_KIMLIK_NO").item(0);
				if (xmlVergiKimlikNo != null && xmlVergiKimlikNo.getFirstChild() != null) {
					crt.setVergiKimlikNo(xmlVergiKimlikNo.getFirstChild().getNodeValue());
				}
				Element xmlIsTel = (Element) element.getElementsByTagName("IS_TEL").item(0);
				if (xmlIsTel != null && xmlIsTel.getFirstChild() != null) {
					crt.setIsTel(xmlIsTel.getFirstChild().getNodeValue());
				}
				Element xmlEmailAdresi = (Element) element.getElementsByTagName("EMAIL_ADRESI").item(0);
				if (xmlEmailAdresi != null && xmlEmailAdresi.getFirstChild() != null) {
					crt.setEmailAdresi(xmlEmailAdresi.getFirstChild().getNodeValue());
				}
				Element xmlKurumAdi = (Element) element.getElementsByTagName("KURUM_ADI").item(0);
				if (xmlKurumAdi != null && xmlKurumAdi.getFirstChild() != null) {
					crt.setKurumAdi(xmlKurumAdi.getFirstChild().getNodeValue());
				}
				Element xmlTip = (Element) element.getElementsByTagName("TIP").item(0);
				if (xmlTip != null && xmlTip.getFirstChild() != null) {
					crt.setTip(xmlTip.getFirstChild().getNodeValue());
				}

				if (!(StringUtils.equals(crt.getTip(), KSPConstants.CERTIFICATE_TYPE_KISISEL)
				        || StringUtils.equals(crt.getTip(), KSPConstants.CERTIFICATE_TYPE_SISTEM))) {
					MkkLogger.log(MkkLevel.INFO, "crt.getTip() : " + crt.getTip() + "  is not equal to KİŞİSEL or SİSTEM");
					throw new KSPException(ErrorConstants.YT020_errorCode, "TIP bilgisi KİŞİSEL veya SİSTEM olmalıdır.");
				}

				Element xmlUyruk = (Element) element.getElementsByTagName("UYRUK").item(0);
				if (xmlUyruk != null && xmlUyruk.getFirstChild() != null) {

					String uyruk = xmlUyruk.getFirstChild().getNodeValue();

					if (uyruk.equals("")) {
						throw new KSPException(ErrorConstants.YT60_errorCode, "Uyruk bilgisi girilmelidir. Ad Soyad / Ünvan: {0}",
						        new String[] { isim + "  " + unvan });
					}

					if (new CountryModel().findByCountryCode(uyruk) == null) {
						throw new KSPException(ErrorConstants.YT61_errorCode,
						        "Girilen uyruk bilgisi sistemde tanımlı değildir. Ad Soyad / Ünvan: {0}", new String[] { isim + "  " + unvan });
					}
					crt.setUyruk(uyruk);
				}
				else {
					throw new KSPException(ErrorConstants.YT60_errorCode, "Uyruk bilgisi girilmelidir. Ad Soyad / Ünvan: {0}",
					        new String[] { isim + "  " + unvan });
				}

				Element xmlBabaAdi = (Element) element.getElementsByTagName("BABA_ADI").item(0);
				if (xmlBabaAdi != null && xmlBabaAdi.getFirstChild() != null) {
					crt.setBabaAdi(xmlBabaAdi.getFirstChild().getNodeValue());
				}
				Element xmlAnaAdi = (Element) element.getElementsByTagName("ANA_ADI").item(0);
				if (xmlAnaAdi != null && xmlAnaAdi.getFirstChild() != null) {
					crt.setAnaAdi(xmlAnaAdi.getFirstChild().getNodeValue());
				}
				Element xmlDogumYeri = (Element) element.getElementsByTagName("DOGUM_YERI").item(0);
				if (xmlDogumYeri != null && xmlDogumYeri.getFirstChild() != null) {
					crt.setDogumYeri(xmlDogumYeri.getFirstChild().getNodeValue());
				}
				Element xmlDogumTarihi = (Element) element.getElementsByTagName("DOGUM_TARIHI").item(0);
				if (xmlDogumTarihi != null && xmlDogumTarihi.getFirstChild() != null) {
					crt.setDogumTarihi(xmlDogumTarihi.getFirstChild().getNodeValue());
				}
				Element xmlIletisimFax = (Element) element.getElementsByTagName("ILETISIM_FAX").item(0);
				if (xmlIletisimFax != null && xmlIletisimFax.getFirstChild() != null) {
					if (xmlIletisimFax.getFirstChild().getNodeValue().length() > 30)
						crt.setIletisimFax(xmlIletisimFax.getFirstChild().getNodeValue().substring(0, 30));
					else
						crt.setIletisimFax(xmlIletisimFax.getFirstChild().getNodeValue());
				}

				issuerCert = SignUtil.getInstance().getCaCertificateByVerifying(certStr);

				crt.setIssuerDn(certInfo.getIssuerDn());
				crt.setSerialNo(certInfo.getSerialNo());
				crt.setValidFrom(certInfo.getValidFrom());
				crt.setValidTo(certInfo.getValidTo());
				crt.setCert(HibernateUtil.stringToClob(certStr));
				crt.setSignatureAlgorithm(certInfo.getSignatureAlgorithm());
				crt.setSignatureLength(certInfo.getSignatureLength());
				crt.setCrlURL(certInfo.getCrlUrl());
				crt.setAssigned(AccessControlConstants.NO_FLAG);
				crt.setCaCert(issuerCert);
				crt.setQualified(AccessControlConstants.YES_FLAG);
				crt.setCertLoadDate(new MKKDateTime(true).toDateString());
				if (StringUtils.isNotBlank(crt.getCrlURL()))
					crt.setCheckCrlURL(SignUtil.getInstance().isCrlURLValid(crt.getCrlURL()));
				else
					crt.setCheckCrlURL(false);
				EntityUtil.saveOrUpdateEntity(crt);
				session.flush();
				if (!mbrUserCodeOid.isEmpty()) {

					MbrUser mbrUser = session.get(MbrUser.class, mbrUserCodeOid);

					List<MbrUserCertificate> mbrUserCertificates = AccessControlUtil.getActiveMbrUserCertificatesByMbrUser(mbrUser);

					MbrUserCertificate mbrUserCert = null;
					if (!mbrUserCertificates.isEmpty()) {
						for (MbrUserCertificate mbrUserCertificate : mbrUserCertificates) {
							mbrUserCert = mbrUserCertificate;
							break;
						}

						crt.setAssigned(AccessControlConstants.YES_FLAG);
						EntityUtil.saveOrUpdateEntity(crt);
						if (null != mbrUserCert) {
							MKKCertificate oldCrt = mbrUserCert.getCertificate();

							oldCrt.setAssigned(AccessControlConstants.NO_FLAG);
							EntityUtil.saveOrUpdateEntity(oldCrt);

							mbrUserCert.setCertificateStatus(AccessControlConstants.NO_FLAG);
							EntityUtil.saveOrUpdateEntity(mbrUserCert);
							session.flush();
						}
					}

					MbrUserCertificate mbrUserCertNew = new MbrUserCertificate();

					mbrUserCertNew.setCertificate(crt);
					mbrUserCertNew.setValidFrom(crt.getValidFrom());
					mbrUserCertNew.setValidTo(crt.getValidTo());
					mbrUserCertNew.setMbrUser(mbrUser);
					mbrUserCertNew.setCertificateStatus(AccessControlConstants.YES_FLAG);
					EntityUtil.saveOrUpdateEntity(mbrUserCertNew);
					session.flush();

					crt.setAssigned(AccessControlConstants.YES_FLAG);
					EntityUtil.saveOrUpdateEntity(crt);

					mbrUser.setMrnsFlag(KSPConstants.MERNIS_FLAG_PASIVE);
					EntityUtil.saveOrUpdateEntity(mbrUser);
					session.flush();
				}

				spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, i + 1);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_LOAD_CA_CERTIFICATE <br>
	 * <b>Amac: </b>Sertifika Otoritelerinin sertifikalarını yükler.
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_LOAD_CA_CERTIFICATE)
	public SP process_uploadCACertificate(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		String caCertOid = null;

		try {
			session = HibernateUtil.getSession();

			String certificate = spin.getAsString("CERTIFICATE");

			CertificateInfo certInfo = SignUtil.getInstance().getCertificateInfoFromCertificate(certificate);

			Query<CACertificate> query = session.createQuery("select cert from CACertificate as cert where cert.certOwner=:certOwner and cert.serialNo=:serialNo");
			query.setParameter("certOwner", (certInfo.getName() + " " + certInfo.getSurName()).trim());
			query.setParameter("serialNo", certInfo.getSerialNo());
			List<CACertificate> list = query.list();
			if (!list.isEmpty()) {
				MkkLogger.log(MkkLevel.WARN, "Yüklenen kök sertifika sistemde tanımlıdır. RefNo: " + list.get(0).getRefNo());
				throw new KSPException(ErrorConstants.YT88_errorCode, "Yüklenen kök sertifika sistemde tanımlıdır.");
			}

			if (SignUtil.getInstance().verifyCaCertificate(certificate, certificate))
				caCertOid = "Root";
			else
				caCertOid = SignUtil.getInstance().getCaCertificateByVerifying(certificate).getObjid();

			// create new reference number, Halka arz için kullanılan sequence kullanıldı
			String seqNo = HibernateUtil.sequenceGenerator("SEQ_PUBLIC_OFF_REF_NO");

			// Create the certificate in the Database
			CACertificate crt = new CACertificate();
			crt.setValidFrom(certInfo.getValidFrom());
			crt.setValidTo(certInfo.getValidTo());
			crt.setCert(certificate);
			crt.setRefNo(seqNo);
			crt.setCertIssuer(certInfo.getIssuerName());
			crt.setCertOwner((certInfo.getName() + " " + certInfo.getSurName()).trim());
			crt.setSerialNo(certInfo.getSerialNo());
			crt.setCaCertOid(caCertOid);
			session.save(crt);
			session.flush();
			session.evict(crt);

			spout.put("CERT_OID", crt.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * <b>Servis adi: </b>ACCESS_CONTROL_DELETE_CA_CERTIFICATE <br>
	 * <b>Amac: </b>Sertifika Otoritelerinin sertifikalarını siler.
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut çikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_DELETE_CA_CERTIFICATE, validatorMethod = "process_deleteCACertificate")
	public SP process_deleteCACertificate(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();
			String refNo = spin.getAsString("REF_NO");
			CACertificate crt = null;
			Query<CACertificate> query = session.createQuery("select cert from CACertificate as cert where cert.refNo =:refNo");
			query.setParameter("refNo", refNo);
			List<CACertificate> list = query.list();
			if (!list.isEmpty()) {
				crt = list.get(0);
				crt.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(crt);
				session.flush();
				session.evict(crt);
			}

			AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_DELETE_CERTIFICATE, validatorMethod = "process_deleteCertificate")
	public SP process_deleteCertificate(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();
			String serialNo = spin.getAsString("CERT_SERIALNO");
			String issuerDn = spin.getAsString("ISSUER_DN");
			MKKCertificate mkkCertificate = getCertificate(serialNo, issuerDn);

			if (mkkCertificate != null) {
					mkkCertificate.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(mkkCertificate);

					Query<MbrUserCertificate> queryMbrUserCertificate = session.createQuery("select cert from MbrUserCertificate as cert where cert.certificate.objid =:objid");
					queryMbrUserCertificate.setParameter("objid", mkkCertificate.getObjid());
					List<MbrUserCertificate> mbrUserCertificateList = queryMbrUserCertificate.list();

					if (mbrUserCertificateList != null && !mbrUserCertificateList.isEmpty()) {
						for (MbrUserCertificate mbrUserCertificate : mbrUserCertificateList) {
							mbrUserCertificate.setRecordStatus(KSPConstants.STATUS_DELETED);
						}
					}

				session.flush();
			}

			AccessControlUtil.call_NOTIFICATION(spin, ErrorConstants._0000_errorCode,
			        KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_INITIALIZE_SIGN_UTIL)
	public SP initializeSignUtil(SP spin) throws KSPException {
		try {
			SignUtil.getInstance().initialize();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
	
	/**
	 * Serinosu ve issuer'u verilen sertifikanın bilgilerini döner.
	 * 
	 * @param 	serialNo
	 * @param 	issuerDN
	 * @return	mkkCertificate
	 * @throws	KSPException
	 */
	@SuppressWarnings("unchecked")
	private static MKKCertificate getCertificate(String serialNo, String issuerDN) throws KSPException {
		MKKCertificate mkkCertificate = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<MKKCertificate> query = session.createQuery("select cert from  MKKCertificate cert where cert.serialNo = :serialNo and cert.issuerDn = :issuerDn");
			query.setParameter(QUERY_PARAM_SERIAL_NO, serialNo);
			query.setParameter(QUERY_PARAM_ISSUER_DN, issuerDN);
			List<MKKCertificate> mkkCertificateList = query.list();
			
			if (!mkkCertificateList.isEmpty()) {
				mkkCertificate = mkkCertificateList.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return mkkCertificate;
	}

}