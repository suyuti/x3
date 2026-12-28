package tr.com.mkk.ksp.accesscontrol.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;
import tr.com.mkk.dao.cache.annotation.MksIndexedField;
import tr.com.mkk.dao.cache.enums.CacheType;

/**
 * @author Hibernate CodeGenerator
 * 
 *         Uyari : Çoklu alana göre cache leme yapıldığından dolayı CacheType bilgisi Hazelcast olarak kalmalıdır !
 * 
 */
@MksCacheable(cacheName = "MsgFunctionCache", cacheType = CacheType.MAP)
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MSG_FUNCTIONS")
@Where(clause = "RECORD_STATUS='A'")
public class MsgFunction implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@MksIndexedField
	@MksDisplayField(header = "Mesaj İşlevi")
	@Column(name = "MSG_FUNCTION")
	private String msgFunction;

	/** nullable persistent field */
	@MksDisplayField(header = "Mesaj İşlevi Açıklama")
	@Column(name = "FUNC_DESC")
	private String functionDesc;

	/** persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MSG_TYPE_OID")
	private MsgType msgType;

	@Column(name = "CONFIRM_FLAG")
	private String confirmFlag;

	@NotNull(message = "[MSG_FUNCTIONS] tablosundaki [CONFIRM_CHECK_PERIOD] kolonu zorunlu bir alandır.")
	@Column(name = "CONFIRM_CHECK_PERIOD")
	private java.util.Date confirmCheckPeriod;

	@Column(name = "PRIORITY")
	private BigDecimal priority;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "PROCESS_TYPE")
	private String processType;

	@Column(name = "MERNIS_QUERY")
	private String mernisQueryAllowed;

	@Column(name = "MALIYE_QUERY")
	private String maliyeQueryAllowed;

	@MksDisplayField(header = "Kuyruk Adı")
	@Column(name = "QUEUE_NAME")
	private String queueName;

	public String getRecordStatus() {
		return recordStatus;
	}

	/**
	 * @return Returns the ackCheckPeriod.
	 */
	public java.util.Date getConfirmCheckPeriod() {
		return confirmCheckPeriod;
	}

	/**
	 * @param ackCheckPeriod The ackCheckPeriod to set.
	 */
	public void setConfirmCheckPeriod(java.util.Date ackCheckPeriod) {
		this.confirmCheckPeriod = ackCheckPeriod;
	}

	/**
	 * @return Returns the ackFlag.
	 */
	public String getConfirmFlag() {
		return confirmFlag;
	}

	/**
	 * @param ackFlag The ackFlag to set.
	 */
	public void setConfirmFlag(String ackFlag) {
		this.confirmFlag = ackFlag;
	}

	public void setRecordStatus(String string) {
		recordStatus = string;
	}

	/** full constructor */
	public MsgFunction(String objid, String msgFunction, String functionDesc,
	        tr.com.mkk.ksp.accesscontrol.orm.MsgType msgType) {
		this.objid = objid;
		this.msgFunction = msgFunction;
		this.functionDesc = functionDesc;
		this.msgType = msgType;
	}

	/** default constructor */
	public MsgFunction() {
	}

	/** minimal constructor */
	public MsgFunction(String objid, tr.com.mkk.ksp.accesscontrol.orm.MsgType msgType) {
		this.objid = objid;
		this.msgType = msgType;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMsgFunction() {
		return this.msgFunction;
	}

	public void setMsgFunction(String msgFunction) {
		this.msgFunction = msgFunction;
	}

	public String getFunctionDesc() {
		return this.functionDesc;
	}

	public void setFunctionDesc(String functionDesc) {
		this.functionDesc = functionDesc;
	}

	public tr.com.mkk.ksp.accesscontrol.orm.MsgType getMsgType() {
		return this.msgType;
	}

	public void setMsgType(tr.com.mkk.ksp.accesscontrol.orm.MsgType msgType) {
		this.msgType = msgType;
	}

	public BigDecimal getPriority() {
		return priority;
	}

	public void setPriority(BigDecimal priority) {
		this.priority = priority;
	}

	public String toString() {
		return new ToStringBuilder(this).append("objid", getObjid()).toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MsgFunction))
			return false;
		MsgFunction castOther = (MsgFunction) other;
		return new EqualsBuilder().append(this.getObjid(), castOther.getObjid()).isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder().append(getObjid()).toHashCode();
	}

	public String getProcessType() {
		return processType;
	}

	public void setProcessType(String processType) {
		this.processType = processType;
	}

	public String getQueueName() {
		return queueName;
	}

	public void setQueueName(String queueName) {
		this.queueName = queueName;
	}

	public String getMernisQueryAllowed() {
		return mernisQueryAllowed;
	}

	public void setMernisQueryAllowed(String mernisQueryAllowed) {
		this.mernisQueryAllowed = mernisQueryAllowed;
	}

	public String getMaliyeQueryAllowed() {
		return maliyeQueryAllowed;
	}

	public void setMaliyeQueryAllowed(String maliyeQueryAllowed) {
		this.maliyeQueryAllowed = maliyeQueryAllowed;
	}
}