package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "INV_MERGE_REGISTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class InvMergeRegistry implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */

	/** nullable persistent field */

	/** nullable persistent field */
	@NotNull(message = "[INV_MERGE_REGISTRIES] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "MBR_USERCODE_OID")
	private String mbrUserOid;

	@Column(name = "NO_DISTRESS_CONTROL")
	private String noDistressControl;

	@Column(name = "NO_EXCHANGE_BAN_CONTROL")
	private String noExchangeBanControl;

	@Column(name = "NO_IDENTITY_TYPE_CONTROL")
	private String noIdentityTypeControl;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "OLD_REG_NO_OID")
	private Investor oldInvestor;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "NEW_REG_NO_OID")
	private Investor newInvestor;

	/** full constructor */
	public InvMergeRegistry(String recordStatus,    String opStat, String mbrUserOid,
	        tr.com.mkk.ksp.account.orm.Investor oldInvestor, tr.com.mkk.ksp.account.orm.Investor newInvestor,
	        String noDistressControl, String noExchangeBanControl) {
		this.recordStatus = recordStatus;

		this.opStat = opStat;
		this.mbrUserOid = mbrUserOid;
		this.oldInvestor = oldInvestor;
		this.newInvestor = newInvestor;
		this.noDistressControl = noDistressControl;
		this.noExchangeBanControl = noExchangeBanControl;
	}

	/** default constructor */
	public InvMergeRegistry() {
	}

	/** minimal constructor */
	public InvMergeRegistry(tr.com.mkk.ksp.account.orm.Investor oldInvestor,
	        tr.com.mkk.ksp.account.orm.Investor newInvestor) {
		this.oldInvestor = oldInvestor;
		this.newInvestor = newInvestor;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getMbrUserOid() {
		return this.mbrUserOid;
	}

	public void setMbrUserOid(String mbrUserOid) {
		this.mbrUserOid = mbrUserOid;
	}

	public tr.com.mkk.ksp.account.orm.Investor getOldInvestor() {
		return this.oldInvestor;
	}

	public void setOldInvestor(tr.com.mkk.ksp.account.orm.Investor oldInvestor) {
		this.oldInvestor = oldInvestor;
	}

	public tr.com.mkk.ksp.account.orm.Investor getNewInvestor() {
		return this.newInvestor;
	}

	public void setNewInvestor(tr.com.mkk.ksp.account.orm.Investor newInvestor) {
		this.newInvestor = newInvestor;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof InvMergeRegistry))
			return false;
		InvMergeRegistry castOther = (InvMergeRegistry) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getNoDistressControl() {
		return noDistressControl;
	}

	public void setNoDistressControl(String noDistressControl) {
		this.noDistressControl = noDistressControl;
	}

	public String getNoExchangeBanControl() {
		return noExchangeBanControl;
	}

	public void setNoExchangeBanControl(String noExchangeBanControl) {
		this.noExchangeBanControl = noExchangeBanControl;
	}

	public String getNoIdentityTypeControl() {
		return noIdentityTypeControl;
	}

	public void setNoIdentityTypeControl(String noIdentityTypeControl) {
		this.noIdentityTypeControl = noIdentityTypeControl;
	}
}