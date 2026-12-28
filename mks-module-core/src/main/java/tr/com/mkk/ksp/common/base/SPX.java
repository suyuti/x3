package tr.com.mkk.ksp.common.base;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import org.apache.commons.lang3.StringUtils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class SPX {

	private String serviceName;
	private ConcurrentMap<String, String> headerParameters;
	private ConcurrentMap<String, String> serviceParameters;
	private ConcurrentMap<String, List<Map<String, String>>> listParameters;

	public SPX() {
		headerParameters  = new ConcurrentHashMap<>();
		serviceParameters = new ConcurrentHashMap<>();
		listParameters    = new ConcurrentHashMap<>();
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	// --------------------------------------------- GET METHODS ------------------------------------------------------------//
	public String getAsString(String key) {
		if (!serviceParameters.containsKey(key))
			return null;

		return serviceParameters.get(key);
	}

	public boolean getAsBoolean(String key) {
		String valueStr = getAsString(key);
		if(StringUtils.isNotBlank(valueStr))
			return valueStr.equals("1") || valueStr.equalsIgnoreCase("TRUE");
		else
			return false;
	}

	public BigDecimal getAsBigdecimal(String key) {
		return StringUtils.isBlank(getAsString(key)) ? BigDecimal.ZERO : new BigDecimal(getAsString(key));
	}

	public String getAsString(String key, int rowNum, String columKey) {
		if (!listParameters.containsKey(key))
			return "";

		try {
			return listParameters.get(key).get(rowNum).get(columKey);
		}
		catch (IndexOutOfBoundsException e) { // Not exists row or column
			return null;
		}
	}

	public boolean getAsBoolean(String key, int rowNum, String columKey) {
		String valueStr = getAsString(key, rowNum, columKey);
		if(StringUtils.isNotBlank(valueStr))
			return valueStr.equals("1") || valueStr.equalsIgnoreCase("TRUE");
		else
			return false;
	}

	public BigDecimal getAsBigdecimal(String key, int rowNum, String columKey) {
		String valueStr = getAsString(key, rowNum, columKey);
		return (StringUtils.isBlank(valueStr)) ? BigDecimal.valueOf(0) : new BigDecimal(valueStr);
	}

	public int getSize(String key) {
		List<Map<String, String>> tempList = listParameters.get(key);
		return tempList == null ? 0 : tempList.size();
	}

	// --------------------------------------------- PUT METHODS ------------------------------------------------------------//
	public SPX put(String key, String value) {
		serviceParameters.put(key, value);
		return this;
	}

	public SPX put(String key, boolean booleanValue) {
		serviceParameters.put(key, String.valueOf(booleanValue));
		return this;
	}

	public SPX put(String key, BigDecimal bigDecimalValue) {
		serviceParameters.put(key, String.valueOf(bigDecimalValue));
		return this;
	}

	public SPX put(String key, List<Map<String, String>> listParam) {
		listParameters.put(key, listParam);
		return this;
	}

	public SPX put(String key, int rowNum, String columKey, String value) {
		listParameters.putIfAbsent(key, new ArrayList<>());
		
		try {
			listParameters.get(key).get(rowNum);
		}
		catch (IndexOutOfBoundsException e) {
			listParameters.get(key).add(rowNum, new HashMap<>());
		}

		listParameters.get(key).get(rowNum).put(columKey, value);

		return this;
	}

	public SPX put(String key, int rowNum, String columKey, boolean booleanValue) {
		return put(key, rowNum, columKey, String.valueOf(booleanValue));
	}

	public SPX put(String key, int rowNum, String columKey, BigDecimal bigDecimalValue) {
		return put(key, rowNum, columKey, String.valueOf(bigDecimalValue));
	}

	public ConcurrentMap<String, String> getHeaderParameters() {
		return headerParameters;
	}

	public ConcurrentMap<String, String> getServiceParameters() {
		return serviceParameters;
	}

	public ConcurrentMap<String, List<Map<String, String>>> getListParameters() {
		return listParameters;
	}

	public void setListParameters(ConcurrentMap<String, List<Map<String, String>>> listParameters) {
		this.listParameters = listParameters;
	}

	public void setHeaderParameters(ConcurrentMap<String, String> headerParameters) {
		this.headerParameters = headerParameters;
	}

	public void setServiceParameters(ConcurrentMap<String, String> serviceParameters) {
		this.serviceParameters = serviceParameters;
	}

	public List<String> getListParamKeyList() {
		if (listParameters != null)
			return new ArrayList<>(listParameters.keySet());
		else
			return new ArrayList<>();
	}

	public String getHeaderParamValue(String key) {
		return headerParameters.get(key);
	}

	public static SPX imposeFromJson(String jsonStr) {
		return new Gson().fromJson(jsonStr, SPX.class);
	}

	public String exposeAsJson() {
		return new GsonBuilder().setPrettyPrinting().create().toJson(this);
	}
}