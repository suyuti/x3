package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "ACC_STAT_NOTIFS")
@Where(clause = "RECORD_STATUS='A'")
public class AccStatNotif implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "PRINT_DATE")
	@Convert(converter = DateStringConverter.class)
	private String printDate;

	/** nullable persistent field */
	@Column(name = "PRINT_STAT")
	private String printStat;

	/** nullable persistent field */
	@NotNull(message = "[ACC_STAT_NOTIFS] tablosundaki [ACC_STAT_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "ACC_STAT_DATE")
	@Convert(converter = DateStringConverter.class)
	private String accStatDate;

	/** nullable persistent field */
	@Column(name = "POSTAL_BARCODE")
	private String postalBarcode;

	/** nullable persistent field */
	@Column(name = "NOTIF_ADDRESS")
	private String notifAddress;

	/** nullable persistent field */
	@Column(name = "ACCESS_STAT")
	private String accessStat;

	/** nullable persistent field */
	@Column(name = "REFUSAL_DATE")
	@Convert(converter = DateStringConverter.class)
	private String refusalDate;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */

	/** nullable persistent field */

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REGISTRY_NO_OID")
	private Investor investor;

	/** full constructor */
	public AccStatNotif(String printDate, String printStat, String accStatDate, String postalBarcode, String notifAddress, String accessStat,
	        String refusalDate, String recordStatus,   
	        tr.com.mkk.ksp.account.orm.Investor investor) {
		this.printDate = printDate;
		this.printStat = printStat;
		this.accStatDate = accStatDate;
		this.postalBarcode = postalBarcode;
		this.notifAddress = notifAddress;
		this.accessStat = accessStat;
		this.refusalDate = refusalDate;
		this.recordStatus = recordStatus;

		this.investor = investor;
	}

	/** default constructor */
	public AccStatNotif() {
	}

	/** minimal constructor */
	public AccStatNotif(tr.com.mkk.ksp.account.orm.Investor investor) {
		this.investor = investor;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getPrintDate() {
		return this.printDate;
	}

	public void setPrintDate(String printDate) {
		this.printDate = printDate;
	}

	public String getPrintStat() {
		return this.printStat;
	}

	public void setPrintStat(String printStat) {
		this.printStat = printStat;
	}

	public String getAccStatDate() {
		return this.accStatDate;
	}

	public void setAccStatDate(String accStatDate) {
		this.accStatDate = accStatDate;
	}

	public String getPostalBarcode() {
		return this.postalBarcode;
	}

	public void setPostalBarcode(String postalBarcode) {
		this.postalBarcode = postalBarcode;
	}

	public String getNotifAddress() {
		return this.notifAddress;
	}

	public void setNotifAddress(String notifAddress) {
		this.notifAddress = notifAddress;
	}

	public String getAccessStat() {
		return this.accessStat;
	}

	public void setAccessStat(String accessStat) {
		this.accessStat = accessStat;
	}

	public String getRefusalDate() {
		return this.refusalDate;
	}

	public void setRefusalDate(String refusalDate) {
		this.refusalDate = refusalDate;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.account.orm.Investor getInvestor() {
		return this.investor;
	}

	public void setInvestor(tr.com.mkk.ksp.account.orm.Investor investor) {
		this.investor = investor;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof AccStatNotif))
			return false;
		AccStatNotif castOther = (AccStatNotif) other;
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
