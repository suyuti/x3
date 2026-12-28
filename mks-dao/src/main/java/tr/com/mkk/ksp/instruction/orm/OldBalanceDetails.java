package tr.com.mkk.ksp.instruction.orm;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "OLD_BALANCE_DETAILS")
@Where(clause = "RECORD_STATUS='A'")
public class OldBalanceDetails implements Serializable {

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
	@Column(name = "BAL_TARIH")
	private Date balTarih;

	/** nullable persistent field */
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	/** nullable persistent field */
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;

	/** nullable persistent field */
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** nullable persistent field */
	@Column(name = "CSD_ACC_ID_OID")
	private String csdAccIdOid;

	/** nullable persistent field */
	@Column(name = "SUB_ACC_CODE_OID")
	private String subAccCodeOid;

	/** nullable persistent field */
	@Column(name = "PL_LIST_OID")
	private String plListOid;

	/** nullable persistent field */
	@Column(name = "DIST_LIST_OID")
	private String distListOid;

	/** nullable persistent field */
	@Column(name = "GK_LIST_OID")
	private String gkListOid;

	/** nullable persistent field */
	@Column(name = "RETENTIONS_OID")
	private String retentionsOid;

	/** nullable persistent field */
	@Column(name = "PAYMENT_BANS_OID")
	private String paymentBansOid;

	/** nullable persistent field */
	@Column(name = "BALANCE")
	private BigDecimal balance;

	/** default constructor */
	public OldBalanceDetails() {
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof OldBalanceDetails))
			return false;
		OldBalanceDetails castOther = (OldBalanceDetails) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getAddDefCodeOid() {
		return addDefCodeOid;
	}

	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	public Date getBalTarih() {
		return balTarih;
	}

	public void setBalTarih(Date balTarih) {
		this.balTarih = balTarih;
	}

	public String getCsdAccIdOid() {
		return csdAccIdOid;
	}

	public void setCsdAccIdOid(String csdAccIdOid) {
		this.csdAccIdOid = csdAccIdOid;
	}

	public String getDistListOid() {
		return distListOid;
	}

	public void setDistListOid(String distListOid) {
		this.distListOid = distListOid;
	}

	public String getGkListOid() {
		return gkListOid;
	}

	public void setGkListOid(String gkListOid) {
		this.gkListOid = gkListOid;
	}

	public String getIsinMicOid() {
		return isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getPaymentBansOid() {
		return paymentBansOid;
	}

	public void setPaymentBansOid(String paymentBansOid) {
		this.paymentBansOid = paymentBansOid;
	}

	public String getPlListOid() {
		return plListOid;
	}

	public void setPlListOid(String plListOid) {
		this.plListOid = plListOid;
	}

	public String getRetentionsOid() {
		return retentionsOid;
	}

	public void setRetentionsOid(String retentionsOid) {
		this.retentionsOid = retentionsOid;
	}

	public String getSubAccCodeOid() {
		return subAccCodeOid;
	}

	public void setSubAccCodeOid(String subAccCodeOid) {
		this.subAccCodeOid = subAccCodeOid;
	}

	public BigDecimal getBalance() {
		return balance;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

}
