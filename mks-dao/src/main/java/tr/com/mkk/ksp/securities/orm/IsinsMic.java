package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.CascadeType;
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
@Table(name = "ISINS_MICS")
@Where(clause = "RECORD_STATUS='A'")
public class IsinsMic implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "EXCH_CODE")
	private String exchCode;

	@Column(name = "CH_SEC_CODE")
	private String chSecCode;

	@Column(name = "GROUP_CODE")
	private String groupCode;

	@NotNull(message = "[ISINS_MICS] tablosundaki [CURR_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "CURR_CODE_OID")
	private String currCode;

	@NotNull(message = "[ISINS_MICS] tablosundaki [SEC_BAN_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "SEC_BAN_STAT")
	private String secBanStat;

	@Column(name = "SEC_STAT")
	private String secStat;

	@Column(name = "MIN_OP_NUMBER")
	private BigDecimal minOpNumber;

	@Column(name = "STATE")
	private String state;

	@Column(name = "JOINT_DECLARATION_CODE")
	private String jointDeclarationCode;

	@Column(name = "VALIDITY")
	private Date validity;

	@Column(name = "COMMISSION_STATE")
	private String commissionState;

	@Column(name = "INVALIDITY")
	private Date invalidity;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne(cascade = { CascadeType.DETACH })
	@Fetch(FetchMode.SELECT)
	@JoinColumn(name = "XMARKET_CODE_OID")
	private Xmarket xmarket;

	@ManyToOne(optional = false, cascade = { CascadeType.DETACH })
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ISIN_OID", unique = true)
	private Isin isin;

	@ManyToOne(optional = false, cascade = { CascadeType.DETACH })
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MIC_OID")
	private Mic mic;

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String string) {
		recordStatus = string;
	}

	/** default constructor */
	public IsinsMic() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getExchCode() {
		return this.exchCode;
	}

	public void setExchCode(String exchCode) {
		this.exchCode = exchCode;
	}

	public String getChSecCode() {
		return this.chSecCode;
	}

	public void setChSecCode(String chSecCode) {
		this.chSecCode = chSecCode;
	}

	public String getGroupCode() {
		return this.groupCode;
	}

	public void setGroupCode(String groupCode) {
		this.groupCode = groupCode;
	}

	public String getCurrCode() {
		return this.currCode;
	}

	public void setCurrCode(String currCode) {
		this.currCode = currCode;
	}

	public String getSecBanStat() {
		return this.secBanStat;
	}

	public void setSecBanStat(String secBanStat) {
		this.secBanStat = secBanStat;
	}

	public String getSecStat() {
		return this.secStat;
	}

	public void setSecStat(String secStat) {
		this.secStat = secStat;
	}

	public BigDecimal getMinOpNumber() {
		return this.minOpNumber;
	}

	public void setMinOpNumber(BigDecimal minOpNumber) {
		this.minOpNumber = minOpNumber;
	}

	public Xmarket getXmarket() {
		return this.xmarket;
	}

	public void setXmarket(Xmarket xmarket) {
		this.xmarket = xmarket;
	}

	public Isin getIsin() {
		return this.isin;
	}

	public void setIsin(Isin isin) {
		this.isin = isin;
	}

	public Mic getMic() {
		return this.mic;
	}

	public void setMic(Mic mic) {
		this.mic = mic;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getJointDeclarationCode() {
		return jointDeclarationCode;
	}

	public void setJointDeclarationCode(String jointCeclarationCode) {
		this.jointDeclarationCode = jointCeclarationCode;
	}

	public Date getValidity() {
		return validity;
	}

	public void setValidity(Date validity) {
		this.validity = validity;
	}

	public String getCommissionState() {
		return commissionState;
	}

	public void setCommissionState(String commissionState) {
		this.commissionState = commissionState;
	}

	public Date getInvalidity() {
		return invalidity;
	}

	public void setInvalidity(Date invalidity) {
		this.invalidity = invalidity;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof IsinsMic))
			return false;
		IsinsMic castOther = (IsinsMic) other;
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