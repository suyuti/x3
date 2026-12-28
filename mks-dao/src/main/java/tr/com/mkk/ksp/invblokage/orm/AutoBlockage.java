package tr.com.mkk.ksp.invblokage.orm;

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
@Table(name = "AUTO_BLOCKAGES")
@Where(clause = "RECORD_STATUS='A'")
public class AutoBlockage implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[AUTO_BLOCKAGES] tablosundaki [BLOKAGE_ID] kolonu zorunlu bir alandır.")
	@Column(name = "BLOKAGE_ID")
	private BigDecimal blokageId;

	@NotNull(message = "[AUTO_BLOCKAGES] tablosundaki [REGISTRY_NO_OID] kolonu zorunlu bir alandır.")
	@Column(name = "REGISTRY_NO_OID")
	private String invOid;

	@Column(name = "CSD_ACC_ID_OID")
	private String accOid;

	@Column(name = "MBR_ID_OID")
	private String mbrOid;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@Column(name = "BLOCKAGE_CLASS")
	private Integer blockageClass;

	@Column(name = "BLOCKAGE_TYPE")
	private String blockageType;

	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "DET_CLASS_CODE")
	private String detClassCode;

	@Column(name = "BLK_START_DATE")
	@Convert(converter = DateStringConverter.class)
	private String blkStartDate;

	@Column(name = "BLK_END_DATE")
	@Convert(converter = DateStringConverter.class)
	private String blkEndDate;

	@Column(name = "BLOKAGE_DATE")
	@Convert(converter = DateStringConverter.class)
	private String blokageDate;

	@Column(name = "BLOKAGE_TIME")
	private String blokageTime;

	@Column(name = "OP_STAT")
	private String status;

	@Column(name = "MSG_ID_OID")
	private String msgOid;

	@Column(name = "CANCEL_MSG_ID_OID")
	private String cancelMsgOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** default constructor */
	public AutoBlockage() {
	}

	/** minimal constructor */
	public AutoBlockage(String invOid) {
		this.invOid = invOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getBlokageId() {
		return this.blokageId;
	}

	public void setBlokageId(BigDecimal blokageId) {
		this.blokageId = blokageId;
	}

	public String getInvOid() {
		return this.invOid;
	}

	public void setInvOid(String invOid) {
		this.invOid = invOid;
	}

	public String getAccOid() {
		return this.accOid;
	}

	public void setAccOid(String accOid) {
		this.accOid = accOid;
	}

	public String getMbrOid() {
		return this.mbrOid;
	}

	public void setMbrOid(String mbrOid) {
		this.mbrOid = mbrOid;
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

	public String getBlockageType() {
		return this.blockageType;
	}

	public void setBlockageType(String blockageType) {
		this.blockageType = blockageType;
	}

	public Integer getBlockageClass() {
		return this.blockageClass;
	}

	public void setBlockageClass(Integer blockageClass) {
		this.blockageClass = blockageClass;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getDetClassCode() {
		return this.detClassCode;
	}

	public void setDetClassCode(String detClassCode) {
		this.detClassCode = detClassCode;
	}

	public String getBlkStartDate() {
		return this.blkStartDate;
	}

	public void setBlkStartDate(String blkStartDate) {
		this.blkStartDate = blkStartDate;
	}

	public String getBlkEndDate() {
		return this.blkEndDate;
	}

	public void setBlkEndDate(String blkEndDate) {
		this.blkEndDate = blkEndDate;
	}

	public String getBlokageDate() {
		return blokageDate;
	}

	public void setBlokageDate(String blokageDate) {
		this.blokageDate = blokageDate;
	}

	public String getBlokageTime() {
		return this.blokageTime;
	}

	public void setBlokageTime(String blokageTime) {
		this.blokageTime = blokageTime;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getMsgOid() {
		return this.msgOid;
	}

	public void setMsgOid(String msgOid) {
		this.msgOid = msgOid;
	}

	public String getCancelMsgOid() {
		return this.cancelMsgOid;
	}

	public void setCancelMsgOid(String cancelMsgOid) {
		this.cancelMsgOid = cancelMsgOid;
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
		if (!(other instanceof AutoBlockage))
			return false;
		AutoBlockage castOther = (AutoBlockage) other;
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
