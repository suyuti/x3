package tr.com.mkk.ksp.mevitas.orm;

import java.io.Serializable;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "FOLDER_USER_AUTH_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class FolderUserAuthEntry implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[FOLDER_USER_AUTH_ENTRIES] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** persistent field */
	@NotNull(message = "[FOLDER_USER_AUTH_ENTRIES] tablosundaki [USER_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "USER_ID_OID")
	private String userIdOid;

	/** persistent field */
	@NotNull(message = "[FOLDER_USER_AUTH_ENTRIES] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	/** persistent field */
	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	/** persistent field */
	@Column(name = "APP_MSG_ID_OID")
	private String appMsgIdOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "FOLDER_ID_OID")
	private MemberFolder memberFolder;

	/** full constructor */
	public FolderUserAuthEntry(String mbrIdOid, String userIdOid, String opType, String opStat, String entryMsgIdOid, String appMsgIdOid,
	        String apFlag, String recordStatus, tr.com.mkk.ksp.mevitas.orm.MemberFolder memberFolder) {
		this.mbrIdOid = mbrIdOid;
		this.userIdOid = userIdOid;
		this.opStat = opStat;
		this.entryMsgIdOid = entryMsgIdOid;
		this.appMsgIdOid = appMsgIdOid;
		this.recordStatus = recordStatus;
		this.memberFolder = memberFolder;
	}

	/** default constructor */
	public FolderUserAuthEntry() {
	}

	/** minimal constructor */
	public FolderUserAuthEntry(String mbrIdOid, String userIdOid, String opStat, String opType, String msgIdOid,
	        tr.com.mkk.ksp.mevitas.orm.MemberFolder memberFolder) {
		this.mbrIdOid = mbrIdOid;
		this.userIdOid = userIdOid;
		this.opStat = opStat;
		this.memberFolder = memberFolder;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getUserIdOid() {
		return this.userIdOid;
	}

	public void setUserIdOid(String userIdOid) {
		this.userIdOid = userIdOid;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getEntryMsgIdOid() {
		return this.entryMsgIdOid;
	}

	public void setEntryMsgIdOid(String msgIdOid) {
		this.entryMsgIdOid = msgIdOid;
	}

	public String getAppMsgIdOid() {
		return this.appMsgIdOid;
	}

	public void setAppMsgIdOid(String msgIdOid) {
		this.appMsgIdOid = msgIdOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.mevitas.orm.MemberFolder getMemberFolder() {
		return this.memberFolder;
	}

	public void setMemberFolder(tr.com.mkk.ksp.mevitas.orm.MemberFolder memberFolder) {
		this.memberFolder = memberFolder;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof FolderUserAuthEntry))
			return false;
		FolderUserAuthEntry castOther = (FolderUserAuthEntry) other;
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
