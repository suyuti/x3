package tr.com.mkk.mks.rest.api.v1.kt.service;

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
import tr.com.mkk.mks.rest.api.v1.kt.model.SecurityTransferServiceDetailRequest;
import tr.com.mkk.mks.rest.api.v1.kt.model.SecurityTransferServiceDetailResponse;
import tr.com.mkk.mks.rest.api.v1.kt.model.SecurityTransferServiceDetailResponseInfo;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALUE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REASON_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_SUB_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_MEMBER_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXPIRY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_INVS_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_SUB_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACTUAL_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_INV_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARTIAL_TRANS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_INVS_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_INVS_SURNAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_INVS_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_INVS_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EARLIEST_EXECUTION_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_EXECUTION_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFUSE_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_INVS_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURCHASING_COST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURCHASING_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_RATE;


@Path("kt")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class SecurityTransferDetailApi {

	@POST
	@Path("/security-transfer/detail")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "Security Transfer Detail  Service", description = "Kıymet Transferi Detay Sorgulama Servisi", 
	operationId = "securityTransferDetail", tags = { "KT Security Transfer" })
	@ApiResponses(value = {
					@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = SecurityTransferServiceDetailResponse.class))),
					@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
					@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response securityTransferDetail(
					@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) SecurityTransferServiceDetailRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		SecurityTransferServiceDetailResponse detailResponse = new SecurityTransferServiceDetailResponse();
		try {

			SP messageSP = ApiUtil.createMessage(
							message.getRequestHeader(),
							responseHeader, new Gson().toJson(message),
							ApiType.SECURITY_TRANSFER_DETAIL_API);

			ApiUtil.callAccessControlAskForPrivilage(
							message.getRequestHeader().getSender(),
							message.getRequestHeader().getSenderMember(),
							ApiType.SECURITY_TRANSFER_DETAIL_API.getMsgType(),
							ApiType.SECURITY_TRANSFER_DETAIL_API.getMsgFunction());

			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.KT_GET_TRANSFER_DETAIL);

			spin.put(PARAM_KEY_MESSAGE_ID,    message.getMessageId());
			spin.put(PARAM_KEY_SEQ_NO,        message.getSeqNo());
			spin.put(PARAM_KEY_SENDER_MEMBER, message.getRequestHeader().getSenderMember());

			SP spOut = ServiceExecuter.executeOIInNewTx(spin);

			detailResponse.setResponseHeader(responseHeader);
			detailResponse.setResponse(ApiUtil.getResponseType(null));

			SecurityTransferServiceDetailResponseInfo detailInfo = new SecurityTransferServiceDetailResponseInfo();
			detailInfo.setValueDate(spOut.getAsString(                PARAM_KEY_VALUE_DATE));
			detailInfo.setProcessDate(spOut.getAsString(              PARAM_KEY_PROCESS_DATE));
			detailInfo.setReasonCode(spOut.getAsString(               PARAM_KEY_REASON_CODE));
			detailInfo.setSendAccNo(spOut.getAsString(                PARAM_KEY_SEND_ACC_NO));
			detailInfo.setSendSubAccNo(spOut.getAsString(             PARAM_KEY_SEND_SUB_ACC_NO));
			detailInfo.setSendMemberCode(spOut.getAsString(           PARAM_KEY_SEND_MEMBER_CODE));
			detailInfo.setSendMemberDesc(spOut.getAsString(           PARAM_KEY_SEND_MEMBER_DESC));
			detailInfo.setRcvMemberCode(spOut.getAsString(            PARAM_KEY_RCV_MEMBER_CODE));
			detailInfo.setExpiryDate(spOut.getAsString(               PARAM_KEY_EXPIRY_DATE));
			detailInfo.setSendInvsDesc(spOut.getAsString(             PARAM_KEY_SEND_INVS_DESC));
			detailInfo.setRcvAccNo(spOut.getAsString(                 PARAM_KEY_RCV_ACC_NO));
			detailInfo.setRcvSubAccNo(spOut.getAsString(              PARAM_KEY_RCV_SUB_ACC_NO));
			detailInfo.setIsin(spOut.getAsString(                     PARAM_KEY_ISIN));
			detailInfo.setMic(spOut.getAsString(                      PARAM_KEY_MIC));
			detailInfo.setAmount(spOut.get(                           PARAM_KEY_AMOUNT).toBigDecimal());
			detailInfo.setActualAmount(spOut.get(                     PARAM_KEY_ACTUAL_AMOUNT).toBigDecimal());
			detailInfo.setProcessType(spOut.getAsString(              PARAM_KEY_PROCESS_TYPE));
			detailInfo.setSendInvRefNo(spOut.getAsString(             PARAM_KEY_SEND_INV_REF_NO));
			detailInfo.setPartialTrans(spOut.getAsString(             PARAM_KEY_PARTIAL_TRANS));
			detailInfo.setSecAddDefCode(spOut.getAsString(            PARAM_KEY_SEC_ADD_DEF_CODE));
			detailInfo.setRcvInvsName(spOut.getAsString(              PARAM_KEY_RCV_INVS_NAME));
			detailInfo.setRcvInvsSurname(spOut.getAsString(           PARAM_KEY_RCV_INVS_SURNAME));
			detailInfo.setRcvInvsTitle(spOut.getAsString(             PARAM_KEY_RCV_INVS_TITLE));
			detailInfo.setRcvInvsRegNo(spOut.getAsString(             PARAM_KEY_RCV_INVS_REG_NO));
			detailInfo.setEarliestExecutionTime(spOut.getAsString(    PARAM_KEY_EARLIEST_EXECUTION_TIME));
			detailInfo.setLastExecutionTime(spOut.getAsString(        PARAM_KEY_LAST_EXECUTION_TIME));
			detailInfo.setPriority(Integer.parseInt(spOut.getAsString(PARAM_KEY_PRIORITY)));
			detailInfo.setRefuseReason(spOut.getAsString(             PARAM_KEY_REFUSE_REASON));
			detailInfo.setSendInvsTaxNo(spOut.getAsString(            PARAM_KEY_SEND_INVS_TAX_NO));
			detailInfo.setPurchasingCost(spOut.get(                   PARAM_KEY_PURCHASING_COST).toBigDecimal());
			detailInfo.setPurchasingDate(spOut.getAsString(           PARAM_KEY_PURCHASING_DATE));
			detailInfo.setTaxRate(spOut.get(                          PARAM_KEY_TAX_RATE).toBigDecimal());

			detailResponse.setSecTransDetails(detailInfo);

			response = Response.ok().entity(detailResponse).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);			
			detailResponse.setSecTransDetails(new SecurityTransferServiceDetailResponseInfo());
			detailResponse.setResponseHeader(responseHeader);
			detailResponse.setResponse(ApiUtil.getResponseType(e));		
			response = Response.ok().entity(detailResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,
							ApiType.SECURITY_TRANSFER_DETAIL_API);
		}
		return response;
	}
}
