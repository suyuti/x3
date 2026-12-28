package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "LMT_ISSUE_LIMITS_ISIN_RELS")
@Where(clause = "RECORD_STATUS='A'")
public class LmtIssueLimitsIsinRel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[LMT_ISSUE_LIMITS_ISIN_RELS] tablosundaki [LMT_ISSUE_LIMIT_OID] kolonu zorunlu bir alandır.")
	@Column(name = "LMT_ISSUE_LIMIT_OID")
	private String lmtIssueLimitOid;

	@NotNull(message = "[LMT_ISSUE_LIMITS_ISIN_RELS] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	/** Default constructor */
	public LmtIssueLimitsIsinRel() {

	}

	public LmtIssueLimitsIsinRel(String objid, String lmtIssueLimitOid, String isinMicOid) {
		super();
		this.objid = objid;
		this.lmtIssueLimitOid = lmtIssueLimitOid;
		this.isinMicOid = isinMicOid;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getLmtIssueLimitOid() {
		return lmtIssueLimitOid;
	}

	public void setLmtIssueLimitOid(String lmtIssueLimitOid) {
		this.lmtIssueLimitOid = lmtIssueLimitOid;
	}

	public String getIsinMicOid() {
		return isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}
}
