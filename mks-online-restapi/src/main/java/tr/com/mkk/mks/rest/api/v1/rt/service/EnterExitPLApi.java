package tr.com.mkk.mks.rest.api.v1.rt.service;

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
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.rt.model.EnterExitPlRequest;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_SUBACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_TO_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_VALOR_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_ACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_FROM_SUBACCOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PL_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EK_TANIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_ADET;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_CEKILECEK_ADET;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_EXP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_NEDEN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_YATIRIMCI_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_YATIRIMCI_ALT_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_RT_PL_CUSTODY_ACC_NO;

@Path("rt")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class EnterExitPLApi {

	private static final String PROCESS_TYPE_G = "G";
	private static final String PROCESS_TYPE_C = "C";
	private static final String ORDER_INDEX_1 = "1";

	@POST
	@Path("/enterExitPl")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	@Operation(summary = "Enter Exit Pl", description = "Rehin Teminat Giriş Çıkış", tags = { "RT" })
	@ApiResponses(value = {
					@ApiResponse(responseCode = "200", description = "Successfully processed the request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkResponse.class))),
					@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
					@ApiResponse(responseCode = "500", description = "Internal Server Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response enterExitPIApi(
					@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) EnterExitPlRequest message) {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		try {
			SP spIn = new SP();
			String processType = message.getProcessType();
			if (processType.equals(PROCESS_TYPE_G)) {
				spIn = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, new Gson().toJson(message),
								ApiType.ENTER_PL_API);
			} else if (processType.equals(PROCESS_TYPE_C)) {
				spIn = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, new Gson().toJson(message),
								ApiType.EXIT_PL_API);
			}

			spIn.put(PARAM_KEY_MKK_RT_FROM_MBR_CODE, message.getPlSendMemberCode());
			spIn.put(PARAM_KEY_MKK_RT_TO_MBR_CODE, message.getPlRcvMemberCode());
			spIn.put(PARAM_KEY_MKK_RT_VALOR_DATE, message.getValueDate());
			spIn.put(PARAM_KEY_MKK_RT_FROM_ACCOUNT, message.getPlSendAccNo());
			spIn.put(PARAM_KEY_MKK_RT_TO_ACCOUNT, message.getPlRcvAccNo());
			spIn.put(PARAM_KEY_MKK_RT_TO_SUBACCOUNT, message.getPlRcvSubAccNo());
			spIn.put(PARAM_KEY_MKK_RT_REF, message.getPlRef());
			spIn.put(PARAM_KEY_MKK_RT_SENDER, message.getRequestHeader().getSender());
			spIn.put(PARAM_KEY_MKK_RT_SENDER_MEMBER, message.getRequestHeader().getSenderMember());
			spIn.put(PARAM_KEY_MKK_RT_FROM_SUBACCOUNT, message.getPlSendSubAccNo());
			spIn.put(PARAM_KEY_MKK_RT_ISIN, message.getIsin());
			spIn.put(PARAM_KEY_MKK_RT_MIC, message.getMic());
			spIn.put(PARAM_KEY_MKK_RT_EXP, message.getExplanation());
			spIn.put(PARAM_KEY_ORDER_INDEX, ORDER_INDEX_1);

			if (processType.equals(PROCESS_TYPE_G)) {
				spIn.put(PARAM_KEY_MKK_RT_EK, message.getSecAddDefCode());
				spIn.put(PARAM_KEY_MKK_RT_ADET, message.getAmount());
				spIn.put(PARAM_KEY_MKK_RT_PL_REASON, message.getPlReason());
				spIn.put(PARAM_KEY_MKK_RT_PL_CUSTODY_ACC_NO, message.getPlSendAccNo());

				spIn.setServiceName(MksServiceEnum.OI_ENTER_EXIT_PL);
				ServiceExecuter.executeOIInNewTx(spIn);
			} else if (processType.equals(PROCESS_TYPE_C)) {
				spIn.put(PARAM_KEY_MKK_RT_YATIRIMCI_HESAP_NO, message.getPlSendAccNo());
				spIn.put(PARAM_KEY_MKK_YATIRIMCI_ALT_HESAP_NO, message.getPlSendSubAccNo());
				spIn.put(PARAM_KEY_MKK_RT_EK_TANIM, message.getSecAddDefCode());
				spIn.put(PARAM_KEY_MKK_RT_CEKILECEK_ADET, message.getAmount());
				spIn.put(PARAM_KEY_MKK_RT_NEDEN, message.getPlReason());

				spIn.setServiceName(MksServiceEnum.OI_EXIT_PL);
				ServiceExecuter.executeOIInNewTx(spIn);
			}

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
			if (message.getProcessType().equals(PROCESS_TYPE_G)) {
				ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,
								ApiType.ENTER_PL_API);
			} else if (message.getProcessType().equals(PROCESS_TYPE_C)) {
				ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,
								ApiType.EXIT_PL_API);
			}
		}
		return response;
	}
}
