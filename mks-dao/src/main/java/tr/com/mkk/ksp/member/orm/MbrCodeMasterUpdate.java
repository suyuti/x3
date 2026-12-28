package tr.com.mkk.ksp.member.orm;

import java.io.Serializable;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MEMBER_CODE_MASTER_UPDATE")
@Where(clause = "RECORD_STATUS='A'")
public class MbrCodeMasterUpdate implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5267316065275216981L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[MEMBER_CODE_MASTER_UPDATE] tablosundaki [TABLE_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "TABLE_NAME")
	private String tableName;

	/** persistent field */
	@NotNull(message = "[MEMBER_CODE_MASTER_UPDATE] tablosundaki [COLUMN_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "COLUMN_NAME")
	private String columnName;

	/** persistent field */
	@Column(name = "ENVIRONMENT")
	private String environment;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public MbrCodeMasterUpdate(String tableName, String columnName, String recordStatus) {
		this.tableName = tableName;
		this.columnName = columnName;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public MbrCodeMasterUpdate() {
	}

	/** minimal constructor */
	public MbrCodeMasterUpdate(String tableName, String columnName) {
		this.tableName = tableName;
		this.columnName = columnName;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getTableName() {
		return this.tableName;
	}

	public void setTableName(String tableName) {
		this.tableName = tableName;
	}

	public String getColumnName() {
		return this.columnName;
	}

	public void setColumnName(String columnName) {
		this.columnName = columnName;
	}

	public void setEnvironment(String environment) {
		this.environment = environment;
	}

	public String getEnvironment() {
		return environment;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MbrCodeMasterUpdate))
			return false;
		MbrCodeMasterUpdate castOther = (MbrCodeMasterUpdate) other;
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
