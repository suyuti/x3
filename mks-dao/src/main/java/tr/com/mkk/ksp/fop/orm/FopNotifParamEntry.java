package tr.com.mkk.ksp.fop.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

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
@Table(name = "FOP_NOTIF_PARAM_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class FopNotifParamEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "ENT_MSG_ID_OID")
	private String entMsgIdOid;

	@Column(name = "ACC_CANC_MSG_ID_OID")
	private String appCancMsgIdOid;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "MT548")
	private String mt548;

	@Column(name = "MT564")
	private String mt564;

	@Column(name = "MT567")
	private String mt567;

	@Column(name = "MT578")
	private String mt578;

	@Column(name = "MT535")
	private String mt535;

	@Column(name = "MT544_MT546")
	private String mt544mt546;

	@Column(name = "MT545_MT547")
	private String mt545mt547;

	@Column(name = "MT548_INSIDE_OP")
	private String mt548insideOp;

	@Column(name = "MT578_INSIDE_OP")
	private String mt578insideOp;

	@Column(name = "MT544_546_INSIDE_OP")
	private String mt544mt546insideOp;

	@Column(name = "USER_AUTH_FLAG")
	private String userAuthFlag;

	@Column(name = "FOP_NOTIF_PARAM_OID")
	private String fopNotifParamOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public FopNotifParamEntry(String opStat, String entMsgIdOid, String appCancMsgIdOid, String mbrIdOid, String mt548, String mt564, String mt578,
	        String mt544mt546, String mt535, String mt548insideOp, String mt578insideOp, String mt544mt546insideOp, String userAuthFlag,
	        String fopNotifParamOid, String recordStatus) {
		this.opStat = opStat;
		this.entMsgIdOid = entMsgIdOid;
		this.appCancMsgIdOid = appCancMsgIdOid;
		this.mbrIdOid = mbrIdOid;
		this.mt548 = mt548;
		this.mt564 = mt564;
		this.mt578 = mt578;
		this.mt535 = mt535;
		this.mt544mt546 = mt544mt546;
		this.mt548insideOp = mt548insideOp;
		this.mt578insideOp = mt578insideOp;
		this.mt544mt546insideOp = mt544mt546insideOp;
		this.userAuthFlag = userAuthFlag;
		this.fopNotifParamOid = fopNotifParamOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public FopNotifParamEntry() {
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

	public String getEntMsgIdOid() {
		return this.entMsgIdOid;
	}

	public void setEntMsgIdOid(String entMsgIdOid) {
		this.entMsgIdOid = entMsgIdOid;
	}

	public String getAppCancMsgIdOid() {
		return this.appCancMsgIdOid;
	}

	public void setAppCancMsgIdOid(String appCancMsgIdOid) {
		this.appCancMsgIdOid = appCancMsgIdOid;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getMt548() {
		return this.mt548;
	}

	public void setMt548(String mt548) {
		this.mt548 = mt548;
	}

	public String getMt564() {
		return this.mt564;
	}

	public void setMt564(String mt564) {
		this.mt564 = mt564;
	}

	public String getMt578() {
		return this.mt578;
	}

	public void setMt578(String mt578) {
		this.mt578 = mt578;
	}

	public String getMt544mt546() {
		return this.mt544mt546;
	}

	public void setMt544mt546(String mt544mt546) {
		this.mt544mt546 = mt544mt546;
	}

	public String getMt545mt547() {
		return mt545mt547;
	}

	public void setMt545mt547(String mt545mt547) {
		this.mt545mt547 = mt545mt547;
	}

	public String getMt548insideOp() {
		return this.mt548insideOp;
	}

	public void setMt548insideOp(String mt548insideOp) {
		this.mt548insideOp = mt548insideOp;
	}

	public String getMt578insideOp() {
		return this.mt578insideOp;
	}

	public void setMt578insideOp(String mt578insideOp) {
		this.mt578insideOp = mt578insideOp;
	}

	public String getMt544mt546insideOp() {
		return this.mt544mt546insideOp;
	}

	public void setMt544mt546insideOp(String mt544mt546insideOp) {
		this.mt544mt546insideOp = mt544mt546insideOp;
	}

	public void setMt567(String mt567) {
		this.mt567 = mt567;
	}

	public String getMt567() {
		return mt567;
	}

	public String getUserAuthFlag() {
		return this.userAuthFlag;
	}

	public void setUserAuthFlag(String userAuthFlag) {
		this.userAuthFlag = userAuthFlag;
	}

	public String getFopNotifParamOid() {
		return this.fopNotifParamOid;
	}

	public void setFopNotifParamOid(String fopNotifParamOid) {
		this.fopNotifParamOid = fopNotifParamOid;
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

	public String getMt535() {
		return mt535;
	}

	public void setMt535(String mt535) {
		this.mt535 = mt535;
	}

	public boolean equals(Object other) {
		if (!(other instanceof FopNotifParamEntry))
			return false;
		FopNotifParamEntry castOther = (FopNotifParamEntry) other;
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
