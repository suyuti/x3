package tr.com.mkk.ksp.instruction.orm;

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

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;
import tr.com.mkk.dao.cache.annotation.MksIndexedField;
import tr.com.mkk.dao.cache.enums.CacheType;

/**
 * @author Hibernate CodeGenerator
 */
@MksCacheable(cacheName = "InstructionCodeCache", cacheType = CacheType.MAP)
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "INST_CODES")
@Where(clause = "RECORD_STATUS='A'")
public class InstructionCode implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5000166785416428117L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@MksIndexedField
	@MksDisplayField(header = "Talimat Kodu")
	@NotNull(message = "[INST_CODES] tablosundaki [INST_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "INST_CODE")
	private String instCode;

	/** nullable persistent field */
	@MksDisplayField(header = "Talimat Açıklaması")
	@NotNull(message = "[INST_CODES] tablosundaki [INST_CODE_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "INST_CODE_DESC")
	private String instCodeDesc;

	@Column(name = "WAIT_COEFFICIENT")
	private String waitCoefficient;

	@Column(name = "WAIT_ALGORITHM")
	private String waitAlgorithm;

	@Column(name = "MEAN_WAIT_TIME")
	private String meanWaitTime;

	@Column(name = "ANALYSABLE")
	private String analysable;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public InstructionCode(String instCode, String instCodeDesc, String recordStatus) {
		this.instCode = instCode;
		this.instCodeDesc = instCodeDesc;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public InstructionCode() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getInstCode() {
		return this.instCode;
	}

	public void setInstCode(String instCode) {
		this.instCode = instCode;
	}

	public String getInstCodeDesc() {
		return this.instCodeDesc;
	}

	public void setInstCodeDesc(String instCodeDesc) {
		this.instCodeDesc = instCodeDesc;
	}

	public String getWaitCoefficient() {
		return waitCoefficient;
	}

	public void setWaitCoefficient(String waitCoefficient) {
		this.waitCoefficient = waitCoefficient;
	}

	public String getWaitAlgorithm() {
		return waitAlgorithm;
	}

	public void setWaitAlgorithm(String waitAlgorithm) {
		this.waitAlgorithm = waitAlgorithm;
	}

	public String getMeanWaitTime() {
		return meanWaitTime;
	}

	public void setMeanWaitTime(String meanWaitTime) {
		this.meanWaitTime = meanWaitTime;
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
		if (!(other instanceof InstructionCode))
			return false;
		InstructionCode castOther = (InstructionCode) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getAnalysable() {
		return analysable;
	}

	public void setAnalysable(String analysable) {
		this.analysable = analysable;
	}
}