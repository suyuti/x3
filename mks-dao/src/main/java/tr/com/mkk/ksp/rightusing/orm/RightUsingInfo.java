package tr.com.mkk.ksp.rightusing.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "SEC_RU_INFOS")
@Where(clause = "RECORD_STATUS='A'")
public class RightUsingInfo implements Serializable, Cloneable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefOid;

	@Column(name = "CAP_INC_DATE")
	@Convert(converter = DateStringConverter.class)
	private String capIncDate;

	@Column(name = "TRANS_DATE")
	@Convert(converter = DateStringConverter.class)
	private String transDate;

	@NotNull(message = "[SEC_RU_INFOS] tablosundaki [RU_REFNO] kolonu zorunlu bir alandır.")
	@Column(name = "RU_REFNO")
	private String refNo;

	@Column(name = "MAHSUP")
	private String mahsup;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "NEW_NOMINEE_BEARER")
	private String newNomineeBearer;

	@Column(name = "HAS_INFO_WP")
	private String hasInfoWp;

	@Column(name = "HAS_INFO_WOP")
	private String hasInfoWop;

	@Column(name = "HAS_INFO_WOPII")
	private String hasInfoWopII;

	@Column(name = "HAS_INFO_DIVIDENT")
	private String hasInfoDivident;

	@Column(name = "HAS_CAP_DECREASE")
	private String hasCapDecrease;

	@Column(name = "HAS_SQUEEZE_OUT")
	private String hasSqueezeOut;

	@Column(name = "KAP_EVENT_ID")
	private String kapEventId;

	@Column(name = "INSTALLMENT_NO")
	private Integer installmentNo;

	/**
	 * @return Returns the newNomineeBearer.
	 */
	public String getNewNomineeBearer() {
		return newNomineeBearer;
	}

	/**
	 * @param newNomineeBearer The newNomineeBearer to set.
	 */
	public void setNewNomineeBearer(String newNomineeBearer) {
		this.newNomineeBearer = newNomineeBearer;
	}

	/** full constructor */
	public RightUsingInfo(String msgIdOid, String mbrIdOid, String isinMicOid, String addDefOid, String capIncDate, String transDate, String refNo,
	        String mahsup, String opStat, String recordStatus, String newNomineeBearer) {
		this.msgIdOid = msgIdOid;
		this.mbrIdOid = mbrIdOid;
		this.isinMicOid = isinMicOid;
		this.addDefOid = addDefOid;
		this.capIncDate = capIncDate;
		this.transDate = transDate;
		this.refNo = refNo;
		this.mahsup = mahsup;
		this.opStat = opStat;
		this.recordStatus = recordStatus;
		this.newNomineeBearer = newNomineeBearer;
	}

	/** default constructor */
	public RightUsingInfo() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getAddDefOid() {
		return this.addDefOid;
	}

	public void setAddDefOid(String addDefOid) {
		this.addDefOid = addDefOid;
	}

	public String getCapIncDate() {
		return this.capIncDate;
	}

	public void setCapIncDate(String capIncDate) {
		this.capIncDate = capIncDate;
	}

	public String getTransDate() {
		return this.transDate;
	}

	public void setTransDate(String transDate) {
		this.transDate = transDate;
	}

	public String getRefNo() {
		return this.refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}

	public String getMahsup() {
		return this.mahsup;
	}

	public void setMahsup(String mahsup) {
		this.mahsup = mahsup;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getHasInfoWp() {
		return hasInfoWp;
	}

	public void setHasInfoWp(String hasInfoWp) {
		this.hasInfoWp = hasInfoWp;
	}

	public String getHasInfoWop() {
		return hasInfoWop;
	}

	public void setHasInfoWop(String hasInfoWop) {
		this.hasInfoWop = hasInfoWop;
	}

	public String getHasInfoWopII() {
		return hasInfoWopII;
	}

	public void setHasInfoWopII(String hasInfoWopII) {
		this.hasInfoWopII = hasInfoWopII;
	}

	public String getHasInfoDivident() {
		return hasInfoDivident;
	}

	public void setHasInfoDivident(String hasInfoDivident) {
		this.hasInfoDivident = hasInfoDivident;
	}

	public String getHasCapDecrease() {
		return hasCapDecrease;
	}

	public void setHasCapDecrease(String hasCapDecrease) {
		this.hasCapDecrease = hasCapDecrease;
	}

	public String getKapEventId() {
		return kapEventId;
	}

	public void setKapEventId(String kapEventId) {
		this.kapEventId = kapEventId;
	}

	public String getHasSqueezeOut() {
		return hasSqueezeOut;
	}

	public void setHasSqueezeOut(String hasSqueezeOut) {
		this.hasSqueezeOut = hasSqueezeOut;
	}

	public Integer getInstallmentNo() {
		return installmentNo;
	}

	public void setInstallmentNo(Integer installmentNo) {
		this.installmentNo = installmentNo;
	}

	public boolean hasInfoWp() {
		return StringUtils.equals(hasInfoWp, "Y");
	}

	public boolean hasInfoWop() {
		return StringUtils.equals(hasInfoWop, "Y");
	}

	public boolean hasInfoWopII() {
		return StringUtils.equals(hasInfoWopII, "Y");
	}

	public boolean hasInfoDivident() {
		return StringUtils.equals(hasInfoDivident, "Y");
	}

	public boolean hasCapDecrease() {
		return StringUtils.equals(hasCapDecrease, "Y");
	}

	public boolean hasSqueezeOut() {
		return StringUtils.equals(hasSqueezeOut, "Y");
	}

	public void setHasInfoWp(boolean value) {
		setHasInfoWp(value ? "Y" : null);
	}

	public void setHasInfoWop(boolean value) {
		setHasInfoWop(value ? "Y" : null);
	}

	public void setHasInfoWopII(boolean value) {
		setHasInfoWopII(value ? "Y" : null);
	}

	public void setHasInfoDivident(boolean value) {
		setHasInfoDivident(value ? "Y" : null);
	}

	public void setHasCapDecrease(boolean value) {
		setHasCapDecrease(value ? "Y" : null);
	}

	public void setHasSqueezeOut(boolean value) {
		setHasSqueezeOut(value ? "Y" : null);
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof RightUsingInfo))
			return false;
		RightUsingInfo castOther = (RightUsingInfo) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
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

	public String getByColumnName(String columnName) {

		if (columnName.equals("objid"))
			return this.objid;
		if (columnName.equals("msgIdOid"))
			return this.msgIdOid;
		if (columnName.equals("mbrIdOid"))
			return this.mbrIdOid;
		if (columnName.equals("isinMicOid"))
			return this.isinMicOid;
		if (columnName.equals("addDefOid"))
			return this.addDefOid;
		if (columnName.equals("capIncDate"))
			return this.capIncDate;
		if (columnName.equals("transDate"))
			return this.transDate;
		if (columnName.equals("refNo"))
			return this.refNo;
		if (columnName.equals("mahsup"))
			return this.mahsup;
		if (columnName.equals("opStat"))
			return this.opStat;
		if (columnName.equals("recordStatus"))
			return this.recordStatus;
		if (columnName.equals("newNomineeBearer"))
			return this.newNomineeBearer;

		return "undefined columnName";

	}

}
