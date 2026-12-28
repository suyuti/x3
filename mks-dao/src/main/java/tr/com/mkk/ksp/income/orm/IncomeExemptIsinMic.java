package tr.com.mkk.ksp.income.orm;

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
@Table(name = "INCEXP_ISINMICS")
@Where(clause = "RECORD_STATUS='A'")
public class IncomeExemptIsinMic implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[INCEXP_ISINMICS] tablosundaki [INCOME_DEF_OID] kolonu zorunlu bir alandır.")
	@Column(name = "INCOME_DEF_OID")
	private String incomeDefOid;

	@NotNull(message = "[INCEXP_ISINMICS] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "OPEN_CLOSE_FLAG")
	private String openCloseFlag;

	/** full constructor */
	public IncomeExemptIsinMic(String incomeDefOid, String isinMicOid, String recordStatus, String openCloseFlag) {
		this.incomeDefOid = incomeDefOid;
		this.isinMicOid = isinMicOid;
		this.recordStatus = recordStatus;
		this.openCloseFlag = openCloseFlag;
	}

	/** default constructor */
	public IncomeExemptIsinMic() {
	}

	/** minimal constructor */
	public IncomeExemptIsinMic(String incomeDefOid, String isinMicOid, String openCloseFlag) {
		this.incomeDefOid = incomeDefOid;
		this.isinMicOid = isinMicOid;
		this.openCloseFlag = openCloseFlag;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIncomeDefOid() {
		return this.incomeDefOid;
	}

	public void setIncomeDefOid(String incomeDefOid) {
		this.incomeDefOid = incomeDefOid;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public String getOpenCloseFlag() {
		return this.openCloseFlag;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public void setOpenCloseFlag(String openCloseFlag) {
		this.openCloseFlag = openCloseFlag;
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
		if (!(other instanceof IncomeExemptIsinMic))
			return false;
		IncomeExemptIsinMic castOther = (IncomeExemptIsinMic) other;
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
