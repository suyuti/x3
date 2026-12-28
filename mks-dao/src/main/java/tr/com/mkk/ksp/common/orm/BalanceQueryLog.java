package tr.com.mkk.ksp.common.orm;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "BALANCE_QUERY_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class BalanceQueryLog implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[BALANCE_QUERY_LOGS] tablosundaki [RCALL_USERCODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RCALL_USERCODE_OID")
	private String userOid;

	@Column(name = "RCALL_DOMAIN")
	private String domain;

	@Column(name = "RCALL_SERVICE")
	private String service;

	@NotNull(message = "[BALANCE_QUERY_LOGS] tablosundaki [RCALL_MSG_FUNCTION_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RCALL_MSG_FUNCTION_OID")
	private String messageFunction;

	@NotNull(message = "[BALANCE_QUERY_LOGS] tablosundaki [RCALL_TIME] kolonu zorunlu bir alandır.")
	@Column(name = "RCALL_TIME")
	private String callTime;

	@NotNull(message = "[BALANCE_QUERY_LOGS] tablosundaki [RCALL_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "RCALL_DATE")
	private Date callDate;

	@NotNull(message = "[BALANCE_QUERY_LOGS] tablosundaki [RCALL_CRITERIAS] kolonu zorunlu bir alandır.")
	@Column(name = "RCALL_CRITERIAS")
	private String criterias;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public BalanceQueryLog(String userOid, String domain, String service, String messageFunction, String callTime, Date callDate, String criterias,
	        String recordStatus) {
		this.userOid = userOid;
		this.domain = domain;
		this.service = service;
		this.messageFunction = messageFunction;
		this.callTime = callTime;
		this.callDate = callDate;
		this.criterias = criterias;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public BalanceQueryLog() {
	}

	/** minimal constructor */
	public BalanceQueryLog(String userOid, String messageFunction, String callTime, String criterias) {
		this.userOid = userOid;
		this.messageFunction = messageFunction;
		this.callTime = callTime;
		this.criterias = criterias;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getUserOid() {
		return this.userOid;
	}

	public void setUserOid(String userOid) {
		this.userOid = userOid;
	}

	public String getDomain() {
		return this.domain;
	}

	public void setDomain(String domain) {
		this.domain = domain;
	}

	public String getService() {
		return this.service;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getMessageFunction() {
		return this.messageFunction;
	}

	public void setMessageFunction(String messageFunction) {
		this.messageFunction = messageFunction;
	}

	public String getCallTime() {
		return this.callTime;
	}

	public void setCallTime(String callTime) {
		this.callTime = callTime;
	}

	public Date getCallDate() {
		return this.callDate;
	}

	public void setCallDate(Date callDate) {
		this.callDate = callDate;
	}

	public String getCriterias() {
		return this.criterias;
	}

	public void setCriterias(String criterias) {
		this.criterias = criterias;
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
		if (!(other instanceof BalanceQueryLog))
			return false;
		BalanceQueryLog castOther = (BalanceQueryLog) other;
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
