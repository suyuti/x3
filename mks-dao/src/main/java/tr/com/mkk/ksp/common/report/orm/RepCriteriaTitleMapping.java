package tr.com.mkk.ksp.common.report.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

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
@Table(name = "REP_CRITERIA_TITLE_MAPPINGS")
@Where(clause = "RECORD_STATUS='A'")
public class RepCriteriaTitleMapping implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MAPPING_NAME")
	private String mappingName;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REP_CRITERIA_TITLE_OID")
	private RepCriteriaTitle repCriteriaTitle;

	/** full constructor */
	public RepCriteriaTitleMapping(String mappingName, String recordStatus,
	        tr.com.mkk.ksp.common.report.orm.RepCriteriaTitle repCriteriaTitle) {
		this.mappingName = mappingName;
		this.recordStatus = recordStatus;
		this.repCriteriaTitle = repCriteriaTitle;
	}

	/** default constructor */
	public RepCriteriaTitleMapping() {
	}

	/** minimal constructor */
	public RepCriteriaTitleMapping(String mappingName) {
		this.mappingName = mappingName;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMappingName() {
		return this.mappingName;
	}

	public void setMappingName(String mappingName) {
		this.mappingName = mappingName;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.common.report.orm.RepCriteriaTitle getRepCriteriaTitle() {
		return this.repCriteriaTitle;
	}

	public void setRepCriteriaTitle(tr.com.mkk.ksp.common.report.orm.RepCriteriaTitle repCriteriaTitle) {
		this.repCriteriaTitle = repCriteriaTitle;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof RepCriteriaTitleMapping))
			return false;
		RepCriteriaTitleMapping castOther = (RepCriteriaTitleMapping) other;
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
