package tr.com.mkk.ksp.distress.orm;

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
@Table(name = "DIST_LISTS")
@Where(clause = "RECORD_STATUS='A'")
public class DistressList implements Serializable {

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
	@NotNull(message = "[DIST_LISTS] tablosundaki [FROM_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "FROM_MBR_ID_OID")
	private String fromMbrIdOid;

	/** nullable persistent field */
	@NotNull(message = "[DIST_LISTS] tablosundaki [FROM_CSD_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "FROM_CSD_ACC_ID_OID")
	private String fromCsdAccIdOid;

	/** nullable persistent field */
	@NotNull(message = "[DIST_LISTS] tablosundaki [FROM_SUB_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "FROM_SUB_ACC_ID_OID")
	private String fromSubAccIdOid;

	/** nullable persistent field */
	@Column(name = "PL_LIST_OID")
	private String plListOid;

	/** nullable persistent field */
	@Column(name = "GK_LIST_OID")
	private String gkListOid;

	/** nullable persistent field */
	@NotNull(message = "[DIST_LISTS] tablosundaki [INV_REG_NO_OID] kolonu zorunlu bir alandır.")
	@Column(name = "INV_REG_NO_OID")
	private String invRegNoOid;

	/** nullable persistent field */
	@Column(name = "REFERENCE_NO")
	private BigDecimal referenceNo;

	/** nullable persistent field */
	@Column(name = "RELATED_DL_OID")
	private String relatedDlOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "USER_CREATED")
	private String userCreated;

	/** full constructor */
	public DistressList(String fromMbrIdOid, String fromCsdAccIdOid, String fromSubAccIdOid, String plListOid, String gkListOid, String invRegNoOid,
	        BigDecimal referenceNo, String relatedDlOid, String recordStatus, String userCreated) {
		this.fromMbrIdOid = fromMbrIdOid;
		this.fromCsdAccIdOid = fromCsdAccIdOid;
		this.fromSubAccIdOid = fromSubAccIdOid;
		this.plListOid = plListOid;
		this.gkListOid = gkListOid;
		this.invRegNoOid = invRegNoOid;
		this.referenceNo = referenceNo;
		this.relatedDlOid = relatedDlOid;
		this.recordStatus = recordStatus;
		this.userCreated = userCreated;
	}

	/** default constructor */
	public DistressList() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getFromMbrIdOid() {
		return this.fromMbrIdOid;
	}

	public void setFromMbrIdOid(String fromMbrIdOid) {
		this.fromMbrIdOid = fromMbrIdOid;
	}

	public String getFromCsdAccIdOid() {
		return this.fromCsdAccIdOid;
	}

	public void setFromCsdAccIdOid(String fromCsdAccIdOid) {
		this.fromCsdAccIdOid = fromCsdAccIdOid;
	}

	public String getFromSubAccIdOid() {
		return this.fromSubAccIdOid;
	}

	public void setFromSubAccIdOid(String fromSubAccIdOid) {
		this.fromSubAccIdOid = fromSubAccIdOid;
	}

	public String getPlListOid() {
		return this.plListOid;
	}

	public void setPlListOid(String plListOid) {
		this.plListOid = plListOid;
	}

	public String getGkListOid() {
		return this.gkListOid;
	}

	public void setGkListOid(String gkListOid) {
		this.gkListOid = gkListOid;
	}

	public String getInvRegNoOid() {
		return this.invRegNoOid;
	}

	public void setInvRegNoOid(String invRegNoOid) {
		this.invRegNoOid = invRegNoOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getUserCreated() {
		return this.userCreated;
	}

	public void setUserCreated(String userCreated) {
		this.userCreated = userCreated;
	}

	public BigDecimal getReferenceNo() {
		return referenceNo;
	}

	public void setReferenceNo(BigDecimal referenceNo) {
		this.referenceNo = referenceNo;
	}

	public String getRelatedDlOid() {
		return relatedDlOid;
	}

	public void setRelatedDlOid(String relatedDlOid) {
		this.relatedDlOid = relatedDlOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DistressList))
			return false;
		DistressList castOther = (DistressList) other;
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
