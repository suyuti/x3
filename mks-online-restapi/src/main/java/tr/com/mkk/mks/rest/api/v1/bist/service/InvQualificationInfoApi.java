package tr.com.mkk.mks.rest.api.v1.bist.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_QUALIFIED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_QUERY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_QUERY_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;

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
import tr.com.mkk.mks.rest.api.v1.bist.model.InvQualificationInfoRequest;
import tr.com.mkk.mks.rest.api.v1.bist.model.InvQualificationInfoResponse;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

@Path("bist")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class InvQualificationInfoApi {

	@POST
	@Path("/inv-qualification-info")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "Inv Qualification Info Service", description = "Yatırımcı Niteliklilik Bilgisi Sorgulama Servisi", tags = { "BIST" })
	@ApiResponses(value = {
					@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = InvQualificationInfoResponse.class))),
					@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
					@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response invQualificationInfo(
					@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) InvQualificationInfoRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		InvQualificationInfoResponse invQualificationInfoResponse = new InvQualificationInfoResponse();

		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.BIST_INV_QUALIFICATION_INFO_OE);
			SP spIn = new SP(messageSP);

			spIn.setServiceName(MksServiceEnum.OI_GET_INV_QUALIFICATION_INFO);
			spIn.put(PARAM_KEY_QUERY_TYPE, message.getQueryType());
			spIn.put(PARAM_KEY_QUERY_VALUE, message.getQueryValue());
			spIn.put(PARAM_KEY_SENDER_MEMBER, message.getRequestHeader().getSenderMember());

			SP spout = ServiceExecuter.executeOIInNewTx(spIn);

			invQualificationInfoResponse.setResponseHeader(responseHeader);
			invQualificationInfoResponse.setResponse(ApiUtil.getResponseType(null));
			invQualificationInfoResponse.setIsQualified( spout.getAsStringNotFound(PARAM_KEY_IS_QUALIFIED).equalsIgnoreCase(KSPConstants.QUALIFIED_INVESTOR));
			
			response = Response.ok().entity(invQualificationInfoResponse).build();

		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			invQualificationInfoResponse.setResponseHeader(responseHeader);
			invQualificationInfoResponse.setResponse(ApiUtil.getResponseType(e));
			response = Response.ok().entity(invQualificationInfoResponse).build();

		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();

		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.BIST_INV_QUALIFICATION_INFO_OE);
		}

		return response;

	}

}
