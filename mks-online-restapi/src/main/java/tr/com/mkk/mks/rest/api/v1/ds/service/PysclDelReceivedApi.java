package tr.com.mkk.mks.rest.api.v1.ds.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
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
import tr.com.mkk.mks.rest.api.v1.ds.model.PysclDelReceivedRequest;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

/**
 * Fiziki Teslim Talep Alındı Teyit Servisi
 */
@Path("ds")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-08-21T10:28:43.467516195Z[GMT]")
public class PysclDelReceivedApi {

	/**
	 * @author fcephe
	 * @param message
	 * @return
	 */
	@POST
	@Path("/pyscl-del-received")
	@Consumes({ MediaType.APPLICATION_JSON })
	@Produces({ MediaType.APPLICATION_JSON })
	@Operation(summary = "DARPHANE FİZİKİ TESLİM TALEP ALINDI TEYİT SERVİSİ", description = "DARPHANE Fiziki Teslim Talep Alındı Teyit Servisi", tags = { "DARPHANE Services" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response getPysclDelRequest(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) PysclDelReceivedRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		//MkkResponse mkkResponse = new MkkResponse();

		try {

			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.PYSCL_DEL_RECEIVED_API);

			SP spIn = new SP(messageSP);

			spIn.put(PARAM_KEY_ORDER_ID, message.getOrderId());
			spIn.put(PARAM_KEY_OP_STAT, message.getRequestStat());

			spIn.setServiceName(MksServiceEnum.OI_SECURITIES_GET_PYSCL_DEL_REQUEST_PROCESS);

			ServiceExecuter.executeOIInNewTx(spIn);
			
			response = Response.ok().entity(ApiUtil.getMkkResponse(responseHeader, null)).build();

		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			response = Response.ok().entity(ApiUtil.getMkkResponse(responseHeader, e)).build();

		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.PYSCL_DEL_RECEIVED_API);
		}
		return response;
	}
}
