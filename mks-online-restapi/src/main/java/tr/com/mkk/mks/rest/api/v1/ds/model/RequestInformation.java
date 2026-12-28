package tr.com.mkk.mks.rest.api.v1.ds.model;

import java.util.Objects;

import javax.validation.Valid;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

public class RequestInformation {
	
	@JsonProperty("orderId")
	private String orderId = null;
	
	@JsonProperty("requestStat")
	private String requestStat = null;
	
	@JsonProperty("idNo")
	private String idNo = null;
	
	@JsonProperty("firstName")
	private String firstName = null;
	
	@JsonProperty("lastName")
	private String lastName = null;
	
	@JsonProperty("title")
	private String title = null;
	
	@JsonProperty("deliveryMethod")
	private String deliveryMethod = null;
	
	@JsonProperty("address")
	private String address = null;
	
	@JsonProperty("county")
	private String county = null;
	
	@JsonProperty("city")
	private String city = null;
	
	@JsonProperty("country")
	private String country = null;
	
	@JsonProperty("mobile")
	private String mobile = null;
	
	@JsonProperty("email")
	private String email = null;
	
	@JsonProperty("isin")
	private String isin = null;
	
	@JsonProperty("isinDesc")
	private String isinDesc = null;
	
	@JsonProperty("requestAmount")
	private String requestAmount = null;

	public RequestInformation orderId(String orderId) {
		this.orderId = orderId;
		return this;
	}
	
	public RequestInformation requestStat(String requestStat) {
		this.requestStat = requestStat;
		return this;
	}
	
	public RequestInformation idNo(String idNo) {
		this.idNo = idNo;
		return this;
	}
	
	public RequestInformation firstName(String firstName) {
		this.firstName = firstName;
		return this;
	}
	
	public RequestInformation lastName(String lastName) {
		this.lastName = lastName;
		return this;
	}
	
	public RequestInformation title(String title) {
		this.title = title;
		return this;
	}
	
	public RequestInformation deliveryMethod(String deliveryMethod) {
		this.deliveryMethod = deliveryMethod;
		return this;
	}
	
	public RequestInformation address(String address) {
		this.address = address;
		return this;
	}
	
	public RequestInformation county(String county) {
		this.county = county;
		return this;
	}
	
	public RequestInformation city(String city) {
		this.city = city;
		return this;
	}
	
	public RequestInformation country(String country) {
		this.country = country;
		return this;
	}
	
	public RequestInformation mobile(String mobile) {
		this.mobile = mobile;
		return this;
	}
	
	public RequestInformation email(String email) {
		this.email = email;
		return this;
	}
	
	public RequestInformation isin(String isin) {
		this.isin = isin;
		return this;
	}
	
	public RequestInformation isinDesc(String isinDesc) {
		this.isinDesc = isinDesc;
		return this;
	}
	
	public RequestInformation requestAmount(String requestAmount) {
		this.requestAmount = requestAmount;
		return this;
	}
	
	/**
	 * Get orderId
	 * 
	 * @return orderId
	 **/
	@JsonProperty("orderId")
	@Schema(description = "")
	@Valid
	public String getOrderId() {
		return orderId;
	}
	
	/**
	 * Get requestStat
	 * 
	 * @return requestStat
	 **/
	@JsonProperty("requestStat")
	@Schema(description = "")
	@Valid
	public String getRequestStat() {
		return requestStat;
	}
	
	/**
	 * Get idNo
	 * 
	 * @return idNo
	 **/
	@JsonProperty("idNo")
	@Schema(description = "")
	@Valid
	public String getIdNo() {
		return idNo;
	}
	
	/**
	 * Get firstName
	 * 
	 * @return firstName
	 **/
	@JsonProperty("firstName")
	@Schema(description = "")
	@Valid
	public String getFirstName() {
		return firstName;
	}
	
	/**
	 * Get lastName
	 * 
	 * @return lastName
	 **/
	@JsonProperty("lastName")
	@Schema(description = "")
	@Valid
	public String getLastName() {
		return lastName;
	}
	
	/**
	 * Get title
	 * 
	 * @return title
	 **/
	@JsonProperty("title")
	@Schema(description = "")
	@Valid
	public String getTitle() {
		return title;
	}
	
	/**
	 * Get deliveryMethod
	 * 
	 * @return deliveryMethod
	 **/
	@JsonProperty("deliveryMethod")
	@Schema(description = "")
	@Valid
	public String getDeliveryMethod() {
		return deliveryMethod;
	}
	
	/**
	 * Get address
	 * 
	 * @return address
	 **/
	@JsonProperty("address")
	@Schema(description = "")
	@Valid
	public String getAddress() {
		return address;
	}
	
