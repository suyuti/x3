package tr.com.mkk.ksp.rightusing.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "SEC_RU_EARLY_DIVIDEND_PAYMENTS")
@Where(clause = "RECORD_STATUS='A'")
public class EarlyDivPayment implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "OP_DATE")
	@Convert(converter = DateStringConverter.class)
	private String opDate;

	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@Column(name = "CSD_ACC_ID_OID")
	private String accIdOid;

	@Column(name = "SUB_ACC_OID")
	private String subAccIdOid;

	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;

	@Column(name = "OLD_ADD_DEF_OID")
	private String oldAddDefOid;

	@Column(name = "NEW_ADD_DEF_OID")
	private String newAddDefOid;

	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "OP_TYPE")
	private String opType;

	@Column(name = "PL_LIST_OID")
	private String plListOid;

	@Column(name = "GK_LIST_OID")
	private String gkListOid;

	@Column(name = "DIST_LIST_OID")
	private String distListOid;

	@Column(name = "ENTRY_MSG_ID_OID")
	private String entMsgIdOid;

	@Column(name = "APPRV_MSG_ID_OID")
	private String appMsgIdOid;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "SEC_RU_INFOS_OID")
	private RightUsingInfo ruInfosOid;

	public EarlyDivPayment(String objid, RightUsingInfo ruInfosOid, String opDate, String mbrIdOid, String accIdOid, String subAccIdOid,
	        String isinMicOid, String oldAddDefOid, String newAddDefOid, BigDecimal amount, String opStat, String opType, String plListOid,
	        String gkListOid, String distListOid, String entMsgIdOid, String appMsgIdOid, String recordStatus) {
		this.objid = objid;
		this.ruInfosOid = ruInfosOid;
		this.opDate = opDate;
		this.mbrIdOid = mbrIdOid;
		this.accIdOid = accIdOid;
		this.subAccIdOid = subAccIdOid;
		this.isinMicOid = isinMicOid;
		this.oldAddDefOid = oldAddDefOid;
		this.newAddDefOid = newAddDefOid;
		this.amount = amount;
		this.opStat = opStat;
		this.opType = opType;
		this.plListOid = plListOid;
		this.gkListOid = gkListOid;
		this.distListOid = distListOid;
		this.entMsgIdOid = entMsgIdOid;
		this.appMsgIdOid = appMsgIdOid;
		this.recordStatus = recordStatus;
	}

	public EarlyDivPayment() {

	}

	public String getAccIdOid() {
		return accIdOid;
	}

	public void setAccIdOid(String accIdOid) {
		this.accIdOid = accIdOid;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getAppMsgIdOid() {
		return appMsgIdOid;
	}

	public void setAppMsgIdOid(String appMsgIdOid) {
		this.appMsgIdOid = appMsgIdOid;
	}

	public String getDistListOid() {
		return distListOid;
	}

	public void setDistListOid(String distListOid) {
		this.distListOid = distListOid;
	}

	public String getEntMsgIdOid() {
		return entMsgIdOid;
	}

	public void setEntMsgIdOid(String entMsgIdOid) {
		this.entMsgIdOid = entMsgIdOid;
	}

	public String getGkListOid() {
		return gkListOid;
	}

	public void setGkListOid(String gkListOid) {
		this.gkListOid = gkListOid;
	}

	public String getIsinMicOid() {
		return isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getNewAddDefOid() {
		return newAddDefOid;
	}

	public void setNewAddDefOid(String newAddDefOid) {
		this.newAddDefOid = newAddDefOid;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getOldAddDefOid() {
		return oldAddDefOid;
	}

	public void setOldAddDefOid(String oldAddDefOid) {
		this.oldAddDefOid = oldAddDefOid;
	}

	public String getOpDate() {
		return opDate;
	}

	public void setOpDate(String opDate) {
		this.opDate = opDate;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getOpType() {
		return opType;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	public String getPlListOid() {
		return plListOid;
	}

	public void setPlListOid(String plListOid) {
		this.plListOid = plListOid;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.rightusing.orm.RightUsingInfo getRuInfosOid() {
		return ruInfosOid;
	}

	public void setRuInfosOid(
	        tr.com.mkk.ksp.rightusing.orm.RightUsingInfo ruInfosOid) {
		this.ruInfosOid = ruInfosOid;
	}

	public String getSubAccIdOid() {
		return subAccIdOid;
	}

	public void setSubAccIdOid(String subAccIdOid) {
		this.subAccIdOid = subAccIdOid;
	}
}
