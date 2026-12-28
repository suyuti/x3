package tr.com.mkk.ksp.accesscontrol.orm;

import java.io.Serializable;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;
import tr.com.mkk.dao.cache.annotation.MksIndexedField;
import tr.com.mkk.dao.cache.enums.CacheType;
import tr.com.mkk.ksp.common.orm.Message;

/**
 * @author Hibernate CodeGenerator
 */
@MksCacheable(cacheName = "MsgTypeCache", cacheType = CacheType.MAP)
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MSG_TYPES")
@Where(clause = "RECORD_STATUS='A'")
public class MsgType implements Serializable, Comparable<MsgType> {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@MksIndexedField
	@MksDisplayField(header = "Mesaj Türü")
	@NotNull(message = "[MSG_TYPES] tablosundaki [MSG_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_TYPE")
	private String msgType;

	/** persistent field */
	@MksDisplayField(header = "Mesaj Türü Açıklama")
	@NotNull(message = "[MSG_TYPES] tablosundaki [MSG_TYPE_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_TYPE_DESC")
	private String msgTypeDesc;

	/** persistent field */
	@OneToMany(fetch = FetchType.LAZY)
	@JoinColumn(name = "MSG_TYPE_OID")
	private Set<Message> messages;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String string) {
		recordStatus = string;
	}

	/** full constructor */
	public MsgType(String msgType, String msgTypeDesc, Set messages) {
		this.msgType = msgType;
		this.msgTypeDesc = msgTypeDesc;
		this.messages = messages;
	}

	/** default constructor */
	public MsgType() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMsgType() {
		return this.msgType;
	}

	public void setMsgType(String msgType) {
		this.msgType = msgType;
	}

	public String getMsgTypeDesc() {
		return this.msgTypeDesc;
	}

	public void setMsgTypeDesc(String msgTypeDesc) {
		this.msgTypeDesc = msgTypeDesc;
	}

	public Set getMessages() {
		return this.messages;
	}

	public void setMessages(Set messages) {
		this.messages = messages;
	}

	public String toString() {
		return new ToStringBuilder(this).append("objid", getObjid()).toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MsgType))
			return false;
		MsgType castOther = (MsgType) other;
		return new EqualsBuilder().append(this.getObjid(), castOther.getObjid()).isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder().append(getObjid()).toHashCode();
	}

	@Override
	public int compareTo(MsgType o) {
		return equals(o) ? 0 : o.getMsgType().compareTo(this.msgType);
	}

}