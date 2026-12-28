package tr.com.mkk.ksp.management.orm;

import java.io.Serializable;
import java.util.Date;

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
@Table(name = "QUERY_RUN_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class QueryRunLog implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@NotNull(message = "[QUERY_RUN_LOGS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@NotNull(message = "[QUERY_RUN_LOGS] tablosundaki [QUERY_DEF_OID] kolonu zorunlu bir alandır.")
	@Column(name = "QUERY_DEF_OID")
	private String queryDefOid;

	/** nullable persistent field */
	@Column(name = "FILE_LOC")
	private String filePath;

	/** nullable persistent field */
	@Column(name = "RUN_DATE")
	private Date runDate;

	/** nullable persistent field */
	@Column(name = "MBR_USERCODE_OID")
	private String mbrUsercodeOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public QueryRunLog() {
	}

	public QueryRunLog(String msgIdOid, String queryDefOid, String filePath, Date runDate, String mbrUsercodeOid, String recordStatus) {
		this.msgIdOid = msgIdOid;
		this.queryDefOid = queryDefOid;
		this.filePath = filePath;
		this.runDate = runDate;
		this.mbrUsercodeOid = mbrUsercodeOid;
		this.recordStatus = recordStatus;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public String getMbrUsercodeOid() {
		return mbrUsercodeOid;
	}

	public void setMbrUsercodeOid(String mbrUsercodeOid) {
		this.mbrUsercodeOid = mbrUsercodeOid;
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

	public String getQueryDefOid() {
		return queryDefOid;
	}

	public void setQueryDefOid(String queryDefOid) {
		this.queryDefOid = queryDefOid;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public Date getRunDate() {
		return runDate;
	}

	public void setRunDate(Date runDate) {
		this.runDate = runDate;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof QueryRunLog))
			return false;
		QueryRunLog castOther = (QueryRunLog) other;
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
