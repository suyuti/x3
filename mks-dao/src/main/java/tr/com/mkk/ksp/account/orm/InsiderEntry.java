package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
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

import tr.com.mkk.ksp.member.orm.Member;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "INSIDER_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class InsiderEntry implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4642869971235172013L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@Column(name = "REGISTRY_NO_OID")
	private String registryNoOid;

	/** nullable persistent field */
	@Column(name = "FIRST_NAME")
	private String name;

	/** nullable persistent field */
	@Column(name = "LAST_NAME")
	private String surname;

	/** persistent field */
	@Column(name = "TITLE")
	private String title;

	/** persistent field */
	@Column(name = "INSIDER_REASON")
	private String reason;

	/** persistent field */
	@Column(name = "INSIDER_DESC")
	private String description;

	/** nullable persistent field */
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "IS_ACTIVE")
	private String isActive;

	/** nullable persistent field */
	@Column(name = "PROCESS_START_DATE")
	private Date startDate;

	/** nullable persistent field */
	@Column(name = "PROCESS_END_DATE")
	private Date endDate;

	/** nullable persistent field */
	@Column(name = "PROCESS_UPDATE_DATE")
	private Date upDate;

	/** nullable persistent field */
	@NotNull(message = "[INSIDER_ENTRIES] tablosundaki [RESPONSIBLE] kolonu zorunlu bir alandır.")
	@Column(name = "RESPONSIBLE")
	private String responsible;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "INSIDER_OID")
	private Insider insider;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_ID_OID")
	private Member member;

	/** full constructor */
	public InsiderEntry(String registryNoOid, String name, String surname, String title, String reason, String description, String msgIdOid,
	        String opStat, String isActive, Date startDate, Date endDate, Date upDate, String recordStatus,
	        tr.com.mkk.ksp.account.orm.Insider insider, String responsible, tr.com.mkk.ksp.member.orm.Member member) {
		this.registryNoOid = registryNoOid;
		this.name = name;
		this.surname = surname;
		this.title = title;
		this.reason = reason;
		this.description = description;
		this.msgIdOid = msgIdOid;
		this.opStat = opStat;
		this.isActive = isActive;
		this.startDate = startDate;
		this.endDate = endDate;
		this.upDate = upDate;
		this.recordStatus = recordStatus;
		this.insider = insider;
		this.member = member;
		this.responsible = responsible;
	}

	/** default constructor */
	public InsiderEntry() {
	}

	/** minimal constructor */
	public InsiderEntry(String registryNoOid, String title, String reason, String description) {
		this.registryNoOid = registryNoOid;
		this.title = title;
		this.reason = reason;
		this.description = description;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRegistryNoOid() {
		return this.registryNoOid;
	}

	public void setRegistryNoOid(String registryNoOid) {
		this.registryNoOid = registryNoOid;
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

	public String getTitle() {
		return this.title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getReason() {
		return this.reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getIsActive() {
		return this.isActive;
	}

	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}

	public Date getStartDate() {
		return this.startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return this.endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public Date getUpDate() {
		return this.upDate;
	}

	public void setUpDate(Date upDate) {
		this.upDate = upDate;
	}

	public String getResponsible() {
		return this.responsible;
	}

	public void setResponsible(String responsible) {
		this.responsible = responsible;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.account.orm.Insider getInsider() {
		return this.insider;
	}

	public void setInsider(tr.com.mkk.ksp.account.orm.Insider insider) {
		this.insider = insider;
	}

	public tr.com.mkk.ksp.member.orm.Member getMember() {
		return this.member;
	}

	public void setMember(tr.com.mkk.ksp.member.orm.Member member) {
		this.member = member;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof InsiderEntry))
			return false;
		InsiderEntry castOther = (InsiderEntry) other;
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
