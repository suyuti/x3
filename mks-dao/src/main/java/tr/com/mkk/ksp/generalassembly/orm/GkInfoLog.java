package tr.com.mkk.ksp.generalassembly.orm;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "GK_INFO_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class GkInfoLog implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "OLD_VALUE")
	private String oldValue;

	@Column(name = "NEW_VALUE")
	private String newValue;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "REC_DATE")
	private Date recDate;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "UPDATED_FIELD_OID")
	private GkInfoLogFieldMapping updatedField;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "GK_INFO_OID")
	private GkInfo gkInfo;

	/** full constructor */
	public GkInfoLog(GkInfoLogFieldMapping updatedFieldOid, String oldValue, String newValue, String recordStatus, GkInfo gkInfo) {
		this.updatedField = updatedFieldOid;
		this.oldValue = oldValue;
		this.newValue = newValue;
		this.gkInfo = gkInfo;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public GkInfoLog() {
	}

	/** minimal constructor */
	public GkInfoLog(GkInfo gkInfo, GkInfoLogFieldMapping updatedFieldOid) {
		this.gkInfo = gkInfo;
		this.updatedField = updatedFieldOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public GkInfoLogFieldMapping getUpdatedField() {
		return this.updatedField;
	}

	public void setUpdatedField(GkInfoLogFieldMapping updatedFieldOid) {
		this.updatedField = updatedFieldOid;
	}

	public String getOldValue() {
		return this.oldValue;
	}

	public void setOldValue(String oldValue) {
		this.oldValue = oldValue;
	}

	public String getNewValue() {
		return this.newValue;
	}

	public void setNewValue(String newValue) {
		this.newValue = newValue;
	}

	public Date getRecDate() {
		return this.recDate;
	}

	public void setRecDate(Date recDate) {
		this.recDate = recDate;
	}

	public tr.com.mkk.ksp.generalassembly.orm.GkInfo getGkInfo() {
		return this.gkInfo;
	}

	public void setGkInfo(tr.com.mkk.ksp.generalassembly.orm.GkInfo gkInfo) {
		this.gkInfo = gkInfo;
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
		if (!(other instanceof GkInfoLog))
			return false;
		GkInfoLog castOther = (GkInfoLog) other;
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
}
