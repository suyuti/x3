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
@Table(name = "INVESTOR_INVISIBLE")
@Where(clause = "RECORD_STATUS='A'")
public class InvestorInVisible implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[INVESTOR_INVISIBLE] tablosundaki [CSD_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "CSD_ACC_ID_OID")
	private String accOid;

	/** persistent field */
	@Column(name = "ISIN_OID")
	private String isinOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */

	/** nullable persistent field */

	/** full constructor */
	public InvestorInVisible(String accOid, String isinOid, String recordStatus,   String userCreated) {
		this.accOid = accOid;
		this.isinOid = isinOid;
		this.recordStatus = recordStatus;

	}

	/** default constructor */
	public InvestorInVisible() {
	}

	/** minimal constructor */
	public InvestorInVisible(String accOid, String isinOid) {
		this.accOid = accOid;
		this.isinOid = isinOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getAccOid() {
		return this.accOid;
	}

	public void setAccOid(String accOid) {
		this.accOid = accOid;
	}

	public String getIsinOid() {
		return this.isinOid;
	}

	public void setIsinOid(String isinOid) {
		this.isinOid = isinOid;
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
		if (!(other instanceof InvestorInVisible))
			return false;
		InvestorInVisible castOther = (InvestorInVisible) other;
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
