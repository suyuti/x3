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
@Table(name = "DIBS_ITFA_REHIN_DETAYLARI")
@Where(clause = "RECORD_STATUS='A'")
public class RehinDetay implements Serializable {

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
	@NotNull(message = "[DIBS_ITFA_REHIN_DETAYLARI] tablosundaki [PL_AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "PL_AMOUNT")
	private BigDecimal rehinTutari;

	/** nullable persistent field */
	@NotNull(message = "[DIBS_ITFA_REHIN_DETAYLARI] tablosundaki [PL_LIST_OID] kolonu zorunlu bir alandır.")
	@Column(name = "PL_LIST_OID")
	private String plListOid;

	/** nullable persistent field */
	@NotNull(message = "[DIBS_ITFA_REHIN_DETAYLARI] tablosundaki [CSD_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "CSD_ACC_ID_OID")
	private String csdAccIdOid;

	/** nullable persistent field */
	@NotNull(message = "[DIBS_ITFA_REHIN_DETAYLARI] tablosundaki [SDR_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_MBR_ID_OID")
	private String mbrIdOid;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "DIBS_ODEME_BILGILERI_OID")
	private OdemeBilgileri odemeBilgileri;

	/** full constructor */
	public RehinDetay(BigDecimal rehinTutari, String plListOid, String csdAccIdOid, String mbrIdOid,
	        tr.com.mkk.ksp.redemption.orm.OdemeBilgileri odemeBilgileri) {
		this.rehinTutari = rehinTutari;
		this.plListOid = plListOid;
		this.csdAccIdOid = csdAccIdOid;
		this.mbrIdOid = mbrIdOid;
		this.odemeBilgileri = odemeBilgileri;
	}

	/** default constructor */
	public RehinDetay() {
	}

	/** minimal constructor */
	public RehinDetay(tr.com.mkk.ksp.redemption.orm.OdemeBilgileri odemeBilgileri) {
		this.odemeBilgileri = odemeBilgileri;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getRehinTutari() {
		return this.rehinTutari;
	}

	public void setRehinTutari(BigDecimal rehinTutari) {
		this.rehinTutari = rehinTutari;
	}

	public String getPlListOid() {
		return this.plListOid;
	}

	public void setPlListOid(String plListOid) {
		this.plListOid = plListOid;
	}

	public String getCsdAccIdOid() {
		return this.csdAccIdOid;
	}

	public void setCsdAccIdOid(String csdAccIdOid) {
		this.csdAccIdOid = csdAccIdOid;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public tr.com.mkk.ksp.redemption.orm.OdemeBilgileri getOdemeBilgileri() {
		return this.odemeBilgileri;
	}

	public void setOdemeBilgileri(tr.com.mkk.ksp.redemption.orm.OdemeBilgileri odemeBilgileri) {
		this.odemeBilgileri = odemeBilgileri;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof RehinDetay))
			return false;
		RehinDetay castOther = (RehinDetay) other;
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
