package tr.com.mkk.ksp.ohsp.orm;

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
@Table(name = "OHSP_TRANSACTIONS")
@Where(clause = "RECORD_STATUS='A'")
public class OhspTransactionMap implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[OHSP_TRANSACTIONS] tablosundaki [TRANX_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "TRANX_DATE")
	@Convert(converter = DateStringConverter.class)
	private String processDate;

	@NotNull(message = "[OHSP_TRANSACTIONS] tablosundaki [TRANX_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "TRANX_TYPE")
	private String processType;

	@NotNull(message = "[OHSP_TRANSACTIONS] tablosundaki [CONTRACT_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "CONTRACT_DATE")
	@Convert(converter = DateStringConverter.class)
	private String contractDate;

	@NotNull(message = "[OHSP_TRANSACTIONS] tablosundaki [CONTRACTNO_OID] kolonu zorunlu bir alandır.")
	@Column(name = "CONTRACTNO_OID")
	private String contractNoOid;

	@NotNull(message = "[OHSP_TRANSACTIONS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@NotNull(message = "[OHSP_TRANSACTIONS] tablosundaki [MSG_SEQ_NO] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	@NotNull(message = "[OHSP_TRANSACTIONS] tablosundaki [AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@NotNull(message = "[OHSP_TRANSACTIONS] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[OHSP_TRANSACTIONS] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@Column(name = "INST_CODE_OID")
	private String instCodeOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public OhspTransactionMap(
	        String recordStatus,
	        BigDecimal msgSeqNo,
	        String msgIdOid,
	        String isinMicOid,
	        String addDefCodeOid,
	        BigDecimal amount,
	        String contractNoOid,
	        String contractDate,
	        String processType,
	        String processDate) {

		this.recordStatus = recordStatus;
		this.msgIdOid = msgIdOid;
		this.msgSeqNo = msgSeqNo;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
		this.amount = amount;
		this.contractNoOid = contractNoOid;
		this.contractDate = contractDate;
		this.processType = processType;
		this.processDate = processDate;
	}

	/** default constructor */
	public OhspTransactionMap() {
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof OhspTransactionMap))
			return false;
		OhspTransactionMap castOther = (OhspTransactionMap) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	/**
	 * @return
	 */
	public String getAddDefCodeOid() {
		return addDefCodeOid;
	}

	/**
	 * @return
	 */
	public BigDecimal getAmount() {
		return amount;
	}

	/**
	 * @return
	 */
	public String getContractDate() {
		return contractDate;
	}

	/**
	 * @return
	 */
	public String getIsinMicOid() {
		return isinMicOid;
	}

	/**
	 * @return
	 */
	public String getMsgIdOid() {
		return msgIdOid;
	}

	/**
	 * @return
	 */
	public BigDecimal getMsgSeqNo() {
		return msgSeqNo;
	}

	/**
	 * @return
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @return
	 */
	public String getProcessDate() {
		return processDate;
	}

	/**
	 * @return
	 */
	public String getProcessType() {
		return processType;
	}

	/**
	 * @return
	 */
	public String getRecordStatus() {
		return recordStatus;
	}

	/**
	 * @param string
	 */
	public void setAddDefCodeOid(String string) {
		addDefCodeOid = string;
	}

	/**
	 * @param decimal
	 */
	public void setAmount(BigDecimal decimal) {
		amount = decimal;
	}

	/**
	 * @param string
	 */
	public void setContractDate(String string) {
		contractDate = string;
	}

	/**
	 * @param string
	 */
	public void setIsinMicOid(String string) {
		isinMicOid = string;
	}

	/**
	 * @param string
	 */
	public void setMsgIdOid(String string) {
		msgIdOid = string;
	}

	/**
	 * @param decimal
	 */
	public void setMsgSeqNo(BigDecimal decimal) {
		msgSeqNo = decimal;
	}

	/**
	 * @param string
	 */
	public void setObjid(String string) {
		objid = string;
	}

	/**
	 * @param string
	 */
	public void setProcessDate(String string) {
		processDate = string;
	}

	/**
	 * @param string
	 */
	public void setProcessType(String string) {
		processType = string;
	}

	/**
	 * @param string
	 */
	public void setRecordStatus(String string) {
		recordStatus = string;
	}

	/**
	 * @return
	 */
	public String getContractNoOid() {
		return contractNoOid;
	}

	/**
	 * @param string
	 */
	public void setContractNoOid(String string) {
		contractNoOid = string;
	}

	public String getInstCodeOid() {
		return instCodeOid;
	}

	public void setInstCodeOid(String instCodeOid) {
		this.instCodeOid = instCodeOid;
	}
}
