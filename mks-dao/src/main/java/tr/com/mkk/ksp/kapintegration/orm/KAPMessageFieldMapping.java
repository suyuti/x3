package tr.com.mkk.ksp.kapintegration.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Where;

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "KAP_MESSAGE_FIELD_MAPPINGS")
@Where(clause = "RECORD_STATUS='A'")
@MksCacheable(cacheName = "KapMappingCache")
public class KAPMessageFieldMapping implements Serializable {

	private static final long serialVersionUID = 1L;

	public static final String FIELD_MAPPING_COMMON_USAGE = "COMMON";
	public static final String FIELD_MAPPING_COVER_USAGE = "COVER";

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@MksDisplayField(header = "KAP Mesaj Alanı")
	@Column(name = "KAP_MESSAGE_FIELD")
	private String kapMessageField;

	@MksDisplayField(header = "MKS Süreç Alanı")
	@Column(name = "MKS_PROCESS_FIELD")
	private String mksProcessField;

	@MksDisplayField(header = "Süreç")
	@Column(name = "PURPOSE")
	private String purpose;

	@Column(name = "IS_DATE")
	private String isDate;

	@Column(name = "IS_ISIN")
	private String isIsin;

	@Column(name = "IS_GENERAL")
	private String isGeneral;

	@Column(name = "IS_MANDATORY")
	private String isMandatory;

	@Column(name = "DESCRIPTION")
	private String description;

	@Column(name = "IS_COMBO_BOX")
	private String isComboBox;

	@Column(name = "IS_USE_COMBO_BOX_TEXT_VALUE")
	private String isUseComboBoxTextValue;

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getKapMessageField() {
		return kapMessageField;
	}

	public void setKapMessageField(String kapMessageField) {
		this.kapMessageField = kapMessageField;
	}

	public String getMksProcessField() {
		return mksProcessField;
	}

	public String[] getMksProcessFields() {
		String[] mksProcessFields = mksProcessField.split(",");
		for (int i = 0; i < mksProcessFields.length; i++)
			mksProcessFields[i] = mksProcessFields[i].trim();

		return mksProcessFields;
	}

	public void setMksProcessField(String mksProcessField) {
		this.mksProcessField = mksProcessField;
	}

	public String getPurpose() {
		return purpose;
	}

	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}

	public String getIsDate() {
		return isDate;
	}

	public void setIsDate(String isDate) {
		this.isDate = isDate;
	}

	public String getIsIsin() {
		return isIsin;
	}

	public void setIsIsin(String isIsin) {
		this.isIsin = isIsin;
	}

	public String getIsGeneral() {
		return isGeneral;
	}

	public void setIsGeneral(String isGeneral) {
		this.isGeneral = isGeneral;
	}

	public String getIsMandatory() {
		return isMandatory;
	}

	public void setIsMandatory(String isMandatory) {
		this.isMandatory = isMandatory;
	}

	public boolean isDate() {
		return StringUtils.equals(this.isDate, "Y");
	}

	public boolean isIsin() {
		return StringUtils.equals(this.isIsin, "Y");
	}

	public boolean isGeneral() {
		return StringUtils.equals(this.isGeneral, "Y");
	}

	public boolean isMandatory() {
		return StringUtils.equals(this.isMandatory, "Y");
	}

	public boolean isComboBox() {
		return StringUtils.equals(this.isComboBox, "Y");
	}

	public boolean isUseComboBoxTextValue() {
		return StringUtils.equals(this.isUseComboBoxTextValue, "Y");
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getIsComboBox() {
		return isComboBox;
	}

	public void setIsComboBox(String isComboBox) {
		this.isComboBox = isComboBox;
	}

	public String getIsUseComboBoxTextValue() {
		return isUseComboBoxTextValue;
	}

	public void setIsUseComboBoxTextValue(String isUseComboBoxTextValue) {
		this.isUseComboBoxTextValue = isUseComboBoxTextValue;
	}
}