package tr.com.mkk.ksp.common.csv.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Clob;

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
@Table(name = "CSV_CONTENTS")
@Where(clause = "RECORD_STATUS='A'")
public class CsvContent implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[CSV_CONTENTS] tablosundaki [CSV_MSG_FUNC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "CSV_MSG_FUNC_OID")
	private String csvMsgFuncOid;

	@NotNull(message = "[CSV_CONTENTS] tablosundaki [MSG_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_ID_OID")
	private String msgIdOid;

	@Column(name = "SUCCESS_ROWS")
	private Clob successRows;

	@Column(name = "ERROR_ROWS")
	private Clob errorRows;

	@Column(name = "HEADER_ROWS")
	private Clob headerRows;

	@Column(name = "SUCCESS_ROW_COUNT")
	private BigDecimal successRowCount;

	@Column(name = "ERROR_ROW_COUNT")
	private BigDecimal errorRowCount;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getCsvMsgFuncOid() {
		return csvMsgFuncOid;
	}

	public void setCsvMsgFuncOid(String csvMsgFuncOid) {
		this.csvMsgFuncOid = csvMsgFuncOid;
	}

	public String getMsgIdOid() {
		return msgIdOid;
	}

	public void setMsgIdOid(String msgIdOid) {
		this.msgIdOid = msgIdOid;
	}

	public Clob getSuccessRows() {
		return successRows;
	}

	public void setSuccessRows(Clob successRows) {
		this.successRows = successRows;
	}

	public Clob getErrorRows() {
		return errorRows;
	}

	public void setErrorRows(Clob errorRows) {
		this.errorRows = errorRows;
	}

	public Clob getHeaderRows() {
		return headerRows;
	}

	public void setHeaderRows(Clob headerRows) {
		this.headerRows = headerRows;
	}

	public BigDecimal getSuccessRowCount() {
		return successRowCount;
	}

	public void setSuccessRowCount(BigDecimal successRowCount) {
		this.successRowCount = successRowCount;
	}

	public BigDecimal getErrorRowCount() {
		return errorRowCount;
	}

	public void setErrorRowCount(BigDecimal errorRowCount) {
		this.errorRowCount = errorRowCount;
	}
}