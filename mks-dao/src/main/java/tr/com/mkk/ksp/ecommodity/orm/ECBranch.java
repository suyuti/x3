package tr.com.mkk.ksp.ecommodity.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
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
@Table(name = "EC_BRANCHES")
@Where(clause = "RECORD_STATUS='A'")
public class ECBranch implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[EC_BRANCHES] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "AUTH_MBR_ID_OID")
	private String authMbrIdOid;

	@Column(name = "EC_STOCK_OID")
	private String ecStockOid;

	@NotNull(message = "[EC_BRANCHES] tablosundaki [BRANCH_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "BRANCH_CODE")
	private String branchCode;

	@NotNull(message = "[EC_BRANCHES] tablosundaki [BRANCH_NAME] kolonu zorunlu bir alandır.")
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

	@NotNull(message = "[EC_BRANCHES] tablosundaki [BRANCH_OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "BRANCH_OP_STAT")
	private String branchOpStat;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "CAPACITY")
	private BigDecimal branchCapacity;
	
	@Column(name = "TVS_CODE")
	private String tvsCode;

	@Column(name = "MINISTRY_BRANCH_CODE")
	private String ministryBranchCode;

	@OneToMany(mappedBy = "branch", fetch = FetchType.LAZY)
	@Fetch(FetchMode.JOIN)
	@Where(clause = "RECORD_STATUS='A' and OP_STAT = 'ON'")
	private Set<ECBranchCpcity> ecBranchCpcity;
	
	/** default constructor */
	public ECBranch()  {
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

	public BigDecimal getBranchCapacity() {
		return branchCapacity;
	}

	public void setBranchCapacity(BigDecimal branchCapacity) {
		this.branchCapacity = branchCapacity;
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

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public Set<ECBranchCpcity> getEcBranchCpcity() {
		return this.ecBranchCpcity;
	}

	public void setEcBranchCpcity(Set<ECBranchCpcity> ecBranchCpcity) {
		this.ecBranchCpcity = ecBranchCpcity;
	}

	public String getAuthMbrIdOid() {
		return this.authMbrIdOid;
	}

	public void setAuthMbrIdOid(String authMbrIdOid) {
		this.authMbrIdOid = authMbrIdOid;
	}

	public String getEcStockOid() {
		return ecStockOid;
	}

	public void setEcStockOid(String ecStockOid) {
		this.ecStockOid = ecStockOid;
	}
	
	public String getTvsCode() {
		return tvsCode;
	}

	public void setMinistryBranchCode(String ministryBranchCode) {
		this.ministryBranchCode = ministryBranchCode;
	}

	public String getMinistryBranchCode() {
		return ministryBranchCode;
	}

	public void setTvsCode(String tvsCode) {
		this.tvsCode = tvsCode;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ECBranch))
			return false;
		ECBranch castOther = (ECBranch) other;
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
