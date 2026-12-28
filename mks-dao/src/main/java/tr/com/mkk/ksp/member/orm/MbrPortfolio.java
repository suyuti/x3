/*
 * Created on 18.Mar.2005
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.member.orm;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.Session;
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
 * @author abaser Creation Date: 18.Mar.2005 / 16:58:17
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "MBR_PORTFOLIOS")
@Where(clause = "RECORD_STATUS='A'")
public class MbrPortfolio {

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@Column(name = "MSG_ID_OID")
	@NotNull(message = "[MBR_PORTFOLIOS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	private String msgIdOid;

	/** persistent field */
	@Column(name = "MSG_SEQ_NO")
	@NotNull(message = "[MBR_PORTFOLIOS] tablosundaki [MSG_SEQ_NO] kolonu zorunlu bir alandır.")
	private BigDecimal msgSeqNo;

	/** persistent field */
	@Column(name = "PORTFOLIO_CODE")
	@NotNull(message = "[MBR_PORTFOLIOS] tablosundaki [PORTFOLIO_CODE] kolonu zorunlu bir alandır.")
	private String portfolioCode;

	/** persistent field */
	@Column(name = "PORTFOLIO_DESC")
	@NotNull(message = "[MBR_PORTFOLIOS] tablosundaki [PORTFOLIO_DESC] kolonu zorunlu bir alandır.")
	private String portfolioDesc;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** persistent field */
	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MBR_ID_OID")
	private Member member;

	public MbrPortfolio() {
		super();
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getPortfolioCode() {
		return portfolioCode;
	}

	public void setPortfolioCode(String portfolioCode) {
		this.portfolioCode = portfolioCode;
	}

	public String getPortfolioDesc() {
		return portfolioDesc;
	}

	public void setPortfolioDesc(String portfolioDesc) {
		this.portfolioDesc = portfolioDesc;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public Member getMember() {
		return member;
	}

	public void setMember(Member member) {
		this.member = member;
	}

	public void setMemberMbrId(String mbrId) throws DaoException {
		Session session = HibernateUtil.getSession();
		Query<?> query = session.createQuery("select m from Member m where m.mbrId = :mbrId");
		query.setParameter("mbrId", mbrId);
		this.member = query.iterate().hasNext() ? (Member) query.iterate().next() : null;
	}

	public String getMemberMbrId() {
		return this.member.getMbrId();
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public BigDecimal getMsgSeqNo() {
		return msgSeqNo;
	}

	public void setMsgSeqNo(BigDecimal msgSeqNo) {
		this.msgSeqNo = msgSeqNo;
	}
}
