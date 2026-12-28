package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class IsinDetailInfoItem {

	@JsonProperty("isin")
	private String isin = null;

	@JsonProperty("isinDescription")
	private String isinDescription = null;

	@JsonProperty("creationDate")
	private String creationDate = null;

	@JsonProperty("secTypeCode")
	private String secTypeCode = null;

	@JsonProperty("ecommodityClass")
	private String ecommodityClass = null;

	@JsonProperty("ecommodityGroup")
	private String ecommodityGroup = null;

	@JsonProperty("ecommoditySubgroup")
	private String ecommoditySubgroup = null;

	@JsonProperty("lastDepositDate")
	private String lastDepositDate = null;

	@JsonProperty("harverstDate")
	private String harverstDate = null;

	@JsonProperty("exchangeCode")
	private String exchangeCode = null;

	@JsonProperty("origin")
	private String origin = null;

	@JsonProperty("ldMemberId")
	private String ldMemberId = null;

	@JsonProperty("licenceNumber")
	private String licenceNumber = null;

	@JsonProperty("branchCode")
	private String branchCode = null;

	@JsonProperty("ministryBranchCode")
	private String ministryBranchCode = null;

	@JsonProperty("hasBalance")
	private String hasBalance = null;

	@JsonProperty("netStock")
	private String netStock = null;

	@JsonProperty("ecomodityType")
	private String ecomodityType = null;

	@JsonProperty("ecomodityUnit")
	private String ecomodityUnit = null;
		
	@JsonProperty("firstIssueDate")
	private String firstIssueDate = null;
	
	@JsonProperty("branchStockList")
	private List<BranchStock> branchStockList = null;

	/**
	 * Get isin
	 * 
	 * @return isin
	 **/
	@JsonProperty("isin")
	@Schema(description = "")
	public String getIsin() {
		return isin;
	}

	/**
	 * Get isinDescription
	 * 
	 * @return isinDescription
	 **/
	@JsonProperty("isinDescription")
	@Schema(description = "")
	public String getIsinDescription() {
		return isinDescription;
	}

	/**
	 * YYYYMMDD HHMMSS formatında
	 * 
	 * @return creationDate
	 **/
	@JsonProperty("creationDate")
	@Schema(description = "YYYYMMDD HHMMSS formatında")
	public String getCreationDate() {
		return creationDate;
	}

	/**
	 * Get secTypeCode
	 * 
	 * @return secTypeCode
	 **/
	@JsonProperty("secTypeCode")
	@Schema(description = "")
	public String getSecTypeCode() {
		return secTypeCode;
	}

	/**
	 * Get ecommodityClass
	 * 
	 * @return ecommodityClass
	 **/
	@JsonProperty("ecommodityClass")
	@Schema(description = "")
	public String getEcommodityClass() {
		return ecommodityClass;
	}

	/**
	 * Get ecommodityGroup
	 * 
	 * @return ecommodityGroup
	 **/
	@JsonProperty("ecommodityGroup")
	@Schema(description = "")
	public String getEcommodityGroup() {
		return ecommodityGroup;
	}

	/**
	 * Get ecommoditySubgroup
	 * 
	 * @return ecommoditySubgroup
	 **/
	@JsonProperty("ecommoditySubgroup")
	@Schema(description = "")
	public String getEcommoditySubgroup() {
		return ecommoditySubgroup;
	}

	/**
	 * Get lastDepositDate
	 * 
	 * @return lastDepositDate
	 **/
	@JsonProperty("lastDepositDate")
	@Schema(description = "")
	public String getLastDepositDate() {
		return lastDepositDate;
	}

	/**
	 * Get harverstDate
	 * 
	 * @return harverstDate
	 **/
	@JsonProperty("harverstDate")
	@Schema(description = "")
	public String getHarverstDate() {
		return harverstDate;
	}

	/**
	 * Get exchangeCode
	 * 
	 * @return exchangeCode
	 **/
	@JsonProperty("exchangeCode")
	@Schema(description = "")
	public String getExchangeCode() {
		return exchangeCode;
	}

	/**
	 * Y: Yerli, I: İthal
	 * 
	 * @return origin
	 **/
	@JsonProperty("origin")
	@Schema(description = "Y: Yerli, I: İthal")
	public String getOrigin() {
		return origin;
	}

	/**
	 * Get licenceNumber
	 * 
	 * @return licenceNumber
	 **/
	@JsonProperty("licenceNumber")
	@Schema(description = "")
	public String getLicenceNumber() {
		return licenceNumber;
	}

	/**
	 * Get ldMemberId
	 *
	 * @return ldMemberId
	 **/
	@JsonProperty("ldMemberId")
	@Schema(description = "")
	public String getLdMemberId() {
		return ldMemberId;
	}

	/**
	 * Get branchCode
	 * 
	 * @return branchCode
	 **/
	@JsonProperty("branchCode")
	@Schema(description = "")
	public String getBranchCode() {
		return branchCode;
	}

	/**
	 * Get ministryBranchCode
	 *
	 * @return ministryBranchCode
	 **/
	@JsonProperty("ministryBranchCode")
	@Schema(description = "")
	public String getMinistryBranchCode() {
		return ministryBranchCode;
	}
	
	/**
	 * Get hasBalance
	 * 
	 * @return hasBalance
	 **/
	@JsonProperty("hasBalance")
	@Schema(description = "")
	public String getHasBalance() {
		return hasBalance;
	}

	/**
	 * Get netStock
	 * 
	 * @return netStock
	 **/
	@JsonProperty("netStock")
	@Schema(description = "")
	public String getNetStock() {
		return netStock;
	}

	/**
	 * Get ecomodityType
	 * 
	 * @return ecomodityType
	 **/
	@JsonProperty("ecomodityType")
	@Schema(description = "")
	public String getEcomodityType() {
		return ecomodityType;
	}

	/**
	 * Get ecomodityUnit
	 * 
	 * @return ecomodityUnit
	 **/
	@JsonProperty("ecomodityUnit")
	@Schema(description = "")
	public String getEcomodityUnit() {
		return ecomodityUnit;
	}
	
	/**
	 * Get firstIssueDate
	 * 
	 * @return firstIssueDate
	 **/
	@JsonProperty("firstIssueDate")
	@Schema(description = "")
	public String getFirstIssueDate() {
		return firstIssueDate;
	}
	
	
	/**
	 * Get branchStockList
	 * 
	 * @return branchStockList
	 **/
	@JsonProperty("branchStockList")
	@Schema(description = "")
	public List<BranchStock> getBranchStockList() {
		return branchStockList;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public void setIsinDescription(String isinDescription) {
		this.isinDescription = isinDescription;
	}

	public void setCreationDate(String creationDate) {
		this.creationDate = creationDate;
	}

	public void setSecTypeCode(String secTypeCode) {
		this.secTypeCode = secTypeCode;
	}

	public void setEcommodityClass(String ecommodityClass) {
		this.ecommodityClass = ecommodityClass;
	}

	public void setEcommodityGroup(String ecommodityGroup) {
		this.ecommodityGroup = ecommodityGroup;
	}

	public void setEcommoditySubgroup(String ecommoditySubgroup) {
		this.ecommoditySubgroup = ecommoditySubgroup;
	}

	public void setLastDepositDate(String lastDepositDate) {
		this.lastDepositDate = lastDepositDate;
	}

	public void setHarverstDate(String harverstDate) {
		this.harverstDate = harverstDate;
	}

	public void setExchangeCode(String exchangeCode) {
		this.exchangeCode = exchangeCode;
	}

	public void setOrigin(String origin) {
		this.origin = origin;
	}

	public void setLdMemberId(String ldMemberId) {
		this.ldMemberId = ldMemberId;
	}

	public void setLicenceNumber(String licenceNumber) {
		this.licenceNumber = licenceNumber;
	}

	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	public void setMinistryBranchCode(String ministryBranchCode) {
		this.ministryBranchCode = ministryBranchCode;
	}

	public void setHasBalance(String hasBalance) {
		this.hasBalance = hasBalance;
	}

	public void setNetStock(String netStock) {
		this.netStock = netStock;
	}

	public void setEcomodityType(String ecomodityType) {
		this.ecomodityType = ecomodityType;
	}

	public void setEcomodityUnit(String ecomodityUnit) {
		this.ecomodityUnit = ecomodityUnit;
	}
	
	public void setFirstIssueDate(String firstIssueDate) {
		this.firstIssueDate = firstIssueDate;
	}
	
	public void setBranchStockList(List<BranchStock> branchStockList) {
		this.branchStockList = branchStockList;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;
		IsinDetailInfoItem isinDetailInfoItem = (IsinDetailInfoItem) o;
		return Objects.equals(this.isin, isinDetailInfoItem.isin)
				&& Objects.equals(this.isinDescription, isinDetailInfoItem.isinDescription)
				&& Objects.equals(this.creationDate, isinDetailInfoItem.creationDate)
				&& Objects.equals(this.secTypeCode, isinDetailInfoItem.secTypeCode)
				&& Objects.equals(this.ecommodityClass, isinDetailInfoItem.ecommodityClass)
				&& Objects.equals(this.ecommodityGroup, isinDetailInfoItem.ecommodityGroup)
				&& Objects.equals(this.ecommoditySubgroup, isinDetailInfoItem.ecommoditySubgroup)
				&& Objects.equals(this.lastDepositDate, isinDetailInfoItem.lastDepositDate)
				&& Objects.equals(this.harverstDate, isinDetailInfoItem.harverstDate)
				&& Objects.equals(this.exchangeCode, isinDetailInfoItem.exchangeCode)
				&& Objects.equals(this.origin, isinDetailInfoItem.origin)
				&& Objects.equals(this.ldMemberId, isinDetailInfoItem.ldMemberId)
				&& Objects.equals(this.licenceNumber, isinDetailInfoItem.licenceNumber)
				&& Objects.equals(this.branchCode, isinDetailInfoItem.branchCode)
				&& Objects.equals(this.ministryBranchCode, isinDetailInfoItem.ministryBranchCode)
				&& Objects.equals(this.hasBalance, isinDetailInfoItem.hasBalance)
				&& Objects.equals(this.netStock, isinDetailInfoItem.netStock)
				&& Objects.equals(this.ecomodityType, isinDetailInfoItem.ecomodityType)
				&& Objects.equals(this.ecomodityUnit, isinDetailInfoItem.ecomodityUnit)
				&& Objects.equals(this.firstIssueDate, isinDetailInfoItem.firstIssueDate)
				&& Objects.equals(this.branchStockList, isinDetailInfoItem.branchStockList);
		

	}

	@Override
	public int hashCode() {
		return Objects.hash(isin, isinDescription, creationDate, secTypeCode, ecommodityClass, ecommodityGroup,
				ecommoditySubgroup, lastDepositDate, harverstDate, exchangeCode, origin, ldMemberId,licenceNumber, branchCode, ministryBranchCode,
				netStock, ecomodityType, ecomodityUnit, firstIssueDate, branchStockList);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class IsinDetailInfoItem {\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    isinDescription: ").append(toIndentedString(isinDescription)).append("\n");
		sb.append("    creationDate: ").append(toIndentedString(creationDate)).append("\n");
		sb.append("    secTypeCode: ").append(toIndentedString(secTypeCode)).append("\n");
		sb.append("    ecommodityClass: ").append(toIndentedString(ecommodityClass)).append("\n");
		sb.append("    ecommodityGroup: ").append(toIndentedString(ecommodityGroup)).append("\n");
		sb.append("    ecommoditySubgroup: ").append(toIndentedString(ecommoditySubgroup)).append("\n");
		sb.append("    lastDepositDate: ").append(toIndentedString(lastDepositDate)).append("\n");
		sb.append("    harverstDate: ").append(toIndentedString(harverstDate)).append("\n");
		sb.append("    exchangeCode: ").append(toIndentedString(exchangeCode)).append("\n");
		sb.append("    origin: ").append(toIndentedString(origin)).append("\n");
		sb.append("    ldMemberId: ").append(toIndentedString(ldMemberId)).append("\n");
		sb.append("    licenceNumber: ").append(toIndentedString(licenceNumber)).append("\n");
		sb.append("    branchCode: ").append(toIndentedString(branchCode)).append("\n");
		sb.append("    ministryBranchCode: ").append(toIndentedString(ministryBranchCode)).append("\n");
		sb.append("    netStock: ").append(toIndentedString(netStock)).append("\n");
		sb.append("    ecomodityType: ").append(toIndentedString(ecomodityType)).append("\n");
		sb.append("    ecomodityUnit: ").append(toIndentedString(ecomodityUnit)).append("\n");
		sb.append("    firstIssueDate: ").append(toIndentedString(firstIssueDate)).append("\n");
		sb.append("    branchStockList: ").append(toIndentedString(branchStockList)).append("\n");
		sb.append("}");
		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces (except the first line).
	 */
	private String toIndentedString(java.lang.Object o) {
		if (o == null) {
			return "null";
		}
		return o.toString().replace("\n", "\n    ");
	}

}
