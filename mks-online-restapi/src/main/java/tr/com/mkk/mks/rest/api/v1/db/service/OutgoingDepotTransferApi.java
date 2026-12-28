package tr.com.mkk.mks.rest.api.v1.db.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;
import static tr.com.mkk.ksp.common.intface.KSPConstants.*;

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
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.db.model.OutgoingDepotTransferRequest;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

@Path("db")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-04-25T09:28:43.467516195Z[GMT]")
public class OutgoingDepotTransferApi {

	/**
	 * @author fcephe
	 * @param message
	 * @return
	 */
	@POST
	@Path("/outgoing-depot-transfer")
	@Consumes({ MediaType.APPLICATION_JSON })
	@Produces({ MediaType.APPLICATION_JSON })
	@Operation(summary = "DİBS GİDEN DEPO DEVİR SERVİSİ", description = "Dibs Giden Depo Devir Servisi", tags = {"DB Services" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response outgoingDepotTransfer(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) OutgoingDepotTransferRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		MkkResponse mkkResponse = new MkkResponse();
		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.DB_OUTGOING_DEPOT_TRANSFER);
			
			checkMember(message.getMemberCode());

			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.OI_DIBS_OUTGOING_DEPOSITORY);

			spin.put(PARAM_KEY_SENDER_MEMBER_ID, message.getMemberCode());
			spin.put(PARAM_KEY_SENDER_ACCOUNT_NO, message.getSenderAccNo());
			spin.put(PARAM_KEY_SENDER_SUB_ACCOUNT_NO, ALT_HESAP_SERBEST);
			spin.put(PARAM_KEY_RECEIVER_BANK_CODE, message.getReceiverBankCode());
			spin.put(PARAM_KEY_RECEIVER_BRANCH_CODE, message.getReceiverBankBranchCode());
			spin.put(PARAM_KEY_MIC, MICS_XIST);
			spin.put(PARAM_KEY_ISIN, message.getIsin());
			spin.put(PARAM_KEY_ADD_DEF_CODE, EK_TANIM_ACIK);
			spin.put(PARAM_KEY_AMOUNT, message.getAmount());
			spin.put(PARAM_KEY_ENTRY_DEPO_CODE, message.getDepositoryCode());
			spin.put(PARAM_KEY_PURCHASING_DATE, message.getPurchasingDate());
			spin.put(PARAM_KEY_INVESTOR_NAME, message.getReceiverName());
			spin.put(PARAM_KEY_PURCHASING_COST, message.getPurchasingCost());
			spin.put(PARAM_KEY_RCV_INV_ACCOUNT_NO, message.getReceiverAccNo());
			spin.put(PARAM_KEY_DESCRIPTION, message.getExplanation());
			spin.put(PARAM_KEY_ORDER_INDEX, ORDER_INDEX_1);

			ServiceExecuter.executeOIInNewTx(spin);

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
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.DB_OUTGOING_DEPOT_TRANSFER);
		}

		return response;
	}
	
	private void checkMember(String memberId) throws KSPException {
		SP spIn = new SP();
		spIn.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
		if (StringUtils.isNotEmpty(memberId))
			spIn.put("MEMBER_ID", memberId);
		SP spOut = ServiceExecuter.executeInNewTx(spIn);
		if (spOut.isEmpty())
			throw new KSPException(ErrorConstants.U067_errorCode, "Üye kodu tanımlı olmalıdır.");
	}
}
