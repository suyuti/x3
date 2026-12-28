package tr.com.mkk.mks.rest.api.v1.sgk.service;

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
import tr.com.mkk.ksp.common.intface.ErrorConstants;

import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_IDENTITY_NUMBER;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_TAX_IDENTITY_NO;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_INVESTOR_NAME_TITLE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_MEMBER_TITLE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_NOTIFY_AGENCY;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_SEC_CLASS_DESC;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_PORTFOLIO_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SGK_MEMBER_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERNIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_NO;

import tr.com.mkk.ksp.core.cache.CacheUtil;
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
import tr.com.mkk.mks.rest.api.v1.sgk.model.SgkBalanceQueryRequest;
import tr.com.mkk.mks.rest.api.v1.sgk.model.SgkBalanceQueryResponse;
import tr.com.mkk.mks.rest.api.v1.sgk.model.SgkInvestorBalanceDetail;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

@Path("sgk")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class SgkBalanceQueryApi {

	private static final String TAG_NAME_INV_BALANCE_DETAIL = "investorBalanceDetail";

	@POST
	@Path("/balance-query")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "SGK Yatırımcı Hesap ve Bakiye Sorgulama Servisi", description = "SGK Yatırımcı Hesap ve Bakiye Sorgulama Servisi", operationId = "sgkBalanceQuery", tags = { "SGK" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = SgkBalanceQueryResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response getInvestorBalanceList(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) SgkBalanceQueryRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		SgkBalanceQueryResponse investorBalanceListResponse = new SgkBalanceQueryResponse();
		try {
			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, new Gson().toJson(message), ApiType.SGK_BALANCE_QUERY_API);

			SP spin = new SP(messageSP);

			String authMember = CacheUtil.getGeneralParamByKeyCode(PARAM_KEY_SGK_MEMBER_LIST, "").getKeyValue();
			List<String> authMemberList = Arrays.asList(authMember.trim().split(","));

			if (!authMemberList.contains(message.getRequestHeader().getSenderMember())) {
				throw new KSPException(ErrorConstants.Y350_errorCode,
						"Gönderilen üye kodu ile sorgulama yapılamamaktadır.");
			}

			spin.setServiceName(MksServiceEnum.OI_SGK_BALANCE_QUERY);
			spin.put(PARAM_KEY_MERNIS, message.getBalanceQueryInfo().getIdentityNumber());
			spin.put(PARAM_KEY_TAX_NO, message.getBalanceQueryInfo().getTaxIdentityNo());

			SP spOut = ServiceExecuter.executeOIInNewTx(spin);

			investorBalanceListResponse.setResponseHeader(responseHeader);
			investorBalanceListResponse.setResponse(ApiUtil.getResponseType(null));

			setInvestorBalanceList(spOut, investorBalanceListResponse);

			response = Response.ok().entity(investorBalanceListResponse).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			investorBalanceListResponse.setResponseHeader(responseHeader);
			investorBalanceListResponse.setResponse(ApiUtil.getResponseType(e));
			investorBalanceListResponse.setInvestorBalanceList(new ArrayList<>());
			response = Response.ok().entity(investorBalanceListResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response,	ApiType.SGK_BALANCE_QUERY_API);
		}
		return response;
	}

	@SuppressWarnings("unchecked")
	private void setInvestorBalanceList(SP spOut, SgkBalanceQueryResponse sgkBalanceQueryResponse) throws KSPException {

		if (!spOut.existsAndNotBlank(TAG_NAME_INV_BALANCE_DETAIL))
			return;

		ArrayList<HashMap<Object, Object>> balanceList = spOut.getAsObject(TAG_NAME_INV_BALANCE_DETAIL,
				ArrayList.class);

		for (int i = 0; i < balanceList.size(); i++) {
			HashMap<Object, Object> row = balanceList.get(i);
			SgkInvestorBalanceDetail balanceDetail = new SgkInvestorBalanceDetail();

			balanceDetail.setIdentityNumber(Tools.defaultEmptyIfNull(row.get(SERVICE_KEY_IDENTITY_NUMBER)));
			balanceDetail.setTaxIdentityNo(Tools.defaultEmptyIfNull(row.get(SERVICE_KEY_TAX_IDENTITY_NO)));
			balanceDetail.setInvestorNameTitle(Tools.defaultEmptyIfNull(row.get(SERVICE_KEY_INVESTOR_NAME_TITLE)));
			balanceDetail.setMemberCode(Tools.defaultEmptyIfNull(row.get(SERVICE_KEY_MEMBER_CODE)));
			balanceDetail.setMemberTitle(Tools.defaultEmptyIfNull(row.get(SERVICE_KEY_MEMBER_TITLE)));
			balanceDetail.setNotifyAgency(Tools.defaultEmptyIfNull(row.get(SERVICE_KEY_NOTIFY_AGENCY)));
			balanceDetail.setAccountNo(Tools.defaultEmptyIfNull(row.get(SERVICE_KEY_ACCOUNT_NO)));
			balanceDetail.setSecClassCode(Tools.defaultEmptyIfNull(row.get(SERVICE_KEY_SEC_CLASS_CODE)));
			balanceDetail.setSecClassDesc(Tools.defaultEmptyIfNull(row.get(SERVICE_KEY_SEC_CLASS_DESC)));
			balanceDetail.setPortfolioValue(Tools.defaultEmptyIfNull(row.get(SERVICE_KEY_PORTFOLIO_VALUE)));

			sgkBalanceQueryResponse.addSgkInvestorBalanceDetail(balanceDetail);
		}
	}
}
