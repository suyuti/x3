package tr.com.mkk.ksp.account.orm;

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
@Table(name = "DOR_ACC_BALANCE")
@Where(clause = "RECORD_STATUS='A'")
public class DorAccBalance implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@NotNull(message = "[DOR_ACC_BALANCE] tablosundaki [BALANCE] kolonu zorunlu bir alandır.")
	@Column(name = "BALANCE")
	private BigDecimal balance;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@NotNull(message = "[DOR_ACC_BALANCE] tablosundaki [SUB_ACC_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SUB_ACC_CODE_OID")
	private String subAccCodeOid;

	/** nullable persistent field */
	@NotNull(message = "[DOR_ACC_BALANCE] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	/** nullable persistent field */
	@NotNull(message = "[DOR_ACC_BALANCE] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "DOR_ACC_ID_OID")
	private DormantAccount dormantAccount;

	/** full constructor */
	public DorAccBalance(BigDecimal balance, String recordStatus, String subAccCodeOid, String isinMicOid, String addDefCodeOid,
	        tr.com.mkk.ksp.account.orm.DormantAccount dormantAccount) {
		this.balance = balance;
		this.recordStatus = recordStatus;
		this.subAccCodeOid = subAccCodeOid;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
		this.dormantAccount = dormantAccount;
	}

	/** default constructor */
	public DorAccBalance() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getBalance() {
		return this.balance;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getSubAccCodeOid() {
		return this.subAccCodeOid;
	}

	public void setSubAccCodeOid(String subAccCodeOid) {
		this.subAccCodeOid = subAccCodeOid;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getAddDefCodeOid() {
		return this.addDefCodeOid;
	}

	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	public tr.com.mkk.ksp.account.orm.DormantAccount getDormantAccount() {
		return this.dormantAccount;
	}

	public void setDormantAccount(tr.com.mkk.ksp.account.orm.DormantAccount dormantAccount) {
		this.dormantAccount = dormantAccount;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DorAccBalance))
			return false;
		DorAccBalance castOther = (DorAccBalance) other;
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
