package tr.com.mkk.ksp.ecommodity.orm;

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
@Table(name = "EC_ANALYSIS_NAMES")
@Where(clause = "RECORD_STATUS='A'")
public class ECAnalysisName implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[EC_ANALYSIS_NAMES] tablosundaki [ANALYSIS_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "ANALYSIS_NAME")
	private String analysisName;

	@NotNull(message = "[EC_ANALYSIS_NAMES] tablosundaki [COMM_TYPE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "COMM_TYPE_OID")
	private String commTypeOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public ECAnalysisName(String analysisName, String commTypeOid, String recordStatus) {
		this.analysisName = analysisName;
		this.commTypeOid = commTypeOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public ECAnalysisName() {
	}

	/** minimal constructor */
	public ECAnalysisName(String analysisName, String commTypeOid) {
		this.analysisName = analysisName;
		this.commTypeOid = commTypeOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getAnalysisName() {
		return this.analysisName;
	}

	public void setAnalysisName(String analysisName) {
		this.analysisName = analysisName;
	}

	public String getCommTypeOid() {
		return this.commTypeOid;
	}

	public void setCommTypeOid(String commTypeOid) {
		this.commTypeOid = commTypeOid;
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
		if (!(other instanceof ECAnalysisName))
			return false;
		ECAnalysisName castOther = (ECAnalysisName) other;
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
