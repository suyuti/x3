package tr.com.mkk.mks.rest.api.v1.us.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_API;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DELIVERED_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_APP_OR_REF;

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
import tr.com.mkk.mks.rest.api.v1.us.model.ApproveRefuseRequest;
import tr.com.mkk.mks.rest.api.v1.us.model.ApproveRefuseResponse;

@Path("us")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2024-11-05T09:28:43.467516195Z[GMT]")
public class ElusLdAppRefRequestApi {

	@POST
	@Path("/ld-export-cancel/approve-refuse")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "ELUS LD Onay / İptal Servisi", description = "Elüs LD Onay / İptal Servisi", tags = { "LD Elus Services" })
	@ApiResponses(value = {
					@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = ApproveRefuseResponse.class))),
					@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
					@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response approveRefuseRequest(
					@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) ApproveRefuseRequest message) {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		ApproveRefuseResponse approveRefuseResponse = new ApproveRefuseResponse();
		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.ELUS_LD_APP_REF_OE_SERVICE_API);

			approveRefuseResponse.setResponseHeader(responseHeader);
			approveRefuseResponse.setResponse(ApiUtil.getResponseType(null));

			String appOrRef = message.getAppOrRef();
			SP spIn = new SP(messageSP);
			spIn.setServiceName(MksServiceEnum.ELUS_OE_LD_APP_REF_REQUEST);
			spIn.put(PARAM_KEY_FROM_API, PARAM_KEY_TRUE);
			spIn.put(PARAM_KEY_SENDER, message.getRequestHeader().getSender());
			spIn.put(PARAM_KEY_LD_MBR_ID, message.getRequestHeader().getSenderMember());
			spIn.put(PARAM_KEY_REF_NO, message.getReferenceNo());
			spIn.put(PARAM_KEY_APP_OR_REF, appOrRef);
			if (message.getDeliveredProductAmount() != null)
				spIn.put(PARAM_KEY_DELIVERED_AMOUNT, message.getDeliveredProductAmount());
			ServiceExecuter.executeOIInNewTx(spIn);

			if (StringUtils.equals(appOrRef, "A"))
				approveRefuseResponse.setFormId(message.getReferenceNo());
			else
				approveRefuseResponse.setFormId("");
	
			response = Response.ok().entity(approveRefuseResponse).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			approveRefuseResponse.setResponseHeader(responseHeader);
			approveRefuseResponse.setResponse(ApiUtil.getResponseType(e));
			response = Response.ok().entity(approveRefuseResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.ELUS_LD_APP_REF_OE_SERVICE_API);
		}
		return response;
	}

}
