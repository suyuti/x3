package tr.com.mkk.ksp.accesscontrol.orm;

import java.io.Serializable;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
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
import tr.com.mkk.ksp.common.report.orm.ReportUserAuth;

/**
 * @author Hibernate CodeGenerator
 */
@MksCacheable(cacheName = "MbrUserTypeCache")
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MBR_USER_TYPES")
@Where(clause = "RECORD_STATUS='A'")
public class MbrUserType implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -277891996538637719L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@MksDisplayField(header = "Üye Türü")
	@NotNull(message = "[MBR_USER_TYPES] tablosundaki [USER_MBR_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "USER_MBR_TYPE")
	private String userMbrType;

	/** persistent field */
	@MksDisplayField(header = "Açıklama")
	@NotNull(message = "[MBR_USER_TYPES] tablosundaki [DESCRIPTION] kolonu zorunlu bir alandır.")
	@Column(name = "DESCRIPTION")
	private String description;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@OneToMany(mappedBy = "mbrUserType", fetch = FetchType.LAZY)
	@Where(clause = "RECORD_STATUS='A'")
	@OrderBy("USER_MBR_TYPE")
	private Set<ReportUserAuth> reportUserAuths;

	/** persistent field */
	@OneToMany(mappedBy = "mbrUserType", fetch = FetchType.LAZY)
	@Where(clause = "RECORD_STATUS='A'")
	private Set<MbrUser> mbrUser;

	/** persistent field */
	@OneToMany(mappedBy = "mbrUserType", fetch = FetchType.LAZY)
	@Where(clause = "RECORD_STATUS='A'")
	private Set<MbrUserUpdateEntries> mbrUserUpdate;

	public MbrUserType(String userMbrType, String description, String recordStatus, Set reportUserAuths, Set mbrUser, Set mbrUserUpdate) {
		super();
		this.userMbrType = userMbrType;
		this.description = description;
		this.recordStatus = recordStatus;
		this.reportUserAuths = reportUserAuths;
		this.mbrUser = mbrUser;
		this.mbrUserUpdate = mbrUserUpdate;
	}

	/** default constructor */
	public MbrUserType() {
	}

	/** minimal constructor */
	public MbrUserType(String userMbrType, String description, Set reportUserAuths) {
		this.userMbrType = userMbrType;
		this.description = description;
		this.reportUserAuths = reportUserAuths;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getUserMbrType() {
		return this.userMbrType;
	}

	public void setUserMbrType(String userMbrType) {
		this.userMbrType = userMbrType;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public Set getReportUserAuths() {
		return this.reportUserAuths;
	}

	public void setReportUserAuths(Set reportUserAuths) {
		this.reportUserAuths = reportUserAuths;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MbrUserType))
			return false;
		MbrUserType castOther = (MbrUserType) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public Set getMbrUser() {
		return mbrUser;
	}

	public void setMbrUser(Set mbrUser) {
		this.mbrUser = mbrUser;
	}

	public Set getMbrUserUpdate() {
		return mbrUserUpdate;
	}

	public void setMbrUserUpdate(Set mbrUserUpdate) {
		this.mbrUserUpdate = mbrUserUpdate;
	}

}
