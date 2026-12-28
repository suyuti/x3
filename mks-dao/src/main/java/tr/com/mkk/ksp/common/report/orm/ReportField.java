package tr.com.mkk.ksp.common.report.orm;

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
@Table(name = "REPORT_FIELDS")
@Where(clause = "RECORD_STATUS='A'")
public class ReportField implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[REPORT_FIELDS] tablosundaki [FIELD_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "FIELD_NAME")
	private String fieldName;

	@NotNull(message = "[REPORT_FIELDS] tablosundaki [FIELD_TITLE] kolonu zorunlu bir alandır.")
	@Column(name = "FIELD_TITLE")
	private String fieldTitle;

	@Column(name = "ZIP_TITLE")
	private String zipTitle;

	@NotNull(message = "[REPORT_FIELDS] tablosundaki [ORDER_INDEX] kolonu zorunlu bir alandır.")
	@Column(name = "ORDER_INDEX")
	private int orderIndex;

	@Column(name = "NUMERIC_FORMATTED")
	private String numericFormatted;

	@Column(name = "PLAIN_FORMATTED")
	private String plainFormatted;

	@Column(name = "SCALE")
	private Integer scale;

	@Column(name = "CLEAN_UP_CONTENT")
	private String cleanUpContent;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REPORT_DEF_OID")
	private ReportDefinition reportDefinition;

	/** full constructor */
	public ReportField(String fieldName, String fieldTitle, String zipTitle, int orderIndex, String numericFormatted, String plainFormatted,
	        Integer scale, String recordStatus, tr.com.mkk.ksp.common.report.orm.ReportDefinition reportDefinition) {
		this.fieldName = fieldName;
		this.fieldTitle = fieldTitle;
		this.zipTitle = zipTitle;
		this.orderIndex = orderIndex;
		this.numericFormatted = numericFormatted;
		this.plainFormatted = plainFormatted;
		this.scale = scale;
		this.recordStatus = recordStatus;
		this.reportDefinition = reportDefinition;
	}

	/** default constructor */
	public ReportField() {
	}

	/** minimal constructor */
	public ReportField(String fieldName, String fieldTitle) {
		this.fieldName = fieldName;
		this.fieldTitle = fieldTitle;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getFieldName() {
		return this.fieldName;
	}

	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}

	public String getFieldTitle() {
		return this.fieldTitle;
	}

	public void setFieldTitle(String fieldTitle) {
		this.fieldTitle = fieldTitle;
	}

	public String getZipTitle() {
		return this.zipTitle;
	}

	public void setZipTitle(String zipTitle) {
		this.zipTitle = zipTitle;
	}

	public int getOrderIndex() {
		return this.orderIndex;
	}

	public void setOrderIndex(int orderIndex) {
		this.orderIndex = orderIndex;
	}

	public String getNumericFormatted() {
		return this.numericFormatted;
	}

	public void setNumericFormatted(String numericFormatted) {
		this.numericFormatted = numericFormatted;
	}

	public String getPlainFormatted() {
		return plainFormatted;
	}

	public void setPlainFormatted(String plainFormatted) {
		this.plainFormatted = plainFormatted;
	}

	public Integer getScale() {
		return this.scale;
	}

	public void setScale(Integer scale) {
		this.scale = scale;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.common.report.orm.ReportDefinition getReportDefinition() {
		return this.reportDefinition;
	}

	public void setReportDefinition(tr.com.mkk.ksp.common.report.orm.ReportDefinition reportDefinition) {
		this.reportDefinition = reportDefinition;
	}

	public String getCleanUpContent() {
		return cleanUpContent != null ? cleanUpContent : "N";
	}

	public void setCleanUpContent(String cleanUpContent) {
		this.cleanUpContent = cleanUpContent;
	}

	public boolean isCleanUpContent() {
		return cleanUpContent != null ? cleanUpContent.equals("Y") : false;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ReportField))
			return false;
		ReportField castOther = (ReportField) other;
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
