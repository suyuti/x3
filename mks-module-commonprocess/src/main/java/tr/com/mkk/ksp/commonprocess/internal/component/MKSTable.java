package tr.com.mkk.ksp.commonprocess.internal.component;

import java.util.List;

import tr.com.mkk.ksp.commonprocess.internal.enums.MKSComponentType;

public class MKSTable extends MKSComponent {

	private List<MKSTableColumn> columnList;

	public MKSTable(String id, String bounds, List<MKSTableColumn> columnList) {
		super(MKSComponentType.DynamicTable, id, bounds, null);
		this.columnList = columnList;
	}

	public List<MKSTableColumn> getColumnList() {
		return columnList;
	}

	public void setColumnList(List<MKSTableColumn> columnList) {
		this.columnList = columnList;
	}

}