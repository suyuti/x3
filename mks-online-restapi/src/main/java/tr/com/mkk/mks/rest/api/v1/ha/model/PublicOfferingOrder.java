package tr.com.mkk.mks.rest.api.v1.ha.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.Schema.RequiredMode;
import tr.com.mkk.mks.rest.api.v1.model.RequestHeader;

/**
 * PublicOfferingOrder
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-04-19T06:06:14.648613812Z[GMT]")
public class PublicOfferingOrder {
	@JsonProperty("requestHeader")
	private RequestHeader requestHeader = null;

	@JsonProperty("processDate")
	private String processDate = null;

	@JsonProperty("mbrCode")
	private String mbrCode = null;
	
	@JsonProperty("sdrInvsAccNo")
	private String sdrInvsAccNo = null;
	
	@JsonProperty("mic")
	private String mic = null;
	
	@JsonProperty("isin")
	private String isin = null;
	
	@JsonProperty("addDefCode")
	private String addDefCode = null;

	@JsonProperty("ordersInfo")
	private Orders ordersInfo = null;

	public PublicOfferingOrder requestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
		return this;
	}

	/**
	 * Get requestHeader
	 * 
	 * @return requestHeader
	 **/
	@JsonProperty("requestHeader")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public RequestHeader getRequestHeader() {
		return requestHeader;
	}

	public void setRequestHeader(RequestHeader requestHeader) {
		this.requestHeader = requestHeader;
	}

	public PublicOfferingOrder processDate(String processDate) {
		this.processDate = processDate;
		return this;
	}

	/**
	 * Get processDate
	 * 
	 * @return processDate
	 **/
	@JsonProperty("processDate")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "(19([0-9]{2})|2([0-9]{3}))(0[1-9]|1[0-2])(0[1-9]|[1,2][0-9]|3[0-1])")
	public String getProcessDate() {
		return processDate;
	}

	public void setProcessDate(String processDate) {
		this.processDate = processDate;
	}

	public PublicOfferingOrder isin(String isin) {
		this.isin = isin;
		return this;
	}

	/**
	 * Get isin
	 * 
	 * @return isin
	 **/
	@JsonProperty("isin")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "[A-Z0-9]{12}")
	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}
 
 

	public PublicOfferingOrder addDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
		return this;
	}

	/**
	 * Get addDefCode
	 * 
	 * @return addDefCode
	 **/
	@JsonProperty("addDefCode")
	@Schema(description = "")
	@Pattern(regexp = "[A-Z0-9]*")
	@Size(max = 9)
	public String getAddDefCode() {
		return addDefCode;
	}

	public void setAddDefCode(String addDefCode) {
		this.addDefCode = addDefCode;
	}

	public PublicOfferingOrder ordersInfo(Orders ordersInfo) {
		this.ordersInfo = ordersInfo;
		return this;
	}

	/**
	 * Get orderInfo
	 * 
	 * @return orderInfo
	 **/
	@JsonProperty("ordersInfo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Valid
	public Orders getOrdersInfo() {
		return ordersInfo;
	}

	public void setOrdersInfo(Orders ordersInfo) {
		this.ordersInfo = ordersInfo;
	}

	@JsonProperty("mic")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "[A-Z]{4}")
	public String getMic() {
		return mic;
	}

	public void setMic(String mic) {
		this.mic = mic;
	}
	
	@JsonProperty("mbrCode")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "[A-Z0-9]*")
	@Size(min = 3, max = 8)
	public String getMbrCode() {
		return mbrCode;
	}

	public void setMbrCode(String mbrCode) {
		this.mbrCode = mbrCode;
	}

	
	@JsonProperty("sdrInvsAccNo")
	@Schema(requiredMode = RequiredMode.REQUIRED, description = "")
	@NotNull
	@Pattern(regexp = "[A-Z0-9]*")
	@Size(min = 1, max = 15)
	public String getSdrInvsAccNo() {
		return sdrInvsAccNo;
	}

	public void setSdrInvsAccNo(String sdrInvsAccNo) {
		this.sdrInvsAccNo = sdrInvsAccNo;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}
		PublicOfferingOrder publicOfferingOrder = (PublicOfferingOrder) o;
		return Objects.equals(this.requestHeader, publicOfferingOrder.requestHeader) &&
		        Objects.equals(this.processDate, publicOfferingOrder.processDate) &&
		        Objects.equals(this.mbrCode, publicOfferingOrder.mbrCode) &&
		        Objects.equals(this.sdrInvsAccNo, publicOfferingOrder.sdrInvsAccNo) &&
		        Objects.equals(this.mic, publicOfferingOrder.mic) &&
		        Objects.equals(this.isin, publicOfferingOrder.isin) &&
		        Objects.equals(this.addDefCode, publicOfferingOrder.addDefCode) &&
		        Objects.equals(this.ordersInfo, publicOfferingOrder.ordersInfo);
	}

	@Override
	public int hashCode() {
		return Objects.hash(requestHeader, processDate,mbrCode,sdrInvsAccNo,mic, isin, addDefCode, ordersInfo);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class PublicOfferingOrder {\n");

		sb.append("    requestHeader: ").append(toIndentedString(requestHeader)).append("\n");
		sb.append("    processDate: ").append(toIndentedString(processDate)).append("\n");
		sb.append("    mbrCode: ").append(toIndentedString(mbrCode)).append("\n");
		sb.append("    sdrInvsAccNo: ").append(toIndentedString(sdrInvsAccNo)).append("\n");
		sb.append("    mic: ").append(toIndentedString(mic)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    addDefCode: ").append(toIndentedString(addDefCode)).append("\n");
		sb.append("    orderInfo: ").append(toIndentedString(ordersInfo)).append("\n");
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
