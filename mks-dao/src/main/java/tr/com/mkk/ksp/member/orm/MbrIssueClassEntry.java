package tr.com.mkk.ksp.member.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Set;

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
@Table(name = "MBR_ISSUE_CLASS_ENTRY")
@Where(clause = "RECORD_STATUS='A'")
public class MbrIssueClassEntry implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@Column(name = "STOCK")
	private String hisseSenedi;

	/** nullable persistent field */
	@Column(name = "MUTUAL_FUND")
	private String yatirimFonu;

	/** nullable persistent field */
	@Column(name = "PRIVATE_SEC_DEBT_TOOL")
	private String ozelSektorBorclanmaAraci;

	/** persistent field */
	@Column(name = "VDK")
	private String vdk;

	/** persistent field */
	@Column(name = "VARANT")
	private String varant;

	/** persistent field */
	@Column(name = "DIBS")
	private String dibs;

	/** persistent field */
	@Column(name = "DBA")
	private String dba;

	/** persistent field */
	@Column(name = "EXCHANGE_FUND_INVESTMENT")
	private String borsaYatirimFonu;

	/** persistent field */
	@Column(name = "TEST")
	private String test;

	/** persistent field */
	@Column(name = "YYF")
	private String yyf;

	/** persistent field */
	@Column(name = "OTHER")
	private String diger;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */

	/** nullable persistent field */

	/** nullable persistent field */
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "ELUS")
	private String elus;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_ENTRY_OID")
	private MemberEntry memberEntry;

	@ManyToOne(optional = true)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "UPDATING_MBR_ISSUE_CLASS_OID")
	private MbrIssueClass updatingMbrIssueClass;

	/** full constructor */
	public MbrIssueClassEntry(String sendMember, String mbrId, String countyCodeOid, String countryCodeOid, String cityCodeOid, String title,
	        String contactPerson, String mbrOpStat, String foreignFlg, BigDecimal capital, String taxNo, String yatirimDanismanligiYetkisi,
	        String trdRegNo, String yabanciSaklamaHizmeti, String trdRegDate, String trdRegOffice, String taxoffice, String dvpCapable,
	        String aloMkkKodu, String cancelComment, int dibsTransfer, String ivrCode, String hasCommitment, String hasFaxCommitment, String faxNo1,
	        String faxNo2, String faxNo3, String recordStatus, String vrtmk, String opStat, String mbrUserEntry, String mbrUserApprove,
	        String msgFunctionOid, int ostVersion, String portMngCustCustdAuth, tr.com.mkk.ksp.member.orm.MemberClass memberClass,
	        tr.com.mkk.ksp.member.orm.Sector sector, tr.com.mkk.ksp.member.orm.SubSector subSector,
	        tr.com.mkk.ksp.member.orm.MemberType memberType, tr.com.mkk.ksp.member.orm.Member OpMbrIdOid,
	        tr.com.mkk.ksp.member.orm.BankBranch mkkBankBrach, tr.com.mkk.ksp.member.orm.Bank emktBank,
	        tr.com.mkk.ksp.member.orm.BankBranch emktBankBrach, tr.com.mkk.ksp.member.orm.MemberStatus memberStatus,
	        Set mbrMicDefs, Set mbrNotes, Set accsInMbrByCustMember, Set accsInMbr, Set bankDetails, Set certifiedMembers, Set tempAdress,
	        Set mbrNoteEntry, Set mbrMicDefEntry, Set mbrBankDetailEntry, Set certifiedMemberEntry, String elus) {
		this.recordStatus = recordStatus;
		this.opStat = opStat;
	}

	/** default constructor */
	public MbrIssueClassEntry() {
	}

	/** minimal constructor */
	public MbrIssueClassEntry(String mbrId, String countryCodeOid, String title, String foreignFlg, String taxNo, String trdRegNo, int transfer,
	        int dibsTransfer, int ostVersion, tr.com.mkk.ksp.member.orm.MemberClass memberClass,
	        tr.com.mkk.ksp.member.orm.Sector sector, tr.com.mkk.ksp.member.orm.SubSector subSector,
	        tr.com.mkk.ksp.member.orm.MemberType memberType, Set mbrMicDefs, Set mbrNotes, Set accsInMbrByCustMember, Set accsInMbr,
	        Set bankDetails, Set certifiedMembers, Set tempAdress, Set mbrNoteEntry, Set mbrMicDefEntry, Set mbrBankDetailEntry,
	        Set certifiedMemberEntry) {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MbrIssueClassEntry))
			return false;
		MbrIssueClassEntry castOther = (MbrIssueClassEntry) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getBorsaYatirimFonu() {
		return borsaYatirimFonu;
	}

	public void setBorsaYatirimFonu(String borsaYatirimFonu) {
		this.borsaYatirimFonu = borsaYatirimFonu;
	}

	public String getDibs() {
		return dibs;
	}

	public void setDibs(String dibs) {
		this.dibs = dibs;
	}

	public String getDiger() {
		return diger;
	}

	public void setDiger(String diger) {
		this.diger = diger;
	}

	public String getHisseSenedi() {
		return hisseSenedi;
	}

	public void setHisseSenedi(String hisseSenedi) {
		this.hisseSenedi = hisseSenedi;
	}

	public void setMemberEntry(
	        tr.com.mkk.ksp.member.orm.MemberEntry memberEntry) {
		this.memberEntry = memberEntry;
	}

	public tr.com.mkk.ksp.member.orm.MemberEntry getMemberEntry() {
		return memberEntry;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getOzelSektorBorclanmaAraci() {
		return ozelSektorBorclanmaAraci;
	}

	public void setOzelSektorBorclanmaAraci(String ozelSektorBorclanmaAraci) {
		this.ozelSektorBorclanmaAraci = ozelSektorBorclanmaAraci;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getTest() {
		return test;
	}

	public void setTest(String test) {
		this.test = test;
	}

	public String getVarant() {
		return varant;
	}

	public void setVarant(String varant) {
		this.varant = varant;
	}

	public String getVdk() {
		return vdk;
	}

	public void setVdk(String vdk) {
		this.vdk = vdk;
	}

	public String getYatirimFonu() {
		return yatirimFonu;
	}

	public void setYatirimFonu(String yatirimFonu) {
		this.yatirimFonu = yatirimFonu;
	}

	public String getElus() {
		return elus;
	}

	public void setElus(String elus) {
		this.elus = elus;
	}

	public tr.com.mkk.ksp.member.orm.MbrIssueClass getUpdatingMbrIssueClass() {
		return updatingMbrIssueClass;
	}

	public void setUpdatingMbrIssueClass(
	        tr.com.mkk.ksp.member.orm.MbrIssueClass updatingMbrIssueClass) {
		this.updatingMbrIssueClass = updatingMbrIssueClass;
	}

	public String getYyf() {
		return yyf;
	}

	public void setYyf(String yyf) {
		this.yyf = yyf;
	}

	public String getDba() {
		return dba;
	}

	public void setDba(String dba) {
		this.dba = dba;
	}

}
