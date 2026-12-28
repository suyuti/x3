package tr.com.mkk.ksp.collateral.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "PL_ENTRIES")
@Where(clause = "RECORD_STATUS='A'")
public class PlEntry implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@NotNull(message = "[PL_ENTRIES] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@Column(name = "MSG_SEQ_NO")
	private long msgSeqNo;

	/** nullable persistent field */
	@NotNull(message = "[PL_ENTRIES] tablosundaki [VALOR_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "VALOR_DATE")
	@Convert(converter = DateStringConverter.class)
	private String valorDate;

	/** nullable persistent field */
	@Column(name = "PL_TYPE")
	private String plType;

	/** nullable persistent field */
	@Column(name = "PL_CONTRACTNO")
	private String plContractno;

	/** nullable persistent field */
	@Column(name = "PL_REASON")
	private String plReason;

	/** nullable persistent field */
	@Column(name = "RCV_SUBACC_NO_OID")
	private String rcvSubaccNoOid;

	/** nullable persistent field */
	@Column(name = "SDR_SUBACC_NO_OID")
	private String sdrSubaccNoOid;

	/** nullable persistent field */
	@Column(name = "AMOUNT")
	private BigDecimal amount;

	/** nullable persistent field */
	@NotNull(message = "[PL_ENTRIES] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	/** nullable persistent field */
	@Column(name = "INST_OID")
	private String instOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** nullable persistent field */
	@Column(name = "PL_COMMENT")
	private String plComment;

	/** persistent field */
	@NotNull(message = "[PL_ENTRIES] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String secAdditionalDefOid;

	/** persistent field */
	@NotNull(message = "[PL_ENTRIES] tablosundaki [RCV_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_MBR_ID_OID")
	private String memberByRcvMbrIdOid;

	/** persistent field */
	@NotNull(message = "[PL_ENTRIES] tablosundaki [SDR_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_MBR_ID_OID")
	private String memberBySdrMbrIdOid;

	/** persistent field */
	@NotNull(message = "[PL_ENTRIES] tablosundaki [SDR_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_ACC_ID_OID")
	private String accountBySdrAccIdOid;

	/** persistent field */
	@NotNull(message = "[PL_ENTRIES] tablosundaki [RCV_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_ACC_ID_OID")
	private String accountByRcvAccIdOid;

	/** persistent field */
	@Column(name = "ISIN_MIC_OID")
	private String isinsMicOid;

	/** persistent field */
	@Column(name = "PL_RCV_ACC_ID_OID")
	private String accountByPlRcvAccIdOid;

	/** persistent field */
	@Column(name = "DIST_LIST_OID")
	private String distListOid;

	/** persistent field */
	@Column(name = "ALT_ART_FLAG")
	private String altArtFlag;

	/** persistent field */
	@Column(name = "CREATION_DATE")
	private Date creationDate;

	/** full constructor */
	public PlEntry(String msgIdOid, long msgSeqNo, String valorDate, String plType, String plContractno, String plReason, String rcvSubaccNoOid,
	        String sdrSubaccNoOid, BigDecimal amount, String opStat, String instOid, String recordStatus, String plComment,
	        String secAdditionalDefOid, String memberByRcvMbrIdOid, String memberBySdrMbrIdOid, String accountBySdrAccIdOid,
	        String accountByRcvAccIdOid, String isinsMicOid, String accountByPlRcvAccIdOid, String distListOid, String altArtFlag) {
		this.msgIdOid = msgIdOid;
		this.msgSeqNo = msgSeqNo;
		this.valorDate = valorDate;
		this.plType = plType;
		this.plContractno = plContractno;
		this.plReason = plReason;
		this.rcvSubaccNoOid = rcvSubaccNoOid;
		this.sdrSubaccNoOid = sdrSubaccNoOid;
		this.amount = amount;
		this.opStat = opStat;
		this.instOid = instOid;
		this.recordStatus = recordStatus;
		this.plComment = plComment;
		this.secAdditionalDefOid = secAdditionalDefOid;
		this.memberByRcvMbrIdOid = memberByRcvMbrIdOid;
		this.memberBySdrMbrIdOid = memberBySdrMbrIdOid;
		this.accountBySdrAccIdOid = accountBySdrAccIdOid;
		this.accountByRcvAccIdOid = accountByRcvAccIdOid;
		this.isinsMicOid = isinsMicOid;
		this.accountByPlRcvAccIdOid = accountByPlRcvAccIdOid;
		this.distListOid = distListOid;
		this.altArtFlag = altArtFlag;
	}

	/** default constructor */
	public PlEntry() {
	}

	/** minimal constructor */
	public PlEntry(String secAdditionalDefOid, String memberByRcvMbrIdOid, String memberBySdrMbrIdOid, String accountBySdrAccIdOid,
	        String accountByRcvAccIdOid, String isinsMicOid, String accountByPlRcvAccIdOid) {
		this.secAdditionalDefOid = secAdditionalDefOid;
		this.memberByRcvMbrIdOid = memberByRcvMbrIdOid;
		this.memberBySdrMbrIdOid = memberBySdrMbrIdOid;
		this.accountBySdrAccIdOid = accountBySdrAccIdOid;
		this.accountByRcvAccIdOid = accountByRcvAccIdOid;
		this.accountByPlRcvAccIdOid = accountByPlRcvAccIdOid;
		this.isinsMicOid = isinsMicOid;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getDistListOid() {
		return this.distListOid;
	}

	public void setDistListOid(String distListOid) {
		this.distListOid = distListOid;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public long getMsgSeqNo() {
		return this.msgSeqNo;
	}

	public void setMsgSeqNo(long msgSeqNo) {
		this.msgSeqNo = msgSeqNo;
	}

	public String getValorDate() {
		return this.valorDate;
	}

	public void setValorDate(String valorDate) {
		this.valorDate = valorDate;
	}

	public String getPlType() {
		return this.plType;
	}

	public void setPlType(String plType) {
		this.plType = plType;
	}

	public String getPlContractno() {
		return this.plContractno;
	}

	public void setPlContractno(String plContractno) {
		this.plContractno = plContractno;
	}

	public String getPlReason() {
		return this.plReason;
	}

	public void setPlReason(String plReason) {
		this.plReason = plReason;
	}

	public String getRcvSubaccNoOid() {
		return this.rcvSubaccNoOid;
	}

	public void setRcvSubaccNoOid(String rcvSubaccNoOid) {
		this.rcvSubaccNoOid = rcvSubaccNoOid;
	}

	public String getSdrSubaccNoOid() {
		return this.sdrSubaccNoOid;
	}

	public void setSdrSubaccNoOid(String sdrSubaccNoOid) {
		this.sdrSubaccNoOid = sdrSubaccNoOid;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getInstOid() {
		return instOid;
	}

	public void setInstOid(String instOid) {
		this.instOid = instOid;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getPlComment() {
		return this.plComment;
	}

	public void setPlComment(String plComment) {
		this.plComment = plComment;
	}

	public String getSecAdditionalDefOid() {
		return this.secAdditionalDefOid;
	}

	public void setSecAdditionalDefOid(String secAdditionalDefOid) {
		this.secAdditionalDefOid = secAdditionalDefOid;
	}

	public String getMemberByRcvMbrIdOid() {
		return this.memberByRcvMbrIdOid;
	}

	public void setMemberByRcvMbrIdOid(String memberByRcvMbrIdOid) {
		this.memberByRcvMbrIdOid = memberByRcvMbrIdOid;
	}

	public String getMemberBySdrMbrIdOid() {
		return this.memberBySdrMbrIdOid;
	}

	public void setMemberBySdrMbrIdOid(String memberBySdrMbrIdOid) {
		this.memberBySdrMbrIdOid = memberBySdrMbrIdOid;
	}

	public String getAccountBySdrAccIdOid() {
		return this.accountBySdrAccIdOid;
	}

	public void setAccountBySdrAccIdOid(String accountBySdrAccIdOid) {
		this.accountBySdrAccIdOid = accountBySdrAccIdOid;
	}

	public String getAccountByRcvAccIdOid() {
		return this.accountByRcvAccIdOid;
	}

	public void setAccountByRcvAccIdOid(String accountByRcvAccIdOid) {
		this.accountByRcvAccIdOid = accountByRcvAccIdOid;
	}

	public String getIsinsMicOid() {
		return this.isinsMicOid;
	}

	public void setIsinsMicOid(String isinsMicOid) {
		this.isinsMicOid = isinsMicOid;
	}

	public String getAccountByPlRcvAccIdOid() {
		return accountByPlRcvAccIdOid;
	}

	public void setAccountByPlRcvAccIdOid(String accountByPlRcvAccIdOid) {
		this.accountByPlRcvAccIdOid = accountByPlRcvAccIdOid;
	}

	public String getAltArtFlag() {
		return altArtFlag;
	}

	public void setAltArtFlag(String altArtFlag) {
		this.altArtFlag = altArtFlag;
	}

	public Date getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(Date creationDate) {
		this.creationDate = creationDate;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof PlEntry))
			return false;
		PlEntry castOther = (PlEntry) other;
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
