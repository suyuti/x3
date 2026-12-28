package tr.com.mkk.ksp.member.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;
import tr.com.mkk.dao.cache.annotation.MksIndexedField;
import tr.com.mkk.dao.cache.enums.CacheType;
import tr.com.mkk.dao.hibernate.converter.DateStringConverter;
import tr.com.mkk.ksp.account.orm.Address;

/**
 * @author Hibernate CodeGenerator
 */
@MksCacheable(cacheName = "NotifMemberCache", cacheType = CacheType.MAP)
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MEMBERS")
@Where(clause = "RECORD_STATUS='A'")
public class Member implements Serializable {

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
	@MksIndexedField
	@MksDisplayField(header = "Üye Id")
	@NotNull(message = "[MEMBERS] tablosundaki [MBR_ID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID")
	private String mbrId;

	/** nullable persistent field */
	@Column(name = "COUNTY_CODE_OID")
	private String countyCodeOid;

	/** persistent field */
	@NotNull(message = "[MEMBERS] tablosundaki [COUNTRY_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "COUNTRY_CODE_OID")
	private String countryCodeOid;

	/** nullable persistent field */
	@Column(name = "CITY_CODE_OID")
	private String cityCodeOid;

	/** persistent field */
	@MksDisplayField(header = "Ünvan")
	@NotNull(message = "[MEMBERS] tablosundaki [TITLE] kolonu zorunlu bir alandır.")
	@Column(name = "TITLE")
	private String title;

	/** nullable persistent field */
	@Column(name = "CONTACT_PERSON")
	private String contactPerson;

	/** nullable persistent field */
	@Column(name = "MBR_OP_STAT")
	private String mbrOpStat;

	/** nullable persistent field */
	@Column(name = "EHACIZ_FLAG")
	private String hacizFlag;

	/** persistent field */
	@NotNull(message = "[MEMBERS] tablosundaki [FOREIGN_FLG] kolonu zorunlu bir alandır.")
	@Column(name = "FOREIGN_FLG")
	private String foreignFlg;

	/** persistent field */
	@Column(name = "EGKS")
	private String egks;

	/** persistent field */
	@Column(name = "PORTAL")
	private String portal;

	/** nullable persistent field */
	@Column(name = "CAPITAL")
	private BigDecimal capital;

	/** persistent field */
	@Column(name = "TAX_NO")
	private String taxNo;

	/** persistent field */
	@Column(name = "TRD_REG_NO")
	private String trdRegNo;

	/** nullable persistent field */
	@Column(name = "YABANCI_SAKLAMA_HIZMETI")
	private String yabanciSaklamaHizmeti;

	/** nullable persistent field */
	@Column(name = "TRD_REG_DATE")
	@Convert(converter = DateStringConverter.class)
	private String trdRegDate;

	/** nullable persistent field */
	@Column(name = "TRD_REG_OFFICE")
	private String trdRegOffice;

	/** nullable persistent field */
	@Column(name = "TAXOFFICE")
	private String taxoffice;

	/** nullable persistent field */
	@Column(name = "DVP_CAPABLE")
	private String dvpCapable;

	/** nullable persistent field */
	@MksIndexedField
	@MksDisplayField(header = "Alo MKK Kodu")
	@Column(name = "ALO_MKK_CODE")
	private String aloMkkKodu;

	/** nullable persistent field */
	@Column(name = "CANCEL_MBR_COMMENT")
	private String cancelComment;

	/** persistent field */
	@Column(name = "DIBS_TRANSFER")
	private int dibsTransfer;

	/** nullable persistent field */
	@Column(name = "IVR_CODE")
	private String ivrCode;

	/** nullable persistent field */
	@Column(name = "MERSIS")
	private String mersisCode;

	/** nullable persistent field */
	@Column(name = "HAS_COMMITMENT")
	private String hasCommitment;

	/** nullable persistent field */
	@Column(name = "FAX_COMMITMENT_FLAG")
	private String hasFaxCommitment;

	/** nullable persistent field */
	@Column(name = "FAX_NO1")
	private String faxNo1;

	/** nullable persistent field */
	@Column(name = "FAX_NO2")
	private String faxNo2;

	/** nullable persistent field */
	@Column(name = "FAX_NO3")
	private String faxNo3;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */

	/** persistent field */
	@Column(name = "OST_VERSION")
	private int ostVersion;

	/** nullable persistent field */
	@Column(name = "PORT_MNG_CUST_CUSTD_AUTH")
	private String portMngCustCustdAuth;

	/** persistent field */
	@Column(name = "SEND_MEMBER")
	private String sendMember;

	/** persistent field */
	@Column(name = "CUSTD_CLASS")
	private String custdClass;

	/** nullable persistent field */
	@Column(name = "LEI")
	private String lei;
	
	/** nullable persistent field */
	@Column(name = "MEMBER_SHIP_FEE")
	private BigDecimal memberShipFee;
	
	/** nullable persistent field */
	@Column(name = "MEMBER_SHIP_FEE_DATE")
	private Date memberShipFeeDate;

	/** persistent field */
	@ManyToOne(optional = false, cascade = { CascadeType.DETACH })
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_CLASS_CODE_OID")
	private MemberClass memberClass;

	/** persistent field */
	@ManyToOne(optional = false, cascade = { CascadeType.DETACH })
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "SECTOR_CODE_OID")
	private Sector sector;

