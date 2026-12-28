package tr.com.mkk.ksp.erec.orm;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "GMS_PRIMARY_OBL_WITHDRAW")
@Where(clause = "RECORD_STATUS='A'")
public class GmsPrimaryObligationWithdraw implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[GMS_PRIMARY_OBL_WITHDRAW] tablosundaki [PRIMARY_OBL_REQ_OID] kolonu zorunlu bir alandır.")
	@Column(name = "PRIMARY_OBL_REQ_OID")
	private String primaryOblReq;

	@NotNull(message = "[GMS_PRIMARY_OBL_WITHDRAW] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@NotNull(message = "[GMS_PRIMARY_OBL_WITHDRAW] tablosundaki [CSD_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "CSD_ACC_ID_OID")
	private String csdAccIdOid;

	@Column(name = "OP_DATE")
	private Date opDate;

	@Column(name = "OP_STAT")
	private String opStat;
	
	@Column(name = "DED_AMOUNT")
	private BigDecimal deductionAmount;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public GmsPrimaryObligationWithdraw(String primaryOblReq, String mbrIdOid, String csdAccIdOid, Date opDate, String opStat, BigDecimal dedAmount, String recordStatus) {
		this.primaryOblReq = primaryOblReq;
		this.mbrIdOid = mbrIdOid;
		this.csdAccIdOid = csdAccIdOid;
		this.opDate = opDate;
		this.opStat = opStat;
		this.deductionAmount = dedAmount;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public GmsPrimaryObligationWithdraw() {
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getPrimaryOblReq() {
		return primaryOblReq;
	}

	public void setPrimaryOblReq(String primaryOblReq) {
		this.primaryOblReq = primaryOblReq;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getCsdAccIdOid() {
		return csdAccIdOid;
	}

	public void setCsdAccIdOid(String csdAccIdOid) {
		this.csdAccIdOid = csdAccIdOid;
	}

	public Date getOpDate() {
		return opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}
	
	public BigDecimal getDedAmount() {
		return deductionAmount;
	}

	public void setDedAmount(BigDecimal dedAmount) {
		this.deductionAmount = dedAmount;
	}

	public String getRecordStatus() {
		return recordStatus;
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
		if (!(other instanceof GmsPrimaryObligationWithdraw))
			return false;
		GmsPrimaryObligationWithdraw castOther = (GmsPrimaryObligationWithdraw) other;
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
