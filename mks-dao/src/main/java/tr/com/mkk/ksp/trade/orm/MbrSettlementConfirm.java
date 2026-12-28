package tr.com.mkk.ksp.trade.orm;

import java.io.Serializable;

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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "MBR_SETTLEMENT_CONFIRMS")
@Where(clause = "RECORD_STATUS='A'")
public class MbrSettlementConfirm implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[MBR_SETTLEMENT_CONFIRMS] tablosundaki [SETTLEMENT_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "SETTLEMENT_DATE")
	@Convert(converter = DateStringConverter.class)
	private String settlementDate;

	@NotNull(message = "[MBR_SETTLEMENT_CONFIRMS] tablosundaki [CI_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "CI_MBR_ID_OID")
	private String ciMbrIdOid;

	@NotNull(message = "[MBR_SETTLEMENT_CONFIRMS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	@NotNull(message = "[MBR_SETTLEMENT_CONFIRMS] tablosundaki [NEW_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "NEW_DATE")
	@Convert(converter = DateStringConverter.class)
	private String newDate;

	@Column(name = "APPROVE_MBR_USERCODE_OID")
	private String approveMbrUserCodeOid;

	@Column(name = "APPROVE_DATE")
	@Convert(converter = DateStringConverter.class)
	private String approveDate;

	@Column(name = "CANCEL_MSG_ID_OID")
	private String cancelMsgIdOid;

	@Column(name = "XMARKET_CODE_OID")
	private String xmarketCodeOid;

	/** full constructor */
	public MbrSettlementConfirm(String settlementDate, String ciMbrIdOid, String opStat, String newDate, String approveMbrUserCodeOid,
	        String approveDate, String canselMsgIdOid, String xmarketCodeOid) {
		this.settlementDate = settlementDate;
		this.ciMbrIdOid = ciMbrIdOid;
		this.opStat = opStat;
		this.newDate = newDate;
		this.approveMbrUserCodeOid = approveMbrUserCodeOid;
		this.approveDate = approveDate;
		this.cancelMsgIdOid = canselMsgIdOid;
		this.xmarketCodeOid = xmarketCodeOid;
	}

	/** default constructor */
	public MbrSettlementConfirm() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getSettlementDate() {
		return this.settlementDate;
	}

	public void setSettlementDate(String settlementDate) {
		this.settlementDate = settlementDate;
	}

	public String getCiMbrIdOid() {
		return this.ciMbrIdOid;
	}

	public void setCiMbrIdOid(String ciMbrIdOid) {
		this.ciMbrIdOid = ciMbrIdOid;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getNewDate() {
		return this.newDate;
	}

	public void setNewDate(String newDate) {
		this.newDate = newDate;
	}

	public String getApproveMbrUserCodeOid() {
		return this.approveMbrUserCodeOid;
	}

	public void setApproveMbrUserCodeOid(String approveMbrUserCodeOid) {
		this.approveMbrUserCodeOid = approveMbrUserCodeOid;
	}

	public String getApproveDate() {
		return this.approveDate;
	}

	public void setApproveDate(String approveDate) {
		this.approveDate = approveDate;
	}

	public String getCancelMsgIdOid() {
		return this.cancelMsgIdOid;
	}

	public void setCancelMsgIdOid(String canselMsgIdOid) {
		this.cancelMsgIdOid = canselMsgIdOid;
	}

	public String getXmarketCodeOid() {
		return xmarketCodeOid;
	}

	public void setXmarketCodeOid(String xmarketCodeOid) {
		this.xmarketCodeOid = xmarketCodeOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MbrSettlementConfirm))
			return false;
		MbrSettlementConfirm castOther = (MbrSettlementConfirm) other;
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
