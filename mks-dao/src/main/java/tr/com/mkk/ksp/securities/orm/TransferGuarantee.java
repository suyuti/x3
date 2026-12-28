package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "TEMINAT_DEFTERI_BILGILERI")
@Where(clause = "RECORD_STATUS='A'")
public class TransferGuarantee implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "ISIN_OID")
	private String isin;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "FAIZ_ORANI")
	private BigDecimal interestRate;

	@Column(name = "FAIZ_TURU")
	private String interestType;

	@Column(name = "KREDI_REFERANSI")
	private BigDecimal creditReferance;

	@Column(name = "KREDI_BASLANGIC_TARIHI")
	@Convert(converter = DateStringConverter.class)
	private String creditBeginningDate;

	@Column(name = "KREDI_VADE_TARIHI")
	@Convert(converter = DateStringConverter.class)
	private String creditMaturityDate;

	@Column(name = "BORCLU")
	private String debtor;

	@Column(name = "BORCLU_KIMLIK_NO")
	private BigDecimal debtorIdentityNumber;

	@Column(name = "TOPLAM_KREDI_TUTARI")
	private BigDecimal totalCreditAmount;

	@Column(name = "KALAN_KREDI_TUTARI")
	private BigDecimal leftCreditAmount;

	@Column(name = "PARA_BIRIMI")
	private String currency;

	@Column(name = "KUR_BILGISI")
	private BigDecimal exchangeInformation;

	@Column(name = "ALINAN_TEMINATLAR")
	private String guarenteesForCredit;

	@Column(name = "ACIKLAMA")
	private String explanation;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public TransferGuarantee(String objid, String isin,
	        BigDecimal interestRate, String interestType,
	        BigDecimal creditReferance, String creditBeginningDate,
	        String creditMaturityDate, String debtor,
	        BigDecimal debtorIdentityNumber, BigDecimal totalCreditAmount,
	        BigDecimal leftCreditAmount, String currency,
	        BigDecimal exchangeInformation, String guarenteesForCredit,
	        String explanation, String recordStatus) {
		super();
		this.objid = objid;
		this.isin = isin;
		this.interestRate = interestRate;
		this.interestType = interestType;
		this.creditReferance = creditReferance;
		this.creditBeginningDate = creditBeginningDate;
		this.creditMaturityDate = creditMaturityDate;
		this.debtor = debtor;
		this.debtorIdentityNumber = debtorIdentityNumber;
		this.totalCreditAmount = totalCreditAmount;
		this.leftCreditAmount = leftCreditAmount;
		this.currency = currency;
		this.exchangeInformation = exchangeInformation;
		this.guarenteesForCredit = guarenteesForCredit;
		this.explanation = explanation;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public TransferGuarantee() {
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getInterestRate() {
		return interestRate;
	}

	public void setInterestRate(BigDecimal interestRate) {
		this.interestRate = interestRate;
	}

	public String getInterestType() {
		return interestType;
	}

	public void setInterestType(String interestType) {
		this.interestType = interestType;
	}

	public BigDecimal getCreditReferance() {
		return creditReferance;
	}

	public void setCreditReferance(BigDecimal creditReferance) {
		this.creditReferance = creditReferance;
	}

	public String getCreditMaturityDate() {
		return creditMaturityDate;
	}

	public void setCreditMaturityDate(String creditMaturityDate) {
		this.creditMaturityDate = creditMaturityDate;
	}

	public String getDebtor() {
		return debtor;
	}

	public void setDebtor(String debtor) {
		this.debtor = debtor;
	}

	public BigDecimal getTotalCreditAmount() {
		return totalCreditAmount;
	}

	public void setTotalCreditAmount(BigDecimal totalCreditAmount) {
		this.totalCreditAmount = totalCreditAmount;
	}

	public BigDecimal getLeftCreditAmount() {
		return leftCreditAmount;
	}

	public void setLeftCreditAmount(BigDecimal leftCreditAmount) {
		this.leftCreditAmount = leftCreditAmount;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public BigDecimal getExchangeInformation() {
		return exchangeInformation;
	}

	public void setExchangeInformation(BigDecimal exchangeInformation) {
		this.exchangeInformation = exchangeInformation;
	}

	public String getGuarenteesForCredit() {
		return guarenteesForCredit;
	}

	public void setGuarenteesForCredit(String guarenteesForCredit) {
		this.guarenteesForCredit = guarenteesForCredit;
	}

	public String getExplanation() {
		return explanation;
	}

	public void setExplanation(String explanation) {
		this.explanation = explanation;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getCreditBeginningDate() {
		return creditBeginningDate;
	}

	public void setCreditBeginningDate(String creditBeginningDate) {
		this.creditBeginningDate = creditBeginningDate;
	}

	public BigDecimal getDebtorIdentityNumber() {
		return debtorIdentityNumber;
	}

	public void setDebtorIdentityNumber(BigDecimal debtorIdentityNumber) {
		this.debtorIdentityNumber = debtorIdentityNumber;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof TransferGuarantee))
			return false;
		TransferGuarantee castOther = (TransferGuarantee) other;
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
