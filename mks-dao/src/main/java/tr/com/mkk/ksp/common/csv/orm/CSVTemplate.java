package tr.com.mkk.ksp.common.csv.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "CSV_TEMPLATES")
@Where(clause = "RECORD_STATUS='A'")
public class CSVTemplate implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "MAX_ROWS_FLAG")
	private String maxRowNumberFlag;

	@Column(name = "MAX_ROWS_PARAM")
	private BigDecimal maxRowNumberParam;

	@Column(name = "PARAM_CNT_FLAG")
	private String paramCountFlag;

	@Column(name = "PARAM_CNT")
	private BigDecimal paramCountParam;

	@Column(name = "SEQNO_NUMBER_FLAG")
	private String seqNoNumberFlag;

	@Column(name = "SEQNO_NUMBER_PARAM")
	private BigDecimal seqNoNumberParam;

	@Column(name = "LEGAL_CHAR_FLAG")
	private String legalCharacterFlag;

	@Column(name = "LEGAL_CHAR_PARAM")
	private String legalCharacterParam;

	@Column(name = "BREAK_COMMON_ERR")
	private String breakOnErrorCommon;

	@Column(name = "SAME_SEQNO_FLAG")
	private String sameSecNoFlag;

	@Column(name = "SAME_FILE_NAME_FLAG")
	private String sameFileNameFlag;

	@Column(name = "DAILY_LIMIT_FLAG")
	private String dailyLimitFlag;

	@Column(name = "DAILY_LIMIT_PARAM")
	private BigDecimal dailyLimitParam;

	@NotNull(message = "[CSV_TEMPLATES] tablosundaki [VALIDATE_FIRST_ROW_FLAG] kolonu zorunlu bir alandır.")
	@Column(name = "VALIDATE_FIRST_ROW_FLAG")
	private String validateFirstRowFlag;

	@Column(name = "DO_COMMON_LOGGING_FLAG")
	private String doCommonLoggingFlag;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CSV_MSG_FUNCTION_OID")
	private CsvMsgFunction csvMsgFunction;

	/** full constructor */
	public CSVTemplate(String maxRowNumberFlag, BigDecimal maxRowNumberParam, String paramCountFlag, BigDecimal paramCountParam,
	        String seqNoNumberFlag, BigDecimal seqNoNumberParam, String legalCharacterFlag, String legalCharacterParam, String breakOnErrorCommon,
	        String sameSecNoFlag, String sameFileNameFlag, String dailyLimitFlag, BigDecimal dailyLimitParam, String validateFirstRowFlag,
	        String doCommonLoggingFlag, String recordStatus, tr.com.mkk.ksp.common.csv.orm.CsvMsgFunction csvMsgFunction) {
		this.maxRowNumberFlag = maxRowNumberFlag;
		this.maxRowNumberParam = maxRowNumberParam;
		this.paramCountFlag = paramCountFlag;
		this.paramCountParam = paramCountParam;
		this.seqNoNumberFlag = seqNoNumberFlag;
		this.seqNoNumberParam = seqNoNumberParam;
		this.legalCharacterFlag = legalCharacterFlag;
		this.legalCharacterParam = legalCharacterParam;
		this.breakOnErrorCommon = breakOnErrorCommon;
		this.sameSecNoFlag = sameSecNoFlag;
		this.sameFileNameFlag = sameFileNameFlag;
		this.dailyLimitFlag = dailyLimitFlag;
		this.dailyLimitParam = dailyLimitParam;
		this.validateFirstRowFlag = validateFirstRowFlag;
		this.doCommonLoggingFlag = doCommonLoggingFlag;
		this.recordStatus = recordStatus;
		this.csvMsgFunction = csvMsgFunction;
	}

	/** default constructor */
	public CSVTemplate() {
	}

	/** minimal constructor */
	public CSVTemplate(String validateFirstRowFlag, String doCommonLoggingFlag,
	        tr.com.mkk.ksp.common.csv.orm.CsvMsgFunction csvMsgFunction) {
		this.validateFirstRowFlag = validateFirstRowFlag;
		this.doCommonLoggingFlag = doCommonLoggingFlag;
		this.csvMsgFunction = csvMsgFunction;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getMaxRowNumberFlag() {
		return this.maxRowNumberFlag;
	}

	public void setMaxRowNumberFlag(String maxRowNumberFlag) {
		this.maxRowNumberFlag = maxRowNumberFlag;
	}

	public BigDecimal getMaxRowNumberParam() {
		return this.maxRowNumberParam;
	}

	public void setMaxRowNumberParam(BigDecimal maxRowNumberParam) {
		this.maxRowNumberParam = maxRowNumberParam;
	}

	public String getParamCountFlag() {
		return this.paramCountFlag;
	}

	public void setParamCountFlag(String paramCountFlag) {
		this.paramCountFlag = paramCountFlag;
	}

	public BigDecimal getParamCountParam() {
		return this.paramCountParam;
	}

	public void setParamCountParam(BigDecimal paramCountParam) {
		this.paramCountParam = paramCountParam;
	}

	public String getSeqNoNumberFlag() {
		return this.seqNoNumberFlag;
	}

	public void setSeqNoNumberFlag(String seqNoNumberFlag) {
		this.seqNoNumberFlag = seqNoNumberFlag;
	}

	public BigDecimal getSeqNoNumberParam() {
		return this.seqNoNumberParam;
	}

	public void setSeqNoNumberParam(BigDecimal seqNoNumberParam) {
		this.seqNoNumberParam = seqNoNumberParam;
	}

	public String getLegalCharacterFlag() {
		return this.legalCharacterFlag;
	}

	public void setLegalCharacterFlag(String legalCharacterFlag) {
		this.legalCharacterFlag = legalCharacterFlag;
	}

	public String getLegalCharacterParam() {
		return this.legalCharacterParam;
	}

	public void setLegalCharacterParam(String legalCharacterParam) {
		this.legalCharacterParam = legalCharacterParam;
	}

	public String getBreakOnErrorCommon() {
		return this.breakOnErrorCommon;
	}

	public void setBreakOnErrorCommon(String breakOnErrorCommon) {
		this.breakOnErrorCommon = breakOnErrorCommon;
	}

	public String getSameSecNoFlag() {
		return this.sameSecNoFlag;
	}

	public void setSameSecNoFlag(String sameSecNoFlag) {
		this.sameSecNoFlag = sameSecNoFlag;
	}

	public String getSameFileNameFlag() {
		return this.sameFileNameFlag;
	}

	public void setSameFileNameFlag(String sameFileNameFlag) {
		this.sameFileNameFlag = sameFileNameFlag;
	}

	public String getDailyLimitFlag() {
		return this.dailyLimitFlag;
	}

	public void setDailyLimitFlag(String dailyLimitFlag) {
		this.dailyLimitFlag = dailyLimitFlag;
	}

	public BigDecimal getDailyLimitParam() {
		return this.dailyLimitParam;
	}

	public void setDailyLimitParam(BigDecimal dailyLimitParam) {
		this.dailyLimitParam = dailyLimitParam;
	}

	public String getValidateFirstRowFlag() {
		return this.validateFirstRowFlag;
	}

	public void setValidateFirstRowFlag(String validateFirstRowFlag) {
		this.validateFirstRowFlag = validateFirstRowFlag;
	}

	public String getDoCommonLoggingFlag() {
		return this.doCommonLoggingFlag;
	}

	public void setDoCommonLoggingFlag(String doCommonLoggingFlag) {
		this.doCommonLoggingFlag = doCommonLoggingFlag;
	}

	public String getRecordStatus() {
		return this.recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public tr.com.mkk.ksp.common.csv.orm.CsvMsgFunction getCsvMsgFunction() {
		return this.csvMsgFunction;
	}

	public void setCsvMsgFunction(tr.com.mkk.ksp.common.csv.orm.CsvMsgFunction csvMsgFunction) {
		this.csvMsgFunction = csvMsgFunction;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof CSVTemplate))
			return false;
		CSVTemplate castOther = (CSVTemplate) other;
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
