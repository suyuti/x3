package tr.com.mkk.ksp.common.process.orm;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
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

import tr.com.mkk.dao.cache.annotation.MksCacheable;
import tr.com.mkk.dao.cache.annotation.MksDisplayField;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "AURORA_DYNAMIC_PAGE_CONFIGS")
@Where(clause = "RECORD_STATUS='A'")
@MksCacheable(cacheName = "DynamicPageConfigCache")
public class DynamicPageConfig implements Serializable, Comparable<DynamicPageConfig> {

	private static final long serialVersionUID = 1L;

	public static final String COLUMN_NAME_OBJID = "objid";
	public static final String COLUMN_NAME_SELECT = "select";

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@MksDisplayField(header = "Sayfa Adı")
	@Column(name = "PAGE_NAME")
	private String pageName;

	@MksDisplayField(header = "Açıklama")
	@Column(name = "DESCRIPTION")
	private String description;

	@MksDisplayField(header = "İşlem Türü")
	@Column(name = "PROCESS_TYPE")
	private String processType;

	@Column(name = "MSG_TYPE")
	private String msgFunctionType;

	@Column(name = "ADD_MSG_FUNCTION")
	private String addMsgFunction;

	@Column(name = "UPDATE_MSG_FUNCTION")
	private String updateMsgFunction;

	@Column(name = "DELETE_MSG_FUNCTION")
	private String deleteMsgFunction;

	@Column(name = "SEARCH_MSG_FUNCTION")
	private String searchMsgFunction;

	@Column(name = "VALIDATE_SERVICE_NAME")
	private String validateServiceName;

	@Column(name = "MAX_QUERY_COUNT")
	private Integer maxQueryCount;

	@Column(name = "CONFIG_CLASS_NAME")
	private String configClassName;

	@Column(name = "REFRESH_REF_DATA_NAME")
	private String refreshRefDataName;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@OneToMany(mappedBy = "pageConfig", fetch = FetchType.EAGER)
	@Fetch(FetchMode.JOIN)
	@Where(clause = "RECORD_STATUS='A'")
	private Set<DynamicComponent> panelComponents;

	@OneToMany(mappedBy = "pageConfig", fetch = FetchType.EAGER)
	@Fetch(FetchMode.JOIN)
	@Where(clause = "RECORD_STATUS='A'")
	private Set<DynamicTableColumn> tableColumns;

	public DynamicPageConfig() {
		super();
	}

	public DynamicPageConfig(String objid) {
		super();
		this.objid = objid;
	}

	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getPageName() {
		return pageName;
	}

	public void setPageName(String pageName) {
		this.pageName = pageName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getProcessType() {
		return processType;
	}

	public void setProcessType(String processType) {
		this.processType = processType;
	}

	public Set<DynamicComponent> getPanelComponents() {
		return panelComponents;
	}

	public void setPanelComponents(Set<DynamicComponent> panelComponents) {
		this.panelComponents = panelComponents;
	}

	public Set<DynamicTableColumn> getTableColumns() {
		return tableColumns;
	}

	public void setTableColumns(Set<DynamicTableColumn> tableColumns) {
		this.tableColumns = tableColumns;
	}

	public void addDefaultColumns() {
		List<DynamicTableColumn> tableColumnsList = new ArrayList<>();

		DynamicTableColumn selectColumn = new DynamicTableColumn(null, COLUMN_NAME_SELECT, "", 30, true, false, true, 0, 0, new DynamicComponent("CheckBox", 10, false, false));
		selectColumn.setObjid("selectObjid");
		tableColumnsList.add(selectColumn);
		DynamicTableColumn objidColumn = new DynamicTableColumn(null, COLUMN_NAME_OBJID, "objid", 80, false, false, false, 90, 0, new DynamicComponent("TextBox", 100, false, false));
		objidColumn.setObjid("objid");
		tableColumnsList.add(objidColumn);

		if (tableColumns != null)
			tableColumnsList.addAll(tableColumns);

		this.tableColumns = new LinkedHashSet<>(tableColumnsList);
	}

	public String getMsgFunctionType() {
		return msgFunctionType;
	}

	public void setMsgFunctionType(String msgFunctionType) {
		this.msgFunctionType = msgFunctionType;
	}

	public String getAddMsgFunction() {
		return addMsgFunction;
	}

	public void setAddMsgFunction(String addMsgFunction) {
		this.addMsgFunction = addMsgFunction;
	}

	public String getUpdateMsgFunction() {
		return updateMsgFunction;
	}

	public void setUpdateMsgFunction(String updateMsgFunction) {
		this.updateMsgFunction = updateMsgFunction;
	}

	public String getDeleteMsgFunction() {
		return deleteMsgFunction;
	}

	public void setDeleteMsgFunction(String deleteMsgFunction) {
		this.deleteMsgFunction = deleteMsgFunction;
	}

	public String getSearchMsgFunction() {
		return searchMsgFunction;
	}

	public void setSearchMsgFunction(String searchMsgFunction) {
		this.searchMsgFunction = searchMsgFunction;
	}

	public Integer getMaxQueryCount() {
		return (maxQueryCount == null ? Integer.valueOf("0") : maxQueryCount);
	}

	public void setMaxQueryCount(Integer maxQueryCount) {
		this.maxQueryCount = maxQueryCount;
	}

	public String getValidateServiceName() {
		return validateServiceName;
	}

	public void setValidateServiceName(String validateServiceName) {
		this.validateServiceName = validateServiceName;
	}

	public String getConfigClassName() {
		return configClassName;
	}

	public void setConfigClassName(String configClassName) {
		this.configClassName = configClassName;
	}

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String recordStatus) {
		this.recordStatus = recordStatus;
	}

	public String getRefreshRefDataName() {
		return refreshRefDataName;
	}

	public void setRefreshRefDataName(String refreshRefDataName) {
		this.refreshRefDataName = refreshRefDataName;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof DynamicPageConfig))
			return false;

		DynamicPageConfig castOther = (DynamicPageConfig) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	@Override
	public int compareTo(DynamicPageConfig o) {
		if (description == null)
			return (o == null || o.getDescription() == null) ? 0 : -1;

		if (o == null || o.getDescription() == null)
			return 1;

		return description.compareTo(o.getDescription());
	}
}