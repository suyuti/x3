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
@Table(name = "EHACIZ_ENT.ENT_HACIZ_CVP_HESAP_BIL_DHA")
@Where(clause = "RECORD_STATUS='A'")
public class EDistressResponseAccountDHA implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	@Column(name = "OID")
	private String objid;

	/** persistent field */
	@NotNull(message = "[ENT_HACIZ_CVP_HESAP_BIL_DHA] tablosundaki [HACIZ_CEVAP_HESAP_BILGI_OID] kolonu zorunlu bir alandır.")
	@Column(name = "HACIZ_CEVAP_HESAP_BILGI_OID")
	private String distressResponseAccountOid;

	/** nullable persistent field */
	@NotNull(message = "[ENT_HACIZ_CVP_HESAP_BIL_DHA] tablosundaki [KOD] kolonu zorunlu bir alandır.")
	@Column(name = "KOD")
	private int code;

	/** nullable persistent field */
	@NotNull(message = "[ENT_HACIZ_CVP_HESAP_BIL_DHA] tablosundaki [TUTAR] kolonu zorunlu bir alandır.")
	@Column(name = "TUTAR")
	private BigDecimal amount;

	/** nullable persistent field */
	@Column(name = "ACIKLAMA")
	private String explanation;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@NotNull(message = "[ENT_HACIZ_CVP_HESAP_BIL_DHA] tablosundaki [HACIZ_SIRA_NO] kolonu zorunlu bir alandır.")
	@Column(name = "HACIZ_SIRA_NO")
	private int hacizSiraNo;

	@Column(name = "KURUM_KOD")
	private String kurumKod;

	@Column(name = "KURUM_AD")
	private String kurumAd;

	@Column(name = "HACIZ_TATBIK_ZAMAN")
	private String hacizTatbikZamani;

	/** full constructor */
	public EDistressResponseAccountDHA(String distressResponseAccountOid, int code, BigDecimal amount, String explanation, String recordStatus) {
		this.distressResponseAccountOid = distressResponseAccountOid;
		this.code = code;
		this.amount = amount;
		this.explanation = explanation;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public EDistressResponseAccountDHA() {
	}

	/** minimal constructor */
	public EDistressResponseAccountDHA(String distressResponseAccountOid) {
		this.distressResponseAccountOid = distressResponseAccountOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getDistressResponseAccountOid() {
		return this.distressResponseAccountOid;
	}

	public void setDistressResponseAccountOid(String distressResponseAccountOid) {
		this.distressResponseAccountOid = distressResponseAccountOid;
	}

	public int getCode() {
		return this.code;
	}

	public void setCode(int code) {
		this.code = code;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getExplanation() {
		return this.explanation;
	}

	public void setExplanation(String explanation) {
		this.explanation = explanation;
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
		if (!(other instanceof EDistressResponseAccountDHA))
			return false;
		EDistressResponseAccountDHA castOther = (EDistressResponseAccountDHA) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public int getHacizSiraNo() {
		return hacizSiraNo;
	}

	public void setHacizSiraNo(int hacizSiraNo) {
		this.hacizSiraNo = hacizSiraNo;
	}

	public String getKurumKod() {
		return kurumKod;
	}

	public void setKurumKod(String kurumKod) {
		this.kurumKod = kurumKod;
	}

	public String getKurumAd() {
		return kurumAd;
	}

	public void setKurumAd(String kurumAd) {
		this.kurumAd = kurumAd;
	}

	public String getHacizTatbikZamani() {
		return hacizTatbikZamani;
	}

	public void setHacizTatbikZamani(String hacizTatbikZamani) {
		this.hacizTatbikZamani = hacizTatbikZamani;
	}

}
