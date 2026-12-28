package tr.com.mkk.ksp.account.orm;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "TAX_OFFICES")
@Where(clause = "RECORD_STATUS='A'")
public class TaxOffice implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[TAX_OFFICES] tablosundaki [TAX_OFF_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "TAX_OFF_CODE")
	private String taxOfficeCode;

	/** persistent field */
	@NotNull(message = "[TAX_OFFICES] tablosundaki [TAX_OFF_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "TAX_OFF_DESC")
	private String taxOfficeDesc;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "SOURCE")
	private String source;

	/** nullable persistent field */

	/** nullable persistent field */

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
	 * @return Returns the taxOfficeCode.
	 */
	public String getTaxOfficeCode() {
		return taxOfficeCode;
	}

	/**
	 * @param taxOfficeCode The taxOfficeCode to set.
	 */
	public void setTaxOfficeCode(String taxOfficeCode) {
		this.taxOfficeCode = taxOfficeCode;
	}

	/**
	 * @return Returns the taxOfficeDesc.
	 */
	public String getTaxOfficeDesc() {
		return taxOfficeDesc;
	}

	/**
	 * @param taxOfficeDesc The taxOfficeDesc to set.
	 */
	public void setTaxOfficeDesc(String taxOfficeDesc) {
		this.taxOfficeDesc = taxOfficeDesc;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	/** full constructor */
	public TaxOffice(String taxOfficeCode, String taxOfficeDesc, String recordStatus,   
	        String source) {
		this.taxOfficeCode = taxOfficeCode;
		this.taxOfficeDesc = taxOfficeDesc;
		this.recordStatus = recordStatus;

		this.source = source;

	}

	/** default constructor */
	public TaxOffice() {
	}

	/** minimal constructor */
	public TaxOffice(String taxOfficeCode, String taxOfficeDesc) {
		this.taxOfficeCode = taxOfficeCode;
		this.taxOfficeDesc = taxOfficeDesc;

	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof TaxOffice))
			return false;
		TaxOffice castOther = (TaxOffice) other;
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
