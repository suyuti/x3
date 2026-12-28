package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.util.Date;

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
@Table(name = "INVESTOR_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class InvestorLog implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7882018369328774742L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@NotNull(message = "[INVESTOR_LOGS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@Column(name = "ENT_MBR_USERCODE_OID")
	private String entMbrUserOid;

	/** nullable persistent field */
	@NotNull(message = "[INVESTOR_LOGS] tablosundaki [APP_MBR_USERCODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "APP_MBR_USERCODE_OID")
	private String appMbrUserOid;

	/** nullable persistent field */
	@Column(name = "OLD_VALUE")
	private String oldValue;

	/** nullable persistent field */
	@Column(name = "NEW_VALUE")
	private String newValue;

	/** nullable persistent field */
	@Column(name = "DESCRIPTION")
	private String description;

	/** nullable persistent field */

	/** nullable persistent field */
	@NotNull(message = "[INVESTOR_LOGS] tablosundaki [UPDATE_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "UPDATE_DATE")
	private Date updateDate;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CSD_ACC_ID_OID")
	private Account account;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REGISTRY_NO_OID")
	private Investor investor;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "UPDATED_FIELD_OID")
	private InvLogFieldMapping updatedField;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "INV_LOG_OP_OID")
	private InvLogOperation operation;

	/** full constructor */
	public InvestorLog(String recordStatus, String msgIdOid, String entMbrUserOid, String appMbrUserOid, String oldValue, String newValue,
	        String description, tr.com.mkk.ksp.account.orm.Account account, tr.com.mkk.ksp.account.orm.Investor investor,
	        tr.com.mkk.ksp.account.orm.InvLogFieldMapping updatedField,
	        tr.com.mkk.ksp.account.orm.InvLogOperation operation) {
		this.recordStatus = recordStatus;
		this.msgIdOid = msgIdOid;
		this.entMbrUserOid = entMbrUserOid;
		this.appMbrUserOid = appMbrUserOid;
		this.oldValue = oldValue;
		this.newValue = newValue;
		this.description = description;
		this.account = account;
		this.investor = investor;
		this.updatedField = updatedField;
		this.operation = operation;
	}

	/** default constructor */
	public InvestorLog() {
	}

	/** minimal constructor */
	public InvestorLog(tr.com.mkk.ksp.account.orm.Investor investor,
	        tr.com.mkk.ksp.account.orm.InvLogFieldMapping updatedField) {
		this.investor = investor;
		this.updatedField = updatedField;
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

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getEntMbrUserOid() {
		return this.entMbrUserOid;
	}

	public void setEntMbrUserOid(String entMbrUserOid) {
		this.entMbrUserOid = entMbrUserOid;
	}

	public String getAppMbrUserOid() {
		return this.appMbrUserOid;
	}

	public void setAppMbrUserOid(String appMbrUserOid) {
		this.appMbrUserOid = appMbrUserOid;
	}

	public String getOldValue() {
		return this.oldValue;
	}

	public void setOldValue(String oldValue) {
		this.oldValue = oldValue;
	}

	public String getNewValue() {
		return this.newValue;
	}

	public void setNewValue(String newValue) {
		this.newValue = newValue;
	}

	public Date getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(Date updateDate) {
		this.updateDate = updateDate;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public tr.com.mkk.ksp.account.orm.Account getAccount() {
		return this.account;
	}

	public void setAccount(tr.com.mkk.ksp.account.orm.Account account) {
		this.account = account;
	}

	public tr.com.mkk.ksp.account.orm.Investor getInvestor() {
		return this.investor;
	}

	public void setInvestor(tr.com.mkk.ksp.account.orm.Investor investor) {
		this.investor = investor;
	}

	public tr.com.mkk.ksp.account.orm.InvLogFieldMapping getUpdatedField() {
		return this.updatedField;
	}

	public void setUpdatedField(tr.com.mkk.ksp.account.orm.InvLogFieldMapping updatedField) {
		this.updatedField = updatedField;
	}

	public tr.com.mkk.ksp.account.orm.InvLogOperation getOperation() {
		return this.operation;
	}

	public void setOperation(tr.com.mkk.ksp.account.orm.InvLogOperation operation) {
		this.operation = operation;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof InvestorLog))
			return false;
		InvestorLog castOther = (InvestorLog) other;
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
