package tr.com.mkk.ksp.management.orm;

import java.io.Serializable;
import java.sql.Clob;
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
@Table(name = "QUERY_DEFS")
@Where(clause = "RECORD_STATUS='A'")
public class QueryDef implements Serializable {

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
	@NotNull(message = "[QUERY_DEFS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@NotNull(message = "[QUERY_DEFS] tablosundaki [SQL_REF] kolonu zorunlu bir alandır.")
	@Column(name = "SQL_REF")
	private String sqlRef;

	/** nullable persistent field */
	@NotNull(message = "[QUERY_DEFS] tablosundaki [SQL_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "SQL_NAME")
	private String sqlName;

	/** nullable persistent field */
	@Column(name = "SQL_EXPECTED_RESULT")
	private String expectedResult;

	/** nullable persistent field */
	@Column(name = "MSG_TYPE_OID")
	private String msgTypeOid;

	/** nullable persistent field */
	@Column(name = "MSG_FUNCTION_OID")
	private String msgFunctionOid;

	/** nullable persistent field */
	@NotNull(message = "[QUERY_DEFS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "SQL_STAT")
	private String sqlStat;

	/** nullable persistent field */
	@Column(name = "SQL_QUERY")
	private Clob sqlQuery;

	/** nullable persistent field */
	@NotNull(message = "[QUERY_DEFS] tablosundaki [DEF_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "DEF_DATE")
	private Date defDate;

	/** nullable persistent field */
	@Column(name = "ENTRY_MBR_USERCODE_OID")
	private String entryMbrUsercodeOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public QueryDef() {
	}

	public QueryDef(String msgIdOid, String sqlRef, String sqlName, String expectedResult, String msgTypeOid, String msgFunctionOid, String opStat,
	        String sqlStat, Clob sqlQuery, Date defDate, String entryMbrUsercodeOid, String recordStatus) {
		this.msgIdOid = msgIdOid;
		this.sqlRef = sqlRef;
		this.sqlName = sqlName;
		this.expectedResult = expectedResult;
		this.msgTypeOid = msgTypeOid;
		this.msgFunctionOid = msgFunctionOid;
		this.opStat = opStat;
		this.sqlStat = sqlStat;
		this.sqlQuery = sqlQuery;
		this.defDate = defDate;
		this.entryMbrUsercodeOid = entryMbrUsercodeOid;
		this.recordStatus = recordStatus;
	}

	public Date getDefDate() {
		return defDate;
	}

	public void setDefDate(Date defDate) {
		this.defDate = defDate;
	}

	public String getEntryMbrUsercodeOid() {
		return entryMbrUsercodeOid;
	}

	public void setEntryMbrUsercodeOid(String entryMbrUsercodeOid) {
		this.entryMbrUsercodeOid = entryMbrUsercodeOid;
	}

	public String getExpectedResult() {
		return expectedResult;
	}

	public void setExpectedResult(String expectedResult) {
		this.expectedResult = expectedResult;
	}

	public String getMsgFunctionOid() {
		return msgFunctionOid;
	}

	public void setMsgFunctionOid(String msgFunctionOid) {
		this.msgFunctionOid = msgFunctionOid;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getMsgTypeOid() {
		return msgTypeOid;
	}

	public void setMsgTypeOid(String msgTypeOid) {
		this.msgTypeOid = msgTypeOid;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getSqlName() {
		return sqlName;
	}

	public void setSqlName(String sqlName) {
		this.sqlName = sqlName;
	}

	public String getSqlRef() {
		return sqlRef;
	}

	public void setSqlRef(String sqlRef) {
		this.sqlRef = sqlRef;
	}

	public String getSqlStat() {
		return sqlStat;
	}

	public void setSqlStat(String sqlStat) {
		this.sqlStat = sqlStat;
	}

	public Clob getSqlQuery() {
		return sqlQuery;
	}

	public void setSqlQuery(Clob sqlQuery) {
		this.sqlQuery = sqlQuery;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof QueryDef))
			return false;
		QueryDef castOther = (QueryDef) other;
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
