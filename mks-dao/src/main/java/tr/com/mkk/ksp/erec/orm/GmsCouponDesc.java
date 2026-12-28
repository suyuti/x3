package tr.com.mkk.ksp.erec.orm;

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
@Table(name = "GMS_COUPON_DESC")
@Where(clause = "RECORD_STATUS='A'")
public class GmsCouponDesc implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[GMS_COUPON_DESC] tablosundaki [ISIN_OID] kolonu zorunlu bir alandır.")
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

	@NotNull(message = "[GMS_COUPON_DESC] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[GMS_COUPON_DESC] tablosundaki [OP_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "FAIZ_ORANI")
	private BigDecimal faizOrani;

	@Column(name = "EK_ODEME_ORANI")
	private BigDecimal ekOdemeOrani;

	@Column(name = "IFA_KURU")
	private BigDecimal ifaKuru;

	@Column(name = "GMS_COUPON_DESC_OID")
	private String gmsCouponDescOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public GmsCouponDesc(String isinOid, String entMsgIdOid, String appMsgIdOid, Date faizOdemeTarihi, Date ekOdemeTarihi,
	        BigDecimal ifaKuru, BigDecimal faizOrani, BigDecimal ekOdemeOrani, String opStat, String opType, String recordStatus) {
		this.isinOid = isinOid;
		this.ifaKuru = ifaKuru;
		this.faizOdemeTarihi = faizOdemeTarihi;
		this.ekOdemeTarihi = ekOdemeTarihi;
		this.faizOrani = faizOrani;
		this.ekOdemeOrani = ekOdemeOrani;
		this.opStat = opStat;
		this.opType = opType;
		this.entMsgIdOid = entMsgIdOid;
		this.appMsgIdOid = appMsgIdOid;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public GmsCouponDesc() {
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIsinOid() {
		return isinOid;
	}

	public void setIsinOid(String isinOid) {
		this.isinOid = isinOid;
	}

	public String getEntMsgIdOid() {
		return entMsgIdOid;
	}

	public void setEntMsgIdOid(String entMsgIdOid) {
		this.entMsgIdOid = entMsgIdOid;
	}

	public String getAppMsgIdOid() {
		return appMsgIdOid;
	}

	public void setAppMsgIdOid(String appMsgIdOid) {
		this.appMsgIdOid = appMsgIdOid;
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

	public BigDecimal getIfaKuru() {
		return ifaKuru;
	}

	public void setIfaKuru(BigDecimal ifaKuru) {
		this.ifaKuru = ifaKuru;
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

	public String getOpType() {
		return opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getGmsCouponDescOid() {
		return gmsCouponDescOid;
	}

	public void setGmsCouponDescOid(String gmsCouponDescOid) {
		this.gmsCouponDescOid = gmsCouponDescOid;
	}

	public String getRecordStatus() {
		return recordStatus;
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
		if (!(other instanceof GmsCouponDesc))
			return false;
		GmsCouponDesc castOther = (GmsCouponDesc) other;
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
