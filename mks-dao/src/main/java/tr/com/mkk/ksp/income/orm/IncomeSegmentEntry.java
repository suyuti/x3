package tr.com.mkk.ksp.income.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "INCOME_SEGMENT_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class IncomeSegmentEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "REL_ENTRY_OID")
	private String relEntryOid;

	@Column(name = "SEGMENT_CODE")
	private String segmentCode;

	@Column(name = "SEGMENT_DESC")
	private String segmentDesc;

	@Column(name = "CURR_CODE_OID")
	private String currCodeOid;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	@Column(name = "APPROVE_MSG_ID_OID")
	private String appMsgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public IncomeSegmentEntry(String relEntryOid, String segmentCode, String segmentDesc, String currCodeOid, String opStat, String entryMsgIdOid,
	        String appMsgIdOid, String recordStatus) {
		this.relEntryOid = relEntryOid;
		this.segmentCode = segmentCode;
		this.segmentDesc = segmentDesc;
		this.currCodeOid = currCodeOid;
		this.opStat = opStat;
		this.entryMsgIdOid = entryMsgIdOid;
		this.appMsgIdOid = appMsgIdOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public IncomeSegmentEntry() {
	}

	/** minimal constructor */
	public IncomeSegmentEntry(String opStat) {
		this.opStat = opStat;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRelEntryOid() {
		return this.relEntryOid;
	}

	public void setRelEntryOid(String relEntryOid) {
		this.relEntryOid = relEntryOid;
	}

	public String getSegmentCode() {
		return this.segmentCode;
	}

	public void setSegmentCode(String segmentCode) {
		this.segmentCode = segmentCode;
	}

	public String getSegmentDesc() {
		return this.segmentDesc;
	}

	public void setSegmentDesc(String segmentDesc) {
		this.segmentDesc = segmentDesc;
	}

	public String getCurrCodeOid() {
		return this.currCodeOid;
	}

	public void setCurrCodeOid(String currCodeOid) {
		this.currCodeOid = currCodeOid;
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

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof IncomeSegmentEntry))
			return false;
		IncomeSegmentEntry castOther = (IncomeSegmentEntry) other;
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
