package tr.com.mkk.ksp.securities.ws.model;

import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * PublicOfferingResultResponse
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-10-20T14:43:39.733008840Z[GMT]")
public class TuribSecuritiesPricesResponse {

	@JsonProperty("code")
	private String code = null;

	@JsonProperty("message")
	private String message = null;

	@JsonProperty("isinPriceList")
	private List<IsinPrice> isinPriceList = null;
	
	@JsonProperty("pageNumber")
	private int pageNumber = 0;
	
	@JsonProperty("pageSize")
	private int pageSize = 0;
	
	@JsonProperty("totalPages")
	private int totalPages = 0;
	
	
	@JsonProperty("totalElements")
	private int totalElements = 0;
	
	@JsonProperty("numberOfElements")
	private int numberOfElements = 0;
	
	@JsonProperty("last")
	private boolean last = false;
	
	@JsonProperty("first")
	private boolean first = false;
	
	
	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public List<IsinPrice> getIsinPriceList() {
		return isinPriceList;
	}

	public void setIsinPriceList(List<IsinPrice> isinPriceList) {
		this.isinPriceList = isinPriceList;
	}

	public int getPageNumber() {
		return pageNumber;
	}

	public void setPageNumber(int pageNumber) {
		this.pageNumber = pageNumber;
	}

	public int getPageSize() {
		return pageSize;
	}

	public void setPageSize(int pageSize) {
		this.pageSize = pageSize;
	}

	public int getTotalPages() {
		return totalPages;
	}

	public void setTotalPages(int totalPages) {
		this.totalPages = totalPages;
	}

	public int getTotalElements() {
		return totalElements;
	}

	public void setTotalElements(int totalElements) {
		this.totalElements = totalElements;
	}

	public int getNumberOfElements() {
		return numberOfElements;
	}

	public void setNumberOfElements(int numberOfElements) {
		this.numberOfElements = numberOfElements;
	}

	public boolean getLast() {
		return last;
	}

	public void setLast(boolean last) {
		this.last = last;
	}

	public boolean getFirst() {
		return first;
	}

	public void setFirst(boolean first) {
		this.first = first;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;

		TuribSecuritiesPricesResponse turibSecuritiesPricesResponse = (TuribSecuritiesPricesResponse) o;
		return 	   Objects.equals(this.code, 						turibSecuritiesPricesResponse.code)
		        && Objects.equals(this.message, 							turibSecuritiesPricesResponse.message)
		        && Objects.equals(this.isinPriceList, turibSecuritiesPricesResponse.isinPriceList)
		        && Objects.equals(this.pageNumber, turibSecuritiesPricesResponse.pageNumber)
		        && Objects.equals(this.pageSize, turibSecuritiesPricesResponse.pageSize)
		        && Objects.equals(this.totalPages, turibSecuritiesPricesResponse.totalPages)
		        && Objects.equals(this.totalElements, turibSecuritiesPricesResponse.totalElements)
		        && Objects.equals(this.numberOfElements, turibSecuritiesPricesResponse.numberOfElements)
		        && Objects.equals(this.last, turibSecuritiesPricesResponse.last)
		        && Objects.equals(this.first, turibSecuritiesPricesResponse.first);
	}

	@Override
	public int hashCode() {
		return Objects.hash(code, message, isinPriceList,pageNumber, pageSize, totalPages,totalElements,numberOfElements,last,first);
	}


}
