package tr.com.mkk.ksp.ecommodity.orm;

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

import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "EC_BRANCH_USER_AUTH")
@Where(clause = "RECORD_STATUS='A'")
public class ECBranchUserAuth implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "OP_MBR_USERCODE_OID")
	private String opMbrUserOid;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_USER_OID")
	private MbrUser mbrUser;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MSG_FUNCTION_OID")
	private MsgFunction msgFunc;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "BRANCH_OID")
	private ECBranch ecBranch;

	/** full constructor */
	public ECBranchUserAuth(String recordStatus, MbrUser mbrUser, MsgFunction msgFunc,
	        tr.com.mkk.ksp.ecommodity.orm.ECBranch ecBranch, String opMbrUserOid, String opStat) {
		this.recordStatus = recordStatus;
		this.mbrUser = mbrUser;
		this.msgFunc = msgFunc;
		this.ecBranch = ecBranch;
		this.opMbrUserOid = opMbrUserOid;
		this.opStat = opStat;
	}

	/** default constructor */
	public ECBranchUserAuth() {
	}

	/** minimal constructor */
	public ECBranchUserAuth(MbrUser mbrUser, tr.com.mkk.ksp.ecommodity.orm.ECBranch ecBranch) {
		this.mbrUser = mbrUser;
		this.ecBranch = ecBranch;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getOpMbrUserOid() {
		return this.opMbrUserOid;
	}

	public void setOpMbrUserOid(String opMbrUserOid) {
		this.opMbrUserOid = opMbrUserOid;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public MbrUser getMbrUser() {
		return this.mbrUser;
	}

	public void setMbrUser(MbrUser mbrUser) {
		this.mbrUser = mbrUser;
	}

	public MsgFunction getMsgFunc() {
		return this.msgFunc;
	}

	public void setMsgFunc(MsgFunction msgFunc) {
		this.msgFunc = msgFunc;
	}

	public tr.com.mkk.ksp.ecommodity.orm.ECBranch getEcBranch() {
		return this.ecBranch;
	}

	public void setEcBranch(tr.com.mkk.ksp.ecommodity.orm.ECBranch ecBranch) {
		this.ecBranch = ecBranch;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ECBranchUserAuth))
			return false;
		ECBranchUserAuth castOther = (ECBranchUserAuth) other;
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
