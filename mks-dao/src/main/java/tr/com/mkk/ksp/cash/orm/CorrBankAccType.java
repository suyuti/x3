package tr.com.mkk.ksp.cash.orm;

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
@Table(name = "CORRBANK_ACC_TYPES")
@Where(clause = "RECORD_STATUS='A'")
public class CorrBankAccType implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[CORRBANK_ACC_TYPES] tablosundaki [CORRBANK_ACC_TYPE_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "CORRBANK_ACC_TYPE_CODE")
	private String corrBankAccTypeCode;

	@NotNull(message = "[CORRBANK_ACC_TYPES] tablosundaki [CORRBANK_ACC_TYPE_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "CORRBANK_ACC_TYPE_DESC")
	private String corrBankAccTypeDesc;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public CorrBankAccType(String corrBankAccTypeCode, String corrBankAccTypeDesc, String recordStatus, String userCreated) {
		this.corrBankAccTypeCode = corrBankAccTypeCode;
		this.corrBankAccTypeDesc = corrBankAccTypeDesc;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public CorrBankAccType() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getCorrBankAccTypeCode() {
		return this.corrBankAccTypeCode;
	}

	public void setCorrBankAccTypeCode(String corrBankAccTypeCode) {
		this.corrBankAccTypeCode = corrBankAccTypeCode;
	}

	public String getCorrBankAccTypeDesc() {
		return this.corrBankAccTypeDesc;
	}

	public void setCorrBankAccTypeDesc(String corrBankAccTypeDesc) {
		this.corrBankAccTypeDesc = corrBankAccTypeDesc;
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
		if (!(other instanceof CorrBankAccType))
			return false;
		CorrBankAccType castOther = (CorrBankAccType) other;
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
