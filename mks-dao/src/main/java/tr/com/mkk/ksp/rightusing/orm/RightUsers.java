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
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "SEC_RIGHT_USERS")
@Where(clause = "RECORD_STATUS='A'")
public class RightUsers implements Serializable, Cloneable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "RU_CREATING_DATE")
	@Convert(converter = DateStringConverter.class)
	private String ruCreatingDate;

	@NotNull(message = "[SEC_RIGHT_USERS] tablosundaki [COMISSION_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "COMISSION_DATE")
	@Convert(converter = DateStringConverter.class)
	private String comissionDate;

	@Column(name = "RU_PROCESS_DATE")
	@Convert(converter = DateStringConverter.class)
	private String ruProcessDate;

	@NotNull(message = "[SEC_RIGHT_USERS] tablosundaki [RU_INFOS_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RU_INFOS_OID")
	private String ruRefOid;

	@NotNull(message = "[SEC_RIGHT_USERS] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@NotNull(message = "[SEC_RIGHT_USERS] tablosundaki [ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ACC_ID_OID")
	private String accIdOid;

	@NotNull(message = "[SEC_RIGHT_USERS] tablosundaki [SUB_ACC_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SUB_ACC_CODE_OID")
	private String subAccIdOid;

	@NotNull(message = "[SEC_RIGHT_USERS] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@NotNull(message = "[SEC_RIGHT_USERS] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefOid;

	@Column(name = "AMOUNT")
	private BigDecimal ruBalance;

	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[SEC_RIGHT_USERS] tablosundaki [RU_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "RU_TYPE")
	private String opType;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "MKK_DIST_FLAG")
	private String mkkDistFlag;

	@Column(name = "INST_OID")
	private String instIdOid;

	@Column(name = "DIVIDENT_REF_NO")
	private BigDecimal refNo;

	@Column(name = "PL_LIST_OID")
	private String plListOid;

	@Column(name = "BALANCE_OID")
	private String balanceOid;

	@Column(name = "AMOUNT_BEFORE_DEDUCTION")
	private BigDecimal ruBalanceBeforeDeduction;

	@Column(name = "CORR_BANK_TRANS_OID")
	private String corrBankTransOid;

	@Column(name = "BAL_SUBJECT_TO_RU")
	private BigDecimal balSubjectToRu;

	@Column(name = "RELATED_INST_ID")
	private BigDecimal relatedInstId;

	@Column(name = "DIV_COM_STATE")
	private String divComState;
	
	/** full constructor */
	public RightUsers(String ruCreatingDate, String ruProcessDate, String ruRefOid, String mbrIdOid, String accIdOid, String subAccIdOid,
	        String isinMicOid, String addDefOid, BigDecimal ruBalance, String opStat, String opType, String recordStatus, String instIdOid,
	        BigDecimal refNo, String plListOid, String balanceOid, BigDecimal ruBalanceBeforeDeduction, String corrBankTransOid,
	        BigDecimal balSubjectToRu, String comissionDate, String msgIdOid, BigDecimal relatedInstId, String divComState) {
		this.ruCreatingDate = ruCreatingDate;
		this.ruProcessDate = ruProcessDate;
		this.ruRefOid = ruRefOid;
		this.mbrIdOid = mbrIdOid;
		this.accIdOid = accIdOid;
		this.subAccIdOid = subAccIdOid;
		this.isinMicOid = isinMicOid;
		this.addDefOid = addDefOid;
		this.ruBalance = ruBalance;
		this.opStat = opStat;
		this.opType = opType;
		this.recordStatus = recordStatus;
		this.instIdOid = instIdOid;
		this.refNo = refNo;
		this.plListOid = plListOid;
		this.balanceOid = balanceOid;
		this.ruBalanceBeforeDeduction = ruBalanceBeforeDeduction;
		this.corrBankTransOid = corrBankTransOid;
		this.balSubjectToRu = balSubjectToRu;
		this.comissionDate = comissionDate;
		this.msgIdOid = msgIdOid;
		this.relatedInstId = relatedInstId;
		this.divComState = divComState;
	}

	public RightUsers() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRuCreatingDate() {
		return this.ruCreatingDate;
	}

	public void setRuCreatingDate(String ruCreatingDate) {
		this.ruCreatingDate = ruCreatingDate;
	}

	public String getRuProcessDate() {
		return this.ruProcessDate;
	}

	public void setRuProcessDate(String ruProcessDate) {
		this.ruProcessDate = ruProcessDate;
	}

	public String getRuRefOid() {
		return this.ruRefOid;
	}

	public void setRuRefOid(String ruRefOid) {
		this.ruRefOid = ruRefOid;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getAccIdOid() {
		return this.accIdOid;
	}

	public void setAccIdOid(String accIdOid) {
		this.accIdOid = accIdOid;
	}

	public String getSubAccIdOid() {
		return this.subAccIdOid;
	}

	public void setSubAccIdOid(String subAccIdOid) {
		this.subAccIdOid = subAccIdOid;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getAddDefOid() {
		return this.addDefOid;
	}

	public void setAddDefOid(String addDefOid) {
		this.addDefOid = addDefOid;
	}

	public BigDecimal getRuBalance() {
		return this.ruBalance;
	}

	public void setRuBalance(BigDecimal ruBalance) {
		this.ruBalance = ruBalance;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getOpType() {
		return this.opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getInstIdOid() {
		return this.instIdOid;
	}

	public void setInstIdOid(String instIdOid) {
		this.instIdOid = instIdOid;
	}

	public BigDecimal getRefNo() {
		return this.refNo;
	}

	public void setRefNo(BigDecimal refNo) {
		this.refNo = refNo;
	}

	public String getPlListOid() {
		return this.plListOid;
	}

	public void setPlListOid(String plListOid) {
		this.plListOid = plListOid;
	}

	public String getBalanceOid() {
		return this.balanceOid;
	}

	public void setBalanceOid(String balanceOid) {
		this.balanceOid = balanceOid;
	}

	public BigDecimal getRuBalanceBeforeDeduction() {
		return this.ruBalanceBeforeDeduction;
	}

	public void setRuBalanceBeforeDeduction(BigDecimal ruBalanceBeforeDeduction) {
		this.ruBalanceBeforeDeduction = ruBalanceBeforeDeduction;
	}

	public String getCorrBankTransOid() {
		return this.corrBankTransOid;
	}

	public void setCorrBankTransOid(String corrBankTransOid) {
		this.corrBankTransOid = corrBankTransOid;
	}

	public BigDecimal getBalSubjectToRu() {
		return this.balSubjectToRu;
	}

	public void setBalSubjectToRu(BigDecimal balSubjectToRu) {
		this.balSubjectToRu = balSubjectToRu;
	}
	
	/**
	 * @return Returns the relatedInstId.
	 */
	public BigDecimal getRelatedInstId() {
		return relatedInstId;
	}

	/**
	 * @param relatedInstId The relatedInstId to set.
	 */
	public void setRelatedInstId(BigDecimal relatedInstId) {
		this.relatedInstId = relatedInstId;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof RightUsers))
			return false;
		RightUsers castOther = (RightUsers) other;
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

	/**
	 * @return Returns the mkkDistFlag.
	 */
	public String getMkkDistFlag() {
		return mkkDistFlag;
	}

	/**
	 * @param mkkDistFlag The mkkDistFlag to set.
	 */
	public void setMkkDistFlag(String mkkDistFlag) {
		this.mkkDistFlag = mkkDistFlag;
	}

	/**
	 * @return Returns the msgIdOid.
	 */
	public String getMsgIdOid() {
		return msgIdOid;
	}

	/**
	 * @param msgIdOid The msgIdOid to set.
	 */
	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getDivComState() {
		return divComState;
	}

	public void setDivComState(String divComState) {
		this.divComState = divComState;
	}

	public Object clone() {
		try {
			return super.clone();
		}
		catch (CloneNotSupportedException e) {
			MkkLogger.log(MkkLevel.WARN," clone >> Method failed but ignored: "+e.getMessage());
		}
		return null;
	}

}
