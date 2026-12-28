package tr.com.mkk.ksp.edistress.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.interfaces.EDistressResponseInf;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "EHACIZ_ENT_SGK.ENT_HACIZ_CVP")
@Where(clause = "RECORD_STATUS='A'")
public class ESGKDistressResponse implements Serializable, EDistressResponseInf {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	@Column(name = "OID")
	private String objid;

	/** persistent field */
	@Column(name = "HACIZ_CEVAP_PAKET_ID")
	private String responsePackageId;

	/** persistent field */
	@Column(name = "HACIZ_ISTEK_PAKET_ID")
	private String requestPackageId;

	/** persistent field */
	@Column(name = "VDKODU")
	@NotNull(message = "[EHACIZ_ENT_SGK.ENT_HACIZ_CVP] tablosundaki [VDKODU] kolonu zorunlu bir alandır.")
	private String taxOffice;

	/** nullable persistent field */
	@Column(name = "TCKN")
	private String mernis;

	/** nullable persistent field */
	@Column(name = "VKN")
	private String taxNo;

	/** nullable persistent field */
	@Column(name = "AD")
	private String name;

	/** nullable persistent field */
	@Column(name = "SOYAD")
	private String surname;

	/** nullable persistent field */
	@Column(name = "BABA_ADI")
	private String fatherName;

	/** persistent field */
	@Column(name = "HBNO")
	@NotNull(message = "[EHACIZ_ENT_SGK.ENT_HACIZ_CVP] tablosundaki [HBNO] kolonu zorunlu bir alandır.")
	private String hbno;

	/** nullable persistent field */
	@Column(name = "DOGUM_TARIHI")
	private String dogumTarihi;

	/** nullable persistent field */
	@Column(name = "HESAP_YOK")
	private Integer opStat;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "GONDERIM_DURUMU")
	private String responseOpStat;

	/** full constructor */
	public ESGKDistressResponse(String responsePackageId, String requestPackageId, String taxOffice, String mernis, String taxNo, String name,
	        String surname, String fatherName, String hbno, String dogumTarihi, Integer opStat, String recordStatus) {
		this.responsePackageId = responsePackageId;
		this.requestPackageId = requestPackageId;
		this.taxOffice = taxOffice;
		this.mernis = mernis;
		this.taxNo = taxNo;
		this.name = name;
		this.surname = surname;
		this.fatherName = fatherName;
		this.hbno = hbno;
		this.dogumTarihi = dogumTarihi;
		this.opStat = opStat;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public ESGKDistressResponse() {
	}

	/** minimal constructor */
	public ESGKDistressResponse(String responsePackageId, String requestPackageId, String taxOffice, String hbno) {
		this.responsePackageId = responsePackageId;
		this.requestPackageId = requestPackageId;
		this.taxOffice = taxOffice;
		this.hbno = hbno;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getResponsePackageId() {
		return this.responsePackageId;
	}

	public void setResponsePackageId(String responsePackageId) {
		this.responsePackageId = responsePackageId;
	}

	public String getRequestPackageId() {
		return this.requestPackageId;
	}

	public void setRequestPackageId(String requestPackageId) {
		this.requestPackageId = requestPackageId;
	}

	public String getTaxOffice() {
		return this.taxOffice;
	}

	public void setTaxOffice(String taxOffice) {
		this.taxOffice = taxOffice;
	}

	public String getMernis() {
		return this.mernis;
	}

	public void setMernis(String mernis) {
		this.mernis = mernis;
	}

	public String getTaxNo() {
		return this.taxNo;
	}

	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSurname() {
		return this.surname;
	}

	public void setSurname(String surname) {
		this.surname = surname;
	}

	public String getFatherName() {
		return this.fatherName;
	}

	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}

	public String getHbno() {
		return this.hbno;
	}

	public void setHbno(String hbno) {
		this.hbno = hbno;
	}

	public String getDogumTarihi() {
		return this.dogumTarihi;
	}

	public void setDogumTarihi(String dogumTarihi) {
		this.dogumTarihi = dogumTarihi;
	}

	public Integer getOpStat() {
		return this.opStat;
	}

	public void setOpStat(Integer opStat) {
		this.opStat = opStat;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getResponseOpStat() {
		return responseOpStat;
	}

	public void setResponseOpStat(String responseOpStat) {
		this.responseOpStat = responseOpStat;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ESGKDistressResponse))
			return false;
		ESGKDistressResponse castOther = (ESGKDistressResponse) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

}
