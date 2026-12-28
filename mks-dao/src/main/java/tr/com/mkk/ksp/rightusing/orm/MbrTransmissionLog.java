package tr.com.mkk.ksp.rightusing.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.IsinsMic;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "MBR_TRANSMISSIONS_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class MbrTransmissionLog implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "REQUEST_NO")
	private String requestNo;

	@Column(name = "TAX_ID")
	private String taxId;

	@Column(name = "TRANS_TYPE")
	private String transType;

	@Column(name = "TRANS_DATE")
	private Date transDate;

	@Column(name = "EXC_DATE")
	private Date excDate;

	@Column(name = "TRANS_AMOUNT")
	private BigDecimal transAmount;

	@Column(name = "TRANS_TL_AMOUNT")
	private BigDecimal transTLAmount;

	@Column(name = "REQUEST_TYPE")
	private String requestType;

	@Column(name = "REQUEST_AMOUNT")
	private BigDecimal requestAmount;

	@Column(name = "CUSTOMER_NO")
	private String customerNo;

	@Column(name = "CUSTOMER_REF")
	private String customerRef;

	@Column(name = "NOTE")
	private String note;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "GEN_DATE")
	private Date genDate;

	@Column(name = "GEN_TIME")
	private String genTime;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "MSG_ID_OID")
	private String msgOid;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "SDR_MBR_ID_OID")
	private Member sdrMbr;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "SDR_CSD_ACC_ID_OID")
	private Account sdrAcc;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ISIN_MIC_OID")
	private IsinsMic isinMic;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "RCV_MBR_ID_OID")
	private Member rcvMbr;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_TRANS_OID")
	private MbrTransmission mbrTrans;

	public String getMsgOid() {
		return msgOid;
	}

	public void setMsgOid(String msgOid) {
		this.msgOid = msgOid;
	}

	public String getCustomerNo() {
		return customerNo;
	}

	public void setCustomerNo(String customerNo) {
		this.customerNo = customerNo;
	}

	public String getCustomerRef() {
		return customerRef;
	}

	public void setCustomerRef(String custumerRef) {
		this.customerRef = custumerRef;
	}

	public Date getExcDate() {
		return excDate;
	}

	public void setExcDate(Date excDate) {
		this.excDate = excDate;
	}

	public Date getGenDate() {
		return genDate;
	}

	public void setGenDate(Date genDate) {
		this.genDate = genDate;
	}

	public String getGenTime() {
		return genTime;
	}

	public void setGenTime(String genTime) {
		this.genTime = genTime;
	}

	public IsinsMic getIsinMic() {
		return isinMic;
	}

	public void setIsinMic(IsinsMic isinMic) {
		this.isinMic = isinMic;
	}

	public MbrTransmission getMbrTrans() {
		return mbrTrans;
	}

	public void setMbrTrans(MbrTransmission mbrTrans) {
		this.mbrTrans = mbrTrans;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public Member getRcvMbr() {
		return rcvMbr;
	}

	public void setRcvMbr(Member rcvMbr) {
		this.rcvMbr = rcvMbr;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public BigDecimal getRequestAmount() {
		return requestAmount;
	}

	public void setRequestAmount(BigDecimal requestAmount) {
		this.requestAmount = requestAmount;
	}

	public String getRequestNo() {
		return requestNo;
	}

	public void setRequestNo(String requestNo) {
		this.requestNo = requestNo;
	}

	public String getRequestType() {
		return requestType;
	}

	public void setRequestType(String requestType) {
		this.requestType = requestType;
	}

	public Account getSdrAcc() {
		return sdrAcc;
	}

	public void setSdrAcc(Account sdrAcc) {
		this.sdrAcc = sdrAcc;
	}

	public Member getSdrMbr() {
		return sdrMbr;
	}

	public void setSdrMbr(Member sdrMbr) {
		this.sdrMbr = sdrMbr;
	}

	public String getTaxId() {
		return taxId;
	}

	public void setTaxId(String taxId) {
		this.taxId = taxId;
	}

	public BigDecimal getTransAmount() {
		return transAmount;
	}

	public void setTransAmount(BigDecimal transAmount) {
		this.transAmount = transAmount;
	}

	public Date getTransDate() {
		return transDate;
	}

	public void setTransDate(Date transDate) {
		this.transDate = transDate;
	}

	public BigDecimal getTransTLAmount() {
		return transTLAmount;
	}

	public void setTransTLAmount(BigDecimal transTLAmount) {
		this.transTLAmount = transTLAmount;
	}

	public String getTransType() {
		return transType;
	}

	public void setTransType(String transType) {
		this.transType = transType;
	}
}
