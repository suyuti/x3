package tr.com.mkk.ksp.collateral.orm;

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
@Table(name = "PL_BALANCE")
@Where(clause = "RECORD_STATUS='A'")
public class PlBalance implements Serializable {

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
	@NotNull(message = "[PL_BALANCE] tablosundaki [PL_OID] kolonu zorunlu bir alandır.")
	@Column(name = "PL_OID")
	private String plOid;

	/** nullable persistent field */
	@NotNull(message = "[PL_BALANCE] tablosundaki [PL_BALANCE] kolonu zorunlu bir alandır.")
	@Column(name = "PL_BALANCE")
	private BigDecimal plBalance;

	/** nullable persistent field */
	@Column(name = "BAL_DATE")
	@Convert(converter = DateStringConverter.class)
	private String balDate;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@NotNull(message = "[PL_BALANCE] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinsMicOid;

	/** persistent field */
	@NotNull(message = "[PL_BALANCE] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String secAdditionalDefOid;

	/** persistent field */
	@Column(name = "PL_EXIT_FLAG")
	private String plExitFlag;

	/** persistent field */
	@Column(name = "ALT_ART_FLAG")
	private String altArtFlag;

	/** full constructor */
	public PlBalance(String plOid, BigDecimal plBalance, String balDate, String recordStatus,
	        String isinsMicOid, String secAdditionalDefOid, String plExitFlag, String altArtFlag) {
		this.plOid = plOid;
		this.plBalance = plBalance;
		this.balDate = balDate;
		this.recordStatus = recordStatus;
		this.isinsMicOid = isinsMicOid;
		this.secAdditionalDefOid = secAdditionalDefOid;
		this.plExitFlag = plExitFlag;
		this.altArtFlag = altArtFlag;
	}

	/** default constructor */
	public PlBalance() {
	}

	/** minimal constructor */
	public PlBalance(String isinsMicOid, String secAdditionalDefOid) {
		this.isinsMicOid = isinsMicOid;
		this.secAdditionalDefOid = secAdditionalDefOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getPlOid() {
		return this.plOid;
	}

	public void setPlOid(String plOid) {
		this.plOid = plOid;
	}

	public BigDecimal getPlBalance() {
		return this.plBalance;
	}

	public void setPlBalance(BigDecimal plBalance) {
		this.plBalance = plBalance;
	}

	public String getBalDate() {
		return this.balDate;
	}

	public void setBalDate(String balDate) {
		this.balDate = balDate;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getIsinsMicOid() {
		return this.isinsMicOid;
	}

	public void setIsinsMicOid(String isinsMicOid) {
		this.isinsMicOid = isinsMicOid;
	}

	public String getSecAdditionalDefOid() {
		return this.secAdditionalDefOid;
	}

	public void setSecAdditionalDefOid(String secAdditionalDefOid) {
		this.secAdditionalDefOid = secAdditionalDefOid;
	}

	public String getPlExitFlag() {
		return plExitFlag;
	}

	public void setPlExitFlag(String plExitFlag) {
		this.plExitFlag = plExitFlag;
	}

	public String getAltArtFlag() {
		return altArtFlag;
	}

	public void setAltArtFlag(String altArtFlag) {
		this.altArtFlag = altArtFlag;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof PlBalance))
			return false;
		PlBalance castOther = (PlBalance) other;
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
