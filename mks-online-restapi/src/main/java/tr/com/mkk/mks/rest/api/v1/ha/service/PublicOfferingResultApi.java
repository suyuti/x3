package tr.com.mkk.mks.rest.api.v1.ha.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAX_QUERY_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_SEQ_NO;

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
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.ha.model.OrderResult;
import tr.com.mkk.mks.rest.api.v1.ha.model.OrderResultItem;
import tr.com.mkk.mks.rest.api.v1.ha.model.PublicOfferingResultRequest;
import tr.com.mkk.mks.rest.api.v1.ha.model.PublicOfferingResultResponse;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;


@Path("ha")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-04-17T13:20:32.331140095Z[GMT]")
public class PublicOfferingResultApi  {

	@POST
    @Path("/publicOfferingResult")
    @Consumes({ "application/json" })
    @Produces({ "application/json" })
    @Operation(summary = "PublicOfferingResult Service", description = "Halka Arz Emir Sonuç Sorgulama Servisi", tags={ "HA Public Offering" })
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = PublicOfferingResultResponse.class))),
        @ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
        @ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class)))})
    public @Valid @NotNull Response publicOfferingResult(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "" ,required=true) PublicOfferingResultRequest message)
    {
		Response 						response 						= null;
		ResponseHeader 				 	responseHeader 					= new ResponseHeader();
		PublicOfferingResultResponse 	publicOfferingResultResponse 	= new PublicOfferingResultResponse();
		
		try {
			
			String requestMessage 		= new Gson().toJson(message);			
			SP messageSP 				= ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.PUBLIC_OFFERING_RESULT_API);
			
			Member member 				= new MemberModel().findByMbrId(message.getMbrCode());
			
			if(member == null)
				throw new KSPException(ErrorConstants.U067_errorCode, "Üye kodu tanımlı olmalıdır.");
			
			//Yetki Kontrolü
			ApiUtil.callAccessControlAskForPrivilage(message.getRequestHeader().getSender(), message.getMbrCode(), ApiType.PUBLIC_OFFERING_RESULT_API);
			
			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.OI_REST_HA50_QUERY_RESULT);
			
								
			spin.put(PARAM_KEY_MESSAGE_ID, message.getMessageId());
			spin.put(PARAM_KEY_MEMBER_CODE, message.getMbrCode());
			spin.put(PARAM_KEY_MAX_QUERY_COUNT, Integer.parseInt(CacheUtil.getGeneralParamValue(PublicOfferingConstant.GP_OI_HA50_MAX_ROW, "2000")));
						
			SP spOut = ServiceExecuter.executeOIInNewTx(spin);
			
			
			publicOfferingResultResponse.setResponseHeader(responseHeader);
			publicOfferingResultResponse.setResponse(ApiUtil.getResponseType(null));
		
			OrderResult orderResultList = new OrderResult();
			OrderResultItem orderResultItem;
			
			
			
			for(int i=0; i<spOut.getSize(PARAM_KEY_LIST);i++) {		
				orderResultItem = new OrderResultItem();
				orderResultItem.setOrderSeqNo(spOut.getAsString(PARAM_KEY_LIST,i,PARAM_KEY_ORDER_SEQ_NO));
				orderResultItem.setErrorDesc(spOut.getAsString(PARAM_KEY_LIST,i,PARAM_KEY_ERROR_DESC));
				orderResultItem.setErrorCode(spOut.getAsString(PARAM_KEY_LIST,i,PARAM_KEY_ERROR_CODE));
				orderResultList.addOrderResultItem(orderResultItem);
			}	
			
			publicOfferingResultResponse.setOrderResult(orderResultList);
			
			response = Response.ok().entity(publicOfferingResultResponse).build();
			
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			publicOfferingResultResponse.setResponseHeader(responseHeader);
			publicOfferingResultResponse.setResponse(ApiUtil.getResponseType(e));
			publicOfferingResultResponse.setOrderResult(new OrderResult());
			response = Response.ok().entity(publicOfferingResultResponse).build();
		}		
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		}
		finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.PUBLIC_OFFERING_RESULT_API);
		}
		
		return response;
    }
}
