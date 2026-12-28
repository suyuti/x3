package tr.com.mkk.mks.rest.api.v1.ttd.ak.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_REST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RESTRICTION_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ORDER_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RESPONSE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_RESPONSE_DESC;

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
import tr.com.mkk.mks.rest.api.v1.model.ResponseType;
import tr.com.mkk.mks.rest.api.v1.ttd.ak.model.SalesRestrictionInfoListType;
import tr.com.mkk.mks.rest.api.v1.ttd.ak.model.SalesRestrictionResponse;
import tr.com.mkk.mks.rest.api.v1.ttd.ak.model.SalesRestrictionResult;
import tr.com.mkk.mks.rest.api.v1.ttd.ak.model.SalesRestrictionResultType;
import tr.com.mkk.mks.rest.api.v1.ttd.ak.model.SalesRestrictionService;

@Path("ttd/ak")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-10-12T10:49:32.331140095Z[GMT]")
public class SalesRestrictionServiceApi implements KSPConstants {

	@POST
	@Path("/salesRestriction")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(summary = "SalesRestrictionServiceApi", description = "Satış Kısıt Koyma  Servisi ", tags = { "TTD UPAK-SPAK" })
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = SalesRestrictionResponse.class))),
	        @ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
	        @ApiResponse(responseCode = "500", description = "Internal Server Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response salesRestrictionService(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) SalesRestrictionService message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();

		SalesRestrictionResponse salesRestrictionResponse = new SalesRestrictionResponse();
		try {
			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.SALES_RESTRICTION_SERVICE_API);

			SP serviceSP = new SP(messageSP);
			serviceSP.setServiceName(MksServiceEnum.OI_ELUS_TURIB_SET_SALES_RESTRICTION);

			int size = message.getSalesRestrictionInfoList().getSalesRestrictionInfo().size();

			SalesRestrictionInfoListType salesRestrictionInfoListType = message.getSalesRestrictionInfoList();

			serviceSP.put(PARAM_KEY_IS_REST, true);
			for (int i = 0; i < size; i++) {
				serviceSP.put(PARAM_KEY_RESTRICTION_LIST, i, PARAM_KEY_ORDER_ID, salesRestrictionInfoListType.getSalesRestrictionInfo().get(i).getOrderId());
				serviceSP.put(PARAM_KEY_RESTRICTION_LIST, i, PARAM_KEY_ISIN, salesRestrictionInfoListType.getSalesRestrictionInfo().get(i).getIsin());
				serviceSP.put(PARAM_KEY_RESTRICTION_LIST, i, PARAM_KEY_ADD_DEF_CODE, salesRestrictionInfoListType.getSalesRestrictionInfo().get(i).getAddDefCode());
				serviceSP.put(PARAM_KEY_RESTRICTION_LIST, i, PARAM_KEY_MEMBER_CODE, salesRestrictionInfoListType.getSalesRestrictionInfo().get(i).getMemberCode());
				serviceSP.put(PARAM_KEY_RESTRICTION_LIST, i, PARAM_KEY_ACCOUNT_NO, salesRestrictionInfoListType.getSalesRestrictionInfo().get(i).getAccountNo());
				serviceSP.put(PARAM_KEY_RESTRICTION_LIST, i, PARAM_KEY_SUB_ACC_CODE, salesRestrictionInfoListType.getSalesRestrictionInfo().get(i).getSubAccCode());
				serviceSP.put(PARAM_KEY_RESTRICTION_LIST, i, PARAM_KEY_AMOUNT, salesRestrictionInfoListType.getSalesRestrictionInfo().get(i).getAmount());

			}

			SP spOut = ServiceExecuter.executeOIInNewTx(serviceSP);
			salesRestrictionResponse.setResponseHeader(responseHeader);
			salesRestrictionResponse.setResponse(ApiUtil.getResponseType(null));
			SalesRestrictionResultType salesRestrictionResultType;

			SalesRestrictionResult salesRestrictionResult = new SalesRestrictionResult();
			for (int j = 0; j < spOut.getSize(PARAM_KEY_TABLE); j++) {
				salesRestrictionResultType = new SalesRestrictionResultType();
				salesRestrictionResultType.setOrderId(spOut.getAsString(PARAM_KEY_TABLE,      j, QUERY_PARAM_ORDER_ID));
				salesRestrictionResultType.setResponseCode(spOut.getAsString(PARAM_KEY_TABLE, j, QUERY_PARAM_RESPONSE_CODE));
				salesRestrictionResultType.setResponseDesc(spOut.getAsString(PARAM_KEY_TABLE, j, QUERY_PARAM_RESPONSE_DESC));
				salesRestrictionResult.addSalesRestrictionResultItem(salesRestrictionResultType);
			}
			salesRestrictionResponse.setSalesRestrictionResponse(salesRestrictionResult);
			response = Response.ok().entity(salesRestrictionResponse).build();
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			salesRestrictionResponse.setResponseHeader(responseHeader);
			ResponseType mkkResponse = ApiUtil.getResponseType(e);
			salesRestrictionResponse.setResponse(mkkResponse);		 
			response = Response.ok().entity(salesRestrictionResponse).build();
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		}
		finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.SALES_RESTRICTION_SERVICE_API);
		}
		return response;
	}
}