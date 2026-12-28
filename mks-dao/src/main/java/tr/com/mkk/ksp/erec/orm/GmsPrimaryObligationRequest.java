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
import tr.com.mkk.ksp.securities.orm.IsinsMic;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "GMS_PRIMARY_OBL_REQS")
@Where(clause = "RECORD_STATUS='A'")
public class GmsPrimaryObligationRequest implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "CSD_ACC_ID_OID")
	private String accIdOid;

	@Column(name = "REQUEST_DATE")
	private Date requestDate;

	@Column(name = "OP_DATE")
	private Date opDate;

	@Column(name = "OP_STAT")
	private String opStat;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_ID_OID")
	private Member memberInfo;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ISIN_MIC_OID")
	private IsinsMic isinMicInfo;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "FLAT_DESC_OID")
	private GmsFlatDescription flatInfo;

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

	public Date getRequestDate() {
		return requestDate;
	}

	public void setRequestDate(Date requestDate) {
		this.requestDate = requestDate;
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

	public Member getMemberInfo() {
		return memberInfo;
	}

	public void setMemberInfo(Member memberInfo) {
		this.memberInfo = memberInfo;
	}

	public IsinsMic getIsinMicInfo() {
		return isinMicInfo;
	}

	public void setIsinMicInfo(IsinsMic isinMicInfo) {
		this.isinMicInfo = isinMicInfo;
	}

	public GmsFlatDescription getFlatInfo() {
		return flatInfo;
	}

	public void setFlatInfo(GmsFlatDescription flatInfo) {
		this.flatInfo = flatInfo;
	}

}