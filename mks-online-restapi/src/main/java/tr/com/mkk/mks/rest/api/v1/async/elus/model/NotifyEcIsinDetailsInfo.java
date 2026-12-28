package tr.com.mkk.mks.rest.api.v1.async.elus.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * NotifyEcIsinDetailsInfo
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-07-06T11:22:14.516148951Z[GMT]")
public class NotifyEcIsinDetailsInfo {

	@JsonProperty("processType")
	private String processType = null;

	@JsonProperty("lwMemberCode")
	private String lwMemberCode = null;

	@JsonProperty("lwBranchCode")
	private String lwBranchCode = null;

	@JsonProperty("isin")
	private String isin = null;
	
	@JsonProperty("isinDesc")
	private String isinDesc = null;

	@JsonProperty("secClassCode")
	private String secClassCode = null;

	@JsonProperty("secClassDesc")
	private String secClassDesc = null;

	@JsonProperty("secType")
	private String secType = null;

	@JsonProperty("secTypeDesc")
	private String secTypeDesc = null;

	@JsonProperty("typeVarietyRegion")
	private String typeVarietyRegion = null;

	@JsonProperty("typeVarietyRegionDesc")
	private String typeVarietyRegionDesc = null;

	@JsonProperty("groupGinningMethodSize")
	private String groupGinningMethodSize = null;

	@JsonProperty("groupGinningMethodSizeDesc")
	private String groupGinningMethodSizeDesc = null;

	@JsonProperty("unitOfMeasurement")
	private String unitOfMeasurement = null;

	@JsonProperty("classValue")
	private String classValue = null;

	@JsonProperty("classValueDesc")
	private String classValueDesc = null;
	
	@JsonProperty("subGroup")
	private String subGroup = null;
	
	@JsonProperty("subGroupDesc")
	private String subGroupDesc = null;

	@JsonProperty("lastDepositDate")
	private String lastDepositDate = null;

	@JsonProperty("harvestPeriod")
	private String harvestPeriod = null;
	
	@JsonProperty("origin")
	private String origin = null;
	
	@JsonProperty("secStat")
	private String secStat = null;

	public NotifyEcIsinDetailsInfo processType(String processType) {
		this.processType = processType;
		return this;
	}

	public NotifyEcIsinDetailsInfo lwMemberCode(String lwMemberCode) {
		this.lwMemberCode = lwMemberCode;
		return this;
	}

	public NotifyEcIsinDetailsInfo lwBranchCode(String lwBranchCode) {
		this.lwBranchCode = lwBranchCode;
		return this;
	}

	public NotifyEcIsinDetailsInfo isin(String isin) {
		this.isin = isin;
		return this;
	}
	
	public NotifyEcIsinDetailsInfo isinDesc(String isinDesc) {
		this.isinDesc = isinDesc;
		return this;
	}

	public NotifyEcIsinDetailsInfo secClassCode(String secClassCode) {
		this.secClassCode = secClassCode;
		return this;
	}

	public NotifyEcIsinDetailsInfo secClassDesc(String secClassDesc) {
		this.secClassDesc = secClassDesc;
		return this;
	}

	public NotifyEcIsinDetailsInfo secType(String secType) {
		this.secType = secType;
		return this;
	}

	public NotifyEcIsinDetailsInfo secTypeDesc(String secTypeDesc) {
		this.secTypeDesc = secTypeDesc;
		return this;
	}

	public NotifyEcIsinDetailsInfo typeVarietyRegion(String typeVarietyRegion) {
		this.typeVarietyRegion = typeVarietyRegion;
		return this;
	}

	public NotifyEcIsinDetailsInfo typeVarietyRegionDesc(String typeVarietyRegionDesc) {
		this.typeVarietyRegionDesc = typeVarietyRegionDesc;
		return this;
	}

	public NotifyEcIsinDetailsInfo groupGinningMethodSize(String groupGinningMethodSize) {
		this.groupGinningMethodSize = groupGinningMethodSize;
		return this;
	}

	public NotifyEcIsinDetailsInfo groupGinningMethodSizeDesc(String groupGinningMethodSizeDesc) {
		this.groupGinningMethodSizeDesc = groupGinningMethodSizeDesc;
		return this;
	}

	public NotifyEcIsinDetailsInfo unitOfMeasurement(String unitOfMeasurement) {
		this.unitOfMeasurement = unitOfMeasurement;
		return this;
	}

	public NotifyEcIsinDetailsInfo classValue(String classValue) {
		this.classValue = classValue;
		return this;
	}

