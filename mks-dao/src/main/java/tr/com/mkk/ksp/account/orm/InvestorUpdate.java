package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.member.orm.Sector;
import tr.com.mkk.ksp.member.orm.SubSector;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "INVESTORS_UPDATE")
@Where(clause = "RECORD_STATUS='A'")
public class InvestorUpdate implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "MERNIS")
	private BigDecimal mernis;

	/** nullable persistent field */
	@Column(name = "STATUS_CODE")
	private String statusCode;

	/** nullable persistent field */
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;
	/** nullable persistent field */
	
	@Column(name = "OI_MSG_ID_OID")
	private String oiMsgIdOid;
	
	 

	/** nullable persistent field */
	@Column(name = "ENT_MBR_USERCODE_OID")
	private String entMbrUserOid;

	/** nullable persistent field */
	@Column(name = "APP_MBR_USERCODE_OID")
	private String appMbrUserOid;

	/** persistent field */
	@NotNull(message = "[INVESTORS_UPDATE] tablosundaki [FOREIGN_FLG] kolonu zorunlu bir alandır.")
	@Column(name = "FOREIGN_FLG")
	private String foreignFlg;

	/** persistent field */
	@NotNull(message = "[INVESTORS_UPDATE] tablosundaki [GERCEK_TUZEL] kolonu zorunlu bir alandır.")
	@Column(name = "GERCEK_TUZEL")
	private String gercekTuzel;

	/** nullable persistent field */
	@Column(name = "PARTNER_PCT")
	private BigDecimal partnerPct;

	/** nullable persistent field */
	@Column(name = "OLD_TAXPAYER_TYPE")
	private String oldTaxpayerType;

	/** nullable persistent field */
	@Column(name = "OLD_TAX_NO")
	private String oldTaxNo;

	/** nullable persistent field */
	@Column(name = "OLD_FIRST_NAME")
	private String oldFirstName;

	/** nullable persistent field */
	@Column(name = "OLD_LAST_NAME")
	private String oldLastName;

	/** nullable persistent field */
	@Column(name = "OLD_FATHER_NAME")
	private String oldFatherName;

	/** nullable persistent field */
	@Column(name = "OLD_MOTHER_NAME")
	private String oldMotherName;

	/** nullable persistent field */
	@Column(name = "OLD_BIRTH_DATE")
	@Convert(converter = DateStringConverter.class)
	private String oldBirthDate;

	/** nullable persistent field */
	@Column(name = "OLD_GENDER")
	private String oldGender;

	/** nullable persistent field */
	@Column(name = "OLD_BIRTH_PLACE")
	private String oldBirthPlace;

	/** nullable persistent field */
	@Column(name = "OLD_ID_SERIAL_NO")
	private String oldIdSerialNo;

	/** nullable persistent field */
	@Column(name = "OLD_TITLE")
	private String oldTitle;

	/** nullable persistent field */
	@Column(name = "OLD_LEI")
	private String oldLei;

	/** nullable persistent field */
	@Column(name = "OLD_TAX_DEPT")
	private String oldTaxDept;

	/** nullable persistent field */
	@Column(name = "NEW_TAXPAYER_TYPE")
	private String newTaxpayerType;

	/** nullable persistent field */
	@Column(name = "NEW_TAX_NO")
	private String newTaxNo;

	/** nullable persistent field */
	@Column(name = "NEW_FIRST_NAME")
	private String newFirstName;

	/** nullable persistent field */
	@Column(name = "NEW_LAST_NAME")
	private String newLastName;

	/** nullable persistent field */
	@Column(name = "NEW_FATHER_NAME")
	private String newFatherName;

	/** nullable persistent field */
	@Column(name = "NEW_MOTHER_NAME")
	private String newMotherName;

	/** nullable persistent field */
	@Column(name = "NEW_BIRTH_DATE")
	@Convert(converter = DateStringConverter.class)
	private String newBirthDate;

	/** nullable persistent field */
	@Column(name = "NEW_GENDER")
	private String newGender;

	/** nullable persistent field */
	@Column(name = "NEW_BIRTH_PLACE")
	private String newBirthPlace;

	/** nullable persistent field */
	@Column(name = "NEW_ID_SERIAL_NO")
	private String newIdSerialNo;

	/** nullable persistent field */
	@Column(name = "NEW_TITLE")
	private String newTitle;

	/** nullable persistent field */
	@Column(name = "NEW_LEI")
	private String newLei;

	/** nullable persistent field */
	@Column(name = "NEW_TAX_DEPT")
	private String newTaxDept;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@NotNull(message = "[INVESTORS_UPDATE] tablosundaki [QUERY_FLAG] kolonu zorunlu bir alandır.")
	@Column(name = "QUERY_FLAG")
	private int queryFlag;

	/** nullable persistent field */
	@Column(name = "CANCEL_MSG_ID_OID")
	private String cancelMsgIdOid;

	/** nullable persistent field */
	@Column(name = "DESCRIPTION")
	private String description;

	/** nullable persistent field */
	@Column(name = "OLD_MK_FLAG")
	private String oldMkFlag;

	/** nullable persistent field */
	@Column(name = "NEW_MK_FLAG")
	private String newMkFlag;

	/** nullable persistent field */
	@Column(name = "OLD_MERSIS")
	private String oldMersis;

	/** nullable persistent field */
	@Column(name = "NEW_MERSIS")
	private String newMersis;

	/** nullable persistent field */
	@Column(name = "OLD_MERSIS_TITLE")
	private String oldMersisTitle;

	/** nullable persistent field */
	@Column(name = "NEW_MERSIS_TITLE")
	private String newMersisTitle;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "UPDATING_MBR_ID_OID")
	private Member mbrIdOid;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REG_NO_OID")
	private Investor regNoOid;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "OLD_SECTOR_CODE_OID")
	private Sector oldSector;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "OLD_SUB_SECTOR_CODE_OID")
	private SubSector oldSubSector;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "OLD_COUNTRY_CODE_OID")
	private Country oldCountry;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "NEW_SECTOR_CODE_OID")
	private Sector newSector;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "NEW_SUB_SECTOR_CODE_OID")
	private SubSector newSubSector;
	
	/** nullable persistent field */
	@Column(name = "OLD_MERNIS")
	private String oldMernis;

	/** nullable persistent field */
	@Column(name = "NEW_MERNIS")
	private String newMernis;
	
	/** nullable persistent field */
	@Column(name = "OLD_GERCEK_TUZEL")
	private String oldGercekTuzel;

	/** nullable persistent field */
	@Column(name = "NEW_GERCEK_TUZEL")
	private String newGercekTuzel;
	
	/** nullable persistent field */
	@Column(name = "OLD_FOREIGN_FLG")
	private String oldForeignFlg;

	/** nullable persistent field */
	@Column(name = "NEW_FOREIGN_FLG")
	private String newForeignFlg;
	
	
	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "NEW_COUNTRY_CODE_OID")
	private Country newCountry;

	/** full constructor */
	public InvestorUpdate(BigDecimal mernis, String statusCode, String msgIdOid,String oiMsgIdOid, String entMbrUserOid, String appMbrUserOid, String foreignFlg,
	        String gercekTuzel, BigDecimal partnerPct, String oldTaxpayerType, String oldTaxNo, String oldFirstName, String oldLastName,
	        String oldFatherName, String oldMotherName, String oldBirthDate, String oldGender, String oldBirthPlace, String oldIdSerialNo,
	        String oldTitle, String oldLei, String oldTaxDept,
	        String newTaxpayerType, String newTaxNo, String newFirstName, String newLastName, String newFatherName, String newMotherName,
	        String newBirthDate, String newGender, String newBirthPlace, String newIdSerialNo, String newTitle, String newLei, String newTaxDept, String recordStatus,
	         tr.com.mkk.ksp.member.orm.Member mbrIdOid, tr.com.mkk.ksp.account.orm.Investor regNoOid,
	        tr.com.mkk.ksp.member.orm.Sector oldSector, tr.com.mkk.ksp.member.orm.SubSector oldSubSector,
	        tr.com.mkk.ksp.account.orm.Country oldCountry, tr.com.mkk.ksp.member.orm.Sector newSector,
	        tr.com.mkk.ksp.member.orm.SubSector newSubSector, tr.com.mkk.ksp.account.orm.Country newCountry) {
		this.mernis = mernis;
		this.statusCode = statusCode;
		this.msgIdOid = msgIdOid;
		this.oiMsgIdOid = oiMsgIdOid;
		this.entMbrUserOid = entMbrUserOid;
		this.appMbrUserOid = appMbrUserOid;
		this.foreignFlg = foreignFlg;
		this.gercekTuzel = gercekTuzel;
		this.partnerPct = partnerPct;
		this.oldTaxpayerType = oldTaxpayerType;
		this.oldTaxNo = oldTaxNo;
		this.oldFirstName = oldFirstName;
		this.oldLastName = oldLastName;
		this.oldFatherName = oldFatherName;
		this.oldMotherName = oldMotherName;
		this.oldBirthDate = oldBirthDate;
		this.oldGender = oldGender;
		this.oldBirthPlace = oldBirthPlace;
		this.oldIdSerialNo = oldIdSerialNo;
		this.oldTitle = oldTitle;
		this.oldLei = oldLei;
		this.oldTaxDept = oldTaxDept;
		this.newTaxpayerType = newTaxpayerType;
		this.newTaxNo = newTaxNo;
		this.newFirstName = newFirstName;
		this.newLastName = newLastName;
		this.newFatherName = newFatherName;
		this.newMotherName = newMotherName;
		this.newBirthDate = newBirthDate;
		this.newGender = newGender;
		this.newBirthPlace = newBirthPlace;
		this.newIdSerialNo = newIdSerialNo;
		this.newTitle = newTitle;
		this.newLei = newLei;
		this.newTaxDept = newTaxDept;
		this.recordStatus = recordStatus;

		this.mbrIdOid = mbrIdOid;
		this.regNoOid = regNoOid;
		this.oldSector = oldSector;
		this.oldSubSector = oldSubSector;
		this.oldCountry = oldCountry;
		this.newSector = newSector;
		this.newSubSector = newSubSector;
		this.newCountry = newCountry;
	}

	/** default constructor */
	public InvestorUpdate() {
	}

	/** minimal constructor */
	public InvestorUpdate(String foreignFlg, String gercekTuzel, tr.com.mkk.ksp.member.orm.Member mbrIdOid,
	        tr.com.mkk.ksp.account.orm.Investor regNoOid) {
		this.foreignFlg = foreignFlg;
		this.gercekTuzel = gercekTuzel;
		this.mbrIdOid = mbrIdOid;
		this.regNoOid = regNoOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getOldMersis() {
		return this.oldMersis;
	}

	public void setOldMersis(String oldMersis) {
		this.oldMersis = oldMersis;
	}

	public String getNewMersis() {
		return this.newMersis;
	}

	public void setNewMersis(String newMersis) {
		this.newMersis = newMersis;
	}

	public String getOldMersisTitle() {
		return this.oldMersisTitle;
	}

	public void setOldMersisTitle(String oldMersisTitle) {
		this.oldMersisTitle = oldMersisTitle;
	}

	public String getNewMersisTitle() {
		return this.newMersisTitle;
	}

	public void setNewMersisTitle(String newMersisTitle) {
		this.newMersisTitle = newMersisTitle;
	}

	public BigDecimal getMernis() {
		return this.mernis;
	}

	public void setMernis(BigDecimal mernis) {
		this.mernis = mernis;
	}

	public String getStatusCode() {
		return this.statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}
	
	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public void setOiMsgIdOid(String oiMsgIdOid) {
		this.oiMsgIdOid = oiMsgIdOid;
	}
	public String getOiMsgIdOid() {
		return this.oiMsgIdOid;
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

	public BigDecimal getPartnerPct() {
		return this.partnerPct;
	}

	public void setPartnerPct(BigDecimal partnerPct) {
		this.partnerPct = partnerPct;
	}

	public String getOldTaxpayerType() {
		return this.oldTaxpayerType;
	}

	public void setOldTaxpayerType(String oldTaxpayerType) {
		this.oldTaxpayerType = oldTaxpayerType;
	}

	public String getOldTaxNo() {
		return this.oldTaxNo;
	}

	public void setOldTaxNo(String oldTaxNo) {
		this.oldTaxNo = oldTaxNo;
	}

	public String getOldFirstName() {
		return this.oldFirstName;
	}

	public void setOldFirstName(String oldFirstName) {
		this.oldFirstName = oldFirstName;
	}

	public String getOldLastName() {
		return this.oldLastName;
	}

	public void setOldLastName(String oldLastName) {
		this.oldLastName = oldLastName;
	}

	public String getOldFatherName() {
		return this.oldFatherName;
	}

	public void setOldFatherName(String oldFatherName) {
		this.oldFatherName = oldFatherName;
	}

	public String getOldMotherName() {
		return this.oldMotherName;
	}

	public void setOldMotherName(String oldMotherName) {
		this.oldMotherName = oldMotherName;
	}

	public String getOldBirthDate() {
		return this.oldBirthDate;
	}

	public void setOldBirthDate(String oldBirthDate) {
		this.oldBirthDate = oldBirthDate;
	}

	public String getOldGender() {
		return this.oldGender;
	}

	public void setOldGender(String oldGender) {
		this.oldGender = oldGender;
	}

	public String getOldBirthPlace() {
		return this.oldBirthPlace;
	}

	public void setOldBirthPlace(String oldBirthPlace) {
		this.oldBirthPlace = oldBirthPlace;
	}

	public String getOldIdSerialNo() {
		return this.oldIdSerialNo;
	}

	public void setOldIdSerialNo(String oldIdSerialNo) {
		this.oldIdSerialNo = oldIdSerialNo;
	}

	public String getOldTitle() {
		return this.oldTitle;
	}

	public void setOldTitle(String oldTitle) {
		this.oldTitle = oldTitle;
	}

	public String getOldLei() {
		return this.oldLei;
	}

	public void setOldLei(String oldLei) {
		this.oldLei = oldLei;
	}

	public String getOldTaxDept() {
		return this.oldTaxDept;
	}

	public void setOldTaxDept(String oldTaxDept) {
		this.oldTaxDept = oldTaxDept;
	}

	public String getNewTaxpayerType() {
		return this.newTaxpayerType;
	}

	public void setNewTaxpayerType(String newTaxpayerType) {
		this.newTaxpayerType = newTaxpayerType;
	}

	public String getNewTaxNo() {
		return this.newTaxNo;
	}

	public void setNewTaxNo(String newTaxNo) {
		this.newTaxNo = newTaxNo;
	}

	public String getNewFirstName() {
		return this.newFirstName;
	}

	public void setNewFirstName(String newFirstName) {
		this.newFirstName = newFirstName;
	}

	public String getNewLastName() {
		return this.newLastName;
	}

	public void setNewLastName(String newLastName) {
		this.newLastName = newLastName;
	}

	public String getNewFatherName() {
		return this.newFatherName;
	}

	public void setNewFatherName(String newFatherName) {
		this.newFatherName = newFatherName;
	}

	public String getNewMotherName() {
		return this.newMotherName;
	}

	public void setNewMotherName(String newMotherName) {
		this.newMotherName = newMotherName;
	}

	public String getNewBirthDate() {
		return this.newBirthDate;
	}

	public void setNewBirthDate(String newBirthDate) {
		this.newBirthDate = newBirthDate;
	}

	public String getNewGender() {
		return this.newGender;
	}

	public void setNewGender(String newGender) {
		this.newGender = newGender;
	}

	public String getNewBirthPlace() {
		return this.newBirthPlace;
	}

	public void setNewBirthPlace(String newBirthPlace) {
		this.newBirthPlace = newBirthPlace;
	}

	public String getNewIdSerialNo() {
		return this.newIdSerialNo;
	}

	public void setNewIdSerialNo(String newIdSerialNo) {
		this.newIdSerialNo = newIdSerialNo;
	}

	public String getNewTitle() {
		return this.newTitle;
	}

	public void setNewTitle(String newTitle) {
		this.newTitle = newTitle;
	}

	public String getNewLei() {
		return this.newLei;
	}

	public void setNewLei(String newLei) {
		this.newLei = newLei;
	}

	public String getNewTaxDept() {
		return this.newTaxDept;
	}

	public void setNewTaxDept(String newTaxDept) {
		this.newTaxDept = newTaxDept;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.member.orm.Member getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(tr.com.mkk.ksp.member.orm.Member mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public tr.com.mkk.ksp.account.orm.Investor getRegNoOid() {
		return this.regNoOid;
	}

	public void setRegNoOid(tr.com.mkk.ksp.account.orm.Investor regNoOid) {
		this.regNoOid = regNoOid;
	}

	public tr.com.mkk.ksp.member.orm.Sector getOldSector() {
		return this.oldSector;
	}

	public void setOldSector(tr.com.mkk.ksp.member.orm.Sector oldSector) {
		this.oldSector = oldSector;
	}

	public tr.com.mkk.ksp.member.orm.SubSector getOldSubSector() {
		return this.oldSubSector;
	}

	public void setOldSubSector(tr.com.mkk.ksp.member.orm.SubSector oldSubSector) {
		this.oldSubSector = oldSubSector;
	}

	public tr.com.mkk.ksp.account.orm.Country getOldCountry() {
		return this.oldCountry;
	}

	public void setOldCountry(tr.com.mkk.ksp.account.orm.Country oldCountry) {
		this.oldCountry = oldCountry;
	}

	public tr.com.mkk.ksp.member.orm.Sector getNewSector() {
		return this.newSector;
	}

	public void setNewSector(tr.com.mkk.ksp.member.orm.Sector newSector) {
		this.newSector = newSector;
	}

	public tr.com.mkk.ksp.member.orm.SubSector getNewSubSector() {
		return this.newSubSector;
	}

	public void setNewSubSector(tr.com.mkk.ksp.member.orm.SubSector newSubSector) {
		this.newSubSector = newSubSector;
	}

	public tr.com.mkk.ksp.account.orm.Country getNewCountry() {
		return this.newCountry;
	}

	public void setNewCountry(tr.com.mkk.ksp.account.orm.Country newCountry) {
		this.newCountry = newCountry;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof InvestorUpdate))
			return false;
		InvestorUpdate castOther = (InvestorUpdate) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getAppMbrUserOid() {
		return appMbrUserOid;
	}

	public void setAppMbrUserOid(String appMbrUserOid) {
		this.appMbrUserOid = appMbrUserOid;
	}

	public String getEntMbrUserOid() {
		return entMbrUserOid;
	}

	public void setEntMbrUserOid(String entMbrUserOid) {
		this.entMbrUserOid = entMbrUserOid;
	}

	public String getCancelMsgIdOid() {
		return cancelMsgIdOid;
	}

	public void setCancelMsgIdOid(String cancelMsgIdOid) {
		this.cancelMsgIdOid = cancelMsgIdOid;
	}

	public int getQueryFlag() {
		return queryFlag;
	}

	public void setQueryFlag(int queryFlag) {
		this.queryFlag = queryFlag;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getOldMkFlag() {
		return oldMkFlag;
	}

	public void setOldMkFlag(String oldMkFlag) {
		this.oldMkFlag = oldMkFlag;
	}

	public String getNewMkFlag() {
		return newMkFlag;
	}

	public void setNewMkFlag(String newMkFlag) {
		this.newMkFlag = newMkFlag;
	}

	/**
	 * @return the oldMernis
	 */
	public String getOldMernis() {
		return oldMernis;
	}

	/**
	 * @param oldMernis the oldMernis to set
	 */
	public void setOldMernis(String oldMernis) {
		this.oldMernis = oldMernis;
	}

	/**
	 * @return the newMernis
	 */
	public String getNewMernis() {
		return newMernis;
	}

	/**
	 * @param newMernis the newMernis to set
	 */
	public void setNewMernis(String newMernis) {
		this.newMernis = newMernis;
	}

	/**
	 * @return the oldGercekTuzel
	 */
	public String getOldGercekTuzel() {
		return oldGercekTuzel;
	}

	/**
	 * @param oldGercekTuzel the oldGercekTuzel to set
	 */
	public void setOldGercekTuzel(String oldGercekTuzel) {
		this.oldGercekTuzel = oldGercekTuzel;
	}

	/**
	 * @return the newGercekTuzel
	 */
	public String getNewGercekTuzel() {
		return newGercekTuzel;
	}

	/**
	 * @param newGercekTuzel the newGercekTuzel to set
	 */
	public void setNewGercekTuzel(String newGercekTuzel) {
		this.newGercekTuzel = newGercekTuzel;
	}

	/**
	 * @return the oldForeignFlg
	 */
	public String getOldForeignFlg() {
		return oldForeignFlg;
	}

	/**
	 * @param oldForeignFlg the oldForeignFlg to set
	 */
	public void setOldForeignFlg(String oldForeignFlg) {
		this.oldForeignFlg = oldForeignFlg;
	}

	/**
	 * @return the newForeignFlg
	 */
	public String getNewForeignFlg() {
		return newForeignFlg;
	}

	/**
	 * @param newForeignFlg the newForeignFlg to set
	 */
	public void setNewForeignFlg(String newForeignFlg) {
		this.newForeignFlg = newForeignFlg;
	}
	
	

}