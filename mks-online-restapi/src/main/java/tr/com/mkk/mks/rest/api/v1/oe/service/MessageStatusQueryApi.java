package tr.com.mkk.mks.rest.api.v1.oe.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_QUERY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_SENDER_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_DATE_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_TIME_DURATION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_API_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RETURN_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RETURN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTRY_KEY;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_STATUS_QUERY;

import java.util.ArrayList;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import com.google.gson.Gson;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.oe.model.MessageQueryInfo;
import tr.com.mkk.mks.rest.api.v1.oe.model.MessageStatusQueryRequest;
import tr.com.mkk.mks.rest.api.v1.oe.model.MessageStatusQueryResponse;

@Path("oe")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class MessageStatusQueryApi {

	@POST
	@Path("/message-status-query")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	@Operation(summary = "MessageStatusQuery Service", description = "Mesaj Durum Sorgulama Servisi", tags = { "OE Services" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MessageStatusQueryResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response messageStatusQuery(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) MessageStatusQueryRequest message) {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		MessageStatusQueryResponse messageQueryResponse = new MessageStatusQueryResponse();

		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.MESSAGE_STATUS_QUERY_API);

			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.SERVICE_OI_MESSAGE_AND_STATE_QUERY_BY_SENDER_REF);

			spin.put(PARAM_KEY_MSG_SENDER_REF, message.getMsgSenderRef());
			spin.put(PARAM_KEY_QUERY_TYPE, MESSAGE_STATUS_QUERY);

			SP spout = ServiceExecuter.executeOIInNewTx(spin);
			
			if (0 >= spout.getSize(PARAM_KEY_LIST)) {
				throw new KSPException(ErrorConstants.BS026_errorCode, "Gönderdiğiniz senderRef için MKS de mesaj bulunamamıştır.");
			}

			List<MessageQueryInfo> messageQueryInfoList = new ArrayList<MessageQueryInfo>();

			for (int i = 0; i < spout.getSize(PARAM_KEY_LIST); i++) {
				MessageQueryInfo messageQueryInfo = new MessageQueryInfo();
				messageQueryInfo.setEntryKey(spout.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_ENTRY_KEY));
				messageQueryInfo.setDateTime(spout.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_DATE_TIME));
				messageQueryInfo.setServiceName(spout.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_SERVICE_NAME));
				messageQueryInfo.setState(spout.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_STATE));
				messageQueryInfo.setTimeDuration(spout.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_TIME_DURATION));
				messageQueryInfo.setApiType(spout.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_API_TYPE));
				messageQueryInfo.setReturnCode(spout.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_RETURN_CODE));
				messageQueryInfo.setReturnDesc(spout.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_RETURN_DESC));
				messageQueryInfoList.add(messageQueryInfo);
			}

			messageQueryResponse.setMessageQueryInfoList(messageQueryInfoList);
			messageQueryResponse.setResponseHeader(responseHeader);
			messageQueryResponse.setResponse(ApiUtil.getResponseType(null));
			response = Response.ok().entity(messageQueryResponse).build();

		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			messageQueryResponse.setResponseHeader(responseHeader);
			messageQueryResponse.setResponse(ApiUtil.getResponseType(e));
			response = Response.ok().entity(messageQueryResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,	ApiType.MESSAGE_STATUS_QUERY_API);
		}
		return response;
	}
}
