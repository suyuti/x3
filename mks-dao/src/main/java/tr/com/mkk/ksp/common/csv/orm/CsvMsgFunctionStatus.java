package tr.com.mkk.ksp.common.csv.orm;

import java.io.Serializable;
import java.math.BigDecimal;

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
@Table(name = "CSV_MSG_FUNC_STATUS")
@Where(clause = "RECORD_STATUS='A'")
public class CsvMsgFunctionStatus implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "CSV_MSG_FUNCTION_OID")
	private String csvMsgFunctionOid;

	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "OLD_MAX_ROWS_PARAM")
	private BigDecimal oldMaxRowNumberParam;

	@Column(name = "NEW_MAX_ROWS_PARAM")
	private BigDecimal newMaxRowNumberParam;

	@Column(name = "OLD_STATUS")
	private String oldStatus;

	@Column(name = "NEW_STATUS")
	private String newStatus;

	@Column(name = "OP_STAT")
	private String opStat;

	@Column(name = "OP_TYPE")
	private String opType;

	/** default constructor */
	public CsvMsgFunctionStatus() {

	}

	/** minimal constructor */
	public CsvMsgFunctionStatus(String csvMsgFunctionOid, String msgIdOid, BigDecimal oldMaxRowNumberParam, BigDecimal newMaxRowNumberParam, String oldStatus, String newStatus, String opStat,
	        String opType) {
		super();
		this.csvMsgFunctionOid = csvMsgFunctionOid;
		this.msgIdOid = msgIdOid;
		this.oldMaxRowNumberParam = oldMaxRowNumberParam;
		this.newMaxRowNumberParam = newMaxRowNumberParam;
		this.oldStatus = oldStatus;
		this.newStatus = newStatus;
		this.opStat = opStat;
		this.opType = opType;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getCsvMsgFunctionOid() {
		return csvMsgFunctionOid;
	}

	public void setCsvMsgFunctionOid(String csvMsgFunctionOid) {
		this.csvMsgFunctionOid = csvMsgFunctionOid;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public BigDecimal getOldMaxRowNumberParam() {
		return oldMaxRowNumberParam;
	}

	public void setOldMaxRowNumberParam(BigDecimal oldMaxRowNumberParam) {
		this.oldMaxRowNumberParam = oldMaxRowNumberParam;
	}

	public BigDecimal getNewMaxRowNumberParam() {
		return newMaxRowNumberParam;
	}

	public void setNewMaxRowNumberParam(BigDecimal newMaxRowNumberParam) {
		this.newMaxRowNumberParam = newMaxRowNumberParam;
	}

	public String getOldStatus() {
		return oldStatus;
	}

	public void setOldStatus(String oldStatus) {
		this.oldStatus = oldStatus;
	}

	public String getNewStatus() {
		return newStatus;
	}

	public void setNewStatus(String newStatus) {
		this.newStatus = newStatus;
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

}
