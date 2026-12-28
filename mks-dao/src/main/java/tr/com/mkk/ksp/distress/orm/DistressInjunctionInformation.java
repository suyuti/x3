package tr.com.mkk.ksp.distress.orm;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "DIST_INJUNCT_INFOS")
@Where(clause = "RECORD_STATUS='A'")
public class DistressInjunctionInformation implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "EXECUTIVE_OFFICE")
	private String executiveOffice;

	/** nullable persistent field */
	@NotNull(message = "[DIST_INJUNCT_INFOS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "FILE_NO")
	private String fileNo;

	/** nullable persistent field */
	@Column(name = "DIST_REASON")
	private String distReason;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	/** nullable persistent field */
	@Column(name = "CANCEL_MSG_ID_OID")
	private String cancelMsgIdOid;

	/** nullable persistent field */
	@NotNull(message = "[DIST_INJUNCT_INFOS] tablosundaki [INV_REGNO_OID] kolonu zorunlu bir alandır.")
	@Column(name = "INV_REGNO_OID")
	private String regNoOid;

	/** full constructor */
	public DistressInjunctionInformation(String executiveOffice, String opStat, String fileNo, String distReason, String recordStatus,
	         String regNoOid) {
		this.executiveOffice = executiveOffice;
		this.opStat = opStat;
		this.fileNo = fileNo;
		this.distReason = distReason;
		this.recordStatus = recordStatus;
		this.regNoOid = regNoOid;
	}

	/** default constructor */
	public DistressInjunctionInformation() {
	}

	/** minimal constructor */
	public DistressInjunctionInformation(String regNoOid) {
		this.regNoOid = regNoOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getExecutiveOffice() {
		return this.executiveOffice;
	}

	public void setExecutiveOffice(String executiveOffice) {
		this.executiveOffice = executiveOffice;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getRegNoOid() {
		return this.regNoOid;
	}

	public void setRegNoOid(String regNoOid) {
		this.regNoOid = regNoOid;
	}

	public String getFileNo() {
		return this.fileNo;
	}

	public void setFileNo(String fileNo) {
		this.fileNo = fileNo;
	}

	public String getDistReason() {
		return this.distReason;
	}

	public void setDistReason(String distReason) {
		this.distReason = distReason;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getEntryMsgIdOid() {
		return this.entryMsgIdOid;
	}

	public void setEntryMsgIdOid(String entryMsgIdOid) {
		this.entryMsgIdOid = entryMsgIdOid;
	}

	public String getCancelMsgIdOid() {
		return this.cancelMsgIdOid;
	}

	public void setCancelMsgIdOid(String cancelMsgIdOid) {
		this.cancelMsgIdOid = cancelMsgIdOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DistressInjunctionInformation))
			return false;
		DistressInjunctionInformation castOther = (DistressInjunctionInformation) other;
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
