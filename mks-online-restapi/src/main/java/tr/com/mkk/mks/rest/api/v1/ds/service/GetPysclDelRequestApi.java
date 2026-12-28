package tr.com.mkk.mks.rest.api.v1.ds.service;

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
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.ds.model.GetPysclDelRequest;
import tr.com.mkk.mks.rest.api.v1.ds.model.GetPysclDelRequestResponse;
import tr.com.mkk.mks.rest.api.v1.ds.model.RequestInformation;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REQUEST_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REQUEST_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALUE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_REQUEST_COUNT;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_REQUEST_DATE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_PARAM_REQUEST_INFORMATION_LIST;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_PARAM_REQUEST_INFORMATION;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_ORDER_ID;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_REQUEST_STAT;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_ID_NO;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_DELIVERY_METHOD;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_ADDRESS;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_COUNTY;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_CITY;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_COUNTRY;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_MOBILE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_EMAIL;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_ISIN_DESC;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_REQUEST_AMOUNT;;

/**
 * Fiziki Teslim Talepleri Sorgulama Servisi
 */
@Path("ds")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2025-08-14T15:28:43.467516195Z[GMT]")
public class GetPysclDelRequestApi {

	/**
	 * @author fcephe
	 * @param message
	 * @return
	 */
	@POST
	@Path("/get-pyscl-del-request")
	@Consumes({ MediaType.APPLICATION_JSON })
	@Produces({ MediaType.APPLICATION_JSON })
	@Operation(summary = "DARPHANE FİZİKİ TESLİM TALEPLERİ SORGULAMA SERVİSİ", description = "DARPHANE Fiziki Teslim Talepleri Sorgulama Servisi", tags = { "DARPHANE Services" })
	@ApiResponses(value = {
	@ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GetPysclDelRequestResponse.class))),
	@ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = GenericError.class))),
	@ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response getPysclDelRequest(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) GetPysclDelRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		GetPysclDelRequestResponse pysclDelRequestResponse = new GetPysclDelRequestResponse();

		try {

			String requestMessage = new Gson().toJson(message);

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.GET_PYSCL_DEL_REQUEST_API);

			SP spIn = new SP(messageSP);

			spIn.put(PARAM_KEY_REQUEST_DATE, message.getRequestDate());
			spIn.put(PARAM_KEY_REQUEST_STAT, message.getRequestStat());

			spIn.setServiceName(MksServiceEnum.OI_SECURITIES_GET_PYSCL_DEL_REQUEST_RETURN);

			SP spOut = ServiceExecuter.executeOIInNewTx(spIn);

			pysclDelRequestResponse.setRequestCount(spOut.getAsStringNotFound(SERVICE_KEY_REQUEST_COUNT));
			pysclDelRequestResponse.setRequestDate(spOut.getAsStringNotFound(SERVICE_KEY_REQUEST_DATE));
			pysclDelRequestResponse.setRequestInformationList(getResponse(spOut));
			pysclDelRequestResponse.setResponseHeader(responseHeader);
			pysclDelRequestResponse.setResponse(ApiUtil.getResponseType(null));
			response = Response.ok().entity(pysclDelRequestResponse).build();

		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			pysclDelRequestResponse.setResponseHeader(responseHeader);
			pysclDelRequestResponse.setResponse(ApiUtil.getResponseType(e));
			response = Response.ok().entity(pysclDelRequestResponse).build();

		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.GET_PYSCL_DEL_REQUEST_API);
		}
		return response;
	}
	
	private List<RequestInformation> getResponse(SP spOut) throws KSPException{
		SP reqListSP = spOut.get(SERVICE_PARAM_REQUEST_INFORMATION_LIST).toSP();
		
		List<RequestInformation> requestInformationList = new ArrayList<RequestInformation>();
		
		for (int i = 0; i < reqListSP.getSize(SERVICE_PARAM_REQUEST_INFORMATION); i++) {
			RequestInformation requestInformation = new RequestInformation();

			SP reqInfo = reqListSP.get(SERVICE_PARAM_REQUEST_INFORMATION, i, PARAM_KEY_VALUE).toSP();

			requestInformation.setOrderId(reqInfo.getAsStringNotFound(SERVICE_KEY_ORDER_ID));
			requestInformation.setRequestStat(reqInfo.getAsStringNotFound(SERVICE_KEY_REQUEST_STAT));
			requestInformation.setIdNo(reqInfo.getAsStringNotFound(SERVICE_KEY_ID_NO));
			requestInformation.setFirstName(reqInfo.getAsStringNotFound(SERVICE_KEY_FIRST_NAME));
			requestInformation.setLastName(reqInfo.getAsStringNotFound(SERVICE_KEY_LAST_NAME));
			requestInformation.setTitle(reqInfo.getAsStringNotFound(SERVICE_KEY_TITLE));
			requestInformation.setDeliveryMethod(reqInfo.getAsStringNotFound(SERVICE_KEY_DELIVERY_METHOD));
			requestInformation.setAddress(reqInfo.getAsStringNotFound(SERVICE_KEY_ADDRESS));
			requestInformation.setCounty(reqInfo.getAsStringNotFound(SERVICE_KEY_COUNTY));
			requestInformation.setCity(reqInfo.getAsStringNotFound(SERVICE_KEY_CITY));
			requestInformation.setCountry(reqInfo.getAsStringNotFound(SERVICE_KEY_COUNTRY));
			requestInformation.setMobile(reqInfo.getAsStringNotFound(SERVICE_KEY_MOBILE));
			requestInformation.setEmail(reqInfo.getAsStringNotFound(SERVICE_KEY_EMAIL));
			requestInformation.setIsin(reqInfo.getAsStringNotFound(SERVICE_KEY_ISIN));
			requestInformation.setIsinDesc(reqInfo.getAsStringNotFound(SERVICE_KEY_ISIN_DESC));
			requestInformation.setRequestAmount(reqInfo.getAsStringNotFound(SERVICE_KEY_REQUEST_AMOUNT));
			requestInformationList.add(requestInformation);
		}
		return requestInformationList;
	}
}
