package tr.com.mkk.ksp.edistress.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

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

import tr.com.mkk.dao.interfaces.EDistressRequestInf;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "EHACIZ_ENT.ENT_HACIZ_ISTEK")
@Where(clause = "RECORD_STATUS='A'")
public class EDistressRequest implements Serializable, EDistressRequestInf {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	@Column(name = "OID")
	private String objid;

	/** persistent field */
	@NotNull(message = "[ENT_HACIZ_ISTEK] tablosundaki [HACIZ_ISTEK_PAKET_ID] kolonu zorunlu bir alandır.")
	@Column(name = "HACIZ_ISTEK_PAKET_ID")
	private String packageId;

	/** nullable persistent field */
	@NotNull(message = "[ENT_HACIZ_ISTEK] tablosundaki [BANKA_KODU] kolonu zorunlu bir alandır.")
	@Column(name = "BANKA_KODU")
	private String bankCode;

	/** persistent field */
	@NotNull(message = "[ENT_HACIZ_ISTEK] tablosundaki [VDKODU] kolonu zorunlu bir alandır.")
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
	@NotNull(message = "[ENT_HACIZ_ISTEK] tablosundaki [SOYAD] kolonu zorunlu bir alandır.")
	@Column(name = "SOYAD")
	private String surname;

	/** nullable persistent field */
	@Column(name = "BABA_ADI")
	private String fatherName;

	/** persistent field */
	@NotNull(message = "[ENT_HACIZ_ISTEK] tablosundaki [HBNO] kolonu zorunlu bir alandır.")
	@Column(name = "HBNO")
	private String hbno;

	/** persistent field */
	@NotNull(message = "[ENT_HACIZ_ISTEK] tablosundaki [BLOKE_TUTAR] kolonu zorunlu bir alandır.")
	@Column(name = "BLOKE_TUTAR")
	private BigDecimal amount;

	/** nullable persistent field */
	@NotNull(message = "[ENT_HACIZ_ISTEK] tablosundaki [DURUM_KODU] kolonu zorunlu bir alandır.")
	@Column(name = "DURUM_KODU")
	private String opStat;

	/** nullable persistent field */
	@NotNull(message = "[ENT_HACIZ_ISTEK] tablosundaki [HAREKET_DURUM_KOD] kolonu zorunlu bir alandır.")
	@Column(name = "HAREKET_DURUM_KOD")
	private String dormantOpStat;

	/** nullable persistent field */
	@Column(name = "TEKRAR_FLAG")
	private String repeatFlag;

	/** nullable persistent field */
	@Column(name = "YANIT_FLAG")
	private String replyFlag;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "CREATION_DATE")
	private Date creationDate;

	/** full constructor */
	public EDistressRequest(String packageId, String bankCode, String taxOffice, String mernis, String taxNo, String name, String surname,
	        String fatherName, String hbno, BigDecimal amount, String opStat, String dormantOpStat, String repeatFlag, String replyFlag,
	        String recordStatus) {
		this.packageId = packageId;
		this.bankCode = bankCode;
		this.taxOffice = taxOffice;
		this.mernis = mernis;
		this.taxNo = taxNo;
		this.name = name;
		this.surname = surname;
		this.fatherName = fatherName;
		this.hbno = hbno;
		this.amount = amount;
		this.opStat = opStat;
		this.dormantOpStat = dormantOpStat;
		this.repeatFlag = repeatFlag;
		this.replyFlag = replyFlag;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public EDistressRequest() {
	}

	/** minimal constructor */
	public EDistressRequest(String packageId, String taxOffice, String hbno, BigDecimal amount) {
		this.packageId = packageId;
		this.taxOffice = taxOffice;
		this.hbno = hbno;
		this.amount = amount;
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

	public String getBankCode() {
		return this.bankCode;
	}

	public void setBankCode(String bankCode) {
		this.bankCode = bankCode;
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

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getDormantOpStat() {
		return this.dormantOpStat;
	}

	public void setDormantOpStat(String dormantOpStat) {
		this.dormantOpStat = dormantOpStat;
	}

	public String getRepeatFlag() {
		return this.repeatFlag;
	}

	public void setRepeatFlag(String repeatFlag) {
		this.repeatFlag = repeatFlag;
	}

	public String getReplyFlag() {
		return this.replyFlag;
	}

	public void setReplyFlag(String replyFlag) {
		this.replyFlag = replyFlag;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public Date getCreationDate() {
		return this.creationDate;
	}

	public void setCreationDate(Date creationDate) {
		this.creationDate = creationDate;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof EDistressRequest))
			return false;
		EDistressRequest castOther = (EDistressRequest) other;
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
