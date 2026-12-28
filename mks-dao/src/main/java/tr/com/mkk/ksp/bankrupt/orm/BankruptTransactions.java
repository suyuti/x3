package tr.com.mkk.ksp.bankrupt.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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
@Table(name = "BANKRUPT_TRANSACTIONS")
@Where(clause = "RECORD_STATUS='A'")
public class BankruptTransactions implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[BANKRUPT_TRANSACTIONS] tablosundaki [RCV_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_MBR_ID_OID")
	private String rcvMbrOid;

	@NotNull(message = "[BANKRUPT_TRANSACTIONS] tablosundaki [RCV_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_ACC_ID_OID")
	private String rcvAccOid;

	@NotNull(message = "[BANKRUPT_TRANSACTIONS] tablosundaki [RCV_SUB_ACC_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_SUB_ACC_CODE_OID")
	private String rcvSubAccCodeOid;

	@NotNull(message = "[BANKRUPT_TRANSACTIONS] tablosundaki [SDR_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_MBR_ID_OID")
	private String sdrMbrOid;

	@NotNull(message = "[BANKRUPT_TRANSACTIONS] tablosundaki [SDR_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_ACC_ID_OID")
	private String sdrAccOid;

	@NotNull(message = "[BANKRUPT_TRANSACTIONS] tablosundaki [SDR_SUB_ACC_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_SUB_ACC_CODE_OID")
	private String sdrSubAccCodeOid;

	@NotNull(message = "[BANKRUPT_TRANSACTIONS] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@NotNull(message = "[BANKRUPT_TRANSACTIONS] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@NotNull(message = "[BANKRUPT_TRANSACTIONS] tablosundaki [AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "PL_LIST_OID")
	private String plListOid;

	@NotNull(message = "[BANKRUPT_TRANSACTIONS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[BANKRUPT_TRANSACTIONS] tablosundaki [BANKRUPT_OID] kolonu zorunlu bir alandır.")
	@Column(name = "BANKRUPT_OID")
	private String bankruptOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public BankruptTransactions(String rcvMbrOid, String rcvAccOid, String rcvSubAccCodeOid, String sdrMbrOid, String sdrAccOid,
	        String sdrSubAccCodeOid, String isinMicOid, String addDefCodeOid, BigDecimal amount, String plListOid, String opStat, String bankruptOid,
	        String recordStatus) {
		this.rcvMbrOid = rcvMbrOid;
		this.rcvAccOid = rcvAccOid;
		this.rcvSubAccCodeOid = rcvSubAccCodeOid;
		this.sdrMbrOid = sdrMbrOid;
		this.sdrAccOid = sdrAccOid;
		this.sdrSubAccCodeOid = sdrSubAccCodeOid;
		this.isinMicOid = isinMicOid;
		this.addDefCodeOid = addDefCodeOid;
		this.amount = amount;
		this.plListOid = plListOid;
		this.opStat = opStat;
		this.bankruptOid = bankruptOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public BankruptTransactions() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRcvMbrOid() {
		return this.rcvMbrOid;
	}

	public void setRcvMbrOid(String rcvMbrOid) {
		this.rcvMbrOid = rcvMbrOid;
	}

	public String getRcvAccOid() {
		return this.rcvAccOid;
	}

	public void setRcvAccOid(String rcvAccOid) {
		this.rcvAccOid = rcvAccOid;
	}

	public String getRcvSubAccCodeOid() {
		return this.rcvSubAccCodeOid;
	}

	public void setRcvSubAccCodeOid(String rcvSubAccCodeOid) {
		this.rcvSubAccCodeOid = rcvSubAccCodeOid;
	}

	public String getSdrMbrOid() {
		return this.sdrMbrOid;
	}

	public void setSdrMbrOid(String sdrMbrOid) {
		this.sdrMbrOid = sdrMbrOid;
	}

	public String getSdrAccOid() {
		return this.sdrAccOid;
	}

	public void setSdrAccOid(String sdrAccOid) {
		this.sdrAccOid = sdrAccOid;
	}

	public String getSdrSubAccCodeOid() {
		return this.sdrSubAccCodeOid;
	}

	public void setSdrSubAccCodeOid(String sdrSubAccCodeOid) {
		this.sdrSubAccCodeOid = sdrSubAccCodeOid;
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

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getPlListOid() {
		return this.plListOid;
	}

	public void setPlListOid(String plListOid) {
		this.plListOid = plListOid;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getBankruptOid() {
		return this.bankruptOid;
	}

	public void setBankruptOid(String bankruptOid) {
		this.bankruptOid = bankruptOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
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
		if (!(other instanceof BankruptTransactions))
			return false;
		BankruptTransactions castOther = (BankruptTransactions) other;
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
