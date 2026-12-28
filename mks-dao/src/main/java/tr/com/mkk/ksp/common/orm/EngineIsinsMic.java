package tr.com.mkk.ksp.common.orm;

import java.io.Serializable;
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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "ENGINE_ISINS_MICS")
@Where(clause = "RECORD_STATUS='A'")
public class EngineIsinsMic implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[ENGINE_ISINS_MICS] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinsMicsObjid;

	@Column(name = "SEC_STAT")
	private String secStat;

	@Column(name = "PACKAGE_SIZE")
	private int packageSize;

	@Column(name = "PRIORITY")
	private Integer priority;

	@Column(name = "PROCESS_DATE")
	private Date processDate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public EngineIsinsMic(String isinsMicsObjid) {
		this.isinsMicsObjid = isinsMicsObjid;
	}

	/** full constructor */
	public EngineIsinsMic(String isinsMicsObjid, String secStat) {
		this.isinsMicsObjid = isinsMicsObjid;
		this.secStat = secStat;
	}

	/** default constructor */
	public EngineIsinsMic() {
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof EngineIsinsMic))
			return false;
		EngineIsinsMic castOther = (EngineIsinsMic) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	/**
	 * @return Returns the isinsMicsObjid.
	 */
	public String getIsinsMicsObjid() {
		return isinsMicsObjid;
	}

	/**
	 * @param isinsMicsObjid The isinsMicsObjid to set.
	 */
	public void setIsinsMicsObjid(String isinsMicsObjid) {
		this.isinsMicsObjid = isinsMicsObjid;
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

	public String getSecStat() {
		return secStat;
	}

	public void setSecStat(String secStat) {
		this.secStat = secStat;
	}

	public int getPackageSize() {
		return packageSize;
	}

	public void setPackageSize(int packageSize) {
		this.packageSize = packageSize;
	}

	public Integer getPriority() {
		return priority;
	}

	public void setPriority(Integer priority) {
		this.priority = priority;
	}

	public Date getProcessDate() {
		return processDate;
	}

	public void setProcessDate(Date processDate) {
		this.processDate = processDate;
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

}
