package tr.com.mkk.mks.rest.api.v1.us.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AK_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CUSTODY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TCKN_OR_VKN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_API;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LDH_HESABI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRUE;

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
import tr.com.mkk.mks.rest.api.v1.us.model.CancelRequest;
import tr.com.mkk.mks.rest.api.v1.us.model.CancelResponse;

@Path("us")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2024-11-05T09:28:43.467516195Z[GMT]")
public class LdCancelRequestApi {

	@POST
	@Path("/ld-export-cancel")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "Lisanslı Depo Elüs İptal Giriş Servisi", description = "Elüs İptal Servisi", tags = {
					"LD Elus Services" })
	@ApiResponses(value = {
					@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = CancelResponse.class))),
					@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
					@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response cancelRequest(
					@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) CancelRequest message) {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		CancelResponse cancelResponse = new CancelResponse();
		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.ELUS_CANCEL_REQ_ENTRY_OE_SERVICE_API);

			cancelResponse.setResponseHeader(responseHeader);
			cancelResponse.setResponse(ApiUtil.getResponseType(null));

			SP spIn = new SP(messageSP);
			spIn.setServiceName(MksServiceEnum.ELUS_US30_CANCEL_REQUEST);
			spIn.put(PARAM_KEY_FROM_API, PARAM_KEY_TRUE);
			spIn.put(PARAM_KEY_FROM, "LD");
			spIn.put(PARAM_KEY_LDH_HESABI, "0");
			spIn.put(PARAM_KEY_SENDER, message.getRequestHeader().getSender());
			spIn.put(PARAM_KEY_LD_MBR_ID, message.getLdMemberCode());
			spIn.put(PARAM_KEY_BRANCH_CODE, message.getBranchCode());
			spIn.put(PARAM_KEY_AK_MBR_ID, message.getDepositorInfos().getMemberCode());
			spIn.put(PARAM_KEY_ACC_NO, message.getDepositorInfos().getAccountNo());
			spIn.put(PARAM_KEY_TCKN_OR_VKN, message.getDepositorInfos().getIdentityOrTaxNo());
			
			String type = message.getCancelInfos().getType();
			spIn.put(PARAM_KEY_CUSTODY_TYPE, type);
			if(StringUtils.equals(type, "A") || StringUtils.equals(type, "Z")) {
				spIn.put(PARAM_KEY_ADD_DEF_CODE, "");
			}else {
				spIn.put(PARAM_KEY_ADD_DEF_CODE, message.getCancelInfos().getExactExportReference());
			}
		
			spIn.put(PARAM_KEY_REASON,message.getCancelInfos().getReason());
			spIn.put(PARAM_KEY_ISIN, message.getCancelInfos().getIsin());
			spIn.put(PARAM_KEY_AMOUNT, message.getCancelInfos().getAmount());
			
			SP spOut=ServiceExecuter.executeOIInNewTx(spIn);

			cancelResponse.setReferenceNo(spOut.getAsString(PARAM_KEY_CANCEL_REF_NO));
			response = Response.ok().entity(cancelResponse).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			cancelResponse.setResponseHeader(responseHeader);
			cancelResponse.setResponse(ApiUtil.getResponseType(e));
			response = Response.ok().entity(cancelResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.ELUS_CANCEL_REQ_ENTRY_OE_SERVICE_API);
		}
		return response;
	}

}
