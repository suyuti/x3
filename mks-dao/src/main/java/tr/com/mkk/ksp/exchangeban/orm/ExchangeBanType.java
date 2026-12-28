package tr.com.mkk.ksp.exchangeban.orm;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "EXCHANGE_BAN_TYPES")
@Where(clause = "RECORD_STATUS='A'")
public class ExchangeBanType implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[EXCHANGE_BAN_TYPES] tablosundaki [BAN_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "BAN_TYPE")
	private String banTypeCode;

	/** nullable persistent field */
	@Column(name = "BAN_DESC")
	private String banDesc;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/* nullable persistent field */
	@Column(name = "EXC_BAN_TYP_STAT")
	private String exchangeBanTypeStat;

	/** full constructor */
	public ExchangeBanType(String banTypeCode, String banDesc, String recordStatus, String exchangeBanTypeStat) {
		this.banTypeCode = banTypeCode;
		this.banDesc = banDesc;
		this.recordStatus = recordStatus;
		this.exchangeBanTypeStat = exchangeBanTypeStat;
	}

	/** default constructor */
	public ExchangeBanType() {
	}

	/** minimal constructor */
	public ExchangeBanType(String banTypeCode) {
		this.banTypeCode = banTypeCode;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getBanTypeCode() {
		return this.banTypeCode;
	}

	public void setBanTypeCode(String banTypeCode) {
		this.banTypeCode = banTypeCode;
	}

	public String getBanDesc() {
		return this.banDesc;
	}

	public void setBanDesc(String banDesc) {
		this.banDesc = banDesc;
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
		if (!(other instanceof ExchangeBanType))
			return false;
		ExchangeBanType castOther = (ExchangeBanType) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getExchangeBanTypeStat() {
		return exchangeBanTypeStat;
	}

	public void setExchangeBanTypeStat(String exchangeBanTypeStat) {
		this.exchangeBanTypeStat = exchangeBanTypeStat;
	}

}
