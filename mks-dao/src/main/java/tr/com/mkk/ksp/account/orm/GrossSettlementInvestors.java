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
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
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
@Table(name = "GROSS_SETTLEMENT_INVESTORS")
@Where(clause = "RECORD_STATUS='A'")
public class GrossSettlementInvestors implements Serializable {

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
	@Column(name = "START_DATE")
	private Date startDate;

	/** nullable persistent field */
	@Column(name = "END_DATE")
	private Date endDate;

	/** persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REGISTRY_NO_OID")
	private Investor investor;

	/** default constructor */
	public GrossSettlementInvestors() {
	}

	/** minimal constructor */
	public GrossSettlementInvestors(String bankAccNo, tr.com.mkk.ksp.member.orm.Member member,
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

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof GrossSettlementInvestors))
			return false;
		GrossSettlementInvestors castOther = (GrossSettlementInvestors) other;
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
