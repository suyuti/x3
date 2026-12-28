package tr.com.mkk.ksp.ecommodity.orm;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "ELUS_ISIN_ENTRY")
@Where(clause = "RECORD_STATUS='A'")
public class ElusIsinEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "ISIN")
	private String isin;
	
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;
	
	@Column(name = "REFERENCE")
	private String reference;
	
	@Column(name = "REFUSE_REASON")
	private String refuseReason;	
	
	@Column(name = "ELUS_ISIN_ENTRY_OID")
	private String elusIsinEntryOid;
	
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;	
	
	@Column(name = "ISIN_DESC")
	private String isinDesc;

	@Column(name = "BIST_CODE")
	private String bistCode;
	
	@Column(name = "TVS_CODE")
	private String tvsCode;
	
	@NotNull(message = "[ELUS_ISIN_ENTRY] tablosundaki [DET_CLASS_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "DET_CLASS_CODE")
	private String detClassCode;
	
	@Column(name = "CFI")
	private String cfi;	
	
	@Column(name = "LAST_DEPOSIT_DATE")
	private Date lastDepositDate;
	
	@Column(name = "OP_DATE")
	private Date opDate;

	@Column(name = "HARVEST_DATE")
	private String harvestDate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "ORIGIN")
	private String origin;
	
	@Column(name = "OP_TYPE")
	private String opType;
	
	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "ERROR_CODE")
	private String errorCode;
	
	@Column(name = "ERROR_DESC")
	private String errorDesc;
	
	@Column(name = "REQUEST")
	private String request;
	
	@Column(name = "RESPONSE")
	private String response;
	
	@Column(name = "PRODUCTION_DATE")
	private Date productionDate;
	
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "BRANCH_OID")
	private ECBranch branch;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "COMM_TYPE_OID")
	private ECCommodityType commType;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "COMM_CLASS_OID")
	private ECCommClass commClass;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "COMM_GROUP_OID")
	private ECCommGroup commGroup;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "COMM_SUBGROUP_OID")
	private ECCommSubGroup commSubGroup;
	
	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;
	
	@Column(name = "CANCEL_MSG_ID_OID")
	private String cancelMsgIdOid;
	
	@Column(name = "APPROVE_MSG_ID_OID")
	private String approveMsgIdOid;

	/** default constructor */
	public ElusIsinEntry() {
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public String getIsinMicOid() {
		return isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getReference() {
		return reference;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

	public String getRefuseReason() {
		return refuseReason;
	}

	public void setRefuseReason(String refuseReason) {
		this.refuseReason = refuseReason;
	}

	public String getElusIsinEntryOid() {
		return elusIsinEntryOid;
	}

	public void setElusIsinEntryOid(String elusIsinEntryOid) {
		this.elusIsinEntryOid = elusIsinEntryOid;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getIsinDesc() {
		return isinDesc;
	}

	public void setIsinDesc(String isinDesc) {
		this.isinDesc = isinDesc;
	}

	public String getBistCode() {
		return bistCode;
	}

	public void setBistCode(String bistCode) {
		this.bistCode = bistCode;
	}

	public String getTvsCode() {
		return tvsCode;
	}

	public void setTvsCode(String tvsCode) {
		this.tvsCode = tvsCode;
	}

	public String getDetClassCode() {
		return detClassCode;
	}

	public void setDetClassCode(String detClassCode) {
		this.detClassCode = detClassCode;
	}

	public String getCfi() {
		return cfi;
	}

	public void setCfi(String cfi) {
		this.cfi = cfi;
	}

	public Date getLastDepositDate() {
		return lastDepositDate;
	}

	public void setLastDepositDate(Date lastDepositDate) {
		this.lastDepositDate = lastDepositDate;
	}

	public Date getOpDate() {
		return opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public String getHarvestDate() {
		return harvestDate;
	}

	public void setHarvestDate(String harvestDate) {
		this.harvestDate = harvestDate;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getOrigin() {
		return origin;
	}

	public void setOrigin(String origin) {
		this.origin = origin;
	}

	public String getOpType() {
		return opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	public String getErrorDesc() {
		return errorDesc;
	}

	public void setErrorDesc(String errorDesc) {
		this.errorDesc = errorDesc;
	}

	public String getRequest() {
		return request;
	}

	public void setRequest(String request) {
		this.request = request;
	}

	public String getResponse() {
		return response;
	}

	public void setResponse(String response) {
		this.response = response;
	}

	public ECBranch getBranch() {
		return branch;
	}

	public void setBranch(ECBranch branch) {
		this.branch = branch;
	}

	public ECCommodityType getCommType() {
		return commType;
	}

	public void setCommType(ECCommodityType commType) {
		this.commType = commType;
	}

	public ECCommClass getCommClass() {
		return commClass;
	}

	public void setCommClass(ECCommClass commClass) {
		this.commClass = commClass;
	}

	public ECCommGroup getCommGroup() {
		return commGroup;
	}

	public void setCommGroup(ECCommGroup commGroup) {
		this.commGroup = commGroup;
	}

	public ECCommSubGroup getCommSubGroup() {
		return commSubGroup;
	}

	public void setCommSubGroup(ECCommSubGroup commSubGroup) {
		this.commSubGroup = commSubGroup;
	}

	public String getEntryMsgIdOid() {
		return entryMsgIdOid;
	}

	public void setEntryMsgIdOid(String entryMsgIdOid) {
		this.entryMsgIdOid = entryMsgIdOid;
	}

	public String getCancelMsgIdOid() {
		return cancelMsgIdOid;
	}

	public void setCancelMsgIdOid(String cancelMsgIdOid) {
		this.cancelMsgIdOid = cancelMsgIdOid;
	}

	public String getApproveMsgIdOid() {
		return approveMsgIdOid;
	}

	public void setApproveMsgIdOid(String approveMsgIdOid) {
		this.approveMsgIdOid = approveMsgIdOid;
	}
	
	public Date getProductionDate() {
		return productionDate;
	}
	
	public void setProductionDate(Date productionDate) {
		this.productionDate = productionDate;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ElusIsinEntry))
			return false;
		ElusIsinEntry castOther = (ElusIsinEntry) other;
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