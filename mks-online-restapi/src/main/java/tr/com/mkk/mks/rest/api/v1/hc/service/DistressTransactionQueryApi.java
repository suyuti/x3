package tr.com.mkk.mks.rest.api.v1.hc.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;

import java.util.ArrayList;
import java.util.List;

import static tr.com.mkk.ksp.common.intface.KSPConstants.*;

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
import tr.com.mkk.mks.rest.api.v1.hc.model.DistressTransactionQueryInfo;
import tr.com.mkk.mks.rest.api.v1.hc.model.DistressTransactionQueryRequest;
import tr.com.mkk.mks.rest.api.v1.hc.model.DistressTransactionQueryResponse;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;


@Path("hc")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-05-08T09:28:43.467516195Z[GMT]")
public class DistressTransactionQueryApi {

	/**
	 * @author fcephe
	 * @param message
	 * @return
	 */
	@POST
	@Path("/distress-transaction-query")
	@Consumes({MediaType.APPLICATION_JSON})
	@Produces({MediaType.APPLICATION_JSON})
	@Operation(summary = "HACİZ HAREKETLERİ SORGULAMA SERVİSİ", description = "Haciz Hareketleri Sorgulama Servisi", tags = { "HC Services" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = DistressTransactionQueryResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response distressTransactionQuery(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) DistressTransactionQueryRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		DistressTransactionQueryResponse distressTransactionQueryResponse = new DistressTransactionQueryResponse();

		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.HC_DISTRESS_TRANSACTION_QUERY_API);

			SP spIn = new SP(messageSP);

			spIn.setServiceName(MksServiceEnum.OI_HC_GET_DISTRESS_TRANSACTIONS);
						
			spIn.put(PARAM_KEY_REGISTRY_NO, message.getRegistryNumber());
			spIn.put(PARAM_KEY_ACC_NO, message.getAccountNumber());
			spIn.put(PARAM_KEY_TRANSACTION_DATE, message.getProcessDate());
			spIn.put(PARAM_KEY_OP_TYPE, message.getProcessType());
			spIn.put(PARAM_KEY_ORDER_INDEX, ORDER_INDEX_1);

			SP spOut = ServiceExecuter.executeOIInNewTx(spIn);
			
			List<DistressTransactionQueryInfo> distressTransactionQueryInfoList = new ArrayList<DistressTransactionQueryInfo>();
			
			if (!spOut.isTotallyEmpty()) {

				for (int i = 0; i < spOut.getSize(PARAM_KEY_LIST); i++) {
					DistressTransactionQueryInfo info = new DistressTransactionQueryInfo();
					info.setProcessType(spOut.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_PROCESS_TYPE));
					info.setRegistryNumber(spOut.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_REGISTRY_NO));
					info.setName(spOut.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_FIRST_NAME));
					info.setSurname(spOut.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_LAST_NAME));
					info.setTitle(spOut.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_TITLE));
					info.setNotifyAgency(spOut.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_EXECUTIVE_OFFICE));
					info.setFileNo(spOut.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_FILE_NO));
					info.setNotificationDate(spOut.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_NOTICE_DATE));
					info.setDistressAmount(spOut.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_DISTRESS_AMOUNT));
					info.setMemberCode(spOut.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_MBR_ID));
					info.setAccountNumber(spOut.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_MBR_ACC_NO));
					info.setSubAccount(spOut.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_SUB_ACC_DESC));
					info.setReason(spOut.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_DESCRIPTION));
					info.setMic(spOut.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_MIC));
					info.setIsin(spOut.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_ISIN));
					info.setAddDefCode(spOut.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_ADD_DEF_CODE));
					info.setTransDate(spOut.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_TRANSACTION_DATE));
					info.setRealizedAmount(spOut.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_EXEC_AMOUNT));
					info.setSecurityPrice(spOut.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_SECURITY_PRICE));
					info.setPriceDate(spOut.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_EXCH_PRICE_DATE));
					info.setAmountTL(spOut.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_TRL_AMOUNT));
					info.setTransactionReason(spOut.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_TRANS_REASON));
					info.setDistReason(spOut.getAsStringNotFound(PARAM_KEY_LIST, i, PARAM_KEY_DIST_REASON));
					distressTransactionQueryInfoList.add(info);
				}
			}

			distressTransactionQueryResponse.setDistressTransactionQueryInfoList(distressTransactionQueryInfoList);
			distressTransactionQueryResponse.setResponseHeader(responseHeader);
			distressTransactionQueryResponse.setResponse(ApiUtil.getResponseType(null));
			response = Response.ok().entity(distressTransactionQueryResponse).build();

		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			distressTransactionQueryResponse.setResponseHeader(responseHeader);
			distressTransactionQueryResponse.setResponse(ApiUtil.getResponseType(e));
			response = Response.ok().entity(distressTransactionQueryResponse).build();

		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.HC_DISTRESS_TRANSACTION_QUERY_API);
		}
		return response;
	}
}
