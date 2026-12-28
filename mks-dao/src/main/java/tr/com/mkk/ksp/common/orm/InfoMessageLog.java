package tr.com.mkk.ksp.common.orm;

import java.io.Serializable;
import java.util.Date;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "INFO_MESSAGE_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class InfoMessageLog implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[INFO_MESSAGE_LOGS] tablosundaki [MBR_USERCODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_USERCODE_OID")
	private String mbrUsercodeOid;

	@Column(name = "READ_DATE")
	private Date readDate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "INFO_MESSAGE_OID")
	private InfoMessage infoMessage;

	/** full constructor */
	public InfoMessageLog(String mbrUsercodeOid, tr.com.mkk.ksp.common.orm.InfoMessage infoMessage, Date readDate,
	        String recordStatus) {

		this.mbrUsercodeOid = mbrUsercodeOid;
		this.infoMessage = infoMessage;
		this.readDate = readDate;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public InfoMessageLog() {
	}

	/**
	 * @return Returns the infoMessage.
	 */
	public tr.com.mkk.ksp.common.orm.InfoMessage getInfoMessage() {
		return infoMessage;
	}

	/**
	 * @param infoMessage The infoMessage to set.
	 */
	public void setInfoMessage(tr.com.mkk.ksp.common.orm.InfoMessage infoMessage) {
		this.infoMessage = infoMessage;
	}

	/**
	 * @return Returns the mbrUsercodeOid.
	 */
	public String getMbrUsercodeOid() {
		return mbrUsercodeOid;
	}

	/**
	 * @param mbrUsercodeOid The mbrUsercodeOid to set.
	 */
	public void setMbrUsercodeOid(String mbrUsercodeOid) {
		this.mbrUsercodeOid = mbrUsercodeOid;
	}

	/**
	 * @return Returns the objid.
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @param objid The objid to set.
	 */
	public void setObjid(String objid) {
		this.objid = objid;
	}

	/**
	 * @return Returns the readDate.
	 */
	public Date getReadDate() {
		return readDate;
	}

	/**
	 * @param readDate The readDate to set.
	 */
	public void setReadDate(Date readDate) {
		this.readDate = readDate;
	}

	/**
	 * @return Returns the recordStatus.
	 */
	public String getRecordStatus() {
		return recordStatus;
	}

	/**
	 * @param recordStatus The recordStatus to set.
	 */
	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof InfoMessageLog))
			return false;
		InfoMessageLog castOther = (InfoMessageLog) other;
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
