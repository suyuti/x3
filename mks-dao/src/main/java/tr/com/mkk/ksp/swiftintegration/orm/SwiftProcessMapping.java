package tr.com.mkk.ksp.swiftintegration.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "SWIFT_PROCESS_MAPPING")
@Where(clause = "RECORD_STATUS='A'")
public class SwiftProcessMapping implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "SWIFT_MSG_TYPE")
	private String swiftMsgType;

	@Column(name = "SWIFT_MSG_FUNCTION")
	private String swiftMsgFunction;

	@Column(name = "MSG_TYPE")
	private String msgType;

	@Column(name = "MSG_FUNCTION")
	private String msgFunction;

	@Column(name = "QUEUE_NAME")
	private String queue;

	/** default constructor */
	public SwiftProcessMapping() {
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getSwiftMsgType() {
		return swiftMsgType;
	}

	public void setSwiftMsgType(String swiftMsgType) {
		this.swiftMsgType = swiftMsgType;
	}

	public String getSwiftMsgFunction() {
		return swiftMsgFunction;
	}

	public void setSwiftMsgFunction(String swiftMsgFunction) {
		this.swiftMsgFunction = swiftMsgFunction;
	}

	public String getMsgType() {
		return msgType;
	}

	public void setMsgType(String msgType) {
		this.msgType = msgType;
	}

	public String getMsgFunction() {
		return msgFunction;
	}

	public void setMsgFunction(String msgFunction) {
		this.msgFunction = msgFunction;
	}

	public String getQueue() {
		return queue;
	}

	public void setQueue(String queue) {
		this.queue = queue;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof SwiftProcessMapping))
			return false;
		SwiftProcessMapping castOther = (SwiftProcessMapping) other;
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
