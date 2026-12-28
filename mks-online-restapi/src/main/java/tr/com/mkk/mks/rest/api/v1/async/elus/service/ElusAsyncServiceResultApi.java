package tr.com.mkk.mks.rest.api.v1.async.elus.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_API_TYPE;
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
import tr.com.mkk.mks.rest.api.v1.async.elus.model.ElusAsyncResultServiceResponse;
import tr.com.mkk.mks.rest.api.v1.async.elus.model.ElusAsyncServiceResultResponse;
import tr.com.mkk.mks.rest.api.v1.async.model.AsyncResultService;
import tr.com.mkk.mks.rest.api.v1.async.model.AsyncServiceName;
import tr.com.mkk.mks.rest.api.v1.async.model.AsyncServiceResult;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;


@Path("async-us")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-01-09T13:20:32.331140095Z[GMT]")
public class ElusAsyncServiceResultApi  {

    @POST
    @Path("/elusAsyncServiceResult")
    @Consumes({ MediaType.APPLICATION_JSON })
    @Produces({ MediaType.APPLICATION_JSON })
    @Operation(summary = "ElusAsyncServiceResult Service ", description = "Elüs Asenkron İşlem Sonucu Mesaj Sorgulama Servisi", tags={ "Elüs Async Result Query" })
    @ApiResponses(value = { 
    @ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = ElusAsyncResultServiceResponse.class))),
    @ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
    @ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class)))})
    public @Valid @NotNull Response elusAsyncServiceResult(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "" ,required=true) AsyncResultService message)
    {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		ElusAsyncResultServiceResponse elusAsyncResultServiceResponse = new ElusAsyncResultServiceResponse();
		try {
			String requestMessage = new Gson().toJson(message);
			
			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.ELUS_ASYNC_SERVICE_RESULT_API);
			
			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.OI_GET_ASYNC_SERVICE_RESULT);
			
			AsyncServiceResult elusAsyncServiceResult = message.getAsyncServiceResult();
		 
			spin.put(PARAM_KEY_REFERENCE_KEY, elusAsyncServiceResult.getReferenceKey());
			spin.put(PARAM_KEY_PROCESS_DATE, elusAsyncServiceResult.getProcessDate());
			spin.put(PARAM_KEY_ORDER_ID,elusAsyncServiceResult.getOrderId());
			spin.put(PARAM_KEY_MBR_ID,elusAsyncServiceResult.getMemberId());
			spin.put(PARAM_KEY_SERVICE_NAME, Objects.isNull(elusAsyncServiceResult.getServiceName()) ? ""
					: elusAsyncServiceResult.getServiceName().validateToString(KSPConstants.ELUS));
			spin.put(PARAM_API_TYPE, ApiUtil.REST);

		 	SP spOut = ServiceExecuter.executeOIInNewTx(spin);
			
			elusAsyncResultServiceResponse.setResponseHeader(responseHeader);
			
			ElusAsyncServiceResultResponse elusAsyncServiceResultResponse = new ElusAsyncServiceResultResponse();
		
			String serviceResult = spOut.getAsString(PARAM_KEY_SERVICE_RESULT);
			
			AsyncServiceName.setServiceResultByServiceNameForElus(elusAsyncServiceResultResponse, serviceResult,
					spOut.getAsString(PARAM_KEY_SERVICE_NAME));
			
			elusAsyncServiceResultResponse.setMemberId(spOut.getAsString(PARAM_KEY_MBR_ID));
			elusAsyncServiceResultResponse.setOrderId(spOut.get(PARAM_KEY_ORDER_ID).toBigDecimal());
			elusAsyncServiceResultResponse.setProcessDate(spOut.getAsString(PARAM_KEY_PROCESS_DATE));
			elusAsyncServiceResultResponse.setReferenceKey(spOut.getAsString(PARAM_KEY_REFERENCE_KEY));
			elusAsyncServiceResultResponse.setResponseCode(ApiUtil.SUCCESS_CODE);
			elusAsyncServiceResultResponse.setResponseDesc(ApiUtil.SUCCESS);
			elusAsyncServiceResultResponse.setServiceName(spOut.getAsString(PARAM_KEY_SERVICE_NAME));
			elusAsyncResultServiceResponse.setResponse(elusAsyncServiceResultResponse);
 
			response = Response.ok().entity(elusAsyncResultServiceResponse).build();
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			elusAsyncResultServiceResponse.setResponseHeader(responseHeader);
			ElusAsyncServiceResultResponse elusAsyncServiceResultResponse = new ElusAsyncServiceResultResponse();
			ResponseType mkkResponse = ApiUtil.getResponseType(e);
			elusAsyncServiceResultResponse.setResponseCode(mkkResponse.getResponseCode());
			elusAsyncServiceResultResponse.setResponseDesc(mkkResponse.getResponseDesc());
			elusAsyncResultServiceResponse.setResponse(elusAsyncServiceResultResponse);
			response = Response.ok().entity(elusAsyncResultServiceResponse).build();
		}		
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		}
		finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.ELUS_ASYNC_SERVICE_RESULT_API);
		}
		
		return response;
    }
}

