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
@Table(name = "COUNTY_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class CountyLog implements Serializable {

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
	@NotNull(message = "[COUNTY_LOGS] tablosundaki [COUNTY_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "COUNTY_CODE")
	private String countyCode;

	/** persistent field */
	@NotNull(message = "[COUNTY_LOGS] tablosundaki [COUNTY_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "COUNTY_DESC")
	private String countyDesc;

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

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CITY_CODE_OID")
	private City city;

	/** full constructor */
	public CountyLog(String countyCode, String countyDesc, String recordStatus, String msgIdOid, String opStat, String recStat,
	        tr.com.mkk.ksp.account.orm.City city) {
		this.countyCode = countyCode;
		this.countyDesc = countyDesc;
		this.recordStatus = recordStatus;
		this.msgIdOid = msgIdOid;
		this.opStat = opStat;
		this.recStat = recStat;
		this.city = city;
	}

	/** default constructor */
	public CountyLog() {
	}

	/** minimal constructor */
	public CountyLog(String countyCode, String countyDesc, tr.com.mkk.ksp.account.orm.City city) {
		this.countyCode = countyCode;
		this.countyDesc = countyDesc;
		this.city = city;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getCountyCode() {
		return this.countyCode;
	}

	public void setCountyCode(String countyCode) {
		this.countyCode = countyCode;
	}

	public String getCountyDesc() {
		return this.countyDesc;
	}

	public void setCountyDesc(String countyDesc) {
		this.countyDesc = countyDesc;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.account.orm.City getCity() {
		return this.city;
	}

	public void setCity(tr.com.mkk.ksp.account.orm.City city) {
		this.city = city;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof CountyLog))
			return false;
		CountyLog castOther = (CountyLog) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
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
}