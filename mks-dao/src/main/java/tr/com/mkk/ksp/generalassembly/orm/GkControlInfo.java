package tr.com.mkk.ksp.generalassembly.orm;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "GK_CONTROL_INFOS")
@Where(clause = "RECORD_STATUS='A'")
public class GkControlInfo implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[GK_CONTROL_INFOS] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@NotNull(message = "[GK_CONTROL_INFOS] tablosundaki [GK_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "GK_DATE")
	private Date gkDate;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@NotNull(message = "[GK_CONTROL_INFOS] tablosundaki [APPCAN_MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "APPCAN_MSG_ID_OID")
	private String appCanMsgIdOid;

	@NotNull(message = "[GK_CONTROL_INFOS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public GkControlInfo(String mbrIdOid, Date gkDate, String msgIdOid, String appCanMsgIdOid, String opStat, String recordStatus) {
		this.mbrIdOid = mbrIdOid;
		this.gkDate = gkDate;
		this.msgIdOid = msgIdOid;
		this.appCanMsgIdOid = appCanMsgIdOid;
		this.opStat = opStat;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public GkControlInfo() {
	}

	/** minimal constructor */
	public GkControlInfo(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public Date getGkDate() {
		return this.gkDate;
	}

	public void setGkDate(Date gkDate) {
		this.gkDate = gkDate;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getAppCanMsgIdOid() {
		return appCanMsgIdOid;
	}

	public void setAppCanMsgIdOid(String appCanMsgIdOid) {
		this.appCanMsgIdOid = appCanMsgIdOid;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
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
		if (!(other instanceof GkControlInfo))
			return false;
		GkControlInfo castOther = (GkControlInfo) other;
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
