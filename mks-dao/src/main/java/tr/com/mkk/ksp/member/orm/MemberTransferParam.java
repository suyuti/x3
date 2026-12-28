package tr.com.mkk.ksp.member.orm;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MEMBER_TRANSFER_PARAM")
@Where(clause = "RECORD_STATUS='A'")
public class MemberTransferParam implements Serializable {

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
	@NotNull(message = "[MEMBER_TRANSFER_PARAM] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** nullable persistent field */
	@Column(name = "SEC_CLASS_CODE_OID")
	private String secClassCodeOid;

	/** persistent field */
	@NotNull(message = "[MEMBER_TRANSFER_PARAM] tablosundaki [ADD_DEF_CODE_PARAM] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_PARAM")
	private int addDefCodeParam;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public MemberTransferParam(String mbrIdOid, String secClassCodeOid, int addDefCodeParam) {
		super();
		this.mbrIdOid = mbrIdOid;
		this.secClassCodeOid = secClassCodeOid;
		this.addDefCodeParam = addDefCodeParam;
	}

	public MemberTransferParam() {
		super();
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MemberTransferParam))
			return false;
		MemberTransferParam castOther = (MemberTransferParam) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public int getAddDefCodeParam() {
		return addDefCodeParam;
	}

	public void setAddDefCodeParam(int addDefCodeParam) {
		this.addDefCodeParam = addDefCodeParam;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getSecClassCodeOid() {
		return secClassCodeOid;
	}

	public void setSecClassCodeOid(String secClassCodeOid) {
		this.secClassCodeOid = secClassCodeOid;
	}

}
