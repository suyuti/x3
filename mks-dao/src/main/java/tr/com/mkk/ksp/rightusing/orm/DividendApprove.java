package tr.com.mkk.ksp.rightusing.orm;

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
@Table(name = "SEC_DIVIDEND_APPROVE")
@Where(clause = "RECORD_STATUS='A'")
public class DividendApprove implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@NotNull(message = "[SEC_DIVIDEND_APPROVE] tablosundaki [OPEN_CLOSE_FLAG] kolonu zorunlu bir alandır.")
	@Column(name = "OPEN_CLOSE_FLAG")
	private String openCloseFlag;

	@Column(name = "MBR_USERCODE_OID_IP")
	private String cancelledMbrUserOid;

	@Column(name = "MBR_USERCODE_OID_ON")
	private String approvedMbrUserOid;

	@Column(name = "MBR_USERCODE_OID_GR")
	private String createdMbrUserOid;

	@NotNull(message = "[SEC_DIVIDEND_APPROVE] tablosundaki [RU_INFOS_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RU_INFOS_OID")
	private String ruRefOid;

	@NotNull(message = "[SEC_DIVIDEND_APPROVE] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[SEC_DIVIDEND_APPROVE] tablosundaki [ISIN_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_OID")
	private String isinOid;

	@Column(name = "DATE_UPDATED")
	private Date dateUpdated;

	@NotNull(message = "[SEC_DIVIDEND_APPROVE] tablosundaki [TOTAL_AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "TOTAL_AMOUNT")
	private BigDecimal totalAmount;

	/**
	 * @return Returns the openCloseFlag.
	 */
	public String getOpenCloseFlag() {
		return openCloseFlag;
	}

	/**
	 * @param openCloseFlag The openCloseFlag to set.
	 */
	public void setOpenCloseFlag(String openCloseFlag) {
		this.openCloseFlag = openCloseFlag;
	}

	/**
	 * @return Returns the opStat.
	 */
	public String getOpStat() {
		return opStat;
	}

	/**
	 * @param opStat The opStat to set.
	 */
	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	/**
	 * @return Returns the approvedMbrUserOid.
	 */
	public String getApprovedMbrUserOid() {
		return approvedMbrUserOid;
	}

	/**
	 * @param approvedMbrUserOid The approvedMbrUserOid to set.
	 */
	public void setApprovedMbrUserOid(String approvedMbrUserOid) {
		this.approvedMbrUserOid = approvedMbrUserOid;
	}

	/**
	 * @return Returns the cancelledMbrUserOid.
	 */
	public String getCancelledMbrUserOid() {
		return cancelledMbrUserOid;
	}

	/**
	 * @param cancelledMbrUserOid The cancelledMbrUserOid to set.
	 */
	public void setCancelledMbrUserOid(String cancelledMbrUserOid) {
		this.cancelledMbrUserOid = cancelledMbrUserOid;
	}

	/**
	 * @return Returns the createdMbrUserOid.
	 */
	public String getCreatedMbrUserOid() {
		return createdMbrUserOid;
	}

	/**
	 * @param createdMbrUserOid The createdMbrUserOid to set.
	 */
	public void setCreatedMbrUserOid(String createdMbrUserOid) {
		this.createdMbrUserOid = createdMbrUserOid;
	}

	public DividendApprove() {
	}

	/** full constructor */
	public DividendApprove(String cancelledMbrUserOid, String approvedMbrUserOid, String createdMbrUserOid, String ruRefOid, String isinOid,
	        BigDecimal totalAmount) {
		this.cancelledMbrUserOid = cancelledMbrUserOid;
		this.approvedMbrUserOid = approvedMbrUserOid;
		this.createdMbrUserOid = createdMbrUserOid;
		this.ruRefOid = ruRefOid;
		this.isinOid = isinOid;
	}

	/**
	 * @return Returns the isinOid.
	 */
	public String getIsinOid() {
		return isinOid;
	}

	/**
	 * @param isinOid The isinOid to set.
	 */
	public void setIsinOid(String isinOid) {
		this.isinOid = isinOid;
	}

	/**
	 * @return Returns the objid.
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @param objid The objid to set.
	 */
	public void setObjid(String objid) {
		this.objid = objid;
	}

	/**
	 * @return Returns the recordStatus.
	 */
	public String getRecordStatus() {
		return recordStatus;
	}

	/**
	 * @param recordStatus The recordStatus to set.
	 */
	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	/**
	 * @return Returns the ruRefOid.
	 */
	public String getRuRefOid() {
		return ruRefOid;
	}

	/**
	 * @param ruRefOid The ruRefOid to set.
	 */
	public void setRuRefOid(String ruRefOid) {
		this.ruRefOid = ruRefOid;
	}

	/**
	 * @return Returns the totalAmount.
	 */
	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	/**
	 * @param totalAmount The totalAmount to set.
	 */
	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

	/**
	 * @return Returns the dateCancelled.
	 */
	public Date getDateUpdated() {
		return dateUpdated;
	}

	/**
	 * @param dateCancelled The dateCancelled to set.
	 */
	public void setDateUpdated(Date dateUpdated) {
		this.dateUpdated = dateUpdated;
	}
}
