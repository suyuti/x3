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

import tr.com.mkk.ksp.securities.orm.IsinsMic;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "EC_ISIN_DETAIL")
@Where(clause = "RECORD_STATUS='A'")
public class ECIsinDetail implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "LAST_DEPOSIT_DATE")
	private Date lastDepositDate;

	@Column(name = "HARVEST_DATE")
	private String harvestDate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "NET_STOCK_AMOUNT ")
	private BigDecimal netStockAmount;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ISIN_MIC_OID")
	private IsinsMic isinMic;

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

	@Column(name = "ORIGIN")
	private String origin;

	@Column(name = "ISIN_CREATION_DATE")
	private Date isinCreationDate;

	@Column(name = "CREATION_DATE")
	private Date creationDate;

	@Column(name = "IS_LAST_DEPOSIT_DATE_UPDATED")
	private String isLastDepositDateUpdated;

	@Column(name = "EC_ISIN_DETAIL_ID")
	@NotNull
	private BigDecimal ecIsinDetailId;
	
	@Column(name = "PRODUCTION_DATE")
	private Date productionDate;
	
	/** full constructor */
	public ECIsinDetail(Date lastDepositDate, String harvestDate, String recordStatus, BigDecimal netStockAmount,
					IsinsMic isinMic, tr.com.mkk.ksp.ecommodity.orm.ECBranch branch,
					tr.com.mkk.ksp.ecommodity.orm.ECCommodityType commType,
					tr.com.mkk.ksp.ecommodity.orm.ECCommClass commClass,
					tr.com.mkk.ksp.ecommodity.orm.ECCommGroup commGroup,
					tr.com.mkk.ksp.ecommodity.orm.ECCommSubGroup commSubGroup , Date productionDate )  {
		this.lastDepositDate = lastDepositDate;
		this.harvestDate = harvestDate;
		this.recordStatus = recordStatus;
		this.netStockAmount = netStockAmount;
		this.isinMic = isinMic;
		this.branch = branch;
		this.commType = commType;
		this.commClass = commClass;
		this.commGroup = commGroup;
		this.commSubGroup = commSubGroup;
		this.productionDate = productionDate;
	}

	/** default constructor */
	public ECIsinDetail() {	
	}

	/** minimal constructor  */
	public ECIsinDetail(IsinsMic isinMic, tr.com.mkk.ksp.ecommodity.orm.ECBranch branch,
					tr.com.mkk.ksp.ecommodity.orm.ECCommodityType commType,
					tr.com.mkk.ksp.ecommodity.orm.ECCommClass commClass,
					tr.com.mkk.ksp.ecommodity.orm.ECCommGroup commGroup,
					tr.com.mkk.ksp.ecommodity.orm.ECCommSubGroup commSubGroup, Date productionDate) {
		this.isinMic = isinMic;
		this.branch = branch;
		this.commType = commType;
		this.commClass = commClass;
		this.commGroup = commGroup;
		this.commSubGroup = commSubGroup;
		this.productionDate = productionDate;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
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

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public BigDecimal getNetStockAmount() {
		return this.netStockAmount;
	}

	public void setNetStockAmount(BigDecimal netStockAmount) {
		this.netStockAmount = netStockAmount;
	}

	public IsinsMic getIsinMic() {
		return this.isinMic;
	}

	public void setIsinMic(IsinsMic isinMic) {
		this.isinMic = isinMic;
	}

	public tr.com.mkk.ksp.ecommodity.orm.ECBranch getBranch() {
		return this.branch;
	}

	public void setBranch(tr.com.mkk.ksp.ecommodity.orm.ECBranch branch) {
		this.branch = branch;
	}

	public tr.com.mkk.ksp.ecommodity.orm.ECCommodityType getCommType() {
		return this.commType;
	}

	public void setCommType(tr.com.mkk.ksp.ecommodity.orm.ECCommodityType commType) {
		this.commType = commType;
	}

	public tr.com.mkk.ksp.ecommodity.orm.ECCommClass getCommClass() {
		return this.commClass;
	}

	public void setCommClass(tr.com.mkk.ksp.ecommodity.orm.ECCommClass commClass) {
		this.commClass = commClass;
	}

	public tr.com.mkk.ksp.ecommodity.orm.ECCommGroup getCommGroup() {
		return this.commGroup;
	}

	public void setCommGroup(tr.com.mkk.ksp.ecommodity.orm.ECCommGroup commGroup) {
		this.commGroup = commGroup;
	}

	public tr.com.mkk.ksp.ecommodity.orm.ECCommSubGroup getCommSubGroup() {
		return this.commSubGroup;
	}

	public void setCommSubGroup(tr.com.mkk.ksp.ecommodity.orm.ECCommSubGroup commSubGroup) {
		this.commSubGroup = commSubGroup;
	}

	public String getOrigin() {
		return origin;
	}

	public void setOrigin(String origin) {
		this.origin = origin;
	}

	public Date getIsinCreationDate() {
		return isinCreationDate != null ? isinCreationDate : creationDate;
	}

	public void setIsinCreationDate(Date isinCreationDate) {
		this.isinCreationDate = isinCreationDate;
	}

	public void setCreationDate(Date creationDate) {
		this.creationDate = creationDate;
	}

	public String getIsLastDepositDateUpdated() {
		return isLastDepositDateUpdated;
	}

	public void setIsLastDepositDateUpdated(String isLastDepositDateUpdated) {
		this.isLastDepositDateUpdated = isLastDepositDateUpdated;
	}

	public BigDecimal getEcIsinDetailId() {
		return ecIsinDetailId;
	}
	
	public void setEcIsinDetailId(BigDecimal ecIsinDetailId) {
		this.ecIsinDetailId=ecIsinDetailId;
	}

	public boolean isLastDepositDateUpdated() {
		return "Y".equals(isLastDepositDateUpdated);
	}
	
	public Date getProductionDate() {
		return productionDate;
	}

	public void setProductionDate(Date productionDate) {
		this.productionDate = productionDate;
	}

	public String toString() {
		return new ToStringBuilder(this).append("objid", getObjid()).toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ECIsinDetail))
			return false;
		ECIsinDetail castOther = (ECIsinDetail) other;
		return new EqualsBuilder().append(this.getObjid(), castOther.getObjid()).isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder().append(getObjid()).toHashCode();
	}

}
