package tr.com.mkk.ksp.member.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MBR_MIC_DEF_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class MbrMicDefEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "TRADE_AUTH")
	private String tradeAuth;

	/** nullable persistent field */
	@Column(name = "OTC_TRADE_AUTH")
	private String otcTradeAuth;

	/** nullable persistent field */
	@Column(name = "PUBLIC_OFFERING_AUTH")
	private String publicOfferingAuth;

	/** nullable persistent field */
	@Column(name = "MARGIN_TRADING_PERM")
	private String marginTradingPerm;

	/** nullable persistent field */
	@Column(name = "PORTFOLIO_MNG_AUTH")
	private String portfolioMngAuth;

	/** nullable persistent field */
	@Column(name = "REPO_RVREPO_AUTH")
	private String repoRvrepoAuth;

	/** nullable persistent field */
	@Column(name = "BAN_STAT")
	private String banStat;

	/** nullable persistent field */
	@Column(name = "CH_MBR_CODE")
	private String chMbrCode;

	/** nullable persistent field */
	@Column(name = "EXCH_MBR_CODE")
	private String exchMbrCode;

	/** nullable persistent field */
	@Column(name = "FUTURE_OPT_VOBAS_AUTH")
	private String futureOptVOBASAuth;

	/** nullable persistent field */
	@Column(name = "FUTURE_OPT_IAB_AUTH")
	private String futureOptIABAuth;

	/** nullable persistent field */
	@Column(name = "YATIRIM_DANISMANLIGI_YETKISI")
	private String yatirimDanismanligiYetkisi;

	/** nullable persistent field */
	@Column(name = "MIC_OID")
	private String micOid;

	/** nullable persistent field */
	@Column(name = "OP_TYPE")
	private String opType;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "LEVERAGED_TRADE_AUTH")
	private String leveragedTradeAuth;

	@Column(name = "EC_CUST_AUTH")
	private String ecCustAuth;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_ENTRY_OID")
	private MemberEntry memberEntry;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "UPDATING_MBR_MIC_DEF_OID")
	private MbrMicDef updatingMbrMicDef;

	/** full constructor */
	public MbrMicDefEntry(String tradeAuth, String otcTradeAuth, String publicOfferingAuth, String marginTradingPerm, String portfolioMngAuth,
	        String repoRvrepoAuth, String banStat, String chMbrCode, String exchMbrCode, String futureOptVOBASAuth, String futureOptIABAuth,
	        String yatirimDanismanligiYetkisi, String micOid, String opType, String recordStatus,
	        tr.com.mkk.ksp.member.orm.MemberEntry memberEntry, tr.com.mkk.ksp.member.orm.MbrMicDef updatingMbrMicDef) {
		this.tradeAuth = tradeAuth;
		this.otcTradeAuth = otcTradeAuth;
		this.publicOfferingAuth = publicOfferingAuth;
		this.marginTradingPerm = marginTradingPerm;
		this.portfolioMngAuth = portfolioMngAuth;
		this.repoRvrepoAuth = repoRvrepoAuth;
		this.banStat = banStat;
		this.chMbrCode = chMbrCode;
		this.exchMbrCode = exchMbrCode;
		this.futureOptVOBASAuth = futureOptVOBASAuth;
		this.futureOptIABAuth = futureOptIABAuth;
		this.yatirimDanismanligiYetkisi = yatirimDanismanligiYetkisi;
		this.micOid = micOid;
		this.opType = opType;
		this.recordStatus = recordStatus;
		this.memberEntry = memberEntry;
		this.updatingMbrMicDef = updatingMbrMicDef;
	}

	/** default constructor */
	public MbrMicDefEntry() {
	}

	/** minimal constructor */
	public MbrMicDefEntry(tr.com.mkk.ksp.member.orm.MemberEntry memberEntry) {
		this.memberEntry = memberEntry;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getTradeAuth() {
		return this.tradeAuth;
	}

	public void setTradeAuth(String tradeAuth) {
		this.tradeAuth = tradeAuth;
	}

	public String getOtcTradeAuth() {
		return this.otcTradeAuth;
	}

	public void setOtcTradeAuth(String otcTradeAuth) {
		this.otcTradeAuth = otcTradeAuth;
	}

	public String getPublicOfferingAuth() {
		return this.publicOfferingAuth;
	}

	public void setPublicOfferingAuth(String publicOfferingAuth) {
		this.publicOfferingAuth = publicOfferingAuth;
	}

	public String getMarginTradingPerm() {
		return this.marginTradingPerm;
	}

	public void setMarginTradingPerm(String marginTradingPerm) {
		this.marginTradingPerm = marginTradingPerm;
	}

	public String getPortfolioMngAuth() {
		return this.portfolioMngAuth;
	}

	public void setPortfolioMngAuth(String portfolioMngAuth) {
		this.portfolioMngAuth = portfolioMngAuth;
	}

	public String getRepoRvrepoAuth() {
		return this.repoRvrepoAuth;
	}

	public void setRepoRvrepoAuth(String repoRvrepoAuth) {
		this.repoRvrepoAuth = repoRvrepoAuth;
	}

	public String getBanStat() {
		return this.banStat;
	}

	public void setBanStat(String banStat) {
		this.banStat = banStat;
	}

	public String getChMbrCode() {
		return this.chMbrCode;
	}

	public void setChMbrCode(String chMbrCode) {
		this.chMbrCode = chMbrCode;
	}

	public String getExchMbrCode() {
		return this.exchMbrCode;
	}

	public void setExchMbrCode(String exchMbrCode) {
		this.exchMbrCode = exchMbrCode;
	}

	public String getFutureOptVOBASAuth() {
		return this.futureOptVOBASAuth;
	}

	public void setFutureOptVOBASAuth(String futureOptVOBASAuth) {
		this.futureOptVOBASAuth = futureOptVOBASAuth;
	}

	public String getFutureOptIABAuth() {
		return this.futureOptIABAuth;
	}

	public void setFutureOptIABAuth(String futureOptIABAuth) {
		this.futureOptIABAuth = futureOptIABAuth;
	}

	public String getYatirimDanismanligiYetkisi() {
		return this.yatirimDanismanligiYetkisi;
	}

	public void setYatirimDanismanligiYetkisi(String yatirimDanismanligiYetkisi) {
		this.yatirimDanismanligiYetkisi = yatirimDanismanligiYetkisi;
	}

	public String getMicOid() {
		return this.micOid;
	}

	public void setMicOid(String micOid) {
		this.micOid = micOid;
	}

	public String getOpType() {
		return this.opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.member.orm.MemberEntry getMemberEntry() {
		return this.memberEntry;
	}

	public void setMemberEntry(tr.com.mkk.ksp.member.orm.MemberEntry memberEntry) {
		this.memberEntry = memberEntry;
	}

	public tr.com.mkk.ksp.member.orm.MbrMicDef getUpdatingMbrMicDef() {
		return this.updatingMbrMicDef;
	}

	public void setUpdatingMbrMicDef(tr.com.mkk.ksp.member.orm.MbrMicDef updatingMbrMicDef) {
		this.updatingMbrMicDef = updatingMbrMicDef;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public String getLeveragedTradeAuth() {
		return leveragedTradeAuth;
	}

	public void setLeveragedTradeAuth(String leveragedTradeAuth) {
		this.leveragedTradeAuth = leveragedTradeAuth;
	}

	public String getEcCustAuth() {
		return ecCustAuth;
	}

	public void setEcCustAuth(String ecCustAuth) {
		this.ecCustAuth = ecCustAuth;
	}

	public boolean equals(Object other) {
		if (!(other instanceof MbrMicDefEntry))
			return false;
		MbrMicDefEntry castOther = (MbrMicDefEntry) other;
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
