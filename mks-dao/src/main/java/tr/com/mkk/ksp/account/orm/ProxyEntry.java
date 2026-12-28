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
@Table(name = "PROXY_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class ProxyEntry implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6800528269719188831L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@Column(name = "CSD_ACC_ID_OID")
	private String csdAccIdOid;

	/** nullable persistent field */
	@Column(name = "REGISTRY_NO_OID")
	private String registryNoOid;

	/** nullable persistent field */
	@Column(name = "REL_ENTRY_OID")
	private String relEntryOid;

	/** nullable persistent field */
	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	/** nullable persistent field */
	@Column(name = "APPROVE_MSG_ID_OID")
	private String approveMsgIdOid;

	/** nullable persistent field */
	@Column(name = "CANCEL_MSG_ID_OID")
	private String cancelMsgIdOid;

	/** nullable persistent field */
	@Column(name = "F_REGISTRY_NO")
	private int registryNo;

	/** nullable persistent field */
	@Column(name = "F_NAME")
	private String name;

	/** nullable persistent field */
	@Column(name = "F_SURNAME")
	private String surname;

	/** nullable persistent field */
	@Column(name = "C_ACC")
	private String acc;

	/** nullable persistent field */
	@Column(name = "C_TRADE")
	private String trade;

	/** nullable persistent field */
	@Column(name = "C_OTHER")
	private String other;

	/** nullable persistent field */
	@Column(name = "P_DESC")
	private String description;

	/** nullable persistent field */
	@Column(name = "P_START_DATE")
	private Date startDate;

	/** nullable persistent field */
	@Column(name = "DEFINATION_DATE")
	private Date definationDate;

	/** nullable persistent field */
	@Column(name = "P_END_DATE")
	private Date endDate;

	/** nullable persistent field */
	@Column(name = "OP_TYPE")
	private String opType;

	/** nullable persistent field */
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_ID_OID")
	private Member member;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "PROXY_OID")
	private Proxy proxy;

	/** full constructor */
	public ProxyEntry(String csdAccIdOid, String registryNoOid, String relEntryOid, String entryMsgIdOid, String approveMsgIdOid,
	        String cancelMsgIdOid, int registryNo, String name, String surname, String acc, String trade, String other, String description,
	        Date startDate, Date definationDate, Date endDate, String opType, String opStat, String recordStatus, 
	        tr.com.mkk.ksp.member.orm.Member member, tr.com.mkk.ksp.account.orm.Proxy proxy) {
		this.csdAccIdOid = csdAccIdOid;
		this.registryNoOid = registryNoOid;
		this.relEntryOid = relEntryOid;
		this.entryMsgIdOid = entryMsgIdOid;
		this.approveMsgIdOid = approveMsgIdOid;
		this.cancelMsgIdOid = cancelMsgIdOid;
		this.registryNo = registryNo;
		this.name = name;
		this.surname = surname;
		this.acc = acc;
		this.trade = trade;
		this.other = other;
		this.description = description;
		this.startDate = startDate;
		this.definationDate = definationDate;
		this.endDate = endDate;
		this.opType = opType;
		this.opStat = opStat;
		this.recordStatus = recordStatus;

		this.member = member;
		this.proxy = proxy;
	}

	/** default constructor */
	public ProxyEntry() {
	}

	/** minimal constructor */
	public ProxyEntry(String csdAccIdOid) {
		this.csdAccIdOid = csdAccIdOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getCsdAccIdOid() {
		return this.csdAccIdOid;
	}

	public void setCsdAccIdOid(String csdAccIdOid) {
		this.csdAccIdOid = csdAccIdOid;
	}

	public String getRegistryNoOid() {
		return this.registryNoOid;
	}

	public void setRegistryNoOid(String registryNoOid) {
		this.registryNoOid = registryNoOid;
	}

	public String getRelEntryOid() {
		return this.relEntryOid;
	}

	public void setRelEntryOid(String relEntryOid) {
		this.relEntryOid = relEntryOid;
	}

	public String getEntryMsgIdOid() {
		return this.entryMsgIdOid;
	}

	public void setEntryMsgIdOid(String entryMsgIdOid) {
		this.entryMsgIdOid = entryMsgIdOid;
	}

	public String getApproveMsgIdOid() {
		return this.approveMsgIdOid;
	}

	public void setApproveMsgIdOid(String approveMsgIdOid) {
		this.approveMsgIdOid = approveMsgIdOid;
	}

	public String getCancelMsgIdOid() {
		return this.cancelMsgIdOid;
	}

	public void setCancelMsgIdOid(String cancelMsgIdOid) {
		this.cancelMsgIdOid = cancelMsgIdOid;
	}

	public int getRegistryNo() {
		return this.registryNo;
	}

	public void setRegistryNo(int registryNo) {
		this.registryNo = registryNo;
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

	public String getAcc() {
		return this.acc;
	}

	public void setAcc(String acc) {
		this.acc = acc;
	}

	public String getTrade() {
		return this.trade;
	}

	public void setTrade(String trade) {
		this.trade = trade;
	}

	public String getOther() {
		return this.other;
	}

	public void setOther(String other) {
		this.other = other;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Date getStartDate() {
		return this.startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getDefinationDate() {
		return definationDate;
	}

	public void setDefinationDate(Date definationDate) {
		this.definationDate = definationDate;
	}

	public Date getEndDate() {
		return this.endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public String getOpType() {
		return this.opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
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

	public tr.com.mkk.ksp.member.orm.Member getMember() {
		return this.member;
	}

	public void setMember(tr.com.mkk.ksp.member.orm.Member member) {
		this.member = member;
	}

	public tr.com.mkk.ksp.account.orm.Proxy getProxy() {
		return this.proxy;
	}

	public void setProxy(tr.com.mkk.ksp.account.orm.Proxy proxy) {
		this.proxy = proxy;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ProxyEntry))
			return false;
		ProxyEntry castOther = (ProxyEntry) other;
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
