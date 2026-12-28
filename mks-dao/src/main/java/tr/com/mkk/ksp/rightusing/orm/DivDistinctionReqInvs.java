package tr.com.mkk.ksp.rightusing.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "DIV_DISTINCTION_REQ_INVS")
@Where(clause = "RECORD_STATUS='A'")
public class DivDistinctionReqInvs implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "DIST_SEC_RIGHT_USERS_OID")
	private String distSecRightUsersOid;

	@Column(name = "NET_SEC_RIGHT_USERS_OID")
	private String netSecRightUsersOid;

	@Column(name = "REGISTRY_NO")
	private String registryNo;

	@Column(name = "ADRESS")
	private String address;

	@Column(name = "COUNTRY_CODE_OID")
	private String countryCodeOid;

	@Column(name = "PERM_AGENT_TITLE")
	private String permAgentTitle;

	@Column(name = "TAX_DEPT")
	private String taxDept;

	@Column(name = "TAX_NO")
	private String taxNo;

	@Column(name = "TITLE")
	private String title;

	@Column(name = "REASON_EXPLANATION")
	private String reasonExplanation;

	@Column(name = "STOPAGE_RATIO")
	private BigDecimal stopageRatio;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "AP_FLAG")
	private String apFlag;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "REQUEST_REASON")
	private String requestReason;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public DivDistinctionReqInvs() {
		super();
	}

	public DivDistinctionReqInvs(String objid, String distSecRightUsersOid, String netSecRightUsersOid, String registryNo, String address,
	        String countryCodeOid, String permAgentTitle, String taxDept, String taxNo, String title, BigDecimal stopageRatio, String opStat,
	        String apFlag, String msgIdOid, String requestReason, String recordStatus) {
		this.objid = objid;
		this.distSecRightUsersOid = distSecRightUsersOid;
		this.netSecRightUsersOid = netSecRightUsersOid;
		this.registryNo = registryNo;
		this.address = address;
		this.countryCodeOid = countryCodeOid;
		this.permAgentTitle = permAgentTitle;
		this.taxDept = taxDept;
		this.taxNo = taxNo;
		this.title = title;
		this.stopageRatio = stopageRatio;
		this.opStat = opStat;
		this.apFlag = apFlag;
		this.msgIdOid = msgIdOid;
		this.requestReason = requestReason;
		this.recordStatus = recordStatus;
	}

	public String getDistSecRightUsersOid() {
		return distSecRightUsersOid;
	}

	public void setDistSecRightUsersOid(String distSecRightUsersOid) {
		this.distSecRightUsersOid = distSecRightUsersOid;
	}

	public String getNetSecRightUsersOid() {
		return netSecRightUsersOid;
	}

	public void setNetSecRightUsersOid(String netSecRightUsersOid) {
		this.netSecRightUsersOid = netSecRightUsersOid;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getApFlag() {
		return apFlag;
	}

	public void setApFlag(String apFlag) {
		this.apFlag = apFlag;
	}

	public String getCountryCodeOid() {
		return countryCodeOid;
	}

	public void setCountryCodeOid(String countryCodeOid) {
		this.countryCodeOid = countryCodeOid;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getPermAgentTitle() {
		return permAgentTitle;
	}

	public void setPermAgentTitle(String permAgentTitle) {
		this.permAgentTitle = permAgentTitle;
	}

	public String getReasonExplanation() {
		return reasonExplanation;
	}

	public void setReasonExplanation(String reasonExplanation) {
		this.reasonExplanation = reasonExplanation;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getRegistryNo() {
		return registryNo;
	}

	public void setRegistryNo(String registryNo) {
		this.registryNo = registryNo;
	}

	public String getRequestReason() {
		return requestReason;
	}

	public void setRequestReason(String requestReason) {
		this.requestReason = requestReason;
	}

	public BigDecimal getStopageRatio() {
		return stopageRatio;
	}

	public void setStopageRatio(BigDecimal stopageRatio) {
		this.stopageRatio = stopageRatio;
	}

	public String getTaxDept() {
		return taxDept;
	}

	public void setTaxDept(String taxDept) {
		this.taxDept = taxDept;
	}

	public String getTaxNo() {
		return taxNo;
	}

	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}
}
