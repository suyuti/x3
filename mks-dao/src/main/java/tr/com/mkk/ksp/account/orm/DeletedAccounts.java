package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "DELETED_ACCOUNTS")
@Where(clause = "RECORD_STATUS='A'")
public class DeletedAccounts implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@NotNull(message = "[DELETED_ACCOUNTS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@NotNull(message = "[DELETED_ACCOUNTS] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** nullable persistent field */
	@NotNull(message = "[DELETED_ACCOUNTS] tablosundaki [MBR_ACC_NO] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ACC_NO")
	private String mbrAccNo;

	/** nullable persistent field */
	@NotNull(message = "[DELETED_ACCOUNTS] tablosundaki [PROCESS_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "PROCESS_TYPE")
	private String processType;

	/** nullable persistent field */
	@NotNull(message = "[DELETED_ACCOUNTS] tablosundaki [DELETE_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "DELETE_DATE")
	@Convert(converter = DateStringConverter.class)
	private String deleteDate;

	/** nullable persistent field */
	@NotNull(message = "[DELETED_ACCOUNTS] tablosundaki [DELETE_TIME] kolonu zorunlu bir alandır.")
	@Column(name = "DELETE_TIME")
	private String deleteTime;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "ACC_PARTNERSHIP_TYPE")
	private String accPartnershipType;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ACC_CLASS_OID")
	private AccountClass accountClass;

	/** default constructor */
	public DeletedAccounts() {
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DeletedAccounts))
			return false;
		DeletedAccounts castOther = (DeletedAccounts) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getDeleteDate() {
		return deleteDate;
	}

	public void setDeleteDate(String deleteDate) {
		this.deleteDate = deleteDate;
	}

	public String getMbrAccNo() {
		return mbrAccNo;
	}

	public void setMbrAccNo(String mbrAccNo) {
		this.mbrAccNo = mbrAccNo;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getProcessType() {
		return processType;
	}

	public void setProcessType(String processType) {
		this.processType = processType;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getDeleteTime() {
		return deleteTime;
	}

	public void setDeleteTime(String deleteTime) {
		this.deleteTime = deleteTime;
	}

	public String getAccPartnershipType() {
		return accPartnershipType;
	}

	public void setAccPartnershipType(String accPartnershipType) {
		this.accPartnershipType = accPartnershipType;
	}

	public AccountClass getAccountClass() {
		return accountClass;
	}

	public void setAccountClass(AccountClass accountClass) {
		this.accountClass = accountClass;
	}

}
