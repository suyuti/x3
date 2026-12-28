package tr.com.mkk.ksp.member.orm;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MBR_BIC_CODE_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class MbrBicCodeEntry implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6636415384346035680L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "MBR_BIC_CODE_OID")
	private String mbrBicCodeOid;

	/** nullable persistent field */
	@Column(name = "MBR_ENTRY_OID")
	private String mbrEntryOid;

	/** nullable persistent field */
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** nullable persistent field */
	@Column(name = "BIC_CODE")
	private String bicCode;

	/** nullable persistent field */
	@Column(name = "CB_FLAG")
	private String cbFlag;

	/** nullable persistent field */
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@Column(name = "APPCANC_MSG_ID_OID")
	private String appCancMsgIdOid;

	/** nullable persistent field */
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public MbrBicCodeEntry(String mbrBicCodeOid, String mbrEntryOid, String mbrIdOid, String bicCode, String cbFlag, String msgIdOid,
	        String appCancMsgIdOid, String opStat, String recordStatus) {
		this.mbrBicCodeOid = mbrBicCodeOid;
		this.mbrEntryOid = mbrEntryOid;
		this.mbrIdOid = mbrIdOid;
		this.bicCode = bicCode;
		this.cbFlag = cbFlag;
		this.msgIdOid = msgIdOid;
		this.appCancMsgIdOid = appCancMsgIdOid;
		this.opStat = opStat;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public MbrBicCodeEntry() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrBicCodeOid() {
		return this.mbrBicCodeOid;
	}

	public void setMbrBicCodeOid(String mbrBicCodeOid) {
		this.mbrBicCodeOid = mbrBicCodeOid;
	}

	public String getMbrEntryOid() {
		return this.mbrEntryOid;
	}

	public void setMbrEntryOid(String mbrEntryOid) {
		this.mbrEntryOid = mbrEntryOid;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getBicCode() {
		return this.bicCode;
	}

	public void setBicCode(String bicCode) {
		this.bicCode = bicCode;
	}

	public String getCbFlag() {
		return this.cbFlag;
	}

	public void setCbFlag(String cbFlag) {
		this.cbFlag = cbFlag;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getAppCancMsgIdOid() {
		return this.appCancMsgIdOid;
	}

	public void setAppCancMsgIdOid(String appCancMsgIdOid) {
		this.appCancMsgIdOid = appCancMsgIdOid;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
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
		if (!(other instanceof MbrBicCodeEntry))
			return false;
		MbrBicCodeEntry castOther = (MbrBicCodeEntry) other;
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
