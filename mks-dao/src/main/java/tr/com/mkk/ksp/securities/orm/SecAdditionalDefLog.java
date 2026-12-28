package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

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
@Table(name = "SEC_ADDITIONAL_DEFS_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class SecAdditionalDefLog implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[SEC_ADDITIONAL_DEFS_LOGS] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	@NotNull(message = "[SEC_ADDITIONAL_DEFS_LOGS] tablosundaki [ADD_DEF_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE")
	private String addDefCode;

	@Column(name = "ADD_DEF_DESC")
	private String addDefDesc;

	@Column(name = "BAN_REF_NO")
	private String banRefNo;

	@Column(name = "BAN_STAT")
	private String banStat;

	@Column(name = "BEAR_NOM")
	private String bearNominee;

	@Column(name = "CONTEXT")
	private String context;

	@NotNull(message = "[SEC_ADDITIONAL_DEFS_LOGS] tablosundaki [OPEN_CLOSE_FLAG] kolonu zorunlu bir alandır.")
	@Column(name = "OPEN_CLOSE_FLAG")
	private String openCloseFlag;

	@Column(name = "PAYMENT_BAN")
	private String paymentBan;

	@Column(name = "USUFRUCT")
	private String usufruct;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "MSG_FUNCTION_OID")
	private String msgTypeOid;

	@Column(name = "MSG_PURPOSE")
	private String msgPurpose;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public SecAdditionalDefLog(String addDefCode, String openCloseFlag, String paymentBan, String usufruct, String addDefDesc,
	        String banRefno, String banStat, String bearNominee, String context) {
		this.addDefCode = addDefCode;
		this.openCloseFlag = openCloseFlag;
		this.paymentBan = paymentBan;
		this.usufruct = usufruct;
		this.addDefDesc = addDefDesc;
		this.banRefNo = banRefno;
		this.banStat = banStat;
		this.bearNominee = bearNominee;
		this.context = context;
	}

	/** default constructor */
	public SecAdditionalDefLog() {
	}

	/** minimal constructor */
	public SecAdditionalDefLog(String addDefCode, String openCloseFlag, Set denominations) {
		this.addDefCode = addDefCode;
		this.openCloseFlag = openCloseFlag;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof SecAdditionalDefLog))
			return false;
		SecAdditionalDefLog castOther = (SecAdditionalDefLog) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	/**
	 * @return Returns the addDefCode.
	 */
	public String getAddDefCode() {
		return addDefCode;
	}

	/**
	 * @param addDefCode The addDefCode to set.
	 */
	public void setAddDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
	}

	/**
	 * @return Returns the addDefDesc.
	 */
	public String getAddDefDesc() {
		return addDefDesc;
	}

	/**
	 * @param addDefDesc The addDefDesc to set.
	 */
	public void setAddDefDesc(String addDefDesc) {
		this.addDefDesc = addDefDesc;
	}

	/**
	 * @return Returns the banRefno.
	 */
	public String getBanRefNo() {
		return banRefNo;
	}

	/**
	 * @param banRefno The banRefno to set.
	 */
	public void setBanRefNo(String banRefno) {
		this.banRefNo = banRefno;
	}

	/**
	 * @return Returns the banStat.
	 */
	public String getBanStat() {
		return banStat;
	}

	/**
	 * @param banStat The banStat to set.
	 */
	public void setBanStat(String banStat) {
		this.banStat = banStat;
	}

	/**
	 * @return Returns the bearNominee.
	 */
	public String getBearNominee() {
		return bearNominee;
	}

	/**
	 * @param bearNominee The bearNominee to set.
	 */
	public void setBearNominee(String bearNominee) {
		this.bearNominee = bearNominee;
	}

	/**
	 * @return Returns the context.
	 */
	public String getContext() {
		return context;
	}

	/**
	 * @param context The context to set.
	 */
	public void setContext(String context) {
		this.context = context;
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
	 * @return Returns the addDefCodeOid.
	 */
	public String getAddDefCodeOid() {
		return addDefCodeOid;
	}

	/**
	 * @param addDefCodeOid The addDefCodeOid to set.
	 */
	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	/**
	 * @return Returns the openCloseFlag.
	 */
	public String getOpenCloseFlag() {
		return openCloseFlag;
	}

	/**
	 * @param openCloseFlag The openCloseFlag to set.
	 */
	public void setOpenCloseFlag(String openCloseFlag) {
		this.openCloseFlag = openCloseFlag;
	}

	/**
	 * @return Returns the paymentBan.
	 */
	public String getPaymentBan() {
		return paymentBan;
	}

	/**
	 * @param paymentBan The paymentBan to set.
	 */
	public void setPaymentBan(String paymentBan) {
		this.paymentBan = paymentBan;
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

	/**
	 * @return Returns the usufruct.
	 */
	public String getUsufruct() {
		return usufruct;
	}

	/**
	 * @param usufruct The usufruct to set.
	 */
	public void setUsufruct(String usufruct) {
		this.usufruct = usufruct;
	}

	/**
	 * @return Returns the msgIdOid.
	 */
	public String getMsgIdOid() {
		return msgIdOid;
	}

	/**
	 * @param msgIdOid The msgIdOid to set.
	 */
	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	/**
	 * @return Returns the msgPurpose.
	 */
	public String getMsgPurpose() {
		return msgPurpose;
	}

	/**
	 * @param msgPurpose The msgPurpose to set.
	 */
	public void setMsgPurpose(String msgPurpose) {
		this.msgPurpose = msgPurpose;
	}

	/**
	 * @return Returns the msgTypeOid.
	 */
	public String getMsgTypeOid() {
		return msgTypeOid;
	}

	/**
	 * @param msgTypeOid The msgTypeOid to set.
	 */
	public void setMsgTypeOid(String msgTypeOid) {
		this.msgTypeOid = msgTypeOid;
	}
}
