package tr.com.mkk.ksp.trade.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.ksp.securities.orm.IsinsMic;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "OSBA_BORC_KAPAMA_REPO")
@Where(clause = "RECORD_STATUS='A'")
public class BorcKapamaRepo implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[OSBA_BORC_KAPAMA_REPO] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "MSG_SEQ_NO")
	private String msgSeqNo;

	@NotNull(message = "[OSBA_BORC_KAPAMA_REPO] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	@NotNull(message = "[OSBA_BORC_KAPAMA_REPO] tablosundaki [SDR_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_MBR_ID_OID")
	private String sdrMbrIdOid;

	@NotNull(message = "[OSBA_BORC_KAPAMA_REPO] tablosundaki [SDR_CSD_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_CSD_ACC_ID_OID")
	private String sdrAccIdOid;

	@NotNull(message = "[OSBA_BORC_KAPAMA_REPO] tablosundaki [SDR_SUB_ACC_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_SUB_ACC_CODE_OID")
	private String sdrSubAccOid;

	@NotNull(message = "[OSBA_BORC_KAPAMA_REPO] tablosundaki [RCV_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_MBR_ID_OID")
	private String rcvMbrIdOid;

	@NotNull(message = "[OSBA_BORC_KAPAMA_REPO] tablosundaki [RCV_CSD_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_CSD_ACC_ID_OID")
	private String rcvAccIdOid;

	@NotNull(message = "[OSBA_BORC_KAPAMA_REPO] tablosundaki [RCV_SUB_ACC_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_SUB_ACC_CODE_OID")
	private String rcvSubAccOid;

	@NotNull(message = "[OSBA_BORC_KAPAMA_REPO] tablosundaki [ISIN_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_OID")
	private String isinOid;

	@NotNull(message = "[OSBA_BORC_KAPAMA_REPO] tablosundaki [MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MIC_OID")
	private String micOid;

	@NotNull(message = "[OSBA_BORC_KAPAMA_REPO] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@NotNull(message = "[OSBA_BORC_KAPAMA_REPO] tablosundaki [AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@NotNull(message = "[OSBA_BORC_KAPAMA_REPO] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "FUND_CODE")
	private String fundCode;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ISIN_MIC_OID")
	private IsinsMic isinsMic;

	public String getAddDefCodeOid() {
		return addDefCodeOid;
	}

	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getFundCode() {
		return fundCode;
	}

	public void setFundCode(String fundCode) {
		this.fundCode = fundCode;
	}

	public String getIsinOid() {
		return isinOid;
	}

	public void setIsinOid(String isinOid) {
		this.isinOid = isinOid;
	}


	public String getMicOid() {
		return micOid;
	}

	public void setMicOid(String micOid) {
		this.micOid = micOid;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getMsgSeqNo() {
		return msgSeqNo;
	}

	public void setMsgSeqNo(String msgSeqNo) {
		this.msgSeqNo = msgSeqNo;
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

	public String getOpType() {
		return opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getRcvAccIdOid() {
		return rcvAccIdOid;
	}

	public void setRcvAccIdOid(String rcvAccIdOid) {
		this.rcvAccIdOid = rcvAccIdOid;
	}

	public String getRcvMbrIdOid() {
		return rcvMbrIdOid;
	}

	public void setRcvMbrIdOid(String rcvMbrIdOid) {
		this.rcvMbrIdOid = rcvMbrIdOid;
	}

	public String getRcvSubAccOid() {
		return rcvSubAccOid;
	}

	public void setRcvSubAccOid(String rcvSubAccOid) {
		this.rcvSubAccOid = rcvSubAccOid;
	}

	public String getSdrAccIdOid() {
		return sdrAccIdOid;
	}

	public void setSdrAccIdOid(String sdrAccIdOid) {
		this.sdrAccIdOid = sdrAccIdOid;
	}

	public String getSdrMbrIdOid() {
		return sdrMbrIdOid;
	}

	public void setSdrMbrIdOid(String sdrMbrIdOid) {
		this.sdrMbrIdOid = sdrMbrIdOid;
	}

	public String getSdrSubAccOid() {
		return sdrSubAccOid;
	}

	public void setSdrSubAccOid(String sdrSubAccOid) {
		this.sdrSubAccOid = sdrSubAccOid;
	}

	public IsinsMic getIsinsMic() {
		return isinsMic;
	}

	public void setIsinsMic(IsinsMic isinsMic) {
		this.isinsMic = isinsMic;
	}

}
