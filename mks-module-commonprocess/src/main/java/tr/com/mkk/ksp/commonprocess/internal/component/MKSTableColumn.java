package tr.com.mkk.ksp.commonprocess.internal.component;

public class MKSTableColumn {

	private String identifier;
	private String columnTitle;
	private int titleAlignment;
	private Boolean visible;
	private Boolean editable;
	private Boolean searchFilter;
	private int width;
	private int sortState;
	private MKSComponent columnAdapter;

	public MKSTableColumn(String identifier, String columnTitle, int titleAlignment, Boolean visible, Boolean editable, Boolean searchFilter, int width,
			int sortState, MKSComponent columnAdapter) {
		super();
		this.identifier = identifier;
		this.columnTitle = columnTitle;
		this.titleAlignment = titleAlignment;
		this.visible = visible;
		this.editable = editable;
		this.searchFilter = searchFilter;
		this.width = width;
		this.setSortState(sortState);
		this.columnAdapter = columnAdapter;
	}

	public String getIdentifier() {
		return identifier;
	}

	public void setIdentifier(String identifier) {
		this.identifier = identifier;
	}

	public String getColumnTitle() {
		return columnTitle;
	}

	public void setColumnTitle(String columnTitle) {
		this.columnTitle = columnTitle;
	}

	public int getTitleAlignment() {
		return titleAlignment;
	}

	public void setTitleAlignment(int titleAlignment) {
		this.titleAlignment = titleAlignment;
	}

	public Boolean isVisible() {
		return visible;
	}

	public void setVisible(Boolean visible) {
		this.visible = visible;
	}

	public Boolean isEditable() {
		return editable;
	}

	public void setEditable(Boolean editable) {
		this.editable = editable;
	}

	public Boolean isSearchFilter() {
		return searchFilter;
	}

	public void setSearchFilter(Boolean searchFilter) {
		this.searchFilter = searchFilter;
	}

	public int getWidth() {
		return width;
	}

	public void setWidth(int width) {
		this.width = width;
	}

	public MKSComponent getColumnAdapter() {
		return columnAdapter;
	}

	public void setColumnAdapter(MKSComponent columnAdapter) {
		this.columnAdapter = columnAdapter;
	}

	public int getSortState() {
		return sortState;
	}

	public void setSortState(int sortState) {
		this.sortState = sortState;
	}
}