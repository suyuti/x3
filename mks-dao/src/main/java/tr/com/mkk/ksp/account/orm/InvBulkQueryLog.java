package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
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
@Table(name = "INV_BULK_QUERY_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class InvBulkQueryLog implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@NotNull(message = "[INV_BULK_QUERY_LOGS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@Column(name = "MERNIS")
	private BigDecimal mernis;

	/** nullable persistent field */
	@Column(name = "RECEIVED_MERNIS")
	private BigDecimal receivedMernis;

	/** nullable persistent field */
	@Column(name = "TAX_NO")
	private String taxNo;

	/** nullable persistent field */
	@Column(name = "RECEIVED_TAX_NO")
	private String receivedTaxNo;

	/** nullable persistent field */
	@Column(name = "RECEIVED_TITLE")
	private String receivedTitle;

	/** nullable persistent field */
	@Column(name = "TITLE")
	private String title;

	/** nullable persistent field */
	@Column(name = "ADDRESS")
	private String address;

	/** nullable persistent field */
	@Column(name = "TEL")
	private String tel;

	/** nullable persistent field */
	@Column(name = "MOBILE")
	private String mobile;

	/** nullable persistent field */
	@Column(name = "EXECUTIVE_OFFICE")
	private String executiveOffice;

	/** nullable persistent field */
	@Column(name = "CREDIT_AMOUNT")
	private BigDecimal creditAmount;

	/** nullable persistent field */
	@Column(name = "FILE_NO")
	private String fileNo;

	/** nullable persistent field */
	@Column(name = "DIST_REASON")
	private String reason;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REGISTRY_NO_OID")
	private Investor investor;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "TEMP_INVESTOR_OID")
	private TempInvestor tempInvestor;

	/** persistent field */
	@OneToMany(mappedBy = "invBulkQueryLog", fetch = FetchType.LAZY)
	private Set<InvBulkQueryBalanceLog> balances;

	/** full constructor */
	public InvBulkQueryLog(String recordStatus, String msgIdOid, BigDecimal mernis, BigDecimal receivedMernis, String taxNo, String receivedTaxNo,
	        String receivedTitle, String title, String address, String tel, String mobile, String executiveOffice, BigDecimal creditAmount,
	        String fileNo, String reason, tr.com.mkk.ksp.account.orm.Investor investor,
	        tr.com.mkk.ksp.account.orm.TempInvestor tempInvestor, Set balances) {
		this.recordStatus = recordStatus;
		this.msgIdOid = msgIdOid;
		this.mernis = mernis;
		this.receivedMernis = receivedMernis;
		this.taxNo = taxNo;
		this.receivedTaxNo = receivedTaxNo;
		this.receivedTitle = receivedTitle;
		this.title = title;
		this.address = address;
		this.tel = tel;
		this.mobile = mobile;
		this.executiveOffice = executiveOffice;
		this.creditAmount = creditAmount;
		this.fileNo = fileNo;
		this.reason = reason;
		this.investor = investor;
		this.tempInvestor = tempInvestor;
		this.balances = balances;
	}

	/** default constructor */
	public InvBulkQueryLog() {
	}

	/** minimal constructor */
	public InvBulkQueryLog(Set balances) {
		this.balances = balances;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public BigDecimal getMernis() {
		return this.mernis;
	}

	public void setMernis(BigDecimal mernis) {
		this.mernis = mernis;
	}

	public BigDecimal getReceivedMernis() {
		return this.receivedMernis;
	}

	public void setReceivedMernis(BigDecimal receivedMernis) {
		this.receivedMernis = receivedMernis;
	}

	public String getTaxNo() {
		return this.taxNo;
	}

	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
	}

	public String getReceivedTaxNo() {
		return this.receivedTaxNo;
	}

	public void setReceivedTaxNo(String receivedTaxNo) {
		this.receivedTaxNo = receivedTaxNo;
	}

	public String getReceivedTitle() {
		return this.receivedTitle;
	}

	public void setReceivedTitle(String receivedTitle) {
		this.receivedTitle = receivedTitle;
	}

	public String getTitle() {
		return this.title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAddress() {
		return this.address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getTel() {
		return this.tel;
	}

	public void setTel(String tel) {
		this.tel = tel;
	}

	public String getMobile() {
		return this.mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getExecutiveOffice() {
		return this.executiveOffice;
	}

	public void setExecutiveOffice(String executiveOffice) {
		this.executiveOffice = executiveOffice;
	}

	public BigDecimal getCreditAmount() {
		return this.creditAmount;
	}

	public void setCreditAmount(BigDecimal creditAmount) {
		this.creditAmount = creditAmount;
	}

	public String getFileNo() {
		return this.fileNo;
	}

	public void setFileNo(String fileNo) {
		this.fileNo = fileNo;
	}

	public String getReason() {
		return this.reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public tr.com.mkk.ksp.account.orm.Investor getInvestor() {
		return this.investor;
	}

	public void setInvestor(tr.com.mkk.ksp.account.orm.Investor investor) {
		this.investor = investor;
	}

	public tr.com.mkk.ksp.account.orm.TempInvestor getTempInvestor() {
		return this.tempInvestor;
	}

	public void setTempInvestor(tr.com.mkk.ksp.account.orm.TempInvestor tempInvestor) {
		this.tempInvestor = tempInvestor;
	}

	public Set getBalances() {
		return this.balances;
	}

	public void setBalances(Set balances) {
		this.balances = balances;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof InvBulkQueryLog))
			return false;
		InvBulkQueryLog castOther = (InvBulkQueryLog) other;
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
