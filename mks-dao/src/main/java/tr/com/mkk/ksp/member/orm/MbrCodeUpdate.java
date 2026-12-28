package tr.com.mkk.ksp.member.orm;

import java.io.Serializable;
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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MEMBER_CODE_UPDATE")
@Where(clause = "RECORD_STATUS='A'")
public class MbrCodeUpdate implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5705225966596525784L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[MEMBER_CODE_UPDATE] tablosundaki [OLD_MBR_ID] kolonu zorunlu bir alandır.")
	@Column(name = "OLD_MBR_ID")
	private String oldMbrId;

	/** persistent field */
	@NotNull(message = "[MEMBER_CODE_UPDATE] tablosundaki [NEW_MBR_ID] kolonu zorunlu bir alandır.")
	@Column(name = "NEW_MBR_ID")
	private String newMbrId;

	/** nullable persistent field */
	@NotNull(message = "[MEMBER_CODE_UPDATE] tablosundaki [TRADE_REG_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "TRADE_REG_DATE")
	private Date tradeRegDate;

	/** nullable persistent field */
	@NotNull(message = "[MEMBER_CODE_UPDATE] tablosundaki [UPDATE_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "UPDATE_DATE")
	private Date updateDate;

	/** persistent field */
	@NotNull(message = "[MEMBER_CODE_UPDATE] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@NotNull(message = "[MEMBER_CODE_UPDATE] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public MbrCodeUpdate(String oldMbrId, String newMbrId, Date tradeRegDate, Date updateDate, String opStat, String msgIdOid, String recordStatus) {
		this.oldMbrId = oldMbrId;
		this.newMbrId = newMbrId;
		this.tradeRegDate = tradeRegDate;
		this.updateDate = updateDate;
		this.opStat = opStat;
		this.msgIdOid = msgIdOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public MbrCodeUpdate() {
	}

	/** minimal constructor */
	public MbrCodeUpdate(String oldMbrId, String newMbrId, String opStat) {
		this.oldMbrId = oldMbrId;
		this.newMbrId = newMbrId;
		this.opStat = opStat;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getOldMbrId() {
		return this.oldMbrId;
	}

	public void setOldMbrId(String oldMbrId) {
		this.oldMbrId = oldMbrId;
	}

	public String getNewMbrId() {
		return this.newMbrId;
	}

	public void setNewMbrId(String newMbrId) {
		this.newMbrId = newMbrId;
	}

	public Date getTradeRegDate() {
		return this.tradeRegDate;
	}

	public void setTradeRegDate(Date tradeRegDate) {
		this.tradeRegDate = tradeRegDate;
	}

	public Date getUpdateDate() {
		return this.updateDate;
	}

	public void setUpdateDate(Date updateDate) {
		this.updateDate = updateDate;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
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
		if (!(other instanceof MbrCodeUpdate))
			return false;
		MbrCodeUpdate castOther = (MbrCodeUpdate) other;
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
