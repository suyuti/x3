package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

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
@Table(name = "VDMK_COUPON_DESC")
@Where(clause = "RECORD_STATUS='A'")
public class VDMKCouponDesc implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[VDMK_COUPON_DESC] tablosundaki [ISIN_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_OID")
	private String isinOid;

	@Column(name = "FAIZ_ODEME_TARIHI")
	private Date faizOdemeTarihi;

	@Column(name = "EK_ODEME_TARIHI")
	private Date ekOdemeTarihi;

	@Column(name = "FAIZ_ORANI")
	private BigDecimal faizOrani;

	@Column(name = "EK_ODEME_ORANI")
	private BigDecimal ekOdemeOrani;

	@Column(name = "ITFA_KURU")
	private BigDecimal itfaKuru;

	@NotNull(message = "[VDMK_COUPON_DESC] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[VDMK_COUPON_DESC] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entMsgIdOid;

	@Column(name = "APPROVE_MSG_ID_OID")
	private String appMsgIdOid;

	@Column(name = "VDMK_COUPON_DESC_OID")
	private String vdmkCouponDescOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;
	
	@Column(name = "IS_FROM_KAP")
	private String isFromKap;
	
	@Column(name = "SEC_ENTRY_OID")
	private String secEntryOid;

	/** full constructor */
	public VDMKCouponDesc(String isinOid, Date faizOdemeTarihi, BigDecimal faizOrani, BigDecimal itfaKuru, String opStat, String opType,
	        String entMsgIdOid, String appMsgIdOid, String vdmkCouponDescOid, String recordStatus) {
		this.isinOid = isinOid;
		this.faizOdemeTarihi = faizOdemeTarihi;
		this.faizOrani = faizOrani;
		this.itfaKuru = itfaKuru;
		this.opStat = opStat;
		this.opType = opType;
		this.entMsgIdOid = entMsgIdOid;
		this.appMsgIdOid = appMsgIdOid;
		this.vdmkCouponDescOid = vdmkCouponDescOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public VDMKCouponDesc() {
	}

	/** minimal constructor */
	public VDMKCouponDesc(String isinOid, String opStat, String opType, String recordStatus) {
		this.isinOid = isinOid;
		this.opStat = opStat;
		this.opType = opType;
		this.recordStatus = recordStatus;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIsinOid() {
		return this.isinOid;
	}

	public void setIsinOid(String isinOid) {
		this.isinOid = isinOid;
	}

	public Date getFaizOdemeTarihi() {
		return this.faizOdemeTarihi;
	}

	public void setFaizOdemeTarihi(Date faizOdemeTarihi) {
		this.faizOdemeTarihi = faizOdemeTarihi;
	}

	public Date getEkOdemeTarihi() {
		return ekOdemeTarihi;
	}

	public void setEkOdemeTarihi(Date ekOdemeTarihi) {
		this.ekOdemeTarihi = ekOdemeTarihi;
	}

	public BigDecimal getFaizOrani() {
		return this.faizOrani;
	}

	public void setFaizOrani(BigDecimal faizOrani) {
		this.faizOrani = faizOrani;
	}

	public BigDecimal getEkOdemeOrani() {
		return ekOdemeOrani;
	}

	public void setEkOdemeOrani(BigDecimal ekOdemeOrani) {
		this.ekOdemeOrani = ekOdemeOrani;
	}

	public BigDecimal getItfaKuru() {
		return this.itfaKuru;
	}

	public void setItfaKuru(BigDecimal itfaKuru) {
		this.itfaKuru = itfaKuru;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getOpType() {
		return this.opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getEntMsgIdOid() {
		return this.entMsgIdOid;
	}

	public void setEntMsgIdOid(String entMsgIdOid) {
		this.entMsgIdOid = entMsgIdOid;
	}

	public String getAppMsgIdOid() {
		return this.appMsgIdOid;
	}

	public void setAppMsgIdOid(String appMsgIdOid) {
		this.appMsgIdOid = appMsgIdOid;
	}

	public String getVdmkCouponDescOid() {
		return vdmkCouponDescOid;
	}

	public void setVdmkCouponDescOid(String vdmkCouponDescOid) {
		this.vdmkCouponDescOid = vdmkCouponDescOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}
	
	public String getIsFromKap() {
		return isFromKap;
	}

	public void setIsFromKap(String isFromKap) {
		this.isFromKap = isFromKap;
	}

	public String getSecEntryOid() {
		return secEntryOid;
	}

	public void setSecEntryOid(String secEntryOid) {
		this.secEntryOid = secEntryOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof VDMKCouponDesc))
			return false;
		VDMKCouponDesc castOther = (VDMKCouponDesc) other;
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
