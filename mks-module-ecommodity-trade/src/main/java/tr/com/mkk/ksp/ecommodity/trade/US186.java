package tr.com.mkk.ksp.ecommodity.trade;

import java.math.BigDecimal;

import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.EcommodityTrade)
public class US186 {
	@MksService(serviceName = MksServiceEnum.TURIB_MAKE_NEW_TEVERRUK_BLOCKAGE_CSV)
	public SP makeNewTeverrukBlockageCsv(SP spIn) throws KSPException {
		String csvRow = " ";
		CsvReader csv = null;
		try {
			String messageOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			String seqNo = "";
			csv = CsvReader.parse(spIn.getAsString(KSPParameterConstants.PARAM_KEY_CSV));
			SP spService = new SP(spIn);
			spService.setServiceName(MksServiceEnum.TURIB_MAKE_NEW_TEVERRUK_BLOCKAGE);
			while (csv.readRecord()) {				
				try {
					csvRow = csv.getRawRecord();
					seqNo = csv.get(0);
					spService.put(KSPParameterConstants.PARAM_KEY_ORDER_ID, csv.get(1));
					spService.put(KSPParameterConstants.PARAM_KEY_MEMBER_CODE, csv.get(2));
					spService.put(KSPParameterConstants.PARAM_KEY_ISIN, csv.get(3));
					spService.put(KSPParameterConstants.PARAM_KEY_ACCOUNT_NO, csv.get(4));
					spService.put(KSPParameterConstants.PARAM_KEY_AMOUNT, csv.get(5));
					spService.put(KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE, csv.get(6));
					ServiceExecuter.executeInNewTx(spService);
					MessageDetailUtil.createMessageDetail(messageOid, seqNo, csvRow, ErrorConstants._0000_errorCode, true);
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.WARN, e);
					MessageDetailUtil.createMessageDetail(messageOid, seqNo, csvRow, e.getCode(), true);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, e);
					MessageDetailUtil.createMessageDetail(messageOid, seqNo, csvRow, ErrorConstants.SYS0_errorCode, true);
				}
			}
			USUtil.makeNotification(spIn, String.valueOf(BigDecimal.ONE), ErrorConstants._0000_errorCode, KSPConstants.EMPTY, false);
		}catch(Exception e) {
			MkkLogger.log(MkkLevel.ERROR, e);
			KSPException kex = new KSPException(e);
			USUtil.makeNotification(spIn, String.valueOf(BigDecimal.ONE), kex.getCode(), kex.getMessage(), true);
			throw kex;
		}finally {
			if(csv!=null)
				csv.close();
		}
		return new SP();
	}
	
}