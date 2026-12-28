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
@Table(name = "INCOME_TYPES")
@Where(clause = "RECORD_STATUS='A'")
public class IncomeType implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "INC_TYPE")
	private String incomeType;

	@Column(name = "INC_TYPE_CODE")
	private String incomeTypeCode;

	@Column(name = "INC_TYPE_DESC")
	private String incomeTypeDesc;

	@Column(name = "COMM_TYPE")
	private String commType;

	/** full constructor */
	public IncomeType(String incomeType, String incomeTypeCode, String incomeTypeDesc, String commType) {
		this.incomeType = incomeType;
		this.incomeTypeCode = incomeTypeCode;
		this.incomeTypeDesc = incomeTypeDesc;
		this.commType = commType;
	}

	/** default constructor */
	public IncomeType() {
	}

	/** minimal constructor */
	public IncomeType(String incomeType, String incomeTypeDesc) {
		this.incomeType = incomeType;
		this.incomeTypeDesc = incomeTypeDesc;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIncomeType() {
		return this.incomeType;
	}

	public void setIncomeType(String incomeType) {
		this.incomeType = incomeType;
	}

	public String getIncomeTypeCode() {
		return this.incomeTypeCode;
	}

	public void setIncomeTypeCode(String incomeTypeCode) {
		this.incomeTypeCode = incomeTypeCode;
	}

	public String getIncomeTypeDesc() {
		return this.incomeTypeDesc;
	}

	public void setIncomeTypeDesc(String incomeTypeDesc) {
		this.incomeTypeDesc = incomeTypeDesc;
	}

	public String getCommType() {
		return this.commType;
	}

	public void setCommType(String commType) {
		this.commType = commType;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof IncomeType))
			return false;
		IncomeType castOther = (IncomeType) other;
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
