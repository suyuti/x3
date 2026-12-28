package tr.com.mkk.mks.rest.api.v1.kt.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BLOCKAGE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXPIRY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_EXECUTION_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GUARANTEE_TRANSFER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IMMEDIATE_TRANSFER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KT_PROCESS_TO_END_AUTH_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_EXECUTION_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_CHANNEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARTIAL_BLOCKAGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARTIAL_TRANSFER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PRIORITY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURCHASING_COST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURCHASING_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_INVESTOR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_INVESTOR_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_INVESTOR_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_INVESTOR_SUB_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_INVESTOR_SURNAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_INVESTOR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RCV_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_SEND_INVS_KEY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_INVESTOR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_INVESTOR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_INVESTOR_REF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_INVESTOR_SUB_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_INVS_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_RATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANSFER_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANSFER_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANSFER_REASON;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANSFER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALOR_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import org.apache.commons.lang3.StringUtils;
import org.jsoup.internal.StringUtil;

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
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.kt.model.SecInfo;
import tr.com.mkk.mks.rest.api.v1.kt.model.SecurityTransferService;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.MkkResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;


@Path("kt")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-04-17T13:20:32.331140095Z[GMT]")
public class SecurityTransferApi  implements KSPConstants{
	
	private static final String GP_REST_KT_EXECUTE_SERIAL = "REST_KT_EXECUTE_SERIAL";

