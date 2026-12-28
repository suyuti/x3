package tr.com.mkk.ksp.redemption.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "DIBS_ODEME_YAPILMAYACAKLAR")
@Where(clause = "RECORD_STATUS='A'")
public class OdemeYapilmayacaklar implements Serializable, Cloneable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent REFERANS_NO */
	@Column(name = "REFERANS_NO")
	private String refNo;

	/** nullable persistent ISLEM_TURU */
	@Column(name = "ISLEM_TURU")
	private String islemTuru;

	/** nullable persistent MBR_ID_OID */
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** nullable persistent CSD_ACC_ID_OID */
	@Column(name = "CSD_ACC_ID_OID")
	private String csdAccIdOid;

	/** nullable persistent SUB_ACC_CODE_OID */
	@Column(name = "SUB_ACC_CODE_OID")
	private String subAccountOid;

	/** nullable persistent ISIN_MIC_OID */
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	/** nullable persistent OP_STAT */
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent MSG_ID_OID */
	@Column(name = "MSG_ID_OID")
	private String msgOid;

	/** nullable persistent AP_FLAG */
	@Column(name = "AP_FLAG")
	private String apFlag;

	/** nullable persistent MBR_USER_OID */
	@Column(name = "MBR_USER_OID")
	private String mbrUserOid;

	/** nullable persistent ODEME_BILGILERI_OID */
	@Column(name = "DIBS_ODEME_REF_NO")
	private String odemeBilgileriRefNo;

	/** nullable persistent AMOUNT */
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	/** nullable persistent RECORD_STATUS */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "SEC_ADD_DEF_CODE_OID")
	private String secAddDefCodeOid;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRefNo() {
		return refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}

	public String getIslemTuru() {
		return islemTuru;
	}

	public void setIslemTuru(String islemTuru) {
		this.islemTuru = islemTuru;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getCsdAccIdOid() {
		return csdAccIdOid;
	}

	public void setCsdAccIdOid(String accountOid) {
		this.csdAccIdOid = accountOid;
	}

	public String getSubAccountOid() {
		return subAccountOid;
	}

	public void setSubAccountOid(String subAccountOid) {
		this.subAccountOid = subAccountOid;
	}

	public String getIsinMicOid() {
		return isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getMsgOid() {
		return msgOid;
	}

	public void setMsgOid(String msgOid) {
		this.msgOid = msgOid;
	}

	public String getApFlag() {
		return apFlag;
	}

	public void setApFlag(String apFlag) {
		this.apFlag = apFlag;
	}

	public String getMbrUserOid() {
		return mbrUserOid;
	}

	public void setMbrUserOid(String mbrUserOid) {
		this.mbrUserOid = mbrUserOid;
	}

	public String getOdemeBilgileriRefNo() {
		return odemeBilgileriRefNo;
	}

	public void setOdemeBilgileriRefNo(String odemeBilgileriRefNo) {
		this.odemeBilgileriRefNo = odemeBilgileriRefNo;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getSecAddDefCodeOid() {
		return secAddDefCodeOid;
	}

	public void setSecAddDefCodeOid(String secAddDefCodeOid) {
		this.secAddDefCodeOid = secAddDefCodeOid;
	}

	public boolean equals(Object other) {
		if (!(other instanceof OdemeYapilmayacaklar))
			return false;
		OdemeYapilmayacaklar castOther = (OdemeYapilmayacaklar) other;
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

}
