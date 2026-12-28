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
@Table(name = "II_CI_SETTLEMENT_DC")
@Where(clause = "RECORD_STATUS='A'")
public class IiCiSettlementDc implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "INST_DATE")
	@Convert(converter = DateStringConverter.class)
	private String instDate;

	@Column(name = "INST_ID")
	private long instId;

	@Column(name = "SETTLEMENT_DATE")
	@Convert(converter = DateStringConverter.class)
	private String settlementDate;

	@Column(name = "DC_FLAG")
	private String dcFlag;

	@Column(name = "NET_AMOUNT")
	private BigDecimal netAmount;

	@NotNull(message = "[II_CI_SETTLEMENT_DC] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@NotNull(message = "[II_CI_SETTLEMENT_DC] tablosundaki [CUSTD_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "CUSTD_MBR_ID_OID")
	private String custMbrIdOid;

	@NotNull(message = "[II_CI_SETTLEMENT_DC] tablosundaki [CSD_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "CSD_ACC_ID_OID")
	private String csdAccIdOid;

	@NotNull(message = "[II_CI_SETTLEMENT_DC] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[II_CI_SETTLEMENT_DC] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "SETTLEMENT_TYPE")
	private String settlementType;

	@Column(name = "CCP_FLAG")
	private String ccpFlag;

	/** full constructor */
	public IiCiSettlementDc(String instDate, long instId, String settlementDate, String dcFlag, BigDecimal netAmount, String mbrIdOid,
	        String custMbrIdOid, String csdAccIdOid, String isinMicOid, String addDefCodeOid, String recordStatus, String settlementType, String ccpFlag) {
		this.instDate = instDate;
		this.instId = instId;
		this.settlementDate = settlementDate;
		this.dcFlag = dcFlag;
		this.netAmount = netAmount;
		this.mbrIdOid = mbrIdOid;
		this.custMbrIdOid = custMbrIdOid;
		this.csdAccIdOid = csdAccIdOid;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
		this.recordStatus = recordStatus;
		this.settlementType = settlementType;
		this.ccpFlag = ccpFlag;
	}

	/** default constructor */
	public IiCiSettlementDc() {
	}

	/** minimal constructor */
	public IiCiSettlementDc(String mbrIdOid, String custMbrIdOid, String csdAccIdOid, String isinMicOid, String addDefCodeOid) {
		this.mbrIdOid = mbrIdOid;
		this.custMbrIdOid = custMbrIdOid;
		this.csdAccIdOid = csdAccIdOid;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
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

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getCustMbrIdOid() {
		return this.custMbrIdOid;
	}

	public void setCustMbrIdOid(String custMbrIdOid) {
		this.custMbrIdOid = custMbrIdOid;
	}

	public String getCsdAccIdOid() {
		return this.csdAccIdOid;
	}

	public void setCsdAccIdOid(String csdAccIdOid) {
		this.csdAccIdOid = csdAccIdOid;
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

	public boolean equals(Object other) {
		if (!(other instanceof IiCiSettlementDc))
			return false;
		IiCiSettlementDc castOther = (IiCiSettlementDc) other;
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
