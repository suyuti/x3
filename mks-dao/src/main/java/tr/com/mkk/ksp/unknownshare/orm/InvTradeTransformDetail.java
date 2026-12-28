package tr.com.mkk.ksp.unknownshare.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.ksp.common.orm.SubAccount;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "EXCH_BAN_INV_TRADE_TRANS_DETAILS")
@Where(clause = "RECORD_STATUS='A'")
public class InvTradeTransformDetail implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[EXCH_BAN_INV_TRADE_TRANS_DETAILS] tablosundaki [TRANS_AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "TRANS_AMOUNT")
	private BigDecimal transAmount;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "EB_INV_TRADE_ORDER_TRANS_OID")
	private InvTradeTransform invTradeTransform;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "SUB_ACC_CODE_OID")
	private SubAccount subAccount;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ADD_DEF_CODE_OID")
	private SecAdditionalDef addDefCode;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getTransAmount() {
		return transAmount;
	}

	public void setTransAmount(BigDecimal transAmount) {
		this.transAmount = transAmount;
	}

	public InvTradeTransform getInvTradeTransform() {
		return invTradeTransform;
	}

	public void setInvTradeTransform(InvTradeTransform invTradeTransform) {
		this.invTradeTransform = invTradeTransform;
	}

	public SubAccount getSubAccount() {
		return subAccount;
	}

	public void setSubAccount(SubAccount subAccount) {
		this.subAccount = subAccount;
	}

	public SecAdditionalDef getAddDefCode() {
		return addDefCode;
	}

	public void setAddDefCode(SecAdditionalDef addDefCode) {
		this.addDefCode = addDefCode;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof InvTradeTransformDetail))
			return false;
		InvTradeTransformDetail castOther = (InvTradeTransformDetail) other;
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