	public NotifyEcIsinDetailsInfo classValueDesc(String classValueDesc) {
		this.classValueDesc = classValueDesc;
		return this;
	}
	
	public NotifyEcIsinDetailsInfo subGroup(String subGroup) {
		this.subGroup = subGroup;
		return this;
	}
	
	public NotifyEcIsinDetailsInfo subGroupDesc(String subGroupDesc) {
		this.subGroupDesc = subGroupDesc;
		return this;
	}

	public NotifyEcIsinDetailsInfo lastDepositDate(String lastDepositDate) {
		this.lastDepositDate = lastDepositDate;
		return this;
	}

	public NotifyEcIsinDetailsInfo harvestPeriod(String harvestPeriod) {
		this.harvestPeriod = harvestPeriod;
		return this;
	}
	
	public NotifyEcIsinDetailsInfo origin(String origin) {
		this.origin = origin;
		return this;
	}
	
	public NotifyEcIsinDetailsInfo secStat(String secStat) {
		this.secStat = secStat;
		return this;
	}


	/**
	 * Get processType
	 * 
	 * @return processType
	 **/
	@JsonProperty("processType")
	@Schema(description = "")
	public String getProcessType() {
		return processType;
	}

	/**
	 * Get lwMemberCode
	 * 
	 * @return lwMemberCode
	 **/
	@JsonProperty("lwMemberCode")
	@Schema(description = "")
	public String getLwMemberCode() {
		return lwMemberCode;
	}

