package tr.com.mkk.ksp.mutualfund.oi;

import org.apache.commons.lang3.StringEscapeUtils;

import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.MutualFund)
public class YF48WS {

	private static final String CSV_MSG_FUNCTION = "BATCH_TRADE_FILE";

	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_YF48WS_PROCESS_MESSAGE)
	public SP processMessage(SP spIn) throws KSPException {
		SP spOut = null;
		try {
			String messageId = spIn.getAsString("MESSAGE_ID");
			spIn.put("RECEIVED_DATE", spIn.getAsString("PREPARATION_DATE"));

			String csvHeader = spIn.getAsString("PROCESS_DATE").trim() + "," + spIn.getAsString("ISIN").trim() + "," +
					spIn.getAsString("MBR_ID").trim() + (spIn.existsAndNotBlank("ADD_DEF_CODE") ? "," + spIn.getAsString("ADD_DEF_CODE").trim() : "");
						
			String ihrMbrOid = ServiceExecuter.execute(new SP().put("ISIN", spIn.getAsString("ISIN").trim())
								.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN))
								.getAsString("MBR_ID_OID");
			
			String ihrMbr = CacheHelper.getCacheByOid(ihrMbrOid, Member.class).getMbrId();

			spIn.put("FILE_NAME", ihrMbr + "_" + spIn.getAsString("ISIN").trim() + "_" + spIn.getAsString("PROCESS_DATE").trim() + "_" + messageId);

			MkkLogger.log(MkkLevel.INFO, "OI >> YF48WS >> XML_CSV : " + spIn.getAsString("XML_CSV"));

			spIn.setServiceName(MksServiceEnum.MKS_CSV_EXECUTER);
			spIn.put("MSG_FUNCTION_OID", new MsgFunctionModel().findByMsgFunction(CSV_MSG_FUNCTION).getObjid());
			spIn.put("MAX_ROW", Integer.parseInt(CacheUtil.getGeneralParamValue("OI_YF48WS_MAX_ROW", "2000")));
			spIn.put("XML_CSV", StringEscapeUtils.unescapeXml(spIn.getAsString("XML_CSV")));
			spIn.put("XML_CSV_HEADER", csvHeader);
			spIn.put("IS_ONLINE", true);

			spOut = ServiceExecuter.execute(spIn);
			
			MutualFundUtil.call_NOTIFICATION_MAKE_NOTIFICATION(spIn, "1", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
}