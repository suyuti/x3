package tr.com.mkk.ksp.redemption.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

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
@Table(name = "VARANT_KIYMET_ITFA_DETAYI")
@Where(clause = "RECORD_STATUS='A'")
public class VarantKiymetItfaDetay implements Serializable, Cloneable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@NotNull(message = "[VARANT_KIYMET_ITFA_DETAYI] tablosundaki [VARANT_DESC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "VARANT_DESC_OID")
	private String varantDescOid;

	/** nullable persistent field */
	@Column(name = "DISTRIBUTION_MBR_ID_OID")
	private String distMbrIdOid;

	/** nullable persistent field */
	@Column(name = "DISTRIBUTION_ACC_OID")
	private String distAccOid;

	/** nullable persistent field */
	@Column(name = "REDEMPTION_ISIN_OID")
	private String redemptionIsinOid;

	/** nullable persistent field */
	@NotNull(message = "[VARANT_KIYMET_ITFA_DETAYI] tablosundaki [RATIO] kolonu zorunlu bir alandır.")
	@Column(name = "RATIO")
	private BigDecimal ratio;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "REDEMPTION_ENDEKS_OID")
	private String redemptionEndeksOid;

	/** nullable persistent field */
	@Column(name = "REDEMPTION_CURRENCY_OID")
	private String redemptionCurrencyOid;

	/** nullable persistent field */
	@Column(name = "REDEMPTION_EMTIA_OID")
	private String redemptionEmtiaOid;

	public VarantKiymetItfaDetay(String objid, String varantDescOid, String distMbrIdOid, String distAccOid, String redemptionIsinOid,
	        BigDecimal ratio, String recordStatus, String redemptionEndeksOid, String redemptionCurrencyOid, String redemptionEmtiaOid) {
		super();
		this.objid = objid;
		this.varantDescOid = varantDescOid;
		this.distMbrIdOid = distMbrIdOid;
		this.distAccOid = distAccOid;
		this.redemptionIsinOid = redemptionIsinOid;
		this.ratio = ratio;
		this.recordStatus = recordStatus;
		this.redemptionEndeksOid = redemptionEndeksOid;
		this.redemptionCurrencyOid = redemptionCurrencyOid;
		this.redemptionEmtiaOid = redemptionEmtiaOid;
	}

	public VarantKiymetItfaDetay() {

	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getDistAccOid() {
		return distAccOid;
	}

	public void setDistAccOid(String distAccOid) {
		this.distAccOid = distAccOid;
	}

	public String getDistMbrIdOid() {
		return distMbrIdOid;
	}

	public void setDistMbrIdOid(String distMbrIdOid) {
		this.distMbrIdOid = distMbrIdOid;
	}

	public BigDecimal getRatio() {
		return ratio;
	}

	public void setRatio(BigDecimal ratio) {
		this.ratio = ratio;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getRedemptionIsinOid() {
		return redemptionIsinOid;
	}

	public void setRedemptionIsinOid(String redemptionIsinOid) {
		this.redemptionIsinOid = redemptionIsinOid;
	}

	public String getVarantDescOid() {
		return varantDescOid;
	}

	public void setVarantDescOid(String varantDescOid) {
		this.varantDescOid = varantDescOid;
	}

	public String getRedemptionEndeksOid() {
		return redemptionEndeksOid;
	}

	public void setRedemptionEndeksOid(String redemptionEndeksOid) {
		this.redemptionEndeksOid = redemptionEndeksOid;
	}

	public String getRedemptionCurrencyOid() {
		return redemptionCurrencyOid;
	}

	public void setRedemptionCurrencyOid(String redemptionCurrencyOid) {
		this.redemptionCurrencyOid = redemptionCurrencyOid;
	}

	public String getRedemptionEmtiaOid() {
		return redemptionEmtiaOid;
	}

	public void setRedemptionEmtiaOid(String redemptionEmtiaOid) {
		this.redemptionEmtiaOid = redemptionEmtiaOid;
	}

}
