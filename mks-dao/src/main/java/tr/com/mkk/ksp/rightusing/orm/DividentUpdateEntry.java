package tr.com.mkk.ksp.rightusing.orm;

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
@Table(name = "SEC_DIVIDENT_UPDATE_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class DividentUpdateEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[SEC_DIVIDENT_UPDATE_ENTRIES] tablosundaki [SEC_RU_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SEC_RU_OID")
	private String secRuOid;

	@Column(name = "NEW_OP_STAT")
	private String newOpStat;

	@Column(name = "OLD_OP_STAT")
	private String oldOpStat;

	@NotNull(message = "[SEC_DIVIDENT_UPDATE_ENTRIES] tablosundaki [NEW_COMISSION_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "NEW_COMISSION_DATE")
	private Date newComissionDate;

	@NotNull(message = "[SEC_DIVIDENT_UPDATE_ENTRIES] tablosundaki [OLD_COMISSION_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "OLD_COMISSION_DATE")
	private Date oldComissionDate;

	@Column(name = "NEW_AMOUNT")
	private BigDecimal newAmount;

	@Column(name = "OLD_AMOUNT")
	private BigDecimal oldAmount;

	@Column(name = "NEW_BAL_RU")
	private BigDecimal newBalRu;

	@Column(name = "OLD_BAL_RU")
	private BigDecimal oldBalRu;

	@NotNull(message = "[SEC_DIVIDENT_UPDATE_ENTRIES] tablosundaki [STATE] kolonu zorunlu bir alandır.")
	@Column(name = "STATE")
	private String state;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "MBR_USER_ENTRY")
	private String mbrUserEntry;

	@Column(name = "MBR_USER_APPROVE")
	private String mbrUserApprove;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public DividentUpdateEntry(String secRuOid, String newOpStat, String oldOpStat, Date newComissionDate, Date oldComissionDate,
	        BigDecimal newAmount, BigDecimal oldAmount, BigDecimal newBalRu, BigDecimal oldBalRu, String state, String msgIdOid, String mbrUserEntry,
	        String mbrUserApprove, String recordStatus) {
		this.secRuOid = secRuOid;
		this.newOpStat = newOpStat;
		this.oldOpStat = oldOpStat;
		this.newComissionDate = newComissionDate;
		this.oldComissionDate = oldComissionDate;
		this.newAmount = newAmount;
		this.oldAmount = oldAmount;
		this.newBalRu = newBalRu;
		this.oldBalRu = oldBalRu;
		this.state = state;
		this.msgIdOid = msgIdOid;
		this.mbrUserEntry = mbrUserEntry;
		this.mbrUserApprove = mbrUserApprove;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public DividentUpdateEntry() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getSecRuOid() {
		return this.secRuOid;
	}

	public void setSecRuOid(String secRuOid) {
		this.secRuOid = secRuOid;
	}

	public String getNewOpStat() {
		return this.newOpStat;
	}

	public void setNewOpStat(String newOpStat) {
		this.newOpStat = newOpStat;
	}

	public String getOldOpStat() {
		return this.oldOpStat;
	}

	public void setOldOpStat(String oldOpStat) {
		this.oldOpStat = oldOpStat;
	}

	public Date getNewComissionDate() {
		return this.newComissionDate;
	}

	public void setNewComissionDate(Date newComissionDate) {
		this.newComissionDate = newComissionDate;
	}

	public Date getOldComissionDate() {
		return this.oldComissionDate;
	}

	public void setOldComissionDate(Date oldComissionDate) {
		this.oldComissionDate = oldComissionDate;
	}

	public BigDecimal getNewAmount() {
		return this.newAmount;
	}

	public void setNewAmount(BigDecimal newAmount) {
		this.newAmount = newAmount;
	}

	public BigDecimal getOldAmount() {
		return this.oldAmount;
	}

	public void setOldAmount(BigDecimal oldAmount) {
		this.oldAmount = oldAmount;
	}

	public BigDecimal getNewBalRu() {
		return this.newBalRu;
	}

	public void setNewBalRu(BigDecimal newBalRu) {
		this.newBalRu = newBalRu;
	}

	public BigDecimal getOldBalRu() {
		return this.oldBalRu;
	}

	public void setOldBalRu(BigDecimal oldBalRu) {
		this.oldBalRu = oldBalRu;
	}

	public String getState() {
		return this.state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getMbrUserEntry() {
		return this.mbrUserEntry;
	}

	public void setMbrUserEntry(String mbrUserEntry) {
		this.mbrUserEntry = mbrUserEntry;
	}

	public String getMbrUserApprove() {
		return this.mbrUserApprove;
	}

	public void setMbrUserApprove(String mbrUserApprove) {
		this.mbrUserApprove = mbrUserApprove;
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
		if (!(other instanceof DividentUpdateEntry))
			return false;
		DividentUpdateEntry castOther = (DividentUpdateEntry) other;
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
