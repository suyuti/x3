package tr.com.mkk.ksp.redemption.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "DIBS_ODEME_YAPILACAK_KIY_MIK")
@Where(clause = "RECORD_STATUS='A'")
public class OdemeYapilacakKiymetMiktari implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[DIBS_ODEME_YAPILACAK_KIY_MIK] tablosundaki [DEPO_KODU] kolonu zorunlu bir alandır.")
	@Column(name = "DEPO_KODU")
	private String depoKodu;

	/** nullable persistent field */
	@Column(name = "MIKTAR")
	private BigDecimal miktar;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "ODEME_YAP_KIYMET_OID")
	private OdemeYapilacakKiymet odemeYapilacakKiymet;

	/** full constructor */
	public OdemeYapilacakKiymetMiktari(String depoKodu, BigDecimal miktar, String recordStatus,
	        tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet odemeYapilacakKiymet) {
		this.depoKodu = depoKodu;
		this.miktar = miktar;
		this.recordStatus = recordStatus;
		this.odemeYapilacakKiymet = odemeYapilacakKiymet;
	}

	/** default constructor */
	public OdemeYapilacakKiymetMiktari() {
	}

	/** minimal constructor */
	public OdemeYapilacakKiymetMiktari(String depoKodu, tr.com.mkk.ksp.redemption.orm.OdemeYapilacakKiymet odemeYapilacakKiymet) {
		this.depoKodu = depoKodu;
		this.odemeYapilacakKiymet = odemeYapilacakKiymet;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getDepoKodu() {
		return this.depoKodu;
	}

	public void setDepoKodu(String depoKodu) {
		this.depoKodu = depoKodu;
	}

	public BigDecimal getMiktar() {
		return this.miktar;
	}

	public void setMiktar(BigDecimal miktar) {
		this.miktar = miktar;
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

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof OdemeYapilacakKiymetMiktari))
			return false;
		OdemeYapilacakKiymetMiktari castOther = (OdemeYapilacakKiymetMiktari) other;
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
