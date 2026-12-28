package tr.com.mkk.ksp.ecommodity.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "EC_ANALYSIS_RESULTS")
@Where(clause = "RECORD_STATUS='A'")
public class ECAnalysisResult implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[EC_ANALYSIS_RESULTS] tablosundaki [ANALYSIS_RESULT] kolonu zorunlu bir alandır.")
	@Column(name = "ANALYSIS_RESULT")
	private String analysisResult;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ANALYSIS_NAME_OID")
	private ECAnalysisName ecAnalysisName;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "OPERATION_OID")
	private ECOperationEntry ecOperationEntry;

	/** default constructor */
	public ECAnalysisResult() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public ECOperationEntry getEcOperationEntry() {
		return ecOperationEntry;
	}

	public void setEcOperationEntry(ECOperationEntry ecOperationEntry) {
		this.ecOperationEntry = ecOperationEntry;
	}

	public String getAnalysisResult() {
		return this.analysisResult;
	}

	public void setAnalysisResult(String analysisResult) {
		this.analysisResult = analysisResult;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.ecommodity.orm.ECAnalysisName getEcAnalysisName() {
		return this.ecAnalysisName;
	}

	public void setEcAnalysisName(tr.com.mkk.ksp.ecommodity.orm.ECAnalysisName ecAnalysisName) {
		this.ecAnalysisName = ecAnalysisName;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ECAnalysisResult))
			return false;
		ECAnalysisResult castOther = (ECAnalysisResult) other;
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
