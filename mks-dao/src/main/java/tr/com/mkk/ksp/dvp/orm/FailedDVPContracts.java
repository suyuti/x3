package tr.com.mkk.ksp.dvp.orm;

import java.io.Serializable;
import java.sql.Clob;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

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
@Table(name = "FAILED_DVP_CONTRACTS")
@Where(clause = "RECORD_STATUS='A'")
public class FailedDVPContracts implements Serializable {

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
	@Column(name = "DVP_CONTRACT_SP")
	private Clob dvpContractSp;

	/** nullable persistent field */
	@Column(name = "START_DATE")
	@Convert(converter = DateStringConverter.class)
	private String startDate;

	/** nullable persistent field */
	@Column(name = "END_DATE")
	@Convert(converter = DateStringConverter.class)
	private String endDate;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public FailedDVPContracts(Clob dvpContractSp, String startDate, String endDate, String recordStatus) {
		this.dvpContractSp = dvpContractSp;
		this.startDate = startDate;
		this.endDate = endDate;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public FailedDVPContracts() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public Clob getDvpContractSp() {
		return this.dvpContractSp;
	}

	public void setDvpContractSp(Clob dvpContractSp) {
		this.dvpContractSp = dvpContractSp;
	}

	public String getStartDate() {
		return this.startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return this.endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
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
		if (!(other instanceof FailedDVPContracts))
			return false;
		FailedDVPContracts castOther = (FailedDVPContracts) other;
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