	/**
	 * Get county
	 * 
	 * @return county
	 **/
	@JsonProperty("county")
	@Schema(description = "")
	@Valid
	public String getCounty() {
		return county;
	}
	
	/**
	 * Get city
	 * 
	 * @return city
	 **/
	@JsonProperty("city")
	@Schema(description = "")
	@Valid
	public String getCity() {
		return city;
	}
	
	/**
	 * Get country
	 * 
	 * @return country
	 **/
	@JsonProperty("country")
	@Schema(description = "")
	@Valid
	public String getCountry() {
		return country;
	}
	
	/**
	 * Get mobile
	 * 
	 * @return mobile
	 **/
	@JsonProperty("mobile")
	@Schema(description = "")
	@Valid
	public String getMobile() {
		return mobile;
	}
	
	/**
	 * Get email
	 * 
	 * @return email
	 **/
	@JsonProperty("email")
	@Schema(description = "")
	@Valid
	public String getEmail() {
		return email;
	}
	
	/**
	 * Get isin
	 * 
	 * @return isin
	 **/
	@JsonProperty("isin")
	@Schema(description = "")
	@Valid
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
	@Valid
	public String getIsinDesc() {
		return isinDesc;
	}
	
	/**
	 * Get requestAmount
	 * 
	 * @return requestAmount
	 **/
	@JsonProperty("requestAmount")
	@Schema(description = "")
	@Valid
	public String getRequestAmount() {
		return requestAmount;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public void setRequestStat(String requestStat) {
		this.requestStat = requestStat;
	}

	public void setIdNo(String idNo) {
		this.idNo = idNo;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public void setDeliveryMethod(String deliveryMethod) {
		this.deliveryMethod = deliveryMethod;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public void setCounty(String county) {
		this.county = county;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public void setIsinDesc(String isinDesc) {
		this.isinDesc = isinDesc;
	}

	public void setRequestAmount(String requestAmount) {
		this.requestAmount = requestAmount;
	}
	
	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}

		RequestInformation requestInformation = (RequestInformation) o;
		return Objects.equals(this.orderId, requestInformation.orderId)
				&& Objects.equals(this.requestStat, requestInformation.requestStat)
				&& Objects.equals(this.idNo, requestInformation.idNo)
				&& Objects.equals(this.firstName, requestInformation.firstName)
				&& Objects.equals(this.lastName, requestInformation.lastName)
				&& Objects.equals(this.title, requestInformation.title)
				&& Objects.equals(this.deliveryMethod, requestInformation.deliveryMethod)
				&& Objects.equals(this.address, requestInformation.address)
				&& Objects.equals(this.county, requestInformation.county)
				&& Objects.equals(this.city, requestInformation.city)
				&& Objects.equals(this.country, requestInformation.country)
				&& Objects.equals(this.mobile, requestInformation.mobile)
				&& Objects.equals(this.email, requestInformation.email)
				&& Objects.equals(this.isin, requestInformation.isin)
				&& Objects.equals(this.isinDesc, requestInformation.isinDesc)
				&& Objects.equals(this.requestAmount, requestInformation.requestAmount);
	}

	@Override
	public int hashCode() {
		return Objects.hash(orderId, requestStat, idNo, firstName, lastName, title, deliveryMethod, address, county,
				city, country, mobile, email, isin, isinDesc, requestAmount);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class RequestInformation {\n");

		sb.append("    orderId: ").append(toIndentedString(orderId)).append("\n");
		sb.append("    requestStat: ").append(toIndentedString(requestStat)).append("\n");
		sb.append("    idNo: ").append(toIndentedString(idNo)).append("\n");
		sb.append("    firstName: ").append(toIndentedString(firstName)).append("\n");
		sb.append("    lastName: ").append(toIndentedString(lastName)).append("\n");
		sb.append("    title: ").append(toIndentedString(title)).append("\n");
		sb.append("    deliveryMethod: ").append(toIndentedString(deliveryMethod)).append("\n");
		sb.append("    address: ").append(toIndentedString(address)).append("\n");
		sb.append("    county: ").append(toIndentedString(county)).append("\n");
		sb.append("    city: ").append(toIndentedString(city)).append("\n");
		sb.append("    country: ").append(toIndentedString(country)).append("\n");
		sb.append("    mobile: ").append(toIndentedString(mobile)).append("\n");
		sb.append("    email: ").append(toIndentedString(email)).append("\n");
		sb.append("    isin: ").append(toIndentedString(isin)).append("\n");
		sb.append("    isinDesc: ").append(toIndentedString(isinDesc)).append("\n");
		sb.append("    requestAmount: ").append(toIndentedString(requestAmount)).append("\n");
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
