package tr.com.mkk.ksp.member.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MBR_NOTE_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class MbrNoteEntry implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "NOTE_DATE")
	@Convert(converter = DateStringConverter.class)
	private String noteDate;

	/** nullable persistent field */
	@Column(name = "NOTE_TEXT")
	private String noteText;

	/** nullable persistent field */
	@Column(name = "OP_TYPE")
	private String opType;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_ENTRY_OID")
	private MemberEntry memberEntry;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "UPDATING_MBR_NOTE_OID")
	private MbrNote updatingMbrNote;

	/** full constructor */
	public MbrNoteEntry(String noteDate, String noteText, String opType, String recordStatus,
	        tr.com.mkk.ksp.member.orm.MemberEntry memberEntry, tr.com.mkk.ksp.member.orm.MbrNote updatingMbrNote) {
		this.noteDate = noteDate;
		this.noteText = noteText;
		this.opType = opType;
		this.recordStatus = recordStatus;
		this.memberEntry = memberEntry;
		this.updatingMbrNote = updatingMbrNote;
	}

	/** default constructor */
	public MbrNoteEntry() {
	}

	/** minimal constructor */
	public MbrNoteEntry(tr.com.mkk.ksp.member.orm.MemberEntry memberEntry) {
		this.memberEntry = memberEntry;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getNoteDate() {
		return this.noteDate;
	}

	public void setNoteDate(String noteDate) {
		this.noteDate = noteDate;
	}

	public String getNoteText() {
		return this.noteText;
	}

	public void setNoteText(String noteText) {
		this.noteText = noteText;
	}

	public String getOpType() {
		return this.opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.member.orm.MemberEntry getMemberEntry() {
		return this.memberEntry;
	}

	public void setMemberEntry(tr.com.mkk.ksp.member.orm.MemberEntry memberEntry) {
		this.memberEntry = memberEntry;
	}

	public tr.com.mkk.ksp.member.orm.MbrNote getUpdatingMbrNote() {
		return this.updatingMbrNote;
	}

	public void setUpdatingMbrNote(tr.com.mkk.ksp.member.orm.MbrNote updatingMbrNote) {
		this.updatingMbrNote = updatingMbrNote;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MbrNoteEntry))
			return false;
		MbrNoteEntry castOther = (MbrNoteEntry) other;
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
