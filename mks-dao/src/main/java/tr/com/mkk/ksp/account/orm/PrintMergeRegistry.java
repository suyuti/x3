package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "PRINT_MERGE_REGISTRY")
@Where(clause = "RECORD_STATUS='A'")
public class PrintMergeRegistry implements Serializable {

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
	@NotNull(message = "[PRINT_MERGE_REGISTRY] tablosundaki [ORDER_NO] kolonu zorunlu bir alandır.")
	@Column(name = "ORDER_NO")
	private BigDecimal orderNo;

	/** nullable persistent field */
	@NotNull(message = "[PRINT_MERGE_REGISTRY] tablosundaki [OLD_REGISTRY_NO] kolonu zorunlu bir alandır.")
	@Column(name = "OLD_REGISTRY_NO")
	private BigDecimal oldRegNo;

	/** nullable persistent field */
	@NotNull(message = "[PRINT_MERGE_REGISTRY] tablosundaki [NEW_REGISTRY_NO] kolonu zorunlu bir alandır.")
	@Column(name = "NEW_REGISTRY_NO")
	private BigDecimal newRegNo;

	/** nullable persistent field */
	@NotNull(message = "[PRINT_MERGE_REGISTRY] tablosundaki [REQUEST_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "REQUEST_DATE")
	@Convert(converter = DateStringConverter.class)
	private String reqDate;

	@NotNull(message = "[PRINT_MERGE_REGISTRY] tablosundaki [REQUEST_TIME] kolonu zorunlu bir alandır.")
	@Column(name = "REQUEST_TIME")
	private String reqTime;

	/** nullable persistent field */
	@NotNull(message = "[PRINT_MERGE_REGISTRY] tablosundaki [MBR_USERCODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_USERCODE_OID")
	private String mbrUserCodeOid;

	/** nullable persistent field */
	@NotNull(message = "[PRINT_MERGE_REGISTRY] tablosundaki [PRINT_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "PRINT_STAT")
	private String printStat;

	@Column(name = "PRINT_DATE")
	@Convert(converter = DateStringConverter.class)
	private String printDate;

	@Column(name = "PRINT_TIME")
	private String printTime;

	/** nullable persistent field */
	@NotNull(message = "[PRINT_MERGE_REGISTRY] tablosundaki [ARRIVAL_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "ARRIVAL_STAT")
	private String arrivalStat;

	@Column(name = "ARRIVAL_DATE")
	@Convert(converter = DateStringConverter.class)
	private String arrivalDate;

	@Column(name = "ARRIVAL_TIME")
	private String arrivalTime;

	/** nullable persistent field */
	@Column(name = "POSTAL_BARCODE")
	private String postalBarcode;

	/** nullable persistent field */
	@Column(name = "COUNTY_CODE_OID")
	private String countyCodeOid;

	@Column(name = "ADDRESS")
	private String address;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public PrintMergeRegistry() {
		super();
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof PrintMergeRegistry))
			return false;
		PrintMergeRegistry castOther = (PrintMergeRegistry) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getArrivalDate() {
		return arrivalDate;
	}

	public void setArrivalDate(String arrivalDate) {
		this.arrivalDate = arrivalDate;
	}

	public String getArrivalStat() {
		return arrivalStat;
	}

	public void setArrivalStat(String arrivalStat) {
		this.arrivalStat = arrivalStat;
	}

	public String getArrivalTime() {
		return arrivalTime;
	}

	public void setArrivalTime(String arrivalTime) {
		this.arrivalTime = arrivalTime;
	}

	public String getMbrUserCodeOid() {
		return mbrUserCodeOid;
	}

	public void setMbrUserCodeOid(String mbrUserCodeOid) {
		this.mbrUserCodeOid = mbrUserCodeOid;
	}

	public BigDecimal getNewRegNo() {
		return newRegNo;
	}

	public void setNewRegNo(BigDecimal newRegNo) {
		this.newRegNo = newRegNo;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getOldRegNo() {
		return oldRegNo;
	}

	public void setOldRegNo(BigDecimal oldRegNo) {
		this.oldRegNo = oldRegNo;
	}

	public BigDecimal getOrderNo() {
		return orderNo;
	}

	public void setOrderNo(BigDecimal orderNo) {
		this.orderNo = orderNo;
	}

	public String getPostalBarcode() {
		return postalBarcode;
	}

	public void setPostalBarcode(String postalBarcode) {
		this.postalBarcode = postalBarcode;
	}

	public String getPrintDate() {
		return printDate;
	}

	public void setPrintDate(String printDate) {
		this.printDate = printDate;
	}

	public String getPrintStat() {
		return printStat;
	}

	public void setPrintStat(String printStat) {
		this.printStat = printStat;
	}

	public String getPrintTime() {
		return printTime;
	}

	public void setPrintTime(String printTime) {
		this.printTime = printTime;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getReqDate() {
		return reqDate;
	}

	public void setReqDate(String reqDate) {
		this.reqDate = reqDate;
	}

	public String getReqTime() {
		return reqTime;
	}

	public void setReqTime(String reqTime) {
		this.reqTime = reqTime;
	}

	public String getCountyCodeOid() {
		return this.countyCodeOid;
	}

	public void setCountyCodeOid(String countyCodeOid) {
		this.countyCodeOid = countyCodeOid;
	}
}
