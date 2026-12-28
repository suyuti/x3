package tr.com.mkk.ksp.accesscontrol.orm;

import java.io.Serializable;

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
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MBR_USER_AUTH_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class MbrUserAuthEntries implements Serializable, Cloneable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[MBR_USER_AUTH_ENTRIES] tablosundaki [AUTH_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "AUTH_MBR_ID_OID")
	private String authMbrIdOid;

	/** nullable persistent field */
	@NotNull(message = "[MBR_USER_AUTH_ENTRIES] tablosundaki [MBR_USER_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_USER_CODE_OID")
	private String mbrUserCodeOid;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ENT_MBR_USER_CODE_OID")
	private MbrUser entMbrUserCode;

	@NotNull(message = "[MBR_USER_AUTH_ENTRIES] tablosundaki [ENTRANCE_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "ENTRANCE_DATE")
	@Convert(converter = DateStringConverter.class)
	private String entranceDate;

	@Column(name = "APP_MBR_USR_CODE_OID")
	private String appMbrUserCodeOid;

	@Column(name = "APPROVAL_DATE")
	@Convert(converter = DateStringConverter.class)
	private String approvalDate;

	@Column(name = "APPROVAL_TIME")
	private String approvalTime;

	@Column(name = "END_USER_AUTH_DATE")
	@Convert(converter = DateStringConverter.class)
	private String endUserAuthDate;

	/** nullable persistent field */
	@NotNull(message = "[MBR_USER_AUTH_ENTRIES] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	@NotNull(message = "[MBR_USER_AUTH_ENTRIES] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MSG_FUNCTION_OID")
	private MsgFunction msgFunctionOid;

	@Column(name = "GRANT_ENTRY_OID")
	private String grantEntryOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/**
	 * 
	 */
	public MbrUserAuthEntries() {

	}

	public Object clone() {
		try {
			return super.clone();
		}
		catch (CloneNotSupportedException e) {
			MkkLogger.log(MkkLevel.WARN," clone >> Method failed but ignored: "+e.getMessage());	
		}
		return null;
	}

	public MbrUserAuthEntries(String objid,
	        String authMbrIdOid, String mbrUserCodeOid,
	        MbrUser entMbrUserCode, String entranceDate,
	        String appMbrUserCodeOid, String approvalDate, String approvalTime, String endUserAuthDate, String opType,
	        String opStat, tr.com.mkk.ksp.accesscontrol.orm.MsgFunction msgFunctionOid, String grantEntryOid,
	        String recordStatus) {
		this.objid = objid;
		this.authMbrIdOid = authMbrIdOid;
		this.mbrUserCodeOid = mbrUserCodeOid;
		this.entMbrUserCode = entMbrUserCode;
		this.entranceDate = entranceDate;
		this.appMbrUserCodeOid = appMbrUserCodeOid;
		this.approvalDate = approvalDate;
		this.approvalTime = approvalTime;
		this.endUserAuthDate = endUserAuthDate;
		this.opType = opType;
		this.opStat = opStat;
		this.msgFunctionOid = msgFunctionOid;
		this.grantEntryOid = grantEntryOid;
		this.recordStatus = recordStatus;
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

	public void setApprovalTime(String approvalTime) {
		this.approvalTime = approvalTime;
	}

	public String getApprovalTime() {
		return approvalTime;
	}

	/**
	 * @return Returns the endUserAuthDate.
	 */
	public String getEndUserAuthDate() {
		return endUserAuthDate;
	}

	/**
	 * @param endUserAuthDate The endUserAuthDate to set.
	 */
	public void setEndUserAuthDate(String endUserAuthDate) {
		this.endUserAuthDate = endUserAuthDate;
	}

	/**
	 * @return Returns the authMbrIdOid.
	 */
	public String getAuthMbrIdOid() {
		return authMbrIdOid;
	}

	/**
	 * @param authMbrIdOid The authMbrIdOid to set.
	 */
	public void setAuthMbrIdOid(String authMbrIdOid) {
		this.authMbrIdOid = authMbrIdOid;
	}

	/**
	 * @return Returns the entMbrUserCode.
	 */
	public MbrUser getEntMbrUserCode() {
		return entMbrUserCode;
	}

	/**
	 * @param entMbrUserCodeO The entMbrUserCode to set.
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
	 * @return Returns the grantEntryOid.
	 */
	public String getGrantEntryOid() {
		return grantEntryOid;
	}

	/**
	 * @param grantEntryOid The grantEntryOid to set.
	 */
	public void setGrantEntryOid(String grantEntryOid) {
		this.grantEntryOid = grantEntryOid;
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
	 * @return Returns the msgFunctionOid.
	 */
	public tr.com.mkk.ksp.accesscontrol.orm.MsgFunction getMsgFunctionOid() {
		return msgFunctionOid;
	}

	/**
	 * @param msgFunctionOid The msgFunctionOid to set.
	 */
	public void setMsgFunctionOid(tr.com.mkk.ksp.accesscontrol.orm.MsgFunction msgFunctionOid) {
		this.msgFunctionOid = msgFunctionOid;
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
}
