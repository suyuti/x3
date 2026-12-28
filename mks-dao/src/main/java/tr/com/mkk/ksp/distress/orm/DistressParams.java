package tr.com.mkk.ksp.distress.orm;

import java.io.Serializable;

import javax.persistence.Column;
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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "DISTRESS_PARAMS")
@Where(clause = "RECORD_STATUS='A'")
public class DistressParams implements Serializable {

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
	@Column(name = "DIST_EV_MARJ")
	private String distressEvaulationMarj;

	/** nullable persistent field */
	@Column(name = "DIST_EV_DAY")
	private Integer distressEvaulationDay;

	/** nullable persistent field */
	@Column(name = "SEC_PRICE_TYPE")
	private String secPriceType;

	/** nullable persistent field */
	@Column(name = "DISTRESS_DROP_DAY")
	private Integer distressDropDay;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public DistressParams(String distressEvaulationMarj, Integer distressEvaulationDay, String secPriceType, Integer distressDropDay,
	        String recordStatus) {
		this.distressEvaulationMarj = distressEvaulationMarj;
		this.distressEvaulationDay = distressEvaulationDay;
		this.secPriceType = secPriceType;
		this.distressDropDay = distressDropDay;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public DistressParams() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getDistressEvaulationMarj() {
		return this.distressEvaulationMarj;
	}

	public void setDistressEvaulationMarj(String distressEvaulationMarj) {
		this.distressEvaulationMarj = distressEvaulationMarj;
	}

	public Integer getDistressEvaulationDay() {
		return this.distressEvaulationDay;
	}

	public void setDistressEvaulationDay(Integer distressEvaulationDay) {
		this.distressEvaulationDay = distressEvaulationDay;
	}

	public String getSecPriceType() {
		return this.secPriceType;
	}

	public void setSecPriceType(String secPriceType) {
		this.secPriceType = secPriceType;
	}

	public Integer getDistressDropDay() {
		return this.distressDropDay;
	}

	public void setDistressDropDay(Integer distressDropDay) {
		this.distressDropDay = distressDropDay;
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
		if (!(other instanceof DistressParams))
			return false;
		DistressParams castOther = (DistressParams) other;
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
