package tr.com.mkk.ksp.rightusing.orm;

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
@Table(name = "SEC_RU_WP_INVS")
@Where(clause = "RECORD_STATUS='A'")
public class RuWpInvestor implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[SEC_RU_WP_INVS] tablosundaki [RU_INFOS_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RU_INFOS_OID")
	private String ruRefOid;

	@NotNull(message = "[SEC_RU_WP_INVS] tablosundaki [ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ACC_ID_OID")
	private String accIdOid;

	@NotNull(message = "[SEC_RU_WP_INVS] tablosundaki [SUB_ACC_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SUB_ACC_CODE_OID")
	private String subAccOid;

	@NotNull(message = "[SEC_RU_WP_INVS] tablosundaki [AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "AMOUNT")
	private BigDecimal balance;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "RU_COMMENT")
	private String Explanation;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@NotNull(message = "[SEC_RU_WP_INVS] tablosundaki [WP_INV_REFNO] kolonu zorunlu bir alandır.")
	@Column(name = "WP_INV_REFNO")
	private String refNo;

	@NotNull(message = "[SEC_RU_WP_INVS] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@NotNull(message = "[SEC_RU_WP_INVS] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "PL_LIST_OID")
	private String plListOid;

	@Column(name = "HC_LIST_OID")
	private String hcListOid;

	@Column(name = "CORRBANK_ACC_TRANS_OID")
	private String corrBankTransOid;

	@Column(name = "INST_OID")
	private String instOid;

	@Column(name = "ERROR_CODE_OID")
	private String errCodeOid;

	@Column(name = "PROCESS_DATE")
	@Convert(converter = DateStringConverter.class)
	private String processDate;

	@Column(name = "PROCESS_TIME")
	private String processTime;

	@Column(name = "CAPITAL_ADVANCE")
	private String sermayeAvansi;

	@Column(name = "PROCESS_TYPE")
	private String processType;

	@NotNull(message = "[SEC_RU_WP_INVS] tablosundaki [COMISSION_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "COMISSION_DATE")
	@Convert(converter = DateStringConverter.class)
	private String comissionDate;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	/** full constructor */
	public RuWpInvestor(String ruRefOid, String accIdOid, String subAccOid, BigDecimal balance, String opStat, String Explanation,
	        String recordStatus, String refNo, String addDefCodeOid, String mbrIdOid, String plListOid, String hcListOid, String corrBankTransOid,
	        String instOid, String errCodeOid, String processDate, String processTime, String sermayeAvansi, String processType, String comissionDate,
	        String msgIdOid, BigDecimal msgSeqNo) {
		this.ruRefOid = ruRefOid;
		this.accIdOid = accIdOid;
		this.subAccOid = subAccOid;
		this.balance = balance;
		this.opStat = opStat;
		this.Explanation = Explanation;
		this.recordStatus = recordStatus;
		this.refNo = refNo;
		this.addDefCodeOid = addDefCodeOid;
		this.mbrIdOid = mbrIdOid;
		this.plListOid = plListOid;
		this.hcListOid = hcListOid;
		this.corrBankTransOid = corrBankTransOid;
		this.instOid = instOid;
		this.errCodeOid = errCodeOid;
		this.processDate = processDate;
		this.processTime = processTime;
		this.sermayeAvansi = sermayeAvansi;
		this.processType = processType;
		this.comissionDate = comissionDate;
		this.msgIdOid = msgIdOid;
		this.msgSeqNo = msgSeqNo;
	}

	/** default constructor */
	public RuWpInvestor() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRuRefOid() {
		return this.ruRefOid;
	}

	public void setRuRefOid(String ruRefOid) {
		this.ruRefOid = ruRefOid;
	}

	public String getAccIdOid() {
		return this.accIdOid;
	}

	public void setAccIdOid(String accIdOid) {
		this.accIdOid = accIdOid;
	}

	public String getSubAccOid() {
		return this.subAccOid;
	}

	public void setSubAccOid(String subAccOid) {
		this.subAccOid = subAccOid;
	}

	public BigDecimal getBalance() {
		return this.balance;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getExplanation() {
		return this.Explanation;
	}

	public void setExplanation(String Explanation) {
		this.Explanation = Explanation;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getRefNo() {
		return this.refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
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

	public String getPlListOid() {
		return this.plListOid;
	}

	public void setPlListOid(String plListOid) {
		this.plListOid = plListOid;
	}

	public String getHcListOid() {
		return this.hcListOid;
	}

	public void setHcListOid(String hcListOid) {
		this.hcListOid = hcListOid;
	}

	public String getCorrBankTransOid() {
		return this.corrBankTransOid;
	}

	public void setCorrBankTransOid(String corrBankTransOid) {
		this.corrBankTransOid = corrBankTransOid;
	}

	public String getInstOid() {
		return this.instOid;
	}

	public void setInstOid(String instOid) {
		this.instOid = instOid;
	}

	public String getErrCodeOid() {
		return this.errCodeOid;
	}

	public void setErrCodeOid(String errCodeOid) {
		this.errCodeOid = errCodeOid;
	}

	public String getProcessDate() {
		return this.processDate;
	}

	public void setProcessDate(String processDate) {
		this.processDate = processDate;
	}

	public String getProcessTime() {
		return this.processTime;
	}

	public void setProcessTime(String processTime) {
		this.processTime = processTime;
	}

	public String getSermayeAvansi() {
		return this.sermayeAvansi;
	}

	public void setSermayeAvansi(String sermayeAvansi) {
		this.sermayeAvansi = sermayeAvansi;
	}

	public String getProcessType() {
		return this.processType;
	}

	public void setProcessType(String processType) {
		this.processType = processType;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public BigDecimal getMsgSeqNo() {
		return this.msgSeqNo;
	}
	
	public void setMsgSeqNo(BigDecimal msgSeqNo) {
		this.msgSeqNo = msgSeqNo;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof RuWpInvestor))
			return false;
		RuWpInvestor castOther = (RuWpInvestor) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	/**
	 * @return Returns the comissionDate.
	 */
	public String getComissionDate() {
		return comissionDate;
	}

	/**
	 * @param comissionDate The comissionDate to set.
	 */
	public void setComissionDate(String comissionDate) {
		this.comissionDate = comissionDate;
	}
}
