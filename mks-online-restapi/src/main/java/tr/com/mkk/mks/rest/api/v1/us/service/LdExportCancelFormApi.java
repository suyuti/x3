package tr.com.mkk.mks.rest.api.v1.us.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ELUS_REFERENCE;

import java.io.ByteArrayInputStream;
import java.util.Base64;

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
import tr.com.mkk.mks.rest.api.v1.us.model.LdExportCancelFormRequest;
import tr.com.mkk.mks.rest.api.v1.us.model.LdExportCancelFormResponse;

@Path("us")
public class LdExportCancelFormApi {

	@POST
	@Path("/ld-export-cancel/form-pdf")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces({ "application/pdf", MediaType.APPLICATION_JSON })
	@Operation(
					summary = "US38-40 servisi  onay  PDF formu",
					description = "US38-40 servisi  onay  PDF formu", 
					tags = { "LD Elus Services" })
	@ApiResponses(value = {
					@ApiResponse(
									responseCode = "200",
									description = "Successfully retrieved the response",
									content = @Content(mediaType = "application/pdf")),
					@ApiResponse(
									responseCode = "400",
									description = "Bad Request",
									content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
					@ApiResponse(
									responseCode = "500",
									description = "Error",
									content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response ldExportCancelForm(
					@Valid
					@NotNull
					@Parameter(in = ParameterIn.DEFAULT, description = "", required = true) LdExportCancelFormRequest message) {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		LdExportCancelFormResponse cancelFormResponse = new LdExportCancelFormResponse();
		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(
							message.getRequestHeader(),
							responseHeader,
							requestMessage,
							ApiType.ELUS_LD_CANCEL_FORM);

			cancelFormResponse.setResponseHeader(responseHeader);
			cancelFormResponse.setResponse(ApiUtil.getResponseType(null));

			SP spIn = new SP(messageSP);
			spIn.setServiceName(MksServiceEnum.ELUS_US38_LD_CANCEL_FORM);
			spIn.put(PARAM_KEY_ELUS_REFERENCE, message.getFormId());

			SP spOut = ServiceExecuter.executeInNewTx(spIn);

			byte[] pdfBytes = Base64.getDecoder().decode(spOut.getAsStringNotFound(PARAM_KEY_CONTENT));

			ByteArrayInputStream pdfStream = new ByteArrayInputStream(pdfBytes);

			response= Response.ok(pdfStream)
							.header("Content-Disposition", "attachment; filename=\"" + message.getFormId() + ".pdf\"")
							.build();

		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			cancelFormResponse.setResponseHeader(responseHeader);
			cancelFormResponse.setResponse(ApiUtil.getResponseType(e));
			response = Response.ok().entity(cancelFormResponse).type(MediaType.APPLICATION_JSON).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).type(MediaType.APPLICATION_JSON).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,
							ApiType.ELUS_LD_CANCEL_FORM);
		}
		return response;
	}

}
