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
@Table(name = "EC_BRANCH_SUB_CAPACITY")
@Where(clause = "RECORD_STATUS='A'")
public class ECBranchSubCapacity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[EC_BRANCH_SUB_CAPACITY] tablosundaki [CAPACITY] kolonu zorunlu bir alandır.")
	@Column(name = "CAPACITY")
	private BigDecimal capacity;

	@NotNull(message = "[EC_BRANCH_SUB_CAPACITY] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[EC_BRANCH_SUB_CAPACITY] tablosundaki [OP_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_DATE")
	private Date opDate;

	@Column(name = "ENTRY_MSG_OID")
	private String entryMsgOid;

	@Column(name = "APPROVE_MSG_OID")
	private String approveMsgOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "BRANCH_CAPACITY_OID")
	private ECBranchCpcity branchCapacity;
	
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "COMM_TYPE_OID")
	private ECCommodityType commodityType;
	
	@Column(name = "STOCK_AMOUNT")
	private BigDecimal stockAmount;
	
	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getCapacity() {
		return capacity;
	}

	public void setCapacity(BigDecimal capacity) {
		this.capacity = capacity;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public Date getOpDate() {
		return opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public String getEntryMsgOid() {
		return entryMsgOid;
	}

	public void setEntryMsgOid(String entryMsgOid) {
		this.entryMsgOid = entryMsgOid;
	}

	public String getApproveMsgOid() {
		return approveMsgOid;
	}

	public void setApproveMsgOid(String approveMsgOid) {
		this.approveMsgOid = approveMsgOid;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public ECBranchCpcity getBranchCapacity() {
		return branchCapacity;
	}

	public void setBranchCapacity(ECBranchCpcity branchCapacity) {
		this.branchCapacity = branchCapacity;
	}

	public ECCommodityType getCommodityType() {
		return commodityType;
	}

	public void setCommodityType(ECCommodityType commodityType) {
		this.commodityType = commodityType;
	}
	
	public BigDecimal getStockAmount() {
		return stockAmount != null ? stockAmount : BigDecimal.ZERO;
	}

	public void setStockAmount(BigDecimal stockAmount) {
		this.stockAmount = stockAmount;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ECBranchSubCapacity))
			return false;
		
		ECBranchSubCapacity castOther = (ECBranchSubCapacity) other;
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