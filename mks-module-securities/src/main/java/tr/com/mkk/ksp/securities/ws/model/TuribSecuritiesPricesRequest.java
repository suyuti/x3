package tr.com.mkk.ksp.securities.ws.model;

import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * PublicOfferingResultResponse
 */
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-10-20T14:43:39.733008840Z[GMT]")
public class TuribSecuritiesPricesRequest {

	@JsonProperty("statisticsDate")
	private String statisticsDate = null;
	
	@JsonProperty("pageNumber")
	private int pageNumber = 0;
	
	@JsonProperty("pageSize")
	private int pageSize = 0;
	

	public String getStatisticsDate() {
		return statisticsDate;
	}

	public void setStatisticsDate(String statisticsDate) {
		this.statisticsDate = statisticsDate;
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

	

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o))
			return true;

		if (o == null || !Objects.equals(getClass(), o.getClass()))
			return false;

		TuribSecuritiesPricesRequest turibSecuritiesPricesResponse = (TuribSecuritiesPricesRequest) o;
		return 	   Objects.equals(this.statisticsDate, 						turibSecuritiesPricesResponse.statisticsDate)
		        && Objects.equals(this.pageNumber, turibSecuritiesPricesResponse.pageNumber)
		        && Objects.equals(this.pageSize, turibSecuritiesPricesResponse.pageSize);
	}

	@Override
	public int hashCode() {
		return Objects.hash(statisticsDate, pageNumber, pageSize,pageNumber);
	}


}
