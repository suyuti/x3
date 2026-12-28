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

import tr.com.mkk.dao.interfaces.EDistressProcessInf;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "EHACIZ_ENT.ENT_HACIZ_ISLEM")
@Where(clause = "RECORD_STATUS='A'")
public class EDistressProcess implements Serializable, EDistressProcessInf {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	@Column(name = "OID")
	private String objid;

	/** persistent field */
	@NotNull(message = "[ENT_HACIZ_ISLEM] tablosundaki [HACIZ_ISLEM_PAKET_ID] kolonu zorunlu bir alandır.")
	@Column(name = "HACIZ_ISLEM_PAKET_ID")
	private String packageId;

	/** persistent field */
	@NotNull(message = "[ENT_HACIZ_ISLEM] tablosundaki [VDKODU] kolonu zorunlu bir alandır.")
	@Column(name = "VDKODU")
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
	@NotNull(message = "[ENT_HACIZ_ISLEM] tablosundaki [SOYAD] kolonu zorunlu bir alandır.")
	@Column(name = "SOYAD")
	private String surname;

	/** nullable persistent field */
	@Column(name = "BABA_ADI")
	private String fatherName;

	/** persistent field */
	@NotNull(message = "[ENT_HACIZ_ISLEM] tablosundaki [HBNO] kolonu zorunlu bir alandır.")
	@Column(name = "HBNO")
	private String hbno;

	/** nullable persistent field */
	@NotNull(message = "[ENT_HACIZ_ISLEM] tablosundaki [DURUM_KODU] kolonu zorunlu bir alandır.")
	@Column(name = "DURUM_KODU")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public EDistressProcess(String packageId, String taxOffice, String mernis, String taxNo, String name, String surname, String fatherName,
	        String hbno, String opStat, String recordStatus) {
		this.packageId = packageId;
		this.taxOffice = taxOffice;
		this.mernis = mernis;
		this.taxNo = taxNo;
		this.name = name;
		this.surname = surname;
		this.fatherName = fatherName;
		this.hbno = hbno;
		this.opStat = opStat;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public EDistressProcess() {
	}

	/** minimal constructor */
	public EDistressProcess(String packageId, String taxOffice, String hbno) {
		this.packageId = packageId;
		this.taxOffice = taxOffice;
		this.hbno = hbno;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getPackageId() {
		return this.packageId;
	}

	public void setPackageId(String packageId) {
		this.packageId = packageId;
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

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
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
		if (!(other instanceof EDistressProcess))
			return false;
		EDistressProcess castOther = (EDistressProcess) other;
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
