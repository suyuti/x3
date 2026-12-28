package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;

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
@Table(name = "ACCOUNT_LOG_OPS")
@Where(clause = "RECORD_STATUS='A'")
public class AccountLogOperation implements Serializable {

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
	@NotNull(message = "[ACCOUNT_LOG_OPS] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	/** nullable persistent field */
	@NotNull(message = "[ACCOUNT_LOG_OPS] tablosundaki [OP_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "OP_DESC")
	private String description;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "PARENT_OID")
	private AccountLogOperation parentOperation;

	/** full constructor */
	public AccountLogOperation(String recordStatus, String opType, String description,
	        tr.com.mkk.ksp.account.orm.AccountLogOperation parentOperation) {
		this.recordStatus = recordStatus;
		this.opType = opType;
		this.description = description;
		this.parentOperation = parentOperation;
	}

	/** default constructor */
	public AccountLogOperation() {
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

	public String getOpType() {
		return this.opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public tr.com.mkk.ksp.account.orm.AccountLogOperation getParentOperation() {
		return this.parentOperation;
	}

	public void setParentOperation(tr.com.mkk.ksp.account.orm.AccountLogOperation parentOperation) {
		this.parentOperation = parentOperation;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof AccountLogOperation))
			return false;
		AccountLogOperation castOther = (AccountLogOperation) other;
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
