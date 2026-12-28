package tr.com.mkk.mks.rest.api.v1.th.service;

import static tr.com.mkk.ksp.common.intface.KSPConstants.ORDER_INDEX_1;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_JOINT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_OPEN_REASON_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_PROCESS_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IBAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NCM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PORTFOLIO_CODE;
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
import tr.com.mkk.mks.rest.api.v1.th.model.OpenAccountServiceRequest;

@Path("th")
public class OpenAccountApi {

	@POST
	@Path("/open-account")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	@Operation(summary = "Account Operations Service", description = "Hesap Açma (OpenAccount) Servisi", tags = {
					"OpenAccount" })
	@ApiResponses(value = {
					@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkResponse.class))),
					@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
					@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response openAccount(
					@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) OpenAccountServiceRequest message) {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();

		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.OPEN_ACCOUNT_API);

			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.OI_OPEN_ACCOUNT);
		
			spin.put(PARAM_KEY_SENDER_REFERENCE,      message.getRequestHeader().getSenderReference());
			spin.put(PARAM_KEY_SENDER_MEMBER,         message.getRequestHeader().getSenderMember());
			spin.put(PARAM_KEY_SENDER,                message.getRequestHeader().getSender());
			spin.put(PARAM_KEY_MEMBER_ID,             message.getNewAccount().getMemberCode());	
			spin.put(PARAM_KEY_ACC_NO,                message.getNewAccount().getAccountNumber());			
			spin.put(PARAM_KEY_IBAN,                  message.getNewAccount().getIban());
			spin.put(PARAM_KEY_ACC_OPEN_REASON_CODE,  message.getNewAccount().getReasonCode());
			spin.put(PARAM_KEY_ACC_PROCESS_STATUS,    message.getNewAccount().getProcessStatus());
			spin.put(PARAM_KEY_ACC_CLASS,             message.getNewAccount().getClassCode());
			spin.put(PARAM_KEY_PORTFOLIO_CODE,        message.getNewAccount().getPortfolioCode());
			spin.put(PARAM_KEY_ACC_JOINT_TYPE,        message.getNewAccount().getJointType());
			spin.put(PARAM_KEY_YATIRIMCI_BLOKAJ,      message.getNewAccount().getIsInvestorBlockaged());		
			if (message.getNewAccount().getDerivative() == null || message.getNewAccount().getDerivative().isEmpty()) {
			    message.getNewAccount().setDerivative("N");
			}
			spin.put(PARAM_KEY_VOB,                   message.getNewAccount().getDerivative());
			spin.put(PARAM_KEY_NCM,                   message.getNewAccount().getNcm());
			spin.put(PARAM_KEY_ORDER_INDEX, ORDER_INDEX_1);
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
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.OPEN_ACCOUNT_API);
		}
		return response;
	}

 
}
