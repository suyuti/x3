package tr.com.mkk.ksp.edistress.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "EHACIZ_ENT_SGK.ENT_HACIZ_CVP_HESAP_BIL")
@Where(clause = "RECORD_STATUS='A'")
public class ESGKDistressResponseAccount implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	@Column(name = "OID")
	private String objid;

	/** persistent field */
	@Column(name = "HACIZ_CEVAP_OID")
	@NotNull(message = "[EHACIZ_ENT_SGK.ENT_HACIZ_CVP_HESAP_BIL] tablosundaki [HACIZ_CEVAP_OID] kolonu zorunlu bir alandır.")
	private String distressResponseOid;

	/** nullable persistent field */
	@Column(name = "HESAP_NO")
	private String accountNo;

	/** nullable persistent field */
	@Column(name = "TUR_KODU")
	private String secClass;

	/** nullable persistent field */
	@Column(name = "KIYMET_UYE_KOD")
	private String mbrId;

	/** nullable persistent field */
	@Column(name = "KIYMET_KOD")
	private String isin;

	/** nullable persistent field */
	@Column(name = "KIYMET_TUR")
	private String secType;

	/** nullable persistent field */
	@Column(name = "KIYMET_ALT_HESAP")
	private String subAccount;

	/** nullable persistent field */
	@Column(name = "KIYMET_EK_TANIM")
	private String addDefCode;

	/** nullable persistent field */
	@Column(name = "BLOKE_TUTAR_TRY")
	private BigDecimal blockAmount;

	/** nullable persistent field */
	@Column(name = "KIYMET_MIKTAR")
	private BigDecimal isinAmount;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "SUBE_KOD")
	private String branchCode;

	@Column(name = "SUBE_AD")
	private String branchName;

	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	@Column(name = "HESAP_ID")
	private String accountId;
	
	public ESGKDistressResponseAccount(String distressResponseOid, String accountNo, String secClass, String mbrId, String isin, String secType,
	        String subAccount, String addDefCode, BigDecimal blockAmount, BigDecimal isinAmount, String recordStatus, String branchCode,
	        String branchName, String accountId) {
		this.distressResponseOid = distressResponseOid;
		this.accountNo = accountNo;
		this.secClass = secClass;
		this.mbrId = mbrId;
		this.isin = isin;
		this.secType = secType;
		this.subAccount = subAccount;
		this.addDefCode = addDefCode;
		this.blockAmount = blockAmount;
		this.isinAmount = isinAmount;
		this.recordStatus = recordStatus;
		this.branchCode = branchCode;
		this.branchName = branchName;
		this.accountId = accountId;
	}

	/** default constructor */
	public ESGKDistressResponseAccount() {
	}

	/** minimal constructor */
	public ESGKDistressResponseAccount(String distressResponseOid) {
		this.distressResponseOid = distressResponseOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getDistressResponseOid() {
		return this.distressResponseOid;
	}

	public void setDistressResponseOid(String distressResponseOid) {
		this.distressResponseOid = distressResponseOid;
	}

	public String getAccountNo() {
		return this.accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public String getSecClass() {
		return this.secClass;
	}

	public void setSecClass(String secClass) {
		this.secClass = secClass;
	}

	public String getMbrId() {
		return this.mbrId;
	}

	public void setMbrId(String mbrId) {
		this.mbrId = mbrId;
	}

	public String getIsin() {
		return this.isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public String getSecType() {
		return this.secType;
	}

	public void setSecType(String secType) {
		this.secType = secType;
	}

	public String getSubAccount() {
		return this.subAccount;
	}

	public void setSubAccount(String subAccount) {
		this.subAccount = subAccount;
	}

	public String getAddDefCode() {
		return this.addDefCode;
	}

	public void setAddDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
	}

	public BigDecimal getBlockAmount() {
		return this.blockAmount;
	}

	public void setBlockAmount(BigDecimal blockAmount) {
		this.blockAmount = blockAmount;
	}

	public BigDecimal getIsinAmount() {
		return this.isinAmount;
	}

	public void setIsinAmount(BigDecimal isinAmount) {
		this.isinAmount = isinAmount;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getBranchCode() {
		return branchCode;
	}

	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}
	
	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ESGKDistressResponseAccount))
			return false;
		ESGKDistressResponseAccount castOther = (ESGKDistressResponseAccount) other;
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
