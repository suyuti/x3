package tr.com.mkk.ksp.common.orm;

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
@Table(name = "UPLOADED_CSV_FILES")
@Where(clause = "RECORD_STATUS='A'")
public class UploadedCSVFiles implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[UPLOADED_CSV_FILES] tablosundaki [FILE_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "FILE_NAME")
	private String fileName;

	@NotNull(message = "[UPLOADED_CSV_FILES] tablosundaki [MSG_FUNCTION_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_FUNCTION_OID")
	private String msgFunctionOid;

	@NotNull(message = "[UPLOADED_CSV_FILES] tablosundaki [SDR_MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SDR_MBR_ID_OID")
	private String sdrMbrIdOid;

	@NotNull(message = "[UPLOADED_CSV_FILES] tablosundaki [PROCESS_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "PROCESS_DATE")
	@Convert(converter = DateStringConverter.class)
	private String processDate;

	@NotNull(message = "[UPLOADED_CSV_FILES] tablosundaki [PROCESS_TIME] kolonu zorunlu bir alandır.")
	@Column(name = "PROCESS_TIME")
	private String processTime;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public UploadedCSVFiles(String fileName, String msgFunctionOid, String sdrMbrIdOid, String processDate, String processTime, String recordStatus) {
		this.fileName = fileName;
		this.msgFunctionOid = msgFunctionOid;
		this.sdrMbrIdOid = sdrMbrIdOid;
		this.processDate = processDate;
		this.processTime = processTime;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public UploadedCSVFiles() {
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getFileName() {
		return this.fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getMsgFunctionOid() {
		return this.msgFunctionOid;
	}

	public void setMsgFunctionOid(String msgFunctionOid) {
		this.msgFunctionOid = msgFunctionOid;
	}

	public String getSdrMbrIdOid() {
		return this.sdrMbrIdOid;
	}

	public void setSdrMbrIdOid(String sdrMbrIdOid) {
		this.sdrMbrIdOid = sdrMbrIdOid;
	}

	public String getProcessDate() {
		return this.processDate;
	}

	public void setProcessDate(String processDate) {
		this.processDate = processDate;
	}

	public String getProcessTime() {
		return this.processTime;
	}

	public void setProcessTime(String processTime) {
		this.processTime = processTime;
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
		if (!(other instanceof UploadedCSVFiles))
			return false;
		UploadedCSVFiles castOther = (UploadedCSVFiles) other;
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
