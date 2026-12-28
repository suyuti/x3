package tr.com.mkk.ksp.exchangetradefund.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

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
@Table(name = "ETF_BALANCES")
@Where(clause = "RECORD_STATUS='A'")
public class EtfBalance implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[ETF_BALANCES] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[ETF_BALANCES] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@NotNull(message = "[ETF_BALANCES] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@NotNull(message = "[ETF_BALANCES] tablosundaki [BALANCE_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "BALANCE_DATE")
	private Date balanceDate;

	@NotNull(message = "[ETF_BALANCES] tablosundaki [GROSS_BALANCE] kolonu zorunlu bir alandır.")
	@Column(name = "GROSS_BALANCE")
	private BigDecimal grossBalance;

	@NotNull(message = "[ETF_BALANCES] tablosundaki [NET_BALANCE] kolonu zorunlu bir alandır.")
	@Column(name = "NET_BALANCE")
	private BigDecimal netBalance;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public EtfBalance(String isinMicOid, String addDefCodeOid, String mbrIdOid, Date balanceDate, BigDecimal grossBalance, BigDecimal netBalance,
	        String recordStatus) {
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
		this.mbrIdOid = mbrIdOid;
		this.balanceDate = balanceDate;
		this.grossBalance = grossBalance;
		this.netBalance = netBalance;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public EtfBalance() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getAddDefCodeOid() {
		return this.addDefCodeOid;
	}

	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public Date getBalanceDate() {
		return this.balanceDate;
	}

	public void setBalanceDate(Date balanceDate) {
		this.balanceDate = balanceDate;
	}

	public BigDecimal getGrossBalance() {
		return this.grossBalance;
	}

	public void setGrossBalance(BigDecimal grossBalance) {
		this.grossBalance = grossBalance;
	}

	public BigDecimal getNetBalance() {
		return this.netBalance;
	}

	public void setNetBalance(BigDecimal netBalance) {
		this.netBalance = netBalance;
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
		if (!(other instanceof EtfBalance))
			return false;
		EtfBalance castOther = (EtfBalance) other;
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
