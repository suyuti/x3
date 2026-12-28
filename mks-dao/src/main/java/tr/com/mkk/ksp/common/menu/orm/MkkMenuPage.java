package tr.com.mkk.ksp.common.menu.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.StringUtils;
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
import tr.com.mkk.dao.cache.annotation.MksIndexedField;

@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "MKK_MENU_PAGES")
@Where(clause = "RECORD_STATUS='A'")
@MksCacheable(cacheName = "MenuPageCache")
public class MkkMenuPage implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[MKK_MENU_PAGES] tablosundaki [MENU_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "MENU_STAT")
	private String status;

	@Column(name = "MENU_NAME")
	@MksDisplayField(header = "Sayfa Açıklama")
	private String name;

	@Column(name = "PAGE_NAME")
	@MksIndexedField
	@MksDisplayField(header = "Sayfa Adı")
	private String pageName;

	@Column(name = "MENU_SEQ_NO")
	private BigDecimal sequenceNo;

	@Column(name = "IMAGE_NAME")
	private String imageName;

	@Column(name = "MENU_KEY")
	private String menuKey;

	@NotNull(message = "[MKK_MENU_PAGES] tablosundaki [MSG_TYPE] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_TYPE")
	@MksDisplayField(header = "Mesaj Türü")
	private String msgType;

	@NotNull(message = "[MKK_MENU_PAGES] tablosundaki [MSG_PURPOSE] kolonu zorunlu bir alandır.")
	@Column(name = "MSG_PURPOSE")
	@MksDisplayField(header = "Mesaj Fonksiyonu")
	private String msgPurpose;

	@Column(name = "HAS_AUTH")
	private String hasAuth;

	@Column(name = "RECORD_STATUS")
	private String recordStatus;

	@ManyToOne(optional = false)
	@Fetch(FetchMode.JOIN)
	@JoinColumn(name = "MKK_MENU_OID")
	private MkkMenu mkkMenu;
	
	@Column(name = "APPLICATION")
	private String application;

	public String getRecordStatus() {
		return recordStatus;
	}

	public void setRecordStatus(String string) {
		recordStatus = string;
	}

	/** full constructor */
	public MkkMenuPage(String status, String name, String pageName,
	        BigDecimal sequenceNo, String imageName, String menuKey, MkkMenu mkkMenu, String msgType, String msgPurpose) {
		this.status = status;
		this.name = name;
		this.pageName = pageName;
		this.sequenceNo = sequenceNo;
		this.imageName = imageName;
		this.menuKey = menuKey;
		this.mkkMenu = mkkMenu;
		this.msgType = msgType;
		this.msgPurpose = msgPurpose;
	}

	/** default constructor */
	public MkkMenuPage() {
	}

	/** minimal constructor */
	public MkkMenuPage(String name) {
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

	public String getMenuKey() {
		return this.menuKey;
	}

	public void setMenuKey(String menuKey) {
		this.menuKey = menuKey;
	}

	public MkkMenu getMkkMenu() {
		return mkkMenu;
	}

	public void setMkkMenu(MkkMenu mkkMenu) {
		this.mkkMenu = mkkMenu;
	}

	public String getMsgType() {
		return msgType;
	}

	public void setMsgType(String msgType) {
		this.msgType = msgType;
	}

	public String getMsgPurpose() {
		return msgPurpose;
	}

	public void setMsgPurpose(String msgPurpose) {
		this.msgPurpose = msgPurpose;
	}

	public String getHasAuth() {
		return hasAuth;
	}

	public void setHasAuth(String hasAuth) {
		this.hasAuth = hasAuth;
	}

	public boolean isAuth() {
		return StringUtils.equals(hasAuth, "1");
	}

	public String getApplication() {
		return application;
	}

	public void setApplication(String application) {
		this.application = application;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof MkkMenuPage))
			return false;
		MkkMenuPage castOther = (MkkMenuPage) other;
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