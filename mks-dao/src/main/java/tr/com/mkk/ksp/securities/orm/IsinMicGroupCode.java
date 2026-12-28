package tr.com.mkk.ksp.securities.orm;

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
@Table(name = "ISINMIC_GROUP_CODES")
@Where(clause = "RECORD_STATUS='A'")
public class IsinMicGroupCode implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[ISINMIC_GROUP_CODES] tablosundaki [GROUP_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "GROUP_CODE")
	private String isinMicGroupCode;

	@NotNull(message = "[ISINMIC_GROUP_CODES] tablosundaki [GROUP_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "GROUP_DESC")
	private String isinMicGroupDesc;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public IsinMicGroupCode(String isinMicGroupCode, String isinMicGroupDesc, String recordStatus) {
		this.isinMicGroupCode = isinMicGroupCode;
		this.isinMicGroupDesc = isinMicGroupDesc;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public IsinMicGroupCode() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	/**
	 * @return Returns the isinMicGroupCode.
	 */
	public String getIsinMicGroupCode() {
		return isinMicGroupCode;
	}

	/**
	 * @param isinMicGroupCode The isinMicGroupCode to set.
	 */
	public void setIsinMicGroupCode(String isinMicGroupCode) {
		this.isinMicGroupCode = isinMicGroupCode;
	}

	/**
	 * @return Returns the isinMicGroupDesc.
	 */
	public String getIsinMicGroupDesc() {
		return isinMicGroupDesc;
	}

	/**
	 * @param isinMicGroupDesc The isinMicGroupDesc to set.
	 */
	public void setIsinMicGroupDesc(String isinMicGroupDesc) {
		this.isinMicGroupDesc = isinMicGroupDesc;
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

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof IsinMicGroupCode))
			return false;
		IsinMicGroupCode castOther = (IsinMicGroupCode) other;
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
