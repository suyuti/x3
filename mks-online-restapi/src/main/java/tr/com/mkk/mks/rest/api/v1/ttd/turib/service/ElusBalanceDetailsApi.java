package tr.com.mkk.mks.rest.api.v1.ttd.turib.service;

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
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.BalanceDetailInfoItem;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.ElusBalanceDetailRequest;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.ElusBalanceDetailResponse;

import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Path("ttd/turib")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ElusBalanceDetailsApi {

	@SuppressWarnings("unchecked")
	@POST
	@Path("/balance-detail")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(	summary = "Turib Bakiye Servisi", description = "Turib Bakiye Servisi",	operationId = "balanceDetail", tags = {"TTD" })
	@ApiResponses(value = {	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response",	content = @Content(mediaType = "application/json", schema = @Schema(implementation = ElusBalanceDetailResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request",	content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response getElusBalanceDetails(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) ElusBalanceDetailRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		ElusBalanceDetailResponse balanceDetailResponse = new ElusBalanceDetailResponse();
		try {

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, new Gson().toJson(message), ApiType.BALANCE_DETAIL_API);

			SP spin = new SP(messageSP);

			spin.setServiceName(MksServiceEnum.ELUS_TURIB_BALANCE_DETAILS);
			spin.put(KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE, message.getAddDefCode());
			spin.put(KSPParameterConstants.PARAM_KEY_SUB_ACC_CODE, message.getSubAccountCode());
			spin.put(KSPParameterConstants.PARAM_KEY_ISIN, message.getIsin());
			spin.put(KSPParameterConstants.PARAM_KEY_LICENCE_NUMBER, message.getLicenceNumber());

			SP spOut = ServiceExecuter.executeOIInNewTx(spin);

			balanceDetailResponse.setResponseHeader(responseHeader);
			balanceDetailResponse.setResponse(ApiUtil.getResponseType(null));

			@SuppressWarnings("rawtypes")
			ArrayList resultList = spOut.existsAndNotBlank(QUERY_PARAM_BALANCE_DETAIL_INFO)
					? spOut.getAsObject(QUERY_PARAM_BALANCE_DETAIL_INFO, ArrayList.class)
					: new ArrayList();
			List<BalanceDetailInfoItem> balanceDetailInfoList = new ArrayList<>();

			for (int i = 0; i < resultList.size(); i++) {
				HashMap<String, Object> row = (HashMap<String, Object>) resultList.get(i);
				BalanceDetailInfoItem balanceDetailInfo = new BalanceDetailInfoItem();
				String balance = row.get(QUERY_PARAM_BALANCE) == null ? "" : row.get(QUERY_PARAM_BALANCE).toString();

				balanceDetailInfo.setMemberCode(row.get(QUERY_PARAM_MEMBER_CODE).toString()); // ÜYE KODU
				balanceDetailInfo.setMemberTitle(row.get(QUERY_PARAM_MEMBER_TITLE).toString()); // ÜYE ÜNVANI
				balanceDetailInfo.setIsin(row.get(QUERY_PARAM_ISIN).toString()); // KIYMET KODU
				balanceDetailInfo.setIsinDesc(row.get(QUERY_PARAM_ISIN_DESCRIPTION).toString()); // KIYMET ADI
				balanceDetailInfo.setSecTypeCode(row.get(QUERY_PARAM_SEC_TYPE_CODE).toString()); // KIYMET TİPİ
				balanceDetailInfo.setAccountNo(row.get(QUERY_PARAM_ACCOUNT_NO).toString()); // HESAP NUMARASI
				balanceDetailInfo.setSubAccCode(row.get(QUERY_PARAM_SUB_ACC_CODE).toString()); // ALT HESAP KODU
				balanceDetailInfo.setSubAccDesc(row.get(QUERY_PARAM_SUB_ACC_DESC).toString()); // ALT HESAP AÇIKLAMASI
				balanceDetailInfo.setAddDefCode(row.get(QUERY_PARAM_ADD_DEF_CODE).toString()); // EK TANIM
				balanceDetailInfo.setBalance(balance); // BAKİYE
				balanceDetailInfo.setRegistryNo(row.get(QUERY_PARAM_REGISTRY_NO).toString()); // SİCİL NUMARASI
				balanceDetailInfo.setMernis(row.get(QUERY_PARAM_MERNIS).toString()); // TC KİMLİK NUMARASI
				balanceDetailInfo.setTaxNo(row.get(QUERY_PARAM_TAX_NO).toString()); // VERGİ KİMLİK NUMARASI
				balanceDetailInfo.setMinistryBranchCode(row.get(QUERY_PARAM_MINISTRY_BRANCH_CODE).toString()); //BAKANLIK SUBE KODU
				balanceDetailInfo.setLicenceNumber(row.get(QUERY_PARAM_LICENCE_NUMBER).toString()); //LISANS NUMARASI

				balanceDetailInfoList.add(balanceDetailInfo);
			}

			balanceDetailResponse.setBalanceDetailInfoList(balanceDetailInfoList);

			response = Response.ok().entity(balanceDetailResponse).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);		
			balanceDetailResponse.setResponseHeader(responseHeader);
			balanceDetailResponse.setResponse(ApiUtil.getResponseType(e));
			balanceDetailResponse.setBalanceDetailInfoList(new ArrayList<>());		
			response = Response.ok().entity(balanceDetailResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,	ApiType.BALANCE_DETAIL_API);
		}
		return response;
	}
}
