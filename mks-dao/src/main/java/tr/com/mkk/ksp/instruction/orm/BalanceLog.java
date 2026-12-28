package tr.com.mkk.ksp.instruction.orm;

import java.io.Serializable;
import java.math.BigDecimal;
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
@Table(name = "BALANCE_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class BalanceLog implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "BALANCE_OID")
	private String balanceOid;

	/** nullable persistent field */
	@Column(name = "PREV_BALANCE_OID")
	private String prevBalanceOid;

	/** nullable persistent field */
	@Column(name = "INST_OID")
	private String instOid;

	/** nullable persistent field */
	@Column(name = "PREV_AMOUNT")
	private BigDecimal prevAmount;

	/** nullable persistent field */
	@Column(name = "NEXT_AMOUNT")
	private BigDecimal nextAmount;

	/** nullable persistent field */
	@Column(name = "OP_DATE")
	private Date opDate;

	/** nullable persistent field */
	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "INST_CODE_OID")
	private String instCodeOid;

	/** default constructor */
	public BalanceLog() {
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getBalanceOid() {
		return balanceOid;
	}

	public void setBalanceOid(String balanceOid) {
		this.balanceOid = balanceOid;
	}

	public String getPrevBalanceOid() {
		return prevBalanceOid;
	}

	public void setPrevBalanceOid(String prevBalanceOid) {
		this.prevBalanceOid = prevBalanceOid;
	}

	public String getInstOid() {
		return instOid;
	}

	public void setInstOid(String instOid) {
		this.instOid = instOid;
	}

	public BigDecimal getPrevAmount() {
		return prevAmount;
	}

	public void setPrevAmount(BigDecimal prevAmount) {
		this.prevAmount = prevAmount;
	}

	public BigDecimal getNextAmount() {
		return nextAmount;
	}

	public void setNextAmount(BigDecimal nextAmount) {
		this.nextAmount = nextAmount;
	}

	public Date getOpDate() {
		return opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public String getOpType() {
		return opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getInstCodeOid() {
		return instCodeOid;
	}

	public void setInstCodeOid(String instCodeOid) {
		this.instCodeOid = instCodeOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof BalanceLog))
			return false;
		BalanceLog castOther = (BalanceLog) other;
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
