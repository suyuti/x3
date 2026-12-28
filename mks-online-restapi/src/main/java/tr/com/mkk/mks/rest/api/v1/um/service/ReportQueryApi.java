package tr.com.mkk.mks.rest.api.v1.um.service;

import java.util.ArrayList;
import java.util.List;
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
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.um.model.AccBalance;
import tr.com.mkk.mks.rest.api.v1.um.model.AccBalanceDetail;
import tr.com.mkk.mks.rest.api.v1.um.model.Investor;
import tr.com.mkk.mks.rest.api.v1.um.model.ReportQueryRequest;
import tr.com.mkk.mks.rest.api.v1.um.model.ReportQueryResponse;
import tr.com.mkk.mks.rest.api.v1.um.model.TransactionDetail;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INVESTORS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MASAK_SERVICES;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RETURN_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RETURN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSK_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSK_ACCOUNT_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSK_REPORT_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSK_REPORT_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSK_MEMBER_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSK_ACC_BALANCES;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSK_SUB_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSK_ACC_BALANCE_DETAILS;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSK_TRANSACTION_DETAILS;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSK_EXCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSK_GROUP_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSK_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSK_ISIN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSK_PREV_DAY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSK_SEC_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSK_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSK_TRANS_TIME;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSK_TRANS_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSK_TRANS_DATE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSK_TRANS_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSK_ENDING_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSK_SEND_RCV_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSK_IDENTITY_NUMBER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSK_INV_NAME;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MSK_CLOSING_PRICE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SUCCESS_MSG;
import static tr.com.mkk.ksp.common.intface.KSPConstants.RECEIVER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SENDER;


@Path("um")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-07-24T09:28:43.467516195Z[GMT]")
public class ReportQueryApi {

