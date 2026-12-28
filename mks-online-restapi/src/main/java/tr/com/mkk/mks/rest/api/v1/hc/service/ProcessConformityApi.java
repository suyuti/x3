package tr.com.mkk.mks.rest.api.v1.hc.service;

import static tr.com.mkk.ksp.common.intface.KSPConstants.ORDER_INDEX_1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERENCE_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INPUT_TABLE;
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
import tr.com.mkk.mks.rest.api.v1.hc.model.ProcessConformityRequest;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

@Path("hc")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-05-16T13:28:43.467516195Z[GMT]")
public class ProcessConformityApi {
	
	/**
	 * @author fcephe
	 * @param message
	 * @return
	 */
	@POST
	@Path("/process-conformity")
	@Consumes({MediaType.APPLICATION_JSON})
	@Produces({MediaType.APPLICATION_JSON})
	@Operation(summary = "MUTABAKAT BİLDİRİM SERVİSİ", description = "Mutabakat Bildirim Servisi", tags = { "HC Services" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response processConformity(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) ProcessConformityRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		MkkResponse mkkResponse = new MkkResponse();

		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.HC_PROCESS_CONFORMITY_API);

			SP spIn = new SP(messageSP);

			spIn.setServiceName(MksServiceEnum.OI_HC_PROCESS_CONFORMITY);
			
			for (int i = 0; i < message.getProcessConformityInfo().size(); i++) {
				spIn.put(PARAM_KEY_INPUT_TABLE, i, PARAM_KEY_PROCESS_TYPE,
						message.getProcessConformityInfo().get(i).getProcessType());
				spIn.put(PARAM_KEY_INPUT_TABLE, i, PARAM_KEY_MEMBER_CODE,
						message.getProcessConformityInfo().get(i).getMemberCode());
				spIn.put(PARAM_KEY_INPUT_TABLE, i, PARAM_KEY_ACCOUNT_NO,
						message.getProcessConformityInfo().get(i).getAccountNo());
				spIn.put(PARAM_KEY_INPUT_TABLE, i, PARAM_KEY_PROCESS_DATE,
						message.getProcessConformityInfo().get(i).getProcessDate());
				spIn.put(PARAM_KEY_INPUT_TABLE, i, PARAM_KEY_REFERENCE_NO,
						message.getProcessConformityInfo().get(i).getReferenceNo());
			}
			spIn.put(PARAM_KEY_ORDER_INDEX, ORDER_INDEX_1);

			ServiceExecuter.executeOIInNewTx(spIn);
			
			response = Response.ok().entity(ApiUtil.getMkkResponse(responseHeader, null)).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			mkkResponse = ApiUtil.getMkkResponse(responseHeader, e);
			response = Response.ok().entity(mkkResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.HC_PROCESS_CONFORMITY_API);
		}
		return response;
	}
}
