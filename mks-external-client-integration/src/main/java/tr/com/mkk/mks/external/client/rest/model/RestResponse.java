package tr.com.mkk.mks.external.client.rest.model;

import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import com.google.gson.GsonBuilder;

import tr.com.mkk.ksp.common.base.SP;

public class RestResponse implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private Header header;
	private ConcurrentMap<String, String> result;

	@SuppressWarnings("unchecked")
	public RestResponse(Header header, SP resultSP) {
		this.header = header;
		result = new ConcurrentHashMap<>();
		result.putAll(resultSP.getInternalHashMap());
	}
	
	public Header getHeader() {
		return header;
	}

	public void setHeader(Header header) {
		this.header = header;
	}

	public ConcurrentMap<String, String> getResult() {
		return result;
	}

	public void setResult(ConcurrentMap<String, String> result) {
		this.result = result;
	}

	public String exposeAsJson() {
		return new GsonBuilder().setPrettyPrinting().create().toJson(this);
	}
}