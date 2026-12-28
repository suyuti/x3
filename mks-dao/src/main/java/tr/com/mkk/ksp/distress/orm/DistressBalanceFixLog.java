package tr.com.mkk.ksp.distress.orm;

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
@DynamicUpdate
@DynamicInsert
@Table(name = "DIST_BALANCE_FIX_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class DistressBalanceFixLog implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@NotNull(message = "[DIST_BALANCE_FIX_LOGS] tablosundaki [SOURCE_DIST_BALANCE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SOURCE_DIST_BALANCE_OID")
	private String sourceDistBalanceOid;

	/** nullable persistent field */
	@NotNull(message = "[DIST_BALANCE_FIX_LOGS] tablosundaki [TARGET_DIST_BALANCE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "TARGET_DIST_BALANCE_OID")
	private String targetDistBalanceOid;

	/** nullable persistent field */
	@NotNull(message = "[DIST_BALANCE_FIX_LOGS] tablosundaki [AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	/** nullable persistent field */
	@NotNull(message = "[DIST_BALANCE_FIX_LOGS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;
	
	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getSourceDistBalanceOid() {
		return sourceDistBalanceOid;
	}

	public void setSourceDistBalanceOid(String sourceDistBalanceOid) {
		this.sourceDistBalanceOid = sourceDistBalanceOid;
	}

	public String getTargetDistBalanceOid() {
		return targetDistBalanceOid;
	}

	public void setTargetDistBalanceOid(String targetDistBalanceOid) {
		this.targetDistBalanceOid = targetDistBalanceOid;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DistressBalanceFixLog))
			return false;
		DistressBalanceFixLog castOther = (DistressBalanceFixLog) other;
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