package tr.com.mkk.ksp.securities.orm;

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
@DynamicInsert
@DynamicUpdate
@Table(name = "TAKSITLI_ITFA_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class TaksitliItfaEntries implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "ISIN_OID")
	private String isinOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "ODEME_TARIHI")
	private Date odemeTarihi;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "ENT_MSG_ID_OID")
	private String entMsgIdOid;

	@Column(name = "APP_CAN_MSG_ID_OID")
	private String appCanMsgIdOid;

	@Column(name = "TAKSITLI_ITFA_OBJID")
	private String taksitliItfaOid;

	@Column(name = "ODEME_ORANI")
	private BigDecimal odemeOrani;

	@Column(name = "ODEME_DOVIZ_KURU")
	private BigDecimal odemeDovizKuru;

	@Column(name = "ODEME_MIKTARI")
	private BigDecimal odemeMiktari;
	
	@Column(name = "IS_FROM_KAP")
	private String isFromKap;
	
	@Column(name = "SEC_ENTRY_OID")
	private String secEntryOid;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getIsinOid() {
		return isinOid;
	}

	public void setIsinOid(String isinOid) {
		this.isinOid = isinOid;
	}

	public Date getOdemeTarihi() {
		return odemeTarihi;
	}

	public void setOdemeTarihi(Date odemeTarihi) {
		this.odemeTarihi = odemeTarihi;
	}

	public BigDecimal getOdemeOrani() {
		return odemeOrani;
	}

	public void setOdemeOrani(BigDecimal odemeOrani) {
		this.odemeOrani = odemeOrani;
	}

	public BigDecimal getOdemeDovizKuru() {
		return odemeDovizKuru;
	}

	public void setOdemeDovizKuru(BigDecimal odemeDovizKuru) {
		this.odemeDovizKuru = odemeDovizKuru;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getEntMsgIdOid() {
		return entMsgIdOid;
	}

	public void setEntMsgIdOid(String entMsgIdOid) {
		this.entMsgIdOid = entMsgIdOid;
	}

	public String getAppCanMsgIdOid() {
		return appCanMsgIdOid;
	}

	public void setAppCanMsgIdOid(String appCanMsgIdOid) {
		this.appCanMsgIdOid = appCanMsgIdOid;
	}

	public String getTaksitliItfaOid() {
		return taksitliItfaOid;
	}

	public void setTaksitliItfaOid(String taksitliItfaOid) {
		this.taksitliItfaOid = taksitliItfaOid;
	}

	public BigDecimal getOdemeMiktari() {
		return odemeMiktari;
	}

	public void setOdemeMiktari(BigDecimal odemeMiktari) {
		this.odemeMiktari = odemeMiktari;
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
		return new ToStringBuilder(this).append("objid", getObjid()).toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof TaksitliItfaEntries))
			return false;
		TaksitliItfaEntries castOther = (TaksitliItfaEntries) other;
		return new EqualsBuilder().append(this.getObjid(), castOther.getObjid()).isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder().append(getObjid()).toHashCode();
	}
}