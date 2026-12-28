package tr.com.mkk.ksp.trade.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "II_SETTLEMENT_DC")
@Where(clause = "RECORD_STATUS='A'")
public class IiSettlementDc implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "SETTLEMENT_DATE")
	@Convert(converter = DateStringConverter.class)
	private String settlementDate;

	@Column(name = "DC_FLAG")
	private String dcFlag;

	@Column(name = "NET_AMOUNT")
	private BigDecimal netAmount;

	@Column(name = "FIRST_AMOUNT")
	private BigDecimal firstAmount;

	@Column(name = "INST_DATE")
	@Convert(converter = DateStringConverter.class)
	private String instDate;

	@Column(name = "INST_ID")
	private long instId;

	@NotNull(message = "[II_SETTLEMENT_DC] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@NotNull(message = "[II_SETTLEMENT_DC] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[II_SETTLEMENT_DC] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "SETTLEMENT_TYPE")
	private String settlementType;

	@Column(name = "CCP_FLAG")
	private String ccpFlag;
	
	@Column(name = "BP_FLAG")
	private String bpFlag;

	/** full constructor */
	public IiSettlementDc(String settlementDate, String dcFlag, BigDecimal netAmount, BigDecimal firstAmount, String instDate, long instId,
	        String mbrIdOid, String isinMicOid, String addDefCodeOid, String recordStatus, String settlementType, String ccpFlag) {
		this.settlementDate = settlementDate;
		this.dcFlag = dcFlag;
		this.netAmount = netAmount;
		this.firstAmount = firstAmount;
		this.instDate = instDate;
		this.instId = instId;
		this.mbrIdOid = mbrIdOid;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
		this.recordStatus = recordStatus;
		this.settlementType = settlementType;
		this.ccpFlag = ccpFlag;
	}

	/** default constructor */
	public IiSettlementDc() {
	}

	/** minimal constructor */
	public IiSettlementDc(long instId, String mbrIdOid, String isinMicOid, String addDefCodeOid) {
		this.instId = instId;
		this.mbrIdOid = mbrIdOid;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getSettlementDate() {
		return this.settlementDate;
	}

	public void setSettlementDate(String settlementDate) {
		this.settlementDate = settlementDate;
	}

	public String getDcFlag() {
		return this.dcFlag;
	}

	public void setDcFlag(String dcFlag) {
		this.dcFlag = dcFlag;
	}

	public BigDecimal getNetAmount() {
		return this.netAmount;
	}

	public void setNetAmount(BigDecimal netAmount) {
		this.netAmount = netAmount;
	}

	public BigDecimal getFirstAmount() {
		return this.firstAmount;
	}

	public void setFirstAmount(BigDecimal firstAmount) {
		this.firstAmount = firstAmount;
	}

	public String getInstDate() {
		return this.instDate;
	}

	public void setInstDate(String instDate) {
		this.instDate = instDate;
	}

	public long getInstId() {
		return this.instId;
	}

	public void setInstId(long instId) {
		this.instId = instId;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getAddDefCodeOid() {
		return this.addDefCodeOid;
	}

	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getSettlementType() {
		return this.settlementType;
	}

	public void setSettlementType(String settlementType) {
		this.settlementType = settlementType;
	}

	public String getCcpFlag() {
		return this.ccpFlag;
	}

	public void setCcpFlag(String ccpFlag) {
		this.ccpFlag = ccpFlag;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}
	
	/**
	 * @return the bpFlag
	 */
	public String getBpFlag() {
		return bpFlag;
	}

	/**
	 * @param bpFlag the bpFlag to set
	 */
	public void setBpFlag(String bpFlag) {
		this.bpFlag = bpFlag;
	}

	public boolean equals(Object other) {
		if (!(other instanceof IiSettlementDc))
			return false;
		IiSettlementDc castOther = (IiSettlementDc) other;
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
