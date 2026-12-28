package tr.com.mkk.ksp.common.menu.model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.GsonBuilder;

@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2024-05-16T09:40:48.082657240Z[GMT]")
public class MenuItem {

	@JsonProperty("menuName")
	private String menuName;
	
	@JsonProperty("menuKey")
	private String menuKey;
	
	@JsonProperty("menuPages")
    private List<MenuPage> menuPages;
	
	@JsonProperty("subMenuItems")
    private List<MenuItem> subMenuItems;
	
	@JsonProperty("sequenceNo")
    private int sequenceNo;
	
	public MenuItem(){
		this.menuPages    = new ArrayList<>();
        this.subMenuItems = new ArrayList<>();
	}
	
	public MenuItem(String menuName, String menuKey, int sequenceNo){
        super();
        this.menuName     = menuName;
        this.menuKey      = menuKey;
        this.sequenceNo   = sequenceNo;
        this.menuPages    = new ArrayList<>();
        this.subMenuItems = new ArrayList<>();
    }
	
    public String getMenuName() {
		return menuName;
	}

	public void setMenuName(String menuName) {
		this.menuName = menuName;
	}

	public String getMenuKey() {
		return menuKey;
	}

	public void setMenuKey(String menuKey) {
		this.menuKey = menuKey;
	}

	public List<MenuPage> getMenuPages() {
		return menuPages;
	}

	public void setMenuPages(List<MenuPage> menuPages) {
		this.menuPages = menuPages;
	}

	public List<MenuItem> getSubMenuItems() {
		return subMenuItems;
	}

	public void setSubMenuItems(List<MenuItem> subMenuItems) {
		this.subMenuItems = subMenuItems;
	}

	public int getSequenceNo() {
		return sequenceNo;
	}

	public void setSequenceNo(int sequenceNo) {
		this.sequenceNo = sequenceNo;
	}

    public void addMenuPage(MenuPage menuPage) {
        this.menuPages.add(menuPage);
    }

    public void addSubMenuItem(MenuItem menuItem) {
        this.subMenuItems.add(menuItem);
    }

    public void sortSubMenuItems() {
        this.subMenuItems = subMenuItems.stream()
                .sorted(Comparator.comparingInt(MenuItem::getSequenceNo))
                .collect(Collectors.toList());
    }
    
    @Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;

		MenuItem menuItem = (MenuItem) o;
		return Objects.equals(this.menuName, menuItem.menuName)
				&& Objects.equals(this.menuKey, menuItem.menuKey)
				&& Objects.equals(this.menuPages, menuItem.menuPages)
				&& Objects.equals(this.subMenuItems, menuItem.subMenuItems)
				&& this.sequenceNo == menuItem.sequenceNo;
	}

	@Override
	public int hashCode() {
		return Objects.hash(this.menuName, this.menuKey, this.menuPages, this.subMenuItems, this.sequenceNo);
	}

	@Override
	public String toString() {
		return String.format("class %s:%n%s", this.getClass().getSimpleName(), new GsonBuilder().setPrettyPrinting().create().toJson(this));
	}

}