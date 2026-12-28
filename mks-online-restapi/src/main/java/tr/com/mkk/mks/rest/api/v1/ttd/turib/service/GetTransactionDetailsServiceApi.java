package tr.com.mkk.mks.rest.api.v1.ttd.turib.service;

import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_COLLATERAL_INFO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INSTRUCTION_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INSTRUCTION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INSTRUCTION_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INSTRUCTION_INFO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INSTRUCTION_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INSTRUCTION_TIME;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_RCV_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_RCV_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_RCV_SUB_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_REASON;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_REF;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_SEND_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_SEND_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PL_SEND_SUB_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RCV_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RCV_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RCV_SUB_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEND_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEND_SUB_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TRANSACTION_DETAIL;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VALUE_DATE;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.GetTransactionDetailsRequest;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.GetTransactionDetailsResponse;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.TransactionCollateralInfo;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.TransactionDetail;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.TransactionDetailList;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.TransactionInstructionInfo;

@Path("ttd/turib")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-04-17T13:20:32.331140095Z[GMT]")
public class GetTransactionDetailsServiceApi implements KSPConstants {

	// private static final String XML_RESULT_KEY = "XML_RESULT";

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@POST
	@Path("/transaction-detail")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "GetTransactionDetailsServiceApi", description = "Hareket Servisi", tags = { "TTD" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GetTransactionDetailsResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response prohibitedInvestors(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) GetTransactionDetailsRequest message) {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		GetTransactionDetailsResponse getTransactionDetailsResponse = new GetTransactionDetailsResponse();

		TransactionDetailList transactionDetailList = new TransactionDetailList();

		try {
			String requestMessage = new Gson().toJson(message);
			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.GET_TRANSACTION_DETAILS_SERVICE_API);

			SP spin = new SP(messageSP);
			spin.put(KSPParameterConstants.PARAM_KEY_LW_MEMBER_CODE, message.getTransactionDetailsInfo().getLwMemberCode());
			spin.put(KSPParameterConstants.PARAM_KEY_ISIN, message.getTransactionDetailsInfo().getIsin());
			spin.put(KSPParameterConstants.PARAM_KEY_VALUE_DATE, message.getTransactionDetailsInfo().getValueDate());
			spin.put(KSPParameterConstants.PARAM_KEY_PL_DETAIL, message.getTransactionDetailsInfo().getPlcDetail());
			spin.setServiceName(MksServiceEnum.TURIB_GET_TRANSACTION_DETAILS);
			SP spOut = ServiceExecuter.executeOIInNewTx(spin);

			getTransactionDetailsResponse.setResponseHeader(responseHeader);
			getTransactionDetailsResponse.setResponse(ApiUtil.getResponseType(null));

			ArrayList resultList = spOut.existsAndNotBlank(QUERY_PARAM_TRANSACTION_DETAIL) ? spOut.getAsObject(QUERY_PARAM_TRANSACTION_DETAIL, ArrayList.class) : new ArrayList();

			List<TransactionDetail> transactionDetails = new ArrayList<>();

			for (int i = 0; i < resultList.size(); i++) {
			    HashMap<String, Object> row = (HashMap<String, Object>) resultList.get(i);
 
			    HashMap<String, Object> coll = null;
			    Object collObj = row.get(QUERY_PARAM_COLLATERAL_INFO);
			    if (collObj instanceof List && !((List) collObj).isEmpty() && ((List) collObj).get(0) instanceof Map) {
			        coll = (HashMap<String, Object>) ((List) collObj).get(0);
			    }

			    TransactionCollateralInfo ci = new TransactionCollateralInfo();
			    if (coll != null) {
			        ci.setPlSendSubAccNo (coll.get(QUERY_PARAM_PL_SEND_SUB_ACC_NO).toString());
			        ci.setPlRcvSubAccNo  (coll.get(QUERY_PARAM_PL_RCV_SUB_ACC_NO).toString());
			        ci.setPlSendMemberCode(coll.get(QUERY_PARAM_PL_SEND_MEMBER_CODE).toString());
			        ci.setPlSendAccNo    (coll.get(QUERY_PARAM_PL_SEND_ACC_NO).toString());
			        ci.setPlRef          (coll.get(QUERY_PARAM_PL_REF).toString());
			        ci.setPlRcvMemberCode(coll.get(QUERY_PARAM_PL_RCV_MEMBER_CODE).toString());
			        ci.setPlRcvAccNo     (coll.get(QUERY_PARAM_PL_RCV_ACC_NO).toString());
			        ci.setPlReason       (coll.get(QUERY_PARAM_PL_REASON).toString());
			    }

			    HashMap<String, Object> instr = null;
			    Object instrObj = row.get(QUERY_PARAM_INSTRUCTION_INFO);
			    if (instrObj instanceof List && !((List) instrObj).isEmpty() && ((List) instrObj).get(0) instanceof Map) {
			        instr = (HashMap<String, Object>) ((List) instrObj).get(0);
			    }

			    TransactionInstructionInfo ii = new TransactionInstructionInfo();
			    if (instr != null) {
			        ii.setInstructionTime(instr.get(QUERY_PARAM_INSTRUCTION_TIME).toString());
			        ii.setAmount        (instr.get(QUERY_PARAM_AMOUNT).toString());
			        ii.setSendSubAccNo  (instr.get(QUERY_PARAM_SEND_SUB_ACC_NO).toString());
			        ii.setRcvMemberCode (instr.get(QUERY_PARAM_RCV_MEMBER_CODE).toString());
			        ii.setRcvSubAccNo   (instr.get(QUERY_PARAM_RCV_SUB_ACC_NO).toString());
			        ii.setInstructionDate(instr.get(QUERY_PARAM_INSTRUCTION_DATE).toString());
			        ii.setValueDate     (instr.get(QUERY_PARAM_VALUE_DATE).toString());
			        ii.setInstructionCode(instr.get(QUERY_PARAM_INSTRUCTION_CODE).toString());
			        ii.setRcvAccNo      (instr.get(QUERY_PARAM_RCV_ACC_NO).toString());
			        ii.setAddDefCode    (instr.get(QUERY_PARAM_ADD_DEF_CODE).toString());
			        ii.setSendAccNo     (instr.get(QUERY_PARAM_SEND_ACC_NO).toString());
			        ii.setSenderMember  (instr.get(QUERY_PARAM_SENDER_MEMBER).toString());
			        ii.setInstructionId (instr.get(QUERY_PARAM_INSTRUCTION_ID).toString());
			        ii.setInstructionStat(instr.get(QUERY_PARAM_INSTRUCTION_STAT).toString());
			        ii.setIsin          (instr.get(QUERY_PARAM_ISIN).toString());
			    }

			    TransactionDetail td = new TransactionDetail();
			    td.setCollateralInfo(ci);
			    td.setInstructionInfo(ii);
			    transactionDetails.add(td);
			}

			TransactionDetailList tdl = new TransactionDetailList();
			tdl.setTransactionDetail(transactionDetails);
			getTransactionDetailsResponse.setTransactionDetailList(tdl);
			response = Response.ok().entity(getTransactionDetailsResponse).build();
			
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			getTransactionDetailsResponse.setResponseHeader(responseHeader);
			getTransactionDetailsResponse.setResponse(ApiUtil.getResponseType(e));
			transactionDetailList.setTransactionDetail(new ArrayList<>());
			getTransactionDetailsResponse.setTransactionDetailList(transactionDetailList);
			response = Response.ok().entity(getTransactionDetailsResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,	ApiType.GET_TRANSACTION_DETAILS_SERVICE_API);
		}

		return response;
	}
}
