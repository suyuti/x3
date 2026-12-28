package tr.com.mkk.mks.rest.api.v1.inv.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_REGISTRY_NUMBER;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_MEMBER_CODE;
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
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.inv.model.DefineOrDeleteQualifiedInvestorServiceRequest;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

@Path("inv")
public class DefineOrDeleteQualifiedInvestorApi {

	@POST
	@Path("/dod-qualified-investor")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	@Operation(summary = "Define Or Delete Qualified Investor Service", description = "DefineOrDeleteQualifiedInvestor - Nitelikli Yatırımcı Tanımlama - Silme Servisi", tags = { "Investor" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response defineOrDeleteQualifiedInvestor(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) DefineOrDeleteQualifiedInvestorServiceRequest message) {
		
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();

		String requestMessage = "";
		ApiType api = null;

		try {
			requestMessage = new Gson().toJson(message);
			String processType = message.getProcessType();
			
			if (StringUtils.equals(processType, KSPConstants.EKLE)
					|| StringUtils.equals(processType, KSPConstants.SINIRLI_NITELIKLI_YATIRIMCI))
				api = ApiType.DEFINE_QUALIFIED_INVESTOR_OE_SERVICE_API;
			else if (StringUtils.equals(processType, KSPConstants.SILME))
				api = ApiType.DELETE_QUALIFIED_INVESTOR_OE_SERVICE_API;
			else
				throw new KSPException(ErrorConstants.TH252_errorCode, "İşlem Tipi E: Ekleme yada S: Silme olmalı");

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, api);
			
			ApiUtil.callAccessControlAskForPrivilage(message.getRequestHeader().getSender(),message.getMemberCode(),api.getMsgType(),api.getMsgFunction());

			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.OI_DEFINE_DELETE_QUALIFIED_INVESTOR);

			spin.put(PARAM_KEY_SENDER_REFERENCE, message.getRequestHeader().getSenderReference());
			spin.put(PARAM_KEY_SENDER_MEMBER, message.getRequestHeader().getSenderMember());
			spin.put(PARAM_KEY_SENDER, message.getRequestHeader().getSender());
			spin.put(SERVICE_KEY_MEMBER_CODE, message.getMemberCode());
			spin.put(SERVICE_KEY_PROCESS_TYPE, processType);
			spin.put(SERVICE_KEY_REGISTRY_NUMBER, message.getRegistryNumber());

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
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, api);
		}
		return response;
	}
}
