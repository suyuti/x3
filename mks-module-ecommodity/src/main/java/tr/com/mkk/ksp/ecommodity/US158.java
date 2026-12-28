package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;

import java.util.Arrays;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.paging.ApiPageResult;

import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

import tr.com.mkk.ksp.ecommodity.report.RP423Base;


@Component(name = MksComponent.Ecommodity)
public class US158 {
	
	@MksService(serviceName = MksServiceEnum.US158_RP423_ELUS_NET_TRADE_DEBT_CREDIT)
	public SP rp423Report(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			String settlementDate = spin.getAsStringNotFound(PARAM_KEY_SETTLEMENT_DATE);
			String isin = spin.getAsStringNotFound(PARAM_KEY_ISIN);
			String dcFlag = spin.getAsStringNotFound(PARAM_KEY_DC_FLAG);
			
			validateParameters(settlementDate,isin,dcFlag);

			ApiPageResult result= new RP423Base().getReportResult(spin);
			
            int maxRowSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("RP423_OE_MAX_ROW", "10000").getKeyValue());
			
			if (result.getResultset().size() > maxRowSize)
				throw new KSPException(ErrorConstants.US322_errorCode,"Sonuç kümesi maximum dönebilecek kayıt sayısını aşmıştır");
			
			spOut.putObject(PARAM_KEY_RESULT, result);
				
		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
			
	public static void validateParameters(String settlementDate,String isin,String dcFlag) throws KSPException {
		
		MKKDateTime compareDate = MKKDateTimeUtil.addDays(new MKKDateTime(), -7);

		if (MKKDateTimeUtil.isAfterDate(compareDate, new MKKDateTime(settlementDate)))
			throw new KSPException(ErrorConstants.US324_errorCode, "Tarih en fazla 7 gün öncesi seçilebilir.");

		if (!isin.equals("")) {

			SP isinSP = ServiceExecuter.execute(new SP().put(PARAM_KEY_ISIN, isin).setServiceName(MksServiceEnum.SECURITIES_GET_ISIN));

			if (!isinSP.existsAndNotBlank(PARAM_KEY_MBR_ID_OID))
				throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır.");
		}
		
		 if (!dcFlag.equals("") && !Arrays.asList("D", "C").contains(dcFlag))
			 throw new KSPException(ErrorConstants.US323_errorCode, "netDcFlag değeri 'D' veya 'C' olmalıdır.");
}
}
