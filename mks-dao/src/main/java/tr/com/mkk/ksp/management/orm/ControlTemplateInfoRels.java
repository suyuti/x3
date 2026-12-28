package tr.com.mkk.ksp.management.orm;

import java.io.Serializable;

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

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "CTRL_TEMPLATE_INFO_RELS")
@Where(clause = "RECORD_STATUS='A'")
public class ControlTemplateInfoRels implements Serializable {

	private static final long serialVersionUID = 1L;

	/** identifier field */
	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	/** nullable persistent field */
	@Column(name = "REL_DESC")
	private String relationDesc;

	/** nullable persistent field */
	@Column(name = "TEMPLATE_TEXT")
	private String templateText;

	/** nullable persistent field */
	@NotNull(message = "[CTRL_TEMPLATE_INFO_RELS] tablosundaki [USER_PARAM] kolonu zorunlu bir alandır.")
	@Column(name = "USER_PARAM")
	private String userParam;

	/** nullable persistent field */
	@Column(name = "SYSTEM_PROCESS_NAME")
	private String processName;

	/** nullable persistent field */
	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "PROC_TYPE_OID")
	private ControlSmsProcessType processType;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	/** full constructor */
	public ControlTemplateInfoRels(String relationDesc, String templateText, String userParam, String processName, ControlSmsProcessType processType,
	        String recordStatus) {
		this.relationDesc = relationDesc;
		this.templateText = templateText;
		this.userParam = userParam;
		this.processName = processName;
		this.processType = processType;
		this.recordStatus = recordStatus;
	}

	/** default constructor */
	public ControlTemplateInfoRels() {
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

	/**
	 * @return Returns the processName.
	 */
	public String getProcessName() {
		return processName;
	}

	/**
	 * @param processName The processName to set.
	 */
	public void setProcessName(String processName) {
		this.processName = processName;
	}

	/**
	 * @return Returns the recordStatus.
	 */
	public String getRecordStatus() {
		return recordStatus;
	}

	/**
	 * @param recordStatus The recordStatus to set.
	 */
	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	/**
	 * @return Returns the relationDesc.
	 */
	public String getRelationDesc() {
		return relationDesc;
	}

	/**
	 * @param relationDesc The relationDesc to set.
	 */
	public void setRelationDesc(String relationDesc) {
		this.relationDesc = relationDesc;
	}

	/**
	 * @return Returns the templateText.
	 */
	public String getTemplateText() {
		return templateText;
	}

	/**
	 * @param templateText The templateText to set.
	 */
	public void setTemplateText(String templateText) {
		this.templateText = templateText;
	}

	/**
	 * @return Returns the userParam.
	 */
	public String getUserParam() {
		return userParam;
	}

	/**
	 * @param userParam The userParam to set.
	 */
	public void setUserParam(String userParam) {
		this.userParam = userParam;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof ControlTemplateInfoRels))
			return false;
		ControlTemplateInfoRels castOther = (ControlTemplateInfoRels) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	/**
	 * @return Returns the processType.
	 */
	public ControlSmsProcessType getProcessType() {
		return processType;
	}

	/**
	 * @param processType The processType to set.
	 */
	public void setProcessType(ControlSmsProcessType processType) {
		this.processType = processType;
	}
}
