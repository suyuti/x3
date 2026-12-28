package tr.com.mkk.mks.rest.api.v1.log.service;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import org.apache.commons.lang3.StringUtils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.nimbusds.jose.JWSObject;
import com.nimbusds.jwt.JWTParser;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import tr.com.mkk.ksp.common.OIMessageLoggerUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.auth.model.AuthMessage;
import tr.com.mkk.mks.rest.api.v1.log.model.LogJwtMessage;
import tr.com.mkk.mks.rest.api.v1.log.model.LogMessage;
import tr.com.mkk.mks.rest.api.v1.log.model.LogResponse;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.ws.schemas.oilogger.LogRequestType;
import tr.com.mkk.ws.schemas.oilogger.LogResultType;

@Path("log")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class LogApi {
	
	@POST
    @Consumes({ "application/json"})
    @Produces({ "application/json" })
    @Operation(summary = "Log Message", description = "Rest Log Service", tags={ "Log" })
    @ApiResponses(value = { 
            @ApiResponse(responseCode = "200", description = "Success", content = @Content(mediaType = "application/json", schema = @Schema(implementation = LogResponse.class))),
            @ApiResponse(responseCode = "500", description = "Failed", content = @Content(mediaType = "application/json", schema = @Schema(implementation = LogResponse.class))),
            @ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))) })
	public @Valid @NotNull Response log(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "Log Message" ,required=true)  LogMessage message) {
		Response response = null;
		try {
			LogRequestType logRequest = new LogRequestType();
			logRequest.setApi(ApiUtil.REST);
			logRequest.setChannel(message.getChannel());
			logRequest.setClientIP(message.getClientIp());
			logRequest.setDpTid(message.getDpTid());
			logRequest.setLogType(message.getLogType());
			logRequest.setMemberCode(message.getMemberCode());
			
			String logJwtMessageStr = message.getMessage();	
			
			if(StringUtils.equals(message.getServiceName(), "auth") && StringUtils.equals(message.getLogType(), "1")) {
				try {
					AuthMessage auth = ApiUtil.objectsFromJson(logJwtMessageStr, AuthMessage.class);					
					auth.setPassword("");
					logJwtMessageStr = new Gson().toJson(auth);
				}catch(Exception e){
					MkkLogger.log(MkkLevel.WARN, "LogJwtMessage parse error for auth service: ", e);
				}
			}
			if(StringUtils.equals(CacheUtil.getGeneralParamValue(ApiUtil.GP_API_JWT_LOG_ENABLED, "N"),"Y"))
				logJwtMessageStr = fillLogJwtMessage(logJwtMessageStr);
			
			logRequest.setMessage(logJwtMessageStr);
			logRequest.setMessageId(message.getMessageId());
			logRequest.setReturnCode(message.getReturnCode());
			logRequest.setReturnDesc(message.getReturnDesc());
			logRequest.setSenderRef(message.getSenderRef());
			logRequest.setServiceName(message.getServiceName());
			
			LogResultType logResult =  OIMessageLoggerUtil.processOIRestLogRequest(logRequest);
			
			LogResponse logResponse = new LogResponse();
			logResponse.setCode(logResult.getCode());
			logResponse.setDesc(logResult.getDesc());

			response = Response.ok().entity(logResponse).build();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			LogResponse logResponse = new LogResponse();
			logResponse.setCode(ErrorConstants.SYS0_errorCode);
			logResponse.setDesc(e.getCause() == null ? "" : e.getCause().getMessage());
			response = Response.serverError().entity(logResponse).build();
		}		
		return response;
	}
	
	protected static String fillLogJwtMessage(String logJwtMessageStr) {
		try {
			LogJwtMessage logJwtMessage = ApiUtil.objectsFromJson(logJwtMessageStr, LogJwtMessage.class);
			if(logJwtMessage != null) {
				if(StringUtils.isNotBlank(logJwtMessage.getJwt()))
					logJwtMessage.setJwtContent(JWTParser.parse(logJwtMessage.getJwt()).getParsedParts()[1].decodeToString().replace(ApiUtil.LINE_BREAK, ""));
				if(StringUtils.isNotBlank(logJwtMessage.getJws()))
					logJwtMessage.setJwsPayload(JWSObject.parse(logJwtMessage.getJws()).getPayload().toBase64URL().decodeToString().replace(ApiUtil.LINE_BREAK, ""));
				
				final Gson prettyGson = new GsonBuilder()
			            .setPrettyPrinting()
			            .serializeNulls()
			            .disableHtmlEscaping()
			            .create();
				
				return prettyGson.toJson(logJwtMessage);
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "LogJwtMessage parse error: ", e);
		}
		return logJwtMessageStr;
	}

}
