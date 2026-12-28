package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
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

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.OrderBy;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "LMT_ISSUE_LIMITS")
@Where(clause = "RECORD_STATUS='A'")
public class LmtIssueLimit implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "SALE_TYPE")
	private String saleType;

	@Column(name = "MBR_ID_OID")
	private String issuerMbrOid;

	@Column(name = "SEC_CLASS_OID")
	private String secClassOid;

	@Column(name = "ISSUE_LIMIT_NO")
	private String issueLimitNo;

	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "REMAINDER")
	private BigDecimal remainder;

	@Column(name = "START_DATE")
	private Date startDate;

	@Column(name = "CANCEL_REMAINDER_DATE")
	private Date cancelRemainderDate;

	@Column(name = "END_DATE")
	private Date endDate;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "CURR_CODE_OID")
	private String currCodeOid;

	@Column(name = "SALE_PLACE")
	private String salePlace;

	@Column(name = "CANCELED_REMAINDER")
	private BigDecimal canceledRemainder;
	
	@Column(name = "SOURCE_ORG")
	private String sourceOrganization;
	
	@Column(name = "FUND_USER")
	private String fundUser;
	
	@Column(name = "GREEN_SUST")
	private String greenAndSustainable;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "LMT_SEC_GROUP_OID")
	private LmtSecGroup secGroup;
	
	
	@OneToMany(mappedBy = "lmtIssueLimit", fetch = FetchType.LAZY)
	@Fetch(FetchMode.SELECT)
	@Where(clause = "RECORD_STATUS='A'")
	@OrderBy(clause = "SPAN_REF ASC")
	private Set<LmtIssueSubLimit> lmtIssueSubLimits;

	/** Default constructor */
	public LmtIssueLimit() {

	}

	public LmtIssueLimit(String objid, String issuerMbrOid, String secClassOid,
	        LmtSecGroup secGroup, String issueLimitNo, BigDecimal amount,
	        BigDecimal remainder, Date startDate, Date endDate, String opStat,
	        String msgIdOid, String recordStatus, BigDecimal canceledRemainder, String sourceOrganization, String fundUser, String greenAndSustainable ) {
		super();
		this.objid = objid;
		this.issuerMbrOid = issuerMbrOid;
		this.secClassOid = secClassOid;
		this.secGroup = secGroup;
		this.issueLimitNo = issueLimitNo;
		this.amount = amount;
		this.remainder = remainder;
		this.startDate = startDate;
		this.endDate = endDate;
		this.opStat = opStat;
		this.msgIdOid = msgIdOid;
		this.recordStatus = recordStatus;
		this.canceledRemainder = canceledRemainder;
		this.sourceOrganization = sourceOrganization;
		this.fundUser = fundUser;
		this.greenAndSustainable = greenAndSustainable;
	}
	
	public LmtIssueLimit(LmtIssueLimit lmtIssueLimit) {
		super();
		this.saleType = lmtIssueLimit.getSaleType();
		this.salePlace = lmtIssueLimit.getSalePlace();
		this.issuerMbrOid = lmtIssueLimit.getIssuerMbrOid();
		this.secClassOid = lmtIssueLimit.getSecClassOid();
		this.secGroup = lmtIssueLimit.getSecGroup();
		this.issueLimitNo = lmtIssueLimit.getIssueLimitNo();
		this.amount = lmtIssueLimit.getAmount();
		this.remainder = lmtIssueLimit.getRemainder();
		this.startDate = lmtIssueLimit.getStartDate();
		this.endDate = lmtIssueLimit.getEndDate();
		this.opStat = lmtIssueLimit.getOpStat();
		this.msgIdOid = lmtIssueLimit.getMsgIdOid();
		this.recordStatus = lmtIssueLimit.getRecordStatus();
		this.currCodeOid = lmtIssueLimit.getCurrCodeOid();
		this.canceledRemainder = lmtIssueLimit.getCanceledRemainder();
		this.cancelRemainderDate=lmtIssueLimit.getCancelRemainderDate();
		this.sourceOrganization = lmtIssueLimit.getSourceOrganization();
		this.fundUser = lmtIssueLimit.getFundUser();
		this.greenAndSustainable = lmtIssueLimit.getGreenAndSustainable();
		this.lmtIssueSubLimits = lmtIssueLimit.lmtIssueSubLimits;
	}
	
	public LmtIssueLimit copy() {
		return new LmtIssueLimit(this);
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIssuerMbrOid() {
		return issuerMbrOid;
	}

	public void setIssuerMbrOid(String issuerMbrOid) {
		this.issuerMbrOid = issuerMbrOid;
	}

	public String getSecClassOid() {
		return secClassOid;
	}

	public void setSecClassOid(String secClassOid) {
		this.secClassOid = secClassOid;
	}

	public LmtSecGroup getSecGroup() {
		return secGroup;
	}

	public void setSecGroup(LmtSecGroup secGroup) {
		this.secGroup = secGroup;
	}

	public String getIssueLimitNo() {
		return issueLimitNo;
	}

	public void setIssueLimitNo(String issueLimitNo) {
		this.issueLimitNo = issueLimitNo;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public BigDecimal getRemainder() {
		return remainder;
	}

	public void setRemainder(BigDecimal remainder) {
		this.remainder = remainder;
	}

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public String getSaleType() {
		return saleType;
	}

	public void setSaleType(String saleType) {
		this.saleType = saleType;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getSalePlace() {
		return salePlace;
	}

	public void setSalePlace(String salePlace) {
		this.salePlace = salePlace;
	}

	public String getCurrCodeOid() {
		return currCodeOid;
	}

	public void setCurrCodeOid(String currCodeOid) {
		this.currCodeOid = currCodeOid;
	}

	public BigDecimal getCanceledRemainder() {
		return canceledRemainder;
	}

	public void setCanceledRemainder(BigDecimal canceledRemainder) {
		this.canceledRemainder = canceledRemainder;
	}

	public Set<LmtIssueSubLimit> getLmtIssueSubLimits() {
		return lmtIssueSubLimits;
	}

	public void setLmtIssueSubLimits(Set<LmtIssueSubLimit> lmtIssueSubLimits) {
		this.lmtIssueSubLimits = lmtIssueSubLimits;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public Date getCancelRemainderDate() {
		return cancelRemainderDate;
	}

	public void setCancelRemainderDate(Date cancelRemainderDate) {
		this.cancelRemainderDate = cancelRemainderDate;
	}

	public String getSourceOrganization() {
		return sourceOrganization;
	}

	public void setSourceOrganization(String sourceOrganization) {
		this.sourceOrganization = sourceOrganization;
	}

	public String getFundUser() {
		return fundUser;
	}

	public void setFundUser(String fundUser) {
		this.fundUser = fundUser;
	}

	public String getGreenAndSustainable() {
		return greenAndSustainable;
	}
	
	public void setGreenAndSustainable(String greenAndSustainable) {
		this.greenAndSustainable = greenAndSustainable;
	}
	
	

}
