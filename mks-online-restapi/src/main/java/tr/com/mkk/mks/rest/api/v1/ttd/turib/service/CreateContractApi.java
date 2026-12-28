package tr.com.mkk.mks.rest.api.v1.ttd.turib.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTRACT_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTRACT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SETTLEMENT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANSACTION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELLER_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELLER_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BUYER_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BUYER_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CONTRACT_TYPE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_CONTRACT_RESULT;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_DEPO_DAY_COUNT_LIST;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_DEPO_DAY_COUNT_INFO;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_DEPO_DAY_COUNT;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_ERROR_LIST;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_ERROR_INFO;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_ERROR_DESC;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_CONTRACT_NO;

import java.util.ArrayList;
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
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.CreateContractRequest;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.CreateContractResponse;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.CreateContractResult;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.DepoDayCountInfo;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.ErrorInfo;

@Path("ttd/turib")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-09-15T10:49:32.331140095Z[GMT]")
public class CreateContractApi implements KSPConstants {

	@POST
	@Path("/create-contract")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "CreateContractServiceApi", description = "Turib İşlem Defteri Sözleşme Bildirim Servisi", tags = { "TTD" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = CreateContractResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Internal Server Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response createContract(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) CreateContractRequest request) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		CreateContractResponse investorInfosResponse = new CreateContractResponse();

		try {
			String requestMessage = new Gson().toJson(request);
			SP messageSP = ApiUtil.createMessage(request.getRequestHeader(), responseHeader, requestMessage, ApiType.CREATE_CONTRACT_SERVICE_API);

			SP serviceSP = new SP(messageSP);
			serviceSP.setServiceName(MksServiceEnum.TURIB_CREATE_CONTRACT);
			for (int i = 0; i < request.getCreateContractInfoList().size(); i++) {
				serviceSP.put(PARAM_KEY_CONTRACT_LIST, i, PARAM_KEY_CONTRACT_NO, request.getCreateContractInfoList().get(i).getContractNo());
				serviceSP.put(PARAM_KEY_CONTRACT_LIST, i, PARAM_KEY_SETTLEMENT_DATE, request.getCreateContractInfoList().get(i).getSettlementDate());
				serviceSP.put(PARAM_KEY_CONTRACT_LIST, i, PARAM_KEY_TRANSACTION_DATE, request.getCreateContractInfoList().get(i).getTransactionDate());
				serviceSP.put(PARAM_KEY_CONTRACT_LIST, i, PARAM_KEY_SELLER_MEMBER_ID, request.getCreateContractInfoList().get(i).getSellerMemberId());
				serviceSP.put(PARAM_KEY_CONTRACT_LIST, i, PARAM_KEY_SELLER_ACC_NO, request.getCreateContractInfoList().get(i).getSellerAccNo());
				serviceSP.put(PARAM_KEY_CONTRACT_LIST, i, PARAM_KEY_BUYER_MEMBER_ID, request.getCreateContractInfoList().get(i).getBuyerMemberId());
				serviceSP.put(PARAM_KEY_CONTRACT_LIST, i, PARAM_KEY_BUYER_ACC_NO, request.getCreateContractInfoList().get(i).getBuyerAccNo());
				serviceSP.put(PARAM_KEY_CONTRACT_LIST, i, PARAM_KEY_ISIN, request.getCreateContractInfoList().get(i).getIsin());
				serviceSP.put(PARAM_KEY_CONTRACT_LIST, i, PARAM_KEY_ADD_DEF_CODE, request.getCreateContractInfoList().get(i).getAddDefCode());
				serviceSP.put(PARAM_KEY_CONTRACT_LIST, i, PARAM_KEY_AMOUNT, request.getCreateContractInfoList().get(i).getAmount());
				serviceSP.put(PARAM_KEY_CONTRACT_LIST, i, PARAM_KEY_CONTRACT_TYPE, request.getCreateContractInfoList().get(i).getContractType());
			}
			SP spOut = ServiceExecuter.executeOIInNewTx(serviceSP);

			investorInfosResponse.setCreateContractResultList(getResponse(spOut));
			investorInfosResponse.setResponseHeader(responseHeader);
			investorInfosResponse.setResponse(ApiUtil.getResponseType(null));

			response = Response.ok().entity(investorInfosResponse).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			investorInfosResponse.setResponseHeader(responseHeader);
			investorInfosResponse.setResponse(ApiUtil.getResponseType(e));
			investorInfosResponse.setCreateContractResultList(new ArrayList<>());
			response = Response.ok().entity(investorInfosResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.CREATE_CONTRACT_SERVICE_API);
		}

		return response;
	}

	@SuppressWarnings("unchecked")
	private List<CreateContractResult> getResponse(SP spOut) throws KSPException {

		List<CreateContractResult> responseList = new ArrayList<>();

		Map<String, Object> internalMap = spOut.getInternalHashMap();

		List<Map<String, Object>> contractResultList = (List<Map<String, Object>>) internalMap.get(SERVICE_KEY_CONTRACT_RESULT);

		if (contractResultList != null) {
			for (Map<String, Object> contractMap : contractResultList) {
				CreateContractResult createContractResult = new CreateContractResult();

				List<Map<String, Object>> depoDayCountMapList = (List<Map<String, Object>>) contractMap.get(SERVICE_KEY_DEPO_DAY_COUNT_LIST);
				List<DepoDayCountInfo> depoDayCountList = new ArrayList<>();
				if (depoDayCountMapList != null) {
					for (Map<String, Object> depoMap : depoDayCountMapList) {
						List<Map<String, Object>> depoDayCountInfoList = (List<Map<String, Object>>) depoMap.get(SERVICE_KEY_DEPO_DAY_COUNT_INFO);
						if (depoDayCountInfoList != null) {
							for (Map<String, Object> infoMap : depoDayCountInfoList) {
								DepoDayCountInfo depoInfo = new DepoDayCountInfo();
								depoInfo.setAmount(infoMap.get(SERVICE_KEY_AMOUNT).toString());
								depoInfo.setDepoDayCount(infoMap.get(SERVICE_KEY_DEPO_DAY_COUNT).toString());
								depoDayCountList.add(depoInfo);
							}
						}
					}
				}
				createContractResult.setDepoDayCountList(depoDayCountList);

				List<Map<String, Object>> errorMapList = (List<Map<String, Object>>) contractMap.get(SERVICE_KEY_ERROR_LIST);
				List<ErrorInfo> errorList = new ArrayList<>();
				if (errorMapList != null) {
					for (Map<String, Object> errorMap : errorMapList) {
						List<Map<String, Object>> errorInfoList = (List<Map<String, Object>>) errorMap.get(SERVICE_KEY_ERROR_INFO);
						if (errorInfoList != null) {
							for (Map<String, Object> errorInfoMap : errorInfoList) {
								ErrorInfo errorInfo = new ErrorInfo();
								errorInfo.setErrorCode((String) errorInfoMap.get(SERVICE_KEY_ERROR_CODE));
								errorInfo.setErrorDesc((String) errorInfoMap.get(SERVICE_KEY_ERROR_DESC));
								errorList.add(errorInfo);
							}
						}
					}
				}
				createContractResult.setErrorList(errorList);

				createContractResult.setContractNo(contractMap.get(SERVICE_KEY_CONTRACT_NO).toString());

				responseList.add(createContractResult);
			}
		}
		return responseList;
	}
}