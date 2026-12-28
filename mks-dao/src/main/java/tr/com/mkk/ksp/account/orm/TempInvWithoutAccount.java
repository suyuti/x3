package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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

import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.member.orm.Sector;
import tr.com.mkk.ksp.member.orm.SubSector;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "TEMP_INV_WITHOUT_ACCOUNT")
@Where(clause = "RECORD_STATUS='A'")
public class TempInvWithoutAccount implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8456754364868343130L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@NotNull(message = "[TEMP_INV_WITHOUT_ACCOUNT] tablosundaki [REG_NO_OID] kolonu zorunlu bir alandır.")
	@Column(name = "REG_NO_OID")
	private String regNoOid;

	/** nullable persistent field */
	@Column(name = "FOREIGN_FLG")
	private String foreignFlg;

	/** nullable persistent field */
	@Column(name = "GERCEK_TUZEL")
	private String gercekTuzel;

	/** nullable persistent field */
	@Column(name = "TAXPAYER_TYPE")
	private String taxpayerType;

	/** nullable persistent field */
	@Column(name = "FIRST_NAME")
	private String firstName;

	/** nullable persistent field */
	@Column(name = "LAST_NAME")
	private String lastName;

	/** nullable persistent field */
	@Column(name = "MERNIS")
	private BigDecimal mernis;

	/** nullable persistent field */
	@Column(name = "FATHER_NAME")
	private String fatherName;

	/** nullable persistent field */
	@Column(name = "MOTHER_NAME")
	private String motherName;

	/** nullable persistent field */
	@Column(name = "BIRTH_DATE")
	private Date birthDate;

	/** nullable persistent field */
	@Column(name = "GENDER")
	private String gender;

	/** nullable persistent field */
	@Column(name = "TRD_REG_DEPT")
	private String trdRegDept;

	/** nullable persistent field */
	@Column(name = "TRD_REG_DATE")
	private Date trdRegDate;

	/** nullable persistent field */
	@Column(name = "TRD_REG_NO")
	private String trdRegNo;

	/** nullable persistent field */
	@Column(name = "MATCH_DATE")
	private Date matchDate;

	/** nullable persistent field */
	@Column(name = "TAX_NO")
	private String taxNo;

	/** nullable persistent field */
	@Column(name = "TITLE")
	private String title;

	/** nullable persistent field */
	@Column(name = "TAX_DEPT")
	private String taxDept;

	/** nullable persistent field */
	@Column(name = "LEI")
	private String lei;

	/** nullable persistent field */
	@NotNull(message = "[TEMP_INV_WITHOUT_ACCOUNT] tablosundaki [INV_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "INV_STAT")
	private String invStat;

	/** nullable persistent field */
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "BIRTH_PLACE")
	private String birthPlace;

	/** nullable persistent field */
	@Column(name = "ID_SERIAL")
	private String idSerial;

	/** nullable persistent field */
	@Column(name = "ID_SERIAL_NO")
	private String idSerialNo;

	/** nullable persistent field */
	@Column(name = "MERNIS_STAT_REASON")
	private String mernisStatReason;

	/** nullable persistent field */
	@Column(name = "MALIYE_STAT")
	private String maliyeStat;

	/** nullable persistent field */
	@Column(name = "ONLINE_CHECK")
	private String onlineCheck;

	/** nullable persistent field */
	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;

	/** nullable persistent field */
	@Column(name = "APPROVE_MSG_ID_OID")
	private String approveMsgIdOid;

	/** nullable persistent field */
	@Column(name = "DELETE_MSG_ID_OID")
	private String deleteMsgIdOid;

	/** nullable persistent field */
	@Column(name = "MSG_SEQ_NO")
	private BigDecimal msgSeqNo;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_ID_OID")
	private Member member;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "SECTOR_CODE_OID")
	private Sector sector;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "SUB_SECTOR_CODE_OID")
	private SubSector subSector;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "COUNTRY_CODE_OID")
	private Country country;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CITY_CODE_OID")
	private City city;

	/** persistent field */
	@OneToMany(mappedBy = "tempInvWithoutAccount", fetch = FetchType.LAZY)
	@Where(clause = "RECORD_STATUS='A'")
	private Set<TempAddress> address;

	@Column(name = "MK_FLAG")
	private String mkFlag;

	@Column(name = "MERSIS")
	private String mersis;

	@Column(name = "MERSIS_TITLE")
	private String mersisTitle;

	/** full constructor */
	public TempInvWithoutAccount(String regNoOid, String foreignFlg, String gercekTuzel, String taxpayerType, String firstName, String lastName,
	        BigDecimal mernis, String fatherName, String motherName, Date birthDate, String gender, String trdRegDept, Date trdRegDate,
	        String trdRegNo, Date matchDate, String taxNo, String title, String taxDept, String lei, String invStat, String opStat,
	        String birthPlace, String idSerial, String idSerialNo, String mernisStatReason, String maliyeStat, String onlineCheck,
	        String entryMsgIdOid, String approveMsgIdOid, BigDecimal msgSeqNo, String recordStatus,  
	         tr.com.mkk.ksp.member.orm.Member member, tr.com.mkk.ksp.member.orm.Sector sector,
	        tr.com.mkk.ksp.member.orm.SubSector subSector, tr.com.mkk.ksp.account.orm.Country country,
	        tr.com.mkk.ksp.account.orm.City city, Set address) {
		this.regNoOid = regNoOid;
		this.foreignFlg = foreignFlg;
		this.gercekTuzel = gercekTuzel;
		this.taxpayerType = taxpayerType;
		this.firstName = firstName;
		this.lastName = lastName;
		this.mernis = mernis;
		this.fatherName = fatherName;
		this.motherName = motherName;
		this.birthDate = birthDate;
		this.gender = gender;
		this.trdRegDept = trdRegDept;
		this.trdRegDate = trdRegDate;
		this.trdRegNo = trdRegNo;
		this.matchDate = matchDate;
		this.taxNo = taxNo;
		this.title = title;
		this.taxDept = taxDept;
		this.lei = lei;
		this.invStat = invStat;
		this.opStat = opStat;
		this.birthPlace = birthPlace;
		this.idSerial = idSerial;
		this.idSerialNo = idSerialNo;
		this.mernisStatReason = mernisStatReason;
		this.maliyeStat = maliyeStat;
		this.onlineCheck = onlineCheck;
		this.entryMsgIdOid = entryMsgIdOid;
		this.approveMsgIdOid = approveMsgIdOid;
		this.msgSeqNo = msgSeqNo;
		this.recordStatus = recordStatus;

		this.member = member;
		this.sector = sector;
		this.subSector = subSector;
		this.country = country;
		this.city = city;
		this.address = address;
	}

	/** default constructor */
	public TempInvWithoutAccount() {
	}

	/** minimal constructor */
	public TempInvWithoutAccount(Set address) {
		this.address = address;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRegNoOid() {
		return this.regNoOid;
	}

	public void setRegNoOid(String regNoOid) {
		this.regNoOid = regNoOid;
	}

	public String getForeignFlg() {
		return this.foreignFlg;
	}

	public void setForeignFlg(String foreignFlg) {
		this.foreignFlg = foreignFlg;
	}

	public String getGercekTuzel() {
		return this.gercekTuzel;
	}

	public void setGercekTuzel(String gercekTuzel) {
		this.gercekTuzel = gercekTuzel;
	}

	public String getTaxpayerType() {
		return this.taxpayerType;
	}

	public void setTaxpayerType(String taxpayerType) {
		this.taxpayerType = taxpayerType;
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

	public BigDecimal getMernis() {
		return this.mernis;
	}

	public void setMernis(BigDecimal mernis) {
		this.mernis = mernis;
	}

	public String getFatherName() {
		return this.fatherName;
	}

	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}

	public String getMotherName() {
		return this.motherName;
	}

	public void setMotherName(String motherName) {
		this.motherName = motherName;
	}

	public Date getBirthDate() {
		return this.birthDate;
	}

	public void setBirthDate(Date birthDate) {
		this.birthDate = birthDate;
	}

	public String getGender() {
		return this.gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getTrdRegDept() {
		return this.trdRegDept;
	}

	public void setTrdRegDept(String trdRegDept) {
		this.trdRegDept = trdRegDept;
	}

	public Date getTrdRegDate() {
		return this.trdRegDate;
	}

	public void setTrdRegDate(Date trdRegDate) {
		this.trdRegDate = trdRegDate;
	}

	public String getTrdRegNo() {
		return this.trdRegNo;
	}

	public void setTrdRegNo(String trdRegNo) {
		this.trdRegNo = trdRegNo;
	}

	public Date getMatchDate() {
		return this.matchDate;
	}

	public void setMatchDate(Date matchDate) {
		this.matchDate = matchDate;
	}

	public String getTaxNo() {
		return this.taxNo;
	}

	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
	}

	public String getTitle() {
		return this.title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getTaxDept() {
		return this.taxDept;
	}

	public void setTaxDept(String taxDept) {
		this.taxDept = taxDept;
	}

	public String getLei() {
		return this.lei;
	}

	public void setLei(String lei) {
		this.lei = lei;
	}

	public String getInvStat() {
		return this.invStat;
	}

	public void setInvStat(String invStat) {
		this.invStat = invStat;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getBirthPlace() {
		return this.birthPlace;
	}

	public void setBirthPlace(String birthPlace) {
		this.birthPlace = birthPlace;
	}

	public String getIdSerial() {
		return this.idSerial;
	}

	public void setIdSerial(String idSerial) {
		this.idSerial = idSerial;
	}

	public String getIdSerialNo() {
		return this.idSerialNo;
	}

	public void setIdSerialNo(String idSerialNo) {
		this.idSerialNo = idSerialNo;
	}

	public String getMernisStatReason() {
		return this.mernisStatReason;
	}

	public void setMernisStatReason(String mernisStatReason) {
		this.mernisStatReason = mernisStatReason;
	}

	public String getMaliyeStat() {
		return this.maliyeStat;
	}

	public void setMaliyeStat(String maliyeStat) {
		this.maliyeStat = maliyeStat;
	}

	public String getOnlineCheck() {
		return this.onlineCheck;
	}

	public void setOnlineCheck(String onlineCheck) {
		this.onlineCheck = onlineCheck;
	}

	public String getEntryMsgIdOid() {
		return this.entryMsgIdOid;
	}

	public void setEntryMsgIdOid(String entryMsgIdOid) {
		this.entryMsgIdOid = entryMsgIdOid;
	}

	public String getApproveMsgIdOid() {
		return this.approveMsgIdOid;
	}

	public void setApproveMsgIdOid(String approveMsgIdOid) {
		this.approveMsgIdOid = approveMsgIdOid;
	}

	public BigDecimal getMsgSeqNo() {
		return this.msgSeqNo;
	}

	public void setMsgSeqNo(BigDecimal msgSeqNo) {
		this.msgSeqNo = msgSeqNo;
	}

	public String getDeleteMsgIdOid() {
		return deleteMsgIdOid;
	}

	public void setDeleteMsgIdOid(String deleteMsgIdOid) {
		this.deleteMsgIdOid = deleteMsgIdOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.member.orm.Member getMember() {
		return this.member;
	}

	public void setMember(tr.com.mkk.ksp.member.orm.Member member) {
		this.member = member;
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

	public tr.com.mkk.ksp.account.orm.Country getCountry() {
		return this.country;
	}

	public void setCountry(tr.com.mkk.ksp.account.orm.Country country) {
		this.country = country;
	}

	public tr.com.mkk.ksp.account.orm.City getCity() {
		return this.city;
	}

	public void setCity(tr.com.mkk.ksp.account.orm.City city) {
		this.city = city;
	}

	public Set getAddress() {
		return this.address;
	}

	public void setAddress(Set address) {
		this.address = address;
	}

	public String getMkFlag() {
		return mkFlag;
	}

	public void setMkFlag(String mkFlag) {
		this.mkFlag = mkFlag;
	}

	public String getMersis() {
		return mersis;
	}

	public void setMersis(String mersis) {
		this.mersis = mersis;
	}

	public String getMersisTitle() {
		return mersisTitle;
	}

	public void setMersisTitle(String mersisTitle) {
		this.mersisTitle = mersisTitle;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof TempInvWithoutAccount))
			return false;
		TempInvWithoutAccount castOther = (TempInvWithoutAccount) other;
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
