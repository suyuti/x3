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
@Table(name = "DDBS_COUPONS")
@Where(clause = "RECORD_STATUS='A'")
public class DDBSCoupon implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[DDBS_COUPONS] tablosundaki [ISIN_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_OID")
	private String isinOid;

	@Column(name = "BILD_GOST")
	private String bildGost;

	@Column(name = "SIL_GOST")
	private String silGost;

	@Column(name = "FAIZ_ODEME_TARIHI")
	private Date faizOdemeTarihi;

	@Column(name = "FAIZ_ORANI")
	private BigDecimal faizOrani;

	@Column(name = "ITFA_KURU")
	private BigDecimal itfaKuru;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "DBACOUPON_OID")
	private String dbaCouponOid;

	@Column(name = "REL_DDBS_COUPON_OID")
	private String relDDBSCouponOid;

	public String getRelDDBSCouponOid() {
		return relDDBSCouponOid;
	}

	public void setRelDDBSCouponOid(String relDDBSCouponOid) {
		this.relDDBSCouponOid = relDDBSCouponOid;
	}

	/** full constructor */
	public DDBSCoupon(String isinOid, String bildGost, String silGost, Date faizOdemeTarihi, BigDecimal faizOrani, BigDecimal itfaKuru,
	        String recordStatus, String dbaCouponOid) {
		this.isinOid = isinOid;
		this.bildGost = bildGost;
		this.silGost = silGost;
		this.faizOdemeTarihi = faizOdemeTarihi;
		this.faizOrani = faizOrani;
		this.itfaKuru = itfaKuru;
		this.recordStatus = recordStatus;
		this.dbaCouponOid = dbaCouponOid;
	}

	/** default constructor */
	public DDBSCoupon() {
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

	public BigDecimal getFaizOrani() {
		return faizOrani;
	}

	public void setFaizOrani(BigDecimal faizOrani) {
		this.faizOrani = faizOrani;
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

	public String getDbaCouponOid() {
		return dbaCouponOid;
	}

	public void setDbaCouponOid(String dbaCouponOid) {
		this.dbaCouponOid = dbaCouponOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DDBSCoupon))
			return false;
		DDBSCoupon castOther = (DDBSCoupon) other;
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