	/**
	 * Get lwBranchCode
	 * 
	 * @return lwBranchCode
	 **/
	@JsonProperty("lwBranchCode")
	@Schema(description = "")
	public String getLwBranchCode() {
		return lwBranchCode;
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
	
	/**
	 * Get isinDesc
	 * 
	 * @return isinDesc
	 **/
	@JsonProperty("isinDesc")
	@Schema(description = "")
	public String getIsinDesc() {
		return isinDesc;
	}

	/**
	 * Get secClassCode
	 * 
	 * @return secClassCode
	 **/
	@JsonProperty("secClassCode")
	@Schema(description = "")
	public String getSecClassCode() {
		return secClassCode;
	}

	/**
	 * Get secClassDesc
	 * 
	 * @return secClassDesc
	 **/
	@JsonProperty("secClassDesc")
	@Schema(description = "")
	public String getSecClassDesc() {
		return secClassDesc;
	}
	
	/**
	 * Get subGroup
	 * 
	 * @return subGroup
	 **/
	@JsonProperty("subGroup")
	@Schema(description = "")
	public String getSubGroup() {
		return subGroup;
	}
	
	/**
	 * Get subGroupDesc
	 * 
	 * @return subGroupDesc
	 **/
	@JsonProperty("subGroupDesc")
	@Schema(description = "")
	public String getSubGroupDesc() {
		return subGroupDesc;
	}

	/**
	 * Get secType
	 * 
	 * @return secType
	 **/
	@JsonProperty("secType")
	@Schema(description = "")
	public String getSecType() {
		return secType;
	}

	/**
	 * Get secTypeDesc
	 * 
	 * @return secTypeDesc
	 **/
	@JsonProperty("secTypeDesc")
	@Schema(description = "")
	public String getSecTypeDesc() {
		return secTypeDesc;
	}

	/**
	 * Get typeVarietyRegion
	 * 
	 * @return typeVarietyRegion
	 **/
	@JsonProperty("typeVarietyRegion")
	@Schema(description = "")
	public String getTypeVarietyRegion() {
		return typeVarietyRegion;
	}

	/**
	 * Get typeVarietyRegionDesc
	 * 
	 * @return typeVarietyRegionDesc
	 **/
	@JsonProperty("typeVarietyRegionDesc")
	@Schema(description = "")
	public String getTypeVarietyRegionDesc() {
		return typeVarietyRegionDesc;
	}

	/**
	 * Get groupGinningMethodSize
	 * 
	 * @return groupGinningMethodSize
	 **/
	@JsonProperty("groupGinningMethodSize")
	@Schema(description = "")
	public String getGroupGinningMethodSize() {
		return groupGinningMethodSize;
	}

	/**
	 * Get groupGinningMethodSizeDesc
	 * 
	 * @return groupGinningMethodSizeDesc
	 **/
	@JsonProperty("groupGinningMethodSizeDesc")
	@Schema(description = "")
	public String getGroupGinningMethodSizeDesc() {
		return groupGinningMethodSizeDesc;
	}

	/**
	 * Get unitOfMeasurement
	 * 
	 * @return unitOfMeasurement
	 **/
	@JsonProperty("unitOfMeasurement")
	@Schema(description = "")
	public String getUnitOfMeasurement() {
		return unitOfMeasurement;
	}

	/**
	 * Get classValue
	 * 
	 * @return classValue
	 **/
	@JsonProperty("classValue")
	@Schema(description = "")
	public String getClassValue() {
		return classValue;
	}

	/**
	 * Get classValueDesc
	 * 
	 * @return classValueDesc
	 **/
	@JsonProperty("classValueDesc")
	@Schema(description = "")
	public String getClassValueDesc() {
		return classValueDesc;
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
	 * Get harvestPeriod
	 * 
	 * @return harvestPeriod
	 **/
	@JsonProperty("harvestPeriod")
	@Schema(description = "")
	public String getHarvestPeriod() {
		return harvestPeriod;
	}
	
	/**
	 * Get origin
	 * 
	 * @return origin
	 **/
	@JsonProperty("origin")
	@Schema(description = "")
	public String getOrigin() {
		return origin;
	}
	
	/**
	 * Get secStat
	 * 
	 * @return secStat
	 **/
	@JsonProperty("secStat")
	@Schema(description = "")
	public String getSecStat() {
		return secStat;
	}

	public void setProcessType(String processType) {
		this.processType = processType;
	}

	public void setLwMemberCode(String lwMemberCode) {
		this.lwMemberCode = lwMemberCode;
	}

	public void setLwBranchCode(String lwBranchCode) {
		this.lwBranchCode = lwBranchCode;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}
	
	public void setIsinDesc(String isinDesc) {
		this.isinDesc = isinDesc;
	}

	public void setSecClassCode(String secClassCode) {
		this.secClassCode = secClassCode;
	}

	public void setSecClassDesc(String secClassDesc) {
		this.secClassDesc = secClassDesc;
	}
	
	public void setSubGroup(String subGroup) {
		this.subGroup = subGroup;
	}
	
	public void setSubGroupDesc(String subGroupDesc) {
		this.subGroupDesc = subGroupDesc;
	}

	public void setSecType(String secType) {
		this.secType = secType;
	}

	public void setSecTypeDesc(String secTypeDesc) {
		this.secTypeDesc = secTypeDesc;
	}

	public void setTypeVarietyRegion(String typeVarietyRegion) {
		this.typeVarietyRegion = typeVarietyRegion;
	}

	public void setTypeVarietyRegionDesc(String typeVarietyRegionDesc) {
		this.typeVarietyRegionDesc = typeVarietyRegionDesc;
	}

	public void setGroupGinningMethodSize(String groupGinningMethodSize) {
		this.groupGinningMethodSize = groupGinningMethodSize;
	}

	public void setGroupGinningMethodSizeDesc(String groupGinningMethodSizeDesc) {
		this.groupGinningMethodSizeDesc = groupGinningMethodSizeDesc;
	}

	public void setUnitOfMeasurement(String unitOfMeasurement) {
		this.unitOfMeasurement = unitOfMeasurement;
	}

	public void setClassValue(String classValue) {
		this.classValue = classValue;
	}

	public void setClassValueDesc(String classValueDesc) {
		this.classValueDesc = classValueDesc;
	}

	public void setLastDepositDate(String lastDepositDate) {
		this.lastDepositDate = lastDepositDate;
	}

	public void setHarvestPeriod(String harvestPeriod) {
		this.harvestPeriod = harvestPeriod;
	}
	
	public void setOrigin(String origin) {
		this.origin = origin;
	}
	
	public void setSecStat(String secStat) {
		this.secStat = secStat;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		NotifyEcIsinDetailsInfo notifyEcIsinDetailsInfo = (NotifyEcIsinDetailsInfo) o;
		return Objects.equals(this.processType, notifyEcIsinDetailsInfo.processType)
				&& Objects.equals(this.lwMemberCode, notifyEcIsinDetailsInfo.lwMemberCode)
				&& Objects.equals(this.lwBranchCode, notifyEcIsinDetailsInfo.lwBranchCode)
				&& Objects.equals(this.isin, notifyEcIsinDetailsInfo.isin)
				&& Objects.equals(this.isinDesc, notifyEcIsinDetailsInfo.isinDesc)
				&& Objects.equals(this.secClassCode, notifyEcIsinDetailsInfo.secClassCode)
				&& Objects.equals(this.secClassDesc, notifyEcIsinDetailsInfo.secClassDesc)
				&& Objects.equals(this.subGroup, notifyEcIsinDetailsInfo.subGroup)
				&& Objects.equals(this.subGroupDesc, notifyEcIsinDetailsInfo.subGroupDesc)
				&& Objects.equals(this.secType, notifyEcIsinDetailsInfo.secType)
				&& Objects.equals(this.secTypeDesc, notifyEcIsinDetailsInfo.secTypeDesc)
				&& Objects.equals(this.typeVarietyRegion, notifyEcIsinDetailsInfo.typeVarietyRegion)
				&& Objects.equals(this.typeVarietyRegionDesc, notifyEcIsinDetailsInfo.typeVarietyRegionDesc)
				&& Objects.equals(this.groupGinningMethodSize, notifyEcIsinDetailsInfo.groupGinningMethodSize)
				&& Objects.equals(this.groupGinningMethodSizeDesc, notifyEcIsinDetailsInfo.groupGinningMethodSizeDesc)
				&& Objects.equals(this.unitOfMeasurement, notifyEcIsinDetailsInfo.unitOfMeasurement)
				&& Objects.equals(this.classValue, notifyEcIsinDetailsInfo.classValue)
				&& Objects.equals(this.classValueDesc, notifyEcIsinDetailsInfo.classValueDesc)
				&& Objects.equals(this.lastDepositDate, notifyEcIsinDetailsInfo.lastDepositDate)
				&& Objects.equals(this.harvestPeriod, notifyEcIsinDetailsInfo.harvestPeriod)
				&& Objects.equals(this.origin, notifyEcIsinDetailsInfo.origin)
				&& Objects.equals(this.secStat, notifyEcIsinDetailsInfo.secStat);
	}

	@Override
	public int hashCode() {
		return Objects.hash(processType, lwMemberCode, lwBranchCode, isin, isinDesc, secClassCode, secClassDesc,
				subGroup, subGroupDesc, secType, secTypeDesc, typeVarietyRegion, typeVarietyRegionDesc,
				groupGinningMethodSize, groupGinningMethodSizeDesc, unitOfMeasurement, classValue, classValueDesc,
				lastDepositDate, harvestPeriod, origin, secStat);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class NotifyEcIsinDetailsInfo {\n");

		sb.append("    processType: ").append(toIndentedString(processType)).append("\n");
		sb.append("    lwMemberCode: ").append(toIndentedString(lwMemberCode)).append("\n");
		sb.append("    lwBranchCode: ").append(toIndentedString(lwBranchCode)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    isinDesc: ").append(toIndentedString(isinDesc)).append("\n");
		sb.append("    secClassCode: ").append(toIndentedString(secClassCode)).append("\n");
		sb.append("    secClassDesc: ").append(toIndentedString(secClassDesc)).append("\n");
		sb.append("    subGroup: ").append(toIndentedString(subGroup)).append("\n");
		sb.append("    subGroupDesc: ").append(toIndentedString(subGroupDesc)).append("\n");
		sb.append("    secType: ").append(toIndentedString(secType)).append("\n");
		sb.append("    secTypeDesc: ").append(toIndentedString(secTypeDesc)).append("\n");
		sb.append("    typeVarietyRegion: ").append(toIndentedString(typeVarietyRegion)).append("\n");
		sb.append("    typeVarietyRegionDesc: ").append(toIndentedString(typeVarietyRegionDesc)).append("\n");
		sb.append("    groupGinningMethodSize: ").append(toIndentedString(groupGinningMethodSize)).append("\n");
		sb.append("    groupGinningMethodSizeDesc: ").append(toIndentedString(groupGinningMethodSizeDesc)).append("\n");
		sb.append("    unitOfMeasurement: ").append(toIndentedString(unitOfMeasurement)).append("\n");
		sb.append("    classValue: ").append(toIndentedString(classValue)).append("\n");
		sb.append("    classValueDesc: ").append(toIndentedString(classValueDesc)).append("\n");
		sb.append("    lastDepositDate: ").append(toIndentedString(lastDepositDate)).append("\n");
		sb.append("    harvestPeriod: ").append(toIndentedString(harvestPeriod)).append("\n");
		sb.append("    origin: ").append(toIndentedString(origin)).append("\n");
		sb.append("    secStat: ").append(toIndentedString(secStat)).append("\n");
		sb.append("}");
		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces
	 * (except the first line).
	 */
	private String toIndentedString(java.lang.Object o) {
		if (o == null) {
			return "null";
		}
		return o.toString().replace("\n", "\n    ");
	}
}
