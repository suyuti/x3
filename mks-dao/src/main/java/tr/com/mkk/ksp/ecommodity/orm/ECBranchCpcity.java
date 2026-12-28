package tr.com.mkk.ksp.ecommodity.orm;

import java.io.Serializable;
import java.math.BigDecimal;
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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "EC_BRANCH_CPCITY")
@Where(clause = "RECORD_STATUS='A'")
public class ECBranchCpcity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[EC_BRANCH_CPCITY] tablosundaki [SEC_TYPE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SEC_TYPE_OID")
	private String secTypeOid;

	@NotNull(message = "[EC_BRANCH_CPCITY] tablosundaki [CAPACITY] kolonu zorunlu bir alandır.")
	@Column(name = "CAPACITY")
	private BigDecimal capacity;

	@NotNull(message = "[EC_BRANCH_CPCITY] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[EC_BRANCH_CPCITY] tablosundaki [OP_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_DATE")
	private Date opDate;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	@Column(name = "APP_CANC_MSG_ID_OID")
	private String appCancMsgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "OP_MBR_USERCODE_OID")
	private String opMbrUserOid;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "BRANCH_OID")
	private ECBranch branch;

	/** default constructor */
	public ECBranchCpcity() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public ECBranch getBranch() {
		return branch;
	}

	public void setBranch(ECBranch branch) {
		this.branch = branch;
	}

	public String getBranchOid() {
		return this.branch != null ? this.branch.getObjid() : null;
	}

	public String getSecTypeOid() {
		return this.secTypeOid;
	}

	public void setSecTypeOid(String secTypeOid) {
		this.secTypeOid = secTypeOid;
	}

	public BigDecimal getCapacity() {
		return this.capacity;
	}

	public void setCapacity(BigDecimal capacity) {
		this.capacity = capacity;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public Date getOpDate() {
		return this.opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public String getEntryMsgIdOid() {
		return this.entryMsgIdOid;
	}

	public void setEntryMsgIdOid(String entryMsgIdOid) {
		this.entryMsgIdOid = entryMsgIdOid;
	}

	public String getAppCancMsgIdOid() {
		return this.appCancMsgIdOid;
	}

	public void setAppCancMsgIdOid(String appCancMsgIdOid) {
		this.appCancMsgIdOid = appCancMsgIdOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getOpMbrUserOid() {
		return this.opMbrUserOid;
	}

	public void setOpMbrUserOid(String opMbrUserOid) {
		this.opMbrUserOid = opMbrUserOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ECBranchCpcity))
			return false;
		ECBranchCpcity castOther = (ECBranchCpcity) other;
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
