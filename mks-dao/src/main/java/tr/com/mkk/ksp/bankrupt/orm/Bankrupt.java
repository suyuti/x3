package tr.com.mkk.ksp.bankrupt.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "BANKRUPTS")
@Where(clause = "RECORD_STATUS='A'")
public class Bankrupt implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "NOTIF_DATE")
	@Convert(converter = DateStringConverter.class)
	private String norDate;

	@Column(name = "INV_REG_NO_OID")
	private String invOid;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "BANKRUPT_COMMENT")
	private String bankruptExp;

	@Column(name = "OP_CODE")
	private String operationCode;

	@Column(name = "COURT_NAME")
	private String courtName;

	@Column(name = "SENTENCE_NO")
	private String sentenceNo;

	@Column(name = "BANKRUPT_BUREAU")
	private String bankruptBureau;

	@Column(name = "BANKRUPT_FILE_NAME")
	private String bankruptFileName;

	@Column(name = "BANKRUPT_CANCEL_NOTIF_DATE")
	@Convert(converter = DateStringConverter.class)
	private String bankruptCancelNotDate;

	@Column(name = "BANKRUPT_CANCEL_COMMENT")
	private String bankruptCancelExp;

	@Column(name = "BANKRUPT_REF_NO")
	private BigDecimal bankruptRefNo;

	@Column(name = "BANKRUPT_REMOVE_REFNO")
	private BigDecimal bankruptRemoveRefNo;

	@Column(name = "BANKRUPT_CLOSURE_REF_NO")
	private BigDecimal bankruptCloseRefNo;

	@Column(name = "QUALIFIED_INSTITUTION")
	private String qualifiedInstitution;

	@Column(name = "QUALIFIED_INSTITUTION_NO")
	private String qualifiedInstitutionNo;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@Column(name = "EKLEYEN_KULLANICI")
	private String userCreated;

	@Column(name = "CANCEL_CLOSURE_SENTENCE_NO")
	private String cancelClosureSentenceNo;

	@Column(name = "CANCEL_CLOSURE_COMMENT")
	private String cancelClosureComment;
	
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** full constructor */
	public Bankrupt(String norDate, String invOid, String opStat, String bankruptExp,
	        String operationCode, String courtName, String sentenceNo, String bankruptBureau,
	        String bankruptFileName, String bankruptCancelNotDate, String bankruptCancelExp,
	        BigDecimal bankruptRefNo, BigDecimal bankruptRemoveRefNo, BigDecimal bankruptCloseRefNo,
	        String qualifiedInstitution, String cancelClosureSentenceNo, String cancelClosureComment, String recordStatus, String userCreated) {
		this.norDate = norDate;
		this.invOid = invOid;
		this.opStat = opStat;
		this.bankruptExp = bankruptExp;
		this.operationCode = operationCode;
		this.courtName = courtName;
		this.sentenceNo = sentenceNo;
		this.bankruptBureau = bankruptBureau;
		this.bankruptFileName = bankruptFileName;
		this.bankruptCancelNotDate = bankruptCancelNotDate;
		this.bankruptCancelExp = bankruptCancelExp;
		this.bankruptRefNo = bankruptRefNo;
		this.bankruptRemoveRefNo = bankruptRemoveRefNo;
		this.bankruptCloseRefNo = bankruptCloseRefNo;
		this.qualifiedInstitution = qualifiedInstitution;
		this.cancelClosureSentenceNo = cancelClosureSentenceNo;
		this.cancelClosureComment = cancelClosureComment;
		this.recordStatus = recordStatus;
		this.userCreated = userCreated;
	}

	/**
	 * @return Returns the cancelClosureComment.
	 */
	public String getCancelClosureComment() {
		return cancelClosureComment;
	}

	/**
	 * @param cancelClosureComment The cancelClosureComment to set.
	 */
	public void setCancelClosureComment(String cancelClosureComment) {
		this.cancelClosureComment = cancelClosureComment;
	}

	/**
	 * @return Returns the cancelClosureSentenceNo.
	 */
	public String getCancelClosureSentenceNo() {
		return cancelClosureSentenceNo;
	}

	/**
	 * @param cancelClosureSentenceNo The cancelClosureSentenceNo to set.
	 */
	public void setCancelClosureSentenceNo(String cancelClosureSentenceNo) {
		this.cancelClosureSentenceNo = cancelClosureSentenceNo;
	}

	/**
	 * @return Returns the bankruptCloseRefNo.
	 */
	public BigDecimal getBankruptCloseRefNo() {
		return bankruptCloseRefNo;
	}

	/**
	 * @param bankruptCloseRefNo The bankruptCloseRefNo to set.
	 */
	public void setBankruptCloseRefNo(BigDecimal bankruptCloseRefNo) {
		this.bankruptCloseRefNo = bankruptCloseRefNo;
	}

	/**
	 * @return Returns the qualifiedInstitution.
	 */
	public String getQualifiedInstitution() {
		return qualifiedInstitution;
	}

	/**
	 * @param qualifiedInstitution The qualifiedInstitution to set.
	 */
	public void setQualifiedInstitution(String qualifiedInstitution) {
		this.qualifiedInstitution = qualifiedInstitution;
	}

	/**
	 * @return the qualifiedInstitutionNo
	 */
	public String getQualifiedInstitutionNo() {
		return qualifiedInstitutionNo;
	}

	/**
	 * @param qualifiedInstitutionNo the qualifiedInstitutionNo to set
	 */
	public void setQualifiedInstitutionNo(String qualifiedInstitutionNo) {
		this.qualifiedInstitutionNo = qualifiedInstitutionNo;
	}

	/** default constructor */
	public Bankrupt() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getNorDate() {
		return this.norDate;
	}

	public void setNorDate(String norDate) {
		this.norDate = norDate;
	}

	public String getInvOid() {
		return this.invOid;
	}

	public void setInvOid(String invOid) {
		this.invOid = invOid;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getBankruptExp() {
		return this.bankruptExp;
	}

	public void setBankruptExp(String bankruptExp) {
		this.bankruptExp = bankruptExp;
	}

	public String getOperationCode() {
		return this.operationCode;
	}

	public void setOperationCode(String operationCode) {
		this.operationCode = operationCode;
	}

	public String getCourtName() {
		return this.courtName;
	}

	public void setCourtName(String courtName) {
		this.courtName = courtName;
	}

	public String getSentenceNo() {
		return this.sentenceNo;
	}

	public void setSentenceNo(String sentenceNo) {
		this.sentenceNo = sentenceNo;
	}

	public String getBankruptBureau() {
		return this.bankruptBureau;
	}

	public void setBankruptBureau(String bankruptBureau) {
		this.bankruptBureau = bankruptBureau;
	}

	public String getBankruptFileName() {
		return this.bankruptFileName;
	}

	public void setBankruptFileName(String bankruptFileName) {
		this.bankruptFileName = bankruptFileName;
	}

	public String getBankruptCancelNotDate() {
		return this.bankruptCancelNotDate;
	}

	public void setBankruptCancelNotDate(String bankruptCancelNotDate) {
		this.bankruptCancelNotDate = bankruptCancelNotDate;
	}

	public String getBankruptCancelExp() {
		return this.bankruptCancelExp;
	}

	public void setBankruptCancelExp(String bankruptCancelExp) {
		this.bankruptCancelExp = bankruptCancelExp;
	}

	public BigDecimal getBankruptRefNo() {
		return this.bankruptRefNo;
	}

	public void setBankruptRefNo(BigDecimal bankruptRefNo) {
		this.bankruptRefNo = bankruptRefNo;
	}

	public BigDecimal getBankruptRemoveRefNo() {
		return this.bankruptRemoveRefNo;
	}

	public void setBankruptRemoveRefNo(BigDecimal bankruptRemoveRefNo) {
		this.bankruptRemoveRefNo = bankruptRemoveRefNo;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getUserCreated() {
		return this.userCreated;
	}

	public void setUserCreated(String userCreated) {
		this.userCreated = userCreated;
	}

	/**
	 * @return the mbrIdOid
	 */
	public String getMbrIdOid() {
		return mbrIdOid;
	}

	/**
	 * @param mbrIdOid the mbrIdOid to set
	 */
	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof Bankrupt))
			return false;
		Bankrupt castOther = (Bankrupt) other;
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
