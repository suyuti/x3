package tr.com.mkk.ksp.common.process.orm;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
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
@Table(name = "AURORA_DYNAMIC_TABLE_COLUMNS")
@Where(clause = "RECORD_STATUS='A'")
public class DynamicTableColumn implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@Column(name = "COLUMN_NAME")
	private String columnName;

	@Column(name = "COLUMN_TITLE")
	private String columnTitle;

	@Column(name = "WIDTH")
	private Integer width;

	@Column(name = "IS_VISIBLE")
	private Boolean isVisible;

	@Column(name = "IS_SEARCH_FILTER")
	private Boolean isSearchFilter;

	@Column(name = "IS_EDITABLE")
	private Boolean isEditable;

	@Column(name = "ORDER_NO")
	private Integer orderNo;

	@Column(name = "SORT_STATE")
	private Integer sortState;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "CONFIG_OBJID")
	private DynamicPageConfig pageConfig;

	@ManyToOne
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "COMPS_OBJID")
	private DynamicComponent columnComponent;

	public DynamicTableColumn() {
		super();
	}

	public DynamicTableColumn(String objid) {
		super();
		this.objid = objid;
	}

	public DynamicTableColumn(DynamicPageConfig pageConfig, String columnName, String columnTitle, Integer width, Boolean isVisible,
	        Boolean isSearchFilter, Boolean isEditable, Integer orderNo, int sortState, DynamicComponent columnComponent) {
		super();
		this.pageConfig = pageConfig;
		this.columnName = columnName;
		this.columnTitle = columnTitle;
		this.width = width;
		this.isVisible = isVisible;
		this.isSearchFilter = isSearchFilter;
		this.isEditable = isEditable;
		this.orderNo = orderNo;
		this.sortState = sortState;
		this.columnComponent = columnComponent;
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

	public String getColumnName() {
		return columnName;
	}

	public void setColumnName(String columnName) {
		this.columnName = columnName;
	}

	public String getColumnTitle() {
		return columnTitle;
	}

	public void setColumnTitle(String columnTitle) {
		this.columnTitle = columnTitle;
	}

	public Integer getWidth() {
		return width;
	}

	public void setWidth(Integer width) {
		this.width = width;
	}

	public Boolean getIsVisible() {
		return isVisible;
	}

	public void setIsVisible(Boolean isVisible) {
		this.isVisible = isVisible;
	}

	public Boolean getIsSearchFilter() {
		return isSearchFilter;
	}

	public void setIsSearchFilter(Boolean isSearchFilter) {
		this.isSearchFilter = isSearchFilter;
	}

	public Boolean getIsEditable() {
		return isEditable;
	}

	public void setIsEditable(Boolean isEditable) {
		this.isEditable = isEditable;
	}

	public Integer getOrderNo() {
		return orderNo;
	}

	public void setOrderNo(Integer orderNo) {
		this.orderNo = orderNo;
	}

	public int getSortState() {
		return sortState;
	}

	public void setSortState(int sortState) {
		this.sortState = sortState;
	}

	public DynamicComponent getColumnComponent() {
		return columnComponent;
	}

	public void setColumnComponent(DynamicComponent columnComponent) {
		this.columnComponent = columnComponent;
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
		if (!(other instanceof DynamicTableColumn))
			return false;

		DynamicTableColumn castOther = (DynamicTableColumn) other;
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