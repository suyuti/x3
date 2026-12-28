package tr.com.mkk.ksp.transfer.orm;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "INSTRUCTION_AUTH")
@Where(clause = "RECORD_STATUS='A'")
public class InstructionAuth implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[INSTRUCTION_AUTH] tablosundaki [SDR_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_MBR_ID_OID")
	private String sdrMemberIdOid;

	@NotNull(message = "[INSTRUCTION_AUTH] tablosundaki [RCV_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_MBR_ID_OID")
	private String rcvMemberIdOid;

	@NotNull(message = "[INSTRUCTION_AUTH] tablosundaki [MBR_USERCODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_USERCODE_OID")
	private String mbrUserCodeOid;

	@NotNull(message = "[INSTRUCTION_AUTH] tablosundaki [MSG_TYPE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_TYPE_OID")
	private String msgTypeOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/**
	 * @return Returns the mbrUserCodeOid.
	 */
	public String getMbrUserCodeOid() {
		return mbrUserCodeOid;
	}

	/**
	 * @param mbrUserCodeOid The mbrUserCodeOid to set.
	 */
	public void setMbrUserCodeOid(String mbrUserCodeOid) {
		this.mbrUserCodeOid = mbrUserCodeOid;
	}

	/**
	 * @return Returns the msgTypeOid.
	 */
	public String getMsgTypeOid() {
		return msgTypeOid;
	}

	/**
	 * @param msgTypeOid The msgTypeOid to set.
	 */
	public void setMsgTypeOid(String msgTypeOid) {
		this.msgTypeOid = msgTypeOid;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String string) {
		recordStatus = string;
	}

	/** full constructor */
	public InstructionAuth(String sdrMemberIdOid, String rcvMemberIdOid, String mbrUser) {
		this.sdrMemberIdOid = sdrMemberIdOid;
		this.rcvMemberIdOid = rcvMemberIdOid;
		this.mbrUserCodeOid = mbrUser;
	}

	/** default constructor */
	public InstructionAuth() {
	}

	/** minimal constructor */
	public InstructionAuth(String mbrUser) {
		this.mbrUserCodeOid = mbrUser;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getSdrMemberIdOid() {
		return this.sdrMemberIdOid;
	}

	public void setSdrMemberIdOid(String sdrMemberIdOid) {
		this.sdrMemberIdOid = sdrMemberIdOid;
	}

	public String getRcvMemberIdOid() {
		return this.rcvMemberIdOid;
	}

	public void setRcvMemberIdOid(String rcvMemberIdOid) {
		this.rcvMemberIdOid = rcvMemberIdOid;
	}

	public String getMbrUser() {
		return this.mbrUserCodeOid;
	}

	public void setMbrUser(String mbrUser) {
		this.mbrUserCodeOid = mbrUser;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof InstructionAuth))
			return false;
		InstructionAuth castOther = (InstructionAuth) other;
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
