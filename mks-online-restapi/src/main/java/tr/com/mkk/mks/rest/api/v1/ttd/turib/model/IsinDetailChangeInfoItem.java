package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;


public class IsinDetailChangeInfoItem {

	@JsonProperty("isin")
	private String isin = null;

	@JsonProperty("isinDescription")
	private String isinDescription = null;

	@JsonProperty("creationDate")
	private String creationDate = null;

	@JsonProperty("secTypeCode")
	private String secTypeCode = null;

	@JsonProperty("ecommodityType")
	private String ecommodityType = null;

	@JsonProperty("ecommodityClass")
	private String ecommodityClass = null;

	@JsonProperty("ecommodityGroup")
	private String ecommodityGroup = null;

	@JsonProperty("ecommoditySubgroup")
	private String ecommoditySubgroup = null;

	@JsonProperty("ecommodityUnit")
	private String ecommodityUnit = null;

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

	@JsonProperty("branchCode")
	private String branchCode = null;

	@JsonProperty("branchCapacity")
	private String branchCapacity = null;

	@JsonProperty("changeDate")
	private String changeDate = null;
	
	@JsonProperty("ministryBranchCode")
	private String ministryBranchCode = null;
	
	@JsonProperty("licenceNumber")
	private String licenceNumber = null;
	

