package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "DENOM_UPDATE_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class DenomUpdateEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[DENOM_UPDATE_ENTRIES] tablosundaki [REF_NO] kolonu zorunlu bir alandır.")
	@Column(name = "REF_NO")
	private String refNo;

	@NotNull(message = "[DENOM_UPDATE_ENTRIES] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[DENOM_UPDATE_ENTRIES] tablosundaki [ENTRY_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "ENTRY_DATE")
	private Date entryDate;

	@Column(name = "LOG_DATE")
	private Date approveDate;

	@NotNull(message = "[DENOM_UPDATE_ENTRIES] tablosundaki [USERCODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "USERCODE_OID")
	private String enterUsercodeOid;

	@Column(name = "APPROVE_USERCODE_OID")
	private String approveUsercodeOid;

	@NotNull(message = "[DENOM_UPDATE_ENTRIES] tablosundaki [ISIN_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_OID")
	private String isinOid;

	@Column(name = "NOMINEE_BEARER")
	private String nomineeBearer;

	@Column(name = "DIVIDENT_COUPONNO")
	private String dividentCouponno;

	@Column(name = "PREEMPTIVE_COUPONNO")
	private String preemptiveCouponno;

	@Column(name = "CANCEL_STAT")
	private String cancelStat;

	@Column(name = "DESTRUCTION_STAT")
	private String destructionStat;

	@Column(name = "DEMATERIALIZATION_STAT")
	private String dematerializationStat;

	@Column(name = "CMB_REC_STAT")
	private String cmbRecStat;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@NotNull(message = "[DENOM_UPDATE_ENTRIES] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public DenomUpdateEntry(String refNo, String opStat, Date entryDate, String usercodeOid, String isinOid,
	        String nomineeBearer, String dividentCouponno, String preemptiveCouponno, String cancelStat, String msgIdOid,
	        String destructionStat, String dematerializationStat, String cmbRecStat, String addDefCodeOid, String recordStatus) {
		this.refNo = refNo;
		this.entryDate = entryDate;
		this.isinOid = isinOid;
		this.nomineeBearer = nomineeBearer;
		this.dividentCouponno = dividentCouponno;
		this.preemptiveCouponno = preemptiveCouponno;
		this.cancelStat = cancelStat;
		this.destructionStat = destructionStat;
		this.dematerializationStat = dematerializationStat;
		this.cmbRecStat = cmbRecStat;
		this.addDefCodeOid = addDefCodeOid;
		this.recordStatus = recordStatus;
		this.opStat = opStat;
		this.msgIdOid = msgIdOid;
	}

	/** default constructor */
	public DenomUpdateEntry() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRefNo() {
		return this.refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}

	public Date getEntryDate() {
		return this.entryDate;
	}

	public void setEntryDate(Date entryDate) {
		this.entryDate = entryDate;
	}

	public String getIsinOid() {
		return this.isinOid;
	}

	public void setIsinOid(String isinOid) {
		this.isinOid = isinOid;
	}

	public String getNomineeBearer() {
		return this.nomineeBearer;
	}

	public void setNomineeBearer(String nomineeBearer) {
		this.nomineeBearer = nomineeBearer;
	}

	public String getDividentCouponno() {
		return this.dividentCouponno;
	}

	public void setDividentCouponno(String dividentCouponno) {
		this.dividentCouponno = dividentCouponno;
	}

	public String getPreemptiveCouponno() {
		return this.preemptiveCouponno;
	}

	public void setPreemptiveCouponno(String preemptiveCouponno) {
		this.preemptiveCouponno = preemptiveCouponno;
	}

	public String getCancelStat() {
		return this.cancelStat;
	}

	public void setCancelStat(String cancelStat) {
		this.cancelStat = cancelStat;
	}

	public String getDestructionStat() {
		return this.destructionStat;
	}

	public void setDestructionStat(String destructionStat) {
		this.destructionStat = destructionStat;
	}

	public String getDematerializationStat() {
		return this.dematerializationStat;
	}

	public void setDematerializationStat(String dematerializationStat) {
		this.dematerializationStat = dematerializationStat;
	}

	public String getCmbRecStat() {
		return this.cmbRecStat;
	}

	public void setCmbRecStat(String cmbRecStat) {
		this.cmbRecStat = cmbRecStat;
	}

	public String getAddDefCodeOid() {
		return this.addDefCodeOid;
	}

	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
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
		if (!(other instanceof DenomUpdateEntry))
			return false;
		DenomUpdateEntry castOther = (DenomUpdateEntry) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public Date getApproveDate() {
		return approveDate;
	}

	public void setApproveDate(Date approveDate) {
		this.approveDate = approveDate;
	}

	public String getApproveUsercodeOid() {
		return approveUsercodeOid;
	}

	public void setApproveUsercodeOid(String approveUsercodeOid) {
		this.approveUsercodeOid = approveUsercodeOid;
	}

	public String getEnterUsercodeOid() {
		return enterUsercodeOid;
	}

	public void setEnterUsercodeOid(String enterUsercodeOid) {
		this.enterUsercodeOid = enterUsercodeOid;
	}

}
