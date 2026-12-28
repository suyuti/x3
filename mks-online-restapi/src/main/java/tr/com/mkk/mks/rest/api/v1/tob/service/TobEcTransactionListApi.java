package tr.com.mkk.mks.rest.api.v1.tob.service;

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
import tr.com.mkk.ksp.common.intface.KspServiceParamConstants;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_DESC;

import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.tob.model.TobTransactionListItem;
import tr.com.mkk.mks.rest.api.v1.tob.model.TobTransactionListRequest;
import tr.com.mkk.mks.rest.api.v1.tob.model.TobTransactionListResponse;

import java.util.ArrayList;
import java.util.HashMap;


@Path("tob")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class TobEcTransactionListApi {
	
	private static final String SERVICE_PARAM_REQUEST_TRANSACTION_LIST = "transactionList";
	private static final String SERVICE_PARAM_REQUEST_TRANSACTION = "transaction";		
	private static final String SERVICE_PARAM_REQUEST_GROUP = "group";

	@POST
	@Path("/ec-transaction-list")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "TOB İşlem Listesi Servisi", description = "TOB İşlem Listesi Servisi", operationId = "topEcTransactionList", tags = {"TOB" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response",	content = @Content(mediaType = "application/json", schema = @Schema(implementation = TobTransactionListResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response getTobEcDgsList(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) TobTransactionListRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		TobTransactionListResponse transactionListResponse = new TobTransactionListResponse();
		try {

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, new Gson().toJson(message), ApiType.TOB_EC_TRANSACTION_LIST_API);

			SP spin = new SP(messageSP);

			spin.setServiceName(MksServiceEnum.OI_TOB_EC_TRANSACTION_LIST);
			spin.put(PARAM_KEY_MERNIS, message.getTransactionListInfo().getIdentity());
			spin.put(PARAM_KEY_TAX_NO, message.getTransactionListInfo().getTaxNo());
			spin.put(PARAM_KEY_ISIN, message.getTransactionListInfo().getIsin());
			spin.put(PARAM_KEY_SEC_TYPE_DESC, message.getTransactionListInfo().getSecTypeDesc());

			SP spOut = ServiceExecuter.executeOIInNewTx(spin);

			transactionListResponse.setResponseHeader(responseHeader);
			transactionListResponse.setResponse(ApiUtil.getResponseType(null));

			ArrayList<HashMap<String, String>> transactionListResult = getTransactionList(spOut, transactionListResponse);

			for (int a = 0; a < transactionListResult.size(); a++) {

				HashMap<String, String> row = transactionListResult.get(a); // transactionItem
				TobTransactionListItem item=new TobTransactionListItem();		
				
				item.setDirection(row.get(KspServiceParamConstants.SERVICE_KEY_DIRECTION));			
				item.setTransactionDate(row.get(KspServiceParamConstants.SERVICE_KEY_TRANSACTION_DATE)); 	
				item.setTransactionTime(row.get(KspServiceParamConstants.SERVICE_KEY_TRANSACTION_TIME));	
				item.setTransactionMkkNo(row.get(KspServiceParamConstants.SERVICE_KEY_TRANSACTION_MKK_NO)); 
				item.setInstructionDesc(row.get(KspServiceParamConstants.SERVICE_KEY_INSTRUCTION_DESC));
				item.setIsin(row.get(KspServiceParamConstants.SERVICE_KEY_ISIN));	
				item.setIsinDesc(row.get(KspServiceParamConstants.SERVICE_KEY_ISIN_DESC)); 			
				item.setHarvestPeriod(row.get(KspServiceParamConstants.SERVICE_KEY_HARVEST_PERIOD)); 	
				item.setLastDepositDate(row.get(KspServiceParamConstants.SERVICE_KEY_LAST_DEPOSIT_DATE)); 	
				item.setMemberCode(row.get(KspServiceParamConstants.SERVICE_KEY_MEMBER_CODE));
				item.setAccountNo(row.get(KspServiceParamConstants.SERVICE_KEY_ACCOUNT_NO));	
				item.setTransactionAmount(row.get(KspServiceParamConstants.SERVICE_KEY_TRANSACTION_AMOUNT)); 
				
				transactionListResponse.addTransactionListItem(item);
			}
			
			response = Response.ok().entity(transactionListResponse).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);		
			transactionListResponse.setResponseHeader(responseHeader);
			transactionListResponse.setResponse(ApiUtil.getResponseType(e));
			transactionListResponse.setTransactionList(new ArrayList<>());		
			response = Response.ok().entity(transactionListResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,	ApiType.TOB_EC_TRANSACTION_LIST_API);
		}
		return response;
	}
	@SuppressWarnings("unchecked")
	private ArrayList<HashMap<String, String>> getTransactionList(SP spOut,TobTransactionListResponse transactionListResponse) throws KSPException {

		ArrayList<HashMap<String, String>> resultList = new ArrayList<>();

		if (!spOut.existsAndNotBlank(SERVICE_PARAM_REQUEST_GROUP))
			return resultList;

		ArrayList<HashMap<Object, Object>> mainGroupList = spOut.getAsObject(SERVICE_PARAM_REQUEST_GROUP, ArrayList.class);

		if (mainGroupList.isEmpty())
			return resultList;
		
		HashMap<Object, Object> firstGroup = mainGroupList.get(0);

		if (firstGroup.isEmpty())
			return resultList;
		
		transactionListResponse.setMernis(Tools.defaultEmptyIfNull(firstGroup.get(KspServiceParamConstants.SERVICE_KEY_MERNIS)));
		transactionListResponse.setTaxNo(Tools.defaultEmptyIfNull(firstGroup.get(KspServiceParamConstants.SERVICE_KEY_TAX_NO)));
		transactionListResponse.setNameSurnameTitle(Tools.defaultEmptyIfNull(firstGroup.get(KspServiceParamConstants.SERVICE_KEY_NAME_SURNAME_TITLE)));
		transactionListResponse.setSecType(Tools.defaultEmptyIfNull(firstGroup.get(KspServiceParamConstants.SERVICE_KEY_SEC_TYPE)));
			
		ArrayList<HashMap<Object, Object>> transactionListContainer = (ArrayList<HashMap<Object, Object>>) firstGroup.get(SERVICE_PARAM_REQUEST_TRANSACTION_LIST);

		if (transactionListContainer.isEmpty())
			return resultList;
		HashMap<Object, Object> firstTransactionContainer = transactionListContainer.get(0);

		if (firstTransactionContainer.isEmpty())
			return resultList;
		resultList = (ArrayList<HashMap<String, String>>) firstTransactionContainer.get(SERVICE_PARAM_REQUEST_TRANSACTION);
		return resultList;
	}

}
