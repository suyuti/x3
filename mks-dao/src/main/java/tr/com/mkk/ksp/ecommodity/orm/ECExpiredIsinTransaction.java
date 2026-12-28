package tr.com.mkk.ksp.ecommodity.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "EC_EXPIRED_ISIN_TRANSACTIONS")
@Where(clause = "RECORD_STATUS='A'")
public class ECExpiredIsinTransaction implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "OP_DATE")
	private Date opDate;

	@Column(name = "INST_OID")
	private String instOid;

	@NotNull(message = "[EC_EXPIRED_ISIN_TRANSACTIONS] tablosundaki [SDR_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_MBR_ID_OID")
	private String sdrMbrIdOid;

	@NotNull(message = "[EC_EXPIRED_ISIN_TRANSACTIONS] tablosundaki [SDR_CSD_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_CSD_ACC_ID_OID")
	private String sdrCsdAccIdOid;

	@NotNull(message = "[EC_EXPIRED_ISIN_TRANSACTIONS] tablosundaki [RCV_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_MBR_ID_OID")
	private String rcvMbrIdOid;

	@NotNull(message = "[EC_EXPIRED_ISIN_TRANSACTIONS] tablosundaki [RCV_CSD_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_CSD_ACC_ID_OID")
	private String rcvCsdAccIdOid;

	@NotNull(message = "[EC_EXPIRED_ISIN_TRANSACTIONS] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[EC_EXPIRED_ISIN_TRANSACTIONS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@NotNull(message = "[EC_EXPIRED_ISIN_TRANSACTIONS] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@NotNull(message = "[EC_EXPIRED_ISIN_TRANSACTIONS] tablosundaki [SDR_SUB_ACC_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_SUB_ACC_CODE_OID")
	private String sdrSubAccCodeOid;

	@NotNull(message = "[EC_EXPIRED_ISIN_TRANSACTIONS] tablosundaki [RCV_SUB_ACC_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_SUB_ACC_CODE_OID")
	private String rcvSubAccCodeOid;
	
	@Column(name = "IS_SEC_ADD_DEF_TRANS")
	private String isSecAddDefTrans;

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
	 * @return the opDate
	 */
	public Date getOpDate() {
		return opDate;
	}

	/**
	 * @param opDate the opDate to set
	 */
	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	/**
	 * @return the instOid
	 */
	public String getInstOid() {
		return instOid;
	}

	/**
	 * @param instOid the instOid to set
	 */
	public void setInstOid(String instOid) {
		this.instOid = instOid;
	}

	/**
	 * @return the sdrMbrIdOid
	 */
	public String getSdrMbrIdOid() {
		return sdrMbrIdOid;
	}

	/**
	 * @param sdrMbrIdOid the sdrMbrIdOid to set
	 */
	public void setSdrMbrIdOid(String sdrMbrIdOid) {
		this.sdrMbrIdOid = sdrMbrIdOid;
	}

	/**
	 * @return the sdrCsdAccIdOid
	 */
	public String getSdrCsdAccIdOid() {
		return sdrCsdAccIdOid;
	}

	/**
	 * @param sdrCsdAccIdOid the sdrCsdAccIdOid to set
	 */
	public void setSdrCsdAccIdOid(String sdrCsdAccIdOid) {
		this.sdrCsdAccIdOid = sdrCsdAccIdOid;
	}

	/**
	 * @return the rcvMbrIdOid
	 */
	public String getRcvMbrIdOid() {
		return rcvMbrIdOid;
	}

	/**
	 * @param rcvMbrIdOid the rcvMbrIdOid to set
	 */
	public void setRcvMbrIdOid(String rcvMbrIdOid) {
		this.rcvMbrIdOid = rcvMbrIdOid;
	}

	/**
	 * @return the rcvCsdAccIdOid
	 */
	public String getRcvCsdAccIdOid() {
		return rcvCsdAccIdOid;
	}

	/**
	 * @param rcvCsdAccIdOid the rcvCsdAccIdOid to set
	 */
	public void setRcvCsdAccIdOid(String rcvCsdAccIdOid) {
		this.rcvCsdAccIdOid = rcvCsdAccIdOid;
	}

	/**
	 * @return the isinMicOid
	 */
	public String getIsinMicOid() {
		return isinMicOid;
	}

	/**
	 * @param isinMicOid the isinMicOid to set
	 */
	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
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
	 * @return the addDefCodeOid
	 */
	public String getAddDefCodeOid() {
		return addDefCodeOid;
	}

	/**
	 * @param addDefCodeOid the addDefCodeOid to set
	 */
	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	/**
	 * @return the recordStatus
	 */
	public String getRecordStatus() {
		return recordStatus;
	}

	/**
	 * @param recordStatus the recordStatus to set
	 */
	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	/**
	 * @return the sdrSubAccCodeOid
	 */
	public String getSdrSubAccCodeOid() {
		return sdrSubAccCodeOid;
	}

	/**
	 * @param sdrSubAccCodeOid the sdrSubAccCodeOid to set
	 */
	public void setSdrSubAccCodeOid(String sdrSubAccCodeOid) {
		this.sdrSubAccCodeOid = sdrSubAccCodeOid;
	}

	/**
	 * @return the rcvSubAccCodeOid
	 */
	public String getRcvSubAccCodeOid() {
		return rcvSubAccCodeOid;
	}

	/**
	 * @param rcvSubAccCodeOid the rcvSubAccCodeOid to set
	 */
	public void setRcvSubAccCodeOid(String rcvSubAccCodeOid) {
		this.rcvSubAccCodeOid = rcvSubAccCodeOid;
	}

	public String getIsSecAddDefTrans() {
		return isSecAddDefTrans;
	}

	public void setIsSecAddDefTrans(String isSecAddDefTrans) {
		this.isSecAddDefTrans = isSecAddDefTrans;
	}

	public boolean isSecAddDefTrans() {
		return isSecAddDefTrans.equals("Y");
	}
}
