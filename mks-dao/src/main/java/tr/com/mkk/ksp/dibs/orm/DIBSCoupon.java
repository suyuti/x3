package tr.com.mkk.ksp.dibs.orm;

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
@Table(name = "DIBS_COUPONS")
@Where(clause = "RECORD_STATUS='A'")
public class DIBSCoupon implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[DIBS_COUPONS] tablosundaki [ISIN_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_OID")
	private String isinOid;

	@Column(name = "BILD_GOST")
	private String bildGost;

	@Column(name = "SIL_GOST")
	private String silGost;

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

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "OSTCOUPON_OID")
	private String ostCouponOid;

	@Column(name = "REL_DIBS_COUPON_OID")
	private String relDibsCouponOid;

	/** full constructor */
	public DIBSCoupon(String isinOid, String bildGost, String silGost, Date faizOdemeTarihi, BigDecimal faizOrani, BigDecimal itfaKuru,
	        String recordStatus, String ostCouponOid) {
		this.isinOid = isinOid;
		this.bildGost = bildGost;
		this.silGost = silGost;
		this.faizOdemeTarihi = faizOdemeTarihi;
		this.faizOrani = faizOrani;
		this.itfaKuru = itfaKuru;
		this.recordStatus = recordStatus;
		this.ostCouponOid = ostCouponOid;
	}

	/** default constructor */
	public DIBSCoupon() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getBildGost() {
		return bildGost;
	}

	public void setBildGost(String bildGost) {
		this.bildGost = bildGost;
	}

	public Date getFaizOdemeTarihi() {
		return faizOdemeTarihi;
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
		return faizOrani;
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

	public String getIsinOid() {
		return isinOid;
	}

	public void setIsinOid(String isinOid) {
		this.isinOid = isinOid;
	}

	public BigDecimal getItfaKuru() {
		return itfaKuru;
	}

	public void setItfaKuru(BigDecimal itfaKuru) {
		this.itfaKuru = itfaKuru;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getSilGost() {
		return silGost;
	}

	public void setSilGost(String silGost) {
		this.silGost = silGost;
	}

	public String getOstCouponOid() {
		return ostCouponOid;
	}

	public void setOstCouponOid(String ostCouponOid) {
		this.ostCouponOid = ostCouponOid;
	}

	public void setRelDibsCouponOid(String relDibsCouponOid) {
		this.relDibsCouponOid = relDibsCouponOid;
	}

	public String getRelDibsCouponOid() {
		return relDibsCouponOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DIBSCoupon))
			return false;
		DIBSCoupon castOther = (DIBSCoupon) other;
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
