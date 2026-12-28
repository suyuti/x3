package tr.com.mkk.ksp.exchangeban.orm;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "EXCH_BAN_BALANCE_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class ExchBanBalanceLog implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[EXCH_BAN_BALANCE_LOGS] tablosundaki [CSD_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "CSD_ACC_ID_OID")
	private String accountOid;

	/** persistent field */
	@NotNull(message = "[EXCH_BAN_BALANCE_LOGS] tablosundaki [SUB_ACC_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SUB_ACC_CODE_OID")
	private String subAccountOid;

	/** persistent field */
	@NotNull(message = "[EXCH_BAN_BALANCE_LOGS] tablosundaki [OLD_ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "OLD_ADD_DEF_CODE_OID")
	private String oldAddDefCodeOid;

	/** persistent field */
	@NotNull(message = "[EXCH_BAN_BALANCE_LOGS] tablosundaki [NEW_ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "NEW_ADD_DEF_CODE_OID")
	private String newAddDefCodeOid;

	/** persistent field */
	@NotNull(message = "[EXCH_BAN_BALANCE_LOGS] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	/** persistent field */
	@NotNull(message = "[EXCH_BAN_BALANCE_LOGS] tablosundaki [BALANCE] kolonu zorunlu bir alandır.")
	@Column(name = "BALANCE")
	private BigDecimal balance;

	/** persistent field */
	@NotNull(message = "[EXCH_BAN_BALANCE_LOGS] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "EXCH_BAN_OID")
	private ExchangeBan exchangeBan;

	/** full constructor */
	public ExchBanBalanceLog(String accountOid, String subAccountOid, String oldAddDefCodeOid, String newAddDefCodeOid, String isinMicOid,
	        BigDecimal balance, String opType, tr.com.mkk.ksp.exchangeban.orm.ExchangeBan exchangeBan) {
		this.accountOid = accountOid;
		this.subAccountOid = subAccountOid;
		this.oldAddDefCodeOid = oldAddDefCodeOid;
		this.newAddDefCodeOid = newAddDefCodeOid;
		this.isinMicOid = isinMicOid;
		this.balance = balance;
		this.opType = opType;
		this.exchangeBan = exchangeBan;
	}

	/** default constructor */
	public ExchBanBalanceLog() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getAccountOid() {
		return this.accountOid;
	}

	public void setAccountOid(String accountOid) {
		this.accountOid = accountOid;
	}

	public String getSubAccountOid() {
		return this.subAccountOid;
	}

	public void setSubAccountOid(String subAccountOid) {
		this.subAccountOid = subAccountOid;
	}

	public String getOldAddDefCodeOid() {
		return this.oldAddDefCodeOid;
	}

	public void setOldAddDefCodeOid(String oldAddDefCodeOid) {
		this.oldAddDefCodeOid = oldAddDefCodeOid;
	}

	public String getNewAddDefCodeOid() {
		return this.newAddDefCodeOid;
	}

	public void setNewAddDefCodeOid(String newAddDefCodeOid) {
		this.newAddDefCodeOid = newAddDefCodeOid;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public BigDecimal getBalance() {
		return this.balance;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	public String getOpType() {
		return this.opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public tr.com.mkk.ksp.exchangeban.orm.ExchangeBan getExchangeBan() {
		return this.exchangeBan;
	}

	public void setExchangeBan(tr.com.mkk.ksp.exchangeban.orm.ExchangeBan exchangeBan) {
		this.exchangeBan = exchangeBan;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ExchBanBalanceLog))
			return false;
		ExchBanBalanceLog castOther = (ExchBanBalanceLog) other;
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
