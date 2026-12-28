package tr.com.mkk.mks.rest.api.v1.ttd.turib.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CREATION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LICENCE_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ONLY_HAS_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BRANCH_STOCK;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BRANCH_STOCK_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CREATION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CUSTODY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ECOMMODITY_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ECOMMODITY_GROUP;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ECOMMODITY_SUB_GROUP;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ECOMMODITY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ECOMMODITY_UNIT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_EXCHANGE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_FIRST_ISSUE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_HARVERST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_HAS_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_DESCRIPTION;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_DETAIL_INFO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_LAST_DEPOSIT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_LD_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_LICENCE_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MINISTRY_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_NET_STOCK;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ORIGIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEC_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_STOCK;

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
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.BranchStock;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.ElusIsinDetailsRequest;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.ElusIsinDetailsResponse;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.IsinDetailInfoItem;

@Path("ttd/turib")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ElusIsinDetailsApi {
	@POST
	@Path("/elus-isin-details")
	@Consumes(MediaType.APPLICATION_JSON)
	@Produces(MediaType.APPLICATION_JSON)
	@Operation(summary = "Get Elus Isin Details", description = "TURIB Elüs Isin Detay Bilgileri", tags = { "TURIB" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = ElusIsinDetailsResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response elusIsinDetails(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) ElusIsinDetailsRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		ElusIsinDetailsResponse elusIsinDetailsResponse = new ElusIsinDetailsResponse();

		try {

			String requestMessage = new Gson().toJson(message);
			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.GET_ELUS_ISIN_DETAILS_API);

			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.OI_ELUS_TURIB_GET_ELUS_ISIN_DETAILS);

			spin.put(PARAM_KEY_CREATION_DATE, message.getCreationDate());
			spin.put(PARAM_KEY_LD_MEMBER_ID, message.getLdMbrId());
			spin.put(PARAM_KEY_SEC_TYPE_CODE, message.getSecTypeCode());
			spin.put(PARAM_KEY_ONLY_HAS_BALANCE, message.getOnlyHasBalance());
			spin.put(PARAM_KEY_LICENCE_NUMBER, message.getLicenceNumber());

			SP spOut = ServiceExecuter.executeOIInNewTx(spin);
			elusIsinDetailsResponse.setResponseHeader(responseHeader);
			elusIsinDetailsResponse.setResponse(ApiUtil.getResponseType(null));

			
			List<IsinDetailInfoItem> isinDetailInfoList = new ArrayList<>();

			if (spOut.existsKey(QUERY_PARAM_ISIN_DETAIL_INFO)) {
				@SuppressWarnings("rawtypes")
				ArrayList resultList = spOut.getAsObject(QUERY_PARAM_ISIN_DETAIL_INFO, ArrayList.class);
				for (int i = 0; i < resultList.size(); i++) {
					@SuppressWarnings("unchecked")
					HashMap<String, Object> row = (HashMap<String, Object>) resultList.get(i);
					IsinDetailInfoItem isinDetailInfoItem = new IsinDetailInfoItem();

					isinDetailInfoItem.setIsin(Tools.defaultEmptyIfNull(row.get(QUERY_PARAM_ISIN)));
					isinDetailInfoItem.setIsinDescription(Tools.defaultEmptyIfNull(row.get(QUERY_PARAM_ISIN_DESCRIPTION)));
					isinDetailInfoItem.setCreationDate(Tools.defaultEmptyIfNull(row.get(QUERY_PARAM_CREATION_DATE)));
					isinDetailInfoItem.setSecTypeCode(Tools.defaultEmptyIfNull(row.get(QUERY_PARAM_SEC_TYPE_CODE)));
					isinDetailInfoItem.setEcommodityClass(Tools.defaultEmptyIfNull(row.get(QUERY_PARAM_ECOMMODITY_CLASS)));
					isinDetailInfoItem.setEcommodityGroup(Tools.defaultEmptyIfNull(row.get(QUERY_PARAM_ECOMMODITY_GROUP)));
					isinDetailInfoItem.setEcommoditySubgroup(Tools.defaultEmptyIfNull(row.get(QUERY_PARAM_ECOMMODITY_SUB_GROUP)));
					isinDetailInfoItem.setLastDepositDate(Tools.defaultEmptyIfNull(row.get(QUERY_PARAM_LAST_DEPOSIT_DATE)));
					isinDetailInfoItem.setHarverstDate(Tools.defaultEmptyIfNull(row.get(QUERY_PARAM_HARVERST_DATE)));
					isinDetailInfoItem.setExchangeCode(Tools.defaultEmptyIfNull(row.get(QUERY_PARAM_EXCHANGE_CODE)));
					isinDetailInfoItem.setOrigin(Tools.defaultEmptyIfNull(row.get(QUERY_PARAM_ORIGIN)));
					isinDetailInfoItem.setLdMemberId(Tools.defaultEmptyIfNull(row.get(QUERY_PARAM_LD_MEMBER_ID)));
					isinDetailInfoItem.setLicenceNumber(Tools.defaultEmptyIfNull(row.get(QUERY_PARAM_LICENCE_NUMBER)));
					isinDetailInfoItem.setBranchCode(Tools.defaultEmptyIfNull(row.get(QUERY_PARAM_BRANCH_CODE)));
					isinDetailInfoItem.setMinistryBranchCode(Tools.defaultEmptyIfNull(row.get(QUERY_PARAM_MINISTRY_BRANCH_CODE)));
					isinDetailInfoItem.setHasBalance(Tools.defaultEmptyIfNull(row.get(QUERY_PARAM_HAS_BALANCE)));
					isinDetailInfoItem.setNetStock(Tools.defaultEmptyIfNull(row.get(QUERY_PARAM_NET_STOCK)));
					isinDetailInfoItem.setEcomodityType(Tools.defaultEmptyIfNull(row.get(QUERY_PARAM_ECOMMODITY_TYPE)));
					isinDetailInfoItem.setEcomodityUnit(Tools.defaultEmptyIfNull(row.get(QUERY_PARAM_ECOMMODITY_UNIT)));
					isinDetailInfoItem.setFirstIssueDate(Tools.defaultEmptyIfNull(row.get(QUERY_PARAM_FIRST_ISSUE_DATE)));
					isinDetailInfoItem.setBranchStockList(setStockList(row));
					
					isinDetailInfoList.add(isinDetailInfoItem);

				}
			}

			elusIsinDetailsResponse.setIsinDetailInfoList(isinDetailInfoList);
			response = Response.ok().entity(elusIsinDetailsResponse).build();

		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			elusIsinDetailsResponse.setResponseHeader(responseHeader);
			elusIsinDetailsResponse.setResponse(ApiUtil.getResponseType(e));
			elusIsinDetailsResponse.setIsinDetailInfoList(new ArrayList<>());
			response = Response.ok().entity(elusIsinDetailsResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,	ApiType.GET_ELUS_ISIN_DETAILS_API);
		}
		return response;
	}
	
	@SuppressWarnings("unchecked")
	private ArrayList<BranchStock> setStockList(HashMap<String, Object> stockMap) {
		ArrayList<BranchStock> branchStockInfoList = new ArrayList<BranchStock>();

		List<Map<String, Object>> branchStockList = (List<Map<String, Object>>) stockMap
				.get(QUERY_PARAM_BRANCH_STOCK_LIST);

		if (branchStockList != null) {
			for (Map<String, Object> branchStockListMap : branchStockList) {

				List<Map<String, Object>> branchStock = (List<Map<String, Object>>) branchStockListMap
						.get(QUERY_PARAM_BRANCH_STOCK);

				if (branchStock != null) {
					for (Map<String, Object> stockList : branchStock) {
						BranchStock info = new BranchStock();
						info.setCustodyType(stockList.get(QUERY_PARAM_CUSTODY_TYPE).toString());
						info.setStock(stockList.get(QUERY_PARAM_STOCK).toString());
						branchStockInfoList.add(info);
					}
				}
			}
		}
		return branchStockInfoList;
	}
}
