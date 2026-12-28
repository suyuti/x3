package tr.com.mkk.ksp.account.orm;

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

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;
import tr.com.mkk.dao.interfaces.SSCommonDao;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;

/**
 * @author Hibernate CodeGenerator
 */
@MksCacheable(cacheName = "SubAccsAuthCache")
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "SUB_ACCS_AUTH")
@Where(clause = "RECORD_STATUS='A'")
public class SubAccsAuth implements Serializable, SSCommonDao {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@MksDisplayField(header = "Gönderen Alt Hesap Kodu")
	@NotNull(message = "[SUB_ACCS_AUTH] tablosundaki [SDR_SUBACC_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_SUBACC_CODE_OID")
	private String sdrSubAccCodeOid;

	/** nullable persistent field */
	@MksDisplayField(header = "Alan Alt Hesap Kodu")
	@NotNull(message = "[SUB_ACCS_AUTH] tablosundaki [RCV_SUBACC_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "RCV_SUBACC_CODE_OID")
	private String rcvSubAccCodeOid;

	/** nullable persistent field */
	@MksDisplayField(header = "Mesaj İşlev OID")
	@NotNull(message = "[SUB_ACCS_AUTH] tablosundaki [MSG_FUNCTION_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_FUNCTION_OID")
	private String msgFunctionOid;

	/** nullable persistent field */
	@NotNull(message = "[SUB_ACCS_AUTH] tablosundaki [MBR_IN_OUT_FLAG] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_IN_OUT_FLAG")
	private String inOutFlag;

	/** nullable persistent field */
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public SubAccsAuth(
	        String sdrSubAccCodeOid,
	        String rcvSubAccCodeOid,
	        String msgFunctionOid,
	        String inOutFlag,
	        String recordStatus,
	        String lastChangeDate,
	        String userCreated) {
		this.sdrSubAccCodeOid = sdrSubAccCodeOid;
		this.rcvSubAccCodeOid = rcvSubAccCodeOid;
		this.msgFunctionOid = msgFunctionOid;
		this.inOutFlag = inOutFlag;
		this.recordStatus = recordStatus;

	}

	/** default constructor */
	public SubAccsAuth() {
	}

	public String toString() {
		return new ToStringBuilder(this).append("objid", getObjid()).toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof SubAccsAuth))
			return false;
		SubAccsAuth castOther = (SubAccsAuth) other;
		return new EqualsBuilder().append(this.getObjid(), castOther.getObjid()).isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder().append(getObjid()).toHashCode();
	}

	/**
	 * @return
	 */
	public String getMsgFunctionOid() {
		return msgFunctionOid;
	}

	/**
	 * @return
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @return
	 */
	public String getRcvSubAccCodeOid() {
		return rcvSubAccCodeOid;
	}

	/**
	 * @return
	 */
	public String getRecordStatus() {
		return recordStatus;
	}

	/**
	 * @return
	 */
	public String getSdrSubAccCodeOid() {
		return sdrSubAccCodeOid;
	}

	/**
	 * @param string
	 */
	public void setMsgFunctionOid(String string) {
		msgFunctionOid = string;
	}

	/**
	 * @param string
	 */
	public void setObjid(String string) {
		objid = string;
	}

	/**
	 * @param string
	 */
	public void setRcvSubAccCodeOid(String string) {
		rcvSubAccCodeOid = string;
	}

	/**
	 * @param string
	 */
	public void setRecordStatus(String string) {
		recordStatus = string;
	}

	/**
	 * @param string
	 */
	public void setSdrSubAccCodeOid(String string) {
		sdrSubAccCodeOid = string;
	}

	/**
	 * @return
	 */
	public String getInOutFlag() {
		return inOutFlag;
	}

	/**
	 * @param string
	 */
	public void setInOutFlag(String string) {
		inOutFlag = string;
	}

	public String getMsgTypeOid() throws Exception {
		if (StringUtils.isNotEmpty(msgFunctionOid)) {
			MsgFunction msgFunction = (MsgFunction) HibernateUtil.getSession().get(MsgFunction.class, msgFunctionOid);
			if (msgFunction != null && msgFunction.getMsgType() != null)
				return msgFunction.getMsgType().getObjid();

		}

		return "";
	}

	@Override
	public String getCustomSQL(List<String> paramList) {
		String customSQL = "select " + DAO_IDENTIFIER + " from " + getClass().getSimpleName() + " " + DAO_IDENTIFIER + " where 1=1 ";
		if (paramList.contains("msgType"))
			customSQL += " and " + DAO_IDENTIFIER + ".msgFunctionOid in (select objid from MsgFunction where msgType.msgType = :msgType) ";

		return customSQL;
	}
}