package tr.com.mkk.ksp.securities.ws.model;

import java.math.BigDecimal;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * IsinPrice
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-10-20T14:43:39.733008840Z[GMT]")
public class IsinPrice {

	@JsonProperty("isin")
	private String isin = null;

	@JsonProperty("additionalInfo")
	private String additionalInfo = null;

	
	@JsonProperty("closingPrice")
	private BigDecimal closingPrice = null;
	
	@JsonProperty("vwap")
	private BigDecimal vwap = null;
	

	public String getIsin() {
		return isin;
	}

	public void setIsin(String isin) {
		this.isin = isin;
	}

	public String getAdditionalInfo() {
		return additionalInfo;
	}

	public void setAdditionalInfo(String additionalInfo) {
		this.additionalInfo = additionalInfo;
	}

	public BigDecimal getClosingPrice() {
		return closingPrice;
	}

	public void setClosingPrice(BigDecimal closingPrice) {
		this.closingPrice = closingPrice;
	}

	public BigDecimal getVwap() {
		return vwap;
	}

	public void setVwap(BigDecimal vwap) {
		this.vwap = vwap;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;

		IsinPrice isinPrice = (IsinPrice) o;
		return 	   Objects.equals(this.isin, 		isinPrice.isin)
		        && Objects.equals(this.additionalInfo, isinPrice.additionalInfo)
		        && Objects.equals(this.closingPrice, isinPrice.closingPrice)
		        && Objects.equals(this.vwap, isinPrice.vwap);
	}

	@Override
	public int hashCode() {
		return Objects.hash(isin, additionalInfo, closingPrice,vwap);
	}


}
