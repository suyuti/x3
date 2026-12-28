package tr.com.mkk.ksp.dibs.orm;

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
@Table(name = "DIBS_SECTYPE_DIBSTURU_RELS")
@Where(clause = "RECORD_STATUS='A'")
public class DIBSSecTypeDibsTuruRels implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[DIBS_SECTYPE_DIBSTURU_RELS] tablosundaki [SEC_TYPE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SEC_TYPE_OID")
	private String secTypeOid;

	@NotNull(message = "[DIBS_SECTYPE_DIBSTURU_RELS] tablosundaki [DIBS_TYPE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "DIBS_TYPE_OID")
	private String dibsTuruOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public DIBSSecTypeDibsTuruRels(String secTypeOid, String dibsTuruOid, String recordStatus) {
		this.secTypeOid = secTypeOid;
		this.dibsTuruOid = dibsTuruOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public DIBSSecTypeDibsTuruRels() {
	}

	/**
	 * @return Returns the dibsTuruOid.
	 */
	public String getDibsTuruOid() {
		return dibsTuruOid;
	}

	/**
	 * @param dibsTuruOid The dibsTuruOid to set.
	 */
	public void setDibsTuruOid(String dibsTuruOid) {
		this.dibsTuruOid = dibsTuruOid;
	}

	/**
	 * @return Returns the objid.
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @param objid The objid to set.
	 */
	public void setObjid(String objid) {
		this.objid = objid;
	}

	/**
	 * @return Returns the recordStatus.
	 */
	public String getRecordStatus() {
		return recordStatus;
	}

	/**
	 * @param recordStatus The recordStatus to set.
	 */
	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	/**
	 * @return Returns the secTypeOid.
	 */
	public String getSecTypeOid() {
		return secTypeOid;
	}

	/**
	 * @param secTypeOid The secTypeOid to set.
	 */
	public void setSecTypeOid(String secTypeOid) {
		this.secTypeOid = secTypeOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DIBSSecTypeDibsTuruRels))
			return false;
		DIBSSecTypeDibsTuruRels castOther = (DIBSSecTypeDibsTuruRels) other;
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
