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

import tr.com.mkk.ksp.account.orm.Investor;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "SUB_SECTOR_LOGS")
@Where(clause = "RECORD_STATUS='A'")
public class SubSectorLog implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[SUB_SECTOR_LOGS] tablosundaki [SUB_SECTOR_CODE] kolonu zorunlu bir alandır.")
	@Column(name = "SUB_SECTOR_CODE")
	private short subSectorCode;

	/** persistent field */
	@NotNull(message = "[SUB_SECTOR_LOGS] tablosundaki [SUB_SECTOR_DESC] kolonu zorunlu bir alandır.")
	@Column(name = "SUB_SECTOR_DESC")
	private String subSectorDesc;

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
	public SubSectorLog(short subSectorCode, String subSectorDesc, String recordStatus, String msgIdOid, String opStat, String recStat,
	           tr.com.mkk.ksp.member.orm.Sector sector, Set members,
	        Set investors) {
		this.subSectorCode = subSectorCode;
		this.subSectorDesc = subSectorDesc;
		this.recordStatus = recordStatus;

		this.sector = sector;
		this.members = members;
		this.investors = investors;
		this.msgIdOid = msgIdOid;
		this.opStat = opStat;
		this.recStat = recStat;
	}

	/** default constructor */
	public SubSectorLog() {
	}

	/** minimal constructor */
	public SubSectorLog(short subSectorCode, String subSectorDesc, tr.com.mkk.ksp.member.orm.Sector sector, Set members,
	        Set investors) {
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

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public tr.com.mkk.ksp.member.orm.Sector getSector() {
		return this.sector;
	}

	public void setSector(tr.com.mkk.ksp.member.orm.Sector sector) {
		this.sector = sector;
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
		if (!(other instanceof SubSectorLog))
			return false;
		SubSectorLog castOther = (SubSectorLog) other;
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
