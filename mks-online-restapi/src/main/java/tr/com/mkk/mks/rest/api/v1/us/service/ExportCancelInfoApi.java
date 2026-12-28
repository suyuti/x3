package tr.com.mkk.mks.rest.api.v1.us.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BH_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_QUERY_MEMBER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERANS_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CANCEL_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_CODE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IDENTITY_OR_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STARTER_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT_DETAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEPOSIT_DAY_COUNT;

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
import tr.com.mkk.mks.rest.api.v1.us.model.ExportCancelInfoRequest;
import tr.com.mkk.mks.rest.api.v1.us.model.ExportCancelInfoResponse;
import tr.com.mkk.mks.rest.api.v1.us.model.ExportCancelInfoResponseInfos;

/**
 * @author fcephe
 */
@Path("us")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2024-11-19T09:28:43.467516195Z[GMT]")
public class ExportCancelInfoApi {

	/**
	 * 
	 * @param ExportCancelInfoRequest message
	 * @return Response
	 */
	@POST
	@Path("/export-cancel-info")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "ELÜS İPTAL BİLGİ SERVİSİ", description = "Elüs İptal Bilgi Servisi", tags = {
			"LD Elus Services" })
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ExportCancelInfoResponse.class))),
			@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
			@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response exportCancelInfo(
			@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) ExportCancelInfoRequest message) {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		ExportCancelInfoResponse exportCancelInfoResponse = new ExportCancelInfoResponse();

		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage,
					ApiType.ELUS_EXPORT_CANCEL_INFO_API);

			exportCancelInfoResponse.setResponseHeader(responseHeader);
			exportCancelInfoResponse.setResponse(ApiUtil.getResponseType(null));

			SP spIn = new SP(messageSP);
			spIn.setServiceName(MksServiceEnum.ELUS_EXPORT_CANCEL_INFO);
			spIn.put(PARAM_KEY_REFERANS_NO, message.getReferenceNo());
			spIn.put(PARAM_KEY_QUERY_MEMBER_TYPE, message.getQueryMemberType());
			spIn.put(PARAM_KEY_LD_MEMBER_CODE, message.getLdMemberCode());
			spIn.put(PARAM_KEY_BH_MEMBER_CODE, message.getBhMemberCode());

			SP spOut = ServiceExecuter.executeOIInNewTx(spIn);

			ExportCancelInfoResponseInfos exportInfo = new ExportCancelInfoResponseInfos();

			exportInfo.setCancelDate(spOut.getAsStringNotFound(PARAM_KEY_CANCEL_DATE));
			exportInfo.setLdMemberCode(spOut.getAsStringNotFound(PARAM_KEY_LD_MEMBER_CODE));
			exportInfo.setBranchCode(spOut.getAsStringNotFound(PARAM_KEY_BRANCH_CODE));
			exportInfo.setIsin(spOut.getAsStringNotFound(PARAM_KEY_ISIN));
			exportInfo.setType(spOut.getAsStringNotFound(PARAM_KEY_TYPE));
			exportInfo.setReason(spOut.getAsStringNotFound(PARAM_KEY_REASON));
			exportInfo.setAddDefCode(spOut.getAsStringNotFound(PARAM_KEY_ADD_DEF_CODE));
			exportInfo.setSecTypeCodeDesc(spOut.getAsStringNotFound(PARAM_KEY_SEC_TYPE_CODE_DESC));
			exportInfo.setSecClassCodeDesc(spOut.getAsStringNotFound(PARAM_KEY_SEC_CLASS_CODE_DESC));
			exportInfo.setInvMemberCode(spOut.getAsStringNotFound(PARAM_KEY_INV_MEMBER_CODE));
			exportInfo.setAccountNo(spOut.getAsStringNotFound(PARAM_KEY_ACCOUNT_NO));
			exportInfo.setIdentityOrTaxNo(spOut.getAsStringNotFound(PARAM_KEY_IDENTITY_OR_TAX_NO));
			exportInfo.setFirstLastName(spOut.getAsStringNotFound(PARAM_KEY_FIRST_LAST_NAME));
			exportInfo.setTitle(spOut.getAsStringNotFound(PARAM_KEY_TITLE));
			exportInfo.setOpStat(spOut.getAsStringNotFound(PARAM_KEY_OP_STAT));
			exportInfo.setStarterMemberCode(spOut.getAsStringNotFound(PARAM_KEY_STARTER_MEMBER_CODE));
			exportInfo.setAmount(spOut.getAsStringNotFound(PARAM_KEY_AMOUNT));
			exportInfo.setAmountDetail(spOut.getAsStringNotFound(PARAM_KEY_AMOUNT_DETAIL));
			exportInfo.setDepositDayCount(spOut.getAsStringNotFound(PARAM_KEY_DEPOSIT_DAY_COUNT));

			exportCancelInfoResponse.setExportCancelInfoResponseInfos(exportInfo);
			response = Response.ok().entity(exportCancelInfoResponse).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			exportCancelInfoResponse.setResponseHeader(responseHeader);
			exportCancelInfoResponse.setResponse(ApiUtil.getResponseType(e));
			response = Response.ok().entity(exportCancelInfoResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,
					ApiType.ELUS_EXPORT_CANCEL_INFO_API);
		}

		return response;
	}
}
