package tr.com.mkk.ksp.account.orm;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "COUNTRY_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class CountryLog implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[COUNTRY_LOGS] tablosundaki [COUNTRY_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "COUNTRY_CODE")
	private String countryCode;

	/** persistent field */
	@NotNull(message = "[COUNTRY_LOGS] tablosundaki [COUNTRY_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "COUNTRY_DESC")
	private String countryDesc;

	/** persistent field */
	@Column(name = "PHONE_CODE")
	private String countryPhoneCode;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "REC_STAT")
	private String recStat;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "DISTRICT_INFO_OID")
	private DistrictPostPrices district;

	public tr.com.mkk.ksp.account.orm.DistrictPostPrices getDistrict() {
		return district;
	}

	public void setDistrict(
	        tr.com.mkk.ksp.account.orm.DistrictPostPrices district) {
		this.district = district;
	}

	/** full constructor */
	public CountryLog(String countryCode, String countryDesc, String recordStatus, String msgIdOid, String opStat, String recStat) {
		this.countryCode = countryCode;
		this.countryDesc = countryDesc;
		this.recordStatus = recordStatus;
		this.msgIdOid = msgIdOid;
		this.opStat = opStat;
		this.recStat = recStat;
	}

	/** default constructor */
	public CountryLog() {
	}

	/** minimal constructor */
	public CountryLog(String countryCode, String countryDesc) {
		this.countryCode = countryCode;
		this.countryDesc = countryDesc;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getCountryCode() {
		return this.countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public String getCountryDesc() {
		return this.countryDesc;
	}

	public void setCountryDesc(String countryDesc) {
		this.countryDesc = countryDesc;
	}

	/**
	 * @return Returns the countryPhoneCode.
	 */
	public String getCountryPhoneCode() {
		return countryPhoneCode;
	}

	/**
	 * @param countryPhoneCode The countryPhoneCode to set.
	 */
	public void setCountryPhoneCode(String countryPhoneCode) {
		this.countryPhoneCode = countryPhoneCode;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getRecStat() {
		return recStat;
	}

	public void setRecStat(String recStat) {
		this.recStat = recStat;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof CountryLog))
			return false;
		CountryLog castOther = (CountryLog) other;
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
