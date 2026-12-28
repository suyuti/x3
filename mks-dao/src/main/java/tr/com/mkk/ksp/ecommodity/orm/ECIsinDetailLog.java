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
@Table(name = "EC_ISIN_DETAIL_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class ECIsinDetailLog implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[EC_ISIN_DETAIL_LOGS] tablosundaki [COMM_TYPE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "COMM_TYPE_OID")
	private String commTypeOid;

	@Column(name = "COMM_CLASS_OID")
	private String commClassOid;

	@Column(name = "COMM_GROUP_OID")
	private String commGroupOid;

	@Column(name = "COMM_SUBGROUP_OID")
	private String commSubGroupOid;

	@Column(name = "LAST_DEPOSIT_DATE")
	private Date lastDepositDate;

	@Column(name = "HARVEST_DATE")
	private String harvestDate;

	@NotNull(message = "[EC_ISIN_DETAIL_LOGS] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[EC_ISIN_DETAIL_LOGS] tablosundaki [BRANCH_OID] kolonu zorunlu bir alandır.")
	@Column(name = "BRANCH_OID")
	private String branchOid;

	@NotNull(message = "[EC_ISIN_DETAIL_LOGS] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	@NotNull(message = "[EC_ISIN_DETAIL_LOGS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[EC_ISIN_DETAIL_LOGS] tablosundaki [OP_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_DATE")
	private Date opDate;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	@Column(name = "APP_CANC_MSG_ID_OID")
	private String appCancMsgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;
	
	@Column(name = "ORIGIN")
	private String origin;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ISIN_DETAIL_OID")
	private ECIsinDetail ecIsinDetail;
	
	@Column(name = "PRODUCTION_DATE")
	private Date productionDate;

	/** full constructor */
	public ECIsinDetailLog(String commTypeOid, String commClassOid, String commGroupOid, String commSubGroupOid, Date lastDepositDate,
	        String harvestDate, String opType, String opStat, Date opDate, String entryMsgIdOid, String appCancMsgIdOid, String recordStatus,
	        tr.com.mkk.ksp.ecommodity.orm.ECIsinDetail ecIsinDetail, String isinMicOid, String branchOid, Date productionDate) {
		this.commTypeOid = commTypeOid;
		this.commClassOid = commClassOid;
		this.commGroupOid = commGroupOid;
		this.commSubGroupOid = commSubGroupOid;
		this.lastDepositDate = lastDepositDate;
		this.harvestDate = harvestDate;
		this.opType = opType;
		this.opStat = opStat;
		this.opDate = opDate;
		this.entryMsgIdOid = entryMsgIdOid;
		this.appCancMsgIdOid = appCancMsgIdOid;
		this.recordStatus = recordStatus;
		this.ecIsinDetail = ecIsinDetail;
		this.isinMicOid = isinMicOid;
		this.branchOid = branchOid;
		this.productionDate = productionDate;
	}

	/** default constructor */
	public ECIsinDetailLog() {
	}

	/** minimal constructor */
	public ECIsinDetailLog(String commTypeOid, String opType, String opStat, Date opDate) {
		this.commTypeOid = commTypeOid;
		this.opType = opType;
		this.opStat = opStat;
		this.opDate = opDate;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getCommTypeOid() {
		return this.commTypeOid;
	}

	public void setCommTypeOid(String commTypeOid) {
		this.commTypeOid = commTypeOid;
	}

	public String getCommClassOid() {
		return this.commClassOid;
	}

	public void setCommClassOid(String commClassOid) {
		this.commClassOid = commClassOid;
	}

	public String getCommGroupOid() {
		return this.commGroupOid;
	}

	public void setCommGroupOid(String commGroupOid) {
		this.commGroupOid = commGroupOid;
	}

	public String getCommSubGroupOid() {
		return this.commSubGroupOid;
	}

	public void setCommSubGroupOid(String commSubGroupOid) {
		this.commSubGroupOid = commSubGroupOid;
	}

	public Date getLastDepositDate() {
		return this.lastDepositDate;
	}

	public void setLastDepositDate(Date lastDepositDate) {
		this.lastDepositDate = lastDepositDate;
	}

	public String getHarvestDate() {
		return this.harvestDate;
	}

	public void setHarvestDate(String harvestDate) {
		this.harvestDate = harvestDate;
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

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getBranchOid() {
		return this.branchOid;
	}

	public void setBranchOid(String branchOid) {
		this.branchOid = branchOid;
	}

	public String getOrigin() {
		return origin;
	}

	public void setOrigin(String origin) {
		this.origin = origin;
	}

	public tr.com.mkk.ksp.ecommodity.orm.ECIsinDetail getEcIsinDetail() {
		return this.ecIsinDetail;
	}

	public void setEcIsinDetail(tr.com.mkk.ksp.ecommodity.orm.ECIsinDetail ecIsinDetail) {
		this.ecIsinDetail = ecIsinDetail;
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
		if (!(other instanceof ECIsinDetailLog))
			return false;
		ECIsinDetailLog castOther = (ECIsinDetailLog) other;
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
