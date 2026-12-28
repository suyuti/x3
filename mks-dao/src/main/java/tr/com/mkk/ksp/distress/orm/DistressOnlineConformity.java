package tr.com.mkk.ksp.distress.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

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
@Table(name = "DIST_ONLINE_CONFORMITIES")
@Where(clause = "RECORD_STATUS='A'")
public class DistressOnlineConformity implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@NotNull(message = "[DIST_ONLINE_CONFORMITIES] tablosundaki [EXECUTIVE_OFFICE] kolonu zorunlu bir alandır.")
	@Column(name = "EXECUTIVE_OFFICE")
	private String executiveOffice;

	/** nullable persistent field */
	@Column(name = "CREDIT_AMOUNT")
	private BigDecimal creditAmount;

	/** nullable persistent field */
	@Column(name = "FILE_NO")
	private String fileNo;

	/** nullable persistent field */
	@Column(name = "DIST_REASON")
	private String reason;

	/** nullable persistent field */
	@NotNull(message = "[DIST_ONLINE_CONFORMITIES] tablosundaki [INV_REG_NO_OID] kolonu zorunlu bir alandır.")
	@Column(name = "INV_REG_NO_OID")
	private String invRegNoOid;

	/** nullable persistent field */
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@NotNull(message = "[DIST_ONLINE_CONFORMITIES] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "REC_STAT")
	private String recStat;

	/** nullable persistent field */
	@NotNull(message = "[DIST_ONLINE_CONFORMITIES] tablosundaki [REC_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "REC_DATE")
	private Date recDate;

	/** persistent field */
	@NotNull(message = "[DIST_ONLINE_CONFORMITIES] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** persistent field */
	@NotNull(message = "[DIST_ONLINE_CONFORMITIES] tablosundaki [CSD_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "CSD_ACC_ID_OID")
	private String csdAccIdOid;

	/** nullable persistent field */
	@Column(name = "DOR_ACC_OID")
	private String dorAccOid;

	/** nullable persistent field */
	@Column(name = "NEW_DOR_ACC_OID")
	private String newDorAccOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "EDISTRESS_REQUEST_OID")
	private String electronicDistressRequestOid;

	@Column(name = "DIST_TYPE")
	private String distType;

	/** persistent field */
	@Column(name = "OI_QUERY_REFERENCE")
	private String oiRefNo;

	/** full constructor */
	public DistressOnlineConformity(String executiveOffice, BigDecimal creditAmount, String fileNo, String reason, String invRegNoOid,
	        String msgIdOid, String opStat, String recStat, Date recDate, String mbrIdOid, String csdAccIdOid, String dorAccOid, String newDorAccOid,
	        String recordStatus, String eDistressRequestOid, String oiRefNo) {
		this.executiveOffice = executiveOffice;
		this.creditAmount = creditAmount;
		this.fileNo = fileNo;
		this.reason = reason;
		this.invRegNoOid = invRegNoOid;
		this.msgIdOid = msgIdOid;
		this.opStat = opStat;
		this.recStat = recStat;
		this.recDate = recDate;
		this.mbrIdOid = mbrIdOid;
		this.csdAccIdOid = csdAccIdOid;
		this.dorAccOid = dorAccOid;
		this.newDorAccOid = newDorAccOid;
		this.recordStatus = recordStatus;
		this.electronicDistressRequestOid = eDistressRequestOid;
		this.oiRefNo = oiRefNo;
	}

	/** default constructor */
	public DistressOnlineConformity() {
	}

	/** minimal constructor */
	public DistressOnlineConformity(String mbrIdOid, String csdAccIdOid) {
		this.mbrIdOid = mbrIdOid;
		this.csdAccIdOid = csdAccIdOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getExecutiveOffice() {
		return this.executiveOffice;
	}

	public void setExecutiveOffice(String executiveOffice) {
		this.executiveOffice = executiveOffice;
	}

	public BigDecimal getCreditAmount() {
		return this.creditAmount;
	}

	public void setCreditAmount(BigDecimal creditAmount) {
		this.creditAmount = creditAmount;
	}

	public String getFileNo() {
		return this.fileNo;
	}

	public void setFileNo(String fileNo) {
		this.fileNo = fileNo;
	}

	public String getReason() {
		return this.reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getInvRegNoOid() {
		return this.invRegNoOid;
	}

	public void setInvRegNoOid(String invRegNoOid) {
		this.invRegNoOid = invRegNoOid;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getRecStat() {
		return this.recStat;
	}

	public void setRecStat(String recStat) {
		this.recStat = recStat;
	}

	public Date getRecDate() {
		return this.recDate;
	}

	public void setRecDate(Date recDate) {
		this.recDate = recDate;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getCsdAccIdOid() {
		return this.csdAccIdOid;
	}

	public void setCsdAccIdOid(String csdAccIdOid) {
		this.csdAccIdOid = csdAccIdOid;
	}

	public String getDorAccOid() {
		return this.dorAccOid;
	}

	public void setDorAccOid(String dorAccOid) {
		this.dorAccOid = dorAccOid;
	}

	public String getNewDorAccOid() {
		return this.newDorAccOid;
	}

	public void setNewDorAccOid(String newDorAccOid) {
		this.newDorAccOid = newDorAccOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getElectronicDistressRequestOid() {
		return this.electronicDistressRequestOid;
	}

	public void setElectronicDistressRequestOid(String electronicDistressRequestOid) {
		this.electronicDistressRequestOid = electronicDistressRequestOid;
	}

	public String getDistType() {
		return distType;
	}

	public void setDistType(String distType) {
		this.distType = distType;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public String getOiRefNo() {
		return oiRefNo;
	}

	public void setOiRefNo(String oiRefNo) {
		this.oiRefNo = oiRefNo;
	}

	public boolean equals(Object other) {
		if (!(other instanceof DistressOnlineConformity))
			return false;
		DistressOnlineConformity castOther = (DistressOnlineConformity) other;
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
