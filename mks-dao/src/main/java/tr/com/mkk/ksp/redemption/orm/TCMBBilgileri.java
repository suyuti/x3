package tr.com.mkk.ksp.redemption.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "DIBS_TCMB_BILGILERI")
@Where(clause = "RECORD_STATUS='A'")
public class TCMBBilgileri implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	/** persistent field */
	@Column(name = "VADE_TARIHI")
	private Date vadeTarihi;

	/** nullable persistent field */
	@Column(name = "TOPLAM_NOMINAL")
	private BigDecimal toplamNominal;

	/** nullable persistent field */
	@Column(name = "BANK_CODE_OID")
	private String bankOid;

	/** nullable persistent field */
	@Column(name = "BANK_BRANCH_OID")
	private String bankBranchOid;

	/** nullable persistent field */
	@Column(name = "HESAP_NO")
	private String hesapNo;

	/** nullable persistent field */
	@Column(name = "ISLEM_TURU")
	private String islemTuru;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ODEME_YAP_KIYMET_OID")
	private OdemeYapilacakKiymet odemeYapilacakKiymet;

	/** full constructor */
	public TCMBBilgileri(String isinMicOid, Date vadeTarihi, BigDecimal toplamNominal, String bankOid, String bankBranchOid, String hesapNo,
	        String islemTuru, String recordStatus, tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet odemeYapilacakKiymet) {
		this.isinMicOid = isinMicOid;
		this.vadeTarihi = vadeTarihi;
		this.toplamNominal = toplamNominal;
		this.bankOid = bankOid;
		this.bankBranchOid = bankBranchOid;
		this.hesapNo = hesapNo;
		this.islemTuru = islemTuru;
		this.recordStatus = recordStatus;
		this.odemeYapilacakKiymet = odemeYapilacakKiymet;
	}

	/** default constructor */
	public TCMBBilgileri() {
	}

	/** minimal constructor */
	public TCMBBilgileri(Date vadeTarihi, tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet odemeYapilacakKiymet) {
		this.vadeTarihi = vadeTarihi;
		this.odemeYapilacakKiymet = odemeYapilacakKiymet;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public Date getVadeTarihi() {
		return this.vadeTarihi;
	}

	public void setVadeTarihi(Date vadeTarihi) {
		this.vadeTarihi = vadeTarihi;
	}

	public BigDecimal getToplamNominal() {
		return this.toplamNominal;
	}

	public void setToplamNominal(BigDecimal taplamNominal) {
		this.toplamNominal = taplamNominal;
	}

	public String getBankOid() {
		return this.bankOid;
	}

	public void setBankOid(String bankOid) {
		this.bankOid = bankOid;
	}

	public String getBankBranchOid() {
		return this.bankBranchOid;
	}

	public void setBankBranchOid(String bankBranchOid) {
		this.bankBranchOid = bankBranchOid;
	}

	public String getHesapNo() {
		return this.hesapNo;
	}

	public void setHesapNo(String hesapNo) {
		this.hesapNo = hesapNo;
	}

	public String getIslemTuru() {
		return this.islemTuru;
	}

	public void setIslemTuru(String islemTuru) {
		this.islemTuru = islemTuru;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet getOdemeYapilacakKiymet() {
		return this.odemeYapilacakKiymet;
	}

	public void setOdemeYapilacakKiymet(tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet odemeYapilacakKiymet) {
		this.odemeYapilacakKiymet = odemeYapilacakKiymet;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof TCMBBilgileri))
			return false;
		TCMBBilgileri castOther = (TCMBBilgileri) other;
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
