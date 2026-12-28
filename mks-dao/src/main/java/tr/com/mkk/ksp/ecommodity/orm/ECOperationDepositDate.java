package tr.com.mkk.ksp.ecommodity.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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
@Table(name = "EC_OP_DEPOSIT_DAY")
@Where(clause = "RECORD_STATUS='A'")
public class ECOperationDepositDate implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "EC_OP_ENTRY_OID")
	private String ecOpEntryOid;

	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "DAY_COUNT")
	private BigDecimal dayCount;

	/** full constructor */
	public ECOperationDepositDate(String ecOpEntryOid, BigDecimal amount, BigDecimal dayCount) {
		this.ecOpEntryOid = ecOpEntryOid;
		this.amount = amount;
		this.dayCount = dayCount;
	}

	/** default constructor */
	public ECOperationDepositDate() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getEcOpEntryOid() {
		return this.ecOpEntryOid;
	}

	public void setEcOpEntryOid(String ecOpEntryOid) {
		this.ecOpEntryOid = ecOpEntryOid;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public BigDecimal getDayCount() {
		return this.dayCount;
	}

	public void setDayCount(BigDecimal dayCount) {
		this.dayCount = dayCount;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ECOperationDepositDate))
			return false;
		ECOperationDepositDate castOther = (ECOperationDepositDate) other;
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
