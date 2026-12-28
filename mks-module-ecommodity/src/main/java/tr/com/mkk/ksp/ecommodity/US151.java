package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.*;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.*;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.paging.ApiPage;
import tr.com.mkk.ksp.common.paging.ApiPageResult;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;


@Component(name = MksComponent.Ecommodity)
public class US151 {

	@MksService(serviceName = MksServiceEnum.US151_TRADING_FAULTY_ORDERS)
	public SP rp421Report(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			String startDate = spin.getAsStringNotFound(PARAM_KEY_TRANSACTION_START_DATE);
			String endDate = spin.getAsStringNotFound(PARAM_KEY_TRANSACTION_END_DATE);
			String senderMember = spin.getAsStringNotFound(PARAM_KEY_SENDER_MEMBER);
			String isin = spin.getAsStringNotFound(PARAM_KEY_ISIN_CODE);
			String dcFlag = spin.getAsStringNotFound(PARAM_KEY_DC_FLAG);
			
			validateParameters(startDate, endDate, isin, dcFlag);

			Map.Entry<String, String> pageKey = new AbstractMap.SimpleEntry<>(PARAM_KEY_EC_TRADE_ORDERS_ID, spin.getAsString(PARAM_KEY_PAGE_KEY));
			HashMap<String, String> paramMap = new HashMap<>();
			int pageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("OE_PAGESIZE_MAX_ROW", "100").getKeyValue());

			StringBuilder queryBuilder = new StringBuilder();

			queryBuilder.append(" SELECT  EC_TRADE_ORDERS_ID,                                                  ");
			queryBuilder.append("         ETO.MBR_ID                                           UYE,            ");
			queryBuilder.append("         ETO.ISIN                                             ISIN,           ");
			queryBuilder.append("         ETO.ADD_DEF_CODE                                     EK_TANIM,       ");
			queryBuilder.append("         ETO.MBR_ACC_NO                                       HESAP_NO,       ");
			queryBuilder.append("         ETO.AMOUNT                                           ADET,           ");
			queryBuilder.append("         ETO.DC_FLAG                                          ALIM_SATIM,     ");
			queryBuilder.append("         TO_CHAR(ETO.SETTLEMENT_DATE, 'DD/MM/YYYY')           TAKAS_TARIHI,   ");
			queryBuilder.append("         EC.ERROR_CODE                                        HATA_KODU,      ");
			queryBuilder.append("         EC.ERROR_DESC                                        HATA_ACIKLAMASI ");
			queryBuilder.append("   FROM  EC_TRADE_ORDERS ETO, ERROR_CODES EC, ISINS_MICS IM, MICS MIC         ");
			queryBuilder.append("  WHERE  EC.OBJID            =  ETO.ERROR_CODE_OID                            ");
			queryBuilder.append("    AND  IM.OBJID            =  ETO.ISIN_MIC_OID                              ");
			queryBuilder.append("    AND  MIC.OBJID           =  IM.MIC_OID                                    ");
			queryBuilder.append("    AND  ETO.ERROR_CODE_OID != '0000'                                         ");
			queryBuilder.append(" AND TRUNC(ETO.CREATION_DATE) BETWEEN TO_DATE(:startDate, 'YYYYMMDD')         ");
			queryBuilder.append(" AND TO_DATE(:endDate, 'YYYYMMDD')                                            ");
			queryBuilder.append(" AND ETO.MBR_ID = :mbrId                                                      ");

			paramMap.put(QUERY_PARAM_MBR_ID, senderMember);
			paramMap.put(QUERY_PARAM_START_DATE, startDate);
			paramMap.put(QUERY_PARAM_END_DATE, endDate);

			if (StringUtils.isNotBlank(isin)) 
			{
				queryBuilder.append(" AND ETO.ISIN = :isin ");
				paramMap.put(QUERY_PARAM_ISIN, isin);
			}
			if (StringUtils.isNotBlank(dcFlag)) 
			{
				queryBuilder.append(" AND ETO.DC_FLAG = :dcFlag ");
				paramMap.put(QUERY_PARAM_DC_FLAG, dcFlag);
			}			
			queryBuilder.append(" ORDER BY ETO.SETTLEMENT_DATE DESC ");
			ApiPageResult result = ApiPage.getApiPageResult(
							queryBuilder.toString(),
							true,
							pageKey,
							Optional.of(paramMap),
							Optional.empty(),
							pageSize);

			if (result.getResultset() != null && !result.getResultset().isEmpty()) {
				for (int i = 0; i < result.getResultset().size(); i++) {
					Object[] item = result.getResultset().get(i);

					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_MBR_ID, Tools.defaultEmptyIfNull(item[1]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_ISIN, Tools.defaultEmptyIfNull(item[2]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_ADD_DEF_CODE, Tools.defaultEmptyIfNull(item[3]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_ACC_NO, Tools.defaultEmptyIfNull(item[4]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_AMOUNT, Tools.defaultEmptyIfNull(item[5]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_DC_FLAG, Tools.defaultEmptyIfNull(item[6]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_SETTLEMENT_DATE, Tools.defaultEmptyIfNull(item[7]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_ERROR_CODE, Tools.defaultEmptyIfNull(item[8]));
					spOut.put(PARAM_KEY_TABLE, i, PARAM_KEY_ERROR_DESC, Tools.defaultEmptyIfNull(item[9]));

				}
			}
			
			spOut.put(PARAM_KEY_PAGE_KEY, result.getPageKey());
			spOut.put(PARAM_KEY_IS_LAST_PAGE, result.getIsLastPage());

		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
	
	public static void validateParameters(String startDate, String endDate,String isin,String dcFlag) throws KSPException {
	
			MKKDateTime compareDate = MKKDateTimeUtil.addDays(new MKKDateTime(startDate), 7);

			if (MKKDateTimeUtil.isBeforeDate(compareDate, new MKKDateTime(endDate)))
				throw new KSPException(ErrorConstants.US319_errorCode, "Tarih aralığı en fazla bir hafta olmalıdır.");

			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(startDate), new MKKDateTime(endDate)))
				throw new KSPException(ErrorConstants.US296_errorCode, "Başlangıç tarihi, bitiş tarihinden büyük olamaz.");
			
			if (!isin.equals("")) {

				SP isinSP = ServiceExecuter.execute(new SP().put(PARAM_KEY_ISIN, isin).setServiceName(MksServiceEnum.SECURITIES_GET_ISIN));

				if (!isinSP.existsAndNotBlank(PARAM_KEY_MBR_ID_OID))
					throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır.");
			}
			
			 if (!dcFlag.equals("") && !Arrays.asList("D", "C").contains(dcFlag))
				 throw new KSPException(ErrorConstants.US317_errorCode, "dcFlag değeri 'D' veya 'C' olmalıdır.");
	}
}
