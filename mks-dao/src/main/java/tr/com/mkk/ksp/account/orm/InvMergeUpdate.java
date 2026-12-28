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
@Table(name = "INV_MERGE_UPDATES")
@Where(clause = "RECORD_STATUS='A'")
public class InvMergeUpdate implements Serializable {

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
	@NotNull(message = "[INV_MERGE_UPDATES] tablosundaki [TABLE_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "TABLE_NAME")
	private String tableName;

	/** nullable persistent field */
	@NotNull(message = "[INV_MERGE_UPDATES] tablosundaki [UPDATED_OID] kolonu zorunlu bir alandır.")
	@Column(name = "UPDATED_OID")
	private String updatedOid;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "INV_MERGE_REG_OID")
	private InvMergeRegistry invMergeRegistry;

	/** full constructor */
	public InvMergeUpdate(String recordStatus, String tableName, String updatedOid,
	        tr.com.mkk.ksp.account.orm.InvMergeRegistry invMergeRegistry) {
		this.recordStatus = recordStatus;
		this.tableName = tableName;
		this.updatedOid = updatedOid;
		this.invMergeRegistry = invMergeRegistry;
	}

	/** default constructor */
	public InvMergeUpdate() {
	}

	/** minimal constructor */
	public InvMergeUpdate(tr.com.mkk.ksp.account.orm.InvMergeRegistry invMergeRegistry) {
		this.invMergeRegistry = invMergeRegistry;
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

	public String getTableName() {
		return this.tableName;
	}

	public void setTableName(String tableName) {
		this.tableName = tableName;
	}

	public String getUpdatedOid() {
		return this.updatedOid;
	}

	public void setUpdatedOid(String updatedOid) {
		this.updatedOid = updatedOid;
	}

	public tr.com.mkk.ksp.account.orm.InvMergeRegistry getInvMergeRegistry() {
		return this.invMergeRegistry;
	}

	public void setInvMergeRegistry(tr.com.mkk.ksp.account.orm.InvMergeRegistry invMergeRegistry) {
		this.invMergeRegistry = invMergeRegistry;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof InvMergeUpdate))
			return false;
		InvMergeUpdate castOther = (InvMergeUpdate) other;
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
