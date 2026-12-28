package tr.com.mkk.ksp.rightusing.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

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
@Table(name = "SEC_RIGHT_CANDIDATES")
@Where(clause = "RECORD_STATUS='A'")
public class RightUserCandidate implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "RU_INFOS_OID")
	private String ruInfoOid;

	@Column(name = "RU_DATE")
	private Date ruDate;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "CSD_ACC_ID_OID")
	private String csdAccIdOid;

	@Column(name = "SUB_ACC_CODE_OID")
	private String subAccIdOid;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@Column(name = "BALANCE")
	private BigDecimal balance;
	
	@Column(name = "BALANCE_OID")
	private String balanceOid;

	@Column(name = "PL_LIST_OID")
	private String plListOid;

	@Column(name = "DIST_LIST_OID")
	private String distListOid;

	@Column(name = "USUFRUCTARY_MBR_ID_OID")
	private String usufructaryMbrIdOid;

	@Column(name = "USUFRUCTARY_ACC_ID_OID")
	private String usufructaryCsdAccIdOid;
	
	@Column(name = "ERROR_CODE_OID")
	private String errorCodeOid;

	@Column(name = "PACKAGE_ID")
	private String packageId;

	@Column(name = "RU_TYPE")
	private String ruType;

	@Column(name = "OP_STAT")
	private String opStat;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRuInfoOid() {
		return ruInfoOid;
	}

	public void setRuInfoOid(String ruInfoOid) {
		this.ruInfoOid = ruInfoOid;
	}

	public String getPackageId() {
		return packageId;
	}

	public void setPackageId(String packageId) {
		this.packageId = packageId;
	}

	public Date getRuDate() {
		return ruDate;
	}

	public void setRuDate(Date ruDate) {
		this.ruDate = ruDate;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getCsdAccIdOid() {
		return csdAccIdOid;
	}

	public void setCsdAccIdOid(String csdAccIdOid) {
		this.csdAccIdOid = csdAccIdOid;
	}

	public String getSubAccIdOid() {
		return subAccIdOid;
	}

	public void setSubAccIdOid(String subAccIdOid) {
		this.subAccIdOid = subAccIdOid;
	}

	public String getIsinMicOid() {
		return isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getAddDefCodeOid() {
		return addDefCodeOid;
	}

	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	public BigDecimal getBalance() {
		return balance;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	public String getPlListOid() {
		return plListOid;
	}

	public void setPlListOid(String plListOid) {
		this.plListOid = plListOid;
	}

	public String getDistListOid() {
		return distListOid;
	}

	public void setDistListOid(String distListOid) {
		this.distListOid = distListOid;
	}

	public String getUsufructaryMbrIdOid() {
		return usufructaryMbrIdOid;
	}

	public void setUsufructaryMbrIdOid(String usufructaryMbrIdOid) {
		this.usufructaryMbrIdOid = usufructaryMbrIdOid;
	}

	public String getUsufructaryCsdAccIdOid() {
		return usufructaryCsdAccIdOid;
	}

	public void setUsufructaryCsdAccIdOid(String usufructaryCsdAccIdOid) {
		this.usufructaryCsdAccIdOid = usufructaryCsdAccIdOid;
	}

	public String getRuType() {
		return ruType;
	}

	public void setRuType(String ruType) {
		this.ruType = ruType;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}
	
	public String getErrorCodeOid() {
		return errorCodeOid;
	}

	public void setErrorCodeOid(String errorCodeOid) {
		this.errorCodeOid = errorCodeOid;
	}

	/**
	 * @return the balanceOid
	 */
	public String getBalanceOid() {
		return balanceOid;
	}

	/**
	 * @param balanceOid the balanceOid to set
	 */
	public void setBalanceOid(String balanceOid) {
		this.balanceOid = balanceOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof RightUserCandidate))
			return false;
		
		RightUserCandidate castOther = (RightUserCandidate) other;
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