    @POST
    @Path("/securityTransfer")
    @Consumes({ "application/json" })
    @Produces({ "application/json" })
    @Operation(summary = "SecurityTransfer Service", description = "Kıymet Transfer Servisi", tags={ "KT Security Transfer" })
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkResponse.class))),
        @ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
        @ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class)))})
    public @Valid @NotNull Response securityTransfer(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "" ,required=true) SecurityTransferService message)
    {
    	Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		try {	
			String requestMessage = new Gson().toJson(message);
			
			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.SECURITY_TRANSFER_API);
			
			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.KT_NEW_TRANSFER);
			
			SecInfo secInfo = message.getSecInfo();
			
			spin.put(PARAM_KEY_TRANSFER_AMOUNT, secInfo.getAmount());
			spin.put(PARAM_KEY_FIRST_EXECUTION_TIME, secInfo.getEarliestExecutionTime());
			spin.put(PARAM_KEY_EXPIRY_DATE, secInfo.getExpiryDate());
			spin.put(PARAM_KEY_ISIN, secInfo.getIsin());
			spin.put(PARAM_KEY_LAST_EXECUTION_TIME, secInfo.getLastExecutionTime());
			spin.put(PARAM_KEY_MIC, secInfo.getMic());
			spin.put(PARAM_KEY_TRANSFER_DATE,secInfo.getProcessDate());
			spin.put(PARAM_KEY_TRANSFER_TYPE,secInfo.getProcessType());
			spin.put(PARAM_KEY_PURCHASING_COST,secInfo.getPurchasingCost());
			spin.put(PARAM_KEY_PURCHASING_DATE,secInfo.getPurchasingDate());
			spin.put(PARAM_KEY_RCV_INVESTOR_ACC_NO,secInfo.getRcvAccNo());
			spin.put(PARAM_KEY_RCV_INVESTOR_NAME,secInfo.getRcvInvsName());
			spin.put(PARAM_KEY_RCV_INVESTOR_REG_NO,secInfo.getRcvInvsRegNo());
			spin.put(PARAM_KEY_RCV_INVESTOR_SURNAME,secInfo.getRcvInvsSurname());
			spin.put(PARAM_KEY_RCV_INVESTOR_TITLE,secInfo.getRcvInvsTitlle());
			spin.put(PARAM_KEY_RCV_MEMBER_ID,secInfo.getRcvMemberCode());
			spin.put(PARAM_KEY_RCV_INVESTOR_SUB_ACC_NO,secInfo.getRcvSubAccNo());
			spin.put(PARAM_KEY_TRANSFER_REASON,secInfo.getReasonCode());
			spin.put(PARAM_KEY_SEC_ADD_DEF_CODE,secInfo.getSecAddDefCode());
			spin.put(PARAM_KEY_SENDER_INVESTOR_ACC_NO,secInfo.getSendAccNo());
			spin.put(PARAM_KEY_SEC_SEND_INVS_KEY,secInfo.getSendInvRefKey());
			spin.put(PARAM_KEY_SENDER_INVESTOR_REF,secInfo.getSendInvRefNo());
			spin.put(PARAM_KEY_SENDER_INVESTOR_DESC,secInfo.getSendInvsDesc());
			spin.put(PARAM_KEY_SEND_INVS_TAX_NO,secInfo.getSendInvsTaxNo());
			spin.put(PARAM_KEY_SENDER_MEMBER_ID,secInfo.getSendMemberCode());
			spin.put(PARAM_KEY_SENDER_MEMBER_DESC,secInfo.getSendMemberDesc());
			spin.put(PARAM_KEY_SENDER_INVESTOR_SUB_ACC_NO,secInfo.getSendSubAccNo());
			spin.put(PARAM_KEY_TAX_RATE,secInfo.getTaxRate());
			spin.put(PARAM_KEY_VALOR_DATE,secInfo.getValueDate());
			spin.put(PARAM_KEY_PRIORITY,secInfo.getPriority());
			spin.put(PARAM_KEY_BLOCKAGE_CODE,TRANSFER_BLOCKAGE_CODE_ONLY_VALOR_DATE);
			spin.put(PARAM_KEY_IMMEDIATE_TRANSFER,TRANSFER_IS_NOT_IMMEDIATE);
			spin.put(PARAM_KEY_PARTIAL_BLOCKAGE,
							StringUtils.equals(secInfo.getPartialTrans(), TRANSFER_IS_PARTIAL_TRANSFER)
							? TRANSFER_IS_PARTIAL_BLOCKAGE
							: TRANSFER_IS_NOT_PARTIAL_BLOCKAGE);
			spin.put(PARAM_KEY_PARTIAL_TRANSFER,
							StringUtil.isBlank(secInfo.getPartialTrans()) 
							? TRANSFER_IS_NOT_PARTIAL_TRANSFER
							: secInfo.getPartialTrans());
			spin.put(PARAM_KEY_KT_PROCESS_TO_END_AUTH_FLAG,KT_PROCESS_TO_END_AUTH_FLAG);
			spin.put(PARAM_KEY_GUARANTEE_TRANSFER,TRANSFER_IS_NOT_GUARANTEED);
			spin.put(PARAM_KEY_ORDER_INDEX,ORDER_INDEX_1);
			spin.put(PARAM_KEY_MSG_CHANNEL, PARAM_KEY_CSV);
			spin.put(PARAM_KEY_CSV_ROW, secInfo.toString());
			spin.put(PARAM_KEY_SENDER_MEMBER, spin.getAsString(PARAM_KEY_SENDER_MEMBER_ID));
			boolean executeSerial = CacheUtil.getGeneralParamValue(GP_REST_KT_EXECUTE_SERIAL, KSPConstants.HAYIR).equals(KSPConstants.EVET);
			
			if(executeSerial)
				ServiceExecuter.executeOIInNewTx(spin);
			else
				ServiceExecuter.executeOIInQueue(spin, JMSConstants.WEBLOGIC_JMS_TRANSFER_QUEUE);

			MkkResponse mkkResponse = ApiUtil.getMkkResponse(responseHeader, null);
			response = Response.ok().entity(mkkResponse).build();
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkResponse mkkResponse = ApiUtil.getMkkResponse(responseHeader, e);
			response = Response.ok().entity(mkkResponse).build();
		}		
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		}
		finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.SECURITY_TRANSFER_API);		
		}
		return response;
    }
}
