package tr.com.mkk.ksp.mevitas.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MEMBER_FOLDERS")
@Where(clause = "RECORD_STATUS='A'")
public class MemberFolder implements Serializable {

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
	@NotNull(message = "[MEMBER_FOLDERS] tablosundaki [FOLDER_ID] kolonu zorunlu bir alandır.")
	@Column(name = "FOLDER_ID")
	private BigDecimal folderId;

	/** persistent field */
	@NotNull(message = "[MEMBER_FOLDERS] tablosundaki [FOLDER_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "FOLDER_NAME")
	private String folderName;

	/** nullable persistent field */
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** persistent field */
	@NotNull(message = "[MEMBER_FOLDERS] tablosundaki [MBR_CLASS_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_CLASS_OID")
	private String mbrClassOid;

	/** persistent field */
	@Column(name = "MBR_TYPE_OID")
	private String mbrTypeOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public MemberFolder(BigDecimal folderId, String folderName, String mbrIdOid, String mbrClassOid, String mbrTypeOid, String recordStatus) {
		this.folderId = folderId;
		this.folderName = folderName;
		this.mbrIdOid = mbrIdOid;
		this.mbrClassOid = mbrClassOid;
		this.mbrTypeOid = mbrTypeOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public MemberFolder() {
	}

	/** minimal constructor */
	public MemberFolder(BigDecimal folderId, String folderName, String mbrClassOid) {
		this.folderId = folderId;
		this.folderName = folderName;
		this.mbrClassOid = mbrClassOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getFolderId() {
		return this.folderId;
	}

	public void setFolderId(BigDecimal folderId) {
		this.folderId = folderId;
	}

	public String getFolderName() {
		return this.folderName;
	}

	public void setFolderName(String folderName) {
		this.folderName = folderName;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getMbrClassOid() {
		return this.mbrClassOid;
	}

	public void setMbrClassOid(String mbrClassOid) {
		this.mbrClassOid = mbrClassOid;
	}

	public String getMbrTypeOid() {
		return this.mbrTypeOid;
	}

	public void setMbrTypeOid(String mbrTypeOid) {
		this.mbrTypeOid = mbrTypeOid;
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
		if (!(other instanceof MemberFolder))
			return false;
		MemberFolder castOther = (MemberFolder) other;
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
