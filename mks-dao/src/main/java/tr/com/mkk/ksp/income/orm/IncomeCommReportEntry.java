package tr.com.mkk.ksp.income.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "COMM_REPORT_ENTRY")
@Where(clause = "RECORD_STATUS='A'")
public class IncomeCommReportEntry implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;
	
	@Column(name = "OP_STAT")
	private String opStat;
	
	@Column(name = "FUNC_CODE")
	private String funcCode;
	
	@Column(name = "COMM_TYPE")
	private String commType;
	
	@Column(name = "VALOR_TAR")
	private String valorTar;
	
	@Column(name = "STORAGE_PERIOD")
	private String storagePeriod;
	
	@Column(name = "ENTRY_MSG_ID_OID")
	private String entryMsgIdOid;
	
	@Column(name = "APP_MSG_ID_OID")
	private String appMsgIdOid;
	
	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public IncomeCommReportEntry(String opStat, String funcCode, String commType, String valorTar, String storagePeriod,
			String entryMsgIdOid, String appMsgIdOid, String recordStatus) {
		super();
		this.opStat = opStat;
		this.funcCode = funcCode;
		this.commType = commType;
		this.valorTar = valorTar;
		this.storagePeriod = storagePeriod;
		this.entryMsgIdOid = entryMsgIdOid;
		this.appMsgIdOid = appMsgIdOid;
		this.recordStatus = recordStatus;
	}
	
	public IncomeCommReportEntry() {
		
	}

	public String getObjid() {
		return objid;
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

	public String getFuncCode() {
		return funcCode;
	}

	public void setFuncCode(String funcCode) {
		this.funcCode = funcCode;
	}

	public String getCommType() {
		return commType;
	}

	public void setCommType(String commType) {
		this.commType = commType;
	}

	public String getValorTar() {
		return valorTar;
	}

	public void setValorTar(String valorTar) {
		this.valorTar = valorTar;
	}

	public String getStoragePeriod() {
		return storagePeriod;
	}

	public void setStoragePeriod(String storagePeriod) {
		this.storagePeriod = storagePeriod;
	}

	public String getEntryMsgIdOid() {
		return entryMsgIdOid;
	}

	public void setEntryMsgIdOid(String entryMsgIdOid) {
		this.entryMsgIdOid = entryMsgIdOid;
	}

	public String getAppMsgIdOid() {
		return appMsgIdOid;
	}

	public void setAppMsgIdOid(String appMsgIdOid) {
		this.appMsgIdOid = appMsgIdOid;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}
}
