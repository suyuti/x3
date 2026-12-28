package tr.com.mkk.ksp.accesscontrol.orm;

import java.io.Serializable;
import java.sql.Clob;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "CERTIFICATES")
@Where(clause = "RECORD_STATUS='A'")
public class MKKCertificate implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "CERT_SERIALNO")
	private String serialNo;

	/** nullable persistent field */
	@Column(name = "AD")
	private String ad;

	/** nullable persistent field */
	@Column(name = "SOYAD")
	private String soyad;

	/** nullable persistent field */
	@Column(name = "UNVAN")
	private String unvan;

	/** nullable persistent field */
	@Column(name = "TC_KIMLIK_NO")
	private String tcKimlikNo;

	/** nullable persistent field */
	@Column(name = "VERGI_KIMLIK_NO")
	private String vergiKimlikNo;

	/** nullable persistent field */
	@Column(name = "IS_TEL")
	private String isTel;

	/** nullable persistent field */
	@Column(name = "EMAIL_ADRESI")
	private String emailAdresi;

	/** nullable persistent field */
	@Column(name = "KURUM_ADI")
	private String kurumAdi;

	/** nullable persistent field */
	@Column(name = "ILETISIM_FAX")
	private String iletisimFax;

	/** nullable persistent field */
	@Column(name = "TIP")
	private String tip;

	/** nullable persistent field */
	@Column(name = "UYRUK")
	private String uyruk;

	/** nullable persistent field */
	@Column(name = "BABA_ADI")
	private String babaAdi;

	/** nullable persistent field */
	@Column(name = "ANA_ADI")
	private String anaAdi;

	/** nullable persistent field */
	@Column(name = "DOGUM_YERI")
	private String dogumYeri;

	/** nullable persistent field */
	@Column(name = "DOGUM_TARIHI")
	private String dogumTarihi;

	@Column(name = "MBR_ID_OID")
	private String relatedMbrOid;

	/** nullable persistent field */
	@Column(name = "CERT")
	private Clob cert;

	/** nullable persistent field */
	@Column(name = "VALID_FROM")
	private Date validFrom;

	/** nullable persistent field */
	@Column(name = "VALID_TO")
	private Date validTo;

	/** nullable persistent field */
	@Column(name = "ASSIGNED")
	private String assigned;

	@Column(name = "ISSUER_DN")
	private String issuerDn;

	@Column(name = "CERT_SUBJECT_ID")
	private String subjectId;

	@Column(name = "QUALIFIED_FLAG")
	private String qualified;

	@Column(name = "CERT_LOAD_DATE")
	@Convert(converter = DateStringConverter.class)
	private String certLoadDate;

	@Column(name = "SIGNATURE_ALGORITHM")
	private String signatureAlgorithm;

	@Column(name = "SIGNATURE_LENGTH")
	private String signatureLength;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CA_CERTIFICATES_OID")
	private CACertificate caCert;

	@Column(name = "CRL_URL")
	private String crlURL;

	@Column(name = "CHECK_CRL_URL")
	private Boolean checkCrlURL;

	@Column(name = "PACKAGE_ID")
	private String packageId;

	public String getCrlURL() {
		return crlURL;
	}

	public void setCrlURL(String crlURL) {
		this.crlURL = crlURL;
	}

	public String getIssuerDn() {
		return issuerDn;
	}

	/**
	 * @return Returns the subjectId.
	 */
	public String getSubjectId() {
		return subjectId;
	}

	/**
	 * @param subjectId The subjectId to set.
	 */
	public void setSubjectId(String subjectId) {
		this.subjectId = subjectId;
	}

	public void setIssuerDn(String issuerDn) {
		this.issuerDn = issuerDn;
	}

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** default constructor */
	public MKKCertificate() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getAd() {
		return this.ad;
	}

	public void setAd(String ad) {
		this.ad = ad;
	}

	public String getSoyad() {
		return this.soyad;
	}

	public void setSoyad(String soyad) {
		this.soyad = soyad;
	}

	public String getUnvan() {
		return this.unvan;
	}

	public void setUnvan(String unvan) {
		this.unvan = unvan;
	}

	public String getTcKimlikNo() {
		return this.tcKimlikNo;
	}

	public void setTcKimlikNo(String tcKimlikNo) {
		this.tcKimlikNo = tcKimlikNo;
	}

	public String getVergiKimlikNo() {
		return this.vergiKimlikNo;
	}

	public void setVergiKimlikNo(String vergiKimlikNo) {
		this.vergiKimlikNo = vergiKimlikNo;
	}

	public String getIsTel() {
		return this.isTel;
	}

	public void setIsTel(String isTel) {
		this.isTel = isTel;
	}

	/**
	 * @return Returns the relatedMbrOid.
	 */
	public String getRelatedMbrOid() {
		return relatedMbrOid;
	}

	/**
	 * @param relatedMbrOid The relatedMbrOid to set.
	 */
	public void setRelatedMbrOid(String relatedMbrOid) {
		this.relatedMbrOid = relatedMbrOid;
	}

	public String getEmailAdresi() {
		return this.emailAdresi;
	}

	public void setEmailAdresi(String emailAdresi) {
		this.emailAdresi = emailAdresi;
	}

	public String getKurumAdi() {
		return this.kurumAdi;
	}

	public void setKurumAdi(String kurumAdi) {
		this.kurumAdi = kurumAdi;
	}

	public String getIletisimFax() {
		return this.iletisimFax;
	}

	public void setIletisimFax(String iletisimFax) {
		this.iletisimFax = iletisimFax;
	}

	public String getTip() {
		return this.tip;
	}

	public void setTip(String tip) {
		this.tip = tip;
	}

	public String getUyruk() {
		return this.uyruk;
	}

	public void setUyruk(String uyruk) {
		this.uyruk = uyruk;
	}

	public String getBabaAdi() {
		return this.babaAdi;
	}

	public void setBabaAdi(String babaAdi) {
		this.babaAdi = babaAdi;
	}

	public String getAnaAdi() {
		return this.anaAdi;
	}

	public void setAnaAdi(String anaAdi) {
		this.anaAdi = anaAdi;
	}

	public String getDogumYeri() {
		return this.dogumYeri;
	}

	public void setDogumYeri(String dogumYeri) {
		this.dogumYeri = dogumYeri;
	}

	public String getDogumTarihi() {
		return this.dogumTarihi;
	}

	public void setDogumTarihi(String dogumTarihi) {
		this.dogumTarihi = dogumTarihi;
	}

	public Clob getCert() {
		return this.cert;
	}

	public void setCert(Clob cert) {
		this.cert = cert;
	}

	public Date getValidFrom() {
		return this.validFrom;
	}

	public String getSerialNo() {
		return serialNo;
	}

	public void setSerialNo(String serialNo) {
		this.serialNo = serialNo;
	}

	public void setValidFrom(Date validFrom) {
		this.validFrom = validFrom;
	}

	public Date getValidTo() {
		return this.validTo;
	}

	public void setValidTo(Date validTo) {
		this.validTo = validTo;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MKKCertificate))
			return false;
		MKKCertificate castOther = (MKKCertificate) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getAssigned() {
		return assigned;
	}

	public void setAssigned(String assigned) {
		this.assigned = assigned;
	}

	public String getQualified() {
		return qualified;
	}

	public void setQualified(String qualified) {
		this.qualified = qualified;
	}

	public tr.com.mkk.ksp.accesscontrol.orm.CACertificate getCaCert() {
		return caCert;
	}

	public void setCaCert(tr.com.mkk.ksp.accesscontrol.orm.CACertificate caCert) {
		this.caCert = caCert;
	}

	public String getCertLoadDate() {
		return certLoadDate;
	}

	public void setCertLoadDate(String certLoadDate) {
		this.certLoadDate = certLoadDate;
	}

	public void setSignatureAlgorithm(String signatureAlgorithm) {
		this.signatureAlgorithm = signatureAlgorithm;
	}

	public String getSignatureAlgorithm() {
		return signatureAlgorithm;
	}

	public void setSignatureLength(String signatureLength) {
		this.signatureLength = signatureLength;
	}

	public String getSignatureLength() {
		return signatureLength;
	}

	public Boolean getCheckCrlURL() {
		return checkCrlURL;
	}

	public void setCheckCrlURL(Boolean checkCrlURL) {
		this.checkCrlURL = checkCrlURL;
	}

	public String getPackageId() {
		return packageId;
	}

	public void setPackageId(String packageId) {
		this.packageId = packageId;
	}
}