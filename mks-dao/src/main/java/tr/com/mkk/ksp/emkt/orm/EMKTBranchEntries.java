package tr.com.mkk.ksp.emkt.orm;

import java.io.Serializable;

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
@Table(name = "EMKT_BRANCH_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class EMKTBranchEntries implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "BRANCH_CODE")
	private String branchCode;

	@Column(name = "BRANCH_DESC")
	private String branchDesc;

	@Column(name = "BRANCH_CITY_CODE")
	private String branchCityCode;

	@Column(name = "FUNC_TYPE")
	private String funcType;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "ENT_MSG_ID_OID")
	private String entMsgIdOid;

	@Column(name = "APP_CAN_MSG_ID_OID")
	private String appCanMsgIdOid;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getBranchCode() {
		return branchCode;
	}

	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	public String getBranchDesc() {
		return branchDesc;
	}

	public void setBranchDesc(String branchDesc) {
		this.branchDesc = branchDesc;
	}

	public String getBranchCityCode() {
		return branchCityCode;
	}

	public void setBranchCityCode(String branchCityCode) {
		this.branchCityCode = branchCityCode;
	}

	public void setFuncType(String funcType) {
		this.funcType = funcType;
	}

	public String getFuncType() {
		return funcType;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getAppCanMsgIdOid() {
		return appCanMsgIdOid;
	}

	public void setAppCanMsgIdOid(String appCanMsgIdOid) {
		this.appCanMsgIdOid = appCanMsgIdOid;
	}

	public void setEntMsgIdOid(String entMsgIdOid) {
		this.entMsgIdOid = entMsgIdOid;
	}

	public String getEntMsgIdOid() {
		return entMsgIdOid;
	}

	/** default constructor */
	public EMKTBranchEntries() {
	}

	public EMKTBranchEntries(String objid, String branchCode, String branchDesc, String branchCityCode, String branchCityDesc,
	        String branchCountyCode, String branchCountyDesc, String branchAddress, String opStat, String appCanMsgIdOid) {
		super();
		this.objid = objid;
		this.branchCode = branchCode;
		this.branchDesc = branchDesc;
		this.opStat = opStat;
		this.appCanMsgIdOid = appCanMsgIdOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof EMKTBranchEntries))
			return false;
		EMKTBranchEntries castOther = (EMKTBranchEntries) other;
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
