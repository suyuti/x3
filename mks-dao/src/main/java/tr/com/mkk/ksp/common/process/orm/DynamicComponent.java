package tr.com.mkk.ksp.common.process.orm;

import java.io.Serializable;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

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
@Table(name = "AURORA_DYNAMIC_COMPONENTS")
@Where(clause = "RECORD_STATUS='A'")
public class DynamicComponent implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "COMPONENT_TYPE")
	private String componentType;

	@Column(name = "PARAMETER_NAME")
	private String parameterName;

	@Column(name = "LABEL_TEXT")
	private String labelText;

	@Column(name = "LABEL_BOUNDS")
	private String labelBounds;

	@Column(name = "COMPONENT_BOUNDS")
	private String componentBounds;

	@Column(name = "READ_ONLY")
	private Boolean readOnly;

	@Column(name = "TEXT_LIMIT")
	private Integer textLimit;

	@Column(name = "TEXT_LETTER_CASE")
	private String textLetterCase;

	@Column(name = "TEXT_USE_TRIMMED")
	private Boolean textUseTrimmed;

	@Column(name = "TEXT_FONT")
	private String textFont;

	@Column(name = "TEXT_PATTERN")
	private String textPattern;

	@Column(name = "COMBO_BOX_DATA")
	private String comboBoxData;

	@Column(name = "IS_MANDATORY")
	private Boolean isMandatory;

	@Column(name = "REFERENCE_DATA_NAME")
	private String referenceDataName;

	@Column(name = "DECIMAL_SEPARATOR")
	private String decimalSeparator;

	@Column(name = "CONTENT_TYPE")
	private String contentType;

	@Column(name = "POPUP_NAME")
	private String popupName;

	@Column(name = "POPUP_INPUT")
	private String popupInput;

	@Column(name = "POPUP_OUTPUT")
	private String popupOutput;

	@Column(name = "DEFAULT_VALUE")
	private String defaultValue;

	@Column(name = "IS_USE_LIKE_SEARCH")
	private Boolean isUseLikeSearch;

	@Column(name = "IS_VISIBLE")
	private Boolean isVisible;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CONFIG_OBJID")
	private DynamicPageConfig pageConfig;

	@OneToMany(mappedBy = "sourceComponent", fetch = FetchType.EAGER)
	@Fetch(FetchMode.JOIN)
	@Where(clause = "RECORD_STATUS='A'")
	private Set<DynamicCompAction> actions;

	public DynamicComponent() {
		super();
	}

	public DynamicComponent(String objid) {
		super();
		this.objid = objid;
	}

	public DynamicComponent(String componentType, int limit, boolean useTrimmed, boolean readOnly) {
		super();
		this.componentType = componentType;
		this.textLimit = limit;
		this.textUseTrimmed = useTrimmed;
		this.readOnly = readOnly;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public DynamicPageConfig getPageConfig() {
		return pageConfig;
	}

	public void setPageConfig(DynamicPageConfig pageConfig) {
		this.pageConfig = pageConfig;
	}

	public String getComponentType() {
		return componentType;
	}

	public void setComponentType(String componentType) {
		this.componentType = componentType;
	}

	public String getParameterName() {
		return parameterName;
	}

	public void setParameterName(String parameterName) {
		this.parameterName = parameterName;
	}

	public String getLabelText() {
		return labelText;
	}

	public void setLabelText(String labelText) {
		this.labelText = labelText;
	}

	public String getLabelBounds() {
		return labelBounds;
	}

	public void setLabelBounds(String labelBounds) {
		this.labelBounds = labelBounds;
	}

	public String getComponentBounds() {
		return componentBounds;
	}

	public void setComponentBounds(String componentBounds) {
		this.componentBounds = componentBounds;
	}

	public Integer getTextLimit() {
		return textLimit;
	}

	public void setTextLimit(Integer textLimit) {
		this.textLimit = textLimit;
	}

	public String getTextLetterCase() {
		return textLetterCase;
	}

	public void setTextLetterCase(String textLetterCase) {
		this.textLetterCase = textLetterCase;
	}

	public String getTextFont() {
		return textFont;
	}

	public void setTextFont(String textFont) {
		this.textFont = textFont;
	}

	public String getTextPattern() {
		return textPattern;
	}

	public void setTextPattern(String textPattern) {
		this.textPattern = textPattern;
	}

	public Boolean getTextUseTrimmed() {
		return textUseTrimmed;
	}

	public void setTextUseTrimmed(Boolean textUseTrimmed) {
		this.textUseTrimmed = textUseTrimmed;
	}

	public String getComboBoxData() {
		return comboBoxData;
	}

	public void setComboBoxData(String comboBoxData) {
		this.comboBoxData = comboBoxData;
	}

	public Boolean getIsMandatory() {
		return isMandatory;
	}

	public void setIsMandatory(Boolean isMandatory) {
		this.isMandatory = isMandatory;
	}

	public String getReferenceDataName() {
		return referenceDataName;
	}

	public void setReferenceDataName(String referenceDataName) {
		this.referenceDataName = referenceDataName;
	}

	public Set<DynamicCompAction> getActions() {
		return actions;
	}

	public void setActions(Set<DynamicCompAction> actions) {
		this.actions = actions;
	}

	public String getDecimalSeparator() {
		return decimalSeparator;
	}

	public void setDecimalSeparator(String decimalSeparator) {
		this.decimalSeparator = decimalSeparator;
	}

	public String getContentType() {
		return contentType;
	}

	public void setContentType(String contentType) {
		this.contentType = contentType;
	}

	public String getPopupName() {
		return popupName;
	}

	public void setPopupName(String popupName) {
		this.popupName = popupName;
	}

	public String getPopupInput() {
		return popupInput;
	}

	public void setPopupInput(String popupInput) {
		this.popupInput = popupInput;
	}

	public String getPopupOutput() {
		return popupOutput;
	}

	public void setPopupOutput(String popupOutput) {
		this.popupOutput = popupOutput;
	}

	public String getDefaultValue() {

		return defaultValue;
	}

	public void setDefaultValue(String defaultValue) {
		this.defaultValue = defaultValue;
	}

	public Boolean getReadOnly() {
		return readOnly;
	}

	public void setReadOnly(Boolean readOnly) {
		this.readOnly = readOnly;
	}

	public Boolean getIsUseLikeSearch() {
		return isUseLikeSearch == null ? Boolean.FALSE : isUseLikeSearch;
	}

	public void setIsUseLikeSearch(Boolean isUseLikeSearch) {
		this.isUseLikeSearch = isUseLikeSearch;
	}

	public Boolean getIsVisible() {
		return isVisible == null ? Boolean.TRUE : isVisible;
	}

	public void setIsVisible(Boolean isVisible) {
		this.isVisible = isVisible;
	}

	public String getRecordStatus() {
		return recordStatus;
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
		if (!(other instanceof DynamicComponent))
			return false;

		DynamicComponent castOther = (DynamicComponent) other;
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