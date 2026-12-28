package tr.com.mkk.mks.rest.api.v1.iy.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IDENTITY_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_IDENTITY_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BAN_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BAN_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BAN_END_DATE;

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
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.iy.model.ProhibitedInvestorsInfo;
import tr.com.mkk.mks.rest.api.v1.iy.model.ProhibitedInvestorsResponse;
import tr.com.mkk.mks.rest.api.v1.iy.model.ProhibitedInvestorsServiceRequest;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

@Path("iy")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-04-17T13:20:32.331140095Z[GMT]")
public class ProhibitedInvestorsServiceApi implements KSPConstants{
	
	@POST
	@Path("/prohibitedInvestors")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "ProhibitedInvestorsServiceApi", description = "Yasaklı Yatırımcı Liste Servisi", tags = { "IY"})
    @ApiResponses(value = { 
            @ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProhibitedInvestorsResponse.class))),
            @ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
            @ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class)))})
	public @Valid @NotNull Response prohibitedInvestors(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) ProhibitedInvestorsServiceRequest message)
	{
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		ProhibitedInvestorsResponse prohibitedInvestorsResponse = new ProhibitedInvestorsResponse();
		try {	
				String requestMessage = new Gson().toJson(message);			
				SP messageSP = ApiUtil.createMessage(message.getRequestHeader() ,responseHeader, requestMessage, ApiType.PROHIBITED_INVESTORS_SERVICE_API);
			
					SP spin = new SP(messageSP);
					spin.setServiceName(MksServiceEnum.EXCHANGEBAN_PROHIBITED_INVESTORS_RP260);
					SP spOut = ServiceExecuter.executeOIInNewTx(spin);
													
					prohibitedInvestorsResponse.setResponseHeader(responseHeader);
					prohibitedInvestorsResponse.setResponse(ApiUtil.getResponseType(null));
				
					ProhibitedInvestorsInfo prohibitedInvestorsInfo;
					
					List<ProhibitedInvestorsInfo> prohibitedInvestorsList = new ArrayList<>();
					
					for(int i=0;i<spOut.getSize(PARAM_KEY_LIST);i++) {			
						prohibitedInvestorsInfo = new ProhibitedInvestorsInfo();
						prohibitedInvestorsInfo.setRegistryNumber(spOut.getAsString(PARAM_KEY_LIST,i,PARAM_KEY_REGISTRY_NUMBER));
						prohibitedInvestorsInfo.setIdentityNumber(spOut.getAsString(PARAM_KEY_LIST,i,PARAM_KEY_IDENTITY_NUMBER)); 
						prohibitedInvestorsInfo.setTaxIdentityNumber(spOut.getAsString(PARAM_KEY_LIST,i,PARAM_KEY_TAX_IDENTITY_NUMBER)); 
						prohibitedInvestorsInfo.setBanIsin(spOut.getAsString(PARAM_KEY_LIST,i,PARAM_KEY_BAN_ISIN)); 
						prohibitedInvestorsInfo.setBanStartDate(spOut.getAsString(PARAM_KEY_LIST,i,PARAM_KEY_BAN_START_DATE)); 
						prohibitedInvestorsInfo.setBanEndDate(spOut.getAsString(PARAM_KEY_LIST,i,PARAM_KEY_BAN_END_DATE)); 
						prohibitedInvestorsInfo.setFirstLastName(spOut.getAsString(PARAM_KEY_LIST,i,PARAM_KEY_FIRST_LAST_NAME)); 
						prohibitedInvestorsInfo.setTitle(spOut.getAsString(PARAM_KEY_LIST,i,PARAM_KEY_TITLE)); 
						prohibitedInvestorsInfo.setReference(spOut.getAsString(PARAM_KEY_LIST,i,PARAM_KEY_REFERENCE)); 
						prohibitedInvestorsList.add(prohibitedInvestorsInfo);
					}
					prohibitedInvestorsResponse.setProhibitedInvestors(prohibitedInvestorsList);
					response = Response.ok().entity(prohibitedInvestorsResponse).build();								
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			prohibitedInvestorsResponse.setResponseHeader(responseHeader);
			prohibitedInvestorsResponse.setResponse(ApiUtil.getResponseType(e));
			prohibitedInvestorsResponse.setProhibitedInvestors(new ArrayList<ProhibitedInvestorsInfo>());
			response = Response.ok().entity(prohibitedInvestorsResponse).build();
		}		
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		}
		finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.PROHIBITED_INVESTORS_SERVICE_API);
		}	
		
		return response;
	}
}
