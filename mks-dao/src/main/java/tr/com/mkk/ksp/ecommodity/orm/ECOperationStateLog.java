package tr.com.mkk.ksp.ecommodity.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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

import tr.com.mkk.ksp.common.orm.Message;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "EC_OPERATION_STATE_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class ECOperationStateLog implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[EC_OPERATION_STATE_LOGS] tablosundaki [OLD_OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OLD_OP_STAT")
	private String oldOpStat;

	@NotNull(message = "[EC_OPERATION_STATE_LOGS] tablosundaki [NEW_OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "NEW_OP_STAT")
	private String newOpStat;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "EC_OP_ENTRY_OID")
	private ECOperationEntry ecOperationEntry;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MSG_ID_OID")
	private Message message;

	/** full constructor */
	public ECOperationStateLog(String oldOpStat, String newOpStat, String recordStatus,
	        tr.com.mkk.ksp.ecommodity.orm.ECOperationEntry ecOperationEntry, Message message) {
		this.oldOpStat = oldOpStat;
		this.newOpStat = newOpStat;
		this.recordStatus = recordStatus;
		this.ecOperationEntry = ecOperationEntry;
		this.message = message;
	}

	/** default constructor */
	public ECOperationStateLog() {
	}

	/** minimal constructor */
	public ECOperationStateLog(tr.com.mkk.ksp.ecommodity.orm.ECOperationEntry ecOperationEntry, Message message) {
		this.ecOperationEntry = ecOperationEntry;
		this.message = message;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getOldOpStat() {
		return this.oldOpStat;
	}

	public void setOldOpStat(String oldOpStat) {
		this.oldOpStat = oldOpStat;
	}

	public String getNewOpStat() {
		return this.newOpStat;
	}

	public void setNewOpStat(String newOpStat) {
		this.newOpStat = newOpStat;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.ecommodity.orm.ECOperationEntry getEcOperationEntry() {
		return this.ecOperationEntry;
	}

	public void setEcOperationEntry(tr.com.mkk.ksp.ecommodity.orm.ECOperationEntry ecOperationEntry) {
		this.ecOperationEntry = ecOperationEntry;
	}

	public Message getMessage() {
		return this.message;
	}

	public void setMessage(Message message) {
		this.message = message;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ECOperationStateLog))
			return false;
		ECOperationStateLog castOther = (ECOperationStateLog) other;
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
