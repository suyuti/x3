package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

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
import tr.com.mkk.ksp.member.orm.Member;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "ACCS_IN_MBRS")
@Where(clause = "RECORD_STATUS='A'")
public class AccsInMbr implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[ACCS_IN_MBRS] tablosundaki [MBR_ACC_NO] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ACC_NO")
	private String mbrAccNo;

	/** nullable persistent field */
	@Column(name = "MBR_ACC_STAT")
	private String mbrAccStat;

	/** nullable persistent field */
	@Column(name = "CLOSING_DATE")
	@Convert(converter = DateStringConverter.class)
	private String closingDate;

	/** nullable persistent field */
	@Column(name = "CLOSING_TIME")
	private Date closingTime;

	/** nullable persistent field */
	@Column(name = "IBAN")
	private String iban;

	/** nullable persistent field */
	@Column(name = "OPENING_DATE")
	@Convert(converter = DateStringConverter.class)
	private String openingDate;
	
	/** nullable persistent field */
	@Column(name = "OPENING_TIME")
	private Date openingTime;
	
	/** nullable persistent field */
	@Column(name = "CH_MBR_CODE")
	private String chMbrCode;

	/** nullable persistent field */
	@Column(name = "TITLE")
	private String title;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */

	/** nullable persistent field */

	/** persistent field */
	@ManyToOne(optional = false, cascade = { CascadeType.DETACH })
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CUSTD_MBR_ID_OID")
	private Member memberByCustdMbrIdOid;

	/** persistent field */
	@ManyToOne(optional = false, cascade = { CascadeType.DETACH })
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_ID_OID")
	private Member memberByMbrIdOid;

	/** persistent field */
	@ManyToOne(optional = false, cascade = { CascadeType.DETACH })
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CSD_ACC_ID_OID", unique = true)
	private Account account;

	/** full constructor */
	public AccsInMbr(String mbrAccNo, String mbrAccStat, String closingDate, Date closingTime, String iban, String openingDate, String chMbrCode,
	        String recordStatus,   
	        tr.com.mkk.ksp.member.orm.Member memberByCustdMbrIdOid, tr.com.mkk.ksp.member.orm.Member memberByMbrIdOid,
	        tr.com.mkk.ksp.account.orm.Account account) {
		this.mbrAccNo = mbrAccNo;
		this.mbrAccStat = mbrAccStat;
		this.closingDate = closingDate;
		this.closingTime = closingTime;
		this.iban = iban;
		this.openingDate = openingDate;
		this.chMbrCode = chMbrCode;
		this.recordStatus = recordStatus;

		this.memberByCustdMbrIdOid = memberByCustdMbrIdOid;
		this.memberByMbrIdOid = memberByMbrIdOid;
		this.account = account;
	}

	/** default constructor */
	public AccsInMbr() {
	}

	/** minimal constructor */
	public AccsInMbr(String mbrAccNo, tr.com.mkk.ksp.member.orm.Member memberByCustdMbrIdOid,
	        tr.com.mkk.ksp.member.orm.Member memberByMbrIdOid, tr.com.mkk.ksp.account.orm.Account account) {
		this.mbrAccNo = mbrAccNo;
		this.memberByCustdMbrIdOid = memberByCustdMbrIdOid;
		this.memberByMbrIdOid = memberByMbrIdOid;
		this.account = account;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrAccNo() {
		return this.mbrAccNo;
	}

	public void setMbrAccNo(String mbrAccNo) {
		this.mbrAccNo = mbrAccNo;
	}

	public String getMbrAccStat() {
		return this.mbrAccStat;
	}

	public void setMbrAccStat(String mbrAccStat) {
		this.mbrAccStat = mbrAccStat;
	}

	public String getClosingDate() {
		return this.closingDate;
	}

	public void setClosingDate(String closingDate) {
		this.closingDate = closingDate;
	}

	public Date getClosingTime() {
		return this.closingTime;
	}

	public void setClosingTime(Date closingTime) {
		this.closingTime = closingTime;
	}
	public Date getOpeningTime() {
		return this.openingTime;
	}

	public void setOpeningTime(Date openingTime) {
		this.openingTime = openingTime;
	}
	public String getIban() {
		return this.iban;
	}

	public void setIban(String iban) {
		this.iban = iban;
	}

	public String getOpeningDate() {
		return this.openingDate;
	}

	public void setOpeningDate(String openingDate) {
		this.openingDate = openingDate;
	}

	public String getChMbrCode() {
		return this.chMbrCode;
	}

	public void setChMbrCode(String chMbrCode) {
		this.chMbrCode = chMbrCode;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.member.orm.Member getMemberByCustdMbrIdOid() {
		return this.memberByCustdMbrIdOid;
	}

	public void setMemberByCustdMbrIdOid(tr.com.mkk.ksp.member.orm.Member memberByCustdMbrIdOid) {
		this.memberByCustdMbrIdOid = memberByCustdMbrIdOid;
	}

	public tr.com.mkk.ksp.member.orm.Member getMemberByMbrIdOid() {
		return this.memberByMbrIdOid;
	}

	public void setMemberByMbrIdOid(tr.com.mkk.ksp.member.orm.Member memberByMbrIdOid) {
		this.memberByMbrIdOid = memberByMbrIdOid;
	}

	public tr.com.mkk.ksp.account.orm.Account getAccount() {
		return this.account;
	}

	public void setAccount(tr.com.mkk.ksp.account.orm.Account account) {
		this.account = account;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof AccsInMbr))
			return false;
		AccsInMbr castOther = (AccsInMbr) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}
}
