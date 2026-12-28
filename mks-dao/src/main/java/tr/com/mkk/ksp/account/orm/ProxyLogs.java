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

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.ksp.member.orm.Member;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "PROXY_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class ProxyLogs implements Serializable {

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
	@Column(name = "UPDATE_DATE")
	private Date updateDate;

	/** nullable persistent field */
	@Column(name = "UPDATE_TIME")
	private String updateTime;

	/** nullable persistent field */
	@Column(name = "PRX_LOG_OP_TYPE")
	private String prxLogOpType;

	/** nullable persistent field */
	@Column(name = "CSD_ACC_ID_OID")
	private String csdAccIdOid;

	/** nullable persistent field */
	@Column(name = "REGISTRY_NO_OID")
	private String registryNoOid;

	/** nullable persistent field */
	@Column(name = "UPDATED_FIELD_OID")
	private String updatedFieldOid;

	/** nullable persistent field */
	@Column(name = "OLD_VALUE")
	private String oldValue;

	/** nullable persistent field */
	@Column(name = "NEW_VALUE")
	private String newValue;

	/** nullable persistent field */
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@Column(name = "APP_MBR_USERCODE_OID")
	private String appMbrUserCodeOid;

	/** nullable persistent field */
	@Column(name = "PROXY_OID")
	private String proxyOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_ID_OID")
	private Member member;

	/** full constructor */
	public ProxyLogs(Date updateDate, String updateTime, String prxLogOpType, String registryNoOid, String updatedFieldOid, String oldValue,
	        String newValue, String msgIdOid, String appMbrUserCodeOid, String proxyOid, String recordStatus,
	        tr.com.mkk.ksp.member.orm.Member member) {
		this.updateDate = updateDate;
		this.updateTime = updateTime;
		this.prxLogOpType = prxLogOpType;
		this.registryNoOid = registryNoOid;
		this.updatedFieldOid = updatedFieldOid;
		this.oldValue = oldValue;
		this.newValue = newValue;
		this.msgIdOid = msgIdOid;
		this.appMbrUserCodeOid = appMbrUserCodeOid;
		this.proxyOid = proxyOid;
		this.recordStatus = recordStatus;
		this.member = member;
	}

	/** default constructor */
	public ProxyLogs() {
	}

	/** minimal constructor */
	public ProxyLogs(String csdAccIdOid) {
		this.csdAccIdOid = csdAccIdOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public Date getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(Date updateDate) {
		this.updateDate = updateDate;
	}

	public String getUpdateTime() {
		return updateTime;
	}

	public void setUpdateTime(String updateTime) {
		this.updateTime = updateTime;
	}

	public String getPrxLogOpType() {
		return prxLogOpType;
	}

	public void setPrxLogOpType(String prxLogOpType) {
		this.prxLogOpType = prxLogOpType;
	}

	public String getCsdAccIdOid() {
		return this.csdAccIdOid;
	}

	public void setCsdAccIdOid(String csdAccIdOid) {
		this.csdAccIdOid = csdAccIdOid;
	}

	public String getRegistryNoOid() {
		return this.registryNoOid;
	}

	public void setRegistryNoOid(String registryNoOid) {
		this.registryNoOid = registryNoOid;
	}

	public String getUpdatedFieldOid() {
		return updatedFieldOid;
	}

	public void setUpdatedFieldOid(String updatedFieldOid) {
		this.updatedFieldOid = updatedFieldOid;
	}

	public String getOldValue() {
		return oldValue;
	}

	public void setOldValue(String oldValue) {
		this.oldValue = oldValue;
	}

	public String getNewValue() {
		return newValue;
	}

	public void setNewValue(String newValue) {
		this.newValue = newValue;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getProxyOid() {
		return proxyOid;
	}

	public void setProxyOid(String proxyOid) {
		this.proxyOid = proxyOid;
	}

	public String getAppMbrUserCodeOid() {
		return appMbrUserCodeOid;
	}

	public void setAppMbrUserCodeOid(String appMbrUserCodeOid) {
		this.appMbrUserCodeOid = appMbrUserCodeOid;
	}

	public tr.com.mkk.ksp.member.orm.Member getMember() {
		return this.member;
	}

	public void setMember(tr.com.mkk.ksp.member.orm.Member member) {
		this.member = member;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ProxyLogs))
			return false;
		ProxyLogs castOther = (ProxyLogs) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

}
