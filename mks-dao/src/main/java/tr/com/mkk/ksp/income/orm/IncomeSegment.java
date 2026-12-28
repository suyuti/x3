package tr.com.mkk.ksp.income.orm;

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
@Table(name = "INCOME_SEGMENTS")
@Where(clause = "RECORD_STATUS='A'")
public class IncomeSegment implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[INCOME_SEGMENTS] tablosundaki [SEGMENT_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "SEGMENT_CODE")
	private String segmentCode;

	@Column(name = "SEGMENT_DESC")
	private String segmentDesc;

	@Column(name = "CURR_CODE_OID")
	private String currCodeOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public IncomeSegment(String segmentCode, String segmentDesc, String currCodeOid, String recordStatus) {
		this.segmentCode = segmentCode;
		this.segmentDesc = segmentDesc;
		this.currCodeOid = currCodeOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public IncomeSegment() {
	}

	/** minimal constructor */
	public IncomeSegment(String segmentCode, String currCodeOid) {
		this.segmentCode = segmentCode;
		this.currCodeOid = currCodeOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getSegmentCode() {
		return this.segmentCode;
	}

	public void setSegmentCode(String segmentCode) {
		this.segmentCode = segmentCode;
	}

	public String getSegmentDesc() {
		return this.segmentDesc;
	}

	public void setSegmentDesc(String segmentDesc) {
		this.segmentDesc = segmentDesc;
	}

	public String getCurrCodeOid() {
		return this.currCodeOid;
	}

	public void setCurrCodeOid(String currCodeOid) {
		this.currCodeOid = currCodeOid;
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
		if (!(other instanceof IncomeSegment))
			return false;
		IncomeSegment castOther = (IncomeSegment) other;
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
