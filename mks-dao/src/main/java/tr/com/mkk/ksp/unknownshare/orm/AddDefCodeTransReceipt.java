package tr.com.mkk.ksp.unknownshare.orm;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "ADD_DEF_CODE_TRANS_RECEIPT")
@Where(clause = "RECORD_STATUS='A'")
public class AddDefCodeTransReceipt implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "RECEIPT_PRICE")
	private BigDecimal receiptPrice;

	@Column(name = "PAYMENT_RECEIPT_DATE")
	@Convert(converter = DateStringConverter.class)
	private String paymentReceiptDate;

	@Column(name = "PAYING_ORGANIZATION")
	private String payingOrganization;

	@Column(name = "EFT_QUERY_NO")
	private String eftQueryNo;

	@NotNull(message = "[ADD_DEF_CODE_TRANS_RECEIPT] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public AddDefCodeTransReceipt(BigDecimal receiptPrice, String paymentReceiptDate, String payingOrganization, String eftQueryNo, String addDefCodeOid, String recordStatus) {
		this.receiptPrice = receiptPrice;
		this.paymentReceiptDate = paymentReceiptDate;
		this.payingOrganization = payingOrganization;
		this.eftQueryNo = eftQueryNo;
		this.addDefCodeOid = addDefCodeOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public AddDefCodeTransReceipt() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getReceiptPrice() {
		return receiptPrice;
	}

	public void setReceiptPrice(BigDecimal receiptPrice) {
		this.receiptPrice = receiptPrice;
	}

	public String getPaymentReceiptDate() {
		return paymentReceiptDate;
	}

	public void setPaymentReceiptDate(String paymentReceiptDate) {
		this.paymentReceiptDate = paymentReceiptDate;
	}

	public String getPayingOrganization() {
		return payingOrganization;
	}

	public void setPayingOrganization(String payingOrganization) {
		this.payingOrganization = payingOrganization;
	}

	public String getEftQueryNo() {
		return eftQueryNo;
	}

	public void setEftQueryNo(String eftQueryNo) {
		this.eftQueryNo = eftQueryNo;
	}

	public String getAddDefCodeOid() {
		return addDefCodeOid;
	}

	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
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
		if (!(other instanceof AddDefCodeTransReceipt))
			return false;
		AddDefCodeTransReceipt castOther = (AddDefCodeTransReceipt) other;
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
