package tr.com.mkk.ksp.rightusing.orm;

import java.io.Serializable;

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
@Table(name = "SEC_RU_JOINT_INFOS")
@Where(clause = "RECORD_STATUS='A'")
public class RuJointInfo implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	@Column(name = "APP_CAN_MSG_ID_OID")
	private String appCanMsgIdOid;

	@Column(name = "DEL_MSG_ID_OID")
	private String delMsgIdOid;

	@Column(name = "ACC_ID_OID")
	private String accIdOid;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "SUB_ACC_ID_OID")
	private String subAccOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "SEC_RU_INFOS_OID")
	private RightUsingInfo ruInfo;

	/** full constructor */
	public RuJointInfo(String opStat, String entryMsgIdOid, String appCanMsgIdOid, String delMsgIdOid, String accIdOid, String addDefCodeOid,
	        String mbrIdOid, String subAccOid, String recordStatus, tr.com.mkk.ksp.rightusing.orm.RightUsingInfo ruInfo) {
		this.opStat = opStat;
		this.entryMsgIdOid = entryMsgIdOid;
		this.appCanMsgIdOid = appCanMsgIdOid;
		this.delMsgIdOid = delMsgIdOid;
		this.accIdOid = accIdOid;
		this.addDefCodeOid = addDefCodeOid;
		this.mbrIdOid = mbrIdOid;
		this.subAccOid = subAccOid;
		this.recordStatus = recordStatus;
		this.ruInfo = ruInfo;
	}

	/** default constructor */
	public RuJointInfo() {
	}

	/** minimal constructor */
	public RuJointInfo(tr.com.mkk.ksp.rightusing.orm.RightUsingInfo ruInfo) {
		this.ruInfo = ruInfo;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getEntryMsgIdOid() {
		return this.entryMsgIdOid;
	}

	public void setEntryMsgIdOid(String entryMsgIdOid) {
		this.entryMsgIdOid = entryMsgIdOid;
	}

	public String getAppCanMsgIdOid() {
		return this.appCanMsgIdOid;
	}

	public void setAppCanMsgIdOid(String appCanMsgIdOid) {
		this.appCanMsgIdOid = appCanMsgIdOid;
	}

	public String getDelMsgIdOid() {
		return this.delMsgIdOid;
	}

	public void setDelMsgIdOid(String delMsgIdOid) {
		this.delMsgIdOid = delMsgIdOid;
	}

	public String getAccIdOid() {
		return this.accIdOid;
	}

	public void setAccIdOid(String accIdOid) {
		this.accIdOid = accIdOid;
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

	public String getSubAccOid() {
		return this.subAccOid;
	}

	public void setSubAccOid(String subAccOid) {
		this.subAccOid = subAccOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.rightusing.orm.RightUsingInfo getRuInfo() {
		return this.ruInfo;
	}

	public void setRuInfo(tr.com.mkk.ksp.rightusing.orm.RightUsingInfo ruInfo) {
		this.ruInfo = ruInfo;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof RuJointInfo))
			return false;
		RuJointInfo castOther = (RuJointInfo) other;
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
