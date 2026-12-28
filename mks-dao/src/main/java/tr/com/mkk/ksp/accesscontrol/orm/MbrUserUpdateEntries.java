package tr.com.mkk.ksp.accesscontrol.orm;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MBR_USER_UPDATE_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class MbrUserUpdateEntries implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6733648700490979322L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "MBR_USERCODE_OID")
	private String mbrUserCodeOid;

	/** nullable persistent field */
	@NotNull(message = "[MBR_USER_UPDATE_ENTRIES] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** nullable persistent field */
	@NotNull(message = "[MBR_USER_UPDATE_ENTRIES] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "FIRST_NAME")
	private String firstName;

	/** nullable persistent field */
	@NotNull(message = "[MBR_USER_UPDATE_ENTRIES] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_USER_TYPE")
	private MbrUserType mbrUserType;

	/** nullable persistent field */
	@Column(name = "LAST_NAME")
	private String lastName;

	/** nullable persistent field */
	@Column(name = "USER_TITLE")
	private String title;

	/** nullable persistent field */
	@Column(name = "MERNIS")
	private Long mernis;

	/** nullable persistent field */
	@Column(name = "COUNTRY_CODE_OID")
	private String countryCodeOid;

	/** nullable persistent field */
	@Column(name = "TEL")
	private String tel;

	/** nullable persistent field */
	@Column(name = "EMAIL")
	private String email;

	/** nullable persistent field */
	@Column(name = "CERT_ID_OID")
	private String certIdOid;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ENT_MBR_USER_CODE_OID")
	private MbrUser entMbrUserCode;

	@NotNull(message = "[MBR_USER_UPDATE_ENTRIES] tablosundaki [ENTRANCE_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "ENTRANCE_DATE")
	@Convert(converter = DateStringConverter.class)
	private String entranceDate;

	@Column(name = "APP_MBR_USR_CODE_OID")
	private String appMbrUserCodeOid;

	@Column(name = "APPROVAL_DATE")
	@Convert(converter = DateStringConverter.class)
	private String approvalDate;

	@Column(name = "UPDATE_MBR_ID_OID")
	private String updateMbrIdOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "MBR_TITLE")
	private String mbrTitle;

	/** nullable persistent field */
	@Column(name = "MBR_USER_OP_STAT")
	private String mbrUserOpStat;

	@Column(name = "MBR_USER_OP_STAT_SUB_TYPE")
	private String mbrUserOpStatSubType;

	/** nullable persisten field */
	@Column(name = "AGENT_TYPE_OID")
	private String agentTypeOid;

	@Column(name = "APPROVAL_TIME")
	private String approvalTime;

	@Column(name = "ENTRANCE_TIME")
	private String entranceTime;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "DEPARTMENT_OID")
	private Department departmentInfo;

	@Column(name = "NOTE")
	private String note;

	@Column(name = "NOTE_DATE")
	private Date noteDate;

	@Column(name = "PORTAL_USER")
	private String portalUser;

	@Column(name = "EGKS_USER")
	private String egksUser;

	@Column(name = "VERIFY")
	private String verify;
	
	@Column(name = "CERT_END_DATE")
	@Convert(converter = DateStringConverter.class)
	private String certEndDate;

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public Date getNoteDate() {
		return noteDate;
	}

	public void setNoteDate(Date noteDate) {
		this.noteDate = noteDate;
	}

	public MbrUserUpdateEntries() {
	}

	/**
	 * @return Returns the mbrTitle.
	 */
	public String getMbrTitle() {
		return mbrTitle;
	}

	/**
	 * @param mbrTitle The mbrTitle to set.
	 */
	public void setMbrTitle(String mbrTitle) {
		this.mbrTitle = mbrTitle;
	}

	/**
	 * @return Returns the mbrUserOpStat.
	 */
	public String getMbrUserOpStat() {
		return mbrUserOpStat;
	}

	/**
	 * @param mbrUserOpStat The mbrUserOpStat to set.
	 */
	public void setMbrUserOpStat(String mbrUserOpStat) {
		this.mbrUserOpStat = mbrUserOpStat;
	}

	/**
	 * @return Returns the updateMbrIdOid.
	 */
	public String getUpdateMbrIdOid() {
		return updateMbrIdOid;
	}

	/**
	 * @param updateMbrIdOid The updateMbrIdOid to set.
	 */
	public void setUpdateMbrIdOid(String updateMbrIdOid) {
		this.updateMbrIdOid = updateMbrIdOid;
	}

	/**
	 * @return Returns the appMbrUserCodeOid.
	 */
	public String getAppMbrUserCodeOid() {
		return appMbrUserCodeOid;
	}

	/**
	 * @param appMbrUserCodeOid The appMbrUserCodeOid to set.
	 */
	public void setAppMbrUserCodeOid(String appMbrUserCodeOid) {
		this.appMbrUserCodeOid = appMbrUserCodeOid;
	}

	/**
	 * @return Returns the approvalDate.
	 */
	public String getApprovalDate() {
		return approvalDate;
	}

	/**
	 * @param approvalDate The approvalDate to set.
	 */
	public void setApprovalDate(String approvalDate) {
		this.approvalDate = approvalDate;
	}

	/**
	 * @return Returns the certIdOid.
	 */
	public String getCertIdOid() {
		return certIdOid;
	}

	/**
	 * @param certIdOid The certIdOid to set.
	 */
	public void setCertIdOid(String certIdOid) {
		this.certIdOid = certIdOid;
	}

	/**
	 * @return Returns the countryCodeOid.
	 */
	public String getCountryCodeOid() {
		return countryCodeOid;
	}

	/**
	 * @param countryCodeOid The countryCodeOid to set.
	 */
	public void setCountryCodeOid(String countryCodeOid) {
		this.countryCodeOid = countryCodeOid;
	}

	/**
	 * @return Returns the email.
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @param email The email to set.
	 */
	public void setEmail(String email) {
		this.email = email;
	}

	/**
	 * @return Returns the entMbrUserCodeOid.
	 */
	public MbrUser getEntMbrUserCode() {
		return entMbrUserCode;
	}

	/**
	 * @param entMbrUserCodeOid The entMbrUserCodeOid to set.
	 */
	public void setEntMbrUserCode(MbrUser entMbrUserCode) {
		this.entMbrUserCode = entMbrUserCode;
	}

	/**
	 * @return Returns the entranceDate.
	 */
	public String getEntranceDate() {
		return entranceDate;
	}

	/**
	 * @param entranceDate The entranceDate to set.
	 */
	public void setEntranceDate(String entranceDate) {
		this.entranceDate = entranceDate;
	}

	/**
	 * @return Returns the firstName.
	 */
	public String getFirstName() {
		return firstName;
	}

	/**
	 * @param firstName The firstName to set.
	 */
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	/**
	 * @return Returns the lastName.
	 */
	public String getLastName() {
		return lastName;
	}

	/**
	 * @param lastName The lastName to set.
	 */
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	/**
	 * @return Returns the mbrIdOid.
	 */
	public String getMbrIdOid() {
		return mbrIdOid;
	}

	/**
	 * @param mbrIdOid The mbrIdOid to set.
	 */
	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	/**
	 * @return Returns the mbrUserCodeOid.
	 */
	public String getMbrUserCodeOid() {
		return mbrUserCodeOid;
	}

	/**
	 * @param mbrUserCodeOid The mbrUserCodeOid to set.
	 */
	public void setMbrUserCodeOid(String mbrUserCodeOid) {
		this.mbrUserCodeOid = mbrUserCodeOid;
	}

	/**
	 * @return Returns the mernis.
	 */
	public Long getMernis() {
		return mernis;
	}

	/**
	 * @param mernis The mernis to set.
	 */
	public void setMernis(Long mernis) {
		this.mernis = mernis;
	}

	/**
	 * @return Returns the objid.
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @param objid The objid to set.
	 */
	public void setObjid(String objid) {
		this.objid = objid;
	}

	/**
	 * @return Returns the opStat.
	 */
	public String getOpStat() {
		return opStat;
	}

	/**
	 * @param opStat The opStat to set.
	 */
	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	/**
	 * @return Returns the opType.
	 */
	public String getOpType() {
		return opType;
	}

	/**
	 * @param opType The opType to set.
	 */
	public void setOpType(String opType) {
		this.opType = opType;
	}

	/**
	 * @return Returns the recordStatus.
	 */
	public String getRecordStatus() {
		return recordStatus;
	}

	/**
	 * @param recordStatus The recordStatus to set.
	 */
	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getVerify() {
		return verify;
	}

	public void setVerify(String verify) {
		this.verify = verify;
	}

	/**
	 * @return Returns the tel.
	 */
	public String getTel() {
		return tel;
	}

	/**
	 * @param tel The tel to set.
	 */
	public void setTel(String tel) {
		this.tel = tel;
	}

	/**
	 * @return Returns the title.
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * @param title The title to set.
	 */
	public void setTitle(String title) {
		this.title = title;
	}

	/**
	 * @return Returns the mbrUserType.
	 */
	public MbrUserType getMbrUserType() {
		return mbrUserType;
	}

	/**
	 * @param mbrUserType The mbrUserType to set.
	 */
	public void setMbrUserType(MbrUserType mbrUserType) {
		this.mbrUserType = mbrUserType;
	}

	public String getAgentTypeOid() {
		return agentTypeOid;
	}

	public void setAgentTypeOid(String agentTypeOid) {
		this.agentTypeOid = agentTypeOid;
	}

	public void setApprovalTime(String approvalTime) {
		this.approvalTime = approvalTime;
	}

	public void setEntranceTime(String entranceTime) {
		this.entranceTime = entranceTime;
	}

	public String getEntranceTime() {
		return entranceTime;
	}

	public String getApprovalTime() {
		return approvalTime;
	}

	/**
	 * erdal: PRT-14257 kapsaminda yapildi.
	 */
	public String getByColumnName(String columnName) {

		if (columnName.equals("objid"))
			return objid;
		if (columnName.equals("mbrUserType")) {
			if (null == mbrUserType)
				return "";
			return mbrUserType.getUserMbrType();
		}
		if (columnName.equals("mbrIdOid"))
			return mbrIdOid;
		if (columnName.equals("mbrTitle"))
			return mbrTitle;
		String opStatSubType = null != getMbrUserOpStatSubType() ? getMbrUserOpStatSubType() : "";
		// if(columnName.equals("opStat")) return
		// mbrUserOpStat+opStatSubType;//mbruserOpStat mbruser tablosundaki
		// opStata karsilik gelmektedir.
		if (columnName.equals("opStat"))
			return mbrUserOpStat;
		if (columnName.equals("firstName"))
			return firstName;
		if (columnName.equals("lastName"))
			return lastName;
		if (columnName.equals("title"))
			return title;
		if (columnName.equals("mernis")) {
			if (mernis == null)
				return "";
			return mernis.toString();
		}
		if (columnName.equals("countryCodeOid"))
			return countryCodeOid;
		if (columnName.equals("tel"))
			return tel;
		if (columnName.equals("email"))
			return email;
		if (columnName.equals("certIdOid"))
			return certIdOid;
		if (columnName.equals("approvalTime"))
			return approvalTime;
		if (columnName.equals("recordStatus"))
			return recordStatus;
		if (columnName.equals("agentTypeOid"))
			return agentTypeOid;
		if (columnName.equals("entranceTime"))
			return entranceTime;
		// if(columnName.equals("mbrUserOpStat")) return
		// mbrUserOpStat+opStatSubType;
		if (columnName.equals("mbrUserOpStat"))
			return mbrUserOpStat;
		if (columnName.equals("REASON"))
			return opStatSubType;
		if (columnName.equals("updateMbrIdOid"))
			return updateMbrIdOid;
		if (columnName.equals("appMbrUserCodeOid"))
			return appMbrUserCodeOid;
		if (columnName.equals("approvalDate"))
			return approvalDate;
		if (columnName.equals("entMbrUserCodeOid")) {
			if (null == entMbrUserCode)
				return "";
			return entMbrUserCode.getObjid();
		}
		if (columnName.equals("entranceDate"))
			return entranceDate;
		if (columnName.equals("mbrUserCodeOid"))
			return mbrUserCodeOid;
		if (columnName.equals("opType"))
			return opType;
		if (columnName.equals("portalUser"))
			return portalUser;
		if (columnName.equals("EGKSUser"))
			return egksUser;

		return "getByColumnName set edilmiyor";

	}

	/** erdal: */
	public MbrUserUpdateEntries(MbrUserUpdateEntries mbrUserUpdateEntries) {
		this.objid = mbrUserUpdateEntries.objid;
		this.mbrUserCodeOid = mbrUserUpdateEntries.mbrUserCodeOid;
		this.mbrIdOid = mbrUserUpdateEntries.mbrIdOid;
		this.opStat = mbrUserUpdateEntries.opStat;
		this.firstName = mbrUserUpdateEntries.firstName;
		this.opType = mbrUserUpdateEntries.opType;
		this.mbrUserType = mbrUserUpdateEntries.mbrUserType;
		this.lastName = mbrUserUpdateEntries.lastName;
		this.title = mbrUserUpdateEntries.title;
		this.mernis = mbrUserUpdateEntries.mernis;
		this.countryCodeOid = mbrUserUpdateEntries.countryCodeOid;
		this.tel = mbrUserUpdateEntries.tel;
		this.email = mbrUserUpdateEntries.email;
		this.certIdOid = mbrUserUpdateEntries.certIdOid;
		this.entMbrUserCode = mbrUserUpdateEntries.entMbrUserCode;
		this.entranceDate = mbrUserUpdateEntries.entranceDate;
		this.appMbrUserCodeOid = mbrUserUpdateEntries.appMbrUserCodeOid;
		this.approvalDate = mbrUserUpdateEntries.approvalDate;
		this.updateMbrIdOid = mbrUserUpdateEntries.updateMbrIdOid;
		this.recordStatus = mbrUserUpdateEntries.recordStatus;
		this.mbrTitle = mbrUserUpdateEntries.mbrTitle;
		this.mbrUserOpStat = mbrUserUpdateEntries.mbrUserOpStat;
		this.agentTypeOid = mbrUserUpdateEntries.agentTypeOid;
		this.approvalTime = mbrUserUpdateEntries.approvalTime;
		this.entranceTime = mbrUserUpdateEntries.entranceTime;
		this.departmentInfo = mbrUserUpdateEntries.departmentInfo;
		this.mbrUserOpStatSubType = mbrUserUpdateEntries.mbrUserOpStatSubType;
		this.portalUser = mbrUserUpdateEntries.portalUser;
		this.egksUser = mbrUserUpdateEntries.egksUser;
	}

	public String getMbrUserOpStatSubType() {
		return mbrUserOpStatSubType;
	}

	public void setMbrUserOpStatSubType(String mbrUserOpStatSubType) {
		this.mbrUserOpStatSubType = mbrUserOpStatSubType;
	}

	public String getPortalUser() {
		return portalUser;
	}

	public void setPortalUser(String portalUser) {
		this.portalUser = portalUser;
	}

	public String getEgksUser() {
		return egksUser;
	}

	public void setEgksUser(String egksUser) {
		this.egksUser = egksUser;
	}

	public Department getDepartmentInfo() {
		return departmentInfo;
	}

	public void setDepartmentInfo(Department departmentInfo) {
		this.departmentInfo = departmentInfo;
	}

	public String getCertEndDate() {
		return certEndDate;
	}

	public void setCertEndDate(String certEndDate) {
		this.certEndDate = certEndDate;
	}
}