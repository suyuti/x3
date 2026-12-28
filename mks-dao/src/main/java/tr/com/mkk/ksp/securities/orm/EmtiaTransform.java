package tr.com.mkk.ksp.securities.orm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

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
@Table(name = "EMTIA_TRANSFORMS")
@Where(clause = "RECORD_STATUS='A'")
public class EmtiaTransform implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[EMTIA_TRANSFORMS] tablosundaki [ORDER_ID] kolonu zorunlu bir alandır.")
	@Column(name = "ORDER_ID")
	private BigDecimal orderId;

	@NotNull(message = "[EMTIA_TRANSFORMS] tablosundaki [REQUEST_DATE] kolonu zorunlu bir alandır.")
	@Column(name = "REQUEST_DATE")
	private Date requestDate;

	@NotNull(message = "[EMTIA_TRANSFORMS] tablosundaki [MBR_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "MBR_ID_OID")
	private String mbrIdOid;

	@NotNull(message = "[EMTIA_TRANSFORMS] tablosundaki [CSD_ACC_ID_OID] kolonu zorunlu bir alandır.")
	@Column(name = "CSD_ACC_ID_OID")
	private String csdAccIdOid;

	@NotNull(message = "[EMTIA_TRANSFORMS] tablosundaki [SUB_ACC_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "SUB_ACC_CODE_OID")
	private String subAccCodeOid;
	
	@NotNull(message = "[EMTIA_TRANSFORMS] tablosundaki [ISIN_MIC_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ISIN_MIC_OID")
	private String isinMicOid;
	
	@NotNull(message = "[EMTIA_TRANSFORMS] tablosundaki [ADD_DEF_CODE_OID] kolonu zorunlu bir alandır.")
	@Column(name = "ADD_DEF_CODE_OID")
	private String addDefCodeOid;
	
	@NotNull(message = "[EMTIA_TRANSFORMS] tablosundaki [REQUEST_AMOUNT] kolonu zorunlu bir alandır.")
	@Column(name = "REQUEST_AMOUNT")
	private BigDecimal requestAmount;
	
	@NotNull(message = "[EMTIA_TRANSFORMS] tablosundaki [DELIVERY_METHOD] kolonu zorunlu bir alandır.")
	@Column(name = "DELIVERY_METHOD")
	private String deliveryMethod;
	
	@NotNull(message = "[EMTIA_TRANSFORMS] tablosundaki [OP_STAT] kolonu zorunlu bir alandır.")
	@Column(name = "OP_STAT")
	private String opStat;
	
	@Column(name = "COMMENTARY")
	private String commentary;

	@Column(name = "REGISTRY_NO_OID")
	private String registryNoOid;
	
	@Column(name = "FIRST_NAME")
	private String firstName;
	
	@Column(name = "LAST_NAME")
	private String lastName;
	
	@Column(name = "TITLE")
	private String title;
	
	@Column(name = "ID_NO")
	private String idNo;
	
	@Column(name = "MOBILE")
	private String mobile;
	
	@Column(name = "EMAIL")
	private String email;
	
	@Column(name = "ADDRESS")
	private String address;
	
	@Column(name = "COUNTY_CODE_OID")
	private String countyCodeOid;
	
	@Column(name = "CITY_CODE_OID")
	private String cityCodeOid;
	
	@Column(name = "COUNTRY_CODE_OID")
	private String countryCodeOid;
	
	@Column(name = "INST_OID")
	private String instOid;
	
	@Column(name = "CANCEL_INST_OID")
	private String cancelInstOid;
	
	public String getObjid() {
		return objid;
	}

	public void setObjid(String objid) {
		this.objid = objid;
	}

	public BigDecimal getOrderId() {
		return orderId;
	}

	public void setOrderId(BigDecimal orderId) {
		this.orderId = orderId;
	}

	public Date getRequestDate() {
		return requestDate;
	}

	public void setRequestDate(Date requestDate) {
		this.requestDate = requestDate;
	}

	public String getMbrIdOid() {
		return mbrIdOid;
	}

	public void setMbrIdOid(String mbrIdOid) {
		this.mbrIdOid = mbrIdOid;
	}

	public String getCsdAccIdOid() {
		return csdAccIdOid;
	}

	public void setCsdAccIdOid(String csdAccIdOid) {
		this.csdAccIdOid = csdAccIdOid;
	}

	public String getSubAccCodeOid() {
		return subAccCodeOid;
	}

	public void setSubAccCodeOid(String subAccCodeOid) {
		this.subAccCodeOid = subAccCodeOid;
	}

	public String getIsinMicOid() {
		return isinMicOid;
	}

	public void setIsinMicOid(String isinMicOid) {
		this.isinMicOid = isinMicOid;
	}

	public String getAddDefCodeOid() {
		return addDefCodeOid;
	}

	public void setAddDefCodeOid(String addDefCodeOid) {
		this.addDefCodeOid = addDefCodeOid;
	}

	public BigDecimal getRequestAmount() {
		return requestAmount;
	}

	public void setRequestAmount(BigDecimal requestAmount) {
		this.requestAmount = requestAmount;
	}

	public String getDeliveryMethod() {
		return deliveryMethod;
	}

	public void setDeliveryMethod(String deliveryMethod) {
		this.deliveryMethod = deliveryMethod;
	}

	public String getOpStat() {
		return opStat;
	}

	public void setOpStat(String opStat) {
		this.opStat = opStat;
	}

	public String getCommentary() {
		return commentary;
	}

	public void setCommentary(String commentary) {
		this.commentary = commentary;
	}

	public String getRegistryNoOid() {
		return registryNoOid;
	}

	public void setRegistryNoOid(String registryNoOid) {
		this.registryNoOid = registryNoOid;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getIdNo() {
		return idNo;
	}

	public void setIdNo(String idNo) {
		this.idNo = idNo;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getCountyCodeOid() {
		return countyCodeOid;
	}

	public void setCountyCodeOid(String countyCodeOid) {
		this.countyCodeOid = countyCodeOid;
	}

	public String getCityCodeOid() {
		return cityCodeOid;
	}

	public void setCityCodeOid(String cityCodeOid) {
		this.cityCodeOid = cityCodeOid;
	}

	public String getCountryCodeOid() {
		return countryCodeOid;
	}

	public void setCountryCodeOid(String countryCodeOid) {
		this.countryCodeOid = countryCodeOid;
	}

	public String getInstOid() {
		return instOid;
	}

	public void setInstOid(String instOid) {
		this.instOid = instOid;
	}

	public String getCancelInstOid() {
		return cancelInstOid;
	}

	public void setCancelInstOid(String cancelInstOid) {
		this.cancelInstOid = cancelInstOid;
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof EmtiaTransform))
			return false;
		
		EmtiaTransform castOther = (EmtiaTransform) other;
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