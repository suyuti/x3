package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.util.Date;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;
import tr.com.mkk.dao.cache.annotation.MksIndexedField;

/**
 * @author Hibernate CodeGenerator
 */
@MksCacheable(cacheName = "AccountClass")
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "ACCOUNT_CLASSES")
@Where(clause = "RECORD_STATUS='A'")
public class AccountClass implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@MksIndexedField
	@MksDisplayField(header = "Hesap Sınıfı")
	@NotNull(message = "[ACCOUNT_CLASSES] tablosundaki [ACC_CLASS] kolonu zorunlu bir alandır.")
	@Column(name = "ACC_CLASS")
	private String accClass;

	/** nullable persistent field */
	@Column(name = "IS_POOL")
	private String isPool;

	/** persistent field */
	@MksDisplayField(header = "Hesap Sınıfı Açıklama")
	@NotNull(message = "[ACCOUNT_CLASSES] tablosundaki [ACC_CLASS_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "ACC_CLASS_DESC")
	private String accClassDesc;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "NOMINEE_BEARER")
	private String nomineeBearer;

	/** nullable persistent field */

	/** nullable persistent field */

	/** persistent field */
	@OneToMany(mappedBy = "accountClass", fetch = FetchType.LAZY)
	@Where(clause = "RECORD_STATUS='A'")
	private Set<Account> accounts;

	/** full constructor */
	public AccountClass(String accClass, String isPool, String accClassDesc, String recordStatus,  
	         Set accounts) {
		this.accClass = accClass;
		this.isPool = isPool;
		this.accClassDesc = accClassDesc;
		this.recordStatus = recordStatus;

		this.accounts = accounts;
	}

	/** default constructor */
	public AccountClass() {
	}

	/** minimal constructor */
	public AccountClass(String accClass, String accClassDesc, Set accounts) {
		this.accClass = accClass;
		this.accClassDesc = accClassDesc;
		this.accounts = accounts;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getAccClass() {
		return this.accClass;
	}

	public void setAccClass(String accClass) {
		this.accClass = accClass;
	}

	public String getIsPool() {
		return this.isPool;
	}

	public void setIsPool(String isPool) {
		this.isPool = isPool;
	}

	public String getAccClassDesc() {
		return this.accClassDesc;
	}

	public void setAccClassDesc(String accClassDesc) {
		this.accClassDesc = accClassDesc;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public Set getAccounts() {
		return this.accounts;
	}

	public void setAccounts(Set accounts) {
		this.accounts = accounts;
	}

	public String getNomineeBearer() {
		return nomineeBearer;
	}

	public void setNomineeBearer(String nomineeBearer) {
		this.nomineeBearer = nomineeBearer;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof AccountClass))
			return false;
		AccountClass castOther = (AccountClass) other;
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