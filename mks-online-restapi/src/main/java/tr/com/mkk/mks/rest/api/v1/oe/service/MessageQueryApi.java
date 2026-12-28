package tr.com.mkk.mks.rest.api.v1.oe.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTRY_KEY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_QUERY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_SENDER_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RETURN_MESSAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_DATE_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_API_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MESSAGE_QUERY;
import static tr.com.mkk.ksp.common.intface.KSPConstants.AUTH;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import com.google.gson.Gson;
import com.nimbusds.jose.util.Base64;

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
import tr.com.mkk.mks.rest.api.v1.log.model.LogJwtMessage;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.oe.model.MessageQueryRequest;
import tr.com.mkk.mks.rest.api.v1.oe.model.MessageQueryResponse;
import tr.com.mkk.mks.rest.api.v1.oe.model.MessageQueryResult;

@Path("oe")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class MessageQueryApi {

	@POST
	@Path("/message-query")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	@Operation(summary = "MessageQuery Service", description = "Mesaj Sorgulama Servisi", tags = { "OE Services" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MessageQueryResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response messageQuery(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) MessageQueryRequest message) {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		MessageQueryResponse messageQueryResponse = new MessageQueryResponse();

		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.MESSAGE_QUERY_API);

			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.SERVICE_OI_MESSAGE_AND_STATE_QUERY_BY_SENDER_REF);

			spin.put(PARAM_KEY_ENTRY_KEY, message.getEntryKey());
			spin.put(PARAM_KEY_MSG_SENDER_REF, message.getMsgSenderRef());
			spin.put(PARAM_KEY_QUERY_TYPE, MESSAGE_QUERY);

			SP spout = ServiceExecuter.executeOIInNewTx(spin);

			if (0 >= spout.getSize(PARAM_KEY_LIST)) {
				throw new KSPException(ErrorConstants.BS026_errorCode, "Gönderdiğiniz senderRef için MKS de mesaj bulunamamıştır.");
			}

			messageQueryResponse.setResponseHeader(responseHeader);
			
			MessageQueryResult messageQueryResult = new MessageQueryResult();
			messageQueryResult.setDateTime(spout.get(PARAM_KEY_LIST, 0, PARAM_DATE_TIME).toString());
			messageQueryResult.setServiceName(spout.get(PARAM_KEY_LIST, 0, PARAM_KEY_SERVICE_NAME).toString());
			messageQueryResult.setApiType(spout.get(PARAM_KEY_LIST, 0, PARAM_KEY_API_TYPE).toString());
			messageQueryResult.setMessageRequest(getMessage(
					spout.get(PARAM_KEY_LIST, 0, PARAM_KEY_MESSAGE).toString(),
					spout.get(PARAM_KEY_LIST, 0, PARAM_KEY_API_TYPE).toString(), 
					spout.get(PARAM_KEY_LIST, 0, PARAM_KEY_SERVICE_NAME).toString()));
			messageQueryResult.setMessageResponse(getMessage(
					spout.get(PARAM_KEY_LIST, 0, PARAM_KEY_RETURN_MESSAGE).toString(),
					spout.get(PARAM_KEY_LIST, 0, PARAM_KEY_API_TYPE).toString(), 
					spout.get(PARAM_KEY_LIST, 0, PARAM_KEY_SERVICE_NAME).toString()));

			messageQueryResponse.setMessageQueryResult(messageQueryResult);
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
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,	ApiType.MESSAGE_QUERY_API);
		}
		return response;
	}

	private String getMessage(String message, String apiType, String serviceName) throws KSPException {
		if (apiType.equals(PARAM_KEY_REST) && !serviceName.equals(AUTH)) {
			LogJwtMessage logJwtMessage = ApiUtil.objectsFromJson(message, LogJwtMessage.class);
			return Base64.encode(logJwtMessage.getJws()).toString();
		} else {
			return Base64.encode(message).toString();
		}
	}
}
