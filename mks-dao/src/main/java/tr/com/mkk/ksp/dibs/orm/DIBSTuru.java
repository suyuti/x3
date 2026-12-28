package tr.com.mkk.ksp.dibs.orm;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "DIBS_TYPES")
@Where(clause = "RECORD_STATUS='A'")
public class DIBSTuru implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[DIBS_TYPES] tablosundaki [DIBS_TYPE_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "DIBS_TYPE_CODE")
	private String dibsTuruCode;

	@NotNull(message = "[DIBS_TYPES] tablosundaki [DIBS_TYPE_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "DIBS_TYPE_DESC")
	private String dibsTuruDesc;

	@NotNull(message = "[DIBS_TYPES] tablosundaki [DOVIZE_ENDEKSLI] kolonu zorunlu bir alandır.")
	@Column(name = "DOVIZE_ENDEKSLI")
	private String dovizeEndeksli;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public DIBSTuru(String dibsTuruCode, String dibsTuruDesc, String dovizeEndeksli, String recordStatus) {
		this.dibsTuruCode = dibsTuruCode;
		this.dibsTuruDesc = dibsTuruDesc;
		this.dovizeEndeksli = dovizeEndeksli;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public DIBSTuru() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	/**
	 * @return Returns the dibsTuruCode.
	 */
	public String getDibsTuruCode() {
		return dibsTuruCode;
	}

	/**
	 * @param dibsTuruCode The dibsTuruCode to set.
	 */
	public void setDibsTuruCode(String dibsTuruCode) {
		this.dibsTuruCode = dibsTuruCode;
	}

	/**
	 * @return Returns the dibsTuruDesc.
	 */
	public String getDibsTuruDesc() {
		return dibsTuruDesc;
	}

	/**
	 * @param dibsTuruDesc The dibsTuruDesc to set.
	 */
	public void setDibsTuruDesc(String dibsTuruDesc) {
		this.dibsTuruDesc = dibsTuruDesc;
	}

	/**
	 * @return Returns the dovizeEndeksli.
	 */
	public String getDovizeEndeksli() {
		return dovizeEndeksli;
	}

	/**
	 * @param dovizeEndeksli The dovizeEndeksli to set.
	 */
	public void setDovizeEndeksli(String dovizeEndeksli) {
		this.dovizeEndeksli = dovizeEndeksli;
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

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DIBSTuru))
			return false;
		DIBSTuru castOther = (DIBSTuru) other;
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
