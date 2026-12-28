package tr.com.mkk.ksp.income.orm;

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
@Table(name = "INCEXP_MBRS")
@Where(clause = "RECORD_STATUS='A'")
public class IncomeExemptMember implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[INCEXP_MBRS] tablosundaki [INC_DEF_OID] kolonu zorunlu bir alandır.")
	@Column(name = "INC_DEF_OID")
	private String incomeDefOid;

	@NotNull(message = "[INCEXP_MBRS] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "ENTRY_DATE")
	private Date entryDate;

	@Column(name = "CANCEL_DATE")
	private Date cancelDate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public IncomeExemptMember(String incomeDefOid, String mbrIdOid, Date entryDate, Date cancelDate, String recordStatus) {
		this.incomeDefOid = incomeDefOid;
		this.mbrIdOid = mbrIdOid;
		this.entryDate = entryDate;
		this.cancelDate = cancelDate;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public IncomeExemptMember() {
	}

	/** minimal constructor */
	public IncomeExemptMember(String incomeDefOid, String mbrIdOid) {
		this.incomeDefOid = incomeDefOid;
		this.mbrIdOid = mbrIdOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIncomeDefOid() {
		return this.incomeDefOid;
	}

	public void setIncomeDefOid(String incomeDefOid) {
		this.incomeDefOid = incomeDefOid;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public Date getEntryDate() {
		return this.entryDate;
	}

	public void setEntryDate(Date entryDate) {
		this.entryDate = entryDate;
	}

	public Date getCancelDate() {
		return this.cancelDate;
	}

	public void setCancelDate(Date cancelDate) {
		this.cancelDate = cancelDate;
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
		if (!(other instanceof IncomeExemptMember))
			return false;
		IncomeExemptMember castOther = (IncomeExemptMember) other;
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
