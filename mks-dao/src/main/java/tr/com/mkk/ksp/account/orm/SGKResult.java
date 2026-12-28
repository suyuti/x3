package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "SGK_CEVAP")
@Where(clause = "RECORD_STATUS='A'")
public class SGKResult implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "TAX_NO")
	private String taxNo;

	@Column(name = "HATA_ACIKLAMA")
	private String errorDesc;

	@Column(name = "PORTFOY_DEGERI")
	private BigDecimal portfolioValue;

	@Column(name = "SORGU_TARIHI")
	private Date queryDate;

	@Column(name = "REGISTRY_NO")
	private String registryNo;

	@Column(name = "AD_SOYAD_UNVAN")
	private String title;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "MBR_ACC_NO")
	private String mbrAccNo;

	@Column(name = "SEC_CLASS_CODE")
	private String secClassCode;

	@Column(name = "SATIS_KURUMU")
	private String sellerMbr;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getTaxNo() {
		return taxNo;
	}

	public void setTaxNo(String taxNo) {
		this.taxNo = taxNo;
	}

	public String getErrorDesc() {
		return errorDesc;
	}

	public void setErrorDesc(String errorDesc) {
		this.errorDesc = errorDesc;
	}

	public BigDecimal getPortfolioValue() {
		return portfolioValue;
	}

	public void setPortfolioValue(BigDecimal portfolioValue) {
		this.portfolioValue = portfolioValue;
	}

	public Date getQueryDate() {
		return queryDate;
	}

	public void setQueryDate(Date queryDate) {
		this.queryDate = queryDate;
	}

	public String getRegistryNo() {
		return registryNo;
	}

	public void setRegistryNo(String registryNo) {
		this.registryNo = registryNo;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getMbrAccNo() {
		return mbrAccNo;
	}

	public void setMbrAccNo(String mbrAccNo) {
		this.mbrAccNo = mbrAccNo;
	}

	public String getSecClassCode() {
		return secClassCode;
	}

	public void setSecClassCode(String secClassCode) {
		this.secClassCode = secClassCode;
	}

	public String getSellerMbr() {
		return sellerMbr;
	}

	public void setSellerMbr(String sellerMbr) {
		this.sellerMbr = sellerMbr;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof SGKResult))
			return false;
		SGKResult castOther = (SGKResult) other;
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
