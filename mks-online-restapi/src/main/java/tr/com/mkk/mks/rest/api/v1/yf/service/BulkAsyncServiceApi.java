package tr.com.mkk.mks.rest.api.v1.yf.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_MSG_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_MSG_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_SEQ_NO;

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
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.yf.model.BulkAsyncService;
import tr.com.mkk.mks.rest.api.v1.yf.model.BulkAsyncServiceResponse;
import tr.com.mkk.mks.rest.api.v1.yf.model.BulkItem;
import tr.com.mkk.mks.rest.api.v1.yf.model.BulkList;
import tr.com.mkk.mks.rest.api.v1.yf.model.BulkService;


@Path("yf")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-04-17T13:20:32.331140095Z[GMT]")
public class BulkAsyncServiceApi  {

    @POST
    @Path("/bulkAsyncService")
    @Consumes({ "application/json" })
    @Produces({ "application/json" })
    @Operation(summary = "BulkAsyncService", description = "Yatırım Fonu Sonuç Sorgulama Rest Servisi", tags={ "BulkAsyncService" })
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = BulkAsyncServiceResponse.class))),
        @ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
        @ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class)))})
    public @Valid @NotNull Response bulkAsyncService(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "" ,required=true) BulkAsyncService message)
    {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		BulkAsyncServiceResponse bulkAsyncServiceResponse = new BulkAsyncServiceResponse();
		try {
			String requestMessage = new Gson().toJson(message);
			
			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.BULK_ASYNC_SERVICE_API);
			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.OI_GET_BULK_ASYNC_SERVICE_RESULT);
			
			BulkService bulkServiceRequest = message.getBulkServiceRequest();
					
			spin.put(PARAM_KEY_MBR_ID, bulkServiceRequest.getMbrId());
			spin.put(PARAM_KEY_MSG_ID, bulkServiceRequest.getMsgId());
			spin.put(PARAM_KEY_FIRST_MSG_SEQ_NO, bulkServiceRequest.getFirstMsgSeqNo());
			spin.put(PARAM_KEY_LAST_MSG_SEQ_NO, bulkServiceRequest.getLastMsgSeqNo());
			
			SP spOut = ServiceExecuter.executeOIInNewTx(spin);
			
			bulkAsyncServiceResponse.setResponseHeader(responseHeader);
			bulkAsyncServiceResponse.setResponse(ApiUtil.getResponseType(null));
			
			BulkList bulkList = new BulkList();
			
			BulkItem bulkItem; 
			
			for(int i=0; i<spOut.getSize(PARAM_KEY_LIST);i++) {
				bulkItem = new BulkItem();
				bulkItem.setMsgSeqNo(spOut.getAsString(PARAM_KEY_LIST,i,PARAM_KEY_MSG_SEQ_NO));
				bulkItem.setErrorDesc(spOut.getAsString(PARAM_KEY_LIST,i,PARAM_KEY_ERROR_DESC));
				bulkItem.setErrorCode(spOut.getAsString(PARAM_KEY_LIST,i,PARAM_KEY_ERROR_CODE));
				bulkList.addBulkItem(bulkItem);
			}
			
			bulkAsyncServiceResponse.setBulkResult(bulkList);
			
			response = Response.ok().entity(bulkAsyncServiceResponse).build();
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			bulkAsyncServiceResponse.setResponseHeader(responseHeader);
			bulkAsyncServiceResponse.setResponse(ApiUtil.getResponseType(e));
			bulkAsyncServiceResponse.setBulkResult(new BulkList());
			response = Response.ok().entity(bulkAsyncServiceResponse).build();
		}		
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		}
		finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.BULK_ASYNC_SERVICE_API);		
		}
		
		return response;

    }
}
