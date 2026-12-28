package tr.com.mkk.ksp.pon.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "PUBOFF_TRANS_BATCH")
@Where(clause = "RECORD_STATUS='A'")
public class PublicOfferTransferBatch implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "PUBOFF_TRANS_FILE_OID")
	private String publicOfferTransferFileOid;

	@Column(name = "RCV_ACC_ID_OID")
	private String rcvAccIdOid;

	@Column(name = "RCV_MBR_ACC_NO")
	private String rcvMbrAccNo;

	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "ORDER_SEQ_NO")
	private BigDecimal orderSeqNo;

	@Column(name = "CSV_ROW")
	private String csvRow;

	@Column(name = "ERROR_CODE_OID")
	private String errorCodeOid;

	@Column(name = "INST_ID")
	private String instId;

	@Column(name = "PACKAGE_ID")
	private String packageId;
	
	@Column(name = "OP_STAT")
	private String opStat;

	/**
	 * @return the objid
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @param objid the objid to set
	 */
	public void setObjid(String objid) {
		this.objid = objid;
	}

	/**
	 * @return the publicOfferTransferFileOid
	 */
	public String getPublicOfferTransferFileOid() {
		return publicOfferTransferFileOid;
	}

	/**
	 * @param publicOfferTransferFileOid the publicOfferTransferFileOid to set
	 */
	public void setPublicOfferTransferFileOid(String publicOfferTransferFileOid) {
		this.publicOfferTransferFileOid = publicOfferTransferFileOid;
	}

	/**
	 * @return the rcvAccIdOid
	 */
	public String getRcvAccIdOid() {
		return rcvAccIdOid;
	}

	/**
	 * @param rcvAccIdOid the rcvAccIdOid to set
	 */
	public void setRcvAccIdOid(String rcvAccIdOid) {
		this.rcvAccIdOid = rcvAccIdOid;
	}

	/**
	 * @return the rcvMbrAccNo
	 */
	public String getRcvMbrAccNo() {
		return rcvMbrAccNo;
	}

	/**
	 * @param rcvMbrAccNo the rcvMbrAccNo to set
	 */
	public void setRcvMbrAccNo(String rcvMbrAccNo) {
		this.rcvMbrAccNo = rcvMbrAccNo;
	}

	/**
	 * @return the amount
	 */
	public BigDecimal getAmount() {
		return amount;
	}

	/**
	 * @param amount the amount to set
	 */
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	/**
	 * @return the orderSeqNo
	 */
	public BigDecimal getOrderSeqNo() {
		return orderSeqNo;
	}

	/**
	 * @param orderSeqNo the orderSeqNo to set
	 */
	public void setOrderSeqNo(BigDecimal orderSeqNo) {
		this.orderSeqNo = orderSeqNo;
	}

	/**
	 * @return the csvRow
	 */
	public String getCsvRow() {
		return csvRow;
	}

	/**
	 * @param csvRow the csvRow to set
	 */
	public void setCsvRow(String csvRow) {
		this.csvRow = csvRow;
	}

	/**
	 * @return the errorCodeOid
	 */
	public String getErrorCodeOid() {
		return errorCodeOid;
	}

	/**
	 * @param errorCodeOid the errorCodeOid to set
	 */
	public void setErrorCodeOid(String errorCodeOid) {
		this.errorCodeOid = errorCodeOid;
	}

	/**
	 * @return the instId
	 */
	public String getInstId() {
		return instId;
	}

	/**
	 * @param instId the instId to set
	 */
	public void setInstId(String instId) {
		this.instId = instId;
	}

	/**
	 * @return the packageId
	 */
	public String getPackageId() {
		return packageId;
	}

	/**
	 * @param packageId the packageId to set
	 */
	public void setPackageId(String packageId) {
		this.packageId = packageId;
	}

	/**
	 * @return the opStat
	 */
	public String getOpStat() {
		return opStat;
	}

	/**
	 * @param opStat the opStat to set
	 */
	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}
	
	

}
