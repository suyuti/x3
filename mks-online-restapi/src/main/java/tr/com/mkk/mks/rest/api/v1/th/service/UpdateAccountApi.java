package tr.com.mkk.mks.rest.api.v1.th.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_JOINT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_PROCESS_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IBAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NCM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VOB;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YATIRIMCI_BLOKAJ;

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
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.th.model.UpdateAccountServiceRequest;

@Path("th")
public class UpdateAccountApi {

	@POST
	@Path("/update-account")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	@Operation(summary = "Update Account Service", description = "Hesap Güncelleme (UpdateAccount) Servisi", tags = { "Account Operations" })
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkResponse.class))),
					@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
					@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response updateAccount(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) UpdateAccountServiceRequest message) {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();

		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.UPDATE_ACCOUNT_API);

			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.OI_UPDATE_ACCOUNT);
			spin.put(PARAM_KEY_SENDER_REFERENCE, message.getRequestHeader().getSenderReference());
			spin.put(PARAM_KEY_SENDER_MEMBER, message.getRequestHeader().getSenderMember());
			spin.put(PARAM_KEY_SENDER, message.getRequestHeader().getSender());
			
			spin.put(PARAM_KEY_MEMBER_ID,message.getUpdateAccountInfo().getInstCode());
			spin.put(PARAM_KEY_ACC_NO,message.getUpdateAccountInfo().getInvsAccNo());
			
			if (message.getUpdateAccountInfo() != null && message.getUpdateAccountInfo().getProcessStatus() != null)
				spin.put(PARAM_KEY_ACC_PROCESS_STATUS, message.getUpdateAccountInfo().getProcessStatus());
			if (message.getUpdateAccountInfo() != null && message.getUpdateAccountInfo().getIban() != null)
				spin.put(PARAM_KEY_IBAN, message.getUpdateAccountInfo().getIban());
			if (message.getUpdateAccountInfo() != null && message.getUpdateAccountInfo().getAccountJointType() != null)
				spin.put(PARAM_KEY_ACC_JOINT_TYPE, message.getUpdateAccountInfo().getAccountJointType());
			if (message.getUpdateAccountInfo() != null && message.getUpdateAccountInfo().getInvsBlockage() != null)
				spin.put(PARAM_KEY_YATIRIMCI_BLOKAJ, message.getUpdateAccountInfo().getInvsBlockage());
			if (message.getUpdateAccountInfo() != null && message.getUpdateAccountInfo().getDerivative() != null)
				spin.put(PARAM_KEY_VOB, message.getUpdateAccountInfo().getDerivative());
			if (message.getUpdateAccountInfo() != null && message.getUpdateAccountInfo().getNcm() != null)
				spin.put(PARAM_KEY_NCM, message.getUpdateAccountInfo().getNcm());
			
			ServiceExecuter.executeOIInNewTx(spin);

			MkkResponse mkkResponse = ApiUtil.getMkkResponse(responseHeader, null);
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
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.UPDATE_ACCOUNT_API);
		}
		return response;
	}
	
	 
}
