package tr.com.mkk.mks.rest.api.v1.kt.service;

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
import tr.com.mkk.mks.rest.api.v1.kt.model.SecurityTransferServiceStatusRequestInfo;
import tr.com.mkk.mks.rest.api.v1.kt.model.SecurityTransferServiceStatusRequest;
import tr.com.mkk.mks.rest.api.v1.kt.model.SecurityTransferServiceStatusResponse;
import tr.com.mkk.mks.rest.api.v1.kt.model.SecurityTransferServiceStatusResponseInfo;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALUE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_QUERY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SDR_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEQ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENTRY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_STAT;

import java.util.ArrayList;
import java.util.List;

@Path("kt")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class SecurityTransferStatusApi {

	private static final String RECEIVER_MEMBER = "R";
	private static final String SENDER_MEMBER = "S";

	@POST
	@Path("/security-transfer/statuses")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "SecurityTransfer Status Service", description = "Kıymet Transferi Durum Sorgulama Servisi",
	operationId = "securityTransferStatus", tags = { "KT Security Transfer" })
	@ApiResponses(value = {
					@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = SecurityTransferServiceStatusResponse.class))),
					@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
					@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response securityTransferStatus(
					@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) SecurityTransferServiceStatusRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		SecurityTransferServiceStatusResponse statusResponse = new SecurityTransferServiceStatusResponse();
		try {

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, new Gson().toJson(message),ApiType.SECURITY_TRANSFER_STATUSES_API);

			if (RECEIVER_MEMBER.equals(message.getSecurityTransferServiceStatus().getQueryType().trim())
							&& StringUtils.isBlank(message.getSecurityTransferServiceStatus().getReceiverMember()))
				throw new KSPException(ErrorConstants.KT303_errorCode, "'queryType' 'R' olduğunda 'receiverMember' alanı dolu olmalıdır");

			if (SENDER_MEMBER.equals(message.getSecurityTransferServiceStatus().getQueryType().trim()) 
							&& StringUtils.isBlank(message.getSecurityTransferServiceStatus().getSdrMember()))
				throw new KSPException(ErrorConstants.KT304_errorCode, "'queryType' 'S' olduğunda 'sdrMember' alanı dolu olmalıdır ");

			transferStatusAccessControl(message);

			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.KT_GET_TRANSFER_STATUSES);

			SecurityTransferServiceStatusRequestInfo statusInfo = message.getSecurityTransferServiceStatus();

			spin.put(PARAM_KEY_PROCESS_DATE,   statusInfo.getProcessDate());
			spin.put(PARAM_KEY_VALUE_DATE,     statusInfo.getValueDate());
			spin.put(PARAM_KEY_QUERY_TYPE,     statusInfo.getQueryType());
			spin.put(PARAM_KEY_RECEIVER_MEMBER,statusInfo.getReceiverMember());
			spin.put(PARAM_KEY_SDR_MEMBER,     statusInfo.getSdrMember());
			spin.put(PARAM_KEY_OP_STAT,        statusInfo.getOpStat());

			SP spOut = ServiceExecuter.executeOIInNewTx(spin);

			statusResponse.setResponseHeader(responseHeader);
			statusResponse.setResponse(ApiUtil.getResponseType(null));

			List<SecurityTransferServiceStatusResponseInfo> responseInfoList = new ArrayList<>();

			for (int i = 0; i < spOut.getSize(PARAM_KEY_TABLE); i++) {
				SecurityTransferServiceStatusResponseInfo responseInfo = new SecurityTransferServiceStatusResponseInfo();

				responseInfo.setEntryMessageId(spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_ENTRY_MESSAGE_OID));
				responseInfo.setSeqNo(         spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_SEQ_NO));
				responseInfo.setSdrMember(     spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_SDR_MEMBER));
				responseInfo.setReceiverMember(spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_RECEIVER_MEMBER));
				responseInfo.setOpStat(        spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_OP_STAT));
				responseInfo.setInstStat(      spOut.getAsString(PARAM_KEY_TABLE, i, PARAM_KEY_INST_STAT));

				responseInfoList.add(responseInfo);
			}

			statusResponse.setSecTransStatusList(responseInfoList);

			response = Response.ok().entity(statusResponse).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);		
			statusResponse.setResponseHeader(responseHeader);
			statusResponse.setResponse(ApiUtil.getResponseType(e));
			statusResponse.setSecTransStatusList(new ArrayList<SecurityTransferServiceStatusResponseInfo>());		
			response = Response.ok().entity(statusResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,
							ApiType.SECURITY_TRANSFER_STATUSES_API);
		}
		return response;
	}

	private void transferStatusAccessControl(SecurityTransferServiceStatusRequest message) throws KSPException {
		if (RECEIVER_MEMBER.equals(message.getSecurityTransferServiceStatus().getQueryType().trim())) {
			ApiUtil.callAccessControlAskForPrivilage(message.getRequestHeader().getSender(),
							message.getSecurityTransferServiceStatus().getReceiverMember(),
							ApiType.SECURITY_TRANSFER_STATUSES_API.getMsgType(),
							ApiType.SECURITY_TRANSFER_STATUSES_API.getMsgFunction());

		} else if (SENDER_MEMBER.equals(message.getSecurityTransferServiceStatus().getQueryType().trim())) {
			ApiUtil.callAccessControlAskForPrivilage(message.getRequestHeader().getSender(),
							message.getSecurityTransferServiceStatus().getSdrMember(),
							ApiType.SECURITY_TRANSFER_STATUSES_API.getMsgType(),
							ApiType.SECURITY_TRANSFER_STATUSES_API.getMsgFunction());
		} else
			throw new KSPException(ErrorConstants.KT305_errorCode, "'queryType' parametresi 'S','R' alanlarından biri olmalıdır");
	}
}
