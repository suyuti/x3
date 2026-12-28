package tr.com.mkk.ksp.notification.orm;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.interfaces.SSCommonDao;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "NOTIF_EXEMPTIONS")
@Where(clause = "RECORD_STATUS='A'")
public class NotifExemption implements Serializable, SSCommonDao {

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
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	/** nullable persistent field */
	@Column(name = "REG_NO_OID")
	private String regNoOid;

	/** persistent field */
	@NotNull(message = "[NOTIF_EXEMPTIONS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;

	/** persistent field */
	@NotNull(message = "[NOTIF_EXEMPTIONS] tablosundaki [REC_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "REC_STAT")
	private String state;

	/** nullable persistent field */
	@NotNull(message = "[NOTIF_EXEMPTIONS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public NotifExemption(String mbrIdOid, String regNoOid, String opStat, String state, String recordStatus) {
		this.mbrIdOid = mbrIdOid;
		this.regNoOid = regNoOid;
		this.opStat = opStat;
		this.state = state;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public NotifExemption() {
	}

	/** minimal constructor */
	public NotifExemption(String opStat, String state) {
		this.opStat = opStat;
		this.state = state;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMbrIdOid() {
		return this.mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getRegNoOid() {
		return this.regNoOid;
	}

	public void setRegNoOid(String regNoOid) {
		this.regNoOid = regNoOid;
	}

	public String getOpStat() {
		return this.opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getState() {
		return this.state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getMsgIdOid() {
		return this.msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public String getRegNo() {
		if (StringUtils.isNotBlank(this.regNoOid)) {
			try {
				return String.valueOf(((Investor) HibernateUtil.getSession().get(Investor.class, regNoOid)).getRegistryNo());
			}
			catch (DaoException e) {
				MkkLogger.log(MkkLevel.WARN, e.getMessage());
			}
		}

		return "";
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof NotifExemption))
			return false;
		NotifExemption castOther = (NotifExemption) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	@Override
	public String getCustomSQL(List<String> paramList) {
		String customSQL = "select " + DAO_IDENTIFIER + " from " + getClass().getSimpleName() + " " + DAO_IDENTIFIER + " where 1=1 ";
		if (paramList.contains("mbrId"))
			customSQL += " and " + DAO_IDENTIFIER + ".mbrIdOid in (select objid from Member where mbrId = :mbrId) ";

		if (paramList.contains("regNo"))
			customSQL += " and " + DAO_IDENTIFIER + ".regNoOid in (select objid from Investor where to_char(registryNo) = :regNo) ";

		return customSQL;
	}

}