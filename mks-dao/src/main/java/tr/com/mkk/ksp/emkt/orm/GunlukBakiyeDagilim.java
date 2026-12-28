package tr.com.mkk.ksp.emkt.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "DIBS_STOCK_LIST")
@Where(clause = "RECORD_STATUS='A'")
public class GunlukBakiyeDagilim implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "PROCESS_DATE")
	private Date processDate;

	@Column(name = "ISIN")
	private String isin;

	@Column(name = "ERROR_CODE_OID")
	private String errorCodeOid;

	@Column(name = "PROCESSED")
	private String processed;

	@Column(name = "TOTAL_NOM_AMOUNT")
	private BigDecimal totalNomAmount;

	@Column(name = "TOTAL_TRY_AMOUNT")
	private BigDecimal totalTryAmount;

	@Column(name = "TCMB_NOM_AMOUNT")
	private BigDecimal tcmbNomAmount;

	@Column(name = "TCMB_TRY_AMOUNT")
	private BigDecimal tcmbTryAmount;

	@Column(name = "MKK_NOM_AMOUNT")
	private BigDecimal mkkNomAmount;

	@Column(name = "MKK_TRY_AMOUNT")
	private BigDecimal mkkTryAmount;

	@Column(name = "BANKS_NOM_AMOUNT")
	private BigDecimal banksNomAmount;

	@Column(name = "BANKS_TRY_AMOUNT")
	private BigDecimal banksTryAmount;

	/** full constructor */
	public GunlukBakiyeDagilim(Date processDate, String isin, String errorCodeOid, String processed, BigDecimal totalNomAmount,
	        BigDecimal totalTryAmount, BigDecimal tcmbNomAmount, BigDecimal tcmbTryAmount, BigDecimal mkkNomAmount, BigDecimal mkkTryAmount,
	        BigDecimal banksNomAmount, BigDecimal banksTryAmount) {
		this.processDate = processDate;
		this.isin = isin;
		this.errorCodeOid = errorCodeOid;
		this.processed = processed;
		this.totalNomAmount = totalNomAmount;
		this.totalTryAmount = totalTryAmount;
		this.tcmbNomAmount = tcmbNomAmount;
		this.tcmbTryAmount = tcmbTryAmount;
		this.mkkNomAmount = mkkNomAmount;
		this.mkkTryAmount = mkkTryAmount;
		this.banksNomAmount = banksNomAmount;
		this.banksTryAmount = banksTryAmount;
	}

	/** default constructor */
	public GunlukBakiyeDagilim() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public Date getProcessDate() {
		return this.processDate;
	}

	public void setProcessDate(Date processDate) {
		this.processDate = processDate;
	}

	public String getIsin() {
		return this.isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public String getErrorCodeOid() {
		return this.errorCodeOid;
	}

	public void setErrorCodeOid(String errorCodeOid) {
		this.errorCodeOid = errorCodeOid;
	}

	public String getProcessed() {
		return this.processed;
	}

	public void setProcessed(String processed) {
		this.processed = processed;
	}

	public BigDecimal getTotalNomAmount() {
		return this.totalNomAmount;
	}

	public void setTotalNomAmount(BigDecimal totalNomAmount) {
		this.totalNomAmount = totalNomAmount;
	}

	public BigDecimal getTotalTryAmount() {
		return this.totalTryAmount;
	}

	public void setTotalTryAmount(BigDecimal totalTryAmount) {
		this.totalTryAmount = totalTryAmount;
	}

	public BigDecimal getTcmbNomAmount() {
		return this.tcmbNomAmount;
	}

	public void setTcmbNomAmount(BigDecimal tcmbNomAmount) {
		this.tcmbNomAmount = tcmbNomAmount;
	}

	public BigDecimal getTcmbTryAmount() {
		return this.tcmbTryAmount;
	}

	public void setTcmbTryAmount(BigDecimal tcmbTryAmount) {
		this.tcmbTryAmount = tcmbTryAmount;
	}

	public BigDecimal getMkkNomAmount() {
		return this.mkkNomAmount;
	}

	public void setMkkNomAmount(BigDecimal mkkNomAmount) {
		this.mkkNomAmount = mkkNomAmount;
	}

	public BigDecimal getMkkTryAmount() {
		return this.mkkTryAmount;
	}

	public void setMkkTryAmount(BigDecimal mkkTryAmount) {
		this.mkkTryAmount = mkkTryAmount;
	}

	public BigDecimal getBanksNomAmount() {
		return this.banksNomAmount;
	}

	public void setBanksNomAmount(BigDecimal banksNomAmount) {
		this.banksNomAmount = banksNomAmount;
	}

	public BigDecimal getBanksTryAmount() {
		return this.banksTryAmount;
	}

	public void setBanksTryAmount(BigDecimal banksTryAmount) {
		this.banksTryAmount = banksTryAmount;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof GunlukBakiyeDagilim))
			return false;
		GunlukBakiyeDagilim castOther = (GunlukBakiyeDagilim) other;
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
