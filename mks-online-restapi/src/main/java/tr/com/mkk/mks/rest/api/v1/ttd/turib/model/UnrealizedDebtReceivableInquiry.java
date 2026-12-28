package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;

public class UnrealizedDebtReceivableInquiry {

	@JsonProperty("mbrId")
	private String mbrId = null;

	@JsonProperty("mbrAccNo")
	private String mbrAccNo = null;

	@JsonProperty("isin")
	private String isin = null;

	@JsonProperty("vlEndDate")
	private String vlEndDate = null;

	@JsonProperty("addDefCode")
	private String addDefCode = null;

	@JsonProperty("debitAndCredit")
	private String debitAndCredit = null;
	
	@JsonProperty("remainder")
	private String remainder = null;

	/**
	 * 
	 * @param mbrId
	 * @return
	 */
	public UnrealizedDebtReceivableInquiry mbrId(String mbrId) {
		this.mbrId = mbrId;
		return this;
	}

	/**
	 * Get mbrId
	 * 
	 * @return mbrId
	 **/
	@JsonProperty("mbrId")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Member Id", example = "TRQTPP2")
	public String getMbrId() {
		return mbrId;
	}

	/**
	 * @param mbrId the mbrId to set
	 */
	public void setMbrId(String mbrId) {
		this.mbrId = mbrId;
	}

	/**
	 * 
	 * @param mbrAccNo
	 * @return
	 */
	public UnrealizedDebtReceivableInquiry mbrAccNo(String mbrAccNo) {
		this.mbrAccNo = mbrAccNo;
		return this;
	}

	/**
	 * Get memberCode
	 * 
	 * @return memberCode
	 **/
	@JsonProperty("mbrAccNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Member Account No", example = "23240258866")
	public String getMbrAccNo() {
		return mbrAccNo;
	}

	/**
	 * @param mbrAccNo the mbrAccNo to set
	 */
	public void setMbrAccNo(String mbrAccNo) {
		this.mbrAccNo = mbrAccNo;
	}

	/**
	 * 
	 * @param isin
	 * @return
	 */
	public UnrealizedDebtReceivableInquiry isin(String isin) {
		this.isin = isin;
		return this;
	}

	/**
	 * Get isin
	 * 
	 * @return isin
	 **/
	@JsonProperty("isin")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Isin", example = "TRYACMD00028")
	public String getIsin() {
		return isin;
	}

	/**
	 * @param isin the isin to set
	 */
	public void setIsin(String isin) {
		this.isin = isin;
	}

	/**
	 * 
	 * @param vlEndDate
	 * @return
	 */
	public UnrealizedDebtReceivableInquiry vlEndDate(String vlEndDate) {
		this.vlEndDate = vlEndDate;
		return this;
	}

	/**
	 * Get vlEndDate
	 * 
	 * @return vlEndDate
	 **/
	@JsonProperty("vlEndDate")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Valor Date", example = "20230101")
	public String getVlEndDate() {
		return vlEndDate;
	}

	/**
	 * @param vlEndDate the vlEndDate to set
	 */
	public void setVlEndDate(String vlEndDate) {
		this.vlEndDate = vlEndDate;
	}

	/**
	 * 
	 * @param addDefCode
	 * @return
	 */
	public UnrealizedDebtReceivableInquiry addDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
		return this;
	}

	/**
	 * @return addDefCode
	 **/
	@JsonProperty("addDefCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Additional Definition Code", example = "AXXY621")
	@Size(max = 9)
	public String getAddDefCode() {
		return addDefCode;
	}

	/**
	 * @param addDefCode the addDefCode to set
	 */
	public void setAddDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
	}

	/**
	 * 
	 * @param debitAndCredit
	 * @return
	 */
	public UnrealizedDebtReceivableInquiry debitAndCredit(String debitAndCredit) {
		this.debitAndCredit = debitAndCredit;
		return this;
	}

	/**
	 * @return the debitAndCredit
	 */
	@JsonProperty("debitAndCredit")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Debit And Credit Info", example = "A")
	public String getDebitAndCredit() {
		return debitAndCredit;
	}

	/**
	 * @param debitAndCredit the debitAndCredit to set
	 */
	public void setDebitAndCredit(String debitAndCredit) {
		this.debitAndCredit = debitAndCredit;
	}
	
	/**
	 * Get remainder
	 * 
	 * @return remainder
	 **/
	@JsonProperty("remainder")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "Remainder", example = "123132")
	public String getRemainder() {
		return remainder;
	}

	/**
	 * @param remainder the remainder to set
	 */
	public void setRemainder(String remainder) {
		this.remainder = remainder;
	}

	/**
	 * 
	 * @param remainder
	 * @return
	 */
	public UnrealizedDebtReceivableInquiry remainder(String remainder) {
		this.remainder = remainder;
		return this;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;

		UnrealizedDebtReceivableInquiry unrealizedDebtReceivableInquiry = (UnrealizedDebtReceivableInquiry) o;
		return 	   Objects.equals(this.mbrId, 			unrealizedDebtReceivableInquiry.mbrId)
		        && Objects.equals(this.mbrAccNo, 		unrealizedDebtReceivableInquiry.mbrAccNo)
		        && Objects.equals(this.isin, 			unrealizedDebtReceivableInquiry.isin)
		        && Objects.equals(this.vlEndDate, 		unrealizedDebtReceivableInquiry.vlEndDate)
		        && Objects.equals(this.addDefCode, 		unrealizedDebtReceivableInquiry.addDefCode)
		        && Objects.equals(this.debitAndCredit,  unrealizedDebtReceivableInquiry.debitAndCredit)
				&& Objects.equals(this.remainder,  		unrealizedDebtReceivableInquiry.remainder);

	}

	@Override
	public int hashCode() {
		return Objects.hash(mbrId, mbrAccNo, isin, vlEndDate, addDefCode, debitAndCredit, remainder);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();

		sb.append("class UnrealizedDebtReceivableInquiry {\n");
		sb.append("    mbrId: ").append(toIndentedString(mbrId)).append("\n");
		sb.append("    mbrAccNo: ").append(toIndentedString(mbrAccNo)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    vlEndDate: ").append(toIndentedString(vlEndDate)).append("\n");
		sb.append("    addDefCode: ").append(toIndentedString(addDefCode)).append("\n");
		sb.append("    debitAndCredit: ").append(toIndentedString(debitAndCredit)).append("\n");
		sb.append("    remainder: ").append(toIndentedString(remainder)).append("\n");
		sb.append("}");

		return sb.toString();
	}

	/**
	 * Convert the given object to string with each line indented by 4 spaces (except the first line).
	 */
	private String toIndentedString(java.lang.Object o) {
		if (o == null)
			return "null";

		return o.toString().replace("\n", "\n    ");
	}

}
