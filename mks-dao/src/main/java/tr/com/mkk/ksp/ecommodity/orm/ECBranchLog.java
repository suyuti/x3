package tr.com.mkk.ksp.ecommodity.orm;

import java.io.Serializable;
import java.math.BigDecimal;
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
@Table(name = "EC_BRANCH_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class ECBranchLog implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[EC_BRANCH_LOGS] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@NotNull(message = "[EC_BRANCH_LOGS] tablosundaki [BRANCH_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "BRANCH_CODE")
	private String branchCode;

	@NotNull(message = "[EC_BRANCH_LOGS] tablosundaki [BRANCH_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "BRANCH_NAME")
	private String branchName;

	@Column(name = "BRANCH_ADDRESS")
	private String branchAddress;

	@Column(name = "BRANCH_COUNTY_CODE_OID")
	private String branchCountyCodeOid;

	@Column(name = "BRANCH_TELNO")
	private String branchTelNo;

	@Column(name = "EMAIL")
	private String branchEmail;

	@Column(name = "BRANCH_AGENT")
	private String branchAgent;

	@NotNull(message = "[EC_BRANCH_LOGS] tablosundaki [BRANCH_OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "BRANCH_OP_STAT")
	private String branchOpStat;

	@Column(name = "CAPACITY")
	private BigDecimal branchCapacity;

	@NotNull(message = "[EC_BRANCH_LOGS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[EC_BRANCH_LOGS] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	@NotNull(message = "[EC_BRANCH_LOGS] tablosundaki [OP_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_DATE")
	private Date opDate;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	@Column(name = "APP_CANC_MSG_ID_OID")
	private String appCancMsgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "AUTH_MBR_ID_OID")
	private String authMbrIdOid;

	@Column(name = "EC_STOCK_OID")
	private String ecStockOid;

	@Column(name = "OP_MBR_USERCODE_OID")
	private String opMbrUserOid;
	
	@Column(name = "TVS_CODE")
	private String tvsCode;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "BRANCH_OID")
	private ECBranch ecBranch;

	/** full constructor */
	public ECBranchLog(String mbrIdOid, String branchCode, String branchName, String branchAddress, String branchCountyCodeOid, String branchTelNo,
	        String branchEmail, String branchAgent, String branchOpStat, String opStat, String opType, Date opDate, String entryMsgIdOid,
	        String appCancMsgIdOid, String recordStatus, tr.com.mkk.ksp.ecommodity.orm.ECBranch ecBranch, String authMbrIdOid,
	        String ecStockOid, String opMbrUserOid) {
		this.mbrIdOid = mbrIdOid;
		this.branchCode = branchCode;
		this.branchName = branchName;
		this.branchAddress = branchAddress;
		this.branchCountyCodeOid = branchCountyCodeOid;
		this.branchTelNo = branchTelNo;
		this.branchEmail = branchEmail;
		this.branchAgent = branchAgent;
		this.branchOpStat = branchOpStat;
		this.opStat = opStat;
		this.opType = opType;
		this.opDate = opDate;
		this.entryMsgIdOid = entryMsgIdOid;
		this.appCancMsgIdOid = appCancMsgIdOid;
		this.recordStatus = recordStatus;
		this.ecBranch = ecBranch;
		this.authMbrIdOid = authMbrIdOid;
		this.ecStockOid = ecStockOid;
		this.opMbrUserOid = opMbrUserOid;
	}

	/** default constructor */
	public ECBranchLog() {
	}

	/** minimal constructor */
	public ECBranchLog(String mbrIdOid, String branchCode, String branchName, String branchOpStat, String opStat, String opType, Date opDate) {
		this.mbrIdOid = mbrIdOid;
		this.branchCode = branchCode;
		this.branchName = branchName;
		this.branchOpStat = branchOpStat;
		this.opStat = opStat;
		this.opType = opType;
		this.opDate = opDate;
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

	public String getBranchCode() {
		return this.branchCode;
	}

	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	public String getBranchName() {
		return this.branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public String getBranchAddress() {
		return this.branchAddress;
	}

	public void setBranchAddress(String branchAddress) {
		this.branchAddress = branchAddress;
	}

	public String getBranchCountyCodeOid() {
		return this.branchCountyCodeOid;
	}

	public void setBranchCountyCodeOid(String branchCountyCodeOid) {
		this.branchCountyCodeOid = branchCountyCodeOid;
	}

	public String getBranchTelNo() {
		return this.branchTelNo;
	}

	public void setBranchTelNo(String branchTelNo) {
		this.branchTelNo = branchTelNo;
	}

	public String getBranchEmail() {
		return this.branchEmail;
	}

	public void setBranchEmail(String branchEmail) {
		this.branchEmail = branchEmail;
	}

	public String getBranchAgent() {
		return this.branchAgent;
	}

	public void setBranchAgent(String branchAgent) {
		this.branchAgent = branchAgent;
	}

	public String getBranchOpStat() {
		return this.branchOpStat;
	}

	public void setBranchOpStat(String branchOpStat) {
		this.branchOpStat = branchOpStat;
	}

	public BigDecimal getBranchCapacity() {
		return branchCapacity;
	}

	public void setBranchCapacity(BigDecimal branchCapacity) {
		this.branchCapacity = branchCapacity;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getOpType() {
		return this.opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public Date getOpDate() {
		return this.opDate;
	}

	public void setOpDate(Date opDate) {
		this.opDate = opDate;
	}

	public String getEntryMsgIdOid() {
		return this.entryMsgIdOid;
	}

	public void setEntryMsgIdOid(String entryMsgIdOid) {
		this.entryMsgIdOid = entryMsgIdOid;
	}

	public String getAppCancMsgIdOid() {
		return this.appCancMsgIdOid;
	}

	public void setAppCancMsgIdOid(String appCancMsgIdOid) {
		this.appCancMsgIdOid = appCancMsgIdOid;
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

	public String getEcStockOid() {
		return ecStockOid;
	}

	public void setEcStockOid(String ecStockOid) {
		this.ecStockOid = ecStockOid;
	}

	public String getAuthMbrIdOid() {
		return this.authMbrIdOid;
	}

	public void setAuthMbrIdOid(String authMbrIdOid) {
		this.authMbrIdOid = authMbrIdOid;
	}

	public String getTvsCode() {
		return tvsCode;
	}

	public void setTvsCode(String tvsCode) {
		this.tvsCode = tvsCode;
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
		if (!(other instanceof ECBranchLog))
			return false;
		ECBranchLog castOther = (ECBranchLog) other;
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
