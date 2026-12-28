package tr.com.mkk.ksp.accesscontrol.orm;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Convert;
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

import tr.com.mkk.dao.hibernate.converter.DateStringConverter;

/**
 * @author Hibernate CodeGenerator
 */
@Entity
@DynamicUpdate
@DynamicInsert
@Table(name = "INV_ACCOUNT_STAT")
@Where(clause = "RECORD_STATUS='A'")
public class InvHesapDurum implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * @return Returns the accNo.
	 */
	public String getAccNo() {
		return accNo;
	}

	/**
	 * @param accNo The accNo to set.
	 */
	public void setAccNo(String accNo) {
		this.accNo = accNo;
	}

	/**
	 * @return Returns the addDefCode.
	 */
	public String getAddDefCode() {
		return addDefCode;
	}

	/**
	 * @param addDefCode The addDefCode to set.
	 */
	public void setAddDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
	}

	/**
	 * @return Returns the address1.
	 */
	public String getAddress1() {
		return address1;
	}

	/**
	 * @param address1 The address1 to set.
	 */
	public void setAddress1(String address1) {
		this.address1 = address1;
	}

	/**
	 * @return Returns the address2.
	 */
	public String getAddress2() {
		return address2;
	}

	/**
	 * @param address2 The address2 to set.
	 */
	public void setAddress2(String address2) {
		this.address2 = address2;
	}

	/**
	 * @return Returns the address3.
	 */
	public String getAddress3() {
		return address3;
	}

	/**
	 * @param address3 The address3 to set.
	 */
	public void setAddress3(String address3) {
		this.address3 = address3;
	}

	/**
	 * @return Returns the arrivalDate.
	 */
	public String getArrivalDate() {
		return arrivalDate;
	}

	/**
	 * @param arrivalDate The arrivalDate to set.
	 */
	public void setArrivalDate(String arrivalDate) {
		this.arrivalDate = arrivalDate;
	}

	/**
	 * @return Returns the arrivalStat.
	 */
	public String getArrivalStat() {
		return arrivalStat;
	}

	/**
	 * @param arrivalStat The arrivalStat to set.
	 */
	public void setArrivalStat(String arrivalStat) {
		this.arrivalStat = arrivalStat;
	}

	/**
	 * @return Returns the balance.
	 */
	public BigDecimal getBalance() {
		return balance;
	}

	/**
	 * @param balance The balance to set.
	 */
	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	/**
	 * @return Returns the cityDesc.
	 */
	public String getCityDesc() {
		return cityDesc;
	}

	/**
	 * @param cityDesc The cityDesc to set.
	 */
	public void setCityDesc(String cityDesc) {
		this.cityDesc = cityDesc;
	}

	/**
	 * @return Returns the cityName.
	 */
	public String getCityName() {
		return cityName;
	}

	/**
	 * @param cityName The cityName to set.
	 */
	public void setCityName(String cityName) {
		this.cityName = cityName;
	}

	/**
	 * @return Returns the countyCode.
	 */
	public String getCountyDesc() {
		return countyDesc;
	}

	/**
	 * @param countyCode The countyCode to set.
	 */
	public void setCountyDesc(String countyDesc) {
		this.countyDesc = countyDesc;
	}

	/**
	 * @return Returns the district.
	 */
	public String getDistrict() {
		return district;
	}

	/**
	 * @param district The district to set.
	 */
	public void setDistrict(String district) {
		this.district = district;
	}

	/**
	 * @return Returns the exchCode.
	 */
	public String getExchCode() {
		return exchCode;
	}

	/**
	 * @param exchCode The exchCode to set.
	 */
	public void setExchCode(String exchCode) {
		this.exchCode = exchCode;
	}

	/**
	 * @return Returns the firstName.
	 */
	public String getFirstName() {
		return firstName;
	}

	/**
	 * @param firstName The firstName to set.
	 */
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	/**
	 * @return Returns the groupCode.
	 */
	public String getGroupCode() {
		return groupCode;
	}

	/**
	 * @param groupCode The groupCode to set.
	 */
	public void setGroupCode(String groupCode) {
		this.groupCode = groupCode;
	}

	/**
	 * @return Returns the invOid.
	 */
	public String getInvOid() {
		return invOid;
	}

	/**
	 * @param invOid The invOid to set.
	 */
	public void setInvOid(String invOid) {
		this.invOid = invOid;
	}

	/**
	 * @return Returns the isin.
	 */
	public String getIsin() {
		return isin;
	}

	/**
	 * @param isin The isin to set.
	 */
	public void setIsin(String isin) {
		this.isin = isin;
	}

	/**
	 * @return Returns the jointAcc.
	 */
	public String getJointAcc() {
		return jointAcc;
	}

	/**
	 * @param jointAcc The jointAcc to set.
	 */
	public void setJointAcc(String jointAcc) {
		this.jointAcc = jointAcc;
	}

	/**
	 * @return Returns the lastName.
	 */
	public String getLastName() {
		return lastName;
	}

	/**
	 * @param lastName The lastName to set.
	 */
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	/**
	 * @return Returns the mbrId.
	 */
	public String getMbrId() {
		return mbrId;
	}

	/**
	 * @param mbrId The mbrId to set.
	 */
	public void setMbrId(String mbrId) {
		this.mbrId = mbrId;
	}

	/**
	 * @return Returns the objid.
	 */
	public String getObjid() {
		return objid;
	}

	/**
	 * @param objid The objid to set.
	 */
	public void setObjid(String objid) {
		this.objid = objid;
	}

	/**
	 * @return Returns the partnerPct.
	 */
	public BigDecimal getPartnerPct() {
		return partnerPct;
	}

	/**
	 * @param partnerPct The partnerPct to set.
	 */
	public void setPartnerPct(BigDecimal partnerPct) {
		this.partnerPct = partnerPct;
	}

	/**
	 * @return Returns the postalBarcode.
	 */
	public String getPostalBarcode() {
		return postalBarcode;
	}

	/**
	 * @param postalBarcode The postalBarcode to set.
	 */
	public void setPostalBarcode(String postalBarcode) {
		this.postalBarcode = postalBarcode;
	}

	/**
	 * @return Returns the postalCode.
	 */
	public String getPostalCode() {
		return postalCode;
	}

	/**
	 * @param postalCode The postalCode to set.
	 */
	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}

	/**
	 * @return Returns the printDate.
	 */
	public String getPrintDate() {
		return printDate;
	}

	/**
	 * @param printDate The printDate to set.
	 */
	public void setPrintDate(String printDate) {
		this.printDate = printDate;
	}

	/**
	 * @return Returns the printStat.
	 */
	public String getPrintStat() {
		return printStat;
	}

	/**
	 * @param printStat The printStat to set.
	 */
	public void setPrintStat(String printStat) {
		this.printStat = printStat;
	}

	/**
	 * @return Returns the province.
	 */
	public String getProvince() {
		return province;
	}

	/**
	 * @param province The province to set.
	 */
	public void setProvince(String province) {
		this.province = province;
	}

	/**
	 * @return Returns the recordStatus.
	 */
	public String getSecTypeCode() {
		return secTypeCode;
	}

	/**
	 * @param recordStatus The recordStatus to set.
	 */
	public void setSecTypeCode(String secTypeCode) {
		this.secTypeCode = secTypeCode;
	}

	/**
	 * @return Returns the regNo.
	 */
	public int getRegNo() {
		return regNo;
	}

	/**
	 * @param regNo The regNo to set.
	 */
	public void setRegNo(int regNo) {
		this.regNo = regNo;
	}

	/**
	 * @return Returns the sendDate.
	 */
	public String getSendDate() {
		return sendDate;
	}

	/**
	 * @param sendDate The sendDate to set.
	 */
	public void setSendDate(String sendDate) {
		this.sendDate = sendDate;
	}

	/**
	 * @return Returns the sendStat.
	 */
	public String getSendStat() {
		return sendStat;
	}

	/**
	 * @param sendStat The sendStat to set.
	 */
	public void setSendStat(String sendStat) {
		this.sendStat = sendStat;
	}

	/**
	 * @return Returns the subAccCode.
	 */
	public String getSubAccCode() {
		return subAccCode;
	}

	/**
	 * @param subAccCode The subAccCode to set.
	 */
	public void setSubAccCode(String subAccCode) {
		this.subAccCode = subAccCode;
	}

	/**
	 * @return Returns the title.
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * @param title The title to set.
	 */
	public void setTitle(String title) {
		this.title = title;
	}

	/**
	 * @return Returns the ward.
	 */
	public String getWard() {
		return ward;
	}

	/**
	 * @param ward The ward to set.
	 */
	public void setWard(String ward) {
		this.ward = ward;
	}

	@Id
	@GeneratedValue(generator = "mks-generator")
	@GenericGenerator(name = "mks-generator", strategy = "tr.com.mkk.dao.util.HibernateUUIDGenerator")
	private String objid;

	@NotNull(message = "[INV_ACCOUNT_STAT] tablosundaki [INV_REG_OID] kolonu zorunlu bir alandır.")
	@Column(name = "INV_REG_OID")
	private String invOid;

	@NotNull(message = "[INV_ACCOUNT_STAT] tablosundaki [INV_REG_NO] kolonu zorunlu bir alandır.")
	@Column(name = "INV_REG_NO")
	private int regNo;

	@Column(name = "MBR_ID")
	private String mbrId;

	@Column(name = "ACC_NO")
	private String accNo;

	@Column(name = "JOINT_ACC")
	private String jointAcc;

	@Column(name = "PARTNER_PCT")
	private BigDecimal partnerPct;

	@Column(name = "ISIN")
	private String isin;

	@Column(name = "ADD_DEF_CODE")
	private String addDefCode;

	@Column(name = "EXCH_CODE")
	private String exchCode;

	@Column(name = "GROUP_CODE")
	private String groupCode;

	@Column(name = "SUB_ACC_CODE")
	private String subAccCode;

	@Column(name = "BALANCE")
	private BigDecimal balance;

	@Column(name = "PRINT_DATE")
	@Convert(converter = DateStringConverter.class)
	private String printDate;

	@Column(name = "PRINT_STAT")
	private String printStat;

	@Column(name = "SEND_DATE")
	@Convert(converter = DateStringConverter.class)
	private String sendDate;

	@Column(name = "SEND_STAT")
	private String sendStat;

	@Column(name = "ARRIVAL_DATE")
	@Convert(converter = DateStringConverter.class)
	private String arrivalDate;

	@Column(name = "ARRIVAL_STAT")
	private String arrivalStat;

	@Column(name = "POSTAL_BARCODE")
	private String postalBarcode;

	@Column(name = "FIRST_NAME")
	private String firstName;

	@Column(name = "LAST_NAME")
	private String lastName;

	@Column(name = "TITLE")
	private String title;

	@Column(name = "ADDRESS1")
	private String address1;

	@Column(name = "ADDRESS2")
	private String address2;

	@Column(name = "ADDRESS3")
	private String address3;

	@Column(name = "WARD")
	private String ward;

	@Column(name = "DISTRICT")
	private String district;

	@Column(name = "PROVINCE")
	private String province;

	@Column(name = "POSTAL_CODE")
	private String postalCode;

	@Column(name = "COUNTY_DESC")
	private String countyDesc;

	@Column(name = "CITY_NAME")
	private String cityName;

	@Column(name = "CITY_DESC")
	private String cityDesc;

	@Column(name = "SEC_TYPE_CODE")
	private String secTypeCode;

	@Column(name = "ACC_OP_STAT")
	private String accOpStat;

	/** default constructor */
	public InvHesapDurum() {
	}

	public String toString() {
		return new ToStringBuilder(this)
		        .append("objid", getObjid())
		        .toString();
	}

	public boolean equals(Object other) {
		if (!(other instanceof InvHesapDurum))
			return false;
		InvHesapDurum castOther = (InvHesapDurum) other;
		return new EqualsBuilder()
		        .append(this.getObjid(), castOther.getObjid())
		        .isEquals();
	}

	public int hashCode() {
		return new HashCodeBuilder()
		        .append(getObjid())
		        .toHashCode();
	}

	public String getAccOpStat() {
		return accOpStat;
	}

	public void setAccOpStat(String accOpStat) {
		this.accOpStat = accOpStat;
	}

}
