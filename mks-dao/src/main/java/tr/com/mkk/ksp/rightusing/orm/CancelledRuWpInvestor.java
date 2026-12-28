package tr.com.mkk.ksp.rightusing.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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
@Table(name = "SEC_RU_WP_CANCEL_INVS")
@Where(clause = "RECORD_STATUS='A'")
public class CancelledRuWpInvestor implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "SEC_RU_WP_INV_OID")
	private String wpInvOid;

	@Column(name = "CORRBANK_ACC_TRANS_OID")
	private String corrbankTransOid;

	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[SEC_RU_WP_CANCEL_INVS] tablosundaki [WP_INV_CANCEL_REFNO] kolonu zorunlu bir alandır.")
	@Column(name = "WP_INV_CANCEL_REFNO")
	private BigDecimal refNo;

	/** full constructor */
	public CancelledRuWpInvestor(String wpInvOid, String corrbankTransOid, String opStat, BigDecimal refNo) {
		this.wpInvOid = wpInvOid;
		this.corrbankTransOid = corrbankTransOid;
		this.opStat = opStat;
		this.refNo = refNo;
	}

	/** default constructor */
	public CancelledRuWpInvestor() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getWpInvOid() {
		return this.wpInvOid;
	}

	public void setWpInvOid(String wpInvOid) {
		this.wpInvOid = wpInvOid;
	}

	public String getCorrbankTransOid() {
		return this.corrbankTransOid;
	}

	public void setCorrbankTransOid(String corrbankTransOid) {
		this.corrbankTransOid = corrbankTransOid;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public BigDecimal getRefNo() {
		return this.refNo;
	}

	public void setRefNo(BigDecimal refNo) {
		this.refNo = refNo;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof CancelledRuWpInvestor))
			return false;
		CancelledRuWpInvestor castOther = (CancelledRuWpInvestor) other;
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
