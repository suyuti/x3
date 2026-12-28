package tr.com.mkk.ksp.ecommodity.trade;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEBIT_AND_CREDIT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REMAINDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VL_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_VL_END_DATE;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.ecommodity.trade.internal.TuribTradeConstants;

@Component(name = MksComponent.EcommodityTrade)
public class US270 implements KSPConstants {
	
	// TTD-193 Gerçekleşmeyen Borç Alacak Sorgulama
	
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.TURIB_GET_UNREALIZED_DEBT_RECEIVABLE_INQUIRY)
	public SP getUnrealizedDebtReceivableInquiry(SP spIn) throws KSPException {
		SP spOut = new SP();
		
		try {
			String isin 	 	   	= spIn.getAsStringNotFound(PARAM_KEY_ISIN);
			boolean isinIsNotEmpty 	= StringUtils.isNotEmpty(isin);
			
			String vlEndDate		= new MKKDateTime(spIn.getAsString(PARAM_KEY_VL_END_DATE)).toDateString(); 
			
			if (!MKKDateTimeUtil.isEqualsDate(new MKKDateTime(true), new MKKDateTime(vlEndDate)))
				throw new KSPException(ErrorConstants.US213_errorCode, "Valor bitiş tarihi sorgulamanın yapıldığı günün tarihi olmalıdır");
				
			MKKDateTime mkkDateTime = new MKKDateTime(false);
			int hour 				= mkkDateTime.getHour();
			int minutes 			= mkkDateTime.getMinute();
			minutes		 			= hour*60 + minutes;
			
			String[] hourAndMinute 	= CacheUtil.getGeneralParamValue(TuribTradeConstants.GENERAL_PARAM_US270_HOUR_AND_MINUTE, "14,30").split(TuribTradeConstants.US270_SEPERATOR);
			int gpHour 				= Integer.parseInt(hourAndMinute[0]);
			int gpMinute 			= Integer.parseInt(hourAndMinute[1]);
			gpMinute				= gpHour*60 + gpMinute;

			if (minutes >= gpMinute) {

				Session session = HibernateUtil.getSession();

				StringBuilder queryBuilder = new StringBuilder();

				queryBuilder.append("    SELECT M.MBR_ID,                                                                                                         ");
				queryBuilder.append("           AIM.MBR_ACC_NO,                                                                                                   ");
				queryBuilder.append("           I.ISIN,                                                                                                           ");
				queryBuilder.append("           INS.VL_END_DATE,                                                                                                  ");
				queryBuilder.append("           SAD.ADD_DEF_CODE,                                                                                                 ");
				queryBuilder.append("           DECODE(INST_CODE,'UPSAC','B','A') DEBIT_AND_CREDIT,                                                               ");
				queryBuilder.append("           SUM(INS.REMAINDER)                                                                                                ");
				queryBuilder.append("      FROM INSTRUCTIONS INS,                                                                                                 ");
				queryBuilder.append("           MEMBERS M,                                                                                                        ");
				queryBuilder.append("           ACCS_IN_MBRS AIM,                                                                                                 ");
				queryBuilder.append("           ISINS I,                                                                                                          ");
				queryBuilder.append("           ISINS_MICS IM,                                                                                                    ");
				queryBuilder.append("           SEC_ADDITIONAL_DEFS SAD,                                                                                          ");
				queryBuilder.append("           INST_CODES IC                                                                                                     ");
				queryBuilder.append("     WHERE INS.INST_STAT NOT IN ('OK','IT','IK')                                                                             ");
				queryBuilder.append("       AND IC.INST_CODE in  ('UPSAC','UPALC')                                                                                ");
				queryBuilder.append("       AND TRUNC(INS.VL_END_DATE) = TO_DATE(:vlEndDate, 'YYYYMMDD')                                                                 ");					
				queryBuilder.append("       AND CASE WHEN INST_CODE ='UPSAC' THEN INS.FROM_MBR_ID_OID ELSE INS.TO_MBR_ID_OID END = M.OBJID                        ");
				queryBuilder.append("	    AND CASE WHEN INST_CODE ='UPSAC' THEN INS.FROM_CSD_ACC_ID_OID ELSE INS.TO_CSD_ACC_ID_OID END = AIM.CSD_ACC_ID_OID     ");
				queryBuilder.append("       AND INS.ISIN_MIC_OID = IM.OBJID                                                                                       ");
				queryBuilder.append("       AND IM.ISIN_OID = I.OBJID                                                                                             ");
				queryBuilder.append("       AND INS.ADD_DEF_CODE_OID = SAD.OBJID                                                                                  ");
				queryBuilder.append("       AND INS.INST_CODE_OID = IC.OBJID                                                                                      ");
				queryBuilder.append("       AND INS.RECORD_STATUS = 'A'                                                                                           ");
				queryBuilder.append("       AND M.RECORD_STATUS = 'A'                                                                                             ");
				queryBuilder.append("       AND AIM.RECORD_STATUS = 'A'                                                                                           ");
				queryBuilder.append("       AND I.RECORD_STATUS = 'A'                                                                                             ");
				queryBuilder.append("       AND IM.RECORD_STATUS = 'A'                                                                                            ");
				queryBuilder.append("       AND SAD.RECORD_STATUS = 'A'                                                                                           ");
				queryBuilder.append("       AND IC.RECORD_STATUS = 'A'                                                                                            ");
				
				if(isinIsNotEmpty)
					queryBuilder.append("   AND I.ISIN =:isin                                                                                                     ");
				
				queryBuilder.append("  GROUP BY M.MBR_ID, AIM.MBR_ACC_NO, I.ISIN, INS.VL_END_DATE, SAD.ADD_DEF_CODE, DECODE(INST_CODE,'UPSAC','B','A')            ");

				Query<Object[]> query = session.createNativeQuery(queryBuilder.toString());
				query.setParameter(QUERY_PARAM_VL_END_DATE, vlEndDate);
				
				if(isinIsNotEmpty)
					query.setParameter(QUERY_PARAM_ISIN, isin);
				
				List<Object[]> objectList = query.list();

				if (objectList.isEmpty())
					throw new KSPException(ErrorConstants.BS040_errorCode, "Kayıt bulunamamıştır.");
				
				Object[] object;
				for (int i = 0; i < objectList.size(); i++) {
					object = objectList.get(i);
					spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_MBR_ID, 			Tools.defaultEmptyIfNull(object[0]));
					spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_MBR_ACC_NO, 		Tools.defaultEmptyIfNull(object[1]));
					spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN, 			Tools.defaultEmptyIfNull(object[2]));
					spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_VL_END_DATE, 	Tools.defaultEmptyIfNull(object[3]));
					spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_ADD_DEF_CODE, 	Tools.defaultEmptyIfNull(object[4]));
					spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_DEBIT_AND_CREDIT,Tools.defaultEmptyIfNull(object[5]));
					spOut.put(PARAM_KEY_LIST, i, PARAM_KEY_REMAINDER, 		Tools.defaultEmptyIfNull(object[6]));
				}
			}
			else 
				throw new KSPException(ErrorConstants.US214_errorCode, "Sorgulamanın yapıldığı saat servisin çalışması için uygun değildir. Lütfen daha sonra tekrar deneyiniz.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}
	
}