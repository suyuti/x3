package tr.com.mkk.mks.rest.api.v1.us.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;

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
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.us.model.ApproveOrRefuseOfCancellationServiceRequest;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

@Path("us")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ApproveOrRefuseOfCancellationApi {

	@POST
	@Path("/cancel/approve-or-refuse")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "Approve Or Refuse Of Cancellation Service", description = "ApproveOrRefuseOfCancellation - Elüs İptal Süreçlerini Onaylama Veya Reddetme Servisi", tags = { "Elus" })
	@ApiResponses(value = {
					@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkResponse.class))),
					@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
					@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response approveOrRefuseOfCancellation(
					@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) ApproveOrRefuseOfCancellationServiceRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		String requestMessage = "";
		ApiType api = null;
		
		try {

			 requestMessage = new Gson().toJson(message);
			 String processType = message.getProcessType();
				
				if (StringUtils.equals(processType, KSPConstants.ONAY))
					api = ApiType.ELUS_US34_FIRST_ACCEPT_AK_OE_SERVICE_API;
				else if (StringUtils.equals(processType, KSPConstants.OP_STAT_REFUSE))
					api = ApiType.ELUS_US34_FIRST_REFUSE_AK_OE_SERVICE_API;
				else if (StringUtils.equals(processType, KSPConstants.OP_STAT_ONAY_IPTAL))
					api = ApiType.ELUS_US36_ACCEPT_AK_OE_SERVICE_API;

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, api);
			SP spIn = new SP(messageSP);
			
			
			spIn.setServiceName(MksServiceEnum.ELUS_WS_APPROVE_REFUSE);
			spIn.put(PARAM_KEY_LD_MBR_ID,    message.getLwMemberCode());
			spIn.put(PARAM_KEY_BRANCH_CODE,  message.getLwBranchCode());
			spIn.put(PARAM_KEY_AK_MBR_ID,    message.getInstCode());
			spIn.put(PARAM_KEY_ACC_NO,       message.getInvsAccNo());
			spIn.put(PARAM_KEY_ISIN,         message.getIsin());
			spIn.put(PARAM_KEY_REF_NO,       message.getReferenceNo());
			spIn.put(PARAM_KEY_PROCESS_TYPE, message.getProcessType());

			SP spResult= ServiceExecuter.executeOIInNewTx(spIn);
			
			MkkResponse mkkResponse = ApiUtil.getMkkResponse(responseHeader, null);
			
			if(spResult.existsAndNotBlank("SYSTEM_ERROR_CODE"))
			{			
				mkkResponse.setResponseCode(spResult.getAsString("SYSTEM_ERROR_CODE"));
				mkkResponse.setResponseDesc(spResult.getAsString("SYSTEM_ERROR_MESSAGE"));
			}
			response = Response.ok().entity(mkkResponse).build();

		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkResponse mkkResponse = ApiUtil.getMkkResponse(responseHeader, e);
			response = Response.ok().entity(mkkResponse).build();

		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();

		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, api);
		}

		return response;
	}

}
