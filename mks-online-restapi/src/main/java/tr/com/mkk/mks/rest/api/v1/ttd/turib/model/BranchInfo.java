package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

public class BranchInfo {

	@JsonProperty("branchCode")
	private String branchCode = null;

	@JsonProperty("ministryBranchCode")
	private String ministryBranchCode = null;

	@JsonProperty("adressInfo")
	private AdressInfo adressInfo = null;

	@JsonProperty("branchInspectorTitle")
	private String branchInspectorTitle = null;

	@JsonProperty("branchTitle")
	private String branchTitle = null;

	@JsonProperty("branchAuthUser")
	private String branchAuthUser = null;

	@JsonProperty("contactInfo")
	private ContactInfo contactInfo = null;

	@JsonProperty("branchStatus")
	private String branchStatus = null;

	@JsonProperty("branchInspector")
	private String branchInspector = null;

	@JsonProperty("branchCapacity")
	private String branchCapacity = null;

	@JsonProperty("branchCapacityList")
	private List<BranchCapacity> branchCapacityList = null;

	@JsonProperty("tvsCode")
	private String tvsCode = null;

	/**
	 * 
	 * @param branchCode
	 * @return
	 */
	public BranchInfo branchCode(String branchCode) {
		this.branchCode = branchCode;
		return this;
	}

	/**
	 *
	 * @param ministryBranchCode
	 * @return
	 */
	public BranchInfo ministryBranchCode(String ministryBranchCode) {
		this.ministryBranchCode = ministryBranchCode;
		return this;
	}


	/**
	 * 
	 * @param adressInfo
	 * @return
	 */
	public BranchInfo adressInfo(AdressInfo adressInfo) {
		this.adressInfo = adressInfo;
		return this;
	}

	/**
	 * 
	 * @param branchInspectorTitle
	 * @return
	 */
	public BranchInfo branchInspectorTitle(String branchInspectorTitle) {
		this.branchInspectorTitle = branchInspectorTitle;
		return this;
	}

	/**
	 * 
	 * @param branchTitle
	 * @return
	 */
	public BranchInfo branchTitle(String branchTitle) {
		this.branchTitle = branchTitle;
		return this;
	}

	/**
	 * 
	 * @param branchAuthUser
	 * @return
	 */
	public BranchInfo branchAuthUser(String branchAuthUser) {
		this.branchAuthUser = branchAuthUser;
		return this;
	}

	/**
	 * 
	 * @param contactInfo
	 * @return
	 */
	public BranchInfo contactInfo(ContactInfo contactInfo) {
		this.contactInfo = contactInfo;
		return this;
	}

	/**
	 * 
	 * @param branchStatus
	 * @return
	 */
	public BranchInfo branchStatus(String branchStatus) {
		this.branchStatus = branchStatus;
		return this;
	}

	/**
	 * 
	 * @param branchInspector
	 * @return
	 */
	public BranchInfo branchInspector(String branchInspector) {
		this.branchInspector = branchInspector;
		return this;
	}

	/**
	 * 
	 * @param branchCapacity
	 * @return
	 */
	public BranchInfo branchCapacity(String branchCapacity) {
		this.branchCapacity = branchCapacity;
		return this;
	}

	/**
	 * 
	 * @param branchCapacityList
	 * @return
	 */
	public BranchInfo branchCapacityList(List<BranchCapacity> branchCapacityList) {
		this.branchCapacityList = branchCapacityList;
		return this;
	}

	/**
	 * 
	 * @param tvsCode
	 * @return
	 */
	public BranchInfo tvsCode(String tvsCode) {
		this.tvsCode = tvsCode;
		return this;
	}

	/**
	 * Get branchCode
	 * 
	 * @return branchCode
	 **/
	@JsonProperty("branchCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	public String getBranchCode() {
		return branchCode;
	}



	/**
	 * Get ministryBranchCode
	 *
	 * @return ministryBranchCode
	 **/
	@JsonProperty("ministryBranchCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	public String getMinistryBranchCode() {
		return ministryBranchCode;
	}

	/**
	 * Get adressInfo
	 * 
	 * @return adressInfo
	 **/
	@JsonProperty("adressInfo")
	@Schema(description = "")
	public AdressInfo getAdressInfo() {
		return adressInfo;
	}

	/**
	 * Get branchInspectorTitle
	 * 
	 * @return branchInspectorTitle
	 **/
	@JsonProperty("branchInspectorTitle")
	@Schema(description = "")
	public String getBranchInspectorTitle() {
		return branchInspectorTitle;
	}

	/**
	 * Get branchTitle
	 * 
	 * @return branchTitle
	 **/
	@JsonProperty("branchTitle")
	@Schema(description = "")
	public String getBranchTitle() {
		return branchTitle;
	}

	/**
	 * Get branchAuthUser
	 * 
	 * @return branchAuthUser
	 **/
	@JsonProperty("branchAuthUser")
	@Schema(description = "")
	public String getBranchAuthUser() {
		return branchAuthUser;
	}

