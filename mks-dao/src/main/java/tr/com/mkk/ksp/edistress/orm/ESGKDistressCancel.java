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

import tr.com.mkk.dao.interfaces.EDistressCancelInf;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "EHACIZ_ENT_SGK.ENT_HACIZ_IPTAL")
@Where(clause = "RECORD_STATUS='A'")
public class ESGKDistressCancel implements Serializable, EDistressCancelInf {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	@Column(name = "OID")
	private String objid;

	/** persistent field */
	@Column(name = "HACIZ_IPTAL_PAKET_ID")
	@NotNull(message = "[EHACIZ_ENT_SGK.ENT_HACIZ_IPTAL] tablosundaki [HACIZ_IPTAL_PAKET_ID] kolonu zorunlu bir alandır.")
	private String packageId;

	/** persistent field */
	@Column(name = "VDKODU")
	@NotNull(message = "[EHACIZ_ENT_SGK.ENT_HACIZ_IPTAL] tablosundaki [VDKODU] kolonu zorunlu bir alandır.")
	private String taxOffice;

	/** persistent field */
	@Column(name = "HBNO")
	@NotNull(message = "[EHACIZ_ENT_SGK.ENT_HACIZ_IPTAL] tablosundaki [HBNO] kolonu zorunlu bir alandır.")
	private String hbno;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "DURUM")
	@NotNull(message = "[EHACIZ_ENT_SGK.ENT_HACIZ_IPTAL] tablosundaki [DURUM] kolonu zorunlu bir alandır.")
	private String opStat;

	/** full constructor */
	public ESGKDistressCancel(String packageId, String taxOffice, String hbno, String recordStatus) {
		this.packageId = packageId;
		this.taxOffice = taxOffice;
		this.hbno = hbno;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public ESGKDistressCancel() {
	}

	/** minimal constructor */
	public ESGKDistressCancel(String packageId, String taxOffice, String hbno) {
		this.packageId = packageId;
		this.taxOffice = taxOffice;
		this.hbno = hbno;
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

	public String getTaxOffice() {
		return this.taxOffice;
	}

	public void setTaxOffice(String taxOffice) {
		this.taxOffice = taxOffice;
	}

	public String getHbno() {
		return this.hbno;
	}

	public void setHbno(String hbno) {
		this.hbno = hbno;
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
		if (!(other instanceof ESGKDistressCancel))
			return false;
		ESGKDistressCancel castOther = (ESGKDistressCancel) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

}
