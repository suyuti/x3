package tr.com.mkk.ksp.ecommodity.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "EC_INV_GROSS_PRE_ORDER_DGS")
@Where(clause = "RECORD_STATUS='A'")
public class ECInvGrossPreOrderDgs implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "PRE_ORDER_OID")
	private ECInvGrossPreOrder preOrder;
	
	@Column(name = "AMOUNT")
	private BigDecimal amount;
	
	@Column(name = "DEPO_DAY_COUNT")
	private BigDecimal depoDayCount;
	
	public ECInvGrossPreOrderDgs() {
	}
	
	public ECInvGrossPreOrderDgs(ECInvGrossPreOrder preOrder, BigDecimal amount, BigDecimal depoDayCount) {
		super();
		this.preOrder = preOrder;
		this.amount = amount;
		this.depoDayCount = depoDayCount;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public ECInvGrossPreOrder getPreOrder() {
		return preOrder;
	}

	public void setPreOrder(ECInvGrossPreOrder preOrder) {
		this.preOrder = preOrder;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public BigDecimal getDepoDayCount() {
		return depoDayCount;
	}

	public void setDepoDayCount(BigDecimal depoDayCount) {
		this.depoDayCount = depoDayCount;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ECInvGrossPreOrderDgs))
			return false;
		ECInvGrossPreOrderDgs castOther = (ECInvGrossPreOrderDgs) other;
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