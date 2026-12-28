package tr.com.mkk.ksp.accesscontrol.orm;

import java.io.Serializable;
import java.math.BigDecimal;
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
 * 
 * @author memek
 *
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "INVESTOR_PASSWORD_INFO_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class InvestorPasswordInfoLog implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[INVESTOR_PASSWORD_INFO_LOGS] tablosundaki [REGISTRY_NO_OID] kolonu zorunlu bir alandır.")
	@Column(name = "REGISTRY_NO_OID")
	private String registryNoOid;

	@Column(name = "OLD_GREETING_MESSAGE")
	private String oldGreetingMessage;

	@Column(name = "NEW_GREETING_MESSAGE")
	private String newGreetingMessage;

	@NotNull(message = "[INVESTOR_PASSWORD_INFO_LOGS] tablosundaki [OP_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_DATE")
	private Date opDate;

	@NotNull(message = "[INVESTOR_PASSWORD_INFO_LOGS] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;
	
	@Column(name = "MERNIS")
	private BigDecimal mernis;
	
	@Column(name = "EYAT_CHANNEL")
	private String eyatChannel;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRegistryNoOid() {
		return registryNoOid;
	}

	public void setRegistryNoOid(String registryNoOid) {
		this.registryNoOid = registryNoOid;
	}

	public String getOldGreetingMessage() {
		return oldGreetingMessage;
	}

	public void setOldGreetingMessage(String oldGreetingMessage) {
		this.oldGreetingMessage = oldGreetingMessage;
	}

	public String getNewGreetingMessage() {
		return newGreetingMessage;
	}

	public void setNewGreetingMessage(String newGreetingMessage) {
		this.newGreetingMessage = newGreetingMessage;
	}

	public Date getOpDate() {
		return opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public String getOpType() {
		return opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public BigDecimal getMernis() {
		return mernis;
	}

	public void setMernis(BigDecimal mernis) {
		this.mernis = mernis;
	}
	
	public String getEyatChannel() {
		return eyatChannel;
	}

	public void setEyatChannel(String eyatChannel) {
		this.eyatChannel = eyatChannel;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof InvestorPasswordInfoLog))
			return false;

		InvestorPasswordInfoLog castOther = (InvestorPasswordInfoLog) other;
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