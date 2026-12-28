package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.util.Date;
import java.util.Iterator;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "NEW_ACCOUNT_NOTIF")
@Where(clause = "RECORD_STATUS='A'")
public class NewAccountNotif implements Serializable {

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

	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "REGISTRY_INSERT_DATE")
	private Date registryInsertDate;

	/** nullable persistent field */
	@Column(name = "REGISTRY_DELETE_DATE")
	private Date registryDeleteDate;

	/** persistent field */
	@ManyToOne
	@JoinColumn(name = "REGISTRY_NO_OID")
	private Investor investor;

	/** full constructor */
	/*
	 * public NewAccountNotif(String bankAccNo, String recordStatus,    tr.com.mkk.ksp.member.orm.Member member,
	 * tr.com.mkk.ksp.account.orm.Bank eftCodeOid, tr.com.mkk.ksp.account.orm.BankBranch branchCodeOid) { this.bankAccNo = bankAccNo; this.recordStatus = recordStatus; this.investor =investor;
	 * this.eftCodeOid = eftCodeOid; this.branchCodeOid = branchCodeOid; }
	 */
	/** default constructor */
	public NewAccountNotif() {
	}

	/** minimal constructor */
	public NewAccountNotif(String bankAccNo, tr.com.mkk.ksp.member.orm.Member member,
	        tr.com.mkk.ksp.member.orm.Bank eftCodeOid, tr.com.mkk.ksp.member.orm.BankBranch branchCodeOid) {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public tr.com.mkk.ksp.account.orm.Investor getInvestor() {
		return investor;
	}

	public void setInvestor(
	        tr.com.mkk.ksp.account.orm.Investor investor) {
		this.investor = investor;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public Date getRegistryInsertDate() {
		return registryInsertDate;
	}

	public void setRegistryInsertDate(Date registryInsertDate) {
		this.registryInsertDate = registryInsertDate;
	}

	public Date getRegistryDeleteDate() {
		return registryDeleteDate;
	}

	public void setRegistryDeleteDate(Date registryDeleteDate) {
		this.registryDeleteDate = registryDeleteDate;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof NewAccountNotif))
			return false;
		NewAccountNotif castOther = (NewAccountNotif) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getRegNo() {
		if (investor != null)
			return String.valueOf(investor.getRegistryNo());
		else
			return "";
	}

	public void setInvestorregistryNo(String regNo) throws Exception {
		if (StringUtils.isBlank(regNo))
			return;

		setInvestor(getInvestorByRegNo(regNo));
	}

	@SuppressWarnings("unchecked")
	public Investor getInvestorByRegNo(String regNo) throws DaoException {
		Iterator<Investor> iterator = null;
		try {
			Query<Investor> query = HibernateUtil.getSession().createQuery("select investor from Investor as investor where investor.registryNo = :registryNo");
			query.setParameter("registryNo", Integer.parseInt(regNo));
			iterator = query.iterate();
			if (iterator.hasNext())
				return iterator.next();

			return null;
		}
		
		finally {
			HibernateUtil.closeIterator(iterator);
		}
	}
}
