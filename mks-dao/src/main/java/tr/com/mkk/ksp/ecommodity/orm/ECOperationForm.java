package tr.com.mkk.ksp.ecommodity.orm;

import java.io.Serializable;
import java.sql.Blob;
import java.sql.Clob;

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
@Table(name = "EC_OPERATION_FORMS")
@Where(clause = "RECORD_STATUS='A'")
public class ECOperationForm implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[EC_OPERATION_FORMS] tablosundaki [EC_OP_ENTRY_OID] kolonu zorunlu bir alandır.")
	@Column(name = "EC_OP_ENTRY_OID")
	private String ecOpEntryOid;

	@Column(name = "FORM_DATA")
	private Blob formData;

	@Column(name = "FORM_PARAMETERS")
	private Clob formParameters;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public ECOperationForm(String ecOpEntryOid, Blob formData, String recordStatus) {
		this.ecOpEntryOid = ecOpEntryOid;
		this.formData = formData;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public ECOperationForm() {
	}

	/** minimal constructor */
	public ECOperationForm(String ecOpEntryOid, Blob formData) {
		this.ecOpEntryOid = ecOpEntryOid;
		this.formData = formData;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getEcOpEntryOid() {
		return this.ecOpEntryOid;
	}

	public void setEcOpEntryOid(String ecOpEntryOid) {
		this.ecOpEntryOid = ecOpEntryOid;
	}

	public Blob getFormData() {
		return this.formData;
	}

	public void setFormData(Blob formData) {
		this.formData = formData;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public Clob getFormParameters() {
		return formParameters;
	}

	public void setFormParameters(Clob formParameters) {
		this.formParameters = formParameters;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ECOperationForm))
			return false;
		ECOperationForm castOther = (ECOperationForm) other;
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