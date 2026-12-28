package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "DIST_MBRS_FOR_VARANT_ISINS")
@Where(clause = "RECORD_STATUS='A'")
public class DistMbrsForVarantIsin implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[DIST_MBRS_FOR_VARANT_ISINS] tablosundaki [ISSUER_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISSUER_MBR_ID_OID")
	private String issuerMbrIdOid;

	@NotNull(message = "[DIST_MBRS_FOR_VARANT_ISINS] tablosundaki [ISIN_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_OID")
	private String isinOid;

	@NotNull(message = "[DIST_MBRS_FOR_VARANT_ISINS] tablosundaki [DIST_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "DIST_MBR_ID_OID")
	private String distMbrIdOid;

	@NotNull(message = "[DIST_MBRS_FOR_VARANT_ISINS] tablosundaki [DIST_CSD_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "DIST_CSD_ACC_ID_OID")
	private String distCsdAccIdOid;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "PROCESS_DATE")
	private Date processDate;

	@Column(name = "PROCESS_TIME")
	private String processTime;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "AP_FLAG")
	private String apFlag;

	/** full constructor */
	public DistMbrsForVarantIsin(String issuerMbrIdOid, String isinOid, String distMbrIdOid, String distCsdAccIdOid, String opStat, String msgIdOid,
	        String apFlag, Date processDate, String processTime) {
		this.issuerMbrIdOid = issuerMbrIdOid;
		this.isinOid = isinOid;
		this.distMbrIdOid = distMbrIdOid;
		this.opStat = opStat;
		this.msgIdOid = msgIdOid;
		this.apFlag = apFlag;
		this.processDate = processDate;
		this.processTime = processTime;
		this.distCsdAccIdOid = distCsdAccIdOid;
	}

	/** default constructor */
	public DistMbrsForVarantIsin() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIssuerMbrIdOid() {
		return this.issuerMbrIdOid;
	}

	public void setIssuerMbrIdOid(String issuerMbrIdOid) {
		this.issuerMbrIdOid = issuerMbrIdOid;
	}

	public String getIsinOid() {
		return this.isinOid;
	}

	public void setIsinOid(String isinOid) {
		this.isinOid = isinOid;
	}

	public String getDistMbrIdOid() {
		return this.distMbrIdOid;
	}

	public void setDistMbrIdOid(String distMbrIdOid) {
		this.distMbrIdOid = distMbrIdOid;
	}

	public String getDistCsdAccIdOid() {
		return this.distCsdAccIdOid;
	}

	public void setDistCsdAccIdOid(String distCsdAccIdOid) {
		this.distCsdAccIdOid = distCsdAccIdOid;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getApFlag() {
		return this.apFlag;
	}

	public void setApFlag(String apFlag) {
		this.apFlag = apFlag;
	}

	public Date getProcessDate() {
		return this.processDate;
	}

	public void setProcessDate(Date processDate) {
		this.processDate = processDate;
	}

	public String getProcessTime() {
		return this.processTime;
	}

	public void setProcessTime(String processTime) {
		this.processTime = processTime;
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
		if (!(other instanceof DistMbrsForVarantIsin))
			return false;
		DistMbrsForVarantIsin castOther = (DistMbrsForVarantIsin) other;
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
