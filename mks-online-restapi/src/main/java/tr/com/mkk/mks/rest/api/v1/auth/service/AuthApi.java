package tr.com.mkk.mks.rest.api.v1.auth.service;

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
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.auth.model.AuthMessage;
import tr.com.mkk.mks.rest.api.v1.auth.model.AuthResponse;
import tr.com.mkk.mks.rest.api.v1.auth.model.Ip;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

@Path("auth")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AuthApi {
	
	 	@POST
	 	@Path("")
	    @Consumes({ "application/json" })
	    @Produces({ "application/json" })
	    @Operation(summary = "Token Authentication Service", description = "Rest Token Authentication Service for MKS Online Integration Users", tags={ "Token Authentication" })
	    @ApiResponses(value = { 
	        @ApiResponse(responseCode = "200", description = "Success", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AuthResponse.class))),
	        
	        @ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
	        
	        @ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class))) })
    public @Valid @NotNull Response auth(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "Auth Message Body" ,required=true) AuthMessage message) {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		try {
			
			AuthMessage cloneMessage = (AuthMessage)message.clone();
			cloneMessage.setPassword("");
			
			String requestMessage = new Gson().toJson(cloneMessage);
			
			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.AUTH_API);
			SP spin = new SP(messageSP);

			spin.setServiceName(MksServiceEnum.ONLINE_AUTHENTICATE_USER);
			spin.put("USERNAME", message.getUsername());
			spin.put("PASSWORD", message.getPassword());
			SP authSP = ServiceExecuter.executeOIInNewTx(spin);
			
			AuthResponse authResponse = new AuthResponse();
			
			authResponse.setResponseHeader(responseHeader);
			authResponse.setAuth(authSP.getAsString("STATUS"));
			authResponse.setReason(authSP.getAsStringNotFound("REASON"));
			if(authSP.getSize(KSPParameterConstants.PARAM_KEY_IP_LIST)>0) {
				Ip ipItem;
				for(int i=0;i<authSP.getSize(KSPParameterConstants.PARAM_KEY_IP_LIST);i++) {
					ipItem = new Ip();
					ipItem.setAddress(authSP.getAsString(KSPParameterConstants.PARAM_KEY_IP_LIST,i,"IP_NUM"));
					ipItem.setType(authSP.getAsString(KSPParameterConstants.PARAM_KEY_IP_LIST,i,"BAG_TURU"));
					authResponse.addIpListItem(ipItem);
				}
			}else {
				authResponse.addIpListItem(null);
			}

			response = Response.ok().entity(authResponse).build();
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			
			AuthResponse authResponse = new AuthResponse();
			authResponse.setResponseHeader(responseHeader); 
			authResponse.setAuth("NOK");
			authResponse.setReason(e.getMessage());
			response = Response.ok().entity(authResponse).build();
		}		
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		}
		finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.AUTH_API);
		}

		return response;
	}

}
