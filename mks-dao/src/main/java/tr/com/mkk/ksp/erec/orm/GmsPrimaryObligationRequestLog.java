package tr.com.mkk.ksp.erec.orm;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.ksp.member.orm.Member;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "GMS_PRIMARY_OBL_REQ_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class GmsPrimaryObligationRequestLog implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "CSD_ACC_ID_OID")
	private String accIdOid;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "INST_OID")
	private String instOid;

	@Column(name = "OP_DATE")
	private Date opDate;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "WITHDRAW")
	private String withDraw;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_ID_OID")
	private Member memberInfo;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "PRIMARY_OBL_REQ_OID")
	private GmsPrimaryObligationRequest requestInfo;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getAccIdOid() {
		return accIdOid;
	}

	public void setAccIdOid(String accIdOid) {
		this.accIdOid = accIdOid;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getInstOid() {
		return instOid;
	}

	public void setInstOid(String instOid) {
		this.instOid = instOid;
	}

	public Date getOpDate() {
		return opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getWithDraw() {
		return withDraw;
	}

	public void setWithDraw(String withDraw) {
		this.withDraw = withDraw;
	}

	public Member getMemberInfo() {
		return memberInfo;
	}

	public void setMemberInfo(Member memberInfo) {
		this.memberInfo = memberInfo;
	}

	public GmsPrimaryObligationRequest getRequestInfo() {
		return requestInfo;
	}

	public void setRequestInfo(GmsPrimaryObligationRequest requestInfo) {
		this.requestInfo = requestInfo;
	}
}