	/**
	 * Get contactInfo
	 * 
	 * @return contactInfo
	 **/
	@JsonProperty("contactInfo")
	@Schema(description = "")
	public ContactInfo getContactInfo() {
		return contactInfo;
	}

	/**
	 * Get branchStatus
	 * 
	 * @return branchStatus
	 **/
	@JsonProperty("branchStatus")
	@Schema(description = "")
	public String getBranchStatus() {
		return branchStatus;
	}

	/**
	 * Get branchInspector
	 * 
	 * @return branchInspector
	 **/
	@JsonProperty("branchInspector")
	@Schema(description = "")
	public String getBranchInspector() {
		return branchInspector;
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

	/**
	 * Get branchCapacityList
	 * 
	 * @return branchCapacityList
	 **/
	@JsonProperty("branchCapacityList")
	@Schema(description = "")
	public List<BranchCapacity> getBranchCapacityList() {
		return branchCapacityList;
	}

	/**
	 * Get tvsCode
	 * 
	 * @return tvsCode
	 **/
	@JsonProperty("tvsCode")
	@Schema(description = "")
	public String getTvsCode() {
		return tvsCode;
	}

	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}

	public void setMinistryBranchCode(String ministryBranchCode) {
		this.ministryBranchCode = ministryBranchCode;
	}

	public void setAdressInfo(AdressInfo adressInfo) {
		this.adressInfo = adressInfo;
	}

	public void setBranchInspectorTitle(String branchInspectorTitle) {
		this.branchInspectorTitle = branchInspectorTitle;
	}

	public void setBranchTitle(String branchTitle) {
		this.branchTitle = branchTitle;
	}

	public void setBranchAuthUser(String branchAuthUser) {
		this.branchAuthUser = branchAuthUser;
	}

	public void setContactInfo(ContactInfo contactInfo) {
		this.contactInfo = contactInfo;
	}

	public void setBranchStatus(String branchStatus) {
		this.branchStatus = branchStatus;
	}

	public void setBranchInspector(String branchInspector) {
		this.branchInspector = branchInspector;
	}

	public void setBranchCapacity(String branchCapacity) {
		this.branchCapacity = branchCapacity;
	}

	public void setBranchCapacityList(List<BranchCapacity> branchCapacityList) {
		this.branchCapacityList = branchCapacityList;
	}

	public void setTvsCode(String tvsCode) {
		this.tvsCode = tvsCode;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}

		BranchInfo branchInfo = (BranchInfo) o;

		return Objects.equals(this.branchCode, branchInfo.branchCode)
						&& Objects.equals(this.ministryBranchCode, branchInfo.ministryBranchCode)
						&& Objects.equals(this.adressInfo, branchInfo.adressInfo)
						&& Objects.equals(this.branchInspectorTitle, branchInfo.branchInspectorTitle)
						&& Objects.equals(this.branchTitle, branchInfo.branchTitle)
						&& Objects.equals(this.branchAuthUser, branchInfo.branchAuthUser)
						&& Objects.equals(this.contactInfo, branchInfo.contactInfo)
						&& Objects.equals(this.branchStatus, branchInfo.branchStatus)
						&& Objects.equals(this.branchInspector, branchInfo.branchInspector)
						&& Objects.equals(this.branchCapacity, branchInfo.branchCapacity)
						&& Objects.equals(this.branchCapacityList, branchInfo.branchCapacityList)
						&& Objects.equals(this.tvsCode, branchInfo.tvsCode);
	}

	@Override
	public int hashCode() {
		return Objects.hash(branchCode,ministryBranchCode, branchInspectorTitle, branchTitle, branchAuthUser, contactInfo, branchStatus,
						branchInspector, branchCapacity, branchCapacityList, tvsCode);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class BranchInfo {\n");

		sb.append("    branchCode: ").append(toIndentedString(branchCode)).append("\n");
		sb.append("    ministryBranchCode: ").append(toIndentedString(ministryBranchCode)).append("\n");
		sb.append("    adressInfo: ").append(toIndentedString(adressInfo)).append("\n");
		sb.append("    branchInspectorTitle: ").append(toIndentedString(branchInspectorTitle)).append("\n");
		sb.append("    branchTitle: ").append(toIndentedString(branchTitle)).append("\n");
		sb.append("    branchAuthUser: ").append(toIndentedString(branchAuthUser)).append("\n");
		sb.append("    contactInfo: ").append(toIndentedString(contactInfo)).append("\n");
		sb.append("    branchStatus: ").append(toIndentedString(branchStatus)).append("\n");
		sb.append("    branchInspector: ").append(toIndentedString(branchInspector)).append("\n");
		sb.append("    branchCapacity: ").append(toIndentedString(branchCapacity)).append("\n");
		sb.append("    branchCapacityList: ").append(toIndentedString(branchCapacityList)).append("\n");
		sb.append("    tvsCode: ").append(toIndentedString(tvsCode)).append("\n");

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
