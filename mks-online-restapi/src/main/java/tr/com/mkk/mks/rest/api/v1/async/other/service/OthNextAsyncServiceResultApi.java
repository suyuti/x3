package tr.com.mkk.mks.rest.api.v1.async.other.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERENCE_KEY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERVICE_RESULT;

import java.util.Objects;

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
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.async.model.NextAsyncResultService;
import tr.com.mkk.mks.rest.api.v1.async.model.NextAsyncServiceResult;
import tr.com.mkk.mks.rest.api.v1.async.other.model.IncomingDepotTransferType;
import tr.com.mkk.mks.rest.api.v1.async.other.model.OthAsyncResultServiceResponse;
import tr.com.mkk.mks.rest.api.v1.async.other.model.OthAsyncServiceResultResponse;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;

@Path("async-oth")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class OthNextAsyncServiceResultApi {

	@POST
	@Path("/othNextAsyncServiceResult")
	@Consumes({ MediaType.APPLICATION_JSON })
	@Produces({ MediaType.APPLICATION_JSON })
	@Operation(summary = "OthNextAsyncServiceResult Service ", description = "Diğer İşlemler Asenkron Sıradaki Mesajı Sorgulama Servisi", tags = { "Other Async Result Query" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = OthAsyncResultServiceResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response othNextAsyncServiceResult(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) NextAsyncResultService message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		OthAsyncResultServiceResponse othAsyncResultServiceResponse = new OthAsyncResultServiceResponse();

		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.OTH_NEXT_ASYNC_SERVICE_RESULT_API);

			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.OI_GET_NEXT_ASYNC_SERVICE_RESULT);

			NextAsyncServiceResult othNextAsynxServiceResult = message.getNextAsyncServiceResult();

			spin.put(PARAM_KEY_PROCESS_DATE, othNextAsynxServiceResult.getProcessDate());
			spin.put(PARAM_KEY_ORDER_ID, othNextAsynxServiceResult.getOrderId());
			spin.put(PARAM_KEY_MBR_ID, othNextAsynxServiceResult.getMemberId());
			spin.put(PARAM_KEY_SERVICE_NAME, Objects.isNull(othNextAsynxServiceResult.getServiceName()) ? "" : othNextAsynxServiceResult.getServiceName().validateToString(KSPConstants.OTHER));
			SP spOut = ServiceExecuter.executeOIInNewTx(spin);
			String serviceResult = spOut.getAsString(PARAM_KEY_SERVICE_RESULT);
			
			othAsyncResultServiceResponse.setResponseHeader(responseHeader);
			
			OthAsyncServiceResultResponse othAsyncServiceResultResponse = new OthAsyncServiceResultResponse();
			
			IncomingDepotTransferType incomingDepotTransferType = ApiUtil.objectsFromJson(serviceResult, IncomingDepotTransferType.class);
			
			othAsyncServiceResultResponse.setIncomingDepotTransferType(incomingDepotTransferType);
			othAsyncServiceResultResponse.setMemberId(spOut.getAsString(PARAM_KEY_MBR_ID));
			othAsyncServiceResultResponse.setOrderId(spOut.get(PARAM_KEY_ORDER_ID).toBigDecimal());
			othAsyncServiceResultResponse.setProcessDate(spOut.getAsString(PARAM_KEY_PROCESS_DATE));
			othAsyncServiceResultResponse.setReferenceKey(spOut.getAsString(PARAM_KEY_REFERENCE_KEY));
			othAsyncServiceResultResponse.setResponseCode(ApiUtil.SUCCESS_CODE);
			othAsyncServiceResultResponse.setResponseDesc(ApiUtil.SUCCESS);
			othAsyncServiceResultResponse.setServiceName(spOut.getAsString(PARAM_KEY_SERVICE_NAME));
			othAsyncResultServiceResponse.setResponse(othAsyncServiceResultResponse);

			response = Response.ok().entity(othAsyncResultServiceResponse).build();

		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);

			othAsyncResultServiceResponse.setResponseHeader(responseHeader);
			OthAsyncServiceResultResponse othAsyncServiceResultResponse = new OthAsyncServiceResultResponse();
			ResponseType mkkResponse = ApiUtil.getResponseType(e);
			othAsyncServiceResultResponse.setResponseCode(mkkResponse.getResponseCode());
			othAsyncServiceResultResponse.setResponseDesc(mkkResponse.getResponseDesc());
			othAsyncResultServiceResponse.setResponse(othAsyncServiceResultResponse);
			response = Response.ok().entity(othAsyncResultServiceResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.OTH_NEXT_ASYNC_SERVICE_RESULT_API);
		}
		return response;
	}

}
