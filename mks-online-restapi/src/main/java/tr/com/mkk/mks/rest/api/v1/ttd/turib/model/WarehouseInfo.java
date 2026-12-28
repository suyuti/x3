package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class WarehouseInfo {

	@JsonProperty("memberCode")
	private String memberCode = null;

	@JsonProperty("memberTitle")
	private String memberTitle = null;

	@JsonProperty("memberContactInfo")
	private MemberContactInfo memberContactInfo = null;

	@JsonProperty("branchInfoList")
	private List<BranchInfo> branchInfoList = new ArrayList<>();

	@JsonProperty("memberAdressInfo")
	private MemberAdressInfo memberAdressInfo = null;

	@JsonProperty("licenceInfo")
	private LicenceInfo licenceInfo = null;

	@JsonProperty("memberStatus")
	private String memberStatus = null;

	@JsonProperty("memberType")
	private String memberType = null;
	
	/**
	 * 
	 * @param memberCode
	 * @return
	 */
	public WarehouseInfo memberCode(String memberCode) {
		this.memberCode = memberCode;
		return this;
	}
	
	/**
	 * 
	 * @param memberTitle
	 * @return
	 */
	public WarehouseInfo memberTitle(String memberTitle) {
		this.memberTitle = memberTitle;
		return this;
	}
	
	/**
	 * 
	 * @param memberContactInfo
	 * @return
	 */
	public WarehouseInfo memberContactInfo(MemberContactInfo memberContactInfo) {
		this.memberContactInfo = memberContactInfo;
		return this;
	}
	
	/**
	 * 
	 * @param branchInfoList
	 * @return
	 */
	public WarehouseInfo branchInfoList(List<BranchInfo> branchInfoList) {
		this.branchInfoList = branchInfoList;
		return this;
	}
	
	/**
	 * 
	 * @param memberAdressInfo
	 * @return
	 */
	public WarehouseInfo memberAdressInfo(MemberAdressInfo memberAdressInfo) {
		this.memberAdressInfo = memberAdressInfo;
		return this;
	}
	
	/**
	 * 
	 * @param licenceInfo
	 * @return
	 */
	public WarehouseInfo licenceInfo(LicenceInfo licenceInfo) {
		this.licenceInfo = licenceInfo;
		return this;
	}
	
	/**
	 * 
	 * @param memberStatus
	 * @return
	 */
	public WarehouseInfo memberStatus(String memberStatus) {
		this.memberStatus = memberStatus;
		return this;
	}
	
	/**
	 * 
	 * @param memberType
	 * @return
	 */
	public WarehouseInfo memberType(String memberType) {
		this.memberType = memberType;
		return this;
	}

	/**
	 * Get memberCode
	 * 
	 * @return memberCode
	 **/
	@JsonProperty("memberCode")
	@Schema(description = "")
	public String getMemberCode() {
		return memberCode;
	}
	
	/**
	 * Get memberTitle
	 * 
	 * @return memberTitle
	 **/
	@JsonProperty("memberTitle")
	@Schema(description = "")
	public String getMemberTitle() {
		return memberTitle;
	}
	
	/**
	 * Get memberContactInfo
	 * 
	 * @return memberContactInfo
	 **/
	@JsonProperty("memberContactInfo")
	@Schema(description = "")
	public MemberContactInfo getMemberContactInfo() {
		return memberContactInfo;
	}
	
	/**
	 * Get branchInfoList
	 * 
	 * @return branchInfoList
	 **/
	@JsonProperty("branchInfoList")
	@Schema(description = "")
	public List<BranchInfo> getBranchInfoList() {
		return branchInfoList;
	}
	
	/**
	 * Get memberAdressInfo
	 * 
	 * @return memberAdressInfo
	 **/
	@JsonProperty("memberAdressInfo")
	@Schema(description = "")
	public MemberAdressInfo getMemberAdressInfo() {
		return memberAdressInfo;
	}
	
	/**
	 * Get licenceInfo
	 * 
	 * @return licenceInfo
	 **/
	@JsonProperty("licenceInfo")
	@Schema(description = "")
	public LicenceInfo getLicenceInfo() {
		return licenceInfo;
	}
	
	/**
	 * Get memberStatus
	 * 
	 * @return memberStatus
	 **/
	@JsonProperty("memberStatus")
	@Schema(description = "")
	public String getMemberStatus() {
		return memberStatus;
	}
	
	/**
	 * Get memberType
	 * 
	 * @return memberType
	 **/
	@JsonProperty("memberType")
	@Schema(description = "")
	public String getMemberType() {
		return memberType;
	}

	public void setMemberCode(String memberCode) {
		this.memberCode = memberCode;
	}

	public void setMemberTitle(String memberTitle) {
		this.memberTitle = memberTitle;
	}

	public void setMemberContactInfo(MemberContactInfo memberContactInfo) {
		this.memberContactInfo = memberContactInfo;
	}

	public void setBranchInfoList(List<BranchInfo> branchInfoList) {
		this.branchInfoList = branchInfoList;
	}

	public void setMemberAdressInfo(MemberAdressInfo memberAdressInfo) {
		this.memberAdressInfo = memberAdressInfo;
	}

	public void setLicenceInfo(LicenceInfo licenceInfo) {
		this.licenceInfo = licenceInfo;
	}

	public void setMemberStatus(String memberStatus) {
		this.memberStatus = memberStatus;
	}

	public void setMemberType(String memberType) {
		this.memberType = memberType;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}

		WarehouseInfo warehouseInfo = (WarehouseInfo) o;
		return Objects.equals(this.memberCode, warehouseInfo.memberCode)
						&& Objects.equals(this.memberTitle, warehouseInfo.memberTitle)
						&& Objects.equals(this.memberContactInfo, warehouseInfo.memberContactInfo)
						&& Objects.equals(this.branchInfoList, warehouseInfo.branchInfoList)
						&& Objects.equals(this.memberAdressInfo, warehouseInfo.memberAdressInfo)
						&& Objects.equals(this.licenceInfo, warehouseInfo.licenceInfo)
						&& Objects.equals(this.memberStatus, warehouseInfo.memberStatus)
						&& Objects.equals(this.memberType, warehouseInfo.memberType);
	}

	@Override
	public int hashCode() {
		return Objects.hash(memberCode, memberTitle, memberContactInfo, branchInfoList, memberAdressInfo, licenceInfo,
						memberStatus, memberType);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class WarehouseInfo {\n");

		sb.append("    memberCode: ").append(toIndentedString(memberCode)).append("\n");
		sb.append("    memberTitle: ").append(toIndentedString(memberTitle)).append("\n");
		sb.append("    memberContactInfo: ").append(toIndentedString(memberContactInfo)).append("\n");
		sb.append("    branchInfoList: ").append(toIndentedString(branchInfoList)).append("\n");
		sb.append("    memberAdressInfo: ").append(toIndentedString(memberAdressInfo)).append("\n");
		sb.append("    licenceInfo: ").append(toIndentedString(licenceInfo)).append("\n");
		sb.append("    memberStatus: ").append(toIndentedString(memberStatus)).append("\n");
		sb.append("    memberType: ").append(toIndentedString(memberType)).append("\n");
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
