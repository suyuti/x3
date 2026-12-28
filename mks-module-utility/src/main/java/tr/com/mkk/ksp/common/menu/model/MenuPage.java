package tr.com.mkk.ksp.common.menu.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.GsonBuilder;

@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2024-05-16T09:40:48.082657240Z[GMT]")
public class MenuPage {

	@JsonProperty("menuName")
	private String menuName;
	
	@JsonProperty("pageName")
	private String pageName;
	
	@JsonProperty("sequenceNo")
	private int sequenceNo;
	
	public MenuPage() {
		super();
	}
	
	public MenuPage(String menuName, String pageName, int sequenceNo) {
		super();
		this.menuName = menuName;
		this.pageName = pageName;
		this.sequenceNo = sequenceNo;
	}

	public String getMenuName() {
		return menuName;
	}

	public void setMenuName(String menuName) {
		this.menuName = menuName;
	}

	public String getPageName() {
		return pageName;
	}

	public void setPageName(String pageName) {
		this.pageName = pageName;
	}

	public int getSequenceNo() {
		return sequenceNo;
	}

	public void setSequenceNo(int sequenceNo) {
		this.sequenceNo = sequenceNo;
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;

		MenuPage menuPage = (MenuPage) o;
		return Objects.equals(this.menuName, menuPage.menuName)
				&& Objects.equals(this.pageName, menuPage.pageName)
				&& this.sequenceNo == menuPage.sequenceNo;
	}

	@Override
	public int hashCode() {
		return Objects.hash(this.menuName, this.pageName, this.sequenceNo);
	}

	@Override
	public String toString() {
		return String.format("class %s:%n%s", this.getClass().getSimpleName(), new GsonBuilder().setPrettyPrinting().create().toJson(this));
	}
	
}