	/** persistent field */
	@ManyToOne(optional = false, cascade = { CascadeType.DETACH })
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "SUB_SECTOR_CODE_OID")
	private SubSector subSector;

	/** persistent field */
	@ManyToOne(optional = false, cascade = { CascadeType.DETACH })
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_TYPE_CODE_OID")
	private MemberType memberType;

	/** nullable persistent field */
	@Column(name = "OP_MBR_ID_OID")
	private String OpMbrIdOid;

	/** nullable persistent field */
	@ManyToOne(cascade = { CascadeType.DETACH })
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "BANK_BRANCH_OID")
	private BankBranch mkkBankBrach;

	/** nullable persistent field */
	@ManyToOne(cascade = { CascadeType.DETACH })
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "EMKT_BANK_OID")
	private Bank emktBank;

	/** nullable persistent field */
	@ManyToOne(cascade = { CascadeType.DETACH })
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "EMKT_BANK_BRANCH_OID")
	private BankBranch emktBankBrach;

	/** nullable persistent field */
	@ManyToOne(cascade = { CascadeType.DETACH })
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_STATUS_CODE_OID")
	private MemberStatus memberStatus;

	/** nullable persistent field */
	@ManyToOne(cascade = { CascadeType.DETACH })
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_STATUSES_DESC_CODE_OID")
	private MemberStatusDesc memberStatusDesc;

	/** persistent field */
	@OneToMany(mappedBy = "member", fetch = FetchType.LAZY)
	private Set<MbrMicDef> mbrMicDefs;

	/** persistent field */
	@OneToMany(mappedBy = "member", fetch = FetchType.LAZY)
	private Set<MbrNote> mbrNotes;

	/** persistent field */
	@OneToMany(mappedBy = "member", fetch = FetchType.LAZY)
	private Set<MbrBankDetails> bankDetails;

	/** persistent field */
	@OneToMany(mappedBy = "member", fetch = FetchType.LAZY)
	private Set<CertifiedMember> certifiedMembers;

	/** persistent field */
	@OneToMany(mappedBy = "mbrIdOid", fetch = FetchType.LAZY)
	private Set<Address> addresses;

	/** persistent field */
	@OneToMany(mappedBy = "member", fetch = FetchType.LAZY)
	private Set<MbrIssueClass> mbrIssueClass;

	/** nullable persistent field */
	@Column(name = "CORRBANK_MBR")
	private String corrBankMbr;

	/** nullable persistent field */
	@Column(name = "CORRBANK_ACC")
	private String corrBankAcc;

	/** nullable persistent field */
	@Column(name = "CORRBANK_BRCH")
	private String corrBankBranch;

	/** persistent field */
	@Column(name = "FINANCE_CODE_OID")
	private String financeCodeOid;

	/** persistent field */
	@Column(name = "EGKS_STAT")
	private String egksStat;

	/** nullable persistent field */
	@Column(name = "MKK_REG_DATE")
	private Date mkkRegDate;

	/** nullable persistent field */
	@Column(name = "YKK_DATE")
	private Date ykkDate;

	/** persistent field */
	@Column(name = "YKK_NO")
	private String ykkNo;

	/** nullable persistent field */
	@Column(name = "MKK_EXIT_DATE")
	private Date mkkExitDate;

	/** nullable persistent field */
	@Column(name = "MBR_CANCEL_DATE")
	private Date mbrCancelDate;

	/** nullable persistent field */
	@Column(name = "GTB_DATE")
	private Date gtbDate;

	/** persistent field */
	@Column(name = "GTB_NO")
	private String gtbNo;

	/** nullable persistent field */
	@Column(name = "OUTGOING_DATE")
	private Date outgoingDate;

	/** persistent field */
	@Column(name = "OUTGOING_NO")
	private String outgoingNo;

	/** nullable persistent field */
	@Column(name = "GK_DATE")
	private Date gkDate;

	/** nullable persistent field */
	@Column(name = "MEN_DATE")
	private Date menDate;

	@Column(name = "MT535")
	private String mt535;

	@Column(name = "MERSIS_TITLE")
	private String mersisTitle;

	@Column(name = "GIB_TITLE")
	private String gibTitle;

	@Column(name = "HAS_OI_ASYNC_SERVICE")
	private String hasOiAsyncService;

	/** full constructor */
	public Member(String sendMember, String mbrId, String countyCodeOid, String countryCodeOid, String cityCodeOid, String title,
	        String contactPerson, String mbrOpStat, String foreignFlg,
	        BigDecimal capital, String taxNo, String yatirimDanismanligiYetkisi, String trdRegNo, String yabanciSaklamaHizmeti, String trdRegDate,
	        String trdRegOffice, String taxoffice,
	        String dvpCapable, String aloMkkKodu, String cancelComment, int transfer, int dibsTransfer, String ivrCode, String mersisCode,
	        String hasCommitment, String hasFaxCommitment,
	        String faxNo1, String faxNo2, String faxNo3, String recordStatus,   int ostVersion,
	        String portMngCustCustdAuth,
	        tr.com.mkk.ksp.member.orm.MemberClass memberClass, tr.com.mkk.ksp.member.orm.Sector sector,
	        tr.com.mkk.ksp.member.orm.SubSector subSector,
	        tr.com.mkk.ksp.member.orm.MemberType memberType, String OpMbrIdOid,
	        tr.com.mkk.ksp.member.orm.BankBranch mkkBankBrach,
	        tr.com.mkk.ksp.member.orm.Bank bank, tr.com.mkk.ksp.member.orm.BankBranch emktBankBrach,
	        tr.com.mkk.ksp.member.orm.MemberStatus memberStatus,
	        tr.com.mkk.ksp.member.orm.MemberStatusDesc memberStatusDesc, Set mbrMicDefs, Set mbrNotes, Set accsInMbrByCustMember,
	        Set accsInMbr, Set bankDetails, Set certifiedMembers,
	        Set addresses, String hacizFlag, String corrBankMbr, String corrBankAcc, String corrBankBranch, String financeCodeOid, String egksStat,
	        Date mkkRegDate, Date ykkDate, String ykkNo,
	        Date gtbDate, String gtbNo, Date outgoingDate, String outgoingNo, Date gkDate,
	        Date mbrCancelDate, Date mkkExitDate, String lei) {
		this.mbrId = mbrId;
		this.countyCodeOid = countyCodeOid;
		this.countryCodeOid = countryCodeOid;
		this.cityCodeOid = cityCodeOid;
		this.title = title;
		this.contactPerson = contactPerson;
		this.mbrOpStat = mbrOpStat;
		this.hacizFlag = hacizFlag;
		this.foreignFlg = foreignFlg;
		this.capital = capital;
		this.taxNo = taxNo;
		this.trdRegNo = trdRegNo;
		this.yabanciSaklamaHizmeti = yabanciSaklamaHizmeti;
		this.trdRegDate = trdRegDate;
		this.trdRegOffice = trdRegOffice;
		this.taxoffice = taxoffice;
		this.dvpCapable = dvpCapable;
		this.aloMkkKodu = aloMkkKodu;
		this.cancelComment = cancelComment;
		this.dibsTransfer = dibsTransfer;
		this.ivrCode = ivrCode;
		this.mersisCode = mersisCode;
		this.hasCommitment = hasCommitment;
		this.hasFaxCommitment = hasFaxCommitment;
		this.faxNo1 = faxNo1;
		this.faxNo2 = faxNo2;
		this.faxNo3 = faxNo3;
		this.recordStatus = recordStatus;

		this.ostVersion = ostVersion;
		this.portMngCustCustdAuth = portMngCustCustdAuth;
		this.memberClass = memberClass;
		this.sector = sector;
		this.subSector = subSector;
		this.memberType = memberType;
		this.OpMbrIdOid = OpMbrIdOid;
		this.mkkBankBrach = mkkBankBrach;
		this.emktBank = bank;
		this.emktBankBrach = emktBankBrach;
		this.memberStatus = memberStatus;
		this.memberStatusDesc = memberStatusDesc;
		this.mbrMicDefs = mbrMicDefs;
		this.mbrNotes = mbrNotes;
		this.bankDetails = bankDetails;
		this.certifiedMembers = certifiedMembers;
		this.addresses = addresses;
		this.sendMember = sendMember;
		this.corrBankMbr = corrBankMbr;
		this.corrBankAcc = corrBankAcc;
		this.corrBankBranch = corrBankBranch;
		this.financeCodeOid = financeCodeOid;
		this.egksStat = egksStat;
		this.mkkRegDate = mkkRegDate;
		this.ykkDate = ykkDate;
		this.ykkNo = ykkNo;
		this.gtbDate = gtbDate;
		this.gtbNo = gtbNo;
		this.gkDate = gkDate;
		this.mbrCancelDate = mbrCancelDate;
		this.mkkExitDate = mkkExitDate;
		this.lei = lei;
	}

	/** default constructor */
	public Member() {
	}

	/** minimal constructor */
	public Member(String mbrId, String countryCodeOid, String title, String foreignFlg, String taxNo, String trdRegNo, int dibsTransfer,
	        int ostVersion,
	        tr.com.mkk.ksp.member.orm.MemberClass memberClass, tr.com.mkk.ksp.member.orm.Sector sector,
	        tr.com.mkk.ksp.member.orm.SubSector subSector,
	        tr.com.mkk.ksp.member.orm.MemberType memberType, Set mbrMicDefs, Set mbrNotes, Set bankDetails, Set certifiedMembers,
	        Set addresses, String lei) {
		this.mbrId = mbrId;
		this.countryCodeOid = countryCodeOid;
		this.title = title;
		this.foreignFlg = foreignFlg;
		this.taxNo = taxNo;
		this.trdRegNo = trdRegNo;
		this.dibsTransfer = dibsTransfer;
		this.ostVersion = ostVersion;
		this.memberClass = memberClass;
		this.sector = sector;
		this.subSector = subSector;
		this.memberType = memberType;
		this.mbrMicDefs = mbrMicDefs;
		this.mbrNotes = mbrNotes;
		this.bankDetails = bankDetails;
		this.certifiedMembers = certifiedMembers;
		this.addresses = addresses;
		this.lei = lei;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrId() {
		return this.mbrId;
	}

	public void setMbrId(String mbrId) {
		this.mbrId = mbrId;
	}

	public String getSendMember() {
		return this.sendMember;
	}

	public void setSendMember(String sendMember) {
		this.sendMember = sendMember;
	}

	public String getCountyCodeOid() {
		return this.countyCodeOid;
	}

	public void setCountyCodeOid(String countyCodeOid) {
		this.countyCodeOid = countyCodeOid;
	}

	public String getCountryCodeOid() {
		return this.countryCodeOid;
	}

	public void setCountryCodeOid(String countryCodeOid) {
		this.countryCodeOid = countryCodeOid;
	}

	public String getCityCodeOid() {
		return this.cityCodeOid;
	}

	public void setCityCodeOid(String cityCodeOid) {
		this.cityCodeOid = cityCodeOid;
	}

	public String getTitle() {
		return this.title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getContactPerson() {
		return this.contactPerson;
	}

	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}

	public String getMbrOpStat() {
		return this.mbrOpStat;
	}

	public void setMbrOpStat(String mbrOpStat) {
		this.mbrOpStat = mbrOpStat;
	}

	public String getForeignFlg() {
		return this.foreignFlg;
	}

	public void setForeignFlg(String foreignFlg) {
		this.foreignFlg = foreignFlg;
	}

	public BigDecimal getCapital() {
		return this.capital;
	}

	public void setCapital(BigDecimal capital) {
		this.capital = capital;
	}

	public String getTaxNo() {
		return this.taxNo;
	}

	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
	}

	public String getTrdRegNo() {
		return this.trdRegNo;
	}

	public void setTrdRegNo(String trdRegNo) {
		this.trdRegNo = trdRegNo;
	}

	public String getYabanciSaklamaHizmeti() {
		return this.yabanciSaklamaHizmeti;
	}

	public void setYabanciSaklamaHizmeti(String yabanciSaklamaHizmeti) {
		this.yabanciSaklamaHizmeti = yabanciSaklamaHizmeti;
	}

	public String getTrdRegDate() {
		return this.trdRegDate;
	}

	public void setTrdRegDate(String trdRegDate) {
		this.trdRegDate = trdRegDate;
	}

	public String getTrdRegOffice() {
		return this.trdRegOffice;
	}

	public void setTrdRegOffice(String trdRegOffice) {
		this.trdRegOffice = trdRegOffice;
	}

	public String getTaxoffice() {
		return this.taxoffice;
	}

	public void setTaxoffice(String taxoffice) {
		this.taxoffice = taxoffice;
	}

	public String getDvpCapable() {
		return this.dvpCapable;
	}

	public void setDvpCapable(String dvpCapable) {
		this.dvpCapable = dvpCapable;
	}

	public String getAloMkkKodu() {
		return this.aloMkkKodu;
	}

	public void setAloMkkKodu(String aloMkkKodu) {
		this.aloMkkKodu = aloMkkKodu;
	}

	public String getCancelComment() {
		return this.cancelComment;
	}

	public void setCancelComment(String cancelComment) {
		this.cancelComment = cancelComment;
	}

	public int getDibsTransfer() {
		return this.dibsTransfer;
	}

	public void setDibsTransfer(int dibsTransfer) {
		this.dibsTransfer = dibsTransfer;
	}

	public String getIvrCode() {
		return this.ivrCode;
	}

	public void setIvrCode(String ivrCode) {
		this.ivrCode = ivrCode;
	}

	public String getMersisCode() {
		return mersisCode;
	}

	public void setMersisCode(String mersisCode) {
		this.mersisCode = mersisCode;
	}

	public String getHasCommitment() {
		return this.hasCommitment;
	}

	public void setHasCommitment(String hasCommitment) {
		this.hasCommitment = hasCommitment;
	}

	public String getHasFaxCommitment() {
		return this.hasFaxCommitment;
	}

	public void setHasFaxCommitment(String hasFaxCommitment) {
		this.hasFaxCommitment = hasFaxCommitment;
	}

	public String getFaxNo1() {
		return this.faxNo1;
	}

	public void setFaxNo1(String faxNo1) {
		this.faxNo1 = faxNo1;
	}

	public String getFaxNo2() {
		return this.faxNo2;
	}

	public void setFaxNo2(String faxNo2) {
		this.faxNo2 = faxNo2;
	}

	public String getFaxNo3() {
		return this.faxNo3;
	}

	public void setFaxNo3(String faxNo3) {
		this.faxNo3 = faxNo3;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public int getOstVersion() {
		return this.ostVersion;
	}

	public void setOstVersion(int ostVersion) {
		this.ostVersion = ostVersion;
	}

	public String getPortMngCustCustdAuth() {
		return this.portMngCustCustdAuth;
	}

	public Date getMkkRegDate() {
		return mkkRegDate;
	}

	public void setMkkRegDate(Date mkkRegDate) {
		this.mkkRegDate = mkkRegDate;
	}

	public Date getYkkDate() {
		return ykkDate;
	}

	public void setYkkDate(Date ykkDate) {
		this.ykkDate = ykkDate;
	}

	public String getYkkNo() {
		return ykkNo;
	}

	public void setYkkNo(String ykkNo) {
		this.ykkNo = ykkNo;
	}

	public Date getMkkExitDate() {
		return mkkExitDate;
	}

	public void setMkkExitDate(Date mkkExitDate) {
		this.mkkExitDate = mkkExitDate;
	}

	public Date getMbrCancelDate() {
		return mbrCancelDate;
	}

	public void setMbrCancelDate(Date mbrCancelDate) {
		this.mbrCancelDate = mbrCancelDate;
	}

	public Date getGtbDate() {
		return gtbDate;
	}

	public void setGtbDate(Date gtbDate) {
		this.gtbDate = gtbDate;
	}

	public String getGtbNo() {
		return gtbNo;
	}

	public void setGtbNo(String gtbNo) {
		this.gtbNo = gtbNo;
	}

	public Date getOutgoingDate() {
		return outgoingDate;
	}

	public void setOutgoingDate(Date outgoingDate) {
		this.outgoingDate = outgoingDate;
	}

	public String getOutgoingNo() {
		return outgoingNo;
	}

	public void setOutgoingNo(String outgoingNo) {
		this.outgoingNo = outgoingNo;
	}

	public Date getGkDate() {
		return gkDate;
	}

	public void setGkDate(Date gkDate) {
		this.gkDate = gkDate;
	}

	public Date getMenDate() {
		return menDate;
	}

	public void setMenDate(Date menDate) {
		this.menDate = menDate;
	}

	public void setPortMngCustCustdAuth(String portMngCustCustdAuth) {
		this.portMngCustCustdAuth = portMngCustCustdAuth;
	}

	public tr.com.mkk.ksp.member.orm.MemberClass getMemberClass() {
		return this.memberClass;
	}

	public void setMemberClass(tr.com.mkk.ksp.member.orm.MemberClass memberClass) {
		this.memberClass = memberClass;
	}

	public tr.com.mkk.ksp.member.orm.Sector getSector() {
		return this.sector;
	}

	public void setSector(tr.com.mkk.ksp.member.orm.Sector sector) {
		this.sector = sector;
	}

	public tr.com.mkk.ksp.member.orm.SubSector getSubSector() {
		return this.subSector;
	}

	public void setSubSector(tr.com.mkk.ksp.member.orm.SubSector subSector) {
		this.subSector = subSector;
	}

	public tr.com.mkk.ksp.member.orm.MemberType getMemberType() {
		return this.memberType;
	}

	public void setMemberType(tr.com.mkk.ksp.member.orm.MemberType memberType) {
		this.memberType = memberType;
	}

	public String getOpMbrIdOid() {
		return this.OpMbrIdOid;
	}

	public void setOpMbrIdOid(String OpMbrIdOid) {
		this.OpMbrIdOid = OpMbrIdOid;
	}

	public String getFinanceCodeOid() {
		return this.financeCodeOid;
	}

	public void setFinanceCodeOid(String financeCodeOid) {
		this.financeCodeOid = financeCodeOid;
	}

	public tr.com.mkk.ksp.member.orm.BankBranch getMkkBankBrach() {
		return this.mkkBankBrach;
	}

	public void setMkkBankBrach(tr.com.mkk.ksp.member.orm.BankBranch mkkBankBrach) {
		this.mkkBankBrach = mkkBankBrach;
	}

	public tr.com.mkk.ksp.member.orm.Bank getEmktBank() {
		return this.emktBank;
	}

	public void setEmktBank(tr.com.mkk.ksp.member.orm.Bank emktBank) {
		this.emktBank = emktBank;
	}

	public tr.com.mkk.ksp.member.orm.BankBranch getEmktBankBrach() {
		return this.emktBankBrach;
	}

	public void setEmktBankBrach(tr.com.mkk.ksp.member.orm.BankBranch emktBankBrach) {
		this.emktBankBrach = emktBankBrach;
	}

	public tr.com.mkk.ksp.member.orm.MemberStatus getMemberStatus() {
		return this.memberStatus;
	}

	public void setMemberStatus(tr.com.mkk.ksp.member.orm.MemberStatus memberStatus) {
		this.memberStatus = memberStatus;
	}

	public void setMemberStatusDesc(tr.com.mkk.ksp.member.orm.MemberStatusDesc memberStatusDesc) {
		this.memberStatusDesc = memberStatusDesc;
	}

	public tr.com.mkk.ksp.member.orm.MemberStatusDesc getMemberStatusDesc() {
		return memberStatusDesc;
	}

	public Set getMbrMicDefs() {
		return this.mbrMicDefs;
	}

	public void setMbrMicDefs(Set mbrMicDefs) {
		this.mbrMicDefs = mbrMicDefs;
	}

	public Set getMbrNotes() {
		return this.mbrNotes;
	}

	public void setMbrNotes(Set mbrNotes) {
		this.mbrNotes = mbrNotes;
	}

	public Set getBankDetails() {
		return this.bankDetails;
	}

	public void setBankDetails(Set bankDetails) {
		this.bankDetails = bankDetails;
	}

	public Set getCertifiedMembers() {
		return this.certifiedMembers;
	}

	public void setCertifiedMembers(Set certifiedMembers) {
		this.certifiedMembers = certifiedMembers;
	}

	public Set getAddresses() {
		return this.addresses;
	}

	public void setAddresses(Set addresses) {
		this.addresses = addresses;
	}

	public String getHacizFlag() {
		return this.hacizFlag;
	}

	public void setHacizFlag(String hacizFlag) {
		this.hacizFlag = hacizFlag;
	}

	public String getEgks() {
		return egks;
	}

	public void setEgks(String egks) {
		this.egks = egks;
	}

	public String getEgksStat() {
		return egksStat;
	}

	public void setEgksStat(String egksStat) {
		this.egksStat = egksStat;
	}

	public String getPortal() {
		return portal;
	}

	public void setPortal(String portal) {
		this.portal = portal;
	}

	public String getCorrBankMbr() {
		return this.corrBankMbr;
	}

	public void setCorrBankMbr(String corrBankMbr) {
		this.corrBankMbr = corrBankMbr;
	}

	public String getCorrBankAcc() {
		return this.corrBankAcc;
	}

	public void setCorrBankAcc(String corrBankAcc) {
		this.corrBankAcc = corrBankAcc;
	}

	public String getCorrBankBranch() {
		return this.corrBankBranch;
	}

	public void setCorrBankBranch(String corrBankBranch) {
		this.corrBankBranch = corrBankBranch;
	}

	public String toString() {
		return new ToStringBuilder(this).append("objid", getObjid()).toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof Member))
			return false;
		Member castOther = (Member) other;
		return new EqualsBuilder().append(this.getObjid(), castOther.getObjid()).isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder().append(getObjid()).toHashCode();
	}

	public String getCustdClass() {
		return custdClass;
	}

	public void setCustdClass(String custdClass) {
		this.custdClass = custdClass;
	}

	public Set getMbrIssueClass() {
		return mbrIssueClass;
	}

	public void setMbrIssueClass(Set mbrIssueClass) {
		this.mbrIssueClass = mbrIssueClass;
	}

	public String getMt535() {
		return mt535;
	}

	public void setMt535(String mt535) {
		this.mt535 = mt535;
	}

	public String getMersisTitle() {
		return mersisTitle;
	}

	public void setMersisTitle(String mersisTitle) {
		this.mersisTitle = mersisTitle;
	}

	public String getGibTitle() {
		return gibTitle;
	}

	public void setGibTitle(String gibTitle) {
		this.gibTitle = gibTitle;
	}

	public String getHasOiAsyncService() {
		return hasOiAsyncService;
	}

	public boolean isOiAsyncService() {
		return StringUtils.equals(hasOiAsyncService, "1");
	}

	public void setHasOiAsyncService(String hasOiAsyncService) {
		this.hasOiAsyncService = hasOiAsyncService;
	}

	public String getLei() {
		return lei;
	}

	public void setLei(String lei) {
		this.lei = lei;
	}

	/**
	 * @return the memberShipFee
	 */
	public BigDecimal getMemberShipFee() {
		return memberShipFee;
	}

	/**
	 * @param memberShipFee the memberShipFee to set
	 */
	public void setMemberShipFee(BigDecimal memberShipFee) {
		this.memberShipFee = memberShipFee;
	}

	/**
	 * @return the memberShipFeeDate
	 */
	public Date getMemberShipFeeDate() {
		return memberShipFeeDate;
	}

	/**
	 * @param memberShipFeeDate the memberShipFeeDate to set
	 */
	public void setMemberShipFeeDate(Date memberShipFeeDate) {
		this.memberShipFeeDate = memberShipFeeDate;
	}

}