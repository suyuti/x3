package tr.com.mkk.ksp.income.orm;

import java.io.Serializable;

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
@Table(name = "INCEXP_ACC")
@Where(clause = "RECORD_STATUS='A'")
public class IncomeExemptAcc implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "INC_CODE_OID")
	private String incCodeOid;

	@Column(name = "CSD_ACC_ID_OID")
	private String csdAccIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public IncomeExemptAcc(String incCodeOid, String csdAccIdOid, String recordStatus) {
		this.incCodeOid = incCodeOid;
		this.csdAccIdOid = csdAccIdOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public IncomeExemptAcc() {
	}

	/**
	 * @return Returns the csdAccIdOid.
	 */
	public String getCsdAccIdOid() {
		return csdAccIdOid;
	}

	/**
	 * @param csdAccIdOid The csdAccIdOid to set.
	 */
	public void setCsdAccIdOid(String csdAccIdOid) {
		this.csdAccIdOid = csdAccIdOid;
	}

	/** minimal constructor */
	public IncomeExemptAcc(String incCodeOid, String csdAccIdOid) {
		this.incCodeOid = incCodeOid;
		this.csdAccIdOid = csdAccIdOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIncCodeOid() {
		return this.incCodeOid;
	}

	public void setIncCodeOid(String incCodeOid) {
		this.incCodeOid = incCodeOid;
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
		if (!(other instanceof IncomeExemptAcc))
			return false;
		IncomeExemptAcc castOther = (IncomeExemptAcc) other;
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
