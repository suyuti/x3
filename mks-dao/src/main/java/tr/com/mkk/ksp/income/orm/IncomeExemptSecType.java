package tr.com.mkk.ksp.income.orm;

import java.io.Serializable;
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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "INCEXP_SEC_TYPES")
@Where(clause = "RECORD_STATUS='A'")
public class IncomeExemptSecType implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "INCOME_DEF_OID")
	private String incomeDefOid;

	@Column(name = "SEC_TYPE_OID")
	private String secTypeOid;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "OP_DATE")
	private Date opDate;

	/** full constructor */
	public IncomeExemptSecType(String incomeDefOid, String secTypeOid, String isinMicOid) {
		this.incomeDefOid = incomeDefOid;
		this.secTypeOid = secTypeOid;
		this.isinMicOid = isinMicOid;
	}

	/** default constructor */
	public IncomeExemptSecType() {
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getIncomeDefOid() {
		return incomeDefOid;
	}

	public void setIncomeDefOid(String incomeDefOid) {
		this.incomeDefOid = incomeDefOid;
	}

	public String getSecTypeOid() {
		return secTypeOid;
	}

	public void setSecTypeOid(String secTypeOid) {
		this.secTypeOid = secTypeOid;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIsinMicOid() {
		return isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public Date getOpDate() {
		return this.opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof IncomeExemptSecType))
			return false;
		IncomeExemptSecType castOther = (IncomeExemptSecType) other;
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
