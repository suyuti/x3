package tr.com.mkk.ksp.common.menu.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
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

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "MKK_MENU")
@Where(clause = "RECORD_STATUS='A'")
public class MkkMenu implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[MKK_MENU] tablosundaki [MENU_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "MENU_STAT")
	private String status;

	@Column(name = "PARENT_OID")
	private String parentOID;

	@Column(name = "DOMAIN_OID")
	private String domainOID;

	@Column(name = "PARENT_SEQ_NO")
	private BigDecimal parentSequenceNo;

	@Column(name = "MENU_NAME")
	private String name;

	@Column(name = "PAGE_NAME")
	private String pageName;

	@Column(name = "MENU_SEQ_NO")
	private BigDecimal sequenceNo;

	@Column(name = "IMAGE_NAME")
	private String imageName;

	@Column(name = "COLOR_FG")
	private String colorFg;

	@Column(name = "FONT_PHRASE")
	private String fontPhrase;

	@Column(name = "MENU_KEY")
	private String menuKey;

	@Column(name = "MENU_LEVEL")
	private Integer menuLevel;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String string) {
		recordStatus = string;
	}

	/** full constructor */
	public MkkMenu(String status, String parentOID, String domainOID, BigDecimal parentSequenceNo, String name, String pageName,
	        BigDecimal sequenceNo, String imageName, String colorFg, String fontPhrase, String menuKey) {
		this.status = status;
		this.parentOID = parentOID;
		this.domainOID = domainOID;
		this.parentSequenceNo = parentSequenceNo;
		this.name = name;
		this.pageName = pageName;
		this.sequenceNo = sequenceNo;
		this.imageName = imageName;
		this.colorFg = colorFg;
		this.fontPhrase = fontPhrase;
		this.menuKey = menuKey;
	}

	/** default constructor */
	public MkkMenu() {
	}

	/** minimal constructor */
	public MkkMenu(String name) {
		this.name = name;
	}

	public String getObjid() {
		return this.objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getParentOID() {
		return this.parentOID;
	}

	public void setParentOID(String parentOID) {
		this.parentOID = parentOID;
	}

	public String getDomainOID() {
		return this.domainOID;
	}

	public void setDomainOID(String domainOID) {
		this.domainOID = domainOID;
	}

	public BigDecimal getParentSequenceNo() {
		return this.parentSequenceNo;
	}

	public void setParentSequenceNo(BigDecimal parentSequenceNo) {
		this.parentSequenceNo = parentSequenceNo;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPageName() {
		return this.pageName;
	}

	public void setPageName(String pageName) {
		this.pageName = pageName;
	}

	public BigDecimal getSequenceNo() {
		return this.sequenceNo;
	}

	public void setSequenceNo(BigDecimal sequenceNo) {
		this.sequenceNo = sequenceNo;
	}

	public String getImageName() {
		return this.imageName;
	}

	public void setImageName(String imageName) {
		this.imageName = imageName;
	}

	public String getColorFg() {
		return this.colorFg;
	}

	public void setColorFg(String colorFg) {
		this.colorFg = colorFg;
	}

	public String getFontPhrase() {
		return this.fontPhrase;
	}

	public void setFontPhrase(String fontPhrase) {
		this.fontPhrase = fontPhrase;
	}

	public String getMenuKey() {
		return this.menuKey;
	}

	public void setMenuKey(String menuKey) {
		this.menuKey = menuKey;
	}

	public Integer getMenuLevel() {
		return menuLevel;
	}

	public void setMenuLevel(Integer menuLevel) {
		this.menuLevel = menuLevel;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MkkMenu))
			return false;
		MkkMenu castOther = (MkkMenu) other;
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
