package tr.com.mkk.ksp.common.process.orm;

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
@Table(name = "CP_MEMBER_STEP_ACTION_DEFS")
@Where(clause = "RECORD_STATUS='A'")
public class CpMemberStepActionDef implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "IS_AUTO_APPROVE")
	private Boolean isAutoApprove;

	@Column(name = "IS_REQ_DIFFERENT_APPROVE")
	private Boolean isReqDifferentApprove;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "STEP_ACTION_OID")
	private CpStepActionDefinition stepActionDefinition;

	public CpMemberStepActionDef() {
	}

	public CpMemberStepActionDef(String objid) {
		this.objid = objid;
	}

	public CpMemberStepActionDef(String objid,
	        CpStepActionDefinition stepActionDefinition,
	        String mbrIdOid, Boolean isAutoApprove,
	        Boolean isReqDifferentApprove, String recordStatus) {
		this.objid = objid;
		this.stepActionDefinition = stepActionDefinition;
		this.mbrIdOid = mbrIdOid;
		this.isAutoApprove = isAutoApprove;
		this.isReqDifferentApprove = isReqDifferentApprove;
		this.recordStatus = recordStatus;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public CpStepActionDefinition getStepActionDefinition() {
		return stepActionDefinition;
	}

	public void setStepActionDefinition(CpStepActionDefinition stepActionDefinition) {
		this.stepActionDefinition = stepActionDefinition;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public Boolean getIsAutoApprove() {
		return isAutoApprove;
	}

	public void setIsAutoApprove(Boolean isAutoApprove) {
		this.isAutoApprove = isAutoApprove;
	}

	public Boolean getIsReqDifferentApprove() {
		return isReqDifferentApprove;
	}

	public void setIsReqDifferentApprove(Boolean isReqDifferentApprove) {
		this.isReqDifferentApprove = isReqDifferentApprove;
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
		if (!(other instanceof CpMemberStepActionDef))
			return false;

		CpMemberStepActionDef castOther = (CpMemberStepActionDef) other;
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