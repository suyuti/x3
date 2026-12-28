package tr.com.mkk.ksp.account.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

/**
 * @author otortop
 *
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "DELETED_ACCS_INVS")
@Where(clause = "RECORD_STATUS='A'")
public class DeletedAccountsInvestors implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "DELETED_ACCOUNTS_OID")
	private DeletedAccounts deletedAccounts;

	@Column(name = "PARTNERSHIP_RATIO")
	private BigDecimal partnerPct;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "REGISTRY_NO_OID")
	private Investor investor;

	@Column(name = "MATCH_DATE")
	private Date matchDate;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getPartnerPct() {
		return partnerPct;
	}

	public void setPartnerPct(BigDecimal partnerPct) {
		this.partnerPct = partnerPct;
	}

	public Investor getInvestor() {
		return investor;
	}

	public void setInvestor(Investor investor) {
		this.investor = investor;
	}

	public DeletedAccountsInvestors() {

	}

	public Date getMatchDate() {
		return matchDate;
	}

	public void setMatchDate(Date matchDate) {
		this.matchDate = matchDate;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public DeletedAccounts getDeletedAccounts() {
		return deletedAccounts;
	}

	public void setDeletedAccounts(DeletedAccounts deletedAccounts) {
		this.deletedAccounts = deletedAccounts;
	}

}
