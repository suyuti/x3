package tr.com.mkk.ksp.member.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MBR_IP_ADRESSES")
@Where(clause = "RECORD_STATUS='A'")
public class MbrIPAdresses implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** nullable persistent field */
	@Column(name = "IP_NUMBER")
	private String ipNumber;

	/** nullable persistent field */
	@Column(name = "CONNECTION_TYPE")
	private String connectionType;

	/** nullable persistent field */
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "STARTING_DATE")
	@Convert(converter = DateStringConverter.class)
	private String startingDate;

	/** nullable persistent field */
	@Column(name = "IP_REFERENCE")
	private String ipReference;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "UPDATE_MSG_ID_OID")
	private String updateMsgIdOid;

	/** full constructor */
	public MbrIPAdresses(String mbrIdOid, String ipNumber, String connectionType, String opStat, String startingDate, String ipReference, String updateMsgIdOid) {
		this.mbrIdOid = mbrIdOid;
		this.ipNumber = ipNumber;
		this.connectionType = connectionType;
		this.opStat = opStat;
		this.startingDate = startingDate;
		this.ipReference = ipReference;
		this.updateMsgIdOid = updateMsgIdOid;
	}

	/** default constructor */
	public MbrIPAdresses() {
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getIpNumber() {
		return ipNumber;
	}

	public void setIpNumber(String ipNumber) {
		this.ipNumber = ipNumber;
	}

	public String getConnectionType() {
		return connectionType;
	}

	public void setConnectionType(String connectionType) {
		this.connectionType = connectionType;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getStartingDate() {
		return startingDate;
	}

	public void setStartingDate(String startingDate) {
		this.startingDate = startingDate;
	}

	public String getIpReference() {
		return ipReference;
	}

	public void setIpReference(String ipReference) {
		this.ipReference = ipReference;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getUpdateMsgIdOid() {
		return updateMsgIdOid;
	}

	public void setUpdateMsgIdOid(String updateMsgIdOid) {
		this.updateMsgIdOid = updateMsgIdOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MbrIPAdresses))
			return false;
		MbrIPAdresses castOther = (MbrIPAdresses) other;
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
