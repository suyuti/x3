package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "ACC_NO_UPDATES")
@Where(clause = "RECORD_STATUS='A'")
public class AccountNoUpdate implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "AIM_OID")
	private String aimOid;

	/** nullable persistent field */
	@Column(name = "BW_OID")
	private String bwOid;

	/** nullable persistent field */
	@Column(name = "MBR_ISIN_BALANCE_OID")
	private String mibOid;

	/** nullable persistent field */
	@Column(name = "TEMP_ACC_ID_OID")
	private String taimOid;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ACC_UPDATE_OID")
	private AccountUpdate accountUpdate;

	/** full constructor */
	public AccountNoUpdate(String recordStatus, String aimOid, String bwOid, String mibOid, String taimOid,
	        tr.com.mkk.ksp.account.orm.AccountUpdate accountUpdate) {
		this.recordStatus = recordStatus;
		this.aimOid = aimOid;
		this.bwOid = bwOid;
		this.mibOid = mibOid;
		this.taimOid = taimOid;
		this.accountUpdate = accountUpdate;
	}

	/** default constructor */
	public AccountNoUpdate() {
	}

	/** minimal constructor */
	public AccountNoUpdate(tr.com.mkk.ksp.account.orm.AccountUpdate accountUpdate) {
		this.accountUpdate = accountUpdate;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getAimOid() {
		return this.aimOid;
	}

	public void setAimOid(String aimOid) {
		this.aimOid = aimOid;
	}

	public String getBwOid() {
		return this.bwOid;
	}

	public void setBwOid(String bwOid) {
		this.bwOid = bwOid;
	}

	public String getMibOid() {
		return this.mibOid;
	}

	public void setMibOid(String mibOid) {
		this.mibOid = mibOid;
	}

	public String getTaimOid() {
		return this.taimOid;
	}

	public void setTaimOid(String taimOid) {
		this.taimOid = taimOid;
	}

	public tr.com.mkk.ksp.account.orm.AccountUpdate getAccountUpdate() {
		return this.accountUpdate;
	}

	public void setAccountUpdate(tr.com.mkk.ksp.account.orm.AccountUpdate accountUpdate) {
		this.accountUpdate = accountUpdate;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof AccountNoUpdate))
			return false;
		AccountNoUpdate castOther = (AccountNoUpdate) other;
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
