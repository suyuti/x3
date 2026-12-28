package tr.com.mkk.ksp.ecommodity.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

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
@Table(name = "EC_EXCH_CONTRACTS_DEPOSITORY")
@Where(clause = "RECORD_STATUS='A'")
public class ECExchangeContractsDepository implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "TB_NAME")
	private String commercialExchangeName;

	@Column(name = "TB_ORDER_SEQ")
	private String tbOrderSeqNo;

	@Column(name = "ORDER_SEQ")
	private String orderSeqNo;

	@Column(name = "FILE_NAME")
	private String fileName;

	@Column(name = "FILE_DATE")
	@Convert(converter = DateStringConverter.class)
	private String fileDate;

	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "DEPOSITORY_COUNT")
	private BigDecimal depositoryCount;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "FILE_ROW")
	private String fileRow;

	@Column(name = "FILE_CREATED")
	private Boolean fileCreated;

	/** full constructor */
	public ECExchangeContractsDepository(String fileDate, String commercialExchangeName, String tbOrderSeqNo, String orderSeqNo,
	        String recordStatus, BigDecimal amount, BigDecimal depositoryCount, String fileName, Date creationDate) {
		this.fileDate = fileDate;
		this.commercialExchangeName = commercialExchangeName;
		this.orderSeqNo = orderSeqNo;
		this.tbOrderSeqNo = tbOrderSeqNo;
		this.recordStatus = recordStatus;
		this.amount = amount;
		this.depositoryCount = depositoryCount;
		this.fileName = fileName;
	}

	/** default constructor */
	public ECExchangeContractsDepository() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getFileDate() {
		return fileDate;
	}

	public void setFileDate(String fileDate) {
		this.fileDate = fileDate;
	}

	public String getCommercialExchangeName() {
		return commercialExchangeName;
	}

	public void setCommercialExchangeName(String commercialExchangeName) {
		this.commercialExchangeName = commercialExchangeName;
	}

	public String getOrderSeqNo() {
		return orderSeqNo;
	}

	public void setOrderSeqNo(String orderSeqNo) {
		this.orderSeqNo = orderSeqNo;
	}

	public String getTbOrderSeqNo() {
		return tbOrderSeqNo;
	}

	public void setTbOrderSeqNo(String tbOrderSeqNo) {
		this.tbOrderSeqNo = tbOrderSeqNo;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public BigDecimal getDepositoryCount() {
		return this.depositoryCount;
	}

	public void setDepositoryCount(BigDecimal depositoryCount) {
		this.depositoryCount = depositoryCount;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFileRow() {
		return fileRow;
	}

	public void setFileRow(String fileRow) {
		this.fileRow = fileRow;
	}

	public Boolean isFileCreated() {
		return fileCreated == null ? Boolean.FALSE : fileCreated;
	}

	public void setFileCreated(Boolean fileCreated) {
		this.fileCreated = fileCreated;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ECExchangeContractsDepository))
			return false;
		ECExchangeContractsDepository castOther = (ECExchangeContractsDepository) other;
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