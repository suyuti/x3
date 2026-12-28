package tr.com.mkk.ksp.account.orm;

import java.math.BigDecimal;
import java.util.Date;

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
@DynamicUpdate
@DynamicInsert
@Table(name = "JOINT_DECLARATIONS")
@Where(clause = "RECORD_STATUS='A'")
public class JointDeclaration implements java.io.Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "REGISTRY_NO_OID")
	private String registryNoOid;

	@Column(name = "FIRST_NAME")
	private String firstName;

	@Column(name = "LAST_NAME")
	private String lastName;

	@Column(name = "TITLE")
	private String title;

	@Column(name = "TCKN")
	private BigDecimal tckn;

	@Column(name = "VKN")
	private String vkn;

	@Column(name = "PROCESS_START_DATE")
	private Date processStartDate;

	@Column(name = "PROCESS_END_DATE")
	private Date processEndDate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "REASON_CODE_OID")
	private String reasonCodeOid;

	@Column(name = "TRANS_REGISTRY_NO")
	private String transRegNo;

	@Column(name = "REGISTRATION_DATE")
	private Date regDate;

	public JointDeclaration() {
	}

	public JointDeclaration(String objid) {
		this.objid = objid;
	}

	public JointDeclaration(String objid, String mbrIdOid,
	        String registryNoOid, String firstName, String lastName,
	        String title, BigDecimal tckn, String vkn, Date processStartDate,
	        Date processEndDate, String recordStatus, String reasonCodeOid,
	        String transRegNo, Date regDate) {
		this.objid = objid;
		this.mbrIdOid = mbrIdOid;
		this.registryNoOid = registryNoOid;
		this.firstName = firstName;
		this.lastName = lastName;
		this.title = title;
		this.tckn = tckn;
		this.vkn = vkn;
		this.processStartDate = processStartDate;
		this.processEndDate = processEndDate;
		this.recordStatus = recordStatus;
		this.reasonCodeOid = reasonCodeOid;
		this.transRegNo = transRegNo;
		this.regDate = regDate;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getReasonCodeOid() {
		return reasonCodeOid;
	}

	public void setReasonCodeOid(String reasonCodeOid) {
		this.reasonCodeOid = reasonCodeOid;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getRegistryNoOid() {
		return this.registryNoOid;
	}

	public void setRegistryNoOid(String registryNoOid) {
		this.registryNoOid = registryNoOid;
	}

	public String getFirstName() {
		return this.firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return this.lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getTitle() {
		return this.title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public BigDecimal getTckn() {
		return this.tckn;
	}

	public void setTckn(BigDecimal tckn) {
		this.tckn = tckn;
	}

	public String getVkn() {
		return this.vkn;
	}

	public void setVkn(String vkn) {
		this.vkn = vkn;
	}

	public Date getProcessStartDate() {
		return this.processStartDate;
	}

	public void setProcessStartDate(Date processStartDate) {
		this.processStartDate = processStartDate;
	}

	public Date getProcessEndDate() {
		return this.processEndDate;
	}

	public void setProcessEndDate(Date processEndDate) {
		this.processEndDate = processEndDate;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getTransRegNo() {
		return transRegNo;
	}

	public void setTransRegNo(String transRegNo) {
		this.transRegNo = transRegNo;
	}

	public Date getRegDate() {
		return regDate;
	}

	public void setRegDate(Date regDate) {
		this.regDate = regDate;
	}

}
