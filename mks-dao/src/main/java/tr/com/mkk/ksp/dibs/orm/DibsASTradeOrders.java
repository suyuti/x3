package tr.com.mkk.ksp.dibs.orm;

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
@Table(name = "DIBS_TRADE_ORDERS")
@Where(clause = "RECORD_STATUS='A'")
public class DibsASTradeOrders implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MBR_USERCODE_OID")
	private String mbrUserCodeOid;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@NotNull(message = "[DIBS_TRADE_ORDERS] tablosundaki [MSG_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_DATE")
	private Date msgDate;

	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[DIBS_TRADE_ORDERS] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "CSD_ACC_ID_OID ")
	private String csdAccIdOid;

	@Column(name = "INV_ACC_ID_OID")
	private String invAccIdOid;

	@NotNull(message = "[DIBS_TRADE_ORDERS] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@Column(name = "BALANCE")
	private BigDecimal balance;

	@NotNull(message = "[DIBS_TRADE_ORDERS] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "AS_FLAG")
	private String asFlag;

	@Column(name = "AS_AMOUNT")
	private BigDecimal AMOUNT;

	@Column(name = "DESCRIPTION")
	private String desc;

	@Column(name = "ERROR_CODE_OID")
	private String errorCodeOid;

	@Column(name = "LAST_MSG_ID_OID")
	private String lastMsgIdOid;

	/** full constructor */
	public DibsASTradeOrders(String mbrUserCodeOid, String msgIdOid, Date msgDate, String opStat, String mbrIdOid, String csdAccIdOid,
	        String invAccIdOid, String isinMicOid, String addDefCodeOid, BigDecimal balance, String opType, String asFlag, BigDecimal AMOUNT,
	        String desc, String errorCodeOid) {
		this.mbrUserCodeOid = mbrUserCodeOid;
		this.msgIdOid = msgIdOid;
		this.msgDate = msgDate;
		this.opStat = opStat;
		this.mbrIdOid = mbrIdOid;
		this.csdAccIdOid = csdAccIdOid;
		this.invAccIdOid = invAccIdOid;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
		this.balance = balance;
		this.opType = opType;
		this.asFlag = asFlag;
		this.AMOUNT = AMOUNT;
		this.desc = desc;
		this.errorCodeOid = errorCodeOid;
	}

	/** default constructor */
	public DibsASTradeOrders() {
	}

	/** minimal constructor */
	public DibsASTradeOrders(Date msgDate, String mbrIdOid, String isinMicOid, String addDefCodeOid, String opType, String asFlag,
	        String errorCodeOid) {
		this.msgDate = msgDate;
		this.mbrIdOid = mbrIdOid;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
		this.opType = opType;
		this.asFlag = asFlag;
		this.errorCodeOid = errorCodeOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrUserCodeOid() {
		return this.mbrUserCodeOid;
	}

	public void setMbrUserCodeOid(String mbrUserCodeOid) {
		this.mbrUserCodeOid = mbrUserCodeOid;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public Date getMsgDate() {
		return this.msgDate;
	}

	public void setMsgDate(Date msgDate) {
		this.msgDate = msgDate;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getCsdAccIdOid() {
		return this.csdAccIdOid;
	}

	public void setCsdAccIdOid(String csdAccIdOid) {
		this.csdAccIdOid = csdAccIdOid;
	}

	public String getInvAccIdOid() {
		return this.invAccIdOid;
	}

	public void setInvAccIdOid(String invAccIdOid) {
		this.invAccIdOid = invAccIdOid;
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

	public BigDecimal getBalance() {
		return this.balance;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	public String getOpType() {
		return this.opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getAsFlag() {
		return this.asFlag;
	}

	public void setAsFlag(String asFlag) {
		this.asFlag = asFlag;
	}

	public BigDecimal getAMOUNT() {
		return this.AMOUNT;
	}

	public void setAMOUNT(BigDecimal AMOUNT) {
		this.AMOUNT = AMOUNT;
	}

	public String getDesc() {
		return this.desc;
	}

	public void setDesc(String desc) {
		this.desc = desc;
	}

	public String getErrorCodeOid() {
		return this.errorCodeOid;
	}

	public void setErrorCodeOid(String errorCodeOid) {
		this.errorCodeOid = errorCodeOid;
	}

	public String getLastMsgIdOid() {
		return lastMsgIdOid;
	}

	public void setLastMsgIdOid(String lastMsgIdOid) {
		this.lastMsgIdOid = lastMsgIdOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DibsASTradeOrders))
			return false;
		DibsASTradeOrders castOther = (DibsASTradeOrders) other;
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
