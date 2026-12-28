package tr.com.mkk.ksp.edistress.orm;

import java.io.Serializable;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "EHACIZ_ENT.BANKA_OUT")
@Where(clause = "RECORD_STATUS='A'")
public class EDistressResponsePackage implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	@Column(name = "OID")
	private String objid;

	/** persistent field */
	@NotNull(message = "[BANKA_OUT] tablosundaki [PAKET_ID] kolonu zorunlu bir alandır.")
	@Column(name = "PAKET_ID")
	private String packageId;

	/** persistent field */
	@NotNull(message = "[BANKA_OUT] tablosundaki [HACIZ_ISTEK_PAKET_ID] kolonu zorunlu bir alandır.")
	@Column(name = "HACIZ_ISTEK_PAKET_ID")
	private String requestPackageId;

	/** persistent field */
	@NotNull(message = "[BANKA_OUT] tablosundaki [PAKET_TIPI] kolonu zorunlu bir alandır.")
	@Column(name = "PAKET_TIPI")
	private int packageType;

	/** persistent field */
	@NotNull(message = "[BANKA_OUT] tablosundaki [KAYIT_SAYISI] kolonu zorunlu bir alandır.")
	@Column(name = "KAYIT_SAYISI")
	private int recordCount;

	/** persistent field */
	@NotNull(message = "[BANKA_OUT] tablosundaki [PAKET_ICERIK_TARIH] kolonu zorunlu bir alandır.")
	@Column(name = "PAKET_ICERIK_TARIH")
	private String packageContentDate;

	/** persistent field */
	@NotNull(message = "[BANKA_OUT] tablosundaki [EKLENME_ZAMANI] kolonu zorunlu bir alandır.")
	@Column(name = "EKLENME_ZAMANI")
	private String additionTime;

	/** persistent field */
	@NotNull(message = "[BANKA_OUT] tablosundaki [OKUNDU] kolonu zorunlu bir alandır.")
	@Column(name = "OKUNDU")
	private int readFlag;

	@NotNull(message = "[BANKA_OUT] tablosundaki [VERSION] kolonu zorunlu bir alandır.")
	@Column(name = "VERSION")
	private int version;

	/** nullable persistent field */
	@Column(name = "DURUM_KODU")
	private int stateCode;

	/** nullable persistent field */
	@Column(name = "HATA")
	private String error;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public EDistressResponsePackage(String packageId, String requestPackageId, int packageType, int recordCount, String packageContentDate,
	        String additionTime, int readFlag, int stateCode, String error, String recordStatus) {
		this.packageId = packageId;
		this.requestPackageId = requestPackageId;
		this.packageType = packageType;
		this.recordCount = recordCount;
		this.packageContentDate = packageContentDate;
		this.additionTime = additionTime;
		this.readFlag = readFlag;
		this.stateCode = stateCode;
		this.error = error;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public EDistressResponsePackage() {
	}

	/** minimal constructor */
	public EDistressResponsePackage(String packageId, String requestPackageId, int packageType, int recordCount, String packageContentDate,
	        String additionTime, int readFlag) {
		this.packageId = packageId;
		this.requestPackageId = requestPackageId;
		this.packageType = packageType;
		this.recordCount = recordCount;
		this.packageContentDate = packageContentDate;
		this.additionTime = additionTime;
		this.readFlag = readFlag;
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

	public String getRequestPackageId() {
		return this.requestPackageId;
	}

	public void setRequestPackageId(String requestPackageId) {
		this.requestPackageId = requestPackageId;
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

	public int getStateCode() {
		return this.stateCode;
	}

	public void setStateCode(int stateCode) {
		this.stateCode = stateCode;
	}

	public String getError() {
		return this.error;
	}

	public void setError(String error) {
		this.error = error;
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
		if (!(other instanceof EDistressResponsePackage))
			return false;
		EDistressResponsePackage castOther = (EDistressResponsePackage) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public int getVersion() {
		return this.version;
	}

	public void setVersion(int version) {
		this.version = version;
	}

}
