package tr.com.mkk.ksp.account.orm;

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
@Table(name = "CITY_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class CityLog implements Serializable {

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
	@Column(name = "CITY_CODE")
	private String cityCode;

	/** persistent field */
	@Column(name = "PHONE_CODE")
	private String cityPhoneCode;

	/** persistent field */
	@NotNull(message = "[CITY_LOGS] tablosundaki [CITY_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "CITY_DESC")
	private String cityDesc;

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

	/** full constructor */
	public CityLog(String cityCode, String cityDesc, String cityPhoneCode, String recordStatus, String msgIdOid, String opStat, String recStat) {
		this.cityCode = cityCode;
		this.cityDesc = cityDesc;
		this.recordStatus = recordStatus;
		this.msgIdOid = msgIdOid;
		this.opStat = opStat;
		this.recStat = recStat;
		this.cityPhoneCode = cityPhoneCode;
	}

	/** default constructor */
	public CityLog() {
	}

	/** minimal constructor */
	public CityLog(String cityCode, String cityDesc, String cityPhoneCode) {
		this.cityCode = cityCode;
		this.cityDesc = cityDesc;
		this.cityPhoneCode = cityPhoneCode;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getCityCode() {
		return this.cityCode;
	}

	public void setCityCode(String cityCode) {
		this.cityCode = cityCode;
	}

	public String getCityDesc() {
		return this.cityDesc;
	}

	public void setCityDesc(String cityDesc) {
		this.cityDesc = cityDesc;
	}

	public String getCityPhoneCode() {
		return this.cityPhoneCode;
	}

	public void setCityPhoneCode(String cityPhoneCode) {
		this.cityPhoneCode = cityPhoneCode;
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
		if (!(other instanceof CityLog))
			return false;
		CityLog castOther = (CityLog) other;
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
