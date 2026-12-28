package tr.com.mkk.ksp.mutualfund.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MF_APP_PAY_DECLARATIONS")
@Where(clause = "RECORD_STATUS='A'")
public class MfAppPayDeclaration implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** nullable persistent field */
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	/** nullable persistent field */
	@Column(name = "ENTRY_MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@Column(name = "CANCEL_MSG_ID_OID")
	private String cancelMsgIdOid;

	/** nullable persistent field */
	@Column(name = "TITLE")
	private String title;

	/** nullable persistent field */
	@Column(name = "MAN_PAYMENT_RATIO_DAILY")
	private BigDecimal manPayRatDay;

	/** nullable persistent field */
	@Column(name = "MAN_PAYMENT_RATIO_YEARLY")
	private BigDecimal manPayRatYear;

	/** nullable persistent field */
	@Column(name = "APP_MAN_PAYMENT_RATIO_DAILY")
	private BigDecimal appManPayRatDay;

	/** nullable persistent field */
	@Column(name = "APP_MAN_PAYMENT_RATIO_YEARLY")
	private BigDecimal appManPayRatYear;

	/** nullable persistent field */
	@Column(name = "ENTRANCE_COMMISSION")
	private BigDecimal entranceCom;

	/** nullable persistent field */
	@Column(name = "ENTRANCE_COMMISSION_COMMENT")
	private String entranceComComment;

	/** nullable persistent field */
	@Column(name = "EXIT_COMMISSION")
	private BigDecimal exitCom;

	/** nullable persistent field */
	@Column(name = "EXIT_COMMISSION_COMMENT")
	private String exitComComment;

	/** nullable persistent field */
	@Column(name = "START_DATE")
	private Date startDate;

	/** nullable persistent field */
	@Column(name = "END_DATE")
	private Date endDate;

	/** persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public MfAppPayDeclaration(String mbrIdOid, String isinMicOid, String msgIdOid, String cancelMsgIdOid, String title, BigDecimal manPayRatDay,
	        BigDecimal manPayRatYear, BigDecimal appManPayRatDay, BigDecimal appManPayRatYear, BigDecimal entranceCom, String entranceComComment,
	        Date startDate, Date endDate, String recordStatus, BigDecimal exitCom, String exitComComment) {
		this.mbrIdOid = mbrIdOid;
		this.isinMicOid = isinMicOid;
		this.msgIdOid = msgIdOid;
		this.cancelMsgIdOid = cancelMsgIdOid;
		this.title = title;
		this.manPayRatDay = manPayRatDay;
		this.manPayRatYear = manPayRatYear;
		this.appManPayRatDay = appManPayRatDay;
		this.appManPayRatYear = appManPayRatYear;
		this.entranceCom = entranceCom;
		this.entranceComComment = entranceComComment;
		this.startDate = startDate;
		this.endDate = endDate;
		this.recordStatus = recordStatus;
		this.exitCom = exitCom;
		this.exitComComment = exitComComment;
	}

	/** default constructor */
	public MfAppPayDeclaration() {
	}

	/** minimal constructor */
	public MfAppPayDeclaration(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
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

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getCancelMsgIdOid() {
		return this.cancelMsgIdOid;
	}

	public void setCancelMsgIdOid(String cancelMsgIdOid) {
		this.cancelMsgIdOid = cancelMsgIdOid;
	}

	public String getTitle() {
		return this.title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public BigDecimal getManPayRatDay() {
		return this.manPayRatDay;
	}

	public void setManPayRatDay(BigDecimal manPayRatDay) {
		this.manPayRatDay = manPayRatDay;
	}

	public BigDecimal getManPayRatYear() {
		return this.manPayRatYear;
	}

	public void setManPayRatYear(BigDecimal manPayRatYear) {
		this.manPayRatYear = manPayRatYear;
	}

	public BigDecimal getAppManPayRatDay() {
		return this.appManPayRatDay;
	}

	public void setAppManPayRatDay(BigDecimal appManPayRatDay) {
		this.appManPayRatDay = appManPayRatDay;
	}

	public BigDecimal getAppManPayRatYear() {
		return this.appManPayRatYear;
	}

	public void setAppManPayRatYear(BigDecimal appManPayRatYear) {
		this.appManPayRatYear = appManPayRatYear;
	}

	public BigDecimal getEntranceCom() {
		return this.entranceCom;
	}

	public void setEntranceCom(BigDecimal entranceCom) {
		this.entranceCom = entranceCom;
	}

	public String getEntranceComComment() {
		return this.entranceComComment;
	}

	public void setEntranceComComment(String entranceComComment) {
		this.entranceComComment = entranceComComment;
	}

	public BigDecimal getExitCom() {
		return this.exitCom;
	}

	public void setExitCom(BigDecimal exitCom) {
		this.exitCom = exitCom;
	}

	public String getExitComComment() {
		return this.exitComComment;
	}

	public void setExitComComment(String exitComComment) {
		this.exitComComment = exitComComment;
	}

	public Date getStartDate() {
		return this.startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return this.endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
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
		if (!(other instanceof MfAppPayDeclaration))
			return false;
		MfAppPayDeclaration castOther = (MfAppPayDeclaration) other;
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
