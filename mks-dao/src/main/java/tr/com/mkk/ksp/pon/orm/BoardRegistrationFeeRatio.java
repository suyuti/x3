package tr.com.mkk.ksp.pon.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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
@Table(name = "BOARD_REGISTRATION_FEE_RATIOS")
@Where(clause = "RECORD_STATUS='A'")
public class BoardRegistrationFeeRatio implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[BOARD_REGISTRATION_FEE_RATIOS] tablosundaki [SEC_TYPE_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "SEC_TYPE_CODE")
	private String secTypeCode;

	@Column(name = "DAY_COUNT1")
	private String dayCount1;

	@Column(name = "DAY_COUNT2")
	private String dayCount2;

	@Column(name = "RATIO")
	private BigDecimal ratio;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public BoardRegistrationFeeRatio(String secTypeCode, String dayCount1, String dayCount2, BigDecimal ratio, String recordStatus) {
		this.secTypeCode = secTypeCode;
		this.dayCount1 = dayCount1;
		this.dayCount2 = dayCount2;
		this.ratio = ratio;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public BoardRegistrationFeeRatio() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getSecTypeCode() {
		return this.secTypeCode;
	}

	public void setSecTypeCode(String secTypeCode) {
		this.secTypeCode = secTypeCode;
	}

	public String getDayCount1() {
		return this.dayCount1;
	}

	public void setDayCount1(String dayCount1) {
		this.dayCount1 = dayCount1;
	}

	public String getDayCount2() {
		return this.dayCount2;
	}

	public void setDayCount2(String dayCount2) {
		this.dayCount2 = dayCount2;
	}

	public BigDecimal getRatio() {
		return this.ratio;
	}

	public void setRatio(BigDecimal ratio) {
		this.ratio = ratio;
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
		if (!(other instanceof BoardRegistrationFeeRatio))
			return false;
		BoardRegistrationFeeRatio castOther = (BoardRegistrationFeeRatio) other;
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
