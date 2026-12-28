package tr.com.mkk.mks.rest.api.v1.ttd.turib.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AdressInfo {

	@JsonProperty("countyCode")
	private String countyCode = null;

	@JsonProperty("address")
	private String address = null;

	@JsonProperty("cityCode")
	private String cityCode = null;
	
	/**
	 * 
	 * @param countyCode
	 * @return
	 */
	public AdressInfo countyCode(String countyCode) {
		this.countyCode = countyCode;
		return this;
	}
	
	/**
	 * 
	 * @param address
	 * @return
	 */
	public AdressInfo address(String address) {
		this.address = address;
		return this;
	}
	
	/**
	 * 
	 * @param cityCode
	 * @return
	 */
	public AdressInfo cityCode(String cityCode) {
		this.cityCode = cityCode;
		return this;
	}

	public String getCountyCode() {
		return countyCode;
	}
	
	public String getAddress() {
		return address;
	}
	
	public String getCityCode() {
		return cityCode;
	}

	public void setCountyCode(String countyCode) {
		this.countyCode = countyCode;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public void setCityCode(String cityCode) {
		this.cityCode = cityCode;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}

		AdressInfo adressInfo = (AdressInfo) o;

		return Objects.equals(this.countyCode, adressInfo.countyCode)
						&& Objects.equals(this.address, adressInfo.address)
						&& Objects.equals(this.cityCode, adressInfo.cityCode);
	}

	@Override
	public int hashCode() {
		return Objects.hash(countyCode, address, cityCode);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class AdressInfo {\n");

		sb.append("    countyCode: ").append(toIndentedString(countyCode)).append("\n");
		sb.append("    address: ").append(toIndentedString(address)).append("\n");
		sb.append("    cityCode: ").append(toIndentedString(cityCode)).append("\n");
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
