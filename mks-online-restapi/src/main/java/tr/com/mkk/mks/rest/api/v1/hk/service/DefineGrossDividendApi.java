package tr.com.mkk.mks.rest.api.v1.hk.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REPR_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_DEPT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REPR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUNTRY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADDRESS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_GD_REF_NO;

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
import tr.com.mkk.mks.rest.api.v1.hk.model.DefineGrossDividendServiceRequest;
import tr.com.mkk.mks.rest.api.v1.hk.model.DefineGrossDividendServiceResponse;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

@Path("hk")
public class DefineGrossDividendApi {

	@POST
	@Path("/define-gross-dividend-request")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	@Operation(summary = "Define Gross Dividend Request Service", description = "DefineGrossDividendRequest - Brüt Temettü Talebi Tanımlama Servisi", tags = { "Account" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = DefineGrossDividendServiceResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response cancelGrossDividendRequest(
					@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) DefineGrossDividendServiceRequest message) {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		DefineGrossDividendServiceResponse defineGrossDividendServiceResponse = new DefineGrossDividendServiceResponse();

		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.NEW_GROSS_DIVIDEND_REQUEST_OE_SERVICE_API);

			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.HK56_OI_DEFINE_GROSS_DIVIDEND_REQUEST);

			spin.put(PARAM_KEY_SENDER_REFERENCE,  message.getRequestHeader().getSenderReference());
			spin.put(PARAM_KEY_SENDER_MEMBER,     message.getRequestHeader().getSenderMember());
			spin.put(PARAM_KEY_SENDER,            message.getRequestHeader().getSender());
			spin.put(PARAM_KEY_MBR_ID,            message.getInstCode());
			spin.put(PARAM_KEY_MBR_ACC_NO,        message.getInvsAccNo());
			spin.put(PARAM_KEY_REPR_FLAG,         message.getHasRepresentative());
			spin.put(PARAM_KEY_TAX_NO,            message.getTaxIdentityNo());
			spin.put(PARAM_KEY_TAX_DEPT,          message.getTaxDepartment());
			spin.put(PARAM_KEY_TITLE,             message.getTitle());
			spin.put(PARAM_KEY_REPR_TITLE,        message.getRepresentativeTitle());
			spin.put(PARAM_KEY_COUNTRY_CODE,      message.getResidentCountryCode());
			spin.put(PARAM_KEY_ADDRESS,           message.getAddress());
			
			SP returnSP = ServiceExecuter.executeOIInNewTx(spin);
			
			defineGrossDividendServiceResponse.setResponseHeader(responseHeader);
			defineGrossDividendServiceResponse.setReferenceNo(returnSP.getAsStringNotFound(PARAM_GD_REF_NO));
			defineGrossDividendServiceResponse.setResponse(ApiUtil.getResponseType(null));
			
			response = Response.ok().entity(defineGrossDividendServiceResponse).build();

		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			defineGrossDividendServiceResponse.setResponseHeader(responseHeader);
			defineGrossDividendServiceResponse.setResponse(ApiUtil.getResponseType(e));
			response = Response.ok().entity(defineGrossDividendServiceResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.NEW_GROSS_DIVIDEND_REQUEST_OE_SERVICE_API);
		}
		return response;
	}
}
