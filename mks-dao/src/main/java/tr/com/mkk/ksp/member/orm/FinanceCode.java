package tr.com.mkk.ksp.member.orm;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "FINANCE_CODES")
@Where(clause = "RECORD_STATUS='A'")
public class FinanceCode implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@Column(name = "FINANCE_CODE")
	private String financeCode;

	/** persistent field */
	@Column(name = "FINANCE_CODE_DESC")
	private String financeCodeDesc;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */

	/** nullable persistent field */

	/** full constructor */
	public FinanceCode(String financeCode, String financeCodeDesc, String recordStatus,   String userCreated) {
		this.financeCode = financeCode;
		this.financeCodeDesc = financeCodeDesc;
		this.recordStatus = recordStatus;

	}

	/** default constructor */
	public FinanceCode() {
	}

	/** minimal constructor */
	public FinanceCode(String financeCode, String financeCodeDesc) {
		this.financeCode = financeCode;
		this.financeCodeDesc = financeCodeDesc;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getFinanceCode() {
		return this.financeCode;
	}

	public void setFinanceCode(String financeCode) {
		this.financeCode = financeCode;
	}

	public String getFinanceCodeDesc() {
		return this.financeCodeDesc;
	}

	public void setFinanceCodeDesc(String financeCodeDesc) {
		this.financeCodeDesc = financeCodeDesc;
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
		if (!(other instanceof FinanceCode))
			return false;
		FinanceCode castOther = (FinanceCode) other;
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
