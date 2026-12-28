package tr.com.mkk.mks.external.client.rest.model;

import java.io.Serializable;
import java.util.concurrent.ConcurrentMap;

import com.google.gson.Gson;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;

public class RestRequest implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private Header header;
	private ConcurrentMap<String, String> parameters;

	public Header getHeader() {
		return header;
	}

	public void setHeader(Header header) {
		this.header = header;
	}

	public ConcurrentMap<String, String> getParameters() {
		return parameters;
	}

	public void setParameters(ConcurrentMap<String, String> parameters) {
		this.parameters = parameters;
	}
	
	public static RestRequest imposeFromJson(String jsonStr) {
		return new Gson().fromJson(jsonStr, RestRequest.class);
	}
	
	public SP convert2SP() throws KSPException {
		SP spOut = new SP();
		try {
			spOut.setServiceName(MksServiceEnum.valueOf(header.getServiceName()));
			spOut.put(KSPConstants.MESSAGE_PARAM_MSG_CHANNEL        , header.getChannel());
			spOut.put(KSPConstants.MESSAGE_PARAM_SENDER_USER        , header.getUserCode());
			spOut.put(KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE , Tools.defaultIfEmpty(header.getMemberCode(), KSPConstants.MKK_CODE));
			spOut.put(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE   , header.getSenderReference());
			spOut.put(KSPConstants.MESSAGE_PARAM_RECEIVER           , KSPConstants.MKK_CODE);

			// Service Parameters
			spOut.putAll(parameters);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}
}