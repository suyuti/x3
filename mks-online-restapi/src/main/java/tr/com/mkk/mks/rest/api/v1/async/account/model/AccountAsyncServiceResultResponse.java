package tr.com.mkk.mks.rest.api.v1.async.account.model;

import java.math.BigDecimal;
import java.util.Objects;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

/**
 * AccountAsyncServiceResultResponse
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-01-31T13:31:15.708826994Z[GMT]")
public class AccountAsyncServiceResultResponse {
	
	@JsonProperty("responseCode")
	private String responseCode = null;

	@JsonProperty("responseDesc")
	private String responseDesc = null;

	@JsonProperty("referenceKey")
	private String referenceKey = null;

	@JsonProperty("processDate")
	private String processDate = null;

	@JsonProperty("memberId")
	private String memberId = null;

	@JsonProperty("serviceName")
	private String serviceName = null;

	@JsonProperty("orderId")
	private BigDecimal orderId = null;

	@JsonProperty("createInvestorResult")
	private CreateInvestorResult createInvestorResult = null;
	
	@JsonProperty("matchIdentitiesResult")
	private MatchIdentitiesResult matchIdentitiesResult = null;
	
	@JsonProperty("notifyChangeOfQualificationStat")
	private NotifyChangeOfQualificationStat notifyChangeOfQualificationStat = null;
	
	@JsonProperty("updateInvestorResult")
	private UpdateInvestorResult updateInvestorResult = null;


	public AccountAsyncServiceResultResponse responseCode(String responseCode) {
		this.responseCode = responseCode;
		return this;
	}
	
	public AccountAsyncServiceResultResponse responseDesc(String responseDesc) {
		this.responseDesc = responseDesc;
		return this;
	}
	
	public AccountAsyncServiceResultResponse referenceKey(String referenceKey) {
		this.referenceKey = referenceKey;
		return this;
	}
	
	public AccountAsyncServiceResultResponse processDate(String processDate) {
		this.processDate = processDate;
		return this;
	}
	
	public AccountAsyncServiceResultResponse memberId(String memberId) {
		this.memberId = memberId;
		return this;
	}
	
	public AccountAsyncServiceResultResponse serviceName(String serviceName) {
		this.serviceName = serviceName;
		return this;
	}
	
	public AccountAsyncServiceResultResponse orderId(BigDecimal orderId) {
		this.orderId = orderId;
		return this;
	}
	
	public AccountAsyncServiceResultResponse createInvestorResult(CreateInvestorResult createInvestorResult) {
		this.createInvestorResult = createInvestorResult;
		return this;
	}
	
	public AccountAsyncServiceResultResponse matchIdentitiesResult(MatchIdentitiesResult matchIdentitiesResult) {
		this.matchIdentitiesResult = matchIdentitiesResult;
		return this;
	}
	
	public AccountAsyncServiceResultResponse notifyChangeOfQualificationStat(NotifyChangeOfQualificationStat notifyChangeOfQualificationStat) {
		this.notifyChangeOfQualificationStat = notifyChangeOfQualificationStat;
		return this;
	}
	
	public AccountAsyncServiceResultResponse updateInvestorResult(UpdateInvestorResult updateInvestorResult) {
		this.updateInvestorResult = updateInvestorResult;
		return this;
	}

	/**
	 * Get responseCode
	 * 
	 * @return responseCode
	 **/
	@JsonProperty("responseCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "[A-Z0-9]*")
	@Size(min = 3, max = 5)
	public String getResponseCode() {
		return responseCode;
	}
	
	/**
	 * Get responseDesc
	 * 
	 * @return responseDesc
	 **/
	@JsonProperty("responseDesc")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Size(max = 255)
	public String getResponseDesc() {
		return responseDesc;
	}
	
	/**
	 * Get referenceKey
	 * 
	 * @return referenceKey
	 **/
	@JsonProperty("referenceKey")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@Size(max = 100)
	public String getReferenceKey() {
		return referenceKey;
	}
	
	/**
	 * Get processDate
	 * 
	 * @return processDate
	 **/
	@JsonProperty("processDate")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	public String getProcessDate() {
		return processDate;
	}
	
	/**
	 * Get memberId
	 * 
	 * @return memberId
	 **/
	@JsonProperty("memberId")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	public String getMemberId() {
		return memberId;
	}
	
	/**
	 * Get serviceName
	 * 
	 * @return serviceName
	 **/
	@JsonProperty("serviceName")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	public String getServiceName() {
		return serviceName;
	}
	
	/**
	 * Get orderId
	 * 
	 * @return orderId
	 **/
	@JsonProperty("orderId")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	public BigDecimal getOrderId() {
		return orderId;
	}
	
	/**
	 * Get createInvestorResult
	 * 
	 * @return createInvestorResult
	 **/
	@JsonProperty("createInvestorResult")
	@Schema(description = "")
	public CreateInvestorResult getCreateInvestorResult() {
		return createInvestorResult;
	}
	
	/**
	 * Get matchIdentitiesResult
	 * 
	 * @return matchIdentitiesResult
	 **/
	@JsonProperty("matchIdentitiesResult")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	public MatchIdentitiesResult getMatchIdentitiesResult() {
		return matchIdentitiesResult;
	}
	
	/**
	 * Get notifyChangeOfQualificationStat
	 * 
	 * @return notifyChangeOfQualificationStat
	 **/
	@JsonProperty("notifyChangeOfQualificationStat")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	public NotifyChangeOfQualificationStat getNotifyChangeOfQualificationStat() {
		return notifyChangeOfQualificationStat;
	}

	
	@JsonProperty("updateInvestorResult")
	public UpdateInvestorResult getUpdateInvestorResult() {
		return updateInvestorResult;
	}

	public void setResponseCode(String responseCode) {
		this.responseCode = responseCode;
	}
	
	public void setResponseDesc(String responseDesc) {
		this.responseDesc = responseDesc;
	}

	public void setReferenceKey(String referenceKey) {
		this.referenceKey = referenceKey;
	}

	public void setProcessDate(String processDate) {
		this.processDate = processDate;
	}

	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public void setOrderId(BigDecimal orderId) {
		this.orderId = orderId;
	}

	public void setCreateInvestorResult(CreateInvestorResult createInvestorResult) {
		this.createInvestorResult = createInvestorResult;
	}
	
	public void setMatchIdentitiesResult(MatchIdentitiesResult matchIdentitiesResult) {
		this.matchIdentitiesResult = matchIdentitiesResult;
	}
	
	public void setNotifyChangeOfQualificationStat(NotifyChangeOfQualificationStat notifyChangeOfQualificationStat) {
		this.notifyChangeOfQualificationStat = notifyChangeOfQualificationStat;
	}
	public void setUpdateInvestorResult(UpdateInvestorResult updateInvestorResult) {
		this.updateInvestorResult = updateInvestorResult;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		AccountAsyncServiceResultResponse accountAsyncServiceResultResponse = (AccountAsyncServiceResultResponse) o;
		return Objects.equals(this.responseCode, accountAsyncServiceResultResponse.responseCode)
				&& Objects.equals(this.responseDesc, accountAsyncServiceResultResponse.responseDesc)
				&& Objects.equals(this.referenceKey, accountAsyncServiceResultResponse.referenceKey)
				&& Objects.equals(this.processDate, accountAsyncServiceResultResponse.processDate)
				&& Objects.equals(this.memberId, accountAsyncServiceResultResponse.memberId)
				&& Objects.equals(this.serviceName, accountAsyncServiceResultResponse.serviceName)
				&& Objects.equals(this.orderId, accountAsyncServiceResultResponse.orderId)
				&& Objects.equals(this.createInvestorResult, accountAsyncServiceResultResponse.createInvestorResult)
				&& Objects.equals(this.matchIdentitiesResult, accountAsyncServiceResultResponse.matchIdentitiesResult)
				&& Objects.equals(this.notifyChangeOfQualificationStat, accountAsyncServiceResultResponse.notifyChangeOfQualificationStat)
				&& Objects.equals(this.updateInvestorResult, accountAsyncServiceResultResponse.updateInvestorResult);
	}

	@Override
	public int hashCode() {
		return Objects.hash(responseCode, responseDesc, referenceKey, processDate, memberId, serviceName, orderId,
				createInvestorResult, matchIdentitiesResult, notifyChangeOfQualificationStat,updateInvestorResult);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class AccountAsyncServiceResultResponse {\n");

		sb.append("    responseCode: ").append(toIndentedString(responseCode)).append("\n");
		sb.append("    responseDesc: ").append(toIndentedString(responseDesc)).append("\n");
		sb.append("    referenceKey: ").append(toIndentedString(referenceKey)).append("\n");
		sb.append("    processDate: ").append(toIndentedString(processDate)).append("\n");
		sb.append("    memberId: ").append(toIndentedString(memberId)).append("\n");
		sb.append("    serviceName: ").append(toIndentedString(serviceName)).append("\n");
		sb.append("    orderId: ").append(toIndentedString(orderId)).append("\n");
		sb.append("    createInvestorResult: ").append(toIndentedString(createInvestorResult)).append("\n");
		sb.append("    matchIdentitiesResult: ").append(toIndentedString(matchIdentitiesResult)).append("\n");
		sb.append("    notifyChangeOfQualificationStat: ").append(toIndentedString(notifyChangeOfQualificationStat)).append("\n");
		sb.append("    updateInvestorResult: ").append(toIndentedString(updateInvestorResult)).append("\n");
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
