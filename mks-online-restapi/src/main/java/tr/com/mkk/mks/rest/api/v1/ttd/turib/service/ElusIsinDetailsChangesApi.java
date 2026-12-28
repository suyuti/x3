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
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.ElusIsinDetailsChangesRequest;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.ElusIsinDetailsChangesResponse;
import tr.com.mkk.mks.rest.api.v1.ttd.turib.model.IsinDetailChangeInfoItem;

import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Path("ttd/turib")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ElusIsinDetailsChangesApi {

	@SuppressWarnings("unchecked")
	@POST
	@Path("/isin-details-changes")
	@Consumes({ "application/json" })
	@Produces({ "application/json" })
	@Operation(
					summary = "Kıymet Değişim Servisi",
					description = "Kıymet Değişim Servisi",
					operationId = "isinDetailsChange", 
					tags = {"TTD" })
	@ApiResponses(value = {
					@ApiResponse(
									responseCode = "200",
									description = "Successfully retrieved the response",
									content = @Content(mediaType = "application/json",
									schema = @Schema(implementation = ElusIsinDetailsChangesResponse.class))),
					@ApiResponse(
									responseCode = "400",
									description = "Bad Request",
									content = @Content(mediaType = "application/json",
									schema = @Schema(implementation = GenericError.class))),
					@ApiResponse(
									responseCode = "500",
									description = "Error",
									content = @Content(mediaType = "application/json",
									schema = @Schema(implementation = MkkFaultResponse.class))) })
	public @Valid @NotNull Response getElusIsinDetailChanges( 
					@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "", required = true) ElusIsinDetailsChangesRequest message) {

		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		ElusIsinDetailsChangesResponse changeDetailResponse = new ElusIsinDetailsChangesResponse();
		try {

			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, new Gson().toJson(message),ApiType.ISIN_DETAIL_CHANGES_API);

			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.ELUS_TURIB_GET_ELUS_ISIN_DETAIL_CHANGES);
			spin.put(KSPParameterConstants.PARAM_KEY_CHANGE_DATE,   message.getChangeDate());
			spin.put(KSPParameterConstants.PARAM_KEY_ISIN,     message.getIsin());
			spin.put(KSPParameterConstants.PARAM_KEY_LICENCE_NUMBER,     message.getLicenceNumber());

			SP spOut = ServiceExecuter.executeOIInNewTx(spin);

			changeDetailResponse.setResponseHeader(responseHeader);
			changeDetailResponse.setResponse(ApiUtil.getResponseType(null));

     		ArrayList<?> resultList= spOut.existsAndNotBlank(QUERY_PARAM_ISIN_DETAIL_CHANGE_INFO) ? spOut.getAsObject(QUERY_PARAM_ISIN_DETAIL_CHANGE_INFO, ArrayList.class) : new ArrayList<Object>();
     		List<IsinDetailChangeInfoItem> isinDetailInfoList = new ArrayList<>();

			for (int i = 0; i < resultList.size(); i++) {
				HashMap<String, String> row= (HashMap<String, String>) resultList.get(i);
				IsinDetailChangeInfoItem isinDetailInfoItem = new IsinDetailChangeInfoItem();

				isinDetailInfoItem.setIsin(row.get(QUERY_PARAM_ISIN));                              // KIYMET KODU
				isinDetailInfoItem.setIsinDescription(row.get(QUERY_PARAM_ISIN_DESCRIPTION));       // KIYMET ADI
				isinDetailInfoItem.setSecTypeCode(row.get(QUERY_PARAM_SEC_TYPE_CODE));              // KIYMET TİPİ
				isinDetailInfoItem.setCreationDate(row.get(QUERY_PARAM_CREATION_DATE));             // KIYMET OLUŞTURULMA TARİHİ
				isinDetailInfoItem.setEcommodityClass(row.get(QUERY_PARAM_ECOMMODITY_CLASS));       // SINIF
				isinDetailInfoItem.setEcommodityGroup(row.get(QUERY_PARAM_ECOMMODITY_GROUP));       // GRUP
				isinDetailInfoItem.setEcommoditySubgroup(row.get(QUERY_PARAM_ECOMMODITY_SUBGROUP)); // ALT GRUP
				isinDetailInfoItem.setEcommodityType(row.get(QUERY_PARAM_ECOMMODITY_TYPE));         // TİP/CESİT/BOLGE
				isinDetailInfoItem.setEcommodityUnit(row.get(QUERY_PARAM_ECOMMODITY_UNIT));         // BIRIM
				isinDetailInfoItem.setLastDepositDate(row.get(QUERY_PARAM_LAST_DEPOSIT_DATE));      // SON DEPOLAMA TARİHİ
				isinDetailInfoItem.setHarverstDate(row.get(QUERY_PARAM_HARVERST_DATE));             // HASAT YILI
				isinDetailInfoItem.setExchangeCode(row.get(QUERY_PARAM_EXCHANGE_CODE));             // TAKAS KODU
				isinDetailInfoItem.setOrigin(row.get(QUERY_PARAM_ORIGIN));                          // MENŞEİ
				isinDetailInfoItem.setLdMemberId(row.get(QUERY_PARAM_LD_MEMBER_ID));                // LD KODU
				isinDetailInfoItem.setBranchCode(row.get(QUERY_PARAM_BRANCH_CODE));                 // ŞUBE KODU
				isinDetailInfoItem.setBranchCapacity(row.get(QUERY_PARAM_BRANCH_CAPACITY));         // KAPASİTE
				isinDetailInfoItem.setChangeDate(row.get(QUERY_PARAM_CHANGE_DATE));                 // SON DEĞİŞİM TARİHİ
				isinDetailInfoItem.setMinistryBranchCode(row.get(QUERY_PARAM_MINISTRY_BRANCH_CODE));// BAKANLIK SUBE KODU
				isinDetailInfoItem.setLicenceNumber(row.get(QUERY_PARAM_LICENCE_NUMBER));           // LISANS NUMARASI

				isinDetailInfoList.add(isinDetailInfoItem);
			}

			changeDetailResponse.setIsinDetailChangeInfoList(isinDetailInfoList);

			response = Response.ok().entity(changeDetailResponse).build();
		} catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);		
			changeDetailResponse.setResponseHeader(responseHeader);
			changeDetailResponse.setResponse(ApiUtil.getResponseType(e));
			changeDetailResponse.setIsinDetailChangeInfoList(new ArrayList<>());		
			response = Response.ok().entity(changeDetailResponse).build();
		} catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		} finally {
			ApiUtil.updateMessage(
							responseHeader.getMessageId(),
							responseHeader.getSenderReference(),
							response,
							ApiType.ISIN_DETAIL_CHANGES_API);
		}
		return response;
	}
}
