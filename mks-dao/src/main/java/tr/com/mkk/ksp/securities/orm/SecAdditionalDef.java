package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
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

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;
import tr.com.mkk.dao.cache.annotation.MksIndexedField;
import tr.com.mkk.dao.cache.enums.CacheType;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "SEC_ADDITIONAL_DEFS")
@Where(clause = "RECORD_STATUS='A'")
@MksCacheable(cacheName = "SecAdditionalDefCache", cacheType = CacheType.MAP)
public class SecAdditionalDef implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[SEC_ADDITIONAL_DEFS] tablosundaki [ADD_DEF_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE")
	@MksIndexedField
	@MksDisplayField(header = "Ek Tanım Kodu")
	private String addDefCode;

	@Column(name = "ADD_DEF_DESC")
	@MksDisplayField(header = "Ek Tanım Açıklama")
	private String addDefDesc;

	@Column(name = "BAN_REF_NO")
	private String banRefNo;

	@Column(name = "BAN_STAT")
	private String banStat;

	@Column(name = "BEAR_NOM")
	private String bearNominee;

	@Column(name = "CONTEXT")
	private String context;

	@NotNull(message = "[SEC_ADDITIONAL_DEFS] tablosundaki [OPEN_CLOSE_FLAG] kolonu zorunlu bir alandır.")
	@Column(name = "OPEN_CLOSE_FLAG")
	private String openCloseFlag;

	@Column(name = "PAYMENT_BAN")
	private String paymentBan;

	@Column(name = "USUFRUCT")
	private String usufruct;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@OneToMany(mappedBy = "secAdditionalDef", fetch = FetchType.LAZY)
	@Fetch(FetchMode.SELECT)
	private Set<Denomination> denominations;

	/** full constructor */
	public SecAdditionalDef(String addDefCode, String openCloseFlag, String paymentBan, String usufruct, String addDefDesc,
	        String banRefno, String banStat, String bearNominee, String context, Set denominations) {
		this.addDefCode = addDefCode;
		this.openCloseFlag = openCloseFlag;
		this.paymentBan = paymentBan;
		this.usufruct = usufruct;
		this.addDefDesc = addDefDesc;
		this.banRefNo = banRefno;
		this.banStat = banStat;
		this.denominations = denominations;
		this.bearNominee = bearNominee;
		this.context = context;
	}

	/** default constructor */
	public SecAdditionalDef() {
	}

	/** minimal constructor */
	public SecAdditionalDef(String addDefCode, String openCloseFlag, Set denominations) {
		this.addDefCode = addDefCode;
		this.openCloseFlag = openCloseFlag;
		this.denominations = denominations;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof SecAdditionalDef))
			return false;
		SecAdditionalDef castOther = (SecAdditionalDef) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	/**
	 * @return Returns the addDefCode.
	 */
	public String getAddDefCode() {
		return addDefCode;
	}

	/**
	 * @param addDefCode The addDefCode to set.
	 */
	public void setAddDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
	}

	/**
	 * @return Returns the addDefDesc.
	 */
	public String getAddDefDesc() {
		return addDefDesc;
	}

	/**
	 * @param addDefDesc The addDefDesc to set.
	 */
	public void setAddDefDesc(String addDefDesc) {
		this.addDefDesc = addDefDesc;
	}

	/**
	 * @return Returns the banRefno.
	 */
	public String getBanRefNo() {
		return banRefNo;
	}

	/**
	 * @param banRefno The banRefno to set.
	 */
	public void setBanRefNo(String banRefno) {
		this.banRefNo = banRefno;
	}

	/**
	 * @return Returns the banStat.
	 */
	public String getBanStat() {
		return banStat;
	}

	/**
	 * @param banStat The banStat to set.
	 */
	public void setBanStat(String banStat) {
		this.banStat = banStat;
	}

	/**
	 * @return Returns the bearNominee.
	 */
	public String getBearNominee() {
		return bearNominee;
	}

	/**
	 * @param bearNominee The bearNominee to set.
	 */
	public void setBearNominee(String bearNominee) {
		this.bearNominee = bearNominee;
	}

	/**
	 * @return Returns the context.
	 */
	public String getContext() {
		return context;
	}

	/**
	 * @param context The context to set.
	 */
	public void setContext(String context) {
		this.context = context;
	}

	/**
	 * @return Returns the denominations.
	 */
	public Set getDenominations() {
		return denominations;
	}

	/**
	 * @param denominations The denominations to set.
	 */
	public void setDenominations(Set denominations) {
		this.denominations = denominations;
	}

	/**
	 * @return Returns the objid.
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @param objid The objid to set.
	 */
	public void setObjid(String objid) {
		this.objid = objid;
	}

	/**
	 * @return Returns the openCloseFlag.
	 */
	public String getOpenCloseFlag() {
		return openCloseFlag;
	}

	/**
	 * @param openCloseFlag The openCloseFlag to set.
	 */
	public void setOpenCloseFlag(String openCloseFlag) {
		this.openCloseFlag = openCloseFlag;
	}

	/**
	 * @return Returns the paymentBan.
	 */
	public String getPaymentBan() {
		return paymentBan;
	}

	/**
	 * @param paymentBan The paymentBan to set.
	 */
	public void setPaymentBan(String paymentBan) {
		this.paymentBan = paymentBan;
	}

	/**
	 * @return Returns the recordStatus.
	 */
	public String getRecordStatus() {
		return recordStatus;
	}

	/**
	 * @param recordStatus The recordStatus to set.
	 */
	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	/**
	 * @return Returns the usufruct.
	 */
	public String getUsufruct() {
		return usufruct;
	}

	/**
	 * @param usufruct The usufruct to set.
	 */
	public void setUsufruct(String usufruct) {
		this.usufruct = usufruct;
	}

}