package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "CONTROL_MBR_ACC_CLOSE")
@Where(clause = "RECORD_STATUS='A'")
public class ControlMbrAccClose implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** identifier field */
	@NotNull(message = "[CONTROL_MBR_ACC_CLOSE] tablosundaki [SDR_MBR_ID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_MBR_ID")
	private String sdrMbrId;

	/** identifier field */
	@NotNull(message = "[CONTROL_MBR_ACC_CLOSE] tablosundaki [SDR_MBR_ACC_NO] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_MBR_ACC_NO")
	private String sdrMbrAccNo;

	/** identifier field */
	@NotNull(message = "[CONTROL_MBR_ACC_CLOSE] tablosundaki [SDR_MBR_ACC_OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_MBR_ACC_OP_STAT")
	private String sdrMbrAccOpStat;

	/** identifier field */
	@NotNull(message = "[CONTROL_MBR_ACC_CLOSE] tablosundaki [SDR_MBR_ACC_BANNED_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_MBR_ACC_BANNED_STAT")
	private String sdrMbrAccBannedStat;

	/** identifier field */
	@NotNull(message = "[CONTROL_MBR_ACC_CLOSE] tablosundaki [SDR_JOINT_ACC] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_JOINT_ACC")
	private String sdrJointAcc;

	/** identifier field */
	@Column(name = "SDR_REGISTRY_NO")
	private String sdrRegistryNo;

	/** identifier field */
	@NotNull(message = "[CONTROL_MBR_ACC_CLOSE] tablosundaki [RCV_MBR_ID] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_MBR_ID")
	private String rcvMbrId;

	/** identifier field */
	@NotNull(message = "[CONTROL_MBR_ACC_CLOSE] tablosundaki [RCV_MBR_ACC_NO] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_MBR_ACC_NO")
	private String rcvMbrAccNo;

	/** identifier field */
	@NotNull(message = "[CONTROL_MBR_ACC_CLOSE] tablosundaki [RCV_MBR_ACC_OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_MBR_ACC_OP_STAT")
	private String rcvMbrAccOpStat;

	/** identifier field */
	@NotNull(message = "[CONTROL_MBR_ACC_CLOSE] tablosundaki [RCV_MBR_ACC_BANNED_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_MBR_ACC_BANNED_STAT")
	private String rcvMbrAccBannedStat;

	/** identifier field */
	@NotNull(message = "[CONTROL_MBR_ACC_CLOSE] tablosundaki [RCV_JOINT_ACC] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_JOINT_ACC")
	private String rcvJointAcc;

	/** identifier field */
	@Column(name = "RCV_REGISTRY_NO")
	private String rcvRegistryNo;

	/** identifier field */
	@NotNull(message = "[CONTROL_MBR_ACC_CLOSE] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** identifier field */
	@NotNull(message = "[CONTROL_MBR_ACC_CLOSE] tablosundaki [MSG_SEQ_NO] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	/** default constructor */
	public ControlMbrAccClose() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ControlMbrAccClose))
			return false;
		ControlMbrAccClose castOther = (ControlMbrAccClose) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public BigDecimal getMsgSeqNo() {
		return msgSeqNo;
	}

	public void setMsgSeqNo(BigDecimal msgSeqNo) {
		this.msgSeqNo = msgSeqNo;
	}

	public String getRcvJointAcc() {
		return rcvJointAcc;
	}

	public void setRcvJointAcc(String rcvJointAcc) {
		this.rcvJointAcc = rcvJointAcc;
	}

	public String getRcvMbrAccBannedStat() {
		return rcvMbrAccBannedStat;
	}

	public void setRcvMbrAccBannedStat(String rcvMbrAccBannedStat) {
		this.rcvMbrAccBannedStat = rcvMbrAccBannedStat;
	}

	public String getRcvMbrAccNo() {
		return rcvMbrAccNo;
	}

	public void setRcvMbrAccNo(String rcvMbrAccNo) {
		this.rcvMbrAccNo = rcvMbrAccNo;
	}

	public String getRcvMbrAccOpStat() {
		return rcvMbrAccOpStat;
	}

	public void setRcvMbrAccOpStat(String rcvMbrAccOpStat) {
		this.rcvMbrAccOpStat = rcvMbrAccOpStat;
	}

	public String getRcvMbrId() {
		return rcvMbrId;
	}

	public void setRcvMbrId(String rcvMbrId) {
		this.rcvMbrId = rcvMbrId;
	}

	public String getRcvRegistryNo() {
		return rcvRegistryNo;
	}

	public void setRcvRegistryNo(String rcvRegistryNo) {
		this.rcvRegistryNo = rcvRegistryNo;
	}

	public String getSdrJointAcc() {
		return sdrJointAcc;
	}

	public void setSdrJointAcc(String sdrJointAcc) {
		this.sdrJointAcc = sdrJointAcc;
	}

	public String getSdrMbrAccBannedStat() {
		return sdrMbrAccBannedStat;
	}

	public void setSdrMbrAccBannedStat(String sdrMbrAccBannedStat) {
		this.sdrMbrAccBannedStat = sdrMbrAccBannedStat;
	}

	public String getSdrMbrAccNo() {
		return sdrMbrAccNo;
	}

	public void setSdrMbrAccNo(String sdrMbrAccNo) {
		this.sdrMbrAccNo = sdrMbrAccNo;
	}

	public String getSdrMbrAccOpStat() {
		return sdrMbrAccOpStat;
	}

	public void setSdrMbrAccOpStat(String sdrMbrAccOpStat) {
		this.sdrMbrAccOpStat = sdrMbrAccOpStat;
	}

	public String getSdrMbrId() {
		return sdrMbrId;
	}

	public void setSdrMbrId(String sdrMbrId) {
		this.sdrMbrId = sdrMbrId;
	}

	public String getSdrRegistryNo() {
		return sdrRegistryNo;
	}

	public void setSdrRegistryNo(String sdrRegistryNo) {
		this.sdrRegistryNo = sdrRegistryNo;
	}

}