	/**
	 * @author fcephe
	 * @param message
	 * @return
	 */
	@POST
	@Path("/report-query")
	@Consumes({MediaType.APPLICATION_JSON})
	@Produces({MediaType.APPLICATION_JSON})
	@Operation(summary = "MASAK HESAP EKSTRE RAPORU SERVİSİ", description = "MASAK Hesap Ekstre Raporu Servisi", tags = { "MASAK Services" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = ReportQueryResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response reportQuery(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) ReportQueryRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		ReportQueryResponse reportQueryResponse = new ReportQueryResponse();

		try {
			
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.UM_REPORT_QUERY_API);
			
			SP spIn = new SP(messageSP);
			
			String authMember = CacheUtil.getGeneralParamByKeyCode(PARAM_KEY_MASAK_SERVICES, "").getKeyValue();
			if (!authMember.contains(message.getRequestHeader().getSenderMember())) {
				throw new KSPException(ErrorConstants.Y350_errorCode, "Gönderilen üye kodu ile sorgulama yapılamamaktadır.");
			}

			spIn.put(MSK_MEMBER_CODE, message.getReportQueryInfo().getMemberCode());
			spIn.put(MSK_ACCOUNT_NUMBER, message.getReportQueryInfo().getAccountNumber());
			spIn.put(MSK_REPORT_START_DATE, message.getReportQueryInfo().getReportStartDate());
			spIn.put(MSK_REPORT_END_DATE, message.getReportQueryInfo().getReportEndDate());

			spIn.setServiceName(MksServiceEnum.OI_REPORT_FOR_MASAK);

			SP spOut = ServiceExecuter.executeOIInNewTx(spIn);
			if (spOut.getAsStringNotFound(PARAM_KEY_RETURN_CODE).equals(SUCCESS_MSG)) {
				List<AccBalance> reponseList = getResponse(spOut);

				reportQueryResponse.setAccountNumber(spOut.getAsStringNotFound(MSK_ACCOUNT_NUMBER));
				reportQueryResponse.setMemberCode(spOut.getAsStringNotFound(MSK_MEMBER_CODE));
				reportQueryResponse.setMemberTitle(spOut.getAsStringNotFound(MSK_MEMBER_TITLE));
				reportQueryResponse.setReportEndDate(spOut.getAsStringNotFound(MSK_REPORT_END_DATE));
				reportQueryResponse.setReportStartDate(spOut.getAsStringNotFound(MSK_REPORT_START_DATE));
				reportQueryResponse.setAccBalance(reponseList);
			}

			reportQueryResponse.setResponseHeader(responseHeader);
			reportQueryResponse.setResponse(ApiUtil.getResponseType(
					spOut.getAsStringNotFound(PARAM_KEY_RETURN_CODE),
					spOut.getAsStringNotFound(PARAM_KEY_RETURN_DESC)));
			response = Response.ok().entity(reportQueryResponse).build();

		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			reportQueryResponse.setResponseHeader(responseHeader);
			reportQueryResponse.setResponse(ApiUtil.getResponseType(e));
			response = Response.ok().entity(reportQueryResponse).build();

		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.UM_REPORT_QUERY_API);
		}
		return response;
	}
	
	private List<AccBalance> getResponse(SP spOut) throws KSPException {
		
		List<AccBalance> accBalanceList = new ArrayList<AccBalance>();

		int listIndex = spOut.getSize(PARAM_KEY_LIST);

		for (int i = 0; i < listIndex; i++) {
			
			AccBalance accBalance = new AccBalance();

			SP accBalances = spOut.get(PARAM_KEY_LIST, i, MSK_ACC_BALANCES).toSP();

			accBalance.setSubAccNo(accBalances.getAsStringNotFound(MSK_SUB_ACC_NO));

			int accBalanceDetailsIndex = accBalances.getSize(MSK_ACC_BALANCE_DETAILS);

			List<AccBalanceDetail> accBalanceDetailList = new ArrayList<AccBalanceDetail>();

			for (int j = 0; j < accBalanceDetailsIndex; j++) {
				AccBalanceDetail accBalanceDetail = new AccBalanceDetail();

				SP accBalanceDetails = accBalances.get(MSK_ACC_BALANCE_DETAILS, j, PARAM_KEY_VALUE).toSP();

				accBalanceDetail.setExchCode(accBalanceDetails.getAsStringNotFound(MSK_EXCH_CODE));
				accBalanceDetail.setGroupCode(accBalanceDetails.getAsStringNotFound(MSK_GROUP_CODE));
				accBalanceDetail.setIsin(accBalanceDetails.getAsStringNotFound(MSK_ISIN));
				accBalanceDetail.setIsinDesc(accBalanceDetails.getAsStringNotFound(MSK_ISIN_DESC));
				accBalanceDetail.setPrevDayBalance(accBalanceDetails.getAsStringNotFound(MSK_PREV_DAY_BALANCE));
				accBalanceDetail.setSecAddDefCode(accBalanceDetails.getAsStringNotFound(MSK_SEC_ADD_DEF_CODE));

				int transactionDetailIndex = accBalanceDetails.getSize(MSK_TRANSACTION_DETAILS);

				List<TransactionDetail> transactionDetailList = new ArrayList<TransactionDetail>();

				for (int k = 0; k < transactionDetailIndex; k++) {
					TransactionDetail transactionDetail = new TransactionDetail();

					SP transactionDetails = accBalanceDetails.get(MSK_TRANSACTION_DETAILS, k, PARAM_KEY_VALUE).toSP();
					transactionDetail.setAmount(transactionDetails.getAsStringNotFound(MSK_AMOUNT));
					transactionDetail.setTransTime(transactionDetails.getAsStringNotFound(MSK_TRANS_TIME));
					transactionDetail.setTransAccNo(transactionDetails.getAsStringNotFound(MSK_TRANS_ACC_NO));
					transactionDetail.setTransDate(transactionDetails.getAsStringNotFound(MSK_TRANS_DATE));
					transactionDetail.setTransMbrCode(transactionDetails.getAsStringNotFound(MSK_TRANS_MBR_CODE));
					transactionDetail.setEndingBalance(transactionDetails.getAsStringNotFound(MSK_ENDING_BALANCE));
					transactionDetail.setPrice(transactionDetails.getAsStringNotFound(MSK_CLOSING_PRICE));
					
					if (transactionDetails.getAsStringNotFound(MSK_SEND_RCV_FLAG).equals("1")) {
						transactionDetail.setSendRcvFlag(RECEIVER);
					} else if (transactionDetails.getAsStringNotFound(MSK_SEND_RCV_FLAG).equals("-1")) {
						transactionDetail.setSendRcvFlag(SENDER);
					} else {
						transactionDetail.setSendRcvFlag("");
					}
	         
					int investorIndex = transactionDetails.getSize(PARAM_KEY_INVESTORS);

					List<Investor> investorList = new ArrayList<Investor>();

					for (int m = 0; m < investorIndex; m++) {
						Investor investor = new Investor();

						SP investors = transactionDetails.get(PARAM_KEY_INVESTORS, m, PARAM_KEY_VALUE).toSP();
						investor.setIdentityNumber(investors.getAsStringNotFound(MSK_IDENTITY_NUMBER));
						investor.setInvName(investors.getAsStringNotFound(MSK_INV_NAME));
						investorList.add(investor);
					}
					transactionDetail.setInvestors(investorList);

					transactionDetailList.add(transactionDetail);
				}
				accBalanceDetail.setTransactionDetails(transactionDetailList);

				accBalanceDetailList.add(accBalanceDetail);
			}
			accBalance.setAccBalanceDetails(accBalanceDetailList);
			accBalanceList.add(accBalance);
		}
		return accBalanceList;
	}
}
