package tr.com.mkk.ksp.member.orm;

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

import tr.com.mkk.ksp.account.orm.Investor;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "SECTOR_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class SectorLog implements Serializable {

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
	@NotNull(message = "[SECTOR_LOGS] tablosundaki [SECTOR_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "SECTOR_CODE")
	private String sectorCode;

	/** persistent field */
	@NotNull(message = "[SECTOR_LOGS] tablosundaki [SECTOR_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "SECTOR_DESC")
	private String sectorDesc;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "REC_STAT")
	private String recStat;

	/** nullable persistent field */
	@Column(name = "MAIN_GROUP")
	private String mainGroup;

	/** persistent field */
	@OneToMany(mappedBy = "sector", fetch = FetchType.LAZY)
	@Fetch(FetchMode.JOIN)
	private Set<Member> members;

	/** persistent field */
	@OneToMany(mappedBy = "sector", fetch = FetchType.LAZY)
	@Fetch(FetchMode.JOIN)
	private Set<Investor> investors;

	/** persistent field */
	@OneToMany(mappedBy = "sector", fetch = FetchType.LAZY)
	@Fetch(FetchMode.JOIN)
	private Set<SubSector> subSectors;

	/** full constructor */
	public SectorLog(String sectorCode, String sectorDesc, String recordStatus, String msgIdOid, String opStat, String sqlStat, Set members,
	        Set investors, Set subSectors) {
		this.sectorCode = sectorCode;
		this.sectorDesc = sectorDesc;
		this.recordStatus = recordStatus;
		this.msgIdOid = msgIdOid;
		this.opStat = opStat;
		this.recStat = sqlStat;
		this.members = members;
		this.investors = investors;
		this.subSectors = subSectors;
	}

	/** default constructor */
	public SectorLog() {
	}

	public String getMainGroup() {
		return mainGroup;
	}

	public void setMainGroup(String mainGroup) {
		this.mainGroup = mainGroup;
	}

	/** minimal constructor */
	public SectorLog(String sectorCode, String sectorDesc, Set members, Set investors, Set subSectors) {
		this.sectorCode = sectorCode;
		this.sectorDesc = sectorDesc;
		this.members = members;
		this.investors = investors;
		this.subSectors = subSectors;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getSectorCode() {
		return this.sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public String getSectorDesc() {
		return this.sectorDesc;
	}

	public void setSectorDesc(String sectorDesc) {
		this.sectorDesc = sectorDesc;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getRecStat() {
		return recStat;
	}

	public void setRecStat(String sqlStat) {
		this.recStat = sqlStat;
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

	public Set getSubSectors() {
		return this.subSectors;
	}

	public void setSubSectors(Set subSectors) {
		this.subSectors = subSectors;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof SectorLog))
			return false;
		SectorLog castOther = (SectorLog) other;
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
