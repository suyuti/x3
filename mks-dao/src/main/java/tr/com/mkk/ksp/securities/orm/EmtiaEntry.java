package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "EMTIA_ENTRY")
@Where(clause = "RECORD_STATUS='A'")
public class EmtiaEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "EMTIA_CODE")
	private String emtiaCode;

	@Column(name = "EMTIA_DESC")
	private String emtiaDesc;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	@Column(name = "APPROVE_MSG_ID_OID")
	private String appMsgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "EMTIA_ID_OID")
	private Emtia emtia;

	/** full constructor */
	public EmtiaEntry(String emtiaCode, String emtiaDesc, String opStat, String entryMsgIdOid, String appMsgIdOid, String recordStatus,
	        tr.com.mkk.ksp.securities.orm.Emtia emtia) {
		this.emtiaCode = emtiaCode;
		this.emtiaDesc = emtiaDesc;
		this.opStat = opStat;
		this.entryMsgIdOid = entryMsgIdOid;
		this.appMsgIdOid = appMsgIdOid;
		this.recordStatus = recordStatus;
		this.emtia = emtia;
	}

	/** default constructor */
	public EmtiaEntry() {
	}

	/** minimal constructor */
	public EmtiaEntry(tr.com.mkk.ksp.securities.orm.Emtia emtia) {
		this.emtia = emtia;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getEmtiaCode() {
		return this.emtiaCode;
	}

	public void setEmtiaCode(String emtiaCode) {
		this.emtiaCode = emtiaCode;
	}

	public String getEmtiaDesc() {
		return this.emtiaDesc;
	}

	public void setEmtiaDesc(String emtiaDesc) {
		this.emtiaDesc = emtiaDesc;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getEntryMsgIdOid() {
		return this.entryMsgIdOid;
	}

	public void setEntryMsgIdOid(String entryMsgIdOid) {
		this.entryMsgIdOid = entryMsgIdOid;
	}

	public String getAppMsgIdOid() {
		return this.appMsgIdOid;
	}

	public void setAppMsgIdOid(String appMsgIdOid) {
		this.appMsgIdOid = appMsgIdOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.securities.orm.Emtia getEmtia() {
		return this.emtia;
	}

	public void setEmtia(tr.com.mkk.ksp.securities.orm.Emtia emtia) {
		this.emtia = emtia;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof EmtiaEntry))
			return false;
		EmtiaEntry castOther = (EmtiaEntry) other;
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
