/*
 * Created on 22.Ara.2006
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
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
@Table(name = "OST_COUPON_DESC")
@Where(clause = "RECORD_STATUS='A'")
public class OSTCouponDesc implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[OST_COUPON_DESC] tablosundaki [ISIN_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_OID")
	private String isinOid;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entMsgIdOid;

	@Column(name = "APPROVE_MSG_ID_OID")
	private String appMsgIdOid;

	@Column(name = "FAIZ_ODEME_TARIHI")
	private Date faizOdemeTarihi;

	@Column(name = "EK_ODEME_TARIHI")
	private Date ekOdemeTarihi;

	@NotNull(message = "[OST_COUPON_DESC] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[OST_COUPON_DESC] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "FAIZ_ORANI")
	private BigDecimal faizOrani;

	@Column(name = "EK_ODEME_ORANI")
	private BigDecimal ekOdemeOrani;

	@Column(name = "ITFA_KURU")
	private BigDecimal itfaKuru;

	@Column(name = "OST_COUPON_DESC_OID")
	private String ostCouponDescOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;
	
	@Column(name = "IS_FROM_KAP")
	private String isFromKap;
	
	@Column(name = "SEC_ENTRY_OID")
	private String secEntryOid;

	/**
	 * @return Returns the appMsgIdOid.
	 */
	public String getAppMsgIdOid() {
		return appMsgIdOid;
	}

	/**
	 * @param appMsgIdOid The appMsgIdOid to set.
	 */
	public void setAppMsgIdOid(String appMsgIdOid) {
		this.appMsgIdOid = appMsgIdOid;
	}

	/**
	 * @return Returns the entMsgIdOid.
	 */
	public String getEntMsgIdOid() {
		return entMsgIdOid;
	}

	/**
	 * @param entMsgIdOid The entMsgIdOid to set.
	 */
	public void setEntMsgIdOid(String entMsgIdOid) {
		this.entMsgIdOid = entMsgIdOid;
	}

	/**
	 * @return Returns the faizOdemeTarihi.
	 */
	public Date getFaizOdemeTarihi() {
		return faizOdemeTarihi;
	}

	/**
	 * @param faizOdemeTarihi The faizOdemeTarihi to set.
	 */
	public void setFaizOdemeTarihi(Date faizOdemeTarihi) {
		this.faizOdemeTarihi = faizOdemeTarihi;
	}

	public Date getEkOdemeTarihi() {
		return ekOdemeTarihi;
	}

	public void setEkOdemeTarihi(Date ekOdemeTarihi) {
		this.ekOdemeTarihi = ekOdemeTarihi;
	}

	/**
	 * @return Returns the faizOrani.
	 */
	public BigDecimal getFaizOrani() {
		return faizOrani;
	}

	/**
	 * @param faizOrani The faizOrani to set.
	 */
	public void setFaizOrani(BigDecimal faizOrani) {
		this.faizOrani = faizOrani;
	}

	public BigDecimal getEkOdemeOrani() {
		return ekOdemeOrani;
	}

	public void setEkOdemeOrani(BigDecimal ekOdemeOrani) {
		this.ekOdemeOrani = ekOdemeOrani;
	}

	/**
	 * @return Returns the isinOid.
	 */
	public String getIsinOid() {
		return isinOid;
	}

	/**
	 * @param isinOid The isinOid to set.
	 */
	public void setIsinOid(String isinOid) {
		this.isinOid = isinOid;
	}

	/**
	 * @return Returns the itfaKuru.
	 */
	public BigDecimal getItfaKuru() {
		return itfaKuru;
	}

	/**
	 * @param itfaKuru The itfaKuru to set.
	 */
	public void setItfaKuru(BigDecimal itfaKuru) {
		this.itfaKuru = itfaKuru;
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

	public String getOstCouponDescOid() {
		return ostCouponDescOid;
	}

	public void setOstCouponDescOid(String ostCouponDescOid) {
		this.ostCouponDescOid = ostCouponDescOid;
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
		if (!(other instanceof OSTCouponDesc))
			return false;
		OSTCouponDesc castOther = (OSTCouponDesc) other;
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