	public IsinDetailChangeInfoItem isin(String isin) {
		this.isin = isin;
		return this;
	}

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

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public IsinDetailChangeInfoItem isinDescription(String isinDescription) {
		this.isinDescription = isinDescription;
		return this;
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

	public void setIsinDescription(String isinDescription) {
		this.isinDescription = isinDescription;
	}

	public IsinDetailChangeInfoItem creationDate(String creationDate) {
		this.creationDate = creationDate;
		return this;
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

	public void setCreationDate(String creationDate) {
		this.creationDate = creationDate;
	}

	public IsinDetailChangeInfoItem secTypeCode(String secTypeCode) {
		this.secTypeCode = secTypeCode;
		return this;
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

	public void setSecTypeCode(String secTypeCode) {
		this.secTypeCode = secTypeCode;
	}

	public IsinDetailChangeInfoItem ecommodityType(String ecommodityType) {
		this.ecommodityType = ecommodityType;
		return this;
	}

	/**
	 * Get ecommodityType
	 * 
	 * @return ecommodityType
	 **/
	@JsonProperty("ecommodityType")
	@Schema(description = "")
	public String getEcommodityType() {
		return ecommodityType;
	}

	public void setEcommodityType(String ecommodityType) {
		this.ecommodityType = ecommodityType;
	}

	public IsinDetailChangeInfoItem ecommodityClass(String ecommodityClass) {
		this.ecommodityClass = ecommodityClass;
		return this;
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

	public void setEcommodityClass(String ecommodityClass) {
		this.ecommodityClass = ecommodityClass;
	}

	public IsinDetailChangeInfoItem ecommodityGroup(String ecommodityGroup) {
		this.ecommodityGroup = ecommodityGroup;
		return this;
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

	public void setEcommodityGroup(String ecommodityGroup) {
		this.ecommodityGroup = ecommodityGroup;
	}

	public IsinDetailChangeInfoItem ecommoditySubgroup(String ecommoditySubgroup) {
		this.ecommoditySubgroup = ecommoditySubgroup;
		return this;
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

	public void setEcommoditySubgroup(String ecommoditySubgroup) {
		this.ecommoditySubgroup = ecommoditySubgroup;
	}

	public IsinDetailChangeInfoItem ecommodityUnit(String ecommodityUnit) {
		this.ecommodityUnit = ecommodityUnit;
		return this;
	}

	/**
	 * Get ecommodityUnit
	 * 
	 * @return ecommodityUnit
	 **/
	@JsonProperty("ecommodityUnit")
	@Schema(description = "")
	public String getEcommodityUnit() {
		return ecommodityUnit;
	}

	public void setEcommodityUnit(String ecommodityUnit) {
		this.ecommodityUnit = ecommodityUnit;
	}

	public IsinDetailChangeInfoItem lastDepositDate(String lastDepositDate) {
		this.lastDepositDate = lastDepositDate;
		return this;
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

	public void setLastDepositDate(String lastDepositDate) {
		this.lastDepositDate = lastDepositDate;
	}

	public IsinDetailChangeInfoItem harverstDate(String harverstDate) {
		this.harverstDate = harverstDate;
		return this;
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

	public void setHarverstDate(String harverstDate) {
		this.harverstDate = harverstDate;
	}

	public IsinDetailChangeInfoItem exchangeCode(String exchangeCode) {
		this.exchangeCode = exchangeCode;
		return this;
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

	public void setExchangeCode(String exchangeCode) {
		this.exchangeCode = exchangeCode;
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

	public void setOrigin(String origin) {
		this.origin = origin;
	}

	public IsinDetailChangeInfoItem ldMemberId(String ldMemberId) {
		this.ldMemberId = ldMemberId;
		return this;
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

	public void setLdMemberId(String ldMemberId) {
		this.ldMemberId = ldMemberId;
	}

	public IsinDetailChangeInfoItem branchCode(String branchCode) {
		this.branchCode = branchCode;
		return this;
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

	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	/**
	 * Get branchCapacity
	 * 
	 * @return branchCapacity
	 **/
	@JsonProperty("branchCapacity")
	@Schema(description = "")
	public String getBranchCapacity() {
		return branchCapacity;
	}

	public void setBranchCapacity(String branchCapacity) {
		this.branchCapacity = branchCapacity;
	}

	public IsinDetailChangeInfoItem changeDate(String changeDate) {
		this.changeDate = changeDate;
		return this;
	}

	/**
	 * Get changeDate
	 * 
	 * @return changeDate
	 **/
	@JsonProperty("changeDate")
	@Schema(description = "")
	public String getChangeDate() {
		return changeDate;
	}

	public void setChangeDate(String changeDate) {
		this.changeDate = changeDate;
	}
	
	public IsinDetailChangeInfoItem ministryBranchCode(String ministryBranchCode) {
		this.ministryBranchCode = ministryBranchCode;
		return this;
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

	public void setMinistryBranchCode(String ministryBranchCode) {
		this.ministryBranchCode = ministryBranchCode;
	}
	
	public IsinDetailChangeInfoItem licenceNumber(String licenceNumber) {
		this.licenceNumber = licenceNumber;
		return this;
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

	public void setLicenceNumber(String licenceNumber) {
		this.licenceNumber = licenceNumber;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;
		IsinDetailChangeInfoItem getElusIsinDetailsChangesResponse = (IsinDetailChangeInfoItem) o;
		return 
						Objects.equals(this.isin, getElusIsinDetailsChangesResponse.isin)
						&& Objects.equals(this.isinDescription, getElusIsinDetailsChangesResponse.isinDescription)
						&& Objects.equals(this.creationDate, getElusIsinDetailsChangesResponse.creationDate)
						&& Objects.equals(this.secTypeCode, getElusIsinDetailsChangesResponse.secTypeCode)
						&& Objects.equals(this.ecommodityType, getElusIsinDetailsChangesResponse.ecommodityType)
						&& Objects.equals(this.ecommodityClass, getElusIsinDetailsChangesResponse.ecommodityClass)
						&& Objects.equals(this.ecommodityGroup, getElusIsinDetailsChangesResponse.ecommodityGroup)
						&& Objects.equals(this.ecommoditySubgroup, getElusIsinDetailsChangesResponse.ecommoditySubgroup)
						&& Objects.equals(this.ecommodityUnit, getElusIsinDetailsChangesResponse.ecommodityUnit)
						&& Objects.equals(this.lastDepositDate, getElusIsinDetailsChangesResponse.lastDepositDate)
						&& Objects.equals(this.harverstDate, getElusIsinDetailsChangesResponse.harverstDate)
						&& Objects.equals(this.exchangeCode, getElusIsinDetailsChangesResponse.exchangeCode)
						&& Objects.equals(this.origin, getElusIsinDetailsChangesResponse.origin)
						&& Objects.equals(this.ldMemberId, getElusIsinDetailsChangesResponse.ldMemberId)
						&& Objects.equals(this.branchCode, getElusIsinDetailsChangesResponse.branchCode)
						&& Objects.equals(this.branchCapacity, getElusIsinDetailsChangesResponse.branchCapacity)
						&& Objects.equals(this.changeDate, getElusIsinDetailsChangesResponse.changeDate)
						&& Objects.equals(this.ministryBranchCode, getElusIsinDetailsChangesResponse.ministryBranchCode)
						&& Objects.equals(this.licenceNumber, getElusIsinDetailsChangesResponse.licenceNumber);
	}

	@Override
	public int hashCode() {
		return Objects.hash(isin, isinDescription, creationDate, secTypeCode, ecommodityType, ecommodityClass,
						ecommodityGroup, ecommoditySubgroup, ecommodityUnit, lastDepositDate, harverstDate,
						exchangeCode, origin, ldMemberId, branchCode, branchCapacity, changeDate, ministryBranchCode, licenceNumber);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class GetElusIsinDetailsChangesResponse {\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    isinDescription: ").append(toIndentedString(isinDescription)).append("\n");
		sb.append("    creationDate: ").append(toIndentedString(creationDate)).append("\n");
		sb.append("    secTypeCode: ").append(toIndentedString(secTypeCode)).append("\n");
		sb.append("    ecommodityType: ").append(toIndentedString(ecommodityType)).append("\n");
		sb.append("    ecommodityClass: ").append(toIndentedString(ecommodityClass)).append("\n");
		sb.append("    ecommodityGroup: ").append(toIndentedString(ecommodityGroup)).append("\n");
		sb.append("    ecommoditySubgroup: ").append(toIndentedString(ecommoditySubgroup)).append("\n");
		sb.append("    ecommodityUnit: ").append(toIndentedString(ecommodityUnit)).append("\n");
		sb.append("    lastDepositDate: ").append(toIndentedString(lastDepositDate)).append("\n");
		sb.append("    harverstDate: ").append(toIndentedString(harverstDate)).append("\n");
		sb.append("    exchangeCode: ").append(toIndentedString(exchangeCode)).append("\n");
		sb.append("    origin: ").append(toIndentedString(origin)).append("\n");
		sb.append("    ldMemberId: ").append(toIndentedString(ldMemberId)).append("\n");
		sb.append("    branchCode: ").append(toIndentedString(branchCode)).append("\n");
		sb.append("    branchCapacity: ").append(toIndentedString(branchCapacity)).append("\n");
		sb.append("    changeDate: ").append(toIndentedString(changeDate)).append("\n");
		sb.append("    ministryBranchCode: ").append(toIndentedString(ministryBranchCode)).append("\n");
		sb.append("    licenceNumber: ").append(toIndentedString(licenceNumber)).append("\n");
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
