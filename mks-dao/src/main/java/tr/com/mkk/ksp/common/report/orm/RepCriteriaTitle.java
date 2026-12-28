package tr.com.mkk.ksp.common.report.orm;

import java.io.Serializable;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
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

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "REP_CRITERIA_TITLES")
@Where(clause = "RECORD_STATUS='A'")
@MksCacheable(cacheName = "ReportCriteriaTitleCache")
public class RepCriteriaTitle implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[REP_CRITERIA_TITLES] tablosundaki [CRITERIA_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "CRITERIA_NAME")
	@MksDisplayField(header = "Kriter Adı")
	private String criteriaName;

	@Column(name = "CRITERIA_DESC")
	@MksDisplayField(header = "Kriter Açıklaması")
	private String criteriaDesc;

	@Column(name = "IGNORE")
	private String ignore;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@OneToMany(mappedBy = "repCriteriaTitle", fetch = FetchType.EAGER)
	@Fetch(FetchMode.JOIN)
	@Where(clause = "RECORD_STATUS='A'")
	private Set<RepCriteriaTitleMapping> repCriteriaTitleMapping;

	/** default constructor */
	public RepCriteriaTitle() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getCriteriaName() {
		return this.criteriaName;
	}

	public void setCriteriaName(String criteriaName) {
		this.criteriaName = criteriaName;
	}

	public String getCriteriaDesc() {
		return this.criteriaDesc;
	}

	public void setCriteriaDesc(String criteriaDesc) {
		this.criteriaDesc = criteriaDesc;
	}

	public String getIgnore() {
		return this.ignore;
	}

	public void setIgnore(String ignore) {
		this.ignore = ignore;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public Set<RepCriteriaTitleMapping> getRepCriteriaTitleMapping() {
		return this.repCriteriaTitleMapping;
	}

	public void setRepCriteriaTitleMapping(Set<RepCriteriaTitleMapping> repCriteriaTitleMapping) {
		this.repCriteriaTitleMapping = repCriteriaTitleMapping;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof RepCriteriaTitle))
			return false;
		RepCriteriaTitle castOther = (RepCriteriaTitle) other;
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
