package tr.com.mkk.mks.rest.api.v1.us.ld.model;

import java.util.Objects;

import javax.validation.Valid;
import javax.validation.constraints.Pattern;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Analyse
 */
public class Analyse {

	@JsonProperty("analyseName")
	private String analyseName = null;

	@JsonProperty("analyseResult")
	private String analyseResult = null;

	/**
	 * Get analyseName
	 * 
	 * @return analyseName
	 **/
	@JsonProperty("analyseName")
	@Schema(description = "")
	@Valid
	@Pattern(regexp="(.){1,100}")
	public String getAnalyseName() {
		return analyseName;
	}

	public void setAnalyseName(String analyseName) {
		this.analyseName = analyseName;
	}

	public Analyse analyseResult(String analyseResult) {
		this.analyseResult = analyseResult;
		return this;
	}

	/**
	 * Get analyseResult
	 * 
	 * @return analyseResult
	 **/
	@JsonProperty("analyseResult")
	@Schema(description = "")
	@Valid
	@Pattern(regexp="(.){1,400}")
	public String getAnalyseResult() {
		return analyseName;
	}

	public void setAnalyseResult(String analyseResult) {
		this.analyseResult = analyseResult;
	}

	@Override
	public boolean equals(java.lang.Object o) {
		if (Objects.equals(this, o)) {
			return true;
		}
		if (o == null || !Objects.equals(getClass(), o.getClass())) {
			return false;
		}

		Analyse analyse = (Analyse) o;
		return Objects.equals(this.analyseName, analyse.analyseName)
						&& Objects.equals(this.analyseResult, analyse.analyseResult);
	}

	@Override
	public int hashCode() {
		return Objects.hash(analyseName, analyseResult);
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("class Analyse {\n");

		sb.append("    analyseName: ").append(toIndentedString(analyseName)).append("\n");
		sb.append("    analyseResult: ").append(toIndentedString(analyseResult)).append("\n");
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
