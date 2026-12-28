package tr.com.mkk.ksp.edistress.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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
@Table(name = "EHACIZ_ENT.ENT_HACIZ_ISLEM_HESAP_BIL")
@Where(clause = "RECORD_STATUS='A'")
public class EDistressProcessAccount implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	@Column(name = "OID")
	private String objid;

	/** persistent field */
	@NotNull(message = "[ENT_HACIZ_ISLEM_HESAP_BIL] tablosundaki [HACIZ_ISLEM_OID] kolonu zorunlu bir alandır.")
	@Column(name = "HACIZ_ISLEM_OID")
	private String distressProcess;

	/** nullable persistent field */
	@NotNull(message = "[ENT_HACIZ_ISLEM_HESAP_BIL] tablosundaki [HESAP_NO] kolonu zorunlu bir alandır.")
	@Column(name = "HESAP_NO")
	private String accountNo;

	/** persistent field */
	@NotNull(message = "[ENT_HACIZ_ISLEM_HESAP_BIL] tablosundaki [TUR_KODU] kolonu zorunlu bir alandır.")
	@Column(name = "TUR_KODU")
	private String classCode;

	/** nullable persistent field */
	@NotNull(message = "[ENT_HACIZ_ISLEM_HESAP_BIL] tablosundaki [TIP] kolonu zorunlu bir alandır.")
	@Column(name = "TIP")
	private BigDecimal type;

	/** nullable persistent field */
	@Column(name = "KIYMET_UYE_KOD ")
	private String securityUserCode;

	/** nullable persistent field */
	@Column(name = "KIYMET_KOD")
	private String securityCode;

	/** persistent field */
	@Column(name = "KIYMET_TUR ")
	private String securityClass;

	/** persistent field */
	@NotNull(message = "[ENT_HACIZ_ISLEM_HESAP_BIL] tablosundaki [TUTAR] kolonu zorunlu bir alandır.")
	@Column(name = "TUTAR")
	private BigDecimal amount;

	/** nullable persistent field */
	@Column(name = "KIYMET_MIKTAR")
	private BigDecimal securityAmount;

	/** nullable persistent field */
	@Column(name = "KIYMET_ALT_HESAP")
	private String securitySubAccount;

	/** nullable persistent field */
	@Column(name = "KIYMET_EK_TANIM")
	private String addDefCode;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public EDistressProcessAccount(String distressProcess, String accountNo, String classCode, BigDecimal type, String securityUserCode,
	        String securityCode, String securityClass, BigDecimal amount, BigDecimal securityAmount, String securitySubAccount, String addDefCode,
	        String recordStatus) {
		this.distressProcess = distressProcess;
		this.accountNo = accountNo;
		this.classCode = classCode;
		this.type = type;
		this.securityUserCode = securityUserCode;
		this.securityCode = securityCode;
		this.securityClass = securityClass;
		this.amount = amount;
		this.securityAmount = securityAmount;
		this.amount = amount;
		this.securitySubAccount = securitySubAccount;
		this.addDefCode = addDefCode;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public EDistressProcessAccount() {
	}

	/** minimal constructor */
	public EDistressProcessAccount(String distressProcess, String accountNo, String classCode, BigDecimal amount) {
		this.distressProcess = distressProcess;
		this.accountNo = accountNo;
		this.classCode = classCode;
		this.amount = amount;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getDistressProcess() {
		return this.distressProcess;
	}

	public void setDistressProcess(String distressProcess) {
		this.distressProcess = distressProcess;
	}

	public String getAccountNo() {
		return this.accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public String getClassCode() {
		return this.classCode;
	}

	public void setClassCode(String classCode) {
		this.classCode = classCode;
	}

	public BigDecimal getType() {
		return this.type;
	}

	public void setType(BigDecimal type) {
		this.type = type;
	}

	public String getSecurityUserCode() {
		return this.securityUserCode;
	}

	public void setSecurityUserCode(String securityUserCode) {
		this.securityUserCode = securityUserCode;
	}

	public String getSecurityCode() {
		return this.securityCode;
	}

	public void setSecurityCode(String securityCode) {
		this.securityCode = securityCode;
	}

	public String getSecurityClass() {
		return this.securityClass;
	}

	public void setSecurityClass(String securityClass) {
		this.securityClass = securityClass;
	}

	public BigDecimal getSecurityAmount() {
		return this.securityAmount;
	}

	public void setSecurityAmount(BigDecimal securityAmount) {
		this.securityAmount = securityAmount;
	}

	public String getSecuritySubAccount() {
		return this.securitySubAccount;
	}

	public void setSecuritySubAccount(String securitySubAccount) {
		this.securitySubAccount = securitySubAccount;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getAddDefCode() {
		return this.addDefCode;
	}

	public void setAddDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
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
		if (!(other instanceof EDistressProcessAccount))
			return false;
		EDistressProcessAccount castOther = (EDistressProcessAccount) other;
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
