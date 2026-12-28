package tr.com.mkk.ksp.income.orm;

import java.io.Serializable;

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
@Table(name = "INCEXP_ACCCLASS")
@Where(clause = "RECORD_STATUS='A'")
public class IncomeExemptAccClass implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[INCEXP_ACCCLASS] tablosundaki [INC_DEF_OID] kolonu zorunlu bir alandır.")
	@Column(name = "INC_DEF_OID")
	private String incomeDefOid;

	@NotNull(message = "[INCEXP_ACCCLASS] tablosundaki [ACC_CLASS_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ACC_CLASS_OID")
	private String accClassOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public IncomeExemptAccClass(String incomeDefOid, String accClassOid, String recordStatus) {
		this.incomeDefOid = incomeDefOid;
		this.accClassOid = accClassOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public IncomeExemptAccClass() {
	}

	/** minimal constructor */
	public IncomeExemptAccClass(String incomeDefOid, String accClassOid) {
		this.incomeDefOid = incomeDefOid;
		this.accClassOid = accClassOid;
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

	public String getAccClassOid() {
		return this.accClassOid;
	}

	public void setAccClassOid(String accClassOid) {
		this.accClassOid = accClassOid;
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
		if (!(other instanceof IncomeExemptAccClass))
			return false;
		IncomeExemptAccClass castOther = (IncomeExemptAccClass) other;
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
