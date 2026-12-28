package tr.com.mkk.ksp.accesscontrol.orm;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "INV_PRINT_PWD_FILES")
@Where(clause = "RECORD_STATUS='A'")
public class InvPrintPwdFiles implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * @return Returns the fileName.
	 */
	public String getFileName() {
		return fileName;
	}

	/**
	 * @param fileName The fileName to set.
	 */
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	/**
	 * @return Returns the mbrUserCodeOid.
	 */
	public String getMbrUserCodeOid() {
		return mbrUserCodeOid;
	}

	/**
	 * @param mbrUserCodeOid The mbrUserCodeOid to set.
	 */
	public void setMbrUserCodeOid(String mbrUserCodeOid) {
		this.mbrUserCodeOid = mbrUserCodeOid;
	}

	/**
	 * @return Returns the objid.
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @param objid The objid to set.
	 */
	public void setObjid(String objid) {
		this.objid = objid;
	}

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** persistent field */
	@NotNull(message = "[INV_PRINT_PWD_FILES] tablosundaki [MBR_USERCODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_USERCODE_OID")
	private String mbrUserCodeOid;

	/** persistent field */
	@NotNull(message = "[INV_PRINT_PWD_FILES] tablosundaki [FILE_NAME] kolonu zorunlu bir alandır.")
	@Column(name = "FILE_NAME")
	private String fileName;

	/**
	 * @return Returns the fileType.
	 */
	public String getFileType() {
		return fileType;
	}

	/**
	 * @param fileType The fileType to set.
	 */
	public void setFileType(String fileType) {
		this.fileType = fileType;
	}

	/**
	 * @return Returns the printDate.
	 */
	public String getPrintDate() {
		return printDate;
	}

	/**
	 * @param printDate The printDate to set.
	 */
	public void setPrintDate(String printDate) {
		this.printDate = printDate;
	}

	/** persistent field */
	@NotNull(message = "[INV_PRINT_PWD_FILES] tablosundaki [FILE_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "FILE_TYPE")
	private String fileType;

	/** persistent field */
	@NotNull(message = "[INV_PRINT_PWD_FILES] tablosundaki [PRINT_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "PRINT_DATE")
	@Convert(converter = DateStringConverter.class)
	private String printDate;

	/** default constructor */
	public InvPrintPwdFiles() {
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof InvPrintPwdFiles))
			return false;
		InvPrintPwdFiles castOther = (InvPrintPwdFiles) other;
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
