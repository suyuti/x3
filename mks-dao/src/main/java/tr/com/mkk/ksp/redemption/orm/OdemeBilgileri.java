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
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "DIBS_ODEME_BILGILERI")
@Where(clause = "RECORD_STATUS='A'")
public class OdemeBilgileri implements Serializable, Cloneable {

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
	@Column(name = "REFERANS_NO")
	private String refNo;

	/** nullable persistent field */
	@Column(name = "CSD_ACC_ID_OID")
	private String csdAccIdOid;

	/** nullable persistent field */
	@Column(name = "SUB_ACC_CODE_OID")
	private String subAccountOid;

	/** nullable persistent field */
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	/** nullable persistent field */
	@Column(name = "ISIN_NOMINAL_AMT")
	private BigDecimal nominal;

	/** nullable persistent field */
	@Column(name = "DIST_LIST_OID")
	private String distListOid;

	/** nullable persistent field */
	@Column(name = "BALANCE_OID")
	private String balanceOid;

	/** nullable persistent field */
	@Column(name = "CORRBANK_ACC_TRANS_OID")
	private String coreBankTransOid;

	/** nullable persistent field */
	@NotNull(message = "[DIBS_ODEME_BILGILERI] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "ODEME_TUTARI")
	private BigDecimal odemeTutari;

	/** nullable persistent field */
	@Column(name = "BANK_CODE_OID")
	private String bankOid;

	/** nullable persistent field */
	@Column(name = "BANK_BRANCH_OID")
	private String bankBranchOid;

	/** nullable persistent field */
	@Column(name = "ODEME_YAPILACAK_HESAP_NO")
	private String odemeYapilacakHesapNo;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "COMMISSION_DATE")
	private Date commissionDate;

	@Column(name = "SEC_ADD_DEF_CODE_OID")
	private String secAddDefCodeOid;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ODEME_YAP_KIYMET_OID")
	private OdemeYapilacakKiymet odemeYapilacakKiymet;

	/** full constructor */
	public OdemeBilgileri(String refNo, String csdAccIdOid, String subAccountOid, String isinMicOid, BigDecimal nominal, String distListOid,
	        String opozeOid, String coreBankTransOid, String opStat, BigDecimal odemeTutari, String bankOid, String bankBranchOid,
	        String odemeYapilacakHesapNo, String recordStatus, tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet odemeYapilacakKiymet,
	        Date commissionDate, String secAddDefCodeOid) {
		this.refNo = refNo;
		this.csdAccIdOid = csdAccIdOid;
		this.subAccountOid = subAccountOid;
		this.isinMicOid = isinMicOid;
		this.nominal = nominal;
		this.distListOid = distListOid;
		this.balanceOid = opozeOid;
		this.coreBankTransOid = coreBankTransOid;
		this.opStat = opStat;
		this.odemeTutari = odemeTutari;
		this.bankOid = bankOid;
		this.bankBranchOid = bankBranchOid;
		this.odemeYapilacakHesapNo = odemeYapilacakHesapNo;
		this.recordStatus = recordStatus;
		this.odemeYapilacakKiymet = odemeYapilacakKiymet;
		this.commissionDate = commissionDate;
		this.secAddDefCodeOid = secAddDefCodeOid;
	}

	/** default constructor */
	public OdemeBilgileri() {
	}

	/** minimal constructor */
	public OdemeBilgileri(tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet odemeYapilacakKiymet) {
		this.odemeYapilacakKiymet = odemeYapilacakKiymet;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRefNo() {
		return this.refNo;
	}

	public void setRefNo(String refNo) {
		this.refNo = refNo;
	}

	public String getCsdAccIdOid() {
		return this.csdAccIdOid;
	}

	public void setCsdAccIdOid(String csdAccIdOid) {
		this.csdAccIdOid = csdAccIdOid;
	}

	public String getSubAccountOid() {
		return this.subAccountOid;
	}

	public void setSubAccountOid(String subAccountOid) {
		this.subAccountOid = subAccountOid;
	}

	public String getIsinMicOid() {
		return this.isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public BigDecimal getNominal() {
		return this.nominal;
	}

	public void setNominal(BigDecimal nominal) {
		this.nominal = nominal;
	}

	public String getDistListOid() {
		return this.distListOid;
	}

	public void setDistListOid(String distListOid) {
		this.distListOid = distListOid;
	}

	public String getBalanceOid() {
		return this.balanceOid;
	}

	public void setBalanceOid(String balanceOid) {
		this.balanceOid = balanceOid;
	}

	public String getCoreBankTransOid() {
		return this.coreBankTransOid;
	}

	public void setCoreBankTransOid(String coreBankTransOid) {
		this.coreBankTransOid = coreBankTransOid;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public BigDecimal getOdemeTutari() {
		return this.odemeTutari;
	}

	public void setOdemeTutari(BigDecimal odemeTutari) {
		this.odemeTutari = odemeTutari;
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

	public String getOdemeYapilacakHesapNo() {
		return this.odemeYapilacakHesapNo;
	}

	public void setOdemeYapilacakHesapNo(String odemeYapilacakHesapNo) {
		this.odemeYapilacakHesapNo = odemeYapilacakHesapNo;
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

	public Date getCommissionDate() {
		return commissionDate;
	}

	public void setCommissionDate(Date commissionDate) {
		this.commissionDate = commissionDate;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public String getSecAddDefCodeOid() {
		return secAddDefCodeOid;
	}

	public void setSecAddDefCodeOid(String secAddDefCodeOid) {
		this.secAddDefCodeOid = secAddDefCodeOid;
	}

	public boolean equals(Object other) {
		if (!(other instanceof OdemeBilgileri))
			return false;
		OdemeBilgileri castOther = (OdemeBilgileri) other;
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
