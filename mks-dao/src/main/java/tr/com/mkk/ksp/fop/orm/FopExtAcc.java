package tr.com.mkk.ksp.fop.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "FOP_EXT_ACCS")
@Where(clause = "RECORD_STATUS='A'")
public class FopExtAcc implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "PLACE_OF_SETTL_BIC")
	private String placeOfSettlBic;

	@Column(name = "PLACE_OF_SETTL")
	private String placeOfSettl;

	@Column(name = "FOP_EXT_ACC")
	private String fopExtAcc;

	@Column(name = "EXT_MBR_TITLE")
	private String extMbrTitle;

	@Column(name = "EXT_MBR_ID")
	private String extMbrId;

	@Column(name = "EXT_MBR_BIC")
	private String extMbrBic;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public FopExtAcc(String objid, String placeOfSettlBic, String placeOfSettl,
	        String fopExtAcc, String extMbrTitle, String extMbrId,
	        String extMbrBic, String recordStatus) {
		super();
		this.objid = objid;
		this.placeOfSettlBic = placeOfSettlBic;
		this.placeOfSettl = placeOfSettl;
		this.fopExtAcc = fopExtAcc;
		this.extMbrTitle = extMbrTitle;
		this.extMbrId = extMbrId;
		this.extMbrBic = extMbrBic;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public FopExtAcc() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getPlaceOfSettlBic() {
		return placeOfSettlBic;
	}

	public void setPlaceOfSettlBic(String placeOfSettlBic) {
		this.placeOfSettlBic = placeOfSettlBic;
	}

	public String getPlaceOfSettl() {
		return placeOfSettl;
	}

	public void setPlaceOfSettl(String placeOfSettl) {
		this.placeOfSettl = placeOfSettl;
	}

	public String getFopExtAcc() {
		return fopExtAcc;
	}

	public void setFopExtAcc(String fopExtAcc) {
		this.fopExtAcc = fopExtAcc;
	}

	public String getExtMbrTitle() {
		return extMbrTitle;
	}

	public void setExtMbrTitle(String extMbrTitle) {
		this.extMbrTitle = extMbrTitle;
	}

	public String getExtMbrId() {
		return extMbrId;
	}

	public void setExtMbrId(String extMbrId) {
		this.extMbrId = extMbrId;
	}

	public String getExtMbrBic() {
		return extMbrBic;
	}

	public void setExtMbrBic(String extMbrBic) {
		this.extMbrBic = extMbrBic;
	}

	public String getRecordStatus() {
		return recordStatus;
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
		if (!(other instanceof FopExtAcc))
			return false;
		FopExtAcc castOther = (FopExtAcc) other;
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
