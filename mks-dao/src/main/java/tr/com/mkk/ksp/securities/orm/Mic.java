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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "MICS")
@Where(clause = "RECORD_STATUS='A'")
public class Mic implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[MICS] tablosundaki [CITY] kolonu zorunlu bir alandır.")
	@Column(name = "CITY")
	private String city;

	@NotNull(message = "[MICS] tablosundaki [COUNTRY] kolonu zorunlu bir alandır.")
	@Column(name = "COUNTRY")
	private String country;

	@NotNull(message = "[MICS] tablosundaki [INSTITUTION] kolonu zorunlu bir alandır.")
	@Column(name = "INSTITUTION")
	private String institution;

	@NotNull(message = "[MICS] tablosundaki [MIC] kolonu zorunlu bir alandır.")
	@Column(name = "MIC")
	private String mic;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@OneToMany(mappedBy = "mic", fetch = FetchType.LAZY)
	@Fetch(FetchMode.SELECT)
	private Set<IsinsMic> isinsMics;

	/** full constructor */
	public Mic(String city, String country, String institution, String mic, Set isinsMics) {
		this.city = city;
		this.country = country;
		this.institution = institution;
		this.mic = mic;
		this.isinsMics = isinsMics;
	}

	/** default constructor */
	public Mic() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getCity() {
		return this.city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getCountry() {
		return this.country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getInstitution() {
		return this.institution;
	}

	public void setInstitution(String institution) {
		this.institution = institution;
	}

	public String getMic() {
		return this.mic;
	}

	public void setMic(String mic) {
		this.mic = mic;
	}

	public Set getIsinsMics() {
		return this.isinsMics;
	}

	public void setIsinsMics(Set isinsMics) {
		this.isinsMics = isinsMics;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof Mic))
			return false;
		Mic castOther = (Mic) other;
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
}
