package tr.com.mkk.ksp.instruction.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MBR_ISIN_BALANCES")
@Where(clause = "RECORD_STATUS='A'")
public class MbrIsinBalance implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@NotNull(message = "[MBR_ISIN_BALANCES] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	/** nullable persistent field */
	@NotNull(message = "[MBR_ISIN_BALANCES] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	/** nullable persistent field */
	@NotNull(message = "[MBR_ISIN_BALANCES] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** nullable persistent field */
	@Column(name = "BALANCE")
	private BigDecimal balance;

	/** persistent field */
	@NotNull(message = "[MBR_ISIN_BALANCES] tablosundaki [BALANCE_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "BALANCE_DATE")
	@Convert(converter = DateStringConverter.class)
	private String balanceDate;

	/** nullable persistent field */
	@NotNull(message = "[MBR_ISIN_BALANCES] tablosundaki [BALANCE_TIME] kolonu zorunlu bir alandır.")
	@Column(name = "BALANCE_TIME")
	private String balanceTime;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "MBR_ACC_NO")
	private String mbrAccNo;

	@NotNull(message = "[MBR_ISIN_BALANCES] tablosundaki [MBR_ID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID")
	private String mbrId;

	@Column(name = "ACC_CLASS")
	private String accClass;

	@Column(name = "EXCH_CODE")
	private String exchCode;

	@Column(name = "GROUP_CODE")
	private String groupCode;

	/** default constructor */
	public MbrIsinBalance() {
	}

	/**
	 * full constructor
	 */
	public MbrIsinBalance(String isinMicOid, String addDefCodeOid,
	        String mbrIdOid, BigDecimal balance) {
		super();
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
		this.mbrIdOid = mbrIdOid;
		this.balance = balance;
	}

	public String getAddDefCodeOid() {
		return addDefCodeOid;
	}

	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	public BigDecimal getBalance() {
		return balance;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	public String getIsinMicOid() {
		return isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getRecordStatus() {
		return recordStatus;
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
		if (!(other instanceof MbrIsinBalance))
			return false;
		MbrIsinBalance castOther = (MbrIsinBalance) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	/**
	 * @return Returns the balanceDate.
	 */
	public String getBalanceDate() {
		return balanceDate;
	}

	/**
	 * @param balanceDate The balanceDate to set.
	 */
	public void setBalanceDate(String balanceDate) {
		this.balanceDate = balanceDate;
	}

	/**
	 * @return Returns the balanceTime.
	 */
	public String getBalanceTime() {
		return balanceTime;
	}

	/**
	 * @param balanceTime The balanceTime to set.
	 */
	public void setBalanceTime(String balanceTime) {
		this.balanceTime = balanceTime;
	}

	/**
	 * @return Returns the accClass.
	 */
	public String getAccClass() {
		return accClass;
	}

	/**
	 * @param accClass The accClass to set.
	 */
	public void setAccClass(String accClass) {
		this.accClass = accClass;
	}

	/**
	 * @return Returns the exchCode.
	 */
	public String getExchCode() {
		return exchCode;
	}

	/**
	 * @param exchCode The exchCode to set.
	 */
	public void setExchCode(String exchCode) {
		this.exchCode = exchCode;
	}

	/**
	 * @return Returns the groupCode.
	 */
	public String getGroupCode() {
		return groupCode;
	}

	/**
	 * @param groupCode The groupCode to set.
	 */
	public void setGroupCode(String groupCode) {
		this.groupCode = groupCode;
	}

	/**
	 * @return Returns the mbrAccNo.
	 */
	public String getMbrAccNo() {
		return mbrAccNo;
	}

	/**
	 * @param mbrAccNo The mbrAccNo to set.
	 */
	public void setMbrAccNo(String mbrAccNo) {
		this.mbrAccNo = mbrAccNo;
	}

	/**
	 * @return Returns the mbrId.
	 */
	public String getMbrId() {
		return mbrId;
	}

	/**
	 * @param mbrId The mbrId to set.
	 */
	public void setMbrId(String mbrId) {
		this.mbrId = mbrId;
	}
}
