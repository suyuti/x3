package tr.com.mkk.ksp.notification.orm;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "ECAS_TRANS_DATE_CTRL")
@Where(clause = "RECORD_STATUS='A'")
public class Ecas2TransactionDateControl implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@NotNull(message = "[ECAS_TRANS_DATE_CTRL] tablosundaki [REGISTRY_NO_OID] kolonu zorunlu bir alandır.")
	@Column(name = "REGISTRY_NO_OID")
	private String regNoOid;

	/** nullable persistent field */
	@NotNull(message = "[ECAS_TRANS_DATE_CTRL] tablosundaki [OP_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_DATE")
	@Convert(converter = DateStringConverter.class)
	private String opDate;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public Ecas2TransactionDateControl(String regNoOid, String opDate, String recordStatus,  String lastChangeDate,
	        String userCreated) {
		this.regNoOid = regNoOid;
		this.opDate = opDate;
		this.recordStatus = recordStatus;

	}

	/** default constructor */
	public Ecas2TransactionDateControl() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRegNoOid() {
		return this.regNoOid;
	}

	public void setRegNoOid(String regNoOid) {
		this.regNoOid = regNoOid;
	}

	public String getOpDate() {
		return this.opDate;
	}

	public void setOpDate(String opDate) {
		this.opDate = opDate;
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
		if (!(other instanceof Ecas2TransactionDateControl))
			return false;
		Ecas2TransactionDateControl castOther = (Ecas2TransactionDateControl) other;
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
