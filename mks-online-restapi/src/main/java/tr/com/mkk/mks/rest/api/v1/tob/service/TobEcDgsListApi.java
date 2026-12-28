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

import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_MERNIS;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_SEC_TYPE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_NAME_SURNAME_TITLE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_PROCESS_DATE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_ISIN_DESC;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_HARVEST_PERIOD;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_LAST_DEPOSIT_DATE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_MEMBER_TITLE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_ELUS_STOCK_ENTRY_DATE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_ELUS_WAREHOUSE_CUSTODY_DATE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_AMOUNT;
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
import tr.com.mkk.mks.rest.api.v1.tob.model.DgsListRequest;
import tr.com.mkk.mks.rest.api.v1.tob.model.DgsListResponse;
import tr.com.mkk.mks.rest.api.v1.tob.model.DgsListResponseDgsListItem;
import tr.com.mkk.mks.rest.api.v1.tob.model.DgsListResponseGroupList;

import java.util.ArrayList;
import java.util.HashMap;


@Path("tob")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class TobEcDgsListApi {

	@SuppressWarnings("unchecked")
	@POST
	@Path("/ec-dgs-list")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "TOB DGS Kontrol Servisi",	description = "TOB DGS Kontrol Servisi", operationId = "tobEcDgsList", tags = {"TOB" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response",	content = @Content(mediaType = "application/json", schema = @Schema(implementation = DgsListResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request",	content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response getTobEcDgsList(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) DgsListRequest message) {

		final String SERVICE_PARAM_REQUEST_DGS_LIST = "dgsList";
		final String SERVICE_PARAM_REQUEST_GROUP = "group";
		final String SERVICE_PARAM_REQUEST_DGS = "dgs";

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		DgsListResponse dgsListResponse = new DgsListResponse();
		try {

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, new Gson().toJson(message), ApiType.TOB_EC_DGS_LIST_API);

			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.OI_TOB_EC_DGS_LIST);
			spin.put(PARAM_KEY_MERNIS, message.getDgsListInfo().getIdentity());
			spin.put(PARAM_KEY_TAX_NO, message.getDgsListInfo().getTaxNo());
			spin.put(PARAM_KEY_ISIN, message.getDgsListInfo().getIsin());
			spin.put(PARAM_KEY_SEC_TYPE_DESC, message.getDgsListInfo().getSecTypeDesc());

			SP spOut = ServiceExecuter.executeOIInNewTx(spin);
			
			dgsListResponse.setResponseHeader(responseHeader);
			dgsListResponse.setResponse(ApiUtil.getResponseType(null));

			if (spOut.existsAndNotBlank(SERVICE_PARAM_REQUEST_GROUP)) {
				ArrayList<HashMap<Object, Object>> groupList = spOut.getAsObject(SERVICE_PARAM_REQUEST_GROUP, ArrayList.class);// group

				for (int a = 0; a < groupList.size(); a++) {

					HashMap<Object, Object> group = groupList.get(a); // group
					DgsListResponseGroupList groupListItem = new DgsListResponseGroupList();

					groupListItem.setMernis(Tools.defaultEmptyIfNull(group.get(SERVICE_KEY_MERNIS)));
					groupListItem.setTaxNo(Tools.defaultEmptyIfNull(group.get(SERVICE_KEY_TAX_NO)));
					groupListItem.setSecType(Tools.defaultEmptyIfNull(group.get(SERVICE_KEY_SEC_TYPE)));
					groupListItem.setNameSurnameTitle(Tools.defaultEmptyIfNull(group.get(SERVICE_KEY_NAME_SURNAME_TITLE)));

					if (group.get(SERVICE_PARAM_REQUEST_DGS_LIST) != null) {
						ArrayList<HashMap<Object, Object>> dgsMapList = (ArrayList<HashMap<Object, Object>>) group.get(SERVICE_PARAM_REQUEST_DGS_LIST); // dgsList

						for (int b = 0; b < dgsMapList.size(); b++) {
							HashMap<Object, Object> dgsMap = dgsMapList.get(b); // dgs

							if (dgsMap.get(SERVICE_PARAM_REQUEST_DGS) != null) {
								ArrayList<HashMap<String, String>> dgsList = (ArrayList<HashMap<String, String>>) dgsMap.get(SERVICE_PARAM_REQUEST_DGS);

								for (HashMap<String, String> dgs : dgsList) {
									DgsListResponseDgsListItem dgsItem = new DgsListResponseDgsListItem();

									dgsItem.setProcessDate(Tools.defaultEmptyIfNull(dgs.get(SERVICE_KEY_PROCESS_DATE)));
									dgsItem.setIsin(Tools.defaultEmptyIfNull(dgs.get(SERVICE_KEY_ISIN)));
									dgsItem.setIsinDesc(Tools.defaultEmptyIfNull(dgs.get(SERVICE_KEY_ISIN_DESC)));
									dgsItem.setHarvestPeriod(Tools.defaultEmptyIfNull(dgs.get(SERVICE_KEY_HARVEST_PERIOD)));
									dgsItem.setLastDepositDate(Tools.defaultEmptyIfNull(dgs.get(SERVICE_KEY_LAST_DEPOSIT_DATE)));
									dgsItem.setMemberCode(Tools.defaultEmptyIfNull(dgs.get(SERVICE_KEY_MEMBER_CODE)));
									dgsItem.setMemberTitle(Tools.defaultEmptyIfNull(dgs.get(SERVICE_KEY_MEMBER_TITLE)));
									dgsItem.setAccountNo(Tools.defaultEmptyIfNull(dgs.get(SERVICE_KEY_ACCOUNT_NO)));
									dgsItem.setStockEntryDate(Tools.defaultEmptyIfNull(dgs.get(SERVICE_KEY_ELUS_STOCK_ENTRY_DATE)));
									dgsItem.setWarehouseCustodyDate(Tools.defaultEmptyIfNull(dgs.get(SERVICE_KEY_ELUS_WAREHOUSE_CUSTODY_DATE)));
									dgsItem.setAmount(Tools.defaultEmptyIfNull(dgs.get(SERVICE_KEY_AMOUNT)));
									groupListItem.addDgsListItem(dgsItem);
								}
							}
						}
					}
					dgsListResponse.addGroupListItem(groupListItem);
				}
			}
			response = Response.ok().entity(dgsListResponse).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);		
			dgsListResponse.setResponseHeader(responseHeader);
			dgsListResponse.setResponse(ApiUtil.getResponseType(e));
			dgsListResponse.setGroupList(new ArrayList<>());		
			response = Response.ok().entity(dgsListResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,	ApiType.TOB_EC_DGS_LIST_API);
		}
		return response;
	}
}
