package tr.com.mkk.ksp.member.orm;

import java.io.Serializable;
import java.util.Date;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "UPDATED_MBR_CODES")
@Where(clause = "RECORD_STATUS='A'")
public class UpdatedMbrCode implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1497034120039522556L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@Column(name = "OLD_MBR_ID")
	private String oldMbrId;

	/** persistent field */
	@Column(name = "NEW_MBR_ID")
	private String newMbrId;

	/** persistent field */
	@Column(name = "OLD_TITLE")
	private String oldMbrTitle;

	/** persistent field */
	@Column(name = "NEW_TITLE")
	private String newMbrTitle;

	/** nullable persistent field */
	@Column(name = "TRADE_REG_DATE")
	private Date tradeRegDate;

	/** nullable persistent field */
	@Column(name = "UPDATED_DATE")
	private Date updatedDate;

	/** full constructor */
	public UpdatedMbrCode(String oldMbrId, String newMbrId, String oldMbrTitle, String newMbrTitle, Date tradeRegDate, Date updatedDate) {
		this.oldMbrId = oldMbrId;
		this.newMbrId = newMbrId;
		this.oldMbrTitle = oldMbrTitle;
		this.newMbrTitle = newMbrTitle;
		this.tradeRegDate = tradeRegDate;
		this.updatedDate = updatedDate;
	}

	/** default constructor */
	public UpdatedMbrCode() {
	}

	/** minimal constructor */
	public UpdatedMbrCode(String oldMbrId, String newMbrId, String oldMbrTitle, String newMbrTitle) {
		this.oldMbrId = oldMbrId;
		this.newMbrId = newMbrId;
		this.oldMbrTitle = oldMbrTitle;
		this.newMbrTitle = newMbrTitle;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getOldMbrId() {
		return this.oldMbrId;
	}

	public void setOldMbrId(String oldMbrId) {
		this.oldMbrId = oldMbrId;
	}

	public String getNewMbrId() {
		return this.newMbrId;
	}

	public void setNewMbrId(String newMbrId) {
		this.newMbrId = newMbrId;
	}

	public String getOldMbrTitle() {
		return this.oldMbrTitle;
	}

	public void setOldMbrTitle(String oldMbrTitle) {
		this.oldMbrTitle = oldMbrTitle;
	}

	public String getNewMbrTitle() {
		return this.newMbrTitle;
	}

	public void setNewMbrTitle(String newMbrTitle) {
		this.newMbrTitle = newMbrTitle;
	}

	public Date getTradeRegDate() {
		return this.tradeRegDate;
	}

	public void setTradeRegDate(Date tradeRegDate) {
		this.tradeRegDate = tradeRegDate;
	}

	public Date getUpdatedDate() {
		return this.updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof UpdatedMbrCode))
			return false;
		UpdatedMbrCode castOther = (UpdatedMbrCode) other;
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
