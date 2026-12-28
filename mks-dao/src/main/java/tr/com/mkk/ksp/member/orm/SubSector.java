package tr.com.mkk.ksp.member.orm;

import java.io.Serializable;
import java.util.Date;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Investor;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "SUB_SECTORS")
@Where(clause = "RECORD_STATUS='A'")
public class SubSector implements Serializable {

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
	@NotNull(message = "[SUB_SECTORS] tablosundaki [SUB_SECTOR_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "SUB_SECTOR_CODE")
	private short subSectorCode;

	/** persistent field */
	@NotNull(message = "[SUB_SECTORS] tablosundaki [SUB_SECTOR_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "SUB_SECTOR_DESC")
	private String subSectorDesc;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */

	/** nullable persistent field */

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "SECTOR_CODE_OID")
	private Sector sector;

	/** persistent field */
	@OneToMany(mappedBy = "subSector", fetch = FetchType.LAZY)
	private Set<Member> members;

	/** persistent field */
	@OneToMany(mappedBy = "subSector", fetch = FetchType.LAZY)
	private Set<Investor> investors;

	/** full constructor */
	public SubSector(short subSectorCode, String subSectorDesc, String recordStatus,   
	        tr.com.mkk.ksp.member.orm.Sector sector, Set members, Set investors) {
		this.subSectorCode = subSectorCode;
		this.subSectorDesc = subSectorDesc;
		this.recordStatus = recordStatus;

		this.sector = sector;
		this.members = members;
		this.investors = investors;
	}

	/** default constructor */
	public SubSector() {
	}

	/** minimal constructor */
	public SubSector(short subSectorCode, String subSectorDesc, tr.com.mkk.ksp.member.orm.Sector sector, Set members, Set investors) {
		this.subSectorCode = subSectorCode;
		this.subSectorDesc = subSectorDesc;
		this.sector = sector;
		this.members = members;
		this.investors = investors;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public short getSubSectorCode() {
		return this.subSectorCode;
	}

	public void setSubSectorCode(short subSectorCode) {
		this.subSectorCode = subSectorCode;
	}

	public String getSubSectorDesc() {
		return this.subSectorDesc;
	}

	public void setSubSectorDesc(String subSectorDesc) {
		this.subSectorDesc = subSectorDesc;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.member.orm.Sector getSector() {
		return this.sector;
	}

	public void setSector(tr.com.mkk.ksp.member.orm.Sector sector) {
		this.sector = sector;
	}

	public String getSectorObjid() {
		return this.sector.getObjid();
	}

	public void setSectorObjid(String sectorObjid) throws DaoException {
		Sector sector = (Sector) (HibernateUtil.getSession().get(Sector.class, sectorObjid));
		setSector(sector);
	}

	public Set getMembers() {
		return this.members;
	}

	public void setMembers(Set members) {
		this.members = members;
	}

	public Set getInvestors() {
		return this.investors;
	}

	public void setInvestors(Set investors) {
		this.investors = investors;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof SubSector))
			return false;
		SubSector castOther = (SubSector) other;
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
