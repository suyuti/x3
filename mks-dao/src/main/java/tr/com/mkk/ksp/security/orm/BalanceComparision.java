/*
 * Created on 28.Kas.2006
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.security.orm;

import java.math.BigDecimal;
import java.sql.Clob;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

/**
 * @author oatas
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "BALANCES_COMPARISION")
@Where(clause = "RECORD_STATUS='A'")
public class BalanceComparision {

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[BALANCES_COMPARISION] tablosundaki [MODUL_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "MODUL_NAME")
	private String modulName;

	@NotNull(message = "[BALANCES_COMPARISION] tablosundaki [BAL_TARIH] kolonu zorunlu bir alandır.")
	@Column(name = "BAL_TARIH")
	@Convert(converter = DateStringConverter.class)
	private String balDate;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "CSD_ACC_ID_OID")
	private String csdAccIdOid;

	@Column(name = "SUB_ACC_CODE_OID")
	private String subAccCodeOid;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@Column(name = "MODULE_BALANCE")
	private BigDecimal moduleBalance;

	@Column(name = "ACCOUNT_BALANCE")
	private BigDecimal accountBalance;

	@Column(name = "BATCH_START_DATE_TIME")
	private Date batchStartDateTime;

	@Column(name = "BATCH_END_DATE_TIME")
	private Date batchEndDateTime;

	@Column(name = "DESCRIPTION")
	private String description;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "BALANCE_SQL")
	private Clob balanceSql;

	@Column(name = "MODULE_BALANCE_SQL")
	private Clob moduleBalanceSql;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** default constructor */
	public BalanceComparision() {
	}

	/**
	 * Full Constructor
	 **/
	public BalanceComparision(String modulName, String balDate,
	        String mbrIdOid, String csdAccIdOid, String subAccCodeOid,
	        String isinMicOid, String addDefCodeOid, BigDecimal moduleBalance,
	        BigDecimal accountBalance, Date batchStartDateTime,
	        Date batchEndDateTime, String description, Clob balanceSql, Clob moduleBalanceSql) {
		super();
		this.modulName = modulName;
		this.balDate = balDate;
		this.mbrIdOid = mbrIdOid;
		this.csdAccIdOid = csdAccIdOid;
		this.subAccCodeOid = subAccCodeOid;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
		this.moduleBalance = moduleBalance;
		this.accountBalance = accountBalance;
		this.batchStartDateTime = batchStartDateTime;
		this.batchEndDateTime = batchEndDateTime;
		this.description = description;
		this.balanceSql = balanceSql;
		this.moduleBalanceSql = moduleBalanceSql;
	}

	/**
	 * min construction
	 */
	public BalanceComparision(String modulName, String balDate) {
		super();
		this.modulName = modulName;
		this.balDate = balDate;
	}

	/**
	 * @return Returns the accountBalance.
	 */
	public BigDecimal getAccountBalance() {
		return accountBalance;
	}

	/**
	 * @param accountBalance The accountBalance to set.
	 */
	public void setAccountBalance(BigDecimal accountBalance) {
		this.accountBalance = accountBalance;
	}

	/**
	 * @return Returns the addDefCodeOid.
	 */
	public String getAddDefCodeOid() {
		return addDefCodeOid;
	}

	/**
	 * @param addDefCodeOid The addDefCodeOid to set.
	 */
	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	/**
	 * @return Returns the balDate.
	 */
	public String getBalDate() {
		return balDate;
	}

	/**
	 * @param balDate The balDate to set.
	 */
	public void setBalDate(String balDate) {
		this.balDate = balDate;
	}

	/**
	 * @return Returns the batchEndDateTime.
	 */
	public Date getBatchEndDateTime() {
		return batchEndDateTime;
	}

	/**
	 * @param batchEndDateTime The batchEndDateTime to set.
	 */
	public void setBatchEndDateTime(Date batchEndDateTime) {
		this.batchEndDateTime = batchEndDateTime;
	}

	/**
	 * @return Returns the batchStartDateTime.
	 */
	public Date getBatchStartDateTime() {
		return batchStartDateTime;
	}

	/**
	 * @param batchStartDateTime The batchStartDateTime to set.
	 */
	public void setBatchStartDateTime(Date batchStartDateTime) {
		this.batchStartDateTime = batchStartDateTime;
	}

	/**
	 * @return Returns the csdAccIdOid.
	 */
	public String getCsdAccIdOid() {
		return csdAccIdOid;
	}

	/**
	 * @param csdAccIdOid The csdAccIdOid to set.
	 */
	public void setCsdAccIdOid(String csdAccIdOid) {
		this.csdAccIdOid = csdAccIdOid;
	}

	/**
	 * @return Returns the description.
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param description The description to set.
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	/**
	 * @return Returns the isinMicOid.
	 */
	public String getIsinMicOid() {
		return isinMicOid;
	}

	/**
	 * @param isinMicOid The isinMicOid to set.
	 */
	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	/**
	 * @return Returns the msgIdOid.
	 */
	public String getMsgIdOid() {
		return msgIdOid;
	}

	/**
	 * @param msgIdOid The msgIdOid to set.
	 */
	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	/**
	 * @return Returns the mbrIdOid.
	 */
	public String getMbrIdOid() {
		return mbrIdOid;
	}

	/**
	 * @param mbrIdOid The mbrIdOid to set.
	 */
	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	/**
	 * @return Returns the moduleBalance.
	 */
	public BigDecimal getModuleBalance() {
		return moduleBalance;
	}

	/**
	 * @param moduleBalance The moduleBalance to set.
	 */
	public void setModuleBalance(BigDecimal moduleBalance) {
		this.moduleBalance = moduleBalance;
	}

	/**
	 * @return Returns the modulName.
	 */
	public String getModulName() {
		return modulName;
	}

	/**
	 * @param modulName The modulName to set.
	 */
	public void setModulName(String modulName) {
		this.modulName = modulName;
	}

	public Clob getBalanceSql() {
		return balanceSql;
	}

	public void setBalanceSql(Clob balanceSql) {
		this.balanceSql = balanceSql;
	}

	public Clob getModuleBalanceSql() {
		return moduleBalanceSql;
	}

	public void setModuleBalanceSql(Clob moduleBalanceSql) {
		this.moduleBalanceSql = moduleBalanceSql;
	}

	/**
	 * @return Returns the objid.
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @param objid The objid to set.
	 */
	public void setObjid(String objid) {
		this.objid = objid;
	}

	/**
	 * @return Returns the recordStatus.
	 */
	public String getRecordStatus() {
		return recordStatus;
	}

	/**
	 * @param recordStatus The recordStatus to set.
	 */
	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	/**
	 * @return Returns the subAccCodeOid.
	 */
	public String getSubAccCodeOid() {
		return subAccCodeOid;
	}

	/**
	 * @param subAccCodeOid The subAccCodeOid to set.
	 */
	public void setSubAccCodeOid(String subAccCodeOid) {
		this.subAccCodeOid = subAccCodeOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof BalanceComparision))
			return false;
		BalanceComparision castOther = (BalanceComparision) other;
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
