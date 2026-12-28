package tr.com.mkk.ksp.management.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "QUERY_GROUP_CONTENTS")
@Where(clause = "RECORD_STATUS='A'")
public class QueryGroupContent implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "QUERY_GROUP_DEF_OID")
	private String queryGroupDefOid;

	@Column(name = "SQL_REF")
	private String sqlRef;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getQueryGroupDefOid() {
		return queryGroupDefOid;
	}

	public void setQueryGroupDefOid(String queryGroupDefOid) {
		this.queryGroupDefOid = queryGroupDefOid;
	}

	public String getSqlRef() {
		return sqlRef;
	}

	public void setSqlRef(String sqlRef) {
		this.sqlRef = sqlRef;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public boolean equals(Object other) {
		if (!(other instanceof QueryGroupContent))
			return false;
		QueryGroupContent castOther = (QueryGroupContent) other;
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