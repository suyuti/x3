package tr.com.mkk.ksp.edistress.orm;

import java.io.Serializable;
import java.sql.Blob;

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

import tr.com.mkk.dao.interfaces.EDistressPackageInf;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "EHACIZ_ENT_SGK.BANKA_IN")
@Where(clause = "RECORD_STATUS='A'")
public class ESGKDistressPackage implements Serializable, EDistressPackageInf {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7434032572189912804L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	@Column(name = "OID")
	private String objid;

	/** persistent field */
	@Column(name = "PAKET_ID")
	@NotNull(message = "[EHACIZ_ENT_SGK.BANKA_IN] tablosundaki [PAKET_ID] kolonu zorunlu bir alandır.")
	private String packageId;

	/** persistent field */
	@Column(name = "PAKET_TIPI")
	@NotNull(message = "[EHACIZ_ENT_SGK.BANKA_IN] tablosundaki [PAKET_TIPI] kolonu zorunlu bir alandır.")
	private int packageType;

	/** nullable persistent field */
	@Column(name = "KAYIT_SAYISI")
	private int recordCount;

	/** nullable persistent field */
	@Column(name = "PAKET_ICERIK_TARIH")
	private String packageContentDate;

	/** nullable persistent field */
	@Column(name = "EKLENME_ZAMANI")
	private String additionTime;

	/** nullable persistent field */
	@Column(name = "OKUNDU")
	private int readFlag;

	/** nullable persistent field */
	@Column(name = "PAKET_DURUM")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "XML_DOSYA")
	private Blob xmlFile;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public ESGKDistressPackage(String packageId, int packageType, int recordCount, String packageContentDate, String additionTime, int readFlag,
	        String opStat, Blob xmlFile, String recordStatus) {
		this.packageId = packageId;
		this.packageType = packageType;
		this.recordCount = recordCount;
		this.packageContentDate = packageContentDate;
		this.additionTime = additionTime;
		this.readFlag = readFlag;
		this.opStat = opStat;
		this.xmlFile = xmlFile;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public ESGKDistressPackage() {
	}

	/** minimal constructor */
	public ESGKDistressPackage(String packageId, int packageType) {
		this.packageId = packageId;
		this.packageType = packageType;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getPackageId() {
		return this.packageId;
	}

	public void setPackageId(String packageId) {
		this.packageId = packageId;
	}

	public int getPackageType() {
		return this.packageType;
	}

	public void setPackageType(int packageType) {
		this.packageType = packageType;
	}

	public int getRecordCount() {
		return this.recordCount;
	}

	public void setRecordCount(int recordCount) {
		this.recordCount = recordCount;
	}

	public String getPackageContentDate() {
		return this.packageContentDate;
	}

	public void setPackageContentDate(String packageContentDate) {
		this.packageContentDate = packageContentDate;
	}

	public String getAdditionTime() {
		return this.additionTime;
	}

	public void setAdditionTime(String additionTime) {
		this.additionTime = additionTime;
	}

	public int getReadFlag() {
		return this.readFlag;
	}

	public void setReadFlag(int readFlag) {
		this.readFlag = readFlag;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public Blob getXmlFile() {
		return this.xmlFile;
	}

	public void setXmlFile(Blob xmlFile) {
		this.xmlFile = xmlFile;
	}

	public String getRecordStatus() {
		return this.recordStatus;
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
		if (!(other instanceof ESGKDistressPackage))
			return false;
		ESGKDistressPackage castOther = (ESGKDistressPackage) other;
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
