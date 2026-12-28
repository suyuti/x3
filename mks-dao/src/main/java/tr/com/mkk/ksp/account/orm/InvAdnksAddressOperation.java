package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Clob;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "INV_ADNKS_ADDRESS_OPERATIONS")
@Where(clause = "RECORD_STATUS='A'")
public class InvAdnksAddressOperation implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@Column(name = "REGISTRY_NO_OID")
	private String registryNoOid;

	/** nullable persistent field */
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "OP_DATE")
	private Date opDate;

	/** nullable persistent field */
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@Column(name = "PRIORITY")
	private BigDecimal priority;

	/** nullable persistent field */
	@Column(name = "OLD_CITY_OID")
	private String oldCityOid;

	/** nullable persistent field */
	@Column(name = "OLD_COUNTY_OID")
	private String oldCountyOid;

	/** nullable persistent field */
	@Column(name = "OLD_COUNTRY_OID")
	private String oldCountryOid;

	/** nullable persistent field */
	@Column(name = "ERROR_CODE_OID")
	private String errorCodeOid;

	/** nullable persistent field */
	@Column(name = "ERROR_DETAIL")
	private Clob errorDetail;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRegistryNoOid() {
		return registryNoOid;
	}

	public void setRegistryNoOid(String registryNoOid) {
		this.registryNoOid = registryNoOid;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public Date getOpDate() {
		return opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public BigDecimal getPriority() {
		return priority;
	}

	public void setPriority(BigDecimal priority) {
		this.priority = priority;
	}

	public String getOldCityOid() {
		return oldCityOid;
	}

	public void setOldCityOid(String oldCityOid) {
		this.oldCityOid = oldCityOid;
	}

	public String getOldCountyOid() {
		return oldCountyOid;
	}

	public void setOldCountyOid(String oldCountyOid) {
		this.oldCountyOid = oldCountyOid;
	}

	public String getOldCountryOid() {
		return oldCountryOid;
	}

	public void setOldCountryOid(String oldCountryOid) {
		this.oldCountryOid = oldCountryOid;
	}

	public String getErrorCodeOid() {
		return errorCodeOid;
	}

	public void setErrorCodeOid(String errorCodeOid) {
		this.errorCodeOid = errorCodeOid;
	}

	public Clob getErrorDetail() {
		return errorDetail;
	}

	public String getErrorDetailStr() {
		try {
			return HibernateUtil.clobToString(errorDetail);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN," getErrorDetailStr >> Method failed but ignored: "+e.getMessage());
		}

		return "";
	}

	public void setErrorDetail(Clob errorDetail) {
		this.errorDetail = errorDetail;
	}

	public void setErrorDetailStr(String errorDetailStr) {
		try {
			this.errorDetail = HibernateUtil.stringToClob(errorDetailStr);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN," setErrorDetailStr >> Method failed but ignored: "+e.getMessage());
		}
	}
}