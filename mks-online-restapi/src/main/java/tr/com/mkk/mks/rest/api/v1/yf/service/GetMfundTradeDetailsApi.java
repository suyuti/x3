package tr.com.mkk.mks.rest.api.v1.yf.service;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AK_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BUY_TOTAL_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IH_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELL_TOTAL_AMOUNT;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import org.apache.commons.lang3.StringUtils;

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
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;
import tr.com.mkk.mks.rest.api.util.ApiType;
import tr.com.mkk.mks.rest.api.util.ApiUtil;
import tr.com.mkk.mks.rest.api.v1.model.GenericError;
import tr.com.mkk.mks.rest.api.v1.model.MkkFaultResponse;
import tr.com.mkk.mks.rest.api.v1.model.ResponseHeader;
import tr.com.mkk.mks.rest.api.v1.yf.model.MfundTradeDetails;
import tr.com.mkk.mks.rest.api.v1.yf.model.MfundTradeDetailsService;
import tr.com.mkk.mks.rest.api.v1.yf.model.MfundTradeDetailsServiceResponse;
import tr.com.mkk.mks.rest.api.v1.yf.model.MfundTradeItem;


@Path("yf")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.JavaJerseyServerCodegen", date = "2023-04-17T13:20:32.331140095Z[GMT]")
public class GetMfundTradeDetailsApi  {
	
	public static final String YATIRIMCI = "Y";
	public static final String IHRACCI = "I";


    @POST
    @Path("/getMfundTradeDetails")
    @Consumes({ "application/json" })
    @Produces({ "application/json" })
    @Operation(summary = "GetMfundTradeDetails Service", description = "Yatırım Fonu İhraççı AK Onayı Yapılmış Kayıtları Listeleme", tags={ "YF Mutual Fund" })
    @ApiResponses(value = { 
        @ApiResponse(responseCode = "200", description = "Successfully retrieved the response", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MfundTradeDetailsServiceResponse.class))),
        @ApiResponse(responseCode = "400", description = "Bad Request", content = @Content(mediaType = "application/json", schema = @Schema(implementation = GenericError.class))),
        @ApiResponse(responseCode = "500", description = "Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = MkkFaultResponse.class)))})
    public @Valid @NotNull Response getMfundTradeDetails(@Valid @NotNull @Parameter(in = ParameterIn.DEFAULT, description = "" ,required=true) MfundTradeDetailsService message)
    {
		Response response = null;
		ResponseHeader responseHeader = new ResponseHeader();
		MfundTradeDetailsServiceResponse mfundTradeDetailsServiceResponse = new MfundTradeDetailsServiceResponse();
		try {
			String requestMessage = new Gson().toJson(message);
			
			SP messageSP = ApiUtil.createMessage(message.getRequestHeader(), responseHeader, requestMessage, ApiType.GET_MFUND_TRADE_DETAILS_API);
			
			String queryType  = message.getQueryType();
			
			Member member = null;
			
			if(StringUtils.equals(queryType, IHRACCI)) {
				if(StringUtils.isBlank(message.getIssuerMemberCode()))
					throw new KSPException(ErrorConstants.U201_errorCode, "İhraççı üye sorgulamalarında issuerMemberCode alanı gönderimi zorunludur, boş geçilemez.");
				
				member = new MemberModel().findByMbrId(message.getIssuerMemberCode());
			}
			else {
				if(StringUtils.isBlank(message.getMbrId()))
					throw new KSPException(ErrorConstants.U200_errorCode, "Yatırım kuruluşu üye sorgulamalarında mbrId alanı gönderimi zorunludur, boş geçilemez.");
				
				member = new MemberModel().findByMbrId(message.getMbrId());
			}
				
			if(member == null)
				throw new KSPException(ErrorConstants.U067_errorCode, "Üye kodu tanımlı olmalıdır.");
			
			//Yetki Kontrolü
			ApiUtil.callAccessControlAskForPrivilage(message.getRequestHeader().getSender(), member.getMbrId(), ApiType.GET_MFUND_TRADE_DETAILS_API);
			
			
			SP spin = new SP(messageSP);
			spin.setServiceName(MksServiceEnum.YF_MFUND_BS_FILE_DETAILS_LIST);
			
								
			spin.put(PARAM_KEY_IH_MBR_ID, message.getIssuerMemberCode());
			spin.put(PARAM_KEY_AK_MBR_ID, message.getMbrId());
			spin.put(PARAM_KEY_PROCESS_DATE, message.getProcessDate());
			spin.put(PARAM_KEY_OP_STAT, message.getOpStat());

			
			SP spOut = ServiceExecuter.executeOIInNewTx(spin);
			
			mfundTradeDetailsServiceResponse.setResponseHeader(responseHeader);
			mfundTradeDetailsServiceResponse.setResponse(ApiUtil.getResponseType(null));
			
			MfundTradeDetails mfundTradeDetails = new MfundTradeDetails();
			
			MfundTradeItem mfundTradeItem; 
			
			for(int i=0; i<spOut.getSize(PARAM_KEY_LIST);i++) {
				mfundTradeItem = new MfundTradeItem();
				mfundTradeItem.setEntryMessageId(spOut.getAsString(PARAM_KEY_LIST,     i, PARAM_KEY_MESSAGE_ID));
				mfundTradeItem.setFileName(spOut.getAsString(PARAM_KEY_LIST,           i, PARAM_KEY_FILE_NAME));
				mfundTradeItem.setIsin(spOut.getAsString(PARAM_KEY_LIST,               i, PARAM_KEY_ISIN));
				mfundTradeItem.setAddDefCode(spOut.getAsString(PARAM_KEY_LIST,         i, PARAM_KEY_ADD_DEF_CODE));
				mfundTradeItem.setMemberCode(spOut.getAsString(PARAM_KEY_LIST,         i, PARAM_KEY_AK_MBR_ID));
				mfundTradeItem.setOrderCount(spOut.getAsString(PARAM_KEY_LIST,         i, PARAM_KEY_ORDER_COUNT));
				mfundTradeItem.setTotalBuyingAmount(spOut.getAsString(PARAM_KEY_LIST,  i, PARAM_KEY_BUY_TOTAL_AMOUNT));
				mfundTradeItem.setTotalSellingAmount(spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_SELL_TOTAL_AMOUNT));
				mfundTradeItem.setOpStat(spOut.getAsString(PARAM_KEY_LIST, i, PARAM_KEY_OP_STAT));
				mfundTradeDetails.addMfundTradeListItem(mfundTradeItem);
			}
			
			mfundTradeDetailsServiceResponse.setMfundTradeDetails(mfundTradeDetails);
			
			response = Response.ok().entity(mfundTradeDetailsServiceResponse).build();
		}
		catch (KSPException e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			mfundTradeDetailsServiceResponse.setResponseHeader(responseHeader);
			mfundTradeDetailsServiceResponse.setResponse(ApiUtil.getResponseType(e));
			mfundTradeDetailsServiceResponse.setMfundTradeDetails(new MfundTradeDetails());
			response = Response.ok().entity(mfundTradeDetailsServiceResponse).build();
		}		
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			MkkFaultResponse fault = ApiUtil.getMkkFaultResponse(responseHeader, e);
			response = Response.serverError().entity(fault).build();
		}
		finally {
			ApiUtil.updateMessage(responseHeader.getMessageId(), responseHeader.getSenderReference(), response, ApiType.GET_MFUND_TRADE_DETAILS_API);
		}
		
		return response;
    }
}
