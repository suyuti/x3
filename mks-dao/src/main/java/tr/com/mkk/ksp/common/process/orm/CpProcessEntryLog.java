package tr.com.mkk.ksp.common.process.orm;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "CP_PROCESS_ENTRY_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class CpProcessEntryLog implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "UPDATED_FIELD")
	private String updatedField;

	@Column(name = "NEW_VALUE")
	private String newValue;

	@Column(name = "OLD_VALUE")
	private String oldValue;

	@Column(name = "UPDATE_USER")
	private String updateUser;

	@Column(name = "UPDATE_DATE")
	private Date updateDate;

	@Column(name = "GROUP_KEY")
	private String groupKey;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "PROCESS_ENTRY_OID")
	private CpProcessEntry processEntry;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "STEP_DEF_OID")
	private CpStepDefinition stepDefinition;

	public CpProcessEntryLog() {
	}

	public CpProcessEntryLog(String objid) {
		this.objid = objid;
	}

	public CpProcessEntryLog(String objid, CpProcessEntry processEntry,
	        CpStepDefinition stepDefinition,
	        String updatedField, String newValue, String oldValue,
	        String updateUser, Date updateDate, String recordStatus) {
		this.objid = objid;
		this.processEntry = processEntry;
		this.stepDefinition = stepDefinition;
		this.updatedField = updatedField;
		this.newValue = newValue;
		this.oldValue = oldValue;
		this.updateUser = updateUser;
		this.updateDate = updateDate;
		this.recordStatus = recordStatus;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public CpProcessEntry getProcessEntry() {
		return processEntry;
	}

	public void setProcessEntry(CpProcessEntry processEntry) {
		this.processEntry = processEntry;
	}

	public CpStepDefinition getStepDefinition() {
		return stepDefinition;
	}

	public void setStepDefinition(CpStepDefinition stepDefinition) {
		this.stepDefinition = stepDefinition;
	}

	public String getUpdatedField() {
		return updatedField;
	}

	public void setUpdatedField(String updatedField) {
		this.updatedField = updatedField;
	}

	public String getNewValue() {
		return newValue;
	}

	public void setNewValue(String newValue) {
		this.newValue = newValue;
	}

	public String getOldValue() {
		return oldValue;
	}

	public void setOldValue(String oldValue) {
		this.oldValue = oldValue;
	}

	public String getUpdateUser() {
		return updateUser;
	}

	public void setUpdateUser(String updateUser) {
		this.updateUser = updateUser;
	}

	public Date getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(Date updateDate) {
		this.updateDate = updateDate;
	}

	public String getGroupKey() {
		return groupKey;
	}

	public void setGroupKey(String groupKey) {
		this.groupKey = groupKey;
	}

	public String getRecordStatus() {
		return recordStatus;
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
		if (!(other instanceof CpProcessEntryLog))
			return false;

		CpProcessEntryLog castOther = (CpProcessEntryLog) other;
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