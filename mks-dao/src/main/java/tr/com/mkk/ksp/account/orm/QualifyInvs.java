package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.ksp.member.orm.Member;

@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "QUALIFY_INVS")
@Where(clause = "RECORD_STATUS='A'")
public class QualifyInvs implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_ID_OID")
	private Member member;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.SELECT)
	@JoinColumn(name = "CSD_ACC_ID_OID")
	private Account account;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REG_NO_OID")
	private Investor investor;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgId;

	@Column(name = "DELETE_MSG_ID_OID")
	private String deleteMsgId;

	@Column(name = "APPROVE_MSG_ID_OID")
	private String approveMsgId;

	@Column(name = "ACCEPT_DELETE_MSG_ID_OID")
	private String deleteApproveMsgId;

	@NotNull(message = "[QUALIFY_INVS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String statusCode;

	/** persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "QUALIFICATION_STAT")
	private String qualificationStat;
	
	@Column(name = "DELETE_CSD_ACC_OID")
	private String deleteCsdAccOid;
	
	@Column(name = "DELETE_MBR_ID_OID")
	private String deleteMbrIdOid;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getEntryMsgId() {
		return entryMsgId;
	}

	public void setEntryMsgId(String entryMsgId) {
		this.entryMsgId = entryMsgId;
	}

	public String getDeleteMsgId() {
		return deleteMsgId;
	}

	public void setDeleteMsgId(String deleteMsgId) {
		this.deleteMsgId = deleteMsgId;
	}

	public String getApproveMsgId() {
		return approveMsgId;
	}

	public void setApproveMsgId(String approveMsgId) {
		this.approveMsgId = approveMsgId;
	}

	public String getDeleteApproveMsgId() {
		return deleteApproveMsgId;
	}

	public void setDeleteApproveMsgId(String deleteApproveMsgId) {
		this.deleteApproveMsgId = deleteApproveMsgId;
	}

	public String getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public Investor getInvestor() {
		return investor;
	}

	public void setInvestor(Investor investor) {
		this.investor = investor;
	}

	public Member getMember() {
		return member;
	}

	public void setMember(Member member) {
		this.member = member;
	}

	public Account getAccount() {
		return account;
	}

	public void setAccount(Account account) {
		this.account = account;
	}

	public String getQualificationStat() {
		return qualificationStat;
	}

	public void setQualificationStat(String qualificationStat) {
		this.qualificationStat = qualificationStat;
	}

	public String getDeleteCsdAccOid() {
		return deleteCsdAccOid;
	}

	public void setDeleteCsdAccOid(String deleteCsdAccOid) {
		this.deleteCsdAccOid = deleteCsdAccOid;
	}

	public String getDeleteMbrIdOid() {
		return deleteMbrIdOid;
	}

	public void setDeleteMbrIdOid(String deleteMbrIdOid) {
		this.deleteMbrIdOid = deleteMbrIdOid;
	}
	
}
